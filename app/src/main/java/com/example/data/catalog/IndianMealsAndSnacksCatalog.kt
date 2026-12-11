package com.example.data.catalog

import com.example.data.model.DataConfidence
import com.example.data.model.FoodCategory
import com.example.data.model.FoodItem
import com.example.data.model.FoodState
import com.example.data.model.NutrientProfile

object IndianMealsAndSnacksCatalog {

    private const val IFCT_2017 = "IFCT 2017 (ICMR-NIN)"
    private const val INDB_2024 = "INDB (Indian Nutrient Databank)"

    val all: List<FoodItem> by lazy {
        indianMeals + nonVeg + snacksAndSweets + beverages
    }

    val indianMeals: List<FoodItem> = listOf(
        FoodItem(
            id = "meal_roti_wheat",
            name = "Whole Wheat Roti / Chapati",
            hindiName = "गेहूँ की रोटी / चपाती",
            searchAliases = listOf("roti", "chapati", "phulka", "fulka"),
            category = FoodCategory.INDIAN_MEALS,
            foodState = FoodState.COOKED,
            defaultServingLabel = "1 medium roti (35g)",
            defaultServingHindi = "1 मध्यम रोटी (35 ग्राम)",
            servingGrams = 35.0,
            cupGrams = 100.0,
            nutrientsPer100g = NutrientProfile(
                calories = 297.0, proteinG = 9.8, carbsG = 59.5, fatG = 1.4, fiberG = 9.2, sugarG = 1.0,
                calciumMg = 29.0, ironMg = 3.7, potassiumMg = 270.0, sodiumMg = 12.0,
                vitaminB1Mg = 0.35, vitaminB2Mg = 0.12, vitaminB3Mg = 2.1, vitaminB6Mg = 0.22
            ),
            source = INDB_2024,
            confidence = DataConfidence.VERIFIED,
            recipeNotes = "Prepared from 25g whole wheat atta + water, dry roasted on tawa without ghee.",
            recipeNotesHindi = "25 ग्राम गेहूँ के आटे और पानी से बिना घी के तवे पर सिकी।"
        ),
        FoodItem(
            id = "meal_paratha_plain",
            name = "Plain Paratha (with ghee/oil)",
            hindiName = "सादा पराठा",
            searchAliases = listOf("paratha", "parantha", "plain paratha"),
            category = FoodCategory.INDIAN_MEALS,
            foodState = FoodState.PREPARED,
            defaultServingLabel = "1 paratha (60g)",
            defaultServingHindi = "1 पराठा (60 ग्राम)",
            servingGrams = 60.0,
            nutrientsPer100g = NutrientProfile(
                calories = 326.0, proteinG = 7.4, carbsG = 46.5, fatG = 12.1, fiberG = 6.8, sugarG = 1.2,
                calciumMg = 24.0, ironMg = 2.7, potassiumMg = 195.0, sodiumMg = 245.0,
                vitaminAMcg = 45.0, vitaminB1Mg = 0.24, vitaminB3Mg = 1.5
            ),
            source = INDB_2024,
            confidence = DataConfidence.ESTIMATED,
            recipeNotes = "Includes ~6g oil/ghee per paratha (60g cooked weight).",
            recipeNotesHindi = "प्रति पराठा (~60 ग्राम) लगभग 6 ग्राम घी/तेल शामिल।"
        ),
        FoodItem(
            id = "meal_aloo_paratha",
            name = "Aloo Paratha (with butter/ghee)",
            hindiName = "आलू पराठा",
            searchAliases = listOf("aloo paratha", "alu paratha"),
            category = FoodCategory.INDIAN_MEALS,
            foodState = FoodState.PREPARED,
            defaultServingLabel = "1 stuffed paratha (110g)",
            defaultServingHindi = "1 आलू पराठा (110 ग्राम)",
            servingGrams = 110.0,
            nutrientsPer100g = NutrientProfile(
                calories = 262.0, proteinG = 5.4, carbsG = 38.2, fatG = 9.6, fiberG = 4.6, sugarG = 1.4,
                calciumMg = 20.0, ironMg = 1.9, potassiumMg = 265.0, sodiumMg = 320.0,
                vitaminAMcg = 38.0, vitaminB1Mg = 0.18, vitaminCMg = 4.5
            ),
            source = INDB_2024,
            confidence = DataConfidence.ESTIMATED,
            recipeNotes = "Whole wheat dough stuffed with spiced mashed potato + ~8g ghee/oil for roasting.",
            recipeNotesHindi = "मसालेदार आलू भरावन और सेकने के लिए ~8 ग्राम घी/तेल शामिल।"
        ),
        FoodItem(
            id = "meal_dal_toor_cooked",
            name = "Toor Dal Tadka (cooked)",
            hindiName = "अरहर / तूर दाल तड़का",
            searchAliases = listOf("dal", "toor dal", "arhar dal", "dal tadka", "daal"),
            category = FoodCategory.INDIAN_MEALS,
            foodState = FoodState.PREPARED,
            defaultServingLabel = "1 katori (150g)",
            defaultServingHindi = "1 कटोरी दाल (150 ग्राम)",
            servingGrams = 150.0,
            cupGrams = 200.0,
            mlDensity = 1.02,
            nutrientsPer100g = NutrientProfile(
                calories = 118.0, proteinG = 5.8, carbsG = 15.6, fatG = 3.5, fiberG = 2.9, sugarG = 1.1,
                calciumMg = 24.0, ironMg = 1.4, potassiumMg = 285.0, sodiumMg = 290.0,
                vitaminAMcg = 18.0, vitaminB1Mg = 0.1, vitaminB3Mg = 0.8
            ),
            source = INDB_2024,
            confidence = DataConfidence.ESTIMATED,
            recipeNotes = "Cooked with ~1:3 dry dal to water plus ~1 tsp ghee/oil tadka with onion & tomato.",
            recipeNotesHindi = "1:3 दाल-पानी अनुपात और ~1 छोटा चम्मच घी/तेल तड़के सहित।"
        ),
        FoodItem(
            id = "meal_rice_steamed",
            name = "Steamed White Rice (cooked)",
            hindiName = "उबले सफेद चावल (भात)",
            searchAliases = listOf("rice", "chawal", "bhaat", "steamed rice", "boiled rice"),
            category = FoodCategory.INDIAN_MEALS,
            foodState = FoodState.COOKED,
            defaultServingLabel = "1 katori (150g)",
            defaultServingHindi = "1 कटोरी पके चावल (150 ग्राम)",
            servingGrams = 150.0,
            cupGrams = 180.0,
            nutrientsPer100g = NutrientProfile(
                calories = 130.0, proteinG = 2.7, carbsG = 28.2, fatG = 0.3, fiberG = 0.6, sugarG = 0.1,
                calciumMg = 4.0, ironMg = 0.25, potassiumMg = 38.0, sodiumMg = 2.0,
                vitaminB1Mg = 0.02, vitaminB3Mg = 0.5
            ),
            source = INDB_2024,
            confidence = DataConfidence.VERIFIED,
            recipeNotes = "100g raw milled rice absorbs water to yield ~270g cooked steamed rice.",
            recipeNotesHindi = "100 ग्राम कच्चा चावल पकने पर पानी सोखकर ~270 ग्राम पका चावल बनता है।"
        ),
        FoodItem(
            id = "meal_khichdi",
            name = "Moong Dal Khichdi",
            hindiName = "मूंग दाल खिचड़ी",
            searchAliases = listOf("khichdi", "khichadi", "moong khichdi"),
            category = FoodCategory.INDIAN_MEALS,
            foodState = FoodState.PREPARED,
            defaultServingLabel = "1 bowl (220g)",
            defaultServingHindi = "1 बाउल खिचड़ी (220 ग्राम)",
            servingGrams = 220.0,
            cupGrams = 220.0,
            nutrientsPer100g = NutrientProfile(
                calories = 114.0, proteinG = 4.2, carbsG = 17.8, fatG = 2.8, fiberG = 1.6, sugarG = 0.5,
                calciumMg = 16.0, ironMg = 0.9, potassiumMg = 145.0, sodiumMg = 240.0,
                vitaminAMcg = 22.0, vitaminB1Mg = 0.08
            ),
            source = INDB_2024,
            confidence = DataConfidence.ESTIMATED,
            recipeNotes = "Equal parts rice & yellow moong dal cooked soft with ~1 tsp desi ghee.",
            recipeNotesHindi = "बराबर चावल और मूंग दाल को ~1 चम्मच घी के साथ पकाया गया।"
        ),
        FoodItem(
            id = "meal_rajma",
            name = "Rajma Masala (kidney bean curry)",
            hindiName = "राजमा मसाला",
            searchAliases = listOf("rajma", "rajma chawal", "kidney beans"),
            category = FoodCategory.INDIAN_MEALS,
            foodState = FoodState.PREPARED,
            defaultServingLabel = "1 katori (180g)",
            defaultServingHindi = "1 कटोरी राजमा (180 ग्राम)",
            servingGrams = 180.0,
            cupGrams = 210.0,
            nutrientsPer100g = NutrientProfile(
                calories = 135.0, proteinG = 6.2, carbsG = 18.4, fatG = 4.1, fiberG = 4.8, sugarG = 1.8,
                calciumMg = 32.0, ironMg = 1.9, potassiumMg = 340.0, sodiumMg = 310.0,
                vitaminAMcg = 19.0, vitaminB1Mg = 0.11, vitaminCMg = 3.2
            ),
            source = INDB_2024,
            confidence = DataConfidence.ESTIMATED,
            recipeNotes = "Boiled rajma simmered in onion-tomato gravy with ~1.5 tsp oil per serving.",
            recipeNotesHindi = "प्याज़-टमाटर ग्रेवी और ~1.5 चम्मच तेल के साथ तैयार।"
        ),
        FoodItem(
            id = "meal_chole",
            name = "Chole / Chana Masala",
            hindiName = "छोले मसाला",
            searchAliases = listOf("chole", "chhole", "chana masala", "chickpea curry"),
            category = FoodCategory.INDIAN_MEALS,
            foodState = FoodState.PREPARED,
            defaultServingLabel = "1 katori (180g)",
            defaultServingHindi = "1 कटोरी छोले (180 ग्राम)",
            servingGrams = 180.0,
            cupGrams = 210.0,
            nutrientsPer100g = NutrientProfile(
                calories = 152.0, proteinG = 6.4, carbsG = 20.1, fatG = 5.2, fiberG = 5.0, sugarG = 2.1,
                calciumMg = 38.0, ironMg = 2.1, potassiumMg = 275.0, sodiumMg = 340.0,
                vitaminAMcg = 16.0, vitaminB6Mg = 0.14, vitaminCMg = 3.0
            ),
            source = INDB_2024,
            confidence = DataConfidence.ESTIMATED,
            recipeNotes = "Kabuli chana cooked in spiced onion-tomato masala with cooking oil.",
            recipeNotesHindi = "काबुली चना, मसाला ग्रेवी और कुकिंग ऑयल सहित।"
        ),
        FoodItem(
            id = "meal_idli",
            name = "Steamed Idli",
            hindiName = "इडली (भाप में पकी)",
            searchAliases = listOf("idli", "idly"),
            category = FoodCategory.INDIAN_MEALS,
            foodState = FoodState.COOKED,
            defaultServingLabel = "2 idlis (80g)",
            defaultServingHindi = "2 इडली (80 ग्राम)",
            servingGrams = 40.0,
            nutrientsPer100g = NutrientProfile(
                calories = 146.0, proteinG = 4.6, carbsG = 30.2, fatG = 0.6, fiberG = 1.4, sugarG = 0.4,
                calciumMg = 16.0, ironMg = 0.9, potassiumMg = 95.0, sodiumMg = 210.0,
                vitaminB1Mg = 0.08, vitaminB2Mg = 0.06
            ),
            source = INDB_2024,
            confidence = DataConfidence.VERIFIED,
            recipeNotes = "Fermented parboiled rice and urad dal batter steamed without oil.",
            recipeNotesHindi = "चावल और उड़द दाल के खमीर उठे घोल से बिना तेल भाप में पकी।"
        ),
        FoodItem(
            id = "meal_dosa_plain",
            name = "Plain Dosa",
            hindiName = "सादा डोसा",
            searchAliases = listOf("dosa", "plain dosa", "dosai"),
            category = FoodCategory.INDIAN_MEALS,
            foodState = FoodState.PREPARED,
            defaultServingLabel = "1 dosa (85g)",
            defaultServingHindi = "1 सादा डोसा (85 ग्राम)",
            servingGrams = 85.0,
            nutrientsPer100g = NutrientProfile(
                calories = 198.0, proteinG = 4.9, carbsG = 33.4, fatG = 4.8, fiberG = 1.5, sugarG = 0.5,
                calciumMg = 18.0, ironMg = 1.0, potassiumMg = 105.0, sodiumMg = 260.0,
                vitaminB1Mg = 0.08, vitaminB3Mg = 0.9
            ),
            source = INDB_2024,
            confidence = DataConfidence.ESTIMATED,
            recipeNotes = "Fermented rice-urad batter crisped on tawa with ~1 tsp oil.",
            recipeNotesHindi = "तवे पर ~1 छोटा चम्मच तेल के साथ सेका गया सादा डोसा।"
        ),
        FoodItem(
            id = "meal_masala_dosa",
            name = "Masala Dosa (with potato filling)",
            hindiName = "मसाला डोसा",
            searchAliases = listOf("masala dosa"),
            category = FoodCategory.INDIAN_MEALS,
            foodState = FoodState.PREPARED,
            defaultServingLabel = "1 masala dosa (170g)",
            defaultServingHindi = "1 मसाला डोसा (170 ग्राम)",
            servingGrams = 170.0,
            nutrientsPer100g = NutrientProfile(
                calories = 186.0, proteinG = 4.1, carbsG = 28.5, fatG = 6.2, fiberG = 2.0, sugarG = 1.1,
                calciumMg = 17.0, ironMg = 1.0, potassiumMg = 215.0, sodiumMg = 310.0,
                vitaminB1Mg = 0.09, vitaminCMg = 4.2
            ),
            source = INDB_2024,
            confidence = DataConfidence.ESTIMATED,
            recipeNotes = "Crisp dosa with spiced potato bhaji stuffing and oil/ghee.",
            recipeNotesHindi = "आलू भाजी मसाला भरावन और तेल/घी सहित।"
        ),
        FoodItem(
            id = "meal_poha",
            name = "Kanda Poha (flattened rice with peanuts)",
            hindiName = "कांदा पोहा",
            searchAliases = listOf("poha", "kanda poha", "pohe", "chivda"),
            category = FoodCategory.INDIAN_MEALS,
            foodState = FoodState.PREPARED,
            defaultServingLabel = "1 plate (160g)",
            defaultServingHindi = "1 प्लेट पोहा (160 ग्राम)",
            servingGrams = 160.0,
            cupGrams = 150.0,
            nutrientsPer100g = NutrientProfile(
                calories = 158.0, proteinG = 3.4, carbsG = 26.8, fatG = 4.2, fiberG = 1.8, sugarG = 1.4,
                calciumMg = 18.0, ironMg = 2.2, potassiumMg = 135.0, sodiumMg = 275.0,
                vitaminB1Mg = 0.08, vitaminB3Mg = 1.4, vitaminCMg = 3.5
            ),
            source = INDB_2024,
            confidence = DataConfidence.ESTIMATED,
            recipeNotes = "Includes medium poha, onion, roasted peanuts, mustard seeds & ~1.5 tsp oil.",
            recipeNotesHindi = "पोहा, प्याज़, भुनी मूंगफली और ~1.5 चम्मच तेल शामिल।"
        ),
        FoodItem(
            id = "meal_upma",
            name = "Suji / Rava Upma",
            hindiName = "सूजी उपमा",
            searchAliases = listOf("upma", "rava upma", "suji upma"),
            category = FoodCategory.INDIAN_MEALS,
            foodState = FoodState.PREPARED,
            defaultServingLabel = "1 bowl (160g)",
            defaultServingHindi = "1 कटोरी उपमा (160 ग्राम)",
            servingGrams = 160.0,
            cupGrams = 160.0,
            nutrientsPer100g = NutrientProfile(
                calories = 148.0, proteinG = 3.6, carbsG = 23.4, fatG = 4.4, fiberG = 1.6, sugarG = 0.9,
                calciumMg = 14.0, ironMg = 0.9, potassiumMg = 92.0, sodiumMg = 265.0,
                vitaminB1Mg = 0.09, vitaminB3Mg = 0.9
            ),
            source = INDB_2024,
            confidence = DataConfidence.ESTIMATED,
            recipeNotes = "Semolina cooked with vegetables, tempering, and ~1.5 tsp oil/ghee.",
            recipeNotesHindi = "सूजी, सब्ज़ियाँ और ~1.5 छोटा चम्मच घी/तेल तड़के के साथ।"
        ),
        FoodItem(
            id = "meal_pulao",
            name = "Vegetable Pulao",
            hindiName = "वेज पुलाव",
            searchAliases = listOf("pulao", "pulav", "veg pulao"),
            category = FoodCategory.INDIAN_MEALS,
            foodState = FoodState.PREPARED,
            defaultServingLabel = "1 bowl (200g)",
            defaultServingHindi = "1 बाउल पुलाव (200 ग्राम)",
            servingGrams = 200.0,
            cupGrams = 190.0,
            nutrientsPer100g = NutrientProfile(
                calories = 152.0, proteinG = 3.3, carbsG = 24.8, fatG = 4.3, fiberG = 1.7, sugarG = 1.2,
                calciumMg = 16.0, ironMg = 0.8, potassiumMg = 128.0, sodiumMg = 285.0,
                vitaminAMcg = 48.0, vitaminCMg = 4.0
            ),
            source = INDB_2024,
            confidence = DataConfidence.ESTIMATED,
            recipeNotes = "Basmati rice cooked with peas, carrots, beans, whole spices & ghee/oil.",
            recipeNotesHindi = "बासमती चावल, मटर, गाजर और घी/तेल के साथ तैयार।"
        ),
        FoodItem(
            id = "meal_biryani_chicken",
            name = "Chicken Biryani (Hyderabadi style)",
            hindiName = "चिकन बिरयानी",
            searchAliases = listOf("biryani", "chicken biryani", "dum biryani"),
            category = FoodCategory.INDIAN_MEALS,
            foodState = FoodState.PREPARED,
            defaultServingLabel = "1 plate (280g)",
            defaultServingHindi = "1 प्लेट चिकन बिरयानी (280 ग्राम)",
            servingGrams = 280.0,
            cupGrams = 220.0,
            nutrientsPer100g = NutrientProfile(
                calories = 185.0, proteinG = 10.4, carbsG = 19.6, fatG = 7.2, fiberG = 1.0, sugarG = 0.9,
                calciumMg = 24.0, ironMg = 1.1, potassiumMg = 175.0, sodiumMg = 360.0,
                vitaminAMcg = 22.0, vitaminB3Mg = 2.8, vitaminB6Mg = 0.18, vitaminB12Mcg = 0.25
            ),
            source = INDB_2024,
            confidence = DataConfidence.ESTIMATED,
            recipeNotes = "Layered basmati rice, marinated chicken, curd, fried onions, and ghee/oil.",
            recipeNotesHindi = "बासमती चावल, चिकन, दही, भुना प्याज़ और घी/तेल सहित।"
        ),
        FoodItem(
            id = "meal_sambar",
            name = "South Indian Sambar",
            hindiName = "सांभर",
            searchAliases = listOf("sambar", "sambhar"),
            category = FoodCategory.INDIAN_MEALS,
            foodState = FoodState.PREPARED,
            defaultServingLabel = "1 bowl (180ml)",
            defaultServingHindi = "1 कटोरी सांभर (180 मिली)",
            servingGrams = 185.0,
            cupGrams = 210.0,
            mlDensity = 1.03,
            nutrientsPer100g = NutrientProfile(
                calories = 64.0, proteinG = 2.8, carbsG = 9.4, fatG = 1.7, fiberG = 2.2, sugarG = 1.6,
                calciumMg = 26.0, ironMg = 0.9, potassiumMg = 195.0, sodiumMg = 270.0,
                vitaminAMcg = 34.0, vitaminCMg = 5.5
            ),
            source = INDB_2024,
            confidence = DataConfidence.ESTIMATED,
            recipeNotes = "Toor dal, drumstick/pumpkin, tamarind, sambar powder, and mustard tadka.",
            recipeNotesHindi = "तूर दाल, सब्ज़ियाँ, इमली और राई-करी पत्ता तड़का।"
        ),
        FoodItem(
            id = "meal_palak_paneer",
            name = "Palak Paneer",
            hindiName = "पालक पनीर",
            searchAliases = listOf("palak paneer", "saag paneer"),
            category = FoodCategory.INDIAN_MEALS,
            foodState = FoodState.PREPARED,
            defaultServingLabel = "1 katori (180g)",
            defaultServingHindi = "1 कटोरी पालक पनीर (180 ग्राम)",
            servingGrams = 180.0,
            cupGrams = 200.0,
            nutrientsPer100g = NutrientProfile(
                calories = 158.0, proteinG = 7.9, carbsG = 5.4, fatG = 11.8, fiberG = 2.1, sugarG = 1.3,
                calciumMg = 195.0, ironMg = 2.3, potassiumMg = 295.0, sodiumMg = 320.0,
                vitaminAMcg = 285.0, vitaminB2Mg = 0.16, vitaminCMg = 11.0, vitaminKMcg = 210.0
            ),
            source = INDB_2024,
            confidence = DataConfidence.ESTIMATED,
            recipeNotes = "Blanched spinach puree with paneer cubes, garlic, and ghee/butter.",
            recipeNotesHindi = "पालक प्यूरी, पनीर क्यूब्स और घी/मक्खन तड़के के साथ।"
        ),
        FoodItem(
            id = "meal_besan_chilla",
            name = "Besan Chilla (savory gram flour pancake)",
            hindiName = "बेसन चीला",
            searchAliases = listOf("besan chilla", "chilla", "puda"),
            category = FoodCategory.INDIAN_MEALS,
            foodState = FoodState.PREPARED,
            defaultServingLabel = "1 chilla (65g)",
            defaultServingHindi = "1 बेसन चीला (65 ग्राम)",
            servingGrams = 65.0,
            nutrientsPer100g = NutrientProfile(
                calories = 208.0, proteinG = 9.4, carbsG = 24.5, fatG = 7.8, fiberG = 4.4, sugarG = 1.2,
                calciumMg = 36.0, ironMg = 2.4, potassiumMg = 310.0, sodiumMg = 260.0,
                vitaminB1Mg = 0.16, vitaminB6Mg = 0.18
            ),
            source = INDB_2024,
            confidence = DataConfidence.ESTIMATED,
            recipeNotes = "Regional North/West Indian breakfast made with gram flour, onion, spices & ~1 tsp oil.",
            recipeNotesHindi = "बेसन, प्याज़, मसालों और ~1 चम्मच तेल से बना चीला।"
        )
    )

