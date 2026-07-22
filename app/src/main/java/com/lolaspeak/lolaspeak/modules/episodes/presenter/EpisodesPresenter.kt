package com.lolaspeak.lolaspeak.modules.episodes.presenter

import com.lolaspeak.lolaspeak.modules.achievement.model.AchievementItem
import com.lolaspeak.lolaspeak.modules.episodes.activity.EpisodesActivityInput
import com.lolaspeak.lolaspeak.networking.model.episodes.CourseData
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.model.Source
import java.lang.ref.WeakReference

class EpisodesPresenter(
    private val activity: WeakReference<EpisodesActivityInput>
) : EpisodesPresenterInput {

    override fun presentInitialData(course: CourseData) {
        activity.get()?.displayInitialData(course)
    }

    override fun presentLoaderState(visible: Boolean) {
        activity.get()?.displayLoaderState(visible)
    }

    override fun closeActivity() {
        activity.get()?.closeActivity()
    }

    override fun presentEpisodeInfo(episodeId: Int) {
        activity.get()?.displayEpisodeInfo(episodeId)
    }

    override fun presentOscarModal(
        oscarModeUnlocked: Boolean,
        episodesOscarModeCountTotal: Int,
        episodesCount: Int,
        hasOscar: Boolean,
        isWidget: Boolean
    ) {
        activity.get()?.displayOscarModal(
            oscarModeUnlocked,
            episodesOscarModeCountTotal,
            episodesCount,
            hasOscar,
            isWidget
        )
        if (hasOscar || episodesOscarModeCountTotal > 0 || oscarModeUnlocked) {
            activity.get()?.setEpisodeListPadding(128)
        } else {
            activity.get()?.setEpisodeListPadding(24)
        }
    }

    override fun presentPaywall(source: Source, episodeName: String) {
        activity.get()?.displayPaywall(source, episodeName)
    }

    override fun presentWinbackOffer(source: Source, episodeName: String) {
        activity.get()?.displayWinbackOffer(source, episodeName)
    }

    override fun presentMoreAboutCourseActivity(courseData: CourseData) {
        activity.get()?.openMoreAboutCourseActivity(courseData)
    }

    override fun presentLoscarAward(loscarAwardItem: AchievementItem) {
        activity.get()?.displayLoscarAward(loscarAwardItem)
    }
}
