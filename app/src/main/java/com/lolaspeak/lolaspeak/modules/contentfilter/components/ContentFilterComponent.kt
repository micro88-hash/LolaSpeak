package com.lolaspeak.lolaspeak.modules.contentfilter.components

import android.content.Context
import android.util.AttributeSet
import android.view.LayoutInflater
import android.view.MotionEvent
import android.view.View
import android.widget.FrameLayout
import android.widget.ImageButton
import android.widget.ImageView
import android.widget.LinearLayout
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs
import com.lolaspeak.lolaspeak.R
import com.lolaspeak.lolaspeak.databinding.SpeakFilterComponentBinding
import com.lolaspeak.lolaspeak.extensions.ViewExtKt
import com.lolaspeak.lolaspeak.helpers.BackgroundFactory
import com.lolaspeak.lolaspeak.modules.contentfilter.model.ContentFilter
import com.lolaspeak.lolaspeak.modules.contentfilter.model.ContentFilterKind
import com.lolaspeak.lolaspeak.networking.DownloadImageTask
import io.sentry.Session
import kotlin.NoWhenBranchMatchedException
import kotlin.Unit
import kotlin.jvm.functions.Function0
import kotlin.jvm.functions.Function1
class ContentFilterComponent : FrameLayout {
    private var xi: ,
    private var onFilterButtonClicked: Unit>
    private var onRemoveButtonClicked: Function0<Unit>
    fun ContentFilterComponent(context: Context): public {
        this(context, null, 2, 0 == true ? 1 : 0)
    }
    fun ContentFilterComponent(context: Context, attributeSet: AttributeSet): public {
        super(context, attributeSet)
        val inflate: SpeakFilterComponentBinding = SpeakFilterComponentBinding.inflate(LayoutInflater.from(context), this, true)
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)")
        binding = inflate
        inflate.removeFiltersButton.setOnClickListener(View.OnClickListener() {             override // android.view.View.OnClickListener
        void onClick(View view) {
        ContentFilterComponent._init_$lambda$0(ContentFilterComponent.this, view)
        })
        inflate.levelButton.setOnClickListener(View.OnClickListener() {             override // android.view.View.OnClickListener
        void onClick(View view) {
        ContentFilterComponent._init_$lambda$1(ContentFilterComponent.this, view)
        })
        inflate.categoryButton.setOnClickListener(View.OnClickListener() {             override // android.view.View.OnClickListener
        void onClick(View view) {
        ContentFilterComponent._init_$lambda$2(ContentFilterComponent.this, view)
        })
        resetFilters()
    }
    private var function0: Function0<Unit>
    private var function1: Unit>
    private var function1: Unit>
    fun resetFilters(): Unit {
        val speakFilterComponentBinding: SpeakFilterComponentBinding = binding
        val removeFiltersButton: ImageButton = speakFilterComponentBinding.removeFiltersButton
        Intrinsics.checkNotNullExpressionValue(removeFiltersButton, "removeFiltersButton")
        removeFiltersButton.setVisibility(8)
        val levelChevron: ImageView = speakFilterComponentBinding.levelChevron
        Intrinsics.checkNotNullExpressionValue(levelChevron, "levelChevron")
        levelChevron.setVisibility(0)
        val levelImage: ImageView = speakFilterComponentBinding.levelImage
        Intrinsics.checkNotNullExpressionValue(levelImage, "levelImage")
        levelImage.setVisibility(8)
        speakFilterComponentBinding.levelImage.setImageResource(R.color.transparent)
        val linearLayout: LinearLayout = speakFilterComponentBinding.levelButton
        val backgroundFactory: BackgroundFactory = BackgroundFactory.INSTANCE
        val context: Context = getContext()
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)")
        linearLayout.setBackground(backgroundFactory.listItemNormal(context, 16.0f, 1.0f))
        speakFilterComponentBinding.levelText.setText(R.string.screen_speak_filter_all_levels)
        val categoryChevron: ImageView = speakFilterComponentBinding.categoryChevron
        Intrinsics.checkNotNullExpressionValue(categoryChevron, "categoryChevron")
        categoryChevron.setVisibility(0)
        val categoryImage: ImageView = speakFilterComponentBinding.categoryImage
        Intrinsics.checkNotNullExpressionValue(categoryImage, "categoryImage")
        categoryImage.setVisibility(8)
        speakFilterComponentBinding.categoryImage.setImageResource(R.color.transparent)
        val linearLayout2: LinearLayout = speakFilterComponentBinding.categoryButton
        val backgroundFactory2: BackgroundFactory = BackgroundFactory.INSTANCE
        val context2: Context = getContext()
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)")
        linearLayout2.setBackground(backgroundFactory2.listItemNormal(context2, 16.0f, 1.0f))
        speakFilterComponentBinding.categoryText.setText(R.string.screen_speak_filter_all_categories)
    }
    fun setFilter(contentFilter: ContentFilter): Unit {
        val speakFilterComponentBinding: SpeakFilterComponentBinding = binding
        val removeFiltersButton: ImageButton = speakFilterComponentBinding.removeFiltersButton
        Intrinsics.checkNotNullExpressionValue(removeFiltersButton, "removeFiltersButton")
        removeFiltersButton.setVisibility(0)
        val i: Int = WhenMappings.$EnumSwitchMapping$0[contentFilter.getKind().ordinal()]
        if (i == 1) {
        val levelChevron: ImageView = speakFilterComponentBinding.levelChevron
        Intrinsics.checkNotNullExpressionValue(levelChevron, "levelChevron")
        levelChevron.setVisibility(8)
        val levelImage: ImageView = speakFilterComponentBinding.levelImage
        Intrinsics.checkNotNullExpressionValue(levelImage, "levelImage")
        levelImage.setVisibility(0)
        speakFilterComponentBinding.levelImage.setImageResource(contentFilter.getImageResId())
        val linearLayout: LinearLayout = speakFilterComponentBinding.levelButton
        val backgroundFactory: BackgroundFactory = BackgroundFactory.INSTANCE
        val context: Context = getContext()
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)")
        linearLayout.setBackground(backgroundFactory.listItemSelected(context, 16.0f, 1.0f))
        speakFilterComponentBinding.levelText.setText(contentFilter.getTitleResId())
        return
        if (i != 2) {
        throw NoWhenBranchMatchedException()
        val categoryChevron: ImageView = speakFilterComponentBinding.categoryChevron
        Intrinsics.checkNotNullExpressionValue(categoryChevron, "categoryChevron")
        categoryChevron.setVisibility(8)
        val categoryImage: ImageView = speakFilterComponentBinding.categoryImage
        Intrinsics.checkNotNullExpressionValue(categoryImage, "categoryImage")
        categoryImage.setVisibility(0)
        val categoryImage2: ImageView = speakFilterComponentBinding.categoryImage
        Intrinsics.checkNotNullExpressionValue(categoryImage2, "categoryImage")
        DownloadImageTask.execute$default(DownloadImageTask(categoryImage2), contentFilter.getImageUrl(), null, 2, null)
        val linearLayout2: LinearLayout = speakFilterComponentBinding.categoryButton
        val backgroundFactory2: BackgroundFactory = BackgroundFactory.INSTANCE
        val context2: Context = getContext()
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)")
        linearLayout2.setBackground(backgroundFactory2.listItemSelected(context2, 16.0f, 1.0f))
        speakFilterComponentBinding.categoryText.setText(contentFilter.getTitleText())
    }
    fun setOnRemoveButtonClickListener(listener: Function0<Unit>): Unit {
        onRemoveButtonClicked = listener
    }
    fun setOnFilterButtonClickListener(listener: Function1<ContentFilterKind, Unit>): Unit {
        onFilterButtonClicked = listener
    }
    fun onInterceptTouchEvent(e: MotionEvent): Boolean {
        getParent().requestDisallowInterceptTouchEvent(true)
        return super.onInterceptTouchEvent(e)
    }
}
