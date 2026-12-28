package com.lolaspeak.lolaspeak.services.analytics.mixpanel

import android.content.Context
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
import org.json.JSONException
import org.json.JSONObject

class MixpanelAnalytics private constructor(context: Context) : MixpanelAnalyticsInput {

    private val mixpanel: MixpanelAPI = MixpanelAPI.getInstance(context, BuildConfig.MIXPANEL_TOKEN, false)
    private val flashFund = FlashFundAnalytics(context)
    private var inactiveEvents: List<String> = emptyList()
    private var mixpanelEnabled: Boolean = true

    private fun trackEvent(event: String, props: JSONObject?) {
        /*
        if (inactiveEvents.contains(event)) return
        if (mixpanelEnabled) {
            mixpanel.track(event, props)
        }
        flashFund.track(event, props)
        */
    }

    override fun setInactiveEvents(inactiveEvents: List<String>) {
        this.inactiveEvents = inactiveEvents
    }

    override fun setMixpanelEnabled(enabled: Boolean) {
        mixpanelEnabled = enabled
    }

    override fun APPLICATION_PERMISSIONS(source: Source, type: PermissionsType, result: PermissionsResult) {
        try {
            val props = JSONObject()
            props.put("source", source)
            props.put("type", type)
            props.put("result", result)
            trackEvent(MixpanelEvent.APPLICATION_PERMISSIONS, props)
        } catch (_: JSONException) {
        }
    }

    override fun ONBOARDING_STARTED() {
        trackEvent(MixpanelEvent.ONBOARDING_STARTED, null)
    }

    override fun ONBOARDING_SEEK() {
        trackEvent(MixpanelEvent.ONBOARDING_SEEK, null)
    }

    override fun ONBOARDING_COMPLETED() {
        trackEvent(MixpanelEvent.ONBOARDING_COMPLETED, null)
    }

    override fun EPISODE_START(episodeName: String, courseName: String, episodeMode: EpisodeMode, source: Source) {
        try {
            val props = JSONObject()
            props.put("episodeName", episodeName)
            props.put("courseName", courseName)
            props.put("episodeMode", episodeMode)
            props.put("source", source)
            trackEvent(MixpanelEvent.EPISODE_START, props)
        } catch (_: JSONException) {
        }
    }

    override fun EPISODE_TRAINING_SETTING(episodeName: String, courseName: String, segmentIndex: Int, trainingSetting: TrainingSetting) {
        try {
            val props = JSONObject()
            props.put("episodeName", episodeName)
            props.put("courseName", courseName)
            props.put("segmentIndex", segmentIndex)
            props.put("trainingSetting", trainingSetting)
            trackEvent(MixpanelEvent.EPISODE_TRAINING_SETTING, props)
        } catch (_: JSONException) {
        }
    }

    override fun EPISODE_FINISH(episodeName: String, courseName: String, actionMode: Boolean, quality: Int, source: Source) {
        try {
            val props = JSONObject()
            props.put("episodeName", episodeName)
            props.put("courseName", courseName)
            props.put("actionMode", actionMode)
            props.put("quality", quality)
            props.put("source", source)
            trackEvent(MixpanelEvent.EPISODE_FINISH, props)
        } catch (_: JSONException) {
        }
    }

    override fun REVIEW_STARTED(episodeName: String, courseName: String, episodeMode: EpisodeMode, source: Source) {
        try {
            val props = JSONObject()
            props.put("episodeName", episodeName)
            props.put("courseName", courseName)
            props.put("episodeMode", episodeMode)
            props.put("source", source)
            trackEvent(MixpanelEvent.REVIEW_STARTED, props)
        } catch (_: JSONException) {
        }
    }

    override fun REVIEW_FINISHED(episodeName: String, courseName: String, episodeMode: EpisodeMode, source: Source) {
        try {
            val props = JSONObject()
            props.put("episodeName", episodeName)
            props.put("courseName", courseName)
            props.put("episodeMode", episodeMode)
            props.put("source", source)
            trackEvent(MixpanelEvent.REVIEW_FINISHED, props)
        } catch (_: JSONException) {
        }
    }

    override fun REVIEW_AUDIO_WAS_PROCESSED(episodeName: String, courseName: String, processingDuration: Float) {
        try {
            val props = JSONObject()
            props.put("episodeName", episodeName)
            props.put("courseName", courseName)
            props.put("processingDuration", processingDuration)
            trackEvent(MixpanelEvent.REVIEW_AUDIO_WAS_PROCESSED, props)
        } catch (_: JSONException) {
        }
    }

    override fun PAYWALL_VIEW(source: Source, type: String, episodeName: String) {
        try {
            val props = JSONObject()
            props.put("episodeName", episodeName)
            props.put("source", source)
            props.put("type", type)
            trackEvent(MixpanelEvent.PAYWALL_VIEW, props)
        } catch (_: JSONException) {
        }
    }

    override fun PAYWALL_PRESS_PURCHASE(source: Source, type: String, duration: String) {
        try {
            val props = JSONObject()
            props.put("source", source)
            props.put("type", type)
            props.put("duration", duration)
            trackEvent(MixpanelEvent.PAYWALL_PRESS_PURCHASE, props)
        } catch (_: JSONException) {
        }
    }

    override fun PAYWALL_PURCHASE_COMPLETED(source: Source, type: String, duration: String) {
        try {
            val props = JSONObject()
            props.put("source", source)
            props.put("type", type)
            props.put("duration", duration)
            trackEvent(MixpanelEvent.PAYWALL_PURCHASE_COMPLETED, props)
        } catch (_: JSONException) {
        }
    }

    override fun PAYWALL_TAPPED_OPTION(source: Source, type: String, episodeName: String, duration: String, isRepeatTap: Boolean) {
        try {
            val props = JSONObject()
            props.put("episodeName", episodeName)
            props.put("source", source)
            props.put("type", type)
            props.put("duration", duration)
            props.put("isRepeatTap", isRepeatTap)
            trackEvent(MixpanelEvent.PAYWALL_TAPPED_OPTION, props)
        } catch (_: JSONException) {
        }
    }

    override fun PAYWALL_CLOSE() {
        trackEvent(MixpanelEvent.PAYWALL_CLOSE, null)
    }

    override fun PAYWALL_SCROLL() {
        trackEvent(MixpanelEvent.PAYWALL_SCROLL, null)
    }

