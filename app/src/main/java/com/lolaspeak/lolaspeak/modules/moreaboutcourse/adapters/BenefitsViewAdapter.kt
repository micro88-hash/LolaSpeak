package com.lolaspeak.lolaspeak.modules.moreaboutcourse.adapters

import android.view.LayoutInflater
import android.view.ViewGroup
import android.widget.ImageView
import androidx.recyclerview.widget.RecyclerView
import com.lolaspeak.lolaspeak.databinding.BenefitRecycleRowBinding
import com.lolaspeak.lolaspeak.networking.DownloadImageTask
import com.lolaspeak.lolaspeak.networking.model.episodes.Benefit
import java.util.List
class BenefitsViewAdapter {
    private var xi: ,
    fun BenefitsViewAdapter(items: List<Benefit>): public {
        items = items
    }
    fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val inflate: BenefitRecycleRowBinding = BenefitRecycleRowBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false)
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)")
        return BenefitsViewHolder(inflate)
    }
    fun onBindViewHolder(holder: ViewHolder, position: Int): Unit {
        ((BenefitsViewHolder) holder).bind(items.get(position))
    }
    fun getItemCount(): Int {
        return items.size()
    }
    fun BenefitsViewHolder(binding: BenefitRecycleRowBinding): public {
        super(binding.getRoot())
        binding = binding
    }
    fun bind(model: Benefit): Unit {
        binding.benefitText.setText(model.getDescription())
        val benefitImage: ImageView = binding.benefitImage
        Intrinsics.checkNotNullExpressionValue(benefitImage, "benefitImage")
        DownloadImageTask.execute$default(DownloadImageTask(benefitImage), model.getImage(), null, 2, null)
    }
}
