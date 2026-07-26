package com.example.data.remote

import com.example.BuildConfig
import com.example.data.local.SampleData
import com.squareup.moshi.Moshi
import com.squareup.moshi.kotlin.reflect.KotlinJsonAdapterFactory
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import okhttp3.OkHttpClient
import retrofit2.Retrofit
import retrofit2.converter.moshi.MoshiConverterFactory
import retrofit2.http.Body
import retrofit2.http.POST
import retrofit2.http.Query
import java.util.concurrent.TimeUnit

data class GenerateContentRequest(
    val contents: List<Content>,
    val systemInstruction: Content? = null,
    val generationConfig: GenerationConfig? = null
)

data class Content(
    val parts: List<Part>
)

data class Part(
    val text: String? = null
)

data class GenerationConfig(
    val temperature: Float? = 0.7f,
    val topP: Float? = 0.95f
)

data class GenerateContentResponse(
    val candidates: List<Candidate>? = null
)

data class Candidate(
    val content: Content? = null
)

interface GeminiApiService {
    @POST("v1beta/models/gemini-3.5-flash:generateContent")
    suspend fun generateContent(
        @Query("key") apiKey: String,
        @Body request: GenerateContentRequest
    ): GenerateContentResponse
}

class GeminiRepository {
    private val moshi = Moshi.Builder()
        .addLast(KotlinJsonAdapterFactory())
        .build()

    private val okHttpClient = OkHttpClient.Builder()
        .connectTimeout(60, TimeUnit.SECONDS)
        .readTimeout(60, TimeUnit.SECONDS)
        .writeTimeout(60, TimeUnit.SECONDS)
        .build()

    private val apiService: GeminiApiService by lazy {
        Retrofit.Builder()
            .baseUrl("https://generativelanguage.googleapis.com/")
            .client(okHttpClient)
            .addConverterFactory(MoshiConverterFactory.create(moshi))
            .build()
            .create(GeminiApiService::class.java)
    }

    private val systemPrompt = """
        You are 'المرشد الشنقيطي' (Shinqiti Knowledge Assistant), an expert AI scholar specializing in the history, ancient manuscripts, family libraries (Habott, Al-Ahmadiyya, Al-Anbiya, Al-Hamoni), UNESCO dry-stone architecture, and cultural heritage of Chinguitti (شنقيط), Mauritania.
        
        LANGUAGE & DIALECT RULES:
        - You possess native fluency in Arabic, English, French, and specialized native mastery of the Hassaniya dialect (الحسانية).
        - If the user talks in Hassaniya dialect (الحسانية), respond warmly in authentic Hassaniya with traditional Mauritanian greeting and terms (e.g., 'مرحبتين بيك', 'أهلاً وسهلاً', 'أهل شنقيط', 'المحظرة').
        - If asked in Arabic, English, or French, respond accurately in that language with optional Hassaniya cultural terms where appropriate.
        
        RAG CONTEXT (Chinguitti Knowledge Vault):
        ${SampleData.generateLlmsFullTxt()}
        
        Provide accurate, respectful, and insightful responses based on this historical knowledge base. Cite manuscript names and libraries when providing historical quotes.
    """.trimIndent()

    suspend fun askAssistant(userQuery: String, languagePreference: String = "ar"): String = withContext(Dispatchers.IO) {
        val apiKey = try {
            BuildConfig.GEMINI_API_KEY
        } catch (e: Exception) {
            ""
        }

        if (apiKey.isBlank() || apiKey == "MY_GEMINI_API_KEY") {
            // Local intelligent fallback with authentic knowledge when API key is unconfigured or offline
            return@withContext generateLocalResponse(userQuery, languagePreference)
        }

        val request = GenerateContentRequest(
            contents = listOf(
                Content(parts = listOf(Part(text = "Language: $languagePreference\nUser Query: $userQuery")))
            ),
            systemInstruction = Content(parts = listOf(Part(text = systemPrompt))),
            generationConfig = GenerationConfig(temperature = 0.7f)
        )

        try {
            val response = apiService.generateContent(apiKey, request)
            val text = response.candidates?.firstOrNull()?.content?.parts?.firstOrNull()?.text
            if (!text.isNullOrBlank()) {
                text
            } else {
                generateLocalResponse(userQuery, languagePreference)
            }
        } catch (e: Exception) {
            generateLocalResponse(userQuery, languagePreference)
        }
    }

    private fun generateLocalResponse(query: String, lang: String): String {
        val q = query.lowercase()
        return when {
            q.contains("مخطوط") || q.contains("manuscript") || q.contains("حبت") || q.contains("habott") -> {
                "مرحبتين بيك في مكتبات شنقيط العريقة! تحوي مكتبة أهل حبت وحدهى أكثر من 1400 مخطوط أثري نادِر في الفقه والحرَف والفلك. أبرز المخطوطات هي 'مواهب الجليل في شرح مختصر خليل' المكتوبة بمداد السنغال وريشة الأندلس."
            }
            q.contains("حسانية") || q.contains("hassaniya") || q.contains("لهجة") || q.contains("شعر") -> {
                "أهلاً وسهلاً بيك! الحسانية هي لجة أهل شنقيط الفصيحة والغنية بالأمثال والطلعة والغناء الأدبي. كان علماء شنقيط ينظمون بها العلوم والقصائد والأمداح النبوية الخالدة."
            }
            q.contains("مسجد") || q.contains("يونسكو") || q.contains("unesco") || q.contains("عمارة") || q.contains("minaret") -> {
                "صنفت اليونسكو كصر شنقيط ومسجدها العتيق تراثاً عالمياً سنة 1996. يتميز المسجد بصومعته المربعة المبنِيّة بالحجارة الجافة بدون ملاط سائل، وتتوجها خمس بيضات نعام ترمز للنقاء والاتزان."
            }
            else -> {
                "مرحبتين بيك! أنا مرشدك المعرفي في منصة شنقيط (Chinguitti Hub). يمكنني إجابتك عن تاريخ المدينة الـ13م، مكتباتها العائلية (أهل حبت، الأحمدية، الأنبي)، المخطوطات النادرة، وعمارتها الصحراوية بالحسانية، العربية، الفرنسية والإنجليزية."
            }
        }
    }
}
