package com.lolaspeak.lolaspeak.modules.favoritesadd.interactor

import android.os.Handler
import android.os.Looper
import android.util.Log
import com.lolaspeak.lolaspeak.modules.favoritesadd.model.FavoritesWordsAddedSource
import com.lolaspeak.lolaspeak.modules.favoritesadd.model.SelectableWordItem
import com.lolaspeak.lolaspeak.modules.favoritesadd.model.SentenceToWordsItem
import com.lolaspeak.lolaspeak.modules.favoritesadd.networking.FavoritesAddNetworkingInput
import com.lolaspeak.lolaspeak.modules.favoritesadd.presenter.FavoritesAddPresenterInput
import com.lolaspeak.lolaspeak.modules.words.model.WordsCollectionKind
import com.lolaspeak.lolaspeak.modules.wordslist.networking.WordsListNetworkingInput
import com.lolaspeak.lolaspeak.services.analytics.internal_v2.InternalAnalyticsV2Input
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.MixpanelAnalyticsInput
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.model.AddWordsCollectionKind
import com.lolaspeak.lolaspeak.services.localstorage.LocalStorageInput
import kotlinx.coroutines.CoroutineExceptionHandler
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.MainScope
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import org.json.JSONException
import org.json.JSONObject
import java.util.Locale

