package com.lolaspeak.lolaspeak.modules.favoritesadd.interactor;

import android.os.Handler;
import android.os.Looper;
import com.lolaspeak.lolaspeak.modules.favoritesadd.model.FavoritesWordsAddedSource;
import com.lolaspeak.lolaspeak.modules.favoritesadd.model.SelectableWordItem;
import com.lolaspeak.lolaspeak.modules.favoritesadd.model.SentenceToWordsItem;
import com.lolaspeak.lolaspeak.modules.favoritesadd.networking.FavoritesAddNetworkingInput;
import com.lolaspeak.lolaspeak.modules.favoritesadd.presenter.FavoritesAddPresenterInput;
import com.lolaspeak.lolaspeak.modules.words.model.WordsCollectionKind;
import com.lolaspeak.lolaspeak.modules.wordslist.networking.WordsListNetworkingInput;
import com.lolaspeak.lolaspeak.services.analytics.internal_v2.InternalAnalyticsV2Input;
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.MixpanelAnalyticsInput;
import com.lolaspeak.lolaspeak.services.localstorage.LocalStorageInput;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: FavoritesAddInteractor.kt */
@Metadata(d1 = {"\u0000z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u00012\u00020\u0002B£\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\u0006\u0010\r\u001a\u00020\u000e\u0012\u0006\u0010\u000f\u001a\u00020\u0010\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013\u0012\b\u0010\u0014\u001a\u0004\u0018\u00010\u0010\u0012\u0006\u0010\u0015\u001a\u00020\u0016\u0012\u0006\u0010\u0017\u001a\u00020\u0013\u0012\u0006\u0010\u0018\u001a\u00020\u0010\u0012\u0006\u0010\u0019\u001a\u00020\u0013\u0012\u0006\u0010\u001a\u001a\u00020\u0013\u0012\u0006\u0010\u001b\u001a\u00020\u0010\u0012\u0006\u0010\u001c\u001a\u00020\u0013\u0012\u0006\u0010\u001d\u001a\u00020\u001e\u0012\u0006\u0010\u001f\u001a\u00020\u0013¢\u0006\u0004\b \u0010!J\b\u0010-\u001a\u00020.H\u0016J\b\u0010/\u001a\u00020.H\u0016J\b\u00100\u001a\u00020.H\u0016J\b\u00101\u001a\u00020.H\u0016J\b\u00102\u001a\u00020.H\u0016J\b\u00103\u001a\u00020.H\u0016J\u0010\u00104\u001a\u00020.2\u0006\u00105\u001a\u00020\u0010H\u0002J\b\u00106\u001a\u00020.H\u0016J\u0010\u00107\u001a\u00020.2\u0006\u00108\u001a\u00020\u0013H\u0016J\u0010\u00109\u001a\u00020.2\u0006\u00108\u001a\u00020\u0013H\u0016R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u0012\u0010\u0012\u001a\u0004\u0018\u00010\u0013X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\"R\u0010\u0010\u0014\u001a\u0004\u0018\u00010\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0016X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0013X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u0013X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u0013X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u0013X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\u001eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001f\u001a\u00020\u0013X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010#\u001a\b\u0012\u0004\u0012\u00020%0$X\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010&\u001a\u0004\u0018\u00010%8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b'\u0010(R\u0014\u0010)\u001a\b\u0012\u0004\u0012\u00020+0*X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010,\u001a\u00020\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u0012\u0010:\u001a\u00020;X\u0096\u0005¢\u0006\u0006\u001a\u0004\b<\u0010=¨\u0006>"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/favoritesadd/interactor/FavoritesAddInteractor;", "Lcom/lolaspeak/lolaspeak/modules/favoritesadd/interactor/FavoritesAddInteractorInput;", "Lkotlinx/coroutines/CoroutineScope;", "presenter", "Lcom/lolaspeak/lolaspeak/modules/favoritesadd/presenter/FavoritesAddPresenterInput;", "favoritesAddNetworking", "Lcom/lolaspeak/lolaspeak/modules/favoritesadd/networking/FavoritesAddNetworkingInput;", "wordsListNetworking", "Lcom/lolaspeak/lolaspeak/modules/wordslist/networking/WordsListNetworkingInput;", "localStorage", "Lcom/lolaspeak/lolaspeak/services/localstorage/LocalStorageInput;", "mixpanelAnalytics", "Lcom/lolaspeak/lolaspeak/services/analytics/mixpanel/MixpanelAnalyticsInput;", "internalAnalyticsV2", "Lcom/lolaspeak/lolaspeak/services/analytics/internal_v2/InternalAnalyticsV2Input;", "phraseText", "", "phraseTranslation", "phraseId", "", "englishLevel", "wordsAddedSource", "Lcom/lolaspeak/lolaspeak/modules/favoritesadd/model/FavoritesWordsAddedSource;", "topicId", "speakerName", "packId", "episodeId", "courseName", "tipId", "wordsCollectionKind", "Lcom/lolaspeak/lolaspeak/modules/words/model/WordsCollectionKind;", "wordsUserPackId", "<init>", "(Lcom/lolaspeak/lolaspeak/modules/favoritesadd/presenter/FavoritesAddPresenterInput;Lcom/lolaspeak/lolaspeak/modules/favoritesadd/networking/FavoritesAddNetworkingInput;Lcom/lolaspeak/lolaspeak/modules/wordslist/networking/WordsListNetworkingInput;Lcom/lolaspeak/lolaspeak/services/localstorage/LocalStorageInput;Lcom/lolaspeak/lolaspeak/services/analytics/mixpanel/MixpanelAnalyticsInput;Lcom/lolaspeak/lolaspeak/services/analytics/internal_v2/InternalAnalyticsV2Input;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Lcom/lolaspeak/lolaspeak/modules/favoritesadd/model/FavoritesWordsAddedSource;ILjava/lang/String;IILjava/lang/String;ILcom/lolaspeak/lolaspeak/modules/words/model/WordsCollectionKind;I)V", "Ljava/lang/Integer;", "wordItems", "", "Lcom/lolaspeak/lolaspeak/modules/favoritesadd/model/SentenceToWordsItem;", "currentWordItem", "getCurrentWordItem", "()Lcom/lolaspeak/lolaspeak/modules/favoritesadd/model/SentenceToWordsItem;", "selectableWordItems", "", "Lcom/lolaspeak/lolaspeak/modules/favoritesadd/model/SelectableWordItem;", "currentWordIndex", "initialize", "", "close", "requestPlay", "requestStop", "requestSpeechFinished", "requestAdd", "sendWordsAddedEvent", "word", "requestRemove", "setCurrentWordIndex", "index", "setCurrentWordByTextClick", "coroutineContext", "Lkotlin/coroutines/CoroutineContext;", "getCoroutineContext", "()Lkotlin/coroutines/CoroutineContext;", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class FavoritesAddInteractor implements FavoritesAddInteractorInput, CoroutineScope {
    private final /* synthetic */ CoroutineScope $$delegate_0;
    private final String courseName;
    private int currentWordIndex;
    private final String englishLevel;
    private final int episodeId;
    private final FavoritesAddNetworkingInput favoritesAddNetworking;
    private final InternalAnalyticsV2Input internalAnalyticsV2;
    private final LocalStorageInput localStorage;
    private final MixpanelAnalyticsInput mixpanelAnalytics;
    private final int packId;
    private final Integer phraseId;
    private String phraseText;
    private final String phraseTranslation;
    private final FavoritesAddPresenterInput presenter;
    private final List<SelectableWordItem> selectableWordItems;
    private final String speakerName;
    private final int tipId;
    private final int topicId;
    private List<SentenceToWordsItem> wordItems;
    private final FavoritesWordsAddedSource wordsAddedSource;
    private final WordsCollectionKind wordsCollectionKind;
    private final WordsListNetworkingInput wordsListNetworking;
    private final int wordsUserPackId;

    @Override // kotlinx.coroutines.CoroutineScope
    public CoroutineContext getCoroutineContext() {
        return this.$$delegate_0.getCoroutineContext();
    }

    public FavoritesAddInteractor(FavoritesAddPresenterInput presenter, FavoritesAddNetworkingInput favoritesAddNetworking, WordsListNetworkingInput wordsListNetworking, LocalStorageInput localStorage, MixpanelAnalyticsInput mixpanelAnalytics, InternalAnalyticsV2Input internalAnalyticsV2, String phraseText, String phraseTranslation, Integer num, String str, FavoritesWordsAddedSource wordsAddedSource, int i, String speakerName, int i2, int i3, String courseName, int i4, WordsCollectionKind wordsCollectionKind, int i5) {
        Intrinsics.checkNotNullParameter(presenter, "presenter");
        Intrinsics.checkNotNullParameter(favoritesAddNetworking, "favoritesAddNetworking");
        Intrinsics.checkNotNullParameter(wordsListNetworking, "wordsListNetworking");
        Intrinsics.checkNotNullParameter(localStorage, "localStorage");
        Intrinsics.checkNotNullParameter(mixpanelAnalytics, "mixpanelAnalytics");
        Intrinsics.checkNotNullParameter(internalAnalyticsV2, "internalAnalyticsV2");
        Intrinsics.checkNotNullParameter(phraseText, "phraseText");
        Intrinsics.checkNotNullParameter(phraseTranslation, "phraseTranslation");
        Intrinsics.checkNotNullParameter(wordsAddedSource, "wordsAddedSource");
        Intrinsics.checkNotNullParameter(speakerName, "speakerName");
        Intrinsics.checkNotNullParameter(courseName, "courseName");
        Intrinsics.checkNotNullParameter(wordsCollectionKind, "wordsCollectionKind");
        this.$$delegate_0 = CoroutineScopeKt.MainScope();
        this.presenter = presenter;
        this.favoritesAddNetworking = favoritesAddNetworking;
        this.wordsListNetworking = wordsListNetworking;
        this.localStorage = localStorage;
        this.mixpanelAnalytics = mixpanelAnalytics;
        this.internalAnalyticsV2 = internalAnalyticsV2;
        this.phraseText = phraseText;
        this.phraseTranslation = phraseTranslation;
        this.phraseId = num;
        this.englishLevel = str;
        this.wordsAddedSource = wordsAddedSource;
        this.topicId = i;
        this.speakerName = speakerName;
        this.packId = i2;
        this.episodeId = i3;
        this.courseName = courseName;
        this.tipId = i4;
        this.wordsCollectionKind = wordsCollectionKind;
        this.wordsUserPackId = i5;
        this.wordItems = CollectionsKt.emptyList();
        this.selectableWordItems = new ArrayList();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final SentenceToWordsItem getCurrentWordItem() {
        return (SentenceToWordsItem) CollectionsKt.getOrNull(this.wordItems, this.currentWordIndex);
    }

    @Override // com.lolaspeak.lolaspeak.modules.favoritesadd.interactor.FavoritesAddInteractorInput
    public void initialize() {
        if (this.phraseText.length() > 0) {
            this.phraseText = new Regex("\\s+").replace(this.phraseText, " ");
            BuildersKt.launch(this, Dispatchers.getIO(), null, new FavoritesAddInteractor$initialize$1(this, null), 2, null);
            return;
        }
        close();
    }

    @Override // com.lolaspeak.lolaspeak.modules.favoritesadd.interactor.FavoritesAddInteractorInput
    public void close() {
        this.presenter.close();
    }

    @Override // com.lolaspeak.lolaspeak.modules.favoritesadd.interactor.FavoritesAddInteractorInput
    public void requestPlay() {
        this.presenter.presentPlayButtons();
        if (getCurrentWordItem() != null) {
            MixpanelAnalyticsInput mixpanelAnalyticsInput = this.mixpanelAnalytics;
            SentenceToWordsItem currentWordItem = getCurrentWordItem();
            Intrinsics.checkNotNull(currentWordItem);
            mixpanelAnalyticsInput.FAVORITES_VOICEOVER_TAPPED(currentWordItem.getId());
            FavoritesAddPresenterInput favoritesAddPresenterInput = this.presenter;
            SentenceToWordsItem currentWordItem2 = getCurrentWordItem();
            Intrinsics.checkNotNull(currentWordItem2);
            favoritesAddPresenterInput.presentPlay(currentWordItem2.getWord());
            this.presenter.presentWordStopButton(this.currentWordIndex);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.favoritesadd.interactor.FavoritesAddInteractorInput
    public void requestStop() {
        requestSpeechFinished();
        this.presenter.presentStop();
    }

    @Override // com.lolaspeak.lolaspeak.modules.favoritesadd.interactor.FavoritesAddInteractorInput
    public void requestSpeechFinished() {
        new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: com.lolaspeak.lolaspeak.modules.favoritesadd.interactor.FavoritesAddInteractor$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                FavoritesAddInteractor.requestSpeechFinished$lambda$0(FavoritesAddInteractor.this);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void requestSpeechFinished$lambda$0(FavoritesAddInteractor favoritesAddInteractor) {
        favoritesAddInteractor.presenter.presentPlayButtons();
    }

    @Override // com.lolaspeak.lolaspeak.modules.favoritesadd.interactor.FavoritesAddInteractorInput
    public void requestAdd() {
        BuildersKt.launch(this, Dispatchers.getIO(), null, new FavoritesAddInteractor$requestAdd$1(this, null), 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void sendWordsAddedEvent(String word) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("source", this.wordsAddedSource);
            jSONObject.put("word", word);
            if (this.wordsAddedSource == FavoritesWordsAddedSource.SPEAK_EPISODE_PRONUNCIATION || this.wordsAddedSource == FavoritesWordsAddedSource.JOURNEY_EPISODE || this.wordsAddedSource == FavoritesWordsAddedSource.SPEAK_EPISODE || this.wordsAddedSource == FavoritesWordsAddedSource.SPEAK_EPISODE_TIP) {
                jSONObject.put("episodeID", this.episodeId);
            }
            if (this.wordsAddedSource == FavoritesWordsAddedSource.JOURNEY_TIP || this.wordsAddedSource == FavoritesWordsAddedSource.INBOX_TIP || this.wordsAddedSource == FavoritesWordsAddedSource.WATCH_TIP || this.wordsAddedSource == FavoritesWordsAddedSource.PRONUNCIATION_DETAILS_TIP) {
                jSONObject.put("tipID", this.tipId);
            }
            if (this.wordsAddedSource == FavoritesWordsAddedSource.JOURNEY_VIDEO) {
                jSONObject.put("videoID", this.tipId);
            }
            if (this.wordsAddedSource == FavoritesWordsAddedSource.SPEAK_EPISODE) {
                jSONObject.put("courseName", this.courseName);
            }
            if (this.wordsAddedSource == FavoritesWordsAddedSource.SPEAK_PRONUNCIATION) {
                jSONObject.put("packID", this.packId);
            }
            if (this.wordsAddedSource == FavoritesWordsAddedSource.CHAT) {
                jSONObject.put("topicID", this.topicId);
                jSONObject.put("speakerName", this.speakerName);
            }
            this.mixpanelAnalytics.FAVORITES_WORDS_ADDED(jSONObject);
        } catch (JSONException unused) {
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.favoritesadd.interactor.FavoritesAddInteractorInput
    public void requestRemove() {
        BuildersKt.launch(this, Dispatchers.getIO(), null, new FavoritesAddInteractor$requestRemove$1(this, null), 2, null);
    }

    @Override // com.lolaspeak.lolaspeak.modules.favoritesadd.interactor.FavoritesAddInteractorInput
    public void setCurrentWordIndex(int index) {
        this.currentWordIndex = index;
        requestStop();
        FavoritesAddPresenterInput favoritesAddPresenterInput = this.presenter;
        SentenceToWordsItem currentWordItem = getCurrentWordItem();
        boolean z = false;
        if (currentWordItem != null && currentWordItem.isAdded()) {
            z = true;
        }
        favoritesAddPresenterInput.presentAddRemoveButtons(z);
        for (SelectableWordItem selectableWordItem : this.selectableWordItems) {
            if (selectableWordItem.getState() == SelectableWordItem.State.SELECTED) {
                selectableWordItem.setState(SelectableWordItem.State.NORMAL);
            }
        }
        SentenceToWordsItem currentWordItem2 = getCurrentWordItem();
        Integer valueOf = currentWordItem2 != null ? Integer.valueOf(currentWordItem2.getPositionInData()) : null;
        if (valueOf == null || valueOf.intValue() == -1) {
            return;
        }
        SelectableWordItem selectableWordItem2 = (SelectableWordItem) CollectionsKt.getOrNull(this.selectableWordItems, valueOf.intValue());
        if (selectableWordItem2 != null) {
            selectableWordItem2.setState(SelectableWordItem.State.SELECTED);
        }
        this.presenter.presentPhraseText(this.phraseText, this.selectableWordItems);
    }

    @Override // com.lolaspeak.lolaspeak.modules.favoritesadd.interactor.FavoritesAddInteractorInput
    public void setCurrentWordByTextClick(int index) {
        Iterator<SentenceToWordsItem> it = this.wordItems.iterator();
        int i = 0;
        while (true) {
            if (!it.hasNext()) {
                i = -1;
                break;
            } else if (it.next().getPositionInData() == index) {
                break;
            } else {
                i++;
            }
        }
        if (i != -1) {
            this.presenter.presentWordByIndex(i);
        }
    }
}
