package com.lolaspeak.lolaspeak.modules.favoritesadd.presenter

import com.lolaspeak.lolaspeak.modules.favoritesadd.activity.FavoritesAddActivityInput
import com.lolaspeak.lolaspeak.modules.favoritesadd.model.SelectableWordItem
import com.lolaspeak.lolaspeak.modules.favoritesadd.model.SentenceToWordsItem
import java.lang.ref.WeakReference

class FavoritesAddPresenter(
    private val activity: WeakReference<FavoritesAddActivityInput>
) : FavoritesAddPresenterInput {

    override fun close() {
        activity.get()?.close()
    }

    override fun presentLoaderState(visible: Boolean) {
        activity.get()?.displayLoaderState(visible)
    }

    override fun presentPlay(text: String) {
        activity.get()?.displayPlay(text)
    }

    override fun presentStop() {
        activity.get()?.displayStop()
    }

    override fun presentAddRemoveButtons(isAdded: Boolean) {
        activity.get()?.displayAddRemoveButtons(isAdded)
    }

    override fun presentWords(words: List<SentenceToWordsItem>, showTranslation: Boolean) {
        activity.get()?.displayWords(words, showTranslation)
    }

    override fun presentPhraseText(phraseText: String, selectableWordItems: List<SelectableWordItem>) {
        activity.get()?.displayPhraseText(phraseText, selectableWordItems)
    }

    override fun presentWordCard(position: Int, isAdded: Boolean) {
        activity.get()?.displayWordCard(position, isAdded)
    }

    override fun presentPlayButtons() {
        activity.get()?.displayPlayButtons()
    }

    override fun presentWordStopButton(position: Int) {
        activity.get()?.displayWordStopButton(position)
    }

    override fun presentWordByIndex(position: Int) {
        activity.get()?.displayWordByIndex(position)
    }
}
