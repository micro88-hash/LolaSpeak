package com.lolaspeak.lolaspeak.modules.wordspractice.adapters.viewholders

import android.content.Context
import com.lolaspeak.lolaspeak.R
import com.lolaspeak.lolaspeak.databinding.WordsSingleChoicePracticeItemBinding
import com.lolaspeak.lolaspeak.modules.wordspractice.adapters.SingleChoiceOptionAdapter
import com.lolaspeak.lolaspeak.modules.wordspractice.adapters.WordsPracticeItemsAdapter
import com.lolaspeak.lolaspeak.modules.wordspractice.model.SingleChoiceOption
import com.lolaspeak.lolaspeak.modules.wordspractice.model.WordAudioItem
import com.lolaspeak.lolaspeak.modules.wordspractice.model.WordsPracticeItem
import com.lolaspeak.lolaspeak.modules.wordspractice.model.WordsPracticeItemKind
import com.lolaspeak.lolaspeak.modules.wordspractice.model.WordsPracticeItemResult
import com.lolaspeak.lolaspeak.networking.model.words.practice.WordsPracticeItemData
import com.lolaspeak.lolaspeak.networking.model.words.practice.WordsPracticeItemOption
import java.util.ArrayList
import java.util.Iterator
import java.util.List
import kotlin.Unit
import kotlin.collections.CollectionsKt
class SingleChoiceItemViewHolder {
    private var xi: ,
    private val optionsAdapter: SingleChoiceOptionAdapter
    private val parentAdapter: WordsPracticeItemsAdapter
    private var selectedOptionId: Int
    fun SingleChoiceItemViewHolder(r9: WordsSingleChoicePracticeItemBinding, r10: WordsPracticeItemsAdapter): public {
        /*
        r8 = this
        val r0: String = "binding"
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
        val r0: String = "parentAdapter"
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r0)
        val r0: ConstraintLayout = r9.getRoot()
        val r1: String = "getRoot(...)"
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r1)
        val r0: View = (android.view.View) r0
        r8.<init>(r0)
        r8.binding = r9
        r8.parentAdapter = r10
        r10 = -1
        r8.selectedOptionId = r10
        val r10: SingleChoiceOptionAdapter = com.lolaspeak.lolaspeak.modules.wordspractice.adapters.SingleChoiceOptionAdapter
        val r0: SingleChoiceItemViewHolder$$ExternalSyntheticLambda0 = com.lolaspeak.lolaspeak.modules.wordspractice.adapters.viewholders.SingleChoiceItemViewHolder$$ExternalSyntheticLambda0
        r0.<init>()
        r1 = 0
        r10.<init>(r1, r1, r0)
        r8.optionsAdapter = r10
        val r8: View = r8.itemView
        val r8: Context = r8.getContext()
        if (r8 == 0) goto Lb5
        val r0: Boolean = com.lolaspeak.lolaspeak.extensions.ContextExtKt.isSmallScreen(r8)
        val r1: String = "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams"
        val r2: String = "optionsRecyclerView"
        if (r0 == 0) goto L66
        val r0: RecyclerView = r9.optionsRecyclerView
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r2)
        val r0: View = (android.view.View) r0
        val r2: ViewGroup$LayoutParams = r0.getLayoutParams()
        if (r2 == 0) goto L60
        val r2: ViewGroup$MarginLayoutParams = (android.view.ViewGroup.MarginLayoutParams) r2
        val r2: ViewGroup$LayoutParams = (android.view.ViewGroup.LayoutParams) r2
        r1 = r2
        val r1: ViewGroup$MarginLayoutParams = (android.view.ViewGroup.MarginLayoutParams) r1
        r3 = 1119879168(0x42c00000, float:96.0)
        val r3: Int = com.lolaspeak.lolaspeak.helpers.UIHelper.dip2px(r8, r3)
        r1.bottomMargin = r3
        r0.setLayoutParams(r2)
        r0 = 1094713344(0x41400000, float:12.0)
        goto L87
        L60:
        val r8: NullPointerException = java.lang.NullPointerException
        r8.<init>(r1)
        throw r8
        L66:
        val r0: RecyclerView = r9.optionsRecyclerView
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r2)
        val r0: View = (android.view.View) r0
        val r2: ViewGroup$LayoutParams = r0.getLayoutParams()
        if (r2 == 0) goto Laf
        val r2: ViewGroup$MarginLayoutParams = (android.view.ViewGroup.MarginLayoutParams) r2
        val r2: ViewGroup$LayoutParams = (android.view.ViewGroup.LayoutParams) r2
        r1 = r2
        val r1: ViewGroup$MarginLayoutParams = (android.view.ViewGroup.MarginLayoutParams) r1
        r3 = 1121452032(0x42d80000, float:108.0)
        val r3: Int = com.lolaspeak.lolaspeak.helpers.UIHelper.dip2px(r8, r3)
        r1.bottomMargin = r3
        r0.setLayoutParams(r2)
        r0 = 1098907648(0x41800000, float:16.0)
        L87:
        val r1: RecyclerView = r9.optionsRecyclerView
        val r2: LinearLayoutManager = androidx.recyclerview.widget.LinearLayoutManager
        r2.<init>(r8)
        val r2: RecyclerView$LayoutManager = (androidx.recyclerview.widget.RecyclerView.LayoutManager) r2
        r1.setLayoutManager(r2)
        val r1: RecyclerView = r9.optionsRecyclerView
        val r2: RecyclerViewSpacerItemDecoration = com.lolaspeak.lolaspeak.components.RecyclerViewSpacerItemDecoration
        val r3: Int = com.lolaspeak.lolaspeak.helpers.UIHelper.dip2px(r8, r0)
        r6 = 6
        r7 = 0
        r4 = 0
        r5 = 0
        r2.<init>(r3, r4, r5, r6, r7)
        val r2: RecyclerView$ItemDecoration = (androidx.recyclerview.widget.RecyclerView.ItemDecoration) r2
        r1.addItemDecoration(r2)
        val r8: RecyclerView = r9.optionsRecyclerView
        val r10: RecyclerView$Adapter = (androidx.recyclerview.widget.RecyclerView.Adapter) r10
        r8.setAdapter(r10)
        return
        Laf:
        val r8: NullPointerException = java.lang.NullPointerException
        r8.<init>(r1)
        throw r8
        Lb5:
        return
        */
        throw UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.modules.wordspractice.adapters.viewholders.SingleChoiceItemViewHolder.<init>(com.lolaspeak.lolaspeak.databinding.WordsSingleChoicePracticeItemBinding, com.lolaspeak.lolaspeak.modules.wordspractice.adapters.WordsPracticeItemsAdapter):void")
    }
    fun getSelectedOption(): WordsPracticeItemOption {
        WordsPracticeItemData data
        List<WordsPracticeItemOption> options
        val item: WordsPracticeItem = getItem()
        val obj: Any = null
        if (item == null || (data = item.getData()) == null || (options = data.getOptions()) == null) {
        return null
        val it: Iterator<T> = options.iterator()
        while (true) {
        if (!it.hasNext()) {
        break
        val next: Any = it.next()
        if (((WordsPracticeItemOption) next).getId() == selectedOptionId) {
        obj = next
        break
        return (WordsPracticeItemOption) obj
    }
    fun bind(item: WordsPracticeItem): Unit {
        Object obj
        String audio
        setItem(item)
        selectedOptionId = -1
        optionsAdapter.submitList(null)
        val wordsSingleChoicePracticeItemBinding: WordsSingleChoicePracticeItemBinding = binding
        wordsSingleChoicePracticeItemBinding.resultTextView.setAlpha(0.0f)
        val task: String = item.getData().getTask()
        if (task == null || task.length() == 0) {
        wordsSingleChoicePracticeItemBinding.taskDescriptionTextView.setText(item.getKind().getDescriptionRes())
        } else {
        wordsSingleChoicePracticeItemBinding.taskDescriptionTextView.setText(item.getData().getTask())
        val it: Iterator<T> = item.getData().getOptions().iterator()
        while (true) {
        if (!it.hasNext()) {
        obj = null
        break
        } else {
        obj = it.next()
        if (((WordsPracticeItemOption) obj).getId() == item.getData().getCorrectId()) {
        break
        val wordsPracticeItemOption: WordsPracticeItemOption = (WordsPracticeItemOption) obj
        if (item.getKind() == WordsPracticeItemKind.LISTEN_SINGLE_CHOICE) {
        wordsSingleChoicePracticeItemBinding.nativeSpeakerPlayer.setVisibility(0)
        wordsSingleChoicePracticeItemBinding.wordTextView.setVisibility(8)
        wordsSingleChoicePracticeItemBinding.wordBottomLine.setVisibility(8)
        if (wordsPracticeItemOption != null && (audio = wordsPracticeItemOption.getAudio()) != null) {
        wordsSingleChoicePracticeItemBinding.nativeSpeakerPlayer.setAudioUrl(audio)
        wordsSingleChoicePracticeItemBinding.nativeSpeakerPlayer.setNormalPlaybackButtonIcons(R.drawable.ic_play_yellow_circle, R.drawable.ic_stop_yellow_circle, 1.0f)
        wordsSingleChoicePracticeItemBinding.nativeSpeakerPlayer.setSlowPlaybackButtonIcons(R.drawable.ic_snail_glassy, R.drawable.ic_stop_glassy, 1.0f)
        } else {
        wordsSingleChoicePracticeItemBinding.nativeSpeakerPlayer.setVisibility(8)
        wordsSingleChoicePracticeItemBinding.wordTextView.setVisibility(0)
        wordsSingleChoicePracticeItemBinding.wordBottomLine.setVisibility(0)
        wordsSingleChoicePracticeItemBinding.wordTextView.setText(wordsPracticeItemOption != null ? wordsPracticeItemOption.getTranslation() : null)
        optionsAdapter.submitList(getChoiceOptions(false))
    }
    fun onOptionSelected(id: Int): Unit {
        selectedOptionId = id
        parentAdapter.getOnCheck().invoke()
        val selectedOption: WordsPracticeItemOption = getSelectedOption()
        if (selectedOption != null) {
        parentAdapter.getOnWordAudio().invoke(WordAudioItem(selectedOption))
        binding.nativeSpeakerPlayer.setNormalPlaybackButtonIcons(R.drawable.ic_sound_glassy, R.drawable.ic_stop_glassy, 1.0f)
    }
    fun getChoiceOptions(checked: Boolean): List<SingleChoiceOption> {
        WordsPracticeItemData data
        List<WordsPracticeItemOption> options
        SingleChoiceOption.State state
        WordsPracticeItemData data2
        WordsPracticeItemData data3
        val item: WordsPracticeItem = getItem()
        if (item == null || (data = item.getData()) == null || (options = data.getOptions()) == null) {
        return emptyList()
        val list: List<WordsPracticeItemOption> = options
        val arrayList: ArrayList = ArrayList(collectionSizeOrDefault(list, 10))
        for (WordsPracticeItemOption wordsPracticeItemOption : list) {
        if (checked) {
        if (wordsPracticeItemOption.getId() == selectedOptionId) {
        val item2: WordsPracticeItem = getItem()
        if (item2 != null && (data3 = item2.getData()) != null && wordsPracticeItemOption.getId() == data3.getCorrectId()) {
        state = SingleChoiceOption.State.SELECTED_CORRECT_TEXT
        } else {
        state = SingleChoiceOption.State.SELECTED_INCORRECT
        } else {
        val item3: WordsPracticeItem = getItem()
        if (item3 != null && (data2 = item3.getData()) != null && wordsPracticeItemOption.getId() == data2.getCorrectId()) {
        state = SingleChoiceOption.State.CORRECT
        } else {
        state = SingleChoiceOption.State.DISABLED_TEXT
        } else if (wordsPracticeItemOption.getId() == selectedOptionId) {
        state = SingleChoiceOption.State.SELECTED
        } else {
        state = SingleChoiceOption.State.NORMAL
        arrayList.add(SingleChoiceOption(wordsPracticeItemOption.getId(), wordsPracticeItemOption.getWord(), state, 0, 8, null))
        return arrayList
    }
    fun check(): WordsPracticeItemResult {
        WordsPracticeItemData data
        WordsPracticeItemData data2
        optionsAdapter.submitList(getChoiceOptions(true))
        val item: WordsPracticeItem = getItem()
        val i: Int = 0
        val z: Boolean = (item == null || (data2 = item.getData()) == null || selectedOptionId != data2.getCorrectId()) ? false : true
        val context: Context = itemView.getContext()
        if (context != null && z) {
        binding.resultTextView.setTextColor(context.getColor(R.color.warnings_green))
        binding.resultTextView.setText(R.string.screen_unspeakable_modes_answer_bravo)
        binding.resultTextView.setCompoundDrawablesRelativeWithIntrinsicBounds(R.drawable.ic_tick_in_green_circle_20, 0, 0, 0)
        binding.resultTextView.animate().alpha(1.0f).setDuration(250L).withLayer().start()
        val item2: WordsPracticeItem = getItem()
        val id: Int = item2 != null ? item2.getId() : 0
        val item3: WordsPracticeItem = getItem()
        if (item3 != null && (data = item3.getData()) != null) {
        i = data.getCorrectId()
        return WordsPracticeItemResult(id, i, z)
    }
    fun releaseResources(): Unit {
        val item: WordsPracticeItem = getItem()
        if ((item != null ? item.getKind() : null) == WordsPracticeItemKind.LISTEN_SINGLE_CHOICE) {
        binding.nativeSpeakerPlayer.releaseResources()
    }
    fun playAudio(): Unit {
        val item: WordsPracticeItem = getItem()
        if ((item != null ? item.getKind() : null) == WordsPracticeItemKind.LISTEN_SINGLE_CHOICE) {
        binding.nativeSpeakerPlayer.play()
    }
    fun stopAudio(): Unit {
        val item: WordsPracticeItem = getItem()
        if ((item != null ? item.getKind() : null) == WordsPracticeItemKind.LISTEN_SINGLE_CHOICE) {
        binding.nativeSpeakerPlayer.stop()
    }
}
