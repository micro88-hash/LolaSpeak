package com.lolaspeak.lolaspeak.modules.watch.interactor;

import com.lolaspeak.lolaspeak.modules.watch.model.WatchPackItemVideo;
import com.lolaspeak.lolaspeak.networking.model.watchpacks.RecommendedWatchVideo;
import com.lolaspeak.lolaspeak.networking.model.youtubevideo.YoutubeVideo;
import kotlin.Metadata;

/* compiled from: WatchInteractorInput.kt */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\b\u0010\u0004\u001a\u00020\u0003H&J\u0010\u0010\u0005\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0007H&J\u0018\u0010\b\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fH&J\u0010\u0010\r\u001a\u00020\u00032\u0006\u0010\u000e\u001a\u00020\u000fH&J\b\u0010\u0010\u001a\u00020\u0003H&J\b\u0010\u0011\u001a\u00020\u0003H&J\b\u0010\u0012\u001a\u00020\u0003H&J\u0010\u0010\u0013\u001a\u00020\u00032\u0006\u0010\u0014\u001a\u00020\u0015H&J\b\u0010\u0016\u001a\u00020\u0003H&J\b\u0010\u0017\u001a\u00020\u0003H&J\b\u0010\u0018\u001a\u00020\u0003H&¨\u0006\u0019À\u0006\u0003"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/watch/interactor/WatchInteractorInput;", "", "initialize", "", "onResume", "requestWatchVideo", "watchPackItemVideo", "Lcom/lolaspeak/lolaspeak/modules/watch/model/WatchPackItemVideo;", "requestWatchPack", "watchPackId", "", "watchPackName", "", "requestYoutubeVideo", "youtubeVideo", "Lcom/lolaspeak/lolaspeak/networking/model/youtubevideo/YoutubeVideo;", "requestYoutubePack", "requestRecent", "requestInbox", "requestRecommendedVideo", "video", "Lcom/lolaspeak/lolaspeak/networking/model/watchpacks/RecommendedWatchVideo;", "requestProfile", "requestPaywallFromBadge", "requestGiftPurchaseScreen", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public interface WatchInteractorInput {
    void initialize();

    void onResume();

    void requestGiftPurchaseScreen();

    void requestInbox();

    void requestPaywallFromBadge();

    void requestProfile();

    void requestRecent();

    void requestRecommendedVideo(RecommendedWatchVideo video);

    void requestWatchPack(int watchPackId, String watchPackName);

    void requestWatchVideo(WatchPackItemVideo watchPackItemVideo);

    void requestYoutubePack();

    void requestYoutubeVideo(YoutubeVideo youtubeVideo);
}
