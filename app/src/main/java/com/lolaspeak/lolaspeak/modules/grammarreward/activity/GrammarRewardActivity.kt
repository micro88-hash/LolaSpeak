package com.lolaspeak.lolaspeak.modules.grammarreward.activity

import android.animation.ObjectAnimator
import android.media.MediaPlayer
import android.os.Bundle
import android.view.View
import com.lolaspeak.lolaspeak.R
import com.lolaspeak.lolaspeak.components.LocalizedActivity
import com.lolaspeak.lolaspeak.components.RewardProgress
import com.lolaspeak.lolaspeak.databinding.ActivityGrammarRewardBinding
import com.lolaspeak.lolaspeak.helpers.BackgroundFactory
import com.lolaspeak.lolaspeak.modules.grammarreward.GrammarRewardConfigurator
import com.lolaspeak.lolaspeak.modules.grammarreward.interactor.GrammarRewardInteractorInput
import com.lolaspeak.lolaspeak.modules.grammarreward.router.GrammarRewardRouterInput

class GrammarRewardActivity : LocalizedActivity(), GrammarRewardActivityInput {

    private lateinit var interactor: GrammarRewardInteractorInput
    private lateinit var router: GrammarRewardRouterInput
    private lateinit var binding: ActivityGrammarRewardBinding
    private var fillingProgressAudioPlayer: MediaPlayer? = null
    private var fillingProgressCompletedAudioPlayer: MediaPlayer? = null

    private val progressAnimationListener = object : RewardProgress.OnRewardProgressListener {
        override fun onProgressAnimationEnd(x: Double, y: Double) {
            interactor.notifyProgressAnimationEnd(x, y)
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityGrammarRewardBinding.inflate(layoutInflater)
        setContentView(binding.root)
        GrammarRewardConfigurator.configure(this)
        configureView()
        interactor.requestInitialData()
    }

    fun configure(interactor: GrammarRewardInteractorInput, router: GrammarRewardRouterInput) {
        this.interactor = interactor
        this.router = router
    }

    private fun configureView() {
        binding.closeButton.setOnClickListener {
            interactor.requestToCloseActivity()
        }
        binding.tryAgain.setOnClickListener {
            interactor.requestToRepeat()
        }
        binding.continueButton.background = BackgroundFactory.primaryButton(this)
        binding.continueButton.setOnClickListener {
            interactor.requestToContinue()
        }
        binding.finishTextView.setOnClickListener {
            interactor.requestToCloseActivity()
        }
        fillingProgressAudioPlayer = MediaPlayer.create(this, R.raw.filling_progress)
        fillingProgressCompletedAudioPlayer = MediaPlayer.create(this, R.raw.success)
    }

    override fun displayQuality(quality: Int) {
        binding.progressBar.setListener(progressAnimationListener)
        binding.progressBar.duration = 2100
        binding.progressBar.setProgress(quality)
        fillingProgressAudioPlayer?.start()
    }

    override fun displayButtons(nextPracticeAvailable: Boolean) {
        binding.finishTextView.visibility = if (nextPracticeAvailable) View.VISIBLE else View.GONE
    }

    override fun displayTitle(title: String) {
        binding.titleLabel.text = title
        binding.titleLabel.visibility = View.VISIBLE
        ObjectAnimator.ofFloat(binding.titleLabel, View.SCALE_X, 0.5f, 1.0f).setDuration(1000L).start()
        ObjectAnimator.ofFloat(binding.titleLabel, View.SCALE_Y, 0.5f, 1.0f).setDuration(1000L).start()
        ObjectAnimator.ofFloat(binding.titleLabel, View.ALPHA, 0f, 1.0f).setDuration(1000L).start()
        ObjectAnimator.ofFloat(binding.titleLabel, View.TRANSLATION_Y, 100.0f, 0f).setDuration(1000L).start()
    }

    override fun closeActivity() {
        router.close()
    }

    override fun displayTryAgain() {
        router.closeAndTryAgain()
    }

    override fun displayNextPractice() {
        router.closeAndNextPractice()
    }

    override fun stopProgressAudio() {
        binding.progressBar.setListener(null)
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
        fillingProgressCompletedAudioPlayer = MediaPlayer.create(this, R.raw.success)?.also { it.start() }
    }

    override fun onDestroy() {
        super.onDestroy()
        stopProgressAudio()
    }

    companion object {
        const val TRY_AGAIN_EXTRA = "TRY_AGAIN_EXTRA"
        const val NEXT_PRACTICE_EXTRA = "NEXT_PRACTICE_EXTRA"
        const val QUALITY_EXTRA = "QUALITY_EXTRA"
        const val NEXT_PRACTICE_AVAILABLE_EXTRA = "NEXT_PRACTICE_AVAILABLE_EXTRA"
    }
}
