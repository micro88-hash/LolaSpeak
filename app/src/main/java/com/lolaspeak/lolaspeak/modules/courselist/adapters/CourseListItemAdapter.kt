package com.lolaspeak.lolaspeak.modules.courselist.adapters

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.lolaspeak.lolaspeak.R
import com.lolaspeak.lolaspeak.databinding.SpeakCourseListItemBinding
import com.lolaspeak.lolaspeak.extensions.isRtl
import com.lolaspeak.lolaspeak.helpers.BackgroundFactory
import com.lolaspeak.lolaspeak.networking.DownloadImageTask
import com.lolaspeak.lolaspeak.networking.model.speak.Course

class CourseListItemAdapter(
    private val onItemClicked: (Course) -> Unit
) : ListAdapter<Course, RecyclerView.ViewHolder>(ItemDiffCallBack()) {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): RecyclerView.ViewHolder {
        val binding = SpeakCourseListItemBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return ViewHolder(binding)
    }

    override fun onBindViewHolder(holder: RecyclerView.ViewHolder, position: Int) {
        (holder as ViewHolder).bind(getItem(position))
    }

    private inner class ViewHolder(
        private val binding: SpeakCourseListItemBinding
    ) : RecyclerView.ViewHolder(binding.root) {

        init {
            if (itemView.context != null) {
                binding.progressBackgroundView.background =
                    BackgroundFactory.normalTextInput(itemView.context, 6f, 1f)
            }
        }

        fun bind(item: Course) {
            binding.root.setOnClickListener {
                onItemClicked(item)
            }
            if (!item.titleImage.isNullOrEmpty()) {
                DownloadImageTask(binding.titleImage).execute(item.titleImage)
            }
            if (!item.coverImage.isNullOrEmpty()) {
                DownloadImageTask(binding.poster).execute(item.coverImage)
            }
            binding.completedIcon.visibility = if (item.completed) View.VISIBLE else View.GONE
            binding.oscarContainer.visibility = if (item.hasLoscar) View.VISIBLE else View.GONE
            val episodesLabel = binding.root.context.resources.getQuantityString(
                R.plurals.screen_courses_row_episodes,
                item.episodesCount
            )
            binding.progressLabel.text = if (binding.root.resources.isRtl) {
                "${item.episodesCount}/${item.completedEpisodesCount} $episodesLabel"
            } else {
                "${item.completedEpisodesCount}/${item.episodesCount} $episodesLabel"
            }
            var progress = (item.completedEpisodesCount.toFloat() / item.episodesCount) * 100f
            if (progress.isNaN()) {
                progress = 0f
            }
            binding.progressBar.setProgress(progress)
        }
    }

    private class ItemDiffCallBack : DiffUtil.ItemCallback<Course>() {
        override fun areItemsTheSame(oldItem: Course, newItem: Course): Boolean {
            return oldItem.id == newItem.id
        }

        override fun areContentsTheSame(oldItem: Course, newItem: Course): Boolean {
            return oldItem == newItem
        }
    }
}
