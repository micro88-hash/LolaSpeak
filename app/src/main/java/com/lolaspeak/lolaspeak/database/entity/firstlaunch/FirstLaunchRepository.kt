package com.lolaspeak.lolaspeak.database.entity.firstlaunch

import com.google.gson.Gson
import com.google.gson.JsonArray
import com.google.gson.JsonElement
import com.google.gson.JsonParser
import com.google.gson.reflect.TypeToken
import com.lolaspeak.lolaspeak.database.BackendDatabase
import com.lolaspeak.lolaspeak.networking.model.common.OkResponse
import com.lolaspeak.lolaspeak.networking.model.firstlaunch.FirstLaunchResponse
import com.lolaspeak.lolaspeak.networking.model.firstlaunch.HowDidYouFindAndAgeResponse
import com.lolaspeak.lolaspeak.networking.model.firstlaunch.HowsResponse
import com.lolaspeak.lolaspeak.networking.model.firstlaunch.StruggleResponse
import com.lolaspeak.lolaspeak.networking.model.firstlaunch.WhysResponse
import java.util.Locale
import kotlinx.coroutines.sync.Mutex
import kotlinx.coroutines.sync.withLock

/**
 * The first-launch questionnaire (FirstLaunchActivity) without the server.
 *
 * Content: the server answers of GET /api/v1/users_preferences/first_launch, /struggles, /hows, /whys and
 * /how_you_find_us are stored in the table asset_json (rows first_launch/..., migration 17 -> 18,
 * tools/first_launch/build_first_launch.py); their images are bundled app assets. As on the server, the items
 * the user chose come back with "selected": true.
 *
 * Answers: every POST /api/v1/users_preferences/... of the questionnaire updates the one row of the table
 * user_preferences ([UserPreferencesRow]).
 */
class FirstLaunchRepository(private val db: BackendDatabase) {

    private val gson = Gson()
    private val dao get() = db.userPreferencesDao()

    /*****
     * content
     *****/

    /** Topic titles in Korean when the app language is Korean (the server answers in the app language). */
    suspend fun getFirstLaunchData(): FirstLaunchResponse {
        val name = if (Locale.getDefault().language == "ko") FIRST_LAUNCH_KO else FIRST_LAUNCH
        return gson.fromJson(document(name), FirstLaunchResponse::class.java)
    }

    suspend fun getStruggles(): StruggleResponse {
        val selected = ids(preferences().struggles)
        return gson.fromJson(withSelected(document(STRUGGLES)) { it in selected }, StruggleResponse::class.java)
    }

    suspend fun getHows(): HowsResponse {
        val selected = ids(preferences().hows)
        return gson.fromJson(withSelected(document(HOWS)) { it in selected }, HowsResponse::class.java)
    }

    suspend fun getWhys(): WhysResponse {
        val selected = ids(preferences().whys)
        return gson.fromJson(withSelected(document(WHYS)) { it in selected }, WhysResponse::class.java)
    }

    suspend fun getHowDidYouFindAndAge(): HowDidYouFindAndAgeResponse {
        val saved = preferences()
        val json = JsonParser.parseString(document(HOW_YOU_FIND_US)).asJsonObject
        val data = json.getAsJsonObject("data")
        markSelected(data.getAsJsonArray("how_you_find")) { it == saved.howYouFindId }
        markSelected(data.getAsJsonArray("age")) { it == saved.ageId }
        return gson.fromJson(json, HowDidYouFindAndAgeResponse::class.java)
    }

    /*****
     * answers
     *****/

    /** All answers given so far (an empty row before the first one). */
    suspend fun preferences(): UserPreferencesRow = dao.get() ?: UserPreferencesRow()

    suspend fun saveHowYouFind(id: Int) = update { it.copy(howYouFindId = id) }

    suspend fun saveUsername(name: String) = update { it.copy(username = name) }

    suspend fun saveAge(id: Int) = update { it.copy(ageId = id) }

    suspend fun saveEnglishLevel(level: String) = update { it.copy(englishLevel = level) }

    suspend fun saveHows(ids: List<Int>) = update { it.copy(hows = gson.toJson(ids)) }

    suspend fun saveWhys(ids: List<Int>) = update { it.copy(whys = gson.toJson(ids)) }

    suspend fun saveStruggles(ids: List<Int>) = update { it.copy(struggles = gson.toJson(ids)) }

    suspend fun saveTopics(ids: List<Int>) = update { it.copy(topics = gson.toJson(ids)) }

    suspend fun savePracticeGoal(goal: String) = update { it.copy(practiceGoal = goal) }

    suspend fun saveNotifications(enabled: Boolean, time: String) =
        update { it.copy(notificationsEnabled = enabled, notificationTime = time) }

    /** The questionnaire reached its last page: it is not shown again. */
    suspend fun saveOnboardingFinished(): OkResponse {
        update { it.copy(onboardingFinishedAt = it.onboardingFinishedAt ?: System.currentTimeMillis()) }
        return OkResponse(true)
    }

    suspend fun isOnboardingFinished(): Boolean = preferences().onboardingFinishedAt != null

    /** Ids of a JSON list column (`[1,5]`); empty for null. */
    fun ids(json: String?): List<Int> =
        json?.let { runCatching { gson.fromJson<List<Int>>(it, INT_LIST) }.getOrNull() } ?: emptyList()

    /**
     * Read-change-write of the one row under a lock: the questionnaire saves answers from parallel coroutines
     * (e.g. notifications and "onboarding finished" together), which must not overwrite each other.
     */
    private suspend fun update(change: (UserPreferencesRow) -> UserPreferencesRow) = ROW_LOCK.withLock {
        dao.save(change(preferences()).copy(id = UserPreferencesRow.ID, updatedAt = System.currentTimeMillis()))
    }

    private suspend fun document(name: String): String =
        db.assetJsonDao().get(name) ?: throw IllegalStateException("$name is not in asset_json")

    /** `{"data":[{id,...,"selected":false}]}` with "selected" set for the chosen ids. */
    private fun withSelected(document: String, isSelected: (Int) -> Boolean): JsonElement {
        val json = JsonParser.parseString(document).asJsonObject
        markSelected(json.getAsJsonArray("data"), isSelected)
        return json
    }

    private fun markSelected(items: JsonArray?, isSelected: (Int) -> Boolean) {
        items?.forEach { item ->
            val obj = item.asJsonObject
            obj.addProperty("selected", isSelected(obj.get("id").asInt))
        }
    }

    companion object {
        const val FIRST_LAUNCH = "first_launch/first_launch.json"
        const val FIRST_LAUNCH_KO = "first_launch/first_launch_ko.json"
        const val STRUGGLES = "first_launch/struggles.json"
        const val HOWS = "first_launch/hows.json"
        const val WHYS = "first_launch/whys.json"
        const val HOW_YOU_FIND_US = "first_launch/how_you_find_us.json"
        private val INT_LIST = object : TypeToken<List<Int>>() {}.type
        private val ROW_LOCK = Mutex()
    }
}
