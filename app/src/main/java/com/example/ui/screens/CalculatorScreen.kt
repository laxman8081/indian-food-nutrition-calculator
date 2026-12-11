package com.example.ui.screens

import androidx.activity.compose.BackHandler
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.rounded.Add
import androidx.compose.material.icons.rounded.AddCircleOutline
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.Clear
import androidx.compose.material.icons.rounded.DeleteOutline
import androidx.compose.material.icons.rounded.Search
import androidx.compose.material.icons.rounded.Verified
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Tab
import androidx.compose.material3.TabRow
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.data.model.AppLanguage
import com.example.data.model.CalculatedNutrition
import com.example.data.model.DataConfidence
import com.example.data.model.FoodCategory
import com.example.data.model.FoodItem
import com.example.data.model.FoodState
import com.example.data.model.MealType
import com.example.data.model.NutrientProfile
import com.example.data.model.QuantityUnit
import com.example.data.model.formatNutrientValue
import com.example.ui.components.CategoryIconBadge
import com.example.ui.components.categoryIcon
import com.example.ui.strings.S
import kotlin.math.roundToInt

@Composable
fun CalculatorScreen(
    language: AppLanguage,
    searchQuery: String,
    selectedCategory: FoodCategory?,
    filteredFoods: List<FoodItem>,
    suggestions: List<FoodItem>,
    selectedFood: FoodItem?,
    selectedUnit: QuantityUnit,
    quantityInput: String,
    selectedMealType: MealType,
    calculatedNutrition: CalculatedNutrition?,
    onSearchQueryChange: (String) -> Unit,
    onSelectCategory: (FoodCategory?) -> Unit,
    onSelectFood: (FoodItem) -> Unit,
    onClearSelectedFood: () -> Unit,
    onSelectUnit: (QuantityUnit) -> Unit,
    onQuantityChange: (String) -> Unit,
    onSelectMealType: (MealType) -> Unit,
    onLogFood: () -> Unit,
    onAddCustomFood: (
        name: String, hindiName: String, category: FoodCategory, state: FoodState,
        servingLabel: String, servingGrams: Double, kcal: Double, p: Double, c: Double,
        f: Double, fiber: Double, sugar: Double, ca: Double?, fe: Double?, k: Double?, na: Double?, source: String
    ) -> Unit,
    onDeleteCustomFood: (String) -> Unit
) {
    val isHindi = language == AppLanguage.HINDI
    var showAddFoodDialog by remember { mutableStateOf(false) }

    if (selectedFood != null) {
        BackHandler { onClearSelectedFood() }
        FoodDetailCalculatorView(
            food = selectedFood,
            language = language,
            selectedUnit = selectedUnit,
            quantityInput = quantityInput,
            selectedMealType = selectedMealType,
            calculated = calculatedNutrition,
            onBack = onClearSelectedFood,
            onSelectUnit = onSelectUnit,
            onQuantityChange = onQuantityChange,
            onSelectMealType = onSelectMealType,
            onLogFood = onLogFood,
            onDeleteCustomFood = if (selectedFood.isCustomEntry) {
                {
                    onDeleteCustomFood(selectedFood.id)
                    onClearSelectedFood()
                }
            } else null
        )
        return
    }

    Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.TopCenter) {
        LazyColumn(
            modifier = Modifier
                .widthIn(max = 820.dp)
                .fillMaxSize(),
            contentPadding = PaddingValues(start = 16.dp, end = 16.dp, top = 12.dp, bottom = 88.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            item {
                OutlinedTextField(
                    value = searchQuery,
                    onValueChange = onSearchQueryChange,
                    placeholder = { Text(S.searchHint(language)) },
                    leadingIcon = { Icon(Icons.Rounded.Search, contentDescription = null, tint = MaterialTheme.colorScheme.primary) },
                    trailingIcon = {
                        if (searchQuery.isNotEmpty()) {
                            IconButton(onClick = { onSearchQueryChange("") }) {
                                Icon(Icons.Rounded.Clear, contentDescription = "Clear search")
                            }
                        }
                    },
                    singleLine = true,
                    shape = RoundedCornerShape(16.dp),
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("food_search_input")
                )
            }

            // Live search suggestions while typing
            item {
                AnimatedVisibility(visible = searchQuery.isNotBlank() && suggestions.isNotEmpty()) {
                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(16.dp),
                        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.35f)),
                        border = BorderStroke(1.dp, MaterialTheme.colorScheme.primary.copy(alpha = 0.25f))
                    ) {
                        Column(modifier = Modifier.padding(10.dp)) {
                            Text(
                                text = if (isHindi) "त्वरित सुझाव" else "Quick Suggestions",
                                style = MaterialTheme.typography.labelMedium,
                                color = MaterialTheme.colorScheme.primary,
                                fontWeight = FontWeight.Bold
                            )
                            Spacer(Modifier.height(6.dp))
                            LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                                items(suggestions, key = { "sug_${it.id}" }) { item ->
                                    Surface(
                                        modifier = Modifier
                                            .clip(RoundedCornerShape(12.dp))
                                            .clickable { onSelectFood(item) },
                                        shape = RoundedCornerShape(12.dp),
                                        color = MaterialTheme.colorScheme.surface,
                                        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline)
                                    ) {
                                        Row(
                                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 8.dp),
                                            verticalAlignment = Alignment.CenterVertically
                                        ) {
                                            Text(
                                                text = item.displayName(language),
                                                style = MaterialTheme.typography.labelLarge,
                                                fontWeight = FontWeight.SemiBold
                                            )
                                            Spacer(Modifier.width(6.dp))
                                            Text(
                                                text = "${item.nutrientsPer100g.calories.roundToInt()} kcal",
                                                style = MaterialTheme.typography.labelSmall,
                                                color = MaterialTheme.colorScheme.primary
                                            )
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }

            // Category chips
            item {
                LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    item {
                        FilterChip(
                            selected = selectedCategory == null,
                            onClick = { onSelectCategory(null) },
                            label = { Text(S.allCategories(language)) },
                            colors = FilterChipDefaults.filterChipColors(
                                selectedContainerColor = MaterialTheme.colorScheme.primary,
                                selectedLabelColor = MaterialTheme.colorScheme.onPrimary
                            )
                        )
                    }
                    items(FoodCategory.entries) { cat ->
                        FilterChip(
                            selected = selectedCategory == cat,
                            onClick = { onSelectCategory(if (selectedCategory == cat) null else cat) },
                            leadingIcon = {
                                Icon(
                                    imageVector = categoryIcon(cat),
                                    contentDescription = null,
                                    modifier = Modifier.size(16.dp)
                                )
                            },
                            label = { Text(cat.label(language)) },
                            colors = FilterChipDefaults.filterChipColors(
                                selectedContainerColor = MaterialTheme.colorScheme.primary,
                                selectedLabelColor = MaterialTheme.colorScheme.onPrimary,
                                selectedLeadingIconColor = MaterialTheme.colorScheme.onPrimary
                            )
                        )
                    }
                }
            }

            item {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = if (isHindi) "${filteredFoods.size} खाद्य पदार्थ मिले" else "${filteredFoods.size} foods available",
                        style = MaterialTheme.typography.labelMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                    OutlinedButton(
                        onClick = { showAddFoodDialog = true },
                        modifier = Modifier.testTag("add_custom_food_button")
                    ) {
                        Icon(Icons.Rounded.Add, contentDescription = null, modifier = Modifier.size(16.dp))
                        Spacer(Modifier.width(4.dp))
                        Text(S.addCustomFood(language))
                    }
                }
            }

            items(filteredFoods, key = { it.id }) { food ->
                FoodCatalogCard(
                    food = food,
                    language = language,
                    onClick = { onSelectFood(food) }
                )
            }
        }

        FloatingActionButton(
            onClick = { showAddFoodDialog = true },
            containerColor = MaterialTheme.colorScheme.primary,
            contentColor = MaterialTheme.colorScheme.onPrimary,
            modifier = Modifier
                .align(Alignment.BottomEnd)
                .padding(16.dp)
        ) {
            Icon(Icons.Rounded.Add, contentDescription = S.addCustomFood(language))
        }
    }

    if (showAddFoodDialog) {
        AddCustomFoodDialog(
            language = language,
            onDismiss = { showAddFoodDialog = false },
            onSubmit = { n, hn, cat, st, sl, sg, k, p, c, f, fib, sug, ca, fe, pot, sod, src ->
                onAddCustomFood(n, hn, cat, st, sl, sg, k, p, c, f, fib, sug, ca, fe, pot, sod, src)
                showAddFoodDialog = false
            }
        )
    }
}

