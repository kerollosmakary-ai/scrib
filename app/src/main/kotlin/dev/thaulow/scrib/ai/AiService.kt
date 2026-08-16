package dev.thaulow.scrib.ai

import android.content.Context
import io.ktor.client.*
import io.ktor.client.engine.okhttp.*
import io.ktor.client.plugins.contentnegotiation.*
import io.ktor.client.plugins.logging.*
import io.ktor.client.request.*
import io.ktor.http.*
import io.ktor.serialization.kotlinx.json.*
import kotlinx.serialization.json.Json
import java.util.concurrent.TimeUnit

class AiService(
    private val context: Context,
    private val httpClient: HttpClient = createDefaultClient()
) {

    companion object {
        private fun createDefaultClient(): HttpClient {
            return HttpClient(OkHttp) {
                install(JsonFeature) {
                    serializer = KotlinxSerializer(Json { ignoreUnknownKeys = true })
                }
                install(Logging) {
                    level = LogLevel.ALL
                }
                engine {
                    connectTimeout = 30_000
                    readTimeout = 120_000
                    writeTimeout = 30_000
                }
            }
        }
    }

    suspend fun sendPrompt(
        provider: AiProvider,
        apiKey: String,
        prompt: String,
        inputText: String
    ): Result<String> {
        return try {
            val fullPrompt = buildPrompt(prompt, inputText)
            val response = when (provider) {
                AiProvider.OPENAI -> callOpenAI(apiKey, fullPrompt)
                AiProvider.ANTHROPIC -> callAnthropic(apiKey, fullPrompt)
                AiProvider.GOOGLE -> callGoogle(apiKey, fullPrompt)
                AiProvider.OPENROUTER -> callOpenRouter(apiKey, fullPrompt)
            }
            Result.success(response)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    private fun buildPrompt(prompt: String, inputText: String): String {
        return if (inputText.isNotBlank()) {
            "$prompt\n\n---\n\n$inputText"
        } else {
            prompt
        }
    }

    private suspend fun callOpenAI(apiKey: String, prompt: String): String {
        val request = OpenAIRequest(
            model = "gpt-4o-mini",
            messages = listOf(OpenAIMessage("user", prompt)),
            temperature = 0.7,
            max_tokens = 2000
        )
        val response: OpenAIResponse = httpClient.post("https://api.openai.com/v1/chat/completions") {
            header(HttpHeaders.Authorization, "Bearer $apiKey")
            contentType(ContentType.Application.Json)
            setBody(request)
        }
        return response.choices.firstOrNull()?.message?.content ?: ""
    }

    private suspend fun callAnthropic(apiKey: String, prompt: String): String {
        val request = AnthropicRequest(
            model = "claude-3-haiku-20240307",
            max_tokens = 2000,
            messages = listOf(AnthropicMessage("user", prompt))
        )
        val response: AnthropicResponse = httpClient.post("https://api.anthropic.com/v1/messages") {
            header(HttpHeaders.Authorization, "Bearer $apiKey")
            header("anthropic-version", "2023-06-01")
            contentType(ContentType.Application.Json)
            setBody(request)
        }
        return response.content.firstOrNull()?.text ?: ""
    }

    private suspend fun callGoogle(apiKey: String, prompt: String): String {
        val request = GoogleRequest(
            contents = listOf(GoogleContent(role = "user", parts = listOf(GooglePart(prompt)))),
            generationConfig = GoogleGenerationConfig(temperature = 0.7, maxOutputTokens = 2000)
        )
        val response: GoogleResponse = httpClient.post("https://generativelanguage.googleapis.com/v1beta/models/gemini-1.5-flash:generateContent?key=$apiKey") {
            contentType(ContentType.Application.Json)
            setBody(request)
        }
        return response.candidates.firstOrNull()?.content?.parts?.firstOrNull()?.text ?: ""
    }

    private suspend fun callOpenRouter(apiKey: String, prompt: String): String {
        val request = OpenAIRequest(
            model = "openrouter/auto",
            messages = listOf(OpenAIMessage("user", prompt)),
            temperature = 0.7,
            max_tokens = 2000
        )
        val response: OpenAIResponse = httpClient.post("https://openrouter.ai/api/v1/chat/completions") {
            header(HttpHeaders.Authorization, "Bearer $apiKey")
            header("HTTP-Referer", "https://github.com/kerollosmakary-ai/scrib")
            header("X-Title", "Scrib")
            contentType(ContentType.Application.Json)
            setBody(request)
        }
        return response.choices.firstOrNull()?.message?.content ?: ""
    }

    @kotlinx.serialization.Serializable
    private data class OpenAIRequest(
        val model: String,
        val messages: List<OpenAIMessage>,
        val temperature: Double,
        val max_tokens: Int
    )

    @kotlinx.serialization.Serializable
    private data class OpenAIMessage(val role: String, val content: String)

    @kotlinx.serialization.Serializable
    private data class OpenAIResponse(val choices: List<OpenAIChoice>)

    @kotlinx.serialization.Serializable
    private data class OpenAIChoice(val message: OpenAIMessage)

    @kotlinx.serialization.Serializable
    private data class AnthropicRequest(
        val model: String,
        val max_tokens: Int,
        val messages: List<AnthropicMessage>
    )

    @kotlinx.serialization.Serializable
    private data class AnthropicMessage(val role: String, val content: String)

    @kotlinx.serialization.Serializable
    private data class AnthropicResponse(val content: List<AnthropicContent>)

    @kotlinx.serialization.Serializable
    private data class AnthropicContent(val `type`: String, val text: String)

    @kotlinx.serialization.Serializable
    private data class GoogleRequest(
        val contents: List<GoogleContent>,
        val generationConfig: GoogleGenerationConfig
    )

    @kotlinx.serialization.Serializable
    private data class GoogleContent(val role: String, val parts: List<GooglePart>)

    @kotlinx.serialization.Serializable
    private data class GooglePart(val text: String)

    @kotlinx.serialization.Serializable
    private data class GoogleGenerationConfig(val temperature: Double, val maxOutputTokens: Int)

    @kotlinx.serialization.Serializable
    private data class GoogleResponse(val candidates: List<GoogleCandidate>)

    @kotlinx.serialization.Serializable
    private data class GoogleCandidate(val content: GoogleContent?)
}
