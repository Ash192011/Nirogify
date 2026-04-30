////package com.example.medikart_v1
////
////import androidx.compose.foundation.layout.Box
////import androidx.compose.foundation.layout.Column
////import androidx.compose.foundation.layout.Spacer
////import androidx.compose.foundation.layout.fillMaxSize
////import androidx.compose.foundation.layout.fillMaxWidth
////import androidx.compose.foundation.layout.height
////import androidx.compose.foundation.layout.padding
////import androidx.compose.foundation.rememberScrollState
////import androidx.compose.foundation.verticalScroll
////import androidx.compose.material.icons.Icons
////import androidx.compose.material.icons.automirrored.filled.ArrowBack
////import androidx.compose.material3.Button
////import androidx.compose.material3.CircularProgressIndicator
////import androidx.compose.material3.ExperimentalMaterial3Api
////import androidx.compose.material3.Icon
////import androidx.compose.material3.IconButton
////import androidx.compose.material3.OutlinedTextField
////import androidx.compose.material3.Scaffold
////import androidx.compose.material3.Text
////import androidx.compose.material3.TopAppBar
////import androidx.compose.runtime.Composable
////import androidx.compose.runtime.getValue
////import androidx.compose.runtime.mutableStateOf
////import androidx.compose.runtime.remember
////import androidx.compose.runtime.rememberCoroutineScope
////import androidx.compose.runtime.setValue
////import androidx.compose.ui.Alignment
////import androidx.compose.ui.Modifier
////import androidx.compose.ui.graphics.Color
////import androidx.compose.ui.text.font.FontWeight
////import androidx.compose.ui.unit.dp
////import androidx.compose.ui.unit.sp
////import kotlinx.coroutines.launch
////import org.oremif.deepseek.api.chat
////import org.oremif.deepseek.client.DeepSeekClient
////import org.oremif.deepseek.models.chatCompletionParams
////
////@OptIn(ExperimentalMaterial3Api::class)
////@Composable
////fun CalorieMeterScreen(client: DeepSeekClient, onBack: () -> Unit) {
////    var foodItem by remember { mutableStateOf("") }
////    var calorieResult by remember { mutableStateOf("") }
////    var isLoading by remember { mutableStateOf(false) }
////    val coroutineScope = rememberCoroutineScope()
////
////    Scaffold(
////        topBar = {
////            TopAppBar(
////                title = { Text("Calorie Meter", fontWeight = FontWeight.Bold) },
////                navigationIcon = {
////                    IconButton(onClick = onBack) {
////                        Icon(Icons.AutoMirrored.Filled.ArrowBack, "Back")
////                    }
////                }
////            )
////        }
////    ) { paddingValues ->
////
////        Box() {  }
////
////        Column(
////            modifier = Modifier
////                .fillMaxSize()
////                .padding(paddingValues)
////                .padding(16.dp)
////                .verticalScroll(rememberScrollState()),
////            horizontalAlignment = Alignment.CenterHorizontally
////        ) {
////            Spacer(modifier = Modifier.height(16.dp))
////
////            OutlinedTextField(
////                value = foodItem,
////                onValueChange = { foodItem = it },
////                label = { Text("Write product name") },
////                singleLine = true,
////                modifier = Modifier.fillMaxWidth()
////            )
////
////            Spacer(modifier = Modifier.height(16.dp))
////
////            Button(
////                onClick = {
////                    val food = foodItem.trim()
////                    if (food.isBlank() || isLoading) return@Button
////                    calorieResult = ""
////                    isLoading = true
////                    coroutineScope.launch {
////                        try {
////                            val params = chatCompletionParams { temperature = 0.5 }
////                            val output = client.chat(params) {
////                                system("You are a helpful nutrition assistant. You make important keywords like titles and nutrient names **bold** using double asterisks. Your goal is to increase transparency between the customer and the product and to make the user aware of all potential harms in that food item.")
////                                user("Please provide me with all the nutritional value, calories and ingredients this product contains in brief also tell me how it's prepared in factories: $food . Sum all of it in points, and subtopics, which are easy to read in a quick go. Don't make it too messy. Begin with the specific problem areas with the product and benefit(if any) and short suggestion on the basis of health point of view, and then give details in proper points")
////                            }
////                            calorieResult = output.choices.firstOrNull()?.message?.content
////                                ?: "Could not find information."
////                        } catch (e: Exception) {
////                            calorieResult = "Error: ${e.message ?: "An unknown error occurred."}"
////                        } finally {
////                            isLoading = false
////                        }
////                    }
////                },
////                enabled = !isLoading,
////                modifier = Modifier.fillMaxWidth(0.6f)
////            ) {
////                Text("SUBMIT")
////            }
////
////            Spacer(modifier = Modifier.height(24.dp))
////
////            if (isLoading) {
////                CircularProgressIndicator()
////            } else {
////                MarkdownText(
////                    text = calorieResult,
////                    modifier = Modifier.fillMaxWidth(),
////                    fontSize = 20.sp,
////                    color = Color.Black
////                )
////            }
////        }
////    }
////}
//
//package com.example.medikart_v1
//
//import androidx.compose.foundation.background
//import androidx.compose.foundation.layout.Box
//import androidx.compose.foundation.layout.Column
//import androidx.compose.foundation.layout.Row
//import androidx.compose.foundation.layout.Spacer
//import androidx.compose.foundation.layout.fillMaxSize
//import androidx.compose.foundation.layout.fillMaxWidth
//import androidx.compose.foundation.layout.height
//import androidx.compose.foundation.layout.padding
//import androidx.compose.foundation.layout.size
//import androidx.compose.foundation.rememberScrollState
//import androidx.compose.foundation.shape.CircleShape
//import androidx.compose.foundation.shape.RoundedCornerShape
//import androidx.compose.foundation.verticalScroll
//import androidx.compose.material.icons.Icons
//import androidx.compose.material.icons.automirrored.filled.ArrowBack
//import androidx.compose.material3.Button
//import androidx.compose.material3.ButtonDefaults
//import androidx.compose.material3.CircularProgressIndicator
//import androidx.compose.material3.Icon
//import androidx.compose.material3.IconButton
//import androidx.compose.material3.OutlinedTextField
//import androidx.compose.material3.OutlinedTextFieldDefaults
//import androidx.compose.material3.Text
//import androidx.compose.runtime.Composable
//import androidx.compose.runtime.getValue
//import androidx.compose.runtime.mutableStateOf
//import androidx.compose.runtime.remember
//import androidx.compose.runtime.rememberCoroutineScope
//import androidx.compose.runtime.setValue
//import androidx.compose.ui.Alignment
//import androidx.compose.ui.Modifier
//import androidx.compose.ui.draw.clip
//import androidx.compose.ui.draw.shadow
//import androidx.compose.ui.graphics.Brush
//import androidx.compose.ui.graphics.Color
//import androidx.compose.ui.text.font.FontWeight
//import androidx.compose.ui.unit.dp
//import androidx.compose.ui.unit.sp
//import kotlinx.coroutines.launch
//import org.oremif.deepseek.api.chat
//import org.oremif.deepseek.client.DeepSeekClient
//import org.oremif.deepseek.models.chatCompletionParams
//
//// ── Design tokens (same green theme as Home) ─────────────────────
//private val CMGreenPrimary  = Color(0xFF2E7D32)
//val CMGreenDark     = Color(0xFF1B5E20)
//val CMGreenLight    = Color(0xFF43A047)
//val CMAccentLime    = Color(0xFFAED581)
//val CMPageBg        = Brush.verticalGradient(listOf(Color(0xFFF1F8E9), Color(0xFFDCEDC8)))
//val CMHeaderGrad    = Brush.verticalGradient(listOf(Color(0xFF1B5E20), Color(0xFF2E7D32)))
//private val CMButtonGrad    = Brush.verticalGradient(listOf(Color(0xFF43A047), Color(0xFF1B5E20)))
//
//@Composable
//fun CalorieMeterScreen(client: DeepSeekClient, onBack: () -> Unit) {
//    var foodItem by remember { mutableStateOf("") }
//    var calorieResult by remember { mutableStateOf("") }
//    var isLoading by remember { mutableStateOf(false) }
//    val coroutineScope = rememberCoroutineScope()
//
//    Box(
//        modifier = Modifier
//            .fillMaxSize()
//            .background(CMPageBg)
//    ) {
//        Column(
//            modifier = Modifier
//                .fillMaxSize()
//                .verticalScroll(rememberScrollState()),
//            horizontalAlignment = Alignment.CenterHorizontally
//        ) {
//
//            // ── Header bar ────────────────────────────────────────
//            Box(
//                modifier = Modifier
//                    .fillMaxWidth()
//                    .background(CMHeaderGrad)
//                    .padding(top = 36.dp, bottom = 20.dp, start = 8.dp, end = 22.dp)
//            ) {
//                Row(
//                    verticalAlignment = Alignment.CenterVertically,
//                    modifier = Modifier.fillMaxWidth()
//                ) {
//                    // Back button
//                    Box(
//                        modifier = Modifier
//                            .size(44.dp)
//                            .clip(CircleShape)
//                            .background(Color.White.copy(alpha = 0.2f)),
//                        contentAlignment = Alignment.Center
//                    ) {
//                        IconButton(onClick = onBack) {
//                            Icon(
//                                Icons.AutoMirrored.Filled.ArrowBack,
//                                contentDescription = "Back",
//                                tint = Color.White,
//                                modifier = Modifier.size(22.dp)
//                            )
//                        }
//                    }
//
//                    Spacer(modifier = Modifier.size(12.dp))
//
//                    Column {
//                        Text(
//                            text = "Calorie Meter",
//                            fontSize = 26.sp,
//                            fontWeight = FontWeight.Bold,
//                            color = Color.White
//                        )
//                        Text(
//                            text = "Know what's in your food",
//                            fontSize = 13.sp,
//                            color = CMAccentLime,
//                            fontWeight = FontWeight.Normal
//                        )
//                    }
//                }
//            }
//
//            Spacer(modifier = Modifier.height(24.dp))
//
//            // ── Input card ────────────────────────────────────────
//            Box(
//                modifier = Modifier
//                    .fillMaxWidth()
//                    .padding(horizontal = 16.dp)
//                    .shadow(
//                        elevation = 6.dp,
//                        shape = RoundedCornerShape(20.dp),
//                        ambientColor = CMGreenPrimary.copy(alpha = 0.15f),
//                        spotColor = CMGreenPrimary.copy(alpha = 0.15f)
//                    )
//                    .clip(RoundedCornerShape(20.dp))
//                    .background(Color.White)
//                    .padding(20.dp)
//            ) {
//                Column {
//                    Text(
//                        text = "Enter Food Item",
//                        fontSize = 15.sp,
//                        fontWeight = FontWeight.SemiBold,
//                        color = CMGreenDark
//                    )
//
//                    Spacer(modifier = Modifier.height(10.dp))
//
//                    OutlinedTextField(
//                        value = foodItem,
//                        onValueChange = { foodItem = it },
//                        label = { Text("e.g. Maggi, Oreo, Coca Cola") },
//                        singleLine = true,
//                        modifier = Modifier.fillMaxWidth(),
//                        shape = RoundedCornerShape(14.dp),
//                        colors = OutlinedTextFieldDefaults.colors(
//                            focusedBorderColor = CMGreenLight,
//                            unfocusedBorderColor = CMGreenPrimary.copy(alpha = 0.4f),
//                            focusedLabelColor = CMGreenLight,
//                            unfocusedLabelColor = CMGreenPrimary.copy(alpha = 0.6f),
//                            cursorColor = CMGreenLight
//                        )
//                    )
//
//                    Spacer(modifier = Modifier.height(16.dp))
//
//                    // Gradient submit button
//                    Box(
//                        modifier = Modifier
//                            .fillMaxWidth()
//                            .height(52.dp)
//                            .shadow(
//                                elevation = 6.dp,
//                                shape = RoundedCornerShape(14.dp),
//                                ambientColor = CMGreenDark.copy(alpha = 0.3f),
//                                spotColor = CMGreenDark.copy(alpha = 0.3f)
//                            )
//                            .clip(RoundedCornerShape(14.dp))
//                            .background(
//                                if (!isLoading) CMButtonGrad
//                                else Brush.verticalGradient(listOf(Color(0xFF9E9E9E), Color(0xFF757575)))
//                            ),
//                        contentAlignment = Alignment.Center
//                    ) {
//                        Button(
//                            onClick = {
//                                val food = foodItem.trim()
//                                if (food.isBlank() || isLoading) return@Button
//                                calorieResult = ""
//                                isLoading = true
//                                coroutineScope.launch {
//                                    try {
//                                        val params = chatCompletionParams { temperature = 0.5 }
//                                        val output = client.chat(params) {
//                                            system("You are a helpful nutrition assistant. You make important keywords like titles and nutrient names **bold** using double asterisks. Your goal is to increase transparency between the customer and the product and to make the user aware of all potential harms in that food item.")
//                                            user("Please provide me with all the nutritional value, calories and ingredients this product contains in brief also tell me how it's prepared in factories: $food . Sum all of it in points, and subtopics, which are easy to read in a quick go. Don't make it too messy. Begin with the specific problem areas with the product and benefit(if any) and short suggestion on the basis of health point of view, and then give details in proper points")
//                                        }
//                                        calorieResult = output.choices.firstOrNull()?.message?.content
//                                            ?: "Could not find information."
//                                    } catch (e: Exception) {
//                                        calorieResult = "Error: ${e.message ?: "An unknown error occurred."}"
//                                    } finally {
//                                        isLoading = false
//                                    }
//                                }
//                            },
//                            enabled = !isLoading,
//                            modifier = Modifier.fillMaxSize(),
//                            colors = ButtonDefaults.buttonColors(
//                                containerColor = Color.Transparent,
//                                disabledContainerColor = Color.Transparent
//                            ),
//                            elevation = null
//                        ) {
//                            Text(
//                                text = if (isLoading) "Analysing..." else "ANALYSE  →",
//                                fontSize = 16.sp,
//                                fontWeight = FontWeight.Bold,
//                                color = Color.White
//                            )
//                        }
//                    }
//                }
//            }
//
//            Spacer(modifier = Modifier.height(24.dp))
//
//            // ── Result card ───────────────────────────────────────
//            if (isLoading) {
//                Box(
//                    modifier = Modifier
//                        .fillMaxWidth()
//                        .padding(horizontal = 16.dp)
//                        .shadow(
//                            elevation = 4.dp,
//                            shape = RoundedCornerShape(20.dp),
//                            ambientColor = CMGreenPrimary.copy(alpha = 0.1f),
//                            spotColor = CMGreenPrimary.copy(alpha = 0.1f)
//                        )
//                        .clip(RoundedCornerShape(20.dp))
//                        .background(Color.White)
//                        .padding(40.dp),
//                    contentAlignment = Alignment.Center
//                ) {
//                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
//                        CircularProgressIndicator(color = CMGreenLight)
//                        Spacer(modifier = Modifier.height(12.dp))
//                        Text(
//                            text = "Fetching nutritional data...",
//                            fontSize = 14.sp,
//                            color = CMGreenPrimary.copy(alpha = 0.7f)
//                        )
//                    }
//                }
//            } else if (calorieResult.isNotBlank()) {
//                Box(
//                    modifier = Modifier
//                        .fillMaxWidth()
//                        .padding(horizontal = 16.dp)
//                        .shadow(
//                            elevation = 4.dp,
//                            shape = RoundedCornerShape(20.dp),
//                            ambientColor = CMGreenPrimary.copy(alpha = 0.1f),
//                            spotColor = CMGreenPrimary.copy(alpha = 0.1f)
//                        )
//                        .clip(RoundedCornerShape(20.dp))
//                        .background(Color.White)
//                        .padding(20.dp)
//                ) {
//                    Column {
//                        // Result header strip
//                        Box(
//                            modifier = Modifier
//                                .fillMaxWidth()
//                                .clip(RoundedCornerShape(10.dp))
//                                .background(
//                                    Brush.horizontalGradient(
//                                        listOf(Color(0xFF1B5E20), Color(0xFF43A047))
//                                    )
//                                )
//                                .padding(horizontal = 16.dp, vertical = 10.dp)
//                        ) {
//                            Text(
//                                text = "✦  Nutritional Analysis",
//                                fontSize = 15.sp,
//                                fontWeight = FontWeight.Bold,
//                                color = Color.White
//                            )
//                        }
//
//                        Spacer(modifier = Modifier.height(16.dp))
//
//                        MarkdownText(
//                            text = calorieResult,
//                            modifier = Modifier.fillMaxWidth(),
//                            fontSize = 20.sp,
//                            color = Color.Black
//                        )
//                    }
//                }
//            }
//
//            Spacer(modifier = Modifier.height(32.dp))
//        }
//    }
//}