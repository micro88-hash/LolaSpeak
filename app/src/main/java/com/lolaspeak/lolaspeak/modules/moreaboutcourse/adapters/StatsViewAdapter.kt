package com.lolaspeak.lolaspeak.modules.moreaboutcourse.adapters

import android.os.Handler
import android.os.Looper
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.media3.exoplayer.ExoPlayer
import androidx.recyclerview.widget.RecyclerView
import com.lolaspeak.lolaspeak.components.GradientProgress
import com.lolaspeak.lolaspeak.databinding.StatsRecyclerRowBinding
import com.lolaspeak.lolaspeak.modules.moreaboutcourse.adapters.StatsViewAdapter
import com.lolaspeak.lolaspeak.modules.moreaboutcourse.model.StatsItem
import java.util.List
class StatsViewAdapter {
    private var xi: ,
    fun StatsViewAdapter(items: List<StatsItem>): public {
        items = items
    }
    fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val inflate: StatsRecyclerRowBinding = StatsRecyclerRowBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false)
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)")
        return StatsViewHolder(inflate)
    }
    fun onBindViewHolder(holder: ViewHolder, position: Int): Unit {
        ((StatsViewHolder) holder).bind(items.get(position))
    }
    fun getItemCount(): Int {
        return items.size()
    }
    fun StatsViewHolder(binding: StatsRecyclerRowBinding): public {
        super(binding.getRoot())
        binding = binding
    }
    fun bind(item: StatsItem): Unit {
        binding.statLabel.setText(item.getLabelId())
        binding.statValue.setText(String.valueOf(item.getValue()))
        binding.statProgress.setGradientDrawable(item.getGradientId())
        Handler(Looper.getMainLooper()).postDelayed(Runnable() {                 override // java.lang.Runnable
        void run() {
        StatsViewAdapter.StatsViewHolder.bind$lambda$0(StatsViewAdapter.StatsViewHolder.this, item)
        }, 500L)
    }
    private var statProgress: GradientProgress
}
