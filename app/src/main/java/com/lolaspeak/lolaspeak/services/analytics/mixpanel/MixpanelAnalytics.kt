package com.lolaspeak.lolaspeak.services.analytics.mixpanel

import android.content.Context
import androidx.core.app.NotificationCompat
import com.lolaspeak.lolaspeak.BuildConfig
import com.lolaspeak.lolaspeak.modules.achievement.model.AchievementKind
import com.lolaspeak.lolaspeak.networking.model.grammar.GrammarExerciseType
import com.lolaspeak.lolaspeak.services.analytics.flashfund.FlashFundAnalytics
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.model.AddWordsCollectionKind
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.model.EpisodeMode
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.model.GrammarExerciseSource
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.model.JourneySectionType
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.model.LeaderboardSource
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.model.MixpanelEvent
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.model.PermissionsResult
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.model.PermissionsType
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.model.SettingFieldName
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.model.Source
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.model.SpeakSearchType
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.model.StudyBuddyTaskKind
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.model.TrainingSetting
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.model.WidgetAppOpenedSource
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.model.WordsCollectionsSourceKind
import com.mixpanel.android.mpmetrics.MixpanelAPI
import io.sentry.protocol.SentryStackFrame
import java.util.List
import java.util.Map
import kotlin.collections.CollectionsKt
import org.json.JSONException
import org.json.JSONObject
class MixpanelAnalytics : MixpanelAnalyticsInput {
    private var d2: ,
    private var k: ,
    private val flashFund: FlashFundAnalytics
    private var inactiveEvents: List<String>
    private val mixpanel: MixpanelAPI
    private var mixpanelEnabled: Boolean
    fun MixpanelAnalytics(context: Context): private {
        inactiveEvents = emptyList()
        mixpanelEnabled = true
        val mixpanelAPI: MixpanelAPI = MixpanelAPI.getInstance(context, BuildConfig.MIXPANEL_TOKEN, false)
        Intrinsics.checkNotNullExpressionValue(mixpanelAPI, "getInstance(...)")
        mixpanel = mixpanelAPI
        flashFund = FlashFundAnalytics(context)
    }
    private var d2: ,
    private var k: ,
    fun Companion(): private {

    }
    fun createInstance(context: Context): MixpanelAnalyticsInput {
        return MixpanelAnalytics(context, null)
    }
    fun setInactiveEvents(inactiveEvents: List<String>): Unit {
        inactiveEvents = inactiveEvents
    }
    fun setMixpanelEnabled(enabled: Boolean): Unit {
        mixpanelEnabled = enabled
    }
    fun trackEvent(event: String, props: JSONObject): Unit {
        if (inactiveEvents.contains(event)) {
        return
        if (mixpanelEnabled) {
        mixpanel.track(event, props)
        flashFund.track(event, props)
    }
    fun APPLICATION_PERMISSIONS(source: Source, type: PermissionsType, result: PermissionsResult): Unit {
        try {
        val jSONObject: JSONObject = JSONObject()
        jSONObject.put("source", source)
        jSONObject.put("type", type)
        jSONObject.put("result", result)
        trackEvent(MixpanelEvent.APPLICATION_PERMISSIONS, jSONObject)
        } catch (JSONException unused) {
    }
    fun ONBOARDING_STARTED(): Unit {
        trackEvent(MixpanelEvent.ONBOARDING_STARTED, null)
    }
    fun ONBOARDING_SEEK(): Unit {
        trackEvent(MixpanelEvent.ONBOARDING_SEEK, null)
    }
    fun ONBOARDING_COMPLETED(): Unit {
        trackEvent(MixpanelEvent.ONBOARDING_COMPLETED, null)
    }
    fun EPISODE_START(episodeName: String, courseName: String, episodeMode: EpisodeMode, source: Source): Unit {
        try {
        val jSONObject: JSONObject = JSONObject()
        jSONObject.put("episodeName", episodeName)
        jSONObject.put("courseName", courseName)
        jSONObject.put("episodeMode", episodeMode)
        jSONObject.put("source", source)
        trackEvent(MixpanelEvent.EPISODE_START, jSONObject)
        } catch (JSONException unused) {
    }
    fun EPISODE_TRAINING_SETTING(episodeName: String, courseName: String, segmentIndex: Int, trainingSetting: TrainingSetting): Unit {
        try {
        val jSONObject: JSONObject = JSONObject()
        jSONObject.put("episodeName", episodeName)
        jSONObject.put("courseName", courseName)
        jSONObject.put("segmentIndex", segmentIndex)
        jSONObject.put("trainingSetting", trainingSetting)
        trackEvent(MixpanelEvent.EPISODE_TRAINING_SETTING, jSONObject)
        } catch (JSONException unused) {
    }
    fun EPISODE_FINISH(episodeName: String, courseName: String, actionMode: Boolean, quality: Int, source: Source): Unit {
        try {
        val jSONObject: JSONObject = JSONObject()
        jSONObject.put("episodeName", episodeName)
        jSONObject.put("courseName", courseName)
        jSONObject.put("actionMode", actionMode)
        jSONObject.put("quality", quality)
        jSONObject.put("source", source)
        trackEvent(MixpanelEvent.EPISODE_FINISH, jSONObject)
        } catch (JSONException unused) {
    }
    fun REVIEW_STARTED(episodeName: String, courseName: String, episodeMode: EpisodeMode, source: Source): Unit {
        try {
        val jSONObject: JSONObject = JSONObject()
        jSONObject.put("episodeName", episodeName)
        jSONObject.put("courseName", courseName)
        jSONObject.put("episodeMode", episodeMode)
        jSONObject.put("source", source)
        trackEvent(MixpanelEvent.REVIEW_STARTED, jSONObject)
        } catch (JSONException unused) {
    }
    fun REVIEW_FINISHED(episodeName: String, courseName: String, episodeMode: EpisodeMode, source: Source): Unit {
        try {
        val jSONObject: JSONObject = JSONObject()
        jSONObject.put("episodeName", episodeName)
        jSONObject.put("courseName", courseName)
        jSONObject.put("episodeMode", episodeMode)
        jSONObject.put("source", source)
        trackEvent(MixpanelEvent.REVIEW_FINISHED, jSONObject)
        } catch (JSONException unused) {
    }
    fun REVIEW_AUDIO_WAS_PROCESSED(episodeName: String, courseName: String, processingDuration: Float): Unit {
        try {
        val jSONObject: JSONObject = JSONObject()
        jSONObject.put("episodeName", episodeName)
        jSONObject.put("courseName", courseName)
        jSONObject.put("processingDuration", processingDuration)
        trackEvent(MixpanelEvent.REVIEW_AUDIO_WAS_PROCESSED, jSONObject)
        } catch (JSONException unused) {
    }
    fun PAYWALL_VIEW(source: Source, type: String, episodeName: String): Unit {
        try {
        val jSONObject: JSONObject = JSONObject()
        jSONObject.put("episodeName", episodeName)
        jSONObject.put("source", source)
        jSONObject.put("type", type)
        trackEvent(MixpanelEvent.PAYWALL_VIEW, jSONObject)
        } catch (JSONException unused) {
    }
    fun PAYWALL_PRESS_PURCHASE(source: Source, type: String, duration: String): Unit {
        try {
        val jSONObject: JSONObject = JSONObject()
        jSONObject.put("source", source)
        jSONObject.put("type", type)
        jSONObject.put("duration", duration)
        trackEvent(MixpanelEvent.PAYWALL_PRESS_PURCHASE, jSONObject)
        } catch (JSONException unused) {
    }
    fun PAYWALL_PURCHASE_COMPLETED(source: Source, type: String, duration: String): Unit {
        try {
        val jSONObject: JSONObject = JSONObject()
        jSONObject.put("source", source)
        jSONObject.put("type", type)
        jSONObject.put("duration", duration)
        trackEvent(MixpanelEvent.PAYWALL_PURCHASE_COMPLETED, jSONObject)
        } catch (JSONException unused) {
    }
    fun PAYWALL_TAPPED_OPTION(source: Source, type: String, episodeName: String, duration: String, isRepeatTap: Boolean): Unit {
        try {
        val jSONObject: JSONObject = JSONObject()
        jSONObject.put("episodeName", episodeName)
        jSONObject.put("source", source)
        jSONObject.put("type", type)
        jSONObject.put("duration", duration)
        jSONObject.put("isRepeatTap", isRepeatTap)
        trackEvent(MixpanelEvent.PAYWALL_TAPPED_OPTION, jSONObject)
        } catch (JSONException unused) {
    }
    fun PAYWALL_CLOSE(): Unit {
        trackEvent(MixpanelEvent.PAYWALL_CLOSE, null)
    }
    fun PAYWALL_SCROLL(): Unit {
        trackEvent(MixpanelEvent.PAYWALL_SCROLL, null)
    }
    fun SETTINGS_PRESS_FIELD(fieldName: SettingFieldName): Unit {
        try {
        val jSONObject: JSONObject = JSONObject()
        jSONObject.put("fieldName", fieldName)
        trackEvent(MixpanelEvent.SETTINGS_PRESS_FIELD, jSONObject)
        } catch (JSONException unused) {
    }
    fun FIRST_LAUNCH_LANGUAGE_SELECTED(language: String): Unit {
        try {
        val jSONObject: JSONObject = JSONObject()
        jSONObject.put("language", language)
        trackEvent(MixpanelEvent.FIRST_LAUNCH_LANGUAGE_SELECTED, jSONObject)
        } catch (JSONException unused) {
    }
    fun FIRST_LAUNCH_NAME_SENT(): Unit {
        trackEvent(MixpanelEvent.FIRST_LAUNCH_NAME_SENT, null)
    }
    fun FIRST_LAUNCH_SKIP(): Unit {
        trackEvent(MixpanelEvent.FIRST_LAUNCH_SKIP, null)
    }
    fun FIRST_LAUNCH_LEVEL_SELECTED(level: String): Unit {
        try {
        val jSONObject: JSONObject = JSONObject()
        jSONObject.put("level", level)
        trackEvent(MixpanelEvent.FIRST_LAUNCH_LEVEL_SELECTED, jSONObject)
        } catch (JSONException unused) {
    }
    fun FIRST_LAUNCH_SOURCE_OPTIONS_SELECTED(ids: List<Integer>): Unit {
        try {
        val jSONObject: JSONObject = JSONObject()
        jSONObject.put("ids", ids)
        trackEvent(MixpanelEvent.FIRST_LAUNCH_SOURCE_OPTIONS_SELECTED, jSONObject)
        } catch (JSONException unused) {
    }
    fun FIRST_LAUNCH_REASON_OPTIONS_SELECTED(ids: List<Integer>): Unit {
        try {
        val jSONObject: JSONObject = JSONObject()
        jSONObject.put("ids", ids)
        trackEvent(MixpanelEvent.FIRST_LAUNCH_REASON_OPTIONS_SELECTED, jSONObject)
        } catch (JSONException unused) {
    }
    fun FIRST_LAUNCH_HOW_YOU_FIND_US_SELECTED(id: Int, title: String): Unit {
        try {
        val jSONObject: JSONObject = JSONObject()
        jSONObject.put("id", id)
        jSONObject.put("title", title)
        trackEvent(MixpanelEvent.FIRST_LAUNCH_HOW_YOU_FIND_US_SELECTED, jSONObject)
        } catch (JSONException unused) {
    }
    fun FIRST_LAUNCH_AGE_SELECTED(id: Int, title: String): Unit {
        try {
        val jSONObject: JSONObject = JSONObject()
        jSONObject.put("id", id)
        jSONObject.put("title", title)
        trackEvent(MixpanelEvent.FIRST_LAUNCH_AGE_SELECTED, jSONObject)
        } catch (JSONException unused) {
    }
    fun FIRST_LAUNCH_TOPICS_SELECTED(topics: List<Integer>): Unit {
        try {
        val jSONObject: JSONObject = JSONObject()
        jSONObject.put("topics", topics)
        trackEvent(MixpanelEvent.FIRST_LAUNCH_TOPICS_SELECTED, jSONObject)
        } catch (JSONException unused) {
    }
    fun FIRST_LAUNCH_GOAL_SELECTED(goal: String): Unit {
        try {
        val jSONObject: JSONObject = JSONObject()
        jSONObject.put("goal", goal)
        trackEvent(MixpanelEvent.FIRST_LAUNCH_GOAL_SELECTED, jSONObject)
        } catch (JSONException unused) {
    }
    fun FIRST_LAUNCH_NOTIFICATIONS_TIME_SELECTED(time: String): Unit {
        try {
        val jSONObject: JSONObject = JSONObject()
        jSONObject.put("notificationTime", time)
        trackEvent(MixpanelEvent.FIRST_LAUNCH_NOTIFICATIONS_TIME_SELECTED, jSONObject)
        } catch (JSONException unused) {
    }
    fun FIRST_LAUNCH_STRUGGLE_OPTIONS_SELECTED(chosenOptions: List<Integer>): Unit {
        try {
        val jSONObject: JSONObject = JSONObject()
        jSONObject.put("chosenOptions", chosenOptions)
        trackEvent(MixpanelEvent.FIRST_LAUNCH_STRUGGLE_OPTIONS_SELECTED, jSONObject)
        } catch (JSONException unused) {
    }
    fun FIRST_LAUNCH_START_PERSONALIZATION(): Unit {
        trackEvent(MixpanelEvent.FIRST_LAUNCH_START_PERSONALIZATION, null)
    }
    fun TIPS_SEGMENT_FINISHED(tipName: String, episodeName: String, segmentIndex: Int, quality: Int, segmentText: String, recognizedText: String): Unit {
        try {
        val jSONObject: JSONObject = JSONObject()
        jSONObject.put("episodeName", episodeName)
        jSONObject.put("tipName", tipName)
        jSONObject.put("segmentIndex", segmentIndex)
        jSONObject.put("quality", quality)
        jSONObject.put("segmentText", segmentText)
        jSONObject.put("recognizedText", recognizedText)
        trackEvent(MixpanelEvent.TIPS_SEGMENT_FINISHED, jSONObject)
        } catch (JSONException unused) {
    }
    fun EPISODE_TRAINING_SETTING_OPENED(courseName: String, episodeName: String): Unit {
        try {
        val jSONObject: JSONObject = JSONObject()
        jSONObject.put("episodeName", episodeName)
        jSONObject.put("courseName", courseName)
        trackEvent(MixpanelEvent.EPISODE_TRAINING_SETTING_OPENED, jSONObject)
        } catch (JSONException unused) {
    }
    fun EPISODE_VIDEO_SETTING_OPENED(courseName: String, episodeName: String): Unit {
        try {
        val jSONObject: JSONObject = JSONObject()
        jSONObject.put("episodeName", episodeName)
        jSONObject.put("courseName", courseName)
        trackEvent(MixpanelEvent.EPISODE_VIDEO_SETTING_OPENED, jSONObject)
        } catch (JSONException unused) {
    }
    fun EPISODE_VIDEO_SPEED_CHANGED(courseName: String, episodeName: String, segmentIndex: Int, speed: Float): Unit {
        try {
        val jSONObject: JSONObject = JSONObject()
        jSONObject.put("episodeName", episodeName)
        jSONObject.put("courseName", courseName)
        jSONObject.put("segmentIndex", segmentIndex)
        jSONObject.put("speed", speed)
        trackEvent(MixpanelEvent.EPISODE_VIDEO_SPEED_CHANGED, jSONObject)
        } catch (JSONException unused) {
    }
    fun EPISODE_INFO_OPENED(courseName: String, episodeName: String, source: Source): Unit {
        try {
        val jSONObject: JSONObject = JSONObject()
        jSONObject.put("episodeName", episodeName)
        jSONObject.put("courseName", courseName)
        jSONObject.put("source", source)
        trackEvent(MixpanelEvent.EPISODE_INFO_OPENED, jSONObject)
        } catch (JSONException unused) {
    }
    fun APPLICATION_OPENED_NOTIFICATION(text: String): Unit {
        try {
        val jSONObject: JSONObject = JSONObject()
        jSONObject.put("text", text)
        trackEvent(MixpanelEvent.APPLICATION_OPENED_NOTIFICATION, jSONObject)
        } catch (JSONException unused) {
    }
    fun JOURNEY_TAB_OPENED(section: JourneySectionType): Unit {
        try {
        val jSONObject: JSONObject = JSONObject()
        jSONObject.put("section", section)
        trackEvent(MixpanelEvent.JOURNEY_TAB_OPENED, jSONObject)
        } catch (JSONException unused) {
    }
    fun JOURNEY_UNIT_COMPLETED(): Unit {
        trackEvent(MixpanelEvent.JOURNEY_UNIT_COMPLETED, null)
    }
    fun JOURNEY_SECTION_COMPLETED(): Unit {
        trackEvent(MixpanelEvent.JOURNEY_SECTION_COMPLETED, null)
    }
    fun JOURNEY_VIEW_SECTION_LIST(): Unit {
        trackEvent(MixpanelEvent.JOURNEY_VIEW_SECTION_LIST, null)
    }
    fun PRONUNCIATION_OPENED(phrases: List<String>, source: Source): Unit {
        try {
        val jSONObject: JSONObject = JSONObject()
        jSONObject.put("phrases", phrases)
        jSONObject.put("source", source)
        trackEvent(MixpanelEvent.PRONUNCIATION_OPENED, jSONObject)
        } catch (JSONException unused) {
    }
    fun PRONUNCIATION_CLOSED(qualities: Map<String, Integer>, source: Source): Unit {
        try {
        val jSONObject: JSONObject = JSONObject()
        jSONObject.put("qualities", JSONObject(qualities))
        jSONObject.put("source", source)
        trackEvent(MixpanelEvent.PRONUNCIATION_CLOSED, jSONObject)
        } catch (JSONException unused) {
    }
    fun PRONUNCIATION_RECORD_LISTENED(phrase: String): Unit {
        try {
        val jSONObject: JSONObject = JSONObject()
        jSONObject.put("phrase", phrase)
        trackEvent(MixpanelEvent.PRONUNCIATION_RECORD_LISTENED, jSONObject)
        } catch (JSONException unused) {
    }
    fun PRONUNCIATION_TRANSLATION_VIEWED(phrase: String): Unit {
        try {
        val jSONObject: JSONObject = JSONObject()
        jSONObject.put("phrase", phrase)
        trackEvent(MixpanelEvent.PRONUNCIATION_TRANSLATION_VIEWED, jSONObject)
        } catch (JSONException unused) {
    }
    fun PRONUNCIATION_SCORE_VIEW(courseName: String, episodeName: String, quality: Int): Unit {
        try {
        val jSONObject: JSONObject = JSONObject()
        jSONObject.put("courseName", courseName)
        jSONObject.put("episodeName", episodeName)
        jSONObject.put("quality", quality)
        trackEvent(MixpanelEvent.PRONUNCIATION_SCORE_VIEW, jSONObject)
        } catch (JSONException unused) {
    }
    fun PRONUNCIATION_SCORE_VIEW_ADVANCED_METRICS(courseName: String, episodeName: String, intonation: Int, fluency: Int): Unit {
        try {
        val jSONObject: JSONObject = JSONObject()
        jSONObject.put("courseName", courseName)
        jSONObject.put("episodeName", episodeName)
        jSONObject.put("intonation", intonation)
        jSONObject.put("fluency", fluency)
        trackEvent(MixpanelEvent.PRONUNCIATION_SCORE_VIEW_ADVANCED_METRICS, jSONObject)
        } catch (JSONException unused) {
    }
    fun PRONUNCIATION_SCORE_LISTEN_SAMPLE(sampleKind: String): Unit {
        try {
        val jSONObject: JSONObject = JSONObject()
        jSONObject.put("sampleKind", sampleKind)
        trackEvent(MixpanelEvent.PRONUNCIATION_SCORE_LISTEN_SAMPLE, jSONObject)
        } catch (JSONException unused) {
    }
    fun PRONUNCIATION_SCORE_CLOSE(episodeName: String): Unit {
        try {
        val jSONObject: JSONObject = JSONObject()
        jSONObject.put("episodeName", episodeName)
        trackEvent(MixpanelEvent.PRONUNCIATION_SCORE_CLOSE, jSONObject)
        } catch (JSONException unused) {
    }
    fun PRONUNCIATION_SCORE_SKIP(episodeName: String): Unit {
        try {
        val jSONObject: JSONObject = JSONObject()
        jSONObject.put("episodeName", episodeName)
        trackEvent(MixpanelEvent.PRONUNCIATION_SCORE_SKIP, jSONObject)
        } catch (JSONException unused) {
    }
    fun WATCH_TAB_OPENED(): Unit {
        trackEvent(MixpanelEvent.WATCH_TAB_OPENED, null)
    }
    fun WATCH_PACK_OPENED(packName: String): Unit {
        try {
        val jSONObject: JSONObject = JSONObject()
        jSONObject.put("packName", packName)
        trackEvent(MixpanelEvent.WATCH_PACK_OPENED, jSONObject)
        } catch (JSONException unused) {
    }
    fun RECENT_VIEW(): Unit {
        trackEvent(MixpanelEvent.RECENT_VIEW, null)
    }
    fun ACHIEVEMENTS_VIEW_TODAY_COMPLETED(days: Int): Unit {
        try {
        val jSONObject: JSONObject = JSONObject()
        jSONObject.put("days", days)
        trackEvent(MixpanelEvent.ACHIEVEMENTS_VIEW_TODAY_COMPLETED, jSONObject)
        } catch (JSONException unused) {
    }
    fun ACHIEVEMENTS_SHARE_TODAY_COMPLETED(days: Int): Unit {
        try {
        val jSONObject: JSONObject = JSONObject()
        jSONObject.put("days", days)
        trackEvent(MixpanelEvent.ACHIEVEMENTS_SHARE_TODAY_COMPLETED, jSONObject)
        } catch (JSONException unused) {
    }
    fun ACHIEVEMENTS_VIEW_ACHIEVEMENT(source: Source, kind: AchievementKind, level: Int): Unit {
        try {
        val jSONObject: JSONObject = JSONObject()
        jSONObject.put("source", source)
        jSONObject.put("kind", kind)
        jSONObject.put("level", level)
        trackEvent(MixpanelEvent.ACHIEVEMENTS_VIEW_ACHIEVEMENT, jSONObject)
        } catch (JSONException unused) {
    }
    fun ACHIEVEMENTS_VIEW_LOSCAR(source: Source, courseName: String): Unit {
        try {
        val jSONObject: JSONObject = JSONObject()
        jSONObject.put("source", source)
        jSONObject.put("courseName", courseName)
        trackEvent(MixpanelEvent.ACHIEVEMENTS_VIEW_LOSCAR, jSONObject)
        } catch (JSONException unused) {
    }
    fun ACHIEVEMENTS_SHARE_ACHIEVEMENT(kind: AchievementKind): Unit {
        try {
        val jSONObject: JSONObject = JSONObject()
        jSONObject.put("kind", kind)
        trackEvent(MixpanelEvent.ACHIEVEMENTS_SHARE_ACHIEVEMENT, jSONObject)
        } catch (JSONException unused) {
    }
    fun ACHIEVEMENTS_SHARE_LOSCAR(courseName: String): Unit {
        try {
        val jSONObject: JSONObject = JSONObject()
        jSONObject.put("courseName", courseName)
        trackEvent(MixpanelEvent.ACHIEVEMENTS_SHARE_LOSCAR, jSONObject)
        } catch (JSONException unused) {
    }
    fun ACHIEVEMENTS_VIEW_TODAY_COMPLETED_AWARD_PROGRESS_LIST(): Unit {
        trackEvent(MixpanelEvent.ACHIEVEMENTS_VIEW_TODAY_COMPLETED_AWARD_PROGRESS_LIST, null)
    }
    fun ACHIEVEMENTS_VIEW_PROGRESS_NESTED_AWARD_LIST(kind: AchievementKind): Unit {
        try {
        val jSONObject: JSONObject = JSONObject()
        jSONObject.put("kind", kind)
        trackEvent(MixpanelEvent.ACHIEVEMENTS_VIEW_PROGRESS_NESTED_AWARD_LIST, jSONObject)
        } catch (JSONException unused) {
    }
    fun ACHIEVEMENTS_VIEW_PROGRESS_NESTED_LOSCAR_LIST(): Unit {
        trackEvent(MixpanelEvent.ACHIEVEMENTS_VIEW_PROGRESS_NESTED_LOSCAR_LIST, null)
    }
    fun PROGRESS_VIEW(): Unit {
        trackEvent(MixpanelEvent.PROGRESS_VIEW, null)
    }
    fun SETTINGS_VIEW(): Unit {
        trackEvent(MixpanelEvent.SETTINGS_VIEW, null)
    }
    fun CHATS_STARTED_TOPIC(partner: String, topic: String, level: String, source: Source): Unit {
        try {
        val jSONObject: JSONObject = JSONObject()
        jSONObject.put("partner", partner)
        jSONObject.put("topic", topic)
        jSONObject.put("level", level)
        jSONObject.put("source", source)
        trackEvent(MixpanelEvent.CHATS_STARTED_TOPIC, jSONObject)
        } catch (JSONException unused) {
    }
    fun CHATS_FINISHED_TOPIC(partner: String, topic: String, level: String, quality: Float, source: Source): Unit {
        try {
        val jSONObject: JSONObject = JSONObject()
        jSONObject.put("partner", partner)
        jSONObject.put("topic", topic)
        jSONObject.put("level", level)
        jSONObject.put("quality", Float.valueOf(quality))
        jSONObject.put("source", source)
        trackEvent(MixpanelEvent.CHATS_FINISHED_TOPIC, jSONObject)
        } catch (JSONException unused) {
    }
    fun CHATS_PLAYED_RECORDED_PHRASE(partner: String, topic: String, level: String, phrase: String, mode: String): Unit {
        try {
        val jSONObject: JSONObject = JSONObject()
        jSONObject.put("partner", partner)
        jSONObject.put("topic", topic)
        jSONObject.put("level", level)
        jSONObject.put("phrase", phrase)
        jSONObject.put("mode", mode)
        trackEvent(MixpanelEvent.CHATS_PLAYED_RECORDED_PHRASE, jSONObject)
        } catch (JSONException unused) {
    }
    fun CHATS_TAPPED_FINISH(partner: String, topic: String, level: String, quality: Float): Unit {
        try {
        val jSONObject: JSONObject = JSONObject()
        jSONObject.put("partner", partner)
        jSONObject.put("topic", topic)
        jSONObject.put("level", level)
        jSONObject.put("quality", Float.valueOf(quality))
        trackEvent(MixpanelEvent.CHATS_TAPPED_FINISH, jSONObject)
        } catch (JSONException unused) {
    }
    fun CHATS_TAPPED_CONTINUE(partner: String, topic: String, level: String): Unit {
        try {
        val jSONObject: JSONObject = JSONObject()
        jSONObject.put("partner", partner)
        jSONObject.put("topic", topic)
        jSONObject.put("level", level)
        trackEvent(MixpanelEvent.CHATS_TAPPED_CONTINUE, jSONObject)
        } catch (JSONException unused) {
    }
    fun CHATS_TAPPED_START_OVER(partner: String, topic: String, level: String): Unit {
        try {
        val jSONObject: JSONObject = JSONObject()
        jSONObject.put("partner", partner)
        jSONObject.put("topic", topic)
        jSONObject.put("level", level)
        trackEvent(MixpanelEvent.CHATS_TAPPED_START_OVER, jSONObject)
        } catch (JSONException unused) {
    }
    fun CHATS_TAPPED_CLOSE(partner: String, topic: String, level: String): Unit {
        try {
        val jSONObject: JSONObject = JSONObject()
        jSONObject.put("partner", partner)
        jSONObject.put("topic", topic)
        jSONObject.put("level", level)
        trackEvent(MixpanelEvent.CHATS_TAPPED_CLOSE, jSONObject)
        } catch (JSONException unused) {
    }
    fun CHATS_TAPPED_NATIVE_PHRASE(partner: String, topic: String, level: String, phrase: String): Unit {
        try {
        val jSONObject: JSONObject = JSONObject()
        jSONObject.put("partner", partner)
        jSONObject.put("topic", topic)
        jSONObject.put("level", level)
        jSONObject.put("phrase", phrase)
        trackEvent(MixpanelEvent.CHATS_TAPPED_NATIVE_PHRASE, jSONObject)
        } catch (JSONException unused) {
    }
    fun CHATS_TAPPED_EXERCISE_TRANSLATE(partner: String, topic: String, level: String, phrase: String): Unit {
        try {
        val jSONObject: JSONObject = JSONObject()
        jSONObject.put("partner", partner)
        jSONObject.put("topic", topic)
        jSONObject.put("level", level)
        jSONObject.put("phrase", phrase)
        trackEvent(MixpanelEvent.CHATS_TAPPED_EXERCISE_TRANSLATE, jSONObject)
        } catch (JSONException unused) {
    }
    fun CHATS_TAPPED_TRY_AGAIN_REWARD(partner: String, topic: String, level: String, quality: Float): Unit {
        try {
        val jSONObject: JSONObject = JSONObject()
        jSONObject.put("partner", partner)
        jSONObject.put("topic", topic)
        jSONObject.put("level", level)
        jSONObject.put("quality", Float.valueOf(quality))
        trackEvent(MixpanelEvent.CHATS_TAPPED_TRY_AGAIN_REWARD, jSONObject)
        } catch (JSONException unused) {
    }
    fun CHATS_TAPPED_READ_MODE(): Unit {
        trackEvent(MixpanelEvent.CHATS_TAPPED_READ_MODE, null)
    }
    fun CHATS_TAPPED_LISTEN_MODE(): Unit {
        trackEvent(MixpanelEvent.CHATS_TAPPED_LISTEN_MODE, null)
    }
    fun PRONUNCIATION_DETAILS_VIEW(phrase: String): Unit {
        try {
        val jSONObject: JSONObject = JSONObject()
        jSONObject.put("phrase", phrase)
        trackEvent(MixpanelEvent.PRONUNCIATION_DETAILS_VIEW, jSONObject)
        } catch (JSONException unused) {
    }
    fun PRONUNCIATION_DETAILS_NATIVE_LISTENED_WORD(phrase: String, word: String): Unit {
        try {
        val jSONObject: JSONObject = JSONObject()
        jSONObject.put("phrase", phrase)
        jSONObject.put("word", word)
        trackEvent(MixpanelEvent.PRONUNCIATION_DETAILS_NATIVE_LISTENED_WORD, jSONObject)
        } catch (JSONException unused) {
    }
    fun PRONUNCIATION_DETAILS_SCROLL_WORD(phrase: String, fromWord: String, toWord: String): Unit {
        try {
        val jSONObject: JSONObject = JSONObject()
        jSONObject.put("phrase", phrase)
        jSONObject.put("fromWord", fromWord)
        jSONObject.put("toWord", toWord)
        trackEvent(MixpanelEvent.PRONUNCIATION_DETAILS_SCROLL_WORD, jSONObject)
        } catch (JSONException unused) {
    }
    fun PRONUNCIATION_DETAILS_NATIVE_LISTENED_SYMBOL(phrase: String, word: String, symbol: String): Unit {
        try {
        val jSONObject: JSONObject = JSONObject()
        jSONObject.put("phrase", phrase)
        jSONObject.put("word", word)
        jSONObject.put(SentryStackFrame.JsonKeys.SYMBOL, symbol)
        trackEvent(MixpanelEvent.PRONUNCIATION_DETAILS_NATIVE_LISTENED_SYMBOL, jSONObject)
        } catch (JSONException unused) {
    }
    fun PRONUNCIATION_DETAILS_SCROLL_SYMBOL(phrase: String, word: String, fromSymbol: String, toSymbol: String): Unit {
        try {
        val jSONObject: JSONObject = JSONObject()
        jSONObject.put("phrase", phrase)
        jSONObject.put("word", word)
        jSONObject.put("fromSymbol", fromSymbol)
        jSONObject.put("toSymbol", toSymbol)
        trackEvent(MixpanelEvent.PRONUNCIATION_DETAILS_SCROLL_SYMBOL, jSONObject)
        } catch (JSONException unused) {
    }
    fun SETTINGS_CHANGED_ICON(iconId: Int): Unit {
        try {
        val jSONObject: JSONObject = JSONObject()
        jSONObject.put("iconID", iconId)
        trackEvent(MixpanelEvent.SETTINGS_CHANGED_ICON, jSONObject)
        } catch (JSONException unused) {
    }
    fun SETTINGS_LEVEL_SELECTED(level: String): Unit {
        try {
        val jSONObject: JSONObject = JSONObject()
        jSONObject.put("level", level)
        trackEvent(MixpanelEvent.SETTINGS_LEVEL_SELECTED, jSONObject)
        } catch (JSONException unused) {
    }
    fun FAVORITES_DELETE_WORD(favoriteId: Int): Unit {
        try {
        val jSONObject: JSONObject = JSONObject()
        jSONObject.put("favoriteID", favoriteId)
        trackEvent(MixpanelEvent.FAVORITES_DELETE_WORD, jSONObject)
        } catch (JSONException unused) {
    }
    fun FAVORITES_VOICEOVER_TAPPED(favoriteId: Int): Unit {
        try {
        val jSONObject: JSONObject = JSONObject()
        jSONObject.put("favoriteID", favoriteId)
        trackEvent(MixpanelEvent.FAVORITES_VOICEOVER_TAPPED, jSONObject)
        } catch (JSONException unused) {
    }
    fun FAVORITES_WORDS_ADDED(props: JSONObject): Unit {
        trackEvent(MixpanelEvent.FAVORITES_WORDS_ADDED, props)
    }
    fun FAQ_VIEW(): Unit {
        trackEvent(MixpanelEvent.FAQ_VIEW, null)
    }
    fun FAQ_TOPIC(topicId: Int): Unit {
        try {
        val jSONObject: JSONObject = JSONObject()
        jSONObject.put("id", topicId)
        trackEvent(MixpanelEvent.FAQ_TOPIC, jSONObject)
        } catch (JSONException unused) {
    }
    fun FAQ_QUESTION(): Unit {
        trackEvent(MixpanelEvent.FAQ_QUESTION, null)
    }
    fun WORDS_VIEW(): Unit {
        trackEvent(MixpanelEvent.WORDS_VIEW, null)
    }
    fun WORDS_START_DAILY_PRACTICE(difficulty: String, wordsCount: Int, source: Source, type: String): Unit {
        try {
        val jSONObject: JSONObject = JSONObject()
        jSONObject.put("difficulty", difficulty)
        jSONObject.put("wordsCount", wordsCount)
        jSONObject.put("source", source)
        jSONObject.put("type", type)
        trackEvent(MixpanelEvent.WORDS_START_DAILY_PRACTICE, jSONObject)
        } catch (JSONException unused) {
    }
    fun WORDS_VIEW_PACK(packName: String): Unit {
        try {
        val jSONObject: JSONObject = JSONObject()
        jSONObject.put("packName", packName)
        trackEvent(MixpanelEvent.WORDS_VIEW_PACK, jSONObject)
        } catch (JSONException unused) {
    }
    fun WORDS_VIEW_IN_PROGRESS_LIST(): Unit {
        trackEvent(MixpanelEvent.WORDS_VIEW_IN_PROGRESS_LIST, null)
    }
    fun WORDS_VIEW_LEARNED(): Unit {
        trackEvent(MixpanelEvent.WORDS_VIEW_LEARNED, null)
    }
    fun WORDS_CHANGE_DAILY(difficulty: String, wordsCount: Int): Unit {
        try {
        val jSONObject: JSONObject = JSONObject()
        jSONObject.put("difficulty", difficulty)
        jSONObject.put("wordsCount", wordsCount)
        trackEvent(MixpanelEvent.WORDS_CHANGE_DAILY, jSONObject)
        } catch (JSONException unused) {
    }
    fun WORDS_VIEW_DAILY_PRACTICE_RESULT(difficulty: String, wordsCount: Int, source: Source, type: String): Unit {
        try {
        val jSONObject: JSONObject = JSONObject()
        jSONObject.put("difficulty", difficulty)
        jSONObject.put("wordsCount", wordsCount)
        jSONObject.put("source", source)
        jSONObject.put("type", type)
        trackEvent(MixpanelEvent.WORDS_VIEW_DAILY_PRACTICE_RESULT, jSONObject)
        } catch (JSONException unused) {
    }
    fun WIDGET_ADD(source: Source): Unit {
        try {
        val jSONObject: JSONObject = JSONObject()
        jSONObject.put("source", source)
        trackEvent(MixpanelEvent.WIDGET_ADD, jSONObject)
        } catch (JSONException unused) {
    }
    fun WIDGET_SKIP(source: Source): Unit {
        try {
        val jSONObject: JSONObject = JSONObject()
        jSONObject.put("source", source)
        trackEvent(MixpanelEvent.WIDGET_SKIP, jSONObject)
        } catch (JSONException unused) {
    }
    fun WIDGET_APP_OPENED(source: WidgetAppOpenedSource): Unit {
        try {
        val jSONObject: JSONObject = JSONObject()
        jSONObject.put("source", source)
        trackEvent(MixpanelEvent.WIDGET_APP_OPENED, jSONObject)
        } catch (JSONException unused) {
    }
    fun WIDGET_WORD_SKIP(): Unit {
        trackEvent(MixpanelEvent.WIDGET_WORD_SKIP, null)
    }
    fun VOCABULARY_TEST_START(): Unit {
        trackEvent(MixpanelEvent.VOCABULARY_TEST_START, null)
    }
    fun VOCABULARY_TEST_SKIP(): Unit {
        trackEvent(MixpanelEvent.VOCABULARY_TEST_SKIP, null)
    }
    fun VOCABULARY_TEST_VIEW_RESULT(): Unit {
        trackEvent(MixpanelEvent.VOCABULARY_TEST_VIEW_RESULT, null)
    }
    fun VOCABULARY_TEST_COMPLETE(): Unit {
        trackEvent(MixpanelEvent.VOCABULARY_TEST_COMPLETE, null)
    }
    fun GRAMMAR_TEST_START(): Unit {
        trackEvent(MixpanelEvent.GRAMMAR_TEST_START, null)
    }
    fun GRAMMAR_TEST_SKIP(): Unit {
        trackEvent(MixpanelEvent.GRAMMAR_TEST_SKIP, null)
    }
    fun GRAMMAR_TEST_VIEW_RESULT(cefrScore: String): Unit {
        try {
        val jSONObject: JSONObject = JSONObject()
        jSONObject.put("CEFR", cefrScore)
        trackEvent(MixpanelEvent.GRAMMAR_TEST_VIEW_RESULT, jSONObject)
        } catch (JSONException unused) {
    }
    fun GRAMMAR_TEST_PRESS_CLOSE(): Unit {
        trackEvent(MixpanelEvent.GRAMMAR_TEST_PRESS_CLOSE, null)
    }
    fun LEXICAL_TEST_START(): Unit {
        trackEvent(MixpanelEvent.LEXICAL_TEST_START, null)
    }
    fun LEXICAL_TEST_SKIP(): Unit {
        trackEvent(MixpanelEvent.LEXICAL_TEST_SKIP, null)
    }
    fun LEXICAL_TEST_VIEW_RESULT(time: Int, correct: Int): Unit {
        try {
        val jSONObject: JSONObject = JSONObject()
        jSONObject.put("Time", time)
        jSONObject.put("Correct", correct)
        trackEvent(MixpanelEvent.LEXICAL_TEST_VIEW_RESULT, jSONObject)
        } catch (JSONException unused) {
    }
    fun LEXICAL_TEST_PRESS_CLOSE(): Unit {
        trackEvent(MixpanelEvent.LEXICAL_TEST_PRESS_CLOSE, null)
    }
    fun SPEAK_VIEW(): Unit {
        trackEvent(MixpanelEvent.SPEAK_VIEW, null)
    }
    fun SPEAK_AI_CHATS_VIEW(): Unit {
        trackEvent(MixpanelEvent.SPEAK_AI_CHATS_VIEW, null)
    }
    fun SPEAK_AI_CHATS_TOPIC_VIEW(id: Int): Unit {
        try {
        val jSONObject: JSONObject = JSONObject()
        jSONObject.put("id", id)
        trackEvent(MixpanelEvent.SPEAK_AI_CHATS_TOPIC_VIEW, jSONObject)
        } catch (JSONException unused) {
    }
    fun SPEAK_EXPERIENCES_VIEW(): Unit {
        trackEvent(MixpanelEvent.SPEAK_EXPERIENCES_VIEW, null)
    }
    fun SPEAK_EXPERIENCES_EPISODE_LIST(id: Int): Unit {
        try {
        val jSONObject: JSONObject = JSONObject()
        jSONObject.put("id", id)
        trackEvent(MixpanelEvent.SPEAK_EXPERIENCES_EPISODE_LIST, jSONObject)
        } catch (JSONException unused) {
    }
    fun SPEAK_EXPERIENCES_COURSE_DETAILS(id: Int): Unit {
        try {
        val jSONObject: JSONObject = JSONObject()
        jSONObject.put("id", id)
        trackEvent(MixpanelEvent.SPEAK_EXPERIENCES_COURSE_DETAILS, jSONObject)
        } catch (JSONException unused) {
    }
    fun SPEAK_PRONUNCIATION_VIEW(): Unit {
        trackEvent(MixpanelEvent.SPEAK_PRONUNCIATION_VIEW, null)
    }
    fun SPEAK_PRONUNCIATION_LEVEL_FILTER_VIEW(): Unit {
        trackEvent(MixpanelEvent.SPEAK_PRONUNCIATION_LEVEL_FILTER_VIEW, null)
    }
    fun SPEAK_PRONUNCIATION_LEVEL_FILTER_APPLY(level: String): Unit {
        try {
        val jSONObject: JSONObject = JSONObject()
        jSONObject.put("level", level)
        trackEvent(MixpanelEvent.SPEAK_PRONUNCIATION_LEVEL_FILTER_APPLY, jSONObject)
        } catch (JSONException unused) {
    }
    fun SPEAK_PRONUNCIATION_TOPIC_FILTER_VIEW(): Unit {
        trackEvent(MixpanelEvent.SPEAK_PRONUNCIATION_TOPIC_FILTER_VIEW, null)
    }
    fun SPEAK_PRONUNCIATION_TOPIC_FILTER_APPLY(topic: Int): Unit {
        try {
        val jSONObject: JSONObject = JSONObject()
        jSONObject.put("topic", topic)
        trackEvent(MixpanelEvent.SPEAK_PRONUNCIATION_TOPIC_FILTER_APPLY, jSONObject)
        } catch (JSONException unused) {
    }
    fun SPEAK_PRONUNCIATION_FILTER_RESET(): Unit {
        trackEvent(MixpanelEvent.SPEAK_PRONUNCIATION_FILTER_RESET, null)
    }
    fun SPEAK_READING_CHATS_VIEW(): Unit {
        trackEvent(MixpanelEvent.SPEAK_READING_CHATS_VIEW, null)
    }
    fun SPEAK_READING_CHATS_PARTNER_TAP(id: Int): Unit {
        try {
        val jSONObject: JSONObject = JSONObject()
        jSONObject.put("id", id)
        trackEvent(MixpanelEvent.SPEAK_READING_CHATS_PARTNER_TAP, jSONObject)
        } catch (JSONException unused) {
    }
    fun SPEAK_READING_CHATS_DIFFICULTY_VIEW(): Unit {
        trackEvent(MixpanelEvent.SPEAK_READING_CHATS_DIFFICULTY_VIEW, null)
    }
    fun SPEAK_READING_CHATS_DIFFICULTY_APPLY(level: String): Unit {
        try {
        val jSONObject: JSONObject = JSONObject()
        jSONObject.put("level", level)
        trackEvent(MixpanelEvent.SPEAK_READING_CHATS_DIFFICULTY_APPLY, jSONObject)
        } catch (JSONException unused) {
    }
    fun SPEAK_SEARCH_OPEN_SEARCH(): Unit {
        trackEvent(MixpanelEvent.SPEAK_SEARCH_OPEN_SEARCH, null)
    }
    fun SPEAK_SEARCH_PRESS_SEARCH(searchText: String, type: SpeakSearchType): Unit {
        try {
        val jSONObject: JSONObject = JSONObject()
        jSONObject.put("search_text", searchText)
        jSONObject.put("type", type)
        trackEvent(MixpanelEvent.SPEAK_SEARCH_PRESS_SEARCH, jSONObject)
        } catch (JSONException unused) {
    }
    fun SPEAK_SEARCH_RETURN_RESULT(topic: String, type: SpeakSearchType): Unit {
        try {
        val jSONObject: JSONObject = JSONObject()
        jSONObject.put("topic", topic)
        jSONObject.put("type", type)
        trackEvent(MixpanelEvent.SPEAK_SEARCH_RETURN_RESULT, jSONObject)
        } catch (JSONException unused) {
    }
    fun SPEAK_SEARCH_START_PRACTICE(type: SpeakSearchType): Unit {
        try {
        val jSONObject: JSONObject = JSONObject()
        jSONObject.put("type", type)
        trackEvent(MixpanelEvent.SPEAK_SEARCH_START_PRACTICE, jSONObject)
        } catch (JSONException unused) {
    }
    fun SPEAK_SEARCH_PRESS_SUGGESTION(searchText: String): Unit {
        try {
        val jSONObject: JSONObject = JSONObject()
        jSONObject.put("search_text", searchText)
        trackEvent(MixpanelEvent.SPEAK_SEARCH_PRESS_SUGGESTION, jSONObject)
        } catch (JSONException unused) {
    }
    fun JOURNEY_SETTINGS_EXTENDED_FEEDBACK_MODAL(kind: String): Unit {
        try {
        val jSONObject: JSONObject = JSONObject()
        jSONObject.put("kind", kind)
        trackEvent(MixpanelEvent.JOURNEY_SETTINGS_EXTENDED_FEEDBACK_MODAL, jSONObject)
        } catch (JSONException unused) {
    }
    fun JOURNEY_SETTINGS_DISABLED_KIND(kind: String): Unit {
        try {
        val jSONObject: JSONObject = JSONObject()
        jSONObject.put("kind", kind)
        trackEvent(MixpanelEvent.JOURNEY_SETTINGS_DISABLED_KIND, jSONObject)
        } catch (JSONException unused) {
    }
    fun JOURNEY_SETTINGS_OPEN_FULL_SCREEN(source: Source): Unit {
        try {
        val jSONObject: JSONObject = JSONObject()
        jSONObject.put("source", source)
        trackEvent(MixpanelEvent.JOURNEY_SETTINGS_OPEN_FULL_SCREEN, jSONObject)
        } catch (JSONException unused) {
    }
    fun JOURNEY_SETTINGS_CLOSE_FULL_SCREEN(): Unit {
        trackEvent(MixpanelEvent.JOURNEY_SETTINGS_CLOSE_FULL_SCREEN, null)
    }
    fun JOURNEY_SETTINGS_SAVE_DISABLED_KINDS(kinds: List<String>): Unit {
        try {
        val jSONObject: JSONObject = JSONObject()
        jSONObject.put("kinds", kinds)
        trackEvent(MixpanelEvent.JOURNEY_SETTINGS_SAVE_DISABLED_KINDS, jSONObject)
        } catch (JSONException unused) {
    }
    fun WORDS_COLLECTIONS_VIEW_COLLECTION_LIST(source: WordsCollectionsSourceKind, isAdding: Boolean): Unit {
        try {
        val jSONObject: JSONObject = JSONObject()
        jSONObject.put("source", source)
        jSONObject.put("is_adding", isAdding)
        trackEvent(MixpanelEvent.WORDS_COLLECTIONS_VIEW_COLLECTION_LIST, jSONObject)
        } catch (JSONException unused) {
    }
    fun WORDS_COLLECTIONS_VIEW_COLLECTION_EDITING(isEditing: Boolean): Unit {
        try {
        val jSONObject: JSONObject = JSONObject()
        jSONObject.put("is_editing", isEditing)
        trackEvent(MixpanelEvent.WORDS_COLLECTIONS_VIEW_COLLECTION_EDITING, jSONObject)
        } catch (JSONException unused) {
    }
    fun WORDS_COLLECTIONS_CLOSE_COLLECTION_EDITING(): Unit {
        trackEvent(MixpanelEvent.WORDS_COLLECTIONS_CLOSE_COLLECTION_EDITING, null)
    }
    fun WORDS_COLLECTIONS_SAVE_COLLECTION(): Unit {
        trackEvent(MixpanelEvent.WORDS_COLLECTIONS_SAVE_COLLECTION, null)
    }
    fun WORDS_COLLECTIONS_VIEW_USER_COLLECTION(source: Source): Unit {
        try {
        val jSONObject: JSONObject = JSONObject()
        jSONObject.put("source", source)
        trackEvent(MixpanelEvent.WORDS_COLLECTIONS_VIEW_USER_COLLECTION, jSONObject)
        } catch (JSONException unused) {
    }
    fun WORDS_COLLECTIONS_ADD_WORD(kind: AddWordsCollectionKind): Unit {
        try {
        val jSONObject: JSONObject = JSONObject()
        jSONObject.put("kind", kind)
        trackEvent(MixpanelEvent.WORDS_COLLECTIONS_ADD_WORD, jSONObject)
        } catch (JSONException unused) {
    }
    fun GET_STARTED_VIEW(): Unit {
        trackEvent(MixpanelEvent.GET_STARTED_VIEW, null)
    }
    fun GET_STARTED_TAPPED_GET_STARTED(): Unit {
        trackEvent(MixpanelEvent.GET_STARTED_TAPPED_GET_STARTED, null)
    }
    fun GET_STARTED_TAPPED_SIGN_IN(): Unit {
        trackEvent(MixpanelEvent.GET_STARTED_TAPPED_SIGN_IN, null)
    }
    fun GET_STARTED_TAPPED_CLOSE(): Unit {
        trackEvent(MixpanelEvent.GET_STARTED_TAPPED_CLOSE, null)
    }
    fun LEADERBOARD_FINISHED_WEEK_VIEW(): Unit {
        trackEvent(MixpanelEvent.LEADERBOARD_FINISHED_WEEK_VIEW, null)
    }
    fun LEADERBOARD_FINISHED_WEEK_CLOSE(): Unit {
        trackEvent(MixpanelEvent.LEADERBOARD_FINISHED_WEEK_CLOSE, null)
    }
    fun LEADERBOARD_JOIN_VIEW(source: LeaderboardSource): Unit {
        try {
        val jSONObject: JSONObject = JSONObject()
        jSONObject.put("source", source)
        trackEvent(MixpanelEvent.LEADERBOARD_JOIN_VIEW, jSONObject)
        } catch (JSONException unused) {
    }
    fun LEADERBOARD_JOIN_CLOSE(): Unit {
        trackEvent(MixpanelEvent.LEADERBOARD_JOIN_CLOSE, null)
    }
    fun LEADERBOARD_TABLE_VIEW(source: LeaderboardSource): Unit {
        try {
        val jSONObject: JSONObject = JSONObject()
        jSONObject.put("source", source)
        trackEvent(MixpanelEvent.LEADERBOARD_TABLE_VIEW, jSONObject)
        } catch (JSONException unused) {
    }
    fun LEADERBOARD_TABLE_CLOSE(): Unit {
        trackEvent(MixpanelEvent.LEADERBOARD_TABLE_CLOSE, null)
    }
    fun LEADERBOARD_USER_INFO_VIEW(): Unit {
        trackEvent(MixpanelEvent.LEADERBOARD_USER_INFO_VIEW, null)
    }
    fun LEADERBOARD_USER_INFO_CLOSE(): Unit {
        trackEvent(MixpanelEvent.LEADERBOARD_USER_INFO_CLOSE, null)
    }
    fun LEADERBOARD_USER_INFO_GENERATE_NAME(): Unit {
        trackEvent(MixpanelEvent.LEADERBOARD_USER_INFO_GENERATE_NAME, null)
    }
    fun LEADERBOARD_USER_INFO_SAVE(): Unit {
        trackEvent(MixpanelEvent.LEADERBOARD_USER_INFO_SAVE, null)
    }
    fun BUDDY_OPEN(): Unit {
        trackEvent(MixpanelEvent.BUDDY_OPEN, null)
    }
    fun BUDDY_CLOSE(): Unit {
        trackEvent(MixpanelEvent.BUDDY_CLOSE, null)
    }
    fun BUDDY_START_PRACTICE(): Unit {
        trackEvent(MixpanelEvent.BUDDY_START_PRACTICE, null)
    }
    fun BUDDY_START_PHRASES(): Unit {
        trackEvent(MixpanelEvent.BUDDY_START_PHRASES, null)
    }
    fun BUDDY_HINT(source: StudyBuddyTaskKind): Unit {
        try {
        val jSONObject: JSONObject = JSONObject()
        jSONObject.put("source", source)
        trackEvent(MixpanelEvent.BUDDY_HINT, jSONObject)
        } catch (JSONException unused) {
    }
    fun BUDDY_PAUSE(source: StudyBuddyTaskKind): Unit {
        try {
        val jSONObject: JSONObject = JSONObject()
        jSONObject.put("source", source)
        trackEvent(MixpanelEvent.BUDDY_PAUSE, jSONObject)
        } catch (JSONException unused) {
    }
    fun BUDDY_MISTAKE_DETAILS(): Unit {
        trackEvent(MixpanelEvent.BUDDY_MISTAKE_DETAILS, null)
    }
    fun BUDDY_VIEW_RESULTS(): Unit {
        trackEvent(MixpanelEvent.BUDDY_VIEW_RESULTS, null)
    }
    fun BUDDY_NEXT_PRACTICE(): Unit {
        trackEvent(MixpanelEvent.BUDDY_NEXT_PRACTICE, null)
    }
    fun BUDDY_START_OVER(): Unit {
        trackEvent(MixpanelEvent.BUDDY_START_OVER, null)
    }
    fun GRAMMAR_TAB_OPEN(): Unit {
        trackEvent(MixpanelEvent.GRAMMAR_TAB_OPEN, null)
    }
    fun GRAMMAR_VIEW_THEORY(source: GrammarExerciseSource): Unit {
        try {
        val jSONObject: JSONObject = JSONObject()
        jSONObject.put("source", source)
        trackEvent(MixpanelEvent.GRAMMAR_VIEW_THEORY, jSONObject)
        } catch (JSONException unused) {
    }
    fun GRAMMAR_START_EXERCISES(): Unit {
        trackEvent(MixpanelEvent.GRAMMAR_START_EXERCISES, null)
    }
    fun GRAMMAR_VIEW_EXERCISES_RESULT(): Unit {
        trackEvent(MixpanelEvent.GRAMMAR_VIEW_EXERCISES_RESULT, null)
    }
    fun GRAMMAR_START_SPEAKING(): Unit {
        trackEvent(MixpanelEvent.GRAMMAR_START_SPEAKING, null)
    }
    fun GRAMMAR_VIEW_SPEAKING_MISTAKE_DETAILS(): Unit {
        trackEvent(MixpanelEvent.GRAMMAR_VIEW_SPEAKING_MISTAKE_DETAILS, null)
    }
    fun GRAMMAR_VIEW_SPEAKING_RESULT(): Unit {
        trackEvent(MixpanelEvent.GRAMMAR_VIEW_SPEAKING_RESULT, null)
    }
    fun GRAMMAR_PRESS_NEXT_PRACTICE(type: GrammarExerciseType): Unit {
        try {
        val jSONObject: JSONObject = JSONObject()
        jSONObject.put("type", type)
        trackEvent(MixpanelEvent.GRAMMAR_PRESS_NEXT_PRACTICE, jSONObject)
        } catch (JSONException unused) {
    }
    fun GRAMMAR_FEEDBACK_SHOWN(): Unit {
        trackEvent(MixpanelEvent.GRAMMAR_FEEDBACK_SHOWN, null)
    }
    fun GRAMMAR_LEVEL_CHANGE(level: String): Unit {
        try {
        val jSONObject: JSONObject = JSONObject()
        jSONObject.put("level", level)
        trackEvent(MixpanelEvent.GRAMMAR_LEVEL_CHANGE, jSONObject)
        } catch (JSONException unused) {
    }
    fun AB_TEST_ANDROID_PAYWALL_JAN_12_26(isNew: Boolean): Unit {
        try {
        val jSONObject: JSONObject = JSONObject()
        jSONObject.put("test_case", isNew ? "new_flow" : "old_flow")
        trackEvent(MixpanelEvent.AB_TEST_ANDROID_PAYWALL_JAN_12_26, jSONObject)
        } catch (JSONException unused) {
    }
    fun AI_SPEAKING_RECOGNITION_TEST(recognitionModel: String, recognitionTime: Float, userRecordedAudioTime: Float, phraseReRecordRate: Float, maxRecognitionTime: Float, phraseAttempts: Int, phraseSent: Int, avgRecognitionPerAttempt: Float): Unit {
        try {
        val jSONObject: JSONObject = JSONObject()
        jSONObject.put("recognition_model", recognitionModel)
        jSONObject.put("recognition_time", recognitionTime)
        jSONObject.put("user_recorded_audio_time", userRecordedAudioTime)
        jSONObject.put("phrase_re_record_rate", phraseReRecordRate)
        jSONObject.put("max_recognition_time", maxRecognitionTime)
        jSONObject.put("phrase_attempts", phraseAttempts)
        jSONObject.put("phrase_sent", phraseSent)
        jSONObject.put("avg_recognition_per_attempt", avgRecognitionPerAttempt)
        trackEvent(MixpanelEvent.AI_SPEAKING_RECOGNITION_TEST, jSONObject)
        } catch (JSONException unused) {
    }
}
