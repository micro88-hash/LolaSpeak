package com.lolaspeak.lolaspeak.modules.tips.router

import android.content.Intent
import androidx.activity.result.ActivityResultLauncher
import com.lolaspeak.lolaspeak.modules.favoritesadd.model.FavoritesWordsAddedSource
import com.lolaspeak.lolaspeak.modules.feedback.model.IssueReportSource
import com.lolaspeak.lolaspeak.modules.words.model.WordsCollectionKind

interface TipsRouterInput {
    fun closeModule()
    fun openIssueReportModal(tipId: Int, contentType: IssueReportSource)
    fun openFavoritesScreen(
        launcher: ActivityResultLauncher<Intent>,
        phraseId: Int,
        phraseText: String,
        phraseTranslation: String,
        wordsAddedSource: FavoritesWordsAddedSource,
        tipId: Int,
        episodeId: Int,
        wordsCollectionKind: WordsCollectionKind,
        wordsUserPackId: Int,
    )
    fun openWordsCollectionSelector(launcher: ActivityResultLauncher<Intent>)
}
