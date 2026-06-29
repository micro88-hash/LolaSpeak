package com.lolaspeak.lolaspeak.modules.freespeaking.router

import android.content.Intent
import com.lolaspeak.lolaspeak.R
import com.lolaspeak.lolaspeak.components.LockedContentHint
import com.lolaspeak.lolaspeak.modules.chatpractice.activity.ChatPracticeActivity
import com.lolaspeak.lolaspeak.modules.feedback.fragment.FeedbackFragment
import com.lolaspeak.lolaspeak.modules.feedback.model.FeedbackDialogKind
import com.lolaspeak.lolaspeak.modules.freespeaking.activity.FreeSpeakingActivity
import com.lolaspeak.lolaspeak.modules.freespeaking.model.FreeSpeakingCategoryItem
import com.lolaspeak.lolaspeak.modules.freespeakingcategory.activity.FreeSpeakingCategoryActivity
import com.lolaspeak.lolaspeak.modules.paywall.activity.PaywallActivity
import com.lolaspeak.lolaspeak.modules.winbackoffer.activity.WinbackOfferActivity
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.model.Source
import java.lang.ref.WeakReference
class FreeSpeakingRouter : FreeSpeakingRouterInput {
    private var xi: ,
    fun FreeSpeakingRouter(activity: WeakReference<FreeSpeakingActivity>): public {
        activity = activity
    }
    fun close(): Unit {
        val freeSpeakingActivity: FreeSpeakingActivity = activity.get()
        if (freeSpeakingActivity != null) {
        freeSpeakingActivity.finish()
    }
    fun openCategoryTopicItemsList(category: FreeSpeakingCategoryItem): Unit {
        val intent: Intent = Intent(activity.get(), (Class<?>) FreeSpeakingCategoryActivity.class)
        intent.putExtra(FreeSpeakingCategoryActivity.CATEGORY_ID_EXTRA, category.getId())
        intent.putExtra(FreeSpeakingCategoryActivity.CATEGORY_NAME_EXTRA, category.getName())
        intent.putExtra(FreeSpeakingCategoryActivity.CATEGORY_IMAGE_EXTRA, category.getImage())
        val freeSpeakingActivity: FreeSpeakingActivity = activity.get()
        if (freeSpeakingActivity != null) {
        freeSpeakingActivity.startActivity(intent)
    }
    fun openMyTopicItemsList(): Unit {
        val intent: Intent = Intent(activity.get(), (Class<?>) FreeSpeakingCategoryActivity.class)
        intent.putExtra(FreeSpeakingCategoryActivity.IS_MY_TOPICS_EXTRA, true)
        val freeSpeakingActivity: FreeSpeakingActivity = activity.get()
        if (freeSpeakingActivity != null) {
        freeSpeakingActivity.startActivity(intent)
    }
    fun openFeedbackModal(topicId: Int): Unit {
        val freeSpeakingActivity: FreeSpeakingActivity = activity.get()
        if (freeSpeakingActivity != null) {
        FeedbackFragment.Companion.newInstance$default(FeedbackFragment.INSTANCE, FeedbackDialogKind.FEEDBACK_FREE_SPEAKING, null, null, Integer.valueOf(topicId), null, null, null, null, null, null, null, null, 4086, null).show(freeSpeakingActivity.getSupportFragmentManager(), FeedbackFragment.TAG)
    }
    fun openChatPractice(chatId: Int, chatDifficulty: String): Unit {
        val freeSpeakingActivity: FreeSpeakingActivity = activity.get()
        if (freeSpeakingActivity != null) {
        val intent: Intent = Intent(freeSpeakingActivity, (Class<?>) ChatPracticeActivity.class)
        intent.putExtra("CHAT_ID_EXTRA", chatId)
        intent.putExtra(ChatPracticeActivity.CHAT_DIFFICULTY_EXTRA, chatDifficulty)
        intent.putExtra(ChatPracticeActivity.IS_FREE_SPEAKING_EXTRA, true)
        intent.putExtra("ACTIVITY_SOURCE_EXTRA", Source.FREE_SPEAKING_LIST)
        freeSpeakingActivity.startActivity(intent)
    }
    fun openPaywall(): Unit {
        val freeSpeakingActivity: FreeSpeakingActivity = activity.get()
        if (freeSpeakingActivity != null) {
        val intent: Intent = Intent(freeSpeakingActivity, (Class<?>) PaywallActivity.class)
        intent.putExtra("ACTIVITY_SOURCE_EXTRA", Source.FREE_SPEAKING_LIST)
        freeSpeakingActivity.startActivity(intent)
    }
    fun openWinbackOffer(): Unit {
        val freeSpeakingActivity: FreeSpeakingActivity = activity.get()
        if (freeSpeakingActivity != null) {
        val intent: Intent = Intent(freeSpeakingActivity, (Class<?>) WinbackOfferActivity.class)
        intent.putExtra("ACTIVITY_SOURCE_EXTRA", Source.FREE_SPEAKING_LIST)
        intent.putExtra(WinbackOfferActivity.IS_FIRST_OFFER_EXTRA, false)
        freeSpeakingActivity.startActivity(intent)
    }
    fun openLockedContentHint(): Unit {
        val freeSpeakingActivity: FreeSpeakingActivity = activity.get()
        if (freeSpeakingActivity != null) {
        LockedContentHint.Companion.newInstance$default(LockedContentHint.INSTANCE, R.drawable.ic_locked_content_glassy, R.string.screen_journey_locked_content_hint_text, 0, 4, null).show(freeSpeakingActivity.getSupportFragmentManager(), LockedContentHint.TAG)
    }
}
