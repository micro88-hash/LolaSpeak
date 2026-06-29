package com.lolaspeak.lolaspeak.modules.grammar.interactor;

import com.lolaspeak.lolaspeak.modules.grammar.model.GrammarHeaderState;
import com.lolaspeak.lolaspeak.modules.grammar.model.GrammarSearchItem;
import com.lolaspeak.lolaspeak.modules.grammar.networking.GrammarNetworkingInput;
import com.lolaspeak.lolaspeak.modules.grammar.presenter.GrammarPresenterInput;
import com.lolaspeak.lolaspeak.modules.leaderboard.networking.LeaderboardNetworkingInput;
import com.lolaspeak.lolaspeak.modules.profile.networking.ProfileNetworkingInput;
import com.lolaspeak.lolaspeak.networking.model.grammar.GrammarExercise;
import com.lolaspeak.lolaspeak.networking.model.grammar.GrammarExerciseState;
import com.lolaspeak.lolaspeak.networking.model.grammar.GrammarExerciseType;
import com.lolaspeak.lolaspeak.networking.model.grammar.GrammarLevel;
import com.lolaspeak.lolaspeak.networking.model.grammar.GrammarNextPractice;
import com.lolaspeak.lolaspeak.networking.model.grammar.GrammarProgramResponse;
import com.lolaspeak.lolaspeak.networking.model.grammar.GrammarTopic;
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.MixpanelAnalyticsInput;
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.model.GrammarExerciseSource;
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.model.Source;
import com.lolaspeak.lolaspeak.services.leaderboard.LeaderboardMyXpServiceInput;
import com.lolaspeak.lolaspeak.services.localstorage.LocalStorageInput;
import com.lolaspeak.lolaspeak.services.paywall.PaywallServiceInput;
import com.lolaspeak.lolaspeak.services.paywall.model.PaywallInfo;
import com.lolaspeak.lolaspeak.services.user.User;
import com.lolaspeak.lolaspeak.services.user.UserInput;
import io.sentry.SentryBaseEvent;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CancellationException;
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

