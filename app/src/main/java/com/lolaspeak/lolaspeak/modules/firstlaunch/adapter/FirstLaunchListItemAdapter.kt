package com.lolaspeak.lolaspeak.modules.firstlaunch.adapter

import android.graphics.Bitmap
import android.graphics.BitmapFactory
import android.util.LruCache
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.lolaspeak.lolaspeak.R
import com.lolaspeak.lolaspeak.databinding.FirstLaunchListItemMatchParentBinding
import com.lolaspeak.lolaspeak.databinding.FirstLaunchListItemWrapContentBinding
import com.lolaspeak.lolaspeak.extensions.performHapticFeedback
import com.lolaspeak.lolaspeak.helpers.BackgroundFactory
import com.lolaspeak.lolaspeak.modules.firstlaunch.model.FirstLaunchListItem
import com.lolaspeak.lolaspeak.networking.DownloadImageTask
import com.lolaspeak.lolaspeak.services.obb.ObbAssets

class FirstLaunchListItemAdapter(
    private val itemsMatchParentWidth: Boolean,
    private val multiselect: Boolean,
    private val onItemSelected: (FirstLaunchListItem) -> Unit
) : ListAdapter<FirstLaunchListItem, FirstLaunchListItemAdapter.ViewHolder>(ItemDiffCallBack()) {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val inflater = LayoutInflater.from(parent.context)
        return if (viewType == ITEM_TYPE_MATCH_PARENT) {
            MatchParentViewHolder(
                FirstLaunchListItemMatchParentBinding.inflate(inflater, parent, false),
            )
        } else {
            WrapContentViewHolder(
                FirstLaunchListItemWrapContentBinding.inflate(inflater, parent, false),
            )
        }
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        holder.bind(getItem(position))
    }

    override fun getItemViewType(position: Int): Int {
        return if (itemsMatchParentWidth) ITEM_TYPE_MATCH_PARENT else ITEM_TYPE_WRAP_CONTENT
    }

    abstract class ViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        abstract fun bind(item: FirstLaunchListItem)
    }

    private open inner class WrapContentViewHolder private constructor(
        itemView: View,
        private val itemIcon: ImageView,
        private val itemStateIcon: ImageView,
        protected val itemLabel: TextView,
    ) : ViewHolder(itemView) {

        private val normalBackground = BackgroundFactory.listItemNormal(itemView.context)
        private val selectedBackground = BackgroundFactory.listItemSelected(itemView.context)

        constructor(binding: FirstLaunchListItemMatchParentBinding) : this(
            binding.root,
            binding.itemIcon,
            binding.itemStateIcon,
            binding.itemLabel,
        )

        constructor(binding: FirstLaunchListItemWrapContentBinding) : this(
            binding.root,
            binding.itemIcon,
            binding.itemStateIcon,
            binding.itemLabel,
        )

        override fun bind(item: FirstLaunchListItem) {
            itemView.setOnClickListener {
                itemView.performHapticFeedback()
                onItemSelected(item)
            }
            itemIcon.visibility = if (item.showIcon) View.VISIBLE else View.GONE
            when {
                item.iconResource != 0 -> itemIcon.setImageResource(item.iconResource)
                item.iconUrl.isNotEmpty() -> loadIcon(itemIcon, item.iconUrl)
                else -> itemIcon.setImageResource(R.color.transparent)
            }
            if (item.labelResource != 0) {
                itemLabel.setText(item.labelResource)
            } else {
                itemLabel.text = item.label
            }
            itemView.background = if (item.selected) selectedBackground else normalBackground
            itemStateIcon.visibility = if (item.showCheckBox) View.VISIBLE else View.GONE
            when {
                item.selected && multiselect -> itemStateIcon.setImageResource(R.drawable.list_icon_multiselect_selected_32)
                item.selected -> itemStateIcon.setImageResource(R.drawable.list_icon_selected_32)
                multiselect -> itemStateIcon.setImageResource(R.drawable.list_icon_multiselect_unselected_32)
                else -> itemStateIcon.setImageResource(R.color.transparent)
            }
        }
    }

    private inner class MatchParentViewHolder(
        binding: FirstLaunchListItemMatchParentBinding,
    ) : WrapContentViewHolder(binding) {

        private val itemLabelCentered: TextView = binding.itemLabelCentered

        override fun bind(item: FirstLaunchListItem) {
            super.bind(item)
            val activeLabel = if (item.centerText) {
                itemLabel.text = ""
                itemLabelCentered
            } else {
                itemLabelCentered.text = ""
                itemLabel
            }
            if (item.labelResource != 0) {
                activeLabel.setText(item.labelResource)
            } else {
                activeLabel.text = item.label
            }
        }
    }

    private class ItemDiffCallBack : DiffUtil.ItemCallback<FirstLaunchListItem>() {
        override fun areItemsTheSame(oldItem: FirstLaunchListItem, newItem: FirstLaunchListItem): Boolean {
            return oldItem.id == newItem.id && oldItem.value == newItem.value
        }

        override fun areContentsTheSame(oldItem: FirstLaunchListItem, newItem: FirstLaunchListItem): Boolean {
            return oldItem == newItem
        }
    }

    /**
     * Icons bundled in the app (file:///android_asset/...: the offline content in the DB) are small, so they are
     * decoded right away: the chip never shows an empty icon slot while an image request is still pending.
     * Other URLs go through Glide.
     */
    private fun loadIcon(view: ImageView, url: String) {
        if (url.startsWith(ASSET_PREFIX)) {
            val bitmap = assetIcons.get(url) ?: runCatching {
                ObbAssets.open(view.context, url.removePrefix(ASSET_PREFIX)).use { BitmapFactory.decodeStream(it) }
            }.getOrNull()?.also { assetIcons.put(url, it) }
            if (bitmap != null) {
                view.setImageBitmap(bitmap)
                return
            }
        }
        DownloadImageTask(view).execute(url)
    }

    private companion object {
        private const val ITEM_TYPE_MATCH_PARENT = 0
        private const val ITEM_TYPE_WRAP_CONTENT = 1
        private const val ASSET_PREFIX = "file:///android_asset/"
        private val assetIcons = LruCache<String, Bitmap>(64)
    }
}
