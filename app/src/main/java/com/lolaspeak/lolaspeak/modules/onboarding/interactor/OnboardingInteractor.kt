package com.lolaspeak.lolaspeak.modules.onboarding.interactor

import android.util.Log
import androidx.core.net.toUri
import com.arthenica.ffmpegkit.FFmpegKit
import com.google.gson.Gson
import com.lolaspeak.lolaspeak.extensions.getRecognizedWordsIndices
import com.lolaspeak.lolaspeak.modules.onboarding.model.Onboarding
import com.lolaspeak.lolaspeak.modules.onboarding.model.OnboardingEpisode
import com.lolaspeak.lolaspeak.modules.onboarding.model.OnboardingEpisodeItem
import com.lolaspeak.lolaspeak.modules.onboarding.presenter.OnboardingPresenterInput
import com.lolaspeak.lolaspeak.modules.practice.model.PracticeMode
import com.lolaspeak.lolaspeak.modules.practice.model.PracticeState
import com.lolaspeak.lolaspeak.modules.practice.services.SubtitlesService
import com.lolaspeak.lolaspeak.services.analytics.internal.InternalAnalyticsInput
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.MixpanelAnalyticsInput
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.model.PermissionsResult
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.model.PermissionsType
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.model.Source
import com.lolaspeak.lolaspeak.services.localstorage.LocalStorageInput
import com.lolaspeak.lolaspeak.services.recognizer.RecognizerInput
import com.lolaspeak.lolaspeak.services.user.User
import com.lolaspeak.lolaspeak.services.user.UserInput
import java.util.ArrayList
import kotlin.math.ceil
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.MainScope
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

