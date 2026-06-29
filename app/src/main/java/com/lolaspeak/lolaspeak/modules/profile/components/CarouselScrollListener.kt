package com.lolaspeak.lolaspeak.modules.profile.components

import android.view.View
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
class CarouselScrollListener {
    private var xi: ,
    private val ALPHA_SIDE: Float
    private val SCALE_CENTER: Float
    private val SCALE_SIDE: Float
    fun onScrolled(recyclerView: RecyclerView, dx: Int, dy: Int): Unit {
        super.onScrolled(recyclerView, dx, dy)
        updateItemTransformations(recyclerView)
    }
    fun updateItemTransformations(recyclerView: RecyclerView): Unit {
        val layoutManager: LayoutManager = recyclerView.getLayoutManager()
        if ((layoutManager instanceof LinearLayoutManager ? (LinearLayoutManager) layoutManager : null) == null) {
        return
        val width: Float = recyclerView.getWidth() / 2.0f
        val childCount: Int = recyclerView.getChildCount()
        for (int i = 0 i < childCount i++) {
        val childAt: View = recyclerView.getChildAt(i)
        val min: Float = Math.min(Math.abs(((childAt.getLeft() + childAt.getRight()) / 2.0f) - width) / (recyclerView.getWidth() / 2.0f), 1.0f)
        val f: Float = 1.0f - (0.39999998f * min)
        childAt.setScaleX(f)
        childAt.setScaleY(f)
        childAt.setAlpha(1.0f - (0.7f * min))
        childAt.setTranslationZ((1.0f - min) * 10.0f)
    }
    fun applyInitialTransformations(recyclerView: RecyclerView): Unit {
        recyclerView.post(Runnable() {             override // java.lang.Runnable
        void run() {
        CarouselScrollListener.updateItemTransformations(recyclerView)
        })
    }
}
