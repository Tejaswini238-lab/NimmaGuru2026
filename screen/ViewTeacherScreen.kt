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
import com.example.nimmaguru.model.Teacher
import com.google.firebase.database.*

@Composable
fun ViewTeacherScreen(
    navController: NavController
) {

    var teacherList by remember {
        mutableStateOf<List<Teacher>>(emptyList())
    }

    LaunchedEffect(Unit) {

        FirebaseDatabase
            .getInstance()
            .reference
            .child("Teachers")
            .addValueEventListener(

                object : ValueEventListener {

                    override fun onDataChange(snapshot: DataSnapshot) {

                        val list =
                            mutableListOf<Teacher>()

                        for (teacherSnap in snapshot.children) {

                            val teacher =
                                teacherSnap.getValue(
                                    Teacher::class.java
                                )

                            if (teacher != null) {

                                list.add(teacher)
                            }
                        }

                        teacherList = list
                    }

                    override fun onCancelled(error: DatabaseError) {

                    }
                }
            )
    }

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {

        item {

            Text(
                text = "Teacher Profiles",
                style = MaterialTheme.typography.headlineLarge,
                color = Color.Black
            )

            Spacer(modifier = Modifier.height(20.dp))
        }

        items(teacherList) { teacher ->

            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(bottom = 16.dp)
            ) {

                Column(
                    modifier = Modifier.padding(16.dp)
                ) {

                    Text("👨‍🏫 ${teacher.name}")

                    Text("📚 ${teacher.course}")

                    Text("📍 ${teacher.location}")

                    Text("⭐ ${teacher.experience}")

                    Text("💰 ${teacher.fees}")
                }
            }
        }
    }
}