package com.lolaspeak.lolaspeak.modules.youtubelist.activity

import android.os.Bundle
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.core.view.isVisible
import androidx.core.view.updatePadding
import androidx.recyclerview.widget.ConcatAdapter
import androidx.recyclerview.widget.LinearLayoutManager
import com.lolaspeak.lolaspeak.R
import com.lolaspeak.lolaspeak.components.GenericListHeaderAdapter
import com.lolaspeak.lolaspeak.components.LocalizedActivity
import com.lolaspeak.lolaspeak.databinding.ActivityYoutubeListBinding
import com.lolaspeak.lolaspeak.extensions.isRtl
import com.lolaspeak.lolaspeak.extensions.performHapticFeedback
import com.lolaspeak.lolaspeak.modules.youtubelist.YoutubeListConfigurator
import com.lolaspeak.lolaspeak.modules.youtubelist.adapters.YoutubeListVideoAdapter
import com.lolaspeak.lolaspeak.modules.youtubelist.interactor.YoutubeListInteractorInput
import com.lolaspeak.lolaspeak.modules.youtubelist.router.YoutubeListRouterInput
import com.lolaspeak.lolaspeak.networking.model.youtubevideo.YoutubeVideo
import com.r0adkll.slidr.Slidr

class YoutubeListActivity : LocalizedActivity(), YoutubeListActivityInput {

    private lateinit var interactor: YoutubeListInteractorInput
    private lateinit var router: YoutubeListRouterInput
    private lateinit var binding: ActivityYoutubeListBinding
    private lateinit var youtubeListVideoAdapter: YoutubeListVideoAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityYoutubeListBinding.inflate(layoutInflater)
        setContentView(binding.root)
        if (!resources.isRtl) {
            Slidr.attach(this)
        }
        YoutubeListConfigurator.configure(this)
        configureView()
        interactor.initialize()
    }

    fun configure(interactor: YoutubeListInteractorInput, router: YoutubeListRouterInput) {
        this.interactor = interactor
        this.router = router
    }

    private fun configureView() {
        ViewCompat.setOnApplyWindowInsetsListener(binding.videoRecyclerView) { v, insets ->
            val systemBars = insets.getInsets(
                WindowInsetsCompat.Type.systemBars() or WindowInsetsCompat.Type.displayCutout()
            )
            v.updatePadding(top = systemBars.top, bottom = systemBars.bottom)
            insets
        }
        binding.videoRecyclerView.layoutManager = LinearLayoutManager(this)
        youtubeListVideoAdapter = YoutubeListVideoAdapter { video ->
            binding.videoRecyclerView.performHapticFeedback()
            interactor.requestYoutubeVideo(video)
        }
        val headerAdapter = GenericListHeaderAdapter {
            interactor.close()
        }
        headerAdapter.setTitleText(getString(R.string.screen_watch_youtube_playlist_title))
        binding.videoRecyclerView.adapter = ConcatAdapter(headerAdapter, youtubeListVideoAdapter)
    }

    override fun close() {
        router.close()
    }

    override fun displayLoaderState(visible: Boolean) {
        binding.loader.isVisible = visible
    }

    override fun displayVideoList(items: List<YoutubeVideo>) {
        youtubeListVideoAdapter.submitList(items)
    }

    override fun displayYoutubeVideo(youtubeVideo: YoutubeVideo) {
        router.openYoutubeVideo(youtubeVideo)
    }
}
