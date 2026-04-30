//package com.example.medikart_v1
//
//import androidx.compose.foundation.background
//import androidx.compose.foundation.layout.Arrangement
//import androidx.compose.foundation.layout.Box
//import androidx.compose.foundation.layout.Column
//import androidx.compose.foundation.layout.PaddingValues
//import androidx.compose.foundation.layout.Row
//import androidx.compose.foundation.layout.Spacer
//import androidx.compose.foundation.layout.fillMaxSize
//import androidx.compose.foundation.layout.fillMaxWidth
//import androidx.compose.foundation.layout.height
//import androidx.compose.foundation.layout.padding
//import androidx.compose.foundation.layout.size
//import androidx.compose.foundation.lazy.LazyColumn
//import androidx.compose.foundation.lazy.items
//import androidx.compose.foundation.lazy.rememberLazyListState
//import androidx.compose.material.icons.Icons
//import androidx.compose.material.icons.automirrored.filled.ArrowBack
//import androidx.compose.material3.Button
//import androidx.compose.material3.CircularProgressIndicator
//import androidx.compose.material3.Divider
//import androidx.compose.material3.ExperimentalMaterial3Api
//import androidx.compose.material3.Icon
//import androidx.compose.material3.IconButton
//import androidx.compose.material3.Text
//import androidx.compose.material3.TextField
//import androidx.compose.runtime.Composable
//import androidx.compose.runtime.LaunchedEffect
//import androidx.compose.runtime.getValue
//import androidx.compose.runtime.mutableStateOf
//import androidx.compose.runtime.remember
//import androidx.compose.runtime.rememberCoroutineScope
//import androidx.compose.runtime.setValue
//import androidx.compose.ui.Alignment
//import androidx.compose.ui.Modifier
//import androidx.compose.ui.graphics.Color
//import androidx.compose.ui.text.font.FontWeight
//import androidx.compose.ui.unit.dp
//import androidx.compose.ui.unit.sp
//import kotlinx.coroutines.launch
//import org.oremif.deepseek.api.chat
//import org.oremif.deepseek.client.DeepSeekClient
//import org.oremif.deepseek.models.chatCompletionParams
//import kotlin.collections.plus
//
//@OptIn(ExperimentalMaterial3Api::class)
//@Composable
//fun AiDoctorScreen(client: DeepSeekClient, onBack: () -> Unit) {
//    var inputText by remember { mutableStateOf("") }
//    var messages by remember { mutableStateOf(listOf<ChatMessage>()) }
//    var isLoading by remember { mutableStateOf(false) }
//    val listState = rememberLazyListState()
//    val coroutineScope = rememberCoroutineScope()
//
//    LaunchedEffect(messages.size) {
//        if (messages.isNotEmpty()) {
//            listState.animateScrollToItem(messages.size - 1)
//        }
//    }
//    Box(
//        modifier = Modifier.fillMaxSize().background(Color(0xFFBFE3B4))
//    ){
//        Column(modifier = Modifier.fillMaxSize().padding(8.dp)) {
//            Spacer(modifier = Modifier.height(15.dp))
//            Row(
//                modifier = Modifier.fillMaxWidth(),
//                horizontalArrangement = Arrangement.SpaceBetween,
//                verticalAlignment = Alignment.CenterVertically
//            ) {
//                IconButton(onClick = onBack) { Icon(Icons.AutoMirrored.Filled.ArrowBack, "Back") }
//                Text("AI Doctor", fontSize = 22.sp, fontWeight = FontWeight.Bold)
//            }
//            Divider(thickness = 2.dp, color = Color.Black)
//            Spacer(Modifier.height(8.dp))
//
//            LazyColumn(
//                state = listState,
//                modifier = Modifier.weight(1f).fillMaxWidth(),
//                verticalArrangement = Arrangement.spacedBy(8.dp),
//                contentPadding = PaddingValues(vertical = 8.dp)
//            ) {
//                items(messages) { msg -> ChatBubble(message = msg) }
//            }
//
//            Row(
//                modifier = Modifier.fillMaxWidth().padding(top = 8.dp),
//                verticalAlignment = Alignment.CenterVertically
//            ) {
//                TextField(
//                    value = inputText,
//                    onValueChange = { inputText = it },
//                    modifier = Modifier.weight(1f).padding(end = 8.dp).height(80.dp),
//                    placeholder = { Text("Ask about any health issue...") },
//                    enabled = !isLoading,
//                    singleLine = true
//                )
//
//                if (isLoading) {
//                    CircularProgressIndicator(
//                        modifier = Modifier.size(24.dp).padding(end = 8.dp),
//                        strokeWidth = 2.dp
//                    )
//                }
//
//                Button(
//                    onClick = {
//                        val question = inputText.trim()
//                        if (question.isBlank() || isLoading) return@Button
//                        messages = messages + ChatMessage(question, true)
//                        inputText = ""
//
//                        coroutineScope.launch {
//                            isLoading = true
//                            try {
//                                val params = chatCompletionParams { temperature = 1.0 }
//                                val output = client.chat(params) {
//                                    system("You are a Doctor who provides first hand medical advice, and helps its patients with their health issues. You always talk to your patients in a very informal way, and make them feel comfortable. You also aware the patient about all potential risks, and if the issue they are facing is a symptom of any big disease")
//                                    user("$question .Provide me a brief actionable solution plan for the above issue. Answer in points, and in a short and concise manner, highlight keywords and important points in **bold** using asterix. Answer in the following manner All potential risks(eg -if issue is symptom of any disease), Actionable solution plan, HomeRemedy which can we executed right now. Sum all of it in points, and subtopics, which are easy to read in a quick go. ANSWER IN ONLY 100 words. Add a disclaimer at the top in capital letters.")
//                                }
//                                val botText = output.choices.firstOrNull()?.message?.content ?: "No response from server."
//                                messages = messages + ChatMessage(botText, false)
//                            } catch (e: Exception) {
//                                val errorText = "Error: ${e.message ?: "Unknown error"}"
//                                messages = messages + ChatMessage(errorText, false)
//                            } finally {
//                                isLoading = false
//                            }
//                        }
//                    },
//                    enabled = !isLoading
//                ) {
//                    Text(if (isLoading) "..." else "Send")
//                }
//            }
//        }
//    }
//}

