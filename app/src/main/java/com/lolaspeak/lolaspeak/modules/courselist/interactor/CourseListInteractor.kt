package com.lolaspeak.lolaspeak.modules.courselist.interactor

import com.lolaspeak.lolaspeak.modules.courselist.networking.CourseListNetworkingInput
import com.lolaspeak.lolaspeak.modules.courselist.presenter.CourseListPresenterInput
import com.lolaspeak.lolaspeak.modules.profile.networking.ProfileNetworkingInput
import com.lolaspeak.lolaspeak.networking.model.speak.Course
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.MixpanelAnalyticsInput
import java.util.concurrent.CancellationException
import kotlin.coroutines.CoroutineContext
import kotlinx.coroutines.BuildersKt
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.CoroutineScopeKt
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.Job
class CourseListInteractor : CourseListInteractorInput, CoroutineScope {
    private var xi: ,
    private val courseListNetworking: CourseListNetworkingInput
    private var initializationJob: Job
    private val mixpanelAnalytics: MixpanelAnalyticsInput
    private val presenter: CourseListPresenterInput
    private val profileNetworking: ProfileNetworkingInput
    fun getCoroutineContext(): CoroutineContext {
        return $$delegate_0.getCoroutineContext()
    }
    fun CourseListInteractor(presenter: CourseListPresenterInput, courseListNetworking: CourseListNetworkingInput, profileNetworking: ProfileNetworkingInput, mixpanelAnalytics: MixpanelAnalyticsInput): public {
        $$delegate_0 = CoroutineScopeKt.MainScope()
        presenter = presenter
        courseListNetworking = courseListNetworking
        profileNetworking = profileNetworking
        mixpanelAnalytics = mixpanelAnalytics
    }
    fun initialize(): Unit {
        Job launch$default
        val job: Job = initializationJob
        if (job != null) {
        Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null)
        launch$default = launch(this, Dispatchers.getIO(), null, CourseListInteractor$initialize$1(this, null), 2, null)
        initializationJob = launch$default
    }
    fun onResume(): Unit {
        mixpanelAnalytics.SPEAK_EXPERIENCES_VIEW()
        initialize()
        checkNewAchievements()
    }
    fun checkNewAchievements(): Unit {
        launch(this, Dispatchers.getIO(), null, CourseListInteractor$checkNewAchievements$1(this, null), 2, null)
    }
    fun requestCourse(course: Course): Unit {
        presenter.presentCourse(course.getId())
    }
    fun close(): Unit {
        presenter.close()
    }
}
