package com.lolaspeak.lolaspeak.modules.freespeakingreward.router

import android.content.Intent
import com.lolaspeak.lolaspeak.modules.freespeakingreward.activity.FreeSpeakingRewardActivity
import com.lolaspeak.lolaspeak.modules.paywall.activity.PaywallActivity
import com.lolaspeak.lolaspeak.modules.winbackoffer.activity.WinbackOfferActivity
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.model.Source
import java.lang.ref.WeakReference
class FreeSpeakingRewardRouter : FreeSpeakingRewardRouterInput {
    private var xi: ,
    fun FreeSpeakingRewardRouter(activity: WeakReference<FreeSpeakingRewardActivity>): public {
        activity = activity
    }
    fun close(): Unit {
        val freeSpeakingRewardActivity: FreeSpeakingRewardActivity = activity.get()
        if (freeSpeakingRewardActivity != null) {
        freeSpeakingRewardActivity.finish()
    }
    fun closeAndTryAgain(): Unit {
        val intent: Intent = Intent()
        intent.putExtra("TRY_AGAIN_EXTRA", true)
        val freeSpeakingRewardActivity: FreeSpeakingRewardActivity = activity.get()
        if (freeSpeakingRewardActivity != null) {
        freeSpeakingRewardActivity.setResult(-1, intent)
        val freeSpeakingRewardActivity2: FreeSpeakingRewardActivity = activity.get()
        if (freeSpeakingRewardActivity2 != null) {
        freeSpeakingRewardActivity2.finish()
    }
    fun openPaywall(): Unit {
        val intent: Intent = Intent(activity.get(), (Class<?>) PaywallActivity.class)
        intent.putExtra("ACTIVITY_SOURCE_EXTRA", Source.FREE_SPEAKING_REWARD_SCREEN)
        val freeSpeakingRewardActivity: FreeSpeakingRewardActivity = activity.get()
        if (freeSpeakingRewardActivity != null) {
        freeSpeakingRewardActivity.startActivity(intent)
    }
    fun openWinbackOffer(): Unit {
        val intent: Intent = Intent(activity.get(), (Class<?>) WinbackOfferActivity.class)
        intent.putExtra("ACTIVITY_SOURCE_EXTRA", Source.FREE_SPEAKING_REWARD_SCREEN)
        intent.putExtra(WinbackOfferActivity.IS_FIRST_OFFER_EXTRA, false)
        val freeSpeakingRewardActivity: FreeSpeakingRewardActivity = activity.get()
        if (freeSpeakingRewardActivity != null) {
        freeSpeakingRewardActivity.startActivity(intent)
    }
}
