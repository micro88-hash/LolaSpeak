package com.lolaspeak.lolaspeak.modules.wordstolearn.presenter;

import androidx.media3.common.MimeTypes;
import com.lolaspeak.lolaspeak.modules.wordstolearn.model.WordsToLearnItem;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;

/* compiled from: WordsToLearnPresenterInput.kt */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0007\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\u001e\u0010\u0004\u001a\u00020\u00032\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\b\u001a\u00020\tH&J\b\u0010\n\u001a\u00020\u0003H&J\u0010\u0010\u000b\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\tH&J\u0010\u0010\r\u001a\u00020\u00032\u0006\u0010\u000e\u001a\u00020\u0007H&J\u0010\u0010\u000f\u001a\u00020\u00032\u0006\u0010\u0010\u001a\u00020\u0007H&J\u0016\u0010\u0011\u001a\u00020\u00032\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00140\u0013H&J\u0010\u0010\u0015\u001a\u00020\u00032\u0006\u0010\u0016\u001a\u00020\u0007H&J\u0010\u0010\u0017\u001a\u00020\u00032\u0006\u0010\u0018\u001a\u00020\u0007H&J\u0010\u0010\u0019\u001a\u00020\u00032\u0006\u0010\u001a\u001a\u00020\u001bH&J\b\u0010\u001c\u001a\u00020\u0003H&J\b\u0010\u001d\u001a\u00020\u0003H&J\u0010\u0010\u001e\u001a\u00020\u00032\u0006\u0010\u001f\u001a\u00020\tH&J\u0010\u0010 \u001a\u00020\u00032\u0006\u0010!\u001a\u00020\tH&¨\u0006\"À\u0006\u0003"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/wordstolearn/presenter/WordsToLearnPresenterInput;", "", "close", "", "presentSelectedWordsResult", "words", "", "", "launchedFromWidget", "", "presentAlreadyLearnedWordsResult", "presentLoaderState", "visible", "presentSelectedWordsCount", "selectedCount", "presentTotalWordsCount", "totalCount", "presentWordsToLearn", "wordsToLearn", "", "Lcom/lolaspeak/lolaspeak/modules/wordstolearn/model/WordsToLearnItem;", "presentIssueReportModal", "wordId", "presentWordItem", "index", "presentWordSoundPlay", "audio", "", "presentWordSoundStop", "presentNoMoreWordsModal", "presentButtonsEnabledState", "enabled", "presentWordsToLearnTooltips", "translationsEnabled", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public interface WordsToLearnPresenterInput {
    void close();

    void presentAlreadyLearnedWordsResult();

    void presentButtonsEnabledState(boolean enabled);

    void presentIssueReportModal(int wordId);

    void presentLoaderState(boolean visible);

    void presentNoMoreWordsModal();

    void presentSelectedWordsCount(int selectedCount);

    void presentSelectedWordsResult(Set<Integer> words, boolean launchedFromWidget);

    void presentTotalWordsCount(int totalCount);

    void presentWordItem(int index);

    void presentWordSoundPlay(String audio);

    void presentWordSoundStop();

    void presentWordsToLearn(List<WordsToLearnItem> wordsToLearn);

    void presentWordsToLearnTooltips(boolean translationsEnabled);
}
