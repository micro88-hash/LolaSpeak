package com.lolaspeak.lolaspeak.modules.phrasepacklist.interactor

import com.lolaspeak.lolaspeak.modules.contentfilter.model.ContentCategory
import com.lolaspeak.lolaspeak.modules.contentfilter.model.ContentFilter
import com.lolaspeak.lolaspeak.modules.contentfilter.model.ContentFilterKind
import com.lolaspeak.lolaspeak.modules.contentfilter.model.ContentFilterRequest
import com.lolaspeak.lolaspeak.modules.paywall.model.PaywallType
import com.lolaspeak.lolaspeak.modules.phrasepacklist.model.PhrasePackListItem
import com.lolaspeak.lolaspeak.modules.phrasepacklist.networking.PhrasePackListNetworkingInput
import com.lolaspeak.lolaspeak.modules.phrasepacklist.presenter.PhrasePackListPresenterInput
import com.lolaspeak.lolaspeak.modules.profile.networking.ProfileNetworkingInput
import com.lolaspeak.lolaspeak.networking.model.speak.PhrasePack
import com.lolaspeak.lolaspeak.networking.model.speak.SpeakPhrasesPacksCategory
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.MixpanelAnalyticsInput
import com.lolaspeak.lolaspeak.services.leaderboard.LeaderboardMyXpServiceInput
import com.lolaspeak.lolaspeak.services.paywall.PaywallServiceInput
import com.lolaspeak.lolaspeak.services.paywall.model.PaywallInfo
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
class PhrasePackListInteractor : PhrasePackListInteractorInput, CoroutineScope {
    private var k: ,
    private var categories: List<SpeakPhrasesPacksCategory>
    private var categoryFilter: Integer
    private var initializationJob: Job
    private val leaderboardMyXpService: LeaderboardMyXpServiceInput
    private var levelFilter: String
    private val mixpanelAnalytics: MixpanelAnalyticsInput
    private val paywallService: PaywallServiceInput
    private val phrasePackListNetworking: PhrasePackListNetworkingInput
    private var phrasePacks: List<PhrasePack>
    private val presenter: PhrasePackListPresenterInput
    private val profileNetworking: ProfileNetworkingInput
    fun showPhrasePacks(): Unit {
        int i
        val list: List<PhrasePack> = phrasePacks
        val arrayList: ArrayList = ArrayList()
        val it: Iterator<T> = list.iterator()
        while (true) {
        i = 0
        if (!it.hasNext()) {
        break
        val next: Any = it.next()
        val phrasePack: PhrasePack = (PhrasePack) next
        if (levelFilter != null ? Intrinsics.areEqual(phrasePack.getLevel(), levelFilter) : true) {
        if (categoryFilter != null ? contains(phrasePack.getCategories(), categoryFilter) : true) {
        i = 1
        if (i != 0) {
        arrayList.add(next)
        val arrayList2: ArrayList = arrayList
        val arrayList3: ArrayList = ArrayList(collectionSizeOrDefault(arrayList2, 10))
        for (Object obj : arrayList2) {
        val i2: Int = i + 1
        if (i < 0) {
        throwIndexOverflow()
        arrayList3.add(PhrasePackListItem((PhrasePack) obj, i))
        i = i2
        presenter.presentPhrasePacks(arrayList3)
    }
    fun requestPhrasePack(pack: PhrasePackListItem): Unit {
        if (pack.getAvailable()) {
        presenter.presentPhrasePack(pack.getId())
        } else {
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
    fun requestContentFilterPicker(contentFilterKind: ContentFilterKind): Unit {
        val list: List<SpeakPhrasesPacksCategory> = categories
        val arrayList: ArrayList = ArrayList(collectionSizeOrDefault(list, 10))
        for (SpeakPhrasesPacksCategory speakPhrasesPacksCategory : list) {
        val valueOf: String = String.valueOf(speakPhrasesPacksCategory.getId())
        val valueOf2: String = String.valueOf(speakPhrasesPacksCategory.getId())
        val cover: String = speakPhrasesPacksCategory.getCover()
        if (cover == null) {
        cover = ""
        arrayList.add(ContentCategory(valueOf, valueOf2, cover, 0, speakPhrasesPacksCategory.getTitle(), null, 40, null))
        presenter.presentContentFilterPicker(ContentFilterRequest(contentFilterKind, arrayList))
        val i: Int = WhenMappings.$EnumSwitchMapping$0[contentFilterKind.ordinal()]
        if (i == 1) {
        mixpanelAnalytics.SPEAK_PRONUNCIATION_LEVEL_FILTER_VIEW()
        } else {
        if (i != 2) {
        throw NoWhenBranchMatchedException()
        mixpanelAnalytics.SPEAK_PRONUNCIATION_TOPIC_FILTER_VIEW()
    }
    fun updateContentFilter(contentFilter: ContentFilter): Unit {
        Integer num
        presenter.presentContentFilter(contentFilter)
        val i: Int = WhenMappings.$EnumSwitchMapping$0[contentFilter.getKind().ordinal()]
        if (i == 1) {
        val id: String = contentFilter.getId()
        levelFilter = id
        mixpanelAnalytics.SPEAK_PRONUNCIATION_LEVEL_FILTER_APPLY(id)
        } else {
        if (i != 2) {
        throw NoWhenBranchMatchedException()
        try {
        num = Integer.valueOf(Integer.parseInt(contentFilter.getId()))
        } catch (Exception unused) {
        num = -1
        categoryFilter = num
        mixpanelAnalytics.SPEAK_PRONUNCIATION_TOPIC_FILTER_APPLY(num != null ? num.intValue() : 0)
        showPhrasePacks()
    }
    fun removeContentFilters(): Unit {
        levelFilter = null
        categoryFilter = null
        mixpanelAnalytics.SPEAK_PRONUNCIATION_FILTER_RESET()
        showPhrasePacks()
    }
    fun close(): Unit {
        presenter.close()
    }
}
