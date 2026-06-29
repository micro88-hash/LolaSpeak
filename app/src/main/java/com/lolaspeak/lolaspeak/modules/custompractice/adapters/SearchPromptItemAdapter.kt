package com.lolaspeak.lolaspeak.modules.custompractice.adapters

import android.content.Context
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.lolaspeak.lolaspeak.R
import com.lolaspeak.lolaspeak.databinding.SpeakSearchPromptImageItemBinding
import com.lolaspeak.lolaspeak.databinding.SpeakSearchPromptTextItemBinding
import com.lolaspeak.lolaspeak.extensions.StringExtKt
import com.lolaspeak.lolaspeak.helpers.UIHelper
import com.lolaspeak.lolaspeak.modules.custompractice.adapters.SearchPromptItemAdapter
import com.lolaspeak.lolaspeak.modules.custompractice.model.AiContentDisplayData
import com.lolaspeak.lolaspeak.modules.custompractice.model.AiContentType
import com.lolaspeak.lolaspeak.modules.custompractice.model.SearchPromptItem
import com.lolaspeak.lolaspeak.networking.DownloadImageTask
import kotlin.Unit
import kotlin.jvm.functions.Function1
class SearchPromptItemAdapter {
    private var xi: ,
    private val TYPE_PROMPT_ITEM: Int
    private var onItemClicked: Unit>
    fun SearchPromptItemAdapter(onItemClicked: Function1<SearchPromptItem, Unit>): public {
        super(ItemDiffCallBack())
        onItemClicked = onItemClicked
    }
    fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val from: LayoutInflater = LayoutInflater.from(parent.getContext())
        if (viewType == 0) {
        val inflate: SpeakSearchPromptImageItemBinding = SpeakSearchPromptImageItemBinding.inflate(from, parent, false)
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)")
        return SpeakSearchPromptImageItemViewHolder(this, inflate)
        val inflate2: SpeakSearchPromptTextItemBinding = SpeakSearchPromptTextItemBinding.inflate(from, parent, false)
        Intrinsics.checkNotNullExpressionValue(inflate2, "inflate(...)")
        return SpeakSearchPromptTextItemViewHolder(this, inflate2)
    }
    fun onBindViewHolder(holder: ViewHolder, position: Int): Unit {
        val item: SearchPromptItem = getItem(position)
        if (holder instanceof SpeakSearchPromptImageItemViewHolder) {
        Intrinsics.checkNotNull(item)
        ((SpeakSearchPromptImageItemViewHolder) holder).bind(item)
        } else if (holder instanceof SpeakSearchPromptTextItemViewHolder) {
        Intrinsics.checkNotNull(item)
        ((SpeakSearchPromptTextItemViewHolder) holder).bind(item)
    }
    fun getItemViewType(position: Int): Int {
        return !getCurrentList().get(position).isContentItem() ? 1 : 0
    }
    fun SpeakSearchPromptImageItemViewHolder(searchPromptItemAdapter: SearchPromptItemAdapter, binding: SpeakSearchPromptImageItemBinding): public {
        super(binding.getRoot())
        this$0 = searchPromptItemAdapter
        binding = binding
    }
    fun SpeakSearchPromptTextItemViewHolder(searchPromptItemAdapter: SearchPromptItemAdapter, binding: SpeakSearchPromptTextItemBinding): public {
        super(binding.getRoot())
        this$0 = searchPromptItemAdapter
        binding = binding
    }
    fun bind(item: SearchPromptItem): Unit {
        val view: View = itemView
        val searchPromptItemAdapter: SearchPromptItemAdapter = this$0
        view.setOnClickListener(View.OnClickListener() {                 override // android.view.View.OnClickListener
        void onClick(View view2) {
        SearchPromptItemAdapter.SpeakSearchPromptTextItemViewHolder.bind$lambda$0(SearchPromptItemAdapter.this, item, view2)
        })
        binding.promptTextView.setText(StringExtKt.getSplitInTwoLines(item.getPromptText()))
    }
    private var d2: ,
    private var k: ,
    fun areContentsTheSame(oldItem: SearchPromptItem, newItem: SearchPromptItem): Boolean {
        return Intrinsics.areEqual(oldItem, newItem)
    }
}
