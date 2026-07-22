package com.lolaspeak.lolaspeak.modules.freespeaking.adapters

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.core.content.ContextCompat
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.lolaspeak.lolaspeak.R
import com.lolaspeak.lolaspeak.databinding.FreeSpeakingProgramTopicItemBinding
import com.lolaspeak.lolaspeak.extensions.grayScale
import com.lolaspeak.lolaspeak.helpers.BackgroundFactory
import com.lolaspeak.lolaspeak.modules.freespeaking.model.FreeSpeakingProgramItem
import com.lolaspeak.lolaspeak.modules.freespeaking.model.FreeSpeakingProgramItemState
import com.lolaspeak.lolaspeak.networking.DownloadImageTask

class FreeSpeakingProgramItemAdapter(
    private val onItemSelected: (FreeSpeakingProgramItem) -> Unit
) : ListAdapter<FreeSpeakingProgramItem, RecyclerView.ViewHolder>(ItemDiffCallBack()) {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): RecyclerView.ViewHolder {
        return ViewHolder(
            FreeSpeakingProgramTopicItemBinding.inflate(
                LayoutInflater.from(parent.context),
                parent,
                false
            )
        )
    }

    override fun onBindViewHolder(holder: RecyclerView.ViewHolder, position: Int) {
        (holder as ViewHolder).bind(getItem(position))
    }

    private inner class ViewHolder(
        private val binding: FreeSpeakingProgramTopicItemBinding
    ) : RecyclerView.ViewHolder(binding.root) {

        private val normalBackground =
            BackgroundFactory.secondaryButton(itemView.context, 24f, 1f)
        private val currentBackground =
            BackgroundFactory.highlightedButton(itemView.context, 24f, 1f)

        fun bind(item: FreeSpeakingProgramItem) {
            val context = binding.root.context ?: return
            binding.clickableArea.setOnClickListener { onItemSelected(item) }
            DownloadImageTask(binding.topicImage).execute(item.image, null)
            binding.topicDescription.text = item.description
            binding.topicGoalsProgress.setDashCount(item.goalsCount)
            when (item.state) {
                FreeSpeakingProgramItemState.NORMAL -> {
                    binding.root.isEnabled = true
                    binding.root.background = normalBackground
                    binding.topicImage.grayScale(false)
                    binding.topicDescription.setTextColor(
                        ContextCompat.getColor(context, R.color.text_label01)
                    )
                    binding.arrowIcon.visibility = View.GONE
                    binding.topicGoalsProgress.visibility = View.VISIBLE
                    binding.topicGoalsProgress.setProgress(item.goalsPassed)
                    binding.topicGoalsProgress.alpha = 1f
                    binding.topicGoalsProgress.setBgGradientColorsRes(
                        R.color.text_label02,
                        R.color.text_label02
                    )
                    binding.topicGoalsStar.visibility = View.VISIBLE
                    binding.topicGoalsStar.alpha = 1f
                    binding.topicGoalsStar.backgroundTintList = null
                    binding.topicGoalsStar.setBackgroundResource(
                        if (item.goalsPassed > 0) {
                            R.drawable.ic_star_24_yellow
                        } else {
                            R.drawable.ic_star_24_label02
                        }
                    )
                    binding.lockIcon.visibility = View.GONE
                }
                FreeSpeakingProgramItemState.CURRENT -> {
                    binding.root.isEnabled = true
                    binding.root.background = currentBackground
                    binding.topicImage.grayScale(false)
                    binding.topicDescription.setTextColor(
                        ContextCompat.getColor(context, R.color.text_label01)
                    )
                    binding.arrowIcon.visibility = View.VISIBLE
                    binding.topicGoalsProgress.visibility = View.GONE
                    binding.topicGoalsStar.visibility = View.GONE
                    binding.lockIcon.visibility = View.GONE
                }
                FreeSpeakingProgramItemState.FUTURE -> {
                    binding.root.isEnabled = false
                    binding.root.background = normalBackground
                    binding.topicImage.grayScale(true)
                    binding.topicDescription.setTextColor(
                        ContextCompat.getColor(context, R.color.text_label04)
                    )
                    binding.arrowIcon.visibility = View.GONE
                    binding.topicGoalsProgress.visibility = View.VISIBLE
                    binding.topicGoalsProgress.setProgress(0)
                    binding.topicGoalsProgress.alpha = 0.1f
                    binding.topicGoalsProgress.setBgGradientColorsRes(
                        R.color.text_label01,
                        R.color.text_label01
                    )
                    binding.topicGoalsStar.visibility = View.VISIBLE
                    binding.topicGoalsStar.alpha = 0.1f
                    binding.topicGoalsStar.backgroundTintList =
                        ContextCompat.getColorStateList(context, R.color.text_label01)
                    binding.topicGoalsStar.setBackgroundResource(R.drawable.ic_star_24_label02)
                    binding.lockIcon.visibility = View.GONE
                }
                FreeSpeakingProgramItemState.LOCKED -> {
                    binding.root.isEnabled = true
                    binding.root.background = normalBackground
                    binding.topicImage.grayScale(true)
                    binding.topicDescription.setTextColor(
                        ContextCompat.getColor(context, R.color.text_label04)
                    )
                    binding.arrowIcon.visibility = View.GONE
                    binding.topicGoalsProgress.visibility = View.GONE
                    binding.topicGoalsStar.visibility = View.GONE
                    binding.lockIcon.visibility = View.VISIBLE
                }
            }
        }
    }

    private class ItemDiffCallBack : DiffUtil.ItemCallback<FreeSpeakingProgramItem>() {
        override fun areItemsTheSame(
            oldItem: FreeSpeakingProgramItem,
            newItem: FreeSpeakingProgramItem
        ): Boolean = oldItem.id == newItem.id

        override fun areContentsTheSame(
            oldItem: FreeSpeakingProgramItem,
            newItem: FreeSpeakingProgramItem
        ): Boolean = oldItem == newItem
    }
}
