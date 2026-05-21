package com.example.nimmaguru.data

import com.google.firebase.auth.FirebaseAuth

object AuthRepository {

    private val auth =
        FirebaseAuth.getInstance()

    fun registerUser(

        email: String,

        password: String,

        onSuccess: () -> Unit,

        onFailure: (String) -> Unit

    ) {

        auth.createUserWithEmailAndPassword(
            email,
            password
        )
            .addOnSuccessListener {
                onSuccess()
            }
            .addOnFailureListener {
                onFailure(
                    it.message ?: "Error"
                )
            }
    }

    fun loginUser(

        email: String,

        password: String,

        onSuccess: () -> Unit,

        onFailure: (String) -> Unit

    ) {

        auth.signInWithEmailAndPassword(
            email,
            password
        )
            .addOnSuccessListener {
                onSuccess()
            }
            .addOnFailureListener {
                onFailure(
                    it.message ?: "Error"
                )
            }
    }

    fun logout() {

        auth.signOut()
    }

    fun currentUser() =
        auth.currentUser
}