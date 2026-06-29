package com.lolaspeak.lolaspeak.modules.grammarreward.interactor;

import com.lolaspeak.lolaspeak.modules.grammarreward.presenter.GrammarRewardPresenterInput;
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.MixpanelAnalyticsInput;
import kotlin.Metadata;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;

/* compiled from: GrammarRewardInteractor.kt */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u00012\u00020\u0002B'\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\fJ\u0018\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0010H\u0016J\u0018\u0010\u0012\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0010H\u0016J\b\u0010\u0013\u001a\u00020\u000eH\u0016J\b\u0010\u0014\u001a\u00020\u000eH\u0016J\b\u0010\u0015\u001a\u00020\u000eH\u0016J\b\u0010\u0016\u001a\u00020\u000eH\u0016R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u0012\u0010\u0017\u001a\u00020\u0018X\u0096\u0005¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u001a¨\u0006\u001b"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/grammarreward/interactor/GrammarRewardInteractor;", "Lcom/lolaspeak/lolaspeak/modules/grammarreward/interactor/GrammarRewardInteractorInput;", "Lkotlinx/coroutines/CoroutineScope;", "presenter", "Lcom/lolaspeak/lolaspeak/modules/grammarreward/presenter/GrammarRewardPresenterInput;", "mixpanelAnalytics", "Lcom/lolaspeak/lolaspeak/services/analytics/mixpanel/MixpanelAnalyticsInput;", "quality", "", "nextPracticeAvailable", "", "<init>", "(Lcom/lolaspeak/lolaspeak/modules/grammarreward/presenter/GrammarRewardPresenterInput;Lcom/lolaspeak/lolaspeak/services/analytics/mixpanel/MixpanelAnalyticsInput;IZ)V", "notifyProgressAnimationEnd", "", "x", "", "y", "notifyPronunciationProgressAnimationEnd", "requestInitialData", "requestToCloseActivity", "requestToRepeat", "requestToContinue", "coroutineContext", "Lkotlin/coroutines/CoroutineContext;", "getCoroutineContext", "()Lkotlin/coroutines/CoroutineContext;", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class GrammarRewardInteractor implements GrammarRewardInteractorInput, CoroutineScope {
    private final /* synthetic */ CoroutineScope $$delegate_0;
    private final MixpanelAnalyticsInput mixpanelAnalytics;
    private final boolean nextPracticeAvailable;
    private final GrammarRewardPresenterInput presenter;
    private final int quality;

    @Override // kotlinx.coroutines.CoroutineScope
    public CoroutineContext getCoroutineContext() {
        return this.$$delegate_0.getCoroutineContext();
    }

    public GrammarRewardInteractor(GrammarRewardPresenterInput presenter, MixpanelAnalyticsInput mixpanelAnalytics, int i, boolean z) {
        Intrinsics.checkNotNullParameter(presenter, "presenter");
        Intrinsics.checkNotNullParameter(mixpanelAnalytics, "mixpanelAnalytics");
        this.$$delegate_0 = CoroutineScopeKt.MainScope();
        this.presenter = presenter;
        this.mixpanelAnalytics = mixpanelAnalytics;
        this.quality = i;
        this.nextPracticeAvailable = z;
    }

    @Override // com.lolaspeak.lolaspeak.modules.grammarreward.interactor.GrammarRewardInteractorInput
    public void notifyProgressAnimationEnd(double x, double y) {
        this.presenter.stopProgressAudio();
        this.presenter.presentTitle(this.quality);
        this.presenter.presentProgressCompletedAudio();
    }

    @Override // com.lolaspeak.lolaspeak.modules.grammarreward.interactor.GrammarRewardInteractorInput
    public void notifyPronunciationProgressAnimationEnd(double x, double y) {
        this.presenter.stopProgressAudio();
        this.presenter.presentProgressCompletedAudio();
    }

    @Override // com.lolaspeak.lolaspeak.modules.grammarreward.interactor.GrammarRewardInteractorInput
    public void requestInitialData() {
        this.presenter.presentQuality(this.quality);
        this.presenter.presentButtons(this.nextPracticeAvailable);
    }

    @Override // com.lolaspeak.lolaspeak.modules.grammarreward.interactor.GrammarRewardInteractorInput
    public void requestToCloseActivity() {
        this.presenter.closeActivity();
    }

    @Override // com.lolaspeak.lolaspeak.modules.grammarreward.interactor.GrammarRewardInteractorInput
    public void requestToRepeat() {
        this.presenter.presentTryAgain();
    }

    @Override // com.lolaspeak.lolaspeak.modules.grammarreward.interactor.GrammarRewardInteractorInput
    public void requestToContinue() {
        if (this.nextPracticeAvailable) {
            this.presenter.presentNextPractice();
        } else {
            this.presenter.closeActivity();
        }
    }
}
