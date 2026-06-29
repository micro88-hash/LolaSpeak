package com.lolaspeak.lolaspeak.modules.speak.presenter;

import com.lolaspeak.lolaspeak.modules.achievement.model.AchievementItem;
import com.lolaspeak.lolaspeak.modules.custompractice.model.AiContentDisplayData;
import com.lolaspeak.lolaspeak.modules.custompractice.model.AiTabLayoutItemType;
import com.lolaspeak.lolaspeak.modules.custompractice.model.SearchPromptItem;
import com.lolaspeak.lolaspeak.modules.leaderboardresult.model.LeaderboardResultData;
import com.lolaspeak.lolaspeak.modules.speak.model.SpeakListItem;
import com.lolaspeak.lolaspeak.modules.speak.model.SpeakPracticeType;
import com.lolaspeak.lolaspeak.networking.model.streak.StreakProgress;
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.model.Source;
import io.sentry.SentryReplayEvent;
import java.util.List;
import kotlin.Metadata;

/* compiled from: SpeakPresenterInput.kt */
@Metadata(d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\r\bf\u0018\u00002\u00020\u0001J\u0016\u0010\u0002\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H&J\u0010\u0010\u0007\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\tH&J\u0010\u0010\n\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00020\fH&J\u0018\u0010\r\u001a\u00020\u00032\u0006\u0010\u000e\u001a\u00020\t2\u0006\u0010\u000f\u001a\u00020\u0010H&J\u0010\u0010\u0011\u001a\u00020\u00032\u0006\u0010\u0012\u001a\u00020\u0013H&J\u0010\u0010\u0014\u001a\u00020\u00032\u0006\u0010\u0015\u001a\u00020\u0016H&J\b\u0010\u0017\u001a\u00020\u0003H&J\b\u0010\u0018\u001a\u00020\u0003H&J\b\u0010\u0019\u001a\u00020\u0003H&J\b\u0010\u001a\u001a\u00020\u0003H&J\u0010\u0010\u001b\u001a\u00020\u00032\u0006\u0010\u001c\u001a\u00020\u0010H&J\b\u0010\u001d\u001a\u00020\u0003H&J\u0016\u0010\u001e\u001a\u00020\u00032\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020 0\u0005H&J\u0016\u0010!\u001a\u00020\u00032\f\u0010\"\u001a\b\u0012\u0004\u0012\u00020#0\u0005H&J\u0016\u0010$\u001a\u00020\u00032\f\u0010\"\u001a\b\u0012\u0004\u0012\u00020#0\u0005H&J\u0016\u0010%\u001a\u00020\u00032\f\u0010\"\u001a\b\u0012\u0004\u0012\u00020#0\u0005H&J\u0016\u0010&\u001a\u00020\u00032\f\u0010\"\u001a\b\u0012\u0004\u0012\u00020#0\u0005H&J(\u0010'\u001a\u00020\u00032\u0006\u0010(\u001a\u00020\t2\u0006\u0010)\u001a\u00020\u00062\u0006\u0010*\u001a\u00020\u00102\u0006\u0010+\u001a\u00020\u0010H&J\u0010\u0010,\u001a\u00020\u00032\u0006\u0010-\u001a\u00020.H&J\u0018\u0010/\u001a\u00020\u00032\u0006\u00100\u001a\u0002012\u0006\u00102\u001a\u00020\u0010H&J\u0016\u00103\u001a\u00020\u00032\f\u0010\"\u001a\b\u0012\u0004\u0012\u0002040\u0005H&J\u0018\u00105\u001a\u00020\u00032\u0006\u0010\u001c\u001a\u00020\u00102\u0006\u00106\u001a\u00020\u0010H&J\u0010\u00107\u001a\u00020\u00032\u0006\u0010\u001c\u001a\u00020\u0010H&J\u0010\u00108\u001a\u00020\u00032\u0006\u0010\u001c\u001a\u00020\u0010H&J\u0010\u00109\u001a\u00020\u00032\u0006\u0010:\u001a\u00020\u0006H&J\b\u0010;\u001a\u00020\u0003H&J\b\u0010<\u001a\u00020\u0003H&J\b\u0010=\u001a\u00020\u0003H&J\u0010\u0010>\u001a\u00020\u00032\u0006\u0010?\u001a\u00020@H&J\u0010\u0010A\u001a\u00020\u00032\u0006\u0010B\u001a\u00020\tH&J\u0016\u0010C\u001a\u00020\u00032\f\u0010D\u001a\b\u0012\u0004\u0012\u00020\t0\u0005H&J\b\u0010E\u001a\u00020\u0003H&J\u0010\u0010F\u001a\u00020\u00032\u0006\u0010B\u001a\u00020\tH&J\u0010\u0010G\u001a\u00020\u00032\u0006\u0010B\u001a\u00020\tH&J\u001c\u0010H\u001a\u00020\u00032\b\b\u0002\u0010I\u001a\u00020\u00062\b\b\u0002\u0010J\u001a\u00020\tH&J\u0010\u0010K\u001a\u00020\u00032\u0006\u0010\u001c\u001a\u00020\u0010H&J\b\u0010L\u001a\u00020\u0003H&¨\u0006MÀ\u0006\u0003"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/speak/presenter/SpeakPresenterInput;", "", "preloadPreviewImages", "", "urls", "", "", "presentCourse", "id", "", "presentPaywall", "source", "Lcom/lolaspeak/lolaspeak/services/analytics/mixpanel/model/Source;", "presentPhrasePack", "packId", "isAiContent", "", "presentAchievement", "achievement", "Lcom/lolaspeak/lolaspeak/modules/achievement/model/AchievementItem;", "presentStreakDayCompleted", "streakProgress", "Lcom/lolaspeak/lolaspeak/networking/model/streak/StreakProgress;", "presentProfile", "presentCourseList", "presentPhrasePackList", "presentFreeSpeakingList", "presentLoaderState", "visible", "presentReadingChats", "presentSectionsOrder", "sectionPositions", "Lcom/lolaspeak/lolaspeak/modules/speak/model/SpeakPracticeType;", "presentFreeSpeakingItems", "items", "Lcom/lolaspeak/lolaspeak/modules/speak/model/SpeakListItem;", "presentReadingChatItems", "presentCourseItems", "presentPronunciationItems", "presentChatPractice", "chatId", "chatDifficulty", "isFreeSpeaking", "isUserGenerated", "presentLeaderboardResult", "data", "Lcom/lolaspeak/lolaspeak/modules/leaderboardresult/model/LeaderboardResultData;", "presentGeneratedAiContentData", "aiContent", "Lcom/lolaspeak/lolaspeak/modules/custompractice/model/AiContentDisplayData;", "available", "presentHeaderPromptItems", "Lcom/lolaspeak/lolaspeak/modules/custompractice/model/SearchPromptItem;", "presentGeneratedAiContentVisibility", "animate", "presentHeaderPromptsVisibility", "presentSkeletonVisibility", "presentHeaderSearchText", "text", "presentLanguagesForStudyBuddy", "presentStudyBuddy", "presentLimitExceededMessage", "presentAiContentTypeIcon", "aiTabLayoutItemType", "Lcom/lolaspeak/lolaspeak/modules/custompractice/model/AiTabLayoutItemType;", "presentWordsToLearn", "aiContentId", "presentWordsPractice", "selectedWords", "presentGenerateCustomPracticeTooltip", "presentGrammarExercise", "presentGrammarSpeaking", "presentSearchHistory", "searchText", "selectedTab", "presentSearchHistoryButton", "presentGiftPurchaseScreen", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public interface SpeakPresenterInput {
    void preloadPreviewImages(List<String> urls);

    void presentAchievement(AchievementItem achievement);

    void presentAiContentTypeIcon(AiTabLayoutItemType aiTabLayoutItemType);

    void presentChatPractice(int chatId, String chatDifficulty, boolean isFreeSpeaking, boolean isUserGenerated);

    void presentCourse(int id);

    void presentCourseItems(List<SpeakListItem> items);

    void presentCourseList();

    void presentFreeSpeakingItems(List<SpeakListItem> items);

    void presentFreeSpeakingList();

    void presentGenerateCustomPracticeTooltip();

    void presentGeneratedAiContentData(AiContentDisplayData aiContent, boolean available);

    void presentGeneratedAiContentVisibility(boolean visible, boolean animate);

    void presentGiftPurchaseScreen();

    void presentGrammarExercise(int aiContentId);

    void presentGrammarSpeaking(int aiContentId);

    void presentHeaderPromptItems(List<SearchPromptItem> items);

    void presentHeaderPromptsVisibility(boolean visible);

    void presentHeaderSearchText(String text);

    void presentLanguagesForStudyBuddy();

    void presentLeaderboardResult(LeaderboardResultData data);

    void presentLimitExceededMessage();

    void presentLoaderState(boolean visible);

    void presentPaywall(Source source);

    void presentPhrasePack(int packId, boolean isAiContent);

    void presentPhrasePackList();

    void presentProfile();

    void presentPronunciationItems(List<SpeakListItem> items);

    void presentReadingChatItems(List<SpeakListItem> items);

    void presentReadingChats();

    void presentSearchHistory(String searchText, int selectedTab);

    void presentSearchHistoryButton(boolean visible);

    void presentSectionsOrder(List<? extends SpeakPracticeType> sectionPositions);

    void presentSkeletonVisibility(boolean visible);

    void presentStreakDayCompleted(StreakProgress streakProgress);

    void presentStudyBuddy();

    void presentWordsPractice(List<Integer> selectedWords);

    void presentWordsToLearn(int aiContentId);

    /* compiled from: SpeakPresenterInput.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class DefaultImpls {
    }

    static /* synthetic */ void presentSearchHistory$default(SpeakPresenterInput speakPresenterInput, String str, int i, int i2, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: presentSearchHistory");
        }
        if ((i2 & 1) != 0) {
            str = "";
        }
        if ((i2 & 2) != 0) {
            i = -1;
        }
        speakPresenterInput.presentSearchHistory(str, i);
    }
}
