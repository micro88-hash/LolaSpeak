package com.lolaspeak.lolaspeak.modules.tips.interactor

import com.danikula.videocache.HttpProxyCacheServer
import com.lolaspeak.lolaspeak.extensions.getRecognizedWordsIndices
import com.lolaspeak.lolaspeak.modules.favoritesadd.model.FavoritesWordsAddedSource
import com.lolaspeak.lolaspeak.modules.feedback.model.IssueReportSource
import com.lolaspeak.lolaspeak.modules.practice.model.PracticeState
import com.lolaspeak.lolaspeak.modules.tips.model.TipsPlaybackSpeed
import com.lolaspeak.lolaspeak.modules.tips.model.TipsSource
import com.lolaspeak.lolaspeak.modules.tips.networking.TipsNetworkingInput
import com.lolaspeak.lolaspeak.modules.tips.presenter.TipsPresenterInput
import com.lolaspeak.lolaspeak.modules.words.model.WordsCollectionKind
import com.lolaspeak.lolaspeak.networking.model.episodetips.TipsData
import com.lolaspeak.lolaspeak.networking.model.practice.SegmentData
import com.lolaspeak.lolaspeak.networking.model.tips.TipData
import com.lolaspeak.lolaspeak.networking.model.tips.TipsProgressRequestData
import com.lolaspeak.lolaspeak.networking.model.watchvideo.WatchVideoProgressRequestData
import com.lolaspeak.lolaspeak.notifications.ScheduledNotificationContentHelper
import com.lolaspeak.lolaspeak.services.analytics.internal.InternalAnalyticsInput
import com.lolaspeak.lolaspeak.services.analytics.internal_v2.InternalAnalyticsV2Input
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.MixpanelAnalyticsInput
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.model.Source
import com.lolaspeak.lolaspeak.services.localstorage.LocalStorageInput
import com.lolaspeak.lolaspeak.services.recognizer.RecognizerInput
import com.lolaspeak.lolaspeak.services.user.User
import com.lolaspeak.lolaspeak.services.user.UserInput
import java.util.UUID
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.MainScope
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

