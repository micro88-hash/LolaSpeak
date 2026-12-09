package com.lolaspeak.lolaspeak.modules.moreaboutcourse.adapters

import android.os.Handler
import android.os.Looper
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.lolaspeak.lolaspeak.databinding.StatsRecyclerRowBinding
import com.lolaspeak.lolaspeak.modules.moreaboutcourse.model.StatsItem

class StatsViewAdapter(
    private val items: List<StatsItem>
) : RecyclerView.Adapter<RecyclerView.ViewHolder>() {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): RecyclerView.ViewHolder {
        val binding = StatsRecyclerRowBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return StatsViewHolder(binding)
    }

    override fun onBindViewHolder(holder: RecyclerView.ViewHolder, position: Int) {
        (holder as StatsViewHolder).bind(items[position])
    }

    override fun getItemCount(): Int = items.size

    private class StatsViewHolder(
        private val binding: StatsRecyclerRowBinding
    ) : RecyclerView.ViewHolder(binding.root) {

        fun bind(item: StatsItem) {
            binding.statLabel.setText(item.labelId)
            binding.statValue.text = item.value.toString()
            binding.statProgress.setGradientDrawable(item.gradientId)
            Handler(Looper.getMainLooper()).postDelayed({
                binding.statProgress.setProgress(item.percentage.toFloat(), 2000L)
            }, 500L)
        }
    }
}
