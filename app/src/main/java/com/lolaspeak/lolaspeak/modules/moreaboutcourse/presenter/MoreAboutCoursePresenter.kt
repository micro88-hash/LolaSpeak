package com.lolaspeak.lolaspeak.modules.moreaboutcourse.presenter

import com.lolaspeak.lolaspeak.R
import com.lolaspeak.lolaspeak.modules.firstlaunch.model.EnglishLevel
import com.lolaspeak.lolaspeak.modules.moreaboutcourse.activity.MoreAboutCourseActivityInput
import com.lolaspeak.lolaspeak.modules.moreaboutcourse.model.StatsItem
import com.lolaspeak.lolaspeak.networking.model.episodes.Benefit
import java.lang.ref.WeakReference
import java.util.List
import kotlin.collections.ArraysKt
import kotlin.collections.CollectionsKt
class MoreAboutCoursePresenter : MoreAboutCoursePresenterInput {
    private var xi: ,
    fun MoreAboutCoursePresenter(activity: WeakReference<MoreAboutCourseActivityInput>): public {
        activity = activity
    }
    fun close(): Unit {
        val moreAboutCourseActivityInput: MoreAboutCourseActivityInput = activity.get()
        if (moreAboutCourseActivityInput != null) {
        moreAboutCourseActivityInput.close()
    }
    fun presentTitleImage(courseTitleImageUrl: String): Unit {
        val moreAboutCourseActivityInput: MoreAboutCourseActivityInput = activity.get()
        if (moreAboutCourseActivityInput != null) {
        moreAboutCourseActivityInput.setTitleImage(courseTitleImageUrl)
    }
    fun presentCourseDescription(description: String): Unit {
        val moreAboutCourseActivityInput: MoreAboutCourseActivityInput = activity.get()
        if (moreAboutCourseActivityInput != null) {
        moreAboutCourseActivityInput.setCourseDescription(description)
    }
    fun presentBenefitsList(benefits: List<Benefit>): Unit {
        val moreAboutCourseActivityInput: MoreAboutCourseActivityInput = activity.get()
        if (moreAboutCourseActivityInput != null) {
        moreAboutCourseActivityInput.setBenefitsData(benefits)
    }
    fun presentEnglishLevel(englishLevel: EnglishLevel): Unit {
        val moreAboutCourseActivityInput: MoreAboutCourseActivityInput = activity.get()
        if (moreAboutCourseActivityInput != null) {
        moreAboutCourseActivityInput.setEnglishLevel(englishLevel)
    }
    fun presentStatistics(courseStatsPhrasalVerbs: Int, courseStatsAdvancedVocabulary: Int, courseStatsSlang: Int, courseStatsIdioms: Int): Unit {
        val intValue: Float = ((Number) maxOrThrow(Integer[]{Integer.valueOf(courseStatsPhrasalVerbs), Integer.valueOf(courseStatsAdvancedVocabulary), Integer.valueOf(courseStatsSlang), Integer.valueOf(courseStatsIdioms)})).intValue()
        val f: Float = 100
        val listOf: List<StatsItem> = listOf((Object[]) StatsItem[]{StatsItem(R.string.screen_course_about_phrasal_verbs, R.drawable.background_progress_gradient_orange, courseStatsPhrasalVerbs, (int) ((courseStatsPhrasalVerbs / intValue) * f)), StatsItem(R.string.screen_course_about_advanced_vocabulary, R.drawable.background_progress_gradient_blue, courseStatsAdvancedVocabulary, (int) ((courseStatsAdvancedVocabulary / intValue) * f)), StatsItem(R.string.screen_course_about_slang, R.drawable.background_progress_gradient_green, courseStatsSlang, (int) ((courseStatsSlang / intValue) * f)), StatsItem(R.string.screen_course_about_idioms, R.drawable.background_progress_gradient_pink, courseStatsIdioms, (int) ((courseStatsIdioms / intValue) * f))})
        val moreAboutCourseActivityInput: MoreAboutCourseActivityInput = activity.get()
        if (moreAboutCourseActivityInput != null) {
        moreAboutCourseActivityInput.showCourseStats(listOf)
    }
}
