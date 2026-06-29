package com.lolaspeak.lolaspeak.modules.freespeakingcategory.router

import android.content.Intent
import com.lolaspeak.lolaspeak.modules.chatpractice.activity.ChatPracticeActivity
import com.lolaspeak.lolaspeak.modules.feedback.fragment.FeedbackFragment
import com.lolaspeak.lolaspeak.modules.feedback.model.FeedbackDialogKind
import com.lolaspeak.lolaspeak.modules.freespeakingcategory.activity.FreeSpeakingCategoryActivity
import com.lolaspeak.lolaspeak.modules.paywall.activity.PaywallActivity
import com.lolaspeak.lolaspeak.modules.winbackoffer.activity.WinbackOfferActivity
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.model.Source
import java.lang.ref.WeakReference
class FreeSpeakingCategoryRouter : FreeSpeakingCategoryRouterInput {
    private var xi: ,
    fun FreeSpeakingCategoryRouter(activity: WeakReference<FreeSpeakingCategoryActivity>): public {
        activity = activity
    }
    fun close(): Unit {
        val freeSpeakingCategoryActivity: FreeSpeakingCategoryActivity = activity.get()
        if (freeSpeakingCategoryActivity != null) {
        freeSpeakingCategoryActivity.finish()
    }
    fun openTopic(topicId: Int, difficulty: String, isUserGenerated: Boolean): Unit {
        val intent: Intent = Intent(activity.get(), (Class<?>) ChatPracticeActivity.class)
        intent.putExtra("CHAT_ID_EXTRA", topicId)
        intent.putExtra(ChatPracticeActivity.CHAT_DIFFICULTY_EXTRA, difficulty)
        intent.putExtra(ChatPracticeActivity.IS_FREE_SPEAKING_EXTRA, true)
        intent.putExtra(ChatPracticeActivity.IS_USER_GENERATED_EXTRA, isUserGenerated)
        intent.putExtra("ACTIVITY_SOURCE_EXTRA", Source.CHAT_TOPIC)
        val freeSpeakingCategoryActivity: FreeSpeakingCategoryActivity = activity.get()
        if (freeSpeakingCategoryActivity != null) {
        freeSpeakingCategoryActivity.startActivity(intent)
    }
    fun openFeedbackModal(topicId: Int): Unit {
        val freeSpeakingCategoryActivity: FreeSpeakingCategoryActivity = activity.get()
        if (freeSpeakingCategoryActivity != null) {
        FeedbackFragment.Companion.newInstance$default(FeedbackFragment.INSTANCE, FeedbackDialogKind.FEEDBACK_FREE_SPEAKING, null, null, Integer.valueOf(topicId), null, null, null, null, null, null, null, null, 4086, null).show(freeSpeakingCategoryActivity.getSupportFragmentManager(), FeedbackFragment.TAG)
    }
    fun openPaywall(): Unit {
        val intent: Intent = Intent(activity.get(), (Class<?>) PaywallActivity.class)
        intent.putExtra("ACTIVITY_SOURCE_EXTRA", Source.FREE_SPEAKING_LIST)
        val freeSpeakingCategoryActivity: FreeSpeakingCategoryActivity = activity.get()
        if (freeSpeakingCategoryActivity != null) {
        freeSpeakingCategoryActivity.startActivity(intent)
    }
    fun openWinbackOffer(): Unit {
        val intent: Intent = Intent(activity.get(), (Class<?>) WinbackOfferActivity.class)
        intent.putExtra("ACTIVITY_SOURCE_EXTRA", Source.FREE_SPEAKING_LIST)
        intent.putExtra(WinbackOfferActivity.IS_FIRST_OFFER_EXTRA, false)
        val freeSpeakingCategoryActivity: FreeSpeakingCategoryActivity = activity.get()
        if (freeSpeakingCategoryActivity != null) {
        freeSpeakingCategoryActivity.startActivity(intent)
    }
}
