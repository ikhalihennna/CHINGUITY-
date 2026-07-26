package com.example.data.local

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.example.data.model.BookmarkEntity
import com.example.data.model.ChatMessage
import com.example.data.model.HeritageTopic
import com.example.data.model.Manuscript
import kotlinx.coroutines.flow.Flow

@Dao
interface ManuscriptDao {
    @Query("SELECT * FROM manuscripts")
    fun getAllManuscripts(): Flow<List<Manuscript>>

    @Query("SELECT * FROM manuscripts WHERE id = :id")
    suspend fun getManuscriptById(id: String): Manuscript?

    @Query("SELECT * FROM manuscripts WHERE category = :category")
    fun getManuscriptsByCategory(category: String): Flow<List<Manuscript>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertManuscripts(manuscripts: List<Manuscript>)

    @Query("UPDATE manuscripts SET isBookmarked = :isBookmarked WHERE id = :id")
    suspend fun updateBookmarkStatus(id: String, isBookmarked: Boolean)
}

@Dao
interface HeritageDao {
    @Query("SELECT * FROM heritage_topics")
    fun getAllTopics(): Flow<List<HeritageTopic>>

    @Query("SELECT * FROM heritage_topics WHERE category = :category")
    fun getTopicsByCategory(category: String): Flow<List<HeritageTopic>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertTopics(topics: List<HeritageTopic>)

    @Query("UPDATE heritage_topics SET isBookmarked = :isBookmarked WHERE id = :id")
    suspend fun updateBookmarkStatus(id: String, isBookmarked: Boolean)
}

@Dao
interface ChatDao {
    @Query("SELECT * FROM chat_messages ORDER BY timestamp ASC")
    fun getChatMessages(): Flow<List<ChatMessage>>

    @Insert
    suspend fun insertMessage(message: ChatMessage)

    @Query("DELETE FROM chat_messages")
    suspend fun clearHistory()
}

@Dao
interface BookmarkDao {
    @Query("SELECT * FROM bookmarks ORDER BY addedAt DESC")
    fun getAllBookmarks(): Flow<List<BookmarkEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun addBookmark(bookmark: BookmarkEntity)

    @Query("DELETE FROM bookmarks WHERE id = :id")
    suspend fun removeBookmark(id: String)
}