    val nonVeg: List<FoodItem> = listOf(
        FoodItem(
            id = "nv_egg_boiled",
            name = "Egg (whole, boiled)",
            hindiName = "उबला अंडा",
            searchAliases = listOf("anda", "egg", "boiled egg"),
            category = FoodCategory.NON_VEG,
            foodState = FoodState.COOKED,
            defaultServingLabel = "1 whole egg (50g)",
            defaultServingHindi = "1 उबला अंडा (50 ग्राम)",
            servingGrams = 50.0,
            nutrientsPer100g = NutrientProfile(
                calories = 155.0, proteinG = 12.6, carbsG = 1.1, fatG = 10.6, fiberG = 0.0, sugarG = 1.1,
                calciumMg = 50.0, ironMg = 1.2, potassiumMg = 126.0, sodiumMg = 124.0,
                vitaminAMcg = 149.0, vitaminB2Mg = 0.51, vitaminB6Mg = 0.12, vitaminB12Mcg = 1.11,
                vitaminDMcg = 2.2, vitaminEMg = 1.03
            ),
            source = IFCT_2017,
            confidence = DataConfidence.VERIFIED
        ),
        FoodItem(
            id = "nv_chicken_breast",
            name = "Chicken Breast (skinless, cooked)",
            hindiName = "चिकन ब्रेस्ट (पका हुआ)",
            searchAliases = listOf("chicken", "chicken breast", "murga"),
            category = FoodCategory.NON_VEG,
            foodState = FoodState.COOKED,
            defaultServingLabel = "1 piece (120g)",
            defaultServingHindi = "1 पीस चिकन (120 ग्राम)",
            servingGrams = 120.0,
            nutrientsPer100g = NutrientProfile(
                calories = 165.0, proteinG = 31.0, carbsG = 0.0, fatG = 3.6, fiberG = 0.0, sugarG = 0.0,
                calciumMg = 15.0, ironMg = 1.0, potassiumMg = 256.0, sodiumMg = 74.0,
                vitaminB1Mg = 0.07, vitaminB2Mg = 0.11, vitaminB3Mg = 13.7, vitaminB6Mg = 0.6,
                vitaminB12Mcg = 0.34, vitaminEMg = 0.27
            ),
            source = IFCT_2017,
            confidence = DataConfidence.VERIFIED
        ),
        FoodItem(
            id = "nv_chicken_curry",
            name = "Chicken Curry (home-style)",
            hindiName = "चिकन करी",
            searchAliases = listOf("chicken curry", "tari wala chicken"),
            category = FoodCategory.NON_VEG,
            foodState = FoodState.PREPARED,
            defaultServingLabel = "1 bowl (200g)",
            defaultServingHindi = "1 कटोरी चिकन करी (200 ग्राम)",
            servingGrams = 200.0,
            cupGrams = 200.0,
            nutrientsPer100g = NutrientProfile(
                calories = 154.0, proteinG = 14.5, carbsG = 4.2, fatG = 8.6, fiberG = 0.8, sugarG = 1.3,
                calciumMg = 22.0, ironMg = 1.1, potassiumMg = 215.0, sodiumMg = 340.0,
                vitaminAMcg = 28.0, vitaminB3Mg = 5.4, vitaminB6Mg = 0.28, vitaminB12Mcg = 0.3
            ),
            source = INDB_2024,
            confidence = DataConfidence.ESTIMATED,
            recipeNotes = "Bone-in chicken cooked in onion-tomato-ginger gravy with ~1.5 tbsp oil per 4 servings.",
            recipeNotesHindi = "प्याज़-टमाटर ग्रेवी और कुकिंग ऑयल के साथ घर जैसी चिकन करी।"
        ),
        FoodItem(
            id = "nv_fish_rohu",
            name = "Rohu Fish Curry / Cooked Fish",
            hindiName = "रोहू मछली करी",
            searchAliases = listOf("fish", "machli", "rohu", "machhli", "fish curry"),
            category = FoodCategory.NON_VEG,
            foodState = FoodState.PREPARED,
            defaultServingLabel = "1 serving (150g)",
            defaultServingHindi = "1 सर्विंग मछली (150 ग्राम)",
            servingGrams = 150.0,
            nutrientsPer100g = NutrientProfile(
                calories = 138.0, proteinG = 15.8, carbsG = 2.6, fatG = 7.0, fiberG = 0.4, sugarG = 0.6,
                calciumMg = 165.0, ironMg = 1.1, potassiumMg = 275.0, sodiumMg = 280.0,
                vitaminAMcg = 24.0, vitaminB3Mg = 2.6, vitaminB12Mcg = 1.8, vitaminDMcg = 4.2
            ),
            source = IFCT_2017,
            confidence = DataConfidence.ESTIMATED,
            recipeNotes = "Freshwater Rohu cooked with mustard/turmeric gravy and cooking oil.",
            recipeNotesHindi = "रोहू मछली हल्दी-सरसों मसाला और तेल के साथ पकी।"
        ),
        FoodItem(
            id = "nv_mutton_curry",
            name = "Mutton Curry",
            hindiName = "मटन करी",
            searchAliases = listOf("mutton", "goat meat", "bakra", "mutton curry"),
            category = FoodCategory.NON_VEG,
            foodState = FoodState.PREPARED,
            defaultServingLabel = "1 bowl (180g)",
            defaultServingHindi = "1 कटोरी मटन करी (180 ग्राम)",
            servingGrams = 180.0,
            nutrientsPer100g = NutrientProfile(
                calories = 196.0, proteinG = 15.2, carbsG = 3.8, fatG = 13.4, fiberG = 0.7, sugarG = 1.0,
                calciumMg = 18.0, ironMg = 2.1, potassiumMg = 240.0, sodiumMg = 350.0,
                vitaminB2Mg = 0.18, vitaminB3Mg = 4.1, vitaminB6Mg = 0.22, vitaminB12Mcg = 1.6
            ),
            source = INDB_2024,
            confidence = DataConfidence.ESTIMATED,
            recipeNotes = "Goat meat simmered in whole spice gravy with oil/ghee.",
            recipeNotesHindi = "खड़े मसालों और तेल/घी के साथ पकी मटन करी।"
        )
    )

