package com.lolaspeak.lolaspeak.modules.chatpractice.model

import com.lolaspeak.lolaspeak.modules.readingchats.model.ChatDifficulty
import com.lolaspeak.lolaspeak.networking.model.common.AlignedTextItem
import com.lolaspeak.lolaspeak.networking.model.practice.WordIndex
import com.lolaspeak.lolaspeak.services.grammar.model.GrammarResult
import com.lolaspeak.lolaspeak.services.pronunciation.model.ProcessedPronunciationResult
import kotlin.random.Random

data class ChatMessageItem(
    val id: Int,
    val phraseId: Int,
    val isUserPhrase: Boolean,
    val chatDifficulty: ChatDifficulty,
    var autoplay: Boolean = false,
    var currentState: MessageViewState = MessageViewState.MINIMIZED_VIDEO_PLAYER,
    var videoSource: String = "",
    var audioSource: String = "",
    var coverImage: String = "",
    var text: String = "",
    var guidedSpeakingHintText: String = "",
    var translation: String = "",
    var translationsEnabled: Boolean = true,
    var recognizedIndices: List<WordIndex> = emptyList(),
    var pronunciationResult: ProcessedPronunciationResult? = null,
    var grammarResult: GrammarResult? = null,
    val contentType: ChatPhraseContentType,
    val quality: Float = 0f,
    var alignedTextItems: List<AlignedTextItem> = emptyList(),
    var watchVideoId: Int = 0,
    var watchVideoDuration: Float = 0f,
    val showFavorites: Boolean = false,
    val partnerMessageTheme: PartnerMessageTheme = PartnerMessageTheme.DEFAULT,
    var freeSpeakingCompletedTasksCount: Int = 0,
    val freeSpeakingPartnerImage: String = "",
    var showAudioOnly: Boolean = false,
    /** On-device voice that says a partner line offline (its video is a CDN file), see OfflineAudio.partnerVoice. */
    var voice: String = "MALE",
) {
    val messageWords: List<String>
        get() = text.split(" ")

    companion object {
        fun createNewMessage(
            contentType: ChatPhraseContentType,
            chatDifficulty: ChatDifficulty,
            translationsEnabled: Boolean,
        ): ChatMessageItem {
            return ChatMessageItem(
                id = Random.nextInt(Int.MIN_VALUE, 0),
                phraseId = 0,
                isUserPhrase = false,
                chatDifficulty = chatDifficulty,
                translationsEnabled = translationsEnabled,
                contentType = contentType,
            )
        }
    }
}
