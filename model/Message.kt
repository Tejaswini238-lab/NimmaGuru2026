
package com.example.nimmaguru.model

data class Message(

    val sender: String = "",

    val receiver: String = "",

    val message: String = "",

    val time: Long = System.currentTimeMillis()
)