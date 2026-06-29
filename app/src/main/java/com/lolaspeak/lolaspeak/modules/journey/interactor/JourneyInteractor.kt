package com.lolaspeak.lolaspeak.modules.journey.interactor

import com.lolaspeak.lolaspeak.components.FiveStarRateModal
import com.lolaspeak.lolaspeak.modules.feedback.model.FeedbackDialogKind
import com.lolaspeak.lolaspeak.modules.journey.model.JourneyFlowData
import com.lolaspeak.lolaspeak.modules.journey.model.JourneyFlowType
import com.lolaspeak.lolaspeak.modules.journey.model.JourneyItem
import com.lolaspeak.lolaspeak.modules.journey.model.JourneyItemState
import com.lolaspeak.lolaspeak.modules.journey.model.JourneyItemType
import com.lolaspeak.lolaspeak.modules.journey.model.JourneyNextSectionItem
import com.lolaspeak.lolaspeak.modules.journey.model.NewJourneyItemFeedback
import com.lolaspeak.lolaspeak.modules.journey.networking.JourneyNetworkingInput
import com.lolaspeak.lolaspeak.modules.journey.presenter.JourneyPresenterInput
import com.lolaspeak.lolaspeak.modules.leaderboard.networking.LeaderboardNetworkingInput
import com.lolaspeak.lolaspeak.modules.profile.networking.ProfileNetworkingInput
import com.lolaspeak.lolaspeak.modules.readingchats.model.ChatDifficulty
import com.lolaspeak.lolaspeak.networking.model.journey.JourneyWordsProgressRequest
import com.lolaspeak.lolaspeak.services.analytics.internal.InternalAnalyticsInput
import com.lolaspeak.lolaspeak.services.analytics.internal_v2.InternalAnalyticsV2Input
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
import io.sentry.SentryBaseEvent
import java.util.ArrayList
import java.util.Collection
import java.util.Iterator
import java.util.LinkedHashSet
import java.util.List
import java.util.Set
import java.util.concurrent.CancellationException
import kotlin.Unit
import kotlin.collections.CollectionsKt
import kotlin.coroutines.Continuation
import kotlin.coroutines.CoroutineContext
import kotlinx.coroutines.BuildersKt
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.CoroutineScopeKt
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.Job
class JourneyInteractor : JourneyInteractorInput, CoroutineScope {
    private var d2: ,
    private var k: ,
    private var canShowWidgetPicker: Boolean
    private var currentSectionImage: String
    private var currentSectionLessons: Int
    private var currentSectionName: String
    private var highlightedIndex: Int
    private var highlightedItem: JourneyItem
    private var inProgressSectionId: Int
    private var initializationJob: Job
    private val internalAnalytics: InternalAnalyticsInput
    private val internalAnalyticsV2: InternalAnalyticsV2Input
    private var isFirstScroll: Boolean
    private var isJourneyScreenVisible: Boolean
    private var journeyFlowData: JourneyFlowData
    private var journeyItemTypeSettingsMode: JourneyItemTypeSettingsMode
    private var journeyItems: List<JourneyItem>
    private val journeyNetworking: JourneyNetworkingInput
    private var journeyTabOpenedEventTracked: Boolean
    private var lastCourseId: Integer
    private var lastEpisodeId: Integer
    private var lastOpenedJourneyItem: JourneyItem
    private val leaderboardMyXpService: LeaderboardMyXpServiceInput
    private val leaderboardNetworking: LeaderboardNetworkingInput
    private val localStorage: LocalStorageInput
    private val mixpanelAnalytics: MixpanelAnalyticsInput
    private var nextSectionItem: JourneyNextSectionItem
    private val paywallService: PaywallServiceInput
    private val presenter: JourneyPresenterInput
    private val profileNetworking: ProfileNetworkingInput
    private val remoteConfigService: RemoteConfigServiceInput
    private var returningFromPractice: Boolean
    private var selectedSectionId: Int
    private val shownJourneyNotifications: Set<JourneyItemType>
    private val user: UserInput
    private var visibleSectionNumber: Int
    override suspend fun checkCurrentItem(): Any {
        val coroutineScope: Any = CoroutineScopeKt.coroutineScope(JourneyInteractor$checkCurrentItem$2(this, null), continuation)
        val coroutineScope: return == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? coroutineScope : Unit
    }
    override suspend fun updateAllJourneyItems(r48: Boolean): Any {
        /*
        Method dump skipped, instructions count: 1254
        To view this dump add '--comments-level debug' option
        */
        throw UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.modules.journey.interactor.JourneyInteractor.updateAllJourneyItems(boolean, kotlin.coroutines.Continuation):java.lang.Object")
    }
    fun checkLockedItem(): Unit {
        if (isJourneyScreenVisible) {
        val journeyItem: JourneyItem = highlightedItem
        if ((journeyItem != null ? journeyItem.getState() : null) == JourneyItemState.LOCKED) {
        presenter.presentLockedJourneyContentHint()
    }
    override suspend fun updateStatusButtonsOldFlow(): Any {
        /*
        r6 = this
        val r0: Boolean = r7 instanceof com.lolaspeak.lolaspeak.modules.journey.interactor.JourneyInteractor$updateStatusButtonsOldFlow$1
        if (r0 == 0) goto L14
        r0 = r7
        val r0: JourneyInteractor$updateStatusButtonsOldFlow$1 = (com.lolaspeak.lolaspeak.modules.journey.interactor.JourneyInteractor$updateStatusButtonsOldFlow$1) r0
        val r1: Int = r0.label
        r2 = -2147483648(0xffffffff80000000, float:-0.0)
        r1 = r1 & r2
        if (r1 == 0) goto L14
        val r7: Int = r0.label
        val r7: Int = r7 - r2
        r0.label = r7
        goto L19
        L14:
        val r0: JourneyInteractor$updateStatusButtonsOldFlow$1 = com.lolaspeak.lolaspeak.modules.journey.interactor.JourneyInteractor$updateStatusButtonsOldFlow$1
        r0.<init>(r6, r7)
        L19:
        val r7: Any = r0.result
        val r1: Any = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
        val r2: Int = r0.label
        r3 = 2
        r4 = 1
        if (r2 == 0) goto L3d
        if (r2 == r4) goto L39
        if (r2 != r3) goto L31
        val r6: Any = r0.L$0
        val r6: JourneyResponse = (com.lolaspeak.lolaspeak.networking.model.journey.JourneyResponse) r6
        kotlin.ResultKt.throwOnFailure(r7)
        goto L6c
        L31:
        val r6: IllegalStateException = java.lang.IllegalStateException
        val r7: String = "call to 'resume' before 'invoke' with coroutine"
        r6.<init>(r7)
        throw r6
        L39:
        kotlin.ResultKt.throwOnFailure(r7)
        goto L4b
        L3d:
        kotlin.ResultKt.throwOnFailure(r7)
        val r7: JourneyNetworkingInput = r6.journeyNetworking
        r0.label = r4
        val r7: Any = r7.getJourneysOldFlow(r0)
        if (r7 != r1) goto L4b
        goto L6b
        L4b:
        val r7: JourneyResponse = (com.lolaspeak.lolaspeak.networking.model.journey.JourneyResponse) r7
        if (r7 == 0) goto L6f
        val r2: MainCoroutineDispatcher = kotlinx.coroutines.Dispatchers.getMain()
        val r2: CoroutineContext = (kotlin.coroutines.CoroutineContext) r2
        val r4: JourneyInteractor$updateStatusButtonsOldFlow$2 = com.lolaspeak.lolaspeak.modules.journey.interactor.JourneyInteractor$updateStatusButtonsOldFlow$2
        r5 = 0
        r4.<init>(r6, r7, r5)
        val r4: Function2 = (kotlin.jvm.functions.Function2) r4
        val r6: Any = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r7)
        r0.L$0 = r6
        r0.label = r3
        val r6: Any = kotlinx.coroutines.withContext(r2, r4, r0)
        if (r6 != r1) goto L6c
        L6b:
        return r1
        L6c:
        val r6: Unit = kotlin.Unit
        return r6
        L6f:
        val r6: Unit = kotlin.Unit
        return r6
        */
        throw UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.modules.journey.interactor.JourneyInteractor.updateStatusButtonsOldFlow(kotlin.coroutines.Continuation):java.lang.Object")
    }
    fun showUnitCompletedCongratulation(unitsPassedCount: Int, showSectionCompleted: Boolean, sectionNumber: Int, sectionName: String, sectionImage: String, sectionLessons: Int): Unit {
        mixpanelAnalytics.JOURNEY_UNIT_COMPLETED()
        if (showSectionCompleted) {
        mixpanelAnalytics.JOURNEY_SECTION_COMPLETED()
        presenter.presentUnitCompleted(unitsPassedCount, showSectionCompleted, sectionNumber, sectionName, sectionImage, sectionLessons)
    }
    fun showJourneyItems(): Unit {
        List<JourneyNextSectionItem> emptyList
        presenter.presentJourneyItems(journeyItems)
        val journeyPresenterInput: JourneyPresenterInput = presenter
        val journeyNextSectionItem: JourneyNextSectionItem = nextSectionItem
        if (journeyNextSectionItem == null || (emptyList = listOf(journeyNextSectionItem)) == null) {
        emptyList = emptyList()
        journeyPresenterInput.presentNextSections(emptyList)
        presenter.presentCurrentPosition()
        requestJourneyFlowNotification()
    }
    fun checkNewJourneyFeedbackNeeded(): Unit {
        /*
        r5 = this
        val r0: LocalStorageInput = r5.localStorage
        val r1: UserInput = r5.user
        val r1: String = r1.getId()
        val r0: Int = r0.getWordsPracticeCount(r1)
        val r1: Int = r0 + (-1)
        val r1: Int = r1 % 15
        r2 = 1
        if (r1 != 0) goto L23
        val r1: LocalStorageInput = r5.localStorage
        val r3: UserInput = r5.user
        val r3: String = r3.getId()
        val r1: Boolean = r1.getDailyWordsWidgetModalShown(r3, r0)
        if (r1 != 0) goto L23
        r1 = r2
        goto L24
        L23:
        r1 = 0
        L24:
        val r3: Boolean = r5.canShowWidgetPicker
        if (r3 == 0) goto L56
        if (r1 == 0) goto L56
        val r1: JourneyItem = r5.lastOpenedJourneyItem
        r3 = 0
        if (r1 == 0) goto L34
        val r1: JourneyItemType = r1.getType()
        goto L35
        L34:
        r1 = r3
        L35:
        val r4: JourneyItemType = com.lolaspeak.lolaspeak.modules.journey.model.JourneyItemType.WORDS
        if (r1 == r4) goto L45
        val r1: JourneyItem = r5.lastOpenedJourneyItem
        if (r1 == 0) goto L41
        val r3: JourneyItemType = r1.getType()
        L41:
        val r1: JourneyItemType = com.lolaspeak.lolaspeak.modules.journey.model.JourneyItemType.WORDS_IN_PROGRESS
        if (r3 != r1) goto L56
        L45:
        val r1: LocalStorageInput = r5.localStorage
        val r3: UserInput = r5.user
        val r3: String = r3.getId()
        r1.setDailyWordsWidgetModalShown(r3, r0, r2)
        val r5: JourneyPresenterInput = r5.presenter
        r5.presentDailyWordsWidgetModal()
        return
        L56:
        r5.showFiveStarRateFeedback()
        return
        */
        throw UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.modules.journey.interactor.JourneyInteractor.checkNewJourneyFeedbackNeeded():void")
    }
    fun checkOldJourneyFeedbackNeeded(): Unit {
        JourneyItem journeyItem
        Integer courseId
        JourneyItem journeyItem2
        val journeyItem3: JourneyItem = lastOpenedJourneyItem
        if (journeyItem3 != null && journeyItem3.getUnitNumber() == 1 && (journeyItem2 = lastOpenedJourneyItem) != null && journeyItem2.getSectionNumber() == 1) {
        val journeyItem4: JourneyItem = lastOpenedJourneyItem
        if ((journeyItem4 != null ? journeyItem4.getType() : null) == JourneyItemType.EPISODES) {
        return
        val journeyItem5: JourneyItem = lastOpenedJourneyItem
        if (journeyItem5 != null && journeyItem5.getUnitNumber() == 1 && (journeyItem = lastOpenedJourneyItem) != null && journeyItem.getSectionNumber() == 1) {
        val journeyItem6: JourneyItem = lastOpenedJourneyItem
        if ((journeyItem6 != null ? journeyItem6.getType() : null) == JourneyItemType.TIPS) {
        if (!localStorage.getOneOffUserFeedbackShown(user.getId())) {
        localStorage.setOneOffUserFeedbackShown(user.getId(), true)
        val journeyItem7: JourneyItem = (JourneyItem) getOrNull(journeyItems, 1)
        val journeyPresenterInput: JourneyPresenterInput = presenter
        val feedbackDialogKind: FeedbackDialogKind = FeedbackDialogKind.FEEDBACK_EPISODE
        val i: Int = 0
        val id: Int = journeyItem7 != null ? journeyItem7.getId() : 0
        if (journeyItem7 != null && (courseId = journeyItem7.getCourseId()) != null) {
        i = courseId.intValue()
        journeyPresenterInput.presentFeedbackModal(feedbackDialogKind, id, i)
        return
        showFiveStarRateFeedback()
        return
        if (lastEpisodeId != null && lastCourseId != null) {
        if (!localStorage.getCourseUserFeedbackShown(user.getId(), String.valueOf(lastCourseId))) {
        launch(this, Dispatchers.getIO(), null, JourneyInteractor$checkOldJourneyFeedbackNeeded$1(this, null), 2, null)
        return
        } else {
        showFiveStarRateFeedback()
        return
        showFiveStarRateFeedback()
    }
    fun sendFiveStarRateResult(result: Int, requestJourneySettings: Boolean, requestToDisableItemType: Boolean): Unit {
        if (lastOpenedJourneyItem != null) {
        val journeyFlowData: JourneyFlowData = journeyFlowData
        if ((journeyFlowData != null ? journeyFlowData.getCurrentFlow() : null) != JourneyFlowType.V3) {
        launch(this, Dispatchers.getIO(), null, JourneyInteractor$sendFiveStarRateResult$4(this, result, null), 2, null)
        } else if (result > 3 || requestJourneySettings) {
        launch(this, Dispatchers.getIO(), null, JourneyInteractor$sendFiveStarRateResult$1(this, result, null), 2, null)
        if (requestJourneySettings) {
        requestJourneySettingsActivity()
        } else {
        val journeyPresenterInput: JourneyPresenterInput = presenter
        val journeyItem: JourneyItem = lastOpenedJourneyItem
        Intrinsics.checkNotNull(journeyItem)
        val unitId: Int = journeyItem.getUnitId()
        val journeyItem2: JourneyItem = lastOpenedJourneyItem
        Intrinsics.checkNotNull(journeyItem2)
        val itemId: Int = journeyItem2.getItemId()
        val journeyItem3: JourneyItem = lastOpenedJourneyItem
        Intrinsics.checkNotNull(journeyItem3)
        journeyPresenterInput.presentNewJourneyItemTextFeedback(NewJourneyItemFeedback(unitId, itemId, result, -1, journeyItem3.getType() == JourneyItemType.TIPS))
        if (requestToDisableItemType) {
        val journeyInteractor: JourneyInteractor = this
        launch(journeyInteractor, Dispatchers.getIO(), null, JourneyInteractor$sendFiveStarRateResult$2(this, null), 2, null)
        launch(journeyInteractor, Dispatchers.getIO(), null, JourneyInteractor$sendFiveStarRateResult$3(this, null), 2, null)
        trackPracticeRateEvent(Integer.valueOf(result))
    }
    fun sendFiveStarRateSkip(): Unit {
        if (lastOpenedJourneyItem != null) {
        val journeyFlowData: JourneyFlowData = journeyFlowData
        if ((journeyFlowData != null ? journeyFlowData.getCurrentFlow() : null) == JourneyFlowType.V3) {
        launch(this, Dispatchers.getIO(), null, JourneyInteractor$sendFiveStarRateSkip$1(this, null), 2, null)
        trackPracticeRateEvent(null)
    }
    fun trackPracticeRateEvent(rate: Integer): Unit {
        launch(this, Dispatchers.getIO(), null, JourneyInteractor$trackPracticeRateEvent$1(this, rate, null), 2, null)
    }
    fun requestProfile(scrollToStreak: Boolean): Unit {
        presenter.presentProfile(scrollToStreak)
    }
    fun requestSelectedWordsPractice(wordsToLearn: List<Integer>): Unit {
        val journeyItem: JourneyItem = lastOpenedJourneyItem
        if (journeyItem != null) {
        Intrinsics.checkNotNull(journeyItem)
        if (journeyItem.getType() == JourneyItemType.WORDS) {
        val journeyItem2: JourneyItem = lastOpenedJourneyItem
        if (journeyItem2 != null) {
        journeyItem2.setStarted(true)
        val journeyPresenterInput: JourneyPresenterInput = presenter
        val journeyItem3: JourneyItem = lastOpenedJourneyItem
        Intrinsics.checkNotNull(journeyItem3)
        journeyPresenterInput.presentWordsPractice(journeyItem3.getId(), JourneyWordsProgressRequest.TYPE_WORDS)
    }
    fun trackDailyWordsWidgetModalResult(result: Boolean): Unit {
        if (result) {
        mixpanelAnalytics.WIDGET_ADD(Source.JOURNEY)
        } else {
        mixpanelAnalytics.WIDGET_SKIP(Source.JOURNEY)
    }
    fun requestSectionsList(): Unit {
        presenter.presentSectionsList()
    }
    fun requestNextSection(nextSection: JourneyNextSectionItem): Unit {
        if (nextSection.getAvailable()) {
        setCurrentSectionId(nextSection.getId())
        onResume()
        } else {
        presenter.presentFutureJourneyContentHint()
    }
    fun onFirstPaywallClosed(): Unit {
        Object obj
        val it: Iterator<T> = journeyItems.iterator()
        while (true) {
        if (!it.hasNext()) {
        obj = null
        break
        obj = it.next()
        val journeyItem: JourneyItem = (JourneyItem) obj
        if (journeyItem.getType() != JourneyItemType.UNIT && journeyItem.getType() != JourneyItemType.UNIT_NEW) {
        break
        val journeyItem2: JourneyItem = (JourneyItem) obj
        if (journeyItem2 != null) {
        openJourneyItem(journeyItem2)
    }
    fun trackFiveStarRateExtendedUIEvent(): Unit {
        val journeyItem: JourneyItem = lastOpenedJourneyItem
        if (journeyItem != null) {
        mixpanelAnalytics.JOURNEY_SETTINGS_EXTENDED_FEEDBACK_MODAL(journeyItem.getType().getSettingsValue())
    }
    fun requestLeaderboard(): Unit {
        mixpanelAnalytics.LEADERBOARD_TABLE_VIEW(LeaderboardSource.JOURNEY_HEADER)
        presenter.presentLeaderboard()
    }
    fun requestCompetitionStart(source: LeaderboardSource): Unit {
        mixpanelAnalytics.LEADERBOARD_JOIN_VIEW(source)
        presenter.presentCompetitionStart()
    }
    fun requestGiftPurchaseScreen(): Unit {
        presenter.presentGiftPurchaseScreen()
    }
    fun showFiveStarRateFeedback(): Unit {
        val journeyPresenterInput: JourneyPresenterInput = presenter
        val journeyItemTypeSettingsMode: JourneyItemTypeSettingsMode = journeyItemTypeSettingsMode
        val journeyItem: JourneyItem = lastOpenedJourneyItem
        journeyPresenterInput.presentFiveStarRateModal(journeyItemTypeSettingsMode, journeyItem != null ? journeyItem.getType() : null)
    }
    fun checkNewAchievements(): Unit {
        launch(this, Dispatchers.getIO(), null, JourneyInteractor$checkNewAchievements$1(this, null), 2, null)
    }
    fun requestJourneyFlowNotification(): Unit {
        JourneyItem journeyItem
        if (isJourneyScreenVisible) {
        val journeyFlowData: JourneyFlowData = journeyFlowData
        if ((journeyFlowData != null ? journeyFlowData.getCurrentFlow() : null) == JourneyFlowType.V3 || (journeyItem = highlightedItem) == null || shownJourneyNotifications.contains(journeyItem.getType())) {
        return
        presenter.presentJourneyFlowNotification(journeyItem.getType())
        shownJourneyNotifications.add(journeyItem.getType())
    }
    fun requestSectionDataOld(firstVisibleItemPosition: Int): Unit {
        JourneyItem journeyItem
        val journeyFlowData: JourneyFlowData = journeyFlowData
        if ((journeyFlowData != null ? journeyFlowData.getCurrentFlow() : null) != JourneyFlowType.V2 || (journeyItem = (JourneyItem) getOrNull(journeyItems, firstVisibleItemPosition)) == null) {
        return
        val i: Int = visibleSectionNumber
        val z: Boolean = i != -1
        if (i != journeyItem.getSectionNumber()) {
        visibleSectionNumber = journeyItem.getSectionNumber()
        presenter.presentSectionDataOld(journeyItem.getSectionNumber(), journeyItem.getSectionName(), z)
    }
    fun requestScrollToCurrentItem(r7: Int): Unit {
        /*
        r6 = this
        val r0: Int = r6.highlightedIndex
        r1 = 1
        val r0: Int = r0 - r1
        val r2: List<JourneyItem> = r6.journeyItems
        val r0: Any = kotlin.collections.getOrNull(r2, r0)
        val r0: JourneyItem = (com.lolaspeak.lolaspeak.modules.journey.model.JourneyItem) r0
        r2 = 0
        if (r0 == 0) goto L14
        val r3: JourneyItemType = r0.getType()
        goto L15
        L14:
        r3 = r2
        L15:
        val r4: JourneyItemType = com.lolaspeak.lolaspeak.modules.journey.model.JourneyItemType.UNIT
        r5 = 0
        if (r3 == r4) goto L27
        if (r0 == 0) goto L20
        val r2: JourneyItemType = r0.getType()
        L20:
        val r0: JourneyItemType = com.lolaspeak.lolaspeak.modules.journey.model.JourneyItemType.UNIT_NEW
        if (r2 != r0) goto L25
        goto L27
        L25:
        r0 = r5
        goto L28
        L27:
        r0 = r1
        L28:
        val r2: Int = r6.highlightedIndex
        if (r0 == 0) goto L2d
        val r2: Int = r2 - r1
        L2d:
        val r1: Float = (float) r2
        val r3: Float = (float) r7
        val r1: Float = r1 - r3
        val r1: Float = java.lang.Math.signum(r1)
        val r1: Int = (int) r1
        val r3: Boolean = r6.isFirstScroll
        if (r3 == 0) goto L41
        r6.isFirstScroll = r5
        val r6: JourneyPresenterInput = r6.presenter
        r6.presentInstantScrollToPosition(r2, r0)
        return
        L41:
        val r7: Int = r2 - r7
        val r7: Int = java.lang.Math.abs(r7)
        r3 = 20
        if (r7 >= r3) goto L51
        val r6: JourneyPresenterInput = r6.presenter
        r6.presentSmoothScrollToPosition(r2, r0)
        return
        L51:
        val r7: JourneyPresenterInput = r6.presenter
        val r1: Int = r1 * r3
        val r1: Int = r2 - r1
        r7.presentInstantScrollToPosition(r1, r0)
        val r6: JourneyPresenterInput = r6.presenter
        r6.presentSmoothScrollToPosition(r2, r0)
        return
        */
        throw UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.modules.journey.interactor.JourneyInteractor.requestScrollToCurrentItem(int):void")
    }
    fun requestJourneySettingsActivity(): Unit {
        presenter.presentJourneySettingsActivity()
    }
    fun openJourneyItem(item: JourneyItem): Unit {
        if (item.getState() == JourneyItemState.CURRENT || item.getState() == JourneyItemState.COMPLETED) {
        switch (WhenMappings.$EnumSwitchMapping$0[item.getType().ordinal()]) {
        case 1:
        case 2:
        openWords(item)
        break
        case 3:
        openEpisode(item)
        break
        case 4:
        openEpisodeTips(item)
        break
        case 5:
        openPronunciation(item)
        break
        case 6:
        openWatchVideo(item)
        break
        case 7:
        case 8:
        case 9:
        openChatPractice(item)
        break
        if (item.getState() == JourneyItemState.LOCKED || item.getState() == JourneyItemState.COMPLETED_LOCKED) {
        presenter.presentPaywall(Source.JOURNEY)
        } else if (item.getState() == JourneyItemState.FUTURE) {
        presenter.presentFutureJourneyContentHint()
    }
    fun requestPaywall(source: Source): Unit {
        presenter.presentPaywall(source)
    }
    fun openWords(journeyItem: JourneyItem): Unit {
        String str
        lastOpenedJourneyItem = journeyItem
        if (journeyItem.getStarted()) {
        val journeyPresenterInput: JourneyPresenterInput = presenter
        val id: Int = journeyItem.getId()
        if (journeyItem.getType() == JourneyItemType.WORDS) {
        str = JourneyWordsProgressRequest.TYPE_WORDS
        } else {
        str = JourneyWordsProgressRequest.TYPE_WORDS_IN_PROGRESS
        journeyPresenterInput.presentWordsPractice(id, str)
        return
        presenter.presentWordsToLearn(journeyItem.getId())
    }
    fun openEpisode(journeyItem: JourneyItem): Unit {
        lastEpisodeId = Integer.valueOf(journeyItem.getId())
        lastCourseId = journeyItem.getCourseId()
        lastOpenedJourneyItem = journeyItem
        val journeyFlowData: JourneyFlowData = journeyFlowData
        presenter.presentEpisode(journeyItem.getId(), (journeyFlowData != null ? journeyFlowData.getCurrentFlow() : null) != JourneyFlowType.V3 ? Integer.valueOf(journeyItem.getUnitId()) : null, journeyItem.isLoscarMode(), journeyItem.getUseReadAndSpeakMode(), journeyItem.getImproveEpisodesPronunciation())
    }
    fun openEpisodeTips(journeyItem: JourneyItem): Unit {
        lastOpenedJourneyItem = journeyItem
        val journeyFlowData: JourneyFlowData = journeyFlowData
        launch(this, Dispatchers.getIO(), null, JourneyInteractor$openEpisodeTips$1(this, journeyItem, (journeyFlowData != null ? journeyFlowData.getCurrentFlow() : null) == JourneyFlowType.V3 ? null : Integer.valueOf(journeyItem.getUnitId()), null), 2, null)
    }
    fun openPronunciation(journeyItem: JourneyItem): Unit {
        lastOpenedJourneyItem = journeyItem
        val journeyFlowData: JourneyFlowData = journeyFlowData
        presenter.presentPronunciation(journeyItem.getId(), (journeyFlowData != null ? journeyFlowData.getCurrentFlow() : null) != JourneyFlowType.V3 ? Integer.valueOf(journeyItem.getUnitId()) : null)
    }
    fun openWatchVideo(journeyItem: JourneyItem): Unit {
        lastOpenedJourneyItem = journeyItem
        val journeyFlowData: JourneyFlowData = journeyFlowData
        launch(this, Dispatchers.getIO(), null, JourneyInteractor$openWatchVideo$1(this, journeyItem, (journeyFlowData != null ? journeyFlowData.getCurrentFlow() : null) == JourneyFlowType.V3 ? null : Integer.valueOf(journeyItem.getUnitId()), null), 2, null)
    }
    fun openChatPractice(journeyItem: JourneyItem): Unit {
        String englishLevel
        lastOpenedJourneyItem = journeyItem
        if (journeyItem.isGuidedSpeaking()) {
        englishLevel = ChatDifficulty.GUIDED_SPEAKING.toString()
        } else {
        englishLevel = journeyItem.getEnglishLevel()
        presenter.presentChatPractice(journeyItem.getId(), englishLevel, journeyItem.getType() == JourneyItemType.FREE_SPEAKING)
    }
}
