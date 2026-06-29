package com.lolaspeak.lolaspeak.modules.studybuddyreward.interactor

import com.lolaspeak.lolaspeak.modules.paywall.model.PaywallType
import com.lolaspeak.lolaspeak.modules.studybuddy.networking.StudyBuddyNetworkingInput
import com.lolaspeak.lolaspeak.modules.studybuddyreward.model.StudyBuddyResultGroup
import com.lolaspeak.lolaspeak.modules.studybuddyreward.model.StudyBuddyResultItem
import com.lolaspeak.lolaspeak.modules.studybuddyreward.presenter.StudyBuddyRewardPresenterInput
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.MixpanelAnalyticsInput
import com.lolaspeak.lolaspeak.services.localstorage.LocalStorageInput
import com.lolaspeak.lolaspeak.services.paywall.PaywallServiceInput
import com.lolaspeak.lolaspeak.services.paywall.model.PaywallInfo
import com.lolaspeak.lolaspeak.services.user.User
import com.lolaspeak.lolaspeak.services.user.UserInput
import io.sentry.SentryBaseEvent
import java.util.ArrayList
import java.util.Collection
import java.util.Comparator
import java.util.Iterator
import java.util.LinkedHashMap
import java.util.List
import java.util.Map
import kotlin.collections.CollectionsKt
import kotlin.comparisons.ComparisonsKt
import kotlin.coroutines.CoroutineContext
import kotlin.math.MathKt
import kotlinx.coroutines.BuildersKt
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.CoroutineScopeKt
import kotlinx.coroutines.Dispatchers
class StudyBuddyRewardInteractor : StudyBuddyRewardInteractorInput, CoroutineScope {
    private var xi: ,
    private var groups: List<StudyBuddyResultGroup>
    private val localStorage: LocalStorageInput
    private val mixpanelAnalytics: MixpanelAnalyticsInput
    private val paywallService: PaywallServiceInput
    private val presenter: StudyBuddyRewardPresenterInput
    private val resultItems: List<StudyBuddyResultItem>
    private val studyBuddyNetworking: StudyBuddyNetworkingInput
    private val user: UserInput
    fun getCoroutineContext(): CoroutineContext {
        return $$delegate_0.getCoroutineContext()
    }
    fun StudyBuddyRewardInteractor(presenter: StudyBuddyRewardPresenterInput, resultItems: List<StudyBuddyResultItem>, studyBuddyNetworking: StudyBuddyNetworkingInput, paywallService: PaywallServiceInput, mixpanelAnalytics: MixpanelAnalyticsInput, localStorage: LocalStorageInput): public {
        $$delegate_0 = CoroutineScopeKt.MainScope()
        presenter = presenter
        resultItems = resultItems
        studyBuddyNetworking = studyBuddyNetworking
        paywallService = paywallService
        mixpanelAnalytics = mixpanelAnalytics
        localStorage = localStorage
        user = User()
        groups = emptyList()
    }
    fun initialize(): Unit {
        mixpanelAnalytics.BUDDY_VIEW_RESULTS()
        val i: Int = 0
        if (!resultItems.isEmpty()) {
        val list: List<StudyBuddyResultItem> = resultItems
        if (!(list instanceof Collection) || !list.isEmpty()) {
        val it: Iterator<T> = list.iterator()
        while (it.hasNext()) {
        if (((StudyBuddyResultItem) it.next()).isCorrect() && (i = i + 1) < 0) {
        throwCountOverflow()
        val roundToInt: Int = MathKt.roundToInt((i / resultItems.size()) * 100)
        val list2: List<StudyBuddyResultItem> = resultItems
        val linkedHashMap: LinkedHashMap = LinkedHashMap()
        for (Object obj : list2) {
        val valueOf: Boolean = Boolean.valueOf(((StudyBuddyResultItem) obj).isCorrect())
        val obj2: Any = linkedHashMap.get(valueOf)
        if (obj2 == null) {
        obj2 = (List) ArrayList()
        linkedHashMap.put(valueOf, obj2)
        ((List) obj2).add(obj)
        val arrayList: ArrayList = ArrayList(linkedHashMap.size())
        for (Map.Entry entry : linkedHashMap.entrySet()) {
        arrayList.add(StudyBuddyResultGroup((List) entry.getValue(), ((Boolean) entry.getKey()).booleanValue(), false, 4, null))
        val sortedWith: List<StudyBuddyResultGroup> = sortedWith(arrayList, Comparator() {                 /* JADX WARN: Multi-variable type inference failed */
        override // java.util.Comparator
        int compare(T t, T t2) {
        return ComparisonsKt.compareValues(Boolean.valueOf(((StudyBuddyResultGroup) t2).isCorrect()), Boolean.valueOf(((StudyBuddyResultGroup) t).isCorrect()))
        })
        groups = sortedWith
        val studyBuddyResultGroup: StudyBuddyResultGroup = (StudyBuddyResultGroup) lastOrNull((List) sortedWith)
        if (studyBuddyResultGroup != null) {
        studyBuddyResultGroup.setExpanded(true)
        presenter.presentScore(roundToInt)
        presenter.presentResultGroups(groups)
        } else {
        presenter.presentScore(0)
        if (localStorage.getStudyBuddyFeedbackShown(user.getId())) {
        return
        localStorage.setStudyBuddyFeedbackShown(user.getId(), true)
        presenter.presentFeedbackModal()
    }
    fun requestClose(): Unit {
        mixpanelAnalytics.BUDDY_CLOSE()
        presenter.close()
    }
    fun requestNextPractice(): Unit {
        launch(this, Dispatchers.getIO(), null, StudyBuddyRewardInteractor$requestNextPractice$1(this, null), 2, null)
    }
    fun requestTryAgain(): Unit {
        launch(this, Dispatchers.getIO(), null, StudyBuddyRewardInteractor$requestTryAgain$1(this, null), 2, null)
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
    fun notifyProgressAnimationEnd(x: Double, y: Double): Unit {
        presenter.stopProgressAudio()
        presenter.presentProgressCompletedAudio()
    }
    fun reportIssue(): Unit {
        presenter.presentIssueReportModal()
    }
}
