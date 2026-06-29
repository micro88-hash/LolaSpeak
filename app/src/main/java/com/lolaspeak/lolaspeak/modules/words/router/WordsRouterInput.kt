package com.lolaspeak.lolaspeak.modules.words.router;

import android.content.Intent;
import androidx.activity.result.ActivityResultLauncher;
import com.lolaspeak.lolaspeak.modules.achievement.model.AchievementItem;
import com.lolaspeak.lolaspeak.modules.leaderboardresult.model.LeaderboardResultData;
import com.lolaspeak.lolaspeak.modules.words.model.WordsCollectionKind;
import com.lolaspeak.lolaspeak.networking.model.streak.StreakProgress;
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.model.Source;
import java.util.List;
import kotlin.Metadata;

/* compiled from: WordsRouterInput.kt */
@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\u0018\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH&J\u0010\u0010\t\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u000bH&J\u0010\u0010\f\u001a\u00020\u00032\u0006\u0010\r\u001a\u00020\u000eH&J@\u0010\u000f\u001a\u00020\u00032\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0017\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u00152\u0006\u0010\u0019\u001a\u00020\u0013H&J\u001e\u0010\u001a\u001a\u00020\u00032\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001d0\u001c2\u0006\u0010\u001e\u001a\u00020\bH&J<\u0010\u001f\u001a\u00020\u00032\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001d0\u001c2\u0006\u0010\u0010\u001a\u00020\u00112\f\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00130!2\u0006\u0010\u0018\u001a\u00020\u00152\u0006\u0010\u0019\u001a\u00020\u0013H&J\b\u0010\"\u001a\u00020\u0003H&J\b\u0010#\u001a\u00020\u0003H&J\u001e\u0010$\u001a\u00020\u00032\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001d0\u001c2\u0006\u0010%\u001a\u00020\bH&J\b\u0010&\u001a\u00020\u0003H&J\b\u0010'\u001a\u00020\u0003H&J\b\u0010(\u001a\u00020\u0003H&J\u0010\u0010)\u001a\u00020\u00032\u0006\u0010*\u001a\u00020+H&J\b\u0010,\u001a\u00020\u0003H&¨\u0006-À\u0006\u0003"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/words/router/WordsRouterInput;", "", "openProfile", "", "openAchievement", "achievement", "Lcom/lolaspeak/lolaspeak/modules/achievement/model/AchievementItem;", "isNew", "", "openStreakDayCompleted", "streakProgress", "Lcom/lolaspeak/lolaspeak/networking/model/streak/StreakProgress;", "openPaywall", "source", "Lcom/lolaspeak/lolaspeak/services/analytics/mixpanel/model/Source;", "openWordsList", "wordsCollectionKind", "Lcom/lolaspeak/lolaspeak/modules/words/model/WordsCollectionKind;", "packId", "", "packTitle", "", "packCover", "packEmoji", "difficulty", "wordsCount", "openWordsToLearn", "launcher", "Landroidx/activity/result/ActivityResultLauncher;", "Landroid/content/Intent;", "useWordFromWidget", "openWordsPractice", "selectedWords", "", "openFiveStarRateModal", "openFirstWordsFeedbackModal", "openLanguageTest", "startPracticeAfter", "openDailyWordsWidgetModal", "openWordsCollectionList", "openWordsCollectionAdd", "openLeaderboardResult", "data", "Lcom/lolaspeak/lolaspeak/modules/leaderboardresult/model/LeaderboardResultData;", "openGiftPurchaseScreen", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public interface WordsRouterInput {
    void openAchievement(AchievementItem achievement, boolean isNew);

    void openDailyWordsWidgetModal();

    void openFirstWordsFeedbackModal();

    void openFiveStarRateModal();

    void openGiftPurchaseScreen();

    void openLanguageTest(ActivityResultLauncher<Intent> launcher, boolean startPracticeAfter);

    void openLeaderboardResult(LeaderboardResultData data);

    void openPaywall(Source source);

    void openProfile();

    void openStreakDayCompleted(StreakProgress streakProgress);

    void openWordsCollectionAdd();

    void openWordsCollectionList();

    void openWordsList(WordsCollectionKind wordsCollectionKind, int packId, String packTitle, String packCover, String packEmoji, String difficulty, int wordsCount);

    void openWordsPractice(ActivityResultLauncher<Intent> launcher, WordsCollectionKind wordsCollectionKind, List<Integer> selectedWords, String difficulty, int wordsCount);

    void openWordsToLearn(ActivityResultLauncher<Intent> launcher, boolean useWordFromWidget);
}
