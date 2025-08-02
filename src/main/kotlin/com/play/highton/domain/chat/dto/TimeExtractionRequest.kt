package com.play.highton.domain.chat.dto

import java.time.LocalDate

data class TimeExtractionRequest(
    val date: LocalDate,
    val content: String
)
