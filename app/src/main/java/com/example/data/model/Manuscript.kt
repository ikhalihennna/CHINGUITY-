package com.example.data.model

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "manuscripts")
data class Manuscript(
    @PrimaryKey val id: String,
    val titleAr: String,
    val titleEn: String,
    val titleFr: String,
    val libraryName: String, // e.g. "Habott Family Library", "Al-Ahmadiyya", "Al-Anbiya", "Al-Hamoni"
    val category: String, // "Fiqh & Sharia", "Astronomy & Math", "Grammar & Arabic Literature", "Sufism & Philosophy", "Medicine & History"
    val author: String,
    val century: String, // e.g., "13th Century (7th AH)"
    val descriptionAr: String,
    val descriptionEn: String,
    val descriptionFr: String,
    val sampleExtractAr: String,
    val sampleExtractEn: String,
    val imageResName: String? = null,
    val pageCount: Int = 120,
    val rarityLevel: String = "Ultra Rare",
    var isBookmarked: Boolean = false
)

@Entity(tableName = "bookmarks")
data class BookmarkEntity(
    @PrimaryKey val id: String,
    val title: String,
    val type: String, // "manuscript" or "article"
    val addedAt: Long = System.currentTimeMillis()
)
