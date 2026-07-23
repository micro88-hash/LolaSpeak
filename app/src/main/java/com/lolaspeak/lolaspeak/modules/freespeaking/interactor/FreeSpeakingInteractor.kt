package com.lolaspeak.lolaspeak.modules.freespeaking.interactor

import com.lolaspeak.lolaspeak.modules.freespeaking.model.FreeSpeakingCategoryItem
import com.lolaspeak.lolaspeak.modules.freespeaking.model.FreeSpeakingListType
import com.lolaspeak.lolaspeak.modules.freespeaking.model.FreeSpeakingProgramItem
import com.lolaspeak.lolaspeak.modules.freespeaking.model.FreeSpeakingProgramItemState
import com.lolaspeak.lolaspeak.modules.freespeaking.model.FreeSpeakingProgramSection
import com.lolaspeak.lolaspeak.modules.freespeaking.model.FreeSpeakingSelectedTopicItem
import com.lolaspeak.lolaspeak.modules.freespeaking.model.ProgramSectionsScrollingParams
import com.lolaspeak.lolaspeak.modules.freespeaking.networking.FreeSpeakingNetworkingInput
import com.lolaspeak.lolaspeak.modules.freespeaking.presenter.FreeSpeakingPresenterInput
import com.lolaspeak.lolaspeak.modules.freespeakingcategory.networking.FreeSpeakingCategoryNetworkingInput
import com.lolaspeak.lolaspeak.modules.paywall.model.PaywallType
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.MixpanelAnalyticsInput
import com.lolaspeak.lolaspeak.services.leaderboard.LeaderboardMyXpServiceInput
import com.lolaspeak.lolaspeak.services.localstorage.LocalStorageInput
import com.lolaspeak.lolaspeak.services.paywall.PaywallServiceInput
import com.lolaspeak.lolaspeak.services.user.User
import com.lolaspeak.lolaspeak.services.user.UserInput
import java.util.concurrent.atomic.AtomicBoolean
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.Job
import kotlinx.coroutines.MainScope
import kotlinx.coroutines.async
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

