package com.lolaspeak.lolaspeak.modules.journey.fragment;

import com.lolaspeak.lolaspeak.components.FiveStarRateModal;
import com.lolaspeak.lolaspeak.modules.achievement.model.AchievementItem;
import com.lolaspeak.lolaspeak.modules.feedback.model.FeedbackDialogKind;
import com.lolaspeak.lolaspeak.modules.journey.model.JourneyItem;
import com.lolaspeak.lolaspeak.modules.journey.model.JourneyItemType;
import com.lolaspeak.lolaspeak.modules.journey.model.JourneyNextSectionItem;
import com.lolaspeak.lolaspeak.modules.journey.model.NewJourneyItemFeedback;
import com.lolaspeak.lolaspeak.modules.leaderboardresult.model.LeaderboardResultData;
import com.lolaspeak.lolaspeak.modules.profile.model.LeaderboardButtonsData;
import com.lolaspeak.lolaspeak.networking.model.streak.StreakProgress;
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.model.Source;
import java.util.List;
import kotlin.Metadata;

/* compiled from: JourneyFragmentInput.kt */
@Metadata(d1 = {"\u0000\u0082\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0016\u0010\u0006\u001a\u00020\u00032\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\bH&J\u0016\u0010\n\u001a\u00020\u00032\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u000b0\bH&J\u001f\u0010\f\u001a\u00020\u00032\u0006\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH&¢\u0006\u0002\u0010\u0010J7\u0010\u0011\u001a\u00020\u00032\u0006\u0010\u0012\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\u0014H&¢\u0006\u0002\u0010\u0017J\u001f\u0010\u0018\u001a\u00020\u00032\u0006\u0010\u0012\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH&¢\u0006\u0002\u0010\u0010J\u001f\u0010\u0019\u001a\u00020\u00032\u0006\u0010\u001a\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH&¢\u0006\u0002\u0010\u0010J \u0010\u001b\u001a\u00020\u00032\u0006\u0010\u001c\u001a\u00020\u000e2\u0006\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020\u0014H&J\u0010\u0010 \u001a\u00020\u00032\u0006\u0010!\u001a\u00020\u000eH&J\u0018\u0010\"\u001a\u00020\u00032\u0006\u0010!\u001a\u00020\u000e2\u0006\u0010#\u001a\u00020\u001eH&J\u0010\u0010$\u001a\u00020\u00032\u0006\u0010%\u001a\u00020\u0014H&J\u0016\u0010&\u001a\u00020\u00032\f\u0010'\u001a\b\u0012\u0004\u0012\u00020\u001e0\bH&J\b\u0010(\u001a\u00020\u0003H&J\u0010\u0010)\u001a\u00020\u00032\u0006\u0010*\u001a\u00020+H&J\u0018\u0010,\u001a\u00020\u00032\u0006\u0010-\u001a\u00020\u000e2\u0006\u0010.\u001a\u00020\u0014H&J\u0010\u0010/\u001a\u00020\u00032\u0006\u00100\u001a\u00020\u0014H&J \u00101\u001a\u00020\u00032\u0006\u00102\u001a\u00020\u000e2\u0006\u00103\u001a\u00020\u001e2\u0006\u00104\u001a\u00020\u0014H&J\u0018\u00105\u001a\u00020\u00032\u0006\u00106\u001a\u00020\u000e2\u0006\u00107\u001a\u00020\u0014H&J\u0018\u00108\u001a\u00020\u00032\u0006\u00106\u001a\u00020\u000e2\u0006\u00107\u001a\u00020\u0014H&J8\u00109\u001a\u00020\u00032\u0006\u0010:\u001a\u00020\u000e2\u0006\u0010;\u001a\u00020\u00142\u0006\u00102\u001a\u00020\u000e2\u0006\u00103\u001a\u00020\u001e2\u0006\u0010<\u001a\u00020\u001e2\u0006\u0010=\u001a\u00020\u000eH&J\u0010\u0010>\u001a\u00020\u00032\u0006\u0010?\u001a\u00020@H&J\b\u0010A\u001a\u00020\u0003H&J\b\u0010B\u001a\u00020\u0003H&J\b\u0010C\u001a\u00020\u0003H&J\u0010\u0010D\u001a\u00020\u00032\u0006\u0010E\u001a\u00020FH&J\u001a\u0010G\u001a\u00020\u00032\u0006\u0010H\u001a\u00020I2\b\u0010J\u001a\u0004\u0018\u00010+H&J \u0010K\u001a\u00020\u00032\u0006\u0010L\u001a\u00020M2\u0006\u0010\u0012\u001a\u00020\u000e2\u0006\u0010N\u001a\u00020\u000eH&J\u0010\u0010O\u001a\u00020\u00032\u0006\u0010P\u001a\u00020QH&J\b\u0010R\u001a\u00020\u0003H&J\b\u0010S\u001a\u00020\u0003H&J\u0010\u0010T\u001a\u00020\u00032\u0006\u0010U\u001a\u00020\u0014H&J\b\u0010V\u001a\u00020\u0003H&J\u0010\u0010W\u001a\u00020\u00032\u0006\u0010X\u001a\u00020\u001eH&J\b\u0010Y\u001a\u00020\u0003H&J\b\u0010Z\u001a\u00020\u0003H&J\u001f\u0010[\u001a\u00020\u00032\u0006\u0010\\\u001a\u00020]2\b\u0010^\u001a\u0004\u0018\u00010\u000eH&¢\u0006\u0002\u0010_J\b\u0010`\u001a\u00020\u0003H&J\b\u0010a\u001a\u00020\u0003H&J\u0010\u0010b\u001a\u00020\u00032\u0006\u0010\\\u001a\u00020cH&J\b\u0010d\u001a\u00020\u0003H&¨\u0006eÀ\u0006\u0003"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/journey/fragment/JourneyFragmentInput;", "", "displayPaywall", "", "source", "Lcom/lolaspeak/lolaspeak/services/analytics/mixpanel/model/Source;", "displayJourneyItems", "items", "", "Lcom/lolaspeak/lolaspeak/modules/journey/model/JourneyItem;", "displayNextSections", "Lcom/lolaspeak/lolaspeak/modules/journey/model/JourneyNextSectionItem;", "displayPronunciation", "packId", "", "unitId", "(ILjava/lang/Integer;)V", "displayEpisode", "episodeId", "nonPauseMode", "", "useReadAndSpeakMode", "improveEpisodesPronunciation", "(ILjava/lang/Integer;ZZZ)V", "displayEpisodeTips", "displayWatchVideo", "videoId", "displayChatPractice", "chatId", "chatDifficulty", "", "isFreeSpeaking", "displayWordsToLearn", "journeyItemId", "displayWordsPractice", "journeyWordsType", "displayLoaderState", "visible", "preloadPreviewImages", "imageUrls", "hideParentLoader", "displayJourneyFlowNotification", "type", "Lcom/lolaspeak/lolaspeak/modules/journey/model/JourneyItemType;", "displayStreakButton", "currentStreak", "streakActivated", "displayHeader", "isNewFlow", "displaySectionDataOld", "sectionNumber", "sectionName", "withHapticFeedback", "displaySmoothScrollToPosition", "index", "isUnitItem", "displayInstantScrollToPosition", "displayUnitCompleted", "unitNumber", "showSectionCompleted", "sectionImage", "sectionLessons", "displayAchievement", "achievement", "Lcom/lolaspeak/lolaspeak/modules/achievement/model/AchievementItem;", "displayFutureJourneyContentHint", "displayLockedJourneyContentHint", "displayCurrentPosition", "displayStreakDayCompleted", "streakProgress", "Lcom/lolaspeak/lolaspeak/networking/model/streak/StreakProgress;", "displayFiveStarRateModal", "journeyItemTypeSettingsMode", "Lcom/lolaspeak/lolaspeak/components/FiveStarRateModal$JourneyItemTypeSettingsMode;", "journeyItemType", "displayFeedbackModal", "dialogKind", "Lcom/lolaspeak/lolaspeak/modules/feedback/model/FeedbackDialogKind;", "courseId", "displayNewJourneyItemTextFeedback", "feedbackData", "Lcom/lolaspeak/lolaspeak/modules/journey/model/NewJourneyItemFeedback;", "notifyFirstLoadStarted", "notifyFirstLoadCompleted", "displayProfile", "scrollToStreak", "displayDailyWordsWidgetModal", "displayCurrentSectionName", "currentSectionName", "displaySectionsList", "displayJourneySettingsActivity", "displayLeaderboardButton", "data", "Lcom/lolaspeak/lolaspeak/modules/profile/model/LeaderboardButtonsData;", "xpDelta", "(Lcom/lolaspeak/lolaspeak/modules/profile/model/LeaderboardButtonsData;Ljava/lang/Integer;)V", "displayLeaderboard", "displayCompetitionStart", "displayLeaderboardResult", "Lcom/lolaspeak/lolaspeak/modules/leaderboardresult/model/LeaderboardResultData;", "displayGiftPurchaseScreen", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public interface JourneyFragmentInput {
    void displayAchievement(AchievementItem achievement);

    void displayChatPractice(int chatId, String chatDifficulty, boolean isFreeSpeaking);

    void displayCompetitionStart();

    void displayCurrentPosition();

    void displayCurrentSectionName(String currentSectionName);

    void displayDailyWordsWidgetModal();

    void displayEpisode(int episodeId, Integer unitId, boolean nonPauseMode, boolean useReadAndSpeakMode, boolean improveEpisodesPronunciation);

    void displayEpisodeTips(int episodeId, Integer unitId);

    void displayFeedbackModal(FeedbackDialogKind dialogKind, int episodeId, int courseId);

    void displayFiveStarRateModal(FiveStarRateModal.JourneyItemTypeSettingsMode journeyItemTypeSettingsMode, JourneyItemType journeyItemType);

    void displayFutureJourneyContentHint();

    void displayGiftPurchaseScreen();

    void displayHeader(boolean isNewFlow);

    void displayInstantScrollToPosition(int index, boolean isUnitItem);

    void displayJourneyFlowNotification(JourneyItemType type);

    void displayJourneyItems(List<JourneyItem> items);

    void displayJourneySettingsActivity();

    void displayLeaderboard();

    void displayLeaderboardButton(LeaderboardButtonsData data, Integer xpDelta);

    void displayLeaderboardResult(LeaderboardResultData data);

    void displayLoaderState(boolean visible);

    void displayLockedJourneyContentHint();

    void displayNewJourneyItemTextFeedback(NewJourneyItemFeedback feedbackData);

    void displayNextSections(List<JourneyNextSectionItem> items);

    void displayPaywall(Source source);

    void displayProfile(boolean scrollToStreak);

    void displayPronunciation(int packId, Integer unitId);

    void displaySectionDataOld(int sectionNumber, String sectionName, boolean withHapticFeedback);

    void displaySectionsList();

    void displaySmoothScrollToPosition(int index, boolean isUnitItem);

    void displayStreakButton(int currentStreak, boolean streakActivated);

    void displayStreakDayCompleted(StreakProgress streakProgress);

    void displayUnitCompleted(int unitNumber, boolean showSectionCompleted, int sectionNumber, String sectionName, String sectionImage, int sectionLessons);

    void displayWatchVideo(int videoId, Integer unitId);

    void displayWordsPractice(int journeyItemId, String journeyWordsType);

    void displayWordsToLearn(int journeyItemId);

    void hideParentLoader();

    void notifyFirstLoadCompleted();

    void notifyFirstLoadStarted();

    void preloadPreviewImages(List<String> imageUrls);
}
