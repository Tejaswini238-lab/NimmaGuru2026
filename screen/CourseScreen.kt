package com.example.nimmaguru.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.google.firebase.database.*

data class Teacher(
    val name: String = "",
    val course: String = "",
    val location: String = "",
    val experience: String = "",
    val fees: String = "",
    val email: String = ""
)

@Composable
fun CourseScreen(navController: NavController) {

    var teachers by remember { mutableStateOf(listOf<Teacher>()) }

    LaunchedEffect(Unit) {

        FirebaseDatabase.getInstance()
            .getReference("Teachers")
            .addValueEventListener(object : ValueEventListener {

                override fun onDataChange(snapshot: DataSnapshot) {

                    val list = mutableListOf<Teacher>()

                    for (child in snapshot.children) {

                        val t = child.getValue(Teacher::class.java)
                        if (t != null) list.add(t)
                    }

                    teachers = list
                }

                override fun onCancelled(error: DatabaseError) {}
            })
    }

    val javaTeachers = teachers.filter { it.course == "Java" }
    val pythonTeachers = teachers.filter { it.course == "Python" }
    val androidTeachers = teachers.filter { it.course == "Android" }
    val aimlTeachers = teachers.filter { it.course == "AIML" }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {

        Text("📚 Courses", style = MaterialTheme.typography.headlineLarge)

        Spacer(modifier = Modifier.height(16.dp))

        LazyColumn {

            // JAVA
            item {
                CourseSection("Java", javaTeachers, navController)
            }

            // PYTHON
            item {
                CourseSection("Python", pythonTeachers, navController)
            }

            // ANDROID
            item {
                CourseSection("Android", androidTeachers, navController)
            }

            // AIML
            item {
                CourseSection("AIML", aimlTeachers, navController)
            }
        }
    }
}

@Composable
fun CourseSection(
    title: String,
    list: List<Teacher>,
    navController: NavController
) {

    Text(
        text = "🔥 $title",
        style = MaterialTheme.typography.titleLarge
    )

    Spacer(modifier = Modifier.height(10.dp))

    if (list.isEmpty()) {
        Text("No teachers available")
        Spacer(modifier = Modifier.height(10.dp))
    }

    list.forEach { teacher ->

        Card(
            modifier = Modifier
                .fillMaxWidth()
                .padding(bottom = 10.dp)
        ) {

            Column(modifier = Modifier.padding(16.dp)) {

                Text("👨‍🏫 ${teacher.name}")
                Text("📍 ${teacher.location}")
                Text("⭐ ${teacher.experience} yrs")
                Text("💰 ₹${teacher.fees}")

                Spacer(modifier = Modifier.height(10.dp))

                Button(
                    onClick = {
                        navController.navigate(
                            "booking/${teacher.name}/${teacher.location}/${teacher.course}/${teacher.email}"
                        )
                    },
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text("Book Now")
                }
            }
        }
    }

    Spacer(modifier = Modifier.height(20.dp))
}