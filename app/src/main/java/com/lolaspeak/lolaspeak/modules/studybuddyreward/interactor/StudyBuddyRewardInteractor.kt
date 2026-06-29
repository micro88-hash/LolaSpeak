package com.lolaspeak.lolaspeak.modules.studybuddyreward.interactor;

import com.lolaspeak.lolaspeak.modules.paywall.model.PaywallType;
import com.lolaspeak.lolaspeak.modules.studybuddy.networking.StudyBuddyNetworkingInput;
import com.lolaspeak.lolaspeak.modules.studybuddyreward.model.StudyBuddyResultGroup;
import com.lolaspeak.lolaspeak.modules.studybuddyreward.model.StudyBuddyResultItem;
import com.lolaspeak.lolaspeak.modules.studybuddyreward.presenter.StudyBuddyRewardPresenterInput;
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.MixpanelAnalyticsInput;
import com.lolaspeak.lolaspeak.services.localstorage.LocalStorageInput;
import com.lolaspeak.lolaspeak.services.paywall.PaywallServiceInput;
import com.lolaspeak.lolaspeak.services.paywall.model.PaywallInfo;
import com.lolaspeak.lolaspeak.services.user.User;
import com.lolaspeak.lolaspeak.services.user.UserInput;
import io.sentry.SentryBaseEvent;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;

