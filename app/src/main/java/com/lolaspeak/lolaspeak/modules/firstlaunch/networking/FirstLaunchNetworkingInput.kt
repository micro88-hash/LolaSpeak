package com.lolaspeak.lolaspeak.modules.firstlaunch.networking

import com.lolaspeak.lolaspeak.database.entity.firstlaunch.UserPreferencesRow
import com.lolaspeak.lolaspeak.networking.model.common.OkResponse
import com.lolaspeak.lolaspeak.networking.model.firstlaunch.FirstLaunchResponse
import com.lolaspeak.lolaspeak.networking.model.firstlaunch.HowDidYouFindAndAgeResponse
import com.lolaspeak.lolaspeak.networking.model.firstlaunch.HowsResponse
import com.lolaspeak.lolaspeak.networking.model.firstlaunch.StruggleResponse
import com.lolaspeak.lolaspeak.networking.model.firstlaunch.WhysResponse

interface FirstLaunchNetworkingInput {

    suspend fun getData(): FirstLaunchResponse?
    suspend fun getFirstLaunchHows(): HowsResponse?
    suspend fun getFirstLaunchWhys(): WhysResponse?
    suspend fun getStruggles(): StruggleResponse?
    suspend fun getHowDidYouFindAndAge(): HowDidYouFindAndAgeResponse?
    suspend fun saveUsername(name: String)
    suspend fun saveNotifications(enabled: Boolean, time: String)
    suspend fun saveUsersLevel(level: String)
    suspend fun saveFavoriteTopics(ids: List<Int>)
    suspend fun savePracticeGoal(practiceGoal: String)
    suspend fun saveUserStruggles(struggles: List<Int>)
    suspend fun saveFirstLaunchHows(hows: List<Int>)
    suspend fun saveFirstLaunchWhys(whys: List<Int>)
    suspend fun saveHowYouFind(howYouFind: Int)
    suspend fun saveAge(age: Int)
    suspend fun saveOnboardingFinished(id: String): OkResponse?

    /** Answers saved so far (DB table user_preferences); null when they cannot be read. */
    suspend fun getSavedPreferences(): UserPreferencesRow?
}
