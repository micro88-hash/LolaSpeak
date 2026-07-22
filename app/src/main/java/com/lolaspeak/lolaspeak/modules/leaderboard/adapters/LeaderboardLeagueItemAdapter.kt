package com.lolaspeak.lolaspeak.modules.leaderboard.adapters

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.lolaspeak.lolaspeak.databinding.LeaderboardLeagueItemBinding
import com.lolaspeak.lolaspeak.modules.leaderboard.model.LeaderboardLeagueItem
import com.lolaspeak.lolaspeak.networking.DownloadImageTask

class LeaderboardLeagueItemAdapter :
    ListAdapter<LeaderboardLeagueItem, RecyclerView.ViewHolder>(ItemDiffCallBack()) {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): RecyclerView.ViewHolder {
        val binding = LeaderboardLeagueItemBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return LeaderboardLeagueItemViewHolder(binding)
    }

    override fun onBindViewHolder(holder: RecyclerView.ViewHolder, position: Int) {
        (holder as LeaderboardLeagueItemViewHolder).bind(getItem(position))
    }

    private inner class LeaderboardLeagueItemViewHolder(
        private val binding: LeaderboardLeagueItemBinding
    ) : RecyclerView.ViewHolder(binding.root) {

        fun bind(item: LeaderboardLeagueItem) {
            DownloadImageTask(binding.leagueImage).execute(item.image, null)
        }
    }

    private class ItemDiffCallBack : DiffUtil.ItemCallback<LeaderboardLeagueItem>() {
        override fun areItemsTheSame(
            oldItem: LeaderboardLeagueItem,
            newItem: LeaderboardLeagueItem
        ): Boolean {
            return oldItem.name == newItem.name
        }

        override fun areContentsTheSame(
            oldItem: LeaderboardLeagueItem,
            newItem: LeaderboardLeagueItem
        ): Boolean {
            return oldItem == newItem
        }
    }
}
