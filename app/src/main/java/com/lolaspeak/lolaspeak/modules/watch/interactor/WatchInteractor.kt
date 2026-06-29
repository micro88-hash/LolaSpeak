package com.lolaspeak.lolaspeak.modules.watch.interactor;

import com.danikula.videocache.HttpProxyCacheServer;
import com.lolaspeak.lolaspeak.modules.leaderboard.networking.LeaderboardNetworkingInput;
import com.lolaspeak.lolaspeak.modules.profile.networking.ProfileNetworkingInput;
import com.lolaspeak.lolaspeak.modules.watch.model.WatchPackItemType;
import com.lolaspeak.lolaspeak.modules.watch.model.WatchPackItemVideo;
import com.lolaspeak.lolaspeak.modules.watch.networking.WatchNetworkingInput;
import com.lolaspeak.lolaspeak.modules.watch.presenter.WatchPresenterInput;
import com.lolaspeak.lolaspeak.networking.model.watchpacks.RecommendedWatchVideo;
import com.lolaspeak.lolaspeak.networking.model.youtubevideo.YoutubeVideo;
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.MixpanelAnalyticsInput;
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.model.Source;
import com.lolaspeak.lolaspeak.services.leaderboard.LeaderboardMyXpServiceInput;
import com.lolaspeak.lolaspeak.services.localstorage.LocalStorageInput;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* compiled from: WatchInteractor.kt */
@Metadata(d1 = {"\u0000\u0082\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u00012\u00020\u0002BG\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\u0006\u0010\r\u001a\u00020\u000e\u0012\u0006\u0010\u000f\u001a\u00020\u0010\u0012\u0006\u0010\u0011\u001a\u00020\u0012¢\u0006\u0004\b\u0013\u0010\u0014J\b\u0010\u0019\u001a\u00020\u001aH\u0016J\b\u0010\u001b\u001a\u00020\u001aH\u0002J\b\u0010\u001c\u001a\u00020\u001aH\u0002J\b\u0010\u001d\u001a\u00020\u001aH\u0016J\b\u0010\u001e\u001a\u00020\u001aH\u0016J\u0010\u0010\u001f\u001a\u00020\u001a2\u0006\u0010 \u001a\u00020!H\u0016J\b\u0010\"\u001a\u00020\u001aH\u0016J\b\u0010#\u001a\u00020\u001aH\u0016J\b\u0010$\u001a\u00020\u001aH\u0016J\u0010\u0010%\u001a\u00020\u001a2\u0006\u0010&\u001a\u00020'H\u0016J\u0018\u0010(\u001a\u00020\u001a2\u0006\u0010)\u001a\u00020*2\u0006\u0010+\u001a\u00020,H\u0016J\u0010\u0010-\u001a\u00020\u001a2\u0006\u0010.\u001a\u00020/H\u0016J\b\u00100\u001a\u00020\u001aH\u0016J\b\u00101\u001a\u00020\u001aH\u0016R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0015\u001a\u0004\u0018\u00010\u0016X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0018X\u0082\u000e¢\u0006\u0002\n\u0000R\u0012\u00102\u001a\u000203X\u0096\u0005¢\u0006\u0006\u001a\u0004\b4\u00105¨\u00066"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/watch/interactor/WatchInteractor;", "Lcom/lolaspeak/lolaspeak/modules/watch/interactor/WatchInteractorInput;", "Lkotlinx/coroutines/CoroutineScope;", "presenter", "Lcom/lolaspeak/lolaspeak/modules/watch/presenter/WatchPresenterInput;", "localStorage", "Lcom/lolaspeak/lolaspeak/services/localstorage/LocalStorageInput;", "proxy", "Lcom/danikula/videocache/HttpProxyCacheServer;", "watchNetworking", "Lcom/lolaspeak/lolaspeak/modules/watch/networking/WatchNetworkingInput;", "profileNetworking", "Lcom/lolaspeak/lolaspeak/modules/profile/networking/ProfileNetworkingInput;", "leaderboardNetworking", "Lcom/lolaspeak/lolaspeak/modules/leaderboard/networking/LeaderboardNetworkingInput;", "leaderboardMyXpService", "Lcom/lolaspeak/lolaspeak/services/leaderboard/LeaderboardMyXpServiceInput;", "mixpanelAnalytics", "Lcom/lolaspeak/lolaspeak/services/analytics/mixpanel/MixpanelAnalyticsInput;", "<init>", "(Lcom/lolaspeak/lolaspeak/modules/watch/presenter/WatchPresenterInput;Lcom/lolaspeak/lolaspeak/services/localstorage/LocalStorageInput;Lcom/danikula/videocache/HttpProxyCacheServer;Lcom/lolaspeak/lolaspeak/modules/watch/networking/WatchNetworkingInput;Lcom/lolaspeak/lolaspeak/modules/profile/networking/ProfileNetworkingInput;Lcom/lolaspeak/lolaspeak/modules/leaderboard/networking/LeaderboardNetworkingInput;Lcom/lolaspeak/lolaspeak/services/leaderboard/LeaderboardMyXpServiceInput;Lcom/lolaspeak/lolaspeak/services/analytics/mixpanel/MixpanelAnalyticsInput;)V", "initializationJob", "Lkotlinx/coroutines/Job;", "isInitialized", "", "onResume", "", "checkXpChange", "checkNewAchievements", "initialize", "requestInbox", "requestRecommendedVideo", "video", "Lcom/lolaspeak/lolaspeak/networking/model/watchpacks/RecommendedWatchVideo;", "requestProfile", "requestPaywallFromBadge", "requestGiftPurchaseScreen", "requestWatchVideo", "watchPackItemVideo", "Lcom/lolaspeak/lolaspeak/modules/watch/model/WatchPackItemVideo;", "requestWatchPack", "watchPackId", "", "watchPackName", "", "requestYoutubeVideo", "youtubeVideo", "Lcom/lolaspeak/lolaspeak/networking/model/youtubevideo/YoutubeVideo;", "requestYoutubePack", "requestRecent", "coroutineContext", "Lkotlin/coroutines/CoroutineContext;", "getCoroutineContext", "()Lkotlin/coroutines/CoroutineContext;", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class WatchInteractor implements WatchInteractorInput, CoroutineScope {
    private final /* synthetic */ CoroutineScope $$delegate_0;
    private Job initializationJob;
    private boolean isInitialized;
    private final LeaderboardMyXpServiceInput leaderboardMyXpService;
    private final LeaderboardNetworkingInput leaderboardNetworking;
    private final LocalStorageInput localStorage;
    private final MixpanelAnalyticsInput mixpanelAnalytics;
    private final WatchPresenterInput presenter;
    private final ProfileNetworkingInput profileNetworking;
    private final HttpProxyCacheServer proxy;
    private final WatchNetworkingInput watchNetworking;

    @Override // kotlinx.coroutines.CoroutineScope
    public CoroutineContext getCoroutineContext() {
        return this.$$delegate_0.getCoroutineContext();
    }

    public WatchInteractor(WatchPresenterInput presenter, LocalStorageInput localStorage, HttpProxyCacheServer proxy, WatchNetworkingInput watchNetworking, ProfileNetworkingInput profileNetworking, LeaderboardNetworkingInput leaderboardNetworking, LeaderboardMyXpServiceInput leaderboardMyXpService, MixpanelAnalyticsInput mixpanelAnalytics) {
        Intrinsics.checkNotNullParameter(presenter, "presenter");
        Intrinsics.checkNotNullParameter(localStorage, "localStorage");
        Intrinsics.checkNotNullParameter(proxy, "proxy");
        Intrinsics.checkNotNullParameter(watchNetworking, "watchNetworking");
        Intrinsics.checkNotNullParameter(profileNetworking, "profileNetworking");
        Intrinsics.checkNotNullParameter(leaderboardNetworking, "leaderboardNetworking");
        Intrinsics.checkNotNullParameter(leaderboardMyXpService, "leaderboardMyXpService");
        Intrinsics.checkNotNullParameter(mixpanelAnalytics, "mixpanelAnalytics");
        this.$$delegate_0 = CoroutineScopeKt.MainScope();
        this.presenter = presenter;
        this.localStorage = localStorage;
        this.proxy = proxy;
        this.watchNetworking = watchNetworking;
        this.profileNetworking = profileNetworking;
        this.leaderboardNetworking = leaderboardNetworking;
        this.leaderboardMyXpService = leaderboardMyXpService;
        this.mixpanelAnalytics = mixpanelAnalytics;
    }

    @Override // com.lolaspeak.lolaspeak.modules.watch.interactor.WatchInteractorInput
    public void onResume() {
        this.mixpanelAnalytics.WATCH_TAB_OPENED();
        initialize();
        checkXpChange();
        checkNewAchievements();
    }

    private final void checkXpChange() {
        BuildersKt.launch(this, Dispatchers.getIO(), null, new WatchInteractor$checkXpChange$1(this, null), 2, null);
    }

    private final void checkNewAchievements() {
        BuildersKt.launch(this, Dispatchers.getIO(), null, new WatchInteractor$checkNewAchievements$1(this, null), 2, null);
    }

    @Override // com.lolaspeak.lolaspeak.modules.watch.interactor.WatchInteractorInput
    public void initialize() {
        Job launch$default;
        if (!this.isInitialized) {
            this.presenter.presentLoaderState(true);
        }
        Job job = this.initializationJob;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        launch$default = BuildersKt.launch(this, Dispatchers.getIO(), null, new WatchInteractor$initialize$1(this, null), 2, null);
        this.initializationJob = launch$default;
    }

    @Override // com.lolaspeak.lolaspeak.modules.watch.interactor.WatchInteractorInput
    public void requestInbox() {
        this.presenter.presentInbox();
    }

    @Override // com.lolaspeak.lolaspeak.modules.watch.interactor.WatchInteractorInput
    public void requestRecommendedVideo(RecommendedWatchVideo video) {
        Intrinsics.checkNotNullParameter(video, "video");
        if (video.getAvailable()) {
            this.presenter.presentWatchVideo(video.getId());
        } else {
            this.presenter.presentPaywall(Source.WATCH);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.watch.interactor.WatchInteractorInput
    public void requestProfile() {
        this.presenter.presentProfile();
    }

    @Override // com.lolaspeak.lolaspeak.modules.watch.interactor.WatchInteractorInput
    public void requestPaywallFromBadge() {
        this.presenter.presentPaywall(Source.PAYWALL_BADGE);
    }

    @Override // com.lolaspeak.lolaspeak.modules.watch.interactor.WatchInteractorInput
    public void requestGiftPurchaseScreen() {
        this.presenter.presentGiftPurchaseScreen();
    }

    @Override // com.lolaspeak.lolaspeak.modules.watch.interactor.WatchInteractorInput
    public void requestWatchVideo(WatchPackItemVideo watchPackItemVideo) {
        Intrinsics.checkNotNullParameter(watchPackItemVideo, "watchPackItemVideo");
        if (watchPackItemVideo.isAvailable()) {
            this.presenter.presentWatchVideo(watchPackItemVideo.getTipId());
        } else if (watchPackItemVideo.getType() == WatchPackItemType.GIFTS) {
            this.presenter.presentLockedGiftContentHint();
        } else {
            this.presenter.presentPaywall(Source.WATCH);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.watch.interactor.WatchInteractorInput
    public void requestWatchPack(int watchPackId, String watchPackName) {
        Intrinsics.checkNotNullParameter(watchPackName, "watchPackName");
        this.mixpanelAnalytics.WATCH_PACK_OPENED(watchPackName);
        this.presenter.presentWatchPack(watchPackId);
    }

    @Override // com.lolaspeak.lolaspeak.modules.watch.interactor.WatchInteractorInput
    public void requestYoutubeVideo(YoutubeVideo youtubeVideo) {
        Intrinsics.checkNotNullParameter(youtubeVideo, "youtubeVideo");
        this.presenter.presentYoutubeVideo(youtubeVideo);
    }

    @Override // com.lolaspeak.lolaspeak.modules.watch.interactor.WatchInteractorInput
    public void requestYoutubePack() {
        this.presenter.presentYoutubePack();
    }

    @Override // com.lolaspeak.lolaspeak.modules.watch.interactor.WatchInteractorInput
    public void requestRecent() {
        this.presenter.presentRecent();
    }
}