    override fun SETTINGS_PRESS_FIELD(fieldName: SettingFieldName) {
        try {
            val props = JSONObject()
            props.put("fieldName", fieldName)
            trackEvent(MixpanelEvent.SETTINGS_PRESS_FIELD, props)
        } catch (_: JSONException) {
        }
    }

    override fun FIRST_LAUNCH_LANGUAGE_SELECTED(language: String) {
        try {
            val props = JSONObject()
            props.put("language", language)
            trackEvent(MixpanelEvent.FIRST_LAUNCH_LANGUAGE_SELECTED, props)
        } catch (_: JSONException) {
        }
    }

    override fun FIRST_LAUNCH_NAME_SENT() {
        trackEvent(MixpanelEvent.FIRST_LAUNCH_NAME_SENT, null)
    }

    override fun FIRST_LAUNCH_SKIP() {
        trackEvent(MixpanelEvent.FIRST_LAUNCH_SKIP, null)
    }

    override fun FIRST_LAUNCH_LEVEL_SELECTED(level: String) {
        try {
            val props = JSONObject()
            props.put("level", level)
            trackEvent(MixpanelEvent.FIRST_LAUNCH_LEVEL_SELECTED, props)
        } catch (_: JSONException) {
        }
    }

    override fun FIRST_LAUNCH_SOURCE_OPTIONS_SELECTED(ids: List<Int>) {
        try {
            val props = JSONObject()
            props.put("ids", ids)
            trackEvent(MixpanelEvent.FIRST_LAUNCH_SOURCE_OPTIONS_SELECTED, props)
        } catch (_: JSONException) {
        }
    }

    override fun FIRST_LAUNCH_REASON_OPTIONS_SELECTED(ids: List<Int>) {
        try {
            val props = JSONObject()
            props.put("ids", ids)
            trackEvent(MixpanelEvent.FIRST_LAUNCH_REASON_OPTIONS_SELECTED, props)
        } catch (_: JSONException) {
        }
    }

    override fun FIRST_LAUNCH_HOW_YOU_FIND_US_SELECTED(id: Int, title: String) {
        try {
            val props = JSONObject()
            props.put("id", id)
            props.put("title", title)
            trackEvent(MixpanelEvent.FIRST_LAUNCH_HOW_YOU_FIND_US_SELECTED, props)
        } catch (_: JSONException) {
        }
    }

    override fun FIRST_LAUNCH_AGE_SELECTED(id: Int, title: String) {
        try {
            val props = JSONObject()
            props.put("id", id)
            props.put("title", title)
            trackEvent(MixpanelEvent.FIRST_LAUNCH_AGE_SELECTED, props)
        } catch (_: JSONException) {
        }
    }

    override fun FIRST_LAUNCH_TOPICS_SELECTED(topics: List<Int>) {
        try {
            val props = JSONObject()
            props.put("topics", topics)
            trackEvent(MixpanelEvent.FIRST_LAUNCH_TOPICS_SELECTED, props)
        } catch (_: JSONException) {
        }
    }

    override fun FIRST_LAUNCH_GOAL_SELECTED(goal: String) {
        try {
            val props = JSONObject()
            props.put("goal", goal)
            trackEvent(MixpanelEvent.FIRST_LAUNCH_GOAL_SELECTED, props)
        } catch (_: JSONException) {
        }
    }

    override fun FIRST_LAUNCH_NOTIFICATIONS_TIME_SELECTED(time: String) {
        try {
            val props = JSONObject()
            props.put("notificationTime", time)
            trackEvent(MixpanelEvent.FIRST_LAUNCH_NOTIFICATIONS_TIME_SELECTED, props)
        } catch (_: JSONException) {
        }
    }

    override fun FIRST_LAUNCH_STRUGGLE_OPTIONS_SELECTED(chosenOptions: List<Int>) {
        try {
            val props = JSONObject()
            props.put("chosenOptions", chosenOptions)
            trackEvent(MixpanelEvent.FIRST_LAUNCH_STRUGGLE_OPTIONS_SELECTED, props)
        } catch (_: JSONException) {
        }
    }

    override fun FIRST_LAUNCH_START_PERSONALIZATION() {
        trackEvent(MixpanelEvent.FIRST_LAUNCH_START_PERSONALIZATION, null)
    }

    override fun TIPS_SEGMENT_FINISHED(tipName: String, episodeName: String, segmentIndex: Int, quality: Int, segmentText: String, recognizedText: String) {
        try {
            val props = JSONObject()
            props.put("episodeName", episodeName)
            props.put("tipName", tipName)
            props.put("segmentIndex", segmentIndex)
            props.put("quality", quality)
            props.put("segmentText", segmentText)
            props.put("recognizedText", recognizedText)
            trackEvent(MixpanelEvent.TIPS_SEGMENT_FINISHED, props)
        } catch (_: JSONException) {
        }
    }

    override fun EPISODE_TRAINING_SETTING_OPENED(courseName: String, episodeName: String) {
        try {
            val props = JSONObject()
            props.put("episodeName", episodeName)
            props.put("courseName", courseName)
            trackEvent(MixpanelEvent.EPISODE_TRAINING_SETTING_OPENED, props)
        } catch (_: JSONException) {
        }
    }

    override fun EPISODE_VIDEO_SETTING_OPENED(courseName: String, episodeName: String) {
        try {
            val props = JSONObject()
            props.put("episodeName", episodeName)
            props.put("courseName", courseName)
            trackEvent(MixpanelEvent.EPISODE_VIDEO_SETTING_OPENED, props)
        } catch (_: JSONException) {
        }
    }

    override fun EPISODE_VIDEO_SPEED_CHANGED(courseName: String, episodeName: String, segmentIndex: Int, speed: Float) {
        try {
            val props = JSONObject()
            props.put("episodeName", episodeName)
            props.put("courseName", courseName)
            props.put("segmentIndex", segmentIndex)
            props.put("speed", speed)
            trackEvent(MixpanelEvent.EPISODE_VIDEO_SPEED_CHANGED, props)
        } catch (_: JSONException) {
        }
    }

    override fun EPISODE_INFO_OPENED(courseName: String, episodeName: String, source: Source) {
        try {
            val props = JSONObject()
            props.put("episodeName", episodeName)
            props.put("courseName", courseName)
            props.put("source", source)
            trackEvent(MixpanelEvent.EPISODE_INFO_OPENED, props)
        } catch (_: JSONException) {
        }
    }

