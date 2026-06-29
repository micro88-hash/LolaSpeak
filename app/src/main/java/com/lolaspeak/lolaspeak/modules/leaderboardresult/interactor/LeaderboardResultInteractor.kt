package com.lolaspeak.lolaspeak.modules.leaderboardresult.interactor;

import com.lolaspeak.lolaspeak.modules.leaderboard.model.LeaderboardZone;
import com.lolaspeak.lolaspeak.modules.leaderboard.networking.LeaderboardNetworkingInput;
import com.lolaspeak.lolaspeak.modules.leaderboardresult.model.LeaderboardResultData;
import com.lolaspeak.lolaspeak.modules.leaderboardresult.presenter.LeaderboardResultPresenterInput;
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.MixpanelAnalyticsInput;
import com.lolaspeak.lolaspeak.services.localstorage.LocalStorageInput;
import kotlin.Metadata;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;

/* compiled from: LeaderboardResultInteractor.kt */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u00012\u00020\u0002B1\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\r\u0010\u000eJ\b\u0010\u000f\u001a\u00020\u0010H\u0016J\b\u0010\u0011\u001a\u00020\u0010H\u0016R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0012\u0010\u0012\u001a\u00020\u0013X\u0096\u0005¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/leaderboardresult/interactor/LeaderboardResultInteractor;", "Lcom/lolaspeak/lolaspeak/modules/leaderboardresult/interactor/LeaderboardResultInteractorInput;", "Lkotlinx/coroutines/CoroutineScope;", "presenter", "Lcom/lolaspeak/lolaspeak/modules/leaderboardresult/presenter/LeaderboardResultPresenterInput;", "leaderboardNetworking", "Lcom/lolaspeak/lolaspeak/modules/leaderboard/networking/LeaderboardNetworkingInput;", "localStorage", "Lcom/lolaspeak/lolaspeak/services/localstorage/LocalStorageInput;", "mixpanelAnalytics", "Lcom/lolaspeak/lolaspeak/services/analytics/mixpanel/MixpanelAnalyticsInput;", "leaderboardResultData", "Lcom/lolaspeak/lolaspeak/modules/leaderboardresult/model/LeaderboardResultData;", "<init>", "(Lcom/lolaspeak/lolaspeak/modules/leaderboardresult/presenter/LeaderboardResultPresenterInput;Lcom/lolaspeak/lolaspeak/modules/leaderboard/networking/LeaderboardNetworkingInput;Lcom/lolaspeak/lolaspeak/services/localstorage/LocalStorageInput;Lcom/lolaspeak/lolaspeak/services/analytics/mixpanel/MixpanelAnalyticsInput;Lcom/lolaspeak/lolaspeak/modules/leaderboardresult/model/LeaderboardResultData;)V", "initialize", "", "requestClose", "coroutineContext", "Lkotlin/coroutines/CoroutineContext;", "getCoroutineContext", "()Lkotlin/coroutines/CoroutineContext;", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class LeaderboardResultInteractor implements LeaderboardResultInteractorInput, CoroutineScope {
    private final /* synthetic */ CoroutineScope $$delegate_0;
    private final LeaderboardNetworkingInput leaderboardNetworking;
    private final LeaderboardResultData leaderboardResultData;
    private final LocalStorageInput localStorage;
    private final MixpanelAnalyticsInput mixpanelAnalytics;
    private final LeaderboardResultPresenterInput presenter;

    @Override // kotlinx.coroutines.CoroutineScope
    public CoroutineContext getCoroutineContext() {
        return this.$$delegate_0.getCoroutineContext();
    }

    public LeaderboardResultInteractor(LeaderboardResultPresenterInput presenter, LeaderboardNetworkingInput leaderboardNetworking, LocalStorageInput localStorage, MixpanelAnalyticsInput mixpanelAnalytics, LeaderboardResultData leaderboardResultData) {
        Intrinsics.checkNotNullParameter(presenter, "presenter");
        Intrinsics.checkNotNullParameter(leaderboardNetworking, "leaderboardNetworking");
        Intrinsics.checkNotNullParameter(localStorage, "localStorage");
        Intrinsics.checkNotNullParameter(mixpanelAnalytics, "mixpanelAnalytics");
        this.$$delegate_0 = CoroutineScopeKt.MainScope();
        this.presenter = presenter;
        this.leaderboardNetworking = leaderboardNetworking;
        this.localStorage = localStorage;
        this.mixpanelAnalytics = mixpanelAnalytics;
        this.leaderboardResultData = leaderboardResultData;
    }

    @Override // com.lolaspeak.lolaspeak.modules.leaderboardresult.interactor.LeaderboardResultInteractorInput
    public void initialize() {
        if (this.leaderboardResultData != null) {
            BuildersKt.launch(this, Dispatchers.getIO(), null, new LeaderboardResultInteractor$initialize$1(this, null), 2, null);
            if (this.leaderboardResultData.getZone() == LeaderboardZone.MIDDLE || this.leaderboardResultData.getZone() == LeaderboardZone.DEMOTION) {
                this.presenter.presentMiddleOrDemotionResult(this.leaderboardResultData);
                return;
            }
            if (this.leaderboardResultData.getPosition() <= 3) {
                this.presenter.presentTopThreeResult(this.leaderboardResultData);
                return;
            }
            LeaderboardResultPresenterInput leaderboardResultPresenterInput = this.presenter;
            LeaderboardResultData leaderboardResultData = this.leaderboardResultData;
            String currentLanguage = this.localStorage.getCurrentLanguage();
            Intrinsics.checkNotNullExpressionValue(currentLanguage, "getCurrentLanguage(...)");
            leaderboardResultPresenterInput.presentPromotionResult(leaderboardResultData, currentLanguage);
            return;
        }
        this.presenter.close();
    }

    @Override // com.lolaspeak.lolaspeak.modules.leaderboardresult.interactor.LeaderboardResultInteractorInput
    public void requestClose() {
        this.mixpanelAnalytics.LEADERBOARD_FINISHED_WEEK_CLOSE();
        this.presenter.close();
    }
}
