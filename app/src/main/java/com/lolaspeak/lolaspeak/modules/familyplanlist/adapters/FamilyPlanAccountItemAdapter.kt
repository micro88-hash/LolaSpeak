package com.lolaspeak.lolaspeak.modules.familyplanlist.adapters

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.lolaspeak.lolaspeak.R
import com.lolaspeak.lolaspeak.databinding.FamilyPlanAccountItemBinding
import com.lolaspeak.lolaspeak.networking.model.familyplan.FamilyPlanAccount
import com.lolaspeak.lolaspeak.networking.model.familyplan.FamilyPlanAccountState

class FamilyPlanAccountItemAdapter(
    private val onDeleteClicked: (item: FamilyPlanAccount) -> Unit
) : ListAdapter<FamilyPlanAccount, RecyclerView.ViewHolder>(ItemDiffCallBack()) {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): RecyclerView.ViewHolder {
        val binding = FamilyPlanAccountItemBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return ItemViewHolder(binding)
    }

    override fun onBindViewHolder(holder: RecyclerView.ViewHolder, position: Int) {
        val item = getItem(position)
        (holder as ItemViewHolder).bind(item)
    }

    private inner class ItemViewHolder(
        private val binding: FamilyPlanAccountItemBinding
    ) : RecyclerView.ViewHolder(binding.root) {

        fun bind(item: FamilyPlanAccount) {
            val context = itemView.context ?: return
            binding.buttonDelete.setOnClickListener {
                onDeleteClicked(item)
            }
            binding.itemContainer.setOnClickListener {
                binding.root.openEndMenu(true)
            }
            binding.topLineView.visibility =
                if (bindingAdapterPosition == 0) View.VISIBLE else View.GONE
            binding.accountEmail.text = item.email
            when (item.state) {
                FamilyPlanAccountState.INVITED -> {
                    binding.accountStatus.text =
                        context.getString(R.string.settings_family_members_state_invited)
                    binding.accountStatus.setTextColor(context.getColor(R.color.warnings_yellow))
                }
                FamilyPlanAccountState.ACTIVATED -> {
                    binding.accountStatus.text =
                        context.getString(R.string.settings_family_members_state_activated)
                    binding.accountStatus.setTextColor(context.getColor(R.color.warnings_green))
                }
            }
        }
    }

    private class ItemDiffCallBack : DiffUtil.ItemCallback<FamilyPlanAccount>() {
        override fun areItemsTheSame(
            oldItem: FamilyPlanAccount,
            newItem: FamilyPlanAccount
        ): Boolean {
            return oldItem.id == newItem.id
        }

        override fun areContentsTheSame(
            oldItem: FamilyPlanAccount,
            newItem: FamilyPlanAccount
        ): Boolean {
            return oldItem == newItem
        }
    }
}
