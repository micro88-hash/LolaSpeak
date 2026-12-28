package com.lolaspeak.lolaspeak.modules.journey.interactor

import com.lolaspeak.lolaspeak.BuildConfig
import com.lolaspeak.lolaspeak.components.FiveStarRateModal
import com.lolaspeak.lolaspeak.modules.achievement.model.AchievementItem
import com.lolaspeak.lolaspeak.modules.feedback.model.FeedbackDialogKind
import com.lolaspeak.lolaspeak.modules.journey.model.JourneyData
import com.lolaspeak.lolaspeak.modules.journey.model.JourneyFlowData
import com.lolaspeak.lolaspeak.modules.journey.model.JourneyFlowType
import com.lolaspeak.lolaspeak.modules.journey.model.JourneyItem
import com.lolaspeak.lolaspeak.modules.journey.model.JourneyItemState
import com.lolaspeak.lolaspeak.modules.journey.model.JourneyItemTrailType
import com.lolaspeak.lolaspeak.modules.journey.model.JourneyItemType
import com.lolaspeak.lolaspeak.modules.journey.model.JourneyNextSectionItem
import com.lolaspeak.lolaspeak.modules.journey.model.NewJourneyItemFeedback
import com.lolaspeak.lolaspeak.modules.journey.networking.JourneyNetworkingInput
import com.lolaspeak.lolaspeak.modules.journey.presenter.JourneyPresenterInput
import com.lolaspeak.lolaspeak.modules.leaderboard.networking.LeaderboardNetworkingInput
import com.lolaspeak.lolaspeak.modules.leaderboardresult.model.LeaderboardResultData
import com.lolaspeak.lolaspeak.modules.profile.model.LeaderboardButtonsData
import com.lolaspeak.lolaspeak.modules.profile.networking.ProfileNetworkingInput
import com.lolaspeak.lolaspeak.modules.readingchats.model.ChatDifficulty
import com.lolaspeak.lolaspeak.networking.model.feedbacks.JourneyItemFeedbackRequestData
import com.lolaspeak.lolaspeak.networking.model.feedbacks.NewJourneyItemFeedbackRequestData
import com.lolaspeak.lolaspeak.networking.model.journey.JourneyWordsProgressRequest
import com.lolaspeak.lolaspeak.networking.model.journey_v4.JourneyItemTypeData
import com.lolaspeak.lolaspeak.networking.model.leaderboard.LeaderboardMyXpResponse
import com.lolaspeak.lolaspeak.services.analytics.internal.InternalAnalyticsInput
import com.lolaspeak.lolaspeak.services.analytics.internal_v2.InternalAnalyticsV2Input
import com.lolaspeak.lolaspeak.services.analytics.internal_v2.model.PracticeRateSource
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.MixpanelAnalyticsInput
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.model.JourneySectionType
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.model.LeaderboardSource
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.model.Source
import com.lolaspeak.lolaspeak.services.leaderboard.LeaderboardMyXpServiceInput
import com.lolaspeak.lolaspeak.services.localstorage.LocalStorageInput
import com.lolaspeak.lolaspeak.services.paywall.PaywallServiceInput
import com.lolaspeak.lolaspeak.services.remoteconfig.RemoteConfigServiceInput
import com.lolaspeak.lolaspeak.services.user.User
import com.lolaspeak.lolaspeak.services.user.UserInput
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.Job
import kotlinx.coroutines.MainScope
import kotlinx.coroutines.async
import kotlinx.coroutines.coroutineScope
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import kotlin.math.abs
import kotlin.math.sign

