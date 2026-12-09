package com.lolaspeak.lolaspeak.modules.custompractice.interactor

import com.lolaspeak.lolaspeak.modules.custompractice.model.AiContentDisplayData
import com.lolaspeak.lolaspeak.modules.custompractice.model.AiContentType
import com.lolaspeak.lolaspeak.modules.custompractice.model.AiTabLayoutItemType
import com.lolaspeak.lolaspeak.modules.custompractice.model.SearchHistoryItem
import com.lolaspeak.lolaspeak.modules.custompractice.model.SearchPromptItem
import com.lolaspeak.lolaspeak.modules.custompractice.networking.CustomPracticeNetworkingInput
import com.lolaspeak.lolaspeak.modules.custompractice.presenter.CustomPracticePresenterInput
import com.lolaspeak.lolaspeak.modules.paywall.model.PaywallType
import com.lolaspeak.lolaspeak.networking.model.grammar.GrammarNextPractice
import com.lolaspeak.lolaspeak.networking.model.speak.aicontent.AiSearchHistoryResponse
import com.lolaspeak.lolaspeak.networking.model.speak.aicontent.GeneratedAiContent
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.MixpanelAnalyticsInput
import com.lolaspeak.lolaspeak.services.localstorage.LocalStorageInput
import com.lolaspeak.lolaspeak.services.paywall.PaywallServiceInput
import java.util.concurrent.atomic.AtomicBoolean
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.Job
import kotlinx.coroutines.MainScope
import kotlinx.coroutines.async
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

