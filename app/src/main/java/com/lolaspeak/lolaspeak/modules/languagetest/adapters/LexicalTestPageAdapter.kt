package com.lolaspeak.lolaspeak.modules.languagetest.adapters

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.appcompat.content.res.AppCompatResources
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.lolaspeak.lolaspeak.R
import com.lolaspeak.lolaspeak.databinding.LexicalTestCombinePageBinding
import com.lolaspeak.lolaspeak.databinding.LexicalTestNegativePositivePageBinding
import com.lolaspeak.lolaspeak.databinding.LexicalTestSingleChoicePageBinding
import com.lolaspeak.lolaspeak.extensions.performHapticFeedback
import com.lolaspeak.lolaspeak.helpers.BackgroundFactory
import com.lolaspeak.lolaspeak.modules.languagetest.model.LanguageTestOption
import com.lolaspeak.lolaspeak.modules.languagetest.model.LanguageTestOptionType
import com.lolaspeak.lolaspeak.networking.DownloadImageTask
import com.lolaspeak.lolaspeak.networking.model.firstlaunch.LexicalTestItem
import com.lolaspeak.lolaspeak.networking.model.firstlaunch.LexicalTestItemType

class LexicalTestPageAdapter(
    val onResultReceived: (Int, Boolean) -> Unit,
) : ListAdapter<LexicalTestItem, RecyclerView.ViewHolder>(ItemDiffCallBack()) {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): RecyclerView.ViewHolder {
        val inflater = LayoutInflater.from(parent.context)
        return when (viewType) {
            ITEM_TYPE_SINGLE_CHOICE -> SingleChoiceItemViewHolder(
                LexicalTestSingleChoicePageBinding.inflate(inflater, parent, false),
            )
            ITEM_TYPE_COMBINE -> CombineItemViewHolder(
                LexicalTestCombinePageBinding.inflate(inflater, parent, false),
            )
            else -> NegativePositiveItemViewHolder(
                LexicalTestNegativePositivePageBinding.inflate(inflater, parent, false),
            )
        }
    }

    override fun getItemViewType(position: Int): Int {
        return when (getItem(position).type) {
            LexicalTestItemType.LEX_WORD_BY_IMAGE,
            LexicalTestItemType.LEX_COMBINE_WORDS_BY_IMAGES,
            LexicalTestItemType.LEX_WORD_BY_IMAGE_TEXT,
            -> ITEM_TYPE_SINGLE_CHOICE
            LexicalTestItemType.LEX_COMBINE_IMAGES_BY_WORD -> ITEM_TYPE_COMBINE
            LexicalTestItemType.LEX_POS_NEG -> ITEM_TYPE_NEGATIVE_POSITIVE
        }
    }

    override fun onBindViewHolder(holder: RecyclerView.ViewHolder, position: Int) {
        val item = getItem(position)
        when (holder) {
            is SingleChoiceItemViewHolder -> holder.bind(item)
            is CombineItemViewHolder -> holder.bind(item)
            is NegativePositiveItemViewHolder -> holder.bind(item)
        }
    }

    private inner class SingleChoiceItemViewHolder(
        private val binding: LexicalTestSingleChoicePageBinding,
    ) : RecyclerView.ViewHolder(binding.root) {

        private var isAnswered = false
        private var optionAdapter: LanguageTestOptionAdapter? = null

        fun bind(item: LexicalTestItem) {
            isAnswered = false
            val context = binding.root.context ?: return
            binding.taskText.text = item.title

            when (item.type) {
                LexicalTestItemType.LEX_WORD_BY_IMAGE -> {
                    binding.wordByImagesContainer.visibility = View.GONE
                    binding.singleLargeImage.visibility = View.VISIBLE
                    DownloadImageTask(binding.singleLargeImage).execute(item.image, null)
                    binding.singleSmallImage.visibility = View.GONE
                    binding.singleText.visibility = View.GONE
                }
                LexicalTestItemType.LEX_COMBINE_WORDS_BY_IMAGES -> {
                    binding.wordByImagesContainer.visibility = View.VISIBLE
                    DownloadImageTask(binding.wordByImagesFirstImage).execute(item.images?.getOrNull(0), null)
                    DownloadImageTask(binding.wordByImagesSecondImage).execute(item.images?.getOrNull(1), null)
                    binding.singleLargeImage.visibility = View.GONE
                    binding.singleSmallImage.visibility = View.GONE
                    binding.singleText.visibility = View.GONE
                }
                LexicalTestItemType.LEX_WORD_BY_IMAGE_TEXT -> {
                    binding.wordByImagesContainer.visibility = View.GONE
                    binding.singleLargeImage.visibility = View.GONE
                    binding.singleSmallImage.visibility = View.VISIBLE
                    DownloadImageTask(binding.singleSmallImage).execute(item.image, null)
                    binding.singleText.visibility = View.VISIBLE
                    binding.singleText.text = item.word
                }
                else -> return
            }

            binding.optionsRecycler.layoutManager = LinearLayoutManager(context)
            optionAdapter = LanguageTestOptionAdapter { option ->
                onOptionSelected(item, option)
            }
            binding.optionsRecycler.adapter = optionAdapter
            optionAdapter?.submitList(getOptions(item, null))
        }

        private fun onOptionSelected(item: LexicalTestItem, option: LanguageTestOption) {
            if (isAnswered) return
            isAnswered = true
            optionAdapter?.submitList(getOptions(item, option))
            onResultReceived(item.id, option.isCorrect ?: false)
        }

        private fun getOptions(
            item: LexicalTestItem,
            selectedOption: LanguageTestOption?,
        ): List<LanguageTestOption>? {
            val options = item.options ?: return null
            return options.map { option ->
                val optionType = when (item.type) {
                    LexicalTestItemType.LEX_WORD_BY_IMAGE -> LanguageTestOptionType.TALL_TEXT_BUTTON
                    LexicalTestItemType.LEX_COMBINE_WORDS_BY_IMAGES,
                    LexicalTestItemType.LEX_WORD_BY_IMAGE_TEXT,
                    -> LanguageTestOptionType.NARROW_TEXT_BUTTON
                    else -> return emptyList()
                }
                LanguageTestOption(
                    option,
                    optionType,
                    option.id.toString() == selectedOption?.id,
                )
            }
        }
    }

    private inner class CombineItemViewHolder(
        private val binding: LexicalTestCombinePageBinding,
    ) : RecyclerView.ViewHolder(binding.root) {

        private var optionAdapter: LanguageTestOptionAdapter? = null
        private var firstSelectedOption: LanguageTestOption? = null
        private var secondSelectedOption: LanguageTestOption? = null

        init {
            binding.firstImageBg.background =
                BackgroundFactory.listItemNormal(itemView.context, 16f, 1f)
            binding.secondImageBg.background =
                BackgroundFactory.listItemNormal(itemView.context, 16f, 1f)
        }

        fun bind(item: LexicalTestItem) {
            firstSelectedOption = null
            secondSelectedOption = null
            val context = binding.root.context ?: return

            binding.taskText.text = item.title
            binding.singleText.text = item.word
            binding.firstImageClose.visibility = View.GONE
            binding.firstImage.setImageResource(R.drawable.ic_question_64)
            binding.firstImage.setOnClickListener { view ->
                if (firstSelectedOption == null || secondSelectedOption != null) return@setOnClickListener
                view.performHapticFeedback()
                firstSelectedOption = null
                binding.firstImageClose.visibility = View.GONE
                binding.firstImage.setImageResource(R.drawable.ic_question_64)
                optionAdapter?.submitList(getOptions(item, null, null))
            }
            binding.secondImageClose.visibility = View.GONE
            binding.secondImage.setImageResource(R.drawable.ic_question_64)

            binding.optionsRecycler.layoutManager = GridLayoutManager(context, 2)
            optionAdapter = LanguageTestOptionAdapter { option ->
                onOptionSelected(item, option)
            }
            binding.optionsRecycler.adapter = optionAdapter
            optionAdapter?.submitList(getOptions(item, null, null))
        }

        private fun onOptionSelected(item: LexicalTestItem, option: LanguageTestOption) {
            if (firstSelectedOption == null) {
                itemView.performHapticFeedback()
                firstSelectedOption = option
                binding.firstImageClose.visibility = View.VISIBLE
                DownloadImageTask(binding.firstImage).execute(option.image, null)
            } else if (secondSelectedOption == null && option.id != firstSelectedOption?.id) {
                secondSelectedOption = option
                binding.secondImageClose.visibility = View.VISIBLE
                DownloadImageTask(binding.secondImage).execute(option.image, null)
                val isCorrect = firstSelectedOption?.correctPosition == 0 &&
                    secondSelectedOption?.correctPosition == 1
                onResultReceived(item.id, isCorrect)
            }
            optionAdapter?.submitList(getOptions(item, firstSelectedOption, secondSelectedOption))
        }

        private fun getOptions(
            item: LexicalTestItem,
            firstSelected: LanguageTestOption?,
            secondSelected: LanguageTestOption?,
        ): List<LanguageTestOption>? {
            val options = item.options ?: return null
            return options.map { option ->
                val selected = option.id.toString() == firstSelected?.id ||
                    option.id.toString() == secondSelected?.id
                LanguageTestOption(
                    option,
                    LanguageTestOptionType.IMAGE_BUTTON,
                    selected,
                )
            }
        }
    }

    private inner class NegativePositiveItemViewHolder(
        private val binding: LexicalTestNegativePositivePageBinding,
    ) : RecyclerView.ViewHolder(binding.root) {

        private var isAnswered = false

        fun bind(item: LexicalTestItem) {
            isAnswered = false
            val context = binding.root.context ?: return

            binding.taskText.text = item.title
            binding.singleText.text = item.word
            val secondaryBorder = AppCompatResources.getDrawable(context, R.drawable.secondary_button_border)
            val normalBorder = AppCompatResources.getDrawable(context, R.drawable.text_input_border_normal)
            binding.positiveBorderView.setBorderDrawable(secondaryBorder)
            binding.positiveBackgroundImage.alpha = 1f
            binding.negativeBorderView.setBorderDrawable(secondaryBorder)
            binding.negativeBackgroundImage.alpha = 1f

            binding.positiveButton.setOnClickListener {
                if (isAnswered) return@setOnClickListener
                isAnswered = true
                binding.positiveBorderView.setBorderDrawable(normalBorder)
                binding.positiveBackgroundImage.alpha = 0.5f
                onResultReceived(item.id, item.isPositive == true)
            }
            binding.negativeButton.setOnClickListener {
                if (isAnswered) return@setOnClickListener
                isAnswered = true
                binding.negativeBorderView.setBorderDrawable(normalBorder)
                binding.negativeBackgroundImage.alpha = 0.5f
                onResultReceived(item.id, item.isPositive == false)
            }
        }
    }

    private class ItemDiffCallBack : DiffUtil.ItemCallback<LexicalTestItem>() {
        override fun areItemsTheSame(oldItem: LexicalTestItem, newItem: LexicalTestItem): Boolean {
            return oldItem.id == newItem.id
        }

        override fun areContentsTheSame(oldItem: LexicalTestItem, newItem: LexicalTestItem): Boolean {
            return oldItem == newItem
        }
    }

    private companion object {
        private const val ITEM_TYPE_SINGLE_CHOICE = 0
        private const val ITEM_TYPE_COMBINE = 1
        private const val ITEM_TYPE_NEGATIVE_POSITIVE = 2
    }
}
