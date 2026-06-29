package com.lolaspeak.lolaspeak.modules.watch.fragment

import android.content.Context
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.FrameLayout
import androidx.core.graphics.Insets
import androidx.core.view.OnApplyWindowInsetsListener
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.ConcatAdapter
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.facebook.appevents.internal.ViewHierarchyConstants
import com.google.android.material.progressindicator.CircularProgressIndicator
import com.google.firebase.analytics.FirebaseAnalytics
import com.lolaspeak.lolaspeak.components.EdgeToEdgeConstraintLayout
import com.lolaspeak.lolaspeak.databinding.FragmentWatchBinding
import com.lolaspeak.lolaspeak.extensions.ViewExtKt
import com.lolaspeak.lolaspeak.helpers.UIHelper
import com.lolaspeak.lolaspeak.modules.achievement.model.AchievementItem
import com.lolaspeak.lolaspeak.modules.leaderboardresult.model.LeaderboardResultData
import com.lolaspeak.lolaspeak.modules.main.components.BadgesAwareComponent
import com.lolaspeak.lolaspeak.modules.paywall.model.PaywallType
import com.lolaspeak.lolaspeak.modules.watch.WatchConfigurator
import com.lolaspeak.lolaspeak.modules.watch.adapters.WatchPackHeaderAdapter
import com.lolaspeak.lolaspeak.modules.watch.adapters.WatchPackItemAdapter
import com.lolaspeak.lolaspeak.modules.watch.interactor.WatchInteractorInput
import com.lolaspeak.lolaspeak.modules.watch.model.WatchPackItem
import com.lolaspeak.lolaspeak.modules.watch.model.WatchPackItemVideo
import com.lolaspeak.lolaspeak.modules.watch.router.WatchRouterInput
import com.lolaspeak.lolaspeak.networking.model.streak.StreakProgress
import com.lolaspeak.lolaspeak.networking.model.watchpacks.RecommendedWatchVideo
import com.lolaspeak.lolaspeak.networking.model.youtubevideo.YoutubeVideo
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.model.Source
import java.util.List
import kotlin.Unit
import kotlin.jvm.functions.Function0
import kotlin.jvm.functions.Function1
import kotlin.jvm.functions.Function2
class WatchFragment : Fragment implements WatchFragmentInput, BadgesAwareComponent {
    private var k: ,
    private var interactor: WatchInteractorInput
    private var router: WatchRouterInput
    private var watchPackHeaderAdapter: WatchPackHeaderAdapter
    private var watchPackItemAdapter: WatchPackItemAdapter
    fun onCreate(savedInstanceState: Bundle): Unit {
        super.onCreate(savedInstanceState)
    }
    fun onCreateView(inflater: LayoutInflater, container: ViewGroup, savedInstanceState: Bundle): View {
        val inflate: FragmentWatchBinding = FragmentWatchBinding.inflate(inflater, container, false)
        binding = inflate
        Intrinsics.checkNotNull(inflate)
        val root: FrameLayout = inflate.getRoot()
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)")
        return root
    }
    fun onViewCreated(view: View, savedInstanceState: Bundle): Unit {
        super.onViewCreated(view, savedInstanceState)
        WatchConfigurator.INSTANCE.configure(this)
        configureView()
    }
    fun configureView(): Unit {
        val FragmentWatchBinding fragmentWatchBinding
        val context: Context = getContext()
        if (context == null || (fragmentWatchBinding = binding) == null) {
        return
        ViewCompat.setOnApplyWindowInsetsListener(fragmentWatchBinding.getRoot(), OnApplyWindowInsetsListener() {             override // androidx.core.view.OnApplyWindowInsetsListener
        WindowInsetsCompat onApplyWindowInsets(View view, WindowInsetsCompat windowInsetsCompat) {
        WindowInsetsCompat configureView$lambda$0$0
        configureView$lambda$0$0 = WatchFragment.configureView$lambda$0$0(context, fragmentWatchBinding, view, windowInsetsCompat)
        return configureView$lambda$0$0
        })
        val watchPackItemAdapter: WatchPackItemAdapter = null
        fragmentWatchBinding.watchRecycleView.setItemAnimator(null)
        fragmentWatchBinding.watchRecycleView.setLayoutManager(LinearLayoutManager(context))
        watchPackItemAdapter = WatchPackItemAdapter(Function2() {             override // kotlin.jvm.functions.Function2
        Object invoke(Object obj, Object obj2) {
        Unit configureView$lambda$0$1
        configureView$lambda$0$1 = WatchFragment.configureView$lambda$0$1(FragmentWatchBinding.this, this, ((Integer) obj).intValue(), (String) obj2)
        return configureView$lambda$0$1
        }, Function1() {             override // kotlin.jvm.functions.Function1
        Object invoke(Object obj) {
        Unit configureView$lambda$0$2
        configureView$lambda$0$2 = WatchFragment.configureView$lambda$0$2(FragmentWatchBinding.this, this, (WatchPackItemVideo) obj)
        return configureView$lambda$0$2
        }, Function0() {             override // kotlin.jvm.functions.Function0
        Object invoke() {
        Unit configureView$lambda$0$3
        configureView$lambda$0$3 = WatchFragment.configureView$lambda$0$3(FragmentWatchBinding.this, this)
        return configureView$lambda$0$3
        }, Function1() {             override // kotlin.jvm.functions.Function1
        Object invoke(Object obj) {
        Unit configureView$lambda$0$4
        configureView$lambda$0$4 = WatchFragment.configureView$lambda$0$4(FragmentWatchBinding.this, this, (YoutubeVideo) obj)
        return configureView$lambda$0$4
        })
        watchPackHeaderAdapter = WatchPackHeaderAdapter(getActivity(), Function1() {             override // kotlin.jvm.functions.Function1
        Object invoke(Object obj) {
        Unit configureView$lambda$0$5
        configureView$lambda$0$5 = WatchFragment.configureView$lambda$0$5(WatchFragment.this, (RecommendedWatchVideo) obj)
        return configureView$lambda$0$5
        }, Function0() {             override // kotlin.jvm.functions.Function0
        Object invoke() {
        Unit configureView$lambda$0$6
        configureView$lambda$0$6 = WatchFragment.configureView$lambda$0$6(WatchFragment.this)
        return configureView$lambda$0$6
        }, Function0() {             override // kotlin.jvm.functions.Function0
        Object invoke() {
        Unit configureView$lambda$0$7
        configureView$lambda$0$7 = WatchFragment.configureView$lambda$0$7(WatchFragment.this)
        return configureView$lambda$0$7
        }, Function0() {             override // kotlin.jvm.functions.Function0
        Object invoke() {
        Unit configureView$lambda$0$8
        configureView$lambda$0$8 = WatchFragment.configureView$lambda$0$8(WatchFragment.this)
        return configureView$lambda$0$8
        })
        val recyclerView: RecyclerView = fragmentWatchBinding.watchRecycleView
        val adapterArr: Array<Adapter> = RecyclerView.Adapter[2]
        adapterArr[0] = watchPackHeaderAdapter
        val watchPackItemAdapter2: WatchPackItemAdapter = watchPackItemAdapter
        if (watchPackItemAdapter2 == null) {
        Intrinsics.throwUninitializedPropertyAccessException("watchPackItemAdapter")
        } else {
        watchPackItemAdapter = watchPackItemAdapter2
        adapterArr[1] = watchPackItemAdapter
        recyclerView.setAdapter(ConcatAdapter((RecyclerView.Adapter<? extends RecyclerView.ViewHolder>[]) adapterArr))
    }
    private var insets2: Insets
    private var dip2px: Int
    private var watchRecycleView: RecyclerView
    private var recyclerView: RecyclerView
    private var insets: return
    private var watchRecycleView: RecyclerView
    private var watchInteractorInput: WatchInteractorInput
    private var watchRecycleView: RecyclerView
    private var watchInteractorInput: WatchInteractorInput
    private var watchRecycleView: RecyclerView
    private var watchInteractorInput: WatchInteractorInput
    private var watchRecycleView: RecyclerView
    private var watchInteractorInput: WatchInteractorInput
    private var watchInteractorInput: WatchInteractorInput
    private var watchInteractorInput: WatchInteractorInput
    private var watchInteractorInput: WatchInteractorInput
    private var watchInteractorInput: WatchInteractorInput
    fun configure(interactor: WatchInteractorInput, router: WatchRouterInput): Unit {
        interactor = interactor
        router = router
    }
    fun displayLoaderState(visible: Boolean): Unit {
        CircularProgressIndicator circularProgressIndicator
        EdgeToEdgeConstraintLayout edgeToEdgeConstraintLayout
        val fragmentWatchBinding: FragmentWatchBinding = binding
        if (fragmentWatchBinding != null && (edgeToEdgeConstraintLayout = fragmentWatchBinding.loader) != null) {
        edgeToEdgeConstraintLayout.setVisibility(visible ? 0 : 8)
        val fragmentWatchBinding2: FragmentWatchBinding = binding
        if (fragmentWatchBinding2 == null || (circularProgressIndicator = fragmentWatchBinding2.loaderProgress) == null) {
        return
        circularProgressIndicator.setIndeterminate(visible)
    }
    fun displayWatchList(watchPackItems: List<WatchPackItem>, recommendedWatchVideos: List<RecommendedWatchVideo>): Unit {
        val watchPackItemAdapter: WatchPackItemAdapter = watchPackItemAdapter
        if (watchPackItemAdapter == null) {
        Intrinsics.throwUninitializedPropertyAccessException("watchPackItemAdapter")
        watchPackItemAdapter = null
        watchPackItemAdapter.submitList(watchPackItems)
        val watchPackHeaderAdapter: WatchPackHeaderAdapter = watchPackHeaderAdapter
        if (watchPackHeaderAdapter != null) {
        watchPackHeaderAdapter.setRecommendedVideos(recommendedWatchVideos)
    }
    fun displayWatchVideo(tipId: Int): Unit {
        val watchRouterInput: WatchRouterInput = router
        if (watchRouterInput == null) {
        Intrinsics.throwUninitializedPropertyAccessException("router")
        watchRouterInput = null
        watchRouterInput.openWatchVideo(tipId)
    }
    fun displayWatchPack(watchPackId: Int): Unit {
        val watchRouterInput: WatchRouterInput = router
        if (watchRouterInput == null) {
        Intrinsics.throwUninitializedPropertyAccessException("router")
        watchRouterInput = null
        watchRouterInput.openWatchPack(watchPackId)
    }
    fun displayYoutubeVideo(youtubeVideo: YoutubeVideo): Unit {
        val watchRouterInput: WatchRouterInput = router
        if (watchRouterInput == null) {
        Intrinsics.throwUninitializedPropertyAccessException("router")
        watchRouterInput = null
        watchRouterInput.openYoutubeVideo(youtubeVideo)
    }
    fun displayYoutubePack(): Unit {
        val watchRouterInput: WatchRouterInput = router
        if (watchRouterInput == null) {
        Intrinsics.throwUninitializedPropertyAccessException("router")
        watchRouterInput = null
        watchRouterInput.openYoutubePack()
    }
    fun displayRecent(): Unit {
        val watchRouterInput: WatchRouterInput = router
        if (watchRouterInput == null) {
        Intrinsics.throwUninitializedPropertyAccessException("router")
        watchRouterInput = null
        watchRouterInput.openRecent()
    }
    fun displayInbox(): Unit {
        val watchRouterInput: WatchRouterInput = router
        if (watchRouterInput == null) {
        Intrinsics.throwUninitializedPropertyAccessException("router")
        watchRouterInput = null
        watchRouterInput.openInbox()
    }
    fun displayAchievement(achievement: AchievementItem): Unit {
        val watchRouterInput: WatchRouterInput = router
        if (watchRouterInput == null) {
        Intrinsics.throwUninitializedPropertyAccessException("router")
        watchRouterInput = null
        watchRouterInput.openAchievement(achievement)
    }
    fun displayLockedGiftContentHint(): Unit {
        val watchRouterInput: WatchRouterInput = router
        if (watchRouterInput == null) {
        Intrinsics.throwUninitializedPropertyAccessException("router")
        watchRouterInput = null
        watchRouterInput.openLockedGiftContentHint()
    }
    fun displayStreakDayCompleted(streakProgress: StreakProgress): Unit {
        val watchRouterInput: WatchRouterInput = router
        if (watchRouterInput == null) {
        Intrinsics.throwUninitializedPropertyAccessException("router")
        watchRouterInput = null
        watchRouterInput.openStreakDayCompleted(streakProgress)
    }
    fun scrollToTop(): Unit {
        RecyclerView recyclerView
        val fragmentWatchBinding: FragmentWatchBinding = binding
        if (fragmentWatchBinding == null || (recyclerView = fragmentWatchBinding.watchRecycleView) == null) {
        return
        recyclerView.smoothScrollToPosition(0)
    }
    fun displayProfile(): Unit {
        val watchRouterInput: WatchRouterInput = router
        if (watchRouterInput == null) {
        Intrinsics.throwUninitializedPropertyAccessException("router")
        watchRouterInput = null
        watchRouterInput.openProfile()
    }
    fun displayLeaderboardResult(data: LeaderboardResultData): Unit {
        val watchRouterInput: WatchRouterInput = router
        if (watchRouterInput == null) {
        Intrinsics.throwUninitializedPropertyAccessException("router")
        watchRouterInput = null
        watchRouterInput.openLeaderboardResult(data)
    }
    fun displayGiftPurchaseScreen(): Unit {
        val watchRouterInput: WatchRouterInput = router
        if (watchRouterInput == null) {
        Intrinsics.throwUninitializedPropertyAccessException("router")
        watchRouterInput = null
        watchRouterInput.openGiftPurchaseScreen()
    }
    fun onResume(): Unit {
        super.onResume()
        val watchPackHeaderAdapter: WatchPackHeaderAdapter = watchPackHeaderAdapter
        if (watchPackHeaderAdapter != null) {
        watchPackHeaderAdapter.onResume()
        val watchInteractorInput: WatchInteractorInput = interactor
        if (watchInteractorInput == null) {
        Intrinsics.throwUninitializedPropertyAccessException("interactor")
        watchInteractorInput = null
        watchInteractorInput.onResume()
    }
    fun onPause(): Unit {
        super.onPause()
        val watchPackHeaderAdapter: WatchPackHeaderAdapter = watchPackHeaderAdapter
        if (watchPackHeaderAdapter != null) {
        watchPackHeaderAdapter.onPause()
    }
    fun displayPaywall(source: Source): Unit {
        val watchRouterInput: WatchRouterInput = router
        if (watchRouterInput == null) {
        Intrinsics.throwUninitializedPropertyAccessException("router")
        watchRouterInput = null
        watchRouterInput.openPaywall(source)
    }
    fun onDestroy(): Unit {
        super.onDestroy()
        val watchPackHeaderAdapter: WatchPackHeaderAdapter = watchPackHeaderAdapter
        if (watchPackHeaderAdapter != null) {
        watchPackHeaderAdapter.releasePlayer()
    }
    fun showPaywallBadge(currentPaywallType: PaywallType, trialAvailable: Boolean, expirationMillis: Long, discount: Int): Unit {
        val watchPackHeaderAdapter: WatchPackHeaderAdapter = watchPackHeaderAdapter
        if (watchPackHeaderAdapter != null) {
        watchPackHeaderAdapter.showPaywallBadge(currentPaywallType, trialAvailable, expirationMillis, discount)
    }
    fun updatePaywallBadgeTimer(hours: String, minutes: String, seconds: String, warning: Boolean): Unit {
        val watchPackHeaderAdapter: WatchPackHeaderAdapter = watchPackHeaderAdapter
        if (watchPackHeaderAdapter != null) {
        watchPackHeaderAdapter.updatePaywallBadgeTimer(hours, minutes, seconds, warning)
    }
    fun hidePaywallBadge(): Unit {
        val watchPackHeaderAdapter: WatchPackHeaderAdapter = watchPackHeaderAdapter
        if (watchPackHeaderAdapter != null) {
        watchPackHeaderAdapter.hidePaywallBadge()
    }
    fun showGiftBadge(image: String, text: String): Unit {
        val watchPackHeaderAdapter: WatchPackHeaderAdapter = watchPackHeaderAdapter
        if (watchPackHeaderAdapter != null) {
        watchPackHeaderAdapter.showGiftBadge(image, text)
    }
    fun hideGiftBadge(): Unit {
        val watchPackHeaderAdapter: WatchPackHeaderAdapter = watchPackHeaderAdapter
        if (watchPackHeaderAdapter != null) {
        watchPackHeaderAdapter.hideGiftBadge()
    }
}
