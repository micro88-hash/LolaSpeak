package com.lolaspeak.lolaspeak.modules.grammar.fragment;

import com.lolaspeak.lolaspeak.modules.achievement.model.AchievementItem;
import com.lolaspeak.lolaspeak.modules.grammar.model.GrammarHeaderState;
import com.lolaspeak.lolaspeak.modules.grammar.model.GrammarLevel;
import com.lolaspeak.lolaspeak.modules.grammar.model.GrammarSearchItem;
import com.lolaspeak.lolaspeak.modules.grammar.model.GrammarTopic;
import com.lolaspeak.lolaspeak.modules.leaderboardresult.model.LeaderboardResultData;
import com.lolaspeak.lolaspeak.networking.model.streak.StreakProgress;
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.model.GrammarExerciseSource;
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.model.Source;
import java.util.List;
import kotlin.Metadata;

/* compiled from: GrammarFragmentInput.kt */
@Metadata(d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\t\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\bH&J\u0010\u0010\t\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u000bH&J\u0010\u0010\f\u001a\u00020\u00032\u0006\u0010\r\u001a\u00020\u000eH&J\b\u0010\u000f\u001a\u00020\u0003H&J\u0010\u0010\u0010\u001a\u00020\u00032\u0006\u0010\u0011\u001a\u00020\u0012H&J\u001e\u0010\u0013\u001a\u00020\u00032\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00160\u00152\u0006\u0010\u0017\u001a\u00020\u0018H&J\u0010\u0010\u0019\u001a\u00020\u00032\u0006\u0010\u001a\u001a\u00020\u0016H&J&\u0010\u001b\u001a\u00020\u00032\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001d0\u00152\u0006\u0010\u001e\u001a\u00020\u00182\u0006\u0010\u001f\u001a\u00020\u0018H&J\u0018\u0010 \u001a\u00020\u00032\u0006\u0010!\u001a\u00020\"2\u0006\u0010#\u001a\u00020\"H&J\b\u0010$\u001a\u00020\u0003H&J\b\u0010%\u001a\u00020\u0003H&J\u0016\u0010&\u001a\u00020\u00032\f\u0010'\u001a\b\u0012\u0004\u0012\u00020(0\u0015H&J\u0010\u0010)\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J \u0010*\u001a\u00020\u00032\u0006\u0010+\u001a\u00020\u00182\u0006\u0010,\u001a\u00020\u00182\u0006\u0010-\u001a\u00020.H&J\u0018\u0010/\u001a\u00020\u00032\u0006\u0010+\u001a\u00020\u00182\u0006\u0010,\u001a\u00020\u0018H&J\u0018\u00100\u001a\u00020\u00032\u0006\u0010+\u001a\u00020\u00182\u0006\u0010,\u001a\u00020\u0018H&J\b\u00101\u001a\u00020\u0003H&J\b\u00102\u001a\u00020\u0003H&J\u0010\u00103\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0010\u00104\u001a\u00020\u00032\u0006\u00105\u001a\u00020\u001dH&J\b\u00106\u001a\u00020\u0003H&¨\u00067À\u0006\u0003"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/grammar/fragment/GrammarFragmentInput;", "", "displayLoaderState", "", "visible", "", "displayStreakDayCompleted", "streakProgress", "Lcom/lolaspeak/lolaspeak/networking/model/streak/StreakProgress;", "displayAchievement", "achievementItem", "Lcom/lolaspeak/lolaspeak/modules/achievement/model/AchievementItem;", "displayLeaderboardResult", "leaderboardResult", "Lcom/lolaspeak/lolaspeak/modules/leaderboardresult/model/LeaderboardResultData;", "displayProfile", "displayPaywall", "source", "Lcom/lolaspeak/lolaspeak/services/analytics/mixpanel/model/Source;", "displayGrammarLevels", "levels", "", "Lcom/lolaspeak/lolaspeak/modules/grammar/model/GrammarLevel;", "currentLevelIndex", "", "displayLevelData", "level", "displayLevelTopics", "topics", "Lcom/lolaspeak/lolaspeak/modules/grammar/model/GrammarTopic;", "expandedTopicIndex", "currentExerciseIndex", "displayHeaderState", "oldState", "Lcom/lolaspeak/lolaspeak/modules/grammar/model/GrammarHeaderState;", "newState", "displaySearchOpen", "displaySearchClose", "displaySearchResult", "searchItems", "Lcom/lolaspeak/lolaspeak/modules/grammar/model/GrammarSearchItem;", "displayNoResultState", "displayGrammarTheory", "id", "programId", "exerciseSource", "Lcom/lolaspeak/lolaspeak/services/analytics/mixpanel/model/GrammarExerciseSource;", "displayGrammarTopic", "displayGrammarSpeaking", "displayFeedbackModal", "displayFirstLoadTooltip", "displayCurrentTopicBannerVisibility", "displayCurrentTopicBannerData", "topic", "displayGiftPurchaseScreen", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public interface GrammarFragmentInput {
    void displayAchievement(AchievementItem achievementItem);

    void displayCurrentTopicBannerData(GrammarTopic topic);

    void displayCurrentTopicBannerVisibility(boolean visible);

    void displayFeedbackModal();

    void displayFirstLoadTooltip();

    void displayGiftPurchaseScreen();

    void displayGrammarLevels(List<GrammarLevel> levels, int currentLevelIndex);

    void displayGrammarSpeaking(int id, int programId);

    void displayGrammarTheory(int id, int programId, GrammarExerciseSource exerciseSource);

    void displayGrammarTopic(int id, int programId);

    void displayHeaderState(GrammarHeaderState oldState, GrammarHeaderState newState);

    void displayLeaderboardResult(LeaderboardResultData leaderboardResult);

    void displayLevelData(GrammarLevel level);

    void displayLevelTopics(List<GrammarTopic> topics, int expandedTopicIndex, int currentExerciseIndex);

    void displayLoaderState(boolean visible);

    void displayNoResultState(boolean visible);

    void displayPaywall(Source source);

    void displayProfile();

    void displaySearchClose();

    void displaySearchOpen();

    void displaySearchResult(List<GrammarSearchItem> searchItems);

    void displayStreakDayCompleted(StreakProgress streakProgress);
}
