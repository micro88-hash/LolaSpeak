package com.lolaspeak.lolaspeak.modules.episodes.activity

import android.os.Bundle
import android.util.DisplayMetrics
import android.view.View
import android.view.ViewGroup
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.core.view.updateLayoutParams
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.LinearSmoothScroller
import com.lolaspeak.lolaspeak.components.LocalizedActivity
import com.lolaspeak.lolaspeak.databinding.ActivityEpisodesBinding
import com.lolaspeak.lolaspeak.extensions.getSystemInsets
import com.lolaspeak.lolaspeak.extensions.isRtl
import com.lolaspeak.lolaspeak.extensions.performHapticFeedback
import com.lolaspeak.lolaspeak.helpers.UIHelper
import com.lolaspeak.lolaspeak.modules.achievement.model.AchievementItem
import com.lolaspeak.lolaspeak.modules.episodes.EpisodesConfigurator
import com.lolaspeak.lolaspeak.modules.episodes.adapters.EpisodesViewAdapter
import com.lolaspeak.lolaspeak.modules.episodes.interactor.EpisodesInteractorInput
import com.lolaspeak.lolaspeak.modules.episodes.router.EpisodesRouterInput
import com.lolaspeak.lolaspeak.networking.model.episodes.CourseData
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.model.Source
import com.r0adkll.slidr.Slidr

class EpisodesActivity : LocalizedActivity(), EpisodesActivityInput {

    private lateinit var interactor: EpisodesInteractorInput
    private lateinit var router: EpisodesRouterInput
    private lateinit var binding: ActivityEpisodesBinding
    private var episodesViewAdapter: EpisodesViewAdapter? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityEpisodesBinding.inflate(layoutInflater)
        setContentView(binding.root)
        if (!resources.isRtl) {
            Slidr.attach(this)
        }
        EpisodesConfigurator.configure(this)
        configureView()
    }

    fun configure(interactor: EpisodesInteractorInput, router: EpisodesRouterInput) {
        this.interactor = interactor
        this.router = router
    }

    private fun configureView() {
        ViewCompat.setOnApplyWindowInsetsListener(binding.root) { _, insets ->
            val systemInsets = insets.getInsets(
                WindowInsetsCompat.Type.systemBars() or WindowInsetsCompat.Type.displayCutout()
            )
            binding.backButton.updateLayoutParams<ViewGroup.MarginLayoutParams> {
                topMargin = systemInsets.top + UIHelper.dip2px(this@EpisodesActivity, 24f)
            }
            binding.oscarModal.updateBottomPadding(systemInsets.bottom)
            insets
        }
        binding.backButton.setOnClickListener {
            it.performHapticFeedback()
            interactor.requestCloseActivity()
        }
        binding.oscarModal.setOnEarnedLoscarClickedListener {
            binding.oscarModal.performHapticFeedback()
            interactor.requestLoscarAward()
        }
    }

    override fun onResume() {
        super.onResume()
        interactor.initialize()
    }

    override fun displayInitialData(course: CourseData) {
        if (episodesViewAdapter != null) {
            binding.episodeRecycleView.post {
                episodesViewAdapter!!.updateData(course)
                displayLoaderState(false)
            }
            return
        }
        val layoutManager = LinearLayoutManager(this)
        episodesViewAdapter = EpisodesViewAdapter(
            course,
            { episodeId -> interactor.requestOpenEpisodeInfo(episodeId) },
            { _, episodeName -> interactor.requestPaywall(Source.LOCKED_EPISODE, episodeName) },
            { interactor.requestMoreAboutCourseActivity() }
        )
        binding.episodeRecycleView.post {
            binding.episodeRecycleView.layoutManager = layoutManager
            binding.episodeRecycleView.adapter = episodesViewAdapter
        }
        val smoothScroller = object : LinearSmoothScroller(this) {
            override fun getVerticalSnapPreference(): Int = SNAP_TO_START

            override fun calculateDyToMakeVisible(view: View?, snapPreference: Int): Int {
                return super.calculateDyToMakeVisible(view, snapPreference) +
                    UIHelper.dip2px(this@EpisodesActivity, 48f)
            }

            override fun calculateSpeedPerPixel(displayMetrics: DisplayMetrics): Float {
                return 70f / displayMetrics.densityDpi
            }
        }
        if (course.nextEpisodePosition > 0) {
            binding.episodeRecycleView.postDelayed({
                smoothScroller.targetPosition = course.nextEpisodePosition + 1
                layoutManager.startSmoothScroll(smoothScroller)
            }, 700L)
        }
        interactor.showMoreAboutCourseIfNeeded()
    }

    override fun displayLoaderState(visible: Boolean) {
        binding.loader.visibility = if (visible) View.VISIBLE else View.GONE
    }

    override fun closeActivity() {
        router.goBack()
    }

    override fun displayEpisodeInfo(episodeId: Int) {
        router.openEpisodeInfo(episodeId)
    }

    override fun displayOscarModal(
        oscarModeUnlocked: Boolean,
        episodesOscarModeCountTotal: Int,
        episodesCountTotal: Int,
        hasOscar: Boolean,
        isWidget: Boolean
    ) {
        binding.oscarModal.configure(
            oscarModeUnlocked,
            episodesOscarModeCountTotal,
            episodesCountTotal,
            hasOscar,
            isWidget
        )
    }

    override fun setEpisodeListPadding(padding: Int) {
        val bottomPadding = UIHelper.dip2px(this, padding.toFloat()) + getSystemInsets().bottom
        binding.episodeRecycleView.setPadding(0, 0, 0, bottomPadding)
    }

    override fun displayPaywall(source: Source, episodeName: String) {
        router.openPaywall(source, episodeName)
    }

    override fun displayWinbackOffer(source: Source, episodeName: String) {
        router.openWinbackOffer(source, episodeName)
    }

    override fun openMoreAboutCourseActivity(courseData: CourseData) {
        router.openMoreAboutCourseActivity(courseData)
    }

    override fun displayLoscarAward(loscarAwardItem: AchievementItem) {
        router.openLoscarAward(loscarAwardItem)
    }

    companion object {
        const val COURSE_ID_EXTRA = "COURSE_ID_EXTRA"
    }
}
