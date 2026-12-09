package com.lolaspeak.lolaspeak.modules.guidedspeakingreward.activity

import android.animation.ValueAnimator
import android.media.MediaPlayer
import android.os.Bundle
import android.view.animation.LinearInterpolator
import androidx.core.animation.addListener
import com.lolaspeak.lolaspeak.R
import com.lolaspeak.lolaspeak.components.LocalizedActivity
import com.lolaspeak.lolaspeak.databinding.ActivityGuidedSpeakingRewardBinding
import com.lolaspeak.lolaspeak.extensions.isRtl
import com.lolaspeak.lolaspeak.helpers.BackgroundFactory
import com.lolaspeak.lolaspeak.modules.guidedspeakingreward.GuidedSpeakingRewardConfigurator
import com.lolaspeak.lolaspeak.modules.guidedspeakingreward.interactor.GuidedSpeakingRewardInteractorInput
import com.lolaspeak.lolaspeak.modules.guidedspeakingreward.router.GuidedSpeakingRewardRouterInput
import kotlin.math.roundToInt
import kotlin.math.roundToLong

class GuidedSpeakingRewardActivity : LocalizedActivity(), GuidedSpeakingRewardActivityInput {

    private lateinit var interactor: GuidedSpeakingRewardInteractorInput
    private lateinit var router: GuidedSpeakingRewardRouterInput
    private lateinit var binding: ActivityGuidedSpeakingRewardBinding

    private var fillingProgressAudioPlayer: MediaPlayer? = null
    private var fillingProgressCompletedAudioPlayer: MediaPlayer? = null
    private var progressAnimation: ValueAnimator? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityGuidedSpeakingRewardBinding.inflate(layoutInflater)
        setContentView(binding.root)
        GuidedSpeakingRewardConfigurator.configure(this)
        configureView()
        interactor.initialize()
    }

    fun configure(
        interactor: GuidedSpeakingRewardInteractorInput,
        router: GuidedSpeakingRewardRouterInput
    ) {
        this.interactor = interactor
        this.router = router
    }

    private fun configureView() {
        binding.closeButton.setOnClickListener {
            interactor.requestToClose()
        }
        binding.continueButton.background = BackgroundFactory.primaryButton(this)
        binding.continueButton.setOnClickListener {
            interactor.requestToClose()
        }
        binding.tryAgain.setOnClickListener {
            interactor.requestToRepeat()
        }
        fillingProgressAudioPlayer = MediaPlayer.create(this, R.raw.filling_progress)
        fillingProgressCompletedAudioPlayer = MediaPlayer.create(this, R.raw.success)
    }

    override fun close() {
        router.close()
    }

    override fun displayTryAgain() {
        router.closeAndTryAgain()
    }

    override fun displayInitialData(phrasesCount: Int) {
        binding.meaningScore.text =
            if (resources.isRtl) "${phrasesCount}/0" else "0/${phrasesCount}"
        binding.grammarScore.text =
            if (resources.isRtl) "${phrasesCount}/0" else "0/${phrasesCount}"
        binding.totalScore.text = if (resources.isRtl) "%0" else "0%"
    }

    override fun displayScore(
        score: Int,
        phrasesCount: Int,
        correctMeaning: Int,
        correctGrammar: Int
    ) {
        val duration = ((score * 2100L).toFloat() / 100f).roundToLong()
        val phrasesCountFloat = phrasesCount.toFloat()
        binding.meaningProgress.setProgress(
            correctMeaning / phrasesCountFloat * 100f,
            duration
        ) { progress ->
            val rounded = (progress * phrasesCount / 100f).roundToInt()
            binding.meaningScore.text =
                if (resources.isRtl) "${phrasesCount}/${rounded}" else "${rounded}/${phrasesCount}"
        }
        binding.grammarProgress.setProgress(
            correctGrammar / phrasesCountFloat * 100f,
            duration
        ) { progress ->
            val rounded = (progress * phrasesCount / 100f).roundToInt()
            binding.grammarScore.text =
                if (resources.isRtl) "${phrasesCount}/${rounded}" else "${rounded}/${phrasesCount}"
        }
        progressAnimation = ValueAnimator.ofFloat(0f, score.toFloat())
        progressAnimation!!.interpolator = LinearInterpolator()
        progressAnimation!!.addUpdateListener { animator ->
            val animatedScore = animator.animatedValue as Float
            binding.totalProgress.progress = animatedScore
            val rounded = animatedScore.roundToInt()
            binding.totalScore.text =
                if (resources.isRtl) "%${rounded}" else "${rounded}%"
        }
        progressAnimation!!.duration = duration
        progressAnimation!!.addListener(
            onEnd = {
                interactor.notifyProgressAnimationEnd()
            }
        )
        progressAnimation!!.start()
        fillingProgressAudioPlayer?.start()
    }

    override fun stopProgressAudio() {
        progressAnimation?.cancel()
        progressAnimation = null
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
        fillingProgressCompletedAudioPlayer?.start()
    }

    override fun onDestroy() {
        super.onDestroy()
        stopProgressAudio()
    }

    companion object {
        const val SCORE_EXTRA = "SCORE_EXTRA"
        const val PHRASES_COUNT_EXTRA = "PHRASES_COUNT_EXTRA"
        const val CORRECT_MEANING_EXTRA = "CORRECT_MEANING_EXTRA"
        const val CORRECT_GRAMMAR_EXTRA = "CORRECT_GRAMMAR_EXTRA"
        const val TRY_AGAIN_EXTRA = "TRY_AGAIN_EXTRA"
    }
}
