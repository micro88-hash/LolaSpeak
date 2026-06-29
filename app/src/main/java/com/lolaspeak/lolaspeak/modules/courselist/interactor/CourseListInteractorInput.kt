package com.lolaspeak.lolaspeak.modules.courselist.interactor

import com.lolaspeak.lolaspeak.networking.model.speak.Course
interface CourseListInteractorInput {

    fun close(): Unit
    fun onResume(): Unit
    fun requestCourse(course: Course): Unit
}
