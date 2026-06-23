package com.logcat.realtimechatapp.data.repository

import com.google.firebase.firestore.FirebaseFirestore
import com.logcat.realtimechatapp.data.model.Message

class ChatRepository {

    private val firestore = FirebaseFirestore.getInstance()

    fun sendMessage(
        roomId: String,
        message: Message
    ) {

        firestore.collection("chats")
            .document(roomId)
            .collection("messages")
            .add(message)
    }

    fun getMessages(
        roomId: String,
        onResult: (List<Message>) -> Unit
    ): com.google.firebase.firestore.ListenerRegistration {
        // Add the 'return' keyword here
        return firestore.collection("chats")
            .document(roomId)
            .collection("messages")
            .orderBy("timestamp")
            .addSnapshotListener { value, error ->

                android.util.Log.d(
                    "CHAT_DEBUG",
                    "Messages Count = ${value?.size()}"
                )

                if (error != null) {
                    android.util.Log.e(
                        "CHAT_DEBUG",
                        error.message ?: ""
                    )
                    return@addSnapshotListener
                }

                val messages =
                    value?.toObjects(Message::class.java)
                        ?: emptyList()

                onResult(messages)
            }
    }

    fun markMessagesAsSeen(
        roomId: String,
        currentUid: String
    ) {

        firestore.collection("chats")
            .document(roomId)
            .collection("messages")
            .get()
            .addOnSuccessListener { snapshot ->

                snapshot.documents.forEach { document ->

                    val receiverId =
                        document.getString("receiverId")

                    val isSeen =
                        document.getBoolean("isSeen")
                            ?: false

                    if (
                        receiverId == currentUid &&
                        !isSeen
                    ) {

                        document.reference.update(
                            "isSeen",
                            true
                        )
                    }
                }
            }
    }
}