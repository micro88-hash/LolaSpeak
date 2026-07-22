package com.lolaspeak.lolaspeak.modules.wordspractice.adapters.viewholders

import android.view.MotionEvent
import android.view.View
import android.view.ViewGroup
import androidx.core.view.updateLayoutParams
import androidx.recyclerview.widget.LinearLayoutManager
import com.google.android.flexbox.FlexDirection
import com.google.android.flexbox.FlexboxLayoutManager
import com.lolaspeak.lolaspeak.R
import com.lolaspeak.lolaspeak.components.RecyclerViewSpacerItemDecoration
import com.lolaspeak.lolaspeak.databinding.WordsBlanksPracticeItemBinding
import com.lolaspeak.lolaspeak.databinding.WordsTaskResultContainerBinding
import com.lolaspeak.lolaspeak.extensions.isSmallScreen
import com.lolaspeak.lolaspeak.extensions.performHapticFeedback
import com.lolaspeak.lolaspeak.extensions.setText
import com.lolaspeak.lolaspeak.helpers.UIHelper
import com.lolaspeak.lolaspeak.modules.languages.helpers.UserLanguageHelper
import com.lolaspeak.lolaspeak.modules.wordspractice.adapters.FillInBlanksWordItemAdapter
import com.lolaspeak.lolaspeak.modules.wordspractice.adapters.SingleChoiceOptionAdapter
import com.lolaspeak.lolaspeak.modules.wordspractice.adapters.WordsPracticeItemsAdapter
import com.lolaspeak.lolaspeak.modules.wordspractice.model.FillInBlanksWordItem
import com.lolaspeak.lolaspeak.modules.wordspractice.model.SingleChoiceOption
import com.lolaspeak.lolaspeak.modules.wordspractice.model.WordAudioItem
import com.lolaspeak.lolaspeak.modules.wordspractice.model.WordsPracticeItem
import com.lolaspeak.lolaspeak.modules.wordspractice.model.WordsPracticeItemResult
import com.lolaspeak.lolaspeak.networking.model.practice.WordIndex
import com.lolaspeak.lolaspeak.networking.model.words.practice.WordsPracticeItemOption
import java.util.Locale

