package com.lolaspeak.lolaspeak.modules.speak.components

import android.content.Context
import android.content.res.TypedArray
import android.util.AttributeSet
import android.view.LayoutInflater
import android.view.View
import android.widget.FrameLayout
import android.widget.TextView
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs
import com.lolaspeak.lolaspeak.R
import com.lolaspeak.lolaspeak.components.RecyclerViewSpacerItemDecoration
import com.lolaspeak.lolaspeak.databinding.SpeakSectionComponentBinding
import com.lolaspeak.lolaspeak.extensions.ViewExtKt
import com.lolaspeak.lolaspeak.helpers.BackgroundFactory
import com.lolaspeak.lolaspeak.helpers.UIHelper
import com.lolaspeak.lolaspeak.modules.speak.adapters.SpeakListItemAdapter
import com.lolaspeak.lolaspeak.modules.speak.model.SpeakListItem
import com.lolaspeak.lolaspeak.modules.speak.model.SpeakPracticeType
import io.sentry.Session
import java.util.List
import kotlin.Unit
import kotlin.collections.CollectionsKt
import kotlin.jvm.functions.Function0
import kotlin.jvm.functions.Function1
class SpeakSectionComponent : FrameLayout {
    private var xi: ,
    private var onAllClickListener: Function0<Unit>
    private var onItemClickListener: Unit>
    private val speakListItemAdapter: SpeakListItemAdapter
    private var speakListItems: List<SpeakListItem>
    private var speakPracticeType: SpeakPracticeType
    fun SpeakSectionComponent(context: Context): public {
        this(context, null, 0, 6, null)
    }
    fun SpeakSectionComponent(context: Context, attributeSet: AttributeSet): public {
        this(context, attributeSet, 0, 4, null)
    }
    fun SpeakSectionComponent(context: Context, attributeSet: AttributeSet, i: Int): public {
        super(context, attributeSet, i)
        val inflate: SpeakSectionComponentBinding = SpeakSectionComponentBinding.inflate(LayoutInflater.from(context), this, true)
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)")
        binding = inflate
        speakPracticeType = SpeakPracticeType.FREE_SPEAKING
        speakListItems = emptyList()
        val SpeakSectionComponent: Array<Int> = R.styleable.SpeakSectionComponent
        Intrinsics.checkNotNullExpressionValue(SpeakSectionComponent, "SpeakSectionComponent")
        val obtainStyledAttributes: TypedArray = context.obtainStyledAttributes(attributeSet, SpeakSectionComponent, i, 0)
        val i2: Int = R.styleable.SpeakSectionComponent_speakPracticeType
        val speakPracticeType: SpeakPracticeType = SpeakPracticeType.FREE_SPEAKING
        val i3: Int = obtainStyledAttributes.getInt(i2, -1)
        speakPracticeType = i3 >= 0 ? SpeakPracticeType.values()[i3] : speakPracticeType
        obtainStyledAttributes.recycle()
        inflate.iconImage.setImageResource(speakPracticeType.getIconRes())
        inflate.titleLabel.setText(speakPracticeType.getTitleRes())
        inflate.allButton.setBackground(BackgroundFactory.INSTANCE.secondaryButton(context, 16.0f, 1.0f))
        inflate.allButton.setOnClickListener(View.OnClickListener() {             override // android.view.View.OnClickListener
        void onClick(View view) {
        SpeakSectionComponent.lambda$1$0(SpeakSectionComponentBinding.this, this, view)
        })
        inflate.itemsRecyclerView.setItemAnimator(null)
        inflate.itemsRecyclerView.setLayoutManager(LinearLayoutManager(context, 0, false))
        inflate.itemsRecyclerView.addItemDecoration(RecyclerViewSpacerItemDecoration(0, UIHelper.dip2px(context, 16.0f), false, 5, null))
        val speakListItemAdapter: SpeakListItemAdapter = SpeakListItemAdapter(Function1() {             override // kotlin.jvm.functions.Function1
        Object invoke(Object obj) {
        return SpeakSectionComponent.lambda$1$1(SpeakSectionComponentBinding.this, this, (SpeakListItem) obj)
        })
        speakListItemAdapter = speakListItemAdapter
        inflate.itemsRecyclerView.setAdapter(speakListItemAdapter)
    }
    private var allButton: TextView
    private var function0: Function0<Unit>
    private var itemsRecyclerView: RecyclerView
    private var function1: Unit>
    fun setItems(items: List<SpeakListItem>): Unit {
        if (Intrinsics.areEqual(speakListItems, items)) {
        return
        speakListItems = items
        speakListItemAdapter.submitList(items, Runnable() {             override // java.lang.Runnable
        void run() {
        SpeakSectionComponent.setItems$lambda$0(SpeakSectionComponent.this)
        })
    }
    fun Runnable(): new {
        override // java.lang.Runnable
        void run() {
        SpeakSectionComponent.setItems$lambda$0$0(SpeakSectionComponent.this)
    }
    fun setOnAllClickListener(listener: Function0<Unit>): Unit {
        onAllClickListener = listener
    }
    fun setOnItemClickListener(listener: Function1<SpeakListItem, Unit>): Unit {
        onItemClickListener = listener
    }
}
