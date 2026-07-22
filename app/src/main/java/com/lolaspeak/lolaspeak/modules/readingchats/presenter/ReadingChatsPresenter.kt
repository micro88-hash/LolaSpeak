package com.lolaspeak.lolaspeak.modules.readingchats.presenter

import com.lolaspeak.lolaspeak.R
import com.lolaspeak.lolaspeak.modules.feedback.model.FeedbackDialogKind
import com.lolaspeak.lolaspeak.modules.readingchats.activity.ReadingChatsActivityInput
import com.lolaspeak.lolaspeak.modules.readingchats.model.ChatDifficulty
import com.lolaspeak.lolaspeak.modules.readingchats.model.ChatPartnerItem
import com.lolaspeak.lolaspeak.modules.readingchats.model.ChatPreviewItem
import java.lang.ref.WeakReference

class ReadingChatsPresenter(
    private val activity: WeakReference<ReadingChatsActivityInput>
) : ReadingChatsPresenterInput {

    override fun close() {
        activity.get()?.close()
    }

    override fun presentLoaderState(visible: Boolean) {
        activity.get()?.displayLoaderState(visible)
    }

    override fun presentChatPartners(chatPartners: List<ChatPartnerItem>) {
        activity.get()?.displayChatPartners(chatPartners)
    }

    override fun presentSelectedPartnerPreviews(
        chatPreviews: List<ChatPreviewItem>,
        animateChatPreviews: Boolean,
        difficulty: ChatDifficulty
    ) {
        activity.get()?.displaySelectedPartnerPreviews(chatPreviews, animateChatPreviews, difficulty)
    }

    override fun presentChatPractice(chatId: Int, chatDifficulty: String) {
        activity.get()?.displayChatPractice(chatId, chatDifficulty)
    }

    override fun presentSelectedChatDifficulty(chatDifficulty: ChatDifficulty) {
        activity.get()?.displaySelectedChatDifficulty(chatDifficulty)
    }

    override fun presentChatDifficultySelector(difficulty: ChatDifficulty) {
        activity.get()?.displayChatDifficultySelector(difficulty)
    }

    override fun presentFeedbackModal(feedbackKind: FeedbackDialogKind, chatId: Int, chatDifficulty: String) {
        activity.get()?.displayFeedbackModal(feedbackKind, chatId, chatDifficulty)
    }

    override fun presentPaywall() {
        activity.get()?.displayPaywall()
    }

    override fun presentWinbackOffer() {
        activity.get()?.displayWinbackOffer()
    }

    override fun presentStartChatButton(available: Boolean, started: Boolean) {
        val buttonTextKey = if (!available) {
            R.string.screen_journey_unlock
        } else if (started) {
            R.string.common_continue
        } else {
            R.string.screen_chats_action_button_label
        }
        activity.get()?.displayStartChatButton(buttonTextKey, available)
    }

    override fun presentChatDifficultyTooltip() {
        activity.get()?.displayChatDifficultyTooltip()
    }
}
