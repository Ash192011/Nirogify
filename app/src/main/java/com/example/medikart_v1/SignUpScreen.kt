package com.example.medikart_v1

import android.util.Log
import android.widget.Toast
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.ClickableText
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.medikart_v1.User
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.FirebaseUser
import com.google.firebase.firestore.FirebaseFirestore


@Composable
fun SignUpScreen(
    onSignUpSuccess: () -> Unit,
    onGoToSignIn: () -> Unit
) {
    var firstName by remember { mutableStateOf("") }
    var lastName by remember { mutableStateOf("") }
    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }

    val auth: FirebaseAuth = FirebaseAuth.getInstance()
    val firestore: FirebaseFirestore = FirebaseFirestore.getInstance()
    val context = LocalContext.current

    Box(modifier = Modifier.fillMaxSize().background(MaterialTheme.colorScheme.background).padding(16.dp)) {
        Card(
            modifier = Modifier.fillMaxSize().clip(RoundedCornerShape(16.dp)),
            elevation = CardDefaults.cardElevation(),
            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant)
        ) {
            Column(
                modifier = Modifier.fillMaxSize().padding(16.dp),
                verticalArrangement = Arrangement.Center,
                horizontalAlignment = Alignment.CenterHorizontally,
            ) {
                Text("Create an Account", fontSize = 24.sp)
                Spacer(modifier = Modifier.height(20.dp))

                OutlinedTextField(value=firstName, onValueChange={firstName=it}, label={Text("First Name")}, singleLine=true, leadingIcon={Icon(Icons.Default.Person, "")})
                Spacer(modifier = Modifier.height(16.dp))
                OutlinedTextField(value=lastName, onValueChange={lastName=it}, label={Text("Last Name")}, singleLine=true, leadingIcon={Icon(Icons.Default.Person, "")})
                Spacer(modifier = Modifier.height(16.dp))
                OutlinedTextField(value=email, onValueChange={email=it}, label={Text("Email")}, singleLine=true, keyboardOptions=KeyboardOptions(keyboardType=KeyboardType.Email), leadingIcon={Icon(Icons.Default.Email, "")})
                Spacer(modifier = Modifier.height(16.dp))
                OutlinedTextField(value=password, onValueChange={password=it}, label={Text("Password")}, singleLine=true, keyboardOptions=KeyboardOptions(keyboardType=KeyboardType.Password), visualTransformation=PasswordVisualTransformation(), leadingIcon={Icon(Icons.Default.Lock, "")})
                Spacer(modifier = Modifier.height(24.dp))

                Button(onClick = {
                    if (email.isNotBlank() && password.isNotBlank() && firstName.isNotBlank() && lastName.isNotBlank()) {
                        auth.createUserWithEmailAndPassword(email.trim(), password.trim())
                            .addOnCompleteListener { task ->
                                if (task.isSuccessful) {
                                    val firebaseUser: FirebaseUser? = auth.currentUser
                                    if (firebaseUser != null) {
                                        val user = User(
                                            uid = firebaseUser.uid,
                                            firstName = firstName.trim(),
                                            lastName = lastName.trim(),
                                            email = email.trim()
                                        )
                                        firestore.collection("users").document(firebaseUser.uid)
                                            .set(user)
                                            .addOnSuccessListener {
                                                Log.d("FIRESTORE", "User data saved successfully")
                                                Toast.makeText(context, "Account created. Please sign in.", Toast.LENGTH_LONG).show()
                                                // Call the lambda to navigate
                                                onSignUpSuccess()
                                            }
                                            .addOnFailureListener { e ->
                                                Log.w("FIRESTORE", "Error saving user data", e)
                                                Toast.makeText(context, "Account created, but failed to save user data.", Toast.LENGTH_LONG).show()
                                            }
                                    }
                                } else {
                                    Log.w("AUTH", "createUserWithEmail:failure", task.exception)
                                    Toast.makeText(context, "Authentication failed: ${task.exception?.message}", Toast.LENGTH_LONG).show()
                                }
                            }
                    } else {
                        Toast.makeText(context, "Please fill all fields.", Toast.LENGTH_SHORT).show()
                    }
                }) {
                    Text("Sign Up")
                }
                Spacer(modifier = Modifier.height(16.dp))
                ClickableText(
                    text=buildAnnotatedString{withStyle(style=SpanStyle(color=Color.Blue,fontSize=16.sp)){append("Already have an account? Sign In")}},
                    // Call the lambda to navigate
                    onClick={ onGoToSignIn() }
                )
            }
        }
    }
}