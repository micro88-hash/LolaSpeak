package com.lolaspeak.lolaspeak.modules.courselist

import com.lolaspeak.lolaspeak.Application
import com.lolaspeak.lolaspeak.modules.courselist.activity.CourseListActivity
import com.lolaspeak.lolaspeak.modules.courselist.interactor.CourseListInteractor
import com.lolaspeak.lolaspeak.modules.courselist.networking.CourseListNetworking
import com.lolaspeak.lolaspeak.modules.courselist.presenter.CourseListPresenter
import com.lolaspeak.lolaspeak.modules.courselist.router.CourseListRouter
import com.lolaspeak.lolaspeak.modules.profile.networking.ProfileNetworking
import com.lolaspeak.lolaspeak.networking.NetworkApi
import java.lang.ref.WeakReference

object CourseListConfigurator {
    fun configure(activity: CourseListActivity) {
        val courseListRouter = CourseListRouter(WeakReference(activity))
        val courseListPresenter = CourseListPresenter(WeakReference(activity))
        val application = activity.application as Application
        activity.configure(
            CourseListInteractor(
                courseListPresenter,
                CourseListNetworking(NetworkApi.INSTANCE.service),
                ProfileNetworking(NetworkApi.INSTANCE.service),
                application.mixpanelAnalytics
            ),
            courseListRouter
        )
    }
}
