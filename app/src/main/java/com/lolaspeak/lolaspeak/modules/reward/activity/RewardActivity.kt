package com.lolaspeak.lolaspeak.modules.reward.activity

import android.animation.ObjectAnimator
import android.content.res.Resources
import android.media.MediaPlayer
import android.net.Uri
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.text.Spannable
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.activity.result.contract.ActivityResultContracts
import androidx.constraintlayout.widget.ConstraintLayout
import com.lolaspeak.lolaspeak.R
import com.lolaspeak.lolaspeak.components.LocalizedActivity
import com.lolaspeak.lolaspeak.components.RewardProgress
import com.lolaspeak.lolaspeak.databinding.ActivityRewardBinding
import com.lolaspeak.lolaspeak.helpers.BackgroundFactory
import com.lolaspeak.lolaspeak.modules.reward.RewardConfigurator
import com.lolaspeak.lolaspeak.modules.reward.interactor.RewardInteractorInput
import com.lolaspeak.lolaspeak.modules.reward.model.SmoothnessIntonationAudio
import com.lolaspeak.lolaspeak.modules.reward.router.RewardRouterInput
import java.io.IOException

class RewardActivity : LocalizedActivity(), RewardActivityInput {

    private lateinit var interactor: RewardInteractorInput
    private lateinit var router: RewardRouterInput
    private lateinit var binding: ActivityRewardBinding

    private var exampleMediaPlayer: MediaPlayer? = null
    private var oscarProgressAudioPlayer: MediaPlayer? = null
    private var fillingProgressAudioPlayer: MediaPlayer? = null
    private var fillingProgressCompletedAudioPlayer: MediaPlayer? = null

    private val windowWidth: Int
        get() = Resources.getSystem().displayMetrics.widthPixels

    private val pronunciationResultLauncher =
        registerForActivityResult(ActivityResultContracts.StartActivityForResult()) { activityResult ->
            if (activityResult.resultCode == RESULT_OK && activityResult.data != null) {
                val score = activityResult.data!!.getIntExtra(PRONUNCIATION_SCORE_EXTRA, 0)
                interactor.requestNewPronunciationScore(score)
            }
            interactor.requestUpdatedPronunciationScoreScreen()
        }

    private val progressAnimationListener = RewardProgress.OnRewardProgressListener { x, y ->
        interactor.notifyProgressAnimationEnd(x, y)
    }

    private val pronunciationProgressAnimationListener = RewardProgress.OnRewardProgressListener { x, y ->
        interactor.notifyPronunciationProgressAnimationEnd(x, y)
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityRewardBinding.inflate(layoutInflater)
        setContentView(binding.root)
        configureView()
        RewardConfigurator.configure(this)
    }

    fun configure(interactor: RewardInteractorInput, router: RewardRouterInput) {
        this.interactor = interactor
        this.router = router
        interactor.requestInitialData()
    }