package com.example.medikart_v1

import androidx.compose.foundation.background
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
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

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
fun AiDoctorScreen(onBack: () -> Unit) {  // DeepSeekClient removed

    // ── State: Text method ────────────────────────────────────────
    var issueQ      by remember { mutableStateOf("") }
    var issueQResult by remember { mutableStateOf("") }
    var isLoadingText by remember { mutableStateOf(false) }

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
                            text = "Health Buddy",
                            fontSize = 26.sp,
                            fontWeight = FontWeight.Bold,
                            color = Color.White
                        )
                        Text(
                            text = "First Hand Medical Advice",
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
                            Text(
                                "1",
                                color = Color.White,
                                fontWeight = FontWeight.Bold,
                                fontSize = 14.sp
                            )
                        }
                        Spacer(modifier = Modifier.width(10.dp))
                        Column {
                            Text(
                                text = "Type Issue",
                                fontSize = 20.sp,
                                fontWeight = FontWeight.Bold,
                                color = CMGreenDark
                            )
                            Text(
                                text = "Enter any issue you are facing right now",
                                fontSize = 16.sp,
                                color = CMGreenPrimary.copy(alpha = 0.6f)
                            )
                        }
                    }

                    Spacer(modifier = Modifier.height(14.dp))

                    OutlinedTextField(
                        value = issueQ,
                        onValueChange = { issueQ = it },
                        label = { Text("e.g. Headache, Chest Pain, Nose Bleed") },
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
                                else Brush.verticalGradient(
                                    listOf(
                                        Color(0xFF9E9E9E),
                                        Color(0xFF757575)
                                    )
                                )
                            ),
                        contentAlignment = Alignment.Center
                    ) {
                        Button(
                            onClick = {
                                val issueQF = issueQ.trim()
                                if (issueQF.isBlank() || isLoadingText) return@Button
                                issueQResult = ""
                                isLoadingText = true
                                // ── Same GeminiApi, text-only (no base64Image) ──
                                GeminiApi.analyzeText(
                                    apiKey = GEMINI_API_KEY,
                                    prompt = "You are a Doctor who provides first hand medical advice, and helps its patients with their health issues. You always talk to your patients in a very informal way, and make them feel comfortable. You also aware the patient about all potential risks, and if the issue they are facing is a symptom of any big disease. My issue is: $issueQF. Provide me a brief actionable solution plan for the above issue. Answer in points, and in a short and concise manner, highlight keywords and important points in **bold** using asterix. Answer in the following manner All potential risks(eg -if issue is symptom of any disease), Actionable solution plan, HomeRemedy which can we executed right now. Sum all of it in points, and subtopics, which are easy to read in a quick go. ANSWER IN ONLY 100 words. Add a disclaimer at the top in capital letters."
                                ) { response ->
                                    issueQResult = response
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
            if (isLoadingText || issueQResult.isNotBlank()) {
                Spacer(modifier = Modifier.height(16.dp))
                ResultCard(
                    isLoading = isLoadingText,
                    result = issueQResult,
                    label = "✦  Medical Advice"
                )
            }

            Spacer(modifier = Modifier.height(20.dp))
        }
    }
}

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
                    text = "Fetching medical data...",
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
                    fontSize = 22.sp,
                    color = Color.Black,
                    lineHeight = 22.sp
                )
            }
        }
    }
}