package com.lolaspeak.lolaspeak.modules.languagetest.interactor;

import androidx.media3.common.PlaybackException;
import com.google.android.gms.common.ConnectionResult;
import com.lolaspeak.lolaspeak.modules.firstlaunch.model.FirstLaunchListItem;
import com.lolaspeak.lolaspeak.modules.languagetest.model.LanguageTestState;
import com.lolaspeak.lolaspeak.modules.languagetest.model.VocabularyTestPage;
import com.lolaspeak.lolaspeak.modules.languagetest.model.VocabularyTestWordsLevel;
import com.lolaspeak.lolaspeak.modules.languagetest.networking.LanguageTestNetworkingInput;
import com.lolaspeak.lolaspeak.modules.languagetest.presenter.LanguageTestPresenterInput;
import com.lolaspeak.lolaspeak.modules.wordstolearn.networking.WordsToLearnNetworkingInput;
import com.lolaspeak.lolaspeak.networking.model.words.wordstolearn.VocabularyTestAnswer;
import com.lolaspeak.lolaspeak.networking.model.words.wordstolearn.VocabularyTestWord;
import com.lolaspeak.lolaspeak.services.analytics.internal_v2.model.NewOldTestVariant;
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.MixpanelAnalyticsInput;
import com.lolaspeak.lolaspeak.services.localstorage.LocalStorageInput;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.TuplesKt;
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

