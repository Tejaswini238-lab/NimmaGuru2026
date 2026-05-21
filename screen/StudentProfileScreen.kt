package com.example.nimmaguru.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.database.*

data class StudentProfile(
    val name: String = "",
    val email: String = "",
    val college: String = "",
    val education: String = "",
    val location: String = "",
    val skills: String = "",
    val interestedCourse: String = ""
)

@Composable
fun StudentProfileScreen(navController: NavController) {

    val auth = FirebaseAuth.getInstance()
    val userId = auth.currentUser?.uid

    var profile by remember { mutableStateOf<StudentProfile?>(null) }
    var loading by remember { mutableStateOf(true) }

    DisposableEffect(userId) {

        if (userId == null) {
            loading = false
            return@DisposableEffect onDispose { }
        }

        val ref = FirebaseDatabase.getInstance()
            .getReference("Users")
            .child(userId)

        val listener = object : ValueEventListener {

            override fun onDataChange(snapshot: DataSnapshot) {
                loading = false
                profile = snapshot.getValue(StudentProfile::class.java)
            }

            override fun onCancelled(error: DatabaseError) {
                loading = false
            }
        }

        ref.addValueEventListener(listener)

        onDispose {
            ref.removeEventListener(listener)   // ✅ IMPORTANT FIX
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {

        Text(
            text = "My Profile",
            style = MaterialTheme.typography.headlineLarge
        )

        Spacer(modifier = Modifier.height(20.dp))

        if (loading) {

            CircularProgressIndicator()

        } else if (profile == null) {

            Text(
                text = "Profile not found",
                color = Color.Red
            )

        } else {

            Card(
                modifier = Modifier.fillMaxWidth()
            ) {

                Column(modifier = Modifier.padding(16.dp)) {

                    Text("👤 Name: ${profile!!.name}", color = Color.Black)
                    Text("📧 Email: ${profile!!.email}", color = Color.Black)
                    Text("🏫 College: ${profile!!.college}", color = Color.Black)
                    Text("🎓 Education: ${profile!!.education}", color = Color.Black)
                    Text("📍 Location: ${profile!!.location}", color = Color.Black)
                    Text("💡 Skills: ${profile!!.skills}", color = Color.Black)
                    Text("📚 Interested Course: ${profile!!.interestedCourse}", color = Color.Black)
                }
            }
        }
    }
}