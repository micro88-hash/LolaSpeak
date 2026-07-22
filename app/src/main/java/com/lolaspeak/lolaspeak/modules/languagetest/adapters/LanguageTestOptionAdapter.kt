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

        private val normalBackground =
            BackgroundFactory.listItemNormal(itemView.context)
        private val selectedBackground =
            BackgroundFactory.listItemSelected(itemView.context)

        fun bind(item: LanguageTestOption) {
            itemView.setOnClickListener { onOptionSelected(item) }
            DownloadImageTask(binding.contentImage).execute(item.image, null)
            binding.contentContainer.background =
                if (item.selected) selectedBackground else normalBackground
        }
    }

    private inner class TextButtonItemViewHolder(
        private val binding: LanguageTestOptionTextButtonBinding,
    ) : RecyclerView.ViewHolder(binding.root) {

        private val normalBackground =
            BackgroundFactory.listItemNormal(itemView.context)
        private val selectedBackground =
            BackgroundFactory.listItemSelected(itemView.context)

        fun bind(item: LanguageTestOption) {
            val context = itemView.context ?: return
            itemView.setOnClickListener { onOptionSelected(item) }
            binding.contentText.text = item.text
            binding.contentContainer.background =
                if (item.selected) selectedBackground else normalBackground
            val height64 = UIHelper.dip2px(context, 64f)
            val height56 = UIHelper.dip2px(context, 56f)
            if (item.type == LanguageTestOptionType.NARROW_TEXT_BUTTON) {
                binding.contentContainer.layoutParams = binding.contentContainer.layoutParams.apply {
                    height = if (context.isSmallScreen()) height56 else height64
                }
                return
            }
            val height88 = UIHelper.dip2px(context, 88f)
            val height100 = UIHelper.dip2px(context, 100f)
            binding.contentContainer.layoutParams = binding.contentContainer.layoutParams.apply {
                height = if (context.isSmallScreen()) height88 else height100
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
