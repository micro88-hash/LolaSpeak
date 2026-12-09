package com.lolaspeak.lolaspeak.modules.watchlist.router

import android.content.Intent
import com.lolaspeak.lolaspeak.R
import com.lolaspeak.lolaspeak.components.LockedContentHint
import com.lolaspeak.lolaspeak.modules.paywall.activity.PaywallActivity
import com.lolaspeak.lolaspeak.modules.tips.activity.TipsActivity
import com.lolaspeak.lolaspeak.modules.tips.model.TipsSource
import com.lolaspeak.lolaspeak.modules.watchlist.activity.WatchListActivity
import com.lolaspeak.lolaspeak.modules.winbackoffer.activity.WinbackOfferActivity
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.model.Source
import java.lang.ref.WeakReference

class WatchListRouter(
    private val activity: WeakReference<WatchListActivity>
) : WatchListRouterInput {

    override fun close() {
        activity.get()?.finish()
    }

    override fun openPaywall() {
        val intent = Intent(activity.get(), PaywallActivity::class.java)
        intent.putExtra(PaywallActivity.ACTIVITY_SOURCE_EXTRA, Source.WATCH)
        activity.get()?.startActivity(intent)
    }

    override fun openWinbackOffer() {
        val intent = Intent(activity.get(), WinbackOfferActivity::class.java)
        intent.putExtra(WinbackOfferActivity.ACTIVITY_SOURCE_EXTRA, Source.WATCH)
        intent.putExtra(WinbackOfferActivity.IS_FIRST_OFFER_EXTRA, false)
        activity.get()?.startActivity(intent)
    }

    override fun openTipsActivity(tipId: Int) {
        val intent = Intent(activity.get(), TipsActivity::class.java)
        intent.putExtra(TipsActivity.TIP_ID_EXTRA, tipId)
        intent.putExtra(TipsActivity.ACTIVITY_SOURCE_EXTRA, Source.WATCH)
        intent.putExtra(TipsActivity.TIPS_SOURCE_EXTRA, TipsSource.WATCH_VIDEO)
        activity.get()?.startActivity(intent)
    }

    override fun openLockedGiftContentHint() {
        val watchListActivity = activity.get() ?: return
        LockedContentHint.newInstance(
            R.drawable.ic_gift_content_locked_glassy,
            R.string.screen_watch_modal_grow_your_streak
        ).show(watchListActivity.supportFragmentManager, LockedContentHint.TAG)
    }
}
