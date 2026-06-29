package com.lolaspeak.lolaspeak.modules.watchlist.router;

import android.content.Intent;
import com.lolaspeak.lolaspeak.R;
import com.lolaspeak.lolaspeak.components.LockedContentHint;
import com.lolaspeak.lolaspeak.modules.paywall.activity.PaywallActivity;
import com.lolaspeak.lolaspeak.modules.tips.activity.TipsActivity;
import com.lolaspeak.lolaspeak.modules.tips.model.TipsSource;
import com.lolaspeak.lolaspeak.modules.watchlist.activity.WatchListActivity;
import com.lolaspeak.lolaspeak.modules.winbackoffer.activity.WinbackOfferActivity;
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.model.Source;
import java.lang.ref.WeakReference;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: WatchListRouter.kt */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\b\u0010\u0007\u001a\u00020\bH\u0016J\b\u0010\t\u001a\u00020\bH\u0016J\b\u0010\n\u001a\u00020\bH\u0016J\u0010\u0010\u000b\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\rH\u0016J\b\u0010\u000e\u001a\u00020\bH\u0016R\u0014\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/watchlist/router/WatchListRouter;", "Lcom/lolaspeak/lolaspeak/modules/watchlist/router/WatchListRouterInput;", "activity", "Ljava/lang/ref/WeakReference;", "Lcom/lolaspeak/lolaspeak/modules/watchlist/activity/WatchListActivity;", "<init>", "(Ljava/lang/ref/WeakReference;)V", "close", "", "openPaywall", "openWinbackOffer", "openTipsActivity", "tipId", "", "openLockedGiftContentHint", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class WatchListRouter implements WatchListRouterInput {
    private final WeakReference<WatchListActivity> activity;

    public WatchListRouter(WeakReference<WatchListActivity> activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.activity = activity;
    }

    @Override // com.lolaspeak.lolaspeak.modules.watchlist.router.WatchListRouterInput
    public void close() {
        WatchListActivity watchListActivity = this.activity.get();
        if (watchListActivity != null) {
            watchListActivity.finish();
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.watchlist.router.WatchListRouterInput
    public void openPaywall() {
        Intent intent = new Intent(this.activity.get(), (Class<?>) PaywallActivity.class);
        intent.putExtra("ACTIVITY_SOURCE_EXTRA", Source.WATCH);
        WatchListActivity watchListActivity = this.activity.get();
        if (watchListActivity != null) {
            watchListActivity.startActivity(intent);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.watchlist.router.WatchListRouterInput
    public void openWinbackOffer() {
        Intent intent = new Intent(this.activity.get(), (Class<?>) WinbackOfferActivity.class);
        intent.putExtra("ACTIVITY_SOURCE_EXTRA", Source.WATCH);
        intent.putExtra(WinbackOfferActivity.IS_FIRST_OFFER_EXTRA, false);
        WatchListActivity watchListActivity = this.activity.get();
        if (watchListActivity != null) {
            watchListActivity.startActivity(intent);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.watchlist.router.WatchListRouterInput
    public void openTipsActivity(int tipId) {
        Intent intent = new Intent(this.activity.get(), (Class<?>) TipsActivity.class);
        intent.putExtra("TIP_ID_EXTRA", tipId);
        intent.putExtra("ACTIVITY_SOURCE_EXTRA", Source.WATCH);
        intent.putExtra(TipsActivity.TIPS_SOURCE_EXTRA, TipsSource.WATCH_VIDEO);
        WatchListActivity watchListActivity = this.activity.get();
        if (watchListActivity != null) {
            watchListActivity.startActivity(intent);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.watchlist.router.WatchListRouterInput
    public void openLockedGiftContentHint() {
        WatchListActivity watchListActivity = this.activity.get();
        if (watchListActivity != null) {
            LockedContentHint.Companion.newInstance$default(LockedContentHint.INSTANCE, R.drawable.ic_gift_content_locked_glassy, R.string.screen_watch_modal_grow_your_streak, 0, 4, null).show(watchListActivity.getSupportFragmentManager(), LockedContentHint.TAG);
        }
    }
}
