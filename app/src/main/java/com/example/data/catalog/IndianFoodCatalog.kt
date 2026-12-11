package com.example.data.catalog

import com.example.data.model.DataConfidence
import com.example.data.model.FoodCategory
import com.example.data.model.FoodItem
import com.example.data.model.FoodState
import com.example.data.model.NutrientProfile

object IndianFoodCatalog {

    val allFoods: List<FoodItem> by lazy {
        fruits + vegetables + dairy + pulsesAndGrains + nutsAndSeeds + IndianMealsAndSnacksCatalog.all
    }

    fun findById(id: String): FoodItem? = allFoods.firstOrNull { it.id == id }

    private const val IFCT_2017 = "IFCT 2017 (ICMR-NIN)"
    private const val INDB_2024 = "INDB (Indian Nutrient Databank)"

    val fruits: List<FoodItem> = listOf(
        FoodItem(
            id = "fruit_apple",
            name = "Apple (with peel, raw)",
            hindiName = "सेब (छिलके सहित)",
            searchAliases = listOf("seb", "apple", "himachali apple"),
            category = FoodCategory.FRUITS,
            foodState = FoodState.RAW,
            defaultServingLabel = "1 medium apple (150g)",
            defaultServingHindi = "1 मध्यम सेब (150 ग्राम)",
            servingGrams = 150.0,
            cupGrams = 125.0,
            nutrientsPer100g = NutrientProfile(
                calories = 62.0, proteinG = 0.3, carbsG = 13.5, fatG = 0.4, fiberG = 2.6, sugarG = 10.4,
                calciumMg = 6.0, ironMg = 0.3, potassiumMg = 115.0, sodiumMg = 2.0,
                vitaminAMcg = 3.0, vitaminB1Mg = 0.02, vitaminB2Mg = 0.03, vitaminB3Mg = 0.1,
                vitaminB6Mg = 0.04, vitaminB12Mcg = 0.0, vitaminCMg = 4.6, vitaminEMg = 0.18, vitaminKMcg = 2.2
            ),
            source = IFCT_2017,
            confidence = DataConfidence.VERIFIED
        ),
        FoodItem(
            id = "fruit_banana",
            name = "Banana (ripe)",
            hindiName = "केला (पका हुआ)",
            searchAliases = listOf("kela", "banana", "robusta banana", "yelakki"),
            category = FoodCategory.FRUITS,
            foodState = FoodState.RAW,
            defaultServingLabel = "1 medium banana (115g)",
            defaultServingHindi = "1 मध्यम केला (115 ग्राम)",
            servingGrams = 115.0,
            cupGrams = 150.0,
            nutrientsPer100g = NutrientProfile(
                calories = 110.0, proteinG = 1.2, carbsG = 24.9, fatG = 0.3, fiberG = 2.2, sugarG = 12.2,
                calciumMg = 7.0, ironMg = 0.4, potassiumMg = 362.0, sodiumMg = 1.0,
                vitaminAMcg = 3.0, vitaminB1Mg = 0.03, vitaminB2Mg = 0.07, vitaminB3Mg = 0.66,
                vitaminB6Mg = 0.37, vitaminB12Mcg = 0.0, vitaminCMg = 8.7, vitaminEMg = 0.1, vitaminKMcg = 0.5
            ),
            source = IFCT_2017,
            confidence = DataConfidence.VERIFIED
        ),
        FoodItem(
            id = "fruit_mango",
            name = "Mango (ripe, Alphonso/Dasheri)",
            hindiName = "पका आम",
            searchAliases = listOf("aam", "mango", "alphonso", "dasheri", "kesar"),
            category = FoodCategory.FRUITS,
            foodState = FoodState.RAW,
            defaultServingLabel = "1 cup sliced (165g)",
            defaultServingHindi = "1 कप कटा आम (165 ग्राम)",
            servingGrams = 165.0,
            cupGrams = 165.0,
            nutrientsPer100g = NutrientProfile(
                calories = 60.0, proteinG = 0.8, carbsG = 14.9, fatG = 0.4, fiberG = 1.6, sugarG = 13.7,
                calciumMg = 11.0, ironMg = 0.2, potassiumMg = 168.0, sodiumMg = 1.0,
                vitaminAMcg = 54.0, vitaminB1Mg = 0.03, vitaminB2Mg = 0.04, vitaminB3Mg = 0.67,
                vitaminB6Mg = 0.12, vitaminB12Mcg = 0.0, vitaminCMg = 36.4, vitaminEMg = 0.9, vitaminKMcg = 4.2
            ),
            source = IFCT_2017,
            confidence = DataConfidence.VERIFIED
        ),
        FoodItem(
            id = "fruit_papaya",
            name = "Papaya (ripe)",
            hindiName = "पपीता",
            searchAliases = listOf("papita", "papaya"),
            category = FoodCategory.FRUITS,
            foodState = FoodState.RAW,
            defaultServingLabel = "1 bowl cubes (145g)",
            defaultServingHindi = "1 कटोरी पपीता (145 ग्राम)",
            servingGrams = 145.0,
            cupGrams = 145.0,
            nutrientsPer100g = NutrientProfile(
                calories = 32.0, proteinG = 0.6, carbsG = 7.2, fatG = 0.1, fiberG = 1.8, sugarG = 5.9,
                calciumMg = 20.0, ironMg = 0.3, potassiumMg = 182.0, sodiumMg = 8.0,
                vitaminAMcg = 47.0, vitaminB1Mg = 0.02, vitaminB2Mg = 0.03, vitaminB3Mg = 0.36,
                vitaminB6Mg = 0.04, vitaminB12Mcg = 0.0, vitaminCMg = 60.9, vitaminEMg = 0.3, vitaminKMcg = 2.6
            ),
            source = IFCT_2017,
            confidence = DataConfidence.VERIFIED
        ),
        FoodItem(
            id = "fruit_guava",
            name = "Guava (white/pink flesh)",
            hindiName = "अमरूद",
            searchAliases = listOf("amrood", "amrud", "guava", "peru"),
            category = FoodCategory.FRUITS,
            foodState = FoodState.RAW,
            defaultServingLabel = "1 medium guava (120g)",
            defaultServingHindi = "1 मध्यम अमरूद (120 ग्राम)",
            servingGrams = 120.0,
            cupGrams = 165.0,
            nutrientsPer100g = NutrientProfile(
                calories = 51.0, proteinG = 1.4, carbsG = 9.5, fatG = 0.4, fiberG = 5.4, sugarG = 6.2,
                calciumMg = 18.0, ironMg = 0.3, potassiumMg = 417.0, sodiumMg = 2.0,
                vitaminAMcg = 31.0, vitaminB1Mg = 0.07, vitaminB2Mg = 0.04, vitaminB3Mg = 1.08,
                vitaminB6Mg = 0.11, vitaminB12Mcg = 0.0, vitaminCMg = 212.0, vitaminEMg = 0.73, vitaminKMcg = 2.6
            ),
            source = IFCT_2017,
            confidence = DataConfidence.VERIFIED
        ),
        FoodItem(
            id = "fruit_orange",
            name = "Orange (Nagpur/Mandarin)",
            hindiName = "संतरा",
            searchAliases = listOf("santra", "orange", "kinnow", "mandarin"),
            category = FoodCategory.FRUITS,
            foodState = FoodState.RAW,
            defaultServingLabel = "1 medium orange (130g)",
            defaultServingHindi = "1 मध्यम संतरा (130 ग्राम)",
            servingGrams = 130.0,
            cupGrams = 180.0,
            nutrientsPer100g = NutrientProfile(
                calories = 48.0, proteinG = 0.8, carbsG = 11.2, fatG = 0.2, fiberG = 2.0, sugarG = 8.5,
                calciumMg = 38.0, ironMg = 0.2, potassiumMg = 176.0, sodiumMg = 1.0,
                vitaminAMcg = 11.0, vitaminB1Mg = 0.09, vitaminB2Mg = 0.04, vitaminB3Mg = 0.28,
                vitaminB6Mg = 0.06, vitaminB12Mcg = 0.0, vitaminCMg = 48.5, vitaminEMg = 0.18
            ),
            source = IFCT_2017,
            confidence = DataConfidence.VERIFIED
        ),
        FoodItem(
            id = "fruit_grapes",
            name = "Grapes (green/black)",
            hindiName = "अंगूर",
            searchAliases = listOf("angoor", "angur", "grapes"),
            category = FoodCategory.FRUITS,
            foodState = FoodState.RAW,
            defaultServingLabel = "1 cup (150g)",
            defaultServingHindi = "1 कप अंगूर (150 ग्राम)",
            servingGrams = 150.0,
            cupGrams = 150.0,
            nutrientsPer100g = NutrientProfile(
                calories = 67.0, proteinG = 0.6, carbsG = 17.2, fatG = 0.4, fiberG = 0.9, sugarG = 15.5,
                calciumMg = 14.0, ironMg = 0.3, potassiumMg = 191.0, sodiumMg = 2.0,
                vitaminAMcg = 3.0, vitaminB1Mg = 0.07, vitaminB2Mg = 0.07, vitaminB3Mg = 0.19,
                vitaminB6Mg = 0.09, vitaminB12Mcg = 0.0, vitaminCMg = 3.2, vitaminKMcg = 14.6
            ),
            source = IFCT_2017,
            confidence = DataConfidence.VERIFIED
        ),
        FoodItem(
            id = "fruit_pomegranate",
            name = "Pomegranate (arils)",
            hindiName = "अनार (दाने)",
            searchAliases = listOf("anaar", "anar", "pomegranate"),
            category = FoodCategory.FRUITS,
            foodState = FoodState.RAW,
            defaultServingLabel = "1 cup arils (150g)",
            defaultServingHindi = "1 कप अनार दाने (150 ग्राम)",
            servingGrams = 150.0,
            cupGrams = 150.0,
            nutrientsPer100g = NutrientProfile(
                calories = 77.0, proteinG = 1.6, carbsG = 17.2, fatG = 0.6, fiberG = 4.0, sugarG = 13.7,
                calciumMg = 10.0, ironMg = 0.3, potassiumMg = 236.0, sodiumMg = 3.0,
                vitaminB1Mg = 0.07, vitaminB2Mg = 0.05, vitaminB3Mg = 0.29,
                vitaminB6Mg = 0.08, vitaminB12Mcg = 0.0, vitaminCMg = 10.2, vitaminEMg = 0.6, vitaminKMcg = 16.4
            ),
            source = IFCT_2017,
            confidence = DataConfidence.VERIFIED
        ),
        FoodItem(
            id = "fruit_watermelon",
            name = "Watermelon",
            hindiName = "तरबूज",
            searchAliases = listOf("tarbooz", "tarbuj", "watermelon"),
            category = FoodCategory.FRUITS,
            foodState = FoodState.RAW,
            defaultServingLabel = "1 bowl cubes (160g)",
            defaultServingHindi = "1 कटोरी तरबूज (160 ग्राम)",
            servingGrams = 160.0,
            cupGrams = 155.0,
            nutrientsPer100g = NutrientProfile(
                calories = 24.0, proteinG = 0.5, carbsG = 5.4, fatG = 0.1, fiberG = 0.4, sugarG = 5.0,
                calciumMg = 7.0, ironMg = 0.2, potassiumMg = 112.0, sodiumMg = 1.0,
                vitaminAMcg = 28.0, vitaminB1Mg = 0.03, vitaminB2Mg = 0.02, vitaminB3Mg = 0.18,
                vitaminB6Mg = 0.05, vitaminB12Mcg = 0.0, vitaminCMg = 8.1
            ),
            source = IFCT_2017,
            confidence = DataConfidence.VERIFIED
        ),
        FoodItem(
            id = "fruit_muskmelon",
            name = "Muskmelon / Kharbuja",
            hindiName = "खरबूजा",
            searchAliases = listOf("kharbuja", "kharbooja", "muskmelon", "cantaloupe"),
            category = FoodCategory.FRUITS,
            foodState = FoodState.RAW,
            defaultServingLabel = "1 bowl cubes (160g)",
            defaultServingHindi = "1 कटोरी खरबूजा (160 ग्राम)",
            servingGrams = 160.0,
            cupGrams = 160.0,
            nutrientsPer100g = NutrientProfile(
                calories = 26.0, proteinG = 0.6, carbsG = 5.8, fatG = 0.2, fiberG = 0.8, sugarG = 5.1,
                calciumMg = 9.0, ironMg = 0.2, potassiumMg = 267.0, sodiumMg = 16.0,
                vitaminAMcg = 169.0, vitaminB1Mg = 0.04, vitaminB2Mg = 0.02, vitaminB3Mg = 0.73,
                vitaminB6Mg = 0.07, vitaminB12Mcg = 0.0, vitaminCMg = 36.7
            ),
            source = IFCT_2017,
            confidence = DataConfidence.VERIFIED
        ),
        FoodItem(
            id = "fruit_pineapple",
            name = "Pineapple",
            hindiName = "अनानास",
            searchAliases = listOf("ananas", "pineapple"),
            category = FoodCategory.FRUITS,
            foodState = FoodState.RAW,
            defaultServingLabel = "1 cup chunks (165g)",
            defaultServingHindi = "1 कप अनानास (165 ग्राम)",
            servingGrams = 165.0,
            cupGrams = 165.0,
            nutrientsPer100g = NutrientProfile(
                calories = 46.0, proteinG = 0.5, carbsG = 11.8, fatG = 0.1, fiberG = 1.4, sugarG = 9.9,
                calciumMg = 13.0, ironMg = 0.3, potassiumMg = 109.0, sodiumMg = 1.0,
                vitaminAMcg = 3.0, vitaminB1Mg = 0.08, vitaminB2Mg = 0.03, vitaminB3Mg = 0.5,
                vitaminB6Mg = 0.11, vitaminB12Mcg = 0.0, vitaminCMg = 47.8
            ),
            source = IFCT_2017,
            confidence = DataConfidence.VERIFIED
        ),
        FoodItem(
            id = "fruit_coconut_fresh",
            name = "Coconut (fresh white kernel)",
            hindiName = "ताज़ा नारियल (गिरि)",
            searchAliases = listOf("nariyal", "coconut", "kopra"),
            category = FoodCategory.FRUITS,
            foodState = FoodState.RAW,
            defaultServingLabel = "1 piece (45g)",
            defaultServingHindi = "1 टुकड़ा नारियल (45 ग्राम)",
            servingGrams = 45.0,
            cupGrams = 80.0,
            nutrientsPer100g = NutrientProfile(
                calories = 409.0, proteinG = 3.8, carbsG = 12.1, fatG = 39.2, fiberG = 9.0, sugarG = 6.2,
                calciumMg = 14.0, ironMg = 2.4, potassiumMg = 356.0, sodiumMg = 20.0,
                vitaminB1Mg = 0.07, vitaminB2Mg = 0.02, vitaminB3Mg = 0.54,
                vitaminB6Mg = 0.05, vitaminB12Mcg = 0.0, vitaminCMg = 3.3, vitaminEMg = 0.24
            ),
            source = IFCT_2017,
            confidence = DataConfidence.VERIFIED
        ),
        FoodItem(
            id = "fruit_litchi",
            name = "Litchi (ripe)",
            hindiName = "लीची",
            searchAliases = listOf("litchi", "lychee"),
            category = FoodCategory.FRUITS,
            foodState = FoodState.RAW,
            defaultServingLabel = "6 litchis (60g)",
            defaultServingHindi = "6 लीची (60 ग्राम)",
            servingGrams = 60.0,
            cupGrams = 190.0,
            nutrientsPer100g = NutrientProfile(
                calories = 61.0, proteinG = 0.8, carbsG = 15.2, fatG = 0.4, fiberG = 1.3, sugarG = 14.0,
                calciumMg = 5.0, ironMg = 0.3, potassiumMg = 171.0, sodiumMg = 1.0,
                vitaminB1Mg = 0.01, vitaminB2Mg = 0.07, vitaminB3Mg = 0.6,
                vitaminB6Mg = 0.1, vitaminB12Mcg = 0.0, vitaminCMg = 71.5
            ),
            source = IFCT_2017,
            confidence = DataConfidence.VERIFIED
        ),
        FoodItem(
            id = "fruit_jackfruit",
            name = "Jackfruit (ripe bulbs)",
            hindiName = "पका कटहल",
            searchAliases = listOf("kathal", "jackfruit", "fanas"),
            category = FoodCategory.FRUITS,
            foodState = FoodState.RAW,
            defaultServingLabel = "1 cup bulbs (150g)",
            defaultServingHindi = "1 कप कटहल (150 ग्राम)",
            servingGrams = 150.0,
            cupGrams = 150.0,
            nutrientsPer100g = NutrientProfile(
                calories = 88.0, proteinG = 1.7, carbsG = 20.6, fatG = 0.6, fiberG = 1.5, sugarG = 16.5,
                calciumMg = 24.0, ironMg = 0.2, potassiumMg = 448.0, sodiumMg = 2.0,
                vitaminAMcg = 5.0, vitaminB1Mg = 0.1, vitaminB2Mg = 0.06, vitaminB3Mg = 0.92,
                vitaminB6Mg = 0.33, vitaminB12Mcg = 0.0, vitaminCMg = 13.7
            ),
            source = IFCT_2017,
            confidence = DataConfidence.VERIFIED
        ),
        FoodItem(
            id = "fruit_chikoo",
            name = "Chikoo / Sapota",
            hindiName = "चीकू",
            searchAliases = listOf("chikoo", "chiku", "sapota"),
            category = FoodCategory.FRUITS,
            foodState = FoodState.RAW,
            defaultServingLabel = "1 medium chikoo (100g)",
            defaultServingHindi = "1 मध्यम चीकू (100 ग्राम)",
            servingGrams = 100.0,
            cupGrams = 170.0,
            nutrientsPer100g = NutrientProfile(
                calories = 83.0, proteinG = 0.4, carbsG = 19.9, fatG = 1.1, fiberG = 5.3, sugarG = 14.0,
                calciumMg = 21.0, ironMg = 0.8, potassiumMg = 193.0, sodiumMg = 12.0,
                vitaminAMcg = 3.0, vitaminB3Mg = 0.2, vitaminB6Mg = 0.04, vitaminB12Mcg = 0.0, vitaminCMg = 14.7
            ),
            source = IFCT_2017,
            confidence = DataConfidence.VERIFIED
        ),
        FoodItem(
            id = "fruit_amla",
            name = "Amla / Indian Gooseberry",
            hindiName = "आँवला",
            searchAliases = listOf("amla", "amala", "gooseberry"),
            category = FoodCategory.FRUITS,
            foodState = FoodState.RAW,
            defaultServingLabel = "2 amlas (50g)",
            defaultServingHindi = "2 आँवले (50 ग्राम)",
            servingGrams = 50.0,
            cupGrams = 150.0,
            nutrientsPer100g = NutrientProfile(
                calories = 48.0, proteinG = 0.9, carbsG = 10.2, fatG = 0.5, fiberG = 4.3, sugarG = 3.8,
                calciumMg = 25.0, ironMg = 1.2, potassiumMg = 198.0, sodiumMg = 5.0,
                vitaminB1Mg = 0.03, vitaminB2Mg = 0.03, vitaminB3Mg = 0.2,
                vitaminB12Mcg = 0.0, vitaminCMg = 252.0
            ),
            source = IFCT_2017,
            confidence = DataConfidence.VERIFIED
        )
    )

