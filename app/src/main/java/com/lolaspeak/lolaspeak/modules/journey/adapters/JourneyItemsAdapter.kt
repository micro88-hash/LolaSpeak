package com.lolaspeak.lolaspeak.modules.journey.adapters

import android.net.Uri
import android.view.LayoutInflater
import android.view.TextureView
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import androidx.core.net.toUri
import androidx.core.view.isGone
import androidx.core.view.isVisible
import androidx.core.view.updateLayoutParams
import androidx.media3.common.MediaItem
import androidx.media3.exoplayer.ExoPlayer
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.lolaspeak.lolaspeak.R
import com.lolaspeak.lolaspeak.databinding.JourneyLargeItemViewBinding
import com.lolaspeak.lolaspeak.databinding.JourneyNormalItemViewBinding
import com.lolaspeak.lolaspeak.databinding.JourneyUnitNewViewBinding
import com.lolaspeak.lolaspeak.databinding.JourneyUnitViewBinding
import com.lolaspeak.lolaspeak.extensions.startOfDay
import com.lolaspeak.lolaspeak.extensions.tomorrow
import com.lolaspeak.lolaspeak.helpers.BackgroundFactory
import com.lolaspeak.lolaspeak.helpers.CountDownTimerHelper
import com.lolaspeak.lolaspeak.helpers.UIHelper
import com.lolaspeak.lolaspeak.modules.journey.model.JourneyItem
import com.lolaspeak.lolaspeak.modules.journey.model.JourneyItemState
import com.lolaspeak.lolaspeak.modules.journey.model.JourneyItemTrailType
import com.lolaspeak.lolaspeak.modules.journey.model.JourneyItemType
import com.lolaspeak.lolaspeak.modules.journey.model.JourneySectionResourcesHelper
import com.lolaspeak.lolaspeak.networking.DownloadImageTask
import java.util.Date
import com.lolaspeak.lolaspeak.networking.OfflineMode

