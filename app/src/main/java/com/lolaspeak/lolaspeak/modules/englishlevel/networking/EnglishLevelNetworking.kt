package com.lolaspeak.lolaspeak.modules.englishlevel.networking

import com.lolaspeak.lolaspeak.networking.NetworkApiService
import com.lolaspeak.lolaspeak.networking.model.firstlaunch.UsersLevelRequest
import com.lolaspeak.lolaspeak.networking.model.users.UsersLevelResponse

class EnglishLevelNetworking(
    private val apiService: NetworkApiService
) : EnglishLevelNetworkingInput {

    override suspend fun getUsersLevel(): UsersLevelResponse? {
        return try {
            apiService.getUsersLevel()
        } catch (e: Exception) {
            null
        }
    }

    override suspend fun saveUsersLevel(level: String) {
        try {
            apiService.saveUsersLevel(UsersLevelRequest(level))
        } catch (e: Exception) {
        }
    }
}
