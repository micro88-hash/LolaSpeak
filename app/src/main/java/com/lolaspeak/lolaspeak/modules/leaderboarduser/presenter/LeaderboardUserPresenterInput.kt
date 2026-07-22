package com.lolaspeak.lolaspeak.modules.leaderboarduser.presenter

interface LeaderboardUserPresenterInput {
    fun close()
    fun presentOnboardingMode()
    fun presentEditMode()
    fun presentGenerateScreen()
    fun presentInvitationScreen()
    fun presentLeaderboardScreen()
    fun presentAvatar(avatarUrl: String)
    fun presentUsername(username: String)
}
