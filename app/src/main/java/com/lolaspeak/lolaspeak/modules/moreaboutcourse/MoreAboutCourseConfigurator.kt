package com.lolaspeak.lolaspeak.modules.moreaboutcourse;

import android.app.Application;
import com.lolaspeak.lolaspeak.modules.moreaboutcourse.activity.MoreAboutCourseActivity;
import com.lolaspeak.lolaspeak.modules.moreaboutcourse.interactor.MoreAboutCourseInteractor;
import com.lolaspeak.lolaspeak.modules.moreaboutcourse.presenter.MoreAboutCoursePresenter;
import com.lolaspeak.lolaspeak.modules.moreaboutcourse.router.MoreAboutCourseRouter;
import com.lolaspeak.lolaspeak.networking.model.episodes.CourseData;
import java.lang.ref.WeakReference;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: MoreAboutCourseConfigurator.kt */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007J\u0012\u0010\b\u001a\u0004\u0018\u00010\t2\u0006\u0010\u0006\u001a\u00020\u0007H\u0002¨\u0006\n"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/moreaboutcourse/MoreAboutCourseConfigurator;", "", "<init>", "()V", "configure", "", "activity", "Lcom/lolaspeak/lolaspeak/modules/moreaboutcourse/activity/MoreAboutCourseActivity;", "getCourseData", "Lcom/lolaspeak/lolaspeak/networking/model/episodes/CourseData;", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class MoreAboutCourseConfigurator {
    public static final MoreAboutCourseConfigurator INSTANCE = new MoreAboutCourseConfigurator();

    private MoreAboutCourseConfigurator() {
    }

    public final void configure(MoreAboutCourseActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        MoreAboutCourseRouter moreAboutCourseRouter = new MoreAboutCourseRouter(new WeakReference(activity));
        MoreAboutCoursePresenter moreAboutCoursePresenter = new MoreAboutCoursePresenter(new WeakReference(activity));
        Application application = activity.getApplication();
        Intrinsics.checkNotNull(application, "null cannot be cast to non-null type com.lolaspeak.lolaspeak.Application");
        activity.configure(new MoreAboutCourseInteractor(moreAboutCoursePresenter, getCourseData(activity), ((com.lolaspeak.lolaspeak.Application) application).getMixpanelAnalytics()), moreAboutCourseRouter);
    }

    private final CourseData getCourseData(MoreAboutCourseActivity activity) {
        return (CourseData) activity.getIntent().getParcelableExtra(MoreAboutCourseActivity.COURSE_DATA_EXTRA);
    }
}
