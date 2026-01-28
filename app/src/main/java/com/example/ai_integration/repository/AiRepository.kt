package com.example.ai_integration.repository

import com.example.ai_integration.data.api.ApiServices
import com.example.ai_integration.data.model.AiRequest
import com.example.ai_integration.data.model.Message
import com.example.ai_integration.ui.ApiConfig

class AiRepository (
    private val api: ApiServices
) {
    suspend fun summarizeNote(text: String): String {
        return try {
            val request = AiRequest(
                messages = listOf(
                    Message("system", "Summarize the note"),
                    Message("user", text)
                )
            )

            api.getAiResponse(
                token = ApiConfig.API_KEY,
                request = request
            ).choices.first().message.content

        } catch (e: retrofit2.HttpException) {
            when (e.code()) {
                429 -> "⚠️ Quota exceeded. Enable billing."
                401 -> "❌ Invalid API key."
                else -> "❌ Server error ${e.code()}"
            }
        } catch (e: Exception) {
            "❌ Network error"
        }
    }

}
