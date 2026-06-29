package com.lolaspeak.lolaspeak.modules.grammardetails.presenter;

import com.lolaspeak.lolaspeak.modules.grammardetails.activity.GrammarDetailsActivityInput;
import com.lolaspeak.lolaspeak.modules.grammardetails.model.GrammarDetailsItem;
import com.lolaspeak.lolaspeak.modules.words.model.WordsCollectionKind;
import com.lolaspeak.lolaspeak.networking.model.practice.WordIndex;
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.model.Source;
import java.lang.ref.WeakReference;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: GrammarDetailsPresenter.kt */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\b\u0010\u0007\u001a\u00020\bH\u0016J\u0010\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\u000bH\u0016JZ\u0010\f\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u000b2\u0006\u0010\u0012\u001a\u00020\u00132\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00160\u00152\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00160\u00152\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00190\u0015H\u0016J\b\u0010\u001a\u001a\u00020\bH\u0016J \u0010\u001b\u001a\u00020\b2\u0006\u0010\u001c\u001a\u00020\u000e2\u0006\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020 H\u0016R\u0014\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006!"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/grammardetails/presenter/GrammarDetailsPresenter;", "Lcom/lolaspeak/lolaspeak/modules/grammardetails/presenter/GrammarDetailsPresenterInput;", "activity", "Ljava/lang/ref/WeakReference;", "Lcom/lolaspeak/lolaspeak/modules/grammardetails/activity/GrammarDetailsActivityInput;", "<init>", "(Ljava/lang/ref/WeakReference;)V", "close", "", "presentLoaderState", "visible", "", "presentGrammarDetails", "originalText", "", "recognizedText", "correctedText", "incorrectMeaning", "source", "Lcom/lolaspeak/lolaspeak/services/analytics/mixpanel/model/Source;", "mistakeIndices", "", "Lcom/lolaspeak/lolaspeak/networking/model/practice/WordIndex;", "improvedIndices", "grammarDetailsItems", "Lcom/lolaspeak/lolaspeak/modules/grammardetails/model/GrammarDetailsItem;", "presentWordsCollectionSelector", "presentFavoritesScreen", "phraseText", "wordsCollectionKind", "Lcom/lolaspeak/lolaspeak/modules/words/model/WordsCollectionKind;", "wordsUserPackId", "", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class GrammarDetailsPresenter implements GrammarDetailsPresenterInput {
    private final WeakReference<GrammarDetailsActivityInput> activity;

    public GrammarDetailsPresenter(WeakReference<GrammarDetailsActivityInput> activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.activity = activity;
    }

    @Override // com.lolaspeak.lolaspeak.modules.grammardetails.presenter.GrammarDetailsPresenterInput
    public void close() {
        GrammarDetailsActivityInput grammarDetailsActivityInput = this.activity.get();
        if (grammarDetailsActivityInput != null) {
            grammarDetailsActivityInput.close();
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.grammardetails.presenter.GrammarDetailsPresenterInput
    public void presentLoaderState(boolean visible) {
        GrammarDetailsActivityInput grammarDetailsActivityInput = this.activity.get();
        if (grammarDetailsActivityInput != null) {
            grammarDetailsActivityInput.displayLoaderState(visible);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.grammardetails.presenter.GrammarDetailsPresenterInput
    public void presentGrammarDetails(String originalText, String recognizedText, String correctedText, boolean incorrectMeaning, Source source, List<WordIndex> mistakeIndices, List<WordIndex> improvedIndices, List<GrammarDetailsItem> grammarDetailsItems) {
        Intrinsics.checkNotNullParameter(originalText, "originalText");
        Intrinsics.checkNotNullParameter(recognizedText, "recognizedText");
        Intrinsics.checkNotNullParameter(correctedText, "correctedText");
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(mistakeIndices, "mistakeIndices");
        Intrinsics.checkNotNullParameter(improvedIndices, "improvedIndices");
        Intrinsics.checkNotNullParameter(grammarDetailsItems, "grammarDetailsItems");
        GrammarDetailsActivityInput grammarDetailsActivityInput = this.activity.get();
        if (grammarDetailsActivityInput != null) {
            grammarDetailsActivityInput.displayGrammarDetails(originalText, recognizedText, correctedText, incorrectMeaning, source, mistakeIndices, improvedIndices, grammarDetailsItems);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.grammardetails.presenter.GrammarDetailsPresenterInput
    public void presentWordsCollectionSelector() {
        GrammarDetailsActivityInput grammarDetailsActivityInput = this.activity.get();
        if (grammarDetailsActivityInput != null) {
            grammarDetailsActivityInput.displayWordsCollectionSelector();
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.grammardetails.presenter.GrammarDetailsPresenterInput
    public void presentFavoritesScreen(String phraseText, WordsCollectionKind wordsCollectionKind, int wordsUserPackId) {
        Intrinsics.checkNotNullParameter(phraseText, "phraseText");
        Intrinsics.checkNotNullParameter(wordsCollectionKind, "wordsCollectionKind");
        GrammarDetailsActivityInput grammarDetailsActivityInput = this.activity.get();
        if (grammarDetailsActivityInput != null) {
            grammarDetailsActivityInput.displayFavoritesScreen(phraseText, wordsCollectionKind, wordsUserPackId);
        }
    }
}
