package com.lolaspeak.lolaspeak.modules.shortonboarding.activity

import android.os.Bundle
import android.os.SystemClock
import android.view.View
import androidx.activity.OnBackPressedCallback
import androidx.viewpager2.widget.ViewPager2
import com.lolaspeak.lolaspeak.components.LocalizedActivity
import com.lolaspeak.lolaspeak.databinding.ActivityShortOnboardingBinding
import com.lolaspeak.lolaspeak.extensions.getViewHolderAt
import com.lolaspeak.lolaspeak.extensions.performHapticFeedback
import com.lolaspeak.lolaspeak.helpers.BackgroundFactory
import com.lolaspeak.lolaspeak.modules.shortonboarding.ShortOnboardingConfigurator
import com.lolaspeak.lolaspeak.modules.shortonboarding.adapters.ShortOnboardingPageAdapter
import com.lolaspeak.lolaspeak.modules.shortonboarding.interactor.ShortOnboardingInteractorInput
import com.lolaspeak.lolaspeak.modules.shortonboarding.model.ShortOnboardingPageItem
import com.lolaspeak.lolaspeak.modules.shortonboarding.router.ShortOnboardingRouterInput

class ShortOnboardingActivity : LocalizedActivity(), ShortOnboardingActivityInput {

    private lateinit var interactor: ShortOnboardingInteractorInput
    private lateinit var router: ShortOnboardingRouterInput
    private lateinit var binding: ActivityShortOnboardingBinding
    private val shortOnboardingPageAdapter = ShortOnboardingPageAdapter()
    private var lastNextClickTime = 0L

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityShortOnboardingBinding.inflate(layoutInflater)
        setContentView(binding.root)
        ShortOnboardingConfigurator.configure(this)
        configureView()
        interactor.initialize()
    }

    fun configure(interactor: ShortOnboardingInteractorInput, router: ShortOnboardingRouterInput) {
        this.interactor = interactor
        this.router = router
    }

    private fun configureView() {
        val normalBackground = BackgroundFactory.segmentedProgressNormal(this)
        val currentBackground = BackgroundFactory.segmentedProgressCurrent(this)
        binding.progressBar.setNormalBackground(normalBackground)
        binding.progressBar.setCurrentBackground(currentBackground)
        binding.progressBar.setPassedBackground(currentBackground)
        binding.nextButton.background = BackgroundFactory.primaryButton(this)
        binding.nextButton.setOnClickListener { view ->
            // one page per tap: repeated taps (fast double taps, or one emulator click delivered several times)
            // arriving while the page is still changing would otherwise skip pages
            val now = SystemClock.elapsedRealtime()
            if (now - lastNextClickTime < NEXT_CLICK_INTERVAL_MS) return@setOnClickListener
            lastNextClickTime = now
            view.performHapticFeedback()
            interactor.requestNextPage()
        }
        binding.contentPager.offscreenPageLimit = 1
        binding.contentPager.isUserInputEnabled = false
        binding.contentPager.adapter = shortOnboardingPageAdapter
        binding.contentPager.registerOnPageChangeCallback(object : ViewPager2.OnPageChangeCallback() {
            override fun onPageSelected(position: Int) {
                super.onPageSelected(position)
                // only the selected page plays (see ShortOnboardingPageAdapter.showPage)
                shortOnboardingPageAdapter.showPage(position)
            }
        })
        setupBackPressedHandler()
    }

    override fun onResume() {
        super.onResume()
        shortOnboardingPageAdapter.resumePlayback()
    }

    override fun onPause() {
        super.onPause()
        shortOnboardingPageAdapter.pausePlayback()
    }

    override fun onDestroy() {
        shortOnboardingPageAdapter.releasePlayback()
        super.onDestroy()
    }

    private fun setupBackPressedHandler() {
        onBackPressedDispatcher.addCallback(this, object : OnBackPressedCallback(true) {
            override fun handleOnBackPressed() {
                interactor.requestPrevPage()
            }
        })
    }

    override fun displayPages(pages: List<ShortOnboardingPageItem>) {
        shortOnboardingPageAdapter.submitList(pages)
        binding.progressBar.initialize(pages.size, 1)
    }

    override fun displayPage(index: Int) {
        binding.contentPager.currentItem = index
        binding.progressBar.setProgress(index + 1)
    }

    override fun displayWhatYouGetPaging(index: Int) {
        val viewHolder = binding.contentPager.getViewHolderAt(index)
        (viewHolder as? ShortOnboardingPageAdapter.WhatYouGetViewHolder)?.startPaging()
    }

    override fun displayFreeTrialEnabled(index: Int) {
        binding.progressBar.visibility = View.GONE
        binding.nextButton.visibility = View.GONE
        val viewHolder = binding.contentPager.getViewHolderAt(index)
        (viewHolder as? ShortOnboardingPageAdapter.FreeTrialItemViewHolder)?.playAnimation {
            interactor.requestNextPage()
        }
    }

    override fun displayPaywall() {
        router.openPaywall()
    }

    override fun displayFirstLaunchLanguage() {
        router.openFirstLaunchLanguage()
    }

    companion object {
        const val FREE_TRIAL_AVAILABLE_EXTRA = "FREE_TRIAL_AVAILABLE_EXTRA"
        const val FREE_TRIAL_DAYS_EXTRA = "FREE_TRIAL_DAYS_EXTRA"
        const val IS_SUBSCRIBED_EXTRA = "IS_SUBSCRIBED_EXTRA"
        /** Minimum time between two accepted Next taps (the page change takes ~300 ms). */
        private const val NEXT_CLICK_INTERVAL_MS = 700L
    }
}
