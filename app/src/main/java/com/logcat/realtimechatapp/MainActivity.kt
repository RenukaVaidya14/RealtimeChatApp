package com.logcat.realtimechatapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.FirebaseFirestore
import com.logcat.realtimechatapp.navigation.AppNavGraph

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            AppNavGraph()
        }
    }

    override fun onStart() {
        super.onStart()

        FirebaseAuth.getInstance().currentUser?.uid?.let { uid ->

            FirebaseFirestore.getInstance()
                .collection("users")
                .document(uid)
                .update(
                    "isOnline",
                    true
                )
        }
    }

    override fun onStop() {
        super.onStop()

        FirebaseAuth.getInstance().currentUser?.uid?.let { uid ->

            FirebaseFirestore.getInstance()
                .collection("users")
                .document(uid)
                .update(
                    mapOf(
                        "isOnline" to false,
                        "lastSeen" to System.currentTimeMillis()
                    )
                )
        }
    }
}