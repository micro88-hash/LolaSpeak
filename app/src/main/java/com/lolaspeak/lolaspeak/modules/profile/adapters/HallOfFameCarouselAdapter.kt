package com.lolaspeak.lolaspeak.modules.profile.adapters

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.lolaspeak.lolaspeak.databinding.HallOfFameCarouselItemBinding
import com.lolaspeak.lolaspeak.modules.achievement.model.AchievementItem

class HallOfFameCarouselAdapter :
    RecyclerView.Adapter<HallOfFameCarouselAdapter.CarouselViewHolder>() {

    private var items: List<AchievementItem> = emptyList()
    var onItemClick: ((AchievementItem) -> Unit)? = null

    fun setItems(newItems: List<AchievementItem>) {
        items = newItems
        notifyDataSetChanged()
    }

    fun getCenterPosition(): Int {
        if (items.isEmpty()) {
            return 0
        }
        return (Int.MAX_VALUE / 2) - ((Int.MAX_VALUE / 2) % items.size)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): CarouselViewHolder {
        val binding = HallOfFameCarouselItemBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return CarouselViewHolder(binding)
    }

    override fun onBindViewHolder(holder: CarouselViewHolder, position: Int) {
        if (items.isEmpty()) {
            return
        }
        holder.bind(items[position % items.size])
    }

    override fun getItemCount(): Int {
        return if (items.isEmpty()) 0 else Int.MAX_VALUE
    }

    inner class CarouselViewHolder(
        private val binding: HallOfFameCarouselItemBinding
    ) : RecyclerView.ViewHolder(binding.root) {

        fun bind(item: AchievementItem) {
            Glide.with(binding.achievementImage.context)
                .load(item.image.takeUnless { com.lolaspeak.lolaspeak.networking.OfflineMode.isRemoteImage(it) })   // no local file: nothing is requested
                .into(binding.achievementImage)
            binding.root.setOnClickListener {
                onItemClick?.invoke(item)
            }
        }
    }
}
