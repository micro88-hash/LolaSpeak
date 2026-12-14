package com.lolaspeak.lolaspeak.database.entity.appstate

import com.google.gson.Gson
import com.lolaspeak.lolaspeak.database.BackendDatabase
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
 * Everything is kept in the key/value table `app_state_info`.
 */
class AppStateRepository(db: BackendDatabase) {

    private val dao = db.appStateDao()
    private val gson = Gson()

    companion object {
        const val KEY_ONBOARDING_FINISHED = "onboarding_finished"
        const val KEY_LANGUAGE = "language"                    // UsersLanguage JSON
        const val KEY_SECOND_LANGUAGE = "second_language"      // UsersLanguage JSON
        const val KEY_SUPPORTED_LANGUAGES = "supported_languages" // List<UsersLanguage> JSON (cached from server)
        const val KEY_ENGLISH_LEVEL = "english_level"          // e.g. BEGINNER / INTERMEDIATE / ADVANCED
    }

    private fun log(message: String) = DbLog.d(DbLog.TAG_APP_STATE, "  · $message")

    private suspend fun getBool(key: String, default: Boolean): Boolean =
        dao.get(key)?.toBooleanStrictOrNull() ?: default

    private suspend fun putString(key: String, value: String) {
        dao.put(AppStateInfo(key, value))
        log("$key = $value")
    }

    private suspend fun getLanguage(key: String): UsersLanguage? =
        dao.get(key)?.let { runCatching { gson.fromJson(it, UsersLanguage::class.java) }.getOrNull() }

    private suspend fun findLanguage(id: Int): UsersLanguage =
        getSupportedLanguages().data.firstOrNull { it.id == id }
            ?: UsersLanguage(id = id, iso = "", name = null, icon = null)

    /** Same shape as the server answer: {"is_language_set":true,"languages":[],"onboarding_finished":true,...} */
    suspend fun healthCheck(): HealthCheckResponse {
        val language = getLanguage(KEY_LANGUAGE)
        val second = getLanguage(KEY_SECOND_LANGUAGE)
        return HealthCheckResponse(
            isLanguageSet = language != null || getBool(KEY_ONBOARDING_FINISHED, true),
            languages = listOfNotNull(language, second),
            onboardingFinished = getBool(KEY_ONBOARDING_FINISHED, true),
            subscriptionSource = null,
        )
    }

    suspend fun saveOnboardingFinished(): OkResponse {
        putString(KEY_ONBOARDING_FINISHED, "true")
        return OkResponse(true)
    }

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
            secondLanguage = getLanguage(KEY_SECOND_LANGUAGE),
        )

    suspend fun saveLanguage(languageId: Int, setOnboardingFinished: Boolean) {
        putString(KEY_LANGUAGE, gson.toJson(findLanguage(languageId)))
        if (setOnboardingFinished) putString(KEY_ONBOARDING_FINISHED, "true")
    }

    suspend fun saveSecondLanguage(languageId: Int) {
        putString(KEY_SECOND_LANGUAGE, gson.toJson(findLanguage(languageId)))
    }

    suspend fun deleteSecondLanguage(): OkResponse {
        dao.delete(KEY_SECOND_LANGUAGE)
        log("$KEY_SECOND_LANGUAGE deleted")
        return OkResponse(true)
    }

    suspend fun getUsersLevel() = UsersLevelResponse(dao.get(KEY_ENGLISH_LEVEL))

    suspend fun saveUsersLevel(level: String) = putString(KEY_ENGLISH_LEVEL, level)

    /** Leaderboards rank real users on the server: locally the user is simply not in a league. */
    fun getLeaderboardMyXp() = LeaderboardMyXpResponse(assigned = false, data = null)

    /** Offline build: no gifts / promos. */
    fun getGiftPromoList() = GiftPromoListResponse(emptyList())

    /**
     * Subscription flag for DB mode. PaywallService already forces "subscribed" for testing
     * (see TODO there), but only when this call succeeds, so the local answer must agree.
     */
    private val SUBSCRIBED = true

    /** Offline build: no personal offers. */
    fun getPersonalOffers() = PersonalOffersData(
        isSubscribed = SUBSCRIBED,
        state = null,
        expirationAt = null,
        subscriptionSource = null,
    )

    fun getSubscriptionInfo() = SubscriptionInfoData(isSubscribed = SUBSCRIBED, subscriptionSource = null)

    /**
     * Server-only content (watch catalog, AI prompts, ...): the last good server answer is kept in
     * app_state_info under "cache:<name>", so it is still shown when the server can't be reached.
     */
    suspend fun <T> cacheThrough(name: String, type: Class<T>, fallback: () -> T, call: suspend () -> T): T {
        val key = "cache:$name"
        return try {
            call().also { dao.put(AppStateInfo(key, gson.toJson(it))) }
        } catch (e: Exception) {
            val cached = dao.get(key)?.let { runCatching { gson.fromJson(it, type) }.getOrNull() }
            log("$name: server unreachable (${e.message}) -> ${if (cached != null) "DB copy" else "empty fallback"}")
            cached ?: fallback()
        }
    }
}
