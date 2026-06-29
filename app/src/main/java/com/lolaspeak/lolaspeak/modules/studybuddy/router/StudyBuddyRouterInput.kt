package com.lolaspeak.lolaspeak.modules.studybuddy.router;

import android.content.Intent;
import androidx.activity.result.ActivityResultLauncher;
import com.lolaspeak.lolaspeak.modules.studybuddyreward.model.StudyBuddyResultItem;
import com.lolaspeak.lolaspeak.modules.words.model.WordsCollectionKind;
import com.lolaspeak.lolaspeak.networking.model.practice.WordIndex;
import java.util.List;
import kotlin.Metadata;

/* compiled from: StudyBuddyRouterInput.kt */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J$\u0010\u0004\u001a\u00020\u00032\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\tH&J\u0016\u0010\u000b\u001a\u00020\u00032\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H&J \u0010\f\u001a\u00020\u00032\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0012H&JL\u0010\u0013\u001a\u00020\u00032\u0006\u0010\u0014\u001a\u00020\u000e2\u0006\u0010\u0015\u001a\u00020\u000e2\u0006\u0010\u0016\u001a\u00020\u000e2\u0006\u0010\u0017\u001a\u00020\u000e2\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00190\t2\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00190\t2\u0006\u0010\u001b\u001a\u00020\u001cH&J!\u0010\u001d\u001a\u00020\u00032\b\u0010\u001e\u001a\u0004\u0018\u00010\u00122\b\u0010\u001f\u001a\u0004\u0018\u00010\u0012H&¢\u0006\u0002\u0010 ¨\u0006!À\u0006\u0003"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/studybuddy/router/StudyBuddyRouterInput;", "", "close", "", "openRewardScreen", "launcher", "Landroidx/activity/result/ActivityResultLauncher;", "Landroid/content/Intent;", "resultItems", "", "Lcom/lolaspeak/lolaspeak/modules/studybuddyreward/model/StudyBuddyResultItem;", "openWordsCollectionSelector", "openFavoritesScreen", "phraseText", "", "wordsCollectionKind", "Lcom/lolaspeak/lolaspeak/modules/words/model/WordsCollectionKind;", "wordsUserPackId", "", "openMistakeDetails", "originalText", "originalTextEnglish", "recognizedText", "correctedText", "mistakeIndices", "Lcom/lolaspeak/lolaspeak/networking/model/practice/WordIndex;", "improvedIndices", "incorrectMeaning", "", "openIssueReportModal", "wordId", "phraseId", "(Ljava/lang/Integer;Ljava/lang/Integer;)V", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public interface StudyBuddyRouterInput {
    void close();

    void openFavoritesScreen(String phraseText, WordsCollectionKind wordsCollectionKind, int wordsUserPackId);

    void openIssueReportModal(Integer wordId, Integer phraseId);

    void openMistakeDetails(String originalText, String originalTextEnglish, String recognizedText, String correctedText, List<WordIndex> mistakeIndices, List<WordIndex> improvedIndices, boolean incorrectMeaning);

    void openRewardScreen(ActivityResultLauncher<Intent> launcher, List<StudyBuddyResultItem> resultItems);

    void openWordsCollectionSelector(ActivityResultLauncher<Intent> launcher);
}
