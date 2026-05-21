package com.example.nimmaguru.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.School
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.nimmaguru.model.Teacher
import com.google.firebase.database.*

@Composable
fun TeacherListScreen(

    navController: NavController,

    course: String

) {

    var teacherList by remember {

        mutableStateOf<List<Teacher>>(emptyList())
    }

    var isLoading by remember {

        mutableStateOf(true)
    }

    LaunchedEffect(Unit) {

        FirebaseDatabase
            .getInstance()
            .reference
            .child("Teachers")
            .addValueEventListener(

                object : ValueEventListener {

                    override fun onDataChange(
                        snapshot: DataSnapshot
                    ) {

                        val list =
                            mutableListOf<Teacher>()

                        for (teacherSnap in snapshot.children) {

                            val teacher =
                                teacherSnap.getValue(
                                    Teacher::class.java
                                )

                            if (
                                teacher != null &&
                                teacher.course
                                    .trim()
                                    .equals(
                                        course.trim(),
                                        ignoreCase = true
                                    )
                            ) {

                                list.add(teacher)
                            }
                        }

                        teacherList = list

                        isLoading = false
                    }

                    override fun onCancelled(
                        error: DatabaseError
                    ) {

                        isLoading = false
                    }
                }
            )
    }

    Column(

        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)

    ) {

        Text(
            text = "$course Teachers",
            style = MaterialTheme.typography.headlineLarge,
            color = Color.Black
        )

        Spacer(
            modifier = Modifier.height(20.dp)
        )

        // ✅ LOADING
        if (isLoading) {

            Box(
                modifier = Modifier.fillMaxSize(),
                contentAlignment = Alignment.Center
            ) {

                CircularProgressIndicator()
            }
        }

        // ❌ NO TEACHERS
        else if (teacherList.isEmpty()) {

            Box(
                modifier = Modifier.fillMaxSize(),
                contentAlignment = Alignment.Center
            ) {

                Text(
                    text = "No Teachers Available",
                    color = Color.Gray
                )
            }
        }

        // ✅ TEACHER LIST
        else {

            LazyColumn {

                items(teacherList) { teacher ->

                    Card(

                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(bottom = 16.dp),

                        elevation = CardDefaults.cardElevation(
                            defaultElevation = 8.dp
                        )

                    ) {

                        Column(

                            modifier = Modifier
                                .fillMaxWidth()
                                .background(

                                    Brush.verticalGradient(

                                        listOf(
                                            Color(0xFFE3F2FD),
                                            Color.White
                                        )
                                    )
                                )
                                .padding(16.dp)

                        ) {

                            // 👤 NAME
                            Row(
                                verticalAlignment =
                                    Alignment.CenterVertically
                            ) {

                                Icon(
                                    imageVector =
                                        Icons.Default.Person,
                                    contentDescription = null,
                                    tint = Color.Blue
                                )

                                Spacer(
                                    modifier = Modifier.width(8.dp)
                                )

                                Text(
                                    text = teacher.name,
                                    style = MaterialTheme
                                        .typography
                                        .titleLarge
                                )
                            }

                            Spacer(
                                modifier = Modifier.height(10.dp)
                            )

                            // 📚 COURSE
                            Row(
                                verticalAlignment =
                                    Alignment.CenterVertically
                            ) {

                                Icon(
                                    imageVector =
                                        Icons.Default.School,
                                    contentDescription = null,
                                    tint = Color(0xFF4CAF50)
                                )

                                Spacer(
                                    modifier = Modifier.width(8.dp)
                                )

                                Text(
                                    text = teacher.course
                                )
                            }

                            Spacer(
                                modifier = Modifier.height(8.dp)
                            )

                            // 📍 LOCATION
                            Row(
                                verticalAlignment =
                                    Alignment.CenterVertically
                            ) {

                                Icon(
                                    imageVector =
                                        Icons.Default.LocationOn,
                                    contentDescription = null,
                                    tint = Color.Red
                                )

                                Spacer(
                                    modifier = Modifier.width(8.dp)
                                )

                                Text(
                                    text = teacher.location
                                )
                            }

                            Spacer(
                                modifier = Modifier.height(8.dp)
                            )

                            // ⭐ EXPERIENCE
                            Text(
                                text = "Experience: ${teacher.experience}"
                            )

                            Spacer(
                                modifier = Modifier.height(5.dp)
                            )

                            // 💰 FEES
                            Text(
                                text = "Fees: ₹${teacher.fees}"
                            )

                            Spacer(
                                modifier = Modifier.height(15.dp)
                            )

                            // 📅 BOOK BUTTON
                            Button(

                                onClick = {

                                    val teacherName =
                                        teacher.name.replace("/", "_")

                                    val teacherLocation =
                                        teacher.location.replace("/", "_")

                                    val teacherCourse =
                                        teacher.course.replace("/", "_")

                                    val teacherEmail =
                                        teacher.email
                                            .replace("/", "_")
                                            .replace(".", ",")

                                    navController.navigate(

                                        "booking/" +
                                                teacherName + "/" +
                                                teacherLocation + "/" +
                                                teacherCourse + "/" +
                                                teacherEmail
                                    )
                                },

                                modifier = Modifier.fillMaxWidth()

                            ) {

                                Text("Book Now")
                            }

                            Spacer(
                                modifier = Modifier.height(8.dp)
                            )

                            // 💬 CHAT BUTTON
                            OutlinedButton(

                                onClick = {

                                    if (teacher.email.isNotEmpty()) {

                                        val safeEmail =
                                            teacher.email
                                                .replace("/", "_")
                                                .replace(".", ",")

                                        navController.navigate(
                                            "chat/$safeEmail"
                                        )
                                    }
                                },

                                modifier = Modifier.fillMaxWidth()

                            ) {

                                Text(
                                    text = "Chat with Teacher"
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}