    override fun APPLICATION_OPENED_NOTIFICATION(text: String) {
        try {
            val props = JSONObject()
            props.put("text", text)
            trackEvent(MixpanelEvent.APPLICATION_OPENED_NOTIFICATION, props)
        } catch (_: JSONException) {
        }
    }

    override fun JOURNEY_TAB_OPENED(section: JourneySectionType?) {
        try {
            val props = JSONObject()
            props.put("section", section)
            trackEvent(MixpanelEvent.JOURNEY_TAB_OPENED, props)
        } catch (_: JSONException) {
        }
    }

    override fun JOURNEY_UNIT_COMPLETED() {
        trackEvent(MixpanelEvent.JOURNEY_UNIT_COMPLETED, null)
    }

    override fun JOURNEY_SECTION_COMPLETED() {
        trackEvent(MixpanelEvent.JOURNEY_SECTION_COMPLETED, null)
    }

    override fun JOURNEY_VIEW_SECTION_LIST() {
        trackEvent(MixpanelEvent.JOURNEY_VIEW_SECTION_LIST, null)
    }

    override fun PRONUNCIATION_OPENED(phrases: List<String>, source: Source) {
        try {
            val props = JSONObject()
            props.put("phrases", phrases)
            props.put("source", source)
            trackEvent(MixpanelEvent.PRONUNCIATION_OPENED, props)
        } catch (_: JSONException) {
        }
    }

    override fun PRONUNCIATION_CLOSED(qualities: Map<String, Int>, source: Source) {
        try {
            val props = JSONObject()
            props.put("qualities", JSONObject(qualities as Map<*, *>))
            props.put("source", source)
            trackEvent(MixpanelEvent.PRONUNCIATION_CLOSED, props)
        } catch (_: JSONException) {
        }
    }

    override fun PRONUNCIATION_RECORD_LISTENED(phrase: String) {
        try {
            val props = JSONObject()
            props.put("phrase", phrase)
            trackEvent(MixpanelEvent.PRONUNCIATION_RECORD_LISTENED, props)
        } catch (_: JSONException) {
        }
    }

    override fun PRONUNCIATION_TRANSLATION_VIEWED(phrase: String) {
        try {
            val props = JSONObject()
            props.put("phrase", phrase)
            trackEvent(MixpanelEvent.PRONUNCIATION_TRANSLATION_VIEWED, props)
        } catch (_: JSONException) {
        }
    }

    override fun PRONUNCIATION_SCORE_VIEW(courseName: String, episodeName: String, quality: Int) {
        try {
            val props = JSONObject()
            props.put("courseName", courseName)
            props.put("episodeName", episodeName)
            props.put("quality", quality)
            trackEvent(MixpanelEvent.PRONUNCIATION_SCORE_VIEW, props)
        } catch (_: JSONException) {
        }
    }

    override fun PRONUNCIATION_SCORE_VIEW_ADVANCED_METRICS(courseName: String, episodeName: String, intonation: Int, fluency: Int) {
        try {
            val props = JSONObject()
            props.put("courseName", courseName)
            props.put("episodeName", episodeName)
            props.put("intonation", intonation)
            props.put("fluency", fluency)
            trackEvent(MixpanelEvent.PRONUNCIATION_SCORE_VIEW_ADVANCED_METRICS, props)
        } catch (_: JSONException) {
        }
    }

    override fun PRONUNCIATION_SCORE_LISTEN_SAMPLE(sampleKind: String) {
        try {
            val props = JSONObject()
            props.put("sampleKind", sampleKind)
            trackEvent(MixpanelEvent.PRONUNCIATION_SCORE_LISTEN_SAMPLE, props)
        } catch (_: JSONException) {
        }
    }

    override fun PRONUNCIATION_SCORE_CLOSE(episodeName: String) {
        try {
            val props = JSONObject()
            props.put("episodeName", episodeName)
            trackEvent(MixpanelEvent.PRONUNCIATION_SCORE_CLOSE, props)
        } catch (_: JSONException) {
        }
    }

    override fun PRONUNCIATION_SCORE_SKIP(episodeName: String) {
        try {
            val props = JSONObject()
            props.put("episodeName", episodeName)
            trackEvent(MixpanelEvent.PRONUNCIATION_SCORE_SKIP, props)
        } catch (_: JSONException) {
        }
    }

    override fun WATCH_TAB_OPENED() {
        trackEvent(MixpanelEvent.WATCH_TAB_OPENED, null)
    }

    override fun WATCH_PACK_OPENED(packName: String) {
        try {
            val props = JSONObject()
            props.put("packName", packName)
            trackEvent(MixpanelEvent.WATCH_PACK_OPENED, props)
        } catch (_: JSONException) {
        }
    }

    override fun RECENT_VIEW() {
        trackEvent(MixpanelEvent.RECENT_VIEW, null)
    }

    override fun ACHIEVEMENTS_VIEW_TODAY_COMPLETED(days: Int) {
        try {
            val props = JSONObject()
            props.put("days", days)
            trackEvent(MixpanelEvent.ACHIEVEMENTS_VIEW_TODAY_COMPLETED, props)
        } catch (_: JSONException) {
        }
    }

    override fun ACHIEVEMENTS_SHARE_TODAY_COMPLETED(days: Int) {
        try {
            val props = JSONObject()
            props.put("days", days)
            trackEvent(MixpanelEvent.ACHIEVEMENTS_SHARE_TODAY_COMPLETED, props)
        } catch (_: JSONException) {
        }
    }

    override fun ACHIEVEMENTS_VIEW_ACHIEVEMENT(source: Source, kind: AchievementKind, level: Int) {
        try {
            val props = JSONObject()
            props.put("source", source)
            props.put("kind", kind)
            props.put("level", level)
            trackEvent(MixpanelEvent.ACHIEVEMENTS_VIEW_ACHIEVEMENT, props)
        } catch (_: JSONException) {
        }
    }

    override fun ACHIEVEMENTS_VIEW_LOSCAR(source: Source, courseName: String) {
        try {
            val props = JSONObject()
            props.put("source", source)
            props.put("courseName", courseName)
            trackEvent(MixpanelEvent.ACHIEVEMENTS_VIEW_LOSCAR, props)
        } catch (_: JSONException) {
        }
    }

    override fun ACHIEVEMENTS_SHARE_ACHIEVEMENT(kind: AchievementKind) {
        try {
            val props = JSONObject()
            props.put("kind", kind)
            trackEvent(MixpanelEvent.ACHIEVEMENTS_SHARE_ACHIEVEMENT, props)
        } catch (_: JSONException) {
        }
    }