@Composable
private fun FoodCatalogCard(
    food: FoodItem,
    language: AppLanguage,
    onClick: () -> Unit
) {
    val isHindi = language == AppLanguage.HINDI
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .testTag("food_card_${food.id}")
            .clip(RoundedCornerShape(18.dp))
            .clickable(onClick = onClick),
        shape = RoundedCornerShape(18.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        elevation = CardDefaults.cardElevation(defaultElevation = 1.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(14.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            CategoryIconBadge(category = food.category, sizeDp = 44)
            Spacer(Modifier.width(12.dp))
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = food.displayName(language),
                    style = MaterialTheme.typography.titleSmall,
                    fontWeight = FontWeight.Bold,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
                Text(
                    text = food.secondaryName(language),
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
                Spacer(Modifier.height(4.dp))
                Row(
                    horizontalArrangement = Arrangement.spacedBy(6.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Surface(
                        shape = RoundedCornerShape(6.dp),
                        color = MaterialTheme.colorScheme.surfaceVariant
                    ) {
                        Text(
                            text = food.foodState.label(language),
                            style = MaterialTheme.typography.labelSmall,
                            modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
                        )
                    }
                    Text(
                        text = if (isHindi) food.defaultServingHindi else food.defaultServingLabel,
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                }
            }
            Spacer(Modifier.width(8.dp))
            Column(horizontalAlignment = Alignment.End) {
                Text(
                    text = "${food.nutrientsPer100g.calories.roundToInt()} kcal",
                    style = MaterialTheme.typography.titleSmall,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.primary
                )
                Text(
                    text = S.per100g(language),
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
                Text(
                    text = "P ${String.format("%.1f", food.nutrientsPer100g.proteinG)}g",
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.secondary
                )
            }
        }
    }
}

@Composable
fun FoodDetailCalculatorView(
    food: FoodItem,
    language: AppLanguage,
    selectedUnit: QuantityUnit,
    quantityInput: String,
    selectedMealType: MealType,
    calculated: CalculatedNutrition?,
    onBack: () -> Unit,
    onSelectUnit: (QuantityUnit) -> Unit,
    onQuantityChange: (String) -> Unit,
    onSelectMealType: (MealType) -> Unit,
    onLogFood: () -> Unit,
    onDeleteCustomFood: (() -> Unit)? = null
) {
    val isHindi = language == AppLanguage.HINDI
    var tabIndex by remember { mutableIntStateOf(0) } // 0 = Selected Qty, 1 = Per 100g
    val displayProfile: NutrientProfile = if (tabIndex == 0 && calculated != null) {
        calculated.scaled
    } else {
        food.nutrientsPer100g
    }

    Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.TopCenter) {
        Column(
            modifier = Modifier
                .widthIn(max = 820.dp)
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 16.dp, vertical = 10.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            // Back + Title Header
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
            ) {
                IconButton(
                    onClick = onBack,
                    modifier = Modifier.size(48.dp)
                ) {
                    Icon(Icons.AutoMirrored.Rounded.ArrowBack, contentDescription = "Back")
                }
                Spacer(Modifier.width(4.dp))
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = food.displayName(language),
                        style = MaterialTheme.typography.titleLarge,
                        fontWeight = FontWeight.Bold
                    )
                    Text(
                        text = food.secondaryName(language),
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
                if (onDeleteCustomFood != null) {
                    IconButton(onClick = onDeleteCustomFood, modifier = Modifier.size(48.dp)) {
                        Icon(Icons.Rounded.DeleteOutline, contentDescription = "Delete custom food", tint = MaterialTheme.colorScheme.error)
                    }
                }
            }

            // Source, State, Confidence Badges
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Surface(
                    shape = RoundedCornerShape(50),
                    color = MaterialTheme.colorScheme.primaryContainer
                ) {
                    Row(
                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 5.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(
                            imageVector = if (food.confidence == DataConfidence.VERIFIED) Icons.Rounded.Verified else Icons.Rounded.CheckCircle,
                            contentDescription = null,
                            tint = MaterialTheme.colorScheme.primary,
                            modifier = Modifier.size(14.dp)
                        )
                        Spacer(Modifier.width(4.dp))
                        Text(
                            text = food.confidence.label(language),
                            style = MaterialTheme.typography.labelSmall,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.onPrimaryContainer
                        )
                    }
                }
                Surface(
                    shape = RoundedCornerShape(50),
                    color = MaterialTheme.colorScheme.surfaceVariant
                ) {
                    Text(
                        text = food.foodState.label(language),
                        style = MaterialTheme.typography.labelSmall,
                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 5.dp)
                    )
                }
                Text(
                    text = "${S.sourceLabel(language)}: ${food.source}",
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
            }

            // Quantity & Unit Calculator Card
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(20.dp),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
            ) {
                Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = S.quantity(language) + " & " + S.unit(language),
                            style = MaterialTheme.typography.titleSmall,
                            fontWeight = FontWeight.Bold
                        )
                        if (calculated != null) {
                            Text(
                                text = "≈ ${calculated.gramsEquivalent.roundToInt()} g",
                                style = MaterialTheme.typography.labelLarge,
                                color = MaterialTheme.colorScheme.primary,
                                fontWeight = FontWeight.Bold
                            )
                        }
                    }

                    OutlinedTextField(
                        value = quantityInput,
                        onValueChange = onQuantityChange,
                        label = { Text(S.quantity(language)) },
                        suffix = { Text(selectedUnit.shortLabel(language)) },
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal),
                        singleLine = true,
                        modifier = Modifier
                            .fillMaxWidth()
                            .testTag("calculator_quantity_input")
                    )

                    LazyRow(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                        items(QuantityUnit.entries) { u ->
                            FilterChip(
                                selected = selectedUnit == u,
                                onClick = { onSelectUnit(u) },
                                label = { Text(u.label(language)) },
                                colors = FilterChipDefaults.filterChipColors(
                                    selectedContainerColor = MaterialTheme.colorScheme.primary,
                                    selectedLabelColor = MaterialTheme.colorScheme.onPrimary
                                )
                            )
                        }
                    }

                    // Quick presets
                    val presets = when (selectedUnit) {
                        QuantityUnit.GRAMS -> listOf("50", "100", "150", "200")
                        QuantityUnit.KILOGRAMS -> listOf("0.25", "0.5", "1")
                        QuantityUnit.ML -> listOf("100", "150", "200", "250")
                        QuantityUnit.CUPS -> listOf("0.5", "1", "1.5", "2")
                        QuantityUnit.PIECES -> listOf("1", "2", "3", "4")
                    }
                    LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        items(presets) { p ->
                            OutlinedButton(
                                onClick = { onQuantityChange(p) },
                                contentPadding = PaddingValues(horizontal = 12.dp, vertical = 4.dp),
                                shape = RoundedCornerShape(10.dp)
                            ) {
                                Text("$p ${selectedUnit.shortLabel(language)}", style = MaterialTheme.typography.labelMedium)
                            }
                        }
                    }

                    Text(text = S.mealSlot(language), style = MaterialTheme.typography.labelMedium, fontWeight = FontWeight.SemiBold)
                    LazyRow(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                        items(MealType.entries) { meal ->
                            FilterChip(
                                selected = selectedMealType == meal,
                                onClick = { onSelectMealType(meal) },
                                label = { Text(meal.label(language)) }
                            )
                        }
                    }

                    Button(
                        onClick = onLogFood,
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(50.dp)
                            .testTag("add_to_meal_button"),
                        shape = RoundedCornerShape(14.dp)
                    ) {
                        Icon(Icons.Rounded.AddCircleOutline, contentDescription = null)
                        Spacer(Modifier.width(8.dp))
                        Text(
                            text = "${S.addToMeal(language)} (${selectedMealType.label(language)})",
                            style = MaterialTheme.typography.titleSmall,
                            fontWeight = FontWeight.Bold
                        )
                    }
                }
            }

            // Toggle between Selected Quantity & Per 100g
            TabRow(
                selectedTabIndex = tabIndex,
                containerColor = MaterialTheme.colorScheme.surfaceVariant,
                modifier = Modifier.clip(RoundedCornerShape(14.dp))
            ) {
                Tab(
                    selected = tabIndex == 0,
                    onClick = { tabIndex = 0 },
                    text = {
                        Text(
                            text = "${S.forSelectedQty(language)} (${calculated?.gramsEquivalent?.roundToInt() ?: 0}g)",
                            fontWeight = FontWeight.SemiBold
                        )
                    }
                )
                Tab(
                    selected = tabIndex == 1,
                    onClick = { tabIndex = 1 },
                    text = {
                        Text(
                            text = S.per100g(language),
                            fontWeight = FontWeight.SemiBold
                        )
                    }
                )
            }

            // Macros Card
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(20.dp),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
            ) {
                Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    NutrientRowItem(S.calories(language), "${displayProfile.calories.roundToInt()} kcal", highlight = true)
                    HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant)
                    NutrientRowItem(S.protein(language), formatNutrientValue(displayProfile.proteinG, "g", language))
                    NutrientRowItem(S.carbs(language), formatNutrientValue(displayProfile.carbsG, "g", language))
                    NutrientRowItem(S.fat(language), formatNutrientValue(displayProfile.fatG, "g", language))
                    NutrientRowItem(S.fiber(language), formatNutrientValue(displayProfile.fiberG, "g", language))
                    NutrientRowItem(S.sugar(language), formatNutrientValue(displayProfile.sugarG, "g", language))
                }
            }

            // Minerals Card
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(20.dp),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
            ) {
                Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Text(S.minerals(language), style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.primary)
                    NutrientRowItem(S.calcium(language), formatNutrientValue(displayProfile.calciumMg, "mg", language))
                    NutrientRowItem(S.iron(language), formatNutrientValue(displayProfile.ironMg, "mg", language))
                    NutrientRowItem(S.potassium(language), formatNutrientValue(displayProfile.potassiumMg, "mg", language))
                    NutrientRowItem(S.sodium(language), formatNutrientValue(displayProfile.sodiumMg, "mg", language))
                }
            }

            // Vitamins Card (A, B1, B2, B3, B6, B12, C, D, E, K)
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(20.dp),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
            ) {
                Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Text(S.vitamins(language), style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.primary)
                    NutrientRowItem("Vitamin A", formatNutrientValue(displayProfile.vitaminAMcg, "µg", language))
                    NutrientRowItem("Vitamin B1 (Thiamine)", formatNutrientValue(displayProfile.vitaminB1Mg, "mg", language))
                    NutrientRowItem("Vitamin B2 (Riboflavin)", formatNutrientValue(displayProfile.vitaminB2Mg, "mg", language))
                    NutrientRowItem("Vitamin B3 (Niacin)", formatNutrientValue(displayProfile.vitaminB3Mg, "mg", language))
                    NutrientRowItem("Vitamin B6", formatNutrientValue(displayProfile.vitaminB6Mg, "mg", language))
                    NutrientRowItem("Vitamin B12", formatNutrientValue(displayProfile.vitaminB12Mcg, "µg", language))
                    NutrientRowItem("Vitamin C", formatNutrientValue(displayProfile.vitaminCMg, "mg", language))
                    NutrientRowItem("Vitamin D", formatNutrientValue(displayProfile.vitaminDMcg, "µg", language))
                    NutrientRowItem("Vitamin E", formatNutrientValue(displayProfile.vitaminEMg, "mg", language))
                    NutrientRowItem("Vitamin K", formatNutrientValue(displayProfile.vitaminKMcg, "µg", language))
                }
            }

            val note = if (isHindi) food.recipeNotesHindi ?: food.recipeNotes else food.recipeNotes
            if (!note.isNullOrBlank()) {
                Surface(
                    shape = RoundedCornerShape(16.dp),
                    color = MaterialTheme.colorScheme.tertiaryContainer.copy(alpha = 0.5f),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(modifier = Modifier.padding(14.dp)) {
                        Text(S.recipeNotes(language), style = MaterialTheme.typography.labelLarge, fontWeight = FontWeight.Bold)
                        Spacer(Modifier.height(4.dp))
                        Text(note, style = MaterialTheme.typography.bodySmall)
                    }
                }
            }
        }
    }
}

