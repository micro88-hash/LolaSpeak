package com.lolaspeak.lolaspeak.database.entity.episodes

import com.lolaspeak.lolaspeak.networking.model.episodes.Benefit
import com.lolaspeak.lolaspeak.networking.model.episodes.CourseData
import com.lolaspeak.lolaspeak.networking.model.episodes.EpisodePreview

data class CourseDataEntity(
    val courseData: CourseDataInfo,
    val benefits: List<Benefit>,
    val episodes: List<EpisodePreview>,
)

fun CourseDataEntity.toCourseDataEntity(
    benefits: List<Benefit>,
    episodes: List<EpisodePreview>
) = CourseData(
    id = courseData.courseId,
    title = courseData.title,
    background = courseData.background,
    background_136_192 = courseData.background_136_192,
    courseCoverImage_136_192 = courseData.courseCoverImage_136_192,
    courseStatsAdvancedVocabulary = courseData.courseStatsAdvancedVocabulary,
    courseStatsPhrasalVerbs = courseData.courseStatsPhrasalVerbs,
    courseStatsSlang = courseData.courseStatsSlang,
    courseTitleImage_190_80 = courseData.courseTitleImage_190_80,
    courseStatsIdioms = courseData.courseStatsIdioms,
    courseStatsTotalWords = courseData.courseStatsTotalWords,
    description = courseData.description,
    englishLevel = courseData.englishLevel,
    overviewCoverImage_375_280 = courseData.overviewCoverImage_375_280,
    overviewTitleImage_280_120 = courseData.overviewTitleImage_280_120,
    shareImage = courseData.shareImage,
    hasOscar = courseData.hasOscar,
    nextEpisodePosition = courseData.nextEpisodePosition,
    benefits = benefits,
    episodes = episodes
)