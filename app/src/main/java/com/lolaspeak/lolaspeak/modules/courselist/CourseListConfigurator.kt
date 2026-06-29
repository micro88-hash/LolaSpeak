package com.lolaspeak.lolaspeak.modules.courselist

import android.app.Application
import com.lolaspeak.lolaspeak.modules.courselist.activity.CourseListActivity
import com.lolaspeak.lolaspeak.modules.courselist.interactor.CourseListInteractor
import com.lolaspeak.lolaspeak.modules.courselist.networking.CourseListNetworking
import com.lolaspeak.lolaspeak.modules.courselist.presenter.CourseListPresenter
import com.lolaspeak.lolaspeak.modules.courselist.router.CourseListRouter
import com.lolaspeak.lolaspeak.modules.profile.networking.ProfileNetworking
import com.lolaspeak.lolaspeak.networking.NetworkApi
import java.lang.ref.WeakReference
object CourseListConfigurator {
    private var xi: ,
    private var courseListRouter: CourseListRouter
    private var courseListPresenter: CourseListPresenter
    private var application: Application
}
