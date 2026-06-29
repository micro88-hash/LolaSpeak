package com.lolaspeak.lolaspeak.modules.favoritesadd.interactor

import android.os.Handler
import android.os.Looper
import com.lolaspeak.lolaspeak.modules.favoritesadd.model.FavoritesWordsAddedSource
import com.lolaspeak.lolaspeak.modules.favoritesadd.model.SelectableWordItem
import com.lolaspeak.lolaspeak.modules.favoritesadd.model.SentenceToWordsItem
import com.lolaspeak.lolaspeak.modules.favoritesadd.networking.FavoritesAddNetworkingInput
import com.lolaspeak.lolaspeak.modules.favoritesadd.presenter.FavoritesAddPresenterInput
import com.lolaspeak.lolaspeak.modules.words.model.WordsCollectionKind
import com.lolaspeak.lolaspeak.modules.wordslist.networking.WordsListNetworkingInput
import com.lolaspeak.lolaspeak.services.analytics.internal_v2.InternalAnalyticsV2Input
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.MixpanelAnalyticsInput
import com.lolaspeak.lolaspeak.services.localstorage.LocalStorageInput
import java.util.ArrayList
import java.util.Iterator
import java.util.List
import kotlin.collections.CollectionsKt
import kotlin.coroutines.CoroutineContext
import kotlin.text.Regex
import kotlinx.coroutines.BuildersKt
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.CoroutineScopeKt
import kotlinx.coroutines.Dispatchers
import org.json.JSONException
import org.json.JSONObject
class FavoritesAddInteractor : FavoritesAddInteractorInput, CoroutineScope {
    private var k: ,
    private val courseName: String
    private var currentWordIndex: Int
    private val englishLevel: String
    private val episodeId: Int
    private val favoritesAddNetworking: FavoritesAddNetworkingInput
    private val internalAnalyticsV2: InternalAnalyticsV2Input
    private val localStorage: LocalStorageInput
    private val mixpanelAnalytics: MixpanelAnalyticsInput
    private val packId: Int
    private val phraseId: Integer
    private var phraseText: String
    private val phraseTranslation: String
    private val presenter: FavoritesAddPresenterInput
    private val selectableWordItems: List<SelectableWordItem>
    private val speakerName: String
    private val tipId: Int
    private val topicId: Int
    private var wordItems: List<SentenceToWordsItem>
    private val wordsAddedSource: FavoritesWordsAddedSource
    private val wordsCollectionKind: WordsCollectionKind
    private val wordsListNetworking: WordsListNetworkingInput
    private val wordsUserPackId: Int
    fun getCoroutineContext(): CoroutineContext {
        return $$delegate_0.getCoroutineContext()
    }
    fun FavoritesAddInteractor(presenter: FavoritesAddPresenterInput, favoritesAddNetworking: FavoritesAddNetworkingInput, wordsListNetworking: WordsListNetworkingInput, localStorage: LocalStorageInput, mixpanelAnalytics: MixpanelAnalyticsInput, internalAnalyticsV2: InternalAnalyticsV2Input, phraseText: String, phraseTranslation: String, num: Integer, str: String, wordsAddedSource: FavoritesWordsAddedSource, i: Int, speakerName: String, i2: Int, i3: Int, courseName: String, i4: Int, wordsCollectionKind: WordsCollectionKind, i5: Int): public {
        $$delegate_0 = CoroutineScopeKt.MainScope()
        presenter = presenter
        favoritesAddNetworking = favoritesAddNetworking
        wordsListNetworking = wordsListNetworking
        localStorage = localStorage
        mixpanelAnalytics = mixpanelAnalytics
        internalAnalyticsV2 = internalAnalyticsV2
        phraseText = phraseText
        phraseTranslation = phraseTranslation
        phraseId = num
        englishLevel = str
        wordsAddedSource = wordsAddedSource
        topicId = i
        speakerName = speakerName
        packId = i2
        episodeId = i3
        courseName = courseName
        tipId = i4
        wordsCollectionKind = wordsCollectionKind
        wordsUserPackId = i5
        wordItems = emptyList()
        selectableWordItems = ArrayList()
    }
    fun getCurrentWordItem(): SentenceToWordsItem {
        return (SentenceToWordsItem) getOrNull(wordItems, currentWordIndex)
    }
    fun initialize(): Unit {
        if (phraseText.length() > 0) {
        phraseText = Regex("\\s+").replace(phraseText, " ")
        launch(this, Dispatchers.getIO(), null, FavoritesAddInteractor$initialize$1(this, null), 2, null)
        return
        close()
    }
    fun close(): Unit {
        presenter.close()
    }
    fun requestPlay(): Unit {
        presenter.presentPlayButtons()
        if (getCurrentWordItem() != null) {
        val mixpanelAnalyticsInput: MixpanelAnalyticsInput = mixpanelAnalytics
        val currentWordItem: SentenceToWordsItem = getCurrentWordItem()
        Intrinsics.checkNotNull(currentWordItem)
        mixpanelAnalyticsInput.FAVORITES_VOICEOVER_TAPPED(currentWordItem.getId())
        val favoritesAddPresenterInput: FavoritesAddPresenterInput = presenter
        val currentWordItem2: SentenceToWordsItem = getCurrentWordItem()
        Intrinsics.checkNotNull(currentWordItem2)
        favoritesAddPresenterInput.presentPlay(currentWordItem2.getWord())
        presenter.presentWordStopButton(currentWordIndex)
    }
    fun requestStop(): Unit {
        requestSpeechFinished()
        presenter.presentStop()
    }
    fun requestSpeechFinished(): Unit {
        Handler(Looper.getMainLooper()).post(Runnable() {             override // java.lang.Runnable
        void run() {
        FavoritesAddInteractor.requestSpeechFinished$lambda$0(FavoritesAddInteractor.this)
        })
    }
    fun sendWordsAddedEvent(word: String): Unit {
        try {
        val jSONObject: JSONObject = JSONObject()
        jSONObject.put("source", wordsAddedSource)
        jSONObject.put("word", word)
        if (wordsAddedSource == FavoritesWordsAddedSource.SPEAK_EPISODE_PRONUNCIATION || wordsAddedSource == FavoritesWordsAddedSource.JOURNEY_EPISODE || wordsAddedSource == FavoritesWordsAddedSource.SPEAK_EPISODE || wordsAddedSource == FavoritesWordsAddedSource.SPEAK_EPISODE_TIP) {
        jSONObject.put("episodeID", episodeId)
        if (wordsAddedSource == FavoritesWordsAddedSource.JOURNEY_TIP || wordsAddedSource == FavoritesWordsAddedSource.INBOX_TIP || wordsAddedSource == FavoritesWordsAddedSource.WATCH_TIP || wordsAddedSource == FavoritesWordsAddedSource.PRONUNCIATION_DETAILS_TIP) {
        jSONObject.put("tipID", tipId)
        if (wordsAddedSource == FavoritesWordsAddedSource.JOURNEY_VIDEO) {
        jSONObject.put("videoID", tipId)
        if (wordsAddedSource == FavoritesWordsAddedSource.SPEAK_EPISODE) {
        jSONObject.put("courseName", courseName)
        if (wordsAddedSource == FavoritesWordsAddedSource.SPEAK_PRONUNCIATION) {
        jSONObject.put("packID", packId)
        if (wordsAddedSource == FavoritesWordsAddedSource.CHAT) {
        jSONObject.put("topicID", topicId)
        jSONObject.put("speakerName", speakerName)
        mixpanelAnalytics.FAVORITES_WORDS_ADDED(jSONObject)
        } catch (JSONException unused) {
    }
    fun requestRemove(): Unit {
        launch(this, Dispatchers.getIO(), null, FavoritesAddInteractor$requestRemove$1(this, null), 2, null)
    }
    fun setCurrentWordIndex(index: Int): Unit {
        currentWordIndex = index
        requestStop()
        val favoritesAddPresenterInput: FavoritesAddPresenterInput = presenter
        val currentWordItem: SentenceToWordsItem = getCurrentWordItem()
        val z: Boolean = false
        if (currentWordItem != null && currentWordItem.isAdded()) {
        z = true
        favoritesAddPresenterInput.presentAddRemoveButtons(z)
        for (SelectableWordItem selectableWordItem : selectableWordItems) {
        if (selectableWordItem.getState() == SelectableWordItem.State.SELECTED) {
        selectableWordItem.setState(SelectableWordItem.State.NORMAL)
        val currentWordItem2: SentenceToWordsItem = getCurrentWordItem()
        val valueOf: Integer = currentWordItem2 != null ? Integer.valueOf(currentWordItem2.getPositionInData()) : null
        if (valueOf == null || valueOf.intValue() == -1) {
        return
        val selectableWordItem2: SelectableWordItem = (SelectableWordItem) getOrNull(selectableWordItems, valueOf.intValue())
        if (selectableWordItem2 != null) {
        selectableWordItem2.setState(SelectableWordItem.State.SELECTED)
        presenter.presentPhraseText(phraseText, selectableWordItems)
    }
    fun setCurrentWordByTextClick(index: Int): Unit {
        val it: Iterator<SentenceToWordsItem> = wordItems.iterator()
        val i: Int = 0
        while (true) {
        if (!it.hasNext()) {
        i = -1
        break
        } else if (it.next().getPositionInData() == index) {
        break
        } else {
        i++
        if (i != -1) {
        presenter.presentWordByIndex(i)
    }
}
