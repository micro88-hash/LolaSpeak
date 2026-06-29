package com.lolaspeak.lolaspeak.modules.freespeaking.activity

import android.content.Context
import android.content.res.Resources
import android.os.Bundle
import android.util.DisplayMetrics
import android.view.MotionEvent
import android.view.View
import android.widget.FrameLayout
import android.widget.ImageView
import android.widget.LinearLayout
import androidx.core.graphics.Insets
import androidx.core.view.OnApplyWindowInsetsListener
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
import com.lolaspeak.lolaspeak.extensions.ResourcesExtKt
import com.lolaspeak.lolaspeak.extensions.ViewExtKt
import com.lolaspeak.lolaspeak.helpers.BackgroundFactory
import com.lolaspeak.lolaspeak.helpers.UIHelper
import com.lolaspeak.lolaspeak.listeners.TouchClickListener
import com.lolaspeak.lolaspeak.modules.freespeaking.FreeSpeakingConfigurator
import com.lolaspeak.lolaspeak.modules.freespeaking.adapters.FreeSpeakingCategoryItemAdapter
import com.lolaspeak.lolaspeak.modules.freespeaking.adapters.FreeSpeakingProgramSectionAdapter
import com.lolaspeak.lolaspeak.modules.freespeaking.adapters.FreeSpeakingSelectedTopicItemAdapter
import com.lolaspeak.lolaspeak.modules.freespeaking.interactor.FreeSpeakingInteractorInput
import com.lolaspeak.lolaspeak.modules.freespeaking.model.FreeSpeakingCategoryItem
import com.lolaspeak.lolaspeak.modules.freespeaking.model.FreeSpeakingProgramItem
import com.lolaspeak.lolaspeak.modules.freespeaking.model.FreeSpeakingProgramSection
import com.lolaspeak.lolaspeak.modules.freespeaking.model.FreeSpeakingSelectedTopicItem
import com.lolaspeak.lolaspeak.modules.freespeaking.model.ProgramSectionsScrollingParams
import com.lolaspeak.lolaspeak.modules.freespeaking.router.FreeSpeakingRouterInput
import com.r0adkll.slidr.Slidr
import java.util.List
import kotlin.Unit
import kotlin.jvm.functions.Function0
import kotlin.jvm.functions.Function1
import kotlin.jvm.functions.Function2
class FreeSpeakingActivity : LocalizedActivity implements FreeSpeakingActivityInput {
    private var k: ,
    private var freeSpeakingCategoryItemAdapter: FreeSpeakingCategoryItemAdapter
    private var freeSpeakingProgramSectionAdapter: FreeSpeakingProgramSectionAdapter
    private var freeSpeakingSelectedTopicItemAdapter: FreeSpeakingSelectedTopicItemAdapter
    private var interactor: FreeSpeakingInteractorInput
    private var router: FreeSpeakingRouterInput
    fun onCreate(savedInstanceState: Bundle): Unit {
        super.onCreate(savedInstanceState)
        val inflate: ActivityFreeSpeakingBinding = ActivityFreeSpeakingBinding.inflate(getLayoutInflater())
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)")
        binding = inflate
        if (inflate == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        inflate = null
        setContentView(inflate.getRoot())
        val resources: Resources = getResources()
        Intrinsics.checkNotNullExpressionValue(resources, "getResources(...)")
        if (!ResourcesExtKt.isRtl(resources)) {
        Slidr.attach(this)
        FreeSpeakingConfigurator.INSTANCE.configure(this)
        configureView()
    }
    fun configure(interactor: FreeSpeakingInteractorInput, router: FreeSpeakingRouterInput): Unit {
        interactor = interactor
        router = router
    }
    fun configureView(): Unit {
        val activityFreeSpeakingBinding: ActivityFreeSpeakingBinding = binding
        val freeSpeakingProgramSectionAdapter: FreeSpeakingProgramSectionAdapter = null
        if (activityFreeSpeakingBinding == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityFreeSpeakingBinding = null
        ViewCompat.setOnApplyWindowInsetsListener(activityFreeSpeakingBinding.getRoot(), OnApplyWindowInsetsListener() {             override // androidx.core.view.OnApplyWindowInsetsListener
        WindowInsetsCompat onApplyWindowInsets(View view, WindowInsetsCompat windowInsetsCompat) {
        WindowInsetsCompat configureView$lambda$0$0
        configureView$lambda$0$0 = FreeSpeakingActivity.configureView$lambda$0$0(ActivityFreeSpeakingBinding.this, view, windowInsetsCompat)
        return configureView$lambda$0$0
        })
        activityFreeSpeakingBinding.closeButton.setOnClickListener(View.OnClickListener() {             override // android.view.View.OnClickListener
        void onClick(View view) {
        FreeSpeakingActivity.configureView$lambda$0$1(FreeSpeakingActivity.this, view)
        })
        val freeSpeakingActivity: FreeSpeakingActivity = this
        activityFreeSpeakingBinding.programButton.setBackground(BackgroundFactory.INSTANCE.listItemSelected(freeSpeakingActivity, 16.0f, 1.0f))
        activityFreeSpeakingBinding.programButton.setOnClickListener(View.OnClickListener() {             override // android.view.View.OnClickListener
        void onClick(View view) {
        FreeSpeakingActivity.configureView$lambda$0$2(FreeSpeakingActivity.this, view)
        })
        activityFreeSpeakingBinding.topicsButton.setBackground(BackgroundFactory.INSTANCE.listItemNormal(freeSpeakingActivity, 16.0f, 1.0f))
        activityFreeSpeakingBinding.topicsButton.setOnClickListener(View.OnClickListener() {             override // android.view.View.OnClickListener
        void onClick(View view) {
        FreeSpeakingActivity.configureView$lambda$0$3(FreeSpeakingActivity.this, view)
        })
        activityFreeSpeakingBinding.freeSpeakingSelectedTopicItemPager.setOffscreenPageLimit(1)
        val childAt: View = activityFreeSpeakingBinding.freeSpeakingSelectedTopicItemPager.getChildAt(0)
        Intrinsics.checkNotNull(childAt, "null cannot be cast to non-null type androidx.recyclerview.widget.RecyclerView")
        ((RecyclerView) childAt).setOverScrollMode(2)
        activityFreeSpeakingBinding.freeSpeakingSelectedTopicItemPager.setPageTransformer(MarginPageTransformer((int) (16 * Resources.getSystem().getDisplayMetrics().density)))
        activityFreeSpeakingBinding.freeSpeakingSelectedTopicItemPager.registerOnPageChangeCallback(ViewPager2.OnPageChangeCallback() {             private boolean firstTimeLoad = true
        override // androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback
        void onPageSelected(int position) {
        FreeSpeakingInteractorInput freeSpeakingInteractorInput
        super.onPageSelected(position)
        freeSpeakingInteractorInput = FreeSpeakingActivity.interactor
        if (freeSpeakingInteractorInput == null) {
        Intrinsics.throwUninitializedPropertyAccessException("interactor")
        freeSpeakingInteractorInput = null
        freeSpeakingInteractorInput.setCurrentFreeSpeakingTopic(position)
        if (firstTimeLoad) {
        firstTimeLoad = false
        } else {
        val freeSpeakingSelectedTopicItemPager: ViewPager2 = activityFreeSpeakingBinding.freeSpeakingSelectedTopicItemPager
        Intrinsics.checkNotNullExpressionValue(freeSpeakingSelectedTopicItemPager, "freeSpeakingSelectedTopicItemPager")
        ViewExtKt.performHapticFeedback(freeSpeakingSelectedTopicItemPager)
        if (position == 0) {
        activityFreeSpeakingBinding.freeSpeakingTopicItemPrev.setVisibility(4)
        } else {
        activityFreeSpeakingBinding.freeSpeakingTopicItemPrev.setVisibility(0)
        if (position == (activityFreeSpeakingBinding.freeSpeakingSelectedTopicItemPager.getAdapter() != null ? r2.getItemCount() : 0) - 1) {
        activityFreeSpeakingBinding.freeSpeakingTopicItemNext.setVisibility(4)
        } else {
        activityFreeSpeakingBinding.freeSpeakingTopicItemNext.setVisibility(0)
        })
        activityFreeSpeakingBinding.freeSpeakingTopicItemPrev.setOnTouchListener(TouchClickListener(freeSpeakingActivity, Function1() {             override // kotlin.jvm.functions.Function1
        Object invoke(Object obj) {
        Unit configureView$lambda$0$4
        configureView$lambda$0$4 = FreeSpeakingActivity.configureView$lambda$0$4(ActivityFreeSpeakingBinding.this, (MotionEvent) obj)
        return configureView$lambda$0$4
        }, Function0() {             override // kotlin.jvm.functions.Function0
        Object invoke() {
        Unit configureView$lambda$0$5
        configureView$lambda$0$5 = FreeSpeakingActivity.configureView$lambda$0$5(ActivityFreeSpeakingBinding.this)
        return configureView$lambda$0$5
        }))
        activityFreeSpeakingBinding.freeSpeakingTopicItemNext.setOnTouchListener(TouchClickListener(freeSpeakingActivity, Function1() {             override // kotlin.jvm.functions.Function1
        Object invoke(Object obj) {
        Unit configureView$lambda$0$6
        configureView$lambda$0$6 = FreeSpeakingActivity.configureView$lambda$0$6(ActivityFreeSpeakingBinding.this, (MotionEvent) obj)
        return configureView$lambda$0$6
        }, Function0() {             override // kotlin.jvm.functions.Function0
        Object invoke() {
        Unit configureView$lambda$0$7
        configureView$lambda$0$7 = FreeSpeakingActivity.configureView$lambda$0$7(ActivityFreeSpeakingBinding.this)
        return configureView$lambda$0$7
        }))
        freeSpeakingSelectedTopicItemAdapter = FreeSpeakingSelectedTopicItemAdapter(Function1() {             override // kotlin.jvm.functions.Function1
        Object invoke(Object obj) {
        Unit configureView$lambda$0$8
        configureView$lambda$0$8 = FreeSpeakingActivity.configureView$lambda$0$8(ActivityFreeSpeakingBinding.this, this, ((Integer) obj).intValue())
        return configureView$lambda$0$8
        })
        val viewPager2: ViewPager2 = activityFreeSpeakingBinding.freeSpeakingSelectedTopicItemPager
        val freeSpeakingSelectedTopicItemAdapter: FreeSpeakingSelectedTopicItemAdapter = freeSpeakingSelectedTopicItemAdapter
        if (freeSpeakingSelectedTopicItemAdapter == null) {
        Intrinsics.throwUninitializedPropertyAccessException("freeSpeakingSelectedTopicItemAdapter")
        freeSpeakingSelectedTopicItemAdapter = null
        viewPager2.setAdapter(freeSpeakingSelectedTopicItemAdapter)
        activityFreeSpeakingBinding.startTopicItemButton.setBackground(BackgroundFactory.primaryButton$default(BackgroundFactory.INSTANCE, freeSpeakingActivity, 0.0f, 0.0f, 6, null))
        activityFreeSpeakingBinding.startTopicItemButton.setOnClickListener(View.OnClickListener() {             override // android.view.View.OnClickListener
        void onClick(View view) {
        FreeSpeakingActivity.configureView$lambda$0$9(ActivityFreeSpeakingBinding.this, this, view)
        })
        activityFreeSpeakingBinding.categoriesRecyclerView.setItemAnimator(null)
        activityFreeSpeakingBinding.categoriesRecyclerView.setLayoutManager(GridLayoutManager((Context) freeSpeakingActivity, 2, 1, false))
        freeSpeakingCategoryItemAdapter = FreeSpeakingCategoryItemAdapter(Function1() {             override // kotlin.jvm.functions.Function1
        Object invoke(Object obj) {
        Unit configureView$lambda$0$10
        configureView$lambda$0$10 = FreeSpeakingActivity.configureView$lambda$0$10(ActivityFreeSpeakingBinding.this, this, (FreeSpeakingCategoryItem) obj)
        return configureView$lambda$0$10
        })
        val recyclerView: RecyclerView = activityFreeSpeakingBinding.categoriesRecyclerView
        val freeSpeakingCategoryItemAdapter: FreeSpeakingCategoryItemAdapter = freeSpeakingCategoryItemAdapter
        if (freeSpeakingCategoryItemAdapter == null) {
        Intrinsics.throwUninitializedPropertyAccessException("freeSpeakingCategoryItemAdapter")
        freeSpeakingCategoryItemAdapter = null
        recyclerView.setAdapter(freeSpeakingCategoryItemAdapter)
        freeSpeakingProgramSectionAdapter = FreeSpeakingProgramSectionAdapter(Function1() {             override // kotlin.jvm.functions.Function1
        Object invoke(Object obj) {
        Unit configureView$lambda$0$11
        configureView$lambda$0$11 = FreeSpeakingActivity.configureView$lambda$0$11(ActivityFreeSpeakingBinding.this, this, ((Integer) obj).intValue())
        return configureView$lambda$0$11
        }, Function2() {             override // kotlin.jvm.functions.Function2
        Object invoke(Object obj, Object obj2) {
        Unit configureView$lambda$0$12
        configureView$lambda$0$12 = FreeSpeakingActivity.configureView$lambda$0$12(ActivityFreeSpeakingBinding.this, this, (FreeSpeakingProgramSection) obj, (FreeSpeakingProgramItem) obj2)
        return configureView$lambda$0$12
        })
        activityFreeSpeakingBinding.programRecyclerView.setLayoutManager(LinearLayoutManager(freeSpeakingActivity))
        val recyclerView2: RecyclerView = activityFreeSpeakingBinding.programRecyclerView
        val freeSpeakingProgramSectionAdapter2: FreeSpeakingProgramSectionAdapter = freeSpeakingProgramSectionAdapter
        if (freeSpeakingProgramSectionAdapter2 == null) {
        Intrinsics.throwUninitializedPropertyAccessException("freeSpeakingProgramSectionAdapter")
        } else {
        freeSpeakingProgramSectionAdapter = freeSpeakingProgramSectionAdapter2
        recyclerView2.setAdapter(freeSpeakingProgramSectionAdapter)
    }
    private var insets2: Insets
    private var programRecyclerView: RecyclerView
    private var recyclerView: RecyclerView
    private var insets: return
    private var freeSpeakingInteractorInput: FreeSpeakingInteractorInput
    private var freeSpeakingInteractorInput: FreeSpeakingInteractorInput
    private var freeSpeakingInteractorInput: FreeSpeakingInteractorInput
    private var viewPager2: ViewPager2
    private var freeSpeakingSelectedTopicItemPager: ViewPager2
    private var freeSpeakingInteractorInput: FreeSpeakingInteractorInput
    private var startTopicItemButton: LinearLayout
    private var freeSpeakingInteractorInput: FreeSpeakingInteractorInput
    private var categoriesRecyclerView: RecyclerView
    private var freeSpeakingInteractorInput: FreeSpeakingInteractorInput
    private var programRecyclerView: RecyclerView
    private var freeSpeakingInteractorInput: FreeSpeakingInteractorInput
    private var programRecyclerView: RecyclerView
    private var freeSpeakingInteractorInput: FreeSpeakingInteractorInput
    fun onResume(): Unit {
        super.onResume()
        val freeSpeakingInteractorInput: FreeSpeakingInteractorInput = interactor
        if (freeSpeakingInteractorInput == null) {
        Intrinsics.throwUninitializedPropertyAccessException("interactor")
        freeSpeakingInteractorInput = null
        freeSpeakingInteractorInput.onResume()
    }
    fun close(): Unit {
        val freeSpeakingRouterInput: FreeSpeakingRouterInput = router
        if (freeSpeakingRouterInput == null) {
        Intrinsics.throwUninitializedPropertyAccessException("router")
        freeSpeakingRouterInput = null
        freeSpeakingRouterInput.close()
    }
    fun displayLoaderState(visible: Boolean): Unit {
        val activityFreeSpeakingBinding: ActivityFreeSpeakingBinding = binding
        if (activityFreeSpeakingBinding == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityFreeSpeakingBinding = null
        val loader: FrameLayout = activityFreeSpeakingBinding.loader
        Intrinsics.checkNotNullExpressionValue(loader, "loader")
        loader.setVisibility(visible ? 0 : 8)
    }
    fun displayCategoryItems(items: List<FreeSpeakingCategoryItem>): Unit {
        val freeSpeakingCategoryItemAdapter: FreeSpeakingCategoryItemAdapter = freeSpeakingCategoryItemAdapter
        if (freeSpeakingCategoryItemAdapter == null) {
        Intrinsics.throwUninitializedPropertyAccessException("freeSpeakingCategoryItemAdapter")
        freeSpeakingCategoryItemAdapter = null
        freeSpeakingCategoryItemAdapter.submitList(items)
    }
    fun displayCategoryTopicItemsList(category: FreeSpeakingCategoryItem): Unit {
        val freeSpeakingRouterInput: FreeSpeakingRouterInput = router
        if (freeSpeakingRouterInput == null) {
        Intrinsics.throwUninitializedPropertyAccessException("router")
        freeSpeakingRouterInput = null
        freeSpeakingRouterInput.openCategoryTopicItemsList(category)
    }
    fun displayMyTopicItemsList(): Unit {
        val freeSpeakingRouterInput: FreeSpeakingRouterInput = router
        if (freeSpeakingRouterInput == null) {
        Intrinsics.throwUninitializedPropertyAccessException("router")
        freeSpeakingRouterInput = null
        freeSpeakingRouterInput.openMyTopicItemsList()
    }
    fun displayFeedbackModal(topicId: Int): Unit {
        if (getLifecycle().getState().isAtLeast(Lifecycle.State.RESUMED)) {
        val freeSpeakingRouterInput: FreeSpeakingRouterInput = router
        if (freeSpeakingRouterInput == null) {
        Intrinsics.throwUninitializedPropertyAccessException("router")
        freeSpeakingRouterInput = null
        freeSpeakingRouterInput.openFeedbackModal(topicId)
    }
    fun displayStartTopicItemButton(buttonTextKey: Int, available: Boolean): Unit {
        val activityFreeSpeakingBinding: ActivityFreeSpeakingBinding = binding
        val activityFreeSpeakingBinding2: ActivityFreeSpeakingBinding = null
        if (activityFreeSpeakingBinding == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityFreeSpeakingBinding = null
        activityFreeSpeakingBinding.startTopicItemButtonText.setText(buttonTextKey)
        val activityFreeSpeakingBinding3: ActivityFreeSpeakingBinding = binding
        if (activityFreeSpeakingBinding3 == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        } else {
        activityFreeSpeakingBinding2 = activityFreeSpeakingBinding3
        val startTopicItemButtonLockIcon: ImageView = activityFreeSpeakingBinding2.startTopicItemButtonLockIcon
        Intrinsics.checkNotNullExpressionValue(startTopicItemButtonLockIcon, "startTopicItemButtonLockIcon")
        startTopicItemButtonLockIcon.setVisibility(!available ? 0 : 8)
    }
    fun displayChatPractice(chatId: Int, chatDifficulty: String): Unit {
        val freeSpeakingRouterInput: FreeSpeakingRouterInput = router
        if (freeSpeakingRouterInput == null) {
        Intrinsics.throwUninitializedPropertyAccessException("router")
        freeSpeakingRouterInput = null
        freeSpeakingRouterInput.openChatPractice(chatId, chatDifficulty)
    }
    fun displayPaywall(): Unit {
        val freeSpeakingRouterInput: FreeSpeakingRouterInput = router
        if (freeSpeakingRouterInput == null) {
        Intrinsics.throwUninitializedPropertyAccessException("router")
        freeSpeakingRouterInput = null
        freeSpeakingRouterInput.openPaywall()
    }
    fun displayWinbackOffer(): Unit {
        val freeSpeakingRouterInput: FreeSpeakingRouterInput = router
        if (freeSpeakingRouterInput == null) {
        Intrinsics.throwUninitializedPropertyAccessException("router")
        freeSpeakingRouterInput = null
        freeSpeakingRouterInput.openWinbackOffer()
    }
    fun displaySelectedTopicItems(topics: List<FreeSpeakingSelectedTopicItem>, currentPosition: Int): Unit {
        val freeSpeakingSelectedTopicItemAdapter: FreeSpeakingSelectedTopicItemAdapter = freeSpeakingSelectedTopicItemAdapter
        if (freeSpeakingSelectedTopicItemAdapter == null) {
        Intrinsics.throwUninitializedPropertyAccessException("freeSpeakingSelectedTopicItemAdapter")
        freeSpeakingSelectedTopicItemAdapter = null
        freeSpeakingSelectedTopicItemAdapter.submitList(topics, Runnable() {             override // java.lang.Runnable
        void run() {
        FreeSpeakingActivity.displaySelectedTopicItems$lambda$0(FreeSpeakingActivity.this, currentPosition)
        })
    }
    private var activityFreeSpeakingBinding: ActivityFreeSpeakingBinding
    fun Runnable(): new {
        override // java.lang.Runnable
        void run() {
        FreeSpeakingActivity.displaySelectedTopicItems$lambda$0$0(FreeSpeakingActivity.this, i)
    }
    private var activityFreeSpeakingBinding: ActivityFreeSpeakingBinding
    fun displayFreeSpeakingProgram(): Unit {
        val activityFreeSpeakingBinding: ActivityFreeSpeakingBinding = binding
        if (activityFreeSpeakingBinding == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityFreeSpeakingBinding = null
        activityFreeSpeakingBinding.mainPager.setCurrentItem(0)
        activityFreeSpeakingBinding.programButton.setTextColor(getColor(R.color.interface_int02))
        val freeSpeakingActivity: FreeSpeakingActivity = this
        activityFreeSpeakingBinding.programButton.setBackground(BackgroundFactory.INSTANCE.listItemSelected(freeSpeakingActivity, 16.0f, 1.0f))
        activityFreeSpeakingBinding.topicsButton.setTextColor(getColor(R.color.interface_int03))
        activityFreeSpeakingBinding.topicsButton.setBackground(BackgroundFactory.INSTANCE.listItemNormal(freeSpeakingActivity, 16.0f, 1.0f))
    }
    fun displayFreeSpeakingTopics(): Unit {
        val activityFreeSpeakingBinding: ActivityFreeSpeakingBinding = binding
        if (activityFreeSpeakingBinding == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityFreeSpeakingBinding = null
        activityFreeSpeakingBinding.mainPager.setCurrentItem(1)
        activityFreeSpeakingBinding.programButton.setTextColor(getColor(R.color.interface_int03))
        val freeSpeakingActivity: FreeSpeakingActivity = this
        activityFreeSpeakingBinding.programButton.setBackground(BackgroundFactory.INSTANCE.listItemNormal(freeSpeakingActivity, 16.0f, 1.0f))
        activityFreeSpeakingBinding.topicsButton.setTextColor(getColor(R.color.interface_int02))
        activityFreeSpeakingBinding.topicsButton.setBackground(BackgroundFactory.INSTANCE.listItemSelected(freeSpeakingActivity, 16.0f, 1.0f))
    }
    fun displayProgramSections(sections: List<FreeSpeakingProgramSection>, scrollingParams: ProgramSectionsScrollingParams): Unit {
        val activityFreeSpeakingBinding: ActivityFreeSpeakingBinding = binding
        val freeSpeakingProgramSectionAdapter: FreeSpeakingProgramSectionAdapter = null
        if (activityFreeSpeakingBinding == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityFreeSpeakingBinding = null
        val freeSpeakingProgramSectionAdapter2: FreeSpeakingProgramSectionAdapter = freeSpeakingProgramSectionAdapter
        if (freeSpeakingProgramSectionAdapter2 == null) {
        Intrinsics.throwUninitializedPropertyAccessException("freeSpeakingProgramSectionAdapter")
        } else {
        freeSpeakingProgramSectionAdapter = freeSpeakingProgramSectionAdapter2
        freeSpeakingProgramSectionAdapter.submitList(sections, Runnable() {             override // java.lang.Runnable
        void run() {
        FreeSpeakingActivity.displayProgramSections$lambda$0$0(ProgramSectionsScrollingParams.this, sections, activityFreeSpeakingBinding, this)
        })
    }
    private var size: Int
    private var scrollToSectionIndex: Int
    private val function0: Function0
    fun Runnable(): new {
        override // java.lang.Runnable
        void run() {
        Function0.invoke()
    }
    fun Runnable(): new {
        override // java.lang.Runnable
        void run() {
        FreeSpeakingActivity.displayProgramSections$lambda$0$0$0$0(ActivityFreeSpeakingBinding.this, programSectionsScrollingParams, freeSpeakingActivity)
    }
    private val overScrollMode: Int
    fun onScrollStateChanged(rv: RecyclerView, newState: Int): Unit {
        if (newState == 0) {
        rv.removeOnScrollListener(this)
        rv.setOverScrollMode(overScrollMode)
    }
    private var linearSmoothScroller: LinearSmoothScroller
    fun calculateSpeedPerPixel(displayMetrics: DisplayMetrics): Float {
        return 50.0f / displayMetrics.densityDpi
    }
    fun calculateDyToMakeVisible(view: View, snapPreference: Int): Int {
        float f
        if (programSectionsScrollingParams.getScrollToItemIndex() >= 0) {
        f = (((activityFreeSpeakingBinding.programRecyclerView.getHeight() / 2.0f) - activityFreeSpeakingBinding.programRecyclerView.getPaddingTop()) - activityFreeSpeakingBinding.programRecyclerView.getPaddingBottom()) - ((programSectionsScrollingParams.getScrollToItemIndex() + 1.5f) * UIHelper.dip2px(FreeSpeakingActivity.this, 112.0f))
        } else {
        f = 0.0f
        return super.calculateDyToMakeVisible(view, snapPreference) + ((int) f)
    }
    private var layoutManager: LayoutManager
    fun displayLockedContentHint(): Unit {
        val freeSpeakingRouterInput: FreeSpeakingRouterInput = router
        if (freeSpeakingRouterInput == null) {
        Intrinsics.throwUninitializedPropertyAccessException("router")
        freeSpeakingRouterInput = null
        freeSpeakingRouterInput.openLockedContentHint()
    }
}
