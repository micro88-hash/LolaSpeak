package com.lolaspeak.lolaspeak.modules.journey.adapters

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.lolaspeak.lolaspeak.R
import com.lolaspeak.lolaspeak.databinding.JourneyNextSectionItemBinding
import com.lolaspeak.lolaspeak.extensions.grayScale
import com.lolaspeak.lolaspeak.modules.journey.model.JourneyNextSectionItem
import com.lolaspeak.lolaspeak.modules.journey.model.JourneySectionResourcesHelper
import com.lolaspeak.lolaspeak.networking.DownloadImageTask

class JourneyNextSectionAdapter(
    private val onItemClicked: (JourneyNextSectionItem) -> Unit,
    private val onViewAllClicked: () -> Unit,
) : ListAdapter<JourneyNextSectionItem, RecyclerView.ViewHolder>(ItemDiffCallBack()) {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): RecyclerView.ViewHolder {
        val binding = JourneyNextSectionItemBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false,
        )
        return ViewHolder(binding)
    }

    override fun onBindViewHolder(holder: RecyclerView.ViewHolder, position: Int) {
        (holder as ViewHolder).bind(getItem(position))
    }

    private inner class ViewHolder(
        private val binding: JourneyNextSectionItemBinding,
    ) : RecyclerView.ViewHolder(binding.root) {

        fun bind(item: JourneyNextSectionItem) {
            binding.sectionDataContainer.setOnClickListener { onItemClicked(item) }
            binding.viewAllButton.setOnClickListener { onViewAllClicked() }

            DownloadImageTask(binding.sectionImageView).execute(item.image, null)
            binding.sectionNameView.text = item.name
            binding.lessonsCountView.text = itemView.resources.getQuantityString(
                R.plurals.common_plural_lessons,
                item.totalLessons,
                item.totalLessons,
            )
            binding.sectionDescriptionView.text = item.description
            binding.viewAllButton.visibility =
                if (item.showViewAllButton) View.VISIBLE else View.GONE

            val context = itemView.context ?: return
            if (item.available) {
                binding.sectionDataContainer.setBackgroundResource(
                    JourneySectionResourcesHelper.getSectionBackgroundResource(item.position),
                )
                binding.sectionGlowView.setImageResource(
                    JourneySectionResourcesHelper.getSectionGlowResource(item.position),
                )
                binding.sectionImageView.grayScale(false)
                binding.sectionNameView.setTextColor(context.getColor(R.color.text_label01))
                binding.lessonsCountView.setTextColor(context.getColor(R.color.text_label01))
            } else {
                binding.sectionDataContainer.setBackgroundResource(R.drawable.bg_section_background_locked)
                binding.sectionGlowView.setImageResource(R.color.transparent)
                binding.sectionImageView.grayScale(true)
                binding.sectionNameView.setTextColor(context.getColor(R.color.text_label03))
                binding.lessonsCountView.setTextColor(context.getColor(R.color.text_label03))
            }
        }
    }

    private class ItemDiffCallBack : DiffUtil.ItemCallback<JourneyNextSectionItem>() {
        override fun areItemsTheSame(oldItem: JourneyNextSectionItem, newItem: JourneyNextSectionItem): Boolean {
            return oldItem.id == newItem.id
        }

        override fun areContentsTheSame(oldItem: JourneyNextSectionItem, newItem: JourneyNextSectionItem): Boolean {
            return oldItem == newItem
        }
    }
}
