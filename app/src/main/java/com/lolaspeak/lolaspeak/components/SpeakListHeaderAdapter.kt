package com.lolaspeak.lolaspeak.components

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.lolaspeak.lolaspeak.components.SpeakListHeaderAdapter
import com.lolaspeak.lolaspeak.databinding.SpeakListHeaderBinding
import com.lolaspeak.lolaspeak.modules.contentfilter.components.ContentFilterComponent
import com.lolaspeak.lolaspeak.modules.contentfilter.model.ContentFilter
import com.lolaspeak.lolaspeak.modules.contentfilter.model.ContentFilterKind
import com.lolaspeak.lolaspeak.modules.speak.model.SpeakPracticeType
import kotlin.Unit
import kotlin.jvm.functions.Function0
import kotlin.jvm.functions.Function1
class SpeakListHeaderAdapter {
    private var xi: ,
    private var isFilterVisible: Boolean
    private val onCloseClickListener: Function0<Unit>
    private var onFilterButtonClickListener: Unit>
    private val onRemoveFilterClickListener: Function0<Unit>
    private var practiceKind: SpeakPracticeType
    fun getItemCount(): Int {
        return 1
    }
    fun SpeakListHeaderAdapter(onCloseClickListener: Function0<Unit>, onRemoveFilterClickListener: Function0<Unit>, onFilterButtonClickListener: Function1<ContentFilterKind, Unit>): public {
        onCloseClickListener = onCloseClickListener
        onRemoveFilterClickListener = onRemoveFilterClickListener
        onFilterButtonClickListener = onFilterButtonClickListener
    }
    fun ViewHolder(speakListHeaderAdapter: SpeakListHeaderAdapter, binding: SpeakListHeaderBinding): public {
        super(binding.getRoot())
        this$0 = speakListHeaderAdapter
        binding = binding
        binding.closeButton.setOnClickListener(View.OnClickListener() {                 override // android.view.View.OnClickListener
        void onClick(View view) {
        SpeakListHeaderAdapter.ViewHolder._init_$lambda$0(SpeakListHeaderAdapter.this, view)
        })
        binding.contentFilterComponent.setOnFilterButtonClickListener(Function1() {                 override // kotlin.jvm.functions.Function1
        Object invoke(Object obj) {
        Unit _init_$lambda$1
        _init_$lambda$1 = SpeakListHeaderAdapter.ViewHolder._init_$lambda$1(SpeakListHeaderAdapter.this, (ContentFilterKind) obj)
        return _init_$lambda$1
        })
        binding.contentFilterComponent.setOnRemoveButtonClickListener(Function0() {                 override // kotlin.jvm.functions.Function0
        Object invoke() {
        Unit _init_$lambda$2
        _init_$lambda$2 = SpeakListHeaderAdapter.ViewHolder._init_$lambda$2(SpeakListHeaderAdapter.this)
        return _init_$lambda$2
        })
    }
    fun bind(): Unit {
        val speakListHeaderBinding: SpeakListHeaderBinding = binding
        val speakListHeaderAdapter: SpeakListHeaderAdapter = this$0
        if (speakListHeaderAdapter.practiceKind != null) {
        speakListHeaderBinding.iconImage.setVisibility(0)
        val imageView: ImageView = speakListHeaderBinding.iconImage
        val speakPracticeType: SpeakPracticeType = speakListHeaderAdapter.practiceKind
        Intrinsics.checkNotNull(speakPracticeType)
        imageView.setImageResource(speakPracticeType.getIconRes())
        val textView: TextView = speakListHeaderBinding.titleLabel
        val speakPracticeType2: SpeakPracticeType = speakListHeaderAdapter.practiceKind
        Intrinsics.checkNotNull(speakPracticeType2)
        textView.setText(speakPracticeType2.getTitleRes())
        } else {
        speakListHeaderBinding.iconImage.setVisibility(8)
        speakListHeaderBinding.titleLabel.setText("")
        speakListHeaderBinding.contentFilterComponent.setVisibility(speakListHeaderAdapter.isFilterVisible ? 0 : 8)
        if (speakListHeaderAdapter.contentFilter != null) {
        val contentFilterComponent: ContentFilterComponent = speakListHeaderBinding.contentFilterComponent
        val contentFilter: ContentFilter = speakListHeaderAdapter.contentFilter
        Intrinsics.checkNotNull(contentFilter)
        contentFilterComponent.setFilter(contentFilter)
    }
}
