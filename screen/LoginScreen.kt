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
fun LoginScreen(navController: NavController) {

    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var selectedRole by remember { mutableStateOf("Student") }

    val context = LocalContext.current
    val auth = FirebaseAuth.getInstance()

    Box(modifier = Modifier.fillMaxSize()) {

        Image(
            painter = painterResource(id = R.drawable.login_bg),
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
                text = "Nimma Guru Login",
                style = MaterialTheme.typography.headlineLarge,
                color = Color.Black
            )

            Spacer(modifier = Modifier.height(20.dp))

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

            Spacer(modifier = Modifier.height(12.dp))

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

            Spacer(modifier = Modifier.height(20.dp))

            Text("Select Role", color = Color.Black)

            Row {

                Button(onClick = { selectedRole = "Student" }) {
                    Text("Student")
                }

                Spacer(modifier = Modifier.width(12.dp))

                Button(onClick = { selectedRole = "Teacher" }) {
                    Text("Teacher")
                }
            }

            Spacer(modifier = Modifier.height(10.dp))

            Text("Selected Role: $selectedRole", color = Color.Black)

            Spacer(modifier = Modifier.height(20.dp))

            Button(
                modifier = Modifier.fillMaxWidth(),
                onClick = {

                    if (email.isBlank() || password.isBlank()) {
                        Toast.makeText(context, "Enter Email & Password", Toast.LENGTH_SHORT).show()
                        return@Button
                    }

                    auth.signInWithEmailAndPassword(email.trim(), password.trim())
                        .addOnCompleteListener { task ->

                            if (task.isSuccessful) {

                                val uid = auth.currentUser?.uid ?: ""

                                FirebaseDatabase.getInstance()
                                    .reference
                                    .child("Users")
                                    .child(uid)
                                    .child("role")
                                    .get()
                                    .addOnSuccessListener { snapshot ->

                                        val role = snapshot.value.toString()

                                        if (role == selectedRole) {

                                            val destination =
                                                if (role == "Student") "student_dashboard"
                                                else "teacher_dashboard"

                                            navController.navigate(destination) {
                                                popUpTo("login") { inclusive = true }
                                            }

                                        } else {
                                            Toast.makeText(
                                                context,
                                                "Wrong Role Selected",
                                                Toast.LENGTH_SHORT
                                            ).show()
                                        }
                                    }

                            } else {
                                Toast.makeText(
                                    context,
                                    task.exception?.message,
                                    Toast.LENGTH_SHORT
                                ).show()
                            }
                        }
                }
            ) {
                Text("Login")
            }

            TextButton(onClick = {
                navController.navigate("register")
            }) {
                Text("Create New Account", color = Color.Black)
            }
        }
    }
}