/* compiled from: StudyBuddyRewardInteractor.kt */
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010\u0006\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u00012\u00020\u0002B=\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\u000f¢\u0006\u0004\b\u0010\u0010\u0011J\b\u0010\u0016\u001a\u00020\u0017H\u0016J\b\u0010\u0018\u001a\u00020\u0017H\u0016J\b\u0010\u0019\u001a\u00020\u0017H\u0016J\b\u0010\u001a\u001a\u00020\u0017H\u0016J\b\u0010\u001b\u001a\u00020\u0017H\u0002J\u0018\u0010\u001c\u001a\u00020\u00172\u0006\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020\u001eH\u0016J\b\u0010 \u001a\u00020\u0017H\u0016R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00150\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u0012\u0010!\u001a\u00020\"X\u0096\u0005¢\u0006\u0006\u001a\u0004\b#\u0010$¨\u0006%"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/studybuddyreward/interactor/StudyBuddyRewardInteractor;", "Lcom/lolaspeak/lolaspeak/modules/studybuddyreward/interactor/StudyBuddyRewardInteractorInput;", "Lkotlinx/coroutines/CoroutineScope;", "presenter", "Lcom/lolaspeak/lolaspeak/modules/studybuddyreward/presenter/StudyBuddyRewardPresenterInput;", "resultItems", "", "Lcom/lolaspeak/lolaspeak/modules/studybuddyreward/model/StudyBuddyResultItem;", "studyBuddyNetworking", "Lcom/lolaspeak/lolaspeak/modules/studybuddy/networking/StudyBuddyNetworkingInput;", "paywallService", "Lcom/lolaspeak/lolaspeak/services/paywall/PaywallServiceInput;", "mixpanelAnalytics", "Lcom/lolaspeak/lolaspeak/services/analytics/mixpanel/MixpanelAnalyticsInput;", "localStorage", "Lcom/lolaspeak/lolaspeak/services/localstorage/LocalStorageInput;", "<init>", "(Lcom/lolaspeak/lolaspeak/modules/studybuddyreward/presenter/StudyBuddyRewardPresenterInput;Ljava/util/List;Lcom/lolaspeak/lolaspeak/modules/studybuddy/networking/StudyBuddyNetworkingInput;Lcom/lolaspeak/lolaspeak/services/paywall/PaywallServiceInput;Lcom/lolaspeak/lolaspeak/services/analytics/mixpanel/MixpanelAnalyticsInput;Lcom/lolaspeak/lolaspeak/services/localstorage/LocalStorageInput;)V", "user", "Lcom/lolaspeak/lolaspeak/services/user/UserInput;", "groups", "Lcom/lolaspeak/lolaspeak/modules/studybuddyreward/model/StudyBuddyResultGroup;", "initialize", "", "requestClose", "requestNextPractice", "requestTryAgain", "showPaywall", "notifyProgressAnimationEnd", "x", "", "y", "reportIssue", "coroutineContext", "Lkotlin/coroutines/CoroutineContext;", "getCoroutineContext", "()Lkotlin/coroutines/CoroutineContext;", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class StudyBuddyRewardInteractor implements StudyBuddyRewardInteractorInput, CoroutineScope {
    private final /* synthetic */ CoroutineScope $$delegate_0;
    private List<StudyBuddyResultGroup> groups;
    private final LocalStorageInput localStorage;
    private final MixpanelAnalyticsInput mixpanelAnalytics;
    private final PaywallServiceInput paywallService;
    private final StudyBuddyRewardPresenterInput presenter;
    private final List<StudyBuddyResultItem> resultItems;
    private final StudyBuddyNetworkingInput studyBuddyNetworking;
    private final UserInput user;

    @Override // kotlinx.coroutines.CoroutineScope
    public CoroutineContext getCoroutineContext() {
        return this.$$delegate_0.getCoroutineContext();
    }

    public StudyBuddyRewardInteractor(StudyBuddyRewardPresenterInput presenter, List<StudyBuddyResultItem> resultItems, StudyBuddyNetworkingInput studyBuddyNetworking, PaywallServiceInput paywallService, MixpanelAnalyticsInput mixpanelAnalytics, LocalStorageInput localStorage) {
        Intrinsics.checkNotNullParameter(presenter, "presenter");
        Intrinsics.checkNotNullParameter(resultItems, "resultItems");
        Intrinsics.checkNotNullParameter(studyBuddyNetworking, "studyBuddyNetworking");
        Intrinsics.checkNotNullParameter(paywallService, "paywallService");
        Intrinsics.checkNotNullParameter(mixpanelAnalytics, "mixpanelAnalytics");
        Intrinsics.checkNotNullParameter(localStorage, "localStorage");
        this.$$delegate_0 = CoroutineScopeKt.MainScope();
        this.presenter = presenter;
        this.resultItems = resultItems;
        this.studyBuddyNetworking = studyBuddyNetworking;
        this.paywallService = paywallService;
        this.mixpanelAnalytics = mixpanelAnalytics;
        this.localStorage = localStorage;
        this.user = new User();
        this.groups = CollectionsKt.emptyList();
    }

    @Override // com.lolaspeak.lolaspeak.modules.studybuddyreward.interactor.StudyBuddyRewardInteractorInput
    public void initialize() {
        this.mixpanelAnalytics.BUDDY_VIEW_RESULTS();
        int i = 0;
        if (!this.resultItems.isEmpty()) {
            List<StudyBuddyResultItem> list = this.resultItems;
            if (!(list instanceof Collection) || !list.isEmpty()) {
                Iterator<T> it = list.iterator();
                while (it.hasNext()) {
                    if (((StudyBuddyResultItem) it.next()).isCorrect() && (i = i + 1) < 0) {
                        CollectionsKt.throwCountOverflow();
                    }
                }
            }
            int roundToInt = MathKt.roundToInt((i / this.resultItems.size()) * 100);
            List<StudyBuddyResultItem> list2 = this.resultItems;
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (Object obj : list2) {
                Boolean valueOf = Boolean.valueOf(((StudyBuddyResultItem) obj).isCorrect());
                Object obj2 = linkedHashMap.get(valueOf);
                if (obj2 == null) {
                    obj2 = (List) new ArrayList();
                    linkedHashMap.put(valueOf, obj2);
                }
                ((List) obj2).add(obj);
            }
            ArrayList arrayList = new ArrayList(linkedHashMap.size());
            for (Map.Entry entry : linkedHashMap.entrySet()) {
                arrayList.add(new StudyBuddyResultGroup((List) entry.getValue(), ((Boolean) entry.getKey()).booleanValue(), false, 4, null));
            }
            List<StudyBuddyResultGroup> sortedWith = CollectionsKt.sortedWith(arrayList, new Comparator() { // from class: com.lolaspeak.lolaspeak.modules.studybuddyreward.interactor.StudyBuddyRewardInteractor$initialize$$inlined$sortedByDescending$1
                /* JADX WARN: Multi-variable type inference failed */
                @Override // java.util.Comparator
                public final int compare(T t, T t2) {
                    return ComparisonsKt.compareValues(Boolean.valueOf(((StudyBuddyResultGroup) t2).isCorrect()), Boolean.valueOf(((StudyBuddyResultGroup) t).isCorrect()));
                }
            });
            this.groups = sortedWith;
            StudyBuddyResultGroup studyBuddyResultGroup = (StudyBuddyResultGroup) CollectionsKt.lastOrNull((List) sortedWith);
            if (studyBuddyResultGroup != null) {
                studyBuddyResultGroup.setExpanded(true);
            }
            this.presenter.presentScore(roundToInt);
            this.presenter.presentResultGroups(this.groups);
        } else {
            this.presenter.presentScore(0);
        }
        if (this.localStorage.getStudyBuddyFeedbackShown(this.user.getId())) {
            return;
        }
        this.localStorage.setStudyBuddyFeedbackShown(this.user.getId(), true);
        this.presenter.presentFeedbackModal();
    }

    @Override // com.lolaspeak.lolaspeak.modules.studybuddyreward.interactor.StudyBuddyRewardInteractorInput
    public void requestClose() {
        this.mixpanelAnalytics.BUDDY_CLOSE();
        this.presenter.close();
    }

    @Override // com.lolaspeak.lolaspeak.modules.studybuddyreward.interactor.StudyBuddyRewardInteractorInput
    public void requestNextPractice() {
        BuildersKt.launch(this, Dispatchers.getIO(), null, new StudyBuddyRewardInteractor$requestNextPractice$1(this, null), 2, null);
    }

    @Override // com.lolaspeak.lolaspeak.modules.studybuddyreward.interactor.StudyBuddyRewardInteractorInput
    public void requestTryAgain() {
        BuildersKt.launch(this, Dispatchers.getIO(), null, new StudyBuddyRewardInteractor$requestTryAgain$1(this, null), 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void showPaywall() {
        PaywallInfo currentPaywallInfo = this.paywallService.getCurrentPaywallInfo();
        PaywallType paywallType = currentPaywallInfo != null ? currentPaywallInfo.getPaywallType() : null;
        if (paywallType == null || paywallType == PaywallType.NONE) {
            return;
        }
        if (paywallType == PaywallType.WINBACK_OFFER) {
            this.presenter.presentWinbackOffer();
        } else {
            this.presenter.presentPaywall();
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.studybuddyreward.interactor.StudyBuddyRewardInteractorInput
    public void notifyProgressAnimationEnd(double x, double y) {
        this.presenter.stopProgressAudio();
        this.presenter.presentProgressCompletedAudio();
    }

    @Override // com.lolaspeak.lolaspeak.modules.studybuddyreward.interactor.StudyBuddyRewardInteractorInput
    public void reportIssue() {
        this.presenter.presentIssueReportModal();
    }
}
