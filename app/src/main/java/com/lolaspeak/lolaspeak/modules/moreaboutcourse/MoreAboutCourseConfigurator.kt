package com.lolaspeak.lolaspeak.modules.moreaboutcourse

import com.lolaspeak.lolaspeak.Application
import com.lolaspeak.lolaspeak.modules.moreaboutcourse.activity.MoreAboutCourseActivity
import com.lolaspeak.lolaspeak.modules.moreaboutcourse.interactor.MoreAboutCourseInteractor
import com.lolaspeak.lolaspeak.modules.moreaboutcourse.presenter.MoreAboutCoursePresenter
import com.lolaspeak.lolaspeak.modules.moreaboutcourse.router.MoreAboutCourseRouter
import com.lolaspeak.lolaspeak.networking.model.episodes.CourseData
import java.lang.ref.WeakReference

object MoreAboutCourseConfigurator {

    fun configure(activity: MoreAboutCourseActivity) {
        val router = MoreAboutCourseRouter(WeakReference(activity))
        val presenter = MoreAboutCoursePresenter(WeakReference(activity))
        val application = activity.application as Application
        val interactor = MoreAboutCourseInteractor(
            presenter,
            getCourseData(activity),
            application.mixpanelAnalytics
        )
        activity.configure(interactor, router)
    }

    private fun getCourseData(activity: MoreAboutCourseActivity): CourseData? {
        return activity.intent.getParcelableExtra(MoreAboutCourseActivity.COURSE_DATA_EXTRA)
    }
}
