package com.lolaspeak.lolaspeak.modules.grammar.fragment

import android.app.Activity
import android.content.Context
import android.content.Intent
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.util.DisplayMetrics
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.activity.result.ActivityResultLauncher
import androidx.activity.result.contract.ActivityResultContracts
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.core.view.updateLayoutParams
import androidx.core.view.updatePadding
import androidx.core.widget.doOnTextChanged
import androidx.fragment.app.Fragment
import androidx.lifecycle.Lifecycle
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.LinearSmoothScroller
import androidx.recyclerview.widget.RecyclerView
import androidx.viewpager2.widget.ViewPager2
import com.lolaspeak.lolaspeak.R
import com.lolaspeak.lolaspeak.components.ModalTextTooltip
import com.lolaspeak.lolaspeak.databinding.FragmentGrammarBinding
import com.lolaspeak.lolaspeak.databinding.GrammarLevelItemBinding
import com.lolaspeak.lolaspeak.extensions.currentView
import com.lolaspeak.lolaspeak.extensions.getFullScreenSize
import com.lolaspeak.lolaspeak.extensions.gone
import com.lolaspeak.lolaspeak.extensions.hideKeyboard
import com.lolaspeak.lolaspeak.extensions.layoutDirectionSign
import com.lolaspeak.lolaspeak.extensions.performHapticFeedback
import com.lolaspeak.lolaspeak.extensions.showKeyboard
import com.lolaspeak.lolaspeak.extensions.splitInTwoLines
import com.lolaspeak.lolaspeak.extensions.visible
import com.lolaspeak.lolaspeak.helpers.BackgroundFactory
import com.lolaspeak.lolaspeak.helpers.UIHelper
import com.lolaspeak.lolaspeak.modules.achievement.model.AchievementItem
import com.lolaspeak.lolaspeak.modules.grammar.GrammarConfigurator
import com.lolaspeak.lolaspeak.modules.grammar.adapters.GrammarLevelItemAdapter
import com.lolaspeak.lolaspeak.modules.grammar.adapters.GrammarSearchItemAdapter
import com.lolaspeak.lolaspeak.modules.grammar.adapters.GrammarTopicItemAdapter
import com.lolaspeak.lolaspeak.modules.grammar.helpers.GrammarHeaderAnimationHelper
import com.lolaspeak.lolaspeak.modules.grammar.interactor.GrammarInteractorInput
import com.lolaspeak.lolaspeak.modules.grammar.model.GrammarHeaderState
import com.lolaspeak.lolaspeak.modules.grammar.model.GrammarLevel
import com.lolaspeak.lolaspeak.modules.grammar.model.GrammarSearchItem
import com.lolaspeak.lolaspeak.modules.grammar.model.GrammarTopic
import com.lolaspeak.lolaspeak.modules.grammar.router.GrammarRouterInput
import com.lolaspeak.lolaspeak.modules.leaderboardresult.model.LeaderboardResultData
import com.lolaspeak.lolaspeak.modules.main.components.BadgesAwareComponent
import com.lolaspeak.lolaspeak.modules.paywall.model.PaywallType
import com.lolaspeak.lolaspeak.networking.model.grammar.GrammarNextPractice
import com.lolaspeak.lolaspeak.networking.model.streak.StreakProgress
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.model.GrammarExerciseSource
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.model.Source
import com.skydoves.balloon.BalloonAlign
import kotlin.math.abs
import kotlin.math.roundToInt

class GrammarFragment : Fragment(), GrammarFragmentInput, BadgesAwareComponent {

    private lateinit var interactor: GrammarInteractorInput
    private lateinit var router: GrammarRouterInput
    private lateinit var grammarLevelItemAdapter: GrammarLevelItemAdapter
    private lateinit var grammarTopicItemAdapter: GrammarTopicItemAdapter
    private lateinit var grammarSearchItemAdapter: GrammarSearchItemAdapter
    private var binding: FragmentGrammarBinding? = null
    private val mainHandler = Handler(Looper.getMainLooper())
    private var showBannerRunnable: Runnable? = null

