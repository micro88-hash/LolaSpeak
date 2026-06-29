package com.lolaspeak.lolaspeak.modules.studybuddyreward.adapters

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.lolaspeak.lolaspeak.databinding.StudyBuddyResultItemBinding
import com.lolaspeak.lolaspeak.modules.studybuddyreward.model.StudyBuddyResultItem
class StudyBuddyResultItemAdapter {
    private var xi: ,
    fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val inflate: StudyBuddyResultItemBinding = StudyBuddyResultItemBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false)
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)")
        return ItemViewHolder(inflate)
    }
    fun onBindViewHolder(holder: ViewHolder, position: Int): Unit {
        val item: StudyBuddyResultItem = getItem(position)
        Intrinsics.checkNotNull(item)
        ((ItemViewHolder) holder).bind(item)
    }
    fun ItemViewHolder(binding: StudyBuddyResultItemBinding): public {
        super(binding.getRoot())
        binding = binding
    }
    fun bind(item: StudyBuddyResultItem): Unit {
        binding.textView.setText(item.getText())
    }
    private var d2: ,
    private var k: ,
    fun areContentsTheSame(oldItem: StudyBuddyResultItem, newItem: StudyBuddyResultItem): Boolean {
        return Intrinsics.areEqual(oldItem, newItem)
    }
}
