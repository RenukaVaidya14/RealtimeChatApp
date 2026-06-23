package com.logcat.realtimechatapp.data.model

data class User(
    val uid: String = "",
    val name: String = "",
    val email: String = "",
    val isOnline: Boolean = false,
    val lastSeen: Long = 0
)