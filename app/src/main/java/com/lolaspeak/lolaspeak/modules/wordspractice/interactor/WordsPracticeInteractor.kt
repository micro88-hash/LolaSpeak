package com.lolaspeak.lolaspeak.modules.wordspractice.interactor;

import com.lolaspeak.lolaspeak.extensions.StringExtKt;
import com.lolaspeak.lolaspeak.modules.languages.helpers.UserLanguageHelper;
import com.lolaspeak.lolaspeak.modules.words.model.WordsCollectionKind;
import com.lolaspeak.lolaspeak.modules.wordspractice.model.WordAudioItem;
import com.lolaspeak.lolaspeak.modules.wordspractice.model.WordsPracticeItem;
import com.lolaspeak.lolaspeak.modules.wordspractice.model.WordsPracticeItemKind;
import com.lolaspeak.lolaspeak.modules.wordspractice.model.WordsPracticeItemResult;
import com.lolaspeak.lolaspeak.modules.wordspractice.networking.WordsPracticeNetworkingInput;
import com.lolaspeak.lolaspeak.modules.wordspractice.presenter.WordsPracticePresenterInput;
import com.lolaspeak.lolaspeak.networking.model.grammar.GrammarNextPractice;
import com.lolaspeak.lolaspeak.networking.model.journey.JourneyWordsProgressRequest;
import com.lolaspeak.lolaspeak.networking.model.practice.WordIndex;
import com.lolaspeak.lolaspeak.networking.model.words.practice.WordsPracticeItemData;
import com.lolaspeak.lolaspeak.services.analytics.internal_v2.InternalAnalyticsV2Input;
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.MixpanelAnalyticsInput;
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.model.Source;
import com.lolaspeak.lolaspeak.services.grammar.GrammarServiceType;
import com.lolaspeak.lolaspeak.services.localstorage.LocalStorageInput;
import com.lolaspeak.lolaspeak.services.recognizer.RecognizerInput;
import com.lolaspeak.lolaspeak.services.remoteconfig.RemoteConfigServiceInput;
import com.lolaspeak.lolaspeak.services.remoteconfig.model.PronunciationSettings;
import com.lolaspeak.lolaspeak.services.user.User;
import com.lolaspeak.lolaspeak.services.user.UserInput;
import io.sentry.SentryBaseEvent;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* compiled from: WordsPracticeInteractor.kt */
@Metadata(d1 = {"\u0000À\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010#\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u00012\u00020\u0002B\u009d\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\u0006\u0010\r\u001a\u00020\u000e\u0012\u0006\u0010\u000f\u001a\u00020\u0010\u0012\u0006\u0010\u0011\u001a\u00020\u0012\u0012\u0006\u0010\u0013\u001a\u00020\u0014\u0012\u0006\u0010\u0015\u001a\u00020\u0016\u0012\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00160\u0018\u0012\u0006\u0010\u0019\u001a\u00020\u001a\u0012\u0006\u0010\u001b\u001a\u00020\u0016\u0012\u0006\u0010\u001c\u001a\u00020\u0016\u0012\u0006\u0010\u001d\u001a\u00020\u001a\u0012\u0006\u0010\u001e\u001a\u00020\u0016\u0012\u0006\u0010\u001f\u001a\u00020\u0016\u0012\u0006\u0010 \u001a\u00020!¢\u0006\u0004\b\"\u0010#J\b\u0010D\u001a\u00020EH\u0016J\b\u0010F\u001a\u00020EH\u0016J\u0010\u0010G\u001a\u00020E2\u0006\u0010H\u001a\u00020IH\u0016J\b\u0010J\u001a\u00020EH\u0002J\b\u0010K\u001a\u00020\u001aH\u0002J\b\u0010L\u001a\u00020EH\u0002J\b\u0010M\u001a\u00020EH\u0016J\b\u0010N\u001a\u00020EH\u0016J\u0010\u0010O\u001a\u00020E2\u0006\u0010P\u001a\u00020\u001aH\u0016J\b\u0010Q\u001a\u00020EH\u0016J\b\u0010R\u001a\u00020EH\u0002J\b\u0010S\u001a\u00020EH\u0016J\b\u0010T\u001a\u00020EH\u0016J\b\u0010U\u001a\u00020EH\u0016J\b\u0010V\u001a\u00020EH\u0016J\b\u0010W\u001a\u00020EH\u0016J\b\u0010X\u001a\u00020EH\u0002J\b\u0010Y\u001a\u00020EH\u0002J\b\u0010Z\u001a\u00020EH\u0002J\u0010\u0010[\u001a\u00020E2\u0006\u0010\\\u001a\u00020]H\u0016J\u0010\u0010^\u001a\u00020E2\u0006\u0010_\u001a\u00020`H\u0016J\b\u0010a\u001a\u00020EH\u0016J\b\u0010b\u001a\u00020EH\u0016J\u0016\u0010c\u001a\u00020E2\f\u0010d\u001a\b\u0012\u0004\u0012\u00020\u00160\u0018H\u0016J\b\u0010e\u001a\u00020EH\u0016J\b\u0010f\u001a\u00020EH\u0016J\b\u0010g\u001a\u00020EH\u0016J\b\u0010h\u001a\u00020EH\u0016J\b\u0010i\u001a\u00020EH\u0016J\b\u0010j\u001a\u00020EH\u0016J\b\u0010k\u001a\u00020EH\u0016J\b\u0010l\u001a\u00020EH\u0002J\b\u0010m\u001a\u00020\u001aH\u0002J\u0010\u0010n\u001a\u00020%2\u0006\u0010o\u001a\u00020\u001aH\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0014X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0016X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00160\u0018X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u001aX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u0016X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u0016X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\u001aX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\u0016X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001f\u001a\u00020\u0016X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010 \u001a\u00020!X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010$\u001a\u00020%X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010&\u001a\u00020'X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010(\u001a\u00020)X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010*\u001a\u00020\u001aX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010+\u001a\b\u0012\u0004\u0012\u00020,0\u0018X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010-\u001a\u00020.X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010/\u001a\u00020.X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u00100\u001a\u00020.X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u00101\u001a\u00020.X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u00102\u001a\u00020\u0016X\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u00103\u001a\u0004\u0018\u00010,8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b4\u00105R\u0014\u00106\u001a\b\u0012\u0004\u0012\u00020\u001607X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u00108\u001a\b\u0012\u0004\u0012\u00020\u001607X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u00109\u001a\u00020\u0016X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010:\u001a\u00020\u0016X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010;\u001a\u00020\u0016X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010<\u001a\u00020\u001aX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010=\u001a\b\u0012\u0004\u0012\u00020\u001607X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010>\u001a\u0004\u0018\u00010?X\u0082\u000e¢\u0006\u0002\n\u0000R\u0012\u0010@\u001a\u0004\u0018\u00010\u0016X\u0082\u000e¢\u0006\u0004\n\u0002\u0010AR\u0010\u0010B\u001a\u0004\u0018\u00010CX\u0082\u000e¢\u0006\u0002\n\u0000R\u0012\u0010p\u001a\u00020qX\u0096\u0005¢\u0006\u0006\u001a\u0004\br\u0010s¨\u0006t"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/wordspractice/interactor/WordsPracticeInteractor;", "Lcom/lolaspeak/lolaspeak/modules/wordspractice/interactor/WordsPracticeInteractorInput;", "Lkotlinx/coroutines/CoroutineScope;", "presenter", "Lcom/lolaspeak/lolaspeak/modules/wordspractice/presenter/WordsPracticePresenterInput;", "mixpanelAnalytics", "Lcom/lolaspeak/lolaspeak/services/analytics/mixpanel/MixpanelAnalyticsInput;", "internalAnalyticsV2", "Lcom/lolaspeak/lolaspeak/services/analytics/internal_v2/InternalAnalyticsV2Input;", "wordsPracticeNetworking", "Lcom/lolaspeak/lolaspeak/modules/wordspractice/networking/WordsPracticeNetworkingInput;", "localStorage", "Lcom/lolaspeak/lolaspeak/services/localstorage/LocalStorageInput;", "recognizer", "Lcom/lolaspeak/lolaspeak/services/recognizer/RecognizerInput;", "grammarService", "Lcom/lolaspeak/lolaspeak/services/grammar/GrammarServiceType;", "remoteConfigService", "Lcom/lolaspeak/lolaspeak/services/remoteconfig/RemoteConfigServiceInput;", "wordsCollectionKind", "Lcom/lolaspeak/lolaspeak/modules/words/model/WordsCollectionKind;", "packId", "", "words", "", "difficulty", "", "wordsCount", "journeyItemId", "journeyWordsType", "grammarTopicId", "grammarProgramId", "source", "Lcom/lolaspeak/lolaspeak/services/analytics/mixpanel/model/Source;", "<init>", "(Lcom/lolaspeak/lolaspeak/modules/wordspractice/presenter/WordsPracticePresenterInput;Lcom/lolaspeak/lolaspeak/services/analytics/mixpanel/MixpanelAnalyticsInput;Lcom/lolaspeak/lolaspeak/services/analytics/internal_v2/InternalAnalyticsV2Input;Lcom/lolaspeak/lolaspeak/modules/wordspractice/networking/WordsPracticeNetworkingInput;Lcom/lolaspeak/lolaspeak/services/localstorage/LocalStorageInput;Lcom/lolaspeak/lolaspeak/services/recognizer/RecognizerInput;Lcom/lolaspeak/lolaspeak/services/grammar/GrammarServiceType;Lcom/lolaspeak/lolaspeak/services/remoteconfig/RemoteConfigServiceInput;Lcom/lolaspeak/lolaspeak/modules/words/model/WordsCollectionKind;ILjava/util/List;Ljava/lang/String;IILjava/lang/String;IILcom/lolaspeak/lolaspeak/services/analytics/mixpanel/model/Source;)V", "nextItemDelay", "", "user", "Lcom/lolaspeak/lolaspeak/services/user/UserInput;", "pronunciationSettings", "Lcom/lolaspeak/lolaspeak/services/remoteconfig/model/PronunciationSettings;", "practiceSessionId", "practiceItems", "Lcom/lolaspeak/lolaspeak/modules/wordspractice/model/WordsPracticeItem;", "closeModuleRequested", "Ljava/util/concurrent/atomic/AtomicBoolean;", "networkRequestInProgress", "counterIsVisible", "itemsAreReady", "currentPracticeItemIndex", "currentPracticeItem", "getCurrentPracticeItem", "()Lcom/lolaspeak/lolaspeak/modules/wordspractice/model/WordsPracticeItem;", "correctAnswerIds", "", "allAnswerIds", "wordsLearnedBeforePractice", "wordsInProgressBeforePractice", "repetitionStartIndex", "lastRecognizedText", "recognizedIndices", "nextPractice", "Lcom/lolaspeak/lolaspeak/networking/model/grammar/GrammarNextPractice;", "theoryId", "Ljava/lang/Integer;", "initializationJob", "Lkotlinx/coroutines/Job;", "checkSecondLanguage", "", "initialize", "onPermissionResult", "granted", "", "startPractice", "getJourneyWordsTypeForAnalytics", "setRecognizerListener", "startRecognition", "stopRecognition", "preformExtraRecognition", "filepath", "close", "stopPlayingAllAudio", "reportIssue", "notifyItemsReady", "notifyCounterClosed", "checkCurrentItem", "requestNextItem", "finishPractice", "showRewardScreen", "showCurrentPracticeItem", "processWordsPracticeResult", "result", "Lcom/lolaspeak/lolaspeak/modules/wordspractice/model/WordsPracticeItemResult;", "requestWordAudio", "wordAudioItem", "Lcom/lolaspeak/lolaspeak/modules/wordspractice/model/WordAudioItem;", "requestWordAudioDone", "requestSpacedRepetition", "closeAfterReward", "completedIds", "onDestroy", "requestCantSpeakHint", "doNotShowSpeakItems", "requestClose", "tryAgainFromReward", "requestNextPractice", "requestTheory", "resetPractice", "getTextForRecognition", "calculateRecognitionTimeout", "text", "coroutineContext", "Lkotlin/coroutines/CoroutineContext;", "getCoroutineContext", "()Lkotlin/coroutines/CoroutineContext;", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class WordsPracticeInteractor implements WordsPracticeInteractorInput, CoroutineScope {
    private final /* synthetic */ CoroutineScope $$delegate_0;
    private final Set<Integer> allAnswerIds;
    private final AtomicBoolean closeModuleRequested;
    private final Set<Integer> correctAnswerIds;
    private final AtomicBoolean counterIsVisible;
    private int currentPracticeItemIndex;
    private final String difficulty;
    private final int grammarProgramId;
    private final GrammarServiceType grammarService;
    private final int grammarTopicId;
    private Job initializationJob;
    private final InternalAnalyticsV2Input internalAnalyticsV2;
    private final AtomicBoolean itemsAreReady;
    private final int journeyItemId;
    private final String journeyWordsType;
    private String lastRecognizedText;
    private final LocalStorageInput localStorage;
    private final MixpanelAnalyticsInput mixpanelAnalytics;
    private final AtomicBoolean networkRequestInProgress;
    private final long nextItemDelay;
    private GrammarNextPractice nextPractice;
    private final int packId;
    private List<WordsPracticeItem> practiceItems;
    private final String practiceSessionId;
    private final WordsPracticePresenterInput presenter;
    private final PronunciationSettings pronunciationSettings;
    private final Set<Integer> recognizedIndices;
    private final RecognizerInput recognizer;
    private int repetitionStartIndex;
    private final Source source;
    private Integer theoryId;
    private final UserInput user;
    private final List<Integer> words;
    private final WordsCollectionKind wordsCollectionKind;
    private final int wordsCount;
    private int wordsInProgressBeforePractice;
    private int wordsLearnedBeforePractice;
    private final WordsPracticeNetworkingInput wordsPracticeNetworking;

    /* compiled from: WordsPracticeInteractor.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[WordsPracticeItemKind.values().length];
            try {
                iArr[WordsPracticeItemKind.READ_SPEAK.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[WordsPracticeItemKind.TRANSLATE_SPEAK.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    @Override // kotlinx.coroutines.CoroutineScope
    public CoroutineContext getCoroutineContext() {
        return this.$$delegate_0.getCoroutineContext();
    }

    public WordsPracticeInteractor(WordsPracticePresenterInput presenter, MixpanelAnalyticsInput mixpanelAnalytics, InternalAnalyticsV2Input internalAnalyticsV2, WordsPracticeNetworkingInput wordsPracticeNetworking, LocalStorageInput localStorage, RecognizerInput recognizer, GrammarServiceType grammarService, RemoteConfigServiceInput remoteConfigService, WordsCollectionKind wordsCollectionKind, int i, List<Integer> words, String difficulty, int i2, int i3, String journeyWordsType, int i4, int i5, Source source) {
        Intrinsics.checkNotNullParameter(presenter, "presenter");
        Intrinsics.checkNotNullParameter(mixpanelAnalytics, "mixpanelAnalytics");
        Intrinsics.checkNotNullParameter(internalAnalyticsV2, "internalAnalyticsV2");
        Intrinsics.checkNotNullParameter(wordsPracticeNetworking, "wordsPracticeNetworking");
        Intrinsics.checkNotNullParameter(localStorage, "localStorage");
        Intrinsics.checkNotNullParameter(recognizer, "recognizer");
        Intrinsics.checkNotNullParameter(grammarService, "grammarService");
        Intrinsics.checkNotNullParameter(remoteConfigService, "remoteConfigService");
        Intrinsics.checkNotNullParameter(wordsCollectionKind, "wordsCollectionKind");
        Intrinsics.checkNotNullParameter(words, "words");
        Intrinsics.checkNotNullParameter(difficulty, "difficulty");
        Intrinsics.checkNotNullParameter(journeyWordsType, "journeyWordsType");
        Intrinsics.checkNotNullParameter(source, "source");
        this.$$delegate_0 = CoroutineScopeKt.MainScope();
        this.presenter = presenter;
        this.mixpanelAnalytics = mixpanelAnalytics;
        this.internalAnalyticsV2 = internalAnalyticsV2;
        this.wordsPracticeNetworking = wordsPracticeNetworking;
        this.localStorage = localStorage;
        this.recognizer = recognizer;
        this.grammarService = grammarService;
        this.wordsCollectionKind = wordsCollectionKind;
        this.packId = i;
        this.words = words;
        this.difficulty = difficulty;
        this.wordsCount = i2;
        this.journeyItemId = i3;
        this.journeyWordsType = journeyWordsType;
        this.grammarTopicId = i4;
        this.grammarProgramId = i5;
        this.source = source;
        this.nextItemDelay = 800L;
        this.user = new User();
        this.pronunciationSettings = remoteConfigService.getPronunciationSettings();
        String uuid = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(uuid, "toString(...)");
        this.practiceSessionId = uuid;
        this.practiceItems = CollectionsKt.emptyList();
        this.closeModuleRequested = new AtomicBoolean(false);
        this.networkRequestInProgress = new AtomicBoolean(false);
        this.counterIsVisible = new AtomicBoolean(true);
        this.itemsAreReady = new AtomicBoolean(false);
        this.correctAnswerIds = new LinkedHashSet();
        this.allAnswerIds = new LinkedHashSet();
        this.repetitionStartIndex = -1;
        this.lastRecognizedText = "";
        this.recognizedIndices = new LinkedHashSet();
    }

    private final WordsPracticeItem getCurrentPracticeItem() {
        return (WordsPracticeItem) CollectionsKt.getOrNull(this.practiceItems, this.currentPracticeItemIndex);
    }

    @Override // com.lolaspeak.lolaspeak.modules.wordspractice.interactor.WordsPracticeInteractorInput
    public void checkSecondLanguage() {
        boolean z;
        if (Intrinsics.areEqual(this.localStorage.getCurrentLanguage(), UserLanguageHelper.ENG_LANG_CODE)) {
            String secondLanguage = this.localStorage.getSecondLanguage();
            Intrinsics.checkNotNullExpressionValue(secondLanguage, "getSecondLanguage(...)");
            if (secondLanguage.length() == 0) {
                z = true;
                if (this.grammarTopicId == 0 && z && !this.localStorage.getSecondLanguageGrammarShown(this.user.getId())) {
                    this.localStorage.setSecondLanguageGrammarShown(this.user.getId(), true);
                    this.presenter.presentLanguagesScreen();
                    return;
                } else if (!z && !this.localStorage.getSecondLanguageWordsShown(this.user.getId())) {
                    this.localStorage.setSecondLanguageWordsShown(this.user.getId(), true);
                    this.presenter.presentLanguagesScreen();
                    return;
                } else {
                    initialize();
                }
            }
        }
        z = false;
        if (this.grammarTopicId == 0) {
        }
        if (!z) {
        }
        initialize();
    }

    @Override // com.lolaspeak.lolaspeak.modules.wordspractice.interactor.WordsPracticeInteractorInput
    public void initialize() {
        Job launch$default;
        this.presenter.presentCounter();
        setRecognizerListener();
        launch$default = BuildersKt.launch(this, Dispatchers.getIO(), null, new WordsPracticeInteractor$initialize$1(this, null), 2, null);
        this.initializationJob = launch$default;
    }

    @Override // com.lolaspeak.lolaspeak.modules.wordspractice.interactor.WordsPracticeInteractorInput
    public void onPermissionResult(boolean granted) {
        if (!granted) {
            List<WordsPracticeItem> list = this.practiceItems;
            ArrayList arrayList = new ArrayList();
            for (Object obj : list) {
                WordsPracticeItem wordsPracticeItem = (WordsPracticeItem) obj;
                if (wordsPracticeItem.getKind() != WordsPracticeItemKind.READ_SPEAK && wordsPracticeItem.getKind() != WordsPracticeItemKind.TRANSLATE_SPEAK) {
                    arrayList.add(obj);
                }
            }
            this.practiceItems = arrayList;
        }
        startPractice();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void startPractice() {
        this.presenter.presentTheoryButtonState(this.theoryId != null);
        this.presenter.presentWordsPracticeItems(this.practiceItems);
        BuildersKt.launch(this, Dispatchers.getIO(), null, new WordsPracticeInteractor$startPractice$1(this, null), 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String getJourneyWordsTypeForAnalytics() {
        String str = this.journeyWordsType;
        return Intrinsics.areEqual(str, JourneyWordsProgressRequest.TYPE_WORDS) ? "new" : Intrinsics.areEqual(str, JourneyWordsProgressRequest.TYPE_WORDS_IN_PROGRESS) ? "review" : "";
    }

    private final void setRecognizerListener() {
        this.recognizer.setListener(new RecognizerInput.Callback() { // from class: com.lolaspeak.lolaspeak.modules.wordspractice.interactor.WordsPracticeInteractor$setRecognizerListener$1
            @Override // com.lolaspeak.lolaspeak.services.recognizer.RecognizerInput.Callback
            public void onRecognitionStart() {
            }

            @Override // com.lolaspeak.lolaspeak.services.recognizer.RecognizerInput.Callback
            public void onRecognized(int index, String hypothesis) {
                int i;
                Set set;
                int i2;
                String textForRecognition;
                WordsPracticePresenterInput wordsPracticePresenterInput;
                int i3;
                Set set2;
                int i4;
                WordsPracticePresenterInput wordsPracticePresenterInput2;
                int i5;
                Intrinsics.checkNotNullParameter(hypothesis, "hypothesis");
                i = WordsPracticeInteractor.this.currentPracticeItemIndex;
                if (i == index) {
                    set = WordsPracticeInteractor.this.recognizedIndices;
                    i2 = WordsPracticeInteractor.this.currentPracticeItemIndex;
                    if (set.contains(Integer.valueOf(i2))) {
                        return;
                    }
                    WordsPracticeInteractor.this.lastRecognizedText = hypothesis;
                    textForRecognition = WordsPracticeInteractor.this.getTextForRecognition();
                    List<WordIndex> recognizedWordsIndices$default = StringExtKt.getRecognizedWordsIndices$default(textForRecognition, hypothesis, null, 2, null);
                    wordsPracticePresenterInput = WordsPracticeInteractor.this.presenter;
                    i3 = WordsPracticeInteractor.this.currentPracticeItemIndex;
                    wordsPracticePresenterInput.presentRecognitionResult(i3, textForRecognition, hypothesis, recognizedWordsIndices$default);
                    if (recognizedWordsIndices$default.size() == StringsKt.split$default((CharSequence) StringsKt.trim((CharSequence) textForRecognition).toString(), new String[]{" "}, false, 0, 6, (Object) null).toArray(new String[0]).length) {
                        set2 = WordsPracticeInteractor.this.recognizedIndices;
                        i4 = WordsPracticeInteractor.this.currentPracticeItemIndex;
                        set2.add(Integer.valueOf(i4));
                        wordsPracticePresenterInput2 = WordsPracticeInteractor.this.presenter;
                        i5 = WordsPracticeInteractor.this.currentPracticeItemIndex;
                        wordsPracticePresenterInput2.presentRecognitionProcessing(i5);
                        WordsPracticeInteractor.this.stopRecognition();
                    }
                }
            }

            @Override // com.lolaspeak.lolaspeak.services.recognizer.RecognizerInput.Callback
            public void onFinalResult(int index, String hypothesis) {
                int i;
                int i2;
                WordsPracticePresenterInput wordsPracticePresenterInput;
                int i3;
                Set set;
                int i4;
                String textForRecognition;
                WordsPracticePresenterInput wordsPracticePresenterInput2;
                int i5;
                Intrinsics.checkNotNullParameter(hypothesis, "hypothesis");
                i = WordsPracticeInteractor.this.currentPracticeItemIndex;
                if (i == index) {
                    set = WordsPracticeInteractor.this.recognizedIndices;
                    i4 = WordsPracticeInteractor.this.currentPracticeItemIndex;
                    if (!set.contains(Integer.valueOf(i4))) {
                        WordsPracticeInteractor.this.lastRecognizedText = hypothesis;
                        textForRecognition = WordsPracticeInteractor.this.getTextForRecognition();
                        List<WordIndex> recognizedWordsIndices$default = StringExtKt.getRecognizedWordsIndices$default(textForRecognition, hypothesis, null, 2, null);
                        wordsPracticePresenterInput2 = WordsPracticeInteractor.this.presenter;
                        i5 = WordsPracticeInteractor.this.currentPracticeItemIndex;
                        wordsPracticePresenterInput2.presentRecognitionResult(i5, textForRecognition, hypothesis, recognizedWordsIndices$default);
                    }
                }
                i2 = WordsPracticeInteractor.this.currentPracticeItemIndex;
                if (i2 == index) {
                    wordsPracticePresenterInput = WordsPracticeInteractor.this.presenter;
                    i3 = WordsPracticeInteractor.this.currentPracticeItemIndex;
                    wordsPracticePresenterInput.presentFinalRecognitionResult(i3);
                }
            }

            @Override // com.lolaspeak.lolaspeak.services.recognizer.RecognizerInput.Callback
            public void onFileRecorded(int index, String filepath) {
                WordsPracticePresenterInput wordsPracticePresenterInput;
                int i;
                Intrinsics.checkNotNullParameter(filepath, "filepath");
                wordsPracticePresenterInput = WordsPracticeInteractor.this.presenter;
                i = WordsPracticeInteractor.this.currentPracticeItemIndex;
                wordsPracticePresenterInput.presentRecordingFinished(i, filepath);
            }

            @Override // com.lolaspeak.lolaspeak.services.recognizer.RecognizerInput.Callback
            public void onError(String error) {
                WordsPracticePresenterInput wordsPracticePresenterInput;
                int i;
                Intrinsics.checkNotNullParameter(error, "error");
                wordsPracticePresenterInput = WordsPracticeInteractor.this.presenter;
                i = WordsPracticeInteractor.this.currentPracticeItemIndex;
                wordsPracticePresenterInput.presentRecognitionError(i);
            }

            @Override // com.lolaspeak.lolaspeak.services.recognizer.RecognizerInput.Callback
            public void onUserIsSpeaking(boolean isSpeaking) {
                WordsPracticePresenterInput wordsPracticePresenterInput;
                int i;
                wordsPracticePresenterInput = WordsPracticeInteractor.this.presenter;
                i = WordsPracticeInteractor.this.currentPracticeItemIndex;
                wordsPracticePresenterInput.presentUserIsSpeaking(i, isSpeaking);
            }

            @Override // com.lolaspeak.lolaspeak.services.recognizer.RecognizerInput.Callback
            public void onUserSpeechAmplitude(int amplitude) {
                WordsPracticePresenterInput wordsPracticePresenterInput;
                int i;
                wordsPracticePresenterInput = WordsPracticeInteractor.this.presenter;
                i = WordsPracticeInteractor.this.currentPracticeItemIndex;
                wordsPracticePresenterInput.presentUserSpeechAmplitude(i, amplitude);
            }
        });
    }

    @Override // com.lolaspeak.lolaspeak.modules.wordspractice.interactor.WordsPracticeInteractorInput
    public void startRecognition() {
        this.presenter.presentBottomGradient(false, false);
        this.presenter.presentNextButtonState(false);
        this.lastRecognizedText = "";
        String textForRecognition = getTextForRecognition();
        this.recognizer.start(this.currentPracticeItemIndex, textForRecognition, calculateRecognitionTimeout(textForRecognition), this.pronunciationSettings.getEndOfSpeechTimeout(), true);
    }

    @Override // com.lolaspeak.lolaspeak.modules.wordspractice.interactor.WordsPracticeInteractorInput
    public void stopRecognition() {
        this.recognizer.stop();
    }

    @Override // com.lolaspeak.lolaspeak.modules.wordspractice.interactor.WordsPracticeInteractorInput
    public void preformExtraRecognition(String filepath) {
        Intrinsics.checkNotNullParameter(filepath, "filepath");
        this.lastRecognizedText = "";
        BuildersKt.launch(this, Dispatchers.getIO(), null, new WordsPracticeInteractor$preformExtraRecognition$1(this, filepath, null), 2, null);
    }

    @Override // com.lolaspeak.lolaspeak.modules.wordspractice.interactor.WordsPracticeInteractorInput
    public void close() {
        Job job = this.initializationJob;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        stopPlayingAllAudio();
        this.presenter.releaseResources();
        if (this.networkRequestInProgress.get()) {
            this.closeModuleRequested.set(true);
            this.presenter.showLoader();
        } else {
            this.presenter.close();
        }
    }

    private final void stopPlayingAllAudio() {
        this.presenter.stopAudio();
        this.presenter.stopCongratulationAudio();
    }

    @Override // com.lolaspeak.lolaspeak.modules.wordspractice.interactor.WordsPracticeInteractorInput
    public void reportIssue() {
        WordsPracticeItem currentPracticeItem = getCurrentPracticeItem();
        if (currentPracticeItem != null) {
            if (this.grammarTopicId != 0) {
                this.presenter.presentGrammarIssueReportModal(currentPracticeItem.getId());
            } else {
                this.presenter.presentWordsIssueReportModal(currentPracticeItem.getData().getCorrectId(), currentPracticeItem.getKind().name(), currentPracticeItem.getContentString(this.lastRecognizedText));
            }
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.wordspractice.interactor.WordsPracticeInteractorInput
    public void notifyItemsReady() {
        this.presenter.hideLoader();
        this.itemsAreReady.set(true);
        if (this.counterIsVisible.get()) {
            return;
        }
        showCurrentPracticeItem();
    }

    @Override // com.lolaspeak.lolaspeak.modules.wordspractice.interactor.WordsPracticeInteractorInput
    public void notifyCounterClosed() {
        this.counterIsVisible.set(false);
        if (this.itemsAreReady.get()) {
            showCurrentPracticeItem();
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.wordspractice.interactor.WordsPracticeInteractorInput
    public void checkCurrentItem() {
        this.presenter.presentPracticeItemCheck(this.currentPracticeItemIndex);
    }

    @Override // com.lolaspeak.lolaspeak.modules.wordspractice.interactor.WordsPracticeInteractorInput
    public void requestNextItem() {
        this.currentPracticeItemIndex++;
        this.lastRecognizedText = "";
        stopPlayingAllAudio();
        this.presenter.presentBottomGradient(false, false);
        if (this.currentPracticeItemIndex < this.practiceItems.size()) {
            if (this.currentPracticeItemIndex == this.repetitionStartIndex) {
                this.presenter.presentSpacedRepetitionModal(true);
                return;
            } else {
                showCurrentPracticeItem();
                return;
            }
        }
        finishPractice();
    }

    private final void finishPractice() {
        this.presenter.presentNextButtonState(false);
        this.localStorage.setWordsPracticeCount(this.user.getId(), this.localStorage.getWordsPracticeCount(this.user.getId()) + 1);
        BuildersKt.launch(this, Dispatchers.getIO(), null, new WordsPracticeInteractor$finishPractice$1(this, null), 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void showRewardScreen() {
        if (!this.practiceItems.isEmpty()) {
            List<WordsPracticeItem> list = this.practiceItems;
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(Integer.valueOf(((WordsPracticeItem) it.next()).getData().getCorrectId()));
            }
            ArrayList arrayList2 = arrayList;
            if (this.grammarTopicId != 0) {
                this.mixpanelAnalytics.GRAMMAR_VIEW_EXERCISES_RESULT();
                this.presenter.presentGrammarRewardScreen(MathKt.roundToInt((this.correctAnswerIds.size() / this.practiceItems.size()) * 100), this.nextPractice != null);
                return;
            } else {
                this.presenter.presentRewardScreen(arrayList2, this.correctAnswerIds.size(), this.practiceItems.size(), this.wordsLearnedBeforePractice, this.wordsInProgressBeforePractice);
                this.mixpanelAnalytics.WORDS_VIEW_DAILY_PRACTICE_RESULT(this.difficulty, CollectionsKt.distinct(arrayList2).size(), this.source, getJourneyWordsTypeForAnalytics());
                return;
            }
        }
        close();
    }

    private final void showCurrentPracticeItem() {
        this.presenter.presentNextButtonState(false);
        this.presenter.presentPracticeItem(this.currentPracticeItemIndex);
    }

    @Override // com.lolaspeak.lolaspeak.modules.wordspractice.interactor.WordsPracticeInteractorInput
    public void processWordsPracticeResult(WordsPracticeItemResult result) {
        Intrinsics.checkNotNullParameter(result, "result");
        this.presenter.presentBottomGradient(true, result.isCorrect());
        if (result.isCorrect()) {
            this.correctAnswerIds.add(Integer.valueOf(this.currentPracticeItemIndex));
            this.presenter.playCongratulationAudio();
            BuildersKt.launch(this, Dispatchers.getMain(), null, new WordsPracticeInteractor$processWordsPracticeResult$1(this, null), 2, null);
        } else {
            this.correctAnswerIds.remove(Integer.valueOf(this.currentPracticeItemIndex));
            this.presenter.presentNextButtonState(true);
        }
        this.allAnswerIds.add(Integer.valueOf(this.currentPracticeItemIndex));
        this.networkRequestInProgress.set(true);
        BuildersKt.launch(this, Dispatchers.getIO(), null, new WordsPracticeInteractor$processWordsPracticeResult$2(this, result, null), 2, null);
    }

    @Override // com.lolaspeak.lolaspeak.modules.wordspractice.interactor.WordsPracticeInteractorInput
    public void requestWordAudio(WordAudioItem wordAudioItem) {
        Intrinsics.checkNotNullParameter(wordAudioItem, "wordAudioItem");
        String audio = wordAudioItem.getAudio();
        if (audio == null || audio.length() == 0) {
            this.presenter.presentTextToSpeech(wordAudioItem.getText());
        } else {
            this.presenter.presentVoiceOver(wordAudioItem.getAudio());
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.wordspractice.interactor.WordsPracticeInteractorInput
    public void requestWordAudioDone() {
        this.presenter.presentWordAudioDone();
    }

    @Override // com.lolaspeak.lolaspeak.modules.wordspractice.interactor.WordsPracticeInteractorInput
    public void requestSpacedRepetition() {
        this.presenter.presentSpacedRepetitionModal(false);
        showCurrentPracticeItem();
    }

    @Override // com.lolaspeak.lolaspeak.modules.wordspractice.interactor.WordsPracticeInteractorInput
    public void closeAfterReward(List<Integer> completedIds) {
        Intrinsics.checkNotNullParameter(completedIds, "completedIds");
        BuildersKt.launch(this, Dispatchers.getIO(), null, new WordsPracticeInteractor$closeAfterReward$1(this, completedIds, null), 2, null);
        this.presenter.presentActivityPackIdAndWordsResult(this.packId, this.words);
        close();
    }

    @Override // com.lolaspeak.lolaspeak.modules.wordspractice.interactor.WordsPracticeInteractorInput
    public void onDestroy() {
        this.recognizer.destroy();
    }

    @Override // com.lolaspeak.lolaspeak.modules.wordspractice.interactor.WordsPracticeInteractorInput
    public void requestCantSpeakHint() {
        this.presenter.presentCantSpeakHint();
    }

    @Override // com.lolaspeak.lolaspeak.modules.wordspractice.interactor.WordsPracticeInteractorInput
    public void doNotShowSpeakItems() {
        this.lastRecognizedText = "";
        stopPlayingAllAudio();
        List<WordsPracticeItem> list = this.practiceItems;
        ArrayList arrayList = new ArrayList();
        int i = 0;
        for (Object obj : list) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            WordsPracticeItem wordsPracticeItem = (WordsPracticeItem) obj;
            if (i < this.currentPracticeItemIndex || (wordsPracticeItem.getKind() != WordsPracticeItemKind.READ_SPEAK && wordsPracticeItem.getKind() != WordsPracticeItemKind.TRANSLATE_SPEAK)) {
                arrayList.add(obj);
            }
            i = i2;
        }
        this.practiceItems = arrayList;
        if (this.currentPracticeItemIndex > r1.size() - 1) {
            finishPractice();
        } else {
            this.presenter.presentWordsPracticeItems(this.practiceItems);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.wordspractice.interactor.WordsPracticeInteractorInput
    public void requestClose() {
        BuildersKt.launch(this, Dispatchers.getIO(), null, new WordsPracticeInteractor$requestClose$1(this, null), 2, null);
        close();
    }

    @Override // com.lolaspeak.lolaspeak.modules.wordspractice.interactor.WordsPracticeInteractorInput
    public void tryAgainFromReward() {
        this.presenter.showLoader();
        resetPractice();
        initialize();
    }

    @Override // com.lolaspeak.lolaspeak.modules.wordspractice.interactor.WordsPracticeInteractorInput
    public void requestNextPractice() {
        GrammarNextPractice grammarNextPractice = this.nextPractice;
        if (grammarNextPractice != null) {
            WordsPracticePresenterInput wordsPracticePresenterInput = this.presenter;
            Intrinsics.checkNotNull(grammarNextPractice);
            wordsPracticePresenterInput.presentActivityNextPracticeResult(grammarNextPractice);
            this.presenter.close();
            return;
        }
        closeAfterReward(CollectionsKt.emptyList());
    }

    @Override // com.lolaspeak.lolaspeak.modules.wordspractice.interactor.WordsPracticeInteractorInput
    public void requestTheory() {
        stopPlayingAllAudio();
        Integer num = this.theoryId;
        if (num != null) {
            this.presenter.presentTheory(num.intValue());
        }
    }

    private final void resetPractice() {
        this.itemsAreReady.set(false);
        this.counterIsVisible.set(true);
        this.closeModuleRequested.set(false);
        this.networkRequestInProgress.set(false);
        this.practiceItems = CollectionsKt.emptyList();
        this.currentPracticeItemIndex = 0;
        this.lastRecognizedText = "";
        this.correctAnswerIds.clear();
        this.allAnswerIds.clear();
        this.recognizedIndices.clear();
        this.presenter.presentEmptyPracticeItems();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String getTextForRecognition() {
        WordsPracticeItemData data;
        String sentence;
        WordsPracticeItem currentPracticeItem;
        WordsPracticeItemData data2;
        String word;
        WordsPracticeItem currentPracticeItem2 = getCurrentPracticeItem();
        WordsPracticeItemKind kind = currentPracticeItem2 != null ? currentPracticeItem2.getKind() : null;
        int i = kind == null ? -1 : WhenMappings.$EnumSwitchMapping$0[kind.ordinal()];
        if (i != 1) {
            return (i != 2 || (currentPracticeItem = getCurrentPracticeItem()) == null || (data2 = currentPracticeItem.getData()) == null || (word = data2.getWord()) == null) ? "" : word;
        }
        WordsPracticeItem currentPracticeItem3 = getCurrentPracticeItem();
        return (currentPracticeItem3 == null || (data = currentPracticeItem3.getData()) == null || (sentence = data.getSentence()) == null) ? "" : sentence;
    }

    private final long calculateRecognitionTimeout(String text) {
        return (((long) Math.ceil(text.length() / this.pronunciationSettings.getPhonemesPerSecond())) * 1000) + 2000;
    }
}
