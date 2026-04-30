package com.example.medikart_v1

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.*
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import com.google.firebase.auth.FirebaseAuth
import io.ktor.client.*
import io.ktor.client.engine.cio.*
import org.oremif.deepseek.client.DeepSeekClient
private const val DEEPSEEK_API_KEY = "sk-9fccf59539d9491a9118818f1bbdc4f8"
//private const val DEEPSEEK_API_KEY = "sk-21775db52aac45619d2e598cc00a681f"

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
                "SignIn" -> SignInScreen(
                    onSignUpClicked = { currentScreen = "SignUp" },
                    onSignInSuccess = { currentScreen = "Home" }
                )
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
//                "AiDoctor" -> AiDoctorScreen(client = deepSeekClient, onBack = { currentScreen = "Home" })
                "AiDoctor" -> AiDoctorScreen(onBack = { currentScreen = "Home" })
                "MedSyncBox" -> MedSyncBoxScreen(httpClient = httpClient, onBack = { currentScreen = "Home" })
                "CalorieMeter" -> CalorieMeterScreen(onBack = { currentScreen = "Home" })
//                "CalorieMeter" -> CalorieMeterScreenNew(onBack = { currentScreen = "Home" })
                "AyurRasoi" -> AyurRasoiScreen(onBack = { currentScreen = "Home" })
                "Settings" -> SettingsScreen(
                    onBack = { currentScreen = "Home" },
                    onSignOut = {
                        FirebaseAuth.getInstance().signOut()
                        currentScreen = "SignIn"
                    },
                    onAddProfilePictureClicked = { }
                )
                "MediKart" -> MediKartFeature(
                    onBack = { currentScreen = "Home" }
                )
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
