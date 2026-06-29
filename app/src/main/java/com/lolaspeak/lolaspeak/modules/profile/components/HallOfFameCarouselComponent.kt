package com.lolaspeak.lolaspeak.modules.profile.components

import android.content.Context
import android.util.DisplayMetrics
import android.view.View
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.LinearSmoothScroller
import androidx.recyclerview.widget.LinearSnapHelper
import androidx.recyclerview.widget.RecyclerView
import com.lolaspeak.lolaspeak.helpers.UIHelper
import com.lolaspeak.lolaspeak.modules.achievement.model.AchievementItem
import com.lolaspeak.lolaspeak.modules.profile.adapters.HallOfFameCarouselAdapter
import java.lang.reflect.Field
import java.util.List
import kotlin.Unit
import kotlin.jvm.functions.Function1
class HallOfFameCarouselComponent {
    private var xi: ,
    private val recyclerView: RecyclerView
    private val scrollListener: CarouselScrollListener
    private val snapHelper: LinearSnapHelper
    fun HallOfFameCarouselComponent(recyclerView: RecyclerView): public {
        recyclerView = recyclerView
        adapter = HallOfFameCarouselAdapter()
        scrollListener = CarouselScrollListener()
        snapHelper = LinearSnapHelper()
        setupRecyclerView()
    }
    fun getOnItemClick(): Unit> {
        return adapter.getOnItemClick()
    }
    fun setOnItemClick(function1: Function1<AchievementItem, Unit>): Unit {
        adapter.setOnItemClick(function1)
    }
    fun setupRecyclerView(): Unit {
        val context: Context = recyclerView.getContext()
        recyclerView.setLayoutManager(LinearLayoutManager(context) {             override // androidx.recyclerview.widget.LinearLayoutManager
        protected void calculateExtraLayoutSpace(RecyclerView.State state, int[] extraLayoutSpace) {
        super.calculateExtraLayoutSpace(state, extraLayoutSpace)
        extraLayoutSpace[0] = extraLayoutSpace[0] / 3
        extraLayoutSpace[1] = extraLayoutSpace[1] / 3
        })
        try {
        val declaredField: Field = RecyclerView.class.getDeclaredField("mMaxFlingVelocity")
        declaredField.setAccessible(true)
        declaredField.setInt(recyclerView, declaredField.getInt(recyclerView) / 3)
        } catch (Exception unused) {
        Intrinsics.checkNotNull(context)
        val dip2px: Int = (context.getResources().getDisplayMetrics().widthPixels - UIHelper.dip2px(context, 180.0f)) / 2
        recyclerView.setPadding(dip2px, 0, dip2px, 0)
        recyclerView.addItemDecoration(CarouselItemDecoration(UIHelper.dip2px(context, -70.0f)))
        recyclerView.setAdapter(adapter)
        snapHelper.attachToRecyclerView(recyclerView)
        recyclerView.addOnScrollListener(scrollListener)
        scrollListener.applyInitialTransformations(recyclerView)
    }
    fun setItems(items: List<AchievementItem>): Unit {
        adapter.setItems(items)
        if (items.isEmpty()) {
        return
        recyclerView.post(Runnable() {             override // java.lang.Runnable
        void run() {
        HallOfFameCarouselComponent.setItems$lambda$0(HallOfFameCarouselComponent.this)
        })
    }
    fun Runnable(): new {
        override // java.lang.Runnable
        void run() {
        HallOfFameCarouselComponent.setItems$lambda$0$0(HallOfFameCarouselComponent.this)
    }
    private var calculateDistanceToFinalSnap: Array<Int>
    private var layoutManager: LayoutManager
    private var findSnapView: View
    fun scrollToNext(): Unit {
        View findSnapView
        int position
        val layoutManager: LayoutManager = recyclerView.getLayoutManager()
        if (layoutManager == null || (findSnapView = snapHelper.findSnapView(layoutManager)) == null || (position = layoutManager.getPosition(findSnapView)) == -1) {
        return
        smoothScrollToPosition(position + 1)
    }
    fun scrollToPrevious(): Unit {
        View findSnapView
        int position
        val layoutManager: LayoutManager = recyclerView.getLayoutManager()
        if (layoutManager == null || (findSnapView = snapHelper.findSnapView(layoutManager)) == null || (position = layoutManager.getPosition(findSnapView)) == -1 || position <= 0) {
        return
        smoothScrollToPosition(position - 1)
    }
    fun smoothScrollToPosition(position: Int): Unit {
        val layoutManager: LayoutManager = recyclerView.getLayoutManager()
        val linearLayoutManager: LinearLayoutManager = layoutManager instanceof LinearLayoutManager ? (LinearLayoutManager) layoutManager : null
        if (linearLayoutManager == null) {
        return
        val context: Context = recyclerView.getContext()
        val linearSmoothScroller: LinearSmoothScroller = LinearSmoothScroller(context) {             override // androidx.recyclerview.widget.LinearSmoothScroller
        protected float calculateSpeedPerPixel(DisplayMetrics displayMetrics) {
        return 100.0f / displayMetrics.densityDpi
        }
        linearSmoothScroller.setTargetPosition(position)
        linearLayoutManager.startSmoothScroll(linearSmoothScroller)
    }
}
