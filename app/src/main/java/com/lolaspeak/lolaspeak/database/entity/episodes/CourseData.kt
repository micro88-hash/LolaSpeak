package com.lolaspeak.lolaspeak.database.entity.episodes

import androidx.room.ColumnInfo

data class CourseData(
    val background: String?,
    @ColumnInfo("background_136_192")
    val background_136_192: String?,
    val benefits: List<Benefit>,
    @ColumnInfo("course_cover_image_136_192")
    val courseCoverImage_136_192: String?,
    @ColumnInfo("course_stats_advanced_vocabulary")
    val courseStatsAdvancedVocabulary: Int,
    @ColumnInfo("course_stats_idioms")
    val courseStatsIdioms: Int,
    @ColumnInfo("course_stats_phrasal_verbs")
    val courseStatsPhrasalVerbs: Int,
    @ColumnInfo("course_stats_slang")
    val courseStatsSlang: Int,
    @ColumnInfo("course_stats_total_words")
    val courseStatsTotalWords: Int,
    @ColumnInfo("course_title_image_190_80")
    val courseTitleImage_190_80: String?,
    val description: String,
    @ColumnInfo("english_level")
    val englishLevel: String,
    val episodes: List<EpisodePreview>,
    @ColumnInfo("has_oscar")
    val hasOscar: Boolean,
    val id: Int,
    @ColumnInfo("next_episode_position")
    val nextEpisodePosition: Int,
    @ColumnInfo("overview_cover_image_375_280")
    val overviewCoverImage_375_280: String?,
    @ColumnInfo("overview_title_image_280_120")
    val overviewTitleImage_280_120: String?,
    @ColumnInfo("share_image")
    val shareImage: String?,
    val title: String
)
