package com.lolaspeak.lolaspeak.modules.firstlaunch.adapter

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import com.asksira.loopingviewpager.LoopingPagerAdapter
import com.lolaspeak.lolaspeak.databinding.FirstLaunchReviewItemBinding
import com.lolaspeak.lolaspeak.helpers.BackgroundFactory
import com.lolaspeak.lolaspeak.modules.firstlaunch.model.FirstLaunchListItem
import com.lolaspeak.lolaspeak.networking.DownloadImageTask

class FirstLaunchReviewsAdapter(
    itemList: List<FirstLaunchListItem>,
) : LoopingPagerAdapter<FirstLaunchListItem>(itemList, true) {

    override fun inflateView(viewType: Int, container: ViewGroup, listPosition: Int): View {
        val binding = FirstLaunchReviewItemBinding.inflate(
            LayoutInflater.from(container.context),
            container,
            false
        )
        binding.root.background =
            BackgroundFactory.cardViewNormal(container.context)
        return binding.root
    }

    override fun bindView(convertView: View, listPosition: Int, viewType: Int) {
        val item = itemList?.get(listPosition) ?: return
        val binding = FirstLaunchReviewItemBinding.bind(convertView)
        binding.avatar.setImageResource(0)
        DownloadImageTask(binding.avatar).execute(item.iconUrl, null)
        binding.name.text = item.label
        binding.text.text = item.value
    }
}