    private fun configureView() {
        oscarProgressAudioPlayer = MediaPlayer.create(this, R.raw.drums)
        fillingProgressAudioPlayer = MediaPlayer.create(this, R.raw.filling_progress)
        fillingProgressCompletedAudioPlayer = MediaPlayer.create(this, R.raw.success)

        binding.closeButton.setOnClickListener { interactor.requestToCloseActivity() }
        binding.tryAgain.setOnClickListener { interactor.requestToRepeat() }

        binding.correctWordsScreen.negativeVideoView.setVideoURI(
            Uri.parse("android.resource://$packageName/${R.raw.smoke_black}")
        )
        binding.correctWordsScreen.videoView.setVideoURI(
            Uri.parse("android.resource://$packageName/${R.raw.explosion_with_audio}")
        )
        binding.correctWordsScreen.oscarProgress.post { calculateVideoBackgroundPosition() }
        binding.correctWordsScreen.correctWordsContinueArrow.setOnClickListener {
            interactor.requestSmoothnessIntonationScreen()
        }

        binding.smoothnessIntonationScreen.smoothnessIntonationContinueButton.setOnClickListener {
            interactor.requestPronunciationScoreScreen()
        }
        binding.smoothnessIntonationScreen.choppyButton.setOnClickListener {
            onAudioButtonClick(it, SmoothnessIntonationAudio.CHOPPY)
        }
        binding.smoothnessIntonationScreen.fluentButton.setOnClickListener {
            onAudioButtonClick(it, SmoothnessIntonationAudio.FLUENT)
        }
        binding.smoothnessIntonationScreen.monotoneButton.setOnClickListener {
            onAudioButtonClick(it, SmoothnessIntonationAudio.MONOTONE)
        }
        binding.smoothnessIntonationScreen.expressiveButton.setOnClickListener {
            onAudioButtonClick(it, SmoothnessIntonationAudio.EXPRESSIVE)
        }

        binding.pronunciationScoreScreen.skipPronunciationTextView.setOnClickListener {
            interactor.requestToSkipPronunciation()
        }
        binding.pronunciationScoreScreen.improvePronunciationButton.background =
            BackgroundFactory.primaryButton(this, 24f, 1f)
        binding.pronunciationScoreScreen.improvePronunciationButton.setOnClickListener {
            interactor.openPronunciation()
        }
        binding.pronunciationScoreScreen.pronunciationScoreContinueButton.setOnClickListener {
            interactor.requestToCloseActivity()
        }
    }

    private fun onAudioButtonClick(button: View, audio: SmoothnessIntonationAudio) {
        if (button.isSelected) {
            interactor.requestStopExampleAudio()
        } else {
            interactor.requestPlayExampleAudio(audio)
        }
    }

    private fun animateTexts() {
        val description = binding.correctWordsScreen.description
        description.visibility = View.VISIBLE
        ObjectAnimator.ofFloat(description, View.ALPHA, 0f, 1f).setDuration(1500L).start()
        ObjectAnimator.ofFloat(description, View.TRANSLATION_Y, 100f, 0f).setDuration(1500L).start()
    }

    private fun setOscarProgress(percent: Int, withAnimation: Boolean) {
        val correctWordsScreen = binding.correctWordsScreen
        if (withAnimation) {
            correctWordsScreen.oscarProgress.setProgress(percent, 1500)
            correctWordsScreen.reflectionProgressComponent.setProgress(percent, 1500)
        } else {
            correctWordsScreen.oscarProgress.setProgress(percent)
            correctWordsScreen.reflectionProgressComponent.setProgress(percent)
        }
    }

    private fun calculateVideoBackgroundPosition() {
        val correctWordsScreen = binding.correctWordsScreen
        val layoutParams = correctWordsScreen.negativeVideoView.layoutParams
        val oscarLayoutParams = correctWordsScreen.oscarProgress.layoutParams
        val marginStart = if (oscarLayoutParams is ViewGroup.MarginLayoutParams) {
            oscarLayoutParams.marginStart
        } else {
            0
        }
        val width = windowWidth - (correctWordsScreen.oscarProgress.width / 2 - marginStart)
        layoutParams.width = width * 2
        layoutParams.height = width * 20 / 12
        correctWordsScreen.negativeVideoView.layoutParams = layoutParams
    }

    override fun displayQuality(quality: Int, isOscarMode: Boolean) {
        val correctWordsScreen = binding.correctWordsScreen
        correctWordsScreen.progressBar.setListener(progressAnimationListener)
        correctWordsScreen.progressBar.duration = 2100
        correctWordsScreen.progressBar.setProgress(quality)
        if (isOscarMode) {
            oscarProgressAudioPlayer?.start()
        } else {
            fillingProgressAudioPlayer?.start()
        }
        if (isOscarMode && quality < 80) {
            correctWordsScreen.titleLabel.setTextAppearance(R.style.heading01)
        }
    }

