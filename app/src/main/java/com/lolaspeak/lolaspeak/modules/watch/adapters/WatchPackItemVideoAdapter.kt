package com.lolaspeak.lolaspeak.modules.watch.adapters

import android.content.Context
import android.graphics.drawable.Drawable
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.google.android.material.imageview.ShapeableImageView
import com.lolaspeak.lolaspeak.R
import com.lolaspeak.lolaspeak.databinding.WatchRecyclerVideoItemBinding
import com.lolaspeak.lolaspeak.helpers.BackgroundFactory
import com.lolaspeak.lolaspeak.modules.watch.adapters.WatchPackItemVideoAdapter
import com.lolaspeak.lolaspeak.modules.watch.model.WatchPackItemCoverShape
import com.lolaspeak.lolaspeak.modules.watch.model.WatchPackItemType
import com.lolaspeak.lolaspeak.modules.watch.model.WatchPackItemVideo
import com.lolaspeak.lolaspeak.networking.DownloadImageTask
import kotlin.Unit
import kotlin.jvm.functions.Function1
import kotlin.jvm.functions.Function2
class WatchPackItemVideoAdapter {
    private var xi: ,
    private var onSeeMoreClicked: Unit>
    fun WatchPackItemVideoAdapter(onSeeMoreClicked: Function2<Integer, String, Unit>, onItemClicked: Function1<WatchPackItemVideo, Unit>): public {
        super(WatchPackItemVideoDiffCallBack())
        onSeeMoreClicked = onSeeMoreClicked
        onItemClicked = onItemClicked
    }
    fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val inflate: WatchRecyclerVideoItemBinding = WatchRecyclerVideoItemBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false)
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)")
        return WatchPackItemVideoViewHolder(this, inflate)
    }
    fun onBindViewHolder(holder: ViewHolder, position: Int): Unit {
        val item: WatchPackItemVideo = getItem(position)
        Intrinsics.checkNotNull(item)
        ((WatchPackItemVideoViewHolder) holder).bind(item)
    }
    fun WatchPackItemVideoViewHolder(watchPackItemVideoAdapter: WatchPackItemVideoAdapter, binding: WatchRecyclerVideoItemBinding): public {
        super(binding.getRoot())
        this$0 = watchPackItemVideoAdapter
        binding = binding
        val backgroundFactory: BackgroundFactory = BackgroundFactory.INSTANCE
        val context: Context = itemView.getContext()
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)")
        isViewedBackground = BackgroundFactory.listItemNormal$default(backgroundFactory, context, 0.0f, 0.0f, 6, null)
        val backgroundFactory2: BackgroundFactory = BackgroundFactory.INSTANCE
        val context2: Context = itemView.getContext()
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)")
        newItemBackground = BackgroundFactory.listItemGradientBorder$default(backgroundFactory2, context2, 0.0f, 0.0f, 6, null)
    }
    fun bind(item: WatchPackItemVideo): Unit {
        String name
        int i
        val watchRecyclerVideoItemBinding: WatchRecyclerVideoItemBinding = binding
        val watchPackItemVideoAdapter: WatchPackItemVideoAdapter = this$0
        if (item.isSeeMoreItem()) {
        watchRecyclerVideoItemBinding.itemImageView.setImageResource(R.color.transparent)
        watchRecyclerVideoItemBinding.itemImageView.setVisibility(8)
        watchRecyclerVideoItemBinding.arrowView.setVisibility(0)
        itemView.setOnClickListener(View.OnClickListener() {                     override // android.view.View.OnClickListener
        void onClick(View view) {
        WatchPackItemVideoAdapter.WatchPackItemVideoViewHolder.bind$lambda$0$0(WatchPackItemVideoAdapter.this, item, view)
        })
        name = itemView.getResources().getString(R.string.screen_watch_lists_see_more_button)
        } else {
        val itemImageView: ShapeableImageView = watchRecyclerVideoItemBinding.itemImageView
        Intrinsics.checkNotNullExpressionValue(itemImageView, "itemImageView")
        DownloadImageTask.execute$default(DownloadImageTask(itemImageView), item.getCoverImage(), null, 2, null)
        watchRecyclerVideoItemBinding.itemImageView.setVisibility(0)
        watchRecyclerVideoItemBinding.arrowView.setVisibility(8)
        itemView.setOnClickListener(View.OnClickListener() {                     override // android.view.View.OnClickListener
        void onClick(View view) {
        WatchPackItemVideoAdapter.WatchPackItemVideoViewHolder.bind$lambda$0$1(WatchPackItemVideoAdapter.this, item, view)
        })
        name = item.getName()
        Intrinsics.checkNotNull(name)
        watchRecyclerVideoItemBinding.itemTitleView.setText(name)
        val itemTitleView: TextView = watchRecyclerVideoItemBinding.itemTitleView
        Intrinsics.checkNotNullExpressionValue(itemTitleView, "itemTitleView")
        itemTitleView.setVisibility(item.getCoverShape() == WatchPackItemCoverShape.ROUND ? 0 : 8)
        if (item.isViewed() || item.isSeeMoreItem()) {
        watchRecyclerVideoItemBinding.logoBorder.setBackground(isViewedBackground)
        } else {
        watchRecyclerVideoItemBinding.logoBorder.setBackground(newItemBackground)
        val itemCompletedTick: View = watchRecyclerVideoItemBinding.itemCompletedTick
        Intrinsics.checkNotNullExpressionValue(itemCompletedTick, "itemCompletedTick")
        itemCompletedTick.setVisibility(item.isCompleted() ? 0 : 8)
        val itemLock: View = watchRecyclerVideoItemBinding.itemLock
        Intrinsics.checkNotNullExpressionValue(itemLock, "itemLock")
        itemLock.setVisibility(item.isAvailable() ? 8 : 0)
        val view: View = watchRecyclerVideoItemBinding.itemLock
        if (item.getType() == WatchPackItemType.GIFTS) {
        i = R.drawable.list_item_gift_glassy
        } else {
        i = R.drawable.list_item_lock_glassy
        view.setBackgroundResource(i)
    }
    private var d2: ,
    private var k: ,
    fun areContentsTheSame(oldItem: WatchPackItemVideo, newItem: WatchPackItemVideo): Boolean {
        return Intrinsics.areEqual(oldItem, newItem)
    }
}
