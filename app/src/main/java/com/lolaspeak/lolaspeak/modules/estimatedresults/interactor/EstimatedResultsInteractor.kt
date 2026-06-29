package com.lolaspeak.lolaspeak.modules.estimatedresults.interactor;

import com.lolaspeak.lolaspeak.modules.estimatedresults.presenter.EstimatedResultsPresenterInput;
import com.lolaspeak.lolaspeak.modules.firstlaunch.model.PracticeGoal;
import com.lolaspeak.lolaspeak.modules.paywall.model.PaywallType;
import com.lolaspeak.lolaspeak.services.analytics.internal_v2.InternalAnalyticsV2Input;
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.MixpanelAnalyticsInput;
import com.lolaspeak.lolaspeak.services.localstorage.LocalStorageInput;
import com.lolaspeak.lolaspeak.services.paywall.PaywallServiceInput;
import com.lolaspeak.lolaspeak.services.paywall.model.PaywallInfo;
import kotlin.Metadata;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;

/* compiled from: EstimatedResultsInteractor.kt */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u00012\u00020\u0002B[\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\u0006\u0010\r\u001a\u00020\u000e\u0012\u0006\u0010\u000f\u001a\u00020\u0010\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014\u0012\u0006\u0010\u0015\u001a\u00020\u0012¢\u0006\u0004\b\u0016\u0010\u0017J\b\u0010\u001b\u001a\u00020\u001cH\u0016J\b\u0010\u001d\u001a\u00020\u001cH\u0016J\b\u0010\u001e\u001a\u00020\u001cH\u0016J\u0010\u0010\u001f\u001a\u00020\u001c2\u0006\u0010 \u001a\u00020\u0014H\u0016J\b\u0010!\u001a\u00020\u001cH\u0002J\b\u0010\"\u001a\u00020\u001cH\u0002J\b\u0010#\u001a\u00020\u001cH\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u0012X\u0082\u0004¢\u0006\u0002\n\u0000R\u0012\u0010\u0013\u001a\u0004\u0018\u00010\u0014X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0018R\u000e\u0010\u0015\u001a\u00020\u0012X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u0014X\u0082D¢\u0006\u0002\n\u0000R\u0012\u0010$\u001a\u00020%X\u0096\u0005¢\u0006\u0006\u001a\u0004\b&\u0010'¨\u0006("}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/estimatedresults/interactor/EstimatedResultsInteractor;", "Lcom/lolaspeak/lolaspeak/modules/estimatedresults/interactor/EstimatedResultsInteractorInput;", "Lkotlinx/coroutines/CoroutineScope;", "presenter", "Lcom/lolaspeak/lolaspeak/modules/estimatedresults/presenter/EstimatedResultsPresenterInput;", "localStorage", "Lcom/lolaspeak/lolaspeak/services/localstorage/LocalStorageInput;", "mixpanelAnalytics", "Lcom/lolaspeak/lolaspeak/services/analytics/mixpanel/MixpanelAnalyticsInput;", "internalAnalyticsV2", "Lcom/lolaspeak/lolaspeak/services/analytics/internal_v2/InternalAnalyticsV2Input;", "paywallService", "Lcom/lolaspeak/lolaspeak/services/paywall/PaywallServiceInput;", "practiceGoal", "Lcom/lolaspeak/lolaspeak/modules/firstlaunch/model/PracticeGoal;", "engagementRate", "", "age", "", "how", "", "userLevel", "<init>", "(Lcom/lolaspeak/lolaspeak/modules/estimatedresults/presenter/EstimatedResultsPresenterInput;Lcom/lolaspeak/lolaspeak/services/localstorage/LocalStorageInput;Lcom/lolaspeak/lolaspeak/services/analytics/mixpanel/MixpanelAnalyticsInput;Lcom/lolaspeak/lolaspeak/services/analytics/internal_v2/InternalAnalyticsV2Input;Lcom/lolaspeak/lolaspeak/services/paywall/PaywallServiceInput;Lcom/lolaspeak/lolaspeak/modules/firstlaunch/model/PracticeGoal;FLjava/lang/String;Ljava/lang/Integer;Ljava/lang/String;)V", "Ljava/lang/Integer;", "currentIndex", "pagesCount", "initialize", "", "requestNext", "requestPrevious", "onPageSelected", "position", "trackOnboardingFinishedEvent", "checkPaywallAndClose", "close", "coroutineContext", "Lkotlin/coroutines/CoroutineContext;", "getCoroutineContext", "()Lkotlin/coroutines/CoroutineContext;", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class EstimatedResultsInteractor implements EstimatedResultsInteractorInput, CoroutineScope {
    private final /* synthetic */ CoroutineScope $$delegate_0;
    private final String age;
    private int currentIndex;
    private final float engagementRate;
    private final Integer how;
    private final InternalAnalyticsV2Input internalAnalyticsV2;
    private final LocalStorageInput localStorage;
    private final MixpanelAnalyticsInput mixpanelAnalytics;
    private final int pagesCount;
    private final PaywallServiceInput paywallService;
    private final PracticeGoal practiceGoal;
    private final EstimatedResultsPresenterInput presenter;
    private final String userLevel;

    @Override // kotlinx.coroutines.CoroutineScope
    public CoroutineContext getCoroutineContext() {
        return this.$$delegate_0.getCoroutineContext();
    }

    public EstimatedResultsInteractor(EstimatedResultsPresenterInput presenter, LocalStorageInput localStorage, MixpanelAnalyticsInput mixpanelAnalytics, InternalAnalyticsV2Input internalAnalyticsV2, PaywallServiceInput paywallService, PracticeGoal practiceGoal, float f, String str, Integer num, String userLevel) {
        Intrinsics.checkNotNullParameter(presenter, "presenter");
        Intrinsics.checkNotNullParameter(localStorage, "localStorage");
        Intrinsics.checkNotNullParameter(mixpanelAnalytics, "mixpanelAnalytics");
        Intrinsics.checkNotNullParameter(internalAnalyticsV2, "internalAnalyticsV2");
        Intrinsics.checkNotNullParameter(paywallService, "paywallService");
        Intrinsics.checkNotNullParameter(practiceGoal, "practiceGoal");
        Intrinsics.checkNotNullParameter(userLevel, "userLevel");
        this.$$delegate_0 = CoroutineScopeKt.MainScope();
        this.presenter = presenter;
        this.localStorage = localStorage;
        this.mixpanelAnalytics = mixpanelAnalytics;
        this.internalAnalyticsV2 = internalAnalyticsV2;
        this.paywallService = paywallService;
        this.practiceGoal = practiceGoal;
        this.engagementRate = f;
        this.age = str;
        this.how = num;
        this.userLevel = userLevel;
        this.pagesCount = 4;
    }

    @Override // com.lolaspeak.lolaspeak.modules.estimatedresults.interactor.EstimatedResultsInteractorInput
    public void initialize() {
        this.presenter.presentEstimatedResults(this.practiceGoal);
    }

    @Override // com.lolaspeak.lolaspeak.modules.estimatedresults.interactor.EstimatedResultsInteractorInput
    public void requestNext() {
        if (this.currentIndex == this.pagesCount - 1) {
            trackOnboardingFinishedEvent();
            checkPaywallAndClose();
        } else {
            this.presenter.presentNext();
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.estimatedresults.interactor.EstimatedResultsInteractorInput
    public void requestPrevious() {
        this.presenter.presentPrevious();
    }

    @Override // com.lolaspeak.lolaspeak.modules.estimatedresults.interactor.EstimatedResultsInteractorInput
    public void onPageSelected(int position) {
        this.currentIndex = position;
    }

    private final void trackOnboardingFinishedEvent() {
        BuildersKt.launch(this, Dispatchers.getIO(), null, new EstimatedResultsInteractor$trackOnboardingFinishedEvent$1(this, null), 2, null);
    }

    private final void checkPaywallAndClose() {
        PaywallType paywallType;
        PaywallInfo currentPaywallInfo = this.paywallService.getCurrentPaywallInfo();
        if (currentPaywallInfo == null || (paywallType = currentPaywallInfo.getPaywallType()) == null) {
            paywallType = PaywallType.NONE;
        }
        if (paywallType != PaywallType.NONE) {
            this.presenter.presentPaywall();
        } else {
            close();
        }
    }

    private final void close() {
        this.presenter.closeActivity();
    }
}