@Composable
private fun NutrientRowItem(label: String, value: String, highlight: Boolean = false) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(
            text = label,
            style = if (highlight) MaterialTheme.typography.titleSmall else MaterialTheme.typography.bodyMedium,
            fontWeight = if (highlight) FontWeight.Bold else FontWeight.Normal,
            color = MaterialTheme.colorScheme.onSurface
        )
        Text(
            text = value,
            style = if (highlight) MaterialTheme.typography.titleMedium else MaterialTheme.typography.bodyMedium,
            fontWeight = FontWeight.SemiBold,
            color = if (value == "Data unavailable" || value == "डेटा उपलब्ध नहीं") {
                MaterialTheme.colorScheme.onSurfaceVariant
            } else if (highlight) {
                MaterialTheme.colorScheme.primary
            } else {
                MaterialTheme.colorScheme.onSurface
            }
        )
    }
}

@Composable
private fun AddCustomFoodDialog(
    language: AppLanguage,
    onDismiss: () -> Unit,
    onSubmit: (
        name: String, hindiName: String, category: FoodCategory, state: FoodState,
        servingLabel: String, servingGrams: Double, kcal: Double, p: Double, c: Double,
        f: Double, fiber: Double, sugar: Double, ca: Double?, fe: Double?, k: Double?, na: Double?, source: String
    ) -> Unit
) {
    val isHindi = language == AppLanguage.HINDI
    var name by remember { mutableStateOf("") }
    var hindiName by remember { mutableStateOf("") }
    var category by remember { mutableStateOf(FoodCategory.INDIAN_MEALS) }
    var foodState by remember { mutableStateOf(FoodState.PREPARED) }
    var servingLabel by remember { mutableStateOf("1 bowl (150g)") }
    var servingGrams by remember { mutableStateOf("150") }
    var kcal by remember { mutableStateOf("") }
    var protein by remember { mutableStateOf("") }
    var carbs by remember { mutableStateOf("") }
    var fat by remember { mutableStateOf("") }
    var fiber by remember { mutableStateOf("") }
    var sugar by remember { mutableStateOf("") }
    var calcium by remember { mutableStateOf("") }
    var iron by remember { mutableStateOf("") }
    var source by remember { mutableStateOf("Homemade / Regional Recipe") }

    AlertDialog(
        onDismissRequest = onDismiss,
        title = {
            Text(
                text = if (isHindi) "नया खाद्य पदार्थ जोड़ें (प्रति 100 ग्राम)" else "Add Custom Food (Per 100g)",
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold
            )
        },
        text = {
            Column(
                modifier = Modifier.verticalScroll(rememberScrollState()),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                OutlinedTextField(
                    value = name,
                    onValueChange = { name = it },
                    label = { Text(if (isHindi) "अंग्रेज़ी नाम *" else "Food Name (English) *") },
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth()
                )
                OutlinedTextField(
                    value = hindiName,
                    onValueChange = { hindiName = it },
                    label = { Text(if (isHindi) "हिंदी नाम" else "Hindi Name (हिंदी)") },
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth()
                )
                Text(if (isHindi) "श्रेणी" else "Category", style = MaterialTheme.typography.labelMedium)
                LazyRow(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                    items(FoodCategory.entries) { cat ->
                        FilterChip(
                            selected = category == cat,
                            onClick = { category = cat },
                            label = { Text(cat.label(language)) }
                        )
                    }
                }
                Text(if (isHindi) "स्थिति (कच्चा/पका)" else "State", style = MaterialTheme.typography.labelMedium)
                LazyRow(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                    items(FoodState.entries) { st ->
                        FilterChip(
                            selected = foodState == st,
                            onClick = { foodState = st },
                            label = { Text(st.label(language)) }
                        )
                    }
                }
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    OutlinedTextField(
                        value = servingLabel,
                        onValueChange = { servingLabel = it },
                        label = { Text(if (isHindi) "सर्विंग नाम" else "Serving Label") },
                        singleLine = true,
                        modifier = Modifier.weight(1f)
                    )
                    OutlinedTextField(
                        value = servingGrams,
                        onValueChange = { servingGrams = it },
                        label = { Text(if (isHindi) "ग्राम" else "Grams") },
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal),
                        singleLine = true,
                        modifier = Modifier.width(90.dp)
                    )
                }
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    OutlinedTextField(
                        value = kcal,
                        onValueChange = { kcal = it },
                        label = { Text("kcal/100g *") },
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal),
                        singleLine = true,
                        modifier = Modifier.weight(1f)
                    )
                    OutlinedTextField(
                        value = protein,
                        onValueChange = { protein = it },
                        label = { Text("Protein (g)") },
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal),
                        singleLine = true,
                        modifier = Modifier.weight(1f)
                    )
                }
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    OutlinedTextField(
                        value = carbs,
                        onValueChange = { carbs = it },
                        label = { Text("Carbs (g)") },
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal),
                        singleLine = true,
                        modifier = Modifier.weight(1f)
                    )
                    OutlinedTextField(
                        value = fat,
                        onValueChange = { fat = it },
                        label = { Text("Fat (g)") },
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal),
                        singleLine = true,
                        modifier = Modifier.weight(1f)
                    )
                }
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    OutlinedTextField(
                        value = fiber,
                        onValueChange = { fiber = it },
                        label = { Text("Fibre (g)") },
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal),
                        singleLine = true,
                        modifier = Modifier.weight(1f)
                    )
                    OutlinedTextField(
                        value = sugar,
                        onValueChange = { sugar = it },
                        label = { Text("Sugar (g)") },
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal),
                        singleLine = true,
                        modifier = Modifier.weight(1f)
                    )
                }
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    OutlinedTextField(
                        value = calcium,
                        onValueChange = { calcium = it },
                        label = { Text("Ca (mg)") },
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal),
                        singleLine = true,
                        modifier = Modifier.weight(1f)
                    )
                    OutlinedTextField(
                        value = iron,
                        onValueChange = { iron = it },
                        label = { Text("Iron (mg)") },
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal),
                        singleLine = true,
                        modifier = Modifier.weight(1f)
                    )
                }
                OutlinedTextField(
                    value = source,
                    onValueChange = { source = it },
                    label = { Text(S.sourceLabel(language)) },
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth()
                )
            }
        },
        confirmButton = {
            val isValid = name.isNotBlank() && (kcal.toDoubleOrNull() != null)
            Button(
                enabled = isValid,
                onClick = {
                    onSubmit(
                        name,
                        hindiName,
                        category,
                        foodState,
                        servingLabel.ifBlank { "1 serving" },
                        servingGrams.toDoubleOrNull()?.coerceIn(1.0, 5000.0) ?: 100.0,
                        kcal.toDoubleOrNull()?.coerceIn(0.0, 1000.0) ?: 0.0,
                        protein.toDoubleOrNull() ?: 0.0,
                        carbs.toDoubleOrNull() ?: 0.0,
                        fat.toDoubleOrNull() ?: 0.0,
                        fiber.toDoubleOrNull() ?: 0.0,
                        sugar.toDoubleOrNull() ?: 0.0,
                        calcium.toDoubleOrNull(),
                        iron.toDoubleOrNull(),
                        null,
                        null,
                        source
                    )
                }
            ) {
                Text(if (isHindi) "सहेजें" else "Save Food")
            }
        },
        dismissButton = {
            OutlinedButton(onClick = onDismiss) {
                Text(if (isHindi) "रद्द करें" else "Cancel")
            }
        }
    )
}
