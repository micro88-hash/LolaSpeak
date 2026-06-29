package com.lolaspeak.lolaspeak.modules.wordslist.interactor;

import com.lolaspeak.lolaspeak.modules.sortkindselector.model.SortKind;
import com.lolaspeak.lolaspeak.modules.wordslist.model.WordListItem;
import java.util.List;
import kotlin.Metadata;

/* compiled from: WordsListInteractorInput.kt */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\u0010\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0006H&J\b\u0010\u0007\u001a\u00020\u0003H&J\u0010\u0010\b\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\nH&J\b\u0010\u000b\u001a\u00020\u0003H&J\b\u0010\f\u001a\u00020\u0003H&J\b\u0010\r\u001a\u00020\u0003H&J\u0010\u0010\u000e\u001a\u00020\u00032\u0006\u0010\u000f\u001a\u00020\u0010H&J\b\u0010\u0011\u001a\u00020\u0003H&J'\u0010\u0012\u001a\u00020\u00032\b\u0010\u0013\u001a\u0004\u0018\u00010\n2\u000e\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u0015H&¢\u0006\u0002\u0010\u0016J\u0010\u0010\u0017\u001a\u00020\u00032\u0006\u0010\u0018\u001a\u00020\nH&J\b\u0010\u0019\u001a\u00020\u0003H&J\u0010\u0010\u001a\u001a\u00020\u00032\u0006\u0010\u0018\u001a\u00020\u0006H&J\u0010\u0010\u001b\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\nH&J\u0010\u0010\u001c\u001a\u00020\u00032\u0006\u0010\u001d\u001a\u00020\u001eH&J\b\u0010\u001f\u001a\u00020\u0003H&J\b\u0010 \u001a\u00020\u0003H&J\b\u0010!\u001a\u00020\u0003H&J\b\u0010\"\u001a\u00020\u0003H&J\u0018\u0010#\u001a\u00020\u00032\u0006\u0010$\u001a\u00020%2\u0006\u0010&\u001a\u00020%H&J\b\u0010'\u001a\u00020\u0003H&¨\u0006(À\u0006\u0003"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/wordslist/interactor/WordsListInteractorInput;", "", "initialize", "", "setCanShowWidgetPicker", "canShowWidgetPicker", "", "close", "requestPlay", "position", "", "requestStop", "requestAudioFinished", "requestSortModal", "requestSort", "sortKind", "Lcom/lolaspeak/lolaspeak/modules/sortkindselector/model/SortKind;", "requestWordsPractice", "requestFeedback", "packId", "words", "", "(Ljava/lang/Integer;Ljava/util/List;)V", "sendFiveStarRateResult", "result", "showFeedback", "trackDailyWordsWidgetModalResult", "requestDeleteItem", "wordItemClicked", "item", "Lcom/lolaspeak/lolaspeak/modules/wordslist/model/WordListItem;", "requestWordsUserPackMenuModal", "requestDeleteCollectionAlert", "requestDeleteCollection", "requestRenameCollection", "requestCollectionDataUpdate", "newTitle", "", "newEmoji", "wordsTimerFinished", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public interface WordsListInteractorInput {
    void close();

    void initialize();

    void requestAudioFinished();

    void requestCollectionDataUpdate(String newTitle, String newEmoji);

    void requestDeleteCollection();

    void requestDeleteCollectionAlert();

    void requestDeleteItem(int position);

    void requestFeedback(Integer packId, List<Integer> words);

    void requestPlay(int position);

    void requestRenameCollection();

    void requestSort(SortKind sortKind);

    void requestSortModal();

    void requestStop();

    void requestWordsPractice();

    void requestWordsUserPackMenuModal();

    void sendFiveStarRateResult(int result);

    void setCanShowWidgetPicker(boolean canShowWidgetPicker);

    void showFeedback();

    void trackDailyWordsWidgetModalResult(boolean result);

    void wordItemClicked(WordListItem item);

    void wordsTimerFinished();
}
