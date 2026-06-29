package com.lolaspeak.lolaspeak.modules.watchlist.interactor;

import com.lolaspeak.lolaspeak.modules.paywall.model.PaywallType;
import com.lolaspeak.lolaspeak.modules.watch.model.WatchPackItemType;
import com.lolaspeak.lolaspeak.modules.watch.model.WatchPackItemVideo;
import com.lolaspeak.lolaspeak.modules.watchlist.networking.WatchListNetworkingInput;
import com.lolaspeak.lolaspeak.modules.watchlist.presenter.WatchListPresenterInput;
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.MixpanelAnalyticsInput;
import com.lolaspeak.lolaspeak.services.leaderboard.LeaderboardMyXpServiceInput;
import com.lolaspeak.lolaspeak.services.localstorage.LocalStorageInput;
import com.lolaspeak.lolaspeak.services.paywall.PaywallServiceInput;
import com.lolaspeak.lolaspeak.services.paywall.model.PaywallInfo;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* compiled from: WatchListInteractor.kt */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u00012\u00020\u0002B?\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\u0006\u0010\r\u001a\u00020\u000e\u0012\u0006\u0010\u000f\u001a\u00020\u0010¢\u0006\u0004\b\u0011\u0010\u0012J\b\u0010\u0015\u001a\u00020\u0016H\u0002J\b\u0010\u0017\u001a\u00020\u0016H\u0016J\b\u0010\u0018\u001a\u00020\u0016H\u0016J\b\u0010\u0019\u001a\u00020\u0016H\u0002J\u0010\u0010\u001a\u001a\u00020\u00162\u0006\u0010\u001b\u001a\u00020\u001cH\u0016R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0013\u001a\u0004\u0018\u00010\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u001d\u001a\u00020\u001eX\u0096\u0005¢\u0006\u0006\u001a\u0004\b\u001f\u0010 ¨\u0006!"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/watchlist/interactor/WatchListInteractor;", "Lcom/lolaspeak/lolaspeak/modules/watchlist/interactor/WatchListInteractorInput;", "Lkotlinx/coroutines/CoroutineScope;", "presenter", "Lcom/lolaspeak/lolaspeak/modules/watchlist/presenter/WatchListPresenterInput;", "watchListNetworking", "Lcom/lolaspeak/lolaspeak/modules/watchlist/networking/WatchListNetworkingInput;", "mixpanelAnalytics", "Lcom/lolaspeak/lolaspeak/services/analytics/mixpanel/MixpanelAnalyticsInput;", "localStorage", "Lcom/lolaspeak/lolaspeak/services/localstorage/LocalStorageInput;", "paywallService", "Lcom/lolaspeak/lolaspeak/services/paywall/PaywallServiceInput;", "leaderboardMyXpService", "Lcom/lolaspeak/lolaspeak/services/leaderboard/LeaderboardMyXpServiceInput;", "watchPackId", "", "<init>", "(Lcom/lolaspeak/lolaspeak/modules/watchlist/presenter/WatchListPresenterInput;Lcom/lolaspeak/lolaspeak/modules/watchlist/networking/WatchListNetworkingInput;Lcom/lolaspeak/lolaspeak/services/analytics/mixpanel/MixpanelAnalyticsInput;Lcom/lolaspeak/lolaspeak/services/localstorage/LocalStorageInput;Lcom/lolaspeak/lolaspeak/services/paywall/PaywallServiceInput;Lcom/lolaspeak/lolaspeak/services/leaderboard/LeaderboardMyXpServiceInput;I)V", "initializationJob", "Lkotlinx/coroutines/Job;", "initialize", "", "close", "onResume", "checkXpChange", "requestTipsActivity", "watchPackItemVideo", "Lcom/lolaspeak/lolaspeak/modules/watch/model/WatchPackItemVideo;", "coroutineContext", "Lkotlin/coroutines/CoroutineContext;", "getCoroutineContext", "()Lkotlin/coroutines/CoroutineContext;", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class WatchListInteractor implements WatchListInteractorInput, CoroutineScope {
    private final /* synthetic */ CoroutineScope $$delegate_0;
    private Job initializationJob;
    private final LeaderboardMyXpServiceInput leaderboardMyXpService;
    private final LocalStorageInput localStorage;
    private final MixpanelAnalyticsInput mixpanelAnalytics;
    private final PaywallServiceInput paywallService;
    private final WatchListPresenterInput presenter;
    private final WatchListNetworkingInput watchListNetworking;
    private final int watchPackId;

    @Override // kotlinx.coroutines.CoroutineScope
    public CoroutineContext getCoroutineContext() {
        return this.$$delegate_0.getCoroutineContext();
    }

    public WatchListInteractor(WatchListPresenterInput presenter, WatchListNetworkingInput watchListNetworking, MixpanelAnalyticsInput mixpanelAnalytics, LocalStorageInput localStorage, PaywallServiceInput paywallService, LeaderboardMyXpServiceInput leaderboardMyXpService, int i) {
        Intrinsics.checkNotNullParameter(presenter, "presenter");
        Intrinsics.checkNotNullParameter(watchListNetworking, "watchListNetworking");
        Intrinsics.checkNotNullParameter(mixpanelAnalytics, "mixpanelAnalytics");
        Intrinsics.checkNotNullParameter(localStorage, "localStorage");
        Intrinsics.checkNotNullParameter(paywallService, "paywallService");
        Intrinsics.checkNotNullParameter(leaderboardMyXpService, "leaderboardMyXpService");
        this.$$delegate_0 = CoroutineScopeKt.MainScope();
        this.presenter = presenter;
        this.watchListNetworking = watchListNetworking;
        this.mixpanelAnalytics = mixpanelAnalytics;
        this.localStorage = localStorage;
        this.paywallService = paywallService;
        this.leaderboardMyXpService = leaderboardMyXpService;
        this.watchPackId = i;
    }

    private final void initialize() {
        Job launch$default;
        Job job = this.initializationJob;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        launch$default = BuildersKt.launch(this, Dispatchers.getIO(), null, new WatchListInteractor$initialize$1(this, null), 2, null);
        this.initializationJob = launch$default;
    }

    @Override // com.lolaspeak.lolaspeak.modules.watchlist.interactor.WatchListInteractorInput
    public void close() {
        this.presenter.close();
    }

    @Override // com.lolaspeak.lolaspeak.modules.watchlist.interactor.WatchListInteractorInput
    public void onResume() {
        initialize();
        checkXpChange();
    }

    private final void checkXpChange() {
        BuildersKt.launch(this, Dispatchers.getIO(), null, new WatchListInteractor$checkXpChange$1(this, null), 2, null);
    }

    @Override // com.lolaspeak.lolaspeak.modules.watchlist.interactor.WatchListInteractorInput
    public void requestTipsActivity(WatchPackItemVideo watchPackItemVideo) {
        Intrinsics.checkNotNullParameter(watchPackItemVideo, "watchPackItemVideo");
        if (watchPackItemVideo.isAvailable()) {
            this.presenter.presentTipsActivity(watchPackItemVideo.getTipId());
            return;
        }
        if (watchPackItemVideo.getType() == WatchPackItemType.GIFTS) {
            this.presenter.presentLockedGiftContentHint();
            return;
        }
        PaywallInfo currentPaywallInfo = this.paywallService.getCurrentPaywallInfo();
        PaywallType paywallType = currentPaywallInfo != null ? currentPaywallInfo.getPaywallType() : null;
        if (paywallType == null || paywallType == PaywallType.NONE) {
            return;
        }
        if (paywallType == PaywallType.WINBACK_OFFER) {
            this.presenter.presentWinbackOffer();
        } else {
            this.presenter.presentPaywall();
        }
    }
}
