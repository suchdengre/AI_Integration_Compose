package com.example.ai_integration.data.model

data class AiResponse(
    val choices: List<Choice>
)

data class Choice(
    val message: Message
)
