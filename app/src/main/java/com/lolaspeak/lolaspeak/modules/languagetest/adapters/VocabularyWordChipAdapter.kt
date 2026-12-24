package com.lolaspeak.lolaspeak.modules.languagetest.adapters

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.lolaspeak.lolaspeak.R
import com.lolaspeak.lolaspeak.databinding.VocabularyTestWordChipBinding
import com.lolaspeak.lolaspeak.extensions.performHapticFeedback
import com.lolaspeak.lolaspeak.modules.firstlaunch.model.FirstLaunchListItem
import com.lolaspeak.lolaspeak.modules.languagetest.views.TestPillDrawable

/**
 * Word chips of the vocabulary test, as on ai.lolaspeak.com: a black glass pill with an empty circle,
 * and a green glass pill with a lime check once the word is selected ("I know it").
 */
class VocabularyWordChipAdapter(
    private val onItemSelected: (FirstLaunchListItem) -> Unit,
) : ListAdapter<FirstLaunchListItem, VocabularyWordChipAdapter.ChipViewHolder>(DiffCallback()) {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ChipViewHolder =
        ChipViewHolder(VocabularyTestWordChipBinding.inflate(LayoutInflater.from(parent.context), parent, false))

    override fun onBindViewHolder(holder: ChipViewHolder, position: Int) = holder.bind(getItem(position))

    inner class ChipViewHolder(
        private val binding: VocabularyTestWordChipBinding,
    ) : RecyclerView.ViewHolder(binding.root) {

        private val normalBackground = TestPillDrawable(itemView.context, selected = false, cornerRadiusDp = 24f)
        private val selectedBackground = TestPillDrawable(itemView.context, selected = true, cornerRadiusDp = 24f)

        fun bind(item: FirstLaunchListItem) {
            binding.contentText.text = if (item.labelResource != 0) itemView.context.getString(item.labelResource) else item.label
            binding.root.background = if (item.selected) selectedBackground else normalBackground
            binding.itemStateIcon.setImageResource(if (item.selected) R.drawable.test_check_lime else R.drawable.test_check_empty)
            binding.root.isSelected = item.selected
            binding.root.setOnClickListener {
                it.performHapticFeedback()
                onItemSelected(item)
            }
        }
    }

    private class DiffCallback : DiffUtil.ItemCallback<FirstLaunchListItem>() {
        override fun areItemsTheSame(oldItem: FirstLaunchListItem, newItem: FirstLaunchListItem) =
            oldItem.id == newItem.id && oldItem.value == newItem.value

        override fun areContentsTheSame(oldItem: FirstLaunchListItem, newItem: FirstLaunchListItem) = oldItem == newItem
    }
}
