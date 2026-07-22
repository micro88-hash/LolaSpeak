package com.lolaspeak.lolaspeak.modules.freespeaking.activity

import android.content.res.Resources
import android.os.Bundle
import android.util.DisplayMetrics
import android.view.View
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.lifecycle.Lifecycle
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.LinearSmoothScroller
import androidx.recyclerview.widget.RecyclerView
import androidx.viewpager2.widget.MarginPageTransformer
import androidx.viewpager2.widget.ViewPager2
import com.lolaspeak.lolaspeak.R
import com.lolaspeak.lolaspeak.components.LocalizedActivity
import com.lolaspeak.lolaspeak.databinding.ActivityFreeSpeakingBinding
import com.lolaspeak.lolaspeak.extensions.isRtl
import com.lolaspeak.lolaspeak.extensions.performHapticFeedback
import com.lolaspeak.lolaspeak.helpers.BackgroundFactory
import com.lolaspeak.lolaspeak.helpers.UIHelper
import com.lolaspeak.lolaspeak.listeners.TouchClickListener
import com.lolaspeak.lolaspeak.modules.freespeaking.FreeSpeakingConfigurator
import com.lolaspeak.lolaspeak.modules.freespeaking.adapters.FreeSpeakingCategoryItemAdapter
import com.lolaspeak.lolaspeak.modules.freespeaking.adapters.FreeSpeakingProgramSectionAdapter
import com.lolaspeak.lolaspeak.modules.freespeaking.adapters.FreeSpeakingSelectedTopicItemAdapter
import com.lolaspeak.lolaspeak.modules.freespeaking.interactor.FreeSpeakingInteractorInput
import com.lolaspeak.lolaspeak.modules.freespeaking.model.FreeSpeakingCategoryItem
import com.lolaspeak.lolaspeak.modules.freespeaking.model.FreeSpeakingProgramSection
import com.lolaspeak.lolaspeak.modules.freespeaking.model.FreeSpeakingSelectedTopicItem
import com.lolaspeak.lolaspeak.modules.freespeaking.model.ProgramSectionsScrollingParams
import com.lolaspeak.lolaspeak.modules.freespeaking.router.FreeSpeakingRouterInput
import com.r0adkll.slidr.Slidr

class FreeSpeakingActivity : LocalizedActivity(), FreeSpeakingActivityInput {

