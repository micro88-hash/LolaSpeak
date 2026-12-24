package com.lolaspeak.lolaspeak.modules.firstlaunch.networking

import android.util.Log
import com.lolaspeak.lolaspeak.database.entity.firstlaunch.UserPreferencesRow
import com.lolaspeak.lolaspeak.networking.BackendService
import com.lolaspeak.lolaspeak.networking.model.common.OkResponse
import com.lolaspeak.lolaspeak.networking.model.firstlaunch.AgeRequest
import com.lolaspeak.lolaspeak.networking.model.firstlaunch.FirstLaunchResponse
import com.lolaspeak.lolaspeak.networking.model.firstlaunch.HowDidYouFindAndAgeResponse
import com.lolaspeak.lolaspeak.networking.model.firstlaunch.HowDidYouFindRequest
import com.lolaspeak.lolaspeak.networking.model.firstlaunch.HowsRequest
import com.lolaspeak.lolaspeak.networking.model.firstlaunch.HowsResponse
import com.lolaspeak.lolaspeak.networking.model.firstlaunch.NotificationRequest
import com.lolaspeak.lolaspeak.networking.model.firstlaunch.PracticeGoalRequest
import com.lolaspeak.lolaspeak.networking.model.firstlaunch.StruggleResponse
import com.lolaspeak.lolaspeak.networking.model.firstlaunch.StrugglesRequest
import com.lolaspeak.lolaspeak.networking.model.firstlaunch.TopicsRequest
import com.lolaspeak.lolaspeak.networking.model.firstlaunch.UsernameRequest
import com.lolaspeak.lolaspeak.networking.model.firstlaunch.UsersLevelRequest
import com.lolaspeak.lolaspeak.networking.model.firstlaunch.WhysRequest
import com.lolaspeak.lolaspeak.networking.model.firstlaunch.WhysResponse

class FirstLaunchNetworking(
    private val apiService: BackendService
) : FirstLaunchNetworkingInput {

    override suspend fun getData(): FirstLaunchResponse? {
        return try {
            apiService.getFirstLaunchData()
        } catch (_: Exception) {
            null
        }
    }

    override suspend fun getFirstLaunchHows(): HowsResponse? {
        return try {
            apiService.getFirstLaunchHows()
        } catch (_: Exception) {
            null
        }
    }

    override suspend fun getFirstLaunchWhys(): WhysResponse? {
        return try {
            apiService.getFirstLaunchWhys()
        } catch (_: Exception) {
            null
        }
    }

    override suspend fun getStruggles(): StruggleResponse? {
        return try {
            apiService.getStruggles()
        } catch (_: Exception) {
            null
        }
    }

    override suspend fun getHowDidYouFindAndAge(): HowDidYouFindAndAgeResponse? {
        return try {
            apiService.getHowDidYouFindAndAge()
        } catch (_: Exception) {
            null
        }
    }

    override suspend fun saveUsername(name: String) {
        try {
            apiService.saveUsername(UsernameRequest(name))
        } catch (_: Exception) {
        }
    }

    override suspend fun saveNotifications(enabled: Boolean, time: String) {
        try {
            apiService.saveNotifications(NotificationRequest(enabled, time))
        } catch (_: Exception) {
        }
    }

    override suspend fun saveUsersLevel(level: String) {
        try {
            apiService.saveUsersLevel(UsersLevelRequest(level))
        } catch (_: Exception) {
        }
    }

    override suspend fun saveFavoriteTopics(ids: List<Int>) {
        try {
            apiService.saveFavoriteTopics(TopicsRequest(ids))
        } catch (_: Exception) {
        }
    }

    override suspend fun savePracticeGoal(practiceGoal: String) {
        try {
            apiService.savePracticeGoal(PracticeGoalRequest(practiceGoal))
        } catch (_: Exception) {
        }
    }

    override suspend fun saveUserStruggles(struggles: List<Int>) {
        try {
            apiService.saveUserStruggles(StrugglesRequest(struggles))
        } catch (_: Exception) {
        }
    }

    override suspend fun saveFirstLaunchHows(hows: List<Int>) {
        try {
            apiService.saveFirstLaunchHows(HowsRequest(hows))
        } catch (_: Exception) {
        }
    }

    override suspend fun saveFirstLaunchWhys(whys: List<Int>) {
        try {
            apiService.saveFirstLaunchWhys(WhysRequest(whys))
        } catch (_: Exception) {
        }
    }

    override suspend fun saveHowYouFind(howYouFind: Int) {
        try {
            apiService.saveHowDidYouFind(HowDidYouFindRequest(howYouFind))
        } catch (_: Exception) {
        }
    }

    override suspend fun saveAge(age: Int) {
        try {
            apiService.saveAge(AgeRequest(age))
        } catch (_: Exception) {
        }
    }

    override suspend fun getSavedPreferences(): UserPreferencesRow? {
        return try {
            apiService.getUserPreferences()
        } catch (_: Exception) {
            null
        }
    }

    override suspend fun saveOnboardingFinished(id: String): OkResponse? {
        return try {
            val response = apiService.saveOnboardingFinished()
            Log.d(">>>>>", "saveOnboardingFinished sent, id: $id, ok: ${response.ok}")
            response
        } catch (e: Exception) {
            Log.d(">>>>>", "saveOnboardingFinished failed, id: $id, exception: ${e.message}")
            e.printStackTrace()
            null
        }
    }
}
