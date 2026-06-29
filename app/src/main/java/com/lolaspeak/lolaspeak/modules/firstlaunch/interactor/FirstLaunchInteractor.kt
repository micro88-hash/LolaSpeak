package com.lolaspeak.lolaspeak.modules.firstlaunch.interactor;

import androidx.media3.exoplayer.upstream.CmcdData;
import com.lolaspeak.lolaspeak.modules.firstlaunch.model.EnglishLevel;
import com.lolaspeak.lolaspeak.modules.firstlaunch.model.FirstLaunchHelper;
import com.lolaspeak.lolaspeak.modules.firstlaunch.model.FirstLaunchListItem;
import com.lolaspeak.lolaspeak.modules.firstlaunch.model.FirstLaunchPageItem;
import com.lolaspeak.lolaspeak.modules.firstlaunch.model.FirstLaunchPageType;
import com.lolaspeak.lolaspeak.modules.firstlaunch.model.FirstLaunchSummaryListItem;
import com.lolaspeak.lolaspeak.modules.firstlaunch.model.PracticeGoal;
import com.lolaspeak.lolaspeak.modules.firstlaunch.networking.FirstLaunchNetworkingInput;
import com.lolaspeak.lolaspeak.modules.firstlaunch.presenter.FirstLaunchPresenterInput;
import com.lolaspeak.lolaspeak.networking.model.firstlaunch.HowDidYouFindAndAgeResponse;
import com.lolaspeak.lolaspeak.networking.model.firstlaunch.HowsItem;
import com.lolaspeak.lolaspeak.networking.model.firstlaunch.OnboardingReview;
import com.lolaspeak.lolaspeak.networking.model.firstlaunch.Struggle;
import com.lolaspeak.lolaspeak.networking.model.firstlaunch.Topic;
import com.lolaspeak.lolaspeak.networking.model.firstlaunch.WhysItem;
import com.lolaspeak.lolaspeak.services.analytics.internal.InternalAnalyticsInput;
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.MixpanelAnalyticsInput;
import com.lolaspeak.lolaspeak.services.localstorage.LocalStorageInput;
import com.lolaspeak.lolaspeak.services.localstorage.model.DailyNotificationTime;
import com.lolaspeak.lolaspeak.services.paywall.PaywallServiceInput;
import com.lolaspeak.lolaspeak.services.remoteconfig.RemoteConfigServiceInput;
import com.lolaspeak.lolaspeak.services.user.UserInput;
import io.sentry.SentryBaseEvent;
import io.sentry.protocol.User;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Intrinsics;
import kotlin.random.Random;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;

