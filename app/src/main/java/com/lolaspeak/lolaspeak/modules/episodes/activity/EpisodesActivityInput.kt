package com.lolaspeak.lolaspeak.modules.episodes.activity

import com.lolaspeak.lolaspeak.modules.achievement.model.AchievementItem
import com.lolaspeak.lolaspeak.networking.model.episodes.CourseData
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.model.Source

interface EpisodesActivityInput {

    fun displayInitialData(course: CourseData): Unit
    fun displayLoaderState(visible: Boolean): Unit
    fun closeActivity(): Unit
    fun displayEpisodeInfo(episodeId: Int): Unit
    fun displayOscarModal(oscarModeUnlocked: Boolean, episodesOscarModeCountTotal: Int, episodesCountTotal: Int, hasOscar: Boolean, isWidget: Boolean): Unit
    fun setEpisodeListPadding(padding: Int): Unit
    fun displayPaywall(source: Source, episodeName: String): Unit
    fun displayWinbackOffer(source: Source, episodeName: String): Unit
    fun openMoreAboutCourseActivity(courseData: CourseData): Unit
    fun displayLoscarAward(loscarAwardItem: AchievementItem): Unit
}
