package com.lolaspeak.lolaspeak.modules.moreaboutcourse.interactor

import com.lolaspeak.lolaspeak.modules.firstlaunch.model.EnglishLevel
import com.lolaspeak.lolaspeak.modules.moreaboutcourse.presenter.MoreAboutCoursePresenterInput
import com.lolaspeak.lolaspeak.networking.model.episodes.CourseData
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.MixpanelAnalyticsInput

class MoreAboutCourseInteractor(
    private val presenter: MoreAboutCoursePresenterInput,
    private val courseData: CourseData?,
    private val mixpanelAnalytics: MixpanelAnalyticsInput
) : MoreAboutCourseInteractorInput {

    override fun initialize() {
        if (courseData != null) {
            val englishLevel = EnglishLevel.parse(courseData.englishLevel)
            mixpanelAnalytics.SPEAK_EXPERIENCES_COURSE_DETAILS(courseData.id)
            presenter.presentTitleImage(courseData.courseTitleImage_190_80 ?: "")
            presenter.presentCourseDescription(courseData.description)
            presenter.presentBenefitsList(courseData.benefits)
            presenter.presentEnglishLevel(englishLevel)
            presenter.presentStatistics(
                courseData.courseStatsPhrasalVerbs,
                courseData.courseStatsAdvancedVocabulary,
                courseData.courseStatsSlang,
                courseData.courseStatsIdioms
            )
        }
    }

    override fun close() {
        presenter.close()
    }
}
