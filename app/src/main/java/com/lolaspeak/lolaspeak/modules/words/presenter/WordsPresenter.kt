package com.lolaspeak.lolaspeak.modules.words.presenter;

import com.lolaspeak.lolaspeak.modules.achievement.model.AchievementItem;
import com.lolaspeak.lolaspeak.modules.leaderboardresult.model.LeaderboardResultData;
import com.lolaspeak.lolaspeak.modules.words.fragment.WordsFragmentInput;
import com.lolaspeak.lolaspeak.modules.words.model.WordsCategory;
import com.lolaspeak.lolaspeak.modules.words.model.WordsCollectionKind;
import com.lolaspeak.lolaspeak.modules.words.model.WordsCountItem;
import com.lolaspeak.lolaspeak.modules.words.model.WordsPack;
import com.lolaspeak.lolaspeak.networking.model.streak.StreakProgress;
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.model.Source;
import io.sentry.protocol.Request;
import java.lang.ref.WeakReference;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: WordsPresenter.kt */
@Metadata(d1 = {"\u0000\u0084\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0017\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0016J\b\u0010\u000b\u001a\u00020\bH\u0016J\u0018\u0010\f\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\nH\u0016J\u0010\u0010\u0010\u001a\u00020\b2\u0006\u0010\u0011\u001a\u00020\u0012H\u0016J\u0016\u0010\u0013\u001a\u00020\b2\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0015H\u0016J\u0018\u0010\u0016\u001a\u00020\b2\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u0018H\u0016J\u0018\u0010\u001a\u001a\u00020\b2\u0006\u0010\u001b\u001a\u00020\u00182\u0006\u0010\u001c\u001a\u00020\u0018H\u0016J\u0018\u0010\u001d\u001a\u00020\b2\u0006\u0010\u001e\u001a\u00020\n2\u0006\u0010\u001f\u001a\u00020 H\u0016J\u0016\u0010!\u001a\u00020\b2\f\u0010\"\u001a\b\u0012\u0004\u0012\u00020#0\u0015H\u0016J\u0010\u0010$\u001a\u00020\b2\u0006\u0010%\u001a\u00020&H\u0016J\u0016\u0010'\u001a\u00020\b2\f\u0010(\u001a\b\u0012\u0004\u0012\u00020)0\u0015H\u0016J\u0016\u0010*\u001a\u00020\b2\f\u0010+\u001a\b\u0012\u0004\u0012\u00020,0\u0015H\u0016J@\u0010-\u001a\u00020\b2\u0006\u0010.\u001a\u00020/2\u0006\u00100\u001a\u00020\u00182\u0006\u00101\u001a\u0002022\u0006\u00103\u001a\u0002022\u0006\u00104\u001a\u0002022\u0006\u00105\u001a\u0002022\u0006\u00106\u001a\u00020\u0018H\u0016J\u0010\u00107\u001a\u00020\b2\u0006\u00108\u001a\u00020\nH\u0016J.\u00109\u001a\u00020\b2\u0006\u0010.\u001a\u00020/2\f\u0010:\u001a\b\u0012\u0004\u0012\u00020\u00180\u00152\u0006\u00105\u001a\u0002022\u0006\u00106\u001a\u00020\u0018H\u0016J\b\u0010;\u001a\u00020\bH\u0016J\b\u0010<\u001a\u00020\bH\u0016J\u0010\u0010=\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0016J\u0010\u0010>\u001a\u00020\b2\u0006\u0010?\u001a\u00020\nH\u0016J\b\u0010@\u001a\u00020\bH\u0016J\b\u0010A\u001a\u00020\bH\u0016J\u000e\u0010B\u001a\u00020\bH\u0096@¢\u0006\u0002\u0010CJ\u000e\u0010D\u001a\u00020\bH\u0096@¢\u0006\u0002\u0010CJ\u000e\u0010E\u001a\u00020\bH\u0096@¢\u0006\u0002\u0010CJ\b\u0010F\u001a\u00020\bH\u0016J\b\u0010G\u001a\u00020\bH\u0016J\u0010\u0010H\u001a\u00020\b2\u0006\u0010I\u001a\u00020JH\u0016J\b\u0010K\u001a\u00020\bH\u0016R\u0014\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006L"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/words/presenter/WordsPresenter;", "Lcom/lolaspeak/lolaspeak/modules/words/presenter/WordsPresenterInput;", "fragment", "Ljava/lang/ref/WeakReference;", "Lcom/lolaspeak/lolaspeak/modules/words/fragment/WordsFragmentInput;", "<init>", "(Ljava/lang/ref/WeakReference;)V", "presentLoaderState", "", "visible", "", "presentProfile", "presentAchievement", "achievement", "Lcom/lolaspeak/lolaspeak/modules/achievement/model/AchievementItem;", "isNew", "presentStreakDayCompleted", "streakProgress", "Lcom/lolaspeak/lolaspeak/networking/model/streak/StreakProgress;", "presentAchievements", "achievements", "", "presentLearnedCount", "totalCompleted", "", "totalTodayCompleted", "presentInProgressCount", "totalInProgress", "totalTodayInProgress", "presentStartButton", "practiceAvailable", "expiresInMillis", "", "presentWordsCountModal", "wordsCountItems", "Lcom/lolaspeak/lolaspeak/modules/words/model/WordsCountItem;", "presentPaywall", "source", "Lcom/lolaspeak/lolaspeak/services/analytics/mixpanel/model/Source;", "presentUserPacks", "userPacks", "Lcom/lolaspeak/lolaspeak/modules/words/model/WordsPack;", "presentWordsCategories", "categories", "Lcom/lolaspeak/lolaspeak/modules/words/model/WordsCategory;", "presentWordsList", "wordsCollectionKind", "Lcom/lolaspeak/lolaspeak/modules/words/model/WordsCollectionKind;", "packId", "packTitle", "", "packCover", "packEmoji", "difficulty", "wordsCount", "presentWordsToLearn", "useWordFromWidget", "presentWordsPractice", "selectedWords", "presentFiveStarRateModal", "presentFirstWordsFeedbackModal", "presentVocabularyTestInvitation", "presentLanguageTest", "startPracticeAfter", "presentDailyWordsWidgetModal", "presentWordsAddedNotification", "presentStartButtonTooltip", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "presentInProgressTooltips", "presentLearnedTooltip", "presentWordsCollectionList", "presentWordsCollectionAdd", "presentLeaderboardResult", "data", "Lcom/lolaspeak/lolaspeak/modules/leaderboardresult/model/LeaderboardResultData;", "presentGiftPurchaseScreen", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class WordsPresenter implements WordsPresenterInput {
    private final WeakReference<WordsFragmentInput> fragment;

    public WordsPresenter(WeakReference<WordsFragmentInput> fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.fragment = fragment;
    }

    @Override // com.lolaspeak.lolaspeak.modules.words.presenter.WordsPresenterInput
    public void presentLoaderState(boolean visible) {
        WordsFragmentInput wordsFragmentInput = this.fragment.get();
        if (wordsFragmentInput != null) {
            wordsFragmentInput.displayLoaderState(visible);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.words.presenter.WordsPresenterInput
    public void presentProfile() {
        WordsFragmentInput wordsFragmentInput = this.fragment.get();
        if (wordsFragmentInput != null) {
            wordsFragmentInput.displayProfile();
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.words.presenter.WordsPresenterInput
    public void presentAchievement(AchievementItem achievement, boolean isNew) {
        Intrinsics.checkNotNullParameter(achievement, "achievement");
        WordsFragmentInput wordsFragmentInput = this.fragment.get();
        if (wordsFragmentInput != null) {
            wordsFragmentInput.displayAchievement(achievement, isNew);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.words.presenter.WordsPresenterInput
    public void presentStreakDayCompleted(StreakProgress streakProgress) {
        Intrinsics.checkNotNullParameter(streakProgress, "streakProgress");
        WordsFragmentInput wordsFragmentInput = this.fragment.get();
        if (wordsFragmentInput != null) {
            wordsFragmentInput.displayStreakDayCompleted(streakProgress);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.words.presenter.WordsPresenterInput
    public void presentAchievements(List<AchievementItem> achievements) {
        Intrinsics.checkNotNullParameter(achievements, "achievements");
        WordsFragmentInput wordsFragmentInput = this.fragment.get();
        if (wordsFragmentInput != null) {
            wordsFragmentInput.displayAchievements(achievements);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.words.presenter.WordsPresenterInput
    public void presentLearnedCount(int totalCompleted, int totalTodayCompleted) {
        WordsFragmentInput wordsFragmentInput = this.fragment.get();
        if (wordsFragmentInput != null) {
            wordsFragmentInput.displayLearnedCount(totalCompleted, totalTodayCompleted);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.words.presenter.WordsPresenterInput
    public void presentInProgressCount(int totalInProgress, int totalTodayInProgress) {
        WordsFragmentInput wordsFragmentInput = this.fragment.get();
        if (wordsFragmentInput != null) {
            wordsFragmentInput.displayInProgressCount(totalInProgress, totalTodayInProgress);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.words.presenter.WordsPresenterInput
    public void presentStartButton(boolean practiceAvailable, long expiresInMillis) {
        WordsFragmentInput wordsFragmentInput = this.fragment.get();
        if (wordsFragmentInput != null) {
            wordsFragmentInput.displayStartButton(practiceAvailable, expiresInMillis);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.words.presenter.WordsPresenterInput
    public void presentWordsCountModal(List<WordsCountItem> wordsCountItems) {
        Intrinsics.checkNotNullParameter(wordsCountItems, "wordsCountItems");
        WordsFragmentInput wordsFragmentInput = this.fragment.get();
        if (wordsFragmentInput != null) {
            wordsFragmentInput.displayWordsCountModal(wordsCountItems);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.words.presenter.WordsPresenterInput
    public void presentPaywall(Source source) {
        Intrinsics.checkNotNullParameter(source, "source");
        WordsFragmentInput wordsFragmentInput = this.fragment.get();
        if (wordsFragmentInput != null) {
            wordsFragmentInput.displayPaywall(source);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.words.presenter.WordsPresenterInput
    public void presentUserPacks(List<WordsPack> userPacks) {
        Intrinsics.checkNotNullParameter(userPacks, "userPacks");
        WordsFragmentInput wordsFragmentInput = this.fragment.get();
        if (wordsFragmentInput != null) {
            wordsFragmentInput.displayUserPacks(userPacks);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.words.presenter.WordsPresenterInput
    public void presentWordsCategories(List<WordsCategory> categories) {
        Intrinsics.checkNotNullParameter(categories, "categories");
        WordsFragmentInput wordsFragmentInput = this.fragment.get();
        if (wordsFragmentInput != null) {
            wordsFragmentInput.displayWordsCategories(categories);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.words.presenter.WordsPresenterInput
    public void presentWordsList(WordsCollectionKind wordsCollectionKind, int packId, String packTitle, String packCover, String packEmoji, String difficulty, int wordsCount) {
        Intrinsics.checkNotNullParameter(wordsCollectionKind, "wordsCollectionKind");
        Intrinsics.checkNotNullParameter(packTitle, "packTitle");
        Intrinsics.checkNotNullParameter(packCover, "packCover");
        Intrinsics.checkNotNullParameter(packEmoji, "packEmoji");
        Intrinsics.checkNotNullParameter(difficulty, "difficulty");
        WordsFragmentInput wordsFragmentInput = this.fragment.get();
        if (wordsFragmentInput != null) {
            wordsFragmentInput.displayWordsList(wordsCollectionKind, packId, packTitle, packCover, packEmoji, difficulty, wordsCount);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.words.presenter.WordsPresenterInput
    public void presentWordsToLearn(boolean useWordFromWidget) {
        WordsFragmentInput wordsFragmentInput = this.fragment.get();
        if (wordsFragmentInput != null) {
            wordsFragmentInput.displayWordsToLearn(useWordFromWidget);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.words.presenter.WordsPresenterInput
    public void presentWordsPractice(WordsCollectionKind wordsCollectionKind, List<Integer> selectedWords, String difficulty, int wordsCount) {
        Intrinsics.checkNotNullParameter(wordsCollectionKind, "wordsCollectionKind");
        Intrinsics.checkNotNullParameter(selectedWords, "selectedWords");
        Intrinsics.checkNotNullParameter(difficulty, "difficulty");
        WordsFragmentInput wordsFragmentInput = this.fragment.get();
        if (wordsFragmentInput != null) {
            wordsFragmentInput.displayWordsPractice(wordsCollectionKind, selectedWords, difficulty, wordsCount);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.words.presenter.WordsPresenterInput
    public void presentFiveStarRateModal() {
        WordsFragmentInput wordsFragmentInput = this.fragment.get();
        if (wordsFragmentInput != null) {
            wordsFragmentInput.displayFiveStarRateModal();
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.words.presenter.WordsPresenterInput
    public void presentFirstWordsFeedbackModal() {
        WordsFragmentInput wordsFragmentInput = this.fragment.get();
        if (wordsFragmentInput != null) {
            wordsFragmentInput.displayFirstWordsFeedbackModal();
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.words.presenter.WordsPresenterInput
    public void presentVocabularyTestInvitation(boolean visible) {
        WordsFragmentInput wordsFragmentInput = this.fragment.get();
        if (wordsFragmentInput != null) {
            wordsFragmentInput.displayVocabularyTestInvitation(visible);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.words.presenter.WordsPresenterInput
    public void presentLanguageTest(boolean startPracticeAfter) {
        WordsFragmentInput wordsFragmentInput = this.fragment.get();
        if (wordsFragmentInput != null) {
            wordsFragmentInput.displayLanguageTest(startPracticeAfter);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.words.presenter.WordsPresenterInput
    public void presentDailyWordsWidgetModal() {
        WordsFragmentInput wordsFragmentInput = this.fragment.get();
        if (wordsFragmentInput != null) {
            wordsFragmentInput.displayDailyWordsWidgetModal();
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.words.presenter.WordsPresenterInput
    public void presentWordsAddedNotification() {
        WordsFragmentInput wordsFragmentInput = this.fragment.get();
        if (wordsFragmentInput != null) {
            wordsFragmentInput.displayWordsAddedNotification();
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.words.presenter.WordsPresenterInput
    public Object presentStartButtonTooltip(Continuation<? super Unit> continuation) {
        WordsFragmentInput wordsFragmentInput = this.fragment.get();
        if (wordsFragmentInput == null) {
            return Unit.INSTANCE;
        }
        Object displayStartButtonTooltip = wordsFragmentInput.displayStartButtonTooltip(continuation);
        return displayStartButtonTooltip == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? displayStartButtonTooltip : Unit.INSTANCE;
    }

    @Override // com.lolaspeak.lolaspeak.modules.words.presenter.WordsPresenterInput
    public Object presentInProgressTooltips(Continuation<? super Unit> continuation) {
        WordsFragmentInput wordsFragmentInput = this.fragment.get();
        if (wordsFragmentInput == null) {
            return Unit.INSTANCE;
        }
        Object displayInProgressTooltips = wordsFragmentInput.displayInProgressTooltips(continuation);
        return displayInProgressTooltips == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? displayInProgressTooltips : Unit.INSTANCE;
    }

    @Override // com.lolaspeak.lolaspeak.modules.words.presenter.WordsPresenterInput
    public Object presentLearnedTooltip(Continuation<? super Unit> continuation) {
        WordsFragmentInput wordsFragmentInput = this.fragment.get();
        if (wordsFragmentInput == null) {
            return Unit.INSTANCE;
        }
        Object displayLearnedTooltip = wordsFragmentInput.displayLearnedTooltip(continuation);
        return displayLearnedTooltip == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? displayLearnedTooltip : Unit.INSTANCE;
    }

    @Override // com.lolaspeak.lolaspeak.modules.words.presenter.WordsPresenterInput
    public void presentWordsCollectionList() {
        WordsFragmentInput wordsFragmentInput = this.fragment.get();
        if (wordsFragmentInput != null) {
            wordsFragmentInput.displayWordsCollectionList();
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.words.presenter.WordsPresenterInput
    public void presentWordsCollectionAdd() {
        WordsFragmentInput wordsFragmentInput = this.fragment.get();
        if (wordsFragmentInput != null) {
            wordsFragmentInput.displayWordsCollectionAdd();
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.words.presenter.WordsPresenterInput
    public void presentLeaderboardResult(LeaderboardResultData data) {
        Intrinsics.checkNotNullParameter(data, "data");
        WordsFragmentInput wordsFragmentInput = this.fragment.get();
        if (wordsFragmentInput != null) {
            wordsFragmentInput.displayLeaderboardResult(data);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.words.presenter.WordsPresenterInput
    public void presentGiftPurchaseScreen() {
        WordsFragmentInput wordsFragmentInput = this.fragment.get();
        if (wordsFragmentInput != null) {
            wordsFragmentInput.displayGiftPurchaseScreen();
        }
    }
}
