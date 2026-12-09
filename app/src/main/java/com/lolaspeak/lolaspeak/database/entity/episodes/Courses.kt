package com.lolaspeak.lolaspeak.database.entity.episodes

import androidx.room.Entity
import androidx.room.PrimaryKey
import com.lolaspeak.lolaspeak.networking.model.speak.Course

@Entity(tableName = "courses")
data class Courses(
    @PrimaryKey
    val id: Int,
    val titleImage: String,
    val coverImage: String?,
    val episodeCounts: Int,
    val lastActivityDate: String? = ""
)

fun Courses.toCourseEntity() = Course(
    id = id,
    titleImage = titleImage,
    coverImage = coverImage,
    episodesCount = episodeCounts,
    completedEpisodesCount = 0,                 // calculate after db finished
    availableForFree = true,
    hasLoscar = false,                 // get value after db finished
    available = false,                 // get value after db finished
    completed = false                 // get value after db finished
)