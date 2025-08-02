package shanepark.springai.controller

import com.play.highton.domain.chat.dto.TimeExtractionRequest
import com.play.highton.domain.chat.dto.TimeExtractionResponse
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.RequestParam
import org.springframework.web.bind.annotation.RestController
import shanepark.springai.service.ChatService
import java.time.LocalDate

@RestController
class ChatController(
    private val chatService: ChatService
) {

    @GetMapping("/")
    fun extractTime(
        @RequestParam year: Int,
        @RequestParam month: Int,
        @RequestParam day: Int,
        @RequestParam content: String
    ): TimeExtractionResponse {
        val date = LocalDate.of(year, month, day)
        val request = TimeExtractionRequest(date, content)
        return chatService.extractTime(request)
    }
}
