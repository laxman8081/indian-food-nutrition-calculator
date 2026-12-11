package com.example.ui.components

import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.BakeryDining
import androidx.compose.material.icons.rounded.Coffee
import androidx.compose.material.icons.rounded.Cookie
import androidx.compose.material.icons.rounded.Eco
import androidx.compose.material.icons.rounded.EggAlt
import androidx.compose.material.icons.rounded.Grain
import androidx.compose.material.icons.rounded.LocalDrink
import androidx.compose.material.icons.rounded.Restaurant
import androidx.compose.material.icons.rounded.Spa
import androidx.compose.material.icons.rounded.Star
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.PathEffect
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.example.data.model.AppLanguage
import com.example.data.model.DailyTotals
import com.example.data.model.FoodCategory
import com.example.ui.theme.MacroCarbsColor
import com.example.ui.theme.MacroFatColor
import com.example.ui.theme.MacroFiberColor
import com.example.ui.theme.MacroProteinColor
import com.example.ui.theme.MacroSugarColor
import kotlin.math.roundToInt

fun categoryIcon(category: FoodCategory): ImageVector = when (category) {
    FoodCategory.FRUITS -> Icons.Rounded.Eco
    FoodCategory.VEGETABLES -> Icons.Rounded.Spa
    FoodCategory.INDIAN_MEALS -> Icons.Rounded.Restaurant
    FoodCategory.DAIRY -> Icons.Rounded.LocalDrink
    FoodCategory.PULSES_GRAINS -> Icons.Rounded.Grain
    FoodCategory.NUTS_SEEDS -> Icons.Rounded.BakeryDining
    FoodCategory.NON_VEG -> Icons.Rounded.EggAlt
    FoodCategory.SNACKS_SWEETS -> Icons.Rounded.Cookie
    FoodCategory.BEVERAGES -> Icons.Rounded.Coffee
    FoodCategory.CUSTOM -> Icons.Rounded.Star
}

@Composable
fun CategoryIconBadge(
    category: FoodCategory,
    modifier: Modifier = Modifier,
    sizeDp: Int = 40
) {
    val tint = when (category) {
        FoodCategory.FRUITS -> Color(0xFF15803D)
        FoodCategory.VEGETABLES -> Color(0xFF047857)
        FoodCategory.INDIAN_MEALS -> Color(0xFFB45309)
        FoodCategory.DAIRY -> Color(0xFF0369A1)
        FoodCategory.PULSES_GRAINS -> Color(0xFF92400E)
        FoodCategory.NUTS_SEEDS -> Color(0xFF7C2D12)
        FoodCategory.NON_VEG -> Color(0xFFBE123C)
        FoodCategory.SNACKS_SWEETS -> Color(0xFFD97706)
        FoodCategory.BEVERAGES -> Color(0xFF0F766E)
        FoodCategory.CUSTOM -> MaterialTheme.colorScheme.primary
    }
    Box(
        modifier = modifier
            .size(sizeDp.dp)
            .clip(RoundedCornerShape(12.dp))
            .background(tint.copy(alpha = 0.12f)),
        contentAlignment = Alignment.Center
    ) {
        Icon(
            imageVector = categoryIcon(category),
            contentDescription = category.en,
            tint = tint,
            modifier = Modifier.size((sizeDp * 0.55f).dp)
        )
    }
}

@Composable
fun LanguageToggleChip(
    language: AppLanguage,
    onToggle: () -> Unit,
    modifier: Modifier = Modifier
) {
    val isHindi = language == AppLanguage.HINDI
    Surface(
        modifier = modifier
            .testTag("language_toggle_button")
            .clip(RoundedCornerShape(50))
            .clickable(onClick = onToggle),
        shape = RoundedCornerShape(50),
        color = MaterialTheme.colorScheme.primaryContainer,
        border = androidx.compose.foundation.BorderStroke(1.dp, MaterialTheme.colorScheme.primary.copy(alpha = 0.35f))
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 4.dp, vertical = 4.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier
                    .clip(RoundedCornerShape(50))
                    .background(if (!isHindi) MaterialTheme.colorScheme.primary else Color.Transparent)
                    .padding(horizontal = 10.dp, vertical = 4.dp)
            ) {
                Text(
                    text = "EN",
                    style = MaterialTheme.typography.labelMedium,
                    fontWeight = FontWeight.Bold,
                    color = if (!isHindi) MaterialTheme.colorScheme.onPrimary else MaterialTheme.colorScheme.onPrimaryContainer
                )
            }
            Box(
                modifier = Modifier
                    .clip(RoundedCornerShape(50))
                    .background(if (isHindi) MaterialTheme.colorScheme.primary else Color.Transparent)
                    .padding(horizontal = 10.dp, vertical = 4.dp)
            ) {
                Text(
                    text = "हिं",
                    style = MaterialTheme.typography.labelMedium,
                    fontWeight = FontWeight.Bold,
                    color = if (isHindi) MaterialTheme.colorScheme.onPrimary else MaterialTheme.colorScheme.onPrimaryContainer
                )
            }
        }
    }
}

