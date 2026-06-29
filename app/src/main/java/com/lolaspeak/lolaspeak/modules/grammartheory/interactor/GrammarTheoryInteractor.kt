package com.lolaspeak.lolaspeak.modules.grammartheory.interactor;

import com.lolaspeak.lolaspeak.modules.grammartheory.networking.GrammarTheoryNetworkingInput;
import com.lolaspeak.lolaspeak.modules.grammartheory.presenter.GrammarTheoryPresenterInput;
import com.lolaspeak.lolaspeak.networking.model.grammar.GrammarNextPractice;
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.MixpanelAnalyticsInput;
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.model.GrammarExerciseSource;
import kotlin.Metadata;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;

/* compiled from: GrammarTheoryInteractor.kt */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u00012\u00020\u0002BG\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\u000f\u0012\u0006\u0010\u0010\u001a\u00020\r¢\u0006\u0004\b\u0011\u0010\u0012J\b\u0010\u0016\u001a\u00020\u0017H\u0016J\b\u0010\u0018\u001a\u00020\u0017H\u0016J\b\u0010\u0019\u001a\u00020\u0017H\u0016J\b\u0010\u001a\u001a\u00020\u0017H\u0016J\b\u0010\u001b\u001a\u00020\u0017H\u0016R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0013\u001a\u0004\u0018\u00010\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u001c\u001a\u00020\u001dX\u0096\u0005¢\u0006\u0006\u001a\u0004\b\u001e\u0010\u001f¨\u0006 "}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/grammartheory/interactor/GrammarTheoryInteractor;", "Lcom/lolaspeak/lolaspeak/modules/grammartheory/interactor/GrammarTheoryInteractorInput;", "Lkotlinx/coroutines/CoroutineScope;", "presenter", "Lcom/lolaspeak/lolaspeak/modules/grammartheory/presenter/GrammarTheoryPresenterInput;", "networking", "Lcom/lolaspeak/lolaspeak/modules/grammartheory/networking/GrammarTheoryNetworkingInput;", "mixpanelAnalytics", "Lcom/lolaspeak/lolaspeak/services/analytics/mixpanel/MixpanelAnalyticsInput;", "grammarTheoryId", "", "grammarProgramId", "showNextButton", "", "exerciseSource", "Lcom/lolaspeak/lolaspeak/services/analytics/mixpanel/model/GrammarExerciseSource;", "isAiContent", "<init>", "(Lcom/lolaspeak/lolaspeak/modules/grammartheory/presenter/GrammarTheoryPresenterInput;Lcom/lolaspeak/lolaspeak/modules/grammartheory/networking/GrammarTheoryNetworkingInput;Lcom/lolaspeak/lolaspeak/services/analytics/mixpanel/MixpanelAnalyticsInput;IIZLcom/lolaspeak/lolaspeak/services/analytics/mixpanel/model/GrammarExerciseSource;Z)V", "nextPractice", "Lcom/lolaspeak/lolaspeak/networking/model/grammar/GrammarNextPractice;", "grammarTheoryIssueId", "initialize", "", "onPageLoaded", "requestNextPractice", "requestIssue", "requestClose", "coroutineContext", "Lkotlin/coroutines/CoroutineContext;", "getCoroutineContext", "()Lkotlin/coroutines/CoroutineContext;", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class GrammarTheoryInteractor implements GrammarTheoryInteractorInput, CoroutineScope {
    private final /* synthetic */ CoroutineScope $$delegate_0;
    private final GrammarExerciseSource exerciseSource;
    private final int grammarProgramId;
    private final int grammarTheoryId;
    private int grammarTheoryIssueId;
    private final boolean isAiContent;
    private final MixpanelAnalyticsInput mixpanelAnalytics;
    private final GrammarTheoryNetworkingInput networking;
    private GrammarNextPractice nextPractice;
    private final GrammarTheoryPresenterInput presenter;
    private final boolean showNextButton;

    @Override // kotlinx.coroutines.CoroutineScope
    public CoroutineContext getCoroutineContext() {
        return this.$$delegate_0.getCoroutineContext();
    }

    public GrammarTheoryInteractor(GrammarTheoryPresenterInput presenter, GrammarTheoryNetworkingInput networking, MixpanelAnalyticsInput mixpanelAnalytics, int i, int i2, boolean z, GrammarExerciseSource exerciseSource, boolean z2) {
        Intrinsics.checkNotNullParameter(presenter, "presenter");
        Intrinsics.checkNotNullParameter(networking, "networking");
        Intrinsics.checkNotNullParameter(mixpanelAnalytics, "mixpanelAnalytics");
        Intrinsics.checkNotNullParameter(exerciseSource, "exerciseSource");
        this.$$delegate_0 = CoroutineScopeKt.MainScope();
        this.presenter = presenter;
        this.networking = networking;
        this.mixpanelAnalytics = mixpanelAnalytics;
        this.grammarTheoryId = i;
        this.grammarProgramId = i2;
        this.showNextButton = z;
        this.exerciseSource = exerciseSource;
        this.isAiContent = z2;
    }

    @Override // com.lolaspeak.lolaspeak.modules.grammartheory.interactor.GrammarTheoryInteractorInput
    public void initialize() {
        BuildersKt.launch(this, Dispatchers.getIO(), null, new GrammarTheoryInteractor$initialize$1(this, null), 2, null);
    }

    @Override // com.lolaspeak.lolaspeak.modules.grammartheory.interactor.GrammarTheoryInteractorInput
    public void onPageLoaded() {
        this.presenter.presentLoaderState(false);
    }

    @Override // com.lolaspeak.lolaspeak.modules.grammartheory.interactor.GrammarTheoryInteractorInput
    public void requestNextPractice() {
        GrammarNextPractice grammarNextPractice = this.nextPractice;
        if (grammarNextPractice != null) {
            GrammarTheoryPresenterInput grammarTheoryPresenterInput = this.presenter;
            Intrinsics.checkNotNull(grammarNextPractice);
            grammarTheoryPresenterInput.presentActivityResult(grammarNextPractice);
        }
        this.presenter.close();
    }

    @Override // com.lolaspeak.lolaspeak.modules.grammartheory.interactor.GrammarTheoryInteractorInput
    public void requestIssue() {
        this.presenter.presentIssueReportModal(this.grammarTheoryIssueId);
    }

    @Override // com.lolaspeak.lolaspeak.modules.grammartheory.interactor.GrammarTheoryInteractorInput
    public void requestClose() {
        this.presenter.close();
    }
}
