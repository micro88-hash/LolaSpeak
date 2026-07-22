package com.lolaspeak.lolaspeak.modules.freespeaking.adapters

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.lolaspeak.lolaspeak.R
import com.lolaspeak.lolaspeak.databinding.FreeSpeakingSelectedTopicItemBinding
import com.lolaspeak.lolaspeak.helpers.BackgroundFactory
import com.lolaspeak.lolaspeak.modules.freespeaking.model.FreeSpeakingSelectedTopicItem
import com.lolaspeak.lolaspeak.networking.DownloadImageTask

class FreeSpeakingSelectedTopicItemAdapter(
    private val onClick: (Int) -> Unit
) : ListAdapter<FreeSpeakingSelectedTopicItem, RecyclerView.ViewHolder>(
    FreeSpeakingTopicDiffCallBack()
) {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): RecyclerView.ViewHolder {
        return FreeSpeakingSelectedTopicViewHolder(
            FreeSpeakingSelectedTopicItemBinding.inflate(
                LayoutInflater.from(parent.context),
                parent,
                false
            )
        )
    }

    override fun onBindViewHolder(holder: RecyclerView.ViewHolder, position: Int) {
        (holder as FreeSpeakingSelectedTopicViewHolder).bind(getItem(position))
    }

    private inner class FreeSpeakingSelectedTopicViewHolder(
        private val binding: FreeSpeakingSelectedTopicItemBinding
    ) : RecyclerView.ViewHolder(binding.root) {

        init {
            if (itemView.context != null) {
                itemView.background = BackgroundFactory.secondaryButton(itemView.context)
            }
        }

        fun bind(item: FreeSpeakingSelectedTopicItem) {
            itemView.setOnClickListener { onClick(bindingAdapterPosition) }
            DownloadImageTask(binding.freeSpeakingTopicImage).execute(item.image, null)
            DownloadImageTask(binding.freeSpeakingCategoryImage).execute(
                item.categorySmallImage,
                null
            )
            binding.freeSpeakingTopicDescription.text = item.description
            binding.freeSpeakingCategoryName.text = item.categoryName
            if (item.available) {
                binding.lockIcon.visibility = View.GONE
                binding.freeSpeakingGoalsProgress.visibility = View.VISIBLE
                binding.freeSpeakingGoalsStar.visibility = View.VISIBLE
                binding.freeSpeakingGoalsProgress.setDashCount(item.goalsCount)
                binding.freeSpeakingGoalsProgress.setProgress(item.goalsPassed)
                binding.freeSpeakingGoalsStar.setImageResource(
                    if (item.goalsPassed > 0) {
                        R.drawable.ic_star_24_yellow
                    } else {
                        R.drawable.ic_star_24_label02
                    }
                )
            } else {
                binding.lockIcon.visibility = View.VISIBLE
                binding.freeSpeakingGoalsProgress.visibility = View.GONE
                binding.freeSpeakingGoalsStar.visibility = View.GONE
            }
        }
    }

    private class FreeSpeakingTopicDiffCallBack :
        DiffUtil.ItemCallback<FreeSpeakingSelectedTopicItem>() {
        override fun areItemsTheSame(
            oldItem: FreeSpeakingSelectedTopicItem,
            newItem: FreeSpeakingSelectedTopicItem
        ): Boolean = oldItem.id == newItem.id

        override fun areContentsTheSame(
            oldItem: FreeSpeakingSelectedTopicItem,
            newItem: FreeSpeakingSelectedTopicItem
        ): Boolean = oldItem == newItem
    }
}
