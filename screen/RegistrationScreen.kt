package com.example.nimmaguru.screens

import android.widget.Toast
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.nimmaguru.R
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.database.FirebaseDatabase

@Composable
fun RegisterScreen(navController: NavController) {

    var name by remember { mutableStateOf("") }
    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }

    val role = navController.previousBackStackEntry
        ?.savedStateHandle
        ?.get<String>("role") ?: "Student"

    val context = LocalContext.current

    val auth = FirebaseAuth.getInstance()
    val db = FirebaseDatabase.getInstance().reference

    Box(modifier = Modifier.fillMaxSize()) {

        Image(
            painter = painterResource(id = R.drawable.register_bg),
            contentDescription = null,
            modifier = Modifier.fillMaxSize(),
            contentScale = ContentScale.Crop
        )

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(20.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {

            Text(
                text = "Create Account",
                style = MaterialTheme.typography.headlineLarge,
                color = Color.Black
            )

            Spacer(modifier = Modifier.height(20.dp))

            // NAME
            OutlinedTextField(
                value = name,
                onValueChange = { name = it },
                label = { Text("Full Name") },
                modifier = Modifier.fillMaxWidth(),
                textStyle = LocalTextStyle.current.copy(color = Color.Black),
                colors = OutlinedTextFieldDefaults.colors(
                    focusedTextColor = Color.Black,
                    unfocusedTextColor = Color.Black,
                    cursorColor = Color.Black
                )
            )

            Spacer(modifier = Modifier.height(10.dp))

            // EMAIL
            OutlinedTextField(
                value = email,
                onValueChange = { email = it },
                label = { Text("Email") },
                modifier = Modifier.fillMaxWidth(),
                textStyle = LocalTextStyle.current.copy(color = Color.Black),
                colors = OutlinedTextFieldDefaults.colors(
                    focusedTextColor = Color.Black,
                    unfocusedTextColor = Color.Black,
                    cursorColor = Color.Black
                )
            )

            Spacer(modifier = Modifier.height(10.dp))

            // PASSWORD
            OutlinedTextField(
                value = password,
                onValueChange = { password = it },
                label = { Text("Password") },
                modifier = Modifier.fillMaxWidth(),
                textStyle = LocalTextStyle.current.copy(color = Color.Black),
                colors = OutlinedTextFieldDefaults.colors(
                    focusedTextColor = Color.Black,
                    unfocusedTextColor = Color.Black,
                    cursorColor = Color.Black
                )
            )

            Spacer(modifier = Modifier.height(10.dp))

            Text(
                text = "Role: $role",
                color = Color.Black
            )

            Spacer(modifier = Modifier.height(20.dp))

            Button(
                modifier = Modifier.fillMaxWidth(),
                onClick = {

                    val emailPattern =
                        Regex("^[a-z][A-Za-z0-9._%+-]*@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$")

                    if (name.isBlank() || email.isBlank() || password.isBlank()) {

                        Toast.makeText(
                            context,
                            "Fill all fields",
                            Toast.LENGTH_SHORT
                        ).show()

                    } else if (!emailPattern.matches(email.trim())) {

                        Toast.makeText(
                            context,
                            "Invalid Email! Email must start with small letter",
                            Toast.LENGTH_LONG
                        ).show()

                    } else if (password.length < 8) {

                        Toast.makeText(
                            context,
                            "Password must contain minimum 8 characters",
                            Toast.LENGTH_LONG
                        ).show()

                    } else {

                        auth.createUserWithEmailAndPassword(
                            email.trim(),
                            password.trim()
                        ).addOnCompleteListener { task ->

                            if (task.isSuccessful) {

                                val uid = auth.currentUser?.uid ?: ""

                                val userMap = mapOf(
                                    "name" to name,
                                    "email" to email,
                                    "role" to role
                                )

                                db.child("Users")
                                    .child(uid)
                                    .setValue(userMap)

                                Toast.makeText(
                                    context,
                                    "Registration Successful",
                                    Toast.LENGTH_LONG
                                ).show()

                                val destination =
                                    if (role == "Student")
                                        "student_dashboard"
                                    else
                                        "teacher_dashboard"

                                navController.navigate(destination) {
                                    popUpTo("register") { inclusive = true }
                                }

                            } else {

                                Toast.makeText(
                                    context,
                                    task.exception?.message,
                                    Toast.LENGTH_LONG
                                ).show()
                            }
                        }
                    }
                }
            ) {
                Text("Register")
            }
        }
    }
}