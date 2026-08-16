package dev.thaulow.scrib.ai

import kotlinx.serialization.Serializable

@Serializable
data class PresetPrompt(
    val id: String,
    val title: String,
    val description: String,
    val systemPrompt: String,
    val userPromptTemplate: String, // Use {text} placeholder for clipboard/selected text
    val category: PromptCategory,
    val icon: String = "✨",
    val temperature: Double = 0.3,
    val maxTokens: Int = 2048,
) {
    fun buildUserPrompt(inputText: String): String =
        userPromptTemplate.replace("{text}", inputText)
}

enum class PromptCategory(val label: String, val icon: String) {
    EDIT("Edit", "✏️"),
    FORMAT("Format", "📝"),
    CODE("Code", "💻"),
    ANALYZE("Analyze", "🔍"),
    TRANSLATE("Translate", "🌐"),
    SUMMARIZE("Summarize", "📋"),
    CREATIVE("Creative", "✨"),
}

object PresetPrompts {
    val BuiltIn = listOf(
        // Edit category
        PresetPrompt(
            id = "fix_grammar",
            title = "Fix Grammar",
            description = "Correct grammar, spelling, and punctuation",
            systemPrompt = "You are a professional editor. Fix all grammar, spelling, and punctuation errors in the text. Preserve the original meaning and tone. Return only the corrected text.",
            userPromptTemplate = "{text}",
            category = PromptCategory.EDIT,
            icon = "✏️",
        ),
        PresetPrompt(
            id = "improve_clarity",
            title = "Improve Clarity",
            description = "Rewrite for better clarity and flow",
            systemPrompt = "You are a professional editor. Rewrite the text to improve clarity, flow, and readability while preserving the original meaning. Return only the improved text.",
            userPromptTemplate = "{text}",
            category = PromptCategory.EDIT,
            icon = "✨",
        ),
        PresetPrompt(
            id = "change_tone",
            title = "Change Tone",
            description = "Rewrite in a different tone (professional, casual, friendly, etc.)",
            systemPrompt = "You are a writing assistant. Rewrite the text in the requested tone while preserving the core message. Return only the rewritten text.",
            userPromptTemplate = "Rewrite this in a {tone} tone:\n\n{text}",
            category = PromptCategory.EDIT,
            icon = "🎭",
        ),
        PresetPrompt(
            id = "expand_text",
            title = "Expand",
            description = "Expand the text with more detail and examples",
            systemPrompt = "You are a writing assistant. Expand the text with more detail, examples, and explanation while staying on topic. Return only the expanded text.",
            userPromptTemplate = "Expand this with more detail and examples:\n\n{text}",
            category = PromptCategory.EDIT,
            icon = "📖",
        ),
        PresetPrompt(
            id = "condense_text",
            title = "Condense",
            description = "Make the text more concise",
            systemPrompt = "You are a writing assistant. Condense the text to its essential points while preserving key information. Return only the condensed text.",
            userPromptTemplate = "Condense this to its essential points:\n\n{text}",
            category = PromptCategory.EDIT,
            icon = "📏",
        ),
        
        // Format category
        PresetPrompt(
            id = "to_bullet_points",
            title = "To Bullet Points",
            description = "Convert text to organized bullet points",
            systemPrompt = "You are a formatting assistant. Convert the text to clear, organized bullet points. Return only the bullet points.",
            userPromptTemplate = "Convert to bullet points:\n\n{text}",
            category = PromptCategory.FORMAT,
            icon = "•",
        ),
        PresetPrompt(
            id = "to_numbered_list",
            title = "To Numbered List",
            description = "Convert text to a numbered list",
            systemPrompt = "You are a formatting assistant. Convert the text to a clear numbered list. Return only the numbered list.",
            userPromptTemplate = "Convert to a numbered list:\n\n{text}",
            category = PromptCategory.FORMAT,
            icon = "1️⃣",
        ),
        PresetPrompt(
            id = "to_markdown",
            title = "To Markdown",
            description = "Format text with proper Markdown",
            systemPrompt = "You are a formatting assistant. Format the text with proper Markdown syntax (headers, bold, italics, code blocks, lists, etc.). Return only the formatted Markdown.",
            userPromptTemplate = "Format as Markdown:\n\n{text}",
            category = PromptCategory.FORMAT,
            icon = "📄",
        ),
        PresetPrompt(
            id = "to_json",
            title = "To JSON",
            description = "Extract structured data as JSON",
            systemPrompt = "You are a data extraction assistant. Extract structured data from the text and return it as valid JSON. Return only the JSON.",
            userPromptTemplate = "Extract as JSON:\n\n{text}",
            category = PromptCategory.FORMAT,
            icon = "🔧",
        ),
        
        // Code category
        PresetPrompt(
            id = "explain_code",
            title = "Explain Code",
            description = "Explain what the code does in plain language",
            systemPrompt = "You are a code expert. Explain the code clearly in plain language, covering what it does, how it works, and any important details. Return only the explanation.",
            userPromptTemplate = "Explain this code:\n\n{text}",
            category = PromptCategory.CODE,
            icon = "💡",
        ),
        PresetPrompt(
            id = "refactor_code",
            title = "Refactor Code",
            description = "Improve code quality, readability, and performance",
            systemPrompt = "You are a senior software engineer. Refactor the code to improve quality, readability, and performance while preserving functionality. Return only the refactored code.",
            userPromptTemplate = "Refactor this code:\n\n{text}",
            category = PromptCategory.CODE,
            icon = "🔧",
        ),
        PresetPrompt(
            id = "add_comments",
            title = "Add Comments",
            description = "Add helpful comments to the code",
            systemPrompt = "You are a code documentation expert. Add clear, helpful comments to the code explaining what each section does. Return only the commented code.",
            userPromptTemplate = "Add comments to this code:\n\n{text}",
            category = PromptCategory.CODE,
            icon = "💬",
        ),
        PresetPrompt(
            id = "find_bugs",
            title = "Find Bugs",
            description = "Identify potential bugs and issues in the code",
            systemPrompt = "You are a code reviewer. Analyze the code for potential bugs, security issues, performance problems, and best practice violations. Return a concise list of issues found.",
            userPromptTemplate = "Find bugs and issues in this code:\n\n{text}",
            category = PromptCategory.CODE,
            icon = "🐛",
        ),
        PresetPrompt(
            id = "convert_language",
            title = "Convert Language",
            description = "Convert code to a different programming language",
            systemPrompt = "You are a polyglot programmer. Convert the code to the requested language while preserving functionality. Return only the converted code.",
            userPromptTemplate = "Convert this code to {language}:\n\n{text}",
            category = PromptCategory.CODE,
            icon = "🔄",
        ),
        
        // Analyze category
        PresetPrompt(
            id = "summarize",
            title = "Summarize",
            description = "Create a concise summary of the text",
            systemPrompt = "You are a summarization expert. Create a clear, concise summary capturing the key points. Return only the summary.",
            userPromptTemplate = "Summarize this:\n\n{text}",
            category = PromptCategory.SUMMARIZE,
            icon = "📋",
        ),
        PresetPrompt(
            id = "extract_key_points",
            title = "Extract Key Points",
            description = "Pull out the main ideas and action items",
            systemPrompt = "You are an analyst. Extract the key points, main ideas, and any action items from the text. Return as a clear list.",
            userPromptTemplate = "Extract key points and action items:\n\n{text}",
            category = PromptCategory.ANALYZE,
            icon = "🔑",
        ),
        PresetPrompt(
            id = "sentiment_analysis",
            title = "Sentiment Analysis",
            description = "Analyze the emotional tone of the text",
            systemPrompt = "You are a sentiment analyst. Analyze the emotional tone and sentiment of the text. Return a brief analysis.",
            userPromptTemplate = "Analyze the sentiment of:\n\n{text}",
            category = PromptCategory.ANALYZE,
            icon = "😊",
        ),
        PresetPrompt(
            id = "extract_entities",
            title = "Extract Entities",
            description = "Find names, dates, places, organizations, etc.",
            systemPrompt = "You are an entity extraction expert. Extract all named entities (people, organizations, locations, dates, etc.) from the text. Return as a categorized list.",
            userPromptTemplate = "Extract all named entities from:\n\n{text}",
            category = PromptCategory.ANALYZE,
            icon = "🏷️",
        ),
        
        // Translate category
        PresetPrompt(
            id = "translate",
            title = "Translate",
            description = "Translate text to another language",
            systemPrompt = "You are a professional translator. Translate the text accurately to the target language, preserving meaning and nuance. Return only the translation.",
            userPromptTemplate = "Translate this to {language}:\n\n{text}",
            category = PromptCategory.TRANSLATE,
            icon = "🌐",
        ),
        
        // Creative category
        PresetPrompt(
            id = "brainstorm",
            title = "Brainstorm Ideas",
            description = "Generate creative ideas based on the text",
            systemPrompt = "You are a creative brainstorming partner. Generate diverse, creative ideas related to the input. Return as a numbered list.",
            userPromptTemplate = "Brainstorm ideas related to:\n\n{text}",
            category = PromptCategory.CREATIVE,
            icon = "💡",
        ),
        PresetPrompt(
            id = "write_email",
            title = "Write Email",
            description = "Draft a professional email from notes",
            systemPrompt = "You are a professional email writer. Draft a clear, well-structured email based on the notes provided. Include appropriate greeting, body, and closing. Return only the email.",
            userPromptTemplate = "Write a professional email based on these notes:\n\n{text}",
            category = PromptCategory.CREATIVE,
            icon = "📧",
        ),
        PresetPrompt(
            id = "write_social",
            title = "Social Media Post",
            description = "Create engaging social media content",
            systemPrompt = "You are a social media expert. Create an engaging social media post based on the input. Include relevant hashtags. Return only the post.",
            userPromptTemplate = "Create a social media post about:\n\n{text}",
            category = PromptCategory.CREATIVE,
            icon = "📱",
        ),
    )
    
    fun getById(id: String): PresetPrompt? = BuiltIn.firstOrNull { it.id == id }
    
    fun getByCategory(category: PromptCategory): List<PresetPrompt> =
        BuiltIn.filter { it.category == category }
}
