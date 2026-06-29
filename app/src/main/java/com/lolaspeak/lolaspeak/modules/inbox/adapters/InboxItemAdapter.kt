package com.lolaspeak.lolaspeak.modules.inbox.adapters

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.lolaspeak.lolaspeak.databinding.InboxItemViewBinding
import com.lolaspeak.lolaspeak.modules.inbox.adapters.InboxItemAdapter
import com.lolaspeak.lolaspeak.modules.inbox.model.InboxItem
import com.lolaspeak.lolaspeak.networking.DownloadImageTask
import kotlin.Unit
import kotlin.jvm.functions.Function1
class InboxItemAdapter {
    private var xi: ,
    fun InboxItemAdapter(onItemClicked: Function1<InboxItem, Unit>): public {
        super(InboxItemDiffCallBack())
        onItemClicked = onItemClicked
    }
    fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val inflate: InboxItemViewBinding = InboxItemViewBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false)
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)")
        return InboxActivityItemViewHolder(this, inflate)
    }
    fun onBindViewHolder(holder: ViewHolder, position: Int): Unit {
        val item: InboxItem = getItem(position)
        Intrinsics.checkNotNull(item)
        ((InboxActivityItemViewHolder) holder).bind(item)
    }
    fun InboxActivityItemViewHolder(inboxItemAdapter: InboxItemAdapter, binding: InboxItemViewBinding): public {
        super(binding.getRoot())
        this$0 = inboxItemAdapter
        binding = binding
    }
    fun bind(item: InboxItem): Unit {
        val view: View = itemView
        val inboxItemAdapter: InboxItemAdapter = this$0
        view.setOnClickListener(View.OnClickListener() {                 override // android.view.View.OnClickListener
        void onClick(View view2) {
        InboxItemAdapter.InboxActivityItemViewHolder.bind$lambda$0(InboxItemAdapter.this, item, view2)
        })
        val inboxItemViewBinding: InboxItemViewBinding = binding
        val itemImageView: ImageView = inboxItemViewBinding.itemImageView
        Intrinsics.checkNotNullExpressionValue(itemImageView, "itemImageView")
        DownloadImageTask.execute$default(DownloadImageTask(itemImageView), item.getImageUrl(), null, 2, null)
        inboxItemViewBinding.topLine.setVisibility(getBindingAdapterPosition() == 0 ? 0 : 8)
        inboxItemViewBinding.redDotIcon.setVisibility(item.isViewed() ? 8 : 0)
        if (item.getTitle().length() > 0) {
        inboxItemViewBinding.titleView.setText(item.getTitle())
        inboxItemViewBinding.titleView.setVisibility(0)
        } else {
        inboxItemViewBinding.titleView.setVisibility(8)
        if (item.getDescription().length() > 0) {
        inboxItemViewBinding.descriptionView.setText(item.getDescription())
        inboxItemViewBinding.descriptionView.setVisibility(0)
        } else {
        inboxItemViewBinding.descriptionView.setVisibility(8)
    }
    private var d2: ,
    private var k: ,
    fun areContentsTheSame(oldItem: InboxItem, newItem: InboxItem): Boolean {
        return Intrinsics.areEqual(oldItem, newItem)
    }
}
