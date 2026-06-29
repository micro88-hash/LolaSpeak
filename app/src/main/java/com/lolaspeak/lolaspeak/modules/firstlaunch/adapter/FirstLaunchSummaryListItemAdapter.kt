package com.lolaspeak.lolaspeak.modules.firstlaunch.adapter

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.lolaspeak.lolaspeak.databinding.FirstLaunchSummaryListItemMatchParentBinding
import com.lolaspeak.lolaspeak.databinding.FirstLaunchSummaryListItemWrapContentBinding
import com.lolaspeak.lolaspeak.modules.firstlaunch.model.FirstLaunchSummaryListItem
import com.lolaspeak.lolaspeak.networking.DownloadImageTask
class FirstLaunchSummaryListItemAdapter {
    private var xi: ,
    private val ITEM_TYPE_WRAP_CONTENT: Int
    private val itemsMatchParentWidth: Boolean
    fun FirstLaunchSummaryListItemAdapter(z: Boolean): public {
        super(ItemDiffCallBack())
        itemsMatchParentWidth = z
    }
    fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val from: LayoutInflater = LayoutInflater.from(parent.getContext())
        if (viewType == 0) {
        val inflate: FirstLaunchSummaryListItemMatchParentBinding = FirstLaunchSummaryListItemMatchParentBinding.inflate(from, parent, false)
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)")
        return SummaryItemMatchParentViewHolder(this, inflate)
        val inflate2: FirstLaunchSummaryListItemWrapContentBinding = FirstLaunchSummaryListItemWrapContentBinding.inflate(from, parent, false)
        Intrinsics.checkNotNullExpressionValue(inflate2, "inflate(...)")
        return SummaryItemWrapContentViewHolder(inflate2)
    }
    fun onBindViewHolder(holder: ViewHolder, position: Int): Unit {
        val item: FirstLaunchSummaryListItem = getItem(position)
        if (holder instanceof SummaryItemMatchParentViewHolder) {
        Intrinsics.checkNotNull(item)
        ((SummaryItemMatchParentViewHolder) holder).bind(item)
        } else if (holder instanceof SummaryItemWrapContentViewHolder) {
        Intrinsics.checkNotNull(item)
        ((SummaryItemWrapContentViewHolder) holder).bind(item)
    }
    fun getItemViewType(position: Int): Int {
        return !itemsMatchParentWidth ? 1 : 0
    }
    fun SummaryItemMatchParentViewHolder(firstLaunchSummaryListItemAdapter: FirstLaunchSummaryListItemAdapter, binding: FirstLaunchSummaryListItemMatchParentBinding): public {
        super(binding.getRoot())
        this$0 = firstLaunchSummaryListItemAdapter
        binding = binding
    }
    fun bind(item: FirstLaunchSummaryListItem): Unit {
        val itemIcon: ImageView = binding.itemIcon
        Intrinsics.checkNotNullExpressionValue(itemIcon, "itemIcon")
        DownloadImageTask.execute$default(DownloadImageTask(itemIcon), item.getIcon(), false, null, 4, null)
        binding.itemTitle.setText(item.getTitle())
        val bottomLine: View = binding.bottomLine
        Intrinsics.checkNotNullExpressionValue(bottomLine, "bottomLine")
        bottomLine.setVisibility(getBindingAdapterPosition() != this$0.getItemCount() - 1 ? 0 : 8)
    }
    fun SummaryItemWrapContentViewHolder(binding: FirstLaunchSummaryListItemWrapContentBinding): public {
        super(binding.getRoot())
        binding = binding
    }
    fun bind(item: FirstLaunchSummaryListItem): Unit {
        val itemIcon: ImageView = binding.itemIcon
        Intrinsics.checkNotNullExpressionValue(itemIcon, "itemIcon")
        DownloadImageTask.execute$default(DownloadImageTask(itemIcon), item.getIcon(), false, null, 4, null)
        binding.itemTitle.setText(item.getTitle())
    }
    private var d2: ,
    private var k: ,
    fun areContentsTheSame(oldItem: FirstLaunchSummaryListItem, newItem: FirstLaunchSummaryListItem): Boolean {
        return Intrinsics.areEqual(oldItem, newItem)
    }
}
