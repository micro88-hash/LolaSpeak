package com.lolaspeak.lolaspeak.modules.journey.router;

import android.content.Intent;
import androidx.activity.result.ActivityResultLauncher;
import com.lolaspeak.lolaspeak.components.FiveStarRateModal;
import com.lolaspeak.lolaspeak.modules.achievement.model.AchievementItem;
import com.lolaspeak.lolaspeak.modules.feedback.model.FeedbackDialogKind;
import com.lolaspeak.lolaspeak.modules.journey.model.JourneyItemType;
import com.lolaspeak.lolaspeak.modules.journey.model.NewJourneyItemFeedback;
import com.lolaspeak.lolaspeak.modules.leaderboardresult.model.LeaderboardResultData;
import com.lolaspeak.lolaspeak.networking.model.streak.StreakProgress;
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.model.Source;
import kotlin.Metadata;

/* compiled from: JourneyRouterInput.kt */
@Metadata(d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J-\u0010\u0006\u001a\u00020\u00032\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0006\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH&¢\u0006\u0002\u0010\rJE\u0010\u000e\u001a\u00020\u00032\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0006\u0010\u000f\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020\u0011H&¢\u0006\u0002\u0010\u0014J-\u0010\u0015\u001a\u00020\u00032\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0006\u0010\u000f\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH&¢\u0006\u0002\u0010\rJ-\u0010\u0016\u001a\u00020\u00032\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0006\u0010\u0017\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH&¢\u0006\u0002\u0010\rJ.\u0010\u0018\u001a\u00020\u00032\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0006\u0010\u0019\u001a\u00020\u000b2\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u0011H&J\u001e\u0010\u001d\u001a\u00020\u00032\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0006\u0010\u001e\u001a\u00020\u000bH&J&\u0010\u001f\u001a\u00020\u00032\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0006\u0010\u001e\u001a\u00020\u000b2\u0006\u0010 \u001a\u00020\u001bH&J8\u0010!\u001a\u00020\u00032\u0006\u0010\"\u001a\u00020\u000b2\u0006\u0010#\u001a\u00020\u00112\u0006\u0010$\u001a\u00020\u000b2\u0006\u0010%\u001a\u00020\u001b2\u0006\u0010&\u001a\u00020\u001b2\u0006\u0010'\u001a\u00020\u000bH&J\u0010\u0010(\u001a\u00020\u00032\u0006\u0010)\u001a\u00020*H&J\u0010\u0010+\u001a\u00020\u00032\u0006\u0010,\u001a\u00020-H&J\b\u0010.\u001a\u00020\u0003H&J\b\u0010/\u001a\u00020\u0003H&J\u001a\u00100\u001a\u00020\u00032\u0006\u00101\u001a\u0002022\b\u00103\u001a\u0004\u0018\u000104H&J \u00105\u001a\u00020\u00032\u0006\u00106\u001a\u0002072\u0006\u0010\u000f\u001a\u00020\u000b2\u0006\u00108\u001a\u00020\u000bH&J\u0010\u00109\u001a\u00020\u00032\u0006\u0010:\u001a\u00020;H&J\b\u0010<\u001a\u00020\u0003H&J\b\u0010=\u001a\u00020\u0003H&J\b\u0010>\u001a\u00020\u0003H&J\u0010\u0010?\u001a\u00020\u00032\u0006\u0010@\u001a\u00020\u0011H&J\b\u0010A\u001a\u00020\u0003H&J\u0016\u0010B\u001a\u00020\u00032\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\bH&J\u0016\u0010C\u001a\u00020\u00032\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\bH&J\b\u0010D\u001a\u00020\u0003H&J\b\u0010E\u001a\u00020\u0003H&J\u0010\u0010F\u001a\u00020\u00032\u0006\u0010G\u001a\u00020HH&J\b\u0010I\u001a\u00020\u0003H&¨\u0006JÀ\u0006\u0003"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/journey/router/JourneyRouterInput;", "", "openPaywall", "", "source", "Lcom/lolaspeak/lolaspeak/services/analytics/mixpanel/model/Source;", "openPronunciation", "launcher", "Landroidx/activity/result/ActivityResultLauncher;", "Landroid/content/Intent;", "packId", "", "unitId", "(Landroidx/activity/result/ActivityResultLauncher;ILjava/lang/Integer;)V", "openEpisode", "episodeId", "nonPauseMode", "", "useReadAndSpeakMode", "improveEpisodesPronunciation", "(Landroidx/activity/result/ActivityResultLauncher;ILjava/lang/Integer;ZZZ)V", "openEpisodeTips", "openWatchVideo", "videoId", "openChatPractice", "chatId", "chatDifficulty", "", "isFreeSpeaking", "openWordsToLearn", "journeyItemId", "openWordsPractice", "journeyWordsType", "openUnitCompleted", "unitNumber", "showSectionCompleted", "sectionNumber", "sectionName", "sectionImage", "sectionLessons", "openAchievement", "achievement", "Lcom/lolaspeak/lolaspeak/modules/achievement/model/AchievementItem;", "openStreakDayCompleted", "streakProgress", "Lcom/lolaspeak/lolaspeak/networking/model/streak/StreakProgress;", "openFutureJourneyContentHint", "openLockedJourneyContentHint", "openFiveStarRateModal", "journeyItemTypeSettingsMode", "Lcom/lolaspeak/lolaspeak/components/FiveStarRateModal$JourneyItemTypeSettingsMode;", "journeyItemType", "Lcom/lolaspeak/lolaspeak/modules/journey/model/JourneyItemType;", "openFeedbackModal", "dialogKind", "Lcom/lolaspeak/lolaspeak/modules/feedback/model/FeedbackDialogKind;", "courseId", "openNewJourneyItemTextFeedback", "feedbackData", "Lcom/lolaspeak/lolaspeak/modules/journey/model/NewJourneyItemFeedback;", "notifyFirstLoadStarted", "notifyFirstLoadCompleted", "hideParentLoader", "openProfile", "scrollToStreak", "openDailyWordsWidgetModal", "openSectionsList", "openJourneySettingsActivity", "openLeaderboard", "openCompetitionStart", "openLeaderboardResult", "data", "Lcom/lolaspeak/lolaspeak/modules/leaderboardresult/model/LeaderboardResultData;", "openGiftPurchaseScreen", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public interface JourneyRouterInput {
    void hideParentLoader();

    void notifyFirstLoadCompleted();

    void notifyFirstLoadStarted();

    void openAchievement(AchievementItem achievement);

    void openChatPractice(ActivityResultLauncher<Intent> launcher, int chatId, String chatDifficulty, boolean isFreeSpeaking);

    void openCompetitionStart();

    void openDailyWordsWidgetModal();

    void openEpisode(ActivityResultLauncher<Intent> launcher, int episodeId, Integer unitId, boolean nonPauseMode, boolean useReadAndSpeakMode, boolean improveEpisodesPronunciation);

    void openEpisodeTips(ActivityResultLauncher<Intent> launcher, int episodeId, Integer unitId);

    void openFeedbackModal(FeedbackDialogKind dialogKind, int episodeId, int courseId);

    void openFiveStarRateModal(FiveStarRateModal.JourneyItemTypeSettingsMode journeyItemTypeSettingsMode, JourneyItemType journeyItemType);

    void openFutureJourneyContentHint();

    void openGiftPurchaseScreen();

    void openJourneySettingsActivity(ActivityResultLauncher<Intent> launcher);

    void openLeaderboard();

    void openLeaderboardResult(LeaderboardResultData data);

    void openLockedJourneyContentHint();

    void openNewJourneyItemTextFeedback(NewJourneyItemFeedback feedbackData);

    void openPaywall(Source source);

    void openProfile(boolean scrollToStreak);

    void openPronunciation(ActivityResultLauncher<Intent> launcher, int packId, Integer unitId);

    void openSectionsList(ActivityResultLauncher<Intent> launcher);

    void openStreakDayCompleted(StreakProgress streakProgress);

    void openUnitCompleted(int unitNumber, boolean showSectionCompleted, int sectionNumber, String sectionName, String sectionImage, int sectionLessons);

    void openWatchVideo(ActivityResultLauncher<Intent> launcher, int videoId, Integer unitId);

    void openWordsPractice(ActivityResultLauncher<Intent> launcher, int journeyItemId, String journeyWordsType);

    void openWordsToLearn(ActivityResultLauncher<Intent> launcher, int journeyItemId);
}
