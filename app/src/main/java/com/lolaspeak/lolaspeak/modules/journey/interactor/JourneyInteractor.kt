package com.lolaspeak.lolaspeak.modules.journey.interactor;

import com.lolaspeak.lolaspeak.components.FiveStarRateModal;
import com.lolaspeak.lolaspeak.modules.feedback.model.FeedbackDialogKind;
import com.lolaspeak.lolaspeak.modules.journey.model.JourneyFlowData;
import com.lolaspeak.lolaspeak.modules.journey.model.JourneyFlowType;
import com.lolaspeak.lolaspeak.modules.journey.model.JourneyItem;
import com.lolaspeak.lolaspeak.modules.journey.model.JourneyItemState;
import com.lolaspeak.lolaspeak.modules.journey.model.JourneyItemType;
import com.lolaspeak.lolaspeak.modules.journey.model.JourneyNextSectionItem;
import com.lolaspeak.lolaspeak.modules.journey.model.NewJourneyItemFeedback;
import com.lolaspeak.lolaspeak.modules.journey.networking.JourneyNetworkingInput;
import com.lolaspeak.lolaspeak.modules.journey.presenter.JourneyPresenterInput;
import com.lolaspeak.lolaspeak.modules.leaderboard.networking.LeaderboardNetworkingInput;
import com.lolaspeak.lolaspeak.modules.profile.networking.ProfileNetworkingInput;
import com.lolaspeak.lolaspeak.modules.readingchats.model.ChatDifficulty;
import com.lolaspeak.lolaspeak.networking.model.journey.JourneyWordsProgressRequest;
import com.lolaspeak.lolaspeak.services.analytics.internal.InternalAnalyticsInput;
import com.lolaspeak.lolaspeak.services.analytics.internal_v2.InternalAnalyticsV2Input;
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.MixpanelAnalyticsInput;
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.model.JourneySectionType;
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.model.LeaderboardSource;
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.model.Source;
import com.lolaspeak.lolaspeak.services.leaderboard.LeaderboardMyXpServiceInput;
import com.lolaspeak.lolaspeak.services.localstorage.LocalStorageInput;
import com.lolaspeak.lolaspeak.services.paywall.PaywallServiceInput;
import com.lolaspeak.lolaspeak.services.remoteconfig.RemoteConfigServiceInput;
import com.lolaspeak.lolaspeak.services.user.User;
import com.lolaspeak.lolaspeak.services.user.UserInput;
import io.sentry.SentryBaseEvent;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* compiled from: JourneyInteractor.kt */
@Metadata(d1 = {"\u0000¾\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010#\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b1\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u00012\u00020\u0002B_\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\u0006\u0010\r\u001a\u00020\u000e\u0012\u0006\u0010\u000f\u001a\u00020\u0010\u0012\u0006\u0010\u0011\u001a\u00020\u0012\u0012\u0006\u0010\u0013\u001a\u00020\u0014\u0012\u0006\u0010\u0015\u001a\u00020\u0016\u0012\u0006\u0010\u0017\u001a\u00020\u0018¢\u0006\u0004\b\u0019\u0010\u001aJ\b\u0010?\u001a\u00020@H\u0016J\b\u0010A\u001a\u00020@H\u0016J\b\u0010B\u001a\u00020@H\u0016J\b\u0010C\u001a\u00020@H\u0016J\u0010\u0010D\u001a\u00020@2\u0006\u00104\u001a\u00020&H\u0016J\b\u0010E\u001a\u00020@H\u0016J\u0010\u0010F\u001a\u00020@2\u0006\u00105\u001a\u00020)H\u0016J\u000e\u0010G\u001a\u00020@H\u0082@¢\u0006\u0002\u0010HJ\u0016\u0010I\u001a\u00020@2\u0006\u0010J\u001a\u00020&H\u0082@¢\u0006\u0002\u0010KJ\u0018\u0010O\u001a\u00020@2\u0006\u0010P\u001a\u00020&2\u0006\u0010L\u001a\u00020&H\u0002J\b\u0010Q\u001a\u00020@H\u0002J\u000e\u0010R\u001a\u00020@H\u0082@¢\u0006\u0002\u0010HJ8\u0010S\u001a\u00020@2\u0006\u0010T\u001a\u00020)2\u0006\u0010U\u001a\u00020&2\u0006\u0010V\u001a\u00020)2\u0006\u0010W\u001a\u0002082\u0006\u0010X\u001a\u0002082\u0006\u0010Y\u001a\u00020)H\u0002J\b\u0010Z\u001a\u00020@H\u0002J\b\u0010[\u001a\u00020@H\u0002J\b\u0010\\\u001a\u00020@H\u0002J \u0010]\u001a\u00020@2\u0006\u0010^\u001a\u00020)2\u0006\u0010_\u001a\u00020&2\u0006\u0010`\u001a\u00020&H\u0016J\b\u0010a\u001a\u00020@H\u0016J\u0017\u0010b\u001a\u00020@2\b\u0010c\u001a\u0004\u0018\u00010)H\u0002¢\u0006\u0002\u0010dJ\u0010\u0010e\u001a\u00020@2\u0006\u0010f\u001a\u00020&H\u0016J\u0016\u0010g\u001a\u00020@2\f\u0010h\u001a\b\u0012\u0004\u0012\u00020)0 H\u0016J\u0010\u0010i\u001a\u00020@2\u0006\u0010^\u001a\u00020&H\u0016J\b\u0010j\u001a\u00020@H\u0016J\u0010\u0010k\u001a\u00020@2\u0006\u0010l\u001a\u00020<H\u0016J\b\u0010m\u001a\u00020@H\u0016J\b\u0010n\u001a\u00020@H\u0016J\b\u0010o\u001a\u00020@H\u0016J\u0010\u0010p\u001a\u00020@2\u0006\u0010q\u001a\u00020rH\u0016J\b\u0010s\u001a\u00020@H\u0016J\b\u0010t\u001a\u00020@H\u0016J\b\u0010u\u001a\u00020@H\u0002J\b\u0010v\u001a\u00020@H\u0002J\u0010\u0010w\u001a\u00020@2\u0006\u0010x\u001a\u00020)H\u0016J\u0010\u0010y\u001a\u00020@2\u0006\u0010z\u001a\u00020)H\u0016J\b\u0010{\u001a\u00020@H\u0016J\u0010\u0010|\u001a\u00020@2\u0006\u0010}\u001a\u00020!H\u0016J\u0010\u0010~\u001a\u00020@2\u0006\u0010q\u001a\u00020\u007fH\u0016J\u0012\u0010\u0080\u0001\u001a\u00020@2\u0007\u0010\u0081\u0001\u001a\u00020!H\u0002J\u0012\u0010\u0082\u0001\u001a\u00020@2\u0007\u0010\u0081\u0001\u001a\u00020!H\u0002J\u0012\u0010\u0083\u0001\u001a\u00020@2\u0007\u0010\u0081\u0001\u001a\u00020!H\u0002J\u0012\u0010\u0084\u0001\u001a\u00020@2\u0007\u0010\u0081\u0001\u001a\u00020!H\u0002J\u0012\u0010\u0085\u0001\u001a\u00020@2\u0007\u0010\u0081\u0001\u001a\u00020!H\u0002J\u0012\u0010\u0086\u0001\u001a\u00020@2\u0007\u0010\u0081\u0001\u001a\u00020!H\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0014X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0016X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0018X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u001cX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u001d\u001a\u0004\u0018\u00010\u001eX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020!0 X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\"\u001a\b\u0012\u0004\u0012\u00020$0#X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010%\u001a\u00020&X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010'\u001a\u00020&X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010(\u001a\u00020)X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010*\u001a\u0004\u0018\u00010!X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010+\u001a\u0004\u0018\u00010,X\u0082\u000e¢\u0006\u0002\n\u0000R\u0012\u0010-\u001a\u0004\u0018\u00010)X\u0082\u000e¢\u0006\u0004\n\u0002\u0010.R\u0012\u0010/\u001a\u0004\u0018\u00010)X\u0082\u000e¢\u0006\u0004\n\u0002\u0010.R\u000e\u00100\u001a\u00020)X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00101\u001a\u00020&X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u00102\u001a\u0004\u0018\u00010!X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00103\u001a\u00020&X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00104\u001a\u00020&X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00105\u001a\u00020)X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00106\u001a\u00020)X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00107\u001a\u000208X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00109\u001a\u000208X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010:\u001a\u00020)X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010;\u001a\u0004\u0018\u00010<X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010=\u001a\u00020>X\u0082\u000e¢\u0006\u0002\n\u0000R\u001e\u0010L\u001a\u00020&*\b\u0012\u0004\u0012\u00020!0 8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bM\u0010NR\u0016\u0010\u0087\u0001\u001a\u00030\u0088\u0001X\u0096\u0005¢\u0006\b\u001a\u0006\b\u0089\u0001\u0010\u008a\u0001¨\u0006\u008b\u0001"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/journey/interactor/JourneyInteractor;", "Lcom/lolaspeak/lolaspeak/modules/journey/interactor/JourneyInteractorInput;", "Lkotlinx/coroutines/CoroutineScope;", "presenter", "Lcom/lolaspeak/lolaspeak/modules/journey/presenter/JourneyPresenterInput;", "localStorage", "Lcom/lolaspeak/lolaspeak/services/localstorage/LocalStorageInput;", "paywallService", "Lcom/lolaspeak/lolaspeak/services/paywall/PaywallServiceInput;", "journeyNetworking", "Lcom/lolaspeak/lolaspeak/modules/journey/networking/JourneyNetworkingInput;", "profileNetworking", "Lcom/lolaspeak/lolaspeak/modules/profile/networking/ProfileNetworkingInput;", "leaderboardNetworking", "Lcom/lolaspeak/lolaspeak/modules/leaderboard/networking/LeaderboardNetworkingInput;", "remoteConfigService", "Lcom/lolaspeak/lolaspeak/services/remoteconfig/RemoteConfigServiceInput;", "leaderboardMyXpService", "Lcom/lolaspeak/lolaspeak/services/leaderboard/LeaderboardMyXpServiceInput;", "mixpanelAnalytics", "Lcom/lolaspeak/lolaspeak/services/analytics/mixpanel/MixpanelAnalyticsInput;", "internalAnalytics", "Lcom/lolaspeak/lolaspeak/services/analytics/internal/InternalAnalyticsInput;", "internalAnalyticsV2", "Lcom/lolaspeak/lolaspeak/services/analytics/internal_v2/InternalAnalyticsV2Input;", "<init>", "(Lcom/lolaspeak/lolaspeak/modules/journey/presenter/JourneyPresenterInput;Lcom/lolaspeak/lolaspeak/services/localstorage/LocalStorageInput;Lcom/lolaspeak/lolaspeak/services/paywall/PaywallServiceInput;Lcom/lolaspeak/lolaspeak/modules/journey/networking/JourneyNetworkingInput;Lcom/lolaspeak/lolaspeak/modules/profile/networking/ProfileNetworkingInput;Lcom/lolaspeak/lolaspeak/modules/leaderboard/networking/LeaderboardNetworkingInput;Lcom/lolaspeak/lolaspeak/services/remoteconfig/RemoteConfigServiceInput;Lcom/lolaspeak/lolaspeak/services/leaderboard/LeaderboardMyXpServiceInput;Lcom/lolaspeak/lolaspeak/services/analytics/mixpanel/MixpanelAnalyticsInput;Lcom/lolaspeak/lolaspeak/services/analytics/internal/InternalAnalyticsInput;Lcom/lolaspeak/lolaspeak/services/analytics/internal_v2/InternalAnalyticsV2Input;)V", "user", "Lcom/lolaspeak/lolaspeak/services/user/UserInput;", "journeyFlowData", "Lcom/lolaspeak/lolaspeak/modules/journey/model/JourneyFlowData;", "journeyItems", "", "Lcom/lolaspeak/lolaspeak/modules/journey/model/JourneyItem;", "shownJourneyNotifications", "", "Lcom/lolaspeak/lolaspeak/modules/journey/model/JourneyItemType;", "isJourneyScreenVisible", "", "journeyTabOpenedEventTracked", "highlightedIndex", "", "highlightedItem", "initializationJob", "Lkotlinx/coroutines/Job;", "lastEpisodeId", "Ljava/lang/Integer;", "lastCourseId", "visibleSectionNumber", "isFirstScroll", "lastOpenedJourneyItem", "returningFromPractice", "canShowWidgetPicker", "selectedSectionId", "inProgressSectionId", "currentSectionName", "", "currentSectionImage", "currentSectionLessons", "nextSectionItem", "Lcom/lolaspeak/lolaspeak/modules/journey/model/JourneyNextSectionItem;", "journeyItemTypeSettingsMode", "Lcom/lolaspeak/lolaspeak/components/FiveStarRateModal$JourneyItemTypeSettingsMode;", "onViewCreated", "", "onPause", "onResume", "selectedEnglishLevelChanged", "setCanShowWidgetPicker", "setReturnedFromPractice", "setCurrentSectionId", "checkCurrentItem", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "updateAllJourneyItems", "isFirstLoad", "(ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "allItemsCompleted", "getAllItemsCompleted", "(Ljava/util/List;)Z", "trackJourneyTabOpenedEvent", "newJourney", "checkLockedItem", "updateStatusButtonsOldFlow", "showUnitCompletedCongratulation", "unitsPassedCount", "showSectionCompleted", "sectionNumber", "sectionName", "sectionImage", "sectionLessons", "showJourneyItems", "checkNewJourneyFeedbackNeeded", "checkOldJourneyFeedbackNeeded", "sendFiveStarRateResult", "result", "requestJourneySettings", "requestToDisableItemType", "sendFiveStarRateSkip", "trackPracticeRateEvent", "rate", "(Ljava/lang/Integer;)V", "requestProfile", "scrollToStreak", "requestSelectedWordsPractice", "wordsToLearn", "trackDailyWordsWidgetModalResult", "requestSectionsList", "requestNextSection", "nextSection", "onFirstPaywallClosed", "trackFiveStarRateExtendedUIEvent", "requestLeaderboard", "requestCompetitionStart", "source", "Lcom/lolaspeak/lolaspeak/services/analytics/mixpanel/model/LeaderboardSource;", "requestGiftPurchaseScreen", "showFiveStarRateFeedback", "checkNewAchievements", "requestJourneyFlowNotification", "requestSectionDataOld", "firstVisibleItemPosition", "requestScrollToCurrentItem", "fromPosition", "requestJourneySettingsActivity", "openJourneyItem", "item", "requestPaywall", "Lcom/lolaspeak/lolaspeak/services/analytics/mixpanel/model/Source;", "openWords", "journeyItem", "openEpisode", "openEpisodeTips", "openPronunciation", "openWatchVideo", "openChatPractice", "coroutineContext", "Lkotlin/coroutines/CoroutineContext;", "getCoroutineContext", "()Lkotlin/coroutines/CoroutineContext;", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class JourneyInteractor implements JourneyInteractorInput, CoroutineScope {
    private final /* synthetic */ CoroutineScope $$delegate_0;
    private boolean canShowWidgetPicker;
    private String currentSectionImage;
    private int currentSectionLessons;
    private String currentSectionName;
    private int highlightedIndex;
    private JourneyItem highlightedItem;
    private int inProgressSectionId;
    private Job initializationJob;
    private final InternalAnalyticsInput internalAnalytics;
    private final InternalAnalyticsV2Input internalAnalyticsV2;
    private boolean isFirstScroll;
    private boolean isJourneyScreenVisible;
    private JourneyFlowData journeyFlowData;
    private FiveStarRateModal.JourneyItemTypeSettingsMode journeyItemTypeSettingsMode;
    private List<JourneyItem> journeyItems;
    private final JourneyNetworkingInput journeyNetworking;
    private boolean journeyTabOpenedEventTracked;
    private Integer lastCourseId;
    private Integer lastEpisodeId;
    private JourneyItem lastOpenedJourneyItem;
    private final LeaderboardMyXpServiceInput leaderboardMyXpService;
    private final LeaderboardNetworkingInput leaderboardNetworking;
    private final LocalStorageInput localStorage;
    private final MixpanelAnalyticsInput mixpanelAnalytics;
    private JourneyNextSectionItem nextSectionItem;
    private final PaywallServiceInput paywallService;
    private final JourneyPresenterInput presenter;
    private final ProfileNetworkingInput profileNetworking;
    private final RemoteConfigServiceInput remoteConfigService;
    private boolean returningFromPractice;
    private int selectedSectionId;
    private final Set<JourneyItemType> shownJourneyNotifications;
    private final UserInput user;
    private int visibleSectionNumber;

    /* compiled from: JourneyInteractor.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[JourneyItemType.values().length];
            try {
                iArr[JourneyItemType.WORDS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[JourneyItemType.WORDS_IN_PROGRESS.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[JourneyItemType.EPISODES.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[JourneyItemType.TIPS.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[JourneyItemType.PHRASES.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[JourneyItemType.WATCH_VIDEO.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[JourneyItemType.CHATS.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[JourneyItemType.GUIDED_SPEAKING.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr[JourneyItemType.FREE_SPEAKING.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    @Override // kotlinx.coroutines.CoroutineScope
    public CoroutineContext getCoroutineContext() {
        return this.$$delegate_0.getCoroutineContext();
    }

    public JourneyInteractor(JourneyPresenterInput presenter, LocalStorageInput localStorage, PaywallServiceInput paywallService, JourneyNetworkingInput journeyNetworking, ProfileNetworkingInput profileNetworking, LeaderboardNetworkingInput leaderboardNetworking, RemoteConfigServiceInput remoteConfigService, LeaderboardMyXpServiceInput leaderboardMyXpService, MixpanelAnalyticsInput mixpanelAnalytics, InternalAnalyticsInput internalAnalytics, InternalAnalyticsV2Input internalAnalyticsV2) {
        Intrinsics.checkNotNullParameter(presenter, "presenter");
        Intrinsics.checkNotNullParameter(localStorage, "localStorage");
        Intrinsics.checkNotNullParameter(paywallService, "paywallService");
        Intrinsics.checkNotNullParameter(journeyNetworking, "journeyNetworking");
        Intrinsics.checkNotNullParameter(profileNetworking, "profileNetworking");
        Intrinsics.checkNotNullParameter(leaderboardNetworking, "leaderboardNetworking");
        Intrinsics.checkNotNullParameter(remoteConfigService, "remoteConfigService");
        Intrinsics.checkNotNullParameter(leaderboardMyXpService, "leaderboardMyXpService");
        Intrinsics.checkNotNullParameter(mixpanelAnalytics, "mixpanelAnalytics");
        Intrinsics.checkNotNullParameter(internalAnalytics, "internalAnalytics");
        Intrinsics.checkNotNullParameter(internalAnalyticsV2, "internalAnalyticsV2");
        this.$$delegate_0 = CoroutineScopeKt.MainScope();
        this.presenter = presenter;
        this.localStorage = localStorage;
        this.paywallService = paywallService;
        this.journeyNetworking = journeyNetworking;
        this.profileNetworking = profileNetworking;
        this.leaderboardNetworking = leaderboardNetworking;
        this.remoteConfigService = remoteConfigService;
        this.leaderboardMyXpService = leaderboardMyXpService;
        this.mixpanelAnalytics = mixpanelAnalytics;
        this.internalAnalytics = internalAnalytics;
        this.internalAnalyticsV2 = internalAnalyticsV2;
        this.user = new User();
        this.journeyItems = CollectionsKt.emptyList();
        this.shownJourneyNotifications = new LinkedHashSet();
        this.visibleSectionNumber = -1;
        this.isFirstScroll = true;
        this.selectedSectionId = -1;
        this.inProgressSectionId = -1;
        this.currentSectionName = "";
        this.currentSectionImage = "";
        this.journeyItemTypeSettingsMode = FiveStarRateModal.JourneyItemTypeSettingsMode.HIDDEN;
    }

    @Override // com.lolaspeak.lolaspeak.modules.journey.interactor.JourneyInteractorInput
    public void onViewCreated() {
        this.presenter.notifyFirstLoadStarted();
    }

    @Override // com.lolaspeak.lolaspeak.modules.journey.interactor.JourneyInteractorInput
    public void onPause() {
        this.isJourneyScreenVisible = false;
    }

    @Override // com.lolaspeak.lolaspeak.modules.journey.interactor.JourneyInteractorInput
    public void onResume() {
        Job launch$default;
        this.isJourneyScreenVisible = true;
        Job job = this.initializationJob;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        launch$default = BuildersKt.launch(this, Dispatchers.getIO(), null, new JourneyInteractor$onResume$1(this, null), 2, null);
        this.initializationJob = launch$default;
    }

    @Override // com.lolaspeak.lolaspeak.modules.journey.interactor.JourneyInteractorInput
    public void selectedEnglishLevelChanged() {
        this.isFirstScroll = true;
        this.presenter.presentCurrentPosition();
        BuildersKt.launch(this, Dispatchers.getIO(), null, new JourneyInteractor$selectedEnglishLevelChanged$1(this, null), 2, null);
    }

    @Override // com.lolaspeak.lolaspeak.modules.journey.interactor.JourneyInteractorInput
    public void setCanShowWidgetPicker(boolean canShowWidgetPicker) {
        this.canShowWidgetPicker = canShowWidgetPicker;
    }

    @Override // com.lolaspeak.lolaspeak.modules.journey.interactor.JourneyInteractorInput
    public void setReturnedFromPractice() {
        this.returningFromPractice = true;
    }

    @Override // com.lolaspeak.lolaspeak.modules.journey.interactor.JourneyInteractorInput
    public void setCurrentSectionId(int selectedSectionId) {
        if (selectedSectionId == -1 || selectedSectionId == this.selectedSectionId) {
            return;
        }
        this.selectedSectionId = selectedSectionId;
        this.presenter.presentJourneyItems(CollectionsKt.emptyList());
        this.presenter.presentNextSections(CollectionsKt.emptyList());
        this.presenter.presentLoaderState(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object checkCurrentItem(Continuation<? super Unit> continuation) {
        Object coroutineScope = CoroutineScopeKt.coroutineScope(new JourneyInteractor$checkCurrentItem$2(this, null), continuation);
        return coroutineScope == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? coroutineScope : Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x04ce, code lost:
    
        if (kotlinx.coroutines.BuildersKt.withContext(r2, r6, r3) == r4) goto L203;
     */
    /* JADX WARN: Code restructure failed: missing block: B:214:0x00bc, code lost:
    
        if (r5 == r4) goto L203;
     */
    /* JADX WARN: Code restructure failed: missing block: B:216:0x00d8, code lost:
    
        if (r5 == r4) goto L203;
     */
    /* JADX WARN: Code restructure failed: missing block: B:218:0x0102, code lost:
    
        if (r5 == r4) goto L203;
     */
    /* JADX WARN: Removed duplicated region for block: B:11:0x0035  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0042  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x03dd  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x03f0  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x03ff  */
    /* JADX WARN: Removed duplicated region for block: B:171:0x0428  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x046e  */
    /* JADX WARN: Removed duplicated region for block: B:176:0x0475  */
    /* JADX WARN: Removed duplicated region for block: B:179:0x04a9  */
    /* JADX WARN: Removed duplicated region for block: B:180:0x0430  */
    /* JADX WARN: Removed duplicated region for block: B:186:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:192:0x0122  */
    /* JADX WARN: Removed duplicated region for block: B:194:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:198:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0059  */
    /* JADX WARN: Removed duplicated region for block: B:202:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0126  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x002d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object updateAllJourneyItems(boolean r48, kotlin.coroutines.Continuation<? super kotlin.Unit> r49) {
        /*
            Method dump skipped, instructions count: 1254
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.modules.journey.interactor.JourneyInteractor.updateAllJourneyItems(boolean, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean updateAllJourneyItems$lambda$9(JourneyItem it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getLargePreviewImage().length() > 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String updateAllJourneyItems$lambda$10(JourneyItem it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getLargePreviewImage();
    }

    private final boolean getAllItemsCompleted(List<JourneyItem> list) {
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            JourneyItem journeyItem = (JourneyItem) obj;
            if (journeyItem.getType() != JourneyItemType.UNIT && journeyItem.getType() != JourneyItemType.UNIT_NEW) {
                arrayList.add(obj);
            }
        }
        ArrayList<JourneyItem> arrayList2 = arrayList;
        if ((arrayList2 instanceof Collection) && arrayList2.isEmpty()) {
            return true;
        }
        for (JourneyItem journeyItem2 : arrayList2) {
            if (journeyItem2.getState() != JourneyItemState.COMPLETED && journeyItem2.getState() != JourneyItemState.COMPLETED_LOCKED) {
                return false;
            }
        }
        return true;
    }

    private final void trackJourneyTabOpenedEvent(boolean newJourney, boolean allItemsCompleted) {
        JourneySectionType journeySectionType;
        if (!this.isJourneyScreenVisible || this.journeyTabOpenedEventTracked) {
            return;
        }
        this.journeyTabOpenedEventTracked = true;
        if (newJourney) {
            MixpanelAnalyticsInput mixpanelAnalyticsInput = this.mixpanelAnalytics;
            if (allItemsCompleted) {
                journeySectionType = JourneySectionType.OLD;
            } else {
                journeySectionType = JourneySectionType.CURRENT;
            }
            mixpanelAnalyticsInput.JOURNEY_TAB_OPENED(journeySectionType);
            return;
        }
        this.mixpanelAnalytics.JOURNEY_TAB_OPENED(null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void checkLockedItem() {
        if (this.isJourneyScreenVisible) {
            JourneyItem journeyItem = this.highlightedItem;
            if ((journeyItem != null ? journeyItem.getState() : null) == JourneyItemState.LOCKED) {
                this.presenter.presentLockedJourneyContentHint();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0069, code lost:
    
        if (kotlinx.coroutines.BuildersKt.withContext(r2, r4, r0) == r1) goto L23;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x006b, code lost:
    
        return r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0048, code lost:
    
        if (r7 == r1) goto L23;
     */
    /* JADX WARN: Removed duplicated region for block: B:19:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x006f  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x003d  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0025  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object updateStatusButtonsOldFlow(kotlin.coroutines.Continuation<? super kotlin.Unit> r7) {
        /*
            r6 = this;
            boolean r0 = r7 instanceof com.lolaspeak.lolaspeak.modules.journey.interactor.JourneyInteractor$updateStatusButtonsOldFlow$1
            if (r0 == 0) goto L14
            r0 = r7
            com.lolaspeak.lolaspeak.modules.journey.interactor.JourneyInteractor$updateStatusButtonsOldFlow$1 r0 = (com.lolaspeak.lolaspeak.modules.journey.interactor.JourneyInteractor$updateStatusButtonsOldFlow$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r1 & r2
            if (r1 == 0) goto L14
            int r7 = r0.label
            int r7 = r7 - r2
            r0.label = r7
            goto L19
        L14:
            com.lolaspeak.lolaspeak.modules.journey.interactor.JourneyInteractor$updateStatusButtonsOldFlow$1 r0 = new com.lolaspeak.lolaspeak.modules.journey.interactor.JourneyInteractor$updateStatusButtonsOldFlow$1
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
            com.lolaspeak.lolaspeak.networking.model.journey.JourneyResponse r6 = (com.lolaspeak.lolaspeak.networking.model.journey.JourneyResponse) r6
            kotlin.ResultKt.throwOnFailure(r7)
            goto L6c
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
            com.lolaspeak.lolaspeak.modules.journey.networking.JourneyNetworkingInput r7 = r6.journeyNetworking
            r0.label = r4
            java.lang.Object r7 = r7.getJourneysOldFlow(r0)
            if (r7 != r1) goto L4b
            goto L6b
        L4b:
            com.lolaspeak.lolaspeak.networking.model.journey.JourneyResponse r7 = (com.lolaspeak.lolaspeak.networking.model.journey.JourneyResponse) r7
            if (r7 == 0) goto L6f
            kotlinx.coroutines.MainCoroutineDispatcher r2 = kotlinx.coroutines.Dispatchers.getMain()
            kotlin.coroutines.CoroutineContext r2 = (kotlin.coroutines.CoroutineContext) r2
            com.lolaspeak.lolaspeak.modules.journey.interactor.JourneyInteractor$updateStatusButtonsOldFlow$2 r4 = new com.lolaspeak.lolaspeak.modules.journey.interactor.JourneyInteractor$updateStatusButtonsOldFlow$2
            r5 = 0
            r4.<init>(r6, r7, r5)
            kotlin.jvm.functions.Function2 r4 = (kotlin.jvm.functions.Function2) r4
            java.lang.Object r6 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r7)
            r0.L$0 = r6
            r0.label = r3
            java.lang.Object r6 = kotlinx.coroutines.BuildersKt.withContext(r2, r4, r0)
            if (r6 != r1) goto L6c
        L6b:
            return r1
        L6c:
            kotlin.Unit r6 = kotlin.Unit.INSTANCE
            return r6
        L6f:
            kotlin.Unit r6 = kotlin.Unit.INSTANCE
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.modules.journey.interactor.JourneyInteractor.updateStatusButtonsOldFlow(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void showUnitCompletedCongratulation(int unitsPassedCount, boolean showSectionCompleted, int sectionNumber, String sectionName, String sectionImage, int sectionLessons) {
        this.mixpanelAnalytics.JOURNEY_UNIT_COMPLETED();
        if (showSectionCompleted) {
            this.mixpanelAnalytics.JOURNEY_SECTION_COMPLETED();
        }
        this.presenter.presentUnitCompleted(unitsPassedCount, showSectionCompleted, sectionNumber, sectionName, sectionImage, sectionLessons);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void showJourneyItems() {
        List<JourneyNextSectionItem> emptyList;
        this.presenter.presentJourneyItems(this.journeyItems);
        JourneyPresenterInput journeyPresenterInput = this.presenter;
        JourneyNextSectionItem journeyNextSectionItem = this.nextSectionItem;
        if (journeyNextSectionItem == null || (emptyList = CollectionsKt.listOf(journeyNextSectionItem)) == null) {
            emptyList = CollectionsKt.emptyList();
        }
        journeyPresenterInput.presentNextSections(emptyList);
        this.presenter.presentCurrentPosition();
        requestJourneyFlowNotification();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0043, code lost:
    
        if ((r1 != null ? r1.getType() : null) == com.lolaspeak.lolaspeak.modules.journey.model.JourneyItemType.WORDS_IN_PROGRESS) goto L22;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void checkNewJourneyFeedbackNeeded() {
        /*
            r5 = this;
            com.lolaspeak.lolaspeak.services.localstorage.LocalStorageInput r0 = r5.localStorage
            com.lolaspeak.lolaspeak.services.user.UserInput r1 = r5.user
            java.lang.String r1 = r1.getId()
            int r0 = r0.getWordsPracticeCount(r1)
            int r1 = r0 + (-1)
            int r1 = r1 % 15
            r2 = 1
            if (r1 != 0) goto L23
            com.lolaspeak.lolaspeak.services.localstorage.LocalStorageInput r1 = r5.localStorage
            com.lolaspeak.lolaspeak.services.user.UserInput r3 = r5.user
            java.lang.String r3 = r3.getId()
            boolean r1 = r1.getDailyWordsWidgetModalShown(r3, r0)
            if (r1 != 0) goto L23
            r1 = r2
            goto L24
        L23:
            r1 = 0
        L24:
            boolean r3 = r5.canShowWidgetPicker
            if (r3 == 0) goto L56
            if (r1 == 0) goto L56
            com.lolaspeak.lolaspeak.modules.journey.model.JourneyItem r1 = r5.lastOpenedJourneyItem
            r3 = 0
            if (r1 == 0) goto L34
            com.lolaspeak.lolaspeak.modules.journey.model.JourneyItemType r1 = r1.getType()
            goto L35
        L34:
            r1 = r3
        L35:
            com.lolaspeak.lolaspeak.modules.journey.model.JourneyItemType r4 = com.lolaspeak.lolaspeak.modules.journey.model.JourneyItemType.WORDS
            if (r1 == r4) goto L45
            com.lolaspeak.lolaspeak.modules.journey.model.JourneyItem r1 = r5.lastOpenedJourneyItem
            if (r1 == 0) goto L41
            com.lolaspeak.lolaspeak.modules.journey.model.JourneyItemType r3 = r1.getType()
        L41:
            com.lolaspeak.lolaspeak.modules.journey.model.JourneyItemType r1 = com.lolaspeak.lolaspeak.modules.journey.model.JourneyItemType.WORDS_IN_PROGRESS
            if (r3 != r1) goto L56
        L45:
            com.lolaspeak.lolaspeak.services.localstorage.LocalStorageInput r1 = r5.localStorage
            com.lolaspeak.lolaspeak.services.user.UserInput r3 = r5.user
            java.lang.String r3 = r3.getId()
            r1.setDailyWordsWidgetModalShown(r3, r0, r2)
            com.lolaspeak.lolaspeak.modules.journey.presenter.JourneyPresenterInput r5 = r5.presenter
            r5.presentDailyWordsWidgetModal()
            return
        L56:
            r5.showFiveStarRateFeedback()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.modules.journey.interactor.JourneyInteractor.checkNewJourneyFeedbackNeeded():void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void checkOldJourneyFeedbackNeeded() {
        JourneyItem journeyItem;
        Integer courseId;
        JourneyItem journeyItem2;
        JourneyItem journeyItem3 = this.lastOpenedJourneyItem;
        if (journeyItem3 != null && journeyItem3.getUnitNumber() == 1 && (journeyItem2 = this.lastOpenedJourneyItem) != null && journeyItem2.getSectionNumber() == 1) {
            JourneyItem journeyItem4 = this.lastOpenedJourneyItem;
            if ((journeyItem4 != null ? journeyItem4.getType() : null) == JourneyItemType.EPISODES) {
                return;
            }
        }
        JourneyItem journeyItem5 = this.lastOpenedJourneyItem;
        if (journeyItem5 != null && journeyItem5.getUnitNumber() == 1 && (journeyItem = this.lastOpenedJourneyItem) != null && journeyItem.getSectionNumber() == 1) {
            JourneyItem journeyItem6 = this.lastOpenedJourneyItem;
            if ((journeyItem6 != null ? journeyItem6.getType() : null) == JourneyItemType.TIPS) {
                if (!this.localStorage.getOneOffUserFeedbackShown(this.user.getId())) {
                    this.localStorage.setOneOffUserFeedbackShown(this.user.getId(), true);
                    JourneyItem journeyItem7 = (JourneyItem) CollectionsKt.getOrNull(this.journeyItems, 1);
                    JourneyPresenterInput journeyPresenterInput = this.presenter;
                    FeedbackDialogKind feedbackDialogKind = FeedbackDialogKind.FEEDBACK_EPISODE;
                    int i = 0;
                    int id = journeyItem7 != null ? journeyItem7.getId() : 0;
                    if (journeyItem7 != null && (courseId = journeyItem7.getCourseId()) != null) {
                        i = courseId.intValue();
                    }
                    journeyPresenterInput.presentFeedbackModal(feedbackDialogKind, id, i);
                    return;
                }
                showFiveStarRateFeedback();
                return;
            }
        }
        if (this.lastEpisodeId != null && this.lastCourseId != null) {
            if (!this.localStorage.getCourseUserFeedbackShown(this.user.getId(), String.valueOf(this.lastCourseId))) {
                BuildersKt.launch(this, Dispatchers.getIO(), null, new JourneyInteractor$checkOldJourneyFeedbackNeeded$1(this, null), 2, null);
                return;
            } else {
                showFiveStarRateFeedback();
                return;
            }
        }
        showFiveStarRateFeedback();
    }

    @Override // com.lolaspeak.lolaspeak.modules.journey.interactor.JourneyInteractorInput
    public void sendFiveStarRateResult(int result, boolean requestJourneySettings, boolean requestToDisableItemType) {
        if (this.lastOpenedJourneyItem != null) {
            JourneyFlowData journeyFlowData = this.journeyFlowData;
            if ((journeyFlowData != null ? journeyFlowData.getCurrentFlow() : null) != JourneyFlowType.V3) {
                BuildersKt.launch(this, Dispatchers.getIO(), null, new JourneyInteractor$sendFiveStarRateResult$4(this, result, null), 2, null);
            } else if (result > 3 || requestJourneySettings) {
                BuildersKt.launch(this, Dispatchers.getIO(), null, new JourneyInteractor$sendFiveStarRateResult$1(this, result, null), 2, null);
                if (requestJourneySettings) {
                    requestJourneySettingsActivity();
                }
            } else {
                JourneyPresenterInput journeyPresenterInput = this.presenter;
                JourneyItem journeyItem = this.lastOpenedJourneyItem;
                Intrinsics.checkNotNull(journeyItem);
                int unitId = journeyItem.getUnitId();
                JourneyItem journeyItem2 = this.lastOpenedJourneyItem;
                Intrinsics.checkNotNull(journeyItem2);
                int itemId = journeyItem2.getItemId();
                JourneyItem journeyItem3 = this.lastOpenedJourneyItem;
                Intrinsics.checkNotNull(journeyItem3);
                journeyPresenterInput.presentNewJourneyItemTextFeedback(new NewJourneyItemFeedback(unitId, itemId, result, -1, journeyItem3.getType() == JourneyItemType.TIPS));
                if (requestToDisableItemType) {
                    JourneyInteractor journeyInteractor = this;
                    BuildersKt.launch(journeyInteractor, Dispatchers.getIO(), null, new JourneyInteractor$sendFiveStarRateResult$2(this, null), 2, null);
                    BuildersKt.launch(journeyInteractor, Dispatchers.getIO(), null, new JourneyInteractor$sendFiveStarRateResult$3(this, null), 2, null);
                }
            }
        }
        trackPracticeRateEvent(Integer.valueOf(result));
    }

    @Override // com.lolaspeak.lolaspeak.modules.journey.interactor.JourneyInteractorInput
    public void sendFiveStarRateSkip() {
        if (this.lastOpenedJourneyItem != null) {
            JourneyFlowData journeyFlowData = this.journeyFlowData;
            if ((journeyFlowData != null ? journeyFlowData.getCurrentFlow() : null) == JourneyFlowType.V3) {
                BuildersKt.launch(this, Dispatchers.getIO(), null, new JourneyInteractor$sendFiveStarRateSkip$1(this, null), 2, null);
            }
        }
        trackPracticeRateEvent(null);
    }

    private final void trackPracticeRateEvent(Integer rate) {
        BuildersKt.launch(this, Dispatchers.getIO(), null, new JourneyInteractor$trackPracticeRateEvent$1(this, rate, null), 2, null);
    }

    @Override // com.lolaspeak.lolaspeak.modules.journey.interactor.JourneyInteractorInput
    public void requestProfile(boolean scrollToStreak) {
        this.presenter.presentProfile(scrollToStreak);
    }

    @Override // com.lolaspeak.lolaspeak.modules.journey.interactor.JourneyInteractorInput
    public void requestSelectedWordsPractice(List<Integer> wordsToLearn) {
        Intrinsics.checkNotNullParameter(wordsToLearn, "wordsToLearn");
        JourneyItem journeyItem = this.lastOpenedJourneyItem;
        if (journeyItem != null) {
            Intrinsics.checkNotNull(journeyItem);
            if (journeyItem.getType() == JourneyItemType.WORDS) {
                JourneyItem journeyItem2 = this.lastOpenedJourneyItem;
                if (journeyItem2 != null) {
                    journeyItem2.setStarted(true);
                }
                JourneyPresenterInput journeyPresenterInput = this.presenter;
                JourneyItem journeyItem3 = this.lastOpenedJourneyItem;
                Intrinsics.checkNotNull(journeyItem3);
                journeyPresenterInput.presentWordsPractice(journeyItem3.getId(), JourneyWordsProgressRequest.TYPE_WORDS);
            }
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.journey.interactor.JourneyInteractorInput
    public void trackDailyWordsWidgetModalResult(boolean result) {
        if (result) {
            this.mixpanelAnalytics.WIDGET_ADD(Source.JOURNEY);
        } else {
            this.mixpanelAnalytics.WIDGET_SKIP(Source.JOURNEY);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.journey.interactor.JourneyInteractorInput
    public void requestSectionsList() {
        this.presenter.presentSectionsList();
    }

    @Override // com.lolaspeak.lolaspeak.modules.journey.interactor.JourneyInteractorInput
    public void requestNextSection(JourneyNextSectionItem nextSection) {
        Intrinsics.checkNotNullParameter(nextSection, "nextSection");
        if (nextSection.getAvailable()) {
            setCurrentSectionId(nextSection.getId());
            onResume();
        } else {
            this.presenter.presentFutureJourneyContentHint();
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.journey.interactor.JourneyInteractorInput
    public void onFirstPaywallClosed() {
        Object obj;
        Iterator<T> it = this.journeyItems.iterator();
        while (true) {
            if (!it.hasNext()) {
                obj = null;
                break;
            }
            obj = it.next();
            JourneyItem journeyItem = (JourneyItem) obj;
            if (journeyItem.getType() != JourneyItemType.UNIT && journeyItem.getType() != JourneyItemType.UNIT_NEW) {
                break;
            }
        }
        JourneyItem journeyItem2 = (JourneyItem) obj;
        if (journeyItem2 != null) {
            openJourneyItem(journeyItem2);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.journey.interactor.JourneyInteractorInput
    public void trackFiveStarRateExtendedUIEvent() {
        JourneyItem journeyItem = this.lastOpenedJourneyItem;
        if (journeyItem != null) {
            this.mixpanelAnalytics.JOURNEY_SETTINGS_EXTENDED_FEEDBACK_MODAL(journeyItem.getType().getSettingsValue());
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.journey.interactor.JourneyInteractorInput
    public void requestLeaderboard() {
        this.mixpanelAnalytics.LEADERBOARD_TABLE_VIEW(LeaderboardSource.JOURNEY_HEADER);
        this.presenter.presentLeaderboard();
    }

    @Override // com.lolaspeak.lolaspeak.modules.journey.interactor.JourneyInteractorInput
    public void requestCompetitionStart(LeaderboardSource source) {
        Intrinsics.checkNotNullParameter(source, "source");
        this.mixpanelAnalytics.LEADERBOARD_JOIN_VIEW(source);
        this.presenter.presentCompetitionStart();
    }

    @Override // com.lolaspeak.lolaspeak.modules.journey.interactor.JourneyInteractorInput
    public void requestGiftPurchaseScreen() {
        this.presenter.presentGiftPurchaseScreen();
    }

    @Override // com.lolaspeak.lolaspeak.modules.journey.interactor.JourneyInteractorInput
    public void showFiveStarRateFeedback() {
        JourneyPresenterInput journeyPresenterInput = this.presenter;
        FiveStarRateModal.JourneyItemTypeSettingsMode journeyItemTypeSettingsMode = this.journeyItemTypeSettingsMode;
        JourneyItem journeyItem = this.lastOpenedJourneyItem;
        journeyPresenterInput.presentFiveStarRateModal(journeyItemTypeSettingsMode, journeyItem != null ? journeyItem.getType() : null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void checkNewAchievements() {
        BuildersKt.launch(this, Dispatchers.getIO(), null, new JourneyInteractor$checkNewAchievements$1(this, null), 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void requestJourneyFlowNotification() {
        JourneyItem journeyItem;
        if (this.isJourneyScreenVisible) {
            JourneyFlowData journeyFlowData = this.journeyFlowData;
            if ((journeyFlowData != null ? journeyFlowData.getCurrentFlow() : null) == JourneyFlowType.V3 || (journeyItem = this.highlightedItem) == null || this.shownJourneyNotifications.contains(journeyItem.getType())) {
                return;
            }
            this.presenter.presentJourneyFlowNotification(journeyItem.getType());
            this.shownJourneyNotifications.add(journeyItem.getType());
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.journey.interactor.JourneyInteractorInput
    public void requestSectionDataOld(int firstVisibleItemPosition) {
        JourneyItem journeyItem;
        JourneyFlowData journeyFlowData = this.journeyFlowData;
        if ((journeyFlowData != null ? journeyFlowData.getCurrentFlow() : null) != JourneyFlowType.V2 || (journeyItem = (JourneyItem) CollectionsKt.getOrNull(this.journeyItems, firstVisibleItemPosition)) == null) {
            return;
        }
        int i = this.visibleSectionNumber;
        boolean z = i != -1;
        if (i != journeyItem.getSectionNumber()) {
            this.visibleSectionNumber = journeyItem.getSectionNumber();
            this.presenter.presentSectionDataOld(journeyItem.getSectionNumber(), journeyItem.getSectionName(), z);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x002c  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0039  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0041  */
    @Override // com.lolaspeak.lolaspeak.modules.journey.interactor.JourneyInteractorInput
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void requestScrollToCurrentItem(int r7) {
        /*
            r6 = this;
            int r0 = r6.highlightedIndex
            r1 = 1
            int r0 = r0 - r1
            java.util.List<com.lolaspeak.lolaspeak.modules.journey.model.JourneyItem> r2 = r6.journeyItems
            java.lang.Object r0 = kotlin.collections.CollectionsKt.getOrNull(r2, r0)
            com.lolaspeak.lolaspeak.modules.journey.model.JourneyItem r0 = (com.lolaspeak.lolaspeak.modules.journey.model.JourneyItem) r0
            r2 = 0
            if (r0 == 0) goto L14
            com.lolaspeak.lolaspeak.modules.journey.model.JourneyItemType r3 = r0.getType()
            goto L15
        L14:
            r3 = r2
        L15:
            com.lolaspeak.lolaspeak.modules.journey.model.JourneyItemType r4 = com.lolaspeak.lolaspeak.modules.journey.model.JourneyItemType.UNIT
            r5 = 0
            if (r3 == r4) goto L27
            if (r0 == 0) goto L20
            com.lolaspeak.lolaspeak.modules.journey.model.JourneyItemType r2 = r0.getType()
        L20:
            com.lolaspeak.lolaspeak.modules.journey.model.JourneyItemType r0 = com.lolaspeak.lolaspeak.modules.journey.model.JourneyItemType.UNIT_NEW
            if (r2 != r0) goto L25
            goto L27
        L25:
            r0 = r5
            goto L28
        L27:
            r0 = r1
        L28:
            int r2 = r6.highlightedIndex
            if (r0 == 0) goto L2d
            int r2 = r2 - r1
        L2d:
            float r1 = (float) r2
            float r3 = (float) r7
            float r1 = r1 - r3
            float r1 = java.lang.Math.signum(r1)
            int r1 = (int) r1
            boolean r3 = r6.isFirstScroll
            if (r3 == 0) goto L41
            r6.isFirstScroll = r5
            com.lolaspeak.lolaspeak.modules.journey.presenter.JourneyPresenterInput r6 = r6.presenter
            r6.presentInstantScrollToPosition(r2, r0)
            return
        L41:
            int r7 = r2 - r7
            int r7 = java.lang.Math.abs(r7)
            r3 = 20
            if (r7 >= r3) goto L51
            com.lolaspeak.lolaspeak.modules.journey.presenter.JourneyPresenterInput r6 = r6.presenter
            r6.presentSmoothScrollToPosition(r2, r0)
            return
        L51:
            com.lolaspeak.lolaspeak.modules.journey.presenter.JourneyPresenterInput r7 = r6.presenter
            int r1 = r1 * r3
            int r1 = r2 - r1
            r7.presentInstantScrollToPosition(r1, r0)
            com.lolaspeak.lolaspeak.modules.journey.presenter.JourneyPresenterInput r6 = r6.presenter
            r6.presentSmoothScrollToPosition(r2, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.modules.journey.interactor.JourneyInteractor.requestScrollToCurrentItem(int):void");
    }

    @Override // com.lolaspeak.lolaspeak.modules.journey.interactor.JourneyInteractorInput
    public void requestJourneySettingsActivity() {
        this.presenter.presentJourneySettingsActivity();
    }

    @Override // com.lolaspeak.lolaspeak.modules.journey.interactor.JourneyInteractorInput
    public void openJourneyItem(JourneyItem item) {
        Intrinsics.checkNotNullParameter(item, "item");
        if (item.getState() == JourneyItemState.CURRENT || item.getState() == JourneyItemState.COMPLETED) {
            switch (WhenMappings.$EnumSwitchMapping$0[item.getType().ordinal()]) {
                case 1:
                case 2:
                    openWords(item);
                    break;
                case 3:
                    openEpisode(item);
                    break;
                case 4:
                    openEpisodeTips(item);
                    break;
                case 5:
                    openPronunciation(item);
                    break;
                case 6:
                    openWatchVideo(item);
                    break;
                case 7:
                case 8:
                case 9:
                    openChatPractice(item);
                    break;
            }
        }
        if (item.getState() == JourneyItemState.LOCKED || item.getState() == JourneyItemState.COMPLETED_LOCKED) {
            this.presenter.presentPaywall(Source.JOURNEY);
        } else if (item.getState() == JourneyItemState.FUTURE) {
            this.presenter.presentFutureJourneyContentHint();
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.journey.interactor.JourneyInteractorInput
    public void requestPaywall(Source source) {
        Intrinsics.checkNotNullParameter(source, "source");
        this.presenter.presentPaywall(source);
    }

    private final void openWords(JourneyItem journeyItem) {
        String str;
        this.lastOpenedJourneyItem = journeyItem;
        if (journeyItem.getStarted()) {
            JourneyPresenterInput journeyPresenterInput = this.presenter;
            int id = journeyItem.getId();
            if (journeyItem.getType() == JourneyItemType.WORDS) {
                str = JourneyWordsProgressRequest.TYPE_WORDS;
            } else {
                str = JourneyWordsProgressRequest.TYPE_WORDS_IN_PROGRESS;
            }
            journeyPresenterInput.presentWordsPractice(id, str);
            return;
        }
        this.presenter.presentWordsToLearn(journeyItem.getId());
    }

    private final void openEpisode(JourneyItem journeyItem) {
        this.lastEpisodeId = Integer.valueOf(journeyItem.getId());
        this.lastCourseId = journeyItem.getCourseId();
        this.lastOpenedJourneyItem = journeyItem;
        JourneyFlowData journeyFlowData = this.journeyFlowData;
        this.presenter.presentEpisode(journeyItem.getId(), (journeyFlowData != null ? journeyFlowData.getCurrentFlow() : null) != JourneyFlowType.V3 ? Integer.valueOf(journeyItem.getUnitId()) : null, journeyItem.isLoscarMode(), journeyItem.getUseReadAndSpeakMode(), journeyItem.getImproveEpisodesPronunciation());
    }

    private final void openEpisodeTips(JourneyItem journeyItem) {
        this.lastOpenedJourneyItem = journeyItem;
        JourneyFlowData journeyFlowData = this.journeyFlowData;
        BuildersKt.launch(this, Dispatchers.getIO(), null, new JourneyInteractor$openEpisodeTips$1(this, journeyItem, (journeyFlowData != null ? journeyFlowData.getCurrentFlow() : null) == JourneyFlowType.V3 ? null : Integer.valueOf(journeyItem.getUnitId()), null), 2, null);
    }

    private final void openPronunciation(JourneyItem journeyItem) {
        this.lastOpenedJourneyItem = journeyItem;
        JourneyFlowData journeyFlowData = this.journeyFlowData;
        this.presenter.presentPronunciation(journeyItem.getId(), (journeyFlowData != null ? journeyFlowData.getCurrentFlow() : null) != JourneyFlowType.V3 ? Integer.valueOf(journeyItem.getUnitId()) : null);
    }

    private final void openWatchVideo(JourneyItem journeyItem) {
        this.lastOpenedJourneyItem = journeyItem;
        JourneyFlowData journeyFlowData = this.journeyFlowData;
        BuildersKt.launch(this, Dispatchers.getIO(), null, new JourneyInteractor$openWatchVideo$1(this, journeyItem, (journeyFlowData != null ? journeyFlowData.getCurrentFlow() : null) == JourneyFlowType.V3 ? null : Integer.valueOf(journeyItem.getUnitId()), null), 2, null);
    }

    private final void openChatPractice(JourneyItem journeyItem) {
        String englishLevel;
        this.lastOpenedJourneyItem = journeyItem;
        if (journeyItem.isGuidedSpeaking()) {
            englishLevel = ChatDifficulty.GUIDED_SPEAKING.toString();
        } else {
            englishLevel = journeyItem.getEnglishLevel();
        }
        this.presenter.presentChatPractice(journeyItem.getId(), englishLevel, journeyItem.getType() == JourneyItemType.FREE_SPEAKING);
    }
}
