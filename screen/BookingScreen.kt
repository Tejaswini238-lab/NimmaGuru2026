package com.example.nimmaguru.screens

import android.widget.Toast
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.nimmaguru.model.Booking
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.database.FirebaseDatabase

@Composable
fun BookingScreen(
    navController: NavController,
    teacher: String,
    location: String,
    course: String,
    teacherEmail: String
) {

    var date by remember { mutableStateOf("") }
    var time by remember { mutableStateOf("") }
    var loading by remember { mutableStateOf(false) }

    val context = LocalContext.current
    val auth = FirebaseAuth.getInstance()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {

        Text(
            text = "Book Your Class",
            style = MaterialTheme.typography.headlineLarge
        )

        Spacer(modifier = Modifier.height(20.dp))

        Text("Teacher: $teacher")
        Text("Course: $course")
        Text("Location: $location")

        Spacer(modifier = Modifier.height(20.dp))

        OutlinedTextField(
            value = date,
            onValueChange = { date = it },
            label = { Text("Date (DD/MM/YYYY)") },
            modifier = Modifier.fillMaxWidth(),
            textStyle = LocalTextStyle.current.copy(color = Color.Black),
            colors = OutlinedTextFieldDefaults.colors(
                focusedTextColor = Color.Black,
                unfocusedTextColor = Color.Black,
                cursorColor = Color.Black
            )
        )

        Spacer(modifier = Modifier.height(10.dp))

        OutlinedTextField(
            value = time,
            onValueChange = { time = it },
            label = { Text("Time (e.g. 10:00 AM)") },
            modifier = Modifier.fillMaxWidth(),
            textStyle = LocalTextStyle.current.copy(color = Color.Black),
            colors = OutlinedTextFieldDefaults.colors(
                focusedTextColor = Color.Black,
                unfocusedTextColor = Color.Black,
                cursorColor = Color.Black
            )
        )

        Spacer(modifier = Modifier.height(20.dp))

        Button(
            modifier = Modifier.fillMaxWidth(),
            enabled = !loading,
            onClick = {

                if (date.isBlank() || time.isBlank()) {
                    Toast.makeText(context, "Please enter date and time", Toast.LENGTH_SHORT).show()
                    return@Button
                }

                val studentEmail = auth.currentUser?.email

                if (studentEmail == null) {
                    Toast.makeText(context, "User not logged in", Toast.LENGTH_SHORT).show()
                    return@Button
                }

                loading = true

                val bookingId = FirebaseDatabase.getInstance()
                    .getReference("Bookings")
                    .push()
                    .key ?: ""

                val booking = Booking(
                    bookingId = bookingId,
                    studentName = auth.currentUser?.displayName ?: "Student",
                    studentEmail = studentEmail.trim().lowercase(),
                    teacher = teacher,
                    teacherEmail = teacherEmail.trim().lowercase(),
                    course = course,
                    location = location,
                    date = date.trim(),
                    time = time.trim(),
                    status = "Pending"
                )

                FirebaseDatabase.getInstance()
                    .getReference("Bookings")
                    .child(bookingId)
                    .setValue(booking)
                    .addOnSuccessListener {

                        loading = false

                        Toast.makeText(
                            context,
                            "Booking Successful",
                            Toast.LENGTH_SHORT
                        ).show()

                        navController.navigate("student_dashboard") {
                            popUpTo("student_dashboard") { inclusive = true }
                        }
                    }
                    .addOnFailureListener {

                        loading = false

                        Toast.makeText(
                            context,
                            "Booking Failed",
                            Toast.LENGTH_SHORT
                        ).show()
                    }
            }
        ) {

            if (loading) {

                CircularProgressIndicator(
                    modifier = Modifier.size(18.dp),
                    color = Color.White
                )

            } else {

                Text(
                    text = "Confirm Booking",
                    color = Color.White
                )
            }
        }
    }
}