@Composable
fun CalorieProgressRing(
    consumedKcal: Double,
    targetKcal: Double,
    language: AppLanguage,
    modifier: Modifier = Modifier
) {
    val progressTarget = if (targetKcal > 0) (consumedKcal / targetKcal).toFloat().coerceIn(0f, 1.25f) else 0f
    val animatedProgress by animateFloatAsState(
        targetValue = progressTarget.coerceIn(0f, 1f),
        animationSpec = tween(durationMillis = 600),
        label = "calorie_ring"
    )
    val trackColor = MaterialTheme.colorScheme.primaryContainer
    val activeColor = if (consumedKcal > targetKcal * 1.1) MacroSugarColor else MaterialTheme.colorScheme.primary

    Box(
        modifier = modifier
            .size(132.dp)
            .semantics {
                contentDescription = "Calories consumed ${consumedKcal.roundToInt()} of ${targetKcal.roundToInt()}"
            },
        contentAlignment = Alignment.Center
    ) {
        Canvas(modifier = Modifier.size(132.dp)) {
            val strokeWidth = 12.dp.toPx()
            val inset = strokeWidth / 2f
            val arcSize = Size(size.width - strokeWidth, size.height - strokeWidth)
            drawArc(
                color = trackColor,
                startAngle = -90f,
                sweepAngle = 360f,
                useCenter = false,
                topLeft = Offset(inset, inset),
                size = arcSize,
                style = Stroke(width = strokeWidth, cap = StrokeCap.Round)
            )
            drawArc(
                color = activeColor,
                startAngle = -90f,
                sweepAngle = 360f * animatedProgress,
                useCenter = false,
                topLeft = Offset(inset, inset),
                size = arcSize,
                style = Stroke(width = strokeWidth, cap = StrokeCap.Round)
            )
        }
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            Text(
                text = "${consumedKcal.roundToInt()}",
                style = MaterialTheme.typography.headlineMedium,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.onSurface
            )
            Text(
                text = if (language == AppLanguage.HINDI) "/ ${targetKcal.roundToInt()} कि.कैलोरी" else "/ ${targetKcal.roundToInt()} kcal",
                style = MaterialTheme.typography.labelSmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
    }
}

@Composable
fun MacroDistributionBar(
    proteinG: Double,
    carbsG: Double,
    fatG: Double,
    fiberG: Double,
    sugarG: Double,
    language: AppLanguage,
    modifier: Modifier = Modifier
) {
    val totalMacroG = (proteinG + carbsG + fatG).coerceAtLeast(0.01)
    val pRatio = (proteinG / totalMacroG).toFloat()
    val cRatio = (carbsG / totalMacroG).toFloat()
    val fRatio = (fatG / totalMacroG).toFloat()
    val hasData = (proteinG + carbsG + fatG) > 0.0
    val emptyTrack = MaterialTheme.colorScheme.surfaceVariant

    Column(modifier = modifier.fillMaxWidth()) {
        Canvas(
            modifier = Modifier
                .fillMaxWidth()
                .height(12.dp)
                .clip(RoundedCornerShape(6.dp))
        ) {
            if (!hasData) {
                drawRoundRect(
                    color = emptyTrack,
                    cornerRadius = CornerRadius(6.dp.toPx(), 6.dp.toPx())
                )
            } else {
                val pW = size.width * pRatio
                val cW = size.width * cRatio
                val fW = size.width - pW - cW
                drawRect(color = MacroProteinColor, topLeft = Offset.Zero, size = Size(pW, size.height))
                drawRect(color = MacroCarbsColor, topLeft = Offset(pW, 0f), size = Size(cW, size.height))
                drawRect(color = MacroFatColor, topLeft = Offset(pW + cW, 0f), size = Size(fW.coerceAtLeast(0f), size.height))
            }
        }
        Spacer(Modifier.height(10.dp))
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            MacroLegendPill(
                label = if (language == AppLanguage.HINDI) "प्रोटीन" else "Protein",
                value = "${String.format("%.1f", proteinG)}g",
                color = MacroProteinColor
            )
            MacroLegendPill(
                label = if (language == AppLanguage.HINDI) "कार्ब्स" else "Carbs",
                value = "${String.format("%.1f", carbsG)}g",
                color = MacroCarbsColor
            )
            MacroLegendPill(
                label = if (language == AppLanguage.HINDI) "वसा" else "Fat",
                value = "${String.format("%.1f", fatG)}g",
                color = MacroFatColor
            )
        }
        Spacer(Modifier.height(8.dp))
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            MacroLegendPill(
                label = if (language == AppLanguage.HINDI) "फाइबर" else "Fibre",
                value = "${String.format("%.1f", fiberG)}g",
                color = MacroFiberColor
            )
            MacroLegendPill(
                label = if (language == AppLanguage.HINDI) "शुगर" else "Sugar",
                value = "${String.format("%.1f", sugarG)}g",
                color = MacroSugarColor
            )
        }
    }
}

