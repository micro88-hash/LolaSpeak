package com.lolaspeak.lolaspeak.modules.episodes.router

import com.lolaspeak.lolaspeak.modules.achievement.model.AchievementItem
import com.lolaspeak.lolaspeak.networking.model.episodes.CourseData
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.model.Source
interface EpisodesRouterInput {

    fun goBack(): Unit
    fun openEpisodeInfo(episodeId: Int): Unit
    fun openLoscarAward(loscarAwardItem: AchievementItem): Unit
    fun openMoreAboutCourseActivity(courseData: CourseData): Unit
    fun openPaywall(source: Source, episodeName: String): Unit
    fun openWinbackOffer(source: Source, episodeName: String): Unit
}
