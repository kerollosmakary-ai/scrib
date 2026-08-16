package dev.thaulow.scrib.ai

import javax.inject.Singleton

@Singleton
class PresetPromptRepository {

    fun getAllPresets(): List<PresetPrompt> = listOf(
        PresetPrompt(
            id = "summarize",
            name = "Summarize",
            prompt = "Summarize the following text in 3-5 bullet points. Keep it concise and capture the key points.",
            category = "General"
        ),
        PresetPrompt(
            id = "explain",
            name = "Explain Simply",
            prompt = "Explain the following text in simple terms as if explaining to a 12-year-old. Use analogies where helpful.",
            category = "General"
        ),
        PresetPrompt(
            id = "rewrite",
            name = "Rewrite & Improve",
            prompt = "Rewrite the following text to improve clarity, flow, and readability while preserving the original meaning.",
            category = "Writing"
        ),
        PresetPrompt(
            id = "fix_grammar",
            name = "Fix Grammar",
            prompt = "Fix any grammar, spelling, or punctuation errors in the following text. Do not change the meaning or style.",
            category = "Writing"
        ),
        PresetPrompt(
            id = "change_tone",
            name = "Change Tone",
            prompt = "Rewrite the following text in a more professional and formal tone.",
            category = "Writing"
        ),
        PresetPrompt(
            id = "extract_tasks",
            name = "Extract Tasks",
            prompt = "Extract all actionable tasks and to-dos from the following text. Format as a checklist.",
            category = "Productivity"
        ),
        PresetPrompt(
            id = "code_explain",
            name = "Explain Code",
            prompt = "Explain what the following code does, line by line. Include time/space complexity if applicable.",
            category = "Coding"
        ),
        PresetPrompt(
            id = "code_review",
            name = "Code Review",
            prompt = "Review the following code for bugs, performance issues, and best practices. Suggest improvements.",
            category = "Coding"
        ),
        PresetPrompt(
            id = "translate",
            name = "Translate",
            prompt = "Translate the following text to English. Preserve formatting and technical terms.",
            category = "Language"
        )
    )
}