    private lateinit var interactor: FreeSpeakingInteractorInput
    private lateinit var router: FreeSpeakingRouterInput
    private lateinit var binding: ActivityFreeSpeakingBinding
    private lateinit var freeSpeakingSelectedTopicItemAdapter: FreeSpeakingSelectedTopicItemAdapter
    private lateinit var freeSpeakingCategoryItemAdapter: FreeSpeakingCategoryItemAdapter
    private lateinit var freeSpeakingProgramSectionAdapter: FreeSpeakingProgramSectionAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityFreeSpeakingBinding.inflate(layoutInflater)
        setContentView(binding.root)
        if (!resources.isRtl) {
            Slidr.attach(this)
        }
        FreeSpeakingConfigurator.configure(this)
        configureView()
    }

    fun configure(interactor: FreeSpeakingInteractorInput, router: FreeSpeakingRouterInput) {
        this.interactor = interactor
        this.router = router
    }

    private fun configureView() {
        ViewCompat.setOnApplyWindowInsetsListener(binding.root) { _, insets ->
            val systemInsets = insets.getInsets(
                WindowInsetsCompat.Type.systemBars() or WindowInsetsCompat.Type.displayCutout()
            )
            binding.programRecyclerView.setPadding(
                binding.programRecyclerView.paddingLeft,
                binding.programRecyclerView.paddingTop,
                binding.programRecyclerView.paddingRight,
                systemInsets.bottom
            )
            insets
        }
        binding.closeButton.setOnClickListener { interactor.close() }
        binding.programButton.background = BackgroundFactory.listItemSelected(this, 16f, 1f)
        binding.programButton.setOnClickListener {
            it.performHapticFeedback()
            interactor.requestFreeSpeakingProgram()
        }
        binding.topicsButton.background = BackgroundFactory.listItemNormal(this, 16f, 1f)
        binding.topicsButton.setOnClickListener {
            it.performHapticFeedback()
            interactor.requestFreeSpeakingTopics()
        }
        binding.freeSpeakingSelectedTopicItemPager.offscreenPageLimit = 1
        (binding.freeSpeakingSelectedTopicItemPager.getChildAt(0) as RecyclerView).overScrollMode =
            View.OVER_SCROLL_NEVER
        binding.freeSpeakingSelectedTopicItemPager.setPageTransformer(
            MarginPageTransformer((16 * Resources.getSystem().displayMetrics.density).toInt())
        )
        binding.freeSpeakingSelectedTopicItemPager.registerOnPageChangeCallback(
            object : ViewPager2.OnPageChangeCallback() {
                private var firstTimeLoad = true

                override fun onPageSelected(position: Int) {
                    super.onPageSelected(position)
                    interactor.setCurrentFreeSpeakingTopic(position)
                    if (firstTimeLoad) {
                        firstTimeLoad = false
                    } else {
                        binding.freeSpeakingSelectedTopicItemPager.performHapticFeedback()
                    }
                    binding.freeSpeakingTopicItemPrev.visibility =
                        if (position == 0) View.INVISIBLE else View.VISIBLE
                    val itemCount =
                        binding.freeSpeakingSelectedTopicItemPager.adapter?.itemCount ?: 0
                    binding.freeSpeakingTopicItemNext.visibility =
                        if (position == itemCount - 1) View.INVISIBLE else View.VISIBLE
                }
            }
        )
        binding.freeSpeakingTopicItemPrev.setOnTouchListener(
            TouchClickListener(
                this,
                { motionEvent ->
                    binding.freeSpeakingSelectedTopicItemPager.dispatchTouchEvent(motionEvent)
                },
                {
                    binding.freeSpeakingSelectedTopicItemPager.currentItem =
                        binding.freeSpeakingSelectedTopicItemPager.currentItem - 1
                }
            )
        )
        binding.freeSpeakingTopicItemNext.setOnTouchListener(
            TouchClickListener(
                this,
                { motionEvent ->
                    binding.freeSpeakingSelectedTopicItemPager.dispatchTouchEvent(motionEvent)
                },
                {
                    binding.freeSpeakingSelectedTopicItemPager.currentItem =
                        binding.freeSpeakingSelectedTopicItemPager.currentItem + 1
                }
            )
        )
        freeSpeakingSelectedTopicItemAdapter = FreeSpeakingSelectedTopicItemAdapter { position ->
            if (binding.freeSpeakingSelectedTopicItemPager.currentItem == position) {
                binding.freeSpeakingSelectedTopicItemPager.performHapticFeedback()
                interactor.startSelectedTopicItem()
            }
        }
        binding.freeSpeakingSelectedTopicItemPager.adapter = freeSpeakingSelectedTopicItemAdapter
        binding.startTopicItemButton.background = BackgroundFactory.primaryButton(this)
        binding.startTopicItemButton.setOnClickListener {
            binding.startTopicItemButton.performHapticFeedback()
            interactor.startSelectedTopicItem()
        }
        binding.categoriesRecyclerView.itemAnimator = null
        binding.categoriesRecyclerView.layoutManager =
            GridLayoutManager(this, 2, GridLayoutManager.VERTICAL, false)
        freeSpeakingCategoryItemAdapter = FreeSpeakingCategoryItemAdapter { category ->
            binding.categoriesRecyclerView.performHapticFeedback()
            interactor.requestCategoryTopicItemsList(category)
        }
        binding.categoriesRecyclerView.adapter = freeSpeakingCategoryItemAdapter
        freeSpeakingProgramSectionAdapter = FreeSpeakingProgramSectionAdapter(
            { sectionIndex ->
                binding.programRecyclerView.performHapticFeedback()
                interactor.onSectionSelected(sectionIndex)
            },
            { _, item ->
                binding.programRecyclerView.performHapticFeedback()
                interactor.requestProgramItem(item)
            }
        )
        binding.programRecyclerView.layoutManager = LinearLayoutManager(this)
        binding.programRecyclerView.adapter = freeSpeakingProgramSectionAdapter
    }

    override fun onResume() {
        super.onResume()
        interactor.onResume()
    }

    override fun close() {
        router.close()
    }

    override fun displayLoaderState(visible: Boolean) {
        binding.loader.visibility = if (visible) View.VISIBLE else View.GONE
    }

    override fun displayCategoryItems(items: List<FreeSpeakingCategoryItem>) {
        freeSpeakingCategoryItemAdapter.submitList(items)
    }

    override fun displayCategoryTopicItemsList(category: FreeSpeakingCategoryItem) {
        router.openCategoryTopicItemsList(category)
    }

    override fun displayMyTopicItemsList() {
        router.openMyTopicItemsList()
    }

    override fun displayFeedbackModal(topicId: Int) {
        if (lifecycle.currentState.isAtLeast(Lifecycle.State.RESUMED)) {
            router.openFeedbackModal(topicId)
        }
    }

    override fun displayStartTopicItemButton(buttonTextKey: Int, available: Boolean) {
        binding.startTopicItemButtonText.setText(buttonTextKey)
        binding.startTopicItemButtonLockIcon.visibility =
            if (!available) View.VISIBLE else View.GONE
    }

    override fun displayChatPractice(chatId: Int, chatDifficulty: String) {
        router.openChatPractice(chatId, chatDifficulty)
    }

    override fun displayPaywall() {
        router.openPaywall()
    }

    override fun displayWinbackOffer() {
        router.openWinbackOffer()
    }

    override fun displaySelectedTopicItems(
        topics: List<FreeSpeakingSelectedTopicItem>,
        currentPosition: Int
    ) {
        freeSpeakingSelectedTopicItemAdapter.submitList(topics) {
            binding.freeSpeakingSelectedTopicItemPager.post {
                binding.freeSpeakingSelectedTopicItemPager.currentItem = currentPosition
            }
        }
    }

    override fun displayFreeSpeakingProgram() {
        binding.mainPager.currentItem = 0
        binding.programButton.setTextColor(getColor(R.color.interface_int02))
        binding.programButton.background = BackgroundFactory.listItemSelected(this, 16f, 1f)
        binding.topicsButton.setTextColor(getColor(R.color.interface_int03))
        binding.topicsButton.background = BackgroundFactory.listItemNormal(this, 16f, 1f)
    }

    override fun displayFreeSpeakingTopics() {
        binding.mainPager.currentItem = 1
        binding.programButton.setTextColor(getColor(R.color.interface_int03))
        binding.programButton.background = BackgroundFactory.listItemNormal(this, 16f, 1f)
        binding.topicsButton.setTextColor(getColor(R.color.interface_int02))
        binding.topicsButton.background = BackgroundFactory.listItemSelected(this, 16f, 1f)
    }

    override fun displayProgramSections(
        sections: List<FreeSpeakingProgramSection>,
        scrollingParams: ProgramSectionsScrollingParams
    ) {
        freeSpeakingProgramSectionAdapter.submitList(sections) {
            if (!scrollingParams.isScrollingNeeded) return@submitList
            val scrollToSectionIndex = scrollingParams.scrollToSectionIndex
            if (scrollToSectionIndex < 0 || scrollToSectionIndex >= sections.size) return@submitList
            binding.programRecyclerView.postDelayed({
                binding.programRecyclerView.post {
                    val overScrollMode = binding.programRecyclerView.overScrollMode
                    binding.programRecyclerView.overScrollMode = View.OVER_SCROLL_NEVER
                    binding.programRecyclerView.addOnScrollListener(
                        object : RecyclerView.OnScrollListener() {
                            override fun onScrollStateChanged(rv: RecyclerView, newState: Int) {
                                if (newState == RecyclerView.SCROLL_STATE_IDLE) {
                                    rv.removeOnScrollListener(this)
                                    rv.overScrollMode = overScrollMode
                                }
                            }
                        }
                    )
                    val smoothScroller = object : LinearSmoothScroller(this@FreeSpeakingActivity) {
                        override fun getVerticalSnapPreference(): Int = SNAP_TO_START

                        override fun calculateSpeedPerPixel(displayMetrics: DisplayMetrics): Float {
                            return 50f / displayMetrics.densityDpi
                        }

                        override fun calculateDyToMakeVisible(
                            view: View,
                            snapPreference: Int
                        ): Int {
                            val extraOffset = if (scrollingParams.scrollToItemIndex >= 0) {
                                ((binding.programRecyclerView.height / 2f) -
                                    binding.programRecyclerView.paddingTop -
                                    binding.programRecyclerView.paddingBottom) -
                                    ((scrollingParams.scrollToItemIndex + 1.5f) *
                                        UIHelper.dip2px(this@FreeSpeakingActivity, 112f))
                            } else {
                                0f
                            }
                            return super.calculateDyToMakeVisible(view, snapPreference) +
                                extraOffset.toInt()
                        }
                    }
                    smoothScroller.targetPosition = scrollingParams.scrollToSectionIndex
                    binding.programRecyclerView.layoutManager?.startSmoothScroll(smoothScroller)
                }
            }, 50L)
        }
    }

    override fun displayLockedContentHint() {
        router.openLockedContentHint()
    }
}
