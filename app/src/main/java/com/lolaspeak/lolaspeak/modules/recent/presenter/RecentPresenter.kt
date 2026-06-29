package com.lolaspeak.lolaspeak.modules.recent.presenter;

import com.lolaspeak.lolaspeak.modules.recent.activity.RecentActivityInput;
import com.lolaspeak.lolaspeak.modules.recent.model.RecentActivityItem;
import com.lolaspeak.lolaspeak.modules.tips.model.TipsSource;
import java.lang.ref.WeakReference;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: RecentPresenter.kt */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\b\u0010\u0007\u001a\u00020\bH\u0016J\b\u0010\t\u001a\u00020\bH\u0016J\u0016\u0010\n\u001a\u00020\b2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\fH\u0016J\u0018\u0010\u000e\u001a\u00020\b2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0012H\u0016J\u0010\u0010\u0013\u001a\u00020\b2\u0006\u0010\u0014\u001a\u00020\u0010H\u0016J\b\u0010\u0015\u001a\u00020\bH\u0016J\b\u0010\u0016\u001a\u00020\bH\u0016J\u0010\u0010\u0017\u001a\u00020\b2\u0006\u0010\u0018\u001a\u00020\u0010H\u0016R\u0014\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0019"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/recent/presenter/RecentPresenter;", "Lcom/lolaspeak/lolaspeak/modules/recent/presenter/RecentPresenterInput;", "activity", "Ljava/lang/ref/WeakReference;", "Lcom/lolaspeak/lolaspeak/modules/recent/activity/RecentActivityInput;", "<init>", "(Ljava/lang/ref/WeakReference;)V", "close", "", "hideLoader", "presentRecentItems", "items", "", "Lcom/lolaspeak/lolaspeak/modules/recent/model/RecentActivityItem;", "presentTip", "tipId", "", "tipsSource", "Lcom/lolaspeak/lolaspeak/modules/tips/model/TipsSource;", "presentPronunciation", "packId", "presentPaywall", "presentWinbackOffer", "presentEpisodeInfo", "episodeId", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class RecentPresenter implements RecentPresenterInput {
    private final WeakReference<RecentActivityInput> activity;

    public RecentPresenter(WeakReference<RecentActivityInput> activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.activity = activity;
    }

    @Override // com.lolaspeak.lolaspeak.modules.recent.presenter.RecentPresenterInput
    public void close() {
        RecentActivityInput recentActivityInput = this.activity.get();
        if (recentActivityInput != null) {
            recentActivityInput.close();
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.recent.presenter.RecentPresenterInput
    public void hideLoader() {
        RecentActivityInput recentActivityInput = this.activity.get();
        if (recentActivityInput != null) {
            recentActivityInput.hideLoader();
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.recent.presenter.RecentPresenterInput
    public void presentRecentItems(List<RecentActivityItem> items) {
        Intrinsics.checkNotNullParameter(items, "items");
        RecentActivityInput recentActivityInput = this.activity.get();
        if (recentActivityInput != null) {
            recentActivityInput.displayRecentItems(items);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.recent.presenter.RecentPresenterInput
    public void presentTip(int tipId, TipsSource tipsSource) {
        Intrinsics.checkNotNullParameter(tipsSource, "tipsSource");
        RecentActivityInput recentActivityInput = this.activity.get();
        if (recentActivityInput != null) {
            recentActivityInput.displayTip(tipId, tipsSource);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.recent.presenter.RecentPresenterInput
    public void presentPronunciation(int packId) {
        RecentActivityInput recentActivityInput = this.activity.get();
        if (recentActivityInput != null) {
            recentActivityInput.displayPronunciation(packId);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.recent.presenter.RecentPresenterInput
    public void presentPaywall() {
        RecentActivityInput recentActivityInput = this.activity.get();
        if (recentActivityInput != null) {
            recentActivityInput.displayPaywall();
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.recent.presenter.RecentPresenterInput
    public void presentWinbackOffer() {
        RecentActivityInput recentActivityInput = this.activity.get();
        if (recentActivityInput != null) {
            recentActivityInput.displayWinbackOffer();
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.recent.presenter.RecentPresenterInput
    public void presentEpisodeInfo(int episodeId) {
        RecentActivityInput recentActivityInput = this.activity.get();
        if (recentActivityInput != null) {
            recentActivityInput.displayEpisodeInfo(episodeId);
        }
    }
}
