package com.lolaspeak.lolaspeak.modules.watchlist.activity

import android.os.Bundle
import android.view.View
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.ConcatAdapter
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.LinearLayoutManager
import com.lolaspeak.lolaspeak.R
import com.lolaspeak.lolaspeak.components.GenericListHeaderAdapter
import com.lolaspeak.lolaspeak.components.LocalizedActivity
import com.lolaspeak.lolaspeak.databinding.ActivityWatchListBinding
import com.lolaspeak.lolaspeak.extensions.isRtl
import com.lolaspeak.lolaspeak.extensions.performHapticFeedback
import com.lolaspeak.lolaspeak.modules.watch.model.WatchPackItem
import com.lolaspeak.lolaspeak.modules.watch.model.WatchPackItemCoverShape
import com.lolaspeak.lolaspeak.modules.watch.model.WatchPackItemType
import com.lolaspeak.lolaspeak.modules.watchlist.WatchListConfigurator
import com.lolaspeak.lolaspeak.modules.watchlist.adapters.WatchListVideoAdapter
import com.lolaspeak.lolaspeak.modules.watchlist.interactor.WatchListInteractorInput
import com.lolaspeak.lolaspeak.modules.watchlist.router.WatchListRouterInput
import com.r0adkll.slidr.Slidr

class WatchListActivity : LocalizedActivity(), WatchListActivityInput {

    private lateinit var interactor: WatchListInteractorInput
    private lateinit var router: WatchListRouterInput
    private lateinit var binding: ActivityWatchListBinding
    private lateinit var watchListHeaderAdapter: GenericListHeaderAdapter
    private lateinit var watchListVideoAdapter: WatchListVideoAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityWatchListBinding.inflate(layoutInflater)
        setContentView(binding.root)
        if (!resources.isRtl) {
            Slidr.attach(this)
        }
        WatchListConfigurator.configure(this)
        configureView()
    }

    fun configure(interactor: WatchListInteractorInput, router: WatchListRouterInput) {
        this.interactor = interactor
        this.router = router
    }

    private fun configureView() {
        ViewCompat.setOnApplyWindowInsetsListener(binding.videoRecyclerView) { v, insets ->
            val systemBars = insets.getInsets(
                WindowInsetsCompat.Type.systemBars() or WindowInsetsCompat.Type.displayCutout()
            )
            v.setPadding(v.paddingLeft, systemBars.top, v.paddingRight, systemBars.bottom)
            insets
        }
        binding.videoRecyclerView.itemAnimator = null
        watchListVideoAdapter = WatchListVideoAdapter { video ->
            binding.videoRecyclerView.performHapticFeedback()
            interactor.requestTipsActivity(video)
        }
        watchListHeaderAdapter = GenericListHeaderAdapter { interactor.close() }
        binding.videoRecyclerView.adapter = ConcatAdapter(watchListHeaderAdapter, watchListVideoAdapter)
    }

    override fun onResume() {
        super.onResume()
        interactor.onResume()
    }

    override fun close() {
        router.close()
    }

    override fun displayPaywall() {
        router.openPaywall()
    }

    override fun displayWinbackOffer() {
        router.openWinbackOffer()
    }

    override fun displayLoaderState(visible: Boolean) {
        binding.loader.visibility = if (visible) View.VISIBLE else View.GONE
    }

    override fun displayLockedGiftContentHint() {
        router.openLockedGiftContentHint()
    }

    override fun displayVideoList(watchPackItem: WatchPackItem) {
        val title = if (watchPackItem.type == WatchPackItemType.GIFTS) {
            resources.getString(R.string.screen_watch_pack_prizes)
        } else {
            watchPackItem.name
        }
        watchListHeaderAdapter.setTitleText(title)
        if (binding.videoRecyclerView.layoutManager == null) {
            if (watchPackItem.coverShape == WatchPackItemCoverShape.ROUND) {
                binding.videoRecyclerView.layoutManager = LinearLayoutManager(this)
            } else {
                val gridLayoutManager = GridLayoutManager(this, 3, GridLayoutManager.VERTICAL, false)
                gridLayoutManager.spanSizeLookup = object : GridLayoutManager.SpanSizeLookup() {
                    override fun getSpanSize(position: Int): Int {
                        return if (position == 0) 3 else 1
                    }
                }
                binding.videoRecyclerView.layoutManager = gridLayoutManager
            }
        }
        watchListVideoAdapter.submitList(watchPackItem.videos)
    }

    override fun displayTipsActivity(tipId: Int) {
        router.openTipsActivity(tipId)
    }

    companion object {
        const val WATCH_PACK_ID = "WATCH_PACK_ID"
    }
}
