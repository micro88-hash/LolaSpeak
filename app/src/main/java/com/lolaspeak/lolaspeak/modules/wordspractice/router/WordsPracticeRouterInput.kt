package com.lolaspeak.lolaspeak.modules.wordspractice.router

import android.content.Intent
import androidx.activity.result.ActivityResultLauncher
import java.util.List
interface WordsPracticeRouterInput {

    fun close(): Unit
    fun openCantSpeakHint(): Unit
    fun openGrammarIssueReportModal(contentId: Int): Unit
    fun openGrammarRewardScreen(launcher: ActivityResultLauncher<Intent>, quality: Int, nextPracticeAvailable: Boolean): Unit
    fun openLanguagesScreen(launcher: ActivityResultLauncher<Intent>): Unit
    fun openRewardScreen(launcher: ActivityResultLauncher<Intent>, words: List<Integer>, correctAmount: Int, exercisesAmount: Int, wordsLearnedBeforePractice: Int, wordsInProgressBeforePractice: Int): Unit
    fun openTheory(theoryId: Int): Unit
    fun openWordsIssueReportModal(contentId: Int, extendedType: String, extendedContent: String): Unit
}
