package com.lolaspeak.lolaspeak.modules.wordslist.activity

import android.net.Uri
import android.os.Bundle
import android.view.Gravity
import android.view.View
import android.widget.LinearLayout
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AlertDialog
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.media3.common.MediaItem
import androidx.media3.common.Player
import androidx.media3.exoplayer.ExoPlayer
import androidx.recyclerview.widget.ConcatAdapter
import androidx.recyclerview.widget.LinearLayoutManager
import com.lolaspeak.lolaspeak.R
import com.lolaspeak.lolaspeak.components.DailyWordsWidgetModal
import com.lolaspeak.lolaspeak.components.FiveStarRateModal
import com.lolaspeak.lolaspeak.components.LocalizedActivity
import com.lolaspeak.lolaspeak.components.ModalTextTooltip
import com.lolaspeak.lolaspeak.databinding.ActivityWordsListBinding
import com.lolaspeak.lolaspeak.extensions.performHapticFeedback
import com.lolaspeak.lolaspeak.helpers.BackgroundFactory
import com.lolaspeak.lolaspeak.helpers.CountDownTimerHelper
import com.lolaspeak.lolaspeak.modules.dailywords.widget.DailyWordsWidget
import com.lolaspeak.lolaspeak.modules.sortkindselector.fragment.SortKindSelectorFragment
import com.lolaspeak.lolaspeak.modules.sortkindselector.model.SortKind
import com.lolaspeak.lolaspeak.modules.sortkindselector.model.SortKindItem
import com.lolaspeak.lolaspeak.modules.words.model.WordsCollectionKind
import com.lolaspeak.lolaspeak.modules.wordslist.WordsListConfigurator
import com.lolaspeak.lolaspeak.modules.wordslist.adapters.WordsListHeaderAdapter
import com.lolaspeak.lolaspeak.modules.wordslist.adapters.WordsListItemAdapter
import com.lolaspeak.lolaspeak.modules.wordslist.components.WordsUserPackMenuModal
import com.lolaspeak.lolaspeak.modules.wordslist.interactor.WordsListInteractorInput
import com.lolaspeak.lolaspeak.modules.wordslist.model.WordListItem
import com.lolaspeak.lolaspeak.modules.wordslist.router.WordsListRouterInput
import com.lolaspeak.lolaspeak.modules.wordspractice.activity.WordsPracticeActivity
import com.skydoves.balloon.BalloonAlign

class WordsListActivity : LocalizedActivity(), WordsListActivityInput {

    private lateinit var interactor: WordsListInteractorInput
    private lateinit var router: WordsListRouterInput
    private lateinit var binding: ActivityWordsListBinding
    private var wordsListHeaderAdapter: WordsListHeaderAdapter? = null
    private var wordsListItemAdapter: WordsListItemAdapter? = null
    private var wordAudioPlayer: ExoPlayer? = null
    private val wordsTimer = CountDownTimerHelper()

    private val wordsPracticeResultLauncher =
        registerForActivityResult(ActivityResultContracts.StartActivityForResult()) { result ->
            if (result.resultCode != RESULT_OK || result.data == null) return@registerForActivityResult
            val data = result.data!!
            val packId = data.getIntExtra(PACK_ID_EXTRA, 0)
            val wordsToLearn = data.getIntArrayExtra(WordsPracticeActivity.WORDS_TO_LEARN_EXTRA)
            val wordsList = wordsToLearn?.toList()
            interactor.requestFeedback(packId.takeIf { it != 0 }, wordsList)
        }