@Composable
private fun MacroLegendPill(label: String, value: String, color: Color) {
    Row(verticalAlignment = Alignment.CenterVertically) {
        Box(
            modifier = Modifier
                .size(10.dp)
                .clip(CircleShape)
                .background(color)
        )
        Spacer(Modifier.width(6.dp))
        Column {
            Text(
                text = label,
                style = MaterialTheme.typography.labelSmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
            Text(
                text = value,
                style = MaterialTheme.typography.labelLarge,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.onSurface
            )
        }
    }
}

@Composable
fun WeeklyCaloriesBarChart(
    weeklyTotals: List<DailyTotals>,
    targetKcal: Double,
    selectedDateKey: String,
    onSelectDate: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    val maxVal = maxOf(
        targetKcal * 1.15,
        weeklyTotals.maxOfOrNull { it.calories } ?: 2000.0,
        500.0
    )
    val primaryColor = MaterialTheme.colorScheme.primary
    val mutedColor = MaterialTheme.colorScheme.primaryContainer
    val targetLineColor = MaterialTheme.colorScheme.tertiary

    Column(modifier = modifier.fillMaxWidth()) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(148.dp)
                .padding(horizontal = 4.dp)
        ) {
            Canvas(modifier = Modifier.matchParentSize()) {
                val targetY = size.height * (1f - (targetKcal / maxVal).toFloat().coerceIn(0f, 1f))
                drawLine(
                    color = targetLineColor.copy(alpha = 0.7f),
                    start = Offset(0f, targetY),
                    end = Offset(size.width, targetY),
                    strokeWidth = 2.dp.toPx(),
                    pathEffect = PathEffect.dashPathEffect(floatArrayOf(10f, 8f))
                )
            }
            Row(
                modifier = Modifier.matchParentSize(),
                horizontalArrangement = Arrangement.SpaceEvenly,
                verticalAlignment = Alignment.Bottom
            ) {
                weeklyTotals.forEach { day ->
                    val ratio = (day.calories / maxVal).toFloat().coerceIn(0.03f, 1f)
                    val isSelected = day.dateKey == selectedDateKey
                    Column(
                        modifier = Modifier
                            .weight(1f)
                            .clip(RoundedCornerShape(8.dp))
                            .clickable { onSelectDate(day.dateKey) }
                            .padding(horizontal = 4.dp),
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.Bottom
                    ) {
                        if (day.calories > 0) {
                            Text(
                                text = "${day.calories.roundToInt()}",
                                style = MaterialTheme.typography.labelSmall,
                                color = if (isSelected) primaryColor else MaterialTheme.colorScheme.onSurfaceVariant,
                                fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Normal
                            )
                        }
                        Spacer(Modifier.height(4.dp))
                        Box(
                            modifier = Modifier
                                .fillMaxWidth(0.58f)
                                .height((104 * ratio).dp.coerceAtLeast(6.dp))
                                .clip(RoundedCornerShape(topStart = 6.dp, topEnd = 6.dp))
                                .background(
                                    when {
                                        day.calories <= 0.0 -> MaterialTheme.colorScheme.surfaceVariant
                                        isSelected -> primaryColor
                                        else -> mutedColor
                                    }
                                )
                                .then(
                                    if (isSelected) Modifier.border(
                                        1.5.dp,
                                        primaryColor,
                                        RoundedCornerShape(topStart = 6.dp, topEnd = 6.dp)
                                    ) else Modifier
                                )
                        )
                    }
                }
            }
        }
        Spacer(Modifier.height(6.dp))
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 4.dp),
            horizontalArrangement = Arrangement.SpaceEvenly
        ) {
            weeklyTotals.forEach { day ->
                val shortDay = day.dateKey.takeLast(5) // MM-DD
                val isSelected = day.dateKey == selectedDateKey
                Text(
                    text = shortDay,
                    style = MaterialTheme.typography.labelSmall,
                    color = if (isSelected) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.onSurfaceVariant,
                    fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Normal,
                    textAlign = TextAlign.Center,
                    modifier = Modifier.weight(1f)
                )
            }
        }
    }
}
