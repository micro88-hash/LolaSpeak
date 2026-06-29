package com.lolaspeak.lolaspeak.modules.courselist.presenter;

import com.lolaspeak.lolaspeak.modules.achievement.model.AchievementItem;
import com.lolaspeak.lolaspeak.modules.courselist.activity.CourseListActivityInput;
import com.lolaspeak.lolaspeak.networking.model.speak.Course;
import com.lolaspeak.lolaspeak.networking.model.streak.StreakProgress;
import java.lang.ref.WeakReference;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: CourseListPresenter.kt */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\b\u0010\u0007\u001a\u00020\bH\u0016J\u0010\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\u000bH\u0016J\u0016\u0010\f\u001a\u00020\b2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000eH\u0016J\u0010\u0010\u0010\u001a\u00020\b2\u0006\u0010\u0011\u001a\u00020\u0012H\u0016J\u0010\u0010\u0013\u001a\u00020\b2\u0006\u0010\u0014\u001a\u00020\u0015H\u0016R\u0014\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0016"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/courselist/presenter/CourseListPresenter;", "Lcom/lolaspeak/lolaspeak/modules/courselist/presenter/CourseListPresenterInput;", "activity", "Ljava/lang/ref/WeakReference;", "Lcom/lolaspeak/lolaspeak/modules/courselist/activity/CourseListActivityInput;", "<init>", "(Ljava/lang/ref/WeakReference;)V", "close", "", "presentCourse", "courseId", "", "presentCourseList", "courses", "", "Lcom/lolaspeak/lolaspeak/networking/model/speak/Course;", "presentAchievement", "achievement", "Lcom/lolaspeak/lolaspeak/modules/achievement/model/AchievementItem;", "presentStreakDayCompleted", "streakProgress", "Lcom/lolaspeak/lolaspeak/networking/model/streak/StreakProgress;", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class CourseListPresenter implements CourseListPresenterInput {
    private final WeakReference<CourseListActivityInput> activity;

    public CourseListPresenter(WeakReference<CourseListActivityInput> activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.activity = activity;
    }

    @Override // com.lolaspeak.lolaspeak.modules.courselist.presenter.CourseListPresenterInput
    public void close() {
        CourseListActivityInput courseListActivityInput = this.activity.get();
        if (courseListActivityInput != null) {
            courseListActivityInput.close();
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.courselist.presenter.CourseListPresenterInput
    public void presentCourse(int courseId) {
        CourseListActivityInput courseListActivityInput = this.activity.get();
        if (courseListActivityInput != null) {
            courseListActivityInput.displayCourse(courseId);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.courselist.presenter.CourseListPresenterInput
    public void presentCourseList(List<Course> courses) {
        Intrinsics.checkNotNullParameter(courses, "courses");
        CourseListActivityInput courseListActivityInput = this.activity.get();
        if (courseListActivityInput != null) {
            courseListActivityInput.displayCourseList(courses);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.courselist.presenter.CourseListPresenterInput
    public void presentAchievement(AchievementItem achievement) {
        Intrinsics.checkNotNullParameter(achievement, "achievement");
        CourseListActivityInput courseListActivityInput = this.activity.get();
        if (courseListActivityInput != null) {
            courseListActivityInput.displayAchievement(achievement);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.courselist.presenter.CourseListPresenterInput
    public void presentStreakDayCompleted(StreakProgress streakProgress) {
        Intrinsics.checkNotNullParameter(streakProgress, "streakProgress");
        CourseListActivityInput courseListActivityInput = this.activity.get();
        if (courseListActivityInput != null) {
            courseListActivityInput.displayStreakDayCompleted(streakProgress);
        }
    }
}
