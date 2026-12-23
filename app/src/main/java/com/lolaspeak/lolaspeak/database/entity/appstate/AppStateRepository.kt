package com.lolaspeak.lolaspeak.database.entity.appstate

import com.google.gson.Gson
import com.google.gson.JsonObject
import com.google.gson.JsonParser
import com.lolaspeak.lolaspeak.database.BackendDatabase
import com.lolaspeak.lolaspeak.modules.languages.helpers.UserLanguageHelper
import com.lolaspeak.lolaspeak.networking.model.common.OkResponse
import com.lolaspeak.lolaspeak.networking.model.gift.GiftPromoListResponse
import com.lolaspeak.lolaspeak.networking.model.languages.SelectedLanguagesResponse
import com.lolaspeak.lolaspeak.networking.model.languages.SupportedLanguagesResponse
import com.lolaspeak.lolaspeak.networking.model.languages.UsersLanguage
import com.lolaspeak.lolaspeak.networking.model.main.HealthCheckResponse
import com.lolaspeak.lolaspeak.networking.model.leaderboard.LeaderboardMyXpResponse
import com.lolaspeak.lolaspeak.networking.model.users.UsersLevelResponse
import com.lolaspeak.lolaspeak.networking.model.purchases.PersonalOffersData
import com.lolaspeak.lolaspeak.networking.model.purchases.SubscriptionInfoData
import com.lolaspeak.lolaspeak.utils.DbLog

/**
 * Local replacement for the user-state endpoints of the backend
 * (health_check, users_preferences/onboarding, languages, promo, personal offers, subscription info).
 *
 * Everything is kept in the key/value table `app_state_info`. The server responses
 * (health_check, personal_offers, promo/list) are stored as the JSON the server returned
 * (seeded by the DB migrations, see BackendDatabase.APP_STATE_SEED_SQL) and the app's
 * actions update fields inside them.
 */
class AppStateRepository(db: BackendDatabase) {

    private val dao = db.appStateDao()
    private val gson = Gson()

    companion object {
        /** GET /api/v1/health_check response JSON */
        const val KEY_HEALTH_CHECK = "health_check"
        /** GET /api/v1/personal_offers response JSON */
        const val KEY_PERSONAL_OFFERS = "personal_offers"
        /** GET /api/v1/promo/list response JSON */
        const val KEY_PROMO_LIST = "promo_list"

        const val KEY_LANGUAGE = "language"                    // UsersLanguage JSON
        const val KEY_SECOND_LANGUAGE = "second_language"      // UsersLanguage JSON
        const val KEY_SUPPORTED_LANGUAGES = "supported_languages" // List<UsersLanguage> JSON (cached from server)
        const val KEY_ENGLISH_LEVEL = "english_level"          // e.g. BEGINNER / INTERMEDIATE / ADVANCED

        /** Server answers captured from lolametaverse.com (logs/lolametaverse.com_12_16_2026_14_51_12.html). */
        const val DEFAULT_HEALTH_CHECK =
            """{"ok":true,"is_language_set":true,"languages":[],"onboarding_finished":true,"promo":[],"subscription_is_active":true,"subscription_source":null}"""
        const val DEFAULT_PERSONAL_OFFERS =
            """{"expiration_at":null,"is_subscribed":true,"state":null,"subscription_source":"STRIPE"}"""
        const val DEFAULT_PROMO_LIST = """{"promo":[]}"""
    }

    private fun log(message: String) = DbLog.d(DbLog.TAG_APP_STATE, "  · $message")

    private suspend fun putString(key: String, value: String) {
        dao.put(AppStateInfo(key, value))
        log("$key = $value")
    }

    /** Stored JSON object of [key]; falls back to (and stores) [default] when missing or broken. */
    private suspend fun getJson(key: String, default: String): JsonObject {
        val stored = dao.get(key)?.let { runCatching { JsonParser.parseString(it).asJsonObject }.getOrNull() }
        if (stored != null) return stored
        putString(key, default)
        return JsonParser.parseString(default).asJsonObject
    }

    /** Reads the JSON of [key], lets [change] edit it and saves it back. */
    private suspend fun updateJson(key: String, default: String, change: JsonObject.() -> Unit): JsonObject {
        val json = getJson(key, default).apply(change)
        putString(key, json.toString())
        return json
    }

    private suspend fun getLanguage(key: String): UsersLanguage? =
        dao.get(key)?.let { runCatching { gson.fromJson(it, UsersLanguage::class.java) }.getOrNull() }

    private suspend fun findLanguage(id: Int): UsersLanguage =
        getSupportedLanguages().data.firstOrNull { it.id == id }
            ?: UsersLanguage(id = id, iso = "", name = null, icon = null)

    /*****
     * health_check
     *****/

    /** Returns the stored health_check response (onboarding / language flags updated by the app's actions). */
    suspend fun healthCheck(): HealthCheckResponse =
        gson.fromJson(getJson(KEY_HEALTH_CHECK, DEFAULT_HEALTH_CHECK), HealthCheckResponse::class.java)

