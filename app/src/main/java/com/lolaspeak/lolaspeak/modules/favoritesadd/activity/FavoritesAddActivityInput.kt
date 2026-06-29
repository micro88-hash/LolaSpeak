package com.lolaspeak.lolaspeak.modules.favoritesadd.activity

import com.lolaspeak.lolaspeak.modules.favoritesadd.model.SelectableWordItem
import com.lolaspeak.lolaspeak.modules.favoritesadd.model.SentenceToWordsItem
import java.util.List
interface FavoritesAddActivityInput {

    fun close(): Unit
    fun displayAddRemoveButtons(isAdded: Boolean): Unit
    fun displayLoaderState(visible: Boolean): Unit
    fun displayPhraseText(phraseText: String, selectableWordItems: List<SelectableWordItem>): Unit
    fun displayPlay(text: String): Unit
    fun displayPlayButtons(): Unit
    fun displayStop(): Unit
    fun displayWordByIndex(position: Int): Unit
    fun displayWordCard(position: Int, isAdded: Boolean): Unit
    fun displayWordStopButton(position: Int): Unit
    fun displayWords(words: List<SentenceToWordsItem>, showTranslation: Boolean): Unit
}