    override fun ACHIEVEMENTS_SHARE_LOSCAR(courseName: String) {
        try {
            val props = JSONObject()
            props.put("courseName", courseName)
            trackEvent(MixpanelEvent.ACHIEVEMENTS_SHARE_LOSCAR, props)
        } catch (_: JSONException) {
        }
    }

    override fun ACHIEVEMENTS_VIEW_TODAY_COMPLETED_AWARD_PROGRESS_LIST() {
        trackEvent(MixpanelEvent.ACHIEVEMENTS_VIEW_TODAY_COMPLETED_AWARD_PROGRESS_LIST, null)
    }

    override fun ACHIEVEMENTS_VIEW_PROGRESS_NESTED_AWARD_LIST(kind: AchievementKind) {
        try {
            val props = JSONObject()
            props.put("kind", kind)
            trackEvent(MixpanelEvent.ACHIEVEMENTS_VIEW_PROGRESS_NESTED_AWARD_LIST, props)
        } catch (_: JSONException) {
        }
    }

    override fun ACHIEVEMENTS_VIEW_PROGRESS_NESTED_LOSCAR_LIST() {
        trackEvent(MixpanelEvent.ACHIEVEMENTS_VIEW_PROGRESS_NESTED_LOSCAR_LIST, null)
    }

    override fun PROGRESS_VIEW() {
        trackEvent(MixpanelEvent.PROGRESS_VIEW, null)
    }

    override fun SETTINGS_VIEW() {
        trackEvent(MixpanelEvent.SETTINGS_VIEW, null)
    }

    override fun CHATS_STARTED_TOPIC(partner: String, topic: String, level: String, source: Source) {
        try {
            val props = JSONObject()
            props.put("partner", partner)
            props.put("topic", topic)
            props.put("level", level)
            props.put("source", source)
            trackEvent(MixpanelEvent.CHATS_STARTED_TOPIC, props)
        } catch (_: JSONException) {
        }
    }

    override fun CHATS_FINISHED_TOPIC(partner: String, topic: String, level: String, quality: Float, source: Source) {
        try {
            val props = JSONObject()
            props.put("partner", partner)
            props.put("topic", topic)
            props.put("level", level)
            props.put("quality", quality)
            props.put("source", source)
            trackEvent(MixpanelEvent.CHATS_FINISHED_TOPIC, props)
        } catch (_: JSONException) {
        }
    }

    override fun CHATS_PLAYED_RECORDED_PHRASE(partner: String, topic: String, level: String, phrase: String, mode: String) {
        try {
            val props = JSONObject()
            props.put("partner", partner)
            props.put("topic", topic)
            props.put("level", level)
            props.put("phrase", phrase)
            props.put("mode", mode)
            trackEvent(MixpanelEvent.CHATS_PLAYED_RECORDED_PHRASE, props)
        } catch (_: JSONException) {
        }
    }

    override fun CHATS_TAPPED_FINISH(partner: String, topic: String, level: String, quality: Float) {
        try {
            val props = JSONObject()
            props.put("partner", partner)
            props.put("topic", topic)
            props.put("level", level)
            props.put("quality", quality)
            trackEvent(MixpanelEvent.CHATS_TAPPED_FINISH, props)
        } catch (_: JSONException) {
        }
    }

    override fun CHATS_TAPPED_CONTINUE(partner: String, topic: String, level: String) {
        try {
            val props = JSONObject()
            props.put("partner", partner)
            props.put("topic", topic)
            props.put("level", level)
            trackEvent(MixpanelEvent.CHATS_TAPPED_CONTINUE, props)
        } catch (_: JSONException) {
        }
    }

    override fun CHATS_TAPPED_START_OVER(partner: String, topic: String, level: String) {
        try {
            val props = JSONObject()
            props.put("partner", partner)
            props.put("topic", topic)
            props.put("level", level)
            trackEvent(MixpanelEvent.CHATS_TAPPED_START_OVER, props)
        } catch (_: JSONException) {
        }
    }

    override fun CHATS_TAPPED_CLOSE(partner: String, topic: String, level: String) {
        try {
            val props = JSONObject()
            props.put("partner", partner)
            props.put("topic", topic)
            props.put("level", level)
            trackEvent(MixpanelEvent.CHATS_TAPPED_CLOSE, props)
        } catch (_: JSONException) {
        }
    }

    override fun CHATS_TAPPED_NATIVE_PHRASE(partner: String, topic: String, level: String, phrase: String) {
        try {
            val props = JSONObject()
            props.put("partner", partner)
            props.put("topic", topic)
            props.put("level", level)
            props.put("phrase", phrase)
            trackEvent(MixpanelEvent.CHATS_TAPPED_NATIVE_PHRASE, props)
        } catch (_: JSONException) {
        }
    }

    override fun CHATS_TAPPED_EXERCISE_TRANSLATE(partner: String, topic: String, level: String, phrase: String) {
        try {
            val props = JSONObject()
            props.put("partner", partner)
            props.put("topic", topic)
            props.put("level", level)
            props.put("phrase", phrase)
            trackEvent(MixpanelEvent.CHATS_TAPPED_EXERCISE_TRANSLATE, props)
        } catch (_: JSONException) {
        }
    }

    override fun CHATS_TAPPED_TRY_AGAIN_REWARD(partner: String, topic: String, level: String, quality: Float) {
        try {
            val props = JSONObject()
            props.put("partner", partner)
            props.put("topic", topic)
            props.put("level", level)
            props.put("quality", quality)
            trackEvent(MixpanelEvent.CHATS_TAPPED_TRY_AGAIN_REWARD, props)
        } catch (_: JSONException) {
        }
    }

    override fun CHATS_TAPPED_READ_MODE() {
        trackEvent(MixpanelEvent.CHATS_TAPPED_READ_MODE, null)
    }

    override fun CHATS_TAPPED_LISTEN_MODE() {
        trackEvent(MixpanelEvent.CHATS_TAPPED_LISTEN_MODE, null)
    }

    override fun PRONUNCIATION_DETAILS_VIEW(phrase: String) {
        try {
            val props = JSONObject()
            props.put("phrase", phrase)
            trackEvent(MixpanelEvent.PRONUNCIATION_DETAILS_VIEW, props)
        } catch (_: JSONException) {
        }
    }

