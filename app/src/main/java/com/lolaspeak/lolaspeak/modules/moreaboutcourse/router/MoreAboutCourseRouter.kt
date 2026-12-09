package com.lolaspeak.lolaspeak.modules.moreaboutcourse.router

import com.lolaspeak.lolaspeak.modules.moreaboutcourse.activity.MoreAboutCourseActivity
import java.lang.ref.WeakReference

class MoreAboutCourseRouter(
    private val activity: WeakReference<MoreAboutCourseActivity>
) : MoreAboutCourseRouterInput {

    override fun close() {
        activity.get()?.finish()
    }
}
