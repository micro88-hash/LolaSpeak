package com.lolaspeak.lolaspeak.modules.wordslist.interactor

import com.lolaspeak.lolaspeak.BuildConfig
import com.lolaspeak.lolaspeak.modules.languages.helpers.UserLanguageHelper
import com.lolaspeak.lolaspeak.modules.paywall.model.PaywallType
import com.lolaspeak.lolaspeak.modules.sortkindselector.model.SortKind
import com.lolaspeak.lolaspeak.modules.sortkindselector.model.SortKindItem
import com.lolaspeak.lolaspeak.modules.words.model.WordsCollectionKind
import com.lolaspeak.lolaspeak.modules.wordslist.model.WordListItem
import com.lolaspeak.lolaspeak.modules.wordslist.networking.WordsListNetworkingInput
import com.lolaspeak.lolaspeak.modules.wordslist.presenter.WordsListPresenterInput
import com.lolaspeak.lolaspeak.networking.model.feedbacks.UnspeakableItemFeedbackRequestData
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.MixpanelAnalyticsInput
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.model.Source
import com.lolaspeak.lolaspeak.services.leaderboard.LeaderboardMyXpServiceInput
import com.lolaspeak.lolaspeak.services.localstorage.LocalStorageInput
import com.lolaspeak.lolaspeak.services.paywall.PaywallServiceInput
import com.lolaspeak.lolaspeak.services.user.User
import com.lolaspeak.lolaspeak.services.user.UserInput
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.Job
import kotlinx.coroutines.MainScope
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import com.lolaspeak.lolaspeak.networking.OfflineMode
import com.lolaspeak.lolaspeak.services.offlinespeech.SherpaOnnxSpeech
import com.lolaspeak.lolaspeak.services.texttospeech.OfflineAudio

