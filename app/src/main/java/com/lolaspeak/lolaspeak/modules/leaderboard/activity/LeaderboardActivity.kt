package com.lolaspeak.lolaspeak.modules.leaderboard.activity

import android.os.Bundle
import android.view.View
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.lolaspeak.lolaspeak.components.LocalizedActivity
import com.lolaspeak.lolaspeak.databinding.ActivityLeaderboardBinding
import com.lolaspeak.lolaspeak.extensions.performHapticFeedback
import com.lolaspeak.lolaspeak.helpers.BackgroundFactory
import com.lolaspeak.lolaspeak.modules.leaderboard.LeaderboardConfigurator
import com.lolaspeak.lolaspeak.modules.leaderboard.interactor.LeaderboardInteractorInput
import com.lolaspeak.lolaspeak.modules.leaderboard.model.LeaderboardLeagueItem
import com.lolaspeak.lolaspeak.modules.leaderboard.model.LeaderboardUserItem
import com.lolaspeak.lolaspeak.modules.leaderboard.router.LeaderboardRouterInput

class LeaderboardActivity : LocalizedActivity(), LeaderboardActivityInput {

    private lateinit var interactor: LeaderboardInteractorInput
    private lateinit var router: LeaderboardRouterInput
    private lateinit var binding: ActivityLeaderboardBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityLeaderboardBinding.inflate(layoutInflater)
        setContentView(binding.root)
        LeaderboardConfigurator.configure(this)
        configureView()
    }

    fun configure(interactor: LeaderboardInteractorInput, router: LeaderboardRouterInput) {
        this.interactor = interactor
        this.router = router
    }

    private fun configureView() {
        ViewCompat.setOnApplyWindowInsetsListener(binding.root) { _, insets ->
            val systemBars = insets.getInsets(
                WindowInsetsCompat.Type.systemBars() or WindowInsetsCompat.Type.displayCutout()
            )
            binding.leaderboardComponent.setPadding(
                binding.leaderboardComponent.paddingLeft,
                binding.leaderboardComponent.paddingTop,
                binding.leaderboardComponent.paddingRight,
                systemBars.bottom
            )
            binding.leaderboardComponent.setTopPadding(systemBars.top)
            binding.leaderboardComponent.initCollapsableHeader()
            insets
        }
        binding.closeButton.setOnClickListener {
            interactor.requestClose()
        }
        binding.continueButton.background = BackgroundFactory.primaryButton(this)
        binding.continueButton.setOnClickListener { view ->
            view.performHapticFeedback()
            interactor.requestClose()
        }
    }

    override fun onResume() {
        super.onResume()
        interactor.initialize()
    }

    override fun close() {
        router.close()
    }

    override fun displayLoaderState(visible: Boolean) {
        binding.loader.visibility = if (visible) View.VISIBLE else View.GONE
    }

    override fun displayLeaderboard(
        endTimestamp: Long,
        leagues: List<LeaderboardLeagueItem>,
        users: List<LeaderboardUserItem>
    ) {
        binding.leaderboardComponent.setData(endTimestamp, leagues, users)
    }
}
