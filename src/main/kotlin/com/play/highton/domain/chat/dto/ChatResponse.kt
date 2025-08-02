package com.play.highton.domain.chat.dto

data class ChatResponse(
    val reply: String,
    val success: Boolean = true,
    val error: String? = null
)

data class GeminiApiRequest(
    val contents: List<Content>
)

data class Content(
    val parts: List<Part>
)

data class Part(
    val text: String
)

data class GeminiApiResponse(
    val candidates: List<Candidate>
)

data class Candidate(
    val content: Content
)