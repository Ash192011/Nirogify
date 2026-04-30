//package com.example.medikart_v1
//
//import android.util.Log
//import android.widget.Toast
//import androidx.compose.foundation.background
//import androidx.compose.foundation.border
//import androidx.compose.foundation.layout.Arrangement
//import androidx.compose.foundation.layout.Box
//import androidx.compose.foundation.layout.Column
//import androidx.compose.foundation.layout.Row
//import androidx.compose.foundation.layout.Spacer
//import androidx.compose.foundation.layout.fillMaxSize
//import androidx.compose.foundation.layout.fillMaxWidth
//import androidx.compose.foundation.layout.height
//import androidx.compose.foundation.layout.padding
//import androidx.compose.foundation.layout.size
//import androidx.compose.foundation.layout.width
//import androidx.compose.foundation.lazy.LazyColumn
//import androidx.compose.foundation.shape.CircleShape
//import androidx.compose.foundation.shape.RoundedCornerShape
//import androidx.compose.material.icons.Icons
//import androidx.compose.material.icons.automirrored.filled.ArrowBack
//import androidx.compose.material3.Button
//import androidx.compose.material3.ButtonDefaults
//import androidx.compose.material3.ExperimentalMaterial3Api
//import androidx.compose.material3.Icon
//import androidx.compose.material3.IconButton
//import androidx.compose.material3.Scaffold
//import androidx.compose.material3.Text
//import androidx.compose.material3.TopAppBar
//import androidx.compose.material3.TopAppBarDefaults
//import androidx.compose.runtime.Composable
//import androidx.compose.runtime.mutableStateOf
//import androidx.compose.runtime.remember
//import androidx.compose.runtime.rememberCoroutineScope
//import androidx.compose.ui.Alignment
//import androidx.compose.ui.Modifier
//import androidx.compose.ui.draw.clip
//import androidx.compose.ui.draw.shadow
//import androidx.compose.ui.graphics.Brush
//import androidx.compose.ui.graphics.Color
//import androidx.compose.ui.platform.LocalContext
//import androidx.compose.ui.text.font.FontWeight
//import androidx.compose.ui.unit.dp
//import androidx.compose.ui.unit.sp
//import io.ktor.client.HttpClient
//import io.ktor.client.call.body
//import io.ktor.client.request.get
//import kotlinx.coroutines.Dispatchers
//import kotlinx.coroutines.launch
//
//// ── Design Tokens ──────────────────────────────────────────────────────────────
//private val BgPage        = Color(0xFFF5F7F2)   // soft off-white page background
//private val GreenDark     = Color(0xFF1B5E20)   // deep forest green (header/banner)
//private val GreenMid      = Color(0xFF2E7D32)   // primary green
//private val GreenLight    = Color(0xFF43A047)   // lighter accent green
//private val GreenAccent   = Color(0xFF66BB6A)   // bright accent
//private val GreenPale     = Color(0xFFE8F5E9)   // pale green card bg
//private val GreenBorder   = Color(0xFFC8E6C9)   // card border
//private val WhiteText     = Color(0xFFFFFFFF)
//private val GreenTextDark = Color(0xFF1B5E20)
//private val GreenTextMid  = Color(0xFF388E3C)
//private val SubText       = Color(0xFF7A9177)
//// ───────────────────────────────────────────────────────────────────────────────
//
//@OptIn(ExperimentalMaterial3Api::class)
//@Composable
//fun MedSyncBoxScreen(
//    httpClient: HttpClient,
//    onBack: () -> Unit
//) {
//    val showDialogFor = remember { mutableStateOf<String?>(null) }
//    val timeA = remember { mutableStateOf("00:00") }
//    val timeB = remember { mutableStateOf("00:00") }
//    val timeC = remember { mutableStateOf("00:00") }
//    val timeD = remember { mutableStateOf("00:00") }
//
//    val context = LocalContext.current
//    val coroutineScope = rememberCoroutineScope()
//
//    if (showDialogFor.value != null) {
//        SimpleTimePickerDialog(
//            onDismiss = { showDialogFor.value = null },
//            onConfirm = { hour, minute ->
//                val formattedTime = String.format("%02d:%02d", hour, minute)
//                when (showDialogFor.value) {
//                    "A" -> timeA.value = formattedTime
//                    "B" -> timeB.value = formattedTime
//                    "C" -> timeC.value = formattedTime
//                    "D" -> timeD.value = formattedTime
//                }
//                showDialogFor.value = null
//            }
//        )
//    }
//
//    Scaffold(
//        containerColor = BgPage,
//        topBar = {
//            TopAppBar(
//                title = { /* hero section handles title */ },
//                navigationIcon = {
//                    IconButton(onClick = onBack) {
//                        Box(
//                            modifier = Modifier
//                                .size(36.dp)
//                                .clip(CircleShape)
//                                .background(Color.White.copy(alpha = 0.22f)),
//                            contentAlignment = Alignment.Center
//                        ) {
//                            Icon(
//                                imageVector = Icons.AutoMirrored.Filled.ArrowBack,
//                                contentDescription = "Back",
//                                tint = WhiteText,
//                                modifier = Modifier.size(20.dp)
//                            )
//                        }
//                    }
//                },
//                colors = TopAppBarDefaults.topAppBarColors(
//                    containerColor = GreenDark
//                )
//            )
//        }
//    ) { paddingValues ->
//        LazyColumn(
//            modifier = Modifier
//                .fillMaxSize()
//                .padding(paddingValues),
//            horizontalAlignment = Alignment.CenterHorizontally
//        ) {
//
//            // ── Green Hero Banner ──────────────────────────────────────────
//            item {
//                Box(
//                    modifier = Modifier
//                        .fillMaxWidth()
//                        .background(
//                            Brush.verticalGradient(listOf(GreenDark, GreenMid))
//                        )
//                        .padding(start = 20.dp, end = 20.dp, top = 4.dp, bottom = 32.dp)
//                ) {
//                    Column {
//                        // ★ Hero Service badge
//                        Box(
//                            modifier = Modifier
//                                .clip(RoundedCornerShape(50))
//                                .background(Color.White.copy(alpha = 0.15f))
//                                .border(1.dp, Color.White.copy(alpha = 0.3f), RoundedCornerShape(50))
//                                .padding(horizontal = 12.dp, vertical = 4.dp)
//                        ) {
//                            Row(verticalAlignment = Alignment.CenterVertically) {
//                                Text("★ ", fontSize = 10.sp, color = GreenAccent)
//                                Text(
//                                    text = "Hero Service",
//                                    fontSize = 11.sp,
//                                    fontWeight = FontWeight.SemiBold,
//                                    color = WhiteText
//                                )
//                            }
//                        }
//
//                        Spacer(modifier = Modifier.height(14.dp))
//
//                        Text(
//                            text = "MedSync\nBox",
//                            fontSize = 36.sp,
//                            fontWeight = FontWeight.ExtraBold,
//                            color = WhiteText,
//                            lineHeight = 40.sp,
//                            letterSpacing = (-0.5).sp
//                        )
//
//                        Spacer(modifier = Modifier.height(8.dp))
//
//                        Text(
//                            text = "Schedules, reminders &\nprescriptions — all in one hub.",
//                            fontSize = 13.sp,
//                            color = Color.White.copy(alpha = 0.72f),
//                            lineHeight = 19.sp
//                        )
//                    }
//                }
//            }
//
//            // ── White rounded sheet pulled up over the banner ──────────────
//            item {
//                Box(
//                    modifier = Modifier
//                        .fillMaxWidth()
//                        .clip(RoundedCornerShape(topStart = 22.dp, topEnd = 22.dp))
//                        .background(BgPage)
//                        .padding(top = 22.dp)
//                )
//            }
//
//            // ── Section label ──────────────────────────────────────────────
//            item {
//                Row(
//                    modifier = Modifier
//                        .fillMaxWidth()
//                        .padding(horizontal = 20.dp),
//                    verticalAlignment = Alignment.CenterVertically
//                ) {
//                    Text("◆", fontSize = 10.sp, color = GreenMid)
//                    Spacer(modifier = Modifier.width(6.dp))
//                    Text(
//                        text = "Schedule Your Alarm Slots",
//                        fontSize = 13.sp,
//                        fontWeight = FontWeight.Bold,
//                        color = GreenTextDark,
//                        letterSpacing = 0.3.sp
//                    )
//                }
//                Spacer(modifier = Modifier.height(16.dp))
//            }
//
//            // ── Time Slot Cards ────────────────────────────────────────────
//            item {
//                Column(modifier = Modifier.padding(horizontal = 20.dp)) {
//                    GreenTimeSlotCard(label = "A", timeText = timeA.value, onClick = { showDialogFor.value = "A" })
//                    GreenTimeSlotCard(label = "B", timeText = timeB.value, onClick = { showDialogFor.value = "B" })
//                    GreenTimeSlotCard(label = "C", timeText = timeC.value, onClick = { showDialogFor.value = "C" })
//                    GreenTimeSlotCard(label = "D", timeText = timeD.value, onClick = { showDialogFor.value = "D" })
//                }
//            }
//
//            // ── SET ALARM Button ───────────────────────────────────────────
//            item {
//                Spacer(modifier = Modifier.height(28.dp))
//
//                Box(
//                    modifier = Modifier
//                        .fillMaxWidth()
//                        .padding(horizontal = 20.dp)
//                        .shadow(
//                            elevation = 10.dp,
//                            shape = RoundedCornerShape(14.dp),
//                            ambientColor = GreenMid.copy(alpha = 0.35f),
//                            spotColor = GreenMid.copy(alpha = 0.45f)
//                        )
//                        .clip(RoundedCornerShape(14.dp))
//                        .background(
//                            Brush.horizontalGradient(listOf(GreenMid, GreenLight))
//                        )
//                ) {
//                    Button(
//                        onClick = {
//                            coroutineScope.launch(Dispatchers.IO) {
//                                try {
//                                    val fA = timeA.value.replace(":", "")
//                                    val fB = timeB.value.replace(":", "")
//                                    val fC = timeC.value.replace(":", "")
//                                    val fD = timeD.value.replace(":", "")
//                                    //IP Address of my particular home WIFI
//                                    val url = "http://172.23.191.195/alarm${fA}1o${fB}2o${fC}3o${fD}4"
//                                    Log.d("PICO_HTTP_REQUEST", "Requesting URL: $url")
//                                    val response: String = httpClient.get(url).body()
//                                    Log.i("PICO_HTTP_REQUEST", "Success! Server replied: $response")
//                                    launch(Dispatchers.Main) {
//                                        Toast.makeText(context, "Alarm SET", Toast.LENGTH_SHORT).show()
//                                    }
//                                } catch (e: Exception) {
//                                    Log.e("PICO_HTTP_REQUEST", "Error: ${e.localizedMessage}", e)
//                                    launch(Dispatchers.Main) {
//                                        Toast.makeText(context, "Failed to set alarm: ${e.message}", Toast.LENGTH_LONG).show()
//                                    }
//                                }
//                            }
//                        },
//                        modifier = Modifier
//                            .fillMaxWidth()
//                            .height(56.dp),
//                        colors = ButtonDefaults.buttonColors(
//                            containerColor = Color.Transparent,
//                            contentColor = WhiteText
//                        ),
//                        elevation = ButtonDefaults.buttonElevation(0.dp)
//                    ) {
//                        Text(
//                            text = "SET ALARM  →",
//                            fontSize = 16.sp,
//                            fontWeight = FontWeight.ExtraBold,
//                            letterSpacing = 0.5.sp,
//                            color = WhiteText
//                        )
//                    }
//                }
//
//                Spacer(modifier = Modifier.height(36.dp))
//            }
//        }
//    }
//}
//
//// ── Green-themed Time Slot Card ────────────────────────────────────────────────
//@Composable
//private fun GreenTimeSlotCard(
//    label: String,
//    timeText: String,
//    onClick: () -> Unit
//) {
//    Box(
//        modifier = Modifier
//            .fillMaxWidth()
//            .padding(bottom = 12.dp)
//            .shadow(
//                elevation = 3.dp,
//                shape = RoundedCornerShape(14.dp),
//                ambientColor = GreenBorder,
//                spotColor = GreenBorder
//            )
//            .clip(RoundedCornerShape(14.dp))
//            .background(Color.White)
//            .border(1.dp, GreenBorder, RoundedCornerShape(14.dp))
//            .padding(horizontal = 16.dp, vertical = 14.dp)
//    ) {
//        Row(
//            modifier = Modifier.fillMaxWidth(),
//            verticalAlignment = Alignment.CenterVertically,
//            horizontalArrangement = Arrangement.SpaceBetween
//        ) {
//            // Left: badge + time display
//            Row(verticalAlignment = Alignment.CenterVertically) {
//                Box(
//                    modifier = Modifier
//                        .size(44.dp)
//                        .clip(CircleShape)
//                        .background(
//                            Brush.radialGradient(listOf(GreenAccent, GreenMid))
//                        ),
//                    contentAlignment = Alignment.Center
//                ) {
//                    Text(
//                        text = label,
//                        fontSize = 18.sp,
//                        fontWeight = FontWeight.ExtraBold,
//                        color = WhiteText
//                    )
//                }
//
//                Spacer(modifier = Modifier.width(14.dp))
//
//                Column {
//                    Text(
//                        text = "Slot $label",
//                        fontSize = 11.sp,
//                        fontWeight = FontWeight.Medium,
//                        color = SubText,
//                        letterSpacing = 0.5.sp
//                    )
//                    Text(
//                        text = timeText,
//                        fontSize = 24.sp,
//                        fontWeight = FontWeight.ExtraBold,
//                        color = GreenTextDark,
//                        letterSpacing = 1.sp
//                    )
//                }
//            }
//
//            // Right: pill "Set Time" button
//            Box(
//                modifier = Modifier
//                    .clip(RoundedCornerShape(50))
//                    .background(GreenPale)
//                    .border(1.dp, GreenBorder, RoundedCornerShape(50))
//            ) {
//                Button(
//                    onClick = onClick,
//                    colors = ButtonDefaults.buttonColors(
//                        containerColor = Color.Transparent,
//                        contentColor = GreenTextMid
//                    ),
//                    elevation = ButtonDefaults.buttonElevation(0.dp),
//                    modifier = Modifier.height(36.dp)
//                ) {
//                    Text(
//                        text = "Set Time",
//                        fontSize = 12.sp,
//                        fontWeight = FontWeight.Bold,
//                        color = GreenTextMid
//                    )
//                }
//            }
//        }
//    }
//}

