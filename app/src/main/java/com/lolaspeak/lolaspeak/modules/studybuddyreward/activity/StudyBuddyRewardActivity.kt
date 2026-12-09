package com.lolaspeak.lolaspeak.modules.studybuddyreward.activity

import android.content.Intent
import android.media.MediaPlayer
import android.os.Bundle
import android.os.Handler
import androidx.core.view.doOnLayout
import androidx.lifecycle.Lifecycle
import androidx.recyclerview.widget.LinearLayoutManager
import com.lolaspeak.lolaspeak.R
import com.lolaspeak.lolaspeak.components.LocalizedActivity
import com.lolaspeak.lolaspeak.components.RecyclerViewSpacerItemDecoration
import com.lolaspeak.lolaspeak.components.RewardProgress
import com.lolaspeak.lolaspeak.databinding.ActivityStudyBuddyRewardBinding
import com.lolaspeak.lolaspeak.extensions.performHapticFeedback
import com.lolaspeak.lolaspeak.helpers.BackgroundFactory
import com.lolaspeak.lolaspeak.helpers.UIHelper
import com.lolaspeak.lolaspeak.modules.studybuddyreward.StudyBuddyRewardConfigurator
import com.lolaspeak.lolaspeak.modules.studybuddyreward.adapters.StudyBuddyResultGroupAdapter
import com.lolaspeak.lolaspeak.modules.studybuddyreward.interactor.StudyBuddyRewardInteractorInput
import com.lolaspeak.lolaspeak.modules.studybuddyreward.model.StudyBuddyResultGroup
import com.lolaspeak.lolaspeak.modules.studybuddyreward.router.StudyBuddyRewardRouterInput

class StudyBuddyRewardActivity : LocalizedActivity(), StudyBuddyRewardActivityInput {

    private lateinit var interactor: StudyBuddyRewardInteractorInput
    private lateinit var router: StudyBuddyRewardRouterInput
    private lateinit var binding: ActivityStudyBuddyRewardBinding

    private var fillingProgressAudioPlayer: MediaPlayer? = null
    private var fillingProgressCompletedAudioPlayer: MediaPlayer? = null

    private val progressAnimationListener = object : RewardProgress.OnRewardProgressListener {
        override fun onProgressAnimationEnd(x: Double, y: Double) {
            interactor.notifyProgressAnimationEnd(x, y)
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityStudyBuddyRewardBinding.inflate(layoutInflater)
        setContentView(binding.root)
        StudyBuddyRewardConfigurator.configure(this)
        configureView()
        interactor.initialize()
    }

    fun configure(interactor: StudyBuddyRewardInteractorInput, router: StudyBuddyRewardRouterInput) {
        this.interactor = interactor
        this.router = router
    }

    private fun configureView() {
        fillingProgressAudioPlayer = MediaPlayer.create(this, R.raw.filling_progress)
        fillingProgressCompletedAudioPlayer = MediaPlayer.create(this, R.raw.success)
        binding.closeButton.setOnClickListener {
            interactor.requestClose()
        }
        binding.issueButton.setOnClickListener {
            it.performHapticFeedback()
            interactor.reportIssue()
        }
        binding.nextPracticeButton.background = BackgroundFactory.primaryButton(this)
        binding.nextPracticeButton.setOnClickListener {
            it.performHapticFeedback()
            interactor.requestNextPractice()
        }
        binding.tryAgainButton.background = BackgroundFactory.secondaryButton(this)
        binding.tryAgainButton.setOnClickListener {
            it.performHapticFeedback()
            interactor.requestTryAgain()
        }
        binding.recyclerView.layoutManager = LinearLayoutManager(this)
        binding.recyclerView.itemAnimator = null
        binding.recyclerView.addItemDecoration(
            RecyclerViewSpacerItemDecoration(UIHelper.dip2px(this, 24f))
        )
        binding.scrollContainer.doOnLayout {
            binding.nestedContainer.minHeight = binding.scrollContainer.height
        }
    }

    override fun close() {
        router.close()
    }

    override fun displayTryAgainResult() {
        val intent = Intent()
        intent.putExtra(TRY_AGAIN_EXTRA, true)
        setResult(RESULT_OK, intent)
    }

    override fun displayNextPracticeResult() {
        val intent = Intent()
        intent.putExtra(NEXT_PRACTICE_EXTRA, true)
        setResult(RESULT_OK, intent)
    }

    override fun displayScore(score: Int) {
        binding.progressBar.setListener(progressAnimationListener)
        binding.progressBar.duration = 2100
        binding.progressBar.setProgress(score)
        fillingProgressAudioPlayer?.start()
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

    override fun onDestroy() {
        super.onDestroy()
        stopProgressAudio()
    }

    override fun playProgressCompletedAudio() {
        fillingProgressCompletedAudioPlayer = MediaPlayer.create(this, R.raw.success)
        fillingProgressCompletedAudioPlayer?.start()
    }

    override fun displayResultGroups(groups: List<StudyBuddyResultGroup>) {
        binding.recyclerView.adapter = StudyBuddyResultGroupAdapter(groups)
    }

    override fun displayPaywall() {
        router.openPaywall()
    }

    override fun displayWinbackOffer() {
        router.openWinbackOffer()
    }

    override fun displayIssueReportModal() {
        router.openIssueReportModal()
    }

    override fun displayFeedbackModal() {
        Handler(mainLooper).postDelayed({
            if (lifecycle.currentState.isAtLeast(Lifecycle.State.RESUMED)) {
                router.openFeedbackModal()
            }
        }, 500L)
    }

    companion object {
        const val TRY_AGAIN_EXTRA = "TRY_AGAIN_EXTRA"
        const val NEXT_PRACTICE_EXTRA = "NEXT_PRACTICE_EXTRA"
        const val RESULT_ITEMS_EXTRA = "RESULT_ITEMS_EXTRA"
    }
}
