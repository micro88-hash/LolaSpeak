package com.lolaspeak.lolaspeak.modules.wordstolearn.interactor;

import com.lolaspeak.lolaspeak.modules.languages.helpers.UserLanguageHelper;
import com.lolaspeak.lolaspeak.modules.words.networking.WordsNetworkingInput;
import com.lolaspeak.lolaspeak.modules.wordstolearn.model.WordsToLearnItem;
import com.lolaspeak.lolaspeak.modules.wordstolearn.networking.WordsToLearnNetworkingInput;
import com.lolaspeak.lolaspeak.modules.wordstolearn.presenter.WordsToLearnPresenterInput;
import com.lolaspeak.lolaspeak.networking.model.words.wordstolearn.WordSelectionAnswer;
import com.lolaspeak.lolaspeak.services.analytics.internal_v2.InternalAnalyticsV2Input;
import com.lolaspeak.lolaspeak.services.analytics.internal_v2.model.NewOldTestVariant;
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.MixpanelAnalyticsInput;
import com.lolaspeak.lolaspeak.services.localstorage.LocalStorageInput;
import com.lolaspeak.lolaspeak.services.user.User;
import com.lolaspeak.lolaspeak.services.user.UserInput;
import io.sentry.SentryBaseEvent;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Intrinsics;
import kotlin.random.Random;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;