class CustomPracticeInteractor(
    private val presenter: CustomPracticePresenterInput,
    private val searchHistoryNetworking: CustomPracticeNetworkingInput,
    private val paywallService: PaywallServiceInput,
    private val localStorage: LocalStorageInput,
    private val mixpanelAnalytics: MixpanelAnalyticsInput,
    private val initialSearchText: String,
    private val initialSelectedTab: AiTabLayoutItemType
) : CustomPracticeInteractorInput, CoroutineScope by MainScope() {

    private var loadHeaderDataJob: Job? = null
    private var updatePromptsJob: Job? = null
    private var fetchHistoryItemsJob: Job? = null
    private val historyPages = mutableListOf<AiSearchHistoryResponse>()
    private var totalHistoryItemCount = 0
    private var lastOpenedItem: SearchHistoryItem? = null
    private val isLoadingHistory = AtomicBoolean(false)
    private var generationJob: Job? = null
    private var lastGeneratedAiContentType = AiContentType.UNKNOWN
    private var selectedTabItem = initialSelectedTab
    private var lastGeneratedAiContent: GeneratedAiContent? = null
    private var lastGeneratedAiContentAvailable = false
    private var generationLimitExceeded = false
    private var searchPromptsData: List<String> = emptyList()
    private var isHistoryMode = false
    private var isContentBlockExpanded = false
    private var currentSearchText = ""

    override fun initialize() {
        fetchAiHistoryPage(1)
        loadHeaderData()
        presenter.presentSearchText(initialSearchText)
        presenter.presentSearchTypeIcon(initialSelectedTab)
        presenter.presentSearchTypeTab(initialSelectedTab)
        presenter.presentShowKeyboard()
        presenter.presentHistoryItemsVisibility(false)
        presenter.presentGeneratedAiContentVisibility(false, false)
        presenter.presentHistoryButtonVisibility(false)
    }

    override fun close() {
        presenter.close()
    }

    override fun checkNewPageNeeded(lastVisibleItemPosition: Int) {
        val loadedCount = historyPages.sumOf { it.data.size }
        if (isLoadingHistory.get() || totalHistoryItemCount <= loadedCount ||
            lastVisibleItemPosition < loadedCount - PAGINATION_THRESHOLD
        ) {
            return
        }
        fetchAiHistoryPage(historyPages.size + 1)
    }

    override fun requestCurrentPageUpdate() {
        val item = lastOpenedItem
        if (item != null) {
            fetchAiHistoryPage(item.page)
        }
        loadHeaderData()
    }

    private fun fetchAiHistoryPage(pageToLoad: Int) {
        isLoadingHistory.set(true)
        fetchHistoryItemsJob?.cancel()
        fetchHistoryItemsJob = launch(Dispatchers.IO) {
            val response = searchHistoryNetworking.getAiSearchHistory(pageToLoad)
            if (response != null) {
                totalHistoryItemCount = response.totalItems
                val pageIndex = pageToLoad - 1
                if (pageIndex in historyPages.indices) {
                    historyPages[pageIndex] = response
                } else {
                    historyPages.add(response)
                }
                withContext(Dispatchers.Main) {
                    presentFilteredHistoryItems()
                    val showHistoryButton = !isHistoryMode && totalHistoryItemCount > 0
                    presenter.presentHistoryButtonVisibility(showHistoryButton)
                }
            }
            isLoadingHistory.set(false)
        }
    }

    private fun presentFilteredHistoryItems() {
        if (historyPages.isEmpty()) return
        val perPage = historyPages.first().perPage
        var items = historyPages.flatMap { it.data }
        if (lastGeneratedAiContent != null && items.isNotEmpty()) {
            val first = items.first()
            if (AiContentType.parse(first.contentType) == lastGeneratedAiContentType &&
                first.content?.title == lastGeneratedAiContent?.title
            ) {
                items = items.drop(1)
            }
        }
        val historyItems = items.mapIndexedNotNull { index, response ->
            SearchHistoryItem.create(index, (index / perPage) + 1, response)
        }
        presenter.presentHistoryItems(historyItems)
    }

    override fun requestSearchHistoryItem(item: SearchHistoryItem) {
        lastOpenedItem = item
        if (item.available) {
            mixpanelAnalytics.SPEAK_SEARCH_START_PRACTICE(item.type.typeForAnalytics)
            when (item.type) {
                AiContentType.AI_CHAT ->
                    presenter.presentChatPractice(
                        item.id,
                        localStorage.selectedChatDifficulty.toString()
                    )
                AiContentType.PHRASES -> presenter.presentPhrasePack(item.id)
                AiContentType.GRAMMAR_EXERCISE -> presenter.presentGrammarExercise(item.id)
                AiContentType.GRAMMAR_SPEAKING -> presenter.presentGrammarSpeaking(item.id)
                AiContentType.WORDS -> {
                    if (item.started && item.ids.isNotEmpty()) {
                        presenter.presentWordsPractice(item.ids)
                    } else {
                        presenter.presentWordsToLearn(item.id)
                    }
                }
                AiContentType.UNKNOWN -> Unit
            }
            return
        }
        showPaywall()
    }

    override fun requestSelectedWordsPractice(wordsToLearnList: List<Int>) {
        if (wordsToLearnList.isEmpty()) return
        presenter.presentWordsPractice(wordsToLearnList)
    }

    override fun requestGrammarNextPractice(nextPractice: GrammarNextPractice) {
        presenter.presentGrammarSpeaking(nextPractice.id)
    }

    override fun updateAfterPaywall() {
        launch(Dispatchers.IO) {
            val subscriptionData = paywallService.getSubscriptionData()
            if (subscriptionData.isSubscribed) {
                historyPages.clear()
                fetchAiHistoryPage(1)
                loadHeaderData()
            }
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

    private fun loadHeaderData() {
        loadHeaderDataJob?.cancel()
        loadHeaderDataJob = launch(Dispatchers.IO) {
            val lastGeneratedAiContentDeferred = async {
                searchHistoryNetworking.getLastGeneratedAiContent()
            }
            val searchPromptsDeferred = async {
                searchHistoryNetworking.getAiContentSearchPrompts()
            }
            val lastGeneratedResponse = lastGeneratedAiContentDeferred.await()
            val searchPromptsResponse = searchPromptsDeferred.await()

            lastGeneratedAiContentType = AiContentType.parse(lastGeneratedResponse?.contentType)

            selectedTabItem = AiTabLayoutItemType.fromAiContentType(lastGeneratedAiContentType);
            lastGeneratedAiContent = lastGeneratedResponse?.content
            lastGeneratedAiContentAvailable = lastGeneratedResponse?.available ?: false
            generationLimitExceeded = lastGeneratedResponse?.exceededLimit ?: false
            searchPromptsData = searchPromptsResponse?.data ?: emptyList()

            withContext(Dispatchers.Main) {
                presenter.presentSkeletonVisibility(false)
                presenter.presentNotFoundVisibility(false)
                presenter.presentSearchTypeIcon(selectedTabItem)
                presenter.presentSearchTypeTab(selectedTabItem)
                presenter.presentBottomPromptItems(
                    getSearchPromptItems(lastGeneratedAiContent != null)
                )
                val displayData = buildAiContentDisplayData()
                if (displayData == null) {
                    isContentBlockExpanded = false
                    if (isHistoryMode) {
                        presenter.presentTopPromptItems(getSearchPromptItems(false))
                    }

                    val showPrompts = isHistoryMode && !getSearchPromptItems(false).isEmpty()

                    presenter.presentTopPromptsVisibility(showPrompts)
                    presenter.presentGeneratedAiContentVisibility(false, false)
                } else {
                    presenter.presentGeneratedAiContentData(displayData, lastGeneratedAiContentAvailable)
                    val hasCompleted =(displayData.completed > 0)
                    if (isHistoryMode) {
                        isContentBlockExpanded = !hasCompleted
                        val prompts = getSearchPromptItems(hasCompleted)
                        presenter.presentTopPromptItems(prompts)
                        val showPrompts = getSearchPromptItems(hasCompleted).isEmpty()
                        presenter.presentTopPromptsVisibility(!showPrompts)
                        presenter.presentGeneratedAiContentVisibility(!hasCompleted, true)
                    } else {
                        isContentBlockExpanded = !hasCompleted
                        presenter.presentGeneratedAiContentVisibility(false, false)
                    }
                }

                presentFilteredHistoryItems()
            }
        }
    }

    private fun buildAiContentDisplayData(): AiContentDisplayData? {
        return when (lastGeneratedAiContentType) {
            AiContentType.AI_CHAT -> {
                val chatItem = lastGeneratedAiContent?.aiChatItem ?: return null
                AiContentDisplayData(
                    image = chatItem.image ?: "",
                    title = lastGeneratedAiContent?.title ?: "",
                    type = lastGeneratedAiContentType,
                    started = chatItem.progress != null,
                    total = chatItem.goalsCount,
                    completed = chatItem.progress?.goalsPassed ?: 0
                )
            }
            AiContentType.PHRASES -> {
                val item = lastGeneratedAiContent?.aiPronunciationItem ?: return null
                AiContentDisplayData(
                    image = "",
                    title = lastGeneratedAiContent?.title ?: "",
                    type = lastGeneratedAiContentType,
                    started = item.started,
                    total = item.progress.total,
                    completed = item.progress.completed
                )
            }
            AiContentType.GRAMMAR_EXERCISE -> {
                val item = lastGeneratedAiContent?.aiGrammarExerciseItem ?: return null
                AiContentDisplayData(
                    image = "",
                    title = lastGeneratedAiContent?.title ?: "",
                    type = lastGeneratedAiContentType,
                    started = item.started,
                    total = 1,
                    completed = if (item.started) item.progress.completed else 0
                )
            }
            AiContentType.GRAMMAR_SPEAKING -> {
                val item = lastGeneratedAiContent?.aiGrammarSpeakingItem ?: return null
                AiContentDisplayData(
                    image = "",
                    title = lastGeneratedAiContent?.title ?: "",
                    type = lastGeneratedAiContentType,
                    started = item.started,
                    total = item.progress.total,
                    completed = item.progress.completed
                )
            }
            AiContentType.WORDS -> {
                val item = lastGeneratedAiContent?.aiWordsItem ?: return null
                AiContentDisplayData(
                    image = "",
                    title = lastGeneratedAiContent?.title ?: "",
                    type = lastGeneratedAiContentType,
                    started = item.started,
                    total = 1,
                    completed = if (item.started) item.progress.completed else 0
                )
            }
            AiContentType.UNKNOWN -> null
        }
    }

    private fun getSearchPromptItems(withContentItem: Boolean): List<SearchPromptItem> {
        val contentItems = if (lastGeneratedAiContent != null && withContentItem) {
            val image = if (lastGeneratedAiContentType == AiContentType.AI_CHAT) {
                lastGeneratedAiContent?.aiChatItem?.image ?: ""
            } else {
                ""
            }
            val title = lastGeneratedAiContent?.title ?: ""
            listOf(
                SearchPromptItem(
                    "",
                    true,
                    AiContentDisplayData(image, title, lastGeneratedAiContentType)
                )
            )
        } else {
            emptyList()
        }
        val promptItems = searchPromptsData.map { prompt ->
            SearchPromptItem(prompt, false, null)
        }
        return contentItems + promptItems
    }

    override fun searchTextChanged(text: String) {
        currentSearchText = text.trim()
        presenter.presentSendButtonVisibility(
            !isHistoryMode && currentSearchText.length >= MINIMAL_SEARCH_TERM_LENGTH
        )
        presenter.presentClearButtonVisibility(isHistoryMode && currentSearchText.isNotEmpty())
    }

    override fun requestSearchQuerySubmit(text: String) {
        val searchTerm = text.trim()
        if (searchTerm.length < MINIMAL_SEARCH_TERM_LENGTH) return

        isHistoryMode = true
        presenter.presentSearchErrorState(false)
        presenter.presentSendButtonVisibility(false)
        presenter.presentClearButtonVisibility(currentSearchText.isNotEmpty())
        presenter.presentHistoryButtonVisibility(false)
        presenter.presentHideKeyboard()
        presenter.presentBottomPromptsVisibility(false)
        presenter.presentSearchTypeVisibility(false)
        presenter.presentTopPromptsVisibility(false)
        presenter.presentGeneratedAiContentVisibility(false, false)
        presenter.presentHistoryItemsVisibility(true)
        presenter.presentSkeletonVisibility(true)
        generationJob?.cancel()
        generationJob = launch(Dispatchers.IO) {
            val response = searchHistoryNetworking.generateAiContent(searchTerm, selectedTabItem)
            if (response?.ok == true) {
                loadHeaderData()
                historyPages.clear()
                fetchAiHistoryPage(1)
                schedulePromptItemsUpdate()
            } else {
                if (response != null) {
                    generationLimitExceeded = response.exceededLimit
                }
                withContext(Dispatchers.Main) {
                    mixpanelAnalytics.SPEAK_SEARCH_RETURN_RESULT(
                        NOT_FOUND_ANALYTICS_RESULT,
                        selectedTabItem.aiContentType.typeForAnalytics
                    )
                    if (isHistoryMode) {
                        isHistoryMode = false
                        presenter.presentSkeletonVisibility(false)
                        presenter.presentSearchErrorState(true)
                        presenter.presentSearchNotFoundText(searchTerm)
                        presenter.presentSendButtonVisibility(
                            currentSearchText.length >= MINIMAL_SEARCH_TERM_LENGTH
                        )
                        presenter.presentClearButtonVisibility(false)
                        presenter.presentGeneratedAiContentVisibility(false, false)
                        presenter.presentHistoryItemsVisibility(false)
                        presenter.presentTopPromptsVisibility(false)
                        presenter.presentBottomPromptsVisibility(true)
                        presenter.presentSearchTypeVisibility(true)
                    }
                }
            }
        }
    }

    private fun schedulePromptItemsUpdate() {
        updatePromptsJob?.cancel()
        updatePromptsJob = launch(Dispatchers.IO) {
            delay(1500)
            updatePromptItems()
            delay(1500)
            updatePromptItems()
        }
    }

    private suspend fun updatePromptItems() {
        val response = searchHistoryNetworking.getAiContentSearchPrompts() ?: return
        searchPromptsData = response.data
        withContext(Dispatchers.Main) {
            presenter.presentBottomPromptItems(getSearchPromptItems(lastGeneratedAiContent != null))
            if (isHistoryMode) {
                val displayData = buildAiContentDisplayData()
                val showTopContent = displayData != null && displayData.completed > 0
                presenter.presentTopPromptItems(getSearchPromptItems(showTopContent))
            }
        }
    }

    override fun selectedTabChanged(position: Int) {
        selectedTabItem = AiTabLayoutItemType.getByPosition(position)
        presenter.presentSearchTypeIcon(selectedTabItem)
    }

    override fun requestLastGeneratedAiContent() {
        if (lastGeneratedAiContentAvailable) {
            mixpanelAnalytics.SPEAK_SEARCH_START_PRACTICE(lastGeneratedAiContentType.typeForAnalytics)
            when (lastGeneratedAiContentType) {
                AiContentType.AI_CHAT -> {
                    val chatItem = lastGeneratedAiContent?.aiChatItem ?: return
                    presenter.presentChatPractice(
                        chatItem.id,
                        localStorage.selectedChatDifficulty.toString()
                    )
                }
                AiContentType.PHRASES -> {
                    val item = lastGeneratedAiContent?.aiPronunciationItem ?: return
                    presenter.presentPhrasePack(item.id)
                }
                AiContentType.GRAMMAR_EXERCISE -> {
                    val item = lastGeneratedAiContent?.aiGrammarExerciseItem ?: return
                    presenter.presentGrammarExercise(item.id)
                }
                AiContentType.GRAMMAR_SPEAKING -> {
                    val item = lastGeneratedAiContent?.aiGrammarSpeakingItem ?: return
                    presenter.presentGrammarSpeaking(item.id)
                }
                AiContentType.WORDS -> {
                    val item = lastGeneratedAiContent?.aiWordsItem ?: return
                    if (item.started && item.ids != null) {
                        presenter.presentWordsPractice(item.ids)
                    } else {
                        presenter.presentWordsToLearn(item.id)
                    }
                }
                AiContentType.UNKNOWN -> Unit
            }
            return
        }
        showPaywall()
    }

    override fun onPromptItemClicked(item: SearchPromptItem) {
        if (!item.isContentItem) {
            mixpanelAnalytics.SPEAK_SEARCH_PRESS_SUGGESTION(item.promptText)
            presenter.presentSearchText(item.promptText)
            presenter.presentShowKeyboard()
            return
        }

        if (isHistoryMode) {
            isContentBlockExpanded = true
            presenter.presentTopPromptItems(getSearchPromptItems(false))
            presenter.presentGeneratedAiContentVisibility(true, true)
            return
        }

        val animate = !isContentBlockExpanded
        isContentBlockExpanded = true
        isHistoryMode = true
        presenter.presentHideKeyboard()
        presenter.presentSearchErrorState(false)
        presenter.presentNotFoundVisibility(false)
        presenter.presentHistoryButtonVisibility(false)
        presenter.presentSendButtonVisibility(false)
        presenter.presentClearButtonVisibility(currentSearchText.isNotEmpty())
        presenter.presentHistoryItemsVisibility(true)
        presenter.presentBottomPromptsVisibility(false)
        presenter.presentSearchTypeVisibility(false)
        presenter.presentTopPromptsVisibility(true)
        presenter.presentTopPromptItems(getSearchPromptItems(false))
        presenter.presentGeneratedAiContentVisibility(true, animate)
    }

    override fun requestClearText() {
        presenter.presentSearchText("")
        presenter.presentShowKeyboard()
    }

    override fun onHistoryButtonClicked() {
        isHistoryMode = true
        presenter.presentHideKeyboard()
        presenter.presentHistoryButtonVisibility(false)
        presenter.presentNotFoundVisibility(false)
        presenter.presentSearchErrorState(false)
        presenter.presentSendButtonVisibility(false)
        presenter.presentClearButtonVisibility(currentSearchText.isNotEmpty())
        presenter.presentHistoryItemsVisibility(true)
        presenter.presentBottomPromptsVisibility(false)
        presenter.presentSearchTypeVisibility(false)
        val showContentInTop = lastGeneratedAiContent != null && !isContentBlockExpanded
        val topItems = getSearchPromptItems(showContentInTop)
        presenter.presentTopPromptItems(topItems)
        presenter.presentTopPromptsVisibility(topItems.isNotEmpty())
        presenter.presentGeneratedAiContentVisibility(isContentBlockExpanded, false)
    }

    override fun onHistoryScrolledUp() {
        if (isContentBlockExpanded) {
            isContentBlockExpanded = false
            presenter.presentTopPromptItems(getSearchPromptItems(true))
            presenter.presentGeneratedAiContentVisibility(false, true)
        }
    }

    override fun onKeyboardShown() {
        if (isHistoryMode) {
            isHistoryMode = false
            val displayData = buildAiContentDisplayData()
            if (displayData != null && displayData.completed > 0) {
                isContentBlockExpanded = false
            }
            presenter.presentSkeletonVisibility(false)
            presenter.presentHistoryItemsVisibility(false)
            presenter.presentGeneratedAiContentVisibility(false, false)
            presenter.presentTopPromptsVisibility(false)
            presenter.presentBottomPromptsVisibility(true)
            presenter.presentSearchTypeVisibility(true)
            presenter.presentHistoryButtonVisibility(totalHistoryItemCount > 0)
        }
        presenter.presentSendButtonVisibility(currentSearchText.length >= MINIMAL_SEARCH_TERM_LENGTH)
        presenter.presentClearButtonVisibility(false)
        presenter.presentNotFoundVisibility(false)
        presenter.presentSearchErrorState(false)
    }

    companion object {
        private const val MINIMAL_SEARCH_TERM_LENGTH = 3
        private const val NOT_FOUND_ANALYTICS_RESULT = "Not Found"
        private const val PAGINATION_THRESHOLD = 5
    }
}
