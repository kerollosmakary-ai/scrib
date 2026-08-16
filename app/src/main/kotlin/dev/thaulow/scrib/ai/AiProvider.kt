package dev.thaulow.scrib.ai

import kotlinx.serialization.Serializable

@Serializable
data class AiProvider(
    val id: String,
    val name: String,
    val baseUrl: String,
    val models: List<String>,
    val defaultModel: String,
    val authType: AuthType = AuthType.BearerToken,
    val iconRes: Int? = null,
    val supportsStreaming: Boolean = true,
    val extraHeaders: Map<String, String> = emptyMap(),
) {
    companion object {
        val OpenAI = AiProvider(
            id = "openai",
            name = "OpenAI",
            baseUrl = "https://api.openai.com/v1",
            models = listOf("gpt-4o", "gpt-4o-mini", "gpt-4-turbo", "gpt-3.5-turbo"),
            defaultModel = "gpt-4o-mini",
            iconRes = 0, // Will use custom icon
        )
        
        val Anthropic = AiProvider(
            id = "anthropic",
            name = "Anthropic",
            baseUrl = "https://api.anthropic.com/v1",
            models = listOf("claude-3-5-sonnet-20241022", "claude-3-5-haiku-20241022", "claude-3-opus-20240229"),
            defaultModel = "claude-3-5-sonnet-20241022",
            authType = AuthType.ApiKeyHeader("x-api-key"),
            extraHeaders = mapOf("anthropic-version" to "2023-06-01"),
        )
        
        val Google = AiProvider(
            id = "google",
            name = "Google (Gemini)",
            baseUrl = "https://generativelanguage.googleapis.com/v1beta",
            models = listOf("gemini-1.5-pro", "gemini-1.5-flash", "gemini-1.0-pro"),
            defaultModel = "gemini-1.5-flash",
            authType = AuthType.QueryParam("key"),
        )
        
        val OpenRouter = AiProvider(
            id = "openrouter",
            name = "OpenRouter",
            baseUrl = "https://openrouter.ai/api/v1",
            models = listOf("openai/gpt-4o", "anthropic/claude-3.5-sonnet", "google/gemini-pro-1.5", "meta-llama/llama-3.1-405b"),
            defaultModel = "openai/gpt-4o-mini",
        )
        
        val Custom = AiProvider(
            id = "custom",
            name = "Custom",
            baseUrl = "",
            models = listOf(""),
            defaultModel = "",
        )
        
        val BuiltIn = listOf(OpenAI, Anthropic, Google, OpenRouter)
        
        fun getById(id: String): AiProvider? = BuiltIn.firstOrNull { it.id == id }
    }
}

enum class AuthType {
    BearerToken,
    ApiKeyHeader(val headerName: String),
    QueryParam(val paramName: String),
}

@Serializable
data class ProviderConfig(
    val providerId: String,
    val apiKey: String = "",
    val baseUrl: String = "",
    val selectedModel: String = "",
    val customHeaders: Map<String, String> = emptyMap(),
) {
    fun effectiveBaseUrl(): String = if (baseUrl.isNotBlank()) baseUrl else AiProvider.getById(providerId)?.baseUrl ?: ""
    
    fun effectiveModel(): String = if (selectedModel.isNotBlank()) selectedModel else AiProvider.getById(providerId)?.defaultModel ?: ""
    
    fun effectiveProvider(): AiProvider? = AiProvider.getById(providerId)
}
