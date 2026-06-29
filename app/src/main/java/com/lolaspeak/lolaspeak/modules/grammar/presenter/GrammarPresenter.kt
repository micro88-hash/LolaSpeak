package com.lolaspeak.lolaspeak.modules.grammar.presenter;

import com.lolaspeak.lolaspeak.modules.achievement.model.AchievementItem;
import com.lolaspeak.lolaspeak.modules.grammar.fragment.GrammarFragmentInput;
import com.lolaspeak.lolaspeak.modules.grammar.model.GrammarHeaderState;
import com.lolaspeak.lolaspeak.modules.grammar.model.GrammarLevel;
import com.lolaspeak.lolaspeak.modules.grammar.model.GrammarSearchItem;
import com.lolaspeak.lolaspeak.modules.grammar.model.GrammarTopic;
import com.lolaspeak.lolaspeak.modules.leaderboardresult.model.LeaderboardResultData;
import com.lolaspeak.lolaspeak.networking.model.streak.StreakProgress;
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.model.GrammarExerciseSource;
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.model.Source;
import io.sentry.protocol.Request;
import java.lang.ref.WeakReference;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: GrammarPresenter.kt */
@Metadata(d1 = {"\u0000v\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0016J\u0010\u0010\u000b\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\rH\u0016J\u0010\u0010\u000e\u001a\u00020\b2\u0006\u0010\u000f\u001a\u00020\u0010H\u0016J\u0010\u0010\u0011\u001a\u00020\b2\u0006\u0010\u0012\u001a\u00020\u0013H\u0016J\b\u0010\u0014\u001a\u00020\bH\u0016J\u0010\u0010\u0015\u001a\u00020\b2\u0006\u0010\u0016\u001a\u00020\u0017H\u0016J\u001e\u0010\u0018\u001a\u00020\b2\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u001b0\u001a2\u0006\u0010\u001c\u001a\u00020\u001dH\u0016J\u0010\u0010\u001e\u001a\u00020\b2\u0006\u0010\u001f\u001a\u00020\u001bH\u0016J&\u0010 \u001a\u00020\b2\f\u0010!\u001a\b\u0012\u0004\u0012\u00020\"0\u001a2\u0006\u0010#\u001a\u00020\u001d2\u0006\u0010$\u001a\u00020\u001dH\u0016J\u0018\u0010%\u001a\u00020\b2\u0006\u0010&\u001a\u00020'2\u0006\u0010(\u001a\u00020'H\u0016J\b\u0010)\u001a\u00020\bH\u0016J\b\u0010*\u001a\u00020\bH\u0016J\u0016\u0010+\u001a\u00020\b2\f\u0010,\u001a\b\u0012\u0004\u0012\u00020-0\u001aH\u0016J\u0010\u0010.\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0016J \u0010/\u001a\u00020\b2\u0006\u00100\u001a\u00020\u001d2\u0006\u00101\u001a\u00020\u001d2\u0006\u00102\u001a\u000203H\u0016J\u0018\u00104\u001a\u00020\b2\u0006\u00100\u001a\u00020\u001d2\u0006\u00101\u001a\u00020\u001dH\u0016J\u0018\u00105\u001a\u00020\b2\u0006\u00100\u001a\u00020\u001d2\u0006\u00101\u001a\u00020\u001dH\u0016J\b\u00106\u001a\u00020\bH\u0016J\b\u00107\u001a\u00020\bH\u0016J\u0010\u00108\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0016J\u0010\u00109\u001a\u00020\b2\u0006\u0010:\u001a\u00020\"H\u0016J\b\u0010;\u001a\u00020\bH\u0016R\u0014\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006<"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/grammar/presenter/GrammarPresenter;", "Lcom/lolaspeak/lolaspeak/modules/grammar/presenter/GrammarPresenterInput;", "fragment", "Ljava/lang/ref/WeakReference;", "Lcom/lolaspeak/lolaspeak/modules/grammar/fragment/GrammarFragmentInput;", "<init>", "(Ljava/lang/ref/WeakReference;)V", "presentLoaderState", "", "visible", "", "presentStreakDayCompleted", "streakProgress", "Lcom/lolaspeak/lolaspeak/networking/model/streak/StreakProgress;", "presentAchievement", "achievementItem", "Lcom/lolaspeak/lolaspeak/modules/achievement/model/AchievementItem;", "presentLeaderboardResult", "leaderboardResult", "Lcom/lolaspeak/lolaspeak/modules/leaderboardresult/model/LeaderboardResultData;", "presentProfile", "presentPaywall", "source", "Lcom/lolaspeak/lolaspeak/services/analytics/mixpanel/model/Source;", "presentGrammarLevels", "levels", "", "Lcom/lolaspeak/lolaspeak/modules/grammar/model/GrammarLevel;", "currentLevelIndex", "", "presentLevelData", "level", "presentLevelTopics", "topics", "Lcom/lolaspeak/lolaspeak/modules/grammar/model/GrammarTopic;", "expandedTopicIndex", "currentExerciseIndex", "presentHeaderState", "oldState", "Lcom/lolaspeak/lolaspeak/modules/grammar/model/GrammarHeaderState;", "newState", "presentSearchOpen", "presentSearchClose", "presentSearchResult", "searchItems", "Lcom/lolaspeak/lolaspeak/modules/grammar/model/GrammarSearchItem;", "presentNoResultState", "presentGrammarTheory", "id", "programId", "exerciseSource", "Lcom/lolaspeak/lolaspeak/services/analytics/mixpanel/model/GrammarExerciseSource;", "presentGrammarTopic", "presentGrammarSpeaking", "presentFeedbackModal", "presentFirstLoadTooltip", "presentCurrentTopicBannerVisibility", "presentCurrentTopicBannerData", "topic", "presentGiftPurchaseScreen", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class GrammarPresenter implements GrammarPresenterInput {
    private final WeakReference<GrammarFragmentInput> fragment;

    public GrammarPresenter(WeakReference<GrammarFragmentInput> fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.fragment = fragment;
    }

    @Override // com.lolaspeak.lolaspeak.modules.grammar.presenter.GrammarPresenterInput
    public void presentLoaderState(boolean visible) {
        GrammarFragmentInput grammarFragmentInput = this.fragment.get();
        if (grammarFragmentInput != null) {
            grammarFragmentInput.displayLoaderState(visible);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.grammar.presenter.GrammarPresenterInput
    public void presentStreakDayCompleted(StreakProgress streakProgress) {
        Intrinsics.checkNotNullParameter(streakProgress, "streakProgress");
        GrammarFragmentInput grammarFragmentInput = this.fragment.get();
        if (grammarFragmentInput != null) {
            grammarFragmentInput.displayStreakDayCompleted(streakProgress);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.grammar.presenter.GrammarPresenterInput
    public void presentAchievement(AchievementItem achievementItem) {
        Intrinsics.checkNotNullParameter(achievementItem, "achievementItem");
        GrammarFragmentInput grammarFragmentInput = this.fragment.get();
        if (grammarFragmentInput != null) {
            grammarFragmentInput.displayAchievement(achievementItem);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.grammar.presenter.GrammarPresenterInput
    public void presentLeaderboardResult(LeaderboardResultData leaderboardResult) {
        Intrinsics.checkNotNullParameter(leaderboardResult, "leaderboardResult");
        GrammarFragmentInput grammarFragmentInput = this.fragment.get();
        if (grammarFragmentInput != null) {
            grammarFragmentInput.displayLeaderboardResult(leaderboardResult);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.grammar.presenter.GrammarPresenterInput
    public void presentProfile() {
        GrammarFragmentInput grammarFragmentInput = this.fragment.get();
        if (grammarFragmentInput != null) {
            grammarFragmentInput.displayProfile();
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.grammar.presenter.GrammarPresenterInput
    public void presentPaywall(Source source) {
        Intrinsics.checkNotNullParameter(source, "source");
        GrammarFragmentInput grammarFragmentInput = this.fragment.get();
        if (grammarFragmentInput != null) {
            grammarFragmentInput.displayPaywall(source);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.grammar.presenter.GrammarPresenterInput
    public void presentGrammarLevels(List<GrammarLevel> levels, int currentLevelIndex) {
        Intrinsics.checkNotNullParameter(levels, "levels");
        GrammarFragmentInput grammarFragmentInput = this.fragment.get();
        if (grammarFragmentInput != null) {
            grammarFragmentInput.displayGrammarLevels(levels, currentLevelIndex);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.grammar.presenter.GrammarPresenterInput
    public void presentLevelData(GrammarLevel level) {
        Intrinsics.checkNotNullParameter(level, "level");
        GrammarFragmentInput grammarFragmentInput = this.fragment.get();
        if (grammarFragmentInput != null) {
            grammarFragmentInput.displayLevelData(level);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.grammar.presenter.GrammarPresenterInput
    public void presentLevelTopics(List<GrammarTopic> topics, int expandedTopicIndex, int currentExerciseIndex) {
        Intrinsics.checkNotNullParameter(topics, "topics");
        GrammarFragmentInput grammarFragmentInput = this.fragment.get();
        if (grammarFragmentInput != null) {
            grammarFragmentInput.displayLevelTopics(topics, expandedTopicIndex, currentExerciseIndex);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.grammar.presenter.GrammarPresenterInput
    public void presentHeaderState(GrammarHeaderState oldState, GrammarHeaderState newState) {
        Intrinsics.checkNotNullParameter(oldState, "oldState");
        Intrinsics.checkNotNullParameter(newState, "newState");
        GrammarFragmentInput grammarFragmentInput = this.fragment.get();
        if (grammarFragmentInput != null) {
            grammarFragmentInput.displayHeaderState(oldState, newState);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.grammar.presenter.GrammarPresenterInput
    public void presentSearchOpen() {
        GrammarFragmentInput grammarFragmentInput = this.fragment.get();
        if (grammarFragmentInput != null) {
            grammarFragmentInput.displaySearchOpen();
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.grammar.presenter.GrammarPresenterInput
    public void presentSearchClose() {
        GrammarFragmentInput grammarFragmentInput = this.fragment.get();
        if (grammarFragmentInput != null) {
            grammarFragmentInput.displaySearchClose();
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.grammar.presenter.GrammarPresenterInput
    public void presentSearchResult(List<GrammarSearchItem> searchItems) {
        Intrinsics.checkNotNullParameter(searchItems, "searchItems");
        GrammarFragmentInput grammarFragmentInput = this.fragment.get();
        if (grammarFragmentInput != null) {
            grammarFragmentInput.displaySearchResult(searchItems);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.grammar.presenter.GrammarPresenterInput
    public void presentNoResultState(boolean visible) {
        GrammarFragmentInput grammarFragmentInput = this.fragment.get();
        if (grammarFragmentInput != null) {
            grammarFragmentInput.displayNoResultState(visible);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.grammar.presenter.GrammarPresenterInput
    public void presentGrammarTheory(int id, int programId, GrammarExerciseSource exerciseSource) {
        Intrinsics.checkNotNullParameter(exerciseSource, "exerciseSource");
        GrammarFragmentInput grammarFragmentInput = this.fragment.get();
        if (grammarFragmentInput != null) {
            grammarFragmentInput.displayGrammarTheory(id, programId, exerciseSource);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.grammar.presenter.GrammarPresenterInput
    public void presentGrammarTopic(int id, int programId) {
        GrammarFragmentInput grammarFragmentInput = this.fragment.get();
        if (grammarFragmentInput != null) {
            grammarFragmentInput.displayGrammarTopic(id, programId);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.grammar.presenter.GrammarPresenterInput
    public void presentGrammarSpeaking(int id, int programId) {
        GrammarFragmentInput grammarFragmentInput = this.fragment.get();
        if (grammarFragmentInput != null) {
            grammarFragmentInput.displayGrammarSpeaking(id, programId);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.grammar.presenter.GrammarPresenterInput
    public void presentFeedbackModal() {
        GrammarFragmentInput grammarFragmentInput = this.fragment.get();
        if (grammarFragmentInput != null) {
            grammarFragmentInput.displayFeedbackModal();
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.grammar.presenter.GrammarPresenterInput
    public void presentFirstLoadTooltip() {
        GrammarFragmentInput grammarFragmentInput = this.fragment.get();
        if (grammarFragmentInput != null) {
            grammarFragmentInput.displayFirstLoadTooltip();
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.grammar.presenter.GrammarPresenterInput
    public void presentCurrentTopicBannerVisibility(boolean visible) {
        GrammarFragmentInput grammarFragmentInput = this.fragment.get();
        if (grammarFragmentInput != null) {
            grammarFragmentInput.displayCurrentTopicBannerVisibility(visible);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.grammar.presenter.GrammarPresenterInput
    public void presentCurrentTopicBannerData(GrammarTopic topic) {
        Intrinsics.checkNotNullParameter(topic, "topic");
        GrammarFragmentInput grammarFragmentInput = this.fragment.get();
        if (grammarFragmentInput != null) {
            grammarFragmentInput.displayCurrentTopicBannerData(topic);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.grammar.presenter.GrammarPresenterInput
    public void presentGiftPurchaseScreen() {
        GrammarFragmentInput grammarFragmentInput = this.fragment.get();
        if (grammarFragmentInput != null) {
            grammarFragmentInput.displayGiftPurchaseScreen();
        }
    }
}
