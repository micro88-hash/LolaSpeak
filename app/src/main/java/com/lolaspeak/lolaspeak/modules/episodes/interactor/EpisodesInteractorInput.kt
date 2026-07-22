package com.lolaspeak.lolaspeak.modules.episodes.interactor

import com.lolaspeak.lolaspeak.services.analytics.mixpanel.model.Source

interface EpisodesInteractorInput {

    fun initialize(): Unit
    fun requestCloseActivity(): Unit
    fun requestOpenEpisodeInfo(position: Int): Unit
    fun requestPaywall(source: Source, episodeName: String): Unit
    fun requestMoreAboutCourseActivity(): Unit
    fun showMoreAboutCourseIfNeeded(): Unit
    fun requestLoscarAward(): Unit
}
