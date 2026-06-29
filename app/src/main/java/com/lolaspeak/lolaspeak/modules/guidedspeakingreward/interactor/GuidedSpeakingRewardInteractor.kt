package com.lolaspeak.lolaspeak.modules.guidedspeakingreward.interactor;

import com.lolaspeak.lolaspeak.modules.guidedspeakingreward.presenter.GuidedSpeakingRewardPresenterInput;
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.MixpanelAnalyticsInput;
import kotlin.Metadata;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;

/* compiled from: GuidedSpeakingRewardInteractor.kt */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u00012\u00020\u0002B7\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\n\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\b¢\u0006\u0004\b\f\u0010\rJ\b\u0010\u000e\u001a\u00020\u000fH\u0016J\b\u0010\u0010\u001a\u00020\u000fH\u0016J\b\u0010\u0011\u001a\u00020\u000fH\u0016J\b\u0010\u0012\u001a\u00020\u000fH\u0016R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0012\u0010\u0013\u001a\u00020\u0014X\u0096\u0005¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/guidedspeakingreward/interactor/GuidedSpeakingRewardInteractor;", "Lcom/lolaspeak/lolaspeak/modules/guidedspeakingreward/interactor/GuidedSpeakingRewardInteractorInput;", "Lkotlinx/coroutines/CoroutineScope;", "presenter", "Lcom/lolaspeak/lolaspeak/modules/guidedspeakingreward/presenter/GuidedSpeakingRewardPresenterInput;", "mixpanelAnalytics", "Lcom/lolaspeak/lolaspeak/services/analytics/mixpanel/MixpanelAnalyticsInput;", "score", "", "phrasesCount", "correctMeaning", "correctGrammar", "<init>", "(Lcom/lolaspeak/lolaspeak/modules/guidedspeakingreward/presenter/GuidedSpeakingRewardPresenterInput;Lcom/lolaspeak/lolaspeak/services/analytics/mixpanel/MixpanelAnalyticsInput;IIII)V", "initialize", "", "requestToClose", "requestToRepeat", "notifyProgressAnimationEnd", "coroutineContext", "Lkotlin/coroutines/CoroutineContext;", "getCoroutineContext", "()Lkotlin/coroutines/CoroutineContext;", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class GuidedSpeakingRewardInteractor implements GuidedSpeakingRewardInteractorInput, CoroutineScope {
    private final /* synthetic */ CoroutineScope $$delegate_0;
    private final int correctGrammar;
    private final int correctMeaning;
    private final MixpanelAnalyticsInput mixpanelAnalytics;
    private final int phrasesCount;
    private final GuidedSpeakingRewardPresenterInput presenter;
    private final int score;

    @Override // kotlinx.coroutines.CoroutineScope
    public CoroutineContext getCoroutineContext() {
        return this.$$delegate_0.getCoroutineContext();
    }

    public GuidedSpeakingRewardInteractor(GuidedSpeakingRewardPresenterInput presenter, MixpanelAnalyticsInput mixpanelAnalytics, int i, int i2, int i3, int i4) {
        Intrinsics.checkNotNullParameter(presenter, "presenter");
        Intrinsics.checkNotNullParameter(mixpanelAnalytics, "mixpanelAnalytics");
        this.$$delegate_0 = CoroutineScopeKt.MainScope();
        this.presenter = presenter;
        this.mixpanelAnalytics = mixpanelAnalytics;
        this.score = i;
        this.phrasesCount = i2;
        this.correctMeaning = i3;
        this.correctGrammar = i4;
    }

    @Override // com.lolaspeak.lolaspeak.modules.guidedspeakingreward.interactor.GuidedSpeakingRewardInteractorInput
    public void initialize() {
        this.presenter.presentInitialData(this.phrasesCount);
        BuildersKt.launch(this, null, null, new GuidedSpeakingRewardInteractor$initialize$1(this, null), 3, null);
    }

    @Override // com.lolaspeak.lolaspeak.modules.guidedspeakingreward.interactor.GuidedSpeakingRewardInteractorInput
    public void requestToClose() {
        this.presenter.close();
    }

    @Override // com.lolaspeak.lolaspeak.modules.guidedspeakingreward.interactor.GuidedSpeakingRewardInteractorInput
    public void requestToRepeat() {
        this.presenter.presentTryAgain();
    }

    @Override // com.lolaspeak.lolaspeak.modules.guidedspeakingreward.interactor.GuidedSpeakingRewardInteractorInput
    public void notifyProgressAnimationEnd() {
        this.presenter.stopProgressAudio();
        this.presenter.presentProgressCompletedAudio();
    }
}
