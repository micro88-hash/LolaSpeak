package com.lolaspeak.lolaspeak.modules.studybuddy.activity

import android.Manifest
import android.animation.ObjectAnimator
import android.net.Uri
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.view.View
import android.view.WindowManager
import android.view.animation.LinearInterpolator
import android.widget.TextView
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AlertDialog
import androidx.core.content.ContextCompat
import androidx.core.view.isVisible
import androidx.media3.common.C
import androidx.media3.common.MediaItem
import androidx.media3.common.Player
import androidx.media3.common.audio.AudioProcessor
import androidx.media3.exoplayer.ExoPlayer
import com.lolaspeak.lolaspeak.R
import com.lolaspeak.lolaspeak.components.AmplitudeAudioProcessor
import com.lolaspeak.lolaspeak.components.CustomAudioRenderersFactory
import com.lolaspeak.lolaspeak.components.InnerNotificationBanner
import com.lolaspeak.lolaspeak.components.LocalizedActivity
import com.lolaspeak.lolaspeak.databinding.ActivityStudyBuddyBinding
import com.lolaspeak.lolaspeak.extensions.isMediaVolumeMuted
import com.lolaspeak.lolaspeak.extensions.performHapticFeedback
import com.lolaspeak.lolaspeak.extensions.wordsCount
import com.lolaspeak.lolaspeak.helpers.BackgroundFactory
import com.lolaspeak.lolaspeak.modules.studybuddy.StudyBuddyConfigurator
import com.lolaspeak.lolaspeak.modules.studybuddy.interactor.StudyBuddyInteractorInput
import com.lolaspeak.lolaspeak.modules.studybuddy.model.StudyBuddyMessageStep
import com.lolaspeak.lolaspeak.modules.studybuddy.model.StudyBuddyPhraseStep
import com.lolaspeak.lolaspeak.modules.studybuddy.model.StudyBuddyWordStep
import com.lolaspeak.lolaspeak.modules.studybuddy.router.StudyBuddyRouterInput
import com.lolaspeak.lolaspeak.modules.studybuddyreward.activity.StudyBuddyRewardActivity
import com.lolaspeak.lolaspeak.modules.studybuddyreward.model.StudyBuddyResultItem
import com.lolaspeak.lolaspeak.modules.words.model.WordsCollectionKind
import com.lolaspeak.lolaspeak.modules.wordscollectionlist.activity.WordsCollectionListActivity
import com.lolaspeak.lolaspeak.networking.model.practice.WordIndex
import com.permissionx.guolindev.PermissionX

class StudyBuddyActivity : LocalizedActivity(), StudyBuddyActivityInput {

    private lateinit var interactor: StudyBuddyInteractorInput
    private lateinit var router: StudyBuddyRouterInput
    private lateinit var binding: ActivityStudyBuddyBinding

    private lateinit var tasksPlayer: ExoPlayer
    private lateinit var shortSoundsPlayer: ExoPlayer
    private var tasksPlayerCompletionCallback: Player.Listener? = null
    private var starImageAnimator: ObjectAnimator? = null

    private val amplitudeProcessor = AmplitudeAudioProcessor()
    private val uiHandler = Handler(Looper.getMainLooper())
    private val updateAmplitudeRunnable = object : Runnable {
        override fun run() {
            if (::tasksPlayer.isInitialized && tasksPlayer.isPlaying) {
                binding.taskAmplitudeView.setAmplitude(amplitudeProcessor.currentAmplitude)
            }
            if (::tasksPlayer.isInitialized && !isFinishing && !isDestroyed) {
                uiHandler.postDelayed(this, 100L)
            }
        }
    }

    private val rewardResultLauncher =
        registerForActivityResult(ActivityResultContracts.StartActivityForResult()) { result ->
            if (result.resultCode == RESULT_OK && result.data != null) {
                val data = result.data!!
                val tryAgain = data.getBooleanExtra(StudyBuddyRewardActivity.TRY_AGAIN_EXTRA, false)
                val nextPractice = data.getBooleanExtra(StudyBuddyRewardActivity.NEXT_PRACTICE_EXTRA, false)
                when {
                    tryAgain -> interactor.tryAgainFromReward()
                    nextPractice -> interactor.newPracticeFromReward()
                    else -> interactor.requestClose()
                }
            } else {
                interactor.requestClose()
            }
        }

