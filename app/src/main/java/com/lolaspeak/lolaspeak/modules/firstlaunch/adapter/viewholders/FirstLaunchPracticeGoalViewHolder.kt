package com.lolaspeak.lolaspeak.modules.firstlaunch.adapter.viewholders

import androidx.media3.exoplayer.analytics.AnalyticsListener
import com.lolaspeak.lolaspeak.databinding.FirstLaunchPracticeGoalViewBinding
import com.lolaspeak.lolaspeak.modules.firstlaunch.adapter.FirstLaunchListItemAdapter
import com.lolaspeak.lolaspeak.modules.firstlaunch.adapter.FirstLaunchPageAdapter
import com.lolaspeak.lolaspeak.modules.firstlaunch.model.FirstLaunchListItem
import com.lolaspeak.lolaspeak.modules.firstlaunch.model.FirstLaunchPageItem
import com.lolaspeak.lolaspeak.modules.firstlaunch.model.FirstLaunchPageType
import com.lolaspeak.lolaspeak.modules.firstlaunch.model.PracticeGoal
import java.util.ArrayList
import java.util.Iterator
import java.util.List
import kotlin.Unit
import kotlin.collections.CollectionsKt
import kotlin.jvm.functions.Function1
import kotlin.jvm.functions.Function2
class FirstLaunchPracticeGoalViewHolder {
    private var xi: ,
    private val parentAdapter: FirstLaunchPageAdapter
    private var viewAdapter: FirstLaunchListItemAdapter
    fun FirstLaunchPracticeGoalViewHolder(r3: FirstLaunchPracticeGoalViewBinding, r4: FirstLaunchPageAdapter): public {
        /*
        r2 = this
        val r0: String = "binding"
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
        val r0: String = "parentAdapter"
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
        val r0: ConstraintLayout = r3.getRoot()
        val r1: String = "getRoot(...)"
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r1)
        val r0: View = (android.view.View) r0
        r2.<init>(r0)
        r2.binding = r3
        r2.parentAdapter = r4
        val r4: FlexboxLayoutManager = com.google.android.flexbox.FlexboxLayoutManager
        val r2: View = r2.itemView
        val r2: Context = r2.getContext()
        r4.<init>(r2)
        r2 = 0
        r4.setFlexDirection(r2)
        val r2: RecyclerView = r3.practiceGoalRecycler
        val r4: RecyclerView$LayoutManager = (androidx.recyclerview.widget.RecyclerView.LayoutManager) r4
        r2.setLayoutManager(r4)
        return
        */
        throw UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.modules.firstlaunch.adapter.viewholders.FirstLaunchPracticeGoalViewHolder.<init>(com.lolaspeak.lolaspeak.databinding.FirstLaunchPracticeGoalViewBinding, com.lolaspeak.lolaspeak.modules.firstlaunch.adapter.FirstLaunchPageAdapter):void")
    }
    fun bind(item: FirstLaunchPageItem): Unit {
        Object obj
        super.bind(item)
        val it: Iterator<T> = item.getItems().iterator()
        while (true) {
        if (!it.hasNext()) {
        obj = null
        break
        } else {
        obj = it.next()
        if (((FirstLaunchListItem) obj).getSelected()) {
        break
        val firstLaunchListItem: FirstLaunchListItem = (FirstLaunchListItem) obj
        if (firstLaunchListItem != null) {
        onItemSelected(firstLaunchListItem)
        viewAdapter = FirstLaunchListItemAdapter(item.getItemsMatchParentWidth(), item.getMultiselect(), Function1() {             override // kotlin.jvm.functions.Function1
        Object invoke(Object obj2) {
        Unit bind$lambda$2
        bind$lambda$2 = FirstLaunchPracticeGoalViewHolder.bind$lambda$2(FirstLaunchPageItem.this, this, (FirstLaunchListItem) obj2)
        return bind$lambda$2
        })
        binding.practiceGoalRecycler.setAdapter(viewAdapter)
        val firstLaunchListItemAdapter: FirstLaunchListItemAdapter = viewAdapter
        if (firstLaunchListItemAdapter != null) {
        firstLaunchListItemAdapter.submitList(item.getItems())
    }
    private var arrayList: ArrayList
    private var items: List<FirstLaunchListItem>
    private var arrayList2: ArrayList
    private var items2: List<FirstLaunchListItem>
    private var arrayList3: ArrayList
    private var firstLaunchListItemAdapter: FirstLaunchListItemAdapter
    private var onItemsSelected: Unit>
    private var type: FirstLaunchPageType
    private var items3: List<FirstLaunchListItem>
    private var arrayList4: ArrayList
    fun onItemSelected(item: FirstLaunchListItem): Unit {
        Object obj
        val it: Iterator<E> = PracticeGoal.getEntries().iterator()
        while (true) {
        if (!it.hasNext()) {
        obj = null
        break
        } else {
        obj = it.next()
        if (Intrinsics.areEqual(((PracticeGoal) obj).name(), item.getValue())) {
        break
        val practiceGoal: PracticeGoal = (PracticeGoal) obj
        if (practiceGoal != null) {
        val firstLaunchPracticeGoalViewBinding: FirstLaunchPracticeGoalViewBinding = binding
        firstLaunchPracticeGoalViewBinding.descriptionTextView.setText(practiceGoal.getDescriptionResource())
        firstLaunchPracticeGoalViewBinding.graphImageOverlay.setImageResource(practiceGoal.getGraphResource())
        firstLaunchPracticeGoalViewBinding.graphImageOverlay.animate().alpha(1.0f).setDuration(400L).withLayer().withEndAction(Runnable() {                 override // java.lang.Runnable
        void run() {
        FirstLaunchPracticeGoalViewHolder.onItemSelected$lambda$1$0(FirstLaunchPracticeGoalViewBinding.this, practiceGoal)
        })
    }
}
