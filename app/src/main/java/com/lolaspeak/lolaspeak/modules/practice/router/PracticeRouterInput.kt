package com.lolaspeak.lolaspeak.modules.practice.router

import android.content.Intent
import androidx.activity.result.ActivityResultLauncher
import com.lolaspeak.lolaspeak.modules.favoritesadd.model.FavoritesWordsAddedSource
import com.lolaspeak.lolaspeak.modules.words.model.WordsCollectionKind

interface PracticeRouterInput {
    fun finishEpisode()
    fun goToReward(
        launcher: ActivityResultLauncher<Intent>,
        episodeId: Int,
        episodeName: String,
        quality: Int,
        isOscarMode: Boolean,
        improveEpisodesPronunciation: Boolean,
        episodesCount: Int,
        finishedEpisodesCount: Int,
        courseTitle: String,
        pronunciationScore: Int,
        smoothness: Int,
        intonation: Int
    )
    fun openFavoritesScreen(
        launcher: ActivityResultLauncher<Intent>,
        phraseId: Int,
        phraseText: String,
        phraseTranslation: String,
        wordsAddedSource: FavoritesWordsAddedSource,
        episodeId: Int,
        courseName: String,
        wordsCollectionKind: WordsCollectionKind,
        wordsUserPackId: Int
    )
    fun openIssueReportModal(episodeId: Int)
    fun openWordsCollectionSelector(launcher: ActivityResultLauncher<Intent>)
}
