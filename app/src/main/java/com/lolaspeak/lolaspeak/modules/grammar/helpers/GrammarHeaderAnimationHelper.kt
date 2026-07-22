package com.lolaspeak.lolaspeak.modules.grammar.helpers

import android.animation.ValueAnimator
import android.view.View
import android.view.ViewGroup
import android.view.animation.LinearInterpolator
import com.lolaspeak.lolaspeak.databinding.FragmentGrammarBinding
import com.lolaspeak.lolaspeak.helpers.UIHelper

class GrammarHeaderAnimationHelper private constructor() {
    fun animateHeaderCollapsedToExpanded(binding: FragmentGrammarBinding?) {
        val context = binding?.root?.context ?: return
        val dip48 = UIHelper.dip2px(context, 48f).toFloat()
        val currentGrammarLevelContainer = binding.currentGrammarLevelContainer
        animateViewTranslationY(currentGrammarLevelContainer, dip48, DURATION)
        animateViewScale(currentGrammarLevelContainer, 2f, 225L)
        animatViewAlpha(currentGrammarLevelContainer, 0f, 0L, 225L)
        animatViewAlpha(binding.chevronIconExpand, 0f, 75L)
        animatViewAlpha(binding.chevronIconCollapse, 1f, 75L, 225L)
        animatViewAlpha(binding.grammarLevelPagerContainer, 1f, 0L, 225L)
        val marginFrom = UIHelper.dip2px(context, -72f)
        val marginTo = UIHelper.dip2px(context, -12f)
        animateViewMarginTop(binding.grammarLevelPagerContainer, marginFrom, marginTo, 225L)
        animateViewMarginTop(binding.grammarLevelPagerContainer, marginTo, 0, 75L, 225L)
    }

    fun animateHeaderCollapsedToSearch(binding: FragmentGrammarBinding?) {
        if (binding?.root?.context == null) return
        animatViewAlpha(binding.currentGrammarLevelContainer, 0f, 150L)
        animatViewAlpha(binding.titleText, 0f, 150L)
        animatViewAlpha(binding.searchOpenButton, 0f, 150L)
        animatViewAlpha(binding.profileButton, 0f, 150L)
        animatViewAlpha(binding.chevronIconExpand, 0f, 150L)
        animatViewAlpha(binding.searchTextInput, 1f, 150L)
        animatViewAlpha(binding.searchCancelButton, 1f, 150L)
    }

    fun animateHeaderExpandedToCollapsed(binding: FragmentGrammarBinding?) {
        val context = binding?.root?.context ?: return
        animateViewTranslationY(binding.currentGrammarLevelContainer, 0f, DURATION)
        animateViewScale(binding.currentGrammarLevelContainer, 1f, 225L, 75L)
        animatViewAlpha(binding.currentGrammarLevelContainer, 1f, 0L)
        animatViewAlpha(binding.chevronIconExpand, 1f, 75L, 225L)
        animatViewAlpha(binding.chevronIconCollapse, 0f, 75L)
        animatViewAlpha(binding.grammarLevelPagerContainer, 0f, 0L)
        val marginFrom = UIHelper.dip2px(context, -72f)
        val marginTo = UIHelper.dip2px(context, -12f)
        animateViewMarginTop(binding.grammarLevelPagerContainer, 0, marginTo, 75L)
        animateViewMarginTop(binding.grammarLevelPagerContainer, marginTo, marginFrom, 225L, 75L)
    }

    fun animateHeaderExpandedToSearch(binding: FragmentGrammarBinding?) {
        val context = binding?.root?.context ?: return
        animatViewAlpha(binding.titleText, 0f, 150L)
        animatViewAlpha(binding.searchOpenButton, 0f, 150L)
        animatViewAlpha(binding.profileButton, 0f, 150L)
        animateViewTranslationY(binding.currentGrammarLevelContainer, 0f, DURATION)
        animateViewScale(binding.currentGrammarLevelContainer, 1f, 225L, 75L)
        animatViewAlpha(binding.chevronIconCollapse, 0f, 75L)
        animatViewAlpha(binding.grammarLevelPagerContainer, 0f, 0L)
        val marginFrom = UIHelper.dip2px(context, -72f)
        val marginTo = UIHelper.dip2px(context, -12f)
        animateViewMarginTop(binding.grammarLevelPagerContainer, 0, marginTo, 75L)
        animateViewMarginTop(binding.grammarLevelPagerContainer, marginTo, marginFrom, 225L, 75L)
        animatViewAlpha(binding.searchTextInput, 1f, 150L)
        animatViewAlpha(binding.searchCancelButton, 1f, 150L)
    }

    fun animateHeaderSearchToCollapsed(binding: FragmentGrammarBinding?) {
        if (binding?.root?.context == null) return
        animatViewAlpha(binding.searchTextInput, 0f, 150L)
        animatViewAlpha(binding.searchCancelButton, 0f, 150L)
        animatViewAlpha(binding.currentGrammarLevelContainer, 1f, 150L)
        animatViewAlpha(binding.titleText, 1f, 150L)
        animatViewAlpha(binding.searchOpenButton, 1f, 150L)
        animatViewAlpha(binding.profileButton, 1f, 150L)
        animatViewAlpha(binding.chevronIconExpand, 1f, 150L)
    }

    private fun animatViewAlpha(
        view: View,
        toAlpha: Float,
        duration: Long,
        startDelay: Long = 0L
    ) {
        view.animate()
            .alpha(toAlpha)
            .setDuration(duration)
            .setStartDelay(startDelay)
            .setInterpolator(LinearInterpolator())
            .withLayer()
            .withStartAction {
                if (toAlpha > 0f) {
                    view.visibility = View.VISIBLE
                }
            }
            .withEndAction {
                if (toAlpha == 0f) {
                    view.visibility = View.INVISIBLE
                }
            }
            .start()
    }

    private fun animateViewMarginTop(
        view: View,
        fromMargin: Int,
        toMargin: Int,
        duration: Long,
        startDelay: Long = 0L
    ) {
        val animator = ValueAnimator.ofInt(fromMargin, toMargin)
        animator.duration = duration
        animator.startDelay = startDelay
        animator.interpolator = LinearInterpolator()
        animator.addUpdateListener { anim ->
            val margin = anim.animatedValue as Int
            val params = view.layoutParams as ViewGroup.MarginLayoutParams
            params.topMargin = margin
            view.layoutParams = params
        }
        animator.start()
    }

    private fun animateViewScale(
        view: View,
        toScale: Float,
        duration: Long,
        startDelay: Long = 0L
    ) {
        view.pivotY = 0f
        view.animate()
            .scaleX(toScale)
            .scaleY(toScale)
            .setDuration(duration)
            .setStartDelay(startDelay)
            .setInterpolator(LinearInterpolator())
            .withLayer()
            .start()
    }

    private fun animateViewTranslationY(
        view: View,
        toPosition: Float,
        duration: Long,
        startDelay: Long = 0L
    ) {
        view.animate()
            .translationY(toPosition)
            .setDuration(duration)
            .setStartDelay(startDelay)
            .setInterpolator(LinearInterpolator())
            .withLayer()
            .start()
    }

    companion object {
        private const val DURATION = 300L

        @JvmField
        val INSTANCE = GrammarHeaderAnimationHelper()
    }
}
