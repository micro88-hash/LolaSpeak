package com.lolaspeak.lolaspeak.modules.grammarspeaking.router;

import android.content.Intent;
import androidx.activity.result.ActivityResultLauncher;
import com.lolaspeak.lolaspeak.modules.favoritesadd.activity.FavoritesAddActivity;
import com.lolaspeak.lolaspeak.modules.favoritesadd.model.FavoritesWordsAddedSource;
import com.lolaspeak.lolaspeak.modules.feedback.fragment.FeedbackFragment;
import com.lolaspeak.lolaspeak.modules.feedback.model.FeedbackDialogKind;
import com.lolaspeak.lolaspeak.modules.feedback.model.IssueReportSource;
import com.lolaspeak.lolaspeak.modules.grammardetails.activity.GrammarDetailsActivity;
import com.lolaspeak.lolaspeak.modules.grammarreward.activity.GrammarRewardActivity;
import com.lolaspeak.lolaspeak.modules.grammarspeaking.activity.GrammarSpeakingActivity;
import com.lolaspeak.lolaspeak.modules.grammartheory.activity.GrammarTheoryActivity;
import com.lolaspeak.lolaspeak.modules.languages.activity.LanguagesActivity;
import com.lolaspeak.lolaspeak.modules.languages.model.LanguagesScreenType;
import com.lolaspeak.lolaspeak.modules.words.model.WordsCollectionKind;
import com.lolaspeak.lolaspeak.modules.wordscollectionlist.activity.WordsCollectionListActivity;
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.model.GrammarExerciseSource;
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.model.Source;
import java.lang.ref.WeakReference;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: GrammarSpeakingRouter.kt */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\b\u0010\u0007\u001a\u00020\bH\u0016J\u0016\u0010\t\u001a\u00020\b2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000bH\u0016J\u0016\u0010\r\u001a\u00020\b2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000bH\u0016J \u0010\u000e\u001a\u00020\b2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0014H\u0016J&\u0010\u0015\u001a\u00020\b2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\u0006\u0010\u0016\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u0018H\u0016J(\u0010\u0019\u001a\u00020\b2\u0006\u0010\u001a\u001a\u00020\u00102\u0006\u0010\u001b\u001a\u00020\u00102\u0006\u0010\u001c\u001a\u00020\u00102\u0006\u0010\u001d\u001a\u00020\u0010H\u0016J\u0010\u0010\u001e\u001a\u00020\b2\u0006\u0010\u001f\u001a\u00020\u0014H\u0016J\u0018\u0010 \u001a\u00020\b2\u0006\u0010!\u001a\u00020\u00142\u0006\u0010\"\u001a\u00020\u0018H\u0016R\u0014\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006#"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/grammarspeaking/router/GrammarSpeakingRouter;", "Lcom/lolaspeak/lolaspeak/modules/grammarspeaking/router/GrammarSpeakingRouterInput;", "activity", "Ljava/lang/ref/WeakReference;", "Lcom/lolaspeak/lolaspeak/modules/grammarspeaking/activity/GrammarSpeakingActivity;", "<init>", "(Ljava/lang/ref/WeakReference;)V", "close", "", "openLanguagesScreen", "launcher", "Landroidx/activity/result/ActivityResultLauncher;", "Landroid/content/Intent;", "openWordsCollectionSelector", "openFavoritesScreen", "phraseText", "", "wordsCollectionKind", "Lcom/lolaspeak/lolaspeak/modules/words/model/WordsCollectionKind;", "wordsUserPackId", "", "openRewardScreen", "quality", "nextPracticeAvailable", "", "openGrammar", "sentence", "targetSentence", "grammarTask", "assignmentText", "openIssueReportModal", "grammarSpeakingId", "openTheory", "theoryId", "isAiContent", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class GrammarSpeakingRouter implements GrammarSpeakingRouterInput {
    private final WeakReference<GrammarSpeakingActivity> activity;

    public GrammarSpeakingRouter(WeakReference<GrammarSpeakingActivity> activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.activity = activity;
    }

    @Override // com.lolaspeak.lolaspeak.modules.grammarspeaking.router.GrammarSpeakingRouterInput
    public void close() {
        GrammarSpeakingActivity grammarSpeakingActivity = this.activity.get();
        if (grammarSpeakingActivity != null) {
            grammarSpeakingActivity.finish();
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.grammarspeaking.router.GrammarSpeakingRouterInput
    public void openLanguagesScreen(ActivityResultLauncher<Intent> launcher) {
        Intrinsics.checkNotNullParameter(launcher, "launcher");
        GrammarSpeakingActivity grammarSpeakingActivity = this.activity.get();
        if (grammarSpeakingActivity != null) {
            Intent intent = new Intent(grammarSpeakingActivity, (Class<?>) LanguagesActivity.class);
            intent.putExtra(LanguagesActivity.SCREEN_TYPE_EXTRA, LanguagesScreenType.NATIVE_LANGUAGE);
            intent.putExtra(LanguagesActivity.SHOW_SKIP_EXTRA, true);
            launcher.launch(intent);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.grammarspeaking.router.GrammarSpeakingRouterInput
    public void openWordsCollectionSelector(ActivityResultLauncher<Intent> launcher) {
        Intrinsics.checkNotNullParameter(launcher, "launcher");
        GrammarSpeakingActivity grammarSpeakingActivity = this.activity.get();
        if (grammarSpeakingActivity != null) {
            Intent intent = new Intent(grammarSpeakingActivity, (Class<?>) WordsCollectionListActivity.class);
            intent.putExtra("ACTIVITY_SOURCE_EXTRA", Source.CHATS);
            launcher.launch(intent);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.grammarspeaking.router.GrammarSpeakingRouterInput
    public void openFavoritesScreen(String phraseText, WordsCollectionKind wordsCollectionKind, int wordsUserPackId) {
        Intrinsics.checkNotNullParameter(phraseText, "phraseText");
        Intrinsics.checkNotNullParameter(wordsCollectionKind, "wordsCollectionKind");
        GrammarSpeakingActivity grammarSpeakingActivity = this.activity.get();
        if (grammarSpeakingActivity != null) {
            Intent intent = new Intent(grammarSpeakingActivity, (Class<?>) FavoritesAddActivity.class);
            intent.putExtra("PHRASE_TEXT_EXTRA", phraseText);
            intent.putExtra(FavoritesAddActivity.WORDS_ADDED_SOURCE_EXTRA, FavoritesWordsAddedSource.GRAMMAR);
            intent.putExtra("WORDS_COLLECTION_KIND_EXTRA", wordsCollectionKind);
            intent.putExtra("WORDS_USER_PACK_ID_EXTRA", wordsUserPackId);
            grammarSpeakingActivity.startActivity(intent);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.grammarspeaking.router.GrammarSpeakingRouterInput
    public void openRewardScreen(ActivityResultLauncher<Intent> launcher, int quality, boolean nextPracticeAvailable) {
        Intrinsics.checkNotNullParameter(launcher, "launcher");
        GrammarSpeakingActivity grammarSpeakingActivity = this.activity.get();
        if (grammarSpeakingActivity != null) {
            Intent intent = new Intent(grammarSpeakingActivity, (Class<?>) GrammarRewardActivity.class);
            intent.putExtra("QUALITY_EXTRA", quality);
            intent.putExtra(GrammarRewardActivity.NEXT_PRACTICE_AVAILABLE_EXTRA, nextPracticeAvailable);
            try {
                launcher.launch(intent);
            } catch (Exception unused) {
            }
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.grammarspeaking.router.GrammarSpeakingRouterInput
    public void openGrammar(String sentence, String targetSentence, String grammarTask, String assignmentText) {
        Intrinsics.checkNotNullParameter(sentence, "sentence");
        Intrinsics.checkNotNullParameter(targetSentence, "targetSentence");
        Intrinsics.checkNotNullParameter(grammarTask, "grammarTask");
        Intrinsics.checkNotNullParameter(assignmentText, "assignmentText");
        GrammarSpeakingActivity grammarSpeakingActivity = this.activity.get();
        if (grammarSpeakingActivity != null) {
            Intent intent = new Intent(grammarSpeakingActivity, (Class<?>) GrammarDetailsActivity.class);
            intent.putExtra("ACTIVITY_SOURCE_EXTRA", Source.GRAMMAR);
            intent.putExtra(GrammarDetailsActivity.RECOGNIZED_TEXT_EXTRA, sentence);
            intent.putExtra(GrammarDetailsActivity.TARGET_TEXT_EXTRA, targetSentence);
            intent.putExtra(GrammarDetailsActivity.GRAMMAR_TASK, grammarTask);
            intent.putExtra(GrammarDetailsActivity.ASSIGNMENT_TEXT, assignmentText);
            grammarSpeakingActivity.startActivity(intent);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.grammarspeaking.router.GrammarSpeakingRouterInput
    public void openIssueReportModal(int grammarSpeakingId) {
        GrammarSpeakingActivity grammarSpeakingActivity = this.activity.get();
        if (grammarSpeakingActivity != null) {
            FeedbackFragment.Companion.newInstance$default(FeedbackFragment.INSTANCE, FeedbackDialogKind.REPORT, null, null, null, IssueReportSource.GRAMMAR_SPEAKING, Integer.valueOf(grammarSpeakingId), null, null, null, null, null, null, 4046, null).show(grammarSpeakingActivity.getSupportFragmentManager(), FeedbackFragment.TAG);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.grammarspeaking.router.GrammarSpeakingRouterInput
    public void openTheory(int theoryId, boolean isAiContent) {
        GrammarSpeakingActivity grammarSpeakingActivity = this.activity.get();
        if (grammarSpeakingActivity != null) {
            Intent intent = new Intent(grammarSpeakingActivity, (Class<?>) GrammarTheoryActivity.class);
            intent.putExtra(GrammarTheoryActivity.GRAMMAR_THEORY_ID_EXTRA, theoryId);
            intent.putExtra(GrammarTheoryActivity.SHOW_NEXT_BUTTON_EXTRA, false);
            intent.putExtra("IS_AI_CONTENT_EXTRA", isAiContent);
            intent.putExtra(GrammarTheoryActivity.GRAMMAR_EXERCISE_SOURCE_EXTRA, GrammarExerciseSource.SPEAKING);
            grammarSpeakingActivity.startActivity(intent);
        }
    }
}
