package com.lolaspeak.lolaspeak.modules.languagetest.adapters

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.media3.exoplayer.analytics.AnalyticsListener
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.google.android.flexbox.FlexboxLayoutManager
import com.lolaspeak.lolaspeak.databinding.VocabularyTestPageBinding
import com.lolaspeak.lolaspeak.modules.firstlaunch.adapter.FirstLaunchListItemAdapter
import com.lolaspeak.lolaspeak.modules.firstlaunch.model.FirstLaunchListItem
import com.lolaspeak.lolaspeak.modules.languagetest.adapters.VocabularyTestPageAdapter
import com.lolaspeak.lolaspeak.modules.languagetest.model.VocabularyTestPage
import com.lolaspeak.lolaspeak.modules.languagetest.model.VocabularyTestWordsLevel
import java.util.ArrayList
import java.util.List
import kotlin.Unit
import kotlin.collections.CollectionsKt
import kotlin.jvm.functions.Function1
import kotlin.jvm.functions.Function2
class VocabularyTestPageAdapter {
    private var k: ,
    fun getOnSelectionChanged(): Unit> {
        return onSelectionChanged
    }
    fun VocabularyTestPageAdapter(onSelectionChanged: Function2<VocabularyTestWordsLevel, List<FirstLaunchListItem>, Unit>): public {
        super(ItemDiffCallBack())
        onSelectionChanged = onSelectionChanged
    }
    fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val inflate: VocabularyTestPageBinding = VocabularyTestPageBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false)
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)")
        return ItemViewHolder(this, inflate)
    }
    fun onBindViewHolder(holder: ViewHolder, position: Int): Unit {
        val item: VocabularyTestPage = getItem(position)
        Intrinsics.checkNotNull(item)
        ((ItemViewHolder) holder).bind(item)
    }
    fun ItemViewHolder(vocabularyTestPageAdapter: VocabularyTestPageAdapter, binding: VocabularyTestPageBinding): public {
        super(binding.getRoot())
        this$0 = vocabularyTestPageAdapter
        binding = binding
        val flexboxLayoutManager: FlexboxLayoutManager = FlexboxLayoutManager(itemView.getContext())
        flexboxLayoutManager.setFlexDirection(0)
        binding.wordsPageRecycler.setLayoutManager(flexboxLayoutManager)
    }
    fun bind(item: VocabularyTestPage): Unit {
        binding.wordsPageTitle.setText(item.getLevel().getTitleRes())
        val vocabularyTestPageAdapter: VocabularyTestPageAdapter = this$0
        viewAdapter = FirstLaunchListItemAdapter(false, true, Function1() {                 override // kotlin.jvm.functions.Function1
        Object invoke(Object obj) {
        Unit bind$lambda$0
        bind$lambda$0 = VocabularyTestPageAdapter.ItemViewHolder.bind$lambda$0(VocabularyTestPage.this, this, vocabularyTestPageAdapter, (FirstLaunchListItem) obj)
        return bind$lambda$0
        })
        binding.wordsPageRecycler.setAdapter(viewAdapter)
        val firstLaunchListItemAdapter: FirstLaunchListItemAdapter = viewAdapter
        if (firstLaunchListItemAdapter != null) {
        firstLaunchListItemAdapter.submitList(item.getItems())
    }
    private var items: List<FirstLaunchListItem>
    private var arrayList: ArrayList
    private var firstLaunchListItemAdapter: FirstLaunchListItemAdapter
    private var d2: ,
    private var k: ,
    fun areContentsTheSame(oldItem: VocabularyTestPage, newItem: VocabularyTestPage): Boolean {
        return Intrinsics.areEqual(oldItem, newItem)
    }
}
