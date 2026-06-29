package com.lolaspeak.lolaspeak.modules.leaderboard.networking

import com.lolaspeak.lolaspeak.networking.model.common.OkResponse
import com.lolaspeak.lolaspeak.networking.model.leaderboard.LeaderboardAvatarResponse
import com.lolaspeak.lolaspeak.networking.model.leaderboard.LeaderboardMyXpResponse
import com.lolaspeak.lolaspeak.networking.model.leaderboard.LeaderboardResponse
import com.lolaspeak.lolaspeak.networking.model.leaderboard.LeaderboardResultResponse
import com.lolaspeak.lolaspeak.networking.model.leaderboard.LeaderboardUsernameResponse
import io.sentry.protocol.User
import kotlin.coroutines.Continuation
interface LeaderboardNetworkingInput {

    suspend fun checkLeaderboardResult(): Any
    suspend fun generateLeaderboardAvatar(): Any
    suspend fun generateLeaderboardUsername(): Any
    suspend fun getLeaderboard(): Any
    suspend fun getLeaderboardMyXp(): Any
    suspend fun notifyLeaderboardResultSeen(): Any
    suspend fun saveLeaderboardAvatar(str: String): Any
    suspend fun saveLeaderboardUsername(str: String): Any
    suspend fun startLeaderboardCompetition(): Any
}
