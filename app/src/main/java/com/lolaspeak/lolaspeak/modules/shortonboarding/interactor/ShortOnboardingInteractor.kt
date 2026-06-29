package com.lolaspeak.lolaspeak.modules.shortonboarding.interactor;

import com.lolaspeak.lolaspeak.modules.shortonboarding.model.ShortOnboardingHelper;
import com.lolaspeak.lolaspeak.modules.shortonboarding.model.ShortOnboardingPageItem;
import com.lolaspeak.lolaspeak.modules.shortonboarding.model.ShortOnboardingPageType;
import com.lolaspeak.lolaspeak.modules.shortonboarding.presenter.ShortOnboardingPresenterInput;
import com.lolaspeak.lolaspeak.services.analytics.internal.InternalAnalyticsInput;
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.MixpanelAnalyticsInput;
import com.lolaspeak.lolaspeak.services.remoteconfig.RemoteConfigServiceInput;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;

/* compiled from: ShortOnboardingInteractor.kt */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u00012\u00020\u0002B?\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000e\u001a\u00020\u000f¢\u0006\u0004\b\u0010\u0010\u0011J\b\u0010\u0018\u001a\u00020\u0019H\u0016J\b\u0010\u001a\u001a\u00020\u0019H\u0016J\b\u0010\u001b\u001a\u00020\u0019H\u0016R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00160\u0015X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0012\u0010\u001c\u001a\u00020\u001dX\u0096\u0005¢\u0006\u0006\u001a\u0004\b\u001e\u0010\u001f¨\u0006 "}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/shortonboarding/interactor/ShortOnboardingInteractor;", "Lcom/lolaspeak/lolaspeak/modules/shortonboarding/interactor/ShortOnboardingInteractorInput;", "Lkotlinx/coroutines/CoroutineScope;", "presenter", "Lcom/lolaspeak/lolaspeak/modules/shortonboarding/presenter/ShortOnboardingPresenterInput;", "mixpanelAnalytics", "Lcom/lolaspeak/lolaspeak/services/analytics/mixpanel/MixpanelAnalyticsInput;", "internalAnalytics", "Lcom/lolaspeak/lolaspeak/services/analytics/internal/InternalAnalyticsInput;", "remoteConfigService", "Lcom/lolaspeak/lolaspeak/services/remoteconfig/RemoteConfigServiceInput;", "isSubscribed", "", "freeTrialAvailable", "freeTrialDays", "", "<init>", "(Lcom/lolaspeak/lolaspeak/modules/shortonboarding/presenter/ShortOnboardingPresenterInput;Lcom/lolaspeak/lolaspeak/services/analytics/mixpanel/MixpanelAnalyticsInput;Lcom/lolaspeak/lolaspeak/services/analytics/internal/InternalAnalyticsInput;Lcom/lolaspeak/lolaspeak/services/remoteconfig/RemoteConfigServiceInput;ZZI)V", "totalPageCount", "currentPageIndex", "pages", "", "Lcom/lolaspeak/lolaspeak/modules/shortonboarding/model/ShortOnboardingPageItem;", "abTest19", "initialize", "", "requestNextPage", "requestPrevPage", "coroutineContext", "Lkotlin/coroutines/CoroutineContext;", "getCoroutineContext", "()Lkotlin/coroutines/CoroutineContext;", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class ShortOnboardingInteractor implements ShortOnboardingInteractorInput, CoroutineScope {
    private final /* synthetic */ CoroutineScope $$delegate_0;
    private final boolean abTest19;
    private int currentPageIndex;
    private final boolean freeTrialAvailable;
    private final int freeTrialDays;
    private final InternalAnalyticsInput internalAnalytics;
    private final boolean isSubscribed;
    private final MixpanelAnalyticsInput mixpanelAnalytics;
    private List<ShortOnboardingPageItem> pages;
    private final ShortOnboardingPresenterInput presenter;
    private final RemoteConfigServiceInput remoteConfigService;
    private int totalPageCount;

    @Override // kotlinx.coroutines.CoroutineScope
    public CoroutineContext getCoroutineContext() {
        return this.$$delegate_0.getCoroutineContext();
    }

    public ShortOnboardingInteractor(ShortOnboardingPresenterInput presenter, MixpanelAnalyticsInput mixpanelAnalytics, InternalAnalyticsInput internalAnalytics, RemoteConfigServiceInput remoteConfigService, boolean z, boolean z2, int i) {
        Intrinsics.checkNotNullParameter(presenter, "presenter");
        Intrinsics.checkNotNullParameter(mixpanelAnalytics, "mixpanelAnalytics");
        Intrinsics.checkNotNullParameter(internalAnalytics, "internalAnalytics");
        Intrinsics.checkNotNullParameter(remoteConfigService, "remoteConfigService");
        this.$$delegate_0 = CoroutineScopeKt.MainScope();
        this.presenter = presenter;
        this.mixpanelAnalytics = mixpanelAnalytics;
        this.internalAnalytics = internalAnalytics;
        this.remoteConfigService = remoteConfigService;
        this.isSubscribed = z;
        this.freeTrialAvailable = z2;
        this.freeTrialDays = i;
        this.pages = CollectionsKt.emptyList();
        this.abTest19 = remoteConfigService.getAbTest19();
    }

    @Override // com.lolaspeak.lolaspeak.modules.shortonboarding.interactor.ShortOnboardingInteractorInput
    public void initialize() {
        ShortOnboardingPageItem shortOnboardingPageItem;
        BuildersKt.launch(this, Dispatchers.getIO(), null, new ShortOnboardingInteractor$initialize$1(this, null), 2, null);
        List<ShortOnboardingPageType> screenScenario = ShortOnboardingHelper.INSTANCE.getScreenScenario();
        ArrayList arrayList = new ArrayList();
        for (ShortOnboardingPageType shortOnboardingPageType : screenScenario) {
            if (shortOnboardingPageType == ShortOnboardingPageType.FREE_TRIAL_ENABLED) {
                shortOnboardingPageItem = this.freeTrialAvailable ? new ShortOnboardingPageItem(shortOnboardingPageType, this.freeTrialDays) : null;
            } else {
                shortOnboardingPageItem = new ShortOnboardingPageItem(shortOnboardingPageType, 0, 2, null);
            }
            if (shortOnboardingPageItem != null) {
                arrayList.add(shortOnboardingPageItem);
            }
        }
        ArrayList arrayList2 = arrayList;
        this.pages = arrayList2;
        this.totalPageCount = arrayList2.size();
        this.presenter.displayPages(this.pages);
    }

    @Override // com.lolaspeak.lolaspeak.modules.shortonboarding.interactor.ShortOnboardingInteractorInput
    public void requestNextPage() {
        int i = this.currentPageIndex + 1;
        this.currentPageIndex = i;
        if (i == this.totalPageCount) {
            if (this.isSubscribed) {
                this.presenter.presentLanguagesActivity();
                return;
            } else {
                this.presenter.presentPaywall();
                return;
            }
        }
        this.presenter.presentPage(i);
        ShortOnboardingPageItem shortOnboardingPageItem = (ShortOnboardingPageItem) CollectionsKt.getOrNull(this.pages, this.currentPageIndex);
        if ((shortOnboardingPageItem != null ? shortOnboardingPageItem.getType() : null) == ShortOnboardingPageType.WHAT_YOU_GET) {
            this.presenter.presentWhatYouGetPaging(this.currentPageIndex);
        }
        if (this.freeTrialAvailable) {
            ShortOnboardingPageItem shortOnboardingPageItem2 = (ShortOnboardingPageItem) CollectionsKt.getOrNull(this.pages, this.currentPageIndex);
            if ((shortOnboardingPageItem2 != null ? shortOnboardingPageItem2.getType() : null) == ShortOnboardingPageType.FREE_TRIAL_ENABLED) {
                this.presenter.presentFreeTrialEnabled(this.currentPageIndex);
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:4:0x000a, code lost:
    
        if (r3.currentPageIndex == (r3.totalPageCount - 1)) goto L8;
     */
    @Override // com.lolaspeak.lolaspeak.modules.shortonboarding.interactor.ShortOnboardingInteractorInput
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void requestPrevPage() {
        /*
            r3 = this;
            boolean r0 = r3.freeTrialAvailable
            if (r0 == 0) goto Ld
            int r0 = r3.currentPageIndex
            int r1 = r3.totalPageCount
            r2 = 1
            int r1 = r1 - r2
            if (r0 != r1) goto Ld
            goto Le
        Ld:
            r2 = 0
        Le:
            int r0 = r3.currentPageIndex
            if (r0 <= 0) goto L1d
            if (r2 != 0) goto L1d
            int r0 = r0 + (-1)
            r3.currentPageIndex = r0
            com.lolaspeak.lolaspeak.modules.shortonboarding.presenter.ShortOnboardingPresenterInput r3 = r3.presenter
            r3.presentPage(r0)
        L1d:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.modules.shortonboarding.interactor.ShortOnboardingInteractor.requestPrevPage():void");
    }
}
