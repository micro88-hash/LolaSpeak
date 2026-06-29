package com.lolaspeak.lolaspeak.modules.episodes.activity;

import com.lolaspeak.lolaspeak.modules.achievement.model.AchievementItem;
import com.lolaspeak.lolaspeak.networking.model.episodes.CourseData;
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.model.Source;
import kotlin.Metadata;

/* compiled from: EpisodesActivityInput.kt */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\bH&J\b\u0010\t\u001a\u00020\u0003H&J\u0010\u0010\n\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00020\fH&J0\u0010\r\u001a\u00020\u00032\u0006\u0010\u000e\u001a\u00020\b2\u0006\u0010\u000f\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\f2\u0006\u0010\u0011\u001a\u00020\b2\u0006\u0010\u0012\u001a\u00020\bH&J\u0010\u0010\u0013\u001a\u00020\u00032\u0006\u0010\u0014\u001a\u00020\fH&J\u0018\u0010\u0015\u001a\u00020\u00032\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u0019H&J\u0018\u0010\u001a\u001a\u00020\u00032\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u0019H&J\u0010\u0010\u001b\u001a\u00020\u00032\u0006\u0010\u001c\u001a\u00020\u0005H&J\u0010\u0010\u001d\u001a\u00020\u00032\u0006\u0010\u001e\u001a\u00020\u001fH&¨\u0006 À\u0006\u0003"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/episodes/activity/EpisodesActivityInput;", "", "displayInitialData", "", "course", "Lcom/lolaspeak/lolaspeak/networking/model/episodes/CourseData;", "displayLoaderState", "visible", "", "closeActivity", "displayEpisodeInfo", "episodeId", "", "displayOscarModal", "oscarModeUnlocked", "episodesOscarModeCountTotal", "episodesCountTotal", "hasOscar", "isWidget", "setEpisodeListPadding", "padding", "displayPaywall", "source", "Lcom/lolaspeak/lolaspeak/services/analytics/mixpanel/model/Source;", "episodeName", "", "displayWinbackOffer", "openMoreAboutCourseActivity", "courseData", "displayLoscarAward", "loscarAwardItem", "Lcom/lolaspeak/lolaspeak/modules/achievement/model/AchievementItem;", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public interface EpisodesActivityInput {
    void closeActivity();

    void displayEpisodeInfo(int episodeId);

    void displayInitialData(CourseData course);

    void displayLoaderState(boolean visible);

    void displayLoscarAward(AchievementItem loscarAwardItem);

    void displayOscarModal(boolean oscarModeUnlocked, int episodesOscarModeCountTotal, int episodesCountTotal, boolean hasOscar, boolean isWidget);

    void displayPaywall(Source source, String episodeName);

    void displayWinbackOffer(Source source, String episodeName);

    void openMoreAboutCourseActivity(CourseData courseData);

    void setEpisodeListPadding(int padding);
}
