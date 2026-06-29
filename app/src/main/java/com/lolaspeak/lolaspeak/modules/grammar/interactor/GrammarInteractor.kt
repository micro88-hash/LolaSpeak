package com.lolaspeak.lolaspeak.modules.grammar.interactor

import com.lolaspeak.lolaspeak.modules.grammar.model.GrammarHeaderState
import com.lolaspeak.lolaspeak.modules.grammar.model.GrammarSearchItem
import com.lolaspeak.lolaspeak.modules.grammar.networking.GrammarNetworkingInput
import com.lolaspeak.lolaspeak.modules.grammar.presenter.GrammarPresenterInput
import com.lolaspeak.lolaspeak.modules.leaderboard.networking.LeaderboardNetworkingInput
import com.lolaspeak.lolaspeak.modules.profile.networking.ProfileNetworkingInput
import com.lolaspeak.lolaspeak.networking.model.grammar.GrammarExercise
import com.lolaspeak.lolaspeak.networking.model.grammar.GrammarExerciseState
import com.lolaspeak.lolaspeak.networking.model.grammar.GrammarExerciseType
import com.lolaspeak.lolaspeak.networking.model.grammar.GrammarLevel
import com.lolaspeak.lolaspeak.networking.model.grammar.GrammarNextPractice
import com.lolaspeak.lolaspeak.networking.model.grammar.GrammarProgramResponse
import com.lolaspeak.lolaspeak.networking.model.grammar.GrammarTopic
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.MixpanelAnalyticsInput
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.model.GrammarExerciseSource
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.model.Source
import com.lolaspeak.lolaspeak.services.leaderboard.LeaderboardMyXpServiceInput
import com.lolaspeak.lolaspeak.services.localstorage.LocalStorageInput
import com.lolaspeak.lolaspeak.services.paywall.PaywallServiceInput
import com.lolaspeak.lolaspeak.services.paywall.model.PaywallInfo
import com.lolaspeak.lolaspeak.services.user.User
import com.lolaspeak.lolaspeak.services.user.UserInput
import io.sentry.SentryBaseEvent
import java.util.ArrayList
import java.util.Iterator
import java.util.List
import java.util.concurrent.CancellationException
import kotlin.NoWhenBranchMatchedException
import kotlin.collections.CollectionsKt
import kotlin.coroutines.CoroutineContext
import kotlinx.coroutines.BuildersKt
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.CoroutineScopeKt
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.Job
class GrammarInteractor : GrammarInteractorInput, CoroutineScope {
    private var k: ,
    private var currentLevelIndex: Int
    private var currentSearchText: String
    private var expandedTopicIndex: Int
    private var grammarHeaderState: GrammarHeaderState
    private val grammarNetworking: GrammarNetworkingInput
    private var grammarProgram: GrammarProgramResponse
    private var initializationJob: Job
    private var isBannerVisible: Boolean
    private var isInitialized: Boolean
    private val leaderboardMyXpService: LeaderboardMyXpServiceInput
    private val leaderboardNetworking: LeaderboardNetworkingInput
    private val localStorage: LocalStorageInput
    private val mixpanelAnalytics: MixpanelAnalyticsInput
    private var nextPractice: GrammarNextPractice
    private val paywallService: PaywallServiceInput
    private val presenter: GrammarPresenterInput
    private val profileNetworking: ProfileNetworkingInput
    private var searchLevelId: Int
    private var searchTopicId: Int
    private val user: UserInput
    fun showGrammarData(): Unit {
        int currentLevelIndex
        val grammarProgramResponse: GrammarProgramResponse = grammarProgram
        if (grammarProgramResponse == null) {
        return
        val i: Int = searchLevelId
        if (i != -1) {
        searchLevelId = -1
        val it: Iterator<GrammarLevel> = grammarProgramResponse.getData().iterator()
        currentLevelIndex = 0
        while (true) {
        if (!it.hasNext()) {
        currentLevelIndex = -1
        break
        } else if (it.next().getId() == i) {
        break
        } else {
        currentLevelIndex++
        if (currentLevelIndex == -1) {
        currentLevelIndex = getCurrentLevelIndex(grammarProgramResponse)
        } else {
        currentLevelIndex = getCurrentLevelIndex(grammarProgramResponse)
        currentLevelIndex = currentLevelIndex
        val data: List<GrammarLevel> = grammarProgramResponse.getData()
        val arrayList: ArrayList = ArrayList(collectionSizeOrDefault(data, 10))
        val it2: Iterator<T> = data.iterator()
        while (it2.hasNext()) {
        arrayList.add(com.lolaspeak.lolaspeak.modules.grammar.model.GrammarLevel((GrammarLevel) it2.next()))
        presenter.presentGrammarLevels(arrayList, currentLevelIndex)
    }
    fun getCurrentLevelIndex(grammarProgram: GrammarProgramResponse): Int {
        val lastLevel: Integer = grammarProgram.getLastLevel()
        if (lastLevel != null) {
        val intValue: Int = lastLevel.intValue()
        val it: Iterator<GrammarLevel> = grammarProgram.getData().iterator()
        val i: Int = 0
        while (true) {
        if (!it.hasNext()) {
        i = -1
        break
        if (it.next().getId() == intValue) {
        break
        i++
        if (i != -1) {
        return i
        return 0
    }
    override suspend fun checkFirstLoadTooltip(): Any {
        /*
        r4 = this
        val r0: Boolean = r5 instanceof com.lolaspeak.lolaspeak.modules.grammar.interactor.GrammarInteractor$checkFirstLoadTooltip$1
        if (r0 == 0) goto L14
        r0 = r5
        val r0: GrammarInteractor$checkFirstLoadTooltip$1 = (com.lolaspeak.lolaspeak.modules.grammar.interactor.GrammarInteractor$checkFirstLoadTooltip$1) r0
        val r1: Int = r0.label
        r2 = -2147483648(0xffffffff80000000, float:-0.0)
        r1 = r1 & r2
        if (r1 == 0) goto L14
        val r5: Int = r0.label
        val r5: Int = r5 - r2
        r0.label = r5
        goto L19
        L14:
        val r0: GrammarInteractor$checkFirstLoadTooltip$1 = com.lolaspeak.lolaspeak.modules.grammar.interactor.GrammarInteractor$checkFirstLoadTooltip$1
        r0.<init>(r4, r5)
        L19:
        val r5: Any = r0.result
        val r1: Any = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
        val r2: Int = r0.label
        r3 = 1
        if (r2 == 0) goto L32
        if (r2 != r3) goto L2a
        kotlin.ResultKt.throwOnFailure(r5)
        goto L5e
        L2a:
        val r4: IllegalStateException = java.lang.IllegalStateException
        val r5: String = "call to 'resume' before 'invoke' with coroutine"
        r4.<init>(r5)
        throw r4
        L32:
        kotlin.ResultKt.throwOnFailure(r5)
        val r5: LocalStorageInput = r4.localStorage
        val r2: UserInput = r4.user
        val r2: String = r2.getId()
        val r5: Boolean = r5.getGrammarFirstLoadTooltipShown(r2)
        if (r5 != 0) goto L63
        val r5: LocalStorageInput = r4.localStorage
        val r2: UserInput = r4.user
        val r2: String = r2.getId()
        r5.setGrammarFirstLoadTooltipShown(r2, r3)
        val r5: GrammarHeaderState = com.lolaspeak.lolaspeak.modules.grammar.model.GrammarHeaderState.EXPANDED
        r4.requestHeaderState(r5)
        r0.label = r3
        r2 = 300(0x12c, double:1.48E-321)
        val r5: Any = kotlinx.coroutines.DelayKt.delay(r2, r0)
        if (r5 != r1) goto L5e
        return r1
        L5e:
        val r4: GrammarPresenterInput = r4.presenter
        r4.presentFirstLoadTooltip()
        L63:
        val r4: Unit = kotlin.Unit
        return r4
        */
        throw UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.modules.grammar.interactor.GrammarInteractor.checkFirstLoadTooltip(kotlin.coroutines.Continuation):java.lang.Object")
    }
    fun checkFeedbackNeeded(): Unit {
        val grammarProgramResponse: GrammarProgramResponse = grammarProgram
        if (grammarProgramResponse == null) {
        return
        val data: List<GrammarLevel> = grammarProgramResponse.getData()
        val arrayList: ArrayList = ArrayList()
        val it: Iterator<T> = data.iterator()
        while (it.hasNext()) {
        val data2: List<GrammarTopic> = ((GrammarLevel) it.next()).getData()
        val arrayList2: ArrayList = ArrayList()
        val it2: Iterator<T> = data2.iterator()
        while (it2.hasNext()) {
        addAll(arrayList2, ((GrammarTopic) it2.next()).getItems())
        addAll(arrayList, arrayList2)
        val arrayList3: ArrayList = ArrayList()
        for (Object obj : arrayList) {
        if (((GrammarExercise) obj).getState() == GrammarExerciseState.COMPLETED) {
        arrayList3.add(obj)
        val arrayList4: ArrayList = arrayList3
        val arrayList5: ArrayList = ArrayList(collectionSizeOrDefault(arrayList4, 10))
        val it3: Iterator = arrayList4.iterator()
        while (it3.hasNext()) {
        arrayList5.add(((GrammarExercise) it3.next()).getType())
        if (toSet(arrayList5).size() != GrammarExerciseType.getEntries().size() || localStorage.getGrammarFeedbackShown(user.getId())) {
        return
        mixpanelAnalytics.GRAMMAR_FEEDBACK_SHOWN()
        localStorage.setGrammarFeedbackShown(user.getId(), true)
        presenter.presentFeedbackModal()
    }
    fun checkXpChange(): Unit {
        launch(this, Dispatchers.getIO(), null, GrammarInteractor$checkXpChange$1(this, null), 2, null)
    }
    fun checkNewAchievements(): Unit {
        launch(this, Dispatchers.getIO(), null, GrammarInteractor$checkNewAchievements$1(this, null), 2, null)
    }
    fun requestProfile(): Unit {
        presenter.presentProfile()
    }
    fun requestHeaderState(state: GrammarHeaderState): Unit {
        presenter.presentHeaderState(grammarHeaderState, state)
        grammarHeaderState = state
    }
    fun requestLevel(position: Int): Unit {
        List<GrammarLevel> data
        GrammarLevel grammarLevel
        Object obj
        GrammarTopic grammarTopic
        List<GrammarExercise> exercises
        Object obj2
        GrammarProgramResponse grammarProgramResponse
        List<GrammarLevel> data2
        GrammarLevel grammarLevel2
        val i: Int = currentLevelIndex
        val i2: Int = -1
        if (i != -1 && i != position && searchTopicId == -1 && (grammarProgramResponse = grammarProgram) != null && (data2 = grammarProgramResponse.getData()) != null && (grammarLevel2 = (GrammarLevel) getOrNull(data2, position)) != null) {
        mixpanelAnalytics.GRAMMAR_LEVEL_CHANGE(grammarLevel2.getName())
        currentLevelIndex = position
        val grammarProgramResponse2: GrammarProgramResponse = grammarProgram
        if (grammarProgramResponse2 == null || (data = grammarProgramResponse2.getData()) == null || (grammarLevel = (GrammarLevel) getOrNull(data, currentLevelIndex)) == null) {
        return
        val currentPaywallInfo: PaywallInfo = paywallService.getCurrentPaywallInfo()
        val i3: Int = 0
        val z: Boolean = currentPaywallInfo != null && currentPaywallInfo.getIsSubscribed()
        val grammarLevel3: GrammarLevel = com.lolaspeak.lolaspeak.modules.grammar.model.GrammarLevel(grammarLevel)
        val data3: List<GrammarTopic> = grammarLevel.getData()
        val arrayList: ArrayList = ArrayList()
        for (Object obj3 : data3) {
        if (!((GrammarTopic) obj3).getLocked() || z) {
        arrayList.add(obj3)
        val arrayList2: ArrayList = arrayList
        val i4: Int = searchTopicId
        val obj4: Any = null
        if (i4 != -1) {
        searchTopicId = -1
        val it: Iterator = arrayList2.iterator()
        while (true) {
        if (it.hasNext()) {
        obj2 = it.next()
        if (((GrammarTopic) obj2).getId() == i4) {
        break
        } else {
        obj2 = null
        break
        grammarTopic = (GrammarTopic) obj2
        } else {
        val it2: Iterator = arrayList2.iterator()
        while (true) {
        if (!it2.hasNext()) {
        obj = null
        break
        obj = it2.next()
        val id: Int = ((GrammarTopic) obj).getId()
        val lastProgram: Integer = grammarLevel.getLastProgram()
        if (lastProgram != null && id == lastProgram.intValue()) {
        break
        grammarTopic = (GrammarTopic) obj
        val data4: List<GrammarTopic> = grammarLevel.getData()
        val arrayList3: ArrayList = ArrayList(collectionSizeOrDefault(data4, 10))
        for (GrammarTopic grammarTopic2 : data4) {
        arrayList3.add(com.lolaspeak.lolaspeak.modules.grammar.model.GrammarTopic(grammarTopic2, z, Intrinsics.areEqual(grammarTopic2, grammarTopic)))
        val arrayList4: ArrayList = arrayList3
        if (grammarTopic != null) {
        presenter.presentCurrentTopicBannerData(com.lolaspeak.lolaspeak.modules.grammar.model.GrammarTopic(grammarTopic, z, true))
        val it3: Iterator = arrayList4.iterator()
        val i5: Int = 0
        while (true) {
        if (!it3.hasNext()) {
        i5 = -1
        break
        } else if (((com.lolaspeak.lolaspeak.modules.grammar.model.GrammarTopic) it3.next()).isExpanded()) {
        break
        } else {
        i5++
        expandedTopicIndex = i5
        presenter.presentLevelData(grammarLevel3)
        val it4: Iterator = arrayList4.iterator()
        while (true) {
        if (!it4.hasNext()) {
        break
        val next: Any = it4.next()
        if (((com.lolaspeak.lolaspeak.modules.grammar.model.GrammarTopic) next).isExpanded()) {
        obj4 = next
        break
        val grammarTopic3: GrammarTopic = (com.lolaspeak.lolaspeak.modules.grammar.model.GrammarTopic) obj4
        if (grammarTopic3 != null && (exercises = grammarTopic3.getExercises()) != null) {
        val it5: Iterator<GrammarExercise> = exercises.iterator()
        while (true) {
        if (!it5.hasNext()) {
        break
        if (it5.next().getState() == GrammarExerciseState.CURRENT) {
        i2 = i3
        break
        i3++
        presenter.presentLevelTopics(arrayList4, expandedTopicIndex, i2)
    }
    fun onTopicClicked(position: Int): Unit {
        List<GrammarLevel> data
        GrammarLevel grammarLevel
        Object obj
        List<GrammarExercise> exercises
        val grammarProgramResponse: GrammarProgramResponse = grammarProgram
        if (grammarProgramResponse == null || (data = grammarProgramResponse.getData()) == null || (grammarLevel = (GrammarLevel) getOrNull(data, currentLevelIndex)) == null) {
        return
        val currentPaywallInfo: PaywallInfo = paywallService.getCurrentPaywallInfo()
        val i: Int = 0
        val z: Boolean = currentPaywallInfo != null && currentPaywallInfo.getIsSubscribed()
        val grammarTopic: GrammarTopic = (GrammarTopic) getOrNull(grammarLevel.getData(), position)
        if (grammarTopic != null && grammarTopic.getLocked() && !z) {
        presenter.presentPaywall(Source.GRAMMAR)
        return
        val i2: Int = -1
        if (position == expandedTopicIndex) {
        position = -1
        expandedTopicIndex = position
        isBannerVisible = false
        presenter.presentCurrentTopicBannerVisibility(false)
        val data2: List<GrammarTopic> = grammarLevel.getData()
        val arrayList: ArrayList = ArrayList(collectionSizeOrDefault(data2, 10))
        val i3: Int = 0
        for (Object obj2 : data2) {
        val i4: Int = i3 + 1
        if (i3 < 0) {
        throwIndexOverflow()
        arrayList.add(com.lolaspeak.lolaspeak.modules.grammar.model.GrammarTopic((GrammarTopic) obj2, z, i3 == expandedTopicIndex))
        i3 = i4
        val arrayList2: ArrayList = arrayList
        val it: Iterator = arrayList2.iterator()
        while (true) {
        if (it.hasNext()) {
        obj = it.next()
        if (((com.lolaspeak.lolaspeak.modules.grammar.model.GrammarTopic) obj).isExpanded()) {
        break
        } else {
        obj = null
        break
        val grammarTopic2: GrammarTopic = (com.lolaspeak.lolaspeak.modules.grammar.model.GrammarTopic) obj
        if (grammarTopic2 != null && (exercises = grammarTopic2.getExercises()) != null) {
        val it2: Iterator<GrammarExercise> = exercises.iterator()
        while (true) {
        if (!it2.hasNext()) {
        break
        if (it2.next().getState() == GrammarExerciseState.CURRENT) {
        i2 = i
        break
        i++
        presenter.presentLevelTopics(arrayList2, expandedTopicIndex, i2)
    }
    fun onExerciseClicked(topic: GrammarTopic, exercise: GrammarExercise, exerciseSource: GrammarExerciseSource): Unit {
        openGrammarExercise(exercise.getType(), exercise.getId(), topic.getId(), exerciseSource)
    }
    fun openGrammarExercise(type: GrammarExerciseType, id: Int, programId: Int, exerciseSource: GrammarExerciseSource): Unit {
        val i: Int = WhenMappings.$EnumSwitchMapping$0[type.ordinal()]
        if (i == 1) {
        presenter.presentGrammarTopic(id, programId)
        } else if (i == 2) {
        presenter.presentGrammarSpeaking(id, programId)
        } else {
        if (i != 3) {
        throw NoWhenBranchMatchedException()
        presenter.presentGrammarTheory(id, programId, exerciseSource)
    }
    fun requestSearchOpen(): Unit {
        requestHeaderState(GrammarHeaderState.SEARCH)
        presenter.presentSearchOpen()
    }
    fun requestSearchClose(): Unit {
        currentSearchText = ""
        requestHeaderState(GrammarHeaderState.COLLAPSED)
        presenter.presentSearchClose()
        presenter.presentNoResultState(false)
    }
    fun searchTextChanged(text: String): Unit {
        currentSearchText = text
        showCurrentSearchResult()
    }
    fun showCurrentSearchResult(): Unit {
        /*
        Method dump skipped, instructions count: 261
        To view this dump add '--comments-level debug' option
        */
        throw UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.modules.grammar.interactor.GrammarInteractor.showCurrentSearchResult():void")
    }
    fun onSearchTopicClicked(item: GrammarSearchItem): Unit {
        val topic: GrammarTopic = item.getTopic()
        if (topic != null) {
        if (topic.getAvailable()) {
        searchTopicId = topic.getId()
        searchLevelId = item.getLevelId()
        requestSearchClose()
        showGrammarData()
        return
        presenter.presentPaywall(Source.GRAMMAR)
    }
    fun setNextPractice(nextPractice: GrammarNextPractice): Unit {
        nextPractice = nextPractice
    }
    fun collapseExpandedHeader(): Unit {
        if (grammarHeaderState == GrammarHeaderState.EXPANDED) {
        launch(this, Dispatchers.getMain(), null, GrammarInteractor$collapseExpandedHeader$1(this, null), 2, null)
    }
    fun onExpandedTopicVisibilityChanged(shouldShowBanner: Boolean): Unit {
        List<GrammarLevel> data
        GrammarLevel grammarLevel
        GrammarTopic grammarTopic
        if (expandedTopicIndex >= 0 && grammarHeaderState != GrammarHeaderState.SEARCH) {
        val grammarProgramResponse: GrammarProgramResponse = grammarProgram
        if (grammarProgramResponse == null || (data = grammarProgramResponse.getData()) == null || (grammarLevel = (GrammarLevel) getOrNull(data, currentLevelIndex)) == null || (grammarTopic = (GrammarTopic) getOrNull(grammarLevel.getData(), expandedTopicIndex)) == null) {
        return
        val currentPaywallInfo: PaywallInfo = paywallService.getCurrentPaywallInfo()
        val grammarTopic2: GrammarTopic = com.lolaspeak.lolaspeak.modules.grammar.model.GrammarTopic(grammarTopic, currentPaywallInfo != null && currentPaywallInfo.getIsSubscribed(), true)
        if (shouldShowBanner != isBannerVisible) {
        isBannerVisible = shouldShowBanner
        if (shouldShowBanner) {
        presenter.presentCurrentTopicBannerVisibility(true)
        presenter.presentCurrentTopicBannerData(grammarTopic2)
        return
        } else {
        presenter.presentCurrentTopicBannerVisibility(false)
        return
        return
        if (isBannerVisible) {
        isBannerVisible = false
        presenter.presentCurrentTopicBannerVisibility(false)
    }
    fun requestPaywallFromBadge(): Unit {
        presenter.presentPaywall(Source.PAYWALL_BADGE)
    }
    fun requestGiftPurchaseScreen(): Unit {
        presenter.presentGiftPurchaseScreen()
    }
}
