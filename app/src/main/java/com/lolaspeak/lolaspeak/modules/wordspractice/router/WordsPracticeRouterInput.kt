package com.lolaspeak.lolaspeak.modules.wordspractice.router

import android.content.Intent
import androidx.activity.result.ActivityResultLauncher

interface WordsPracticeRouterInput {
    fun close()
    fun openWordsIssueReportModal(contentId: Int, extendedType: String, extendedContent: String)
    fun openGrammarIssueReportModal(contentId: Int)
    fun openRewardScreen(
        launcher: ActivityResultLauncher<Intent>,
        words: List<Int>,
        correctAmount: Int,
        exercisesAmount: Int,
        wordsLearnedBeforePractice: Int,
        wordsInProgressBeforePractice: Int,
    )
    fun openGrammarRewardScreen(
        launcher: ActivityResultLauncher<Intent>,
        quality: Int,
        nextPracticeAvailable: Boolean,
    )
    fun openCantSpeakHint()
    fun openLanguagesScreen(launcher: ActivityResultLauncher<Intent>)
    fun openTheory(theoryId: Int)
}
