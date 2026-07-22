package com.lolaspeak.lolaspeak.modules.studybuddy.router

import android.content.Intent
import androidx.activity.result.ActivityResultLauncher
import com.lolaspeak.lolaspeak.modules.studybuddyreward.model.StudyBuddyResultItem
import com.lolaspeak.lolaspeak.modules.words.model.WordsCollectionKind
import com.lolaspeak.lolaspeak.networking.model.practice.WordIndex

interface StudyBuddyRouterInput {

    fun close(): Unit
    fun openFavoritesScreen(
        phraseText: String,
        wordsCollectionKind: WordsCollectionKind,
        wordsUserPackId: Int
    ): Unit
    fun openIssueReportModal(wordId: Int?, phraseId: Int?): Unit
    fun openMistakeDetails(
        originalText: String,
        originalTextEnglish: String,
        recognizedText: String,
        correctedText: String,
        mistakeIndices: List<WordIndex>,
        improvedIndices: List<WordIndex>,
        incorrectMeaning: Boolean
    ): Unit
    fun openRewardScreen(
        launcher: ActivityResultLauncher<Intent>,
        resultItems: List<StudyBuddyResultItem>
    ): Unit
    fun openWordsCollectionSelector(launcher: ActivityResultLauncher<Intent>): Unit
}
