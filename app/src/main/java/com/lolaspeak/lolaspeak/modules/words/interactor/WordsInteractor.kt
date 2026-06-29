package com.lolaspeak.lolaspeak.modules.words.interactor;

import com.lolaspeak.lolaspeak.modules.achievement.model.AchievementItem;
import com.lolaspeak.lolaspeak.modules.achievement.model.AchievementState;
import com.lolaspeak.lolaspeak.modules.leaderboard.networking.LeaderboardNetworkingInput;
import com.lolaspeak.lolaspeak.modules.profile.networking.ProfileNetworkingInput;
import com.lolaspeak.lolaspeak.modules.words.model.WordsCollectionKind;
import com.lolaspeak.lolaspeak.modules.words.model.WordsCountItem;
import com.lolaspeak.lolaspeak.modules.words.model.WordsPack;
import com.lolaspeak.lolaspeak.modules.words.networking.WordsNetworkingInput;
import com.lolaspeak.lolaspeak.modules.words.presenter.WordsPresenterInput;
import com.lolaspeak.lolaspeak.networking.model.words.main.WordsOffset;
import com.lolaspeak.lolaspeak.services.analytics.internal_v2.InternalAnalyticsV2Input;
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.MixpanelAnalyticsInput;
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
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* compiled from: WordsInteractor.kt */
@Metadata(d1 = {"\u0000¤\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000e\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u00012\u00020\u0002BO\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\u0006\u0010\r\u001a\u00020\u000e\u0012\u0006\u0010\u000f\u001a\u00020\u0010\u0012\u0006\u0010\u0011\u001a\u00020\u0012\u0012\u0006\u0010\u0013\u001a\u00020\u0014¢\u0006\u0004\b\u0015\u0010\u0016J\b\u0010-\u001a\u00020.H\u0016J\b\u0010/\u001a\u00020.H\u0002J\u0010\u00100\u001a\u00020.2\u0006\u0010,\u001a\u00020\u001aH\u0016J\b\u00101\u001a\u00020.H\u0016J\b\u00102\u001a\u00020.H\u0002J\b\u00103\u001a\u00020\u0018H\u0002J\b\u00104\u001a\u00020.H\u0002J\b\u00105\u001a\u00020.H\u0002J\b\u00106\u001a\u00020.H\u0016J\u0010\u00107\u001a\u00020.2\u0006\u00108\u001a\u000209H\u0016J\b\u0010:\u001a\u00020.H\u0016J\b\u0010;\u001a\u00020.H\u0016J\u0010\u0010<\u001a\u00020.2\u0006\u0010=\u001a\u00020>H\u0016J\u000e\u0010?\u001a\u00020.H\u0082@¢\u0006\u0002\u0010@J\u0010\u0010A\u001a\u00020.2\u0006\u00108\u001a\u00020BH\u0016J\u0010\u0010C\u001a\u00020.2\u0006\u00108\u001a\u00020BH\u0016J\b\u0010D\u001a\u00020.H\u0016J\b\u0010E\u001a\u00020.H\u0016J\b\u0010F\u001a\u00020.H\u0016J\b\u0010G\u001a\u00020.H\u0016J\b\u0010H\u001a\u00020.H\u0016J\u001e\u0010I\u001a\u00020.2\f\u0010J\u001a\b\u0012\u0004\u0012\u00020 0\u001f2\u0006\u0010K\u001a\u00020\u001aH\u0016J\b\u0010L\u001a\u00020MH\u0002J\u0018\u0010N\u001a\u00020.2\u000e\u0010O\u001a\n\u0012\u0004\u0012\u00020 \u0018\u00010\u001fH\u0016J\u0010\u0010P\u001a\u00020.2\u0006\u0010Q\u001a\u00020 H\u0016J\b\u0010R\u001a\u00020.H\u0016J\u0017\u0010S\u001a\u00020.2\b\u0010T\u001a\u0004\u0018\u00010 H\u0002¢\u0006\u0002\u0010UJ\u0010\u0010V\u001a\u00020.2\u0006\u0010W\u001a\u00020\u001aH\u0016J\b\u0010X\u001a\u00020.H\u0016J\u0010\u0010Y\u001a\u00020.2\u0006\u0010Q\u001a\u00020\u001aH\u0016J\b\u0010Z\u001a\u00020.H\u0016J\b\u0010[\u001a\u00020.H\u0016J\b\u0010\\\u001a\u00020.H\u0016J\b\u0010]\u001a\u00020.H\u0016R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0014X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0017\u001a\u0004\u0018\u00010\u0018X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u001aX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u001cX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\u001aX\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\u001e\u001a\n\u0012\u0004\u0012\u00020 \u0018\u00010\u001fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010!\u001a\b\u0012\u0004\u0012\u00020\"0\u001fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010#\u001a\u00020 X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010$\u001a\u00020\u001aX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010%\u001a\u00020&X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010'\u001a\u00020 X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010(\u001a\u00020 X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010)\u001a\u00020 X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010*\u001a\u00020 X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010+\u001a\u00020\u001aX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010,\u001a\u00020\u001aX\u0082\u000e¢\u0006\u0002\n\u0000R\u0012\u0010^\u001a\u00020_X\u0096\u0005¢\u0006\u0006\u001a\u0004\b`\u0010a¨\u0006b"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/words/interactor/WordsInteractor;", "Lcom/lolaspeak/lolaspeak/modules/words/interactor/WordsInteractorInput;", "Lkotlinx/coroutines/CoroutineScope;", "presenter", "Lcom/lolaspeak/lolaspeak/modules/words/presenter/WordsPresenterInput;", "localStorage", "Lcom/lolaspeak/lolaspeak/services/localstorage/LocalStorageInput;", "wordsNetworking", "Lcom/lolaspeak/lolaspeak/modules/words/networking/WordsNetworkingInput;", "profileNetworking", "Lcom/lolaspeak/lolaspeak/modules/profile/networking/ProfileNetworkingInput;", "leaderboardNetworking", "Lcom/lolaspeak/lolaspeak/modules/leaderboard/networking/LeaderboardNetworkingInput;", "paywallService", "Lcom/lolaspeak/lolaspeak/services/paywall/PaywallServiceInput;", "leaderboardMyXpService", "Lcom/lolaspeak/lolaspeak/services/leaderboard/LeaderboardMyXpServiceInput;", "mixpanelAnalytics", "Lcom/lolaspeak/lolaspeak/services/analytics/mixpanel/MixpanelAnalyticsInput;", "internalAnalyticsV2", "Lcom/lolaspeak/lolaspeak/services/analytics/internal_v2/InternalAnalyticsV2Input;", "<init>", "(Lcom/lolaspeak/lolaspeak/modules/words/presenter/WordsPresenterInput;Lcom/lolaspeak/lolaspeak/services/localstorage/LocalStorageInput;Lcom/lolaspeak/lolaspeak/modules/words/networking/WordsNetworkingInput;Lcom/lolaspeak/lolaspeak/modules/profile/networking/ProfileNetworkingInput;Lcom/lolaspeak/lolaspeak/modules/leaderboard/networking/LeaderboardNetworkingInput;Lcom/lolaspeak/lolaspeak/services/paywall/PaywallServiceInput;Lcom/lolaspeak/lolaspeak/services/leaderboard/LeaderboardMyXpServiceInput;Lcom/lolaspeak/lolaspeak/services/analytics/mixpanel/MixpanelAnalyticsInput;Lcom/lolaspeak/lolaspeak/services/analytics/internal_v2/InternalAnalyticsV2Input;)V", "initializationJob", "Lkotlinx/coroutines/Job;", "isInitialized", "", "user", "Lcom/lolaspeak/lolaspeak/services/user/UserInput;", "feedbackRequested", "feedbackWords", "", "", "wordsOffsets", "Lcom/lolaspeak/lolaspeak/networking/model/words/main/WordsOffset;", "unspeakableWordsCount", "practiceAvailable", "secondsNextPractice", "", "totalCompleted", "totalTodayCompleted", "totalInProgress", "totalTodayInProgress", "isVocabularyTestCompleted", "canShowWidgetPicker", "onResume", "", "checkXpChange", "setCanShowWidgetPicker", "showFeedback", "updateData", "showTooltips", "presentMyWordsScreen", "checkNewAchievements", "requestProfile", "openAchievement", "item", "Lcom/lolaspeak/lolaspeak/modules/achievement/model/AchievementItem;", "wordsTimerFinished", "requestWordsCountModal", "requestWordsCount", "selectedWordsCount", "Lcom/lolaspeak/lolaspeak/modules/words/model/WordsCountItem;", "updateWordsProgress", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "requestWordsBuiltInPack", "Lcom/lolaspeak/lolaspeak/modules/words/model/WordsPack;", "requestWordsUserPack", "requestLearnedWordsList", "requestInProgressWordsList", "requestWordsToLearn", "requestWordsToLearnAfterTest", "requestAlreadyLearnedWordsPractice", "requestSelectedWordsPractice", "selectedWords", "launchedFromWidget", "getDifficultyForAnalytics", "", "requestFeedback", "words", "sendFiveStarRateResult", "result", "sendFiveStarRateSkip", "trackPracticeRateEvent", "rate", "(Ljava/lang/Integer;)V", "requestVocabularyTest", "startPracticeAfter", "closeVocabularyTestInvitation", "trackDailyWordsWidgetModalResult", "requestWordsCollectionList", "requestWordsCollectionAdd", "requestPaywallFromBadge", "requestGiftPurchaseScreen", "coroutineContext", "Lkotlin/coroutines/CoroutineContext;", "getCoroutineContext", "()Lkotlin/coroutines/CoroutineContext;", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class WordsInteractor implements WordsInteractorInput, CoroutineScope {
    private final /* synthetic */ CoroutineScope $$delegate_0;
    private boolean canShowWidgetPicker;
    private boolean feedbackRequested;
    private List<Integer> feedbackWords;
    private Job initializationJob;
    private final InternalAnalyticsV2Input internalAnalyticsV2;
    private boolean isInitialized;
    private boolean isVocabularyTestCompleted;
    private final LeaderboardMyXpServiceInput leaderboardMyXpService;
    private final LeaderboardNetworkingInput leaderboardNetworking;
    private final LocalStorageInput localStorage;
    private final MixpanelAnalyticsInput mixpanelAnalytics;
    private final PaywallServiceInput paywallService;
    private boolean practiceAvailable;
    private final WordsPresenterInput presenter;
    private final ProfileNetworkingInput profileNetworking;
    private long secondsNextPractice;
    private int totalCompleted;
    private int totalInProgress;
    private int totalTodayCompleted;
    private int totalTodayInProgress;
    private int unspeakableWordsCount;
    private final UserInput user;
    private final WordsNetworkingInput wordsNetworking;
    private List<WordsOffset> wordsOffsets;

    @Override // kotlinx.coroutines.CoroutineScope
    public CoroutineContext getCoroutineContext() {
        return this.$$delegate_0.getCoroutineContext();
    }

    public WordsInteractor(WordsPresenterInput presenter, LocalStorageInput localStorage, WordsNetworkingInput wordsNetworking, ProfileNetworkingInput profileNetworking, LeaderboardNetworkingInput leaderboardNetworking, PaywallServiceInput paywallService, LeaderboardMyXpServiceInput leaderboardMyXpService, MixpanelAnalyticsInput mixpanelAnalytics, InternalAnalyticsV2Input internalAnalyticsV2) {
        Intrinsics.checkNotNullParameter(presenter, "presenter");
        Intrinsics.checkNotNullParameter(localStorage, "localStorage");
        Intrinsics.checkNotNullParameter(wordsNetworking, "wordsNetworking");
        Intrinsics.checkNotNullParameter(profileNetworking, "profileNetworking");
        Intrinsics.checkNotNullParameter(leaderboardNetworking, "leaderboardNetworking");
        Intrinsics.checkNotNullParameter(paywallService, "paywallService");
        Intrinsics.checkNotNullParameter(leaderboardMyXpService, "leaderboardMyXpService");
        Intrinsics.checkNotNullParameter(mixpanelAnalytics, "mixpanelAnalytics");
        Intrinsics.checkNotNullParameter(internalAnalyticsV2, "internalAnalyticsV2");
        this.$$delegate_0 = CoroutineScopeKt.MainScope();
        this.presenter = presenter;
        this.localStorage = localStorage;
        this.wordsNetworking = wordsNetworking;
        this.profileNetworking = profileNetworking;
        this.leaderboardNetworking = leaderboardNetworking;
        this.paywallService = paywallService;
        this.leaderboardMyXpService = leaderboardMyXpService;
        this.mixpanelAnalytics = mixpanelAnalytics;
        this.internalAnalyticsV2 = internalAnalyticsV2;
        this.user = new User();
        this.wordsOffsets = CollectionsKt.emptyList();
        this.unspeakableWordsCount = 2;
    }

    @Override // com.lolaspeak.lolaspeak.modules.words.interactor.WordsInteractorInput
    public void onResume() {
        this.mixpanelAnalytics.WORDS_VIEW();
        updateData();
        checkXpChange();
        checkNewAchievements();
        if (this.feedbackRequested) {
            boolean z = false;
            this.feedbackRequested = false;
            int wordsPracticeCount = this.localStorage.getWordsPracticeCount(this.user.getId());
            if ((wordsPracticeCount - 1) % 15 == 0 && !this.localStorage.getDailyWordsWidgetModalShown(this.user.getId(), wordsPracticeCount)) {
                z = true;
            }
            if (this.canShowWidgetPicker && z) {
                this.localStorage.setDailyWordsWidgetModalShown(this.user.getId(), wordsPracticeCount, true);
                this.presenter.presentDailyWordsWidgetModal();
            } else {
                showFeedback();
            }
        }
    }

    private final void checkXpChange() {
        BuildersKt.launch(this, Dispatchers.getIO(), null, new WordsInteractor$checkXpChange$1(this, null), 2, null);
    }

    @Override // com.lolaspeak.lolaspeak.modules.words.interactor.WordsInteractorInput
    public void setCanShowWidgetPicker(boolean canShowWidgetPicker) {
        this.canShowWidgetPicker = canShowWidgetPicker;
    }

    @Override // com.lolaspeak.lolaspeak.modules.words.interactor.WordsInteractorInput
    public void showFeedback() {
        if (this.localStorage.getFirstWordsFeedbackShown(this.user.getId())) {
            this.presenter.presentFiveStarRateModal();
        } else {
            this.localStorage.setFirstWordsFeedbackShown(this.user.getId(), true);
            this.presenter.presentFirstWordsFeedbackModal();
        }
    }

    private final void updateData() {
        Job launch$default;
        if (!this.isInitialized) {
            this.presenter.presentLoaderState(true);
        }
        Job job = this.initializationJob;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        launch$default = BuildersKt.launch(this, Dispatchers.getIO(), null, new WordsInteractor$updateData$1(this, null), 2, null);
        this.initializationJob = launch$default;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Job showTooltips() {
        Job launch$default;
        launch$default = BuildersKt.launch(this, Dispatchers.getMain(), null, new WordsInteractor$showTooltips$1(this, null), 2, null);
        return launch$default;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void presentMyWordsScreen() {
        long currentTimeMillis = (this.secondsNextPractice * 1000) - System.currentTimeMillis();
        this.presenter.presentLearnedCount(this.totalCompleted, this.totalTodayCompleted);
        this.presenter.presentInProgressCount(this.totalInProgress, this.totalTodayInProgress);
        this.presenter.presentStartButton(this.practiceAvailable, currentTimeMillis);
    }

    private final void checkNewAchievements() {
        BuildersKt.launch(this, Dispatchers.getIO(), null, new WordsInteractor$checkNewAchievements$1(this, null), 2, null);
    }

    @Override // com.lolaspeak.lolaspeak.modules.words.interactor.WordsInteractorInput
    public void requestProfile() {
        this.presenter.presentProfile();
    }

    @Override // com.lolaspeak.lolaspeak.modules.words.interactor.WordsInteractorInput
    public void openAchievement(AchievementItem item) {
        Intrinsics.checkNotNullParameter(item, "item");
        if (item.getState() == AchievementState.COMPLETED) {
            this.presenter.presentAchievement(item, false);
            this.mixpanelAnalytics.ACHIEVEMENTS_VIEW_ACHIEVEMENT(Source.WORDS, item.getKind(), item.getLevel());
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.words.interactor.WordsInteractorInput
    public void wordsTimerFinished() {
        this.practiceAvailable = true;
        this.presenter.presentStartButton(true, 0L);
    }

    @Override // com.lolaspeak.lolaspeak.modules.words.interactor.WordsInteractorInput
    public void requestWordsCountModal() {
        PaywallInfo currentPaywallInfo = this.paywallService.getCurrentPaywallInfo();
        boolean z = currentPaywallInfo != null && currentPaywallInfo.getIsSubscribed();
        List listOf = CollectionsKt.listOf((Object[]) new Integer[]{2, 4, 8, 12, 16});
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listOf, 10));
        Iterator it = listOf.iterator();
        while (it.hasNext()) {
            int intValue = ((Number) it.next()).intValue();
            arrayList.add(new WordsCountItem(intValue, intValue == this.unspeakableWordsCount, intValue == 2 || z));
        }
        this.presenter.presentWordsCountModal(arrayList);
    }

    @Override // com.lolaspeak.lolaspeak.modules.words.interactor.WordsInteractorInput
    public void requestWordsCount(WordsCountItem selectedWordsCount) {
        Intrinsics.checkNotNullParameter(selectedWordsCount, "selectedWordsCount");
        if (selectedWordsCount.getCount() != this.unspeakableWordsCount) {
            if (selectedWordsCount.getAvailable()) {
                BuildersKt.launch(this, Dispatchers.getIO(), null, new WordsInteractor$requestWordsCount$1(this, selectedWordsCount, null), 2, null);
            } else {
                this.presenter.presentPaywall(Source.WORDS);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x008d, code lost:
    
        if (kotlinx.coroutines.BuildersKt.withContext(r2, r4, r0) == r1) goto L23;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x008f, code lost:
    
        return r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0048, code lost:
    
        if (r7 == r1) goto L23;
     */
    /* JADX WARN: Removed duplicated region for block: B:19:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x003d  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0025  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object updateWordsProgress(kotlin.coroutines.Continuation<? super kotlin.Unit> r7) {
        /*
            r6 = this;
            boolean r0 = r7 instanceof com.lolaspeak.lolaspeak.modules.words.interactor.WordsInteractor$updateWordsProgress$1
            if (r0 == 0) goto L14
            r0 = r7
            com.lolaspeak.lolaspeak.modules.words.interactor.WordsInteractor$updateWordsProgress$1 r0 = (com.lolaspeak.lolaspeak.modules.words.interactor.WordsInteractor$updateWordsProgress$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r1 & r2
            if (r1 == 0) goto L14
            int r7 = r0.label
            int r7 = r7 - r2
            r0.label = r7
            goto L19
        L14:
            com.lolaspeak.lolaspeak.modules.words.interactor.WordsInteractor$updateWordsProgress$1 r0 = new com.lolaspeak.lolaspeak.modules.words.interactor.WordsInteractor$updateWordsProgress$1
            r0.<init>(r6, r7)
        L19:
            java.lang.Object r7 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L3d
            if (r2 == r4) goto L39
            if (r2 != r3) goto L31
            java.lang.Object r6 = r0.L$0
            com.lolaspeak.lolaspeak.networking.model.words.main.WordsUpdateDataResponse r6 = (com.lolaspeak.lolaspeak.networking.model.words.main.WordsUpdateDataResponse) r6
            kotlin.ResultKt.throwOnFailure(r7)
            goto L90
        L31:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L39:
            kotlin.ResultKt.throwOnFailure(r7)
            goto L4b
        L3d:
            kotlin.ResultKt.throwOnFailure(r7)
            com.lolaspeak.lolaspeak.modules.words.networking.WordsNetworkingInput r7 = r6.wordsNetworking
            r0.label = r4
            java.lang.Object r7 = r7.getWordsUpdateData(r0)
            if (r7 != r1) goto L4b
            goto L8f
        L4b:
            com.lolaspeak.lolaspeak.networking.model.words.main.WordsUpdateDataResponse r7 = (com.lolaspeak.lolaspeak.networking.model.words.main.WordsUpdateDataResponse) r7
            if (r7 == 0) goto L93
            java.util.List r2 = r7.getOffsets()
            r6.wordsOffsets = r2
            int r2 = r7.getUnspeakableWordsCount()
            r6.unspeakableWordsCount = r2
            int r2 = r7.getTotalCompleted()
            r6.totalCompleted = r2
            int r2 = r7.getTotalTodayCompleted()
            r6.totalTodayCompleted = r2
            int r2 = r7.getTotalInProgress()
            r6.totalInProgress = r2
            int r2 = r7.getTotalTodayInProgress()
            r6.totalTodayInProgress = r2
            kotlinx.coroutines.MainCoroutineDispatcher r2 = kotlinx.coroutines.Dispatchers.getMain()
            kotlin.coroutines.CoroutineContext r2 = (kotlin.coroutines.CoroutineContext) r2
            com.lolaspeak.lolaspeak.modules.words.interactor.WordsInteractor$updateWordsProgress$2 r4 = new com.lolaspeak.lolaspeak.modules.words.interactor.WordsInteractor$updateWordsProgress$2
            r5 = 0
            r4.<init>(r6, r5)
            kotlin.jvm.functions.Function2 r4 = (kotlin.jvm.functions.Function2) r4
            java.lang.Object r6 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r7)
            r0.L$0 = r6
            r0.label = r3
            java.lang.Object r6 = kotlinx.coroutines.BuildersKt.withContext(r2, r4, r0)
            if (r6 != r1) goto L90
        L8f:
            return r1
        L90:
            kotlin.Unit r6 = kotlin.Unit.INSTANCE
            return r6
        L93:
            kotlin.Unit r6 = kotlin.Unit.INSTANCE
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.modules.words.interactor.WordsInteractor.updateWordsProgress(kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // com.lolaspeak.lolaspeak.modules.words.interactor.WordsInteractorInput
    public void requestWordsBuiltInPack(WordsPack item) {
        Intrinsics.checkNotNullParameter(item, "item");
        if (item.isAvailable()) {
            this.mixpanelAnalytics.WORDS_VIEW_PACK(item.getTitle());
            this.presenter.presentWordsList(WordsCollectionKind.PACKS, item.getId(), item.getTitle(), item.getCover(), item.getEmoji(), getDifficultyForAnalytics(), this.unspeakableWordsCount);
        } else {
            this.presenter.presentPaywall(Source.WORDS);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.words.interactor.WordsInteractorInput
    public void requestWordsUserPack(WordsPack item) {
        Intrinsics.checkNotNullParameter(item, "item");
        if (item.getWordsCollectionKind() == WordsCollectionKind.FAVORITES) {
            this.presenter.presentWordsList(WordsCollectionKind.FAVORITES, 0, "", "", "", getDifficultyForAnalytics(), this.unspeakableWordsCount);
        } else if (item.getWordsCollectionKind() == WordsCollectionKind.USER_PACKS) {
            this.presenter.presentWordsList(WordsCollectionKind.USER_PACKS, item.getId(), item.getTitle(), item.getCover(), item.getEmoji(), getDifficultyForAnalytics(), this.unspeakableWordsCount);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.words.interactor.WordsInteractorInput
    public void requestLearnedWordsList() {
        this.mixpanelAnalytics.WORDS_VIEW_LEARNED();
        this.presenter.presentWordsList(WordsCollectionKind.COMPLETED, 0, "", "", "", getDifficultyForAnalytics(), this.unspeakableWordsCount);
    }

    @Override // com.lolaspeak.lolaspeak.modules.words.interactor.WordsInteractorInput
    public void requestInProgressWordsList() {
        this.mixpanelAnalytics.WORDS_VIEW_IN_PROGRESS_LIST();
        this.presenter.presentWordsList(WordsCollectionKind.IN_PROGRESS, 0, "", "", "", getDifficultyForAnalytics(), this.unspeakableWordsCount);
    }

    @Override // com.lolaspeak.lolaspeak.modules.words.interactor.WordsInteractorInput
    public void requestWordsToLearn() {
        if (this.practiceAvailable) {
            if (this.isVocabularyTestCompleted) {
                this.presenter.presentWordsToLearn(false);
                return;
            } else {
                requestVocabularyTest(true);
                return;
            }
        }
        this.presenter.presentPaywall(Source.WORDS);
    }

    @Override // com.lolaspeak.lolaspeak.modules.words.interactor.WordsInteractorInput
    public void requestWordsToLearnAfterTest() {
        if (this.practiceAvailable) {
            this.presenter.presentWordsToLearn(false);
        } else {
            this.presenter.presentPaywall(Source.WORDS);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.words.interactor.WordsInteractorInput
    public void requestAlreadyLearnedWordsPractice() {
        this.presenter.presentWordsPractice(WordsCollectionKind.COMPLETED, CollectionsKt.emptyList(), getDifficultyForAnalytics(), this.unspeakableWordsCount);
    }

    @Override // com.lolaspeak.lolaspeak.modules.words.interactor.WordsInteractorInput
    public void requestSelectedWordsPractice(List<Integer> selectedWords, boolean launchedFromWidget) {
        Intrinsics.checkNotNullParameter(selectedWords, "selectedWords");
        if (launchedFromWidget && !this.practiceAvailable) {
            this.presenter.presentWordsAddedNotification();
        } else {
            this.presenter.presentWordsPractice(WordsCollectionKind.DEFAULT, selectedWords, getDifficultyForAnalytics(), this.unspeakableWordsCount);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String getDifficultyForAnalytics() {
        Object obj;
        String analyticsDifficulty;
        Iterator<T> it = this.wordsOffsets.iterator();
        while (true) {
            if (!it.hasNext()) {
                obj = null;
                break;
            }
            obj = it.next();
            if (((WordsOffset) obj).getIsCurrent()) {
                break;
            }
        }
        WordsOffset wordsOffset = (WordsOffset) obj;
        return (wordsOffset == null || (analyticsDifficulty = wordsOffset.getAnalyticsDifficulty()) == null) ? "" : analyticsDifficulty;
    }

    @Override // com.lolaspeak.lolaspeak.modules.words.interactor.WordsInteractorInput
    public void requestFeedback(List<Integer> words) {
        this.feedbackRequested = true;
        this.feedbackWords = words;
    }

    @Override // com.lolaspeak.lolaspeak.modules.words.interactor.WordsInteractorInput
    public void sendFiveStarRateResult(int result) {
        BuildersKt.launch(this, Dispatchers.getIO(), null, new WordsInteractor$sendFiveStarRateResult$1(this, result, null), 2, null);
        trackPracticeRateEvent(Integer.valueOf(result));
    }

    @Override // com.lolaspeak.lolaspeak.modules.words.interactor.WordsInteractorInput
    public void sendFiveStarRateSkip() {
        trackPracticeRateEvent(null);
    }

    private final void trackPracticeRateEvent(Integer rate) {
        BuildersKt.launch(this, Dispatchers.getIO(), null, new WordsInteractor$trackPracticeRateEvent$1(this, rate, null), 2, null);
    }

    @Override // com.lolaspeak.lolaspeak.modules.words.interactor.WordsInteractorInput
    public void requestVocabularyTest(boolean startPracticeAfter) {
        this.localStorage.setIsVocabularyTestStarted(this.user.getId(), true);
        this.presenter.presentLanguageTest(startPracticeAfter);
    }

    @Override // com.lolaspeak.lolaspeak.modules.words.interactor.WordsInteractorInput
    public void closeVocabularyTestInvitation() {
        this.presenter.presentVocabularyTestInvitation(false);
    }

    @Override // com.lolaspeak.lolaspeak.modules.words.interactor.WordsInteractorInput
    public void trackDailyWordsWidgetModalResult(boolean result) {
        if (result) {
            this.mixpanelAnalytics.WIDGET_ADD(Source.WORDS);
        } else {
            this.mixpanelAnalytics.WIDGET_SKIP(Source.WORDS);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.words.interactor.WordsInteractorInput
    public void requestWordsCollectionList() {
        this.presenter.presentWordsCollectionList();
    }

    @Override // com.lolaspeak.lolaspeak.modules.words.interactor.WordsInteractorInput
    public void requestWordsCollectionAdd() {
        this.presenter.presentWordsCollectionAdd();
    }

    @Override // com.lolaspeak.lolaspeak.modules.words.interactor.WordsInteractorInput
    public void requestPaywallFromBadge() {
        this.presenter.presentPaywall(Source.PAYWALL_BADGE);
    }

    @Override // com.lolaspeak.lolaspeak.modules.words.interactor.WordsInteractorInput
    public void requestGiftPurchaseScreen() {
        this.presenter.presentGiftPurchaseScreen();
    }
}
