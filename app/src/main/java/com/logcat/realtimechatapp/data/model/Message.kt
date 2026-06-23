package com.logcat.realtimechatapp.data.model

data class Message(
    val senderId: String = "",
    val receiverId: String = "",
    val message: String = "",
    val timestamp: Long = 0,
    val isSeen: Boolean = false
)