    val vegetables: List<FoodItem> = listOf(
        FoodItem(
            id = "veg_potato_raw",
            name = "Potato (raw)",
            hindiName = "आलू (कच्चा)",
            searchAliases = listOf("aloo", "alu", "potato", "batata"),
            category = FoodCategory.VEGETABLES,
            foodState = FoodState.RAW,
            defaultServingLabel = "1 medium potato (120g)",
            defaultServingHindi = "1 मध्यम आलू (120 ग्राम)",
            servingGrams = 120.0,
            cupGrams = 150.0,
            nutrientsPer100g = NutrientProfile(
                calories = 77.0, proteinG = 2.0, carbsG = 17.5, fatG = 0.1, fiberG = 2.2, sugarG = 0.8,
                calciumMg = 12.0, ironMg = 0.8, potassiumMg = 421.0, sodiumMg = 6.0,
                vitaminB1Mg = 0.08, vitaminB2Mg = 0.03, vitaminB3Mg = 1.05,
                vitaminB6Mg = 0.3, vitaminB12Mcg = 0.0, vitaminCMg = 19.7, vitaminKMcg = 2.0
            ),
            source = IFCT_2017,
            confidence = DataConfidence.VERIFIED
        ),
        FoodItem(
            id = "veg_potato_boiled",
            name = "Potato (boiled, without skin)",
            hindiName = "उबला आलू",
            searchAliases = listOf("ubla aloo", "boiled potato"),
            category = FoodCategory.VEGETABLES,
            foodState = FoodState.COOKED,
            defaultServingLabel = "1 medium boiled potato (130g)",
            defaultServingHindi = "1 उबला आलू (130 ग्राम)",
            servingGrams = 130.0,
            cupGrams = 155.0,
            nutrientsPer100g = NutrientProfile(
                calories = 86.0, proteinG = 1.7, carbsG = 20.0, fatG = 0.1, fiberG = 1.8, sugarG = 0.9,
                calciumMg = 8.0, ironMg = 0.3, potassiumMg = 328.0, sodiumMg = 5.0,
                vitaminB1Mg = 0.1, vitaminB3Mg = 1.3, vitaminB6Mg = 0.27, vitaminB12Mcg = 0.0, vitaminCMg = 7.4
            ),
            source = IFCT_2017,
            confidence = DataConfidence.VERIFIED
        ),
        FoodItem(
            id = "veg_tomato",
            name = "Tomato (ripe, raw)",
            hindiName = "टमाटर",
            searchAliases = listOf("tamatar", "tomato"),
            category = FoodCategory.VEGETABLES,
            foodState = FoodState.RAW,
            defaultServingLabel = "1 medium tomato (100g)",
            defaultServingHindi = "1 मध्यम टमाटर (100 ग्राम)",
            servingGrams = 100.0,
            cupGrams = 150.0,
            nutrientsPer100g = NutrientProfile(
                calories = 20.0, proteinG = 0.9, carbsG = 3.9, fatG = 0.2, fiberG = 1.2, sugarG = 2.6,
                calciumMg = 10.0, ironMg = 0.3, potassiumMg = 237.0, sodiumMg = 5.0,
                vitaminAMcg = 42.0, vitaminB1Mg = 0.04, vitaminB2Mg = 0.02, vitaminB3Mg = 0.59,
                vitaminB6Mg = 0.08, vitaminB12Mcg = 0.0, vitaminCMg = 13.7, vitaminEMg = 0.54, vitaminKMcg = 7.9
            ),
            source = IFCT_2017,
            confidence = DataConfidence.VERIFIED
        ),
        FoodItem(
            id = "veg_onion",
            name = "Onion (raw)",
            hindiName = "प्याज़",
            searchAliases = listOf("pyaz", "pyaaz", "kanda", "onion"),
            category = FoodCategory.VEGETABLES,
            foodState = FoodState.RAW,
            defaultServingLabel = "1 medium onion (90g)",
            defaultServingHindi = "1 मध्यम प्याज़ (90 ग्राम)",
            servingGrams = 90.0,
            cupGrams = 160.0,
            nutrientsPer100g = NutrientProfile(
                calories = 48.0, proteinG = 1.2, carbsG = 10.1, fatG = 0.1, fiberG = 1.7, sugarG = 4.2,
                calciumMg = 23.0, ironMg = 0.2, potassiumMg = 146.0, sodiumMg = 4.0,
                vitaminB1Mg = 0.05, vitaminB2Mg = 0.03, vitaminB3Mg = 0.12,
                vitaminB6Mg = 0.12, vitaminB12Mcg = 0.0, vitaminCMg = 7.4
            ),
            source = IFCT_2017,
            confidence = DataConfidence.VERIFIED
        ),
        FoodItem(
            id = "veg_carrot",
            name = "Carrot (red/orange, raw)",
            hindiName = "गाजर",
            searchAliases = listOf("gajar", "carrot"),
            category = FoodCategory.VEGETABLES,
            foodState = FoodState.RAW,
            defaultServingLabel = "1 medium carrot (80g)",
            defaultServingHindi = "1 मध्यम गाजर (80 ग्राम)",
            servingGrams = 80.0,
            cupGrams = 128.0,
            nutrientsPer100g = NutrientProfile(
                calories = 38.0, proteinG = 0.9, carbsG = 8.4, fatG = 0.2, fiberG = 2.8, sugarG = 4.7,
                calciumMg = 33.0, ironMg = 0.6, potassiumMg = 320.0, sodiumMg = 69.0,
                vitaminAMcg = 835.0, vitaminB1Mg = 0.07, vitaminB2Mg = 0.06, vitaminB3Mg = 0.98,
                vitaminB6Mg = 0.14, vitaminB12Mcg = 0.0, vitaminCMg = 5.9, vitaminEMg = 0.66, vitaminKMcg = 13.2
            ),
            source = IFCT_2017,
            confidence = DataConfidence.VERIFIED
        ),
        FoodItem(
            id = "veg_spinach",
            name = "Spinach / Palak (raw)",
            hindiName = "पालक (कच्चा)",
            searchAliases = listOf("palak", "spinach"),
            category = FoodCategory.VEGETABLES,
            foodState = FoodState.RAW,
            defaultServingLabel = "1 cup chopped (30g)",
            defaultServingHindi = "1 कप कटा पालक (30 ग्राम)",
            servingGrams = 30.0,
            cupGrams = 30.0,
            nutrientsPer100g = NutrientProfile(
                calories = 24.0, proteinG = 2.9, carbsG = 3.6, fatG = 0.4, fiberG = 2.2, sugarG = 0.4,
                calciumMg = 99.0, ironMg = 2.7, potassiumMg = 558.0, sodiumMg = 79.0,
                vitaminAMcg = 469.0, vitaminB1Mg = 0.08, vitaminB2Mg = 0.19, vitaminB3Mg = 0.72,
                vitaminB6Mg = 0.2, vitaminB12Mcg = 0.0, vitaminCMg = 28.1, vitaminEMg = 2.0, vitaminKMcg = 483.0
            ),
            source = IFCT_2017,
            confidence = DataConfidence.VERIFIED
        ),
        FoodItem(
            id = "veg_cauliflower",
            name = "Cauliflower / Phool Gobhi (raw)",
            hindiName = "फूलगोभी",
            searchAliases = listOf("gobhi", "gobi", "phool gobhi", "cauliflower"),
            category = FoodCategory.VEGETABLES,
            foodState = FoodState.RAW,
            defaultServingLabel = "1 cup florets (100g)",
            defaultServingHindi = "1 कप फूलगोभी (100 ग्राम)",
            servingGrams = 100.0,
            cupGrams = 100.0,
            nutrientsPer100g = NutrientProfile(
                calories = 25.0, proteinG = 1.9, carbsG = 5.0, fatG = 0.3, fiberG = 2.0, sugarG = 1.9,
                calciumMg = 22.0, ironMg = 0.4, potassiumMg = 299.0, sodiumMg = 30.0,
                vitaminB1Mg = 0.05, vitaminB2Mg = 0.06, vitaminB3Mg = 0.51,
                vitaminB6Mg = 0.18, vitaminB12Mcg = 0.0, vitaminCMg = 48.2, vitaminKMcg = 15.5
            ),
            source = IFCT_2017,
            confidence = DataConfidence.VERIFIED
        ),
        FoodItem(
            id = "veg_cabbage",
            name = "Cabbage / Patta Gobhi (raw)",
            hindiName = "पत्तागोभी",
            searchAliases = listOf("patta gobhi", "band gobhi", "cabbage"),
            category = FoodCategory.VEGETABLES,
            foodState = FoodState.RAW,
            defaultServingLabel = "1 cup shredded (90g)",
            defaultServingHindi = "1 कप पत्तागोभी (90 ग्राम)",
            servingGrams = 90.0,
            cupGrams = 90.0,
            nutrientsPer100g = NutrientProfile(
                calories = 25.0, proteinG = 1.3, carbsG = 5.8, fatG = 0.1, fiberG = 2.5, sugarG = 3.2,
                calciumMg = 40.0, ironMg = 0.5, potassiumMg = 170.0, sodiumMg = 18.0,
                vitaminAMcg = 5.0, vitaminB1Mg = 0.06, vitaminB2Mg = 0.04, vitaminB3Mg = 0.23,
                vitaminB6Mg = 0.12, vitaminB12Mcg = 0.0, vitaminCMg = 36.6, vitaminKMcg = 76.0
            ),
            source = IFCT_2017,
            confidence = DataConfidence.VERIFIED
        ),
        FoodItem(
            id = "veg_brinjal",
            name = "Brinjal / Baingan (raw)",
            hindiName = "बैंगन",
            searchAliases = listOf("baingan", "brinjal", "eggplant", "bengan"),
            category = FoodCategory.VEGETABLES,
            foodState = FoodState.RAW,
            defaultServingLabel = "1 cup cubes (85g)",
            defaultServingHindi = "1 कप बैंगन (85 ग्राम)",
            servingGrams = 85.0,
            cupGrams = 85.0,
            nutrientsPer100g = NutrientProfile(
                calories = 25.0, proteinG = 1.0, carbsG = 5.9, fatG = 0.2, fiberG = 3.0, sugarG = 3.5,
                calciumMg = 9.0, ironMg = 0.2, potassiumMg = 229.0, sodiumMg = 2.0,
                vitaminB1Mg = 0.04, vitaminB2Mg = 0.04, vitaminB3Mg = 0.65,
                vitaminB6Mg = 0.08, vitaminB12Mcg = 0.0, vitaminCMg = 2.2, vitaminKMcg = 3.5
            ),
            source = IFCT_2017,
            confidence = DataConfidence.VERIFIED
        ),
        FoodItem(
            id = "veg_bhindi",
            name = "Bhindi / Okra (raw)",
            hindiName = "भिंडी",
            searchAliases = listOf("bhindi", "ladyfinger", "okra"),
            category = FoodCategory.VEGETABLES,
            foodState = FoodState.RAW,
            defaultServingLabel = "1 cup sliced (100g)",
            defaultServingHindi = "1 कप भिंडी (100 ग्राम)",
            servingGrams = 100.0,
            cupGrams = 100.0,
            nutrientsPer100g = NutrientProfile(
                calories = 33.0, proteinG = 1.9, carbsG = 7.5, fatG = 0.2, fiberG = 3.2, sugarG = 1.5,
                calciumMg = 82.0, ironMg = 0.6, potassiumMg = 299.0, sodiumMg = 7.0,
                vitaminAMcg = 36.0, vitaminB1Mg = 0.2, vitaminB2Mg = 0.06, vitaminB3Mg = 1.0,
                vitaminB6Mg = 0.22, vitaminB12Mcg = 0.0, vitaminCMg = 23.0, vitaminKMcg = 31.3
            ),
            source = IFCT_2017,
            confidence = DataConfidence.VERIFIED
        ),
        FoodItem(
            id = "veg_pumpkin",
            name = "Pumpkin / Kaddu (raw)",
            hindiName = "कद्दू / सीताफल",
            searchAliases = listOf("kaddu", "sitaphal", "pumpkin"),
            category = FoodCategory.VEGETABLES,
            foodState = FoodState.RAW,
            defaultServingLabel = "1 cup cubes (120g)",
            defaultServingHindi = "1 कप कद्दू (120 ग्राम)",
            servingGrams = 120.0,
            cupGrams = 120.0,
            nutrientsPer100g = NutrientProfile(
                calories = 26.0, proteinG = 1.0, carbsG = 6.5, fatG = 0.1, fiberG = 0.5, sugarG = 2.8,
                calciumMg = 21.0, ironMg = 0.8, potassiumMg = 340.0, sodiumMg = 1.0,
                vitaminAMcg = 426.0, vitaminB1Mg = 0.05, vitaminB2Mg = 0.11, vitaminB3Mg = 0.6,
                vitaminB6Mg = 0.06, vitaminB12Mcg = 0.0, vitaminCMg = 9.0, vitaminEMg = 1.06
            ),
            source = IFCT_2017,
            confidence = DataConfidence.VERIFIED
        ),
        FoodItem(
            id = "veg_lauki",
            name = "Bottle Gourd / Lauki (raw)",
            hindiName = "लौकी / घीया",
            searchAliases = listOf("lauki", "ghiya", "doodhi", "bottle gourd"),
            category = FoodCategory.VEGETABLES,
            foodState = FoodState.RAW,
            defaultServingLabel = "1 cup chopped (120g)",
            defaultServingHindi = "1 कप लौकी (120 ग्राम)",
            servingGrams = 120.0,
            cupGrams = 120.0,
            nutrientsPer100g = NutrientProfile(
                calories = 14.0, proteinG = 0.6, carbsG = 3.4, fatG = 0.02, fiberG = 0.5, sugarG = 1.5,
                calciumMg = 26.0, ironMg = 0.2, potassiumMg = 150.0, sodiumMg = 2.0,
                vitaminB1Mg = 0.03, vitaminB2Mg = 0.02, vitaminB3Mg = 0.32,
                vitaminB6Mg = 0.04, vitaminB12Mcg = 0.0, vitaminCMg = 10.1
            ),
            source = IFCT_2017,
            confidence = DataConfidence.VERIFIED
        ),
        FoodItem(
            id = "veg_karela",
            name = "Bitter Gourd / Karela (raw)",
            hindiName = "करेला",
            searchAliases = listOf("karela", "bitter gourd"),
            category = FoodCategory.VEGETABLES,
            foodState = FoodState.RAW,
            defaultServingLabel = "1 cup sliced (100g)",
            defaultServingHindi = "1 कप करेला (100 ग्राम)",
            servingGrams = 100.0,
            cupGrams = 100.0,
            nutrientsPer100g = NutrientProfile(
                calories = 17.0, proteinG = 1.0, carbsG = 3.7, fatG = 0.2, fiberG = 2.8, sugarG = 1.2,
                calciumMg = 19.0, ironMg = 0.4, potassiumMg = 296.0, sodiumMg = 5.0,
                vitaminAMcg = 24.0, vitaminB1Mg = 0.04, vitaminB2Mg = 0.04, vitaminB3Mg = 0.4,
                vitaminB6Mg = 0.04, vitaminB12Mcg = 0.0, vitaminCMg = 84.0
            ),
            source = IFCT_2017,
            confidence = DataConfidence.VERIFIED
        ),
        FoodItem(
            id = "veg_green_peas",
            name = "Green Peas (raw)",
            hindiName = "हरी मटर",
            searchAliases = listOf("matar", "green peas"),
            category = FoodCategory.VEGETABLES,
            foodState = FoodState.RAW,
            defaultServingLabel = "1 cup (145g)",
            defaultServingHindi = "1 कप मटर (145 ग्राम)",
            servingGrams = 145.0,
            cupGrams = 145.0,
            nutrientsPer100g = NutrientProfile(
                calories = 81.0, proteinG = 5.4, carbsG = 14.5, fatG = 0.4, fiberG = 5.7, sugarG = 5.7,
                calciumMg = 25.0, ironMg = 1.5, potassiumMg = 244.0, sodiumMg = 5.0,
                vitaminAMcg = 38.0, vitaminB1Mg = 0.27, vitaminB2Mg = 0.13, vitaminB3Mg = 2.09,
                vitaminB6Mg = 0.17, vitaminB12Mcg = 0.0, vitaminCMg = 40.0, vitaminKMcg = 24.8
            ),
            source = IFCT_2017,
            confidence = DataConfidence.VERIFIED
        )
    )

