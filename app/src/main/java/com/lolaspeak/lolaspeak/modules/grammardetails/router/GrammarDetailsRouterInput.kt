package com.lolaspeak.lolaspeak.modules.grammardetails.router

import android.content.Intent
import androidx.activity.result.ActivityResultLauncher
import com.lolaspeak.lolaspeak.modules.words.model.WordsCollectionKind

interface GrammarDetailsRouterInput {
    fun close()
    fun openWordsCollectionSelector(launcher: ActivityResultLauncher<Intent>)
    fun openFavoritesScreen(
        phraseText: String,
        wordsCollectionKind: WordsCollectionKind,
        wordsUserPackId: Int
    )
}
