package com.lolaspeak.lolaspeak.modules.grammar.interactor

import com.lolaspeak.lolaspeak.modules.achievement.model.AchievementItem
import com.lolaspeak.lolaspeak.modules.grammar.model.GrammarHeaderState
import com.lolaspeak.lolaspeak.modules.grammar.model.GrammarLevel
import com.lolaspeak.lolaspeak.modules.grammar.model.GrammarSearchItem
import com.lolaspeak.lolaspeak.modules.grammar.model.GrammarTopic
import com.lolaspeak.lolaspeak.modules.grammar.networking.GrammarNetworkingInput
import com.lolaspeak.lolaspeak.modules.grammar.presenter.GrammarPresenterInput
import com.lolaspeak.lolaspeak.modules.leaderboard.networking.LeaderboardNetworkingInput
import com.lolaspeak.lolaspeak.modules.leaderboardresult.model.LeaderboardResultData
import com.lolaspeak.lolaspeak.modules.profile.networking.ProfileNetworkingInput
import com.lolaspeak.lolaspeak.networking.model.grammar.GrammarExercise
import com.lolaspeak.lolaspeak.networking.model.grammar.GrammarExerciseState
import com.lolaspeak.lolaspeak.networking.model.grammar.GrammarExerciseType
import com.lolaspeak.lolaspeak.networking.model.grammar.GrammarNextPractice
import com.lolaspeak.lolaspeak.networking.model.grammar.GrammarProgramResponse
import com.lolaspeak.lolaspeak.networking.model.grammar.GrammarTopic as NetworkGrammarTopic
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.MixpanelAnalyticsInput
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.model.GrammarExerciseSource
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
import kotlinx.coroutines.async
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

