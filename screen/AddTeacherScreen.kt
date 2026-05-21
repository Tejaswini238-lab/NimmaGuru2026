package com.example.nimmaguru.screens

import android.widget.Toast
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.nimmaguru.model.Teacher
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.database.FirebaseDatabase

@Composable
fun AddTeacherScreen(
    navController: NavController
) {

    val context = LocalContext.current
    val auth = FirebaseAuth.getInstance()

    var name by remember { mutableStateOf("") }
    var course by remember { mutableStateOf("") }
    var location by remember { mutableStateOf("") }
    var experience by remember { mutableStateOf("") }
    var fees by remember { mutableStateOf("") }

    var loading by remember { mutableStateOf(false) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(
                Brush.verticalGradient(
                    listOf(Color(0xFFE3F2FD), Color.White)
                )
            )
            .verticalScroll(rememberScrollState())
            .padding(16.dp)
    ) {

        Text(
            text = "Create Teacher Profile",
            style = MaterialTheme.typography.headlineLarge
        )

        Spacer(modifier = Modifier.height(20.dp))

        OutlinedTextField(
            value = name,
            onValueChange = { name = it },
            label = { Text("Name") },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(10.dp))

        OutlinedTextField(
            value = course,
            onValueChange = { course = it },
            label = { Text("Course") },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(10.dp))

        OutlinedTextField(
            value = location,
            onValueChange = { location = it },
            label = { Text("Location") },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(10.dp))

        OutlinedTextField(
            value = experience,
            onValueChange = { experience = it },
            label = { Text("Experience") },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(10.dp))

        OutlinedTextField(
            value = fees,
            onValueChange = { fees = it },
            label = { Text("Fees") },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(20.dp))

        Button(
            modifier = Modifier
                .fillMaxWidth()
                .height(55.dp),
            onClick = {

                // ✅ 1. Check user login
                val user = auth.currentUser
                if (user == null) {
                    Toast.makeText(context, "Please login again", Toast.LENGTH_LONG).show()
                    return@Button
                }

                val email = user.email
                if (email.isNullOrEmpty()) {
                    Toast.makeText(context, "Email not found", Toast.LENGTH_LONG).show()
                    return@Button
                }

                // ✅ 2. Validate fields
                if (name.isBlank() || course.isBlank() || location.isBlank()
                    || experience.isBlank() || fees.isBlank()
                ) {
                    Toast.makeText(context, "Fill all fields", Toast.LENGTH_LONG).show()
                    return@Button
                }

                loading = true

                // ✅ 3. Safe Firebase key
                val emailKey = email.trim().lowercase().replace(".", "_")

                val teacher = Teacher(
                    name = name.trim(),
                    email = email,
                    course = course.trim(),
                    location = location.trim(),
                    experience = experience.trim(),
                    fees = fees.trim()
                )

                // ✅ 4. Save to Firebase safely
                FirebaseDatabase.getInstance()
                    .getReference("Teachers")
                    .child(emailKey)
                    .setValue(teacher)
                    .addOnSuccessListener {

                        loading = false
                        Toast.makeText(context, "Profile Saved Successfully", Toast.LENGTH_LONG).show()

                        navController.popBackStack()
                    }
                    .addOnFailureListener { error ->

                        loading = false
                        Toast.makeText(context, "Failed: ${error.message}", Toast.LENGTH_LONG).show()
                    }
            }
        ) {

            if (loading) {
                CircularProgressIndicator(color = Color.White, modifier = Modifier.size(20.dp))
            } else {
                Text("Save Profile")
            }
        }
    }
}