class BlanksItemViewHolder(
    private val binding: WordsBlanksPracticeItemBinding,
    private val parentAdapter: WordsPracticeItemsAdapter,
) : WordsPracticeItemsAdapter.WordsPracticeItemsViewHolder(binding.root) {

    private var selectedOptionId = -1

    private val optionsAdapter = SingleChoiceOptionAdapter(
        isPairs = false,
        allowTwoLinesText = false,
        onOptionSelected = ::onOptionSelected,
    )

    private val wordsAdapter = FillInBlanksWordItemAdapter()

    init {
        itemView.context?.let { context ->
            val spacerDp = if (context.isSmallScreen()) 12f else 16f
            val bottomMarginDp = if (context.isSmallScreen()) 96f else 108f

            binding.optionsRecyclerView.apply {
                (layoutParams as? ViewGroup.MarginLayoutParams)?.let { params ->
                    params.bottomMargin = UIHelper.dip2px(context, bottomMarginDp)
                    layoutParams = params
                }
                layoutManager = LinearLayoutManager(context)
                addItemDecoration(
                    RecyclerViewSpacerItemDecoration(UIHelper.dip2px(context, spacerDp), 0, false),
                )
                adapter = optionsAdapter
            }

            binding.sentenceRecyclerView.apply {
                layoutManager = FlexboxLayoutManager(context).apply {
                    flexDirection = FlexDirection.ROW
                }
                addItemDecoration(
                    RecyclerViewSpacerItemDecoration(
                        0,
                        UIHelper.dip2px(context, if (context.isSmallScreen()) 4f else 8f),
                        false,
                    ),
                )
                adapter = wordsAdapter
            }

            binding.resultContainer.translateButton.setOnTouchListener { view, event ->
                handleTranslateButtonTouch(binding.resultContainer, view, event)
            }
        }
    }

    private val selectedOption: WordsPracticeItemOption?
        get() = item?.data?.options?.find { it.id == selectedOptionId }

    private val isCorrect: Boolean
        get() = item?.data?.correctId == selectedOptionId

    private fun handleTranslateButtonTouch(
        resultContainer: WordsTaskResultContainerBinding,
        view: View,
        event: MotionEvent,
    ): Boolean {
        when (event.action) {
            MotionEvent.ACTION_DOWN -> {
                resultContainer.translateButton.performHapticFeedback()
                resultContainer.correctSentenceTitle.visibility = View.GONE
                resultContainer.correctSentenceText.visibility = View.GONE
                resultContainer.meaningTitle.visibility = View.VISIBLE
                resultContainer.meaningText.visibility = View.VISIBLE
            }
            MotionEvent.ACTION_UP, MotionEvent.ACTION_CANCEL -> {
                resultContainer.translateButton.performHapticFeedback()
                if (!isCorrect) {
                    resultContainer.correctSentenceTitle.visibility = View.VISIBLE
                    resultContainer.correctSentenceText.visibility = View.VISIBLE
                }
                resultContainer.meaningTitle.visibility = View.GONE
                resultContainer.meaningText.visibility = View.GONE
            }
        }
        return view.onTouchEvent(event)
    }

    override fun bind(item: WordsPracticeItem) {
        this.item = item
        selectedOptionId = -1
        optionsAdapter.submitList(null)
        wordsAdapter.submitList(null)
        binding.resultContainer.root.alpha = 0f
        binding.optionsRecyclerView.visibility = View.VISIBLE
        val task = item.data.task
        binding.taskDescriptionTextView.text = if (task.isNullOrEmpty()) {
            itemView.context.getString(item.kind.descriptionRes)
        } else {
            task
        }
        updateItemLists(checked = false)
    }

    private fun onOptionSelected(id: Int) {
        selectedOptionId = id
        parentAdapter.onCheck.invoke()
        selectedOption?.let { parentAdapter.onWordAudio.invoke(WordAudioItem(it)) }
    }

    private fun updateItemLists(checked: Boolean) {
        optionsAdapter.submitList(getChoiceOptions(checked))
        wordsAdapter.submitList(getWordItems(checked))
    }

    private fun getWordItems(checked: Boolean): List<FillInBlanksWordItem> {
        val sentence = item?.data?.sentence ?: return emptyList()
        val words = sentence.split(" ")
        val correctId = item?.data?.correctId ?: 0
        val optionWords = item?.data?.options?.map { it.word } ?: emptyList()
        return words.mapIndexed { index, wordPart ->
            val isBlank = wordPart.contains("***")
            val text = if (isBlank) {
                item?.data?.options?.find { it.id == selectedOptionId }?.word.orEmpty()
            } else {
                wordPart
            }
            val state = when {
                !isBlank -> FillInBlanksWordItem.State.NORMAL
                !checked -> FillInBlanksWordItem.State.NORMAL
                isCorrect -> FillInBlanksWordItem.State.CORRECT
                else -> FillInBlanksWordItem.State.INCORRECT
            }
            FillInBlanksWordItem(
                id = correctId + index,
                text = text,
                isBlank = isBlank,
                options = optionWords,
                state = state,
            )
        }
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
        updateItemLists(checked = true)
        val context = itemView.context
        val resultContainer = binding.resultContainer
        resultContainer.meaningTitle.visibility = View.GONE
        resultContainer.meaningText.visibility = View.GONE
        if (context != null) {
            if (isCorrect) {
                resultContainer.root.updateLayoutParams<ViewGroup.MarginLayoutParams> {
                    bottomMargin = UIHelper.dip2px(context, 20f)
                }
                resultContainer.resultTextView.setTextColor(context.getColor(R.color.warnings_green))
                resultContainer.resultTextView.setText(R.string.screen_unspeakable_modes_answer_bravo)
                resultContainer.resultTextView.setCompoundDrawablesRelativeWithIntrinsicBounds(
                    R.drawable.ic_tick_in_green_circle_20,
                    0,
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
                resultContainer.root.updateLayoutParams<ViewGroup.MarginLayoutParams> {
                    bottomMargin = UIHelper.dip2px(context, 88f)
                }
                resultContainer.resultTextView.setTextColor(context.getColor(R.color.warnings_red))
                resultContainer.resultTextView.setText(R.string.screen_unspeakable_modes_answer_incorrect)
                resultContainer.resultTextView.setCompoundDrawablesRelativeWithIntrinsicBounds(
                    R.drawable.ic_cross_in_red_circle_20,
                    0,
                    0,
                    0,
                )
                val correctOption = item?.data?.options?.find { it.id == item?.data?.correctId }
                if (correctOption != null) {
                    resultContainer.correctSentenceTitle.visibility = View.VISIBLE
                    resultContainer.correctSentenceText.visibility = View.VISIBLE
                    val sentence = item?.data?.sentence.orEmpty()
                    val blankIndex = sentence.indexOf("***")
                    if (blankIndex != -1) {
                        var corrected = sentence.replace("***", correctOption.word)
                        if (corrected.isNotEmpty()) {
                            val firstChar = corrected[0]
                            val titleCasedFirst = if (firstChar.isLowerCase()) {
                                firstChar.titlecase(Locale(UserLanguageHelper.ENG_LANG_CODE))
                            } else {
                                firstChar.toString()
                            }
                            corrected = titleCasedFirst + corrected.substring(1)
                        }
                        resultContainer.correctSentenceText.setText(
                            corrected,
                            listOf(WordIndex(blankIndex, blankIndex + correctOption.word.length)),
                            R.color.warnings_green,
                        )
                    } else {
                        resultContainer.correctSentenceText.text = ""
                    }
                }
                binding.optionsRecyclerView.visibility = View.GONE
            }
        }
        binding.resultContainer.root.animate().alpha(1f).setDuration(250L).withLayer().start()
        return WordsPracticeItemResult(
            isCorrect = isCorrect,
            itemId = item?.id ?: 0,
            wordId = item?.data?.correctId ?: 0,
        )
    }
}
