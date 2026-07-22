package com.lolaspeak.lolaspeak.modules.episodeinfo.activity

import android.os.Bundle
import android.view.MotionEvent
import android.view.View
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.lifecycle.Lifecycle
import androidx.recyclerview.widget.LinearLayoutManager
import com.lolaspeak.lolaspeak.components.LocalizedActivity
import com.lolaspeak.lolaspeak.databinding.ActivityEpisodeInfoBinding
import com.lolaspeak.lolaspeak.modules.achievement.model.AchievementItem
import com.lolaspeak.lolaspeak.modules.episodeinfo.EpisodeInfoConfigurator
import com.lolaspeak.lolaspeak.modules.episodeinfo.adapters.EpisodeInfoViewAdapter
import com.lolaspeak.lolaspeak.modules.episodeinfo.interactor.EpisodeInfoInteractorInput
import com.lolaspeak.lolaspeak.modules.episodeinfo.model.EpisodeInfoItem
import com.lolaspeak.lolaspeak.modules.episodeinfo.router.EpisodeInfoRouterInput
import com.lolaspeak.lolaspeak.modules.feedback.model.FeedbackDialogKind
import com.lolaspeak.lolaspeak.networking.model.episodeinfo.EpisodeInfoData
import com.lolaspeak.lolaspeak.networking.model.streak.StreakProgress
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.model.Source

class EpisodeInfoActivity : LocalizedActivity(), EpisodeInfoActivityInput,
    EpisodeInfoViewAdapter.OnItemClickListener {

    private lateinit var interactor: EpisodeInfoInteractorInput
    private lateinit var router: EpisodeInfoRouterInput
    private lateinit var binding: ActivityEpisodeInfoBinding
    private var adapter: EpisodeInfoViewAdapter? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityEpisodeInfoBinding.inflate(layoutInflater)
        setContentView(binding.root)
        configureView()
        EpisodeInfoConfigurator.configure(this)
    }

    override fun onResume() {
        super.onResume()
        interactor.onResume()
    }

    fun configure(interactor: EpisodeInfoInteractorInput, router: EpisodeInfoRouterInput) {
        this.interactor = interactor
        this.router = router
    }

    private fun configureView() {
        ViewCompat.setOnApplyWindowInsetsListener(binding.root) { _, insets ->
            val systemBars = insets.getInsets(
                WindowInsetsCompat.Type.systemBars() or WindowInsetsCompat.Type.displayCutout()
            )
            binding.contentContainer.setPadding(
                binding.contentContainer.paddingLeft,
                systemBars.top,
                binding.contentContainer.paddingRight,
                binding.contentContainer.paddingBottom
            )
            binding.recyclerView.setPadding(
                binding.recyclerView.paddingLeft,
                binding.recyclerView.paddingTop,
                binding.recyclerView.paddingRight,
                systemBars.bottom
            )
            insets
        }
        binding.closeButton.setOnClickListener {
            interactor.requestCloseActivity()
        }
    }

    override fun displayButtons(title: String, list: List<EpisodeInfoItem>) {
        binding.titleLabel.text = title
        binding.loader.visibility = View.GONE
        if (adapter == null) {
            adapter = EpisodeInfoViewAdapter(list, this)
            binding.recyclerView.layoutManager = LinearLayoutManager(this)
            binding.recyclerView.adapter = adapter
        } else {
            adapter!!.update(list)
        }
    }

    override fun displayPractice(episodeId: Int, source: Source) {
        router.openPractice(episodeId, source)
    }

    override fun displayTips(episodeId: Int) {
        router.openTips(episodeId)
    }

    override fun displayOscar(episodeId: Int) {
        router.openOscar(episodeId)
    }

    override fun displayLoader() {
        binding.loader.visibility = View.VISIBLE
    }

    override fun displayReview(episode: EpisodeInfoData) {
        router.openReview(episode)
    }

    override fun displayPronunciation(episodeId: Int) {
        router.openPronunciation(episodeId)
    }

    override fun displayAchievement(item: AchievementItem) {
        router.openAchievement(item)
    }

    override fun displayFeedbackModal(dialogKind: FeedbackDialogKind, episodeId: Int, courseId: Int) {
        if (lifecycle.currentState.isAtLeast(Lifecycle.State.RESUMED)) {
            router.openFeedbackModal(dialogKind, episodeId, courseId)
        }
    }

    override fun closeActivity() {
        router.close()
    }

    override fun displayStreakDayCompleted(streakProgress: StreakProgress) {
        router.openStreakDayCompleted(streakProgress)
    }

    override fun onPracticeRequested() {
        interactor.onPracticeRequested()
    }

    override fun onOscarRequested() {
        interactor.onOscarRequested()
    }

    override fun onTipsRequested() {
        interactor.onTipsRequested()
    }

    override fun onPronunciationRequested() {
        interactor.onPronunciationRequested()
    }

    override fun onRecordingRequested() {
        interactor.onRecordingRequested()
    }

    override fun dispatchTouchEvent(ev: MotionEvent?): Boolean {
        if (binding.loader.visibility == View.GONE) {
            return super.dispatchTouchEvent(ev)
        }
        return false
    }

    companion object {
        const val EPISODE_ID_EXTRA = "EPISODE_ID_EXTRA"
        const val ACTIVITY_SOURCE_EXTRA = "ACTIVITY_SOURCE_EXTRA"
    }
}
