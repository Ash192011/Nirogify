package com.example.medikart_v1

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import kotlinx.coroutines.launch
import org.oremif.deepseek.api.chat
import org.oremif.deepseek.client.DeepSeekClient
import org.oremif.deepseek.models.chatCompletionParams

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CalorieMeterScreen(client: DeepSeekClient, onBack: () -> Unit) {
    var foodItem by remember { mutableStateOf("") }
    var calorieResult by remember { mutableStateOf("") }
    var isLoading by remember { mutableStateOf(false) }
    val coroutineScope = rememberCoroutineScope()

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Calorie Meter", fontWeight = FontWeight.Bold) },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, "Back")
                    }
                }
            )
        }
    ) { paddingValues ->

//        Box(modifier = Modifier.fillMaxSize()) {
//            Image(
//                painter = painterResource(id = R.drawable.background),
//                contentDescription = "Background",
//                modifier = Modifier.fillMaxSize(),
//                contentScale = ContentScale.Crop
//            )

        Box() {  }

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .padding(16.dp)
                .verticalScroll(rememberScrollState()),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Spacer(modifier = Modifier.height(16.dp))

            OutlinedTextField(
                value = foodItem,
                onValueChange = { foodItem = it },
                label = { Text("Write product name") },
                singleLine = true,
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(modifier = Modifier.height(16.dp))

            Button(
                onClick = {
                    val food = foodItem.trim()
                    if (food.isBlank() || isLoading) return@Button
                    calorieResult = ""
                    isLoading = true
                    coroutineScope.launch {
                        try {
                            val params = chatCompletionParams { temperature = 0.5 }
                            val output = client.chat(params) {
                                system("You are a helpful nutrition assistant. You make important keywords like titles and nutrient names **bold** using double asterisks. Your goal is to increase transparency between the customer and the product and to make the user aware of all potential harms in that food item.")
                                user("Please provide me with all the nutritional value, calories and ingredients this product contains in brief also tell me how it's prepared in factories: $food . Sum all of it in points, and subtopics, which are easy to read in a quick go. Don't make it too messy. Begin with the specific problem areas with the product and benefit(if any) and short suggestion on the basis of health point of view, and then give details in proper points")
                            }
                            calorieResult = output.choices.firstOrNull()?.message?.content
                                ?: "Could not find information."
                        } catch (e: Exception) {
                            calorieResult = "Error: ${e.message ?: "An unknown error occurred."}"
                        } finally {
                            isLoading = false
                        }
                    }
                },
                enabled = !isLoading,
                modifier = Modifier.fillMaxWidth(0.6f)
            ) {
                Text("SUBMIT")
            }

            Spacer(modifier = Modifier.height(24.dp))

            if (isLoading) {
                CircularProgressIndicator()
            } else {
                MarkdownText(
                    text = calorieResult,
                    modifier = Modifier.fillMaxWidth(),
                    fontSize = 20.sp,
                    color = Color.Black
                )
            }
        }
    }
}