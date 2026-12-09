package com.lolaspeak.lolaspeak.modules.grammardetails.adapters

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.lolaspeak.lolaspeak.databinding.GrammarCorrectionItemBinding
import com.lolaspeak.lolaspeak.services.grammardetails.model.GrammarDetailsItem

class GrammarCorrectionAdapter :
    ListAdapter<GrammarDetailsItem.Correction, GrammarCorrectionAdapter.GrammarCorrectionViewHolder>(
        GrammarCorrectionDiffCallBack()
    ) {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): GrammarCorrectionViewHolder {
        val binding = GrammarCorrectionItemBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return GrammarCorrectionViewHolder(binding)
    }

    override fun onBindViewHolder(holder: GrammarCorrectionViewHolder, position: Int) {
        holder.bind(getItem(position))
    }

    inner class GrammarCorrectionViewHolder(
        private val binding: GrammarCorrectionItemBinding
    ) : RecyclerView.ViewHolder(binding.root) {

        fun bind(item: GrammarDetailsItem.Correction) {
            binding.correctTextView.text = item.correct
            binding.wrongTextView.text = item.wrong
        }
    }

    private class GrammarCorrectionDiffCallBack : DiffUtil.ItemCallback<GrammarDetailsItem.Correction>() {
        override fun areItemsTheSame(
            oldItem: GrammarDetailsItem.Correction,
            newItem: GrammarDetailsItem.Correction
        ): Boolean {
            return oldItem.correct == newItem.correct && oldItem.wrong == newItem.wrong
        }

        override fun areContentsTheSame(
            oldItem: GrammarDetailsItem.Correction,
            newItem: GrammarDetailsItem.Correction
        ): Boolean {
            return oldItem == newItem
        }
    }
}
