package com.lolaspeak.lolaspeak.modules.wordslist.adapters

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageButton
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.lolaspeak.lolaspeak.R
import com.lolaspeak.lolaspeak.databinding.WordsListRecyclerHeaderBinding
import com.lolaspeak.lolaspeak.modules.words.model.WordsCollectionKind
import com.lolaspeak.lolaspeak.networking.DownloadImageTask

class WordsListHeaderAdapter(
    private val onCloseClicked: () -> Unit,
    private val onMenuClicked: () -> Unit,
    private val onSortClicked: () -> Unit
) : RecyclerView.Adapter<RecyclerView.ViewHolder>() {

    private var packIcon: ImageView? = null
    private var packEmoji: TextView? = null
    private var titleTextView: TextView? = null
    private var itemsCountTextView: TextView? = null
    private var sortButton: TextView? = null
    private var menuButton: ImageButton? = null

    fun updateData(
        wordsCollectionKind: WordsCollectionKind,
        packTitle: String,
        packIcon: String,
        packEmoji: String,
        count: Int
    ) {
        val itemsCountView = itemsCountTextView
        if (itemsCountView != null) {
            itemsCountView.text = itemsCountTextView!!.resources.getQuantityString(
                R.plurals.common_plural_words,
                count,
                count
            )
        }
        sortButton?.visibility = if (count > 0) View.VISIBLE else View.INVISIBLE
        menuButton?.visibility =
            if (wordsCollectionKind == WordsCollectionKind.USER_PACKS) View.VISIBLE else View.INVISIBLE
        if (wordsCollectionKind == WordsCollectionKind.USER_PACKS) {
            this.packEmoji?.visibility = View.VISIBLE
            this.packEmoji?.text = packEmoji
        } else {
            this.packEmoji?.visibility = View.GONE
            this.packEmoji?.text = ""
        }
        when (wordsCollectionKind) {
            WordsCollectionKind.PACKS -> {
                val iconView = this.packIcon
                if (iconView != null) {
                    if (packIcon.length > 0) {
                        iconView.visibility = View.VISIBLE
                        DownloadImageTask(iconView).execute(packIcon)
                    } else {
                        iconView.visibility = View.GONE
                    }
                }
            }
            WordsCollectionKind.FAVORITES -> {
                this.packIcon?.visibility = View.VISIBLE
                this.packIcon?.setImageResource(R.drawable.ic_favorites_glassy)
            }
            else -> {
                this.packIcon?.visibility = View.GONE
            }
        }
        when (wordsCollectionKind) {
            WordsCollectionKind.FAVORITES -> {
                titleTextView?.setText(R.string.screen_favorites_title)
            }
            WordsCollectionKind.COMPLETED -> {
                titleTextView?.setText(R.string.screen_unspeakable_list_learned_header_title)
            }
            WordsCollectionKind.IN_PROGRESS -> {
                titleTextView?.setText(R.string.screen_unspeakable_list_inProgress_header_title)
            }
            else -> {
                titleTextView?.text = packTitle
            }
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): RecyclerView.ViewHolder {
        val binding = WordsListRecyclerHeaderBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return HeaderViewHolder(binding)
    }

    override fun onBindViewHolder(holder: RecyclerView.ViewHolder, position: Int) {
    }

    override fun getItemCount(): Int = 1

    inner class HeaderViewHolder(
        binding: WordsListRecyclerHeaderBinding
    ) : RecyclerView.ViewHolder(binding.root) {

        init {
            itemsCountTextView = binding.itemsCountTextView
            titleTextView = binding.titleTextView
            packIcon = binding.packIcon
            packEmoji = binding.packEmoji
            sortButton = binding.sortButton
            menuButton = binding.menuButton
            binding.closeButton.setOnClickListener {
                onCloseClicked()
            }
            binding.menuButton.setOnClickListener {
                onMenuClicked()
            }
            binding.sortButton.setOnClickListener {
                onSortClicked()
            }
        }
    }
}
