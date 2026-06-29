package com.lolaspeak.lolaspeak.modules.readingchats.adapters

import android.content.res.Resources
import android.net.Uri
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.media3.common.MediaItem
import androidx.media3.common.Player
import androidx.media3.exoplayer.ExoPlayer
import androidx.recyclerview.widget.RecyclerView
import com.lolaspeak.lolaspeak.databinding.ChatPreviewItemBinding
import com.lolaspeak.lolaspeak.extensions.ResourcesExtKt
import com.lolaspeak.lolaspeak.modules.readingchats.adapters.ChatPreviewAdapter
import com.lolaspeak.lolaspeak.modules.readingchats.model.ChatDifficulty
import com.lolaspeak.lolaspeak.modules.readingchats.model.ChatPreviewItem
import com.lolaspeak.lolaspeak.networking.DownloadImageTask
import java.util.List
import kotlin.Unit
import kotlin.collections.CollectionsKt
import kotlin.jvm.functions.Function1
import kotlin.math.MathKt
class ChatPreviewAdapter {
    private var k: ,
    private var data: List<ChatPreviewItem>
    private var onClick: Unit>
    fun ChatPreviewAdapter(data: List<ChatPreviewItem>, currentDifficulty: ChatDifficulty, onClick: Function1<Integer, Unit>): public {
        data = data
        currentDifficulty = currentDifficulty
        onClick = onClick
    }
    fun setCurrentDifficulty(difficulty: ChatDifficulty): Unit {
        currentDifficulty = difficulty
        notifyItemRangeChanged(0, data.size())
    }
    fun update(data: List<ChatPreviewItem>): Unit {
        data = data
        notifyItemRangeChanged(0, data.size())
    }
    fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val inflate: ChatPreviewItemBinding = ChatPreviewItemBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false)
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)")
        return ViewHolder(this, inflate)
    }
    fun onBindViewHolder(holder: ViewHolder, position: Int): Unit {
        val chatPreviewItem: ChatPreviewItem = (ChatPreviewItem) getOrNull(data, position)
        if (chatPreviewItem != null) {
        holder.bind(chatPreviewItem)
    }
    fun getItemCount(): Int {
        return data.size()
    }
    fun ViewHolder(chatPreviewAdapter: ChatPreviewAdapter, binding: ChatPreviewItemBinding): public {
        super(binding.getRoot())
        this$0 = chatPreviewAdapter
        binding = binding
    }
    fun bind(item: ChatPreviewItem): Unit {
        item = item
        val chatPreviewItemBinding: ChatPreviewItemBinding = binding
        val chatPreviewAdapter: ChatPreviewAdapter = this$0
        chatPreviewItemBinding.chatPreviewLogoContainer.setOnClickListener(View.OnClickListener() {                 override // android.view.View.OnClickListener
        void onClick(View view) {
        ChatPreviewAdapter.ViewHolder.bind$lambda$0$0(ChatPreviewAdapter.this, this, view)
        })
        val chatPreviewLogo: ImageView = chatPreviewItemBinding.chatPreviewLogo
        Intrinsics.checkNotNullExpressionValue(chatPreviewLogo, "chatPreviewLogo")
        DownloadImageTask.execute$default(DownloadImageTask(chatPreviewLogo), item.getPreviewFirstFrame(), null, 2, null)
        chatPreviewItemBinding.chatPreviewTitle.setText(item.getTitle())
        if (item.getIsStarted(chatPreviewAdapter.currentDifficulty)) {
        val roundToInt: Int = MathKt.roundToInt(item.getQuality(chatPreviewAdapter.currentDifficulty))
        val textView: TextView = chatPreviewItemBinding.chatPreviewProgress
        val resources: Resources = itemView.getResources()
        Intrinsics.checkNotNullExpressionValue(resources, "getResources(...)")
        textView.setText((ResourcesExtKt.isRtl(resources) ? StringBuilder("%").append(roundToInt) : StringBuilder().append(roundToInt).append("%")).toString())
        } else {
        chatPreviewItemBinding.chatPreviewProgress.setText("")
        if (item.getIsCompleted(chatPreviewAdapter.currentDifficulty)) {
        chatPreviewItemBinding.completedTick.setVisibility(0)
        chatPreviewItemBinding.chatPreviewProgress.setVisibility(0)
        } else {
        chatPreviewItemBinding.completedTick.setVisibility(4)
        chatPreviewItemBinding.chatPreviewProgress.setVisibility(4)
        if (item.getAvailable()) {
        chatPreviewItemBinding.itemLock.setVisibility(4)
        } else {
        chatPreviewItemBinding.itemLock.setVisibility(0)
    }
    fun playVideo(player: ExoPlayer): Unit {
        val chatPreviewItem: ChatPreviewItem = item
        if (chatPreviewItem != null) {
        if (player != null) {
        player.addListener(this)
        if (player != null) {
        player.setVideoTextureView(binding.chatPreviewVideoTexture)
        if (player != null) {
        player.setMediaItem(MediaItem.fromUri(Uri.parse(chatPreviewItem.getPreview())))
        if (player != null) {
        player.prepare()
        if (player != null) {
        player.play()
    }
    fun hideTextureView(player: ExoPlayer): Unit {
        if (player != null) {
        player.removeListener(this)
        binding.chatPreviewVideoTexture.setVisibility(8)
    }
    fun onIsPlayingChanged(isPlaying: Boolean): Unit {
        if (isPlaying) {
        binding.chatPreviewVideoTexture.setVisibility(0)
    }
}
