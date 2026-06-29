package com.lolaspeak.lolaspeak.modules.words.adapters

import android.content.Context
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.lolaspeak.lolaspeak.components.RecyclerViewSpacerItemDecoration
import com.lolaspeak.lolaspeak.databinding.WordsCategoryViewBinding
import com.lolaspeak.lolaspeak.helpers.UIHelper
import com.lolaspeak.lolaspeak.modules.words.adapters.WordsCategoryAdapter
import com.lolaspeak.lolaspeak.modules.words.model.WordsCategory
import com.lolaspeak.lolaspeak.modules.words.model.WordsPack
import kotlin.Unit
import kotlin.jvm.functions.Function1
class WordsCategoryAdapter {
    private var xi: ,
    private val viewPool: RecycledViewPool
    fun WordsCategoryAdapter(onPackClicked: Function1<WordsPack, Unit>): public {
        super(WordsCategoryDiffCallBack())
        onPackClicked = onPackClicked
        viewPool = RecyclerView.RecycledViewPool()
    }
    fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val inflate: WordsCategoryViewBinding = WordsCategoryViewBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false)
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)")
        return WordsCategoryViewHolder(this, inflate)
    }
    fun onBindViewHolder(holder: ViewHolder, position: Int): Unit {
        val item: WordsCategory = getItem(position)
        Intrinsics.checkNotNull(item)
        ((WordsCategoryViewHolder) holder).bind(item)
    }
    fun WordsCategoryViewHolder(wordsCategoryAdapter: WordsCategoryAdapter, binding: WordsCategoryViewBinding): public {
        super(binding.getRoot())
        this$0 = wordsCategoryAdapter
        binding = binding
        binding.packsRecyclerView.setRecycledViewPool(wordsCategoryAdapter.viewPool)
        binding.packsRecyclerView.setItemAnimator(null)
        binding.packsRecyclerView.setLayoutManager(LinearLayoutManager(itemView.getContext(), 0, false))
        val recyclerView: RecyclerView = binding.packsRecyclerView
        val context: Context = itemView.getContext()
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)")
        recyclerView.addItemDecoration(RecyclerViewSpacerItemDecoration(0, UIHelper.dip2px(context, 12.0f), false, 5, null))
        val wordsPackAdapter: WordsPackAdapter = WordsPackAdapter(Function1() {                 override // kotlin.jvm.functions.Function1
        Object invoke(Object obj) {
        return WordsCategoryAdapter.WordsCategoryViewHolder.lambda$0$0(WordsCategoryAdapter.this, (WordsPack) obj)
        })
        wordsPackAdapter = wordsPackAdapter
        binding.packsRecyclerView.setAdapter(wordsPackAdapter)
    }
    fun bind(item: WordsCategory): Unit {
        binding.titleLabel.setText(item.getTitle())
        wordsPackAdapter.submitList(item.getPacks())
    }
    private var d2: ,
    private var k: ,
    fun areContentsTheSame(oldItem: WordsCategory, newItem: WordsCategory): Boolean {
        return Intrinsics.areEqual(oldItem, newItem)
    }
}
