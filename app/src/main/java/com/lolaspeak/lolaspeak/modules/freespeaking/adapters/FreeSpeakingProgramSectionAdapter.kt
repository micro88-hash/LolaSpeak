package com.lolaspeak.lolaspeak.modules.freespeaking.adapters

import android.content.Context
import android.graphics.drawable.Drawable
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.appcompat.content.res.AppCompatResources
import androidx.core.content.ContextCompat
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.lolaspeak.lolaspeak.R
import com.lolaspeak.lolaspeak.components.GradientBorderView
import com.lolaspeak.lolaspeak.databinding.FreeSpeakingProgramSectionItemBinding
import com.lolaspeak.lolaspeak.helpers.BackgroundFactory
import com.lolaspeak.lolaspeak.modules.freespeaking.adapters.FreeSpeakingProgramSectionAdapter
import com.lolaspeak.lolaspeak.modules.freespeaking.model.FreeSpeakingProgramItem
import com.lolaspeak.lolaspeak.modules.freespeaking.model.FreeSpeakingProgramSection
import com.lolaspeak.lolaspeak.modules.journey.model.JourneySectionResourcesHelper
import kotlin.Unit
import kotlin.collections.CollectionsKt
import kotlin.jvm.functions.Function1
import kotlin.jvm.functions.Function2
class FreeSpeakingProgramSectionAdapter {
    private var k: ,
    private var onSectionSelected: Unit>
    fun FreeSpeakingProgramSectionAdapter(onSectionSelected: Function1<Integer, Unit>, onItemSelected: Function2<FreeSpeakingProgramSection, FreeSpeakingProgramItem, Unit>): public {
        super(ItemDiffCallBack())
        onSectionSelected = onSectionSelected
        onItemSelected = onItemSelected
    }
    fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val inflate: FreeSpeakingProgramSectionItemBinding = FreeSpeakingProgramSectionItemBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false)
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)")
        return FreeSpeakingProgramSectionViewHolder(this, inflate)
    }
    fun onBindViewHolder(holder: ViewHolder, position: Int): Unit {
        val item: FreeSpeakingProgramSection = getItem(position)
        Intrinsics.checkNotNull(item)
        ((FreeSpeakingProgramSectionViewHolder) holder).bind(item)
    }
    fun FreeSpeakingProgramSectionViewHolder(freeSpeakingProgramSectionAdapter: FreeSpeakingProgramSectionAdapter, binding: FreeSpeakingProgramSectionItemBinding): public {
        super(binding.getRoot())
        this$0 = freeSpeakingProgramSectionAdapter
        binding = binding
        val backgroundFactory: BackgroundFactory = BackgroundFactory.INSTANCE
        val context: Context = itemView.getContext()
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)")
        itemBackground = backgroundFactory.secondaryButton(context, 24.0f, 2.0f)
        val context2: Context = itemView.getContext()
        if (context2 != null) {
        binding.topicItemsRecyclerView.setLayoutManager(LinearLayoutManager(context2))
    }
    fun bind(item: FreeSpeakingProgramSection): Unit {
        val context: Context = itemView.getContext()
        if (context == null) {
        return
        val freeSpeakingProgramSectionItemBinding: FreeSpeakingProgramSectionItemBinding = binding
        val freeSpeakingProgramSectionAdapter: FreeSpeakingProgramSectionAdapter = this$0
        freeSpeakingProgramSectionItemBinding.sectionNameView.setOnClickListener(View.OnClickListener() {                 override // android.view.View.OnClickListener
        void onClick(View view) {
        FreeSpeakingProgramSectionAdapter.FreeSpeakingProgramSectionViewHolder.bind$lambda$0$0(FreeSpeakingProgramSectionAdapter.this, this, view)
        })
        freeSpeakingProgramSectionItemBinding.sectionNameView.setText(item.getName())
        val freeSpeakingProgramItemAdapter: FreeSpeakingProgramItemAdapter = FreeSpeakingProgramItemAdapter(Function1() {                 override // kotlin.jvm.functions.Function1
        Object invoke(Object obj) {
        Unit bind$lambda$0$1
        bind$lambda$0$1 = FreeSpeakingProgramSectionAdapter.FreeSpeakingProgramSectionViewHolder.bind$lambda$0$1(FreeSpeakingProgramSectionAdapter.this, item, (FreeSpeakingProgramItem) obj)
        return bind$lambda$0$1
        })
        freeSpeakingProgramSectionItemBinding.topicItemsRecyclerView.setAdapter(freeSpeakingProgramItemAdapter)
        val topicItemsRecyclerView: RecyclerView = freeSpeakingProgramSectionItemBinding.topicItemsRecyclerView
        Intrinsics.checkNotNullExpressionValue(topicItemsRecyclerView, "topicItemsRecyclerView")
        topicItemsRecyclerView.setVisibility(item.getExpanded() ? 0 : 8)
        if (item.getExpanded()) {
        freeSpeakingProgramItemAdapter.submitList(item.getItems())
        } else {
        freeSpeakingProgramItemAdapter.submitList(emptyList())
        val bindingAdapterPosition: Int = getBindingAdapterPosition() + 1
        if (item.getAvailable() && !item.getLocked()) {
        freeSpeakingProgramSectionItemBinding.getRoot().setEnabled(true)
        val drawable: Drawable = AppCompatResources.getDrawable(context, JourneySectionResourcesHelper.INSTANCE.getSectionBackgroundResource(bindingAdapterPosition))
        val sectionBorderView: GradientBorderView = freeSpeakingProgramSectionItemBinding.sectionBorderView
        Intrinsics.checkNotNullExpressionValue(sectionBorderView, "sectionBorderView")
        sectionBorderView.setVisibility(0)
        freeSpeakingProgramSectionItemBinding.sectionBorderView.setBorderDrawable(drawable)
        if (item.getExpanded()) {
        freeSpeakingProgramSectionItemBinding.getRoot().setBackground(null)
        freeSpeakingProgramSectionItemBinding.sectionGlowView.setImageResource(JourneySectionResourcesHelper.INSTANCE.getSectionGlowResource(bindingAdapterPosition))
        } else {
        freeSpeakingProgramSectionItemBinding.getRoot().setBackground(itemBackground)
        freeSpeakingProgramSectionItemBinding.sectionGlowView.setImageResource(R.color.transparent)
        if (item.getCompleted()) {
        freeSpeakingProgramSectionItemBinding.sectionCompletedView.setVisibility(0)
        freeSpeakingProgramSectionItemBinding.sectionCompletedView.setBackgroundTintList(ContextCompat.getColorStateList(context, JourneySectionResourcesHelper.INSTANCE.getColorResource(bindingAdapterPosition)))
        } else {
        freeSpeakingProgramSectionItemBinding.sectionCompletedView.setVisibility(8)
        freeSpeakingProgramSectionItemBinding.sectionNameView.setTextColor(ContextCompat.getColor(context, R.color.text_label01))
        return
        freeSpeakingProgramSectionItemBinding.getRoot().setEnabled(false)
        freeSpeakingProgramSectionItemBinding.getRoot().setBackground(itemBackground)
        val sectionBorderView2: GradientBorderView = freeSpeakingProgramSectionItemBinding.sectionBorderView
        Intrinsics.checkNotNullExpressionValue(sectionBorderView2, "sectionBorderView")
        sectionBorderView2.setVisibility(8)
        freeSpeakingProgramSectionItemBinding.sectionGlowView.setImageResource(R.color.transparent)
        freeSpeakingProgramSectionItemBinding.sectionCompletedView.setVisibility(8)
        freeSpeakingProgramSectionItemBinding.sectionNameView.setTextColor(ContextCompat.getColor(context, R.color.text_label03))
    }
    private var d2: ,
    private var k: ,
    fun areContentsTheSame(oldItem: FreeSpeakingProgramSection, newItem: FreeSpeakingProgramSection): Boolean {
        return Intrinsics.areEqual(oldItem, newItem)
    }
}
