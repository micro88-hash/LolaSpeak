package com.lolaspeak.lolaspeak.modules.favoritesadd.presenter

import com.lolaspeak.lolaspeak.modules.favoritesadd.model.SelectableWordItem
import com.lolaspeak.lolaspeak.modules.favoritesadd.model.SentenceToWordsItem
import java.util.List
interface FavoritesAddPresenterInput {

    fun close(): Unit
    fun presentAddRemoveButtons(isAdded: Boolean): Unit
    fun presentLoaderState(visible: Boolean): Unit
    fun presentPhraseText(phraseText: String, selectableWordItems: List<SelectableWordItem>): Unit
    fun presentPlay(text: String): Unit
    fun presentPlayButtons(): Unit
    fun presentStop(): Unit
    fun presentWordByIndex(position: Int): Unit
    fun presentWordCard(position: Int, isAdded: Boolean): Unit
    fun presentWordStopButton(position: Int): Unit
    fun presentWords(words: List<SentenceToWordsItem>, showTranslation: Boolean): Unit
}
