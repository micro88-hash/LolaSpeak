package com.lolaspeak.lolaspeak.modules.grammardetails.interactor;

import com.lolaspeak.lolaspeak.modules.grammardetails.presenter.GrammarDetailsPresenterInput;
import com.lolaspeak.lolaspeak.modules.words.model.WordsCollectionKind;
import com.lolaspeak.lolaspeak.networking.model.practice.WordIndex;
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.MixpanelAnalyticsInput;
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.model.Source;
import com.lolaspeak.lolaspeak.services.grammardetails.GrammarDetailsServiceType;
import com.lolaspeak.lolaspeak.services.localstorage.LocalStorageInput;
import java.util.List;
import kotlin.Metadata;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;

/* compiled from: GrammarDetailsInteractor.kt */
@Metadata(d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u00012\u00020\u0002B\u0087\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000e\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\f\u0012\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011\u0012\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011\u0012\u0006\u0010\u0014\u001a\u00020\u0015\u0012\b\u0010\u0016\u001a\u0004\u0018\u00010\f\u0012\b\u0010\u0017\u001a\u0004\u0018\u00010\f\u0012\u0006\u0010\u0018\u001a\u00020\u0019¢\u0006\u0004\b\u001a\u0010\u001bJ\b\u0010\u001c\u001a\u00020\u001dH\u0016J\b\u0010\u001e\u001a\u00020\u001dH\u0016J\b\u0010\u001f\u001a\u00020\u001dH\u0016J\u0018\u0010 \u001a\u00020\u001d2\u0006\u0010!\u001a\u00020\"2\u0006\u0010#\u001a\u00020$H\u0016R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0015X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0016\u001a\u0004\u0018\u00010\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0017\u001a\u0004\u0018\u00010\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0019X\u0082\u0004¢\u0006\u0002\n\u0000R\u0012\u0010%\u001a\u00020&X\u0096\u0005¢\u0006\u0006\u001a\u0004\b'\u0010(¨\u0006)"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/grammardetails/interactor/GrammarDetailsInteractor;", "Lcom/lolaspeak/lolaspeak/modules/grammardetails/interactor/GrammarDetailsInteractorInput;", "Lkotlinx/coroutines/CoroutineScope;", "presenter", "Lcom/lolaspeak/lolaspeak/modules/grammardetails/presenter/GrammarDetailsPresenterInput;", "mixpanelAnalytics", "Lcom/lolaspeak/lolaspeak/services/analytics/mixpanel/MixpanelAnalyticsInput;", "grammarDetailsService", "Lcom/lolaspeak/lolaspeak/services/grammardetails/GrammarDetailsServiceType;", "localStorage", "Lcom/lolaspeak/lolaspeak/services/localstorage/LocalStorageInput;", "originalText", "", "originalTextEnglish", "recognizedText", "targetText", "mistakeIndices", "", "Lcom/lolaspeak/lolaspeak/networking/model/practice/WordIndex;", "improvedIndices", "incorrectMeaning", "", "grammarTask", "assignmentText", "source", "Lcom/lolaspeak/lolaspeak/services/analytics/mixpanel/model/Source;", "<init>", "(Lcom/lolaspeak/lolaspeak/modules/grammardetails/presenter/GrammarDetailsPresenterInput;Lcom/lolaspeak/lolaspeak/services/analytics/mixpanel/MixpanelAnalyticsInput;Lcom/lolaspeak/lolaspeak/services/grammardetails/GrammarDetailsServiceType;Lcom/lolaspeak/lolaspeak/services/localstorage/LocalStorageInput;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;ZLjava/lang/String;Ljava/lang/String;Lcom/lolaspeak/lolaspeak/services/analytics/mixpanel/model/Source;)V", "initialize", "", "requestToClose", "requestWordsCollectionSelector", "requestFavoritesAdd", "wordsCollectionKind", "Lcom/lolaspeak/lolaspeak/modules/words/model/WordsCollectionKind;", "wordsUserPackId", "", "coroutineContext", "Lkotlin/coroutines/CoroutineContext;", "getCoroutineContext", "()Lkotlin/coroutines/CoroutineContext;", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class GrammarDetailsInteractor implements GrammarDetailsInteractorInput, CoroutineScope {
    private final /* synthetic */ CoroutineScope $$delegate_0;
    private final String assignmentText;
    private final GrammarDetailsServiceType grammarDetailsService;
    private final String grammarTask;
    private final List<WordIndex> improvedIndices;
    private final boolean incorrectMeaning;
    private final LocalStorageInput localStorage;
    private final List<WordIndex> mistakeIndices;
    private final MixpanelAnalyticsInput mixpanelAnalytics;
    private final String originalText;
    private final String originalTextEnglish;
    private final GrammarDetailsPresenterInput presenter;
    private final String recognizedText;
    private final Source source;
    private final String targetText;

    @Override // kotlinx.coroutines.CoroutineScope
    public CoroutineContext getCoroutineContext() {
        return this.$$delegate_0.getCoroutineContext();
    }

    public GrammarDetailsInteractor(GrammarDetailsPresenterInput presenter, MixpanelAnalyticsInput mixpanelAnalytics, GrammarDetailsServiceType grammarDetailsService, LocalStorageInput localStorage, String originalText, String originalTextEnglish, String recognizedText, String targetText, List<WordIndex> mistakeIndices, List<WordIndex> improvedIndices, boolean z, String str, String str2, Source source) {
        Intrinsics.checkNotNullParameter(presenter, "presenter");
        Intrinsics.checkNotNullParameter(mixpanelAnalytics, "mixpanelAnalytics");
        Intrinsics.checkNotNullParameter(grammarDetailsService, "grammarDetailsService");
        Intrinsics.checkNotNullParameter(localStorage, "localStorage");
        Intrinsics.checkNotNullParameter(originalText, "originalText");
        Intrinsics.checkNotNullParameter(originalTextEnglish, "originalTextEnglish");
        Intrinsics.checkNotNullParameter(recognizedText, "recognizedText");
        Intrinsics.checkNotNullParameter(targetText, "targetText");
        Intrinsics.checkNotNullParameter(mistakeIndices, "mistakeIndices");
        Intrinsics.checkNotNullParameter(improvedIndices, "improvedIndices");
        Intrinsics.checkNotNullParameter(source, "source");
        this.$$delegate_0 = CoroutineScopeKt.MainScope();
        this.presenter = presenter;
        this.mixpanelAnalytics = mixpanelAnalytics;
        this.grammarDetailsService = grammarDetailsService;
        this.localStorage = localStorage;
        this.originalText = originalText;
        this.originalTextEnglish = originalTextEnglish;
        this.recognizedText = recognizedText;
        this.targetText = targetText;
        this.mistakeIndices = mistakeIndices;
        this.improvedIndices = improvedIndices;
        this.incorrectMeaning = z;
        this.grammarTask = str;
        this.assignmentText = str2;
        this.source = source;
    }

    @Override // com.lolaspeak.lolaspeak.modules.grammardetails.interactor.GrammarDetailsInteractorInput
    public void initialize() {
        BuildersKt.launch(this, Dispatchers.getIO(), null, new GrammarDetailsInteractor$initialize$1(this, null), 2, null);
    }

    @Override // com.lolaspeak.lolaspeak.modules.grammardetails.interactor.GrammarDetailsInteractorInput
    public void requestToClose() {
        this.presenter.close();
    }

    @Override // com.lolaspeak.lolaspeak.modules.grammardetails.interactor.GrammarDetailsInteractorInput
    public void requestWordsCollectionSelector() {
        this.presenter.presentWordsCollectionSelector();
    }

    @Override // com.lolaspeak.lolaspeak.modules.grammardetails.interactor.GrammarDetailsInteractorInput
    public void requestFavoritesAdd(WordsCollectionKind wordsCollectionKind, int wordsUserPackId) {
        Intrinsics.checkNotNullParameter(wordsCollectionKind, "wordsCollectionKind");
        this.presenter.presentFavoritesScreen(this.incorrectMeaning ? this.originalTextEnglish : this.targetText, wordsCollectionKind, wordsUserPackId);
    }
}