    val dairy: List<FoodItem> = listOf(
        FoodItem(
            id = "dairy_milk_cow",
            name = "Cow Milk (whole, boiled)",
            hindiName = "गाय का दूध",
            searchAliases = listOf("doodh", "dudh", "milk", "cow milk"),
            category = FoodCategory.DAIRY,
            foodState = FoodState.COOKED,
            defaultServingLabel = "1 glass (200ml)",
            defaultServingHindi = "1 गिलास दूध (200 मिली)",
            servingGrams = 206.0,
            cupGrams = 245.0,
            mlDensity = 1.03,
            nutrientsPer100g = NutrientProfile(
                calories = 67.0, proteinG = 3.2, carbsG = 4.8, fatG = 4.1, fiberG = 0.0, sugarG = 4.8,
                calciumMg = 120.0, ironMg = 0.1, potassiumMg = 140.0, sodiumMg = 45.0,
                vitaminAMcg = 52.0, vitaminB1Mg = 0.05, vitaminB2Mg = 0.18, vitaminB3Mg = 0.1,
                vitaminB6Mg = 0.04, vitaminB12Mcg = 0.45, vitaminCMg = 1.0, vitaminDMcg = 0.1
            ),
            source = IFCT_2017,
            confidence = DataConfidence.VERIFIED
        ),
        FoodItem(
            id = "dairy_milk_toned",
            name = "Toned Milk (3% fat)",
            hindiName = "टोन्ड दूध",
            searchAliases = listOf("toned milk", "amul taaza", "doodh"),
            category = FoodCategory.DAIRY,
            foodState = FoodState.COOKED,
            defaultServingLabel = "1 glass (200ml)",
            defaultServingHindi = "1 गिलास टोन्ड दूध (200 मिली)",
            servingGrams = 206.0,
            cupGrams = 245.0,
            mlDensity = 1.03,
            nutrientsPer100g = NutrientProfile(
                calories = 58.0, proteinG = 3.0, carbsG = 4.7, fatG = 3.0, fiberG = 0.0, sugarG = 4.7,
                calciumMg = 118.0, ironMg = 0.1, potassiumMg = 142.0, sodiumMg = 44.0,
                vitaminAMcg = 38.0, vitaminB2Mg = 0.17, vitaminB12Mcg = 0.42
            ),
            source = IFCT_2017,
            confidence = DataConfidence.VERIFIED
        ),
        FoodItem(
            id = "dairy_curd",
            name = "Curd / Dahi (plain, cow milk)",
            hindiName = "दही (सादा)",
            searchAliases = listOf("dahi", "curd", "yogurt"),
            category = FoodCategory.DAIRY,
            foodState = FoodState.PREPARED,
            defaultServingLabel = "1 katori (150g)",
            defaultServingHindi = "1 कटोरी दही (150 ग्राम)",
            servingGrams = 150.0,
            cupGrams = 245.0,
            mlDensity = 1.04,
            nutrientsPer100g = NutrientProfile(
                calories = 60.0, proteinG = 3.1, carbsG = 3.0, fatG = 4.0, fiberG = 0.0, sugarG = 3.0,
                calciumMg = 149.0, ironMg = 0.2, potassiumMg = 155.0, sodiumMg = 36.0,
                vitaminAMcg = 30.0, vitaminB1Mg = 0.05, vitaminB2Mg = 0.16, vitaminB3Mg = 0.1,
                vitaminB12Mcg = 0.37, vitaminCMg = 1.0
            ),
            source = IFCT_2017,
            confidence = DataConfidence.VERIFIED
        ),
        FoodItem(
            id = "dairy_paneer",
            name = "Paneer (fresh cottage cheese)",
            hindiName = "पनीर",
            searchAliases = listOf("paneer", "cottage cheese", "chenna"),
            category = FoodCategory.DAIRY,
            foodState = FoodState.PREPARED,
            defaultServingLabel = "1 serving (100g)",
            defaultServingHindi = "1 सर्विंग पनीर (100 ग्राम)",
            servingGrams = 100.0,
            cupGrams = 150.0,
            nutrientsPer100g = NutrientProfile(
                calories = 265.0, proteinG = 18.3, carbsG = 1.2, fatG = 20.8, fiberG = 0.0, sugarG = 1.2,
                calciumMg = 480.0, ironMg = 0.2, potassiumMg = 100.0, sodiumMg = 18.0,
                vitaminAMcg = 110.0, vitaminB2Mg = 0.22, vitaminB12Mcg = 0.7
            ),
            source = IFCT_2017,
            confidence = DataConfidence.VERIFIED
        ),
        FoodItem(
            id = "dairy_butter",
            name = "Butter (salted table butter)",
            hindiName = "मक्खन",
            searchAliases = listOf("makhan", "makkhan", "butter", "amul butter"),
            category = FoodCategory.DAIRY,
            foodState = FoodState.PREPARED,
            defaultServingLabel = "1 tbsp (14g)",
            defaultServingHindi = "1 बड़ा चम्मच मक्खन (14 ग्राम)",
            servingGrams = 14.0,
            cupGrams = 225.0,
            nutrientsPer100g = NutrientProfile(
                calories = 717.0, proteinG = 0.8, carbsG = 0.1, fatG = 81.1, fiberG = 0.0, sugarG = 0.1,
                calciumMg = 24.0, ironMg = 0.02, potassiumMg = 24.0, sodiumMg = 643.0,
                vitaminAMcg = 684.0, vitaminDMcg = 1.5, vitaminEMg = 2.32, vitaminKMcg = 7.0
            ),
            source = IFCT_2017,
            confidence = DataConfidence.VERIFIED
        ),
        FoodItem(
            id = "dairy_ghee",
            name = "Desi Ghee (clarified butter)",
            hindiName = "देसी घी",
            searchAliases = listOf("ghee", "desi ghee", "clarified butter"),
            category = FoodCategory.DAIRY,
            foodState = FoodState.PREPARED,
            defaultServingLabel = "1 tsp (5g)",
            defaultServingHindi = "1 छोटा चम्मच घी (5 ग्राम)",
            servingGrams = 5.0,
            cupGrams = 205.0,
            mlDensity = 0.91,
            nutrientsPer100g = NutrientProfile(
                calories = 900.0, proteinG = 0.0, carbsG = 0.0, fatG = 99.8, fiberG = 0.0, sugarG = 0.0,
                calciumMg = 0.0, ironMg = 0.0, potassiumMg = 0.0, sodiumMg = 0.0,
                vitaminAMcg = 840.0, vitaminDMcg = 1.5, vitaminEMg = 2.8, vitaminKMcg = 8.6
            ),
            source = IFCT_2017,
            confidence = DataConfidence.VERIFIED
        ),
        FoodItem(
            id = "dairy_cheese",
            name = "Processed Cheese (cubes/slice)",
            hindiName = "प्रोसेस्ड चीज़",
            searchAliases = listOf("cheese", "cheddar", "amul cheese"),
            category = FoodCategory.DAIRY,
            foodState = FoodState.PREPARED,
            defaultServingLabel = "1 cube (25g)",
            defaultServingHindi = "1 क्यूब चीज़ (25 ग्राम)",
            servingGrams = 25.0,
            cupGrams = 115.0,
            nutrientsPer100g = NutrientProfile(
                calories = 348.0, proteinG = 24.0, carbsG = 1.5, fatG = 27.0, fiberG = 0.0, sugarG = 0.5,
                calciumMg = 720.0, ironMg = 0.4, potassiumMg = 95.0, sodiumMg = 1150.0,
                vitaminAMcg = 260.0, vitaminB2Mg = 0.35, vitaminB12Mcg = 0.8
            ),
            source = IFCT_2017,
            confidence = DataConfidence.ESTIMATED
        ),
        FoodItem(
            id = "dairy_buttermilk",
            name = "Buttermilk / Chaas (plain)",
            hindiName = "छाछ / मट्ठा",
            searchAliases = listOf("chaas", "chhaas", "mattha", "buttermilk"),
            category = FoodCategory.DAIRY,
            foodState = FoodState.PREPARED,
            defaultServingLabel = "1 glass (250ml)",
            defaultServingHindi = "1 गिलास छाछ (250 मिली)",
            servingGrams = 255.0,
            cupGrams = 245.0,
            mlDensity = 1.02,
            nutrientsPer100g = NutrientProfile(
                calories = 22.0, proteinG = 1.2, carbsG = 1.8, fatG = 1.1, fiberG = 0.0, sugarG = 1.8,
                calciumMg = 52.0, ironMg = 0.1, potassiumMg = 70.0, sodiumMg = 140.0,
                vitaminB2Mg = 0.07, vitaminB12Mcg = 0.15
            ),
            source = INDB_2024,
            confidence = DataConfidence.ESTIMATED,
            recipeNotes = "Prepared by churning curd with water (1:2) and a pinch of salt.",
            recipeNotesHindi = "दही को पानी (1:2) और हल्के नमक के साथ मथकर तैयार।"
        )
    )

