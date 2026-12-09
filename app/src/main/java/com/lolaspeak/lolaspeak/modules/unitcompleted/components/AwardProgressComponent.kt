package com.lolaspeak.lolaspeak.modules.unitcompleted.components

import android.content.Context
import android.text.SpannableString
import android.text.Spanned
import android.text.style.ForegroundColorSpan
import android.util.AttributeSet
import android.view.LayoutInflater
import android.view.ViewGroup
import android.widget.TextView
import androidx.constraintlayout.widget.ConstraintLayout
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.lolaspeak.lolaspeak.R
import com.lolaspeak.lolaspeak.components.RecyclerViewSpacerItemDecoration
import com.lolaspeak.lolaspeak.databinding.AwardProgressComponentBinding
import com.lolaspeak.lolaspeak.databinding.AwardProgressItemBinding
import com.lolaspeak.lolaspeak.extensions.isRtl
import com.lolaspeak.lolaspeak.helpers.UIHelper
import com.lolaspeak.lolaspeak.modules.achievement.model.AchievementItem
import com.lolaspeak.lolaspeak.modules.achievement.model.AchievementKind
import com.lolaspeak.lolaspeak.networking.DownloadImageTask
import java.util.Locale

class AwardProgressComponent @JvmOverloads constructor(
    context: Context,
    attrs: AttributeSet? = null,
    defStyleAttr: Int = 0
) : ConstraintLayout(context, attrs, defStyleAttr) {

    private val binding: AwardProgressComponentBinding =
        AwardProgressComponentBinding.inflate(LayoutInflater.from(context), this)

    init {
        setBackgroundResource(R.drawable.bg_award_progress_gradient)
        binding.awardProgressRecyclerView.layoutManager = LinearLayoutManager(context)
        binding.awardProgressRecyclerView.addItemDecoration(
            RecyclerViewSpacerItemDecoration(UIHelper.dip2px(context, 24f))
        )
    }

    fun setData(items: List<AchievementItem>) {
        val adapter = AwardProgressAdapter()
        adapter.submitList(items)
        binding.awardProgressRecyclerView.adapter = adapter
    }

    private class AwardProgressAdapter :
        ListAdapter<AchievementItem, AwardProgressAdapter.AwardProgressViewHolder>(AchievementsDiffCallBack()) {

        override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): AwardProgressViewHolder {
            val itemBinding = AwardProgressItemBinding.inflate(
                LayoutInflater.from(parent.context),
                parent,
                false
            )
            return AwardProgressViewHolder(itemBinding)
        }

        override fun onBindViewHolder(holder: AwardProgressViewHolder, position: Int) {
            holder.bind(getItem(position))
        }

        private inner class AwardProgressViewHolder(
            private val binding: AwardProgressItemBinding
        ) : RecyclerView.ViewHolder(binding.root) {

            fun bind(item: AchievementItem) {
                DownloadImageTask(binding.awardLogo).execute(item.image)
                binding.awardLevel.text = itemView.resources.getString(
                    R.string.achievements_level,
                    item.level
                )
                binding.awardProgress.setProgress(100 * item.progress)

                val titleRes = when (item.kind) {
                    AchievementKind.LOSCAR_AWARDS -> 0
                    AchievementKind.LORD_OF_TIME -> R.string.achievements_lord_of_time_title
                    AchievementKind.PRONUNCIATION_GURU -> R.string.achievements_pronunciation_guru_title
                    AchievementKind.SPEAKING_MASTER -> R.string.achievements_speaking_master_title
                    AchievementKind.STREAKS_POWER -> R.string.achievements_streak_power_title
                    AchievementKind.UNSPEAKABLE -> R.string.achievements_word_wizard_title
                }
                if (titleRes != 0) {
                    binding.awardKind.text = itemView.resources.getString(titleRes)
                }

                val amountStr = if (itemView.resources.isRtl) {
                    "${item.totalAmount}/${item.currentAmount}"
                } else {
                    "${item.currentAmount}/${item.totalAmount}"
                }

                val statsText = when (item.kind) {
                    AchievementKind.LOSCAR_AWARDS -> ""
                    AchievementKind.LORD_OF_TIME -> {
                        val quantity = itemView.resources.getQuantityString(
                            R.plurals.common_plural_minutes,
                            item.totalAmount,
                            amountStr
                        )
                        itemView.resources.getString(R.string.achievements_lord_of_time_result, quantity)
                    }
                    AchievementKind.PRONUNCIATION_GURU -> {
                        val quantity = itemView.resources.getQuantityString(
                            R.plurals.common_plural_phrases,
                            item.totalAmount,
                            amountStr
                        )
                        itemView.resources.getString(R.string.achievements_pronunciation_guru_result, quantity)
                    }
                    AchievementKind.SPEAKING_MASTER -> {
                        val quantity = itemView.resources.getQuantityString(
                            R.plurals.common_plural_unique_words,
                            item.totalAmount,
                            amountStr
                        )
                        itemView.resources.getString(R.string.achievements_speaking_master_result, quantity)
                    }
                    AchievementKind.STREAKS_POWER -> {
                        val quantity = itemView.resources.getQuantityString(
                            R.plurals.common_plural_days,
                            item.totalAmount,
                            amountStr
                        )
                        itemView.resources.getString(R.string.achievements_streak_power_result, quantity)
                    }
                    AchievementKind.UNSPEAKABLE -> {
                        val learned = itemView.resources.getString(R.string.screen_words_progress_amount_learned)
                            .lowercase(Locale.ROOT)
                        "$amountStr $learned"
                    }
                }

                val spannable = SpannableString(statsText)
                val startIndex = statsText.indexOf(amountStr)
                spannable.setSpan(
                    ForegroundColorSpan(-1),
                    startIndex,
                    startIndex + amountStr.length,
                    Spanned.SPAN_EXCLUSIVE_EXCLUSIVE
                )
                binding.awardStats.setText(spannable, TextView.BufferType.SPANNABLE)
            }
        }

        private class AchievementsDiffCallBack : DiffUtil.ItemCallback<AchievementItem>() {
            override fun areItemsTheSame(oldItem: AchievementItem, newItem: AchievementItem): Boolean {
                return oldItem.courseId == newItem.courseId
            }

            override fun areContentsTheSame(oldItem: AchievementItem, newItem: AchievementItem): Boolean {
                return oldItem == newItem
            }
        }
    }
}
