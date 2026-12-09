package com.lolaspeak.lolaspeak.modules.achievementlist.adapters

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.constraintlayout.widget.ConstraintLayout
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.lolaspeak.lolaspeak.R
import com.lolaspeak.lolaspeak.databinding.AchievementListItemBinding
import com.lolaspeak.lolaspeak.databinding.AchievementSeeMoreItemBinding
import com.lolaspeak.lolaspeak.databinding.LoscarAwardsListItemBinding
import com.lolaspeak.lolaspeak.extensions.performHapticFeedback
import com.lolaspeak.lolaspeak.helpers.BackgroundFactory
import com.lolaspeak.lolaspeak.helpers.UIHelper
import com.lolaspeak.lolaspeak.modules.achievement.model.AchievementItem
import com.lolaspeak.lolaspeak.modules.achievement.model.AchievementKind
import com.lolaspeak.lolaspeak.modules.achievement.model.AchievementState
import com.lolaspeak.lolaspeak.networking.DownloadImageTask
import java.util.Locale
import kotlin.math.roundToInt

class AchievementListAdapter(
    private val onSeeMoreClicked: (AchievementKind) -> Unit = {},
    private val onItemClicked: (AchievementItem) -> Unit = {},
    private val centerItems: Boolean = false
) : ListAdapter<AchievementItem, RecyclerView.ViewHolder>(AchievementsDiffCallBack()) {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): RecyclerView.ViewHolder {
        val inflater = LayoutInflater.from(parent.context)
        return when (viewType) {
            TYPE_ITEM_LOSCAR_AWARD -> LoscarAwardsViewHolder(
                LoscarAwardsListItemBinding.inflate(inflater, parent, false)
            )
            TYPE_ITEM_ACHIEVEMENT -> AchievementViewHolder(
                AchievementListItemBinding.inflate(inflater, parent, false)
            )
            else -> SeeMoreItemViewHolder(
                AchievementSeeMoreItemBinding.inflate(inflater, parent, false)
            )
        }
    }

    override fun onBindViewHolder(holder: RecyclerView.ViewHolder, position: Int) {
        when (holder) {
            is LoscarAwardsViewHolder -> holder.bind(getItem(position))
            is AchievementViewHolder -> holder.bind(getItem(position))
            is SeeMoreItemViewHolder -> holder.bind(getItem(position))
        }
    }

    override fun getItemViewType(position: Int): Int {
        if (currentList[position].isSeeMoreItem) {
            return TYPE_ITEM_SEE_MORE
        }
        return if (currentList[position].kind == AchievementKind.LOSCAR_AWARDS) {
            TYPE_ITEM_LOSCAR_AWARD
        } else {
            TYPE_ITEM_ACHIEVEMENT
        }
    }

    val inProgressItemPosition: Int
        get() {
            val index = currentList.indexOfFirst { it.progress < 1f }
            return if (index != -1 && index != 0) {
                index - 1
            } else {
                0
            }
        }

    private inner class SeeMoreItemViewHolder(
        private val binding: AchievementSeeMoreItemBinding
    ) : RecyclerView.ViewHolder(binding.root) {

        fun bind(item: AchievementItem) {
            binding.borderView.setOnClickListener {
                onSeeMoreClicked(item.kind)
            }
            binding.seeMoreText.setOnClickListener {
                onSeeMoreClicked(item.kind)
            }

            val topMarginDp = if (item.kind == AchievementKind.LOSCAR_AWARDS) 52f else 14f
            val topParams = binding.borderView.layoutParams as ConstraintLayout.LayoutParams
            topParams.topMargin = UIHelper.dip2px(itemView.context, topMarginDp)
            binding.borderView.layoutParams = topParams

            val leftMarginDp = if (item.kind == AchievementKind.LOSCAR_AWARDS) 0f else 16f
            val leftParams = binding.borderView.layoutParams as ConstraintLayout.LayoutParams
            leftParams.leftMargin = UIHelper.dip2px(itemView.context, leftMarginDp)
            binding.borderView.layoutParams = leftParams
        }
    }

    private inner class LoscarAwardsViewHolder(
        private val binding: LoscarAwardsListItemBinding
    ) : RecyclerView.ViewHolder(binding.root) {

        init {
            if (centerItems) {
                binding.root.layoutParams.width = ViewGroup.LayoutParams.MATCH_PARENT
            }
        }

        fun bind(item: AchievementItem) {
            itemView.setOnClickListener {
                itemView.performHapticFeedback()
                onItemClicked(item)
            }
            binding.loscarProgress.setImageLevel((item.progress * 10000).roundToInt())
            DownloadImageTask(binding.courseLogo).execute(item.image)
        }
    }

    private inner class AchievementViewHolder(
        private val binding: AchievementListItemBinding
    ) : RecyclerView.ViewHolder(binding.root) {

        init {
            if (centerItems) {
                binding.root.layoutParams.width = ViewGroup.LayoutParams.MATCH_PARENT
            }
            if (itemView.context != null) {
                binding.progressBackgroundView.background =
                    BackgroundFactory.normalTextInput(itemView.context, 6f, 1f)
            }
        }

        fun bind(item: AchievementItem) {
            itemView.setOnClickListener {
                if (item.state == AchievementState.COMPLETED) {
                    itemView.performHapticFeedback()
                }
                onItemClicked(item)
            }

            DownloadImageTask(binding.achievementLogo).execute(item.image)

            if (item.kind == AchievementKind.UNSPEAKABLE) {
                binding.achievementUnit.text = itemView.resources
                    .getString(R.string.screen_words_progress_amount_learned)
                    .lowercase(Locale.ROOT)
            } else {
                val pluralRes = when (item.kind) {
                    AchievementKind.LORD_OF_TIME -> R.plurals.common_plural_minutes
                    AchievementKind.PRONUNCIATION_GURU -> R.plurals.common_plural_phrases
                    AchievementKind.SPEAKING_MASTER -> R.plurals.common_plural_words
                    AchievementKind.STREAKS_POWER -> R.plurals.common_plural_days
                    else -> 0
                }
                if (pluralRes != 0) {
                    val quantity = if (item.currentAmount == 0 || item.state == AchievementState.COMPLETED) {
                        item.totalAmount
                    } else {
                        100
                    }
                    binding.achievementUnit.text = itemView.resources
                        .getQuantityString(pluralRes, quantity, "")
                        .trim()
                }
            }

            val progress = when (item.state) {
                AchievementState.STARTED -> item.progress * 100f
                AchievementState.COMPLETED -> 100f
                AchievementState.LOCKED -> 0f
            }
            binding.achievementProgress.setProgress(progress)

            when (item.state) {
                AchievementState.STARTED -> {
                    if (item.currentAmount > 0) {
                        binding.slash.visibility = View.VISIBLE
                        binding.achievementCurrent.visibility = View.VISIBLE
                        binding.achievementCurrent.text = item.currentAmount.toString()
                        binding.achievementTotal.visibility = View.VISIBLE
                        binding.achievementTotal.text = item.totalAmount.toString()
                    } else {
                        binding.slash.visibility = View.GONE
                        binding.achievementCurrent.visibility = View.GONE
                        binding.achievementTotal.visibility = View.VISIBLE
                        binding.achievementTotal.text = item.totalAmount.toString()
                    }
                }
                AchievementState.COMPLETED -> {
                    binding.slash.visibility = View.GONE
                    binding.achievementTotal.visibility = View.GONE
                    binding.achievementCurrent.visibility = View.VISIBLE
                    binding.achievementCurrent.text = item.totalAmount.toString()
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

    companion object {
        private const val TYPE_ITEM_LOSCAR_AWARD = 0
        private const val TYPE_ITEM_ACHIEVEMENT = 1
        private const val TYPE_ITEM_SEE_MORE = 2
    }
}
