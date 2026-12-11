package com.example.data.model

import androidx.annotation.Keep
import com.google.firebase.Timestamp
import com.google.firebase.firestore.DocumentId
import com.google.firebase.firestore.IgnoreExtraProperties
import com.google.firebase.firestore.ServerTimestamp
import kotlin.math.roundToInt

enum class AppLanguage {
    ENGLISH,
    HINDI
}

enum class FoodCategory(val en: String, val hi: String) {
    FRUITS("Fruits", "फल"),
    VEGETABLES("Vegetables", "सब्जियाँ"),
    INDIAN_MEALS("Indian Meals", "भारतीय भोजन"),
    DAIRY("Dairy", "डेयरी"),
    PULSES_GRAINS("Pulses & Grains", "दालें और अनाज"),
    NUTS_SEEDS("Nuts & Seeds", "मेवे और बीज"),
    NON_VEG("Non-Vegetarian", "मांसाहार"),
    SNACKS_SWEETS("Snacks & Sweets", "नाश्ता और मिठाई"),
    BEVERAGES("Beverages", "पेय पदार्थ"),
    CUSTOM("My Foods", "मेरे खाद्य पदार्थ");

    fun label(lang: AppLanguage): String = if (lang == AppLanguage.HINDI) hi else en

    companion object {
        fun fromString(raw: String?): FoodCategory =
            entries.firstOrNull { it.name == raw } ?: CUSTOM
    }
}

enum class MealType(val en: String, val hi: String) {
    BREAKFAST("Breakfast", "नाश्ता"),
    LUNCH("Lunch", "दोपहर का भोजन"),
    DINNER("Dinner", "रात का भोजन"),
    SNACKS("Snacks", "स्नैक्स");

    fun label(lang: AppLanguage): String = if (lang == AppLanguage.HINDI) hi else en

    companion object {
        fun fromString(raw: String?): MealType =
            entries.firstOrNull { it.name == raw } ?: SNACKS
    }
}

enum class QuantityUnit(val en: String, val hi: String, val shortEn: String, val shortHi: String) {
    GRAMS("Grams", "ग्राम", "g", "ग्राम"),
    KILOGRAMS("Kilograms", "किलोग्राम", "kg", "किग्रा"),
    ML("Millilitres", "मिलीलीटर", "ml", "मिली"),
    CUPS("Cups / Katori", "कप / कटोरी", "cup", "कप"),
    PIECES("Pieces / Servings", "पीस / सर्विंग", "pc", "पीस");

    fun label(lang: AppLanguage): String = if (lang == AppLanguage.HINDI) hi else en
    fun shortLabel(lang: AppLanguage): String = if (lang == AppLanguage.HINDI) shortHi else shortEn

    companion object {
        fun fromString(raw: String?): QuantityUnit =
            entries.firstOrNull { it.name == raw } ?: GRAMS
    }
}

enum class FoodState(val en: String, val hi: String) {
    RAW("Raw", "कच्चा"),
    COOKED("Cooked", "पका हुआ"),
    PREPARED("Prepared Dish", "तैयार व्यंजन");

    fun label(lang: AppLanguage): String = if (lang == AppLanguage.HINDI) hi else en

    companion object {
        fun fromString(raw: String?): FoodState =
            entries.firstOrNull { it.name == raw } ?: PREPARED
    }
}

enum class DataConfidence(val en: String, val hi: String) {
    VERIFIED("Verified", "सत्यापित"),
    ESTIMATED("Estimated", "अनुमानित"),
    CUSTOM("Custom Entry", "कस्टम प्रविष्टि");

    fun label(lang: AppLanguage): String = if (lang == AppLanguage.HINDI) hi else en

    companion object {
        fun fromString(raw: String?): DataConfidence =
            entries.firstOrNull { it.name == raw } ?: ESTIMATED
    }
}

data class NutrientProfile(
    val calories: Double,
    val proteinG: Double,
    val carbsG: Double,
    val fatG: Double,
    val fiberG: Double,
    val sugarG: Double,
    val calciumMg: Double? = null,
    val ironMg: Double? = null,
    val potassiumMg: Double? = null,
    val sodiumMg: Double? = null,
    val vitaminAMcg: Double? = null,
    val vitaminB1Mg: Double? = null,
    val vitaminB2Mg: Double? = null,
    val vitaminB3Mg: Double? = null,
    val vitaminB6Mg: Double? = null,
    val vitaminB12Mcg: Double? = null,
    val vitaminCMg: Double? = null,
    val vitaminDMcg: Double? = null,
    val vitaminEMg: Double? = null,
    val vitaminKMcg: Double? = null
)