package com.example.medikart_v1

import android.annotation.SuppressLint
import android.widget.Toast
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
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
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import io.ktor.client.HttpClient
import io.ktor.client.call.body
import io.ktor.client.request.get
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import java.util.Calendar

// ── Design Tokens ──────────────────────────────────────────────────────────────
private val BgPage        = Color(0xFFF5F7F2)
private val GreenDark     = Color(0xFF1B5E20)
private val GreenMid      = Color(0xFF2E7D32)
private val GreenLight    = Color(0xFF43A047)
private val GreenAccent   = Color(0xFF66BB6A)
private val GreenPale     = Color(0xFFE8F5E9)
private val GreenBorder   = Color(0xFFC8E6C9)
private val WhiteText     = Color(0xFFFFFFFF)
private val GreenTextDark = Color(0xFF1B5E20)
private val GreenTextMid  = Color(0xFF388E3C)
private val SubText       = Color(0xFF7A9177)

@SuppressLint("DefaultLocale")
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MedSyncBoxScreen(
    httpClient: HttpClient,
    onBack: () -> Unit
) {
    val showDialogFor = remember { mutableStateOf<String?>(null) }
    val timeA = remember { mutableStateOf("00:00") }
    val timeB = remember { mutableStateOf("00:00") }
    val timeC = remember { mutableStateOf("00:00") }
    val timeD = remember { mutableStateOf("00:00") }

    val context = LocalContext.current
    val coroutineScope = rememberCoroutineScope()

    if (showDialogFor.value != null) {
        SimpleTimePickerDialog(
            onDismiss = { showDialogFor.value = null },
            onConfirm = { hour, minute ->
                val formattedTime = String.format("%02d:%02d", hour, minute)
                when (showDialogFor.value) {
                    "A" -> timeA.value = formattedTime
                    "B" -> timeB.value = formattedTime
                    "C" -> timeC.value = formattedTime
                    "D" -> timeD.value = formattedTime
                }
                showDialogFor.value = null
            }
        )
    }

    Scaffold(
        containerColor = BgPage,
        topBar = {
            TopAppBar(
                title = { },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Box(
                            modifier = Modifier
                                .size(36.dp)
                                .clip(CircleShape)
                                .background(Color.White.copy(alpha = 0.22f)),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(Icons.AutoMirrored.Filled.ArrowBack, "Back", tint = WhiteText, modifier = Modifier.size(20.dp))
                        }
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = GreenDark)
            )
        }
    ) { paddingValues ->
        // Wrapped in Box to allow floating the "Test Now" button at the bottom
        Box(modifier = Modifier.fillMaxSize().padding(paddingValues)) {
            LazyColumn(
                modifier = Modifier.fillMaxSize(),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                // ── Green Hero Banner ──
                item {
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .background(Brush.verticalGradient(listOf(GreenDark, GreenMid)))
                            .padding(start = 20.dp, end = 20.dp, top = 4.dp, bottom = 32.dp)
                    ) {
                        Column {
                            Box(
                                modifier = Modifier
                                    .clip(RoundedCornerShape(50))
                                    .background(Color.White.copy(alpha = 0.15f))
                                    .border(1.dp, Color.White.copy(alpha = 0.3f), RoundedCornerShape(50))
                                    .padding(horizontal = 12.dp, vertical = 4.dp)
                            ) {
                                Row(verticalAlignment = Alignment.CenterVertically) {
                                    Text("★ ", fontSize = 10.sp, color = GreenAccent)
                                    Text("Hero Service", fontSize = 11.sp, fontWeight = FontWeight.SemiBold, color = WhiteText)
                                }
                            }
                            Spacer(modifier = Modifier.height(14.dp))
                            Text("MedSync\nBox", fontSize = 36.sp, fontWeight = FontWeight.ExtraBold, color = WhiteText, lineHeight = 40.sp)
                            Spacer(modifier = Modifier.height(8.dp))
                            Text("Schedules, reminders &\nprescriptions — all in one hub.", fontSize = 13.sp, color = Color.White.copy(alpha = 0.72f))
                        }
                    }
                }

                // ── White rounded sheet pull up ──
                item {
                    Box(modifier = Modifier.fillMaxWidth().clip(RoundedCornerShape(topStart = 22.dp, topEnd = 22.dp)).background(BgPage).padding(top = 22.dp))
                }

                // ── Section label ──
                item {
                    Row(modifier = Modifier.fillMaxWidth().padding(horizontal = 20.dp), verticalAlignment = Alignment.CenterVertically) {
                        Text("◆", fontSize = 10.sp, color = GreenMid)
                        Spacer(modifier = Modifier.width(6.dp))
                        Text("Schedule Your Alarm Slots", fontSize = 13.sp, fontWeight = FontWeight.Bold, color = GreenTextDark)
                    }
                    Spacer(modifier = Modifier.height(16.dp))
                }

                // ── Time Slot Cards ──
                item {
                    Column(modifier = Modifier.padding(horizontal = 20.dp)) {
                        GreenTimeSlotCard(label = "A", timeText = timeA.value, onClick = { showDialogFor.value = "A" })
                        GreenTimeSlotCard(label = "B", timeText = timeB.value, onClick = { showDialogFor.value = "B" })
                        GreenTimeSlotCard(label = "C", timeText = timeC.value, onClick = { showDialogFor.value = "C" })
                        GreenTimeSlotCard(label = "D", timeText = timeD.value, onClick = { showDialogFor.value = "D" })
                    }
                }

                // ── SET ALARM Button ──
                item {
                    Spacer(modifier = Modifier.height(28.dp))
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 20.dp)
                            .shadow(10.dp, RoundedCornerShape(14.dp), ambientColor = GreenMid.copy(alpha = 0.35f))
                            .clip(RoundedCornerShape(14.dp))
                            .background(Brush.horizontalGradient(listOf(GreenMid, GreenLight)))
                    ) {
                        Button(
                            onClick = {
                                coroutineScope.launch(Dispatchers.IO) {
                                    try {
                                        val fA = timeA.value.replace(":", "")
                                        val fB = timeB.value.replace(":", "")
                                        val fC = timeC.value.replace(":", "")
                                        val fD = timeD.value.replace(":", "")
                                        val url = "http://172.23.191.195/alarm${fA}1o${fB}2o${fC}3o${fD}4"
//                                        val response: String = httpClient.get(url).body()
                                        launch(Dispatchers.Main) { Toast.makeText(context, "Alarm SET", Toast.LENGTH_SHORT).show() }
                                    } catch (e: Exception) {
                                        launch(Dispatchers.Main) { Toast.makeText(context, "Failed: ${e.message}", Toast.LENGTH_LONG).show() }
                                    }
                                }
                            },
                            modifier = Modifier.fillMaxWidth().height(56.dp),
                            colors = ButtonDefaults.buttonColors(containerColor = Color.Transparent, contentColor = WhiteText)
                        ) {
                            Text("SET ALARM  →", fontSize = 16.sp, fontWeight = FontWeight.ExtraBold)
                        }
                    }
                    Spacer(modifier = Modifier.height(100.dp)) // Padding for floating button
                }
            }

            // ── FIXED TEST NOW BUTTON ──
            Button(
                onClick = {
                    val now = Calendar.getInstance()
                    val hour = now.get(Calendar.HOUR_OF_DAY)
                    val minute = now.get(Calendar.MINUTE)
                    val formattedTime = String.format("%02d%02d", hour, minute)

                    coroutineScope.launch(Dispatchers.IO) {
                        try {
                            // Sets current time to slot 1, others to 0000
                            val url = "http://172.23.191.195/alarm${formattedTime}1o00002o00003o00004"
                            httpClient.get(url)
                            launch(Dispatchers.Main) {
                                Toast.makeText(context, "Testing: Alarm set to $hour:$minute", Toast.LENGTH_SHORT).show()
                            }
                        } catch (e: Exception) {
                            launch(Dispatchers.Main) { Toast.makeText(context, "Error: ${e.message}", Toast.LENGTH_SHORT).show() }
                        }
                    }
                },
                modifier = Modifier
                    .align(Alignment.BottomEnd)
                    .padding(bottom = 24.dp, end = 20.dp)
                    .shadow(8.dp, CircleShape),
                colors = ButtonDefaults.buttonColors(containerColor = Color.Red.copy(alpha = 0.8f)),
                shape = RoundedCornerShape(50)
            ) {
                Text("TEST NOW ⚡", fontSize = 12.sp, fontWeight = FontWeight.Bold, color = Color.White)
            }
        }
    }
}

