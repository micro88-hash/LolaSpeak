package com.lolaspeak.lolaspeak.modules.languagetest.adapters

import android.content.Context
import android.view.LayoutInflater
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.google.android.flexbox.FlexboxLayoutManager
import com.lolaspeak.lolaspeak.databinding.GrammarTestPageBinding
import com.lolaspeak.lolaspeak.modules.languagetest.adapters.GrammarTestPageAdapter
import com.lolaspeak.lolaspeak.modules.languagetest.model.GrammarTestFillInBlanksItem
import com.lolaspeak.lolaspeak.modules.languagetest.model.LanguageTestOption
import com.lolaspeak.lolaspeak.modules.languagetest.model.LanguageTestOptionType
import com.lolaspeak.lolaspeak.networking.model.firstlaunch.GrammarTestItem
import com.lolaspeak.lolaspeak.networking.model.firstlaunch.GrammarTestItemOption
import com.lolaspeak.lolaspeak.networking.model.firstlaunch.GrammarTestItemType
import java.util.ArrayList
import java.util.Iterator
import java.util.List
import kotlin.NoWhenBranchMatchedException
import kotlin.Unit
import kotlin.collections.CollectionsKt
import kotlin.jvm.functions.Function1
import kotlin.jvm.functions.Function2
import kotlin.text.StringsKt
class GrammarTestPageAdapter {
    private var xi: ,
    fun getOnResultReceived(): Unit> {
        return onResultReceived
    }
    fun GrammarTestPageAdapter(onResultReceived: Function2<Integer, Boolean, Unit>): public {
        super(ItemDiffCallBack())
        onResultReceived = onResultReceived
    }
    fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val inflate: GrammarTestPageBinding = GrammarTestPageBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false)
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)")
        return ItemViewHolder(this, inflate)
    }
    fun onBindViewHolder(holder: ViewHolder, position: Int): Unit {
        val item: GrammarTestItem = getItem(position)
        Intrinsics.checkNotNull(item)
        ((ItemViewHolder) holder).bind(item)
    }
    fun ItemViewHolder(grammarTestPageAdapter: GrammarTestPageAdapter, binding: GrammarTestPageBinding): public {
        super(binding.getRoot())
        this$0 = grammarTestPageAdapter
        binding = binding
    }
    fun bind(item: GrammarTestItem): Unit {
        isAnswered = false
        val grammarTestPageBinding: GrammarTestPageBinding = binding
        val context: Context = grammarTestPageBinding.getRoot().getContext()
        if (context == null) {
        return
        val i: Int = WhenMappings.$EnumSwitchMapping$0[item.getType().ordinal()]
        if (i == 1) {
        val taskText: TextView = grammarTestPageBinding.taskText
        Intrinsics.checkNotNullExpressionValue(taskText, "taskText")
        taskText.setVisibility(0)
        grammarTestPageBinding.taskText.setText(item.getQuestion())
        val sentenceRecycler: RecyclerView = grammarTestPageBinding.sentenceRecycler
        Intrinsics.checkNotNullExpressionValue(sentenceRecycler, "sentenceRecycler")
        sentenceRecycler.setVisibility(8)
        grammarTestPageBinding.optionsRecycler.setLayoutManager(GridLayoutManager(context, 2))
        } else {
        if (i != 2) {
        throw NoWhenBranchMatchedException()
        val taskText2: TextView = grammarTestPageBinding.taskText
        Intrinsics.checkNotNullExpressionValue(taskText2, "taskText")
        taskText2.setVisibility(8)
        val sentenceRecycler2: RecyclerView = grammarTestPageBinding.sentenceRecycler
        Intrinsics.checkNotNullExpressionValue(sentenceRecycler2, "sentenceRecycler")
        sentenceRecycler2.setVisibility(0)
        val flexboxLayoutManager: FlexboxLayoutManager = FlexboxLayoutManager(context)
        flexboxLayoutManager.setFlexDirection(0)
        grammarTestPageBinding.sentenceRecycler.setLayoutManager(flexboxLayoutManager)
        sentenceAdapter = GrammarTestFillInBlanksItemAdapter()
        grammarTestPageBinding.sentenceRecycler.setAdapter(sentenceAdapter)
        val grammarTestFillInBlanksItemAdapter: GrammarTestFillInBlanksItemAdapter = sentenceAdapter
        if (grammarTestFillInBlanksItemAdapter != null) {
        grammarTestFillInBlanksItemAdapter.submitList(getFillInBlankItems(item, null))
        grammarTestPageBinding.optionsRecycler.setLayoutManager(LinearLayoutManager(context))
        optionAdapter = LanguageTestOptionAdapter(Function1() {                 override // kotlin.jvm.functions.Function1
        Object invoke(Object obj) {
        Unit bind$lambda$0$0
        bind$lambda$0$0 = GrammarTestPageAdapter.ItemViewHolder.bind$lambda$0$0(GrammarTestPageAdapter.ItemViewHolder.this, item, (LanguageTestOption) obj)
        return bind$lambda$0$0
        })
        grammarTestPageBinding.optionsRecycler.setAdapter(optionAdapter)
        val languageTestOptionAdapter: LanguageTestOptionAdapter = optionAdapter
        if (languageTestOptionAdapter != null) {
        languageTestOptionAdapter.submitList(getOptions(item, null))
    }
    fun onOptionSelected(item: GrammarTestItem, option: LanguageTestOption): Unit {
        GrammarTestFillInBlanksItemAdapter grammarTestFillInBlanksItemAdapter
        if (isAnswered) {
        return
        isAnswered = true
        val languageTestOptionAdapter: LanguageTestOptionAdapter = optionAdapter
        if (languageTestOptionAdapter != null) {
        languageTestOptionAdapter.submitList(getOptions(item, option))
        if (item.getType() == GrammarTestItemType.FILL_IN_BLANK && (grammarTestFillInBlanksItemAdapter = sentenceAdapter) != null) {
        grammarTestFillInBlanksItemAdapter.submitList(getFillInBlankItems(item, option))
        this$0.getOnResultReceived().invoke(Integer.valueOf(item.getId()), Boolean.valueOf(Intrinsics.areEqual(option.getId(), item.getCorrectAnswer())))
    }
    fun getOptions(item: GrammarTestItem, selectedOption: LanguageTestOption): List<LanguageTestOption> {
        LanguageTestOptionType languageTestOptionType
        val options: List<GrammarTestItemOption> = item.getOptions()
        val arrayList: ArrayList = ArrayList(collectionSizeOrDefault(options, 10))
        for (GrammarTestItemOption grammarTestItemOption : options) {
        val i: Int = WhenMappings.$EnumSwitchMapping$0[item.getType().ordinal()]
        if (i == 1) {
        languageTestOptionType = LanguageTestOptionType.IMAGE_BUTTON
        } else {
        if (i != 2) {
        throw NoWhenBranchMatchedException()
        languageTestOptionType = LanguageTestOptionType.NARROW_TEXT_BUTTON
        arrayList.add(LanguageTestOption(grammarTestItemOption, languageTestOptionType, Intrinsics.areEqual(grammarTestItemOption.getId(), selectedOption != null ? selectedOption.getId() : null)))
        return arrayList
    }
    fun getFillInBlankItems(item: GrammarTestItem, selectedOption: LanguageTestOption): List<GrammarTestFillInBlanksItem> {
        GrammarTestFillInBlanksItem.State state
        List split$default = split$default((CharSequence) item.getQuestion(), String[]{" "}, false, 0, 6, (Object) null)
        val arrayList: ArrayList = ArrayList(collectionSizeOrDefault(split$default, 10))
        val i: Int = 0
        for (Object obj : split$default) {
        val i2: Int = i + 1
        if (i < 0) {
        throwIndexOverflow()
        val str: String = (String) obj
        val obj2: Any = null
        boolean contains$default = contains$default((CharSequence) str, (CharSequence) "____", false, 2, (Object) null)
        if (contains$default) {
        val it: Iterator<T> = item.getOptions().iterator()
        while (true) {
        if (!it.hasNext()) {
        break
        val next: Any = it.next()
        if (Intrinsics.areEqual(((GrammarTestItemOption) next).getId(), selectedOption != null ? selectedOption.getId() : null)) {
        obj2 = next
        break
        val grammarTestItemOption: GrammarTestItemOption = (GrammarTestItemOption) obj2
        if (grammarTestItemOption == null || (str = grammarTestItemOption.getText()) == null) {
        str = ""
        val str2: String = str
        if (!contains$default) {
        state = GrammarTestFillInBlanksItem.State.NORMAL
        } else if (selectedOption != null) {
        state = GrammarTestFillInBlanksItem.State.ANSWERED
        } else {
        state = GrammarTestFillInBlanksItem.State.NORMAL
        val state2: State = state
        val options: List<GrammarTestItemOption> = item.getOptions()
        val arrayList2: ArrayList = ArrayList(collectionSizeOrDefault(options, 10))
        val it2: Iterator<T> = options.iterator()
        while (it2.hasNext()) {
        arrayList2.add(((GrammarTestItemOption) it2.next()).getText())
        arrayList.add(GrammarTestFillInBlanksItem(i, str2, contains$default, arrayList2, state2))
        i = i2
        return arrayList
    }
    private var d2: ,
    private var k: ,
    fun areContentsTheSame(oldItem: GrammarTestItem, newItem: GrammarTestItem): Boolean {
        return Intrinsics.areEqual(oldItem, newItem)
    }
    private var iArr: Array<Int>
    private var iArr: Array<Int>
}
