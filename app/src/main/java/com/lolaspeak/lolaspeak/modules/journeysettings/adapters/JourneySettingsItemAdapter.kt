package com.lolaspeak.lolaspeak.modules.journeysettings.adapters

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.lolaspeak.lolaspeak.R
import com.lolaspeak.lolaspeak.databinding.JourneySettingsListItemBinding
import com.lolaspeak.lolaspeak.modules.journey.model.JourneyItemType
import com.lolaspeak.lolaspeak.modules.journeysettings.model.JourneySettingsItem

class JourneySettingsItemAdapter(
    private val onItemChanged: (item: JourneySettingsItem, disabled: Boolean) -> Unit
) : ListAdapter<JourneySettingsItem, RecyclerView.ViewHolder>(ItemDiffCallBack()) {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): RecyclerView.ViewHolder {
        val binding = JourneySettingsListItemBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return JourneySettingsItemViewHolder(binding)
    }

    override fun onBindViewHolder(holder: RecyclerView.ViewHolder, position: Int) {
        val item = getItem(position)
        (holder as JourneySettingsItemViewHolder).bind(item)
    }

    private inner class JourneySettingsItemViewHolder(
        private val binding: JourneySettingsListItemBinding
    ) : RecyclerView.ViewHolder(binding.root) {

        fun bind(item: JourneySettingsItem) {
            binding.topLineView.visibility =
                if (bindingAdapterPosition == 0) View.VISIBLE else View.GONE
            binding.typeSwitch.setOnCheckedChangeListener { _, isChecked ->
                if (isChecked != !item.disabled) {
                    onItemChanged(item, !isChecked)
                }
            }
            binding.typeSwitch.isChecked = !item.disabled
            binding.typeTextView.setText(
                if (item.itemType == JourneyItemType.WORDS) {
                    R.string.content_kind_settings_words
                } else {
                    item.itemType.titleTextRes
                }
            )
            binding.typeTextView.setCompoundDrawablesRelativeWithIntrinsicBounds(
                item.itemType.icon24Res,
                0,
                0,
                0
            )
            itemView.context?.let { context ->
                binding.typeTextView.setTextColor(
                    context.getColor(item.itemType.titleColorRes)
                )
            }
        }
    }

    private class ItemDiffCallBack : DiffUtil.ItemCallback<JourneySettingsItem>() {
        override fun areItemsTheSame(
            oldItem: JourneySettingsItem,
            newItem: JourneySettingsItem
        ): Boolean {
            return oldItem.itemType == newItem.itemType
        }

        override fun areContentsTheSame(
            oldItem: JourneySettingsItem,
            newItem: JourneySettingsItem
        ): Boolean {
            return oldItem == newItem
        }
    }
}