@Composable
private fun GreenTimeSlotCard(label: String, timeText: String, onClick: () -> Unit) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .padding(bottom = 12.dp)
            .shadow(3.dp, RoundedCornerShape(14.dp))
            .clip(RoundedCornerShape(14.dp))
            .background(Color.White)
            .border(1.dp, GreenBorder, RoundedCornerShape(14.dp))
            .padding(horizontal = 16.dp, vertical = 14.dp)
    ) {
        Row(modifier = Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.SpaceBetween) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Box(modifier = Modifier.size(44.dp).clip(CircleShape).background(Brush.radialGradient(listOf(GreenAccent, GreenMid))), contentAlignment = Alignment.Center) {
                    Text(label, fontSize = 18.sp, fontWeight = FontWeight.ExtraBold, color = WhiteText)
                }
                Spacer(modifier = Modifier.width(14.dp))
                Column {
                    Text("Slot $label", fontSize = 11.sp, color = SubText)
                    Text(timeText, fontSize = 24.sp, fontWeight = FontWeight.ExtraBold, color = GreenTextDark)
                }
            }
            Box(modifier = Modifier.clip(RoundedCornerShape(50)).background(GreenPale).border(1.dp, GreenBorder, RoundedCornerShape(50))) {
                Button(onClick = onClick, colors = ButtonDefaults.buttonColors(containerColor = Color.Transparent, contentColor = GreenTextMid), modifier = Modifier.height(36.dp)) {
                    Text("Set Time", fontSize = 12.sp, fontWeight = FontWeight.Bold)
                }
            }
        }
    }
}
