package com.lolaspeak.lolaspeak.modules.tips.interactor;

import com.danikula.videocache.HttpProxyCacheServer;
import com.lolaspeak.lolaspeak.extensions.StringExtKt;
import com.lolaspeak.lolaspeak.modules.favoritesadd.model.FavoritesWordsAddedSource;
import com.lolaspeak.lolaspeak.modules.feedback.model.IssueReportSource;
import com.lolaspeak.lolaspeak.modules.languages.helpers.UserLanguageHelper;
import com.lolaspeak.lolaspeak.modules.practice.model.PracticeState;
import com.lolaspeak.lolaspeak.modules.tips.model.TipsPlaybackSpeed;
import com.lolaspeak.lolaspeak.modules.tips.model.TipsSource;
import com.lolaspeak.lolaspeak.modules.tips.networking.TipsNetworkingInput;
import com.lolaspeak.lolaspeak.modules.tips.presenter.TipsPresenterInput;
import com.lolaspeak.lolaspeak.modules.words.model.WordsCollectionKind;
import com.lolaspeak.lolaspeak.networking.model.episodetips.TipsData;
import com.lolaspeak.lolaspeak.networking.model.episodetips.TipsNextVideo;
import com.lolaspeak.lolaspeak.networking.model.practice.SegmentData;
import com.lolaspeak.lolaspeak.networking.model.practice.WordIndex;
import com.lolaspeak.lolaspeak.networking.model.tips.TipData;
import com.lolaspeak.lolaspeak.notifications.ScheduledNotificationContentHelper;
import com.lolaspeak.lolaspeak.services.analytics.internal.InternalAnalyticsInput;
import com.lolaspeak.lolaspeak.services.analytics.internal_v2.InternalAnalyticsV2Input;
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.MixpanelAnalyticsInput;
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.model.Source;
import com.lolaspeak.lolaspeak.services.localstorage.LocalStorageInput;
import com.lolaspeak.lolaspeak.services.recognizer.RecognizerInput;
import com.lolaspeak.lolaspeak.services.user.User;
import com.lolaspeak.lolaspeak.services.user.UserInput;
import io.sentry.SentryBaseEvent;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;

