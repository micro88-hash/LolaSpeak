package com.lolaspeak.lolaspeak.modules.episodes.activity

import android.content.res.Resources
import android.os.Bundle
import android.util.DisplayMetrics
import android.view.View
import android.view.ViewGroup
import android.widget.ImageButton
import android.widget.LinearLayout
import androidx.core.graphics.Insets
import androidx.core.view.OnApplyWindowInsetsListener
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.LinearSmoothScroller
import androidx.recyclerview.widget.RecyclerView
import com.lolaspeak.lolaspeak.components.LocalizedActivity
import com.lolaspeak.lolaspeak.components.OscarModalComponent
import com.lolaspeak.lolaspeak.databinding.ActivityEpisodesBinding
import com.lolaspeak.lolaspeak.extensions.ContextExtKt
import com.lolaspeak.lolaspeak.extensions.ResourcesExtKt
import com.lolaspeak.lolaspeak.extensions.ViewExtKt
import com.lolaspeak.lolaspeak.helpers.UIHelper
import com.lolaspeak.lolaspeak.modules.achievement.model.AchievementItem
import com.lolaspeak.lolaspeak.modules.episodes.EpisodesConfigurator
import com.lolaspeak.lolaspeak.modules.episodes.adapters.EpisodesViewAdapter
import com.lolaspeak.lolaspeak.modules.episodes.interactor.EpisodesInteractorInput
import com.lolaspeak.lolaspeak.modules.episodes.router.EpisodesRouterInput
import com.lolaspeak.lolaspeak.networking.model.episodes.CourseData
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.model.Source
import com.r0adkll.slidr.Slidr
import kotlin.Unit
import kotlin.jvm.functions.Function0
import kotlin.jvm.functions.Function1
import kotlin.jvm.functions.Function2
class EpisodesActivity : LocalizedActivity implements EpisodesActivityInput {
    private var k: ,
    private var binding: ActivityEpisodesBinding
    private var episodesViewAdapter: EpisodesViewAdapter
    private var interactor: EpisodesInteractorInput
    private var router: EpisodesRouterInput
    fun onCreate(savedInstanceState: Bundle): Unit {
        super.onCreate(savedInstanceState)
        val inflate: ActivityEpisodesBinding = ActivityEpisodesBinding.inflate(getLayoutInflater())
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
        EpisodesConfigurator.INSTANCE.configure(this)
        configureView()
    }
    fun configure(interactor: EpisodesInteractorInput, router: EpisodesRouterInput): Unit {
        interactor = interactor
        router = router
    }
    fun configureView(): Unit {
        val activityEpisodesBinding: ActivityEpisodesBinding = binding
        val activityEpisodesBinding2: ActivityEpisodesBinding = null
        if (activityEpisodesBinding == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityEpisodesBinding = null
        ViewCompat.setOnApplyWindowInsetsListener(activityEpisodesBinding.getRoot(), OnApplyWindowInsetsListener() {             override // androidx.core.view.OnApplyWindowInsetsListener
        WindowInsetsCompat onApplyWindowInsets(View view, WindowInsetsCompat windowInsetsCompat) {
        WindowInsetsCompat configureView$lambda$0
        configureView$lambda$0 = EpisodesActivity.configureView$lambda$0(EpisodesActivity.this, view, windowInsetsCompat)
        return configureView$lambda$0
        })
        val activityEpisodesBinding3: ActivityEpisodesBinding = binding
        if (activityEpisodesBinding3 == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityEpisodesBinding3 = null
        activityEpisodesBinding3.backButton.setOnClickListener(View.OnClickListener() {             override // android.view.View.OnClickListener
        void onClick(View view) {
        EpisodesActivity.configureView$lambda$1(EpisodesActivity.this, view)
        })
        val activityEpisodesBinding4: ActivityEpisodesBinding = binding
        if (activityEpisodesBinding4 == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        } else {
        activityEpisodesBinding2 = activityEpisodesBinding4
        activityEpisodesBinding2.oscarModal.setOnEarnedLoscarClickedListener(Function0() {             override // kotlin.jvm.functions.Function0
        Object invoke() {
        Unit configureView$lambda$2
        configureView$lambda$2 = EpisodesActivity.configureView$lambda$2(EpisodesActivity.this)
        return configureView$lambda$2
        })
    }
    private var insets2: Insets
    private var activityEpisodesBinding: ActivityEpisodesBinding
    private var activityEpisodesBinding2: ActivityEpisodesBinding
    private var backButton: ImageButton
    private var imageButton: ImageButton
    private var layoutParams: LayoutParams
    private var marginLayoutParams: MarginLayoutParams
    private var activityEpisodesBinding3: ActivityEpisodesBinding
    private var insets: return
    private var episodesInteractorInput: EpisodesInteractorInput
    private var activityEpisodesBinding: ActivityEpisodesBinding
    private var episodesInteractorInput: EpisodesInteractorInput
    private var oscarModal: OscarModalComponent
    private var episodesInteractorInput2: EpisodesInteractorInput
    fun onResume(): Unit {
        super.onResume()
        val episodesInteractorInput: EpisodesInteractorInput = interactor
        if (episodesInteractorInput == null) {
        Intrinsics.throwUninitializedPropertyAccessException("interactor")
        episodesInteractorInput = null
        episodesInteractorInput.initialize()
    }
    fun displayInitialData(course: CourseData): Unit {
        val episodesInteractorInput: EpisodesInteractorInput = null
        val activityEpisodesBinding: ActivityEpisodesBinding = null
        if (episodesViewAdapter != null) {
        val activityEpisodesBinding2: ActivityEpisodesBinding = binding
        if (activityEpisodesBinding2 == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        } else {
        activityEpisodesBinding = activityEpisodesBinding2
        activityEpisodesBinding.episodeRecycleView.post(Runnable() {                 override // java.lang.Runnable
        void run() {
        EpisodesActivity.displayInitialData$lambda$0(EpisodesActivity.this, course)
        })
        return
        val linearLayoutManager: LinearLayoutManager = LinearLayoutManager(this)
        episodesViewAdapter = EpisodesViewAdapter(course, Function1() {             override // kotlin.jvm.functions.Function1
        Object invoke(Object obj) {
        Unit displayInitialData$lambda$1
        displayInitialData$lambda$1 = EpisodesActivity.displayInitialData$lambda$1(EpisodesActivity.this, ((Integer) obj).intValue())
        return displayInitialData$lambda$1
        }, Function2() {             override // kotlin.jvm.functions.Function2
        Object invoke(Object obj, Object obj2) {
        Unit displayInitialData$lambda$2
        displayInitialData$lambda$2 = EpisodesActivity.displayInitialData$lambda$2(EpisodesActivity.this, ((Integer) obj).intValue(), (String) obj2)
        return displayInitialData$lambda$2
        }, Function0() {             override // kotlin.jvm.functions.Function0
        Object invoke() {
        Unit displayInitialData$lambda$3
        displayInitialData$lambda$3 = EpisodesActivity.displayInitialData$lambda$3(EpisodesActivity.this)
        return displayInitialData$lambda$3
        })
        val activityEpisodesBinding3: ActivityEpisodesBinding = binding
        if (activityEpisodesBinding3 == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityEpisodesBinding3 = null
        activityEpisodesBinding3.episodeRecycleView.post(Runnable() {             override // java.lang.Runnable
        void run() {
        EpisodesActivity.displayInitialData$lambda$4(EpisodesActivity.this, linearLayoutManager)
        })
        val linearSmoothScroller: LinearSmoothScroller = LinearSmoothScroller() {             override // androidx.recyclerview.widget.LinearSmoothScroller
        protected int getVerticalSnapPreference() {
        return -1
        super(EpisodesActivity.this)
        override // androidx.recyclerview.widget.LinearSmoothScroller
        int calculateDyToMakeVisible(View view, int snapPreference) {
        return super.calculateDyToMakeVisible(view, snapPreference) + UIHelper.dip2px(EpisodesActivity.this, 48.0f)
        override // androidx.recyclerview.widget.LinearSmoothScroller
        protected float calculateSpeedPerPixel(DisplayMetrics displayMetrics) {
        return 70.0f / displayMetrics.densityDpi
        }
        if (course.getNextEpisodePosition() > 0) {
        val activityEpisodesBinding4: ActivityEpisodesBinding = binding
        if (activityEpisodesBinding4 == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityEpisodesBinding4 = null
        activityEpisodesBinding4.episodeRecycleView.postDelayed(Runnable() {                 override // java.lang.Runnable
        void run() {
        EpisodesActivity.displayInitialData$lambda$5(RecyclerView.SmoothScroller.this, course, linearLayoutManager)
        }, 700L)
        val episodesInteractorInput2: EpisodesInteractorInput = interactor
        if (episodesInteractorInput2 == null) {
        Intrinsics.throwUninitializedPropertyAccessException("interactor")
        } else {
        episodesInteractorInput = episodesInteractorInput2
        episodesInteractorInput.showMoreAboutCourseIfNeeded()
    }
    private var episodesViewAdapter: EpisodesViewAdapter
    private var episodesInteractorInput: EpisodesInteractorInput
    private var episodesInteractorInput: EpisodesInteractorInput
    private var episodesInteractorInput: EpisodesInteractorInput
    private var activityEpisodesBinding: ActivityEpisodesBinding
    private var activityEpisodesBinding2: ActivityEpisodesBinding
    private var activityEpisodesBinding3: ActivityEpisodesBinding
    fun displayLoaderState(visible: Boolean): Unit {
        val activityEpisodesBinding: ActivityEpisodesBinding = binding
        if (activityEpisodesBinding == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityEpisodesBinding = null
        val loader: LinearLayout = activityEpisodesBinding.loader
        Intrinsics.checkNotNullExpressionValue(loader, "loader")
        loader.setVisibility(visible ? 0 : 8)
    }
    fun closeActivity(): Unit {
        val episodesRouterInput: EpisodesRouterInput = router
        if (episodesRouterInput == null) {
        Intrinsics.throwUninitializedPropertyAccessException("router")
        episodesRouterInput = null
        episodesRouterInput.goBack()
    }
    fun displayEpisodeInfo(episodeId: Int): Unit {
        val episodesRouterInput: EpisodesRouterInput = router
        if (episodesRouterInput == null) {
        Intrinsics.throwUninitializedPropertyAccessException("router")
        episodesRouterInput = null
        episodesRouterInput.openEpisodeInfo(episodeId)
    }
    fun displayOscarModal(oscarModeUnlocked: Boolean, episodesOscarModeCountTotal: Int, episodesCountTotal: Int, hasOscar: Boolean, isWidget: Boolean): Unit {
        val activityEpisodesBinding: ActivityEpisodesBinding = binding
        if (activityEpisodesBinding == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityEpisodesBinding = null
        activityEpisodesBinding.oscarModal.configure(oscarModeUnlocked, episodesOscarModeCountTotal, episodesCountTotal, hasOscar, isWidget)
    }
    fun setEpisodeListPadding(padding: Int): Unit {
        val episodesActivity: EpisodesActivity = this
        val dip2px: Int = UIHelper.dip2px(episodesActivity, padding) + ContextExtKt.getSystemInsets(episodesActivity).bottom
        val activityEpisodesBinding: ActivityEpisodesBinding = binding
        if (activityEpisodesBinding == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityEpisodesBinding = null
        activityEpisodesBinding.episodeRecycleView.setPadding(0, 0, 0, dip2px)
    }
    fun displayPaywall(source: Source, episodeName: String): Unit {
        val episodesRouterInput: EpisodesRouterInput = router
        if (episodesRouterInput == null) {
        Intrinsics.throwUninitializedPropertyAccessException("router")
        episodesRouterInput = null
        episodesRouterInput.openPaywall(source, episodeName)
    }
    fun displayWinbackOffer(source: Source, episodeName: String): Unit {
        val episodesRouterInput: EpisodesRouterInput = router
        if (episodesRouterInput == null) {
        Intrinsics.throwUninitializedPropertyAccessException("router")
        episodesRouterInput = null
        episodesRouterInput.openWinbackOffer(source, episodeName)
    }
    fun openMoreAboutCourseActivity(courseData: CourseData): Unit {
        val episodesRouterInput: EpisodesRouterInput = router
        if (episodesRouterInput == null) {
        Intrinsics.throwUninitializedPropertyAccessException("router")
        episodesRouterInput = null
        episodesRouterInput.openMoreAboutCourseActivity(courseData)
    }
    fun displayLoscarAward(loscarAwardItem: AchievementItem): Unit {
        val episodesRouterInput: EpisodesRouterInput = router
        if (episodesRouterInput == null) {
        Intrinsics.throwUninitializedPropertyAccessException("router")
        episodesRouterInput = null
        episodesRouterInput.openLoscarAward(loscarAwardItem)
    }
}
