package com.example.data.model

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "chat_messages")
data class ChatMessage(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val sender: String, // "USER" or "AI"
    val text: String,
    val language: String = "ar", // "ar", "hassaniya", "en", "fr"
    val timestamp: Long = System.currentTimeMillis(),
    val citationSource: String? = null
)
