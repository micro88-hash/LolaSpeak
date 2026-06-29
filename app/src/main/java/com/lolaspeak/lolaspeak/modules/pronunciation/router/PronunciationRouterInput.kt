package com.lolaspeak.lolaspeak.modules.pronunciation.router

import android.content.Intent
import androidx.activity.result.ActivityResultLauncher
import com.lolaspeak.lolaspeak.modules.favoritesadd.model.FavoritesWordsAddedSource
import com.lolaspeak.lolaspeak.modules.words.model.WordsCollectionKind
import com.lolaspeak.lolaspeak.networking.model.pronunciation.TranscriptionElement
import java.util.ArrayList
import java.util.List
interface PronunciationRouterInput {

    fun close(): Unit
    fun openFavoritesAdd(phraseId: Int, phraseText: String, translation: String, wordsAddedSource: FavoritesWordsAddedSource, packId: Int, episodeId: Int, wordsCollectionKind: WordsCollectionKind, wordsUserPackId: Int): Unit
    fun openIssueReportModal(phraseId: Int): Unit
    fun openPronunciationDetails(phraseText: String, phraseId: Int, phraseTranscription: String, pronunciationResults: List<Float>, sensitivity: Int, transcriptionElements: ArrayList<TranscriptionElement>): Unit
    fun openWordsCollectionSelector(launcher: ActivityResultLauncher<Intent>): Unit
}
