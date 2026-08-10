package com.lolaspeak.lolaspeak.database.entity.episodes


data class CourseData(
    val id: Int,
    val title: String,
    val background: String?,
    val background_136_192: String?,
    val courseCoverImage_136_192: String?,
    val courseStatsAdvancedVocabulary: Int,
    val courseStatsIdioms: Int,
    val courseStatsPhrasalVerbs: Int,
    val courseStatsSlang: Int,
    val courseStatsTotalWords: Int,
    val courseTitleImage_190_80: String?,
    val description: String,
    val englishLevel: String,
    val overviewCoverImage_375_280: String?,
    val overviewTitleImage_280_120: String?,
    val hasOscar: Boolean,
    val benefits: List<Benefit>,
    val episodes: List<EpisodePreview>,
    val nextEpisodePosition: Int,
    val shareImage: String?
)
