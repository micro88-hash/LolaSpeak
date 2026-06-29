package com.lolaspeak.lolaspeak.modules.leaderboarduser.activity

import io.sentry.protocol.User
interface LeaderboardUserActivityInput {

    fun close(): Unit
    fun displayAvatar(avatarUrl: String): Unit
    fun displayEditMode(): Unit
    fun displayGenerateScreen(): Unit
    fun displayInvitationScreen(): Unit
    fun displayLeaderboardScreen(): Unit
    fun displayOnboardingMode(): Unit
    fun displayUsername(username: String): Unit
}