    val snacksAndSweets: List<FoodItem> = listOf(
        FoodItem(
            id = "snack_samosa",
            name = "Aloo Samosa (deep fried)",
            hindiName = "आलू समोसा",
            searchAliases = listOf("samosa", "aloo samosa"),
            category = FoodCategory.SNACKS_SWEETS,
            foodState = FoodState.PREPARED,
            defaultServingLabel = "1 piece (85g)",
            defaultServingHindi = "1 समोसा (85 ग्राम)",
            servingGrams = 85.0,
            nutrientsPer100g = NutrientProfile(
                calories = 308.0, proteinG = 4.9, carbsG = 34.8, fatG = 16.8, fiberG = 2.6, sugarG = 1.6,
                calciumMg = 18.0, ironMg = 1.4, potassiumMg = 230.0, sodiumMg = 410.0,
                vitaminB1Mg = 0.09, vitaminCMg = 3.0
            ),
            source = INDB_2024,
            confidence = DataConfidence.ESTIMATED,
            recipeNotes = "Refined flour crust with spiced potato-pea filling, deep-fried in oil.",
            recipeNotesHindi = "मैदा परत और आलू-मटर भरावन, तेल में तला हुआ।"
        ),
        FoodItem(
            id = "snack_pakora",
            name = "Onion / Mix Veg Pakora",
            hindiName = "प्याज़ / मिक्स पकोड़ा",
            searchAliases = listOf("pakora", "pakoda", "bhajiya", "bhajia"),
            category = FoodCategory.SNACKS_SWEETS,
            foodState = FoodState.PREPARED,
            defaultServingLabel = "4 pieces (80g)",
            defaultServingHindi = "4 पकोड़े (80 ग्राम)",
            servingGrams = 80.0,
            nutrientsPer100g = NutrientProfile(
                calories = 286.0, proteinG = 6.2, carbsG = 27.4, fatG = 16.9, fiberG = 3.2, sugarG = 2.0,
                calciumMg = 28.0, ironMg = 1.7, potassiumMg = 245.0, sodiumMg = 385.0,
                vitaminB1Mg = 0.1, vitaminCMg = 3.5
            ),
            source = INDB_2024,
            confidence = DataConfidence.ESTIMATED,
            recipeNotes = "Besan batter fritters deep-fried in vegetable oil.",
            recipeNotesHindi = "बेसन और सब्ज़ियों के तेल में तले पकोड़े।"
        ),
        FoodItem(
            id = "snack_dhokla",
            name = "Khaman Dhokla (Gujarati steamed)",
            hindiName = "खमन ढोकला",
            searchAliases = listOf("dhokla", "khaman", "khaman dhokla"),
            category = FoodCategory.SNACKS_SWEETS,
            foodState = FoodState.PREPARED,
            defaultServingLabel = "2 pieces (80g)",
            defaultServingHindi = "2 पीस ढोकला (80 ग्राम)",
            servingGrams = 80.0,
            nutrientsPer100g = NutrientProfile(
                calories = 162.0, proteinG = 6.4, carbsG = 24.5, fatG = 4.2, fiberG = 2.8, sugarG = 4.6,
                calciumMg = 26.0, ironMg = 1.5, potassiumMg = 215.0, sodiumMg = 390.0,
                vitaminB1Mg = 0.08
            ),
            source = INDB_2024,
            confidence = DataConfidence.ESTIMATED,
            recipeNotes = "Steamed gram flour snack tempered with mustard seeds, curry leaves & ~1 tsp oil.",
            recipeNotesHindi = "भाप में पका बेसन ढोकला, राई-करी पत्ता तड़के और हल्की चीनी सहित।"
        ),
        FoodItem(
            id = "snack_biscuit",
            name = "Marie / Tea Biscuit",
            hindiName = "चाय बिस्कुट (मैरी)",
            searchAliases = listOf("biscuit", "biskut", "marie biscuit", "parle"),
            category = FoodCategory.SNACKS_SWEETS,
            foodState = FoodState.PREPARED,
            defaultServingLabel = "3 biscuits (24g)",
            defaultServingHindi = "3 बिस्कुट (24 ग्राम)",
            servingGrams = 24.0,
            nutrientsPer100g = NutrientProfile(
                calories = 442.0, proteinG = 7.1, carbsG = 74.5, fatG = 12.6, fiberG = 2.0, sugarG = 22.5,
                calciumMg = 32.0, ironMg = 1.9, potassiumMg = 115.0, sodiumMg = 310.0
            ),
            source = INDB_2024,
            confidence = DataConfidence.ESTIMATED
        ),
        FoodItem(
            id = "sweet_besan_ladoo",
            name = "Besan Ladoo",
            hindiName = "बेसन लड्डू",
            searchAliases = listOf("ladoo", "laddu", "besan ladoo", "besan laddu"),
            category = FoodCategory.SNACKS_SWEETS,
            foodState = FoodState.PREPARED,
            defaultServingLabel = "1 ladoo (40g)",
            defaultServingHindi = "1 बेसन लड्डू (40 ग्राम)",
            servingGrams = 40.0,
            nutrientsPer100g = NutrientProfile(
                calories = 465.0, proteinG = 8.4, carbsG = 52.0, fatG = 24.8, fiberG = 3.2, sugarG = 32.0,
                calciumMg = 26.0, ironMg = 1.9, potassiumMg = 250.0, sodiumMg = 18.0,
                vitaminAMcg = 165.0
            ),
            source = INDB_2024,
            confidence = DataConfidence.ESTIMATED,
            recipeNotes = "Roasted gram flour, powdered sugar, and desi ghee.",
            recipeNotesHindi = "भुना बेसन, बूरा शक्कर और देसी घी से निर्मित।"
        ),
        FoodItem(
            id = "sweet_jalebi",
            name = "Jalebi",
            hindiName = "जलेबी",
            searchAliases = listOf("jalebi"),
            category = FoodCategory.SNACKS_SWEETS,
            foodState = FoodState.PREPARED,
            defaultServingLabel = "2 pieces (60g)",
            defaultServingHindi = "2 जलेबी (60 ग्राम)",
            servingGrams = 60.0,
            nutrientsPer100g = NutrientProfile(
                calories = 398.0, proteinG = 2.4, carbsG = 63.5, fatG = 15.2, fiberG = 0.6, sugarG = 42.0,
                calciumMg = 14.0, ironMg = 0.8, potassiumMg = 48.0, sodiumMg = 22.0
            ),
            source = INDB_2024,
            confidence = DataConfidence.ESTIMATED,
            recipeNotes = "Fermented maida batter fried in ghee/oil and soaked in sugar syrup.",
            recipeNotesHindi = "तली हुई मैदा और चाशनी में डूबी जलेबी।"
        ),
        FoodItem(
            id = "sweet_gulab_jamun",
            name = "Gulab Jamun",
            hindiName = "गुलाब जामुन",
            searchAliases = listOf("gulab jamun", "jamun"),
            category = FoodCategory.SNACKS_SWEETS,
            foodState = FoodState.PREPARED,
            defaultServingLabel = "1 piece (45g)",
            defaultServingHindi = "1 गुलाब जामुन (45 ग्राम)",
            servingGrams = 45.0,
            nutrientsPer100g = NutrientProfile(
                calories = 342.0, proteinG = 4.2, carbsG = 52.8, fatG = 12.6, fiberG = 0.4, sugarG = 38.5,
                calciumMg = 68.0, ironMg = 0.5, potassiumMg = 92.0, sodiumMg = 38.0,
                vitaminAMcg = 62.0
            ),
            source = INDB_2024,
            confidence = DataConfidence.ESTIMATED,
            recipeNotes = "Khoya/milk-solid dumplings fried and steeped in cardamom sugar syrup.",
            recipeNotesHindi = "खोया बॉल्स को घी में तलकर चीनी की चाशनी में डुबोया गया।"
        ),
        FoodItem(
            id = "sweet_kheer",
            name = "Rice Kheer / Payasam",
            hindiName = "चावल की खीर",
            searchAliases = listOf("kheer", "payasam", "rice kheer"),
            category = FoodCategory.SNACKS_SWEETS,
            foodState = FoodState.PREPARED,
            defaultServingLabel = "1 katori (150g)",
            defaultServingHindi = "1 कटोरी खीर (150 ग्राम)",
            servingGrams = 150.0,
            cupGrams = 180.0,
            nutrientsPer100g = NutrientProfile(
                calories = 148.0, proteinG = 3.8, carbsG = 22.6, fatG = 4.7, fiberG = 0.3, sugarG = 14.5,
                calciumMg = 112.0, ironMg = 0.3, potassiumMg = 145.0, sodiumMg = 42.0,
                vitaminAMcg = 46.0, vitaminB12Mcg = 0.35
            ),
            source = INDB_2024,
            confidence = DataConfidence.ESTIMATED,
            recipeNotes = "Whole milk simmered with rice, sugar, cardamom & chopped almonds/cashews.",
            recipeNotesHindi = "फुल क्रीम दूध, चावल, चीनी और सूखे मेवों से तैयार।"
        )
    )

