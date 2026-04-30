//package com.example.medikart_v1
//
//import android.util.Log
//import androidx.compose.foundation.Image
//import androidx.compose.foundation.background
//import androidx.compose.foundation.clickable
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
//import androidx.compose.material.icons.Icons
//import androidx.compose.material.icons.filled.Home
//import androidx.compose.material.icons.filled.Person
//import androidx.compose.material3.Card
//import androidx.compose.material3.CardDefaults
//import androidx.compose.material3.CircularProgressIndicator
//import androidx.compose.material3.ElevatedCard
//import androidx.compose.material3.Icon
//import androidx.compose.material3.IconButton
//import androidx.compose.material3.MaterialTheme
//import androidx.compose.material3.Text
//import androidx.compose.runtime.Composable
//import androidx.compose.runtime.LaunchedEffect
//import androidx.compose.runtime.getValue
//import androidx.compose.runtime.mutableStateOf
//import androidx.compose.runtime.remember
//import androidx.compose.runtime.setValue
//import androidx.compose.ui.Alignment
//import androidx.compose.ui.Modifier
//import androidx.compose.ui.graphics.Color
//import androidx.compose.ui.layout.ContentScale
//import androidx.compose.ui.layout.ModifierLocalBeyondBoundsLayout
//import androidx.compose.ui.modifier.modifierLocalConsumer
//import androidx.compose.ui.res.painterResource
//import androidx.compose.ui.text.font.FontWeight
//import androidx.compose.ui.unit.dp
//import androidx.compose.ui.unit.sp
//import com.google.firebase.auth.FirebaseAuth
//import com.google.firebase.firestore.FirebaseFirestore
//
//@Composable
//fun Home(
//    onSettings: () -> Unit,
//    onAiDoctor: () -> Unit,
//    onMedSyncBox: () -> Unit,
//    onAyurRasoi: () -> Unit,
//    onMediKart: () -> Unit,
//    onCalorieMeter: () -> Unit
//) {
//    var user by remember { mutableStateOf<User?>(null) }
//    var isLoading by remember { mutableStateOf(true) }
//
//    val auth: FirebaseAuth = FirebaseAuth.getInstance()
//    val firestore: FirebaseFirestore = FirebaseFirestore.getInstance()
//
//    LaunchedEffect(key1 = Unit) {
//        val currentUser = auth.currentUser
//        if (currentUser != null) {
//            firestore.collection("users").document(currentUser.uid).get()
//                .addOnSuccessListener { document ->
//                    if (document != null && document.exists()) {
//                        user = document.toObject(User::class.java)
//                        Log.d("FIRESTORE", "Successfully fetched user data: ${user?.firstName}")
//                    } else {
//                        Log.d("FIRESTORE", "No such document")
//                    }
//                    isLoading = false
//                }
//                .addOnFailureListener { exception ->
//                    Log.d("FIRESTORE", "get failed with ", exception)
//                    isLoading = false
//                }
//        } else {
//            isLoading = false
//            Log.d("AUTH", "No authenticated user found.")
//        }
//    }
//
//    //box for background
//    Box(
//        modifier = Modifier.fillMaxSize().background(Color(0xFF43962a))
//    ){
//        Column(
//            verticalArrangement = Arrangement.Top,
//            horizontalAlignment = Alignment.CenterHorizontally,
//            modifier = Modifier
//                .fillMaxSize()
//                .padding(16.dp)
//        ) {
//            ElevatedCard(
//                modifier = Modifier.fillMaxWidth(),
//                elevation = CardDefaults.elevatedCardElevation(
//                    defaultElevation = 8.dp,
//                    pressedElevation = 2.dp
//                ),
//                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant)
//            ) {
//                Row(
//                    modifier = Modifier
//                        .fillMaxWidth()
//                        .padding(16.dp),
//                    verticalAlignment = Alignment.CenterVertically
//                ) {
//                    if (isLoading) {
//                        CircularProgressIndicator()
//                    } else {
//                        Text(
//                            text = "Hi, ${user?.firstName ?: "User"}",
//                            fontSize = 28.sp
//                        )
//                        Spacer(modifier = Modifier.weight(1f))
//                        IconButton(
//                            onClick = {
//                                onSettings()
//                            }
//                        ){
//                            Icon(
//                                imageVector = Icons.Default.Person,
//                                contentDescription = "person",
//                                modifier = Modifier.size(50.dp)
//                            )
//                        }
//                    }
//                }
//            }
//
//            Image(
//                painter = painterResource(id = R.drawable.logo99),
//                contentDescription = null,
//                contentScale = ContentScale.Crop,
//                modifier = Modifier.size(200.dp)
//            )
//
//            Column(
//                modifier = Modifier.fillMaxSize(),
//                horizontalAlignment = Alignment.CenterHorizontally,
//                verticalArrangement = Arrangement.Top
//            ) {
////                Spacer(modifier = Modifier.height(70.dp))
//                Card(
//                    modifier = Modifier
//                        .height(60.dp)
//                        .clickable(
//                            onClick = {
//                                onAiDoctor()
//                            }
//                        ),
//                    colors = CardDefaults.cardColors(containerColor = Color.White)
//                ) {
//                    Image(
//                        painter = painterResource(id = R.drawable.ai_doc),
//                        contentDescription = null,
//                        modifier = Modifier.clickable(onClick = {
//                            onAiDoctor()
//                        })
//                            .height(60.dp)
//                            .fillMaxWidth()
//                    )
//                }
//
//                Spacer(modifier = Modifier.height(46.dp))
//
//
//                Card(
//                    modifier = Modifier
//                        .height(60.dp)
//                        .clickable(
//                            onClick = {
//                                onMedSyncBox()
//                            }
//                        ),
//                    colors = CardDefaults.cardColors(containerColor = Color.White)
//                ) {
//                    Image(
//                        painter = painterResource(id = R.drawable.medsyncbox),
//                        contentDescription = null,
//                        modifier = Modifier
//                            .clickable(onClick = { onMedSyncBox()})
//                            .height(60.dp)
//                            .fillMaxWidth()
//                    )
//                }
//
//                Spacer(modifier = Modifier.height(46.dp))
//
//
//                Card(
//                    modifier = Modifier
//                        .height(60.dp)
//                        .clickable(
//                            onClick = {
//                                onMediKart()
//                            }
//                        ),
//                    colors = CardDefaults.cardColors(containerColor = Color.White)
//                ) {
//                    Image(
//                        painter = painterResource(id = R.drawable.nirogikart),
//                        contentDescription = null,
//                        modifier = Modifier.clickable(onClick = {
//                            onMediKart()
//                        })
//                            .height(60.dp)
//                            .fillMaxWidth()
//                    )
//                }
//
//                Spacer(modifier = Modifier.height(46.dp))
//
//
//                Card(
//                    modifier = Modifier
//                        .height(60.dp)
//                        .clickable(
//                            onClick = {
//                                onMediKart()
//                            }
//                        ),
//                    colors = CardDefaults.cardColors(containerColor = Color.White)
//                ) {
//                    Image(
//                        painter = painterResource(id = R.drawable.caloriemeter),
//                        contentDescription = null,
//                        modifier = Modifier.clickable(onClick = {
//                            onCalorieMeter()
//                        })
//                            .height(60.dp)
//                            .fillMaxWidth()
//                    )
//                }
//
//                Spacer(modifier = Modifier.height(46.dp))
//
//
//                Card(
//                    modifier = Modifier
//                        .height(60.dp)
//                        .clickable(
//                            onClick = {
//                                onMediKart()
//                            }
//                        ),
//                    colors = CardDefaults.cardColors(containerColor = Color.White)
//                ) {
//                    Image(
//                        painter = painterResource(id = R.drawable.ayurrasoi),
//                        contentDescription = null,
//                        modifier = Modifier.clickable(onClick = {
//                            onAyurRasoi()
//                        })
//                            .height(60.dp)
//                            .fillMaxWidth()
//                    )
//                }
//            }
//        }
//    }
//}

