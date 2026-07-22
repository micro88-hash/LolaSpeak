package com.lolaspeak.lolaspeak.modules.leaderboarduser.activity

interface LeaderboardUserActivityInput {
    fun close()
    fun displayOnboardingMode()
    fun displayEditMode()
    fun displayGenerateScreen()
    fun displayInvitationScreen()
    fun displayLeaderboardScreen()
    fun displayAvatar(avatarUrl: String)
    fun displayUsername(username: String)
}
