package com.example.ui.viewmodel

import android.graphics.Bitmap
import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.data.catalog.IndianFoodCatalog
import com.example.data.model.AppLanguage
import com.example.data.model.CalculatedNutrition
import com.example.data.model.CustomFoodRecord
import com.example.data.model.DailyGoals
import com.example.data.model.DailyTotals
import com.example.data.model.FoodCategory
import com.example.data.model.FoodItem
import com.example.data.model.FoodState
import com.example.data.model.MealLogRecord
import com.example.data.model.MealType
import com.example.data.model.NutrientProfile
import com.example.data.model.NutritionCalculator
import com.example.data.model.QuantityUnit
import com.example.data.repository.FoodVisionRepository
import com.example.data.repository.FoodVisionResult
import com.example.data.repository.NutritionFirestoreRepository
import com.example.data.repository.PreferencesRepository
import com.google.firebase.firestore.FirebaseFirestoreException
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.TimeoutCancellationException
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import java.text.SimpleDateFormat
import java.util.Calendar
import java.util.Date
import java.util.Locale

sealed interface StreamUiState<out T> {
    data object Loading : StreamUiState<Nothing>
    data class Success<T>(val data: T) : StreamUiState<T>
    data class Error(val message: String) : StreamUiState<Nothing>
}

sealed interface VisionUiState {
    data object Idle : VisionUiState
    data object Loading : VisionUiState
    data class Success(val result: FoodVisionResult) : VisionUiState
    data class Error(val message: String) : VisionUiState
}

