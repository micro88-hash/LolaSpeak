package com.lolaspeak.lolaspeak.modules.moreaboutcourse.adapters

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.lolaspeak.lolaspeak.databinding.BenefitRecycleRowBinding
import com.lolaspeak.lolaspeak.networking.DownloadImageTask
import com.lolaspeak.lolaspeak.networking.model.episodes.Benefit

class BenefitsViewAdapter(
    private val items: List<Benefit>
) : RecyclerView.Adapter<RecyclerView.ViewHolder>() {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): RecyclerView.ViewHolder {
        val binding = BenefitRecycleRowBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return BenefitsViewHolder(binding)
    }

    override fun onBindViewHolder(holder: RecyclerView.ViewHolder, position: Int) {
        (holder as BenefitsViewHolder).bind(items[position])
    }

    override fun getItemCount(): Int = items.size

    private class BenefitsViewHolder(
        private val binding: BenefitRecycleRowBinding
    ) : RecyclerView.ViewHolder(binding.root) {

        fun bind(model: Benefit) {
            binding.benefitText.text = model.description
            DownloadImageTask(binding.benefitImage).execute(model.image)
        }
    }
}
