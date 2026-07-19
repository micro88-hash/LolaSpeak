package com.lolaspeak.lolaspeak.modules.review.interactor

import com.arthenica.ffmpegkit.FFmpegKit
import com.arthenica.ffmpegkit.FFmpegKitConfig
import com.arthenica.ffmpegkit.FFmpegSession
import com.arthenica.ffmpegkit.ReturnCode
import com.lolaspeak.lolaspeak.extensions.getRecognizedWordsIndices
import com.lolaspeak.lolaspeak.modules.languages.helpers.UserLanguageHelper
import com.lolaspeak.lolaspeak.modules.practice.services.SubtitlesService
import com.lolaspeak.lolaspeak.modules.review.networking.ReviewNetworkingInput
import com.lolaspeak.lolaspeak.modules.review.presenter.ReviewPresenterInput
import com.lolaspeak.lolaspeak.networking.model.episodeinfo.EpisodeInfoData
import com.lolaspeak.lolaspeak.networking.model.practice.EpisodeData
import com.lolaspeak.lolaspeak.networking.model.practice.SegmentData
import com.lolaspeak.lolaspeak.networking.model.practice.SegmentProgress
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.MixpanelAnalyticsInput
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.model.EpisodeMode
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.model.Source
import com.lolaspeak.lolaspeak.services.downloader.DownloaderServiceInput
import com.lolaspeak.lolaspeak.services.localstorage.LocalStorageInput
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.MainScope
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import kotlin.math.max

