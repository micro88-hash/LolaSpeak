package com.lolaspeak.lolaspeak.modules.recent.adapters

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.lolaspeak.lolaspeak.databinding.ResentActivityItemViewBinding
import com.lolaspeak.lolaspeak.databinding.ResentGroupItemViewBinding
import com.lolaspeak.lolaspeak.modules.recent.adapters.RecentItemAdapter
import com.lolaspeak.lolaspeak.modules.recent.model.RecentActivityItem
import com.lolaspeak.lolaspeak.modules.recent.model.RecentPeriodKind
import com.lolaspeak.lolaspeak.networking.DownloadImageTask
import kotlin.Unit
import kotlin.jvm.functions.Function1
class RecentItemAdapter {
    private var xi: ,
    private val TYPE_GROUP_ITEM: Int
    private var onItemClicked: Unit>
    fun RecentItemAdapter(onItemClicked: Function1<RecentActivityItem, Unit>): public {
        super(RecentActivityItemDiffCallBack())
        onItemClicked = onItemClicked
    }
    fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        if (viewType == 0) {
        val inflate: ResentActivityItemViewBinding = ResentActivityItemViewBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false)
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)")
        return RecentActivityItemViewHolder(this, inflate)
        val inflate2: ResentGroupItemViewBinding = ResentGroupItemViewBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false)
        Intrinsics.checkNotNullExpressionValue(inflate2, "inflate(...)")
        return RecentGroupItemViewHolder(this, inflate2)
    }
    fun onBindViewHolder(holder: ViewHolder, position: Int): Unit {
        val item: RecentActivityItem = getItem(position)
        if (holder instanceof RecentActivityItemViewHolder) {
        Intrinsics.checkNotNull(item)
        ((RecentActivityItemViewHolder) holder).bind(item)
        } else if (holder instanceof RecentGroupItemViewHolder) {
        ((RecentGroupItemViewHolder) holder).bind(item.getDateGroup())
    }
    fun getItemViewType(position: Int): Int {
        return getCurrentList().get(position).isDateItem() ? 1 : 0
    }
    fun RecentGroupItemViewHolder(recentItemAdapter: RecentItemAdapter, binding: ResentGroupItemViewBinding): public {
        super(binding.getRoot())
        this$0 = recentItemAdapter
        binding = binding
    }
    fun bind(item: RecentPeriodKind): Unit {
        if (item != null && item.getLabelResId() != 0) {
        binding.nameTextView.setText(item.getLabelResId())
        } else {
        binding.nameTextView.setText("")
    }
    fun RecentActivityItemViewHolder(recentItemAdapter: RecentItemAdapter, binding: ResentActivityItemViewBinding): public {
        super(binding.getRoot())
        this$0 = recentItemAdapter
        binding = binding
    }
    fun bind(item: RecentActivityItem): Unit {
        val view: View = itemView
        val recentItemAdapter: RecentItemAdapter = this$0
        view.setOnClickListener(View.OnClickListener() {                 override // android.view.View.OnClickListener
        void onClick(View view2) {
        RecentItemAdapter.RecentActivityItemViewHolder.bind$lambda$0(RecentItemAdapter.this, item, view2)
        })
        val resentActivityItemViewBinding: ResentActivityItemViewBinding = binding
        val itemImageView: ImageView = resentActivityItemViewBinding.itemImageView
        Intrinsics.checkNotNullExpressionValue(itemImageView, "itemImageView")
        DownloadImageTask.execute$default(DownloadImageTask(itemImageView), item.getImageUrl(), null, 2, null)
        val itemLock: View = resentActivityItemViewBinding.itemLock
        Intrinsics.checkNotNullExpressionValue(itemLock, "itemLock")
        itemLock.setVisibility(!item.getAvailable() ? 0 : 8)
        if (item.getKind() != null && item.getKind().getLabelResId() != 0) {
        resentActivityItemViewBinding.contentTypeView.setText(item.getKind().getLabelResId())
        if (item.getName().length() > 0) {
        resentActivityItemViewBinding.nameTextView.setText(item.getName())
        } else if (item.getNameResId() != 0) {
        resentActivityItemViewBinding.nameTextView.setText(item.getNameResId())
        } else {
        resentActivityItemViewBinding.nameTextView.setText("")
        if (item.getHeader().length() > 0) {
        resentActivityItemViewBinding.headerTextView.setText(item.getHeader())
        } else if (item.getHeaderResId() != 0) {
        resentActivityItemViewBinding.headerTextView.setText(item.getHeaderResId())
        } else {
        resentActivityItemViewBinding.headerTextView.setText("")
    }
    private var d2: ,
    private var k: ,
    fun areContentsTheSame(oldItem: RecentActivityItem, newItem: RecentActivityItem): Boolean {
        return Intrinsics.areEqual(oldItem, newItem)
    }
}
