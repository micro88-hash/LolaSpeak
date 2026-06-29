package com.lolaspeak.lolaspeak.modules.grammar.helpers

import android.animation.ValueAnimator
import android.content.Context
import android.view.View
import android.view.ViewGroup
import android.view.animation.LinearInterpolator
import android.widget.EditText
import android.widget.FrameLayout
import android.widget.ImageButton
import android.widget.TextView
import androidx.constraintlayout.widget.ConstraintLayout
import com.facebook.appevents.internal.ViewHierarchyConstants
import com.lolaspeak.lolaspeak.components.NestedScrollableConstraintLayout
import com.lolaspeak.lolaspeak.databinding.FragmentGrammarBinding
import com.lolaspeak.lolaspeak.helpers.UIHelper
object GrammarHeaderAnimationHelper {
    private var xi: ,
    fun GrammarHeaderAnimationHelper(): private {

    }
    fun animateHeaderCollapsedToExpanded(binding: FragmentGrammarBinding): Unit {
        ConstraintLayout root
        Context context
        if (binding == null || (root = binding.getRoot()) == null || (context = root.getContext()) == null) {
        return
        val dip2px: Float = UIHelper.dip2px(context, 48.0f)
        val grammarHeaderAnimationHelper: GrammarHeaderAnimationHelper = INSTANCE
        val currentGrammarLevelContainer: FrameLayout = binding.currentGrammarLevelContainer
        Intrinsics.checkNotNullExpressionValue(currentGrammarLevelContainer, "currentGrammarLevelContainer")
        animateViewTranslationY$default(grammarHeaderAnimationHelper, currentGrammarLevelContainer, dip2px, DURATION, 0L, 8, null)
        val currentGrammarLevelContainer2: FrameLayout = binding.currentGrammarLevelContainer
        Intrinsics.checkNotNullExpressionValue(currentGrammarLevelContainer2, "currentGrammarLevelContainer")
        animateViewScale$default(grammarHeaderAnimationHelper, currentGrammarLevelContainer2, 2.0f, 225L, 0L, 8, null)
        val currentGrammarLevelContainer3: FrameLayout = binding.currentGrammarLevelContainer
        Intrinsics.checkNotNullExpressionValue(currentGrammarLevelContainer3, "currentGrammarLevelContainer")
        grammarHeaderAnimationHelper.animatViewAlpha(currentGrammarLevelContainer3, 0.0f, 0L, 225L)
        val chevronIconExpand: View = binding.chevronIconExpand
        Intrinsics.checkNotNullExpressionValue(chevronIconExpand, "chevronIconExpand")
        animatViewAlpha$default(grammarHeaderAnimationHelper, chevronIconExpand, 0.0f, 75L, 0L, 8, null)
        val chevronIconCollapse: View = binding.chevronIconCollapse
        Intrinsics.checkNotNullExpressionValue(chevronIconCollapse, "chevronIconCollapse")
        grammarHeaderAnimationHelper.animatViewAlpha(chevronIconCollapse, 1.0f, 75L, 225L)
        val grammarLevelPagerContainer: NestedScrollableConstraintLayout = binding.grammarLevelPagerContainer
        Intrinsics.checkNotNullExpressionValue(grammarLevelPagerContainer, "grammarLevelPagerContainer")
        grammarHeaderAnimationHelper.animatViewAlpha(grammarLevelPagerContainer, 1.0f, 0L, 225L)
        val dip2px2: Int = UIHelper.dip2px(context, -72.0f)
        val dip2px3: Int = UIHelper.dip2px(context, -12.0f)
        val grammarLevelPagerContainer2: NestedScrollableConstraintLayout = binding.grammarLevelPagerContainer
        Intrinsics.checkNotNullExpressionValue(grammarLevelPagerContainer2, "grammarLevelPagerContainer")
        animateViewMarginTop$default(grammarHeaderAnimationHelper, grammarLevelPagerContainer2, dip2px2, dip2px3, 225L, 0L, 16, null)
        val grammarLevelPagerContainer3: NestedScrollableConstraintLayout = binding.grammarLevelPagerContainer
        Intrinsics.checkNotNullExpressionValue(grammarLevelPagerContainer3, "grammarLevelPagerContainer")
        grammarHeaderAnimationHelper.animateViewMarginTop(grammarLevelPagerContainer3, dip2px3, 0, 75L, 225L)
    }
    fun animateHeaderCollapsedToSearch(binding: FragmentGrammarBinding): Unit {
        ConstraintLayout root
        if (binding == null || (root = binding.getRoot()) == null || root.getContext() == null) {
        return
        val grammarHeaderAnimationHelper: GrammarHeaderAnimationHelper = INSTANCE
        val currentGrammarLevelContainer: FrameLayout = binding.currentGrammarLevelContainer
        Intrinsics.checkNotNullExpressionValue(currentGrammarLevelContainer, "currentGrammarLevelContainer")
        animatViewAlpha$default(grammarHeaderAnimationHelper, currentGrammarLevelContainer, 0.0f, 150L, 0L, 8, null)
        val titleText: TextView = binding.titleText
        Intrinsics.checkNotNullExpressionValue(titleText, "titleText")
        animatViewAlpha$default(grammarHeaderAnimationHelper, titleText, 0.0f, 150L, 0L, 8, null)
        val searchOpenButton: ImageButton = binding.searchOpenButton
        Intrinsics.checkNotNullExpressionValue(searchOpenButton, "searchOpenButton")
        animatViewAlpha$default(grammarHeaderAnimationHelper, searchOpenButton, 0.0f, 150L, 0L, 8, null)
        val profileButton: ImageButton = binding.profileButton
        Intrinsics.checkNotNullExpressionValue(profileButton, "profileButton")
        animatViewAlpha$default(grammarHeaderAnimationHelper, profileButton, 0.0f, 150L, 0L, 8, null)
        val chevronIconExpand: View = binding.chevronIconExpand
        Intrinsics.checkNotNullExpressionValue(chevronIconExpand, "chevronIconExpand")
        animatViewAlpha$default(grammarHeaderAnimationHelper, chevronIconExpand, 0.0f, 150L, 0L, 8, null)
        val searchTextInput: EditText = binding.searchTextInput
        Intrinsics.checkNotNullExpressionValue(searchTextInput, "searchTextInput")
        animatViewAlpha$default(grammarHeaderAnimationHelper, searchTextInput, 1.0f, 150L, 0L, 8, null)
        val searchCancelButton: TextView = binding.searchCancelButton
        Intrinsics.checkNotNullExpressionValue(searchCancelButton, "searchCancelButton")
        animatViewAlpha$default(grammarHeaderAnimationHelper, searchCancelButton, 1.0f, 150L, 0L, 8, null)
    }
    fun animateHeaderExpandedToCollapsed(binding: FragmentGrammarBinding): Unit {
        ConstraintLayout root
        Context context
        if (binding == null || (root = binding.getRoot()) == null || (context = root.getContext()) == null) {
        return
        val grammarHeaderAnimationHelper: GrammarHeaderAnimationHelper = INSTANCE
        val currentGrammarLevelContainer: FrameLayout = binding.currentGrammarLevelContainer
        Intrinsics.checkNotNullExpressionValue(currentGrammarLevelContainer, "currentGrammarLevelContainer")
        animateViewTranslationY$default(grammarHeaderAnimationHelper, currentGrammarLevelContainer, 0.0f, DURATION, 0L, 8, null)
        val currentGrammarLevelContainer2: FrameLayout = binding.currentGrammarLevelContainer
        Intrinsics.checkNotNullExpressionValue(currentGrammarLevelContainer2, "currentGrammarLevelContainer")
        grammarHeaderAnimationHelper.animateViewScale(currentGrammarLevelContainer2, 1.0f, 225L, 75L)
        val currentGrammarLevelContainer3: FrameLayout = binding.currentGrammarLevelContainer
        Intrinsics.checkNotNullExpressionValue(currentGrammarLevelContainer3, "currentGrammarLevelContainer")
        animatViewAlpha$default(grammarHeaderAnimationHelper, currentGrammarLevelContainer3, 1.0f, 0L, 0L, 8, null)
        val chevronIconExpand: View = binding.chevronIconExpand
        Intrinsics.checkNotNullExpressionValue(chevronIconExpand, "chevronIconExpand")
        grammarHeaderAnimationHelper.animatViewAlpha(chevronIconExpand, 1.0f, 75L, 225L)
        val chevronIconCollapse: View = binding.chevronIconCollapse
        Intrinsics.checkNotNullExpressionValue(chevronIconCollapse, "chevronIconCollapse")
        animatViewAlpha$default(grammarHeaderAnimationHelper, chevronIconCollapse, 0.0f, 75L, 0L, 8, null)
        val grammarLevelPagerContainer: NestedScrollableConstraintLayout = binding.grammarLevelPagerContainer
        Intrinsics.checkNotNullExpressionValue(grammarLevelPagerContainer, "grammarLevelPagerContainer")
        animatViewAlpha$default(grammarHeaderAnimationHelper, grammarLevelPagerContainer, 0.0f, 0L, 0L, 8, null)
        val dip2px: Int = UIHelper.dip2px(context, -72.0f)
        val dip2px2: Int = UIHelper.dip2px(context, -12.0f)
        val grammarLevelPagerContainer2: NestedScrollableConstraintLayout = binding.grammarLevelPagerContainer
        Intrinsics.checkNotNullExpressionValue(grammarLevelPagerContainer2, "grammarLevelPagerContainer")
        animateViewMarginTop$default(grammarHeaderAnimationHelper, grammarLevelPagerContainer2, 0, dip2px2, 75L, 0L, 16, null)
        val grammarLevelPagerContainer3: NestedScrollableConstraintLayout = binding.grammarLevelPagerContainer
        Intrinsics.checkNotNullExpressionValue(grammarLevelPagerContainer3, "grammarLevelPagerContainer")
        grammarHeaderAnimationHelper.animateViewMarginTop(grammarLevelPagerContainer3, dip2px2, dip2px, 225L, 75L)
    }
    fun animateHeaderExpandedToSearch(binding: FragmentGrammarBinding): Unit {
        ConstraintLayout root
        Context context
        if (binding == null || (root = binding.getRoot()) == null || (context = root.getContext()) == null) {
        return
        val grammarHeaderAnimationHelper: GrammarHeaderAnimationHelper = INSTANCE
        val titleText: TextView = binding.titleText
        Intrinsics.checkNotNullExpressionValue(titleText, "titleText")
        animatViewAlpha$default(grammarHeaderAnimationHelper, titleText, 0.0f, 150L, 0L, 8, null)
        val searchOpenButton: ImageButton = binding.searchOpenButton
        Intrinsics.checkNotNullExpressionValue(searchOpenButton, "searchOpenButton")
        animatViewAlpha$default(grammarHeaderAnimationHelper, searchOpenButton, 0.0f, 150L, 0L, 8, null)
        val profileButton: ImageButton = binding.profileButton
        Intrinsics.checkNotNullExpressionValue(profileButton, "profileButton")
        animatViewAlpha$default(grammarHeaderAnimationHelper, profileButton, 0.0f, 150L, 0L, 8, null)
        val currentGrammarLevelContainer: FrameLayout = binding.currentGrammarLevelContainer
        Intrinsics.checkNotNullExpressionValue(currentGrammarLevelContainer, "currentGrammarLevelContainer")
        animateViewTranslationY$default(grammarHeaderAnimationHelper, currentGrammarLevelContainer, 0.0f, DURATION, 0L, 8, null)
        val currentGrammarLevelContainer2: FrameLayout = binding.currentGrammarLevelContainer
        Intrinsics.checkNotNullExpressionValue(currentGrammarLevelContainer2, "currentGrammarLevelContainer")
        grammarHeaderAnimationHelper.animateViewScale(currentGrammarLevelContainer2, 1.0f, 225L, 75L)
        val chevronIconCollapse: View = binding.chevronIconCollapse
        Intrinsics.checkNotNullExpressionValue(chevronIconCollapse, "chevronIconCollapse")
        animatViewAlpha$default(grammarHeaderAnimationHelper, chevronIconCollapse, 0.0f, 75L, 0L, 8, null)
        val grammarLevelPagerContainer: NestedScrollableConstraintLayout = binding.grammarLevelPagerContainer
        Intrinsics.checkNotNullExpressionValue(grammarLevelPagerContainer, "grammarLevelPagerContainer")
        animatViewAlpha$default(grammarHeaderAnimationHelper, grammarLevelPagerContainer, 0.0f, 0L, 0L, 8, null)
        val dip2px: Int = UIHelper.dip2px(context, -72.0f)
        val dip2px2: Int = UIHelper.dip2px(context, -12.0f)
        val grammarLevelPagerContainer2: NestedScrollableConstraintLayout = binding.grammarLevelPagerContainer
        Intrinsics.checkNotNullExpressionValue(grammarLevelPagerContainer2, "grammarLevelPagerContainer")
        animateViewMarginTop$default(grammarHeaderAnimationHelper, grammarLevelPagerContainer2, 0, dip2px2, 75L, 0L, 16, null)
        val grammarLevelPagerContainer3: NestedScrollableConstraintLayout = binding.grammarLevelPagerContainer
        Intrinsics.checkNotNullExpressionValue(grammarLevelPagerContainer3, "grammarLevelPagerContainer")
        grammarHeaderAnimationHelper.animateViewMarginTop(grammarLevelPagerContainer3, dip2px2, dip2px, 225L, 75L)
        val searchTextInput: EditText = binding.searchTextInput
        Intrinsics.checkNotNullExpressionValue(searchTextInput, "searchTextInput")
        animatViewAlpha$default(grammarHeaderAnimationHelper, searchTextInput, 1.0f, 150L, 0L, 8, null)
        val searchCancelButton: TextView = binding.searchCancelButton
        Intrinsics.checkNotNullExpressionValue(searchCancelButton, "searchCancelButton")
        animatViewAlpha$default(grammarHeaderAnimationHelper, searchCancelButton, 1.0f, 150L, 0L, 8, null)
    }
    fun animateHeaderSearchToCollapsed(binding: FragmentGrammarBinding): Unit {
        ConstraintLayout root
        if (binding == null || (root = binding.getRoot()) == null || root.getContext() == null) {
        return
        val grammarHeaderAnimationHelper: GrammarHeaderAnimationHelper = INSTANCE
        val searchTextInput: EditText = binding.searchTextInput
        Intrinsics.checkNotNullExpressionValue(searchTextInput, "searchTextInput")
        animatViewAlpha$default(grammarHeaderAnimationHelper, searchTextInput, 0.0f, 150L, 0L, 8, null)
        val searchCancelButton: TextView = binding.searchCancelButton
        Intrinsics.checkNotNullExpressionValue(searchCancelButton, "searchCancelButton")
        animatViewAlpha$default(grammarHeaderAnimationHelper, searchCancelButton, 0.0f, 150L, 0L, 8, null)
        val currentGrammarLevelContainer: FrameLayout = binding.currentGrammarLevelContainer
        Intrinsics.checkNotNullExpressionValue(currentGrammarLevelContainer, "currentGrammarLevelContainer")
        animatViewAlpha$default(grammarHeaderAnimationHelper, currentGrammarLevelContainer, 1.0f, 150L, 0L, 8, null)
        val titleText: TextView = binding.titleText
        Intrinsics.checkNotNullExpressionValue(titleText, "titleText")
        animatViewAlpha$default(grammarHeaderAnimationHelper, titleText, 1.0f, 150L, 0L, 8, null)
        val searchOpenButton: ImageButton = binding.searchOpenButton
        Intrinsics.checkNotNullExpressionValue(searchOpenButton, "searchOpenButton")
        animatViewAlpha$default(grammarHeaderAnimationHelper, searchOpenButton, 1.0f, 150L, 0L, 8, null)
        val profileButton: ImageButton = binding.profileButton
        Intrinsics.checkNotNullExpressionValue(profileButton, "profileButton")
        animatViewAlpha$default(grammarHeaderAnimationHelper, profileButton, 1.0f, 150L, 0L, 8, null)
        val chevronIconExpand: View = binding.chevronIconExpand
        Intrinsics.checkNotNullExpressionValue(chevronIconExpand, "chevronIconExpand")
        animatViewAlpha$default(grammarHeaderAnimationHelper, chevronIconExpand, 1.0f, 150L, 0L, 8, null)
    }
    fun animatViewAlpha(view: View, toAlpha: Float, duration: Long, startDelay: Long): Unit {
        view.animate().alpha(toAlpha).setDuration(duration).setStartDelay(startDelay).setInterpolator(LinearInterpolator()).withLayer().withStartAction(Runnable() {             override // java.lang.Runnable
        void run() {
        GrammarHeaderAnimationHelper.animatViewAlpha$lambda$0(toAlpha, view)
        }).withEndAction(Runnable() {             override // java.lang.Runnable
        void run() {
        GrammarHeaderAnimationHelper.animatViewAlpha$lambda$1(toAlpha, view)
        }).start()
    }
    fun animateViewMarginTop(view: View, fromMargin: Int, toMargin: Int, duration: Long, startDelay: Long): Unit {
        val ofInt: ValueAnimator = ValueAnimator.ofInt(fromMargin, toMargin)
        ofInt.setDuration(duration)
        ofInt.setStartDelay(startDelay)
        ofInt.setInterpolator(LinearInterpolator())
        ofInt.addUpdateListener(ValueAnimator.AnimatorUpdateListener() {             override // android.animation.ValueAnimator.AnimatorUpdateListener
        void onAnimationUpdate(ValueAnimator valueAnimator) {
        GrammarHeaderAnimationHelper.animateViewMarginTop$lambda$0$0(view, valueAnimator)
        })
        ofInt.start()
    }
    private var animatedValue: Any
    private var intValue: Int
    private var layoutParams: LayoutParams
    private var marginLayoutParams: MarginLayoutParams
    fun animateViewScale(view: View, toScale: Float, duration: Long, startDelay: Long): Unit {
        view.setPivotY(0.0f)
        view.animate().scaleX(toScale).scaleY(toScale).setDuration(duration).setStartDelay(startDelay).setInterpolator(LinearInterpolator()).withLayer().start()
    }
    fun animateViewTranslationY(view: View, toPosition: Float, duration: Long, startDelay: Long): Unit {
        view.animate().translationY(toPosition).setDuration(duration).setStartDelay(startDelay).setInterpolator(LinearInterpolator()).withLayer().start()
    }
}
