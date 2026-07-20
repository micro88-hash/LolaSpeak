package com.lolaspeak.lolaspeak.modules.pronunciation.router

import android.content.Intent
import androidx.activity.result.ActivityResultLauncher
import com.lolaspeak.lolaspeak.modules.favoritesadd.model.FavoritesWordsAddedSource
import com.lolaspeak.lolaspeak.modules.words.model.WordsCollectionKind
import com.lolaspeak.lolaspeak.networking.model.pronunciation.TranscriptionElement

interface PronunciationRouterInput {
    fun close()
    fun openIssueReportModal(phraseId: Int)
    fun openPronunciationDetails(
        phraseText: String,
        phraseId: Int,
        phraseTranscription: String,
        pronunciationResults: List<Float>,
        sensitivity: Int,
        transcriptionElements: ArrayList<TranscriptionElement>,
    )
    fun openFavoritesAdd(
        phraseId: Int,
        phraseText: String,
        translation: String,
        wordsAddedSource: FavoritesWordsAddedSource,
        packId: Int,
        episodeId: Int,
        wordsCollectionKind: WordsCollectionKind,
        wordsUserPackId: Int,
    )
    fun openWordsCollectionSelector(launcher: ActivityResultLauncher<Intent>)
}
