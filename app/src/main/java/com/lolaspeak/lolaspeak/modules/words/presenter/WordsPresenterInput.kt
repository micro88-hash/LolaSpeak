package com.lolaspeak.lolaspeak.modules.words.presenter;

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

/* compiled from: WordsPresenterInput.kt */
@Metadata(d1 = {"\u0000x\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0017\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\b\u0010\u0006\u001a\u00020\u0003H&J\u0018\u0010\u0007\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u0005H&J\u0010\u0010\u000b\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\rH&J\u0016\u0010\u000e\u001a\u00020\u00032\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\t0\u0010H&J\u0018\u0010\u0011\u001a\u00020\u00032\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0013H&J\u0018\u0010\u0015\u001a\u00020\u00032\u0006\u0010\u0016\u001a\u00020\u00132\u0006\u0010\u0017\u001a\u00020\u0013H&J\u0018\u0010\u0018\u001a\u00020\u00032\u0006\u0010\u0019\u001a\u00020\u00052\u0006\u0010\u001a\u001a\u00020\u001bH&J\u0016\u0010\u001c\u001a\u00020\u00032\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001e0\u0010H&J\u0010\u0010\u001f\u001a\u00020\u00032\u0006\u0010 \u001a\u00020!H&J\u0016\u0010\"\u001a\u00020\u00032\f\u0010#\u001a\b\u0012\u0004\u0012\u00020$0\u0010H&J\u0016\u0010%\u001a\u00020\u00032\f\u0010&\u001a\b\u0012\u0004\u0012\u00020'0\u0010H&J@\u0010(\u001a\u00020\u00032\u0006\u0010)\u001a\u00020*2\u0006\u0010+\u001a\u00020\u00132\u0006\u0010,\u001a\u00020-2\u0006\u0010.\u001a\u00020-2\u0006\u0010/\u001a\u00020-2\u0006\u00100\u001a\u00020-2\u0006\u00101\u001a\u00020\u0013H&J\u0010\u00102\u001a\u00020\u00032\u0006\u00103\u001a\u00020\u0005H&J.\u00104\u001a\u00020\u00032\u0006\u0010)\u001a\u00020*2\f\u00105\u001a\b\u0012\u0004\u0012\u00020\u00130\u00102\u0006\u00100\u001a\u00020-2\u0006\u00101\u001a\u00020\u0013H&J\b\u00106\u001a\u00020\u0003H&J\b\u00107\u001a\u00020\u0003H&J\u0010\u00108\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0010\u00109\u001a\u00020\u00032\u0006\u0010:\u001a\u00020\u0005H&J\b\u0010;\u001a\u00020\u0003H&J\b\u0010<\u001a\u00020\u0003H&J\u000e\u0010=\u001a\u00020\u0003H¦@¢\u0006\u0002\u0010>J\u000e\u0010?\u001a\u00020\u0003H¦@¢\u0006\u0002\u0010>J\u000e\u0010@\u001a\u00020\u0003H¦@¢\u0006\u0002\u0010>J\b\u0010A\u001a\u00020\u0003H&J\b\u0010B\u001a\u00020\u0003H&J\u0010\u0010C\u001a\u00020\u00032\u0006\u0010D\u001a\u00020EH&J\b\u0010F\u001a\u00020\u0003H&¨\u0006GÀ\u0006\u0003"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/words/presenter/WordsPresenterInput;", "", "presentLoaderState", "", "visible", "", "presentProfile", "presentAchievement", "achievement", "Lcom/lolaspeak/lolaspeak/modules/achievement/model/AchievementItem;", "isNew", "presentStreakDayCompleted", "streakProgress", "Lcom/lolaspeak/lolaspeak/networking/model/streak/StreakProgress;", "presentAchievements", "achievements", "", "presentLearnedCount", "totalCompleted", "", "totalTodayCompleted", "presentInProgressCount", "totalInProgress", "totalTodayInProgress", "presentStartButton", "practiceAvailable", "expiresInMillis", "", "presentWordsCountModal", "wordsCountItems", "Lcom/lolaspeak/lolaspeak/modules/words/model/WordsCountItem;", "presentPaywall", "source", "Lcom/lolaspeak/lolaspeak/services/analytics/mixpanel/model/Source;", "presentUserPacks", "userPacks", "Lcom/lolaspeak/lolaspeak/modules/words/model/WordsPack;", "presentWordsCategories", "categories", "Lcom/lolaspeak/lolaspeak/modules/words/model/WordsCategory;", "presentWordsList", "wordsCollectionKind", "Lcom/lolaspeak/lolaspeak/modules/words/model/WordsCollectionKind;", "packId", "packTitle", "", "packCover", "packEmoji", "difficulty", "wordsCount", "presentWordsToLearn", "useWordFromWidget", "presentWordsPractice", "selectedWords", "presentFiveStarRateModal", "presentFirstWordsFeedbackModal", "presentVocabularyTestInvitation", "presentLanguageTest", "startPracticeAfter", "presentDailyWordsWidgetModal", "presentWordsAddedNotification", "presentStartButtonTooltip", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "presentInProgressTooltips", "presentLearnedTooltip", "presentWordsCollectionList", "presentWordsCollectionAdd", "presentLeaderboardResult", "data", "Lcom/lolaspeak/lolaspeak/modules/leaderboardresult/model/LeaderboardResultData;", "presentGiftPurchaseScreen", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public interface WordsPresenterInput {
    void presentAchievement(AchievementItem achievement, boolean isNew);

    void presentAchievements(List<AchievementItem> achievements);

    void presentDailyWordsWidgetModal();

    void presentFirstWordsFeedbackModal();

    void presentFiveStarRateModal();

    void presentGiftPurchaseScreen();

    void presentInProgressCount(int totalInProgress, int totalTodayInProgress);

    Object presentInProgressTooltips(Continuation<? super Unit> continuation);

    void presentLanguageTest(boolean startPracticeAfter);

    void presentLeaderboardResult(LeaderboardResultData data);

    void presentLearnedCount(int totalCompleted, int totalTodayCompleted);

    Object presentLearnedTooltip(Continuation<? super Unit> continuation);

    void presentLoaderState(boolean visible);

    void presentPaywall(Source source);

    void presentProfile();

    void presentStartButton(boolean practiceAvailable, long expiresInMillis);

    Object presentStartButtonTooltip(Continuation<? super Unit> continuation);

    void presentStreakDayCompleted(StreakProgress streakProgress);

    void presentUserPacks(List<WordsPack> userPacks);

    void presentVocabularyTestInvitation(boolean visible);

    void presentWordsAddedNotification();

    void presentWordsCategories(List<WordsCategory> categories);

    void presentWordsCollectionAdd();

    void presentWordsCollectionList();

    void presentWordsCountModal(List<WordsCountItem> wordsCountItems);

    void presentWordsList(WordsCollectionKind wordsCollectionKind, int packId, String packTitle, String packCover, String packEmoji, String difficulty, int wordsCount);

    void presentWordsPractice(WordsCollectionKind wordsCollectionKind, List<Integer> selectedWords, String difficulty, int wordsCount);

    void presentWordsToLearn(boolean useWordFromWidget);
}