    private val practiceResultLauncher: ActivityResultLauncher<Intent> =
        registerForActivityResult(ActivityResultContracts.StartActivityForResult()) { result ->
            if (result.resultCode != Activity.RESULT_OK || result.data == null) return@registerForActivityResult
            val nextPractice = result.data!!.getParcelableExtra(NEXT_PRACTICE_EXTRA) as? GrammarNextPractice
            if (nextPractice != null) {
                interactor.setNextPractice(nextPractice)
            }
        }

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        binding = FragmentGrammarBinding.inflate(inflater, container, false)
        return binding!!.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        GrammarConfigurator.configure(this)
        configureView()
    }

    fun configure(interactor: GrammarInteractorInput, router: GrammarRouterInput) {
        this.interactor = interactor
        this.router = router
    }

    private fun configureView() {
        val context = context ?: return
        val b = binding ?: return
        ViewCompat.setOnApplyWindowInsetsListener(b.root) { _, insets ->
            val imeVisible = insets.isVisible(WindowInsetsCompat.Type.ime())
            val imeBottom = insets.getInsets(WindowInsetsCompat.Type.ime()).bottom
            val systemBars = insets.getInsets(
                WindowInsetsCompat.Type.systemBars() or WindowInsetsCompat.Type.displayCutout()
            )
            val defaultBottomPadding = systemBars.bottom + UIHelper.dip2px(context, 60f)
            if (imeVisible) {
                b.topicsRecyclerView.updatePadding(bottom = imeBottom)
                b.searchRecyclerView.updatePadding(bottom = imeBottom)
                b.noResultText.updateLayoutParams<ViewGroup.MarginLayoutParams> {
                    bottomMargin = imeBottom
                }
            } else {
                b.topicsRecyclerView.updatePadding(bottom = defaultBottomPadding)
                b.searchRecyclerView.updatePadding(bottom = defaultBottomPadding)
                b.noResultText.updateLayoutParams<ViewGroup.MarginLayoutParams> {
                    bottomMargin = defaultBottomPadding
                }
            }
            insets
        }
        b.paywallBadge.setOnClickListener {
            it.performHapticFeedback()
            interactor.requestPaywallFromBadge()
        }
        b.giftBadge.setOnClickListener {
            it.performHapticFeedback()
            interactor.requestGiftPurchaseScreen()
        }
        b.profileButton.setOnClickListener {
            it.performHapticFeedback()
            interactor.requestProfile()
        }
        b.searchOpenButton.setOnClickListener {
            it.performHapticFeedback()
            interactor.requestSearchOpen()
        }
        b.searchTextInput.background = BackgroundFactory.textInput(context, 16f, 1f)
        b.searchCancelButton.setOnClickListener {
            it.performHapticFeedback()
            interactor.requestSearchClose()
        }
        b.currentGrammarLevelContainer.setOnClickListener {
            it.performHapticFeedback()
            interactor.requestHeaderState(GrammarHeaderState.EXPANDED)
        }
        b.chevronIconExpand.setOnClickListener {
            it.performHapticFeedback()
            interactor.requestHeaderState(GrammarHeaderState.EXPANDED)
        }
        b.chevronIconCollapse.setOnClickListener {
            it.performHapticFeedback()
            interactor.requestHeaderState(GrammarHeaderState.COLLAPSED)
        }
        val levelPagerRecycler = b.grammarLevelPager.getChildAt(0) as RecyclerView
        val levelPagerLayoutManager = levelPagerRecycler.layoutManager as? LinearLayoutManager
        levelPagerRecycler.overScrollMode = View.OVER_SCROLL_NEVER
        levelPagerRecycler.clipToPadding = false
        levelPagerRecycler.clipChildren = false
        levelPagerRecycler.onFlingListener = null
        val sidePadding = (context.getFullScreenSize().width - UIHelper.dip2px(context, 96f)) / 2
        levelPagerRecycler.setPadding(sidePadding, 0, sidePadding, 0)
        val smoothScroller = object : LinearSmoothScroller(context) {
            override fun calculateSpeedPerPixel(displayMetrics: DisplayMetrics): Float {
                return 75f / displayMetrics.densityDpi
            }
        }
        grammarLevelItemAdapter = GrammarLevelItemAdapter { index ->
            if (b.grammarLevelPager.currentItem != index) {
                levelPagerRecycler.addOnScrollListener(object : RecyclerView.OnScrollListener() {
                    override fun onScrollStateChanged(rv: RecyclerView, newState: Int) {
                        if (newState == RecyclerView.SCROLL_STATE_IDLE) {
                            rv.removeOnScrollListener(this)
                            rv.performHapticFeedback()
                            interactor.requestLevel(index)
                        }
                    }
                })
                smoothScroller.targetPosition = index
                levelPagerLayoutManager?.startSmoothScroll(smoothScroller)
            }
        }
        b.grammarLevelPager.isUserInputEnabled = true
        b.grammarLevelPager.adapter = grammarLevelItemAdapter
        val minScale = 0.67f
        val pageOffset = UIHelper.dip2px(context, ((1 - minScale) * 96f) / 2f)
        val translationFactor =
            ((context.getFullScreenSize().width / 2f) - UIHelper.dip2px(context, 144.48001f)) / 2f
        b.grammarLevelPager.setPageTransformer { page, position ->
            val clamped = position.coerceIn(-1f, 1f)
            val scale = (1f - abs(clamped)) + (minScale * abs(clamped))
            page.scaleX = scale
            page.scaleY = scale
            val translation = (clamped * pageOffset - (2 * position) * pageOffset) + (position * translationFactor)
            page.translationX = translation * resources.layoutDirectionSign
            GrammarLevelItemBinding.bind(page).selectedLevelBg.alpha = 1f - abs(clamped)
        }
        b.grammarLevelPager.registerOnPageChangeCallback(object : ViewPager2.OnPageChangeCallback() {
            override fun onPageScrollStateChanged(state: Int) {
                super.onPageScrollStateChanged(state)
                if (state == ViewPager2.SCROLL_STATE_IDLE) {
                    b.grammarLevelPager.performHapticFeedback()
                    interactor.requestLevel(b.grammarLevelPager.currentItem)
                }
            }
        })
        b.currentTopicBanner.root.background = BackgroundFactory.cardViewGreen(context)
        b.topicsRecyclerView.layoutManager = object : LinearLayoutManager(context) {
            override fun onScrollStateChanged(state: Int) {
                super.onScrollStateChanged(state)
                if (state == RecyclerView.SCROLL_STATE_DRAGGING) {
                    interactor.collapseExpandedHeader()
                }
            }
        }
        b.topicsRecyclerView.addOnScrollListener(object : RecyclerView.OnScrollListener() {
            override fun onScrolled(recyclerView: RecyclerView, dx: Int, dy: Int) {
                super.onScrolled(recyclerView, dx, dy)
                checkExpandedTopicVisibility()
            }
        })
        grammarTopicItemAdapter = GrammarTopicItemAdapter(
            { index ->
                b.topicsRecyclerView.performHapticFeedback()
                interactor.onTopicClicked(index)
            },
            { topic, exercise ->
                b.topicsRecyclerView.performHapticFeedback()
                interactor.onExerciseClicked(topic, exercise, GrammarExerciseSource.TAB)
            }
        )
        b.topicsRecyclerView.adapter = grammarTopicItemAdapter
        b.searchRecyclerView.layoutManager = LinearLayoutManager(context)
        grammarSearchItemAdapter = GrammarSearchItemAdapter { item ->
            b.searchRecyclerView.performHapticFeedback()
            interactor.onSearchTopicClicked(item)
        }
        b.searchRecyclerView.adapter = grammarSearchItemAdapter
    }

    override fun onResume() {
        super.onResume()
        interactor.onResume()
    }

    override fun onPause() {
        super.onPause()
        interactor.onPause()
    }

    override fun displayLoaderState(visible: Boolean) {
        binding?.loader?.visibility = if (visible) View.VISIBLE else View.GONE
        binding?.loaderProgress?.isIndeterminate = visible
    }

    override fun displayStreakDayCompleted(streakProgress: StreakProgress) {
        router.openStreakDayCompleted(streakProgress)
    }

    override fun displayAchievement(achievementItem: AchievementItem) {
        router.openAchievement(achievementItem)
    }

    override fun displayLeaderboardResult(leaderboardResult: LeaderboardResultData) {
        router.openLeaderboardResult(leaderboardResult)
    }

    override fun displayProfile() {
        router.openProfile()
    }

    override fun displayPaywall(source: Source) {
        binding?.searchTextInput?.hideKeyboard()
        router.openPaywall(source)
    }

    override fun displayGrammarLevels(levels: List<GrammarLevel>, currentLevelIndex: Int) {
        val b = binding ?: return
        b.grammarLevelPager.offscreenPageLimit = levels.size
        grammarLevelItemAdapter.submitList(levels) {
            if (currentLevelIndex == b.grammarLevelPager.currentItem) {
                interactor.requestLevel(currentLevelIndex)
            } else {
                b.grammarLevelPager.currentItem = currentLevelIndex
            }
        }
    }

    override fun displayLevelData(level: GrammarLevel) {
        val b = binding ?: return
        b.currentGrammarLevelTextView.text = level.name
        b.currentGrammarLevelProgressBar.progress = (level.progress * 10000).roundToInt()
    }

    override fun displayLevelTopics(
        topics: List<GrammarTopic>,
        expandedTopicIndex: Int,
        currentExerciseIndex: Int
    ) {
        val b = binding ?: return
        grammarTopicItemAdapter.submitList(topics) {
            if (expandedTopicIndex < 0 || expandedTopicIndex >= topics.size) return@submitList
            b.topicsRecyclerView.postDelayed({
                b.topicsRecyclerView.post {
                    val ctx = context
                    if (ctx != null) {
                        val overScrollMode = b.topicsRecyclerView.overScrollMode
                        b.topicsRecyclerView.overScrollMode = View.OVER_SCROLL_NEVER
                        b.topicsRecyclerView.addOnScrollListener(object : RecyclerView.OnScrollListener() {
                            override fun onScrollStateChanged(rv: RecyclerView, newState: Int) {
                                if (newState == RecyclerView.SCROLL_STATE_IDLE) {
                                    rv.removeOnScrollListener(this)
                                    rv.overScrollMode = overScrollMode
                                }
                            }
                        })
                        val smoothScroller = object : LinearSmoothScroller(ctx) {
                            override fun getVerticalSnapPreference(): Int = SNAP_TO_START

                            override fun calculateSpeedPerPixel(displayMetrics: DisplayMetrics): Float {
                                return 50f / displayMetrics.densityDpi
                            }

                            override fun calculateDyToMakeVisible(view: View, snapPreference: Int): Int {
                                return super.calculateDyToMakeVisible(view, snapPreference) +
                                    calculateOffsetForExerciseIndex(
                                        b.topicsRecyclerView.height,
                                        currentExerciseIndex
                                    )
                            }
                        }
                        smoothScroller.targetPosition = expandedTopicIndex
                        b.topicsRecyclerView.layoutManager?.startSmoothScroll(smoothScroller)
                    }
                }
            }, 50L)
        }
    }

    private fun calculateOffsetForExerciseIndex(recyclerViewHeight: Int, exerciseIndex: Int): Int {
        val context = context ?: return 0
        val spacing = UIHelper.dip2px(context, 20f).toFloat()
        val itemSpacing = UIHelper.dip2px(context, 96f).toFloat()
        var itemWidth = UIHelper.dip2px(context, 204f).toFloat()
        val screenItemWidth = (context.getFullScreenSize().width - itemSpacing) / 2f
        if (screenItemWidth > itemWidth) {
            itemWidth = screenItemWidth
        }
        var offset = 0f
        if (exerciseIndex >= 0) {
            var spacingToSubtract = itemSpacing
            offset = ((recyclerViewHeight / 2) - spacing - itemSpacing -
                ((exerciseIndex / 2) * (screenItemWidth + itemSpacing)) - (itemWidth / 2f))
            if (exerciseIndex % 2 == 0) {
                spacingToSubtract = 0f
            }
            offset -= spacingToSubtract
        }
        return offset.toInt()
    }

    override fun displayHeaderState(oldState: GrammarHeaderState, newState: GrammarHeaderState) {
        when (oldState) {
            GrammarHeaderState.COLLAPSED -> {
                if (newState == GrammarHeaderState.EXPANDED) {
                    GrammarHeaderAnimationHelper.INSTANCE.animateHeaderCollapsedToExpanded(binding)
                } else if (newState == GrammarHeaderState.SEARCH) {
                    GrammarHeaderAnimationHelper.INSTANCE.animateHeaderCollapsedToSearch(binding)
                }
            }
            GrammarHeaderState.EXPANDED -> {
                if (newState == GrammarHeaderState.COLLAPSED) {
                    GrammarHeaderAnimationHelper.INSTANCE.animateHeaderExpandedToCollapsed(binding)
                } else if (newState == GrammarHeaderState.SEARCH) {
                    GrammarHeaderAnimationHelper.INSTANCE.animateHeaderExpandedToSearch(binding)
                }
            }
            GrammarHeaderState.SEARCH -> {
                GrammarHeaderAnimationHelper.INSTANCE.animateHeaderSearchToCollapsed(binding)
            }
        }
    }

    override fun displaySearchOpen() {
        val b = binding ?: return
        interactor.onExpandedTopicVisibilityChanged(false)
        b.topicsRecyclerView.visibility = View.GONE
        b.searchRecyclerView.visibility = View.VISIBLE
        b.searchTextInput.showKeyboard()
        b.searchTextInput.doOnTextChanged { text, _, _, _ ->
            interactor.searchTextChanged((text ?: "").toString())
        }
    }

    override fun displaySearchClose() {
        val b = binding ?: return
        b.topicsRecyclerView.visibility = View.VISIBLE
        b.searchRecyclerView.visibility = View.GONE
        b.searchTextInput.hideKeyboard()
        b.searchTextInput.doOnTextChanged { _, _, _, _ -> }
        b.searchTextInput.text.clear()
        grammarSearchItemAdapter.submitList(null)
        checkExpandedTopicVisibility()
    }

    override fun displaySearchResult(searchItems: List<GrammarSearchItem>) {
        if (binding != null) {
            grammarSearchItemAdapter.submitList(searchItems)
        }
    }

    override fun displayNoResultState(visible: Boolean) {
        binding?.searchTextInput?.isSelected = visible
        binding?.noResultText?.visibility = if (visible) View.VISIBLE else View.GONE
    }

    override fun displayGrammarTheory(id: Int, programId: Int, exerciseSource: GrammarExerciseSource) {
        router.openGrammarTheory(practiceResultLauncher, id, programId, exerciseSource)
    }

    override fun displayGrammarTopic(id: Int, programId: Int) {
        router.openGrammarTopic(practiceResultLauncher, id, programId)
    }

    override fun displayGrammarSpeaking(id: Int, programId: Int) {
        router.openGrammarSpeaking(practiceResultLauncher, id, programId)
    }

    override fun displayFeedbackModal() {
        if (lifecycle.currentState.isAtLeast(Lifecycle.State.RESUMED)) {
            router.openFeedbackModal()
        }
    }

    override fun displayFirstLoadTooltip() {
        val b = binding ?: return
        if (context == null || !lifecycle.currentState.isAtLeast(Lifecycle.State.RESUMED)) return
        val context = requireContext()
        val currentView = b.grammarLevelPager.currentView ?: return
        val tooltipText = context.getString(R.string.screen_grammar_difficulty_tooltip).splitInTwoLines
        ModalTextTooltip(
            context,
            this,
            currentView,
            BalloonAlign.BOTTOM,
            -2,
            ModalTextTooltip.HighlightShape.OVAL,
            ModalTextTooltip.AnchorActionType.TOUCH,
            tooltipText
        ).show()
    }

    private fun checkExpandedTopicVisibility() {
        val b = binding ?: return
        val layoutManager = b.topicsRecyclerView.layoutManager as? LinearLayoutManager ?: return
        val itemCount = grammarTopicItemAdapter.itemCount
        var expandedIndex = -1
        var i = 0
        while (i < itemCount) {
            val topic = grammarTopicItemAdapter.currentList.getOrNull(i)
            if (topic != null && topic.isExpanded) {
                expandedIndex = i
                break
            }
            i++
        }
        if (expandedIndex >= 0) {
            val topicView = layoutManager.findViewByPosition(expandedIndex)
            if (topicView != null) {
                val context = context ?: return
                val topThreshold = UIHelper.dip2px(context, 40f)
                val bottomThreshold = UIHelper.dip2px(context, 100f)
                val partiallyHidden = topicView.top < -topThreshold
                val visible = if (topicView.bottom < bottomThreshold) {
                    false
                } else {
                    partiallyHidden
                }
                interactor.onExpandedTopicVisibilityChanged(visible)
            } else {
                interactor.onExpandedTopicVisibilityChanged(false)
            }
        } else {
            interactor.onExpandedTopicVisibilityChanged(false)
        }
    }

    override fun displayCurrentTopicBannerVisibility(visible: Boolean) {
        if (visible) {
            if (showBannerRunnable == null) {
                val runnable = Runnable {
                    binding?.currentTopicBanner?.root?.visible()
                    showBannerRunnable = null
                }
                showBannerRunnable = runnable
                mainHandler.postDelayed(runnable, 300L)
            }
        } else {
            val runnable = showBannerRunnable
            if (runnable != null) {
                mainHandler.removeCallbacks(runnable)
                showBannerRunnable = null
            }
            binding?.currentTopicBanner?.root?.gone()
        }
    }

    override fun displayCurrentTopicBannerData(topic: GrammarTopic) {
        val b = binding ?: return
        b.currentTopicBanner.currentTopicDescription.text = topic.name
        if (topic.available) {
            b.currentTopicBanner.lockIcon.visibility = View.GONE
            b.currentTopicBanner.topicProgress.visibility = View.VISIBLE
            b.currentTopicBanner.topicTick.visibility = View.VISIBLE
            b.currentTopicBanner.topicProgress.setDashCount(topic.total)
            b.currentTopicBanner.topicProgress.setProgress(topic.completed)
            b.currentTopicBanner.topicTick.setImageResource(
                if (topic.completed >= topic.total) {
                    R.drawable.grammar_tick_yellow
                } else {
                    R.drawable.grammar_tick_grey
                }
            )
        } else {
            b.currentTopicBanner.lockIcon.visibility = View.VISIBLE
            b.currentTopicBanner.topicProgress.visibility = View.GONE
            b.currentTopicBanner.topicTick.visibility = View.GONE
        }
    }

    override fun displayGiftPurchaseScreen() {
        router.openGiftPurchaseScreen()
    }

    override fun showPaywallBadge(
        currentPaywallType: PaywallType,
        trialAvailable: Boolean,
        expirationMillis: Long,
        discount: Int
    ) {
        val b = binding ?: return
        b.paywallBadge.visibility = View.VISIBLE
        b.paywallBadge.setData(currentPaywallType, trialAvailable, expirationMillis, discount)
    }

    override fun updatePaywallBadgeTimer(hours: String, minutes: String, seconds: String, warning: Boolean) {
        binding?.paywallBadge?.updateTimer(hours, minutes, seconds, warning)
    }

    override fun hidePaywallBadge() {
        val b = binding ?: return
        b.paywallBadge.visibility = View.GONE
        b.paywallBadge.setData(PaywallType.NONE)
    }

    override fun showGiftBadge(image: String, text: String) {
        val b = binding ?: return
        b.giftBadge.visibility = View.VISIBLE
        b.giftBadge.setData(image, text)
    }

    override fun hideGiftBadge() {
        binding?.giftBadge?.visibility = View.GONE
    }

    companion object {
        const val NEXT_PRACTICE_EXTRA = "NEXT_PRACTICE_EXTRA"
    }
}
