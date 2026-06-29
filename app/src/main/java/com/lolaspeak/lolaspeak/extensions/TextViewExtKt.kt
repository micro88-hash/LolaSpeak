package com.lolaspeak.lolaspeak.extensions

import android.text.SpannableString
import android.text.style.ForegroundColorSpan
import android.widget.TextView
import androidx.core.content.ContextCompat
import com.lolaspeak.lolaspeak.R
import com.lolaspeak.lolaspeak.networking.model.practice.WordIndex
import java.util.Iterator
import java.util.List
import kotlin.jvm.functions.Function1
import kotlin.sequences.SequencesKt
import kotlin.text.MatchResult
import kotlin.text.Regex
fun strikeThrough(textView: TextView) {
    textView.setPaintFlags(textView.getPaintFlags() | 16)
}

fun setLinkingResult(textView: TextView, z: Boolean) {
    val spannableString: SpannableString = SpannableString(textView.getText())
    val regex: Regex = Regex("‿")
    val text: CharSequence = textView.getText()
    Intrinsics.checkNotNullExpressionValue(text, "getText(...)")
    val it: Iterator = SequencesKt.toList(SequencesKt.map(Regex.findAll$default(regex, text, 0, 2, null), Function1() {             override // kotlin.jvm.functions.Function1
    Object invoke(Object obj) {
    int linkingResult$lambda$0
    linkingResult$lambda$0 = TextViewExtKt.setLinkingResult$lambda$0((MatchResult) obj)
    return Integer.valueOf(linkingResult$lambda$0)
    })).iterator()
    while (it.hasNext()) {
    val intValue: Int = ((Number) it.next()).intValue()
    if (intValue > 0 && intValue < textView.getText().length() - 1) {
    spannableString.setSpan(ForegroundColorSpan(ContextCompat.getColor(textView.getContext(), z ? R.color.warnings_green : R.color.warnings_red)), intValue - 1, intValue + 2, 33)
    textView.setText(spannableString, TextView.BufferType.SPANNABLE)
}

fun setText(textView: TextView, text: String, coloringIndices: List<WordIndex>, i: Int) {
    val spannableString: SpannableString = SpannableString(text)
    for (WordIndex wordIndex : coloringIndices) {
    if (wordIndex.getEnd() > text.length()) {
    return
    } else {
    spannableString.setSpan(ForegroundColorSpan(ContextCompat.getColor(textView.getContext(), i)), wordIndex.getStart(), wordIndex.getEnd(), 33)
    textView.setText(spannableString, TextView.BufferType.SPANNABLE)
}

fun clearFormatting(textView: TextView, i: Int) {
    textView.setText(textView.getText().toString())
    if (i != 0) {
    textView.setTextColor(textView.getContext().getColor(i))
}
