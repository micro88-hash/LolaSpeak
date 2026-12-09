package com.lolaspeak.lolaspeak.modules.watch.adapters

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import com.asksira.loopingviewpager.LoopingPagerAdapter
import com.lolaspeak.lolaspeak.R
import com.lolaspeak.lolaspeak.databinding.RecommendedWatchVideoItemBinding
import com.lolaspeak.lolaspeak.helpers.BackgroundFactory
import com.lolaspeak.lolaspeak.networking.DownloadImageTask
import com.lolaspeak.lolaspeak.networking.model.watchpacks.RecommendedWatchVideo

class RecommendedVideosAdapter(
    itemList: List<RecommendedWatchVideo>,
    private val onStartClicked: (RecommendedWatchVideo) -> Unit
) : LoopingPagerAdapter<RecommendedWatchVideo>(itemList, true) {

    override fun inflateView(viewType: Int, container: ViewGroup, listPosition: Int): View {
        val binding = RecommendedWatchVideoItemBinding.inflate(
            LayoutInflater.from(container.context),
            container,
            false
        )
        binding.startButton.background = BackgroundFactory.primaryButton(container.context)
        return binding.root
    }

    override fun bindView(convertView: View, listPosition: Int, viewType: Int) {
        val recommendedWatchVideo = itemList?.get(listPosition) ?: return
        val binding = RecommendedWatchVideoItemBinding.bind(convertView)
        DownloadImageTask(binding.coverImage).execute(recommendedWatchVideo.coverImage)
        binding.startButton.setOnClickListener {
            onStartClicked(recommendedWatchVideo)
        }
        binding.startButtonText.setText(
            if (!recommendedWatchVideo.available) {
                R.string.screen_journey_unlock
            } else if (recommendedWatchVideo.viewed) {
                R.string.screen_watch_header_play_again
            } else {
                R.string.screen_watch_header_play
            }
        )
        binding.startButtonLockIcon.setImageResource(
            if (recommendedWatchVideo.available) {
                R.drawable.ic_play_black_24
            } else {
                R.drawable.ic_journey_star
            }
        )
        binding.watchVideoTitle.text = recommendedWatchVideo.name
        binding.watchPackTitle.text = recommendedWatchVideo.pack?.title ?: ""
    }
}