    override fun displayPronunciationScore(score: Int) {
        fillingProgressAudioPlayer = MediaPlayer.create(this, R.raw.filling_progress)
        fillingProgressAudioPlayer!!.start()
        val pronunciationScoreScreen = binding.pronunciationScoreScreen
        pronunciationScoreScreen.pronunciationScore.setListener(pronunciationProgressAnimationListener)
        pronunciationScoreScreen.pronunciationScore.duration = 2100
        pronunciationScoreScreen.pronunciationScore.setProgress(score)
    }

    override fun displayNewPronunciationScore(newScore: Int) {
        val pronunciationScoreScreen = binding.pronunciationScoreScreen
        val abs = Math.abs(pronunciationScoreScreen.pronunciationScore.getProgress() - newScore)
        val duration = Integer.max((2000f * (abs.toFloat() / 100f)).toInt(), 1000)
        if (abs > 0) {
            fillingProgressAudioPlayer = MediaPlayer.create(this, R.raw.filling_progress)
            fillingProgressAudioPlayer!!.start()
            pronunciationScoreScreen.pronunciationScore.duration = duration
            pronunciationScoreScreen.pronunciationScore.setProgress(newScore)
        }
    }

    override fun displayModuleAsPracticeReward() {
        val correctWordsScreen = binding.correctWordsScreen
        correctWordsScreen.root.setBackgroundResource(R.drawable.background_radial_gradient_bottom_right_black)
        val layoutParams = correctWordsScreen.progressBar.layoutParams as? ConstraintLayout.LayoutParams
            ?: throw NullPointerException(
                "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams"
            )
        layoutParams.topMargin = 0
        layoutParams.bottomToBottom = ConstraintLayout.LayoutParams.PARENT_ID
        correctWordsScreen.videoView.layoutParams = layoutParams
        correctWordsScreen.progressBar.layoutParams = layoutParams
        correctWordsScreen.oscarProgress.visibility = View.GONE
        correctWordsScreen.reflectionProgressComponent.visibility = View.GONE
        correctWordsScreen.description.visibility = View.GONE
    }

    override fun displayTitle(title: String) {
        val titleLabel = binding.correctWordsScreen.titleLabel
        titleLabel.text = title
        titleLabel.visibility = View.VISIBLE
        ObjectAnimator.ofFloat(titleLabel, View.SCALE_X, 0.5f, 1f).setDuration(1000L).start()
        ObjectAnimator.ofFloat(titleLabel, View.SCALE_Y, 0.5f, 1f).setDuration(1000L).start()
        ObjectAnimator.ofFloat(titleLabel, View.ALPHA, 0f, 1f).setDuration(1000L).start()
        ObjectAnimator.ofFloat(titleLabel, View.TRANSLATION_Y, 100f, 0f).setDuration(1000L).start()
    }

    override fun displayOscarProgress(progress: Int, withAnimation: Boolean) {
        setOscarProgress(progress, withAnimation)
    }

    override fun animateNegativeScript(spannable: Spannable) {
        val correctWordsScreen = binding.correctWordsScreen
        correctWordsScreen.description.setText(spannable, TextView.BufferType.SPANNABLE)
        correctWordsScreen.negativeVideoView.visibility = View.VISIBLE
        correctWordsScreen.videoView.visibility = View.GONE
        correctWordsScreen.negativeVideoView.start()
        Handler(Looper.getMainLooper()).postDelayed({
            correctWordsScreen.oscarProgress.visibility = View.INVISIBLE
            correctWordsScreen.reflectionProgressComponent.visibility = View.INVISIBLE
        }, 200L)
        Handler(Looper.getMainLooper()).postDelayed({
            ObjectAnimator.ofFloat(correctWordsScreen.oscarProgress, View.ALPHA, 0f, 1f)
                .setDuration(1000L)
                .start()
            ObjectAnimator.ofFloat(correctWordsScreen.reflectionProgressComponent, View.ALPHA, 0f, 1f)
                .setDuration(1000L)
                .start()
            correctWordsScreen.oscarProgress.visibility = View.VISIBLE
            correctWordsScreen.reflectionProgressComponent.visibility = View.VISIBLE
        }, 2000L)
        animateTexts()
    }

