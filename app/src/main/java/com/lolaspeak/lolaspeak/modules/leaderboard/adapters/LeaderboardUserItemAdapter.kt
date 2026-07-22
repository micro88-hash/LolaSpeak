package com.lolaspeak.lolaspeak.modules.leaderboard.adapters

import android.graphics.Color
import android.graphics.drawable.GradientDrawable
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.core.content.ContextCompat
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.lolaspeak.lolaspeak.R
import com.lolaspeak.lolaspeak.databinding.LeaderboardUserItemBinding
import com.lolaspeak.lolaspeak.databinding.LeaderboardZoneItemBinding
import com.lolaspeak.lolaspeak.helpers.UIHelper
import com.lolaspeak.lolaspeak.modules.leaderboard.model.LeaderboardUserItem
import com.lolaspeak.lolaspeak.modules.leaderboard.model.LeaderboardZone
import com.lolaspeak.lolaspeak.networking.DownloadImageTask

class LeaderboardUserItemAdapter :
    ListAdapter<LeaderboardUserItem, RecyclerView.ViewHolder>(ItemDiffCallBack()) {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): RecyclerView.ViewHolder {
        val inflater = LayoutInflater.from(parent.context)
        return if (viewType == ITEM_TYPE_ZONE) {
            LeaderboardLeagueZoneViewHolder(
                LeaderboardZoneItemBinding.inflate(inflater, parent, false)
            )
        } else {
            LeaderboardLeagueUserViewHolder(
                LeaderboardUserItemBinding.inflate(inflater, parent, false)
            )
        }
    }

    override fun getItemViewType(position: Int): Int {
        return if (currentList[position].isZoneItem) ITEM_TYPE_ZONE else ITEM_TYPE_USER
    }

    override fun onBindViewHolder(holder: RecyclerView.ViewHolder, position: Int) {
        val item = getItem(position)
        when (holder) {
            is LeaderboardLeagueZoneViewHolder -> holder.bind(item)
            is LeaderboardLeagueUserViewHolder -> holder.bind(item)
        }
    }

    private inner class LeaderboardLeagueZoneViewHolder(
        private val binding: LeaderboardZoneItemBinding
    ) : RecyclerView.ViewHolder(binding.root) {

        fun bind(item: LeaderboardUserItem) {
            val context = itemView.context ?: return
            val margin = UIHelper.dip2px(context, 20f)
            binding.gradientBackgroundView.background = getGradientBackground(item)

            when (item.zone) {
                LeaderboardZone.PROMOTION -> {
                    binding.zoneNameView.visibility = View.VISIBLE
                    binding.zoneNameView.setText(R.string.screen_leaderboard_promotion_zone)
                    binding.zoneNameView.setCompoundDrawablesRelativeWithIntrinsicBounds(
                        R.drawable.ic_green_dot_8,
                        0,
                        0,
                        0
                    )
                    binding.gradientBackgroundView.visibility = View.VISIBLE
                    val layoutParams =
                        binding.gradientBackgroundView.layoutParams as ViewGroup.MarginLayoutParams
                    layoutParams.topMargin = 0
                    layoutParams.bottomMargin = margin
                    binding.gradientBackgroundView.layoutParams = layoutParams
                }
                LeaderboardZone.DEMOTION -> {
                    binding.zoneNameView.visibility = View.VISIBLE
                    binding.zoneNameView.setText(R.string.screen_leaderboard_demotion_zone)
                    binding.zoneNameView.setCompoundDrawablesRelativeWithIntrinsicBounds(
                        R.drawable.ic_red_dot_8,
                        0,
                        0,
                        0
                    )
                    binding.gradientBackgroundView.visibility = View.VISIBLE
                    val layoutParams =
                        binding.gradientBackgroundView.layoutParams as ViewGroup.MarginLayoutParams
                    layoutParams.topMargin = margin
                    layoutParams.bottomMargin = 0
                    binding.gradientBackgroundView.layoutParams = layoutParams
                }
                LeaderboardZone.MIDDLE -> {
                    binding.zoneNameView.visibility = View.GONE
                    binding.gradientBackgroundView.visibility = View.GONE
                }
            }
        }
    }

    private inner class LeaderboardLeagueUserViewHolder(
        private val binding: LeaderboardUserItemBinding
    ) : RecyclerView.ViewHolder(binding.root) {

        fun bind(item: LeaderboardUserItem) {
            val context = itemView.context ?: return
            binding.gradientBackgroundView.background = getGradientBackground(item)

            if (item.avatar.isNotEmpty()) {
                DownloadImageTask(binding.avatarView).execute(item.avatar, null)
            } else {
                binding.avatarView.setImageResource(R.color.semitransparent_black)
            }

            binding.placeTextView.text = item.position.toString()
            binding.xpTextView.text =
                context.resources.getString(R.string.screen_leaderboard_xp, item.xp)

            val position = item.position
            if (position in 1..<4) {
                binding.placeIcon.visibility = View.VISIBLE
                when (item.position) {
                    1 -> {
                        binding.placeIcon.setBackgroundResource(R.drawable.ic_leaderboard_1_place_32)
                        binding.itemBackgroundImage.setImageResource(R.drawable.bg_leaderboard_1_place)
                    }
                    2 -> {
                        binding.placeIcon.setBackgroundResource(R.drawable.ic_leaderboard_2_place_32)
                        binding.itemBackgroundImage.setImageResource(R.drawable.bg_leaderboard_2_place)
                    }
                    3 -> {
                        binding.placeIcon.setBackgroundResource(R.drawable.ic_leaderboard_3_place_32)
                        binding.itemBackgroundImage.setImageResource(R.drawable.bg_leaderboard_3_place)
                    }
                }
                binding.placeTextView.setTextColor(
                    ContextCompat.getColor(context, R.color.text_label01)
                )
            } else {
                binding.placeIcon.visibility = View.GONE
                binding.itemBackgroundImage.setImageResource(R.drawable.bg_leaderboard_item)
                when (item.zone) {
                    LeaderboardZone.PROMOTION -> {
                        binding.placeTextView.setTextColor(
                            ContextCompat.getColor(context, R.color.warnings_green)
                        )
                    }
                    LeaderboardZone.MIDDLE -> {
                        binding.placeTextView.setTextColor(
                            ContextCompat.getColor(context, R.color.text_label01)
                        )
                    }
                    LeaderboardZone.DEMOTION -> {
                        binding.placeTextView.setTextColor(
                            ContextCompat.getColor(context, R.color.warnings_red)
                        )
                    }
                }
            }

            if (item.me) {
                binding.nameTextView.text =
                    context.resources.getString(R.string.screen_leaderboard_you, item.name)
                binding.nameTextView.setTextColor(
                    ContextCompat.getColor(context, R.color.text_label07)
                )
                val meBackground = when (item.zone) {
                    LeaderboardZone.PROMOTION -> R.drawable.bg_leaderboard_me_promotion
                    LeaderboardZone.MIDDLE -> R.drawable.bg_leaderboard_me_middle
                    LeaderboardZone.DEMOTION -> R.drawable.bg_leaderboard_me_demotion
                }
                binding.itemBackgroundImage.setImageResource(meBackground)
            } else {
                binding.nameTextView.text = item.name
                binding.nameTextView.setTextColor(
                    ContextCompat.getColor(context, R.color.m_white_08)
                )
            }
        }
    }

    private class ItemDiffCallBack : DiffUtil.ItemCallback<LeaderboardUserItem>() {
        override fun areItemsTheSame(
            oldItem: LeaderboardUserItem,
            newItem: LeaderboardUserItem
        ): Boolean {
            return oldItem.id == newItem.id
        }

        override fun areContentsTheSame(
            oldItem: LeaderboardUserItem,
            newItem: LeaderboardUserItem
        ): Boolean {
            return oldItem == newItem
        }
    }

    companion object {
        private const val ITEM_TYPE_USER = 0
        private const val ITEM_TYPE_ZONE = 1

        private val promotionStartColor = Color.argb(0, 97, 153, 107)
        private val promotionEndColor = Color.argb(40, 97, 153, 107)
        private val demotionStartColor = Color.argb(40, 255, 47, 47)
        private val demotionEndColor = Color.argb(0, 255, 47, 47)

        private fun interpolateColor(startColor: Int, endColor: Int, fraction: Float): Int {
            val startRed = Color.red(startColor)
            val startGreen = Color.green(startColor)
            val startBlue = Color.blue(startColor)
            val startAlpha = Color.alpha(startColor)
            val endRed = Color.red(endColor)
            val endGreen = Color.green(endColor)
            val endBlue = Color.blue(endColor)
            val endAlpha = Color.alpha(endColor)
            return Color.argb(
                (startAlpha + (endAlpha - startAlpha) * fraction).toInt(),
                (startRed + (endRed - startRed) * fraction).toInt(),
                (startGreen + (endGreen - startGreen) * fraction).toInt(),
                (startBlue + (endBlue - startBlue) * fraction).toInt()
            )
        }

        private fun getGradientBackground(item: LeaderboardUserItem): GradientDrawable? {
            val startColor: Int
            val endColor: Int
            when (item.zone) {
                LeaderboardZone.PROMOTION -> {
                    startColor = promotionStartColor
                    endColor = promotionEndColor
                }
                LeaderboardZone.DEMOTION -> {
                    startColor = demotionStartColor
                    endColor = demotionEndColor
                }
                LeaderboardZone.MIDDLE -> return null
            }
            val gradientDrawable = GradientDrawable(
                GradientDrawable.Orientation.TOP_BOTTOM,
                intArrayOf(
                    interpolateColor(startColor, endColor, item.topColorFraction),
                    interpolateColor(startColor, endColor, item.bottomColorFraction)
                )
            )
            gradientDrawable.cornerRadius = 0f
            gradientDrawable.setDither(true)
            return gradientDrawable
        }
    }
}
