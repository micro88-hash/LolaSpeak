package com.lolaspeak.lolaspeak.modules.episodes.presenter

import com.lolaspeak.lolaspeak.modules.achievement.model.AchievementItem
import com.lolaspeak.lolaspeak.networking.model.episodes.CourseData
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.model.Source
interface EpisodesPresenterInput {

    fun closeActivity(): Unit
    fun presentEpisodeInfo(episodeId: Int): Unit
    fun presentInitialData(course: CourseData): Unit
    fun presentLoaderState(visible: Boolean): Unit
    fun presentLoscarAward(loscarAwardItem: AchievementItem): Unit
    fun presentMoreAboutCourseActivity(courseData: CourseData): Unit
    fun presentOscarModal(oscarModeUnlocked: Boolean, episodesOscarModeCountTotal: Int, episodesCount: Int, hasOscar: Boolean, isWidget: Boolean): Unit
    fun presentPaywall(source: Source, episodeName: String): Unit
    fun presentWinbackOffer(source: Source, episodeName: String): Unit
}
