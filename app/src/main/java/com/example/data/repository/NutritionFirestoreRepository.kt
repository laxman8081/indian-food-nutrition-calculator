package com.example.data.repository

import android.content.Context
import com.example.R
import com.example.data.firebase.OperationType
import com.example.data.firebase.handleFirestoreError
import com.example.data.model.CalculatedNutrition
import com.example.data.model.CustomFoodRecord
import com.example.data.model.FoodCategory
import com.example.data.model.FoodItem
import com.example.data.model.FoodState
import com.example.data.model.MealLogRecord
import com.example.data.model.MealType
import com.example.data.model.QuantityUnit
import com.google.firebase.Firebase
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.auth
import com.google.firebase.firestore.DocumentSnapshot
import com.google.firebase.firestore.FieldValue
import com.google.firebase.firestore.FirebaseFirestore
import com.google.firebase.firestore.FirebaseFirestoreException
import com.google.firebase.firestore.snapshots
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.emitAll
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.tasks.await

class NutritionFirestoreRepository(
    private val db: FirebaseFirestore,
    private val auth: FirebaseAuth = Firebase.auth
) {
    constructor(context: Context) : this(
        FirebaseFirestore.getInstance(
            context.applicationContext.getString(R.string.firestore_database_id)
        )
    )

    private fun requireUserId(expectedUserId: String? = null): String {
        val uid = auth.currentUser?.uid
            ?: throw IllegalStateException("User must be signed in with Google before accessing Firestore.")
        if (expectedUserId != null) {
            check(uid == expectedUserId) { "Signed-in user changed; refusing cross-user access." }
        }
        return uid
    }

    fun observeMealLogs(userId: String): Flow<List<MealLogRecord>> = flow {
        val uid = requireUserId(userId)
        val path = "users/$uid/mealLogs"
        emitAll(
            db.collection("users").document(uid).collection("mealLogs")
                .snapshots()
                .map { snapshot ->
                    snapshot.toObjects(
                        MealLogRecord::class.java,
                        DocumentSnapshot.ServerTimestampBehavior.ESTIMATE
                    ).sortedByDescending { it.createdAt?.seconds ?: 0L }
                }
                .catch { error ->
                    val firestoreError = generateSequence(error) { it.cause }
                        .filterIsInstance<FirebaseFirestoreException>()
                        .firstOrNull()
                    if (firestoreError == null && error is CancellationException) throw error
                    val exceptionToLog = firestoreError ?: (error as? Exception)
                    if (exceptionToLog != null && auth.currentUser?.uid == uid) {
                        handleFirestoreError(exceptionToLog, OperationType.LIST, path)
                    }
                    throw error
                }
        )
    }

    fun observeCustomFoods(userId: String): Flow<List<CustomFoodRecord>> = flow {
        val uid = requireUserId(userId)
        val path = "users/$uid/customFoods"
        emitAll(
            db.collection("users").document(uid).collection("customFoods")
                .snapshots()
                .map { snapshot ->
                    snapshot.toObjects(
                        CustomFoodRecord::class.java,
                        DocumentSnapshot.ServerTimestampBehavior.ESTIMATE
                    ).sortedBy { it.name.lowercase() }
                }
                .catch { error ->
                    val firestoreError = generateSequence(error) { it.cause }
                        .filterIsInstance<FirebaseFirestoreException>()
                        .firstOrNull()
                    if (firestoreError == null && error is CancellationException) throw error
                    val exceptionToLog = firestoreError ?: (error as? Exception)
                    if (exceptionToLog != null && auth.currentUser?.uid == uid) {
                        handleFirestoreError(exceptionToLog, OperationType.LIST, path)
                    }
                    throw error
                }
        )
    }

    suspend fun addMealLog(
        userId: String,
        food: FoodItem,
        mealType: MealType,
        dateKey: String,
        unit: QuantityUnit,
        quantityValue: Double,
        calculated: CalculatedNutrition
    ): Result<Unit> {
        var docPath = "users/$userId/mealLogs"
        return try {
            val uid = requireUserId(userId)
            require(quantityValue > 0.0 && quantityValue <= 100000.0) { "Quantity must be between 0.01 and 100000." }
            require(calculated.gramsEquivalent > 0.0 && calculated.gramsEquivalent <= 100000.0) { "Equivalent grams out of range." }
            require(dateKey.matches(Regex("^[0-9]{4}-[0-9]{2}-[0-9]{2}$"))) { "Invalid date key." }

            val docRef = db.collection("users").document(uid).collection("mealLogs").document()
            docPath = docRef.path
            val s = calculated.scaled
            val payload = mapOf<String, Any?>(
                "userId" to uid,
                "foodId" to food.id.take(100),
                "foodName" to food.name.take(120),
                "foodNameHindi" to food.hindiName.take(120),
                "category" to food.category.name,
                "mealType" to mealType.name,
                "dateKey" to dateKey,
                "unit" to unit.name,
                "quantityValue" to quantityValue,
                "gramsEquivalent" to calculated.gramsEquivalent,
                "calories" to s.calories.coerceIn(0.0, 50000.0),
                "proteinG" to s.proteinG.coerceIn(0.0, 5000.0),
                "carbsG" to s.carbsG.coerceIn(0.0, 5000.0),
                "fatG" to s.fatG.coerceIn(0.0, 5000.0),
                "fiberG" to s.fiberG.coerceIn(0.0, 2000.0),
                "sugarG" to s.sugarG.coerceIn(0.0, 5000.0),
                "calciumMg" to s.calciumMg?.coerceIn(0.0, 50000.0),
                "ironMg" to s.ironMg?.coerceIn(0.0, 5000.0),
                "potassiumMg" to s.potassiumMg?.coerceIn(0.0, 100000.0),
                "sodiumMg" to s.sodiumMg?.coerceIn(0.0, 100000.0),
                "source" to food.source.ifBlank { "Verified Catalog" }.take(80),
                "confidence" to food.confidence.name,
                "createdAt" to FieldValue.serverTimestamp(),
                "updatedAt" to FieldValue.serverTimestamp()
            ).filterValues { it != null }

            docRef.set(payload).await()
            Result.success(Unit)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            handleFirestoreError(e, OperationType.CREATE, docPath)
            Result.failure(e)
        }
    }

    suspend fun updateMealLog(
        userId: String,
        logId: String,
        mealType: MealType,
        unit: QuantityUnit,
        quantityValue: Double,
        gramsEquivalent: Double,
        calories: Double,
        proteinG: Double,
        carbsG: Double,
        fatG: Double,
        fiberG: Double,
        sugarG: Double,
        calciumMg: Double?,
        ironMg: Double?,
        potassiumMg: Double?,
        sodiumMg: Double?
    ): Result<Unit> {
        var docPath = "users/$userId/mealLogs/$logId"
        return try {
            val uid = requireUserId(userId)
            require(logId.isNotBlank()) { "Log ID must not be blank." }
            require(quantityValue > 0.0 && quantityValue <= 100000.0) { "Quantity must be positive." }
            require(gramsEquivalent > 0.0 && gramsEquivalent <= 100000.0) { "Grams out of range." }

            val docRef = db.collection("users").document(uid).collection("mealLogs").document(logId)
            docPath = docRef.path
            val updates = mapOf<String, Any?>(
                "mealType" to mealType.name,
                "unit" to unit.name,
                "quantityValue" to quantityValue,
                "gramsEquivalent" to gramsEquivalent,
                "calories" to calories.coerceIn(0.0, 50000.0),
                "proteinG" to proteinG.coerceIn(0.0, 5000.0),
                "carbsG" to carbsG.coerceIn(0.0, 5000.0),
                "fatG" to fatG.coerceIn(0.0, 5000.0),
                "fiberG" to fiberG.coerceIn(0.0, 2000.0),
                "sugarG" to sugarG.coerceIn(0.0, 5000.0),
                "calciumMg" to calciumMg?.coerceIn(0.0, 50000.0),
                "ironMg" to ironMg?.coerceIn(0.0, 5000.0),
                "potassiumMg" to potassiumMg?.coerceIn(0.0, 100000.0),
                "sodiumMg" to sodiumMg?.coerceIn(0.0, 100000.0),
                "updatedAt" to FieldValue.serverTimestamp()
            ).filterValues { it != null }

            docRef.update(updates as Map<String, Any>).await()
            Result.success(Unit)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            handleFirestoreError(e, OperationType.UPDATE, docPath)
            Result.failure(e)
        }
    }

    suspend fun deleteMealLog(userId: String, logId: String): Result<Unit> {
        var docPath = "users/$userId/mealLogs/$logId"
        return try {
            val uid = requireUserId(userId)
            require(logId.isNotBlank()) { "Log ID must not be blank." }
            val docRef = db.collection("users").document(uid).collection("mealLogs").document(logId)
            docPath = docRef.path
            docRef.delete().await()
            Result.success(Unit)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            handleFirestoreError(e, OperationType.DELETE, docPath)
            Result.failure(e)
        }
    }

    suspend fun addCustomFood(
        userId: String,
        name: String,
        hindiName: String,
        category: FoodCategory,
        foodState: FoodState,
        servingLabel: String,
        servingGrams: Double,
        caloriesPer100g: Double,
        proteinPer100g: Double,
        carbsPer100g: Double,
        fatPer100g: Double,
        fiberPer100g: Double,
        sugarPer100g: Double,
        calciumMg: Double?,
        ironMg: Double?,
        potassiumMg: Double?,
        sodiumMg: Double?,
        source: String
    ): Result<Unit> {
        var docPath = "users/$userId/customFoods"
        return try {
            val uid = requireUserId(userId)
            val trimmedName = name.trim()
            require(trimmedName.isNotEmpty() && trimmedName.length <= 100) { "Food name must be 1–100 characters." }
            require(servingGrams in 1.0..5000.0) { "Serving grams must be 1–5000g." }
            require(caloriesPer100g in 0.0..1000.0) { "Calories per 100g must be 0–1000 kcal." }

            val docRef = db.collection("users").document(uid).collection("customFoods").document()
            docPath = docRef.path
            val payload = mapOf<String, Any?>(
                "userId" to uid,
                "name" to trimmedName,
                "hindiName" to hindiName.trim().take(100),
                "category" to category.name,
                "foodState" to foodState.name,
                "servingLabel" to servingLabel.trim().ifBlank { "1 serving" }.take(60),
                "servingGrams" to servingGrams,
                "caloriesPer100g" to caloriesPer100g,
                "proteinPer100g" to proteinPer100g.coerceIn(0.0, 100.0),
                "carbsPer100g" to carbsPer100g.coerceIn(0.0, 100.0),
                "fatPer100g" to fatPer100g.coerceIn(0.0, 100.0),
                "fiberPer100g" to fiberPer100g.coerceIn(0.0, 100.0),
                "sugarPer100g" to sugarPer100g.coerceIn(0.0, 100.0),
                "calciumMg" to calciumMg?.coerceIn(0.0, 5000.0),
                "ironMg" to ironMg?.coerceIn(0.0, 500.0),
                "potassiumMg" to potassiumMg?.coerceIn(0.0, 10000.0),
                "sodiumMg" to sodiumMg?.coerceIn(0.0, 10000.0),
                "source" to source.trim().ifBlank { "User Custom Entry" }.take(80),
                "createdAt" to FieldValue.serverTimestamp(),
                "updatedAt" to FieldValue.serverTimestamp()
            ).filterValues { it != null }

            docRef.set(payload).await()
            Result.success(Unit)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            handleFirestoreError(e, OperationType.CREATE, docPath)
            Result.failure(e)
        }
    }

    suspend fun deleteCustomFood(userId: String, foodId: String): Result<Unit> {
        var docPath = "users/$userId/customFoods/$foodId"
        return try {
            val uid = requireUserId(userId)
            val cleanId = foodId.removePrefix("custom_")
            require(cleanId.isNotBlank()) { "Custom food ID must not be blank." }
            val docRef = db.collection("users").document(uid).collection("customFoods").document(cleanId)
            docPath = docRef.path
            docRef.delete().await()
            Result.success(Unit)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            handleFirestoreError(e, OperationType.DELETE, docPath)
            Result.failure(e)
        }
    }
}
