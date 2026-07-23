package com.lolaspeak.lolaspeak.modules.achievementlist.activity

import android.os.Bundle
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.ConcatAdapter
import androidx.recyclerview.widget.GridLayoutManager
import com.lolaspeak.lolaspeak.R
import com.lolaspeak.lolaspeak.components.GenericListHeaderAdapter
import com.lolaspeak.lolaspeak.components.LocalizedActivity
import com.lolaspeak.lolaspeak.databinding.ActivityAchievementListBinding
import com.lolaspeak.lolaspeak.extensions.isRtl
import com.lolaspeak.lolaspeak.modules.achievement.model.AchievementItem
import com.lolaspeak.lolaspeak.modules.achievement.model.AchievementKind
import com.lolaspeak.lolaspeak.modules.achievementlist.AchievementListConfigurator
import com.lolaspeak.lolaspeak.modules.achievementlist.adapters.AchievementListAdapter
import com.lolaspeak.lolaspeak.modules.achievementlist.interactor.AchievementListInteractorInput
import com.lolaspeak.lolaspeak.modules.achievementlist.router.AchievementListRouterInput
import com.r0adkll.slidr.Slidr

class AchievementListActivity : LocalizedActivity(), AchievementListActivityInput {

    private lateinit var interactor: AchievementListInteractorInput
    private lateinit var router: AchievementListRouterInput
    private lateinit var binding: ActivityAchievementListBinding
    private lateinit var achievementsHeaderAdapter: GenericListHeaderAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityAchievementListBinding.inflate(layoutInflater)
        setContentView(binding.root)
        if (!resources.isRtl) {
            Slidr.attach(this)
        }
        AchievementListConfigurator.configure(this)
        configureView()
        interactor.initialize()
    }

    fun configure(interactor: AchievementListInteractorInput, router: AchievementListRouterInput) {
        this.interactor = interactor
        this.router = router
    }

    private fun configureView() {
        ViewCompat.setOnApplyWindowInsetsListener(binding.awardsRecyclerView) { v, insets ->
            val systemBars = insets.getInsets(
                WindowInsetsCompat.Type.systemBars() or WindowInsetsCompat.Type.displayCutout()
            )
            v.setPadding(v.paddingLeft, systemBars.top, v.paddingRight, systemBars.bottom)
            insets
        }
        val gridLayoutManager = GridLayoutManager(this, 3, GridLayoutManager.VERTICAL, false)
        gridLayoutManager.spanSizeLookup = object : GridLayoutManager.SpanSizeLookup() {
            override fun getSpanSize(position: Int): Int {
                return if (position == 0) 3 else 1
            }
        }
        binding.awardsRecyclerView.layoutManager = gridLayoutManager
        achievementsHeaderAdapter = GenericListHeaderAdapter {
            interactor.close()
        }
    }

    override fun close() {
        router.close()
    }

    override fun displayAchievements(items: List<AchievementItem>) {
        val kind = items.firstOrNull()?.kind ?: AchievementKind.LOSCAR_AWARDS
        achievementsHeaderAdapter.setTitleText(
            resources.getString(
                when (kind) {
                    AchievementKind.LOSCAR_AWARDS -> R.string.screen_profile_progress_hall_of_fame_loscar_awards
                    AchievementKind.LORD_OF_TIME -> R.string.achievements_lord_of_time_title
                    AchievementKind.PRONUNCIATION_GURU -> R.string.achievements_pronunciation_guru_title
                    AchievementKind.SPEAKING_MASTER -> R.string.achievements_speaking_master_title
                    AchievementKind.STREAKS_POWER -> R.string.achievements_streak_power_title
                    AchievementKind.UNSPEAKABLE -> R.string.achievements_word_wizard_title
                }
            )
        )
        val achievementListAdapter = AchievementListAdapter(
            onItemClicked = { item ->
                interactor.openAchievement(item)
            },
            centerItems = true
        )
        binding.awardsRecyclerView.adapter = ConcatAdapter(achievementsHeaderAdapter, achievementListAdapter)
        achievementListAdapter.submitList(items)
    }

    override fun displayCourse(courseId: Int) {
        router.openCourse(courseId)
    }

    override fun displayAchievement(item: AchievementItem) {
        router.openAchievement(item)
    }

    companion object {
        const val ACHIEVEMENTS_LIST_EXTRA = "ACHIEVEMENTS_LIST_EXTRA"
    }
}
