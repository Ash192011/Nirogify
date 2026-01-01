package com.example.medikart_v1

data class User(val uid: String = "", val firstName: String = "", val lastName: String = "", val email: String = "")
data class ChatMessage(val text: String, val isUser: Boolean)
data class Herb(val name: String, val description: String, val imageName: String)
