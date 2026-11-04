package com.lolaspeak.lolaspeak.database.entity.episodes

import androidx.room.Entity
import androidx.room.Index
import androidx.room.PrimaryKey
import com.lolaspeak.lolaspeak.networking.model.episodes.Benefit


@Entity(
    tableName = "benefits",
    indices = [Index("courseId")]
)
data class Benefits(
    @PrimaryKey
    val id: Int,
    val courseId: Int,          // added for relation with Courses
    val image: String?,
    val description: String
)

fun Benefits.toBenefitEntity() = Benefit(
    id = id,
    image = image,
    description = description
)