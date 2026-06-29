package com.lolaspeak.lolaspeak.modules.readingchats.interactor

import com.danikula.videocache.HttpProxyCacheServer
import com.lolaspeak.lolaspeak.modules.paywall.model.PaywallType
import com.lolaspeak.lolaspeak.modules.readingchats.model.ChatDifficulty
import com.lolaspeak.lolaspeak.modules.readingchats.model.ChatPartnerItem
import com.lolaspeak.lolaspeak.modules.readingchats.model.ChatPreviewItem
import com.lolaspeak.lolaspeak.modules.readingchats.networking.ReadingChatsNetworkingInput
import com.lolaspeak.lolaspeak.modules.readingchats.presenter.ReadingChatsPresenterInput
import com.lolaspeak.lolaspeak.networking.model.speak.ReadingChatPartner
import com.lolaspeak.lolaspeak.networking.model.speak.ReadingChatPreview
import com.lolaspeak.lolaspeak.networking.model.speak.ReadingChatPreviewProgress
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
import kotlin.collections.CollectionsKt
import kotlin.coroutines.CoroutineContext
import kotlinx.coroutines.BuildersKt
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.CoroutineScopeKt
import kotlinx.coroutines.Dispatchers
class ReadingChatsInteractor : ReadingChatsInteractorInput, CoroutineScope {
    private var k: ,
    private var completedGuidedChatsCount: Int
    private var completedNormalChatsCount: Int
    private val leaderboardMyXpService: LeaderboardMyXpServiceInput
    private val localStorage: LocalStorageInput
    private val mixpanelAnalytics: MixpanelAnalyticsInput
    private val networking: ReadingChatsNetworkingInput
    private val paywallService: PaywallServiceInput
    private val presenter: ReadingChatsPresenterInput
    private val proxy: HttpProxyCacheServer
    private var readingChatPartners: List<ReadingChatPartner>
    private var selectedChatId: Int
    private var selectedPartnerId: Int
    private val user: UserInput
    fun getCoroutineContext(): CoroutineContext {
        return $$delegate_0.getCoroutineContext()
    }
    fun ReadingChatsInteractor(presenter: ReadingChatsPresenterInput, networking: ReadingChatsNetworkingInput, paywallService: PaywallServiceInput, leaderboardMyXpService: LeaderboardMyXpServiceInput, localStorage: LocalStorageInput, mixpanelAnalytics: MixpanelAnalyticsInput, proxy: HttpProxyCacheServer): public {
        $$delegate_0 = CoroutineScopeKt.MainScope()
        presenter = presenter
        networking = networking
        paywallService = paywallService
        leaderboardMyXpService = leaderboardMyXpService
        localStorage = localStorage
        mixpanelAnalytics = mixpanelAnalytics
        proxy = proxy
        user = User()
        readingChatPartners = emptyList()
        completedNormalChatsCount = -1
        completedGuidedChatsCount = -1
    }
    fun updateChats(): Unit {
        launch(this, Dispatchers.getIO(), null, ReadingChatsInteractor$updateChats$1(this, null), 2, null)
    }
    fun close(): Unit {
        presenter.close()
    }
    fun onResume(): Unit {
        mixpanelAnalytics.SPEAK_READING_CHATS_VIEW()
        updateChats()
        checkXpChange()
    }
    fun checkXpChange(): Unit {
        launch(this, Dispatchers.getIO(), null, ReadingChatsInteractor$checkXpChange$1(this, null), 2, null)
    }
    fun getChatPartners(): List<ChatPartnerItem> {
        Object obj
        Object obj2
        List<ChatPreviewItem> chats
        val list: List<ReadingChatPartner> = readingChatPartners
        val arrayList: ArrayList = ArrayList(collectionSizeOrDefault(list, 10))
        val it: Iterator<T> = list.iterator()
        while (it.hasNext()) {
        arrayList.add(ChatPartnerItem((ReadingChatPartner) it.next()))
        val mutableList: List<ChatPartnerItem> = toMutableList((Collection) arrayList)
        val list2: List<ChatPartnerItem> = mutableList
        val it2: Iterator<T> = list2.iterator()
        while (true) {
        obj = null
        if (!it2.hasNext()) {
        obj2 = null
        break
        obj2 = it2.next()
        if (((ChatPartnerItem) obj2).getId() == selectedPartnerId) {
        break
        val chatPartnerItem: ChatPartnerItem = (ChatPartnerItem) obj2
        if (chatPartnerItem != null) {
        chatPartnerItem.setSelected(true)
        val it3: Iterator<T> = list2.iterator()
        while (true) {
        if (!it3.hasNext()) {
        break
        val next: Any = it3.next()
        if (((ChatPartnerItem) next).getSelected()) {
        obj = next
        break
        val chatPartnerItem2: ChatPartnerItem = (ChatPartnerItem) obj
        if (chatPartnerItem2 != null && (chats = chatPartnerItem2.getChats()) != null) {
        for (ChatPreviewItem chatPreviewItem : chats) {
        if (chatPreviewItem.getPreview().length() > 0) {
        val proxyUrl: String = proxy.getProxyUrl(chatPreviewItem.getPreview())
        Intrinsics.checkNotNullExpressionValue(proxyUrl, "getProxyUrl(...)")
        chatPreviewItem.setPreview(proxyUrl)
        return mutableList
    }
    fun selectChatPartner(chatPartner: ChatPartnerItem): Unit {
        if (selectedPartnerId != chatPartner.getId()) {
        val id: Int = chatPartner.getId()
        selectedPartnerId = id
        mixpanelAnalytics.SPEAK_READING_CHATS_PARTNER_TAP(id)
        presenter.presentChatPartners(getChatPartners())
        showSelectedPartnerData(true)
    }
    fun startSelectedChat(): Unit {
        Object obj
        Object obj2
        List<ReadingChatPreview> chats
        if (selectedPartnerId != 0) {
        val it: Iterator<T> = readingChatPartners.iterator()
        while (true) {
        obj = null
        if (!it.hasNext()) {
        obj2 = null
        break
        } else {
        obj2 = it.next()
        if (((ReadingChatPartner) obj2).getId() == selectedPartnerId) {
        break
        val readingChatPartner: ReadingChatPartner = (ReadingChatPartner) obj2
        if (selectedChatId == 0 || readingChatPartner == null || (chats = readingChatPartner.getChats()) == null) {
        return
        val it2: Iterator<T> = chats.iterator()
        while (true) {
        if (!it2.hasNext()) {
        break
        val next: Any = it2.next()
        if (((ReadingChatPreview) next).getId() == selectedChatId) {
        obj = next
        break
        val readingChatPreview: ReadingChatPreview = (ReadingChatPreview) obj
        if (readingChatPreview == null) {
        return
        if (readingChatPreview.getAvailable()) {
        presenter.presentChatPractice(selectedChatId, localStorage.getSelectedChatDifficulty().toString())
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
    fun setSelectedChatId(position: Int): Unit {
        ReadingChatPreview readingChatPreview
        Object obj
        List<ReadingChatPreview> chats
        if (selectedPartnerId != 0) {
        val it: Iterator<T> = readingChatPartners.iterator()
        while (true) {
        readingChatPreview = null
        if (!it.hasNext()) {
        obj = null
        break
        } else {
        obj = it.next()
        if (((ReadingChatPartner) obj).getId() == selectedPartnerId) {
        break
        val readingChatPartner: ReadingChatPartner = (ReadingChatPartner) obj
        if (readingChatPartner != null && (chats = readingChatPartner.getChats()) != null) {
        readingChatPreview = (ReadingChatPreview) getOrNull(chats, position)
        if (readingChatPreview != null) {
        selectedChatId = readingChatPreview.getId()
        updateStartChatButton()
    }
    fun setSelectedChatDifficulty(chatDifficulty: ChatDifficulty, userInvoked: Boolean): Unit {
        if (userInvoked) {
        mixpanelAnalytics.SPEAK_READING_CHATS_DIFFICULTY_APPLY(chatDifficulty.toString())
        localStorage.setSelectedChatDifficulty(chatDifficulty)
        presenter.presentSelectedChatDifficulty(chatDifficulty)
        updateStartChatButton()
    }
    fun getCompletedChatsCount(isGuidedSpeaking: Boolean): Int {
        Object obj
        val list: List<ReadingChatPartner> = readingChatPartners
        val arrayList: ArrayList = ArrayList()
        val it: Iterator<T> = list.iterator()
        while (it.hasNext()) {
        addAll(arrayList, ((ReadingChatPartner) it.next()).getChats())
        val arrayList2: ArrayList = arrayList
        val i: Int = 0
        if ((arrayList2 instanceof Collection) && arrayList2.isEmpty()) {
        return 0
        val it2: Iterator = arrayList2.iterator()
        while (it2.hasNext()) {
        val it3: Iterator<T> = ((ReadingChatPreview) it2.next()).getProgress().iterator()
        while (true) {
        if (!it3.hasNext()) {
        obj = null
        break
        obj = it3.next()
        if (((ReadingChatPreviewProgress) obj).isGuidedSpeaking() == isGuidedSpeaking) {
        break
        val readingChatPreviewProgress: ReadingChatPreviewProgress = (ReadingChatPreviewProgress) obj
        if (readingChatPreviewProgress != null && readingChatPreviewProgress.getCompleted() && (i = i + 1) < 0) {
        throwCountOverflow()
        return i
    }
    fun showSelectedPartnerData(animateChatPreviews: Boolean): Unit {
        Object obj
        if (selectedPartnerId != 0) {
        val it: Iterator<T> = readingChatPartners.iterator()
        while (true) {
        if (!it.hasNext()) {
        obj = null
        break
        } else {
        obj = it.next()
        if (((ReadingChatPartner) obj).getId() == selectedPartnerId) {
        break
        val readingChatPartner: ReadingChatPartner = (ReadingChatPartner) obj
        if (readingChatPartner != null) {
        val readingChatsPresenterInput: ReadingChatsPresenterInput = presenter
        val chats: List<ChatPreviewItem> = ChatPartnerItem(readingChatPartner).getChats()
        val selectedChatDifficulty: ChatDifficulty = localStorage.getSelectedChatDifficulty()
        Intrinsics.checkNotNullExpressionValue(selectedChatDifficulty, "getSelectedChatDifficulty(...)")
        readingChatsPresenterInput.presentSelectedPartnerPreviews(chats, animateChatPreviews, selectedChatDifficulty)
    }
    fun updateStartChatButton(): Unit {
        ReadingChatPreview readingChatPreview
        Object obj
        List<ReadingChatPreview> chats
        if (selectedPartnerId != 0) {
        val it: Iterator<T> = readingChatPartners.iterator()
        while (true) {
        readingChatPreview = null
        if (!it.hasNext()) {
        obj = null
        break
        } else {
        obj = it.next()
        if (((ReadingChatPartner) obj).getId() == selectedPartnerId) {
        break
        val readingChatPartner: ReadingChatPartner = (ReadingChatPartner) obj
        if (readingChatPartner != null && (chats = readingChatPartner.getChats()) != null) {
        val it2: Iterator<T> = chats.iterator()
        while (true) {
        if (!it2.hasNext()) {
        break
        val next: Any = it2.next()
        if (((ReadingChatPreview) next).getId() == selectedChatId) {
        readingChatPreview = next
        break
        readingChatPreview = readingChatPreview
        if (readingChatPreview != null) {
        val chatPreviewItem: ChatPreviewItem = ChatPreviewItem(readingChatPreview)
        val readingChatsPresenterInput: ReadingChatsPresenterInput = presenter
        val available: Boolean = chatPreviewItem.getAvailable()
        val selectedChatDifficulty: ChatDifficulty = localStorage.getSelectedChatDifficulty()
        Intrinsics.checkNotNullExpressionValue(selectedChatDifficulty, "getSelectedChatDifficulty(...)")
        readingChatsPresenterInput.presentStartChatButton(available, chatPreviewItem.getIsStarted(selectedChatDifficulty))
    }
    fun requestChatDifficultySelector(): Unit {
        mixpanelAnalytics.SPEAK_READING_CHATS_DIFFICULTY_VIEW()
        val readingChatsPresenterInput: ReadingChatsPresenterInput = presenter
        val selectedChatDifficulty: ChatDifficulty = localStorage.getSelectedChatDifficulty()
        Intrinsics.checkNotNullExpressionValue(selectedChatDifficulty, "getSelectedChatDifficulty(...)")
        readingChatsPresenterInput.presentChatDifficultySelector(selectedChatDifficulty)
    }
}
