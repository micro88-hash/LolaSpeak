package com.lolaspeak.lolaspeak.modules.recent.activity

import android.os.Bundle
import android.view.View
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.core.view.updatePadding
import androidx.recyclerview.widget.ConcatAdapter
import androidx.recyclerview.widget.LinearLayoutManager
import com.lolaspeak.lolaspeak.components.LocalizedActivity
import com.lolaspeak.lolaspeak.databinding.ActivityRecentBinding
import com.lolaspeak.lolaspeak.modules.recent.RecentConfigurator
import com.lolaspeak.lolaspeak.modules.recent.adapters.RecentHeaderAdapter
import com.lolaspeak.lolaspeak.modules.recent.adapters.RecentItemAdapter
import com.lolaspeak.lolaspeak.modules.recent.interactor.RecentInteractorInput
import com.lolaspeak.lolaspeak.modules.recent.model.RecentActivityItem
import com.lolaspeak.lolaspeak.modules.recent.router.RecentRouterInput
import com.lolaspeak.lolaspeak.modules.tips.model.TipsSource

class RecentActivity : LocalizedActivity(), RecentActivityInput {

    private lateinit var interactor: RecentInteractorInput
    private lateinit var router: RecentRouterInput
    private lateinit var binding: ActivityRecentBinding
    private lateinit var recentItemAdapter: RecentItemAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityRecentBinding.inflate(layoutInflater)
        setContentView(binding.root)
        RecentConfigurator.configure(this)
        configureView()
    }

    fun configure(interactor: RecentInteractorInput, router: RecentRouterInput) {
        this.interactor = interactor
        this.router = router
    }

    private fun configureView() {
        ViewCompat.setOnApplyWindowInsetsListener(binding.recentRecyclerView) { v, insets ->
            val bars = insets.getInsets(
                WindowInsetsCompat.Type.systemBars() or WindowInsetsCompat.Type.displayCutout()
            )
            v.updatePadding(top = bars.top, bottom = bars.bottom)
            insets
        }
        binding.recentRecyclerView.layoutManager = LinearLayoutManager(this)
        recentItemAdapter = RecentItemAdapter { item ->
            interactor.requestRecentItem(item)
        }
        binding.recentRecyclerView.adapter = ConcatAdapter(
            RecentHeaderAdapter {
                interactor.close()
            },
            recentItemAdapter
        )
    }

    override fun onResume() {
        super.onResume()
        interactor.initialize()
    }

    override fun hideLoader() {
        binding.loader.visibility = View.GONE
    }

    override fun close() {
        router.close()
    }

    override fun displayRecentItems(items: List<RecentActivityItem>) {
        recentItemAdapter.submitList(items)
    }

    override fun displayTip(tipId: Int, tipsSource: TipsSource) {
        router.openTip(tipId, tipsSource)
    }

    override fun displayPronunciation(packId: Int) {
        router.openPronunciation(packId)
    }

    override fun displayPaywall() {
        router.openPaywall()
    }

    override fun displayWinbackOffer() {
        router.openWinbackOffer()
    }

    override fun displayEpisodeInfo(episodeId: Int) {
        router.openEpisodeInfo(episodeId)
    }
}
