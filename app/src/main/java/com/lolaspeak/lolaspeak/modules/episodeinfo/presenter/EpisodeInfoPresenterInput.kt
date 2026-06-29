package com.lolaspeak.lolaspeak.modules.episodeinfo.presenter;

import com.lolaspeak.lolaspeak.modules.achievement.model.AchievementItem;
import com.lolaspeak.lolaspeak.modules.feedback.model.FeedbackDialogKind;
import com.lolaspeak.lolaspeak.networking.model.episodeinfo.EpisodeInfoData;
import com.lolaspeak.lolaspeak.networking.model.streak.StreakProgress;
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.model.Source;
import kotlin.Metadata;

/* compiled from: EpisodeInfoPresenterInput.kt */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0018\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH&J\u0010\u0010\u000b\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\bH&J\u0010\u0010\f\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\bH&J\u0010\u0010\r\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\u000e\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\bH&J\u0010\u0010\u000f\u001a\u00020\u00032\u0006\u0010\u0010\u001a\u00020\u0011H&J \u0010\u0012\u001a\u00020\u00032\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\u0015\u001a\u00020\bH&J\b\u0010\u0016\u001a\u00020\u0003H&J\u0010\u0010\u0017\u001a\u00020\u00032\u0006\u0010\u0018\u001a\u00020\u0019H&¨\u0006\u001aÀ\u0006\u0003"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/episodeinfo/presenter/EpisodeInfoPresenterInput;", "", "presentButtons", "", "episode", "Lcom/lolaspeak/lolaspeak/networking/model/episodeinfo/EpisodeInfoData;", "presentPractice", "episodeId", "", "source", "Lcom/lolaspeak/lolaspeak/services/analytics/mixpanel/model/Source;", "presentTips", "presentOscar", "presentReview", "presentPronunciation", "presentAchievement", "item", "Lcom/lolaspeak/lolaspeak/modules/achievement/model/AchievementItem;", "presentFeedbackModal", "dialogKind", "Lcom/lolaspeak/lolaspeak/modules/feedback/model/FeedbackDialogKind;", "courseId", "closeActivity", "presentStreakDayCompleted", "streakProgress", "Lcom/lolaspeak/lolaspeak/networking/model/streak/StreakProgress;", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public interface EpisodeInfoPresenterInput {
    void closeActivity();

    void presentAchievement(AchievementItem item);

    void presentButtons(EpisodeInfoData episode);

    void presentFeedbackModal(FeedbackDialogKind dialogKind, int episodeId, int courseId);

    void presentOscar(int episodeId);

    void presentPractice(int episodeId, Source source);

    void presentPronunciation(int episodeId);

    void presentReview(EpisodeInfoData episode);

    void presentStreakDayCompleted(StreakProgress streakProgress);

    void presentTips(int episodeId);
}
