package com.example.ui.screens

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
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import com.example.data.model.AppLanguage
import com.example.data.model.DailyGoals
import com.example.data.model.DailyTotals
import com.example.ui.strings.S
import kotlin.math.roundToInt

@Composable
fun ReportsAndInfoScreen(
    language: AppLanguage,
    goals: DailyGoals,
    weeklyTotals: List<DailyTotals>,
    onUpdateGoals: (calories: Double, proteinG: Double, carbsG: Double, fatG: Double, fiberG: Double) -> Unit
) {
    val isHindi = language == AppLanguage.HINDI
    val activeDays = weeklyTotals.filter { it.calories > 0.0 }
    val avgCalories = if (activeDays.isNotEmpty()) activeDays.map { it.calories }.average() else 0.0
    val avgProtein = if (activeDays.isNotEmpty()) activeDays.map { it.proteinG }.average() else 0.0
    val avgCarbs = if (activeDays.isNotEmpty()) activeDays.map { it.carbsG }.average() else 0.0
    val avgFat = if (activeDays.isNotEmpty()) activeDays.map { it.fatG }.average() else 0.0
    val avgFiber = if (activeDays.isNotEmpty()) activeDays.map { it.fiberG }.average() else 0.0

    var calInput by remember(goals) { mutableStateOf(goals.caloriesTarget.roundToInt().toString()) }
    var proInput by remember(goals) { mutableStateOf(goals.proteinTargetG.roundToInt().toString()) }
    var carbInput by remember(goals) { mutableStateOf(goals.carbsTargetG.roundToInt().toString()) }
    var fatInput by remember(goals) { mutableStateOf(goals.fatTargetG.roundToInt().toString()) }
    var fiberInput by remember(goals) { mutableStateOf(goals.fiberTargetG.roundToInt().toString()) }

    Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.TopCenter) {
        LazyColumn(
            modifier = Modifier
                .widthIn(max = 820.dp)
                .fillMaxSize(),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            // 7-day report summary
            item {
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(22.dp),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                    elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
                ) {
                    Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                        Text(
                            text = if (isHindi) "7-दिन की साप्ताहिक पोषण रिपोर्ट" else "7-Day Weekly Nutrition Report",
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold
                        )
                        Text(
                            text = if (isHindi) "सक्रिय दिन: ${activeDays.size} / 7" else "Active logged days: ${activeDays.size} / 7",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                        HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant)
                        ReportStatRow(
                            label = if (isHindi) "औसत दैनिक कैलोरी" else "Average Daily Calories",
                            value = "${avgCalories.roundToInt()} kcal"
                        )
                        ReportStatRow(
                            label = if (isHindi) "औसत प्रोटीन" else "Average Protein",
                            value = "${String.format("%.1f", avgProtein)} g"
                        )
                        ReportStatRow(
                            label = if (isHindi) "औसत कार्बोहाइड्रेट" else "Average Carbohydrates",
                            value = "${String.format("%.1f", avgCarbs)} g"
                        )
                        ReportStatRow(
                            label = if (isHindi) "औसत वसा" else "Average Total Fat",
                            value = "${String.format("%.1f", avgFat)} g"
                        )
                        ReportStatRow(
                            label = if (isHindi) "औसत फाइबर" else "Average Dietary Fibre",
                            value = "${String.format("%.1f", avgFiber)} g"
                        )
                        HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant)
                        weeklyTotals.reversed().forEach { day ->
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween
                            ) {
                                Text(day.dateKey, style = MaterialTheme.typography.bodySmall)
                                Text(
                                    text = "${day.calories.roundToInt()} kcal • ${day.mealCount} ${if (isHindi) "आइटम" else "items"}",
                                    style = MaterialTheme.typography.bodySmall,
                                    fontWeight = FontWeight.SemiBold,
                                    color = if (day.calories > 0) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }
                        }
                    }
                }
            }

            // Daily Targets Customizer
            item {
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(22.dp),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
                ) {
                    Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                        Text(
                            text = if (isHindi) "दैनिक पोषण लक्ष्य" else "Daily Nutrition Targets",
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold
                        )
                        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            OutlinedTextField(
                                value = calInput,
                                onValueChange = { calInput = it },
                                label = { Text("Calories (kcal)") },
                                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                                singleLine = true,
                                modifier = Modifier.weight(1f)
                            )
                            OutlinedTextField(
                                value = proInput,
                                onValueChange = { proInput = it },
                                label = { Text("Protein (g)") },
                                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                                singleLine = true,
                                modifier = Modifier.weight(1f)
                            )
                        }
                        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            OutlinedTextField(
                                value = carbInput,
                                onValueChange = { carbInput = it },
                                label = { Text("Carbs (g)") },
                                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                                singleLine = true,
                                modifier = Modifier.weight(1f)
                            )
                            OutlinedTextField(
                                value = fatInput,
                                onValueChange = { fatInput = it },
                                label = { Text("Fat (g)") },
                                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                                singleLine = true,
                                modifier = Modifier.weight(1f)
                            )
                            OutlinedTextField(
                                value = fiberInput,
                                onValueChange = { fiberInput = it },
                                label = { Text("Fibre (g)") },
                                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                                singleLine = true,
                                modifier = Modifier.weight(1f)
                            )
                        }
                        Button(
                            onClick = {
                                onUpdateGoals(
                                    calInput.toDoubleOrNull() ?: 2000.0,
                                    proInput.toDoubleOrNull() ?: 60.0,
                                    carbInput.toDoubleOrNull() ?: 260.0,
                                    fatInput.toDoubleOrNull() ?: 65.0,
                                    fiberInput.toDoubleOrNull() ?: 30.0
                                )
                            },
                            modifier = Modifier.fillMaxWidth(),
                            shape = RoundedCornerShape(14.dp)
                        ) {
                            Text(if (isHindi) "लक्ष्य सहेजें" else "Save Daily Goals", fontWeight = FontWeight.Bold)
                        }
                    }
                }
            }

            // Accuracy & Sources Card
            item {
                Surface(
                    shape = RoundedCornerShape(20.dp),
                    color = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.45f),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                        Text(
                            text = if (isHindi) "डेटा स्रोत और सटीकता नीति" else "Data Sources & Accuracy Policy",
                            style = MaterialTheme.typography.titleSmall,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.onPrimaryContainer
                        )
                        Text(
                            text = if (isHindi) {
                                "• मुख्य स्रोत: IFCT 2017 (ICMR–राष्ट्रीय पोषण संस्थान) और भारतीय पोषक तत्व डेटाबैंक (INDB)।\n• कच्चा बनाम पका भोजन: चावल, दाल और सब्ज़ियों के लिए कच्चे और पके मान अलग-अलग दर्ज हैं क्योंकि पकने पर पानी और तेल/घी का अनुपात बदलता है।\n• अनुपलब्ध डेटा: किसी विटामिन या खनिज का अनुमान नहीं लगाया जाता; डेटा न होने पर 'डेटा उपलब्ध नहीं' दिखता है।"
                            } else {
                                "• Primary Sources: Indian Food Composition Tables (IFCT 2017, ICMR-NIN) & Indian Nutrient Databank (INDB).\n• Raw vs Cooked: Raw ingredients and cooked/prepared dishes are tracked separately to reflect water absorption, oil, and ghee.\n• Zero Fabrication: Missing vitamins or minerals are never invented and always display 'Data unavailable'."
                            },
                            style = MaterialTheme.typography.bodySmall
                        )
                        Spacer(Modifier.height(4.dp))
                        Text(
                            text = S.disclaimerBody(language),
                            style = MaterialTheme.typography.labelSmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun ReportStatRow(label: String, value: String) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Text(text = label, style = MaterialTheme.typography.bodyMedium)
        Text(
            text = value,
            style = MaterialTheme.typography.bodyMedium,
            fontWeight = FontWeight.Bold,
            color = MaterialTheme.colorScheme.primary
        )
    }
}