/* compiled from: LanguageTestInteractor.kt */
@Metadata(d1 = {"\u0000\u0090\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010%\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u00012\u00020\u0002BG\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\u0006\u0010\r\u001a\u00020\u000e\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0010\u001a\u00020\u000e¢\u0006\u0004\b\u0011\u0010\u0012J\b\u0010$\u001a\u00020%H\u0016J\u001e\u0010&\u001a\u00020'2\u0006\u0010(\u001a\u00020)2\f\u0010*\u001a\b\u0012\u0004\u0012\u00020+0\u001dH\u0002J\b\u0010,\u001a\u00020%H\u0016J\u0010\u0010-\u001a\u00020%2\u0006\u0010.\u001a\u00020\u000eH\u0002J\u001e\u0010/\u001a\u00020%2\u0006\u0010(\u001a\u00020)2\f\u00100\u001a\b\u0012\u0004\u0012\u0002010\u001dH\u0016J\b\u00102\u001a\u00020%H\u0016J\b\u00103\u001a\u00020%H\u0016J\b\u00104\u001a\u00020%H\u0002J\u0016\u00105\u001a\u0010\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u0016\u0018\u000106H\u0002J\b\u00107\u001a\u00020%H\u0002J\u000e\u00108\u001a\u00020%H\u0082@¢\u0006\u0002\u00109J\b\u0010:\u001a\u00020%H\u0002J\b\u0010;\u001a\u00020%H\u0002J\b\u0010<\u001a\u00020%H\u0002J\b\u0010=\u001a\u00020%H\u0002J\u0014\u0010>\u001a\u000e\u0012\u0004\u0012\u00020?\u0012\u0004\u0012\u00020?06H\u0002J\b\u0010@\u001a\u00020%H\u0002J\b\u0010A\u001a\u00020%H\u0002J\b\u0010B\u001a\u00020%H\u0002J\u0010\u0010C\u001a\u00020%2\u0006\u0010D\u001a\u00020\u0016H\u0016J\u0018\u0010E\u001a\u00020%2\u0006\u0010F\u001a\u00020\u00162\u0006\u0010G\u001a\u00020\u000eH\u0016J\u0018\u0010H\u001a\u00020%2\u0006\u0010F\u001a\u00020\u00162\u0006\u0010G\u001a\u00020\u000eH\u0016R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0016X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0016X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0016X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u0016X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u0016X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u0016X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001e0\u001dX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u001e0\u001dX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010 \u001a\b\u0012\u0004\u0012\u00020\u001e0\u001dX\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010!\u001a\u000e\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u000e0\"X\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010#\u001a\u000e\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u000e0\"X\u0082\u000e¢\u0006\u0002\n\u0000R\u0012\u0010I\u001a\u00020JX\u0096\u0005¢\u0006\u0006\u001a\u0004\bK\u0010L¨\u0006M"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/languagetest/interactor/LanguageTestInteractor;", "Lcom/lolaspeak/lolaspeak/modules/languagetest/interactor/LanguageTestInteractorInput;", "Lkotlinx/coroutines/CoroutineScope;", "presenter", "Lcom/lolaspeak/lolaspeak/modules/languagetest/presenter/LanguageTestPresenterInput;", "vocabularyTestNetworking", "Lcom/lolaspeak/lolaspeak/modules/languagetest/networking/LanguageTestNetworkingInput;", "wordsToLearnNetworking", "Lcom/lolaspeak/lolaspeak/modules/wordstolearn/networking/WordsToLearnNetworkingInput;", "localStorage", "Lcom/lolaspeak/lolaspeak/services/localstorage/LocalStorageInput;", "mixpanelAnalytics", "Lcom/lolaspeak/lolaspeak/services/analytics/mixpanel/MixpanelAnalyticsInput;", "startPracticeAfter", "", "showExtendedTest", "showPrepareScreen", "<init>", "(Lcom/lolaspeak/lolaspeak/modules/languagetest/presenter/LanguageTestPresenterInput;Lcom/lolaspeak/lolaspeak/modules/languagetest/networking/LanguageTestNetworkingInput;Lcom/lolaspeak/lolaspeak/modules/wordstolearn/networking/WordsToLearnNetworkingInput;Lcom/lolaspeak/lolaspeak/services/localstorage/LocalStorageInput;Lcom/lolaspeak/lolaspeak/services/analytics/mixpanel/MixpanelAnalyticsInput;ZZZ)V", "currentTestState", "Lcom/lolaspeak/lolaspeak/modules/languagetest/model/LanguageTestState;", "currentVocabularyPageIndex", "", "totalVocabularyPageCount", "currentGrammarPageIndex", "totalGrammarPageCount", "currentLexicalPageIndex", "totalLexicalPageCount", "beginnerVocabularyAnswers", "", "Lcom/lolaspeak/lolaspeak/networking/model/words/wordstolearn/VocabularyTestAnswer;", "intermediateVocabularyAnswers", "advancedVocabularyAnswers", "grammarAnswers", "", "lexicalAnswers", "initialize", "", "createVocabularyTestPage", "Lcom/lolaspeak/lolaspeak/modules/languagetest/model/VocabularyTestPage;", "level", "Lcom/lolaspeak/lolaspeak/modules/languagetest/model/VocabularyTestWordsLevel;", "words", "Lcom/lolaspeak/lolaspeak/networking/model/words/wordstolearn/VocabularyTestWord;", "requestToClose", "close", "ignorePracticeAfter", "onSelectionChanged", "items", "Lcom/lolaspeak/lolaspeak/modules/firstlaunch/model/FirstLaunchListItem;", "requestNextPage", "requestSkipPage", "showVocabularyTestResult", "calculateVocabSize", "Lkotlin/Pair;", "continueAfterVocabularyTestResult", "getWordsToLearn", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "showGrammarTestInvitation", "startGrammarTest", "skipGrammarTest", "showGrammarTestResult", "calculateGrammarLevel", "", "showLexicalTestInvitation", "startLexicalTest", "skipLexicalTest", "requestLexicalTestResult", "seconds", "onGrammarResultReceived", "itemId", "result", "onLexicalResultReceived", "coroutineContext", "Lkotlin/coroutines/CoroutineContext;", "getCoroutineContext", "()Lkotlin/coroutines/CoroutineContext;", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class LanguageTestInteractor implements LanguageTestInteractorInput, CoroutineScope {
    private final /* synthetic */ CoroutineScope $$delegate_0;
    private List<VocabularyTestAnswer> advancedVocabularyAnswers;
    private List<VocabularyTestAnswer> beginnerVocabularyAnswers;
    private int currentGrammarPageIndex;
    private int currentLexicalPageIndex;
    private LanguageTestState currentTestState;
    private int currentVocabularyPageIndex;
    private Map<Integer, Boolean> grammarAnswers;
    private List<VocabularyTestAnswer> intermediateVocabularyAnswers;
    private Map<Integer, Boolean> lexicalAnswers;
    private final LocalStorageInput localStorage;
    private final MixpanelAnalyticsInput mixpanelAnalytics;
    private final LanguageTestPresenterInput presenter;
    private final boolean showExtendedTest;
    private final boolean showPrepareScreen;
    private final boolean startPracticeAfter;
    private int totalGrammarPageCount;
    private int totalLexicalPageCount;
    private int totalVocabularyPageCount;
    private final LanguageTestNetworkingInput vocabularyTestNetworking;
    private final WordsToLearnNetworkingInput wordsToLearnNetworking;

    /* compiled from: LanguageTestInteractor.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;

        static {
            int[] iArr = new int[LanguageTestState.values().length];
            try {
                iArr[LanguageTestState.VOCABULARY_TEST.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[LanguageTestState.VOCABULARY_RESULT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[LanguageTestState.GRAMMAR_INVITATION.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[LanguageTestState.GRAMMAR_TEST.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[LanguageTestState.GRAMMAR_RESULT.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[LanguageTestState.LEXICAL_INVITATION.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[LanguageTestState.LEXICAL_TEST.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[LanguageTestState.LEXICAL_RESULT.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[VocabularyTestWordsLevel.values().length];
            try {
                iArr2[VocabularyTestWordsLevel.A1_A2.ordinal()] = 1;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr2[VocabularyTestWordsLevel.B1_B2.ordinal()] = 2;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr2[VocabularyTestWordsLevel.C1_C2.ordinal()] = 3;
            } catch (NoSuchFieldError unused11) {
            }
            $EnumSwitchMapping$1 = iArr2;
        }
    }

    @Override // kotlinx.coroutines.CoroutineScope
    public CoroutineContext getCoroutineContext() {
        return this.$$delegate_0.getCoroutineContext();
    }

    public LanguageTestInteractor(LanguageTestPresenterInput presenter, LanguageTestNetworkingInput vocabularyTestNetworking, WordsToLearnNetworkingInput wordsToLearnNetworking, LocalStorageInput localStorage, MixpanelAnalyticsInput mixpanelAnalytics, boolean z, boolean z2, boolean z3) {
        Intrinsics.checkNotNullParameter(presenter, "presenter");
        Intrinsics.checkNotNullParameter(vocabularyTestNetworking, "vocabularyTestNetworking");
        Intrinsics.checkNotNullParameter(wordsToLearnNetworking, "wordsToLearnNetworking");
        Intrinsics.checkNotNullParameter(localStorage, "localStorage");
        Intrinsics.checkNotNullParameter(mixpanelAnalytics, "mixpanelAnalytics");
        this.$$delegate_0 = CoroutineScopeKt.MainScope();
        this.presenter = presenter;
        this.vocabularyTestNetworking = vocabularyTestNetworking;
        this.wordsToLearnNetworking = wordsToLearnNetworking;
        this.localStorage = localStorage;
        this.mixpanelAnalytics = mixpanelAnalytics;
        this.startPracticeAfter = z;
        this.showExtendedTest = z2;
        this.showPrepareScreen = z3;
        this.currentTestState = LanguageTestState.VOCABULARY_TEST;
        this.beginnerVocabularyAnswers = CollectionsKt.emptyList();
        this.intermediateVocabularyAnswers = CollectionsKt.emptyList();
        this.advancedVocabularyAnswers = CollectionsKt.emptyList();
        this.grammarAnswers = new LinkedHashMap();
        this.lexicalAnswers = new LinkedHashMap();
    }

    @Override // com.lolaspeak.lolaspeak.modules.languagetest.interactor.LanguageTestInteractorInput
    public void initialize() {
        BuildersKt.launch(this, Dispatchers.getIO(), null, new LanguageTestInteractor$initialize$1(this, null), 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final VocabularyTestPage createVocabularyTestPage(VocabularyTestWordsLevel level, List<VocabularyTestWord> words) {
        List<VocabularyTestWord> list = words;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        for (VocabularyTestWord vocabularyTestWord : list) {
            arrayList.add(new FirstLaunchListItem(vocabularyTestWord.getId(), vocabularyTestWord.getTitle(), vocabularyTestWord.getTitle(), 0, false, "", 0, false, true, false));
        }
        return new VocabularyTestPage(level, arrayList);
    }

    @Override // com.lolaspeak.lolaspeak.modules.languagetest.interactor.LanguageTestInteractorInput
    public void requestToClose() {
        switch (WhenMappings.$EnumSwitchMapping$0[this.currentTestState.ordinal()]) {
            case 1:
                this.mixpanelAnalytics.VOCABULARY_TEST_SKIP();
                this.presenter.presentVocabularyTestResultHidden();
                continueAfterVocabularyTestResult();
                return;
            case 2:
                continueAfterVocabularyTestResult();
                return;
            case 3:
                this.mixpanelAnalytics.GRAMMAR_TEST_PRESS_CLOSE();
                skipGrammarTest();
                return;
            case 4:
                this.mixpanelAnalytics.GRAMMAR_TEST_PRESS_CLOSE();
                skipGrammarTest();
                return;
            case 5:
                this.mixpanelAnalytics.GRAMMAR_TEST_PRESS_CLOSE();
                showLexicalTestInvitation();
                return;
            case 6:
                this.mixpanelAnalytics.LEXICAL_TEST_PRESS_CLOSE();
                skipLexicalTest();
                return;
            case 7:
                this.mixpanelAnalytics.LEXICAL_TEST_PRESS_CLOSE();
                skipLexicalTest();
                return;
            case 8:
                this.mixpanelAnalytics.LEXICAL_TEST_PRESS_CLOSE();
                close(true);
                return;
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void close(boolean ignorePracticeAfter) {
        this.presenter.presentStartPracticeAfterResult(this.startPracticeAfter && !ignorePracticeAfter);
        this.presenter.close();
    }

    @Override // com.lolaspeak.lolaspeak.modules.languagetest.interactor.LanguageTestInteractorInput
    public void onSelectionChanged(VocabularyTestWordsLevel level, List<FirstLaunchListItem> items) {
        Intrinsics.checkNotNullParameter(level, "level");
        Intrinsics.checkNotNullParameter(items, "items");
        List<FirstLaunchListItem> list = items;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        for (FirstLaunchListItem firstLaunchListItem : list) {
            arrayList.add(new VocabularyTestAnswer(firstLaunchListItem.getId(), firstLaunchListItem.getSelected()));
        }
        ArrayList arrayList2 = arrayList;
        int i = WhenMappings.$EnumSwitchMapping$1[level.ordinal()];
        if (i == 1) {
            this.beginnerVocabularyAnswers = arrayList2;
        } else if (i == 2) {
            this.intermediateVocabularyAnswers = arrayList2;
        } else {
            if (i != 3) {
                throw new NoWhenBranchMatchedException();
            }
            this.advancedVocabularyAnswers = arrayList2;
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.languagetest.interactor.LanguageTestInteractorInput
    public void requestNextPage() {
        switch (WhenMappings.$EnumSwitchMapping$0[this.currentTestState.ordinal()]) {
            case 1:
                int i = this.currentVocabularyPageIndex;
                if (i < this.totalVocabularyPageCount - 1) {
                    int i2 = i + 1;
                    this.currentVocabularyPageIndex = i2;
                    this.presenter.presentVocabularyPage(i2);
                    return;
                }
                showVocabularyTestResult();
                return;
            case 2:
                this.mixpanelAnalytics.VOCABULARY_TEST_COMPLETE();
                continueAfterVocabularyTestResult();
                return;
            case 3:
                startGrammarTest();
                return;
            case 4:
                int i3 = this.currentGrammarPageIndex;
                if (i3 < this.totalGrammarPageCount - 1) {
                    int i4 = i3 + 1;
                    this.currentGrammarPageIndex = i4;
                    this.presenter.presentGrammarPage(i4);
                    return;
                }
                showGrammarTestResult();
                return;
            case 5:
                showLexicalTestInvitation();
                return;
            case 6:
                startLexicalTest();
                return;
            case 7:
                int i5 = this.currentLexicalPageIndex;
                if (i5 < this.totalLexicalPageCount - 1) {
                    int i6 = i5 + 1;
                    this.currentLexicalPageIndex = i6;
                    this.presenter.presentLexicalPage(i6);
                    return;
                }
                this.presenter.presentStopLexicalTestTimer();
                return;
            case 8:
                close(false);
                return;
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.languagetest.interactor.LanguageTestInteractorInput
    public void requestSkipPage() {
        int i = WhenMappings.$EnumSwitchMapping$0[this.currentTestState.ordinal()];
        if (i == 3) {
            this.mixpanelAnalytics.GRAMMAR_TEST_SKIP();
            skipGrammarTest();
        } else if (i == 6) {
            this.mixpanelAnalytics.LEXICAL_TEST_SKIP();
            skipLexicalTest();
        } else {
            requestNextPage();
        }
    }

    private final void showVocabularyTestResult() {
        this.currentTestState = LanguageTestState.VOCABULARY_RESULT;
        this.presenter.presentTestCompletedActivityResult();
        BuildersKt.launch(this, Dispatchers.getIO(), null, new LanguageTestInteractor$showVocabularyTestResult$1(this, null), 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Pair<Integer, Integer> calculateVocabSize() {
        int i;
        int i2;
        List<VocabularyTestAnswer> list = this.advancedVocabularyAnswers;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (((VocabularyTestAnswer) obj).getKnow()) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = arrayList;
        ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList2, 10));
        Iterator it = arrayList2.iterator();
        while (it.hasNext()) {
            arrayList3.add(Integer.valueOf(((VocabularyTestAnswer) it.next()).getWord()));
        }
        ArrayList arrayList4 = arrayList3;
        List<VocabularyTestAnswer> list2 = this.intermediateVocabularyAnswers;
        ArrayList arrayList5 = new ArrayList();
        for (Object obj2 : list2) {
            if (((VocabularyTestAnswer) obj2).getKnow()) {
                arrayList5.add(obj2);
            }
        }
        ArrayList arrayList6 = arrayList5;
        ArrayList arrayList7 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList6, 10));
        Iterator it2 = arrayList6.iterator();
        while (it2.hasNext()) {
            arrayList7.add(Integer.valueOf(((VocabularyTestAnswer) it2.next()).getWord()));
        }
        ArrayList arrayList8 = arrayList7;
        List<VocabularyTestAnswer> list3 = this.beginnerVocabularyAnswers;
        ArrayList arrayList9 = new ArrayList();
        for (Object obj3 : list3) {
            if (((VocabularyTestAnswer) obj3).getKnow()) {
                arrayList9.add(obj3);
            }
        }
        ArrayList arrayList10 = arrayList9;
        ArrayList arrayList11 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList10, 10));
        Iterator it3 = arrayList10.iterator();
        while (it3.hasNext()) {
            arrayList11.add(Integer.valueOf(((VocabularyTestAnswer) it3.next()).getWord()));
        }
        ArrayList arrayList12 = arrayList11;
        List plus = CollectionsKt.plus((Collection) CollectionsKt.plus((Collection) arrayList4, (Iterable) arrayList8), (Iterable) arrayList12);
        if (plus.size() < 2) {
            return null;
        }
        List take = CollectionsKt.take(plus, 6);
        boolean z = take instanceof Collection;
        int i3 = 0;
        if (z && take.isEmpty()) {
            i = 0;
        } else {
            Iterator it4 = take.iterator();
            i = 0;
            while (it4.hasNext()) {
                if (arrayList4.contains(Integer.valueOf(((Number) it4.next()).intValue())) && (i = i + 1) < 0) {
                    CollectionsKt.throwCountOverflow();
                }
            }
        }
        if (z && take.isEmpty()) {
            i2 = 0;
        } else {
            Iterator it5 = take.iterator();
            i2 = 0;
            while (it5.hasNext()) {
                if (arrayList8.contains(Integer.valueOf(((Number) it5.next()).intValue())) && (i2 = i2 + 1) < 0) {
                    CollectionsKt.throwCountOverflow();
                }
            }
        }
        if (!z || !take.isEmpty()) {
            Iterator it6 = take.iterator();
            while (it6.hasNext()) {
                if (arrayList12.contains(Integer.valueOf(((Number) it6.next()).intValue())) && (i3 = i3 + 1) < 0) {
                    CollectionsKt.throwCountOverflow();
                }
            }
        }
        if (i == 6) {
            return TuplesKt.to(Integer.valueOf(PlaybackException.ERROR_CODE_DRM_UNSPECIFIED), 6250);
        }
        if (i >= 4) {
            return TuplesKt.to(5000, 5250);
        }
        if (i >= 2) {
            return TuplesKt.to(4000, 4250);
        }
        if (i == 1 || i2 >= 4) {
            return TuplesKt.to(3500, 3750);
        }
        if (i2 >= 2) {
            return TuplesKt.to(2500, 2750);
        }
        if (i2 == 1 || i3 >= 4) {
            return TuplesKt.to(Integer.valueOf(ConnectionResult.DRIVE_EXTERNAL_STORAGE_REQUIRED), 1600);
        }
        if (i3 >= 2) {
            return TuplesKt.to(500, 600);
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void continueAfterVocabularyTestResult() {
        if (this.showExtendedTest) {
            showGrammarTestInvitation();
            BuildersKt.launch(this, Dispatchers.getIO(), null, new LanguageTestInteractor$continueAfterVocabularyTestResult$1(this, null), 2, null);
        } else if (!this.showPrepareScreen) {
            BuildersKt.launch(this, Dispatchers.getIO(), null, new LanguageTestInteractor$continueAfterVocabularyTestResult$3(this, null), 2, null);
            close(false);
            Unit unit = Unit.INSTANCE;
        } else {
            this.presenter.presentPrepareScreen();
            BuildersKt.launch(this, Dispatchers.getIO(), null, new LanguageTestInteractor$continueAfterVocabularyTestResult$2(this, null), 2, null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object getWordsToLearn(Continuation<? super Unit> continuation) {
        Object wordsToLearn = this.wordsToLearnNetworking.getWordsToLearn(false, NewOldTestVariant.OLD, continuation);
        return wordsToLearn == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? wordsToLearn : Unit.INSTANCE;
    }

    private final void showGrammarTestInvitation() {
        this.currentTestState = LanguageTestState.GRAMMAR_INVITATION;
        this.presenter.presentGrammarTestInvitation();
    }

    private final void startGrammarTest() {
        this.currentTestState = LanguageTestState.GRAMMAR_TEST;
        this.mixpanelAnalytics.GRAMMAR_TEST_START();
        this.presenter.presentGrammarTest();
    }

    private final void skipGrammarTest() {
        if (this.currentTestState == LanguageTestState.GRAMMAR_INVITATION) {
            this.presenter.presentGrammarTestHidden();
        }
        this.presenter.presentGrammarTestResultHidden();
        showLexicalTestInvitation();
    }

    private final void showGrammarTestResult() {
        this.currentTestState = LanguageTestState.GRAMMAR_RESULT;
        Pair<String, String> calculateGrammarLevel = calculateGrammarLevel();
        this.mixpanelAnalytics.GRAMMAR_TEST_VIEW_RESULT(calculateGrammarLevel.getFirst());
        this.presenter.presentGrammarTestResult(calculateGrammarLevel.getFirst(), calculateGrammarLevel.getSecond());
    }

    private final Pair<String, String> calculateGrammarLevel() {
        Map<Integer, Boolean> map = this.grammarAnswers;
        int i = 0;
        if (!map.isEmpty()) {
            Iterator<Map.Entry<Integer, Boolean>> it = map.entrySet().iterator();
            while (it.hasNext()) {
                if (it.next().getValue().booleanValue()) {
                    i++;
                }
            }
        }
        String str = "A1";
        String str2 = "A2";
        if (i < 0 || i > 4) {
            if (i == 5 || i == 6) {
                str = "A2";
                str2 = "B1";
            } else if (i == 7) {
                str = "B1";
                str2 = "B2";
            } else if (i >= 8 && i <= 10) {
                str2 = "C1";
                str = "B2";
            } else if (i >= 11) {
                str2 = "C1+";
                str = "C1";
            }
        }
        return new Pair<>(str, str2);
    }

    private final void showLexicalTestInvitation() {
        this.currentTestState = LanguageTestState.LEXICAL_INVITATION;
        this.presenter.presentLexicalTestInvitation();
    }

    private final void startLexicalTest() {
        this.currentTestState = LanguageTestState.LEXICAL_TEST;
        this.mixpanelAnalytics.LEXICAL_TEST_START();
        this.presenter.presentLexicalTest();
    }

    private final void skipLexicalTest() {
        close(false);
    }

    @Override // com.lolaspeak.lolaspeak.modules.languagetest.interactor.LanguageTestInteractorInput
    public void requestLexicalTestResult(int seconds) {
        String str;
        this.currentTestState = LanguageTestState.LEXICAL_RESULT;
        Map<Integer, Boolean> map = this.lexicalAnswers;
        int i = 0;
        if (!map.isEmpty()) {
            Iterator<Map.Entry<Integer, Boolean>> it = map.entrySet().iterator();
            while (it.hasNext()) {
                if (it.next().getValue().booleanValue()) {
                    i++;
                }
            }
        }
        float size = i / this.lexicalAnswers.size();
        double d = seconds / (size + 0.01d);
        if (d < 40.0d) {
            str = "97";
        } else if (d < 60.0d) {
            str = "89";
        } else if (d < 70.0d) {
            str = "79";
        } else if (d <= 120.0d) {
            str = "69";
        } else {
            str = "";
        }
        int i2 = (int) (size * 100);
        this.mixpanelAnalytics.LEXICAL_TEST_VIEW_RESULT(seconds, i2);
        this.presenter.presentLexicalTestResult(i2, str, seconds);
    }

    @Override // com.lolaspeak.lolaspeak.modules.languagetest.interactor.LanguageTestInteractorInput
    public void onGrammarResultReceived(int itemId, boolean result) {
        this.grammarAnswers.put(Integer.valueOf(itemId), Boolean.valueOf(result));
    }

    @Override // com.lolaspeak.lolaspeak.modules.languagetest.interactor.LanguageTestInteractorInput
    public void onLexicalResultReceived(int itemId, boolean result) {
        this.lexicalAnswers.put(Integer.valueOf(itemId), Boolean.valueOf(result));
    }
}
