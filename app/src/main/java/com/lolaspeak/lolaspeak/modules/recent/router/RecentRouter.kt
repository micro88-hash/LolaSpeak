package com.lolaspeak.lolaspeak.modules.recent.router;

import android.content.Intent;
import com.lolaspeak.lolaspeak.modules.episodeinfo.activity.EpisodeInfoActivity;
import com.lolaspeak.lolaspeak.modules.paywall.activity.PaywallActivity;
import com.lolaspeak.lolaspeak.modules.pronunciation.activity.PronunciationActivity;
import com.lolaspeak.lolaspeak.modules.recent.activity.RecentActivity;
import com.lolaspeak.lolaspeak.modules.tips.activity.TipsActivity;
import com.lolaspeak.lolaspeak.modules.tips.model.TipsSource;
import com.lolaspeak.lolaspeak.modules.winbackoffer.activity.WinbackOfferActivity;
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.model.Source;
import java.lang.ref.WeakReference;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: RecentRouter.kt */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\b\u0010\u0007\u001a\u00020\bH\u0016J\u0010\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\u000bH\u0016J\u0018\u0010\f\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\u000fH\u0016J\u0010\u0010\u0010\u001a\u00020\b2\u0006\u0010\u0011\u001a\u00020\u000bH\u0016J\b\u0010\u0012\u001a\u00020\bH\u0016J\b\u0010\u0013\u001a\u00020\bH\u0016R\u0014\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0014"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/recent/router/RecentRouter;", "Lcom/lolaspeak/lolaspeak/modules/recent/router/RecentRouterInput;", "activity", "Ljava/lang/ref/WeakReference;", "Lcom/lolaspeak/lolaspeak/modules/recent/activity/RecentActivity;", "<init>", "(Ljava/lang/ref/WeakReference;)V", "close", "", "openEpisodeInfo", "episodeId", "", "openTip", "tipId", "tipsSource", "Lcom/lolaspeak/lolaspeak/modules/tips/model/TipsSource;", "openPronunciation", "packId", "openPaywall", "openWinbackOffer", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class RecentRouter implements RecentRouterInput {
    private final WeakReference<RecentActivity> activity;

    public RecentRouter(WeakReference<RecentActivity> activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.activity = activity;
    }

    @Override // com.lolaspeak.lolaspeak.modules.recent.router.RecentRouterInput
    public void close() {
        RecentActivity recentActivity = this.activity.get();
        if (recentActivity != null) {
            recentActivity.finish();
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.recent.router.RecentRouterInput
    public void openEpisodeInfo(int episodeId) {
        RecentActivity recentActivity = this.activity.get();
        if (recentActivity != null) {
            Intent intent = new Intent(recentActivity, (Class<?>) EpisodeInfoActivity.class);
            intent.putExtra("EPISODE_ID_EXTRA", episodeId);
            intent.putExtra("ACTIVITY_SOURCE_EXTRA", Source.USER_RECENT);
            recentActivity.startActivity(intent);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.recent.router.RecentRouterInput
    public void openTip(int tipId, TipsSource tipsSource) {
        Intrinsics.checkNotNullParameter(tipsSource, "tipsSource");
        RecentActivity recentActivity = this.activity.get();
        if (recentActivity != null) {
            Intent intent = new Intent(recentActivity, (Class<?>) TipsActivity.class);
            intent.putExtra("TIP_ID_EXTRA", tipId);
            intent.putExtra("ACTIVITY_SOURCE_EXTRA", Source.RECENT);
            intent.putExtra(TipsActivity.TIPS_SOURCE_EXTRA, tipsSource);
            recentActivity.startActivity(intent);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.recent.router.RecentRouterInput
    public void openPronunciation(int packId) {
        RecentActivity recentActivity = this.activity.get();
        if (recentActivity != null) {
            Intent intent = new Intent(recentActivity, (Class<?>) PronunciationActivity.class);
            intent.putExtra("PACK_ID_EXTRA", packId);
            intent.putExtra("ACTIVITY_SOURCE_EXTRA", Source.RECENT);
            recentActivity.startActivity(intent);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.recent.router.RecentRouterInput
    public void openPaywall() {
        Intent intent = new Intent(this.activity.get(), (Class<?>) PaywallActivity.class);
        intent.putExtra("ACTIVITY_SOURCE_EXTRA", Source.RECENT);
        RecentActivity recentActivity = this.activity.get();
        if (recentActivity != null) {
            recentActivity.startActivity(intent);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.recent.router.RecentRouterInput
    public void openWinbackOffer() {
        Intent intent = new Intent(this.activity.get(), (Class<?>) WinbackOfferActivity.class);
        intent.putExtra("ACTIVITY_SOURCE_EXTRA", Source.RECENT);
        intent.putExtra(WinbackOfferActivity.IS_FIRST_OFFER_EXTRA, false);
        RecentActivity recentActivity = this.activity.get();
        if (recentActivity != null) {
            recentActivity.startActivity(intent);
        }
    }
}
