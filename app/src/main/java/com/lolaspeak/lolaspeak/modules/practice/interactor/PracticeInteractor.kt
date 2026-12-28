package com.lolaspeak.lolaspeak.modules.practice.interactor

import android.util.Log
import com.danikula.videocache.HttpProxyCacheServer
import com.lolaspeak.lolaspeak.extensions.cleaned
import com.lolaspeak.lolaspeak.extensions.getRecognizedWordsIndices
import com.lolaspeak.lolaspeak.modules.favoritesadd.model.FavoritesWordsAddedSource
import com.lolaspeak.lolaspeak.modules.firstlaunch.model.EnglishLevel
import com.lolaspeak.lolaspeak.modules.languages.helpers.UserLanguageHelper
import com.lolaspeak.lolaspeak.modules.practice.model.PracticeMode
import com.lolaspeak.lolaspeak.modules.practice.model.PracticeState
import com.lolaspeak.lolaspeak.modules.practice.networking.PracticeNetworkingInput
import com.lolaspeak.lolaspeak.modules.practice.presenter.PracticePresenterInput
import com.lolaspeak.lolaspeak.modules.practice.services.ShuffleRandomizer
import com.lolaspeak.lolaspeak.modules.practice.services.SubtitlesService
import com.lolaspeak.lolaspeak.modules.words.model.WordsCollectionKind
import com.lolaspeak.lolaspeak.networking.UploadService
import com.lolaspeak.lolaspeak.networking.model.common.AlignedTextItem
import com.lolaspeak.lolaspeak.networking.model.practice.EpisodeData
import com.lolaspeak.lolaspeak.networking.model.practice.EpisodeProgressRequest
import com.lolaspeak.lolaspeak.networking.model.practice.SegmentProgress
import com.lolaspeak.lolaspeak.networking.model.pronunciation.PronunciationProgressRequestData
import com.lolaspeak.lolaspeak.notifications.ScheduledNotificationContentHelper
import com.lolaspeak.lolaspeak.services.analytics.internal.InternalAnalyticsInput
import com.lolaspeak.lolaspeak.services.analytics.internal_v2.InternalAnalyticsV2Input
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.MixpanelAnalyticsInput
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.model.EpisodeMode
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.model.PermissionsResult
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.model.PermissionsType
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.model.Source
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.model.TrainingSetting
import com.lolaspeak.lolaspeak.services.localstorage.LocalStorageInput
import com.lolaspeak.lolaspeak.services.pronunciation.PronunciationServiceType
import com.lolaspeak.lolaspeak.services.pronunciation.model.PronunciationResponse
import com.lolaspeak.lolaspeak.services.recognizer.RecognizerInput
import com.lolaspeak.lolaspeak.services.remoteconfig.RemoteConfigServiceInput
import com.lolaspeak.lolaspeak.services.remoteconfig.model.VideoPracticeWizardSpeedSettings
import com.lolaspeak.lolaspeak.services.user.User
import com.lolaspeak.lolaspeak.services.user.UserInput
import java.util.UUID
import kotlin.math.ceil
import kotlin.math.roundToInt
import kotlin.text.Regex
import kotlinx.coroutines.CoroutineScope
import com.lolaspeak.lolaspeak.services.obb.EpisodeMedia
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.MainScope
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

