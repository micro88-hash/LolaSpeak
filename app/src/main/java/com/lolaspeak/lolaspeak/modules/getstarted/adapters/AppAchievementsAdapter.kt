package com.lolaspeak.lolaspeak.modules.getstarted.adapters

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.FrameLayout
import com.asksira.loopingviewpager.LoopingPagerAdapter
import com.lolaspeak.lolaspeak.databinding.AppAchievementItemBinding
import java.util.List
class AppAchievementsAdapter : LoopingPagerAdapter<Integer> {
    private var xi: ,
    fun inflateView(viewType: Int, container: ViewGroup, listPosition: Int): View {
        val inflate: AppAchievementItemBinding = AppAchievementItemBinding.inflate(LayoutInflater.from(container.getContext()), container, false)
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)")
        val root: FrameLayout = inflate.getRoot()
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)")
        return root
    }
    fun bindView(convertView: View, listPosition: Int, viewType: Int): Unit {
        val itemList: List<Integer> = getItemList()
        if (itemList != null) {
        val intValue: Int = itemList.get(listPosition).intValue()
        val bind: AppAchievementItemBinding = AppAchievementItemBinding.bind(convertView)
        Intrinsics.checkNotNullExpressionValue(bind, "bind(...)")
        bind.appAchievementImage.setImageResource(intValue)
    }
}
