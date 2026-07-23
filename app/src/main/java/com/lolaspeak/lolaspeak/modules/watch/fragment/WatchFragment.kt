package com.lolaspeak.lolaspeak.modules.watch.fragment

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.ConcatAdapter
import androidx.recyclerview.widget.LinearLayoutManager
import com.lolaspeak.lolaspeak.databinding.FragmentWatchBinding
import com.lolaspeak.lolaspeak.extensions.performHapticFeedback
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
import com.lolaspeak.lolaspeak.modules.watch.router.WatchRouterInput
import com.lolaspeak.lolaspeak.networking.model.streak.StreakProgress
import com.lolaspeak.lolaspeak.networking.model.watchpacks.RecommendedWatchVideo
import com.lolaspeak.lolaspeak.networking.model.youtubevideo.YoutubeVideo
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.model.Source

class WatchFragment : Fragment(), WatchFragmentInput, BadgesAwareComponent {

    private lateinit var interactor: WatchInteractorInput
    private lateinit var router: WatchRouterInput
    private var binding: FragmentWatchBinding? = null
    private lateinit var watchPackItemAdapter: WatchPackItemAdapter
    private var watchPackHeaderAdapter: WatchPackHeaderAdapter? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
    }

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        val fragmentWatchBinding = FragmentWatchBinding.inflate(inflater, container, false)
        binding = fragmentWatchBinding
        return fragmentWatchBinding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        WatchConfigurator.configure(this)
        configureView()
    }

    fun configure(interactor: WatchInteractorInput, router: WatchRouterInput) {
        this.interactor = interactor
        this.router = router
    }

    private fun configureView() {
        val context = context ?: return
        val fragmentWatchBinding = binding ?: return
        ViewCompat.setOnApplyWindowInsetsListener(fragmentWatchBinding.root) { _, insets ->
            val systemBars = insets.getInsets(
                WindowInsetsCompat.Type.systemBars() or WindowInsetsCompat.Type.displayCutout()
            )
            val bottomPadding = UIHelper.dip2px(context, 60f)
            val watchRecycleView = fragmentWatchBinding.watchRecycleView
            watchRecycleView.setPadding(
                watchRecycleView.paddingLeft,
                watchRecycleView.paddingTop,
                watchRecycleView.paddingRight,
                systemBars.bottom + bottomPadding
            )
            insets
        }
        fragmentWatchBinding.watchRecycleView.itemAnimator = null
        fragmentWatchBinding.watchRecycleView.layoutManager = LinearLayoutManager(context)
        watchPackItemAdapter = WatchPackItemAdapter(
            { watchPackId, watchPackName ->
                fragmentWatchBinding.watchRecycleView.performHapticFeedback()
                interactor.requestWatchPack(watchPackId, watchPackName)
            },
            { watchPackItemVideo ->
                fragmentWatchBinding.watchRecycleView.performHapticFeedback()
                interactor.requestWatchVideo(watchPackItemVideo)
            },
            {
                fragmentWatchBinding.watchRecycleView.performHapticFeedback()
                interactor.requestYoutubePack()
            },
            { youtubeVideo ->
                fragmentWatchBinding.watchRecycleView.performHapticFeedback()
                interactor.requestYoutubeVideo(youtubeVideo)
            }
        )
        watchPackHeaderAdapter = WatchPackHeaderAdapter(
            activity,
            { recommendedVideo ->
                interactor.requestRecommendedVideo(recommendedVideo)
            },
            {
                interactor.requestProfile()
            },
            {
                interactor.requestPaywallFromBadge()
            },
            {
                interactor.requestGiftPurchaseScreen()
            }
        )
        fragmentWatchBinding.watchRecycleView.adapter =
            ConcatAdapter(watchPackHeaderAdapter, watchPackItemAdapter)
    }

    override fun displayLoaderState(visible: Boolean) {
        binding?.loader?.visibility = if (visible) View.VISIBLE else View.GONE
        binding?.loaderProgress?.isIndeterminate = visible
    }

    override fun displayWatchList(
        watchPackItems: List<WatchPackItem>,
        recommendedWatchVideos: List<RecommendedWatchVideo>
    ) {
        watchPackItemAdapter.submitList(watchPackItems)
        watchPackHeaderAdapter?.setRecommendedVideos(recommendedWatchVideos)
    }

    override fun displayWatchVideo(tipId: Int) {
        router.openWatchVideo(tipId)
    }

    override fun displayWatchPack(watchPackId: Int) {
        router.openWatchPack(watchPackId)
    }

    override fun displayYoutubeVideo(youtubeVideo: YoutubeVideo) {
        router.openYoutubeVideo(youtubeVideo)
    }

    override fun displayYoutubePack() {
        router.openYoutubePack()
    }

    override fun displayRecent() {
        router.openRecent()
    }

    override fun displayInbox() {
        router.openInbox()
    }

    override fun displayAchievement(achievement: AchievementItem) {
        router.openAchievement(achievement)
    }

    override fun displayLockedGiftContentHint() {
        router.openLockedGiftContentHint()
    }

    override fun displayStreakDayCompleted(streakProgress: StreakProgress) {
        router.openStreakDayCompleted(streakProgress)
    }

    override fun scrollToTop() {
        binding?.watchRecycleView?.smoothScrollToPosition(0)
    }

    override fun displayProfile() {
        router.openProfile()
    }

    override fun displayLeaderboardResult(data: LeaderboardResultData) {
        router.openLeaderboardResult(data)
    }

    override fun displayGiftPurchaseScreen() {
        router.openGiftPurchaseScreen()
    }

    override fun onResume() {
        super.onResume()
        watchPackHeaderAdapter?.onResume()
        interactor.onResume()
    }

    override fun onPause() {
        super.onPause()
        watchPackHeaderAdapter?.onPause()
    }

    override fun displayPaywall(source: Source) {
        router.openPaywall(source)
    }

    override fun onDestroy() {
        super.onDestroy()
        watchPackHeaderAdapter?.releasePlayer()
    }

    override fun showPaywallBadge(
        currentPaywallType: PaywallType,
        trialAvailable: Boolean,
        expirationMillis: Long,
        discount: Int
    ) {
        watchPackHeaderAdapter?.showPaywallBadge(
            currentPaywallType,
            trialAvailable,
            expirationMillis,
            discount
        )
    }

    override fun updatePaywallBadgeTimer(
        hours: String,
        minutes: String,
        seconds: String,
        warning: Boolean
    ) {
        watchPackHeaderAdapter?.updatePaywallBadgeTimer(hours, minutes, seconds, warning)
    }

    override fun hidePaywallBadge() {
        watchPackHeaderAdapter?.hidePaywallBadge()
    }

    override fun showGiftBadge(image: String, text: String) {
        watchPackHeaderAdapter?.showGiftBadge(image, text)
    }

    override fun hideGiftBadge() {
        watchPackHeaderAdapter?.hideGiftBadge()
    }
}
