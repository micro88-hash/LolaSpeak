package com.lolaspeak.lolaspeak.modules.wordspractice.adapters.viewholders

import androidx.recyclerview.widget.LinearLayoutManager
import com.lolaspeak.lolaspeak.R
import com.lolaspeak.lolaspeak.components.RecyclerViewSpacerItemDecoration
import com.lolaspeak.lolaspeak.databinding.WordsSingleChoicePracticeItemBinding
import com.lolaspeak.lolaspeak.extensions.isSmallScreen
import com.lolaspeak.lolaspeak.helpers.UIHelper
import com.lolaspeak.lolaspeak.modules.wordspractice.adapters.SingleChoiceOptionAdapter
import com.lolaspeak.lolaspeak.modules.wordspractice.adapters.WordsPracticeItemsAdapter
import com.lolaspeak.lolaspeak.modules.wordspractice.model.SingleChoiceOption
import com.lolaspeak.lolaspeak.modules.wordspractice.model.WordAudioItem
import com.lolaspeak.lolaspeak.modules.wordspractice.model.WordsPracticeItem
import com.lolaspeak.lolaspeak.modules.wordspractice.model.WordsPracticeItemKind
import com.lolaspeak.lolaspeak.modules.wordspractice.model.WordsPracticeItemResult
import com.lolaspeak.lolaspeak.networking.model.words.practice.WordsPracticeItemOption

class SingleChoiceItemViewHolder(
    private val binding: WordsSingleChoicePracticeItemBinding,
    private val parentAdapter: WordsPracticeItemsAdapter,
) : WordsPracticeItemsAdapter.WordsPracticeItemsViewHolder(binding.root) {

    private var selectedOptionId = -1

    private val optionsAdapter = SingleChoiceOptionAdapter(
        isPairs = false,
        allowTwoLinesText = false,
        onOptionSelected = ::onOptionSelected,
    )

    init {
        itemView.context?.let { context ->
            val spacerDp = if (context.isSmallScreen()) 12f else 16f
            val bottomMarginDp = if (context.isSmallScreen()) 96f else 108f

            binding.optionsRecyclerView.apply {
                (layoutParams as? android.view.ViewGroup.MarginLayoutParams)?.let { params ->
                    params.bottomMargin = UIHelper.dip2px(context, bottomMarginDp)
                    layoutParams = params
                }
                layoutManager = LinearLayoutManager(context)
                addItemDecoration(
                    RecyclerViewSpacerItemDecoration(UIHelper.dip2px(context, spacerDp), 0, false),
                )
                adapter = optionsAdapter
            }
        }
    }

    private val selectedOption: WordsPracticeItemOption?
        get() = item?.data?.options?.find { it.id == selectedOptionId }

    override fun bind(item: WordsPracticeItem) {
        this.item = item
        selectedOptionId = -1
        optionsAdapter.submitList(null)
        binding.resultTextView.alpha = 0f
        val task = item.data.task
        binding.taskDescriptionTextView.text = if (task.isNullOrEmpty()) {
            itemView.context.getString(item.kind.descriptionRes)
        } else {
            task
        }
        val correctOption = item.data.options.find { it.id == item.data.correctId }
        if (item.kind == WordsPracticeItemKind.LISTEN_SINGLE_CHOICE) {
            binding.nativeSpeakerPlayer.visibility = android.view.View.VISIBLE
            binding.wordTextView.visibility = android.view.View.GONE
            binding.wordBottomLine.visibility = android.view.View.GONE
            correctOption?.audio?.let { binding.nativeSpeakerPlayer.setAudioUrl(it, correctOption.word) }
            binding.nativeSpeakerPlayer.setNormalPlaybackButtonIcons(
                R.drawable.ic_play_yellow_circle,
                R.drawable.ic_stop_yellow_circle,
                1.0f,
            )
            binding.nativeSpeakerPlayer.setSlowPlaybackButtonIcons(
                R.drawable.ic_snail_glassy,
                R.drawable.ic_stop_glassy,
                1.0f,
            )
        } else {
            binding.nativeSpeakerPlayer.visibility = android.view.View.GONE
            binding.wordTextView.visibility = android.view.View.VISIBLE
            binding.wordBottomLine.visibility = android.view.View.VISIBLE
            binding.wordTextView.text = correctOption?.translation
        }
        optionsAdapter.submitList(getChoiceOptions(checked = false))
    }

    private fun onOptionSelected(id: Int) {
        selectedOptionId = id
        parentAdapter.onCheck.invoke()
        selectedOption?.let { parentAdapter.onWordAudio.invoke(WordAudioItem(it)) }
        binding.nativeSpeakerPlayer.setNormalPlaybackButtonIcons(
            R.drawable.ic_sound_glassy,
            R.drawable.ic_stop_glassy,
            1.0f,
        )
    }

    private fun getChoiceOptions(checked: Boolean): List<SingleChoiceOption> {
        val options = item?.data?.options ?: return emptyList()
        return options.map { option ->
            val state = when {
                checked -> when {
                    option.id == selectedOptionId -> {
                        if (option.id == item?.data?.correctId) {
                            SingleChoiceOption.State.SELECTED_CORRECT_TEXT
                        } else {
                            SingleChoiceOption.State.SELECTED_INCORRECT
                        }
                    }
                    option.id == item?.data?.correctId -> SingleChoiceOption.State.CORRECT
                    else -> SingleChoiceOption.State.DISABLED_TEXT
                }
                option.id == selectedOptionId -> SingleChoiceOption.State.SELECTED
                else -> SingleChoiceOption.State.NORMAL
            }
            SingleChoiceOption(option.id, option.word, state)
        }
    }

    override fun check(): WordsPracticeItemResult {
        optionsAdapter.submitList(getChoiceOptions(checked = true))
        val isCorrect = item?.data?.correctId == selectedOptionId
        val context = itemView.context
        if (context != null && isCorrect) {
            binding.resultTextView.setTextColor(context.getColor(R.color.warnings_green))
            binding.resultTextView.setText(R.string.screen_unspeakable_modes_answer_bravo)
            binding.resultTextView.setCompoundDrawablesRelativeWithIntrinsicBounds(
                R.drawable.ic_tick_in_green_circle_20,
                0,
                0,
                0,
            )
            binding.resultTextView.animate().alpha(1f).setDuration(250L).withLayer().start()
        }
        return WordsPracticeItemResult(
            isCorrect = isCorrect,
            itemId = item?.id ?: 0,
            wordId = item?.data?.correctId ?: 0,
        )
    }

    override fun releaseResources() {
        if (item?.kind == WordsPracticeItemKind.LISTEN_SINGLE_CHOICE) {
            binding.nativeSpeakerPlayer.releaseResources()
        }
    }

    override fun playAudio() {
        if (item?.kind == WordsPracticeItemKind.LISTEN_SINGLE_CHOICE) {
            binding.nativeSpeakerPlayer.play()
        }
    }

    override fun stopAudio() {
        if (item?.kind == WordsPracticeItemKind.LISTEN_SINGLE_CHOICE) {
            binding.nativeSpeakerPlayer.stop()
        }
    }
}
