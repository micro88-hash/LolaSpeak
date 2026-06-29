package com.lolaspeak.lolaspeak.modules.wordspractice.adapters.viewholders

import android.content.Context
import android.view.MotionEvent
import android.view.View
import android.view.ViewGroup
import android.widget.ImageButton
import android.widget.TextView
import androidx.constraintlayout.widget.ConstraintLayout
import com.lolaspeak.lolaspeak.R
import com.lolaspeak.lolaspeak.databinding.WordsBlanksPracticeItemBinding
import com.lolaspeak.lolaspeak.databinding.WordsTaskResultContainerBinding
import com.lolaspeak.lolaspeak.extensions.TextViewExtKt
import com.lolaspeak.lolaspeak.extensions.ViewExtKt
import com.lolaspeak.lolaspeak.helpers.UIHelper
import com.lolaspeak.lolaspeak.modules.languages.helpers.UserLanguageHelper
import com.lolaspeak.lolaspeak.modules.wordspractice.adapters.FillInBlanksWordItemAdapter
import com.lolaspeak.lolaspeak.modules.wordspractice.adapters.SingleChoiceOptionAdapter
import com.lolaspeak.lolaspeak.modules.wordspractice.adapters.WordsPracticeItemsAdapter
import com.lolaspeak.lolaspeak.modules.wordspractice.model.FillInBlanksWordItem
import com.lolaspeak.lolaspeak.modules.wordspractice.model.SingleChoiceOption
import com.lolaspeak.lolaspeak.modules.wordspractice.model.WordAudioItem
import com.lolaspeak.lolaspeak.modules.wordspractice.model.WordsPracticeItem
import com.lolaspeak.lolaspeak.modules.wordspractice.model.WordsPracticeItemResult
import com.lolaspeak.lolaspeak.networking.model.practice.WordIndex
import com.lolaspeak.lolaspeak.networking.model.words.practice.WordsPracticeItemData
import com.lolaspeak.lolaspeak.networking.model.words.practice.WordsPracticeItemOption
import java.util.ArrayList
import java.util.Iterator
import java.util.List
import java.util.Locale
import kotlin.Unit
import kotlin.collections.CollectionsKt
import kotlin.text.CharsKt
import kotlin.text.StringsKt
class BlanksItemViewHolder {
    private var xi: ,
    private val optionsAdapter: SingleChoiceOptionAdapter
    private val parentAdapter: WordsPracticeItemsAdapter
    private var selectedOptionId: Int
    private val wordsAdapter: FillInBlanksWordItemAdapter
    fun BlanksItemViewHolder(r12: WordsBlanksPracticeItemBinding, r13: WordsPracticeItemsAdapter): public {
        /*
        Method dump skipped, instructions count: 239
        To view this dump add '--comments-level debug' option
        */
        throw UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.modules.wordspractice.adapters.viewholders.BlanksItemViewHolder.<init>(com.lolaspeak.lolaspeak.databinding.WordsBlanksPracticeItemBinding, com.lolaspeak.lolaspeak.modules.wordspractice.adapters.WordsPracticeItemsAdapter):void")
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
    fun getWordItems(checked: Boolean): List<FillInBlanksWordItem> {
        WordsPracticeItemData data
        String sentence
        List split$default
        FillInBlanksWordItem.State state
        ArrayList emptyList
        WordsPracticeItemData data2
        List<WordsPracticeItemOption> options
        WordsPracticeItemData data3
        WordsPracticeItemData data4
        WordsPracticeItemData data5
        List<WordsPracticeItemOption> options2
        val item: WordsPracticeItem = getItem()
        if (item == null || (data = item.getData()) == null || (sentence = data.getSentence()) == null || (split$default = split$default((CharSequence) sentence, String[]{" "}, false, 0, 6, (Object) null)) == null) {
        return emptyList()
        val list: List = split$default
        val arrayList: ArrayList = ArrayList(collectionSizeOrDefault(list, 10))
        val i: Int = 0
        for (Object obj : list) {
        val i2: Int = i + 1
        if (i < 0) {
        throwIndexOverflow()
        val str: String = (String) obj
        val wordsPracticeItemOption: WordsPracticeItemOption = null
        boolean contains$default = contains$default((CharSequence) str, (CharSequence) "***", false, 2, (Object) null)
        if (contains$default) {
        val item2: WordsPracticeItem = getItem()
        if (item2 != null && (data5 = item2.getData()) != null && (options2 = data5.getOptions()) != null) {
        val it: Iterator<T> = options2.iterator()
        while (true) {
        if (!it.hasNext()) {
        break
        val next: Any = it.next()
        if (((WordsPracticeItemOption) next).getId() == selectedOptionId) {
        wordsPracticeItemOption = next
        break
        wordsPracticeItemOption = wordsPracticeItemOption
        if (wordsPracticeItemOption == null || (str = wordsPracticeItemOption.getWord()) == null) {
        str = ""
        val str2: String = str
        if (!contains$default) {
        state = FillInBlanksWordItem.State.NORMAL
        } else if (checked) {
        val item3: WordsPracticeItem = getItem()
        if (item3 != null && (data4 = item3.getData()) != null && selectedOptionId == data4.getCorrectId()) {
        state = FillInBlanksWordItem.State.CORRECT
        } else {
        state = FillInBlanksWordItem.State.INCORRECT
        } else {
        state = FillInBlanksWordItem.State.NORMAL
        val state2: State = state
        val item4: WordsPracticeItem = getItem()
        val correctId: Int = ((item4 == null || (data3 = item4.getData()) == null) ? 0 : data3.getCorrectId()) + i
        val item5: WordsPracticeItem = getItem()
        if (item5 == null || (data2 = item5.getData()) == null || (options = data2.getOptions()) == null) {
        emptyList = emptyList()
        } else {
        val list2: List<WordsPracticeItemOption> = options
        val arrayList2: ArrayList = ArrayList(collectionSizeOrDefault(list2, 10))
        val it2: Iterator<T> = list2.iterator()
        while (it2.hasNext()) {
        arrayList2.add(((WordsPracticeItemOption) it2.next()).getWord())
        emptyList = arrayList2
        arrayList.add(FillInBlanksWordItem(correctId, str2, contains$default, emptyList, state2))
        i = i2
        return arrayList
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
        String valueOf
        WordsPracticeItemData data2
        String sentence
        WordsPracticeItemData data3
        List<WordsPracticeItemOption> options
        WordsPracticeItemData data4
        WordsPracticeItemData data5
        WordsPracticeItemData data6
        updateItemLists(true)
        val context: Context = itemView.getContext()
        val wordsTaskResultContainerBinding: WordsTaskResultContainerBinding = binding.resultContainer
        wordsTaskResultContainerBinding.meaningTitle.setVisibility(8)
        wordsTaskResultContainerBinding.meaningText.setVisibility(8)
        val i: Int = 0
        if (context != null) {
        if (isCorrect()) {
        val root: ConstraintLayout = wordsTaskResultContainerBinding.getRoot()
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)")
        val constraintLayout: ConstraintLayout = root
        val layoutParams: LayoutParams = constraintLayout.getLayoutParams()
        if (layoutParams == null) {
        throw NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams")
        val marginLayoutParams: MarginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams
        marginLayoutParams.bottomMargin = UIHelper.dip2px(context, 20.0f)
        constraintLayout.setLayoutParams(marginLayoutParams)
        wordsTaskResultContainerBinding.resultTextView.setTextColor(context.getColor(R.color.warnings_green))
        wordsTaskResultContainerBinding.resultTextView.setText(R.string.screen_unspeakable_modes_answer_bravo)
        wordsTaskResultContainerBinding.resultTextView.setCompoundDrawablesRelativeWithIntrinsicBounds(R.drawable.ic_tick_in_green_circle_20, 0, 0, 0)
        wordsTaskResultContainerBinding.translateButton.setVisibility(8)
        wordsTaskResultContainerBinding.correctSentenceTitle.setVisibility(8)
        wordsTaskResultContainerBinding.correctSentenceText.setVisibility(8)
        } else {
        val item: WordsPracticeItem = getItem()
        val wordsPracticeItemOption: WordsPracticeItemOption = null
        val translation: String = (item == null || (data6 = item.getData()) == null) ? null : data6.getTranslation()
        if (translation != null && translation.length() != 0) {
        wordsTaskResultContainerBinding.translateButton.setVisibility(0)
        val textView: TextView = wordsTaskResultContainerBinding.meaningText
        val item2: WordsPracticeItem = getItem()
        textView.setText((item2 == null || (data5 = item2.getData()) == null) ? null : data5.getTranslation())
        } else {
        wordsTaskResultContainerBinding.translateButton.setVisibility(8)
        val root2: ConstraintLayout = binding.resultContainer.getRoot()
        Intrinsics.checkNotNullExpressionValue(root2, "getRoot(...)")
        val constraintLayout2: ConstraintLayout = root2
        val layoutParams2: LayoutParams = constraintLayout2.getLayoutParams()
        if (layoutParams2 == null) {
        throw NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams")
        val marginLayoutParams2: MarginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams2
        marginLayoutParams2.bottomMargin = UIHelper.dip2px(context, 88.0f)
        constraintLayout2.setLayoutParams(marginLayoutParams2)
        wordsTaskResultContainerBinding.resultTextView.setTextColor(context.getColor(R.color.warnings_red))
        wordsTaskResultContainerBinding.resultTextView.setText(R.string.screen_unspeakable_modes_answer_incorrect)
        wordsTaskResultContainerBinding.resultTextView.setCompoundDrawablesRelativeWithIntrinsicBounds(R.drawable.ic_cross_in_red_circle_20, 0, 0, 0)
        val item3: WordsPracticeItem = getItem()
        if (item3 != null && (data3 = item3.getData()) != null && (options = data3.getOptions()) != null) {
        val it: Iterator<T> = options.iterator()
        while (true) {
        if (!it.hasNext()) {
        break
        val next: Any = it.next()
        val wordsPracticeItemOption2: WordsPracticeItemOption = (WordsPracticeItemOption) next
        val item4: WordsPracticeItem = getItem()
        if (item4 != null && (data4 = item4.getData()) != null && wordsPracticeItemOption2.getId() == data4.getCorrectId()) {
        wordsPracticeItemOption = next
        break
        wordsPracticeItemOption = wordsPracticeItemOption
        if (wordsPracticeItemOption != null) {
        wordsTaskResultContainerBinding.correctSentenceTitle.setVisibility(0)
        wordsTaskResultContainerBinding.correctSentenceText.setVisibility(0)
        val item5: WordsPracticeItem = getItem()
        val str: String = (item5 == null || (data2 = item5.getData()) == null || (sentence = data2.getSentence()) == null) ? "" : sentence
        int indexOf$default = indexOf$default((CharSequence) str, "***", 0, false, 6, (Object) null)
        if (indexOf$default != -1) {
        String replace$default = replace$default(str, "***", wordsPracticeItemOption.getWord(), false, 4, (Object) null)
        if (replace$default.length() > 0) {
        val sb: StringBuilder = StringBuilder()
        val charAt: Char = replace$default.charAt(0)
        if (Character.isLowerCase(charAt)) {
        valueOf = CharsKt.titlecase(charAt, Locale(UserLanguageHelper.ENG_LANG_CODE))
        } else {
        valueOf = String.valueOf(charAt)
        val append: StringBuilder = sb.append((Object) valueOf)
        val substring: String = replace$default.substring(1)
        Intrinsics.checkNotNullExpressionValue(substring, "substring(...)")
        replace$default = append.append(substring).toString()
        val listOf: List = listOf(WordIndex(indexOf$default, wordsPracticeItemOption.getWord().length() + indexOf$default))
        val correctSentenceText: TextView = wordsTaskResultContainerBinding.correctSentenceText
        Intrinsics.checkNotNullExpressionValue(correctSentenceText, "correctSentenceText")
        TextViewExtKt.setText(correctSentenceText, replace$default, listOf, R.color.warnings_green)
        } else {
        wordsTaskResultContainerBinding.correctSentenceText.setText("")
        binding.optionsRecyclerView.setVisibility(8)
        binding.resultContainer.getRoot().animate().alpha(1.0f).setDuration(250L).withLayer().start()
        val item6: WordsPracticeItem = getItem()
        val id: Int = item6 != null ? item6.getId() : 0
        val item7: WordsPracticeItem = getItem()
        if (item7 != null && (data = item7.getData()) != null) {
        i = data.getCorrectId()
        return WordsPracticeItemResult(id, i, isCorrect())
    }
}
