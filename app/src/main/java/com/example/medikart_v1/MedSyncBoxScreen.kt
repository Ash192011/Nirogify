package com.example.medikart_v1

import android.util.Log
import android.widget.Toast
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.Button
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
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
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import io.ktor.client.HttpClient
import io.ktor.client.call.body
import io.ktor.client.request.get
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MedSyncBoxScreen(
    httpClient: HttpClient, // Use the shared client
    onBack: () -> Unit
) {
    var showDialogFor by remember { mutableStateOf<String?>(null) }
    val timeA = remember { mutableStateOf("00:00") }
    val timeB = remember { mutableStateOf("00:00") }
    val timeC = remember { mutableStateOf("00:00") }
    val timeD = remember { mutableStateOf("00:00") }

    val context = LocalContext.current
    val coroutineScope = rememberCoroutineScope()

    if (showDialogFor != null) {
        SimpleTimePickerDialog(
            onDismiss = { showDialogFor = null },
            onConfirm = { hour, minute ->
                val formattedTime = String.format("%02d:%02d", hour, minute)
                when (showDialogFor) {
                    "A" -> timeA.value = formattedTime
                    "B" -> timeB.value = formattedTime
                    "C" -> timeC.value = formattedTime
                    "D" -> timeD.value = formattedTime
                }
                showDialogFor = null
            }
        )
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("MedSyncBox", fontWeight = FontWeight.Bold) },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, "Back")
                    }
                }
            )
        }
    ) { paddingValues ->
        LazyColumn(
            modifier = Modifier.fillMaxSize().padding(paddingValues).padding(horizontal = 16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            item { Spacer(modifier = Modifier.height(16.dp)) }
            item { TimeSlotRow(label = "A", timeText = timeA.value, onClick = { showDialogFor = "A" }) }
            item { TimeSlotRow(label = "B", timeText = timeB.value, onClick = { showDialogFor = "B" }) }
            item { TimeSlotRow(label = "C", timeText = timeC.value, onClick = { showDialogFor = "C" }) }
            item { TimeSlotRow(label = "D", timeText = timeD.value, onClick = { showDialogFor = "D" }) }
            item {
                Spacer(modifier = Modifier.height(32.dp))
                Button(
                    onClick = {
                        coroutineScope.launch(Dispatchers.IO) {
                            try {
                                val fA = timeA.value.replace(":", "")
                                val fB = timeB.value.replace(":", "")
                                val fC = timeC.value.replace(":", "")
                                val fD = timeD.value.replace(":", "")
                                //IP Address of my particular home WIFI
                                val url = "http://192.168.1.3/alarm${fA}1o${fB}2o${fC}3o${fD}4"
                                Log.d("PICO_HTTP_REQUEST", "Requesting URL: $url")
                                val response: String = httpClient.get(url).body()
                                Log.i("PICO_HTTP_REQUEST", "Success! Server replied: $response")
                                launch(Dispatchers.Main) {
                                    Toast.makeText(context, "Alarm SET", Toast.LENGTH_SHORT).show()
                                }
                            } catch (e: Exception) {
                                Log.e("PICO_HTTP_REQUEST", "Error: ${e.localizedMessage}", e)
                                launch(Dispatchers.Main) {
                                    Toast.makeText(context, "Failed to set alarm: ${e.message}", Toast.LENGTH_LONG).show()
                                }
                            }
                        }
                    },
                    modifier = Modifier.fillMaxWidth(0.6f)
                ) {
                    Text("SET ALARM", fontSize = 20.sp, fontWeight = FontWeight.Bold)
                }
            }
        }
    }
}