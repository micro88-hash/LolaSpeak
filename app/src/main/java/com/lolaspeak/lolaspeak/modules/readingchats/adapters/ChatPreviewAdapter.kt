package com.lolaspeak.lolaspeak.modules.readingchats.adapters

import android.net.Uri
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.media3.common.MediaItem
import androidx.media3.common.Player
import androidx.media3.exoplayer.ExoPlayer
import androidx.recyclerview.widget.RecyclerView
import com.lolaspeak.lolaspeak.databinding.ChatPreviewItemBinding
import com.lolaspeak.lolaspeak.extensions.isRtl
import com.lolaspeak.lolaspeak.modules.readingchats.model.ChatDifficulty
import com.lolaspeak.lolaspeak.modules.readingchats.model.ChatPreviewItem
import com.lolaspeak.lolaspeak.networking.DownloadImageTask
import kotlin.math.roundToInt
import com.lolaspeak.lolaspeak.networking.OfflineMode

class ChatPreviewAdapter(
    private var data: List<ChatPreviewItem>,
    private var currentDifficulty: ChatDifficulty,
    private val onClick: (Int) -> Unit
) : RecyclerView.Adapter<ChatPreviewAdapter.ViewHolder>() {

    fun setCurrentDifficulty(difficulty: ChatDifficulty) {
        currentDifficulty = difficulty
        notifyItemRangeChanged(0, data.size)
    }

    fun update(data: List<ChatPreviewItem>) {
        this.data = data
        notifyItemRangeChanged(0, data.size)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val binding = ChatPreviewItemBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return ViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val item = data.getOrNull(position)
        if (item != null) {
            holder.bind(item)
        }
    }

    override fun getItemCount(): Int {
        return data.size
    }

    inner class ViewHolder(
        private val binding: ChatPreviewItemBinding
    ) : RecyclerView.ViewHolder(binding.root), Player.Listener {

        private var item: ChatPreviewItem? = null

        fun bind(item: ChatPreviewItem) {
            this.item = item
            binding.chatPreviewLogoContainer.setOnClickListener {
                onClick(bindingAdapterPosition)
            }
            DownloadImageTask(binding.chatPreviewLogo).execute(item.previewFirstFrame)
            binding.chatPreviewTitle.text = item.title

            if (item.getIsStarted(currentDifficulty)) {
                val quality = item.getQuality(currentDifficulty).roundToInt()
                binding.chatPreviewProgress.text = if (itemView.resources.isRtl) {
                    "%$quality"
                } else {
                    "$quality%"
                }
            } else {
                binding.chatPreviewProgress.text = ""
            }

            if (item.getIsCompleted(currentDifficulty)) {
                binding.completedTick.visibility = View.VISIBLE
                binding.chatPreviewProgress.visibility = View.VISIBLE
            } else {
                binding.completedTick.visibility = View.INVISIBLE
                binding.chatPreviewProgress.visibility = View.INVISIBLE
            }

            if (item.available) {
                binding.itemLock.visibility = View.INVISIBLE
            } else {
                binding.itemLock.visibility = View.VISIBLE
            }
        }

        fun playVideo(player: ExoPlayer?) {
            val previewItem = item ?: return
            if (OfflineMode.isRemoteUrl(previewItem.preview)) return   // offline: a CDN video cannot be played
            if (player != null) {
                player.addListener(this)
            }
            if (player != null) {
                player.setVideoTextureView(binding.chatPreviewVideoTexture)
            }
            if (player != null) {
                player.setMediaItem(MediaItem.fromUri(Uri.parse(previewItem.preview)))
            }
            if (player != null) {
                player.prepare()
            }
            if (player != null) {
                player.play()
            }
        }

        fun hideTextureView(player: ExoPlayer?) {
            if (player != null) {
                player.removeListener(this)
            }
            binding.chatPreviewVideoTexture.visibility = View.GONE
        }

        override fun onIsPlayingChanged(isPlaying: Boolean) {
            if (isPlaying) {
                binding.chatPreviewVideoTexture.visibility = View.VISIBLE
            }
        }
    }
}
