package com.lolaspeak.lolaspeak.modules.freespeaking.adapters

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.appcompat.content.res.AppCompatResources
import androidx.core.content.ContextCompat
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.lolaspeak.lolaspeak.R
import com.lolaspeak.lolaspeak.databinding.FreeSpeakingProgramSectionItemBinding
import com.lolaspeak.lolaspeak.helpers.BackgroundFactory
import com.lolaspeak.lolaspeak.modules.freespeaking.model.FreeSpeakingProgramItem
import com.lolaspeak.lolaspeak.modules.freespeaking.model.FreeSpeakingProgramSection
import com.lolaspeak.lolaspeak.modules.journey.model.JourneySectionResourcesHelper

class FreeSpeakingProgramSectionAdapter(
    private val onSectionSelected: (Int) -> Unit,
    private val onItemSelected: (FreeSpeakingProgramSection, FreeSpeakingProgramItem) -> Unit
) : ListAdapter<FreeSpeakingProgramSection, RecyclerView.ViewHolder>(ItemDiffCallBack()) {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): RecyclerView.ViewHolder {
        return FreeSpeakingProgramSectionViewHolder(
            FreeSpeakingProgramSectionItemBinding.inflate(
                LayoutInflater.from(parent.context),
                parent,
                false
            )
        )
    }

    override fun onBindViewHolder(holder: RecyclerView.ViewHolder, position: Int) {
        (holder as FreeSpeakingProgramSectionViewHolder).bind(getItem(position))
    }

    private inner class FreeSpeakingProgramSectionViewHolder(
        private val binding: FreeSpeakingProgramSectionItemBinding
    ) : RecyclerView.ViewHolder(binding.root) {

        private val itemBackground =
            BackgroundFactory.secondaryButton(itemView.context, 24f, 2f)

        init {
            val context = itemView.context
            if (context != null) {
                binding.topicItemsRecyclerView.layoutManager = LinearLayoutManager(context)
            }
        }

        fun bind(item: FreeSpeakingProgramSection) {
            val context = itemView.context ?: return
            binding.sectionNameView.setOnClickListener {
                onSectionSelected(bindingAdapterPosition)
            }
            binding.sectionNameView.text = item.name
            val topicAdapter = FreeSpeakingProgramItemAdapter { programItem ->
                onItemSelected(item, programItem)
            }
            binding.topicItemsRecyclerView.adapter = topicAdapter
            binding.topicItemsRecyclerView.visibility =
                if (item.expanded) View.VISIBLE else View.GONE
            if (item.expanded) {
                topicAdapter.submitList(item.items)
            } else {
                topicAdapter.submitList(emptyList())
            }
            val sectionIndex = bindingAdapterPosition + 1
            if (item.available && !item.locked) {
                binding.root.isEnabled = true
                val borderDrawable = AppCompatResources.getDrawable(
                    context,
                    JourneySectionResourcesHelper.getSectionBackgroundResource(sectionIndex)
                )
                binding.sectionBorderView.visibility = View.VISIBLE
                binding.sectionBorderView.setBorderDrawable(borderDrawable)
                if (item.expanded) {
                    binding.root.background = null
                    binding.sectionGlowView.setImageResource(
                        JourneySectionResourcesHelper.getSectionGlowResource(sectionIndex)
                    )
                } else {
                    binding.root.background = itemBackground
                    binding.sectionGlowView.setImageResource(R.color.transparent)
                }
                if (item.completed) {
                    binding.sectionCompletedView.visibility = View.VISIBLE
                    binding.sectionCompletedView.backgroundTintList =
                        ContextCompat.getColorStateList(
                            context,
                            JourneySectionResourcesHelper.getColorResource(sectionIndex)
                        )
                } else {
                    binding.sectionCompletedView.visibility = View.GONE
                }
                binding.sectionNameView.setTextColor(
                    ContextCompat.getColor(context, R.color.text_label01)
                )
            } else {
                binding.root.isEnabled = false
                binding.root.background = itemBackground
                binding.sectionBorderView.visibility = View.GONE
                binding.sectionGlowView.setImageResource(R.color.transparent)
                binding.sectionCompletedView.visibility = View.GONE
                binding.sectionNameView.setTextColor(
                    ContextCompat.getColor(context, R.color.text_label03)
                )
            }
        }
    }

    private class ItemDiffCallBack : DiffUtil.ItemCallback<FreeSpeakingProgramSection>() {
        override fun areItemsTheSame(
            oldItem: FreeSpeakingProgramSection,
            newItem: FreeSpeakingProgramSection
        ): Boolean = oldItem.id == newItem.id

        override fun areContentsTheSame(
            oldItem: FreeSpeakingProgramSection,
            newItem: FreeSpeakingProgramSection
        ): Boolean = oldItem == newItem
    }
}
