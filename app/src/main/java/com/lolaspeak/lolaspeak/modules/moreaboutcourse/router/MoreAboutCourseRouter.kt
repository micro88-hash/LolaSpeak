package com.lolaspeak.lolaspeak.modules.moreaboutcourse.router

import com.lolaspeak.lolaspeak.modules.moreaboutcourse.activity.MoreAboutCourseActivity
import java.lang.ref.WeakReference
class MoreAboutCourseRouter : MoreAboutCourseRouterInput {
    private var xi: ,
    fun MoreAboutCourseRouter(activity: WeakReference<MoreAboutCourseActivity>): public {
        activity = activity
    }
    fun close(): Unit {
        val moreAboutCourseActivity: MoreAboutCourseActivity = activity.get()
        if (moreAboutCourseActivity != null) {
        moreAboutCourseActivity.finish()
    }
}
