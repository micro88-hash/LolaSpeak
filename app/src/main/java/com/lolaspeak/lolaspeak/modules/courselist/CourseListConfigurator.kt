package com.lolaspeak.lolaspeak.modules.courselist;

import android.app.Application;
import com.lolaspeak.lolaspeak.modules.courselist.activity.CourseListActivity;
import com.lolaspeak.lolaspeak.modules.courselist.interactor.CourseListInteractor;
import com.lolaspeak.lolaspeak.modules.courselist.networking.CourseListNetworking;
import com.lolaspeak.lolaspeak.modules.courselist.presenter.CourseListPresenter;
import com.lolaspeak.lolaspeak.modules.courselist.router.CourseListRouter;
import com.lolaspeak.lolaspeak.modules.profile.networking.ProfileNetworking;
import com.lolaspeak.lolaspeak.networking.NetworkApi;
import java.lang.ref.WeakReference;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: CourseListConfigurator.kt */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\b"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/courselist/CourseListConfigurator;", "", "<init>", "()V", "configure", "", "activity", "Lcom/lolaspeak/lolaspeak/modules/courselist/activity/CourseListActivity;", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class CourseListConfigurator {
    public static final CourseListConfigurator INSTANCE = new CourseListConfigurator();

    private CourseListConfigurator() {
    }

    public final void configure(CourseListActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        CourseListRouter courseListRouter = new CourseListRouter(new WeakReference(activity));
        CourseListPresenter courseListPresenter = new CourseListPresenter(new WeakReference(activity));
        Application application = activity.getApplication();
        Intrinsics.checkNotNull(application, "null cannot be cast to non-null type com.lolaspeak.lolaspeak.Application");
        activity.configure(new CourseListInteractor(courseListPresenter, new CourseListNetworking(NetworkApi.INSTANCE.getService()), new ProfileNetworking(NetworkApi.INSTANCE.getService()), ((com.lolaspeak.lolaspeak.Application) application).getMixpanelAnalytics()), courseListRouter);
    }
}
