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

class FreeSpeakingCategoryRouter(
    private val activity: WeakReference<FreeSpeakingCategoryActivity>
) : FreeSpeakingCategoryRouterInput {

    override fun close() {
        activity.get()?.finish()
    }

    override fun openTopic(topicId: Int, difficulty: String, isUserGenerated: Boolean) {
        val intent = Intent(activity.get(), ChatPracticeActivity::class.java)
        intent.putExtra(ChatPracticeActivity.CHAT_ID_EXTRA, topicId)
        intent.putExtra(ChatPracticeActivity.CHAT_DIFFICULTY_EXTRA, difficulty)
        intent.putExtra(ChatPracticeActivity.IS_FREE_SPEAKING_EXTRA, true)
        intent.putExtra(ChatPracticeActivity.IS_USER_GENERATED_EXTRA, isUserGenerated)
        intent.putExtra(ChatPracticeActivity.ACTIVITY_SOURCE_EXTRA, Source.CHAT_TOPIC)
        activity.get()?.startActivity(intent)
    }

    override fun openFeedbackModal(topicId: Int) {
        val freeSpeakingCategoryActivity = activity.get() ?: return
        FeedbackFragment.newInstance(
            FeedbackDialogKind.FEEDBACK_FREE_SPEAKING,
            chatId = topicId
        ).show(freeSpeakingCategoryActivity.supportFragmentManager, FeedbackFragment.TAG)
    }

    override fun openPaywall() {
        val intent = Intent(activity.get(), PaywallActivity::class.java)
        intent.putExtra(PaywallActivity.ACTIVITY_SOURCE_EXTRA, Source.FREE_SPEAKING_LIST)
        activity.get()?.startActivity(intent)
    }

    override fun openWinbackOffer() {
        val intent = Intent(activity.get(), WinbackOfferActivity::class.java)
        intent.putExtra(WinbackOfferActivity.ACTIVITY_SOURCE_EXTRA, Source.FREE_SPEAKING_LIST)
        intent.putExtra(WinbackOfferActivity.IS_FIRST_OFFER_EXTRA, false)
        activity.get()?.startActivity(intent)
    }
}