    override fun animatePositiveScript(
        spannable: Spannable,
        animationPositionX: Double,
        animationPositionY: Double
    ) {
        val correctWordsScreen = binding.correctWordsScreen
        correctWordsScreen.description.setText(spannable, TextView.BufferType.SPANNABLE)
        val marginLayoutParams = correctWordsScreen.videoView.layoutParams as ViewGroup.MarginLayoutParams
        marginLayoutParams.setMargins(
            (correctWordsScreen.progressBar.x - correctWordsScreen.videoView.width / 2 + animationPositionX).toInt(),
            (correctWordsScreen.progressBar.y - correctWordsScreen.videoView.height / 2 + animationPositionY).toInt(),
            0,
            0
        )
        correctWordsScreen.videoView.layoutParams = marginLayoutParams
        correctWordsScreen.videoView.visibility = View.VISIBLE
        correctWordsScreen.videoView.start()
        animateTexts()
    }

    override fun closeActivity() {
        router.close()
    }

    override fun displayTryAgain() {
        router.closeAndTryAgain()
    }

    override fun displayCongratulationVideo() {
        val correctWordsScreen = binding.correctWordsScreen
        correctWordsScreen.progressBar.visibility = View.GONE
        correctWordsScreen.videoView.visibility = View.GONE
        correctWordsScreen.negativeVideoView.visibility = View.GONE
        correctWordsScreen.oscarProgress.visibility = View.GONE
        correctWordsScreen.reflectionProgressComponent.visibility = View.GONE
        correctWordsScreen.description.visibility = View.GONE
        correctWordsScreen.congratulationVideoView.visibility = View.VISIBLE
        correctWordsScreen.congratulationVideoView.setOnPreparedListener { mediaPlayer ->
            val videoWidth =
                (mediaPlayer.videoWidth.toFloat() / mediaPlayer.videoHeight) /
                    (correctWordsScreen.congratulationVideoView.width.toFloat() /
                        correctWordsScreen.congratulationVideoView.height)
            if (videoWidth >= 1.0f) {
                correctWordsScreen.congratulationVideoView.scaleX = videoWidth
            } else {
                correctWordsScreen.congratulationVideoView.scaleY = 1.0f / videoWidth
            }
            mediaPlayer.start()
        }
        correctWordsScreen.congratulationVideoView.setOnCompletionListener { mediaPlayer ->
            mediaPlayer.setVolume(0f, 0f)
            mediaPlayer.start()
        }
        correctWordsScreen.congratulationVideoView.setVideoURI(
            Uri.parse("android.resource://$packageName/${R.raw.oscar_congratulation_v1}")
        )
    }

    override fun displaySmoothnessIntonationScreen(smoothness: Int, intonation: Int) {
        binding.viewPager.currentItem = RewardScreen.SMOOTHNESS_INTONATION.position
        binding.smoothnessIntonationScreen.smoothnessProgress.setProgress(smoothness) {
            binding.smoothnessIntonationScreen.intonationProgress.setProgress(intonation)
        }
    }

    override fun displayPronunciationScoreScreen() {
        binding.viewPager.currentItem = RewardScreen.PRONUNCIATION_SCORE.position
    }

    override fun displayUpdatedPronunciationScoreScreen() {
        val pronunciationScoreScreen = binding.pronunciationScoreScreen
        pronunciationScoreScreen.skipPronunciationTextView.visibility = View.GONE
        pronunciationScoreScreen.improvePronunciationButton.visibility = View.GONE
        pronunciationScoreScreen.pronunciationScoreContinueButton.visibility = View.VISIBLE
    }

    override fun displayStopExampleAudio() {
        val smoothnessIntonationScreen = binding.smoothnessIntonationScreen
        smoothnessIntonationScreen.choppyButton.isSelected = false
        smoothnessIntonationScreen.fluentButton.isSelected = false
        smoothnessIntonationScreen.monotoneButton.isSelected = false
        smoothnessIntonationScreen.expressiveButton.isSelected = false
        try {
            val player = exampleMediaPlayer
            if (player != null && player.isPlaying) {
                player.stop()
            }
            exampleMediaPlayer!!.reset()
            exampleMediaPlayer!!.release()
            exampleMediaPlayer = null
        } catch (_: Exception) {
        }
    }

