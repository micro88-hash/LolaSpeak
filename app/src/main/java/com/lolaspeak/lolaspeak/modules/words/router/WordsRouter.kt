package com.lolaspeak.lolaspeak.modules.words.router;

import android.content.Intent;
import androidx.activity.result.ActivityResultLauncher;
import androidx.fragment.app.FragmentActivity;
import com.lolaspeak.lolaspeak.components.DailyWordsWidgetModal;
import com.lolaspeak.lolaspeak.components.FiveStarRateModal;
import com.lolaspeak.lolaspeak.modules.achievement.activity.AchievementActivity;
import com.lolaspeak.lolaspeak.modules.achievement.model.AchievementItem;
import com.lolaspeak.lolaspeak.modules.feedback.fragment.FeedbackFragment;
import com.lolaspeak.lolaspeak.modules.feedback.model.FeedbackDialogKind;
import com.lolaspeak.lolaspeak.modules.languagetest.activity.LanguageTestActivity;
import com.lolaspeak.lolaspeak.modules.leaderboardresult.activity.LeaderboardResultActivity;
import com.lolaspeak.lolaspeak.modules.leaderboardresult.model.LeaderboardResultData;
import com.lolaspeak.lolaspeak.modules.main.activity.MainActivityInput;
import com.lolaspeak.lolaspeak.modules.profile.activity.ProfileActivity;
import com.lolaspeak.lolaspeak.modules.streakdaycompleted.activity.StreakDayCompletedActivity;
import com.lolaspeak.lolaspeak.modules.words.fragment.WordsFragment;
import com.lolaspeak.lolaspeak.modules.words.model.WordsCollectionKind;
import com.lolaspeak.lolaspeak.modules.wordscollectiondata.activity.WordsCollectionDataActivity;
import com.lolaspeak.lolaspeak.modules.wordscollectionlist.activity.WordsCollectionListActivity;
import com.lolaspeak.lolaspeak.modules.wordslist.activity.WordsListActivity;
import com.lolaspeak.lolaspeak.modules.wordspractice.activity.WordsPracticeActivity;
import com.lolaspeak.lolaspeak.modules.wordstolearn.activity.WordsToLearnActivity;
import com.lolaspeak.lolaspeak.networking.model.streak.StreakProgress;
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.model.Source;
import io.sentry.protocol.Request;
import java.lang.ref.WeakReference;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: WordsRouter.kt */
@Metadata(d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\b\u0010\u0007\u001a\u00020\bH\u0016J\u0018\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rH\u0016J\u0010\u0010\u000e\u001a\u00020\b2\u0006\u0010\u000f\u001a\u00020\u0010H\u0016J\u0010\u0010\u0011\u001a\u00020\b2\u0006\u0010\u0012\u001a\u00020\u0013H\u0016J@\u0010\u0014\u001a\u00020\b2\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u001c\u001a\u00020\u001a2\u0006\u0010\u001d\u001a\u00020\u001a2\u0006\u0010\u001e\u001a\u00020\u0018H\u0016J\u001e\u0010\u001f\u001a\u00020\b2\f\u0010 \u001a\b\u0012\u0004\u0012\u00020\"0!2\u0006\u0010#\u001a\u00020\rH\u0016J<\u0010$\u001a\u00020\b2\f\u0010 \u001a\b\u0012\u0004\u0012\u00020\"0!2\u0006\u0010\u0015\u001a\u00020\u00162\f\u0010%\u001a\b\u0012\u0004\u0012\u00020\u00180&2\u0006\u0010\u001d\u001a\u00020\u001a2\u0006\u0010\u001e\u001a\u00020\u0018H\u0016J\b\u0010'\u001a\u00020\bH\u0016J\b\u0010(\u001a\u00020\bH\u0016J\u001e\u0010)\u001a\u00020\b2\f\u0010 \u001a\b\u0012\u0004\u0012\u00020\"0!2\u0006\u0010*\u001a\u00020\rH\u0016J\b\u0010+\u001a\u00020\bH\u0016J\b\u0010,\u001a\u00020\bH\u0016J\b\u0010-\u001a\u00020\bH\u0016J\u0010\u0010.\u001a\u00020\b2\u0006\u0010/\u001a\u000200H\u0016J\b\u00101\u001a\u00020\bH\u0016R\u0014\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u00062"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/words/router/WordsRouter;", "Lcom/lolaspeak/lolaspeak/modules/words/router/WordsRouterInput;", "fragment", "Ljava/lang/ref/WeakReference;", "Lcom/lolaspeak/lolaspeak/modules/words/fragment/WordsFragment;", "<init>", "(Ljava/lang/ref/WeakReference;)V", "openProfile", "", "openAchievement", "achievement", "Lcom/lolaspeak/lolaspeak/modules/achievement/model/AchievementItem;", "isNew", "", "openStreakDayCompleted", "streakProgress", "Lcom/lolaspeak/lolaspeak/networking/model/streak/StreakProgress;", "openPaywall", "source", "Lcom/lolaspeak/lolaspeak/services/analytics/mixpanel/model/Source;", "openWordsList", "wordsCollectionKind", "Lcom/lolaspeak/lolaspeak/modules/words/model/WordsCollectionKind;", "packId", "", "packTitle", "", "packCover", "packEmoji", "difficulty", "wordsCount", "openWordsToLearn", "launcher", "Landroidx/activity/result/ActivityResultLauncher;", "Landroid/content/Intent;", "useWordFromWidget", "openWordsPractice", "selectedWords", "", "openFiveStarRateModal", "openFirstWordsFeedbackModal", "openLanguageTest", "startPracticeAfter", "openDailyWordsWidgetModal", "openWordsCollectionList", "openWordsCollectionAdd", "openLeaderboardResult", "data", "Lcom/lolaspeak/lolaspeak/modules/leaderboardresult/model/LeaderboardResultData;", "openGiftPurchaseScreen", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class WordsRouter implements WordsRouterInput {
    private final WeakReference<WordsFragment> fragment;

    public WordsRouter(WeakReference<WordsFragment> fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.fragment = fragment;
    }

    @Override // com.lolaspeak.lolaspeak.modules.words.router.WordsRouterInput
    public void openProfile() {
        WordsFragment wordsFragment = this.fragment.get();
        if (wordsFragment != null) {
            Intent intent = new Intent(wordsFragment.getActivity(), (Class<?>) ProfileActivity.class);
            FragmentActivity activity = wordsFragment.getActivity();
            if (activity != null) {
                activity.startActivity(intent);
            }
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.words.router.WordsRouterInput
    public void openAchievement(AchievementItem achievement, boolean isNew) {
        FragmentActivity activity;
        Intrinsics.checkNotNullParameter(achievement, "achievement");
        WordsFragment wordsFragment = this.fragment.get();
        if (wordsFragment == null || (activity = wordsFragment.getActivity()) == null) {
            return;
        }
        Intent intent = new Intent(activity, (Class<?>) AchievementActivity.class);
        intent.putExtra(AchievementActivity.ACHIEVEMENT_ITEM_EXTRA, achievement);
        intent.putExtra(AchievementActivity.IS_NEW_ACHIEVEMENT_EXTRA, isNew);
        activity.startActivity(intent);
    }

    @Override // com.lolaspeak.lolaspeak.modules.words.router.WordsRouterInput
    public void openStreakDayCompleted(StreakProgress streakProgress) {
        FragmentActivity activity;
        Intrinsics.checkNotNullParameter(streakProgress, "streakProgress");
        WordsFragment wordsFragment = this.fragment.get();
        if (wordsFragment == null || (activity = wordsFragment.getActivity()) == null) {
            return;
        }
        Intent intent = new Intent(activity, (Class<?>) StreakDayCompletedActivity.class);
        intent.putExtra(StreakDayCompletedActivity.STREAK_PROGRESS_EXTRA, streakProgress);
        activity.startActivity(intent);
    }

    @Override // com.lolaspeak.lolaspeak.modules.words.router.WordsRouterInput
    public void openPaywall(Source source) {
        Intrinsics.checkNotNullParameter(source, "source");
        WordsFragment wordsFragment = this.fragment.get();
        MainActivityInput mainActivityInput = (MainActivityInput) (wordsFragment != null ? wordsFragment.getActivity() : null);
        if (mainActivityInput == null) {
            return;
        }
        mainActivityInput.paywallRequestedFromChildFragment(source);
    }

    @Override // com.lolaspeak.lolaspeak.modules.words.router.WordsRouterInput
    public void openWordsList(WordsCollectionKind wordsCollectionKind, int packId, String packTitle, String packCover, String packEmoji, String difficulty, int wordsCount) {
        Intrinsics.checkNotNullParameter(wordsCollectionKind, "wordsCollectionKind");
        Intrinsics.checkNotNullParameter(packTitle, "packTitle");
        Intrinsics.checkNotNullParameter(packCover, "packCover");
        Intrinsics.checkNotNullParameter(packEmoji, "packEmoji");
        Intrinsics.checkNotNullParameter(difficulty, "difficulty");
        WordsFragment wordsFragment = this.fragment.get();
        if (wordsFragment != null) {
            Intent intent = new Intent(wordsFragment.getActivity(), (Class<?>) WordsListActivity.class);
            intent.putExtra("ACTIVITY_SOURCE_EXTRA", Source.WORDS);
            intent.putExtra("WORDS_COLLECTION_KIND_EXTRA", wordsCollectionKind);
            intent.putExtra("PACK_ID_EXTRA", packId);
            intent.putExtra("PACK_TITLE_EXTRA", packTitle);
            intent.putExtra(WordsListActivity.PACK_ICON_EXTRA, packCover);
            intent.putExtra("PACK_EMOJI_EXTRA", packEmoji);
            intent.putExtra("DIFFICULTY_EXTRA", difficulty);
            intent.putExtra("WORDS_COUNT_EXTRA", wordsCount);
            FragmentActivity activity = wordsFragment.getActivity();
            if (activity != null) {
                activity.startActivity(intent);
            }
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.words.router.WordsRouterInput
    public void openWordsToLearn(ActivityResultLauncher<Intent> launcher, boolean useWordFromWidget) {
        Intrinsics.checkNotNullParameter(launcher, "launcher");
        WordsFragment wordsFragment = this.fragment.get();
        if (wordsFragment != null) {
            Intent intent = new Intent(wordsFragment.getActivity(), (Class<?>) WordsToLearnActivity.class);
            intent.putExtra(WordsToLearnActivity.USE_WORD_FROM_WIDGET_EXTRA, useWordFromWidget);
            launcher.launch(intent);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.words.router.WordsRouterInput
    public void openWordsPractice(ActivityResultLauncher<Intent> launcher, WordsCollectionKind wordsCollectionKind, List<Integer> selectedWords, String difficulty, int wordsCount) {
        Intrinsics.checkNotNullParameter(launcher, "launcher");
        Intrinsics.checkNotNullParameter(wordsCollectionKind, "wordsCollectionKind");
        Intrinsics.checkNotNullParameter(selectedWords, "selectedWords");
        Intrinsics.checkNotNullParameter(difficulty, "difficulty");
        WordsFragment wordsFragment = this.fragment.get();
        if (wordsFragment != null) {
            Intent intent = new Intent(wordsFragment.getActivity(), (Class<?>) WordsPracticeActivity.class);
            intent.putExtra("ACTIVITY_SOURCE_EXTRA", Source.WORDS);
            intent.putExtra("WORDS_COLLECTION_KIND_EXTRA", wordsCollectionKind);
            intent.putExtra("WORDS_TO_LEARN_EXTRA", CollectionsKt.toIntArray(selectedWords));
            intent.putExtra("DIFFICULTY_EXTRA", difficulty);
            intent.putExtra("WORDS_COUNT_EXTRA", wordsCount);
            launcher.launch(intent);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.words.router.WordsRouterInput
    public void openFiveStarRateModal() {
        WordsFragment wordsFragment = this.fragment.get();
        if (wordsFragment != null) {
            FiveStarRateModal.INSTANCE.newInstance(true, FiveStarRateModal.JourneyItemTypeSettingsMode.HIDDEN, null).show(wordsFragment.getChildFragmentManager(), FiveStarRateModal.TAG);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.words.router.WordsRouterInput
    public void openFirstWordsFeedbackModal() {
        WordsFragment wordsFragment = this.fragment.get();
        if (wordsFragment != null) {
            FeedbackFragment.Companion.newInstance$default(FeedbackFragment.INSTANCE, FeedbackDialogKind.FEEDBACK_WORDS, null, null, null, null, null, null, null, null, null, null, null, 4094, null).show(wordsFragment.getParentFragmentManager(), FeedbackFragment.TAG);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.words.router.WordsRouterInput
    public void openLanguageTest(ActivityResultLauncher<Intent> launcher, boolean startPracticeAfter) {
        Intrinsics.checkNotNullParameter(launcher, "launcher");
        WordsFragment wordsFragment = this.fragment.get();
        if (wordsFragment != null) {
            Intent intent = new Intent(wordsFragment.getActivity(), (Class<?>) LanguageTestActivity.class);
            intent.putExtra(LanguageTestActivity.START_PRACTICE_AFTER_EXTRA, startPracticeAfter);
            intent.putExtra(LanguageTestActivity.SHOW_PREPARE_SCREEN_EXTRA, true);
            launcher.launch(intent);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.words.router.WordsRouterInput
    public void openDailyWordsWidgetModal() {
        WordsFragment wordsFragment = this.fragment.get();
        if (wordsFragment != null) {
            DailyWordsWidgetModal.Companion.newInstance$default(DailyWordsWidgetModal.INSTANCE, false, 1, null).show(wordsFragment.getChildFragmentManager(), DailyWordsWidgetModal.TAG);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.words.router.WordsRouterInput
    public void openWordsCollectionList() {
        WordsFragment wordsFragment = this.fragment.get();
        if (wordsFragment != null) {
            Intent intent = new Intent(wordsFragment.getActivity(), (Class<?>) WordsCollectionListActivity.class);
            intent.putExtra("ACTIVITY_SOURCE_EXTRA", Source.WORDS);
            FragmentActivity activity = wordsFragment.getActivity();
            if (activity != null) {
                activity.startActivity(intent);
            }
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.words.router.WordsRouterInput
    public void openWordsCollectionAdd() {
        WordsFragment wordsFragment = this.fragment.get();
        if (wordsFragment != null) {
            Intent intent = new Intent(wordsFragment.getActivity(), (Class<?>) WordsCollectionDataActivity.class);
            FragmentActivity activity = wordsFragment.getActivity();
            if (activity != null) {
                activity.startActivity(intent);
            }
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.words.router.WordsRouterInput
    public void openLeaderboardResult(LeaderboardResultData data) {
        Intrinsics.checkNotNullParameter(data, "data");
        WordsFragment wordsFragment = this.fragment.get();
        if (wordsFragment != null) {
            Intent intent = new Intent(wordsFragment.getActivity(), (Class<?>) LeaderboardResultActivity.class);
            intent.putExtra(LeaderboardResultActivity.LEADERBOARD_RESULT_DATA_EXTRA, data);
            FragmentActivity activity = wordsFragment.getActivity();
            if (activity != null) {
                activity.startActivity(intent);
            }
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.words.router.WordsRouterInput
    public void openGiftPurchaseScreen() {
        WordsFragment wordsFragment = this.fragment.get();
        MainActivityInput mainActivityInput = (MainActivityInput) (wordsFragment != null ? wordsFragment.getActivity() : null);
        if (mainActivityInput == null) {
            return;
        }
        mainActivityInput.giftPurchaseRequestedFromChildFragment();
    }
}
