package com.lolaspeak.lolaspeak.modules.youtubelist.activity

import android.content.res.Resources
import android.os.Bundle
import android.view.View
import android.widget.FrameLayout
import androidx.core.graphics.Insets
import androidx.core.view.OnApplyWindowInsetsListener
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.ConcatAdapter
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.lolaspeak.lolaspeak.R
import com.lolaspeak.lolaspeak.components.GenericListHeaderAdapter
import com.lolaspeak.lolaspeak.components.LocalizedActivity
import com.lolaspeak.lolaspeak.databinding.ActivityYoutubeListBinding
import com.lolaspeak.lolaspeak.extensions.ResourcesExtKt
import com.lolaspeak.lolaspeak.extensions.ViewExtKt
import com.lolaspeak.lolaspeak.modules.youtubelist.YoutubeListConfigurator
import com.lolaspeak.lolaspeak.modules.youtubelist.adapters.YoutubeListVideoAdapter
import com.lolaspeak.lolaspeak.modules.youtubelist.interactor.YoutubeListInteractorInput
import com.lolaspeak.lolaspeak.modules.youtubelist.router.YoutubeListRouterInput
import com.lolaspeak.lolaspeak.networking.model.youtubevideo.YoutubeVideo
import com.r0adkll.slidr.Slidr
import java.util.List
import kotlin.Unit
import kotlin.jvm.functions.Function0
import kotlin.jvm.functions.Function1
class YoutubeListActivity : LocalizedActivity implements YoutubeListActivityInput {
    private var xi: ,
    private var interactor: YoutubeListInteractorInput
    private var router: YoutubeListRouterInput
    private var youtubeListVideoAdapter: YoutubeListVideoAdapter
    fun onCreate(savedInstanceState: Bundle): Unit {
        super.onCreate(savedInstanceState)
        val inflate: ActivityYoutubeListBinding = ActivityYoutubeListBinding.inflate(getLayoutInflater())
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)")
        binding = inflate
        val youtubeListInteractorInput: YoutubeListInteractorInput = null
        if (inflate == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        inflate = null
        setContentView(inflate.getRoot())
        val resources: Resources = getResources()
        Intrinsics.checkNotNullExpressionValue(resources, "getResources(...)")
        if (!ResourcesExtKt.isRtl(resources)) {
        Slidr.attach(this)
        YoutubeListConfigurator.INSTANCE.configure(this)
        configureView()
        val youtubeListInteractorInput2: YoutubeListInteractorInput = interactor
        if (youtubeListInteractorInput2 == null) {
        Intrinsics.throwUninitializedPropertyAccessException("interactor")
        } else {
        youtubeListInteractorInput = youtubeListInteractorInput2
        youtubeListInteractorInput.initialize()
    }
    fun configure(interactor: YoutubeListInteractorInput, router: YoutubeListRouterInput): Unit {
        interactor = interactor
        router = router
    }
    fun configureView(): Unit {
        val activityYoutubeListBinding: ActivityYoutubeListBinding = binding
        val youtubeListVideoAdapter: YoutubeListVideoAdapter = null
        if (activityYoutubeListBinding == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityYoutubeListBinding = null
        ViewCompat.setOnApplyWindowInsetsListener(activityYoutubeListBinding.videoRecyclerView, OnApplyWindowInsetsListener() {             override // androidx.core.view.OnApplyWindowInsetsListener
        WindowInsetsCompat onApplyWindowInsets(View view, WindowInsetsCompat windowInsetsCompat) {
        WindowInsetsCompat configureView$lambda$0
        configureView$lambda$0 = YoutubeListActivity.configureView$lambda$0(view, windowInsetsCompat)
        return configureView$lambda$0
        })
        val activityYoutubeListBinding2: ActivityYoutubeListBinding = binding
        if (activityYoutubeListBinding2 == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityYoutubeListBinding2 = null
        activityYoutubeListBinding2.videoRecyclerView.setLayoutManager(LinearLayoutManager(this))
        youtubeListVideoAdapter = YoutubeListVideoAdapter(Function1() {             override // kotlin.jvm.functions.Function1
        Object invoke(Object obj) {
        Unit configureView$lambda$1
        configureView$lambda$1 = YoutubeListActivity.configureView$lambda$1(YoutubeListActivity.this, (YoutubeVideo) obj)
        return configureView$lambda$1
        })
        val genericListHeaderAdapter: GenericListHeaderAdapter = GenericListHeaderAdapter(Function0() {             override // kotlin.jvm.functions.Function0
        Object invoke() {
        Unit configureView$lambda$2
        configureView$lambda$2 = YoutubeListActivity.configureView$lambda$2(YoutubeListActivity.this)
        return configureView$lambda$2
        })
        val string: String = getString(R.string.screen_watch_youtube_playlist_title)
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)")
        genericListHeaderAdapter.setTitleText(string)
        val activityYoutubeListBinding3: ActivityYoutubeListBinding = binding
        if (activityYoutubeListBinding3 == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityYoutubeListBinding3 = null
        val recyclerView: RecyclerView = activityYoutubeListBinding3.videoRecyclerView
        val adapterArr: Array<Adapter> = RecyclerView.Adapter[2]
        adapterArr[0] = genericListHeaderAdapter
        val youtubeListVideoAdapter2: YoutubeListVideoAdapter = youtubeListVideoAdapter
        if (youtubeListVideoAdapter2 == null) {
        Intrinsics.throwUninitializedPropertyAccessException("youtubeListVideoAdapter")
        } else {
        youtubeListVideoAdapter = youtubeListVideoAdapter2
        adapterArr[1] = youtubeListVideoAdapter
        recyclerView.setAdapter(ConcatAdapter((RecyclerView.Adapter<? extends RecyclerView.ViewHolder>[]) adapterArr))
    }
    private var insets2: Insets
    private var insets: return
    private var activityYoutubeListBinding: ActivityYoutubeListBinding
    private var youtubeListInteractorInput: YoutubeListInteractorInput
    private var videoRecyclerView: RecyclerView
    private var youtubeListInteractorInput2: YoutubeListInteractorInput
    private var youtubeListInteractorInput: YoutubeListInteractorInput
    fun close(): Unit {
        val youtubeListRouterInput: YoutubeListRouterInput = router
        if (youtubeListRouterInput == null) {
        Intrinsics.throwUninitializedPropertyAccessException("router")
        youtubeListRouterInput = null
        youtubeListRouterInput.close()
    }
    fun displayLoaderState(visible: Boolean): Unit {
        val activityYoutubeListBinding: ActivityYoutubeListBinding = binding
        if (activityYoutubeListBinding == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityYoutubeListBinding = null
        val loader: FrameLayout = activityYoutubeListBinding.loader
        Intrinsics.checkNotNullExpressionValue(loader, "loader")
        loader.setVisibility(visible ? 0 : 8)
    }
    fun displayVideoList(items: List<YoutubeVideo>): Unit {
        val youtubeListVideoAdapter: YoutubeListVideoAdapter = youtubeListVideoAdapter
        if (youtubeListVideoAdapter == null) {
        Intrinsics.throwUninitializedPropertyAccessException("youtubeListVideoAdapter")
        youtubeListVideoAdapter = null
        youtubeListVideoAdapter.submitList(items)
    }
    fun displayYoutubeVideo(youtubeVideo: YoutubeVideo): Unit {
        val youtubeListRouterInput: YoutubeListRouterInput = router
        if (youtubeListRouterInput == null) {
        Intrinsics.throwUninitializedPropertyAccessException("router")
        youtubeListRouterInput = null
        youtubeListRouterInput.openYoutubeVideo(youtubeVideo)
    }
}