    suspend fun saveOnboardingFinished(): OkResponse {
        updateJson(KEY_HEALTH_CHECK, DEFAULT_HEALTH_CHECK) { addProperty("onboarding_finished", true) }
        return OkResponse(true)
    }

    /*****
     * Languages
     *****/

    suspend fun getSupportedLanguages(): SupportedLanguagesResponse {
        val cached = dao.get(KEY_SUPPORTED_LANGUAGES)
            ?.let { runCatching { gson.fromJson(it, SupportedLanguagesResponse::class.java) }.getOrNull() }
        return cached ?: SupportedLanguagesResponse(emptyList())
    }

    /** Called with a successful server answer so the list is available offline afterwards. */
    suspend fun cacheSupportedLanguages(response: SupportedLanguagesResponse) {
        if (response.data.isNotEmpty()) putString(KEY_SUPPORTED_LANGUAGES, gson.toJson(response))
    }

    suspend fun getSelectedLanguages(): SelectedLanguagesResponse =
        SelectedLanguagesResponse(
            language = getLanguage(KEY_LANGUAGE),
            secondLanguage = getLanguage(KEY_SECOND_LANGUAGE) ?: findLanguage(UserLanguageHelper.NATIVE_LANG_ID),
        )

    suspend fun saveLanguage(languageId: Int, setOnboardingFinished: Boolean) {
        putString(KEY_LANGUAGE, gson.toJson(findLanguage(languageId)))
        updateJson(KEY_HEALTH_CHECK, DEFAULT_HEALTH_CHECK) {
            addProperty("is_language_set", true)
            if (setOnboardingFinished) addProperty("onboarding_finished", true)
        }
    }

    /** The native language is fixed to Korean (UserLanguageHelper.NATIVE_LANG_ID): any other id is ignored. */
    suspend fun saveSecondLanguage(@Suppress("UNUSED_PARAMETER") languageId: Int) {
        putString(KEY_SECOND_LANGUAGE, gson.toJson(findLanguage(UserLanguageHelper.NATIVE_LANG_ID)))
    }

    /** The fixed native language cannot be removed: Korean is written back. */
    suspend fun deleteSecondLanguage(): OkResponse {
        saveSecondLanguage(UserLanguageHelper.NATIVE_LANG_ID)
        return OkResponse(true)
    }

    suspend fun getUsersLevel() = UsersLevelResponse(dao.get(KEY_ENGLISH_LEVEL))

    suspend fun saveUsersLevel(level: String) = putString(KEY_ENGLISH_LEVEL, level)

    /** Leaderboards rank real users on the server: locally the user is simply not in a league. */
    fun getLeaderboardMyXp() = LeaderboardMyXpResponse(assigned = false, data = null)

    /*****
     * promo/list
     *****/

    suspend fun getGiftPromoList(): GiftPromoListResponse =
        gson.fromJson(getJson(KEY_PROMO_LIST, DEFAULT_PROMO_LIST), GiftPromoListResponse::class.java)

    /*****
     * personal_offers / subscription
     *****/

    suspend fun getPersonalOffers(): PersonalOffersData =
        gson.fromJson(getJson(KEY_PERSONAL_OFFERS, DEFAULT_PERSONAL_OFFERS), PersonalOffersData::class.java)

    /** DELETE /api/v1/personal_offers: the running personal offer is dropped, the subscription stays. */
    suspend fun cancelPersonalOffer(): PersonalOffersData {
        val json = updateJson(KEY_PERSONAL_OFFERS, DEFAULT_PERSONAL_OFFERS) {
            add("state", null)
            add("expiration_at", null)
        }
        return gson.fromJson(json, PersonalOffersData::class.java)
    }

    /** GET /api/v1/is_subscribed, answered from the stored personal_offers subscription state. */
    suspend fun getSubscriptionInfo(): SubscriptionInfoData {
        val offers = getPersonalOffers()
        return SubscriptionInfoData(isSubscribed = offers.isSubscribed, subscriptionSource = offers.subscriptionSource)
    }

    /**
     * Server-only content (watch catalog, AI prompts, ...): the last good server answer is kept in
     * app_state_info under "cache:<name>", so it is still shown when the server can't be reached.
     */
    suspend fun <T> cacheThrough(name: String, type: Class<T>, fallback: () -> T, call: suspend () -> T): T {
        val key = "cache:$name"
        return try {
            // offline mode: no server call at all, the DB copy (or the empty fallback) is used
            if (com.lolaspeak.lolaspeak.networking.OfflineMode.enabled) throw java.io.IOException("offline mode")
            call().also { dao.put(AppStateInfo(key, gson.toJson(it))) }
        } catch (e: Exception) {
            val cached = dao.get(key)?.let { runCatching { gson.fromJson(it, type) }.getOrNull() }
            log("$name: server unreachable (${e.message}) -> ${if (cached != null) "DB copy" else "empty fallback"}")
            cached ?: fallback()
        }
    }
}
