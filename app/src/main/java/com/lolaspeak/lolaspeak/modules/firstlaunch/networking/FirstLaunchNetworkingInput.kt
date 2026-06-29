package com.lolaspeak.lolaspeak.modules.firstlaunch.networking

import com.lolaspeak.lolaspeak.networking.model.common.OkResponse
import com.lolaspeak.lolaspeak.networking.model.firstlaunch.FirstLaunchResponse
import com.lolaspeak.lolaspeak.networking.model.firstlaunch.HowDidYouFindAndAgeResponse
import com.lolaspeak.lolaspeak.networking.model.firstlaunch.HowsResponse
import com.lolaspeak.lolaspeak.networking.model.firstlaunch.StruggleResponse
import com.lolaspeak.lolaspeak.networking.model.firstlaunch.WhysResponse
import java.util.List
import kotlin.Unit
import kotlin.coroutines.Continuation
interface FirstLaunchNetworkingInput {

    suspend fun getData(): Any
    suspend fun getFirstLaunchHows(): Any
    suspend fun getFirstLaunchWhys(): Any
    suspend fun getHowDidYouFindAndAge(): Any
    suspend fun getStruggles(): Any
    suspend fun saveAge(i: Int): Any
    suspend fun saveFavoriteTopics(list: List<Integer>): Any
    suspend fun saveFirstLaunchHows(list: List<Integer>): Any
    suspend fun saveFirstLaunchWhys(list: List<Integer>): Any
    suspend fun saveHowYouFind(i: Int): Any
    suspend fun saveNotifications(z: Boolean, str: String): Any
    suspend fun saveOnboardingFinished(str: String): Any
    suspend fun savePracticeGoal(str: String): Any
    suspend fun saveUserStruggles(list: List<Integer>): Any
    suspend fun saveUsername(str: String): Any
    suspend fun saveUsersLevel(str: String): Any
}
