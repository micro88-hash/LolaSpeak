package com.lolaspeak.lolaspeak.modules.studybuddy.interactor;

import com.lolaspeak.lolaspeak.extensions.StringExtKt;
import com.lolaspeak.lolaspeak.modules.favoritesadd.model.FavoritesWordsAddedSource;
import com.lolaspeak.lolaspeak.modules.favoritesadd.networking.FavoritesAddNetworkingInput;
import com.lolaspeak.lolaspeak.modules.studybuddy.model.StudyBuddyMessageStep;
import com.lolaspeak.lolaspeak.modules.studybuddy.model.StudyBuddyPhraseStep;
import com.lolaspeak.lolaspeak.modules.studybuddy.model.StudyBuddyStep;
import com.lolaspeak.lolaspeak.modules.studybuddy.model.StudyBuddyVoiceOverType;
import com.lolaspeak.lolaspeak.modules.studybuddy.model.StudyBuddyWordResult;
import com.lolaspeak.lolaspeak.modules.studybuddy.model.StudyBuddyWordStep;
import com.lolaspeak.lolaspeak.modules.studybuddy.networking.StudyBuddyNetworkingInput;
import com.lolaspeak.lolaspeak.modules.studybuddy.presenter.StudyBuddyPresenterInput;
import com.lolaspeak.lolaspeak.modules.words.model.WordsCollectionKind;
import com.lolaspeak.lolaspeak.modules.wordspractice.networking.WordsPracticeNetworkingInput;
import com.lolaspeak.lolaspeak.modules.wordstolearn.networking.WordsToLearnNetworkingInput;
import com.lolaspeak.lolaspeak.networking.model.studybuddy.StudyBuddyDataResponse;
import com.lolaspeak.lolaspeak.networking.model.studybuddy.StudyBuddySynonym;
import com.lolaspeak.lolaspeak.networking.model.studybuddy.StudyBuddyVoiceOver;
import com.lolaspeak.lolaspeak.networking.model.studybuddy.StudyBuddyVoiceOverVariant;
import com.lolaspeak.lolaspeak.networking.model.studybuddy.StudyBuddyVoiceOversResponse;
import com.lolaspeak.lolaspeak.networking.model.words.practice.WordsPracticeResultRequest;
import com.lolaspeak.lolaspeak.networking.model.words.wordstolearn.WordSelectionAnswer;
import com.lolaspeak.lolaspeak.services.analytics.internal_v2.InternalAnalyticsV2Input;
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.MixpanelAnalyticsInput;
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.model.StudyBuddyTaskKind;
import com.lolaspeak.lolaspeak.services.audiorecorder.AudioRecorderServiceType;
import com.lolaspeak.lolaspeak.services.grammar.GrammarServiceType;
import com.lolaspeak.lolaspeak.services.grammar.model.GrammarResult;
import com.lolaspeak.lolaspeak.services.localstorage.LocalStorageInput;
import com.lolaspeak.lolaspeak.services.remoteconfig.RemoteConfigServiceInput;
import com.lolaspeak.lolaspeak.services.remoteconfig.model.StudyBuddyConfig;
import com.lolaspeak.lolaspeak.services.simplerecognizer.SimpleRecognizerType;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Locale;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.random.Random;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: StudyBuddyInteractor.kt */
@Metadata(d1 = {"\u0000æ\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 }2\u00020\u00012\u00020\u0002:\u0001}Bg\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\u0006\u0010\r\u001a\u00020\u000e\u0012\u0006\u0010\u000f\u001a\u00020\u0010\u0012\u0006\u0010\u0011\u001a\u00020\u0012\u0012\u0006\u0010\u0013\u001a\u00020\u0014\u0012\u0006\u0010\u0015\u001a\u00020\u0016\u0012\u0006\u0010\u0017\u001a\u00020\u0018\u0012\u0006\u0010\u0019\u001a\u00020\u001a¢\u0006\u0004\b\u001b\u0010\u001cJ\u001c\u00108\u001a\u0004\u0018\u000109*\b\u0012\u0004\u0012\u00020;0:2\u0006\u0010<\u001a\u00020=H\u0002J\b\u0010>\u001a\u00020?H\u0016J\u0010\u0010@\u001a\u00020?2\u0006\u0010A\u001a\u00020.H\u0016J\u0010\u0010B\u001a\u00020?2\u0006\u0010C\u001a\u00020.H\u0016J\b\u0010D\u001a\u00020?H\u0016J\b\u0010E\u001a\u00020?H\u0017J\b\u0010F\u001a\u00020?H\u0016J\b\u0010G\u001a\u00020?H\u0016J\u0010\u0010H\u001a\u00020?2\u0006\u0010I\u001a\u00020.H\u0002J\u000e\u0010J\u001a\u00020?H\u0082@¢\u0006\u0002\u0010KJ\u0016\u0010L\u001a\u00020?2\u0006\u0010I\u001a\u00020.H\u0082@¢\u0006\u0002\u0010MJ\b\u0010N\u001a\u00020?H\u0003J\b\u0010O\u001a\u00020?H\u0002J\u0018\u0010P\u001a\u00020?2\u0006\u0010Q\u001a\u00020R2\u0006\u0010S\u001a\u000200H\u0002J\u0010\u0010T\u001a\u00020?2\u0006\u0010Q\u001a\u00020RH\u0002J\u0010\u0010U\u001a\u00020?2\u0006\u0010V\u001a\u00020WH\u0002J\u0010\u0010X\u001a\u00020?2\u0006\u0010V\u001a\u00020WH\u0002J\u0012\u0010Y\u001a\u00020?2\b\b\u0002\u0010Z\u001a\u00020.H\u0002J\b\u0010[\u001a\u00020?H\u0016J\b\u0010\\\u001a\u00020?H\u0016J\b\u0010]\u001a\u00020?H\u0016J\b\u0010^\u001a\u00020?H\u0016J\b\u0010_\u001a\u00020?H\u0016J\b\u0010`\u001a\u00020?H\u0002J\b\u0010a\u001a\u00020?H\u0002J\u000e\u0010b\u001a\u00020?H\u0082@¢\u0006\u0002\u0010KJ\b\u0010c\u001a\u00020?H\u0002J\b\u0010d\u001a\u00020?H\u0016J\b\u0010e\u001a\u00020?H\u0016J\b\u0010f\u001a\u00020?H\u0016J\b\u0010g\u001a\u00020?H\u0016J\b\u0010h\u001a\u00020?H\u0016J\b\u0010i\u001a\u00020?H\u0016J\u0018\u0010j\u001a\u00020?2\u0006\u0010k\u001a\u00020l2\u0006\u0010m\u001a\u00020'H\u0016J\b\u0010n\u001a\u00020?H\u0016J\b\u0010o\u001a\u00020?H\u0016J\b\u0010p\u001a\u00020?H\u0016J\b\u0010q\u001a\u00020?H\u0016J\b\u0010r\u001a\u00020?H\u0002J\u0010\u0010s\u001a\u00020?2\u0006\u0010t\u001a\u000200H\u0002J\b\u0010u\u001a\u000200H\u0002J\u0010\u0010v\u001a\u00020w2\u0006\u0010x\u001a\u000200H\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0014X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0016X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0018X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u001aX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\u001eX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u001f\u001a\u0004\u0018\u00010 X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010!\u001a\u0004\u0018\u00010\"X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010#\u001a\b\u0012\u0004\u0012\u00020%0$X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010&\u001a\u00020'X\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010(\u001a\u0004\u0018\u00010%8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b)\u0010*R\u0010\u0010+\u001a\u0004\u0018\u00010,X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010-\u001a\u00020.X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010/\u001a\u000200X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u00101\u001a\u0004\u0018\u000102X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00103\u001a\u00020.X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u00104\u001a\b\u0012\u0004\u0012\u0002050$X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u00106\u001a\b\u0012\u0004\u0012\u0002070$X\u0082\u0004¢\u0006\u0002\n\u0000R\u0012\u0010y\u001a\u00020zX\u0096\u0005¢\u0006\u0006\u001a\u0004\b{\u0010|¨\u0006~"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/studybuddy/interactor/StudyBuddyInteractor;", "Lcom/lolaspeak/lolaspeak/modules/studybuddy/interactor/StudyBuddyInteractorInput;", "Lkotlinx/coroutines/CoroutineScope;", "presenter", "Lcom/lolaspeak/lolaspeak/modules/studybuddy/presenter/StudyBuddyPresenterInput;", "studyBuddyNetworking", "Lcom/lolaspeak/lolaspeak/modules/studybuddy/networking/StudyBuddyNetworkingInput;", "favoritesAddNetworking", "Lcom/lolaspeak/lolaspeak/modules/favoritesadd/networking/FavoritesAddNetworkingInput;", "wordsToLearnNetworking", "Lcom/lolaspeak/lolaspeak/modules/wordstolearn/networking/WordsToLearnNetworkingInput;", "wordsPracticeNetworking", "Lcom/lolaspeak/lolaspeak/modules/wordspractice/networking/WordsPracticeNetworkingInput;", "localStorage", "Lcom/lolaspeak/lolaspeak/services/localstorage/LocalStorageInput;", "audioRecorderService", "Lcom/lolaspeak/lolaspeak/services/audiorecorder/AudioRecorderServiceType;", "simpleRecognizer", "Lcom/lolaspeak/lolaspeak/services/simplerecognizer/SimpleRecognizerType;", "grammarService", "Lcom/lolaspeak/lolaspeak/services/grammar/GrammarServiceType;", "remoteConfigService", "Lcom/lolaspeak/lolaspeak/services/remoteconfig/RemoteConfigServiceInput;", "mixpanelAnalytics", "Lcom/lolaspeak/lolaspeak/services/analytics/mixpanel/MixpanelAnalyticsInput;", "internalAnalyticsV2", "Lcom/lolaspeak/lolaspeak/services/analytics/internal_v2/InternalAnalyticsV2Input;", "<init>", "(Lcom/lolaspeak/lolaspeak/modules/studybuddy/presenter/StudyBuddyPresenterInput;Lcom/lolaspeak/lolaspeak/modules/studybuddy/networking/StudyBuddyNetworkingInput;Lcom/lolaspeak/lolaspeak/modules/favoritesadd/networking/FavoritesAddNetworkingInput;Lcom/lolaspeak/lolaspeak/modules/wordstolearn/networking/WordsToLearnNetworkingInput;Lcom/lolaspeak/lolaspeak/modules/wordspractice/networking/WordsPracticeNetworkingInput;Lcom/lolaspeak/lolaspeak/services/localstorage/LocalStorageInput;Lcom/lolaspeak/lolaspeak/services/audiorecorder/AudioRecorderServiceType;Lcom/lolaspeak/lolaspeak/services/simplerecognizer/SimpleRecognizerType;Lcom/lolaspeak/lolaspeak/services/grammar/GrammarServiceType;Lcom/lolaspeak/lolaspeak/services/remoteconfig/RemoteConfigServiceInput;Lcom/lolaspeak/lolaspeak/services/analytics/mixpanel/MixpanelAnalyticsInput;Lcom/lolaspeak/lolaspeak/services/analytics/internal_v2/InternalAnalyticsV2Input;)V", "studyBuddyConfig", "Lcom/lolaspeak/lolaspeak/services/remoteconfig/model/StudyBuddyConfig;", "studyBuddyData", "Lcom/lolaspeak/lolaspeak/networking/model/studybuddy/StudyBuddyDataResponse;", "studyBuddyVoiceOvers", "Lcom/lolaspeak/lolaspeak/networking/model/studybuddy/StudyBuddyVoiceOversResponse;", "steps", "", "Lcom/lolaspeak/lolaspeak/modules/studybuddy/model/StudyBuddyStep;", "currentStepIndex", "", "currentStep", "getCurrentStep", "()Lcom/lolaspeak/lolaspeak/modules/studybuddy/model/StudyBuddyStep;", "nextActionJob", "Lkotlinx/coroutines/Job;", "isPaused", "", "lastRecognizedText", "", "lastGrammarResult", "Lcom/lolaspeak/lolaspeak/services/grammar/model/GrammarResult;", "advancedFiltering", "wordSelectionAnswers", "Lcom/lolaspeak/lolaspeak/networking/model/words/wordstolearn/WordSelectionAnswer;", "newWordsResults", "Lcom/lolaspeak/lolaspeak/modules/studybuddy/model/StudyBuddyWordResult;", "getVariantForType", "Lcom/lolaspeak/lolaspeak/networking/model/studybuddy/StudyBuddyVoiceOverVariant;", "", "Lcom/lolaspeak/lolaspeak/networking/model/studybuddy/StudyBuddyVoiceOver;", "type", "Lcom/lolaspeak/lolaspeak/modules/studybuddy/model/StudyBuddyVoiceOverType;", "requestPermissions", "", "onPermissionResult", "granted", "checkMediaVolume", "mediaVolumeMuted", "initialize", "initializeAudioRecorder", "releaseAudioRecorder", "releaseSimpleRecognizer", "startNewPractice", "isFirstTime", "fetchData", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "startPractice", "(ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "setAudioRecorderListener", "setSimpleRecognizerListener", "checkWordStepVosk", "wordStep", "Lcom/lolaspeak/lolaspeak/modules/studybuddy/model/StudyBuddyWordStep;", "hypothesis", "checkWordStepWhisper", "checkPhraseStep", "phraseStep", "Lcom/lolaspeak/lolaspeak/modules/studybuddy/model/StudyBuddyPhraseStep;", "handleIncorrectPhraseAnswer", "startCurrentStep", "isRepeatAfterMistake", "reportIssue", "requestClose", "newPracticeFromReward", "tryAgainFromReward", "onAudioPlaybackEnded", "goToNexStep", "saveStepProgress", "saveNewWordsResults", "startRecording", "requestToRepeatTask", "requestPause", "requestResume", "requestHint", "requestHintAudio", "requestWordsCollectionSelector", "requestFavoritesAdd", "wordsCollectionKind", "Lcom/lolaspeak/lolaspeak/modules/words/model/WordsCollectionKind;", "wordsUserPackId", "requestMistakeDetails", "requestSkip", "trackCloseEvent", "trackPauseEvent", "trackBuddyStartPhrasesEvent", "sendWordAddedEvent", "word", "getTextForRecognition", "calculateRecognitionTimeout", "", "text", "coroutineContext", "Lkotlin/coroutines/CoroutineContext;", "getCoroutineContext", "()Lkotlin/coroutines/CoroutineContext;", "Companion", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class StudyBuddyInteractor implements StudyBuddyInteractorInput, CoroutineScope {
    private static final int MAX_REPEAT_AFTER_ERROR = 1;
    private static final long STATE_TRANSITION_TIMEOUT_LONG = 3000;
    private static final long STATE_TRANSITION_TIMEOUT_NORMAL = 2000;
    private static final long STATE_TRANSITION_TIMEOUT_SHORT = 1000;
    private final /* synthetic */ CoroutineScope $$delegate_0;
    private boolean advancedFiltering;
    private final AudioRecorderServiceType audioRecorderService;
    private int currentStepIndex;
    private final FavoritesAddNetworkingInput favoritesAddNetworking;
    private final GrammarServiceType grammarService;
    private final InternalAnalyticsV2Input internalAnalyticsV2;
    private boolean isPaused;
    private GrammarResult lastGrammarResult;
    private String lastRecognizedText;
    private final LocalStorageInput localStorage;
    private final MixpanelAnalyticsInput mixpanelAnalytics;
    private final List<StudyBuddyWordResult> newWordsResults;
    private Job nextActionJob;
    private final StudyBuddyPresenterInput presenter;
    private final RemoteConfigServiceInput remoteConfigService;
    private final SimpleRecognizerType simpleRecognizer;
    private final List<StudyBuddyStep> steps;
    private final StudyBuddyConfig studyBuddyConfig;
    private StudyBuddyDataResponse studyBuddyData;
    private final StudyBuddyNetworkingInput studyBuddyNetworking;
    private StudyBuddyVoiceOversResponse studyBuddyVoiceOvers;
    private final List<WordSelectionAnswer> wordSelectionAnswers;
    private final WordsPracticeNetworkingInput wordsPracticeNetworking;
    private final WordsToLearnNetworkingInput wordsToLearnNetworking;

    @Override // kotlinx.coroutines.CoroutineScope
    public CoroutineContext getCoroutineContext() {
        return this.$$delegate_0.getCoroutineContext();
    }

    public StudyBuddyInteractor(StudyBuddyPresenterInput presenter, StudyBuddyNetworkingInput studyBuddyNetworking, FavoritesAddNetworkingInput favoritesAddNetworking, WordsToLearnNetworkingInput wordsToLearnNetworking, WordsPracticeNetworkingInput wordsPracticeNetworking, LocalStorageInput localStorage, AudioRecorderServiceType audioRecorderService, SimpleRecognizerType simpleRecognizer, GrammarServiceType grammarService, RemoteConfigServiceInput remoteConfigService, MixpanelAnalyticsInput mixpanelAnalytics, InternalAnalyticsV2Input internalAnalyticsV2) {
        Intrinsics.checkNotNullParameter(presenter, "presenter");
        Intrinsics.checkNotNullParameter(studyBuddyNetworking, "studyBuddyNetworking");
        Intrinsics.checkNotNullParameter(favoritesAddNetworking, "favoritesAddNetworking");
        Intrinsics.checkNotNullParameter(wordsToLearnNetworking, "wordsToLearnNetworking");
        Intrinsics.checkNotNullParameter(wordsPracticeNetworking, "wordsPracticeNetworking");
        Intrinsics.checkNotNullParameter(localStorage, "localStorage");
        Intrinsics.checkNotNullParameter(audioRecorderService, "audioRecorderService");
        Intrinsics.checkNotNullParameter(simpleRecognizer, "simpleRecognizer");
        Intrinsics.checkNotNullParameter(grammarService, "grammarService");
        Intrinsics.checkNotNullParameter(remoteConfigService, "remoteConfigService");
        Intrinsics.checkNotNullParameter(mixpanelAnalytics, "mixpanelAnalytics");
        Intrinsics.checkNotNullParameter(internalAnalyticsV2, "internalAnalyticsV2");
        this.$$delegate_0 = CoroutineScopeKt.MainScope();
        this.presenter = presenter;
        this.studyBuddyNetworking = studyBuddyNetworking;
        this.favoritesAddNetworking = favoritesAddNetworking;
        this.wordsToLearnNetworking = wordsToLearnNetworking;
        this.wordsPracticeNetworking = wordsPracticeNetworking;
        this.localStorage = localStorage;
        this.audioRecorderService = audioRecorderService;
        this.simpleRecognizer = simpleRecognizer;
        this.grammarService = grammarService;
        this.remoteConfigService = remoteConfigService;
        this.mixpanelAnalytics = mixpanelAnalytics;
        this.internalAnalyticsV2 = internalAnalyticsV2;
        this.studyBuddyConfig = remoteConfigService.getStudyBuddyConfig();
        this.steps = new ArrayList();
        this.lastRecognizedText = "";
        this.wordSelectionAnswers = new ArrayList();
        this.newWordsResults = new ArrayList();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final StudyBuddyStep getCurrentStep() {
        return (StudyBuddyStep) CollectionsKt.getOrNull(this.steps, this.currentStepIndex);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final StudyBuddyVoiceOverVariant getVariantForType(List<StudyBuddyVoiceOver> list, StudyBuddyVoiceOverType studyBuddyVoiceOverType) {
        Object obj;
        List<StudyBuddyVoiceOverVariant> phrases;
        Iterator<T> it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                obj = null;
                break;
            }
            obj = it.next();
            if (Intrinsics.areEqual(((StudyBuddyVoiceOver) obj).getPhraseType(), studyBuddyVoiceOverType.name())) {
                break;
            }
        }
        StudyBuddyVoiceOver studyBuddyVoiceOver = (StudyBuddyVoiceOver) obj;
        if (studyBuddyVoiceOver != null && (phrases = studyBuddyVoiceOver.getPhrases()) != null) {
            if (phrases.isEmpty()) {
                phrases = null;
            }
            if (phrases != null) {
                return (StudyBuddyVoiceOverVariant) CollectionsKt.random(phrases, Random.INSTANCE);
            }
        }
        return null;
    }

    @Override // com.lolaspeak.lolaspeak.modules.studybuddy.interactor.StudyBuddyInteractorInput
    public void requestPermissions() {
        this.mixpanelAnalytics.BUDDY_OPEN();
        this.presenter.presentLoaderState(true);
        this.presenter.presentPermissionRequest();
    }

    @Override // com.lolaspeak.lolaspeak.modules.studybuddy.interactor.StudyBuddyInteractorInput
    public void onPermissionResult(boolean granted) {
        if (granted) {
            initializeAudioRecorder();
            this.presenter.presentPermissionCheckSuccess();
        } else {
            this.presenter.close();
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.studybuddy.interactor.StudyBuddyInteractorInput
    public void checkMediaVolume(boolean mediaVolumeMuted) {
        if (mediaVolumeMuted) {
            this.presenter.presentMediaVolumeMutedAlert();
        } else {
            initialize();
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.studybuddy.interactor.StudyBuddyInteractorInput
    public void initialize() {
        setAudioRecorderListener();
        setSimpleRecognizerListener();
        startNewPractice(true);
    }

    @Override // com.lolaspeak.lolaspeak.modules.studybuddy.interactor.StudyBuddyInteractorInput
    public void initializeAudioRecorder() {
        this.audioRecorderService.initialize();
    }

    @Override // com.lolaspeak.lolaspeak.modules.studybuddy.interactor.StudyBuddyInteractorInput
    public void releaseAudioRecorder() {
        this.audioRecorderService.release();
    }

    @Override // com.lolaspeak.lolaspeak.modules.studybuddy.interactor.StudyBuddyInteractorInput
    public void releaseSimpleRecognizer() {
        this.simpleRecognizer.release();
    }

    private final void startNewPractice(boolean isFirstTime) {
        this.presenter.presentLoaderState(true);
        BuildersKt.launch(this, Dispatchers.getIO(), null, new StudyBuddyInteractor$startNewPractice$1(this, isFirstTime, null), 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object fetchData(Continuation<? super Unit> continuation) {
        Object withContext = BuildersKt.withContext(Dispatchers.getIO(), new StudyBuddyInteractor$fetchData$2(this, null), continuation);
        return withContext == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? withContext : Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object startPractice(boolean z, Continuation<? super Unit> continuation) {
        Object withContext = BuildersKt.withContext(Dispatchers.getIO(), new StudyBuddyInteractor$startPractice$2(this, z, null), continuation);
        return withContext == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? withContext : Unit.INSTANCE;
    }

    private final void setAudioRecorderListener() {
        this.audioRecorderService.setListener(new AudioRecorderServiceType.Callback() { // from class: com.lolaspeak.lolaspeak.modules.studybuddy.interactor.StudyBuddyInteractor$setAudioRecorderListener$1
            @Override // com.lolaspeak.lolaspeak.services.audiorecorder.AudioRecorderServiceType.Callback
            public void onSlidingWindowResult(float[] floatWindow) {
                Intrinsics.checkNotNullParameter(floatWindow, "floatWindow");
            }

            @Override // com.lolaspeak.lolaspeak.services.audiorecorder.AudioRecorderServiceType.Callback
            public void onUserIsSpeaking(boolean isSpeaking) {
                StudyBuddyPresenterInput studyBuddyPresenterInput;
                studyBuddyPresenterInput = StudyBuddyInteractor.this.presenter;
                studyBuddyPresenterInput.presentUserIsSpeaking(isSpeaking);
            }

            @Override // com.lolaspeak.lolaspeak.services.audiorecorder.AudioRecorderServiceType.Callback
            public void onUserSpeechAmplitude(int amplitude) {
                StudyBuddyPresenterInput studyBuddyPresenterInput;
                studyBuddyPresenterInput = StudyBuddyInteractor.this.presenter;
                studyBuddyPresenterInput.presentUserSpeechAmplitude(amplitude);
            }

            @Override // com.lolaspeak.lolaspeak.services.audiorecorder.AudioRecorderServiceType.Callback
            public void onRecordingFinished() {
                SimpleRecognizerType simpleRecognizerType;
                StudyBuddyPresenterInput studyBuddyPresenterInput;
                StudyBuddyStep currentStep;
                simpleRecognizerType = StudyBuddyInteractor.this.simpleRecognizer;
                simpleRecognizerType.cancel();
                studyBuddyPresenterInput = StudyBuddyInteractor.this.presenter;
                studyBuddyPresenterInput.presentRecordingFinished();
                currentStep = StudyBuddyInteractor.this.getCurrentStep();
                if (currentStep != null) {
                    StudyBuddyInteractor studyBuddyInteractor = StudyBuddyInteractor.this;
                    if (currentStep instanceof StudyBuddyWordStep) {
                        if (currentStep.getIsAnswered()) {
                            return;
                        }
                        currentStep.setAnswered(true);
                        studyBuddyInteractor.checkWordStepWhisper((StudyBuddyWordStep) currentStep);
                        return;
                    }
                    if (currentStep instanceof StudyBuddyPhraseStep) {
                        currentStep.setAnswered(true);
                        studyBuddyInteractor.checkPhraseStep((StudyBuddyPhraseStep) currentStep);
                    }
                }
            }
        });
    }

    private final void setSimpleRecognizerListener() {
        this.simpleRecognizer.setOnRecognitionHypothesisListener(new Function1() { // from class: com.lolaspeak.lolaspeak.modules.studybuddy.interactor.StudyBuddyInteractor$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Unit simpleRecognizerListener$lambda$0;
                simpleRecognizerListener$lambda$0 = StudyBuddyInteractor.setSimpleRecognizerListener$lambda$0(StudyBuddyInteractor.this, (String) obj);
                return simpleRecognizerListener$lambda$0;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit setSimpleRecognizerListener$lambda$0(StudyBuddyInteractor studyBuddyInteractor, String hypothesis) {
        Intrinsics.checkNotNullParameter(hypothesis, "hypothesis");
        if (studyBuddyInteractor.getCurrentStep() != null && (studyBuddyInteractor.getCurrentStep() instanceof StudyBuddyWordStep)) {
            StudyBuddyStep currentStep = studyBuddyInteractor.getCurrentStep();
            Intrinsics.checkNotNull(currentStep, "null cannot be cast to non-null type com.lolaspeak.lolaspeak.modules.studybuddy.model.StudyBuddyWordStep");
            StudyBuddyWordStep studyBuddyWordStep = (StudyBuddyWordStep) currentStep;
            if (!studyBuddyWordStep.getIsAnswered()) {
                studyBuddyInteractor.checkWordStepVosk(studyBuddyWordStep, hypothesis);
            }
        }
        return Unit.INSTANCE;
    }

    private final void checkWordStepVosk(StudyBuddyWordStep wordStep, String hypothesis) {
        Object obj;
        Job launch$default;
        String lowerCase = StringExtKt.getNoPunctuation(StringExtKt.getCleaned(hypothesis)).toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        List split$default = StringsKt.split$default((CharSequence) lowerCase, new String[]{" "}, false, 0, 6, (Object) null);
        String lowerCase2 = StringExtKt.getNoPunctuation(StringExtKt.getCleaned(wordStep.getWord().getWord())).toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
        if (split$default.contains(lowerCase2)) {
            this.lastRecognizedText = wordStep.getWord().getWord();
            wordStep.setCorrect(true);
            wordStep.setAnswered(true);
            wordStep.setAnswerText(wordStep.getWord().getWord());
            wordStep.setAnswerId(wordStep.getWord().getId());
        } else {
            Iterator<T> it = wordStep.getWord().getSynonyms().iterator();
            while (true) {
                if (!it.hasNext()) {
                    obj = null;
                    break;
                }
                obj = it.next();
                String lowerCase3 = StringExtKt.getNoPunctuation(StringExtKt.getCleaned(((StudyBuddySynonym) obj).getWord())).toLowerCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue(lowerCase3, "toLowerCase(...)");
                if (split$default.contains(lowerCase3)) {
                    break;
                }
            }
            StudyBuddySynonym studyBuddySynonym = (StudyBuddySynonym) obj;
            if (studyBuddySynonym == null) {
                return;
            }
            this.lastRecognizedText = studyBuddySynonym.getWord();
            wordStep.setCorrect(true);
            wordStep.setAnswered(true);
            wordStep.setAnswerText(studyBuddySynonym.getWord());
            wordStep.setAnswerId(studyBuddySynonym.getId());
        }
        launch$default = BuildersKt.launch(this, Dispatchers.getMain(), null, new StudyBuddyInteractor$checkWordStepVosk$1(this, null), 2, null);
        this.nextActionJob = launch$default;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void checkWordStepWhisper(StudyBuddyWordStep wordStep) {
        Job launch$default;
        launch$default = BuildersKt.launch(this, Dispatchers.getIO(), null, new StudyBuddyInteractor$checkWordStepWhisper$1(this, wordStep, null), 2, null);
        this.nextActionJob = launch$default;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void checkPhraseStep(StudyBuddyPhraseStep phraseStep) {
        Job launch$default;
        launch$default = BuildersKt.launch(this, Dispatchers.getIO(), null, new StudyBuddyInteractor$checkPhraseStep$1(this, phraseStep, null), 2, null);
        this.nextActionJob = launch$default;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void handleIncorrectPhraseAnswer(StudyBuddyPhraseStep phraseStep) {
        Job launch$default;
        phraseStep.setAnswerText(phraseStep.getPhrase().getText());
        this.presenter.presentAnswerIsIncorrect(this.lastRecognizedText, true);
        launch$default = BuildersKt.launch(this, Dispatchers.getMain(), null, new StudyBuddyInteractor$handleIncorrectPhraseAnswer$1(phraseStep, this, null), 2, null);
        this.nextActionJob = launch$default;
    }

    static /* synthetic */ void startCurrentStep$default(StudyBuddyInteractor studyBuddyInteractor, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = false;
        }
        studyBuddyInteractor.startCurrentStep(z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void startCurrentStep(boolean isRepeatAfterMistake) {
        if (getCurrentStep() == null) {
            BuildersKt.launch(this, Dispatchers.getIO(), null, new StudyBuddyInteractor$startCurrentStep$1(this, null), 2, null);
            return;
        }
        this.isPaused = false;
        StudyBuddyStep currentStep = getCurrentStep();
        Intrinsics.checkNotNull(currentStep);
        currentStep.setAnswered(false);
        StudyBuddyStep currentStep2 = getCurrentStep();
        Intrinsics.checkNotNull(currentStep2);
        if (currentStep2 instanceof StudyBuddyMessageStep) {
            this.presenter.presentMessageStep((StudyBuddyMessageStep) currentStep2);
        } else if (currentStep2 instanceof StudyBuddyWordStep) {
            this.presenter.presentWordStep((StudyBuddyWordStep) currentStep2, isRepeatAfterMistake);
        } else {
            if (!(currentStep2 instanceof StudyBuddyPhraseStep)) {
                throw new NoWhenBranchMatchedException();
            }
            this.presenter.presentPhraseStep((StudyBuddyPhraseStep) currentStep2, isRepeatAfterMistake);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.studybuddy.interactor.StudyBuddyInteractorInput
    public void reportIssue() {
        requestPause();
        StudyBuddyStep currentStep = getCurrentStep();
        if (currentStep != null) {
            if (currentStep instanceof StudyBuddyWordStep) {
                this.presenter.presentIssueReportModal(Integer.valueOf(((StudyBuddyWordStep) currentStep).getWord().getId()), null);
            } else if (currentStep instanceof StudyBuddyPhraseStep) {
                this.presenter.presentIssueReportModal(null, Integer.valueOf(((StudyBuddyPhraseStep) currentStep).getPhrase().getId()));
            } else {
                this.presenter.presentIssueReportModal(null, null);
            }
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.studybuddy.interactor.StudyBuddyInteractorInput
    public void requestClose() {
        BuildersKt.launch(this, Dispatchers.getIO(), null, new StudyBuddyInteractor$requestClose$1(this, null), 2, null);
    }

    @Override // com.lolaspeak.lolaspeak.modules.studybuddy.interactor.StudyBuddyInteractorInput
    public void newPracticeFromReward() {
        startNewPractice(false);
    }

    @Override // com.lolaspeak.lolaspeak.modules.studybuddy.interactor.StudyBuddyInteractorInput
    public void tryAgainFromReward() {
        this.presenter.presentLoaderState(true);
        BuildersKt.launch(this, Dispatchers.getIO(), null, new StudyBuddyInteractor$tryAgainFromReward$1(this, null), 2, null);
    }

    @Override // com.lolaspeak.lolaspeak.modules.studybuddy.interactor.StudyBuddyInteractorInput
    public void onAudioPlaybackEnded() {
        StudyBuddyStep currentStep;
        if (this.isPaused || (currentStep = getCurrentStep()) == null) {
            return;
        }
        if (currentStep instanceof StudyBuddyMessageStep) {
            goToNexStep();
        } else {
            if (!(currentStep instanceof StudyBuddyPhraseStep) && !(currentStep instanceof StudyBuddyWordStep)) {
                throw new NoWhenBranchMatchedException();
            }
            this.presenter.presentStartRecording();
            startRecording();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void goToNexStep() {
        saveStepProgress();
        this.currentStepIndex++;
        trackBuddyStartPhrasesEvent();
        startCurrentStep$default(this, false, 1, null);
    }

    private final void saveStepProgress() {
        StudyBuddyStep studyBuddyStep;
        StudyBuddyStep currentStep = getCurrentStep();
        if (currentStep == null) {
            return;
        }
        if (currentStep instanceof StudyBuddyWordStep) {
            StudyBuddyWordStep studyBuddyWordStep = (StudyBuddyWordStep) currentStep;
            if (studyBuddyWordStep.getWord().getFromProgress()) {
                BuildersKt.launch(this, Dispatchers.getIO(), null, new StudyBuddyInteractor$saveStepProgress$1(this, new WordsPracticeResultRequest(currentStep.getAnswerId(), 1, currentStep.getIsCorrect() ? null : 1), null), 2, null);
                return;
            }
            boolean z = currentStep.getRepeatAfterError() == 0 && !currentStep.getHintViewed();
            this.wordSelectionAnswers.add(new WordSelectionAnswer(studyBuddyWordStep.getWord().getId(), z));
            if (z && currentStep.getAnswerId() != studyBuddyWordStep.getWord().getId()) {
                this.wordSelectionAnswers.add(new WordSelectionAnswer(currentStep.getAnswerId(), true));
            }
            this.newWordsResults.add(new StudyBuddyWordResult(studyBuddyWordStep.getWord().getId(), currentStep.getRepeatAfterError() + 1, currentStep.getHintViewed(), currentStep.getIsCorrect(), currentStep.getAnswerText(), currentStep.getAnswerId()));
            List<StudyBuddyStep> list = this.steps;
            ListIterator<StudyBuddyStep> listIterator = list.listIterator(list.size());
            while (true) {
                if (!listIterator.hasPrevious()) {
                    studyBuddyStep = null;
                    break;
                }
                studyBuddyStep = listIterator.previous();
                StudyBuddyStep studyBuddyStep2 = studyBuddyStep;
                if ((studyBuddyStep2 instanceof StudyBuddyWordStep) && !((StudyBuddyWordStep) studyBuddyStep2).getWord().getFromProgress()) {
                    break;
                }
            }
            if (Intrinsics.areEqual(currentStep, studyBuddyStep)) {
                BuildersKt.launch(this, Dispatchers.getIO(), null, new StudyBuddyInteractor$saveStepProgress$2(this, null), 2, null);
                return;
            }
            return;
        }
        if (currentStep instanceof StudyBuddyPhraseStep) {
            BuildersKt.launch(this, Dispatchers.getIO(), null, new StudyBuddyInteractor$saveStepProgress$3(this, currentStep, null), 2, null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object saveNewWordsResults(Continuation<? super Unit> continuation) {
        Object coroutineScope = CoroutineScopeKt.coroutineScope(new StudyBuddyInteractor$saveNewWordsResults$2(this, null), continuation);
        return coroutineScope == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? coroutineScope : Unit.INSTANCE;
    }

    private final void startRecording() {
        if (this.isPaused) {
            return;
        }
        long calculateRecognitionTimeout = calculateRecognitionTimeout(getTextForRecognition());
        StudyBuddyStep currentStep = getCurrentStep();
        if (currentStep instanceof StudyBuddyWordStep) {
            this.presenter.presentRecordingAnimation();
            StudyBuddyWordStep studyBuddyWordStep = (StudyBuddyWordStep) currentStep;
            List listOf = CollectionsKt.listOf(studyBuddyWordStep.getWord().getWord());
            List<StudyBuddySynonym> synonyms = studyBuddyWordStep.getWord().getSynonyms();
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(synonyms, 10));
            Iterator<T> it = synonyms.iterator();
            while (it.hasNext()) {
                arrayList.add(((StudyBuddySynonym) it.next()).getWord());
            }
            this.simpleRecognizer.start(CollectionsKt.plus((Collection) listOf, (Iterable) arrayList));
            this.audioRecorderService.start(this.studyBuddyConfig.getStartTimeWord(), this.studyBuddyConfig.getEndTimeWord(), calculateRecognitionTimeout);
            return;
        }
        if (currentStep instanceof StudyBuddyPhraseStep) {
            this.presenter.presentRecordingAnimation();
            this.audioRecorderService.start(this.studyBuddyConfig.getStartTimePhrase(), this.studyBuddyConfig.getEndTimePhrase(), calculateRecognitionTimeout);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.studybuddy.interactor.StudyBuddyInteractorInput
    public void requestToRepeatTask() {
        Job launch$default;
        StudyBuddyStep currentStep = getCurrentStep();
        if (currentStep != null) {
            currentStep.setRepeatAfterError(currentStep.getRepeatAfterError() + 1);
            launch$default = BuildersKt.launch(this, Dispatchers.getMain(), null, new StudyBuddyInteractor$requestToRepeatTask$1$1(this, null), 2, null);
            this.nextActionJob = launch$default;
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.studybuddy.interactor.StudyBuddyInteractorInput
    public void requestPause() {
        StudyBuddyStep currentStep = getCurrentStep();
        if (currentStep != null) {
            this.isPaused = true;
            Job job = this.nextActionJob;
            if (job != null) {
                Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
            }
            this.nextActionJob = null;
            this.audioRecorderService.cancel();
            this.simpleRecognizer.cancel();
            this.presenter.presentTaskAudioStop();
            this.presenter.presentRecordingFinished();
            if (currentStep instanceof StudyBuddyMessageStep) {
                this.presenter.presentMessageStepPause();
            } else if (currentStep instanceof StudyBuddyWordStep) {
                this.presenter.presentWordStepPause((StudyBuddyWordStep) currentStep);
            } else {
                if (!(currentStep instanceof StudyBuddyPhraseStep)) {
                    throw new NoWhenBranchMatchedException();
                }
                this.presenter.presentPhraseStepPause((StudyBuddyPhraseStep) currentStep);
            }
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.studybuddy.interactor.StudyBuddyInteractorInput
    public void requestResume() {
        StudyBuddyStep currentStep = getCurrentStep();
        if (currentStep != null) {
            if (currentStep.getIsAnswered()) {
                if (currentStep.getIsCorrect()) {
                    goToNexStep();
                    return;
                } else if (currentStep.getRepeatAfterError() < 1) {
                    currentStep.setRepeatAfterError(currentStep.getRepeatAfterError() + 1);
                    startCurrentStep$default(this, false, 1, null);
                    return;
                } else {
                    goToNexStep();
                    return;
                }
            }
            if (currentStep instanceof StudyBuddyMessageStep) {
                goToNexStep();
            } else {
                startCurrentStep$default(this, false, 1, null);
            }
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.studybuddy.interactor.StudyBuddyInteractorInput
    public void requestHint() {
        String str;
        requestPause();
        requestHintAudio();
        StudyBuddyStep currentStep = getCurrentStep();
        if (currentStep != null) {
            boolean z = currentStep instanceof StudyBuddyWordStep;
            if (z) {
                this.mixpanelAnalytics.BUDDY_HINT(StudyBuddyTaskKind.WORDS);
                str = ((StudyBuddyWordStep) currentStep).getWord().getWord();
            } else if (currentStep instanceof StudyBuddyPhraseStep) {
                this.mixpanelAnalytics.BUDDY_HINT(StudyBuddyTaskKind.PHRASES);
                str = ((StudyBuddyPhraseStep) currentStep).getPhrase().getText();
            } else {
                str = null;
            }
            if (str != null) {
                boolean favoritesAvailable = z ? ((StudyBuddyWordStep) currentStep).getFavoritesAvailable() : true;
                currentStep.setHintViewed(true);
                this.presenter.presentHint(str, favoritesAvailable);
            }
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.studybuddy.interactor.StudyBuddyInteractorInput
    public void requestHintAudio() {
        String audio;
        StudyBuddyStep currentStep = getCurrentStep();
        if (currentStep != null) {
            if (currentStep instanceof StudyBuddyWordStep) {
                audio = ((StudyBuddyWordStep) currentStep).getWord().getVoiceOver();
            } else {
                audio = currentStep instanceof StudyBuddyPhraseStep ? ((StudyBuddyPhraseStep) currentStep).getPhrase().getAudio() : null;
            }
            if (audio != null) {
                this.presenter.presentHintAudio(audio);
            }
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.studybuddy.interactor.StudyBuddyInteractorInput
    public void requestWordsCollectionSelector() {
        this.presenter.presentWordsCollectionSelector();
    }

    @Override // com.lolaspeak.lolaspeak.modules.studybuddy.interactor.StudyBuddyInteractorInput
    public void requestFavoritesAdd(WordsCollectionKind wordsCollectionKind, int wordsUserPackId) {
        Intrinsics.checkNotNullParameter(wordsCollectionKind, "wordsCollectionKind");
        StudyBuddyStep currentStep = getCurrentStep();
        if (currentStep != null) {
            if (currentStep instanceof StudyBuddyWordStep) {
                BuildersKt.launch(this, Dispatchers.getIO(), null, new StudyBuddyInteractor$requestFavoritesAdd$1$1(wordsCollectionKind, this, currentStep, wordsUserPackId, null), 2, null);
            } else if (currentStep instanceof StudyBuddyPhraseStep) {
                this.presenter.presentFavoritesScreen(((StudyBuddyPhraseStep) currentStep).getPhrase().getText(), wordsCollectionKind, wordsUserPackId);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0047  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0053  */
    @Override // com.lolaspeak.lolaspeak.modules.studybuddy.interactor.StudyBuddyInteractorInput
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void requestMistakeDetails() {
        /*
            r12 = this;
            boolean r0 = r12.isPaused
            if (r0 != 0) goto L7
            r12.requestPause()
        L7:
            com.lolaspeak.lolaspeak.modules.studybuddy.model.StudyBuddyStep r0 = r12.getCurrentStep()
            if (r0 == 0) goto La3
            com.lolaspeak.lolaspeak.services.analytics.mixpanel.MixpanelAnalyticsInput r0 = r12.mixpanelAnalytics
            r0.BUDDY_MISTAKE_DETAILS()
            com.lolaspeak.lolaspeak.modules.studybuddy.model.StudyBuddyStep r0 = r12.getCurrentStep()
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            boolean r1 = r0 instanceof com.lolaspeak.lolaspeak.modules.studybuddy.model.StudyBuddyWordStep
            java.lang.String r2 = ""
            if (r1 == 0) goto L30
            r3 = r0
            com.lolaspeak.lolaspeak.modules.studybuddy.model.StudyBuddyWordStep r3 = (com.lolaspeak.lolaspeak.modules.studybuddy.model.StudyBuddyWordStep) r3
            com.lolaspeak.lolaspeak.networking.model.studybuddy.StudyBuddyWord r3 = r3.getWord()
            com.lolaspeak.lolaspeak.networking.model.studybuddy.StudyBuddyLocalized r3 = r3.getLocalized()
            java.lang.String r3 = r3.getText()
        L2e:
            r5 = r3
            goto L45
        L30:
            boolean r3 = r0 instanceof com.lolaspeak.lolaspeak.modules.studybuddy.model.StudyBuddyPhraseStep
            if (r3 == 0) goto L44
            r3 = r0
            com.lolaspeak.lolaspeak.modules.studybuddy.model.StudyBuddyPhraseStep r3 = (com.lolaspeak.lolaspeak.modules.studybuddy.model.StudyBuddyPhraseStep) r3
            com.lolaspeak.lolaspeak.networking.model.studybuddy.StudyBuddyPhrase r3 = r3.getPhrase()
            com.lolaspeak.lolaspeak.networking.model.studybuddy.StudyBuddyLocalized r3 = r3.getLocalized()
            java.lang.String r3 = r3.getText()
            goto L2e
        L44:
            r5 = r2
        L45:
            if (r1 == 0) goto L53
            com.lolaspeak.lolaspeak.modules.studybuddy.model.StudyBuddyWordStep r0 = (com.lolaspeak.lolaspeak.modules.studybuddy.model.StudyBuddyWordStep) r0
            com.lolaspeak.lolaspeak.networking.model.studybuddy.StudyBuddyWord r0 = r0.getWord()
            java.lang.String r2 = r0.getWord()
        L51:
            r6 = r2
            goto L62
        L53:
            boolean r1 = r0 instanceof com.lolaspeak.lolaspeak.modules.studybuddy.model.StudyBuddyPhraseStep
            if (r1 == 0) goto L51
            com.lolaspeak.lolaspeak.modules.studybuddy.model.StudyBuddyPhraseStep r0 = (com.lolaspeak.lolaspeak.modules.studybuddy.model.StudyBuddyPhraseStep) r0
            com.lolaspeak.lolaspeak.networking.model.studybuddy.StudyBuddyPhrase r0 = r0.getPhrase()
            java.lang.String r2 = r0.getText()
            goto L51
        L62:
            com.lolaspeak.lolaspeak.services.grammar.model.GrammarResult r0 = r12.lastGrammarResult
            if (r0 == 0) goto L91
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            float r1 = r0.getSimilarity()
            com.lolaspeak.lolaspeak.services.remoteconfig.model.StudyBuddyConfig r2 = r12.studyBuddyConfig
            float r2 = r2.getSimilaritySensitivity()
            int r1 = (r1 > r2 ? 1 : (r1 == r2 ? 0 : -1))
            if (r1 >= 0) goto L79
            r1 = 1
            goto L7a
        L79:
            r1 = 0
        L7a:
            r11 = r1
            com.lolaspeak.lolaspeak.modules.studybuddy.presenter.StudyBuddyPresenterInput r4 = r12.presenter
            java.lang.String r7 = r12.lastRecognizedText
            java.lang.String r8 = r0.getCorrectedSentence()
            java.lang.String r12 = r12.lastRecognizedText
            java.util.List r9 = r0.getMistakeIndices(r12)
            java.util.List r10 = r0.getImprovedIndices()
            r4.presentMistakeDetails(r5, r6, r7, r8, r9, r10, r11)
            return
        L91:
            com.lolaspeak.lolaspeak.modules.studybuddy.presenter.StudyBuddyPresenterInput r4 = r12.presenter
            java.lang.String r7 = r12.lastRecognizedText
            java.util.List r9 = kotlin.collections.CollectionsKt.emptyList()
            java.util.List r10 = kotlin.collections.CollectionsKt.emptyList()
            r11 = 1
            java.lang.String r8 = ""
            r4.presentMistakeDetails(r5, r6, r7, r8, r9, r10, r11)
        La3:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.modules.studybuddy.interactor.StudyBuddyInteractor.requestMistakeDetails():void");
    }

    @Override // com.lolaspeak.lolaspeak.modules.studybuddy.interactor.StudyBuddyInteractorInput
    public void requestSkip() {
        StudyBuddyStep currentStep = getCurrentStep();
        if (currentStep != null) {
            currentStep.setSkipped(true);
        }
        goToNexStep();
    }

    @Override // com.lolaspeak.lolaspeak.modules.studybuddy.interactor.StudyBuddyInteractorInput
    public void trackCloseEvent() {
        this.mixpanelAnalytics.BUDDY_CLOSE();
    }

    @Override // com.lolaspeak.lolaspeak.modules.studybuddy.interactor.StudyBuddyInteractorInput
    public void trackPauseEvent() {
        StudyBuddyTaskKind studyBuddyTaskKind;
        StudyBuddyStep currentStep = getCurrentStep();
        if (currentStep instanceof StudyBuddyPhraseStep) {
            studyBuddyTaskKind = StudyBuddyTaskKind.PHRASES;
        } else {
            studyBuddyTaskKind = currentStep instanceof StudyBuddyWordStep ? StudyBuddyTaskKind.WORDS : null;
        }
        if (studyBuddyTaskKind != null) {
            this.mixpanelAnalytics.BUDDY_PAUSE(studyBuddyTaskKind);
        }
    }

    private final void trackBuddyStartPhrasesEvent() {
        Object obj;
        StudyBuddyStep currentStep = getCurrentStep();
        if (currentStep != null && (currentStep instanceof StudyBuddyPhraseStep)) {
            Iterator<T> it = this.steps.iterator();
            while (true) {
                if (!it.hasNext()) {
                    obj = null;
                    break;
                } else {
                    obj = it.next();
                    if (((StudyBuddyStep) obj) instanceof StudyBuddyPhraseStep) {
                        break;
                    }
                }
            }
            if (Intrinsics.areEqual(currentStep, (StudyBuddyStep) obj)) {
                this.mixpanelAnalytics.BUDDY_START_PHRASES();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void sendWordAddedEvent(String word) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("source", FavoritesWordsAddedSource.BUDDY);
            jSONObject.put("word", word);
            this.mixpanelAnalytics.FAVORITES_WORDS_ADDED(jSONObject);
        } catch (JSONException unused) {
        }
    }

    private final String getTextForRecognition() {
        StudyBuddyStep currentStep = getCurrentStep();
        return currentStep == null ? "" : currentStep instanceof StudyBuddyWordStep ? ((StudyBuddyWordStep) currentStep).getWord().getWord() : currentStep instanceof StudyBuddyPhraseStep ? ((StudyBuddyPhraseStep) currentStep).getPhrase().getText() : "";
    }

    private final long calculateRecognitionTimeout(String text) {
        return (((long) Math.ceil(text.length() / this.studyBuddyConfig.getPhonemesPerSecond())) * 1000) + this.studyBuddyConfig.getAdditionalTime();
    }
}
