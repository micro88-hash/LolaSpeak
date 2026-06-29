package com.lolaspeak.lolaspeak.modules.episodeinfo.adapters

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs
import com.lolaspeak.lolaspeak.databinding.EpisodeInfoRecyclerRowBinding
import com.lolaspeak.lolaspeak.databinding.EpisodeInfoRecyclerRowRecordingBinding
import com.lolaspeak.lolaspeak.modules.episodeinfo.model.EpisodeInfoItem
import java.util.List
import kotlin.NoWhenBranchMatchedException
import kotlin.Unit
import kotlin.jvm.functions.Function0
class EpisodeInfoViewAdapter {
    private var xi: ,
    private val listener: OnItemClickListener
    private var d2: ,
    private var k: ,
    private var mv: 3,
    private var iArr: Array<Int>
    fun EpisodeInfoViewAdapter(data: List<EpisodeInfoItem>, listener: OnItemClickListener): public {
        data = data
        listener = listener
    }
    fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val from: LayoutInflater = LayoutInflater.from(parent.getContext())
        if (viewType == EpisodeInfoItem.ButtonType.RECORDING.getItemViewType()) {
        val inflate: EpisodeInfoRecyclerRowRecordingBinding = EpisodeInfoRecyclerRowRecordingBinding.inflate(from, parent, false)
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)")
        return EpisodeInfoRecordingViewHolder(inflate)
        val inflate2: EpisodeInfoRecyclerRowBinding = EpisodeInfoRecyclerRowBinding.inflate(from, parent, false)
        Intrinsics.checkNotNullExpressionValue(inflate2, "inflate(...)")
        return EpisodeInfoButtonViewHolder(inflate2)
    }
    fun onBindViewHolder(holder: ViewHolder, position: Int): Unit {
        if (holder instanceof EpisodeInfoButtonViewHolder) {
        val episodeInfoButtonViewHolder: EpisodeInfoButtonViewHolder = (EpisodeInfoButtonViewHolder) holder
        episodeInfoButtonViewHolder.configure(data.get(position))
        episodeInfoButtonViewHolder.setOnClickListener(Function0() {                 override // kotlin.jvm.functions.Function0
        Object invoke() {
        Unit onBindViewHolder$lambda$0
        onBindViewHolder$lambda$0 = EpisodeInfoViewAdapter.onBindViewHolder$lambda$0(EpisodeInfoViewAdapter.this, position)
        return onBindViewHolder$lambda$0
        })
        if (holder instanceof EpisodeInfoRecordingViewHolder) {
        ((EpisodeInfoRecordingViewHolder) holder).setOnClickListener(Function0() {                 override // kotlin.jvm.functions.Function0
        Object invoke() {
        Unit onBindViewHolder$lambda$1
        onBindViewHolder$lambda$1 = EpisodeInfoViewAdapter.onBindViewHolder$lambda$1(EpisodeInfoViewAdapter.this)
        return onBindViewHolder$lambda$1
        })
    }
    private var i2: Int
    fun getItemCount(): Int {
        return data.size()
    }
    fun getItemViewType(position: Int): Int {
        return data.get(position).getType().getItemViewType()
    }
    fun update(data: List<EpisodeInfoItem>): Unit {
        data = data
        notifyDataSetChanged()
    }
}
