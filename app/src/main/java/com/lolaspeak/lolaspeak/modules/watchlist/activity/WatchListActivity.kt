package com.lolaspeak.lolaspeak.modules.watchlist.activity

import android.content.Context
import android.content.res.Resources
import android.os.Bundle
import android.view.View
import android.widget.FrameLayout
import androidx.core.graphics.Insets
import androidx.core.view.OnApplyWindowInsetsListener
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.ConcatAdapter
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.lolaspeak.lolaspeak.R
import com.lolaspeak.lolaspeak.components.GenericListHeaderAdapter
import com.lolaspeak.lolaspeak.components.LocalizedActivity
import com.lolaspeak.lolaspeak.databinding.ActivityWatchListBinding
import com.lolaspeak.lolaspeak.extensions.ResourcesExtKt
import com.lolaspeak.lolaspeak.extensions.ViewExtKt
import com.lolaspeak.lolaspeak.modules.watch.model.WatchPackItem
import com.lolaspeak.lolaspeak.modules.watch.model.WatchPackItemCoverShape
import com.lolaspeak.lolaspeak.modules.watch.model.WatchPackItemType
import com.lolaspeak.lolaspeak.modules.watch.model.WatchPackItemVideo
import com.lolaspeak.lolaspeak.modules.watchlist.WatchListConfigurator
import com.lolaspeak.lolaspeak.modules.watchlist.adapters.WatchListVideoAdapter
import com.lolaspeak.lolaspeak.modules.watchlist.interactor.WatchListInteractorInput
import com.lolaspeak.lolaspeak.modules.watchlist.router.WatchListRouterInput
import com.r0adkll.slidr.Slidr
import kotlin.Unit
import kotlin.jvm.functions.Function0
import kotlin.jvm.functions.Function1
class WatchListActivity : LocalizedActivity implements WatchListActivityInput {
    private var xi: ,
    private var binding: ActivityWatchListBinding
    private var interactor: WatchListInteractorInput
    private var router: WatchListRouterInput
    private var watchListHeaderAdapter: GenericListHeaderAdapter
    private var watchListVideoAdapter: WatchListVideoAdapter
    fun onCreate(savedInstanceState: Bundle): Unit {
        super.onCreate(savedInstanceState)
        val inflate: ActivityWatchListBinding = ActivityWatchListBinding.inflate(getLayoutInflater())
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
        WatchListConfigurator.INSTANCE.configure(this)
        configureView()
    }
    fun configure(interactor: WatchListInteractorInput, router: WatchListRouterInput): Unit {
        interactor = interactor
        router = router
    }
    fun configureView(): Unit {
        val activityWatchListBinding: ActivityWatchListBinding = binding
        val watchListVideoAdapter: WatchListVideoAdapter = null
        if (activityWatchListBinding == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityWatchListBinding = null
        ViewCompat.setOnApplyWindowInsetsListener(activityWatchListBinding.videoRecyclerView, OnApplyWindowInsetsListener() {             override // androidx.core.view.OnApplyWindowInsetsListener
        WindowInsetsCompat onApplyWindowInsets(View view, WindowInsetsCompat windowInsetsCompat) {
        WindowInsetsCompat configureView$lambda$0
        configureView$lambda$0 = WatchListActivity.configureView$lambda$0(view, windowInsetsCompat)
        return configureView$lambda$0
        })
        val activityWatchListBinding2: ActivityWatchListBinding = binding
        if (activityWatchListBinding2 == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityWatchListBinding2 = null
        activityWatchListBinding2.videoRecyclerView.setItemAnimator(null)
        watchListVideoAdapter = WatchListVideoAdapter(Function1() {             override // kotlin.jvm.functions.Function1
        Object invoke(Object obj) {
        Unit configureView$lambda$1
        configureView$lambda$1 = WatchListActivity.configureView$lambda$1(WatchListActivity.this, (WatchPackItemVideo) obj)
        return configureView$lambda$1
        })
        watchListHeaderAdapter = GenericListHeaderAdapter(Function0() {             override // kotlin.jvm.functions.Function0
        Object invoke() {
        Unit configureView$lambda$2
        configureView$lambda$2 = WatchListActivity.configureView$lambda$2(WatchListActivity.this)
        return configureView$lambda$2
        })
        val activityWatchListBinding3: ActivityWatchListBinding = binding
        if (activityWatchListBinding3 == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityWatchListBinding3 = null
        val recyclerView: RecyclerView = activityWatchListBinding3.videoRecyclerView
        val adapterArr: Array<Adapter> = RecyclerView.Adapter[2]
        val genericListHeaderAdapter: GenericListHeaderAdapter = watchListHeaderAdapter
        if (genericListHeaderAdapter == null) {
        Intrinsics.throwUninitializedPropertyAccessException("watchListHeaderAdapter")
        genericListHeaderAdapter = null
        adapterArr[0] = genericListHeaderAdapter
        val watchListVideoAdapter2: WatchListVideoAdapter = watchListVideoAdapter
        if (watchListVideoAdapter2 == null) {
        Intrinsics.throwUninitializedPropertyAccessException("watchListVideoAdapter")
        } else {
        watchListVideoAdapter = watchListVideoAdapter2
        adapterArr[1] = watchListVideoAdapter
        recyclerView.setAdapter(ConcatAdapter((RecyclerView.Adapter<? extends RecyclerView.ViewHolder>[]) adapterArr))
    }
    private var insets2: Insets
    private var insets: return
    private var activityWatchListBinding: ActivityWatchListBinding
    private var watchListInteractorInput: WatchListInteractorInput
    private var videoRecyclerView: RecyclerView
    private var watchListInteractorInput2: WatchListInteractorInput
    private var watchListInteractorInput: WatchListInteractorInput
    fun onResume(): Unit {
        super.onResume()
        val watchListInteractorInput: WatchListInteractorInput = interactor
        if (watchListInteractorInput == null) {
        Intrinsics.throwUninitializedPropertyAccessException("interactor")
        watchListInteractorInput = null
        watchListInteractorInput.onResume()
    }
    fun close(): Unit {
        val watchListRouterInput: WatchListRouterInput = router
        if (watchListRouterInput == null) {
        Intrinsics.throwUninitializedPropertyAccessException("router")
        watchListRouterInput = null
        watchListRouterInput.close()
    }
    fun displayPaywall(): Unit {
        val watchListRouterInput: WatchListRouterInput = router
        if (watchListRouterInput == null) {
        Intrinsics.throwUninitializedPropertyAccessException("router")
        watchListRouterInput = null
        watchListRouterInput.openPaywall()
    }
    fun displayWinbackOffer(): Unit {
        val watchListRouterInput: WatchListRouterInput = router
        if (watchListRouterInput == null) {
        Intrinsics.throwUninitializedPropertyAccessException("router")
        watchListRouterInput = null
        watchListRouterInput.openWinbackOffer()
    }
    fun displayLoaderState(visible: Boolean): Unit {
        val activityWatchListBinding: ActivityWatchListBinding = binding
        if (activityWatchListBinding == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityWatchListBinding = null
        val loader: FrameLayout = activityWatchListBinding.loader
        Intrinsics.checkNotNullExpressionValue(loader, "loader")
        loader.setVisibility(visible ? 0 : 8)
    }
    fun displayLockedGiftContentHint(): Unit {
        val watchListRouterInput: WatchListRouterInput = router
        if (watchListRouterInput == null) {
        Intrinsics.throwUninitializedPropertyAccessException("router")
        watchListRouterInput = null
        watchListRouterInput.openLockedGiftContentHint()
    }
    fun displayVideoList(watchPackItem: WatchPackItem): Unit {
        String name
        val genericListHeaderAdapter: GenericListHeaderAdapter = watchListHeaderAdapter
        val watchListVideoAdapter: WatchListVideoAdapter = null
        if (genericListHeaderAdapter == null) {
        Intrinsics.throwUninitializedPropertyAccessException("watchListHeaderAdapter")
        genericListHeaderAdapter = null
        if (watchPackItem.getType() == WatchPackItemType.GIFTS) {
        name = getResources().getString(R.string.screen_watch_pack_prizes)
        } else {
        name = watchPackItem.getName()
        Intrinsics.checkNotNull(name)
        genericListHeaderAdapter.setTitleText(name)
        val activityWatchListBinding: ActivityWatchListBinding = binding
        if (activityWatchListBinding == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityWatchListBinding = null
        if (activityWatchListBinding.videoRecyclerView.getLayoutManager() == null) {
        if (watchPackItem.getCoverShape() == WatchPackItemCoverShape.ROUND) {
        val activityWatchListBinding2: ActivityWatchListBinding = binding
        if (activityWatchListBinding2 == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityWatchListBinding2 = null
        activityWatchListBinding2.videoRecyclerView.setLayoutManager(LinearLayoutManager(this))
        } else {
        val gridLayoutManager: GridLayoutManager = GridLayoutManager((Context) this, 3, 1, false)
        gridLayoutManager.setSpanSizeLookup(GridLayoutManager.SpanSizeLookup() {                     override // androidx.recyclerview.widget.GridLayoutManager.SpanSizeLookup
        int getSpanSize(int position) {
        val position: return == 0 ? 3 : 1
        })
        val activityWatchListBinding3: ActivityWatchListBinding = binding
        if (activityWatchListBinding3 == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityWatchListBinding3 = null
        activityWatchListBinding3.videoRecyclerView.setLayoutManager(gridLayoutManager)
        val watchListVideoAdapter2: WatchListVideoAdapter = watchListVideoAdapter
        if (watchListVideoAdapter2 == null) {
        Intrinsics.throwUninitializedPropertyAccessException("watchListVideoAdapter")
        } else {
        watchListVideoAdapter = watchListVideoAdapter2
        watchListVideoAdapter.submitList(watchPackItem.getVideos())
    }
    fun displayTipsActivity(tipId: Int): Unit {
        val watchListRouterInput: WatchListRouterInput = router
        if (watchListRouterInput == null) {
        Intrinsics.throwUninitializedPropertyAccessException("router")
        watchListRouterInput = null
        watchListRouterInput.openTipsActivity(tipId)
    }
}
