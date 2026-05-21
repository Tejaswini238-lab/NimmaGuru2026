package com.example.nimmaguru.navigation

import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.nimmaguru.screens.*

@Composable
fun AppNavigation() {

    val navController: NavHostController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = "splash"
    ) {

        // 🌟 SPLASH
        composable("splash") {
            SplashScreen(navController)
        }

        // 🔐 LOGIN
        composable("login") {
            LoginScreen(navController)
        }

        // 📝 REGISTER
        composable("register") {
            RegisterScreen(navController)
        }

        // 👨‍🎓 STUDENT DASHBOARD
        composable("student_dashboard") {
            StudentDashboard(navController)
        }

        // 👨‍🏫 TEACHER DASHBOARD
        composable("teacher_dashboard") {
            TeacherDashboard(navController)
        }

        // 📚 COURSES SCREEN
        composable("courses") {
            CourseScreen(navController)
        }

        // 📚 COURSE DETAILS (4 COURSES)
        composable("java_course") {
            Text("Java Course Screen")
        }

        composable("python_course") {
            Text("Python Course Screen")
        }

        composable("android_course") {
            Text("Android Course Screen")
        }

        composable("aiml_course") {
            Text("AIML Course Screen")
        }

        // 👤 STUDENT PROFILE
        composable("create_student_profile") {
            CreateStudentProfileScreen(navController)
        }

        composable("student_profile") {
            StudentProfileScreen(navController)
        }

        // 📦 BOOKINGS
        composable("student_bookings") {
            StudentBookingsScreen(navController)
        }

        composable("teacher_bookings") {
            TeacherBookingScreen(navController)
        }

        // 👨‍🏫 TEACHER MODULES
        composable("add_teacher") {
            AddTeacherScreen(navController)
        }

        composable("view_teachers") {
            ViewTeacherScreen(navController)
        }

        // 💬 CHAT
        composable("chat/{teacherEmail}") { backStackEntry ->
            val teacherEmail = backStackEntry.arguments?.getString("teacherEmail") ?: ""

            ChatScreen(
                navController = navController,
                teacherEmail = teacherEmail
            )
        }

        // 📅 BOOKING SCREEN
        composable("booking/{teacher}/{location}/{course}/{teacherEmail}") { backStackEntry ->

            BookingScreen(
                navController = navController,
                teacher = backStackEntry.arguments?.getString("teacher") ?: "",
                location = backStackEntry.arguments?.getString("location") ?: "",
                course = backStackEntry.arguments?.getString("course") ?: "",
                teacherEmail = backStackEntry.arguments?.getString("teacherEmail") ?: ""
            )
        }
    }
}