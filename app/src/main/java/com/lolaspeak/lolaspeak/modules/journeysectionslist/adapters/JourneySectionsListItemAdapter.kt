package com.lolaspeak.lolaspeak.modules.journeysectionslist.adapters

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.core.content.ContextCompat
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.lolaspeak.lolaspeak.R
import com.lolaspeak.lolaspeak.databinding.JourneySectionsListItemBinding
import com.lolaspeak.lolaspeak.extensions.grayScale
import com.lolaspeak.lolaspeak.modules.journey.model.JourneySectionResourcesHelper
import com.lolaspeak.lolaspeak.modules.journeysectionslist.model.JourneySectionsListItem
import com.lolaspeak.lolaspeak.networking.DownloadImageTask

class JourneySectionsListItemAdapter(
    private val onItemClicked: (item: JourneySectionsListItem) -> Unit
) : ListAdapter<JourneySectionsListItem, RecyclerView.ViewHolder>(WordsItemDiffCallBack()) {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): RecyclerView.ViewHolder {
        val binding = JourneySectionsListItemBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return JourneySectionsListItemViewHolder(binding)
    }

    override fun onBindViewHolder(holder: RecyclerView.ViewHolder, position: Int) {
        val item = getItem(position)
        (holder as JourneySectionsListItemViewHolder).bind(item)
    }

    private inner class JourneySectionsListItemViewHolder(
        private val binding: JourneySectionsListItemBinding
    ) : RecyclerView.ViewHolder(binding.root) {

        fun bind(item: JourneySectionsListItem) {
            binding.sectionDataContainer.setOnClickListener {
                onItemClicked(item)
            }

            val context = itemView.context ?: return

            DownloadImageTask(binding.sectionImageView).execute(item.image)

            binding.sectionListLineView.visibility =
                if (bindingAdapterPosition == 0) View.GONE else View.VISIBLE

            binding.sectionNameView.text = item.name

            binding.lessonsCountView.text = itemView.resources.getQuantityString(
                R.plurals.common_plural_lessons,
                item.totalLessons,
                item.totalLessons
            )

            binding.sectionDescriptionView.text = item.description

            if (item.state == JourneySectionsListItem.State.LOCKED) {
                binding.sectionListLineView.setImageResource(R.drawable.journey_unit_line_locked)
                binding.sectionDataContainer.setBackgroundResource(R.drawable.bg_section_background_locked)
                binding.sectionGlowView.setImageResource(R.color.transparent)
                binding.sectionImageView.grayScale(true)
                binding.sectionNameView.setTextColor(context.getColor(R.color.text_label03))
                binding.lessonsCountView.setTextColor(context.getColor(R.color.text_label03))
            } else {
                binding.sectionListLineView.setImageResource(
                    JourneySectionResourcesHelper.getTopLineResource(item.position)
                )
                binding.sectionDataContainer.setBackgroundResource(
                    JourneySectionResourcesHelper.getSectionBackgroundResource(item.position)
                )
                binding.sectionGlowView.setImageResource(
                    JourneySectionResourcesHelper.getSectionGlowResource(item.position)
                )
                binding.sectionImageView.grayScale(false)
                binding.sectionNameView.setTextColor(context.getColor(R.color.text_label01))
                binding.lessonsCountView.setTextColor(context.getColor(R.color.text_label01))
            }

            if (item.state == JourneySectionsListItem.State.COMPLETED) {
                binding.sectionCompletedView.visibility = View.VISIBLE
                binding.sectionCompletedView.backgroundTintList =
                    ContextCompat.getColorStateList(
                        context,
                        JourneySectionResourcesHelper.getColorResource(item.position)
                    )
            } else {
                binding.sectionCompletedView.visibility = View.GONE
            }

            if (item.state == JourneySectionsListItem.State.CURRENT) {
                binding.sectionProgressView.visibility = View.VISIBLE
                var progress =
                    (item.completedLessons.toFloat() / item.totalLessons.toFloat()) * 100f
                if (progress.isNaN()) {
                    progress = 0f
                }
                binding.sectionProgressView.setProgress(progress)
            } else {
                binding.sectionProgressView.visibility = View.GONE
            }
        }
    }

    private class WordsItemDiffCallBack : DiffUtil.ItemCallback<JourneySectionsListItem>() {
        override fun areItemsTheSame(
            oldItem: JourneySectionsListItem,
            newItem: JourneySectionsListItem
        ): Boolean {
            return oldItem.id == newItem.id
        }

        override fun areContentsTheSame(
            oldItem: JourneySectionsListItem,
            newItem: JourneySectionsListItem
        ): Boolean {
            return oldItem == newItem
        }
    }
}
