package com.lolaspeak.lolaspeak.modules.courselist.networking

import com.lolaspeak.lolaspeak.networking.model.speak.CoursesResponse

interface CourseListNetworkingInput {

    suspend fun getCourses(): CoursesResponse?
}
