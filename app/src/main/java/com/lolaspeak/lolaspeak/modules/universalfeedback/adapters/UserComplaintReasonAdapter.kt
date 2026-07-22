package com.lolaspeak.lolaspeak.modules.universalfeedback.adapters

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.lolaspeak.lolaspeak.R
import com.lolaspeak.lolaspeak.databinding.CancelSubscriptionItemBinding
import com.lolaspeak.lolaspeak.modules.universalfeedback.model.UserComplaintReasonItem

class UserComplaintReasonAdapter(
    private val onItemSelected: (UserComplaintReasonItem) -> Unit
) : ListAdapter<UserComplaintReasonItem, RecyclerView.ViewHolder>(CancelSubscriptionItemDiffCallBack()) {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): RecyclerView.ViewHolder {
        val binding = CancelSubscriptionItemBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return CancelSubscriptionItemViewHolder(binding)
    }

    override fun onBindViewHolder(holder: RecyclerView.ViewHolder, position: Int) {
        val item = getItem(position)
        (holder as CancelSubscriptionItemViewHolder).bind(item)
    }

    private inner class CancelSubscriptionItemViewHolder(
        private val binding: CancelSubscriptionItemBinding
    ) : RecyclerView.ViewHolder(binding.root) {

        fun bind(item: UserComplaintReasonItem) {
            itemView.setOnClickListener {
                onItemSelected(item)
            }
            binding.topLineView.visibility =
                if (bindingAdapterPosition == 0) View.VISIBLE else View.GONE
            if (item.isSelected) {
                binding.itemIcon.setImageResource(R.drawable.list_icon_multiselect_selected_32)
            } else {
                binding.itemIcon.setImageResource(R.drawable.list_icon_multiselect_unselected_32)
            }
            binding.titleTextView.setText(item.reason.title)
        }
    }

    private class CancelSubscriptionItemDiffCallBack : DiffUtil.ItemCallback<UserComplaintReasonItem>() {
        override fun areItemsTheSame(
            oldItem: UserComplaintReasonItem,
            newItem: UserComplaintReasonItem
        ): Boolean {
            return oldItem.reason == newItem.reason
        }

        override fun areContentsTheSame(
            oldItem: UserComplaintReasonItem,
            newItem: UserComplaintReasonItem
        ): Boolean {
            return oldItem == newItem
        }
    }
}
