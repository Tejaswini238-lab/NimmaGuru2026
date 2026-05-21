package com.example.nimmaguru.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.nimmaguru.model.Booking
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.database.*

@Composable
fun StudentBookingsScreen(
    navController: NavController
) {

    val bookingList = remember { mutableStateListOf<Booking>() }
    val auth = FirebaseAuth.getInstance()

    val studentEmail =
        auth.currentUser?.email?.trim()?.lowercase() ?: ""

    DisposableEffect(Unit) {

        val dbRef = FirebaseDatabase.getInstance()
            .getReference("Bookings")

        val listener = object : ValueEventListener {

            override fun onDataChange(snapshot: DataSnapshot) {

                bookingList.clear()

                for (data in snapshot.children) {

                    val booking = data.getValue(Booking::class.java)

                    if (booking != null) {

                        if (booking.studentEmail.trim().lowercase() == studentEmail) {
                            bookingList.add(booking)
                        }
                    }
                }
            }

            override fun onCancelled(error: DatabaseError) {}
        }

        dbRef.addValueEventListener(listener)

        onDispose {
            dbRef.removeEventListener(listener) // ✅ IMPORTANT FIX
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {

        Text(
            text = "My Bookings",
            style = MaterialTheme.typography.headlineLarge
        )

        Spacer(modifier = Modifier.height(20.dp))

        if (bookingList.isEmpty()) {

            Text(
                text = "No bookings found",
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

                            Text("Teacher: ${booking.teacher}")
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
                                    else -> Color(0xFF1976D2)
                                }
                            )
                        }
                    }
                }
            }
        }
    }
}