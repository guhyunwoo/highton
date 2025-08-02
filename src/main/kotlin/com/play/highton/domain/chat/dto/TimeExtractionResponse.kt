package com.play.highton.domain.chat.dto

data class TimeExtractionResponse (
    val result: Boolean,
    val hasTime: Boolean,
    val datetime: String,
    val content: String
)