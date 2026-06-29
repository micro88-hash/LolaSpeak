package com.lolaspeak.lolaspeak.modules.grammarspeaking.router;

import android.content.Intent;
import androidx.activity.result.ActivityResultLauncher;
import com.lolaspeak.lolaspeak.modules.words.model.WordsCollectionKind;
import kotlin.Metadata;

/* compiled from: GrammarSpeakingRouterInput.kt */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\u0016\u0010\u0004\u001a\u00020\u00032\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H&J\u0016\u0010\b\u001a\u00020\u00032\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H&J \u0010\t\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fH&J&\u0010\u0010\u001a\u00020\u00032\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\u0011\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u0013H&J(\u0010\u0014\u001a\u00020\u00032\u0006\u0010\u0015\u001a\u00020\u000b2\u0006\u0010\u0016\u001a\u00020\u000b2\u0006\u0010\u0017\u001a\u00020\u000b2\u0006\u0010\u0018\u001a\u00020\u000bH&J\u0010\u0010\u0019\u001a\u00020\u00032\u0006\u0010\u001a\u001a\u00020\u000fH&J\u0018\u0010\u001b\u001a\u00020\u00032\u0006\u0010\u001c\u001a\u00020\u000f2\u0006\u0010\u001d\u001a\u00020\u0013H&¨\u0006\u001eÀ\u0006\u0003"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/grammarspeaking/router/GrammarSpeakingRouterInput;", "", "close", "", "openLanguagesScreen", "launcher", "Landroidx/activity/result/ActivityResultLauncher;", "Landroid/content/Intent;", "openWordsCollectionSelector", "openFavoritesScreen", "phraseText", "", "wordsCollectionKind", "Lcom/lolaspeak/lolaspeak/modules/words/model/WordsCollectionKind;", "wordsUserPackId", "", "openRewardScreen", "quality", "nextPracticeAvailable", "", "openGrammar", "sentence", "targetSentence", "grammarTask", "assignmentText", "openIssueReportModal", "grammarSpeakingId", "openTheory", "theoryId", "isAiContent", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public interface GrammarSpeakingRouterInput {
    void close();

    void openFavoritesScreen(String phraseText, WordsCollectionKind wordsCollectionKind, int wordsUserPackId);

    void openGrammar(String sentence, String targetSentence, String grammarTask, String assignmentText);

    void openIssueReportModal(int grammarSpeakingId);

    void openLanguagesScreen(ActivityResultLauncher<Intent> launcher);

    void openRewardScreen(ActivityResultLauncher<Intent> launcher, int quality, boolean nextPracticeAvailable);

    void openTheory(int theoryId, boolean isAiContent);

    void openWordsCollectionSelector(ActivityResultLauncher<Intent> launcher);
}
