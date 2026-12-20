package com.lolaspeak.lolaspeak.modules.languagetest.adapters

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.google.android.flexbox.FlexDirection
import com.google.android.flexbox.FlexboxLayoutManager
import com.lolaspeak.lolaspeak.databinding.GrammarTestPageBinding
import com.lolaspeak.lolaspeak.modules.languagetest.model.GrammarTestFillInBlanksItem
import com.lolaspeak.lolaspeak.modules.languagetest.model.LanguageTestOption
import com.lolaspeak.lolaspeak.modules.languagetest.model.LanguageTestOptionType
import com.lolaspeak.lolaspeak.networking.model.firstlaunch.GrammarTestItem
import com.lolaspeak.lolaspeak.networking.model.firstlaunch.GrammarTestItemType

class GrammarTestPageAdapter(
    private val onResultReceived: (itemId: Int, result: Boolean) -> Unit
) : ListAdapter<GrammarTestItem, RecyclerView.ViewHolder>(ItemDiffCallBack()) {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): RecyclerView.ViewHolder {
        val binding = GrammarTestPageBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return ItemViewHolder(binding)
    }

    override fun onBindViewHolder(holder: RecyclerView.ViewHolder, position: Int) {
        (holder as ItemViewHolder).bind(getItem(position))
    }

    private inner class ItemViewHolder(
        private val binding: GrammarTestPageBinding,
    ) : RecyclerView.ViewHolder(binding.root) {

        private var isAnswered = false
        private var optionAdapter: LanguageTestOptionAdapter? = null
        private var sentenceAdapter: GrammarTestFillInBlanksItemAdapter? = null

        fun bind(item: GrammarTestItem) {
            isAnswered = false
            val context = binding.root.context ?: return
            when (item.type) {
                GrammarTestItemType.MULTIPLE_CHOICE -> {
                    binding.taskText.visibility = View.VISIBLE
                    binding.taskText.text = item.question
                    binding.sentenceRecycler.visibility = View.GONE
                    binding.optionsRecycler.layoutManager = GridLayoutManager(context, 2)
                    // picture tiles: a centred 2 x 2 grid of about 130 dp, like the website
                    setOptionsMargin(52f)
                }
                GrammarTestItemType.FILL_IN_BLANK -> {
                    binding.taskText.visibility = View.GONE
                    binding.sentenceRecycler.visibility = View.VISIBLE
                    binding.sentenceRecycler.layoutManager = FlexboxLayoutManager(context).apply {
                        flexDirection = FlexDirection.ROW
                        // centred lines, like the website
                        justifyContent = com.google.android.flexbox.JustifyContent.CENTER
                    }
                    sentenceAdapter = GrammarTestFillInBlanksItemAdapter().also { adapter ->
                        binding.sentenceRecycler.adapter = adapter
                        adapter.submitList(getFillInBlankItems(item, null))
                    }
                    binding.optionsRecycler.layoutManager = LinearLayoutManager(context)
                    setOptionsMargin(16f)
                }
            }
            optionAdapter = LanguageTestOptionAdapter { option ->
                onOptionSelected(item, option)
            }.also { adapter ->
                binding.optionsRecycler.adapter = adapter
                adapter.submitList(getOptions(item, null))
            }
        }

        private fun setOptionsMargin(dp: Float) {
            val px = (dp * binding.root.resources.displayMetrics.density).toInt()
            (binding.optionsRecycler.layoutParams as ViewGroup.MarginLayoutParams).apply {
                marginStart = px
                marginEnd = px
            }
            binding.optionsRecycler.requestLayout()
        }

        private fun onOptionSelected(item: GrammarTestItem, option: LanguageTestOption) {
            if (isAnswered) return
            isAnswered = true
            optionAdapter?.submitList(getOptions(item, option))
            if (item.type == GrammarTestItemType.FILL_IN_BLANK) {
                sentenceAdapter?.submitList(getFillInBlankItems(item, option))
            }
            onResultReceived(item.id, option.id == item.correctAnswer)
        }

        private fun getOptions(
            item: GrammarTestItem,
            selectedOption: LanguageTestOption?,
        ): List<LanguageTestOption> = item.options.map { grammarOption ->
            val optionType = when (item.type) {
                GrammarTestItemType.MULTIPLE_CHOICE -> LanguageTestOptionType.IMAGE_BUTTON
                GrammarTestItemType.FILL_IN_BLANK -> LanguageTestOptionType.NARROW_TEXT_BUTTON
            }
            LanguageTestOption(grammarOption, optionType, grammarOption.id == selectedOption?.id)
        }

        private fun getFillInBlankItems(
            item: GrammarTestItem,
            selectedOption: LanguageTestOption?,
        ): List<GrammarTestFillInBlanksItem> {
            val words = item.question.split(" ")
            return words.mapIndexed { index, word ->
                val isBlank = word.contains("____")
                var displayText = word
                if (isBlank) {
                    val selectedGrammarOption = item.options.find { it.id == selectedOption?.id }
                    displayText = selectedGrammarOption?.text ?: ""
                }
                val state = when {
                    !isBlank -> GrammarTestFillInBlanksItem.State.NORMAL
                    selectedOption != null -> GrammarTestFillInBlanksItem.State.ANSWERED
                    else -> GrammarTestFillInBlanksItem.State.NORMAL
                }
                GrammarTestFillInBlanksItem(
                    index,
                    displayText,
                    isBlank,
                    item.options.map { it.text },
                    state,
                )
            }
        }
    }

    private class ItemDiffCallBack : DiffUtil.ItemCallback<GrammarTestItem>() {
        override fun areItemsTheSame(oldItem: GrammarTestItem, newItem: GrammarTestItem): Boolean =
            oldItem.id == newItem.id

        override fun areContentsTheSame(oldItem: GrammarTestItem, newItem: GrammarTestItem): Boolean =
            oldItem == newItem
    }
}
