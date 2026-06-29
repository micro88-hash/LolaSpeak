package com.lolaspeak.lolaspeak.modules.leaderboard.adapters

import android.view.LayoutInflater
import android.view.ViewGroup
import android.widget.ImageView
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.lolaspeak.lolaspeak.databinding.LeaderboardLeagueItemBinding
import com.lolaspeak.lolaspeak.modules.leaderboard.model.LeaderboardLeagueItem
import com.lolaspeak.lolaspeak.networking.DownloadImageTask
class LeaderboardLeagueItemAdapter {
    private var xi: ,
    fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val inflate: LeaderboardLeagueItemBinding = LeaderboardLeagueItemBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false)
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)")
        return LeaderboardLeagueItemViewHolder(this, inflate)
    }
    fun onBindViewHolder(holder: ViewHolder, position: Int): Unit {
        val item: LeaderboardLeagueItem = getItem(position)
        Intrinsics.checkNotNull(item)
        ((LeaderboardLeagueItemViewHolder) holder).bind(item)
    }
    fun LeaderboardLeagueItemViewHolder(leaderboardLeagueItemAdapter: LeaderboardLeagueItemAdapter, binding: LeaderboardLeagueItemBinding): public {
        super(binding.getRoot())
        this$0 = leaderboardLeagueItemAdapter
        binding = binding
    }
    fun bind(item: LeaderboardLeagueItem): Unit {
        val leagueImage: ImageView = binding.leagueImage
        Intrinsics.checkNotNullExpressionValue(leagueImage, "leagueImage")
        DownloadImageTask.execute$default(DownloadImageTask(leagueImage), item.getImage(), null, 2, null)
    }
    private var d2: ,
    private var k: ,
    fun areContentsTheSame(oldItem: LeaderboardLeagueItem, newItem: LeaderboardLeagueItem): Boolean {
        return Intrinsics.areEqual(oldItem, newItem)
    }
}
