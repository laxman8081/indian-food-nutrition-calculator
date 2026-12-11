package com.example

import com.example.data.catalog.IndianFoodCatalog
import com.example.data.model.AppLanguage
import com.example.data.model.FoodCategory
import com.example.data.model.NutritionCalculator
import com.example.data.model.QuantityUnit
import com.example.data.model.formatNutrientValue
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test

class NutritionCalculatorTest {

    @Test
    fun `catalog includes all nine standard categories with bilingual names`() {
        val foods = IndianFoodCatalog.allFoods
        val requiredCategories = listOf(
            FoodCategory.FRUITS,
            FoodCategory.VEGETABLES,
            FoodCategory.INDIAN_MEALS,
            FoodCategory.DAIRY,
            FoodCategory.PULSES_GRAINS,
            FoodCategory.NUTS_SEEDS,
            FoodCategory.NON_VEG,
            FoodCategory.SNACKS_SWEETS,
            FoodCategory.BEVERAGES
        )
        requiredCategories.forEach { category ->
            val items = foods.filter { it.category == category }
            assertTrue("Expected foods for $category", items.isNotEmpty())
            items.forEach { item ->
                assertTrue("English name blank for ${item.id}", item.name.isNotBlank())
                assertTrue("Hindi name blank for ${item.id}", item.hindiName.isNotBlank())
                assertTrue("Source blank for ${item.id}", item.source.isNotBlank())
            }
        }
    }

    @Test
    fun `unit conversions scale nutrition deterministically across units`() {
        val roti = IndianFoodCatalog.findById("meal_roti_wheat")
        assertNotNull(roti)
        roti!!

        // 1 piece roti = 35g servingGrams
        val twoPieces = NutritionCalculator.calculate(roti, 2.0, QuantityUnit.PIECES)
        assertEquals(70.0, twoPieces.gramsEquivalent, 0.01)
        val expectedCalories = ((roti.nutrientsPer100g.calories * 0.7) * 10.0).toInt() / 10.0
        assertEquals(expectedCalories, twoPieces.scaled.calories, 0.5)

        // 0.25 kg = 250g
        val quarterKg = NutritionCalculator.calculate(roti, 0.25, QuantityUnit.KILOGRAMS)
        assertEquals(250.0, quarterKg.gramsEquivalent, 0.01)

        // 100g exact match
        val hundredGrams = NutritionCalculator.calculate(roti, 100.0, QuantityUnit.GRAMS)
        assertEquals(roti.nutrientsPer100g.calories, hundredGrams.scaled.calories, 0.1)
    }

    @Test
    fun `ml and cups respect food density and cup grams`() {
        val milk = IndianFoodCatalog.findById("dairy_milk_cow")!!
        val twoHundredMl = NutritionCalculator.calculate(milk, 200.0, QuantityUnit.ML)
        assertEquals(206.0, twoHundredMl.gramsEquivalent, 0.01)

        val dal = IndianFoodCatalog.findById("meal_dal_toor_cooked")!!
        val oneCup = NutritionCalculator.calculate(dal, 1.0, QuantityUnit.CUPS)
        assertEquals(dal.cupGrams, oneCup.gramsEquivalent, 0.01)
    }

    @Test
    fun `unavailable vitamins stay null and format with localized fallback`() {
        val poha = IndianFoodCatalog.findById("meal_poha")!!
        assertNull(poha.nutrientsPer100g.vitaminDMcg)
        val scaled = NutritionCalculator.calculate(poha, 150.0, QuantityUnit.GRAMS)
        assertNull(scaled.scaled.vitaminDMcg)

        assertEquals("Data unavailable", formatNutrientValue(null, "mcg", AppLanguage.ENGLISH))
        assertEquals("डेटा उपलब्ध नहीं", formatNutrientValue(null, "mcg", AppLanguage.HINDI))
    }
}
