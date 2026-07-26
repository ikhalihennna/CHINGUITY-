package com.example.data.model

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "heritage_topics")
data class HeritageTopic(
    @PrimaryKey val id: String,
    val titleAr: String,
    val titleEn: String,
    val titleFr: String,
    val category: String, // "History", "Libraries", "Architecture", "Culture"
    val era: String, // e.g. "13th - 17th Century", "UNESCO Heritage"
    val summaryAr: String,
    val summaryEn: String,
    val summaryFr: String,
    val contentAr: String,
    val contentEn: String,
    val contentFr: String,
    val imageResName: String? = null,
    val keyFactsJson: String = "[]", // Serialized JSON array of key facts
    var isBookmarked: Boolean = false
)