    val beverages: List<FoodItem> = listOf(
        FoodItem(
            id = "bev_masala_chai",
            name = "Masala Chai (with milk & sugar)",
            hindiName = "मसाला चाय (दूध और चीनी)",
            searchAliases = listOf("chai", "tea", "masala chai", "adrak chai"),
            category = FoodCategory.BEVERAGES,
            foodState = FoodState.PREPARED,
            defaultServingLabel = "1 cup (150ml)",
            defaultServingHindi = "1 कप चाय (150 मिली)",
            servingGrams = 153.0,
            cupGrams = 153.0,
            mlDensity = 1.02,
            nutrientsPer100g = NutrientProfile(
                calories = 46.0, proteinG = 1.5, carbsG = 6.2, fatG = 1.6, fiberG = 0.0, sugarG = 5.4,
                calciumMg = 52.0, ironMg = 0.1, potassiumMg = 72.0, sodiumMg = 18.0,
                vitaminB2Mg = 0.07, vitaminB12Mcg = 0.15
            ),
            source = INDB_2024,
            confidence = DataConfidence.ESTIMATED,
            recipeNotes = "Prepared with 50% milk, 50% water, tea leaves & ~1.5 tsp sugar per 150ml cup.",
            recipeNotesHindi = "आधा दूध-आधा पानी और ~1.5 छोटा चम्मच चीनी प्रति कप।"
        ),
        FoodItem(
            id = "bev_coffee_milk",
            name = "Filter Coffee (with milk & sugar)",
            hindiName = "फ़िल्टर कॉफ़ी (दूध व चीनी)",
            searchAliases = listOf("coffee", "filter coffee", "kaapi"),
            category = FoodCategory.BEVERAGES,
            foodState = FoodState.PREPARED,
            defaultServingLabel = "1 cup (150ml)",
            defaultServingHindi = "1 कप कॉफ़ी (150 मिली)",
            servingGrams = 153.0,
            cupGrams = 153.0,
            mlDensity = 1.02,
            nutrientsPer100g = NutrientProfile(
                calories = 52.0, proteinG = 1.8, carbsG = 6.8, fatG = 1.9, fiberG = 0.0, sugarG = 6.0,
                calciumMg = 62.0, ironMg = 0.1, potassiumMg = 88.0, sodiumMg = 20.0,
                vitaminB2Mg = 0.09, vitaminB12Mcg = 0.18
            ),
            source = INDB_2024,
            confidence = DataConfidence.ESTIMATED,
            recipeNotes = "Coffee decoction with boiled milk and ~1.5 tsp sugar.",
            recipeNotesHindi = "कॉफ़ी डिकॉक्शन, उबले दूध और ~1.5 चम्मच चीनी सहित।"
        ),
        FoodItem(
            id = "bev_sweet_lassi",
            name = "Sweet Lassi (Punjabi style)",
            hindiName = "मीठी लस्सी",
            searchAliases = listOf("lassi", "sweet lassi", "punjabi lassi"),
            category = FoodCategory.BEVERAGES,
            foodState = FoodState.PREPARED,
            defaultServingLabel = "1 glass (250ml)",
            defaultServingHindi = "1 गिलास लस्सी (250 मिली)",
            servingGrams = 260.0,
            cupGrams = 250.0,
            mlDensity = 1.04,
            nutrientsPer100g = NutrientProfile(
                calories = 84.0, proteinG = 2.4, carbsG = 11.8, fatG = 3.0, fiberG = 0.0, sugarG = 10.6,
                calciumMg = 102.0, ironMg = 0.1, potassiumMg = 118.0, sodiumMg = 32.0,
                vitaminAMcg = 24.0, vitaminB2Mg = 0.12, vitaminB12Mcg = 0.28
            ),
            source = INDB_2024,
            confidence = DataConfidence.ESTIMATED,
            recipeNotes = "Churned curd with water and ~2 tbsp sugar per 250ml glass.",
            recipeNotesHindi = "दही, पानी और ~2 बड़े चम्मच चीनी से तैयार लस्सी।"
        ),
        FoodItem(
            id = "bev_coconut_water",
            name = "Tender Coconut Water",
            hindiName = "नारियल पानी",
            searchAliases = listOf("nariyal pani", "coconut water", "daab"),
            category = FoodCategory.BEVERAGES,
            foodState = FoodState.RAW,
            defaultServingLabel = "1 coconut (240ml)",
            defaultServingHindi = "1 नारियल पानी (240 मिली)",
            servingGrams = 240.0,
            cupGrams = 240.0,
            mlDensity = 1.0,
            nutrientsPer100g = NutrientProfile(
                calories = 19.0, proteinG = 0.7, carbsG = 3.7, fatG = 0.2, fiberG = 1.1, sugarG = 2.6,
                calciumMg = 24.0, ironMg = 0.3, potassiumMg = 250.0, sodiumMg = 105.0,
                vitaminCMg = 2.4
            ),
            source = IFCT_2017,
            confidence = DataConfidence.VERIFIED
        ),
        FoodItem(
            id = "bev_sugarcane_juice",
            name = "Fresh Sugarcane Juice",
            hindiName = "गन्ने का रस",
            searchAliases = listOf("ganne ka ras", "ganna", "sugarcane juice"),
            category = FoodCategory.BEVERAGES,
            foodState = FoodState.RAW,
            defaultServingLabel = "1 glass (250ml)",
            defaultServingHindi = "1 गिलास गन्ने का रस (250 मिली)",
            servingGrams = 260.0,
            cupGrams = 250.0,
            mlDensity = 1.04,
            nutrientsPer100g = NutrientProfile(
                calories = 58.0, proteinG = 0.2, carbsG = 14.2, fatG = 0.0, fiberG = 0.0, sugarG = 13.8,
                calciumMg = 12.0, ironMg = 0.5, potassiumMg = 45.0, sodiumMg = 2.0
            ),
            source = IFCT_2017,
            confidence = DataConfidence.ESTIMATED
        )
    )
}