class NutritionViewModel(
    private val firestoreRepo: NutritionFirestoreRepository,
    private val prefsRepo: PreferencesRepository,
    private val visionRepo: FoodVisionRepository,
    val currentUserId: String
) : ViewModel() {

    companion object {
        private const val TAG = "NutritionVM"
        private const val STOP_TIMEOUT_MS = 5000L
        private val dateFormat = SimpleDateFormat("yyyy-MM-dd", Locale.US)

        fun todayDateKey(): String = dateFormat.format(Date())

        fun recentDateKeys(days: Int = 7): List<String> {
            val cal = Calendar.getInstance()
            val list = mutableListOf<String>()
            cal.add(Calendar.DAY_OF_YEAR, -(days - 1))
            repeat(days) {
                list.add(dateFormat.format(cal.time))
                cal.add(Calendar.DAY_OF_YEAR, 1)
            }
            return list
        }
    }

    val language: StateFlow<AppLanguage> = prefsRepo.languageFlow.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(STOP_TIMEOUT_MS),
        initialValue = AppLanguage.ENGLISH
    )

    val dailyGoals: StateFlow<DailyGoals> = prefsRepo.dailyGoalsFlow.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(STOP_TIMEOUT_MS),
        initialValue = DailyGoals()
    )

    val mealLogsState: StateFlow<StreamUiState<List<MealLogRecord>>> =
        firestoreRepo.observeMealLogs(currentUserId)
            .map<List<MealLogRecord>, StreamUiState<List<MealLogRecord>>> { StreamUiState.Success(it) }
            .catch { error ->
                val firestoreError = generateSequence(error) { it.cause }
                    .filterIsInstance<FirebaseFirestoreException>()
                    .firstOrNull()
                if (firestoreError == null && error is CancellationException) throw error
                val rootError = firestoreError ?: error
                Log.w(TAG, "Error observing mealLogs", rootError)
                emit(StreamUiState.Error(rootError.localizedMessage ?: "Failed to load meal history"))
            }
            .stateIn(
                scope = viewModelScope,
                started = SharingStarted.WhileSubscribed(STOP_TIMEOUT_MS),
                initialValue = StreamUiState.Loading
            )

    val customFoodsState: StateFlow<StreamUiState<List<CustomFoodRecord>>> =
        firestoreRepo.observeCustomFoods(currentUserId)
            .map<List<CustomFoodRecord>, StreamUiState<List<CustomFoodRecord>>> { StreamUiState.Success(it) }
            .catch { error ->
                val firestoreError = generateSequence(error) { it.cause }
                    .filterIsInstance<FirebaseFirestoreException>()
                    .firstOrNull()
                if (firestoreError == null && error is CancellationException) throw error
                val rootError = firestoreError ?: error
                Log.w(TAG, "Error observing customFoods", rootError)
                emit(StreamUiState.Error(rootError.localizedMessage ?: "Failed to load custom foods"))
            }
            .stateIn(
                scope = viewModelScope,
                started = SharingStarted.WhileSubscribed(STOP_TIMEOUT_MS),
                initialValue = StreamUiState.Loading
            )

    val allFoods: StateFlow<List<FoodItem>> = customFoodsState.map { state ->
        val customItems = if (state is StreamUiState.Success) {
            state.data.map { it.toFoodItem() }
        } else {
            emptyList()
        }
        customItems + IndianFoodCatalog.allFoods
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(STOP_TIMEOUT_MS),
        initialValue = IndianFoodCatalog.allFoods
    )

    private val _selectedDateKey = MutableStateFlow(todayDateKey())
    val selectedDateKey: StateFlow<String> = _selectedDateKey.asStateFlow()

    private val _searchQuery = MutableStateFlow("")
    val searchQuery: StateFlow<String> = _searchQuery.asStateFlow()

    private val _selectedCategory = MutableStateFlow<FoodCategory?>(null)
    val selectedCategory: StateFlow<FoodCategory?> = _selectedCategory.asStateFlow()

    private val _selectedFood = MutableStateFlow<FoodItem?>(null)
    val selectedFood: StateFlow<FoodItem?> = _selectedFood.asStateFlow()

    private val _selectedUnit = MutableStateFlow(QuantityUnit.GRAMS)
    val selectedUnit: StateFlow<QuantityUnit> = _selectedUnit.asStateFlow()

    private val _quantityInput = MutableStateFlow("100")
    val quantityInput: StateFlow<String> = _quantityInput.asStateFlow()

    private val _selectedMealType = MutableStateFlow(MealType.LUNCH)
    val selectedMealType: StateFlow<MealType> = _selectedMealType.asStateFlow()

    private val _visionState = MutableStateFlow<VisionUiState>(VisionUiState.Idle)
    val visionState: StateFlow<VisionUiState> = _visionState.asStateFlow()

    private val _actionMessage = MutableStateFlow<String?>(null)
    val actionMessage: StateFlow<String?> = _actionMessage.asStateFlow()

    val filteredFoods: StateFlow<List<FoodItem>> = combine(
        allFoods,
        _searchQuery,
        _selectedCategory
    ) { foods, query, category ->
        val q = query.trim().lowercase()
        foods.filter { item ->
            val catMatch = category == null || item.category == category
            val textMatch = q.isEmpty() ||
                item.name.lowercase().contains(q) ||
                item.hindiName.lowercase().contains(q) ||
                item.searchAliases.any { it.lowercase().contains(q) }
            catMatch && textMatch
        }
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(STOP_TIMEOUT_MS),
        initialValue = IndianFoodCatalog.allFoods
    )

    val autocompleteSuggestions: StateFlow<List<FoodItem>> = combine(
        allFoods,
        _searchQuery
    ) { foods, query ->
        val q = query.trim().lowercase()
        if (q.isEmpty()) {
            emptyList()
        } else {
            foods.filter { item ->
                item.name.lowercase().contains(q) ||
                    item.hindiName.lowercase().contains(q) ||
                    item.searchAliases.any { it.lowercase().contains(q) }
            }.take(6)
        }
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(STOP_TIMEOUT_MS),
        initialValue = emptyList()
    )

    val calculatedNutrition: StateFlow<CalculatedNutrition?> = combine(
        _selectedFood,
        _quantityInput,
        _selectedUnit
    ) { food, qtyStr, unit ->
        if (food == null) return@combine null
        val qty = qtyStr.toDoubleOrNull()?.coerceAtLeast(0.0) ?: 0.0
        NutritionCalculator.calculate(food, qty, unit)
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(STOP_TIMEOUT_MS),
        initialValue = null
    )

    val selectedDateLogs: StateFlow<List<MealLogRecord>> = combine(
        mealLogsState,
        _selectedDateKey
    ) { state, dateKey ->
        if (state is StreamUiState.Success) {
            state.data.filter { it.dateKey == dateKey }
        } else {
            emptyList()
        }
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(STOP_TIMEOUT_MS),
        initialValue = emptyList()
    )

    val selectedDateTotals: StateFlow<DailyTotals> = combine(
        selectedDateLogs,
        _selectedDateKey
    ) { logs, dateKey ->
        DailyTotals(
            dateKey = dateKey,
            calories = logs.sumOf { it.calories },
            proteinG = logs.sumOf { it.proteinG },
            carbsG = logs.sumOf { it.carbsG },
            fatG = logs.sumOf { it.fatG },
            fiberG = logs.sumOf { it.fiberG },
            sugarG = logs.sumOf { it.sugarG },
            mealCount = logs.size
        )
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(STOP_TIMEOUT_MS),
        initialValue = DailyTotals(todayDateKey())
    )

    val weeklyTotals: StateFlow<List<DailyTotals>> = mealLogsState.map { state ->
        val logs = if (state is StreamUiState.Success) state.data else emptyList()
        val byDate = logs.groupBy { it.dateKey }
        recentDateKeys(7).map { key ->
            val dayLogs = byDate[key].orEmpty()
            DailyTotals(
                dateKey = key,
                calories = dayLogs.sumOf { it.calories },
                proteinG = dayLogs.sumOf { it.proteinG },
                carbsG = dayLogs.sumOf { it.carbsG },
                fatG = dayLogs.sumOf { it.fatG },
                fiberG = dayLogs.sumOf { it.fiberG },
                sugarG = dayLogs.sumOf { it.sugarG },
                mealCount = dayLogs.size
            )
        }
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(STOP_TIMEOUT_MS),
        initialValue = recentDateKeys(7).map { DailyTotals(it) }
    )

    fun toggleLanguage() {
        val next = if (language.value == AppLanguage.ENGLISH) AppLanguage.HINDI else AppLanguage.ENGLISH
        viewModelScope.launch {
            prefsRepo.setLanguage(next)
        }
    }

    fun setDateKey(dateKey: String) {
        _selectedDateKey.value = dateKey
    }

    fun setSearchQuery(query: String) {
        _searchQuery.value = query
    }

    fun selectCategory(category: FoodCategory?) {
        _selectedCategory.value = category
    }

    fun selectFood(food: FoodItem) {
        _selectedFood.value = food
        if (food.category == FoodCategory.BEVERAGES) {
            _selectedUnit.value = QuantityUnit.ML
            _quantityInput.value = "150"
        } else if (food.category == FoodCategory.INDIAN_MEALS || food.category == FoodCategory.SNACKS_SWEETS) {
            _selectedUnit.value = QuantityUnit.PIECES
            _quantityInput.value = "1"
        } else {
            _selectedUnit.value = QuantityUnit.GRAMS
            _quantityInput.value = food.servingGrams.toInt().toString()
        }
    }

    fun clearSelectedFood() {
        _selectedFood.value = null
    }

    fun setUnit(unit: QuantityUnit) {
        _selectedUnit.value = unit
        _quantityInput.value = when (unit) {
            QuantityUnit.GRAMS -> "100"
            QuantityUnit.KILOGRAMS -> "0.5"
            QuantityUnit.ML -> "200"
            QuantityUnit.CUPS -> "1"
            QuantityUnit.PIECES -> "1"
        }
    }

    fun setQuantityInput(raw: String) {
        if (raw.isEmpty() || raw.matches(Regex("^\\d*\\.?\\d{0,2}$"))) {
            _quantityInput.value = raw
        }
    }

    fun setMealType(mealType: MealType) {
        _selectedMealType.value = mealType
    }

    fun clearActionMessage() {
        _actionMessage.value = null
    }

    fun logSelectedFoodToMeal() {
        val food = _selectedFood.value ?: return
        val qty = _quantityInput.value.toDoubleOrNull()
        val lang = language.value
        if (qty == null || qty <= 0.0) {
            _actionMessage.value = if (lang == AppLanguage.HINDI) "कृपया सही मात्रा दर्ज करें।" else "Please enter a valid positive quantity."
            return
        }
        val unit = _selectedUnit.value
        val calc = NutritionCalculator.calculate(food, qty, unit)
        val mealType = _selectedMealType.value
        val dateKey = _selectedDateKey.value

        viewModelScope.launch {
            val res = firestoreRepo.addMealLog(
                userId = currentUserId,
                food = food,
                mealType = mealType,
                dateKey = dateKey,
                unit = unit,
                quantityValue = qty,
                calculated = calc
            )
            _actionMessage.value = if (res.isSuccess) {
                if (lang == AppLanguage.HINDI) {
                    "${food.hindiName} (${mealType.hi}) में जोड़ा गया!"
                } else {
                    "Added ${food.name} to ${mealType.en}!"
                }
            } else {
                res.exceptionOrNull()?.localizedMessage ?: "Failed to save meal entry."
            }
        }
    }

    fun logCatalogFoodQuick(food: FoodItem, quantity: Double, unit: QuantityUnit, mealType: MealType) {
        val lang = language.value
        val calc = NutritionCalculator.calculate(food, quantity, unit)
        viewModelScope.launch {
            val res = firestoreRepo.addMealLog(
                userId = currentUserId,
                food = food,
                mealType = mealType,
                dateKey = _selectedDateKey.value,
                unit = unit,
                quantityValue = quantity,
                calculated = calc
            )
            _actionMessage.value = if (res.isSuccess) {
                if (lang == AppLanguage.HINDI) "${food.hindiName} जोड़ा गया!" else "Added ${food.name} to ${mealType.en}!"
            } else {
                res.exceptionOrNull()?.localizedMessage ?: "Failed to add food."
            }
        }
    }

    fun updateMealLog(log: MealLogRecord, newQuantity: Double, newUnit: QuantityUnit, newMealType: MealType) {
        if (newQuantity <= 0.0) return
        val catalogItem = allFoods.value.firstOrNull { it.id == log.foodId }
        val calc: CalculatedNutrition = if (catalogItem != null) {
            NutritionCalculator.calculate(catalogItem, newQuantity, newUnit)
        } else {
            val prevQty = log.quantityValue.coerceAtLeast(0.01)
            val prevGrams = log.gramsEquivalent.coerceAtLeast(1.0)
            val factor = newQuantity / prevQty
            CalculatedNutrition(
                gramsEquivalent = prevGrams * factor,
                scaled = NutrientProfile(
                    calories = log.calories * factor,
                    proteinG = log.proteinG * factor,
                    carbsG = log.carbsG * factor,
                    fatG = log.fatG * factor,
                    fiberG = log.fiberG * factor,
                    sugarG = log.sugarG * factor,
                    calciumMg = log.calciumMg?.times(factor),
                    ironMg = log.ironMg?.times(factor),
                    potassiumMg = log.potassiumMg?.times(factor),
                    sodiumMg = log.sodiumMg?.times(factor)
                )
            )
        }

        viewModelScope.launch {
            val res = firestoreRepo.updateMealLog(
                userId = currentUserId,
                logId = log.id,
                mealType = newMealType,
                unit = newUnit,
                quantityValue = newQuantity,
                gramsEquivalent = calc.gramsEquivalent,
                calories = calc.scaled.calories,
                proteinG = calc.scaled.proteinG,
                carbsG = calc.scaled.carbsG,
                fatG = calc.scaled.fatG,
                fiberG = calc.scaled.fiberG,
                sugarG = calc.scaled.sugarG,
                calciumMg = calc.scaled.calciumMg,
                ironMg = calc.scaled.ironMg,
                potassiumMg = calc.scaled.potassiumMg,
                sodiumMg = calc.scaled.sodiumMg
            )
            if (res.isFailure) {
                _actionMessage.value = res.exceptionOrNull()?.localizedMessage ?: "Failed to update meal log."
            }
        }
    }

    fun deleteMealLog(logId: String) {
        viewModelScope.launch {
            val res = firestoreRepo.deleteMealLog(currentUserId, logId)
            if (res.isFailure) {
                _actionMessage.value = res.exceptionOrNull()?.localizedMessage ?: "Failed to delete meal log."
            }
        }
    }

    fun addCustomFood(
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
    ) {
        val lang = language.value
        viewModelScope.launch {
            val res = firestoreRepo.addCustomFood(
                userId = currentUserId,
                name = name,
                hindiName = hindiName,
                category = category,
                foodState = foodState,
                servingLabel = servingLabel,
                servingGrams = servingGrams,
                caloriesPer100g = caloriesPer100g,
                proteinPer100g = proteinPer100g,
                carbsPer100g = carbsPer100g,
                fatPer100g = fatPer100g,
                fiberPer100g = fiberPer100g,
                sugarPer100g = sugarPer100g,
                calciumMg = calciumMg,
                ironMg = ironMg,
                potassiumMg = potassiumMg,
                sodiumMg = sodiumMg,
                source = source
            )
            _actionMessage.value = if (res.isSuccess) {
                if (lang == AppLanguage.HINDI) "कस्टम खाद्य पदार्थ सहेजा गया!" else "Custom food saved!"
            } else {
                res.exceptionOrNull()?.localizedMessage ?: "Failed to save custom food."
            }
        }
    }

    fun deleteCustomFood(foodId: String) {
        viewModelScope.launch {
            firestoreRepo.deleteCustomFood(currentUserId, foodId)
        }
    }

    fun updateDailyGoals(calories: Double, proteinG: Double, carbsG: Double, fatG: Double, fiberG: Double) {
        viewModelScope.launch {
            prefsRepo.updateGoals(calories, proteinG, carbsG, fatG, fiberG)
            val lang = language.value
            _actionMessage.value = if (lang == AppLanguage.HINDI) "दैनिक लक्ष्य अपडेट किए गए!" else "Daily targets updated!"
        }
    }

    fun analyzeFoodPhoto(bitmap: Bitmap) {
        val lang = language.value
        viewModelScope.launch {
            _visionState.value = VisionUiState.Loading
            try {
                val scaledBitmap = withContext(Dispatchers.Default) {
                    scaleDownBitmap(bitmap, maxDim = 1024)
                }
                val result = visionRepo.identifyFoodsInImage(
                    bitmap = scaledBitmap,
                    catalog = allFoods.value,
                    isHindi = lang == AppLanguage.HINDI
                )
                _visionState.value = VisionUiState.Success(result)
            } catch (e: TimeoutCancellationException) {
                Log.e(TAG, "Food vision timed out", e)
                _visionState.value = VisionUiState.Error(
                    if (lang == AppLanguage.HINDI) "फ़ोटो विश्लेषण का समय समाप्त हो गया। कृपया पुनः प्रयास करें।"
                    else "Photo analysis timed out. Please try again."
                )
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                Log.e(TAG, "Food vision failed", e)
                _visionState.value = VisionUiState.Error(
                    e.localizedMessage ?: "Could not analyze food photo."
                )
            }
        }
    }

    fun resetVisionState() {
        _visionState.value = VisionUiState.Idle
    }

    private fun scaleDownBitmap(source: Bitmap, maxDim: Int): Bitmap {
        val width = source.width
        val height = source.height
        if (width <= maxDim && height <= maxDim) return source
        val ratio = minOf(maxDim.toFloat() / width, maxDim.toFloat() / height)
        val newW = (width * ratio).toInt().coerceAtLeast(1)
        val newH = (height * ratio).toInt().coerceAtLeast(1)
        return Bitmap.createScaledBitmap(source, newW, newH, true)
    }
}
