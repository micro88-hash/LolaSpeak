package com.lolaspeak.lolaspeak.modules.wordslist.presenter;

import com.lolaspeak.lolaspeak.modules.sortkindselector.model.SortKindItem;
import com.lolaspeak.lolaspeak.modules.words.model.WordsCollectionKind;
import com.lolaspeak.lolaspeak.modules.wordslist.model.WordListItem;
import java.util.List;
import kotlin.Metadata;

/* compiled from: WordsListPresenterInput.kt */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000e\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\u0010\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0006H&JN\u0010\u0007\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000b2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f2\u0006\u0010\u0011\u001a\u00020\u00062\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0006H&J\u0016\u0010\u0015\u001a\u00020\u00032\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00100\u000fH&J\u0010\u0010\u0016\u001a\u00020\u00032\u0006\u0010\u0017\u001a\u00020\u000bH&J\b\u0010\u0018\u001a\u00020\u0003H&J\u0016\u0010\u0019\u001a\u00020\u00032\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u001b0\u000fH&J6\u0010\u001c\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\t2\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001e0\u000f2\u0006\u0010\u001f\u001a\u00020\u001e2\u0006\u0010 \u001a\u00020\u000b2\u0006\u0010!\u001a\u00020\u001eH&J\b\u0010\"\u001a\u00020\u0003H&J\u0010\u0010#\u001a\u00020\u00032\u0006\u0010\u001f\u001a\u00020\u001eH&J\b\u0010$\u001a\u00020\u0003H&J\b\u0010%\u001a\u00020\u0003H&J\b\u0010&\u001a\u00020\u0003H&J\b\u0010'\u001a\u00020\u0003H&J\u0010\u0010(\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u000bH&J \u0010)\u001a\u00020\u00032\u0006\u0010\u001f\u001a\u00020\u001e2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000bH&J\b\u0010*\u001a\u00020\u0003H&J\b\u0010+\u001a\u00020\u0003H&¨\u0006,À\u0006\u0003"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/wordslist/presenter/WordsListPresenterInput;", "", "close", "", "presentLoaderState", "visible", "", "presentWordItems", "wordsCollectionKind", "Lcom/lolaspeak/lolaspeak/modules/words/model/WordsCollectionKind;", "packTitle", "", "packIcon", "packEmoji", "items", "", "Lcom/lolaspeak/lolaspeak/modules/wordslist/model/WordListItem;", "practiceAvailable", "expiresInMillis", "", "hasWordsAvailableForPractice", "presentItemUpdate", "presentPlay", "text", "presentStop", "presentSortModal", "sortOptions", "Lcom/lolaspeak/lolaspeak/modules/sortkindselector/model/SortKindItem;", "presentWordsPractice", "selectedWords", "", "packId", "difficulty", "wordsCount", "presentFiveStarRateModal", "presentFirstWordsFeedbackModal", "presentDailyWordsWidgetModal", "presentWordsListReviewButtonTooltip", "presentWordInReviewHint", "presentWordsUserPackMenuModal", "presentDeleteCollectionAlert", "presentRenameCollection", "presentPaywall", "presentWinbackOffer", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public interface WordsListPresenterInput {
    void close();

    void presentDailyWordsWidgetModal();

    void presentDeleteCollectionAlert(String packTitle);

    void presentFirstWordsFeedbackModal(int packId);

    void presentFiveStarRateModal();

    void presentItemUpdate(List<WordListItem> items);

    void presentLoaderState(boolean visible);

    void presentPaywall();

    void presentPlay(String text);

    void presentRenameCollection(int packId, String packTitle, String packEmoji);

    void presentSortModal(List<SortKindItem> sortOptions);

    void presentStop();

    void presentWinbackOffer();

    void presentWordInReviewHint();

    void presentWordItems(WordsCollectionKind wordsCollectionKind, String packTitle, String packIcon, String packEmoji, List<WordListItem> items, boolean practiceAvailable, long expiresInMillis, boolean hasWordsAvailableForPractice);

    void presentWordsListReviewButtonTooltip();

    void presentWordsPractice(WordsCollectionKind wordsCollectionKind, List<Integer> selectedWords, int packId, String difficulty, int wordsCount);

    void presentWordsUserPackMenuModal();
}
