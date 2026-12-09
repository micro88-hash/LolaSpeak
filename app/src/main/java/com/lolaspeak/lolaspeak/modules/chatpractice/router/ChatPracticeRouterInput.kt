package com.lolaspeak.lolaspeak.modules.chatpractice.router

import android.content.Intent
import androidx.activity.result.ActivityResultLauncher
import com.lolaspeak.lolaspeak.modules.words.model.WordsCollectionKind
import com.lolaspeak.lolaspeak.networking.model.practice.WordIndex

interface ChatPracticeRouterInput {

    fun close()

    fun openFavoritesScreen(
        phraseId: Int,
        phraseText: String,
        translation: String,
        chatDifficulty: String,
        topicId: Int,
        speakerName: String,
        wordsCollectionKind: WordsCollectionKind,
        wordsUserPackId: Int
    )

    fun openFreeSpeakingRewardScreen(
        launcher: ActivityResultLauncher<Intent>,
        score: Int,
        totalTasks: Int,
        completedTasks: Int,
        wordsSpoken: Int,
        nativeness: Int,
        level: String,
        available: Boolean
    )

    fun openGrammarSuggestions(
        recognizedText: String,
        correctedText: String,
        mistakeIndices: List<WordIndex>,
        improvedIndices: List<WordIndex>
    )

    fun openGuidedSpeakingRewardScreen(
        launcher: ActivityResultLauncher<Intent>,
        score: Int,
        phrasesCount: Int,
        correctMeaning: Int,
        correctGrammar: Int
    )

    fun openIssueReportModal(chatId: Int, chatDifficulty: String, isFreeSpeaking: Boolean)

    fun openLanguagesScreen(launcher: ActivityResultLauncher<Intent>)

    fun openReadingChatRewardScreen(
        launcher: ActivityResultLauncher<Intent>,
        quality: Int,
        chatId: Int,
        challengeId: Int?,
        showGuidedSpeakingButton: Boolean
    )

    fun openWatchVideo(watchVideoId: Int, showFavorites: Boolean)

    fun openWordsCollectionSelector(launcher: ActivityResultLauncher<Intent>)
}
