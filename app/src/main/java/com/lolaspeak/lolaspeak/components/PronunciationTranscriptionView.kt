package com.lolaspeak.lolaspeak.components

import android.content.Context
import android.text.Spannable
import android.text.SpannableString
import android.text.style.ForegroundColorSpan
import android.util.AttributeSet
import android.widget.TextView
import androidx.appcompat.widget.AppCompatTextView
import androidx.core.content.ContextCompat
import com.lolaspeak.lolaspeak.R
import com.lolaspeak.lolaspeak.networking.model.practice.WordIndex
import com.lolaspeak.lolaspeak.services.pronunciation.model.ProcessedPronunciationResult
import io.sentry.Session
import java.util.ArrayList
import java.util.Iterator
import java.util.List
import kotlin.collections.CollectionsKt
import kotlin.jvm.functions.Function1
import kotlin.sequences.SequencesKt
import kotlin.text.MatchResult
import kotlin.text.Regex
class PronunciationTranscriptionView : AppCompatTextView {
    private var xi: ,
    fun PronunciationTranscriptionView(context: Context, attributeSet: AttributeSet): public {
        this(context, attributeSet, 0, 4, null)
    }
    fun PronunciationTranscriptionView(context: Context, attributeSet: AttributeSet, i: Int): public {
        super(context, attributeSet, i)
        setTextColor(context.getColor(R.color.text_label04))
    }
    fun clearFormatting(): Unit {
        setText(getText().toString())
    }
    fun setTargetSymbols(targetSymbols: List<String>): Unit {
        if (targetSymbols.isEmpty()) {
        return
        val spannableString: SpannableString = SpannableString(getText())
        val list: List<String> = targetSymbols
        val arrayList: ArrayList = ArrayList(collectionSizeOrDefault(list, 10))
        val it: Iterator<T> = list.iterator()
        while (it.hasNext()) {
        val regex: Regex = Regex((String) it.next())
        val text: CharSequence = getText()
        Intrinsics.checkNotNullExpressionValue(text, "getText(...)")
        arrayList.add(SequencesKt.toList(SequencesKt.map(Regex.findAll$default(regex, text, 0, 2, null), Function1() {                 override // kotlin.jvm.functions.Function1
        Object invoke(Object obj) {
        WordIndex targetSymbols$lambda$0$0
        targetSymbols$lambda$0$0 = PronunciationTranscriptionView.setTargetSymbols$lambda$0$0((MatchResult) obj)
        return targetSymbols$lambda$0$0
        })))
        val flatten: List<WordIndex> = flatten(arrayList)
        if (flatten.isEmpty()) {
        return
        for (WordIndex wordIndex : flatten) {
        spannableString.setSpan(ForegroundColorSpan(ContextCompat.getColor(getContext(), R.color.warnings_blue)), wordIndex.getStart(), wordIndex.getEnd(), 33)
        setText(spannableString, TextView.BufferType.SPANNABLE)
    }
    fun setPronunciationResult(result: ProcessedPronunciationResult): Unit {
        val spannableString: SpannableString = SpannableString(result.getTranscription())
        setSpanWithIndices(spannableString, result.getIncorrectIndices(), ContextCompat.getColor(getContext(), R.color.warnings_red))
        setSpanWithIndices(spannableString, result.getCorrectIndices(), ContextCompat.getColor(getContext(), R.color.warnings_green))
        setSpanWithIndices(spannableString, result.getErrorIndices(), ContextCompat.getColor(getContext(), R.color.warnings_yellow))
        setText(spannableString, TextView.BufferType.SPANNABLE)
    }
    fun setSpanWithIndices(spannable: Spannable, indices: List<WordIndex>, color: Int): Unit {
        for (WordIndex wordIndex : indices) {
        if (wordIndex.getEnd() > spannable.length()) {
        wordIndex.setEnd(spannable.length())
        spannable.setSpan(ForegroundColorSpan(color), wordIndex.getStart(), wordIndex.getEnd(), 33)
    }
}