/* compiled from: GrammarInteractor.kt */
@Metadata(d1 = {"\u0000¨\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u00012\u00020\u0002BG\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\u0006\u0010\r\u001a\u00020\u000e\u0012\u0006\u0010\u000f\u001a\u00020\u0010\u0012\u0006\u0010\u0011\u001a\u00020\u0012¢\u0006\u0004\b\u0013\u0010\u0014J\b\u0010)\u001a\u00020*H\u0016J\b\u0010+\u001a\u00020*H\u0016J\b\u0010,\u001a\u00020*H\u0002J\b\u0010-\u001a\u00020*H\u0002J\u0010\u0010.\u001a\u00020 2\u0006\u0010\u0017\u001a\u00020\u0018H\u0002J\u000e\u0010/\u001a\u00020*H\u0082@¢\u0006\u0002\u00100J\b\u00101\u001a\u00020*H\u0002J\b\u00102\u001a\u00020*H\u0002J\b\u00103\u001a\u00020*H\u0002J\b\u00104\u001a\u00020*H\u0016J\u0010\u00105\u001a\u00020*2\u0006\u00106\u001a\u00020\u001eH\u0016J\u0010\u00107\u001a\u00020*2\u0006\u00108\u001a\u00020 H\u0016J\u0010\u00109\u001a\u00020*2\u0006\u00108\u001a\u00020 H\u0016J \u0010:\u001a\u00020*2\u0006\u0010;\u001a\u00020<2\u0006\u0010=\u001a\u00020>2\u0006\u0010?\u001a\u00020@H\u0016J(\u0010A\u001a\u00020*2\u0006\u0010B\u001a\u00020C2\u0006\u0010D\u001a\u00020 2\u0006\u0010E\u001a\u00020 2\u0006\u0010?\u001a\u00020@H\u0002J\b\u0010F\u001a\u00020*H\u0016J\b\u0010G\u001a\u00020*H\u0016J\u0010\u0010H\u001a\u00020*2\u0006\u0010I\u001a\u00020'H\u0016J\b\u0010J\u001a\u00020*H\u0002J\u0010\u0010K\u001a\u00020*2\u0006\u0010L\u001a\u00020MH\u0016J\u0010\u0010N\u001a\u00020*2\u0006\u0010$\u001a\u00020%H\u0016J\b\u0010O\u001a\u00020*H\u0016J\u0010\u0010P\u001a\u00020*2\u0006\u0010Q\u001a\u00020\u001cH\u0016J\b\u0010R\u001a\u00020*H\u0016J\b\u0010S\u001a\u00020*H\u0016R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0016X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0017\u001a\u0004\u0018\u00010\u0018X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0019\u001a\u0004\u0018\u00010\u001aX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u001cX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\u001eX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001f\u001a\u00020 X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010!\u001a\u00020 X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\"\u001a\u00020 X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010#\u001a\u00020 X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010$\u001a\u0004\u0018\u00010%X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010&\u001a\u00020'X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010(\u001a\u00020\u001cX\u0082\u000e¢\u0006\u0002\n\u0000R\u0012\u0010T\u001a\u00020UX\u0096\u0005¢\u0006\u0006\u001a\u0004\bV\u0010W¨\u0006X"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/grammar/interactor/GrammarInteractor;", "Lcom/lolaspeak/lolaspeak/modules/grammar/interactor/GrammarInteractorInput;", "Lkotlinx/coroutines/CoroutineScope;", "presenter", "Lcom/lolaspeak/lolaspeak/modules/grammar/presenter/GrammarPresenterInput;", "mixpanelAnalytics", "Lcom/lolaspeak/lolaspeak/services/analytics/mixpanel/MixpanelAnalyticsInput;", "grammarNetworking", "Lcom/lolaspeak/lolaspeak/modules/grammar/networking/GrammarNetworkingInput;", "profileNetworking", "Lcom/lolaspeak/lolaspeak/modules/profile/networking/ProfileNetworkingInput;", "leaderboardNetworking", "Lcom/lolaspeak/lolaspeak/modules/leaderboard/networking/LeaderboardNetworkingInput;", "leaderboardMyXpService", "Lcom/lolaspeak/lolaspeak/services/leaderboard/LeaderboardMyXpServiceInput;", "localStorage", "Lcom/lolaspeak/lolaspeak/services/localstorage/LocalStorageInput;", "paywallService", "Lcom/lolaspeak/lolaspeak/services/paywall/PaywallServiceInput;", "<init>", "(Lcom/lolaspeak/lolaspeak/modules/grammar/presenter/GrammarPresenterInput;Lcom/lolaspeak/lolaspeak/services/analytics/mixpanel/MixpanelAnalyticsInput;Lcom/lolaspeak/lolaspeak/modules/grammar/networking/GrammarNetworkingInput;Lcom/lolaspeak/lolaspeak/modules/profile/networking/ProfileNetworkingInput;Lcom/lolaspeak/lolaspeak/modules/leaderboard/networking/LeaderboardNetworkingInput;Lcom/lolaspeak/lolaspeak/services/leaderboard/LeaderboardMyXpServiceInput;Lcom/lolaspeak/lolaspeak/services/localstorage/LocalStorageInput;Lcom/lolaspeak/lolaspeak/services/paywall/PaywallServiceInput;)V", "user", "Lcom/lolaspeak/lolaspeak/services/user/UserInput;", "grammarProgram", "Lcom/lolaspeak/lolaspeak/networking/model/grammar/GrammarProgramResponse;", "initializationJob", "Lkotlinx/coroutines/Job;", "isInitialized", "", "grammarHeaderState", "Lcom/lolaspeak/lolaspeak/modules/grammar/model/GrammarHeaderState;", "currentLevelIndex", "", "searchLevelId", "expandedTopicIndex", "searchTopicId", "nextPractice", "Lcom/lolaspeak/lolaspeak/networking/model/grammar/GrammarNextPractice;", "currentSearchText", "", "isBannerVisible", "onResume", "", "onPause", "updateGrammarData", "showGrammarData", "getCurrentLevelIndex", "checkFirstLoadTooltip", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "checkFeedbackNeeded", "checkXpChange", "checkNewAchievements", "requestProfile", "requestHeaderState", "state", "requestLevel", "position", "onTopicClicked", "onExerciseClicked", "topic", "Lcom/lolaspeak/lolaspeak/modules/grammar/model/GrammarTopic;", "exercise", "Lcom/lolaspeak/lolaspeak/networking/model/grammar/GrammarExercise;", "exerciseSource", "Lcom/lolaspeak/lolaspeak/services/analytics/mixpanel/model/GrammarExerciseSource;", "openGrammarExercise", "type", "Lcom/lolaspeak/lolaspeak/networking/model/grammar/GrammarExerciseType;", "id", "programId", "requestSearchOpen", "requestSearchClose", "searchTextChanged", "text", "showCurrentSearchResult", "onSearchTopicClicked", "item", "Lcom/lolaspeak/lolaspeak/modules/grammar/model/GrammarSearchItem;", "setNextPractice", "collapseExpandedHeader", "onExpandedTopicVisibilityChanged", "shouldShowBanner", "requestPaywallFromBadge", "requestGiftPurchaseScreen", "coroutineContext", "Lkotlin/coroutines/CoroutineContext;", "getCoroutineContext", "()Lkotlin/coroutines/CoroutineContext;", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class GrammarInteractor implements GrammarInteractorInput, CoroutineScope {
    private final /* synthetic */ CoroutineScope $$delegate_0;
    private int currentLevelIndex;
    private String currentSearchText;
    private int expandedTopicIndex;
    private GrammarHeaderState grammarHeaderState;
    private final GrammarNetworkingInput grammarNetworking;
    private GrammarProgramResponse grammarProgram;
    private Job initializationJob;
    private boolean isBannerVisible;
    private boolean isInitialized;
    private final LeaderboardMyXpServiceInput leaderboardMyXpService;
    private final LeaderboardNetworkingInput leaderboardNetworking;
    private final LocalStorageInput localStorage;
    private final MixpanelAnalyticsInput mixpanelAnalytics;
    private GrammarNextPractice nextPractice;
    private final PaywallServiceInput paywallService;
    private final GrammarPresenterInput presenter;
    private final ProfileNetworkingInput profileNetworking;
    private int searchLevelId;
    private int searchTopicId;
    private final UserInput user;

    /* compiled from: GrammarInteractor.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[GrammarExerciseType.values().length];
            try {
                iArr[GrammarExerciseType.TOPIC.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[GrammarExerciseType.SPEAKING.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[GrammarExerciseType.THEORY.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    @Override // kotlinx.coroutines.CoroutineScope
    public CoroutineContext getCoroutineContext() {
        return this.$$delegate_0.getCoroutineContext();
    }

    public GrammarInteractor(GrammarPresenterInput presenter, MixpanelAnalyticsInput mixpanelAnalytics, GrammarNetworkingInput grammarNetworking, ProfileNetworkingInput profileNetworking, LeaderboardNetworkingInput leaderboardNetworking, LeaderboardMyXpServiceInput leaderboardMyXpService, LocalStorageInput localStorage, PaywallServiceInput paywallService) {
        Intrinsics.checkNotNullParameter(presenter, "presenter");
        Intrinsics.checkNotNullParameter(mixpanelAnalytics, "mixpanelAnalytics");
        Intrinsics.checkNotNullParameter(grammarNetworking, "grammarNetworking");
        Intrinsics.checkNotNullParameter(profileNetworking, "profileNetworking");
        Intrinsics.checkNotNullParameter(leaderboardNetworking, "leaderboardNetworking");
        Intrinsics.checkNotNullParameter(leaderboardMyXpService, "leaderboardMyXpService");
        Intrinsics.checkNotNullParameter(localStorage, "localStorage");
        Intrinsics.checkNotNullParameter(paywallService, "paywallService");
        this.$$delegate_0 = CoroutineScopeKt.MainScope();
        this.presenter = presenter;
        this.mixpanelAnalytics = mixpanelAnalytics;
        this.grammarNetworking = grammarNetworking;
        this.profileNetworking = profileNetworking;
        this.leaderboardNetworking = leaderboardNetworking;
        this.leaderboardMyXpService = leaderboardMyXpService;
        this.localStorage = localStorage;
        this.paywallService = paywallService;
        this.user = new User();
        this.grammarHeaderState = GrammarHeaderState.COLLAPSED;
        this.currentLevelIndex = -1;
        this.searchLevelId = -1;
        this.expandedTopicIndex = -1;
        this.searchTopicId = -1;
        this.currentSearchText = "";
    }

    @Override // com.lolaspeak.lolaspeak.modules.grammar.interactor.GrammarInteractorInput
    public void onResume() {
        updateGrammarData();
        checkXpChange();
        checkNewAchievements();
    }

    @Override // com.lolaspeak.lolaspeak.modules.grammar.interactor.GrammarInteractorInput
    public void onPause() {
        collapseExpandedHeader();
    }

    private final void updateGrammarData() {
        Job launch$default;
        if (!this.isInitialized) {
            this.presenter.presentLoaderState(true);
        }
        if (this.nextPractice == null) {
            Job job = this.initializationJob;
            if (job != null) {
                Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
            }
            launch$default = BuildersKt.launch(this, Dispatchers.getIO(), null, new GrammarInteractor$updateGrammarData$1(this, null), 2, null);
            this.initializationJob = launch$default;
            return;
        }
        PaywallInfo currentPaywallInfo = this.paywallService.getCurrentPaywallInfo();
        boolean z = currentPaywallInfo != null && currentPaywallInfo.getIsSubscribed();
        GrammarNextPractice grammarNextPractice = this.nextPractice;
        Intrinsics.checkNotNull(grammarNextPractice);
        this.nextPractice = null;
        if (!grammarNextPractice.getLocked() || z) {
            this.mixpanelAnalytics.GRAMMAR_PRESS_NEXT_PRACTICE(grammarNextPractice.getType());
            openGrammarExercise(grammarNextPractice.getType(), grammarNextPractice.getId(), grammarNextPractice.getProgramId(), GrammarExerciseSource.NEXT);
        } else {
            this.presenter.presentPaywall(Source.GRAMMAR);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void showGrammarData() {
        int currentLevelIndex;
        GrammarProgramResponse grammarProgramResponse = this.grammarProgram;
        if (grammarProgramResponse == null) {
            return;
        }
        int i = this.searchLevelId;
        if (i != -1) {
            this.searchLevelId = -1;
            Iterator<GrammarLevel> it = grammarProgramResponse.getData().iterator();
            currentLevelIndex = 0;
            while (true) {
                if (!it.hasNext()) {
                    currentLevelIndex = -1;
                    break;
                } else if (it.next().getId() == i) {
                    break;
                } else {
                    currentLevelIndex++;
                }
            }
            if (currentLevelIndex == -1) {
                currentLevelIndex = getCurrentLevelIndex(grammarProgramResponse);
            }
        } else {
            currentLevelIndex = getCurrentLevelIndex(grammarProgramResponse);
        }
        this.currentLevelIndex = currentLevelIndex;
        List<GrammarLevel> data = grammarProgramResponse.getData();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(data, 10));
        Iterator<T> it2 = data.iterator();
        while (it2.hasNext()) {
            arrayList.add(new com.lolaspeak.lolaspeak.modules.grammar.model.GrammarLevel((GrammarLevel) it2.next()));
        }
        this.presenter.presentGrammarLevels(arrayList, this.currentLevelIndex);
    }

    private final int getCurrentLevelIndex(GrammarProgramResponse grammarProgram) {
        Integer lastLevel = grammarProgram.getLastLevel();
        if (lastLevel != null) {
            int intValue = lastLevel.intValue();
            Iterator<GrammarLevel> it = grammarProgram.getData().iterator();
            int i = 0;
            while (true) {
                if (!it.hasNext()) {
                    i = -1;
                    break;
                }
                if (it.next().getId() == intValue) {
                    break;
                }
                i++;
            }
            if (i != -1) {
                return i;
            }
        }
        return 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0024  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object checkFirstLoadTooltip(kotlin.coroutines.Continuation<? super kotlin.Unit> r5) {
        /*
            r4 = this;
            boolean r0 = r5 instanceof com.lolaspeak.lolaspeak.modules.grammar.interactor.GrammarInteractor$checkFirstLoadTooltip$1
            if (r0 == 0) goto L14
            r0 = r5
            com.lolaspeak.lolaspeak.modules.grammar.interactor.GrammarInteractor$checkFirstLoadTooltip$1 r0 = (com.lolaspeak.lolaspeak.modules.grammar.interactor.GrammarInteractor$checkFirstLoadTooltip$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r1 & r2
            if (r1 == 0) goto L14
            int r5 = r0.label
            int r5 = r5 - r2
            r0.label = r5
            goto L19
        L14:
            com.lolaspeak.lolaspeak.modules.grammar.interactor.GrammarInteractor$checkFirstLoadTooltip$1 r0 = new com.lolaspeak.lolaspeak.modules.grammar.interactor.GrammarInteractor$checkFirstLoadTooltip$1
            r0.<init>(r4, r5)
        L19:
            java.lang.Object r5 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L32
            if (r2 != r3) goto L2a
            kotlin.ResultKt.throwOnFailure(r5)
            goto L5e
        L2a:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L32:
            kotlin.ResultKt.throwOnFailure(r5)
            com.lolaspeak.lolaspeak.services.localstorage.LocalStorageInput r5 = r4.localStorage
            com.lolaspeak.lolaspeak.services.user.UserInput r2 = r4.user
            java.lang.String r2 = r2.getId()
            boolean r5 = r5.getGrammarFirstLoadTooltipShown(r2)
            if (r5 != 0) goto L63
            com.lolaspeak.lolaspeak.services.localstorage.LocalStorageInput r5 = r4.localStorage
            com.lolaspeak.lolaspeak.services.user.UserInput r2 = r4.user
            java.lang.String r2 = r2.getId()
            r5.setGrammarFirstLoadTooltipShown(r2, r3)
            com.lolaspeak.lolaspeak.modules.grammar.model.GrammarHeaderState r5 = com.lolaspeak.lolaspeak.modules.grammar.model.GrammarHeaderState.EXPANDED
            r4.requestHeaderState(r5)
            r0.label = r3
            r2 = 300(0x12c, double:1.48E-321)
            java.lang.Object r5 = kotlinx.coroutines.DelayKt.delay(r2, r0)
            if (r5 != r1) goto L5e
            return r1
        L5e:
            com.lolaspeak.lolaspeak.modules.grammar.presenter.GrammarPresenterInput r4 = r4.presenter
            r4.presentFirstLoadTooltip()
        L63:
            kotlin.Unit r4 = kotlin.Unit.INSTANCE
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.modules.grammar.interactor.GrammarInteractor.checkFirstLoadTooltip(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void checkFeedbackNeeded() {
        GrammarProgramResponse grammarProgramResponse = this.grammarProgram;
        if (grammarProgramResponse == null) {
            return;
        }
        List<GrammarLevel> data = grammarProgramResponse.getData();
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = data.iterator();
        while (it.hasNext()) {
            List<GrammarTopic> data2 = ((GrammarLevel) it.next()).getData();
            ArrayList arrayList2 = new ArrayList();
            Iterator<T> it2 = data2.iterator();
            while (it2.hasNext()) {
                CollectionsKt.addAll(arrayList2, ((GrammarTopic) it2.next()).getItems());
            }
            CollectionsKt.addAll(arrayList, arrayList2);
        }
        ArrayList arrayList3 = new ArrayList();
        for (Object obj : arrayList) {
            if (((GrammarExercise) obj).getState() == GrammarExerciseState.COMPLETED) {
                arrayList3.add(obj);
            }
        }
        ArrayList arrayList4 = arrayList3;
        ArrayList arrayList5 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList4, 10));
        Iterator it3 = arrayList4.iterator();
        while (it3.hasNext()) {
            arrayList5.add(((GrammarExercise) it3.next()).getType());
        }
        if (CollectionsKt.toSet(arrayList5).size() != GrammarExerciseType.getEntries().size() || this.localStorage.getGrammarFeedbackShown(this.user.getId())) {
            return;
        }
        this.mixpanelAnalytics.GRAMMAR_FEEDBACK_SHOWN();
        this.localStorage.setGrammarFeedbackShown(this.user.getId(), true);
        this.presenter.presentFeedbackModal();
    }

    private final void checkXpChange() {
        BuildersKt.launch(this, Dispatchers.getIO(), null, new GrammarInteractor$checkXpChange$1(this, null), 2, null);
    }

    private final void checkNewAchievements() {
        BuildersKt.launch(this, Dispatchers.getIO(), null, new GrammarInteractor$checkNewAchievements$1(this, null), 2, null);
    }

    @Override // com.lolaspeak.lolaspeak.modules.grammar.interactor.GrammarInteractorInput
    public void requestProfile() {
        this.presenter.presentProfile();
    }

    @Override // com.lolaspeak.lolaspeak.modules.grammar.interactor.GrammarInteractorInput
    public void requestHeaderState(GrammarHeaderState state) {
        Intrinsics.checkNotNullParameter(state, "state");
        this.presenter.presentHeaderState(this.grammarHeaderState, state);
        this.grammarHeaderState = state;
    }

    @Override // com.lolaspeak.lolaspeak.modules.grammar.interactor.GrammarInteractorInput
    public void requestLevel(int position) {
        List<GrammarLevel> data;
        GrammarLevel grammarLevel;
        Object obj;
        GrammarTopic grammarTopic;
        List<GrammarExercise> exercises;
        Object obj2;
        GrammarProgramResponse grammarProgramResponse;
        List<GrammarLevel> data2;
        GrammarLevel grammarLevel2;
        int i = this.currentLevelIndex;
        int i2 = -1;
        if (i != -1 && i != position && this.searchTopicId == -1 && (grammarProgramResponse = this.grammarProgram) != null && (data2 = grammarProgramResponse.getData()) != null && (grammarLevel2 = (GrammarLevel) CollectionsKt.getOrNull(data2, position)) != null) {
            this.mixpanelAnalytics.GRAMMAR_LEVEL_CHANGE(grammarLevel2.getName());
        }
        this.currentLevelIndex = position;
        GrammarProgramResponse grammarProgramResponse2 = this.grammarProgram;
        if (grammarProgramResponse2 == null || (data = grammarProgramResponse2.getData()) == null || (grammarLevel = (GrammarLevel) CollectionsKt.getOrNull(data, this.currentLevelIndex)) == null) {
            return;
        }
        PaywallInfo currentPaywallInfo = this.paywallService.getCurrentPaywallInfo();
        int i3 = 0;
        boolean z = currentPaywallInfo != null && currentPaywallInfo.getIsSubscribed();
        com.lolaspeak.lolaspeak.modules.grammar.model.GrammarLevel grammarLevel3 = new com.lolaspeak.lolaspeak.modules.grammar.model.GrammarLevel(grammarLevel);
        List<GrammarTopic> data3 = grammarLevel.getData();
        ArrayList arrayList = new ArrayList();
        for (Object obj3 : data3) {
            if (!((GrammarTopic) obj3).getLocked() || z) {
                arrayList.add(obj3);
            }
        }
        ArrayList arrayList2 = arrayList;
        int i4 = this.searchTopicId;
        Object obj4 = null;
        if (i4 != -1) {
            this.searchTopicId = -1;
            Iterator it = arrayList2.iterator();
            while (true) {
                if (it.hasNext()) {
                    obj2 = it.next();
                    if (((GrammarTopic) obj2).getId() == i4) {
                        break;
                    }
                } else {
                    obj2 = null;
                    break;
                }
            }
            grammarTopic = (GrammarTopic) obj2;
        } else {
            Iterator it2 = arrayList2.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    obj = null;
                    break;
                }
                obj = it2.next();
                int id = ((GrammarTopic) obj).getId();
                Integer lastProgram = grammarLevel.getLastProgram();
                if (lastProgram != null && id == lastProgram.intValue()) {
                    break;
                }
            }
            grammarTopic = (GrammarTopic) obj;
        }
        List<GrammarTopic> data4 = grammarLevel.getData();
        ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(data4, 10));
        for (GrammarTopic grammarTopic2 : data4) {
            arrayList3.add(new com.lolaspeak.lolaspeak.modules.grammar.model.GrammarTopic(grammarTopic2, z, Intrinsics.areEqual(grammarTopic2, grammarTopic)));
        }
        ArrayList arrayList4 = arrayList3;
        if (grammarTopic != null) {
            this.presenter.presentCurrentTopicBannerData(new com.lolaspeak.lolaspeak.modules.grammar.model.GrammarTopic(grammarTopic, z, true));
        }
        Iterator it3 = arrayList4.iterator();
        int i5 = 0;
        while (true) {
            if (!it3.hasNext()) {
                i5 = -1;
                break;
            } else if (((com.lolaspeak.lolaspeak.modules.grammar.model.GrammarTopic) it3.next()).isExpanded()) {
                break;
            } else {
                i5++;
            }
        }
        this.expandedTopicIndex = i5;
        this.presenter.presentLevelData(grammarLevel3);
        Iterator it4 = arrayList4.iterator();
        while (true) {
            if (!it4.hasNext()) {
                break;
            }
            Object next = it4.next();
            if (((com.lolaspeak.lolaspeak.modules.grammar.model.GrammarTopic) next).isExpanded()) {
                obj4 = next;
                break;
            }
        }
        com.lolaspeak.lolaspeak.modules.grammar.model.GrammarTopic grammarTopic3 = (com.lolaspeak.lolaspeak.modules.grammar.model.GrammarTopic) obj4;
        if (grammarTopic3 != null && (exercises = grammarTopic3.getExercises()) != null) {
            Iterator<GrammarExercise> it5 = exercises.iterator();
            while (true) {
                if (!it5.hasNext()) {
                    break;
                }
                if (it5.next().getState() == GrammarExerciseState.CURRENT) {
                    i2 = i3;
                    break;
                }
                i3++;
            }
        }
        this.presenter.presentLevelTopics(arrayList4, this.expandedTopicIndex, i2);
    }

    @Override // com.lolaspeak.lolaspeak.modules.grammar.interactor.GrammarInteractorInput
    public void onTopicClicked(int position) {
        List<GrammarLevel> data;
        GrammarLevel grammarLevel;
        Object obj;
        List<GrammarExercise> exercises;
        GrammarProgramResponse grammarProgramResponse = this.grammarProgram;
        if (grammarProgramResponse == null || (data = grammarProgramResponse.getData()) == null || (grammarLevel = (GrammarLevel) CollectionsKt.getOrNull(data, this.currentLevelIndex)) == null) {
            return;
        }
        PaywallInfo currentPaywallInfo = this.paywallService.getCurrentPaywallInfo();
        int i = 0;
        boolean z = currentPaywallInfo != null && currentPaywallInfo.getIsSubscribed();
        GrammarTopic grammarTopic = (GrammarTopic) CollectionsKt.getOrNull(grammarLevel.getData(), position);
        if (grammarTopic != null && grammarTopic.getLocked() && !z) {
            this.presenter.presentPaywall(Source.GRAMMAR);
            return;
        }
        int i2 = -1;
        if (position == this.expandedTopicIndex) {
            position = -1;
        }
        this.expandedTopicIndex = position;
        this.isBannerVisible = false;
        this.presenter.presentCurrentTopicBannerVisibility(false);
        List<GrammarTopic> data2 = grammarLevel.getData();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(data2, 10));
        int i3 = 0;
        for (Object obj2 : data2) {
            int i4 = i3 + 1;
            if (i3 < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            arrayList.add(new com.lolaspeak.lolaspeak.modules.grammar.model.GrammarTopic((GrammarTopic) obj2, z, i3 == this.expandedTopicIndex));
            i3 = i4;
        }
        ArrayList arrayList2 = arrayList;
        Iterator it = arrayList2.iterator();
        while (true) {
            if (it.hasNext()) {
                obj = it.next();
                if (((com.lolaspeak.lolaspeak.modules.grammar.model.GrammarTopic) obj).isExpanded()) {
                    break;
                }
            } else {
                obj = null;
                break;
            }
        }
        com.lolaspeak.lolaspeak.modules.grammar.model.GrammarTopic grammarTopic2 = (com.lolaspeak.lolaspeak.modules.grammar.model.GrammarTopic) obj;
        if (grammarTopic2 != null && (exercises = grammarTopic2.getExercises()) != null) {
            Iterator<GrammarExercise> it2 = exercises.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    break;
                }
                if (it2.next().getState() == GrammarExerciseState.CURRENT) {
                    i2 = i;
                    break;
                }
                i++;
            }
        }
        this.presenter.presentLevelTopics(arrayList2, this.expandedTopicIndex, i2);
    }

    @Override // com.lolaspeak.lolaspeak.modules.grammar.interactor.GrammarInteractorInput
    public void onExerciseClicked(com.lolaspeak.lolaspeak.modules.grammar.model.GrammarTopic topic, GrammarExercise exercise, GrammarExerciseSource exerciseSource) {
        Intrinsics.checkNotNullParameter(topic, "topic");
        Intrinsics.checkNotNullParameter(exercise, "exercise");
        Intrinsics.checkNotNullParameter(exerciseSource, "exerciseSource");
        openGrammarExercise(exercise.getType(), exercise.getId(), topic.getId(), exerciseSource);
    }

    private final void openGrammarExercise(GrammarExerciseType type, int id, int programId, GrammarExerciseSource exerciseSource) {
        int i = WhenMappings.$EnumSwitchMapping$0[type.ordinal()];
        if (i == 1) {
            this.presenter.presentGrammarTopic(id, programId);
        } else if (i == 2) {
            this.presenter.presentGrammarSpeaking(id, programId);
        } else {
            if (i != 3) {
                throw new NoWhenBranchMatchedException();
            }
            this.presenter.presentGrammarTheory(id, programId, exerciseSource);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.grammar.interactor.GrammarInteractorInput
    public void requestSearchOpen() {
        requestHeaderState(GrammarHeaderState.SEARCH);
        this.presenter.presentSearchOpen();
    }

    @Override // com.lolaspeak.lolaspeak.modules.grammar.interactor.GrammarInteractorInput
    public void requestSearchClose() {
        this.currentSearchText = "";
        requestHeaderState(GrammarHeaderState.COLLAPSED);
        this.presenter.presentSearchClose();
        this.presenter.presentNoResultState(false);
    }

    @Override // com.lolaspeak.lolaspeak.modules.grammar.interactor.GrammarInteractorInput
    public void searchTextChanged(String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        this.currentSearchText = text;
        showCurrentSearchResult();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x00dd, code lost:
    
        if (r0 == null) goto L34;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void showCurrentSearchResult() {
        /*
            Method dump skipped, instructions count: 261
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.modules.grammar.interactor.GrammarInteractor.showCurrentSearchResult():void");
    }

    @Override // com.lolaspeak.lolaspeak.modules.grammar.interactor.GrammarInteractorInput
    public void onSearchTopicClicked(GrammarSearchItem item) {
        Intrinsics.checkNotNullParameter(item, "item");
        com.lolaspeak.lolaspeak.modules.grammar.model.GrammarTopic topic = item.getTopic();
        if (topic != null) {
            if (topic.getAvailable()) {
                this.searchTopicId = topic.getId();
                this.searchLevelId = item.getLevelId();
                requestSearchClose();
                showGrammarData();
                return;
            }
            this.presenter.presentPaywall(Source.GRAMMAR);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.grammar.interactor.GrammarInteractorInput
    public void setNextPractice(GrammarNextPractice nextPractice) {
        Intrinsics.checkNotNullParameter(nextPractice, "nextPractice");
        this.nextPractice = nextPractice;
    }

    @Override // com.lolaspeak.lolaspeak.modules.grammar.interactor.GrammarInteractorInput
    public void collapseExpandedHeader() {
        if (this.grammarHeaderState == GrammarHeaderState.EXPANDED) {
            BuildersKt.launch(this, Dispatchers.getMain(), null, new GrammarInteractor$collapseExpandedHeader$1(this, null), 2, null);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.grammar.interactor.GrammarInteractorInput
    public void onExpandedTopicVisibilityChanged(boolean shouldShowBanner) {
        List<GrammarLevel> data;
        GrammarLevel grammarLevel;
        GrammarTopic grammarTopic;
        if (this.expandedTopicIndex >= 0 && this.grammarHeaderState != GrammarHeaderState.SEARCH) {
            GrammarProgramResponse grammarProgramResponse = this.grammarProgram;
            if (grammarProgramResponse == null || (data = grammarProgramResponse.getData()) == null || (grammarLevel = (GrammarLevel) CollectionsKt.getOrNull(data, this.currentLevelIndex)) == null || (grammarTopic = (GrammarTopic) CollectionsKt.getOrNull(grammarLevel.getData(), this.expandedTopicIndex)) == null) {
                return;
            }
            PaywallInfo currentPaywallInfo = this.paywallService.getCurrentPaywallInfo();
            com.lolaspeak.lolaspeak.modules.grammar.model.GrammarTopic grammarTopic2 = new com.lolaspeak.lolaspeak.modules.grammar.model.GrammarTopic(grammarTopic, currentPaywallInfo != null && currentPaywallInfo.getIsSubscribed(), true);
            if (shouldShowBanner != this.isBannerVisible) {
                this.isBannerVisible = shouldShowBanner;
                if (shouldShowBanner) {
                    this.presenter.presentCurrentTopicBannerVisibility(true);
                    this.presenter.presentCurrentTopicBannerData(grammarTopic2);
                    return;
                } else {
                    this.presenter.presentCurrentTopicBannerVisibility(false);
                    return;
                }
            }
            return;
        }
        if (this.isBannerVisible) {
            this.isBannerVisible = false;
            this.presenter.presentCurrentTopicBannerVisibility(false);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.grammar.interactor.GrammarInteractorInput
    public void requestPaywallFromBadge() {
        this.presenter.presentPaywall(Source.PAYWALL_BADGE);
    }

    @Override // com.lolaspeak.lolaspeak.modules.grammar.interactor.GrammarInteractorInput
    public void requestGiftPurchaseScreen() {
        this.presenter.presentGiftPurchaseScreen();
    }
}
