package com.lolaspeak.lolaspeak.modules.shortonboarding.activity

import android.graphics.drawable.Drawable
import android.os.Bundle
import android.view.View
import android.widget.Button
import androidx.activity.OnBackPressedCallback
import androidx.recyclerview.widget.RecyclerView
import androidx.viewpager2.widget.ViewPager2
import com.lolaspeak.lolaspeak.components.LocalizedActivity
import com.lolaspeak.lolaspeak.components.SegmentedProgressBar
import com.lolaspeak.lolaspeak.databinding.ActivityShortOnboardingBinding
import com.lolaspeak.lolaspeak.extensions.ViewExtKt
import com.lolaspeak.lolaspeak.extensions.ViewPager2ExtKt
import com.lolaspeak.lolaspeak.helpers.BackgroundFactory
import com.lolaspeak.lolaspeak.modules.shortonboarding.ShortOnboardingConfigurator
import com.lolaspeak.lolaspeak.modules.shortonboarding.adapters.ShortOnboardingPageAdapter
import com.lolaspeak.lolaspeak.modules.shortonboarding.interactor.ShortOnboardingInteractorInput
import com.lolaspeak.lolaspeak.modules.shortonboarding.model.ShortOnboardingPageItem
import com.lolaspeak.lolaspeak.modules.shortonboarding.router.ShortOnboardingRouterInput
import java.util.List
import kotlin.Unit
import kotlin.jvm.functions.Function0
class ShortOnboardingActivity : LocalizedActivity implements ShortOnboardingActivityInput {
    private var xi: ,
    private val FREE_TRIAL_DAYS_EXTRA: String
    private val IS_SUBSCRIBED_EXTRA: String
    private var binding: ActivityShortOnboardingBinding
    private var interactor: ShortOnboardingInteractorInput
    private var router: ShortOnboardingRouterInput
    private val shortOnboardingPageAdapter: ShortOnboardingPageAdapter
    fun onCreate(savedInstanceState: Bundle): Unit {
        super.onCreate(savedInstanceState)
        val inflate: ActivityShortOnboardingBinding = ActivityShortOnboardingBinding.inflate(getLayoutInflater())
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)")
        binding = inflate
        val shortOnboardingInteractorInput: ShortOnboardingInteractorInput = null
        if (inflate == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        inflate = null
        setContentView(inflate.getRoot())
        ShortOnboardingConfigurator.INSTANCE.configure(this)
        configureView()
        val shortOnboardingInteractorInput2: ShortOnboardingInteractorInput = interactor
        if (shortOnboardingInteractorInput2 == null) {
        Intrinsics.throwUninitializedPropertyAccessException("interactor")
        } else {
        shortOnboardingInteractorInput = shortOnboardingInteractorInput2
        shortOnboardingInteractorInput.initialize()
    }
    fun configure(interactor: ShortOnboardingInteractorInput, router: ShortOnboardingRouterInput): Unit {
        interactor = interactor
        router = router
    }
    fun configureView(): Unit {
        val activityShortOnboardingBinding: ActivityShortOnboardingBinding = binding
        if (activityShortOnboardingBinding == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityShortOnboardingBinding = null
        val shortOnboardingActivity: ShortOnboardingActivity = this
        Drawable segmentedProgressNormal$default = BackgroundFactory.segmentedProgressNormal$default(BackgroundFactory.INSTANCE, shortOnboardingActivity, 0.0f, 0.0f, 6, null)
        Drawable segmentedProgressCurrent$default = BackgroundFactory.segmentedProgressCurrent$default(BackgroundFactory.INSTANCE, shortOnboardingActivity, 0.0f, 0.0f, 6, null)
        activityShortOnboardingBinding.progressBar.setNormalBackground(segmentedProgressNormal$default)
        activityShortOnboardingBinding.progressBar.setCurrentBackground(segmentedProgressCurrent$default)
        activityShortOnboardingBinding.progressBar.setPassedBackground(segmentedProgressCurrent$default)
        activityShortOnboardingBinding.nextButton.setBackground(BackgroundFactory.primaryButton$default(BackgroundFactory.INSTANCE, shortOnboardingActivity, 0.0f, 0.0f, 6, null))
        activityShortOnboardingBinding.nextButton.setOnClickListener(View.OnClickListener() {             override // android.view.View.OnClickListener
        void onClick(View view) {
        ShortOnboardingActivity.configureView$lambda$0$0(ShortOnboardingActivity.this, view)
        })
        activityShortOnboardingBinding.contentPager.setOffscreenPageLimit(1)
        activityShortOnboardingBinding.contentPager.setUserInputEnabled(false)
        activityShortOnboardingBinding.contentPager.setAdapter(shortOnboardingPageAdapter)
        activityShortOnboardingBinding.contentPager.registerOnPageChangeCallback(ShortOnboardingActivity$configureView$1$2(this))
        setupBackPressedHandler()
    }
    private var shortOnboardingInteractorInput: ShortOnboardingInteractorInput
    fun setupBackPressedHandler(): Unit {
        getOnBackPressedDispatcher().addCallback(this, OnBackPressedCallback() {             {
        super(true)
        override // androidx.activity.OnBackPressedCallback
        void handleOnBackPressed() {
        ShortOnboardingInteractorInput shortOnboardingInteractorInput
        shortOnboardingInteractorInput = ShortOnboardingActivity.interactor
        if (shortOnboardingInteractorInput == null) {
        Intrinsics.throwUninitializedPropertyAccessException("interactor")
        shortOnboardingInteractorInput = null
        shortOnboardingInteractorInput.requestPrevPage()
        })
    }
    fun displayPages(pages: List<ShortOnboardingPageItem>): Unit {
        shortOnboardingPageAdapter.submitList(pages)
        val activityShortOnboardingBinding: ActivityShortOnboardingBinding = binding
        if (activityShortOnboardingBinding == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityShortOnboardingBinding = null
        activityShortOnboardingBinding.progressBar.initialize(pages.size(), 1)
    }
    fun displayPage(index: Int): Unit {
        val activityShortOnboardingBinding: ActivityShortOnboardingBinding = binding
        val activityShortOnboardingBinding2: ActivityShortOnboardingBinding = null
        if (activityShortOnboardingBinding == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityShortOnboardingBinding = null
        activityShortOnboardingBinding.contentPager.setCurrentItem(index)
        val activityShortOnboardingBinding3: ActivityShortOnboardingBinding = binding
        if (activityShortOnboardingBinding3 == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        } else {
        activityShortOnboardingBinding2 = activityShortOnboardingBinding3
        activityShortOnboardingBinding2.progressBar.setProgress(index + 1)
    }
    fun displayWhatYouGetPaging(index: Int): Unit {
        val activityShortOnboardingBinding: ActivityShortOnboardingBinding = binding
        if (activityShortOnboardingBinding == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityShortOnboardingBinding = null
        val contentPager: ViewPager2 = activityShortOnboardingBinding.contentPager
        Intrinsics.checkNotNullExpressionValue(contentPager, "contentPager")
        val viewHolderAt: ViewHolder = ViewPager2ExtKt.getViewHolderAt(contentPager, index)
        val whatYouGetViewHolder: WhatYouGetViewHolder = viewHolderAt instanceof ShortOnboardingPageAdapter.WhatYouGetViewHolder ? (ShortOnboardingPageAdapter.WhatYouGetViewHolder) viewHolderAt : null
        if (whatYouGetViewHolder != null) {
        whatYouGetViewHolder.startPaging()
    }
    fun displayFreeTrialEnabled(index: Int): Unit {
        val activityShortOnboardingBinding: ActivityShortOnboardingBinding = binding
        if (activityShortOnboardingBinding == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityShortOnboardingBinding = null
        val progressBar: SegmentedProgressBar = activityShortOnboardingBinding.progressBar
        Intrinsics.checkNotNullExpressionValue(progressBar, "progressBar")
        progressBar.setVisibility(8)
        val activityShortOnboardingBinding2: ActivityShortOnboardingBinding = binding
        if (activityShortOnboardingBinding2 == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityShortOnboardingBinding2 = null
        val nextButton: Button = activityShortOnboardingBinding2.nextButton
        Intrinsics.checkNotNullExpressionValue(nextButton, "nextButton")
        nextButton.setVisibility(8)
        val activityShortOnboardingBinding3: ActivityShortOnboardingBinding = binding
        if (activityShortOnboardingBinding3 == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityShortOnboardingBinding3 = null
        val contentPager: ViewPager2 = activityShortOnboardingBinding3.contentPager
        Intrinsics.checkNotNullExpressionValue(contentPager, "contentPager")
        val viewHolderAt: ViewHolder = ViewPager2ExtKt.getViewHolderAt(contentPager, index)
        val freeTrialItemViewHolder: FreeTrialItemViewHolder = viewHolderAt instanceof ShortOnboardingPageAdapter.FreeTrialItemViewHolder ? (ShortOnboardingPageAdapter.FreeTrialItemViewHolder) viewHolderAt : null
        if (freeTrialItemViewHolder != null) {
        freeTrialItemViewHolder.playAnimation(Function0() {                 override // kotlin.jvm.functions.Function0
        Object invoke() {
        Unit displayFreeTrialEnabled$lambda$0
        displayFreeTrialEnabled$lambda$0 = ShortOnboardingActivity.displayFreeTrialEnabled$lambda$0(ShortOnboardingActivity.this)
        return displayFreeTrialEnabled$lambda$0
        })
    }
    private var shortOnboardingInteractorInput: ShortOnboardingInteractorInput
    fun displayPaywall(): Unit {
        val shortOnboardingRouterInput: ShortOnboardingRouterInput = router
        if (shortOnboardingRouterInput == null) {
        Intrinsics.throwUninitializedPropertyAccessException("router")
        shortOnboardingRouterInput = null
        shortOnboardingRouterInput.openPaywall()
    }
    fun displayLanguagesActivity(): Unit {
        val shortOnboardingRouterInput: ShortOnboardingRouterInput = router
        if (shortOnboardingRouterInput == null) {
        Intrinsics.throwUninitializedPropertyAccessException("router")
        shortOnboardingRouterInput = null
        shortOnboardingRouterInput.openLanguagesActivity()
    }
}
