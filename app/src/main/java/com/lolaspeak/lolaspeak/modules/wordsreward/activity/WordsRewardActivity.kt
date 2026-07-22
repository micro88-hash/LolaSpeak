package com.lolaspeak.lolaspeak.modules.wordsreward.activity

import android.content.Intent
import android.media.MediaPlayer
import android.os.Bundle
import android.view.View
import androidx.recyclerview.widget.LinearLayoutManager
import com.lolaspeak.lolaspeak.R
import com.lolaspeak.lolaspeak.components.LocalizedActivity
import com.lolaspeak.lolaspeak.components.RewardProgress
import com.lolaspeak.lolaspeak.databinding.ActivityWordsRewardBinding
import com.lolaspeak.lolaspeak.extensions.visible
import com.lolaspeak.lolaspeak.helpers.BackgroundFactory
import com.lolaspeak.lolaspeak.modules.wordsreward.WordsRewardConfigurator
import com.lolaspeak.lolaspeak.modules.wordsreward.adapters.WordsProgressItemAdapter
import com.lolaspeak.lolaspeak.modules.wordsreward.interactor.WordsRewardInteractorInput
import com.lolaspeak.lolaspeak.modules.wordsreward.router.WordsRewardRouterInput
import com.lolaspeak.lolaspeak.networking.model.words.packs.WordsProgressPackItem

class WordsRewardActivity : LocalizedActivity(), WordsRewardActivityInput {

    private lateinit var interactor: WordsRewardInteractorInput
    private lateinit var router: WordsRewardRouterInput
    private lateinit var binding: ActivityWordsRewardBinding

    private var fillingProgressAudioPlayer: MediaPlayer? = null
    private var fillingProgressCompletedAudioPlayer: MediaPlayer? = null

    private val progressAnimationListener = object : RewardProgress.OnRewardProgressListener {
        override fun onProgressAnimationEnd(x: Double, y: Double) {
            interactor.notifyProgressAnimationEnd(x, y)
        }
    }

    private val learnedWordsAdapter = WordsProgressItemAdapter()
    private val inProgressWordsAdapter = WordsProgressItemAdapter()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityWordsRewardBinding.inflate(layoutInflater)
        setContentView(binding.root)
        WordsRewardConfigurator.configure(this)
        configureView()
        interactor.initialize()
    }

    fun configure(interactor: WordsRewardInteractorInput, router: WordsRewardRouterInput) {
        this.interactor = interactor
        this.router = router
    }

    private fun configureView() {
        fillingProgressAudioPlayer = MediaPlayer.create(this, R.raw.filling_progress)
        fillingProgressCompletedAudioPlayer = MediaPlayer.create(this, R.raw.success)
        binding.learnedWordsContainer.background = BackgroundFactory.cardViewNormal(this)
        binding.inProgressWordsContainer.background = BackgroundFactory.cardViewNormal(this)
        binding.closeButton.setOnClickListener {
            interactor.requestToClose()
        }
        binding.continueButton.background = BackgroundFactory.primaryButton(this)
        binding.continueButton.setOnClickListener {
            interactor.requestToClose()
        }
        binding.learnedWordsRecyclerView.layoutManager = LinearLayoutManager(this)
        binding.learnedWordsRecyclerView.adapter = learnedWordsAdapter
        binding.inProgressWordsRecyclerView.layoutManager = LinearLayoutManager(this)
        binding.inProgressWordsRecyclerView.adapter = inProgressWordsAdapter
    }

    override fun close() {
        router.close()
    }

    override fun displayShowTranslations(value: Boolean) {
        learnedWordsAdapter.showTranslations = value
        inProgressWordsAdapter.showTranslations = value
    }

    override fun displayActivityResult(completedIds: List<Int>) {
        setResult(
            RESULT_OK,
            Intent().putExtra(COMPLETED_IDS_EXTRA, completedIds.toIntArray())
        )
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

    override fun playProgressCompletedAudio() {
        fillingProgressCompletedAudioPlayer = MediaPlayer.create(this, R.raw.success)
        fillingProgressCompletedAudioPlayer?.start()
    }

    override fun displayCompletedWords(newLearned: Int, completed: List<WordsProgressPackItem>) {
        if (completed.isNotEmpty()) {
            if (newLearned > 0) {
                binding.learnedWordsTextView.text = "+$newLearned"
                binding.learnedWordsTextView.visibility = View.VISIBLE
            } else {
                binding.learnedWordsTextView.visibility = View.GONE
            }
            learnedWordsAdapter.submitList(completed) {
                binding.learnedWordsContainer.visible()
            }
        }
    }

    override fun displayInProgressWords(newInProgress: Int, inProgress: List<WordsProgressPackItem>) {
        if (inProgress.isNotEmpty()) {
            if (newInProgress > 0) {
                binding.inProgressWordsTextView.text = "+$newInProgress"
                binding.inProgressWordsTextView.visibility = View.VISIBLE
            } else {
                binding.inProgressWordsTextView.visibility = View.GONE
            }
            inProgressWordsAdapter.submitList(inProgress) {
                binding.inProgressWordsContainer.visible()
            }
        }
    }

    override fun onDestroy() {
        super.onDestroy()
        stopProgressAudio()
    }

    companion object {
        const val WORDS_EXTRA = "WORDS_EXTRA"
        const val CORRECT_AMOUNT_EXTRA = "CORRECT_AMOUNT_EXTRA"
        const val EXERCISES_AMOUNT_EXTRA = "EXERCISES_AMOUNT_EXTRA"
        const val WORDS_LEARNED_BEFORE_PRACTICE_EXTRA = "WORDS_LEARNED_BEFORE_PRACTICE_EXTRA"
        const val WORDS_IN_PROGRESS_BEFORE_PRACTICE_EXTRA = "WORDS_IN_PROGRESS_BEFORE_PRACTICE_EXTRA"
        const val COMPLETED_IDS_EXTRA = "COMPLETED_IDS_EXTRA"
    }
}