    override fun PRONUNCIATION_DETAILS_NATIVE_LISTENED_WORD(phrase: String, word: String) {
        try {
            val props = JSONObject()
            props.put("phrase", phrase)
            props.put("word", word)
            trackEvent(MixpanelEvent.PRONUNCIATION_DETAILS_NATIVE_LISTENED_WORD, props)
        } catch (_: JSONException) {
        }
    }

    override fun PRONUNCIATION_DETAILS_SCROLL_WORD(phrase: String, fromWord: String, toWord: String) {
        try {
            val props = JSONObject()
            props.put("phrase", phrase)
            props.put("fromWord", fromWord)
            props.put("toWord", toWord)
            trackEvent(MixpanelEvent.PRONUNCIATION_DETAILS_SCROLL_WORD, props)
        } catch (_: JSONException) {
        }
    }

    override fun PRONUNCIATION_DETAILS_NATIVE_LISTENED_SYMBOL(phrase: String, word: String, symbol: String) {
        try {
            val props = JSONObject()
            props.put("phrase", phrase)
            props.put("word", word)
            props.put("symbol", symbol)
            trackEvent(MixpanelEvent.PRONUNCIATION_DETAILS_NATIVE_LISTENED_SYMBOL, props)
        } catch (_: JSONException) {
        }
    }

    override fun PRONUNCIATION_DETAILS_SCROLL_SYMBOL(phrase: String, word: String, fromSymbol: String, toSymbol: String) {
        try {
            val props = JSONObject()
            props.put("phrase", phrase)
            props.put("word", word)
            props.put("fromSymbol", fromSymbol)
            props.put("toSymbol", toSymbol)
            trackEvent(MixpanelEvent.PRONUNCIATION_DETAILS_SCROLL_SYMBOL, props)
        } catch (_: JSONException) {
        }
    }

    override fun SETTINGS_CHANGED_ICON(iconId: Int) {
        try {
            val props = JSONObject()
            props.put("iconID", iconId)
            trackEvent(MixpanelEvent.SETTINGS_CHANGED_ICON, props)
        } catch (_: JSONException) {
        }
    }

    override fun SETTINGS_LEVEL_SELECTED(level: String) {
        try {
            val props = JSONObject()
            props.put("level", level)
            trackEvent(MixpanelEvent.SETTINGS_LEVEL_SELECTED, props)
        } catch (_: JSONException) {
        }
    }

    override fun FAVORITES_DELETE_WORD(favoriteId: Int) {
        try {
            val props = JSONObject()
            props.put("favoriteID", favoriteId)
            trackEvent(MixpanelEvent.FAVORITES_DELETE_WORD, props)
        } catch (_: JSONException) {
        }
    }

    override fun FAVORITES_VOICEOVER_TAPPED(favoriteId: Int) {
        try {
            val props = JSONObject()
            props.put("favoriteID", favoriteId)
            trackEvent(MixpanelEvent.FAVORITES_VOICEOVER_TAPPED, props)
        } catch (_: JSONException) {
        }
    }

    override fun FAVORITES_WORDS_ADDED(props: JSONObject) {
        
        trackEvent(MixpanelEvent.FAVORITES_WORDS_ADDED, props)
    }

    override fun FAQ_VIEW() {
        trackEvent(MixpanelEvent.FAQ_VIEW, null)
    }

    override fun FAQ_TOPIC(topicId: Int) {
        try {
            val props = JSONObject()
            props.put("id", topicId)
            trackEvent(MixpanelEvent.FAQ_TOPIC, props)
        } catch (_: JSONException) {
        }
    }

    override fun FAQ_QUESTION() {
        trackEvent(MixpanelEvent.FAQ_QUESTION, null)
    }

    override fun WORDS_VIEW() {
        trackEvent(MixpanelEvent.WORDS_VIEW, null)
    }

    override fun WORDS_START_DAILY_PRACTICE(difficulty: String, wordsCount: Int, source: Source, type: String) {
        try {
            val props = JSONObject()
            props.put("difficulty", difficulty)
            props.put("wordsCount", wordsCount)
            props.put("source", source)
            props.put("type", type)
            trackEvent(MixpanelEvent.WORDS_START_DAILY_PRACTICE, props)
        } catch (_: JSONException) {
        }
    }

    override fun WORDS_VIEW_PACK(packName: String) {
        try {
            val props = JSONObject()
            props.put("packName", packName)
            trackEvent(MixpanelEvent.WORDS_VIEW_PACK, props)
        } catch (_: JSONException) {
        }
    }

    override fun WORDS_VIEW_IN_PROGRESS_LIST() {
        trackEvent(MixpanelEvent.WORDS_VIEW_IN_PROGRESS_LIST, null)
    }

    override fun WORDS_VIEW_LEARNED() {
        trackEvent(MixpanelEvent.WORDS_VIEW_LEARNED, null)
    }

    override fun WORDS_CHANGE_DAILY(difficulty: String, wordsCount: Int) {
        try {
            val props = JSONObject()
            props.put("difficulty", difficulty)
            props.put("wordsCount", wordsCount)
            trackEvent(MixpanelEvent.WORDS_CHANGE_DAILY, props)
        } catch (_: JSONException) {
        }
    }

    override fun WORDS_VIEW_DAILY_PRACTICE_RESULT(difficulty: String, wordsCount: Int, source: Source, type: String) {
        try {
            val props = JSONObject()
            props.put("difficulty", difficulty)
            props.put("wordsCount", wordsCount)
            props.put("source", source)
            props.put("type", type)
            trackEvent(MixpanelEvent.WORDS_VIEW_DAILY_PRACTICE_RESULT, props)
        } catch (_: JSONException) {
        }
    }

    override fun WIDGET_ADD(source: Source) {
        try {
            val props = JSONObject()
            props.put("source", source)
            trackEvent(MixpanelEvent.WIDGET_ADD, props)
        } catch (_: JSONException) {
        }
    }

    override fun WIDGET_SKIP(source: Source) {
        try {
            val props = JSONObject()
            props.put("source", source)
            trackEvent(MixpanelEvent.WIDGET_SKIP, props)
        } catch (_: JSONException) {
        }
    }

    override fun WIDGET_APP_OPENED(source: WidgetAppOpenedSource) {
        try {
            val props = JSONObject()
            props.put("source", source)
            trackEvent(MixpanelEvent.WIDGET_APP_OPENED, props)
        } catch (_: JSONException) {
        }
    }

    override fun WIDGET_WORD_SKIP() {
        trackEvent(MixpanelEvent.WIDGET_WORD_SKIP, null)
    }