class JourneyItemsAdapter(
    private val player: ExoPlayer?,
    private val onItemClick: (JourneyItem) -> Unit,
    private val onFilterClick: () -> Unit
) : ListAdapter<JourneyItem, RecyclerView.ViewHolder>(JourneyItemDiffCallBack()) {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): RecyclerView.ViewHolder {
        val inflater = LayoutInflater.from(parent.context)
        return when (viewType) {
            TYPE_UNIT -> {
                val binding = JourneyUnitViewBinding.inflate(inflater, parent, false)
                JourneyUnitViewHolder(binding)
            }
            TYPE_UNIT_NEW -> {
                val binding = JourneyUnitNewViewBinding.inflate(inflater, parent, false)
                JourneyNewUnitViewHolder(binding)
            }
            TYPE_LARGE_ITEM -> {
                val binding = JourneyLargeItemViewBinding.inflate(inflater, parent, false)
                JourneyLargeItemViewHolder(binding)
            }
            else -> {
                val binding = JourneyNormalItemViewBinding.inflate(inflater, parent, false)
                JourneyNormalItemViewHolder(binding)
            }
        }
    }

    override fun getItemViewType(position: Int): Int {
        val journeyItem = currentList[position]
        if (journeyItem.type == JourneyItemType.UNIT) {
            return TYPE_UNIT
        }
        if (journeyItem.type == JourneyItemType.UNIT_NEW) {
            return TYPE_UNIT_NEW
        }
        if (journeyItem.state == JourneyItemState.CURRENT
            || journeyItem.state == JourneyItemState.LOCKED) {
            if (journeyItem.largePreviewVideo.isNotEmpty()
                && journeyItem.largePreviewImage.isNotEmpty()) {
                return TYPE_LARGE_ITEM
            }
            if (journeyItem.type == JourneyItemType.PHRASES
                || journeyItem.type == JourneyItemType.FREE_SPEAKING
                || journeyItem.type == JourneyItemType.WORDS
                || journeyItem.type == JourneyItemType.WORDS_IN_PROGRESS) {
                return TYPE_LARGE_ITEM
            }
        }
        return TYPE_NORMAL_ITEM
    }

    override fun onBindViewHolder(holder: RecyclerView.ViewHolder, position: Int) {
        val item = getItem(position)
        when (holder) {
            is JourneyUnitViewHolder -> holder.bind(item)
            is JourneyNewUnitViewHolder -> holder.bind(item)
            is JourneyNormalItemViewHolder -> holder.bind(item)
            is JourneyLargeItemViewHolder -> holder.bind(item)
        }
    }

    override fun onViewRecycled(holder: RecyclerView.ViewHolder) {
        super.onViewRecycled(holder)
        if (holder is JourneyLargeItemViewHolder) {
            holder.stopLockedContentTimer()
        }
    }

    private fun playCoverVideo(textureView: TextureView, uri: Uri) {
        stopCoverVideo()
        if (OfflineMode.isRemoteUrl(uri.toString())) return   // offline: a CDN video cannot be played
        player?.setVideoTextureView(textureView)
        player?.setMediaItem(MediaItem.fromUri(uri))
        player?.prepare()
        player?.play()
    }

    private fun stopCoverVideo() {
        player?.clearVideoSurface()
        player?.stop()
    }

    private inner class JourneyUnitViewHolder(
        private val binding: JourneyUnitViewBinding
    ) : RecyclerView.ViewHolder(binding.root) {

        fun bind(item: JourneyItem) {
            val context = itemView.context ?: return
            if (item.unitNumber == 1 && item.sectionNumber == 1) {
                binding.lineView.visibility = View.GONE
                binding.trailImageView.visibility = View.GONE
            } else {
                binding.lineView.visibility = View.VISIBLE
                binding.lineView.updateLayoutParams {
                    height = UIHelper.dip2px(
                        context,
                        if (item.trailType == JourneyItemTrailType.TO_RIGHT) 65f else 88f
                    )
                }
                binding.trailImageView.isVisible = (item.trailType == JourneyItemTrailType.TO_RIGHT)
            }
            binding.unitTextView.text = "Unit ${item.unitNumber}"
            binding.unitTextView.setTextColor(
                context.getColor(JourneySectionResourcesHelper.getColorResource(item.sectionNumber))
            )
            if (item.state == JourneyItemState.FUTURE) {
                binding.lineView.setImageResource(R.drawable.journey_unit_line_locked)
            } else {
                binding.lineView.setImageResource(R.drawable.journey_unit_line_available)
            }
        }
    }

    private inner class JourneyNewUnitViewHolder(
        private val binding: JourneyUnitNewViewBinding
    ) : RecyclerView.ViewHolder(binding.root) {

        fun bind(item: JourneyItem) {
            val context = itemView.context ?: return
            binding.topLineView.isGone = (item.unitNumber == 1)
            binding.unitNumberTextView.text = item.unitNumber.toString()
            binding.unitNameTextView.text = item.unitName
            if (item.state == JourneyItemState.FUTURE) {
                binding.trailImageView.setImageResource(R.drawable.journey_item_line_locked)
                binding.topLineView.setImageResource(R.drawable.journey_item_line_locked)
                binding.bottomLineView.setImageResource(R.drawable.journey_item_line_locked)
                binding.unitNumberTextView.setTextColor(context.getColor(R.color.text_label04))
                binding.unitNumberTextView.setBackgroundResource(R.drawable.journey_unit_ring_locked)
                binding.unitNameTextView.setTextColor(context.getColor(R.color.text_label04))
            } else {
                if (item.trailType == JourneyItemTrailType.TO_RIGHT) {
                    binding.trailImageView.setImageResource(R.drawable.journey_item_curve_right_available)
                } else {
                    binding.trailImageView.setImageResource(R.drawable.journey_item_line_available)
                }
                binding.topLineView.setImageResource(
                    JourneySectionResourcesHelper.getTopLineResource(item.sectionNumber)
                )
                binding.bottomLineView.setImageResource(
                    JourneySectionResourcesHelper.getBottomLineResource(item.sectionNumber)
                )
                binding.unitNumberTextView.setTextColor(context.getColor(R.color.text_label01))
                binding.unitNumberTextView.setBackgroundResource(
                    JourneySectionResourcesHelper.getUnitRingResource(item.sectionNumber)
                )
                binding.unitNameTextView.setTextColor(
                    context.getColor(JourneySectionResourcesHelper.getColorResource(item.sectionNumber))
                )
            }
            binding.changeFilterButton.setOnClickListener { onFilterClick() }
            if (item.showChangeFilter) {
                binding.noLessonsTextView.visibility = View.VISIBLE
                binding.changeFilterButton.visibility = View.VISIBLE
                binding.trailImageView.updateLayoutParams {
                    width = UIHelper.dip2px(context, 2f)
                    height = UIHelper.dip2px(context, 48f)
                }
            } else {
                binding.noLessonsTextView.visibility = View.GONE
                binding.changeFilterButton.visibility = View.GONE
                binding.trailImageView.updateLayoutParams {
                    width = ViewGroup.LayoutParams.WRAP_CONTENT
                    height = ViewGroup.LayoutParams.WRAP_CONTENT
                }
            }
            binding.trailImageView.isGone = (item.trailType == JourneyItemTrailType.TO_RIGHT)
        }
    }

    private inner class JourneyNormalItemViewHolder(
        private val binding: JourneyNormalItemViewBinding
    ) : RecyclerView.ViewHolder(binding.root) {

        fun bind(item: JourneyItem) {
            itemView.setOnClickListener { onItemClick(item) }
            val context = itemView.context ?: return
            binding.trailImageView.isGone = (item.trailType == JourneyItemTrailType.NONE)

            when (item.trailType) {
                JourneyItemTrailType.STRAIGHT -> {
                    binding.trailImageView.setImageResource(
                        if (item.state == JourneyItemState.FUTURE) {
                            R.drawable.journey_item_line_locked
                        } else {
                            R.drawable.journey_item_line_available
                        }
                    )
                }
                JourneyItemTrailType.TO_LEFT -> {
                    binding.trailImageView.setImageResource(R.drawable.journey_item_curve_left)
                }
                JourneyItemTrailType.TO_RIGHT -> {
                    binding.trailImageView.setImageResource(
                        if (item.state == JourneyItemState.FUTURE) {
                            R.drawable.journey_item_curve_right_locked
                        } else {
                            R.drawable.journey_item_curve_right_available
                        }
                    )
                }
                JourneyItemTrailType.NONE -> Unit
            }
            binding.typeTextView.setText(item.type.titleTextRes)
            if (item.state == JourneyItemState.CURRENT || item.state == JourneyItemState.LOCKED) {
                binding.itemBorder.visibility = View.VISIBLE

                val size = UIHelper.dip2px(context, 100f)
                binding.typeContainer.updateLayoutParams<ViewGroup.MarginLayoutParams> {
                    marginStart = UIHelper.dip2px(context, 16f)
                }
                binding.itemImageContainer.updateLayoutParams<ViewGroup.MarginLayoutParams> {
                    width = size
                    height = size
                    marginStart = UIHelper.dip2px(context, 48f)
                }
                binding.itemImageContainer.radius = UIHelper.dip2px(context, 50f).toFloat()

                if (item.state == JourneyItemState.LOCKED) {
                    binding.startButtonLockIcon.visibility = View.VISIBLE
                    binding.startButtonText.setText(R.string.screen_journey_unlock)
                } else {
                    binding.startButtonLockIcon.visibility = View.GONE
                    binding.startButtonText.setText(R.string.personalizing_button_start)
                }
                binding.startButton.background = BackgroundFactory.primaryButton(context)
                binding.startButton.visibility = View.VISIBLE
            } else {
                binding.itemBorder.visibility = View.GONE

                val size = UIHelper.dip2px(context, 64f)
                binding.typeContainer.updateLayoutParams<ViewGroup.MarginLayoutParams> {
                    marginStart = UIHelper.dip2px(context, 26f)
                }
                binding.itemImageContainer.updateLayoutParams<ViewGroup.MarginLayoutParams> {
                    width = size
                    height = size
                    marginStart = UIHelper.dip2px(context, 40f)
                }
                binding.itemImageContainer.radius = UIHelper.dip2px(context, 32f).toFloat()

                binding.startButton.visibility = View.GONE
            }
            if (item.state == JourneyItemState.COMPLETED || item.state == JourneyItemState.COMPLETED_LOCKED) {
                binding.completedTick.visibility = View.VISIBLE
                binding.logoBorder.visibility = View.VISIBLE
            } else {
                binding.completedTick.visibility = View.GONE
                binding.logoBorder.visibility = View.GONE
            }
            binding.itemImageView.setImageResource(item.type.icon32Res)
            binding.itemImageBackground.setBackgroundResource(item.type.backgroundRes)
            if (item.state == JourneyItemState.FUTURE || item.state == JourneyItemState.COMPLETED_LOCKED) {
                binding.itemImageBackground.visibility = View.GONE
                binding.itemImageView.alpha = 0.5f
                binding.typeTextView.setTextColor(context.getColor(R.color.text_label04))
            } else {
                binding.itemImageBackground.visibility = View.VISIBLE
                binding.itemImageView.alpha = 1f
                binding.typeTextView.setTextColor(context.getColor(R.color.text_label01))
            }
        }
    }

    private inner class JourneyLargeItemViewHolder(
        private val binding: JourneyLargeItemViewBinding
    ) : RecyclerView.ViewHolder(binding.root) {

        private val timer = CountDownTimerHelper()

        init {
            itemView.context?.let { context ->
                binding.startButton.background = BackgroundFactory.primaryButton(context)
            }
        }

        fun bind(item: JourneyItem) {
            itemView.setOnClickListener { onItemClick(item) }
            val context = itemView.context ?: return
            val margin = UIHelper.dip2px(context, 14f)
            val imageTopMargin = UIHelper.dip2px(context, 75f)
            binding.trailImageView.isGone = (item.trailType == JourneyItemTrailType.NONE)
            binding.itemImageView.scaleType = ImageView.ScaleType.CENTER_CROP
            binding.itemImageView.updateLayoutParams<ViewGroup.MarginLayoutParams> {
                topMargin = 0
            }

            when (item.type) {
                JourneyItemType.PHRASES -> {
                    binding.videoTexture.updateLayoutParams<ViewGroup.MarginLayoutParams> {
                        marginStart = margin
                        marginEnd = margin
                        topMargin = margin
                        bottomMargin = margin
                    }
                    binding.itemImageView.setImageResource(R.color.transparent)
                    val uri = com.lolaspeak.lolaspeak.services.obb.ObbAssets.videoUri(binding.root.context, "pronunciation_cover_video")
                    playCoverVideo(binding.videoTexture, uri)
                }
                JourneyItemType.WORDS, JourneyItemType.WORDS_IN_PROGRESS -> {
                    binding.videoTexture.updateLayoutParams<ViewGroup.MarginLayoutParams> {
                        marginStart = margin
                        marginEnd = margin
                        topMargin = margin
                        bottomMargin = margin
                    }
                    binding.itemImageView.setImageResource(R.color.transparent)
                    val uri = com.lolaspeak.lolaspeak.services.obb.ObbAssets.videoUri(binding.root.context, "words_cover_video")
                    playCoverVideo(binding.videoTexture, uri)
                }
                JourneyItemType.FREE_SPEAKING -> {
                    binding.itemImageView.scaleType = ImageView.ScaleType.FIT_CENTER
                    binding.itemImageView.updateLayoutParams<ViewGroup.MarginLayoutParams> {
                        topMargin = imageTopMargin
                    }
                    binding.videoTexture.updateLayoutParams<ViewGroup.MarginLayoutParams> {
                        marginStart = 0
                        marginEnd = 0
                        topMargin = 0
                        bottomMargin = 0
                    }
                    stopCoverVideo()
                    DownloadImageTask(binding.itemImageView)
                        .execute(item.largePreviewImage)
                }
                else -> {
                    binding.videoTexture.updateLayoutParams<ViewGroup.MarginLayoutParams> {
                        marginStart = 0
                        marginEnd = 0
                        topMargin = 0
                        bottomMargin = 0
                    }
                    DownloadImageTask(binding.itemImageView)
                        .execute(item.largePreviewImage, false)
                    //TODO: check again. I closed it to prevent download video every time
                    //playCoverVideo(binding.videoTexture, item.largePreviewVideo.toUri())
                }
            }
            binding.typeTextView.setText(item.type.titleTextRes)
            binding.typeTextView.setTextColor(context.getColor(item.type.titleColorRes))
            binding.typeTextView.setCompoundDrawablesRelativeWithIntrinsicBounds(item.type.icon24Res, 0, 0, 0)
            timer.setOnTickListener { hours, minutes, seconds, _ ->
                binding.timerTextView.text = "$hours : $minutes : $seconds"
            }
            if (item.state == JourneyItemState.LOCKED) {
                binding.startButtonLockIcon.visibility = View.VISIBLE
                binding.startButtonText.setText(R.string.screen_journey_unlock)
                binding.timerTextView.visibility = View.VISIBLE
                val expiresIn = Date().tomorrow.startOfDay.time - System.currentTimeMillis()
                timer.start(expiresIn, 1_800_000L)
            } else {
                binding.startButtonLockIcon.visibility = View.GONE
                binding.startButtonText.setText(R.string.personalizing_button_start)
                binding.timerTextView.visibility = View.GONE
                stopLockedContentTimer()
            }
            if (bindingAdapterPosition == 1 && item.sectionNumber == 1) {
                binding.starsImage.visibility = View.VISIBLE
                binding.completionsText.visibility = View.VISIBLE
            } else {
                binding.starsImage.visibility = View.GONE
                binding.completionsText.visibility = View.GONE
            }
        }

        fun stopLockedContentTimer() {
            timer.stop()
        }
    }

    private class JourneyItemDiffCallBack : DiffUtil.ItemCallback<JourneyItem>() {
        override fun areItemsTheSame(oldItem: JourneyItem, newItem: JourneyItem): Boolean {
            return oldItem.position == newItem.position
        }

        override fun areContentsTheSame(oldItem: JourneyItem, newItem: JourneyItem): Boolean {
            return oldItem == newItem
        }
    }

    companion object {
        private const val TYPE_UNIT = 0
        private const val TYPE_UNIT_NEW = 1
        private const val TYPE_NORMAL_ITEM = 2
        private const val TYPE_LARGE_ITEM = 3
    }
}
