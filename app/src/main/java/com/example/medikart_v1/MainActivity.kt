package com.example.medikart_v1

import android.os.Bundle
import android.util.Log
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.ClickableText
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.unit.TextUnit
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.FirebaseUser
import com.google.firebase.firestore.FirebaseFirestore
import io.ktor.client.*
import io.ktor.client.engine.cio.*
import io.ktor.client.request.*
import io.ktor.client.call.body
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import org.oremif.deepseek.api.chat
import org.oremif.deepseek.client.DeepSeekClient
import org.oremif.deepseek.models.chatCompletionParams

private const val DEEPSEEK_API_KEY = "sk-9fccf59539d9491a9118818f1bbdc4f8"

class MainActivity : ComponentActivity() {

    private val deepSeekClient by lazy { DeepSeekClient(DEEPSEEK_API_KEY) }
    private val httpClient by lazy { HttpClient(CIO) }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            var currentScreen by remember { mutableStateOf("SignIn") }

            LaunchedEffect(Unit) {
                if (FirebaseAuth.getInstance().currentUser != null) {
                    currentScreen = "Home"
                }
            }

            when (currentScreen) {
                // ✅ FIX: Pass the required lambda functions
                "SignIn" -> SignInScreen(
                    onSignUpClicked = { currentScreen = "SignUp" },
                    onSignInSuccess = { currentScreen = "Home" }
                )
                // ✅ FIX: Pass the required lambda functions
                "SignUp" -> SignUpScreen(
                    onSignUpSuccess = { currentScreen = "SignIn" },
                    onGoToSignIn = { currentScreen = "SignIn" }
                )
                "Home" -> Home(
                    onSettings = { currentScreen = "Settings" },
                    onAiDoctor = { currentScreen = "AiDoctor" },
                    onAyurRasoi = { currentScreen = "AyurRasoi" },
                    onMediKart = { currentScreen = "MediKart" },
                    onCalorieMeter = { currentScreen = "CalorieMeter" },
                    onMedSyncBox = { currentScreen = "MedSyncBox" }
                )
                "AiDoctor" -> AiDoctorScreen(client = deepSeekClient, onBack = { currentScreen = "Home" })
                "MedSyncBox" -> MedSyncBoxScreen(httpClient = httpClient, onBack = { currentScreen = "Home" })
                "CalorieMeter" -> CalorieMeterScreen(client = deepSeekClient,onBack = { currentScreen = "Home" })
                "AyurRasoi" -> AyurRasoiScreen(onBack = { currentScreen = "Home" })
                "Settings" -> SettingsScreen(
                    onBack = { currentScreen = "Home" },
                    onSignOut = {
                        FirebaseAuth.getInstance().signOut()
                        currentScreen = "SignIn"
                    },
                    onAddProfilePictureClicked = { }
                )
                // ✅ FIX: Call the main feature composable which handles its own internal navigation
                "MediKart" -> MediKartFeature(
                    onBack = { currentScreen = "Home" }
                )
                // ✅ FIX: Pass the required lambda functions
                else -> SignInScreen(
                    onSignUpClicked = { currentScreen = "SignUp" },
                    onSignInSuccess = { currentScreen = "Home" }
                )
            }
        }
    }

    override fun onDestroy() {
        super.onDestroy()
        deepSeekClient.close()
        httpClient.close()
    }
}

// --- All of your other composable functions (Home, SignInScreen, etc.) should be in this file ---
// --- I have omitted them for brevity, but they are required for the app to compile. ---
