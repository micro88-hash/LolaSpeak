package com.lolaspeak.lolaspeak.services.remoteconfig

import androidx.media3.exoplayer.ExoPlayer
import com.google.firebase.remoteconfig.FirebaseRemoteConfig
import com.google.firebase.remoteconfig.FirebaseRemoteConfigSettings
import com.google.firebase.remoteconfig.RemoteConfigComponent
import com.lolaspeak.lolaspeak.services.remoteconfig.model.FreeSpeakingConfig
import com.lolaspeak.lolaspeak.services.remoteconfig.model.GuidedSpeakingConfig
import com.lolaspeak.lolaspeak.services.remoteconfig.model.OnboardingSettings
import com.lolaspeak.lolaspeak.services.remoteconfig.model.PronunciationModelSettings
import com.lolaspeak.lolaspeak.services.remoteconfig.model.PronunciationSettings
import com.lolaspeak.lolaspeak.services.remoteconfig.model.ReviewAccount
import com.lolaspeak.lolaspeak.services.remoteconfig.model.StudyBuddyConfig
import com.lolaspeak.lolaspeak.services.remoteconfig.model.UpdateStatus
import com.lolaspeak.lolaspeak.services.remoteconfig.model.VideoPracticeWizardSpeedSettings
import com.lolaspeak.lolaspeak.compat.MixpanelDbKeys
import java.util.ArrayList
import java.util.List
import kotlin.collections.CollectionsKt
import org.json.JSONArray
import org.json.JSONObject
class RemoteConfigService : RemoteConfigServiceInput {
    private var k: ,
    private val ANDROID_PRONUNCIATION_SERVERS: String
    private val ANDROID_RECOGNITION_TEST_ENABLED: String
    private val ANDROID_SHOW_LONG_SUBSCRIBE_BUTTON_TEXT: String
    private val FEATURE_FAMILY_PLAN_IS_ENABLED: String
    private val FREE_SPEAKING_CONFIG: String
    private val GUIDED_SPEAKING_CONFIG: String
    private val INACTIVE_EVENTS: String
    private val IS_MIXPANEL_ENABLED: String
    private val MINIMAL_VERSION: String
    private val NEWEST_VERSION: String
    private val ONBOARDING_SETTINGS: String
    private val PAYWALL_CONGRATULATION: String
    private val PRONUNCIATION_MODEL_SETTINGS: String
    private val PRONUNCIATION_SETTINGS: String
    private val RECENT_MAX_COUNT: String
    private val REVIEW_ACCOUNTS: String
    private val STUDY_BUDDY_COLLABORATIVE_FILTERING: String
    private val STUDY_BUDDY_CONFIG: String
    private val VIDEO_PRACTICE_WIZARD_SPEED_SETTINGS: String
    private val remoteConfig: FirebaseRemoteConfig
    fun RemoteConfigService(): public {
        val firebaseRemoteConfig: FirebaseRemoteConfig = FirebaseRemoteConfig.getInstance()
        Intrinsics.checkNotNullExpressionValue(firebaseRemoteConfig, "getInstance(...)")
        remoteConfig = firebaseRemoteConfig
        val build: FirebaseRemoteConfigSettings = FirebaseRemoteConfigSettings.Builder().setMinimumFetchIntervalInSeconds(0L).build()
        Intrinsics.checkNotNullExpressionValue(build, "build(...)")
        firebaseRemoteConfig.setConfigSettingsAsync(build)
    }
    override suspend fun fetch(): Any {
        /*
        r4 = this
        val r0: Boolean = r5 instanceof com.lolaspeak.lolaspeak.services.remoteconfig.RemoteConfigService$fetch$1
        if (r0 == 0) goto L14
        r0 = r5
        val r0: RemoteConfigService$fetch$1 = (com.lolaspeak.lolaspeak.services.remoteconfig.RemoteConfigService$fetch$1) r0
        val r1: Int = r0.label
        r2 = -2147483648(0xffffffff80000000, float:-0.0)
        r1 = r1 & r2
        if (r1 == 0) goto L14
        val r5: Int = r0.label
        val r5: Int = r5 - r2
        r0.label = r5
        goto L19
        L14:
        val r0: RemoteConfigService$fetch$1 = com.lolaspeak.lolaspeak.services.remoteconfig.RemoteConfigService$fetch$1
        r0.<init>(r4, r5)
        L19:
        val r5: Any = r0.result
        val r1: Any = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
        val r2: Int = r0.label
        r3 = 1
        if (r2 == 0) goto L32
        if (r2 != r3) goto L2a
        kotlin.ResultKt.throwOnFailure(r5)     // Catch: java.lang.Exception -> L49
        goto L49
        L2a:
        val r4: IllegalStateException = java.lang.IllegalStateException
        val r5: String = "call to 'resume' before 'invoke' with coroutine"
        r4.<init>(r5)
        throw r4
        L32:
        kotlin.ResultKt.throwOnFailure(r5)
        val r4: FirebaseRemoteConfig = r4.remoteConfig     // Catch: java.lang.Exception -> L49
        val r4: Task = r4.fetchAndActivate()     // Catch: java.lang.Exception -> L49
        val r5: String = "fetchAndActivate(...)"
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r4, r5)     // Catch: java.lang.Exception -> L49
        r0.label = r3     // Catch: java.lang.Exception -> L49
        val r4: Any = kotlinx.coroutines.tasks.TasksKt.await(r4, r0)     // Catch: java.lang.Exception -> L49
        if (r4 != r1) goto L49
        return r1
        L49:
        val r4: Unit = kotlin.Unit
        return r4
        */
        throw UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.services.remoteconfig.RemoteConfigService.fetch(kotlin.coroutines.Continuation):java.lang.Object")
    }
    fun getUpdateStatus(): UpdateStatus {
        val string: String = remoteConfig.getString(MINIMAL_VERSION)
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)")
        val string2: String = remoteConfig.getString(NEWEST_VERSION)
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)")
        return UpdateStatus(string, string2)
    }
    fun getPaywallCongratulationUrl(): String {
        val string: String = remoteConfig.getString(PAYWALL_CONGRATULATION)
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)")
        return string
    }
    fun getRecentMaxCount(): Long {
        return remoteConfig.getLong(RECENT_MAX_COUNT)
    }
    fun getAbTest19(): Boolean {
        return remoteConfig.getBoolean(AB_TEST_ANDROID_19)
    }
    fun getPronunciationSettings(): PronunciationSettings {
        val string: String = remoteConfig.getString(PRONUNCIATION_SETTINGS)
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)")
        if (string.length() > 0) {
        try {
        val jSONObject: JSONObject = JSONObject(string)
        return PronunciationSettings(jSONObject.getLong("endOfSpeechTimeout"), jSONObject.getInt("phonemesPerSecond"), jSONObject.getInt("sensitivity"), jSONObject.getInt("beginnerSensitivity"))
        } catch (Exception unused) {
        return PronunciationSettings(0L, 0, 0, 0, 15, null)
    }
    fun getOnboardingSettings(): OnboardingSettings {
        val string: String = remoteConfig.getString(ONBOARDING_SETTINGS)
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)")
        if (string.length() > 0) {
        try {
        val jSONObject: JSONObject = JSONObject(string)
        val string2: String = jSONObject.getString("onboardingEpisodeID")
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)")
        val string3: String = jSONObject.getString("reviewEpisodeID")
        Intrinsics.checkNotNullExpressionValue(string3, "getString(...)")
        val string4: String = jSONObject.getString("permissionsWizardID")
        Intrinsics.checkNotNullExpressionValue(string4, "getString(...)")
        val string5: String = jSONObject.getString("prepareReviewWizardID")
        Intrinsics.checkNotNullExpressionValue(string5, "getString(...)")
        val string6: String = jSONObject.getString("startPracticeWizardID")
        Intrinsics.checkNotNullExpressionValue(string6, "getString(...)")
        return OnboardingSettings(string2, string3, string4, string5, string6, jSONObject.getInt("timeToSeek"))
        } catch (Exception unused) {
        return OnboardingSettings(null, null, null, null, null, 0, 63, null)
    }
    fun getPronunciationModelSettings(): PronunciationModelSettings {
        val string: String = remoteConfig.getString(PRONUNCIATION_MODEL_SETTINGS)
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)")
        if (string.length() > 0) {
        try {
        val jSONObject: JSONObject = JSONObject(string)
        val i: Int = jSONObject.getInt("version")
        val string2: String = jSONObject.getString("key")
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)")
        val string3: String = jSONObject.getString("downloadUrl")
        Intrinsics.checkNotNullExpressionValue(string3, "getString(...)")
        return PronunciationModelSettings(i, string2, string3)
        } catch (Exception unused) {
        return PronunciationModelSettings(0, null, null, 7, null)
    }
    fun getVideoPracticeWizardSpeedSettings(): VideoPracticeWizardSpeedSettings {
        val string: String = remoteConfig.getString(VIDEO_PRACTICE_WIZARD_SPEED_SETTINGS)
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)")
        if (string.length() > 0) {
        try {
        val jSONObject: JSONObject = JSONObject(string)
        return VideoPracticeWizardSpeedSettings(jSONObject.getInt("wordsCountInPhraseToCountIt"), jSONObject.getInt("phrasesCountToShowWizardAfter"), jSONObject.getInt("countOfPossibleShows"))
        } catch (Exception unused) {
        return VideoPracticeWizardSpeedSettings(0, 0, 0, 7, null)
    }
    fun getAndroidPronunciationServers(): List<String> {
        val string: String = remoteConfig.getString(ANDROID_PRONUNCIATION_SERVERS)
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)")
        if (string.length() > 0) {
        try {
        val jSONArray: JSONArray = JSONArray(string)
        val arrayList: ArrayList = ArrayList()
        val length: Int = jSONArray.length()
        for (int i = 0 i < length i++) {
        val string2: String = jSONArray.getString(i)
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)")
        arrayList.add(string2)
        return arrayList
        } catch (Exception unused) {
        return emptyList()
    }
    fun getGuidedSpeakingConfig(): GuidedSpeakingConfig {
        val string: String = remoteConfig.getString(GUIDED_SPEAKING_CONFIG)
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)")
        if (string.length() > 0) {
        try {
        return GuidedSpeakingConfig((float) JSONObject(string).getDouble("similarity_sensitivity"))
        } catch (Exception unused) {
        return GuidedSpeakingConfig(0.5f)
    }
    fun getStudyBuddyConfig(): StudyBuddyConfig {
        val string: String = remoteConfig.getString(STUDY_BUDDY_CONFIG)
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)")
        if (string.length() > 0) {
        try {
        val jSONObject: JSONObject = JSONObject(string)
        val d: Double = 1000
        return StudyBuddyConfig((float) jSONObject.getDouble("similarity_sensitivity"), (long) (jSONObject.getDouble("start_time_word") * d), (long) (jSONObject.getDouble("start_time_phrase") * d), (long) (jSONObject.getDouble("end_time_word") * d), (long) (jSONObject.getDouble("end_time_phrase") * d), jSONObject.getInt("phonemes_per_second"), (long) (jSONObject.getDouble("additional_time") * d))
        } catch (Exception unused) {
        return StudyBuddyConfig(0.7f, 10000L, 10000L, 1500L, 2500L, 7, ExoPlayer.DEFAULT_DETACH_SURFACE_TIMEOUT_MS)
    }
    fun getFreeSpeakingConfig(): FreeSpeakingConfig {
        val string: String = remoteConfig.getString(FREE_SPEAKING_CONFIG)
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)")
        if (string.length() > 0) {
        try {
        return FreeSpeakingConfig(JSONObject(string).getInt("max_recording_duration_ms"))
        } catch (Exception e) {
        e.printStackTrace()
        return FreeSpeakingConfig(15000)
    }
    fun showLongSubscribeButtonText(): Boolean {
        return remoteConfig.getBoolean(ANDROID_SHOW_LONG_SUBSCRIBE_BUTTON_TEXT)
    }
    fun studyBuddyCollaborativeFiltering(): Boolean {
        return remoteConfig.getBoolean(STUDY_BUDDY_COLLABORATIVE_FILTERING)
    }
    fun getReviewAccounts(): List<ReviewAccount> {
        val string: String = remoteConfig.getString(REVIEW_ACCOUNTS)
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)")
        if (string.length() > 0) {
        try {
        val jSONArray: JSONArray = JSONArray(string)
        val arrayList: ArrayList = ArrayList()
        val length: Int = jSONArray.length()
        for (int i = 0 i < length i++) {
        val jSONObject: JSONObject = jSONArray.getJSONObject(i)
        val string2: String = jSONObject.getString("id")
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)")
        val string3: String = jSONObject.getString("email")
        Intrinsics.checkNotNullExpressionValue(string3, "getString(...)")
        val string4: String = jSONObject.getString(MixpanelDbKeys.KEY_TOKEN)
        Intrinsics.checkNotNullExpressionValue(string4, "getString(...)")
        arrayList.add(ReviewAccount(string2, string3, string4))
        return arrayList
        } catch (Exception unused) {
        return emptyList()
    }
    fun featureFamilyPlanIsEnabled(): Boolean {
        return remoteConfig.getBoolean(FEATURE_FAMILY_PLAN_IS_ENABLED)
    }
    fun getInactiveEvents(): List<String> {
        val string: String = remoteConfig.getString(INACTIVE_EVENTS)
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)")
        if (string.length() > 0) {
        try {
        val jSONArray: JSONArray = JSONArray(string)
        val arrayList: ArrayList = ArrayList()
        val length: Int = jSONArray.length()
        for (int i = 0 i < length i++) {
        val string2: String = jSONArray.getString(i)
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)")
        arrayList.add(string2)
        return arrayList
        } catch (Exception unused) {
        return emptyList()
    }
    fun androidRecognitionTestEnabled(): Boolean {
        return remoteConfig.getBoolean(ANDROID_RECOGNITION_TEST_ENABLED)
    }
    fun isMixpanelEnabled(): Boolean {
        return remoteConfig.getBoolean(IS_MIXPANEL_ENABLED)
    }
}
