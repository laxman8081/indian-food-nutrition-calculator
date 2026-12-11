package com.example.data.repository

import android.util.Log
import com.example.data.model.FoodItem
import com.example.data.model.QuantityUnit
import com.google.firebase.Firebase
import com.google.firebase.ai.GenerativeModel
import com.google.firebase.ai.ai
import com.google.firebase.ai.type.QuotaExceededException
import com.google.firebase.ai.type.RequestTimeoutException
import com.google.firebase.ai.type.Schema
import com.google.firebase.ai.type.ServerException
import com.google.firebase.ai.type.ThinkingLevel
import com.google.firebase.ai.type.content
import com.google.firebase.ai.type.generationConfig
import com.google.firebase.ai.type.thinkingConfig
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.TimeoutCancellationException
import kotlinx.coroutines.currentCoroutineContext
import kotlinx.coroutines.ensureActive
import kotlinx.coroutines.withTimeout
import org.json.JSONObject

data class DetectedFoodCandidate(
    val detectedName: String,
    val detectedHindiName: String,
    val matchedFood: FoodItem?,
    val suggestedUnit: QuantityUnit,
    val suggestedQuantity: Double,
    val visualNotes: String
)

data class FoodVisionResult(
    val summary: String,
    val disclaimer: String,
    val candidates: List<DetectedFoodCandidate>
)

class FoodVisionRepository {

    companion object {
        private const val TAG = "FoodVisionRepo"
        private const val PRIMARY_TIMEOUT_MS = 25_000L
        private const val FALLBACK_TIMEOUT_MS = 35_000L
        private val TRANSIENT_HTTP_REGEX = Regex("\\b(?:429|503|504)\\b")
        private val NON_TRANSIENT_HTTP_REGEX = Regex("\\b(?:400|401|403)\\b")
        private val TRANSIENT_PHRASES = listOf(
            "unavailable", "overloaded", "high demand", "resource exhausted",
            "resource_exhausted", "quota", "rate limit", "too many requests", "deadline exceeded"
        )
    }

    private val visionSchema = Schema.obj(
        properties = mapOf(
            "summary" to Schema.string(description = "Brief visual description of the Indian meal/foods seen"),
            "items" to Schema.array(
                items = Schema.obj(
                    properties = mapOf(
                        "englishName" to Schema.string(description = "Common English or Indian name of the food item"),
                        "hindiName" to Schema.string(description = "Hindi Devanagari name of the food item"),
                        "searchKeyword" to Schema.string(description = "Single keyword to match in an Indian food database (e.g., roti, dal, poha, rice, banana, paneer, samosa)"),
                        "estimatedServingLabel" to Schema.string(description = "Approximate visual portion description (e.g., 2 medium rotis, 1 katori)"),
                        "estimatedQuantity" to Schema.double(description = "Approximate numeric quantity in the suggested unit"),
                        "suggestedUnit" to Schema.enumeration(
                            values = listOf("PIECES", "CUPS", "GRAMS", "ML"),
                            description = "Most natural serving unit for visual confirmation"
                        ),
                        "visualNote" to Schema.string(description = "Short note explaining why portion weight is approximate and needs user confirmation")
                    )
                ),
                description = "List of possible food items visible in the photo"
            )
        )
    )

    private fun visionConfig(level: ThinkingLevel) = generationConfig {
        responseMimeType = "application/json"
        responseSchema = visionSchema
        maxOutputTokens = 4096
        thinkingConfig = thinkingConfig {
            thinkingLevel = level
        }
    }

    private val primaryModel by lazy {
        Firebase.ai.generativeModel(
            modelName = "gemini-4-hydrogen",
            generationConfig = visionConfig(ThinkingLevel.LOW)
        )
    }

    private val fallbackModel by lazy {
        Firebase.ai.generativeModel(
            modelName = "gemini-3.5-flash-lite",
            generationConfig = visionConfig(ThinkingLevel.MINIMAL)
        )
    }

    private fun isTransientAiFailure(e: Exception): Boolean {
        if (e is RequestTimeoutException || e is QuotaExceededException) return true
        if (e is ServerException) {
            val message = e.message.orEmpty().lowercase()
            if ("app check" in message || NON_TRANSIENT_HTTP_REGEX.containsMatchIn(message)) {
                return false
            }
            return TRANSIENT_HTTP_REGEX.containsMatchIn(message) ||
                TRANSIENT_PHRASES.any { it in message }
        }
        return false
    }

