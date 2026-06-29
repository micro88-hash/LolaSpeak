package com.lolaspeak.lolaspeak.modules.watch.presenter;

import com.lolaspeak.lolaspeak.modules.achievement.model.AchievementItem;
import com.lolaspeak.lolaspeak.modules.leaderboardresult.model.LeaderboardResultData;
import com.lolaspeak.lolaspeak.modules.watch.model.WatchPackItem;
import com.lolaspeak.lolaspeak.networking.model.streak.StreakProgress;
import com.lolaspeak.lolaspeak.networking.model.watchpacks.RecommendedWatchVideo;
import com.lolaspeak.lolaspeak.networking.model.youtubevideo.YoutubeVideo;
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.model.Source;
import java.util.List;
import kotlin.Metadata;

/* compiled from: WatchPresenterInput.kt */
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\bH&J$\u0010\t\u001a\u00020\u00032\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000e0\u000bH&J\u0010\u0010\u000f\u001a\u00020\u00032\u0006\u0010\u0010\u001a\u00020\u0011H&J\u0010\u0010\u0012\u001a\u00020\u00032\u0006\u0010\u0013\u001a\u00020\u0011H&J\u0010\u0010\u0014\u001a\u00020\u00032\u0006\u0010\u0015\u001a\u00020\u0016H&J\b\u0010\u0017\u001a\u00020\u0003H&J\b\u0010\u0018\u001a\u00020\u0003H&J\b\u0010\u0019\u001a\u00020\u0003H&J\u0010\u0010\u001a\u001a\u00020\u00032\u0006\u0010\u001b\u001a\u00020\u001cH&J\b\u0010\u001d\u001a\u00020\u0003H&J\u0010\u0010\u001e\u001a\u00020\u00032\u0006\u0010\u001f\u001a\u00020 H&J\b\u0010!\u001a\u00020\u0003H&J\u0010\u0010\"\u001a\u00020\u00032\u0006\u0010#\u001a\u00020$H&J\b\u0010%\u001a\u00020\u0003H&¨\u0006&À\u0006\u0003"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/watch/presenter/WatchPresenterInput;", "", "presentPaywall", "", "source", "Lcom/lolaspeak/lolaspeak/services/analytics/mixpanel/model/Source;", "presentLoaderState", "visible", "", "presentWatchList", "watchPackItems", "", "Lcom/lolaspeak/lolaspeak/modules/watch/model/WatchPackItem;", "recommendedWatchVideos", "Lcom/lolaspeak/lolaspeak/networking/model/watchpacks/RecommendedWatchVideo;", "presentWatchVideo", "tipId", "", "presentWatchPack", "watchPackId", "presentYoutubeVideo", "youtubeVideo", "Lcom/lolaspeak/lolaspeak/networking/model/youtubevideo/YoutubeVideo;", "presentYoutubePack", "presentRecent", "presentInbox", "presentAchievement", "achievement", "Lcom/lolaspeak/lolaspeak/modules/achievement/model/AchievementItem;", "presentLockedGiftContentHint", "presentStreakDayCompleted", "streakProgress", "Lcom/lolaspeak/lolaspeak/networking/model/streak/StreakProgress;", "presentProfile", "presentLeaderboardResult", "data", "Lcom/lolaspeak/lolaspeak/modules/leaderboardresult/model/LeaderboardResultData;", "presentGiftPurchaseScreen", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public interface WatchPresenterInput {
    void presentAchievement(AchievementItem achievement);

    void presentGiftPurchaseScreen();

    void presentInbox();

    void presentLeaderboardResult(LeaderboardResultData data);

    void presentLoaderState(boolean visible);

    void presentLockedGiftContentHint();

    void presentPaywall(Source source);

    void presentProfile();

    void presentRecent();

    void presentStreakDayCompleted(StreakProgress streakProgress);

    void presentWatchList(List<WatchPackItem> watchPackItems, List<RecommendedWatchVideo> recommendedWatchVideos);

    void presentWatchPack(int watchPackId);

    void presentWatchVideo(int tipId);

    void presentYoutubePack();

    void presentYoutubeVideo(YoutubeVideo youtubeVideo);
}