class PracticeInteractor(
    private val presenter: PracticePresenterInput,
    private val recognizer: RecognizerInput,
    private val pronunciationService: PronunciationServiceType,
    private val networking: PracticeNetworkingInput,
    private val episodeId: Int,
    private val unitId: Int?,
    private val nonePauseMode: Boolean,
    private val useReadAndSpeakMode: Boolean,
    private val improveEpisodesPronunciation: Boolean,
    private val activitySource: Source,
    private val remoteConfigService: RemoteConfigServiceInput,
    private val internalAnalytics: InternalAnalyticsInput,
    private val internalAnalyticsV2: InternalAnalyticsV2Input,
    private val mixpanelAnalytics: MixpanelAnalyticsInput,
    private val localStorage: LocalStorageInput,
    private val proxy: HttpProxyCacheServer
) : PracticeInteractorInput, CoroutineScope by MainScope() {

    private val user: UserInput = User()
    private val randomizer = ShuffleRandomizer()
    private var recognizedSegments = 0
    private var currentIndex = -1
    private var settingMenuOpened = false
    private var closeMenuOpened = false
    private var currentPracticeMode = PracticeMode.READ_SPEAK
    private var currentPracticeState = PracticeState.PLAYING
    private var rateIsSlower = false
    private var seeking = false
    private var wasRewind = false
    private var shuffleMode = true
    private var currentSegmentTime = 0
    private var currentSegmentStartTime = 0
    private val phrasesResults = HashMap<Int, PronunciationProgressRequestData>()
    private val subtitlesService = SubtitlesService(localStorage.currentLanguage) { subtitles ->
        presenter.presentSubtitles(subtitles)
    }
    private val recognizedPhrases = HashMap<Int, String>()
    private val recordedFiles = HashMap<Int, String>()
    private var wasNotRecognized = false
    private var numberOfAttempts = 0
    private var lastRecognitionSegmentIndex = -1
    private var lastWordWasNotRecognized = false
    private val pronunciationSettings = remoteConfigService.getPronunciationSettings()
    private lateinit var videoPracticeWizardSpeedSettings: VideoPracticeWizardSpeedSettings
    private var episode: EpisodeData? = null
    private val segmentProgressList = ArrayList<SegmentProgress>()
    private var progress = 0
    private var needToSeekTo: Int? = null
    private var currentAlignedTextItem: AlignedTextItem? = null
    private val practiceSessionId: String = UUID.randomUUID().toString()

    override fun initialize() {
        setRecognizerListener()
        val servers = remoteConfigService.getAndroidPronunciationServers()
        val serverUrl = if (servers.isNotEmpty()) {
            servers.random()
        } else {
            ""
        }
        pronunciationService.setServerUrl(serverUrl)
        if (nonePauseMode) {
            presenter.presentModesSetting(false)
        }
        launch(Dispatchers.IO) {
            val episodeData = if (activitySource == Source.JOURNEY && unitId != null) {
                networking.getData(episodeId, unitId)
            } else {
                networking.getData(episodeId)
            }
            if (episodeData == null) {
                presenter.leaveEpisode()
                return@launch
            }
            episode = episodeData
            val video = episodeData.video
            if (video == null) {
                presenter.leaveEpisode()
                return@launch
            }
            // Offline the episode is its soundtrack in the OBB (EpisodeMedia); only a CDN file goes through the cache.
            val audioOnly = EpisodeMedia.isBundled(video)
            val proxiedVideo = if (audioOnly) video else proxy.getProxyUrl(video)
            episodeData.video = proxiedVideo
            internalAnalyticsV2.episodeStart(
                episodeId,
                nonePauseMode,
                practiceSessionId,
                activitySource == Source.JOURNEY
            )
            withContext(Dispatchers.Main) {
                requestInitialPracticeMode()
                presenter.presentCounter(episodeData.name, nonePauseMode)
                presenter.prepareAudioTracks(episodeData.timeline)
                if (audioOnly) {
                    presenter.presentEpisodeCover(episodeId)
                    presenter.presentVideo(proxiedVideo)
                } else if (episodeData.name == FIRST_EPISODE_NAME) {
                    presenter.presentFirstEpisodeLocalVideo()
                } else {
                    presenter.presentVideo(proxiedVideo)
                }
                presenter.presentFavoritesButton(episodeData.name != FIRST_EPISODE_NAME)
                subtitlesService.setTranslationSubtitlesEnabledSetting(localStorage.translationsEnabled())
                subtitlesService.setActorSubtitlesEnabledSetting(localStorage.subtitlesEnabled())
                var episodeMode = EpisodeMode.PRACTICE
                if (nonePauseMode) {
                    episodeMode = EpisodeMode.ACTION
                }
                mixpanelAnalytics.EPISODE_START(
                    episodeData.name,
                    episodeData.courseTitle ?: "",
                    episodeMode,
                    activitySource
                )
            }
        }
        videoPracticeWizardSpeedSettings = remoteConfigService.getVideoPracticeWizardSpeedSettings()
    }

    override fun setVideoProgress(milliseconds: Int) {
        val episodeData = episode ?: return
        if (milliseconds == 0) {
            currentIndex = -1
        }
        progress = milliseconds
        presenter.presentCurrentProgress(
            ceil(milliseconds * 1000.0 / episodeData.duration).toInt()
        )
        val segmentIndex = findSegmentIndex(milliseconds)
        currentSegmentTime = milliseconds - currentSegmentStartTime
        setCurrentSegmentProgress(milliseconds, segmentIndex)
        if (segmentIndex < 0) {
            setEmptySegment()
            return
        }
        if (segmentIndex != currentIndex &&
            currentSegmentIsInteractive() &&
            wasNotRecognized &&
            numberOfAttempts < 2
        ) {
            numberOfAttempts++
            requestRewindBackward()
            return
        }
        if (segmentIndex != currentIndex || wasRewind) {
            Log.d(">>>>>", currentIndex.toString())
            wasRewind = false
            currentIndex = segmentIndex
            currentAlignedTextItem = null
            applySegmentModifiers()
            if (lastWordWasNotRecognized && !rateIsSlower) {
                checkTooFastWizard()
            }
            lastWordWasNotRecognized = false
            checkModeTooltipAndPlay()
        }
    }

    private fun checkModeTooltipAndPlay() {
        if (nonePauseMode || useReadAndSpeakMode) return
        val episodeData = episode
        if ((episodeData == null || !episodeData.readAndSpeakOnly) &&
            !localStorage.getPracticeModeTooltipShown(user.id)
        ) {
            localStorage.setPracticeModeTooltipShown(user.id, true)
            requestPause()
            presenter.presentPracticeModeTooltip()
        }
    }

    private fun checkTooFastWizard() {
        val unrecognizedPhrasesCount = localStorage.getUnrecognizedPhrasesCount(user.id) + 1
        localStorage.setUnrecognizedPhrasesCount(user.id, unrecognizedPhrasesCount)
        val settings = videoPracticeWizardSpeedSettings
        if (unrecognizedPhrasesCount == settings.phrasesCountToShowWizardAfter) {
            localStorage.setUnrecognizedPhrasesCount(user.id, 0)
            localStorage.setTooFastWizardShowsCount(
                user.id,
                localStorage.getTooFastWizardShowsCount(user.id) + 1
            )
            showTooFastWizard()
        }
    }

    private fun showTooFastWizard() {
        requestPause()
        presenter.presentTooFastWizard(true)
    }

    private fun requestInitialPracticeMode() {
        val episodeData = episode
        if (useReadAndSpeakMode || episodeData?.readAndSpeakOnly == true) {
            currentPracticeMode = PracticeMode.READ_SPEAK
            shuffleMode = false
            presenter.presentModesSetting(false)
        } else {
            currentPracticeMode = localStorage.currentPracticeMode
            shuffleMode = localStorage.shufflePracticeMode
        }
        presenter.presentCurrentMode(currentPracticeMode)
        presenter.presentShuffleMode(shuffleMode)
    }

    override fun setPracticeMode(mode: PracticeMode) {
        if (mode == currentPracticeMode) return
        currentPracticeMode = mode
        localStorage.currentPracticeMode = mode
        subtitlesService.setMode(currentPracticeMode)
        presenter.presentCurrentMode(currentPracticeMode)
        if (currentPracticeState == PracticeState.RECOGNITION) {
            requestPause()
        }
        val episodeData = episode
        mixpanelAnalytics.EPISODE_TRAINING_SETTING(
            episodeData?.name.orEmpty(),
            episodeData?.courseTitle.orEmpty(),
            currentIndex,
            trainingSetting
        )
    }

    override fun requestPause() {
        val practiceState = when (currentPracticeState) {
            PracticeState.PLAYING -> PracticeState.PAUSED
            PracticeState.RECOGNITION -> PracticeState.WAITING_FOR_RECOGNITION
            else -> return
        }
        currentPracticeState = practiceState
        recognizer.stop()
        presenter.presentCurrentState(currentPracticeState, currentPracticeMode)
        if (currentSegmentTime > 0) {
            seekVideoTo(getCurrentSegmentStartTime())
        }
    }

    override fun requestPlay() {
        if (currentPracticeState != PracticeState.WAITING_FOR_RECOGNITION) {
            currentPracticeState = PracticeState.PLAYING
            presenter.presentCurrentState(currentPracticeState, currentPracticeMode)
        }
    }

    override fun destroyServices() {
        recognizer.destroy()
        presenter.destroy()
    }

    override fun setActivityPaused() {
        requestPause()
    }

    override fun setActivityResume() {
    }

    override fun setActivityStop() {
        destroyServices()
    }

    override fun requestRecognition() {
        if (currentIndex < 0 || episode == null) return
        recognizedPhrases.remove(currentIndex)
        presenter.presentRecognitionPhrase(ArrayList(), ArrayList())
        val episodeData = episode ?: return
        val segment = episodeData.timeline[currentIndex]
        currentPracticeState = PracticeState.RECOGNITION
        needToSeekTo?.let { seekTo ->
            presenter.seekVideoTo(seekTo)
            needToSeekTo = null
        }
        if (lastRecognitionSegmentIndex != currentIndex) {
            lastRecognitionSegmentIndex = currentIndex
            numberOfAttempts = 0
        }
        recognizer.start(
            "${segment.id}-$currentIndex",
            currentIndex,
            rateIsSlower,
            segment.subtitlesSource
        )
        presenter.presentCurrentState(currentPracticeState, currentPracticeMode)
        presenter.presentPressToSpeakWizard(false)
    }

    override fun requestRewindForward() {
        val episodeData = episode ?: return
        if (currentPracticeState == PracticeState.RECOGNITION ||
            currentPracticeState == PracticeState.WAITING_FOR_RECOGNITION
        ) {
            return
        }
        val startTime = if (currentIndex >= episodeData.timeline.size - 1) {
            episodeData.duration.toInt() * 1000
        } else {
            episodeData.timeline[currentIndex + 1].startTime
        }
        recognizer.stop()
        seeking = true
        currentPracticeState = PracticeState.PLAYING
        seekVideoTo(startTime)
        presenter.presentCurrentState(currentPracticeState, currentPracticeMode)
    }

    override fun requestRewindBackward() {
        val episodeData = episode ?: return
        var jumpToPreviousSegment = false
        val startTime = if (currentIndex >= 0) {
            val segmentData = if (
                (currentPracticeState == PracticeState.PAUSED ||
                    currentPracticeState == PracticeState.WAITING_FOR_RECOGNITION ||
                    currentSegmentTime <= 1000) &&
                currentIndex > 0
            ) {
                jumpToPreviousSegment = true
                wasNotRecognized = false
                numberOfAttempts = 0
                episodeData.timeline.getOrNull(currentIndex - 1)
            } else {
                episodeData.timeline.getOrNull(currentIndex)
            } ?: run {
                requestLeavingEpisode()
                return
            }
            segmentData.startTime
        } else {
            0
        }
        recognizer.stop()
        wasRewind = !jumpToPreviousSegment
        seeking = true
        currentPracticeState = PracticeState.PLAYING
        seekVideoTo(startTime)
        presenter.presentCurrentState(currentPracticeState, currentPracticeMode)
        recognizedPhrases.remove(currentIndex)
        presenter.presentRecognitionPhrase(ArrayList(), ArrayList())
    }

    override fun requestUpdateSpeed() {
        rateIsSlower = !rateIsSlower
        presenter.presentRateState(rateIsSlower)
        if (currentPracticeState == PracticeState.RECOGNITION) {
            requestPause()
        }
        val episodeData = episode
        if (rateIsSlower) {
            mixpanelAnalytics.EPISODE_VIDEO_SPEED_CHANGED(
                episodeData?.courseTitle.orEmpty(),
                episodeData?.name.orEmpty(),
                currentIndex,
                0.75f
            )
        } else {
            mixpanelAnalytics.EPISODE_VIDEO_SPEED_CHANGED(
                episodeData?.courseTitle.orEmpty(),
                episodeData?.name.orEmpty(),
                currentIndex,
                1.0f
            )
        }
    }

    override fun requestPlayAudio() {
        if (currentPracticeState == PracticeState.WAITING_FOR_RECOGNITION) {
            presenter.playAudio(currentIndex)
        }
    }

    override fun requestPauseAudio() {
        if (currentPracticeState == PracticeState.WAITING_FOR_RECOGNITION) {
            presenter.pauseAudio()
        }
    }

    override fun setProgressAudio(milliseconds: Int, duration: Int) {
        presenter.presentAudioProgress(
            ceil((milliseconds * 100).toFloat() / duration).toInt()
        )
    }

    override fun requestToggleSettingMenu() {
        val wasOpened = settingMenuOpened
        settingMenuOpened = !wasOpened
        if (!wasOpened) {
            requestPause()
            val episodeData = episode
            mixpanelAnalytics.EPISODE_VIDEO_SETTING_OPENED(
                episodeData?.courseTitle.orEmpty(),
                episodeData?.name.orEmpty()
            )
        }
        presenter.presentSettingMenu(
            settingMenuOpened,
            subtitlesService.isTranslationSubtitlesEnabled(),
            subtitlesService.isSubtitlesEnabled(),
            localStorage.currentLanguage != UserLanguageHelper.ENG_LANG_CODE
        )
    }

    override fun notifySettingMenuDismissed() {
        settingMenuOpened = false
    }

    override fun requestToggleCloseMenu() {
        val wasOpened = closeMenuOpened
        closeMenuOpened = !wasOpened
        if (!wasOpened) {
            requestPause()
        }
        presenter.presentCloseMenu(closeMenuOpened)
    }

    override fun requestLeavingEpisode() {
        launch(Dispatchers.IO) {
            episode?.let { episodeData ->
                val completionRate = (progress / 1000.0f) / episodeData.duration
                internalAnalyticsV2.episodeClose(practiceSessionId, completionRate)
            }
        }
        presenter.leaveEpisode()
    }

    override fun switchTranslations(active: Boolean) {
        localStorage.setTranslationsEnabled(active)
        subtitlesService.setTranslationSubtitlesEnabledSetting(active)
    }

    override fun switchPhrases(active: Boolean) {
        localStorage.setSubtitlesEnabled(active)
        subtitlesService.setActorSubtitlesEnabledSetting(active)
    }

    override fun setVideoCompleted() {
        if (activitySource == Source.DEEP_LINK) {
            presenter.leaveEpisode()
            return
        }
        val quality = getQuality()
        presenter.presentActivityResult(quality.roundToInt())
        openRewardScreen(quality)
        val episodeData = episode
        mixpanelAnalytics.EPISODE_FINISH(
            episodeData?.name.orEmpty(),
            episodeData?.courseTitle.orEmpty(),
            nonePauseMode,
            quality.roundToInt(),
            activitySource
        )
        launch(Dispatchers.IO) {
            val completedEpisode = episode ?: return@launch
            networking.saveEpisodesProgress(
                EpisodeProgressRequest(
                    episodeID = completedEpisode.id,
                    trainingQuality = if (nonePauseMode) null else quality,
                    oscarQuality = if (nonePauseMode) quality else null,
                    segmentProgressList = if (nonePauseMode) null else segmentProgressList,
                    journeyUnitId = unitId
                )
            )
            internalAnalytics.eventEpisodeFinished(quality)
            internalAnalyticsV2.episodeFinish(practiceSessionId, quality)
        }
        ScheduledNotificationContentHelper.updateLastActivity(localStorage)
    }

    override fun backToEpisodeInfo() {
        presenter.backToEpisodeInfo()
    }

    override fun notifySeekingCompleted() {
        seeking = false
    }

    override fun notifyModeSettingOpened() {
        val episodeData = episode
        mixpanelAnalytics.EPISODE_TRAINING_SETTING_OPENED(
            episodeData?.courseTitle.orEmpty(),
            episodeData?.name.orEmpty()
        )
    }

    override fun requestRepeat() {
        presenter.presentRepeat()
    }

    override fun onWordClicked(word: String) {
        presenter.presentTextToSpeech(word)
    }

    override fun requestWizardClose() {
        presenter.presentTooFastWizard(false)
        requestPlay()
    }

    override fun requestWizardSlowSpeed() {
        requestUpdateSpeed()
        requestWizardClose()
    }

    override fun reportIssue() {
        requestToggleSettingMenu()
        presenter.presentIssueReportModal(episode?.id ?: -1)
    }

    override fun requestAddToFavorites(
        wordsCollectionKind: WordsCollectionKind,
        wordsUserPackId: Int
    ) {
        val episodeData = episode ?: return
        val segmentData = episodeData.timeline[currentIndex]
        val pronunciation = segmentData.pronunciation ?: return
        needToSeekTo = segmentData.startTime
        val source = if (activitySource == Source.JOURNEY) {
            FavoritesWordsAddedSource.JOURNEY_EPISODE
        } else {
            FavoritesWordsAddedSource.SPEAK_EPISODE
        }
        presenter.presentFavoritesScreen(
            pronunciation.id,
            segmentData.subtitlesSource,
            segmentData.subtitlesTarget,
            source,
            episodeData.id,
            episodeData.courseTitle ?: "",
            wordsCollectionKind,
            wordsUserPackId
        )
    }

    override fun favoritesClosed() {
        val seekTo = needToSeekTo ?: return
        val segmentIndex = findSegmentIndex(seekTo)
        presenter.seekVideoTo(seekTo)
        needToSeekTo = null
        val episodeData = episode
        if (episodeData == null || episodeData.timeline[segmentIndex].recognition) {
            return
        }
        requestPlay()
    }

    override fun trackMicrophonePermissionsResult(permissionsResult: PermissionsResult) {
        mixpanelAnalytics.APPLICATION_PERMISSIONS(
            Source.EPISODE,
            PermissionsType.MICROPHONE,
            permissionsResult
        )
    }

    override fun requestWordsCollectionSelector() {
        val episodeData = episode ?: return
        val segmentData = episodeData.timeline[currentIndex]
        if (segmentData.pronunciation == null) return
        needToSeekTo = segmentData.startTime
        presenter.presentWordsCollectionSelector()
    }

    override fun toggleShuffleMode() {
        shuffleMode = !shuffleMode
        Log.d("toggleShuffleMode", shuffleMode.toString())
        localStorage.shufflePracticeMode = shuffleMode
        presenter.presentCurrentMode(currentPracticeMode)
        presenter.presentShuffleMode(shuffleMode)
        if (shuffleMode) {
            val episodeData = episode
            mixpanelAnalytics.EPISODE_TRAINING_SETTING(
                episodeData?.name.orEmpty(),
                episodeData?.courseTitle.orEmpty(),
                currentIndex,
                TrainingSetting.SHUFFLE_MODE
            )
        }
    }

    private fun openRewardScreen(quality: Float) {
        val episodeData = episode ?: return
        var pronunciationQuality = 0f
        var fluencyQuality = 0f
        var intonationQuality = 0f
        for (phraseProgress in phrasesResults.values) {
            pronunciationQuality += phraseProgress.quality
            fluencyQuality += phraseProgress.fluencyQuality
            intonationQuality += phraseProgress.intonationQuality
        }
        if (phrasesResults.isNotEmpty()) {
            pronunciationQuality /= phrasesResults.size
            fluencyQuality /= phrasesResults.size
            intonationQuality /= phrasesResults.size
        }
        val finishedOscarCount = if (
            nonePauseMode &&
            quality >= 80f &&
            episodeData.lastOscarQuality == null
        ) {
            episodeData.courseEpisodesOscarFinishedCount + 1
        } else {
            episodeData.courseEpisodesOscarFinishedCount
        }
        presenter.presentRewardActivity(
            episodeData.id,
            episodeData.name,
            quality.roundToInt(),
            nonePauseMode,
            improveEpisodesPronunciation,
            episodeData.courseEpisodesCount,
            finishedOscarCount,
            episodeData.courseTitle.orEmpty(),
            if (pronunciationQuality.isNaN()) 0 else pronunciationQuality.roundToInt(),
            if (fluencyQuality.isNaN()) 0 else fluencyQuality.roundToInt(),
            if (intonationQuality.isNaN()) 0 else intonationQuality.roundToInt()
        )
    }

    private fun seekVideoTo(milliseconds: Int) {
        seeking = true
        presenter.seekVideoTo(milliseconds)
        presenter.presentRecognitionPhrase(
            ArrayList(),
            subtitlesService.getVisibleSubtitles().hiddenIndexes
        )
    }

    private fun setRecognizerListener() {
        recognizer.setListener(object : RecognizerInput.Callback {
            override fun onFinalResult(index: Int, hypothesis: String) {
            }

            override fun onUserSpeechAmplitude(amplitude: Int) {
            }

            override fun onRecognized(index: Int, hypothesis: String) {
                Log.d(
                    "onRecognized",
                    "$hypothesis - $index - $currentIndex - $seeking"
                )
                if (index >= 0) {
                    val episodeData = episode
                    if (episodeData != null) {
                        val segmentData = episodeData.timeline[index]
                        val segmentProgress = segmentProgressList.firstOrNull {
                            it.segmentId == segmentData.id
                        }
                        if (segmentProgress == null) {
                            segmentProgressList.add(
                                SegmentProgress(
                                    segmentId = segmentData.id,
                                    file = null,
                                    recognizedText = hypothesis,
                                    quality = 0f
                                )
                            )
                        } else {
                            segmentProgress.recognizedText = hypothesis
                        }
                        recognizedPhrases[index] = hypothesis
                        if (currentIndex == index && !seeking) {
                            val recognizedWords =
                                segmentData.subtitlesSource.getRecognizedWordsIndices(hypothesis)
                            presenter.presentRecognitionPhrase(
                                recognizedWords,
                                subtitlesService.getVisibleSubtitles().hiddenIndexes
                            )
                            val words = segmentData.subtitlesSource
                                .split(Regex(" "))
                                .dropLastWhile { it.isEmpty() }
                                .toTypedArray()
                            if (recognizedWords.size == words.size) {
                                congratulate()
                                lastWordWasNotRecognized = false
                            } else if (
                                !nonePauseMode &&
                                !rateIsSlower &&
                                hypothesis.isNotEmpty() &&
                                words.isNotEmpty()
                            ) {
                                val settings = videoPracticeWizardSpeedSettings
                                if (words.size >= settings.wordsCountInPhraseToCountIt &&
                                    settings.countOfPossibleShows >
                                    localStorage.getTooFastWizardShowsCount(user.id)
                                ) {
                                    lastWordWasNotRecognized =
                                        !hypothesis.contains(words.last())
                                }
                            }
                        }
                    }
                }
                if (hypothesis.isNotEmpty()) {
                    wasNotRecognized = false
                    numberOfAttempts = 0
                }
            }

            override fun onFileRecorded(index: Int, filepath: String) {
                recordedFiles[index] = filepath
                if (!nonePauseMode) {
                    startPronunciationService(index, filepath)
                }
            }

            override fun onError(error: String) {
                errorHandler(error)
            }

            override fun onUserIsSpeaking(isSpeaking: Boolean) {
                presenter.presentSpeakAnimation(isSpeaking)
            }

            override fun onRecognitionStart() {
                wasNotRecognized = true
            }
        })
    }

    private fun startPronunciationService(segmentIndex: Int, filepath: String) {
        val episodeData = episode ?: return
        val segmentData = episodeData.timeline[segmentIndex]
        val phrase = segmentData.pronunciation ?: return
        pronunciationService.setListener(object : PronunciationServiceType.PronunciationListener {
            override fun pronunciationOnRecognized(response: PronunciationResponse, filePath: String) {
                if (phrasesResults[phrase.id] == null) {
                    phrasesResults[phrase.id] = PronunciationProgressRequestData(
                        phraseID = phrase.id,
                        englishLevel = EnglishLevel.INTERMEDIATE.toString()
                    )
                }
                val phraseProgress = phrasesResults[phrase.id]
                if (phraseProgress != null) {
                    phraseProgress.results = response.result
                    phraseProgress.phonemesProbabilities = response.charLevelsProbs
                    phraseProgress.fluencyQuality = response.fluency
                    phraseProgress.intonationQuality = response.intonation
                    phraseProgress.charsPerSecond = response.charsPerSecond
                    val score = PronunciationServiceType.processRecognitionResult(
                        phrase.transcription.cleaned,
                        pronunciationSettings.beginnerSensitivity,
                        response.charLevelsProbs
                    ).score
                    phraseProgress.quality = score
                    saveRecognitionResult(phraseProgress, filePath, segmentData.id)
                }
            }
        })
        pronunciationService.recognize(filepath, phrase.transcription.cleaned)
    }

    private fun saveRecognitionResult(
        phraseProgress: PronunciationProgressRequestData,
        filePath: String,
        segmentId: Int
    ) {
        launch(Dispatchers.IO) {
            val destPath = "audio-files/local/pronunciation/${phraseProgress.phraseID}.wav"

            val audioUrl = UploadService.uploadFile(filePath, destPath) ?: return@launch

            segmentProgressList
                .firstOrNull { it.segmentId == segmentId }
                ?.file = audioUrl
            phraseProgress.audioFile = audioUrl
            networking.pushPhraseProgress(phraseProgress)
        }
    }

    private fun congratulate() {
        recognizer.stop()
        presenter.congratulate()
    }

    private fun errorHandler(err: String) {
        Log.d(TAG, "errorHandler: $err")
    }

    private fun getCurrentSegmentStartTime(): Int {
        if (currentIndex < 0) return 0
        val episodeData = episode ?: return 0

        try {
            return episodeData.timeline[currentIndex].startTime
        } catch (e: IllegalArgumentException) {
            //Sentry.captureMessage("Illegal argument on episode: ${episodeData.name}. ${e.message}")
            requestLeavingEpisode()
        }
        return 0
    }

    private fun findSegmentIndex(milliseconds: Int): Int {
        val episodeData = episode ?: return 0
        episodeData.timeline.forEachIndexed { index, segment ->
            if (segment.startTime <= milliseconds && segment.endTime >= milliseconds) {
                return index
            }
        }
        return -1
    }

    private fun setCurrentSegmentProgress(milliseconds: Int, index: Int) {
        if (index < 0) return
        val episodeData = episode ?: return
        val segmentData = episodeData.timeline[index]
        if (segmentData.recognition) {
            try {
                val percent = (milliseconds - segmentData.startTime).toFloat() /
                    (segmentData.endTime - segmentData.startTime) * 100f
                presenter.presentSegmentProgress(percent)
            } catch (e: IllegalArgumentException) {
                //Sentry.captureMessage("Illegal argument on episode: ${episodeData.name}. ${e.message}")
                requestLeavingEpisode()
            }
            return
        }
        val startTimeSeconds = (milliseconds - segmentData.startTime) / 1000.0f
        val alignedText = segmentData.alignedText
        if (alignedText != null) {
            val alignedItem = alignedText.firstOrNull { item ->
                item.start <= startTimeSeconds && item.end >= startTimeSeconds
            }
            if (alignedItem != null && alignedItem != currentAlignedTextItem) {
                currentAlignedTextItem = alignedItem
                val visibleItems = ArrayList<AlignedTextItem>()
                for (item in alignedText) {
                    if (item.start > startTimeSeconds) break
                    visibleItems.add(item)
                }
                presenter.presentAlignedText(
                    segmentData.subtitlesSource
                        .split(" ")
                        .take(visibleItems.size)
                        .joinToString(" ")
                        .length
                )
            }
        }
    }

    private fun applySegmentModifiers() {
        val episodeData = episode ?: return
        val segment = episodeData.timeline[currentIndex]
        currentSegmentStartTime = segment.startTime
        subtitlesService.setSubtitles(
            SubtitlesService.Subtitles(
                segment.subtitlesSource,
                segment.subtitlesTarget,
                segment.recognition,
                segment.subtitlesAudio ?: "",
                segment.getHiddenWordsIndexes(currentPracticeMode).orEmpty()
            )
        )
        if (segment.recognition) {
            if (!nonePauseMode) {
                if (shuffleMode && currentIndex > 0 && recognizedSegments > 0) {
                    currentPracticeMode = randomizer.next()
                    subtitlesService.setMode(currentPracticeMode)
                    presenter.presentCurrentModeLabel(currentPracticeMode)
                }
                currentPracticeState = PracticeState.WAITING_FOR_RECOGNITION
                presenter.presentAudioWave(currentIndex)
            } else {
                currentPracticeState = PracticeState.RECOGNITION
            }
            recognizedSegments++
        } else {
            currentPracticeState = PracticeState.PLAYING
        }
        presenter.presentTextToSpeechEnabled(false)
        when (currentPracticeState) {
            PracticeState.PLAYING -> recognizer.stop()
            PracticeState.RECOGNITION -> {
                if (currentPracticeMode == PracticeMode.HIDDEN_WORDS) {
                    presenter.presentHiddenWords(
                        segment.getHiddenWordsIndexes(currentPracticeMode) ?: ArrayList()
                    )
                }
                presenter.presentSpeakAnimation(false)
                if (lastRecognitionSegmentIndex != currentIndex) {
                    lastRecognitionSegmentIndex = currentIndex
                    numberOfAttempts = 0
                }
                recognizer.start(
                    "${segment.id}-$currentIndex",
                    currentIndex,
                    rateIsSlower,
                    segment.subtitlesSource
                )
            }
            PracticeState.WAITING_FOR_RECOGNITION -> {
                presenter.presentTextToSpeechEnabled(true)
                if (currentPracticeMode == PracticeMode.HIDDEN_WORDS) {
                    presenter.presentHiddenWords(
                        segment.getHiddenWordsIndexes(currentPracticeMode) ?: ArrayList()
                    )
                }
                recognizer.stop()
                needToSeekTo = progress
            }
            PracticeState.PAUSED -> recognizer.stop()
        }
        presenter.presentCurrentState(currentPracticeState, currentPracticeMode)
        if (nonePauseMode) return
        val wizardID = segment.wizardID
        if (wizardID == WIZARD_ID_PRESS_TO_SPEAK) {
            presenter.presentPressToSpeakWizard(true)
        } else if (wizardID == WIZARD_ID_SUBTITLES_SETTINGS_HOLLYWOOD) {
            presenter.presentSubtitlesSettingsWizard()
        }
    }

    private fun currentSegmentIsInteractive(): Boolean {
        if (currentIndex < 0) return false
        val episodeData = episode ?: return false
        return episodeData.timeline[currentIndex].recognition
    }

    private fun setEmptySegment() {
        subtitlesService.setSubtitles(SubtitlesService.Subtitles.empty())
        currentPracticeState = PracticeState.PLAYING
        presenter.presentCurrentState(currentPracticeState, currentPracticeMode)
        recognizer.stop()
    }

    private val trainingSetting: TrainingSetting
        get() {
            if (shuffleMode) return TrainingSetting.SHUFFLE_MODE
            return when (currentPracticeMode) {
                PracticeMode.READ_SPEAK -> TrainingSetting.READ_SPEAK
                PracticeMode.HIDDEN_WORDS -> TrainingSetting.HIDDEN_WORDS
                PracticeMode.LISTEN_SPEAK -> TrainingSetting.LISTEN_SPEAK
            }
        }

    private fun getQuality(): Float {
        val scores = ArrayList<Int>()
        val episodeData = episode ?: return 0f
        val timeline = episodeData.timeline
        for (index in timeline.indices) {
            val segment = timeline[index]
            if (!segment.recognition) continue
            val words = segment.subtitlesSource
                .split(Regex(" "))
                .dropLastWhile { it.isEmpty() }
                .toTypedArray()
            val wordCount = words.size
            val hypothesis = recognizedPhrases[index] ?: continue
            val recognizedCount =
                segment.subtitlesSource.getRecognizedWordsIndices(hypothesis).size
            scores.add(
                if (recognizedCount >= wordCount) {
                    100
                } else {
                    recognizedCount * 100 / wordCount
                }
            )
        }
        if (scores.isEmpty()) return 0f
        var sum = 0f
        for (score in scores) {
            sum += score.toFloat()
        }
        return sum / scores.size
    }

    companion object {
        private const val TAG = "PracticeInteractor"
        private const val FIRST_EPISODE_NAME = "Remember yesterday?"
        private const val WIZARD_ID_PRESS_TO_SPEAK = "pressToSpeak"
        private const val WIZARD_ID_SUBTITLES_SETTINGS_HOLLYWOOD = "subtitlesSettingsHollywood"
    }
}
