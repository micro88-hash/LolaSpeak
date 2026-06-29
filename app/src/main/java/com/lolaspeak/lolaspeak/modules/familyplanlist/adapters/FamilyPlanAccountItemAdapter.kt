package com.lolaspeak.lolaspeak.modules.familyplanlist.adapters

import android.content.Context
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.lolaspeak.lolaspeak.R
import com.lolaspeak.lolaspeak.databinding.FamilyPlanAccountItemBinding
import com.lolaspeak.lolaspeak.modules.familyplanlist.adapters.FamilyPlanAccountItemAdapter
import com.lolaspeak.lolaspeak.networking.model.familyplan.FamilyPlanAccount
import com.lolaspeak.lolaspeak.networking.model.familyplan.FamilyPlanAccountState
import kotlin.NoWhenBranchMatchedException
import kotlin.Unit
import kotlin.jvm.functions.Function1
class FamilyPlanAccountItemAdapter {
    private var k: ,
    fun FamilyPlanAccountItemAdapter(onDeleteClicked: Function1<FamilyPlanAccount, Unit>): public {
        super(ItemDiffCallBack())
        onDeleteClicked = onDeleteClicked
    }
    fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val inflate: FamilyPlanAccountItemBinding = FamilyPlanAccountItemBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false)
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)")
        return ItemViewHolder(this, inflate)
    }
    fun onBindViewHolder(holder: ViewHolder, position: Int): Unit {
        val item: FamilyPlanAccount = getItem(position)
        Intrinsics.checkNotNull(item)
        ((ItemViewHolder) holder).bind(item)
    }
    fun ItemViewHolder(familyPlanAccountItemAdapter: FamilyPlanAccountItemAdapter, binding: FamilyPlanAccountItemBinding): public {
        super(binding.getRoot())
        this$0 = familyPlanAccountItemAdapter
        binding = binding
    }
    fun bind(item: FamilyPlanAccount): Unit {
        val context: Context = itemView.getContext()
        if (context == null) {
        return
        val familyPlanAccountItemBinding: FamilyPlanAccountItemBinding = binding
        val familyPlanAccountItemAdapter: FamilyPlanAccountItemAdapter = this$0
        familyPlanAccountItemBinding.buttonDelete.setOnClickListener(View.OnClickListener() {                 override // android.view.View.OnClickListener
        void onClick(View view) {
        FamilyPlanAccountItemAdapter.ItemViewHolder.bind$lambda$0$0(FamilyPlanAccountItemAdapter.this, item, view)
        })
        familyPlanAccountItemBinding.itemContainer.setOnClickListener(View.OnClickListener() {                 override // android.view.View.OnClickListener
        void onClick(View view) {
        FamilyPlanAccountItemAdapter.ItemViewHolder.bind$lambda$0$1(FamilyPlanAccountItemBinding.this, view)
        })
        familyPlanAccountItemBinding.topLineView.setVisibility(getBindingAdapterPosition() == 0 ? 0 : 8)
        familyPlanAccountItemBinding.accountEmail.setText(item.getEmail())
        val i: Int = WhenMappings.$EnumSwitchMapping$0[item.getState().ordinal()]
        if (i == 1) {
        familyPlanAccountItemBinding.accountStatus.setText(context.getString(R.string.settings_family_members_state_invited))
        familyPlanAccountItemBinding.accountStatus.setTextColor(context.getColor(R.color.warnings_yellow))
        } else {
        if (i != 2) {
        throw NoWhenBranchMatchedException()
        familyPlanAccountItemBinding.accountStatus.setText(context.getString(R.string.settings_family_members_state_activated))
        familyPlanAccountItemBinding.accountStatus.setTextColor(context.getColor(R.color.warnings_green))
    }
    private var d2: ,
    private var k: ,
    fun areContentsTheSame(oldItem: FamilyPlanAccount, newItem: FamilyPlanAccount): Boolean {
        return Intrinsics.areEqual(oldItem, newItem)
    }
    private var iArr: Array<Int>
    private var iArr: Array<Int>
}