/* compiled from: FirstLaunchInteractor.kt */
@Metadata(d1 = {"\u0000Î\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010#\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u00012\u00020\u0002BG\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\u0006\u0010\r\u001a\u00020\u000e\u0012\u0006\u0010\u000f\u001a\u00020\u0010\u0012\u0006\u0010\u0011\u001a\u00020\u0012¢\u0006\u0004\b\u0013\u0010\u0014J\b\u0010>\u001a\u00020?H\u0016J\u000e\u0010@\u001a\b\u0012\u0004\u0012\u00020A0$H\u0002J\b\u0010B\u001a\u00020?H\u0016J\b\u0010C\u001a\u00020?H\u0016J\b\u0010D\u001a\u00020?H\u0002J\b\u0010E\u001a\u00020?H\u0016J\u0010\u0010F\u001a\u00020?2\u0006\u0010G\u001a\u00020\u0018H\u0016J\u0010\u0010H\u001a\u00020?2\u0006\u00107\u001a\u00020\u0018H\u0016J\u0010\u0010I\u001a\u00020?2\u0006\u0010J\u001a\u00020=H\u0016J\u0010\u0010K\u001a\u00020?2\u0006\u0010L\u001a\u00020=H\u0016J\u001e\u0010M\u001a\u00020?2\u0006\u0010N\u001a\u00020:2\f\u0010O\u001a\b\u0012\u0004\u0012\u00020P0$H\u0016J\u0018\u0010Q\u001a\u00020?2\u0006\u0010R\u001a\u00020\u00182\u0006\u0010S\u001a\u00020\u0018H\u0016J\u0010\u0010T\u001a\u00020?2\u0006\u0010U\u001a\u00020\u001bH\u0016J\u0010\u0010V\u001a\u00020?2\u0006\u0010W\u001a\u00020=H\u0016J\b\u0010X\u001a\u00020?H\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0016X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0018X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u0018X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u001bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u0018X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\u001eX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001f\u001a\u00020 X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010!\u001a\u0004\u0018\u00010\"X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010#\u001a\b\u0012\u0004\u0012\u00020\u00180$X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010%\u001a\b\u0012\u0004\u0012\u00020\u00180$X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010&\u001a\b\u0012\u0004\u0012\u00020\u00180$X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010'\u001a\b\u0012\u0004\u0012\u00020\u00180$X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010(\u001a\b\u0012\u0004\u0012\u00020)0$X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010*\u001a\b\u0012\u0004\u0012\u00020)0$X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010+\u001a\b\u0012\u0004\u0012\u00020,0$X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010-\u001a\b\u0012\u0004\u0012\u00020.0$X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010/\u001a\b\u0012\u0004\u0012\u0002000$X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u00101\u001a\b\u0012\u0004\u0012\u0002020$X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u00103\u001a\b\u0012\u0004\u0012\u0002040$X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00105\u001a\u000206X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u00107\u001a\u00020\u0018X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u00108\u001a\b\u0012\u0004\u0012\u00020:09X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010;\u001a\b\u0012\u0004\u0012\u00020:09X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010<\u001a\u00020=X\u0082D¢\u0006\u0002\n\u0000R\u0012\u0010Y\u001a\u00020ZX\u0096\u0005¢\u0006\u0006\u001a\u0004\b[\u0010\\¨\u0006]"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/firstlaunch/interactor/FirstLaunchInteractor;", "Lcom/lolaspeak/lolaspeak/modules/firstlaunch/interactor/FirstLaunchInteractorInput;", "Lkotlinx/coroutines/CoroutineScope;", "presenter", "Lcom/lolaspeak/lolaspeak/modules/firstlaunch/presenter/FirstLaunchPresenterInput;", "internalAnalytics", "Lcom/lolaspeak/lolaspeak/services/analytics/internal/InternalAnalyticsInput;", "mixpanelAnalytics", "Lcom/lolaspeak/lolaspeak/services/analytics/mixpanel/MixpanelAnalyticsInput;", "localStorage", "Lcom/lolaspeak/lolaspeak/services/localstorage/LocalStorageInput;", "networking", "Lcom/lolaspeak/lolaspeak/modules/firstlaunch/networking/FirstLaunchNetworkingInput;", "remoteConfigService", "Lcom/lolaspeak/lolaspeak/services/remoteconfig/RemoteConfigServiceInput;", "paywallService", "Lcom/lolaspeak/lolaspeak/services/paywall/PaywallServiceInput;", "firstLaunchHelper", "Lcom/lolaspeak/lolaspeak/modules/firstlaunch/model/FirstLaunchHelper;", "<init>", "(Lcom/lolaspeak/lolaspeak/modules/firstlaunch/presenter/FirstLaunchPresenterInput;Lcom/lolaspeak/lolaspeak/services/analytics/internal/InternalAnalyticsInput;Lcom/lolaspeak/lolaspeak/services/analytics/mixpanel/MixpanelAnalyticsInput;Lcom/lolaspeak/lolaspeak/services/localstorage/LocalStorageInput;Lcom/lolaspeak/lolaspeak/modules/firstlaunch/networking/FirstLaunchNetworkingInput;Lcom/lolaspeak/lolaspeak/services/remoteconfig/RemoteConfigServiceInput;Lcom/lolaspeak/lolaspeak/services/paywall/PaywallServiceInput;Lcom/lolaspeak/lolaspeak/modules/firstlaunch/model/FirstLaunchHelper;)V", "user", "Lcom/lolaspeak/lolaspeak/services/user/UserInput;", "currentScreenIndex", "", "howDidYouFindId", "username", "", "ageId", "englishLevel", "Lcom/lolaspeak/lolaspeak/modules/firstlaunch/model/EnglishLevel;", "practiceGoal", "Lcom/lolaspeak/lolaspeak/modules/firstlaunch/model/PracticeGoal;", "notificationTime", "Lcom/lolaspeak/lolaspeak/services/localstorage/model/DailyNotificationTime;", "selectedHows", "", "selectedWhys", "selectedTopics", "selectedStruggles", "howDidYouFindItems", "Lcom/lolaspeak/lolaspeak/networking/model/firstlaunch/HowDidYouFindAndAgeResponse$Item;", "ageItems", "hows", "Lcom/lolaspeak/lolaspeak/networking/model/firstlaunch/HowsItem;", "whys", "Lcom/lolaspeak/lolaspeak/networking/model/firstlaunch/WhysItem;", "struggles", "Lcom/lolaspeak/lolaspeak/networking/model/firstlaunch/Struggle;", "topics", "Lcom/lolaspeak/lolaspeak/networking/model/firstlaunch/Topic;", "reviews", "Lcom/lolaspeak/lolaspeak/networking/model/firstlaunch/OnboardingReview;", "startTimeMillis", "", "completedStrugglesCount", "skippableSteps", "", "Lcom/lolaspeak/lolaspeak/modules/firstlaunch/model/FirstLaunchPageType;", "skippableStepsAnswered", "isNewFlow", "", "initialize", "", "getFirstLaunchPages", "Lcom/lolaspeak/lolaspeak/modules/firstlaunch/model/FirstLaunchPageItem;", "requestSkipToNextStep", "requestNextStep", "moveToNextStep", "prevStep", "onPageSelected", "position", "struggleTipsCompleted", "vocabularyTestCompleted", "testCompleted", "notificationPermissionCompleted", "granted", "onListItemsSelected", "pageType", "selectedItems", "Lcom/lolaspeak/lolaspeak/modules/firstlaunch/model/FirstLaunchListItem;", "onChangeTime", "h", "m", "onNameChanged", "name", "onKeyboardStateChanged", "visible", "notifyScreenChanged", "coroutineContext", "Lkotlin/coroutines/CoroutineContext;", "getCoroutineContext", "()Lkotlin/coroutines/CoroutineContext;", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class FirstLaunchInteractor implements FirstLaunchInteractorInput, CoroutineScope {
    private final /* synthetic */ CoroutineScope $$delegate_0;
    private int ageId;
    private List<HowDidYouFindAndAgeResponse.Item> ageItems;
    private int completedStrugglesCount;
    private int currentScreenIndex;
    private EnglishLevel englishLevel;
    private final FirstLaunchHelper firstLaunchHelper;
    private int howDidYouFindId;
    private List<HowDidYouFindAndAgeResponse.Item> howDidYouFindItems;
    private List<HowsItem> hows;
    private final InternalAnalyticsInput internalAnalytics;
    private final boolean isNewFlow;
    private final LocalStorageInput localStorage;
    private final MixpanelAnalyticsInput mixpanelAnalytics;
    private final FirstLaunchNetworkingInput networking;
    private DailyNotificationTime notificationTime;
    private final PaywallServiceInput paywallService;
    private PracticeGoal practiceGoal;
    private final FirstLaunchPresenterInput presenter;
    private final RemoteConfigServiceInput remoteConfigService;
    private List<OnboardingReview> reviews;
    private List<Integer> selectedHows;
    private List<Integer> selectedStruggles;
    private List<Integer> selectedTopics;
    private List<Integer> selectedWhys;
    private Set<FirstLaunchPageType> skippableSteps;
    private Set<FirstLaunchPageType> skippableStepsAnswered;
    private final long startTimeMillis;
    private List<Struggle> struggles;
    private List<Topic> topics;
    private final UserInput user;
    private String username;
    private List<WhysItem> whys;

    /* compiled from: FirstLaunchInteractor.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[FirstLaunchPageType.values().length];
            try {
                iArr[FirstLaunchPageType.HOW_DID_YOU_FIND.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[FirstLaunchPageType.NAME.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[FirstLaunchPageType.AGE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[FirstLaunchPageType.WELCOME_ABOARD.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[FirstLaunchPageType.ENGLISH_LEVEL.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[FirstLaunchPageType.HOWS.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[FirstLaunchPageType.WHYS.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[FirstLaunchPageType.GOOD_HANDS.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr[FirstLaunchPageType.STRUGGLES.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr[FirstLaunchPageType.LANGUAGE_TEST.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr[FirstLaunchPageType.FAVORITE_TOPIC.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                iArr[FirstLaunchPageType.GOOD_COMPANY.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                iArr[FirstLaunchPageType.PRACTICE_GOAL.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                iArr[FirstLaunchPageType.NOTIFICATION_TIME.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                iArr[FirstLaunchPageType.SUMMARY.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                iArr[FirstLaunchPageType.PERSONALIZATION.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    @Override // kotlinx.coroutines.CoroutineScope
    public CoroutineContext getCoroutineContext() {
        return this.$$delegate_0.getCoroutineContext();
    }

    public FirstLaunchInteractor(FirstLaunchPresenterInput presenter, InternalAnalyticsInput internalAnalytics, MixpanelAnalyticsInput mixpanelAnalytics, LocalStorageInput localStorage, FirstLaunchNetworkingInput networking, RemoteConfigServiceInput remoteConfigService, PaywallServiceInput paywallService, FirstLaunchHelper firstLaunchHelper) {
        Intrinsics.checkNotNullParameter(presenter, "presenter");
        Intrinsics.checkNotNullParameter(internalAnalytics, "internalAnalytics");
        Intrinsics.checkNotNullParameter(mixpanelAnalytics, "mixpanelAnalytics");
        Intrinsics.checkNotNullParameter(localStorage, "localStorage");
        Intrinsics.checkNotNullParameter(networking, "networking");
        Intrinsics.checkNotNullParameter(remoteConfigService, "remoteConfigService");
        Intrinsics.checkNotNullParameter(paywallService, "paywallService");
        Intrinsics.checkNotNullParameter(firstLaunchHelper, "firstLaunchHelper");
        this.$$delegate_0 = CoroutineScopeKt.MainScope();
        this.presenter = presenter;
        this.internalAnalytics = internalAnalytics;
        this.mixpanelAnalytics = mixpanelAnalytics;
        this.localStorage = localStorage;
        this.networking = networking;
        this.remoteConfigService = remoteConfigService;
        this.paywallService = paywallService;
        this.firstLaunchHelper = firstLaunchHelper;
        this.user = new com.lolaspeak.lolaspeak.services.user.User();
        this.howDidYouFindId = -1;
        this.username = "";
        this.ageId = -1;
        this.englishLevel = EnglishLevel.INTERMEDIATE;
        this.practiceGoal = PracticeGoal.MINUTES_15;
        this.selectedHows = CollectionsKt.emptyList();
        this.selectedWhys = CollectionsKt.emptyList();
        this.selectedTopics = CollectionsKt.emptyList();
        this.selectedStruggles = CollectionsKt.emptyList();
        this.howDidYouFindItems = CollectionsKt.emptyList();
        this.ageItems = CollectionsKt.emptyList();
        this.hows = CollectionsKt.emptyList();
        this.whys = CollectionsKt.emptyList();
        this.struggles = CollectionsKt.emptyList();
        this.topics = CollectionsKt.emptyList();
        this.reviews = CollectionsKt.emptyList();
        this.startTimeMillis = System.currentTimeMillis();
        this.skippableSteps = new LinkedHashSet();
        this.skippableStepsAnswered = new LinkedHashSet();
        this.isNewFlow = true;
    }

    @Override // com.lolaspeak.lolaspeak.modules.firstlaunch.interactor.FirstLaunchInteractorInput
    public void initialize() {
        BuildersKt.launch(this, Dispatchers.getIO(), null, new FirstLaunchInteractor$initialize$1(this, null), 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final List<FirstLaunchPageItem> getFirstLaunchPages() {
        FirstLaunchPageItem firstLaunchPageItem;
        List<FirstLaunchPageType> screensScenario = this.firstLaunchHelper.getScreensScenario();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(screensScenario, 10));
        for (FirstLaunchPageType firstLaunchPageType : screensScenario) {
            switch (WhenMappings.$EnumSwitchMapping$0[firstLaunchPageType.ordinal()]) {
                case 1:
                    firstLaunchPageItem = new FirstLaunchPageItem(firstLaunchPageType, this.firstLaunchHelper.getHowDidYouFindItems(this.howDidYouFindItems, this.howDidYouFindId), true, false, null, 16, null);
                    break;
                case 2:
                    firstLaunchPageItem = new FirstLaunchPageItem(firstLaunchPageType, CollectionsKt.emptyList(), false, false, null, 16, null);
                    break;
                case 3:
                    firstLaunchPageItem = new FirstLaunchPageItem(firstLaunchPageType, this.firstLaunchHelper.getAgeItems(this.ageItems, this.ageId), true, false, null, 16, null);
                    break;
                case 4:
                    firstLaunchPageItem = new FirstLaunchPageItem(firstLaunchPageType, CollectionsKt.emptyList(), false, false, null, 16, null);
                    break;
                case 5:
                    firstLaunchPageItem = new FirstLaunchPageItem(firstLaunchPageType, this.firstLaunchHelper.getLevelsItems(this.englishLevel), true, false, null, 16, null);
                    break;
                case 6:
                    firstLaunchPageItem = new FirstLaunchPageItem(firstLaunchPageType, this.firstLaunchHelper.getHowsItems(this.hows, this.selectedHows), true, true, null, 16, null);
                    break;
                case 7:
                    firstLaunchPageItem = new FirstLaunchPageItem(firstLaunchPageType, this.firstLaunchHelper.getWhysItems(this.whys, this.selectedWhys), true, true, null, 16, null);
                    break;
                case 8:
                    firstLaunchPageItem = new FirstLaunchPageItem(firstLaunchPageType, CollectionsKt.emptyList(), false, true, null, 16, null);
                    break;
                case 9:
                    firstLaunchPageItem = new FirstLaunchPageItem(firstLaunchPageType, this.firstLaunchHelper.getStruggleItems(this.struggles, this.selectedStruggles), true, true, null, 16, null);
                    break;
                case 10:
                    firstLaunchPageItem = new FirstLaunchPageItem(firstLaunchPageType, CollectionsKt.emptyList(), false, false, null, 16, null);
                    break;
                case 11:
                    firstLaunchPageItem = new FirstLaunchPageItem(firstLaunchPageType, this.firstLaunchHelper.getTopicItems(this.topics, this.selectedTopics), false, true, null, 16, null);
                    break;
                case 12:
                    firstLaunchPageItem = new FirstLaunchPageItem(firstLaunchPageType, CollectionsKt.emptyList(), false, true, null, 16, null);
                    break;
                case 13:
                    firstLaunchPageItem = new FirstLaunchPageItem(firstLaunchPageType, this.firstLaunchHelper.getPracticeGoalsItems(this.practiceGoal), true, false, null, 16, null);
                    break;
                case 14:
                    firstLaunchPageItem = new FirstLaunchPageItem(firstLaunchPageType, CollectionsKt.emptyList(), false, false, null, 16, null);
                    break;
                case 15:
                    firstLaunchPageItem = new FirstLaunchPageItem(firstLaunchPageType, CollectionsKt.emptyList(), false, false, null, 16, null);
                    break;
                case 16:
                    firstLaunchPageItem = new FirstLaunchPageItem(firstLaunchPageType, this.firstLaunchHelper.getReviewItems(this.reviews), false, true, null, 16, null);
                    break;
                default:
                    throw new NoWhenBranchMatchedException();
            }
            arrayList.add(firstLaunchPageItem);
        }
        return arrayList;
    }

    @Override // com.lolaspeak.lolaspeak.modules.firstlaunch.interactor.FirstLaunchInteractorInput
    public void requestSkipToNextStep() {
        if (((FirstLaunchPageType) CollectionsKt.getOrNull(this.firstLaunchHelper.getScreensScenario(), this.currentScreenIndex)) == FirstLaunchPageType.NAME) {
            this.username = "";
        }
        requestNextStep();
    }

    @Override // com.lolaspeak.lolaspeak.modules.firstlaunch.interactor.FirstLaunchInteractorInput
    public void requestNextStep() {
        Object obj;
        FirstLaunchPageType firstLaunchPageType = (FirstLaunchPageType) CollectionsKt.getOrNull(this.firstLaunchHelper.getScreensScenario(), this.currentScreenIndex);
        if (firstLaunchPageType == null || firstLaunchPageType == CollectionsKt.lastOrNull((List) this.firstLaunchHelper.getScreensScenario())) {
            BuildersKt.launch(this, Dispatchers.getIO(), null, new FirstLaunchInteractor$requestNextStep$1(this, null), 2, null);
            int size = this.skippableSteps.size() + 1;
            int size2 = this.skippableStepsAnswered.size();
            if (this.localStorage.getOnboardingVideoCompleted()) {
                size2++;
            }
            float f = size2 / size;
            Iterator<T> it = this.ageItems.iterator();
            while (true) {
                if (it.hasNext()) {
                    obj = it.next();
                    if (((HowDidYouFindAndAgeResponse.Item) obj).getId() == this.ageId) {
                        break;
                    }
                } else {
                    obj = null;
                    break;
                }
            }
            HowDidYouFindAndAgeResponse.Item item = (HowDidYouFindAndAgeResponse.Item) obj;
            String title = item != null ? item.getTitle() : null;
            int i = this.howDidYouFindId;
            this.presenter.presentEstimatedResults(this.practiceGoal, f, title, i != -1 ? Integer.valueOf(i) : null, this.englishLevel.name());
            return;
        }
        if (firstLaunchPageType == FirstLaunchPageType.HOW_DID_YOU_FIND) {
            BuildersKt.launch(this, Dispatchers.getIO(), null, new FirstLaunchInteractor$requestNextStep$2(this, firstLaunchPageType, null), 2, null);
        }
        if (firstLaunchPageType == FirstLaunchPageType.NAME) {
            this.skippableSteps.add(firstLaunchPageType);
            this.skippableStepsAnswered.remove(firstLaunchPageType);
            BuildersKt.launch(this, Dispatchers.getIO(), null, new FirstLaunchInteractor$requestNextStep$3(this, null), 2, null);
            if (this.username.length() == 0) {
                this.mixpanelAnalytics.FIRST_LAUNCH_SKIP();
            } else {
                this.skippableStepsAnswered.add(firstLaunchPageType);
                this.mixpanelAnalytics.FIRST_LAUNCH_NAME_SENT();
            }
        }
        if (firstLaunchPageType == FirstLaunchPageType.AGE) {
            BuildersKt.launch(this, Dispatchers.getIO(), null, new FirstLaunchInteractor$requestNextStep$4(this, firstLaunchPageType, null), 2, null);
        }
        if (firstLaunchPageType == FirstLaunchPageType.ENGLISH_LEVEL) {
            BuildersKt.launch(this, Dispatchers.getIO(), null, new FirstLaunchInteractor$requestNextStep$5(this, null), 2, null);
            this.mixpanelAnalytics.FIRST_LAUNCH_LEVEL_SELECTED(this.englishLevel.toString());
        }
        if (firstLaunchPageType == FirstLaunchPageType.HOWS) {
            this.skippableSteps.add(firstLaunchPageType);
            this.skippableStepsAnswered.remove(firstLaunchPageType);
            if (!this.selectedHows.isEmpty()) {
                this.skippableStepsAnswered.add(firstLaunchPageType);
            }
            BuildersKt.launch(this, Dispatchers.getIO(), null, new FirstLaunchInteractor$requestNextStep$6(this, null), 2, null);
            this.mixpanelAnalytics.FIRST_LAUNCH_SOURCE_OPTIONS_SELECTED(this.selectedHows);
        }
        if (firstLaunchPageType == FirstLaunchPageType.WHYS) {
            this.skippableSteps.add(firstLaunchPageType);
            this.skippableStepsAnswered.remove(firstLaunchPageType);
            if (!this.selectedWhys.isEmpty()) {
                this.skippableStepsAnswered.add(firstLaunchPageType);
            }
            BuildersKt.launch(this, Dispatchers.getIO(), null, new FirstLaunchInteractor$requestNextStep$7(this, null), 2, null);
            this.mixpanelAnalytics.FIRST_LAUNCH_REASON_OPTIONS_SELECTED(this.selectedWhys);
        }
        if (firstLaunchPageType == FirstLaunchPageType.STRUGGLES) {
            BuildersKt.launch(this, Dispatchers.getIO(), null, new FirstLaunchInteractor$requestNextStep$8(this, null), 2, null);
            this.mixpanelAnalytics.FIRST_LAUNCH_STRUGGLE_OPTIONS_SELECTED(this.selectedStruggles);
            List<Struggle> list = this.struggles;
            ArrayList arrayList = new ArrayList();
            for (Object obj2 : list) {
                if (this.selectedStruggles.contains(Integer.valueOf(((Struggle) obj2).getId()))) {
                    arrayList.add(obj2);
                }
            }
            ArrayList arrayList2 = arrayList;
            ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList2, 10));
            Iterator it2 = arrayList2.iterator();
            while (it2.hasNext()) {
                arrayList3.add(((Struggle) it2.next()).getWatchVideo());
            }
            this.presenter.presentTips(arrayList3);
            return;
        }
        if (firstLaunchPageType == FirstLaunchPageType.LANGUAGE_TEST) {
            this.skippableSteps.add(firstLaunchPageType);
            this.skippableStepsAnswered.remove(firstLaunchPageType);
            this.presenter.presentLanguageTest(!this.isNewFlow);
            return;
        }
        if (firstLaunchPageType == FirstLaunchPageType.FAVORITE_TOPIC) {
            this.skippableSteps.add(firstLaunchPageType);
            this.skippableStepsAnswered.remove(firstLaunchPageType);
            if (!this.selectedTopics.isEmpty()) {
                this.skippableStepsAnswered.add(firstLaunchPageType);
            }
            BuildersKt.launch(this, Dispatchers.getIO(), null, new FirstLaunchInteractor$requestNextStep$9(this, null), 2, null);
            this.mixpanelAnalytics.FIRST_LAUNCH_TOPICS_SELECTED(this.selectedTopics);
        }
        if (firstLaunchPageType == FirstLaunchPageType.PRACTICE_GOAL) {
            BuildersKt.launch(this, Dispatchers.getIO(), null, new FirstLaunchInteractor$requestNextStep$10(this, null), 2, null);
            this.mixpanelAnalytics.FIRST_LAUNCH_GOAL_SELECTED(this.practiceGoal.toString());
        }
        if (firstLaunchPageType == FirstLaunchPageType.NOTIFICATION_TIME) {
            DailyNotificationTime dailyNotificationTime = this.notificationTime;
            if (dailyNotificationTime == null) {
                return;
            }
            this.localStorage.setDailyNotificationTime(dailyNotificationTime);
            this.presenter.requestNotificationPermission();
            this.mixpanelAnalytics.FIRST_LAUNCH_NOTIFICATIONS_TIME_SELECTED(dailyNotificationTime.toString());
            return;
        }
        moveToNextStep();
    }

    private final void moveToNextStep() {
        this.currentScreenIndex++;
        notifyScreenChanged();
    }

    @Override // com.lolaspeak.lolaspeak.modules.firstlaunch.interactor.FirstLaunchInteractorInput
    public void prevStep() {
        FirstLaunchPageType firstLaunchPageType = (FirstLaunchPageType) CollectionsKt.getOrNull(this.firstLaunchHelper.getScreensScenario(), this.currentScreenIndex);
        if (firstLaunchPageType == CollectionsKt.firstOrNull((List) this.firstLaunchHelper.getScreensScenario()) || firstLaunchPageType == CollectionsKt.lastOrNull((List) this.firstLaunchHelper.getScreensScenario())) {
            return;
        }
        this.currentScreenIndex--;
        notifyScreenChanged();
    }

    @Override // com.lolaspeak.lolaspeak.modules.firstlaunch.interactor.FirstLaunchInteractorInput
    public void onPageSelected(int position) {
        int i;
        FirstLaunchPageType firstLaunchPageType = (FirstLaunchPageType) CollectionsKt.getOrNull(this.firstLaunchHelper.getScreensScenario(), position);
        int i2 = 0;
        this.presenter.presentContinueButtonAsStart(false);
        this.presenter.presentContinueButtonEnabled(true);
        this.presenter.presentSkipButtonVisible(false);
        this.presenter.presentBackButtonVisible((firstLaunchPageType == CollectionsKt.firstOrNull((List) this.firstLaunchHelper.getScreensScenario()) || firstLaunchPageType == CollectionsKt.lastOrNull((List) this.firstLaunchHelper.getScreensScenario())) ? false : true);
        Iterator<FirstLaunchPageType> it = this.firstLaunchHelper.getScreensScenario().iterator();
        int i3 = 0;
        while (true) {
            i = -1;
            if (!it.hasNext()) {
                i3 = -1;
                break;
            } else if (it.next() == FirstLaunchPageType.WELCOME_ABOARD) {
                break;
            } else {
                i3++;
            }
        }
        this.presenter.presentWelcomeVideoPause(i3);
        Iterator<FirstLaunchPageType> it2 = this.firstLaunchHelper.getScreensScenario().iterator();
        while (true) {
            if (!it2.hasNext()) {
                break;
            }
            if (it2.next() == FirstLaunchPageType.GOOD_HANDS) {
                i = i2;
                break;
            }
            i2++;
        }
        this.presenter.presentGoodHandsVideoPause(i);
        if (firstLaunchPageType != null) {
            int i4 = WhenMappings.$EnumSwitchMapping$0[firstLaunchPageType.ordinal()];
            if (i4 == 1) {
                this.presenter.presentHowDidYouFindStep();
                return;
            }
            if (i4 == 2) {
                this.presenter.presentSkipButtonVisible(true);
                this.presenter.presentNameStep(position);
                return;
            }
            if (i4 == 4) {
                this.presenter.presentWelcomeVideoPlay(position);
                this.presenter.presentWelcomeAboardHeader(position, this.username);
                return;
            }
            if (i4 == 12) {
                this.presenter.presentGoodCompanyStep(position);
                return;
            }
            if (i4 != 15) {
                if (i4 == 16) {
                    BuildersKt.launch(this, Dispatchers.getIO(), null, new FirstLaunchInteractor$onPageSelected$1(this, null), 2, null);
                    List<Topic> list = this.topics;
                    ArrayList arrayList = new ArrayList();
                    for (Object obj : list) {
                        if (this.selectedTopics.contains(Integer.valueOf(((Topic) obj).getId()))) {
                            arrayList.add(obj);
                        }
                    }
                    List mutableList = CollectionsKt.toMutableList((Collection) arrayList);
                    if (mutableList.size() < 3 && !this.topics.isEmpty()) {
                        while (mutableList.size() < 3) {
                            Topic topic = (Topic) CollectionsKt.random(this.topics, Random.INSTANCE);
                            if (!mutableList.contains(topic)) {
                                mutableList.add(topic);
                            }
                        }
                    }
                    this.presenter.presentPersonalizingStep(this.currentScreenIndex, CollectionsKt.take(CollectionsKt.shuffled(mutableList), 3));
                    this.mixpanelAnalytics.FIRST_LAUNCH_START_PERSONALIZATION();
                    return;
                }
                switch (i4) {
                    case 8:
                        this.presenter.presentGoodHandsStep(position);
                        break;
                    case 9:
                        this.presenter.presentContinueButtonEnabled(!this.selectedStruggles.isEmpty());
                        break;
                    case 10:
                        this.presenter.presentContinueButtonAsStart(true);
                        break;
                }
                return;
            }
            List<Struggle> list2 = this.struggles;
            ArrayList arrayList2 = new ArrayList();
            for (Object obj2 : list2) {
                if (this.selectedStruggles.contains(Integer.valueOf(((Struggle) obj2).getId()))) {
                    arrayList2.add(obj2);
                }
            }
            ArrayList arrayList3 = arrayList2;
            ArrayList arrayList4 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList3, 10));
            Iterator it3 = arrayList3.iterator();
            while (true) {
                String str = "";
                if (!it3.hasNext()) {
                    break;
                }
                Struggle struggle = (Struggle) it3.next();
                String title = struggle.getTitle();
                String image = struggle.getImage();
                if (image != null) {
                    str = image;
                }
                arrayList4.add(new FirstLaunchSummaryListItem(title, str));
            }
            ArrayList arrayList5 = arrayList4;
            List<WhysItem> list3 = this.whys;
            ArrayList arrayList6 = new ArrayList();
            for (Object obj3 : list3) {
                if (this.selectedWhys.contains(Integer.valueOf(((WhysItem) obj3).getId()))) {
                    arrayList6.add(obj3);
                }
            }
            ArrayList<WhysItem> arrayList7 = arrayList6;
            ArrayList arrayList8 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList7, 10));
            for (WhysItem whysItem : arrayList7) {
                String title2 = whysItem.getTitle();
                String image2 = whysItem.getImage();
                if (image2 == null) {
                    image2 = "";
                }
                arrayList8.add(new FirstLaunchSummaryListItem(title2, image2));
            }
            ArrayList arrayList9 = arrayList8;
            List<Topic> list4 = this.topics;
            ArrayList arrayList10 = new ArrayList();
            for (Object obj4 : list4) {
                if (this.selectedTopics.contains(Integer.valueOf(((Topic) obj4).getId()))) {
                    arrayList10.add(obj4);
                }
            }
            ArrayList<Topic> arrayList11 = arrayList10;
            ArrayList arrayList12 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList11, 10));
            for (Topic topic2 : arrayList11) {
                String title3 = topic2.getTitle();
                String icon = topic2.getIcon();
                if (icon == null) {
                    icon = "";
                }
                arrayList12.add(new FirstLaunchSummaryListItem(title3, icon));
            }
            ArrayList arrayList13 = arrayList12;
            List<HowsItem> list5 = this.hows;
            ArrayList arrayList14 = new ArrayList();
            for (Object obj5 : list5) {
                if (this.selectedHows.contains(Integer.valueOf(((HowsItem) obj5).getId()))) {
                    arrayList14.add(obj5);
                }
            }
            ArrayList<HowsItem> arrayList15 = arrayList14;
            ArrayList arrayList16 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList15, 10));
            for (HowsItem howsItem : arrayList15) {
                String title4 = howsItem.getTitle();
                String image3 = howsItem.getImage();
                if (image3 == null) {
                    image3 = "";
                }
                arrayList16.add(new FirstLaunchSummaryListItem(title4, image3));
            }
            ArrayList arrayList17 = arrayList16;
            FirstLaunchPresenterInput firstLaunchPresenterInput = this.presenter;
            String str2 = this.username;
            EnglishLevel englishLevel = this.englishLevel;
            PracticeGoal practiceGoal = this.practiceGoal;
            String currentLanguage = this.localStorage.getCurrentLanguage();
            Intrinsics.checkNotNullExpressionValue(currentLanguage, "getCurrentLanguage(...)");
            String currentLanguageName = this.localStorage.getCurrentLanguageName();
            Intrinsics.checkNotNullExpressionValue(currentLanguageName, "getCurrentLanguageName(...)");
            firstLaunchPresenterInput.presentSummaryStep(position, str2, englishLevel, practiceGoal, currentLanguage, currentLanguageName, arrayList5, arrayList9, arrayList13, arrayList17);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.firstlaunch.interactor.FirstLaunchInteractorInput
    public void struggleTipsCompleted(int completedStrugglesCount) {
        this.completedStrugglesCount = completedStrugglesCount;
        moveToNextStep();
    }

    @Override // com.lolaspeak.lolaspeak.modules.firstlaunch.interactor.FirstLaunchInteractorInput
    public void vocabularyTestCompleted(boolean testCompleted) {
        if (testCompleted) {
            this.skippableStepsAnswered.add(FirstLaunchPageType.LANGUAGE_TEST);
        }
        moveToNextStep();
    }

    @Override // com.lolaspeak.lolaspeak.modules.firstlaunch.interactor.FirstLaunchInteractorInput
    public void notificationPermissionCompleted(boolean granted) {
        this.localStorage.setNotificationIsEnabled(granted);
        BuildersKt.launch(this, Dispatchers.getIO(), null, new FirstLaunchInteractor$notificationPermissionCompleted$1(this, granted, null), 2, null);
        moveToNextStep();
    }

    @Override // com.lolaspeak.lolaspeak.modules.firstlaunch.interactor.FirstLaunchInteractorInput
    public void onListItemsSelected(FirstLaunchPageType pageType, List<FirstLaunchListItem> selectedItems) {
        Intrinsics.checkNotNullParameter(pageType, "pageType");
        Intrinsics.checkNotNullParameter(selectedItems, "selectedItems");
        int i = WhenMappings.$EnumSwitchMapping$0[pageType.ordinal()];
        if (i == 1) {
            FirstLaunchListItem firstLaunchListItem = (FirstLaunchListItem) CollectionsKt.firstOrNull((List) selectedItems);
            if (firstLaunchListItem != null) {
                this.howDidYouFindId = firstLaunchListItem.getId();
                return;
            }
            return;
        }
        if (i == 3) {
            FirstLaunchListItem firstLaunchListItem2 = (FirstLaunchListItem) CollectionsKt.firstOrNull((List) selectedItems);
            if (firstLaunchListItem2 != null) {
                this.ageId = firstLaunchListItem2.getId();
                return;
            }
            return;
        }
        if (i == 9) {
            List<FirstLaunchListItem> list = selectedItems;
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(Integer.valueOf(((FirstLaunchListItem) it.next()).getId()));
            }
            this.selectedStruggles = arrayList;
            this.presenter.presentContinueButtonEnabled(!r5.isEmpty());
            return;
        }
        if (i == 11) {
            List<FirstLaunchListItem> list2 = selectedItems;
            ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
            Iterator<T> it2 = list2.iterator();
            while (it2.hasNext()) {
                arrayList2.add(Integer.valueOf(((FirstLaunchListItem) it2.next()).getId()));
            }
            this.selectedTopics = arrayList2;
            return;
        }
        Object obj = null;
        if (i == 13) {
            FirstLaunchListItem firstLaunchListItem3 = (FirstLaunchListItem) CollectionsKt.firstOrNull((List) selectedItems);
            if (firstLaunchListItem3 != null) {
                Iterator<E> it3 = PracticeGoal.getEntries().iterator();
                while (true) {
                    if (!it3.hasNext()) {
                        break;
                    }
                    Object next = it3.next();
                    if (Intrinsics.areEqual(((PracticeGoal) next).name(), firstLaunchListItem3.getValue())) {
                        obj = next;
                        break;
                    }
                }
                PracticeGoal practiceGoal = (PracticeGoal) obj;
                if (practiceGoal == null) {
                    practiceGoal = this.practiceGoal;
                }
                this.practiceGoal = practiceGoal;
                return;
            }
            return;
        }
        if (i == 5) {
            FirstLaunchListItem firstLaunchListItem4 = (FirstLaunchListItem) CollectionsKt.firstOrNull((List) selectedItems);
            if (firstLaunchListItem4 != null) {
                Iterator<E> it4 = EnglishLevel.getEntries().iterator();
                while (true) {
                    if (!it4.hasNext()) {
                        break;
                    }
                    Object next2 = it4.next();
                    if (Intrinsics.areEqual(((EnglishLevel) next2).name(), firstLaunchListItem4.getValue())) {
                        obj = next2;
                        break;
                    }
                }
                EnglishLevel englishLevel = (EnglishLevel) obj;
                if (englishLevel == null) {
                    englishLevel = this.englishLevel;
                }
                this.englishLevel = englishLevel;
                return;
            }
            return;
        }
        if (i == 6) {
            List<FirstLaunchListItem> list3 = selectedItems;
            ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list3, 10));
            Iterator<T> it5 = list3.iterator();
            while (it5.hasNext()) {
                arrayList3.add(Integer.valueOf(((FirstLaunchListItem) it5.next()).getId()));
            }
            this.selectedHows = arrayList3;
            return;
        }
        if (i != 7) {
            return;
        }
        List<FirstLaunchListItem> list4 = selectedItems;
        ArrayList arrayList4 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list4, 10));
        Iterator<T> it6 = list4.iterator();
        while (it6.hasNext()) {
            arrayList4.add(Integer.valueOf(((FirstLaunchListItem) it6.next()).getId()));
        }
        this.selectedWhys = arrayList4;
    }

    @Override // com.lolaspeak.lolaspeak.modules.firstlaunch.interactor.FirstLaunchInteractorInput
    public void onChangeTime(int h, int m) {
        this.notificationTime = new DailyNotificationTime(h, m);
    }

    @Override // com.lolaspeak.lolaspeak.modules.firstlaunch.interactor.FirstLaunchInteractorInput
    public void onNameChanged(String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        if (((FirstLaunchPageType) CollectionsKt.getOrNull(this.firstLaunchHelper.getScreensScenario(), this.currentScreenIndex)) == FirstLaunchPageType.NAME) {
            this.username = name;
            this.presenter.presentContinueButtonEnabled(name.length() > 1);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.firstlaunch.interactor.FirstLaunchInteractorInput
    public void onKeyboardStateChanged(boolean visible) {
        this.presenter.presentKeyboardStateChanged(this.currentScreenIndex, visible);
    }

    private final void notifyScreenChanged() {
        this.presenter.presentScreen(this.currentScreenIndex);
    }
}
