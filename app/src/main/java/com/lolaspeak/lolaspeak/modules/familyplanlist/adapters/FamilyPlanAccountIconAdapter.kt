package com.lolaspeak.lolaspeak.modules.familyplanlist.adapters

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.lolaspeak.lolaspeak.R
import com.lolaspeak.lolaspeak.databinding.FamilyPlanAccountIconBinding
import com.lolaspeak.lolaspeak.modules.familyplanlist.model.FamilyPlanAccountIcon
import com.lolaspeak.lolaspeak.networking.model.familyplan.FamilyPlanAccountState

class FamilyPlanAccountIconAdapter :
    ListAdapter<FamilyPlanAccountIcon, RecyclerView.ViewHolder>(ItemDiffCallBack()) {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): RecyclerView.ViewHolder {
        val binding = FamilyPlanAccountIconBinding.inflate(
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
        private val binding: FamilyPlanAccountIconBinding
    ) : RecyclerView.ViewHolder(binding.root) {

        fun bind(item: FamilyPlanAccountIcon) {
            val drawableRes = when (item.state) {
                FamilyPlanAccountState.INVITED -> R.drawable.ic_plan_invited
                FamilyPlanAccountState.ACTIVATED -> R.drawable.ic_plan_activated
                null -> R.drawable.ic_plan_available
            }
            binding.root.setBackgroundResource(drawableRes)
        }
    }

    private class ItemDiffCallBack : DiffUtil.ItemCallback<FamilyPlanAccountIcon>() {
        override fun areItemsTheSame(
            oldItem: FamilyPlanAccountIcon,
            newItem: FamilyPlanAccountIcon
        ): Boolean {
            return oldItem.state == newItem.state
        }

        override fun areContentsTheSame(
            oldItem: FamilyPlanAccountIcon,
            newItem: FamilyPlanAccountIcon
        ): Boolean {
            return oldItem == newItem
        }
    }
}
