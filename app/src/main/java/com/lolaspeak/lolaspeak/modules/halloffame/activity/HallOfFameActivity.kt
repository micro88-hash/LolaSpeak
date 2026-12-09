package com.lolaspeak.lolaspeak.modules.halloffame.activity

import android.os.Bundle
import android.os.Parcelable
import android.util.DisplayMetrics
import android.view.View
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.LinearSmoothScroller
import androidx.recyclerview.widget.RecyclerView
import com.lolaspeak.lolaspeak.components.LocalizedActivity
import com.lolaspeak.lolaspeak.components.RecyclerViewSpacerItemDecoration
import com.lolaspeak.lolaspeak.databinding.ActivityHallOfFameBinding
import com.lolaspeak.lolaspeak.extensions.performHapticFeedback
import com.lolaspeak.lolaspeak.helpers.UIHelper
import com.lolaspeak.lolaspeak.modules.achievement.model.AchievementItem
import com.lolaspeak.lolaspeak.modules.achievement.model.AchievementKind
import com.lolaspeak.lolaspeak.modules.achievementlist.adapters.AchievementListAdapter
import com.lolaspeak.lolaspeak.modules.halloffame.HallOfFameConfigurator
import com.lolaspeak.lolaspeak.modules.halloffame.interactor.HallOfFameInteractorInput
import com.lolaspeak.lolaspeak.modules.halloffame.router.HallOfFameRouterInput

class HallOfFameActivity : LocalizedActivity(), HallOfFameActivityInput {