    private suspend fun <T> runWithFallback(block: suspend (GenerativeModel) -> T): T {
        try {
            return withTimeout(PRIMARY_TIMEOUT_MS) { block(primaryModel) }
        } catch (e: TimeoutCancellationException) {
            currentCoroutineContext().ensureActive()
            Log.w(TAG, "Primary vision model timed out; failing over to flash-lite", e)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            if (!isTransientAiFailure(e)) throw e
            Log.w(TAG, "Primary vision model hit transient error; failing over", e)
        }
        return withTimeout(FALLBACK_TIMEOUT_MS) { block(fallbackModel) }
    }

    suspend fun identifyFoodsInImage(
        bitmap: android.graphics.Bitmap,
        catalog: List<FoodItem>,
        isHindi: Boolean
    ): FoodVisionResult {
        val promptText = """
            Identify all possible Indian food items, fruits, vegetables, snacks, sweets, or beverages visible in this photo.
            IMPORTANT ACCURACY RULES:
            1. Never claim exact weights or exact nutrient values from a photo alone.
            2. Provide approximate visual portion estimates so the user can confirm or adjust them.
            3. Use standard Indian food names (e.g., Roti, Toor Dal, Steamed Rice, Poha, Idli, Paneer, Chai, Banana) and provide accurate Hindi Devanagari names.
            4. Respond in JSON matching the schema. ${if (isHindi) "Write summary and visualNote in Hindi." else "Write summary and visualNote in clear English."}
        """.trimIndent()

        val inputContent = content {
            image(bitmap)
            text(promptText)
        }

        val jsonString = runWithFallback { model ->
            val buffer = StringBuilder()
            model.generateContentStream(inputContent).collect { chunk ->
                val delta = chunk.text
                if (!delta.isNullOrEmpty()) {
                    buffer.append(delta)
                }
            }
            buffer.toString()
        }

        if (jsonString.isBlank()) {
            throw IllegalStateException("Vision model returned an empty response.")
        }

        val root = JSONObject(jsonString)
        val summary = root.optString("summary", "")
        val itemsArr = root.optJSONArray("items")
        val candidates = mutableListOf<DetectedFoodCandidate>()

        if (itemsArr != null) {
            for (i in 0 until itemsArr.length()) {
                val obj = itemsArr.optJSONObject(i) ?: continue
                val engName = obj.optString("englishName", "").trim()
                val hinName = obj.optString("hindiName", "").trim()
                val keyword = obj.optString("searchKeyword", engName).trim()
                val estQty = obj.optDouble("estimatedQuantity", 1.0).coerceIn(0.1, 2000.0)
                val unitStr = obj.optString("suggestedUnit", "PIECES")
                val unit = QuantityUnit.fromString(unitStr)
                val note = obj.optString("visualNote", obj.optString("estimatedServingLabel", ""))

                val matched = findBestCatalogMatch(engName, hinName, keyword, catalog)
                if (engName.isNotEmpty()) {
                    candidates.add(
                        DetectedFoodCandidate(
                            detectedName = engName,
                            detectedHindiName = hinName.ifEmpty { matched?.hindiName ?: engName },
                            matchedFood = matched,
                            suggestedUnit = unit,
                            suggestedQuantity = estQty,
                            visualNotes = note
                        )
                    )
                }
            }
        }

        val disclaimer = if (isHindi) {
            "फ़ोटो से केवल संभावित खाद्य पदार्थ और अनुमानित मात्रा पहचानी जाती है। सटीक पोषण के लिए कृपया खाद्य पदार्थ और मात्रा की पुष्टि करें।"
        } else {
            "Photos only suggest possible foods and approximate portions—never exact weight or nutrients. Please confirm the matched food and quantity below."
        }

        return FoodVisionResult(
            summary = summary,
            disclaimer = disclaimer,
            candidates = candidates
        )
    }

    private fun findBestCatalogMatch(
        engName: String,
        hinName: String,
        keyword: String,
        catalog: List<FoodItem>
    ): FoodItem? {
        val queries = listOf(keyword.lowercase(), engName.lowercase(), hinName.lowercase())
            .filter { it.isNotBlank() }

        for (q in queries) {
            val exact = catalog.firstOrNull { item ->
                item.name.lowercase() == q ||
                    item.hindiName.lowercase() == q ||
                    item.searchAliases.any { it.lowercase() == q }
            }
            if (exact != null) return exact
        }

        for (q in queries) {
            val tokens = q.split(" ", "/", "-", ",").filter { it.length >= 3 }
            val partial = catalog.firstOrNull { item ->
                val haystack = (item.name + " " + item.hindiName + " " + item.searchAliases.joinToString(" ")).lowercase()
                tokens.any { token -> token in haystack }
            }
            if (partial != null) return partial
        }

        return null
    }
}
