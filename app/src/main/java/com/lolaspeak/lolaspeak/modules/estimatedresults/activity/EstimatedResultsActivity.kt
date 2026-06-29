package com.lolaspeak.lolaspeak.modules.estimatedresults.activity

import android.content.res.Resources
import android.os.Bundle
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import androidx.activity.OnBackPressedCallback
import androidx.core.view.ViewGroupKt
import androidx.recyclerview.widget.RecyclerView
import androidx.viewpager2.widget.MarginPageTransformer
import androidx.viewpager2.widget.ViewPager2
import com.airbnb.lottie.LottieAnimationView
import com.google.android.material.tabs.TabLayout
import com.google.android.material.tabs.TabLayoutMediator
import com.lolaspeak.lolaspeak.R
import com.lolaspeak.lolaspeak.components.LocalizedActivity
import com.lolaspeak.lolaspeak.databinding.ActivityEstimatedResultsBinding
import com.lolaspeak.lolaspeak.extensions.ViewExtKt
import com.lolaspeak.lolaspeak.helpers.BackgroundFactory
import com.lolaspeak.lolaspeak.helpers.UIHelper
import com.lolaspeak.lolaspeak.modules.estimatedresults.EstimatedResultsConfigurator
import com.lolaspeak.lolaspeak.modules.estimatedresults.adapter.EstimatedResultItemAdapter
import com.lolaspeak.lolaspeak.modules.estimatedresults.interactor.EstimatedResultsInteractorInput
import com.lolaspeak.lolaspeak.modules.estimatedresults.model.EstimatedResultItem
import com.lolaspeak.lolaspeak.modules.estimatedresults.router.EstimatedResultsRouterInput
import java.util.List
import kotlin.collections.CollectionsKt
class EstimatedResultsActivity : LocalizedActivity implements EstimatedResultsActivityInput {
    private var xi: ,
    private val ENGAGEMENT_RATE_EXTRA: String
    private val HOW_EXTRA: String
    private val PRACTICE_GOAL_EXTRA: String
    private val USER_LEVEL_EXTRA: String
    private var binding: ActivityEstimatedResultsBinding
    private var interactor: EstimatedResultsInteractorInput
    private var router: EstimatedResultsRouterInput
    private val viewAdapter: EstimatedResultItemAdapter
    private val pulseAnimationSources: List<String>
    fun onCreate(savedInstanceState: Bundle): Unit {
        super.onCreate(savedInstanceState)
        val inflate: ActivityEstimatedResultsBinding = ActivityEstimatedResultsBinding.inflate(getLayoutInflater())
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)")
        binding = inflate
        val estimatedResultsInteractorInput: EstimatedResultsInteractorInput = null
        if (inflate == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        inflate = null
        setContentView(inflate.getRoot())
        EstimatedResultsConfigurator.INSTANCE.configure(this)
        configureView()
        val estimatedResultsInteractorInput2: EstimatedResultsInteractorInput = interactor
        if (estimatedResultsInteractorInput2 == null) {
        Intrinsics.throwUninitializedPropertyAccessException("interactor")
        } else {
        estimatedResultsInteractorInput = estimatedResultsInteractorInput2
        estimatedResultsInteractorInput.initialize()
    }
    fun configure(interactor: EstimatedResultsInteractorInput, router: EstimatedResultsRouterInput): Unit {
        interactor = interactor
        router = router
    }
    fun configureView(): Unit {
        val activityEstimatedResultsBinding: ActivityEstimatedResultsBinding = binding
        if (activityEstimatedResultsBinding == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityEstimatedResultsBinding = null
        activityEstimatedResultsBinding.continueButton.setBackground(BackgroundFactory.primaryButton$default(BackgroundFactory.INSTANCE, this, 0.0f, 0.0f, 6, null))
        activityEstimatedResultsBinding.continueButton.setOnClickListener(View.OnClickListener() {             override // android.view.View.OnClickListener
        void onClick(View view) {
        EstimatedResultsActivity.configureView$lambda$0$0(EstimatedResultsActivity.this, view)
        })
        activityEstimatedResultsBinding.prevButton.setOnClickListener(View.OnClickListener() {             override // android.view.View.OnClickListener
        void onClick(View view) {
        EstimatedResultsActivity.configureView$lambda$0$1(EstimatedResultsActivity.this, view)
        })
        val childAt: View = activityEstimatedResultsBinding.resultsPager.getChildAt(0)
        Intrinsics.checkNotNull(childAt, "null cannot be cast to non-null type androidx.recyclerview.widget.RecyclerView")
        ((RecyclerView) childAt).setOverScrollMode(2)
        activityEstimatedResultsBinding.resultsPager.setPageTransformer(MarginPageTransformer((int) (12 * Resources.getSystem().getDisplayMetrics().density)))
        activityEstimatedResultsBinding.resultsPager.registerOnPageChangeCallback(ViewPager2.OnPageChangeCallback() {             override // androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback
        void onPageScrolled(int position, float positionOffset, int positionOffsetPixels) {
        List list
        EstimatedResultItemAdapter.EstimatedResultItemViewHolder viewHolder
        super.onPageScrolled(position, positionOffset, positionOffsetPixels)
        ActivityEstimatedResultsBinding.waveAnimation.setProgress((position + positionOffset) / 3.0f)
        if (positionOffset == 0.0f) {
        val lottieAnimationView: LottieAnimationView = ActivityEstimatedResultsBinding.pulseAnimation
        list = pulseAnimationSources
        lottieAnimationView.setAnimation((String) list.get(position))
        ActivityEstimatedResultsBinding.pulseAnimation.playAnimation()
        ActivityEstimatedResultsBinding.pulseAnimation.setVisibility(0)
        viewHolder = getViewHolder(position)
        if (viewHolder != null) {
        viewHolder.playAnimation()
        return
        return
        ActivityEstimatedResultsBinding.pulseAnimation.pauseAnimation()
        ActivityEstimatedResultsBinding.pulseAnimation.setProgress(0.0f)
        ActivityEstimatedResultsBinding.pulseAnimation.setVisibility(8)
        override // androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback
        void onPageSelected(int position) {
        EstimatedResultsInteractorInput estimatedResultsInteractorInput
        super.onPageSelected(position)
        val resultsPager: ViewPager2 = ActivityEstimatedResultsBinding.resultsPager
        Intrinsics.checkNotNullExpressionValue(resultsPager, "resultsPager")
        ViewExtKt.performHapticFeedback(resultsPager)
        ActivityEstimatedResultsBinding.prevButton.setVisibility(position == 0 ? 8 : 0)
        estimatedResultsInteractorInput = interactor
        if (estimatedResultsInteractorInput == null) {
        Intrinsics.throwUninitializedPropertyAccessException("interactor")
        estimatedResultsInteractorInput = null
        estimatedResultsInteractorInput.onPageSelected(position)
        })
        activityEstimatedResultsBinding.resultsPager.setAdapter(viewAdapter)
        TabLayoutMediator(activityEstimatedResultsBinding.tabLayout, activityEstimatedResultsBinding.resultsPager, TabLayoutMediator.TabConfigurationStrategy() {             override // com.google.android.material.tabs.TabLayoutMediator.TabConfigurationStrategy
        void onConfigureTab(TabLayout.Tab tab, int i) {
        EstimatedResultsActivity.configureView$lambda$0$2(EstimatedResultsActivity.this, tab, i)
        }).attach()
        activityEstimatedResultsBinding.pulseAnimation.setAnimation(pulseAnimationSources.get(0))
        activityEstimatedResultsBinding.pulseAnimation.setRepeatMode(1)
        activityEstimatedResultsBinding.pulseAnimation.setRepeatCount(-1)
        activityEstimatedResultsBinding.waveAnimation.setAnimation("FirstLaunchWave.json")
        setupBackPressedHandler()
    }
    fun getViewHolder(position: Int): EstimatedResultItemViewHolder {
        val activityEstimatedResultsBinding: ActivityEstimatedResultsBinding = binding
        if (activityEstimatedResultsBinding == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityEstimatedResultsBinding = null
        val resultsPager: ViewPager2 = activityEstimatedResultsBinding.resultsPager
        Intrinsics.checkNotNullExpressionValue(resultsPager, "resultsPager")
        val view: View = ViewGroupKt.get(resultsPager, 0)
        Intrinsics.checkNotNull(view, "null cannot be cast to non-null type androidx.recyclerview.widget.RecyclerView")
        val findViewHolderForAdapterPosition: ViewHolder = ((RecyclerView) view).findViewHolderForAdapterPosition(position)
        if (findViewHolderForAdapterPosition instanceof EstimatedResultItemAdapter.EstimatedResultItemViewHolder) {
        return (EstimatedResultItemAdapter.EstimatedResultItemViewHolder) findViewHolderForAdapterPosition
        return null
    }
    fun displayPaywall(): Unit {
        val activityEstimatedResultsBinding: ActivityEstimatedResultsBinding = binding
        val estimatedResultsRouterInput: EstimatedResultsRouterInput = null
        if (activityEstimatedResultsBinding == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityEstimatedResultsBinding = null
        val resultsPager: ViewPager2 = activityEstimatedResultsBinding.resultsPager
        Intrinsics.checkNotNullExpressionValue(resultsPager, "resultsPager")
        ViewExtKt.performHapticFeedback(resultsPager)
        val estimatedResultsRouterInput2: EstimatedResultsRouterInput = router
        if (estimatedResultsRouterInput2 == null) {
        Intrinsics.throwUninitializedPropertyAccessException("router")
        } else {
        estimatedResultsRouterInput = estimatedResultsRouterInput2
        estimatedResultsRouterInput.openPaywall()
    }
    fun closeActivity(): Unit {
        val activityEstimatedResultsBinding: ActivityEstimatedResultsBinding = binding
        val estimatedResultsRouterInput: EstimatedResultsRouterInput = null
        if (activityEstimatedResultsBinding == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityEstimatedResultsBinding = null
        val resultsPager: ViewPager2 = activityEstimatedResultsBinding.resultsPager
        Intrinsics.checkNotNullExpressionValue(resultsPager, "resultsPager")
        ViewExtKt.performHapticFeedback(resultsPager)
        val estimatedResultsRouterInput2: EstimatedResultsRouterInput = router
        if (estimatedResultsRouterInput2 == null) {
        Intrinsics.throwUninitializedPropertyAccessException("router")
        } else {
        estimatedResultsRouterInput = estimatedResultsRouterInput2
        estimatedResultsRouterInput.closeActivity()
    }
    fun displayEstimatedResults(items: List<EstimatedResultItem>): Unit {
        val activityEstimatedResultsBinding: ActivityEstimatedResultsBinding = binding
        if (activityEstimatedResultsBinding == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityEstimatedResultsBinding = null
        activityEstimatedResultsBinding.resultsPager.setOffscreenPageLimit(items.size() - 1)
        viewAdapter.submitList(items)
    }
    fun displayNext(): Unit {
        val activityEstimatedResultsBinding: ActivityEstimatedResultsBinding = binding
        if (activityEstimatedResultsBinding == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityEstimatedResultsBinding = null
        val viewPager2: ViewPager2 = activityEstimatedResultsBinding.resultsPager
        viewPager2.setCurrentItem(viewPager2.getCurrentItem() + 1)
    }
    fun displayPrevious(): Unit {
        val activityEstimatedResultsBinding: ActivityEstimatedResultsBinding = binding
        if (activityEstimatedResultsBinding == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityEstimatedResultsBinding = null
        activityEstimatedResultsBinding.resultsPager.setCurrentItem(r1.getCurrentItem() - 1)
    }
}
