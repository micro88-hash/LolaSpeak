package com.lolaspeak.lolaspeak.modules.wordscollectiondata.interactor

import com.lolaspeak.lolaspeak.modules.wordscollectiondata.networking.WordsCollectionDataNetworkingInput
import com.lolaspeak.lolaspeak.modules.wordscollectiondata.presenter.WordsCollectionDataPresenterInput
import com.lolaspeak.lolaspeak.services.analytics.internal_v2.InternalAnalyticsV2Input
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.MixpanelAnalyticsInput
import java.util.concurrent.atomic.AtomicBoolean
import kotlin.coroutines.CoroutineContext
import kotlin.text.StringsKt
import kotlinx.coroutines.BuildersKt
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.CoroutineScopeKt
import kotlinx.coroutines.Dispatchers
class WordsCollectionDataInteractor : WordsCollectionDataInteractorInput, CoroutineScope {
    private var xi: ,
    private val initialEmoji: String
    private val initialTitle: String
    private val internalAnalyticsV2: InternalAnalyticsV2Input
    private var isLoading: AtomicBoolean
    private val mixpanelAnalytics: MixpanelAnalyticsInput
    private val networking: WordsCollectionDataNetworkingInput
    private val packEmoji: String
    private val packId: Int
    private val packTitle: String
    private val presenter: WordsCollectionDataPresenterInput
    fun getCoroutineContext(): CoroutineContext {
        return $$delegate_0.getCoroutineContext()
    }
    fun WordsCollectionDataInteractor(presenter: WordsCollectionDataPresenterInput, networking: WordsCollectionDataNetworkingInput, mixpanelAnalytics: MixpanelAnalyticsInput, internalAnalyticsV2: InternalAnalyticsV2Input, i: Int, packTitle: String, packEmoji: String): public {
        $$delegate_0 = CoroutineScopeKt.MainScope()
        presenter = presenter
        networking = networking
        mixpanelAnalytics = mixpanelAnalytics
        internalAnalyticsV2 = internalAnalyticsV2
        packId = i
        packTitle = packTitle
        packEmoji = packEmoji
        isLoading = AtomicBoolean(false)
        initialEmoji = "😊"
        initialTitle = ""
    }
    fun initialize(): Unit {
        if (packId != 0 && packTitle.length() > 0 && packEmoji.length() > 0) {
        mixpanelAnalytics.WORDS_COLLECTIONS_VIEW_COLLECTION_EDITING(true)
        presenter.presentEditMode(true)
        presenter.presentCollectionEmoji(packEmoji)
        presenter.presentCollectionTitle(packTitle)
        return
        mixpanelAnalytics.WORDS_COLLECTIONS_VIEW_COLLECTION_EDITING(false)
        presenter.presentEditMode(false)
        presenter.presentCollectionEmoji(initialEmoji)
        presenter.presentCollectionTitle(initialTitle)
    }
    fun requestClose(): Unit {
        mixpanelAnalytics.WORDS_COLLECTIONS_CLOSE_COLLECTION_EDITING()
        presenter.close()
    }
    fun requestWordsUserPackCreateOrUpdate(title: String, emoji: String): Unit {
        if (isLoading.get()) {
        return
        isLoading.set(true)
        presenter.presentSaveButtonLoadingState(true)
        launch(this, Dispatchers.getIO(), null, WordsCollectionDataInteractor$requestWordsUserPackCreateOrUpdate$1(this, emoji, title, null), 2, null)
    }
    fun collectionTitleChanged(title: String): Unit {
        presenter.presentSaveButtonEnabledState(trim((CharSequence) title).toString().length() > 0)
    }
    fun emojiSelected(emoji: String): Unit {
        presenter.presentCollectionEmoji(emoji)
    }
    fun requestEmojiPicker(): Unit {
        presenter.presentEmojiPicker()
    }
}
