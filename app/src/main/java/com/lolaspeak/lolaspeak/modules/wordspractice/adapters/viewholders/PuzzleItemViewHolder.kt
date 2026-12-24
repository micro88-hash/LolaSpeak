package com.lolaspeak.lolaspeak.modules.wordspractice.adapters.viewholders

import android.view.MotionEvent
import android.view.View
import androidx.recyclerview.widget.ItemTouchHelper
import androidx.recyclerview.widget.RecyclerView
import com.google.android.flexbox.FlexDirection
import com.google.android.flexbox.FlexboxLayoutManager
import com.lolaspeak.lolaspeak.R
import com.lolaspeak.lolaspeak.databinding.WordsPuzzlePracticeItemBinding
import com.lolaspeak.lolaspeak.extensions.isSmallScreen
import com.lolaspeak.lolaspeak.extensions.noPunctuation
import com.lolaspeak.lolaspeak.extensions.performHapticFeedback
import com.lolaspeak.lolaspeak.helpers.BackgroundFactory
import com.lolaspeak.lolaspeak.helpers.UIHelper
import com.lolaspeak.lolaspeak.modules.wordspractice.adapters.PuzzleSourceWordItemAdapter
import com.lolaspeak.lolaspeak.modules.wordspractice.adapters.PuzzleTargetWordItemAdapter
import com.lolaspeak.lolaspeak.modules.wordspractice.adapters.WordsPracticeItemsAdapter
import com.lolaspeak.lolaspeak.modules.wordspractice.model.PuzzleSourceWordItem
import com.lolaspeak.lolaspeak.modules.wordspractice.model.PuzzleTargetWordItem
import com.lolaspeak.lolaspeak.modules.wordspractice.model.WordAudioItem
import com.lolaspeak.lolaspeak.modules.wordspractice.model.WordsPracticeItem
import com.lolaspeak.lolaspeak.modules.wordspractice.model.WordsPracticeItemKind
import com.lolaspeak.lolaspeak.modules.wordspractice.model.WordsPracticeItemResult
import java.util.Locale