    override fun displayPlayingChoppyState() {
        binding.smoothnessIntonationScreen.choppyButton.isSelected = true
        playExampleAudio(SmoothnessIntonationAudio.CHOPPY)
    }

    override fun displayPlayingFluentState() {
        binding.smoothnessIntonationScreen.fluentButton.isSelected = true
        playExampleAudio(SmoothnessIntonationAudio.FLUENT)
    }

    override fun displayPlayingMonotoneState() {
        binding.smoothnessIntonationScreen.monotoneButton.isSelected = true
        playExampleAudio(SmoothnessIntonationAudio.MONOTONE)
    }

    override fun displayPlayingExpressiveState() {
        binding.smoothnessIntonationScreen.expressiveButton.isSelected = true
        playExampleAudio(SmoothnessIntonationAudio.EXPRESSIVE)
    }

    private fun playExampleAudio(audio: SmoothnessIntonationAudio) {
        val player = MediaPlayer.create(this, audio.resId)
        exampleMediaPlayer = player
        player!!.setOnCompletionListener { displayStopExampleAudio() }
        player.setOnErrorListener { _, _, _ ->
            displayStopExampleAudio()
            false
        }
        try {
            player.start()
        } catch (_: IOException) {
            displayStopExampleAudio()
        }
    }

    override fun displayPronunciation(episodeId: Int) {
        router.openPronunciation(pronunciationResultLauncher, episodeId)
    }

    override fun stopProgressAudio() {
        binding.correctWordsScreen.progressBar.setListener(null)
        try {
            oscarProgressAudioPlayer?.stop()
        } catch (_: Exception) {
        }
        binding.pronunciationScoreScreen.pronunciationScore.setListener(null)
        try {
            fillingProgressAudioPlayer?.stop()
        } catch (_: Exception) {
        }
        try {
            fillingProgressCompletedAudioPlayer?.stop()
        } catch (_: Exception) {
        }
    }

    override fun playProgressCompletedAudio() {
        fillingProgressCompletedAudioPlayer = MediaPlayer.create(this, R.raw.success)
        fillingProgressCompletedAudioPlayer!!.start()
    }

    override fun onDestroy() {
        super.onDestroy()
        stopProgressAudio()
        displayStopExampleAudio()
    }

    enum class RewardScreen(val position: Int) {
        CORRECT_WORDS(0),
        SMOOTHNESS_INTONATION(1),
        PRONUNCIATION_SCORE(2)
    }

    companion object {
        const val TAG = "RewardActivity"
        const val TRY_AGAIN_EXTRA = "TRY_AGAIN_EXTRA"
        const val QUALITY_EXTRA = "QUALITY_EXTRA"
        const val EPISODE_ID_EXTRA = "EPISODE_ID_EXTRA"
        const val EPISODE_NAME_EXTRA = "EPISODE_NAME_EXTRA"
        const val IS_OSCAR_MODE_EXTRA = "IS_OSCAR_MODE_EXTRA"
        const val IMPROVE_EPISODES_PRONUNCIATION_EXTRA = "IMPROVE_EPISODES_PRONUNCIATION_EXTRA"
        const val FINISHED_EPISODES_COUNT_EXTRA = "FINISHED_EPISODES_COUNT_EXTRA"
        const val EPISODES_COUNT_EXTRA = "EPISODES_COUNT_EXTRA"
        const val COURSE_TITLE_EXTRA = "COURSE_TITLE_EXTRA"
        const val PRONUNCIATION_SCORE_EXTRA = "PRONUNCIATION_SCORE_EXTRA"
        const val SMOOTHNESS_EXTRA = "SMOOTHNESS_EXTRA"
        const val INTONATION_EXTRA = "INTONATION_EXTRA"
    }
}
