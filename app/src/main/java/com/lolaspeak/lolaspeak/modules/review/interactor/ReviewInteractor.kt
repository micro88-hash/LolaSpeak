package com.lolaspeak.lolaspeak.modules.review.interactor

import androidx.media3.extractor.AacUtil
import com.arthenica.ffmpegkit.FFmpegKitConfig
import com.arthenica.ffmpegkit.FFmpegSession
import com.google.android.gms.measurement.api.AppMeasurementSdk
import com.lolaspeak.lolaspeak.extensions.StringExtKt
import com.lolaspeak.lolaspeak.modules.languages.helpers.UserLanguageHelper
import com.lolaspeak.lolaspeak.modules.practice.services.SubtitlesService
import com.lolaspeak.lolaspeak.modules.review.networking.ReviewNetworkingInput
import com.lolaspeak.lolaspeak.modules.review.presenter.ReviewPresenterInput
import com.lolaspeak.lolaspeak.networking.model.episodeinfo.EpisodeInfoData
import com.lolaspeak.lolaspeak.networking.model.episodeinfo.EpisodeInfoProgress
import com.lolaspeak.lolaspeak.networking.model.practice.EpisodeData
import com.lolaspeak.lolaspeak.networking.model.practice.SegmentData
import com.lolaspeak.lolaspeak.networking.model.practice.SegmentProgress
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.MixpanelAnalyticsInput
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.model.EpisodeMode
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.model.Source
import com.lolaspeak.lolaspeak.services.downloader.DownloaderServiceInput
import com.lolaspeak.lolaspeak.services.localstorage.LocalStorageInput
import io.sentry.profilemeasurements.ProfileMeasurement
import java.util.ArrayList
import java.util.Iterator
import java.util.List
import kotlin.Unit
import kotlin.collections.CollectionsKt
import kotlin.coroutines.Continuation
import kotlin.coroutines.CoroutineContext
import kotlin.ranges.RangesKt
import kotlinx.coroutines.BuildersKt
import kotlinx.coroutines.BuildersKt
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.CoroutineScopeKt
import kotlinx.coroutines.Dispatchers
class ReviewInteractor : ReviewInteractorInput, CoroutineScope {
    private var k: ,
    override suspend fun addAudioTracks(episodeData: EpisodeData): Any {
        val withContext: Any = withContext(Dispatchers.getIO(), ReviewInteractor$addAudioTracks$2(this, episodeData, null), continuation)
        val withContext: return == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? withContext : Unit
    }
    fun findSegmentIndex(milliseconds: Int): Int {
        List<SegmentData> timeline
        val episodeData: EpisodeData = episodeData
        if (episodeData != null && (timeline = episodeData.getTimeline()) != null) {
        val size: Int = timeline.size()
        for (int i = 0 i < size i++) {
        val segmentData: SegmentData = timeline.get(i)
        if (segmentData.getStartTime() <= milliseconds && segmentData.getEndTime() >= milliseconds) {
        return i
        return -1
    }
    fun setEmptySegment(): Unit {
        subtitlesService.setSubtitles(SubtitlesService.Subtitles("", "", false, "", ArrayList()))
    }
    fun requestClose(): Unit {
        FFmpegKitConfig.enableStatisticsCallback(null)
        val fFmpegSession: FFmpegSession = ffmpegSession
        if (fFmpegSession != null) {
        fFmpegSession.cancel()
        downloaderService.cleanup()
        presenter.close()
    }
    fun requestSettingMenu(): Unit {
        requestPause()
        val z: Boolean = settingMenuOpened
        settingMenuOpened = !z
        if (!z) {
        requestPause()
        presenter.presentSettingMenu(settingMenuOpened, subtitlesService.isTranslationSubtitlesEnabled(), subtitlesService.isSubtitlesEnabled(), !Intrinsics.areEqual(localStorage.getCurrentLanguage(), UserLanguageHelper.ENG_LANG_CODE))
    }
    fun notifySettingMenuDismissed(): Unit {
        settingMenuOpened = false
    }
    fun requestPlay(): Unit {
        presenter.play()
        if (needToSeek) {
        requestPause()
        presenter.seekTo(lastPosition)
        needToSeek = false
    }
    fun requestSeekOn(millis: Int, currentPosition: Int, duration: Int): Unit {
        if (isSeeking) {
        return
        isSeeking = true
        val i: Int = currentPosition + millis
        if (i > duration) {
        presenter.seekTo(duration)
        } else {
        presenter.seekTo(RangesKt.coerceAtLeast(i, 0))
    }
    fun requestSeekTo(percent: Int, duration: Int): Unit {
        if (isSeeking) {
        return
        isSeeking = true
        presenter.seekTo((duration * percent) / 100)
    }
    fun requestPause(): Unit {
        presenter.pause()
    }
    fun notifyProgressWasUpdated(progress: Int, duration: Int): Unit {
        List<SegmentData> timeline
        SegmentData segmentData
        EpisodeInfoProgress progress2
        List<SegmentProgress> segmentsProgress
        Object obj
        lastPosition = progress
        presenter.presentProgress((int) ((progress / duration) * AacUtil.AAC_LC_MAX_RATE_BYTES_PER_SECOND))
        val findSegmentIndex: Int = findSegmentIndex(progress)
        if (findSegmentIndex < 0) {
        setEmptySegment()
        return
        val episodeData: EpisodeData = episodeData
        if (episodeData == null || (timeline = episodeData.getTimeline()) == null || (segmentData = timeline.get(findSegmentIndex)) == null) {
        return
        subtitlesService.setSubtitles(SubtitlesService.Subtitles(segmentData.getSubtitlesSource(), segmentData.getSubtitlesTarget(), segmentData.getRecognition(), segmentData.getSubtitlesAudio(), emptyList()))
        val episodeInfoData: EpisodeInfoData = episodeInfoData
        if (episodeInfoData == null || (progress2 = episodeInfoData.getProgress()) == null || (segmentsProgress = progress2.getSegmentsProgress()) == null) {
        return
        val it: Iterator<T> = segmentsProgress.iterator()
        while (true) {
        if (!it.hasNext()) {
        obj = null
        break
        } else {
        obj = it.next()
        if (((SegmentProgress) obj).getSegmentId() == segmentData.getId()) {
        break
        val segmentProgress: SegmentProgress = (SegmentProgress) obj
        if (!segmentData.getRecognition() || segmentProgress == null) {
        return
        presenter.presentRecognitionPhrase(segmentData.getSubtitlesSource(), StringExtKt.getRecognizedWordsIndices$default(segmentData.getSubtitlesSource(), segmentProgress.getRecognizedText(), null, 2, null))
    }
    fun notifySeekingWasCompleted(): Unit {
        isSeeking = false
    }
    fun requestToChangeVideo(isNative: Boolean): Unit {
        String str
        isNative = isNative
        needToSeek = true
        if (isNative) {
        val reviewPresenterInput: ReviewPresenterInput = presenter
        val episodeData: EpisodeData = episodeData
        if (episodeData == null || (str = episodeData.getNativeVideo()) == null) {
        str = ""
        reviewPresenterInput.presentVideo(str, isNative)
        return
        val reviewPresenterInput2: ReviewPresenterInput = presenter
        val str2: String = filePath
        if (str2 == null) {
        Intrinsics.throwUninitializedPropertyAccessException("filePath")
        str2 = null
        reviewPresenterInput2.presentVideo(str2, isNative)
    }
    fun switchPhrases(active: Boolean): Unit {
        subtitlesService.setActorSubtitlesEnabledSetting(active)
    }
    fun switchTranslations(active: Boolean): Unit {
        subtitlesService.setTranslationSubtitlesEnabledSetting(active)
    }
    fun notifyVideoFinished(): Unit {
        presenter.close()
        val mixpanelAnalyticsInput: MixpanelAnalyticsInput = mixpanelAnalytics
        val episodeInfoData: EpisodeInfoData = episodeInfoData
        val name: String = episodeInfoData != null ? episodeInfoData.getName() : null
        val episodeInfoData2: EpisodeInfoData = episodeInfoData
        mixpanelAnalyticsInput.REVIEW_FINISHED(name, episodeInfoData2 != null ? episodeInfoData2.getCourseTitle() : null, episodeMode, source)
    }
}