class JourneyInteractor(
    private val presenter: JourneyPresenterInput,
    private val localStorage: LocalStorageInput,
    private val paywallService: PaywallServiceInput,
    private val journeyNetworking: JourneyNetworkingInput,
    private val profileNetworking: ProfileNetworkingInput,
    private val leaderboardNetworking: LeaderboardNetworkingInput,
    private val remoteConfigService: RemoteConfigServiceInput,
    private val leaderboardMyXpService: LeaderboardMyXpServiceInput,
    private val mixpanelAnalytics: MixpanelAnalyticsInput,
    private val internalAnalytics: InternalAnalyticsInput,
    private val internalAnalyticsV2: InternalAnalyticsV2Input
) : JourneyInteractorInput, CoroutineScope by MainScope() {

    private val user: UserInput = User()
    private var journeyFlowData: JourneyFlowData? = null
    private var journeyItems: List<JourneyItem> = emptyList()
    private val shownJourneyNotifications = mutableSetOf<JourneyItemType>()
    private var isJourneyScreenVisible: Boolean = false
    private var journeyTabOpenedEventTracked: Boolean = false
    private var highlightedIndex: Int = -1
    private var highlightedItem: JourneyItem? = null
    private var initializationJob: Job? = null
    private var lastEpisodeId: Int? = null
    private var lastCourseId: Int? = null
    private var lastOpenedJourneyItem: JourneyItem? = null
    private var visibleSectionNumber: Int = -1
    private var isFirstScroll: Boolean = true
    private var returningFromPractice: Boolean = false
    private var canShowWidgetPicker: Boolean = false
    private var selectedSectionId: Int = -1
    private var inProgressSectionId: Int = -1
    private var currentSectionName: String = ""
    private var currentSectionImage: String = ""
    private var currentSectionLessons: Int = 0
    private var nextSectionItem: JourneyNextSectionItem? = null
    private var journeyItemTypeSettingsMode: FiveStarRateModal.JourneyItemTypeSettingsMode =
        FiveStarRateModal.JourneyItemTypeSettingsMode.HIDDEN

    override fun onViewCreated() {
        presenter.notifyFirstLoadStarted()
    }

    override fun onPause() {
        isJourneyScreenVisible = false
    }

    override fun onResume() {
        isJourneyScreenVisible = true
        initializationJob?.cancel()
        initializationJob = launch(Dispatchers.IO) {
            val leaderboardMyXp = leaderboardNetworking.getLeaderboardMyXp()
            if (leaderboardMyXp != null) {
                val previousXp = leaderboardMyXpService.myXpData?.userXp
                val currentXp = leaderboardMyXp.data?.userXp
                val xpDelta = if (previousXp != null && currentXp != null && currentXp > previousXp) {
                    currentXp - previousXp
                } else {
                    null
                }
                val buttonsData = LeaderboardButtonsData(leaderboardMyXp)
                withContext(Dispatchers.Main) {
                    presenter.presentLeaderboardButton(buttonsData, xpDelta)
                }
                leaderboardMyXpService.myXpData = leaderboardMyXp.data
            }
            launch(Dispatchers.IO) {
                onResumeContinuation(leaderboardMyXp)
            }
        }
    }

    private suspend fun onResumeContinuation(leaderboardMyXp: LeaderboardMyXpResponse?) {
        if (returningFromPractice) {
            // offline: the item opened from the journey is passed when its practice was finished
            lastOpenedJourneyItem?.takeIf { it.itemId != 0 }?.let { journeyNetworking.completeJourneyItemIfFinished(it.itemId) }
        }
        if (journeyFlowData == null) {
            journeyFlowData = journeyNetworking.getJourneyFlowVersion()
        }
        withContext(Dispatchers.Main) {
            presenter.presentHeader(journeyFlowData?.currentFlow == JourneyFlowType.V3)
        }
        if (journeyItems.isEmpty()) {
            updateAllJourneyItems(isFirstLoad = true)
        } else if (journeyFlowData?.currentFlow == JourneyFlowType.V3) {
            val prevHighlightedIndex = highlightedIndex
            val prevUnitNumber = highlightedItem?.unitNumber ?: 0
            val prevSectionNumber = highlightedItem?.sectionNumber ?: 0
            val prevSectionName = currentSectionName
            val prevSectionImage = currentSectionImage
            val prevSectionLessons = currentSectionLessons

            updateAllJourneyItems(isFirstLoad = false)

            val newUnitNumber = highlightedItem?.unitNumber ?: 0
            val newSectionNumber = highlightedItem?.sectionNumber ?: 0

            if (returningFromPractice && newUnitNumber != prevUnitNumber && prevUnitNumber != 0) {
                val showSectionCompleted = newSectionNumber != prevSectionNumber && prevSectionNumber != 0
                showUnitCompletedCongratulation(
                    prevUnitNumber,
                    showSectionCompleted,
                    prevSectionNumber,
                    prevSectionName,
                    prevSectionImage,
                    prevSectionLessons
                )
            }

            if (returningFromPractice && prevHighlightedIndex != highlightedIndex) {
                val prevItem = journeyItems.getOrNull(prevHighlightedIndex - 1)
                if (leaderboardMyXp != null && !leaderboardMyXp.assigned && prevItem != null &&
                    prevItem.unitNumber == 1 &&
                    (prevItem.type == JourneyItemType.UNIT || prevItem.type == JourneyItemType.UNIT_NEW)
                ) {
                    requestCompetitionStart(LeaderboardSource.JOURNEY_ITEM_2)
                } else {
                    checkNewJourneyFeedbackNeeded()
                }
            } else {
                checkLockedItem()
            }
        } else {
            checkCurrentItem()
        }
        returningFromPractice = false
    }

    override fun selectedEnglishLevelChanged() {
        isFirstScroll = true
        presenter.presentCurrentPosition()
        launch(Dispatchers.IO) {
            isFirstScroll = true
            selectedSectionId = -1
            inProgressSectionId = -1
            updateAllJourneyItems(isFirstLoad = false)
        }
    }

    override fun setCanShowWidgetPicker(canShowWidgetPicker: Boolean) {
        this.canShowWidgetPicker = canShowWidgetPicker
    }

    override fun setReturnedFromPractice() {
        returningFromPractice = true
    }

    override fun setCurrentSectionId(selectedSectionId: Int) {
        if (selectedSectionId == -1 || selectedSectionId == this.selectedSectionId) return
        this.selectedSectionId = selectedSectionId
        presenter.presentJourneyItems(emptyList())
        presenter.presentNextSections(emptyList())
        presenter.presentLoaderState(true)
    }

    private suspend fun checkCurrentItem() = coroutineScope {
        val item = highlightedItem ?: return@coroutineScope
        val updates = journeyNetworking.checkJourneyUpdates(
            item.unitId,
            item.type.name,
            item.state.name
        )

        if (updates == null || !updates.modified) {
            withContext(Dispatchers.Main) {
                presenter.presentCurrentPosition()
            }
            requestJourneyFlowNotification()
            updateStatusButtonsOldFlow()
            checkLockedItem()
            return@coroutineScope
        }

        if (updates.current == "CURRENT") {
            updateAllJourneyItems(isFirstLoad = false)
            return@coroutineScope
        }

//        launch {
//            internalAnalytics.eventJourneysItemFinished(item.type.name)
//        }

        item.state = JourneyItemState.COMPLETED
        lastOpenedJourneyItem = highlightedItem

        val tempJourneyItems = journeyItems.map { it.copy() }.toMutableList()

        tempJourneyItems.getOrNull(highlightedIndex - 1)?.trailType = JourneyItemTrailType.STRAIGHT

        highlightedIndex++
        var nextItem = tempJourneyItems.getOrNull(highlightedIndex)

        if (nextItem != null &&
            (nextItem.type == JourneyItemType.UNIT || nextItem.type == JourneyItemType.UNIT_NEW)
        ) {
            nextItem.state = JourneyItemState.COMPLETED
            tempJourneyItems.getOrNull(highlightedIndex - 1)?.trailType = JourneyItemTrailType.STRAIGHT
            highlightedIndex++
            nextItem = tempJourneyItems.getOrNull(highlightedIndex)
        }

        nextItem?.state = JourneyItemState.parse(updates.next ?: "")
        highlightedItem = nextItem

        tempJourneyItems.getOrNull(highlightedIndex)?.trailType = JourneyItemTrailType.TO_LEFT
        tempJourneyItems.getOrNull(highlightedIndex - 1)?.trailType = JourneyItemTrailType.TO_RIGHT
        tempJourneyItems.lastOrNull()?.trailType = JourneyItemTrailType.NONE

        journeyItems = tempJourneyItems

        withContext(Dispatchers.Main) {
            showJourneyItems()
        }
        updateAllJourneyItems(isFirstLoad = false)
        checkOldJourneyFeedbackNeeded()
    }

    private suspend fun updateAllJourneyItems(isFirstLoad: Boolean) {
        val newJourney = journeyFlowData?.currentFlow == JourneyFlowType.V3
        val journeyData = when {
            newJourney -> {
                val response = if (selectedSectionId != -1 && selectedSectionId != inProgressSectionId) {
                    journeyNetworking.getJourneysNewFlow(selectedSectionId)
                } else {
                    val defaultResponse = journeyNetworking.getJourneysNewFlow()
                    if (defaultResponse != null) {
                        val currentSectionId = defaultResponse.journeySections.currentSection.id
                        inProgressSectionId = currentSectionId
                        selectedSectionId = currentSectionId
                    }
                    defaultResponse
                }
                response?.let { JourneyData(it) }
            }
            else -> {
                val response = journeyNetworking.getJourneysOldFlow()
                response?.let { JourneyData(it) }
            }
        }

        journeyNetworking.startStreakChallenge()

        if (journeyData != null) {
            currentSectionName = journeyData.currentSectionName
            currentSectionImage = journeyData.currentSectionImage
            currentSectionLessons = journeyData.currentSectionLessons
            journeyItemTypeSettingsMode = when {
                !newJourney -> FiveStarRateModal.JourneyItemTypeSettingsMode.HIDDEN
                journeyData.itemTypesDisablingAllowed ->
                    FiveStarRateModal.JourneyItemTypeSettingsMode.FULL_EXTENDED_UI
                else -> FiveStarRateModal.JourneyItemTypeSettingsMode.SETTINGS_BUTTON_ONLY
            }

            val tempJourneyItems = mutableListOf<JourneyItem>()
            journeyData.journeySections.forEachIndexed { sectionIndex, section ->
                section.units.forEachIndexed { unitIndex, unit ->
                    val unitNumber = unitIndex + 1
                    val sectionNumber = if (newJourney) section.position else sectionIndex + 1
                    val unitName = unit.name.orEmpty()
                    tempJourneyItems.add(
                        JourneyItem(
                            type = if (newJourney) JourneyItemType.UNIT_NEW else JourneyItemType.UNIT,
                            state = JourneyItemState.parse(
                                unit.items.firstOrNull()?.state.orEmpty()
                            ),
                            unitNumber = unitNumber,
                            unitName = unitName,
                            sectionNumber = sectionNumber,
                            sectionName = section.name,
                            showChangeFilter = unit.items.isEmpty()
                        )
                    )
                    for (unitItem in unit.items) {
                        val isGuidedSpeaking = unitItem.isGuidedSpeaking == true
                        tempJourneyItems.add(
                            JourneyItem(
                                type = JourneyItemType.parseFromJourney(unitItem.type, isGuidedSpeaking, newJourney),
                                state = JourneyItemState.parse(unitItem.state),
                                coverImage = unitItem.coverImage.orEmpty(),
                                coverVideo = unitItem.coverVideo.orEmpty(),
                                largePreviewImage = unitItem.largePreviewImage.orEmpty(),
                                largePreviewVideo = unitItem.largePreviewVideo.orEmpty(),
                                id = unitItem.id,
                                itemId = unitItem.itemId,
                                unitId = unit.id,
                                courseId = unitItem.courseId,
                                unitNumber = unitNumber,
                                unitName = unitName,
                                sectionNumber = sectionNumber,
                                sectionName = section.name,
                                isLoscarMode = unitItem.isLoscarMode == true,
                                englishLevel = unitItem.englishLevel ?: ChatDifficulty.BEGINNER.toString(),
                                isGuidedSpeaking = isGuidedSpeaking,
                                started = unitItem.started == true,
                                useReadAndSpeakMode = unitItem.useReadAndSpeakMode == true,
                                improveEpisodesPronunciation = unitItem.improveEpisodesPronunciation == true
                            )
                        )
                    }
                }
            }

            highlightedIndex = 0
            highlightedItem = null
            tempJourneyItems.forEachIndexed { index, item ->
                item.position = index
                if (item.state == JourneyItemState.CURRENT || item.state == JourneyItemState.LOCKED) {
                    highlightedIndex = index
                    highlightedItem = item
                }
            }

            tempJourneyItems
                .filter { it.type == JourneyItemType.UNIT_NEW && it.state == JourneyItemState.UNDEFINED }
                .forEach { unitItem ->
                    val nextDefined = tempJourneyItems
                        .drop(unitItem.position + 1)
                        .firstOrNull { it.state != JourneyItemState.UNDEFINED }
                    if (nextDefined != null) {
                        unitItem.state = nextDefined.state
                    } else {
                        unitItem.state = JourneyItemState.FUTURE
                    }
                }

            tempJourneyItems.lastOrNull()
                ?.takeIf { it.type == JourneyItemType.UNIT_NEW }
                ?.let { it.showChangeFilter = false }

            tempJourneyItems.getOrNull(highlightedIndex)?.trailType = JourneyItemTrailType.TO_LEFT
            tempJourneyItems.getOrNull(highlightedIndex - 1)?.trailType = JourneyItemTrailType.TO_RIGHT

            tempJourneyItems.lastOrNull()?.let { lastItem ->
                lastItem.trailType = if (journeyData.nextSection != null) {
                    if (highlightedIndex == tempJourneyItems.lastIndex) {
                        JourneyItemTrailType.TO_LEFT
                    } else {
                        JourneyItemTrailType.TO_RIGHT
                    }
                } else {
                    JourneyItemTrailType.NONE
                }
            }

            journeyItems = tempJourneyItems

            val allItemsCompleted = getAllItemsCompleted(tempJourneyItems)
            nextSectionItem = journeyData.nextSection?.let { nextSection ->
                JourneyNextSectionItem(nextSection, allItemsCompleted, true)
            }

            val imagesToCache = journeyItems.asSequence()
                .drop(highlightedIndex)
                .take(3)
                .filter { it.largePreviewImage.isNotEmpty() }
                .take(2)
                .map { it.largePreviewImage }
                .toList()
            presenter.preloadPreviewImages(imagesToCache)

            if (journeyData.congratulationNeeded) {
                shownJourneyNotifications.clear()
            }
            trackJourneyTabOpenedEvent(newJourney, allItemsCompleted)

            withContext(Dispatchers.Main) {
                if (journeyData.congratulationNeeded) {
                    showUnitCompletedCongratulation(
                        journeyData.unitsPassedCount,
                        false,
                        0,
                        "",
                        "",
                        0
                    )
                } else if (isJourneyScreenVisible) {
                    checkNewAchievements()
                }
                presenter.presentStreakButton(journeyData.streaksCount, journeyData.streakActivated)
                presenter.presentCurrentSectionName(currentSectionName)
                showJourneyItems()
                presenter.presentLoaderState(false)
            }
        }
        finishJourneyLoad(isFirstLoad)
    }

    private suspend fun finishJourneyLoad(isFirstLoad: Boolean) {
        withContext(Dispatchers.Main) {
            if (isFirstLoad) {
                presenter.notifyFirstLoadCompleted()
            } else {
                presenter.hideParentLoader()
            }
        }
    }

    private suspend fun updateStatusButtonsOldFlow() {
        val response = journeyNetworking.getJourneysOldFlow() ?: return
        withContext(Dispatchers.Main) {
            presenter.presentStreakButton(response.streaksCount, response.streakActivated)
        }
    }

    private fun getAllItemsCompleted(items: List<JourneyItem>): Boolean {
        val contentItems = items.filter {
            it.type != JourneyItemType.UNIT && it.type != JourneyItemType.UNIT_NEW
        }
        if (contentItems.isEmpty()) return true
        return contentItems.all {
            it.state == JourneyItemState.COMPLETED || it.state == JourneyItemState.COMPLETED_LOCKED
        }
    }

    private fun trackJourneyTabOpenedEvent(newJourney: Boolean, allItemsCompleted: Boolean) {
        if (!isJourneyScreenVisible || journeyTabOpenedEventTracked) return
        journeyTabOpenedEventTracked = true
        if (newJourney) {
            val sectionType = if (allItemsCompleted) JourneySectionType.OLD else JourneySectionType.CURRENT
            mixpanelAnalytics.JOURNEY_TAB_OPENED(sectionType)
        } else {
            mixpanelAnalytics.JOURNEY_TAB_OPENED(null)
        }
    }

    private fun checkLockedItem() {
        if (isJourneyScreenVisible && highlightedItem?.state == JourneyItemState.LOCKED) {
            presenter.presentLockedJourneyContentHint()
        }
    }

    private fun showUnitCompletedCongratulation(
        unitsPassedCount: Int,
        showSectionCompleted: Boolean,
        sectionNumber: Int,
        sectionName: String,
        sectionImage: String,
        sectionLessons: Int
    ) {
        mixpanelAnalytics.JOURNEY_UNIT_COMPLETED()
        if (showSectionCompleted) {
            mixpanelAnalytics.JOURNEY_SECTION_COMPLETED()
        }
        presenter.presentUnitCompleted(
            unitsPassedCount,
            showSectionCompleted,
            sectionNumber,
            sectionName,
            sectionImage,
            sectionLessons
        )
    }

    private fun showJourneyItems() {
        presenter.presentJourneyItems(journeyItems)
        val nextSections = nextSectionItem?.let { listOf(it) } ?: emptyList()
        presenter.presentNextSections(nextSections)
        presenter.presentCurrentPosition()
        requestJourneyFlowNotification()
    }

    private fun checkNewJourneyFeedbackNeeded() {
        val wordsPracticeCount = localStorage.getWordsPracticeCount(user.id)
        val shouldShowWidget = (wordsPracticeCount - 1) % 15 == 0 &&
            !localStorage.getDailyWordsWidgetModalShown(user.id, wordsPracticeCount)
        val lastType = lastOpenedJourneyItem?.type
        if (canShowWidgetPicker && shouldShowWidget &&
            (lastType == JourneyItemType.WORDS || lastType == JourneyItemType.WORDS_IN_PROGRESS)
        ) {
            localStorage.setDailyWordsWidgetModalShown(user.id, wordsPracticeCount, true)
            presenter.presentDailyWordsWidgetModal()
            return
        }
        showFiveStarRateFeedback()
    }

    private fun checkOldJourneyFeedbackNeeded() {
        val lastItem = lastOpenedJourneyItem
        if (lastItem?.unitNumber == 1 && lastItem.sectionNumber == 1 && lastItem.type == JourneyItemType.EPISODES) {
            return
        }
        if (lastItem?.unitNumber == 1 && lastItem.sectionNumber == 1 && lastItem.type == JourneyItemType.TIPS) {
            if (!localStorage.getOneOffUserFeedbackShown(user.id)) {
                localStorage.setOneOffUserFeedbackShown(user.id, true)
                val nextItem = journeyItems.getOrNull(1)
                presenter.presentFeedbackModal(
                    FeedbackDialogKind.FEEDBACK_EPISODE,
                    nextItem?.id ?: 0,
                    nextItem?.courseId ?: 0
                )
                return
            }
            showFiveStarRateFeedback()
            return
        }
        if (lastEpisodeId != null && lastCourseId != null) {
            if (!localStorage.getCourseUserFeedbackShown(user.id, lastCourseId.toString())) {
                launch(Dispatchers.IO) {
                    val courseCompleted = journeyNetworking.checkCourseIsCompleted(lastCourseId!!)
                    if (courseCompleted?.coursePassed == true) {
                        localStorage.setCourseUserFeedbackShown(user.id, lastCourseId.toString(), true)
                        withContext(Dispatchers.Main) {
                            presenter.presentFeedbackModal(
                                FeedbackDialogKind.FEEDBACK_COURSE,
                                lastEpisodeId!!,
                                lastCourseId!!
                            )
                        }
                    } else {
                        withContext(Dispatchers.Main) {
                            showFiveStarRateFeedback()
                        }
                    }
                }
                return
            }
            showFiveStarRateFeedback()
            return
        }
        showFiveStarRateFeedback()
    }

    override fun sendFiveStarRateResult(result: Int, requestJourneySettings: Boolean, requestToDisableItemType: Boolean) {
        if (lastOpenedJourneyItem != null) {
            val lastItem = lastOpenedJourneyItem!!
            val flow = journeyFlowData?.currentFlow
            when {
                flow != JourneyFlowType.V3 -> {
                    launch(Dispatchers.IO) {
                        journeyNetworking.sendJourneyItemFeedback(
                            JourneyItemFeedbackRequestData(
                                appName = "Lola Speak",
                                appVersion = BuildConfig.VERSION_NAME,
                                platform = "ANDROID",
                                rate = result,
                                type = lastItem.type.analyticsValue,
                                unitId = lastItem.unitId
                            )
                        )
                    }
                }
                result > 3 || requestJourneySettings -> {
                    launch(Dispatchers.IO) {
                        journeyNetworking.sendNewJourneyItemFeedback(
                            NewJourneyItemFeedbackRequestData(
                                unit = lastItem.unitId,
                                item = lastItem.itemId,
                                text = null,
                                rate = result,
                                currentGlobalPosition = -1,
                                episodeTips = lastItem.type == JourneyItemType.TIPS,
                                skipped = false,
                                appVersion = BuildConfig.VERSION_NAME,
                                appName = "Lola Speak"
                            )
                        )
                    }
                    if (requestJourneySettings) requestJourneySettingsActivity()
                }
                else -> {
                    presenter.presentNewJourneyItemTextFeedback(
                        NewJourneyItemFeedback(
                            unitId = lastItem.unitId,
                            itemId = lastItem.itemId,
                            rate = result,
                            currentGlobalPosition = -1,
                            episodeTips = lastItem.type == JourneyItemType.TIPS
                        )
                    )
                    if (requestToDisableItemType) {
                        launch(Dispatchers.IO) {
                            journeyNetworking.saveJourneyItemType(
                                JourneyItemTypeData(
                                    itemType = lastItem.type.settingsValue,
                                    disabled = true
                                )
                            )
                            updateAllJourneyItems(isFirstLoad = false)
                        }
                        launch(Dispatchers.IO) {
                            mixpanelAnalytics.JOURNEY_SETTINGS_DISABLED_KIND(lastItem.type.settingsValue)
                            internalAnalyticsV2.journeySettingsDisabledKind(lastItem.type.settingsValue)
                        }
                    }
                }
            }
        }
        trackPracticeRateEvent(result)
    }

    override fun sendFiveStarRateSkip() {
        val lastItem = lastOpenedJourneyItem
        if (lastItem != null && journeyFlowData?.currentFlow == JourneyFlowType.V3) {
            launch(Dispatchers.IO) {
                journeyNetworking.sendNewJourneyItemFeedback(
                    NewJourneyItemFeedbackRequestData(
                        unit = lastItem.unitId,
                        item = lastItem.itemId,
                        text = null,
                        rate = null,
                        currentGlobalPosition = -1,
                        episodeTips = lastItem.type == JourneyItemType.TIPS,
                        skipped = true,
                        appVersion = BuildConfig.VERSION_NAME,
                        appName = "Lola Speak"
                    )
                )
            }
        }
        trackPracticeRateEvent(null)
    }

    private fun trackPracticeRateEvent(rate: Int?) {
        launch(Dispatchers.IO) {
            val item = lastOpenedJourneyItem ?: return@launch
            internalAnalyticsV2.practiceRate(
                PracticeRateSource.JOURNEY,
                rate,
                item.itemId,
                item.type.name
            )
        }
    }

    override fun requestProfile(scrollToStreak: Boolean) = presenter.presentProfile(scrollToStreak)

    override fun requestSelectedWordsPractice(wordsToLearn: List<Integer>) {
        val lastItem = lastOpenedJourneyItem ?: return
        if (lastItem.type == JourneyItemType.WORDS) {
            lastItem.started = true
            presenter.presentWordsPractice(lastItem.id, JourneyWordsProgressRequest.TYPE_WORDS)
        }
    }

    override fun trackDailyWordsWidgetModalResult(result: Boolean) {
        if (result) {
            mixpanelAnalytics.WIDGET_ADD(Source.JOURNEY)
        } else {
            mixpanelAnalytics.WIDGET_SKIP(Source.JOURNEY)
        }
    }

    override fun requestSectionsList() = presenter.presentSectionsList()

    override fun requestNextSection(nextSection: JourneyNextSectionItem) {
        if (nextSection.available) {
            setCurrentSectionId(nextSection.id)
            onResume()
        } else {
            presenter.presentFutureJourneyContentHint()
        }
    }

    override fun onFirstPaywallClosed() {
        val firstContentItem = journeyItems.firstOrNull {
            it.type != JourneyItemType.UNIT && it.type != JourneyItemType.UNIT_NEW
        } ?: return
        openJourneyItem(firstContentItem)
    }

    override fun trackFiveStarRateExtendedUIEvent() {
        lastOpenedJourneyItem?.let {
            mixpanelAnalytics.JOURNEY_SETTINGS_EXTENDED_FEEDBACK_MODAL(it.type.settingsValue)
        }
    }

    override fun requestLeaderboard() {
        mixpanelAnalytics.LEADERBOARD_TABLE_VIEW(LeaderboardSource.JOURNEY_HEADER)
        presenter.presentLeaderboard()
    }

    override fun requestCompetitionStart(source: LeaderboardSource) {
        mixpanelAnalytics.LEADERBOARD_JOIN_VIEW(source)
        presenter.presentCompetitionStart()
    }

    override fun requestGiftPurchaseScreen() = presenter.presentGiftPurchaseScreen()

    override fun showFiveStarRateFeedback() {
        presenter.presentFiveStarRateModal(
            journeyItemTypeSettingsMode,
            lastOpenedJourneyItem?.type
        )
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
                    achievementsProgress.currentStreak?.let { presenter.presentStreakDayCompleted(it) }
                    for (achievementItem in earnedAwards) {
                        presenter.presentAchievement(achievementItem)
                        mixpanelAnalytics.ACHIEVEMENTS_VIEW_ACHIEVEMENT(
                            Source.JOURNEY,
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

    private fun requestJourneyFlowNotification() {
        if (!isJourneyScreenVisible) return
        if (journeyFlowData?.currentFlow == JourneyFlowType.V3) return
        val item = highlightedItem ?: return
        if (shownJourneyNotifications.contains(item.type)) return
        presenter.presentJourneyFlowNotification(item.type)
        shownJourneyNotifications.add(item.type)
    }

    override fun requestSectionDataOld(firstVisibleItemPosition: Int) {
        if (journeyFlowData?.currentFlow != JourneyFlowType.V2) return
        val item = journeyItems.getOrNull(firstVisibleItemPosition) ?: return
        val hadPreviousSection = visibleSectionNumber != -1
        if (visibleSectionNumber != item.sectionNumber) {
            visibleSectionNumber = item.sectionNumber
            presenter.presentSectionDataOld(item.sectionNumber, item.sectionName, hadPreviousSection)
        }
    }

    override fun requestScrollToCurrentItem(fromPosition: Int) {
        val previousItem = journeyItems.getOrNull(highlightedIndex - 1)
        val isUnitItem = previousItem?.type == JourneyItemType.UNIT ||
            previousItem?.type == JourneyItemType.UNIT_NEW
        var targetIndex = highlightedIndex
        if (isUnitItem) targetIndex--
        if (isFirstScroll) {
            isFirstScroll = false
            presenter.presentInstantScrollToPosition(targetIndex, isUnitItem)
            return
        }
        val scrollDirection = sign((targetIndex - fromPosition).toFloat()).toInt()
        if (abs(targetIndex - fromPosition) < 20) {
            presenter.presentSmoothScrollToPosition(targetIndex, isUnitItem)
        } else {
            presenter.presentInstantScrollToPosition(targetIndex - scrollDirection * 20, isUnitItem)
            presenter.presentSmoothScrollToPosition(targetIndex, isUnitItem)
        }
    }

    override fun requestJourneySettingsActivity() = presenter.presentJourneySettingsActivity()

    override fun openJourneyItem(item: JourneyItem) {
        when (item.state) {
            JourneyItemState.CURRENT, JourneyItemState.COMPLETED -> when (item.type) {
                JourneyItemType.WORDS, JourneyItemType.WORDS_IN_PROGRESS -> openWords(item)
                JourneyItemType.EPISODES -> openEpisode(item)
                JourneyItemType.TIPS -> openEpisodeTips(item)
                JourneyItemType.PHRASES -> openPronunciation(item)
                JourneyItemType.WATCH_VIDEO -> openWatchVideo(item)
                JourneyItemType.CHATS, JourneyItemType.GUIDED_SPEAKING, JourneyItemType.FREE_SPEAKING ->
                    openChatPractice(item)
                else -> Unit
            }
            JourneyItemState.LOCKED, JourneyItemState.COMPLETED_LOCKED ->
                presenter.presentPaywall(Source.JOURNEY)
            JourneyItemState.FUTURE -> presenter.presentFutureJourneyContentHint()
            else -> Unit
        }
    }

    override fun requestPaywall(source: Source) = presenter.presentPaywall(source)

    private fun openWords(journeyItem: JourneyItem) {
        lastOpenedJourneyItem = journeyItem
        if (journeyItem.started) {
            val type = if (journeyItem.type == JourneyItemType.WORDS) {
                JourneyWordsProgressRequest.TYPE_WORDS
            } else {
                JourneyWordsProgressRequest.TYPE_WORDS_IN_PROGRESS
            }
            presenter.presentWordsPractice(journeyItem.id, type)
        } else {
            presenter.presentWordsToLearn(journeyItem.id)
        }
    }

    private fun openEpisode(journeyItem: JourneyItem) {
        lastEpisodeId = journeyItem.id
        lastCourseId = journeyItem.courseId
        lastOpenedJourneyItem = journeyItem
        val unitId = if (journeyFlowData?.currentFlow == JourneyFlowType.V3) null else journeyItem.unitId
        presenter.presentEpisode(
            journeyItem.id,
            unitId,
            journeyItem.isLoscarMode,
            journeyItem.useReadAndSpeakMode,
            journeyItem.improveEpisodesPronunciation
        )
    }

    private fun openEpisodeTips(journeyItem: JourneyItem) {
        lastOpenedJourneyItem = journeyItem
        val unitId = if (journeyFlowData?.currentFlow == JourneyFlowType.V3) null else journeyItem.unitId
        launch(Dispatchers.IO) {
            if (journeyFlowData?.currentFlow == JourneyFlowType.V3) {
                journeyNetworking.saveJourneyV3ItemProgress(journeyItem.itemId, true)
            }
            withContext(Dispatchers.Main) {
                presenter.presentEpisodeTips(journeyItem.id, unitId)
            }
        }
    }

    private fun openPronunciation(journeyItem: JourneyItem) {
        lastOpenedJourneyItem = journeyItem
        val unitId = if (journeyFlowData?.currentFlow == JourneyFlowType.V3) null else journeyItem.unitId
        presenter.presentPronunciation(journeyItem.id, unitId)
    }

    private fun openWatchVideo(journeyItem: JourneyItem) {
        lastOpenedJourneyItem = journeyItem
        val unitId = if (journeyFlowData?.currentFlow == JourneyFlowType.V3) null else journeyItem.unitId
        launch(Dispatchers.IO) {
            if (journeyFlowData?.currentFlow == JourneyFlowType.V3) {
                journeyNetworking.saveJourneyV3ItemProgress(journeyItem.itemId, true)
            }
            withContext(Dispatchers.Main) {
                presenter.presentWatchVideo(journeyItem.id, unitId)
            }
        }
    }

    private fun openChatPractice(journeyItem: JourneyItem) {
        lastOpenedJourneyItem = journeyItem
        val difficulty = if (journeyItem.isGuidedSpeaking) {
            ChatDifficulty.GUIDED_SPEAKING.toString()
        } else {
            journeyItem.englishLevel
        }
        presenter.presentChatPractice(
            journeyItem.id,
            difficulty,
            journeyItem.type == JourneyItemType.FREE_SPEAKING
        )
    }
}