    override fun VOCABULARY_TEST_START() {
        trackEvent(MixpanelEvent.VOCABULARY_TEST_START, null)
    }

    override fun VOCABULARY_TEST_SKIP() {
        trackEvent(MixpanelEvent.VOCABULARY_TEST_SKIP, null)
    }

    override fun VOCABULARY_TEST_VIEW_RESULT() {
        trackEvent(MixpanelEvent.VOCABULARY_TEST_VIEW_RESULT, null)
    }

    override fun VOCABULARY_TEST_COMPLETE() {
        trackEvent(MixpanelEvent.VOCABULARY_TEST_COMPLETE, null)
    }

    override fun GRAMMAR_TEST_START() {
        trackEvent(MixpanelEvent.GRAMMAR_TEST_START, null)
    }

    override fun GRAMMAR_TEST_SKIP() {
        trackEvent(MixpanelEvent.GRAMMAR_TEST_SKIP, null)
    }

    override fun GRAMMAR_TEST_VIEW_RESULT(cefrScore: String) {
        try {
            val props = JSONObject()
            props.put("CEFR", cefrScore)
            trackEvent(MixpanelEvent.GRAMMAR_TEST_VIEW_RESULT, props)
        } catch (_: JSONException) {
        }
    }

    override fun GRAMMAR_TEST_PRESS_CLOSE() {
        trackEvent(MixpanelEvent.GRAMMAR_TEST_PRESS_CLOSE, null)
    }

    override fun LEXICAL_TEST_START() {
        trackEvent(MixpanelEvent.LEXICAL_TEST_START, null)
    }

    override fun LEXICAL_TEST_SKIP() {
        trackEvent(MixpanelEvent.LEXICAL_TEST_SKIP, null)
    }

    override fun LEXICAL_TEST_VIEW_RESULT(time: Int, correct: Int) {
        try {
            val props = JSONObject()
            props.put("Time", time)
            props.put("Correct", correct)
            trackEvent(MixpanelEvent.LEXICAL_TEST_VIEW_RESULT, props)
        } catch (_: JSONException) {
        }
    }

    override fun LEXICAL_TEST_PRESS_CLOSE() {
        trackEvent(MixpanelEvent.LEXICAL_TEST_PRESS_CLOSE, null)
    }

    override fun SPEAK_VIEW() {
        trackEvent(MixpanelEvent.SPEAK_VIEW, null)
    }

    override fun SPEAK_AI_CHATS_VIEW() {
        trackEvent(MixpanelEvent.SPEAK_AI_CHATS_VIEW, null)
    }

    override fun SPEAK_AI_CHATS_TOPIC_VIEW(id: Int) {
        try {
            val props = JSONObject()
            props.put("id", id)
            trackEvent(MixpanelEvent.SPEAK_AI_CHATS_TOPIC_VIEW, props)
        } catch (_: JSONException) {
        }
    }

    override fun SPEAK_EXPERIENCES_VIEW() {
        trackEvent(MixpanelEvent.SPEAK_EXPERIENCES_VIEW, null)
    }

    override fun SPEAK_EXPERIENCES_EPISODE_LIST(id: Int) {
        try {
            val props = JSONObject()
            props.put("id", id)
            trackEvent(MixpanelEvent.SPEAK_EXPERIENCES_EPISODE_LIST, props)
        } catch (_: JSONException) {
        }
    }

    override fun SPEAK_EXPERIENCES_COURSE_DETAILS(id: Int) {
        try {
            val props = JSONObject()
            props.put("id", id)
            trackEvent(MixpanelEvent.SPEAK_EXPERIENCES_COURSE_DETAILS, props)
        } catch (_: JSONException) {
        }
    }

    override fun SPEAK_PRONUNCIATION_VIEW() {
        trackEvent(MixpanelEvent.SPEAK_PRONUNCIATION_VIEW, null)
    }

    override fun SPEAK_PRONUNCIATION_LEVEL_FILTER_VIEW() {
        trackEvent(MixpanelEvent.SPEAK_PRONUNCIATION_LEVEL_FILTER_VIEW, null)
    }

    override fun SPEAK_PRONUNCIATION_LEVEL_FILTER_APPLY(level: String) {
        try {
            val props = JSONObject()
            props.put("level", level)
            trackEvent(MixpanelEvent.SPEAK_PRONUNCIATION_LEVEL_FILTER_APPLY, props)
        } catch (_: JSONException) {
        }
    }

    override fun SPEAK_PRONUNCIATION_TOPIC_FILTER_VIEW() {
        trackEvent(MixpanelEvent.SPEAK_PRONUNCIATION_TOPIC_FILTER_VIEW, null)
    }

    override fun SPEAK_PRONUNCIATION_TOPIC_FILTER_APPLY(topic: Int) {
        try {
            val props = JSONObject()
            props.put("topic", topic)
            trackEvent(MixpanelEvent.SPEAK_PRONUNCIATION_TOPIC_FILTER_APPLY, props)
        } catch (_: JSONException) {
        }
    }

    override fun SPEAK_PRONUNCIATION_FILTER_RESET() {
        trackEvent(MixpanelEvent.SPEAK_PRONUNCIATION_FILTER_RESET, null)
    }

    override fun SPEAK_READING_CHATS_VIEW() {
        trackEvent(MixpanelEvent.SPEAK_READING_CHATS_VIEW, null)
    }

    override fun SPEAK_READING_CHATS_PARTNER_TAP(id: Int) {
        try {
            val props = JSONObject()
            props.put("id", id)
            trackEvent(MixpanelEvent.SPEAK_READING_CHATS_PARTNER_TAP, props)
        } catch (_: JSONException) {
        }
    }

    override fun SPEAK_READING_CHATS_DIFFICULTY_VIEW() {
        trackEvent(MixpanelEvent.SPEAK_READING_CHATS_DIFFICULTY_VIEW, null)
    }

    override fun SPEAK_READING_CHATS_DIFFICULTY_APPLY(level: String) {
        try {
            val props = JSONObject()
            props.put("level", level)
            trackEvent(MixpanelEvent.SPEAK_READING_CHATS_DIFFICULTY_APPLY, props)
        } catch (_: JSONException) {
        }
    }

    override fun SPEAK_SEARCH_OPEN_SEARCH() {
        trackEvent(MixpanelEvent.SPEAK_SEARCH_OPEN_SEARCH, null)
    }

