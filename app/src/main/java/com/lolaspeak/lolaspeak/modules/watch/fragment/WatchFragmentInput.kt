package com.lolaspeak.lolaspeak.modules.watch.fragment;

import com.lolaspeak.lolaspeak.modules.achievement.model.AchievementItem;
import com.lolaspeak.lolaspeak.modules.leaderboardresult.model.LeaderboardResultData;
import com.lolaspeak.lolaspeak.modules.watch.model.WatchPackItem;
import com.lolaspeak.lolaspeak.networking.model.streak.StreakProgress;
import com.lolaspeak.lolaspeak.networking.model.watchpacks.RecommendedWatchVideo;
import com.lolaspeak.lolaspeak.networking.model.youtubevideo.YoutubeVideo;
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.model.Source;
import java.util.List;
import kotlin.Metadata;

/* compiled from: WatchFragmentInput.kt */
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\bH&J$\u0010\t\u001a\u00020\u00032\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000e0\u000bH&J\u0010\u0010\u000f\u001a\u00020\u00032\u0006\u0010\u0010\u001a\u00020\u0011H&J\u0010\u0010\u0012\u001a\u00020\u00032\u0006\u0010\u0013\u001a\u00020\u0011H&J\u0010\u0010\u0014\u001a\u00020\u00032\u0006\u0010\u0015\u001a\u00020\u0016H&J\b\u0010\u0017\u001a\u00020\u0003H&J\b\u0010\u0018\u001a\u00020\u0003H&J\b\u0010\u0019\u001a\u00020\u0003H&J\u0010\u0010\u001a\u001a\u00020\u00032\u0006\u0010\u001b\u001a\u00020\u001cH&J\b\u0010\u001d\u001a\u00020\u0003H&J\u0010\u0010\u001e\u001a\u00020\u00032\u0006\u0010\u001f\u001a\u00020 H&J\b\u0010!\u001a\u00020\u0003H&J\b\u0010\"\u001a\u00020\u0003H&J\u0010\u0010#\u001a\u00020\u00032\u0006\u0010$\u001a\u00020%H&J\b\u0010&\u001a\u00020\u0003H&¨\u0006'À\u0006\u0003"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/watch/fragment/WatchFragmentInput;", "", "displayPaywall", "", "source", "Lcom/lolaspeak/lolaspeak/services/analytics/mixpanel/model/Source;", "displayLoaderState", "visible", "", "displayWatchList", "watchPackItems", "", "Lcom/lolaspeak/lolaspeak/modules/watch/model/WatchPackItem;", "recommendedWatchVideos", "Lcom/lolaspeak/lolaspeak/networking/model/watchpacks/RecommendedWatchVideo;", "displayWatchVideo", "tipId", "", "displayWatchPack", "watchPackId", "displayYoutubeVideo", "youtubeVideo", "Lcom/lolaspeak/lolaspeak/networking/model/youtubevideo/YoutubeVideo;", "displayYoutubePack", "displayRecent", "displayInbox", "displayAchievement", "achievement", "Lcom/lolaspeak/lolaspeak/modules/achievement/model/AchievementItem;", "displayLockedGiftContentHint", "displayStreakDayCompleted", "streakProgress", "Lcom/lolaspeak/lolaspeak/networking/model/streak/StreakProgress;", "scrollToTop", "displayProfile", "displayLeaderboardResult", "data", "Lcom/lolaspeak/lolaspeak/modules/leaderboardresult/model/LeaderboardResultData;", "displayGiftPurchaseScreen", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public interface WatchFragmentInput {
    void displayAchievement(AchievementItem achievement);

    void displayGiftPurchaseScreen();

    void displayInbox();

    void displayLeaderboardResult(LeaderboardResultData data);

    void displayLoaderState(boolean visible);

    void displayLockedGiftContentHint();

    void displayPaywall(Source source);

    void displayProfile();

    void displayRecent();

    void displayStreakDayCompleted(StreakProgress streakProgress);

    void displayWatchList(List<WatchPackItem> watchPackItems, List<RecommendedWatchVideo> recommendedWatchVideos);

    void displayWatchPack(int watchPackId);

    void displayWatchVideo(int tipId);

    void displayYoutubePack();

    void displayYoutubeVideo(YoutubeVideo youtubeVideo);

    void scrollToTop();
}