    private lateinit var interactor: HallOfFameInteractorInput
    private lateinit var router: HallOfFameRouterInput
    private lateinit var binding: ActivityHallOfFameBinding
    private lateinit var loscarAwardsAdapter: AchievementListAdapter
    private lateinit var lordOfTimeAdapter: AchievementListAdapter
    private lateinit var pronunciationGuruAdapter: AchievementListAdapter
    private lateinit var speakingMasterAdapter: AchievementListAdapter
    private lateinit var streakPowerAdapter: AchievementListAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityHallOfFameBinding.inflate(layoutInflater)
        setContentView(binding.root)
        HallOfFameConfigurator.configure(this)
        configureView()
    }

    fun configure(interactor: HallOfFameInteractorInput, router: HallOfFameRouterInput) {
        this.interactor = interactor
        this.router = router
    }

    private fun configureView() {
        binding.closeButton.setOnClickListener {
            interactor.close()
        }
        configureLoscarAwards()
        configureLordOfTime()
        configurePronunciationGuru()
        configureSpeakingMaster()
        configureStreakPower()
    }

    private fun configureLoscarAwards() {
        binding.loscarAwardsContainer.setOnHeaderClickListener {
            binding.loscarAwardsContainer.performHapticFeedback()
            interactor.openAchievementList(AchievementKind.LOSCAR_AWARDS)
        }
        binding.loscarAwardsRecyclerView.addItemDecoration(getItemDecoration(44))
        binding.loscarAwardsRecyclerView.layoutManager = getLinearLayoutManager()
        loscarAwardsAdapter = AchievementListAdapter(
            { interactor.openAchievementList(AchievementKind.LOSCAR_AWARDS) },
            { interactor.openAchievement(it) }
        )
        binding.loscarAwardsRecyclerView.adapter = loscarAwardsAdapter
    }

    private fun configureLordOfTime() {
        binding.lordOfTimeContainer.setOnHeaderClickListener {
            binding.lordOfTimeContainer.performHapticFeedback()
            interactor.openAchievementList(AchievementKind.LORD_OF_TIME)
        }
        binding.lordOfTimeRecyclerView.addItemDecoration(getItemDecoration(8))
        binding.lordOfTimeRecyclerView.layoutManager = getLinearLayoutManager()
        lordOfTimeAdapter = AchievementListAdapter(
            { interactor.openAchievementList(AchievementKind.LORD_OF_TIME) },
            { interactor.openAchievement(it) }
        )
        binding.lordOfTimeRecyclerView.adapter = lordOfTimeAdapter
    }

    private fun configurePronunciationGuru() {
        binding.pronunciationGuruContainer.setOnHeaderClickListener {
            binding.pronunciationGuruContainer.performHapticFeedback()
            interactor.openAchievementList(AchievementKind.PRONUNCIATION_GURU)
        }
        binding.pronunciationGuruRecyclerView.addItemDecoration(getItemDecoration(8))
        binding.pronunciationGuruRecyclerView.layoutManager = getLinearLayoutManager()
        pronunciationGuruAdapter = AchievementListAdapter(
            { interactor.openAchievementList(AchievementKind.PRONUNCIATION_GURU) },
            { interactor.openAchievement(it) }
        )
        binding.pronunciationGuruRecyclerView.adapter = pronunciationGuruAdapter
    }

    private fun configureSpeakingMaster() {
        binding.speakingMasterContainer.setOnHeaderClickListener {
            binding.speakingMasterContainer.performHapticFeedback()
            interactor.openAchievementList(AchievementKind.SPEAKING_MASTER)
        }
        binding.speakingMasterRecyclerView.addItemDecoration(getItemDecoration(8))
        binding.speakingMasterRecyclerView.layoutManager = getLinearLayoutManager()
        speakingMasterAdapter = AchievementListAdapter(
            { interactor.openAchievementList(AchievementKind.SPEAKING_MASTER) },
            { interactor.openAchievement(it) }
        )
        binding.speakingMasterRecyclerView.adapter = speakingMasterAdapter
    }

    private fun configureStreakPower() {
        binding.streakPowerContainer.setOnHeaderClickListener {
            binding.streakPowerContainer.performHapticFeedback()
            interactor.openAchievementList(AchievementKind.STREAKS_POWER)
        }
        binding.streakPowerRecyclerView.addItemDecoration(getItemDecoration(8))
        binding.streakPowerRecyclerView.layoutManager = getLinearLayoutManager()
        streakPowerAdapter = AchievementListAdapter(
            { interactor.openAchievementList(AchievementKind.STREAKS_POWER) },
            { interactor.openAchievement(it) }
        )
        binding.streakPowerRecyclerView.adapter = streakPowerAdapter
    }

    private fun getLinearLayoutManager(): LinearLayoutManager {
        return LinearLayoutManager(this, LinearLayoutManager.HORIZONTAL, false)
    }

    private fun getItemDecoration(horizontalSpacing: Int): RecyclerViewSpacerItemDecoration {
        return RecyclerViewSpacerItemDecoration(
            0,
            UIHelper.dip2px(this, horizontalSpacing.toFloat()),
            false
        )
    }

    private fun smoothScrollToPosition(recyclerView: RecyclerView, position: Int) {
        val smoothScroller = object : LinearSmoothScroller(this) {
            override fun getHorizontalSnapPreference(): Int {
                return SNAP_TO_START
            }

            override fun calculateSpeedPerPixel(displayMetrics: DisplayMetrics): Float {
                return 100.0f / displayMetrics.densityDpi
            }
        }
        recyclerView.postDelayed({
            smoothScroller.targetPosition = position
            val layoutManager = recyclerView.layoutManager as? LinearLayoutManager
            layoutManager?.startSmoothScroll(smoothScroller)
        }, 300L)
    }

    override fun displayLoscarAwards(loscarAwardsItems: List<AchievementItem>) {
        loscarAwardsAdapter.submitList(loscarAwardsItems)
        smoothScrollToPosition(
            binding.loscarAwardsRecyclerView,
            loscarAwardsAdapter.inProgressItemPosition
        )
    }

    override fun displayCourse(courseId: Int) {
        router.openCourse(courseId)
    }

    override fun displayLordOfTime(lordOfTimeItems: List<AchievementItem>) {
        lordOfTimeAdapter.submitList(lordOfTimeItems)
        smoothScrollToPosition(
            binding.lordOfTimeRecyclerView,
            lordOfTimeAdapter.inProgressItemPosition
        )
    }

    override fun displayPronunciationGuru(pronunciationGuruItems: List<AchievementItem>) {
        pronunciationGuruAdapter.submitList(pronunciationGuruItems)
        smoothScrollToPosition(
            binding.pronunciationGuruRecyclerView,
            pronunciationGuruAdapter.inProgressItemPosition
        )
    }

    override fun displaySpeakingMaster(speakingMasterItems: List<AchievementItem>) {
        speakingMasterAdapter.submitList(speakingMasterItems)
        smoothScrollToPosition(
            binding.speakingMasterRecyclerView,
            speakingMasterAdapter.inProgressItemPosition
        )
    }

    override fun displayStreakPower(streakPowerItems: List<AchievementItem>) {
        streakPowerAdapter.submitList(streakPowerItems)
        smoothScrollToPosition(
            binding.streakPowerRecyclerView,
            streakPowerAdapter.inProgressItemPosition
        )
    }

    override fun displayAchievementsList(achievements: List<Parcelable>) {
        router.openAchievementsList(achievements)
    }

    override fun displayAchievement(item: AchievementItem, isNew: Boolean) {
        router.openAchievement(item, isNew)
    }

    override fun onResume() {
        super.onResume()
        interactor.onResume()
        smoothScrollToPosition(
            binding.loscarAwardsRecyclerView,
            loscarAwardsAdapter.inProgressItemPosition
        )
        smoothScrollToPosition(
            binding.lordOfTimeRecyclerView,
            lordOfTimeAdapter.inProgressItemPosition
        )
        smoothScrollToPosition(
            binding.pronunciationGuruRecyclerView,
            pronunciationGuruAdapter.inProgressItemPosition
        )
        smoothScrollToPosition(
            binding.speakingMasterRecyclerView,
            speakingMasterAdapter.inProgressItemPosition
        )
        smoothScrollToPosition(
            binding.streakPowerRecyclerView,
            streakPowerAdapter.inProgressItemPosition
        )
    }

    override fun close() {
        router.close()
    }

    override fun displayLoaderState(visible: Boolean) {
        binding.loader.visibility = if (visible) View.VISIBLE else View.GONE
    }
}
