package com.lolaspeak.lolaspeak.modules.watchlist.presenter;

import com.lolaspeak.lolaspeak.modules.watch.model.WatchPackItem;
import com.lolaspeak.lolaspeak.modules.watchlist.activity.WatchListActivityInput;
import java.lang.ref.WeakReference;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: WatchListPresenter.kt */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\b\u0010\u0007\u001a\u00020\bH\u0016J\b\u0010\t\u001a\u00020\bH\u0016J\b\u0010\n\u001a\u00020\bH\u0016J\u0010\u0010\u000b\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\rH\u0016J\b\u0010\u000e\u001a\u00020\bH\u0016J\u0010\u0010\u000f\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\u0011H\u0016J\u0010\u0010\u0012\u001a\u00020\b2\u0006\u0010\u0013\u001a\u00020\u0014H\u0016R\u0014\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0015"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/watchlist/presenter/WatchListPresenter;", "Lcom/lolaspeak/lolaspeak/modules/watchlist/presenter/WatchListPresenterInput;", "activity", "Ljava/lang/ref/WeakReference;", "Lcom/lolaspeak/lolaspeak/modules/watchlist/activity/WatchListActivityInput;", "<init>", "(Ljava/lang/ref/WeakReference;)V", "close", "", "presentPaywall", "presentWinbackOffer", "presentLoaderState", "visible", "", "presentLockedGiftContentHint", "presentVideoList", "watchPackItem", "Lcom/lolaspeak/lolaspeak/modules/watch/model/WatchPackItem;", "presentTipsActivity", "tipId", "", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class WatchListPresenter implements WatchListPresenterInput {
    private final WeakReference<WatchListActivityInput> activity;

    public WatchListPresenter(WeakReference<WatchListActivityInput> activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.activity = activity;
    }

    @Override // com.lolaspeak.lolaspeak.modules.watchlist.presenter.WatchListPresenterInput
    public void close() {
        WatchListActivityInput watchListActivityInput = this.activity.get();
        if (watchListActivityInput != null) {
            watchListActivityInput.close();
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.watchlist.presenter.WatchListPresenterInput
    public void presentPaywall() {
        WatchListActivityInput watchListActivityInput = this.activity.get();
        if (watchListActivityInput != null) {
            watchListActivityInput.displayPaywall();
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.watchlist.presenter.WatchListPresenterInput
    public void presentWinbackOffer() {
        WatchListActivityInput watchListActivityInput = this.activity.get();
        if (watchListActivityInput != null) {
            watchListActivityInput.displayWinbackOffer();
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.watchlist.presenter.WatchListPresenterInput
    public void presentLoaderState(boolean visible) {
        WatchListActivityInput watchListActivityInput = this.activity.get();
        if (watchListActivityInput != null) {
            watchListActivityInput.displayLoaderState(visible);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.watchlist.presenter.WatchListPresenterInput
    public void presentLockedGiftContentHint() {
        WatchListActivityInput watchListActivityInput = this.activity.get();
        if (watchListActivityInput != null) {
            watchListActivityInput.displayLockedGiftContentHint();
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.watchlist.presenter.WatchListPresenterInput
    public void presentVideoList(WatchPackItem watchPackItem) {
        Intrinsics.checkNotNullParameter(watchPackItem, "watchPackItem");
        WatchListActivityInput watchListActivityInput = this.activity.get();
        if (watchListActivityInput != null) {
            watchListActivityInput.displayVideoList(watchPackItem);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.watchlist.presenter.WatchListPresenterInput
    public void presentTipsActivity(int tipId) {
        WatchListActivityInput watchListActivityInput = this.activity.get();
        if (watchListActivityInput != null) {
            watchListActivityInput.displayTipsActivity(tipId);
        }
    }
}
