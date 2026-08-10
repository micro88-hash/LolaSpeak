package com.lolaspeak.lolaspeak.database.entity.episodes


data class CourseData(
    val background: String?,
    val background_136_192: String?,
    val benefits: List<Benefit>,
    val courseCoverImage_136_192: String?,
    val courseStatsAdvancedVocabulary: Int,
    val courseStatsIdioms: Int,
    val courseStatsPhrasalVerbs: Int,
    val courseStatsSlang: Int,
    val courseStatsTotalWords: Int,
    val courseTitleImage_190_80: String?,
    val description: String,
    val englishLevel: String,
    val episodes: List<EpisodePreview>,
    val hasOscar: Boolean,
    val id: Int,
    val nextEpisodePosition: Int,
    val overviewCoverImage_375_280: String?,
    val overviewTitleImage_280_120: String?,
    val shareImage: String?,
    val title: String
)
