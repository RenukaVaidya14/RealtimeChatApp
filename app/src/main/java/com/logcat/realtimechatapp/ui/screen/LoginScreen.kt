package com.logcat.realtimechatapp.ui.screen

import android.widget.Toast
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.FirebaseFirestore
@Composable
fun LoginScreen(
    onRegisterClick: () -> Unit,


    onLoginSuccess: () -> Unit
) {

    val context = LocalContext.current
    val auth = FirebaseAuth.getInstance()

    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(20.dp),
        verticalArrangement = Arrangement.Center
    ) {

        Text(
            text = "Login",
            style = MaterialTheme.typography.headlineMedium
        )

        Spacer(modifier = Modifier.height(20.dp))

        OutlinedTextField(
            value = email,
            onValueChange = { email = it },
            label = { Text("Email") },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(12.dp))

        OutlinedTextField(
            value = password,
            onValueChange = { password = it },
            label = { Text("Password") },
            visualTransformation = PasswordVisualTransformation(),
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(20.dp))

        Button(
            onClick = {

                when {
                    email.isBlank() -> {
                        Toast.makeText(
                            context,
                            "Enter Email",
                            Toast.LENGTH_SHORT
                        ).show()
                    }

                    password.isBlank() -> {
                        Toast.makeText(
                            context,
                            "Enter Password",
                            Toast.LENGTH_SHORT
                        ).show()
                    }

                    else -> {

                        auth.signInWithEmailAndPassword(
                            email.trim(),
                            password.trim()
                        )
                            .addOnSuccessListener {

                                FirebaseFirestore.getInstance()
                                    .collection("users")
                                    .document(auth.currentUser!!.uid)
                                    .update(
                                        mapOf(
                                            "isOnline" to true
                                        )
                                    )

                                Toast.makeText(
                                    context,
                                    "Login Successful",
                                    Toast.LENGTH_SHORT
                                ).show()

                                onLoginSuccess()
                            }
                            .addOnFailureListener {

                                Toast.makeText(
                                    context,
                                    it.message ?: "Login Failed",
                                    Toast.LENGTH_LONG
                                ).show()
                            }
                    }
                }
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Login")
        }

        Spacer(modifier = Modifier.height(10.dp))

        TextButton(
            onClick = onRegisterClick
        ) {
            Text(
                "Don't have an account? Register"
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
fun LoginScreenPreview() {
    MaterialTheme {
        LoginScreen(
            onRegisterClick = {},
            onLoginSuccess = {}
        )
    }
}