class TipsInteractor(
    private val presenter: TipsPresenterInput,
    private val tipsNetworking: TipsNetworkingInput,
    private val internalAnalytics: InternalAnalyticsInput,
    private val internalAnalyticsV2: InternalAnalyticsV2Input,
    private val mixpanelAnalytics: MixpanelAnalyticsInput,
    private val localStorage: LocalStorageInput,
    private val proxy: HttpProxyCacheServer,
    private val recognizer: RecognizerInput,
    private val tipId: Int,
    private val unitId: Int?,
    private val episodeId: Int,
    private val source: Source,
    private val tipsSource: TipsSource,
    private val intentTipsData: TipsData?,
    private val showSettings: Boolean,
    private val showFavorites: Boolean,
) : TipsInteractorInput, CoroutineScope by MainScope(), RecognizerInput.Callback {

    private val user: UserInput = User()
    private var currentTipIndex = 0
    private var currentSegmentIndex = -1
    private var state: PracticeState = PracticeState.PAUSED
    private var tipsData: TipsData? = null
    private var progress = 0
    private var subtitlesEnabled = localStorage.subtitlesEnabled()
    private var translationsEnabled = localStorage.translationsEnabled() &&
        localStorage.currentLanguage != "en"
    private var lastCongratulatedIndex: Int? = null
    private val recognizedPhrases = HashMap<Int, String>()
    private val finishedTips = linkedSetOf<Int>()
    private var nextVideoModalVisible = false
    private var playbackSpeed = TipsPlaybackSpeed.NORMAL
    private val practiceSessionId = UUID.randomUUID().toString()
    private val isStruggles = source == Source.STRUGGLE_TIPS

    private val tipData: TipData?
        get() = tipsData?.tips?.getOrNull(currentTipIndex)

    private val segmentData: SegmentData?
        get() {
            if (currentSegmentIndex < 0) return null
            return tipData?.timeline?.getOrNull(currentSegmentIndex)
        }

    override fun initialize() {
        recognizer.setListener(this)
        presenter.presentSettingsButton(showSettings)
        presenter.presentFavoritesButton(showFavorites)
        launch(Dispatchers.IO) {
            tipsData = intentTipsData ?: when (tipsSource) {
                TipsSource.EPISODE_TIPS -> {
                    if (unitId != null) {
                        tipsNetworking.getEpisodeTipsFromJourney(episodeId, unitId)
                    } else {
                        tipsNetworking.getEpisodeTips(episodeId)
                    }
                }
                TipsSource.TIP -> tipsNetworking.getTip(tipId)
                TipsSource.JOURNEY_VIDEO,
                TipsSource.INBOX_VIDEO,
                TipsSource.WATCH_VIDEO -> tipsNetworking.getWatchVideo(tipId)
            }
            withContext(Dispatchers.Main) {
                startPlayingTips()
            }
            // Analytics continue on IO (outer dispatcher after Main resume)
            if (!isStruggles && tipsData != null) {
                val fromJourney = source == Source.JOURNEY
                when (tipsSource) {
                    TipsSource.EPISODE_TIPS -> {
                        val tipIds = tipsData!!.tips.map { it.id }
                        internalAnalyticsV2.tipsOpen(tipIds, episodeId, practiceSessionId, fromJourney)
                    }
                    TipsSource.JOURNEY_VIDEO, TipsSource.WATCH_VIDEO -> {
                        internalAnalyticsV2.watchVideoStart(tipId, practiceSessionId, fromJourney)
                    }
                    else -> Unit
                }
            }
        }
    }

    private fun startPlayingTips() {
        val data = tipsData
        if (data == null) {
            closeModule()
            return
        }
        if (data.nextVideo != null) {
            presenter.bindNextVideoModalData(data.nextVideo)
        }
        currentTipIndex = 0
        state = PracticeState.PAUSED
        val needsPermissions = data.tips.any { tip ->
            tip.timeline.any { it.recognition }
        }
        if (needsPermissions) {
            presenter.presentPermissionsRequest()
        } else {
            onPermissionsGranted()
        }
    }

    override fun onPermissionsGranted() {
        val data = tipsData ?: return
        val size = data.tips.size
        if (size > 1) {
            presenter.presentTipsCount(size)
        }
        presenter.setSeekByTouchingScreenSides(size > 1)
        playIndex(currentTipIndex)
    }

    override fun playAgain() {
        nextVideoModalVisible = false
        requestStopNextVideoTimer()
        presenter.hideNextVideoModal()
        startPlayingTips()
    }

    override fun requestNextRecommendedVideo() {
        nextVideoModalVisible = false
        requestStopNextVideoTimer()
        presenter.hideNextVideoModal()
        presenter.presentLoaderState(true)
        val nextVideo = tipsData?.nextVideo ?: return
        val nextVideoId = nextVideo.id
        launch(Dispatchers.IO) {
            tipsData = tipsNetworking.getWatchVideo(nextVideoId)
            withContext(Dispatchers.Main) {
                startPlayingTips()
            }
        }
    }

    override fun requestStartNextVideoTimer() {
        if (nextVideoModalVisible) {
            presenter.startNextVideoTimer()
        }
    }

    override fun requestStopNextVideoTimer() {
        presenter.stopNextVideoTimer()
    }

    override fun requestAddToFavorites(wordsCollectionKind: WordsCollectionKind, wordsUserPackId: Int) {
        val segment = segmentData ?: return
        val pronunciation = segment.pronunciation ?: return

        val favoritesSource = when (source to tipsSource) {
            Source.JOURNEY to TipsSource.EPISODE_TIPS -> FavoritesWordsAddedSource.JOURNEY_TIP
            Source.JOURNEY to TipsSource.JOURNEY_VIDEO -> FavoritesWordsAddedSource.JOURNEY_VIDEO
            Source.INBOX to TipsSource.INBOX_VIDEO -> FavoritesWordsAddedSource.INBOX_TIP
            Source.PRONUNCIATION_DETAILS to TipsSource.WATCH_VIDEO -> FavoritesWordsAddedSource.PRONUNCIATION_DETAILS_TIP
            Source.EPISODE_INFO to TipsSource.EPISODE_TIPS -> FavoritesWordsAddedSource.SPEAK_EPISODE_TIP
            else -> FavoritesWordsAddedSource.WATCH_TIP
        }
        presenter.presentFavoritesScreen(
            pronunciation.id,
            segment.subtitlesSource,
            segment.subtitlesTarget,
            favoritesSource,
            tipData?.id ?: -1,
            episodeId,
            wordsCollectionKind,
            wordsUserPackId,
        )
    }

    override fun favoritesClosed() {
        requestPlay()
    }

    override fun requestWordsCollectionSelector() {
        presenter.presentWordsCollectionSelector()
    }

    private fun findSegmentIndex(milliseconds: Int): Int {
       val tipData = tipData ?: return 0
        tipData.timeline.forEachIndexed { index, segment ->
            if (segment.startTime <= milliseconds && segment.endTime >= milliseconds) {
                return index
            }
        }
        return -1
    }

    private fun playIndex(idx: Int) {
        val tipsData = tipsData ?: return
        val tipData = tipData ?: return
        if (idx < 0 || idx > tipsData.tips.size - 1) return

        currentSegmentIndex = -1
        lastCongratulatedIndex = null
        currentTipIndex = idx
        recognizedPhrases.clear()
        presenter.presentLoaderState(true)
        val video = tipData.video ?: ""
        presenter.presentVideo(proxy.getProxyUrl(video))
        presenter.presentTitle(tipData.name)
        recognizer.stop()
        launch(Dispatchers.IO) {
            if (tipsSource == TipsSource.TIP || tipsSource == TipsSource.EPISODE_TIPS) {
                tipsNetworking.saveTipProgress(
                    TipsProgressRequestData(
                        tipId = tipData.id,
                        completed = false,
                        journeyUnitId = unitId,
                    ),
                )
            } else {
                tipsNetworking.saveWatchProgress(
                    WatchVideoProgressRequestData(
                        videoId = tipData.id,
                        completed = false,
                        source = tipsSource.name,
                        journeyUnitId = unitId,
                    ),
                )
            }
        }
    }

    private fun seekVideoTo(time: Int) {
        presenter.presentLoaderState(true)
        presenter.seekVideoTo(time)
    }

    private fun setState(newState: PracticeState) {
        val wasPaused = state == PracticeState.PAUSED || state == PracticeState.WAITING_FOR_RECOGNITION
        val isPaused = newState == PracticeState.PAUSED || newState == PracticeState.WAITING_FOR_RECOGNITION
        state = newState
        presenter.presentState(newState)
        if (isPaused != wasPaused) {
            if (isPaused) {
                presenter.pause()
            } else {
                presenter.play()
            }
        }
        if (newState == PracticeState.WAITING_FOR_RECOGNITION) {
            presenter.presentTextToSpeechEnabled(true)
        } else {
            presenter.presentTextToSpeechEnabled(false)
        }
        if (newState == PracticeState.RECOGNITION) {
            val key = "${segmentData?.id}-$currentSegmentIndex"
            recognizer.start(
                key,
                currentSegmentIndex,
                false,
                segmentData?.subtitlesSource ?: "",
            )
            presenter.presentFavoritesButtonState(false)
        } else {
            recognizer.stop()
        }
    }

    private fun setEmptySegment() {
        setState(PracticeState.PLAYING)
        presenter.presentSubtitles(segmentData, false, false)
        recognizer.stop()
    }

    private fun calculateRecognitionProgress(time: Int) {
        val segment = segmentData ?: return
        if (!segment.recognition) return
        val duration = segment.endTime - segment.startTime
        val elapsed = time - segment.startTime
        val progressPercent = (elapsed * 100.0f) / duration
        presenter.presentRecognitionProgress(progressPercent)
    }

    override fun requestPlay() {
        if (nextVideoModalVisible ||
            state == PracticeState.WAITING_FOR_RECOGNITION ||
            state == PracticeState.RECOGNITION
        ) {
            return
        }
        setState(PracticeState.PLAYING)
    }

    override fun requestPause() {
        if (state == PracticeState.WAITING_FOR_RECOGNITION || state == PracticeState.RECOGNITION) {
            return
        }
        setState(PracticeState.PAUSED)
    }

    override fun requestRecognition() {
        setState(PracticeState.RECOGNITION)
    }

    override fun requestNextVideo() {
        val currentTip = tipData ?: return
        presenter.hideSubtitles()
        currentSegmentIndex = -1
        setState(PracticeState.PAUSED)
        val lastRecognition = currentTip.timeline.lastOrNull { it.recognition }
        val lastRecognitionStart = lastRecognition?.startTime ?: 0
        if (progress < lastRecognitionStart) {
            if (lastRecognition != null) {
                seekVideoTo(lastRecognition.startTime)
                return
            }
        }
        val shouldClose = tipsData == null || currentTipIndex >= tipsData!!.tips.size - 1
        saveTipWasFinished(shouldClose)
        if (!shouldClose) {
            playIndex(currentTipIndex + 1)
        }
    }

    override fun requestRewindForward() {
        val currentTip = tipData ?: return
        presenter.hideSubtitles()
        setState(PracticeState.PAUSED)
        if (currentSegmentIndex < currentTip.timeline.size - 1) {
            seekVideoTo(currentTip.timeline[currentSegmentIndex + 1].startTime)
            return
        }
        val shouldClose = tipsData == null || currentTipIndex >= tipsData!!.tips.size - 1
        saveTipWasFinished(shouldClose)
        if (!shouldClose) {
            playIndex(currentTipIndex + 1)
        }
    }

    override fun requestPrevVideo() {
        presenter.hideSubtitles()
        val firstRecognitionStart = tipData?.timeline?.lastOrNull { it.recognition }?.startTime
        val recognitionStart = firstRecognitionStart ?: 0
        if (progress > recognitionStart && state != PracticeState.WAITING_FOR_RECOGNITION) {
            currentSegmentIndex = -1
            setState(PracticeState.PAUSED)
            if (firstRecognitionStart != null) {
                seekVideoTo(firstRecognitionStart)
                return
            }
        }
        if (currentTipIndex == 0 || state == PracticeState.WAITING_FOR_RECOGNITION) {
            currentSegmentIndex = -1
            setState(PracticeState.PAUSED)
            seekVideoTo(0)
            currentSegmentIndex = -1
            setState(PracticeState.PLAYING)
            return
        }
        currentSegmentIndex = -1
        setState(PracticeState.PAUSED)
        playIndex(currentTipIndex - 1)
        tipData?.timeline?.firstOrNull { it.recognition }?.let {
            seekVideoTo(it.startTime)
        }
    }

    override fun requestRewindBackward() {
        presenter.hideSubtitles()
        setState(PracticeState.PAUSED)
        if (currentSegmentIndex > 0) {
            val previousSegment = tipData?.timeline?.getOrNull(currentSegmentIndex - 1)
            if (previousSegment != null) {
                seekVideoTo(previousSegment.startTime)
                return
            }
        }
        if (currentTipIndex == 0 || state == PracticeState.WAITING_FOR_RECOGNITION) {
            currentSegmentIndex = -1
            setState(PracticeState.PAUSED)
            seekVideoTo(0)
            currentSegmentIndex = -1
            setState(PracticeState.PLAYING)
            return
        }
        currentSegmentIndex = -1
        setState(PracticeState.PAUSED)
        playIndex(currentTipIndex - 1)
        tipData?.timeline?.lastOrNull()?.let { seekVideoTo(it.startTime) }
    }

    override fun setProgress(progress: Int, duration: Int) {
        this.progress = progress
        presenter.presentProgress(currentTipIndex, (progress * 100000.0f / duration).toInt())
        calculateRecognitionProgress(progress)
        val timeline = tipData?.timeline
        var segmentIndex = -1
        if (timeline != null) {
            for ((i, segment) in timeline.withIndex()) {
                if (progress >= segment.startTime && progress <= segment.endTime) {
                    segmentIndex = i
                    break
                }
            }
        }
        if (currentSegmentIndex == segmentIndex) return
        currentSegmentIndex = segmentIndex
        if (segmentIndex == -1) {
            setEmptySegment()
            return
        }
        val segment = segmentData ?: return
        presenter.presentSubtitles(segment, subtitlesEnabled, translationsEnabled)
        var showSlowDownTooltip = false
        if (source != Source.STRUGGLE_TIPS &&
            currentSegmentIndex == 3 &&
            playbackSpeed != TipsPlaybackSpeed.SLOW &&
            !localStorage.getTipsSlowDownTooltipShown(user.id)
        ) {
            localStorage.setTipsSlowDownTooltipShown(user.id, true)
            showSlowDownTooltip = true
        }
        when {
            segment.recognition -> setState(PracticeState.WAITING_FOR_RECOGNITION)
            showSlowDownTooltip -> {
                setState(PracticeState.PAUSED)
                presenter.presentSlowDownTooltip()
            }
            else -> setState(PracticeState.PLAYING)
        }
    }

    override fun requestUpdateSpeed() {
        playbackSpeed = playbackSpeed.next
        presenter.presentRateState(playbackSpeed)
    }

    override fun requestSettingsMenu() {
        requestPause()
        requestStopNextVideoTimer()
        presenter.presentSettingsMenu(
            localStorage.subtitlesEnabled(),
            localStorage.translationsEnabled(),
            localStorage.currentLanguage != "en",
        )
    }

    override fun requestChangeSubtitlesState(value: Boolean) {
        subtitlesEnabled = value
        localStorage.setSubtitlesEnabled(value)
    }

    override fun requestChangeTranslationsState(value: Boolean) {
        translationsEnabled = value
        localStorage.setTranslationsEnabled(value)
    }

    private fun saveTipWasFinished(shouldCloseModule: Boolean) {
        val tip = tipData ?: return
        finishedTips.add(tip.id)
        trackUserSegmentFinishedEvent()
        if (shouldCloseModule) {
            presenter.presentLoaderState(false)
        }
        launch(Dispatchers.IO) {
            if (tipsSource == TipsSource.TIP || tipsSource == TipsSource.EPISODE_TIPS) {
                tipsNetworking.saveTipProgress(TipsProgressRequestData(tip.id, true, unitId))
                internalAnalytics.eventTipFinished()
            } else {
                tipsNetworking.saveWatchProgress(
                    WatchVideoProgressRequestData(tip.id, true, tipsSource.name, unitId)
                )
                internalAnalytics.eventWatchVideoFinished()
            }
            if (shouldCloseModule) {
                withContext(Dispatchers.Main) {
                    if (tipsSource != TipsSource.JOURNEY_VIDEO && tipsData?.nextVideo != null) {
                        nextVideoModalVisible = true
                        presenter.showNextVideoModal()
                        presenter.startNextVideoTimer()
                    } else {
                        closeModule()
                    }
                }
                // V2 finish analytics continue on IO (outer dispatcher after Main resume)
                if (!isStruggles) {
                    when (tipsSource) {
                        TipsSource.EPISODE_TIPS -> {
                            internalAnalyticsV2.tipsFinish(practiceSessionId)
                        }
                        TipsSource.JOURNEY_VIDEO, TipsSource.WATCH_VIDEO -> {
                            internalAnalyticsV2.watchVideoFinish(practiceSessionId)
                        }
                        else -> Unit
                    }
                }
            }
        }
        ScheduledNotificationContentHelper.updateLastActivity(localStorage)
    }

    override fun closeButtonClicked() {
        closeModule()
        launch(Dispatchers.IO) {
            if (!isStruggles && tipsData != null) {
                when (tipsSource) {
                    TipsSource.EPISODE_TIPS -> {
                        var completionRate = 0f
                        if (tipsData!!.tips.isNotEmpty()) {
                            completionRate = finishedTips.size.toFloat() / tipsData!!.tips.size
                        }
                        internalAnalyticsV2.tipsClose(practiceSessionId, completionRate)
                    }
                    TipsSource.JOURNEY_VIDEO, TipsSource.WATCH_VIDEO -> {
                        val watchVideo = tipsData!!.tips.firstOrNull()
                        var completionRate = 0f
                        if (watchVideo != null) {
                            completionRate = (progress / 1000f) / watchVideo.duration
                        }
                        internalAnalyticsV2.watchVideoClose(practiceSessionId, completionRate)
                    }
                    else -> Unit
                }
            }
        }
    }

    override fun closeModule() {
        presenter.setFinishedTipsCountResult(finishedTips.size)
        presenter.closeModule()
    }

    override fun onWordClicked(word: String) {
        presenter.presentTextToSpeech(word)
    }

    override fun reportIssue() {
        val tipIdOrZero = tipData?.id ?: 0
        val issueSource = if (
            listOf(
                TipsSource.JOURNEY_VIDEO,
                TipsSource.WATCH_VIDEO,
                TipsSource.INBOX_VIDEO,
            ).contains(tipsSource)
        ) {
            IssueReportSource.WATCH_VIDEOS
        } else {
            IssueReportSource.TIPS
        }
        presenter.presentIssueReportModal(tipIdOrZero, issueSource)
    }

    private fun trackUserSegmentFinishedEvent() {
        val currentTip = tipData ?: return
        val filtered = recognizedPhrases.filter { (index, hypothesis) ->
            hypothesis.isNotEmpty() &&
                index >= 0 &&
                index < currentTip.timeline.size
        }
        for ((index, hypothesis) in filtered) {
            val segment = currentTip.timeline[index]
            mixpanelAnalytics.TIPS_SEGMENT_FINISHED(
                currentTip.name,
                tipsData?.episodeName ?: "",
                index,
                0,
                segment.subtitlesSource,
                hypothesis,
            )
        }
    }

    override fun onRecognized(index: Int, hypothesis: String) {
        val recognition = segmentData?.recognition == true
        if (!recognition) return
        
        recognizedPhrases[index] = hypothesis
        val segment = segmentData!!
        val recognizedIndices = segment.subtitlesSource.getRecognizedWordsIndices(hypothesis)
        presenter.presentRecognitionPhrases(recognizedIndices)
        val sourceWordCount = segment.subtitlesSource.trim().split(" ").size
        if (recognizedIndices.size == sourceWordCount) {
            if (lastCongratulatedIndex == null || lastCongratulatedIndex != index) {
                lastCongratulatedIndex = index
                presenter.congratulate()
            }
        }
    }

    override fun onUserIsSpeaking(isSpeaking: Boolean) {
        presenter.presentRecognitionAnimation(isSpeaking)
    }

    override fun onError(error: String) = Unit

    override fun onFileRecorded(index: Int, filepath: String) = Unit

    override fun onFinalResult(index: Int, hypothesis: String) = Unit

    override fun onRecognitionStart() = Unit

    override fun onUserSpeechAmplitude(amplitude: Int) = Unit

    companion object {
        const val TAG = "TipsInteractor"
    }
}
