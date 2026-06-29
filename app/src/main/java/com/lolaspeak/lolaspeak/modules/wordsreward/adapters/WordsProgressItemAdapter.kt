package com.lolaspeak.lolaspeak.modules.wordsreward.adapters

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.lolaspeak.lolaspeak.R
import com.lolaspeak.lolaspeak.databinding.WordsRewardProgressItemBinding
import com.lolaspeak.lolaspeak.networking.model.words.packs.WordsProgressPackItem
class WordsProgressItemAdapter {
    private var xi: ,
    fun WordsProgressItemAdapter(): public {
        super(WordsProgressItemDiffCallBack())
        showTranslations = true
    }
    fun getShowTranslations(): Boolean {
        return showTranslations
    }
    fun setShowTranslations(z: Boolean): Unit {
        showTranslations = z
    }
    fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val inflate: WordsRewardProgressItemBinding = WordsRewardProgressItemBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false)
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)")
        return WordsProgressItemViewHolder(this, inflate)
    }
    fun onBindViewHolder(holder: ViewHolder, position: Int): Unit {
        val item: WordsProgressPackItem = getItem(position)
        Intrinsics.checkNotNull(item)
        ((WordsProgressItemViewHolder) holder).bind(item)
    }
    fun WordsProgressItemViewHolder(wordsProgressItemAdapter: WordsProgressItemAdapter, binding: WordsRewardProgressItemBinding): public {
        super(binding.getRoot())
        this$0 = wordsProgressItemAdapter
        binding = binding
    }
    fun bind(item: WordsProgressPackItem): Unit {
        val wordsRewardProgressItemBinding: WordsRewardProgressItemBinding = binding
        val wordsProgressItemAdapter: WordsProgressItemAdapter = this$0
        wordsRewardProgressItemBinding.topLineView.setVisibility(getBindingAdapterPosition() == 0 ? 4 : 0)
        wordsRewardProgressItemBinding.textView.setText(item.getWord())
        wordsRewardProgressItemBinding.translationView.setText(item.getTranslation())
        wordsRewardProgressItemBinding.translationView.setVisibility(wordsProgressItemAdapter.getShowTranslations() ? 0 : 8)
        val trainTotal: Int = item.getTrainTotal() - item.getMistakeTotal()
        if (item.getCompleted()) {
        wordsRewardProgressItemBinding.progressIcon.setImageResource(R.drawable.list_icon_selected_24)
        return
        if (trainTotal >= 8) {
        wordsRewardProgressItemBinding.progressIcon.setImageResource(R.drawable.ic_in_progress_8_glassy)
        return
        if (trainTotal == 7) {
        wordsRewardProgressItemBinding.progressIcon.setImageResource(R.drawable.ic_in_progress_7_glassy)
        return
        if (trainTotal == 6) {
        wordsRewardProgressItemBinding.progressIcon.setImageResource(R.drawable.ic_in_progress_6_glassy)
        return
        if (trainTotal == 5) {
        wordsRewardProgressItemBinding.progressIcon.setImageResource(R.drawable.ic_in_progress_5_glassy)
        return
        if (trainTotal == 4) {
        wordsRewardProgressItemBinding.progressIcon.setImageResource(R.drawable.ic_in_progress_4_glassy)
        return
        if (trainTotal == 3) {
        wordsRewardProgressItemBinding.progressIcon.setImageResource(R.drawable.ic_in_progress_3_glassy)
        return
        if (trainTotal == 2) {
        wordsRewardProgressItemBinding.progressIcon.setImageResource(R.drawable.ic_in_progress_2_glassy)
        } else if (trainTotal == 1) {
        wordsRewardProgressItemBinding.progressIcon.setImageResource(R.drawable.ic_in_progress_1_glassy)
        } else {
        wordsRewardProgressItemBinding.progressIcon.setImageResource(R.color.transparent)
    }
    private var d2: ,
    private var k: ,
    fun areContentsTheSame(oldItem: WordsProgressPackItem, newItem: WordsProgressPackItem): Boolean {
        return Intrinsics.areEqual(oldItem, newItem)
    }
}