/* compiled from: WordsToLearnInteractor.kt */
@Metadata(d1 = {"\u0000\u0084\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010#\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 <2\u00020\u00012\u00020\u0002:\u0001<BO\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\u0006\u0010\r\u001a\u00020\u000e\u0012\u0006\u0010\u000f\u001a\u00020\u0010\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\u0006\u0010\u0012\u001a\u00020\u0013¢\u0006\u0004\b\u0014\u0010\u0015J\b\u0010+\u001a\u00020,H\u0016J\b\u0010-\u001a\u00020,H\u0016J\b\u0010.\u001a\u00020,H\u0016J\b\u0010/\u001a\u00020,H\u0016J\b\u00100\u001a\u00020,H\u0016J\b\u00101\u001a\u00020,H\u0002J\b\u00102\u001a\u00020,H\u0016J\b\u00103\u001a\u00020,H\u0016J\b\u00104\u001a\u00020,H\u0016J\b\u00105\u001a\u00020,H\u0016J\b\u00106\u001a\u00020,H\u0002J\b\u00107\u001a\u00020,H\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0017X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00100\u0019X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00100\u0019X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001d0\u001cX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020 0\u001fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010!\u001a\u00020\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\"\u001a\u00020#X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010$\u001a\u00020\u0013X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010%\u001a\u0004\u0018\u00010 8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b&\u0010'R\u000e\u0010(\u001a\u00020\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010)\u001a\u00020*X\u0082\u0004¢\u0006\u0002\n\u0000R\u0012\u00108\u001a\u000209X\u0096\u0005¢\u0006\u0006\u001a\u0004\b:\u0010;¨\u0006="}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/wordstolearn/interactor/WordsToLearnInteractor;", "Lcom/lolaspeak/lolaspeak/modules/wordstolearn/interactor/WordsToLearnInteractorInput;", "Lkotlinx/coroutines/CoroutineScope;", "presenter", "Lcom/lolaspeak/lolaspeak/modules/wordstolearn/presenter/WordsToLearnPresenterInput;", "wordsToLearnNetworking", "Lcom/lolaspeak/lolaspeak/modules/wordstolearn/networking/WordsToLearnNetworkingInput;", "wordsNetworking", "Lcom/lolaspeak/lolaspeak/modules/words/networking/WordsNetworkingInput;", "localStorage", "Lcom/lolaspeak/lolaspeak/services/localstorage/LocalStorageInput;", "mixpanelAnalytics", "Lcom/lolaspeak/lolaspeak/services/analytics/mixpanel/MixpanelAnalyticsInput;", "internalAnalyticsV2", "Lcom/lolaspeak/lolaspeak/services/analytics/internal_v2/InternalAnalyticsV2Input;", "journeyItemId", "", "aiContentId", "useWordFromWidget", "", "<init>", "(Lcom/lolaspeak/lolaspeak/modules/wordstolearn/presenter/WordsToLearnPresenterInput;Lcom/lolaspeak/lolaspeak/modules/wordstolearn/networking/WordsToLearnNetworkingInput;Lcom/lolaspeak/lolaspeak/modules/words/networking/WordsNetworkingInput;Lcom/lolaspeak/lolaspeak/services/localstorage/LocalStorageInput;Lcom/lolaspeak/lolaspeak/services/analytics/mixpanel/MixpanelAnalyticsInput;Lcom/lolaspeak/lolaspeak/services/analytics/internal_v2/InternalAnalyticsV2Input;IIZ)V", "user", "Lcom/lolaspeak/lolaspeak/services/user/UserInput;", "selectedWords", "", "skippedWords", "wordSelectionAnswers", "", "Lcom/lolaspeak/lolaspeak/networking/model/words/wordstolearn/WordSelectionAnswer;", "wordsToLearn", "", "Lcom/lolaspeak/lolaspeak/modules/wordstolearn/model/WordsToLearnItem;", "currentWordIndex", "isLoading", "Ljava/util/concurrent/atomic/AtomicBoolean;", "showTranslation", "currentWord", "getCurrentWord", "()Lcom/lolaspeak/lolaspeak/modules/wordstolearn/model/WordsToLearnItem;", "desiredWordsCount", "wordAlgoModel", "Lcom/lolaspeak/lolaspeak/services/analytics/internal_v2/model/NewOldTestVariant;", "initialize", "", "requestToClose", "reportIssue", "skipCurrentWord", "learnCurrentWord", "finishWithSelectedWords", "playCurrentWordSound", "stopCurrentWordSound", "requestScrollToCurrentWord", "requestPracticeIfNoMoreWords", "finishWithAlreadyLearnedWords", "showNextWord", "coroutineContext", "Lkotlin/coroutines/CoroutineContext;", "getCoroutineContext", "()Lkotlin/coroutines/CoroutineContext;", "Companion", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class WordsToLearnInteractor implements WordsToLearnInteractorInput, CoroutineScope {
    private static final int DEFAULT_WORDS_COUNT = 2;
    private final /* synthetic */ CoroutineScope $$delegate_0;
    private final int aiContentId;
    private int currentWordIndex;
    private int desiredWordsCount;
    private final InternalAnalyticsV2Input internalAnalyticsV2;
    private AtomicBoolean isLoading;
    private final int journeyItemId;
    private final LocalStorageInput localStorage;
    private final MixpanelAnalyticsInput mixpanelAnalytics;
    private final WordsToLearnPresenterInput presenter;
    private final Set<Integer> selectedWords;
    private final boolean showTranslation;
    private final Set<Integer> skippedWords;
    private final boolean useWordFromWidget;
    private final UserInput user;
    private final NewOldTestVariant wordAlgoModel;
    private final List<WordSelectionAnswer> wordSelectionAnswers;
    private final WordsNetworkingInput wordsNetworking;
    private List<WordsToLearnItem> wordsToLearn;
    private final WordsToLearnNetworkingInput wordsToLearnNetworking;

    @Override // kotlinx.coroutines.CoroutineScope
    public CoroutineContext getCoroutineContext() {
        return this.$$delegate_0.getCoroutineContext();
    }

    public WordsToLearnInteractor(WordsToLearnPresenterInput presenter, WordsToLearnNetworkingInput wordsToLearnNetworking, WordsNetworkingInput wordsNetworking, LocalStorageInput localStorage, MixpanelAnalyticsInput mixpanelAnalytics, InternalAnalyticsV2Input internalAnalyticsV2, int i, int i2, boolean z) {
        Intrinsics.checkNotNullParameter(presenter, "presenter");
        Intrinsics.checkNotNullParameter(wordsToLearnNetworking, "wordsToLearnNetworking");
        Intrinsics.checkNotNullParameter(wordsNetworking, "wordsNetworking");
        Intrinsics.checkNotNullParameter(localStorage, "localStorage");
        Intrinsics.checkNotNullParameter(mixpanelAnalytics, "mixpanelAnalytics");
        Intrinsics.checkNotNullParameter(internalAnalyticsV2, "internalAnalyticsV2");
        this.$$delegate_0 = CoroutineScopeKt.MainScope();
        this.presenter = presenter;
        this.wordsToLearnNetworking = wordsToLearnNetworking;
        this.wordsNetworking = wordsNetworking;
        this.localStorage = localStorage;
        this.mixpanelAnalytics = mixpanelAnalytics;
        this.internalAnalyticsV2 = internalAnalyticsV2;
        this.journeyItemId = i;
        this.aiContentId = i2;
        this.useWordFromWidget = z;
        this.user = new User();
        this.selectedWords = new LinkedHashSet();
        this.skippedWords = new LinkedHashSet();
        this.wordSelectionAnswers = new ArrayList();
        this.wordsToLearn = CollectionsKt.emptyList();
        this.isLoading = new AtomicBoolean(false);
        this.showTranslation = !Intrinsics.areEqual(localStorage.getCurrentLanguage(), UserLanguageHelper.ENG_LANG_CODE);
        this.wordAlgoModel = (NewOldTestVariant) CollectionsKt.random(NewOldTestVariant.getEntries(), Random.INSTANCE);
    }

    private final WordsToLearnItem getCurrentWord() {
        return (WordsToLearnItem) CollectionsKt.getOrNull(this.wordsToLearn, this.currentWordIndex);
    }

    @Override // com.lolaspeak.lolaspeak.modules.wordstolearn.interactor.WordsToLearnInteractorInput
    public void initialize() {
        BuildersKt.launch(this, Dispatchers.getIO(), null, new WordsToLearnInteractor$initialize$1(this, null), 2, null);
    }

    @Override // com.lolaspeak.lolaspeak.modules.wordstolearn.interactor.WordsToLearnInteractorInput
    public void requestToClose() {
        BuildersKt.launch(this, Dispatchers.getIO(), null, new WordsToLearnInteractor$requestToClose$1(this, null), 2, null);
    }

    @Override // com.lolaspeak.lolaspeak.modules.wordstolearn.interactor.WordsToLearnInteractorInput
    public void reportIssue() {
        WordsToLearnItem currentWord = getCurrentWord();
        if (currentWord != null) {
            this.presenter.presentIssueReportModal(currentWord.getId());
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.wordstolearn.interactor.WordsToLearnInteractorInput
    public void skipCurrentWord() {
        if (this.isLoading.get()) {
            return;
        }
        WordsToLearnItem currentWord = getCurrentWord();
        if (currentWord != null) {
            this.skippedWords.add(Integer.valueOf(currentWord.getId()));
            this.wordSelectionAnswers.add(new WordSelectionAnswer(currentWord.getId(), true));
        }
        showNextWord();
    }

    @Override // com.lolaspeak.lolaspeak.modules.wordstolearn.interactor.WordsToLearnInteractorInput
    public void learnCurrentWord() {
        if (this.isLoading.get()) {
            return;
        }
        WordsToLearnItem currentWord = getCurrentWord();
        if (currentWord != null) {
            this.selectedWords.add(Integer.valueOf(currentWord.getId()));
            this.wordSelectionAnswers.add(new WordSelectionAnswer(currentWord.getId(), false));
        }
        this.presenter.presentSelectedWordsCount(this.selectedWords.size());
        if (this.selectedWords.size() == this.desiredWordsCount) {
            finishWithSelectedWords();
        } else {
            showNextWord();
        }
    }

    private final void finishWithSelectedWords() {
        this.isLoading.set(true);
        this.presenter.presentButtonsEnabledState(false);
        WordsToLearnInteractor wordsToLearnInteractor = this;
        BuildersKt.launch(wordsToLearnInteractor, Dispatchers.getIO(), null, new WordsToLearnInteractor$finishWithSelectedWords$1(this, null), 2, null);
        BuildersKt.launch(wordsToLearnInteractor, Dispatchers.getIO(), null, new WordsToLearnInteractor$finishWithSelectedWords$2(this, null), 2, null);
    }

    @Override // com.lolaspeak.lolaspeak.modules.wordstolearn.interactor.WordsToLearnInteractorInput
    public void playCurrentWordSound() {
        if (getCurrentWord() != null) {
            WordsToLearnItem currentWord = getCurrentWord();
            Intrinsics.checkNotNull(currentWord);
            if (currentWord.getAudio().length() > 0) {
                WordsToLearnPresenterInput wordsToLearnPresenterInput = this.presenter;
                WordsToLearnItem currentWord2 = getCurrentWord();
                Intrinsics.checkNotNull(currentWord2);
                wordsToLearnPresenterInput.presentWordSoundPlay(currentWord2.getAudio());
            }
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.wordstolearn.interactor.WordsToLearnInteractorInput
    public void stopCurrentWordSound() {
        this.presenter.presentWordSoundStop();
    }

    @Override // com.lolaspeak.lolaspeak.modules.wordstolearn.interactor.WordsToLearnInteractorInput
    public void requestScrollToCurrentWord() {
        this.presenter.presentWordItem(this.currentWordIndex);
    }

    @Override // com.lolaspeak.lolaspeak.modules.wordstolearn.interactor.WordsToLearnInteractorInput
    public void requestPracticeIfNoMoreWords() {
        if (!this.selectedWords.isEmpty()) {
            finishWithSelectedWords();
        } else {
            finishWithAlreadyLearnedWords();
        }
    }

    private final void finishWithAlreadyLearnedWords() {
        BuildersKt.launch(this, Dispatchers.getIO(), null, new WordsToLearnInteractor$finishWithAlreadyLearnedWords$1(this, null), 2, null);
    }

    private final void showNextWord() {
        stopCurrentWordSound();
        int i = this.currentWordIndex + 1;
        if (i < this.wordsToLearn.size()) {
            this.currentWordIndex = i;
            requestScrollToCurrentWord();
        } else {
            if (this.aiContentId != 0) {
                finishWithSelectedWords();
                return;
            }
            this.isLoading.set(true);
            this.presenter.presentButtonsEnabledState(false);
            BuildersKt.launch(this, Dispatchers.getIO(), null, new WordsToLearnInteractor$showNextWord$1(this, i, null), 2, null);
        }
    }
}
