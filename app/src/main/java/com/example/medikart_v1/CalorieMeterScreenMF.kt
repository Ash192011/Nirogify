package com.example.medikart_v1

import android.net.Uri
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.PickVisualMediaRequest
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.AnnotatedString
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage

// ── Design tokens ─────────────────────────────────────────────────
private val CMGreenPrimary = Color(0xFF2E7D32)
private val CMGreenDark    = Color(0xFF1B5E20)
private val CMGreenLight   = Color(0xFF43A047)
private val CMAccentLime   = Color(0xFFAED581)
private val CMPageBg       = Brush.verticalGradient(listOf(Color(0xFFF1F8E9), Color(0xFFDCEDC8)))
private val CMHeaderGrad   = Brush.verticalGradient(listOf(Color(0xFF1B5E20), Color(0xFF2E7D32)))
private val CMButtonGrad   = Brush.verticalGradient(listOf(Color(0xFF43A047), Color(0xFF1B5E20)))

private const val GEMINI_API_KEY = "AIzaSyDAZ8ovWe2DPW9lkcd9eeruq0WnK1E4fc8"

@Composable
fun CalorieMeterScreen(onBack: () -> Unit) {  // DeepSeekClient removed

    // ── State: Text method ────────────────────────────────────────
    var foodItem      by remember { mutableStateOf("") }
    var calorieResult by remember { mutableStateOf("") }
    var isLoadingText by remember { mutableStateOf(false) }

    // ── State: Image method ───────────────────────────────────────
    val context = LocalContext.current
    var selectedImageUri by remember { mutableStateOf<Uri?>(null) }
    var aiResponse       by remember { mutableStateOf("") }
    var isLoadingImage   by remember { mutableStateOf(false) }

    val singlePhotoPickerLauncher = rememberLauncherForActivityResult(
        ActivityResultContracts.PickVisualMedia()
    ) { uri -> selectedImageUri = uri }

    // ── UI ────────────────────────────────────────────────────────
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(CMPageBg)
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState()),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {

            // ── Header ────────────────────────────────────────────
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(CMHeaderGrad)
                    .padding(top = 36.dp, bottom = 20.dp, start = 8.dp, end = 22.dp)
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Box(
                        modifier = Modifier
                            .size(44.dp)
                            .clip(CircleShape)
                            .background(Color.White.copy(alpha = 0.2f)),
                        contentAlignment = Alignment.Center
                    ) {
                        IconButton(onClick = onBack) {
                            Icon(
                                Icons.AutoMirrored.Filled.ArrowBack,
                                contentDescription = "Back",
                                tint = Color.White,
                                modifier = Modifier.size(22.dp)
                            )
                        }
                    }
                    Spacer(modifier = Modifier.width(12.dp))
                    Column {
                        Text(
                            text = "Calorie Meter",
                            fontSize = 26.sp,
                            fontWeight = FontWeight.Bold,
                            color = Color.White
                        )
                        Text(
                            text = "Know what's in your food",
                            fontSize = 13.sp,
                            color = CMAccentLime,
                            fontWeight = FontWeight.Normal
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(24.dp))

            // ══════════════════════════════════════════════════════
            // METHOD 1 — Type the product name  (now Gemini text)
            // ══════════════════════════════════════════════════════
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp)
                    .shadow(
                        elevation = 6.dp,
                        shape = RoundedCornerShape(20.dp),
                        ambientColor = CMGreenPrimary.copy(alpha = 0.15f),
                        spotColor = CMGreenPrimary.copy(alpha = 0.15f)
                    )
                    .clip(RoundedCornerShape(20.dp))
                    .background(Color.White)
                    .padding(20.dp)
            ) {
                Column {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Box(
                            modifier = Modifier
                                .size(32.dp)
                                .clip(CircleShape)
                                .background(
                                    Brush.verticalGradient(listOf(CMGreenLight, CMGreenDark))
                                ),
                            contentAlignment = Alignment.Center
                        ) {
                            Text("1", color = Color.White, fontWeight = FontWeight.Bold, fontSize = 14.sp)
                        }
                        Spacer(modifier = Modifier.width(10.dp))
                        Column {
                            Text(
                                text = "Type Product Name",
                                fontSize = 16.sp,
                                fontWeight = FontWeight.Bold,
                                color = CMGreenDark
                            )
                            Text(
                                text = "Enter the name of any food or product",
                                fontSize = 12.sp,
                                color = CMGreenPrimary.copy(alpha = 0.6f)
                            )
                        }
                    }

                    Spacer(modifier = Modifier.height(14.dp))

                    OutlinedTextField(
                        value = foodItem,
                        onValueChange = { foodItem = it },
                        label = { Text("e.g. Maggi, Oreo, Coca Cola") },
                        singleLine = true,
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(14.dp),
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedBorderColor = CMGreenLight,
                            unfocusedBorderColor = CMGreenPrimary.copy(alpha = 0.4f),
                            focusedLabelColor = CMGreenLight,
                            unfocusedLabelColor = CMGreenPrimary.copy(alpha = 0.6f),
                            cursorColor = CMGreenLight
                        )
                    )

                    Spacer(modifier = Modifier.height(14.dp))

                    // Gradient analyse button — Gemini text
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(52.dp)
                            .shadow(
                                elevation = 6.dp,
                                shape = RoundedCornerShape(14.dp),
                                ambientColor = CMGreenDark.copy(alpha = 0.3f),
                                spotColor = CMGreenDark.copy(alpha = 0.3f)
                            )
                            .clip(RoundedCornerShape(14.dp))
                            .background(
                                if (!isLoadingText) CMButtonGrad
                                else Brush.verticalGradient(listOf(Color(0xFF9E9E9E), Color(0xFF757575)))
                            ),
                        contentAlignment = Alignment.Center
                    ) {
                        Button(
                            onClick = {
                                val food = foodItem.trim()
                                if (food.isBlank() || isLoadingText) return@Button
                                calorieResult = ""
                                isLoadingText = true
                                // ── Same GeminiApi, text-only (no base64Image) ──
                                GeminiApi.analyzeText(
                                    apiKey = GEMINI_API_KEY,
                                    prompt = "Please provide me with all the nutritional value, calories and ingredients this product contains in brief also tell me how it's prepared in factories: $food . Sum all of it in points, and subtopics, which are easy to read in a quick go. Don't make it too messy. Begin with the specific problem areas with the product and benefit(if any) and short suggestion on the basis of health point of view, and then give details in proper points"
                                ) { response ->
                                    calorieResult = response
                                    isLoadingText = false
                                }
                            },
                            enabled = !isLoadingText,
                            modifier = Modifier.fillMaxSize(),
                            colors = ButtonDefaults.buttonColors(
                                containerColor = Color.Transparent,
                                disabledContainerColor = Color.Transparent
                            ),
                            elevation = null
                        ) {
                            Text(
                                text = if (isLoadingText) "Analysing..." else "ANALYSE  →",
                                fontSize = 16.sp,
                                fontWeight = FontWeight.Bold,
                                color = Color.White
                            )
                        }
                    }
                }
            }

            // ── Text result ───────────────────────────────────────
            if (isLoadingText || calorieResult.isNotBlank()) {
                Spacer(modifier = Modifier.height(16.dp))
                ResultCard(
                    isLoading = isLoadingText,
                    result = calorieResult,
                    label = "✦  Nutritional Analysis"
                )
            }

            Spacer(modifier = Modifier.height(20.dp))

            // ── OR divider ────────────────────────────────────────
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Box(modifier = Modifier.weight(1f).height(1.dp).background(CMGreenPrimary.copy(alpha = 0.25f)))
                Text(
                    text = "  OR  ",
                    fontSize = 13.sp,
                    fontWeight = FontWeight.Bold,
                    color = CMGreenPrimary.copy(alpha = 0.5f)
                )
                Box(modifier = Modifier.weight(1f).height(1.dp).background(CMGreenPrimary.copy(alpha = 0.25f)))
            }

            Spacer(modifier = Modifier.height(20.dp))

            // ══════════════════════════════════════════════════════
            // METHOD 2 — Upload a product image  (Gemini vision)
            // ══════════════════════════════════════════════════════
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp)
                    .shadow(
                        elevation = 6.dp,
                        shape = RoundedCornerShape(20.dp),
                        ambientColor = CMGreenPrimary.copy(alpha = 0.15f),
                        spotColor = CMGreenPrimary.copy(alpha = 0.15f)
                    )
                    .clip(RoundedCornerShape(20.dp))
                    .background(Color.White)
                    .padding(20.dp)
            ) {
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Box(
                            modifier = Modifier
                                .size(32.dp)
                                .clip(CircleShape)
                                .background(
                                    Brush.verticalGradient(listOf(CMGreenLight, CMGreenDark))
                                ),
                            contentAlignment = Alignment.Center
                        ) {
                            Text("2", color = Color.White, fontWeight = FontWeight.Bold, fontSize = 14.sp)
                        }
                        Spacer(modifier = Modifier.width(10.dp))
                        Column {
                            Text(
                                text = "Scan Product Image",
                                fontSize = 16.sp,
                                fontWeight = FontWeight.Bold,
                                color = CMGreenDark
                            )
                            Text(
                                text = "Upload a photo of the product",
                                fontSize = 12.sp,
                                color = CMGreenPrimary.copy(alpha = 0.6f)
                            )
                        }
                    }

                    Spacer(modifier = Modifier.height(16.dp))

                    // Image preview box
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(200.dp)
                            .clip(RoundedCornerShape(14.dp))
                            .background(Color(0xFFF1F8E9))
                            .border(
                                width = 1.5.dp,
                                color = CMGreenPrimary.copy(alpha = 0.25f),
                                shape = RoundedCornerShape(14.dp)
                            ),
                        contentAlignment = Alignment.Center
                    ) {
                        if (selectedImageUri != null) {
                            AsyncImage(
                                model = selectedImageUri,
                                contentDescription = null,
                                modifier = Modifier
                                    .fillMaxSize()
                                    .clip(RoundedCornerShape(14.dp)),
                                contentScale = ContentScale.Crop
                            )
                        } else {
                            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                                Icon(
                                    painter = painterResource(id = R.drawable.take_pic),
                                    contentDescription = null,
                                    modifier = Modifier.size(60.dp),
                                    tint = CMGreenPrimary.copy(alpha = 0.4f)
                                )
                                Spacer(modifier = Modifier.height(8.dp))
                                Text(
                                    text = "No image selected",
                                    fontSize = 13.sp,
                                    color = CMGreenPrimary.copy(alpha = 0.5f)
                                )
                            }
                        }
                    }

                    Spacer(modifier = Modifier.height(14.dp))

                    // Choose photo button
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(52.dp)
                            .clip(RoundedCornerShape(14.dp))
                            .border(2.dp, CMGreenLight, RoundedCornerShape(14.dp))
                            .background(Color(0xFFF1F8E9)),
                        contentAlignment = Alignment.Center
                    ) {
                        Button(
                            onClick = {
                                singlePhotoPickerLauncher.launch(
                                    PickVisualMediaRequest(ActivityResultContracts.PickVisualMedia.ImageOnly)
                                )
                            },
                            modifier = Modifier.fillMaxSize(),
                            colors = ButtonDefaults.buttonColors(containerColor = Color.Transparent),
                            elevation = null
                        ) {
                            Text(
                                text = if (selectedImageUri != null) "Change Photo  ↑" else "Choose Photo  ↑",
                                fontSize = 15.sp,
                                fontWeight = FontWeight.SemiBold,
                                color = CMGreenDark
                            )
                        }
                    }

                    // Analyse image button — shown only after image picked
                    if (selectedImageUri != null) {
                        Spacer(modifier = Modifier.height(10.dp))
                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(52.dp)
                                .shadow(
                                    elevation = 6.dp,
                                    shape = RoundedCornerShape(14.dp),
                                    ambientColor = CMGreenDark.copy(alpha = 0.3f),
                                    spotColor = CMGreenDark.copy(alpha = 0.3f)
                                )
                                .clip(RoundedCornerShape(14.dp))
                                .background(
                                    if (!isLoadingImage) CMButtonGrad
                                    else Brush.verticalGradient(listOf(Color(0xFF9E9E9E), Color(0xFF757575)))
                                ),
                            contentAlignment = Alignment.Center
                        ) {
                            Button(
                                onClick = {
                                    isLoadingImage = true
                                    aiResponse = ""

                                    val bitmap = uriToBitmap(context, selectedImageUri!!)
                                    val base64 = bitmapToBase64(bitmap)

                                    // ── Same analyzeImage call, unchanged ──
                                    GeminiApi.analyzeImage(
                                        apiKey = GEMINI_API_KEY,
                                        prompt = "Please provide me with all the nutritional value, calories and ingredients this product contains in brief also tell me how it's prepared in factories. Sum all of it in points, and subtopics, which are easy to read in a quick go. Don't make it too messy. Begin with the specific problem areas with the product and benefit(if any) and short suggestion on the basis of health point of view, and then give details in proper points. The image for the food product has been attached",
                                        base64Image = base64
                                    ) { response ->
                                        aiResponse = response
                                        isLoadingImage = false
                                    }
                                },
                                enabled = !isLoadingImage,
                                modifier = Modifier.fillMaxSize(),
                                colors = ButtonDefaults.buttonColors(
                                    containerColor = Color.Transparent,
                                    disabledContainerColor = Color.Transparent
                                ),
                                elevation = null
                            ) {
                                Text(
                                    text = if (isLoadingImage) "Analysing..." else "ANALYSE IMAGE  →",
                                    fontSize = 16.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = Color.White
                                )
                            }
                        }
                    }
                }
            }

            // ── Image result ──────────────────────────────────────
            if (isLoadingImage || aiResponse.isNotBlank()) {
                Spacer(modifier = Modifier.height(16.dp))
                if (isLoadingImage) {
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 16.dp)
                            .shadow(4.dp, RoundedCornerShape(20.dp))
                            .clip(RoundedCornerShape(20.dp))
                            .background(Color.White)
                            .padding(40.dp),
                        contentAlignment = Alignment.Center
                    ) {
                        Column(horizontalAlignment = Alignment.CenterHorizontally) {
                            LoadingAnimation(
                                modifier = Modifier.size(80.dp),
                                circleSize = 16.dp,
                                circleColor = CMGreenLight
                            )
                            Spacer(modifier = Modifier.height(12.dp))
                            Text(
                                text = "Analyzing image...",
                                fontSize = 14.sp,
                                color = CMGreenPrimary.copy(alpha = 0.7f)
                            )
                        }
                    }
                } else if (aiResponse.isNotBlank()) {
                    ResultCard(isLoading = false, result = aiResponse, label = "✦  Image Analysis")
                }
            }

            Spacer(modifier = Modifier.height(32.dp))
        }
    }
}

