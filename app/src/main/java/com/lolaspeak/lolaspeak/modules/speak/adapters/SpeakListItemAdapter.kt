package com.lolaspeak.lolaspeak.modules.speak.adapters

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.lolaspeak.lolaspeak.R
import com.lolaspeak.lolaspeak.databinding.CourseSpeakListItemBinding
import com.lolaspeak.lolaspeak.databinding.FreeSpeakingSpeakListItemBinding
import com.lolaspeak.lolaspeak.databinding.PronunciationSpeakListItemBinding
import com.lolaspeak.lolaspeak.databinding.ReadingChatSpeakListItemBinding
import com.lolaspeak.lolaspeak.extensions.isRtl
import com.lolaspeak.lolaspeak.helpers.BackgroundFactory
import com.lolaspeak.lolaspeak.modules.speak.model.SpeakListItem
import com.lolaspeak.lolaspeak.modules.speak.model.SpeakPracticeType
import com.lolaspeak.lolaspeak.networking.DownloadImageTask

class SpeakListItemAdapter(
    private val onItemClicked: (SpeakListItem) -> Unit
) : ListAdapter<SpeakListItem, RecyclerView.ViewHolder>(ItemDiffCallBack()) {

    override fun getItemViewType(position: Int): Int =
        currentList[position].type.ordinal

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): RecyclerView.ViewHolder {
        val inflater = LayoutInflater.from(parent.context)
        return when (viewType) {
            SpeakPracticeType.FREE_SPEAKING.ordinal ->
                FreeSpeakingItemViewHolder(FreeSpeakingSpeakListItemBinding.inflate(inflater, parent, false))
            SpeakPracticeType.READING_CHATS.ordinal ->
                ReadingChatItemViewHolder(ReadingChatSpeakListItemBinding.inflate(inflater, parent, false))
            SpeakPracticeType.EXPERIENCES.ordinal ->
                CourseItemViewHolder(CourseSpeakListItemBinding.inflate(inflater, parent, false))
            SpeakPracticeType.PRONUNCIATION.ordinal ->
                PronunciationItemViewHolder(PronunciationSpeakListItemBinding.inflate(inflater, parent, false))
            else -> throw IllegalArgumentException()
        }
    }

    override fun onBindViewHolder(holder: RecyclerView.ViewHolder, position: Int) {
        val item = getItem(position)
        when (holder) {
            is FreeSpeakingItemViewHolder -> holder.bind(item)
            is ReadingChatItemViewHolder -> holder.bind(item)
            is CourseItemViewHolder -> holder.bind(item)
            is PronunciationItemViewHolder -> holder.bind(item)
        }
    }

    private inner class FreeSpeakingItemViewHolder(
        private val binding: FreeSpeakingSpeakListItemBinding
    ) : RecyclerView.ViewHolder(binding.root) {

        fun bind(item: SpeakListItem) {
            itemView.setOnClickListener {
                onItemClicked(item)
            }
            DownloadImageTask(binding.coverImage).execute(item.coverImage, null)
            binding.coverImage.setBackgroundResource(
                when (item.position % 3) {
                    0 -> R.drawable.free_speaking_speak_list_item_bg_1
                    1 -> R.drawable.free_speaking_speak_list_item_bg_2
                    else -> R.drawable.free_speaking_speak_list_item_bg_3
                }
            )
            binding.titleLabel.text = item.title
            binding.completedIcon.visibility =
                if (item.completed && item.available) View.VISIBLE else View.GONE
            binding.lockedIcon.visibility = if (item.available) View.GONE else View.VISIBLE
        }
    }

    private inner class ReadingChatItemViewHolder(
        private val binding: ReadingChatSpeakListItemBinding
    ) : RecyclerView.ViewHolder(binding.root) {

        init {
            if (itemView.context != null) {
                binding.backgroundView.background =
                    BackgroundFactory.normalTextInput(itemView.context, 44f, 1f)
            }
        }

        fun bind(item: SpeakListItem) {
            itemView.setOnClickListener {
                onItemClicked(item)
            }
            DownloadImageTask(binding.logoView).execute(item.coverImage, null)
            binding.partnerNameView.text = item.title
            binding.topicTitleView.text = item.subtitle
            binding.completedIcon.visibility =
                if (item.completed && item.available) View.VISIBLE else View.GONE
            binding.lockedIcon.visibility = if (item.available) View.GONE else View.VISIBLE
        }
    }

    private inner class CourseItemViewHolder(
        private val binding: CourseSpeakListItemBinding
    ) : RecyclerView.ViewHolder(binding.root) {

        fun bind(item: SpeakListItem) {
            itemView.setOnClickListener {
                onItemClicked(item)
            }
            DownloadImageTask(binding.titleImage).execute(item.titleImage, null)
            DownloadImageTask(binding.poster).execute(item.coverImage, null)
            binding.completedIcon.visibility = if (item.completed) View.VISIBLE else View.GONE
            binding.oscarContainer.visibility = if (item.hasLoscar) View.VISIBLE else View.GONE
            val episodesLabel = itemView.context.resources.getQuantityString(
                R.plurals.screen_courses_row_episodes,
                item.totalCount
            )
            binding.progressLabel.text = if (itemView.resources.isRtl) {
                "${item.totalCount}/${item.completedCount} $episodesLabel"
            } else {
                "${item.completedCount}/${item.totalCount} $episodesLabel"
            }
        }
    }

    private inner class PronunciationItemViewHolder(
        private val binding: PronunciationSpeakListItemBinding
    ) : RecyclerView.ViewHolder(binding.root) {

        fun bind(item: SpeakListItem) {
            itemView.setOnClickListener {
                onItemClicked(item)
            }
            DownloadImageTask(binding.coverImage).execute(item.coverImage, null)
            binding.titleLabel.text = item.title
            binding.completedIcon.visibility =
                if (item.completed && item.available) View.VISIBLE else View.GONE
            binding.lockedIcon.visibility = if (item.available) View.GONE else View.VISIBLE
        }
    }

    private class ItemDiffCallBack : DiffUtil.ItemCallback<SpeakListItem>() {
        override fun areItemsTheSame(oldItem: SpeakListItem, newItem: SpeakListItem): Boolean =
            oldItem.id == newItem.id

        override fun areContentsTheSame(oldItem: SpeakListItem, newItem: SpeakListItem): Boolean =
            oldItem == newItem
    }
}
