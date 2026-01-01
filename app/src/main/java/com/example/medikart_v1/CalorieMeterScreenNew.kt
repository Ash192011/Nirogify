package com.example.medikart_v1

import android.net.Uri
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.PickVisualMediaRequest
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.Button
import androidx.compose.material3.Divider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage

@Composable
fun CalorieMeterScreenNew(onBack: () -> Unit) {

    val context = LocalContext.current

    var selectedImageUri by remember { mutableStateOf<Uri?>(null) }
    var aiResponse by remember { mutableStateOf("") }
    var loading by remember { mutableStateOf(false) }

    val singlePhotoPickerLauncher = rememberLauncherForActivityResult(
        ActivityResultContracts.PickVisualMedia()
    ) { uri ->
        selectedImageUri = uri
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFBFE3B4))
            .padding(8.dp),
        verticalArrangement = Arrangement.Top,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        // --- Top Row ---
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            IconButton(onClick = onBack) {
                Icon(Icons.Filled.ArrowBack, contentDescription = "Back")
            }

            Text("Calorie Meter", fontSize = 22.sp, fontWeight = FontWeight.Bold)
        }
        Divider(thickness = 2.dp, color = Color.Black)

        LazyColumn(
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            item {
                // --- Image Preview ---
                AsyncImage(
                    model = selectedImageUri,
                    contentDescription = null,
                    modifier = Modifier.size(350.dp),
                    contentScale = ContentScale.Crop
                )
            }
            item {
                // --- Photo Picker Button ---
                IconButton(
                    onClick = {
                        singlePhotoPickerLauncher.launch(
                            PickVisualMediaRequest(ActivityResultContracts.PickVisualMedia.ImageOnly)
                        )
                    }
                ) {
                    Icon(
                        painter = painterResource(id = R.drawable.take_pic),
                        contentDescription = "take pic",
                        modifier = Modifier.size(90.dp)
                    )
                }
            }
            item {
                // ⭐ NEW PART BELOW — CALL GEMINI
                if (selectedImageUri != null) {
                    Button(
                        onClick = {
                            loading = true
                            aiResponse = "Processing image..."

                            val bitmap = uriToBitmap(context, selectedImageUri!!)
                            val base64 = bitmapToBase64(bitmap)

                            GeminiApi.analyzeImage(
                                apiKey = "AIzaSyBJyKUVqg4u6qpdCxGxpwLjXL7tASG7GQw",
                                prompt = "You are a helpful nutrition assistant. You make important keywords like titles and nutrient names **bold** using double asterisks. Your goal is to increase transparency between the customer and the product and to make the user aware of all potential harms in that food item. Please provide me with all the nutritional value, calories and ingredients this product contains in brief also tell me how it's prepared in factories. Sum all of it in points, and subtopics, which are easy to read in a quick go. Don't make it too messy. Begin with the specific problem areas with the product and benefit(if any) and short suggestion on the basis of health point of view, and then give details in proper points",
                                base64Image = base64
                            ) { response ->
                                aiResponse = response
                                loading = false
                            }
                        }
                    ) {
                        Text(if (loading) "Analyzing..." else "Analyze Image")
                    }
                }
            }
            item {
                Spacer(modifier = Modifier.height(20.dp))
                // --- AI Response or Loading ---
                if (loading) {
                    LoadingAnimation(
                        modifier = Modifier
                            .padding(top = 20.dp)
                            .size(100.dp),
                        circleSize = 16.dp,
                        circleColor = Color(0xFF013220)
                    )

                    Text(
                        "Analyzing image...",
                        fontSize = 18.sp,
                        fontWeight = FontWeight.Medium,
                        modifier = Modifier.padding(8.dp)
                    )

                } else if (aiResponse.isNotEmpty()) {

                    Text(
                        text = aiResponse,
                        modifier = Modifier.padding(16.dp),
                        fontSize = 20.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color.Black
                    )
                }
            }
        }

    }
}