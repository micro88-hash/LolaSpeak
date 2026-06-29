package com.lolaspeak.lolaspeak.modules.onboarding.interactor;

import android.net.Uri;
import android.util.Log;
import com.arthenica.ffmpegkit.FFmpegKit;
import com.arthenica.ffmpegkit.FFmpegSession;
import com.arthenica.ffmpegkit.FFmpegSessionCompleteCallback;
import com.lolaspeak.lolaspeak.extensions.StringExtKt;
import com.lolaspeak.lolaspeak.modules.onboarding.model.Onboarding;
import com.lolaspeak.lolaspeak.modules.onboarding.model.OnboardingEpisodeItem;
import com.lolaspeak.lolaspeak.modules.onboarding.model.OnboardingSegmentItem;
import com.lolaspeak.lolaspeak.modules.onboarding.presenter.OnboardingPresenterInput;
import com.lolaspeak.lolaspeak.modules.practice.model.PracticeState;
import com.lolaspeak.lolaspeak.modules.practice.services.SubtitlesService;
import com.lolaspeak.lolaspeak.networking.model.practice.WordIndex;
import com.lolaspeak.lolaspeak.services.analytics.internal.InternalAnalyticsInput;
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.MixpanelAnalyticsInput;
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.model.PermissionsResult;
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.model.PermissionsType;
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.model.Source;
import com.lolaspeak.lolaspeak.services.localstorage.LocalStorageInput;
import com.lolaspeak.lolaspeak.services.recognizer.RecognizerInput;
import com.lolaspeak.lolaspeak.services.user.User;
import com.lolaspeak.lolaspeak.services.user.UserInput;
import io.sentry.Sentry;
import io.sentry.SentryBaseEvent;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.ListIterator;
import java.util.Set;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;

