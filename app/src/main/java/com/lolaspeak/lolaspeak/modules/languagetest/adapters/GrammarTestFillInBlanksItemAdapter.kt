package com.lolaspeak.lolaspeak.modules.languagetest.adapters

import android.graphics.Color
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.lolaspeak.lolaspeak.R
import com.lolaspeak.lolaspeak.databinding.GrammarTestFillInBlankItemBinding
import com.lolaspeak.lolaspeak.extensions.isSmallScreen
import com.lolaspeak.lolaspeak.helpers.BackgroundFactory
import com.lolaspeak.lolaspeak.helpers.UIHelper
import com.lolaspeak.lolaspeak.modules.languagetest.model.GrammarTestFillInBlanksItem
import kotlin.math.roundToInt

class GrammarTestFillInBlanksItemAdapter :
    ListAdapter<GrammarTestFillInBlanksItem, RecyclerView.ViewHolder>(ItemDiffCallBack()) {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): RecyclerView.ViewHolder {
        val binding = GrammarTestFillInBlankItemBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false,
        )
        return GrammarTestFillInBlanksItemViewHolder(binding)
    }

    override fun onBindViewHolder(holder: RecyclerView.ViewHolder, position: Int, payloads: MutableList<Any>) {
        val payload = payloads.lastOrNull()
        if (payload is ItemStateAndTextPayload) {
            (holder as GrammarTestFillInBlanksItemViewHolder).bindItemStateAndText(payload.state, payload.text)
        } else {
            onBindViewHolder(holder, position)
        }
    }

    override fun onBindViewHolder(holder: RecyclerView.ViewHolder, position: Int) {
        (holder as GrammarTestFillInBlanksItemViewHolder).bind(getItem(position))
    }

    private class GrammarTestFillInBlanksItemViewHolder(
        private val binding: GrammarTestFillInBlankItemBinding,
    ) : RecyclerView.ViewHolder(binding.root) {

        init {
            binding.blankBackground.background = BackgroundFactory.listItemNormal(
                itemView.context,
                8f,
                1f,
            )
        }

        fun bind(item: GrammarTestFillInBlanksItem) {
            if (item.isBlank) {
                val maxTextWidth = item.options.maxOfOrNull { option ->
                    binding.itemTextView.paint.measureText(option)
                }
                val context = itemView.context
                if (maxTextWidth != null && !maxTextWidth.isNaN()) {
                    val padding = UIHelper.dip2px(context, if (context.isSmallScreen()) 12f else 20f)
                    itemView.layoutParams = itemView.layoutParams.apply {
                        width = (maxTextWidth + padding).roundToInt()
                    }
                }
                binding.blankBackground.visibility = View.VISIBLE
            } else {
                binding.blankBackground.visibility = View.GONE
            }
            bindItemStateAndText(item.state, item.text)
        }

        fun bindItemStateAndText(state: GrammarTestFillInBlanksItem.State, text: String) {
            val context = itemView.context ?: return
            binding.itemTextView.setTextColor(
                when (state) {
                    GrammarTestFillInBlanksItem.State.NORMAL -> context.getColor(R.color.text_label01)
                    GrammarTestFillInBlanksItem.State.ANSWERED -> Color.parseColor("#2ED9FF")
                },
            )
            binding.itemTextView.text = text
        }
    }

    private class ItemDiffCallBack : DiffUtil.ItemCallback<GrammarTestFillInBlanksItem>() {
        override fun areItemsTheSame(
            oldItem: GrammarTestFillInBlanksItem,
            newItem: GrammarTestFillInBlanksItem,
        ): Boolean = oldItem.id == newItem.id

        override fun areContentsTheSame(
            oldItem: GrammarTestFillInBlanksItem,
            newItem: GrammarTestFillInBlanksItem,
        ): Boolean = oldItem == newItem

        override fun getChangePayload(
            oldItem: GrammarTestFillInBlanksItem,
            newItem: GrammarTestFillInBlanksItem,
        ): Any? {
            if (oldItem.state != newItem.state || oldItem.text != newItem.text) {
                return ItemStateAndTextPayload(newItem.state, newItem.text)
            }
            return super.getChangePayload(oldItem, newItem)
        }
    }

    private data class ItemStateAndTextPayload(
        val state: GrammarTestFillInBlanksItem.State,
        val text: String,
    )
}
