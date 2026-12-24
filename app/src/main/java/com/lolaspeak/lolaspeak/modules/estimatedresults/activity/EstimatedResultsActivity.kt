package com.lolaspeak.lolaspeak.modules.estimatedresults.activity

import com.lolaspeak.lolaspeak.services.jsonassets.setDbAnimation
import android.content.res.Resources
import android.os.Bundle
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import androidx.activity.OnBackPressedCallback
import androidx.core.view.get
import androidx.recyclerview.widget.RecyclerView
import androidx.viewpager2.widget.MarginPageTransformer
import androidx.viewpager2.widget.ViewPager2
import com.airbnb.lottie.LottieDrawable
import com.google.android.material.tabs.TabLayoutMediator
import com.lolaspeak.lolaspeak.R
import com.lolaspeak.lolaspeak.components.LocalizedActivity
import com.lolaspeak.lolaspeak.databinding.ActivityEstimatedResultsBinding
import com.lolaspeak.lolaspeak.extensions.performHapticFeedback
import com.lolaspeak.lolaspeak.helpers.BackgroundFactory
import com.lolaspeak.lolaspeak.helpers.UIHelper
import com.lolaspeak.lolaspeak.modules.estimatedresults.EstimatedResultsConfigurator
import com.lolaspeak.lolaspeak.modules.estimatedresults.adapter.EstimatedResultItemAdapter
import com.lolaspeak.lolaspeak.modules.estimatedresults.interactor.EstimatedResultsInteractorInput
import com.lolaspeak.lolaspeak.modules.estimatedresults.model.EstimatedResultItem
import com.lolaspeak.lolaspeak.modules.estimatedresults.router.EstimatedResultsRouterInput

class EstimatedResultsActivity : LocalizedActivity(), EstimatedResultsActivityInput {

    private lateinit var interactor: EstimatedResultsInteractorInput
    private lateinit var router: EstimatedResultsRouterInput
    private lateinit var binding: ActivityEstimatedResultsBinding
    private val viewAdapter = EstimatedResultItemAdapter()
    private val pulseAnimationSources = listOf(
        "PulseBlue.json",
        "PulseGreen.json",
        "PulsePink.json",
        "PulseYellow.json"
    )

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityEstimatedResultsBinding.inflate(layoutInflater)
        setContentView(binding.root)
        EstimatedResultsConfigurator.configure(this)
        configureView()
        interactor.initialize()
    }

    fun configure(interactor: EstimatedResultsInteractorInput, router: EstimatedResultsRouterInput) {
        this.interactor = interactor
        this.router = router
    }

    private fun configureView() {
        with(binding) {
            continueButton.background = BackgroundFactory.primaryButton(this@EstimatedResultsActivity)
            continueButton.setOnClickListener {
                interactor.requestNext()
            }
            prevButton.setOnClickListener {
                interactor.requestPrevious()
            }
            (resultsPager.getChildAt(0) as RecyclerView).overScrollMode = View.OVER_SCROLL_NEVER
            val pageTransformer = MarginPageTransformer(
                (12 * Resources.getSystem().displayMetrics.density).toInt()
            )
            resultsPager.setPageTransformer(pageTransformer)
            resultsPager.registerOnPageChangeCallback(object : ViewPager2.OnPageChangeCallback() {
                override fun onPageScrolled(position: Int, positionOffset: Float, positionOffsetPixels: Int) {
                    super.onPageScrolled(position, positionOffset, positionOffsetPixels)
                    waveAnimation.progress = (position + positionOffset) / 3f
                    if (positionOffset == 0f) {
                        pulseAnimation.setDbAnimation(pulseAnimationSources[position])
                        pulseAnimation.playAnimation()
                        pulseAnimation.visibility = View.VISIBLE
                        getViewHolder(position)?.playAnimation()
                        return
                    }
                    pulseAnimation.pauseAnimation()
                    pulseAnimation.progress = 0f
                    pulseAnimation.visibility = View.GONE
                }

                override fun onPageSelected(position: Int) {
                    super.onPageSelected(position)
                    resultsPager.performHapticFeedback()
                    prevButton.visibility = if (position == 0) View.GONE else View.VISIBLE
                    interactor.onPageSelected(position)
                }
            })
            resultsPager.adapter = viewAdapter
            TabLayoutMediator(tabLayout, resultsPager) { tab, _ ->
                val size = UIHelper.dip2px(this@EstimatedResultsActivity, 8f)
                val imageView = ImageView(this@EstimatedResultsActivity)
                imageView.layoutParams = ViewGroup.LayoutParams(size, size)
                imageView.setImageResource(R.drawable.tab_selector)
                tab.customView = imageView
            }.attach()
            pulseAnimation.setDbAnimation(pulseAnimationSources[0])
            pulseAnimation.repeatMode = LottieDrawable.RESTART
            pulseAnimation.repeatCount = LottieDrawable.INFINITE
            waveAnimation.setDbAnimation("FirstLaunchWave.json")
        }
        setupBackPressedHandler()
    }

    private fun setupBackPressedHandler() {
        onBackPressedDispatcher.addCallback(this, object : OnBackPressedCallback(true) {
            override fun handleOnBackPressed() {
                interactor.requestPrevious()
            }
        })
    }

    private fun getViewHolder(position: Int): EstimatedResultItemAdapter.EstimatedResultItemViewHolder? {
        val recyclerView = binding.resultsPager[0] as RecyclerView
        val holder = recyclerView.findViewHolderForAdapterPosition(position)
        return holder as? EstimatedResultItemAdapter.EstimatedResultItemViewHolder
    }

    override fun displayPaywall() {
        binding.resultsPager.performHapticFeedback()
        router.openPaywall()
    }

    override fun closeActivity() {
        binding.resultsPager.performHapticFeedback()
        router.closeActivity()
    }

    override fun displayEstimatedResults(items: List<EstimatedResultItem>) {
        binding.resultsPager.offscreenPageLimit = items.size - 1
        viewAdapter.submitList(items)
    }

    override fun displayNext() {
        binding.resultsPager.currentItem = binding.resultsPager.currentItem + 1
    }

    override fun displayPrevious() {
        binding.resultsPager.currentItem = binding.resultsPager.currentItem - 1
    }

    companion object {
        const val PRACTICE_GOAL_EXTRA = "PRACTICE_GOAL_EXTRA"
        const val ENGAGEMENT_RATE_EXTRA = "ENGAGEMENT_RATE_EXTRA"
        const val AGE_EXTRA = "AGE_EXTRA"
        const val HOW_EXTRA = "HOW_EXTRA"
        const val USER_LEVEL_EXTRA = "USER_LEVEL_EXTRA"
    }
}
