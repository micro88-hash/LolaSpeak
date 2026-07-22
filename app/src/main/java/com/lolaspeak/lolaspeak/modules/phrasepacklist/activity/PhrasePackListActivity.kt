package com.lolaspeak.lolaspeak.modules.phrasepacklist.activity

import android.os.Bundle
import android.view.View
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.ConcatAdapter
import androidx.recyclerview.widget.GridLayoutManager
import com.lolaspeak.lolaspeak.components.LocalizedActivity
import com.lolaspeak.lolaspeak.components.SpeakListHeaderAdapter
import com.lolaspeak.lolaspeak.databinding.ActivityPhrasePackListBinding
import com.lolaspeak.lolaspeak.extensions.isRtl
import com.lolaspeak.lolaspeak.extensions.performHapticFeedback
import com.lolaspeak.lolaspeak.modules.achievement.model.AchievementItem
import com.lolaspeak.lolaspeak.modules.contentfilter.activity.ContentFilterResultContract
import com.lolaspeak.lolaspeak.modules.contentfilter.model.ContentFilter
import com.lolaspeak.lolaspeak.modules.contentfilter.model.ContentFilterRequest
import com.lolaspeak.lolaspeak.modules.phrasepacklist.PhrasePackListConfigurator
import com.lolaspeak.lolaspeak.modules.phrasepacklist.adapters.PhrasePackListItemAdapter
import com.lolaspeak.lolaspeak.modules.phrasepacklist.interactor.PhrasePackListInteractorInput
import com.lolaspeak.lolaspeak.modules.phrasepacklist.model.PhrasePackListItem
import com.lolaspeak.lolaspeak.modules.phrasepacklist.router.PhrasePackListRouterInput
import com.lolaspeak.lolaspeak.modules.speak.model.SpeakPracticeType
import com.lolaspeak.lolaspeak.networking.model.streak.StreakProgress
import com.r0adkll.slidr.Slidr

class PhrasePackListActivity : LocalizedActivity(), PhrasePackListActivityInput {

    private lateinit var interactor: PhrasePackListInteractorInput
    private lateinit var router: PhrasePackListRouterInput
    private lateinit var binding: ActivityPhrasePackListBinding
    private lateinit var phrasePackListHeaderAdapter: SpeakListHeaderAdapter
    private lateinit var phrasePackListItemAdapter: PhrasePackListItemAdapter

    private val contentFilterPickerLauncher =
        registerForActivityResult(ContentFilterResultContract()) { contentFilter ->
            if (contentFilter != null) {
                interactor.updateContentFilter(contentFilter)
            }
        }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityPhrasePackListBinding.inflate(layoutInflater)
        setContentView(binding.root)
        if (!resources.isRtl) {
            Slidr.attach(this)
        }
        PhrasePackListConfigurator.configure(this)
        configureView()
    }

    fun configure(interactor: PhrasePackListInteractorInput, router: PhrasePackListRouterInput) {
        this.interactor = interactor
        this.router = router
    }

    private fun configureView() {
        ViewCompat.setOnApplyWindowInsetsListener(binding.phrasePackListRecyclerView) { v, insets ->
            val systemBars = insets.getInsets(
                WindowInsetsCompat.Type.systemBars() or WindowInsetsCompat.Type.displayCutout()
            )
            v.setPadding(v.paddingLeft, systemBars.top, v.paddingRight, systemBars.bottom)
            insets
        }
        val gridLayoutManager = GridLayoutManager(this, 2, GridLayoutManager.VERTICAL, false)
        gridLayoutManager.spanSizeLookup = object : GridLayoutManager.SpanSizeLookup() {
            override fun getSpanSize(position: Int): Int {
                return if (position == 0) 2 else 1
            }
        }
        binding.phrasePackListRecyclerView.layoutManager = gridLayoutManager
        binding.phrasePackListRecyclerView.itemAnimator = null
        phrasePackListHeaderAdapter = SpeakListHeaderAdapter(
            { interactor.close() },
            { interactor.removeContentFilters() },
            { interactor.requestContentFilterPicker(it) }
        )
        phrasePackListHeaderAdapter.setData(SpeakPracticeType.PRONUNCIATION, true)
        phrasePackListItemAdapter = PhrasePackListItemAdapter {
            binding.phrasePackListRecyclerView.performHapticFeedback()
            interactor.requestPhrasePack(it)
        }
        binding.phrasePackListRecyclerView.adapter =
            ConcatAdapter(phrasePackListHeaderAdapter, phrasePackListItemAdapter)
    }

    override fun onResume() {
        super.onResume()
        interactor.onResume()
    }

    override fun close() {
        router.close()
    }

    override fun displayPhrasePack(packId: Int) {
        router.openPhrasePack(packId)
    }

    override fun displayPhrasePacks(packs: List<PhrasePackListItem>) {
        phrasePackListItemAdapter.submitList(packs)
        binding.loader.visibility = View.GONE
    }

    override fun displayAchievement(achievement: AchievementItem) {
        router.openAchievement(achievement)
    }

    override fun displayStreakDayCompleted(streakProgress: StreakProgress) {
        router.openStreakDayCompleted(streakProgress)
    }

    override fun displayPaywall() {
        router.openPaywall()
    }

    override fun displayWinbackOffer() {
        router.openWinbackOffer()
    }

    override fun displayContentFilterPicker(contentFilterRequest: ContentFilterRequest) {
        router.openContentFilterPicker(contentFilterPickerLauncher, contentFilterRequest)
    }

    override fun displayContentFilter(contentFilter: ContentFilter) {
        phrasePackListHeaderAdapter.setFilter(contentFilter)
    }
}
