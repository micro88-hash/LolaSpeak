package com.lolaspeak.lolaspeak.modules.moreaboutcourse.presenter

import com.lolaspeak.lolaspeak.R
import com.lolaspeak.lolaspeak.modules.firstlaunch.model.EnglishLevel
import com.lolaspeak.lolaspeak.modules.moreaboutcourse.activity.MoreAboutCourseActivityInput
import com.lolaspeak.lolaspeak.modules.moreaboutcourse.model.StatsItem
import com.lolaspeak.lolaspeak.networking.model.episodes.Benefit
import java.lang.ref.WeakReference

class MoreAboutCoursePresenter(
    private val activity: WeakReference<MoreAboutCourseActivityInput>
) : MoreAboutCoursePresenterInput {

    override fun close() {
        activity.get()?.close()
    }

    override fun presentTitleImage(courseTitleImageUrl: String) {
        activity.get()?.setTitleImage(courseTitleImageUrl)
    }

    override fun presentCourseDescription(description: String) {
        activity.get()?.setCourseDescription(description)
    }

    override fun presentBenefitsList(benefits: List<Benefit>) {
        activity.get()?.setBenefitsData(benefits)
    }

    override fun presentEnglishLevel(englishLevel: EnglishLevel) {
        activity.get()?.setEnglishLevel(englishLevel)
    }

    override fun presentStatistics(
        courseStatsPhrasalVerbs: Int,
        courseStatsAdvancedVocabulary: Int,
        courseStatsSlang: Int,
        courseStatsIdioms: Int
    ) {
        val maxValue = arrayOf(
            courseStatsPhrasalVerbs,
            courseStatsAdvancedVocabulary,
            courseStatsSlang,
            courseStatsIdioms
        ).max()
        val statsItems = listOf(
            StatsItem(
                R.string.screen_course_about_phrasal_verbs,
                R.drawable.background_progress_gradient_orange,
                courseStatsPhrasalVerbs,
                ((courseStatsPhrasalVerbs.toFloat() / maxValue.toFloat()) * 100f).toInt()
            ),
            StatsItem(
                R.string.screen_course_about_advanced_vocabulary,
                R.drawable.background_progress_gradient_blue,
                courseStatsAdvancedVocabulary,
                ((courseStatsAdvancedVocabulary.toFloat() / maxValue.toFloat()) * 100f).toInt()
            ),
            StatsItem(
                R.string.screen_course_about_slang,
                R.drawable.background_progress_gradient_green,
                courseStatsSlang,
                ((courseStatsSlang.toFloat() / maxValue.toFloat()) * 100f).toInt()
            ),
            StatsItem(
                R.string.screen_course_about_idioms,
                R.drawable.background_progress_gradient_pink,
                courseStatsIdioms,
                ((courseStatsIdioms.toFloat() / maxValue.toFloat()) * 100f).toInt()
            )
        )
        activity.get()?.showCourseStats(statsItems)
    }
}
