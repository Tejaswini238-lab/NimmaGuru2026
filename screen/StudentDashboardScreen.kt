package com.example.nimmaguru.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.nimmaguru.R
import com.google.firebase.auth.FirebaseAuth

@Composable
fun StudentDashboard(
    navController: NavController
) {

    Column(

        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
            .verticalScroll(
                rememberScrollState()
            )

    ) {

        Text(
            text = "Student Dashboard",
            style = MaterialTheme.typography.headlineLarge
        )

        Spacer(
            modifier = Modifier.height(20.dp)
        )

        // 📚 VIEW COURSES
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .padding(bottom = 12.dp)
                .clickable {

                    navController.navigate(
                        "courses"
                    )
                }
        ) {

            Row(
                modifier = Modifier.padding(16.dp)
            ) {

                Image(
                    painter = painterResource(
                        id = R.drawable.courses_bg
                    ),
                    contentDescription = "Courses",
                    modifier = Modifier.size(50.dp)
                )

                Spacer(
                    modifier = Modifier.width(12.dp)
                )

                Column {

                    Text("View Courses")

                    Text(
                        "Explore all subjects"
                    )
                }
            }
        }

        // 👨‍🏫 BOOK TEACHER
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .padding(bottom = 12.dp)
                .clickable {

                    navController.navigate(
                        "courses"
                    )
                }
        ) {

            Row(
                modifier = Modifier.padding(16.dp)
            ) {

                Image(
                    painter = painterResource(
                        id = R.drawable.booking_bg
                    ),
                    contentDescription = "Booking",
                    modifier = Modifier.size(50.dp)
                )

                Spacer(
                    modifier = Modifier.width(12.dp)
                )

                Column {

                    Text("Book Teacher")

                    Text(
                        "Open courses and book teacher"
                    )
                }
            }
        }

        // 👤 CREATE / VIEW PROFILE
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .padding(bottom = 12.dp)
                .clickable {

                    navController.navigate(
                        "create_student_profile"
                    )
                }
        ) {

            Row(
                modifier = Modifier.padding(16.dp)
            ) {

                Image(
                    painter = painterResource(
                        id = R.drawable.profile_bg
                    ),
                    contentDescription = "Profile",
                    modifier = Modifier.size(50.dp)
                )

                Spacer(
                    modifier = Modifier.width(12.dp)
                )

                Column {

                    Text("Student Profile")

                    Text(
                        "Create and view your profile"
                    )
                }
            }
        }

        // 📌 MY BOOKINGS
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .padding(bottom = 12.dp)
                .clickable {

                    navController.navigate(
                        "student_bookings"
                    )
                }
        ) {

            Row(
                modifier = Modifier.padding(16.dp)
            ) {

                Image(
                    painter = painterResource(
                        id = R.drawable.booking_bg
                    ),
                    contentDescription = "My Bookings",
                    modifier = Modifier.size(50.dp)
                )

                Spacer(
                    modifier = Modifier.width(12.dp)
                )

                Column {

                    Text("My Booking Status")

                    Text(
                        "Check accepted or rejected status"
                    )
                }
            }
        }

        Spacer(
            modifier = Modifier.height(20.dp)
        )

        // 🚪 LOGOUT BUTTON
        Button(

            onClick = {

                FirebaseAuth
                    .getInstance()
                    .signOut()

                navController.navigate(
                    "login"
                )
            },

            modifier = Modifier.fillMaxWidth()
        ) {

            Text("Logout")
        }
    }
}