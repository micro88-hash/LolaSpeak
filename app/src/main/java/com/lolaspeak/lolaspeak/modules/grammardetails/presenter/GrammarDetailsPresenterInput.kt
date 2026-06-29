package com.lolaspeak.lolaspeak.modules.grammardetails.presenter;

import com.lolaspeak.lolaspeak.modules.grammardetails.model.GrammarDetailsItem;
import com.lolaspeak.lolaspeak.modules.words.model.WordsCollectionKind;
import com.lolaspeak.lolaspeak.networking.model.practice.WordIndex;
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.model.Source;
import java.util.List;
import kotlin.Metadata;

/* compiled from: GrammarDetailsPresenterInput.kt */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\u0010\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0006H&JZ\u0010\u0007\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\u000e2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00110\u00102\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u00102\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00140\u0010H&J\b\u0010\u0015\u001a\u00020\u0003H&J \u0010\u0016\u001a\u00020\u00032\u0006\u0010\u0017\u001a\u00020\t2\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001bH&¨\u0006\u001cÀ\u0006\u0003"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/grammardetails/presenter/GrammarDetailsPresenterInput;", "", "close", "", "presentLoaderState", "visible", "", "presentGrammarDetails", "originalText", "", "recognizedText", "correctedText", "incorrectMeaning", "source", "Lcom/lolaspeak/lolaspeak/services/analytics/mixpanel/model/Source;", "mistakeIndices", "", "Lcom/lolaspeak/lolaspeak/networking/model/practice/WordIndex;", "improvedIndices", "grammarDetailsItems", "Lcom/lolaspeak/lolaspeak/modules/grammardetails/model/GrammarDetailsItem;", "presentWordsCollectionSelector", "presentFavoritesScreen", "phraseText", "wordsCollectionKind", "Lcom/lolaspeak/lolaspeak/modules/words/model/WordsCollectionKind;", "wordsUserPackId", "", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public interface GrammarDetailsPresenterInput {
    void close();

    void presentFavoritesScreen(String phraseText, WordsCollectionKind wordsCollectionKind, int wordsUserPackId);

    void presentGrammarDetails(String originalText, String recognizedText, String correctedText, boolean incorrectMeaning, Source source, List<WordIndex> mistakeIndices, List<WordIndex> improvedIndices, List<GrammarDetailsItem> grammarDetailsItems);

    void presentLoaderState(boolean visible);

    void presentWordsCollectionSelector();
}
