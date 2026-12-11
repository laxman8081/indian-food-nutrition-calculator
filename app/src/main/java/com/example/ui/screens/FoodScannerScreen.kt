package com.example.ui.screens

import android.Manifest
import android.content.Context
import android.content.pm.PackageManager
import android.graphics.Bitmap
import android.graphics.ImageDecoder
import android.net.Uri
import android.os.Build
import android.provider.MediaStore
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.PickVisualMediaRequest
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.Image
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
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.AddCircleOutline
import androidx.compose.material.icons.rounded.AutoAwesome
import androidx.compose.material.icons.rounded.CameraAlt
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.PhotoLibrary
import androidx.compose.material.icons.rounded.Refresh
import androidx.compose.material.icons.rounded.SwapHoriz
import androidx.compose.material.icons.rounded.WarningAmber
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.asImageBitmap
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.core.content.ContextCompat
import androidx.core.content.FileProvider
import com.example.R
import com.example.data.model.AppLanguage
import com.example.data.model.FoodItem
import com.example.data.model.MealType
import com.example.data.model.NutritionCalculator
import com.example.data.model.QuantityUnit
import com.example.data.repository.DetectedFoodCandidate
import com.example.ui.strings.S
import com.example.ui.viewmodel.VisionUiState
import java.io.File
import kotlin.math.roundToInt

