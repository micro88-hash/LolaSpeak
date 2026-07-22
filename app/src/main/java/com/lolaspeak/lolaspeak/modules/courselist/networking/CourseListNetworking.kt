package com.lolaspeak.lolaspeak.modules.courselist.networking

import com.lolaspeak.lolaspeak.networking.NetworkApiService
import com.lolaspeak.lolaspeak.networking.model.speak.CoursesResponse

class CourseListNetworking(
    private val apiService: NetworkApiService
) : CourseListNetworkingInput {

    override suspend fun getCourses(): CoursesResponse? {
        return try {
            apiService.getCourses()
        } catch (e: Exception) {
            null
        }
    }
}
