package com.example.nimmaguru.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import com.example.nimmaguru.model.Message
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.database.*

@Composable
fun ChatScreen(
    navController: NavHostController,
    teacherEmail: String
) {

    val auth = FirebaseAuth.getInstance()
    val currentUserEmail = auth.currentUser?.email ?: ""

    var messageText by remember { mutableStateOf("") }
    val messageList = remember { mutableStateListOf<Message>() }

    val chatRoomId = remember(currentUserEmail, teacherEmail) {
        listOf(currentUserEmail, teacherEmail).sorted().joinToString("_")
    }

    LaunchedEffect(chatRoomId) {

        FirebaseDatabase.getInstance()
            .getReference("Chats")
            .child(chatRoomId)
            .addValueEventListener(object : ValueEventListener {

                override fun onDataChange(snapshot: DataSnapshot) {
                    messageList.clear()

                    for (data in snapshot.children) {
                        val msg = data.getValue(Message::class.java)
                        if (msg != null) messageList.add(msg)
                    }

                    messageList.sortBy { it.time }
                }

                override fun onCancelled(error: DatabaseError) {}
            })
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {

        Text("Chat")

        Spacer(modifier = Modifier.height(10.dp))

        LazyColumn(modifier = Modifier.weight(1f)) {
            items(messageList) { msg ->
                Card(modifier = Modifier.fillMaxWidth().padding(6.dp)) {
                    Column(Modifier.padding(10.dp)) {
                        Text(msg.message)
                        Text(msg.sender)
                    }
                }
            }
        }

        Row {

            OutlinedTextField(
                value = messageText,
                onValueChange = { messageText = it },
                modifier = Modifier.weight(1f)
            )

            Button(onClick = {

                if (messageText.isNotBlank()) {

                    val ref = FirebaseDatabase.getInstance()
                        .getReference("Chats")
                        .child(chatRoomId)

                    val msg = Message(
                        sender = currentUserEmail,
                        receiver = teacherEmail,
                        message = messageText,
                        time = System.currentTimeMillis()
                    )

                    ref.push().setValue(msg)

                    messageText = ""
                }

            }) {
                Text("Send")
            }
        }
    }
}