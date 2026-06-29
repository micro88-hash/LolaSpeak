package com.lolaspeak.lolaspeak.modules.episodes.interactor

import com.lolaspeak.lolaspeak.services.analytics.mixpanel.model.Source
interface EpisodesInteractorInput {

    fun initialize(): Unit
    fun requestCloseActivity(): Unit
    fun requestLoscarAward(): Unit
    fun requestMoreAboutCourseActivity(): Unit
    fun requestOpenEpisodeInfo(position: Int): Unit
    fun requestPaywall(source: Source, episodeName: String): Unit
    fun showMoreAboutCourseIfNeeded(): Unit
}
