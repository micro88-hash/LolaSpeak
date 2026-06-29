package com.lolaspeak.lolaspeak.modules.grammarspeaking.interactor;

import android.media.AudioAttributes;
import android.media.MediaPlayer;
import com.lolaspeak.lolaspeak.modules.grammarspeaking.model.GrammarSpeakingTaskItem;
import com.lolaspeak.lolaspeak.modules.grammarspeaking.networking.GrammarSpeakingNetworkingInput;
import com.lolaspeak.lolaspeak.modules.grammarspeaking.presenter.GrammarSpeakingPresenterInput;
import com.lolaspeak.lolaspeak.modules.languages.helpers.UserLanguageHelper;
import com.lolaspeak.lolaspeak.modules.words.model.WordsCollectionKind;
import com.lolaspeak.lolaspeak.networking.model.grammar.GrammarNextPractice;
import com.lolaspeak.lolaspeak.networking.model.grammar.GrammarSpeakingPhrase;
import com.lolaspeak.lolaspeak.networking.model.grammar.GrammarSpeakingPhraseContentKind;
import com.lolaspeak.lolaspeak.services.analytics.internal_v2.InternalAnalyticsV2Input;
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.MixpanelAnalyticsInput;
import com.lolaspeak.lolaspeak.services.grammar.GrammarServiceType;
import com.lolaspeak.lolaspeak.services.localstorage.LocalStorageInput;
import com.lolaspeak.lolaspeak.services.recognizer.RecognizerInput;
import com.lolaspeak.lolaspeak.services.remoteconfig.RemoteConfigServiceInput;
import com.lolaspeak.lolaspeak.services.remoteconfig.model.PronunciationSettings;
import com.lolaspeak.lolaspeak.services.user.User;
import com.lolaspeak.lolaspeak.services.user.UserInput;
import io.sentry.SentryBaseEvent;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;

