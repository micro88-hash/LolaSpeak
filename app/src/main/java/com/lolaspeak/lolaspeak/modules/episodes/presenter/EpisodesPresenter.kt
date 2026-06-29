package com.lolaspeak.lolaspeak.modules.episodes.presenter;

import com.lolaspeak.lolaspeak.modules.achievement.model.AchievementItem;
import com.lolaspeak.lolaspeak.modules.episodes.activity.EpisodesActivityInput;
import com.lolaspeak.lolaspeak.networking.model.episodes.CourseData;
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.model.Source;
import java.lang.ref.WeakReference;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: EpisodesPresenter.kt */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0016J\u0010\u0010\u000b\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\rH\u0016J\b\u0010\u000e\u001a\u00020\bH\u0016J\u0010\u0010\u000f\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\u0011H\u0016J0\u0010\u0012\u001a\u00020\b2\u0006\u0010\u0013\u001a\u00020\r2\u0006\u0010\u0014\u001a\u00020\u00112\u0006\u0010\u0015\u001a\u00020\u00112\u0006\u0010\u0016\u001a\u00020\r2\u0006\u0010\u0017\u001a\u00020\rH\u0016J\u0018\u0010\u0018\u001a\u00020\b2\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u001cH\u0016J\u0018\u0010\u001d\u001a\u00020\b2\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u001cH\u0016J\u0010\u0010\u001e\u001a\u00020\b2\u0006\u0010\u001f\u001a\u00020\nH\u0016J\u0010\u0010 \u001a\u00020\b2\u0006\u0010!\u001a\u00020\"H\u0016R\u0014\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006#"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/episodes/presenter/EpisodesPresenter;", "Lcom/lolaspeak/lolaspeak/modules/episodes/presenter/EpisodesPresenterInput;", "activity", "Ljava/lang/ref/WeakReference;", "Lcom/lolaspeak/lolaspeak/modules/episodes/activity/EpisodesActivityInput;", "<init>", "(Ljava/lang/ref/WeakReference;)V", "presentInitialData", "", "course", "Lcom/lolaspeak/lolaspeak/networking/model/episodes/CourseData;", "presentLoaderState", "visible", "", "closeActivity", "presentEpisodeInfo", "episodeId", "", "presentOscarModal", "oscarModeUnlocked", "episodesOscarModeCountTotal", "episodesCount", "hasOscar", "isWidget", "presentPaywall", "source", "Lcom/lolaspeak/lolaspeak/services/analytics/mixpanel/model/Source;", "episodeName", "", "presentWinbackOffer", "presentMoreAboutCourseActivity", "courseData", "presentLoscarAward", "loscarAwardItem", "Lcom/lolaspeak/lolaspeak/modules/achievement/model/AchievementItem;", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class EpisodesPresenter implements EpisodesPresenterInput {
    private final WeakReference<EpisodesActivityInput> activity;

    public EpisodesPresenter(WeakReference<EpisodesActivityInput> activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.activity = activity;
    }

    @Override // com.lolaspeak.lolaspeak.modules.episodes.presenter.EpisodesPresenterInput
    public void presentInitialData(CourseData course) {
        Intrinsics.checkNotNullParameter(course, "course");
        EpisodesActivityInput episodesActivityInput = this.activity.get();
        if (episodesActivityInput != null) {
            episodesActivityInput.displayInitialData(course);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.episodes.presenter.EpisodesPresenterInput
    public void presentLoaderState(boolean visible) {
        EpisodesActivityInput episodesActivityInput = this.activity.get();
        if (episodesActivityInput != null) {
            episodesActivityInput.displayLoaderState(visible);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.episodes.presenter.EpisodesPresenterInput
    public void closeActivity() {
        EpisodesActivityInput episodesActivityInput = this.activity.get();
        if (episodesActivityInput != null) {
            episodesActivityInput.closeActivity();
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.episodes.presenter.EpisodesPresenterInput
    public void presentEpisodeInfo(int episodeId) {
        EpisodesActivityInput episodesActivityInput = this.activity.get();
        if (episodesActivityInput != null) {
            episodesActivityInput.displayEpisodeInfo(episodeId);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.episodes.presenter.EpisodesPresenterInput
    public void presentOscarModal(boolean oscarModeUnlocked, int episodesOscarModeCountTotal, int episodesCount, boolean hasOscar, boolean isWidget) {
        boolean z;
        EpisodesActivityInput episodesActivityInput = this.activity.get();
        if (episodesActivityInput != null) {
            z = hasOscar;
            episodesActivityInput.displayOscarModal(oscarModeUnlocked, episodesOscarModeCountTotal, episodesCount, z, isWidget);
        } else {
            z = hasOscar;
        }
        if (z || episodesOscarModeCountTotal > 0 || oscarModeUnlocked) {
            EpisodesActivityInput episodesActivityInput2 = this.activity.get();
            if (episodesActivityInput2 != null) {
                episodesActivityInput2.setEpisodeListPadding(128);
                return;
            }
            return;
        }
        EpisodesActivityInput episodesActivityInput3 = this.activity.get();
        if (episodesActivityInput3 != null) {
            episodesActivityInput3.setEpisodeListPadding(24);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.episodes.presenter.EpisodesPresenterInput
    public void presentPaywall(Source source, String episodeName) {
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(episodeName, "episodeName");
        EpisodesActivityInput episodesActivityInput = this.activity.get();
        if (episodesActivityInput != null) {
            episodesActivityInput.displayPaywall(source, episodeName);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.episodes.presenter.EpisodesPresenterInput
    public void presentWinbackOffer(Source source, String episodeName) {
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(episodeName, "episodeName");
        EpisodesActivityInput episodesActivityInput = this.activity.get();
        if (episodesActivityInput != null) {
            episodesActivityInput.displayWinbackOffer(source, episodeName);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.episodes.presenter.EpisodesPresenterInput
    public void presentMoreAboutCourseActivity(CourseData courseData) {
        Intrinsics.checkNotNullParameter(courseData, "courseData");
        EpisodesActivityInput episodesActivityInput = this.activity.get();
        if (episodesActivityInput != null) {
            episodesActivityInput.openMoreAboutCourseActivity(courseData);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.episodes.presenter.EpisodesPresenterInput
    public void presentLoscarAward(AchievementItem loscarAwardItem) {
        Intrinsics.checkNotNullParameter(loscarAwardItem, "loscarAwardItem");
        EpisodesActivityInput episodesActivityInput = this.activity.get();
        if (episodesActivityInput != null) {
            episodesActivityInput.displayLoscarAward(loscarAwardItem);
        }
    }
}
