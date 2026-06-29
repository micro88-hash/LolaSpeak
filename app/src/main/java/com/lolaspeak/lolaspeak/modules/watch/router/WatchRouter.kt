package com.lolaspeak.lolaspeak.modules.watch.router;

import android.content.Intent;
import androidx.fragment.app.FragmentActivity;
import com.lolaspeak.lolaspeak.R;
import com.lolaspeak.lolaspeak.components.LockedContentHint;
import com.lolaspeak.lolaspeak.modules.achievement.activity.AchievementActivity;
import com.lolaspeak.lolaspeak.modules.achievement.model.AchievementItem;
import com.lolaspeak.lolaspeak.modules.inbox.activity.InboxActivity;
import com.lolaspeak.lolaspeak.modules.leaderboardresult.activity.LeaderboardResultActivity;
import com.lolaspeak.lolaspeak.modules.leaderboardresult.model.LeaderboardResultData;
import com.lolaspeak.lolaspeak.modules.main.activity.MainActivityInput;
import com.lolaspeak.lolaspeak.modules.profile.activity.ProfileActivity;
import com.lolaspeak.lolaspeak.modules.recent.activity.RecentActivity;
import com.lolaspeak.lolaspeak.modules.streakdaycompleted.activity.StreakDayCompletedActivity;
import com.lolaspeak.lolaspeak.modules.tips.activity.TipsActivity;
import com.lolaspeak.lolaspeak.modules.tips.model.TipsSource;
import com.lolaspeak.lolaspeak.modules.watch.fragment.WatchFragment;
import com.lolaspeak.lolaspeak.modules.watchlist.activity.WatchListActivity;
import com.lolaspeak.lolaspeak.modules.youtubelist.activity.YoutubeListActivity;
import com.lolaspeak.lolaspeak.modules.youtubevideo.activity.YoutubeVideoActivity;
import com.lolaspeak.lolaspeak.networking.model.streak.StreakProgress;
import com.lolaspeak.lolaspeak.networking.model.youtubevideo.YoutubeVideo;
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.model.Source;
import io.sentry.protocol.Request;
import java.lang.ref.WeakReference;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: WatchRouter.kt */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0016J\u0010\u0010\u000b\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\rH\u0016J\u0010\u0010\u000e\u001a\u00020\b2\u0006\u0010\u000f\u001a\u00020\rH\u0016J\u0010\u0010\u0010\u001a\u00020\b2\u0006\u0010\u0011\u001a\u00020\u0012H\u0016J\b\u0010\u0013\u001a\u00020\bH\u0016J\b\u0010\u0014\u001a\u00020\bH\u0016J\b\u0010\u0015\u001a\u00020\bH\u0016J\u0010\u0010\u0016\u001a\u00020\b2\u0006\u0010\u0017\u001a\u00020\u0018H\u0016J\u0010\u0010\u0019\u001a\u00020\b2\u0006\u0010\u001a\u001a\u00020\u001bH\u0016J\b\u0010\u001c\u001a\u00020\bH\u0016J\b\u0010\u001d\u001a\u00020\bH\u0016J\u0010\u0010\u001e\u001a\u00020\b2\u0006\u0010\u001f\u001a\u00020 H\u0016J\b\u0010!\u001a\u00020\bH\u0016R\u0014\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\""}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/watch/router/WatchRouter;", "Lcom/lolaspeak/lolaspeak/modules/watch/router/WatchRouterInput;", "fragment", "Ljava/lang/ref/WeakReference;", "Lcom/lolaspeak/lolaspeak/modules/watch/fragment/WatchFragment;", "<init>", "(Ljava/lang/ref/WeakReference;)V", "openPaywall", "", "source", "Lcom/lolaspeak/lolaspeak/services/analytics/mixpanel/model/Source;", "openWatchVideo", "tipId", "", "openWatchPack", "watchPackId", "openYoutubeVideo", "youtubeVideo", "Lcom/lolaspeak/lolaspeak/networking/model/youtubevideo/YoutubeVideo;", "openYoutubePack", "openRecent", "openInbox", "openAchievement", "achievement", "Lcom/lolaspeak/lolaspeak/modules/achievement/model/AchievementItem;", "openStreakDayCompleted", "streakProgress", "Lcom/lolaspeak/lolaspeak/networking/model/streak/StreakProgress;", "openLockedGiftContentHint", "openProfile", "openLeaderboardResult", "data", "Lcom/lolaspeak/lolaspeak/modules/leaderboardresult/model/LeaderboardResultData;", "openGiftPurchaseScreen", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class WatchRouter implements WatchRouterInput {
    private final WeakReference<WatchFragment> fragment;

    public WatchRouter(WeakReference<WatchFragment> fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.fragment = fragment;
    }

    @Override // com.lolaspeak.lolaspeak.modules.watch.router.WatchRouterInput
    public void openPaywall(Source source) {
        Intrinsics.checkNotNullParameter(source, "source");
        WatchFragment watchFragment = this.fragment.get();
        MainActivityInput mainActivityInput = (MainActivityInput) (watchFragment != null ? watchFragment.getActivity() : null);
        if (mainActivityInput == null) {
            return;
        }
        mainActivityInput.paywallRequestedFromChildFragment(source);
    }

    @Override // com.lolaspeak.lolaspeak.modules.watch.router.WatchRouterInput
    public void openWatchVideo(int tipId) {
        WatchFragment watchFragment = this.fragment.get();
        if (watchFragment != null) {
            Intent intent = new Intent(watchFragment.getActivity(), (Class<?>) TipsActivity.class);
            intent.putExtra("TIP_ID_EXTRA", tipId);
            intent.putExtra("ACTIVITY_SOURCE_EXTRA", Source.WATCH);
            intent.putExtra(TipsActivity.TIPS_SOURCE_EXTRA, TipsSource.WATCH_VIDEO);
            FragmentActivity activity = watchFragment.getActivity();
            if (activity != null) {
                activity.startActivity(intent);
            }
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.watch.router.WatchRouterInput
    public void openWatchPack(int watchPackId) {
        WatchFragment watchFragment = this.fragment.get();
        if (watchFragment != null) {
            Intent intent = new Intent(watchFragment.getActivity(), (Class<?>) WatchListActivity.class);
            intent.putExtra(WatchListActivity.WATCH_PACK_ID, watchPackId);
            FragmentActivity activity = watchFragment.getActivity();
            if (activity != null) {
                activity.startActivity(intent);
            }
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.watch.router.WatchRouterInput
    public void openYoutubeVideo(YoutubeVideo youtubeVideo) {
        Intrinsics.checkNotNullParameter(youtubeVideo, "youtubeVideo");
        WatchFragment watchFragment = this.fragment.get();
        if (watchFragment != null) {
            Intent intent = new Intent(watchFragment.getActivity(), (Class<?>) YoutubeVideoActivity.class);
            intent.putExtra(YoutubeVideoActivity.VIDEO_ID_EXTRA, youtubeVideo.getVideoId());
            intent.putExtra(YoutubeVideoActivity.VIDEO_COVER_EXTRA, youtubeVideo.getImage());
            FragmentActivity activity = watchFragment.getActivity();
            if (activity != null) {
                activity.startActivity(intent);
            }
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.watch.router.WatchRouterInput
    public void openYoutubePack() {
        WatchFragment watchFragment = this.fragment.get();
        if (watchFragment != null) {
            Intent intent = new Intent(watchFragment.getActivity(), (Class<?>) YoutubeListActivity.class);
            FragmentActivity activity = watchFragment.getActivity();
            if (activity != null) {
                activity.startActivity(intent);
            }
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.watch.router.WatchRouterInput
    public void openRecent() {
        WatchFragment watchFragment = this.fragment.get();
        if (watchFragment != null) {
            Intent intent = new Intent(watchFragment.getActivity(), (Class<?>) RecentActivity.class);
            FragmentActivity activity = watchFragment.getActivity();
            if (activity != null) {
                activity.startActivity(intent);
            }
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.watch.router.WatchRouterInput
    public void openInbox() {
        WatchFragment watchFragment = this.fragment.get();
        if (watchFragment != null) {
            Intent intent = new Intent(watchFragment.getActivity(), (Class<?>) InboxActivity.class);
            FragmentActivity activity = watchFragment.getActivity();
            if (activity != null) {
                activity.startActivity(intent);
            }
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.watch.router.WatchRouterInput
    public void openAchievement(AchievementItem achievement) {
        FragmentActivity activity;
        Intrinsics.checkNotNullParameter(achievement, "achievement");
        WatchFragment watchFragment = this.fragment.get();
        if (watchFragment == null || (activity = watchFragment.getActivity()) == null) {
            return;
        }
        Intent intent = new Intent(activity, (Class<?>) AchievementActivity.class);
        intent.putExtra(AchievementActivity.ACHIEVEMENT_ITEM_EXTRA, achievement);
        intent.putExtra(AchievementActivity.IS_NEW_ACHIEVEMENT_EXTRA, true);
        activity.startActivity(intent);
    }

    @Override // com.lolaspeak.lolaspeak.modules.watch.router.WatchRouterInput
    public void openStreakDayCompleted(StreakProgress streakProgress) {
        FragmentActivity activity;
        Intrinsics.checkNotNullParameter(streakProgress, "streakProgress");
        WatchFragment watchFragment = this.fragment.get();
        if (watchFragment == null || (activity = watchFragment.getActivity()) == null) {
            return;
        }
        Intent intent = new Intent(activity, (Class<?>) StreakDayCompletedActivity.class);
        intent.putExtra(StreakDayCompletedActivity.STREAK_PROGRESS_EXTRA, streakProgress);
        activity.startActivity(intent);
    }

    @Override // com.lolaspeak.lolaspeak.modules.watch.router.WatchRouterInput
    public void openLockedGiftContentHint() {
        WatchFragment watchFragment = this.fragment.get();
        if (watchFragment != null) {
            LockedContentHint.Companion.newInstance$default(LockedContentHint.INSTANCE, R.drawable.ic_gift_content_locked_glassy, R.string.screen_watch_modal_grow_your_streak, 0, 4, null).show(watchFragment.getParentFragmentManager(), LockedContentHint.TAG);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.watch.router.WatchRouterInput
    public void openProfile() {
        WatchFragment watchFragment = this.fragment.get();
        if (watchFragment != null) {
            Intent intent = new Intent(watchFragment.getActivity(), (Class<?>) ProfileActivity.class);
            FragmentActivity activity = watchFragment.getActivity();
            if (activity != null) {
                activity.startActivity(intent);
            }
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.watch.router.WatchRouterInput
    public void openLeaderboardResult(LeaderboardResultData data) {
        FragmentActivity activity;
        Intrinsics.checkNotNullParameter(data, "data");
        WatchFragment watchFragment = this.fragment.get();
        if (watchFragment == null || (activity = watchFragment.getActivity()) == null) {
            return;
        }
        Intent intent = new Intent(activity, (Class<?>) LeaderboardResultActivity.class);
        intent.putExtra(LeaderboardResultActivity.LEADERBOARD_RESULT_DATA_EXTRA, data);
        activity.startActivity(intent);
    }

    @Override // com.lolaspeak.lolaspeak.modules.watch.router.WatchRouterInput
    public void openGiftPurchaseScreen() {
        WatchFragment watchFragment = this.fragment.get();
        MainActivityInput mainActivityInput = (MainActivityInput) (watchFragment != null ? watchFragment.getActivity() : null);
        if (mainActivityInput == null) {
            return;
        }
        mainActivityInput.giftPurchaseRequestedFromChildFragment();
    }
}