class WordsListInteractor(
    private val presenter: WordsListPresenterInput,
    private val networking: WordsListNetworkingInput,
    private val paywallService: PaywallServiceInput,
    private val leaderboardMyXpService: LeaderboardMyXpServiceInput,
    private val localStorage: LocalStorageInput,
    private val mixpanelAnalytics: MixpanelAnalyticsInput,
    private val activitySource: Source,
    private val wordsCollectionKind: WordsCollectionKind,
    private val packId: Int,
    packTitle: String,
    private val packIcon: String,
    packEmoji: String,
    private val difficulty: String,
    private val wordsCount: Int
) : WordsListInteractorInput, CoroutineScope by MainScope() {

    private val user: UserInput = User()
    private val translationsEnabled: Boolean =
        localStorage.currentLanguage != UserLanguageHelper.ENG_LANG_CODE

    private var feedbackRequested = false
    private var feedbackWords: List<Int>? = null
    private var feedbackPackId: Int? = null
    private var fetchItemsJob: Job? = null
    private var wordsItems: List<WordListItem> = emptyList()
    private var secondsNextPractice = 0L
    private var practiceAvailable = false
    private var canShowWidgetPicker = false
    private var packTitle: String = packTitle
    private var packEmoji: String = packEmoji

    private val hasWordsAvailableForPractice: Boolean
        get() = wordsItems.any { it.isAvailableForPractice }

    override fun initialize() {
        fetchItems()
        checkXpChange()
        if (feedbackRequested) {
            feedbackRequested = false
            val wordsPracticeCount = localStorage.getWordsPracticeCount(user.id)
            val showWidgetModal = (wordsPracticeCount - 1) % 15 == 0 &&
                !localStorage.getDailyWordsWidgetModalShown(user.id, wordsPracticeCount)
            if (canShowWidgetPicker && showWidgetModal) {
                localStorage.setDailyWordsWidgetModalShown(user.id, wordsPracticeCount, true)
                presenter.presentDailyWordsWidgetModal()
            } else {
                showFeedback()
            }
        }
    }

    private fun checkXpChange() {
        launch(Dispatchers.IO) {
            leaderboardMyXpService.checkXpChange()
        }
    }

    override fun setCanShowWidgetPicker(canShowWidgetPicker: Boolean) {
        this.canShowWidgetPicker = canShowWidgetPicker
    }

    override fun showFeedback() {
        if (localStorage.getFirstWordsFeedbackShown(user.id)) {
            presenter.presentFiveStarRateModal()
        } else {
            localStorage.setFirstWordsFeedbackShown(user.id, true)
            presenter.presentFirstWordsFeedbackModal(packId)
        }
    }

    override fun trackDailyWordsWidgetModalResult(result: Boolean) {
        if (result) {
            mixpanelAnalytics.WIDGET_ADD(Source.WORDS)
        } else {
            mixpanelAnalytics.WIDGET_SKIP(Source.WORDS)
        }
    }

    override fun requestDeleteItem(position: Int) {
        launch(Dispatchers.IO) {
            val itemToDelete = wordsItems.getOrNull(position) ?: return@launch
            val idToDelete = itemToDelete.id
            if (itemToDelete.isPlaying) {
                requestStop()
            }
            val result = when (wordsCollectionKind) {
                WordsCollectionKind.FAVORITES ->
                    networking.deleteWordFromFavorites(idToDelete)
                WordsCollectionKind.USER_PACKS ->
                    networking.deleteWordFromCollection(packId, idToDelete)
                else -> null
            }
            if (result != null && result.ok) {
                withContext(Dispatchers.Main) {
                    wordsItems = wordsItems.toMutableList().apply {
                        removeAt(position)
                    }.map { it.copy() }
                    wordsItems.firstOrNull()?.showTopLine = true
                    presenter.presentWordItems(
                        wordsCollectionKind,
                        packTitle,
                        packIcon,
                        packEmoji,
                        wordsItems,
                        practiceAvailable,
                        secondsNextPractice,
                        hasWordsAvailableForPractice
                    )
                }
            }
        }
    }

    override fun wordItemClicked(item: WordListItem) {
        if (!item.isAvailableForPractice) {
            presenter.presentWordInReviewHint()
        }
    }

    override fun requestWordsUserPackMenuModal() {
        presenter.presentWordsUserPackMenuModal()
    }

    override fun requestDeleteCollectionAlert() {
        presenter.presentDeleteCollectionAlert(packTitle)
    }

    override fun requestDeleteCollection() {
        launch(Dispatchers.IO) {
            val response = networking.deleteCollection(packId)
            if (response != null && response.ok) {
                close()
            }
        }
    }

    override fun requestRenameCollection() {
        if (packId == 0 || packTitle.isEmpty() || packEmoji.isEmpty()) {
            return
        }
        presenter.presentRenameCollection(packId, packTitle, packEmoji)
    }

    override fun requestCollectionDataUpdate(newTitle: String, newEmoji: String) {
        packTitle = newTitle
        packEmoji = newEmoji
        presenter.presentWordItems(
            wordsCollectionKind,
            newTitle,
            packIcon,
            newEmoji,
            wordsItems,
            practiceAvailable,
            secondsNextPractice,
            hasWordsAvailableForPractice
        )
    }

    override fun wordsTimerFinished() {
        practiceAvailable = true
        secondsNextPractice = 0L
        presenter.presentWordItems(
            wordsCollectionKind,
            packTitle,
            packIcon,
            packEmoji,
            wordsItems,
            true,
            0L,
            hasWordsAvailableForPractice
        )
    }

    private fun fetchItems() {
        fetchItemsJob?.cancel()
        fetchItemsJob = launch(Dispatchers.IO) {
            val sortKind = localStorage.currentWordsSortKind
            when (wordsCollectionKind) {
                WordsCollectionKind.COMPLETED -> {
                    val response = networking.getCompletedWords(sortKind)
                    if (response != null) {
                        wordsItems = response.completed.map {
                            WordListItem(it, translationsEnabled, wordsCollectionKind)
                        }
                        secondsNextPractice =
                            response.secondsNextPractice * 1000 - System.currentTimeMillis()
                        practiceAvailable = true //response.practiceAvailable
                    }
                }
                WordsCollectionKind.IN_PROGRESS -> {
                    val response = networking.getInProgressWords(sortKind)
                    if (response != null) {
                        wordsItems = response.inProgress.map {
                            WordListItem(it, translationsEnabled, wordsCollectionKind)
                        }
                        secondsNextPractice =
                            response.secondsNextPractice * 1000 - System.currentTimeMillis()
                        practiceAvailable = true //response.practiceAvailable
                    }
                }
                WordsCollectionKind.PACKS -> {
                    val response = networking.getBuiltInWordsPack(packId, sortKind)
                    if (response != null) {
                        wordsItems = response.data.map {
                            WordListItem(it, translationsEnabled, wordsCollectionKind)
                        }
                        secondsNextPractice =
                            response.secondsNextPractice * 1000 - System.currentTimeMillis()
                        practiceAvailable = true //response.practiceAvailable
                    }
                }
                WordsCollectionKind.FAVORITES -> {
                    val response = networking.getFavoriteWordsPack(sortKind)
                    if (response != null) {
                        wordsItems = response.data.map {
                            WordListItem(it, translationsEnabled, wordsCollectionKind)
                        }
                        secondsNextPractice =
                            response.secondsNextPractice * 1000 - System.currentTimeMillis()
                        practiceAvailable = true //response.practiceAvailable
                    }
                }
                WordsCollectionKind.USER_PACKS -> {
                    val response = networking.getUserWordsPack(packId, sortKind)
                    if (response != null) {
                        wordsItems = response.data.map {
                            WordListItem(it, translationsEnabled, wordsCollectionKind)
                        }
                        secondsNextPractice =
                            response.secondsNextPractice * 1000 - System.currentTimeMillis()
                        practiceAvailable = true //response.practiceAvailable
                    }
                }
                else -> Unit
            }
            wordsItems.firstOrNull()?.showTopLine = true
            if (wordsCollectionKind == WordsCollectionKind.FAVORITES ||
                wordsCollectionKind == WordsCollectionKind.USER_PACKS
            ) {
                mixpanelAnalytics.WORDS_COLLECTIONS_VIEW_USER_COLLECTION(activitySource)
            }
            withContext(Dispatchers.Main) {
                presenter.presentStop()
                presenter.presentWordItems(
                    wordsCollectionKind,
                    packTitle,
                    packIcon,
                    packEmoji,
                    wordsItems,
                    practiceAvailable,
                    secondsNextPractice,
                    hasWordsAvailableForPractice
                )
                presenter.presentLoaderState(false)
                if (wordsCollectionKind == WordsCollectionKind.IN_PROGRESS &&
                    wordsItems.isNotEmpty() &&
                    !localStorage.getWordsListReviewButtonTooltipShown(user.id)
                ) {
                    localStorage.setWordsListReviewButtonTooltipShown(user.id, true)
                    presenter.presentWordsListReviewButtonTooltip()
                }
            }
        }
    }

    override fun close() {
        presenter.close()
    }

    override fun requestPlay(position: Int) {
        wordsItems = wordsItems.map { it.copy() }
        var previousPlayingIndex = -1
        for ((index, item) in wordsItems.withIndex()) {
            if (item.isPlaying) {
                previousPlayingIndex = index
                break
            }
        }
        if (previousPlayingIndex != -1) {
            wordsItems.getOrNull(previousPlayingIndex)?.isPlaying = false
        }
        val itemToPlay = wordsItems.getOrNull(position)
        if (itemToPlay != null && OfflineMode.enabled && itemToPlay.text.isNotBlank()) {
            // offline the recording is a CDN URL: the on-device voice says the word
            itemToPlay.isPlaying = true
            OfflineAudio.speak(SherpaOnnxSpeech.context(), itemToPlay.text) { file ->
                if (file != null) presenter.presentPlay(file) else requestAudioFinished()
            }
        } else if (itemToPlay != null && itemToPlay.voiceOver.isNotEmpty()) {
            itemToPlay.isPlaying = true
            presenter.presentPlay(itemToPlay.voiceOver)
        }
        if (previousPlayingIndex == -1 && itemToPlay == null) {
            return
        }
        presenter.presentItemUpdate(wordsItems)
    }

    override fun requestStop() {
        requestAudioFinished()
        presenter.presentStop()
    }

    override fun requestAudioFinished() {
        wordsItems = wordsItems.map { it.copy() }
        var playingIndex = -1
        for ((index, item) in wordsItems.withIndex()) {
            if (item.isPlaying) {
                playingIndex = index
                break
            }
        }
        if (playingIndex != -1) {
            wordsItems.getOrNull(playingIndex)?.isPlaying = false
            presenter.presentItemUpdate(wordsItems)
        }
    }

    override fun requestSortModal() {
        val currentWordsSortKind = localStorage.currentWordsSortKind
        presenter.presentSortModal(
            listOf(
                SortKindItem(SortKind.WORD_AZ, currentWordsSortKind == SortKind.WORD_AZ),
                SortKindItem(SortKind.WORD_ZA, currentWordsSortKind == SortKind.WORD_ZA),
                SortKindItem(SortKind.CREATED_DESC, currentWordsSortKind == SortKind.CREATED_DESC),
                SortKindItem(SortKind.CREATED_ASC, currentWordsSortKind == SortKind.CREATED_ASC)
            )
        )
    }

    override fun requestSort(sortKind: SortKind) {
        localStorage.currentWordsSortKind = sortKind
        fetchItems()
    }

    override fun requestWordsPractice() {
        if (practiceAvailable) {
            var selectedWords: List<Int> = emptyList()
            if (wordsCollectionKind == WordsCollectionKind.USER_PACKS) {
                selectedWords = wordsItems
                    .filter { it.isAvailableForPractice }
                    .map { it.id }
                if (selectedWords.isEmpty()) {
                    return
                }
            }
            presenter.presentWordsPractice(
                wordsCollectionKind,
                selectedWords,
                packId,
                difficulty,
                wordsCount
            )
        } else {
            showPaywall()
        }
    }

    private fun showPaywall() {
        val paywallType = paywallService.getCurrentPaywallInfo()?.paywallType
        if (paywallType != null && paywallType != PaywallType.NONE) {
            if (paywallType == PaywallType.WINBACK_OFFER)
                presenter.presentWinbackOffer()
            else
                presenter.presentPaywall()
        }
    }

    override fun requestFeedback(packId: Int?, words: List<Int>?) {
        feedbackRequested = true
        feedbackPackId = packId
        feedbackWords = words
    }

    override fun sendFiveStarRateResult(result: Int) {
        launch(Dispatchers.IO) {
            val data = UnspeakableItemFeedbackRequestData(
                feedbackPackId,
                feedbackWords,
                result,
                BuildConfig.VERSION_NAME,
                "Lola Speak"
            )
            networking.sendUnspeakableItemFeedback(data)
        }
    }
}
