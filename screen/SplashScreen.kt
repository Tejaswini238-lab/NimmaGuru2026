package com.example.nimmaguru.screens

import android.os.Handler
import android.os.Looper
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.navigation.NavController
import com.example.nimmaguru.R
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.database.FirebaseDatabase

@Composable
fun SplashScreen(navController: NavController) {

    val auth = FirebaseAuth.getInstance()

    Handler(Looper.getMainLooper()).postDelayed({

        val currentUser = auth.currentUser

        if (currentUser != null) {

            val uid = currentUser.uid

            FirebaseDatabase.getInstance()
                .reference
                .child("Users")
                .child(uid)
                .child("role")
                .get()
                .addOnSuccessListener {

                    val role = it.value.toString()

                    if (role == "Student") {
                        navController.navigate("student_dashboard")
                    } else {
                        navController.navigate("teacher_dashboard")
                    }
                }

        } else {
            navController.navigate("login")
        }

    }, 2500)

    Box(modifier = Modifier.fillMaxSize()) {

        Image(
            painter = painterResource(id = R.drawable.splash_bg),
            contentDescription = null,
            modifier = Modifier.fillMaxSize(),
            contentScale = ContentScale.Crop
        )
    }
}