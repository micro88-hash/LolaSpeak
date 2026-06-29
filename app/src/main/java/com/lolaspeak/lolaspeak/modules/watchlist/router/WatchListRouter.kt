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
class WatchListRouter : WatchListRouterInput {
    private var xi: ,
    fun WatchListRouter(activity: WeakReference<WatchListActivity>): public {
        activity = activity
    }
    fun close(): Unit {
        val watchListActivity: WatchListActivity = activity.get()
        if (watchListActivity != null) {
        watchListActivity.finish()
    }
    fun openPaywall(): Unit {
        val intent: Intent = Intent(activity.get(), (Class<?>) PaywallActivity.class)
        intent.putExtra("ACTIVITY_SOURCE_EXTRA", Source.WATCH)
        val watchListActivity: WatchListActivity = activity.get()
        if (watchListActivity != null) {
        watchListActivity.startActivity(intent)
    }
    fun openWinbackOffer(): Unit {
        val intent: Intent = Intent(activity.get(), (Class<?>) WinbackOfferActivity.class)
        intent.putExtra("ACTIVITY_SOURCE_EXTRA", Source.WATCH)
        intent.putExtra(WinbackOfferActivity.IS_FIRST_OFFER_EXTRA, false)
        val watchListActivity: WatchListActivity = activity.get()
        if (watchListActivity != null) {
        watchListActivity.startActivity(intent)
    }
    fun openTipsActivity(tipId: Int): Unit {
        val intent: Intent = Intent(activity.get(), (Class<?>) TipsActivity.class)
        intent.putExtra("TIP_ID_EXTRA", tipId)
        intent.putExtra("ACTIVITY_SOURCE_EXTRA", Source.WATCH)
        intent.putExtra(TipsActivity.TIPS_SOURCE_EXTRA, TipsSource.WATCH_VIDEO)
        val watchListActivity: WatchListActivity = activity.get()
        if (watchListActivity != null) {
        watchListActivity.startActivity(intent)
    }
    fun openLockedGiftContentHint(): Unit {
        val watchListActivity: WatchListActivity = activity.get()
        if (watchListActivity != null) {
        LockedContentHint.Companion.newInstance$default(LockedContentHint.INSTANCE, R.drawable.ic_gift_content_locked_glassy, R.string.screen_watch_modal_grow_your_streak, 0, 4, null).show(watchListActivity.getSupportFragmentManager(), LockedContentHint.TAG)
    }
}
