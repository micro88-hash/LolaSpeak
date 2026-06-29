package com.lolaspeak.lolaspeak.modules.youtubelist.adapters

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.google.android.material.imageview.ShapeableImageView
import com.lolaspeak.lolaspeak.databinding.YoutubeListItemBinding
import com.lolaspeak.lolaspeak.modules.youtubelist.adapters.YoutubeListVideoAdapter
import com.lolaspeak.lolaspeak.networking.DownloadImageTask
import com.lolaspeak.lolaspeak.networking.model.youtubevideo.YoutubeVideo
import kotlin.Unit
import kotlin.jvm.functions.Function1
class YoutubeListVideoAdapter {
    private var xi: ,
    fun YoutubeListVideoAdapter(onItemClicked: Function1<YoutubeVideo, Unit>): public {
        super(YoutubeVideoDiffCallBack())
        onItemClicked = onItemClicked
    }
    fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val inflate: YoutubeListItemBinding = YoutubeListItemBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false)
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)")
        return YoutubeVideoViewHolder(this, inflate)
    }
    fun onBindViewHolder(holder: ViewHolder, position: Int): Unit {
        val item: YoutubeVideo = getItem(position)
        Intrinsics.checkNotNull(item)
        ((YoutubeVideoViewHolder) holder).bind(item)
    }
    fun YoutubeVideoViewHolder(youtubeListVideoAdapter: YoutubeListVideoAdapter, binding: YoutubeListItemBinding): public {
        super(binding.getRoot())
        this$0 = youtubeListVideoAdapter
        binding = binding
    }
    fun bind(item: YoutubeVideo): Unit {
        val shapeableImageView: ShapeableImageView = binding.videoCoverImage
        val youtubeListVideoAdapter: YoutubeListVideoAdapter = this$0
        shapeableImageView.setOnClickListener(View.OnClickListener() {                 override // android.view.View.OnClickListener
        void onClick(View view) {
        YoutubeListVideoAdapter.YoutubeVideoViewHolder.bind$lambda$0(YoutubeListVideoAdapter.this, item, view)
        })
        val videoCoverImage: ShapeableImageView = binding.videoCoverImage
        Intrinsics.checkNotNullExpressionValue(videoCoverImage, "videoCoverImage")
        DownloadImageTask.execute$default(DownloadImageTask(videoCoverImage), item.getImage(), null, 2, null)
    }
    private var d2: ,
    private var k: ,
    fun areContentsTheSame(oldItem: YoutubeVideo, newItem: YoutubeVideo): Boolean {
        return Intrinsics.areEqual(oldItem, newItem)
    }
}
