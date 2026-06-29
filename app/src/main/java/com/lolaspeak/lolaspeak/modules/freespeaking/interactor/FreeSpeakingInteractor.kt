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
import com.lolaspeak.lolaspeak.services.paywall.model.PaywallInfo
import com.lolaspeak.lolaspeak.services.user.User
import com.lolaspeak.lolaspeak.services.user.UserInput
import io.sentry.SentryBaseEvent
import java.util.ArrayList
import java.util.Collection
import java.util.Iterator
import java.util.List
import java.util.concurrent.CancellationException
import java.util.concurrent.atomic.AtomicBoolean
import kotlin.NoWhenBranchMatchedException
import kotlin.collections.CollectionsKt
import kotlin.coroutines.CoroutineContext
import kotlinx.coroutines.BuildersKt
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.CoroutineScopeKt
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.Job
class FreeSpeakingInteractor : FreeSpeakingInteractorInput, CoroutineScope {
    private var k: ,
    private var completedTopicItemsCount: Int
    private var currentSelectedTopicItemId: Int
    private var expandedSectionIndex: Int
    private var freeSpeakingByTopicAvailable: Boolean
    private val freeSpeakingCategoryNetworking: FreeSpeakingCategoryNetworkingInput
    private val freeSpeakingNetworking: FreeSpeakingNetworkingInput
    private var freeSpeakingSelectedTopicItems: List<FreeSpeakingSelectedTopicItem>
    private var initializationJob: Job
    private val isFirstLoad: AtomicBoolean
    private var lastCurrentItemIndex: Int
    private var lastPracticedTopicItemId: Int
    private val leaderboardMyXpService: LeaderboardMyXpServiceInput
    private var listType: FreeSpeakingListType
    private val localStorage: LocalStorageInput
    private val mixpanelAnalytics: MixpanelAnalyticsInput
    private val paywallService: PaywallServiceInput
    private val presenter: FreeSpeakingPresenterInput
    private var speakingProgramSections: List<FreeSpeakingProgramSection>
    private val user: UserInput
    override suspend fun updateTopics(): Any {
        /*
        Method dump skipped, instructions count: 546
        To view this dump add '--comments-level debug' option
        */
        throw UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.modules.freespeaking.interactor.FreeSpeakingInteractor.updateTopics(kotlin.coroutines.Continuation):java.lang.Object")
    }
    override suspend fun updateProgram(): Any {
        /*
        Method dump skipped, instructions count: 791
        To view this dump add '--comments-level debug' option
        */
        throw UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.modules.freespeaking.interactor.FreeSpeakingInteractor.updateProgram(kotlin.coroutines.Continuation):java.lang.Object")
    }
    fun getCurrentItemIndexInExpandedSection(): Int {
        Object obj
        List<FreeSpeakingProgramItem> items
        val it: Iterator<T> = speakingProgramSections.iterator()
        while (true) {
        if (!it.hasNext()) {
        obj = null
        break
        obj = it.next()
        if (((FreeSpeakingProgramSection) obj).getExpanded()) {
        break
        val freeSpeakingProgramSection: FreeSpeakingProgramSection = (FreeSpeakingProgramSection) obj
        if (freeSpeakingProgramSection != null && (items = freeSpeakingProgramSection.getItems()) != null) {
        val it2: Iterator<FreeSpeakingProgramItem> = items.iterator()
        val i: Int = 0
        while (it2.hasNext()) {
        if (it2.next().getState() == FreeSpeakingProgramItemState.CURRENT) {
        return i
        i++
        return -1
    }
    fun checkFeedbackNeeded(): Unit {
        int i
        val list: List<FreeSpeakingSelectedTopicItem> = freeSpeakingSelectedTopicItems
        val i2: Int = 0
        if ((list instanceof Collection) && list.isEmpty()) {
        i = 0
        } else {
        val it: Iterator<T> = list.iterator()
        i = 0
        while (it.hasNext()) {
        if (((FreeSpeakingSelectedTopicItem) it.next()).getCompleted() && (i = i + 1) < 0) {
        throwCountOverflow()
        val list2: List<FreeSpeakingProgramSection> = speakingProgramSections
        val arrayList: ArrayList = ArrayList()
        val it2: Iterator<T> = list2.iterator()
        while (it2.hasNext()) {
        addAll(arrayList, ((FreeSpeakingProgramSection) it2.next()).getItems())
        val arrayList2: ArrayList = arrayList
        if (!(arrayList2 instanceof Collection) || !arrayList2.isEmpty()) {
        val it3: Iterator = arrayList2.iterator()
        while (it3.hasNext()) {
        if (((FreeSpeakingProgramItem) it3.next()).getCompleted() && (i2 = i2 + 1) < 0) {
        throwCountOverflow()
        val i3: Int = i + i2
        if (!localStorage.getFreeSpeakingFeedbackShown(user.getId()) && completedTopicItemsCount == 0 && i3 == 1) {
        localStorage.setFreeSpeakingFeedbackShown(user.getId(), true)
        presenter.presentFeedbackModal(lastPracticedTopicItemId)
        completedTopicItemsCount = i3
    }
    fun close(): Unit {
        presenter.close()
    }
    fun onResume(): Unit {
        mixpanelAnalytics.SPEAK_AI_CHATS_VIEW()
        initialize()
        checkXpChange()
    }
    fun checkXpChange(): Unit {
        launch(this, Dispatchers.getIO(), null, FreeSpeakingInteractor$checkXpChange$1(this, null), 2, null)
    }
    fun requestCategoryTopicItemsList(item: FreeSpeakingCategoryItem): Unit {
        if (item.isMyTopicsItem()) {
        presenter.presentMyTopicItemsList()
        } else {
        presenter.presentCategoryTopicItemsList(item)
    }
    fun setCurrentFreeSpeakingTopic(position: Int): Unit {
        val freeSpeakingSelectedTopicItem: FreeSpeakingSelectedTopicItem = (FreeSpeakingSelectedTopicItem) getOrNull(freeSpeakingSelectedTopicItems, position)
        if (freeSpeakingSelectedTopicItem == null || freeSpeakingSelectedTopicItem.getId() == currentSelectedTopicItemId) {
        return
        currentSelectedTopicItemId = freeSpeakingSelectedTopicItem.getId()
        updateStartTopicItemButton()
    }
    fun updateStartTopicItemButton(): Unit {
        Object obj
        val it: Iterator<T> = freeSpeakingSelectedTopicItems.iterator()
        while (true) {
        if (!it.hasNext()) {
        obj = null
        break
        } else {
        obj = it.next()
        if (((FreeSpeakingSelectedTopicItem) obj).getId() == currentSelectedTopicItemId) {
        break
        val freeSpeakingSelectedTopicItem: FreeSpeakingSelectedTopicItem = (FreeSpeakingSelectedTopicItem) obj
        presenter.presentStartTopicItemButton(freeSpeakingByTopicAvailable, freeSpeakingSelectedTopicItem != null ? freeSpeakingSelectedTopicItem.getStarted() : false)
    }
    fun startSelectedTopicItem(): Unit {
        if (freeSpeakingByTopicAvailable) {
        val i: Int = currentSelectedTopicItemId
        lastPracticedTopicItemId = i
        presenter.presentChatPractice(i, localStorage.getSelectedChatDifficulty().toString())
        return
        showPaywall()
    }
    fun requestFreeSpeakingProgram(): Unit {
        if (listType != FreeSpeakingListType.PROGRAM) {
        listType = FreeSpeakingListType.PROGRAM
        presenter.presentFreeSpeakingProgram()
    }
    fun requestFreeSpeakingTopics(): Unit {
        if (listType != FreeSpeakingListType.TOPICS) {
        listType = FreeSpeakingListType.TOPICS
        presenter.presentFreeSpeakingTopics()
    }
    fun onSectionSelected(index: Int): Unit {
        val i: Int = index
        if (i == expandedSectionIndex) {
        i = -1
        expandedSectionIndex = i
        val list: List<FreeSpeakingProgramSection> = speakingProgramSections
        val arrayList: ArrayList = ArrayList(collectionSizeOrDefault(list, 10))
        val i2: Int = 0
        for (Object obj : list) {
        val i3: Int = i2 + 1
        if (i2 < 0) {
        throwIndexOverflow()
        arrayList.add(FreeSpeakingProgramSection.copy$default((FreeSpeakingProgramSection) obj, 0, null, null, false, false, false, i2 == expandedSectionIndex, null, 191, null))
        i2 = i3
        speakingProgramSections = arrayList
        val i4: Int = expandedSectionIndex
        presenter.presentProgramSections(speakingProgramSections, ProgramSectionsScrollingParams(i4 != -1, i4, getCurrentItemIndexInExpandedSection()))
    }
    fun requestProgramItem(item: FreeSpeakingProgramItem): Unit {
        val i: Int = WhenMappings.$EnumSwitchMapping$0[item.getState().ordinal()]
        if (i == 1 || i == 2) {
        lastPracticedTopicItemId = item.getId()
        presenter.presentChatPractice(item.getId(), localStorage.getSelectedChatDifficulty().toString())
        } else if (i == 3) {
        presenter.presentLockedContentHint()
        } else {
        if (i != 4) {
        throw NoWhenBranchMatchedException()
        showPaywall()
    }
    fun showPaywall(): Unit {
        val currentPaywallInfo: PaywallInfo = paywallService.getCurrentPaywallInfo()
        val paywallType: PaywallType = currentPaywallInfo != null ? currentPaywallInfo.getPaywallType() : null
        if (paywallType == null || paywallType == PaywallType.NONE) {
        return
        if (paywallType == PaywallType.WINBACK_OFFER) {
        presenter.presentWinbackOffer()
        } else {
        presenter.presentPaywall()
    }
}
