package com.lolaspeak.lolaspeak.modules.words.adapters

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.lolaspeak.lolaspeak.components.RecyclerViewSpacerItemDecoration
import com.lolaspeak.lolaspeak.databinding.WordsCategoryViewBinding
import com.lolaspeak.lolaspeak.helpers.UIHelper
import com.lolaspeak.lolaspeak.modules.words.model.WordsCategory
import com.lolaspeak.lolaspeak.modules.words.model.WordsPack

class WordsCategoryAdapter(
    private val onPackClicked: (WordsPack) -> Unit
) : ListAdapter<WordsCategory, RecyclerView.ViewHolder>(WordsCategoryDiffCallBack()) {

    private val viewPool = RecyclerView.RecycledViewPool()

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): RecyclerView.ViewHolder {
        val binding = WordsCategoryViewBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return WordsCategoryViewHolder(binding)
    }

    override fun onBindViewHolder(holder: RecyclerView.ViewHolder, position: Int) {
        (holder as WordsCategoryViewHolder).bind(getItem(position))
    }

    private inner class WordsCategoryViewHolder(
        private val binding: WordsCategoryViewBinding
    ) : RecyclerView.ViewHolder(binding.root) {

        private val wordsPackAdapter = WordsPackAdapter { pack -> onPackClicked(pack) }

        init {
            binding.packsRecyclerView.setRecycledViewPool(viewPool)
            binding.packsRecyclerView.itemAnimator = null
            binding.packsRecyclerView.layoutManager =
                LinearLayoutManager(itemView.context, RecyclerView.HORIZONTAL, false)
            val context = itemView.context
            binding.packsRecyclerView.addItemDecoration(
                RecyclerViewSpacerItemDecoration(0, UIHelper.dip2px(context, 12f), false)
            )
            binding.packsRecyclerView.adapter = wordsPackAdapter
        }

        fun bind(item: WordsCategory) {
            binding.titleLabel.text = item.title
            wordsPackAdapter.submitList(item.packs)
        }
    }

    private class WordsCategoryDiffCallBack : DiffUtil.ItemCallback<WordsCategory>() {
        override fun areItemsTheSame(oldItem: WordsCategory, newItem: WordsCategory): Boolean {
            return oldItem.id == newItem.id
        }

        override fun areContentsTheSame(oldItem: WordsCategory, newItem: WordsCategory): Boolean {
            return oldItem == newItem
        }
    }
}
