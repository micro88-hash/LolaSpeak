package com.lolaspeak.lolaspeak.modules.moreaboutcourse.interactor

import com.lolaspeak.lolaspeak.modules.firstlaunch.model.EnglishLevel
import com.lolaspeak.lolaspeak.modules.moreaboutcourse.presenter.MoreAboutCoursePresenterInput
import com.lolaspeak.lolaspeak.networking.model.episodes.CourseData
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.MixpanelAnalyticsInput
class MoreAboutCourseInteractor : MoreAboutCourseInteractorInput {
    private var xi: ,
    private val mixpanelAnalytics: MixpanelAnalyticsInput
    private val presenter: MoreAboutCoursePresenterInput
    fun MoreAboutCourseInteractor(presenter: MoreAboutCoursePresenterInput, courseData: CourseData, mixpanelAnalytics: MixpanelAnalyticsInput): public {
        presenter = presenter
        courseData = courseData
        mixpanelAnalytics = mixpanelAnalytics
    }
    fun initialize(): Unit {
        if (courseData != null) {
        val parse: EnglishLevel = EnglishLevel.INSTANCE.parse(courseData.getEnglishLevel())
        mixpanelAnalytics.SPEAK_EXPERIENCES_COURSE_DETAILS(courseData.getId())
        val moreAboutCoursePresenterInput: MoreAboutCoursePresenterInput = presenter
        val courseTitleImage_190_80: String = courseData.getCourseTitleImage_190_80()
        if (courseTitleImage_190_80 == null) {
        courseTitleImage_190_80 = ""
        moreAboutCoursePresenterInput.presentTitleImage(courseTitleImage_190_80)
        presenter.presentCourseDescription(courseData.getDescription())
        presenter.presentBenefitsList(courseData.getBenefits())
        presenter.presentEnglishLevel(parse)
        presenter.presentStatistics(courseData.getCourseStatsPhrasalVerbs(), courseData.getCourseStatsAdvancedVocabulary(), courseData.getCourseStatsSlang(), courseData.getCourseStatsIdioms())
    }
    fun close(): Unit {
        presenter.close()
    }
}
