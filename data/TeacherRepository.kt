package com.example.nimmaguru.data

import com.google.firebase.database.FirebaseDatabase

object TeacherRepository {

    private val db = FirebaseDatabase.getInstance().reference

    fun addTeacher(
        id: String,
        teacher: Map<String, Any>
    ) {
        db.child("Teachers").child(id).setValue(teacher)
    }
}