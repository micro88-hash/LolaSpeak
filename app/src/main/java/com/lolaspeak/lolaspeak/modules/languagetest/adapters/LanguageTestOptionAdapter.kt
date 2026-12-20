package com.lolaspeak.lolaspeak.modules.languagetest.adapters

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.lolaspeak.lolaspeak.databinding.LanguageTestOptionImageButtonBinding
import com.lolaspeak.lolaspeak.databinding.LanguageTestOptionTextButtonBinding
import com.lolaspeak.lolaspeak.extensions.isSmallScreen
import com.lolaspeak.lolaspeak.helpers.BackgroundFactory
import com.lolaspeak.lolaspeak.helpers.UIHelper
import com.lolaspeak.lolaspeak.modules.languagetest.model.LanguageTestOption
import com.lolaspeak.lolaspeak.modules.languagetest.model.LanguageTestOptionType
import com.lolaspeak.lolaspeak.modules.languagetest.views.TestPillDrawable
import com.lolaspeak.lolaspeak.networking.DownloadImageTask

class LanguageTestOptionAdapter(
    val onOptionSelected: (LanguageTestOption) -> Unit,
) : ListAdapter<LanguageTestOption, RecyclerView.ViewHolder>(ItemDiffCallBack()) {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): RecyclerView.ViewHolder {
        val inflater = LayoutInflater.from(parent.context)
        return if (viewType == ITEM_TYPE_IMAGE_BUTTON) {
            ImageButtonItemViewHolder(
                LanguageTestOptionImageButtonBinding.inflate(inflater, parent, false),
            )
        } else {
            TextButtonItemViewHolder(
                LanguageTestOptionTextButtonBinding.inflate(inflater, parent, false),
            )
        }
    }

    override fun getItemViewType(position: Int): Int {
        return when (getItem(position).type) {
            LanguageTestOptionType.IMAGE_BUTTON -> ITEM_TYPE_IMAGE_BUTTON
            LanguageTestOptionType.NARROW_TEXT_BUTTON,
            LanguageTestOptionType.TALL_TEXT_BUTTON,
            -> ITEM_TYPE_TEXT_BUTTON
        }
    }

    override fun onBindViewHolder(holder: RecyclerView.ViewHolder, position: Int) {
        val item = getItem(position)
        when (holder) {
            is ImageButtonItemViewHolder -> holder.bind(item)
            is TextButtonItemViewHolder -> holder.bind(item)
        }
    }

    private inner class ImageButtonItemViewHolder(
        private val binding: LanguageTestOptionImageButtonBinding,
    ) : RecyclerView.ViewHolder(binding.root) {

        private val normalBackground = TestPillDrawable(itemView.context, selected = false, cornerRadiusDp = 26f)
        private val selectedBackground = TestPillDrawable(itemView.context, selected = true, cornerRadiusDp = 26f)

        fun bind(item: LanguageTestOption) {
            itemView.setOnClickListener { onOptionSelected(item) }
            DownloadImageTask(binding.contentImage).execute(item.image)
            binding.contentContainer.background =
                if (item.selected) selectedBackground else normalBackground
            binding.itemStateIcon.visibility = if (item.selected) android.view.View.VISIBLE else android.view.View.GONE
        }
    }

    private inner class TextButtonItemViewHolder(
        private val binding: LanguageTestOptionTextButtonBinding,
    ) : RecyclerView.ViewHolder(binding.root) {

        // glass pills of ai.lolaspeak.com: black, green with a lime check when chosen
        private val normalBackground = TestPillDrawable(itemView.context, selected = false)
        private val selectedBackground = TestPillDrawable(itemView.context, selected = true)

        fun bind(item: LanguageTestOption) {
            val context = itemView.context ?: return
            itemView.setOnClickListener { onOptionSelected(item) }
            binding.contentText.text = item.text
            binding.contentContainer.background =
                if (item.selected) selectedBackground else normalBackground
            binding.itemStateIcon.visibility = if (item.selected) android.view.View.VISIBLE else android.view.View.GONE
            // website: lexical answers (word for a picture) are bold, grammar answers regular
            binding.contentText.typeface = android.graphics.Typeface.create(
                android.graphics.Typeface.DEFAULT,
                if (item.type == LanguageTestOptionType.TALL_TEXT_BUTTON) 700 else 400,
                false,
            )
            val height64 = UIHelper.dip2px(context, 64f)
            val height56 = UIHelper.dip2px(context, 56f)
            if (item.type == LanguageTestOptionType.NARROW_TEXT_BUTTON) {
                binding.contentContainer.layoutParams = binding.contentContainer.layoutParams.apply {
                    height = if (context.isSmallScreen()) height56 else height64
                }
                return
            }
            // website: the answers are pills of the same height (no tall cards)
            binding.contentContainer.layoutParams = binding.contentContainer.layoutParams.apply {
                height = if (context.isSmallScreen()) height56 else height64
            }
            val bottomMargin = when {
                bindingAdapterPosition == itemCount - 1 && context.isSmallScreen() -> height56
                bindingAdapterPosition == itemCount - 1 -> height64
                else -> 0
            }
            (binding.root.layoutParams as? ViewGroup.MarginLayoutParams)?.let { params ->
                params.bottomMargin = bottomMargin
                binding.root.layoutParams = params
            }
        }
    }

    private class ItemDiffCallBack : DiffUtil.ItemCallback<LanguageTestOption>() {
        override fun areItemsTheSame(oldItem: LanguageTestOption, newItem: LanguageTestOption): Boolean {
            return oldItem.id == newItem.id
        }

        override fun areContentsTheSame(oldItem: LanguageTestOption, newItem: LanguageTestOption): Boolean {
            return oldItem == newItem
        }
    }

    private companion object {
        private const val ITEM_TYPE_IMAGE_BUTTON = 0
        private const val ITEM_TYPE_TEXT_BUTTON = 1
    }
}
