package com.lolaspeak.lolaspeak.modules.episodes.router;

import android.content.Intent;
import com.lolaspeak.lolaspeak.modules.achievement.activity.AchievementActivity;
import com.lolaspeak.lolaspeak.modules.achievement.model.AchievementItem;
import com.lolaspeak.lolaspeak.modules.episodeinfo.activity.EpisodeInfoActivity;
import com.lolaspeak.lolaspeak.modules.episodes.activity.EpisodesActivity;
import com.lolaspeak.lolaspeak.modules.moreaboutcourse.activity.MoreAboutCourseActivity;
import com.lolaspeak.lolaspeak.modules.paywall.activity.PaywallActivity;
import com.lolaspeak.lolaspeak.modules.winbackoffer.activity.WinbackOfferActivity;
import com.lolaspeak.lolaspeak.networking.model.episodes.CourseData;
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.model.Source;
import java.lang.ref.WeakReference;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: EpisodesRouter.kt */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\b\u0010\u0007\u001a\u00020\bH\u0016J\u0010\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\u000bH\u0016J\u0018\u0010\f\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0016J\u0018\u0010\u0011\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0016J\u0010\u0010\u0012\u001a\u00020\b2\u0006\u0010\u0013\u001a\u00020\u0014H\u0016J\u0010\u0010\u0015\u001a\u00020\b2\u0006\u0010\u0016\u001a\u00020\u0017H\u0016R\u0014\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0018"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/episodes/router/EpisodesRouter;", "Lcom/lolaspeak/lolaspeak/modules/episodes/router/EpisodesRouterInput;", "activity", "Ljava/lang/ref/WeakReference;", "Lcom/lolaspeak/lolaspeak/modules/episodes/activity/EpisodesActivity;", "<init>", "(Ljava/lang/ref/WeakReference;)V", "goBack", "", "openEpisodeInfo", "episodeId", "", "openPaywall", "source", "Lcom/lolaspeak/lolaspeak/services/analytics/mixpanel/model/Source;", "episodeName", "", "openWinbackOffer", "openMoreAboutCourseActivity", "courseData", "Lcom/lolaspeak/lolaspeak/networking/model/episodes/CourseData;", "openLoscarAward", "loscarAwardItem", "Lcom/lolaspeak/lolaspeak/modules/achievement/model/AchievementItem;", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class EpisodesRouter implements EpisodesRouterInput {
    private final WeakReference<EpisodesActivity> activity;

    public EpisodesRouter(WeakReference<EpisodesActivity> activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.activity = activity;
    }

    @Override // com.lolaspeak.lolaspeak.modules.episodes.router.EpisodesRouterInput
    public void goBack() {
        EpisodesActivity episodesActivity = this.activity.get();
        if (episodesActivity != null) {
            episodesActivity.finish();
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.episodes.router.EpisodesRouterInput
    public void openEpisodeInfo(int episodeId) {
        Intent intent = new Intent(this.activity.get(), (Class<?>) EpisodeInfoActivity.class);
        intent.putExtra("EPISODE_ID_EXTRA", episodeId);
        intent.putExtra("ACTIVITY_SOURCE_EXTRA", Source.EPISODE_LIST);
        EpisodesActivity episodesActivity = this.activity.get();
        if (episodesActivity != null) {
            episodesActivity.startActivity(intent);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.episodes.router.EpisodesRouterInput
    public void openPaywall(Source source, String episodeName) {
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(episodeName, "episodeName");
        Intent intent = new Intent(this.activity.get(), (Class<?>) PaywallActivity.class);
        intent.putExtra("ACTIVITY_SOURCE_EXTRA", source);
        intent.putExtra("EPISODE_NAME_EXTRA", episodeName);
        EpisodesActivity episodesActivity = this.activity.get();
        if (episodesActivity != null) {
            episodesActivity.startActivity(intent);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.episodes.router.EpisodesRouterInput
    public void openWinbackOffer(Source source, String episodeName) {
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(episodeName, "episodeName");
        Intent intent = new Intent(this.activity.get(), (Class<?>) WinbackOfferActivity.class);
        intent.putExtra("ACTIVITY_SOURCE_EXTRA", source);
        intent.putExtra("EPISODE_NAME_EXTRA", episodeName);
        intent.putExtra(WinbackOfferActivity.IS_FIRST_OFFER_EXTRA, false);
        EpisodesActivity episodesActivity = this.activity.get();
        if (episodesActivity != null) {
            episodesActivity.startActivity(intent);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.episodes.router.EpisodesRouterInput
    public void openMoreAboutCourseActivity(CourseData courseData) {
        Intrinsics.checkNotNullParameter(courseData, "courseData");
        Intent intent = new Intent(this.activity.get(), (Class<?>) MoreAboutCourseActivity.class);
        intent.putExtra(MoreAboutCourseActivity.COURSE_DATA_EXTRA, courseData);
        EpisodesActivity episodesActivity = this.activity.get();
        if (episodesActivity != null) {
            episodesActivity.startActivity(intent);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.episodes.router.EpisodesRouterInput
    public void openLoscarAward(AchievementItem loscarAwardItem) {
        Intrinsics.checkNotNullParameter(loscarAwardItem, "loscarAwardItem");
        Intent intent = new Intent(this.activity.get(), (Class<?>) AchievementActivity.class);
        intent.putExtra(AchievementActivity.ACHIEVEMENT_ITEM_EXTRA, loscarAwardItem);
        intent.putExtra(AchievementActivity.IS_NEW_ACHIEVEMENT_EXTRA, false);
        EpisodesActivity episodesActivity = this.activity.get();
        if (episodesActivity != null) {
            episodesActivity.startActivity(intent);
        }
    }
}
