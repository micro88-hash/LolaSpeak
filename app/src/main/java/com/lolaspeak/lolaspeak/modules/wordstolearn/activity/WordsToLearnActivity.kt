package com.lolaspeak.lolaspeak.modules.wordstolearn.activity

import android.content.Intent
import android.content.res.Resources
import android.net.Uri
import android.os.Bundle
import android.view.View
import androidx.core.view.get
import androidx.core.view.isVisible
import androidx.lifecycle.lifecycleScope
import androidx.media3.common.MediaItem
import androidx.media3.common.Player
import androidx.media3.exoplayer.ExoPlayer
import androidx.recyclerview.widget.RecyclerView
import androidx.viewpager2.widget.MarginPageTransformer
import com.lolaspeak.lolaspeak.R
import com.lolaspeak.lolaspeak.components.LocalizedActivity
import com.lolaspeak.lolaspeak.components.ModalTextTooltip
import com.lolaspeak.lolaspeak.databinding.ActivityWordsToLearnBinding
import com.lolaspeak.lolaspeak.extensions.performHapticFeedback
import com.lolaspeak.lolaspeak.helpers.BackgroundFactory
import com.lolaspeak.lolaspeak.modules.wordstolearn.WordsToLearnConfigurator
import com.lolaspeak.lolaspeak.modules.wordstolearn.adapters.WordsToLearnItemAdapter
import com.lolaspeak.lolaspeak.modules.wordstolearn.interactor.WordsToLearnInteractorInput
import com.lolaspeak.lolaspeak.modules.wordstolearn.model.WordsToLearnItem
import com.lolaspeak.lolaspeak.modules.wordstolearn.router.WordsToLearnRouterInput
import com.skydoves.balloon.BalloonAlign
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

class WordsToLearnActivity : LocalizedActivity(), WordsToLearnActivityInput {

    private lateinit var interactor: WordsToLearnInteractorInput
    private lateinit var router: WordsToLearnRouterInput
    private lateinit var binding: ActivityWordsToLearnBinding
    private lateinit var wordsAdapter: WordsToLearnItemAdapter
    private var wordAudioPlayer: ExoPlayer? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityWordsToLearnBinding.inflate(layoutInflater)
        setContentView(binding.root)

        WordsToLearnConfigurator.configure(this)
        configureView()

