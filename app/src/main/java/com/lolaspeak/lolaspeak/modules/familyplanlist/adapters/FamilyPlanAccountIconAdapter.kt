package com.lolaspeak.lolaspeak.modules.familyplanlist.adapters

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.lolaspeak.lolaspeak.R
import com.lolaspeak.lolaspeak.databinding.FamilyPlanAccountIconBinding
import com.lolaspeak.lolaspeak.modules.familyplanlist.model.FamilyPlanAccountIcon
import com.lolaspeak.lolaspeak.networking.model.familyplan.FamilyPlanAccountState
import kotlin.NoWhenBranchMatchedException
class FamilyPlanAccountIconAdapter {
    private var xi: ,
    fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val inflate: FamilyPlanAccountIconBinding = FamilyPlanAccountIconBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false)
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)")
        return ItemViewHolder(this, inflate)
    }
    fun onBindViewHolder(holder: ViewHolder, position: Int): Unit {
        val item: FamilyPlanAccountIcon = getItem(position)
        Intrinsics.checkNotNull(item)
        ((ItemViewHolder) holder).bind(item)
    }
    fun ItemViewHolder(familyPlanAccountIconAdapter: FamilyPlanAccountIconAdapter, binding: FamilyPlanAccountIconBinding): public {
        super(binding.getRoot())
        this$0 = familyPlanAccountIconAdapter
        binding = binding
    }
    fun bind(item: FamilyPlanAccountIcon): Unit {
        int i
        val root: View = binding.getRoot()
        val state: FamilyPlanAccountState = item.getState()
        val i2: Int = state == null ? -1 : WhenMappings.$EnumSwitchMapping$0[state.ordinal()]
        if (i2 == -1) {
        i = R.drawable.ic_plan_available
        } else if (i2 == 1) {
        i = R.drawable.ic_plan_invited
        } else {
        if (i2 != 2) {
        throw NoWhenBranchMatchedException()
        i = R.drawable.ic_plan_activated
        root.setBackgroundResource(i)
    }
    private var d2: ,
    private var k: ,
    fun areContentsTheSame(oldItem: FamilyPlanAccountIcon, newItem: FamilyPlanAccountIcon): Boolean {
        return Intrinsics.areEqual(oldItem, newItem)
    }
    private var iArr: Array<Int>
    private var iArr: Array<Int>
}
