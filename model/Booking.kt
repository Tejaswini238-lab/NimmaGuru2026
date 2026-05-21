package com.example.nimmaguru.model

data class Booking(
    val bookingId: String = "",
    val studentName: String = "",
    val studentEmail: String = "",
    val teacher: String = "",
    val teacherEmail: String = "",
    val course: String = "",
    val location: String = "",
    val date: String = "",
    val time: String = "",
    val status: String = "Pending"
)