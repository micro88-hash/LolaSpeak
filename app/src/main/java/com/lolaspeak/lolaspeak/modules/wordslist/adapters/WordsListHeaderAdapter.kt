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
import com.lolaspeak.lolaspeak.modules.wordslist.adapters.WordsListHeaderAdapter
import com.lolaspeak.lolaspeak.networking.DownloadImageTask
import kotlin.Unit
import kotlin.jvm.functions.Function0
class WordsListHeaderAdapter {
    private var xi: ,
    private var menuButton: ImageButton
    private val onCloseClicked: Function0<Unit>
    private val onMenuClicked: Function0<Unit>
    private val onSortClicked: Function0<Unit>
    private var packEmoji: TextView
    private var packIcon: ImageView
    private var sortButton: TextView
    private var titleTextView: TextView
    fun HeaderViewHolder(wordsListHeaderAdapter: WordsListHeaderAdapter, binding: WordsListRecyclerHeaderBinding): public {
        super(binding.getRoot())
        this$0 = wordsListHeaderAdapter
        wordsListHeaderAdapter.itemsCountTextView = binding.itemsCountTextView
        wordsListHeaderAdapter.titleTextView = binding.titleTextView
        wordsListHeaderAdapter.packIcon = binding.packIcon
        wordsListHeaderAdapter.packEmoji = binding.packEmoji
        wordsListHeaderAdapter.sortButton = binding.sortButton
        wordsListHeaderAdapter.menuButton = binding.menuButton
        binding.closeButton.setOnClickListener(View.OnClickListener() {                 override // android.view.View.OnClickListener
        void onClick(View view) {
        WordsListHeaderAdapter.HeaderViewHolder._init_$lambda$0(WordsListHeaderAdapter.this, view)
        })
        binding.menuButton.setOnClickListener(View.OnClickListener() {                 override // android.view.View.OnClickListener
        void onClick(View view) {
        WordsListHeaderAdapter.HeaderViewHolder._init_$lambda$1(WordsListHeaderAdapter.this, view)
        })
        binding.sortButton.setOnClickListener(View.OnClickListener() {                 override // android.view.View.OnClickListener
        void onClick(View view) {
        WordsListHeaderAdapter.HeaderViewHolder._init_$lambda$2(WordsListHeaderAdapter.this, view)
        })
    }
}
