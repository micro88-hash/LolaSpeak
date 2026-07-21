package com.lolaspeak.lolaspeak.database.entity.progress

import androidx.room.ColumnInfo

data class CourseCompletedInfo(
    @ColumnInfo("course_passed")
    val coursePassed: Boolean
)
