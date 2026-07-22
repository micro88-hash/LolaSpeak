package com.lolaspeak.lolaspeak.modules.leaderboard.networking

import com.lolaspeak.lolaspeak.networking.NetworkApiService
import com.lolaspeak.lolaspeak.networking.model.common.OkResponse
import com.lolaspeak.lolaspeak.networking.model.leaderboard.LeaderboardAvatarRequest
import com.lolaspeak.lolaspeak.networking.model.leaderboard.LeaderboardAvatarResponse
import com.lolaspeak.lolaspeak.networking.model.leaderboard.LeaderboardMyXpResponse
import com.lolaspeak.lolaspeak.networking.model.leaderboard.LeaderboardResponse
import com.lolaspeak.lolaspeak.networking.model.leaderboard.LeaderboardResultResponse
import com.lolaspeak.lolaspeak.networking.model.leaderboard.LeaderboardUsernameRequest
import com.lolaspeak.lolaspeak.networking.model.leaderboard.LeaderboardUsernameResponse

class LeaderboardNetworking(
    private val apiService: NetworkApiService
) : LeaderboardNetworkingInput {

    override suspend fun getLeaderboard(): LeaderboardResponse? {
        return (try {
            apiService.getLeaderboard()
        } catch (e: Exception) {
            null
        })
    }

    override suspend fun getLeaderboardMyXp(): LeaderboardMyXpResponse? {
        return (try {
            apiService.getLeaderboardMyXp()
        } catch (e: Exception) {
            null
        })
    }

    override suspend fun generateLeaderboardAvatar(): LeaderboardAvatarResponse? {
        return (try {
            apiService.generateLeaderboardAvatar()
        } catch (e: Exception) {
            null
        })
    }

    override suspend fun generateLeaderboardUsername(): LeaderboardUsernameResponse? {
        return (try {
            apiService.generateLeaderboardUsername()
        } catch (e: Exception) {
            null
        })
    }

    override suspend fun saveLeaderboardAvatar(avatarUrl: String): OkResponse? {
        return (try {
            apiService.saveLeaderboardAvatar(LeaderboardAvatarRequest(avatarUrl))
        } catch (e: Exception) {
            null
        })
    }

    override suspend fun saveLeaderboardUsername(username: String): OkResponse? {
        return (try {
            apiService.saveLeaderboardUsername(LeaderboardUsernameRequest(username))
        } catch (e: Exception) {
            null
        })
    }

    override suspend fun startLeaderboardCompetition(): OkResponse? {
        return (try {
            apiService.startLeaderboardCompetition()
        } catch (e: Exception) {
            null
        })
    }

    override suspend fun checkLeaderboardResult(): LeaderboardResultResponse? {
        return (try {
            apiService.checkLeaderboardResult()
        } catch (e: Exception) {
            null
        })
    }

    override suspend fun notifyLeaderboardResultSeen(): OkResponse? {
        return (try {
            apiService.notifyLeaderboardResultSeen()
        } catch (e: Exception) {
            null
        })
    }
}
