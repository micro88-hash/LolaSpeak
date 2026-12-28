package com.lolaspeak.lolaspeak.modules.giftpurchaselist.adapters

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.core.content.ContextCompat
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.lolaspeak.lolaspeak.R
import com.lolaspeak.lolaspeak.databinding.GiftPurchaseListItemBinding
import com.lolaspeak.lolaspeak.helpers.BackgroundFactory
import com.lolaspeak.lolaspeak.networking.model.gift.GiftPurchase

class GiftPurchaseListItemAdapter(
    private val onShareClicked: (GiftPurchase) -> Unit
) : ListAdapter<GiftPurchase, RecyclerView.ViewHolder>(ItemDiffCallBack()) {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): RecyclerView.ViewHolder {
        val binding = GiftPurchaseListItemBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return GiftPurchaseItemViewHolder(binding)
    }

    override fun onBindViewHolder(holder: RecyclerView.ViewHolder, position: Int) {
        val item = getItem(position)
        (holder as GiftPurchaseItemViewHolder).bind(item)
    }

    private inner class GiftPurchaseItemViewHolder(
        private val binding: GiftPurchaseListItemBinding
    ) : RecyclerView.ViewHolder(binding.root) {

        init {
            val context = itemView.context
            if (context != null) {
                binding.shareButton.background = BackgroundFactory.secondaryButton(context)
                binding.shareText.background = BackgroundFactory.normalTextInput(context, 12f, 1f)
            }
        }

        fun bind(item: GiftPurchase) {
            val context = itemView.context
            if (context == null) {
                return
            }
            binding.topLineView.visibility =
                if (bindingAdapterPosition == 0) View.VISIBLE else View.GONE
            binding.periodText.text = context.resources.getQuantityString(
                R.plurals.common_plural_months,
                item.totalMonths,
                item.totalMonths
            )
            if (item.activated) {
                binding.activatedText.setText(R.string.screen_purchased_gifts_activated)
                binding.activatedText.setTextColor(
                    ContextCompat.getColor(context, R.color.text_label03)
                )
            } else {
                binding.activatedText.setText(R.string.screen_purchased_gifts_not_activated)
                binding.activatedText.setTextColor(
                    ContextCompat.getColor(context, R.color.warnings_green)
                )
            }
            binding.shareButton.setOnClickListener {
                onShareClicked(item)
            }
            binding.shareButton.visibility = if (item.activated) View.GONE else View.VISIBLE
            binding.activationCodeText.text = item.code
        }
    }

    private class ItemDiffCallBack : DiffUtil.ItemCallback<GiftPurchase>() {
        override fun areItemsTheSame(oldItem: GiftPurchase, newItem: GiftPurchase): Boolean {
            return oldItem.code == newItem.code
        }

        override fun areContentsTheSame(oldItem: GiftPurchase, newItem: GiftPurchase): Boolean {
            return oldItem == newItem
        }
    }
}
