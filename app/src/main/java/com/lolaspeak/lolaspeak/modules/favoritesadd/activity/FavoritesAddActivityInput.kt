package com.lolaspeak.lolaspeak.modules.favoritesadd.activity

import com.lolaspeak.lolaspeak.modules.favoritesadd.model.SelectableWordItem
import com.lolaspeak.lolaspeak.modules.favoritesadd.model.SentenceToWordsItem

interface FavoritesAddActivityInput {
    fun close()
    fun displayLoaderState(visible: Boolean)
    fun displayPlay(text: String)
    fun displayStop()
    fun displayAddRemoveButtons(isAdded: Boolean)
    fun displayWords(words: List<SentenceToWordsItem>, showTranslation: Boolean)
    fun displayPhraseText(phraseText: String, selectableWordItems: List<SelectableWordItem>)
    fun displayWordCard(position: Int, isAdded: Boolean)
    fun displayPlayButtons()
    fun displayWordStopButton(position: Int)
    fun displayWordByIndex(position: Int)
}
