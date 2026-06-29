package com.lolaspeak.lolaspeak.modules.wordscollectionlist.presenter;

import com.lolaspeak.lolaspeak.modules.words.model.WordsCollectionKind;
import com.lolaspeak.lolaspeak.modules.wordscollectionlist.model.WordsCollectionListItem;
import java.util.List;
import kotlin.Metadata;

/* compiled from: WordsCollectionListPresenterInput.kt */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\u0010\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0006H&J\u0016\u0010\u0007\u001a\u00020\u00032\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\tH&J\b\u0010\u000b\u001a\u00020\u0003H&J@\u0010\f\u001a\u00020\u00032\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u00122\u0006\u0010\u0016\u001a\u00020\u0010H&J\u0018\u0010\u0017\u001a\u00020\u00032\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H&¨\u0006\u0018À\u0006\u0003"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/wordscollectionlist/presenter/WordsCollectionListPresenterInput;", "", "close", "", "presentLoaderState", "visible", "", "presentWordsCollectionsList", "items", "", "Lcom/lolaspeak/lolaspeak/modules/wordscollectionlist/model/WordsCollectionListItem;", "presentWordsCollectionAdd", "presentWordsList", "wordsCollectionKind", "Lcom/lolaspeak/lolaspeak/modules/words/model/WordsCollectionKind;", "packId", "", "packTitle", "", "packCover", "packEmoji", "difficulty", "wordsCount", "presentActivityResult", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public interface WordsCollectionListPresenterInput {
    void close();

    void presentActivityResult(WordsCollectionKind wordsCollectionKind, int packId);

    void presentLoaderState(boolean visible);

    void presentWordsCollectionAdd();

    void presentWordsCollectionsList(List<WordsCollectionListItem> items);

    void presentWordsList(WordsCollectionKind wordsCollectionKind, int packId, String packTitle, String packCover, String packEmoji, String difficulty, int wordsCount);
}
