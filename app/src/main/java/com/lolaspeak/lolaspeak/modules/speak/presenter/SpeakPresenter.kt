package com.lolaspeak.lolaspeak.modules.speak.presenter;

import com.lolaspeak.lolaspeak.modules.achievement.model.AchievementItem;
import com.lolaspeak.lolaspeak.modules.custompractice.model.AiContentDisplayData;
import com.lolaspeak.lolaspeak.modules.custompractice.model.AiTabLayoutItemType;
import com.lolaspeak.lolaspeak.modules.custompractice.model.SearchPromptItem;
import com.lolaspeak.lolaspeak.modules.leaderboardresult.model.LeaderboardResultData;
import com.lolaspeak.lolaspeak.modules.speak.fragment.SpeakFragmentInput;
import com.lolaspeak.lolaspeak.modules.speak.model.SpeakListItem;
import com.lolaspeak.lolaspeak.modules.speak.model.SpeakPracticeType;
import com.lolaspeak.lolaspeak.networking.model.streak.StreakProgress;
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.model.Source;
import io.sentry.SentryReplayEvent;
import io.sentry.protocol.Request;
import java.lang.ref.WeakReference;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: SpeakPresenter.kt */
@Metadata(d1 = {"\u0000\u0080\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\r\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0016\u0010\u0007\u001a\u00020\b2\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\nH\u0016J\u0010\u0010\f\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\u000eH\u0016J\u0010\u0010\u000f\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\u0011H\u0016J\u0010\u0010\u0012\u001a\u00020\b2\u0006\u0010\u0013\u001a\u00020\u0014H\u0016J\u0018\u0010\u0015\u001a\u00020\b2\u0006\u0010\u0016\u001a\u00020\u00112\u0006\u0010\u0017\u001a\u00020\u000eH\u0016J\u0010\u0010\u0018\u001a\u00020\b2\u0006\u0010\u0019\u001a\u00020\u001aH\u0016J\u0010\u0010\u001b\u001a\u00020\b2\u0006\u0010\u001c\u001a\u00020\u001dH\u0016J\b\u0010\u001e\u001a\u00020\bH\u0016J\b\u0010\u001f\u001a\u00020\bH\u0016J\b\u0010 \u001a\u00020\bH\u0016J\b\u0010!\u001a\u00020\bH\u0016J\b\u0010\"\u001a\u00020\bH\u0016J\u0016\u0010#\u001a\u00020\b2\f\u0010$\u001a\b\u0012\u0004\u0012\u00020%0\nH\u0016J\u0016\u0010&\u001a\u00020\b2\f\u0010'\u001a\b\u0012\u0004\u0012\u00020(0\nH\u0016J\u0016\u0010)\u001a\u00020\b2\f\u0010'\u001a\b\u0012\u0004\u0012\u00020(0\nH\u0016J\u0016\u0010*\u001a\u00020\b2\f\u0010'\u001a\b\u0012\u0004\u0012\u00020(0\nH\u0016J\u0016\u0010+\u001a\u00020\b2\f\u0010'\u001a\b\u0012\u0004\u0012\u00020(0\nH\u0016J(\u0010,\u001a\u00020\b2\u0006\u0010-\u001a\u00020\u00112\u0006\u0010.\u001a\u00020\u000b2\u0006\u0010/\u001a\u00020\u000e2\u0006\u00100\u001a\u00020\u000eH\u0016J\u0010\u00101\u001a\u00020\b2\u0006\u00102\u001a\u000203H\u0016J\u0018\u00104\u001a\u00020\b2\u0006\u00105\u001a\u0002062\u0006\u00107\u001a\u00020\u000eH\u0016J\u0016\u00108\u001a\u00020\b2\f\u0010'\u001a\b\u0012\u0004\u0012\u0002090\nH\u0016J\u0018\u0010:\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010;\u001a\u00020\u000eH\u0016J\u0010\u0010<\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\u000eH\u0016J\u0010\u0010=\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\u000eH\u0016J\u0010\u0010>\u001a\u00020\b2\u0006\u0010?\u001a\u00020\u000bH\u0016J\b\u0010@\u001a\u00020\bH\u0016J\b\u0010A\u001a\u00020\bH\u0016J\b\u0010B\u001a\u00020\bH\u0016J\u0010\u0010C\u001a\u00020\b2\u0006\u0010D\u001a\u00020EH\u0016J\u0010\u0010F\u001a\u00020\b2\u0006\u0010G\u001a\u00020\u0011H\u0016J\u0016\u0010H\u001a\u00020\b2\f\u0010I\u001a\b\u0012\u0004\u0012\u00020\u00110\nH\u0016J\b\u0010J\u001a\u00020\bH\u0016J\u0010\u0010K\u001a\u00020\b2\u0006\u0010G\u001a\u00020\u0011H\u0016J\u0010\u0010L\u001a\u00020\b2\u0006\u0010G\u001a\u00020\u0011H\u0016J\u0018\u0010M\u001a\u00020\b2\u0006\u0010N\u001a\u00020\u000b2\u0006\u0010O\u001a\u00020\u0011H\u0016J\u0010\u0010P\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\u000eH\u0016J\b\u0010Q\u001a\u00020\bH\u0016R\u0014\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006R"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/speak/presenter/SpeakPresenter;", "Lcom/lolaspeak/lolaspeak/modules/speak/presenter/SpeakPresenterInput;", "fragment", "Ljava/lang/ref/WeakReference;", "Lcom/lolaspeak/lolaspeak/modules/speak/fragment/SpeakFragmentInput;", "<init>", "(Ljava/lang/ref/WeakReference;)V", "preloadPreviewImages", "", "urls", "", "", "presentLoaderState", "visible", "", "presentCourse", "id", "", "presentPaywall", "source", "Lcom/lolaspeak/lolaspeak/services/analytics/mixpanel/model/Source;", "presentPhrasePack", "packId", "isAiContent", "presentAchievement", "achievement", "Lcom/lolaspeak/lolaspeak/modules/achievement/model/AchievementItem;", "presentStreakDayCompleted", "streakProgress", "Lcom/lolaspeak/lolaspeak/networking/model/streak/StreakProgress;", "presentProfile", "presentCourseList", "presentPhrasePackList", "presentFreeSpeakingList", "presentReadingChats", "presentSectionsOrder", "sectionPositions", "Lcom/lolaspeak/lolaspeak/modules/speak/model/SpeakPracticeType;", "presentFreeSpeakingItems", "items", "Lcom/lolaspeak/lolaspeak/modules/speak/model/SpeakListItem;", "presentReadingChatItems", "presentCourseItems", "presentPronunciationItems", "presentChatPractice", "chatId", "chatDifficulty", "isFreeSpeaking", "isUserGenerated", "presentLeaderboardResult", "data", "Lcom/lolaspeak/lolaspeak/modules/leaderboardresult/model/LeaderboardResultData;", "presentGeneratedAiContentData", "aiContent", "Lcom/lolaspeak/lolaspeak/modules/custompractice/model/AiContentDisplayData;", "available", "presentHeaderPromptItems", "Lcom/lolaspeak/lolaspeak/modules/custompractice/model/SearchPromptItem;", "presentGeneratedAiContentVisibility", "animate", "presentHeaderPromptsVisibility", "presentSkeletonVisibility", "presentHeaderSearchText", "text", "presentLanguagesForStudyBuddy", "presentStudyBuddy", "presentLimitExceededMessage", "presentAiContentTypeIcon", "aiTabLayoutItemType", "Lcom/lolaspeak/lolaspeak/modules/custompractice/model/AiTabLayoutItemType;", "presentWordsToLearn", "aiContentId", "presentWordsPractice", "selectedWords", "presentGenerateCustomPracticeTooltip", "presentGrammarExercise", "presentGrammarSpeaking", "presentSearchHistory", "searchText", "selectedTab", "presentSearchHistoryButton", "presentGiftPurchaseScreen", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class SpeakPresenter implements SpeakPresenterInput {
    private final WeakReference<SpeakFragmentInput> fragment;

    public SpeakPresenter(WeakReference<SpeakFragmentInput> fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.fragment = fragment;
    }

    @Override // com.lolaspeak.lolaspeak.modules.speak.presenter.SpeakPresenterInput
    public void preloadPreviewImages(List<String> urls) {
        Intrinsics.checkNotNullParameter(urls, "urls");
        SpeakFragmentInput speakFragmentInput = this.fragment.get();
        if (speakFragmentInput != null) {
            speakFragmentInput.preloadPreviewImages(urls);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.speak.presenter.SpeakPresenterInput
    public void presentLoaderState(boolean visible) {
        SpeakFragmentInput speakFragmentInput = this.fragment.get();
        if (speakFragmentInput != null) {
            speakFragmentInput.displayLoaderState(visible);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.speak.presenter.SpeakPresenterInput
    public void presentCourse(int id) {
        SpeakFragmentInput speakFragmentInput = this.fragment.get();
        if (speakFragmentInput != null) {
            speakFragmentInput.displayCourse(id);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.speak.presenter.SpeakPresenterInput
    public void presentPaywall(Source source) {
        Intrinsics.checkNotNullParameter(source, "source");
        SpeakFragmentInput speakFragmentInput = this.fragment.get();
        if (speakFragmentInput != null) {
            speakFragmentInput.displayPaywall(source);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.speak.presenter.SpeakPresenterInput
    public void presentPhrasePack(int packId, boolean isAiContent) {
        SpeakFragmentInput speakFragmentInput = this.fragment.get();
        if (speakFragmentInput != null) {
            speakFragmentInput.displayPhrasePack(packId, isAiContent);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.speak.presenter.SpeakPresenterInput
    public void presentAchievement(AchievementItem achievement) {
        Intrinsics.checkNotNullParameter(achievement, "achievement");
        SpeakFragmentInput speakFragmentInput = this.fragment.get();
        if (speakFragmentInput != null) {
            speakFragmentInput.displayAchievement(achievement);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.speak.presenter.SpeakPresenterInput
    public void presentStreakDayCompleted(StreakProgress streakProgress) {
        Intrinsics.checkNotNullParameter(streakProgress, "streakProgress");
        SpeakFragmentInput speakFragmentInput = this.fragment.get();
        if (speakFragmentInput != null) {
            speakFragmentInput.displayStreakDayCompleted(streakProgress);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.speak.presenter.SpeakPresenterInput
    public void presentProfile() {
        SpeakFragmentInput speakFragmentInput = this.fragment.get();
        if (speakFragmentInput != null) {
            speakFragmentInput.displayProfile();
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.speak.presenter.SpeakPresenterInput
    public void presentCourseList() {
        SpeakFragmentInput speakFragmentInput = this.fragment.get();
        if (speakFragmentInput != null) {
            speakFragmentInput.displayCourseList();
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.speak.presenter.SpeakPresenterInput
    public void presentPhrasePackList() {
        SpeakFragmentInput speakFragmentInput = this.fragment.get();
        if (speakFragmentInput != null) {
            speakFragmentInput.displayPhrasePackList();
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.speak.presenter.SpeakPresenterInput
    public void presentFreeSpeakingList() {
        SpeakFragmentInput speakFragmentInput = this.fragment.get();
        if (speakFragmentInput != null) {
            speakFragmentInput.displayFreeSpeakingList();
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.speak.presenter.SpeakPresenterInput
    public void presentReadingChats() {
        SpeakFragmentInput speakFragmentInput = this.fragment.get();
        if (speakFragmentInput != null) {
            speakFragmentInput.displayReadingChats();
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.speak.presenter.SpeakPresenterInput
    public void presentSectionsOrder(List<? extends SpeakPracticeType> sectionPositions) {
        Intrinsics.checkNotNullParameter(sectionPositions, "sectionPositions");
        SpeakFragmentInput speakFragmentInput = this.fragment.get();
        if (speakFragmentInput != null) {
            speakFragmentInput.displaySectionsOrder(sectionPositions);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.speak.presenter.SpeakPresenterInput
    public void presentFreeSpeakingItems(List<SpeakListItem> items) {
        Intrinsics.checkNotNullParameter(items, "items");
        SpeakFragmentInput speakFragmentInput = this.fragment.get();
        if (speakFragmentInput != null) {
            speakFragmentInput.displayFreeSpeakingItems(items);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.speak.presenter.SpeakPresenterInput
    public void presentReadingChatItems(List<SpeakListItem> items) {
        Intrinsics.checkNotNullParameter(items, "items");
        SpeakFragmentInput speakFragmentInput = this.fragment.get();
        if (speakFragmentInput != null) {
            speakFragmentInput.displayReadingChatItems(items);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.speak.presenter.SpeakPresenterInput
    public void presentCourseItems(List<SpeakListItem> items) {
        Intrinsics.checkNotNullParameter(items, "items");
        SpeakFragmentInput speakFragmentInput = this.fragment.get();
        if (speakFragmentInput != null) {
            speakFragmentInput.displayCourseItems(items);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.speak.presenter.SpeakPresenterInput
    public void presentPronunciationItems(List<SpeakListItem> items) {
        Intrinsics.checkNotNullParameter(items, "items");
        SpeakFragmentInput speakFragmentInput = this.fragment.get();
        if (speakFragmentInput != null) {
            speakFragmentInput.displayPronunciationItems(items);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.speak.presenter.SpeakPresenterInput
    public void presentChatPractice(int chatId, String chatDifficulty, boolean isFreeSpeaking, boolean isUserGenerated) {
        Intrinsics.checkNotNullParameter(chatDifficulty, "chatDifficulty");
        SpeakFragmentInput speakFragmentInput = this.fragment.get();
        if (speakFragmentInput != null) {
            speakFragmentInput.displayChatPractice(chatId, chatDifficulty, isFreeSpeaking, isUserGenerated);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.speak.presenter.SpeakPresenterInput
    public void presentLeaderboardResult(LeaderboardResultData data) {
        Intrinsics.checkNotNullParameter(data, "data");
        SpeakFragmentInput speakFragmentInput = this.fragment.get();
        if (speakFragmentInput != null) {
            speakFragmentInput.displayLeaderboardResult(data);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.speak.presenter.SpeakPresenterInput
    public void presentGeneratedAiContentData(AiContentDisplayData aiContent, boolean available) {
        Intrinsics.checkNotNullParameter(aiContent, "aiContent");
        SpeakFragmentInput speakFragmentInput = this.fragment.get();
        if (speakFragmentInput != null) {
            speakFragmentInput.displayGeneratedAiContentData(aiContent, available);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.speak.presenter.SpeakPresenterInput
    public void presentHeaderPromptItems(List<SearchPromptItem> items) {
        Intrinsics.checkNotNullParameter(items, "items");
        SpeakFragmentInput speakFragmentInput = this.fragment.get();
        if (speakFragmentInput != null) {
            speakFragmentInput.displayHeaderPromptItems(items);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.speak.presenter.SpeakPresenterInput
    public void presentGeneratedAiContentVisibility(boolean visible, boolean animate) {
        SpeakFragmentInput speakFragmentInput = this.fragment.get();
        if (speakFragmentInput != null) {
            speakFragmentInput.displayGeneratedAiContentVisibility(visible, animate);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.speak.presenter.SpeakPresenterInput
    public void presentHeaderPromptsVisibility(boolean visible) {
        SpeakFragmentInput speakFragmentInput = this.fragment.get();
        if (speakFragmentInput != null) {
            speakFragmentInput.displayHeaderPromptsVisibility(visible);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.speak.presenter.SpeakPresenterInput
    public void presentSkeletonVisibility(boolean visible) {
        SpeakFragmentInput speakFragmentInput = this.fragment.get();
        if (speakFragmentInput != null) {
            speakFragmentInput.displaySkeletonVisibility(visible);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.speak.presenter.SpeakPresenterInput
    public void presentHeaderSearchText(String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        SpeakFragmentInput speakFragmentInput = this.fragment.get();
        if (speakFragmentInput != null) {
            speakFragmentInput.displayHeaderSearchText(text);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.speak.presenter.SpeakPresenterInput
    public void presentLanguagesForStudyBuddy() {
        SpeakFragmentInput speakFragmentInput = this.fragment.get();
        if (speakFragmentInput != null) {
            speakFragmentInput.displayLanguagesForStudyBuddy();
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.speak.presenter.SpeakPresenterInput
    public void presentStudyBuddy() {
        SpeakFragmentInput speakFragmentInput = this.fragment.get();
        if (speakFragmentInput != null) {
            speakFragmentInput.displayStudyBuddy();
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.speak.presenter.SpeakPresenterInput
    public void presentLimitExceededMessage() {
        SpeakFragmentInput speakFragmentInput = this.fragment.get();
        if (speakFragmentInput != null) {
            speakFragmentInput.displayLimitExceededMessage();
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.speak.presenter.SpeakPresenterInput
    public void presentAiContentTypeIcon(AiTabLayoutItemType aiTabLayoutItemType) {
        Intrinsics.checkNotNullParameter(aiTabLayoutItemType, "aiTabLayoutItemType");
        SpeakFragmentInput speakFragmentInput = this.fragment.get();
        if (speakFragmentInput != null) {
            speakFragmentInput.displayAiContentTypeIcon(aiTabLayoutItemType);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.speak.presenter.SpeakPresenterInput
    public void presentWordsToLearn(int aiContentId) {
        SpeakFragmentInput speakFragmentInput = this.fragment.get();
        if (speakFragmentInput != null) {
            speakFragmentInput.displayWordsToLearn(aiContentId);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.speak.presenter.SpeakPresenterInput
    public void presentWordsPractice(List<Integer> selectedWords) {
        Intrinsics.checkNotNullParameter(selectedWords, "selectedWords");
        SpeakFragmentInput speakFragmentInput = this.fragment.get();
        if (speakFragmentInput != null) {
            speakFragmentInput.displayWordsPractice(selectedWords);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.speak.presenter.SpeakPresenterInput
    public void presentGenerateCustomPracticeTooltip() {
        SpeakFragmentInput speakFragmentInput = this.fragment.get();
        if (speakFragmentInput != null) {
            speakFragmentInput.displayGenerateCustomPracticeTooltip();
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.speak.presenter.SpeakPresenterInput
    public void presentGrammarExercise(int aiContentId) {
        SpeakFragmentInput speakFragmentInput = this.fragment.get();
        if (speakFragmentInput != null) {
            speakFragmentInput.displayGrammarExercise(aiContentId);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.speak.presenter.SpeakPresenterInput
    public void presentGrammarSpeaking(int aiContentId) {
        SpeakFragmentInput speakFragmentInput = this.fragment.get();
        if (speakFragmentInput != null) {
            speakFragmentInput.displayGrammarSpeaking(aiContentId);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.speak.presenter.SpeakPresenterInput
    public void presentSearchHistory(String searchText, int selectedTab) {
        Intrinsics.checkNotNullParameter(searchText, "searchText");
        SpeakFragmentInput speakFragmentInput = this.fragment.get();
        if (speakFragmentInput != null) {
            speakFragmentInput.displaySearchHistory(searchText, selectedTab);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.speak.presenter.SpeakPresenterInput
    public void presentSearchHistoryButton(boolean visible) {
        SpeakFragmentInput speakFragmentInput = this.fragment.get();
        if (speakFragmentInput != null) {
            speakFragmentInput.displaySearchHistoryButton(visible);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.speak.presenter.SpeakPresenterInput
    public void presentGiftPurchaseScreen() {
        SpeakFragmentInput speakFragmentInput = this.fragment.get();
        if (speakFragmentInput != null) {
            speakFragmentInput.displayGiftPurchaseScreen();
        }
    }
}
