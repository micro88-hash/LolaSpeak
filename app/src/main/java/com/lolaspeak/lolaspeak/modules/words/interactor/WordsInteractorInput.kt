package com.lolaspeak.lolaspeak.modules.words.interactor;

import com.lolaspeak.lolaspeak.modules.achievement.model.AchievementItem;
import com.lolaspeak.lolaspeak.modules.words.model.WordsCountItem;
import com.lolaspeak.lolaspeak.modules.words.model.WordsPack;
import java.util.List;
import kotlin.Metadata;

/* compiled from: WordsInteractorInput.kt */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010 \n\u0002\u0010\b\n\u0002\b\u0010\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\u0010\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0006H&J\b\u0010\u0007\u001a\u00020\u0003H&J\u0010\u0010\b\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\nH&J\b\u0010\u000b\u001a\u00020\u0003H&J\b\u0010\f\u001a\u00020\u0003H&J\u0010\u0010\r\u001a\u00020\u00032\u0006\u0010\u000e\u001a\u00020\u000fH&J\u0010\u0010\u0010\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\u0011H&J\u0010\u0010\u0012\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\u0011H&J\b\u0010\u0013\u001a\u00020\u0003H&J\b\u0010\u0014\u001a\u00020\u0003H&J\b\u0010\u0015\u001a\u00020\u0003H&J\b\u0010\u0016\u001a\u00020\u0003H&J\b\u0010\u0017\u001a\u00020\u0003H&J\u001e\u0010\u0018\u001a\u00020\u00032\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u001b0\u001a2\u0006\u0010\u001c\u001a\u00020\u0006H&J\u0018\u0010\u001d\u001a\u00020\u00032\u000e\u0010\u001e\u001a\n\u0012\u0004\u0012\u00020\u001b\u0018\u00010\u001aH&J\b\u0010\u001f\u001a\u00020\u0003H&J\u0010\u0010 \u001a\u00020\u00032\u0006\u0010!\u001a\u00020\u001bH&J\b\u0010\"\u001a\u00020\u0003H&J\u0010\u0010#\u001a\u00020\u00032\u0006\u0010$\u001a\u00020\u0006H&J\b\u0010%\u001a\u00020\u0003H&J\u0010\u0010&\u001a\u00020\u00032\u0006\u0010!\u001a\u00020\u0006H&J\b\u0010'\u001a\u00020\u0003H&J\b\u0010(\u001a\u00020\u0003H&J\b\u0010)\u001a\u00020\u0003H&J\b\u0010*\u001a\u00020\u0003H&¨\u0006+À\u0006\u0003"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/words/interactor/WordsInteractorInput;", "", "onResume", "", "setCanShowWidgetPicker", "canShowWidgetPicker", "", "requestProfile", "openAchievement", "item", "Lcom/lolaspeak/lolaspeak/modules/achievement/model/AchievementItem;", "wordsTimerFinished", "requestWordsCountModal", "requestWordsCount", "selectedWordsCount", "Lcom/lolaspeak/lolaspeak/modules/words/model/WordsCountItem;", "requestWordsBuiltInPack", "Lcom/lolaspeak/lolaspeak/modules/words/model/WordsPack;", "requestWordsUserPack", "requestLearnedWordsList", "requestInProgressWordsList", "requestWordsToLearn", "requestWordsToLearnAfterTest", "requestAlreadyLearnedWordsPractice", "requestSelectedWordsPractice", "selectedWords", "", "", "launchedFromWidget", "requestFeedback", "words", "showFeedback", "sendFiveStarRateResult", "result", "sendFiveStarRateSkip", "requestVocabularyTest", "startPracticeAfter", "closeVocabularyTestInvitation", "trackDailyWordsWidgetModalResult", "requestWordsCollectionList", "requestWordsCollectionAdd", "requestPaywallFromBadge", "requestGiftPurchaseScreen", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public interface WordsInteractorInput {
    void closeVocabularyTestInvitation();

    void onResume();

    void openAchievement(AchievementItem item);

    void requestAlreadyLearnedWordsPractice();

    void requestFeedback(List<Integer> words);

    void requestGiftPurchaseScreen();

    void requestInProgressWordsList();

    void requestLearnedWordsList();

    void requestPaywallFromBadge();

    void requestProfile();

    void requestSelectedWordsPractice(List<Integer> selectedWords, boolean launchedFromWidget);

    void requestVocabularyTest(boolean startPracticeAfter);

    void requestWordsBuiltInPack(WordsPack item);

    void requestWordsCollectionAdd();

    void requestWordsCollectionList();

    void requestWordsCount(WordsCountItem selectedWordsCount);

    void requestWordsCountModal();

    void requestWordsToLearn();

    void requestWordsToLearnAfterTest();

    void requestWordsUserPack(WordsPack item);

    void sendFiveStarRateResult(int result);

    void sendFiveStarRateSkip();

    void setCanShowWidgetPicker(boolean canShowWidgetPicker);

    void showFeedback();

    void trackDailyWordsWidgetModalResult(boolean result);

    void wordsTimerFinished();
}
