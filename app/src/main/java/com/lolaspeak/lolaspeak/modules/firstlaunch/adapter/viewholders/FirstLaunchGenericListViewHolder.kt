package com.lolaspeak.lolaspeak.modules.firstlaunch.adapter.viewholders

import android.content.Context
import androidx.media3.exoplayer.analytics.AnalyticsListener
import androidx.recyclerview.widget.ConcatAdapter
import androidx.recyclerview.widget.RecyclerView
import com.lolaspeak.lolaspeak.components.ScalingHeaderAdapter
import com.lolaspeak.lolaspeak.components.ScalingHeaderView
import com.lolaspeak.lolaspeak.modules.firstlaunch.adapter.FirstLaunchListItemAdapter
import com.lolaspeak.lolaspeak.modules.firstlaunch.adapter.FirstLaunchPageAdapter
import com.lolaspeak.lolaspeak.modules.firstlaunch.model.FirstLaunchListItem
import com.lolaspeak.lolaspeak.modules.firstlaunch.model.FirstLaunchPageItem
import com.lolaspeak.lolaspeak.modules.firstlaunch.model.FirstLaunchPageType
import java.util.ArrayList
import java.util.List
import kotlin.Unit
import kotlin.collections.CollectionsKt
import kotlin.jvm.functions.Function1
import kotlin.jvm.functions.Function2
class FirstLaunchGenericListViewHolder {
    private var xi: ,
    private val parentAdapter: FirstLaunchPageAdapter
    private val recyclerView: RecyclerView
    private var scalingHeaderAdapter: ScalingHeaderAdapter
    private var viewAdapter: FirstLaunchListItemAdapter
    fun FirstLaunchGenericListViewHolder(r3: FirstLaunchGenericListViewBinding, r4: FirstLaunchPageAdapter): public {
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
        r2.parentAdapter = r4
        val r3: RecyclerView = r3.firstLaunchStepRecycler
        val r4: String = "firstLaunchStepRecycler"
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r3, r4)
        r2.recyclerView = r3
        val r4: FlexboxLayoutManager = com.google.android.flexbox.FlexboxLayoutManager
        val r0: View = r2.itemView
        val r0: Context = r0.getContext()
        r4.<init>(r0)
        r0 = 0
        r4.setFlexDirection(r0)
        val r4: RecyclerView$LayoutManager = (androidx.recyclerview.widget.RecyclerView.LayoutManager) r4
        r3.setLayoutManager(r4)
        val r4: FirstLaunchGenericListViewHolder$1 = com.lolaspeak.lolaspeak.modules.firstlaunch.adapter.viewholders.FirstLaunchGenericListViewHolder$1
        r4.<init>()
        val r4: RecyclerView$OnScrollListener = (androidx.recyclerview.widget.RecyclerView.OnScrollListener) r4
        r3.addOnScrollListener(r4)
        return
        */
        throw UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.modules.firstlaunch.adapter.viewholders.FirstLaunchGenericListViewHolder.<init>(com.lolaspeak.lolaspeak.databinding.FirstLaunchGenericListViewBinding, com.lolaspeak.lolaspeak.modules.firstlaunch.adapter.FirstLaunchPageAdapter):void")
    }
    fun bind(item: FirstLaunchPageItem): Unit {
        super.bind(item)
        val context: Context = itemView.getContext()
        if (context == null) {
        return
        currentOffset = 0
        val scalingHeaderAdapter: ScalingHeaderAdapter = ScalingHeaderAdapter(ScalingHeaderView.TextStyle.SMALL)
        scalingHeaderAdapter = scalingHeaderAdapter
        scalingHeaderAdapter.setTitleText(item.getType().getHeader(context))
        viewAdapter = FirstLaunchListItemAdapter(item.getItemsMatchParentWidth(), item.getMultiselect(), Function1() {             override // kotlin.jvm.functions.Function1
        Object invoke(Object obj) {
        Unit bind$lambda$0
        bind$lambda$0 = FirstLaunchGenericListViewHolder.bind$lambda$0(FirstLaunchPageItem.this, this, (FirstLaunchListItem) obj)
        return bind$lambda$0
        })
        recyclerView.setAdapter(ConcatAdapter((RecyclerView.Adapter<? extends RecyclerView.ViewHolder>[]) RecyclerView.Adapter[]{scalingHeaderAdapter, viewAdapter}))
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
}
