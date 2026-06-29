package com.lolaspeak.lolaspeak.modules.recent.activity

import android.os.Bundle
import android.view.View
import androidx.core.graphics.Insets
import androidx.core.view.OnApplyWindowInsetsListener
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.ConcatAdapter
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.lolaspeak.lolaspeak.components.LocalizedActivity
import com.lolaspeak.lolaspeak.databinding.ActivityRecentBinding
import com.lolaspeak.lolaspeak.modules.recent.RecentConfigurator
import com.lolaspeak.lolaspeak.modules.recent.adapters.RecentHeaderAdapter
import com.lolaspeak.lolaspeak.modules.recent.adapters.RecentItemAdapter
import com.lolaspeak.lolaspeak.modules.recent.interactor.RecentInteractorInput
import com.lolaspeak.lolaspeak.modules.recent.model.RecentActivityItem
import com.lolaspeak.lolaspeak.modules.recent.router.RecentRouterInput
import com.lolaspeak.lolaspeak.modules.tips.model.TipsSource
import java.util.List
import kotlin.Unit
import kotlin.jvm.functions.Function0
import kotlin.jvm.functions.Function1
class RecentActivity : LocalizedActivity implements RecentActivityInput {
    private var xi: ,
    private var interactor: RecentInteractorInput
    private var recentItemAdapter: RecentItemAdapter
    private var router: RecentRouterInput
    fun onCreate(savedInstanceState: Bundle): Unit {
        super.onCreate(savedInstanceState)
        val inflate: ActivityRecentBinding = ActivityRecentBinding.inflate(getLayoutInflater())
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)")
        binding = inflate
        if (inflate == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        inflate = null
        setContentView(inflate.getRoot())
        RecentConfigurator.INSTANCE.configure(this)
        configureView()
    }
    fun configure(interactor: RecentInteractorInput, router: RecentRouterInput): Unit {
        interactor = interactor
        router = router
    }
    fun configureView(): Unit {
        val activityRecentBinding: ActivityRecentBinding = binding
        val recentItemAdapter: RecentItemAdapter = null
        if (activityRecentBinding == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityRecentBinding = null
        ViewCompat.setOnApplyWindowInsetsListener(activityRecentBinding.recentRecyclerView, OnApplyWindowInsetsListener() {             override // androidx.core.view.OnApplyWindowInsetsListener
        WindowInsetsCompat onApplyWindowInsets(View view, WindowInsetsCompat windowInsetsCompat) {
        WindowInsetsCompat configureView$lambda$0
        configureView$lambda$0 = RecentActivity.configureView$lambda$0(view, windowInsetsCompat)
        return configureView$lambda$0
        })
        val activityRecentBinding2: ActivityRecentBinding = binding
        if (activityRecentBinding2 == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityRecentBinding2 = null
        activityRecentBinding2.recentRecyclerView.setLayoutManager(LinearLayoutManager(this))
        recentItemAdapter = RecentItemAdapter(Function1() {             override // kotlin.jvm.functions.Function1
        Object invoke(Object obj) {
        Unit configureView$lambda$1
        configureView$lambda$1 = RecentActivity.configureView$lambda$1(RecentActivity.this, (RecentActivityItem) obj)
        return configureView$lambda$1
        })
        val activityRecentBinding3: ActivityRecentBinding = binding
        if (activityRecentBinding3 == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityRecentBinding3 = null
        val recyclerView: RecyclerView = activityRecentBinding3.recentRecyclerView
        val adapterArr: Array<Adapter> = RecyclerView.Adapter[2]
        adapterArr[0] = RecentHeaderAdapter(Function0() {             override // kotlin.jvm.functions.Function0
        Object invoke() {
        Unit configureView$lambda$2
        configureView$lambda$2 = RecentActivity.configureView$lambda$2(RecentActivity.this)
        return configureView$lambda$2
        })
        val recentItemAdapter2: RecentItemAdapter = recentItemAdapter
        if (recentItemAdapter2 == null) {
        Intrinsics.throwUninitializedPropertyAccessException("recentItemAdapter")
        } else {
        recentItemAdapter = recentItemAdapter2
        adapterArr[1] = recentItemAdapter
        recyclerView.setAdapter(ConcatAdapter((RecyclerView.Adapter<? extends RecyclerView.ViewHolder>[]) adapterArr))
    }
    private var insets2: Insets
    private var insets: return
    private var recentInteractorInput: RecentInteractorInput
    private var recentInteractorInput: RecentInteractorInput
    fun onResume(): Unit {
        super.onResume()
        val recentInteractorInput: RecentInteractorInput = interactor
        if (recentInteractorInput == null) {
        Intrinsics.throwUninitializedPropertyAccessException("interactor")
        recentInteractorInput = null
        recentInteractorInput.initialize()
    }
    fun hideLoader(): Unit {
        val activityRecentBinding: ActivityRecentBinding = binding
        if (activityRecentBinding == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityRecentBinding = null
        activityRecentBinding.loader.setVisibility(8)
    }
    fun close(): Unit {
        val recentRouterInput: RecentRouterInput = router
        if (recentRouterInput == null) {
        Intrinsics.throwUninitializedPropertyAccessException("router")
        recentRouterInput = null
        recentRouterInput.close()
    }
    fun displayRecentItems(items: List<RecentActivityItem>): Unit {
        val recentItemAdapter: RecentItemAdapter = recentItemAdapter
        if (recentItemAdapter == null) {
        Intrinsics.throwUninitializedPropertyAccessException("recentItemAdapter")
        recentItemAdapter = null
        recentItemAdapter.submitList(items)
    }
    fun displayTip(tipId: Int, tipsSource: TipsSource): Unit {
        val recentRouterInput: RecentRouterInput = router
        if (recentRouterInput == null) {
        Intrinsics.throwUninitializedPropertyAccessException("router")
        recentRouterInput = null
        recentRouterInput.openTip(tipId, tipsSource)
    }
    fun displayPronunciation(packId: Int): Unit {
        val recentRouterInput: RecentRouterInput = router
        if (recentRouterInput == null) {
        Intrinsics.throwUninitializedPropertyAccessException("router")
        recentRouterInput = null
        recentRouterInput.openPronunciation(packId)
    }
    fun displayPaywall(): Unit {
        val recentRouterInput: RecentRouterInput = router
        if (recentRouterInput == null) {
        Intrinsics.throwUninitializedPropertyAccessException("router")
        recentRouterInput = null
        recentRouterInput.openPaywall()
    }
    fun displayWinbackOffer(): Unit {
        val recentRouterInput: RecentRouterInput = router
        if (recentRouterInput == null) {
        Intrinsics.throwUninitializedPropertyAccessException("router")
        recentRouterInput = null
        recentRouterInput.openWinbackOffer()
    }
    fun displayEpisodeInfo(episodeId: Int): Unit {
        val recentRouterInput: RecentRouterInput = router
        if (recentRouterInput == null) {
        Intrinsics.throwUninitializedPropertyAccessException("router")
        recentRouterInput = null
        recentRouterInput.openEpisodeInfo(episodeId)
    }
}
