package com.lolaspeak.lolaspeak.database.entity.episodes

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "courses")
data class Courses(
    @PrimaryKey
    val id: Int,
    val titleImage: String,
    val episodeCounts: Int,
    val lastActivityDate: String? = ""
)