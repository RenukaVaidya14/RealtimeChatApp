package com.logcat.realtimechatapp.data.repository

import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.FirebaseFirestore
import com.logcat.realtimechatapp.data.model.User

class AuthRepository {

    private val auth = FirebaseAuth.getInstance()
    private val firestore = FirebaseFirestore.getInstance()

    fun register(
        name: String,
        email: String,
        password: String,
        onResult: (Boolean, String) -> Unit
    ) {

        auth.createUserWithEmailAndPassword(email, password)
            .addOnCompleteListener { task ->

                if (task.isSuccessful) {

                    val uid = auth.currentUser?.uid ?: ""

                    val user = User(
                        uid = uid,
                        name = name,
                        email = email
                    )

                    firestore.collection("users")
                        .document(uid)
                        .set(user)
                        .addOnSuccessListener {

                            onResult(true, "Success")
                        }
                        .addOnFailureListener {

                            onResult(false, it.message ?: "")
                        }

                } else {

                    onResult(
                        false,
                        task.exception?.message ?: ""
                    )
                }
            }
    }

    fun login(
        email: String,
        password: String,
        onResult: (Boolean, String) -> Unit
    ) {

        auth.signInWithEmailAndPassword(
            email,
            password
        )
            .addOnCompleteListener { task ->

                if (task.isSuccessful) {

                    onResult(true, "Success")

                } else {

                    onResult(
                        false,
                        task.exception?.message ?: ""
                    )
                }
            }
    }
}