package com.lolaspeak.lolaspeak.modules.watchlist.adapters

import android.content.Context
import android.graphics.drawable.Drawable
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.RelativeLayout
import androidx.core.view.GravityCompat
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.google.android.material.imageview.ShapeableImageView
import com.lolaspeak.lolaspeak.R
import com.lolaspeak.lolaspeak.databinding.WatchListRecyclerVideoItemRoundBinding
import com.lolaspeak.lolaspeak.databinding.WatchListRecyclerVideoItemSquareBinding
import com.lolaspeak.lolaspeak.helpers.BackgroundFactory
import com.lolaspeak.lolaspeak.helpers.UIHelper
import com.lolaspeak.lolaspeak.modules.watch.model.WatchPackItemCoverShape
import com.lolaspeak.lolaspeak.modules.watch.model.WatchPackItemType
import com.lolaspeak.lolaspeak.modules.watch.model.WatchPackItemVideo
import com.lolaspeak.lolaspeak.modules.watchlist.adapters.WatchListVideoAdapter
import com.lolaspeak.lolaspeak.networking.DownloadImageTask
import kotlin.Unit
import kotlin.jvm.functions.Function1
class WatchListVideoAdapter {
    private var xi: ,
    private val TYPE_ITEM_SQUARE: Int
    private var onItemClicked: Unit>
    fun WatchListVideoAdapter(onItemClicked: Function1<WatchPackItemVideo, Unit>): public {
        super(WatchPackItemVideoDiffCallBack())
        onItemClicked = onItemClicked
    }
    fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        if (viewType == 1) {
        val inflate: WatchListRecyclerVideoItemRoundBinding = WatchListRecyclerVideoItemRoundBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false)
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)")
        return WatchListVideoRoundViewHolder(this, inflate)
        val inflate2: WatchListRecyclerVideoItemSquareBinding = WatchListRecyclerVideoItemSquareBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false)
        Intrinsics.checkNotNullExpressionValue(inflate2, "inflate(...)")
        return WatchListVideoSquareViewHolder(this, inflate2)
    }
    fun onBindViewHolder(holder: ViewHolder, position: Int): Unit {
        val item: WatchPackItemVideo = getItem(position)
        if (holder instanceof WatchListVideoRoundViewHolder) {
        Intrinsics.checkNotNull(item)
        ((WatchListVideoRoundViewHolder) holder).bind(item)
        } else if (holder instanceof WatchListVideoSquareViewHolder) {
        Intrinsics.checkNotNull(item)
        ((WatchListVideoSquareViewHolder) holder).bind(item)
    }
    fun getItemViewType(position: Int): Int {
        return getCurrentList().get(position).getCoverShape() == WatchPackItemCoverShape.ROUND ? 1 : 0
    }
    fun WatchListVideoSquareViewHolder(watchListVideoAdapter: WatchListVideoAdapter, binding: WatchListRecyclerVideoItemSquareBinding): public {
        super(binding.getRoot())
        this$0 = watchListVideoAdapter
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
        int i
        val context: Context = itemView.getContext()
        if (context == null) {
        return
        val dip2px: Int = UIHelper.dip2px(context, 24.0f)
        val watchListRecyclerVideoItemSquareBinding: WatchListRecyclerVideoItemSquareBinding = binding
        val watchListVideoAdapter: WatchListVideoAdapter = this$0
        watchListRecyclerVideoItemSquareBinding.itemContainer.setOnClickListener(View.OnClickListener() {                 override // android.view.View.OnClickListener
        void onClick(View view) {
        WatchListVideoAdapter.WatchListVideoSquareViewHolder.bind$lambda$0$0(WatchListVideoAdapter.this, item, view)
        })
        val bindingAdapterPosition: Int = getBindingAdapterPosition() % 3
        if (bindingAdapterPosition == 0) {
        watchListRecyclerVideoItemSquareBinding.getRoot().setGravity(GravityCompat.START)
        val root: RelativeLayout = watchListRecyclerVideoItemSquareBinding.getRoot()
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)")
        root.setPaddingRelative(dip2px, 0, 0, 0)
        } else if (bindingAdapterPosition == 1) {
        watchListRecyclerVideoItemSquareBinding.getRoot().setGravity(17)
        val root2: RelativeLayout = watchListRecyclerVideoItemSquareBinding.getRoot()
        Intrinsics.checkNotNullExpressionValue(root2, "getRoot(...)")
        root2.setPaddingRelative(0, 0, 0, 0)
        } else if (bindingAdapterPosition == 2) {
        watchListRecyclerVideoItemSquareBinding.getRoot().setGravity(GravityCompat.END)
        val root3: RelativeLayout = watchListRecyclerVideoItemSquareBinding.getRoot()
        Intrinsics.checkNotNullExpressionValue(root3, "getRoot(...)")
        root3.setPaddingRelative(0, 0, dip2px, 0)
        val itemImageView: ShapeableImageView = watchListRecyclerVideoItemSquareBinding.itemImageView
        Intrinsics.checkNotNullExpressionValue(itemImageView, "itemImageView")
        DownloadImageTask.execute$default(DownloadImageTask(itemImageView), item.getCoverImage(), null, 2, null)
        if (item.isViewed()) {
        watchListRecyclerVideoItemSquareBinding.logoBorder.setBackground(isViewedBackground)
        } else {
        watchListRecyclerVideoItemSquareBinding.logoBorder.setBackground(newItemBackground)
        val itemCompletedTick: View = watchListRecyclerVideoItemSquareBinding.itemCompletedTick
        Intrinsics.checkNotNullExpressionValue(itemCompletedTick, "itemCompletedTick")
        itemCompletedTick.setVisibility(item.isCompleted() ? 0 : 8)
        val itemLock: View = watchListRecyclerVideoItemSquareBinding.itemLock
        Intrinsics.checkNotNullExpressionValue(itemLock, "itemLock")
        itemLock.setVisibility(item.isAvailable() ? 8 : 0)
        val view: View = watchListRecyclerVideoItemSquareBinding.itemLock
        if (item.getType() == WatchPackItemType.GIFTS) {
        i = R.drawable.list_item_gift_glassy
        } else {
        i = R.drawable.list_item_lock_glassy
        view.setBackgroundResource(i)
    }
    fun WatchListVideoRoundViewHolder(watchListVideoAdapter: WatchListVideoAdapter, binding: WatchListRecyclerVideoItemRoundBinding): public {
        super(binding.getRoot())
        this$0 = watchListVideoAdapter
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
        int i
        val watchListRecyclerVideoItemRoundBinding: WatchListRecyclerVideoItemRoundBinding = binding
        val watchListVideoAdapter: WatchListVideoAdapter = this$0
        val topLineView: ImageView = watchListRecyclerVideoItemRoundBinding.topLineView
        Intrinsics.checkNotNullExpressionValue(topLineView, "topLineView")
        topLineView.setVisibility(getBindingAdapterPosition() == 0 ? 0 : 8)
        val itemImageView: ShapeableImageView = watchListRecyclerVideoItemRoundBinding.itemImageView
        Intrinsics.checkNotNullExpressionValue(itemImageView, "itemImageView")
        DownloadImageTask.execute$default(DownloadImageTask(itemImageView), item.getCoverImage(), null, 2, null)
        itemView.setOnClickListener(View.OnClickListener() {                 override // android.view.View.OnClickListener
        void onClick(View view) {
        WatchListVideoAdapter.WatchListVideoRoundViewHolder.bind$lambda$0$0(WatchListVideoAdapter.this, item, view)
        })
        watchListRecyclerVideoItemRoundBinding.itemTitleView.setText(item.getName())
        watchListRecyclerVideoItemRoundBinding.itemDurationView.setText(item.getDuration())
        if (item.isViewed()) {
        watchListRecyclerVideoItemRoundBinding.logoBorder.setBackground(isViewedBackground)
        } else {
        watchListRecyclerVideoItemRoundBinding.logoBorder.setBackground(newItemBackground)
        watchListRecyclerVideoItemRoundBinding.itemCompletedTick.setVisibility(item.isCompleted() ? 0 : 8)
        watchListRecyclerVideoItemRoundBinding.itemLock.setVisibility(item.isAvailable() ? 8 : 0)
        val view: View = watchListRecyclerVideoItemRoundBinding.itemLock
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
