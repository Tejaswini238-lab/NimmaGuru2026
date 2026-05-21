package com.example.nimmaguru.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.example.nimmaguru.model.Booking
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.database.*

@Composable
fun TeacherBookingScreen(
    navController: androidx.navigation.NavController
) {

    val bookingList = remember { mutableStateListOf<Booking>() }

    val auth = FirebaseAuth.getInstance()

    // ✅ SAFE teacher email (important fix)
    val teacherEmail = auth.currentUser?.email?.trim()?.lowercase() ?: ""

    // 🔥 Update booking status
    fun updateStatus(bookingId: String, status: String) {
        FirebaseDatabase.getInstance()
            .getReference("Bookings")
            .child(bookingId)
            .child("status")
            .setValue(status)
    }

    // 🔥 REAL-TIME LISTENER
    LaunchedEffect(Unit) {

        FirebaseDatabase.getInstance()
            .getReference("Bookings")
            .addValueEventListener(object : ValueEventListener {

                override fun onDataChange(snapshot: DataSnapshot) {

                    bookingList.clear()

                    for (data in snapshot.children) {

                        val booking = data.getValue(Booking::class.java)

                        if (booking != null) {

                            val bookingTeacherEmail =
                                booking.teacherEmail.trim().lowercase()

                            // ✅ IMPORTANT FILTER FIX
                            if (bookingTeacherEmail == teacherEmail) {
                                bookingList.add(booking)
                            }
                        }
                    }
                }

                override fun onCancelled(error: DatabaseError) {}
            })
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {

        Text(
            text = "Booking Requests",
            style = MaterialTheme.typography.headlineLarge
        )

        Spacer(modifier = Modifier.height(20.dp))

        if (bookingList.isEmpty()) {

            Text(
                text = "No booking requests found",
                color = Color.Gray
            )

        } else {

            LazyColumn {

                items(bookingList) { booking ->

                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(bottom = 10.dp)
                    ) {

                        Column(
                            modifier = Modifier.padding(16.dp)
                        ) {

                            Text("Student: ${booking.studentEmail}")
                            Text("Course: ${booking.course}")
                            Text("Location: ${booking.location}")
                            Text("Date: ${booking.date}")
                            Text("Time: ${booking.time}")

                            Spacer(modifier = Modifier.height(8.dp))

                            // ✅ STATUS COLOR FIX
                            Text(
                                text = "Status: ${booking.status}",
                                color = when (booking.status) {
                                    "Accepted" -> Color(0xFF2E7D32)
                                    "Rejected" -> Color.Red
                                    else -> Color.Blue
                                }
                            )

                            Spacer(modifier = Modifier.height(10.dp))

                            Button(
                                onClick = {
                                    updateStatus(booking.bookingId, "Accepted")
                                },
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                Text("Accept")
                            }

                            Spacer(modifier = Modifier.height(5.dp))

                            OutlinedButton(
                                onClick = {
                                    updateStatus(booking.bookingId, "Rejected")
                                },
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                Text("Reject")
                            }
                        }
                    }
                }
            }
        }
    }
}