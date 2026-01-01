package com.example.medikart_v1

import androidx.compose.foundation.background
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
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Divider
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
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
import kotlin.collections.plus

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AiDoctorScreen(client: DeepSeekClient, onBack: () -> Unit) {
    var inputText by remember { mutableStateOf("") }
    var messages by remember { mutableStateOf(listOf<ChatMessage>()) }
    var isLoading by remember { mutableStateOf(false) }
    val listState = rememberLazyListState()
    val coroutineScope = rememberCoroutineScope()

    LaunchedEffect(messages.size) {
        if (messages.isNotEmpty()) {
            listState.animateScrollToItem(messages.size - 1)
        }
    }
    Box(
        modifier = Modifier.fillMaxSize().background(Color(0xFFBFE3B4))
    ){
        Column(modifier = Modifier.fillMaxSize().padding(8.dp)) {
            Spacer(modifier = Modifier.height(15.dp))
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                IconButton(onClick = onBack) { Icon(Icons.AutoMirrored.Filled.ArrowBack, "Back") }
                Text("AI Doctor", fontSize = 22.sp, fontWeight = FontWeight.Bold)
            }
            Divider(thickness = 2.dp, color = Color.Black)
            Spacer(Modifier.height(8.dp))

            LazyColumn(
                state = listState,
                modifier = Modifier.weight(1f).fillMaxWidth(),
                verticalArrangement = Arrangement.spacedBy(8.dp),
                contentPadding = PaddingValues(vertical = 8.dp)
            ) {
                items(messages) { msg -> ChatBubble(message = msg) }
            }

            Row(
                modifier = Modifier.fillMaxWidth().padding(top = 8.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                TextField(
                    value = inputText,
                    onValueChange = { inputText = it },
                    modifier = Modifier.weight(1f).padding(end = 8.dp).height(80.dp),
                    placeholder = { Text("Ask about any health issue...") },
                    enabled = !isLoading,
                    singleLine = true
                )

                if (isLoading) {
                    CircularProgressIndicator(
                        modifier = Modifier.size(24.dp).padding(end = 8.dp),
                        strokeWidth = 2.dp
                    )
                }

                Button(
                    onClick = {
                        val question = inputText.trim()
                        if (question.isBlank() || isLoading) return@Button
                        messages = messages + ChatMessage(question, true)
                        inputText = ""

                        coroutineScope.launch {
                            isLoading = true
                            try {
                                val params = chatCompletionParams { temperature = 1.0 }
                                val output = client.chat(params) {
                                    system("You are a Doctor who provides first hand medical advice, and helps its patients with their health issues. You always talk to your patients in a very informal way, and make them feel comfortable. You also aware the patient about all potential risks, and if the issue they are facing is a symptom of any big disease")
                                    user("$question .Provide me a brief actionable solution plan for the above issue. Answer in points, and in a short and concise manner, highlight keywords and important points in **bold** using asterix. Answer in the following manner All potential risks(eg -if issue is symptom of any disease), Actionable solution plan, HomeRemedy which can we executed right now. Sum all of it in points, and subtopics, which are easy to read in a quick go. ANSWER IN ONLY 100 words")
                                }
                                val botText = output.choices.firstOrNull()?.message?.content ?: "No response from server."
                                messages = messages + ChatMessage(botText, false)
                            } catch (e: Exception) {
                                val errorText = "Error: ${e.message ?: "Unknown error"}"
                                messages = messages + ChatMessage(errorText, false)
                            } finally {
                                isLoading = false
                            }
                        }
                    },
                    enabled = !isLoading
                ) {
                    Text(if (isLoading) "..." else "Send")
                }
            }
        }
    }
}

