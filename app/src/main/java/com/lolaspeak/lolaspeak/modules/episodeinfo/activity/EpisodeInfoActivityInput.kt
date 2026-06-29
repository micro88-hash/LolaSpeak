package com.lolaspeak.lolaspeak.modules.episodeinfo.activity;

import com.lolaspeak.lolaspeak.modules.achievement.model.AchievementItem;
import com.lolaspeak.lolaspeak.modules.episodeinfo.model.EpisodeInfoItem;
import com.lolaspeak.lolaspeak.modules.feedback.model.FeedbackDialogKind;
import com.lolaspeak.lolaspeak.networking.model.episodeinfo.EpisodeInfoData;
import com.lolaspeak.lolaspeak.networking.model.streak.StreakProgress;
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.model.Source;
import java.util.List;
import kotlin.Metadata;

/* compiled from: EpisodeInfoActivityInput.kt */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u001e\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007H&J\u0018\u0010\t\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rH&J\u0010\u0010\u000e\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u000bH&J\u0010\u0010\u000f\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u000bH&J\b\u0010\u0010\u001a\u00020\u0003H&J\u0010\u0010\u0011\u001a\u00020\u00032\u0006\u0010\u0012\u001a\u00020\u0013H&J\u0010\u0010\u0014\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u000bH&J\u0010\u0010\u0015\u001a\u00020\u00032\u0006\u0010\u0016\u001a\u00020\u0017H&J \u0010\u0018\u001a\u00020\u00032\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\u001b\u001a\u00020\u000bH&J\b\u0010\u001c\u001a\u00020\u0003H&J\u0010\u0010\u001d\u001a\u00020\u00032\u0006\u0010\u001e\u001a\u00020\u001fH&¨\u0006 À\u0006\u0003"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/episodeinfo/activity/EpisodeInfoActivityInput;", "", "displayButtons", "", "title", "", "list", "", "Lcom/lolaspeak/lolaspeak/modules/episodeinfo/model/EpisodeInfoItem;", "displayPractice", "episodeId", "", "source", "Lcom/lolaspeak/lolaspeak/services/analytics/mixpanel/model/Source;", "displayTips", "displayOscar", "displayLoader", "displayReview", "episode", "Lcom/lolaspeak/lolaspeak/networking/model/episodeinfo/EpisodeInfoData;", "displayPronunciation", "displayAchievement", "item", "Lcom/lolaspeak/lolaspeak/modules/achievement/model/AchievementItem;", "displayFeedbackModal", "dialogKind", "Lcom/lolaspeak/lolaspeak/modules/feedback/model/FeedbackDialogKind;", "courseId", "closeActivity", "displayStreakDayCompleted", "streakProgress", "Lcom/lolaspeak/lolaspeak/networking/model/streak/StreakProgress;", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public interface EpisodeInfoActivityInput {
    void closeActivity();

    void displayAchievement(AchievementItem item);

    void displayButtons(String title, List<EpisodeInfoItem> list);

    void displayFeedbackModal(FeedbackDialogKind dialogKind, int episodeId, int courseId);

    void displayLoader();

    void displayOscar(int episodeId);

    void displayPractice(int episodeId, Source source);

    void displayPronunciation(int episodeId);

    void displayReview(EpisodeInfoData episode);

    void displayStreakDayCompleted(StreakProgress streakProgress);

    void displayTips(int episodeId);
}
