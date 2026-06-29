package com.lolaspeak.lolaspeak.modules.universalfeedback.adapters

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.lolaspeak.lolaspeak.R
import com.lolaspeak.lolaspeak.databinding.CancelSubscriptionItemBinding
import com.lolaspeak.lolaspeak.modules.universalfeedback.adapters.UserComplaintReasonAdapter
import com.lolaspeak.lolaspeak.modules.universalfeedback.model.UserComplaintReasonItem
import kotlin.Unit
import kotlin.jvm.functions.Function1
class UserComplaintReasonAdapter {
    private var k: ,
    fun UserComplaintReasonAdapter(onItemSelected: Function1<UserComplaintReasonItem, Unit>): public {
        super(CancelSubscriptionItemDiffCallBack())
        onItemSelected = onItemSelected
    }
    fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val inflate: CancelSubscriptionItemBinding = CancelSubscriptionItemBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false)
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)")
        return CancelSubscriptionItemViewHolder(this, inflate)
    }
    fun onBindViewHolder(holder: ViewHolder, position: Int): Unit {
        val item: UserComplaintReasonItem = getItem(position)
        Intrinsics.checkNotNull(item)
        ((CancelSubscriptionItemViewHolder) holder).bind(item)
    }
    fun CancelSubscriptionItemViewHolder(userComplaintReasonAdapter: UserComplaintReasonAdapter, binding: CancelSubscriptionItemBinding): public {
        super(binding.getRoot())
        this$0 = userComplaintReasonAdapter
        binding = binding
    }
    fun bind(item: UserComplaintReasonItem): Unit {
        val view: View = itemView
        val userComplaintReasonAdapter: UserComplaintReasonAdapter = this$0
        view.setOnClickListener(View.OnClickListener() {                 override // android.view.View.OnClickListener
        void onClick(View view2) {
        UserComplaintReasonAdapter.CancelSubscriptionItemViewHolder.bind$lambda$0(UserComplaintReasonAdapter.this, item, view2)
        })
        binding.topLineView.setVisibility(getBindingAdapterPosition() == 0 ? 0 : 8)
        if (item.isSelected()) {
        binding.itemIcon.setImageResource(R.drawable.list_icon_multiselect_selected_32)
        } else {
        binding.itemIcon.setImageResource(R.drawable.list_icon_multiselect_unselected_32)
        binding.titleTextView.setText(item.getReason().getTitle())
    }
    private var d2: ,
    private var k: ,
    fun areContentsTheSame(oldItem: UserComplaintReasonItem, newItem: UserComplaintReasonItem): Boolean {
        return Intrinsics.areEqual(oldItem, newItem)
    }
}
