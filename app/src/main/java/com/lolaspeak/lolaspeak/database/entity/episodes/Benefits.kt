package com.lolaspeak.lolaspeak.database.entity.episodes

import androidx.room.Entity
import androidx.room.PrimaryKey


@Entity(tableName = "benefits")
data class Benefits(
    @PrimaryKey(autoGenerate = true)
    val id: Int,
    val courseId: Int,          // added for relation with Courses
    val image: String?,
    val description: String
)
