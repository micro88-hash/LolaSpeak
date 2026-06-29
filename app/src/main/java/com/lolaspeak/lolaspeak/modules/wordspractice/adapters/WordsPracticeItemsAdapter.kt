package com.lolaspeak.lolaspeak.modules.wordspractice.adapters

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.lolaspeak.lolaspeak.databinding.WordsBlanksPracticeItemBinding
import com.lolaspeak.lolaspeak.databinding.WordsPairsPracticeItemBinding
import com.lolaspeak.lolaspeak.databinding.WordsPuzzlePracticeItemBinding
import com.lolaspeak.lolaspeak.databinding.WordsSingleChoicePracticeItemBinding
import com.lolaspeak.lolaspeak.databinding.WordsSpeakPracticeItemBinding
import com.lolaspeak.lolaspeak.modules.wordspractice.adapters.viewholders.BlanksItemViewHolder
import com.lolaspeak.lolaspeak.modules.wordspractice.adapters.viewholders.PairsItemViewHolder
import com.lolaspeak.lolaspeak.modules.wordspractice.adapters.viewholders.PuzzleItemViewHolder
import com.lolaspeak.lolaspeak.modules.wordspractice.adapters.viewholders.SingleChoiceItemViewHolder
import com.lolaspeak.lolaspeak.modules.wordspractice.adapters.viewholders.SpeakItemViewHolder
import com.lolaspeak.lolaspeak.modules.wordspractice.model.WordAudioItem
import com.lolaspeak.lolaspeak.modules.wordspractice.model.WordsPracticeItem
import com.lolaspeak.lolaspeak.modules.wordspractice.model.WordsPracticeItemKind
import com.lolaspeak.lolaspeak.modules.wordspractice.model.WordsPracticeItemResult
import kotlin.NoWhenBranchMatchedException
import kotlin.Unit
import kotlin.jvm.functions.Function0
import kotlin.jvm.functions.Function1
class WordsPracticeItemsAdapter {
    private var xi: ,
    private val ITEM_TYPE_PAIRS: Int
    private val ITEM_TYPE_PUZZLE: Int
    private val ITEM_TYPE_SINGLE_CHOICE: Int
    private val ITEM_TYPE_SPEAK: Int
    private val onCantSpeak: Function0<Unit>
    private val onCheck: Function0<Unit>
    private var onExtraRecognitionNeeded: Unit>
    private val onRecognitionStart: Function0<Unit>
    private val onRecognitionStop: Function0<Unit>
    private var onWordAudio: Unit>
    fun WordsPracticeItemsAdapter(onCheck: Function0<Unit>, onWordAudio: Function1<WordAudioItem, Unit>, onRecognitionStart: Function0<Unit>, onRecognitionStop: Function0<Unit>, onExtraRecognitionNeeded: Function1<String, Unit>, onCantSpeak: Function0<Unit>): public {
        super(WordsPracticeItemDiffCallBack())
        onCheck = onCheck
        onWordAudio = onWordAudio
        onRecognitionStart = onRecognitionStart
        onRecognitionStop = onRecognitionStop
        onExtraRecognitionNeeded = onExtraRecognitionNeeded
        onCantSpeak = onCantSpeak
    }
    fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val from: LayoutInflater = LayoutInflater.from(parent.getContext())
        if (viewType == 1) {
        val inflate: WordsPuzzlePracticeItemBinding = WordsPuzzlePracticeItemBinding.inflate(from, parent, false)
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)")
        return PuzzleItemViewHolder(inflate, this)
        if (viewType == 2) {
        val inflate2: WordsPairsPracticeItemBinding = WordsPairsPracticeItemBinding.inflate(from, parent, false)
        Intrinsics.checkNotNullExpressionValue(inflate2, "inflate(...)")
        return PairsItemViewHolder(inflate2, this)
        if (viewType == 3) {
        val inflate3: WordsBlanksPracticeItemBinding = WordsBlanksPracticeItemBinding.inflate(from, parent, false)
        Intrinsics.checkNotNullExpressionValue(inflate3, "inflate(...)")
        return BlanksItemViewHolder(inflate3, this)
        if (viewType == 4) {
        val inflate4: WordsSpeakPracticeItemBinding = WordsSpeakPracticeItemBinding.inflate(from, parent, false)
        Intrinsics.checkNotNullExpressionValue(inflate4, "inflate(...)")
        return SpeakItemViewHolder(inflate4, this)
        val inflate5: WordsSingleChoicePracticeItemBinding = WordsSingleChoicePracticeItemBinding.inflate(from, parent, false)
        Intrinsics.checkNotNullExpressionValue(inflate5, "inflate(...)")
        return SingleChoiceItemViewHolder(inflate5, this)
    }
    fun getItemViewType(position: Int): Int {
        switch (WhenMappings.$EnumSwitchMapping$0[getCurrentList().get(position).getKind().ordinal()]) {
        case 1:
        case 2:
        return 0
        case 3:
        case 4:
        return 1
        case 5:
        case 6:
        return 2
        case 7:
        case 8:
        return 4
        case 9:
        return 3
        default:
        throw NoWhenBranchMatchedException()
    }
    fun onBindViewHolder(holder: ViewHolder, position: Int): Unit {
        val item: WordsPracticeItem = getItem(position)
        Intrinsics.checkNotNull(item)
        ((WordsPracticeItemsViewHolder) holder).bind(item)
    }
    fun onViewRecycled(holder: ViewHolder): Unit {
        super.onViewRecycled(holder)
        ((WordsPracticeItemsViewHolder) holder).releaseResources()
    }
    fun WordsPracticeItemsViewHolder(itemView: View): public {
        super(itemView)
    }
    fun getItem(): WordsPracticeItem {
        return item
    }
    fun setItem(wordsPracticeItem: WordsPracticeItem): Unit {
        item = wordsPracticeItem
    }
    private var d2: ,
    private var k: ,
    fun areContentsTheSame(oldItem: WordsPracticeItem, newItem: WordsPracticeItem): Boolean {
        return Intrinsics.areEqual(oldItem, newItem)
    }
}
