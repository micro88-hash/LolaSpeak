package com.lolaspeak.lolaspeak.modules.moreaboutcourse.presenter

import com.lolaspeak.lolaspeak.modules.firstlaunch.model.EnglishLevel
import com.lolaspeak.lolaspeak.networking.model.episodes.Benefit

interface MoreAboutCoursePresenterInput {

    fun close(): Unit
    fun presentTitleImage(courseTitleImageUrl: String): Unit
    fun presentCourseDescription(description: String): Unit
    fun presentBenefitsList(benefits: List<Benefit>): Unit
    fun presentEnglishLevel(englishLevel: EnglishLevel): Unit
    fun presentStatistics(
        courseStatsPhrasalVerbs: Int,
        courseStatsAdvancedVocabulary: Int,
        courseStatsSlang: Int,
        courseStatsIdioms: Int
    ): Unit
}
