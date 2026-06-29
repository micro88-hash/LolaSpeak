package com.lolaspeak.lolaspeak.modules.speak.router;

import android.content.Intent;
import androidx.activity.result.ActivityResultLauncher;
import com.lolaspeak.lolaspeak.modules.achievement.model.AchievementItem;
import com.lolaspeak.lolaspeak.modules.leaderboardresult.model.LeaderboardResultData;
import com.lolaspeak.lolaspeak.networking.model.streak.StreakProgress;
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.model.Source;
import java.util.List;
import kotlin.Metadata;

/* compiled from: SpeakRouterInput.kt */
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\b\u0007\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\bH&J\u0018\u0010\t\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\fH&J\u0010\u0010\r\u001a\u00020\u00032\u0006\u0010\u000e\u001a\u00020\u000fH&J\u0010\u0010\u0010\u001a\u00020\u00032\u0006\u0010\u0011\u001a\u00020\u0012H&J\b\u0010\u0013\u001a\u00020\u0003H&J\b\u0010\u0014\u001a\u00020\u0003H&J\b\u0010\u0015\u001a\u00020\u0003H&J\b\u0010\u0016\u001a\u00020\u0003H&J\b\u0010\u0017\u001a\u00020\u0003H&J(\u0010\u0018\u001a\u00020\u00032\u0006\u0010\u0019\u001a\u00020\u00052\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\f2\u0006\u0010\u001d\u001a\u00020\fH&J\u0010\u0010\u001e\u001a\u00020\u00032\u0006\u0010\u001f\u001a\u00020 H&J\u0016\u0010!\u001a\u00020\u00032\f\u0010\"\u001a\b\u0012\u0004\u0012\u00020$0#H&J\b\u0010%\u001a\u00020\u0003H&J\u001e\u0010&\u001a\u00020\u00032\f\u0010\"\u001a\b\u0012\u0004\u0012\u00020$0#2\u0006\u0010'\u001a\u00020\u0005H&J\u0016\u0010(\u001a\u00020\u00032\f\u0010)\u001a\b\u0012\u0004\u0012\u00020\u00050*H&J\u001e\u0010+\u001a\u00020\u00032\f\u0010\"\u001a\b\u0012\u0004\u0012\u00020$0#2\u0006\u0010'\u001a\u00020\u0005H&J\u0010\u0010,\u001a\u00020\u00032\u0006\u0010'\u001a\u00020\u0005H&J\u001c\u0010-\u001a\u00020\u00032\b\b\u0002\u0010.\u001a\u00020\u001b2\b\b\u0002\u0010/\u001a\u00020\u0005H&J\b\u00100\u001a\u00020\u0003H&¨\u00061À\u0006\u0003"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/speak/router/SpeakRouterInput;", "", "openCourse", "", "id", "", "openPaywall", "source", "Lcom/lolaspeak/lolaspeak/services/analytics/mixpanel/model/Source;", "openPhrasePack", "packId", "isAiContent", "", "openAchievement", "achievement", "Lcom/lolaspeak/lolaspeak/modules/achievement/model/AchievementItem;", "openStreakDayCompleted", "streakProgress", "Lcom/lolaspeak/lolaspeak/networking/model/streak/StreakProgress;", "openProfile", "openCourseList", "openPhrasePackList", "openFreeSpeakingList", "openReadingChats", "openChatPractice", "chatId", "chatDifficulty", "", "isFreeSpeaking", "isUserGenerated", "openLeaderboardResult", "data", "Lcom/lolaspeak/lolaspeak/modules/leaderboardresult/model/LeaderboardResultData;", "openLanguagesScreen", "launcher", "Landroidx/activity/result/ActivityResultLauncher;", "Landroid/content/Intent;", "openStudyBuddy", "openWordsToLearn", "aiContentId", "openWordsPractice", "selectedWords", "", "openGrammarExercise", "openGrammarSpeaking", "openSearchHistory", "searchText", "selectedTab", "openGiftPurchaseScreen", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public interface SpeakRouterInput {
    void openAchievement(AchievementItem achievement);

    void openChatPractice(int chatId, String chatDifficulty, boolean isFreeSpeaking, boolean isUserGenerated);

    void openCourse(int id);

    void openCourseList();

    void openFreeSpeakingList();

    void openGiftPurchaseScreen();

    void openGrammarExercise(ActivityResultLauncher<Intent> launcher, int aiContentId);

    void openGrammarSpeaking(int aiContentId);

    void openLanguagesScreen(ActivityResultLauncher<Intent> launcher);

    void openLeaderboardResult(LeaderboardResultData data);

    void openPaywall(Source source);

    void openPhrasePack(int packId, boolean isAiContent);

    void openPhrasePackList();

    void openProfile();

    void openReadingChats();

    void openSearchHistory(String searchText, int selectedTab);

    void openStreakDayCompleted(StreakProgress streakProgress);

    void openStudyBuddy();

    void openWordsPractice(List<Integer> selectedWords);

    void openWordsToLearn(ActivityResultLauncher<Intent> launcher, int aiContentId);

    /* compiled from: SpeakRouterInput.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class DefaultImpls {
    }

    static /* synthetic */ void openSearchHistory$default(SpeakRouterInput speakRouterInput, String str, int i, int i2, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: openSearchHistory");
        }
        if ((i2 & 1) != 0) {
            str = "";
        }
        if ((i2 & 2) != 0) {
            i = -1;
        }
        speakRouterInput.openSearchHistory(str, i);
    }
}
