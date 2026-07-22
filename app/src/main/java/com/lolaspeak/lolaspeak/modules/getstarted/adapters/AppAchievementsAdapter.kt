package com.lolaspeak.lolaspeak.modules.getstarted.adapters

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import com.asksira.loopingviewpager.LoopingPagerAdapter
import com.lolaspeak.lolaspeak.databinding.AppAchievementItemBinding

class AppAchievementsAdapter(
    itemList: List<Int>
) : LoopingPagerAdapter<Int>(itemList, true) {

    override fun inflateView(viewType: Int, container: ViewGroup, listPosition: Int): View {
        return AppAchievementItemBinding.inflate(
            LayoutInflater.from(container.context),
            container,
            false
        ).root
    }

    override fun bindView(convertView: View, listPosition: Int, viewType: Int) {
        val itemList = itemList ?: return
        val drawableRes = itemList[listPosition]
        val binding = AppAchievementItemBinding.bind(convertView)
        binding.appAchievementImage.setImageResource(drawableRes)
    }
}
