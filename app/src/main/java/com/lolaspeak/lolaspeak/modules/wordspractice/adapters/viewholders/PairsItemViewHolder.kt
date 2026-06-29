package com.lolaspeak.lolaspeak.modules.wordspractice.adapters.viewholders

import android.content.Context
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.lolaspeak.lolaspeak.R
import com.lolaspeak.lolaspeak.databinding.WordsPairsPracticeItemBinding
import com.lolaspeak.lolaspeak.modules.wordspractice.adapters.SingleChoiceAudioAdapter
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
import java.util.Queue
import java.util.Set
import kotlin.Unit
import kotlin.collections.CollectionsKt
import kotlin.jvm.functions.Function1
class PairsItemViewHolder {
    private var k: ,
    private val matchedIds: Set<Integer>
    private val parentAdapter: WordsPracticeItemsAdapter
    private var selectedTranslationId: Int
    private var selectedWordId: Int
    private val translationsAdapter: SingleChoiceOptionAdapter
    private var translationsQueue: Queue<Integer>
    private var translationsSource: List<WordsPracticeItemOption>
    private var wordAudioPlaying: Boolean
    private var wordsAdapter: ViewHolder>
    private var wordsQueue: Queue<Integer>
    private var wordsSource: List<WordsPracticeItemOption>
    fun PairsItemViewHolder(r9: WordsPairsPracticeItemBinding, r10: WordsPracticeItemsAdapter): public {
        /*
        Method dump skipped, instructions count: 255
        To view this dump add '--comments-level debug' option
        */
        throw UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.modules.wordspractice.adapters.viewholders.PairsItemViewHolder.<init>(com.lolaspeak.lolaspeak.databinding.WordsPairsPracticeItemBinding, com.lolaspeak.lolaspeak.modules.wordspractice.adapters.WordsPracticeItemsAdapter):void")
    }
    fun getSelectedWord(): WordsPracticeItemOption {
        Object obj
        val it: Iterator<T> = wordsSource.iterator()
        while (true) {
        if (!it.hasNext()) {
        obj = null
        break
        obj = it.next()
        if (((WordsPracticeItemOption) obj).getId() == selectedWordId) {
        break
        return (WordsPracticeItemOption) obj
    }
    fun bind(item: WordsPracticeItem): Unit {
        setItem(item)
        wordsAdapter = item.getKind() == WordsPracticeItemKind.LISTEN_PAIRS ? SingleChoiceAudioAdapter(true, Function1() {             override // kotlin.jvm.functions.Function1
        Object invoke(Object obj) {
        Unit bind$lambda$0
        bind$lambda$0 = PairsItemViewHolder.bind$lambda$0(PairsItemViewHolder.this, ((Integer) obj).intValue())
        return bind$lambda$0
        }) : SingleChoiceOptionAdapter(true, true, Function1() {             override // kotlin.jvm.functions.Function1
        Object invoke(Object obj) {
        Unit bind$lambda$1
        bind$lambda$1 = PairsItemViewHolder.bind$lambda$1(PairsItemViewHolder.this, ((Integer) obj).intValue())
        return bind$lambda$1
        })
        binding.wordsRecyclerView.setAdapter(wordsAdapter)
        translationsSource = shuffled(item.getData().getOptions())
        wordsSource = shuffled(item.getData().getOptions())
        selectedTranslationId = -1
        selectedWordId = -1
        wordAudioPlaying = false
        matchedIds.clear()
        translationsQueue.clear()
        wordsQueue.clear()
        ListAdapter<SingleChoiceOption, RecyclerView.ViewHolder> listAdapter = wordsAdapter
        if (listAdapter != null) {
        listAdapter.submitList(null)
        translationsAdapter.submitList(null)
        binding.resultTextView.setAlpha(0.0f)
        val task: String = item.getData().getTask()
        if (task == null || task.length() == 0) {
        binding.taskDescriptionTextView.setText(item.getKind().getDescriptionRes())
        } else {
        binding.taskDescriptionTextView.setText(item.getData().getTask())
        updateLists()
    }
    fun onWordAudioDone(): Unit {
        if (wordAudioPlaying) {
        wordAudioPlaying = false
        updateLists()
    }
    fun onTranslationSelected(id: Int): Unit {
        selectedTranslationId = id
        if (selectedWordId != -1) {
        onSecondOptionSelected()
        } else {
        updateLists()
    }
    fun onWordSelected(id: Int): Unit {
        selectedWordId = id
        wordAudioPlaying = true
        val selectedWord: WordsPracticeItemOption = getSelectedWord()
        if (selectedWord != null) {
        parentAdapter.getOnWordAudio().invoke(WordAudioItem(selectedWord))
        if (selectedTranslationId != -1) {
        onSecondOptionSelected()
        } else {
        updateLists()
    }
    fun onSecondOptionSelected(): Unit {
        WordsPracticeItemData data
        List<WordsPracticeItemOption> options
        val i: Int = selectedTranslationId
        val i2: Int = selectedWordId
        if (i == i2) {
        matchedIds.add(Integer.valueOf(i2))
        translationsQueue.add(Integer.valueOf(selectedTranslationId))
        wordsQueue.add(Integer.valueOf(selectedWordId))
        updateLists()
        selectedTranslationId = -1
        selectedWordId = -1
        val item: WordsPracticeItem = getItem()
        if (item != null && (data = item.getData()) != null && (options = data.getOptions()) != null && matchedIds.size() == options.size()) {
        translationsQueue.clear()
        wordsQueue.clear()
        parentAdapter.getOnCheck().invoke()
        return
        itemView.postDelayed(Runnable() {             override // java.lang.Runnable
        void run() {
        PairsItemViewHolder.onSecondOptionSelected$lambda$0(PairsItemViewHolder.this)
        }, 500L)
    }
    fun updateLists(): Unit {
        translationsAdapter.submitList(getTranslationsOptions())
        ListAdapter<SingleChoiceOption, RecyclerView.ViewHolder> listAdapter = wordsAdapter
        if (listAdapter != null) {
        listAdapter.submitList(getWordsOptions())
    }
    fun getTranslationsOptions(): List<SingleChoiceOption> {
        SingleChoiceOption.State state
        String word
        WordsPracticeItemData data
        List<WordsPracticeItemOption> options
        val list: List<WordsPracticeItemOption> = translationsSource
        val arrayList: ArrayList = ArrayList(collectionSizeOrDefault(list, 10))
        for (WordsPracticeItemOption wordsPracticeItemOption : list) {
        val item: WordsPracticeItem = getItem()
        if (item != null && (data = item.getData()) != null && (options = data.getOptions()) != null && matchedIds.size() == options.size()) {
        state = SingleChoiceOption.State.SELECTED_CORRECT_TEXT
        } else if (translationsQueue.contains(Integer.valueOf(wordsPracticeItemOption.getId()))) {
        if (matchedIds.contains(Integer.valueOf(wordsPracticeItemOption.getId()))) {
        state = SingleChoiceOption.State.SELECTED_CORRECT_TEXT
        } else {
        state = SingleChoiceOption.State.SELECTED_INCORRECT
        } else if (matchedIds.contains(Integer.valueOf(wordsPracticeItemOption.getId()))) {
        state = SingleChoiceOption.State.SELECTED_CORRECT_TEXT
        } else if (wordsPracticeItemOption.getId() == selectedTranslationId) {
        state = SingleChoiceOption.State.SELECTED
        } else {
        state = SingleChoiceOption.State.NORMAL
        val state2: State = state
        val item2: WordsPracticeItem = getItem()
        if (item2 == null || !item2.getTranslationsEnabled()) {
        word = wordsPracticeItemOption.getWord()
        } else {
        word = wordsPracticeItemOption.getTranslation()
        if (word == null) {
        word = ""
        arrayList.add(SingleChoiceOption(wordsPracticeItemOption.getId(), word, state2, 0, 8, null))
        return arrayList
    }
    fun getWordsOptions(): List<SingleChoiceOption> {
        SingleChoiceOption.State state
        WordsPracticeItem item
        WordsPracticeItem item2
        WordsPracticeItem item3
        WordsPracticeItemData data
        List<WordsPracticeItemOption> options
        val list: List<WordsPracticeItemOption> = wordsSource
        val arrayList: ArrayList = ArrayList(collectionSizeOrDefault(list, 10))
        val i: Int = 0
        for (Object obj : list) {
        val i2: Int = i + 1
        if (i < 0) {
        throwIndexOverflow()
        val wordsPracticeItemOption: WordsPracticeItemOption = (WordsPracticeItemOption) obj
        val item4: WordsPracticeItem = getItem()
        if (item4 != null && (data = item4.getData()) != null && (options = data.getOptions()) != null && matchedIds.size() == options.size()) {
        val item5: WordsPracticeItem = getItem()
        if (item5 != null && item5.getTranslationsEnabled()) {
        state = SingleChoiceOption.State.SELECTED_CORRECT_TEXT
        } else {
        state = SingleChoiceOption.State.SELECTED_CORRECT_WAVE
        } else if (wordsQueue.contains(Integer.valueOf(wordsPracticeItemOption.getId()))) {
        if (matchedIds.contains(Integer.valueOf(wordsPracticeItemOption.getId()))) {
        val item6: WordsPracticeItem = getItem()
        if ((item6 != null ? item6.getKind() : null) == WordsPracticeItemKind.LISTEN_PAIRS && ((item2 = getItem()) == null || !item2.getTranslationsEnabled())) {
        state = SingleChoiceOption.State.SELECTED_CORRECT_WAVE
        } else {
        state = SingleChoiceOption.State.SELECTED_CORRECT_TEXT
        } else {
        state = SingleChoiceOption.State.SELECTED_INCORRECT
        } else if (matchedIds.contains(Integer.valueOf(wordsPracticeItemOption.getId()))) {
        val item7: WordsPracticeItem = getItem()
        if ((item7 != null ? item7.getKind() : null) == WordsPracticeItemKind.LISTEN_PAIRS && ((item = getItem()) == null || !item.getTranslationsEnabled())) {
        state = SingleChoiceOption.State.SELECTED_CORRECT_WAVE
        } else {
        state = SingleChoiceOption.State.SELECTED_CORRECT_TEXT
        } else if (wordsPracticeItemOption.getId() == selectedWordId) {
        if (wordAudioPlaying) {
        state = SingleChoiceOption.State.SELECTED_PLAYING
        } else {
        state = SingleChoiceOption.State.SELECTED
        } else {
        state = SingleChoiceOption.State.NORMAL
        val item8: WordsPracticeItem = getItem()
        arrayList.add(SingleChoiceOption(wordsPracticeItemOption.getId(), ((item8 != null ? item8.getKind() : null) != WordsPracticeItemKind.LISTEN_PAIRS || ((item3 = getItem()) != null && item3.getTranslationsEnabled())) ? wordsPracticeItemOption.getWord() : "", state, i))
        i = i2
        return arrayList
    }
    fun check(): WordsPracticeItemResult {
        WordsPracticeItemData data
        val context: Context = itemView.getContext()
        val i: Int = 0
        if (context != null) {
        binding.resultTextView.setTextColor(context.getColor(R.color.warnings_green))
        binding.resultTextView.setText(R.string.screen_unspeakable_modes_answer_bravo)
        binding.resultTextView.setCompoundDrawablesRelativeWithIntrinsicBounds(R.drawable.ic_tick_in_green_circle_20, 0, 0, 0)
        binding.resultTextView.animate().alpha(1.0f).setDuration(250L).withLayer().start()
        val item: WordsPracticeItem = getItem()
        val id: Int = item != null ? item.getId() : 0
        val item2: WordsPracticeItem = getItem()
        if (item2 != null && (data = item2.getData()) != null) {
        i = data.getCorrectId()
        return WordsPracticeItemResult(id, i, true)
    }
}
