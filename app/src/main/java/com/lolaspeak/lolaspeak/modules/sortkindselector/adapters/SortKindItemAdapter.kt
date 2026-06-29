package com.lolaspeak.lolaspeak.modules.sortkindselector.adapters

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.lolaspeak.lolaspeak.databinding.SortKindItemBinding
import com.lolaspeak.lolaspeak.extensions.ViewExtKt
import com.lolaspeak.lolaspeak.modules.sortkindselector.adapters.SortKindItemAdapter
import com.lolaspeak.lolaspeak.modules.sortkindselector.model.SortKind
import com.lolaspeak.lolaspeak.modules.sortkindselector.model.SortKindItem
import kotlin.Unit
import kotlin.jvm.functions.Function1
class SortKindItemAdapter {
    private var k: ,
    fun SortKindItemAdapter(onSortKindSelected: Function1<SortKind, Unit>): public {
        super(SortKindItemDiffCallBack())
        onSortKindSelected = onSortKindSelected
    }
    fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val inflate: SortKindItemBinding = SortKindItemBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false)
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)")
        return SortKindItemViewHolder(this, inflate)
    }
    fun onBindViewHolder(holder: ViewHolder, position: Int): Unit {
        val item: SortKindItem = getItem(position)
        Intrinsics.checkNotNull(item)
        ((SortKindItemViewHolder) holder).bind(item)
    }
    fun SortKindItemViewHolder(sortKindItemAdapter: SortKindItemAdapter, binding: SortKindItemBinding): public {
        super(binding.getRoot())
        this$0 = sortKindItemAdapter
        binding = binding
    }
    fun bind(item: SortKindItem): Unit {
        val view: View = itemView
        val sortKindItemAdapter: SortKindItemAdapter = this$0
        view.setOnClickListener(View.OnClickListener() {                 override // android.view.View.OnClickListener
        void onClick(View view2) {
        SortKindItemAdapter.SortKindItemViewHolder.bind$lambda$0(SortKindItemAdapter.SortKindItemViewHolder.this, sortKindItemAdapter, item, view2)
        })
        binding.bottomLineView.setVisibility(getBindingAdapterPosition() == this$0.getItemCount() + (-1) ? 8 : 0)
        binding.sortIcon.setImageResource(item.getKind().getIconRes())
        binding.sortTitle.setText(item.getKind().getTitleRes())
        binding.isSelectedTick.setVisibility(item.isSelected() ? 0 : 4)
    }
    private var itemView: View
    private var d2: ,
    private var k: ,
    fun areContentsTheSame(oldItem: SortKindItem, newItem: SortKindItem): Boolean {
        return Intrinsics.areEqual(oldItem, newItem)
    }
}
