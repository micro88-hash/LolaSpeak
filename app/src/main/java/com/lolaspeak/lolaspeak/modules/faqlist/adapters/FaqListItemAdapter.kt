package com.lolaspeak.lolaspeak.modules.faqlist.adapters

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.LinearLayout
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.lolaspeak.lolaspeak.databinding.FaqListItemBinding
import com.lolaspeak.lolaspeak.modules.faqlist.adapters.FaqListItemAdapter
import com.lolaspeak.lolaspeak.networking.model.faq.FaqItem
import kotlin.Unit
import kotlin.jvm.functions.Function1
class FaqListItemAdapter {
    private var xi: ,
    fun FaqListItemAdapter(onItemClicked: Function1<FaqItem, Unit>): public {
        super(FaqItemDiffCallBack())
        onItemClicked = onItemClicked
    }
    fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val inflate: FaqListItemBinding = FaqListItemBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false)
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)")
        return FaqItemViewHolder(this, inflate)
    }
    fun onBindViewHolder(holder: ViewHolder, position: Int): Unit {
        val item: FaqItem = getItem(position)
        Intrinsics.checkNotNull(item)
        ((FaqItemViewHolder) holder).bind(item)
    }
    fun FaqItemViewHolder(faqListItemAdapter: FaqListItemAdapter, binding: FaqListItemBinding): public {
        super(binding.getRoot())
        this$0 = faqListItemAdapter
        binding = binding
    }
    fun bind(item: FaqItem): Unit {
        val root: LinearLayout = binding.getRoot()
        val faqListItemAdapter: FaqListItemAdapter = this$0
        root.setOnClickListener(View.OnClickListener() {                 override // android.view.View.OnClickListener
        void onClick(View view) {
        FaqListItemAdapter.FaqItemViewHolder.bind$lambda$0(FaqListItemAdapter.this, item, view)
        })
        val topLine: ImageView = binding.topLine
        Intrinsics.checkNotNullExpressionValue(topLine, "topLine")
        topLine.setVisibility(getBindingAdapterPosition() == 0 ? 0 : 8)
        binding.buttonLabel.setText(item.getName())
    }
    private var d2: ,
    private var k: ,
    fun areContentsTheSame(oldItem: FaqItem, newItem: FaqItem): Boolean {
        return Intrinsics.areEqual(oldItem, newItem)
    }
}