/* compiled from: TipsInteractor.kt */
@Metadata(d1 = {"\u0000º\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010#\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b1\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 \u0081\u00012\u00020\u00012\u00020\u00022\u00020\u0003:\u0002\u0081\u0001B\u008b\u0001\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\u000f\u0012\u0006\u0010\u0010\u001a\u00020\u0011\u0012\u0006\u0010\u0012\u001a\u00020\u0013\u0012\u0006\u0010\u0014\u001a\u00020\u0015\u0012\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015\u0012\u0006\u0010\u0017\u001a\u00020\u0015\u0012\u0006\u0010\u0018\u001a\u00020\u0019\u0012\u0006\u0010\u001a\u001a\u00020\u001b\u0012\b\u0010\u001c\u001a\u0004\u0018\u00010\u001d\u0012\u0006\u0010\u001e\u001a\u00020\u001f\u0012\u0006\u0010 \u001a\u00020\u001f¢\u0006\u0004\b!\u0010\"J\b\u0010B\u001a\u00020CH\u0016J\b\u0010D\u001a\u00020CH\u0002J\b\u0010E\u001a\u00020CH\u0016J\b\u0010F\u001a\u00020CH\u0016J\b\u0010G\u001a\u00020CH\u0016J\b\u0010H\u001a\u00020CH\u0016J\b\u0010I\u001a\u00020CH\u0016J\u0018\u0010J\u001a\u00020C2\u0006\u0010K\u001a\u00020L2\u0006\u0010M\u001a\u00020\u0015H\u0016J\b\u0010N\u001a\u00020CH\u0016J\b\u0010O\u001a\u00020CH\u0016J\u0010\u0010P\u001a\u00020\u00152\u0006\u0010Q\u001a\u00020\u0015H\u0002J\u0010\u0010R\u001a\u00020C2\u0006\u0010S\u001a\u00020\u0015H\u0002J\u0010\u0010T\u001a\u00020C2\u0006\u0010U\u001a\u00020\u0015H\u0002J\u0010\u0010V\u001a\u00020C2\u0006\u0010(\u001a\u00020)H\u0002J\b\u0010W\u001a\u00020CH\u0002J\u0010\u0010X\u001a\u00020C2\u0006\u0010Y\u001a\u00020\u0015H\u0002J\b\u0010Z\u001a\u00020CH\u0016J\b\u0010[\u001a\u00020CH\u0016J\b\u0010\\\u001a\u00020CH\u0016J\b\u0010]\u001a\u00020CH\u0016J\b\u0010^\u001a\u00020CH\u0016J\b\u0010_\u001a\u00020CH\u0016J\b\u0010`\u001a\u00020CH\u0016J\u0018\u0010a\u001a\u00020C2\u0006\u00103\u001a\u00020\u00152\u0006\u0010b\u001a\u00020\u0015H\u0016J\b\u0010c\u001a\u00020CH\u0016J\b\u0010d\u001a\u00020CH\u0016J\u0010\u0010e\u001a\u00020C2\u0006\u0010f\u001a\u00020\u001fH\u0016J\u0010\u0010g\u001a\u00020C2\u0006\u0010f\u001a\u00020\u001fH\u0016J\u0010\u0010h\u001a\u00020C2\u0006\u0010i\u001a\u00020\u001fH\u0002J\b\u0010j\u001a\u00020CH\u0016J\b\u0010k\u001a\u00020CH\u0016J\u0010\u0010l\u001a\u00020C2\u0006\u0010m\u001a\u000209H\u0016J\b\u0010n\u001a\u00020CH\u0016J\b\u0010o\u001a\u00020CH\u0002J\u0018\u0010p\u001a\u00020C2\u0006\u0010q\u001a\u00020\u00152\u0006\u0010r\u001a\u000209H\u0016J\u0010\u0010s\u001a\u00020C2\u0006\u0010t\u001a\u00020\u001fH\u0016J\u0010\u0010u\u001a\u00020C2\u0006\u0010v\u001a\u000209H\u0016J\u0010\u0010w\u001a\u00020C2\u0006\u0010x\u001a\u00020\u0015H\u0016J\b\u0010y\u001a\u00020CH\u0016J\u0018\u0010z\u001a\u00020C2\u0006\u0010q\u001a\u00020\u00152\u0006\u0010r\u001a\u000209H\u0016J\u0018\u0010{\u001a\u00020C2\u0006\u0010q\u001a\u00020\u00152\u0006\u0010|\u001a\u000209H\u0016R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0015X\u0082\u0004¢\u0006\u0002\n\u0000R\u0012\u0010\u0016\u001a\u0004\u0018\u00010\u0015X\u0082\u0004¢\u0006\u0004\n\u0002\u0010#R\u000e\u0010\u0017\u001a\u00020\u0015X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0019X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u001bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u001c\u001a\u0004\u0018\u00010\u001dX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\u001fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010 \u001a\u00020\u001fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010$\u001a\u00020%X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010&\u001a\u00020\u0015X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010'\u001a\u00020\u0015X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010(\u001a\u00020)X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010*\u001a\u0004\u0018\u00010\u001dX\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010+\u001a\u0004\u0018\u00010,8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b-\u0010.R\u0016\u0010/\u001a\u0004\u0018\u0001008BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b1\u00102R\u000e\u00103\u001a\u00020\u0015X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00104\u001a\u00020\u001fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00105\u001a\u00020\u001fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0012\u00106\u001a\u0004\u0018\u00010\u0015X\u0082\u000e¢\u0006\u0004\n\u0002\u0010#R*\u00107\u001a\u001e\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020908j\u000e\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u000209`:X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010;\u001a\b\u0012\u0004\u0012\u00020\u00150<X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010=\u001a\u00020\u001fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010>\u001a\u00020?X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010@\u001a\u000209X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010A\u001a\u00020\u001fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0013\u0010}\u001a\u00020~X\u0096\u0005¢\u0006\u0007\u001a\u0005\b\u007f\u0010\u0080\u0001¨\u0006\u0082\u0001"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/tips/interactor/TipsInteractor;", "Lcom/lolaspeak/lolaspeak/modules/tips/interactor/TipsInteractorInput;", "Lkotlinx/coroutines/CoroutineScope;", "Lcom/lolaspeak/lolaspeak/services/recognizer/RecognizerInput$Callback;", "presenter", "Lcom/lolaspeak/lolaspeak/modules/tips/presenter/TipsPresenterInput;", "tipsNetworking", "Lcom/lolaspeak/lolaspeak/modules/tips/networking/TipsNetworkingInput;", "internalAnalytics", "Lcom/lolaspeak/lolaspeak/services/analytics/internal/InternalAnalyticsInput;", "internalAnalyticsV2", "Lcom/lolaspeak/lolaspeak/services/analytics/internal_v2/InternalAnalyticsV2Input;", "mixpanelAnalytics", "Lcom/lolaspeak/lolaspeak/services/analytics/mixpanel/MixpanelAnalyticsInput;", "localStorage", "Lcom/lolaspeak/lolaspeak/services/localstorage/LocalStorageInput;", "proxy", "Lcom/danikula/videocache/HttpProxyCacheServer;", "recognizer", "Lcom/lolaspeak/lolaspeak/services/recognizer/RecognizerInput;", "tipId", "", "unitId", "episodeId", "source", "Lcom/lolaspeak/lolaspeak/services/analytics/mixpanel/model/Source;", "tipsSource", "Lcom/lolaspeak/lolaspeak/modules/tips/model/TipsSource;", "intentTipsData", "Lcom/lolaspeak/lolaspeak/networking/model/episodetips/TipsData;", "showSettings", "", "showFavorites", "<init>", "(Lcom/lolaspeak/lolaspeak/modules/tips/presenter/TipsPresenterInput;Lcom/lolaspeak/lolaspeak/modules/tips/networking/TipsNetworkingInput;Lcom/lolaspeak/lolaspeak/services/analytics/internal/InternalAnalyticsInput;Lcom/lolaspeak/lolaspeak/services/analytics/internal_v2/InternalAnalyticsV2Input;Lcom/lolaspeak/lolaspeak/services/analytics/mixpanel/MixpanelAnalyticsInput;Lcom/lolaspeak/lolaspeak/services/localstorage/LocalStorageInput;Lcom/danikula/videocache/HttpProxyCacheServer;Lcom/lolaspeak/lolaspeak/services/recognizer/RecognizerInput;ILjava/lang/Integer;ILcom/lolaspeak/lolaspeak/services/analytics/mixpanel/model/Source;Lcom/lolaspeak/lolaspeak/modules/tips/model/TipsSource;Lcom/lolaspeak/lolaspeak/networking/model/episodetips/TipsData;ZZ)V", "Ljava/lang/Integer;", "user", "Lcom/lolaspeak/lolaspeak/services/user/UserInput;", "currentTipIndex", "currentSegmentIndex", "state", "Lcom/lolaspeak/lolaspeak/modules/practice/model/PracticeState;", "tipsData", "tipData", "Lcom/lolaspeak/lolaspeak/networking/model/tips/TipData;", "getTipData", "()Lcom/lolaspeak/lolaspeak/networking/model/tips/TipData;", "segmentData", "Lcom/lolaspeak/lolaspeak/networking/model/practice/SegmentData;", "getSegmentData", "()Lcom/lolaspeak/lolaspeak/networking/model/practice/SegmentData;", "progress", "subtitlesEnabled", "translationsEnabled", "lastCongratulatedIndex", "recognizedPhrases", "Ljava/util/HashMap;", "", "Lkotlin/collections/HashMap;", "finishedTips", "", "nextVideoModalVisible", "playbackSpeed", "Lcom/lolaspeak/lolaspeak/modules/tips/model/TipsPlaybackSpeed;", "practiceSessionId", "isStruggles", "initialize", "", "startPlayingTips", "onPermissionsGranted", "playAgain", "requestNextRecommendedVideo", "requestStartNextVideoTimer", "requestStopNextVideoTimer", "requestAddToFavorites", "wordsCollectionKind", "Lcom/lolaspeak/lolaspeak/modules/words/model/WordsCollectionKind;", "wordsUserPackId", "favoritesClosed", "requestWordsCollectionSelector", "findSegmentIndex", "milliseconds", "playIndex", "idx", "seekVideoTo", "it", "setState", "setEmptySegment", "calculateRecognitionProgress", "time", "requestPlay", "requestPause", "requestRecognition", "requestNextVideo", "requestRewindForward", "requestPrevVideo", "requestRewindBackward", "setProgress", "duration", "requestUpdateSpeed", "requestSettingsMenu", "requestChangeSubtitlesState", "value", "requestChangeTranslationsState", "saveTipWasFinished", "shouldCloseModule", "closeButtonClicked", "closeModule", "onWordClicked", "word", "reportIssue", "trackUserSegmentFinishedEvent", "onRecognized", "index", "hypothesis", "onUserIsSpeaking", "isSpeaking", "onError", "error", "onUserSpeechAmplitude", "amplitude", "onRecognitionStart", "onFinalResult", "onFileRecorded", "filepath", "coroutineContext", "Lkotlin/coroutines/CoroutineContext;", "getCoroutineContext", "()Lkotlin/coroutines/CoroutineContext;", "Companion", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class TipsInteractor implements TipsInteractorInput, CoroutineScope, RecognizerInput.Callback {
    public static final String TAG = "TipsInteractor";
    private final /* synthetic */ CoroutineScope $$delegate_0;
    private int currentSegmentIndex;
    private int currentTipIndex;
    private final int episodeId;
    private final Set<Integer> finishedTips;
    private final TipsData intentTipsData;
    private final InternalAnalyticsInput internalAnalytics;
    private final InternalAnalyticsV2Input internalAnalyticsV2;
    private final boolean isStruggles;
    private Integer lastCongratulatedIndex;
    private final LocalStorageInput localStorage;
    private final MixpanelAnalyticsInput mixpanelAnalytics;
    private boolean nextVideoModalVisible;
    private TipsPlaybackSpeed playbackSpeed;
    private final String practiceSessionId;
    private final TipsPresenterInput presenter;
    private int progress;
    private final HttpProxyCacheServer proxy;
    private final HashMap<Integer, String> recognizedPhrases;
    private final RecognizerInput recognizer;
    private final boolean showFavorites;
    private final boolean showSettings;
    private final Source source;
    private PracticeState state;
    private boolean subtitlesEnabled;
    private final int tipId;
    private TipsData tipsData;
    private final TipsNetworkingInput tipsNetworking;
    private final TipsSource tipsSource;
    private boolean translationsEnabled;
    private final Integer unitId;
    private final UserInput user;

    @Override // kotlinx.coroutines.CoroutineScope
    public CoroutineContext getCoroutineContext() {
        return this.$$delegate_0.getCoroutineContext();
    }

    @Override // com.lolaspeak.lolaspeak.services.recognizer.RecognizerInput.Callback
    public void onError(String error) {
        Intrinsics.checkNotNullParameter(error, "error");
    }

    @Override // com.lolaspeak.lolaspeak.services.recognizer.RecognizerInput.Callback
    public void onFileRecorded(int index, String filepath) {
        Intrinsics.checkNotNullParameter(filepath, "filepath");
    }

    @Override // com.lolaspeak.lolaspeak.services.recognizer.RecognizerInput.Callback
    public void onFinalResult(int index, String hypothesis) {
        Intrinsics.checkNotNullParameter(hypothesis, "hypothesis");
    }

    @Override // com.lolaspeak.lolaspeak.services.recognizer.RecognizerInput.Callback
    public void onRecognitionStart() {
    }

    @Override // com.lolaspeak.lolaspeak.services.recognizer.RecognizerInput.Callback
    public void onUserSpeechAmplitude(int amplitude) {
    }

    public TipsInteractor(TipsPresenterInput presenter, TipsNetworkingInput tipsNetworking, InternalAnalyticsInput internalAnalytics, InternalAnalyticsV2Input internalAnalyticsV2, MixpanelAnalyticsInput mixpanelAnalytics, LocalStorageInput localStorage, HttpProxyCacheServer proxy, RecognizerInput recognizer, int i, Integer num, int i2, Source source, TipsSource tipsSource, TipsData tipsData, boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(presenter, "presenter");
        Intrinsics.checkNotNullParameter(tipsNetworking, "tipsNetworking");
        Intrinsics.checkNotNullParameter(internalAnalytics, "internalAnalytics");
        Intrinsics.checkNotNullParameter(internalAnalyticsV2, "internalAnalyticsV2");
        Intrinsics.checkNotNullParameter(mixpanelAnalytics, "mixpanelAnalytics");
        Intrinsics.checkNotNullParameter(localStorage, "localStorage");
        Intrinsics.checkNotNullParameter(proxy, "proxy");
        Intrinsics.checkNotNullParameter(recognizer, "recognizer");
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(tipsSource, "tipsSource");
        this.$$delegate_0 = CoroutineScopeKt.MainScope();
        this.presenter = presenter;
        this.tipsNetworking = tipsNetworking;
        this.internalAnalytics = internalAnalytics;
        this.internalAnalyticsV2 = internalAnalyticsV2;
        this.mixpanelAnalytics = mixpanelAnalytics;
        this.localStorage = localStorage;
        this.proxy = proxy;
        this.recognizer = recognizer;
        this.tipId = i;
        this.unitId = num;
        this.episodeId = i2;
        this.source = source;
        this.tipsSource = tipsSource;
        this.intentTipsData = tipsData;
        this.showSettings = z;
        this.showFavorites = z2;
        this.user = new User();
        this.currentSegmentIndex = -1;
        this.state = PracticeState.PAUSED;
        this.subtitlesEnabled = localStorage.subtitlesEnabled();
        this.translationsEnabled = localStorage.translationsEnabled() && !Intrinsics.areEqual(localStorage.getCurrentLanguage(), UserLanguageHelper.ENG_LANG_CODE);
        this.recognizedPhrases = new HashMap<>();
        this.finishedTips = new LinkedHashSet();
        this.playbackSpeed = TipsPlaybackSpeed.NORMAL;
        String uuid = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(uuid, "toString(...)");
        this.practiceSessionId = uuid;
        this.isStruggles = source == Source.STRUGGLE_TIPS;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final TipData getTipData() {
        List<TipData> tips;
        TipsData tipsData = this.tipsData;
        if (tipsData == null || (tips = tipsData.getTips()) == null) {
            return null;
        }
        return (TipData) CollectionsKt.getOrNull(tips, this.currentTipIndex);
    }

    private final SegmentData getSegmentData() {
        TipData tipData;
        List<SegmentData> timeline;
        if (this.currentSegmentIndex < 0 || (tipData = getTipData()) == null || (timeline = tipData.getTimeline()) == null) {
            return null;
        }
        return timeline.get(this.currentSegmentIndex);
    }

    @Override // com.lolaspeak.lolaspeak.modules.tips.interactor.TipsInteractorInput
    public void initialize() {
        this.recognizer.setListener(this);
        this.presenter.presentSettingsButton(this.showSettings);
        this.presenter.presentFavoritesButton(this.showFavorites);
        BuildersKt.launch(this, Dispatchers.getIO(), null, new TipsInteractor$initialize$1(this, null), 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void startPlayingTips() {
        List<SegmentData> timeline;
        TipsData tipsData = this.tipsData;
        if (tipsData != null) {
            if ((tipsData != null ? tipsData.getNextVideo() : null) != null) {
                TipsPresenterInput tipsPresenterInput = this.presenter;
                TipsData tipsData2 = this.tipsData;
                Intrinsics.checkNotNull(tipsData2);
                TipsNextVideo nextVideo = tipsData2.getNextVideo();
                Intrinsics.checkNotNull(nextVideo);
                tipsPresenterInput.bindNextVideoModalData(nextVideo);
            }
            this.currentTipIndex = 0;
            this.state = PracticeState.PAUSED;
            TipsData tipsData3 = this.tipsData;
            Intrinsics.checkNotNull(tipsData3);
            List<TipData> tips = tipsData3.getTips();
            if (!(tips instanceof Collection) || !tips.isEmpty()) {
                for (TipData tipData : tips) {
                    if (tipData != null && (timeline = tipData.getTimeline()) != null) {
                        List<SegmentData> list = timeline;
                        if (!(list instanceof Collection) || !list.isEmpty()) {
                            Iterator<T> it = list.iterator();
                            while (it.hasNext()) {
                                if (((SegmentData) it.next()).getRecognition()) {
                                    this.presenter.presentPermissionsRequest();
                                    return;
                                }
                            }
                        }
                    }
                }
            }
            onPermissionsGranted();
            return;
        }
        closeModule();
    }

    @Override // com.lolaspeak.lolaspeak.modules.tips.interactor.TipsInteractorInput
    public void onPermissionsGranted() {
        TipsData tipsData = this.tipsData;
        if (tipsData != null) {
            Intrinsics.checkNotNull(tipsData);
            int size = tipsData.getTips().size();
            if (size > 1) {
                this.presenter.presentTipsCount(size);
            }
            this.presenter.setSeekByTouchingScreenSides(size > 1);
            playIndex(this.currentTipIndex);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.tips.interactor.TipsInteractorInput
    public void playAgain() {
        this.nextVideoModalVisible = false;
        requestStopNextVideoTimer();
        this.presenter.hideNextVideoModal();
        startPlayingTips();
    }

    @Override // com.lolaspeak.lolaspeak.modules.tips.interactor.TipsInteractorInput
    public void requestNextRecommendedVideo() {
        TipsNextVideo nextVideo;
        this.nextVideoModalVisible = false;
        requestStopNextVideoTimer();
        this.presenter.hideNextVideoModal();
        this.presenter.presentLoaderState(true);
        TipsData tipsData = this.tipsData;
        if (tipsData == null || (nextVideo = tipsData.getNextVideo()) == null) {
            return;
        }
        BuildersKt.launch(this, Dispatchers.getIO(), null, new TipsInteractor$requestNextRecommendedVideo$1(this, nextVideo.getId(), null), 2, null);
    }

    @Override // com.lolaspeak.lolaspeak.modules.tips.interactor.TipsInteractorInput
    public void requestStartNextVideoTimer() {
        if (this.nextVideoModalVisible) {
            this.presenter.startNextVideoTimer();
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.tips.interactor.TipsInteractorInput
    public void requestStopNextVideoTimer() {
        this.presenter.stopNextVideoTimer();
    }

    @Override // com.lolaspeak.lolaspeak.modules.tips.interactor.TipsInteractorInput
    public void requestAddToFavorites(WordsCollectionKind wordsCollectionKind, int wordsUserPackId) {
        FavoritesWordsAddedSource favoritesWordsAddedSource;
        Intrinsics.checkNotNullParameter(wordsCollectionKind, "wordsCollectionKind");
        SegmentData segmentData = getSegmentData();
        if (segmentData == null || segmentData.getPronunciation() == null) {
            return;
        }
        if (this.source == Source.JOURNEY && this.tipsSource == TipsSource.EPISODE_TIPS) {
            favoritesWordsAddedSource = FavoritesWordsAddedSource.JOURNEY_TIP;
        } else if (this.source == Source.JOURNEY && this.tipsSource == TipsSource.JOURNEY_VIDEO) {
            favoritesWordsAddedSource = FavoritesWordsAddedSource.JOURNEY_VIDEO;
        } else if (this.source == Source.INBOX && this.tipsSource == TipsSource.INBOX_VIDEO) {
            favoritesWordsAddedSource = FavoritesWordsAddedSource.INBOX_TIP;
        } else if (this.source == Source.PRONUNCIATION_DETAILS && this.tipsSource == TipsSource.WATCH_VIDEO) {
            favoritesWordsAddedSource = FavoritesWordsAddedSource.PRONUNCIATION_DETAILS_TIP;
        } else if (this.source == Source.EPISODE_INFO && this.tipsSource == TipsSource.EPISODE_TIPS) {
            favoritesWordsAddedSource = FavoritesWordsAddedSource.SPEAK_EPISODE_TIP;
        } else {
            favoritesWordsAddedSource = FavoritesWordsAddedSource.WATCH_TIP;
        }
        FavoritesWordsAddedSource favoritesWordsAddedSource2 = favoritesWordsAddedSource;
        TipsPresenterInput tipsPresenterInput = this.presenter;
        int id = segmentData.getPronunciation().getId();
        String subtitlesSource = segmentData.getSubtitlesSource();
        String subtitlesTarget = segmentData.getSubtitlesTarget();
        TipData tipData = getTipData();
        tipsPresenterInput.presentFavoritesScreen(id, subtitlesSource, subtitlesTarget, favoritesWordsAddedSource2, tipData != null ? tipData.getId() : -1, this.episodeId, wordsCollectionKind, wordsUserPackId);
    }

    @Override // com.lolaspeak.lolaspeak.modules.tips.interactor.TipsInteractorInput
    public void favoritesClosed() {
        requestPlay();
    }

    @Override // com.lolaspeak.lolaspeak.modules.tips.interactor.TipsInteractorInput
    public void requestWordsCollectionSelector() {
        this.presenter.presentWordsCollectionSelector();
    }

    private final int findSegmentIndex(int milliseconds) {
        int i = 0;
        if (getTipData() == null) {
            return 0;
        }
        TipData tipData = getTipData();
        Intrinsics.checkNotNull(tipData);
        for (SegmentData segmentData : tipData.getTimeline()) {
            if (segmentData.getStartTime() <= milliseconds && segmentData.getEndTime() >= milliseconds) {
                return i;
            }
            i++;
        }
        return -1;
    }

    private final void playIndex(int idx) {
        if (this.tipsData == null || getTipData() == null || idx < 0) {
            return;
        }
        TipsData tipsData = this.tipsData;
        Intrinsics.checkNotNull(tipsData);
        if (idx > tipsData.getTips().size() - 1) {
            return;
        }
        this.currentSegmentIndex = -1;
        this.lastCongratulatedIndex = null;
        this.currentTipIndex = idx;
        this.recognizedPhrases.clear();
        this.presenter.presentLoaderState(true);
        TipsPresenterInput tipsPresenterInput = this.presenter;
        HttpProxyCacheServer httpProxyCacheServer = this.proxy;
        TipData tipData = getTipData();
        Intrinsics.checkNotNull(tipData);
        String video = tipData.getVideo();
        if (video == null) {
            video = "";
        }
        String proxyUrl = httpProxyCacheServer.getProxyUrl(video);
        Intrinsics.checkNotNullExpressionValue(proxyUrl, "getProxyUrl(...)");
        tipsPresenterInput.presentVideo(proxyUrl);
        TipsPresenterInput tipsPresenterInput2 = this.presenter;
        TipData tipData2 = getTipData();
        Intrinsics.checkNotNull(tipData2);
        tipsPresenterInput2.presentTitle(tipData2.getName());
        this.recognizer.stop();
        BuildersKt.launch(this, Dispatchers.getIO(), null, new TipsInteractor$playIndex$1(this, null), 2, null);
    }

    private final void seekVideoTo(int it) {
        this.presenter.presentLoaderState(true);
        this.presenter.seekVideoTo(it);
    }

    private final void setState(PracticeState state) {
        String str;
        boolean z = this.state == PracticeState.PAUSED || this.state == PracticeState.WAITING_FOR_RECOGNITION;
        boolean z2 = state == PracticeState.PAUSED || state == PracticeState.WAITING_FOR_RECOGNITION;
        this.state = state;
        this.presenter.presentState(state);
        if (z2 != z) {
            if (z2) {
                this.presenter.pause();
            } else {
                this.presenter.play();
            }
        }
        if (state == PracticeState.WAITING_FOR_RECOGNITION) {
            this.presenter.presentTextToSpeechEnabled(true);
        } else {
            this.presenter.presentTextToSpeechEnabled(false);
        }
        if (state == PracticeState.RECOGNITION) {
            RecognizerInput recognizerInput = this.recognizer;
            SegmentData segmentData = getSegmentData();
            String str2 = (segmentData != null ? Integer.valueOf(segmentData.getId()) : null) + "-" + this.currentSegmentIndex;
            int i = this.currentSegmentIndex;
            SegmentData segmentData2 = getSegmentData();
            if (segmentData2 == null || (str = segmentData2.getSubtitlesSource()) == null) {
                str = "";
            }
            recognizerInput.start(str2, i, false, str);
            this.presenter.presentFavoritesButtonState(false);
            return;
        }
        this.recognizer.stop();
    }

    private final void setEmptySegment() {
        setState(PracticeState.PLAYING);
        this.presenter.presentSubtitles(getSegmentData(), false, false);
        this.recognizer.stop();
    }

    private final void calculateRecognitionProgress(int time) {
        SegmentData segmentData = getSegmentData();
        if (segmentData != null && segmentData.getRecognition()) {
            this.presenter.presentRecognitionProgress(((time - segmentData.getStartTime()) * 100.0f) / (segmentData.getEndTime() - segmentData.getStartTime()));
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.tips.interactor.TipsInteractorInput
    public void requestPlay() {
        if (this.nextVideoModalVisible || this.state == PracticeState.WAITING_FOR_RECOGNITION || this.state == PracticeState.RECOGNITION) {
            return;
        }
        setState(PracticeState.PLAYING);
    }

    @Override // com.lolaspeak.lolaspeak.modules.tips.interactor.TipsInteractorInput
    public void requestPause() {
        if (this.state == PracticeState.WAITING_FOR_RECOGNITION || this.state == PracticeState.RECOGNITION) {
            return;
        }
        setState(PracticeState.PAUSED);
    }

    @Override // com.lolaspeak.lolaspeak.modules.tips.interactor.TipsInteractorInput
    public void requestRecognition() {
        setState(PracticeState.RECOGNITION);
    }

    /* JADX WARN: Code restructure failed: missing block: B:30:0x0085, code lost:
    
        if (r3 >= (r0.getTips().size() - 1)) goto L31;
     */
    @Override // com.lolaspeak.lolaspeak.modules.tips.interactor.TipsInteractorInput
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void requestNextVideo() {
        /*
            r6 = this;
            com.lolaspeak.lolaspeak.networking.model.tips.TipData r0 = r6.getTipData()
            if (r0 != 0) goto L8
            goto L93
        L8:
            com.lolaspeak.lolaspeak.modules.tips.presenter.TipsPresenterInput r1 = r6.presenter
            r1.hideSubtitles()
            r1 = -1
            r6.currentSegmentIndex = r1
            com.lolaspeak.lolaspeak.modules.practice.model.PracticeState r1 = com.lolaspeak.lolaspeak.modules.practice.model.PracticeState.PAUSED
            r6.setState(r1)
            int r1 = r6.progress
            java.util.List r2 = r0.getTimeline()
            int r3 = r2.size()
            java.util.ListIterator r2 = r2.listIterator(r3)
        L23:
            boolean r3 = r2.hasPrevious()
            r4 = 0
            if (r3 == 0) goto L38
            java.lang.Object r3 = r2.previous()
            r5 = r3
            com.lolaspeak.lolaspeak.networking.model.practice.SegmentData r5 = (com.lolaspeak.lolaspeak.networking.model.practice.SegmentData) r5
            boolean r5 = r5.getRecognition()
            if (r5 == 0) goto L23
            goto L39
        L38:
            r3 = r4
        L39:
            com.lolaspeak.lolaspeak.networking.model.practice.SegmentData r3 = (com.lolaspeak.lolaspeak.networking.model.practice.SegmentData) r3
            r2 = 0
            if (r3 == 0) goto L43
            int r3 = r3.getStartTime()
            goto L44
        L43:
            r3 = r2
        L44:
            if (r1 >= r3) goto L72
            java.util.List r0 = r0.getTimeline()
            int r1 = r0.size()
            java.util.ListIterator r0 = r0.listIterator(r1)
        L52:
            boolean r1 = r0.hasPrevious()
            if (r1 == 0) goto L66
            java.lang.Object r1 = r0.previous()
            r3 = r1
            com.lolaspeak.lolaspeak.networking.model.practice.SegmentData r3 = (com.lolaspeak.lolaspeak.networking.model.practice.SegmentData) r3
            boolean r3 = r3.getRecognition()
            if (r3 == 0) goto L52
            r4 = r1
        L66:
            com.lolaspeak.lolaspeak.networking.model.practice.SegmentData r4 = (com.lolaspeak.lolaspeak.networking.model.practice.SegmentData) r4
            if (r4 == 0) goto L72
            int r0 = r4.getStartTime()
            r6.seekVideoTo(r0)
            return
        L72:
            com.lolaspeak.lolaspeak.networking.model.episodetips.TipsData r0 = r6.tipsData
            r1 = 1
            if (r0 == 0) goto L87
            int r3 = r6.currentTipIndex
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            java.util.List r0 = r0.getTips()
            int r0 = r0.size()
            int r0 = r0 - r1
            if (r3 < r0) goto L88
        L87:
            r2 = r1
        L88:
            r6.saveTipWasFinished(r2)
            if (r2 != 0) goto L93
            int r0 = r6.currentTipIndex
            int r0 = r0 + r1
            r6.playIndex(r0)
        L93:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.modules.tips.interactor.TipsInteractor.requestNextVideo():void");
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0051  */
    /* JADX WARN: Removed duplicated region for block: B:17:? A[RETURN, SYNTHETIC] */
    @Override // com.lolaspeak.lolaspeak.modules.tips.interactor.TipsInteractorInput
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void requestRewindForward() {
        /*
            r4 = this;
            com.lolaspeak.lolaspeak.networking.model.tips.TipData r0 = r4.getTipData()
            if (r0 != 0) goto L7
            goto L57
        L7:
            com.lolaspeak.lolaspeak.modules.tips.presenter.TipsPresenterInput r1 = r4.presenter
            r1.hideSubtitles()
            com.lolaspeak.lolaspeak.modules.practice.model.PracticeState r1 = com.lolaspeak.lolaspeak.modules.practice.model.PracticeState.PAUSED
            r4.setState(r1)
            int r1 = r4.currentSegmentIndex
            java.util.List r2 = r0.getTimeline()
            int r2 = r2.size()
            r3 = 1
            int r2 = r2 - r3
            if (r1 >= r2) goto L34
            java.util.List r0 = r0.getTimeline()
            int r1 = r4.currentSegmentIndex
            int r1 = r1 + r3
            java.lang.Object r0 = r0.get(r1)
            com.lolaspeak.lolaspeak.networking.model.practice.SegmentData r0 = (com.lolaspeak.lolaspeak.networking.model.practice.SegmentData) r0
            int r0 = r0.getStartTime()
            r4.seekVideoTo(r0)
            return
        L34:
            com.lolaspeak.lolaspeak.networking.model.episodetips.TipsData r0 = r4.tipsData
            if (r0 == 0) goto L4b
            int r1 = r4.currentTipIndex
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            java.util.List r0 = r0.getTips()
            int r0 = r0.size()
            int r0 = r0 - r3
            if (r1 < r0) goto L49
            goto L4b
        L49:
            r0 = 0
            goto L4c
        L4b:
            r0 = r3
        L4c:
            r4.saveTipWasFinished(r0)
            if (r0 != 0) goto L57
            int r0 = r4.currentTipIndex
            int r0 = r0 + r3
            r4.playIndex(r0)
        L57:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.modules.tips.interactor.TipsInteractor.requestRewindForward():void");
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0042  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0047  */
    @Override // com.lolaspeak.lolaspeak.modules.tips.interactor.TipsInteractorInput
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void requestPrevVideo() {
        /*
            r6 = this;
            com.lolaspeak.lolaspeak.modules.tips.presenter.TipsPresenterInput r0 = r6.presenter
            r0.hideSubtitles()
            com.lolaspeak.lolaspeak.networking.model.tips.TipData r0 = r6.getTipData()
            r1 = 0
            if (r0 == 0) goto L3c
            java.util.List r0 = r0.getTimeline()
            if (r0 == 0) goto L3c
            int r2 = r0.size()
            java.util.ListIterator r0 = r0.listIterator(r2)
        L1a:
            boolean r2 = r0.hasPrevious()
            if (r2 == 0) goto L2e
            java.lang.Object r2 = r0.previous()
            r3 = r2
            com.lolaspeak.lolaspeak.networking.model.practice.SegmentData r3 = (com.lolaspeak.lolaspeak.networking.model.practice.SegmentData) r3
            boolean r3 = r3.getRecognition()
            if (r3 == 0) goto L1a
            goto L2f
        L2e:
            r2 = r1
        L2f:
            com.lolaspeak.lolaspeak.networking.model.practice.SegmentData r2 = (com.lolaspeak.lolaspeak.networking.model.practice.SegmentData) r2
            if (r2 == 0) goto L3c
            int r0 = r2.getStartTime()
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            goto L3d
        L3c:
            r0 = r1
        L3d:
            int r2 = r6.progress
            r3 = 0
            if (r0 == 0) goto L47
            int r4 = r0.intValue()
            goto L48
        L47:
            r4 = r3
        L48:
            r5 = -1
            if (r2 <= r4) goto L64
            com.lolaspeak.lolaspeak.modules.practice.model.PracticeState r2 = r6.state
            com.lolaspeak.lolaspeak.modules.practice.model.PracticeState r4 = com.lolaspeak.lolaspeak.modules.practice.model.PracticeState.WAITING_FOR_RECOGNITION
            if (r2 == r4) goto L64
            r6.currentSegmentIndex = r5
            com.lolaspeak.lolaspeak.modules.practice.model.PracticeState r2 = com.lolaspeak.lolaspeak.modules.practice.model.PracticeState.PAUSED
            r6.setState(r2)
            if (r0 == 0) goto L64
            java.lang.Number r0 = (java.lang.Number) r0
            int r0 = r0.intValue()
            r6.seekVideoTo(r0)
            return
        L64:
            int r0 = r6.currentTipIndex
            if (r0 == 0) goto Laf
            com.lolaspeak.lolaspeak.modules.practice.model.PracticeState r0 = r6.state
            com.lolaspeak.lolaspeak.modules.practice.model.PracticeState r2 = com.lolaspeak.lolaspeak.modules.practice.model.PracticeState.WAITING_FOR_RECOGNITION
            if (r0 != r2) goto L6f
            goto Laf
        L6f:
            r6.currentSegmentIndex = r5
            com.lolaspeak.lolaspeak.modules.practice.model.PracticeState r0 = com.lolaspeak.lolaspeak.modules.practice.model.PracticeState.PAUSED
            r6.setState(r0)
            int r0 = r6.currentTipIndex
            int r0 = r0 + (-1)
            r6.playIndex(r0)
            com.lolaspeak.lolaspeak.networking.model.tips.TipData r0 = r6.getTipData()
            if (r0 == 0) goto Lae
            java.util.List r0 = r0.getTimeline()
            if (r0 == 0) goto Lae
            java.lang.Iterable r0 = (java.lang.Iterable) r0
            java.util.Iterator r0 = r0.iterator()
        L8f:
            boolean r2 = r0.hasNext()
            if (r2 == 0) goto La3
            java.lang.Object r2 = r0.next()
            r3 = r2
            com.lolaspeak.lolaspeak.networking.model.practice.SegmentData r3 = (com.lolaspeak.lolaspeak.networking.model.practice.SegmentData) r3
            boolean r3 = r3.getRecognition()
            if (r3 == 0) goto L8f
            r1 = r2
        La3:
            com.lolaspeak.lolaspeak.networking.model.practice.SegmentData r1 = (com.lolaspeak.lolaspeak.networking.model.practice.SegmentData) r1
            if (r1 == 0) goto Lae
            int r0 = r1.getStartTime()
            r6.seekVideoTo(r0)
        Lae:
            return
        Laf:
            r6.currentSegmentIndex = r5
            com.lolaspeak.lolaspeak.modules.practice.model.PracticeState r0 = com.lolaspeak.lolaspeak.modules.practice.model.PracticeState.PAUSED
            r6.setState(r0)
            r6.seekVideoTo(r3)
            r6.currentSegmentIndex = r5
            com.lolaspeak.lolaspeak.modules.practice.model.PracticeState r0 = com.lolaspeak.lolaspeak.modules.practice.model.PracticeState.PLAYING
            r6.setState(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.modules.tips.interactor.TipsInteractor.requestPrevVideo():void");
    }

    @Override // com.lolaspeak.lolaspeak.modules.tips.interactor.TipsInteractorInput
    public void requestRewindBackward() {
        List<SegmentData> timeline;
        SegmentData segmentData;
        TipData tipData;
        List<SegmentData> timeline2;
        SegmentData segmentData2;
        this.presenter.hideSubtitles();
        setState(PracticeState.PAUSED);
        if (this.currentSegmentIndex > 0 && (tipData = getTipData()) != null && (timeline2 = tipData.getTimeline()) != null && (segmentData2 = (SegmentData) CollectionsKt.getOrNull(timeline2, this.currentSegmentIndex - 1)) != null) {
            seekVideoTo(segmentData2.getStartTime());
            return;
        }
        if (this.currentTipIndex == 0 || this.state == PracticeState.WAITING_FOR_RECOGNITION) {
            this.currentSegmentIndex = -1;
            setState(PracticeState.PAUSED);
            seekVideoTo(0);
            this.currentSegmentIndex = -1;
            setState(PracticeState.PLAYING);
            return;
        }
        this.currentSegmentIndex = -1;
        setState(PracticeState.PAUSED);
        playIndex(this.currentTipIndex - 1);
        TipData tipData2 = getTipData();
        if (tipData2 == null || (timeline = tipData2.getTimeline()) == null || (segmentData = (SegmentData) CollectionsKt.lastOrNull((List) timeline)) == null) {
            return;
        }
        seekVideoTo(segmentData.getStartTime());
    }

    @Override // com.lolaspeak.lolaspeak.modules.tips.interactor.TipsInteractorInput
    public void setProgress(int progress, int duration) {
        int i;
        List<SegmentData> timeline;
        this.progress = progress;
        this.presenter.presentProgress(this.currentTipIndex, (int) ((progress * 100000.0f) / duration));
        calculateRecognitionProgress(progress);
        TipData tipData = getTipData();
        boolean z = false;
        if (tipData != null && (timeline = tipData.getTimeline()) != null) {
            i = 0;
            for (SegmentData segmentData : timeline) {
                if (progress >= segmentData.getStartTime() && progress <= segmentData.getEndTime()) {
                    break;
                } else {
                    i++;
                }
            }
        }
        i = -1;
        if (this.currentSegmentIndex == i) {
            return;
        }
        this.currentSegmentIndex = i;
        if (i == -1) {
            setEmptySegment();
            return;
        }
        SegmentData segmentData2 = getSegmentData();
        if (segmentData2 == null) {
            return;
        }
        this.presenter.presentSubtitles(segmentData2, this.subtitlesEnabled, this.translationsEnabled);
        if (this.source != Source.STRUGGLE_TIPS && this.currentSegmentIndex == 3 && this.playbackSpeed != TipsPlaybackSpeed.SLOW && !this.localStorage.getTipsSlowDownTooltipShown(this.user.getId())) {
            this.localStorage.setTipsSlowDownTooltipShown(this.user.getId(), true);
            z = true;
        }
        if (segmentData2.getRecognition()) {
            setState(PracticeState.WAITING_FOR_RECOGNITION);
        } else if (z) {
            setState(PracticeState.PAUSED);
            this.presenter.presentSlowDownTooltip();
        } else {
            setState(PracticeState.PLAYING);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.tips.interactor.TipsInteractorInput
    public void requestUpdateSpeed() {
        TipsPlaybackSpeed next = this.playbackSpeed.getNext();
        this.playbackSpeed = next;
        this.presenter.presentRateState(next);
    }

    @Override // com.lolaspeak.lolaspeak.modules.tips.interactor.TipsInteractorInput
    public void requestSettingsMenu() {
        requestPause();
        requestStopNextVideoTimer();
        this.presenter.presentSettingsMenu(this.localStorage.subtitlesEnabled(), this.localStorage.translationsEnabled(), !Intrinsics.areEqual(this.localStorage.getCurrentLanguage(), UserLanguageHelper.ENG_LANG_CODE));
    }

    @Override // com.lolaspeak.lolaspeak.modules.tips.interactor.TipsInteractorInput
    public void requestChangeSubtitlesState(boolean value) {
        this.subtitlesEnabled = value;
        this.localStorage.setSubtitlesEnabled(value);
    }

    @Override // com.lolaspeak.lolaspeak.modules.tips.interactor.TipsInteractorInput
    public void requestChangeTranslationsState(boolean value) {
        this.translationsEnabled = value;
        this.localStorage.setTranslationsEnabled(value);
    }

    private final void saveTipWasFinished(boolean shouldCloseModule) {
        TipData tipData = getTipData();
        if (tipData == null) {
            return;
        }
        this.finishedTips.add(Integer.valueOf(tipData.getId()));
        trackUserSegmentFinishedEvent();
        if (shouldCloseModule) {
            this.presenter.presentLoaderState(false);
        }
        BuildersKt.launch(this, Dispatchers.getIO(), null, new TipsInteractor$saveTipWasFinished$1(this, tipData, shouldCloseModule, null), 2, null);
        ScheduledNotificationContentHelper.INSTANCE.updateLastActivity(this.localStorage);
    }

    @Override // com.lolaspeak.lolaspeak.modules.tips.interactor.TipsInteractorInput
    public void closeButtonClicked() {
        closeModule();
        BuildersKt.launch(this, Dispatchers.getIO(), null, new TipsInteractor$closeButtonClicked$1(this, null), 2, null);
    }

    @Override // com.lolaspeak.lolaspeak.modules.tips.interactor.TipsInteractorInput
    public void closeModule() {
        this.presenter.setFinishedTipsCountResult(this.finishedTips.size());
        this.presenter.closeModule();
    }

    @Override // com.lolaspeak.lolaspeak.modules.tips.interactor.TipsInteractorInput
    public void onWordClicked(String word) {
        Intrinsics.checkNotNullParameter(word, "word");
        this.presenter.presentTextToSpeech(word);
    }

    @Override // com.lolaspeak.lolaspeak.modules.tips.interactor.TipsInteractorInput
    public void reportIssue() {
        IssueReportSource issueReportSource;
        TipsPresenterInput tipsPresenterInput = this.presenter;
        TipData tipData = getTipData();
        int id = tipData != null ? tipData.getId() : 0;
        if (CollectionsKt.listOf((Object[]) new TipsSource[]{TipsSource.JOURNEY_VIDEO, TipsSource.WATCH_VIDEO, TipsSource.INBOX_VIDEO}).contains(this.tipsSource)) {
            issueReportSource = IssueReportSource.WATCH_VIDEOS;
        } else {
            issueReportSource = IssueReportSource.TIPS;
        }
        tipsPresenterInput.presentIssueReportModal(id, issueReportSource);
    }

    private final void trackUserSegmentFinishedEvent() {
        TipData tipData = getTipData();
        if (tipData == null) {
            return;
        }
        HashMap<Integer, String> hashMap = this.recognizedPhrases;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry<Integer, String> entry : hashMap.entrySet()) {
            if (entry.getValue().length() > 0 && entry.getKey().intValue() >= 0 && entry.getKey().intValue() < tipData.getTimeline().size()) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        for (Map.Entry entry2 : linkedHashMap.entrySet()) {
            int intValue = ((Number) entry2.getKey()).intValue();
            String str = (String) entry2.getValue();
            SegmentData segmentData = tipData.getTimeline().get(intValue);
            MixpanelAnalyticsInput mixpanelAnalyticsInput = this.mixpanelAnalytics;
            String name = tipData.getName();
            TipsData tipsData = this.tipsData;
            mixpanelAnalyticsInput.TIPS_SEGMENT_FINISHED(name, tipsData != null ? tipsData.getEpisodeName() : null, intValue, 0, segmentData.getSubtitlesSource(), str);
        }
    }

    @Override // com.lolaspeak.lolaspeak.services.recognizer.RecognizerInput.Callback
    public void onRecognized(int index, String hypothesis) {
        Intrinsics.checkNotNullParameter(hypothesis, "hypothesis");
        SegmentData segmentData = getSegmentData();
        if (segmentData != null ? segmentData.getRecognition() : false) {
            this.recognizedPhrases.put(Integer.valueOf(index), hypothesis);
            SegmentData segmentData2 = getSegmentData();
            Intrinsics.checkNotNull(segmentData2);
            List<WordIndex> recognizedWordsIndices$default = StringExtKt.getRecognizedWordsIndices$default(segmentData2.getSubtitlesSource(), hypothesis, null, 2, null);
            this.presenter.presentRecognitionPhrases(recognizedWordsIndices$default);
            int size = recognizedWordsIndices$default.size();
            SegmentData segmentData3 = getSegmentData();
            Intrinsics.checkNotNull(segmentData3);
            if (size == StringsKt.split$default((CharSequence) StringsKt.trim((CharSequence) segmentData3.getSubtitlesSource()).toString(), new String[]{" "}, false, 0, 6, (Object) null).toArray(new String[0]).length) {
                Integer num = this.lastCongratulatedIndex;
                if (num != null && num.intValue() == index) {
                    return;
                }
                this.lastCongratulatedIndex = Integer.valueOf(index);
                this.presenter.congratulate();
            }
        }
    }

    @Override // com.lolaspeak.lolaspeak.services.recognizer.RecognizerInput.Callback
    public void onUserIsSpeaking(boolean isSpeaking) {
        this.presenter.presentRecognitionAnimation(isSpeaking);
    }
}
