package com.lolaspeak.lolaspeak.modules.pronunciationdetails.interactor;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import com.lolaspeak.lolaspeak.extensions.StringExtKt;
import com.lolaspeak.lolaspeak.modules.favoritesadd.networking.FavoritesAddNetworkingInput;
import com.lolaspeak.lolaspeak.modules.pronunciationdetails.model.PronunciationDetailsItem;
import com.lolaspeak.lolaspeak.modules.pronunciationdetails.model.TranscriptionElementItem;
import com.lolaspeak.lolaspeak.modules.pronunciationdetails.presenter.PronunciationDetailsPresenterInput;
import com.lolaspeak.lolaspeak.modules.words.model.WordsCollectionKind;
import com.lolaspeak.lolaspeak.networking.model.pronunciation.TranscriptionElement;
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.MixpanelAnalyticsInput;
import com.lolaspeak.lolaspeak.services.pronunciation.PronunciationServiceType;
import com.lolaspeak.lolaspeak.services.pronunciation.model.ProcessedPronunciationResult;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;

/* compiled from: PronunciationDetailsInteractor.kt */
@Metadata(d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u00012\u00020\u0002B[\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\u0006\u0010\r\u001a\u00020\n\u0012\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f\u0012\u0006\u0010\u0011\u001a\u00020\f\u0012\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00130\u000f¢\u0006\u0004\b\u0014\u0010\u0015J\b\u0010\"\u001a\u00020#H\u0016J\u0010\u0010$\u001a\u00020#2\u0006\u0010%\u001a\u00020\fH\u0016J\u0010\u0010&\u001a\u00020#2\u0006\u0010%\u001a\u00020\fH\u0016J\b\u0010'\u001a\u00020#H\u0016J\b\u0010(\u001a\u00020#H\u0016J\b\u0010)\u001a\u00020#H\u0016J\u0010\u0010*\u001a\u00020#2\u0006\u0010+\u001a\u00020\fH\u0016J\b\u0010,\u001a\u00020#H\u0016J\b\u0010-\u001a\u00020#H\u0016J\b\u0010.\u001a\u00020#H\u0016J\u0018\u0010/\u001a\u00020#2\u0006\u00100\u001a\u0002012\u0006\u00102\u001a\u00020\fH\u0016J\b\u00103\u001a\u00020#H\u0016J\b\u00104\u001a\u00020#H\u0016R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00100\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00130\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u001a0\u0019X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u001b\u001a\u0004\u0018\u00010\u001a8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u001c\u0010\u001dR\u0016\u0010\u001e\u001a\u0004\u0018\u00010\u001f8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b \u0010!R\u0012\u00105\u001a\u000206X\u0096\u0005¢\u0006\u0006\u001a\u0004\b7\u00108¨\u00069"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/pronunciationdetails/interactor/PronunciationDetailsInteractor;", "Lcom/lolaspeak/lolaspeak/modules/pronunciationdetails/interactor/PronunciationDetailsInteractorInput;", "Lkotlinx/coroutines/CoroutineScope;", "presenter", "Lcom/lolaspeak/lolaspeak/modules/pronunciationdetails/presenter/PronunciationDetailsPresenterInput;", "networking", "Lcom/lolaspeak/lolaspeak/modules/favoritesadd/networking/FavoritesAddNetworkingInput;", "mixpanelAnalytics", "Lcom/lolaspeak/lolaspeak/services/analytics/mixpanel/MixpanelAnalyticsInput;", "phraseText", "", "phraseId", "", "phraseTranscription", "pronunciationResults", "", "", "sensitivity", "transcriptionElements", "Lcom/lolaspeak/lolaspeak/networking/model/pronunciation/TranscriptionElement;", "<init>", "(Lcom/lolaspeak/lolaspeak/modules/pronunciationdetails/presenter/PronunciationDetailsPresenterInput;Lcom/lolaspeak/lolaspeak/modules/favoritesadd/networking/FavoritesAddNetworkingInput;Lcom/lolaspeak/lolaspeak/services/analytics/mixpanel/MixpanelAnalyticsInput;Ljava/lang/String;ILjava/lang/String;Ljava/util/List;ILjava/util/List;)V", "currentWordIndex", "currentSymbolIndex", "pronunciationDetailsData", "", "Lcom/lolaspeak/lolaspeak/modules/pronunciationdetails/model/PronunciationDetailsItem;", "currentWord", "getCurrentWord", "()Lcom/lolaspeak/lolaspeak/modules/pronunciationdetails/model/PronunciationDetailsItem;", "currentSymbol", "Lcom/lolaspeak/lolaspeak/modules/pronunciationdetails/model/TranscriptionElementItem;", "getCurrentSymbol", "()Lcom/lolaspeak/lolaspeak/modules/pronunciationdetails/model/TranscriptionElementItem;", "initialize", "", "setCurrentWordIndex", "index", "setCurrentWordByTextClick", "requestNextWord", "playCurrentWordSound", "stopCurrentWordSound", "setCurrentSymbolIndex", "position", "playSymbolAudio", "stopSymbolAudio", "openSymbolWatchVideo", "addToFavorites", "wordsCollectionKind", "Lcom/lolaspeak/lolaspeak/modules/words/model/WordsCollectionKind;", "wordsUserPackId", "requestWordsCollectionSelector", "close", "coroutineContext", "Lkotlin/coroutines/CoroutineContext;", "getCoroutineContext", "()Lkotlin/coroutines/CoroutineContext;", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class PronunciationDetailsInteractor implements PronunciationDetailsInteractorInput, CoroutineScope {
    private final /* synthetic */ CoroutineScope $$delegate_0;
    private int currentSymbolIndex;
    private int currentWordIndex;
    private final MixpanelAnalyticsInput mixpanelAnalytics;
    private final FavoritesAddNetworkingInput networking;
    private final int phraseId;
    private final String phraseText;
    private final String phraseTranscription;
    private final PronunciationDetailsPresenterInput presenter;
    private final List<PronunciationDetailsItem> pronunciationDetailsData;
    private final List<Float> pronunciationResults;
    private final int sensitivity;
    private final List<TranscriptionElement> transcriptionElements;

    @Override // kotlinx.coroutines.CoroutineScope
    public CoroutineContext getCoroutineContext() {
        return this.$$delegate_0.getCoroutineContext();
    }

    public PronunciationDetailsInteractor(PronunciationDetailsPresenterInput presenter, FavoritesAddNetworkingInput networking, MixpanelAnalyticsInput mixpanelAnalytics, String phraseText, int i, String phraseTranscription, List<Float> pronunciationResults, int i2, List<TranscriptionElement> transcriptionElements) {
        Intrinsics.checkNotNullParameter(presenter, "presenter");
        Intrinsics.checkNotNullParameter(networking, "networking");
        Intrinsics.checkNotNullParameter(mixpanelAnalytics, "mixpanelAnalytics");
        Intrinsics.checkNotNullParameter(phraseText, "phraseText");
        Intrinsics.checkNotNullParameter(phraseTranscription, "phraseTranscription");
        Intrinsics.checkNotNullParameter(pronunciationResults, "pronunciationResults");
        Intrinsics.checkNotNullParameter(transcriptionElements, "transcriptionElements");
        this.$$delegate_0 = CoroutineScopeKt.MainScope();
        this.presenter = presenter;
        this.networking = networking;
        this.mixpanelAnalytics = mixpanelAnalytics;
        this.phraseText = phraseText;
        this.phraseId = i;
        this.phraseTranscription = phraseTranscription;
        this.pronunciationResults = pronunciationResults;
        this.sensitivity = i2;
        this.transcriptionElements = transcriptionElements;
        this.currentWordIndex = -1;
        this.currentSymbolIndex = -1;
        this.pronunciationDetailsData = new ArrayList();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final PronunciationDetailsItem getCurrentWord() {
        return (PronunciationDetailsItem) CollectionsKt.getOrNull(this.pronunciationDetailsData, this.currentWordIndex);
    }

    private final TranscriptionElementItem getCurrentSymbol() {
        List<TranscriptionElementItem> transcriptionElements;
        PronunciationDetailsItem currentWord = getCurrentWord();
        if (currentWord == null || (transcriptionElements = currentWord.getTranscriptionElements()) == null) {
            return null;
        }
        return (TranscriptionElementItem) CollectionsKt.getOrNull(transcriptionElements, this.currentSymbolIndex);
    }

    @Override // com.lolaspeak.lolaspeak.modules.pronunciationdetails.interactor.PronunciationDetailsInteractorInput
    public void initialize() {
        Object obj;
        this.mixpanelAnalytics.PRONUNCIATION_DETAILS_VIEW(this.phraseText);
        List split$default = StringsKt.split$default((CharSequence) new Regex("[.,:;?!]").replace(StringsKt.trim((CharSequence) this.phraseText).toString(), ""), new String[]{" "}, false, 0, 6, (Object) null);
        List split$default2 = StringsKt.split$default((CharSequence) StringsKt.trim((CharSequence) this.phraseTranscription).toString(), new String[]{" "}, false, 0, 6, (Object) null);
        if (split$default.size() != split$default2.size()) {
            close();
            return;
        }
        int i = 0;
        for (Object obj2 : split$default2) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            String str = (String) obj2;
            String replace$default = StringsKt.replace$default(str, ".", "", false, 4, (Object) null);
            ArrayList arrayList = new ArrayList();
            while (replace$default.length() > 0) {
                Iterator<T> it = this.transcriptionElements.iterator();
                while (true) {
                    if (it.hasNext()) {
                        obj = it.next();
                        if (StringsKt.startsWith(replace$default, ((TranscriptionElement) obj).getSymb(), true)) {
                            break;
                        }
                    } else {
                        obj = null;
                        break;
                    }
                }
                TranscriptionElement transcriptionElement = (TranscriptionElement) obj;
                if (transcriptionElement != null) {
                    arrayList.add(TranscriptionElementItem.INSTANCE.createFromModel(transcriptionElement));
                    replace$default = replace$default.substring(transcriptionElement.getSymb().length());
                    Intrinsics.checkNotNullExpressionValue(replace$default, "substring(...)");
                }
            }
            this.pronunciationDetailsData.add(new PronunciationDetailsItem((String) split$default.get(i), str, arrayList, 0, 0, 0, 0, false, null, TypedValues.PositionType.TYPE_PERCENT_HEIGHT, null));
            i = i2;
        }
        if (this.pronunciationDetailsData.isEmpty()) {
            close();
            return;
        }
        int i3 = 0;
        for (PronunciationDetailsItem pronunciationDetailsItem : this.pronunciationDetailsData) {
            int indexOf$default = StringsKt.indexOf$default((CharSequence) this.phraseText, pronunciationDetailsItem.getWord(), i3, false, 4, (Object) null);
            if (indexOf$default != -1) {
                pronunciationDetailsItem.setWordStartIndex(indexOf$default);
                pronunciationDetailsItem.setWordEndIndex(indexOf$default + pronunciationDetailsItem.getWord().length());
                i3 = pronunciationDetailsItem.getWordEndIndex();
            }
        }
        int i4 = 0;
        for (PronunciationDetailsItem pronunciationDetailsItem2 : this.pronunciationDetailsData) {
            int indexOf$default2 = StringsKt.indexOf$default((CharSequence) this.phraseTranscription, pronunciationDetailsItem2.getTranscription(), i4, false, 4, (Object) null);
            if (indexOf$default2 != -1) {
                pronunciationDetailsItem2.setTranscriptionStartIndex(indexOf$default2);
                pronunciationDetailsItem2.setTranscriptionEndIndex(indexOf$default2 + pronunciationDetailsItem2.getTranscription().length());
                i4 = pronunciationDetailsItem2.getTranscriptionEndIndex();
                int i5 = 0;
                for (TranscriptionElementItem transcriptionElementItem : pronunciationDetailsItem2.getTranscriptionElements()) {
                    int indexOf$default3 = StringsKt.indexOf$default((CharSequence) pronunciationDetailsItem2.getTranscription(), transcriptionElementItem.getSymb(), i5, false, 4, (Object) null);
                    if (indexOf$default3 != -1) {
                        transcriptionElementItem.setStartIndex(pronunciationDetailsItem2.getTranscriptionStartIndex() + indexOf$default3);
                        transcriptionElementItem.setEndIndex(pronunciationDetailsItem2.getTranscriptionStartIndex() + indexOf$default3 + transcriptionElementItem.getSymb().length());
                        i5 = indexOf$default3 + transcriptionElementItem.getSymb().length();
                    }
                }
            }
        }
        ProcessedPronunciationResult processRecognitionResult$default = PronunciationServiceType.Companion.processRecognitionResult$default(PronunciationServiceType.INSTANCE, StringExtKt.getCleaned(this.phraseTranscription), this.sensitivity, this.pronunciationResults, null, 8, null);
        Iterator<T> it2 = this.pronunciationDetailsData.iterator();
        while (it2.hasNext()) {
            for (TranscriptionElementItem transcriptionElementItem2 : ((PronunciationDetailsItem) it2.next()).getTranscriptionElements()) {
                if (transcriptionElementItem2.isIn(processRecognitionResult$default.getIncorrectIndices())) {
                    transcriptionElementItem2.setRecognitionState(TranscriptionElementItem.RecognitionState.INCORRECT);
                }
                if (transcriptionElementItem2.isIn(processRecognitionResult$default.getErrorIndices())) {
                    transcriptionElementItem2.setRecognitionState(TranscriptionElementItem.RecognitionState.ERROR);
                }
                if (transcriptionElementItem2.isIn(processRecognitionResult$default.getCorrectIndices())) {
                    transcriptionElementItem2.setRecognitionState(TranscriptionElementItem.RecognitionState.CORRECT);
                }
            }
        }
        BuildersKt.launch(this, Dispatchers.getIO(), null, new PronunciationDetailsInteractor$initialize$5(this, null), 2, null);
    }

    @Override // com.lolaspeak.lolaspeak.modules.pronunciationdetails.interactor.PronunciationDetailsInteractorInput
    public void setCurrentWordIndex(int index) {
        String str;
        PronunciationDetailsItem currentWord = getCurrentWord();
        String word = currentWord != null ? currentWord.getWord() : null;
        this.currentWordIndex = index;
        if (getCurrentWord() != null) {
            PronunciationDetailsPresenterInput pronunciationDetailsPresenterInput = this.presenter;
            PronunciationDetailsItem currentWord2 = getCurrentWord();
            Intrinsics.checkNotNull(currentWord2);
            int wordStartIndex = currentWord2.getWordStartIndex();
            PronunciationDetailsItem currentWord3 = getCurrentWord();
            Intrinsics.checkNotNull(currentWord3);
            pronunciationDetailsPresenterInput.presentPhraseTextSelectedWord(wordStartIndex, currentWord3.getWordEndIndex());
            PronunciationDetailsPresenterInput pronunciationDetailsPresenterInput2 = this.presenter;
            PronunciationDetailsItem currentWord4 = getCurrentWord();
            Intrinsics.checkNotNull(currentWord4);
            pronunciationDetailsPresenterInput2.presentSymbols(currentWord4.getTranscriptionElements());
        }
        this.presenter.presentScrollProgress(this.currentWordIndex + 1);
        PronunciationDetailsItem currentWord5 = getCurrentWord();
        String word2 = currentWord5 != null ? currentWord5.getWord() : null;
        String str2 = word;
        if (str2 == null || str2.length() == 0 || (str = word2) == null || str.length() == 0) {
            return;
        }
        this.mixpanelAnalytics.PRONUNCIATION_DETAILS_SCROLL_WORD(this.phraseText, word, word2);
    }

    @Override // com.lolaspeak.lolaspeak.modules.pronunciationdetails.interactor.PronunciationDetailsInteractorInput
    public void setCurrentWordByTextClick(int index) {
        if (index != -1) {
            this.presenter.presentWordByIndex(index);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.pronunciationdetails.interactor.PronunciationDetailsInteractorInput
    public void requestNextWord() {
        if (this.currentWordIndex == this.pronunciationDetailsData.size() - 1) {
            close();
        } else {
            this.presenter.presentNextWord();
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.pronunciationdetails.interactor.PronunciationDetailsInteractorInput
    public void playCurrentWordSound() {
        if (getCurrentWord() != null) {
            PronunciationDetailsPresenterInput pronunciationDetailsPresenterInput = this.presenter;
            PronunciationDetailsItem currentWord = getCurrentWord();
            Intrinsics.checkNotNull(currentWord);
            pronunciationDetailsPresenterInput.presentTextToSpeech(currentWord.getWord());
            MixpanelAnalyticsInput mixpanelAnalyticsInput = this.mixpanelAnalytics;
            String str = this.phraseText;
            PronunciationDetailsItem currentWord2 = getCurrentWord();
            Intrinsics.checkNotNull(currentWord2);
            mixpanelAnalyticsInput.PRONUNCIATION_DETAILS_NATIVE_LISTENED_WORD(str, currentWord2.getWord());
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.pronunciationdetails.interactor.PronunciationDetailsInteractorInput
    public void stopCurrentWordSound() {
        this.presenter.presentTextToSpeechStop();
    }

    @Override // com.lolaspeak.lolaspeak.modules.pronunciationdetails.interactor.PronunciationDetailsInteractorInput
    public void setCurrentSymbolIndex(int position) {
        String str;
        String word;
        String str2 = "";
        if (this.currentSymbolIndex != position) {
            TranscriptionElementItem currentSymbol = getCurrentSymbol();
            str = currentSymbol != null ? currentSymbol.getSymb() : null;
        } else {
            str = "";
        }
        this.currentSymbolIndex = position;
        TranscriptionElementItem currentSymbol2 = getCurrentSymbol();
        if (currentSymbol2 == null) {
            return;
        }
        if (currentSymbol2.getWatchVideoId() != 0 && (currentSymbol2.getWatchImageCover().length() > 0 || currentSymbol2.getWatchVideoCover().length() > 0)) {
            this.presenter.presentSymbolWatchButton(currentSymbol2.getWatchImageCover(), currentSymbol2.getWatchVideoCover());
        } else {
            this.presenter.hideSymbolWatchButton();
        }
        String symb = currentSymbol2.getSymb();
        String str3 = str;
        if (str3 == null || str3.length() == 0 || symb.length() <= 0) {
            return;
        }
        MixpanelAnalyticsInput mixpanelAnalyticsInput = this.mixpanelAnalytics;
        String str4 = this.phraseText;
        PronunciationDetailsItem currentWord = getCurrentWord();
        if (currentWord != null && (word = currentWord.getWord()) != null) {
            str2 = word;
        }
        mixpanelAnalyticsInput.PRONUNCIATION_DETAILS_SCROLL_SYMBOL(str4, str2, str, symb);
    }

    @Override // com.lolaspeak.lolaspeak.modules.pronunciationdetails.interactor.PronunciationDetailsInteractorInput
    public void playSymbolAudio() {
        String str;
        TranscriptionElementItem currentSymbol = getCurrentSymbol();
        if (currentSymbol != null && currentSymbol.getAudio().length() > 0) {
            this.presenter.presentSymbolSoundButtonStop();
            this.presenter.presentSymbolAudioPlay(currentSymbol.getAudio());
            MixpanelAnalyticsInput mixpanelAnalyticsInput = this.mixpanelAnalytics;
            String str2 = this.phraseText;
            PronunciationDetailsItem currentWord = getCurrentWord();
            if (currentWord == null || (str = currentWord.getWord()) == null) {
                str = "";
            }
            mixpanelAnalyticsInput.PRONUNCIATION_DETAILS_NATIVE_LISTENED_SYMBOL(str2, str, currentSymbol.getSymb());
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.pronunciationdetails.interactor.PronunciationDetailsInteractorInput
    public void stopSymbolAudio() {
        this.presenter.presentSymbolAudioStop();
        this.presenter.presentSymbolSoundButtonPlay();
    }

    @Override // com.lolaspeak.lolaspeak.modules.pronunciationdetails.interactor.PronunciationDetailsInteractorInput
    public void openSymbolWatchVideo() {
        TranscriptionElementItem currentSymbol = getCurrentSymbol();
        if (currentSymbol == null || currentSymbol.getWatchVideoId() == 0) {
            return;
        }
        this.presenter.presentSymbolWatchVideo(currentSymbol.getWatchVideoId());
    }

    @Override // com.lolaspeak.lolaspeak.modules.pronunciationdetails.interactor.PronunciationDetailsInteractorInput
    public void addToFavorites(WordsCollectionKind wordsCollectionKind, int wordsUserPackId) {
        Intrinsics.checkNotNullParameter(wordsCollectionKind, "wordsCollectionKind");
        BuildersKt.launch(this, Dispatchers.getIO(), null, new PronunciationDetailsInteractor$addToFavorites$1(this, wordsCollectionKind, wordsUserPackId, null), 2, null);
    }

    @Override // com.lolaspeak.lolaspeak.modules.pronunciationdetails.interactor.PronunciationDetailsInteractorInput
    public void requestWordsCollectionSelector() {
        this.presenter.presentWordsCollectionSelector();
    }

    @Override // com.lolaspeak.lolaspeak.modules.pronunciationdetails.interactor.PronunciationDetailsInteractorInput
    public void close() {
        this.presenter.close();
    }
}
