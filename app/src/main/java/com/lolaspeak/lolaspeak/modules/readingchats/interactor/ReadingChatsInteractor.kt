package com.lolaspeak.lolaspeak.modules.readingchats.interactor

import com.danikula.videocache.HttpProxyCacheServer
import com.lolaspeak.lolaspeak.modules.feedback.model.FeedbackDialogKind
import com.lolaspeak.lolaspeak.modules.paywall.model.PaywallType
import com.lolaspeak.lolaspeak.modules.readingchats.model.ChatDifficulty
import com.lolaspeak.lolaspeak.modules.readingchats.model.ChatPartnerItem
import com.lolaspeak.lolaspeak.modules.readingchats.model.ChatPreviewItem
import com.lolaspeak.lolaspeak.modules.readingchats.networking.ReadingChatsNetworkingInput
import com.lolaspeak.lolaspeak.modules.readingchats.presenter.ReadingChatsPresenterInput
import com.lolaspeak.lolaspeak.networking.model.speak.ReadingChatPartner
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.MixpanelAnalyticsInput
import com.lolaspeak.lolaspeak.services.leaderboard.LeaderboardMyXpServiceInput
import com.lolaspeak.lolaspeak.services.localstorage.LocalStorageInput
import com.lolaspeak.lolaspeak.services.paywall.PaywallServiceInput
import com.lolaspeak.lolaspeak.services.user.User
import com.lolaspeak.lolaspeak.services.user.UserInput
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.MainScope
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

