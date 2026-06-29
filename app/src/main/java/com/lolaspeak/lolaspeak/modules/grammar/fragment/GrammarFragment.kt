package com.lolaspeak.lolaspeak.modules.grammar.fragment

import android.content.Context
import android.content.Intent
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.os.Parcelable
import android.text.Editable
import android.text.TextWatcher
import android.util.DisplayMetrics
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.EditText
import android.widget.TextView
import androidx.activity.result.ActivityResult
import androidx.activity.result.ActivityResultCallback
import androidx.activity.result.ActivityResultLauncher
import androidx.activity.result.contract.ActivityResultContracts
import androidx.constraintlayout.widget.ConstraintLayout
import androidx.core.graphics.Insets
import androidx.core.view.OnApplyWindowInsetsListener
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.fragment.app.Fragment
import androidx.lifecycle.Lifecycle
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.LinearSmoothScroller
import androidx.recyclerview.widget.RecyclerView
import androidx.viewpager2.widget.ViewPager2
import com.facebook.appevents.internal.ViewHierarchyConstants
import com.google.android.material.progressindicator.CircularProgressIndicator
import com.google.firebase.analytics.FirebaseAnalytics
import com.lolaspeak.lolaspeak.R
import com.lolaspeak.lolaspeak.components.EdgeToEdgeConstraintLayout
import com.lolaspeak.lolaspeak.components.ModalTextTooltip
import com.lolaspeak.lolaspeak.databinding.FragmentGrammarBinding
import com.lolaspeak.lolaspeak.databinding.GrammarLevelItemBinding
import com.lolaspeak.lolaspeak.extensions.ContextExtKt
import com.lolaspeak.lolaspeak.extensions.ResourcesExtKt
import com.lolaspeak.lolaspeak.extensions.StringExtKt
import com.lolaspeak.lolaspeak.extensions.ViewExtKt
import com.lolaspeak.lolaspeak.extensions.ViewPager2ExtKt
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
import com.lolaspeak.lolaspeak.modules.main.components.PaywallBadge
import com.lolaspeak.lolaspeak.modules.paywall.model.PaywallType
import com.lolaspeak.lolaspeak.networking.model.grammar.GrammarExercise
import com.lolaspeak.lolaspeak.networking.model.grammar.GrammarNextPractice
import com.lolaspeak.lolaspeak.networking.model.streak.StreakProgress
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.model.GrammarExerciseSource
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.model.Source
import com.skydoves.balloon.BalloonAlign
import java.util.List
import kotlin.NoWhenBranchMatchedException
import kotlin.Unit
import kotlin.collections.CollectionsKt
import kotlin.jvm.functions.Function0
import kotlin.jvm.functions.Function1
import kotlin.jvm.functions.Function2
import kotlin.math.MathKt
import kotlin.ranges.RangesKt
class GrammarFragment : Fragment implements GrammarFragmentInput, BadgesAwareComponent {
    private var k: ,
    private var binding: FragmentGrammarBinding
    private var grammarLevelItemAdapter: GrammarLevelItemAdapter
    private var grammarSearchItemAdapter: GrammarSearchItemAdapter
    private var grammarTopicItemAdapter: GrammarTopicItemAdapter
    private var interactor: GrammarInteractorInput
    private val mainHandler: Handler
    private val practiceResultLauncher: ActivityResultLauncher<Intent>
    private var router: GrammarRouterInput
    private var showBannerRunnable: Runnable
    fun configureView(): Unit {
        val FragmentGrammarBinding fragmentGrammarBinding
        val context: Context = getContext()
        if (context == null || (fragmentGrammarBinding = binding) == null) {
        return
        ViewCompat.setOnApplyWindowInsetsListener(fragmentGrammarBinding.getRoot(), OnApplyWindowInsetsListener() {             override // androidx.core.view.OnApplyWindowInsetsListener
        WindowInsetsCompat onApplyWindowInsets(View view, WindowInsetsCompat windowInsetsCompat) {
        WindowInsetsCompat configureView$lambda$0$0
        configureView$lambda$0$0 = GrammarFragment.configureView$lambda$0$0(context, fragmentGrammarBinding, view, windowInsetsCompat)
        return configureView$lambda$0$0
        })
        fragmentGrammarBinding.paywallBadge.setOnClickListener(View.OnClickListener() {             override // android.view.View.OnClickListener
        void onClick(View view) {
        GrammarFragment.configureView$lambda$0$1(GrammarFragment.this, view)
        })
        fragmentGrammarBinding.giftBadge.setOnClickListener(View.OnClickListener() {             override // android.view.View.OnClickListener
        void onClick(View view) {
        GrammarFragment.configureView$lambda$0$2(GrammarFragment.this, view)
        })
        fragmentGrammarBinding.profileButton.setOnClickListener(View.OnClickListener() {             override // android.view.View.OnClickListener
        void onClick(View view) {
        GrammarFragment.configureView$lambda$0$3(GrammarFragment.this, view)
        })
        fragmentGrammarBinding.searchOpenButton.setOnClickListener(View.OnClickListener() {             override // android.view.View.OnClickListener
        void onClick(View view) {
        GrammarFragment.configureView$lambda$0$4(GrammarFragment.this, view)
        })
        fragmentGrammarBinding.searchTextInput.setBackground(BackgroundFactory.INSTANCE.textInput(context, 16.0f, 1.0f))
        fragmentGrammarBinding.searchCancelButton.setOnClickListener(View.OnClickListener() {             override // android.view.View.OnClickListener
        void onClick(View view) {
        GrammarFragment.configureView$lambda$0$5(GrammarFragment.this, view)
        })
        fragmentGrammarBinding.currentGrammarLevelContainer.setOnClickListener(View.OnClickListener() {             override // android.view.View.OnClickListener
        void onClick(View view) {
        GrammarFragment.configureView$lambda$0$6(GrammarFragment.this, view)
        })
        fragmentGrammarBinding.chevronIconExpand.setOnClickListener(View.OnClickListener() {             override // android.view.View.OnClickListener
        void onClick(View view) {
        GrammarFragment.configureView$lambda$0$7(GrammarFragment.this, view)
        })
        fragmentGrammarBinding.chevronIconCollapse.setOnClickListener(View.OnClickListener() {             override // android.view.View.OnClickListener
        void onClick(View view) {
        GrammarFragment.configureView$lambda$0$8(GrammarFragment.this, view)
        })
        val childAt: View = fragmentGrammarBinding.grammarLevelPager.getChildAt(0)
        Intrinsics.checkNotNull(childAt, "null cannot be cast to non-null type androidx.recyclerview.widget.RecyclerView")
        val recyclerView: RecyclerView = (RecyclerView) childAt
        val layoutManager: LayoutManager = recyclerView.getLayoutManager()
        val grammarSearchItemAdapter: GrammarSearchItemAdapter = null
        val linearLayoutManager: LinearLayoutManager = layoutManager instanceof LinearLayoutManager ? (LinearLayoutManager) layoutManager : null
        recyclerView.setOverScrollMode(2)
        recyclerView.setClipToPadding(false)
        recyclerView.setClipChildren(false)
        recyclerView.setOnFlingListener(null)
        val width: Int = (ContextExtKt.getFullScreenSize(context).getWidth() - UIHelper.dip2px(context, 96.0f)) / 2
        recyclerView.setPadding(width, 0, width, 0)
        val r5: LinearSmoothScroller = LinearSmoothScroller(context) {             override // androidx.recyclerview.widget.LinearSmoothScroller
        protected float calculateSpeedPerPixel(DisplayMetrics displayMetrics) {
        return 75.0f / displayMetrics.densityDpi
        }
        grammarLevelItemAdapter = GrammarLevelItemAdapter(Function1() {             override // kotlin.jvm.functions.Function1
        Object invoke(Object obj) {
        Unit configureView$lambda$0$9
        configureView$lambda$0$9 = GrammarFragment.configureView$lambda$0$9(FragmentGrammarBinding.this, recyclerView, r5, linearLayoutManager, this, ((Integer) obj).intValue())
        return configureView$lambda$0$9
        })
        fragmentGrammarBinding.grammarLevelPager.setUserInputEnabled(true)
        val viewPager2: ViewPager2 = fragmentGrammarBinding.grammarLevelPager
        val grammarLevelItemAdapter: GrammarLevelItemAdapter = grammarLevelItemAdapter
        if (grammarLevelItemAdapter == null) {
        Intrinsics.throwUninitializedPropertyAccessException("grammarLevelItemAdapter")
        grammarLevelItemAdapter = null
        viewPager2.setAdapter(grammarLevelItemAdapter)
        val f: Float = 0.67f
        val dip2px: Int = UIHelper.dip2px(context, ((1 - 0.67f) * 96.0f) / 2.0f)
        val width2: Float = ((ContextExtKt.getFullScreenSize(context).getWidth() / 2.0f) - UIHelper.dip2px(context, 144.48001f)) / 2.0f
        fragmentGrammarBinding.grammarLevelPager.setPageTransformer(ViewPager2.PageTransformer() {             override // androidx.viewpager2.widget.ViewPager2.PageTransformer
        void transformPage(View view, float f2) {
        GrammarFragment.configureView$lambda$0$10(f, dip2px, width2, this, view, f2)
        })
        fragmentGrammarBinding.grammarLevelPager.registerOnPageChangeCallback(ViewPager2.OnPageChangeCallback() {             override // androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback
        void onPageScrollStateChanged(int state) {
        GrammarInteractorInput grammarInteractorInput
        super.onPageScrollStateChanged(state)
        if (state == 0) {
        val grammarLevelPager: ViewPager2 = FragmentGrammarBinding.grammarLevelPager
        Intrinsics.checkNotNullExpressionValue(grammarLevelPager, "grammarLevelPager")
        ViewExtKt.performHapticFeedback(grammarLevelPager)
        grammarInteractorInput = interactor
        if (grammarInteractorInput == null) {
        Intrinsics.throwUninitializedPropertyAccessException("interactor")
        grammarInteractorInput = null
        grammarInteractorInput.requestLevel(FragmentGrammarBinding.grammarLevelPager.getCurrentItem())
        })
        fragmentGrammarBinding.currentTopicBanner.getRoot().setBackground(BackgroundFactory.cardViewGreen$default(BackgroundFactory.INSTANCE, context, 0.0f, 0.0f, 6, null))
        fragmentGrammarBinding.topicsRecyclerView.setLayoutManager(LinearLayoutManager(context) {             override // androidx.recyclerview.widget.RecyclerView.LayoutManager
        void onScrollStateChanged(int state) {
        GrammarInteractorInput grammarInteractorInput
        super.onScrollStateChanged(state)
        if (state == 1) {
        grammarInteractorInput = interactor
        if (grammarInteractorInput == null) {
        Intrinsics.throwUninitializedPropertyAccessException("interactor")
        grammarInteractorInput = null
        grammarInteractorInput.collapseExpandedHeader()
        })
        fragmentGrammarBinding.topicsRecyclerView.addOnScrollListener(RecyclerView.OnScrollListener() {             override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
        void onScrolled(RecyclerView recyclerView2, int dx, int dy) {
        super.onScrolled(recyclerView2, dx, dy)
        GrammarFragment.checkExpandedTopicVisibility()
        })
        grammarTopicItemAdapter = GrammarTopicItemAdapter(Function1() {             override // kotlin.jvm.functions.Function1
        Object invoke(Object obj) {
        Unit configureView$lambda$0$11
        configureView$lambda$0$11 = GrammarFragment.configureView$lambda$0$11(FragmentGrammarBinding.this, this, ((Integer) obj).intValue())
        return configureView$lambda$0$11
        }, Function2() {             override // kotlin.jvm.functions.Function2
        Object invoke(Object obj, Object obj2) {
        Unit configureView$lambda$0$12
        configureView$lambda$0$12 = GrammarFragment.configureView$lambda$0$12(FragmentGrammarBinding.this, this, (GrammarTopic) obj, (GrammarExercise) obj2)
        return configureView$lambda$0$12
        })
        val recyclerView2: RecyclerView = fragmentGrammarBinding.topicsRecyclerView
        val grammarTopicItemAdapter: GrammarTopicItemAdapter = grammarTopicItemAdapter
        if (grammarTopicItemAdapter == null) {
        Intrinsics.throwUninitializedPropertyAccessException("grammarTopicItemAdapter")
        grammarTopicItemAdapter = null
        recyclerView2.setAdapter(grammarTopicItemAdapter)
        fragmentGrammarBinding.searchRecyclerView.setLayoutManager(LinearLayoutManager(context))
        grammarSearchItemAdapter = GrammarSearchItemAdapter(Function1() {             override // kotlin.jvm.functions.Function1
        Object invoke(Object obj) {
        Unit configureView$lambda$0$13
        configureView$lambda$0$13 = GrammarFragment.configureView$lambda$0$13(FragmentGrammarBinding.this, this, (GrammarSearchItem) obj)
        return configureView$lambda$0$13
        })
        val recyclerView3: RecyclerView = fragmentGrammarBinding.searchRecyclerView
        val grammarSearchItemAdapter2: GrammarSearchItemAdapter = grammarSearchItemAdapter
        if (grammarSearchItemAdapter2 == null) {
        Intrinsics.throwUninitializedPropertyAccessException("grammarSearchItemAdapter")
        } else {
        grammarSearchItemAdapter = grammarSearchItemAdapter2
        recyclerView3.setAdapter(grammarSearchItemAdapter)
    }
    fun calculateOffsetForExerciseIndex(recyclerViewHeight: Int, exerciseIndex: Int): Int {
        val context: Context = getContext()
        if (context == null) {
        return 0
        val dip2px: Float = UIHelper.dip2px(context, 20.0f)
        val dip2px2: Float = UIHelper.dip2px(context, 96.0f)
        val dip2px3: Float = UIHelper.dip2px(context, 204.0f)
        val width: Float = (ContextExtKt.getFullScreenSize(context).getWidth() - dip2px2) / 2.0f
        if (width > dip2px3) {
        dip2px3 = width
        val f: Float = 0.0f
        if (exerciseIndex >= 0) {
        val f2: Float = ((((recyclerViewHeight / 2) - dip2px) - dip2px2) - ((exerciseIndex / 2) * (width + dip2px2))) - (dip2px3 / 2.0f)
        if (exerciseIndex % 2 == 0) {
        dip2px2 = 0.0f
        f = f2 - dip2px2
        return (int) f
    }
    fun displayHeaderState(oldState: GrammarHeaderState, newState: GrammarHeaderState): Unit {
        val i: Int = WhenMappings.$EnumSwitchMapping$0[oldState.ordinal()]
        if (i == 1) {
        if (newState == GrammarHeaderState.EXPANDED) {
        GrammarHeaderAnimationHelper.INSTANCE.animateHeaderCollapsedToExpanded(binding)
        return
        } else {
        if (newState == GrammarHeaderState.SEARCH) {
        GrammarHeaderAnimationHelper.INSTANCE.animateHeaderCollapsedToSearch(binding)
        return
        return
        if (i != 2) {
        if (i != 3) {
        throw NoWhenBranchMatchedException()
        GrammarHeaderAnimationHelper.INSTANCE.animateHeaderSearchToCollapsed(binding)
        } else if (newState == GrammarHeaderState.COLLAPSED) {
        GrammarHeaderAnimationHelper.INSTANCE.animateHeaderExpandedToCollapsed(binding)
        } else if (newState == GrammarHeaderState.SEARCH) {
        GrammarHeaderAnimationHelper.INSTANCE.animateHeaderExpandedToSearch(binding)
    }
    fun displaySearchOpen(): Unit {
        val fragmentGrammarBinding: FragmentGrammarBinding = binding
        if (fragmentGrammarBinding != null) {
        val grammarInteractorInput: GrammarInteractorInput = interactor
        if (grammarInteractorInput == null) {
        Intrinsics.throwUninitializedPropertyAccessException("interactor")
        grammarInteractorInput = null
        grammarInteractorInput.onExpandedTopicVisibilityChanged(false)
        val topicsRecyclerView: RecyclerView = fragmentGrammarBinding.topicsRecyclerView
        Intrinsics.checkNotNullExpressionValue(topicsRecyclerView, "topicsRecyclerView")
        topicsRecyclerView.setVisibility(8)
        val searchRecyclerView: RecyclerView = fragmentGrammarBinding.searchRecyclerView
        Intrinsics.checkNotNullExpressionValue(searchRecyclerView, "searchRecyclerView")
        searchRecyclerView.setVisibility(0)
        val searchTextInput: EditText = fragmentGrammarBinding.searchTextInput
        Intrinsics.checkNotNullExpressionValue(searchTextInput, "searchTextInput")
        ViewExtKt.showKeyboard(searchTextInput)
        val searchTextInput2: EditText = fragmentGrammarBinding.searchTextInput
        Intrinsics.checkNotNullExpressionValue(searchTextInput2, "searchTextInput")
        searchTextInput2.addTextChangedListener(TextWatcher() {                 override // android.text.TextWatcher
        void afterTextChanged(Editable s) {
        override // android.text.TextWatcher
        void beforeTextChanged(CharSequence text, int start, int count, int after) {
        override // android.text.TextWatcher
        void onTextChanged(CharSequence text, int start, int before, int count) {
        GrammarInteractorInput grammarInteractorInput2
        grammarInteractorInput2 = GrammarFragment.interactor
        if (grammarInteractorInput2 == null) {
        Intrinsics.throwUninitializedPropertyAccessException("interactor")
        grammarInteractorInput2 = null
        if (text == null) {
        grammarInteractorInput2.searchTextChanged(text.toString())
        })
    }
    fun displaySearchClose(): Unit {
        val fragmentGrammarBinding: FragmentGrammarBinding = binding
        if (fragmentGrammarBinding != null) {
        val topicsRecyclerView: RecyclerView = fragmentGrammarBinding.topicsRecyclerView
        Intrinsics.checkNotNullExpressionValue(topicsRecyclerView, "topicsRecyclerView")
        topicsRecyclerView.setVisibility(0)
        val searchRecyclerView: RecyclerView = fragmentGrammarBinding.searchRecyclerView
        Intrinsics.checkNotNullExpressionValue(searchRecyclerView, "searchRecyclerView")
        searchRecyclerView.setVisibility(8)
        val searchTextInput: EditText = fragmentGrammarBinding.searchTextInput
        Intrinsics.checkNotNullExpressionValue(searchTextInput, "searchTextInput")
        ViewExtKt.hideKeyboard(searchTextInput)
        val searchTextInput2: EditText = fragmentGrammarBinding.searchTextInput
        Intrinsics.checkNotNullExpressionValue(searchTextInput2, "searchTextInput")
        searchTextInput2.addTextChangedListener(TextWatcher() {                 override // android.text.TextWatcher
        void afterTextChanged(Editable s) {
        override // android.text.TextWatcher
        void beforeTextChanged(CharSequence text, int start, int count, int after) {
        override // android.text.TextWatcher
        void onTextChanged(CharSequence text, int start, int before, int count) {
        })
        fragmentGrammarBinding.searchTextInput.getText().clear()
        val grammarSearchItemAdapter: GrammarSearchItemAdapter = grammarSearchItemAdapter
        if (grammarSearchItemAdapter == null) {
        Intrinsics.throwUninitializedPropertyAccessException("grammarSearchItemAdapter")
        grammarSearchItemAdapter = null
        grammarSearchItemAdapter.submitList(null)
        checkExpandedTopicVisibility()
    }
    fun displaySearchResult(searchItems: List<GrammarSearchItem>): Unit {
        if (binding != null) {
        val grammarSearchItemAdapter: GrammarSearchItemAdapter = grammarSearchItemAdapter
        if (grammarSearchItemAdapter == null) {
        Intrinsics.throwUninitializedPropertyAccessException("grammarSearchItemAdapter")
        grammarSearchItemAdapter = null
        grammarSearchItemAdapter.submitList(searchItems)
    }
    fun displayNoResultState(visible: Boolean): Unit {
        TextView textView
        EditText editText
        val fragmentGrammarBinding: FragmentGrammarBinding = binding
        if (fragmentGrammarBinding != null && (editText = fragmentGrammarBinding.searchTextInput) != null) {
        editText.setSelected(visible)
        val fragmentGrammarBinding2: FragmentGrammarBinding = binding
        if (fragmentGrammarBinding2 == null || (textView = fragmentGrammarBinding2.noResultText) == null) {
        return
        textView.setVisibility(visible ? 0 : 8)
    }
    fun displayGrammarTheory(id: Int, programId: Int, exerciseSource: GrammarExerciseSource): Unit {
        val grammarRouterInput: GrammarRouterInput = router
        if (grammarRouterInput == null) {
        Intrinsics.throwUninitializedPropertyAccessException("router")
        grammarRouterInput = null
        grammarRouterInput.openGrammarTheory(practiceResultLauncher, id, programId, exerciseSource)
    }
    fun displayGrammarTopic(id: Int, programId: Int): Unit {
        val grammarRouterInput: GrammarRouterInput = router
        if (grammarRouterInput == null) {
        Intrinsics.throwUninitializedPropertyAccessException("router")
        grammarRouterInput = null
        grammarRouterInput.openGrammarTopic(practiceResultLauncher, id, programId)
    }
    fun displayGrammarSpeaking(id: Int, programId: Int): Unit {
        val grammarRouterInput: GrammarRouterInput = router
        if (grammarRouterInput == null) {
        Intrinsics.throwUninitializedPropertyAccessException("router")
        grammarRouterInput = null
        grammarRouterInput.openGrammarSpeaking(practiceResultLauncher, id, programId)
    }
    fun displayFeedbackModal(): Unit {
        if (getLifecycle().getState().isAtLeast(Lifecycle.State.RESUMED)) {
        val grammarRouterInput: GrammarRouterInput = router
        if (grammarRouterInput == null) {
        Intrinsics.throwUninitializedPropertyAccessException("router")
        grammarRouterInput = null
        grammarRouterInput.openFeedbackModal()
    }
    fun displayFirstLoadTooltip(): Unit {
        val fragmentGrammarBinding: FragmentGrammarBinding = binding
        if (fragmentGrammarBinding == null || getContext() == null || !getLifecycle().getState().isAtLeast(Lifecycle.State.RESUMED)) {
        return
        val requireContext: Context = requireContext()
        Intrinsics.checkNotNullExpressionValue(requireContext, "requireContext(...)")
        val grammarLevelPager: ViewPager2 = fragmentGrammarBinding.grammarLevelPager
        Intrinsics.checkNotNullExpressionValue(grammarLevelPager, "grammarLevelPager")
        val currentView: View = ViewPager2ExtKt.getCurrentView(grammarLevelPager)
        if (currentView == null) {
        return
        val grammarFragment: GrammarFragment = this
        val balloonAlign: BalloonAlign = BalloonAlign.BOTTOM
        val highlightShape: HighlightShape = ModalTextTooltip.HighlightShape.OVAL
        val anchorActionType: AnchorActionType = ModalTextTooltip.AnchorActionType.TOUCH
        val string: String = requireContext.getString(R.string.screen_grammar_difficulty_tooltip)
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)")
        ModalTextTooltip(requireContext, grammarFragment, currentView, balloonAlign, -2, highlightShape, anchorActionType, StringExtKt.getSplitInTwoLines(string)).show()
    }
    fun checkExpandedTopicVisibility(): Unit {
        RecyclerView recyclerView
        val fragmentGrammarBinding: FragmentGrammarBinding = binding
        if (fragmentGrammarBinding == null || (recyclerView = fragmentGrammarBinding.topicsRecyclerView) == null) {
        return
        val layoutManager: LayoutManager = recyclerView.getLayoutManager()
        val grammarInteractorInput: GrammarInteractorInput = null
        val linearLayoutManager: LinearLayoutManager = layoutManager instanceof LinearLayoutManager ? (LinearLayoutManager) layoutManager : null
        if (linearLayoutManager == null) {
        return
        val grammarTopicItemAdapter: GrammarTopicItemAdapter = grammarTopicItemAdapter
        if (grammarTopicItemAdapter == null) {
        Intrinsics.throwUninitializedPropertyAccessException("grammarTopicItemAdapter")
        grammarTopicItemAdapter = null
        val itemCount: Int = grammarTopicItemAdapter.getItemCount()
        val z: Boolean = false
        val i: Int = 0
        while (true) {
        if (i >= itemCount) {
        i = -1
        break
        val currentList: List<GrammarTopic> = grammarTopicItemAdapter.getCurrentList()
        Intrinsics.checkNotNullExpressionValue(currentList, "getCurrentList(...)")
        val grammarTopic: GrammarTopic = (GrammarTopic) getOrNull(currentList, i)
        if (grammarTopic != null && grammarTopic.isExpanded()) {
        break
        } else {
        i++
        if (i >= 0) {
        val findViewByPosition: View = linearLayoutManager.findViewByPosition(i)
        if (findViewByPosition != null) {
        val top: Int = findViewByPosition.getTop()
        val bottom: Int = findViewByPosition.getBottom()
        val context: Context = getContext()
        if (context == null) {
        return
        val dip2px: Int = UIHelper.dip2px(context, 40.0f)
        val dip2px2: Int = UIHelper.dip2px(context, 100.0f)
        val z2: Boolean = top < (-dip2px)
        if (bottom >= dip2px2 && z2) {
        z = true
        val grammarInteractorInput2: GrammarInteractorInput = interactor
        if (grammarInteractorInput2 == null) {
        Intrinsics.throwUninitializedPropertyAccessException("interactor")
        } else {
        grammarInteractorInput = grammarInteractorInput2
        grammarInteractorInput.onExpandedTopicVisibilityChanged(z)
        return
        val grammarInteractorInput3: GrammarInteractorInput = interactor
        if (grammarInteractorInput3 == null) {
        Intrinsics.throwUninitializedPropertyAccessException("interactor")
        } else {
        grammarInteractorInput = grammarInteractorInput3
        grammarInteractorInput.onExpandedTopicVisibilityChanged(false)
        return
        val grammarInteractorInput4: GrammarInteractorInput = interactor
        if (grammarInteractorInput4 == null) {
        Intrinsics.throwUninitializedPropertyAccessException("interactor")
        } else {
        grammarInteractorInput = grammarInteractorInput4
        grammarInteractorInput.onExpandedTopicVisibilityChanged(false)
    }
    fun displayCurrentTopicBannerVisibility(visible: Boolean): Unit {
        if (visible) {
        if (showBannerRunnable == null) {
        val runnable: Runnable = Runnable() {                     override // java.lang.Runnable
        void run() {
        GrammarFragment.displayCurrentTopicBannerVisibility$lambda$0(GrammarFragment.this)
        }
        showBannerRunnable = runnable
        mainHandler.postDelayed(runnable, 300L)
        return
        return
        val runnable2: Runnable = showBannerRunnable
        if (runnable2 != null) {
        mainHandler.removeCallbacks(runnable2)
        showBannerRunnable = null
        val fragmentGrammarBinding: FragmentGrammarBinding = binding
        if (fragmentGrammarBinding != null) {
        val root: ConstraintLayout = fragmentGrammarBinding.currentTopicBanner.getRoot()
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)")
        ViewExtKt.gone$default(root, false, 0L, 3, null)
    }
    private var fragmentGrammarBinding: FragmentGrammarBinding
    private var root: ConstraintLayout
    fun displayCurrentTopicBannerData(topic: GrammarTopic): Unit {
        val fragmentGrammarBinding: FragmentGrammarBinding = binding
        if (fragmentGrammarBinding != null) {
        fragmentGrammarBinding.currentTopicBanner.currentTopicDescription.setText(topic.getName())
        if (topic.getAvailable()) {
        fragmentGrammarBinding.currentTopicBanner.lockIcon.setVisibility(8)
        fragmentGrammarBinding.currentTopicBanner.topicProgress.setVisibility(0)
        fragmentGrammarBinding.currentTopicBanner.topicTick.setVisibility(0)
        fragmentGrammarBinding.currentTopicBanner.topicProgress.setDashCount(topic.getTotal())
        fragmentGrammarBinding.currentTopicBanner.topicProgress.setProgress(topic.getCompleted())
        fragmentGrammarBinding.currentTopicBanner.topicTick.setImageResource(topic.getCompleted() >= topic.getTotal() ? R.drawable.grammar_tick_yellow : R.drawable.grammar_tick_grey)
        return
        fragmentGrammarBinding.currentTopicBanner.lockIcon.setVisibility(0)
        fragmentGrammarBinding.currentTopicBanner.topicProgress.setVisibility(8)
        fragmentGrammarBinding.currentTopicBanner.topicTick.setVisibility(8)
    }
    fun displayGiftPurchaseScreen(): Unit {
        val grammarRouterInput: GrammarRouterInput = router
        if (grammarRouterInput == null) {
        Intrinsics.throwUninitializedPropertyAccessException("router")
        grammarRouterInput = null
        grammarRouterInput.openGiftPurchaseScreen()
    }
    fun showPaywallBadge(currentPaywallType: PaywallType, trialAvailable: Boolean, expirationMillis: Long, discount: Int): Unit {
        val fragmentGrammarBinding: FragmentGrammarBinding = binding
        if (fragmentGrammarBinding != null) {
        fragmentGrammarBinding.paywallBadge.setVisibility(0)
        fragmentGrammarBinding.paywallBadge.setData(currentPaywallType, trialAvailable, expirationMillis, discount)
    }
    fun updatePaywallBadgeTimer(hours: String, minutes: String, seconds: String, warning: Boolean): Unit {
        val fragmentGrammarBinding: FragmentGrammarBinding = binding
        if (fragmentGrammarBinding != null) {
        fragmentGrammarBinding.paywallBadge.updateTimer(hours, minutes, seconds, warning)
    }
    fun hidePaywallBadge(): Unit {
        val fragmentGrammarBinding: FragmentGrammarBinding = binding
        if (fragmentGrammarBinding != null) {
        fragmentGrammarBinding.paywallBadge.setVisibility(8)
        val paywallBadge: PaywallBadge = fragmentGrammarBinding.paywallBadge
        Intrinsics.checkNotNullExpressionValue(paywallBadge, "paywallBadge")
        PaywallBadge.setData$default(paywallBadge, PaywallType.NONE, false, 0L, 0, 14, null)
    }
    fun showGiftBadge(image: String, text: String): Unit {
        val fragmentGrammarBinding: FragmentGrammarBinding = binding
        if (fragmentGrammarBinding != null) {
        fragmentGrammarBinding.giftBadge.setVisibility(0)
        fragmentGrammarBinding.giftBadge.setData(image, text)
    }
    fun hideGiftBadge(): Unit {
        val fragmentGrammarBinding: FragmentGrammarBinding = binding
        if (fragmentGrammarBinding != null) {
        fragmentGrammarBinding.giftBadge.setVisibility(8)
    }
}
