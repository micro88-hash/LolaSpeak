package com.lolaspeak.lolaspeak.modules.review.interactor

import com.arthenica.ffmpegkit.FFmpegKit
import com.arthenica.ffmpegkit.FFmpegKitConfig
import com.arthenica.ffmpegkit.FFmpegSession
import com.arthenica.ffmpegkit.ReturnCode
import com.lolaspeak.lolaspeak.extensions.getRecognizedWordsIndices
import com.lolaspeak.lolaspeak.modules.practice.services.SubtitlesService
import com.lolaspeak.lolaspeak.modules.review.networking.ReviewNetworkingInput
import com.lolaspeak.lolaspeak.modules.review.presenter.ReviewPresenterInput
import com.lolaspeak.lolaspeak.networking.model.episodeinfo.EpisodeInfoData
import com.lolaspeak.lolaspeak.networking.model.practice.EpisodeData
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.MixpanelAnalyticsInput
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.model.EpisodeMode
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.model.Source
import com.lolaspeak.lolaspeak.services.downloader.DownloaderServiceInput
import com.lolaspeak.lolaspeak.services.localstorage.LocalStorageInput
import com.lolaspeak.lolaspeak.services.obb.EpisodeMedia
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.MainScope
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

class ReviewInteractor(
    private val presenter: ReviewPresenterInput,
    private val networking: ReviewNetworkingInput,
    private val mixpanelAnalytics: MixpanelAnalyticsInput,
    private val localStorage: LocalStorageInput,
    private val episodeInfoData: EpisodeInfoData?,
    private val source: Source,
    private val episodeMode: EpisodeMode,
    private val downloaderService: DownloaderServiceInput
) : ReviewInteractorInput, CoroutineScope by MainScope() {

    private var episodeData: EpisodeData? = null
    private var isSeeking = false
    private var isNative = false
    private var lastPosition = 0
    private var needToSeek = false
    private var settingMenuOpened = false
    private lateinit var filePath: String
    private var ffmpegSession: FFmpegSession? = null

    private val subtitlesService = SubtitlesService(localStorage.currentLanguage) { subtitles ->
        presenter.presentSubtitles(subtitles)
    }

    override fun initialize(filePath: String) {
        this.filePath = filePath
        launch(Dispatchers.IO) {
            if (episodeInfoData != null) {
                episodeData = networking.getEpisodeData(episodeInfoData.id)
                if (episodeData != null) {
                    mixpanelAnalytics.REVIEW_STARTED(
                        episodeInfoData.name,
                        episodeInfoData.courseTitle,
                        episodeMode,
                        source
                    )
                    addAudioTracks(episodeData!!)
                } else {
                    requestClose()
                }
            } else {
                requestClose()
            }
        }
    }

    override fun reportIssue() {
        presenter.presentIssueReportModal(episodeInfoData?.id ?: -1)
    }

    private suspend fun addAudioTracks(episodeData: EpisodeData) {
        withContext(Dispatchers.IO) {
            val progress = episodeInfoData?.progress?.segmentsProgress
            if (progress != null) {
                val video = episodeData.video
                if (video.isNullOrEmpty()) {
                    withContext(Dispatchers.Main) {
                        requestClose()
                    }
                    return@withContext
                }

                val startMillis = System.currentTimeMillis()
                val segments = episodeData.timeline
                val progressFiltered = progress.filter { !it.file.isNullOrEmpty() }

                if (progressFiltered.isEmpty()) {
                    // A bundled soundtrack (file:///android_asset/episode/...) is played from its extracted copy.
                    val playable = downloaderService.downloadFile(video, null)
                    withContext(Dispatchers.Main) {
                        if (playable == null) requestClose() else presenter.presentVideo(playable, isNative)
                    }
                    return@withContext
                }

                val allUrls = listOf(episodeData.video!!) + progressFiltered.map { it.file!! }
                val allFiles = downloaderService.downloadFiles(allUrls, true)
                if (allFiles.any { it == null }) {
                    withContext(Dispatchers.Main) {
                        requestClose()
                    }
                    return@withContext
                }

                val videoPath = allFiles.first()!!
                val audioFiles = allFiles.drop(1).filterNotNull()

                val inputsSection = buildString {
                    append("-i $videoPath ")
                    for (file in audioFiles) {
                        append("-i $file ")
                    }
                }

                val filterSection = buildString {
                    append('"')
                    progressFiltered.zip(audioFiles).forEachIndexed { index, (segmentProgress, _) ->
                        val segment = segments.find { it.id == segmentProgress.segmentId }
                        val delaySeconds = (segment?.startTime ?: 0) / 1000.0
                        append("anullsrc=channel_layout=stereo:sample_rate=48000:duration=$delaySeconds[silence$index];")
                        append("[silence$index][${index + 1}:a]concat=n=2:v=0:a=1[delayed$index];")
                    }
                    append("[0:a]")
                    for (index in audioFiles.indices) {
                        append("[delayed$index]")
                    }
                    append("amix=inputs=${audioFiles.size + 1}:duration=first[a]")
                    append('"')
                }

                // Audio-only episode (EpisodeMedia): the result is the mixed soundtrack alone (AAC in MP4).
                val outputSection = if (EpisodeMedia.isBundled(video)) {
                    "-map [a] -c:a aac -b:a 96k -f mp4"
                } else {
                    "-map 0:v -map [a] -c:v copy -f mp4 -async 1"
                }
                val exe = "-y $inputsSection -filter_complex $filterSection $outputSection $filePath"

                try {
                    FFmpegKitConfig.enableStatisticsCallback { statistics ->
                        val loadingProgress =
                            ((statistics.time.toFloat() / (episodeData.duration * 1000f)) * 100000f).toInt()
                        presenter.presentLoadingProgress(loadingProgress)
                    }

                    ffmpegSession = FFmpegKit.execute(exe)

                    if (ReturnCode.isSuccess(ffmpegSession?.returnCode)) {
                        val processingDuration =
                            (System.currentTimeMillis() - startMillis) / 1000f
                        mixpanelAnalytics.REVIEW_AUDIO_WAS_PROCESSED(
                            episodeInfoData!!.name,
                            episodeInfoData.courseTitle,
                            processingDuration
                        )
                        withContext(Dispatchers.Main) {
                            presenter.presentVideo(filePath, isNative)
                        }
                    } else {
                        withContext(Dispatchers.Main) {
                            requestClose()
                        }
                    }
                } finally {
                    FFmpegKitConfig.enableStatisticsCallback(null)
                }
            } else {
                withContext(Dispatchers.Main) {
                    requestClose()
                }
            }
        }
    }

    private fun findSegmentIndex(milliseconds: Int): Int {
        val timeline = episodeData?.timeline ?: return -1
        for (i in timeline.indices) {
            val segment = timeline[i]
            if (segment.startTime <= milliseconds && segment.endTime >= milliseconds) {
                return i
            }
        }
        return -1
    }

    private fun setEmptySegment() {
        subtitlesService.setSubtitles(
            SubtitlesService.Subtitles("", "", false, "", ArrayList())
        )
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
            localStorage.currentLanguage != "en"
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

    override fun requestWatchAgain() {
    }

    override fun requestSeekOn(millis: Int, currentPosition: Int, duration: Int) {
        if (isSeeking) {
            return
        }
        isSeeking = true
        val target = currentPosition + millis
        if (target > duration) {
            presenter.seekTo(duration)
            return
        }
        presenter.seekTo(target.coerceAtLeast(0))
    }

    override fun requestSeekTo(percent: Int, duration: Int) {
        if (isSeeking) {
            return
        }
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
        val segment = episodeData?.timeline?.get(segmentIndex) ?: return
        subtitlesService.setSubtitles(
            SubtitlesService.Subtitles(
                segment.subtitlesSource,
                segment.subtitlesTarget,
                segment.recognition,
                segment.subtitlesAudio ?: "",
                emptyList()
            )
        )
        val segmentsProgress = episodeInfoData?.progress?.segmentsProgress ?: return
        val segmentProgress = segmentsProgress.find { it.segmentId == segment.id }
        if (segment.recognition && segmentProgress != null) {
            presenter.presentRecognitionPhrase(
                segment.subtitlesSource,
                segment.subtitlesSource.getRecognizedWordsIndices(segmentProgress.recognizedText)
            )
        }
    }

    override fun notifySeekingWasCompleted() {
        isSeeking = false
    }

    override fun requestToChangeVideo(isNative: Boolean) {
        this.isNative = isNative
        needToSeek = true
        if (isNative) {
            val native = episodeData?.nativeVideo ?: ""
            if (EpisodeMedia.isBundled(native)) {
                launch(Dispatchers.IO) {
                    val playable = downloaderService.downloadFile(native, null) ?: ""
                    withContext(Dispatchers.Main) { presenter.presentVideo(playable, true) }
                }
            } else {
                presenter.presentVideo(native, isNative)
            }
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
            episodeInfoData?.name ?: "",
            episodeInfoData?.courseTitle ?: "",
            episodeMode,
            source
        )
    }

    companion object {
        const val TAG = "ReviewV2Interactor"
    }
}