class ReadingChatsInteractor(
    private val presenter: ReadingChatsPresenterInput,
    private val networking: ReadingChatsNetworkingInput,
    private val paywallService: PaywallServiceInput,
    private val leaderboardMyXpService: LeaderboardMyXpServiceInput,
    private val localStorage: LocalStorageInput,
    private val mixpanelAnalytics: MixpanelAnalyticsInput,
    private val proxy: HttpProxyCacheServer
) : ReadingChatsInteractorInput, CoroutineScope by MainScope() {

    private val user: UserInput = User()
    private var readingChatPartners: List<ReadingChatPartner> = emptyList()
    private var selectedPartnerId = 0
    private var selectedChatId = 0
    private var completedNormalChatsCount = -1
    private var completedGuidedChatsCount = -1

    private fun updateChats() {
        launch(Dispatchers.IO) {
            val chatsResponse = networking.getReadingChats()
            if (chatsResponse != null) {
                readingChatPartners = chatsResponse.data
                if (selectedPartnerId == 0) {
                    selectedPartnerId = readingChatPartners.firstOrNull()?.id ?: 0
                }
                val newCompletedNormalChatsCount = getCompletedChatsCount(false)
                val newCompletedGuidedChatsCount = getCompletedChatsCount(true)
                withContext(Dispatchers.Main) {
                    presenter.presentChatPartners(getChatPartners())
                    showSelectedPartnerData(false)
                    setSelectedChatDifficulty(localStorage.selectedChatDifficulty, false)
                    if (completedNormalChatsCount >= 0 &&
                        completedNormalChatsCount < newCompletedNormalChatsCount
                    ) {
                        if (!localStorage.getChatDifficultyTooltipShown(user.id)) {
                            localStorage.setChatDifficultyTooltipShown(user.id, true)
                            presenter.presentChatDifficultyTooltip()
                        }
                    }
                    if (completedGuidedChatsCount == 0 && newCompletedGuidedChatsCount == 1) {
                        presenter.presentFeedbackModal(
                            FeedbackDialogKind.FEEDBACK_CHAT,
                            selectedChatId,
                            localStorage.selectedChatDifficulty.toString()
                        )
                    }
                    if (completedNormalChatsCount == 0 && newCompletedNormalChatsCount == 1) {
                        presenter.presentFeedbackModal(
                            FeedbackDialogKind.FEEDBACK_CHAT,
                            selectedChatId,
                            localStorage.selectedChatDifficulty.toString()
                        )
                    }
                    completedGuidedChatsCount = newCompletedGuidedChatsCount
                    completedNormalChatsCount = newCompletedNormalChatsCount
                    presenter.presentLoaderState(false)
                }
            } else {
                close()
            }
        }
    }

    override fun close() {
        presenter.close()
    }

    override fun onResume() {
        mixpanelAnalytics.SPEAK_READING_CHATS_VIEW()
        updateChats()
        checkXpChange()
    }

    private fun checkXpChange() {
        launch(Dispatchers.IO) {
            leaderboardMyXpService.checkXpChange()
        }
    }

    private fun getChatPartners(): List<ChatPartnerItem> {
        val partners = readingChatPartners.map { ChatPartnerItem(it) }.toMutableList()
        partners.find { it.id == selectedPartnerId }?.selected = true
        partners.find { it.selected }?.chats?.forEach { chat ->
            if (chat.preview.isNotEmpty()) {
                chat.preview = proxy.getProxyUrl(chat.preview)
            }
        }
        return partners
    }

    override fun selectChatPartner(chatPartner: ChatPartnerItem) {
        if (selectedPartnerId != chatPartner.id) {
            selectedPartnerId = chatPartner.id
            mixpanelAnalytics.SPEAK_READING_CHATS_PARTNER_TAP(chatPartner.id)
            presenter.presentChatPartners(getChatPartners())
            showSelectedPartnerData(true)
        }
    }

    override fun startSelectedChat() {
        if (selectedPartnerId != 0) {
            val partner = readingChatPartners.find { it.id == selectedPartnerId }
            if (selectedChatId != 0 && partner != null) {
                val chat = partner.chats.find { it.id == selectedChatId } ?: return
                if (chat.available) {
                    presenter.presentChatPractice(
                        selectedChatId,
                        localStorage.selectedChatDifficulty.toString()
                    )
                } else {
                    showPaywall()
                }
            }
        }
    }

    private fun showPaywall() {
        val paywallType = paywallService.getCurrentPaywallInfo()?.paywallType
        if (paywallType != null && paywallType != PaywallType.NONE) {
            if (paywallType == PaywallType.WINBACK_OFFER) {
                presenter.presentWinbackOffer()
            } else {
                presenter.presentPaywall()
            }
        }
    }

    override fun setSelectedChatId(position: Int) {
        if (selectedPartnerId != 0) {
            val partner = readingChatPartners.find { it.id == selectedPartnerId }
            val chat = partner?.chats?.getOrNull(position)
            if (chat != null) {
                selectedChatId = chat.id
                updateStartChatButton()
            }
        }
    }

    override fun setSelectedChatDifficulty(chatDifficulty: ChatDifficulty, userInvoked: Boolean) {
        if (userInvoked) {
            mixpanelAnalytics.SPEAK_READING_CHATS_DIFFICULTY_APPLY(chatDifficulty.toString())
        }
        localStorage.selectedChatDifficulty = chatDifficulty
        presenter.presentSelectedChatDifficulty(chatDifficulty)
        updateStartChatButton()
    }

    private fun getCompletedChatsCount(isGuidedSpeaking: Boolean): Int {
        return readingChatPartners
            .flatMap { it.chats }
            .count { chat ->
                chat.progress.firstOrNull { it.isGuidedSpeaking == isGuidedSpeaking }?.completed == true
            }
    }

    private fun showSelectedPartnerData(animateChatPreviews: Boolean) {
        if (selectedPartnerId != 0) {
            val partner = readingChatPartners.find { it.id == selectedPartnerId }
            if (partner != null) {
                presenter.presentSelectedPartnerPreviews(
                    ChatPartnerItem(partner).chats,
                    animateChatPreviews,
                    localStorage.selectedChatDifficulty
                )
            }
        }
    }

    private fun updateStartChatButton() {
        if (selectedPartnerId != 0) {
            val partner = readingChatPartners.find { it.id == selectedPartnerId }
            val chat = partner?.chats?.find { it.id == selectedChatId }
            if (chat != null) {
                val previewItem = ChatPreviewItem(chat)
                presenter.presentStartChatButton(
                    previewItem.available,
                    previewItem.getIsStarted(localStorage.selectedChatDifficulty)
                )
            }
        }
    }

    override fun requestChatDifficultySelector() {
        mixpanelAnalytics.SPEAK_READING_CHATS_DIFFICULTY_VIEW()
        presenter.presentChatDifficultySelector(localStorage.selectedChatDifficulty)
    }
}
