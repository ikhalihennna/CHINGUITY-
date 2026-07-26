package com.example.ui

import android.app.Application
import android.speech.tts.TextToSpeech
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.data.local.AppDatabase
import com.example.data.local.SampleData
import com.example.data.model.BookmarkEntity
import com.example.data.model.ChatMessage
import com.example.data.model.HeritageTopic
import com.example.data.model.Manuscript
import com.example.data.remote.GeminiRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import java.util.Locale

class MainViewModel(application: Application) : AndroidViewModel(application) {
    private val db = AppDatabase.getDatabase(application)
    private val manuscriptDao = db.manuscriptDao()
    private val heritageDao = db.heritageDao()
    private val chatDao = db.chatDao()
    private val bookmarkDao = db.bookmarkDao()
    private val geminiRepo = GeminiRepository()

    // UI States
    private val _selectedTab = MutableStateFlow(0) // 0: Discover, 1: Manuscripts, 2: Architecture, 3: AI Assistant, 4: RAG Vault
    val selectedTab: StateFlow<Int> = _selectedTab.asStateFlow()

    private val _language = MutableStateFlow("ar") // "ar", "hassaniya", "en", "fr"
    val language: StateFlow<String> = _language.asStateFlow()

    private val _selectedCategory = MutableStateFlow("ALL")
    val selectedCategory: StateFlow<String> = _selectedCategory.asStateFlow()

    private val _searchQuery = MutableStateFlow("")
    val searchQuery: StateFlow<String> = _searchQuery.asStateFlow()

    private val _selectedManuscript = MutableStateFlow<Manuscript?>(null)
    val selectedManuscript: StateFlow<Manuscript?> = _selectedManuscript.asStateFlow()

    private val _isGeneratingAiResponse = MutableStateFlow(false)
    val isGeneratingAiResponse: StateFlow<Boolean> = _isGeneratingAiResponse.asStateFlow()

    private val _isListeningVoice = MutableStateFlow(false)
    val isListeningVoice: StateFlow<Boolean> = _isListeningVoice.asStateFlow()

    val manuscripts: StateFlow<List<Manuscript>> = manuscriptDao.getAllManuscripts()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val heritageTopics: StateFlow<List<HeritageTopic>> = heritageDao.getAllTopics()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val chatMessages: StateFlow<List<ChatMessage>> = chatDao.getChatMessages()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val bookmarks: StateFlow<List<BookmarkEntity>> = bookmarkDao.getAllBookmarks()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    // Text To Speech
    private var tts: TextToSpeech? = null
    private val _isSpeaking = MutableStateFlow(false)
    val isSpeaking: StateFlow<Boolean> = _isSpeaking.asStateFlow()

    init {
        // Seed database if empty
        viewModelScope.launch {
            manuscriptDao.insertManuscripts(SampleData.getManuscripts())
            heritageDao.insertTopics(SampleData.getHeritageTopics())
            
            // Seed initial welcome message if chat is empty
            chatDao.insertMessage(
                ChatMessage(
                    sender = "AI",
                    text = "مرحبتين بيك في منصة شنقيط المعرفية (Chinguitti Knowledge Hub)! أنا مرشدك الذكي. اسألني بالحسانية، العربية، الفرنسية أو الإنجليزية عن المخطوطات العريقة، المكتبات العائلية، وعمارة اليونسكو الصحراوية.",
                    language = "hassaniya"
                )
            )
        }

        tts = TextToSpeech(application) { status ->
            if (status == TextToSpeech.SUCCESS) {
                tts?.language = Locale("ar")
            }
        }
    }

    fun setTab(tabIndex: Int) {
        _selectedTab.value = tabIndex
    }

    fun setLanguage(lang: String) {
        _language.value = lang
    }

    fun setCategory(category: String) {
        _selectedCategory.value = category
    }

    fun setSearchQuery(query: String) {
        _searchQuery.value = query
    }

    fun selectManuscript(manuscript: Manuscript?) {
        _selectedManuscript.value = manuscript
    }

    fun toggleBookmarkManuscript(manuscript: Manuscript) {
        viewModelScope.launch {
            val newStatus = !manuscript.isBookmarked
            manuscriptDao.updateBookmarkStatus(manuscript.id, newStatus)
            if (newStatus) {
                bookmarkDao.addBookmark(BookmarkEntity(manuscript.id, manuscript.titleAr, "manuscript"))
            } else {
                bookmarkDao.removeBookmark(manuscript.id)
            }
        }
    }

    fun toggleBookmarkTopic(topic: HeritageTopic) {
        viewModelScope.launch {
            val newStatus = !topic.isBookmarked
            heritageDao.updateBookmarkStatus(topic.id, newStatus)
            if (newStatus) {
                bookmarkDao.addBookmark(BookmarkEntity(topic.id, topic.titleAr, "article"))
            } else {
                bookmarkDao.removeBookmark(topic.id)
            }
        }
    }

    fun sendChatMessage(userText: String) {
        if (userText.isBlank()) return
        viewModelScope.launch {
            // Save user message
            chatDao.insertMessage(
                ChatMessage(sender = "USER", text = userText, language = _language.value)
            )

            _isGeneratingAiResponse.value = true
            val aiResponse = geminiRepo.askAssistant(userText, _language.value)
            _isGeneratingAiResponse.value = false

            // Save AI message
            chatDao.insertMessage(
                ChatMessage(sender = "AI", text = aiResponse, language = _language.value)
            )
        }
    }

    fun clearChatHistory() {
        viewModelScope.launch {
            chatDao.clearHistory()
        }
    }

    fun speakText(text: String) {
        if (_isSpeaking.value) {
            tts?.stop()
            _isSpeaking.value = false
        } else {
            tts?.let { speech ->
                speech.speak(text, TextToSpeech.QUEUE_FLUSH, null, "chinguitti_tts")
                _isSpeaking.value = true
            }
        }
    }

    fun setVoiceListening(isListening: Boolean) {
        _isListeningVoice.value = isListening
    }

    override fun onCleared() {
        super.onCleared()
        tts?.stop()
        tts?.shutdown()
    }
}
