package com.example.ai_integration.data.api

import com.example.ai_integration.data.model.AiRequest
import com.example.ai_integration.data.model.AiResponse
import retrofit2.http.Body
import retrofit2.http.Header
import retrofit2.http.POST

interface ApiServices {
    @POST("v1/chat/completions")
    suspend fun getAiResponse(
        @Header("Authorization") token: String,
        @Body request: AiRequest
    ): AiResponse
}