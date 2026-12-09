package com.lolaspeak.lolaspeak.modules.profile.components

import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import kotlin.math.abs
import kotlin.math.min

class CarouselScrollListener : RecyclerView.OnScrollListener() {

    override fun onScrolled(recyclerView: RecyclerView, dx: Int, dy: Int) {
        super.onScrolled(recyclerView, dx, dy)
        updateItemTransformations(recyclerView)
    }

    private fun updateItemTransformations(recyclerView: RecyclerView) {
        if (recyclerView.layoutManager as? LinearLayoutManager == null) {
            return
        }
        val centerX = recyclerView.width / 2f
        val childCount = recyclerView.childCount
        for (i in 0 until childCount) {
            val child = recyclerView.getChildAt(i)
            val distanceRatio = min(
                abs(((child.left + child.right) / 2f) - centerX) / (recyclerView.width / 2f),
                1f
            )
            val scale = SCALE_CENTER - (SCALE_CENTER - SCALE_SIDE) * distanceRatio
            child.scaleX = scale
            child.scaleY = scale
            child.alpha = ALPHA_CENTER - (ALPHA_CENTER - ALPHA_SIDE) * distanceRatio
            child.translationZ = (1f - distanceRatio) * 10f
        }
    }

    fun applyInitialTransformations(recyclerView: RecyclerView) {
        recyclerView.post {
            updateItemTransformations(recyclerView)
        }
    }

    companion object {
        private const val SCALE_CENTER = 1.0f
        private const val SCALE_SIDE = 0.6f
        private const val ALPHA_CENTER = 1.0f
        private const val ALPHA_SIDE = 0.3f
    }
}
