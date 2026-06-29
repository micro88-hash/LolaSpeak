package com.lolaspeak.lolaspeak.modules.journey.presenter;

import com.lolaspeak.lolaspeak.components.FiveStarRateModal;
import com.lolaspeak.lolaspeak.modules.achievement.model.AchievementItem;
import com.lolaspeak.lolaspeak.modules.feedback.model.FeedbackDialogKind;
import com.lolaspeak.lolaspeak.modules.journey.fragment.JourneyFragmentInput;
import com.lolaspeak.lolaspeak.modules.journey.model.JourneyItem;
import com.lolaspeak.lolaspeak.modules.journey.model.JourneyItemType;
import com.lolaspeak.lolaspeak.modules.journey.model.JourneyNextSectionItem;
import com.lolaspeak.lolaspeak.modules.journey.model.NewJourneyItemFeedback;
import com.lolaspeak.lolaspeak.modules.leaderboardresult.model.LeaderboardResultData;
import com.lolaspeak.lolaspeak.modules.profile.model.LeaderboardButtonsData;
import com.lolaspeak.lolaspeak.networking.model.streak.StreakProgress;
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.model.Source;
import io.sentry.protocol.Request;
import java.lang.ref.WeakReference;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: JourneyPresenter.kt */
@Metadata(d1 = {"\u0000\u008c\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0019\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0016J\u0016\u0010\u000b\u001a\u00020\b2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\rH\u0016J\u0016\u0010\u000f\u001a\u00020\b2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00100\rH\u0016J\b\u0010\u0011\u001a\u00020\bH\u0016J\u0010\u0010\u0012\u001a\u00020\b2\u0006\u0010\u0013\u001a\u00020\u0014H\u0016J\b\u0010\u0015\u001a\u00020\bH\u0016J\b\u0010\u0016\u001a\u00020\bH\u0016J\u0010\u0010\u0017\u001a\u00020\b2\u0006\u0010\u0018\u001a\u00020\u0019H\u0016J\u0010\u0010\u001a\u001a\u00020\b2\u0006\u0010\u001b\u001a\u00020\u001cH\u0016J\u0018\u0010\u001d\u001a\u00020\b2\u0006\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001e\u001a\u00020\u001fH\u0016J\b\u0010 \u001a\u00020\bH\u0016J\u0010\u0010!\u001a\u00020\b2\u0006\u0010\"\u001a\u00020\u001fH\u0016J\b\u0010#\u001a\u00020\bH\u0016J\b\u0010$\u001a\u00020\bH\u0016J\u001f\u0010%\u001a\u00020\b2\u0006\u0010&\u001a\u00020'2\b\u0010(\u001a\u0004\u0018\u00010\u001cH\u0016¢\u0006\u0002\u0010)J\b\u0010*\u001a\u00020\bH\u0016J\b\u0010+\u001a\u00020\bH\u0016J\u0010\u0010,\u001a\u00020\b2\u0006\u0010&\u001a\u00020-H\u0016J\b\u0010.\u001a\u00020\bH\u0016J\u001f\u0010/\u001a\u00020\b2\u0006\u00100\u001a\u00020\u001c2\b\u00101\u001a\u0004\u0018\u00010\u001cH\u0016¢\u0006\u0002\u00102J7\u00103\u001a\u00020\b2\u0006\u00104\u001a\u00020\u001c2\b\u00101\u001a\u0004\u0018\u00010\u001c2\u0006\u00105\u001a\u00020\u00192\u0006\u00106\u001a\u00020\u00192\u0006\u00107\u001a\u00020\u0019H\u0016¢\u0006\u0002\u00108J\u001f\u00109\u001a\u00020\b2\u0006\u00104\u001a\u00020\u001c2\b\u00101\u001a\u0004\u0018\u00010\u001cH\u0016¢\u0006\u0002\u00102J\u001f\u0010:\u001a\u00020\b2\u0006\u0010;\u001a\u00020\u001c2\b\u00101\u001a\u0004\u0018\u00010\u001cH\u0016¢\u0006\u0002\u00102J \u0010<\u001a\u00020\b2\u0006\u0010=\u001a\u00020\u001c2\u0006\u0010>\u001a\u00020\u001f2\u0006\u0010?\u001a\u00020\u0019H\u0016J\u0010\u0010@\u001a\u00020\b2\u0006\u0010A\u001a\u00020\u0019H\u0016J\u0016\u0010B\u001a\u00020\b2\f\u0010C\u001a\b\u0012\u0004\u0012\u00020\u001f0\rH\u0016J\b\u0010D\u001a\u00020\bH\u0016J\u001a\u0010E\u001a\u00020\b2\u0006\u0010F\u001a\u00020G2\b\u0010H\u001a\u0004\u0018\u00010IH\u0016J \u0010J\u001a\u00020\b2\u0006\u0010K\u001a\u00020L2\u0006\u00104\u001a\u00020\u001c2\u0006\u0010M\u001a\u00020\u001cH\u0016J\u0010\u0010N\u001a\u00020\b2\u0006\u0010O\u001a\u00020PH\u0016J\u0010\u0010Q\u001a\u00020\b2\u0006\u0010R\u001a\u00020IH\u0016J\u0018\u0010S\u001a\u00020\b2\u0006\u0010T\u001a\u00020\u001c2\u0006\u0010U\u001a\u00020\u0019H\u0016J\u0010\u0010V\u001a\u00020\b2\u0006\u0010W\u001a\u00020\u0019H\u0016J \u0010X\u001a\u00020\b2\u0006\u0010Y\u001a\u00020\u001c2\u0006\u0010Z\u001a\u00020\u001f2\u0006\u0010[\u001a\u00020\u0019H\u0016J\u0018\u0010\\\u001a\u00020\b2\u0006\u0010]\u001a\u00020\u001c2\u0006\u0010^\u001a\u00020\u0019H\u0016J\u0018\u0010_\u001a\u00020\b2\u0006\u0010]\u001a\u00020\u001c2\u0006\u0010^\u001a\u00020\u0019H\u0016J8\u0010`\u001a\u00020\b2\u0006\u0010a\u001a\u00020\u001c2\u0006\u0010b\u001a\u00020\u00192\u0006\u0010Y\u001a\u00020\u001c2\u0006\u0010Z\u001a\u00020\u001f2\u0006\u0010c\u001a\u00020\u001f2\u0006\u0010d\u001a\u00020\u001cH\u0016J\u0010\u0010e\u001a\u00020\b2\u0006\u0010f\u001a\u00020gH\u0016J\b\u0010h\u001a\u00020\bH\u0016J\b\u0010i\u001a\u00020\bH\u0016R\u0014\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006j"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/journey/presenter/JourneyPresenter;", "Lcom/lolaspeak/lolaspeak/modules/journey/presenter/JourneyPresenterInput;", "fragment", "Ljava/lang/ref/WeakReference;", "Lcom/lolaspeak/lolaspeak/modules/journey/fragment/JourneyFragmentInput;", "<init>", "(Ljava/lang/ref/WeakReference;)V", "presentPaywall", "", "source", "Lcom/lolaspeak/lolaspeak/services/analytics/mixpanel/model/Source;", "presentJourneyItems", "items", "", "Lcom/lolaspeak/lolaspeak/modules/journey/model/JourneyItem;", "presentNextSections", "Lcom/lolaspeak/lolaspeak/modules/journey/model/JourneyNextSectionItem;", "presentCurrentPosition", "presentStreakDayCompleted", "streakProgress", "Lcom/lolaspeak/lolaspeak/networking/model/streak/StreakProgress;", "notifyFirstLoadStarted", "notifyFirstLoadCompleted", "presentProfile", "scrollToStreak", "", "presentWordsToLearn", "journeyItemId", "", "presentWordsPractice", "journeyWordsType", "", "presentDailyWordsWidgetModal", "presentCurrentSectionName", "currentSectionName", "presentSectionsList", "presentJourneySettingsActivity", "presentLeaderboardButton", "data", "Lcom/lolaspeak/lolaspeak/modules/profile/model/LeaderboardButtonsData;", "xpDelta", "(Lcom/lolaspeak/lolaspeak/modules/profile/model/LeaderboardButtonsData;Ljava/lang/Integer;)V", "presentLeaderboard", "presentCompetitionStart", "presentLeaderboardResult", "Lcom/lolaspeak/lolaspeak/modules/leaderboardresult/model/LeaderboardResultData;", "presentGiftPurchaseScreen", "presentPronunciation", "packId", "unitId", "(ILjava/lang/Integer;)V", "presentEpisode", "episodeId", "nonPauseMode", "useReadAndSpeakMode", "improveEpisodesPronunciation", "(ILjava/lang/Integer;ZZZ)V", "presentEpisodeTips", "presentWatchVideo", "videoId", "presentChatPractice", "chatId", "chatDifficulty", "isFreeSpeaking", "presentLoaderState", "visible", "preloadPreviewImages", "imageUrls", "hideParentLoader", "presentFiveStarRateModal", "journeyItemTypeSettingsMode", "Lcom/lolaspeak/lolaspeak/components/FiveStarRateModal$JourneyItemTypeSettingsMode;", "journeyItemType", "Lcom/lolaspeak/lolaspeak/modules/journey/model/JourneyItemType;", "presentFeedbackModal", "dialogKind", "Lcom/lolaspeak/lolaspeak/modules/feedback/model/FeedbackDialogKind;", "courseId", "presentNewJourneyItemTextFeedback", "feedbackData", "Lcom/lolaspeak/lolaspeak/modules/journey/model/NewJourneyItemFeedback;", "presentJourneyFlowNotification", "type", "presentStreakButton", "currentStreak", "streakActivated", "presentHeader", "isNewFlow", "presentSectionDataOld", "sectionNumber", "sectionName", "withHapticFeedback", "presentSmoothScrollToPosition", "index", "isUnitItem", "presentInstantScrollToPosition", "presentUnitCompleted", "unitNumber", "showSectionCompleted", "sectionImage", "sectionLessons", "presentAchievement", "achievement", "Lcom/lolaspeak/lolaspeak/modules/achievement/model/AchievementItem;", "presentFutureJourneyContentHint", "presentLockedJourneyContentHint", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class JourneyPresenter implements JourneyPresenterInput {
    private final WeakReference<JourneyFragmentInput> fragment;

    public JourneyPresenter(WeakReference<JourneyFragmentInput> fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.fragment = fragment;
    }

    @Override // com.lolaspeak.lolaspeak.modules.journey.presenter.JourneyPresenterInput
    public void presentPaywall(Source source) {
        Intrinsics.checkNotNullParameter(source, "source");
        JourneyFragmentInput journeyFragmentInput = this.fragment.get();
        if (journeyFragmentInput != null) {
            journeyFragmentInput.displayPaywall(source);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.journey.presenter.JourneyPresenterInput
    public void presentJourneyItems(List<JourneyItem> items) {
        Intrinsics.checkNotNullParameter(items, "items");
        JourneyFragmentInput journeyFragmentInput = this.fragment.get();
        if (journeyFragmentInput != null) {
            journeyFragmentInput.displayJourneyItems(items);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.journey.presenter.JourneyPresenterInput
    public void presentNextSections(List<JourneyNextSectionItem> items) {
        Intrinsics.checkNotNullParameter(items, "items");
        JourneyFragmentInput journeyFragmentInput = this.fragment.get();
        if (journeyFragmentInput != null) {
            journeyFragmentInput.displayNextSections(items);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.journey.presenter.JourneyPresenterInput
    public void presentCurrentPosition() {
        JourneyFragmentInput journeyFragmentInput = this.fragment.get();
        if (journeyFragmentInput != null) {
            journeyFragmentInput.displayCurrentPosition();
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.journey.presenter.JourneyPresenterInput
    public void presentStreakDayCompleted(StreakProgress streakProgress) {
        Intrinsics.checkNotNullParameter(streakProgress, "streakProgress");
        JourneyFragmentInput journeyFragmentInput = this.fragment.get();
        if (journeyFragmentInput != null) {
            journeyFragmentInput.displayStreakDayCompleted(streakProgress);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.journey.presenter.JourneyPresenterInput
    public void notifyFirstLoadStarted() {
        JourneyFragmentInput journeyFragmentInput = this.fragment.get();
        if (journeyFragmentInput != null) {
            journeyFragmentInput.notifyFirstLoadStarted();
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.journey.presenter.JourneyPresenterInput
    public void notifyFirstLoadCompleted() {
        JourneyFragmentInput journeyFragmentInput = this.fragment.get();
        if (journeyFragmentInput != null) {
            journeyFragmentInput.notifyFirstLoadCompleted();
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.journey.presenter.JourneyPresenterInput
    public void presentProfile(boolean scrollToStreak) {
        JourneyFragmentInput journeyFragmentInput = this.fragment.get();
        if (journeyFragmentInput != null) {
            journeyFragmentInput.displayProfile(scrollToStreak);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.journey.presenter.JourneyPresenterInput
    public void presentWordsToLearn(int journeyItemId) {
        JourneyFragmentInput journeyFragmentInput = this.fragment.get();
        if (journeyFragmentInput != null) {
            journeyFragmentInput.displayWordsToLearn(journeyItemId);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.journey.presenter.JourneyPresenterInput
    public void presentWordsPractice(int journeyItemId, String journeyWordsType) {
        Intrinsics.checkNotNullParameter(journeyWordsType, "journeyWordsType");
        JourneyFragmentInput journeyFragmentInput = this.fragment.get();
        if (journeyFragmentInput != null) {
            journeyFragmentInput.displayWordsPractice(journeyItemId, journeyWordsType);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.journey.presenter.JourneyPresenterInput
    public void presentDailyWordsWidgetModal() {
        JourneyFragmentInput journeyFragmentInput = this.fragment.get();
        if (journeyFragmentInput != null) {
            journeyFragmentInput.displayDailyWordsWidgetModal();
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.journey.presenter.JourneyPresenterInput
    public void presentCurrentSectionName(String currentSectionName) {
        Intrinsics.checkNotNullParameter(currentSectionName, "currentSectionName");
        JourneyFragmentInput journeyFragmentInput = this.fragment.get();
        if (journeyFragmentInput != null) {
            journeyFragmentInput.displayCurrentSectionName(currentSectionName);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.journey.presenter.JourneyPresenterInput
    public void presentSectionsList() {
        JourneyFragmentInput journeyFragmentInput = this.fragment.get();
        if (journeyFragmentInput != null) {
            journeyFragmentInput.displaySectionsList();
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.journey.presenter.JourneyPresenterInput
    public void presentJourneySettingsActivity() {
        JourneyFragmentInput journeyFragmentInput = this.fragment.get();
        if (journeyFragmentInput != null) {
            journeyFragmentInput.displayJourneySettingsActivity();
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.journey.presenter.JourneyPresenterInput
    public void presentLeaderboardButton(LeaderboardButtonsData data, Integer xpDelta) {
        Intrinsics.checkNotNullParameter(data, "data");
        JourneyFragmentInput journeyFragmentInput = this.fragment.get();
        if (journeyFragmentInput != null) {
            journeyFragmentInput.displayLeaderboardButton(data, xpDelta);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.journey.presenter.JourneyPresenterInput
    public void presentLeaderboard() {
        JourneyFragmentInput journeyFragmentInput = this.fragment.get();
        if (journeyFragmentInput != null) {
            journeyFragmentInput.displayLeaderboard();
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.journey.presenter.JourneyPresenterInput
    public void presentCompetitionStart() {
        JourneyFragmentInput journeyFragmentInput = this.fragment.get();
        if (journeyFragmentInput != null) {
            journeyFragmentInput.displayCompetitionStart();
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.journey.presenter.JourneyPresenterInput
    public void presentLeaderboardResult(LeaderboardResultData data) {
        Intrinsics.checkNotNullParameter(data, "data");
        JourneyFragmentInput journeyFragmentInput = this.fragment.get();
        if (journeyFragmentInput != null) {
            journeyFragmentInput.displayLeaderboardResult(data);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.journey.presenter.JourneyPresenterInput
    public void presentGiftPurchaseScreen() {
        JourneyFragmentInput journeyFragmentInput = this.fragment.get();
        if (journeyFragmentInput != null) {
            journeyFragmentInput.displayGiftPurchaseScreen();
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.journey.presenter.JourneyPresenterInput
    public void presentPronunciation(int packId, Integer unitId) {
        JourneyFragmentInput journeyFragmentInput = this.fragment.get();
        if (journeyFragmentInput != null) {
            journeyFragmentInput.displayPronunciation(packId, unitId);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.journey.presenter.JourneyPresenterInput
    public void presentEpisode(int episodeId, Integer unitId, boolean nonPauseMode, boolean useReadAndSpeakMode, boolean improveEpisodesPronunciation) {
        JourneyFragmentInput journeyFragmentInput = this.fragment.get();
        if (journeyFragmentInput != null) {
            journeyFragmentInput.displayEpisode(episodeId, unitId, nonPauseMode, useReadAndSpeakMode, improveEpisodesPronunciation);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.journey.presenter.JourneyPresenterInput
    public void presentEpisodeTips(int episodeId, Integer unitId) {
        JourneyFragmentInput journeyFragmentInput = this.fragment.get();
        if (journeyFragmentInput != null) {
            journeyFragmentInput.displayEpisodeTips(episodeId, unitId);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.journey.presenter.JourneyPresenterInput
    public void presentWatchVideo(int videoId, Integer unitId) {
        JourneyFragmentInput journeyFragmentInput = this.fragment.get();
        if (journeyFragmentInput != null) {
            journeyFragmentInput.displayWatchVideo(videoId, unitId);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.journey.presenter.JourneyPresenterInput
    public void presentChatPractice(int chatId, String chatDifficulty, boolean isFreeSpeaking) {
        Intrinsics.checkNotNullParameter(chatDifficulty, "chatDifficulty");
        JourneyFragmentInput journeyFragmentInput = this.fragment.get();
        if (journeyFragmentInput != null) {
            journeyFragmentInput.displayChatPractice(chatId, chatDifficulty, isFreeSpeaking);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.journey.presenter.JourneyPresenterInput
    public void presentLoaderState(boolean visible) {
        JourneyFragmentInput journeyFragmentInput = this.fragment.get();
        if (journeyFragmentInput != null) {
            journeyFragmentInput.displayLoaderState(visible);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.journey.presenter.JourneyPresenterInput
    public void preloadPreviewImages(List<String> imageUrls) {
        Intrinsics.checkNotNullParameter(imageUrls, "imageUrls");
        JourneyFragmentInput journeyFragmentInput = this.fragment.get();
        if (journeyFragmentInput != null) {
            journeyFragmentInput.preloadPreviewImages(imageUrls);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.journey.presenter.JourneyPresenterInput
    public void hideParentLoader() {
        JourneyFragmentInput journeyFragmentInput = this.fragment.get();
        if (journeyFragmentInput != null) {
            journeyFragmentInput.hideParentLoader();
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.journey.presenter.JourneyPresenterInput
    public void presentFiveStarRateModal(FiveStarRateModal.JourneyItemTypeSettingsMode journeyItemTypeSettingsMode, JourneyItemType journeyItemType) {
        Intrinsics.checkNotNullParameter(journeyItemTypeSettingsMode, "journeyItemTypeSettingsMode");
        JourneyFragmentInput journeyFragmentInput = this.fragment.get();
        if (journeyFragmentInput != null) {
            journeyFragmentInput.displayFiveStarRateModal(journeyItemTypeSettingsMode, journeyItemType);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.journey.presenter.JourneyPresenterInput
    public void presentFeedbackModal(FeedbackDialogKind dialogKind, int episodeId, int courseId) {
        Intrinsics.checkNotNullParameter(dialogKind, "dialogKind");
        JourneyFragmentInput journeyFragmentInput = this.fragment.get();
        if (journeyFragmentInput != null) {
            journeyFragmentInput.displayFeedbackModal(dialogKind, episodeId, courseId);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.journey.presenter.JourneyPresenterInput
    public void presentNewJourneyItemTextFeedback(NewJourneyItemFeedback feedbackData) {
        Intrinsics.checkNotNullParameter(feedbackData, "feedbackData");
        JourneyFragmentInput journeyFragmentInput = this.fragment.get();
        if (journeyFragmentInput != null) {
            journeyFragmentInput.displayNewJourneyItemTextFeedback(feedbackData);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.journey.presenter.JourneyPresenterInput
    public void presentJourneyFlowNotification(JourneyItemType type) {
        Intrinsics.checkNotNullParameter(type, "type");
        JourneyFragmentInput journeyFragmentInput = this.fragment.get();
        if (journeyFragmentInput != null) {
            journeyFragmentInput.displayJourneyFlowNotification(type);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.journey.presenter.JourneyPresenterInput
    public void presentStreakButton(int currentStreak, boolean streakActivated) {
        JourneyFragmentInput journeyFragmentInput = this.fragment.get();
        if (journeyFragmentInput != null) {
            journeyFragmentInput.displayStreakButton(currentStreak, streakActivated);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.journey.presenter.JourneyPresenterInput
    public void presentHeader(boolean isNewFlow) {
        JourneyFragmentInput journeyFragmentInput = this.fragment.get();
        if (journeyFragmentInput != null) {
            journeyFragmentInput.displayHeader(isNewFlow);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.journey.presenter.JourneyPresenterInput
    public void presentSectionDataOld(int sectionNumber, String sectionName, boolean withHapticFeedback) {
        Intrinsics.checkNotNullParameter(sectionName, "sectionName");
        JourneyFragmentInput journeyFragmentInput = this.fragment.get();
        if (journeyFragmentInput != null) {
            journeyFragmentInput.displaySectionDataOld(sectionNumber, sectionName, withHapticFeedback);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.journey.presenter.JourneyPresenterInput
    public void presentSmoothScrollToPosition(int index, boolean isUnitItem) {
        JourneyFragmentInput journeyFragmentInput = this.fragment.get();
        if (journeyFragmentInput != null) {
            journeyFragmentInput.displaySmoothScrollToPosition(index, isUnitItem);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.journey.presenter.JourneyPresenterInput
    public void presentInstantScrollToPosition(int index, boolean isUnitItem) {
        JourneyFragmentInput journeyFragmentInput = this.fragment.get();
        if (journeyFragmentInput != null) {
            journeyFragmentInput.displayInstantScrollToPosition(index, isUnitItem);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.journey.presenter.JourneyPresenterInput
    public void presentUnitCompleted(int unitNumber, boolean showSectionCompleted, int sectionNumber, String sectionName, String sectionImage, int sectionLessons) {
        Intrinsics.checkNotNullParameter(sectionName, "sectionName");
        Intrinsics.checkNotNullParameter(sectionImage, "sectionImage");
        JourneyFragmentInput journeyFragmentInput = this.fragment.get();
        if (journeyFragmentInput != null) {
            journeyFragmentInput.displayUnitCompleted(unitNumber, showSectionCompleted, sectionNumber, sectionName, sectionImage, sectionLessons);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.journey.presenter.JourneyPresenterInput
    public void presentAchievement(AchievementItem achievement) {
        Intrinsics.checkNotNullParameter(achievement, "achievement");
        JourneyFragmentInput journeyFragmentInput = this.fragment.get();
        if (journeyFragmentInput != null) {
            journeyFragmentInput.displayAchievement(achievement);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.journey.presenter.JourneyPresenterInput
    public void presentFutureJourneyContentHint() {
        JourneyFragmentInput journeyFragmentInput = this.fragment.get();
        if (journeyFragmentInput != null) {
            journeyFragmentInput.displayFutureJourneyContentHint();
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.journey.presenter.JourneyPresenterInput
    public void presentLockedJourneyContentHint() {
        JourneyFragmentInput journeyFragmentInput = this.fragment.get();
        if (journeyFragmentInput != null) {
            journeyFragmentInput.displayLockedJourneyContentHint();
        }
    }
}