    override fun SPEAK_SEARCH_PRESS_SEARCH(searchText: String, type: SpeakSearchType) {
        try {
            val props = JSONObject()
            props.put("search_text", searchText)
            props.put("type", type)
            trackEvent(MixpanelEvent.SPEAK_SEARCH_PRESS_SEARCH, props)
        } catch (_: JSONException) {
        }
    }

    override fun SPEAK_SEARCH_RETURN_RESULT(topic: String, type: SpeakSearchType) {
        try {
            val props = JSONObject()
            props.put("topic", topic)
            props.put("type", type)
            trackEvent(MixpanelEvent.SPEAK_SEARCH_RETURN_RESULT, props)
        } catch (_: JSONException) {
        }
    }

    override fun SPEAK_SEARCH_START_PRACTICE(type: SpeakSearchType) {
        try {
            val props = JSONObject()
            props.put("type", type)
            trackEvent(MixpanelEvent.SPEAK_SEARCH_START_PRACTICE, props)
        } catch (_: JSONException) {
        }
    }

    override fun SPEAK_SEARCH_PRESS_SUGGESTION(searchText: String) {
        try {
            val props = JSONObject()
            props.put("search_text", searchText)
            trackEvent(MixpanelEvent.SPEAK_SEARCH_PRESS_SUGGESTION, props)
        } catch (_: JSONException) {
        }
    }

    override fun JOURNEY_SETTINGS_EXTENDED_FEEDBACK_MODAL(kind: String) {
        try {
            val props = JSONObject()
            props.put("kind", kind)
            trackEvent(MixpanelEvent.JOURNEY_SETTINGS_EXTENDED_FEEDBACK_MODAL, props)
        } catch (_: JSONException) {
        }
    }

    override fun JOURNEY_SETTINGS_DISABLED_KIND(kind: String) {
        try {
            val props = JSONObject()
            props.put("kind", kind)
            trackEvent(MixpanelEvent.JOURNEY_SETTINGS_DISABLED_KIND, props)
        } catch (_: JSONException) {
        }
    }

    override fun JOURNEY_SETTINGS_OPEN_FULL_SCREEN(source: Source) {
        try {
            val props = JSONObject()
            props.put("source", source)
            trackEvent(MixpanelEvent.JOURNEY_SETTINGS_OPEN_FULL_SCREEN, props)
        } catch (_: JSONException) {
        }
    }

    override fun JOURNEY_SETTINGS_CLOSE_FULL_SCREEN() {
        trackEvent(MixpanelEvent.JOURNEY_SETTINGS_CLOSE_FULL_SCREEN, null)
    }

    override fun JOURNEY_SETTINGS_SAVE_DISABLED_KINDS(kinds: List<String>) {
        try {
            val props = JSONObject()
            props.put("kinds", kinds)
            trackEvent(MixpanelEvent.JOURNEY_SETTINGS_SAVE_DISABLED_KINDS, props)
        } catch (_: JSONException) {
        }
    }

    override fun WORDS_COLLECTIONS_VIEW_COLLECTION_LIST(source: WordsCollectionsSourceKind, isAdding: Boolean) {
        try {
            val props = JSONObject()
            props.put("source", source)
            props.put("is_adding", isAdding)
            trackEvent(MixpanelEvent.WORDS_COLLECTIONS_VIEW_COLLECTION_LIST, props)
        } catch (_: JSONException) {
        }
    }

    override fun WORDS_COLLECTIONS_VIEW_COLLECTION_EDITING(isEditing: Boolean) {
        try {
            val props = JSONObject()
            props.put("is_editing", isEditing)
            trackEvent(MixpanelEvent.WORDS_COLLECTIONS_VIEW_COLLECTION_EDITING, props)
        } catch (_: JSONException) {
        }
    }

    override fun WORDS_COLLECTIONS_CLOSE_COLLECTION_EDITING() {
        trackEvent(MixpanelEvent.WORDS_COLLECTIONS_CLOSE_COLLECTION_EDITING, null)
    }

    override fun WORDS_COLLECTIONS_SAVE_COLLECTION() {
        trackEvent(MixpanelEvent.WORDS_COLLECTIONS_SAVE_COLLECTION, null)
    }

    override fun WORDS_COLLECTIONS_VIEW_USER_COLLECTION(source: Source) {
        try {
            val props = JSONObject()
            props.put("source", source)
            trackEvent(MixpanelEvent.WORDS_COLLECTIONS_VIEW_USER_COLLECTION, props)
        } catch (_: JSONException) {
        }
    }

    override fun WORDS_COLLECTIONS_ADD_WORD(kind: AddWordsCollectionKind) {
        try {
            val props = JSONObject()
            props.put("kind", kind)
            trackEvent(MixpanelEvent.WORDS_COLLECTIONS_ADD_WORD, props)
        } catch (_: JSONException) {
        }
    }

    override fun GET_STARTED_VIEW() {
        trackEvent(MixpanelEvent.GET_STARTED_VIEW, null)
    }

    override fun GET_STARTED_TAPPED_GET_STARTED() {
        trackEvent(MixpanelEvent.GET_STARTED_TAPPED_GET_STARTED, null)
    }

    override fun GET_STARTED_TAPPED_SIGN_IN() {
        trackEvent(MixpanelEvent.GET_STARTED_TAPPED_SIGN_IN, null)
    }

    override fun GET_STARTED_TAPPED_CLOSE() {
        trackEvent(MixpanelEvent.GET_STARTED_TAPPED_CLOSE, null)
    }

    override fun LEADERBOARD_FINISHED_WEEK_VIEW() {
        trackEvent(MixpanelEvent.LEADERBOARD_FINISHED_WEEK_VIEW, null)
    }

    override fun LEADERBOARD_FINISHED_WEEK_CLOSE() {
        trackEvent(MixpanelEvent.LEADERBOARD_FINISHED_WEEK_CLOSE, null)
    }

    override fun LEADERBOARD_JOIN_VIEW(source: LeaderboardSource) {
        try {
            val props = JSONObject()
            props.put("source", source)
            trackEvent(MixpanelEvent.LEADERBOARD_JOIN_VIEW, props)
        } catch (_: JSONException) {
        }
    }

    override fun LEADERBOARD_JOIN_CLOSE() {
        trackEvent(MixpanelEvent.LEADERBOARD_JOIN_CLOSE, null)
    }

    override fun LEADERBOARD_TABLE_VIEW(source: LeaderboardSource) {
        try {
            val props = JSONObject()
            props.put("source", source)
            trackEvent(MixpanelEvent.LEADERBOARD_TABLE_VIEW, props)
        } catch (_: JSONException) {
        }
    }

