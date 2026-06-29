package com.lolaspeak.lolaspeak.modules.watchlist.presenter;

import com.lolaspeak.lolaspeak.modules.watch.model.WatchPackItem;
import kotlin.Metadata;

/* compiled from: WatchListPresenterInput.kt */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\b\u0010\u0004\u001a\u00020\u0003H&J\b\u0010\u0005\u001a\u00020\u0003H&J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\bH&J\u0010\u0010\t\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u000bH&J\u0010\u0010\f\u001a\u00020\u00032\u0006\u0010\r\u001a\u00020\u000eH&J\b\u0010\u000f\u001a\u00020\u0003H&¨\u0006\u0010À\u0006\u0003"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/watchlist/presenter/WatchListPresenterInput;", "", "close", "", "presentPaywall", "presentWinbackOffer", "presentVideoList", "watchPackItem", "Lcom/lolaspeak/lolaspeak/modules/watch/model/WatchPackItem;", "presentTipsActivity", "tipId", "", "presentLoaderState", "visible", "", "presentLockedGiftContentHint", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public interface WatchListPresenterInput {
    void close();

    void presentLoaderState(boolean visible);

    void presentLockedGiftContentHint();

    void presentPaywall();

    void presentTipsActivity(int tipId);

    void presentVideoList(WatchPackItem watchPackItem);

    void presentWinbackOffer();
}
