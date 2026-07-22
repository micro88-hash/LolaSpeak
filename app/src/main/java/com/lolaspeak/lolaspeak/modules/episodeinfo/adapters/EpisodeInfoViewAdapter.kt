package com.lolaspeak.lolaspeak.modules.episodeinfo.adapters

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.lolaspeak.lolaspeak.databinding.EpisodeInfoRecyclerRowBinding
import com.lolaspeak.lolaspeak.databinding.EpisodeInfoRecyclerRowRecordingBinding
import com.lolaspeak.lolaspeak.modules.episodeinfo.model.EpisodeInfoItem

class EpisodeInfoViewAdapter(
    private var data: List<EpisodeInfoItem>,
    private val listener: OnItemClickListener,
) : RecyclerView.Adapter<RecyclerView.ViewHolder>() {

    interface OnItemClickListener {
        fun onPracticeRequested()
        fun onOscarRequested()
        fun onTipsRequested()
        fun onPronunciationRequested()
        fun onRecordingRequested()
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): RecyclerView.ViewHolder {
        val inflater = LayoutInflater.from(parent.context)
        return if (viewType == EpisodeInfoItem.ButtonType.RECORDING.itemViewType) {
            EpisodeInfoRecordingViewHolder(
                EpisodeInfoRecyclerRowRecordingBinding.inflate(inflater, parent, false),
            )
        } else {
            EpisodeInfoButtonViewHolder(
                EpisodeInfoRecyclerRowBinding.inflate(inflater, parent, false),
            )
        }
    }

    override fun onBindViewHolder(holder: RecyclerView.ViewHolder, position: Int) {
        if (holder is EpisodeInfoButtonViewHolder) {
            holder.configure(data[position])
            holder.setOnClickListener {
                when (data[position].type) {
                    EpisodeInfoItem.ButtonType.TRAINING -> listener.onPracticeRequested()
                    EpisodeInfoItem.ButtonType.PRONUNCIATION -> listener.onPronunciationRequested()
                    EpisodeInfoItem.ButtonType.TIPS -> listener.onTipsRequested()
                    EpisodeInfoItem.ButtonType.ACTION -> listener.onOscarRequested()
                    EpisodeInfoItem.ButtonType.RECORDING -> Unit
                }
            }
        }
        if (holder is EpisodeInfoRecordingViewHolder) {
            holder.setOnClickListener { listener.onRecordingRequested() }
        }
    }

    override fun getItemCount(): Int = data.size

    override fun getItemViewType(position: Int): Int = data[position].type.itemViewType

    fun update(data: List<EpisodeInfoItem>) {
        this.data = data
        notifyDataSetChanged()
    }
}
