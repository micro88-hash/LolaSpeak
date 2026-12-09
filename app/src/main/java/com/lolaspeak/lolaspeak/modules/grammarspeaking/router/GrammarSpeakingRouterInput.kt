package com.lolaspeak.lolaspeak.modules.grammarspeaking.router

import android.content.Intent
import androidx.activity.result.ActivityResultLauncher
import com.lolaspeak.lolaspeak.modules.words.model.WordsCollectionKind

interface GrammarSpeakingRouterInput {
    fun close()
    fun openLanguagesScreen(launcher: ActivityResultLauncher<Intent>)
    fun openWordsCollectionSelector(launcher: ActivityResultLauncher<Intent>)
    fun openFavoritesScreen(
        phraseText: String,
        wordsCollectionKind: WordsCollectionKind,
        wordsUserPackId: Int
    )
    fun openRewardScreen(
        launcher: ActivityResultLauncher<Intent>,
        quality: Int,
        nextPracticeAvailable: Boolean
    )
    fun openGrammar(
        sentence: String,
        targetSentence: String,
        grammarTask: String,
        assignmentText: String
    )
    fun openIssueReportModal(grammarSpeakingId: Int)
    fun openTheory(theoryId: Int, isAiContent: Boolean)
}
