package com.lolaspeak.lolaspeak.modules.freespeakingcategory.activity

import android.content.res.Resources
import android.os.Bundle
import android.view.View
import androidx.core.graphics.Insets
import androidx.core.view.OnApplyWindowInsetsListener
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.lifecycle.Lifecycle
import androidx.recyclerview.widget.ConcatAdapter
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.lolaspeak.lolaspeak.components.LocalizedActivity
import com.lolaspeak.lolaspeak.databinding.ActivityFreeSpeakingCategoryBinding
import com.lolaspeak.lolaspeak.extensions.ResourcesExtKt
import com.lolaspeak.lolaspeak.extensions.ViewExtKt
import com.lolaspeak.lolaspeak.modules.freespeakingcategory.FreeSpeakingCategoryConfigurator
import com.lolaspeak.lolaspeak.modules.freespeakingcategory.adapters.FreeSpeakingCategoryHeaderAdapter
import com.lolaspeak.lolaspeak.modules.freespeakingcategory.adapters.FreeSpeakingCategoryTopicItemAdapter
import com.lolaspeak.lolaspeak.modules.freespeakingcategory.interactor.FreeSpeakingCategoryInteractorInput
import com.lolaspeak.lolaspeak.modules.freespeakingcategory.model.FreeSpeakingCategoryTopicItem
import com.lolaspeak.lolaspeak.modules.freespeakingcategory.router.FreeSpeakingCategoryRouterInput
import com.r0adkll.slidr.Slidr
import java.util.List
import kotlin.Unit
import kotlin.jvm.functions.Function0
import kotlin.jvm.functions.Function1
class FreeSpeakingCategoryActivity : LocalizedActivity implements FreeSpeakingCategoryActivityInput {
    private var k: ,
    private val CATEGORY_IMAGE_EXTRA: String
    private val CATEGORY_NAME_EXTRA: String
    private val IS_MY_TOPICS_EXTRA: String
    private var binding: ActivityFreeSpeakingCategoryBinding
    private var freeSpeakingCategoryHeaderAdapter: FreeSpeakingCategoryHeaderAdapter
    private var freeSpeakingCategoryTopicItemAdapter: FreeSpeakingCategoryTopicItemAdapter
    private var interactor: FreeSpeakingCategoryInteractorInput
    private var router: FreeSpeakingCategoryRouterInput
    fun onCreate(savedInstanceState: Bundle): Unit {
        super.onCreate(savedInstanceState)
        val inflate: ActivityFreeSpeakingCategoryBinding = ActivityFreeSpeakingCategoryBinding.inflate(getLayoutInflater())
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
        FreeSpeakingCategoryConfigurator.INSTANCE.configure(this)
        configureView()
    }
    fun configure(interactor: FreeSpeakingCategoryInteractorInput, router: FreeSpeakingCategoryRouterInput): Unit {
        interactor = interactor
        router = router
    }
    fun configureView(): Unit {
        val activityFreeSpeakingCategoryBinding: ActivityFreeSpeakingCategoryBinding = binding
        val freeSpeakingCategoryTopicItemAdapter: FreeSpeakingCategoryTopicItemAdapter = null
        if (activityFreeSpeakingCategoryBinding == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityFreeSpeakingCategoryBinding = null
        ViewCompat.setOnApplyWindowInsetsListener(activityFreeSpeakingCategoryBinding.topicsRecyclerView, OnApplyWindowInsetsListener() {             override // androidx.core.view.OnApplyWindowInsetsListener
        WindowInsetsCompat onApplyWindowInsets(View view, WindowInsetsCompat windowInsetsCompat) {
        WindowInsetsCompat configureView$lambda$0$0
        configureView$lambda$0$0 = FreeSpeakingCategoryActivity.configureView$lambda$0$0(view, windowInsetsCompat)
        return configureView$lambda$0$0
        })
        activityFreeSpeakingCategoryBinding.topicsRecyclerView.setItemAnimator(null)
        activityFreeSpeakingCategoryBinding.topicsRecyclerView.setLayoutManager(LinearLayoutManager(this))
        freeSpeakingCategoryTopicItemAdapter = FreeSpeakingCategoryTopicItemAdapter(Function1() {             override // kotlin.jvm.functions.Function1
        Object invoke(Object obj) {
        Unit configureView$lambda$0$1
        configureView$lambda$0$1 = FreeSpeakingCategoryActivity.configureView$lambda$0$1(ActivityFreeSpeakingCategoryBinding.this, this, (FreeSpeakingCategoryTopicItem) obj)
        return configureView$lambda$0$1
        })
        freeSpeakingCategoryHeaderAdapter = FreeSpeakingCategoryHeaderAdapter(Function0() {             override // kotlin.jvm.functions.Function0
        Object invoke() {
        Unit configureView$lambda$0$2
        configureView$lambda$0$2 = FreeSpeakingCategoryActivity.configureView$lambda$0$2(FreeSpeakingCategoryActivity.this)
        return configureView$lambda$0$2
        })
        val recyclerView: RecyclerView = activityFreeSpeakingCategoryBinding.topicsRecyclerView
        val adapterArr: Array<Adapter> = RecyclerView.Adapter[2]
        val freeSpeakingCategoryHeaderAdapter: FreeSpeakingCategoryHeaderAdapter = freeSpeakingCategoryHeaderAdapter
        if (freeSpeakingCategoryHeaderAdapter == null) {
        Intrinsics.throwUninitializedPropertyAccessException("freeSpeakingCategoryHeaderAdapter")
        freeSpeakingCategoryHeaderAdapter = null
        adapterArr[0] = freeSpeakingCategoryHeaderAdapter
        val freeSpeakingCategoryTopicItemAdapter2: FreeSpeakingCategoryTopicItemAdapter = freeSpeakingCategoryTopicItemAdapter
        if (freeSpeakingCategoryTopicItemAdapter2 == null) {
        Intrinsics.throwUninitializedPropertyAccessException("freeSpeakingCategoryTopicItemAdapter")
        } else {
        freeSpeakingCategoryTopicItemAdapter = freeSpeakingCategoryTopicItemAdapter2
        adapterArr[1] = freeSpeakingCategoryTopicItemAdapter
        recyclerView.setAdapter(ConcatAdapter((RecyclerView.Adapter<? extends RecyclerView.ViewHolder>[]) adapterArr))
    }
    private var insets2: Insets
    private var insets: return
    private var topicsRecyclerView: RecyclerView
    private var freeSpeakingCategoryInteractorInput: FreeSpeakingCategoryInteractorInput
    private var freeSpeakingCategoryInteractorInput: FreeSpeakingCategoryInteractorInput
    fun onResume(): Unit {
        super.onResume()
        val freeSpeakingCategoryInteractorInput: FreeSpeakingCategoryInteractorInput = interactor
        if (freeSpeakingCategoryInteractorInput == null) {
        Intrinsics.throwUninitializedPropertyAccessException("interactor")
        freeSpeakingCategoryInteractorInput = null
        freeSpeakingCategoryInteractorInput.onResume()
    }
    fun close(): Unit {
        val freeSpeakingCategoryRouterInput: FreeSpeakingCategoryRouterInput = router
        if (freeSpeakingCategoryRouterInput == null) {
        Intrinsics.throwUninitializedPropertyAccessException("router")
        freeSpeakingCategoryRouterInput = null
        freeSpeakingCategoryRouterInput.close()
    }
    fun displayLoaderState(visible: Boolean): Unit {
        val activityFreeSpeakingCategoryBinding: ActivityFreeSpeakingCategoryBinding = binding
        if (activityFreeSpeakingCategoryBinding == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityFreeSpeakingCategoryBinding = null
        activityFreeSpeakingCategoryBinding.loader.setVisibility(visible ? 0 : 8)
    }
    fun displayTopic(topicId: Int, difficulty: String, isUserGenerated: Boolean): Unit {
        val freeSpeakingCategoryRouterInput: FreeSpeakingCategoryRouterInput = router
        if (freeSpeakingCategoryRouterInput == null) {
        Intrinsics.throwUninitializedPropertyAccessException("router")
        freeSpeakingCategoryRouterInput = null
        freeSpeakingCategoryRouterInput.openTopic(topicId, difficulty, isUserGenerated)
    }
    fun displayFeedbackModal(topicId: Int): Unit {
        if (getLifecycle().getState().isAtLeast(Lifecycle.State.RESUMED)) {
        val freeSpeakingCategoryRouterInput: FreeSpeakingCategoryRouterInput = router
        if (freeSpeakingCategoryRouterInput == null) {
        Intrinsics.throwUninitializedPropertyAccessException("router")
        freeSpeakingCategoryRouterInput = null
        freeSpeakingCategoryRouterInput.openFeedbackModal(topicId)
    }
    fun displayPaywall(): Unit {
        val freeSpeakingCategoryRouterInput: FreeSpeakingCategoryRouterInput = router
        if (freeSpeakingCategoryRouterInput == null) {
        Intrinsics.throwUninitializedPropertyAccessException("router")
        freeSpeakingCategoryRouterInput = null
        freeSpeakingCategoryRouterInput.openPaywall()
    }
    fun displayWinbackOffer(): Unit {
        val freeSpeakingCategoryRouterInput: FreeSpeakingCategoryRouterInput = router
        if (freeSpeakingCategoryRouterInput == null) {
        Intrinsics.throwUninitializedPropertyAccessException("router")
        freeSpeakingCategoryRouterInput = null
        freeSpeakingCategoryRouterInput.openWinbackOffer()
    }
    fun displayCategoryList(categoryImage: String, categoryName: String, items: List<FreeSpeakingCategoryTopicItem>): Unit {
        val freeSpeakingCategoryHeaderAdapter: FreeSpeakingCategoryHeaderAdapter = freeSpeakingCategoryHeaderAdapter
        val freeSpeakingCategoryTopicItemAdapter: FreeSpeakingCategoryTopicItemAdapter = null
        if (freeSpeakingCategoryHeaderAdapter == null) {
        Intrinsics.throwUninitializedPropertyAccessException("freeSpeakingCategoryHeaderAdapter")
        freeSpeakingCategoryHeaderAdapter = null
        freeSpeakingCategoryHeaderAdapter.setData(categoryImage, categoryName)
        val freeSpeakingCategoryTopicItemAdapter2: FreeSpeakingCategoryTopicItemAdapter = freeSpeakingCategoryTopicItemAdapter
        if (freeSpeakingCategoryTopicItemAdapter2 == null) {
        Intrinsics.throwUninitializedPropertyAccessException("freeSpeakingCategoryTopicItemAdapter")
        } else {
        freeSpeakingCategoryTopicItemAdapter = freeSpeakingCategoryTopicItemAdapter2
        freeSpeakingCategoryTopicItemAdapter.submitList(items)
    }
    fun displayMyTopicsList(items: List<FreeSpeakingCategoryTopicItem>): Unit {
        val freeSpeakingCategoryHeaderAdapter: FreeSpeakingCategoryHeaderAdapter = freeSpeakingCategoryHeaderAdapter
        val freeSpeakingCategoryTopicItemAdapter: FreeSpeakingCategoryTopicItemAdapter = null
        if (freeSpeakingCategoryHeaderAdapter == null) {
        Intrinsics.throwUninitializedPropertyAccessException("freeSpeakingCategoryHeaderAdapter")
        freeSpeakingCategoryHeaderAdapter = null
        freeSpeakingCategoryHeaderAdapter.setIsMyItems()
        val freeSpeakingCategoryTopicItemAdapter2: FreeSpeakingCategoryTopicItemAdapter = freeSpeakingCategoryTopicItemAdapter
        if (freeSpeakingCategoryTopicItemAdapter2 == null) {
        Intrinsics.throwUninitializedPropertyAccessException("freeSpeakingCategoryTopicItemAdapter")
        } else {
        freeSpeakingCategoryTopicItemAdapter = freeSpeakingCategoryTopicItemAdapter2
        freeSpeakingCategoryTopicItemAdapter.submitList(items)
    }
}