// ── Shared result card ────────────────────────────────────────────
@Composable
private fun ResultCard(isLoading: Boolean, result: String, label: String) {
    if (isLoading) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp)
                .shadow(4.dp, RoundedCornerShape(20.dp))
                .clip(RoundedCornerShape(20.dp))
                .background(Color.White)
                .padding(40.dp),
            contentAlignment = Alignment.Center
        ) {
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                CircularProgressIndicator(color = Color(0xFF43A047))
                Spacer(modifier = Modifier.height(12.dp))
                Text(
                    text = "Fetching nutritional data...",
                    fontSize = 14.sp,
                    color = Color(0xFF2E7D32).copy(alpha = 0.7f)
                )
            }
        }
    } else if (result.isNotBlank()) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp)
                .shadow(4.dp, RoundedCornerShape(20.dp))
                .clip(RoundedCornerShape(20.dp))
                .background(Color.White)
                .padding(20.dp)
        ) {
            Column {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(10.dp))
                        .background(
                            Brush.horizontalGradient(listOf(Color(0xFF1B5E20), Color(0xFF43A047)))
                        )
                        .padding(horizontal = 16.dp, vertical = 10.dp)
                ) {
                    Text(label, fontSize = 15.sp, fontWeight = FontWeight.Bold, color = Color.White)
                }
                Spacer(modifier = Modifier.height(16.dp))
                Text(
                    text = parseBoldText(result),
                    modifier = Modifier.fillMaxWidth(),
                    fontSize = 24.sp,
                    color = Color.Black,
                    lineHeight = 22.sp
                )
            }
        }
    }
}

@Composable
fun parseBoldText(text: String): AnnotatedString {
    return buildAnnotatedString {
        val parts = text.split("**")
        parts.forEachIndexed { index, part ->
            if (index % 2 == 1) {
                withStyle(style = SpanStyle(fontWeight = FontWeight.Bold)) {
                    append(part)
                }
            } else {
                append(part)
            }
        }
    }
}