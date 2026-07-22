package com.lolaspeak.lolaspeak.modules.episodes.adapters

import android.graphics.Color
import android.graphics.drawable.Drawable
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.lolaspeak.lolaspeak.R
import com.lolaspeak.lolaspeak.databinding.EpisodesRecyclerHeaderBinding
import com.lolaspeak.lolaspeak.databinding.EpisodesRecyclerRowBinding
import com.lolaspeak.lolaspeak.extensions.performHapticFeedback
import com.lolaspeak.lolaspeak.helpers.BackgroundFactory
import com.lolaspeak.lolaspeak.helpers.UIHelper
import com.lolaspeak.lolaspeak.networking.DownloadImageTask
import com.lolaspeak.lolaspeak.networking.model.episodes.CourseData
import com.lolaspeak.lolaspeak.networking.model.episodes.EpisodePreview
import kotlin.math.roundToInt

class EpisodesViewAdapter(
    private var mData: CourseData,
    private val onClick: (Int) -> Unit,
    private val onLockedItemClick: (Int, String) -> Unit,
    private val onMoreClick: () -> Unit
) : RecyclerView.Adapter<RecyclerView.ViewHolder>() {

    fun updateData(data: CourseData) {
        mData = data
        notifyDataSetChanged()
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): RecyclerView.ViewHolder {
        val inflater = LayoutInflater.from(parent.context)
        return if (viewType == TYPE_HEADER) {
            HeaderViewHolder(EpisodesRecyclerHeaderBinding.inflate(inflater, parent, false))
        } else {
            ItemViewHolder(EpisodesRecyclerRowBinding.inflate(inflater, parent, false))
        }
    }

    override fun onBindViewHolder(holder: RecyclerView.ViewHolder, position: Int) {
        when (holder) {
            is ItemViewHolder -> holder.bind()
            is HeaderViewHolder -> holder.bind()
        }
    }

    override fun getItemViewType(position: Int): Int {
        return if (position == 0) TYPE_HEADER else TYPE_ITEM
    }

    override fun getItemCount(): Int {
        return mData.episodes.size + 1
    }

    private inner class ItemViewHolder(
        private val binding: EpisodesRecyclerRowBinding
    ) : RecyclerView.ViewHolder(binding.root) {

        private val normalBackground: Drawable =
            BackgroundFactory.listItemNormal(itemView.context)
        private val disabledBackground: Drawable =
            BackgroundFactory.secondaryButton(itemView.context)

        init {
            val context = itemView.context
            if (context != null) {
                binding.nextButton.background = BackgroundFactory.primaryButton(context)
            }
        }

        fun bind() {
            val episodeIndex = bindingAdapterPosition - 1
            val nextEpisodeIndex = episodeIndex + 1
            reset()
            val episode = mData.episodes[episodeIndex]
            val isNext = episodeIndex == mData.nextEpisodePosition
            initialize(episode, episodeIndex, isNext)

            //TODO: allow all episodes to be clickable
            val isAvailable = true // val isAvailable = mData.episodes[episodeIndex].available
            val nextItemIsAvailable = if (episodeIndex < mData.episodes.size - 1) {
                true //mData.episodes[nextEpisodeIndex].available
            } else {
                false
            }
            val isFirstInList = episodeIndex == 0
            val isLastInList = episodeIndex == mData.episodes.size - 1

            configureNumericLine(
                nextEpisodeIndex,
                isFirstInList,
                isLastInList,
                isAvailable,
                nextItemIsAvailable
            )
        }

        private fun reset() {
            val context = binding.root.context
            if (context != null) {
                binding.root.isEnabled = false
                binding.episodeRowBackground.isEnabled = false
                binding.episodeRowBackground.background = disabledBackground
                binding.episodeProgressIconsView.clean()
                binding.episodePoster.setImageResource(0)
                binding.episodeTitle.text = ""
                binding.episodeDuration.text = ""
                binding.episodeTitle.setTextColor(context.getColor(R.color.text_label04))
                binding.root.isEnabled = false
            }
        }

        private fun initialize(episode: EpisodePreview, position: Int, isNext: Boolean) {
            //TODO: allow to click all episodes  //val isAvailable = episode.available
            val isAvailable = true
            if (isAvailable) {
                binding.episodeRowBackground.isEnabled = true
                binding.episodeRowBackground.background = normalBackground
                val progress = episode.progress
                if (progress == null) {
                    binding.episodeProgressIconsView.activate(false, null, false, false)
                } else {
                    val oscarQuality = progress.oscarQuality?.toInt()
                    binding.episodeProgressIconsView.activate(
                        progress.trainingQuality != null,
                        oscarQuality,
                        progress.pronunciationQuality != null,
                        progress.tipsPassed >= episode.tipsCount
                    )
                }
                val context = binding.root.context
                if (context != null) {
                    binding.episodeTitle.setTextColor(context.getColor(R.color.text_label01))
                }
                binding.root.setOnClickListener { view ->
                    view.performHapticFeedback()
                    onClick(position)
                }
                binding.nextButton.visibility = if (isNext) View.VISIBLE else View.GONE
            } else {
                binding.episodeRowBackground.isEnabled = false
                binding.episodeRowBackground.background = disabledBackground
                binding.root.setOnClickListener { view ->
                    view.performHapticFeedback()
                    onLockedItemClick(position, episode.name)
                }
                binding.nextButton.visibility = View.GONE
            }
            binding.root.isEnabled = true
            DownloadImageTask(binding.episodePoster).execute(episode.cover, null)
            binding.episodeTitle.text = episode.name
            binding.episodeDuration.text =
                UIHelper.formatSecondsTo_mm_ss(episode.duration.roundToInt()) +
                    " " +
                    itemView.resources.getString(R.string.common_minutes_short)
            binding.episodeProgressIconsView.setTipsAreAvailable(episode.tipsCount > 0)
        }

        fun configureNumericLine(
            position: Int,
            isFirstInList: Boolean,
            isLastInList: Boolean,
            isAvailable: Boolean,
            nextItemIsAvailable: Boolean
        ) {
            binding.topNumericLine.visibility = if (isFirstInList) View.GONE else View.VISIBLE
            binding.bottomNumericLine.visibility = if (isLastInList) View.GONE else View.VISIBLE
            if (isAvailable) {
                binding.topNumericLine.setBackgroundResource(R.drawable.ic_border_gradient)
                binding.numericLabel.setBackgroundResource(R.drawable.ic_episode_unlocked)
                binding.numericLabel.text = position.toString()
            } else {
                binding.topNumericLine.setBackgroundResource(R.color.interface_int04)
                binding.numericLabel.setBackgroundResource(R.drawable.ic_episode_locked)
                binding.numericLabel.text = ""
            }
            if (nextItemIsAvailable) {
                binding.bottomNumericLine.setBackgroundColor(Color.parseColor("#FF343F60"))
            } else {
                binding.bottomNumericLine.setBackgroundResource(R.color.interface_int04)
            }
        }
    }

    private inner class HeaderViewHolder(
        private val binding: EpisodesRecyclerHeaderBinding
    ) : RecyclerView.ViewHolder(binding.root) {

        init {
            val context = itemView.context
            if (context != null) {
                binding.moreAboutCourseButton.background =
                    BackgroundFactory.listItemNormal(context, 16f, 1f)
            }
        }

        fun bind() {
            DownloadImageTask(binding.coursePoster).execute(mData.overviewCoverImage_375_280, null)
            DownloadImageTask(binding.courseTitleImage).execute(mData.overviewTitleImage_280_120, null)
            binding.moreAboutCourseButton.setOnClickListener { view ->
                view.performHapticFeedback()
                onMoreClick()
            }
        }
    }

    private companion object {
        private const val TYPE_HEADER = 0
        private const val TYPE_ITEM = 1
    }
}
