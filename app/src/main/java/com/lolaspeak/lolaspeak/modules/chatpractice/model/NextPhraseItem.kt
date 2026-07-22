package com.lolaspeak.lolaspeak.modules.chatpractice.model

import com.lolaspeak.lolaspeak.extensions.cleaned
import com.lolaspeak.lolaspeak.modules.readingchats.model.ChatDifficulty
import com.lolaspeak.lolaspeak.networking.model.chatpractice.ChatPhrase
import kotlin.math.ceil
import kotlin.random.Random

data class NextPhraseItem(
    val id: Int,
    val phraseId: Int,
    val text: String,
    val translation: String,
    val transcription: String,
    val targetSymbols: List<String>,
    val audioSource: String,
    val imageSource: String,
    val contentType: ChatPhraseContentType,
    val linkingType: String,
    val maxMicrophoneDurationMillis: Int,
    val showFavorites: Boolean,
    val translationsEnabled: Boolean,
    private val difficulty: ChatDifficulty
) {
    val serviceTargetText: String
        get() = if (contentType == ChatPhraseContentType.PRONUNCIATION) {
            transcription
        } else {
            text
        }

    fun calculatePhraseTimeout(phonemesPerSecond: Int): Long {
        if (maxMicrophoneDurationMillis != 0) {
            return maxMicrophoneDurationMillis.toLong()
        }
        val seconds = ceil((serviceTargetText.length.toFloat() / phonemesPerSecond).toDouble())
            .toFloat()
            .toLong()
        return seconds * 1000L + 2000L
    }

    fun calculateEndOfSpeechTimeout(endOfSpeechTimeout: Long): Long {
        if (isFreeSpeaking() || isGuidedSpeaking()) {
            return 0L
        }
        return endOfSpeechTimeout
    }

    fun isSpeechRecognition(): Boolean {
        return contentType == ChatPhraseContentType.SPEECH_RECOGNITION &&
            difficulty != ChatDifficulty.GUIDED_SPEAKING
    }

    fun isGuidedSpeaking(): Boolean {
        return difficulty == ChatDifficulty.GUIDED_SPEAKING
    }

    fun isFreeSpeaking(): Boolean {
        return contentType == ChatPhraseContentType.FREE_SPEAKING
    }

    constructor(
        chatPhrase: ChatPhrase,
        translationsEnabled: Boolean,
        showFavorites: Boolean,
        difficulty: ChatDifficulty,
    ) : this(
        id = chatPhrase.id,
        phraseId = chatPhrase.pronunciation.id,
        text = chatPhrase.content.textSource ?: "",
        translation = if (translationsEnabled) {
            chatPhrase.content.textLocalized ?: ""
        } else {
            ""
        },
        transcription = chatPhrase.content.transcription?.cleaned ?: "",
        targetSymbols = chatPhrase.content.targetSymbols,
        audioSource = chatPhrase.content.audioSource ?: "",
        imageSource = chatPhrase.content.coverSource ?: "",
        contentType = ChatPhraseContentType.parse(chatPhrase.contentType),
        linkingType = chatPhrase.content.linkingType ?: "",
        maxMicrophoneDurationMillis = chatPhrase.maxMicrophoneDurationMillis ?: 0,
        showFavorites = showFavorites,
        translationsEnabled = translationsEnabled,
        difficulty = difficulty,
    )

    companion object {
        val EMPTY = NextPhraseItem(
            id = 0,
            phraseId = 0,
            text = "",
            translation = "",
            transcription = "",
            targetSymbols = emptyList(),
            audioSource = "",
            imageSource = "",
            contentType = ChatPhraseContentType.UNDEFINED,
            linkingType = "",
            maxMicrophoneDurationMillis = 0,
            showFavorites = true,
            translationsEnabled = false,
            difficulty = ChatDifficulty.BEGINNER,
        )

        fun createFreeSpeakingNextPhrase(maxRecordingDurationMs: Int): NextPhraseItem {
            return NextPhraseItem(
                id = Random.nextInt(Int.MIN_VALUE, 0),
                phraseId = 0,
                text = "",
                translation = "",
                transcription = "",
                targetSymbols = emptyList(),
                audioSource = "",
                imageSource = "",
                contentType = ChatPhraseContentType.FREE_SPEAKING,
                linkingType = "",
                maxMicrophoneDurationMillis = maxRecordingDurationMs,
                showFavorites = true,
                translationsEnabled = false,
                difficulty = ChatDifficulty.BEGINNER,
            )
        }
    }
}
