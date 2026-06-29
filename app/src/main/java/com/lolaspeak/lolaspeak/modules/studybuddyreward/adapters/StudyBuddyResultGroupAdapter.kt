package com.lolaspeak.lolaspeak.modules.studybuddyreward.adapters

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
import com.lolaspeak.lolaspeak.R
import com.lolaspeak.lolaspeak.databinding.StudyBuddyResultGroupBinding
import com.lolaspeak.lolaspeak.extensions.ViewExtKt
import com.lolaspeak.lolaspeak.helpers.BackgroundFactory
import com.lolaspeak.lolaspeak.modules.studybuddyreward.adapters.StudyBuddyResultGroupAdapter
import com.lolaspeak.lolaspeak.modules.studybuddyreward.model.StudyBuddyResultGroup
import java.util.Iterator
import java.util.List
class StudyBuddyResultGroupAdapter {
    private var xi: ,
    private val groups: List<StudyBuddyResultGroup>
    private var initialBinding: Boolean
    fun StudyBuddyResultGroupAdapter(groups: List<StudyBuddyResultGroup>): public {
        groups = groups
        val it: Iterator<StudyBuddyResultGroup> = groups.iterator()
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
    fun onCreateViewHolder(parent: ViewGroup, viewType: Int): StudyBuddyResultGroupViewHolder {
        val inflate: StudyBuddyResultGroupBinding = StudyBuddyResultGroupBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false)
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)")
        return StudyBuddyResultGroupViewHolder(this, inflate)
    }
    fun onBindViewHolder(holder: StudyBuddyResultGroupViewHolder, position: Int): Unit {
        holder.bind(groups.get(position))
    }
    fun getItemCount(): Int {
        return groups.size()
    }
    fun StudyBuddyResultGroupViewHolder(studyBuddyResultGroupAdapter: StudyBuddyResultGroupAdapter, binding: StudyBuddyResultGroupBinding): public {
        super(binding.getRoot())
        this$0 = studyBuddyResultGroupAdapter
        binding = binding
        val studyBuddyResultItemAdapter: StudyBuddyResultItemAdapter = StudyBuddyResultItemAdapter()
        itemsAdapter = studyBuddyResultItemAdapter
        if (itemView.getContext() != null) {
        val view: View = itemView
        val backgroundFactory: BackgroundFactory = BackgroundFactory.INSTANCE
        val context: Context = itemView.getContext()
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)")
        view.setBackground(BackgroundFactory.cardViewNormal$default(backgroundFactory, context, 0.0f, 0.0f, 6, null))
        binding.recyclerView.setAdapter(studyBuddyResultItemAdapter)
        binding.headerContainer.setOnClickListener(View.OnClickListener() {                 override // android.view.View.OnClickListener
        void onClick(View view2) {
        StudyBuddyResultGroupAdapter.StudyBuddyResultGroupViewHolder._init_$lambda$0(StudyBuddyResultGroupAdapter.this, this, view2)
        })
        binding.recyclerView.setLayoutManager(LinearLayoutManager(itemView.getContext()))
    }
    private var bindingAdapterPosition: Int
    private var parent: ViewParent
    fun bind(group: StudyBuddyResultGroup): Unit {
        group = group
        val context: Context = itemView.getContext()
        if (context == null) {
        return
        val studyBuddyResultGroupBinding: StudyBuddyResultGroupBinding = binding
        val studyBuddyResultGroupAdapter: StudyBuddyResultGroupAdapter = this$0
        studyBuddyResultGroupBinding.amountTextView.setText(String.valueOf(group.getItems().size()))
        if (group.isCorrect()) {
        studyBuddyResultGroupBinding.amountTextView.setTextColor(context.getColor(R.color.warnings_green))
        studyBuddyResultGroupBinding.headerTextView.setTextColor(context.getColor(R.color.warnings_green))
        studyBuddyResultGroupBinding.headerTextView.setText(R.string.screen_study_buddy_result_correct)
        studyBuddyResultGroupBinding.headerTextView.setCompoundDrawablesRelativeWithIntrinsicBounds(R.drawable.ic_green_tick_in_circle_24, 0, 0, 0)
        } else {
        studyBuddyResultGroupBinding.amountTextView.setTextColor(context.getColor(R.color.warnings_red))
        studyBuddyResultGroupBinding.headerTextView.setTextColor(context.getColor(R.color.warnings_red))
        studyBuddyResultGroupBinding.headerTextView.setText(R.string.screen_study_buddy_result_incorrect)
        studyBuddyResultGroupBinding.headerTextView.setCompoundDrawablesRelativeWithIntrinsicBounds(R.drawable.ic_red_cross_in_circle_24, 0, 0, 0)
        itemsAdapter.submitList(group.getItems())
        if (group.isExpanded()) {
        val itemView: View = itemView
        Intrinsics.checkNotNullExpressionValue(itemView, "itemView")
        val layoutParams: LayoutParams = itemView.getLayoutParams()
        if (layoutParams != null) {
        layoutParams.height = -2
        itemView.setLayoutParams(layoutParams)
        if (studyBuddyResultGroupAdapter.initialBinding) {
        studyBuddyResultGroupBinding.chevronIcon.setRotation(180.0f)
        return
        } else {
        studyBuddyResultGroupBinding.chevronIcon.animate().rotation(180.0f).setDuration(300L).withLayer().start()
        return
        throw NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams")
        val recyclerView: RecyclerView = binding.recyclerView
        Intrinsics.checkNotNullExpressionValue(recyclerView, "recyclerView")
        val recyclerView2: RecyclerView = recyclerView
        val layoutParams2: LayoutParams = recyclerView2.getLayoutParams()
        if (layoutParams2 != null) {
        layoutParams2.height = binding.recyclerView.getHeight()
        recyclerView2.setLayoutParams(layoutParams2)
        val itemView2: View = itemView
        Intrinsics.checkNotNullExpressionValue(itemView2, "itemView")
        val layoutParams3: LayoutParams = itemView2.getLayoutParams()
        if (layoutParams3 != null) {
        layoutParams3.height = (int) (64 * Resources.getSystem().getDisplayMetrics().density)
        itemView2.setLayoutParams(layoutParams3)
        if (studyBuddyResultGroupAdapter.initialBinding) {
        studyBuddyResultGroupBinding.chevronIcon.setRotation(0.0f)
        return
        } else {
        studyBuddyResultGroupBinding.chevronIcon.animate().rotation(0.0f).setDuration(300L).withLayer().start()
        return
        throw NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams")
        throw NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams")
    }
}