package com.example.medikart_v1

import android.util.Log
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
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
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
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
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.FirebaseFirestore

private val GreenPrimary  = Color(0xFF2E7D32)
private val AccentLime    = Color(0xFFAED581)
private val TextOnGreen   = Color(0xFFFFFFFF)

private val HeroGradient = Brush.verticalGradient(
    colors = listOf(Color(0xFF43A047), Color(0xFF1B5E20))
)
private val PageGradient = Brush.verticalGradient(
    colors = listOf(Color(0xFFF1F8E9), Color(0xFFDCEDC8))
)
private val HeaderGradient = Brush.verticalGradient(
    colors = listOf(Color(0xFF1B5E20), Color(0xFF2E7D32))  // darker top → slightly lighter — more depth
)

@Composable
fun Home(
    onSettings: () -> Unit,
    onAiDoctor: () -> Unit,
    onMedSyncBox: () -> Unit,
    onAyurRasoi: () -> Unit,
    onMediKart: () -> Unit,
    onCalorieMeter: () -> Unit
) {
    var user by remember { mutableStateOf<User?>(null) }
    var isLoading by remember { mutableStateOf(true) }

    val auth: FirebaseAuth = FirebaseAuth.getInstance()
    val firestore: FirebaseFirestore = FirebaseFirestore.getInstance()

    LaunchedEffect(key1 = Unit) {
        val currentUser = auth.currentUser
        if (currentUser != null) {
            firestore.collection("users").document(currentUser.uid).get()
                .addOnSuccessListener { document ->
                    if (document != null && document.exists()) {
                        user = document.toObject(User::class.java)
                        Log.d("FIRESTORE", "Successfully fetched user data: ${user?.firstName}")
                    } else {
                        Log.d("FIRESTORE", "No such document")
                    }
                    isLoading = false
                }
                .addOnFailureListener { exception ->
                    Log.d("FIRESTORE", "get failed with ", exception)
                    isLoading = false
                }
        } else {
            isLoading = false
            Log.d("AUTH", "No authenticated user found.")
        }
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(PageGradient)
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState()),
            verticalArrangement = Arrangement.Top,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {

            Spacer(modifier = Modifier.height(24.dp))

            // ── Top header bar ────────────────────────────────────
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp)
                    .shadow(
                        elevation = 8.dp,
                        shape = RoundedCornerShape(24.dp),
                        ambientColor = Color(0xFF1B5E20).copy(alpha = 0.4f),
                        spotColor   = Color(0xFF1B5E20).copy(alpha = 0.4f)
                    )
                    .clip(RoundedCornerShape(24.dp))
                    .background(HeaderGradient)
                    .padding(horizontal = 22.dp, vertical = 20.dp)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        // Logo — brighter ring so it pops
                        Box(
                            modifier = Modifier
                                .size(58.dp)
                                .clip(CircleShape)
                                .background(Color.White.copy(alpha = 0.35f)),  // was 0.2f
                            contentAlignment = Alignment.Center
                        ) {
                            Image(
                                painter = painterResource(id = R.drawable.logo99),
                                contentDescription = null,
                                contentScale = ContentScale.Crop,
                                modifier = Modifier
                                    .size(50.dp)
                                    .clip(CircleShape)
                            )
                        }
                        Spacer(modifier = Modifier.width(14.dp))
                        if (isLoading) {
                            CircularProgressIndicator(
                                color = TextOnGreen,
                                modifier = Modifier.size(24.dp),
                                strokeWidth = 2.dp
                            )
                        } else {
                            Column {
                                Text(
                                    text = "Welcome back,",
                                    fontSize = 15.sp,
                                    color = AccentLime,
                                    fontWeight = FontWeight.Normal
                                )
                                Text(
                                    text = user?.firstName ?: "User",
                                    fontSize = 28.sp,
                                    color = TextOnGreen,
                                    fontWeight = FontWeight.Bold
                                )
                            }
                        }
                    }

                    // Profile button — brighter ring + white tint bg
                    Box(
                        modifier = Modifier
                            .size(52.dp)
                            .clip(CircleShape)
                            .background(Color.White.copy(alpha = 0.30f))  // was 0.2f
                            .clickable { onSettings() },
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(
                            imageVector = Icons.Default.Person,
                            contentDescription = "profile",
                            tint = TextOnGreen,
                            modifier = Modifier.size(30.dp)
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(22.dp))

            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {

                // ── Spotlight label ───────────────────────────────
                Row(modifier = Modifier.fillMaxWidth()) {
                    Text(
                        text = "✦  Schedule Your Medicines Here",
                        fontSize = 18.sp,
                        fontWeight = FontWeight.Bold,
                        color = GreenPrimary,
                        letterSpacing = 1.sp
                    )
                }

                Spacer(modifier = Modifier.height(10.dp))

                // ── MedSyncBox hero card ──────────────────────────
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .shadow(
                            elevation = 10.dp,
                            shape = RoundedCornerShape(24.dp),
                            ambientColor = GreenPrimary.copy(alpha = 0.25f),
                            spotColor = GreenPrimary.copy(alpha = 0.35f)
                        )
                        .clip(RoundedCornerShape(24.dp))
                        .background(HeroGradient)
                        .clickable { onMedSyncBox() }
                        .padding(22.dp)
                ) {
                    Column {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            verticalAlignment = Alignment.Top,
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Column(modifier = Modifier.weight(1f)) {
                                Box(
                                    modifier = Modifier
                                        .clip(RoundedCornerShape(20.dp))
                                        .background(Color.White.copy(alpha = 0.2f))
                                        .padding(horizontal = 12.dp, vertical = 5.dp)
                                ) {
                                    Text(
                                        text = "★  Hero Service",
                                        fontSize = 13.sp,
                                        color = TextOnGreen,
                                        fontWeight = FontWeight.Bold
                                    )
                                }

                                Spacer(modifier = Modifier.height(14.dp))

                                Text(
                                    text = "MedSync Box",
                                    fontSize = 28.sp,
                                    color = Color.White,
                                    fontWeight = FontWeight.ExtraBold,
                                    lineHeight = 26.sp
                                )

                                Spacer(modifier = Modifier.height(8.dp))

                                Text(
                                    text = "Schedules, reminders & prescriptions — all in one hub.",
                                    fontSize = 18.sp,
                                    color = Color.White.copy(alpha = 0.80f),
                                    lineHeight = 19.sp
                                )
                            }

                            Spacer(modifier = Modifier.width(12.dp))

                            Image(
                                painter = painterResource(id = R.drawable.temp0),
                                contentDescription = "MedSyncBox",
                                contentScale = ContentScale.Fit,
                                modifier = Modifier.size(170.dp)
                            )
                        }

                        Spacer(modifier = Modifier.height(20.dp))

                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .clip(RoundedCornerShape(14.dp))
                                .background(Color.White)
                                .padding(vertical = 10.dp),
                            contentAlignment = Alignment.Center
                        ) {
                            Text(
                                text = "Open MedSyncBox  →",
                                color = GreenPrimary,
                                fontSize = 20.sp,
                                fontWeight = FontWeight.Bold
                            )
                        }
                    }
                }

                Spacer(modifier = Modifier.height(26.dp))

                // ── All Features label ────────────────────────────
                Row(modifier = Modifier.fillMaxWidth()) {
                    Text(
                        text = "All Features",
                        fontSize = 16.sp,
                        fontWeight = FontWeight.Bold,
                        color = GreenPrimary,
                        letterSpacing = 1.sp
                    )
                }

                Spacer(modifier = Modifier.height(12.dp))

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    FeatureTile(
                        imageRes = R.drawable.hb6769,
                        modifier = Modifier.weight(1f),
                        onClick = onAiDoctor
                    )
                    FeatureTile(
                        imageRes = R.drawable.shlokifinal,
                        modifier = Modifier.weight(1f),
                        onClick = onMediKart
                    )
                }

                Spacer(modifier = Modifier.height(12.dp))

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    FeatureTile(
                        imageRes = R.drawable.temp3,
                        modifier = Modifier.weight(1f),
                        onClick = onCalorieMeter
                    )
                    FeatureTile(
                        imageRes = R.drawable.ayur_rasoi_img,
                        modifier = Modifier.weight(1f),
                        onClick = onAyurRasoi
                    )
                }

                Spacer(modifier = Modifier.height(32.dp))
            }
        }
    }
}

@Composable
private fun FeatureTile(
    imageRes: Int,
    modifier: Modifier = Modifier,
    onClick: () -> Unit
) {
    Column(
        modifier = modifier
            .shadow(
                elevation = 4.dp,
                shape = RoundedCornerShape(18.dp),
                ambientColor = Color(0xFF2E7D32).copy(alpha = 0.12f),
                spotColor = Color(0xFF2E7D32).copy(alpha = 0.12f)
            )
            .clip(RoundedCornerShape(18.dp))
            .background(Color.White)
            .clickable { onClick() }
            .padding(14.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(130.dp)
                .clip(RoundedCornerShape(12.dp))
                .background(Color(0xFFF1F8E9)),
            contentAlignment = Alignment.Center
        ) {
            Image(
                painter = painterResource(id = imageRes),
                contentDescription = "stuff",
                contentScale = ContentScale.Fit,
                modifier = Modifier
                    .fillMaxSize()
                    .padding(horizontal = 8.dp)
            )
        }
        Spacer(modifier = Modifier.height(10.dp))
    }
}