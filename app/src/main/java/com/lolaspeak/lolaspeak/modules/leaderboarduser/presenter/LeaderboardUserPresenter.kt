package com.lolaspeak.lolaspeak.modules.leaderboarduser.presenter

import com.lolaspeak.lolaspeak.modules.leaderboarduser.activity.LeaderboardUserActivityInput
import java.lang.ref.WeakReference

class LeaderboardUserPresenter(
    private val activity: WeakReference<LeaderboardUserActivityInput>
) : LeaderboardUserPresenterInput {

    override fun close() {
        activity.get()?.close()
    }

    override fun presentOnboardingMode() {
        activity.get()?.displayOnboardingMode()
    }

    override fun presentEditMode() {
        activity.get()?.displayEditMode()
    }

    override fun presentGenerateScreen() {
        activity.get()?.displayGenerateScreen()
    }

    override fun presentInvitationScreen() {
        activity.get()?.displayInvitationScreen()
    }

    override fun presentLeaderboardScreen() {
        activity.get()?.displayLeaderboardScreen()
    }

    override fun presentAvatar(avatarUrl: String) {
        activity.get()?.displayAvatar(avatarUrl)
    }

    override fun presentUsername(username: String) {
        activity.get()?.displayUsername(username)
    }
}
