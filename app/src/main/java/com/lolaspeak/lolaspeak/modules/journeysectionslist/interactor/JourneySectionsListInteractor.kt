package com.lolaspeak.lolaspeak.modules.journeysectionslist.interactor;

import com.lolaspeak.lolaspeak.modules.englishlevel.networking.EnglishLevelNetworkingInput;
import com.lolaspeak.lolaspeak.modules.journeysectionslist.model.JourneySectionsListItem;
import com.lolaspeak.lolaspeak.modules.journeysectionslist.networking.JourneySectionsListNetworkingInput;
import com.lolaspeak.lolaspeak.modules.journeysectionslist.presenter.JourneySectionsListPresenterInput;
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.MixpanelAnalyticsInput;
import com.lolaspeak.lolaspeak.services.user.User;
import com.lolaspeak.lolaspeak.services.user.UserInput;
import io.sentry.SentryBaseEvent;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* compiled from: JourneySectionsListInteractor.kt */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u00012\u00020\u0002B'\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\fJ\b\u0010\u0011\u001a\u00020\u0012H\u0016J\b\u0010\u0013\u001a\u00020\u0012H\u0016J\u0010\u0010\u0014\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u0016H\u0016R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u000f\u001a\u0004\u0018\u00010\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u0017\u001a\u00020\u0018X\u0096\u0005¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u001a¨\u0006\u001b"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/journeysectionslist/interactor/JourneySectionsListInteractor;", "Lcom/lolaspeak/lolaspeak/modules/journeysectionslist/interactor/JourneySectionsListInteractorInput;", "Lkotlinx/coroutines/CoroutineScope;", "presenter", "Lcom/lolaspeak/lolaspeak/modules/journeysectionslist/presenter/JourneySectionsListPresenterInput;", "journeySectionsListNetworking", "Lcom/lolaspeak/lolaspeak/modules/journeysectionslist/networking/JourneySectionsListNetworkingInput;", "englishLevelNetworking", "Lcom/lolaspeak/lolaspeak/modules/englishlevel/networking/EnglishLevelNetworkingInput;", "mixpanelAnalytics", "Lcom/lolaspeak/lolaspeak/services/analytics/mixpanel/MixpanelAnalyticsInput;", "<init>", "(Lcom/lolaspeak/lolaspeak/modules/journeysectionslist/presenter/JourneySectionsListPresenterInput;Lcom/lolaspeak/lolaspeak/modules/journeysectionslist/networking/JourneySectionsListNetworkingInput;Lcom/lolaspeak/lolaspeak/modules/englishlevel/networking/EnglishLevelNetworkingInput;Lcom/lolaspeak/lolaspeak/services/analytics/mixpanel/MixpanelAnalyticsInput;)V", "user", "Lcom/lolaspeak/lolaspeak/services/user/UserInput;", "fetchItemsJob", "Lkotlinx/coroutines/Job;", "initialize", "", "close", "requestJourneySection", "section", "Lcom/lolaspeak/lolaspeak/modules/journeysectionslist/model/JourneySectionsListItem;", "coroutineContext", "Lkotlin/coroutines/CoroutineContext;", "getCoroutineContext", "()Lkotlin/coroutines/CoroutineContext;", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class JourneySectionsListInteractor implements JourneySectionsListInteractorInput, CoroutineScope {
    private final /* synthetic */ CoroutineScope $$delegate_0;
    private final EnglishLevelNetworkingInput englishLevelNetworking;
    private Job fetchItemsJob;
    private final JourneySectionsListNetworkingInput journeySectionsListNetworking;
    private final MixpanelAnalyticsInput mixpanelAnalytics;
    private final JourneySectionsListPresenterInput presenter;
    private final UserInput user;

    /* compiled from: JourneySectionsListInteractor.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[JourneySectionsListItem.State.values().length];
            try {
                iArr[JourneySectionsListItem.State.COMPLETED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[JourneySectionsListItem.State.CURRENT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[JourneySectionsListItem.State.LOCKED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    @Override // kotlinx.coroutines.CoroutineScope
    public CoroutineContext getCoroutineContext() {
        return this.$$delegate_0.getCoroutineContext();
    }

    public JourneySectionsListInteractor(JourneySectionsListPresenterInput presenter, JourneySectionsListNetworkingInput journeySectionsListNetworking, EnglishLevelNetworkingInput englishLevelNetworking, MixpanelAnalyticsInput mixpanelAnalytics) {
        Intrinsics.checkNotNullParameter(presenter, "presenter");
        Intrinsics.checkNotNullParameter(journeySectionsListNetworking, "journeySectionsListNetworking");
        Intrinsics.checkNotNullParameter(englishLevelNetworking, "englishLevelNetworking");
        Intrinsics.checkNotNullParameter(mixpanelAnalytics, "mixpanelAnalytics");
        this.$$delegate_0 = CoroutineScopeKt.MainScope();
        this.presenter = presenter;
        this.journeySectionsListNetworking = journeySectionsListNetworking;
        this.englishLevelNetworking = englishLevelNetworking;
        this.mixpanelAnalytics = mixpanelAnalytics;
        this.user = new User();
    }

    @Override // com.lolaspeak.lolaspeak.modules.journeysectionslist.interactor.JourneySectionsListInteractorInput
    public void initialize() {
        Job launch$default;
        this.mixpanelAnalytics.JOURNEY_VIEW_SECTION_LIST();
        Job job = this.fetchItemsJob;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        launch$default = BuildersKt.launch(this, Dispatchers.getIO(), null, new JourneySectionsListInteractor$initialize$1(this, null), 2, null);
        this.fetchItemsJob = launch$default;
    }

    @Override // com.lolaspeak.lolaspeak.modules.journeysectionslist.interactor.JourneySectionsListInteractorInput
    public void close() {
        this.presenter.close();
    }

    @Override // com.lolaspeak.lolaspeak.modules.journeysectionslist.interactor.JourneySectionsListInteractorInput
    public void requestJourneySection(JourneySectionsListItem section) {
        Intrinsics.checkNotNullParameter(section, "section");
        int i = WhenMappings.$EnumSwitchMapping$0[section.getState().ordinal()];
        if (i == 1 || i == 2) {
            this.presenter.presentSelectedSectionResult(section.getId());
            close();
        } else {
            if (i != 3) {
                throw new NoWhenBranchMatchedException();
            }
            this.presenter.presentFutureContentHint();
        }
    }
}
