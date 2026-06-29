package com.lolaspeak.lolaspeak.modules.giftactivation.interactor;

import com.lolaspeak.lolaspeak.modules.giftactivation.networking.GiftActivationNetworkingInput;
import com.lolaspeak.lolaspeak.modules.giftactivation.presenter.GiftActivationPresenterInput;
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.MixpanelAnalyticsInput;
import com.lolaspeak.lolaspeak.services.remoteconfig.RemoteConfigServiceInput;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;

/* compiled from: GiftActivationInteractor.kt */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u00012\u00020\u0002B'\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\fJ\b\u0010\u000f\u001a\u00020\u0010H\u0016J\u0010\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u0013H\u0016J\b\u0010\u0014\u001a\u00020\u0010H\u0016J\b\u0010\u0015\u001a\u00020\u0010H\u0016R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u0016\u001a\u00020\u0017X\u0096\u0005¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u0019¨\u0006\u001a"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/giftactivation/interactor/GiftActivationInteractor;", "Lcom/lolaspeak/lolaspeak/modules/giftactivation/interactor/GiftActivationInteractorInput;", "Lkotlinx/coroutines/CoroutineScope;", "presenter", "Lcom/lolaspeak/lolaspeak/modules/giftactivation/presenter/GiftActivationPresenterInput;", "networking", "Lcom/lolaspeak/lolaspeak/modules/giftactivation/networking/GiftActivationNetworkingInput;", "remoteConfigService", "Lcom/lolaspeak/lolaspeak/services/remoteconfig/RemoteConfigServiceInput;", "mixpanelAnalytics", "Lcom/lolaspeak/lolaspeak/services/analytics/mixpanel/MixpanelAnalyticsInput;", "<init>", "(Lcom/lolaspeak/lolaspeak/modules/giftactivation/presenter/GiftActivationPresenterInput;Lcom/lolaspeak/lolaspeak/modules/giftactivation/networking/GiftActivationNetworkingInput;Lcom/lolaspeak/lolaspeak/services/remoteconfig/RemoteConfigServiceInput;Lcom/lolaspeak/lolaspeak/services/analytics/mixpanel/MixpanelAnalyticsInput;)V", "isLoading", "Ljava/util/concurrent/atomic/AtomicBoolean;", "close", "", "requestCodeActivation", "code", "", "requestSuccessScreen", "requestJourneyScreen", "coroutineContext", "Lkotlin/coroutines/CoroutineContext;", "getCoroutineContext", "()Lkotlin/coroutines/CoroutineContext;", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class GiftActivationInteractor implements GiftActivationInteractorInput, CoroutineScope {
    private final /* synthetic */ CoroutineScope $$delegate_0;
    private AtomicBoolean isLoading;
    private final MixpanelAnalyticsInput mixpanelAnalytics;
    private final GiftActivationNetworkingInput networking;
    private final GiftActivationPresenterInput presenter;
    private final RemoteConfigServiceInput remoteConfigService;

    @Override // kotlinx.coroutines.CoroutineScope
    public CoroutineContext getCoroutineContext() {
        return this.$$delegate_0.getCoroutineContext();
    }

    public GiftActivationInteractor(GiftActivationPresenterInput presenter, GiftActivationNetworkingInput networking, RemoteConfigServiceInput remoteConfigService, MixpanelAnalyticsInput mixpanelAnalytics) {
        Intrinsics.checkNotNullParameter(presenter, "presenter");
        Intrinsics.checkNotNullParameter(networking, "networking");
        Intrinsics.checkNotNullParameter(remoteConfigService, "remoteConfigService");
        Intrinsics.checkNotNullParameter(mixpanelAnalytics, "mixpanelAnalytics");
        this.$$delegate_0 = CoroutineScopeKt.MainScope();
        this.presenter = presenter;
        this.networking = networking;
        this.remoteConfigService = remoteConfigService;
        this.mixpanelAnalytics = mixpanelAnalytics;
        this.isLoading = new AtomicBoolean(false);
    }

    @Override // com.lolaspeak.lolaspeak.modules.giftactivation.interactor.GiftActivationInteractorInput
    public void close() {
        this.presenter.close();
    }

    @Override // com.lolaspeak.lolaspeak.modules.giftactivation.interactor.GiftActivationInteractorInput
    public void requestCodeActivation(String code) {
        Intrinsics.checkNotNullParameter(code, "code");
        if (this.isLoading.get()) {
            return;
        }
        this.isLoading.set(true);
        this.presenter.presentApplyButtonState(true);
        BuildersKt.launch(this, Dispatchers.getIO(), null, new GiftActivationInteractor$requestCodeActivation$1(this, code, null), 2, null);
    }

    @Override // com.lolaspeak.lolaspeak.modules.giftactivation.interactor.GiftActivationInteractorInput
    public void requestSuccessScreen() {
        this.presenter.presentSuccessScreen(this.remoteConfigService.getPaywallCongratulationUrl());
    }

    @Override // com.lolaspeak.lolaspeak.modules.giftactivation.interactor.GiftActivationInteractorInput
    public void requestJourneyScreen() {
        this.presenter.presentJourneyScreen();
    }
}
