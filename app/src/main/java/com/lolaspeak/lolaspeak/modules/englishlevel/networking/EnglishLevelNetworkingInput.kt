package com.lolaspeak.lolaspeak.modules.englishlevel.networking

import com.lolaspeak.lolaspeak.networking.model.users.UsersLevelResponse
import kotlin.Unit
import kotlin.coroutines.Continuation
interface EnglishLevelNetworkingInput {

    suspend fun getUsersLevel(): Any
    suspend fun saveUsersLevel(str: String): Any
}
