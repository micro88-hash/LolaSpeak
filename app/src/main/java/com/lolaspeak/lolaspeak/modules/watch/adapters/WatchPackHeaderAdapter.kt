package com.lolaspeak.lolaspeak.modules.watch.adapters

import android.content.Context
import android.net.Uri
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import androidx.constraintlayout.widget.ConstraintLayout
import androidx.core.graphics.Insets
import androidx.core.view.OnApplyWindowInsetsListener
import androidx.core.view.ViewCompat
import androidx.core.view.ViewGroupKt
import androidx.core.view.WindowInsetsCompat
import androidx.media3.common.MediaItem
import androidx.media3.common.Player
import androidx.media3.exoplayer.ExoPlayer
import androidx.recyclerview.widget.RecyclerView
import androidx.viewpager.widget.ViewPager
import com.asksira.loopingviewpager.LoopingViewPager
import com.google.android.material.tabs.TabLayout
import com.google.firebase.analytics.FirebaseAnalytics
import com.lolaspeak.lolaspeak.R
import com.lolaspeak.lolaspeak.components.NestedScrollableHost
import com.lolaspeak.lolaspeak.databinding.RecommendedWatchVideoItemBinding
import com.lolaspeak.lolaspeak.databinding.WatchRecyclerHeaderBinding
import com.lolaspeak.lolaspeak.extensions.ContextExtKt
import com.lolaspeak.lolaspeak.extensions.ViewExtKt
import com.lolaspeak.lolaspeak.helpers.UIHelper
import com.lolaspeak.lolaspeak.modules.main.components.BadgesAwareComponent
import com.lolaspeak.lolaspeak.modules.main.components.PaywallBadge
import com.lolaspeak.lolaspeak.modules.paywall.model.PaywallType
import com.lolaspeak.lolaspeak.modules.watch.adapters.WatchPackHeaderAdapter
import com.lolaspeak.lolaspeak.networking.model.watchpacks.RecommendedWatchVideo
import java.util.Comparator
import java.util.Iterator
import java.util.List
import kotlin.Unit
import kotlin.collections.CollectionsKt
import kotlin.comparisons.ComparisonsKt
import kotlin.jvm.functions.Function0
import kotlin.jvm.functions.Function1
import kotlin.math.MathKt
import kotlin.sequences.SequencesKt
class WatchPackHeaderAdapter {
    private var k: ,
    private var headerBinding: WatchRecyclerHeaderBinding
    private val onGiftBadgeClicked: Function0<Unit>
    private val onPaywallBadgeClicked: Function0<Unit>
    private val onProfileClicked: Function0<Unit>
    private var onStartClicked: Unit>
    private var player: ExoPlayer
    private var recommendedVideosAdapter: RecommendedVideosAdapter
    fun getItemCount(): Int {
        return 1
    }
    fun onBindViewHolder(holder: ViewHolder, position: Int): Unit {
    }
    fun WatchPackHeaderAdapter(context: Context, onStartClicked: Function1<RecommendedWatchVideo, Unit>, onProfileClicked: Function0<Unit>, onPaywallBadgeClicked: Function0<Unit>, onGiftBadgeClicked: Function0<Unit>): public {
        context = context
        onStartClicked = onStartClicked
        onProfileClicked = onProfileClicked
        onPaywallBadgeClicked = onPaywallBadgeClicked
        onGiftBadgeClicked = onGiftBadgeClicked
        if (context != null) {
        val build: ExoPlayer = ExoPlayer.Builder(context).build()
        player = build
        if (build != null) {
        build.setRepeatMode(1)
        val exoPlayer: ExoPlayer = player
        if (exoPlayer != null) {
        exoPlayer.setVolume(0.0f)
        val exoPlayer2: ExoPlayer = player
        if (exoPlayer2 != null) {
        exoPlayer2.addListener(Player.Listener() {                     override // androidx.media3.common.Player.Listener
        void onIsPlayingChanged(boolean isPlaying) {
        WatchRecyclerHeaderBinding watchRecyclerHeaderBinding
        LoopingViewPager loopingViewPager
        View view
        if (!isPlaying || (watchRecyclerHeaderBinding = WatchPackHeaderAdapter.headerBinding) == null || (loopingViewPager = watchRecyclerHeaderBinding.recommendedVideosPager) == null || (view = (View) getOrNull(sortedWith(SequencesKt.toList(ViewGroupKt.getChildren(loopingViewPager)), Comparator() {                             /* JADX WARN: Multi-variable type inference failed */
        override // java.util.Comparator
        int compare(T t, T t2) {
        return ComparisonsKt.compareValues(Float.valueOf(((View) t).getX()), Float.valueOf(((View) t2).getX()))
        }), loopingViewPager.getCurrentItem())) == null) {
        return
        RecommendedWatchVideoItemBinding.bind(view).videoTexture.setVisibility(0)
        })
    }
    fun setRecommendedVideos(recommendedVideos: List<RecommendedWatchVideo>): Unit {
        WatchRecyclerHeaderBinding watchRecyclerHeaderBinding
        TabLayout tabLayout
        int i
        LoopingViewPager loopingViewPager
        LoopingViewPager loopingViewPager2
        WatchRecyclerHeaderBinding watchRecyclerHeaderBinding2
        LoopingViewPager loopingViewPager3
        LoopingViewPager loopingViewPager4
        val recommendedVideosAdapter: RecommendedVideosAdapter = recommendedVideosAdapter
        if (Intrinsics.areEqual(recommendedVideosAdapter != null ? recommendedVideosAdapter.getItemList() : null, recommendedVideos)) {
        return
        val watchRecyclerHeaderBinding3: WatchRecyclerHeaderBinding = headerBinding
        if (watchRecyclerHeaderBinding3 != null && (loopingViewPager4 = watchRecyclerHeaderBinding3.recommendedVideosPager) != null) {
        loopingViewPager4.setOffscreenPageLimit(recommendedVideos.size() + 1)
        val recommendedVideosAdapter2: RecommendedVideosAdapter = recommendedVideosAdapter
        if (recommendedVideosAdapter2 != null) {
        recommendedVideosAdapter2.setItemList(recommendedVideos)
        val watchRecyclerHeaderBinding4: WatchRecyclerHeaderBinding = headerBinding
        if (watchRecyclerHeaderBinding4 != null && (loopingViewPager2 = watchRecyclerHeaderBinding4.recommendedVideosPager) != null && loopingViewPager2.getCurrentItem() == 0 && (watchRecyclerHeaderBinding2 = headerBinding) != null && (loopingViewPager3 = watchRecyclerHeaderBinding2.recommendedVideosPager) != null) {
        loopingViewPager3.setCurrentItem(1)
        val watchRecyclerHeaderBinding5: WatchRecyclerHeaderBinding = headerBinding
        if (watchRecyclerHeaderBinding5 != null && (loopingViewPager = watchRecyclerHeaderBinding5.recommendedVideosPager) != null) {
        loopingViewPager.post(Runnable() {                 override // java.lang.Runnable
        void run() {
        WatchPackHeaderAdapter.setRecommendedVideos$lambda$0(WatchPackHeaderAdapter.this)
        })
        if (context == null || (watchRecyclerHeaderBinding = headerBinding) == null || (tabLayout = watchRecyclerHeaderBinding.tabLayout) == null) {
        return
        val tabCount: Int = tabLayout.getTabCount() - 1
        for (int i2 = 1 i2 < tabCount i2++) {
        val recommendedWatchVideo: RecommendedWatchVideo = (RecommendedWatchVideo) getOrNull(recommendedVideos, i2 - 1)
        if (recommendedWatchVideo != null) {
        val dip2px: Int = UIHelper.dip2px(context, 12.0f)
        val imageView: ImageView = ImageView(context)
        imageView.setLayoutParams(ViewGroup.LayoutParams(dip2px, dip2px))
        if (recommendedWatchVideo.getViewed()) {
        i = R.drawable.recommended_video_completed_selector
        } else {
        i = R.drawable.recommended_video_incompleted_selector
        imageView.setImageResource(i)
        val tabAt: Tab = tabLayout.getTabAt(i2)
        if (tabAt != null) {
        tabAt.setCustomView(imageView)
    }
    fun WatchHeaderViewHolder(watchPackHeaderAdapter: WatchPackHeaderAdapter, binding: WatchRecyclerHeaderBinding): public {
        super(binding.getRoot())
        this$0 = watchPackHeaderAdapter
        if (watchPackHeaderAdapter.context != null) {
        watchPackHeaderAdapter.headerBinding = binding
        ViewCompat.setOnApplyWindowInsetsListener(binding.getRoot(), OnApplyWindowInsetsListener() {                     override // androidx.core.view.OnApplyWindowInsetsListener
        WindowInsetsCompat onApplyWindowInsets(View view, WindowInsetsCompat windowInsetsCompat) {
        return WatchPackHeaderAdapter.WatchHeaderViewHolder.lambda$0$0(view, windowInsetsCompat)
        })
        binding.paywallBadge.setOnClickListener(View.OnClickListener() {                     override // android.view.View.OnClickListener
        void onClick(View view) {
        WatchPackHeaderAdapter.WatchHeaderViewHolder.lambda$0$1(WatchPackHeaderAdapter.this, view)
        })
        binding.giftBadge.setOnClickListener(View.OnClickListener() {                     override // android.view.View.OnClickListener
        void onClick(View view) {
        WatchPackHeaderAdapter.WatchHeaderViewHolder.lambda$0$2(WatchPackHeaderAdapter.this, view)
        })
        binding.profileButton.setOnClickListener(View.OnClickListener() {                     override // android.view.View.OnClickListener
        void onClick(View view) {
        WatchPackHeaderAdapter.WatchHeaderViewHolder.lambda$0$3(WatchPackHeaderAdapter.this, view)
        })
        val recommendedVideosContainer: NestedScrollableHost = binding.recommendedVideosContainer
        Intrinsics.checkNotNullExpressionValue(recommendedVideosContainer, "recommendedVideosContainer")
        val nestedScrollableHost: NestedScrollableHost = recommendedVideosContainer
        val layoutParams: LayoutParams = nestedScrollableHost.getLayoutParams()
        if (layoutParams != null) {
        val layoutParams2: LayoutParams = (ConstraintLayout.LayoutParams) layoutParams
        layoutParams2.height = MathKt.roundToInt(ContextExtKt.getFullScreenSize(watchPackHeaderAdapter.context).getWidth() * 1.25d)
        nestedScrollableHost.setLayoutParams(layoutParams2)
        binding.recommendedVideosPager.addOnPageChangeListener(ViewPager.OnPageChangeListener() {                         private boolean isFirstLoad = true
        override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        void onPageScrollStateChanged(int state) {
        override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        void onPageScrolled(int position, float positionOffset, int positionOffsetPixels) {
        override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        void onPageSelected(int position) {
        if (!isFirstLoad) {
        val recommendedVideosPager: LoopingViewPager = WatchRecyclerHeaderBinding.recommendedVideosPager
        Intrinsics.checkNotNullExpressionValue(recommendedVideosPager, "recommendedVideosPager")
        ViewExtKt.performHapticFeedback(recommendedVideosPager)
        } else {
        isFirstLoad = false
        watchPackHeaderAdapter.stopVideo()
        watchPackHeaderAdapter.resumeCurrentVideo()
        })
        watchPackHeaderAdapter.recommendedVideosAdapter = RecommendedVideosAdapter(emptyList(), Function1() {                         override // kotlin.jvm.functions.Function1
        Object invoke(Object obj) {
        return WatchPackHeaderAdapter.WatchHeaderViewHolder.lambda$0$5(WatchRecyclerHeaderBinding.this, watchPackHeaderAdapter, (RecommendedWatchVideo) obj)
        })
        binding.recommendedVideosPager.setAdapter(watchPackHeaderAdapter.recommendedVideosAdapter)
        binding.tabLayout.setupWithViewPager(binding.recommendedVideosPager)
        return
        throw NullPointerException("null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams")
    }
    private var insets2: Insets
    private var insets: return
    private var recommendedVideosPager: LoopingViewPager
    fun onPause(): Unit {
        stopVideo()
    }
    fun onResume(): Unit {
        resumeCurrentVideo()
    }
    fun stopVideo(): Unit {
        LoopingViewPager loopingViewPager
        val exoPlayer: ExoPlayer = player
        if (exoPlayer != null) {
        exoPlayer.clearVideoSurface()
        val exoPlayer2: ExoPlayer = player
        if (exoPlayer2 != null) {
        exoPlayer2.stop()
        val watchRecyclerHeaderBinding: WatchRecyclerHeaderBinding = headerBinding
        if (watchRecyclerHeaderBinding == null || (loopingViewPager = watchRecyclerHeaderBinding.recommendedVideosPager) == null) {
        return
        val it: Iterator<View> = ViewGroupKt.getChildren(loopingViewPager).iterator()
        while (it.hasNext()) {
        RecommendedWatchVideoItemBinding.bind(it.next()).videoTexture.setVisibility(8)
    }
    fun resumeCurrentVideo(): Unit {
        LoopingViewPager loopingViewPager
        String coverVideo
        List<RecommendedWatchVideo> itemList
        val watchRecyclerHeaderBinding: WatchRecyclerHeaderBinding = headerBinding
        if (watchRecyclerHeaderBinding == null || (loopingViewPager = watchRecyclerHeaderBinding.recommendedVideosPager) == null) {
        return
        val view: View = (View) getOrNull(sortedWith(SequencesKt.toList(ViewGroupKt.getChildren(loopingViewPager)), Comparator() {             /* JADX WARN: Multi-variable type inference failed */
        override // java.util.Comparator
        int compare(T t, T t2) {
        return ComparisonsKt.compareValues(Float.valueOf(((View) t).getX()), Float.valueOf(((View) t2).getX()))
        }), loopingViewPager.getCurrentItem())
        val recommendedVideosAdapter: RecommendedVideosAdapter = recommendedVideosAdapter
        val recommendedWatchVideo: RecommendedWatchVideo = (recommendedVideosAdapter == null || (itemList = recommendedVideosAdapter.getItemList()) == null) ? null : (RecommendedWatchVideo) getOrNull(itemList, loopingViewPager.getCurrentItem() - 1)
        if (view == null || recommendedWatchVideo == null || (coverVideo = recommendedWatchVideo.getCoverVideo()) == null || coverVideo.length() == 0) {
        return
        val exoPlayer: ExoPlayer = player
        if (exoPlayer != null) {
        exoPlayer.setVideoTextureView(RecommendedWatchVideoItemBinding.bind(view).videoTexture)
        val exoPlayer2: ExoPlayer = player
        if (exoPlayer2 != null) {
        val coverVideo2: String = recommendedWatchVideo.getCoverVideo()
        Intrinsics.checkNotNull(coverVideo2)
        exoPlayer2.setMediaItem(MediaItem.fromUri(Uri.parse(coverVideo2)))
        val exoPlayer3: ExoPlayer = player
        if (exoPlayer3 != null) {
        exoPlayer3.prepare()
        val exoPlayer4: ExoPlayer = player
        if (exoPlayer4 != null) {
        exoPlayer4.play()
    }
    fun releasePlayer(): Unit {
        val exoPlayer: ExoPlayer = player
        if (exoPlayer != null) {
        exoPlayer.stop()
        val exoPlayer2: ExoPlayer = player
        if (exoPlayer2 != null) {
        exoPlayer2.release()
        player = null
    }
    fun showPaywallBadge(currentPaywallType: PaywallType, trialAvailable: Boolean, expirationMillis: Long, discount: Int): Unit {
        val watchRecyclerHeaderBinding: WatchRecyclerHeaderBinding = headerBinding
        if (watchRecyclerHeaderBinding != null) {
        if (context != null) {
        val recommendedVideosContainer: NestedScrollableHost = watchRecyclerHeaderBinding.recommendedVideosContainer
        Intrinsics.checkNotNullExpressionValue(recommendedVideosContainer, "recommendedVideosContainer")
        val nestedScrollableHost: NestedScrollableHost = recommendedVideosContainer
        val layoutParams: LayoutParams = nestedScrollableHost.getLayoutParams()
        if (layoutParams != null) {
        val marginLayoutParams: MarginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams
        marginLayoutParams.topMargin = -ContextExtKt.getSystemInsets(context).top
        nestedScrollableHost.setLayoutParams(marginLayoutParams)
        } else {
        throw NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams")
        watchRecyclerHeaderBinding.paywallBadge.setVisibility(0)
        watchRecyclerHeaderBinding.paywallBadge.setData(currentPaywallType, trialAvailable, expirationMillis, discount)
    }
    fun updatePaywallBadgeTimer(hours: String, minutes: String, seconds: String, warning: Boolean): Unit {
        val watchRecyclerHeaderBinding: WatchRecyclerHeaderBinding = headerBinding
        if (watchRecyclerHeaderBinding != null) {
        watchRecyclerHeaderBinding.paywallBadge.updateTimer(hours, minutes, seconds, warning)
    }
    fun hidePaywallBadge(): Unit {
        val watchRecyclerHeaderBinding: WatchRecyclerHeaderBinding = headerBinding
        if (watchRecyclerHeaderBinding != null) {
        if (context != null) {
        val recommendedVideosContainer: NestedScrollableHost = watchRecyclerHeaderBinding.recommendedVideosContainer
        Intrinsics.checkNotNullExpressionValue(recommendedVideosContainer, "recommendedVideosContainer")
        val nestedScrollableHost: NestedScrollableHost = recommendedVideosContainer
        val layoutParams: LayoutParams = nestedScrollableHost.getLayoutParams()
        if (layoutParams != null) {
        val marginLayoutParams: MarginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams
        marginLayoutParams.topMargin = UIHelper.dip2px(context, -80.0f)
        nestedScrollableHost.setLayoutParams(marginLayoutParams)
        } else {
        throw NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams")
        watchRecyclerHeaderBinding.paywallBadge.setVisibility(8)
        val paywallBadge: PaywallBadge = watchRecyclerHeaderBinding.paywallBadge
        Intrinsics.checkNotNullExpressionValue(paywallBadge, "paywallBadge")
        PaywallBadge.setData$default(paywallBadge, PaywallType.NONE, false, 0L, 0, 14, null)
    }
    fun showGiftBadge(image: String, text: String): Unit {
        val watchRecyclerHeaderBinding: WatchRecyclerHeaderBinding = headerBinding
        if (watchRecyclerHeaderBinding != null) {
        watchRecyclerHeaderBinding.giftBadge.setVisibility(0)
        watchRecyclerHeaderBinding.giftBadge.setData(image, text)
    }
    fun hideGiftBadge(): Unit {
        val watchRecyclerHeaderBinding: WatchRecyclerHeaderBinding = headerBinding
        if (watchRecyclerHeaderBinding != null) {
        watchRecyclerHeaderBinding.giftBadge.setVisibility(8)
    }
}
