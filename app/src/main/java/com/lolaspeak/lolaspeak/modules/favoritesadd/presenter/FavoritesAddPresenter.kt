package com.lolaspeak.lolaspeak.modules.favoritesadd.presenter

import com.lolaspeak.lolaspeak.modules.favoritesadd.activity.FavoritesAddActivityInput
import com.lolaspeak.lolaspeak.modules.favoritesadd.model.SelectableWordItem
import com.lolaspeak.lolaspeak.modules.favoritesadd.model.SentenceToWordsItem
import java.lang.ref.WeakReference
import java.util.List
class FavoritesAddPresenter : FavoritesAddPresenterInput {
    private var xi: ,
    fun FavoritesAddPresenter(activity: WeakReference<FavoritesAddActivityInput>): public {
        activity = activity
    }
    fun close(): Unit {
        val favoritesAddActivityInput: FavoritesAddActivityInput = activity.get()
        if (favoritesAddActivityInput != null) {
        favoritesAddActivityInput.close()
    }
    fun presentLoaderState(visible: Boolean): Unit {
        val favoritesAddActivityInput: FavoritesAddActivityInput = activity.get()
        if (favoritesAddActivityInput != null) {
        favoritesAddActivityInput.displayLoaderState(visible)
    }
    fun presentPlay(text: String): Unit {
        val favoritesAddActivityInput: FavoritesAddActivityInput = activity.get()
        if (favoritesAddActivityInput != null) {
        favoritesAddActivityInput.displayPlay(text)
    }
    fun presentStop(): Unit {
        val favoritesAddActivityInput: FavoritesAddActivityInput = activity.get()
        if (favoritesAddActivityInput != null) {
        favoritesAddActivityInput.displayStop()
    }
    fun presentAddRemoveButtons(isAdded: Boolean): Unit {
        val favoritesAddActivityInput: FavoritesAddActivityInput = activity.get()
        if (favoritesAddActivityInput != null) {
        favoritesAddActivityInput.displayAddRemoveButtons(isAdded)
    }
    fun presentWords(words: List<SentenceToWordsItem>, showTranslation: Boolean): Unit {
        val favoritesAddActivityInput: FavoritesAddActivityInput = activity.get()
        if (favoritesAddActivityInput != null) {
        favoritesAddActivityInput.displayWords(words, showTranslation)
    }
    fun presentPhraseText(phraseText: String, selectableWordItems: List<SelectableWordItem>): Unit {
        val favoritesAddActivityInput: FavoritesAddActivityInput = activity.get()
        if (favoritesAddActivityInput != null) {
        favoritesAddActivityInput.displayPhraseText(phraseText, selectableWordItems)
    }
    fun presentWordCard(position: Int, isAdded: Boolean): Unit {
        val favoritesAddActivityInput: FavoritesAddActivityInput = activity.get()
        if (favoritesAddActivityInput != null) {
        favoritesAddActivityInput.displayWordCard(position, isAdded)
    }
    fun presentPlayButtons(): Unit {
        val favoritesAddActivityInput: FavoritesAddActivityInput = activity.get()
        if (favoritesAddActivityInput != null) {
        favoritesAddActivityInput.displayPlayButtons()
    }
    fun presentWordStopButton(position: Int): Unit {
        val favoritesAddActivityInput: FavoritesAddActivityInput = activity.get()
        if (favoritesAddActivityInput != null) {
        favoritesAddActivityInput.displayWordStopButton(position)
    }
    fun presentWordByIndex(position: Int): Unit {
        val favoritesAddActivityInput: FavoritesAddActivityInput = activity.get()
        if (favoritesAddActivityInput != null) {
        favoritesAddActivityInput.displayWordByIndex(position)
    }
}
