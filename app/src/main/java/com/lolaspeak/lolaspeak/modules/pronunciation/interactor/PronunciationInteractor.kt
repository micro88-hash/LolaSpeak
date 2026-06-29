package com.lolaspeak.lolaspeak.modules.pronunciation.interactor;

import android.media.AudioAttributes;
import android.media.MediaPlayer;
import com.danikula.videocache.HttpProxyCacheServer;
import com.lolaspeak.lolaspeak.extensions.StringExtKt;
import com.lolaspeak.lolaspeak.modules.favoritesadd.model.FavoritesWordsAddedSource;
import com.lolaspeak.lolaspeak.modules.firstlaunch.model.EnglishLevel;
import com.lolaspeak.lolaspeak.modules.languages.helpers.UserLanguageHelper;
import com.lolaspeak.lolaspeak.modules.pronunciation.model.PronunciationPhraseItem;
import com.lolaspeak.lolaspeak.modules.pronunciation.model.PronunciationState;
import com.lolaspeak.lolaspeak.modules.pronunciation.networking.PronunciationNetworkingInput;
import com.lolaspeak.lolaspeak.modules.pronunciation.presenter.PronunciationPresenterInput;
import com.lolaspeak.lolaspeak.modules.words.model.WordsCollectionKind;
import com.lolaspeak.lolaspeak.networking.model.practice.WordIndex;
import com.lolaspeak.lolaspeak.networking.model.pronunciation.PronunciationPhrase;
import com.lolaspeak.lolaspeak.networking.model.pronunciation.PronunciationProgressRequestData;
import com.lolaspeak.lolaspeak.networking.model.pronunciation.TranscriptionElement;
import com.lolaspeak.lolaspeak.notifications.ScheduledNotificationContentHelper;
import com.lolaspeak.lolaspeak.services.analytics.internal.InternalAnalyticsInput;
import com.lolaspeak.lolaspeak.services.analytics.internal_v2.InternalAnalyticsV2Input;
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.MixpanelAnalyticsInput;
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.model.Source;
import com.lolaspeak.lolaspeak.services.localstorage.LocalStorageInput;
import com.lolaspeak.lolaspeak.services.pronunciation.PronunciationServiceType;
import com.lolaspeak.lolaspeak.services.pronunciation.model.ProcessedPronunciationResult;
import com.lolaspeak.lolaspeak.services.pronunciation.model.PronunciationResponse;
import com.lolaspeak.lolaspeak.services.recognizer.RecognizerInput;
import com.lolaspeak.lolaspeak.services.remoteconfig.RemoteConfigServiceInput;
import com.lolaspeak.lolaspeak.services.remoteconfig.model.PronunciationSettings;
import com.lolaspeak.lolaspeak.services.user.User;
import com.lolaspeak.lolaspeak.services.user.UserInput;
import io.sentry.SentryBaseEvent;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;
import kotlin.random.Random;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;

