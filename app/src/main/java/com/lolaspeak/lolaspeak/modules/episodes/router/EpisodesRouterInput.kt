package com.lolaspeak.lolaspeak.modules.episodes.router;

import com.lolaspeak.lolaspeak.modules.achievement.model.AchievementItem;
import com.lolaspeak.lolaspeak.networking.model.episodes.CourseData;
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.model.Source;
import kotlin.Metadata;

/* compiled from: EpisodesRouterInput.kt */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\u0010\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0006H&J\u0018\u0010\u0007\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH&J\u0018\u0010\f\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH&J\u0010\u0010\r\u001a\u00020\u00032\u0006\u0010\u000e\u001a\u00020\u000fH&J\u0010\u0010\u0010\u001a\u00020\u00032\u0006\u0010\u0011\u001a\u00020\u0012H&¨\u0006\u0013À\u0006\u0003"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/episodes/router/EpisodesRouterInput;", "", "goBack", "", "openEpisodeInfo", "episodeId", "", "openPaywall", "source", "Lcom/lolaspeak/lolaspeak/services/analytics/mixpanel/model/Source;", "episodeName", "", "openWinbackOffer", "openMoreAboutCourseActivity", "courseData", "Lcom/lolaspeak/lolaspeak/networking/model/episodes/CourseData;", "openLoscarAward", "loscarAwardItem", "Lcom/lolaspeak/lolaspeak/modules/achievement/model/AchievementItem;", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public interface EpisodesRouterInput {
    void goBack();

    void openEpisodeInfo(int episodeId);

    void openLoscarAward(AchievementItem loscarAwardItem);

    void openMoreAboutCourseActivity(CourseData courseData);

    void openPaywall(Source source, String episodeName);

    void openWinbackOffer(Source source, String episodeName);
}
