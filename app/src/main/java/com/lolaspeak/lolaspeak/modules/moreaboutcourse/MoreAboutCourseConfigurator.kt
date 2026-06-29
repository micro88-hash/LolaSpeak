package com.lolaspeak.lolaspeak.modules.moreaboutcourse

import android.app.Application
import com.lolaspeak.lolaspeak.modules.moreaboutcourse.activity.MoreAboutCourseActivity
import com.lolaspeak.lolaspeak.modules.moreaboutcourse.interactor.MoreAboutCourseInteractor
import com.lolaspeak.lolaspeak.modules.moreaboutcourse.presenter.MoreAboutCoursePresenter
import com.lolaspeak.lolaspeak.modules.moreaboutcourse.router.MoreAboutCourseRouter
import com.lolaspeak.lolaspeak.networking.model.episodes.CourseData
import java.lang.ref.WeakReference
object MoreAboutCourseConfigurator {
    private var xi: ,
    private var moreAboutCourseRouter: MoreAboutCourseRouter
    private var moreAboutCoursePresenter: MoreAboutCoursePresenter
    private var application: Application
    fun getCourseData(activity: MoreAboutCourseActivity): CourseData {
        return (CourseData) activity.getIntent().getParcelableExtra(MoreAboutCourseActivity.COURSE_DATA_EXTRA)
    }
}
