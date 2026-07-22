package com.lolaspeak.lolaspeak.modules.englishlevel.adapters

import android.graphics.drawable.Drawable
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.lolaspeak.lolaspeak.R
import com.lolaspeak.lolaspeak.databinding.EnglishLevelItemBinding
import com.lolaspeak.lolaspeak.extensions.performHapticFeedback
import com.lolaspeak.lolaspeak.helpers.BackgroundFactory
import com.lolaspeak.lolaspeak.modules.englishlevel.model.EnglishLevelItem

class EnglishLevelItemAdapter(
    private val onItemSelected: (EnglishLevelItem) -> Unit
) : ListAdapter<EnglishLevelItem, EnglishLevelItemAdapter.ViewHolder>(ItemDiffCallBack()) {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val binding = EnglishLevelItemBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return ViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        holder.bind(getItem(position))
    }

    inner class ViewHolder(
        private val binding: EnglishLevelItemBinding
    ) : RecyclerView.ViewHolder(binding.root) {

        private val normalBackground: Drawable =
            BackgroundFactory.listItemNormal(itemView.context)
        private val selectedBackground: Drawable =
            BackgroundFactory.listItemSelected(itemView.context)

        fun bind(item: EnglishLevelItem) {
            itemView.setOnClickListener {
                itemView.performHapticFeedback()
                onItemSelected(item)
            }
            binding.itemIcon.setImageResource(item.englishLevel.imageResource)
            binding.itemTitleLabel.setText(item.englishLevel.titleResource)
            binding.itemSubtitleLabel.setText(item.englishLevel.subtitleResource)
            if (item.selected) {
                itemView.background = selectedBackground
            } else {
                itemView.background = normalBackground
            }
            if (item.selected) {
                binding.itemStateIcon.setImageResource(R.drawable.list_icon_selected_32)
            } else {
                binding.itemStateIcon.setImageResource(R.color.transparent)
            }
        }
    }

    private class ItemDiffCallBack : DiffUtil.ItemCallback<EnglishLevelItem>() {
        override fun areItemsTheSame(
            oldItem: EnglishLevelItem,
            newItem: EnglishLevelItem
        ): Boolean {
            return oldItem.englishLevel == newItem.englishLevel
        }

        override fun areContentsTheSame(
            oldItem: EnglishLevelItem,
            newItem: EnglishLevelItem
        ): Boolean {
            return oldItem == newItem
        }
    }
}
