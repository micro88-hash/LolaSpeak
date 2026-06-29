package com.lolaspeak.lolaspeak.modules.moreaboutcourse.activity

import com.lolaspeak.lolaspeak.modules.firstlaunch.model.EnglishLevel
import com.lolaspeak.lolaspeak.modules.moreaboutcourse.model.StatsItem
import com.lolaspeak.lolaspeak.networking.model.episodes.Benefit
import java.util.List
interface MoreAboutCourseActivityInput {

    fun close(): Unit
    fun setBenefitsData(benefits: List<Benefit>): Unit
    fun setCourseDescription(description: String): Unit
    fun setEnglishLevel(englishLevel: EnglishLevel): Unit
    fun setTitleImage(courseTitleImageUrl: String): Unit
    fun showCourseStats(statsItems: List<StatsItem>): Unit
}
