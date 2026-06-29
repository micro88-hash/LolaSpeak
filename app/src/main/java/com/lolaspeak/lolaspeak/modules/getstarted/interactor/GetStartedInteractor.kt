package com.lolaspeak.lolaspeak.modules.getstarted.interactor;

import com.lolaspeak.lolaspeak.modules.getstarted.presenter.GetStartedPresenterInput;
import com.lolaspeak.lolaspeak.services.analytics.internal.InternalAnalyticsInput;
import com.lolaspeak.lolaspeak.services.analytics.internal_v2.InternalAnalyticsV2Input;
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.MixpanelAnalyticsInput;
import com.lolaspeak.lolaspeak.services.paywall.PaywallServiceInput;
import com.lolaspeak.lolaspeak.services.paywall.model.PaywallInfo;
import com.lolaspeak.lolaspeak.services.remoteconfig.RemoteConfigServiceInput;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;

/* compiled from: GetStartedInteractor.kt */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u00012\u00020\u0002B7\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\u0006\u0010\r\u001a\u00020\u000e¢\u0006\u0004\b\u000f\u0010\u0010J\b\u0010\u0014\u001a\u00020\u0015H\u0016J\b\u0010\u0016\u001a\u00020\u0015H\u0016J\b\u0010\u0017\u001a\u00020\u0015H\u0016J\b\u0010\u0018\u001a\u00020\u0015H\u0016J\b\u0010\u0019\u001a\u00020\u0015H\u0016J\b\u0010\u001a\u001a\u00020\u0015H\u0016R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0012X\u0082\u0004¢\u0006\u0002\n\u0000R\u0012\u0010\u001b\u001a\u00020\u001cX\u0096\u0005¢\u0006\u0006\u001a\u0004\b\u001d\u0010\u001e¨\u0006\u001f"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/getstarted/interactor/GetStartedInteractor;", "Lcom/lolaspeak/lolaspeak/modules/getstarted/interactor/GetStartedInteractorInput;", "Lkotlinx/coroutines/CoroutineScope;", "presenter", "Lcom/lolaspeak/lolaspeak/modules/getstarted/presenter/GetStartedPresenterInput;", "remoteConfigService", "Lcom/lolaspeak/lolaspeak/services/remoteconfig/RemoteConfigServiceInput;", "paywallService", "Lcom/lolaspeak/lolaspeak/services/paywall/PaywallServiceInput;", "mixpanelAnalytics", "Lcom/lolaspeak/lolaspeak/services/analytics/mixpanel/MixpanelAnalyticsInput;", "internalAnalytics", "Lcom/lolaspeak/lolaspeak/services/analytics/internal/InternalAnalyticsInput;", "internalAnalyticsV2", "Lcom/lolaspeak/lolaspeak/services/analytics/internal_v2/InternalAnalyticsV2Input;", "<init>", "(Lcom/lolaspeak/lolaspeak/modules/getstarted/presenter/GetStartedPresenterInput;Lcom/lolaspeak/lolaspeak/services/remoteconfig/RemoteConfigServiceInput;Lcom/lolaspeak/lolaspeak/services/paywall/PaywallServiceInput;Lcom/lolaspeak/lolaspeak/services/analytics/mixpanel/MixpanelAnalyticsInput;Lcom/lolaspeak/lolaspeak/services/analytics/internal/InternalAnalyticsInput;Lcom/lolaspeak/lolaspeak/services/analytics/internal_v2/InternalAnalyticsV2Input;)V", "paywallFetched", "Ljava/util/concurrent/atomic/AtomicBoolean;", "videoIsReady", "initialize", "", "onVideoIsPlaying", "requestOnboardingStart", "requestUserLoginModal", "trackCloseClicked", "trackGetStartedClicked", "coroutineContext", "Lkotlin/coroutines/CoroutineContext;", "getCoroutineContext", "()Lkotlin/coroutines/CoroutineContext;", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class GetStartedInteractor implements GetStartedInteractorInput, CoroutineScope {
    private final /* synthetic */ CoroutineScope $$delegate_0;
    private final InternalAnalyticsInput internalAnalytics;
    private final InternalAnalyticsV2Input internalAnalyticsV2;
    private final MixpanelAnalyticsInput mixpanelAnalytics;
    private final AtomicBoolean paywallFetched;
    private final PaywallServiceInput paywallService;
    private final GetStartedPresenterInput presenter;
    private final RemoteConfigServiceInput remoteConfigService;
    private final AtomicBoolean videoIsReady;

    @Override // kotlinx.coroutines.CoroutineScope
    public CoroutineContext getCoroutineContext() {
        return this.$$delegate_0.getCoroutineContext();
    }

    public GetStartedInteractor(GetStartedPresenterInput presenter, RemoteConfigServiceInput remoteConfigService, PaywallServiceInput paywallService, MixpanelAnalyticsInput mixpanelAnalytics, InternalAnalyticsInput internalAnalytics, InternalAnalyticsV2Input internalAnalyticsV2) {
        Intrinsics.checkNotNullParameter(presenter, "presenter");
        Intrinsics.checkNotNullParameter(remoteConfigService, "remoteConfigService");
        Intrinsics.checkNotNullParameter(paywallService, "paywallService");
        Intrinsics.checkNotNullParameter(mixpanelAnalytics, "mixpanelAnalytics");
        Intrinsics.checkNotNullParameter(internalAnalytics, "internalAnalytics");
        Intrinsics.checkNotNullParameter(internalAnalyticsV2, "internalAnalyticsV2");
        this.$$delegate_0 = CoroutineScopeKt.MainScope();
        this.presenter = presenter;
        this.remoteConfigService = remoteConfigService;
        this.paywallService = paywallService;
        this.mixpanelAnalytics = mixpanelAnalytics;
        this.internalAnalytics = internalAnalytics;
        this.internalAnalyticsV2 = internalAnalyticsV2;
        this.paywallFetched = new AtomicBoolean(false);
        this.videoIsReady = new AtomicBoolean(false);
    }

    @Override // com.lolaspeak.lolaspeak.modules.getstarted.interactor.GetStartedInteractorInput
    public void initialize() {
        BuildersKt.launch(this, Dispatchers.getIO(), null, new GetStartedInteractor$initialize$1(this, null), 2, null);
    }

    @Override // com.lolaspeak.lolaspeak.modules.getstarted.interactor.GetStartedInteractorInput
    public void onVideoIsPlaying() {
        this.videoIsReady.set(true);
        if (this.paywallFetched.get()) {
            this.presenter.presentLoaderState(false);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.getstarted.interactor.GetStartedInteractorInput
    public void requestOnboardingStart() {
        PaywallInfo.FreeTrialData annualFreeTrial;
        PaywallInfo.FreeTrialData annualFreeTrial2;
        PaywallInfo currentPaywallInfo = this.paywallService.getCurrentPaywallInfo();
        int i = 0;
        boolean isSubscribed = currentPaywallInfo != null ? currentPaywallInfo.getIsSubscribed() : false;
        PaywallInfo currentPaywallInfo2 = this.paywallService.getCurrentPaywallInfo();
        boolean isAvailable = (currentPaywallInfo2 == null || (annualFreeTrial2 = currentPaywallInfo2.getAnnualFreeTrial()) == null) ? false : annualFreeTrial2.isAvailable();
        PaywallInfo currentPaywallInfo3 = this.paywallService.getCurrentPaywallInfo();
        if (currentPaywallInfo3 != null && (annualFreeTrial = currentPaywallInfo3.getAnnualFreeTrial()) != null) {
            i = annualFreeTrial.getDays();
        }
        this.presenter.presentShortOnboardingActivity(isSubscribed, isAvailable, i);
    }

    @Override // com.lolaspeak.lolaspeak.modules.getstarted.interactor.GetStartedInteractorInput
    public void requestUserLoginModal() {
        this.mixpanelAnalytics.GET_STARTED_TAPPED_SIGN_IN();
        this.presenter.presentUserLoginModal();
    }

    @Override // com.lolaspeak.lolaspeak.modules.getstarted.interactor.GetStartedInteractorInput
    public void trackCloseClicked() {
        this.mixpanelAnalytics.GET_STARTED_TAPPED_CLOSE();
    }

    @Override // com.lolaspeak.lolaspeak.modules.getstarted.interactor.GetStartedInteractorInput
    public void trackGetStartedClicked() {
        this.mixpanelAnalytics.GET_STARTED_TAPPED_GET_STARTED();
    }
}
