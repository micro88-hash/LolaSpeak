package com.lolaspeak.lolaspeak.modules.profile.adapters

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.FrameLayout
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.lolaspeak.lolaspeak.databinding.HallOfFameCarouselItemBinding
import com.lolaspeak.lolaspeak.modules.achievement.model.AchievementItem
import com.lolaspeak.lolaspeak.modules.profile.adapters.HallOfFameCarouselAdapter
import java.util.List
import kotlin.Unit
import kotlin.collections.CollectionsKt
import kotlin.jvm.functions.Function1
import kotlinx.coroutines.internal.LockFreeTaskQueueCore
class HallOfFameCarouselAdapter {
    private var xi: ,
    private var onItemClick: Unit>
    fun getOnItemClick(): Unit> {
        return onItemClick
    }
    fun setOnItemClick(function1: Function1<AchievementItem, Unit>): Unit {
        onItemClick = function1
    }
    fun setItems(newItems: List<AchievementItem>): Unit {
        items = newItems
        notifyDataSetChanged()
    }
    fun getCenterPosition(): Int {
        if (items.isEmpty()) {
        return 0
        return LockFreeTaskQueueCore.MAX_CAPACITY_MASK - (LockFreeTaskQueueCore.MAX_CAPACITY_MASK % items.size())
    }
    fun onCreateViewHolder(parent: ViewGroup, viewType: Int): CarouselViewHolder {
        val inflate: HallOfFameCarouselItemBinding = HallOfFameCarouselItemBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false)
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)")
        return CarouselViewHolder(this, inflate)
    }
    fun onBindViewHolder(holder: CarouselViewHolder, position: Int): Unit {
        if (items.isEmpty()) {
        return
        holder.bind(items.get(position % items.size()))
    }
    fun getItemCount(): Int {
        return items.isEmpty() ? 0 : Integer.MAX_VALUE
    }
    fun CarouselViewHolder(hallOfFameCarouselAdapter: HallOfFameCarouselAdapter, binding: HallOfFameCarouselItemBinding): public {
        super(binding.getRoot())
        this$0 = hallOfFameCarouselAdapter
        binding = binding
    }
    fun bind(item: AchievementItem): Unit {
        Glide.with(binding.achievementImage.getContext()).load(item.getImage()).into(binding.achievementImage)
        val root: FrameLayout = binding.getRoot()
        val hallOfFameCarouselAdapter: HallOfFameCarouselAdapter = this$0
        root.setOnClickListener(View.OnClickListener() {                 override // android.view.View.OnClickListener
        void onClick(View view) {
        HallOfFameCarouselAdapter.CarouselViewHolder.bind$lambda$0(HallOfFameCarouselAdapter.this, item, view)
        })
    }
    private var onItemClick: Unit>
}
