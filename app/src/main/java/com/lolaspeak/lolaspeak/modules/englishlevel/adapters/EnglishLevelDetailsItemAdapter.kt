package com.lolaspeak.lolaspeak.modules.englishlevel.adapters

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.lolaspeak.lolaspeak.databinding.EnglishLevelDetailsItemBinding
import com.lolaspeak.lolaspeak.modules.englishlevel.adapters.EnglishLevelDetailsItemAdapter
import com.lolaspeak.lolaspeak.modules.englishlevel.model.EnglishLevelDetailsItem
class EnglishLevelDetailsItemAdapter : ListAdapter<EnglishLevelDetailsItem, ViewHolder> {
    private var xi: ,
    fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val inflate: EnglishLevelDetailsItemBinding = EnglishLevelDetailsItemBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false)
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)")
        return ViewHolder(this, inflate)
    }
    fun onBindViewHolder(holder: ViewHolder, position: Int): Unit {
        val item: EnglishLevelDetailsItem = getItem(position)
        Intrinsics.checkNotNull(item)
        holder.bind(item)
    }
    fun ViewHolder(englishLevelDetailsItemAdapter: EnglishLevelDetailsItemAdapter, binding: EnglishLevelDetailsItemBinding): public {
        super(binding.getRoot())
        this$0 = englishLevelDetailsItemAdapter
        binding = binding
    }
    fun bind(item: EnglishLevelDetailsItem): Unit {
        val englishLevelDetailsItemBinding: EnglishLevelDetailsItemBinding = binding
        englishLevelDetailsItemBinding.itemTextView.setText(item.getTextResId())
        englishLevelDetailsItemBinding.itemAnimation.setAnimation(item.getAnimation().getSource())
        englishLevelDetailsItemBinding.getRoot().postDelayed(Runnable() {                 override // java.lang.Runnable
        void run() {
        EnglishLevelDetailsItemAdapter.ViewHolder.bind$lambda$0$0(EnglishLevelDetailsItemBinding.this)
        }, (getBindingAdapterPosition() * 1500) + 200)
    }
    fun Runnable(): new {
        override // java.lang.Runnable
        void run() {
        EnglishLevelDetailsItemAdapter.ViewHolder.bind$lambda$0$0$0(EnglishLevelDetailsItemBinding.this)
    }
    private var d2: ,
    private var k: ,
    fun areContentsTheSame(oldItem: EnglishLevelDetailsItem, newItem: EnglishLevelDetailsItem): Boolean {
        return Intrinsics.areEqual(oldItem, newItem)
    }
}