class FavoritesAddInteractor(
    private val presenter: FavoritesAddPresenterInput,
    private val favoritesAddNetworking: FavoritesAddNetworkingInput,
    private val wordsListNetworking: WordsListNetworkingInput,
    private val localStorage: LocalStorageInput,
    private val mixpanelAnalytics: MixpanelAnalyticsInput,
    private val internalAnalyticsV2: InternalAnalyticsV2Input,
    private var phraseText: String,
    private val phraseTranslation: String,
    private val phraseId: Int?,
    private val englishLevel: String?,
    private val wordsAddedSource: FavoritesWordsAddedSource,
    private val topicId: Int,
    private val speakerName: String,
    private val packId: Int,
    private val episodeId: Int,
    private val courseName: String,
    private val tipId: Int,
    private val wordsCollectionKind: WordsCollectionKind,
    private val wordsUserPackId: Int
) : FavoritesAddInteractorInput, CoroutineScope by MainScope() {

    private var wordItems: List<SentenceToWordsItem> = emptyList()
    private val currentWordItem: SentenceToWordsItem?
        get() = wordItems.getOrNull(currentWordIndex)
    private val selectableWordItems: MutableList<SelectableWordItem> = ArrayList()
    private var currentWordIndex: Int = 0

    private companion object {
        const val TAG = "FavoritesAdd"
    }

    /**
     * Nothing thrown inside these coroutines may reach the thread's uncaught-exception handler: that kills the app.
     * A failed load closes the screen, a failed add / remove puts the buttons back.
     */
    private val loadFailureHandler = CoroutineExceptionHandler { _, e ->
        Log.e(TAG, "loading the words failed", e)
        Handler(Looper.getMainLooper()).post { close() }
    }
    private val actionFailureHandler = CoroutineExceptionHandler { _, e ->
        Log.e(TAG, "adding / removing the word failed", e)
        Handler(Looper.getMainLooper()).post { presenter.presentAddRemoveButtons(currentWordItem?.isAdded == true) }
    }

    override fun initialize() {
        if (phraseText.isNotEmpty()) {
            phraseText = Regex("\\s+").replace(phraseText, " ")
            launch(Dispatchers.IO + loadFailureHandler) {
                val sentenceToWordsResponse = favoritesAddNetworking.sentenceToWords(
                    phraseText,
                    phraseId,
                    englishLevel
                )
                if (sentenceToWordsResponse != null) {
                    val favoriteWordItems = sentenceToWordsResponse.data.mapIndexed { index, item ->
                        SentenceToWordsItem(item, index)
                    }
                    val sortKind = localStorage.currentWordsSortKind
                    val addedWordsListItems = when (wordsCollectionKind) {
                        WordsCollectionKind.FAVORITES ->
                            wordsListNetworking.getFavoriteWordsPack(sortKind)?.data?.map { it.word.id }
                        WordsCollectionKind.USER_PACKS ->
                            wordsListNetworking.getUserWordsPack(wordsUserPackId, sortKind)?.data?.map { it.word.id }
                        else -> null
                    } ?: emptyList()
                    favoriteWordItems.forEach { item ->
                        item.isAdded = addedWordsListItems.contains(item.id)
                    }
                    val phraseLower = phraseText.lowercase(Locale.ROOT)
                    val mutablePhrase = StringBuilder(phraseLower)
                    val multiWordPhrases = mutableListOf<SentenceToWordsItem>()
                    val singleWords = mutableListOf<SentenceToWordsItem>()
                    favoriteWordItems.forEach { item ->
                        // a lone "..." / "?!" / double space leaves an empty token: it has no place in the phrase
                        if (item.word.isBlank()) return@forEach
                        if (item.word.contains(" ")) {
                            multiWordPhrases.add(item)
                        } else {
                            singleWords.add(item)
                        }
                    }
                    data class FoundRange(
                        val start: Int,
                        val end: Int,
                        val item: SentenceToWordsItem
                    )
                    val wordsToMap = multiWordPhrases.sortedByDescending { it.word.length } +
                        singleWords.sortedByDescending { it.word.length }
                    val allRanges = mutableListOf<FoundRange>()
                    for (wordItem in wordsToMap) {
                        val wordLower = wordItem.word.lowercase(Locale.ROOT)
                        if (wordLower.isEmpty()) continue
                        var searchFrom = 0
                        while (searchFrom <= mutablePhrase.length - wordLower.length) {
                            val start = mutablePhrase.indexOf(wordLower, searchFrom)
                            if (start == -1) break
                            val end = start + wordLower.length
                            allRanges.add(FoundRange(start, end, wordItem))
                            for (i in start until end) {
                                mutablePhrase.setCharAt(i, ' ')
                            }
                            searchFrom = start + wordLower.length
                        }
                    }
                    if (allRanges.size > 1) {
                        allRanges.sortBy { it.start }
                    }
                    val wordItemsList = mutableListOf<SentenceToWordsItem>()
                    for (range in allRanges) {
                        val state = if (range.item.favorites) {
                            SelectableWordItem.State.NORMAL
                        } else {
                            SelectableWordItem.State.DISABLED
                        }
                        selectableWordItems.add(
                            SelectableWordItem(
                                state,
                                range.start,
                                range.end
                            )
                        )
                        if (range.item.favorites) {
                            wordItemsList.add(
                                range.item.copy(positionInData = selectableWordItems.size - 1)
                            )
                        }
                    }
                    wordItems = wordItemsList
                    selectableWordItems.firstOrNull { it.state != SelectableWordItem.State.DISABLED }?.state =
                        SelectableWordItem.State.SELECTED
                    withContext(Dispatchers.Main) {
                        presenter.presentAddRemoveButtons(currentWordItem?.isAdded == true)
                        presenter.presentWords(
                            wordItems,
                            localStorage.currentLanguage != "en"
                        )
                        presenter.presentPhraseText(phraseText, selectableWordItems)
                        presenter.presentLoaderState(false)
                    }
                } else {
                    withContext(Dispatchers.Main) { close() }
                }
            }
        } else {
            close()
        }
    }

    override fun close() {
        presenter.close()
    }

    override fun requestPlay() {
        presenter.presentPlayButtons()
        if (currentWordItem != null) {
            mixpanelAnalytics.FAVORITES_VOICEOVER_TAPPED(currentWordItem!!.id)
            presenter.presentPlay(currentWordItem!!.word)
            presenter.presentWordStopButton(currentWordIndex)
        }
    }

    override fun requestStop() {
        requestSpeechFinished()
        presenter.presentStop()
    }

    override fun requestSpeechFinished() {
        Handler(Looper.getMainLooper()).post {
            presenter.presentPlayButtons()
        }
    }

    override fun requestAdd() {
        launch(Dispatchers.IO + actionFailureHandler) {
            val itemToAdd = currentWordItem
            if (itemToAdd != null) {
                sendWordsAddedEvent(itemToAdd.word)
                val result = when (wordsCollectionKind) {
                    WordsCollectionKind.FAVORITES ->
                        favoritesAddNetworking.addWordToFavorites(itemToAdd.id)
                    WordsCollectionKind.USER_PACKS ->
                        favoritesAddNetworking.addWordToCollection(wordsUserPackId, itemToAdd.id)
                    else -> null
                }
                if (result != null && result.ok) {
                    when (wordsCollectionKind) {
                        WordsCollectionKind.FAVORITES -> {
                            internalAnalyticsV2.wordsAddToCollection(itemToAdd.id, null)
                            mixpanelAnalytics.WORDS_COLLECTIONS_ADD_WORD(AddWordsCollectionKind.FAVORITES)
                        }
                        WordsCollectionKind.USER_PACKS -> {
                            internalAnalyticsV2.wordsAddToCollection(itemToAdd.id, wordsUserPackId)
                            mixpanelAnalytics.WORDS_COLLECTIONS_ADD_WORD(AddWordsCollectionKind.USER_COLLECTION)
                        }
                        else -> Unit
                    }
                    withContext(Dispatchers.Main) {
                        wordItems.forEachIndexed { index, item ->
                            if (item.id == itemToAdd.id) {
                                item.isAdded = true
                                presenter.presentWordCard(index, true)
                            }
                        }
                    }
                }
                withContext(Dispatchers.Main) {
                    presenter.presentAddRemoveButtons(currentWordItem?.isAdded == true)
                }
            }
        }
    }

    private fun sendWordsAddedEvent(word: String) {
        try {
            val json = JSONObject()
            json.put("source", wordsAddedSource)
            json.put("word", word)
            if (wordsAddedSource == FavoritesWordsAddedSource.SPEAK_EPISODE_PRONUNCIATION ||
                wordsAddedSource == FavoritesWordsAddedSource.JOURNEY_EPISODE ||
                wordsAddedSource == FavoritesWordsAddedSource.SPEAK_EPISODE ||
                wordsAddedSource == FavoritesWordsAddedSource.SPEAK_EPISODE_TIP
            ) {
                json.put("episodeID", episodeId)
            }
            if (wordsAddedSource == FavoritesWordsAddedSource.JOURNEY_TIP ||
                wordsAddedSource == FavoritesWordsAddedSource.INBOX_TIP ||
                wordsAddedSource == FavoritesWordsAddedSource.WATCH_TIP ||
                wordsAddedSource == FavoritesWordsAddedSource.PRONUNCIATION_DETAILS_TIP
            ) {
                json.put("tipID", tipId)
            }
            if (wordsAddedSource == FavoritesWordsAddedSource.JOURNEY_VIDEO) {
                json.put("videoID", tipId)
            }
            if (wordsAddedSource == FavoritesWordsAddedSource.SPEAK_EPISODE) {
                json.put("courseName", courseName)
            }
            if (wordsAddedSource == FavoritesWordsAddedSource.SPEAK_PRONUNCIATION) {
                json.put("packID", packId)
            }
            if (wordsAddedSource == FavoritesWordsAddedSource.CHAT) {
                json.put("topicID", topicId)
                json.put("speakerName", speakerName)
            }
            mixpanelAnalytics.FAVORITES_WORDS_ADDED(json)
        } catch (_: JSONException) {
        }
    }

    override fun requestRemove() {
        launch(Dispatchers.IO + actionFailureHandler) {
            val itemToRemove = currentWordItem
            if (itemToRemove != null) {
                val result = when (wordsCollectionKind) {
                    WordsCollectionKind.FAVORITES ->
                        favoritesAddNetworking.deleteWordFromFavorites(itemToRemove.id)
                    WordsCollectionKind.USER_PACKS ->
                        favoritesAddNetworking.deleteWordFromCollection(wordsUserPackId, itemToRemove.id)
                    else -> null
                }
                val success = result != null && result.ok
                if (success) {
                    mixpanelAnalytics.FAVORITES_DELETE_WORD(itemToRemove.id)
                    withContext(Dispatchers.Main) {
                        wordItems.forEachIndexed { index, item ->
                            if (item.id == itemToRemove.id) {
                                item.isAdded = false
                                presenter.presentWordCard(index, false)
                            }
                        }
                    }
                }
                withContext(Dispatchers.Main) {
                    presenter.presentAddRemoveButtons(currentWordItem?.isAdded == true)
                }
            }
        }
    }

    override fun setCurrentWordIndex(index: Int) {
        currentWordIndex = index
        requestStop()
        presenter.presentAddRemoveButtons(currentWordItem?.isAdded == true)
        for (selectableWordItem in selectableWordItems) {
            if (selectableWordItem.state == SelectableWordItem.State.SELECTED) {
                selectableWordItem.state = SelectableWordItem.State.NORMAL
            }
        }
        val positionInData = currentWordItem?.positionInData
        if (positionInData != null && positionInData != -1) {
            selectableWordItems.getOrNull(positionInData)?.state = SelectableWordItem.State.SELECTED
            presenter.presentPhraseText(phraseText, selectableWordItems)
        }
    }

    override fun setCurrentWordByTextClick(index: Int) {
        val wordIndex = wordItems.indexOfFirst { it.positionInData == index }
        if (wordIndex != -1) {
            presenter.presentWordByIndex(wordIndex)
        }
    }
}
