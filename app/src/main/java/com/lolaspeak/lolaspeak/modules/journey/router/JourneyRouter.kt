package com.lolaspeak.lolaspeak.modules.journey.router;

import android.app.Dialog;
import android.content.Intent;
import androidx.activity.result.ActivityResultLauncher;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.google.android.material.bottomsheet.BottomSheetDialogFragment;
import com.lolaspeak.lolaspeak.R;
import com.lolaspeak.lolaspeak.components.DailyWordsWidgetModal;
import com.lolaspeak.lolaspeak.components.FiveStarRateModal;
import com.lolaspeak.lolaspeak.components.LockedContentHint;
import com.lolaspeak.lolaspeak.modules.achievement.activity.AchievementActivity;
import com.lolaspeak.lolaspeak.modules.achievement.model.AchievementItem;
import com.lolaspeak.lolaspeak.modules.chatpractice.activity.ChatPracticeActivity;
import com.lolaspeak.lolaspeak.modules.feedback.fragment.FeedbackFragment;
import com.lolaspeak.lolaspeak.modules.feedback.model.FeedbackDialogKind;
import com.lolaspeak.lolaspeak.modules.journey.components.JourneyLockedItemHint;
import com.lolaspeak.lolaspeak.modules.journey.fragment.JourneyFragment;
import com.lolaspeak.lolaspeak.modules.journey.model.JourneyItemType;
import com.lolaspeak.lolaspeak.modules.journey.model.NewJourneyItemFeedback;
import com.lolaspeak.lolaspeak.modules.journeysectionslist.activity.JourneySectionsListActivity;
import com.lolaspeak.lolaspeak.modules.journeysettings.activity.JourneySettingsActivity;
import com.lolaspeak.lolaspeak.modules.leaderboard.activity.LeaderboardActivity;
import com.lolaspeak.lolaspeak.modules.leaderboardresult.activity.LeaderboardResultActivity;
import com.lolaspeak.lolaspeak.modules.leaderboardresult.model.LeaderboardResultData;
import com.lolaspeak.lolaspeak.modules.leaderboarduser.activity.LeaderboardUserActivity;
import com.lolaspeak.lolaspeak.modules.main.activity.MainActivityInput;
import com.lolaspeak.lolaspeak.modules.practice.activity.PracticeActivity;
import com.lolaspeak.lolaspeak.modules.profile.activity.ProfileActivity;
import com.lolaspeak.lolaspeak.modules.pronunciation.activity.PronunciationActivity;
import com.lolaspeak.lolaspeak.modules.streakdaycompleted.activity.StreakDayCompletedActivity;
import com.lolaspeak.lolaspeak.modules.tips.activity.TipsActivity;
import com.lolaspeak.lolaspeak.modules.tips.model.TipsSource;
import com.lolaspeak.lolaspeak.modules.unitcompleted.activity.UnitCompletedActivity;
import com.lolaspeak.lolaspeak.modules.words.model.WordsCollectionKind;
import com.lolaspeak.lolaspeak.modules.wordspractice.activity.WordsPracticeActivity;
import com.lolaspeak.lolaspeak.modules.wordstolearn.activity.WordsToLearnActivity;
import com.lolaspeak.lolaspeak.networking.model.streak.StreakProgress;
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.model.Source;
import io.sentry.protocol.Request;
import java.lang.ref.WeakReference;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: JourneyRouter.kt */
@Metadata(d1 = {"\u0000|\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0016J-\u0010\u000b\u001a\u00020\b2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r2\u0006\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0016¢\u0006\u0002\u0010\u0012JE\u0010\u0013\u001a\u00020\b2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r2\u0006\u0010\u0014\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0018\u001a\u00020\u0016H\u0016¢\u0006\u0002\u0010\u0019J-\u0010\u001a\u001a\u00020\b2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r2\u0006\u0010\u0014\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0016¢\u0006\u0002\u0010\u0012J-\u0010\u001b\u001a\u00020\b2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r2\u0006\u0010\u001c\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0016¢\u0006\u0002\u0010\u0012J.\u0010\u001d\u001a\u00020\b2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r2\u0006\u0010\u001e\u001a\u00020\u00102\u0006\u0010\u001f\u001a\u00020 2\u0006\u0010!\u001a\u00020\u0016H\u0016J\u001e\u0010\"\u001a\u00020\b2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r2\u0006\u0010#\u001a\u00020\u0010H\u0016J&\u0010$\u001a\u00020\b2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r2\u0006\u0010#\u001a\u00020\u00102\u0006\u0010%\u001a\u00020 H\u0016J\u001a\u0010&\u001a\u00020\b2\u0006\u0010'\u001a\u00020(2\b\u0010)\u001a\u0004\u0018\u00010*H\u0016J \u0010+\u001a\u00020\b2\u0006\u0010,\u001a\u00020-2\u0006\u0010\u0014\u001a\u00020\u00102\u0006\u0010.\u001a\u00020\u0010H\u0016J\u0010\u0010/\u001a\u00020\b2\u0006\u00100\u001a\u000201H\u0016J8\u00102\u001a\u00020\b2\u0006\u00103\u001a\u00020\u00102\u0006\u00104\u001a\u00020\u00162\u0006\u00105\u001a\u00020\u00102\u0006\u00106\u001a\u00020 2\u0006\u00107\u001a\u00020 2\u0006\u00108\u001a\u00020\u0010H\u0016J\u0010\u00109\u001a\u00020\b2\u0006\u0010:\u001a\u00020;H\u0016J\u0010\u0010<\u001a\u00020\b2\u0006\u0010=\u001a\u00020>H\u0016J\b\u0010?\u001a\u00020\bH\u0016J\b\u0010@\u001a\u00020\bH\u0016J\b\u0010A\u001a\u00020\bH\u0016J\b\u0010B\u001a\u00020\bH\u0016J\b\u0010C\u001a\u00020\bH\u0016J\u0010\u0010D\u001a\u00020\b2\u0006\u0010E\u001a\u00020\u0016H\u0016J\b\u0010F\u001a\u00020\bH\u0016J\u0016\u0010G\u001a\u00020\b2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\rH\u0016J\u0016\u0010H\u001a\u00020\b2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\rH\u0016J\b\u0010I\u001a\u00020\bH\u0016J\b\u0010J\u001a\u00020\bH\u0016J\u0010\u0010K\u001a\u00020\b2\u0006\u0010L\u001a\u00020MH\u0016J\b\u0010N\u001a\u00020\bH\u0016R\u0014\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006O"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/journey/router/JourneyRouter;", "Lcom/lolaspeak/lolaspeak/modules/journey/router/JourneyRouterInput;", "fragment", "Ljava/lang/ref/WeakReference;", "Lcom/lolaspeak/lolaspeak/modules/journey/fragment/JourneyFragment;", "<init>", "(Ljava/lang/ref/WeakReference;)V", "openPaywall", "", "source", "Lcom/lolaspeak/lolaspeak/services/analytics/mixpanel/model/Source;", "openPronunciation", "launcher", "Landroidx/activity/result/ActivityResultLauncher;", "Landroid/content/Intent;", "packId", "", "unitId", "(Landroidx/activity/result/ActivityResultLauncher;ILjava/lang/Integer;)V", "openEpisode", "episodeId", "nonPauseMode", "", "useReadAndSpeakMode", "improveEpisodesPronunciation", "(Landroidx/activity/result/ActivityResultLauncher;ILjava/lang/Integer;ZZZ)V", "openEpisodeTips", "openWatchVideo", "videoId", "openChatPractice", "chatId", "chatDifficulty", "", "isFreeSpeaking", "openWordsToLearn", "journeyItemId", "openWordsPractice", "journeyWordsType", "openFiveStarRateModal", "journeyItemTypeSettingsMode", "Lcom/lolaspeak/lolaspeak/components/FiveStarRateModal$JourneyItemTypeSettingsMode;", "journeyItemType", "Lcom/lolaspeak/lolaspeak/modules/journey/model/JourneyItemType;", "openFeedbackModal", "dialogKind", "Lcom/lolaspeak/lolaspeak/modules/feedback/model/FeedbackDialogKind;", "courseId", "openNewJourneyItemTextFeedback", "feedbackData", "Lcom/lolaspeak/lolaspeak/modules/journey/model/NewJourneyItemFeedback;", "openUnitCompleted", "unitNumber", "showSectionCompleted", "sectionNumber", "sectionName", "sectionImage", "sectionLessons", "openAchievement", "achievement", "Lcom/lolaspeak/lolaspeak/modules/achievement/model/AchievementItem;", "openStreakDayCompleted", "streakProgress", "Lcom/lolaspeak/lolaspeak/networking/model/streak/StreakProgress;", "openFutureJourneyContentHint", "openLockedJourneyContentHint", "notifyFirstLoadStarted", "notifyFirstLoadCompleted", "hideParentLoader", "openProfile", "scrollToStreak", "openDailyWordsWidgetModal", "openSectionsList", "openJourneySettingsActivity", "openLeaderboard", "openCompetitionStart", "openLeaderboardResult", "data", "Lcom/lolaspeak/lolaspeak/modules/leaderboardresult/model/LeaderboardResultData;", "openGiftPurchaseScreen", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class JourneyRouter implements JourneyRouterInput {
    private final WeakReference<JourneyFragment> fragment;

    public JourneyRouter(WeakReference<JourneyFragment> fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.fragment = fragment;
    }

    @Override // com.lolaspeak.lolaspeak.modules.journey.router.JourneyRouterInput
    public void openPaywall(Source source) {
        Intrinsics.checkNotNullParameter(source, "source");
        JourneyFragment journeyFragment = this.fragment.get();
        MainActivityInput mainActivityInput = (MainActivityInput) (journeyFragment != null ? journeyFragment.getActivity() : null);
        if (mainActivityInput == null) {
            return;
        }
        mainActivityInput.paywallRequestedFromChildFragment(source);
    }

    @Override // com.lolaspeak.lolaspeak.modules.journey.router.JourneyRouterInput
    public void openPronunciation(ActivityResultLauncher<Intent> launcher, int packId, Integer unitId) {
        Intrinsics.checkNotNullParameter(launcher, "launcher");
        JourneyFragment journeyFragment = this.fragment.get();
        if (journeyFragment != null) {
            Intent intent = new Intent(journeyFragment.getActivity(), (Class<?>) PronunciationActivity.class);
            intent.putExtra("PACK_ID_EXTRA", packId);
            intent.putExtra("UNIT_ID_EXTRA", unitId);
            intent.putExtra("ACTIVITY_SOURCE_EXTRA", Source.JOURNEY);
            launcher.launch(intent);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.journey.router.JourneyRouterInput
    public void openEpisode(ActivityResultLauncher<Intent> launcher, int episodeId, Integer unitId, boolean nonPauseMode, boolean useReadAndSpeakMode, boolean improveEpisodesPronunciation) {
        Intrinsics.checkNotNullParameter(launcher, "launcher");
        JourneyFragment journeyFragment = this.fragment.get();
        if (journeyFragment != null) {
            Intent intent = new Intent(journeyFragment.getActivity(), (Class<?>) PracticeActivity.class);
            intent.putExtra("EPISODE_ID_EXTRA", episodeId);
            intent.putExtra("UNIT_ID_EXTRA", unitId);
            intent.putExtra(PracticeActivity.NON_PAUSE_MODE_EXTRA, nonPauseMode);
            intent.putExtra(PracticeActivity.USE_READ_AND_SPEAK_MODE_EXTRA, useReadAndSpeakMode);
            intent.putExtra("IMPROVE_EPISODES_PRONUNCIATION_EXTRA", improveEpisodesPronunciation);
            intent.putExtra("ACTIVITY_SOURCE_EXTRA", Source.JOURNEY);
            launcher.launch(intent);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.journey.router.JourneyRouterInput
    public void openEpisodeTips(ActivityResultLauncher<Intent> launcher, int episodeId, Integer unitId) {
        FragmentActivity activity;
        Intrinsics.checkNotNullParameter(launcher, "launcher");
        JourneyFragment journeyFragment = this.fragment.get();
        if (journeyFragment == null || (activity = journeyFragment.getActivity()) == null) {
            return;
        }
        Intent intent = new Intent(activity, (Class<?>) TipsActivity.class);
        intent.putExtra("EPISODE_ID_EXTRA", episodeId);
        intent.putExtra("UNIT_ID_EXTRA", unitId);
        intent.putExtra("ACTIVITY_SOURCE_EXTRA", Source.JOURNEY);
        intent.putExtra(TipsActivity.TIPS_SOURCE_EXTRA, TipsSource.EPISODE_TIPS);
        launcher.launch(intent);
    }

    @Override // com.lolaspeak.lolaspeak.modules.journey.router.JourneyRouterInput
    public void openWatchVideo(ActivityResultLauncher<Intent> launcher, int videoId, Integer unitId) {
        FragmentActivity activity;
        Intrinsics.checkNotNullParameter(launcher, "launcher");
        JourneyFragment journeyFragment = this.fragment.get();
        if (journeyFragment == null || (activity = journeyFragment.getActivity()) == null) {
            return;
        }
        Intent intent = new Intent(activity, (Class<?>) TipsActivity.class);
        intent.putExtra("TIP_ID_EXTRA", videoId);
        intent.putExtra("UNIT_ID_EXTRA", unitId);
        intent.putExtra("ACTIVITY_SOURCE_EXTRA", Source.JOURNEY);
        intent.putExtra(TipsActivity.TIPS_SOURCE_EXTRA, TipsSource.JOURNEY_VIDEO);
        launcher.launch(intent);
    }

    @Override // com.lolaspeak.lolaspeak.modules.journey.router.JourneyRouterInput
    public void openChatPractice(ActivityResultLauncher<Intent> launcher, int chatId, String chatDifficulty, boolean isFreeSpeaking) {
        Intrinsics.checkNotNullParameter(launcher, "launcher");
        Intrinsics.checkNotNullParameter(chatDifficulty, "chatDifficulty");
        JourneyFragment journeyFragment = this.fragment.get();
        if (journeyFragment != null) {
            Intent intent = new Intent(journeyFragment.getActivity(), (Class<?>) ChatPracticeActivity.class);
            intent.putExtra("CHAT_ID_EXTRA", chatId);
            intent.putExtra(ChatPracticeActivity.CHAT_DIFFICULTY_EXTRA, chatDifficulty);
            intent.putExtra(ChatPracticeActivity.IS_FREE_SPEAKING_EXTRA, isFreeSpeaking);
            intent.putExtra("ACTIVITY_SOURCE_EXTRA", Source.JOURNEY);
            launcher.launch(intent);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.journey.router.JourneyRouterInput
    public void openWordsToLearn(ActivityResultLauncher<Intent> launcher, int journeyItemId) {
        Intrinsics.checkNotNullParameter(launcher, "launcher");
        JourneyFragment journeyFragment = this.fragment.get();
        if (journeyFragment != null) {
            Intent intent = new Intent(journeyFragment.getActivity(), (Class<?>) WordsToLearnActivity.class);
            intent.putExtra("JOURNEY_ITEM_ID_EXTRA", journeyItemId);
            launcher.launch(intent);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.journey.router.JourneyRouterInput
    public void openWordsPractice(ActivityResultLauncher<Intent> launcher, int journeyItemId, String journeyWordsType) {
        Intrinsics.checkNotNullParameter(launcher, "launcher");
        Intrinsics.checkNotNullParameter(journeyWordsType, "journeyWordsType");
        JourneyFragment journeyFragment = this.fragment.get();
        if (journeyFragment != null) {
            Intent intent = new Intent(journeyFragment.getActivity(), (Class<?>) WordsPracticeActivity.class);
            intent.putExtra("WORDS_COLLECTION_KIND_EXTRA", WordsCollectionKind.DEFAULT);
            intent.putExtra("JOURNEY_ITEM_ID_EXTRA", journeyItemId);
            intent.putExtra(WordsPracticeActivity.JOURNEY_WORDS_TYPE_EXTRA, journeyWordsType);
            intent.putExtra("ACTIVITY_SOURCE_EXTRA", Source.JOURNEY);
            launcher.launch(intent);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.journey.router.JourneyRouterInput
    public void openFiveStarRateModal(FiveStarRateModal.JourneyItemTypeSettingsMode journeyItemTypeSettingsMode, JourneyItemType journeyItemType) {
        Intrinsics.checkNotNullParameter(journeyItemTypeSettingsMode, "journeyItemTypeSettingsMode");
        JourneyFragment journeyFragment = this.fragment.get();
        if (journeyFragment != null) {
            FiveStarRateModal.INSTANCE.newInstance(true, journeyItemTypeSettingsMode, journeyItemType).show(journeyFragment.getChildFragmentManager(), FiveStarRateModal.TAG);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.journey.router.JourneyRouterInput
    public void openFeedbackModal(FeedbackDialogKind dialogKind, int episodeId, int courseId) {
        Intrinsics.checkNotNullParameter(dialogKind, "dialogKind");
        JourneyFragment journeyFragment = this.fragment.get();
        if (journeyFragment != null) {
            FeedbackFragment.Companion.newInstance$default(FeedbackFragment.INSTANCE, dialogKind, Integer.valueOf(episodeId), Integer.valueOf(courseId), null, null, null, null, null, null, null, null, null, 4088, null).show(journeyFragment.getChildFragmentManager(), FeedbackFragment.TAG);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.journey.router.JourneyRouterInput
    public void openNewJourneyItemTextFeedback(NewJourneyItemFeedback feedbackData) {
        Intrinsics.checkNotNullParameter(feedbackData, "feedbackData");
        JourneyFragment journeyFragment = this.fragment.get();
        if (journeyFragment != null) {
            FeedbackFragment.Companion.newInstance$default(FeedbackFragment.INSTANCE, FeedbackDialogKind.FEEDBACK_NEW_JOURNEY, null, null, null, null, null, null, null, null, feedbackData, null, null, 3582, null).show(journeyFragment.getChildFragmentManager(), FeedbackFragment.TAG);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.journey.router.JourneyRouterInput
    public void openUnitCompleted(int unitNumber, boolean showSectionCompleted, int sectionNumber, String sectionName, String sectionImage, int sectionLessons) {
        FragmentActivity activity;
        Intrinsics.checkNotNullParameter(sectionName, "sectionName");
        Intrinsics.checkNotNullParameter(sectionImage, "sectionImage");
        JourneyFragment journeyFragment = this.fragment.get();
        if (journeyFragment == null || (activity = journeyFragment.getActivity()) == null) {
            return;
        }
        Intent intent = new Intent(activity, (Class<?>) UnitCompletedActivity.class);
        intent.putExtra(UnitCompletedActivity.UNIT_NUMBER_EXTRA, unitNumber);
        intent.putExtra(UnitCompletedActivity.SHOW_SECTION_COMPLETED_EXTRA, showSectionCompleted);
        intent.putExtra(UnitCompletedActivity.SECTION_NUMBER_EXTRA, sectionNumber);
        intent.putExtra(UnitCompletedActivity.SECTION_NAME_EXTRA, sectionName);
        intent.putExtra(UnitCompletedActivity.SECTION_IMAGE_EXTRA, sectionImage);
        intent.putExtra(UnitCompletedActivity.SECTION_LESSONS_EXTRA, sectionLessons);
        journeyFragment.startActivity(intent);
    }

    @Override // com.lolaspeak.lolaspeak.modules.journey.router.JourneyRouterInput
    public void openAchievement(AchievementItem achievement) {
        FragmentActivity activity;
        Intrinsics.checkNotNullParameter(achievement, "achievement");
        JourneyFragment journeyFragment = this.fragment.get();
        if (journeyFragment == null || (activity = journeyFragment.getActivity()) == null) {
            return;
        }
        Intent intent = new Intent(activity, (Class<?>) AchievementActivity.class);
        intent.putExtra(AchievementActivity.ACHIEVEMENT_ITEM_EXTRA, achievement);
        intent.putExtra(AchievementActivity.IS_NEW_ACHIEVEMENT_EXTRA, true);
        journeyFragment.startActivity(intent);
    }

    @Override // com.lolaspeak.lolaspeak.modules.journey.router.JourneyRouterInput
    public void openStreakDayCompleted(StreakProgress streakProgress) {
        FragmentActivity activity;
        Intrinsics.checkNotNullParameter(streakProgress, "streakProgress");
        JourneyFragment journeyFragment = this.fragment.get();
        if (journeyFragment == null || (activity = journeyFragment.getActivity()) == null) {
            return;
        }
        Intent intent = new Intent(activity, (Class<?>) StreakDayCompletedActivity.class);
        intent.putExtra(StreakDayCompletedActivity.STREAK_PROGRESS_EXTRA, streakProgress);
        journeyFragment.startActivity(intent);
    }

    @Override // com.lolaspeak.lolaspeak.modules.journey.router.JourneyRouterInput
    public void openFutureJourneyContentHint() {
        JourneyFragment journeyFragment = this.fragment.get();
        if (journeyFragment != null) {
            LockedContentHint.Companion.newInstance$default(LockedContentHint.INSTANCE, R.drawable.ic_locked_content_glassy, R.string.screen_journey_locked_content_hint_text, 0, 4, null).show(journeyFragment.getChildFragmentManager(), LockedContentHint.TAG);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.journey.router.JourneyRouterInput
    public void openLockedJourneyContentHint() {
        Dialog dialog;
        JourneyFragment journeyFragment = this.fragment.get();
        if (journeyFragment != null) {
            List<Fragment> fragments = journeyFragment.getChildFragmentManager().getFragments();
            Intrinsics.checkNotNullExpressionValue(fragments, "getFragments(...)");
            List<Fragment> list = fragments;
            if (!(list instanceof Collection) || !list.isEmpty()) {
                for (Fragment fragment : list) {
                    if ((fragment instanceof BottomSheetDialogFragment) && (dialog = ((BottomSheetDialogFragment) fragment).getDialog()) != null && dialog.isShowing()) {
                        return;
                    }
                }
            }
            JourneyLockedItemHint.INSTANCE.newInstance().show(journeyFragment.getChildFragmentManager(), JourneyLockedItemHint.TAG);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.journey.router.JourneyRouterInput
    public void notifyFirstLoadStarted() {
        JourneyFragment journeyFragment = this.fragment.get();
        MainActivityInput mainActivityInput = (MainActivityInput) (journeyFragment != null ? journeyFragment.getActivity() : null);
        if (mainActivityInput == null) {
            return;
        }
        mainActivityInput.firstLoadStarted();
    }

    @Override // com.lolaspeak.lolaspeak.modules.journey.router.JourneyRouterInput
    public void notifyFirstLoadCompleted() {
        JourneyFragment journeyFragment = this.fragment.get();
        MainActivityInput mainActivityInput = (MainActivityInput) (journeyFragment != null ? journeyFragment.getActivity() : null);
        if (mainActivityInput == null) {
            return;
        }
        mainActivityInput.firstLoadCompleted();
    }

    @Override // com.lolaspeak.lolaspeak.modules.journey.router.JourneyRouterInput
    public void hideParentLoader() {
        JourneyFragment journeyFragment = this.fragment.get();
        MainActivityInput mainActivityInput = (MainActivityInput) (journeyFragment != null ? journeyFragment.getActivity() : null);
        if (mainActivityInput == null) {
            return;
        }
        mainActivityInput.hideLoader();
    }

    @Override // com.lolaspeak.lolaspeak.modules.journey.router.JourneyRouterInput
    public void openProfile(boolean scrollToStreak) {
        JourneyFragment journeyFragment = this.fragment.get();
        if (journeyFragment != null) {
            Intent intent = new Intent(journeyFragment.getActivity(), (Class<?>) ProfileActivity.class);
            intent.putExtra(ProfileActivity.SCROLL_TO_STREAK_EXTRA, scrollToStreak);
            FragmentActivity activity = journeyFragment.getActivity();
            if (activity != null) {
                activity.startActivity(intent);
            }
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.journey.router.JourneyRouterInput
    public void openDailyWordsWidgetModal() {
        JourneyFragment journeyFragment = this.fragment.get();
        if (journeyFragment != null) {
            DailyWordsWidgetModal.Companion.newInstance$default(DailyWordsWidgetModal.INSTANCE, false, 1, null).show(journeyFragment.getChildFragmentManager(), DailyWordsWidgetModal.TAG);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.journey.router.JourneyRouterInput
    public void openSectionsList(ActivityResultLauncher<Intent> launcher) {
        Intrinsics.checkNotNullParameter(launcher, "launcher");
        JourneyFragment journeyFragment = this.fragment.get();
        if (journeyFragment != null) {
            launcher.launch(new Intent(journeyFragment.getActivity(), (Class<?>) JourneySectionsListActivity.class));
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.journey.router.JourneyRouterInput
    public void openJourneySettingsActivity(ActivityResultLauncher<Intent> launcher) {
        Intrinsics.checkNotNullParameter(launcher, "launcher");
        JourneyFragment journeyFragment = this.fragment.get();
        if (journeyFragment != null) {
            Intent intent = new Intent(journeyFragment.getActivity(), (Class<?>) JourneySettingsActivity.class);
            intent.putExtra("ACTIVITY_SOURCE_EXTRA", Source.JOURNEY);
            launcher.launch(intent);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.journey.router.JourneyRouterInput
    public void openLeaderboard() {
        JourneyFragment journeyFragment = this.fragment.get();
        if (journeyFragment != null) {
            Intent intent = new Intent(journeyFragment.getActivity(), (Class<?>) LeaderboardActivity.class);
            FragmentActivity activity = journeyFragment.getActivity();
            if (activity != null) {
                activity.startActivity(intent);
            }
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.journey.router.JourneyRouterInput
    public void openCompetitionStart() {
        FragmentActivity activity;
        JourneyFragment journeyFragment = this.fragment.get();
        if (journeyFragment == null || (activity = journeyFragment.getActivity()) == null) {
            return;
        }
        Intent intent = new Intent(activity, (Class<?>) LeaderboardUserActivity.class);
        intent.putExtra(LeaderboardUserActivity.IS_EDIT_MODE_EXTRA, false);
        activity.startActivity(intent);
    }

    @Override // com.lolaspeak.lolaspeak.modules.journey.router.JourneyRouterInput
    public void openLeaderboardResult(LeaderboardResultData data) {
        FragmentActivity activity;
        Intrinsics.checkNotNullParameter(data, "data");
        JourneyFragment journeyFragment = this.fragment.get();
        if (journeyFragment == null || (activity = journeyFragment.getActivity()) == null) {
            return;
        }
        Intent intent = new Intent(activity, (Class<?>) LeaderboardResultActivity.class);
        intent.putExtra(LeaderboardResultActivity.LEADERBOARD_RESULT_DATA_EXTRA, data);
        activity.startActivity(intent);
    }

    @Override // com.lolaspeak.lolaspeak.modules.journey.router.JourneyRouterInput
    public void openGiftPurchaseScreen() {
        JourneyFragment journeyFragment = this.fragment.get();
        MainActivityInput mainActivityInput = (MainActivityInput) (journeyFragment != null ? journeyFragment.getActivity() : null);
        if (mainActivityInput == null) {
            return;
        }
        mainActivityInput.giftPurchaseRequestedFromChildFragment();
    }
}
