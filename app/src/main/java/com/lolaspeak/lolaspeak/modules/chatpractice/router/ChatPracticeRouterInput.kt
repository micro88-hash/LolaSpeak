package com.lolaspeak.lolaspeak.modules.chatpractice.router

import android.content.Intent
import androidx.activity.result.ActivityResultLauncher
import com.lolaspeak.lolaspeak.modules.words.model.WordsCollectionKind
import com.lolaspeak.lolaspeak.networking.model.practice.WordIndex
import java.util.List
interface ChatPracticeRouterInput {

    fun close(): Unit
    fun openFavoritesScreen(phraseId: Int, phraseText: String, translation: String, chatDifficulty: String, topicId: Int, speakerName: String, wordsCollectionKind: WordsCollectionKind, wordsUserPackId: Int): Unit
    fun openFreeSpeakingRewardScreen(launcher: ActivityResultLauncher<Intent>, score: Int, totalTasks: Int, completedTasks: Int, wordsSpoken: Int, nativeness: Int, level: String, available: Boolean): Unit
    fun openGrammarSuggestions(recognizedText: String, correctedText: String, mistakeIndices: List<WordIndex>, improvedIndices: List<WordIndex>): Unit
    fun openGuidedSpeakingRewardScreen(launcher: ActivityResultLauncher<Intent>, score: Int, phrasesCount: Int, correctMeaning: Int, correctGrammar: Int): Unit
    fun openIssueReportModal(chatId: Int, chatDifficulty: String, isFreeSpeaking: Boolean): Unit
    fun openLanguagesScreen(launcher: ActivityResultLauncher<Intent>): Unit
    fun openReadingChatRewardScreen(launcher: ActivityResultLauncher<Intent>, quality: Int, chatId: Int, challengeId: Integer, showGuidedSpeakingButton: Boolean): Unit
    fun openWatchVideo(watchVideoId: Int, showFavorites: Boolean): Unit
    fun openWordsCollectionSelector(launcher: ActivityResultLauncher<Intent>): Unit
}
