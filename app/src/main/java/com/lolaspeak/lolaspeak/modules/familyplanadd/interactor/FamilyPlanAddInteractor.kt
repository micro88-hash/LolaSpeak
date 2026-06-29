package com.lolaspeak.lolaspeak.modules.familyplanadd.interactor;

import com.lolaspeak.lolaspeak.helpers.ValidationHelper;
import com.lolaspeak.lolaspeak.modules.familyplanadd.networking.FamilyPlanAddNetworkingInput;
import com.lolaspeak.lolaspeak.modules.familyplanadd.presenter.FamilyPlanAddPresenterInput;
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.MixpanelAnalyticsInput;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;

/* compiled from: FamilyPlanAddInteractor.kt */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u00012\u00020\u0002B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0016J\b\u0010\u0011\u001a\u00020\u000eH\u0016R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0012\u0010\u0012\u001a\u00020\u0013X\u0096\u0005¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/familyplanadd/interactor/FamilyPlanAddInteractor;", "Lcom/lolaspeak/lolaspeak/modules/familyplanadd/interactor/FamilyPlanAddInteractorInput;", "Lkotlinx/coroutines/CoroutineScope;", "presenter", "Lcom/lolaspeak/lolaspeak/modules/familyplanadd/presenter/FamilyPlanAddPresenterInput;", "networking", "Lcom/lolaspeak/lolaspeak/modules/familyplanadd/networking/FamilyPlanAddNetworkingInput;", "mixpanelAnalytics", "Lcom/lolaspeak/lolaspeak/services/analytics/mixpanel/MixpanelAnalyticsInput;", "<init>", "(Lcom/lolaspeak/lolaspeak/modules/familyplanadd/presenter/FamilyPlanAddPresenterInput;Lcom/lolaspeak/lolaspeak/modules/familyplanadd/networking/FamilyPlanAddNetworkingInput;Lcom/lolaspeak/lolaspeak/services/analytics/mixpanel/MixpanelAnalyticsInput;)V", "requestInProgress", "Ljava/util/concurrent/atomic/AtomicBoolean;", "requestAddAccount", "", "text", "", "close", "coroutineContext", "Lkotlin/coroutines/CoroutineContext;", "getCoroutineContext", "()Lkotlin/coroutines/CoroutineContext;", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class FamilyPlanAddInteractor implements FamilyPlanAddInteractorInput, CoroutineScope {
    private final /* synthetic */ CoroutineScope $$delegate_0;
    private final MixpanelAnalyticsInput mixpanelAnalytics;
    private final FamilyPlanAddNetworkingInput networking;
    private final FamilyPlanAddPresenterInput presenter;
    private final AtomicBoolean requestInProgress;

    @Override // kotlinx.coroutines.CoroutineScope
    public CoroutineContext getCoroutineContext() {
        return this.$$delegate_0.getCoroutineContext();
    }

    public FamilyPlanAddInteractor(FamilyPlanAddPresenterInput presenter, FamilyPlanAddNetworkingInput networking, MixpanelAnalyticsInput mixpanelAnalytics) {
        Intrinsics.checkNotNullParameter(presenter, "presenter");
        Intrinsics.checkNotNullParameter(networking, "networking");
        Intrinsics.checkNotNullParameter(mixpanelAnalytics, "mixpanelAnalytics");
        this.$$delegate_0 = CoroutineScopeKt.MainScope();
        this.presenter = presenter;
        this.networking = networking;
        this.mixpanelAnalytics = mixpanelAnalytics;
        this.requestInProgress = new AtomicBoolean(false);
    }

    @Override // com.lolaspeak.lolaspeak.modules.familyplanadd.interactor.FamilyPlanAddInteractorInput
    public void requestAddAccount(String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        if (this.requestInProgress.get()) {
            return;
        }
        String obj = StringsKt.trim((CharSequence) text).toString();
        if (ValidationHelper.INSTANCE.isValidEmail(obj)) {
            this.presenter.presentButtonLoader(true);
            this.presenter.presentHideKeyboard();
            BuildersKt.launch(this, Dispatchers.getIO(), null, new FamilyPlanAddInteractor$requestAddAccount$1(this, obj, null), 2, null);
            return;
        }
        this.presenter.presentIncorrectEmailBanner();
    }

    @Override // com.lolaspeak.lolaspeak.modules.familyplanadd.interactor.FamilyPlanAddInteractorInput
    public void close() {
        this.presenter.close();
    }
}
