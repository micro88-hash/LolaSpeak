package com.lolaspeak.lolaspeak.modules.words.fragment;

import com.lolaspeak.lolaspeak.modules.achievement.model.AchievementItem;
import com.lolaspeak.lolaspeak.modules.leaderboardresult.model.LeaderboardResultData;
import com.lolaspeak.lolaspeak.modules.words.model.WordsCategory;
import com.lolaspeak.lolaspeak.modules.words.model.WordsCollectionKind;
import com.lolaspeak.lolaspeak.modules.words.model.WordsCountItem;
import com.lolaspeak.lolaspeak.modules.words.model.WordsPack;
import com.lolaspeak.lolaspeak.networking.model.streak.StreakProgress;
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.model.Source;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* compiled from: WordsFragmentInput.kt */
@Metadata(d1 = {"\u0000x\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0017\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\b\u0010\u0006\u001a\u00020\u0003H&J\u0018\u0010\u0007\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u0005H&J\u0010\u0010\u000b\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\rH&J\u0016\u0010\u000e\u001a\u00020\u00032\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\t0\u0010H&J\u0018\u0010\u0011\u001a\u00020\u00032\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0013H&J\u0018\u0010\u0015\u001a\u00020\u00032\u0006\u0010\u0016\u001a\u00020\u00132\u0006\u0010\u0017\u001a\u00020\u0013H&J\u0018\u0010\u0018\u001a\u00020\u00032\u0006\u0010\u0019\u001a\u00020\u00052\u0006\u0010\u001a\u001a\u00020\u001bH&J\u0016\u0010\u001c\u001a\u00020\u00032\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001e0\u0010H&J\u0010\u0010\u001f\u001a\u00020\u00032\u0006\u0010 \u001a\u00020!H&J\u0016\u0010\"\u001a\u00020\u00032\f\u0010#\u001a\b\u0012\u0004\u0012\u00020$0\u0010H&J\u0016\u0010%\u001a\u00020\u00032\f\u0010&\u001a\b\u0012\u0004\u0012\u00020'0\u0010H&J@\u0010(\u001a\u00020\u00032\u0006\u0010)\u001a\u00020*2\u0006\u0010+\u001a\u00020\u00132\u0006\u0010,\u001a\u00020-2\u0006\u0010.\u001a\u00020-2\u0006\u0010/\u001a\u00020-2\u0006\u00100\u001a\u00020-2\u0006\u00101\u001a\u00020\u0013H&J\u0010\u00102\u001a\u00020\u00032\u0006\u00103\u001a\u00020\u0005H&J.\u00104\u001a\u00020\u00032\u0006\u0010)\u001a\u00020*2\f\u00105\u001a\b\u0012\u0004\u0012\u00020\u00130\u00102\u0006\u00100\u001a\u00020-2\u0006\u00101\u001a\u00020\u0013H&J\b\u00106\u001a\u00020\u0003H&J\b\u00107\u001a\u00020\u0003H&J\u0010\u00108\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0010\u00109\u001a\u00020\u00032\u0006\u0010:\u001a\u00020\u0005H&J\b\u0010;\u001a\u00020\u0003H&J\b\u0010<\u001a\u00020\u0003H&J\u000e\u0010=\u001a\u00020\u0003H¦@¢\u0006\u0002\u0010>J\u000e\u0010?\u001a\u00020\u0003H¦@¢\u0006\u0002\u0010>J\u000e\u0010@\u001a\u00020\u0003H¦@¢\u0006\u0002\u0010>J\b\u0010A\u001a\u00020\u0003H&J\b\u0010B\u001a\u00020\u0003H&J\u0010\u0010C\u001a\u00020\u00032\u0006\u0010D\u001a\u00020EH&J\b\u0010F\u001a\u00020\u0003H&¨\u0006GÀ\u0006\u0003"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/words/fragment/WordsFragmentInput;", "", "displayLoaderState", "", "visible", "", "displayProfile", "displayAchievement", "achievement", "Lcom/lolaspeak/lolaspeak/modules/achievement/model/AchievementItem;", "isNew", "displayStreakDayCompleted", "streakProgress", "Lcom/lolaspeak/lolaspeak/networking/model/streak/StreakProgress;", "displayAchievements", "achievements", "", "displayLearnedCount", "totalCompleted", "", "totalTodayCompleted", "displayInProgressCount", "totalInProgress", "totalTodayInProgress", "displayStartButton", "practiceAvailable", "expiresInMillis", "", "displayWordsCountModal", "wordsCountItems", "Lcom/lolaspeak/lolaspeak/modules/words/model/WordsCountItem;", "displayPaywall", "source", "Lcom/lolaspeak/lolaspeak/services/analytics/mixpanel/model/Source;", "displayUserPacks", "userPacks", "Lcom/lolaspeak/lolaspeak/modules/words/model/WordsPack;", "displayWordsCategories", "categories", "Lcom/lolaspeak/lolaspeak/modules/words/model/WordsCategory;", "displayWordsList", "wordsCollectionKind", "Lcom/lolaspeak/lolaspeak/modules/words/model/WordsCollectionKind;", "packId", "packTitle", "", "packCover", "packEmoji", "difficulty", "wordsCount", "displayWordsToLearn", "useWordFromWidget", "displayWordsPractice", "selectedWords", "displayFiveStarRateModal", "displayFirstWordsFeedbackModal", "displayVocabularyTestInvitation", "displayLanguageTest", "startPracticeAfter", "displayDailyWordsWidgetModal", "displayWordsAddedNotification", "displayStartButtonTooltip", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "displayInProgressTooltips", "displayLearnedTooltip", "displayWordsCollectionList", "displayWordsCollectionAdd", "displayLeaderboardResult", "data", "Lcom/lolaspeak/lolaspeak/modules/leaderboardresult/model/LeaderboardResultData;", "displayGiftPurchaseScreen", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public interface WordsFragmentInput {
    void displayAchievement(AchievementItem achievement, boolean isNew);

    void displayAchievements(List<AchievementItem> achievements);

    void displayDailyWordsWidgetModal();

    void displayFirstWordsFeedbackModal();

    void displayFiveStarRateModal();

    void displayGiftPurchaseScreen();

    void displayInProgressCount(int totalInProgress, int totalTodayInProgress);

    Object displayInProgressTooltips(Continuation<? super Unit> continuation);

    void displayLanguageTest(boolean startPracticeAfter);

    void displayLeaderboardResult(LeaderboardResultData data);

    void displayLearnedCount(int totalCompleted, int totalTodayCompleted);

    Object displayLearnedTooltip(Continuation<? super Unit> continuation);

    void displayLoaderState(boolean visible);

    void displayPaywall(Source source);

    void displayProfile();

    void displayStartButton(boolean practiceAvailable, long expiresInMillis);

    Object displayStartButtonTooltip(Continuation<? super Unit> continuation);

    void displayStreakDayCompleted(StreakProgress streakProgress);

    void displayUserPacks(List<WordsPack> userPacks);

    void displayVocabularyTestInvitation(boolean visible);

    void displayWordsAddedNotification();

    void displayWordsCategories(List<WordsCategory> categories);

    void displayWordsCollectionAdd();

    void displayWordsCollectionList();

    void displayWordsCountModal(List<WordsCountItem> wordsCountItems);

    void displayWordsList(WordsCollectionKind wordsCollectionKind, int packId, String packTitle, String packCover, String packEmoji, String difficulty, int wordsCount);

    void displayWordsPractice(WordsCollectionKind wordsCollectionKind, List<Integer> selectedWords, String difficulty, int wordsCount);

    void displayWordsToLearn(boolean useWordFromWidget);
}
