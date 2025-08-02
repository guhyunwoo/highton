package shanepark.springai.service

import com.fasterxml.jackson.databind.ObjectMapper
import com.play.highton.domain.chat.dto.TimeExtractionRequest
import com.play.highton.domain.chat.dto.TimeExtractionResponse
import org.springframework.ai.chat.client.ChatClient
import org.springframework.ai.chat.model.ChatModel
import org.springframework.stereotype.Service

@Service
class ChatService(
    chatModel: ChatModel,
    private val objectMapper: ObjectMapper = ObjectMapper() // 테스트 용이성을 위한 외부 주입 가능성 고려
) {

    private val chatClient = ChatClient.builder(chatModel).build()

    fun extractTime(request: TimeExtractionRequest): TimeExtractionResponse {
        val prompt = generatePrompt(request)
        val text = chatClient.prompt(prompt)
            .call()
            .chatResponse()
            ?.result
            ?.output
            ?.text
            ?: throw IllegalStateException("AI 응답이 null이거나 비정상입니다.")

        return parseResult(text)
    }

    private fun generatePrompt(request: TimeExtractionRequest): String {
        val inputJson = objectMapper.writeValueAsString(request)

        return """
            Task: Extract time from the text and return a JSON response.

            - Identify time and convert it to ISO 8601 (YYYY-MM-DDTHH:MM:SS).
            - Remove the identified time from the text. The remaining text becomes `content`.
            - If no time is found, return:
              { "result": true, "hasTime": false }
            - If multiple time exists, return:
              { "result": false }

            Respond in JSON format only, with the following fields:
            - result
            - hasTime
            - datetime
            - content

            No explanations.

            ===

            input:

            $inputJson
        """.trimIndent()
    }

    private fun parseResult(text: String): TimeExtractionResponse {
        val jsonText = text.lines()
            .filterNot { it.startsWith("```") }
            .joinToString("")

        return try {
            objectMapper.readValue(jsonText, TimeExtractionResponse::class.java)
        } catch (e: Exception) {
            throw IllegalArgumentException("AI 응답 JSON 파싱 실패: ${e.message}", e)
        }
    }
}