    override fun LEADERBOARD_TABLE_CLOSE() {
        trackEvent(MixpanelEvent.LEADERBOARD_TABLE_CLOSE, null)
    }

    override fun LEADERBOARD_USER_INFO_VIEW() {
        trackEvent(MixpanelEvent.LEADERBOARD_USER_INFO_VIEW, null)
    }

    override fun LEADERBOARD_USER_INFO_CLOSE() {
        trackEvent(MixpanelEvent.LEADERBOARD_USER_INFO_CLOSE, null)
    }

    override fun LEADERBOARD_USER_INFO_GENERATE_NAME() {
        trackEvent(MixpanelEvent.LEADERBOARD_USER_INFO_GENERATE_NAME, null)
    }

    override fun LEADERBOARD_USER_INFO_SAVE() {
        trackEvent(MixpanelEvent.LEADERBOARD_USER_INFO_SAVE, null)
    }

    override fun BUDDY_OPEN() {
        trackEvent(MixpanelEvent.BUDDY_OPEN, null)
    }

    override fun BUDDY_CLOSE() {
        trackEvent(MixpanelEvent.BUDDY_CLOSE, null)
    }

    override fun BUDDY_START_PRACTICE() {
        trackEvent(MixpanelEvent.BUDDY_START_PRACTICE, null)
    }

    override fun BUDDY_START_PHRASES() {
        trackEvent(MixpanelEvent.BUDDY_START_PHRASES, null)
    }

    override fun BUDDY_HINT(source: StudyBuddyTaskKind) {
        try {
            val props = JSONObject()
            props.put("source", source)
            trackEvent(MixpanelEvent.BUDDY_HINT, props)
        } catch (_: JSONException) {
        }
    }

    override fun BUDDY_PAUSE(source: StudyBuddyTaskKind) {
        try {
            val props = JSONObject()
            props.put("source", source)
            trackEvent(MixpanelEvent.BUDDY_PAUSE, props)
        } catch (_: JSONException) {
        }
    }

    override fun BUDDY_MISTAKE_DETAILS() {
        trackEvent(MixpanelEvent.BUDDY_MISTAKE_DETAILS, null)
    }

    override fun BUDDY_VIEW_RESULTS() {
        trackEvent(MixpanelEvent.BUDDY_VIEW_RESULTS, null)
    }

    override fun BUDDY_NEXT_PRACTICE() {
        trackEvent(MixpanelEvent.BUDDY_NEXT_PRACTICE, null)
    }

    override fun BUDDY_START_OVER() {
        trackEvent(MixpanelEvent.BUDDY_START_OVER, null)
    }

    override fun GRAMMAR_TAB_OPEN() {
        trackEvent(MixpanelEvent.GRAMMAR_TAB_OPEN, null)
    }

    override fun GRAMMAR_VIEW_THEORY(source: GrammarExerciseSource) {
        try {
            val props = JSONObject()
            props.put("source", source)
            trackEvent(MixpanelEvent.GRAMMAR_VIEW_THEORY, props)
        } catch (_: JSONException) {
        }
    }

    override fun GRAMMAR_START_EXERCISES() {
        trackEvent(MixpanelEvent.GRAMMAR_START_EXERCISES, null)
    }

    override fun GRAMMAR_VIEW_EXERCISES_RESULT() {
        trackEvent(MixpanelEvent.GRAMMAR_VIEW_EXERCISES_RESULT, null)
    }

    override fun GRAMMAR_START_SPEAKING() {
        trackEvent(MixpanelEvent.GRAMMAR_START_SPEAKING, null)
    }

    override fun GRAMMAR_VIEW_SPEAKING_MISTAKE_DETAILS() {
        trackEvent(MixpanelEvent.GRAMMAR_VIEW_SPEAKING_MISTAKE_DETAILS, null)
    }

    override fun GRAMMAR_VIEW_SPEAKING_RESULT() {
        trackEvent(MixpanelEvent.GRAMMAR_VIEW_SPEAKING_RESULT, null)
    }

    override fun GRAMMAR_PRESS_NEXT_PRACTICE(type: GrammarExerciseType) {
        try {
            val props = JSONObject()
            props.put("type", type)
            trackEvent(MixpanelEvent.GRAMMAR_PRESS_NEXT_PRACTICE, props)
        } catch (_: JSONException) {
        }
    }

    override fun GRAMMAR_FEEDBACK_SHOWN() {
        trackEvent(MixpanelEvent.GRAMMAR_FEEDBACK_SHOWN, null)
    }

    override fun GRAMMAR_LEVEL_CHANGE(level: String) {
        try {
            val props = JSONObject()
            props.put("level", level)
            trackEvent(MixpanelEvent.GRAMMAR_LEVEL_CHANGE, props)
        } catch (_: JSONException) {
        }
    }

    override fun AB_TEST_ANDROID_PAYWALL_JAN_12_26(isNew: Boolean) {
        try {
            val props = JSONObject()
            props.put("test_case", if (isNew) "new_flow" else "old_flow")
            trackEvent(MixpanelEvent.AB_TEST_ANDROID_PAYWALL_JAN_12_26, props)
        } catch (_: JSONException) {
        }
    }

    override fun AI_SPEAKING_RECOGNITION_TEST(recognitionModel: String, recognitionTime: Float, userRecordedAudioTime: Float, phraseReRecordRate: Float, maxRecognitionTime: Float, phraseAttempts: Int, phraseSent: Int, avgRecognitionPerAttempt: Float) {
        try {
            val props = JSONObject()
            props.put("recognition_model", recognitionModel)
            props.put("recognition_time", recognitionTime)
            props.put("user_recorded_audio_time", userRecordedAudioTime)
            props.put("phrase_re_record_rate", phraseReRecordRate)
            props.put("max_recognition_time", maxRecognitionTime)
            props.put("phrase_attempts", phraseAttempts)
            props.put("phrase_sent", phraseSent)
            props.put("avg_recognition_per_attempt", avgRecognitionPerAttempt)
            trackEvent(MixpanelEvent.AI_SPEAKING_RECOGNITION_TEST, props)
        } catch (_: JSONException) {
        }
    }

    companion object {
        @JvmField
        val INSTANCE = this

        fun createInstance(context: Context): MixpanelAnalyticsInput = MixpanelAnalytics(context)
    }
}
