package com.lolaspeak.lolaspeak.modules.episodeinfo.adapters

import android.graphics.drawable.Drawable
import android.view.View
import androidx.core.content.ContextCompat
import androidx.recyclerview.widget.RecyclerView
import com.lolaspeak.lolaspeak.R
import com.lolaspeak.lolaspeak.databinding.EpisodeInfoRecyclerRowBinding
import com.lolaspeak.lolaspeak.extensions.isRtl
import com.lolaspeak.lolaspeak.helpers.BackgroundFactory
import com.lolaspeak.lolaspeak.helpers.StringRandomizer
import com.lolaspeak.lolaspeak.modules.episodeinfo.model.EpisodeInfoItem

class EpisodeInfoButtonViewHolder(
    private val binding: EpisodeInfoRecyclerRowBinding,
) : RecyclerView.ViewHolder(binding.root) {

    private var expanded = false
    private var expandable = false
    private var item: EpisodeInfoItem? = null
    private val normalBackground: Drawable
    private val activeBackground: Drawable

    init {
        val context = itemView.context
        normalBackground = BackgroundFactory.secondaryButton(context)
        activeBackground = BackgroundFactory.highlightedButton(context)
    }

    fun configure(item: EpisodeInfoItem) {
        this.item = item

        binding.progressPercentPreview.text = ""
        binding.progressPercent.text = ""
        binding.progress.progress = 0

        expandable = item.state != EpisodeInfoItem.ButtonState.DISABLED
        binding.icon.setImageResource(item.type.icon)
        binding.icon.setColorFilter(
            ContextCompat.getColor(binding.root.context, item.state.titleColor),
        )
        binding.titleLabel.text = binding.root.resources.getString(item.type.title)
        binding.titleLabel.setTextColor(
            ContextCompat.getColor(binding.root.context, item.state.titleColor),
        )
        binding.chevron.visibility = if (expandable) View.VISIBLE else View.GONE
        binding.container.setOnClickListener {
            if (expandable) {
                changeExpandState(!expanded)
            }
        }

        item.percent?.let { percent ->
            val percentText = if (binding.root.resources.isRtl) {
                "%$percent"
            } else {
                "$percent%"
            }
            binding.progressPercentPreview.text = percentText
            binding.progressPercent.text = percentText
            binding.progress.progress = percent
        }

        if (item.type == EpisodeInfoItem.ButtonType.TIPS &&
            item.state != EpisodeInfoItem.ButtonState.DISABLED &&
            (item.tipsCount ?: 0) > 0
        ) {
            binding.progressPercentPreview.text = if (binding.root.resources.isRtl) {
                "${item.tipsCount}/${item.tipsWithProgress}"
            } else {
                "${item.tipsWithProgress}/${item.tipsCount}"
            }
        }

        val percentValue = item.percent ?: 0
        binding.progressPercentPreview.setTextColor(
            binding.root.context.getColor(
                if (percentValue < 80 && item.type == EpisodeInfoItem.ButtonType.ACTION) {
                    R.color.warnings_red
                } else {
                    R.color.text_label07
                },
            ),
        )
        binding.progressPercent.setTextColor(
            binding.root.context.getColor(
                if (percentValue < 80 && item.type == EpisodeInfoItem.ButtonType.ACTION) {
                    R.color.warnings_red
                } else {
                    R.color.text_label01
                },
            ),
        )

        if (item.percent == null) {
            binding.descriptionActive.text =
                binding.root.resources.getString(item.type.defaultDescription)
            binding.descriptionCompleted.text = ""
        } else {
            binding.descriptionActive.text = ""
            binding.descriptionCompleted.text = when (item.type) {
                EpisodeInfoItem.ButtonType.PRONUNCIATION -> when {
                    percentValue < 30 -> StringRandomizer.getRandom(
                        binding.root.resources.getStringArray(
                            R.array.screen_pronunciation_score_text_level_1,
                        ),
                    )
                    percentValue < 70 -> StringRandomizer.getRandom(
                        binding.root.resources.getStringArray(
                            R.array.screen_pronunciation_score_text_level_2,
                        ),
                    )
                    else -> StringRandomizer.getRandom(
                        binding.root.resources.getStringArray(
                            R.array.screen_pronunciation_score_text_level_3,
                        ),
                    )
                }
                else -> when {
                    percentValue < 80 -> StringRandomizer.getRandom(
                        binding.root.resources.getStringArray(
                            if (item.type == EpisodeInfoItem.ButtonType.TRAINING) {
                                R.array.episode_info_practice_failure
                            } else {
                                R.array.episode_info_oscar_failure
                            },
                        ),
                    )
                    item.type == EpisodeInfoItem.ButtonType.TRAINING -> StringRandomizer.getRandom(
                        binding.root.resources.getStringArray(R.array.episode_info_practice_success),
                    )
                    else -> StringRandomizer.getRandom(
                        binding.root.resources.getStringArray(R.array.episode_info_oscar_success),
                    )
                }
            }
        }

        binding.status.setImageResource(item.state.icon)
        binding.topLine.visibility =
            if (item.type == EpisodeInfoItem.ButtonType.TRAINING) View.GONE else View.VISIBLE
        binding.bottomLine.visibility =
            if (item.type == EpisodeInfoItem.ButtonType.ACTION) View.GONE else View.VISIBLE

        binding.topLine.setBackgroundResource(
            when (item.state) {
                EpisodeInfoItem.ButtonState.COMPLETED -> when (item.prevItemState) {
                    EpisodeInfoItem.ButtonState.COMPLETED -> R.color.interface_int01
                    EpisodeInfoItem.ButtonState.ACTIVE,
                    EpisodeInfoItem.ButtonState.ENABLED,
                    -> R.color.dark_blue_border_solid
                    else -> R.color.semitransparent_blue_grey
                }
                EpisodeInfoItem.ButtonState.ACTIVE,
                EpisodeInfoItem.ButtonState.ENABLED,
                -> if (item.prevItemState == EpisodeInfoItem.ButtonState.DISABLED) {
                    R.color.semitransparent_blue_grey
                } else {
                    R.color.dark_blue_border_solid
                }
                else -> R.color.semitransparent_blue_grey
            },
        )

        binding.bottomLine.setBackgroundResource(
            when (item.state) {
                EpisodeInfoItem.ButtonState.COMPLETED -> when (item.nextItemState) {
                    EpisodeInfoItem.ButtonState.COMPLETED -> R.color.interface_int01
                    EpisodeInfoItem.ButtonState.ACTIVE,
                    EpisodeInfoItem.ButtonState.ENABLED,
                    -> R.color.dark_blue_border_solid
                    else -> R.color.semitransparent_blue_grey
                }
                EpisodeInfoItem.ButtonState.ACTIVE,
                EpisodeInfoItem.ButtonState.ENABLED,
                -> if (item.nextItemState == EpisodeInfoItem.ButtonState.DISABLED) {
                    R.color.semitransparent_blue_grey
                } else {
                    R.color.dark_blue_border_solid
                }
                else -> R.color.semitransparent_blue_grey
            },
        )

        binding.backgroundImage.setImageResource(item.type.backgroundImage)
        changeExpandState(item.state == EpisodeInfoItem.ButtonState.ACTIVE)

        when (item.state) {
            EpisodeInfoItem.ButtonState.DISABLED ->
                binding.container.setBackgroundResource(R.drawable.bg_episode_info_disabled)
            EpisodeInfoItem.ButtonState.ENABLED,
            EpisodeInfoItem.ButtonState.COMPLETED,
            -> binding.container.background = normalBackground
            EpisodeInfoItem.ButtonState.ACTIVE ->
                binding.container.background = activeBackground
        }

        binding.arrowIcon.setImageResource(item.state.arrowIcon)
        binding.root.id = if (item.type == EpisodeInfoItem.ButtonType.TIPS) 999 else 0
    }

    fun setOnClickListener(listener: () -> Unit) {
        binding.expandedInfo.setOnClickListener { listener() }
    }

    private fun changeExpandState(expand: Boolean) {
        if (!expandable && expand) {
            return
        }
        val currentItem = item ?: return

        expanded = expand
        binding.expandedInfo.visibility = if (expanded) View.VISIBLE else View.GONE
        binding.backgroundImage.visibility =
            if (expanded && currentItem.percent == null) View.VISIBLE else View.GONE
        binding.descriptionActive.visibility =
            if (expanded && currentItem.percent == null) View.VISIBLE else View.GONE
        binding.progressPercentPreview.visibility =
            if (!expanded && (currentItem.percent != null || currentItem.tipsCount != null)) {
                View.VISIBLE
            } else {
                View.GONE
            }
        binding.progressContainer.visibility =
            if (expanded && currentItem.percent != null) View.VISIBLE else View.GONE
        binding.chevron.rotation = if (expanded) 180f else 0f
    }
}
