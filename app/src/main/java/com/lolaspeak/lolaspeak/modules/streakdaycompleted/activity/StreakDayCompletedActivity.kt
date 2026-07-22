package com.lolaspeak.lolaspeak.modules.streakdaycompleted.activity

import android.os.Bundle
import com.lolaspeak.lolaspeak.components.LocalizedActivity
import com.lolaspeak.lolaspeak.databinding.ActivityStreakDayCompletedBinding
import com.lolaspeak.lolaspeak.helpers.BackgroundFactory
import com.lolaspeak.lolaspeak.modules.streakdaycompleted.StreakDayCompletedConfigurator
import com.lolaspeak.lolaspeak.modules.streakdaycompleted.interactor.StreakDayCompletedInteractorInput
import com.lolaspeak.lolaspeak.modules.streakdaycompleted.router.StreakDayCompletedRouterInput
import com.lolaspeak.lolaspeak.networking.model.streak.StreakData
import com.lolaspeak.lolaspeak.networking.model.streak.StreaksReachedGoal

class StreakDayCompletedActivity : LocalizedActivity(), StreakDayCompletedActivityInput {

    private lateinit var interactor: StreakDayCompletedInteractorInput
    private lateinit var router: StreakDayCompletedRouterInput
    private lateinit var binding: ActivityStreakDayCompletedBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityStreakDayCompletedBinding.inflate(layoutInflater)
        setContentView(binding.root)
        StreakDayCompletedConfigurator.configure(this)
        configureView()
        interactor.initialize()
    }

    fun configure(
        interactor: StreakDayCompletedInteractorInput,
        router: StreakDayCompletedRouterInput
    ) {
        this.interactor = interactor
        this.router = router
    }

    private fun configureView() {
        binding.closeButton.setOnClickListener {
            interactor.close()
        }
        binding.continueButton.background = BackgroundFactory.primaryButton(this)
        binding.continueButton.setOnClickListener {
            interactor.requestContinue()
        }
        binding.usersStreakComponent.hideIconButton()
        binding.usersStreakComponent.setOnShareClickListener {
            interactor.requestShareStreak()
        }
    }

    override fun close() {
        router.close()
    }

    override fun displayShareStreak(currentStreaksCount: Int) {
        router.openShareStreak(currentStreaksCount)
    }

    override fun displayUserStreak(
        currentStreaksCount: Int,
        lastWeek: List<StreakData>,
        challengeStreaksDays: List<Int>,
        challengeStreaksProgress: Int
    ) {
        binding.usersStreakComponent.setData(
            currentStreaksCount,
            0,
            lastWeek,
            challengeStreaksDays,
            challengeStreaksProgress
        )
        if (currentStreaksCount == 1) {
            binding.usersStreakComponent.showChallengeStartedText()
        }
    }

    override fun displayStreakAward(reachedGoal: StreaksReachedGoal) {
        router.openStreakAward(reachedGoal)
    }

    companion object {
        const val STREAK_PROGRESS_EXTRA = "STREAK_PROGRESS_EXTRA"
    }
}