    val pulsesAndGrains: List<FoodItem> = listOf(
        FoodItem(
            id = "grain_wheat_flour",
            name = "Whole Wheat Flour / Atta (raw)",
            hindiName = "गेहूँ का आटा (कच्चा)",
            searchAliases = listOf("atta", "gehu", "gehun", "wheat flour"),
            category = FoodCategory.PULSES_GRAINS,
            foodState = FoodState.RAW,
            defaultServingLabel = "1 cup (120g)",
            defaultServingHindi = "1 कप आटा (120 ग्राम)",
            servingGrams = 120.0,
            cupGrams = 120.0,
            nutrientsPer100g = NutrientProfile(
                calories = 320.0, proteinG = 10.6, carbsG = 64.2, fatG = 1.5, fiberG = 11.4, sugarG = 1.1,
                calciumMg = 30.9, ironMg = 4.1, potassiumMg = 311.0, sodiumMg = 2.0,
                vitaminB1Mg = 0.42, vitaminB2Mg = 0.15, vitaminB3Mg = 2.37, vitaminB6Mg = 0.27, vitaminEMg = 0.56
            ),
            source = IFCT_2017,
            confidence = DataConfidence.VERIFIED
        ),
        FoodItem(
            id = "grain_rice_raw",
            name = "White Rice / Chawal (milled, raw)",
            hindiName = "चावल (कच्चा)",
            searchAliases = listOf("chawal", "rice", "basmati raw"),
            category = FoodCategory.PULSES_GRAINS,
            foodState = FoodState.RAW,
            defaultServingLabel = "1 katori dry (60g)",
            defaultServingHindi = "1 कटोरी कच्चा चावल (60 ग्राम)",
            servingGrams = 60.0,
            cupGrams = 185.0,
            nutrientsPer100g = NutrientProfile(
                calories = 356.0, proteinG = 7.9, carbsG = 78.2, fatG = 0.5, fiberG = 2.8, sugarG = 0.2,
                calciumMg = 7.5, ironMg = 0.65, potassiumMg = 108.0, sodiumMg = 2.3,
                vitaminB1Mg = 0.05, vitaminB2Mg = 0.05, vitaminB3Mg = 1.69, vitaminB6Mg = 0.12
            ),
            source = IFCT_2017,
            confidence = DataConfidence.VERIFIED
        ),
        FoodItem(
            id = "grain_bajra",
            name = "Bajra / Pearl Millet (raw)",
            hindiName = "बाजरा",
            searchAliases = listOf("bajra", "pearl millet"),
            category = FoodCategory.PULSES_GRAINS,
            foodState = FoodState.RAW,
            defaultServingLabel = "100g dry grain/flour",
            defaultServingHindi = "100 ग्राम बाजरा",
            servingGrams = 100.0,
            cupGrams = 140.0,
            nutrientsPer100g = NutrientProfile(
                calories = 348.0, proteinG = 10.9, carbsG = 61.8, fatG = 5.4, fiberG = 11.5, sugarG = 0.9,
                calciumMg = 27.4, ironMg = 6.42, potassiumMg = 365.0, sodiumMg = 4.1,
                vitaminB1Mg = 0.25, vitaminB2Mg = 0.2, vitaminB3Mg = 0.86, vitaminB6Mg = 0.27
            ),
            source = IFCT_2017,
            confidence = DataConfidence.VERIFIED
        ),
        FoodItem(
            id = "grain_jowar",
            name = "Jowar / Sorghum (raw)",
            hindiName = "ज्वार",
            searchAliases = listOf("jowar", "sorghum"),
            category = FoodCategory.PULSES_GRAINS,
            foodState = FoodState.RAW,
            defaultServingLabel = "100g dry grain/flour",
            defaultServingHindi = "100 ग्राम ज्वार",
            servingGrams = 100.0,
            cupGrams = 140.0,
            nutrientsPer100g = NutrientProfile(
                calories = 334.0, proteinG = 9.9, carbsG = 67.7, fatG = 1.7, fiberG = 10.2, sugarG = 1.1,
                calciumMg = 27.6, ironMg = 3.95, potassiumMg = 328.0, sodiumMg = 5.4,
                vitaminB1Mg = 0.35, vitaminB2Mg = 0.14, vitaminB3Mg = 2.1, vitaminB6Mg = 0.28
            ),
            source = IFCT_2017,
            confidence = DataConfidence.VERIFIED
        ),
        FoodItem(
            id = "grain_ragi",
            name = "Ragi / Finger Millet (raw)",
            hindiName = "रागी / मंडुआ",
            searchAliases = listOf("ragi", "nachni", "mandua", "finger millet"),
            category = FoodCategory.PULSES_GRAINS,
            foodState = FoodState.RAW,
            defaultServingLabel = "100g dry flour",
            defaultServingHindi = "100 ग्राम रागी आटा",
            servingGrams = 100.0,
            cupGrams = 130.0,
            nutrientsPer100g = NutrientProfile(
                calories = 320.0, proteinG = 7.2, carbsG = 66.8, fatG = 1.9, fiberG = 11.2, sugarG = 0.6,
                calciumMg = 364.0, ironMg = 4.62, potassiumMg = 443.0, sodiumMg = 4.8,
                vitaminB1Mg = 0.37, vitaminB2Mg = 0.17, vitaminB3Mg = 1.34, vitaminB6Mg = 0.05
            ),
            source = IFCT_2017,
            confidence = DataConfidence.VERIFIED
        ),
        FoodItem(
            id = "pulse_moong_dal",
            name = "Moong Dal (yellow split, raw)",
            hindiName = "मूंग दाल (कच्ची)",
            searchAliases = listOf("moong", "mung", "moong dal"),
            category = FoodCategory.PULSES_GRAINS,
            foodState = FoodState.RAW,
            defaultServingLabel = "1 katori dry (50g)",
            defaultServingHindi = "1 कटोरी कच्ची मूंग दाल (50 ग्राम)",
            servingGrams = 50.0,
            cupGrams = 190.0,
            nutrientsPer100g = NutrientProfile(
                calories = 326.0, proteinG = 23.9, carbsG = 52.6, fatG = 1.4, fiberG = 9.4, sugarG = 1.9,
                calciumMg = 43.1, ironMg = 3.9, potassiumMg = 1173.0, sodiumMg = 9.1,
                vitaminB1Mg = 0.45, vitaminB2Mg = 0.27, vitaminB3Mg = 2.16, vitaminB6Mg = 0.39
            ),
            source = IFCT_2017,
            confidence = DataConfidence.VERIFIED
        ),
        FoodItem(
            id = "pulse_masoor_dal",
            name = "Masoor Dal (red lentil, raw)",
            hindiName = "मसूर दाल (कच्ची)",
            searchAliases = listOf("masoor", "masur", "red lentil"),
            category = FoodCategory.PULSES_GRAINS,
            foodState = FoodState.RAW,
            defaultServingLabel = "1 katori dry (50g)",
            defaultServingHindi = "1 कटोरी कच्ची मसूर दाल (50 ग्राम)",
            servingGrams = 50.0,
            cupGrams = 190.0,
            nutrientsPer100g = NutrientProfile(
                calories = 322.0, proteinG = 24.4, carbsG = 52.5, fatG = 0.75, fiberG = 10.4, sugarG = 1.5,
                calciumMg = 41.7, ironMg = 7.06, potassiumMg = 787.0, sodiumMg = 10.2,
                vitaminB1Mg = 0.4, vitaminB2Mg = 0.22, vitaminB3Mg = 2.54, vitaminB6Mg = 0.43
            ),
            source = IFCT_2017,
            confidence = DataConfidence.VERIFIED
        ),
        FoodItem(
            id = "pulse_chana_whole",
            name = "Desi Chana / Bengal Gram (whole, raw)",
            hindiName = "काला चना (कच्चा)",
            searchAliases = listOf("chana", "kala chana", "bengal gram"),
            category = FoodCategory.PULSES_GRAINS,
            foodState = FoodState.RAW,
            defaultServingLabel = "1 cup dry (100g)",
            defaultServingHindi = "1 कप कच्चा चना (100 ग्राम)",
            servingGrams = 100.0,
            cupGrams = 190.0,
            nutrientsPer100g = NutrientProfile(
                calories = 287.0, proteinG = 18.8, carbsG = 39.6, fatG = 5.1, fiberG = 25.2, sugarG = 2.5,
                calciumMg = 150.0, ironMg = 6.78, potassiumMg = 944.0, sodiumMg = 26.6,
                vitaminB1Mg = 0.37, vitaminB2Mg = 0.24, vitaminB3Mg = 2.1, vitaminB6Mg = 0.4
            ),
            source = IFCT_2017,
            confidence = DataConfidence.VERIFIED
        ),
        FoodItem(
            id = "pulse_soybean",
            name = "Soybean (dry seeds, raw)",
            hindiName = "सोयाबीन (सूखा)",
            searchAliases = listOf("soybean", "soya", "soyabean"),
            category = FoodCategory.PULSES_GRAINS,
            foodState = FoodState.RAW,
            defaultServingLabel = "50g dry beans",
            defaultServingHindi = "50 ग्राम सोयाबीन",
            servingGrams = 50.0,
            cupGrams = 186.0,
            nutrientsPer100g = NutrientProfile(
                calories = 381.0, proteinG = 37.8, carbsG = 12.7, fatG = 19.4, fiberG = 22.6, sugarG = 4.2,
                calciumMg = 239.0, ironMg = 8.22, potassiumMg = 1632.0, sodiumMg = 2.9,
                vitaminB1Mg = 0.62, vitaminB2Mg = 0.32, vitaminB3Mg = 2.01, vitaminB6Mg = 0.44, vitaminKMcg = 47.0
            ),
            source = IFCT_2017,
            confidence = DataConfidence.VERIFIED
        )
    )

