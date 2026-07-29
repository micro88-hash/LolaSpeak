package com.lolaspeak.lolaspeak.extensions

import android.graphics.Paint
import android.text.SpannableString
import android.text.Spanned
import android.text.style.ForegroundColorSpan
import android.widget.TextView
import androidx.annotation.ColorRes
import androidx.core.content.ContextCompat
import com.lolaspeak.lolaspeak.R
import com.lolaspeak.lolaspeak.networking.model.practice.WordIndex

fun TextView.strikeThrough() {
    paintFlags = paintFlags or Paint.STRIKE_THRU_TEXT_FLAG
}

fun TextView.setLinkingResult(result: Boolean) {
    val spannableString = SpannableString(text)
    val colorRes = if (result) R.color.warnings_green else R.color.warnings_red
    val textLength = text.length
    Regex("‿").findAll(text).map { it.range.first }.forEach { index ->
        if (index > 0 && index < textLength - 1) {
            spannableString.setSpan(
                ForegroundColorSpan(ContextCompat.getColor(context, colorRes)),
                index - 1,
                index + 2,
                Spanned.SPAN_EXCLUSIVE_EXCLUSIVE,
            )
        }
    }
    setText(spannableString, TextView.BufferType.SPANNABLE)
}

fun TextView.setText(text: String, coloringIndices: List<WordIndex>, @ColorRes colorRes: Int) {
    val spannableString = SpannableString(text)
    for (wordIndex in coloringIndices) {
        if (wordIndex.end > text.length) {
            return
        }
        spannableString.setSpan(
            ForegroundColorSpan(ContextCompat.getColor(context, colorRes)),
            wordIndex.start,
            wordIndex.end,
            Spanned.SPAN_EXCLUSIVE_EXCLUSIVE,
        )
    }
    setText(spannableString, TextView.BufferType.SPANNABLE)
}

fun TextView.clearFormatting(@ColorRes colorRes: Int = 0) {
    text = text.toString()
    if (colorRes != 0) {
        setTextColor(context.getColor(colorRes))
    }
}
