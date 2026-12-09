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

class RecentRouter(
    private val activity: WeakReference<RecentActivity>
) : RecentRouterInput {

    override fun close() {
        activity.get()?.finish()
    }

    override fun openEpisodeInfo(episodeId: Int) {
        val recentActivity = activity.get() ?: return
        val intent = Intent(recentActivity, EpisodeInfoActivity::class.java)
        intent.putExtra(EpisodeInfoActivity.EPISODE_ID_EXTRA, episodeId)
        intent.putExtra(EpisodeInfoActivity.ACTIVITY_SOURCE_EXTRA, Source.USER_RECENT)
        recentActivity.startActivity(intent)
    }

    override fun openTip(tipId: Int, tipsSource: TipsSource) {
        val recentActivity = activity.get() ?: return
        val intent = Intent(recentActivity, TipsActivity::class.java)
        intent.putExtra(TipsActivity.TIP_ID_EXTRA, tipId)
        intent.putExtra(TipsActivity.ACTIVITY_SOURCE_EXTRA, Source.RECENT)
        intent.putExtra(TipsActivity.TIPS_SOURCE_EXTRA, tipsSource)
        recentActivity.startActivity(intent)
    }

    override fun openPronunciation(packId: Int) {
        val recentActivity = activity.get() ?: return
        val intent = Intent(recentActivity, PronunciationActivity::class.java)
        intent.putExtra(PronunciationActivity.PACK_ID_EXTRA, packId)
        intent.putExtra(PronunciationActivity.ACTIVITY_SOURCE_EXTRA, Source.RECENT)
        recentActivity.startActivity(intent)
    }

    override fun openPaywall() {
        val recentActivity = activity.get() ?: return
        val intent = Intent(recentActivity, PaywallActivity::class.java)
        intent.putExtra(PaywallActivity.ACTIVITY_SOURCE_EXTRA, Source.RECENT)
        recentActivity.startActivity(intent)
    }

    override fun openWinbackOffer() {
        val recentActivity = activity.get() ?: return
        val intent = Intent(recentActivity, WinbackOfferActivity::class.java)
        intent.putExtra(WinbackOfferActivity.ACTIVITY_SOURCE_EXTRA, Source.RECENT)
        intent.putExtra(WinbackOfferActivity.IS_FIRST_OFFER_EXTRA, false)
        recentActivity.startActivity(intent)
    }
}
