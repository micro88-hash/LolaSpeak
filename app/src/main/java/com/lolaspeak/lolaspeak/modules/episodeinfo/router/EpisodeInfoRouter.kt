package com.lolaspeak.lolaspeak.modules.episodeinfo.router;

import android.content.Intent;
import com.lolaspeak.lolaspeak.modules.achievement.activity.AchievementActivity;
import com.lolaspeak.lolaspeak.modules.achievement.model.AchievementItem;
import com.lolaspeak.lolaspeak.modules.episodeinfo.activity.EpisodeInfoActivity;
import com.lolaspeak.lolaspeak.modules.feedback.fragment.FeedbackFragment;
import com.lolaspeak.lolaspeak.modules.feedback.model.FeedbackDialogKind;
import com.lolaspeak.lolaspeak.modules.practice.activity.PracticeActivity;
import com.lolaspeak.lolaspeak.modules.pronunciation.activity.PronunciationActivity;
import com.lolaspeak.lolaspeak.modules.review.activity.ReviewActivity;
import com.lolaspeak.lolaspeak.modules.streakdaycompleted.activity.StreakDayCompletedActivity;
import com.lolaspeak.lolaspeak.modules.tips.activity.TipsActivity;
import com.lolaspeak.lolaspeak.modules.tips.model.TipsSource;
import com.lolaspeak.lolaspeak.networking.model.episodeinfo.EpisodeInfoData;
import com.lolaspeak.lolaspeak.networking.model.streak.StreakProgress;
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.model.EpisodeMode;
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.model.Source;
import java.lang.ref.WeakReference;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: EpisodeInfoRouter.kt */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0018\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fH\u0016J\u0010\u0010\r\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0016J\u0010\u0010\u000e\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0016J\u0010\u0010\u000f\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\u0011H\u0016J\b\u0010\u0012\u001a\u00020\bH\u0016J\u0010\u0010\u0013\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0016J\u0010\u0010\u0014\u001a\u00020\b2\u0006\u0010\u0015\u001a\u00020\u0016H\u0016J\u0010\u0010\u0017\u001a\u00020\b2\u0006\u0010\u0018\u001a\u00020\u0019H\u0016J \u0010\u001a\u001a\u00020\b2\u0006\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u001d\u001a\u00020\nH\u0016R\u0014\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001e"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/episodeinfo/router/EpisodeInfoRouter;", "Lcom/lolaspeak/lolaspeak/modules/episodeinfo/router/EpisodeInfoRouterInput;", "activity", "Ljava/lang/ref/WeakReference;", "Lcom/lolaspeak/lolaspeak/modules/episodeinfo/activity/EpisodeInfoActivity;", "<init>", "(Ljava/lang/ref/WeakReference;)V", "openPractice", "", "episodeId", "", "source", "Lcom/lolaspeak/lolaspeak/services/analytics/mixpanel/model/Source;", "openTips", "openOscar", "openReview", "episode", "Lcom/lolaspeak/lolaspeak/networking/model/episodeinfo/EpisodeInfoData;", "close", "openPronunciation", "openAchievement", "item", "Lcom/lolaspeak/lolaspeak/modules/achievement/model/AchievementItem;", "openStreakDayCompleted", "streakProgress", "Lcom/lolaspeak/lolaspeak/networking/model/streak/StreakProgress;", "openFeedbackModal", "dialogKind", "Lcom/lolaspeak/lolaspeak/modules/feedback/model/FeedbackDialogKind;", "courseId", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class EpisodeInfoRouter implements EpisodeInfoRouterInput {
    private final WeakReference<EpisodeInfoActivity> activity;

    public EpisodeInfoRouter(WeakReference<EpisodeInfoActivity> activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.activity = activity;
    }

    @Override // com.lolaspeak.lolaspeak.modules.episodeinfo.router.EpisodeInfoRouterInput
    public void openPractice(int episodeId, Source source) {
        Intrinsics.checkNotNullParameter(source, "source");
        Intent intent = new Intent(this.activity.get(), (Class<?>) PracticeActivity.class);
        intent.putExtra("EPISODE_ID_EXTRA", episodeId);
        intent.putExtra(PracticeActivity.NON_PAUSE_MODE_EXTRA, false);
        intent.putExtra("ACTIVITY_SOURCE_EXTRA", source);
        EpisodeInfoActivity episodeInfoActivity = this.activity.get();
        if (episodeInfoActivity != null) {
            episodeInfoActivity.startActivity(intent);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.episodeinfo.router.EpisodeInfoRouterInput
    public void openTips(int episodeId) {
        if (this.activity.get() == null) {
            return;
        }
        Intent intent = new Intent(this.activity.get(), (Class<?>) TipsActivity.class);
        intent.putExtra("EPISODE_ID_EXTRA", episodeId);
        intent.putExtra("ACTIVITY_SOURCE_EXTRA", Source.EPISODE_INFO);
        intent.putExtra(TipsActivity.TIPS_SOURCE_EXTRA, TipsSource.EPISODE_TIPS);
        EpisodeInfoActivity episodeInfoActivity = this.activity.get();
        if (episodeInfoActivity != null) {
            episodeInfoActivity.startActivity(intent);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.episodeinfo.router.EpisodeInfoRouterInput
    public void openOscar(int episodeId) {
        Intent intent = new Intent(this.activity.get(), (Class<?>) PracticeActivity.class);
        intent.putExtra("EPISODE_ID_EXTRA", episodeId);
        intent.putExtra(PracticeActivity.NON_PAUSE_MODE_EXTRA, true);
        intent.putExtra("ACTIVITY_SOURCE_EXTRA", Source.EPISODE_INFO);
        EpisodeInfoActivity episodeInfoActivity = this.activity.get();
        if (episodeInfoActivity != null) {
            episodeInfoActivity.startActivity(intent);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.episodeinfo.router.EpisodeInfoRouterInput
    public void openReview(EpisodeInfoData episode) {
        Intrinsics.checkNotNullParameter(episode, "episode");
        Intent intent = new Intent(this.activity.get(), (Class<?>) ReviewActivity.class);
        intent.putExtra(ReviewActivity.EPISODE_EXTRA, episode);
        intent.putExtra("ACTIVITY_SOURCE_EXTRA", Source.EPISODE_INFO);
        intent.putExtra(ReviewActivity.EPISODE_MODE_EXTRA, EpisodeMode.UNKNOWN);
        EpisodeInfoActivity episodeInfoActivity = this.activity.get();
        if (episodeInfoActivity != null) {
            episodeInfoActivity.startActivity(intent);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.episodeinfo.router.EpisodeInfoRouterInput
    public void close() {
        EpisodeInfoActivity episodeInfoActivity = this.activity.get();
        if (episodeInfoActivity != null) {
            episodeInfoActivity.finish();
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.episodeinfo.router.EpisodeInfoRouterInput
    public void openPronunciation(int episodeId) {
        Intent intent = new Intent(this.activity.get(), (Class<?>) PronunciationActivity.class);
        intent.putExtra("EPISODE_ID_EXTRA", episodeId);
        intent.putExtra("ACTIVITY_SOURCE_EXTRA", Source.EPISODE_INFO);
        EpisodeInfoActivity episodeInfoActivity = this.activity.get();
        if (episodeInfoActivity != null) {
            episodeInfoActivity.startActivity(intent);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.episodeinfo.router.EpisodeInfoRouterInput
    public void openAchievement(AchievementItem item) {
        Intrinsics.checkNotNullParameter(item, "item");
        EpisodeInfoActivity episodeInfoActivity = this.activity.get();
        if (episodeInfoActivity != null) {
            Intent intent = new Intent(episodeInfoActivity, (Class<?>) AchievementActivity.class);
            intent.putExtra(AchievementActivity.ACHIEVEMENT_ITEM_EXTRA, item);
            intent.putExtra(AchievementActivity.IS_NEW_ACHIEVEMENT_EXTRA, true);
            episodeInfoActivity.startActivity(intent);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.episodeinfo.router.EpisodeInfoRouterInput
    public void openStreakDayCompleted(StreakProgress streakProgress) {
        Intrinsics.checkNotNullParameter(streakProgress, "streakProgress");
        EpisodeInfoActivity episodeInfoActivity = this.activity.get();
        if (episodeInfoActivity != null) {
            Intent intent = new Intent(episodeInfoActivity, (Class<?>) StreakDayCompletedActivity.class);
            intent.putExtra(StreakDayCompletedActivity.STREAK_PROGRESS_EXTRA, streakProgress);
            episodeInfoActivity.startActivity(intent);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.episodeinfo.router.EpisodeInfoRouterInput
    public void openFeedbackModal(FeedbackDialogKind dialogKind, int episodeId, int courseId) {
        Intrinsics.checkNotNullParameter(dialogKind, "dialogKind");
        EpisodeInfoActivity episodeInfoActivity = this.activity.get();
        if (episodeInfoActivity != null) {
            FeedbackFragment.Companion.newInstance$default(FeedbackFragment.INSTANCE, dialogKind, Integer.valueOf(episodeId), Integer.valueOf(courseId), null, null, null, null, null, null, null, null, null, 4088, null).show(episodeInfoActivity.getSupportFragmentManager(), FeedbackFragment.TAG);
        }
    }
}