    private val wordsCollectionDataLauncher =
        registerForActivityResult(ActivityResultContracts.StartActivityForResult()) { result ->
            if (result.resultCode != RESULT_OK || result.data == null) return@registerForActivityResult
            val data = result.data!!
            data.getIntExtra(PACK_ID_EXTRA, 0)
            val packTitle = data.getStringExtra(PACK_TITLE_EXTRA) ?: ""
            val packEmoji = data.getStringExtra(PACK_EMOJI_EXTRA) ?: ""
            interactor.requestCollectionDataUpdate(packTitle, packEmoji)
        }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityWordsListBinding.inflate(layoutInflater)
        setContentView(binding.root)
        WordsListConfigurator.configure(this)
        configureView()
    }

    override fun onResume() {
        super.onResume()
        interactor.setCanShowWidgetPicker(DailyWordsWidget.canShowWidgetPicker(this))
        interactor.initialize()
    }

    fun configure(interactor: WordsListInteractorInput, router: WordsListRouterInput) {
        this.interactor = interactor
        this.router = router
    }

    private fun configureView() {
        wordAudioPlayer = ExoPlayer.Builder(this).build()
        wordAudioPlayer!!.addListener(object : Player.Listener {
            override fun onPlaybackStateChanged(playbackState: Int) {
                if (playbackState == Player.STATE_ENDED) {
                    interactor.requestAudioFinished()
                }
            }
        })
        ViewCompat.setOnApplyWindowInsetsListener(binding.root) { _, insets ->
            val systemBars = insets.getInsets(
                WindowInsetsCompat.Type.systemBars() or WindowInsetsCompat.Type.displayCutout()
            )
            binding.wordsRecyclerView.setPadding(
                binding.wordsRecyclerView.paddingLeft,
                systemBars.top,
                binding.wordsRecyclerView.paddingRight,
                binding.wordsRecyclerView.paddingBottom
            )
            binding.contentContainer.setPadding(
                binding.contentContainer.paddingLeft,
                binding.contentContainer.paddingTop,
                binding.contentContainer.paddingRight,
                systemBars.bottom
            )
            insets
        }
        binding.startButton.background = BackgroundFactory.primaryButton(this)
        binding.startButton.setOnClickListener {
            it.performHapticFeedback()
            interactor.requestWordsPractice()
        }
        binding.wordsRecyclerView.layoutManager = LinearLayoutManager(this)
        wordsListHeaderAdapter = WordsListHeaderAdapter(
            {
                binding.wordsRecyclerView.performHapticFeedback()
                interactor.close()
            },
            {
                binding.wordsRecyclerView.performHapticFeedback()
                interactor.requestWordsUserPackMenuModal()
            },
            {
                binding.wordsRecyclerView.performHapticFeedback()
                interactor.requestSortModal()
            }
        )
        wordsListItemAdapter = WordsListItemAdapter(
            { position ->
                binding.wordsRecyclerView.performHapticFeedback()
                interactor.requestPlay(position)
            },
            {
                binding.wordsRecyclerView.performHapticFeedback()
                interactor.requestStop()
            },
            { position ->
                binding.wordsRecyclerView.performHapticFeedback()
                interactor.requestDeleteItem(position)
            },
            { item ->
                binding.wordsRecyclerView.performHapticFeedback()
                interactor.wordItemClicked(item)
            }
        )
        binding.wordsRecyclerView.adapter =
            ConcatAdapter(wordsListHeaderAdapter, wordsListItemAdapter)
        supportFragmentManager.setFragmentResultListener(
            SortKindSelectorFragment.SORT_RESULT_KEY,
            this
        ) { _, bundle ->
            val serializable = bundle.getSerializable(SortKindSelectorFragment.SELECTED_SORT_KIND_PARAM)
            val sortKind = serializable as? SortKind
            interactor.requestSort(sortKind ?: SortKind.CREATED_DESC)
        }
        supportFragmentManager.setFragmentResultListener(
            FiveStarRateModal.FIVE_STAR_RATE_MODAL_RESULT_KEY,
            this
        ) { _, bundle ->
            interactor.sendFiveStarRateResult(bundle.getInt(FiveStarRateModal.RATE_RESULT_PARAM, 1))
        }
        supportFragmentManager.setFragmentResultListener(
            DailyWordsWidgetModal.DAILY_WORDS_WIDGET_MODAL_REQUEST_KEY,
            this
        ) { _, bundle ->
            val result = bundle.getBoolean(
                DailyWordsWidgetModal.DAILY_WORDS_WIDGET_MODAL_RESULT_PARAM,
                false
            )
            interactor.trackDailyWordsWidgetModalResult(result)
            interactor.showFeedback()
        }
        supportFragmentManager.setFragmentResultListener(
            WordsUserPackMenuModal.RENAME_RESULT_KEY,
            this
        ) { _, _ ->
            interactor.requestRenameCollection()
        }
        supportFragmentManager.setFragmentResultListener(
            WordsUserPackMenuModal.DELETE_RESULT_KEY,
            this
        ) { _, _ ->
            interactor.requestDeleteCollectionAlert()
        }
    }

    override fun close() {
        router.close()
    }

    override fun displayLoaderState(visible: Boolean) {
        binding.loader.visibility = if (visible) View.VISIBLE else View.GONE
    }

    override fun displayWordItems(
        wordsCollectionKind: WordsCollectionKind,
        packTitle: String,
        packIcon: String,
        packEmoji: String,
        items: List<WordListItem>,
        practiceAvailable: Boolean,
        expiresInMillis: Long,
        hasWordsAvailableForPractice: Boolean
    ) {
        if (items.isEmpty()) {
            when (wordsCollectionKind) {
                WordsCollectionKind.COMPLETED -> {
                    binding.noItemsMessageText.visibility = View.VISIBLE
                    binding.noItemsMessageText.setText(R.string.screen_unspeakable_list_learned_empty_title)
                    binding.noItemsMessageText.setCompoundDrawablesRelativeWithIntrinsicBounds(
                        0,
                        R.drawable.ic_words_70,
                        0,
                        0
                    )
                }
                WordsCollectionKind.IN_PROGRESS -> {
                    binding.noItemsMessageText.visibility = View.VISIBLE
                    binding.noItemsMessageText.setText(R.string.screen_unspeakable_list_inProgress_empty_title)
                    binding.noItemsMessageText.setCompoundDrawablesRelativeWithIntrinsicBounds(
                        0,
                        R.drawable.ic_words_70,
                        0,
                        0
                    )
                }
                WordsCollectionKind.FAVORITES -> {
                    binding.noItemsMessageText.visibility = View.VISIBLE
                    binding.noItemsMessageText.setText(R.string.screen_favorites_empty_clarification)
                    binding.noItemsMessageText.setCompoundDrawablesRelativeWithIntrinsicBounds(
                        0,
                        R.drawable.ic_favorites_add_white_70,
                        0,
                        0
                    )
                }
                WordsCollectionKind.USER_PACKS -> {
                    binding.noItemsMessageText.visibility = View.VISIBLE
                    binding.noItemsMessageText.setText(R.string.words_collections_empty_clarification)
                    binding.noItemsMessageText.setCompoundDrawablesRelativeWithIntrinsicBounds(
                        0,
                        R.drawable.ic_collection_add_white_70,
                        0,
                        0
                    )
                }
                else -> {
                    binding.noItemsMessageText.visibility = View.GONE
                    binding.noItemsMessageText.text = ""
                }
            }
        } else {
            binding.noItemsMessageText.visibility = View.GONE
        }
        if (hasWordsAvailableForPractice) {
            binding.startButton.visibility = View.VISIBLE
            updateStartButtonAppearance(practiceAvailable, expiresInMillis)
        } else {
            binding.startButton.visibility = View.GONE
            binding.wordsTimerTextView.visibility = View.GONE
            wordsTimer.stop()
        }
        wordsListHeaderAdapter?.updateData(
            wordsCollectionKind,
            packTitle,
            packIcon,
            packEmoji,
            items.size
        )
        wordsListItemAdapter?.submitList(items)
    }

    private fun updateStartButtonAppearance(practiceAvailable: Boolean, expiresInMillis: Long) {
        if (practiceAvailable) {
            binding.startButtonText.setText(R.string.personalizing_button_start)
            binding.startButtonLockIcon.visibility = View.GONE
            binding.wordsTimerTextView.visibility = View.GONE
            wordsTimer.stop()
            return
        }
        binding.startButtonLockIcon.visibility = View.VISIBLE
        binding.startButtonText.setText(R.string.screen_journey_unlock)
        binding.wordsTimerTextView.visibility = View.VISIBLE
        wordsTimer.setOnFinishListener {
            interactor.wordsTimerFinished()
        }
        wordsTimer.setOnTickListener { hours, minutes, seconds, _ ->
            binding.wordsTimerTextView.text = getString(
                R.string.words_collections_adding_collection_practice_locked,
                "$hours:$minutes:$seconds"
            )
        }
        wordsTimer.start(expiresInMillis, 0L)
    }

    override fun displayItemUpdate(items: List<WordListItem>) {
        if (items.isEmpty()) {
            binding.noItemsMessageText.visibility = View.VISIBLE
        } else {
            binding.noItemsMessageText.visibility = View.GONE
        }
        wordsListItemAdapter?.submitList(items)
    }

    override fun displayPlay(text: String) {
        val mediaItem = MediaItem.fromUri(Uri.parse(text))
        wordAudioPlayer?.setMediaItem(mediaItem)
        wordAudioPlayer?.prepare()
        wordAudioPlayer?.play()
    }

    override fun displayStop() {
        wordAudioPlayer?.stop()
    }

    override fun displaySortModal(sortOptions: List<SortKindItem>) {
        router.openSortModal(sortOptions)
    }

    override fun displayWordsPractice(
        wordsCollectionKind: WordsCollectionKind,
        selectedWords: List<Int>,
        packId: Int,
        difficulty: String,
        wordsCount: Int
    ) {
        router.openWordsPractice(
            wordsPracticeResultLauncher,
            wordsCollectionKind,
            selectedWords,
            packId,
            difficulty,
            wordsCount
        )
    }

    override fun displayFiveStarRateModal() {
        router.openFiveStarRateModal()
    }

    override fun displayFirstWordsFeedbackModal(packId: Int) {
        router.openFirstWordsFeedbackModal(packId)
    }

    override fun displayDailyWordsWidgetModal() {
        router.openDailyWordsWidgetModal()
    }

    override fun displayWordsListReviewButtonTooltip() {
        ModalTextTooltip(
            this,
            this,
            binding.startButton,
            BalloonAlign.TOP,
            -2,
            ModalTextTooltip.HighlightShape.ROUND_RECT,
            ModalTextTooltip.AnchorActionType.CLICK,
            R.string.words_tooltip_in_progress_review
        ).show()
    }

    override fun displayWordInReviewHint() {
        router.openWordInReviewHint()
    }

    override fun displayWordsUserPackMenuModal() {
        router.openWordsUserPackMenuModal()
    }

    override fun displayDeleteCollectionAlert(packTitle: String) {
        val title = getString(
            R.string.words_collections_adding_collection_remove_with_name_title,
            packTitle
        )
        val message = getString(
            R.string.words_collections_adding_collection_remove_with_name_description,
            packTitle
        )
        val dialog = AlertDialog.Builder(this, R.style.Dialog)
            .setTitle(title)
            .setMessage(message)
            .setCancelable(false)
            .setPositiveButton(R.string.common_delete) { _, _ ->
                interactor.requestDeleteCollection()
            }
            .setNegativeButton(R.string.common_cancel) { _, _ -> }
            .create()
        dialog.show()
        val negativeButton = dialog.getButton(AlertDialog.BUTTON_NEGATIVE)
        negativeButton.setTextColor(getColor(R.color.warnings_blue))
        val negativeParams = negativeButton.layoutParams as LinearLayout.LayoutParams
        negativeParams.gravity = Gravity.CENTER
        negativeButton.layoutParams = negativeParams
        val positiveButton = dialog.getButton(AlertDialog.BUTTON_POSITIVE)
        positiveButton.setTextColor(getColor(R.color.warnings_red))
        val positiveParams = positiveButton.layoutParams as LinearLayout.LayoutParams
        positiveParams.gravity = Gravity.CENTER
        positiveButton.layoutParams = positiveParams
    }

    override fun displayRenameCollection(packId: Int, packTitle: String, packEmoji: String) {
        router.openRenameCollection(wordsCollectionDataLauncher, packId, packTitle, packEmoji)
    }

    override fun displayPaywall() {
        router.openPaywall()
    }

    override fun displayWinbackOffer() {
        router.openWinbackOffer()
    }

    override fun onDestroy() {
        super.onDestroy()
        wordAudioPlayer?.stop()
        wordAudioPlayer?.release()
        wordAudioPlayer = null
        wordsTimer.stop()
    }

    companion object {
        const val ACTIVITY_SOURCE_EXTRA = "ACTIVITY_SOURCE_EXTRA"
        const val DIFFICULTY_EXTRA = "DIFFICULTY_EXTRA"
        const val PACK_EMOJI_EXTRA = "PACK_EMOJI_EXTRA"
        const val PACK_ICON_EXTRA = "PACK_ICON_EXTRA"
        const val PACK_ID_EXTRA = "PACK_ID_EXTRA"
        const val PACK_TITLE_EXTRA = "PACK_TITLE_EXTRA"
        const val WORDS_COLLECTION_KIND_EXTRA = "WORDS_COLLECTION_KIND_EXTRA"
        const val WORDS_COUNT_EXTRA = "WORDS_COUNT_EXTRA"
    }
}
