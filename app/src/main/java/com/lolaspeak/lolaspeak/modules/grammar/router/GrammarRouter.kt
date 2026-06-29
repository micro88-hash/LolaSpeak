package com.lolaspeak.lolaspeak.modules.grammar.router;

import android.content.Intent;
import androidx.activity.result.ActivityResultLauncher;
import androidx.fragment.app.FragmentActivity;
import com.lolaspeak.lolaspeak.modules.achievement.activity.AchievementActivity;
import com.lolaspeak.lolaspeak.modules.achievement.model.AchievementItem;
import com.lolaspeak.lolaspeak.modules.feedback.fragment.FeedbackFragment;
import com.lolaspeak.lolaspeak.modules.feedback.model.FeedbackDialogKind;
import com.lolaspeak.lolaspeak.modules.grammar.fragment.GrammarFragment;
import com.lolaspeak.lolaspeak.modules.grammarspeaking.activity.GrammarSpeakingActivity;
import com.lolaspeak.lolaspeak.modules.grammartheory.activity.GrammarTheoryActivity;
import com.lolaspeak.lolaspeak.modules.leaderboardresult.activity.LeaderboardResultActivity;
import com.lolaspeak.lolaspeak.modules.leaderboardresult.model.LeaderboardResultData;
import com.lolaspeak.lolaspeak.modules.main.activity.MainActivityInput;
import com.lolaspeak.lolaspeak.modules.profile.activity.ProfileActivity;
import com.lolaspeak.lolaspeak.modules.streakdaycompleted.activity.StreakDayCompletedActivity;
import com.lolaspeak.lolaspeak.modules.words.model.WordsCollectionKind;
import com.lolaspeak.lolaspeak.modules.wordspractice.activity.WordsPracticeActivity;
import com.lolaspeak.lolaspeak.networking.model.streak.StreakProgress;
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.model.GrammarExerciseSource;
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.model.Source;
import io.sentry.protocol.Request;
import java.lang.ref.WeakReference;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: GrammarRouter.kt */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0016J\u0010\u0010\u000b\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\rH\u0016J\u0010\u0010\u000e\u001a\u00020\b2\u0006\u0010\u000f\u001a\u00020\u0010H\u0016J\b\u0010\u0011\u001a\u00020\bH\u0016J\u0010\u0010\u0012\u001a\u00020\b2\u0006\u0010\u0013\u001a\u00020\u0014H\u0016J.\u0010\u0015\u001a\u00020\b2\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00180\u00172\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u001c\u001a\u00020\u001dH\u0016J&\u0010\u001e\u001a\u00020\b2\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00180\u00172\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u001aH\u0016J&\u0010\u001f\u001a\u00020\b2\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00180\u00172\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u001aH\u0016J\b\u0010 \u001a\u00020\bH\u0016J\b\u0010!\u001a\u00020\bH\u0016R\u0014\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\""}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/grammar/router/GrammarRouter;", "Lcom/lolaspeak/lolaspeak/modules/grammar/router/GrammarRouterInput;", "fragment", "Ljava/lang/ref/WeakReference;", "Lcom/lolaspeak/lolaspeak/modules/grammar/fragment/GrammarFragment;", "<init>", "(Ljava/lang/ref/WeakReference;)V", "openStreakDayCompleted", "", "streakProgress", "Lcom/lolaspeak/lolaspeak/networking/model/streak/StreakProgress;", "openAchievement", "achievementItem", "Lcom/lolaspeak/lolaspeak/modules/achievement/model/AchievementItem;", "openLeaderboardResult", "leaderboardResult", "Lcom/lolaspeak/lolaspeak/modules/leaderboardresult/model/LeaderboardResultData;", "openProfile", "openPaywall", "source", "Lcom/lolaspeak/lolaspeak/services/analytics/mixpanel/model/Source;", "openGrammarTheory", "launcher", "Landroidx/activity/result/ActivityResultLauncher;", "Landroid/content/Intent;", "id", "", "programId", "exerciseSource", "Lcom/lolaspeak/lolaspeak/services/analytics/mixpanel/model/GrammarExerciseSource;", "openGrammarTopic", "openGrammarSpeaking", "openFeedbackModal", "openGiftPurchaseScreen", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class GrammarRouter implements GrammarRouterInput {
    private final WeakReference<GrammarFragment> fragment;

    public GrammarRouter(WeakReference<GrammarFragment> fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.fragment = fragment;
    }

    @Override // com.lolaspeak.lolaspeak.modules.grammar.router.GrammarRouterInput
    public void openStreakDayCompleted(StreakProgress streakProgress) {
        FragmentActivity activity;
        Intrinsics.checkNotNullParameter(streakProgress, "streakProgress");
        GrammarFragment grammarFragment = this.fragment.get();
        if (grammarFragment == null || (activity = grammarFragment.getActivity()) == null) {
            return;
        }
        Intent intent = new Intent(activity, (Class<?>) StreakDayCompletedActivity.class);
        intent.putExtra(StreakDayCompletedActivity.STREAK_PROGRESS_EXTRA, streakProgress);
        activity.startActivity(intent);
    }

    @Override // com.lolaspeak.lolaspeak.modules.grammar.router.GrammarRouterInput
    public void openAchievement(AchievementItem achievementItem) {
        FragmentActivity activity;
        Intrinsics.checkNotNullParameter(achievementItem, "achievementItem");
        GrammarFragment grammarFragment = this.fragment.get();
        if (grammarFragment == null || (activity = grammarFragment.getActivity()) == null) {
            return;
        }
        Intent intent = new Intent(activity, (Class<?>) AchievementActivity.class);
        intent.putExtra(AchievementActivity.ACHIEVEMENT_ITEM_EXTRA, achievementItem);
        intent.putExtra(AchievementActivity.IS_NEW_ACHIEVEMENT_EXTRA, true);
        activity.startActivity(intent);
    }

    @Override // com.lolaspeak.lolaspeak.modules.grammar.router.GrammarRouterInput
    public void openLeaderboardResult(LeaderboardResultData leaderboardResult) {
        Intrinsics.checkNotNullParameter(leaderboardResult, "leaderboardResult");
        GrammarFragment grammarFragment = this.fragment.get();
        if (grammarFragment != null) {
            Intent intent = new Intent(grammarFragment.getActivity(), (Class<?>) LeaderboardResultActivity.class);
            intent.putExtra(LeaderboardResultActivity.LEADERBOARD_RESULT_DATA_EXTRA, leaderboardResult);
            FragmentActivity activity = grammarFragment.getActivity();
            if (activity != null) {
                activity.startActivity(intent);
            }
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.grammar.router.GrammarRouterInput
    public void openProfile() {
        GrammarFragment grammarFragment = this.fragment.get();
        if (grammarFragment != null) {
            Intent intent = new Intent(grammarFragment.getActivity(), (Class<?>) ProfileActivity.class);
            FragmentActivity activity = grammarFragment.getActivity();
            if (activity != null) {
                activity.startActivity(intent);
            }
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.grammar.router.GrammarRouterInput
    public void openPaywall(Source source) {
        Intrinsics.checkNotNullParameter(source, "source");
        GrammarFragment grammarFragment = this.fragment.get();
        MainActivityInput mainActivityInput = (MainActivityInput) (grammarFragment != null ? grammarFragment.getActivity() : null);
        if (mainActivityInput == null) {
            return;
        }
        mainActivityInput.paywallRequestedFromChildFragment(source);
    }

    @Override // com.lolaspeak.lolaspeak.modules.grammar.router.GrammarRouterInput
    public void openGrammarTheory(ActivityResultLauncher<Intent> launcher, int id, int programId, GrammarExerciseSource exerciseSource) {
        Intrinsics.checkNotNullParameter(launcher, "launcher");
        Intrinsics.checkNotNullParameter(exerciseSource, "exerciseSource");
        GrammarFragment grammarFragment = this.fragment.get();
        if (grammarFragment != null) {
            Intent intent = new Intent(grammarFragment.getActivity(), (Class<?>) GrammarTheoryActivity.class);
            intent.putExtra(GrammarTheoryActivity.GRAMMAR_THEORY_ID_EXTRA, id);
            intent.putExtra("GRAMMAR_PROGRAM_ID_EXTRA", programId);
            intent.putExtra(GrammarTheoryActivity.GRAMMAR_EXERCISE_SOURCE_EXTRA, exerciseSource);
            intent.putExtra(GrammarTheoryActivity.SHOW_NEXT_BUTTON_EXTRA, true);
            launcher.launch(intent);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.grammar.router.GrammarRouterInput
    public void openGrammarTopic(ActivityResultLauncher<Intent> launcher, int id, int programId) {
        Intrinsics.checkNotNullParameter(launcher, "launcher");
        GrammarFragment grammarFragment = this.fragment.get();
        if (grammarFragment != null) {
            Intent intent = new Intent(grammarFragment.getActivity(), (Class<?>) WordsPracticeActivity.class);
            intent.putExtra("WORDS_COLLECTION_KIND_EXTRA", WordsCollectionKind.DEFAULT);
            intent.putExtra(WordsPracticeActivity.GRAMMAR_TOPIC_ID_EXTRA, id);
            intent.putExtra("GRAMMAR_PROGRAM_ID_EXTRA", programId);
            intent.putExtra("ACTIVITY_SOURCE_EXTRA", Source.GRAMMAR);
            launcher.launch(intent);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.grammar.router.GrammarRouterInput
    public void openGrammarSpeaking(ActivityResultLauncher<Intent> launcher, int id, int programId) {
        Intrinsics.checkNotNullParameter(launcher, "launcher");
        GrammarFragment grammarFragment = this.fragment.get();
        if (grammarFragment != null) {
            Intent intent = new Intent(grammarFragment.getActivity(), (Class<?>) GrammarSpeakingActivity.class);
            intent.putExtra(GrammarSpeakingActivity.GRAMMAR_SPEAKING_ID_EXTRA, id);
            intent.putExtra("GRAMMAR_PROGRAM_ID_EXTRA", programId);
            launcher.launch(intent);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.grammar.router.GrammarRouterInput
    public void openFeedbackModal() {
        GrammarFragment grammarFragment = this.fragment.get();
        if (grammarFragment != null) {
            FeedbackFragment.Companion.newInstance$default(FeedbackFragment.INSTANCE, FeedbackDialogKind.FEEDBACK_GRAMMAR, null, null, null, null, null, null, null, null, null, null, null, 4094, null).show(grammarFragment.getChildFragmentManager(), FeedbackFragment.TAG);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.grammar.router.GrammarRouterInput
    public void openGiftPurchaseScreen() {
        GrammarFragment grammarFragment = this.fragment.get();
        MainActivityInput mainActivityInput = (MainActivityInput) (grammarFragment != null ? grammarFragment.getActivity() : null);
        if (mainActivityInput == null) {
            return;
        }
        mainActivityInput.giftPurchaseRequestedFromChildFragment();
    }
}
