package com.lolaspeak.lolaspeak.modules.grammardetails.adapters

import android.content.Context
import android.content.res.Resources
import android.transition.ChangeBounds
import android.transition.TransitionManager
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.view.ViewParent
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.lolaspeak.lolaspeak.databinding.GrammarDetailsItemBinding
import com.lolaspeak.lolaspeak.helpers.BackgroundFactory
import com.lolaspeak.lolaspeak.modules.grammardetails.adapters.GrammarDetailsItemAdapter
import com.lolaspeak.lolaspeak.modules.grammardetails.model.GrammarDetailsItem
import java.util.Iterator
import java.util.List
class GrammarDetailsItemAdapter {
    private var xi: ,
    private var initialBinding: Boolean
    private val items: List<GrammarDetailsItem>
    fun GrammarDetailsItemAdapter(items: List<GrammarDetailsItem>): public {
        items = items
        val it: Iterator<GrammarDetailsItem> = items.iterator()
        val i: Int = 0
        while (true) {
        if (!it.hasNext()) {
        i = -1
        break
        } else if (it.next().isExpanded()) {
        break
        } else {
        i++
        expandedPosition = i
        initialBinding = true
    }
    fun onCreateViewHolder(parent: ViewGroup, viewType: Int): GrammarDetailsItemViewHolder {
        val inflate: GrammarDetailsItemBinding = GrammarDetailsItemBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false)
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)")
        return GrammarDetailsItemViewHolder(this, inflate)
    }
    fun onBindViewHolder(holder: GrammarDetailsItemViewHolder, position: Int): Unit {
        holder.bind(items.get(position))
    }
    fun getItemCount(): Int {
        return items.size()
    }
    fun GrammarDetailsItemViewHolder(grammarDetailsItemAdapter: GrammarDetailsItemAdapter, binding: GrammarDetailsItemBinding): public {
        super(binding.getRoot())
        this$0 = grammarDetailsItemAdapter
        binding = binding
        if (itemView.getContext() != null) {
        val view: View = itemView
        val backgroundFactory: BackgroundFactory = BackgroundFactory.INSTANCE
        val context: Context = itemView.getContext()
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)")
        view.setBackground(BackgroundFactory.cardViewNormal$default(backgroundFactory, context, 0.0f, 0.0f, 6, null))
        binding.headerContainer.setOnClickListener(View.OnClickListener() {                 override // android.view.View.OnClickListener
        void onClick(View view2) {
        GrammarDetailsItemAdapter.GrammarDetailsItemViewHolder._init_$lambda$0(GrammarDetailsItemAdapter.this, this, view2)
        })
        binding.correctionRecyclerView.setLayoutManager(LinearLayoutManager(itemView.getContext()))
    }
    private var bindingAdapterPosition: Int
    private var parent: ViewParent
    fun bind(item: GrammarDetailsItem): Unit {
        val grammarDetailsItemBinding: GrammarDetailsItemBinding = binding
        val grammarDetailsItemAdapter: GrammarDetailsItemAdapter = this$0
        grammarDetailsItemBinding.headerTextView.setText(item.getItem().getExplanations())
        grammarDetailsItemBinding.contentTextView.setText(item.getItem().getExplanations())
        val grammarCorrectionAdapter: GrammarCorrectionAdapter = GrammarCorrectionAdapter()
        grammarDetailsItemBinding.correctionRecyclerView.setAdapter(grammarCorrectionAdapter)
        grammarCorrectionAdapter.submitList(item.getItem().getCorrections())
        if (item.isExpanded()) {
        val itemView: View = itemView
        Intrinsics.checkNotNullExpressionValue(itemView, "itemView")
        val layoutParams: LayoutParams = itemView.getLayoutParams()
        if (layoutParams != null) {
        layoutParams.height = -2
        itemView.setLayoutParams(layoutParams)
        if (grammarDetailsItemAdapter.initialBinding) {
        grammarDetailsItemBinding.headerTextView.setAlpha(0.0f)
        grammarDetailsItemBinding.contentContainer.setAlpha(1.0f)
        grammarDetailsItemBinding.chevronIcon.setRotation(180.0f)
        grammarDetailsItemBinding.grammarDetailsHeaderTextGradient.setAlpha(0.0f)
        return
        grammarDetailsItemBinding.headerTextView.animate().alpha(0.0f).setDuration(300L).withLayer().start()
        grammarDetailsItemBinding.contentContainer.animate().alpha(1.0f).setDuration(300L).withLayer().start()
        grammarDetailsItemBinding.chevronIcon.animate().rotation(180.0f).setDuration(300L).withLayer().start()
        grammarDetailsItemBinding.grammarDetailsHeaderTextGradient.animate().alpha(0.0f).setDuration(300L).withLayer().start()
        return
        throw NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams")
        val itemView2: View = itemView
        Intrinsics.checkNotNullExpressionValue(itemView2, "itemView")
        val layoutParams2: LayoutParams = itemView2.getLayoutParams()
        if (layoutParams2 != null) {
        layoutParams2.height = (int) (68 * Resources.getSystem().getDisplayMetrics().density)
        itemView2.setLayoutParams(layoutParams2)
        if (grammarDetailsItemAdapter.initialBinding) {
        grammarDetailsItemBinding.headerTextView.setAlpha(1.0f)
        grammarDetailsItemBinding.contentContainer.setAlpha(0.0f)
        grammarDetailsItemBinding.chevronIcon.setRotation(0.0f)
        grammarDetailsItemBinding.grammarDetailsHeaderTextGradient.setAlpha(1.0f)
        return
        grammarDetailsItemBinding.headerTextView.animate().alpha(1.0f).setDuration(300L).withLayer().start()
        grammarDetailsItemBinding.contentContainer.animate().alpha(0.0f).setDuration(300L).withLayer().start()
        grammarDetailsItemBinding.chevronIcon.animate().rotation(0.0f).setDuration(300L).withLayer().start()
        grammarDetailsItemBinding.grammarDetailsHeaderTextGradient.animate().alpha(1.0f).setDuration(300L).withLayer().start()
        return
        throw NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams")
    }
}
