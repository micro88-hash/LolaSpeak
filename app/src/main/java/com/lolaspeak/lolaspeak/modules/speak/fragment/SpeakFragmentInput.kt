package com.lolaspeak.lolaspeak.modules.speak.fragment;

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

/* compiled from: SpeakFragmentInput.kt */
@Metadata(d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\r\bf\u0018\u00002\u00020\u0001J\u0016\u0010\u0002\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H&J\u0010\u0010\u0007\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\tH&J\u0010\u0010\n\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00020\fH&J\u0010\u0010\r\u001a\u00020\u00032\u0006\u0010\u000e\u001a\u00020\u000fH&J\u0018\u0010\u0010\u001a\u00020\u00032\u0006\u0010\u0011\u001a\u00020\f2\u0006\u0010\u0012\u001a\u00020\tH&J\u0010\u0010\u0013\u001a\u00020\u00032\u0006\u0010\u0014\u001a\u00020\u0015H&J\u0010\u0010\u0016\u001a\u00020\u00032\u0006\u0010\u0017\u001a\u00020\u0018H&J\b\u0010\u0019\u001a\u00020\u0003H&J\b\u0010\u001a\u001a\u00020\u0003H&J\b\u0010\u001b\u001a\u00020\u0003H&J\b\u0010\u001c\u001a\u00020\u0003H&J\b\u0010\u001d\u001a\u00020\u0003H&J\u0016\u0010\u001e\u001a\u00020\u00032\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020 0\u0005H&J\u0016\u0010!\u001a\u00020\u00032\f\u0010\"\u001a\b\u0012\u0004\u0012\u00020#0\u0005H&J\u0016\u0010$\u001a\u00020\u00032\f\u0010\"\u001a\b\u0012\u0004\u0012\u00020#0\u0005H&J\u0016\u0010%\u001a\u00020\u00032\f\u0010\"\u001a\b\u0012\u0004\u0012\u00020#0\u0005H&J\u0016\u0010&\u001a\u00020\u00032\f\u0010\"\u001a\b\u0012\u0004\u0012\u00020#0\u0005H&J(\u0010'\u001a\u00020\u00032\u0006\u0010(\u001a\u00020\f2\u0006\u0010)\u001a\u00020\u00062\u0006\u0010*\u001a\u00020\t2\u0006\u0010+\u001a\u00020\tH&J\u0010\u0010,\u001a\u00020\u00032\u0006\u0010-\u001a\u00020.H&J\u0018\u0010/\u001a\u00020\u00032\u0006\u00100\u001a\u0002012\u0006\u00102\u001a\u00020\tH&J\u0016\u00103\u001a\u00020\u00032\f\u0010\"\u001a\b\u0012\u0004\u0012\u0002040\u0005H&J\u0018\u00105\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\t2\u0006\u00106\u001a\u00020\tH&J\u0010\u00107\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\tH&J\u0010\u00108\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\tH&J\u0010\u00109\u001a\u00020\u00032\u0006\u0010:\u001a\u00020\u0006H&J\b\u0010;\u001a\u00020\u0003H&J\b\u0010<\u001a\u00020\u0003H&J\b\u0010=\u001a\u00020\u0003H&J\u0010\u0010>\u001a\u00020\u00032\u0006\u0010?\u001a\u00020@H&J\u0010\u0010A\u001a\u00020\u00032\u0006\u0010B\u001a\u00020\fH&J\u0016\u0010C\u001a\u00020\u00032\f\u0010D\u001a\b\u0012\u0004\u0012\u00020\f0\u0005H&J\b\u0010E\u001a\u00020\u0003H&J\u0010\u0010F\u001a\u00020\u00032\u0006\u0010B\u001a\u00020\fH&J\u0010\u0010G\u001a\u00020\u00032\u0006\u0010B\u001a\u00020\fH&J\u001c\u0010H\u001a\u00020\u00032\b\b\u0002\u0010I\u001a\u00020\u00062\b\b\u0002\u0010J\u001a\u00020\fH&J\u0010\u0010K\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\tH&J\b\u0010L\u001a\u00020\u0003H&¨\u0006MÀ\u0006\u0003"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/speak/fragment/SpeakFragmentInput;", "", "preloadPreviewImages", "", "urls", "", "", "displayLoaderState", "visible", "", "displayCourse", "id", "", "displayPaywall", "source", "Lcom/lolaspeak/lolaspeak/services/analytics/mixpanel/model/Source;", "displayPhrasePack", "packId", "isAiContent", "displayAchievement", "achievement", "Lcom/lolaspeak/lolaspeak/modules/achievement/model/AchievementItem;", "displayStreakDayCompleted", "streakProgress", "Lcom/lolaspeak/lolaspeak/networking/model/streak/StreakProgress;", "displayProfile", "displayCourseList", "displayPhrasePackList", "displayFreeSpeakingList", "displayReadingChats", "displaySectionsOrder", "sectionPositions", "Lcom/lolaspeak/lolaspeak/modules/speak/model/SpeakPracticeType;", "displayFreeSpeakingItems", "items", "Lcom/lolaspeak/lolaspeak/modules/speak/model/SpeakListItem;", "displayReadingChatItems", "displayCourseItems", "displayPronunciationItems", "displayChatPractice", "chatId", "chatDifficulty", "isFreeSpeaking", "isUserGenerated", "displayLeaderboardResult", "data", "Lcom/lolaspeak/lolaspeak/modules/leaderboardresult/model/LeaderboardResultData;", "displayGeneratedAiContentData", "aiContent", "Lcom/lolaspeak/lolaspeak/modules/custompractice/model/AiContentDisplayData;", "available", "displayHeaderPromptItems", "Lcom/lolaspeak/lolaspeak/modules/custompractice/model/SearchPromptItem;", "displayGeneratedAiContentVisibility", "animate", "displayHeaderPromptsVisibility", "displaySkeletonVisibility", "displayHeaderSearchText", "text", "displayLanguagesForStudyBuddy", "displayStudyBuddy", "displayLimitExceededMessage", "displayAiContentTypeIcon", "aiTabLayoutItemType", "Lcom/lolaspeak/lolaspeak/modules/custompractice/model/AiTabLayoutItemType;", "displayWordsToLearn", "aiContentId", "displayWordsPractice", "selectedWords", "displayGenerateCustomPracticeTooltip", "displayGrammarExercise", "displayGrammarSpeaking", "displaySearchHistory", "searchText", "selectedTab", "displaySearchHistoryButton", "displayGiftPurchaseScreen", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public interface SpeakFragmentInput {
    void displayAchievement(AchievementItem achievement);

    void displayAiContentTypeIcon(AiTabLayoutItemType aiTabLayoutItemType);

    void displayChatPractice(int chatId, String chatDifficulty, boolean isFreeSpeaking, boolean isUserGenerated);

    void displayCourse(int id);

    void displayCourseItems(List<SpeakListItem> items);

    void displayCourseList();

    void displayFreeSpeakingItems(List<SpeakListItem> items);

    void displayFreeSpeakingList();

    void displayGenerateCustomPracticeTooltip();

    void displayGeneratedAiContentData(AiContentDisplayData aiContent, boolean available);

    void displayGeneratedAiContentVisibility(boolean visible, boolean animate);

    void displayGiftPurchaseScreen();

    void displayGrammarExercise(int aiContentId);

    void displayGrammarSpeaking(int aiContentId);

    void displayHeaderPromptItems(List<SearchPromptItem> items);

    void displayHeaderPromptsVisibility(boolean visible);

    void displayHeaderSearchText(String text);

    void displayLanguagesForStudyBuddy();

    void displayLeaderboardResult(LeaderboardResultData data);

    void displayLimitExceededMessage();

    void displayLoaderState(boolean visible);

    void displayPaywall(Source source);

    void displayPhrasePack(int packId, boolean isAiContent);

    void displayPhrasePackList();

    void displayProfile();

    void displayPronunciationItems(List<SpeakListItem> items);

    void displayReadingChatItems(List<SpeakListItem> items);

    void displayReadingChats();

    void displaySearchHistory(String searchText, int selectedTab);

    void displaySearchHistoryButton(boolean visible);

    void displaySectionsOrder(List<? extends SpeakPracticeType> sectionPositions);

    void displaySkeletonVisibility(boolean visible);

    void displayStreakDayCompleted(StreakProgress streakProgress);

    void displayStudyBuddy();

    void displayWordsPractice(List<Integer> selectedWords);

    void displayWordsToLearn(int aiContentId);

    void preloadPreviewImages(List<String> urls);

    /* compiled from: SpeakFragmentInput.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class DefaultImpls {
    }

    static /* synthetic */ void displaySearchHistory$default(SpeakFragmentInput speakFragmentInput, String str, int i, int i2, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: displaySearchHistory");
        }
        if ((i2 & 1) != 0) {
            str = "";
        }
        if ((i2 & 2) != 0) {
            i = -1;
        }
        speakFragmentInput.displaySearchHistory(str, i);
    }
}
