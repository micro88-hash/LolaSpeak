package com.lolaspeak.lolaspeak.modules.readingchats.model

import com.lolaspeak.lolaspeak.networking.model.speak.ReadingChatPreview
import com.lolaspeak.lolaspeak.networking.model.speak.ReadingChatPreviewProgress

class ChatPreviewItem(
    val id: Int,
    val title: String,
    val cover: String,
    var preview: String,
    val previewFirstFrame: String,
    private val progress: List<ReadingChatPreviewProgress>,
    val available: Boolean
) {
    constructor(model: ReadingChatPreview) : this(
        id = model.id,
        title = model.title,
        cover = model.cover ?: "",
        preview = model.preview ?: "",
        previewFirstFrame = model.previewFirstFrame ?: "",
        progress = model.progress,
        available = model.available
    )

    fun getIsStarted(difficulty: ChatDifficulty): Boolean {
        if (difficulty == ChatDifficulty.GUIDED_SPEAKING) {
            return progress.find { it.isGuidedSpeaking } != null
        }
        return progress.find {
            it.englishLevel == difficulty.toString() && !it.isGuidedSpeaking
        } != null
    }

    fun getIsCompleted(difficulty: ChatDifficulty): Boolean {
        if (difficulty == ChatDifficulty.GUIDED_SPEAKING) {
            return progress.find { it.isGuidedSpeaking }?.completed ?: false
        }
        return progress.find {
            it.englishLevel == difficulty.toString() && !it.isGuidedSpeaking
        }?.completed ?: false
    }

    fun getQuality(difficulty: ChatDifficulty): Float {
        if (difficulty == ChatDifficulty.GUIDED_SPEAKING) {
            return progress.find { it.isGuidedSpeaking }?.quality ?: 0f
        }
        return progress.find {
            it.englishLevel == difficulty.toString() && !it.isGuidedSpeaking
        }?.quality ?: 0f
    }
}
