package com.lolaspeak.lolaspeak.modules.courselist.interactor;

import com.lolaspeak.lolaspeak.modules.courselist.networking.CourseListNetworkingInput;
import com.lolaspeak.lolaspeak.modules.courselist.presenter.CourseListPresenterInput;
import com.lolaspeak.lolaspeak.modules.profile.networking.ProfileNetworkingInput;
import com.lolaspeak.lolaspeak.networking.model.speak.Course;
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.MixpanelAnalyticsInput;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* compiled from: CourseListInteractor.kt */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u00012\u00020\u0002B'\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\fJ\b\u0010\u000f\u001a\u00020\u0010H\u0002J\b\u0010\u0011\u001a\u00020\u0010H\u0016J\b\u0010\u0012\u001a\u00020\u0010H\u0002J\u0010\u0010\u0013\u001a\u00020\u00102\u0006\u0010\u0014\u001a\u00020\u0015H\u0016J\b\u0010\u0016\u001a\u00020\u0010H\u0016R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\r\u001a\u0004\u0018\u00010\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u0017\u001a\u00020\u0018X\u0096\u0005¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u001a¨\u0006\u001b"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/courselist/interactor/CourseListInteractor;", "Lcom/lolaspeak/lolaspeak/modules/courselist/interactor/CourseListInteractorInput;", "Lkotlinx/coroutines/CoroutineScope;", "presenter", "Lcom/lolaspeak/lolaspeak/modules/courselist/presenter/CourseListPresenterInput;", "courseListNetworking", "Lcom/lolaspeak/lolaspeak/modules/courselist/networking/CourseListNetworkingInput;", "profileNetworking", "Lcom/lolaspeak/lolaspeak/modules/profile/networking/ProfileNetworkingInput;", "mixpanelAnalytics", "Lcom/lolaspeak/lolaspeak/services/analytics/mixpanel/MixpanelAnalyticsInput;", "<init>", "(Lcom/lolaspeak/lolaspeak/modules/courselist/presenter/CourseListPresenterInput;Lcom/lolaspeak/lolaspeak/modules/courselist/networking/CourseListNetworkingInput;Lcom/lolaspeak/lolaspeak/modules/profile/networking/ProfileNetworkingInput;Lcom/lolaspeak/lolaspeak/services/analytics/mixpanel/MixpanelAnalyticsInput;)V", "initializationJob", "Lkotlinx/coroutines/Job;", "initialize", "", "onResume", "checkNewAchievements", "requestCourse", "course", "Lcom/lolaspeak/lolaspeak/networking/model/speak/Course;", "close", "coroutineContext", "Lkotlin/coroutines/CoroutineContext;", "getCoroutineContext", "()Lkotlin/coroutines/CoroutineContext;", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class CourseListInteractor implements CourseListInteractorInput, CoroutineScope {
    private final /* synthetic */ CoroutineScope $$delegate_0;
    private final CourseListNetworkingInput courseListNetworking;
    private Job initializationJob;
    private final MixpanelAnalyticsInput mixpanelAnalytics;
    private final CourseListPresenterInput presenter;
    private final ProfileNetworkingInput profileNetworking;

    @Override // kotlinx.coroutines.CoroutineScope
    public CoroutineContext getCoroutineContext() {
        return this.$$delegate_0.getCoroutineContext();
    }

    public CourseListInteractor(CourseListPresenterInput presenter, CourseListNetworkingInput courseListNetworking, ProfileNetworkingInput profileNetworking, MixpanelAnalyticsInput mixpanelAnalytics) {
        Intrinsics.checkNotNullParameter(presenter, "presenter");
        Intrinsics.checkNotNullParameter(courseListNetworking, "courseListNetworking");
        Intrinsics.checkNotNullParameter(profileNetworking, "profileNetworking");
        Intrinsics.checkNotNullParameter(mixpanelAnalytics, "mixpanelAnalytics");
        this.$$delegate_0 = CoroutineScopeKt.MainScope();
        this.presenter = presenter;
        this.courseListNetworking = courseListNetworking;
        this.profileNetworking = profileNetworking;
        this.mixpanelAnalytics = mixpanelAnalytics;
    }

    private final void initialize() {
        Job launch$default;
        Job job = this.initializationJob;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        launch$default = BuildersKt.launch(this, Dispatchers.getIO(), null, new CourseListInteractor$initialize$1(this, null), 2, null);
        this.initializationJob = launch$default;
    }

    @Override // com.lolaspeak.lolaspeak.modules.courselist.interactor.CourseListInteractorInput
    public void onResume() {
        this.mixpanelAnalytics.SPEAK_EXPERIENCES_VIEW();
        initialize();
        checkNewAchievements();
    }

    private final void checkNewAchievements() {
        BuildersKt.launch(this, Dispatchers.getIO(), null, new CourseListInteractor$checkNewAchievements$1(this, null), 2, null);
    }

    @Override // com.lolaspeak.lolaspeak.modules.courselist.interactor.CourseListInteractorInput
    public void requestCourse(Course course) {
        Intrinsics.checkNotNullParameter(course, "course");
        this.presenter.presentCourse(course.getId());
    }

    @Override // com.lolaspeak.lolaspeak.modules.courselist.interactor.CourseListInteractorInput
    public void close() {
        this.presenter.close();
    }
}
