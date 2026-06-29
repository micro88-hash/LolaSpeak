package com.lolaspeak.lolaspeak.modules.journey.presenter;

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

/* compiled from: JourneyPresenterInput.kt */
@Metadata(d1 = {"\u0000\u0082\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0016\u0010\u0006\u001a\u00020\u00032\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\bH&J\u0016\u0010\n\u001a\u00020\u00032\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u000b0\bH&J\u001f\u0010\f\u001a\u00020\u00032\u0006\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH&¢\u0006\u0002\u0010\u0010J7\u0010\u0011\u001a\u00020\u00032\u0006\u0010\u0012\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\u0014H&¢\u0006\u0002\u0010\u0017J\u001f\u0010\u0018\u001a\u00020\u00032\u0006\u0010\u0012\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH&¢\u0006\u0002\u0010\u0010J\u001f\u0010\u0019\u001a\u00020\u00032\u0006\u0010\u001a\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH&¢\u0006\u0002\u0010\u0010J \u0010\u001b\u001a\u00020\u00032\u0006\u0010\u001c\u001a\u00020\u000e2\u0006\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020\u0014H&J\u0010\u0010 \u001a\u00020\u00032\u0006\u0010!\u001a\u00020\u0014H&J\u0016\u0010\"\u001a\u00020\u00032\f\u0010#\u001a\b\u0012\u0004\u0012\u00020\u001e0\bH&J\b\u0010$\u001a\u00020\u0003H&J\u0010\u0010%\u001a\u00020\u00032\u0006\u0010&\u001a\u00020'H&J\u0018\u0010(\u001a\u00020\u00032\u0006\u0010)\u001a\u00020\u000e2\u0006\u0010*\u001a\u00020\u0014H&J\u0010\u0010+\u001a\u00020\u00032\u0006\u0010,\u001a\u00020\u0014H&J \u0010-\u001a\u00020\u00032\u0006\u0010.\u001a\u00020\u000e2\u0006\u0010/\u001a\u00020\u001e2\u0006\u00100\u001a\u00020\u0014H&J\u0018\u00101\u001a\u00020\u00032\u0006\u00102\u001a\u00020\u000e2\u0006\u00103\u001a\u00020\u0014H&J\u0018\u00104\u001a\u00020\u00032\u0006\u00102\u001a\u00020\u000e2\u0006\u00103\u001a\u00020\u0014H&J8\u00105\u001a\u00020\u00032\u0006\u00106\u001a\u00020\u000e2\u0006\u00107\u001a\u00020\u00142\u0006\u0010.\u001a\u00020\u000e2\u0006\u0010/\u001a\u00020\u001e2\u0006\u00108\u001a\u00020\u001e2\u0006\u00109\u001a\u00020\u000eH&J\u0010\u0010:\u001a\u00020\u00032\u0006\u0010;\u001a\u00020<H&J\b\u0010=\u001a\u00020\u0003H&J\b\u0010>\u001a\u00020\u0003H&J\b\u0010?\u001a\u00020\u0003H&J\u0010\u0010@\u001a\u00020\u00032\u0006\u0010A\u001a\u00020BH&J\u001a\u0010C\u001a\u00020\u00032\u0006\u0010D\u001a\u00020E2\b\u0010F\u001a\u0004\u0018\u00010'H&J \u0010G\u001a\u00020\u00032\u0006\u0010H\u001a\u00020I2\u0006\u0010\u0012\u001a\u00020\u000e2\u0006\u0010J\u001a\u00020\u000eH&J\u0010\u0010K\u001a\u00020\u00032\u0006\u0010L\u001a\u00020MH&J\b\u0010N\u001a\u00020\u0003H&J\b\u0010O\u001a\u00020\u0003H&J\u0010\u0010P\u001a\u00020\u00032\u0006\u0010Q\u001a\u00020\u0014H&J\u0010\u0010R\u001a\u00020\u00032\u0006\u0010S\u001a\u00020\u000eH&J\u0018\u0010T\u001a\u00020\u00032\u0006\u0010S\u001a\u00020\u000e2\u0006\u0010U\u001a\u00020\u001eH&J\b\u0010V\u001a\u00020\u0003H&J\u0010\u0010W\u001a\u00020\u00032\u0006\u0010X\u001a\u00020\u001eH&J\b\u0010Y\u001a\u00020\u0003H&J\b\u0010Z\u001a\u00020\u0003H&J\u001f\u0010[\u001a\u00020\u00032\u0006\u0010\\\u001a\u00020]2\b\u0010^\u001a\u0004\u0018\u00010\u000eH&¢\u0006\u0002\u0010_J\b\u0010`\u001a\u00020\u0003H&J\b\u0010a\u001a\u00020\u0003H&J\u0010\u0010b\u001a\u00020\u00032\u0006\u0010\\\u001a\u00020cH&J\b\u0010d\u001a\u00020\u0003H&¨\u0006eÀ\u0006\u0003"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/journey/presenter/JourneyPresenterInput;", "", "presentPaywall", "", "source", "Lcom/lolaspeak/lolaspeak/services/analytics/mixpanel/model/Source;", "presentJourneyItems", "items", "", "Lcom/lolaspeak/lolaspeak/modules/journey/model/JourneyItem;", "presentNextSections", "Lcom/lolaspeak/lolaspeak/modules/journey/model/JourneyNextSectionItem;", "presentPronunciation", "packId", "", "unitId", "(ILjava/lang/Integer;)V", "presentEpisode", "episodeId", "nonPauseMode", "", "useReadAndSpeakMode", "improveEpisodesPronunciation", "(ILjava/lang/Integer;ZZZ)V", "presentEpisodeTips", "presentWatchVideo", "videoId", "presentChatPractice", "chatId", "chatDifficulty", "", "isFreeSpeaking", "presentLoaderState", "visible", "preloadPreviewImages", "imageUrls", "hideParentLoader", "presentJourneyFlowNotification", "type", "Lcom/lolaspeak/lolaspeak/modules/journey/model/JourneyItemType;", "presentStreakButton", "currentStreak", "streakActivated", "presentHeader", "isNewFlow", "presentSectionDataOld", "sectionNumber", "sectionName", "withHapticFeedback", "presentSmoothScrollToPosition", "index", "isUnitItem", "presentInstantScrollToPosition", "presentUnitCompleted", "unitNumber", "showSectionCompleted", "sectionImage", "sectionLessons", "presentAchievement", "achievement", "Lcom/lolaspeak/lolaspeak/modules/achievement/model/AchievementItem;", "presentFutureJourneyContentHint", "presentLockedJourneyContentHint", "presentCurrentPosition", "presentStreakDayCompleted", "streakProgress", "Lcom/lolaspeak/lolaspeak/networking/model/streak/StreakProgress;", "presentFiveStarRateModal", "journeyItemTypeSettingsMode", "Lcom/lolaspeak/lolaspeak/components/FiveStarRateModal$JourneyItemTypeSettingsMode;", "journeyItemType", "presentFeedbackModal", "dialogKind", "Lcom/lolaspeak/lolaspeak/modules/feedback/model/FeedbackDialogKind;", "courseId", "presentNewJourneyItemTextFeedback", "feedbackData", "Lcom/lolaspeak/lolaspeak/modules/journey/model/NewJourneyItemFeedback;", "notifyFirstLoadStarted", "notifyFirstLoadCompleted", "presentProfile", "scrollToStreak", "presentWordsToLearn", "journeyItemId", "presentWordsPractice", "journeyWordsType", "presentDailyWordsWidgetModal", "presentCurrentSectionName", "currentSectionName", "presentSectionsList", "presentJourneySettingsActivity", "presentLeaderboardButton", "data", "Lcom/lolaspeak/lolaspeak/modules/profile/model/LeaderboardButtonsData;", "xpDelta", "(Lcom/lolaspeak/lolaspeak/modules/profile/model/LeaderboardButtonsData;Ljava/lang/Integer;)V", "presentLeaderboard", "presentCompetitionStart", "presentLeaderboardResult", "Lcom/lolaspeak/lolaspeak/modules/leaderboardresult/model/LeaderboardResultData;", "presentGiftPurchaseScreen", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public interface JourneyPresenterInput {
    void hideParentLoader();

    void notifyFirstLoadCompleted();

    void notifyFirstLoadStarted();

    void preloadPreviewImages(List<String> imageUrls);

    void presentAchievement(AchievementItem achievement);

    void presentChatPractice(int chatId, String chatDifficulty, boolean isFreeSpeaking);

    void presentCompetitionStart();

    void presentCurrentPosition();

    void presentCurrentSectionName(String currentSectionName);

    void presentDailyWordsWidgetModal();

    void presentEpisode(int episodeId, Integer unitId, boolean nonPauseMode, boolean useReadAndSpeakMode, boolean improveEpisodesPronunciation);

    void presentEpisodeTips(int episodeId, Integer unitId);

    void presentFeedbackModal(FeedbackDialogKind dialogKind, int episodeId, int courseId);

    void presentFiveStarRateModal(FiveStarRateModal.JourneyItemTypeSettingsMode journeyItemTypeSettingsMode, JourneyItemType journeyItemType);

    void presentFutureJourneyContentHint();

    void presentGiftPurchaseScreen();

    void presentHeader(boolean isNewFlow);

    void presentInstantScrollToPosition(int index, boolean isUnitItem);

    void presentJourneyFlowNotification(JourneyItemType type);

    void presentJourneyItems(List<JourneyItem> items);

    void presentJourneySettingsActivity();

    void presentLeaderboard();

    void presentLeaderboardButton(LeaderboardButtonsData data, Integer xpDelta);

    void presentLeaderboardResult(LeaderboardResultData data);

    void presentLoaderState(boolean visible);

    void presentLockedJourneyContentHint();

    void presentNewJourneyItemTextFeedback(NewJourneyItemFeedback feedbackData);

    void presentNextSections(List<JourneyNextSectionItem> items);

    void presentPaywall(Source source);

    void presentProfile(boolean scrollToStreak);

    void presentPronunciation(int packId, Integer unitId);

    void presentSectionDataOld(int sectionNumber, String sectionName, boolean withHapticFeedback);

    void presentSectionsList();

    void presentSmoothScrollToPosition(int index, boolean isUnitItem);

    void presentStreakButton(int currentStreak, boolean streakActivated);

    void presentStreakDayCompleted(StreakProgress streakProgress);

    void presentUnitCompleted(int unitNumber, boolean showSectionCompleted, int sectionNumber, String sectionName, String sectionImage, int sectionLessons);

    void presentWatchVideo(int videoId, Integer unitId);

    void presentWordsPractice(int journeyItemId, String journeyWordsType);

    void presentWordsToLearn(int journeyItemId);
}