/* compiled from: PronunciationInteractor.kt */
@Metadata(d1 = {"\u0000Î\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\t\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u00012\u00020\u0002B\u0081\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\u0006\u0010\r\u001a\u00020\f\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\f\u0012\u0006\u0010\u000f\u001a\u00020\u0010\u0012\u0006\u0010\u0011\u001a\u00020\u0012\u0012\u0006\u0010\u0013\u001a\u00020\u0014\u0012\u0006\u0010\u0015\u001a\u00020\u0016\u0012\u0006\u0010\u0017\u001a\u00020\u0018\u0012\u0006\u0010\u0019\u001a\u00020\u001a\u0012\u0006\u0010\u001b\u001a\u00020\u001c\u0012\u0006\u0010\u001d\u001a\u00020\u001e¢\u0006\u0004\b\u001f\u0010 J\u0010\u0010B\u001a\u0002012\u0006\u00104\u001a\u000205H\u0002J\b\u0010C\u001a\u000201H\u0016J\b\u0010D\u001a\u000201H\u0002J\b\u0010E\u001a\u000201H\u0002J\b\u0010F\u001a\u000201H\u0002J\b\u0010G\u001a\u000201H\u0016J\b\u0010H\u001a\u000201H\u0016J\b\u0010I\u001a\u000201H\u0002J\b\u0010J\u001a\u000201H\u0016J\b\u0010K\u001a\u00020LH\u0002J\b\u0010M\u001a\u000201H\u0016J\u0010\u0010N\u001a\u0002012\u0006\u0010O\u001a\u00020\fH\u0016J\b\u0010P\u001a\u000201H\u0002J\b\u0010Q\u001a\u000201H\u0002J\u0012\u0010R\u001a\u0002012\b\u0010S\u001a\u0004\u0018\u00010TH\u0002J\b\u0010U\u001a\u000201H\u0002J\u0018\u0010V\u001a\u0002012\u0006\u0010W\u001a\u00020,2\u0006\u0010X\u001a\u00020.H\u0002J\b\u0010Y\u001a\u000201H\u0002J\b\u0010Z\u001a\u000201H\u0016J\b\u0010[\u001a\u000201H\u0016J\b\u0010\\\u001a\u000201H\u0016J\b\u0010]\u001a\u000201H\u0016J\b\u0010^\u001a\u000201H\u0016J\b\u0010_\u001a\u000201H\u0016J\b\u0010`\u001a\u000201H\u0016J\b\u0010a\u001a\u000201H\u0016J\u0010\u0010b\u001a\u0002012\u0006\u0010c\u001a\u00020.H\u0016J\b\u0010d\u001a\u000201H\u0016J\u0010\u0010e\u001a\u0002012\u0006\u0010f\u001a\u00020\u0010H\u0016J\b\u0010g\u001a\u000201H\u0016J\b\u0010h\u001a\u000201H\u0016J\b\u0010i\u001a\u000201H\u0016J\u0018\u0010j\u001a\u0002012\u0006\u0010k\u001a\u00020l2\u0006\u0010m\u001a\u00020\fH\u0016J\b\u0010n\u001a\u000201H\u0016R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0012\u0010\u000e\u001a\u0004\u0018\u00010\fX\u0082\u0004¢\u0006\u0004\n\u0002\u0010!R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0014X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0016X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0018X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u001aX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u001cX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\u001eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\"\u001a\u00020#X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010$\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010%\u001a\b\u0012\u0004\u0012\u00020'0&X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010(\u001a\b\u0012\u0004\u0012\u00020)0&X\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010*\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020,0+X\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010-\u001a\u000e\u0012\u0004\u0012\u00020.\u0012\u0004\u0012\u00020\f0+X\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010/\u001a\n\u0012\u0004\u0012\u000201\u0018\u000100X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u00102\u001a\u0004\u0018\u000103X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00104\u001a\u000205X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00106\u001a\u000207X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u00108\u001a\u00020\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u00109\u001a\u00020:X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010;\u001a\u00020:X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010<\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0012\u0010=\u001a\u0004\u0018\u00010\fX\u0082\u000e¢\u0006\u0004\n\u0002\u0010!R\u000e\u0010>\u001a\u00020.X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010?\u001a\u0004\u0018\u00010'8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b@\u0010AR\u0012\u0010o\u001a\u00020pX\u0096\u0005¢\u0006\u0006\u001a\u0004\bq\u0010r¨\u0006s"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/pronunciation/interactor/PronunciationInteractor;", "Lcom/lolaspeak/lolaspeak/modules/pronunciation/interactor/PronunciationInteractorInput;", "Lkotlinx/coroutines/CoroutineScope;", "presenter", "Lcom/lolaspeak/lolaspeak/modules/pronunciation/presenter/PronunciationPresenterInput;", "internalAnalytics", "Lcom/lolaspeak/lolaspeak/services/analytics/internal/InternalAnalyticsInput;", "internalAnalyticsV2", "Lcom/lolaspeak/lolaspeak/services/analytics/internal_v2/InternalAnalyticsV2Input;", "mixpanelAnalytics", "Lcom/lolaspeak/lolaspeak/services/analytics/mixpanel/MixpanelAnalyticsInput;", "episodeId", "", "packId", "unitId", "isAiContent", "", "recognizer", "Lcom/lolaspeak/lolaspeak/services/recognizer/RecognizerInput;", "pronunciationService", "Lcom/lolaspeak/lolaspeak/services/pronunciation/PronunciationServiceType;", "pronunciationNetworking", "Lcom/lolaspeak/lolaspeak/modules/pronunciation/networking/PronunciationNetworkingInput;", "remoteConfigService", "Lcom/lolaspeak/lolaspeak/services/remoteconfig/RemoteConfigServiceInput;", "localStorage", "Lcom/lolaspeak/lolaspeak/services/localstorage/LocalStorageInput;", "proxy", "Lcom/danikula/videocache/HttpProxyCacheServer;", "source", "Lcom/lolaspeak/lolaspeak/services/analytics/mixpanel/model/Source;", "<init>", "(Lcom/lolaspeak/lolaspeak/modules/pronunciation/presenter/PronunciationPresenterInput;Lcom/lolaspeak/lolaspeak/services/analytics/internal/InternalAnalyticsInput;Lcom/lolaspeak/lolaspeak/services/analytics/internal_v2/InternalAnalyticsV2Input;Lcom/lolaspeak/lolaspeak/services/analytics/mixpanel/MixpanelAnalyticsInput;IILjava/lang/Integer;ZLcom/lolaspeak/lolaspeak/services/recognizer/RecognizerInput;Lcom/lolaspeak/lolaspeak/services/pronunciation/PronunciationServiceType;Lcom/lolaspeak/lolaspeak/modules/pronunciation/networking/PronunciationNetworkingInput;Lcom/lolaspeak/lolaspeak/services/remoteconfig/RemoteConfigServiceInput;Lcom/lolaspeak/lolaspeak/services/localstorage/LocalStorageInput;Lcom/danikula/videocache/HttpProxyCacheServer;Lcom/lolaspeak/lolaspeak/services/analytics/mixpanel/model/Source;)V", "Ljava/lang/Integer;", "user", "Lcom/lolaspeak/lolaspeak/services/user/UserInput;", "currentPhraseIndex", "phrases", "", "Lcom/lolaspeak/lolaspeak/modules/pronunciation/model/PronunciationPhraseItem;", "globalTranscriptionElements", "Lcom/lolaspeak/lolaspeak/networking/model/pronunciation/TranscriptionElement;", "results", "", "Lcom/lolaspeak/lolaspeak/networking/model/pronunciation/PronunciationProgressRequestData;", "analyticsResults", "", "recordedFileUploadSuccessCallback", "Lkotlin/Function0;", "", "mediaPlayer", "Landroid/media/MediaPlayer;", "state", "Lcom/lolaspeak/lolaspeak/modules/pronunciation/model/PronunciationState;", "pronunciationSettings", "Lcom/lolaspeak/lolaspeak/services/remoteconfig/model/PronunciationSettings;", "translationsEnabled", "closeModuleRequested", "Ljava/util/concurrent/atomic/AtomicBoolean;", "networkRequestInProgress", "resultsBelow100Count", "lastFullyRecognizedIndex", "practiceSessionId", "currentPhrase", "getCurrentPhrase", "()Lcom/lolaspeak/lolaspeak/modules/pronunciation/model/PronunciationPhraseItem;", "setState", "initialize", "setRecognizerListener", "setPronunciationListener", "setActivityResult", "toggleRecording", "startRecording", "startNewRecording", "stopCurrentRecording", "calculatePhraseTimeout", "", "close", "setCurrentPhraseIndex", "index", "setStoppedOrInitialState", "stopPlayingAllAudio", "updateDetailsButton", "result", "Lcom/lolaspeak/lolaspeak/services/pronunciation/model/ProcessedPronunciationResult;", "showPronunciationDifficultyWizard", "saveRecognitionResult", "phraseProgress", "filePath", "onRecordedFileUploadSuccess", "playRecordedAudio", "stopRecordedAudio", "onNativeSpeakerNormal", "onNativeSpeakerSlow", "onTranslationViewed", "requestNextPhrase", "requestPrevPhrase", "requestClose", "onWordClicked", "word", "reportIssue", "requestDifficulty", "isBeginnerModel", "requestDifficultyWizardClose", "requestNormalDifficultyWizard", "requestPronunciationDetails", "requestFavoritesAdd", "wordsCollectionKind", "Lcom/lolaspeak/lolaspeak/modules/words/model/WordsCollectionKind;", "wordsUserPackId", "requestWordsCollectionSelector", "coroutineContext", "Lkotlin/coroutines/CoroutineContext;", "getCoroutineContext", "()Lkotlin/coroutines/CoroutineContext;", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class PronunciationInteractor implements PronunciationInteractorInput, CoroutineScope {
    private final /* synthetic */ CoroutineScope $$delegate_0;
    private Map<String, Integer> analyticsResults;
    private AtomicBoolean closeModuleRequested;
    private int currentPhraseIndex;
    private final int episodeId;
    private List<TranscriptionElement> globalTranscriptionElements;
    private final InternalAnalyticsInput internalAnalytics;
    private final InternalAnalyticsV2Input internalAnalyticsV2;
    private final boolean isAiContent;
    private Integer lastFullyRecognizedIndex;
    private final LocalStorageInput localStorage;
    private MediaPlayer mediaPlayer;
    private final MixpanelAnalyticsInput mixpanelAnalytics;
    private AtomicBoolean networkRequestInProgress;
    private final int packId;
    private List<PronunciationPhraseItem> phrases;
    private final String practiceSessionId;
    private final PronunciationPresenterInput presenter;
    private final PronunciationNetworkingInput pronunciationNetworking;
    private final PronunciationServiceType pronunciationService;
    private final PronunciationSettings pronunciationSettings;
    private final HttpProxyCacheServer proxy;
    private final RecognizerInput recognizer;
    private Function0<Unit> recordedFileUploadSuccessCallback;
    private final RemoteConfigServiceInput remoteConfigService;
    private Map<Integer, PronunciationProgressRequestData> results;
    private int resultsBelow100Count;
    private final Source source;
    private PronunciationState state;
    private final boolean translationsEnabled;
    private final Integer unitId;
    private final UserInput user;

    /* compiled from: PronunciationInteractor.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;

        static {
            int[] iArr = new int[PronunciationState.values().length];
            try {
                iArr[PronunciationState.STOPPED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[PronunciationState.INITIAL.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[PronunciationState.RECORDING.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[PronunciationState.RECOGNITION.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[Source.values().length];
            try {
                iArr2[Source.JOURNEY.ordinal()] = 1;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr2[Source.SPEAK.ordinal()] = 2;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr2[Source.PHRASE_PACK_LIST.ordinal()] = 3;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr2[Source.SEARCH_HISTORY.ordinal()] = 4;
            } catch (NoSuchFieldError unused8) {
            }
            $EnumSwitchMapping$1 = iArr2;
        }
    }

    @Override // kotlinx.coroutines.CoroutineScope
    public CoroutineContext getCoroutineContext() {
        return this.$$delegate_0.getCoroutineContext();
    }

    @Override // com.lolaspeak.lolaspeak.modules.pronunciation.interactor.PronunciationInteractorInput
    public void onNativeSpeakerNormal() {
    }

    @Override // com.lolaspeak.lolaspeak.modules.pronunciation.interactor.PronunciationInteractorInput
    public void onNativeSpeakerSlow() {
    }

    public PronunciationInteractor(PronunciationPresenterInput presenter, InternalAnalyticsInput internalAnalytics, InternalAnalyticsV2Input internalAnalyticsV2, MixpanelAnalyticsInput mixpanelAnalytics, int i, int i2, Integer num, boolean z, RecognizerInput recognizer, PronunciationServiceType pronunciationService, PronunciationNetworkingInput pronunciationNetworking, RemoteConfigServiceInput remoteConfigService, LocalStorageInput localStorage, HttpProxyCacheServer proxy, Source source) {
        Intrinsics.checkNotNullParameter(presenter, "presenter");
        Intrinsics.checkNotNullParameter(internalAnalytics, "internalAnalytics");
        Intrinsics.checkNotNullParameter(internalAnalyticsV2, "internalAnalyticsV2");
        Intrinsics.checkNotNullParameter(mixpanelAnalytics, "mixpanelAnalytics");
        Intrinsics.checkNotNullParameter(recognizer, "recognizer");
        Intrinsics.checkNotNullParameter(pronunciationService, "pronunciationService");
        Intrinsics.checkNotNullParameter(pronunciationNetworking, "pronunciationNetworking");
        Intrinsics.checkNotNullParameter(remoteConfigService, "remoteConfigService");
        Intrinsics.checkNotNullParameter(localStorage, "localStorage");
        Intrinsics.checkNotNullParameter(proxy, "proxy");
        Intrinsics.checkNotNullParameter(source, "source");
        this.$$delegate_0 = CoroutineScopeKt.MainScope();
        this.presenter = presenter;
        this.internalAnalytics = internalAnalytics;
        this.internalAnalyticsV2 = internalAnalyticsV2;
        this.mixpanelAnalytics = mixpanelAnalytics;
        this.episodeId = i;
        this.packId = i2;
        this.unitId = num;
        this.isAiContent = z;
        this.recognizer = recognizer;
        this.pronunciationService = pronunciationService;
        this.pronunciationNetworking = pronunciationNetworking;
        this.remoteConfigService = remoteConfigService;
        this.localStorage = localStorage;
        this.proxy = proxy;
        this.source = source;
        this.user = new User();
        this.phrases = CollectionsKt.emptyList();
        this.globalTranscriptionElements = CollectionsKt.emptyList();
        this.results = new LinkedHashMap();
        this.analyticsResults = new LinkedHashMap();
        this.state = PronunciationState.INITIAL;
        this.pronunciationSettings = remoteConfigService.getPronunciationSettings();
        this.translationsEnabled = !Intrinsics.areEqual(localStorage.getCurrentLanguage(), UserLanguageHelper.ENG_LANG_CODE);
        this.closeModuleRequested = new AtomicBoolean(false);
        this.networkRequestInProgress = new AtomicBoolean(false);
        String uuid = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(uuid, "toString(...)");
        this.practiceSessionId = uuid;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final PronunciationPhraseItem getCurrentPhrase() {
        return (PronunciationPhraseItem) CollectionsKt.getOrNull(this.phrases, this.currentPhraseIndex);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setState(PronunciationState state) {
        this.state = state;
        this.presenter.presentState(state);
    }

    @Override // com.lolaspeak.lolaspeak.modules.pronunciation.interactor.PronunciationInteractorInput
    public void initialize() {
        String str;
        this.presenter.presentDifficulty(this.localStorage.getIsBeginnerModel());
        List<String> androidPronunciationServers = this.remoteConfigService.getAndroidPronunciationServers();
        PronunciationServiceType pronunciationServiceType = this.pronunciationService;
        List<String> list = androidPronunciationServers;
        if (!list.isEmpty()) {
            str = (String) CollectionsKt.random(list, Random.INSTANCE);
        } else {
            str = "";
        }
        pronunciationServiceType.setServerUrl(str);
        BuildersKt.launch(this, Dispatchers.getIO(), null, new PronunciationInteractor$initialize$1(this, null), 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setRecognizerListener() {
        this.recognizer.setListener(new RecognizerInput.Callback() { // from class: com.lolaspeak.lolaspeak.modules.pronunciation.interactor.PronunciationInteractor$setRecognizerListener$1
            @Override // com.lolaspeak.lolaspeak.services.recognizer.RecognizerInput.Callback
            public void onFinalResult(int index, String hypothesis) {
                Intrinsics.checkNotNullParameter(hypothesis, "hypothesis");
            }

            @Override // com.lolaspeak.lolaspeak.services.recognizer.RecognizerInput.Callback
            public void onRecognized(int index, String hypothesis) {
                PronunciationPhraseItem currentPhrase;
                PronunciationPhraseItem currentPhrase2;
                PronunciationPhraseItem currentPhrase3;
                PronunciationPresenterInput pronunciationPresenterInput;
                Integer num;
                Intrinsics.checkNotNullParameter(hypothesis, "hypothesis");
                currentPhrase = PronunciationInteractor.this.getCurrentPhrase();
                if (currentPhrase != null) {
                    currentPhrase2 = PronunciationInteractor.this.getCurrentPhrase();
                    Intrinsics.checkNotNull(currentPhrase2);
                    if (currentPhrase2.getModel().getId() == index) {
                        currentPhrase3 = PronunciationInteractor.this.getCurrentPhrase();
                        Intrinsics.checkNotNull(currentPhrase3);
                        String text = currentPhrase3.getModel().getText();
                        List<WordIndex> recognizedWordsIndices$default = StringExtKt.getRecognizedWordsIndices$default(text, hypothesis, null, 2, null);
                        pronunciationPresenterInput = PronunciationInteractor.this.presenter;
                        pronunciationPresenterInput.presentRecognitionPhrase(text, recognizedWordsIndices$default);
                        if (recognizedWordsIndices$default.size() == StringsKt.split$default((CharSequence) StringsKt.trim((CharSequence) text).toString(), new String[]{" "}, false, 0, 6, (Object) null).toArray(new String[0]).length) {
                            num = PronunciationInteractor.this.lastFullyRecognizedIndex;
                            if (num != null && num.intValue() == index) {
                                return;
                            }
                            PronunciationInteractor.this.lastFullyRecognizedIndex = Integer.valueOf(index);
                        }
                    }
                }
            }

            @Override // com.lolaspeak.lolaspeak.services.recognizer.RecognizerInput.Callback
            public void onFileRecorded(int index, String filepath) {
                PronunciationPhraseItem currentPhrase;
                PronunciationPhrase model;
                PronunciationPhraseItem currentPhrase2;
                String str;
                PronunciationServiceType pronunciationServiceType;
                PronunciationPhrase model2;
                String transcription;
                Intrinsics.checkNotNullParameter(filepath, "filepath");
                currentPhrase = PronunciationInteractor.this.getCurrentPhrase();
                if (currentPhrase == null || (model = currentPhrase.getModel()) == null || index != model.getId()) {
                    return;
                }
                PronunciationInteractor.this.setState(PronunciationState.RECOGNITION);
                currentPhrase2 = PronunciationInteractor.this.getCurrentPhrase();
                if (currentPhrase2 == null || (model2 = currentPhrase2.getModel()) == null || (transcription = model2.getTranscription()) == null || (str = StringExtKt.getCleaned(transcription)) == null) {
                    str = "";
                }
                pronunciationServiceType = PronunciationInteractor.this.pronunciationService;
                pronunciationServiceType.recognize(filepath, str);
            }

            @Override // com.lolaspeak.lolaspeak.services.recognizer.RecognizerInput.Callback
            public void onError(String error) {
                Intrinsics.checkNotNullParameter(error, "error");
                PronunciationInteractor.this.setStoppedOrInitialState();
            }

            @Override // com.lolaspeak.lolaspeak.services.recognizer.RecognizerInput.Callback
            public void onUserIsSpeaking(boolean isSpeaking) {
                PronunciationPresenterInput pronunciationPresenterInput;
                pronunciationPresenterInput = PronunciationInteractor.this.presenter;
                pronunciationPresenterInput.presentUserIsSpeaking(isSpeaking);
            }

            @Override // com.lolaspeak.lolaspeak.services.recognizer.RecognizerInput.Callback
            public void onUserSpeechAmplitude(int amplitude) {
                PronunciationPresenterInput pronunciationPresenterInput;
                pronunciationPresenterInput = PronunciationInteractor.this.presenter;
                pronunciationPresenterInput.presentUserSpeechAmplitude(amplitude);
            }

            @Override // com.lolaspeak.lolaspeak.services.recognizer.RecognizerInput.Callback
            public void onRecognitionStart() {
                PronunciationInteractor.this.lastFullyRecognizedIndex = null;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setPronunciationListener() {
        this.pronunciationService.setListener(new PronunciationServiceType.PronunciationListener() { // from class: com.lolaspeak.lolaspeak.modules.pronunciation.interactor.PronunciationInteractor$setPronunciationListener$1
            @Override // com.lolaspeak.lolaspeak.services.pronunciation.PronunciationServiceType.PronunciationListener
            public void pronunciationOnRecognized(PronunciationResponse response, String filePath) {
                PronunciationPhraseItem currentPhrase;
                LocalStorageInput localStorageInput;
                EnglishLevel englishLevel;
                Map map;
                LocalStorageInput localStorageInput2;
                PronunciationSettings pronunciationSettings;
                int sensitivity;
                Map map2;
                Map map3;
                Map map4;
                Map map5;
                Map map6;
                Map map7;
                Map map8;
                PronunciationPresenterInput pronunciationPresenterInput;
                PronunciationPresenterInput pronunciationPresenterInput2;
                PronunciationPresenterInput pronunciationPresenterInput3;
                int i;
                Map map9;
                LocalStorageInput localStorageInput3;
                int i2;
                int i3;
                LocalStorageInput localStorageInput4;
                UserInput userInput;
                LocalStorageInput localStorageInput5;
                UserInput userInput2;
                Map map10;
                LocalStorageInput localStorageInput6;
                Map map11;
                Map map12;
                PronunciationPresenterInput pronunciationPresenterInput4;
                LocalStorageInput localStorageInput7;
                UserInput userInput3;
                LocalStorageInput localStorageInput8;
                UserInput userInput4;
                PronunciationPresenterInput pronunciationPresenterInput5;
                PronunciationSettings pronunciationSettings2;
                Map map13;
                Integer num;
                Intrinsics.checkNotNullParameter(response, "response");
                Intrinsics.checkNotNullParameter(filePath, "filePath");
                PronunciationInteractor.this.setState(PronunciationState.STOPPED);
                currentPhrase = PronunciationInteractor.this.getCurrentPhrase();
                if (currentPhrase == null) {
                    return;
                }
                localStorageInput = PronunciationInteractor.this.localStorage;
                if (localStorageInput.getIsBeginnerModel()) {
                    englishLevel = EnglishLevel.INTERMEDIATE;
                } else {
                    englishLevel = EnglishLevel.ADVANCED;
                }
                String englishLevel2 = englishLevel.toString();
                map = PronunciationInteractor.this.results;
                if (map.get(Integer.valueOf(currentPhrase.getModel().getId())) == null) {
                    map13 = PronunciationInteractor.this.results;
                    Integer valueOf = Integer.valueOf(currentPhrase.getModel().getId());
                    int id = currentPhrase.getModel().getId();
                    num = PronunciationInteractor.this.unitId;
                    map13.put(valueOf, new PronunciationProgressRequestData(null, id, 0.0f, 0.0f, 0.0f, 0.0f, num, null, null, englishLevel2, 445, null));
                }
                PronunciationServiceType.Companion companion = PronunciationServiceType.INSTANCE;
                String cleaned = StringExtKt.getCleaned(currentPhrase.getModel().getTranscription());
                localStorageInput2 = PronunciationInteractor.this.localStorage;
                if (localStorageInput2.getIsBeginnerModel()) {
                    pronunciationSettings2 = PronunciationInteractor.this.pronunciationSettings;
                    sensitivity = pronunciationSettings2.getBeginnerSensitivity();
                } else {
                    pronunciationSettings = PronunciationInteractor.this.pronunciationSettings;
                    sensitivity = pronunciationSettings.getSensitivity();
                }
                ProcessedPronunciationResult processRecognitionResult$default = PronunciationServiceType.Companion.processRecognitionResult$default(companion, cleaned, sensitivity, response.getCharLevelsProbs(), null, 8, null);
                ProcessedPronunciationResult processedResult = currentPhrase.getProcessedResult();
                float score = processedResult != null ? processedResult.getScore() : 0.0f;
                float score2 = processRecognitionResult$default.getScore();
                map2 = PronunciationInteractor.this.results;
                PronunciationProgressRequestData pronunciationProgressRequestData = (PronunciationProgressRequestData) map2.get(Integer.valueOf(currentPhrase.getModel().getId()));
                if (pronunciationProgressRequestData != null) {
                    pronunciationProgressRequestData.setQuality(score2);
                }
                map3 = PronunciationInteractor.this.results;
                PronunciationProgressRequestData pronunciationProgressRequestData2 = (PronunciationProgressRequestData) map3.get(Integer.valueOf(currentPhrase.getModel().getId()));
                if (pronunciationProgressRequestData2 != null) {
                    pronunciationProgressRequestData2.setEnglishLevel(englishLevel2);
                }
                map4 = PronunciationInteractor.this.results;
                PronunciationProgressRequestData pronunciationProgressRequestData3 = (PronunciationProgressRequestData) map4.get(Integer.valueOf(currentPhrase.getModel().getId()));
                if (pronunciationProgressRequestData3 != null) {
                    pronunciationProgressRequestData3.setResults(response.getResult());
                }
                map5 = PronunciationInteractor.this.results;
                PronunciationProgressRequestData pronunciationProgressRequestData4 = (PronunciationProgressRequestData) map5.get(Integer.valueOf(currentPhrase.getModel().getId()));
                if (pronunciationProgressRequestData4 != null) {
                    pronunciationProgressRequestData4.setPhonemesProbabilities(response.getCharLevelsProbs());
                }
                map6 = PronunciationInteractor.this.results;
                PronunciationProgressRequestData pronunciationProgressRequestData5 = (PronunciationProgressRequestData) map6.get(Integer.valueOf(currentPhrase.getModel().getId()));
                if (pronunciationProgressRequestData5 != null) {
                    pronunciationProgressRequestData5.setFluencyQuality(response.getFluency());
                }
                map7 = PronunciationInteractor.this.results;
                PronunciationProgressRequestData pronunciationProgressRequestData6 = (PronunciationProgressRequestData) map7.get(Integer.valueOf(currentPhrase.getModel().getId()));
                if (pronunciationProgressRequestData6 != null) {
                    pronunciationProgressRequestData6.setIntonationQuality(response.getIntonation());
                }
                map8 = PronunciationInteractor.this.results;
                PronunciationProgressRequestData pronunciationProgressRequestData7 = (PronunciationProgressRequestData) map8.get(Integer.valueOf(currentPhrase.getModel().getId()));
                if (pronunciationProgressRequestData7 != null) {
                    pronunciationProgressRequestData7.setCharsPerSecond(response.getCharsPerSecond());
                }
                PronunciationInteractor.this.updateDetailsButton(processRecognitionResult$default);
                pronunciationPresenterInput = PronunciationInteractor.this.presenter;
                pronunciationPresenterInput.presentRecognitionResult(processRecognitionResult$default);
                pronunciationPresenterInput2 = PronunciationInteractor.this.presenter;
                pronunciationPresenterInput2.presentScoreResult(MathKt.roundToInt(score2), MathKt.roundToInt(score));
                pronunciationPresenterInput3 = PronunciationInteractor.this.presenter;
                pronunciationPresenterInput3.stopVideo();
                i = PronunciationInteractor.this.currentPhraseIndex;
                if (i == 0) {
                    localStorageInput7 = PronunciationInteractor.this.localStorage;
                    userInput3 = PronunciationInteractor.this.user;
                    if (!localStorageInput7.getPhrasesFirstResultTooltipsShown(userInput3.getId())) {
                        localStorageInput8 = PronunciationInteractor.this.localStorage;
                        userInput4 = PronunciationInteractor.this.user;
                        localStorageInput8.setPhrasesFirstResultTooltipsShown(userInput4.getId(), true);
                        pronunciationPresenterInput5 = PronunciationInteractor.this.presenter;
                        pronunciationPresenterInput5.presentFirstResultTooltips();
                    }
                }
                currentPhrase.setProcessedResult(processRecognitionResult$default);
                map9 = PronunciationInteractor.this.results;
                PronunciationProgressRequestData pronunciationProgressRequestData8 = (PronunciationProgressRequestData) map9.get(Integer.valueOf(currentPhrase.getModel().getId()));
                if (Intrinsics.areEqual(pronunciationProgressRequestData8 != null ? Float.valueOf(pronunciationProgressRequestData8.getQuality()) : null, 100.0f)) {
                    pronunciationPresenterInput4 = PronunciationInteractor.this.presenter;
                    pronunciationPresenterInput4.presentCongratulation(MathKt.roundToInt(100.0f - score));
                } else {
                    localStorageInput3 = PronunciationInteractor.this.localStorage;
                    if (!localStorageInput3.getIsBeginnerModel()) {
                        PronunciationInteractor pronunciationInteractor = PronunciationInteractor.this;
                        i2 = pronunciationInteractor.resultsBelow100Count;
                        pronunciationInteractor.resultsBelow100Count = i2 + 1;
                        i3 = PronunciationInteractor.this.resultsBelow100Count;
                        if (i3 >= 3) {
                            localStorageInput4 = PronunciationInteractor.this.localStorage;
                            userInput = PronunciationInteractor.this.user;
                            if (!localStorageInput4.getPronunciationDifficultyWizardShown(userInput.getId())) {
                                localStorageInput5 = PronunciationInteractor.this.localStorage;
                                userInput2 = PronunciationInteractor.this.user;
                                localStorageInput5.setPronunciationDifficultyWizardShown(userInput2.getId(), true);
                                PronunciationInteractor.this.showPronunciationDifficultyWizard();
                            }
                        }
                    }
                }
                PronunciationInteractor pronunciationInteractor2 = PronunciationInteractor.this;
                map10 = pronunciationInteractor2.results;
                Object obj = map10.get(Integer.valueOf(currentPhrase.getModel().getId()));
                Intrinsics.checkNotNull(obj);
                pronunciationInteractor2.saveRecognitionResult((PronunciationProgressRequestData) obj, filePath);
                ScheduledNotificationContentHelper scheduledNotificationContentHelper = ScheduledNotificationContentHelper.INSTANCE;
                localStorageInput6 = PronunciationInteractor.this.localStorage;
                scheduledNotificationContentHelper.updateLastActivity(localStorageInput6);
                map11 = PronunciationInteractor.this.results;
                PronunciationProgressRequestData pronunciationProgressRequestData9 = (PronunciationProgressRequestData) map11.get(Integer.valueOf(currentPhrase.getModel().getId()));
                if (pronunciationProgressRequestData9 != null) {
                    PronunciationInteractor pronunciationInteractor3 = PronunciationInteractor.this;
                    map12 = pronunciationInteractor3.analyticsResults;
                    map12.put(currentPhrase.getModel().getText(), Integer.valueOf(MathKt.roundToInt(pronunciationProgressRequestData9.getQuality())));
                    BuildersKt.launch(pronunciationInteractor3, Dispatchers.getIO(), null, new PronunciationInteractor$setPronunciationListener$1$pronunciationOnRecognized$1$1(pronunciationInteractor3, pronunciationProgressRequestData9, null), 2, null);
                }
            }

            @Override // com.lolaspeak.lolaspeak.services.pronunciation.PronunciationServiceType.PronunciationListener
            public void pronunciationOnError(Exception exception) {
                Intrinsics.checkNotNullParameter(exception, "exception");
                PronunciationInteractor.this.setStoppedOrInitialState();
            }
        });
    }

    private final void setActivityResult() {
        if (this.results.isEmpty()) {
            return;
        }
        Map<Integer, PronunciationProgressRequestData> map = this.results;
        ArrayList arrayList = new ArrayList(map.size());
        Iterator<Map.Entry<Integer, PronunciationProgressRequestData>> it = map.entrySet().iterator();
        while (it.hasNext()) {
            arrayList.add(Float.valueOf(it.next().getValue().getQuality()));
        }
        double averageOfFloat = CollectionsKt.averageOfFloat(arrayList);
        this.presenter.setActivityResult(Double.isNaN(averageOfFloat) ? 0 : MathKt.roundToInt(averageOfFloat), this.analyticsResults.size());
    }

    @Override // com.lolaspeak.lolaspeak.modules.pronunciation.interactor.PronunciationInteractorInput
    public void toggleRecording() {
        int i = WhenMappings.$EnumSwitchMapping$0[this.state.ordinal()];
        if (i == 1 || i == 2) {
            startNewRecording();
        } else if (i == 3) {
            this.recognizer.stop();
        } else if (i != 4) {
            throw new NoWhenBranchMatchedException();
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.pronunciation.interactor.PronunciationInteractorInput
    public void startRecording() {
        if (this.state == PronunciationState.STOPPED || this.state == PronunciationState.INITIAL) {
            startNewRecording();
        }
    }

    private final void startNewRecording() {
        this.recordedFileUploadSuccessCallback = null;
        stopPlayingAllAudio();
        PronunciationPhraseItem currentPhrase = getCurrentPhrase();
        if (currentPhrase == null) {
            return;
        }
        setState(PronunciationState.RECORDING);
        this.recognizer.start(currentPhrase.getModel().getId(), currentPhrase.getModel().getText(), calculatePhraseTimeout(), this.pronunciationSettings.getEndOfSpeechTimeout(), false);
    }

    @Override // com.lolaspeak.lolaspeak.modules.pronunciation.interactor.PronunciationInteractorInput
    public void stopCurrentRecording() {
        if (this.state == PronunciationState.RECORDING) {
            this.recognizer.stop();
        }
    }

    private final long calculatePhraseTimeout() {
        if (getCurrentPhrase() == null) {
            return 0L;
        }
        return (((long) Math.ceil(StringExtKt.getCleaned(r0.getModel().getTranscription()).length() / this.pronunciationSettings.getPhonemesPerSecond())) * 1000) + 2000;
    }

    @Override // com.lolaspeak.lolaspeak.modules.pronunciation.interactor.PronunciationInteractorInput
    public void close() {
        setActivityResult();
        stopPlayingAllAudio();
        this.pronunciationService.cancel();
        this.recognizer.destroy();
        this.presenter.releaseResources();
        if (this.networkRequestInProgress.get()) {
            this.closeModuleRequested.set(true);
            this.presenter.showLoader();
        } else {
            this.presenter.close();
        }
        if (this.analyticsResults.isEmpty()) {
            return;
        }
        this.mixpanelAnalytics.PRONUNCIATION_CLOSED(this.analyticsResults, this.source);
    }

    @Override // com.lolaspeak.lolaspeak.modules.pronunciation.interactor.PronunciationInteractorInput
    public void setCurrentPhraseIndex(int index) {
        String str;
        this.currentPhraseIndex = index;
        stopPlayingAllAudio();
        this.pronunciationService.cancel();
        BuildersKt.launch(this, Dispatchers.getIO(), null, new PronunciationInteractor$setCurrentPhraseIndex$1(this, null), 2, null);
        this.recordedFileUploadSuccessCallback = null;
        setStoppedOrInitialState();
        PronunciationPhraseItem currentPhrase = getCurrentPhrase();
        if (currentPhrase == null) {
            return;
        }
        PronunciationProgressRequestData pronunciationProgressRequestData = this.results.get(Integer.valueOf(currentPhrase.getModel().getId()));
        if (pronunciationProgressRequestData == null || (str = pronunciationProgressRequestData.getAudioFile()) == null) {
            str = "";
        }
        if (str.length() == 0) {
            this.presenter.hideReplayButton();
        } else {
            this.presenter.presentReplayButtonPlay();
        }
        updateDetailsButton(currentPhrase.getProcessedResult());
        this.presenter.presentScrollProgress(this.currentPhraseIndex + 1);
        this.presenter.presentNextButtonText(this.currentPhraseIndex == this.phrases.size() - 1);
        this.presenter.presentBottomButtons(this.currentPhraseIndex == 0);
        this.presenter.stopVideo();
        if (currentPhrase.getProcessedResult() == null) {
            String coverVideo = currentPhrase.getModel().getCoverVideo();
            if (coverVideo != null && coverVideo.length() != 0) {
                this.presenter.playVideo(currentPhrase.getModel().getCoverVideo());
            } else {
                String coverImage = currentPhrase.getModel().getCoverImage();
                if (coverImage == null || coverImage.length() == 0) {
                    this.presenter.playLocalVideo(index);
                }
            }
        }
        if (this.currentPhraseIndex == 0 && !this.localStorage.getPhrasesTapAndSpeakTooltipShown(this.user.getId())) {
            this.localStorage.setPhrasesTapAndSpeakTooltipShown(this.user.getId(), true);
            this.presenter.presentTapAndSpeakTooltip();
        }
        if (this.currentPhraseIndex != 1 || this.localStorage.getPhrasesSecondPhraseTooltipsShown(this.user.getId())) {
            return;
        }
        this.localStorage.setPhrasesSecondPhraseTooltipsShown(this.user.getId(), true);
        this.presenter.presentSecondPhraseTooltips(this.translationsEnabled);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setStoppedOrInitialState() {
        PronunciationPhraseItem currentPhrase = getCurrentPhrase();
        if ((currentPhrase != null ? currentPhrase.getProcessedResult() : null) != null) {
            setState(PronunciationState.STOPPED);
        } else {
            setState(PronunciationState.INITIAL);
        }
    }

    private final void stopPlayingAllAudio() {
        this.presenter.stopNativeSpeakerPlayer();
        this.presenter.stopCongratulation();
        stopRecordedAudio();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void updateDetailsButton(ProcessedPronunciationResult result) {
        if (result == null) {
            this.presenter.presentDetailsButton(false, false);
        } else if (result.getScore() == 100.0f) {
            this.presenter.presentDetailsButton(true, false);
        } else {
            this.presenter.presentDetailsButton(true, true);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void showPronunciationDifficultyWizard() {
        this.presenter.presentTooDifficultWizard(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void saveRecognitionResult(PronunciationProgressRequestData phraseProgress, String filePath) {
        this.recordedFileUploadSuccessCallback = new PronunciationInteractor$saveRecognitionResult$1(this);
        this.networkRequestInProgress.set(true);
        BuildersKt.launch(this, Dispatchers.getIO(), null, new PronunciationInteractor$saveRecognitionResult$2(filePath, phraseProgress, this, null), 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onRecordedFileUploadSuccess() {
        this.presenter.presentReplayButtonPlay();
        if (this.currentPhraseIndex <= 0 || this.localStorage.getPhrasesReplayButtonTooltipShown(this.user.getId())) {
            return;
        }
        this.localStorage.setPhrasesReplayButtonTooltipShown(this.user.getId(), true);
        this.presenter.presentReplayButtonTooltip();
    }

    @Override // com.lolaspeak.lolaspeak.modules.pronunciation.interactor.PronunciationInteractorInput
    public void playRecordedAudio() {
        String str;
        PronunciationPhraseItem currentPhrase = getCurrentPhrase();
        if (currentPhrase == null) {
            return;
        }
        this.presenter.stopNativeSpeakerPlayer();
        this.presenter.setPronunciationCardSoundsEnabled(false);
        this.presenter.presentReplayButtonStop();
        PronunciationProgressRequestData pronunciationProgressRequestData = this.results.get(Integer.valueOf(currentPhrase.getModel().getId()));
        if (pronunciationProgressRequestData == null || (str = pronunciationProgressRequestData.getAudioFile()) == null) {
            str = "";
        }
        MediaPlayer mediaPlayer = new MediaPlayer();
        this.mediaPlayer = mediaPlayer;
        Intrinsics.checkNotNull(mediaPlayer);
        mediaPlayer.setOnCompletionListener(new MediaPlayer.OnCompletionListener() { // from class: com.lolaspeak.lolaspeak.modules.pronunciation.interactor.PronunciationInteractor$$ExternalSyntheticLambda0
            @Override // android.media.MediaPlayer.OnCompletionListener
            public final void onCompletion(MediaPlayer mediaPlayer2) {
                PronunciationInteractor.playRecordedAudio$lambda$0(PronunciationInteractor.this, mediaPlayer2);
            }
        });
        MediaPlayer mediaPlayer2 = this.mediaPlayer;
        Intrinsics.checkNotNull(mediaPlayer2);
        mediaPlayer2.setOnErrorListener(new MediaPlayer.OnErrorListener() { // from class: com.lolaspeak.lolaspeak.modules.pronunciation.interactor.PronunciationInteractor$$ExternalSyntheticLambda1
            @Override // android.media.MediaPlayer.OnErrorListener
            public final boolean onError(MediaPlayer mediaPlayer3, int i, int i2) {
                boolean playRecordedAudio$lambda$1;
                playRecordedAudio$lambda$1 = PronunciationInteractor.playRecordedAudio$lambda$1(PronunciationInteractor.this, mediaPlayer3, i, i2);
                return playRecordedAudio$lambda$1;
            }
        });
        MediaPlayer mediaPlayer3 = this.mediaPlayer;
        Intrinsics.checkNotNull(mediaPlayer3);
        mediaPlayer3.setAudioAttributes(new AudioAttributes.Builder().setContentType(2).setUsage(1).build());
        try {
            MediaPlayer mediaPlayer4 = this.mediaPlayer;
            Intrinsics.checkNotNull(mediaPlayer4);
            mediaPlayer4.setDataSource(str);
            MediaPlayer mediaPlayer5 = this.mediaPlayer;
            Intrinsics.checkNotNull(mediaPlayer5);
            mediaPlayer5.setOnPreparedListener(new MediaPlayer.OnPreparedListener() { // from class: com.lolaspeak.lolaspeak.modules.pronunciation.interactor.PronunciationInteractor$$ExternalSyntheticLambda2
                @Override // android.media.MediaPlayer.OnPreparedListener
                public final void onPrepared(MediaPlayer mediaPlayer6) {
                    mediaPlayer6.start();
                }
            });
            MediaPlayer mediaPlayer6 = this.mediaPlayer;
            Intrinsics.checkNotNull(mediaPlayer6);
            mediaPlayer6.prepareAsync();
        } catch (IOException unused) {
        }
        this.mixpanelAnalytics.PRONUNCIATION_RECORD_LISTENED(currentPhrase.getModel().getText());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void playRecordedAudio$lambda$0(PronunciationInteractor pronunciationInteractor, MediaPlayer mediaPlayer) {
        pronunciationInteractor.presenter.setPronunciationCardSoundsEnabled(true);
        pronunciationInteractor.presenter.presentReplayButtonPlay();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean playRecordedAudio$lambda$1(PronunciationInteractor pronunciationInteractor, MediaPlayer mediaPlayer, int i, int i2) {
        pronunciationInteractor.presenter.setPronunciationCardSoundsEnabled(true);
        pronunciationInteractor.presenter.presentReplayButtonPlay();
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x0023, code lost:
    
        if (r2 != null) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0038, code lost:
    
        r4.mediaPlayer = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x003a, code lost:
    
        r2 = r4.results;
        r3 = getCurrentPhrase();
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0040, code lost:
    
        if (r3 == null) goto L31;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0042, code lost:
    
        r3 = r3.getModel();
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0046, code lost:
    
        if (r3 == null) goto L31;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0048, code lost:
    
        r1 = java.lang.Integer.valueOf(r3.getId());
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0050, code lost:
    
        r1 = r2.get(r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0056, code lost:
    
        if (r1 == null) goto L37;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0058, code lost:
    
        r1 = r1.getAudioFile();
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x005c, code lost:
    
        if (r1 != null) goto L36;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x005f, code lost:
    
        r0 = r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x0035, code lost:
    
        r2.release();
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x0033, code lost:
    
        if (r2 == null) goto L25;
     */
    @Override // com.lolaspeak.lolaspeak.modules.pronunciation.interactor.PronunciationInteractorInput
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void stopRecordedAudio() {
        /*
            r4 = this;
            java.lang.String r0 = ""
            com.lolaspeak.lolaspeak.modules.pronunciation.presenter.PronunciationPresenterInput r1 = r4.presenter
            r2 = 1
            r1.setPronunciationCardSoundsEnabled(r2)
            r1 = 0
            android.media.MediaPlayer r3 = r4.mediaPlayer     // Catch: java.lang.Throwable -> L26 java.lang.Exception -> L31
            if (r3 == 0) goto L1a
            boolean r3 = r3.isPlaying()     // Catch: java.lang.Throwable -> L26 java.lang.Exception -> L31
            if (r3 != r2) goto L1a
            android.media.MediaPlayer r2 = r4.mediaPlayer     // Catch: java.lang.Throwable -> L26 java.lang.Exception -> L31
            if (r2 == 0) goto L1a
            r2.stop()     // Catch: java.lang.Throwable -> L26 java.lang.Exception -> L31
        L1a:
            android.media.MediaPlayer r2 = r4.mediaPlayer     // Catch: java.lang.Throwable -> L26 java.lang.Exception -> L31
            if (r2 == 0) goto L21
            r2.reset()     // Catch: java.lang.Throwable -> L26 java.lang.Exception -> L31
        L21:
            android.media.MediaPlayer r2 = r4.mediaPlayer
            if (r2 == 0) goto L38
            goto L35
        L26:
            r0 = move-exception
            android.media.MediaPlayer r2 = r4.mediaPlayer
            if (r2 == 0) goto L2e
            r2.release()
        L2e:
            r4.mediaPlayer = r1
            throw r0
        L31:
            android.media.MediaPlayer r2 = r4.mediaPlayer
            if (r2 == 0) goto L38
        L35:
            r2.release()
        L38:
            r4.mediaPlayer = r1
            java.util.Map<java.lang.Integer, com.lolaspeak.lolaspeak.networking.model.pronunciation.PronunciationProgressRequestData> r2 = r4.results     // Catch: java.lang.Exception -> L60
            com.lolaspeak.lolaspeak.modules.pronunciation.model.PronunciationPhraseItem r3 = r4.getCurrentPhrase()     // Catch: java.lang.Exception -> L60
            if (r3 == 0) goto L50
            com.lolaspeak.lolaspeak.networking.model.pronunciation.PronunciationPhrase r3 = r3.getModel()     // Catch: java.lang.Exception -> L60
            if (r3 == 0) goto L50
            int r1 = r3.getId()     // Catch: java.lang.Exception -> L60
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)     // Catch: java.lang.Exception -> L60
        L50:
            java.lang.Object r1 = r2.get(r1)     // Catch: java.lang.Exception -> L60
            com.lolaspeak.lolaspeak.networking.model.pronunciation.PronunciationProgressRequestData r1 = (com.lolaspeak.lolaspeak.networking.model.pronunciation.PronunciationProgressRequestData) r1     // Catch: java.lang.Exception -> L60
            if (r1 == 0) goto L60
            java.lang.String r1 = r1.getAudioFile()     // Catch: java.lang.Exception -> L60
            if (r1 != 0) goto L5f
            goto L60
        L5f:
            r0 = r1
        L60:
            java.lang.CharSequence r0 = (java.lang.CharSequence) r0
            int r0 = r0.length()
            if (r0 != 0) goto L6e
            com.lolaspeak.lolaspeak.modules.pronunciation.presenter.PronunciationPresenterInput r4 = r4.presenter
            r4.hideReplayButton()
            goto L73
        L6e:
            com.lolaspeak.lolaspeak.modules.pronunciation.presenter.PronunciationPresenterInput r4 = r4.presenter
            r4.presentReplayButtonPlay()
        L73:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.modules.pronunciation.interactor.PronunciationInteractor.stopRecordedAudio():void");
    }

    @Override // com.lolaspeak.lolaspeak.modules.pronunciation.interactor.PronunciationInteractorInput
    public void onTranslationViewed() {
        PronunciationPhrase model;
        MixpanelAnalyticsInput mixpanelAnalyticsInput = this.mixpanelAnalytics;
        PronunciationPhraseItem currentPhrase = getCurrentPhrase();
        mixpanelAnalyticsInput.PRONUNCIATION_TRANSLATION_VIEWED((currentPhrase == null || (model = currentPhrase.getModel()) == null) ? null : model.getText());
    }

    @Override // com.lolaspeak.lolaspeak.modules.pronunciation.interactor.PronunciationInteractorInput
    public void requestNextPhrase() {
        if (this.currentPhraseIndex == this.phrases.size() - 1) {
            requestClose();
        } else {
            this.presenter.presentNextPhrase();
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.pronunciation.interactor.PronunciationInteractorInput
    public void requestPrevPhrase() {
        if (this.currentPhraseIndex > 0) {
            this.presenter.presentPrevPhrase();
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.pronunciation.interactor.PronunciationInteractorInput
    public void requestClose() {
        BuildersKt.launch(this, Dispatchers.getIO(), null, new PronunciationInteractor$requestClose$1(this, null), 2, null);
        close();
    }

    @Override // com.lolaspeak.lolaspeak.modules.pronunciation.interactor.PronunciationInteractorInput
    public void onWordClicked(String word) {
        Intrinsics.checkNotNullParameter(word, "word");
        this.presenter.presentTextToSpeech(word);
    }

    @Override // com.lolaspeak.lolaspeak.modules.pronunciation.interactor.PronunciationInteractorInput
    public void reportIssue() {
        PronunciationPhrase model;
        PronunciationPresenterInput pronunciationPresenterInput = this.presenter;
        PronunciationPhraseItem currentPhrase = getCurrentPhrase();
        pronunciationPresenterInput.presentIssueReportModal((currentPhrase == null || (model = currentPhrase.getModel()) == null) ? 0 : model.getId());
    }

    @Override // com.lolaspeak.lolaspeak.modules.pronunciation.interactor.PronunciationInteractorInput
    public void requestDifficulty(boolean isBeginnerModel) {
        this.localStorage.setIsBeginnerModel(isBeginnerModel);
        this.pronunciationService.setIsBeginnerModel(isBeginnerModel);
        this.presenter.presentDifficulty(this.localStorage.getIsBeginnerModel());
    }

    @Override // com.lolaspeak.lolaspeak.modules.pronunciation.interactor.PronunciationInteractorInput
    public void requestDifficultyWizardClose() {
        this.presenter.presentTooDifficultWizard(false);
    }

    @Override // com.lolaspeak.lolaspeak.modules.pronunciation.interactor.PronunciationInteractorInput
    public void requestNormalDifficultyWizard() {
        requestDifficultyWizardClose();
        requestDifficulty(true);
    }

    @Override // com.lolaspeak.lolaspeak.modules.pronunciation.interactor.PronunciationInteractorInput
    public void requestPronunciationDetails() {
        List<Float> emptyList;
        int sensitivity;
        PronunciationPhraseItem currentPhrase = getCurrentPhrase();
        if (currentPhrase == null) {
            return;
        }
        PronunciationProgressRequestData pronunciationProgressRequestData = this.results.get(Integer.valueOf(currentPhrase.getModel().getId()));
        if (pronunciationProgressRequestData == null || (emptyList = pronunciationProgressRequestData.getPhonemesProbabilities()) == null) {
            emptyList = CollectionsKt.emptyList();
        }
        List<Float> list = emptyList;
        if (Intrinsics.areEqual(pronunciationProgressRequestData != null ? pronunciationProgressRequestData.getEnglishLevel() : null, EnglishLevel.INTERMEDIATE.toString())) {
            sensitivity = this.pronunciationSettings.getBeginnerSensitivity();
        } else {
            sensitivity = this.pronunciationSettings.getSensitivity();
        }
        this.presenter.presentPronunciationDetails(currentPhrase.getModel().getText(), currentPhrase.getModel().getId(), StringExtKt.getCleaned(currentPhrase.getModel().getTranscription()), list, sensitivity, new ArrayList<>(this.globalTranscriptionElements));
    }

    @Override // com.lolaspeak.lolaspeak.modules.pronunciation.interactor.PronunciationInteractorInput
    public void requestFavoritesAdd(WordsCollectionKind wordsCollectionKind, int wordsUserPackId) {
        FavoritesWordsAddedSource favoritesWordsAddedSource;
        Intrinsics.checkNotNullParameter(wordsCollectionKind, "wordsCollectionKind");
        PronunciationPhraseItem currentPhrase = getCurrentPhrase();
        if (currentPhrase == null) {
            return;
        }
        int i = WhenMappings.$EnumSwitchMapping$1[this.source.ordinal()];
        if (i == 1) {
            favoritesWordsAddedSource = FavoritesWordsAddedSource.JOURNEY_PRONUNCIATION;
        } else if (i == 2 || i == 3 || i == 4) {
            favoritesWordsAddedSource = FavoritesWordsAddedSource.SPEAK_PRONUNCIATION;
        } else {
            favoritesWordsAddedSource = FavoritesWordsAddedSource.SPEAK_EPISODE_PRONUNCIATION;
        }
        this.presenter.presentFavoritesAdd(currentPhrase.getModel().getId(), currentPhrase.getModel().getText(), currentPhrase.getModel().getTranslation(), favoritesWordsAddedSource, this.packId, this.episodeId, wordsCollectionKind, wordsUserPackId);
    }

    @Override // com.lolaspeak.lolaspeak.modules.pronunciation.interactor.PronunciationInteractorInput
    public void requestWordsCollectionSelector() {
        this.presenter.presentWordsCollectionSelector();
    }
}
