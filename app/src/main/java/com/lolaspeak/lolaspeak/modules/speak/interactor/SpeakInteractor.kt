package com.lolaspeak.lolaspeak.modules.speak.interactor;

import com.lolaspeak.lolaspeak.modules.custompractice.model.AiContentDisplayData;
import com.lolaspeak.lolaspeak.modules.custompractice.model.AiContentType;
import com.lolaspeak.lolaspeak.modules.custompractice.model.AiTabLayoutItemType;
import com.lolaspeak.lolaspeak.modules.custompractice.model.SearchPromptItem;
import com.lolaspeak.lolaspeak.modules.custompractice.networking.CustomPracticeNetworkingInput;
import com.lolaspeak.lolaspeak.modules.leaderboard.networking.LeaderboardNetworkingInput;
import com.lolaspeak.lolaspeak.modules.profile.networking.ProfileNetworkingInput;
import com.lolaspeak.lolaspeak.modules.readingchats.networking.ReadingChatsNetworkingInput;
import com.lolaspeak.lolaspeak.modules.speak.model.SpeakListItem;
import com.lolaspeak.lolaspeak.modules.speak.networking.SpeakNetworkingInput;
import com.lolaspeak.lolaspeak.modules.speak.presenter.SpeakPresenterInput;
import com.lolaspeak.lolaspeak.modules.studybuddy.networking.StudyBuddyNetworkingInput;
import com.lolaspeak.lolaspeak.networking.model.grammar.GrammarNextPractice;
import com.lolaspeak.lolaspeak.networking.model.languages.SupportedLanguagesResponse;
import com.lolaspeak.lolaspeak.networking.model.languages.UsersLanguage;
import com.lolaspeak.lolaspeak.networking.model.speak.aicontent.GeneratedAiChatItem;
import com.lolaspeak.lolaspeak.networking.model.speak.aicontent.GeneratedAiContent;
import com.lolaspeak.lolaspeak.networking.model.speak.aicontent.GeneratedAiContentItem;
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.MixpanelAnalyticsInput;
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.model.Source;
import com.lolaspeak.lolaspeak.services.leaderboard.LeaderboardMyXpServiceInput;
import com.lolaspeak.lolaspeak.services.localstorage.LocalStorageInput;
import com.lolaspeak.lolaspeak.services.user.User;
import com.lolaspeak.lolaspeak.services.user.UserInput;
import io.sentry.SentryBaseEvent;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* compiled from: SpeakInteractor.kt */
@Metadata(d1 = {"\u0000´\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u00012\u00020\u0002BW\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\u0006\u0010\r\u001a\u00020\u000e\u0012\u0006\u0010\u000f\u001a\u00020\u0010\u0012\u0006\u0010\u0011\u001a\u00020\u0012\u0012\u0006\u0010\u0013\u001a\u00020\u0014\u0012\u0006\u0010\u0015\u001a\u00020\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\b\u0010-\u001a\u00020.H\u0016J\b\u0010/\u001a\u00020.H\u0002J\u0018\u00100\u001a\u00020.2\b\b\u0002\u00101\u001a\u00020\u001eH\u0082@¢\u0006\u0002\u00102J\u0016\u00103\u001a\b\u0012\u0004\u0012\u0002040(2\u0006\u00105\u001a\u00020\u001eH\u0002J\u000e\u00106\u001a\u00020.H\u0082@¢\u0006\u0002\u00107J\b\u00108\u001a\u00020.H\u0016J\b\u00109\u001a\u00020.H\u0002J\b\u0010:\u001a\u00020.H\u0002J\u0010\u0010;\u001a\u00020.2\u0006\u0010<\u001a\u00020=H\u0016J\u0010\u0010>\u001a\u00020.2\u0006\u0010<\u001a\u00020=H\u0016J\u0010\u0010?\u001a\u00020.2\u0006\u0010<\u001a\u00020=H\u0016J\u0010\u0010@\u001a\u00020.2\u0006\u0010<\u001a\u00020=H\u0016J\b\u0010A\u001a\u00020.H\u0016J\b\u0010B\u001a\u00020.H\u0016J\b\u0010C\u001a\u00020.H\u0016J\b\u0010D\u001a\u00020.H\u0016J\b\u0010E\u001a\u00020.H\u0016J\b\u0010F\u001a\u00020.H\u0016J\u0016\u0010G\u001a\u00020.2\f\u0010H\u001a\b\u0012\u0004\u0012\u00020I0(H\u0016J\u0010\u0010J\u001a\u00020.2\u0006\u0010K\u001a\u00020LH\u0016J\u0010\u0010M\u001a\u00020.2\u0006\u0010<\u001a\u000204H\u0016J\u000e\u0010N\u001a\u00020.H\u0082@¢\u0006\u0002\u00107J\b\u0010O\u001a\u00020.H\u0016J\b\u0010P\u001a\u00020.H\u0016J\b\u0010Q\u001a\u00020.H\u0002J\b\u0010R\u001a\u00020.H\u0016J\b\u0010S\u001a\u00020.H\u0016J\b\u0010T\u001a\u00020.H\u0016R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0014X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0016X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u001aX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u001b\u001a\u0004\u0018\u00010\u001cX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\u001eX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001f\u001a\u00020 X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010!\u001a\u00020\"X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010#\u001a\u0004\u0018\u00010$X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010%\u001a\u00020\u001eX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010&\u001a\u00020\u001eX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010'\u001a\b\u0012\u0004\u0012\u00020)0(X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010*\u001a\u0004\u0018\u00010+X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010,\u001a\u00020\u001eX\u0082\u000e¢\u0006\u0002\n\u0000R\u0012\u0010U\u001a\u00020VX\u0096\u0005¢\u0006\u0006\u001a\u0004\bW\u0010X¨\u0006Y"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/speak/interactor/SpeakInteractor;", "Lcom/lolaspeak/lolaspeak/modules/speak/interactor/SpeakInteractorInput;", "Lkotlinx/coroutines/CoroutineScope;", "presenter", "Lcom/lolaspeak/lolaspeak/modules/speak/presenter/SpeakPresenterInput;", "mixpanelAnalytics", "Lcom/lolaspeak/lolaspeak/services/analytics/mixpanel/MixpanelAnalyticsInput;", "speakNetworking", "Lcom/lolaspeak/lolaspeak/modules/speak/networking/SpeakNetworkingInput;", "customPracticeNetworking", "Lcom/lolaspeak/lolaspeak/modules/custompractice/networking/CustomPracticeNetworkingInput;", "profileNetworking", "Lcom/lolaspeak/lolaspeak/modules/profile/networking/ProfileNetworkingInput;", "readingChatsNetworking", "Lcom/lolaspeak/lolaspeak/modules/readingchats/networking/ReadingChatsNetworkingInput;", "studyBuddyNetworking", "Lcom/lolaspeak/lolaspeak/modules/studybuddy/networking/StudyBuddyNetworkingInput;", "leaderboardNetworking", "Lcom/lolaspeak/lolaspeak/modules/leaderboard/networking/LeaderboardNetworkingInput;", "leaderboardMyXpService", "Lcom/lolaspeak/lolaspeak/services/leaderboard/LeaderboardMyXpServiceInput;", "localStorage", "Lcom/lolaspeak/lolaspeak/services/localstorage/LocalStorageInput;", "<init>", "(Lcom/lolaspeak/lolaspeak/modules/speak/presenter/SpeakPresenterInput;Lcom/lolaspeak/lolaspeak/services/analytics/mixpanel/MixpanelAnalyticsInput;Lcom/lolaspeak/lolaspeak/modules/speak/networking/SpeakNetworkingInput;Lcom/lolaspeak/lolaspeak/modules/custompractice/networking/CustomPracticeNetworkingInput;Lcom/lolaspeak/lolaspeak/modules/profile/networking/ProfileNetworkingInput;Lcom/lolaspeak/lolaspeak/modules/readingchats/networking/ReadingChatsNetworkingInput;Lcom/lolaspeak/lolaspeak/modules/studybuddy/networking/StudyBuddyNetworkingInput;Lcom/lolaspeak/lolaspeak/modules/leaderboard/networking/LeaderboardNetworkingInput;Lcom/lolaspeak/lolaspeak/services/leaderboard/LeaderboardMyXpServiceInput;Lcom/lolaspeak/lolaspeak/services/localstorage/LocalStorageInput;)V", "user", "Lcom/lolaspeak/lolaspeak/services/user/UserInput;", "initializationJob", "Lkotlinx/coroutines/Job;", "isInitialized", "", "lastGeneratedAiContentType", "Lcom/lolaspeak/lolaspeak/modules/custompractice/model/AiContentType;", "selectedTabItem", "Lcom/lolaspeak/lolaspeak/modules/custompractice/model/AiTabLayoutItemType;", "lastGeneratedAiContent", "Lcom/lolaspeak/lolaspeak/networking/model/speak/aicontent/GeneratedAiContent;", "lastGeneratedAiContentAvailable", "generationLimitExceeded", "searchPromptsData", "", "", "studyBuddyLanguages", "Lcom/lolaspeak/lolaspeak/networking/model/languages/SupportedLanguagesResponse;", "studyBuddyIsAvailable", "onResume", "", "checkFirstLoadTooltip", "updateHeaderData", "trackSearchResult", "(ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getSearchPromptItems", "Lcom/lolaspeak/lolaspeak/modules/custompractice/model/SearchPromptItem;", "withContentItem", "updateSpeakData", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "requestPreviewImages", "checkXpChange", "checkNewAchievements", "requestCourse", "item", "Lcom/lolaspeak/lolaspeak/modules/speak/model/SpeakListItem;", "requestFreeSpeaking", "requestReadingChat", "requestPhrasePack", "requestProfile", "requestCourseList", "requestPhrasePackList", "requestFreeSpeakingList", "requestReadingChats", "requestLastGeneratedAiContent", "requestSelectedWordsPractice", "wordsToLearnList", "", "requestGrammarNextPractice", "nextPractice", "Lcom/lolaspeak/lolaspeak/networking/model/grammar/GrammarNextPractice;", "onPromptItemClickedFromHeader", "updateStudyBuddyData", "requestStudyBuddy", "onStudyBuddyLanguageSelected", "openStudyBuddy", "requestSearchHistory", "requestPaywallFromBadge", "requestGiftPurchaseScreen", "coroutineContext", "Lkotlin/coroutines/CoroutineContext;", "getCoroutineContext", "()Lkotlin/coroutines/CoroutineContext;", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class SpeakInteractor implements SpeakInteractorInput, CoroutineScope {
    private final /* synthetic */ CoroutineScope $$delegate_0;
    private final CustomPracticeNetworkingInput customPracticeNetworking;
    private boolean generationLimitExceeded;
    private Job initializationJob;
    private boolean isInitialized;
    private GeneratedAiContent lastGeneratedAiContent;
    private boolean lastGeneratedAiContentAvailable;
    private AiContentType lastGeneratedAiContentType;
    private final LeaderboardMyXpServiceInput leaderboardMyXpService;
    private final LeaderboardNetworkingInput leaderboardNetworking;
    private final LocalStorageInput localStorage;
    private final MixpanelAnalyticsInput mixpanelAnalytics;
    private final SpeakPresenterInput presenter;
    private final ProfileNetworkingInput profileNetworking;
    private final ReadingChatsNetworkingInput readingChatsNetworking;
    private List<String> searchPromptsData;
    private AiTabLayoutItemType selectedTabItem;
    private final SpeakNetworkingInput speakNetworking;
    private boolean studyBuddyIsAvailable;
    private SupportedLanguagesResponse studyBuddyLanguages;
    private final StudyBuddyNetworkingInput studyBuddyNetworking;
    private final UserInput user;

    /* compiled from: SpeakInteractor.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[AiContentType.values().length];
            try {
                iArr[AiContentType.AI_CHAT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[AiContentType.PHRASES.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[AiContentType.GRAMMAR_EXERCISE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[AiContentType.GRAMMAR_SPEAKING.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[AiContentType.WORDS.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[AiContentType.UNKNOWN.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    @Override // kotlinx.coroutines.CoroutineScope
    public CoroutineContext getCoroutineContext() {
        return this.$$delegate_0.getCoroutineContext();
    }

    public SpeakInteractor(SpeakPresenterInput presenter, MixpanelAnalyticsInput mixpanelAnalytics, SpeakNetworkingInput speakNetworking, CustomPracticeNetworkingInput customPracticeNetworking, ProfileNetworkingInput profileNetworking, ReadingChatsNetworkingInput readingChatsNetworking, StudyBuddyNetworkingInput studyBuddyNetworking, LeaderboardNetworkingInput leaderboardNetworking, LeaderboardMyXpServiceInput leaderboardMyXpService, LocalStorageInput localStorage) {
        Intrinsics.checkNotNullParameter(presenter, "presenter");
        Intrinsics.checkNotNullParameter(mixpanelAnalytics, "mixpanelAnalytics");
        Intrinsics.checkNotNullParameter(speakNetworking, "speakNetworking");
        Intrinsics.checkNotNullParameter(customPracticeNetworking, "customPracticeNetworking");
        Intrinsics.checkNotNullParameter(profileNetworking, "profileNetworking");
        Intrinsics.checkNotNullParameter(readingChatsNetworking, "readingChatsNetworking");
        Intrinsics.checkNotNullParameter(studyBuddyNetworking, "studyBuddyNetworking");
        Intrinsics.checkNotNullParameter(leaderboardNetworking, "leaderboardNetworking");
        Intrinsics.checkNotNullParameter(leaderboardMyXpService, "leaderboardMyXpService");
        Intrinsics.checkNotNullParameter(localStorage, "localStorage");
        this.$$delegate_0 = CoroutineScopeKt.MainScope();
        this.presenter = presenter;
        this.mixpanelAnalytics = mixpanelAnalytics;
        this.speakNetworking = speakNetworking;
        this.customPracticeNetworking = customPracticeNetworking;
        this.profileNetworking = profileNetworking;
        this.readingChatsNetworking = readingChatsNetworking;
        this.studyBuddyNetworking = studyBuddyNetworking;
        this.leaderboardNetworking = leaderboardNetworking;
        this.leaderboardMyXpService = leaderboardMyXpService;
        this.localStorage = localStorage;
        this.user = new User();
        this.lastGeneratedAiContentType = AiContentType.UNKNOWN;
        this.selectedTabItem = AiTabLayoutItemType.AI_CHAT;
        this.searchPromptsData = CollectionsKt.emptyList();
    }

    @Override // com.lolaspeak.lolaspeak.modules.speak.interactor.SpeakInteractorInput
    public void onResume() {
        Job launch$default;
        this.mixpanelAnalytics.SPEAK_VIEW();
        if (!this.isInitialized) {
            this.presenter.presentLoaderState(true);
        }
        Job job = this.initializationJob;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        launch$default = BuildersKt.launch(this, Dispatchers.getIO(), null, new SpeakInteractor$onResume$1(this, null), 2, null);
        this.initializationJob = launch$default;
        checkXpChange();
        checkNewAchievements();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void checkFirstLoadTooltip() {
        if (this.localStorage.getSpeakGenerateCustomPracticeTooltipShown(this.user.getId())) {
            return;
        }
        this.localStorage.setSpeakGenerateCustomPracticeTooltipShown(this.user.getId(), true);
        this.presenter.presentGenerateCustomPracticeTooltip();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x013b, code lost:
    
        if (kotlinx.coroutines.BuildersKt.withContext(r15, r2, r0) != r1) goto L49;
     */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00c5  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00d0  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00da  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00ff  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00d5  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00ca  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00b2  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0027  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object updateHeaderData(boolean r14, kotlin.coroutines.Continuation<? super kotlin.Unit> r15) {
        /*
            Method dump skipped, instructions count: 321
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.modules.speak.interactor.SpeakInteractor.updateHeaderData(boolean, kotlin.coroutines.Continuation):java.lang.Object");
    }

    static /* synthetic */ Object updateHeaderData$default(SpeakInteractor speakInteractor, boolean z, Continuation continuation, int i, Object obj) {
        if ((i & 1) != 0) {
            z = false;
        }
        return speakInteractor.updateHeaderData(z, continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final List<SearchPromptItem> getSearchPromptItems(boolean withContentItem) {
        String str;
        String str2;
        GeneratedAiContent generatedAiContent;
        GeneratedAiChatItem aiChatItem;
        if (this.lastGeneratedAiContent != null && withContentItem) {
            if (this.lastGeneratedAiContentType != AiContentType.AI_CHAT || (generatedAiContent = this.lastGeneratedAiContent) == null || (aiChatItem = generatedAiContent.getAiChatItem()) == null || (str = aiChatItem.getImage()) == null) {
                str = "";
            }
            GeneratedAiContent generatedAiContent2 = this.lastGeneratedAiContent;
            if (generatedAiContent2 == null || (str2 = generatedAiContent2.getTitle()) == null) {
                str2 = "";
            }
            List listOf = CollectionsKt.listOf(new SearchPromptItem("", true, new AiContentDisplayData(str, str2, this.lastGeneratedAiContentType)));
            List<String> list = this.searchPromptsData;
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(new SearchPromptItem((String) it.next(), false, null));
            }
            return CollectionsKt.plus((Collection) listOf, (Iterable) arrayList);
        }
        List<String> list2 = this.searchPromptsData;
        ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
        Iterator<T> it2 = list2.iterator();
        while (it2.hasNext()) {
            arrayList2.add(new SearchPromptItem((String) it2.next(), false, null));
        }
        return arrayList2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x0160, code lost:
    
        if (kotlinx.coroutines.BuildersKt.withContext(r13, r4, r0) == r1) goto L42;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x0162, code lost:
    
        return r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x0059, code lost:
    
        if (r13 == r1) goto L42;
     */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0166  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x004e  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0025  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object updateSpeakData(kotlin.coroutines.Continuation<? super kotlin.Unit> r13) {
        /*
            Method dump skipped, instructions count: 361
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.modules.speak.interactor.SpeakInteractor.updateSpeakData(kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // com.lolaspeak.lolaspeak.modules.speak.interactor.SpeakInteractorInput
    public void requestPreviewImages() {
        BuildersKt.launch(this, Dispatchers.getIO(), null, new SpeakInteractor$requestPreviewImages$1(this, null), 2, null);
    }

    private final void checkXpChange() {
        BuildersKt.launch(this, Dispatchers.getIO(), null, new SpeakInteractor$checkXpChange$1(this, null), 2, null);
    }

    private final void checkNewAchievements() {
        BuildersKt.launch(this, Dispatchers.getIO(), null, new SpeakInteractor$checkNewAchievements$1(this, null), 2, null);
    }

    @Override // com.lolaspeak.lolaspeak.modules.speak.interactor.SpeakInteractorInput
    public void requestCourse(SpeakListItem item) {
        Intrinsics.checkNotNullParameter(item, "item");
        this.presenter.presentCourse(item.getId());
    }

    @Override // com.lolaspeak.lolaspeak.modules.speak.interactor.SpeakInteractorInput
    public void requestFreeSpeaking(SpeakListItem item) {
        Intrinsics.checkNotNullParameter(item, "item");
        if (item.getAvailable()) {
            this.presenter.presentChatPractice(item.getId(), this.localStorage.getSelectedChatDifficulty().toString(), true, false);
        } else {
            this.presenter.presentPaywall(Source.SPEAK);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.speak.interactor.SpeakInteractorInput
    public void requestReadingChat(SpeakListItem item) {
        Intrinsics.checkNotNullParameter(item, "item");
        if (item.getAvailable()) {
            this.presenter.presentChatPractice(item.getId(), item.getLevel(), false, false);
        } else {
            this.presenter.presentPaywall(Source.SPEAK);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.speak.interactor.SpeakInteractorInput
    public void requestPhrasePack(SpeakListItem item) {
        Intrinsics.checkNotNullParameter(item, "item");
        if (item.getAvailable()) {
            this.presenter.presentPhrasePack(item.getId(), false);
        } else {
            this.presenter.presentPaywall(Source.SPEAK);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.speak.interactor.SpeakInteractorInput
    public void requestProfile() {
        this.presenter.presentProfile();
    }

    @Override // com.lolaspeak.lolaspeak.modules.speak.interactor.SpeakInteractorInput
    public void requestCourseList() {
        this.presenter.presentCourseList();
    }

    @Override // com.lolaspeak.lolaspeak.modules.speak.interactor.SpeakInteractorInput
    public void requestPhrasePackList() {
        this.presenter.presentPhrasePackList();
    }

    @Override // com.lolaspeak.lolaspeak.modules.speak.interactor.SpeakInteractorInput
    public void requestFreeSpeakingList() {
        this.presenter.presentFreeSpeakingList();
    }

    @Override // com.lolaspeak.lolaspeak.modules.speak.interactor.SpeakInteractorInput
    public void requestReadingChats() {
        this.presenter.presentReadingChats();
    }

    @Override // com.lolaspeak.lolaspeak.modules.speak.interactor.SpeakInteractorInput
    public void requestLastGeneratedAiContent() {
        if (this.lastGeneratedAiContentAvailable) {
            this.mixpanelAnalytics.SPEAK_SEARCH_START_PRACTICE(this.lastGeneratedAiContentType.getTypeForAnalytics());
            switch (WhenMappings.$EnumSwitchMapping$0[this.lastGeneratedAiContentType.ordinal()]) {
                case 1:
                    String chatDifficulty = this.localStorage.getSelectedChatDifficulty().toString();
                    GeneratedAiContent generatedAiContent = this.lastGeneratedAiContent;
                    if ((generatedAiContent != null ? generatedAiContent.getAiChatItem() : null) != null) {
                        SpeakPresenterInput speakPresenterInput = this.presenter;
                        GeneratedAiContent generatedAiContent2 = this.lastGeneratedAiContent;
                        Intrinsics.checkNotNull(generatedAiContent2);
                        GeneratedAiChatItem aiChatItem = generatedAiContent2.getAiChatItem();
                        Intrinsics.checkNotNull(aiChatItem);
                        speakPresenterInput.presentChatPractice(aiChatItem.getId(), chatDifficulty, true, true);
                        return;
                    }
                    return;
                case 2:
                    GeneratedAiContent generatedAiContent3 = this.lastGeneratedAiContent;
                    if ((generatedAiContent3 != null ? generatedAiContent3.getAiPronunciationItem() : null) != null) {
                        SpeakPresenterInput speakPresenterInput2 = this.presenter;
                        GeneratedAiContent generatedAiContent4 = this.lastGeneratedAiContent;
                        Intrinsics.checkNotNull(generatedAiContent4);
                        GeneratedAiContentItem aiPronunciationItem = generatedAiContent4.getAiPronunciationItem();
                        Intrinsics.checkNotNull(aiPronunciationItem);
                        speakPresenterInput2.presentPhrasePack(aiPronunciationItem.getId(), true);
                        return;
                    }
                    return;
                case 3:
                    GeneratedAiContent generatedAiContent5 = this.lastGeneratedAiContent;
                    if ((generatedAiContent5 != null ? generatedAiContent5.getAiGrammarExerciseItem() : null) != null) {
                        SpeakPresenterInput speakPresenterInput3 = this.presenter;
                        GeneratedAiContent generatedAiContent6 = this.lastGeneratedAiContent;
                        Intrinsics.checkNotNull(generatedAiContent6);
                        GeneratedAiContentItem aiGrammarExerciseItem = generatedAiContent6.getAiGrammarExerciseItem();
                        Intrinsics.checkNotNull(aiGrammarExerciseItem);
                        speakPresenterInput3.presentGrammarExercise(aiGrammarExerciseItem.getId());
                        return;
                    }
                    return;
                case 4:
                    GeneratedAiContent generatedAiContent7 = this.lastGeneratedAiContent;
                    if ((generatedAiContent7 != null ? generatedAiContent7.getAiGrammarSpeakingItem() : null) != null) {
                        SpeakPresenterInput speakPresenterInput4 = this.presenter;
                        GeneratedAiContent generatedAiContent8 = this.lastGeneratedAiContent;
                        Intrinsics.checkNotNull(generatedAiContent8);
                        GeneratedAiContentItem aiGrammarSpeakingItem = generatedAiContent8.getAiGrammarSpeakingItem();
                        Intrinsics.checkNotNull(aiGrammarSpeakingItem);
                        speakPresenterInput4.presentGrammarSpeaking(aiGrammarSpeakingItem.getId());
                        return;
                    }
                    return;
                case 5:
                    GeneratedAiContent generatedAiContent9 = this.lastGeneratedAiContent;
                    GeneratedAiContentItem aiWordsItem = generatedAiContent9 != null ? generatedAiContent9.getAiWordsItem() : null;
                    if (aiWordsItem != null) {
                        if (aiWordsItem.getStarted() && aiWordsItem.getIds() != null) {
                            this.presenter.presentWordsPractice(aiWordsItem.getIds());
                            return;
                        } else {
                            this.presenter.presentWordsToLearn(aiWordsItem.getId());
                            return;
                        }
                    }
                    return;
                case 6:
                    return;
                default:
                    throw new NoWhenBranchMatchedException();
            }
        }
        this.presenter.presentPaywall(Source.SPEAK);
    }

    @Override // com.lolaspeak.lolaspeak.modules.speak.interactor.SpeakInteractorInput
    public void requestSelectedWordsPractice(List<Integer> wordsToLearnList) {
        Intrinsics.checkNotNullParameter(wordsToLearnList, "wordsToLearnList");
        if (wordsToLearnList.isEmpty()) {
            return;
        }
        this.presenter.presentWordsPractice(wordsToLearnList);
    }

    @Override // com.lolaspeak.lolaspeak.modules.speak.interactor.SpeakInteractorInput
    public void requestGrammarNextPractice(GrammarNextPractice nextPractice) {
        Intrinsics.checkNotNullParameter(nextPractice, "nextPractice");
        this.presenter.presentGrammarSpeaking(nextPractice.getId());
    }

    @Override // com.lolaspeak.lolaspeak.modules.speak.interactor.SpeakInteractorInput
    public void onPromptItemClickedFromHeader(SearchPromptItem item) {
        Intrinsics.checkNotNullParameter(item, "item");
        if (item.isContentItem()) {
            this.presenter.presentHeaderPromptItems(getSearchPromptItems(false));
            this.presenter.presentGeneratedAiContentVisibility(true, true);
        } else if (this.generationLimitExceeded) {
            this.presenter.presentLimitExceededMessage();
        } else {
            this.mixpanelAnalytics.SPEAK_SEARCH_PRESS_SUGGESTION(item.getPromptText());
            this.presenter.presentSearchHistory(item.getPromptText(), this.selectedTabItem.getTabPosition());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0060, code lost:
    
        if (r6 != r1) goto L23;
     */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0041  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0025  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object updateStudyBuddyData(kotlin.coroutines.Continuation<? super kotlin.Unit> r6) {
        /*
            r5 = this;
            boolean r0 = r6 instanceof com.lolaspeak.lolaspeak.modules.speak.interactor.SpeakInteractor$updateStudyBuddyData$1
            if (r0 == 0) goto L14
            r0 = r6
            com.lolaspeak.lolaspeak.modules.speak.interactor.SpeakInteractor$updateStudyBuddyData$1 r0 = (com.lolaspeak.lolaspeak.modules.speak.interactor.SpeakInteractor$updateStudyBuddyData$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r1 & r2
            if (r1 == 0) goto L14
            int r6 = r0.label
            int r6 = r6 - r2
            r0.label = r6
            goto L19
        L14:
            com.lolaspeak.lolaspeak.modules.speak.interactor.SpeakInteractor$updateStudyBuddyData$1 r0 = new com.lolaspeak.lolaspeak.modules.speak.interactor.SpeakInteractor$updateStudyBuddyData$1
            r0.<init>(r5, r6)
        L19:
            java.lang.Object r6 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L41
            if (r2 == r4) goto L39
            if (r2 != r3) goto L31
            java.lang.Object r5 = r0.L$0
            com.lolaspeak.lolaspeak.modules.speak.interactor.SpeakInteractor r5 = (com.lolaspeak.lolaspeak.modules.speak.interactor.SpeakInteractor) r5
            kotlin.ResultKt.throwOnFailure(r6)
            goto L63
        L31:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L39:
            java.lang.Object r2 = r0.L$0
            com.lolaspeak.lolaspeak.modules.speak.interactor.SpeakInteractor r2 = (com.lolaspeak.lolaspeak.modules.speak.interactor.SpeakInteractor) r2
            kotlin.ResultKt.throwOnFailure(r6)
            goto L52
        L41:
            kotlin.ResultKt.throwOnFailure(r6)
            com.lolaspeak.lolaspeak.modules.studybuddy.networking.StudyBuddyNetworkingInput r6 = r5.studyBuddyNetworking
            r0.L$0 = r5
            r0.label = r4
            java.lang.Object r6 = r6.getStudyBuddyLanguages(r0)
            if (r6 != r1) goto L51
            goto L62
        L51:
            r2 = r5
        L52:
            com.lolaspeak.lolaspeak.networking.model.languages.SupportedLanguagesResponse r6 = (com.lolaspeak.lolaspeak.networking.model.languages.SupportedLanguagesResponse) r6
            r2.studyBuddyLanguages = r6
            com.lolaspeak.lolaspeak.modules.studybuddy.networking.StudyBuddyNetworkingInput r6 = r5.studyBuddyNetworking
            r0.L$0 = r5
            r0.label = r3
            java.lang.Object r6 = r6.getStudyBuddyIsAvailable(r0)
            if (r6 != r1) goto L63
        L62:
            return r1
        L63:
            com.lolaspeak.lolaspeak.networking.model.studybuddy.StudyBuddyIsAvailableResponse r6 = (com.lolaspeak.lolaspeak.networking.model.studybuddy.StudyBuddyIsAvailableResponse) r6
            if (r6 == 0) goto L6c
            boolean r6 = r6.getAvailable()
            goto L6d
        L6c:
            r6 = 0
        L6d:
            r5.studyBuddyIsAvailable = r6
            kotlin.Unit r5 = kotlin.Unit.INSTANCE
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.modules.speak.interactor.SpeakInteractor.updateStudyBuddyData(kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // com.lolaspeak.lolaspeak.modules.speak.interactor.SpeakInteractorInput
    public void requestStudyBuddy() {
        List<UsersLanguage> data;
        SupportedLanguagesResponse supportedLanguagesResponse = this.studyBuddyLanguages;
        if (supportedLanguagesResponse != null && (data = supportedLanguagesResponse.getData()) != null) {
            List<UsersLanguage> list = data;
            if (!(list instanceof Collection) || !list.isEmpty()) {
                for (UsersLanguage usersLanguage : list) {
                    if (Intrinsics.areEqual(usersLanguage.getIso(), this.localStorage.getCurrentLanguage()) || Intrinsics.areEqual(usersLanguage.getIso(), this.localStorage.getSecondLanguage())) {
                        openStudyBuddy();
                        return;
                    }
                }
            }
        }
        this.presenter.presentLanguagesForStudyBuddy();
    }

    @Override // com.lolaspeak.lolaspeak.modules.speak.interactor.SpeakInteractorInput
    public void onStudyBuddyLanguageSelected() {
        List<UsersLanguage> data;
        SupportedLanguagesResponse supportedLanguagesResponse = this.studyBuddyLanguages;
        if (supportedLanguagesResponse == null || (data = supportedLanguagesResponse.getData()) == null) {
            return;
        }
        List<UsersLanguage> list = data;
        if ((list instanceof Collection) && list.isEmpty()) {
            return;
        }
        for (UsersLanguage usersLanguage : list) {
            if (Intrinsics.areEqual(usersLanguage.getIso(), this.localStorage.getCurrentLanguage()) || Intrinsics.areEqual(usersLanguage.getIso(), this.localStorage.getSecondLanguage())) {
                openStudyBuddy();
                return;
            }
        }
    }

    private final void openStudyBuddy() {
        if (this.studyBuddyIsAvailable) {
            this.presenter.presentStudyBuddy();
        } else {
            this.presenter.presentPaywall(Source.BUDDY);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.speak.interactor.SpeakInteractorInput
    public void requestSearchHistory() {
        SpeakPresenterInput.presentSearchHistory$default(this.presenter, null, this.selectedTabItem.getTabPosition(), 1, null);
    }

    @Override // com.lolaspeak.lolaspeak.modules.speak.interactor.SpeakInteractorInput
    public void requestPaywallFromBadge() {
        this.presenter.presentPaywall(Source.PAYWALL_BADGE);
    }

    @Override // com.lolaspeak.lolaspeak.modules.speak.interactor.SpeakInteractorInput
    public void requestGiftPurchaseScreen() {
        this.presenter.presentGiftPurchaseScreen();
    }
}