    val nutsAndSeeds: List<FoodItem> = listOf(
        FoodItem(
            id = "nut_almonds",
            name = "Almonds / Badam",
            hindiName = "बादाम",
            searchAliases = listOf("badam", "badaam", "almonds"),
            category = FoodCategory.NUTS_SEEDS,
            foodState = FoodState.RAW,
            defaultServingLabel = "10 almonds (14g)",
            defaultServingHindi = "10 बादाम (14 ग्राम)",
            servingGrams = 14.0,
            cupGrams = 140.0,
            nutrientsPer100g = NutrientProfile(
                calories = 609.0, proteinG = 18.4, carbsG = 10.5, fatG = 58.5, fiberG = 13.1, sugarG = 4.4,
                calciumMg = 228.0, ironMg = 4.59, potassiumMg = 702.0, sodiumMg = 1.5,
                vitaminB1Mg = 0.21, vitaminB2Mg = 0.85, vitaminB3Mg = 3.55, vitaminB6Mg = 0.14, vitaminEMg = 25.6
            ),
            source = IFCT_2017,
            confidence = DataConfidence.VERIFIED
        ),
        FoodItem(
            id = "nut_cashews",
            name = "Cashews / Kaju",
            hindiName = "काजू",
            searchAliases = listOf("kaju", "cashew", "cashews"),
            category = FoodCategory.NUTS_SEEDS,
            foodState = FoodState.RAW,
            defaultServingLabel = "10 cashews (16g)",
            defaultServingHindi = "10 काजू (16 ग्राम)",
            servingGrams = 16.0,
            cupGrams = 135.0,
            nutrientsPer100g = NutrientProfile(
                calories = 582.0, proteinG = 18.8, carbsG = 25.5, fatG = 45.2, fiberG = 3.9, sugarG = 5.9,
                calciumMg = 34.0, ironMg = 5.95, potassiumMg = 632.0, sodiumMg = 7.4,
                vitaminB1Mg = 0.42, vitaminB2Mg = 0.06, vitaminB3Mg = 1.06, vitaminB6Mg = 0.42, vitaminKMcg = 34.1
            ),
            source = IFCT_2017,
            confidence = DataConfidence.VERIFIED
        ),
        FoodItem(
            id = "nut_walnuts",
            name = "Walnuts / Akhrot",
            hindiName = "अखरोट",
            searchAliases = listOf("akhrot", "walnuts"),
            category = FoodCategory.NUTS_SEEDS,
            foodState = FoodState.RAW,
            defaultServingLabel = "5 halves (15g)",
            defaultServingHindi = "5 अखरोट गिरी (15 ग्राम)",
            servingGrams = 15.0,
            cupGrams = 117.0,
            nutrientsPer100g = NutrientProfile(
                calories = 671.0, proteinG = 14.9, carbsG = 10.1, fatG = 64.3, fiberG = 5.4, sugarG = 2.6,
                calciumMg = 94.0, ironMg = 2.75, potassiumMg = 441.0, sodiumMg = 2.0,
                vitaminB1Mg = 0.34, vitaminB2Mg = 0.15, vitaminB3Mg = 1.13, vitaminB6Mg = 0.54, vitaminEMg = 0.7
            ),
            source = IFCT_2017,
            confidence = DataConfidence.VERIFIED
        ),
        FoodItem(
            id = "nut_peanuts",
            name = "Peanuts / Moongfali (roasted)",
            hindiName = "भुनी मूंगफली",
            searchAliases = listOf("moongfali", "mungfali", "shengdana", "peanuts"),
            category = FoodCategory.NUTS_SEEDS,
            foodState = FoodState.COOKED,
            defaultServingLabel = "1 handful (30g)",
            defaultServingHindi = "1 मुट्ठी मूंगफली (30 ग्राम)",
            servingGrams = 30.0,
            cupGrams = 146.0,
            nutrientsPer100g = NutrientProfile(
                calories = 520.0, proteinG = 23.7, carbsG = 17.3, fatG = 39.6, fiberG = 10.4, sugarG = 4.0,
                calciumMg = 54.0, ironMg = 3.44, potassiumMg = 679.0, sodiumMg = 12.2,
                vitaminB1Mg = 0.57, vitaminB2Mg = 0.12, vitaminB3Mg = 14.4, vitaminB6Mg = 0.35, vitaminEMg = 6.9
            ),
            source = IFCT_2017,
            confidence = DataConfidence.VERIFIED
        ),
        FoodItem(
            id = "seed_chia",
            name = "Chia Seeds",
            hindiName = "चिया बीज",
            searchAliases = listOf("chia", "chia seeds"),
            category = FoodCategory.NUTS_SEEDS,
            foodState = FoodState.RAW,
            defaultServingLabel = "1 tbsp (12g)",
            defaultServingHindi = "1 बड़ा चम्मच चिया बीज (12 ग्राम)",
            servingGrams = 12.0,
            cupGrams = 160.0,
            nutrientsPer100g = NutrientProfile(
                calories = 486.0, proteinG = 16.5, carbsG = 42.1, fatG = 30.7, fiberG = 34.4, sugarG = 0.0,
                calciumMg = 631.0, ironMg = 7.7, potassiumMg = 407.0, sodiumMg = 16.0,
                vitaminB1Mg = 0.62, vitaminB2Mg = 0.17, vitaminB3Mg = 8.83, vitaminEMg = 0.5
            ),
            source = INDB_2024,
            confidence = DataConfidence.ESTIMATED
        ),
        FoodItem(
            id = "seed_flax",
            name = "Flax Seeds / Alsi",
            hindiName = "अलसी के बीज",
            searchAliases = listOf("alsi", "flax", "flaxseed", "linseed"),
            category = FoodCategory.NUTS_SEEDS,
            foodState = FoodState.RAW,
            defaultServingLabel = "1 tbsp (10g)",
            defaultServingHindi = "1 बड़ा चम्मच अलसी (10 ग्राम)",
            servingGrams = 10.0,
            cupGrams = 168.0,
            nutrientsPer100g = NutrientProfile(
                calories = 534.0, proteinG = 18.3, carbsG = 28.9, fatG = 42.2, fiberG = 27.3, sugarG = 1.6,
                calciumMg = 255.0, ironMg = 5.73, potassiumMg = 813.0, sodiumMg = 30.0,
                vitaminB1Mg = 1.64, vitaminB2Mg = 0.16, vitaminB3Mg = 3.08, vitaminB6Mg = 0.47
            ),
            source = IFCT_2017,
            confidence = DataConfidence.VERIFIED
        )
    )
}
