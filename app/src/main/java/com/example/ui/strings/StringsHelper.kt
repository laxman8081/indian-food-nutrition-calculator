package com.example.ui.strings

import com.example.data.model.AppLanguage

object S {
    fun appTitle(l: AppLanguage) = if (l == AppLanguage.HINDI) "भारत का पोषण कैलकुलेटर" else "Indian Food Nutrition"
    fun appSubtitle(l: AppLanguage) = if (l == AppLanguage.HINDI) "IFCT 2017 और INDB आधारित पोषण डेटाबेस" else "IFCT 2017 & INDB Nutrition Calculator"

    fun navDashboard(l: AppLanguage) = if (l == AppLanguage.HINDI) "डैशबोर्ड" else "Dashboard"
    fun navCalculator(l: AppLanguage) = if (l == AppLanguage.HINDI) "कैलकुलेटर" else "Calculator"
    fun navScanner(l: AppLanguage) = if (l == AppLanguage.HINDI) "फ़ोटो स्कैन" else "Photo Scan"
    fun navReports(l: AppLanguage) = if (l == AppLanguage.HINDI) "रिपोर्ट व स्रोत" else "Reports & Info"

    fun searchHint(l: AppLanguage) = if (l == AppLanguage.HINDI) "भोजन खोजें (जैसे रोटी, केला, पनीर, dal)..." else "Search food (e.g. Roti, केला, Dal, Paneer)..."
    fun allCategories(l: AppLanguage) = if (l == AppLanguage.HINDI) "सभी" else "All"
    fun addCustomFood(l: AppLanguage) = if (l == AppLanguage.HINDI) "नया खाद्य जोड़ें" else "Add Food"
    fun addToMeal(l: AppLanguage) = if (l == AppLanguage.HINDI) "भोजन में जोड़ें" else "Add to Meal"

    fun calories(l: AppLanguage) = if (l == AppLanguage.HINDI) "कैलोरी" else "Calories"
    fun protein(l: AppLanguage) = if (l == AppLanguage.HINDI) "प्रोटीन" else "Protein"
    fun carbs(l: AppLanguage) = if (l == AppLanguage.HINDI) "कार्बोहाइड्रेट" else "Carbs"
    fun fat(l: AppLanguage) = if (l == AppLanguage.HINDI) "कुल वसा (Fat)" else "Total Fat"
    fun fiber(l: AppLanguage) = if (l == AppLanguage.HINDI) "फाइबर" else "Dietary Fibre"
    fun sugar(l: AppLanguage) = if (l == AppLanguage.HINDI) "शुगर" else "Sugar"

    fun minerals(l: AppLanguage) = if (l == AppLanguage.HINDI) "खनिज (Minerals)" else "Minerals"
    fun vitamins(l: AppLanguage) = if (l == AppLanguage.HINDI) "विटामिन (Vitamins)" else "Vitamins"
    fun calcium(l: AppLanguage) = if (l == AppLanguage.HINDI) "कैल्शियम" else "Calcium"
    fun iron(l: AppLanguage) = if (l == AppLanguage.HINDI) "आयरन (लौह)" else "Iron"
    fun potassium(l: AppLanguage) = if (l == AppLanguage.HINDI) "पोटैशियम" else "Potassium"
    fun sodium(l: AppLanguage) = if (l == AppLanguage.HINDI) "सोडियम" else "Sodium"

    fun per100g(l: AppLanguage) = if (l == AppLanguage.HINDI) "प्रति 100 ग्राम" else "Per 100g"
    fun forSelectedQty(l: AppLanguage) = if (l == AppLanguage.HINDI) "चयनित मात्रा के लिए" else "For Selected Quantity"
    fun quantity(l: AppLanguage) = if (l == AppLanguage.HINDI) "मात्रा" else "Quantity"
    fun unit(l: AppLanguage) = if (l == AppLanguage.HINDI) "इकाई" else "Unit"
    fun mealSlot(l: AppLanguage) = if (l == AppLanguage.HINDI) "भोजन का समय" else "Meal Slot"
    fun sourceLabel(l: AppLanguage) = if (l == AppLanguage.HINDI) "स्रोत" else "Source"
    fun recipeNotes(l: AppLanguage) = if (l == AppLanguage.HINDI) "रेसिपी / तैयारी विवरण" else "Preparation & Recipe Notes"

    fun todaySummary(l: AppLanguage) = if (l == AppLanguage.HINDI) "आज का पोषण सारांश" else "Today's Nutrition Summary"
    fun dailyReport(l: AppLanguage) = if (l == AppLanguage.HINDI) "दैनिक रिपोर्ट" else "Daily Report"
    fun weeklyReport(l: AppLanguage) = if (l == AppLanguage.HINDI) "साप्ताहिक रिपोर्ट" else "Weekly Report"
    fun mealHistory(l: AppLanguage) = if (l == AppLanguage.HINDI) "भोजन इतिहास" else "Meal History"
    fun noMealsYet(l: AppLanguage) = if (l == AppLanguage.HINDI) "इस दिन अभी कोई भोजन दर्ज नहीं है। कैलकुलेटर या फ़ोटो स्कैन से भोजन जोड़ें।" else "No meals logged for this day yet. Add foods from Calculator or Photo Scan."

    fun disclaimerTitle(l: AppLanguage) = if (l == AppLanguage.HINDI) "पोषण और सटीकता सूचना" else "Nutrition & Accuracy Disclaimer"
    fun disclaimerBody(l: AppLanguage) = if (l == AppLanguage.HINDI) {
        "पोषण मान मुख्य रूप से IFCT 2017 (ICMR-NIN) और भारतीय पोषक तत्व डेटाबैंक (INDB) पर आधारित हैं। पके हुए व्यंजनों के मान तेल, घी, पानी और घरेलू रेसिपी के अनुसार बदल सकते हैं। जहाँ विश्वसनीय डेटा उपलब्ध नहीं है वहाँ 'डेटा उपलब्ध नहीं' दिखाया जाता है। यह ऐप चिकित्सीय सलाह का विकल्प नहीं है।"
    } else {
        "Nutrient values prioritize Indian Food Composition Tables (IFCT 2017, ICMR-NIN) and the Indian Nutrient Databank (INDB). Cooked & prepared dish values depend on recipe oil, ghee, water absorption, and serving size. Missing micronutrients are marked 'Data unavailable' and never invented. Informational use only; not medical advice."
    }
}
