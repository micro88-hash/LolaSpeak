package com.lolaspeak.lolaspeak.modules.episodes.presenter

import com.lolaspeak.lolaspeak.modules.achievement.model.AchievementItem
import com.lolaspeak.lolaspeak.networking.model.episodes.CourseData
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.model.Source

interface EpisodesPresenterInput {

    fun presentInitialData(course: CourseData)

    fun presentLoaderState(visible: Boolean)

    fun closeActivity()

    fun presentEpisodeInfo(episodeId: Int)

    fun presentOscarModal(
        oscarModeUnlocked: Boolean,
        episodesOscarModeCountTotal: Int,
        episodesCount: Int,
        hasOscar: Boolean,
        isWidget: Boolean
    )

    fun presentPaywall(source: Source, episodeName: String)

    fun presentWinbackOffer(source: Source, episodeName: String)

    fun presentMoreAboutCourseActivity(courseData: CourseData)

    fun presentLoscarAward(loscarAwardItem: AchievementItem)
}
