package com.lolaspeak.lolaspeak.modules.favoritesadd.presenter;

import com.lolaspeak.lolaspeak.modules.favoritesadd.model.SelectableWordItem;
import com.lolaspeak.lolaspeak.modules.favoritesadd.model.SentenceToWordsItem;
import java.util.List;
import kotlin.Metadata;

/* compiled from: FavoritesAddPresenterInput.kt */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\u0010\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0006H&J\u0010\u0010\u0007\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\tH&J\b\u0010\n\u001a\u00020\u0003H&J\u0010\u0010\u000b\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\u0006H&J\u001e\u0010\r\u001a\u00020\u00032\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f2\u0006\u0010\u0011\u001a\u00020\u0006H&J\u001e\u0010\u0012\u001a\u00020\u00032\u0006\u0010\u0013\u001a\u00020\t2\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00150\u000fH&J\u0018\u0010\u0016\u001a\u00020\u00032\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\f\u001a\u00020\u0006H&J\b\u0010\u0019\u001a\u00020\u0003H&J\u0010\u0010\u001a\u001a\u00020\u00032\u0006\u0010\u0017\u001a\u00020\u0018H&J\u0010\u0010\u001b\u001a\u00020\u00032\u0006\u0010\u0017\u001a\u00020\u0018H&¨\u0006\u001cÀ\u0006\u0003"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/favoritesadd/presenter/FavoritesAddPresenterInput;", "", "close", "", "presentLoaderState", "visible", "", "presentPlay", "text", "", "presentStop", "presentAddRemoveButtons", "isAdded", "presentWords", "words", "", "Lcom/lolaspeak/lolaspeak/modules/favoritesadd/model/SentenceToWordsItem;", "showTranslation", "presentPhraseText", "phraseText", "selectableWordItems", "Lcom/lolaspeak/lolaspeak/modules/favoritesadd/model/SelectableWordItem;", "presentWordCard", "position", "", "presentPlayButtons", "presentWordStopButton", "presentWordByIndex", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public interface FavoritesAddPresenterInput {
    void close();

    void presentAddRemoveButtons(boolean isAdded);

    void presentLoaderState(boolean visible);

    void presentPhraseText(String phraseText, List<SelectableWordItem> selectableWordItems);

    void presentPlay(String text);

    void presentPlayButtons();

    void presentStop();

    void presentWordByIndex(int position);

    void presentWordCard(int position, boolean isAdded);

    void presentWordStopButton(int position);

    void presentWords(List<SentenceToWordsItem> words, boolean showTranslation);
}