    private val wordsCollectionSelectorLauncher =
        registerForActivityResult(ActivityResultContracts.StartActivityForResult()) { result ->
            if (result.resultCode == RESULT_OK && result.data != null) {
                val data = result.data!!
                val packId = data.getIntExtra(WordsCollectionListActivity.WORDS_USER_PACK_ID_EXTRA, 0)
                val collectionKind =
                    data.getSerializableExtra(WordsCollectionListActivity.WORDS_COLLECTION_KIND_EXTRA) as? WordsCollectionKind
                if (collectionKind != null) {
                    interactor.requestFavoritesAdd(collectionKind, packId)
                }
            }
        }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityStudyBuddyBinding.inflate(layoutInflater)
        setContentView(binding.root)
        window.addFlags(WindowManager.LayoutParams.FLAG_KEEP_SCREEN_ON)
        StudyBuddyConfigurator.configure(this)
        configureView()
        interactor.requestPermissions()
    }

    fun configure(interactor: StudyBuddyInteractorInput, router: StudyBuddyRouterInput) {
        this.interactor = interactor
        this.router = router
    }

    private fun configureView() {
        val normalBackground = BackgroundFactory.segmentedProgressNormal(this)
        val currentBackground = BackgroundFactory.segmentedProgressCurrent(this)
        binding.segmentedProgressBar.setNormalBackground(normalBackground)
        binding.segmentedProgressBar.setCurrentBackground(currentBackground)
        binding.segmentedProgressBar.setPassedBackground(currentBackground)

        binding.closeButton.setOnClickListener {
            interactor.trackCloseEvent()
            interactor.requestClose()
        }
        binding.issueButton.setOnClickListener {
            it.performHapticFeedback()
            interactor.reportIssue()
        }
        binding.pauseButton.setOnClickListener {
            it.performHapticFeedback()
            interactor.trackPauseEvent()
            interactor.requestPause()
        }
        binding.resumeButton.setOnClickListener {
            it.performHapticFeedback()
            interactor.requestResume()
        }
        binding.showHintButton.setOnClickListener {
            it.performHapticFeedback()
            interactor.requestHint()
        }
        binding.playHintButton.setOnClickListener {
            it.performHapticFeedback()
            interactor.requestHintAudio()
        }
        binding.favoritesButton.background = BackgroundFactory.secondaryButton(this)
        binding.favoritesButton.setOnClickListener {
            it.performHapticFeedback()
            interactor.requestWordsCollectionSelector()
        }
        binding.mistakeButton.background = BackgroundFactory.secondaryButton(this)
        binding.mistakeButton.setOnClickListener {
            it.performHapticFeedback()
            interactor.requestMistakeDetails()
        }
        binding.skipButton.setOnClickListener {
            it.performHapticFeedback()
            interactor.requestSkip()
        }

        initializeTasksPlayer()
        initializeShortSoundsPlayer()
    }

    private fun initializeTasksPlayer() {
        val renderersFactory = CustomAudioRenderersFactory(
            this,
            arrayOf<AudioProcessor>(amplitudeProcessor)
        )
        tasksPlayer = ExoPlayer.Builder(this)
            .setRenderersFactory(renderersFactory)
            .build()
        tasksPlayer.addListener(object : Player.Listener {
            override fun onIsPlayingChanged(isPlaying: Boolean) {
                if (isPlaying) {
                    uiHandler.removeCallbacks(updateAmplitudeRunnable)
                    updateAmplitudeRunnable.run()
                    binding.taskAmplitudeView.startAnimation()
                } else {
                    uiHandler.removeCallbacks(updateAmplitudeRunnable)
                    binding.taskAmplitudeView.stopAnimation()
                }
            }

            override fun onPlaybackStateChanged(playbackState: Int) {
                if (playbackState == Player.STATE_IDLE || playbackState == Player.STATE_ENDED) {
                    uiHandler.removeCallbacks(updateAmplitudeRunnable)
                    binding.taskAmplitudeView.stopAnimation()
                }
            }
        })
    }

    private fun playTaskSound(mediaUri: String, onComplete: (() -> Unit)? = null) {
        if (!::tasksPlayer.isInitialized) {
            initializeTasksPlayer()
        }
        val mediaItem = MediaItem.fromUri(mediaUri)
        tasksPlayerCompletionCallback?.let { tasksPlayer.removeListener(it) }
        val listener = object : Player.Listener {
            override fun onPlaybackStateChanged(playbackState: Int) {
                if (playbackState == Player.STATE_ENDED) {
                    tasksPlayer.removeListener(this)
                    onComplete?.invoke()
                }
            }
        }
        tasksPlayer.addListener(listener)
        tasksPlayerCompletionCallback = listener
        tasksPlayer.setMediaItem(mediaItem)
        tasksPlayer.prepare()
        tasksPlayer.playWhenReady = true
    }

    private fun initializeShortSoundsPlayer() {
        shortSoundsPlayer = ExoPlayer.Builder(this).build()
    }

    private fun playShortSound(soundRes: Int, onComplete: (() -> Unit)? = null) {
        if (!::shortSoundsPlayer.isInitialized) {
            initializeShortSoundsPlayer()
        }
        val uri = Uri.Builder()
            .scheme("android.resource")
            .path(soundRes.toString())
            .build()
        val mediaItem = MediaItem.fromUri(uri)
        shortSoundsPlayer.addListener(object : Player.Listener {
            override fun onPlaybackStateChanged(playbackState: Int) {
                if (playbackState == Player.STATE_ENDED) {
                    shortSoundsPlayer.removeListener(this)
                    onComplete?.invoke()
                }
            }
        })
        shortSoundsPlayer.setMediaItem(mediaItem)
        shortSoundsPlayer.prepare()
        shortSoundsPlayer.play()
    }

    override fun onStart() {
        super.onStart()
        if (::tasksPlayer.isInitialized && tasksPlayer.isPlaying) {
            uiHandler.removeCallbacks(updateAmplitudeRunnable)
            uiHandler.post(updateAmplitudeRunnable)
        }
    }

    override fun onResume() {
        super.onResume()
        if (ContextCompat.checkSelfPermission(this, Manifest.permission.RECORD_AUDIO) ==
            android.content.pm.PackageManager.PERMISSION_GRANTED
        ) {
            interactor.initializeAudioRecorder()
        }
    }

    override fun onPause() {
        super.onPause()
        if (!isFinishing) {
            interactor.requestPause()
            interactor.releaseAudioRecorder()
        }
    }

    override fun onStop() {
        super.onStop()
        uiHandler.removeCallbacks(updateAmplitudeRunnable)
    }

    override fun onDestroy() {
        super.onDestroy()
        stopWaitingAnimation()
        uiHandler.removeCallbacks(updateAmplitudeRunnable)
        if (::tasksPlayer.isInitialized) {
            tasksPlayer.release()
        }
        if (::shortSoundsPlayer.isInitialized) {
            shortSoundsPlayer.release()
        }
        interactor.releaseAudioRecorder()
        interactor.releaseSimpleRecognizer()
    }

    override fun close() {
        router.close()
    }

    override fun displayLoaderState(visible: Boolean) {
        binding.loader.isVisible = visible
    }

    override fun displayPermissionRequest() {
        checkPermission(Manifest.permission.RECORD_AUDIO) { granted ->
            interactor.onPermissionResult(granted)
        }
    }

    override fun displayPermissionCheckSuccess() {
        interactor.checkMediaVolume(isMediaVolumeMuted())
    }

    override fun displayMediaVolumeMutedAlert() {
        AlertDialog.Builder(this, R.style.Dialog)
            .setTitle(R.string.screen_study_buddy_sound_off_title)
            .setMessage(R.string.screen_study_buddy_sound_off_message)
            .setCancelable(true)
            .setPositiveButton(R.string.common_ok) { _, _ ->
                interactor.initialize()
            }
            .setOnCancelListener {
                interactor.initialize()
            }
            .create()
            .show()
    }

    override fun displayMessageStep(step: StudyBuddyMessageStep) {
        resetUiVisibility()
        binding.messageTextView.isVisible = true
        binding.segmentedProgressBar.isVisible = false
        displayStep(
            binding.messageTextView,
            step.text,
            step.audio,
            step.progress,
            false
        )
    }

    override fun displayWordStep(step: StudyBuddyWordStep, isRepeatAfterMistake: Boolean) {
        resetUiVisibility()
        binding.showHintButton.isVisible = true
        binding.segmentedProgressBar.isVisible = true
        displayStep(
            binding.taskTextView,
            step.word.localized.text,
            step.word.localized.voiceOver,
            step.progress,
            isRepeatAfterMistake
        )
    }

    override fun displayPhraseStep(step: StudyBuddyPhraseStep, isRepeatAfterMistake: Boolean) {
        resetUiVisibility()
        binding.showHintButton.isVisible = true
        binding.segmentedProgressBar.isVisible = true
        displayStep(
            binding.taskTextView,
            step.phrase.localized.text,
            step.phrase.localized.voiceOver,
            step.progress,
            isRepeatAfterMistake
        )
    }

    private fun displayStep(
        targetTextView: TextView,
        text: String,
        audio: String,
        progress: Int,
        isRepeatAfterMistake: Boolean
    ) {
        targetTextView.maxLines = text.wordsCount
        targetTextView.text = text
        targetTextView.isVisible = true
        binding.segmentedProgressBar.setProgress(progress)
        if (isRepeatAfterMistake) {
            interactor.onAudioPlaybackEnded()
            return
        }
        playTaskSound(audio) {
            interactor.onAudioPlaybackEnded()
        }
    }

    override fun displayInitialUIState(stepsCount: Int) {
        binding.segmentedProgressBar.initialize(stepsCount, 0)
        binding.taskTextView.text = ""
        binding.answerTextView.text = ""
        resetUiVisibility()
    }

    override fun displayUserSpeechAmplitude(amplitude: Int) {
        binding.answerAmplitudeView.setAmplitude(amplitude)
    }

    override fun displayStartRecording() {
        binding.pauseButton.isVisible = true
        binding.resumeButton.isVisible = false
        binding.micView.isVisible = true
        binding.micCircleView.isVisible = true
        binding.micCircleView.performHapticFeedback()
        startWaitingAnimation()
    }

    override fun displayUserIsSpeaking(speaking: Boolean) {
        if (speaking) {
            binding.answerAmplitudeView.isVisible = true
            binding.micCircleView.isVisible = false
            stopWaitingAnimation()
        }
    }

    private fun startWaitingAnimation() {
        val animator = ObjectAnimator.ofFloat(binding.micCircleView, View.ROTATION, 0f, 360f)
        animator.duration = 1500L
        animator.repeatCount = ObjectAnimator.INFINITE
        animator.interpolator = LinearInterpolator()
        animator.start()
        starImageAnimator = animator
    }

    private fun stopWaitingAnimation() {
        starImageAnimator?.cancel()
        starImageAnimator = null
    }

    override fun displayRecordingAnimation() {
        binding.answerAmplitudeView.startAnimation()
    }

    override fun displayRecordingFinished() {
        binding.micView.isVisible = false
        binding.micCircleView.isVisible = false
        binding.answerAmplitudeView.isVisible = false
        binding.answerAmplitudeView.stopAnimation()
    }

    override fun displayAnswerIsCorrect(recognizedText: String) {
        playShortSound(R.raw.fire_sound)
        displayUserAnswer(
            recognizedText,
            R.color.warnings_green,
            R.drawable.ic_green_tick_in_circle_56,
            false
        )
    }

    override fun displayAnswerIsIncorrect(recognizedText: String, showMistakeButton: Boolean) {
        playShortSound(R.raw.mistake_sound)
        displayUserAnswer(
            recognizedText,
            R.color.warnings_red,
            R.drawable.ic_red_cross_in_circle_56,
            showMistakeButton
        )
    }

    private fun displayUserAnswer(
        recognizedText: String,
        colorRes: Int,
        imageRes: Int,
        showMistakeButton: Boolean
    ) {
        binding.answerTextView.maxLines = recognizedText.wordsCount
        binding.answerTextView.text = recognizedText
        binding.answerTextView.setTextColor(ContextCompat.getColor(this, colorRes))
        binding.answerTextView.isVisible = true
        binding.resultImage.setImageResource(imageRes)
        binding.resultImage.isVisible = true
        if (showMistakeButton) {
            binding.mistakeButton.isVisible = true
        }
    }

    override fun displayCorrectedWordAnswer(step: StudyBuddyWordStep) {
        binding.resultImage.isVisible = false
        binding.answerTextView.maxLines = step.word.word.wordsCount
        binding.answerTextView.text = step.word.word
        binding.answerTextView.setTextColor(ContextCompat.getColor(this, R.color.text_label01))
        playTaskSound(step.word.voiceOver) {
            interactor.requestToRepeatTask()
        }
    }

    override fun displayCorrectedPhraseAnswer(step: StudyBuddyPhraseStep) {
        binding.resultImage.isVisible = false
        binding.mistakeButton.isVisible = false
        binding.answerTextView.maxLines = step.phrase.text.wordsCount
        binding.answerTextView.text = step.phrase.text
        binding.answerTextView.setTextColor(ContextCompat.getColor(this, R.color.text_label01))
        playTaskSound(step.phrase.audio) {
            interactor.requestToRepeatTask()
        }
    }

    override fun displayTaskAudioStop() {
        if (!::tasksPlayer.isInitialized) {
            initializeTasksPlayer()
        }
        tasksPlayerCompletionCallback?.let { tasksPlayer.removeListener(it) }
        tasksPlayerCompletionCallback = null
        tasksPlayer.stop()
    }

    override fun displayRewardScreen(resultItems: List<StudyBuddyResultItem>) {
        router.openRewardScreen(rewardResultLauncher, resultItems)
    }

    override fun displayMessageStepPause() {
        binding.pauseButton.isVisible = false
        binding.resumeButton.isVisible = true
    }

    override fun displayWordStepPause(step: StudyBuddyWordStep) {
        binding.pauseButton.isVisible = false
        binding.resumeButton.isVisible = true
        if (step.isAnswered) {
            binding.showHintButton.isVisible = false
            binding.resultImage.isVisible = false
            binding.playHintButton.isVisible = true
            binding.answerTextView.isVisible = true
            if (step.favoritesAvailable) {
                binding.favoritesButton.isVisible = true
            }
            binding.answerTextView.maxLines = step.word.word.wordsCount
            binding.answerTextView.text = step.word.word
            binding.answerTextView.setTextColor(ContextCompat.getColor(this, R.color.text_label01))
        }
    }

    override fun displayPhraseStepPause(step: StudyBuddyPhraseStep) {
        binding.pauseButton.isVisible = false
        binding.resumeButton.isVisible = true
        binding.skipButton.isVisible = true
        if (step.isAnswered && step.isCorrect) {
            binding.showHintButton.isVisible = false
            binding.resultImage.isVisible = false
            binding.playHintButton.isVisible = true
            binding.favoritesButton.isVisible = true
            binding.answerTextView.isVisible = true
            binding.answerTextView.maxLines = step.phrase.text.wordsCount
            binding.answerTextView.text = step.phrase.text
            binding.answerTextView.setTextColor(ContextCompat.getColor(this, R.color.text_label01))
        }
    }

    override fun displayHint(hintText: String, favoritesAvailable: Boolean) {
        binding.playHintButton.isVisible = true
        binding.resultImage.isVisible = false
        binding.showHintButton.isVisible = false
        binding.answerTextView.isVisible = true
        if (favoritesAvailable) {
            binding.favoritesButton.isVisible = true
        }
        binding.answerTextView.maxLines = hintText.wordsCount
        binding.answerTextView.text = hintText
        binding.answerTextView.setTextColor(ContextCompat.getColor(this, R.color.text_label01))
    }

    override fun displayHintAudio(hintAudio: String) {
        playTaskSound(hintAudio)
    }

    override fun displayWordsCollectionSelector() {
        router.openWordsCollectionSelector(wordsCollectionSelectorLauncher)
    }

    override fun displayFavoritesScreen(
        phraseText: String,
        wordsCollectionKind: WordsCollectionKind,
        wordsUserPackId: Int
    ) {
        router.openFavoritesScreen(phraseText, wordsCollectionKind, wordsUserPackId)
    }

    override fun displayMistakeDetails(
        originalText: String,
        originalTextEnglish: String,
        recognizedText: String,
        correctedText: String,
        mistakeIndices: List<WordIndex>,
        improvedIndices: List<WordIndex>,
        incorrectMeaning: Boolean
    ) {
        router.openMistakeDetails(
            originalText,
            originalTextEnglish,
            recognizedText,
            correctedText,
            mistakeIndices,
            improvedIndices,
            incorrectMeaning
        )
    }

    override fun displayIssueReportModal(wordId: Int?, phraseId: Int?) {
        router.openIssueReportModal(wordId, phraseId)
    }

    override fun displayWordAddedNotification(word: String) {
        InnerNotificationBanner.Builder(this)
            .type(InnerNotificationBanner.NotificationType.SUCCESS)
            .duration(C.DEFAULT_MAX_SEEK_TO_PREVIOUS_POSITION_MS)
            .title(getString(R.string.words_collections_adding_word_success, word))
            .show()
    }

    private fun resetUiVisibility() {
        binding.pauseButton.isVisible = true
        binding.taskTextView.isVisible = false
        binding.answerTextView.isVisible = false
        binding.messageTextView.isVisible = false
        binding.resultImage.isVisible = false
        binding.mistakeButton.isVisible = false
        binding.favoritesButton.isVisible = false
        binding.answerAmplitudeView.isVisible = false
        binding.micView.isVisible = false
        binding.micCircleView.isVisible = false
        binding.resumeButton.isVisible = false
        binding.showHintButton.isVisible = false
        binding.playHintButton.isVisible = false
        binding.skipButton.isVisible = false
    }

    private fun checkPermission(permission: String, result: (Boolean) -> Unit) {
        try {
            PermissionX.init(this)
                .permissions(permission)
                .onExplainRequestReason { scope, deniedList ->
                    scope.showRequestReasonDialog(
                        deniedList,
                        getString(R.string.screen_chats_enable_permissions),
                        getString(R.string.common_ok),
                        getString(R.string.common_cancel)
                    )
                }
                .request { granted, _, _ ->
                    result(granted)
                }
        } catch (_: Exception) {
            result(false)
        }
    }
}
