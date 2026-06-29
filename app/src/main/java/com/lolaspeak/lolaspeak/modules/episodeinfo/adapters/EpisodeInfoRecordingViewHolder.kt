package com.lolaspeak.lolaspeak.modules.episodeinfo.adapters

import android.view.View
import androidx.recyclerview.widget.RecyclerView
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs
import com.lolaspeak.lolaspeak.databinding.EpisodeInfoRecyclerRowRecordingBinding
import kotlin.Unit
import kotlin.jvm.functions.Function0
class EpisodeInfoRecordingViewHolder {
    private var xi: ,
    fun EpisodeInfoRecordingViewHolder(binding: EpisodeInfoRecyclerRowRecordingBinding): public {
        super(binding.getRoot())
        binding = binding
    }
    fun setOnClickListener(listener: Function0<Unit>): Unit {
        binding.getRoot().setOnClickListener(View.OnClickListener() {             override // android.view.View.OnClickListener
        void onClick(View view) {
        Function0.invoke()
        })
    }
}
