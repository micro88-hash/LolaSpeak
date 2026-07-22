package com.lolaspeak.lolaspeak.modules.words.adapters

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.lolaspeak.lolaspeak.databinding.WordsAchievementsItemBinding
import com.lolaspeak.lolaspeak.extensions.performHapticFeedback
import com.lolaspeak.lolaspeak.helpers.BackgroundFactory
import com.lolaspeak.lolaspeak.modules.achievement.model.AchievementItem
import com.lolaspeak.lolaspeak.modules.achievement.model.AchievementState
import com.lolaspeak.lolaspeak.networking.DownloadImageTask
import kotlin.math.roundToInt

class WordsAchievementAdapter(
    private val onItemClicked: (AchievementItem) -> Unit = {}
) : ListAdapter<AchievementItem, RecyclerView.ViewHolder>(AchievementsDiffCallBack()) {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): RecyclerView.ViewHolder {
        val binding = WordsAchievementsItemBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return AchievementViewHolder(binding)
    }

    override fun onBindViewHolder(holder: RecyclerView.ViewHolder, position: Int) {
        (holder as AchievementViewHolder).bind(getItem(position))
    }

    val inProgressItemPosition: Int
        get() {
            val index = currentList.indexOfFirst { it.completedFraction < 1.0f }
            return when {
                index == -1 || index == 0 -> 0
                else -> index - 1
            }
        }

    private inner class AchievementViewHolder(
        private val binding: WordsAchievementsItemBinding
    ) : RecyclerView.ViewHolder(binding.root) {

        init {
            val context = itemView.context
            if (context != null) {
                binding.progressBackgroundView.background =
                    BackgroundFactory.normalTextInput(context, 5f, 1f)
            }
        }

        fun bind(item: AchievementItem) {
            itemView.setOnClickListener { view ->
                if (item.state == AchievementState.COMPLETED) {
                    view.performHapticFeedback()
                }
                onItemClicked(item)
            }

            DownloadImageTask(binding.achievementLogo).execute(item.image, null)
            binding.inProgressText.visibility = View.GONE
            binding.inProgressImage.visibility = View.GONE
            binding.completedImage.visibility = View.GONE
            binding.progressBackgroundView.visibility = View.GONE

            when (item.state) {
                AchievementState.COMPLETED -> {
                    binding.slash.visibility = View.GONE
                    binding.achievementTotal.visibility = View.GONE
                    binding.achievementCurrent.visibility = View.VISIBLE
                    binding.achievementCurrent.text = item.totalAmount.toString()
                }
                AchievementState.STARTED -> {
                    binding.slash.visibility = View.VISIBLE
                    binding.achievementCurrent.visibility = View.VISIBLE
                    binding.achievementCurrent.text = item.completedAmount.toString()
                    binding.achievementTotal.visibility = View.VISIBLE
                    binding.achievementTotal.text = item.totalAmount.toString()
                    binding.inProgressText.visibility = View.VISIBLE
                    binding.inProgressImage.visibility = View.VISIBLE
                    binding.completedImage.visibility = View.VISIBLE
                    binding.progressBackgroundView.visibility = View.VISIBLE
                    val completedLevel = (item.completedFraction * 10000).roundToInt()
                    binding.inProgressImage.setImageLevel(
                        (item.inProgressFraction * 10000).roundToInt() + completedLevel
                    )
                    binding.completedImage.setImageLevel(completedLevel)
                }
                AchievementState.LOCKED -> {
                    binding.slash.visibility = View.GONE
                    binding.achievementCurrent.visibility = View.GONE
                    binding.achievementTotal.visibility = View.VISIBLE
                    binding.achievementTotal.text = item.totalAmount.toString()
                }
            }
        }
    }

    private class AchievementsDiffCallBack : DiffUtil.ItemCallback<AchievementItem>() {
        override fun areItemsTheSame(oldItem: AchievementItem, newItem: AchievementItem): Boolean {
            return oldItem.courseId == newItem.courseId && oldItem.level == newItem.level
        }

        override fun areContentsTheSame(oldItem: AchievementItem, newItem: AchievementItem): Boolean {
            return oldItem == newItem
        }
    }
}
