package com.lolaspeak.lolaspeak.modules.episodes.interactor

import com.lolaspeak.lolaspeak.modules.achievement.model.AchievementItem
import com.lolaspeak.lolaspeak.modules.achievement.model.AchievementKind
import com.lolaspeak.lolaspeak.modules.episodes.networking.EpisodesNetworkingInput
import com.lolaspeak.lolaspeak.modules.episodes.presenter.EpisodesPresenterInput
import com.lolaspeak.lolaspeak.modules.paywall.model.PaywallType
import com.lolaspeak.lolaspeak.networking.model.episodes.CourseData
import com.lolaspeak.lolaspeak.networking.model.episodes.EpisodePreview
import com.lolaspeak.lolaspeak.networking.model.episodes.EpisodePreviewProgress
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.MixpanelAnalyticsInput
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.model.Source
import com.lolaspeak.lolaspeak.services.localstorage.LocalStorageInput
import com.lolaspeak.lolaspeak.services.paywall.PaywallServiceInput
import com.lolaspeak.lolaspeak.services.paywall.model.PaywallInfo
import com.lolaspeak.lolaspeak.services.user.User
import com.lolaspeak.lolaspeak.services.user.UserInput
import io.sentry.SentryBaseEvent
import java.util.Collection
import java.util.Iterator
import java.util.List
import java.util.concurrent.CancellationException
import kotlin.collections.CollectionsKt
import kotlin.coroutines.CoroutineContext
import kotlinx.coroutines.BuildersKt
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.CoroutineScopeKt
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.Job
class EpisodesInteractor : EpisodesInteractorInput, CoroutineScope {
    private var k: ,
    private var course: CourseData
    private val courseId: Int
    private var hasOscar: Boolean
    private var initializationJob: Job
    private val localStorage: LocalStorageInput
    private val mixpanelAnalytics: MixpanelAnalyticsInput
    private val networking: EpisodesNetworkingInput
    private val paywallService: PaywallServiceInput
    private val presenter: EpisodesPresenterInput
    private val user: UserInput
    fun getCoroutineContext(): CoroutineContext {
        return $$delegate_0.getCoroutineContext()
    }
    fun EpisodesInteractor(networking: EpisodesNetworkingInput, presenter: EpisodesPresenterInput, mixpanelAnalytics: MixpanelAnalyticsInput, localStorage: LocalStorageInput, paywallService: PaywallServiceInput, i: Int): public {
        $$delegate_0 = CoroutineScopeKt.MainScope()
        networking = networking
        presenter = presenter
        mixpanelAnalytics = mixpanelAnalytics
        localStorage = localStorage
        paywallService = paywallService
        courseId = i
        user = User()
    }
    fun initialize(): Unit {
        Job launch$default
        val job: Job = initializationJob
        if (job != null) {
        Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null)
        launch$default = launch(this, Dispatchers.getIO(), null, EpisodesInteractor$initialize$1(this, null), 2, null)
        initializationJob = launch$default
    }
    fun showOscarModal(): Unit {
        int i
        boolean z
        boolean z2
        boolean oscarUnlockedShown
        CourseData courseData
        List<EpisodePreview> episodes
        List<EpisodePreview> episodes2
        boolean z3
        List<EpisodePreview> episodes3
        int i2
        Float oscarQuality
        val courseData2: CourseData = course
        val i3: Int = 0
        if (courseData2 == null || (episodes3 = courseData2.getEpisodes()) == null) {
        i = 0
        } else {
        val list: List<EpisodePreview> = episodes3
        if ((list instanceof Collection) && list.isEmpty()) {
        i2 = 0
        } else {
        val it: Iterator<T> = list.iterator()
        i2 = 0
        while (it.hasNext()) {
        val progress: EpisodePreviewProgress = ((EpisodePreview) it.next()).getProgress()
        if ((((progress == null || (oscarQuality = progress.getOscarQuality()) == null) ? 0.0f : oscarQuality.floatValue()) >= 80.0f) && (i2 = i2 + 1) < 0) {
        throwCountOverflow()
        i = i2
        val courseData3: CourseData = course
        if (courseData3 == null || (episodes2 = courseData3.getEpisodes()) == null) {
        z = false
        } else {
        val list2: List<EpisodePreview> = episodes2
        if (!(list2 instanceof Collection) || !list2.isEmpty()) {
        for (EpisodePreview episodePreview : list2) {
        val progress2: EpisodePreviewProgress = episodePreview.getProgress()
        if ((progress2 != null ? progress2.getTipsPassed() : 0) > 0 || (episodePreview.getProgress() != null && episodePreview.getTipsCount() == 0)) {
        z3 = true
        break
        z3 = false
        z = z3
        if (i > 0) {
        oscarUnlockedShown = localStorage.getOscarProgressShown(user.getId())
        localStorage.setOscarProgressShown(user.getId(), true)
        } else if (z) {
        oscarUnlockedShown = localStorage.getOscarUnlockedShown(user.getId())
        localStorage.setOscarUnlockedShown(user.getId(), true)
        } else {
        z2 = true
        val episodesPresenterInput: EpisodesPresenterInput = presenter
        courseData = course
        if (courseData != null && (episodes = courseData.getEpisodes()) != null) {
        i3 = episodes.size()
        episodesPresenterInput.presentOscarModal(z, i, i3, hasOscar, z2)
        z2 = oscarUnlockedShown
        val episodesPresenterInput2: EpisodesPresenterInput = presenter
        courseData = course
        if (courseData != null) {
        i3 = episodes.size()
        episodesPresenterInput2.presentOscarModal(z, i, i3, hasOscar, z2)
    }
    fun requestCloseActivity(): Unit {
        presenter.closeActivity()
    }
    fun requestOpenEpisodeInfo(position: Int): Unit {
        EpisodePreview episodePreview
        val courseData: CourseData = course
        if (courseData == null || (episodePreview = (EpisodePreview) getOrNull(courseData.getEpisodes(), position)) == null) {
        return
        presenter.presentEpisodeInfo(episodePreview.getId())
    }
    fun requestPaywall(source: Source, episodeName: String): Unit {
        val currentPaywallInfo: PaywallInfo = paywallService.getCurrentPaywallInfo()
        val paywallType: PaywallType = currentPaywallInfo != null ? currentPaywallInfo.getPaywallType() : null
        if (paywallType == null || paywallType == PaywallType.NONE) {
        return
        if (paywallType == PaywallType.WINBACK_OFFER) {
        presenter.presentWinbackOffer(source, episodeName)
        } else {
        presenter.presentPaywall(source, episodeName)
    }
    fun showMoreAboutCourseIfNeeded(): Unit {
        if (!localStorage.getMoreAboutCourseShown(user.getId(), String.valueOf(courseId))) {
        localStorage.setMoreAboutCourseShown(user.getId(), String.valueOf(courseId), true)
        requestMoreAboutCourseActivity()
        launch(this, Dispatchers.getMain(), null, EpisodesInteractor$showMoreAboutCourseIfNeeded$1(this, null), 2, null)
        return
        presenter.presentLoaderState(false)
    }
    fun requestMoreAboutCourseActivity(): Unit {
        val courseData: CourseData = course
        if (courseData != null) {
        val episodesPresenterInput: EpisodesPresenterInput = presenter
        Intrinsics.checkNotNull(courseData)
        episodesPresenterInput.presentMoreAboutCourseActivity(courseData)
    }
    fun requestLoscarAward(): Unit {
        if (course != null) {
        val achievementKind: AchievementKind = AchievementKind.LOSCAR_AWARDS
        val courseData: CourseData = course
        Intrinsics.checkNotNull(courseData)
        val courseTitleImage_190_80: String = courseData.getCourseTitleImage_190_80()
        val str: String = courseTitleImage_190_80 == null ? "" : courseTitleImage_190_80
        val courseData2: CourseData = course
        Intrinsics.checkNotNull(courseData2)
        val shareImage: String = courseData2.getShareImage()
        val str2: String = shareImage == null ? "" : shareImage
        val courseData3: CourseData = course
        Intrinsics.checkNotNull(courseData3)
        presenter.presentLoscarAward(AchievementItem(achievementKind, null, str, null, str2, 0, 0, 0, 0, 0, courseData3.getId(), false, 3050, null))
        val mixpanelAnalyticsInput: MixpanelAnalyticsInput = mixpanelAnalytics
        val source: Source = Source.EPISODE_LIST
        val courseData4: CourseData = course
        Intrinsics.checkNotNull(courseData4)
        mixpanelAnalyticsInput.ACHIEVEMENTS_VIEW_LOSCAR(source, courseData4.getTitle())
    }
}
