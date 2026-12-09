package com.lolaspeak.lolaspeak.modules.leaderboarduser.activity

import android.os.Bundle
import android.view.View
import com.lolaspeak.lolaspeak.R
import com.lolaspeak.lolaspeak.components.LocalizedActivity
import com.lolaspeak.lolaspeak.databinding.ActivityLeaderboardUserBinding
import com.lolaspeak.lolaspeak.extensions.performHapticFeedback
import com.lolaspeak.lolaspeak.helpers.BackgroundFactory
import com.lolaspeak.lolaspeak.modules.leaderboarduser.LeaderboardUserConfigurator
import com.lolaspeak.lolaspeak.modules.leaderboarduser.interactor.LeaderboardUserInteractorInput
import com.lolaspeak.lolaspeak.modules.leaderboarduser.router.LeaderboardUserRouterInput
import com.lolaspeak.lolaspeak.networking.DownloadImageTask

class LeaderboardUserActivity : LocalizedActivity(), LeaderboardUserActivityInput {

    private lateinit var interactor: LeaderboardUserInteractorInput
    private lateinit var router: LeaderboardUserRouterInput
    private lateinit var binding: ActivityLeaderboardUserBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityLeaderboardUserBinding.inflate(layoutInflater)
        setContentView(binding.root)
        LeaderboardUserConfigurator.configure(this)
        configureView()
        interactor.initialize()
    }

    fun configure(interactor: LeaderboardUserInteractorInput, router: LeaderboardUserRouterInput) {
        this.interactor = interactor
        this.router = router
    }

    private fun configureView() {
        binding.editBackButton.setOnClickListener {
            it.performHapticFeedback()
            interactor.trackLeaderboardUserInfoCloseEvent()
            interactor.requestInvitationScreen()
        }
        binding.editCloseButton.setOnClickListener {
            interactor.trackLeaderboardUserInfoCloseEvent()
            interactor.requestToClose()
        }
        binding.avatarUpdateButton.setOnClickListener {
            it.performHapticFeedback()
            interactor.requestGenerateAvatar()
        }
        binding.usernameUpdateButton.setOnClickListener {
            it.performHapticFeedback()
            interactor.requestGenerateUsername()
        }
        binding.invitationNextButton.background = BackgroundFactory.primaryButton(this)
        binding.editContinueButton.background = BackgroundFactory.primaryButton(this)
        binding.usernameUpdateButton.background = BackgroundFactory.cardViewNormal(this)
        binding.generateUsernameText.background = BackgroundFactory.listItemNormal(this)
        binding.avatarUpdateButton.background = BackgroundFactory.cardViewNormal(this)
        binding.generateAvatarText.background = BackgroundFactory.listItemNormal(this)
    }

    override fun close() {
        router.close()
    }

    override fun displayOnboardingMode() {
        binding.invitationCloseButton.setOnClickListener {
            interactor.trackLeaderboardJoinCloseEvent()
            interactor.requestToClose()
        }
        binding.invitationNoThanks.setOnClickListener {
            it.performHapticFeedback()
            interactor.trackLeaderboardJoinCloseEvent()
            interactor.requestToClose()
        }
        binding.invitationNextButton.setOnClickListener {
            it.performHapticFeedback()
            interactor.requestGenerateScreen()
        }
        binding.editBackButton.visibility = View.VISIBLE
        binding.editCloseButton.visibility = View.GONE
        binding.editContinueButton.setText(R.string.screen_leaderboard_join_weekly_tournaments)
        binding.editContinueButton.setOnClickListener {
            it.performHapticFeedback()
            interactor.requestCompetitionStart()
        }
    }

    override fun displayEditMode() {
        binding.mainPager.removeViewAt(0)
        binding.editBackButton.visibility = View.GONE
        binding.editCloseButton.visibility = View.VISIBLE
        binding.editContinueButton.setText(R.string.common_save)
        binding.editContinueButton.setOnClickListener {
            it.performHapticFeedback()
            interactor.requestSaveChanges()
        }
    }

    override fun displayGenerateScreen() {
        binding.mainPager.currentItem = 1
    }

    override fun displayInvitationScreen() {
        binding.mainPager.currentItem = 0
    }

    override fun displayLeaderboardScreen() {
        router.openLeaderboardScreen()
    }

    override fun displayAvatar(avatarUrl: String) {
        DownloadImageTask(binding.avatarImage).execute(avatarUrl)
    }

    override fun displayUsername(username: String) {
        binding.usernameTextView.text = username
    }

    companion object {
        const val IS_EDIT_MODE_EXTRA = "IS_EDIT_MODE_EXTRA"
        const val AVATAR_URL_EXTRA = "AVATAR_URL_EXTRA"
        const val USERNAME_EXTRA = "USERNAME_EXTRA"
    }
}