class OnboardingInteractor(
    private val presenter: OnboardingPresenterInput,
    private val recognizer: RecognizerInput,
    private val internalAnalytics: InternalAnalyticsInput,
    private val mixpanelAnalytics: MixpanelAnalyticsInput,
    private val localStorage: LocalStorageInput,
    externalDir: String,
    private val onboardingIntroStr: String?,
    private val onboardingReviewStr: String?,
    private val onboardingReviewFilePath: String
) : OnboardingInteractorInput, CoroutineScope by MainScope() {

    private var onboardingState: Onboarding = Onboarding.INTRO
    private val subtitlesService = SubtitlesService(localStorage.currentLanguage) { subtitles ->
        presenter.presentSubtitles(subtitles)
    }
    private val recognizedPhrases = HashMap<Int, String>()
    private val recordedFiles = HashMap<Int, String>()
    private var currentIndex = -1
    private var currentPracticeState = PracticeState.PLAYING
    private var wasRewind = false
    private var seeking = false
    private val user: UserInput = User()
    private var reviewPreparingStarted = false
    private var waitingForPrepareReview = false
    private var wasNotRecognized = false
    private var exe = ""
    private val outputFileName = "$externalDir${System.currentTimeMillis()}output.mp4"
    private var reviewPreparingComplete = false

    override fun initialize() {
        mixpanelAnalytics.ONBOARDING_STARTED()
        subtitlesService.setActorSubtitlesEnabledSetting(true)
        setRecognizerListener()
        localStorage.onboardingVideoCompleted = false
        if (onboardingIntroStr.isNullOrEmpty() || onboardingReviewStr.isNullOrEmpty()) {
            requestClose()
            return
        }
        launch(Dispatchers.Default) {
            val gson = Gson()
            val onboardingIntro = try {
                gson.fromJson(onboardingIntroStr, OnboardingEpisode::class.java)
            } catch (_: Exception) {
                null
            }
            val onboardingReview = try {
                gson.fromJson(onboardingReviewStr, OnboardingEpisode::class.java)
            } catch (_: Exception) {
                null
            }
            if (onboardingIntro != null && onboardingReview != null) {
                Onboarding.INTRO.setData(
                    OnboardingEpisodeItem(
                        onboardingIntro.localize(localStorage.currentLanguage, true)
                    )
                )
                Onboarding.REVIEW.setData(
                    OnboardingEpisodeItem(
                        onboardingReview.localize(localStorage.currentLanguage, true)
                    )
                )
                withContext(Dispatchers.Main) {
                    presenter.presentVideo(onboardingState.fileName)
                }
            } else {
                withContext(Dispatchers.Main) {
                    requestClose()
                }
            }
        }
    }

    override fun setVideoProgress(milliseconds: Int, duration: Int) {
        presenter.presentCurrentProgress(
            ceil(
                ((onboardingState.timeOffset + milliseconds) * 1000 / onboardingState.fullDuration())
                    .toDouble()
            ).toInt()
        )
        if (milliseconds >= TIME_TO_SEEK) {
            presenter.hideRewindForwardButton()
        }
        val segmentIndex = findSegmentIndex(milliseconds)
        setCurrentSegmentProgress(milliseconds, segmentIndex)
        if (segmentIndex < 0) {
            setEmptySegment()
            return
        }
        if (segmentIndex != currentIndex && currentSegmentIsInteractive() && wasNotRecognized) {
            requestRewindSegmentToStart()
            return
        }
        if (segmentIndex == currentIndex && !wasRewind) {
            return
        }
        wasRewind = false
        currentIndex = segmentIndex
        applySegmentModifiers()
    }

    override fun requestPause() {
        currentPracticeState = when (currentPracticeState) {
            PracticeState.PLAYING -> PracticeState.PAUSED
            PracticeState.RECOGNITION -> PracticeState.WAITING_FOR_RECOGNITION
            else -> return
        }
        recognizer.stop()
        presenter.presentCurrentState(currentPracticeState)
        seekVideoTo(currentSegmentStartTime)
    }

    override fun requestPlay() {
        if (currentPracticeState != PracticeState.WAITING_FOR_RECOGNITION) {
            currentPracticeState = PracticeState.PLAYING
            presenter.presentCurrentState(currentPracticeState)
        }
    }

    override fun destroyServices() {
        recognizer.destroy()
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
        if (currentIndex < 0) {
            return
        }
        recognizedPhrases.remove(currentIndex)
        presenter.presentRecognitionPhrase(ArrayList())
        val segment = onboardingState.data.timeline.getOrNull(currentIndex)
        if (segment == null) {
            setEmptySegment()
            return
        }
        currentPracticeState = PracticeState.RECOGNITION
        recognizer.start(
            "${segment.id}-$currentIndex",
            currentIndex,
            false,
            segment.subtitlesSource!!
        )
        presenter.presentCurrentState(currentPracticeState)
        presenter.presentPressToSpeakTooltip(false)
    }

    override fun requestRewindSegmentToStart() {
        if (currentPracticeState == PracticeState.PAUSED ||
            currentPracticeState == PracticeState.WAITING_FOR_RECOGNITION
        ) {
            return
        }
        val startMs =
            onboardingState.data.timeline.getOrNull(currentIndex)?.startMilliseconds ?: 0
        recognizer.stop()
        wasRewind = true
        seeking = true
        currentPracticeState = PracticeState.PLAYING
        seekVideoTo(startMs)
        presenter.presentCurrentState(currentPracticeState)
        recognizedPhrases.remove(currentIndex)
        presenter.presentRecognitionPhrase(ArrayList())
    }

    override fun requestClose() {
        recognizer.stop()
        presenter.stop()
        presenter.presentFirstLaunchScreen()
    }

    override fun setVideoCompleted() {
        recognizer.stop()
        when (onboardingState) {
            Onboarding.INTRO -> {
                if (reviewPreparingComplete) {
                    onboardingState = Onboarding.REVIEW
                    presenter.presentVideo(outputFileName.toUri())
                    presenter.toggleWatchingReviewLabel(true)
                } else {
                    waitingForPrepareReview = true
                }
            }
            Onboarding.REVIEW -> {
                localStorage.onboardingVideoCompleted = true
                requestClose()
                mixpanelAnalytics.ONBOARDING_COMPLETED()
                launch(Dispatchers.IO) {
                    internalAnalytics.eventOnboardingFinished()
                }
            }
        }
    }

    override fun notifySeekingCompleted() {
        seeking = false
    }

    override fun requestRewindForward() {
        presenter.seekVideoTo(TIME_TO_SEEK)
        presenter.hideRewindForwardButton()
        mixpanelAnalytics.ONBOARDING_SEEK()
    }

    override fun trackMicrophonePermissionsResult(permissionsResult: PermissionsResult) {
        mixpanelAnalytics.APPLICATION_PERMISSIONS(
            Source.ONBOARDING,
            PermissionsType.MICROPHONE,
            permissionsResult
        )
    }

    private fun seekVideoTo(milliseconds: Int) {
        presenter.seekVideoTo(milliseconds)
    }

    private fun setRecognizerListener() {
        recognizer.setListener(object : RecognizerInput.Callback {
            override fun onFinalResult(index: Int, hypothesis: String) {
            }

            override fun onUserSpeechAmplitude(amplitude: Int) {
            }

            override fun onRecognized(index: Int, hypothesis: String) {
                if (index >= 0 && index < onboardingState.data.timeline.size) {
                    val segment = onboardingState.data.timeline[index]
                    recognizedPhrases[index] = hypothesis
                    if (currentIndex == index) {
                        val recognizedIndices = segment.subtitlesSource!!
                            .getRecognizedWordsIndices(hypothesis)
                        presenter.presentRecognitionPhrase(recognizedIndices)
                        if (onboardingState == Onboarding.INTRO) {
                            val expectedWordCount = segment.subtitlesSource!!
                                .split(Regex(" "))
                                .dropLastWhile { it.isEmpty() }
                                .toTypedArray()
                                .size
                            if (recognizedIndices.size == expectedWordCount) {
                                congratulate()
                            }
                        }
                    }
                }
                if (hypothesis.isNotEmpty()) {
                    wasNotRecognized = false
                }
            }

            override fun onFileRecorded(index: Int, filepath: String) {
                recordedFiles[index] = filepath
            }

            override fun onError(error: String) {
                Log.d("OnboardingError", error)
            }

            override fun onUserIsSpeaking(isSpeaking: Boolean) {
                presenter.presentSpeakAnimation(isSpeaking)
            }

            override fun onRecognitionStart() {
                wasNotRecognized = true
            }
        })
    }

    private fun findSegmentIndex(milliseconds: Int): Int {
        val timeline = onboardingState.data.timeline
        val size = timeline.size
        var i = 0
        while (i < size) {
            val segment = timeline[i]
            try {
                if (segment.startMilliseconds <= milliseconds &&
                    segment.endMilliseconds >= milliseconds
                ) {
                    return i
                }
            } catch (e: IllegalArgumentException) {
                //Sentry.captureMessage("Illegal argument on onboarding. ${e.message}")
                requestClose()
                return -1
            }
            i++
        }
        return -1
    }

    private fun setCurrentSegmentProgress(milliseconds: Int, index: Int) {
        if (index < 0) {
            return
        }
        val segment = onboardingState.data.timeline.getOrNull(index) ?: return
        if (!segment.recognition) {
            return
        }
        val duration = (segment.endMilliseconds - segment.startMilliseconds).toFloat()
        val progress = (milliseconds - segment.startMilliseconds).toFloat()
        presenter.presentSegmentProgress(progress / duration * 100f)
    }

    private fun setEmptySegment() {
        subtitlesService.setSubtitles(
            SubtitlesService.Subtitles(
                "",
                "",
                false,
                "",
                ArrayList()
            )
        )
        currentPracticeState = PracticeState.PLAYING
        presenter.presentCurrentState(currentPracticeState)
        recognizer.stop()
    }

    private val currentSegmentStartTime: Int
        get() {
            if (currentIndex < 0) {
                return 0
            }
            return onboardingState.data.timeline.getOrNull(currentIndex)?.startMilliseconds ?: 0
        }

    private fun startReviewPreparing() {
        reviewPreparingStarted = true
        if (recordedFiles.isEmpty()) {
            exe = "-y -i $onboardingReviewFilePath -c copy $outputFileName"
        } else {
            val phrasesOffset = Onboarding.INTRO.data.getPhrasesOffset(START_PRACTICE_WIZARD_ID)
            val data = Onboarding.REVIEW.data
            val firstFilePath = recordedFiles.values.first()
            val firstIndex = recordedFiles.keys.first()
            val delaySeconds =
                data.timeline[firstIndex - phrasesOffset].startMilliseconds / 1000.0
            exe = "-y -i $onboardingReviewFilePath -i $firstFilePath " +
                "-filter_complex \"anullsrc=channel_layout=stereo:sample_rate=48000:duration=" +
                delaySeconds +
                "[silence];[silence][1:a]concat=n=2:v=0:a=1[delayed];[0:a][delayed]amix=inputs=2:duration=first[a]\" " +
                "-map 0:v -map [a] -c:v copy -f mp4 -async 1 $outputFileName"
        }
        FFmpegKit.executeAsync(exe) {
            if (waitingForPrepareReview) {
                onboardingState = Onboarding.REVIEW
                launch(Dispatchers.Main) {
                    presenter.presentVideo(outputFileName.toUri())
                    presenter.toggleWatchingReviewLabel(true)
                }
            }
            reviewPreparingComplete = true
        }
    }

    private fun currentSegmentIsInteractive(): Boolean {
        if (currentIndex < 0 || onboardingState.data.timeline.size <= currentIndex) {
            return false
        }
        val segment = onboardingState.data.timeline.getOrNull(currentIndex) ?: return false
        return segment.recognition
    }

    private fun congratulate() {
        recognizer.stop()
        presenter.congratulate()
    }

    private fun applySegmentModifiers() {
        val timelineSize = onboardingState.data.timeline.size
        if (currentIndex < 0 || currentIndex >= timelineSize) {
            return
        }
        val segment = onboardingState.data.timeline.getOrNull(currentIndex)
        if (segment == null) {
            setEmptySegment()
            return
        }
        if (segment.wizardID == PREPARE_REVIEW_WIZARD_ID &&
            !reviewPreparingStarted &&
            onboardingState == Onboarding.INTRO
        ) {
            startReviewPreparing()
        }
        subtitlesService.setSubtitles(
            SubtitlesService.Subtitles(
                segment.subtitlesSource!!,
                segment.subtitlesTarget!!,
                segment.recognition,
                segment.subtitleAudio!!,
                segment.getHiddenWordsIndexes(PracticeMode.HIDDEN_WORDS)
            )
        )
        if (segment.recognition) {
            if (onboardingState == Onboarding.REVIEW) {
                currentPracticeState = PracticeState.PLAYING
                val subtitlesSource = onboardingState.data.timeline[currentIndex].subtitlesSource!!
                val phrasesOffset =
                    Onboarding.INTRO.data.getPhrasesOffset(START_PRACTICE_WIZARD_ID)
                val mappedPhrases = Onboarding.introMapToReview(recognizedPhrases, phrasesOffset)
                val hypothesis = mappedPhrases[currentIndex] ?: ""
                presenter.presentRecognitionPhrase(
                    subtitlesSource.getRecognizedWordsIndices(hypothesis)
                )
            } else {
                currentPracticeState = PracticeState.WAITING_FOR_RECOGNITION
            }
        } else {
            currentPracticeState = PracticeState.PLAYING
        }
        when (currentPracticeState) {
            PracticeState.PLAYING,
            PracticeState.WAITING_FOR_RECOGNITION,
            PracticeState.PAUSED -> {
                recognizer.stop()
            }
            PracticeState.RECOGNITION -> {
                presenter.presentSpeakAnimation(false)
                recognizer.start(
                    "${segment.id}-$currentIndex",
                    currentIndex,
                    false,
                    segment.subtitlesSource!!
                )
            }
        }
        presenter.presentCurrentState(currentPracticeState)
        if (segment.wizardID == PERMISSIONS_WIZARD_ID && onboardingState == Onboarding.INTRO) {
            currentPracticeState = PracticeState.PAUSED
            presenter.presentCurrentState(currentPracticeState)
            presenter.presentPermissionsRequest()
        }
        if (currentPracticeState == PracticeState.WAITING_FOR_RECOGNITION) {
            checkPressToSpeakTooltip()
        }
    }

    private fun checkPressToSpeakTooltip() {
        if (localStorage.getOnboardingMicTooltipShown(user.id)) {
            return
        }
        localStorage.setOnboardingMicTooltipShown(user.id, true)
        presenter.presentPressToSpeakTooltip(true)
    }

    companion object {
        private const val TIME_TO_SEEK = 38000
        private const val START_PRACTICE_WIZARD_ID = "start_practice"
        private const val PERMISSIONS_WIZARD_ID = "permissions"
        private const val PREPARE_REVIEW_WIZARD_ID = "prepare_review"
    }
}
