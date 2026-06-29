package com.lolaspeak.lolaspeak.modules.recent.presenter;

import com.lolaspeak.lolaspeak.modules.recent.model.RecentActivityItem;
import com.lolaspeak.lolaspeak.modules.tips.model.TipsSource;
import java.util.List;
import kotlin.Metadata;

/* compiled from: RecentPresenterInput.kt */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\b\u0010\u0004\u001a\u00020\u0003H&J\u0016\u0010\u0005\u001a\u00020\u00032\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007H&J\u0010\u0010\t\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u000bH&J\u0018\u0010\f\u001a\u00020\u00032\u0006\u0010\r\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\u000fH&J\u0010\u0010\u0010\u001a\u00020\u00032\u0006\u0010\u0011\u001a\u00020\u000bH&J\b\u0010\u0012\u001a\u00020\u0003H&J\b\u0010\u0013\u001a\u00020\u0003H&¨\u0006\u0014À\u0006\u0003"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/recent/presenter/RecentPresenterInput;", "", "close", "", "hideLoader", "presentRecentItems", "items", "", "Lcom/lolaspeak/lolaspeak/modules/recent/model/RecentActivityItem;", "presentEpisodeInfo", "episodeId", "", "presentTip", "tipId", "tipsSource", "Lcom/lolaspeak/lolaspeak/modules/tips/model/TipsSource;", "presentPronunciation", "packId", "presentPaywall", "presentWinbackOffer", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public interface RecentPresenterInput {
    void close();

    void hideLoader();

    void presentEpisodeInfo(int episodeId);

    void presentPaywall();

    void presentPronunciation(int packId);

    void presentRecentItems(List<RecentActivityItem> items);

    void presentTip(int tipId, TipsSource tipsSource);

    void presentWinbackOffer();
}
