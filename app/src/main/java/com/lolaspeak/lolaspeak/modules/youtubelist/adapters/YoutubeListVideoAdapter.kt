package com.lolaspeak.lolaspeak.modules.youtubelist.adapters

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.lolaspeak.lolaspeak.databinding.YoutubeListItemBinding
import com.lolaspeak.lolaspeak.networking.DownloadImageTask
import com.lolaspeak.lolaspeak.networking.model.youtubevideo.YoutubeVideo

class YoutubeListVideoAdapter(
    private val onItemClicked: (YoutubeVideo) -> Unit
) : ListAdapter<YoutubeVideo, RecyclerView.ViewHolder>(YoutubeVideoDiffCallBack()) {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): RecyclerView.ViewHolder {
        val binding = YoutubeListItemBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return YoutubeVideoViewHolder(binding)
    }

    override fun onBindViewHolder(holder: RecyclerView.ViewHolder, position: Int) {
        (holder as YoutubeVideoViewHolder).bind(getItem(position))
    }

    private inner class YoutubeVideoViewHolder(
        private val binding: YoutubeListItemBinding
    ) : RecyclerView.ViewHolder(binding.root) {

        fun bind(item: YoutubeVideo) {
            binding.videoCoverImage.setOnClickListener { onItemClicked(item) }
            DownloadImageTask(binding.videoCoverImage).execute(item.image)
        }
    }

    private class YoutubeVideoDiffCallBack : DiffUtil.ItemCallback<YoutubeVideo>() {
        override fun areItemsTheSame(oldItem: YoutubeVideo, newItem: YoutubeVideo): Boolean {
            return oldItem.videoId == newItem.videoId
        }

        override fun areContentsTheSame(oldItem: YoutubeVideo, newItem: YoutubeVideo): Boolean {
            return oldItem == newItem
        }
    }
}
