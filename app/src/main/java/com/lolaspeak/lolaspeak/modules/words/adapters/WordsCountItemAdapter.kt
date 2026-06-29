package com.lolaspeak.lolaspeak.modules.words.adapters

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.lolaspeak.lolaspeak.R
import com.lolaspeak.lolaspeak.databinding.WordsCountItemBinding
import com.lolaspeak.lolaspeak.extensions.ViewExtKt
import com.lolaspeak.lolaspeak.modules.words.adapters.WordsCountItemAdapter
import com.lolaspeak.lolaspeak.modules.words.model.WordsCountItem
import kotlin.Unit
import kotlin.jvm.functions.Function1
class WordsCountItemAdapter {
    private var k: ,
    fun WordsCountItemAdapter(onWordsCountSelected: Function1<WordsCountItem, Unit>): public {
        super(WordsCountItemDiffCallBack())
        onWordsCountSelected = onWordsCountSelected
    }
    fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val inflate: WordsCountItemBinding = WordsCountItemBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false)
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)")
        return WordsCountItemViewHolder(this, inflate)
    }
    fun onBindViewHolder(holder: ViewHolder, position: Int): Unit {
        val item: WordsCountItem = getItem(position)
        Intrinsics.checkNotNull(item)
        ((WordsCountItemViewHolder) holder).bind(item)
    }
    fun WordsCountItemViewHolder(wordsCountItemAdapter: WordsCountItemAdapter, binding: WordsCountItemBinding): public {
        super(binding.getRoot())
        this$0 = wordsCountItemAdapter
        binding = binding
    }
    fun bind(item: WordsCountItem): Unit {
        val view: View = itemView
        val wordsCountItemAdapter: WordsCountItemAdapter = this$0
        view.setOnClickListener(View.OnClickListener() {                 override // android.view.View.OnClickListener
        void onClick(View view2) {
        WordsCountItemAdapter.WordsCountItemViewHolder.bind$lambda$0(WordsCountItemAdapter.this, item, view2)
        })
        val i: Int = 0
        binding.bottomLineView.setVisibility(getBindingAdapterPosition() == this$0.getItemCount() + (-1) ? 8 : 0)
        binding.wordsCountTextView.setText(itemView.getResources().getQuantityString(R.plurals.common_plural_words, item.getCount(), Integer.valueOf(item.getCount())))
        if (item.getAvailable()) {
        if (item.getSelected()) {
        i = R.drawable.list_icon_selected_24
        } else {
        i = R.drawable.ic_lock_glassy_24
        binding.wordsCountStateIcon.setImageResource(i)
    }
    private var d2: ,
    private var k: ,
    fun areContentsTheSame(oldItem: WordsCountItem, newItem: WordsCountItem): Boolean {
        return Intrinsics.areEqual(oldItem, newItem)
    }
}
