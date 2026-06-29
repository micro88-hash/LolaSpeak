package com.lolaspeak.lolaspeak.modules.wordspractice.router;

import android.content.Intent;
import androidx.activity.result.ActivityResultLauncher;
import java.util.List;
import kotlin.Metadata;

/* compiled from: WordsPracticeRouterInput.kt */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0005\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J \u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\bH&J\u0010\u0010\n\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0006H&JD\u0010\u000b\u001a\u00020\u00032\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00060\u00102\u0006\u0010\u0011\u001a\u00020\u00062\u0006\u0010\u0012\u001a\u00020\u00062\u0006\u0010\u0013\u001a\u00020\u00062\u0006\u0010\u0014\u001a\u00020\u0006H&J&\u0010\u0015\u001a\u00020\u00032\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r2\u0006\u0010\u0016\u001a\u00020\u00062\u0006\u0010\u0017\u001a\u00020\u0018H&J\b\u0010\u0019\u001a\u00020\u0003H&J\u0016\u0010\u001a\u001a\u00020\u00032\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\rH&J\u0010\u0010\u001b\u001a\u00020\u00032\u0006\u0010\u001c\u001a\u00020\u0006H&¨\u0006\u001dÀ\u0006\u0003"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/wordspractice/router/WordsPracticeRouterInput;", "", "close", "", "openWordsIssueReportModal", "contentId", "", "extendedType", "", "extendedContent", "openGrammarIssueReportModal", "openRewardScreen", "launcher", "Landroidx/activity/result/ActivityResultLauncher;", "Landroid/content/Intent;", "words", "", "correctAmount", "exercisesAmount", "wordsLearnedBeforePractice", "wordsInProgressBeforePractice", "openGrammarRewardScreen", "quality", "nextPracticeAvailable", "", "openCantSpeakHint", "openLanguagesScreen", "openTheory", "theoryId", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public interface WordsPracticeRouterInput {
    void close();

    void openCantSpeakHint();

    void openGrammarIssueReportModal(int contentId);

    void openGrammarRewardScreen(ActivityResultLauncher<Intent> launcher, int quality, boolean nextPracticeAvailable);

    void openLanguagesScreen(ActivityResultLauncher<Intent> launcher);

    void openRewardScreen(ActivityResultLauncher<Intent> launcher, List<Integer> words, int correctAmount, int exercisesAmount, int wordsLearnedBeforePractice, int wordsInProgressBeforePractice);

    void openTheory(int theoryId);

    void openWordsIssueReportModal(int contentId, String extendedType, String extendedContent);
}
