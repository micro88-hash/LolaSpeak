package com.lolaspeak.lolaspeak.modules.favoritesadd.presenter

import com.lolaspeak.lolaspeak.modules.favoritesadd.model.SelectableWordItem
import com.lolaspeak.lolaspeak.modules.favoritesadd.model.SentenceToWordsItem

interface FavoritesAddPresenterInput {
    fun close()
    fun presentLoaderState(visible: Boolean)
    fun presentPlay(text: String)
    fun presentStop()
    fun presentAddRemoveButtons(isAdded: Boolean)
    fun presentWords(words: List<SentenceToWordsItem>, showTranslation: Boolean)
    fun presentPhraseText(phraseText: String, selectableWordItems: List<SelectableWordItem>)
    fun presentWordCard(position: Int, isAdded: Boolean)
    fun presentPlayButtons()
    fun presentWordStopButton(position: Int)
    fun presentWordByIndex(position: Int)
}
