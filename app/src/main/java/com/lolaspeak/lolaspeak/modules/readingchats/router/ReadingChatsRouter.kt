package com.lolaspeak.lolaspeak.modules.readingchats.router

import android.content.Intent
import com.lolaspeak.lolaspeak.modules.chatpractice.activity.ChatPracticeActivity
import com.lolaspeak.lolaspeak.modules.feedback.fragment.FeedbackFragment
import com.lolaspeak.lolaspeak.modules.feedback.model.FeedbackDialogKind
import com.lolaspeak.lolaspeak.modules.paywall.activity.PaywallActivity
import com.lolaspeak.lolaspeak.modules.readingchats.activity.ReadingChatsActivity
import com.lolaspeak.lolaspeak.modules.readingchats.components.ChatDifficultySelector
import com.lolaspeak.lolaspeak.modules.readingchats.model.ChatDifficulty
import com.lolaspeak.lolaspeak.modules.winbackoffer.activity.WinbackOfferActivity
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.model.Source
import java.lang.ref.WeakReference
class ReadingChatsRouter : ReadingChatsRouterInput {
    private var xi: ,
    fun ReadingChatsRouter(activity: WeakReference<ReadingChatsActivity>): public {
        activity = activity
    }
    fun close(): Unit {
        val readingChatsActivity: ReadingChatsActivity = activity.get()
        if (readingChatsActivity != null) {
        readingChatsActivity.finish()
    }
    fun openChatPractice(chatId: Int, chatDifficulty: String): Unit {
        val readingChatsActivity: ReadingChatsActivity = activity.get()
        if (readingChatsActivity != null) {
        val intent: Intent = Intent(readingChatsActivity, (Class<?>) ChatPracticeActivity.class)
        intent.putExtra("CHAT_ID_EXTRA", chatId)
        intent.putExtra(ChatPracticeActivity.CHAT_DIFFICULTY_EXTRA, chatDifficulty)
        intent.putExtra(ChatPracticeActivity.IS_FREE_SPEAKING_EXTRA, false)
        intent.putExtra("ACTIVITY_SOURCE_EXTRA", Source.CHATS)
        readingChatsActivity.startActivity(intent)
    }
    fun openFeedbackModal(feedbackKind: FeedbackDialogKind, chatId: Int, chatDifficulty: String): Unit {
        val readingChatsActivity: ReadingChatsActivity = activity.get()
        if (readingChatsActivity != null) {
        FeedbackFragment.Companion.newInstance$default(FeedbackFragment.INSTANCE, feedbackKind, null, null, Integer.valueOf(chatId), null, null, chatDifficulty, null, null, null, null, null, 4022, null).show(readingChatsActivity.getSupportFragmentManager(), FeedbackFragment.TAG)
    }
    fun openPaywall(): Unit {
        val readingChatsActivity: ReadingChatsActivity = activity.get()
        if (readingChatsActivity != null) {
        val intent: Intent = Intent(readingChatsActivity, (Class<?>) PaywallActivity.class)
        intent.putExtra("ACTIVITY_SOURCE_EXTRA", Source.CHATS)
        readingChatsActivity.startActivity(intent)
    }
    fun openWinbackOffer(): Unit {
        val readingChatsActivity: ReadingChatsActivity = activity.get()
        if (readingChatsActivity != null) {
        val intent: Intent = Intent(readingChatsActivity, (Class<?>) WinbackOfferActivity.class)
        intent.putExtra("ACTIVITY_SOURCE_EXTRA", Source.CHATS)
        intent.putExtra(WinbackOfferActivity.IS_FIRST_OFFER_EXTRA, false)
        readingChatsActivity.startActivity(intent)
    }
    fun openChatDifficultySelector(difficulty: ChatDifficulty): Unit {
        val readingChatsActivity: ReadingChatsActivity = activity.get()
        if (readingChatsActivity != null) {
        ChatDifficultySelector.INSTANCE.newInstance(difficulty).show(readingChatsActivity.getSupportFragmentManager(), ChatDifficultySelector.TAG)
    }
}
