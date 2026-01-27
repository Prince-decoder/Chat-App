package com.ChatApp.MessageData

data class Message(
    val senderFirstName: String = "",
    val senderId: String = "",
    val text: String = "",
    val timestamp: Long = 0L,
    val isSentByCurrentUser: Boolean = false
)
