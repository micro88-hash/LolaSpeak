package com.lolaspeak.lolaspeak.components

import android.R
import android.content.Context
import android.content.res.Resources
import android.util.AttributeSet
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.LinearLayout
import android.widget.ProgressBar
import androidx.media3.extractor.AacUtil
import com.facebook.appevents.internal.ViewHierarchyConstants
import com.google.android.flexbox.FlexboxLayout
import com.lolaspeak.lolaspeak.databinding.MultiProgressLineBinding
import com.lolaspeak.lolaspeak.helpers.UIHelper
import io.sentry.Session
import io.sentry.protocol.ViewHierarchyNode
import java.util.ArrayList
import kotlin.collections.ArraysKt
import kotlin.collections.IndexedValue
class MultiProgressLine : LinearLayout {
    private var xi: ,
    private val binding: MultiProgressLineBinding
    private var children: Array<ProgressBar>
    fun MultiProgressLine(context: Context): public {
        this(context, null, 0, 6, null)
    }
    fun MultiProgressLine(context: Context, attributeSet: AttributeSet): public {
        this(context, attributeSet, 0, 4, null)
    }
    fun MultiProgressLine(context: Context, attributeSet: AttributeSet, i: Int): public {
        super(context, attributeSet, i)
        val inflate: MultiProgressLineBinding = MultiProgressLineBinding.inflate(LayoutInflater.from(context), this, true)
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)")
        binding = inflate
        children = ProgressBar[0]
    }
    fun setProgress(idx: Int, progress: Int): Unit {
        if (idx >= 0) {
        val progressBarArr: Array<ProgressBar> = children
        if (idx > progressBarArr.length - 1) {
        return
        for (IndexedValue indexedValue : withIndex(progressBarArr)) {
        if (indexedValue.getIndex() < idx) {
        ((ProgressBar) indexedValue.getValue()).setProgress(AacUtil.AAC_LC_MAX_RATE_BYTES_PER_SECOND)
        } else if (indexedValue.getIndex() == idx) {
        ((ProgressBar) indexedValue.getValue()).setProgress(progress)
        } else {
        ((ProgressBar) indexedValue.getValue()).setProgress(0)
    }
    fun configure(count: Int): Unit {
        val arrayList: ArrayList = ArrayList()
        if (1 <= count) {
        val i: Int = 1
        while (true) {
        val progressBar: ProgressBar = ProgressBar(getContext(), null, R.attr.progressBarStyleHorizontal)
        progressBar.setId(i)
        val newTheme: Theme = getResources().newTheme()
        Intrinsics.checkNotNullExpressionValue(newTheme, "newTheme(...)")
        newTheme.applyStyle(R.attr.progressBarStyleHorizontal, true)
        progressBar.setProgressDrawable(getResources().getDrawable(com.lolaspeak.lolaspeak.R.drawable.multi_progress_drawable, newTheme))
        progressBar.setMax(AacUtil.AAC_LC_MAX_RATE_BYTES_PER_SECOND)
        arrayList.add(progressBar)
        val progressBar2: ProgressBar = progressBar
        binding.multiplyProgressContainer.addView(progressBar2)
        setupView(progressBar2)
        if (i == count) {
        break
        } else {
        i++
        children = (ProgressBar[]) arrayList.toArray(ProgressBar[0])
    }
    fun setupView(view: View): Unit {
        view.setBackgroundColor(-1)
        val layoutParams: LayoutParams = view.getLayoutParams()
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type com.google.android.flexbox.FlexboxLayout.LayoutParams")
        val layoutParams2: LayoutParams = (FlexboxLayout.LayoutParams) layoutParams
        layoutParams2.height = -1
        layoutParams2.width = -1
        val context: Context = getContext()
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)")
        layoutParams2.setMarginStart(UIHelper.dip2px(context, 4.0f))
        val context2: Context = getContext()
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)")
        layoutParams2.setMarginEnd(UIHelper.dip2px(context2, 4.0f))
        view.setLayoutParams(layoutParams2)
    }
}
