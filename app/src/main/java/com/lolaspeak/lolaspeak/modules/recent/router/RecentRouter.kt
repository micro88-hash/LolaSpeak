package com.lolaspeak.lolaspeak.modules.recent.router

import android.content.Intent
import com.lolaspeak.lolaspeak.modules.episodeinfo.activity.EpisodeInfoActivity
import com.lolaspeak.lolaspeak.modules.paywall.activity.PaywallActivity
import com.lolaspeak.lolaspeak.modules.pronunciation.activity.PronunciationActivity
import com.lolaspeak.lolaspeak.modules.recent.activity.RecentActivity
import com.lolaspeak.lolaspeak.modules.tips.activity.TipsActivity
import com.lolaspeak.lolaspeak.modules.tips.model.TipsSource
import com.lolaspeak.lolaspeak.modules.winbackoffer.activity.WinbackOfferActivity
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.model.Source
import java.lang.ref.WeakReference
class RecentRouter : RecentRouterInput {
    private var xi: ,
    fun RecentRouter(activity: WeakReference<RecentActivity>): public {
        activity = activity
    }
    fun close(): Unit {
        val recentActivity: RecentActivity = activity.get()
        if (recentActivity != null) {
        recentActivity.finish()
    }
    fun openEpisodeInfo(episodeId: Int): Unit {
        val recentActivity: RecentActivity = activity.get()
        if (recentActivity != null) {
        val intent: Intent = Intent(recentActivity, (Class<?>) EpisodeInfoActivity.class)
        intent.putExtra("EPISODE_ID_EXTRA", episodeId)
        intent.putExtra("ACTIVITY_SOURCE_EXTRA", Source.USER_RECENT)
        recentActivity.startActivity(intent)
    }
    fun openTip(tipId: Int, tipsSource: TipsSource): Unit {
        val recentActivity: RecentActivity = activity.get()
        if (recentActivity != null) {
        val intent: Intent = Intent(recentActivity, (Class<?>) TipsActivity.class)
        intent.putExtra("TIP_ID_EXTRA", tipId)
        intent.putExtra("ACTIVITY_SOURCE_EXTRA", Source.RECENT)
        intent.putExtra(TipsActivity.TIPS_SOURCE_EXTRA, tipsSource)
        recentActivity.startActivity(intent)
    }
    fun openPronunciation(packId: Int): Unit {
        val recentActivity: RecentActivity = activity.get()
        if (recentActivity != null) {
        val intent: Intent = Intent(recentActivity, (Class<?>) PronunciationActivity.class)
        intent.putExtra("PACK_ID_EXTRA", packId)
        intent.putExtra("ACTIVITY_SOURCE_EXTRA", Source.RECENT)
        recentActivity.startActivity(intent)
    }
    fun openPaywall(): Unit {
        val intent: Intent = Intent(activity.get(), (Class<?>) PaywallActivity.class)
        intent.putExtra("ACTIVITY_SOURCE_EXTRA", Source.RECENT)
        val recentActivity: RecentActivity = activity.get()
        if (recentActivity != null) {
        recentActivity.startActivity(intent)
    }
    fun openWinbackOffer(): Unit {
        val intent: Intent = Intent(activity.get(), (Class<?>) WinbackOfferActivity.class)
        intent.putExtra("ACTIVITY_SOURCE_EXTRA", Source.RECENT)
        intent.putExtra(WinbackOfferActivity.IS_FIRST_OFFER_EXTRA, false)
        val recentActivity: RecentActivity = activity.get()
        if (recentActivity != null) {
        recentActivity.startActivity(intent)
    }
}
