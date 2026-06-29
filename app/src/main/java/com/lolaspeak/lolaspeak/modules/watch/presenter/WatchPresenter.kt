package com.lolaspeak.lolaspeak.modules.watch.presenter;

import com.lolaspeak.lolaspeak.modules.achievement.model.AchievementItem;
import com.lolaspeak.lolaspeak.modules.leaderboardresult.model.LeaderboardResultData;
import com.lolaspeak.lolaspeak.modules.watch.fragment.WatchFragmentInput;
import com.lolaspeak.lolaspeak.modules.watch.model.WatchPackItem;
import com.lolaspeak.lolaspeak.networking.model.streak.StreakProgress;
import com.lolaspeak.lolaspeak.networking.model.watchpacks.RecommendedWatchVideo;
import com.lolaspeak.lolaspeak.networking.model.youtubevideo.YoutubeVideo;
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.model.Source;
import io.sentry.protocol.Request;
import java.lang.ref.WeakReference;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: WatchPresenter.kt */
@Metadata(d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0016J\u0010\u0010\u000b\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\rH\u0016J$\u0010\u000e\u001a\u00020\b2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00110\u00102\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00130\u0010H\u0016J\u0010\u0010\u0014\u001a\u00020\b2\u0006\u0010\u0015\u001a\u00020\u0016H\u0016J\u0010\u0010\u0017\u001a\u00020\b2\u0006\u0010\u0018\u001a\u00020\u0016H\u0016J\u0010\u0010\u0019\u001a\u00020\b2\u0006\u0010\u001a\u001a\u00020\u001bH\u0016J\b\u0010\u001c\u001a\u00020\bH\u0016J\b\u0010\u001d\u001a\u00020\bH\u0016J\b\u0010\u001e\u001a\u00020\bH\u0016J\u0010\u0010\u001f\u001a\u00020\b2\u0006\u0010 \u001a\u00020!H\u0016J\b\u0010\"\u001a\u00020\bH\u0016J\u0010\u0010#\u001a\u00020\b2\u0006\u0010$\u001a\u00020%H\u0016J\b\u0010&\u001a\u00020\bH\u0016J\u0010\u0010'\u001a\u00020\b2\u0006\u0010(\u001a\u00020)H\u0016J\b\u0010*\u001a\u00020\bH\u0016R\u0014\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006+"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/watch/presenter/WatchPresenter;", "Lcom/lolaspeak/lolaspeak/modules/watch/presenter/WatchPresenterInput;", "fragment", "Ljava/lang/ref/WeakReference;", "Lcom/lolaspeak/lolaspeak/modules/watch/fragment/WatchFragmentInput;", "<init>", "(Ljava/lang/ref/WeakReference;)V", "presentPaywall", "", "source", "Lcom/lolaspeak/lolaspeak/services/analytics/mixpanel/model/Source;", "presentLoaderState", "visible", "", "presentWatchList", "watchPackItems", "", "Lcom/lolaspeak/lolaspeak/modules/watch/model/WatchPackItem;", "recommendedWatchVideos", "Lcom/lolaspeak/lolaspeak/networking/model/watchpacks/RecommendedWatchVideo;", "presentWatchVideo", "tipId", "", "presentWatchPack", "watchPackId", "presentYoutubeVideo", "youtubeVideo", "Lcom/lolaspeak/lolaspeak/networking/model/youtubevideo/YoutubeVideo;", "presentYoutubePack", "presentRecent", "presentInbox", "presentAchievement", "achievement", "Lcom/lolaspeak/lolaspeak/modules/achievement/model/AchievementItem;", "presentLockedGiftContentHint", "presentStreakDayCompleted", "streakProgress", "Lcom/lolaspeak/lolaspeak/networking/model/streak/StreakProgress;", "presentProfile", "presentLeaderboardResult", "data", "Lcom/lolaspeak/lolaspeak/modules/leaderboardresult/model/LeaderboardResultData;", "presentGiftPurchaseScreen", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class WatchPresenter implements WatchPresenterInput {
    private final WeakReference<WatchFragmentInput> fragment;

    public WatchPresenter(WeakReference<WatchFragmentInput> fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.fragment = fragment;
    }

    @Override // com.lolaspeak.lolaspeak.modules.watch.presenter.WatchPresenterInput
    public void presentPaywall(Source source) {
        Intrinsics.checkNotNullParameter(source, "source");
        WatchFragmentInput watchFragmentInput = this.fragment.get();
        if (watchFragmentInput != null) {
            watchFragmentInput.displayPaywall(source);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.watch.presenter.WatchPresenterInput
    public void presentLoaderState(boolean visible) {
        WatchFragmentInput watchFragmentInput = this.fragment.get();
        if (watchFragmentInput != null) {
            watchFragmentInput.displayLoaderState(visible);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.watch.presenter.WatchPresenterInput
    public void presentWatchList(List<WatchPackItem> watchPackItems, List<RecommendedWatchVideo> recommendedWatchVideos) {
        Intrinsics.checkNotNullParameter(watchPackItems, "watchPackItems");
        Intrinsics.checkNotNullParameter(recommendedWatchVideos, "recommendedWatchVideos");
        WatchFragmentInput watchFragmentInput = this.fragment.get();
        if (watchFragmentInput != null) {
            watchFragmentInput.displayWatchList(watchPackItems, recommendedWatchVideos);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.watch.presenter.WatchPresenterInput
    public void presentWatchVideo(int tipId) {
        WatchFragmentInput watchFragmentInput = this.fragment.get();
        if (watchFragmentInput != null) {
            watchFragmentInput.displayWatchVideo(tipId);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.watch.presenter.WatchPresenterInput
    public void presentWatchPack(int watchPackId) {
        WatchFragmentInput watchFragmentInput = this.fragment.get();
        if (watchFragmentInput != null) {
            watchFragmentInput.displayWatchPack(watchPackId);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.watch.presenter.WatchPresenterInput
    public void presentYoutubeVideo(YoutubeVideo youtubeVideo) {
        Intrinsics.checkNotNullParameter(youtubeVideo, "youtubeVideo");
        WatchFragmentInput watchFragmentInput = this.fragment.get();
        if (watchFragmentInput != null) {
            watchFragmentInput.displayYoutubeVideo(youtubeVideo);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.watch.presenter.WatchPresenterInput
    public void presentYoutubePack() {
        WatchFragmentInput watchFragmentInput = this.fragment.get();
        if (watchFragmentInput != null) {
            watchFragmentInput.displayYoutubePack();
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.watch.presenter.WatchPresenterInput
    public void presentRecent() {
        WatchFragmentInput watchFragmentInput = this.fragment.get();
        if (watchFragmentInput != null) {
            watchFragmentInput.displayRecent();
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.watch.presenter.WatchPresenterInput
    public void presentInbox() {
        WatchFragmentInput watchFragmentInput = this.fragment.get();
        if (watchFragmentInput != null) {
            watchFragmentInput.displayInbox();
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.watch.presenter.WatchPresenterInput
    public void presentAchievement(AchievementItem achievement) {
        Intrinsics.checkNotNullParameter(achievement, "achievement");
        WatchFragmentInput watchFragmentInput = this.fragment.get();
        if (watchFragmentInput != null) {
            watchFragmentInput.displayAchievement(achievement);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.watch.presenter.WatchPresenterInput
    public void presentLockedGiftContentHint() {
        WatchFragmentInput watchFragmentInput = this.fragment.get();
        if (watchFragmentInput != null) {
            watchFragmentInput.displayLockedGiftContentHint();
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.watch.presenter.WatchPresenterInput
    public void presentStreakDayCompleted(StreakProgress streakProgress) {
        Intrinsics.checkNotNullParameter(streakProgress, "streakProgress");
        WatchFragmentInput watchFragmentInput = this.fragment.get();
        if (watchFragmentInput != null) {
            watchFragmentInput.displayStreakDayCompleted(streakProgress);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.watch.presenter.WatchPresenterInput
    public void presentProfile() {
        WatchFragmentInput watchFragmentInput = this.fragment.get();
        if (watchFragmentInput != null) {
            watchFragmentInput.displayProfile();
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.watch.presenter.WatchPresenterInput
    public void presentLeaderboardResult(LeaderboardResultData data) {
        Intrinsics.checkNotNullParameter(data, "data");
        WatchFragmentInput watchFragmentInput = this.fragment.get();
        if (watchFragmentInput != null) {
            watchFragmentInput.displayLeaderboardResult(data);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.watch.presenter.WatchPresenterInput
    public void presentGiftPurchaseScreen() {
        WatchFragmentInput watchFragmentInput = this.fragment.get();
        if (watchFragmentInput != null) {
            watchFragmentInput.displayGiftPurchaseScreen();
        }
    }
}