data class FoodItem(
    val id: String,
    val name: String,
    val hindiName: String,
    val searchAliases: List<String> = emptyList(),
    val category: FoodCategory,
    val foodState: FoodState,
    val defaultServingLabel: String,
    val defaultServingHindi: String,
    val servingGrams: Double,
    val cupGrams: Double = 150.0,
    val mlDensity: Double = 1.0,
    val nutrientsPer100g: NutrientProfile,
    val source: String,
    val confidence: DataConfidence,
    val recipeNotes: String? = null,
    val recipeNotesHindi: String? = null,
    val isCustomEntry: Boolean = false
) {
    fun displayName(lang: AppLanguage): String =
        if (lang == AppLanguage.HINDI && hindiName.isNotBlank()) hindiName else name

    fun secondaryName(lang: AppLanguage): String =
        if (lang == AppLanguage.HINDI) name else hindiName
}

data class CalculatedNutrition(
    val gramsEquivalent: Double,
    val scaled: NutrientProfile
)

object NutritionCalculator {
    fun convertToGrams(food: FoodItem, quantity: Double, unit: QuantityUnit): Double {
        val safeQty = quantity.coerceAtLeast(0.0)
        return when (unit) {
            QuantityUnit.GRAMS -> safeQty
            QuantityUnit.KILOGRAMS -> safeQty * 1000.0
            QuantityUnit.ML -> safeQty * food.mlDensity
            QuantityUnit.CUPS -> safeQty * food.cupGrams
            QuantityUnit.PIECES -> safeQty * food.servingGrams
        }
    }

    fun calculate(food: FoodItem, quantity: Double, unit: QuantityUnit): CalculatedNutrition {
        val grams = convertToGrams(food, quantity, unit)
        val factor = grams / 100.0
        val p = food.nutrientsPer100g
        fun scale(v: Double?): Double? = v?.let { (it * factor * 100.0).roundToInt() / 100.0 }
        return CalculatedNutrition(
            gramsEquivalent = (grams * 10.0).roundToInt() / 10.0,
            scaled = NutrientProfile(
                calories = ((p.calories * factor) * 10.0).roundToInt() / 10.0,
                proteinG = ((p.proteinG * factor) * 100.0).roundToInt() / 100.0,
                carbsG = ((p.carbsG * factor) * 100.0).roundToInt() / 100.0,
                fatG = ((p.fatG * factor) * 100.0).roundToInt() / 100.0,
                fiberG = ((p.fiberG * factor) * 100.0).roundToInt() / 100.0,
                sugarG = ((p.sugarG * factor) * 100.0).roundToInt() / 100.0,
                calciumMg = scale(p.calciumMg),
                ironMg = scale(p.ironMg),
                potassiumMg = scale(p.potassiumMg),
                sodiumMg = scale(p.sodiumMg),
                vitaminAMcg = scale(p.vitaminAMcg),
                vitaminB1Mg = scale(p.vitaminB1Mg),
                vitaminB2Mg = scale(p.vitaminB2Mg),
                vitaminB3Mg = scale(p.vitaminB3Mg),
                vitaminB6Mg = scale(p.vitaminB6Mg),
                vitaminB12Mcg = scale(p.vitaminB12Mcg),
                vitaminCMg = scale(p.vitaminCMg),
                vitaminDMcg = scale(p.vitaminDMcg),
                vitaminEMg = scale(p.vitaminEMg),
                vitaminKMcg = scale(p.vitaminKMcg)
            )
        )
    }
}

