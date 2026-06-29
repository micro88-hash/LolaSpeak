package com.lolaspeak.lolaspeak.modules.courselist.router;

import android.content.Intent;
import com.lolaspeak.lolaspeak.modules.achievement.activity.AchievementActivity;
import com.lolaspeak.lolaspeak.modules.achievement.model.AchievementItem;
import com.lolaspeak.lolaspeak.modules.courselist.activity.CourseListActivity;
import com.lolaspeak.lolaspeak.modules.episodes.activity.EpisodesActivity;
import com.lolaspeak.lolaspeak.modules.streakdaycompleted.activity.StreakDayCompletedActivity;
import com.lolaspeak.lolaspeak.networking.model.streak.StreakProgress;
import java.lang.ref.WeakReference;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: CourseListRouter.kt */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\b\u0010\u0007\u001a\u00020\bH\u0016J\u0010\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\u000bH\u0016J\u0010\u0010\f\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\u000eH\u0016J\u0010\u0010\u000f\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\u0011H\u0016R\u0014\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/courselist/router/CourseListRouter;", "Lcom/lolaspeak/lolaspeak/modules/courselist/router/CourseListRouterInput;", "activity", "Ljava/lang/ref/WeakReference;", "Lcom/lolaspeak/lolaspeak/modules/courselist/activity/CourseListActivity;", "<init>", "(Ljava/lang/ref/WeakReference;)V", "close", "", "openCourse", "courseId", "", "openAchievement", "achievement", "Lcom/lolaspeak/lolaspeak/modules/achievement/model/AchievementItem;", "openStreakDayCompleted", "streakProgress", "Lcom/lolaspeak/lolaspeak/networking/model/streak/StreakProgress;", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class CourseListRouter implements CourseListRouterInput {
    private final WeakReference<CourseListActivity> activity;

    public CourseListRouter(WeakReference<CourseListActivity> activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.activity = activity;
    }

    @Override // com.lolaspeak.lolaspeak.modules.courselist.router.CourseListRouterInput
    public void close() {
        CourseListActivity courseListActivity = this.activity.get();
        if (courseListActivity != null) {
            courseListActivity.finish();
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.courselist.router.CourseListRouterInput
    public void openCourse(int courseId) {
        CourseListActivity courseListActivity = this.activity.get();
        if (courseListActivity != null) {
            Intent intent = new Intent(courseListActivity, (Class<?>) EpisodesActivity.class);
            intent.putExtra(EpisodesActivity.COURSE_ID_EXTRA, courseId);
            courseListActivity.startActivity(intent);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.courselist.router.CourseListRouterInput
    public void openAchievement(AchievementItem achievement) {
        Intrinsics.checkNotNullParameter(achievement, "achievement");
        CourseListActivity courseListActivity = this.activity.get();
        if (courseListActivity != null) {
            Intent intent = new Intent(courseListActivity, (Class<?>) AchievementActivity.class);
            intent.putExtra(AchievementActivity.ACHIEVEMENT_ITEM_EXTRA, achievement);
            intent.putExtra(AchievementActivity.IS_NEW_ACHIEVEMENT_EXTRA, true);
            courseListActivity.startActivity(intent);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.courselist.router.CourseListRouterInput
    public void openStreakDayCompleted(StreakProgress streakProgress) {
        Intrinsics.checkNotNullParameter(streakProgress, "streakProgress");
        CourseListActivity courseListActivity = this.activity.get();
        if (courseListActivity != null) {
            Intent intent = new Intent(courseListActivity, (Class<?>) StreakDayCompletedActivity.class);
            intent.putExtra(StreakDayCompletedActivity.STREAK_PROGRESS_EXTRA, streakProgress);
            courseListActivity.startActivity(intent);
        }
    }
}
