package com.lolaspeak.lolaspeak.modules.episodes.router

import com.lolaspeak.lolaspeak.modules.achievement.model.AchievementItem
import com.lolaspeak.lolaspeak.networking.model.episodes.CourseData
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.model.Source

interface EpisodesRouterInput {

    fun goBack()

    fun openEpisodeInfo(episodeId: Int)

    fun openPaywall(source: Source, episodeName: String)

    fun openWinbackOffer(source: Source, episodeName: String)

    fun openMoreAboutCourseActivity(courseData: CourseData)

    fun openLoscarAward(loscarAwardItem: AchievementItem)
}
