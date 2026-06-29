package com.lolaspeak.lolaspeak.modules.courselist.networking

import com.lolaspeak.lolaspeak.networking.model.speak.CoursesResponse
import kotlin.coroutines.Continuation
interface CourseListNetworkingInput {

    suspend fun getCourses(): Any
}