/* compiled from: OnboardingInteractor.kt */
@Metadata(d1 = {"\u0000~\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 Q2\u00020\u00012\u00020\u0002:\u0001QBS\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\u0006\u0010\r\u001a\u00020\u000e\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u000e¢\u0006\u0004\b\u0012\u0010\u0013J\b\u0010+\u001a\u00020,H\u0016J\u0018\u0010-\u001a\u00020,2\u0006\u0010.\u001a\u00020\u001a2\u0006\u0010/\u001a\u00020\u001aH\u0016J\b\u00100\u001a\u00020,H\u0016J\b\u00101\u001a\u00020,H\u0016J\b\u00102\u001a\u00020,H\u0016J\b\u00103\u001a\u00020,H\u0016J\b\u00104\u001a\u00020,H\u0016J\b\u00105\u001a\u00020,H\u0016J\b\u00106\u001a\u00020,H\u0016J\b\u00107\u001a\u00020,H\u0016J\b\u00108\u001a\u00020,H\u0016J\b\u00109\u001a\u00020,H\u0016J\b\u0010:\u001a\u00020,H\u0016J\b\u0010;\u001a\u00020,H\u0016J\u0010\u0010<\u001a\u00020,2\u0006\u0010=\u001a\u00020>H\u0016J\u0010\u0010?\u001a\u00020,2\u0006\u0010.\u001a\u00020\u001aH\u0002J\b\u0010@\u001a\u00020,H\u0002J\u0010\u0010A\u001a\u00020\u001a2\u0006\u0010.\u001a\u00020\u001aH\u0002J\u0018\u0010B\u001a\u00020,2\u0006\u0010.\u001a\u00020\u001a2\u0006\u0010C\u001a\u00020\u001aH\u0002J\b\u0010D\u001a\u00020,H\u0002J\b\u0010H\u001a\u00020,H\u0002J\b\u0010I\u001a\u00020!H\u0002J\b\u0010J\u001a\u00020,H\u0002J\b\u0010K\u001a\u00020,H\u0002J\b\u0010L\u001a\u00020,H\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u000f\u001a\u0004\u0018\u00010\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0010\u001a\u0004\u0018\u00010\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0015X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0017X\u0082\u0004¢\u0006\u0002\n\u0000R*\u0010\u0018\u001a\u001e\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\u000e0\u0019j\u000e\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\u000e`\u001bX\u0082\u0004¢\u0006\u0002\n\u0000R*\u0010\u001c\u001a\u001e\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\u000e0\u0019j\u000e\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\u000e`\u001bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\u001aX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\u001fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010 \u001a\u00020!X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\"\u001a\u00020!X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010#\u001a\u00020$X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010%\u001a\u00020!X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010&\u001a\u00020!X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010'\u001a\u00020!X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010(\u001a\u00020\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010)\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010*\u001a\u00020!X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010E\u001a\u00020\u001a8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bF\u0010GR\u0012\u0010M\u001a\u00020NX\u0096\u0005¢\u0006\u0006\u001a\u0004\bO\u0010P¨\u0006R"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/onboarding/interactor/OnboardingInteractor;", "Lcom/lolaspeak/lolaspeak/modules/onboarding/interactor/OnboardingInteractorInput;", "Lkotlinx/coroutines/CoroutineScope;", "presenter", "Lcom/lolaspeak/lolaspeak/modules/onboarding/presenter/OnboardingPresenterInput;", "recognizer", "Lcom/lolaspeak/lolaspeak/services/recognizer/RecognizerInput;", "internalAnalytics", "Lcom/lolaspeak/lolaspeak/services/analytics/internal/InternalAnalyticsInput;", "mixpanelAnalytics", "Lcom/lolaspeak/lolaspeak/services/analytics/mixpanel/MixpanelAnalyticsInput;", "localStorage", "Lcom/lolaspeak/lolaspeak/services/localstorage/LocalStorageInput;", "externalDir", "", "onboardingIntroStr", "onboardingReviewStr", "onboardingReviewFilePath", "<init>", "(Lcom/lolaspeak/lolaspeak/modules/onboarding/presenter/OnboardingPresenterInput;Lcom/lolaspeak/lolaspeak/services/recognizer/RecognizerInput;Lcom/lolaspeak/lolaspeak/services/analytics/internal/InternalAnalyticsInput;Lcom/lolaspeak/lolaspeak/services/analytics/mixpanel/MixpanelAnalyticsInput;Lcom/lolaspeak/lolaspeak/services/localstorage/LocalStorageInput;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "onboardingState", "Lcom/lolaspeak/lolaspeak/modules/onboarding/model/Onboarding;", "subtitlesService", "Lcom/lolaspeak/lolaspeak/modules/practice/services/SubtitlesService;", "recognizedPhrases", "Ljava/util/HashMap;", "", "Lkotlin/collections/HashMap;", "recordedFiles", "currentIndex", "currentPracticeState", "Lcom/lolaspeak/lolaspeak/modules/practice/model/PracticeState;", "wasRewind", "", "seeking", "user", "Lcom/lolaspeak/lolaspeak/services/user/UserInput;", "reviewPreparingStarted", "waitingForPrepareReview", "wasNotRecognized", "exe", "outputFileName", "reviewPreparingComplete", "initialize", "", "setVideoProgress", "milliseconds", "duration", "requestPause", "requestPlay", "destroyServices", "setActivityPaused", "setActivityResume", "setActivityStop", "requestRecognition", "requestRewindSegmentToStart", "requestClose", "setVideoCompleted", "notifySeekingCompleted", "requestRewindForward", "trackMicrophonePermissionsResult", "permissionsResult", "Lcom/lolaspeak/lolaspeak/services/analytics/mixpanel/model/PermissionsResult;", "seekVideoTo", "setRecognizerListener", "findSegmentIndex", "setCurrentSegmentProgress", "index", "setEmptySegment", "currentSegmentStartTime", "getCurrentSegmentStartTime", "()I", "startReviewPreparing", "currentSegmentIsInteractive", "congratulate", "applySegmentModifiers", "checkPressToSpeakTooltip", "coroutineContext", "Lkotlin/coroutines/CoroutineContext;", "getCoroutineContext", "()Lkotlin/coroutines/CoroutineContext;", "Companion", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class OnboardingInteractor implements OnboardingInteractorInput, CoroutineScope {
    private static final String PERMISSIONS_WIZARD_ID = "permissions";
    private static final String PREPARE_REVIEW_WIZARD_ID = "prepare_review";
    private static final String START_PRACTICE_WIZARD_ID = "start_practice";
    private static final int TIME_TO_SEEK = 38000;
    private final /* synthetic */ CoroutineScope $$delegate_0;
    private int currentIndex;
    private PracticeState currentPracticeState;
    private String exe;
    private final InternalAnalyticsInput internalAnalytics;
    private final LocalStorageInput localStorage;
    private final MixpanelAnalyticsInput mixpanelAnalytics;
    private final String onboardingIntroStr;
    private final String onboardingReviewFilePath;
    private final String onboardingReviewStr;
    private Onboarding onboardingState;
    private final String outputFileName;
    private final OnboardingPresenterInput presenter;
    private final HashMap<Integer, String> recognizedPhrases;
    private final RecognizerInput recognizer;
    private final HashMap<Integer, String> recordedFiles;
    private boolean reviewPreparingComplete;
    private boolean reviewPreparingStarted;
    private boolean seeking;
    private final SubtitlesService subtitlesService;
    private final UserInput user;
    private boolean waitingForPrepareReview;
    private boolean wasNotRecognized;
    private boolean wasRewind;

    /* compiled from: OnboardingInteractor.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;

        static {
            int[] iArr = new int[PracticeState.values().length];
            try {
                iArr[PracticeState.PLAYING.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[PracticeState.RECOGNITION.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[PracticeState.WAITING_FOR_RECOGNITION.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[PracticeState.PAUSED.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[Onboarding.values().length];
            try {
                iArr2[Onboarding.INTRO.ordinal()] = 1;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr2[Onboarding.REVIEW.ordinal()] = 2;
            } catch (NoSuchFieldError unused6) {
            }
            $EnumSwitchMapping$1 = iArr2;
        }
    }

    @Override // kotlinx.coroutines.CoroutineScope
    public CoroutineContext getCoroutineContext() {
        return this.$$delegate_0.getCoroutineContext();
    }

    @Override // com.lolaspeak.lolaspeak.modules.onboarding.interactor.OnboardingInteractorInput
    public void setActivityResume() {
    }

    public OnboardingInteractor(OnboardingPresenterInput presenter, RecognizerInput recognizer, InternalAnalyticsInput internalAnalytics, MixpanelAnalyticsInput mixpanelAnalytics, LocalStorageInput localStorage, String externalDir, String str, String str2, String onboardingReviewFilePath) {
        Intrinsics.checkNotNullParameter(presenter, "presenter");
        Intrinsics.checkNotNullParameter(recognizer, "recognizer");
        Intrinsics.checkNotNullParameter(internalAnalytics, "internalAnalytics");
        Intrinsics.checkNotNullParameter(mixpanelAnalytics, "mixpanelAnalytics");
        Intrinsics.checkNotNullParameter(localStorage, "localStorage");
        Intrinsics.checkNotNullParameter(externalDir, "externalDir");
        Intrinsics.checkNotNullParameter(onboardingReviewFilePath, "onboardingReviewFilePath");
        this.$$delegate_0 = CoroutineScopeKt.MainScope();
        this.presenter = presenter;
        this.recognizer = recognizer;
        this.internalAnalytics = internalAnalytics;
        this.mixpanelAnalytics = mixpanelAnalytics;
        this.localStorage = localStorage;
        this.onboardingIntroStr = str;
        this.onboardingReviewStr = str2;
        this.onboardingReviewFilePath = onboardingReviewFilePath;
        this.onboardingState = Onboarding.INTRO;
        this.subtitlesService = new SubtitlesService(localStorage.getCurrentLanguage(), new SubtitlesService.Callback() { // from class: com.lolaspeak.lolaspeak.modules.onboarding.interactor.OnboardingInteractor$$ExternalSyntheticLambda0
            @Override // com.lolaspeak.lolaspeak.modules.practice.services.SubtitlesService.Callback
            public final void onVisibleSubtitlesUpdate(SubtitlesService.Subtitles subtitles) {
                OnboardingInteractor.subtitlesService$lambda$0(OnboardingInteractor.this, subtitles);
            }
        });
        this.recognizedPhrases = new HashMap<>();
        this.recordedFiles = new HashMap<>();
        this.currentIndex = -1;
        this.currentPracticeState = PracticeState.PLAYING;
        this.user = new User();
        this.exe = "";
        this.outputFileName = externalDir + System.currentTimeMillis() + "output.mp4";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void subtitlesService$lambda$0(OnboardingInteractor onboardingInteractor, SubtitlesService.Subtitles subtitles) {
        Intrinsics.checkNotNullParameter(subtitles, "subtitles");
        onboardingInteractor.presenter.presentSubtitles(subtitles);
    }

    @Override // com.lolaspeak.lolaspeak.modules.onboarding.interactor.OnboardingInteractorInput
    public void initialize() {
        String str;
        this.mixpanelAnalytics.ONBOARDING_STARTED();
        this.subtitlesService.setActorSubtitlesEnabledSetting(true);
        setRecognizerListener();
        this.localStorage.setOnboardingVideoCompleted(false);
        String str2 = this.onboardingIntroStr;
        if (str2 != null && str2.length() != 0 && (str = this.onboardingReviewStr) != null && str.length() != 0) {
            BuildersKt.launch(this, Dispatchers.getDefault(), null, new OnboardingInteractor$initialize$1(this, null), 2, null);
        } else {
            requestClose();
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.onboarding.interactor.OnboardingInteractorInput
    public void setVideoProgress(int milliseconds, int duration) {
        this.presenter.presentCurrentProgress((int) Math.ceil(((this.onboardingState.getTimeOffset() + milliseconds) * 1000) / this.onboardingState.fullDuration()));
        if (milliseconds >= TIME_TO_SEEK) {
            this.presenter.hideRewindForwardButton();
        }
        int findSegmentIndex = findSegmentIndex(milliseconds);
        setCurrentSegmentProgress(milliseconds, findSegmentIndex);
        if (findSegmentIndex < 0) {
            setEmptySegment();
            return;
        }
        if (findSegmentIndex != this.currentIndex && currentSegmentIsInteractive() && this.wasNotRecognized) {
            requestRewindSegmentToStart();
        } else if (findSegmentIndex != this.currentIndex || this.wasRewind) {
            this.wasRewind = false;
            this.currentIndex = findSegmentIndex;
            applySegmentModifiers();
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.onboarding.interactor.OnboardingInteractorInput
    public void requestPause() {
        PracticeState practiceState;
        int i = WhenMappings.$EnumSwitchMapping$0[this.currentPracticeState.ordinal()];
        if (i == 1) {
            practiceState = PracticeState.PAUSED;
        } else if (i != 2) {
            return;
        } else {
            practiceState = PracticeState.WAITING_FOR_RECOGNITION;
        }
        this.currentPracticeState = practiceState;
        this.recognizer.stop();
        this.presenter.presentCurrentState(this.currentPracticeState);
        seekVideoTo(getCurrentSegmentStartTime());
    }

    @Override // com.lolaspeak.lolaspeak.modules.onboarding.interactor.OnboardingInteractorInput
    public void requestPlay() {
        if (this.currentPracticeState != PracticeState.WAITING_FOR_RECOGNITION) {
            PracticeState practiceState = PracticeState.PLAYING;
            this.currentPracticeState = practiceState;
            this.presenter.presentCurrentState(practiceState);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.onboarding.interactor.OnboardingInteractorInput
    public void destroyServices() {
        this.recognizer.destroy();
    }

    @Override // com.lolaspeak.lolaspeak.modules.onboarding.interactor.OnboardingInteractorInput
    public void setActivityPaused() {
        requestPause();
    }

    @Override // com.lolaspeak.lolaspeak.modules.onboarding.interactor.OnboardingInteractorInput
    public void setActivityStop() {
        destroyServices();
    }

    @Override // com.lolaspeak.lolaspeak.modules.onboarding.interactor.OnboardingInteractorInput
    public void requestRecognition() {
        int i = this.currentIndex;
        if (i < 0) {
            return;
        }
        this.recognizedPhrases.remove(Integer.valueOf(i));
        this.presenter.presentRecognitionPhrase(new ArrayList());
        List<OnboardingSegmentItem> timeline = this.onboardingState.getData().timeline;
        Intrinsics.checkNotNullExpressionValue(timeline, "timeline");
        OnboardingSegmentItem onboardingSegmentItem = (OnboardingSegmentItem) CollectionsKt.getOrNull(timeline, this.currentIndex);
        if (onboardingSegmentItem == null) {
            setEmptySegment();
            return;
        }
        this.currentPracticeState = PracticeState.RECOGNITION;
        RecognizerInput recognizerInput = this.recognizer;
        String str = onboardingSegmentItem.id + "-" + this.currentIndex;
        int i2 = this.currentIndex;
        String subtitlesSource = onboardingSegmentItem.subtitlesSource;
        Intrinsics.checkNotNullExpressionValue(subtitlesSource, "subtitlesSource");
        recognizerInput.start(str, i2, false, subtitlesSource);
        this.presenter.presentCurrentState(this.currentPracticeState);
        this.presenter.presentPressToSpeakTooltip(false);
    }

    @Override // com.lolaspeak.lolaspeak.modules.onboarding.interactor.OnboardingInteractorInput
    public void requestRewindSegmentToStart() {
        OnboardingSegmentItem onboardingSegmentItem;
        if (this.currentPracticeState == PracticeState.PAUSED || this.currentPracticeState == PracticeState.WAITING_FOR_RECOGNITION) {
            return;
        }
        int i = (this.currentIndex < 0 || (onboardingSegmentItem = this.onboardingState.getData().timeline.get(this.currentIndex)) == null) ? 0 : onboardingSegmentItem.startMilliseconds;
        this.recognizer.stop();
        this.wasRewind = true;
        this.seeking = true;
        this.currentPracticeState = PracticeState.PLAYING;
        seekVideoTo(i);
        this.presenter.presentCurrentState(this.currentPracticeState);
        this.recognizedPhrases.remove(Integer.valueOf(this.currentIndex));
        this.presenter.presentRecognitionPhrase(new ArrayList());
    }

    @Override // com.lolaspeak.lolaspeak.modules.onboarding.interactor.OnboardingInteractorInput
    public void requestClose() {
        this.recognizer.stop();
        this.presenter.stop();
        this.presenter.presentFirstLaunchScreen();
    }

    @Override // com.lolaspeak.lolaspeak.modules.onboarding.interactor.OnboardingInteractorInput
    public void setVideoCompleted() {
        this.recognizer.stop();
        int i = WhenMappings.$EnumSwitchMapping$1[this.onboardingState.ordinal()];
        if (i != 1) {
            if (i != 2) {
                throw new NoWhenBranchMatchedException();
            }
            this.localStorage.setOnboardingVideoCompleted(true);
            requestClose();
            this.mixpanelAnalytics.ONBOARDING_COMPLETED();
            BuildersKt.launch(this, Dispatchers.getIO(), null, new OnboardingInteractor$setVideoCompleted$1(this, null), 2, null);
            return;
        }
        if (this.reviewPreparingComplete) {
            this.onboardingState = Onboarding.REVIEW;
            this.presenter.presentVideo(Uri.parse(this.outputFileName));
            this.presenter.toggleWatchingReviewLabel(true);
            return;
        }
        this.waitingForPrepareReview = true;
    }

    @Override // com.lolaspeak.lolaspeak.modules.onboarding.interactor.OnboardingInteractorInput
    public void notifySeekingCompleted() {
        this.seeking = false;
    }

    @Override // com.lolaspeak.lolaspeak.modules.onboarding.interactor.OnboardingInteractorInput
    public void requestRewindForward() {
        this.presenter.seekVideoTo(TIME_TO_SEEK);
        this.presenter.hideRewindForwardButton();
        this.mixpanelAnalytics.ONBOARDING_SEEK();
    }

    @Override // com.lolaspeak.lolaspeak.modules.onboarding.interactor.OnboardingInteractorInput
    public void trackMicrophonePermissionsResult(PermissionsResult permissionsResult) {
        Intrinsics.checkNotNullParameter(permissionsResult, "permissionsResult");
        this.mixpanelAnalytics.APPLICATION_PERMISSIONS(Source.ONBOARDING, PermissionsType.MICROPHONE, permissionsResult);
    }

    private final void seekVideoTo(int milliseconds) {
        this.presenter.seekVideoTo(milliseconds);
    }

    private final void setRecognizerListener() {
        this.recognizer.setListener(new RecognizerInput.Callback() { // from class: com.lolaspeak.lolaspeak.modules.onboarding.interactor.OnboardingInteractor$setRecognizerListener$1
            @Override // com.lolaspeak.lolaspeak.services.recognizer.RecognizerInput.Callback
            public void onFinalResult(int index, String hypothesis) {
                Intrinsics.checkNotNullParameter(hypothesis, "hypothesis");
            }

            @Override // com.lolaspeak.lolaspeak.services.recognizer.RecognizerInput.Callback
            public void onUserSpeechAmplitude(int amplitude) {
            }

            @Override // com.lolaspeak.lolaspeak.services.recognizer.RecognizerInput.Callback
            public void onRecognized(int index, String hypothesis) {
                Onboarding onboarding;
                Onboarding onboarding2;
                HashMap hashMap;
                int i;
                OnboardingPresenterInput onboardingPresenterInput;
                Onboarding onboarding3;
                List emptyList;
                Intrinsics.checkNotNullParameter(hypothesis, "hypothesis");
                if (index >= 0) {
                    onboarding = OnboardingInteractor.this.onboardingState;
                    if (index < onboarding.getData().timeline.size()) {
                        onboarding2 = OnboardingInteractor.this.onboardingState;
                        OnboardingSegmentItem onboardingSegmentItem = onboarding2.getData().timeline.get(index);
                        hashMap = OnboardingInteractor.this.recognizedPhrases;
                        hashMap.put(Integer.valueOf(index), hypothesis);
                        i = OnboardingInteractor.this.currentIndex;
                        if (i == index) {
                            String subtitlesSource = onboardingSegmentItem.subtitlesSource;
                            Intrinsics.checkNotNullExpressionValue(subtitlesSource, "subtitlesSource");
                            List<WordIndex> recognizedWordsIndices$default = StringExtKt.getRecognizedWordsIndices$default(subtitlesSource, hypothesis, null, 2, null);
                            onboardingPresenterInput = OnboardingInteractor.this.presenter;
                            onboardingPresenterInput.presentRecognitionPhrase(recognizedWordsIndices$default);
                            onboarding3 = OnboardingInteractor.this.onboardingState;
                            if (onboarding3 == Onboarding.INTRO) {
                                int size = recognizedWordsIndices$default.size();
                                String subtitlesSource2 = onboardingSegmentItem.subtitlesSource;
                                Intrinsics.checkNotNullExpressionValue(subtitlesSource2, "subtitlesSource");
                                List<String> split = new Regex(" ").split(subtitlesSource2, 0);
                                if (!split.isEmpty()) {
                                    ListIterator<String> listIterator = split.listIterator(split.size());
                                    while (listIterator.hasPrevious()) {
                                        if (listIterator.previous().length() != 0) {
                                            emptyList = CollectionsKt.take(split, listIterator.nextIndex() + 1);
                                            break;
                                        }
                                    }
                                }
                                emptyList = CollectionsKt.emptyList();
                                if (size == emptyList.toArray(new String[0]).length) {
                                    OnboardingInteractor.this.congratulate();
                                }
                            }
                        }
                    }
                }
                if (hypothesis.length() > 0) {
                    OnboardingInteractor.this.wasNotRecognized = false;
                }
            }

            @Override // com.lolaspeak.lolaspeak.services.recognizer.RecognizerInput.Callback
            public void onFileRecorded(int index, String filepath) {
                HashMap hashMap;
                Intrinsics.checkNotNullParameter(filepath, "filepath");
                hashMap = OnboardingInteractor.this.recordedFiles;
                hashMap.put(Integer.valueOf(index), filepath);
            }

            @Override // com.lolaspeak.lolaspeak.services.recognizer.RecognizerInput.Callback
            public void onError(String error) {
                Intrinsics.checkNotNullParameter(error, "error");
                Log.d("OnboardingError", error);
            }

            @Override // com.lolaspeak.lolaspeak.services.recognizer.RecognizerInput.Callback
            public void onUserIsSpeaking(boolean isSpeaking) {
                OnboardingPresenterInput onboardingPresenterInput;
                onboardingPresenterInput = OnboardingInteractor.this.presenter;
                onboardingPresenterInput.presentSpeakAnimation(isSpeaking);
            }

            @Override // com.lolaspeak.lolaspeak.services.recognizer.RecognizerInput.Callback
            public void onRecognitionStart() {
                OnboardingInteractor.this.wasNotRecognized = true;
            }
        });
    }

    private final int findSegmentIndex(int milliseconds) {
        List<OnboardingSegmentItem> list = this.onboardingState.getData().timeline;
        int size = list.size();
        for (int i = 0; i < size; i++) {
            OnboardingSegmentItem onboardingSegmentItem = list.get(i);
            try {
                if (onboardingSegmentItem.startMilliseconds <= milliseconds && onboardingSegmentItem.endMilliseconds >= milliseconds) {
                    return i;
                }
            } catch (IllegalArgumentException e) {
                Sentry.captureMessage("Illegal argument on onboarding. " + e.getMessage());
                requestClose();
            }
        }
        return -1;
    }

    private final void setCurrentSegmentProgress(int milliseconds, int index) {
        OnboardingSegmentItem onboardingSegmentItem;
        if (index >= 0 && (onboardingSegmentItem = this.onboardingState.getData().timeline.get(index)) != null && onboardingSegmentItem.recognition) {
            this.presenter.presentSegmentProgress(((milliseconds - onboardingSegmentItem.startMilliseconds) / (onboardingSegmentItem.endMilliseconds - onboardingSegmentItem.startMilliseconds)) * 100);
        }
    }

    private final void setEmptySegment() {
        this.subtitlesService.setSubtitles(new SubtitlesService.Subtitles("", "", false, "", new ArrayList()));
        PracticeState practiceState = PracticeState.PLAYING;
        this.currentPracticeState = practiceState;
        this.presenter.presentCurrentState(practiceState);
        this.recognizer.stop();
    }

    private final int getCurrentSegmentStartTime() {
        OnboardingSegmentItem onboardingSegmentItem;
        if (this.currentIndex >= 0 && (onboardingSegmentItem = this.onboardingState.getData().timeline.get(this.currentIndex)) != null) {
            return onboardingSegmentItem.startMilliseconds;
        }
        return 0;
    }

    private final void startReviewPreparing() {
        this.reviewPreparingStarted = true;
        if (this.recordedFiles.isEmpty()) {
            this.exe = "-y -i " + this.onboardingReviewFilePath + " -c copy " + this.outputFileName;
        } else {
            int phrasesOffset = Onboarding.INTRO.getData().getPhrasesOffset(START_PRACTICE_WIZARD_ID);
            OnboardingEpisodeItem data = Onboarding.REVIEW.getData();
            Collection<String> values = this.recordedFiles.values();
            Intrinsics.checkNotNullExpressionValue(values, "<get-values>(...)");
            Object first = CollectionsKt.first(values);
            Intrinsics.checkNotNullExpressionValue(first, "first(...)");
            Set<Integer> keySet = this.recordedFiles.keySet();
            Intrinsics.checkNotNullExpressionValue(keySet, "<get-keys>(...)");
            Intrinsics.checkNotNullExpressionValue(CollectionsKt.first(keySet), "first(...)");
            double d = data.timeline.get(((Number) r5).intValue() - phrasesOffset).startMilliseconds / 1000.0d;
            this.exe = "-y -i " + this.onboardingReviewFilePath + " -i " + ((String) first) + " -filter_complex \"anullsrc=channel_layout=stereo:sample_rate=48000:duration=" + d + "[silence];[silence][1:a]concat=n=2:v=0:a=1[delayed];[0:a][delayed]amix=inputs=2:duration=first[a]\" -map 0:v -map [a] -c:v copy -f mp4 -async 1 " + this.outputFileName;
        }
        FFmpegKit.executeAsync(this.exe, new FFmpegSessionCompleteCallback() { // from class: com.lolaspeak.lolaspeak.modules.onboarding.interactor.OnboardingInteractor$$ExternalSyntheticLambda1
            @Override // com.arthenica.ffmpegkit.FFmpegSessionCompleteCallback
            public final void apply(FFmpegSession fFmpegSession) {
                OnboardingInteractor.startReviewPreparing$lambda$0(OnboardingInteractor.this, fFmpegSession);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void startReviewPreparing$lambda$0(OnboardingInteractor onboardingInteractor, FFmpegSession fFmpegSession) {
        if (onboardingInteractor.waitingForPrepareReview) {
            onboardingInteractor.onboardingState = Onboarding.REVIEW;
            BuildersKt.launch(onboardingInteractor, Dispatchers.getMain(), null, new OnboardingInteractor$startReviewPreparing$1$1(onboardingInteractor, null), 2, null);
        }
        onboardingInteractor.reviewPreparingComplete = true;
    }

    private final boolean currentSegmentIsInteractive() {
        OnboardingSegmentItem onboardingSegmentItem;
        if (this.currentIndex < 0 || this.onboardingState.getData().timeline.size() <= this.currentIndex || (onboardingSegmentItem = this.onboardingState.getData().timeline.get(this.currentIndex)) == null) {
            return false;
        }
        return onboardingSegmentItem.recognition;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void congratulate() {
        this.recognizer.stop();
        this.presenter.congratulate();
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x012f  */
    /* JADX WARN: Removed duplicated region for block: B:43:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void applySegmentModifiers() {
        /*
            Method dump skipped, instructions count: 307
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.modules.onboarding.interactor.OnboardingInteractor.applySegmentModifiers():void");
    }

    private final void checkPressToSpeakTooltip() {
        if (this.localStorage.getOnboardingMicTooltipShown(this.user.getId())) {
            return;
        }
        this.localStorage.setOnboardingMicTooltipShown(this.user.getId(), true);
        this.presenter.presentPressToSpeakTooltip(true);
    }
}
