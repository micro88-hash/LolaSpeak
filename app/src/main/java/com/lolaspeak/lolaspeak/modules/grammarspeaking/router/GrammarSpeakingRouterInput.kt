package com.lolaspeak.lolaspeak.modules.grammarspeaking.router

import android.content.Intent
import androidx.activity.result.ActivityResultLauncher
import com.lolaspeak.lolaspeak.modules.words.model.WordsCollectionKind
interface GrammarSpeakingRouterInput {

    fun close(): Unit
    fun openFavoritesScreen(phraseText: String, wordsCollectionKind: WordsCollectionKind, wordsUserPackId: Int): Unit
    fun openGrammar(sentence: String, targetSentence: String, grammarTask: String, assignmentText: String): Unit
    fun openIssueReportModal(grammarSpeakingId: Int): Unit
    fun openLanguagesScreen(launcher: ActivityResultLauncher<Intent>): Unit
    fun openRewardScreen(launcher: ActivityResultLauncher<Intent>, quality: Int, nextPracticeAvailable: Boolean): Unit
    fun openTheory(theoryId: Int, isAiContent: Boolean): Unit
    fun openWordsCollectionSelector(launcher: ActivityResultLauncher<Intent>): Unit
}
