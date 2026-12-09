package com.lolaspeak.lolaspeak.modules.wordscollectiondata.interactor

import com.lolaspeak.lolaspeak.modules.wordscollectiondata.networking.WordsCollectionDataNetworkingInput
import com.lolaspeak.lolaspeak.modules.wordscollectiondata.presenter.WordsCollectionDataPresenterInput
import com.lolaspeak.lolaspeak.networking.model.words.main.WordsUserPackDataRequest
import com.lolaspeak.lolaspeak.services.analytics.internal_v2.InternalAnalyticsV2Input
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.MixpanelAnalyticsInput
import java.util.concurrent.atomic.AtomicBoolean
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.MainScope
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

class WordsCollectionDataInteractor(
    private val presenter: WordsCollectionDataPresenterInput,
    private val networking: WordsCollectionDataNetworkingInput,
    private val mixpanelAnalytics: MixpanelAnalyticsInput,
    private val internalAnalyticsV2: InternalAnalyticsV2Input,
    private val packId: Int,
    private val packTitle: String,
    private val packEmoji: String
) : WordsCollectionDataInteractorInput, CoroutineScope by MainScope() {

    private var isLoading = AtomicBoolean(false)
    private val initialEmoji = "😊"
    private val initialTitle = ""

    override fun initialize() {
        if (packId != 0 && packTitle.isNotEmpty() && packEmoji.isNotEmpty()) {
            mixpanelAnalytics.WORDS_COLLECTIONS_VIEW_COLLECTION_EDITING(true)
            presenter.presentEditMode(true)
            presenter.presentCollectionEmoji(packEmoji)
            presenter.presentCollectionTitle(packTitle)
            return
        }
        mixpanelAnalytics.WORDS_COLLECTIONS_VIEW_COLLECTION_EDITING(false)
        presenter.presentEditMode(false)
        presenter.presentCollectionEmoji(initialEmoji)
        presenter.presentCollectionTitle(initialTitle)
    }

    override fun requestClose() {
        mixpanelAnalytics.WORDS_COLLECTIONS_CLOSE_COLLECTION_EDITING()
        presenter.close()
    }

    override fun requestWordsUserPackCreateOrUpdate(title: String, emoji: String) {
        if (isLoading.get()) {
            return
        }
        isLoading.set(true)
        presenter.presentSaveButtonLoadingState(true)
        launch(Dispatchers.IO) {
            val response = if (packId != 0) {
                networking.updateWordsUserPack(
                    packId,
                    WordsUserPackDataRequest(emoji, title)
                )
            } else {
                networking.createWordsUserPack(
                    WordsUserPackDataRequest(emoji, title)
                )
            }
            withContext(Dispatchers.Main) {
                if (response != null && response.ok) {
                    mixpanelAnalytics.WORDS_COLLECTIONS_SAVE_COLLECTION()
                    presenter.presentActivityResult(response.categoryId, title, emoji)
                    presenter.close()
                } else {
                    isLoading.set(false)
                }
                presenter.presentSaveButtonLoadingState(false)
            }
            if (response != null && response.ok && packId == 0) {
                internalAnalyticsV2.wordsCreateCollection(response.categoryId)
            }
        }
    }

    override fun collectionTitleChanged(title: String) {
        presenter.presentSaveButtonEnabledState(title.trim().isNotEmpty())
    }

    override fun emojiSelected(emoji: String) {
        presenter.presentCollectionEmoji(emoji)
    }

    override fun requestEmojiPicker() {
        presenter.presentEmojiPicker()
    }
}