class GrammarInteractor(
    private val presenter: GrammarPresenterInput,
    private val mixpanelAnalytics: MixpanelAnalyticsInput,
    private val grammarNetworking: GrammarNetworkingInput,
    private val profileNetworking: ProfileNetworkingInput,
    private val leaderboardNetworking: LeaderboardNetworkingInput,
    private val leaderboardMyXpService: LeaderboardMyXpServiceInput,
    private val localStorage: LocalStorageInput,
    private val paywallService: PaywallServiceInput
) : GrammarInteractorInput, CoroutineScope by MainScope() {

    private val user: UserInput = User()
    private var grammarProgram: GrammarProgramResponse? = null
    private var initializationJob: Job? = null
    private var isInitialized: Boolean = false
    private var grammarHeaderState: GrammarHeaderState = GrammarHeaderState.COLLAPSED
    private var currentLevelIndex: Int = -1
    private var searchLevelId: Int = -1
    private var expandedTopicIndex: Int = -1
    private var searchTopicId: Int = -1
    private var nextPractice: GrammarNextPractice? = null
    private var currentSearchText: String = ""
    private var isBannerVisible: Boolean = false

    override fun onResume() {
        updateGrammarData()
        checkXpChange()
        checkNewAchievements()
    }

    override fun onPause() {
        collapseExpandedHeader()
    }

    private fun updateGrammarData() {
        if (!isInitialized) {
            presenter.presentLoaderState(true)
        }
        if (nextPractice == null) {
            initializationJob?.cancel()
            initializationJob = launch(Dispatchers.IO) {
                grammarProgram = grammarNetworking.getGrammarProgram()
                if (!isInitialized) {
                    mixpanelAnalytics.GRAMMAR_TAB_OPEN()
                }
                withContext(Dispatchers.Main) {
                    if (grammarHeaderState == GrammarHeaderState.SEARCH) {
                        showCurrentSearchResult()
                    } else {
                        showGrammarData()
                        checkFeedbackNeeded()
                        checkFirstLoadTooltip()
                    }
                    presenter.presentLoaderState(false)
                }
                isInitialized = true
            }
            return
        }
        val isSubscribed = paywallService.getCurrentPaywallInfo()?.isSubscribed == true
        val practice = nextPractice!!
        nextPractice = null
        if (practice.locked && !isSubscribed) {
            presenter.presentPaywall(Source.GRAMMAR)
            return
        }
        mixpanelAnalytics.GRAMMAR_PRESS_NEXT_PRACTICE(practice.type)
        openGrammarExercise(
            practice.type,
            practice.id,
            practice.programId,
            GrammarExerciseSource.NEXT
        )
    }

    private fun showGrammarData() {
        val program = grammarProgram ?: return
        val levelIndex: Int
        if (searchLevelId != -1) {
            val id = searchLevelId
            searchLevelId = -1
            val index = program.data.indexOfFirst { it.id == id }
            levelIndex = if (index != -1) {
                index
            } else {
                getCurrentLevelIndex(program)
            }
        } else {
            levelIndex = getCurrentLevelIndex(program)
        }
        currentLevelIndex = levelIndex
        val levels = program.data.map { GrammarLevel(it) }
        presenter.presentGrammarLevels(levels, currentLevelIndex)
    }

    private fun getCurrentLevelIndex(program: GrammarProgramResponse): Int {
        val lastLevel = program.lastLevel ?: return 0
        val index = program.data.indexOfFirst { it.id == lastLevel }
        return if (index != -1) index else 0
    }

    private suspend fun checkFirstLoadTooltip() {
        if (!localStorage.getGrammarFirstLoadTooltipShown(user.id)) {
            localStorage.setGrammarFirstLoadTooltipShown(user.id, true)
            requestHeaderState(GrammarHeaderState.EXPANDED)
            delay(300)
            presenter.presentFirstLoadTooltip()
        }
    }

    private fun checkFeedbackNeeded() {
        val program = grammarProgram ?: return
        val exercises = program.data.flatMap { level ->
            level.data.flatMap { topic -> topic.items }
        }
        val completedTypes = exercises
            .filter { it.state == GrammarExerciseState.COMPLETED }
            .map { it.type }
            .toSet()
        if (completedTypes.size == GrammarExerciseType.entries.size &&
            !localStorage.getGrammarFeedbackShown(user.id)
        ) {
            mixpanelAnalytics.GRAMMAR_FEEDBACK_SHOWN()
            localStorage.setGrammarFeedbackShown(user.id, true)
            presenter.presentFeedbackModal()
        }
    }

    private fun checkXpChange() {
        launch(Dispatchers.IO) {
            leaderboardMyXpService.checkXpChange()
        }
    }

    private fun checkNewAchievements() {
        launch(Dispatchers.IO) {
            val achievementsProgressDeferred = async {
                profileNetworking.getAchievementsProgress()
            }
            val leaderboardResultDeferred = async {
                leaderboardNetworking.checkLeaderboardResult()
            }
            val achievementsProgress = achievementsProgressDeferred.await()
            val leaderboardResult = leaderboardResultDeferred.await()
            if (achievementsProgress != null) {
                val earnedAwards = achievementsProgress.completed.map { AchievementItem(it) }
                withContext(Dispatchers.Main) {
                    achievementsProgress.currentStreak?.let {
                        presenter.presentStreakDayCompleted(it)
                    }
                    for (achievementItem in earnedAwards) {
                        presenter.presentAchievement(achievementItem)
                        mixpanelAnalytics.ACHIEVEMENTS_VIEW_ACHIEVEMENT(
                            Source.GRAMMAR,
                            achievementItem.kind,
                            achievementItem.level
                        )
                    }
                }
            }
            val resultData = leaderboardResult?.data
            if (resultData != null) {
                presenter.presentLeaderboardResult(LeaderboardResultData(resultData))
            }
        }
    }

    override fun requestProfile() {
        presenter.presentProfile()
    }

    override fun requestHeaderState(state: GrammarHeaderState) {
        presenter.presentHeaderState(grammarHeaderState, state)
        grammarHeaderState = state
    }

    override fun requestLevel(position: Int) {
        if (currentLevelIndex != -1 && currentLevelIndex != position && searchTopicId == -1) {
            grammarProgram?.data?.getOrNull(position)?.let { level ->
                mixpanelAnalytics.GRAMMAR_LEVEL_CHANGE(level.name)
            }
        }
        currentLevelIndex = position
        val level = grammarProgram?.data?.getOrNull(currentLevelIndex) ?: return
        val isSubscribed = paywallService.getCurrentPaywallInfo()?.isSubscribed == true
        val levelModel = GrammarLevel(level)
        val unlockedTopics = level.data.filter { !it.locked || isSubscribed }
        val selectedTopic: NetworkGrammarTopic?
        if (searchTopicId != -1) {
            val id = searchTopicId
            searchTopicId = -1
            selectedTopic = unlockedTopics.firstOrNull { it.id == id }
        } else {
            selectedTopic = unlockedTopics.firstOrNull { topic ->
                val lastProgram = level.lastProgram
                lastProgram != null && topic.id == lastProgram
            }
        }
        val topicModels = level.data.map { topic ->
            GrammarTopic(topic, isSubscribed, topic == selectedTopic)
        }
        if (selectedTopic != null) {
            presenter.presentCurrentTopicBannerData(GrammarTopic(selectedTopic, isSubscribed, true))
        }
        expandedTopicIndex = topicModels.indexOfFirst { it.isExpanded }
        presenter.presentLevelData(levelModel)
        val expandedTopic = topicModels.firstOrNull { it.isExpanded }
        var currentExerciseIndex = -1
        if (expandedTopic != null) {
            val index = expandedTopic.exercises.indexOfFirst { it.state == GrammarExerciseState.CURRENT }
            if (index != -1) {
                currentExerciseIndex = index
            }
        }
        presenter.presentLevelTopics(topicModels, expandedTopicIndex, currentExerciseIndex)
    }

    override fun onTopicClicked(position: Int) {
        val level = grammarProgram?.data?.getOrNull(currentLevelIndex) ?: return
        val isSubscribed = paywallService.getCurrentPaywallInfo()?.isSubscribed == true
        val topic = level.data.getOrNull(position)
        if (topic != null && topic.locked && !isSubscribed) {
            presenter.presentPaywall(Source.GRAMMAR)
            return
        }
        expandedTopicIndex = if (position == expandedTopicIndex) -1 else position
        isBannerVisible = false
        presenter.presentCurrentTopicBannerVisibility(false)
        val topicModels = level.data.mapIndexed { index, networkTopic ->
            GrammarTopic(networkTopic, isSubscribed, index == expandedTopicIndex)
        }
        val expandedTopic = topicModels.firstOrNull { it.isExpanded }
        var currentExerciseIndex = -1
        if (expandedTopic != null) {
            val index = expandedTopic.exercises.indexOfFirst { it.state == GrammarExerciseState.CURRENT }
            if (index != -1) {
                currentExerciseIndex = index
            }
        }
        presenter.presentLevelTopics(topicModels, expandedTopicIndex, currentExerciseIndex)
    }

    override fun onExerciseClicked(
        topic: GrammarTopic,
        exercise: GrammarExercise,
        exerciseSource: GrammarExerciseSource
    ) {
        openGrammarExercise(exercise.type, exercise.id, topic.id, exerciseSource)
    }

    private fun openGrammarExercise(
        type: GrammarExerciseType,
        id: Int,
        programId: Int,
        exerciseSource: GrammarExerciseSource
    ) {
        when (type) {
            GrammarExerciseType.TOPIC -> presenter.presentGrammarTopic(id, programId)
            GrammarExerciseType.SPEAKING -> presenter.presentGrammarSpeaking(id, programId)
            GrammarExerciseType.THEORY -> presenter.presentGrammarTheory(id, programId, exerciseSource)
        }
    }

    override fun requestSearchOpen() {
        requestHeaderState(GrammarHeaderState.SEARCH)
        presenter.presentSearchOpen()
    }

    override fun requestSearchClose() {
        currentSearchText = ""
        requestHeaderState(GrammarHeaderState.COLLAPSED)
        presenter.presentSearchClose()
        presenter.presentNoResultState(false)
    }

    override fun searchTextChanged(text: String) {
        currentSearchText = text
        showCurrentSearchResult()
    }

    private fun showCurrentSearchResult() {
        val isSubscribed = paywallService.getCurrentPaywallInfo()?.isSubscribed == true
        val results: List<GrammarSearchItem> = if (currentSearchText.isNotEmpty()) {
            val levels = grammarProgram?.data
            if (levels != null) {
                levels.mapNotNull { level ->
                    val matchingTopics = level.data.filter { topic ->
                        topic.name.contains(currentSearchText, ignoreCase = true)
                    }
                    val topicItems = matchingTopics.map { topic ->
                        GrammarSearchItem(
                            level.id,
                            level.name,
                            GrammarTopic(topic, isSubscribed, false)
                        )
                    }
                    if (topicItems.isNotEmpty()) {
                        listOf(GrammarSearchItem(level.id, level.name, null)) + topicItems
                    } else {
                        null
                    }
                }.flatten()
            } else {
                emptyList()
            }
        } else {
            emptyList()
        }
        presenter.presentSearchResult(results)
        presenter.presentNoResultState(results.isEmpty() && currentSearchText.isNotEmpty())
    }

    override fun onSearchTopicClicked(item: GrammarSearchItem) {
        val topic = item.topic ?: return
        if (topic.available) {
            searchTopicId = topic.id
            searchLevelId = item.levelId
            requestSearchClose()
            showGrammarData()
        } else {
            presenter.presentPaywall(Source.GRAMMAR)
        }
    }

    override fun setNextPractice(nextPractice: GrammarNextPractice) {
        this.nextPractice = nextPractice
    }

    override fun collapseExpandedHeader() {
        if (grammarHeaderState == GrammarHeaderState.EXPANDED) {
            launch(Dispatchers.Main) {
                delay(150)
                requestHeaderState(GrammarHeaderState.COLLAPSED)
            }
        }
    }

    override fun onExpandedTopicVisibilityChanged(shouldShowBanner: Boolean) {
        if (expandedTopicIndex >= 0 && grammarHeaderState != GrammarHeaderState.SEARCH) {
            val topic = grammarProgram?.data?.getOrNull(currentLevelIndex)
                ?.data?.getOrNull(expandedTopicIndex)
            if (topic != null) {
                val isSubscribed = paywallService.getCurrentPaywallInfo()?.isSubscribed == true
                val topicModel = GrammarTopic(topic, isSubscribed, true)
                if (shouldShowBanner != isBannerVisible) {
                    isBannerVisible = shouldShowBanner
                    if (shouldShowBanner) {
                        presenter.presentCurrentTopicBannerVisibility(true)
                        presenter.presentCurrentTopicBannerData(topicModel)
                    } else {
                        presenter.presentCurrentTopicBannerVisibility(false)
                    }
                }
            }
            return
        }
        if (isBannerVisible) {
            isBannerVisible = false
            presenter.presentCurrentTopicBannerVisibility(false)
        }
    }

    override fun requestPaywallFromBadge() {
        presenter.presentPaywall(Source.PAYWALL_BADGE)
    }

    override fun requestGiftPurchaseScreen() {
        presenter.presentGiftPurchaseScreen()
    }
}
