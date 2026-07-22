package com.lolaspeak.lolaspeak.modules.inbox.adapters

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.lolaspeak.lolaspeak.databinding.InboxRecyclerHeaderBinding

class InboxHeaderAdapter(
    private val onCloseClickListener: () -> Unit
) : RecyclerView.Adapter<RecyclerView.ViewHolder>() {

    override fun getItemCount(): Int = 1

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): RecyclerView.ViewHolder {
        val binding = InboxRecyclerHeaderBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return RecentHeaderViewHolder(binding)
    }

    override fun onBindViewHolder(holder: RecyclerView.ViewHolder, position: Int) {
    }

    private inner class RecentHeaderViewHolder(
        binding: InboxRecyclerHeaderBinding
    ) : RecyclerView.ViewHolder(binding.root) {

        init {
            binding.closeButton.setOnClickListener {
                onCloseClickListener()
            }
        }
    }
}
