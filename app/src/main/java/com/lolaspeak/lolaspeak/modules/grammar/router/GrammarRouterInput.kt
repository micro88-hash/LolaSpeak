package com.lolaspeak.lolaspeak.modules.grammar.router;

import android.content.Intent;
import androidx.activity.result.ActivityResultLauncher;
import com.lolaspeak.lolaspeak.modules.achievement.model.AchievementItem;
import com.lolaspeak.lolaspeak.modules.leaderboardresult.model.LeaderboardResultData;
import com.lolaspeak.lolaspeak.networking.model.streak.StreakProgress;
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.model.GrammarExerciseSource;
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.model.Source;
import kotlin.Metadata;

/* compiled from: GrammarRouterInput.kt */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\bH&J\u0010\u0010\t\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u000bH&J\b\u0010\f\u001a\u00020\u0003H&J\u0010\u0010\r\u001a\u00020\u00032\u0006\u0010\u000e\u001a\u00020\u000fH&J.\u0010\u0010\u001a\u00020\u00032\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00130\u00122\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0017\u001a\u00020\u0018H&J&\u0010\u0019\u001a\u00020\u00032\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00130\u00122\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0015H&J&\u0010\u001a\u001a\u00020\u00032\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00130\u00122\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0015H&J\b\u0010\u001b\u001a\u00020\u0003H&J\b\u0010\u001c\u001a\u00020\u0003H&¨\u0006\u001dÀ\u0006\u0003"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/grammar/router/GrammarRouterInput;", "", "openStreakDayCompleted", "", "streakProgress", "Lcom/lolaspeak/lolaspeak/networking/model/streak/StreakProgress;", "openAchievement", "achievementItem", "Lcom/lolaspeak/lolaspeak/modules/achievement/model/AchievementItem;", "openLeaderboardResult", "leaderboardResult", "Lcom/lolaspeak/lolaspeak/modules/leaderboardresult/model/LeaderboardResultData;", "openProfile", "openPaywall", "source", "Lcom/lolaspeak/lolaspeak/services/analytics/mixpanel/model/Source;", "openGrammarTheory", "launcher", "Landroidx/activity/result/ActivityResultLauncher;", "Landroid/content/Intent;", "id", "", "programId", "exerciseSource", "Lcom/lolaspeak/lolaspeak/services/analytics/mixpanel/model/GrammarExerciseSource;", "openGrammarTopic", "openGrammarSpeaking", "openFeedbackModal", "openGiftPurchaseScreen", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public interface GrammarRouterInput {
    void openAchievement(AchievementItem achievementItem);

    void openFeedbackModal();

    void openGiftPurchaseScreen();

    void openGrammarSpeaking(ActivityResultLauncher<Intent> launcher, int id, int programId);

    void openGrammarTheory(ActivityResultLauncher<Intent> launcher, int id, int programId, GrammarExerciseSource exerciseSource);

    void openGrammarTopic(ActivityResultLauncher<Intent> launcher, int id, int programId);

    void openLeaderboardResult(LeaderboardResultData leaderboardResult);

    void openPaywall(Source source);

    void openProfile();

    void openStreakDayCompleted(StreakProgress streakProgress);
}
