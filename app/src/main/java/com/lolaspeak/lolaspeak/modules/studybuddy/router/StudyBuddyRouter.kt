package com.lolaspeak.lolaspeak.modules.studybuddy.router;

import android.content.Intent;
import androidx.activity.result.ActivityResultLauncher;
import com.lolaspeak.lolaspeak.modules.favoritesadd.activity.FavoritesAddActivity;
import com.lolaspeak.lolaspeak.modules.favoritesadd.model.FavoritesWordsAddedSource;
import com.lolaspeak.lolaspeak.modules.feedback.fragment.FeedbackFragment;
import com.lolaspeak.lolaspeak.modules.feedback.model.FeedbackDialogKind;
import com.lolaspeak.lolaspeak.modules.feedback.model.IssueReportSource;
import com.lolaspeak.lolaspeak.modules.grammardetails.activity.GrammarDetailsActivity;
import com.lolaspeak.lolaspeak.modules.studybuddy.activity.StudyBuddyActivity;
import com.lolaspeak.lolaspeak.modules.studybuddyreward.activity.StudyBuddyRewardActivity;
import com.lolaspeak.lolaspeak.modules.studybuddyreward.model.StudyBuddyResultItem;
import com.lolaspeak.lolaspeak.modules.words.model.WordsCollectionKind;
import com.lolaspeak.lolaspeak.modules.wordscollectionlist.activity.WordsCollectionListActivity;
import com.lolaspeak.lolaspeak.networking.model.practice.WordIndex;
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.model.Source;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: StudyBuddyRouter.kt */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\b\u0010\u0007\u001a\u00020\bH\u0016J$\u0010\t\u001a\u00020\b2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000eH\u0016J\u0016\u0010\u0010\u001a\u00020\b2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000bH\u0016J \u0010\u0011\u001a\u00020\b2\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0017H\u0016JL\u0010\u0018\u001a\u00020\b2\u0006\u0010\u0019\u001a\u00020\u00132\u0006\u0010\u001a\u001a\u00020\u00132\u0006\u0010\u001b\u001a\u00020\u00132\u0006\u0010\u001c\u001a\u00020\u00132\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001e0\u000e2\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u001e0\u000e2\u0006\u0010 \u001a\u00020!H\u0016J!\u0010\"\u001a\u00020\b2\b\u0010#\u001a\u0004\u0018\u00010\u00172\b\u0010$\u001a\u0004\u0018\u00010\u0017H\u0016¢\u0006\u0002\u0010%R\u0014\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006&"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/studybuddy/router/StudyBuddyRouter;", "Lcom/lolaspeak/lolaspeak/modules/studybuddy/router/StudyBuddyRouterInput;", "activity", "Ljava/lang/ref/WeakReference;", "Lcom/lolaspeak/lolaspeak/modules/studybuddy/activity/StudyBuddyActivity;", "<init>", "(Ljava/lang/ref/WeakReference;)V", "close", "", "openRewardScreen", "launcher", "Landroidx/activity/result/ActivityResultLauncher;", "Landroid/content/Intent;", "resultItems", "", "Lcom/lolaspeak/lolaspeak/modules/studybuddyreward/model/StudyBuddyResultItem;", "openWordsCollectionSelector", "openFavoritesScreen", "phraseText", "", "wordsCollectionKind", "Lcom/lolaspeak/lolaspeak/modules/words/model/WordsCollectionKind;", "wordsUserPackId", "", "openMistakeDetails", "originalText", "originalTextEnglish", "recognizedText", "correctedText", "mistakeIndices", "Lcom/lolaspeak/lolaspeak/networking/model/practice/WordIndex;", "improvedIndices", "incorrectMeaning", "", "openIssueReportModal", "wordId", "phraseId", "(Ljava/lang/Integer;Ljava/lang/Integer;)V", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class StudyBuddyRouter implements StudyBuddyRouterInput {
    private final WeakReference<StudyBuddyActivity> activity;

    public StudyBuddyRouter(WeakReference<StudyBuddyActivity> activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.activity = activity;
    }

    @Override // com.lolaspeak.lolaspeak.modules.studybuddy.router.StudyBuddyRouterInput
    public void close() {
        StudyBuddyActivity studyBuddyActivity = this.activity.get();
        if (studyBuddyActivity != null) {
            studyBuddyActivity.finish();
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.studybuddy.router.StudyBuddyRouterInput
    public void openRewardScreen(ActivityResultLauncher<Intent> launcher, List<StudyBuddyResultItem> resultItems) {
        Intrinsics.checkNotNullParameter(launcher, "launcher");
        Intrinsics.checkNotNullParameter(resultItems, "resultItems");
        StudyBuddyActivity studyBuddyActivity = this.activity.get();
        if (studyBuddyActivity != null) {
            Intent intent = new Intent(studyBuddyActivity, (Class<?>) StudyBuddyRewardActivity.class);
            intent.putParcelableArrayListExtra(StudyBuddyRewardActivity.RESULT_ITEMS_EXTRA, new ArrayList<>(resultItems));
            launcher.launch(intent);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.studybuddy.router.StudyBuddyRouterInput
    public void openWordsCollectionSelector(ActivityResultLauncher<Intent> launcher) {
        Intrinsics.checkNotNullParameter(launcher, "launcher");
        StudyBuddyActivity studyBuddyActivity = this.activity.get();
        if (studyBuddyActivity != null) {
            Intent intent = new Intent(studyBuddyActivity, (Class<?>) WordsCollectionListActivity.class);
            intent.putExtra("ACTIVITY_SOURCE_EXTRA", Source.BUDDY);
            launcher.launch(intent);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.studybuddy.router.StudyBuddyRouterInput
    public void openFavoritesScreen(String phraseText, WordsCollectionKind wordsCollectionKind, int wordsUserPackId) {
        Intrinsics.checkNotNullParameter(phraseText, "phraseText");
        Intrinsics.checkNotNullParameter(wordsCollectionKind, "wordsCollectionKind");
        StudyBuddyActivity studyBuddyActivity = this.activity.get();
        if (studyBuddyActivity != null) {
            Intent intent = new Intent(studyBuddyActivity, (Class<?>) FavoritesAddActivity.class);
            intent.putExtra("PHRASE_TEXT_EXTRA", phraseText);
            intent.putExtra(FavoritesAddActivity.WORDS_ADDED_SOURCE_EXTRA, FavoritesWordsAddedSource.BUDDY);
            intent.putExtra("WORDS_COLLECTION_KIND_EXTRA", wordsCollectionKind);
            intent.putExtra("WORDS_USER_PACK_ID_EXTRA", wordsUserPackId);
            studyBuddyActivity.startActivity(intent);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.studybuddy.router.StudyBuddyRouterInput
    public void openMistakeDetails(String originalText, String originalTextEnglish, String recognizedText, String correctedText, List<WordIndex> mistakeIndices, List<WordIndex> improvedIndices, boolean incorrectMeaning) {
        Intrinsics.checkNotNullParameter(originalText, "originalText");
        Intrinsics.checkNotNullParameter(originalTextEnglish, "originalTextEnglish");
        Intrinsics.checkNotNullParameter(recognizedText, "recognizedText");
        Intrinsics.checkNotNullParameter(correctedText, "correctedText");
        Intrinsics.checkNotNullParameter(mistakeIndices, "mistakeIndices");
        Intrinsics.checkNotNullParameter(improvedIndices, "improvedIndices");
        StudyBuddyActivity studyBuddyActivity = this.activity.get();
        if (studyBuddyActivity != null) {
            Intent intent = new Intent(studyBuddyActivity, (Class<?>) GrammarDetailsActivity.class);
            intent.putExtra("ACTIVITY_SOURCE_EXTRA", Source.BUDDY);
            intent.putExtra(GrammarDetailsActivity.ORIGINAL_TEXT_EXTRA, originalText);
            intent.putExtra(GrammarDetailsActivity.ORIGINAL_TEXT_ENGLISH_EXTRA, originalTextEnglish);
            intent.putExtra(GrammarDetailsActivity.RECOGNIZED_TEXT_EXTRA, recognizedText);
            intent.putExtra(GrammarDetailsActivity.TARGET_TEXT_EXTRA, correctedText);
            intent.putParcelableArrayListExtra(GrammarDetailsActivity.MISTAKE_INDICES_EXTRA, new ArrayList<>(mistakeIndices));
            intent.putParcelableArrayListExtra(GrammarDetailsActivity.IMPROVED_INDICES_EXTRA, new ArrayList<>(improvedIndices));
            intent.putExtra(GrammarDetailsActivity.INCORRECT_MEANING_EXTRA, incorrectMeaning);
            studyBuddyActivity.startActivity(intent);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.studybuddy.router.StudyBuddyRouterInput
    public void openIssueReportModal(Integer wordId, Integer phraseId) {
        StudyBuddyActivity studyBuddyActivity = this.activity.get();
        if (studyBuddyActivity != null) {
            FeedbackFragment.Companion.newInstance$default(FeedbackFragment.INSTANCE, FeedbackDialogKind.REPORT, null, null, null, IssueReportSource.BUDDY, null, null, null, null, null, wordId, phraseId, 1006, null).show(studyBuddyActivity.getSupportFragmentManager(), FeedbackFragment.TAG);
        }
    }
}