@Keep
@IgnoreExtraProperties
data class MealLogRecord(
    @DocumentId val id: String = "",
    val userId: String = "",
    val foodId: String = "",
    val foodName: String = "",
    val foodNameHindi: String = "",
    val category: String = FoodCategory.INDIAN_MEALS.name,
    val mealType: String = MealType.LUNCH.name,
    val dateKey: String = "",
    val unit: String = QuantityUnit.GRAMS.name,
    val quantityValue: Double = 100.0,
    val gramsEquivalent: Double = 100.0,
    val calories: Double = 0.0,
    val proteinG: Double = 0.0,
    val carbsG: Double = 0.0,
    val fatG: Double = 0.0,
    val fiberG: Double = 0.0,
    val sugarG: Double = 0.0,
    val calciumMg: Double? = null,
    val ironMg: Double? = null,
    val potassiumMg: Double? = null,
    val sodiumMg: Double? = null,
    val source: String = "",
    val confidence: String = DataConfidence.VERIFIED.name,
    @ServerTimestamp val createdAt: Timestamp? = null,
    @ServerTimestamp val updatedAt: Timestamp? = null
) {
    fun categoryEnum(): FoodCategory = FoodCategory.fromString(category)
    fun mealTypeEnum(): MealType = MealType.fromString(mealType)
    fun unitEnum(): QuantityUnit = QuantityUnit.fromString(unit)
    fun confidenceEnum(): DataConfidence = DataConfidence.fromString(confidence)
    fun displayName(lang: AppLanguage): String =
        if (lang == AppLanguage.HINDI && foodNameHindi.isNotBlank()) foodNameHindi else foodName
}

@Keep
@IgnoreExtraProperties
data class CustomFoodRecord(
    @DocumentId val id: String = "",
    val userId: String = "",
    val name: String = "",
    val hindiName: String = "",
    val category: String = FoodCategory.CUSTOM.name,
    val foodState: String = FoodState.PREPARED.name,
    val servingLabel: String = "1 serving",
    val servingGrams: Double = 100.0,
    val caloriesPer100g: Double = 0.0,
    val proteinPer100g: Double = 0.0,
    val carbsPer100g: Double = 0.0,
    val fatPer100g: Double = 0.0,
    val fiberPer100g: Double = 0.0,
    val sugarPer100g: Double = 0.0,
    val calciumMg: Double? = null,
    val ironMg: Double? = null,
    val potassiumMg: Double? = null,
    val sodiumMg: Double? = null,
    val source: String = "User Custom Entry",
    @ServerTimestamp val createdAt: Timestamp? = null,
    @ServerTimestamp val updatedAt: Timestamp? = null
) {
    fun toFoodItem(): FoodItem = FoodItem(
        id = "custom_$id",
        name = name,
        hindiName = hindiName.ifBlank { name },
        searchAliases = listOf(name.lowercase(), hindiName.lowercase()),
        category = FoodCategory.fromString(category),
        foodState = FoodState.fromString(foodState),
        defaultServingLabel = servingLabel,
        defaultServingHindi = servingLabel,
        servingGrams = servingGrams,
        cupGrams = servingGrams.coerceAtLeast(50.0),
        mlDensity = 1.0,
        nutrientsPer100g = NutrientProfile(
            calories = caloriesPer100g,
            proteinG = proteinPer100g,
            carbsG = carbsPer100g,
            fatG = fatPer100g,
            fiberG = fiberPer100g,
            sugarG = sugarPer100g,
            calciumMg = calciumMg,
            ironMg = ironMg,
            potassiumMg = potassiumMg,
            sodiumMg = sodiumMg
        ),
        source = source.ifBlank { "User Custom Entry" },
        confidence = DataConfidence.CUSTOM,
        isCustomEntry = true
    )
}

data class DailyGoals(
    val caloriesTarget: Double = 2000.0,
    val proteinTargetG: Double = 60.0,
    val carbsTargetG: Double = 260.0,
    val fatTargetG: Double = 65.0,
    val fiberTargetG: Double = 30.0,
    val sugarLimitG: Double = 36.0
)

data class DailyTotals(
    val dateKey: String,
    val calories: Double = 0.0,
    val proteinG: Double = 0.0,
    val carbsG: Double = 0.0,
    val fatG: Double = 0.0,
    val fiberG: Double = 0.0,
    val sugarG: Double = 0.0,
    val mealCount: Int = 0
)

fun formatNutrientValue(value: Double?, unit: String, lang: AppLanguage): String {
    if (value == null) {
        return if (lang == AppLanguage.HINDI) "डेटा उपलब्ध नहीं" else "Data unavailable"
    }
    val rounded = if (value >= 100) {
        value.roundToInt().toString()
    } else if (value >= 10) {
        String.format("%.1f", value)
    } else {
        String.format("%.2f", value).trimEnd('0').trimEnd('.')
    }
    return "$rounded $unit"
}