@Composable
fun FoodScannerScreen(
    language: AppLanguage,
    allFoods: List<FoodItem>,
    visionState: VisionUiState,
    onAnalyzeBitmap: (Bitmap) -> Unit,
    onResetVision: () -> Unit,
    onConfirmAndLog: (FoodItem, Double, QuantityUnit, MealType) -> Unit
) {
    val context = LocalContext.current
    val isHindi = language == AppLanguage.HINDI
    var previewBitmap by remember { mutableStateOf<Bitmap?>(null) }
    var tempCameraUri by remember { mutableStateOf<Uri?>(null) }
    var permissionMessage by remember { mutableStateOf<String?>(null) }

    val photoPickerLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.PickVisualMedia()
    ) { uri ->
        if (uri != null) {
            permissionMessage = null
            val bmp = loadBitmapFromUri(context, uri)
            if (bmp != null) {
                previewBitmap = bmp
                onAnalyzeBitmap(bmp)
            }
        }
    }

    val takePictureLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.TakePicture()
    ) { success ->
        val uri = tempCameraUri
        if (success && uri != null) {
            val bmp = loadBitmapFromUri(context, uri)
            if (bmp != null) {
                previewBitmap = bmp
                onAnalyzeBitmap(bmp)
            }
        }
    }

    fun launchCamera() {
        val cacheDir = File(context.cacheDir, "food_photos").apply { mkdirs() }
        val photoFile = File(cacheDir, "capture_${System.currentTimeMillis()}.jpg")
        val uri = FileProvider.getUriForFile(
            context,
            "${context.packageName}.fileprovider",
            photoFile
        )
        tempCameraUri = uri
        takePictureLauncher.launch(uri)
    }

    val cameraPermissionLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.RequestPermission()
    ) { granted ->
        if (granted) {
            permissionMessage = null
            launchCamera()
        } else {
            permissionMessage = if (isHindi) {
                "कैमरा अनुमति अस्वीकृत हुई। आप नीचे से गैलरी फ़ोटो चुन सकते हैं।"
            } else {
                "Camera permission was denied. You can still upload a photo from your gallery."
            }
        }
    }

    Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.TopCenter) {
        LazyColumn(
            modifier = Modifier
                .widthIn(max = 820.dp)
                .fillMaxSize(),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            item {
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(22.dp),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                    elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
                ) {
                    Column(
                        modifier = Modifier.padding(16.dp),
                        verticalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(
                                imageVector = Icons.Rounded.AutoAwesome,
                                contentDescription = null,
                                tint = MaterialTheme.colorScheme.primary
                            )
                            Spacer(Modifier.width(8.dp))
                            Text(
                                text = if (isHindi) "भोजन फ़ोटो पहचान (AI सहायता)" else "Food Photo Recognition",
                                style = MaterialTheme.typography.titleMedium,
                                fontWeight = FontWeight.Bold
                            )
                        }

                        if (previewBitmap != null) {
                            Image(
                                bitmap = previewBitmap!!.asImageBitmap(),
                                contentDescription = "Selected food photo",
                                contentScale = ContentScale.Crop,
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(200.dp)
                                    .clip(RoundedCornerShape(16.dp))
                            )
                        } else {
                            Image(
                                painter = painterResource(id = R.drawable.img_food_scanner),
                                contentDescription = "Food Scanner Illustration",
                                contentScale = ContentScale.Crop,
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(175.dp)
                                    .clip(RoundedCornerShape(16.dp))
                            )
                        }

                        Surface(
                            shape = RoundedCornerShape(12.dp),
                            color = MaterialTheme.colorScheme.tertiaryContainer.copy(alpha = 0.55f),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Row(
                                modifier = Modifier.padding(10.dp),
                                verticalAlignment = Alignment.Top
                            ) {
                                Icon(
                                    imageVector = Icons.Rounded.WarningAmber,
                                    contentDescription = null,
                                    tint = MaterialTheme.colorScheme.tertiary,
                                    modifier = Modifier.size(18.dp)
                                )
                                Spacer(Modifier.width(8.dp))
                                Text(
                                    text = if (isHindi) {
                                        "केवल फ़ोटो से सटीक वजन या सटीक पोषण संभव नहीं है। AI संभावित भोजन सुझाता है—कृपया गणना से पहले भोजन और मात्रा की पुष्टि करें।"
                                    } else {
                                        "Exact weights or nutrients cannot be read from a photo alone. AI suggests possible foods—always confirm the food item and approximate portion before logging."
                                    },
                                    style = MaterialTheme.typography.bodySmall
                                )
                            }
                        }

                        if (permissionMessage != null) {
                            Text(
                                text = permissionMessage!!,
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.error
                            )
                        }

                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            Button(
                                onClick = {
                                    photoPickerLauncher.launch(
                                        PickVisualMediaRequest(ActivityResultContracts.PickVisualMedia.ImageOnly)
                                    )
                                },
                                modifier = Modifier
                                    .weight(1f)
                                    .height(48.dp)
                                    .testTag("pick_food_photo_button"),
                                shape = RoundedCornerShape(14.dp)
                            ) {
                                Icon(Icons.Rounded.PhotoLibrary, contentDescription = null, modifier = Modifier.size(18.dp))
                                Spacer(Modifier.width(6.dp))
                                Text(if (isHindi) "फ़ोटो चुनें" else "Pick Photo")
                            }
                            OutlinedButton(
                                onClick = {
                                    val granted = ContextCompat.checkSelfPermission(
                                        context,
                                        Manifest.permission.CAMERA
                                    ) == PackageManager.PERMISSION_GRANTED
                                    if (granted) {
                                        launchCamera()
                                    } else {
                                        cameraPermissionLauncher.launch(Manifest.permission.CAMERA)
                                    }
                                },
                                modifier = Modifier
                                    .weight(1f)
                                    .height(48.dp)
                                    .testTag("capture_food_photo_button"),
                                shape = RoundedCornerShape(14.dp)
                            ) {
                                Icon(Icons.Rounded.CameraAlt, contentDescription = null, modifier = Modifier.size(18.dp))
                                Spacer(Modifier.width(6.dp))
                                Text(if (isHindi) "कैमरा" else "Camera")
                            }
                        }
                    }
                }
            }

            when (visionState) {
                is VisionUiState.Idle -> Unit
                is VisionUiState.Loading -> {
                    item {
                        Card(
                            modifier = Modifier.fillMaxWidth(),
                            shape = RoundedCornerShape(20.dp),
                            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.45f))
                        ) {
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(20.dp),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.Center
                            ) {
                                CircularProgressIndicator(modifier = Modifier.size(24.dp), strokeWidth = 2.5.dp)
                                Spacer(Modifier.width(12.dp))
                                Text(
                                    text = if (isHindi) "भोजन की पहचान की जा रही है..." else "Identifying possible foods...",
                                    style = MaterialTheme.typography.titleSmall,
                                    fontWeight = FontWeight.SemiBold
                                )
                            }
                        }
                    }
                }
                is VisionUiState.Error -> {
                    item {
                        Surface(
                            color = MaterialTheme.colorScheme.errorContainer,
                            shape = RoundedCornerShape(16.dp),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Column(modifier = Modifier.padding(16.dp)) {
                                Text(
                                    text = visionState.message,
                                    style = MaterialTheme.typography.bodyMedium,
                                    color = MaterialTheme.colorScheme.error
                                )
                                Spacer(Modifier.height(8.dp))
                                TextButton(onClick = {
                                    previewBitmap?.let(onAnalyzeBitmap) ?: onResetVision()
                                }) {
                                    Icon(Icons.Rounded.Refresh, contentDescription = null, modifier = Modifier.size(16.dp))
                                    Spacer(Modifier.width(4.dp))
                                    Text(if (isHindi) "पुनः प्रयास करें" else "Retry")
                                }
                            }
                        }
                    }
                }
                is VisionUiState.Success -> {
                    val res = visionState.result
                    item {
                        Card(
                            modifier = Modifier.fillMaxWidth(),
                            shape = RoundedCornerShape(18.dp),
                            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.35f))
                        ) {
                            Column(modifier = Modifier.padding(14.dp)) {
                                Text(
                                    text = if (isHindi) "चरण 2: भोजन और मात्रा की पुष्टि करें" else "Step 2: Confirm Food & Serving Size",
                                    style = MaterialTheme.typography.titleSmall,
                                    fontWeight = FontWeight.Bold,
                                    color = MaterialTheme.colorScheme.primary
                                )
                                if (res.summary.isNotBlank()) {
                                    Spacer(Modifier.height(4.dp))
                                    Text(text = res.summary, style = MaterialTheme.typography.bodySmall)
                                }
                            }
                        }
                    }

                    if (res.candidates.isEmpty()) {
                        item {
                            Text(
                                text = if (isHindi) "फ़ोटो से कोई स्पष्ट भोजन पहचाना नहीं जा सका। कृपया कैलकुलेटर में खोजें।" else "No specific Indian food items detected clearly. Try another angle or search in Calculator.",
                                style = MaterialTheme.typography.bodyMedium,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    } else {
                        items(res.candidates) { candidate ->
                            DetectedFoodConfirmCard(
                                candidate = candidate,
                                allFoods = allFoods,
                                language = language,
                                onConfirmAndLog = onConfirmAndLog
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun DetectedFoodConfirmCard(
    candidate: DetectedFoodCandidate,
    allFoods: List<FoodItem>,
    language: AppLanguage,
    onConfirmAndLog: (FoodItem, Double, QuantityUnit, MealType) -> Unit
) {
    val isHindi = language == AppLanguage.HINDI
    var confirmedFood by remember(candidate) {
        mutableStateOf(candidate.matchedFood ?: allFoods.firstOrNull())
    }
    var qtyText by remember(candidate) {
        mutableStateOf(candidate.suggestedQuantity.toString().removeSuffix(".0"))
    }
    var unit by remember(candidate) { mutableStateOf(candidate.suggestedUnit) }
    var mealType by remember { mutableStateOf(MealType.LUNCH) }
    var showFoodPicker by remember { mutableStateOf(false) }
    var logged by remember { mutableStateOf(false) }

    val food = confirmedFood
    val qtyVal = qtyText.toDoubleOrNull()?.coerceAtLeast(0.0) ?: 0.0
    val calc = if (food != null && qtyVal > 0.0) {
        NutritionCalculator.calculate(food, qtyVal, unit)
    } else null

    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = if (isHindi) "संभावित पहचान: ${candidate.detectedHindiName}" else "Detected: ${candidate.detectedName}",
                        style = MaterialTheme.typography.labelMedium,
                        color = MaterialTheme.colorScheme.primary,
                        fontWeight = FontWeight.Bold
                    )
                    if (food != null) {
                        Text(
                            text = food.displayName(language),
                            style = MaterialTheme.typography.titleSmall,
                            fontWeight = FontWeight.Bold
                        )
                    }
                }
                TextButton(onClick = { showFoodPicker = true }) {
                    Icon(Icons.Rounded.SwapHoriz, contentDescription = null, modifier = Modifier.size(16.dp))
                    Spacer(Modifier.width(4.dp))
                    Text(if (isHindi) "बदलें" else "Change")
                }
            }

            if (candidate.visualNotes.isNotBlank()) {
                Text(
                    text = candidate.visualNotes,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                OutlinedTextField(
                    value = qtyText,
                    onValueChange = { if (it.isEmpty() || it.matches(Regex("^\\d*\\.?\\d{0,2}$"))) qtyText = it },
                    label = { Text(S.quantity(language)) },
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal),
                    singleLine = true,
                    modifier = Modifier.weight(1f)
                )
                if (calc != null) {
                    Surface(
                        shape = RoundedCornerShape(12.dp),
                        color = MaterialTheme.colorScheme.primaryContainer
                    ) {
                        Column(modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp)) {
                            Text(
                                text = "${calc.scaled.calories.roundToInt()} kcal",
                                style = MaterialTheme.typography.titleSmall,
                                fontWeight = FontWeight.Bold,
                                color = MaterialTheme.colorScheme.onPrimaryContainer
                            )
                            Text(
                                text = "≈ ${calc.gramsEquivalent.roundToInt()}g • P ${String.format("%.1f", calc.scaled.proteinG)}g",
                                style = MaterialTheme.typography.labelSmall,
                                color = MaterialTheme.colorScheme.onPrimaryContainer
                            )
                        }
                    }
                }
            }

            LazyRow(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                items(QuantityUnit.entries) { u ->
                    FilterChip(
                        selected = unit == u,
                        onClick = { unit = u },
                        label = { Text(u.shortLabel(language)) }
                    )
                }
            }

            LazyRow(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                items(MealType.entries) { m ->
                    FilterChip(
                        selected = mealType == m,
                        onClick = { mealType = m },
                        label = { Text(m.label(language)) }
                    )
                }
            }

            Button(
                onClick = {
                    if (food != null && qtyVal > 0.0) {
                        onConfirmAndLog(food, qtyVal, unit, mealType)
                        logged = true
                    }
                },
                enabled = food != null && qtyVal > 0.0 && !logged,
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(12.dp)
            ) {
                Icon(
                    imageVector = if (logged) Icons.Rounded.CheckCircle else Icons.Rounded.AddCircleOutline,
                    contentDescription = null,
                    modifier = Modifier.size(18.dp)
                )
                Spacer(Modifier.width(6.dp))
                Text(
                    text = if (logged) {
                        if (isHindi) "भोजन में जोड़ा गया" else "Confirmed & Added"
                    } else {
                        if (isHindi) "पुष्टि करें और जोड़ें" else "Confirm & Add to Meal"
                    },
                    fontWeight = FontWeight.Bold
                )
            }
        }
    }

    if (showFoodPicker) {
        var filter by remember { mutableStateOf("") }
        val filtered = remember(filter, allFoods) {
            val q = filter.trim().lowercase()
            if (q.isEmpty()) allFoods.take(30)
            else allFoods.filter {
                it.name.lowercase().contains(q) ||
                    it.hindiName.lowercase().contains(q) ||
                    it.searchAliases.any { a -> a.lowercase().contains(q) }
            }.take(30)
        }
        AlertDialog(
            onDismissRequest = { showFoodPicker = false },
            title = { Text(if (isHindi) "सत्यापित भोजन चुनें" else "Match Verified Food") },
            text = {
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    OutlinedTextField(
                        value = filter,
                        onValueChange = { filter = it },
                        placeholder = { Text(S.searchHint(language)) },
                        singleLine = true,
                        modifier = Modifier.fillMaxWidth()
                    )
                    LazyColumn(modifier = Modifier.height(260.dp)) {
                        items(filtered, key = { it.id }) { item ->
                            TextButton(
                                onClick = {
                                    confirmedFood = item
                                    logged = false
                                    showFoodPicker = false
                                },
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                Text(
                                    text = "${item.displayName(language)} (${item.nutrientsPer100g.calories.roundToInt()} kcal/100g)",
                                    modifier = Modifier.fillMaxWidth()
                                )
                            }
                        }
                    }
                }
            },
            confirmButton = {
                TextButton(onClick = { showFoodPicker = false }) {
                    Text(if (isHindi) "बंद करें" else "Close")
                }
            }
        )
    }
}

@Suppress("DEPRECATION")
private fun loadBitmapFromUri(context: Context, uri: Uri): Bitmap? {
    return try {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.P) {
            val src = ImageDecoder.createSource(context.contentResolver, uri)
            ImageDecoder.decodeBitmap(src) { decoder, _, _ ->
                decoder.allocator = ImageDecoder.ALLOCATOR_SOFTWARE
                decoder.isMutableRequired = false
            }
        } else {
            MediaStore.Images.Media.getBitmap(context.contentResolver, uri)
        }
    } catch (_: Exception) {
        null
    }
}
