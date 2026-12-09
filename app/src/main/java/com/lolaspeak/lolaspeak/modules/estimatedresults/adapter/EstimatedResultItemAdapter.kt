package com.lolaspeak.lolaspeak.modules.estimatedresults.adapter

import android.graphics.Color
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.lolaspeak.lolaspeak.databinding.EstimatedResultItemBinding
import com.lolaspeak.lolaspeak.helpers.BackgroundFactory
import com.lolaspeak.lolaspeak.modules.estimatedresults.model.EstimatedResultItem

class EstimatedResultItemAdapter :
    ListAdapter<EstimatedResultItem, RecyclerView.ViewHolder>(ItemDiffCallBack()) {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): RecyclerView.ViewHolder {
        val binding = EstimatedResultItemBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return EstimatedResultItemViewHolder(binding)
    }

    override fun onBindViewHolder(holder: RecyclerView.ViewHolder, position: Int) {
        val item = getItem(position)
        (holder as EstimatedResultItemViewHolder).bind(item)
    }

    inner class EstimatedResultItemViewHolder(
        private val binding: EstimatedResultItemBinding
    ) : RecyclerView.ViewHolder(binding.root) {

        private var item: EstimatedResultItem? = null
        private var animationPlayed = false

        init {
            binding.root.background = BackgroundFactory.cardViewNormal(itemView.context)
        }

        fun bind(item: EstimatedResultItem) {
            this.item = item
            val context = binding.root.context ?: return
            with(binding) {
                periodText.text = context.getString(item.periodRes, item.periodValue)
                if (item.resultValue != 0) {
                    resultDescriptionLastText.visibility = View.GONE
                    resultValueText.visibility = View.VISIBLE
                    resultDescriptionText.visibility = View.VISIBLE
                    resultValueText.text = item.resultValue.toString()
                    resultDescriptionText.text = context.resources.getQuantityString(
                        item.resultDescription,
                        item.resultValue
                    )
                } else {
                    resultDescriptionLastText.visibility = View.VISIBLE
                    resultValueText.visibility = View.GONE
                    resultDescriptionText.visibility = View.GONE
                }
                coverImage.setImageResource(item.coverImage)
                learnToText.setText(item.learnToText)
            }
        }

        fun playAnimation() {
            if (!animationPlayed) {
                animationPlayed = true
                with(binding) {
                    resultDescriptionText.animate().alpha(1f).setDuration(200L).withLayer().start()
                    resultValueText.animate()
                        .scaleX(1.2f)
                        .scaleY(1.2f)
                        .setDuration(100L)
                        .withLayer()
                        .withEndAction {
                            val currentItem = item
                            if (currentItem != null) {
                                resultValueText.setTextColor(Color.parseColor(currentItem.resultColor))
                                resultValueText.animate()
                                    .scaleX(1f)
                                    .scaleY(1f)
                                    .setDuration(100L)
                                    .withLayer()
                                    .start()
                            }
                        }
                        .start()
                    resultDescriptionLastText.animate()
                        .alpha(1f)
                        .setDuration(200L)
                        .withLayer()
                        .withEndAction {
                            resultDescriptionLastText.animate()
                                .scaleX(1.2f)
                                .scaleY(1.2f)
                                .setDuration(100L)
                                .withLayer()
                                .withEndAction {
                                    val currentItem = item
                                    if (currentItem != null) {
                                        resultDescriptionLastText.setTextColor(
                                            Color.parseColor(currentItem.resultColor)
                                        )
                                        resultDescriptionLastText.animate()
                                            .scaleX(1f)
                                            .scaleY(1f)
                                            .setDuration(100L)
                                            .withLayer()
                                            .start()
                                    }
                                }
                                .start()
                        }
                        .start()
                }
            }
        }
    }

    private class ItemDiffCallBack : DiffUtil.ItemCallback<EstimatedResultItem>() {
        override fun areItemsTheSame(oldItem: EstimatedResultItem, newItem: EstimatedResultItem): Boolean {
            return oldItem.position == newItem.position
        }

        override fun areContentsTheSame(oldItem: EstimatedResultItem, newItem: EstimatedResultItem): Boolean {
            return oldItem == newItem
        }
    }
}
