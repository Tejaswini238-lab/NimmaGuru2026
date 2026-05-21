package com.example.nimmaguru.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController

@Composable
fun HomeScreen(navController: NavController) {

    Column(modifier = Modifier.padding(20.dp)) {

        Text("Home Screen")

        Button(onClick = {
            navController.navigate("courses")
        }) {
            Text("Go to Courses")
        }
    }
}