/* compiled from: GrammarSpeakingInteractor.kt */
@Metadata(d1 = {"\u0000\u009c\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u00012\u00020\u0002B_\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\u0006\u0010\r\u001a\u00020\u000e\u0012\u0006\u0010\u000f\u001a\u00020\u0010\u0012\u0006\u0010\u0011\u001a\u00020\u0012\u0012\u0006\u0010\u0013\u001a\u00020\u0014\u0012\u0006\u0010\u0015\u001a\u00020\u0014\u0012\u0006\u0010\u0016\u001a\u00020\u0017¢\u0006\u0004\b\u0018\u0010\u0019J\b\u00100\u001a\u000201H\u0016J\b\u00102\u001a\u000201H\u0016J\b\u00103\u001a\u000201H\u0002J\b\u00104\u001a\u000201H\u0002J\b\u00105\u001a\u000201H\u0002J\b\u00106\u001a\u000201H\u0016J\b\u00107\u001a\u000201H\u0016J\b\u00108\u001a\u000201H\u0016J\b\u00109\u001a\u000201H\u0016J\b\u0010:\u001a\u000201H\u0016J\b\u0010;\u001a\u000201H\u0016J\b\u0010<\u001a\u000201H\u0002J\b\u0010=\u001a\u000201H\u0016J\u0010\u0010>\u001a\u0002012\u0006\u0010?\u001a\u00020+H\u0016J\u0018\u0010@\u001a\u0002012\u0006\u0010A\u001a\u00020B2\u0006\u0010C\u001a\u00020\u0014H\u0016J\b\u0010D\u001a\u000201H\u0016J\b\u0010E\u001a\u000201H\u0016J\b\u0010F\u001a\u000201H\u0016J\b\u0010G\u001a\u000201H\u0016J\b\u0010H\u001a\u000201H\u0016J\b\u0010I\u001a\u000201H\u0016J\b\u0010J\u001a\u000201H\u0016J\b\u0010K\u001a\u000201H\u0016J\b\u0010L\u001a\u000201H\u0016J\b\u0010M\u001a\u000201H\u0002J\b\u0010N\u001a\u000201H\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0014X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0014X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0017X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u001bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u001c\u001a\u0004\u0018\u00010\u001dX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\u0017X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001f\u001a\u00020 X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010!\u001a\u00020\"X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010#\u001a\u00020\"X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010$\u001a\u00020\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010%\u001a\u00020\"X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010&\u001a\u0004\u0018\u00010'X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010(\u001a\u00020\"X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010)\u001a\b\u0012\u0004\u0012\u00020+0*X\u0082\u000e¢\u0006\u0002\n\u0000R\u0012\u0010,\u001a\u0004\u0018\u00010\u0014X\u0082\u000e¢\u0006\u0004\n\u0002\u0010-R\u0010\u0010.\u001a\u0004\u0018\u00010/X\u0082\u000e¢\u0006\u0002\n\u0000R\u0012\u0010O\u001a\u00020PX\u0096\u0005¢\u0006\u0006\u001a\u0004\bQ\u0010R¨\u0006S"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/grammarspeaking/interactor/GrammarSpeakingInteractor;", "Lcom/lolaspeak/lolaspeak/modules/grammarspeaking/interactor/GrammarSpeakingInteractorInput;", "Lkotlinx/coroutines/CoroutineScope;", "presenter", "Lcom/lolaspeak/lolaspeak/modules/grammarspeaking/presenter/GrammarSpeakingPresenterInput;", "networking", "Lcom/lolaspeak/lolaspeak/modules/grammarspeaking/networking/GrammarSpeakingNetworkingInput;", "localStorage", "Lcom/lolaspeak/lolaspeak/services/localstorage/LocalStorageInput;", "recognizer", "Lcom/lolaspeak/lolaspeak/services/recognizer/RecognizerInput;", "grammarService", "Lcom/lolaspeak/lolaspeak/services/grammar/GrammarServiceType;", "remoteConfigService", "Lcom/lolaspeak/lolaspeak/services/remoteconfig/RemoteConfigServiceInput;", "mixpanelAnalytics", "Lcom/lolaspeak/lolaspeak/services/analytics/mixpanel/MixpanelAnalyticsInput;", "internalAnalyticsV2", "Lcom/lolaspeak/lolaspeak/services/analytics/internal_v2/InternalAnalyticsV2Input;", "grammarSpeakingId", "", "grammarProgramId", "isAiContent", "", "<init>", "(Lcom/lolaspeak/lolaspeak/modules/grammarspeaking/presenter/GrammarSpeakingPresenterInput;Lcom/lolaspeak/lolaspeak/modules/grammarspeaking/networking/GrammarSpeakingNetworkingInput;Lcom/lolaspeak/lolaspeak/services/localstorage/LocalStorageInput;Lcom/lolaspeak/lolaspeak/services/recognizer/RecognizerInput;Lcom/lolaspeak/lolaspeak/services/grammar/GrammarServiceType;Lcom/lolaspeak/lolaspeak/services/remoteconfig/RemoteConfigServiceInput;Lcom/lolaspeak/lolaspeak/services/analytics/mixpanel/MixpanelAnalyticsInput;Lcom/lolaspeak/lolaspeak/services/analytics/internal_v2/InternalAnalyticsV2Input;IIZ)V", "user", "Lcom/lolaspeak/lolaspeak/services/user/UserInput;", "userMediaPlayer", "Landroid/media/MediaPlayer;", "isUserAudioPlaying", "pronunciationSettings", "Lcom/lolaspeak/lolaspeak/services/remoteconfig/model/PronunciationSettings;", "recordedAudioPath", "", "recognizedText", "currentQualityFromService", "practiceSessionId", "currentTask", "Lcom/lolaspeak/lolaspeak/networking/model/grammar/GrammarSpeakingPhrase;", "lastFavoritesPhrase", "taskItems", "", "Lcom/lolaspeak/lolaspeak/modules/grammarspeaking/model/GrammarSpeakingTaskItem;", "theoryId", "Ljava/lang/Integer;", "nextPractice", "Lcom/lolaspeak/lolaspeak/networking/model/grammar/GrammarNextPractice;", "checkSecondLanguage", "", "initialize", "setRecognizerListener", "startServiceForContentType", "startPractice", "onCloseClicked", "close", "onDestroy", "toggleUserAudio", "startOverFromReward", "startOverClicked", "startOverCurrentPractice", "requestContinuePractice", "requestWordsCollectionSelector", "item", "requestFavoritesAdd", "wordsCollectionKind", "Lcom/lolaspeak/lolaspeak/modules/words/model/WordsCollectionKind;", "wordsUserPackId", "startUserAnswer", "finishUserAnswer", "sendUserAnswer", "cancelUserAnswer", "requireRewardScreen", "requestGrammar", "requestIssue", "requestTheory", "requestNextPractice", "playUserAudio", "stopUserAudio", "coroutineContext", "Lkotlin/coroutines/CoroutineContext;", "getCoroutineContext", "()Lkotlin/coroutines/CoroutineContext;", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class GrammarSpeakingInteractor implements GrammarSpeakingInteractorInput, CoroutineScope {
    private final /* synthetic */ CoroutineScope $$delegate_0;
    private int currentQualityFromService;
    private GrammarSpeakingPhrase currentTask;
    private final int grammarProgramId;
    private final GrammarServiceType grammarService;
    private final int grammarSpeakingId;
    private final InternalAnalyticsV2Input internalAnalyticsV2;
    private final boolean isAiContent;
    private boolean isUserAudioPlaying;
    private String lastFavoritesPhrase;
    private final LocalStorageInput localStorage;
    private final MixpanelAnalyticsInput mixpanelAnalytics;
    private final GrammarSpeakingNetworkingInput networking;
    private GrammarNextPractice nextPractice;
    private String practiceSessionId;
    private final GrammarSpeakingPresenterInput presenter;
    private final PronunciationSettings pronunciationSettings;
    private String recognizedText;
    private final RecognizerInput recognizer;
    private String recordedAudioPath;
    private final RemoteConfigServiceInput remoteConfigService;
    private List<GrammarSpeakingTaskItem> taskItems;
    private Integer theoryId;
    private final UserInput user;
    private MediaPlayer userMediaPlayer;

    /* compiled from: GrammarSpeakingInteractor.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[GrammarSpeakingPhraseContentKind.values().length];
            try {
                iArr[GrammarSpeakingPhraseContentKind.TEXT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    @Override // kotlinx.coroutines.CoroutineScope
    public CoroutineContext getCoroutineContext() {
        return this.$$delegate_0.getCoroutineContext();
    }

    public GrammarSpeakingInteractor(GrammarSpeakingPresenterInput presenter, GrammarSpeakingNetworkingInput networking, LocalStorageInput localStorage, RecognizerInput recognizer, GrammarServiceType grammarService, RemoteConfigServiceInput remoteConfigService, MixpanelAnalyticsInput mixpanelAnalytics, InternalAnalyticsV2Input internalAnalyticsV2, int i, int i2, boolean z) {
        Intrinsics.checkNotNullParameter(presenter, "presenter");
        Intrinsics.checkNotNullParameter(networking, "networking");
        Intrinsics.checkNotNullParameter(localStorage, "localStorage");
        Intrinsics.checkNotNullParameter(recognizer, "recognizer");
        Intrinsics.checkNotNullParameter(grammarService, "grammarService");
        Intrinsics.checkNotNullParameter(remoteConfigService, "remoteConfigService");
        Intrinsics.checkNotNullParameter(mixpanelAnalytics, "mixpanelAnalytics");
        Intrinsics.checkNotNullParameter(internalAnalyticsV2, "internalAnalyticsV2");
        this.$$delegate_0 = CoroutineScopeKt.MainScope();
        this.presenter = presenter;
        this.networking = networking;
        this.localStorage = localStorage;
        this.recognizer = recognizer;
        this.grammarService = grammarService;
        this.remoteConfigService = remoteConfigService;
        this.mixpanelAnalytics = mixpanelAnalytics;
        this.internalAnalyticsV2 = internalAnalyticsV2;
        this.grammarSpeakingId = i;
        this.grammarProgramId = i2;
        this.isAiContent = z;
        this.user = new User();
        this.pronunciationSettings = remoteConfigService.getPronunciationSettings();
        this.recordedAudioPath = "";
        this.recognizedText = "";
        this.practiceSessionId = "";
        this.lastFavoritesPhrase = "";
        this.taskItems = new ArrayList();
    }

    @Override // com.lolaspeak.lolaspeak.modules.grammarspeaking.interactor.GrammarSpeakingInteractorInput
    public void checkSecondLanguage() {
        if (Intrinsics.areEqual(this.localStorage.getCurrentLanguage(), UserLanguageHelper.ENG_LANG_CODE)) {
            String secondLanguage = this.localStorage.getSecondLanguage();
            Intrinsics.checkNotNullExpressionValue(secondLanguage, "getSecondLanguage(...)");
            if (secondLanguage.length() == 0 && !this.localStorage.getSecondLanguageGrammarShown(this.user.getId())) {
                this.localStorage.setSecondLanguageGrammarShown(this.user.getId(), true);
                this.presenter.presentLanguagesScreen();
                return;
            }
        }
        initialize();
    }

    @Override // com.lolaspeak.lolaspeak.modules.grammarspeaking.interactor.GrammarSpeakingInteractorInput
    public void initialize() {
        setRecognizerListener();
        startPractice();
    }

    private final void setRecognizerListener() {
        this.recognizer.setListener(new RecognizerInput.Callback() { // from class: com.lolaspeak.lolaspeak.modules.grammarspeaking.interactor.GrammarSpeakingInteractor$setRecognizerListener$1
            @Override // com.lolaspeak.lolaspeak.services.recognizer.RecognizerInput.Callback
            public void onFinalResult(int index, String hypothesis) {
                Intrinsics.checkNotNullParameter(hypothesis, "hypothesis");
            }

            @Override // com.lolaspeak.lolaspeak.services.recognizer.RecognizerInput.Callback
            public void onRecognized(int index, String hypothesis) {
                Intrinsics.checkNotNullParameter(hypothesis, "hypothesis");
            }

            @Override // com.lolaspeak.lolaspeak.services.recognizer.RecognizerInput.Callback
            public void onFileRecorded(int index, String filepath) {
                GrammarSpeakingPresenterInput grammarSpeakingPresenterInput;
                Intrinsics.checkNotNullParameter(filepath, "filepath");
                GrammarSpeakingInteractor.this.recordedAudioPath = filepath;
                grammarSpeakingPresenterInput = GrammarSpeakingInteractor.this.presenter;
                grammarSpeakingPresenterInput.presentRecordingFinished();
                GrammarSpeakingInteractor.this.startServiceForContentType();
            }

            @Override // com.lolaspeak.lolaspeak.services.recognizer.RecognizerInput.Callback
            public void onError(String error) {
                RecognizerInput recognizerInput;
                GrammarSpeakingPresenterInput grammarSpeakingPresenterInput;
                Intrinsics.checkNotNullParameter(error, "error");
                recognizerInput = GrammarSpeakingInteractor.this.recognizer;
                recognizerInput.cancel();
                grammarSpeakingPresenterInput = GrammarSpeakingInteractor.this.presenter;
                grammarSpeakingPresenterInput.presentRecognitionError();
                GrammarSpeakingInteractor.this.cancelUserAnswer();
            }

            @Override // com.lolaspeak.lolaspeak.services.recognizer.RecognizerInput.Callback
            public void onUserIsSpeaking(boolean isSpeaking) {
                GrammarSpeakingPresenterInput grammarSpeakingPresenterInput;
                grammarSpeakingPresenterInput = GrammarSpeakingInteractor.this.presenter;
                grammarSpeakingPresenterInput.presentUserIsSpeaking(isSpeaking);
            }

            @Override // com.lolaspeak.lolaspeak.services.recognizer.RecognizerInput.Callback
            public void onUserSpeechAmplitude(int amplitude) {
                GrammarSpeakingPresenterInput grammarSpeakingPresenterInput;
                grammarSpeakingPresenterInput = GrammarSpeakingInteractor.this.presenter;
                grammarSpeakingPresenterInput.presentUserSpeechAmplitude(amplitude);
            }

            @Override // com.lolaspeak.lolaspeak.services.recognizer.RecognizerInput.Callback
            public void onRecognitionStart() {
                GrammarSpeakingInteractor.this.recordedAudioPath = "";
                GrammarSpeakingInteractor.this.recognizedText = "";
                GrammarSpeakingInteractor.this.currentQualityFromService = 0;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void startServiceForContentType() {
        GrammarSpeakingPhrase grammarSpeakingPhrase = this.currentTask;
        if (grammarSpeakingPhrase == null) {
            return;
        }
        if (WhenMappings.$EnumSwitchMapping$0[grammarSpeakingPhrase.getContentType().ordinal()] == 1) {
            BuildersKt.launch(this, Dispatchers.getIO(), null, new GrammarSpeakingInteractor$startServiceForContentType$1(this, grammarSpeakingPhrase, null), 2, null);
            return;
        }
        throw new NoWhenBranchMatchedException();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void startPractice() {
        String uuid = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(uuid, "toString(...)");
        this.practiceSessionId = uuid;
        BuildersKt.launch(this, Dispatchers.getIO(), null, new GrammarSpeakingInteractor$startPractice$1(this, null), 2, null);
    }

    @Override // com.lolaspeak.lolaspeak.modules.grammarspeaking.interactor.GrammarSpeakingInteractorInput
    public void onCloseClicked() {
        close();
    }

    @Override // com.lolaspeak.lolaspeak.modules.grammarspeaking.interactor.GrammarSpeakingInteractorInput
    public void close() {
        this.presenter.close();
    }

    @Override // com.lolaspeak.lolaspeak.modules.grammarspeaking.interactor.GrammarSpeakingInteractorInput
    public void onDestroy() {
        stopUserAudio();
        this.recognizer.destroy();
    }

    @Override // com.lolaspeak.lolaspeak.modules.grammarspeaking.interactor.GrammarSpeakingInteractorInput
    public void toggleUserAudio() {
        if (this.isUserAudioPlaying) {
            stopUserAudio();
        } else {
            playUserAudio();
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.grammarspeaking.interactor.GrammarSpeakingInteractorInput
    public void startOverFromReward() {
        startOverCurrentPractice();
    }

    @Override // com.lolaspeak.lolaspeak.modules.grammarspeaking.interactor.GrammarSpeakingInteractorInput
    public void startOverClicked() {
        startOverCurrentPractice();
    }

    private final void startOverCurrentPractice() {
        this.presenter.presentTaskItems(CollectionsKt.emptyList());
        this.presenter.presentProgressBarProgress(0);
        this.presenter.presentContinueViewHidden();
        BuildersKt.launch(this, Dispatchers.getIO(), null, new GrammarSpeakingInteractor$startOverCurrentPractice$1(this, null), 2, null);
    }

    @Override // com.lolaspeak.lolaspeak.modules.grammarspeaking.interactor.GrammarSpeakingInteractorInput
    public void requestContinuePractice() {
        this.presenter.presentContinueViewHidden();
        this.presenter.presentUserInputControlsView();
    }

    @Override // com.lolaspeak.lolaspeak.modules.grammarspeaking.interactor.GrammarSpeakingInteractorInput
    public void requestWordsCollectionSelector(GrammarSpeakingTaskItem item) {
        Intrinsics.checkNotNullParameter(item, "item");
        stopUserAudio();
        finishUserAnswer();
        this.lastFavoritesPhrase = item.getRecognizedText();
        this.presenter.presentWordsCollectionSelector();
    }

    @Override // com.lolaspeak.lolaspeak.modules.grammarspeaking.interactor.GrammarSpeakingInteractorInput
    public void requestFavoritesAdd(WordsCollectionKind wordsCollectionKind, int wordsUserPackId) {
        Intrinsics.checkNotNullParameter(wordsCollectionKind, "wordsCollectionKind");
        if (this.lastFavoritesPhrase.length() > 0) {
            this.presenter.presentFavoritesScreen(this.lastFavoritesPhrase, wordsCollectionKind, wordsUserPackId);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.grammarspeaking.interactor.GrammarSpeakingInteractorInput
    public void startUserAnswer() {
        GrammarSpeakingPhrase grammarSpeakingPhrase = this.currentTask;
        if (grammarSpeakingPhrase == null) {
            return;
        }
        this.presenter.presentHintButtonState(false);
        this.recognizer.start(grammarSpeakingPhrase.getId(), grammarSpeakingPhrase.getContent().getEnglishSentence(), (((long) Math.ceil(grammarSpeakingPhrase.getContent().getEnglishSentence().length() / this.pronunciationSettings.getPhonemesPerSecond())) * 1000) + 2000, this.pronunciationSettings.getEndOfSpeechTimeout(), false);
    }

    @Override // com.lolaspeak.lolaspeak.modules.grammarspeaking.interactor.GrammarSpeakingInteractorInput
    public void finishUserAnswer() {
        this.recognizer.stop();
    }

    @Override // com.lolaspeak.lolaspeak.modules.grammarspeaking.interactor.GrammarSpeakingInteractorInput
    public void sendUserAnswer() {
        stopUserAudio();
        this.presenter.presentEmptyResult();
        this.presenter.presentChatComponentWaiting();
        GrammarSpeakingPhrase grammarSpeakingPhrase = this.currentTask;
        if (grammarSpeakingPhrase == null) {
            return;
        }
        BuildersKt.launch(this, Dispatchers.getMain(), null, new GrammarSpeakingInteractor$sendUserAnswer$1(this, grammarSpeakingPhrase, null), 2, null);
    }

    @Override // com.lolaspeak.lolaspeak.modules.grammarspeaking.interactor.GrammarSpeakingInteractorInput
    public void cancelUserAnswer() {
        stopUserAudio();
        this.presenter.presentEmptyResult();
        this.presenter.presentHintButtonState(true);
    }

    @Override // com.lolaspeak.lolaspeak.modules.grammarspeaking.interactor.GrammarSpeakingInteractorInput
    public void requireRewardScreen() {
        boolean z;
        this.mixpanelAnalytics.GRAMMAR_VIEW_SPEAKING_RESULT();
        List<GrammarSpeakingTaskItem> list = this.taskItems;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        Iterator<T> it = list.iterator();
        while (true) {
            z = false;
            int i = 0;
            z = false;
            if (!it.hasNext()) {
                break;
            }
            if (((GrammarSpeakingTaskItem) it.next()).getCorrect()) {
                i = 100;
            }
            arrayList.add(Integer.valueOf(i));
        }
        double averageOfInt = CollectionsKt.averageOfInt(arrayList);
        int roundToInt = Double.isNaN(averageOfInt) ? 0 : MathKt.roundToInt(averageOfInt);
        if (this.nextPractice != null && !this.isAiContent) {
            z = true;
        }
        this.presenter.presentRewardScreen(roundToInt, z);
    }

    @Override // com.lolaspeak.lolaspeak.modules.grammarspeaking.interactor.GrammarSpeakingInteractorInput
    public void requestGrammar() {
        this.mixpanelAnalytics.GRAMMAR_VIEW_SPEAKING_MISTAKE_DETAILS();
        stopUserAudio();
        GrammarSpeakingPhrase grammarSpeakingPhrase = this.currentTask;
        if (grammarSpeakingPhrase == null) {
            return;
        }
        this.presenter.presentGrammar(this.recognizedText, grammarSpeakingPhrase.getContent().getEnglishSentence(), grammarSpeakingPhrase.getContent().getTextSource(), grammarSpeakingPhrase.getContent().getTextToShow());
    }

    @Override // com.lolaspeak.lolaspeak.modules.grammarspeaking.interactor.GrammarSpeakingInteractorInput
    public void requestIssue() {
        this.presenter.presentIssueReportModal(this.grammarSpeakingId);
    }

    @Override // com.lolaspeak.lolaspeak.modules.grammarspeaking.interactor.GrammarSpeakingInteractorInput
    public void requestTheory() {
        stopUserAudio();
        finishUserAnswer();
        Integer num = this.theoryId;
        if (num != null) {
            this.presenter.presentTheory(num.intValue(), this.isAiContent);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.grammarspeaking.interactor.GrammarSpeakingInteractorInput
    public void requestNextPractice() {
        GrammarNextPractice grammarNextPractice = this.nextPractice;
        if (grammarNextPractice != null) {
            GrammarSpeakingPresenterInput grammarSpeakingPresenterInput = this.presenter;
            Intrinsics.checkNotNull(grammarNextPractice);
            grammarSpeakingPresenterInput.presentActivityResult(grammarNextPractice);
        }
        this.presenter.close();
    }

    private final void playUserAudio() {
        if (this.recordedAudioPath.length() > 0) {
            this.isUserAudioPlaying = true;
            this.presenter.presentReplayUserAudioButtonState(true);
            MediaPlayer mediaPlayer = new MediaPlayer();
            this.userMediaPlayer = mediaPlayer;
            Intrinsics.checkNotNull(mediaPlayer);
            mediaPlayer.setOnCompletionListener(new MediaPlayer.OnCompletionListener() { // from class: com.lolaspeak.lolaspeak.modules.grammarspeaking.interactor.GrammarSpeakingInteractor$$ExternalSyntheticLambda0
                @Override // android.media.MediaPlayer.OnCompletionListener
                public final void onCompletion(MediaPlayer mediaPlayer2) {
                    GrammarSpeakingInteractor.playUserAudio$lambda$0(GrammarSpeakingInteractor.this, mediaPlayer2);
                }
            });
            MediaPlayer mediaPlayer2 = this.userMediaPlayer;
            Intrinsics.checkNotNull(mediaPlayer2);
            mediaPlayer2.setOnErrorListener(new MediaPlayer.OnErrorListener() { // from class: com.lolaspeak.lolaspeak.modules.grammarspeaking.interactor.GrammarSpeakingInteractor$$ExternalSyntheticLambda1
                @Override // android.media.MediaPlayer.OnErrorListener
                public final boolean onError(MediaPlayer mediaPlayer3, int i, int i2) {
                    boolean playUserAudio$lambda$1;
                    playUserAudio$lambda$1 = GrammarSpeakingInteractor.playUserAudio$lambda$1(GrammarSpeakingInteractor.this, mediaPlayer3, i, i2);
                    return playUserAudio$lambda$1;
                }
            });
            MediaPlayer mediaPlayer3 = this.userMediaPlayer;
            Intrinsics.checkNotNull(mediaPlayer3);
            mediaPlayer3.setAudioAttributes(new AudioAttributes.Builder().setContentType(2).setUsage(1).build());
            try {
                MediaPlayer mediaPlayer4 = this.userMediaPlayer;
                Intrinsics.checkNotNull(mediaPlayer4);
                mediaPlayer4.setDataSource(this.recordedAudioPath);
                MediaPlayer mediaPlayer5 = this.userMediaPlayer;
                Intrinsics.checkNotNull(mediaPlayer5);
                mediaPlayer5.setOnPreparedListener(new MediaPlayer.OnPreparedListener() { // from class: com.lolaspeak.lolaspeak.modules.grammarspeaking.interactor.GrammarSpeakingInteractor$$ExternalSyntheticLambda2
                    @Override // android.media.MediaPlayer.OnPreparedListener
                    public final void onPrepared(MediaPlayer mediaPlayer6) {
                        mediaPlayer6.start();
                    }
                });
                MediaPlayer mediaPlayer6 = this.userMediaPlayer;
                Intrinsics.checkNotNull(mediaPlayer6);
                mediaPlayer6.prepareAsync();
            } catch (IOException unused) {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void playUserAudio$lambda$0(GrammarSpeakingInteractor grammarSpeakingInteractor, MediaPlayer mediaPlayer) {
        grammarSpeakingInteractor.isUserAudioPlaying = false;
        grammarSpeakingInteractor.presenter.presentReplayUserAudioButtonState(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean playUserAudio$lambda$1(GrammarSpeakingInteractor grammarSpeakingInteractor, MediaPlayer mediaPlayer, int i, int i2) {
        grammarSpeakingInteractor.isUserAudioPlaying = false;
        grammarSpeakingInteractor.presenter.presentReplayUserAudioButtonState(false);
        return false;
    }

    private final void stopUserAudio() {
        MediaPlayer mediaPlayer;
        this.isUserAudioPlaying = false;
        this.presenter.presentReplayUserAudioButtonState(false);
        try {
            MediaPlayer mediaPlayer2 = this.userMediaPlayer;
            if (mediaPlayer2 != null && mediaPlayer2.isPlaying() && (mediaPlayer = this.userMediaPlayer) != null) {
                mediaPlayer.stop();
            }
            MediaPlayer mediaPlayer3 = this.userMediaPlayer;
            if (mediaPlayer3 != null) {
                mediaPlayer3.reset();
            }
            MediaPlayer mediaPlayer4 = this.userMediaPlayer;
            if (mediaPlayer4 != null) {
                mediaPlayer4.release();
            }
            this.userMediaPlayer = null;
        } catch (Exception unused) {
            MediaPlayer mediaPlayer5 = this.userMediaPlayer;
            if (mediaPlayer5 != null) {
                mediaPlayer5.release();
            }
            this.userMediaPlayer = null;
        } catch (Throwable th) {
            MediaPlayer mediaPlayer6 = this.userMediaPlayer;
            if (mediaPlayer6 != null) {
                mediaPlayer6.release();
            }
            this.userMediaPlayer = null;
            throw th;
        }
    }
}
