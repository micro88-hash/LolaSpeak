package com.lolaspeak.lolaspeak.modules.freespeaking.interactor;

import com.lolaspeak.lolaspeak.modules.freespeaking.model.FreeSpeakingCategoryItem;
import com.lolaspeak.lolaspeak.modules.freespeaking.model.FreeSpeakingListType;
import com.lolaspeak.lolaspeak.modules.freespeaking.model.FreeSpeakingProgramItem;
import com.lolaspeak.lolaspeak.modules.freespeaking.model.FreeSpeakingProgramItemState;
import com.lolaspeak.lolaspeak.modules.freespeaking.model.FreeSpeakingProgramSection;
import com.lolaspeak.lolaspeak.modules.freespeaking.model.FreeSpeakingSelectedTopicItem;
import com.lolaspeak.lolaspeak.modules.freespeaking.model.ProgramSectionsScrollingParams;
import com.lolaspeak.lolaspeak.modules.freespeaking.networking.FreeSpeakingNetworkingInput;
import com.lolaspeak.lolaspeak.modules.freespeaking.presenter.FreeSpeakingPresenterInput;
import com.lolaspeak.lolaspeak.modules.freespeakingcategory.networking.FreeSpeakingCategoryNetworkingInput;
import com.lolaspeak.lolaspeak.modules.paywall.model.PaywallType;
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.MixpanelAnalyticsInput;
import com.lolaspeak.lolaspeak.services.leaderboard.LeaderboardMyXpServiceInput;
import com.lolaspeak.lolaspeak.services.localstorage.LocalStorageInput;
import com.lolaspeak.lolaspeak.services.paywall.PaywallServiceInput;
import com.lolaspeak.lolaspeak.services.paywall.model.PaywallInfo;
import com.lolaspeak.lolaspeak.services.user.User;
import com.lolaspeak.lolaspeak.services.user.UserInput;
import io.sentry.SentryBaseEvent;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* compiled from: FreeSpeakingInteractor.kt */
@Metadata(d1 = {"\u0000\u0094\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u00012\u00020\u0002B?\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\u0006\u0010\r\u001a\u00020\u000e\u0012\u0006\u0010\u000f\u001a\u00020\u0010¢\u0006\u0004\b\u0011\u0010\u0012J\b\u0010(\u001a\u00020)H\u0002J\u000e\u0010*\u001a\u00020)H\u0082@¢\u0006\u0002\u0010+J\u000e\u0010,\u001a\u00020)H\u0082@¢\u0006\u0002\u0010+J\b\u0010-\u001a\u00020\u0018H\u0002J\b\u0010.\u001a\u00020)H\u0002J\b\u0010/\u001a\u00020)H\u0016J\b\u00100\u001a\u00020)H\u0016J\b\u00101\u001a\u00020)H\u0002J\u0010\u00102\u001a\u00020)2\u0006\u00103\u001a\u000204H\u0016J\u0010\u00105\u001a\u00020)2\u0006\u00106\u001a\u00020\u0018H\u0016J\b\u00107\u001a\u00020)H\u0002J\b\u00108\u001a\u00020)H\u0016J\b\u00109\u001a\u00020)H\u0016J\b\u0010:\u001a\u00020)H\u0016J\u0010\u0010;\u001a\u00020)2\u0006\u0010<\u001a\u00020\u0018H\u0016J\u0010\u0010=\u001a\u00020)2\u0006\u00103\u001a\u00020>H\u0016J\b\u0010?\u001a\u00020)H\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0013\u001a\u0004\u0018\u00010\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0016X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0018X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u001aX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001d0\u001cX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\u0018X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001f\u001a\u00020\u0018X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010 \u001a\u00020!X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\"\u001a\u00020#X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010$\u001a\u00020\u0018X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010%\u001a\b\u0012\u0004\u0012\u00020&0\u001cX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010'\u001a\u00020\u0018X\u0082\u000e¢\u0006\u0002\n\u0000R\u0012\u0010@\u001a\u00020AX\u0096\u0005¢\u0006\u0006\u001a\u0004\bB\u0010C¨\u0006D"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/freespeaking/interactor/FreeSpeakingInteractor;", "Lcom/lolaspeak/lolaspeak/modules/freespeaking/interactor/FreeSpeakingInteractorInput;", "Lkotlinx/coroutines/CoroutineScope;", "presenter", "Lcom/lolaspeak/lolaspeak/modules/freespeaking/presenter/FreeSpeakingPresenterInput;", "freeSpeakingNetworking", "Lcom/lolaspeak/lolaspeak/modules/freespeaking/networking/FreeSpeakingNetworkingInput;", "freeSpeakingCategoryNetworking", "Lcom/lolaspeak/lolaspeak/modules/freespeakingcategory/networking/FreeSpeakingCategoryNetworkingInput;", "paywallService", "Lcom/lolaspeak/lolaspeak/services/paywall/PaywallServiceInput;", "leaderboardMyXpService", "Lcom/lolaspeak/lolaspeak/services/leaderboard/LeaderboardMyXpServiceInput;", "mixpanelAnalytics", "Lcom/lolaspeak/lolaspeak/services/analytics/mixpanel/MixpanelAnalyticsInput;", "localStorage", "Lcom/lolaspeak/lolaspeak/services/localstorage/LocalStorageInput;", "<init>", "(Lcom/lolaspeak/lolaspeak/modules/freespeaking/presenter/FreeSpeakingPresenterInput;Lcom/lolaspeak/lolaspeak/modules/freespeaking/networking/FreeSpeakingNetworkingInput;Lcom/lolaspeak/lolaspeak/modules/freespeakingcategory/networking/FreeSpeakingCategoryNetworkingInput;Lcom/lolaspeak/lolaspeak/services/paywall/PaywallServiceInput;Lcom/lolaspeak/lolaspeak/services/leaderboard/LeaderboardMyXpServiceInput;Lcom/lolaspeak/lolaspeak/services/analytics/mixpanel/MixpanelAnalyticsInput;Lcom/lolaspeak/lolaspeak/services/localstorage/LocalStorageInput;)V", "initializationJob", "Lkotlinx/coroutines/Job;", "user", "Lcom/lolaspeak/lolaspeak/services/user/UserInput;", "completedTopicItemsCount", "", "freeSpeakingByTopicAvailable", "", "freeSpeakingSelectedTopicItems", "", "Lcom/lolaspeak/lolaspeak/modules/freespeaking/model/FreeSpeakingSelectedTopicItem;", "currentSelectedTopicItemId", "lastPracticedTopicItemId", "listType", "Lcom/lolaspeak/lolaspeak/modules/freespeaking/model/FreeSpeakingListType;", "isFirstLoad", "Ljava/util/concurrent/atomic/AtomicBoolean;", "expandedSectionIndex", "speakingProgramSections", "Lcom/lolaspeak/lolaspeak/modules/freespeaking/model/FreeSpeakingProgramSection;", "lastCurrentItemIndex", "initialize", "", "updateTopics", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "updateProgram", "getCurrentItemIndexInExpandedSection", "checkFeedbackNeeded", "close", "onResume", "checkXpChange", "requestCategoryTopicItemsList", "item", "Lcom/lolaspeak/lolaspeak/modules/freespeaking/model/FreeSpeakingCategoryItem;", "setCurrentFreeSpeakingTopic", "position", "updateStartTopicItemButton", "startSelectedTopicItem", "requestFreeSpeakingProgram", "requestFreeSpeakingTopics", "onSectionSelected", "index", "requestProgramItem", "Lcom/lolaspeak/lolaspeak/modules/freespeaking/model/FreeSpeakingProgramItem;", "showPaywall", "coroutineContext", "Lkotlin/coroutines/CoroutineContext;", "getCoroutineContext", "()Lkotlin/coroutines/CoroutineContext;", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class FreeSpeakingInteractor implements FreeSpeakingInteractorInput, CoroutineScope {
    private final /* synthetic */ CoroutineScope $$delegate_0;
    private int completedTopicItemsCount;
    private int currentSelectedTopicItemId;
    private int expandedSectionIndex;
    private boolean freeSpeakingByTopicAvailable;
    private final FreeSpeakingCategoryNetworkingInput freeSpeakingCategoryNetworking;
    private final FreeSpeakingNetworkingInput freeSpeakingNetworking;
    private List<FreeSpeakingSelectedTopicItem> freeSpeakingSelectedTopicItems;
    private Job initializationJob;
    private final AtomicBoolean isFirstLoad;
    private int lastCurrentItemIndex;
    private int lastPracticedTopicItemId;
    private final LeaderboardMyXpServiceInput leaderboardMyXpService;
    private FreeSpeakingListType listType;
    private final LocalStorageInput localStorage;
    private final MixpanelAnalyticsInput mixpanelAnalytics;
    private final PaywallServiceInput paywallService;
    private final FreeSpeakingPresenterInput presenter;
    private List<FreeSpeakingProgramSection> speakingProgramSections;
    private final UserInput user;

    /* compiled from: FreeSpeakingInteractor.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[FreeSpeakingProgramItemState.values().length];
            try {
                iArr[FreeSpeakingProgramItemState.NORMAL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[FreeSpeakingProgramItemState.CURRENT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[FreeSpeakingProgramItemState.FUTURE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[FreeSpeakingProgramItemState.LOCKED.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    @Override // kotlinx.coroutines.CoroutineScope
    public CoroutineContext getCoroutineContext() {
        return this.$$delegate_0.getCoroutineContext();
    }

    public FreeSpeakingInteractor(FreeSpeakingPresenterInput presenter, FreeSpeakingNetworkingInput freeSpeakingNetworking, FreeSpeakingCategoryNetworkingInput freeSpeakingCategoryNetworking, PaywallServiceInput paywallService, LeaderboardMyXpServiceInput leaderboardMyXpService, MixpanelAnalyticsInput mixpanelAnalytics, LocalStorageInput localStorage) {
        Intrinsics.checkNotNullParameter(presenter, "presenter");
        Intrinsics.checkNotNullParameter(freeSpeakingNetworking, "freeSpeakingNetworking");
        Intrinsics.checkNotNullParameter(freeSpeakingCategoryNetworking, "freeSpeakingCategoryNetworking");
        Intrinsics.checkNotNullParameter(paywallService, "paywallService");
        Intrinsics.checkNotNullParameter(leaderboardMyXpService, "leaderboardMyXpService");
        Intrinsics.checkNotNullParameter(mixpanelAnalytics, "mixpanelAnalytics");
        Intrinsics.checkNotNullParameter(localStorage, "localStorage");
        this.$$delegate_0 = CoroutineScopeKt.MainScope();
        this.presenter = presenter;
        this.freeSpeakingNetworking = freeSpeakingNetworking;
        this.freeSpeakingCategoryNetworking = freeSpeakingCategoryNetworking;
        this.paywallService = paywallService;
        this.leaderboardMyXpService = leaderboardMyXpService;
        this.mixpanelAnalytics = mixpanelAnalytics;
        this.localStorage = localStorage;
        this.user = new User();
        this.completedTopicItemsCount = -1;
        this.freeSpeakingSelectedTopicItems = CollectionsKt.emptyList();
        this.listType = FreeSpeakingListType.PROGRAM;
        this.isFirstLoad = new AtomicBoolean(true);
        this.expandedSectionIndex = -1;
        this.speakingProgramSections = CollectionsKt.emptyList();
        this.lastCurrentItemIndex = -1;
    }

    private final void initialize() {
        Job launch$default;
        Job job = this.initializationJob;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        launch$default = BuildersKt.launch(this, Dispatchers.getIO(), null, new FreeSpeakingInteractor$initialize$1(this, null), 2, null);
        this.initializationJob = launch$default;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:73:0x0219, code lost:
    
        if (kotlinx.coroutines.BuildersKt.withContext(r5, r8, r2) == r3) goto L79;
     */
    /* JADX WARN: Removed duplicated region for block: B:24:0x00df  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00e4  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x021f  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00e1  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x00c7  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x002b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object updateTopics(kotlin.coroutines.Continuation<? super kotlin.Unit> r21) {
        /*
            Method dump skipped, instructions count: 546
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.modules.freespeaking.interactor.FreeSpeakingInteractor.updateTopics(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:100:0x025e, code lost:
    
        r15 = r1.nextIndex();
     */
    /* JADX WARN: Code restructure failed: missing block: B:101:0x0264, code lost:
    
        r32.expandedSectionIndex = r15;
        r1 = r32.speakingProgramSections;
        r4 = new java.util.ArrayList(kotlin.collections.CollectionsKt.collectionSizeOrDefault(r1, 10));
        r1 = r1.iterator();
        r5 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:103:0x0280, code lost:
    
        if (r1.hasNext() == false) goto L154;
     */
    /* JADX WARN: Code restructure failed: missing block: B:104:0x0282, code lost:
    
        r7 = r1.next();
        r8 = r5 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:105:0x0288, code lost:
    
        if (r5 >= 0) goto L115;
     */
    /* JADX WARN: Code restructure failed: missing block: B:106:0x028a, code lost:
    
        kotlin.collections.CollectionsKt.throwIndexOverflow();
     */
    /* JADX WARN: Code restructure failed: missing block: B:107:0x028d, code lost:
    
        r20 = (com.lolaspeak.lolaspeak.modules.freespeaking.model.FreeSpeakingProgramSection) r7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:108:0x0293, code lost:
    
        if (r5 != r32.expandedSectionIndex) goto L118;
     */
    /* JADX WARN: Code restructure failed: missing block: B:109:0x0295, code lost:
    
        r27 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:111:0x029a, code lost:
    
        r4.add(com.lolaspeak.lolaspeak.modules.freespeaking.model.FreeSpeakingProgramSection.copy$default(r20, 0, null, null, false, false, false, r27, null, 191, null));
        r5 = r8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:112:0x0298, code lost:
    
        r27 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:115:0x02b5, code lost:
    
        r32.speakingProgramSections = r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:120:0x030e, code lost:
    
        if (kotlinx.coroutines.BuildersKt.withContext(r4, r5, r2) == r3) goto L127;
     */
    /* JADX WARN: Code restructure failed: missing block: B:129:0x0263, code lost:
    
        r15 = r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:133:0x021a, code lost:
    
        if (r32.expandedSectionIndex == r4) goto L94;
     */
    /* JADX WARN: Code restructure failed: missing block: B:85:0x020e, code lost:
    
        if (r32.expandedSectionIndex != (-1)) goto L90;
     */
    /* JADX WARN: Code restructure failed: missing block: B:86:0x021c, code lost:
    
        r1 = r32.speakingProgramSections;
        r1 = r1.listIterator(r1.size());
     */
    /* JADX WARN: Code restructure failed: missing block: B:88:0x022a, code lost:
    
        if (r1.hasPrevious() == false) goto L148;
     */
    /* JADX WARN: Code restructure failed: missing block: B:89:0x022c, code lost:
    
        r5 = r1.previous().getItems();
     */
    /* JADX WARN: Code restructure failed: missing block: B:90:0x023a, code lost:
    
        if ((r5 instanceof java.util.Collection) == false) goto L147;
     */
    /* JADX WARN: Code restructure failed: missing block: B:92:0x0243, code lost:
    
        if (r5.isEmpty() == false) goto L146;
     */
    /* JADX WARN: Code restructure failed: missing block: B:94:0x0246, code lost:
    
        r5 = r5.iterator();
     */
    /* JADX WARN: Code restructure failed: missing block: B:96:0x024e, code lost:
    
        if (r5.hasNext() == false) goto L152;
     */
    /* JADX WARN: Code restructure failed: missing block: B:98:0x025c, code lost:
    
        if (((com.lolaspeak.lolaspeak.modules.freespeaking.model.FreeSpeakingProgramItem) r5.next()).getState() != com.lolaspeak.lolaspeak.modules.freespeaking.model.FreeSpeakingProgramItemState.NORMAL) goto L153;
     */
    /* JADX WARN: Removed duplicated region for block: B:142:0x0314  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x00cb  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x00d5  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x002b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object updateProgram(kotlin.coroutines.Continuation<? super kotlin.Unit> r33) {
        /*
            Method dump skipped, instructions count: 791
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.modules.freespeaking.interactor.FreeSpeakingInteractor.updateProgram(kotlin.coroutines.Continuation):java.lang.Object");
    }

    private final int getCurrentItemIndexInExpandedSection() {
        Object obj;
        List<FreeSpeakingProgramItem> items;
        Iterator<T> it = this.speakingProgramSections.iterator();
        while (true) {
            if (!it.hasNext()) {
                obj = null;
                break;
            }
            obj = it.next();
            if (((FreeSpeakingProgramSection) obj).getExpanded()) {
                break;
            }
        }
        FreeSpeakingProgramSection freeSpeakingProgramSection = (FreeSpeakingProgramSection) obj;
        if (freeSpeakingProgramSection != null && (items = freeSpeakingProgramSection.getItems()) != null) {
            Iterator<FreeSpeakingProgramItem> it2 = items.iterator();
            int i = 0;
            while (it2.hasNext()) {
                if (it2.next().getState() == FreeSpeakingProgramItemState.CURRENT) {
                    return i;
                }
                i++;
            }
        }
        return -1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void checkFeedbackNeeded() {
        int i;
        List<FreeSpeakingSelectedTopicItem> list = this.freeSpeakingSelectedTopicItems;
        int i2 = 0;
        if ((list instanceof Collection) && list.isEmpty()) {
            i = 0;
        } else {
            Iterator<T> it = list.iterator();
            i = 0;
            while (it.hasNext()) {
                if (((FreeSpeakingSelectedTopicItem) it.next()).getCompleted() && (i = i + 1) < 0) {
                    CollectionsKt.throwCountOverflow();
                }
            }
        }
        List<FreeSpeakingProgramSection> list2 = this.speakingProgramSections;
        ArrayList arrayList = new ArrayList();
        Iterator<T> it2 = list2.iterator();
        while (it2.hasNext()) {
            CollectionsKt.addAll(arrayList, ((FreeSpeakingProgramSection) it2.next()).getItems());
        }
        ArrayList arrayList2 = arrayList;
        if (!(arrayList2 instanceof Collection) || !arrayList2.isEmpty()) {
            Iterator it3 = arrayList2.iterator();
            while (it3.hasNext()) {
                if (((FreeSpeakingProgramItem) it3.next()).getCompleted() && (i2 = i2 + 1) < 0) {
                    CollectionsKt.throwCountOverflow();
                }
            }
        }
        int i3 = i + i2;
        if (!this.localStorage.getFreeSpeakingFeedbackShown(this.user.getId()) && this.completedTopicItemsCount == 0 && i3 == 1) {
            this.localStorage.setFreeSpeakingFeedbackShown(this.user.getId(), true);
            this.presenter.presentFeedbackModal(this.lastPracticedTopicItemId);
        }
        this.completedTopicItemsCount = i3;
    }

    @Override // com.lolaspeak.lolaspeak.modules.freespeaking.interactor.FreeSpeakingInteractorInput
    public void close() {
        this.presenter.close();
    }

    @Override // com.lolaspeak.lolaspeak.modules.freespeaking.interactor.FreeSpeakingInteractorInput
    public void onResume() {
        this.mixpanelAnalytics.SPEAK_AI_CHATS_VIEW();
        initialize();
        checkXpChange();
    }

    private final void checkXpChange() {
        BuildersKt.launch(this, Dispatchers.getIO(), null, new FreeSpeakingInteractor$checkXpChange$1(this, null), 2, null);
    }

    @Override // com.lolaspeak.lolaspeak.modules.freespeaking.interactor.FreeSpeakingInteractorInput
    public void requestCategoryTopicItemsList(FreeSpeakingCategoryItem item) {
        Intrinsics.checkNotNullParameter(item, "item");
        if (item.isMyTopicsItem()) {
            this.presenter.presentMyTopicItemsList();
        } else {
            this.presenter.presentCategoryTopicItemsList(item);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.freespeaking.interactor.FreeSpeakingInteractorInput
    public void setCurrentFreeSpeakingTopic(int position) {
        FreeSpeakingSelectedTopicItem freeSpeakingSelectedTopicItem = (FreeSpeakingSelectedTopicItem) CollectionsKt.getOrNull(this.freeSpeakingSelectedTopicItems, position);
        if (freeSpeakingSelectedTopicItem == null || freeSpeakingSelectedTopicItem.getId() == this.currentSelectedTopicItemId) {
            return;
        }
        this.currentSelectedTopicItemId = freeSpeakingSelectedTopicItem.getId();
        updateStartTopicItemButton();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void updateStartTopicItemButton() {
        Object obj;
        Iterator<T> it = this.freeSpeakingSelectedTopicItems.iterator();
        while (true) {
            if (!it.hasNext()) {
                obj = null;
                break;
            } else {
                obj = it.next();
                if (((FreeSpeakingSelectedTopicItem) obj).getId() == this.currentSelectedTopicItemId) {
                    break;
                }
            }
        }
        FreeSpeakingSelectedTopicItem freeSpeakingSelectedTopicItem = (FreeSpeakingSelectedTopicItem) obj;
        this.presenter.presentStartTopicItemButton(this.freeSpeakingByTopicAvailable, freeSpeakingSelectedTopicItem != null ? freeSpeakingSelectedTopicItem.getStarted() : false);
    }

    @Override // com.lolaspeak.lolaspeak.modules.freespeaking.interactor.FreeSpeakingInteractorInput
    public void startSelectedTopicItem() {
        if (this.freeSpeakingByTopicAvailable) {
            int i = this.currentSelectedTopicItemId;
            this.lastPracticedTopicItemId = i;
            this.presenter.presentChatPractice(i, this.localStorage.getSelectedChatDifficulty().toString());
            return;
        }
        showPaywall();
    }

    @Override // com.lolaspeak.lolaspeak.modules.freespeaking.interactor.FreeSpeakingInteractorInput
    public void requestFreeSpeakingProgram() {
        if (this.listType != FreeSpeakingListType.PROGRAM) {
            this.listType = FreeSpeakingListType.PROGRAM;
            this.presenter.presentFreeSpeakingProgram();
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.freespeaking.interactor.FreeSpeakingInteractorInput
    public void requestFreeSpeakingTopics() {
        if (this.listType != FreeSpeakingListType.TOPICS) {
            this.listType = FreeSpeakingListType.TOPICS;
            this.presenter.presentFreeSpeakingTopics();
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.freespeaking.interactor.FreeSpeakingInteractorInput
    public void onSectionSelected(int index) {
        int i = index;
        if (i == this.expandedSectionIndex) {
            i = -1;
        }
        this.expandedSectionIndex = i;
        List<FreeSpeakingProgramSection> list = this.speakingProgramSections;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        int i2 = 0;
        for (Object obj : list) {
            int i3 = i2 + 1;
            if (i2 < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            arrayList.add(FreeSpeakingProgramSection.copy$default((FreeSpeakingProgramSection) obj, 0, null, null, false, false, false, i2 == this.expandedSectionIndex, null, 191, null));
            i2 = i3;
        }
        this.speakingProgramSections = arrayList;
        int i4 = this.expandedSectionIndex;
        this.presenter.presentProgramSections(this.speakingProgramSections, new ProgramSectionsScrollingParams(i4 != -1, i4, getCurrentItemIndexInExpandedSection()));
    }

    @Override // com.lolaspeak.lolaspeak.modules.freespeaking.interactor.FreeSpeakingInteractorInput
    public void requestProgramItem(FreeSpeakingProgramItem item) {
        Intrinsics.checkNotNullParameter(item, "item");
        int i = WhenMappings.$EnumSwitchMapping$0[item.getState().ordinal()];
        if (i == 1 || i == 2) {
            this.lastPracticedTopicItemId = item.getId();
            this.presenter.presentChatPractice(item.getId(), this.localStorage.getSelectedChatDifficulty().toString());
        } else if (i == 3) {
            this.presenter.presentLockedContentHint();
        } else {
            if (i != 4) {
                throw new NoWhenBranchMatchedException();
            }
            showPaywall();
        }
    }

    private final void showPaywall() {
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
}
