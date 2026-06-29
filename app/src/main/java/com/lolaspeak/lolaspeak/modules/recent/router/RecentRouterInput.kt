package com.lolaspeak.lolaspeak.modules.recent.router;

import com.lolaspeak.lolaspeak.modules.tips.model.TipsSource;
import kotlin.Metadata;

/* compiled from: RecentRouterInput.kt */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\u0010\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0006H&J\u0018\u0010\u0007\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\nH&J\u0010\u0010\u000b\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\u0006H&J\b\u0010\r\u001a\u00020\u0003H&J\b\u0010\u000e\u001a\u00020\u0003H&¨\u0006\u000fÀ\u0006\u0003"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/recent/router/RecentRouterInput;", "", "close", "", "openEpisodeInfo", "episodeId", "", "openTip", "tipId", "tipsSource", "Lcom/lolaspeak/lolaspeak/modules/tips/model/TipsSource;", "openPronunciation", "packId", "openPaywall", "openWinbackOffer", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public interface RecentRouterInput {
    void close();

    void openEpisodeInfo(int episodeId);

    void openPaywall();

    void openPronunciation(int packId);

    void openTip(int tipId, TipsSource tipsSource);

    void openWinbackOffer();
}