class FreeSpeakingInteractor(
    private val presenter: FreeSpeakingPresenterInput,
    private val freeSpeakingNetworking: FreeSpeakingNetworkingInput,
    private val freeSpeakingCategoryNetworking: FreeSpeakingCategoryNetworkingInput,
    private val paywallService: PaywallServiceInput,
    private val leaderboardMyXpService: LeaderboardMyXpServiceInput,
    private val mixpanelAnalytics: MixpanelAnalyticsInput,
    private val localStorage: LocalStorageInput
) : FreeSpeakingInteractorInput, CoroutineScope by MainScope() {

    private var initializationJob: Job? = null
    private val user: UserInput = User()
    private var completedTopicItemsCount: Int = -1
    private var freeSpeakingByTopicAvailable: Boolean = false
    private var freeSpeakingSelectedTopicItems: List<FreeSpeakingSelectedTopicItem> = emptyList()
    private var currentSelectedTopicItemId: Int = 0
    private var lastPracticedTopicItemId: Int = 0
    private var listType: FreeSpeakingListType = FreeSpeakingListType.PROGRAM
    private val isFirstLoad: AtomicBoolean = AtomicBoolean(true)
    private var expandedSectionIndex: Int = -1
    private var speakingProgramSections: List<FreeSpeakingProgramSection> = emptyList()
    private var lastCurrentItemIndex: Int = -1

    private fun initialize() {
        initializationJob?.cancel()
        initializationJob = launch(Dispatchers.IO) {
            val updateTopicsJob = launch { updateTopics() }
            val updateProgramJob = launch { updateProgram() }
            updateTopicsJob.join()
            updateProgramJob.join()
            withContext(Dispatchers.Main) {
                presenter.presentLoaderState(false)
                checkFeedbackNeeded()
            }
            isFirstLoad.set(false)
        }
    }

    private suspend fun updateTopics() {
        val topicsResponseDeferred = async { freeSpeakingNetworking.getFreeSpeakingByTopics() }
        val myTopicsResponseDeferred = async { freeSpeakingCategoryNetworking.getGeneratedAiChatList() }
        val topicsResponse = topicsResponseDeferred.await()
        val myTopicsResponse = myTopicsResponseDeferred.await()
        val showMyTopics = (myTopicsResponse?.data?.size ?: 0) > 0
        if (topicsResponse == null) return

        val normalCategories = topicsResponse.categories.map { FreeSpeakingCategoryItem(it) }
        val allCategoryItems = if (showMyTopics) {
            listOf(FreeSpeakingCategoryItem.createMyTopicsItem()) + normalCategories
        } else {
            normalCategories
        }

        freeSpeakingByTopicAvailable = topicsResponse.freeSpeaking.available

        val newSelectedTopics = topicsResponse.freeSpeaking.data.map { topic ->
            val category = topicsResponse.categories.firstOrNull { category ->
                category.topics.any { it.id == topic.id }
            }
            FreeSpeakingSelectedTopicItem(
                topic,
                category,
                freeSpeakingByTopicAvailable
            )
        }

        if (newSelectedTopics != freeSpeakingSelectedTopicItems) {
            freeSpeakingSelectedTopicItems = newSelectedTopics
            currentSelectedTopicItemId = newSelectedTopics.firstOrNull()?.id ?: 0
        }

        withContext(Dispatchers.Main) {
            updateStartTopicItemButton()
            val selectedIndex = freeSpeakingSelectedTopicItems.indexOfFirst {
                it.id == currentSelectedTopicItemId
            }
            presenter.presentSelectedTopicItems(
                freeSpeakingSelectedTopicItems,
                selectedIndex
            )
            presenter.presentCategoryItems(allCategoryItems)
        }
    }

    private suspend fun updateProgram() {
        val responseDeferred = async { freeSpeakingNetworking.getFreeSpeakingProgram() }
        val subscriptionDataDeferred = async { paywallService.getSubscriptionData() }
        val response = responseDeferred.await()
        val subscriptionData = subscriptionDataDeferred.await()
        if (response == null) return

        val flatNetworkItems = response.data.flatMap { it.items }
        val currentItemIndex = flatNetworkItems.indexOfFirst { item ->
            item.available &&
                !item.locked &&
                (item.progress == null || !item.progress.completed)
        }
        val currentNetworkItem = flatNetworkItems.getOrNull(currentItemIndex)

        speakingProgramSections = response.data.mapIndexed { sectionIndex, section ->
            val items = section.items.map { networkItem ->
                val state = when {
                    networkItem == currentNetworkItem -> FreeSpeakingProgramItemState.CURRENT
                    networkItem.locked -> FreeSpeakingProgramItemState.LOCKED
                    !networkItem.available -> FreeSpeakingProgramItemState.FUTURE
                    else -> FreeSpeakingProgramItemState.NORMAL
                }
                FreeSpeakingProgramItem(networkItem, state)
            }
            if (lastCurrentItemIndex != currentItemIndex) {
                if (items.any { it.state == FreeSpeakingProgramItemState.CURRENT }) {
                    expandedSectionIndex = sectionIndex
                }
            }
            FreeSpeakingProgramSection(
                section,
                sectionIndex == expandedSectionIndex,
                items
            )
        }

        val needsFallback = if (lastCurrentItemIndex != currentItemIndex) {
            expandedSectionIndex == -1
        } else {
            !subscriptionData.isSubscribed && expandedSectionIndex == -1
        }
        if (needsFallback) {
            expandedSectionIndex = speakingProgramSections.indexOfLast { section ->
                section.items.any { it.state == FreeSpeakingProgramItemState.NORMAL }
            }
            speakingProgramSections = speakingProgramSections.mapIndexed { index, section ->
                section.copy(expanded = index == expandedSectionIndex)
            }
        }

        val scrollingParams = ProgramSectionsScrollingParams(
            lastCurrentItemIndex != currentItemIndex,
            expandedSectionIndex,
            getCurrentItemIndexInExpandedSection()
        )
        lastCurrentItemIndex = currentItemIndex

        withContext(Dispatchers.Main) {
            presenter.presentProgramSections(speakingProgramSections, scrollingParams)
        }
    }

    private fun getCurrentItemIndexInExpandedSection(): Int {
        val expandedSection = speakingProgramSections.firstOrNull { it.expanded } ?: return -1
        return expandedSection.items.indexOfFirst {
            it.state == FreeSpeakingProgramItemState.CURRENT
        }
    }

    private fun checkFeedbackNeeded() {
        val topicsCompleted = freeSpeakingSelectedTopicItems.count { it.completed }
        val programCompleted = speakingProgramSections.flatMap { it.items }.count { it.completed }
        val totalCompleted = topicsCompleted + programCompleted
        if (!localStorage.getFreeSpeakingFeedbackShown(user.id) &&
            completedTopicItemsCount == 0 &&
            totalCompleted == 1
        ) {
            localStorage.setFreeSpeakingFeedbackShown(user.id, true)
            presenter.presentFeedbackModal(lastPracticedTopicItemId)
        }
        completedTopicItemsCount = totalCompleted
    }

    override fun close() {
        presenter.close()
    }

    override fun onResume() {
        mixpanelAnalytics.SPEAK_AI_CHATS_VIEW()
        initialize()
        checkXpChange()
    }

    private fun checkXpChange() {
        launch(Dispatchers.IO) {
            leaderboardMyXpService.checkXpChange()
        }
    }

    override fun requestCategoryTopicItemsList(item: FreeSpeakingCategoryItem) {
        if (item.isMyTopicsItem) {
            presenter.presentMyTopicItemsList()
        } else {
            presenter.presentCategoryTopicItemsList(item)
        }
    }

    override fun setCurrentFreeSpeakingTopic(position: Int) {
        val topic = freeSpeakingSelectedTopicItems.getOrNull(position) ?: return
        if (topic.id == currentSelectedTopicItemId) return
        currentSelectedTopicItemId = topic.id
        updateStartTopicItemButton()
    }

    private fun updateStartTopicItemButton() {
        val selectedTopic = freeSpeakingSelectedTopicItems.firstOrNull {
            it.id == currentSelectedTopicItemId
        }
        presenter.presentStartTopicItemButton(
            freeSpeakingByTopicAvailable,
            selectedTopic?.started ?: false
        )
    }

    override fun startSelectedTopicItem() {
        if (freeSpeakingByTopicAvailable) {
            lastPracticedTopicItemId = currentSelectedTopicItemId
            presenter.presentChatPractice(
                currentSelectedTopicItemId,
                localStorage.selectedChatDifficulty.toString()
            )
        } else {
            showPaywall()
        }
    }

    override fun requestFreeSpeakingProgram() {
        if (listType != FreeSpeakingListType.PROGRAM) {
            listType = FreeSpeakingListType.PROGRAM
            presenter.presentFreeSpeakingProgram()
        }
    }

    override fun requestFreeSpeakingTopics() {
        if (listType != FreeSpeakingListType.TOPICS) {
            listType = FreeSpeakingListType.TOPICS
            presenter.presentFreeSpeakingTopics()
        }
    }

    override fun onSectionSelected(index: Int) {
        expandedSectionIndex = if (index == expandedSectionIndex) -1 else index
        speakingProgramSections = speakingProgramSections.mapIndexed { sectionIndex, section ->
            section.copy(expanded = sectionIndex == expandedSectionIndex)
        }
        presenter.presentProgramSections(
            speakingProgramSections,
            ProgramSectionsScrollingParams(
                expandedSectionIndex != -1,
                expandedSectionIndex,
                getCurrentItemIndexInExpandedSection()
            )
        )
    }

    override fun requestProgramItem(item: FreeSpeakingProgramItem) {
        when (item.state) {
            FreeSpeakingProgramItemState.NORMAL,
            FreeSpeakingProgramItemState.CURRENT -> {
                lastPracticedTopicItemId = item.id
                presenter.presentChatPractice(
                    item.id,
                    localStorage.selectedChatDifficulty.toString()
                )
            }
            FreeSpeakingProgramItemState.FUTURE -> {
                presenter.presentLockedContentHint()
            }
            FreeSpeakingProgramItemState.LOCKED -> {
                showPaywall()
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
}
