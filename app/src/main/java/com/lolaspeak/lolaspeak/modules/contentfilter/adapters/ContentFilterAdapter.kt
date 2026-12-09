package com.lolaspeak.lolaspeak.modules.contentfilter.adapters

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.lolaspeak.lolaspeak.databinding.ContentFilterItemBinding
import com.lolaspeak.lolaspeak.helpers.BackgroundFactory
import com.lolaspeak.lolaspeak.helpers.UIHelper
import com.lolaspeak.lolaspeak.modules.contentfilter.model.ContentFilter
import com.lolaspeak.lolaspeak.modules.contentfilter.model.ContentFilterKind
import com.lolaspeak.lolaspeak.networking.DownloadImageTask

class ContentFilterAdapter(
    private val itemClickListener: (ContentFilter) -> Unit
) : ListAdapter<ContentFilter, RecyclerView.ViewHolder>(ContentFilterDiffCallback()) {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): RecyclerView.ViewHolder {
        val binding = ContentFilterItemBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return ContentFilterViewHolder(binding)
    }

    override fun onBindViewHolder(holder: RecyclerView.ViewHolder, position: Int) {
        val item = getItem(position)
        (holder as ContentFilterViewHolder).bind(item)
    }

    override fun getItemCount(): Int = currentList.size

    private inner class ContentFilterViewHolder(
        private val binding: ContentFilterItemBinding
    ) : RecyclerView.ViewHolder(binding.root) {

        init {
            itemView.background = BackgroundFactory.secondaryButton(itemView.context)
        }

        fun bind(data: ContentFilter) {
            val context = itemView.context ?: return
            val smallSize = UIHelper.dip2px(context, 32f)
            val largeSize = UIHelper.dip2px(context, 40f)
            binding.root.setOnClickListener {
                itemClickListener(data)
            }
            when (data.kind) {
                ContentFilterKind.LEVEL -> {
                    val layoutParams = binding.filterImage.layoutParams
                    layoutParams.width = largeSize
                    layoutParams.height = largeSize
                    binding.filterImage.layoutParams = layoutParams
                    binding.filterImage.setImageResource(data.imageResId)
                    binding.filterText.setText(data.titleResId)
                }
                ContentFilterKind.CATEGORY -> {
                    val layoutParams = binding.filterImage.layoutParams
                    layoutParams.width = smallSize
                    layoutParams.height = smallSize
                    binding.filterImage.layoutParams = layoutParams
                    DownloadImageTask(binding.filterImage).execute(data.imageUrl)
                    binding.filterText.text = data.titleText
                }
            }
        }
    }

    private class ContentFilterDiffCallback : DiffUtil.ItemCallback<ContentFilter>() {
        override fun areItemsTheSame(oldItem: ContentFilter, newItem: ContentFilter): Boolean {
            return oldItem.id == newItem.id
        }

        override fun areContentsTheSame(oldItem: ContentFilter, newItem: ContentFilter): Boolean {
            return oldItem == newItem
        }
    }
}
