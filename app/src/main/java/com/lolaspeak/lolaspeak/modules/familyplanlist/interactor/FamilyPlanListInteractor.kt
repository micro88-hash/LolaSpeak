package com.lolaspeak.lolaspeak.modules.familyplanlist.interactor;

import com.lolaspeak.lolaspeak.modules.familyplanlist.model.FamilyPlanAccountIcon;
import com.lolaspeak.lolaspeak.modules.familyplanlist.networking.FamilyPlanListNetworkingInput;
import com.lolaspeak.lolaspeak.modules.familyplanlist.presenter.FamilyPlanListPresenterInput;
import com.lolaspeak.lolaspeak.networking.model.familyplan.FamilyPlanAccount;
import com.lolaspeak.lolaspeak.networking.model.familyplan.FamilyPlanDataResponse;
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.MixpanelAnalyticsInput;
import io.sentry.protocol.Response;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* compiled from: FamilyPlanListInteractor.kt */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u00012\u00020\u0002B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\b\u0010\r\u001a\u00020\u000eH\u0016J\u0010\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u0011H\u0002J\u0010\u0010\u0012\u001a\u00020\u000e2\u0006\u0010\u0013\u001a\u00020\u0014H\u0016J\b\u0010\u0015\u001a\u00020\u000eH\u0016J\b\u0010\u0016\u001a\u00020\u000eH\u0016R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u0017\u001a\u00020\u0018X\u0096\u0005¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u001a¨\u0006\u001b"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/familyplanlist/interactor/FamilyPlanListInteractor;", "Lcom/lolaspeak/lolaspeak/modules/familyplanlist/interactor/FamilyPlanListInteractorInput;", "Lkotlinx/coroutines/CoroutineScope;", "presenter", "Lcom/lolaspeak/lolaspeak/modules/familyplanlist/presenter/FamilyPlanListPresenterInput;", "networking", "Lcom/lolaspeak/lolaspeak/modules/familyplanlist/networking/FamilyPlanListNetworkingInput;", "mixpanelAnalytics", "Lcom/lolaspeak/lolaspeak/services/analytics/mixpanel/MixpanelAnalyticsInput;", "<init>", "(Lcom/lolaspeak/lolaspeak/modules/familyplanlist/presenter/FamilyPlanListPresenterInput;Lcom/lolaspeak/lolaspeak/modules/familyplanlist/networking/FamilyPlanListNetworkingInput;Lcom/lolaspeak/lolaspeak/services/analytics/mixpanel/MixpanelAnalyticsInput;)V", "initializationJob", "Lkotlinx/coroutines/Job;", "initialize", "", "showFamilyPlansData", "type", "Lcom/lolaspeak/lolaspeak/networking/model/familyplan/FamilyPlanDataResponse;", "requestDeleteAccount", "account", "Lcom/lolaspeak/lolaspeak/networking/model/familyplan/FamilyPlanAccount;", "requestAddAccount", "close", "coroutineContext", "Lkotlin/coroutines/CoroutineContext;", "getCoroutineContext", "()Lkotlin/coroutines/CoroutineContext;", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class FamilyPlanListInteractor implements FamilyPlanListInteractorInput, CoroutineScope {
    private final /* synthetic */ CoroutineScope $$delegate_0;
    private Job initializationJob;
    private final MixpanelAnalyticsInput mixpanelAnalytics;
    private final FamilyPlanListNetworkingInput networking;
    private final FamilyPlanListPresenterInput presenter;

    @Override // kotlinx.coroutines.CoroutineScope
    public CoroutineContext getCoroutineContext() {
        return this.$$delegate_0.getCoroutineContext();
    }

    public FamilyPlanListInteractor(FamilyPlanListPresenterInput presenter, FamilyPlanListNetworkingInput networking, MixpanelAnalyticsInput mixpanelAnalytics) {
        Intrinsics.checkNotNullParameter(presenter, "presenter");
        Intrinsics.checkNotNullParameter(networking, "networking");
        Intrinsics.checkNotNullParameter(mixpanelAnalytics, "mixpanelAnalytics");
        this.$$delegate_0 = CoroutineScopeKt.MainScope();
        this.presenter = presenter;
        this.networking = networking;
        this.mixpanelAnalytics = mixpanelAnalytics;
    }

    @Override // com.lolaspeak.lolaspeak.modules.familyplanlist.interactor.FamilyPlanListInteractorInput
    public void initialize() {
        Job launch$default;
        Job job = this.initializationJob;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        launch$default = BuildersKt.launch(this, Dispatchers.getIO(), null, new FamilyPlanListInteractor$initialize$1(this, null), 2, null);
        this.initializationJob = launch$default;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void showFamilyPlansData(FamilyPlanDataResponse response) {
        IntRange until = RangesKt.until(0, response.getTotalAmount());
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(until, 10));
        Iterator<Integer> it = until.iterator();
        while (it.hasNext()) {
            FamilyPlanAccount familyPlanAccount = (FamilyPlanAccount) CollectionsKt.getOrNull(response.getAccounts(), ((IntIterator) it).nextInt());
            arrayList.add(new FamilyPlanAccountIcon(familyPlanAccount != null ? familyPlanAccount.getState() : null));
        }
        this.presenter.presentAccountIcons(arrayList);
        this.presenter.presentUsageText(response.getUsedAmount(), response.getTotalAmount());
        this.presenter.presentAccountItems(response.getAccounts());
        this.presenter.presentAddButtonState(response.getUsedAmount() < response.getTotalAmount());
    }

    @Override // com.lolaspeak.lolaspeak.modules.familyplanlist.interactor.FamilyPlanListInteractorInput
    public void requestDeleteAccount(FamilyPlanAccount account) {
        Intrinsics.checkNotNullParameter(account, "account");
        BuildersKt.launch(this, Dispatchers.getIO(), null, new FamilyPlanListInteractor$requestDeleteAccount$1(this, account, null), 2, null);
    }

    @Override // com.lolaspeak.lolaspeak.modules.familyplanlist.interactor.FamilyPlanListInteractorInput
    public void requestAddAccount() {
        this.presenter.presentAddAccount();
    }

    @Override // com.lolaspeak.lolaspeak.modules.familyplanlist.interactor.FamilyPlanListInteractorInput
    public void close() {
        this.presenter.close();
    }
}