class ReviewInteractor(
    private val presenter: ReviewPresenterInput,
    private val networking: ReviewNetworkingInput,
    private val mixpanelAnalytics: MixpanelAnalyticsInput,
    private val localStorage: LocalStorageInput,
    private val episodeInfoData: EpisodeInfoData?,
    private val source: Source,
    private val episodeMode: EpisodeMode,
    private val downloaderService: DownloaderServiceInput,
) : ReviewInteractorInput, CoroutineScope by MainScope() {

    private var episodeData: EpisodeData? = null
    private var isSeeking: Boolean = false
    private var isNative: Boolean = false
    private var lastPosition: Int = 0
    private var needToSeek: Boolean = false
    private var settingMenuOpened: Boolean = false
    private lateinit var filePath: String
    private var ffmpegSession: FFmpegSession? = null

    private val subtitlesService = SubtitlesService(localStorage.currentLanguage) { subtitles ->
        presenter.presentSubtitles(subtitles)
    }

    override fun initialize(filePath: String) {
        this.filePath = filePath
        launch(Dispatchers.IO) {
            val episode = episodeInfoData
            if (episode == null) {
                requestClose()
                return@launch
            }
            val data = networking.getEpisodeData(episode.id)
            episodeData = data
            if (data == null) {
                requestClose()
                return@launch
            }
            mixpanelAnalytics.REVIEW_STARTED(
                episode.name,
                episode.courseTitle,
                episodeMode,
                source,
            )
            addAudioTracks(data)
        }
    }

    override fun reportIssue() {
        presenter.presentIssueReportModal(episodeInfoData?.id ?: -1)
    }

    private suspend fun addAudioTracks(episodeData: EpisodeData) {
        withContext(Dispatchers.IO) {
            val segmentsProgress = episodeInfoData?.progress?.segmentsProgress
            if (segmentsProgress == null) {
                withContext(Dispatchers.Main) { requestClose() }
                return@withContext
            }

            val video = episodeData.video
            if (video.isNullOrEmpty()) {
                withContext(Dispatchers.Main) { requestClose() }
                return@withContext
            }

            val startMillis = System.currentTimeMillis()
            val segments = episodeData.timeline
            val progressFiltered = segmentsProgress.filter { progress ->
                !progress.file.isNullOrEmpty()
            }

            if (progressFiltered.isEmpty()) {
                withContext(Dispatchers.Main) {
                    presenter.presentVideo(episodeData.video!!, isNative)
                }
                return@withContext
            }

            val videoPath = episodeData.video!!
            val allUrls = listOf(videoPath) + progressFiltered.map { it.file!! }
            val allFiles = downloaderService.downloadFiles(allUrls, true)
            if (allFiles.any { it == null }) {
                withContext(Dispatchers.Main) { requestClose() }
                return@withContext
            }

            val videoFile = allFiles.first()!!
            val audioFiles = allFiles.drop(1).filterNotNull()

            val inputsSection = buildString {
                append("-i $videoFile ")
                audioFiles.forEach { file ->
                    append("-i $file ")
                }
            }

            val filterSection = buildString {
                append('"')
                progressFiltered.forEachIndexed { index, progress ->
                    val segment = segments.find { it.id == progress.segmentId }
                    val delaySeconds = (segment?.startTime ?: 0) / 1000.0
                    append("anullsrc=channel_layout=stereo:sample_rate=48000:duration=$delaySeconds[silence$index];")
                    append("[silence$index][${index + 1}:a]concat=n=2:v=0:a=1[delayed$index];")
                }
                append("[0:a]")
                audioFiles.indices.forEach { index ->
                    append("[delayed$index]")
                }
                append("amix=inputs=${audioFiles.size + 1}:duration=first[a]")
                append('"')
            }

            val exe =
                "-y $inputsSection-filter_complex $filterSection -map 0:v -map [a] -c:v copy -f mp4 -async 1 $filePath"

            try {
                FFmpegKitConfig.enableStatisticsCallback { statistics ->
                    val progress =
                        ((statistics.time.toFloat() / (episodeData.duration * 1000f)) * 100000f).toInt()
                    presenter.presentLoadingProgress(progress)
                }

                val session = FFmpegKit.execute(exe)
                ffmpegSession = session

                if (ReturnCode.isSuccess(session.returnCode)) {
                    val processingDuration = (System.currentTimeMillis() - startMillis) / 1000f
                    mixpanelAnalytics.REVIEW_AUDIO_WAS_PROCESSED(
                        episodeInfoData!!.name,
                        episodeInfoData.courseTitle,
                        processingDuration,
                    )
                    withContext(Dispatchers.Main) {
                        presenter.presentVideo(filePath, isNative)
                    }
                } else {
                    withContext(Dispatchers.Main) { requestClose() }
                }
            } finally {
                FFmpegKitConfig.enableStatisticsCallback(null)
            }
        }
    }

    private fun findSegmentIndex(milliseconds: Int): Int {
        val timeline = episodeData?.timeline ?: return -1
        return timeline.indexOfFirst { segment ->
            segment.startTime <= milliseconds && segment.endTime >= milliseconds
        }
    }

    private fun setEmptySegment() {
        subtitlesService.setSubtitles( SubtitlesService.Subtitles.empty() )
    }

    override fun requestClose() {
        FFmpegKitConfig.enableStatisticsCallback(null)
        ffmpegSession?.cancel()
        downloaderService.cleanup()
        presenter.close()
    }

    override fun requestSettingMenu() {
        requestPause()
        val wasOpened = settingMenuOpened
        settingMenuOpened = !wasOpened
        if (!wasOpened) {
            requestPause()
        }
        presenter.presentSettingMenu(
            settingMenuOpened,
            subtitlesService.isTranslationSubtitlesEnabled(),
            subtitlesService.isSubtitlesEnabled(),
            localStorage.currentLanguage != UserLanguageHelper.ENG_LANG_CODE,
        )
    }

    override fun notifySettingMenuDismissed() {
        settingMenuOpened = false
    }

    override fun requestPlay() {
        presenter.play()
        if (needToSeek) {
            requestPause()
            presenter.seekTo(lastPosition)
            needToSeek = false
        }
    }

    override fun requestWatchAgain() = Unit

    override fun requestSeekOn(millis: Int, currentPosition: Int, duration: Int) {
        if (isSeeking) return
        isSeeking = true
        val target = currentPosition + millis
        presenter.seekTo(
            if (target > duration) duration else max(target, 0),
        )
    }

    override fun requestSeekTo(percent: Int, duration: Int) {
        if (isSeeking) return
        isSeeking = true
        presenter.seekTo((duration * percent) / 100)
    }

    override fun requestPause() {
        presenter.pause()
    }

    override fun notifyProgressWasUpdated(progress: Int, duration: Int) {
        lastPosition = progress
        presenter.presentProgress(((progress.toFloat() / duration.toFloat()) * 100000f).toInt())
        val segmentIndex = findSegmentIndex(progress)
        if (segmentIndex < 0) {
            setEmptySegment()
            return
        }
        val segment = episodeData?.timeline?.getOrNull(segmentIndex) ?: return
        subtitlesService.setSubtitles(
            SubtitlesService.Subtitles(
                segment.subtitlesSource,
                segment.subtitlesTarget,
                segment.recognition,
                segment.subtitlesAudio.orEmpty(),
                emptyList(),
            ),
        )
        val segmentProgress: SegmentProgress? = episodeInfoData?.progress?.segmentsProgress
            ?.find { it.segmentId == segment.id }
        if (!segment.recognition || segmentProgress == null) return
        presenter.presentRecognitionPhrase(
            segment.subtitlesSource,
            segment.subtitlesSource.getRecognizedWordsIndices(segmentProgress.recognizedText),
        )
    }

    override fun notifySeekingWasCompleted() {
        isSeeking = false
    }

    override fun requestToChangeVideo(isNative: Boolean) {
        this.isNative = isNative
        needToSeek = true
        if (isNative) {
            presenter.presentVideo(episodeData?.nativeVideo.orEmpty(), isNative)
        } else {
            presenter.presentVideo(filePath, isNative)
        }
    }

    override fun switchPhrases(active: Boolean) {
        subtitlesService.setActorSubtitlesEnabledSetting(active)
    }

    override fun switchTranslations(active: Boolean) {
        subtitlesService.setTranslationSubtitlesEnabledSetting(active)
    }

    override fun notifyVideoFinished() {
        presenter.close()
        mixpanelAnalytics.REVIEW_FINISHED(
            episodeInfoData?.name.orEmpty(),
            episodeInfoData?.courseTitle.orEmpty(),
            episodeMode,
            source,
        )
    }
}
