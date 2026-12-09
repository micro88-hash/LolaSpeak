package com.lolaspeak.lolaspeak.database.entity.episodes

import androidx.room.Entity
import androidx.room.Index
import androidx.room.PrimaryKey
import com.lolaspeak.lolaspeak.networking.model.episodes.Benefit
import com.lolaspeak.lolaspeak.networking.model.episodes.CourseData

@Entity(
    tableName = "course_data_info",
    indices = [Index("courseId")]
)
data class CourseDataInfo(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val courseId: Int,
    val title: String,
    val description: String,
    val englishLevel: String,
    val background: String?,
    val background_136_192: String?,
    val courseCoverImage_136_192: String?,
    val courseStatsAdvancedVocabulary: Int,
    val courseStatsIdioms: Int,
    val courseStatsPhrasalVerbs: Int,
    val courseStatsSlang: Int,
    val courseStatsTotalWords: Int,
    val overviewCoverImage_375_280: String?,
    val overviewTitleImage_280_120: String?,
    val courseTitleImage_190_80: String?,
    val hasOscar: Boolean,
    val nextEpisodePosition: Int,
    val shareImage: String? = ""
)