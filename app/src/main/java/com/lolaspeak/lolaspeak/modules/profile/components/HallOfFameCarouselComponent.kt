package com.lolaspeak.lolaspeak.modules.profile.components

import android.util.DisplayMetrics
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.LinearSmoothScroller
import androidx.recyclerview.widget.LinearSnapHelper
import androidx.recyclerview.widget.RecyclerView
import com.lolaspeak.lolaspeak.helpers.UIHelper
import com.lolaspeak.lolaspeak.modules.achievement.model.AchievementItem
import com.lolaspeak.lolaspeak.modules.profile.adapters.HallOfFameCarouselAdapter

class HallOfFameCarouselComponent(
    private val recyclerView: RecyclerView
) {
    private val adapter = HallOfFameCarouselAdapter()
    private val scrollListener = CarouselScrollListener()
    private val snapHelper = LinearSnapHelper()

    var onItemClick: ((AchievementItem) -> Unit)?
        get() = adapter.onItemClick
        set(value) {
            adapter.onItemClick = value
        }

    init {
        setupRecyclerView()
    }

    private fun setupRecyclerView() {
        val context = recyclerView.context
        recyclerView.layoutManager = object : LinearLayoutManager(context, HORIZONTAL, false) {
            override fun calculateExtraLayoutSpace(
                state: RecyclerView.State,
                extraLayoutSpace: IntArray
            ) {
                super.calculateExtraLayoutSpace(state, extraLayoutSpace)
                extraLayoutSpace[0] = extraLayoutSpace[0] / 3
                extraLayoutSpace[1] = extraLayoutSpace[1] / 3
            }
        }
        try {
            val field = RecyclerView::class.java.getDeclaredField("mMaxFlingVelocity")
            field.isAccessible = true
            field.setInt(recyclerView, field.getInt(recyclerView) / 3)
        } catch (_: Exception) {
        }
        val sidePadding = (context.resources.displayMetrics.widthPixels -
            UIHelper.dip2px(context, 180f)) / 2
        recyclerView.setPadding(sidePadding, 0, sidePadding, 0)
        recyclerView.addItemDecoration(CarouselItemDecoration(UIHelper.dip2px(context, -70f)))
        recyclerView.adapter = adapter
        snapHelper.attachToRecyclerView(recyclerView)
        recyclerView.addOnScrollListener(scrollListener)
        scrollListener.applyInitialTransformations(recyclerView)
    }

    fun setItems(items: List<AchievementItem>) {
        adapter.setItems(items)
        if (items.isEmpty()) {
            return
        }
        recyclerView.post {
            recyclerView.scrollToPosition(adapter.getCenterPosition() + 1)
            recyclerView.post {
                val layoutManager = recyclerView.layoutManager
                val snapView = snapHelper.findSnapView(layoutManager)
                if (snapView != null && layoutManager != null) {
                    val distance = snapHelper.calculateDistanceToFinalSnap(layoutManager, snapView)
                    if (distance != null) {
                        recyclerView.scrollBy(distance[0], distance[1])
                    }
                }
                scrollListener.applyInitialTransformations(recyclerView)
            }
        }
    }

    fun scrollToNext() {
        val layoutManager = recyclerView.layoutManager ?: return
        val snapView = snapHelper.findSnapView(layoutManager) ?: return
        val position = layoutManager.getPosition(snapView)
        if (position == -1) {
            return
        }
        smoothScrollToPosition(position + 1)
    }

    fun scrollToPrevious() {
        val layoutManager = recyclerView.layoutManager ?: return
        val snapView = snapHelper.findSnapView(layoutManager) ?: return
        val position = layoutManager.getPosition(snapView)
        if (position == -1 || position <= 0) {
            return
        }
        smoothScrollToPosition(position - 1)
    }

    private fun smoothScrollToPosition(position: Int) {
        val linearLayoutManager = recyclerView.layoutManager as? LinearLayoutManager ?: return
        val smoothScroller = object : LinearSmoothScroller(recyclerView.context) {
            override fun calculateSpeedPerPixel(displayMetrics: DisplayMetrics): Float {
                return 100f / displayMetrics.densityDpi
            }
        }
        smoothScroller.targetPosition = position
        linearLayoutManager.startSmoothScroll(smoothScroller)
    }
}
