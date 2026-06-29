package com.lolaspeak.lolaspeak.modules.wordslist.router;

import android.content.Intent;
import androidx.activity.result.ActivityResultLauncher;
import com.lolaspeak.lolaspeak.modules.sortkindselector.model.SortKindItem;
import com.lolaspeak.lolaspeak.modules.words.model.WordsCollectionKind;
import java.util.List;
import kotlin.Metadata;

/* compiled from: WordsListRouterInput.kt */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\f\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\u0016\u0010\u0004\u001a\u00020\u00032\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H&JD\u0010\b\u001a\u00020\u00032\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\u0006\u0010\f\u001a\u00020\r2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u000f0\u00062\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u000fH&J\b\u0010\u0014\u001a\u00020\u0003H&J\u0010\u0010\u0015\u001a\u00020\u00032\u0006\u0010\u0010\u001a\u00020\u000fH&J\b\u0010\u0016\u001a\u00020\u0003H&J\b\u0010\u0017\u001a\u00020\u0003H&J\b\u0010\u0018\u001a\u00020\u0003H&J.\u0010\u0019\u001a\u00020\u00032\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u001a\u001a\u00020\u00122\u0006\u0010\u001b\u001a\u00020\u0012H&J\b\u0010\u001c\u001a\u00020\u0003H&J\b\u0010\u001d\u001a\u00020\u0003H&¨\u0006\u001eÀ\u0006\u0003"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/wordslist/router/WordsListRouterInput;", "", "close", "", "openSortModal", "sortOptions", "", "Lcom/lolaspeak/lolaspeak/modules/sortkindselector/model/SortKindItem;", "openWordsPractice", "launcher", "Landroidx/activity/result/ActivityResultLauncher;", "Landroid/content/Intent;", "wordsCollectionKind", "Lcom/lolaspeak/lolaspeak/modules/words/model/WordsCollectionKind;", "selectedWords", "", "packId", "difficulty", "", "wordsCount", "openFiveStarRateModal", "openFirstWordsFeedbackModal", "openDailyWordsWidgetModal", "openWordInReviewHint", "openWordsUserPackMenuModal", "openRenameCollection", "packTitle", "packEmoji", "openPaywall", "openWinbackOffer", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public interface WordsListRouterInput {
    void close();

    void openDailyWordsWidgetModal();

    void openFirstWordsFeedbackModal(int packId);

    void openFiveStarRateModal();

    void openPaywall();

    void openRenameCollection(ActivityResultLauncher<Intent> launcher, int packId, String packTitle, String packEmoji);

    void openSortModal(List<SortKindItem> sortOptions);

    void openWinbackOffer();

    void openWordInReviewHint();

    void openWordsPractice(ActivityResultLauncher<Intent> launcher, WordsCollectionKind wordsCollectionKind, List<Integer> selectedWords, int packId, String difficulty, int wordsCount);

    void openWordsUserPackMenuModal();
}