class PuzzleItemViewHolder(
    private val binding: WordsPuzzlePracticeItemBinding,
    private val parentAdapter: WordsPracticeItemsAdapter,
) : WordsPracticeItemsAdapter.WordsPracticeItemsViewHolder(binding.root) {

    private val sourceAdapter = PuzzleSourceWordItemAdapter(
        onItemClicked = ::onSourceItemClicked,
        onTextToSpeech = { text ->
            parentAdapter.onWordAudio.invoke(WordAudioItem(audio = null, text = text))
        },
    )

    private val targetAdapter = PuzzleTargetWordItemAdapter(
        onItemDrag = ::onTargetItemDrag,
        onItemClicked = ::onTargetItemClicked,
        onTextToSpeech = { text ->
            parentAdapter.onWordAudio.invoke(WordAudioItem(audio = null, text = text))
        },
    )

    private val selectedIds = mutableListOf<Int>()

    private val touchHelper: ItemTouchHelper

    init {
        val context = itemView.context
        if (context != null) {
            binding.sourceRecyclerView.layoutManager = FlexboxLayoutManager(context).apply {
                flexDirection = FlexDirection.ROW
            }
            binding.sourceRecyclerView.adapter = sourceAdapter

            binding.targetRecyclerView.layoutManager = FlexboxLayoutManager(context).apply {
                flexDirection = FlexDirection.ROW
            }
            binding.targetRecyclerView.adapter = targetAdapter

            binding.taskTextView.minHeight = if (context.isSmallScreen()) {
                0
            } else {
                UIHelper.dip2px(context, 108f)
            }
        }

        touchHelper = ItemTouchHelper(
            object : ItemTouchHelper.SimpleCallback(
                ItemTouchHelper.UP or ItemTouchHelper.DOWN or ItemTouchHelper.LEFT or ItemTouchHelper.RIGHT,
                0,
            ) {
                private var isDragging = false

                override fun isLongPressDragEnabled(): Boolean = false

                override fun onMove(
                    recyclerView: RecyclerView,
                    viewHolder: RecyclerView.ViewHolder,
                    target: RecyclerView.ViewHolder,
                ): Boolean {
                    val fromPosition = viewHolder.bindingAdapterPosition
                    val toPosition = target.bindingAdapterPosition
                    if (fromPosition == RecyclerView.NO_POSITION || toPosition == RecyclerView.NO_POSITION) {
                        return false
                    }
                    if (fromPosition < 0 || fromPosition >= selectedIds.size ||
                        toPosition < 0 || toPosition >= selectedIds.size
                    ) {
                        return false
                    }
                    val id = selectedIds.removeAt(fromPosition)
                    selectedIds.add(toPosition, id)
                    updateItemLists(checked = false)
                    recyclerView.performHapticFeedback()
                    return true
                }

                override fun onSelectedChanged(viewHolder: RecyclerView.ViewHolder?, actionState: Int) {
                    super.onSelectedChanged(viewHolder, actionState)
                    if (actionState == ItemTouchHelper.ACTION_STATE_DRAG) {
                        isDragging = true
                        return
                    }
                    if (actionState == ItemTouchHelper.ACTION_STATE_IDLE && isDragging) {
                        isDragging = false
                        binding.targetRecyclerView.performHapticFeedback()
                    }
                }

                override fun onSwiped(viewHolder: RecyclerView.ViewHolder, direction: Int) = Unit
            },
        )
        touchHelper.attachToRecyclerView(binding.targetRecyclerView)

        binding.resultContainer.translateButton.setOnTouchListener { view, event ->
            when (event.action) {
                MotionEvent.ACTION_DOWN -> {
                    binding.resultContainer.translateButton.performHapticFeedback()
                    binding.resultContainer.correctSentenceTitle.visibility = View.GONE
                    binding.resultContainer.correctSentenceText.visibility = View.GONE
                    binding.resultContainer.meaningTitle.visibility = View.VISIBLE
                    binding.resultContainer.meaningText.visibility = View.VISIBLE
                }
                MotionEvent.ACTION_UP, MotionEvent.ACTION_CANCEL -> {
                    binding.resultContainer.translateButton.performHapticFeedback()
                    if (!getPuzzleResult().isCorrect) {
                        binding.resultContainer.correctSentenceTitle.visibility = View.VISIBLE
                        binding.resultContainer.correctSentenceText.visibility = View.VISIBLE
                    }
                    binding.resultContainer.meaningTitle.visibility = View.GONE
                    binding.resultContainer.meaningText.visibility = View.GONE
                }
            }
            view.onTouchEvent(event)
        }

        if (context != null) {
            binding.checkButton.background = BackgroundFactory.primaryButton(context)
        }

        binding.checkButton.setOnClickListener {
            binding.checkButton.performHapticFeedback()
            binding.checkButton.visibility = View.GONE
            parentAdapter.onCheck.invoke()
        }
    }

    override fun bind(item: WordsPracticeItem) {
        this.item = item
        selectedIds.clear()
        sourceAdapter.submitList(null)
        targetAdapter.submitList(null)
        sourceAdapter.isLocked = false
        targetAdapter.isLocked = false

        binding.resultContainer.root.alpha = 0f
        binding.sourceRecyclerView.visibility = View.VISIBLE
        binding.checkButton.visibility = View.VISIBLE

        val task = item.data.task
        if (task.isNullOrEmpty()) {
            binding.taskDescriptionTextView.setText(item.kind.descriptionRes)
        } else {
            binding.taskDescriptionTextView.text = task
        }

        if (item.kind == WordsPracticeItemKind.LISTEN_PUZZLE) {
            binding.nativeSpeakerPlayer.visibility = View.VISIBLE
            item.data.audio?.let { binding.nativeSpeakerPlayer.setAudioUrl(it, item.data.sentence) }
            binding.nativeSpeakerPlayer.setNormalPlaybackButtonIcons(
                R.drawable.ic_play_yellow_circle,
                R.drawable.ic_stop_yellow_circle,
                1f,
            )
            binding.nativeSpeakerPlayer.setSlowPlaybackButtonIcons(
                R.drawable.ic_snail_glassy,
                R.drawable.ic_stop_glassy,
                1f,
            )
            binding.taskTextView.visibility = View.GONE
        } else {
            binding.nativeSpeakerPlayer.visibility = View.GONE
            binding.taskTextView.visibility = View.VISIBLE
            binding.taskTextView.text = item.data.translation
        }

        updateItemLists(checked = false)
    }

    private fun onSourceItemClicked(itemId: Int) {
        if (selectedIds.contains(itemId)) {
            return
        }
        selectedIds.add(itemId)
        updateItemLists(checked = false)
    }

    private fun onTargetItemClicked(itemId: Int) {
        if (selectedIds.remove(itemId)) {
            updateItemLists(checked = false)
        }
    }

    private fun onTargetItemDrag(viewHolder: RecyclerView.ViewHolder) {
        touchHelper.startDrag(viewHolder)
    }

    private fun updateItemLists(checked: Boolean) {
        binding.checkButton.isEnabled = selectedIds.isNotEmpty()
        if (selectedIds.isNotEmpty()) {
            binding.nativeSpeakerPlayer.setNormalPlaybackButtonIcons(
                R.drawable.ic_sound_glassy,
                R.drawable.ic_stop_glassy,
                1f,
            )
        }

        val item = item
        val sourceItems = item?.data?.options?.map { option ->
            PuzzleSourceWordItem(
                id = option.id,
                text = option.word,
                isSelected = selectedIds.contains(option.id),
            )
        }.orEmpty()
        sourceAdapter.submitList(sourceItems)

        val errorIndices = getPuzzleResult().errorIndices
        val targetItems = selectedIds.mapIndexedNotNull { index, selectedId ->
            val option = item?.data?.options?.find { it.id == selectedId } ?: return@mapIndexedNotNull null
            val state = if (checked && errorIndices.contains(index)) {
                PuzzleTargetWordItem.State.INCORRECT
            } else {
                PuzzleTargetWordItem.State.NORMAL
            }
            PuzzleTargetWordItem(
                id = option.id,
                text = option.word,
                state = state,
            )
        }
        targetAdapter.submitList(targetItems)
    }

    private fun getPuzzleResult(): PuzzleResult {
        val item = item
        val options = selectedIds.mapNotNull { selectedId ->
            item?.data?.options?.find { it.id == selectedId }
        }
        val sentence = item?.data?.sentence
        val errorIndices = mutableListOf<Int>()
        var isCorrect = false

        if (options.isNotEmpty() && !sentence.isNullOrEmpty()) {
            val expectedWords = sentence.noPunctuation.lowercase(Locale.ROOT).split(' ')
            options.forEachIndexed { index, option ->
                if (index < expectedWords.size) {
                    val actualWord = option.word.lowercase(Locale.ROOT)
                    if (actualWord != expectedWords[index]) {
                        errorIndices.add(index)
                    }
                }
            }
            isCorrect = errorIndices.isEmpty() && options.size == expectedWords.size
        }

        return PuzzleResult(isCorrect, errorIndices)
    }

    override fun check(): WordsPracticeItemResult {
        sourceAdapter.isLocked = true
        targetAdapter.isLocked = true
        updateItemLists(checked = true)

        val isCorrect = getPuzzleResult().isCorrect
        val context = itemView.context
        val resultContainer = binding.resultContainer

        resultContainer.meaningTitle.visibility = View.GONE
        resultContainer.meaningText.visibility = View.GONE

        if (context != null) {
            if (isCorrect) {
                resultContainer.resultTextView.setTextColor(context.getColor(R.color.warnings_green))
                resultContainer.resultTextView.setText(R.string.screen_unspeakable_modes_answer_bravo)
                resultContainer.resultTextView.compoundDrawablePadding = UIHelper.dip2px(context, 8f)
                resultContainer.resultTextView.setCompoundDrawablesRelativeWithIntrinsicBounds(
                    0,
                    R.drawable.ic_tick_in_green_circle_32,
                    0,
                    0,
                )
                resultContainer.translateButton.visibility = View.GONE
                resultContainer.correctSentenceTitle.visibility = View.GONE
                resultContainer.correctSentenceText.visibility = View.GONE
            } else {
                val translation = item?.data?.translation
                if (!translation.isNullOrEmpty()) {
                    resultContainer.translateButton.visibility = View.VISIBLE
                    resultContainer.meaningText.text = translation
                } else {
                    resultContainer.translateButton.visibility = View.GONE
                }
                resultContainer.resultTextView.setTextColor(context.getColor(R.color.warnings_red))
                resultContainer.resultTextView.setText(R.string.screen_unspeakable_modes_answer_incorrect)
                resultContainer.resultTextView.compoundDrawablePadding = UIHelper.dip2px(context, 12f)
                resultContainer.resultTextView.setCompoundDrawablesRelativeWithIntrinsicBounds(
                    R.drawable.ic_cross_in_red_circle_20,
                    0,
                    0,
                    0,
                )
                resultContainer.correctSentenceTitle.visibility = View.VISIBLE
                resultContainer.correctSentenceText.visibility = View.VISIBLE
                resultContainer.correctSentenceText.text = item?.data?.sentence.orEmpty()
            }
        }

        binding.sourceRecyclerView.visibility = View.GONE
        binding.resultContainer.root.animate().alpha(1f).setDuration(250).withLayer().start()

        val item = item
        return WordsPracticeItemResult(
            isCorrect = isCorrect,
            itemId = item?.id ?: 0,
            wordId = item?.data?.correctId ?: 0,
        )
    }

    override fun releaseResources() {
        if (item?.kind == WordsPracticeItemKind.LISTEN_PUZZLE) {
            binding.nativeSpeakerPlayer.releaseResources()
        }
    }

    override fun playAudio() {
        if (item?.kind == WordsPracticeItemKind.LISTEN_PUZZLE) {
            binding.nativeSpeakerPlayer.play()
        }
    }

    override fun stopAudio() {
        if (item?.kind == WordsPracticeItemKind.LISTEN_PUZZLE) {
            binding.nativeSpeakerPlayer.stop()
        }
    }

    private data class PuzzleResult(
        val isCorrect: Boolean,
        val errorIndices: List<Int>,
    )
}