        interactor.initialize()
    }

    fun configure(interactor: WordsToLearnInteractorInput, router: WordsToLearnRouterInput) {
        this.interactor = interactor
        this.router = router
    }

    private fun configureView() {
        wordAudioPlayer = ExoPlayer.Builder(this).build()
        wordAudioPlayer!!.addListener(object : Player.Listener {
            override fun onPlaybackStateChanged(playbackState: Int) {
                if (playbackState == Player.STATE_ENDED) {
                    showPlayButton()
                }
            }
        })

        val normalBackground = BackgroundFactory.segmentedProgressNormal(this)
        val currentBackground = BackgroundFactory.segmentedProgressCurrent(this)
        binding.segmentedProgressBar.setNormalBackground(normalBackground)
        binding.segmentedProgressBar.setCurrentBackground(currentBackground)
        binding.segmentedProgressBar.setPassedBackground(currentBackground)

        binding.closeButton.setOnClickListener {
            interactor.requestToClose()
        }
        binding.issueButton.setOnClickListener {
            interactor.reportIssue()
        }

        binding.skipButton.background = BackgroundFactory.secondaryButton(this)
        binding.skipButton.setOnClickListener {
            if (binding.skipButton.alpha == 1.0f) {
                binding.skipButton.performHapticFeedback()
            }
            interactor.skipCurrentWord()
        }

        binding.learnButton.background = BackgroundFactory.primaryButton(this)
        binding.learnButton.setOnClickListener {
            if (binding.learnButton.alpha == 1.0f) {
                binding.learnButton.performHapticFeedback()
            }
            interactor.learnCurrentWord()
        }

        binding.wordsPager.offscreenPageLimit = 1
        binding.wordsPager.isUserInputEnabled = false

        val marginPx = (16 * Resources.getSystem().displayMetrics.density).toInt()
        binding.wordsPager.setPageTransformer(MarginPageTransformer(marginPx))

        wordsAdapter = WordsToLearnItemAdapter(
            { interactor.playCurrentWordSound() },
            { interactor.stopCurrentWordSound() }
        )
        binding.wordsPager.adapter = wordsAdapter

        binding.noMoreWordsModal.continueButton.background =
            BackgroundFactory.primaryButton(this)
        binding.noMoreWordsModal.continueButton.setOnClickListener {
            it.performHapticFeedback()
            interactor.requestPracticeIfNoMoreWords()
        }
    }

    private fun getWordViewHolder(
        position: Int
    ): WordsToLearnItemAdapter.WordsToLearnItemViewHolder? {
        val recyclerView = binding.wordsPager[0] as RecyclerView
        val holder = recyclerView.findViewHolderForAdapterPosition(position)
        return holder as? WordsToLearnItemAdapter.WordsToLearnItemViewHolder
    }

    override fun close() {
        router.close()
    }

    override fun displaySelectedWordsResult(words: Set<Int>, launchedFromWidget: Boolean) {
        val intent = Intent()
        intent.putExtra(WORDS_TO_LEARN_EXTRA, words.toIntArray())
        intent.putExtra(LAUNCHED_FROM_WIDGET_EXTRA, launchedFromWidget)
        setResult(RESULT_OK, intent)
    }

    override fun displayAlreadyLearnedWordsResult() {
        val intent = Intent()
        intent.putExtra(PRACTICE_ALREADY_LEARNED_WORDS_EXTRA, true)
        setResult(RESULT_OK, intent)
    }

    override fun displayLoaderState(visible: Boolean) {
        binding.loader.isVisible = visible
    }

    override fun displaySelectedWordsCount(selectedCount: Int) {
        binding.selectedWordsCount.text = selectedCount.toString()
        binding.segmentedProgressBar.setProgress(selectedCount + 1)
    }

    override fun displayTotalWordsCount(totalCount: Int) {
        binding.totalWordsCount.text = totalCount.toString()
        binding.segmentedProgressBar.initialize(totalCount)
    }

    override fun displayWordsToLearn(wordsToLearn: List<WordsToLearnItem>) {
        wordsAdapter.submitList(wordsToLearn) {
            interactor.requestScrollToCurrentWord()
        }
    }

    override fun displayIssueReportModal(wordId: Int) {
        router.openIssueReportModal(wordId)
    }

    override fun displayWordItem(index: Int) {
        binding.wordsPager.currentItem = index
    }

    override fun displayWordSoundPlay(audio: String) {
        val mediaItem = MediaItem.fromUri(Uri.parse(audio))
        wordAudioPlayer?.setMediaItem(mediaItem)
        wordAudioPlayer?.prepare()
        wordAudioPlayer?.play()
        showStopButton()
    }

    override fun displayWordSoundStop() {
        wordAudioPlayer?.stop()
        showPlayButton()
    }

    override fun displayNoMoreWordsModal() {
        binding.noMoreWordsModal.root.visibility = View.VISIBLE
    }

    override fun displayButtonsEnabledState(enabled: Boolean) {
        binding.skipButton.isEnabled = enabled
        binding.learnButton.isEnabled = enabled
    }

    override fun displayWordsToLearnTooltips(translationsEnabled: Boolean) {
        lifecycleScope.launch {
            lateinit var translationImageView: View
            while (true) {
                delay(100L)
                val view =
                    getWordViewHolder(binding.wordsPager.currentItem)?.getTranslationImageView()
                if (view != null) {
                    translationImageView = view
                    break
                }
            }

            val translationTooltip = ModalTextTooltip(
                this@WordsToLearnActivity,
                this@WordsToLearnActivity,
                translationImageView,
                BalloonAlign.TOP,
                ModalTextTooltip.WRAP_CONTENT,
                ModalTextTooltip.HighlightShape.ROUND_RECT,
                ModalTextTooltip.AnchorActionType.CLICK,
                if (translationsEnabled) {
                    R.string.words_tooltip_words_selector_translation
                } else {
                    R.string.words_tooltip_words_selector_meaning
                }
            )

            val skipOrLearnTooltip = ModalTextTooltip(
                this@WordsToLearnActivity,
                this@WordsToLearnActivity,
                binding.buttonsContainer,
                BalloonAlign.TOP,
                ModalTextTooltip.WRAP_CONTENT,
                ModalTextTooltip.HighlightShape.ROUND_RECT,
                ModalTextTooltip.AnchorActionType.CLICK,
                R.string.words_tooltip_words_selector_skip_or_learn
            ).setClickableViews(listOf(binding.skipButton, binding.learnButton))

            val addWordsTooltip = ModalTextTooltip(
                this@WordsToLearnActivity,
                this@WordsToLearnActivity,
                binding.wordsCountContainer,
                BalloonAlign.BOTTOM,
                ModalTextTooltip.WRAP_CONTENT,
                ModalTextTooltip.HighlightShape.ROUND_RECT,
                ModalTextTooltip.AnchorActionType.CLICK,
                R.string.words_tooltip_words_selector_add_words
            )

            translationTooltip
                .relayShow(skipOrLearnTooltip)
                .relayShow(addWordsTooltip)
            translationTooltip.show()
        }
    }

    private fun showPlayButton() {
        val count = wordsAdapter.itemCount
        var i = 0
        while (i < count) {
            getWordViewHolder(i)?.showPlayButton()
            i++
        }
    }

    private fun showStopButton() {
        getWordViewHolder(binding.wordsPager.currentItem)?.showStopButton()
    }

    override fun onDestroy() {
        super.onDestroy()
        wordAudioPlayer?.stop()
        wordAudioPlayer?.release()
        wordAudioPlayer = null
    }

    companion object {
        const val WORDS_TO_LEARN_EXTRA = "WORDS_TO_LEARN_EXTRA"
        const val JOURNEY_ITEM_ID_EXTRA = "JOURNEY_ITEM_ID_EXTRA"
        const val AI_CONTENT_ID_EXTRA = "AI_CONTENT_ID_EXTRA"
        const val USE_WORD_FROM_WIDGET_EXTRA = "USE_WORD_FROM_WIDGET_EXTRA"
        const val LAUNCHED_FROM_WIDGET_EXTRA = "LAUNCHED_FROM_WIDGET_EXTRA"
        const val PRACTICE_ALREADY_LEARNED_WORDS_EXTRA = "PRACTICE_ALREADY_LEARNED_WORDS_EXTRA"
    }
}
