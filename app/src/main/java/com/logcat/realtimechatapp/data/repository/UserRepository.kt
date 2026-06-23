package com.logcat.realtimechatapp.data.repository

import com.google.firebase.firestore.FirebaseFirestore
import com.logcat.realtimechatapp.data.model.User

class UserRepository {

    private val firestore = FirebaseFirestore.getInstance()

    fun getUsers(
        onResult: (List<User>) -> Unit
    ) {

        firestore.collection("users")
            .addSnapshotListener { value, error ->

                if (error != null) return@addSnapshotListener

                val users =
                    value?.toObjects(User::class.java)
                        ?: emptyList()

                onResult(users)
            }
    }


}