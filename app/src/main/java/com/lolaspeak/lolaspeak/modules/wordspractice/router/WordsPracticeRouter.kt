package com.lolaspeak.lolaspeak.modules.wordspractice.router;

import android.content.Intent;
import androidx.activity.result.ActivityResultLauncher;
import com.lolaspeak.lolaspeak.R;
import com.lolaspeak.lolaspeak.components.LockedContentHint;
import com.lolaspeak.lolaspeak.modules.feedback.fragment.FeedbackFragment;
import com.lolaspeak.lolaspeak.modules.feedback.model.FeedbackDialogKind;
import com.lolaspeak.lolaspeak.modules.feedback.model.IssueReportSource;
import com.lolaspeak.lolaspeak.modules.grammarreward.activity.GrammarRewardActivity;
import com.lolaspeak.lolaspeak.modules.grammartheory.activity.GrammarTheoryActivity;
import com.lolaspeak.lolaspeak.modules.languages.activity.LanguagesActivity;
import com.lolaspeak.lolaspeak.modules.languages.model.LanguagesScreenType;
import com.lolaspeak.lolaspeak.modules.wordspractice.activity.WordsPracticeActivity;
import com.lolaspeak.lolaspeak.modules.wordsreward.activity.WordsRewardActivity;
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.model.GrammarExerciseSource;
import java.lang.ref.WeakReference;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: WordsPracticeRouter.kt */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\b\u0010\u0007\u001a\u00020\bH\u0016J \u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\rH\u0016J\u0010\u0010\u000f\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\u000bH\u0016JD\u0010\u0010\u001a\u00020\b2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00130\u00122\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00152\u0006\u0010\u0016\u001a\u00020\u000b2\u0006\u0010\u0017\u001a\u00020\u000b2\u0006\u0010\u0018\u001a\u00020\u000b2\u0006\u0010\u0019\u001a\u00020\u000bH\u0016J&\u0010\u001a\u001a\u00020\b2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00130\u00122\u0006\u0010\u001b\u001a\u00020\u000b2\u0006\u0010\u001c\u001a\u00020\u001dH\u0016J\b\u0010\u001e\u001a\u00020\bH\u0016J\u0016\u0010\u001f\u001a\u00020\b2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00130\u0012H\u0016J\u0010\u0010 \u001a\u00020\b2\u0006\u0010!\u001a\u00020\u000bH\u0016R\u0014\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\""}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/wordspractice/router/WordsPracticeRouter;", "Lcom/lolaspeak/lolaspeak/modules/wordspractice/router/WordsPracticeRouterInput;", "activity", "Ljava/lang/ref/WeakReference;", "Lcom/lolaspeak/lolaspeak/modules/wordspractice/activity/WordsPracticeActivity;", "<init>", "(Ljava/lang/ref/WeakReference;)V", "close", "", "openWordsIssueReportModal", "contentId", "", "extendedType", "", "extendedContent", "openGrammarIssueReportModal", "openRewardScreen", "launcher", "Landroidx/activity/result/ActivityResultLauncher;", "Landroid/content/Intent;", "words", "", "correctAmount", "exercisesAmount", "wordsLearnedBeforePractice", "wordsInProgressBeforePractice", "openGrammarRewardScreen", "quality", "nextPracticeAvailable", "", "openCantSpeakHint", "openLanguagesScreen", "openTheory", "theoryId", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class WordsPracticeRouter implements WordsPracticeRouterInput {
    private final WeakReference<WordsPracticeActivity> activity;

    public WordsPracticeRouter(WeakReference<WordsPracticeActivity> activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.activity = activity;
    }

    @Override // com.lolaspeak.lolaspeak.modules.wordspractice.router.WordsPracticeRouterInput
    public void close() {
        WordsPracticeActivity wordsPracticeActivity = this.activity.get();
        if (wordsPracticeActivity != null) {
            wordsPracticeActivity.finish();
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.wordspractice.router.WordsPracticeRouterInput
    public void openWordsIssueReportModal(int contentId, String extendedType, String extendedContent) {
        Intrinsics.checkNotNullParameter(extendedType, "extendedType");
        Intrinsics.checkNotNullParameter(extendedContent, "extendedContent");
        WordsPracticeActivity wordsPracticeActivity = this.activity.get();
        if (wordsPracticeActivity != null) {
            FeedbackFragment.Companion.newInstance$default(FeedbackFragment.INSTANCE, FeedbackDialogKind.REPORT, null, null, null, IssueReportSource.WORDS, Integer.valueOf(contentId), null, extendedType, extendedContent, null, null, null, 3662, null).show(wordsPracticeActivity.getSupportFragmentManager(), FeedbackFragment.TAG);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.wordspractice.router.WordsPracticeRouterInput
    public void openGrammarIssueReportModal(int contentId) {
        WordsPracticeActivity wordsPracticeActivity = this.activity.get();
        if (wordsPracticeActivity != null) {
            FeedbackFragment.Companion.newInstance$default(FeedbackFragment.INSTANCE, FeedbackDialogKind.REPORT, null, null, null, IssueReportSource.GRAMMAR_EXERCISE, Integer.valueOf(contentId), null, null, null, null, null, null, 4046, null).show(wordsPracticeActivity.getSupportFragmentManager(), FeedbackFragment.TAG);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.wordspractice.router.WordsPracticeRouterInput
    public void openRewardScreen(ActivityResultLauncher<Intent> launcher, List<Integer> words, int correctAmount, int exercisesAmount, int wordsLearnedBeforePractice, int wordsInProgressBeforePractice) {
        Intrinsics.checkNotNullParameter(launcher, "launcher");
        Intrinsics.checkNotNullParameter(words, "words");
        WordsPracticeActivity wordsPracticeActivity = this.activity.get();
        if (wordsPracticeActivity != null) {
            Intent intent = new Intent(wordsPracticeActivity, (Class<?>) WordsRewardActivity.class);
            intent.putExtra(WordsRewardActivity.WORDS_EXTRA, CollectionsKt.toIntArray(words));
            intent.putExtra(WordsRewardActivity.CORRECT_AMOUNT_EXTRA, correctAmount);
            intent.putExtra(WordsRewardActivity.EXERCISES_AMOUNT_EXTRA, exercisesAmount);
            intent.putExtra(WordsRewardActivity.WORDS_LEARNED_BEFORE_PRACTICE_EXTRA, wordsLearnedBeforePractice);
            intent.putExtra(WordsRewardActivity.WORDS_IN_PROGRESS_BEFORE_PRACTICE_EXTRA, wordsInProgressBeforePractice);
            try {
                launcher.launch(intent);
            } catch (Exception unused) {
            }
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.wordspractice.router.WordsPracticeRouterInput
    public void openGrammarRewardScreen(ActivityResultLauncher<Intent> launcher, int quality, boolean nextPracticeAvailable) {
        Intrinsics.checkNotNullParameter(launcher, "launcher");
        WordsPracticeActivity wordsPracticeActivity = this.activity.get();
        if (wordsPracticeActivity != null) {
            Intent intent = new Intent(wordsPracticeActivity, (Class<?>) GrammarRewardActivity.class);
            intent.putExtra("QUALITY_EXTRA", quality);
            intent.putExtra(GrammarRewardActivity.NEXT_PRACTICE_AVAILABLE_EXTRA, nextPracticeAvailable);
            try {
                launcher.launch(intent);
            } catch (Exception unused) {
            }
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.wordspractice.router.WordsPracticeRouterInput
    public void openCantSpeakHint() {
        WordsPracticeActivity wordsPracticeActivity = this.activity.get();
        if (wordsPracticeActivity != null) {
            LockedContentHint.INSTANCE.newInstance(0, R.string.words_practice_speak_mode_skip_modal, R.string.words_practice_speak_mode_skip_modal_button).show(wordsPracticeActivity.getSupportFragmentManager(), LockedContentHint.TAG);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.wordspractice.router.WordsPracticeRouterInput
    public void openLanguagesScreen(ActivityResultLauncher<Intent> launcher) {
        Intrinsics.checkNotNullParameter(launcher, "launcher");
        WordsPracticeActivity wordsPracticeActivity = this.activity.get();
        if (wordsPracticeActivity != null) {
            Intent intent = new Intent(wordsPracticeActivity, (Class<?>) LanguagesActivity.class);
            intent.putExtra(LanguagesActivity.SCREEN_TYPE_EXTRA, LanguagesScreenType.NATIVE_LANGUAGE);
            intent.putExtra(LanguagesActivity.SHOW_SKIP_EXTRA, true);
            launcher.launch(intent);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.wordspractice.router.WordsPracticeRouterInput
    public void openTheory(int theoryId) {
        WordsPracticeActivity wordsPracticeActivity = this.activity.get();
        if (wordsPracticeActivity != null) {
            Intent intent = new Intent(wordsPracticeActivity, (Class<?>) GrammarTheoryActivity.class);
            intent.putExtra(GrammarTheoryActivity.GRAMMAR_THEORY_ID_EXTRA, theoryId);
            intent.putExtra(GrammarTheoryActivity.SHOW_NEXT_BUTTON_EXTRA, false);
            intent.putExtra(GrammarTheoryActivity.GRAMMAR_EXERCISE_SOURCE_EXTRA, GrammarExerciseSource.EXERCISES);
            wordsPracticeActivity.startActivity(intent);
        }
    }
}
