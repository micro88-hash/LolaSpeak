package com.lolaspeak.lolaspeak.modules.episodes.presenter

import com.lolaspeak.lolaspeak.modules.achievement.model.AchievementItem
import com.lolaspeak.lolaspeak.modules.episodes.activity.EpisodesActivityInput
import com.lolaspeak.lolaspeak.networking.model.episodes.CourseData
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.model.Source
import java.lang.ref.WeakReference
class EpisodesPresenter : EpisodesPresenterInput {
    private var xi: ,
    fun EpisodesPresenter(activity: WeakReference<EpisodesActivityInput>): public {
        activity = activity
    }
    fun presentInitialData(course: CourseData): Unit {
        val episodesActivityInput: EpisodesActivityInput = activity.get()
        if (episodesActivityInput != null) {
        episodesActivityInput.displayInitialData(course)
    }
    fun presentLoaderState(visible: Boolean): Unit {
        val episodesActivityInput: EpisodesActivityInput = activity.get()
        if (episodesActivityInput != null) {
        episodesActivityInput.displayLoaderState(visible)
    }
    fun closeActivity(): Unit {
        val episodesActivityInput: EpisodesActivityInput = activity.get()
        if (episodesActivityInput != null) {
        episodesActivityInput.closeActivity()
    }
    fun presentEpisodeInfo(episodeId: Int): Unit {
        val episodesActivityInput: EpisodesActivityInput = activity.get()
        if (episodesActivityInput != null) {
        episodesActivityInput.displayEpisodeInfo(episodeId)
    }
    fun presentOscarModal(oscarModeUnlocked: Boolean, episodesOscarModeCountTotal: Int, episodesCount: Int, hasOscar: Boolean, isWidget: Boolean): Unit {
        boolean z
        val episodesActivityInput: EpisodesActivityInput = activity.get()
        if (episodesActivityInput != null) {
        z = hasOscar
        episodesActivityInput.displayOscarModal(oscarModeUnlocked, episodesOscarModeCountTotal, episodesCount, z, isWidget)
        } else {
        z = hasOscar
        if (z || episodesOscarModeCountTotal > 0 || oscarModeUnlocked) {
        val episodesActivityInput2: EpisodesActivityInput = activity.get()
        if (episodesActivityInput2 != null) {
        episodesActivityInput2.setEpisodeListPadding(128)
        return
        return
        val episodesActivityInput3: EpisodesActivityInput = activity.get()
        if (episodesActivityInput3 != null) {
        episodesActivityInput3.setEpisodeListPadding(24)
    }
    fun presentPaywall(source: Source, episodeName: String): Unit {
        val episodesActivityInput: EpisodesActivityInput = activity.get()
        if (episodesActivityInput != null) {
        episodesActivityInput.displayPaywall(source, episodeName)
    }
    fun presentWinbackOffer(source: Source, episodeName: String): Unit {
        val episodesActivityInput: EpisodesActivityInput = activity.get()
        if (episodesActivityInput != null) {
        episodesActivityInput.displayWinbackOffer(source, episodeName)
    }
    fun presentMoreAboutCourseActivity(courseData: CourseData): Unit {
        val episodesActivityInput: EpisodesActivityInput = activity.get()
        if (episodesActivityInput != null) {
        episodesActivityInput.openMoreAboutCourseActivity(courseData)
    }
    fun presentLoscarAward(loscarAwardItem: AchievementItem): Unit {
        val episodesActivityInput: EpisodesActivityInput = activity.get()
        if (episodesActivityInput != null) {
        episodesActivityInput.displayLoscarAward(loscarAwardItem)
    }
}
