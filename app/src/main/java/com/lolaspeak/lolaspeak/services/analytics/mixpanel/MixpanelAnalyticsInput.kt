package com.lolaspeak.lolaspeak.services.analytics.mixpanel

import com.lolaspeak.lolaspeak.modules.achievement.model.AchievementKind
import com.lolaspeak.lolaspeak.networking.model.grammar.GrammarExerciseType
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.model.AddWordsCollectionKind
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.model.EpisodeMode
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.model.GrammarExerciseSource
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.model.JourneySectionType
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.model.LeaderboardSource
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.model.PermissionsResult
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.model.PermissionsType
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.model.SettingFieldName
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.model.Source
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.model.SpeakSearchType
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.model.StudyBuddyTaskKind
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.model.TrainingSetting
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.model.WidgetAppOpenedSource
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.model.WordsCollectionsSourceKind
import io.sentry.protocol.SentryStackFrame
import java.util.List
import java.util.Map
import org.json.JSONObject
interface MixpanelAnalyticsInput {

    fun AB_TEST_ANDROID_PAYWALL_JAN_12_26(isNew: Boolean): Unit
    fun ACHIEVEMENTS_SHARE_ACHIEVEMENT(kind: AchievementKind): Unit
    fun ACHIEVEMENTS_SHARE_LOSCAR(courseName: String): Unit
    fun ACHIEVEMENTS_SHARE_TODAY_COMPLETED(days: Int): Unit
    fun ACHIEVEMENTS_VIEW_ACHIEVEMENT(source: Source, kind: AchievementKind, level: Int): Unit
    fun ACHIEVEMENTS_VIEW_LOSCAR(source: Source, courseName: String): Unit
    fun ACHIEVEMENTS_VIEW_PROGRESS_NESTED_AWARD_LIST(kind: AchievementKind): Unit
    fun ACHIEVEMENTS_VIEW_PROGRESS_NESTED_LOSCAR_LIST(): Unit
    fun ACHIEVEMENTS_VIEW_TODAY_COMPLETED(days: Int): Unit
    fun ACHIEVEMENTS_VIEW_TODAY_COMPLETED_AWARD_PROGRESS_LIST(): Unit
    fun AI_SPEAKING_RECOGNITION_TEST(recognitionModel: String, recognitionTime: Float, userRecordedAudioTime: Float, phraseReRecordRate: Float, maxRecognitionTime: Float, phraseAttempts: Int, phraseSent: Int, avgRecognitionPerAttempt: Float): Unit
    fun APPLICATION_OPENED_NOTIFICATION(text: String): Unit
    fun APPLICATION_PERMISSIONS(source: Source, type: PermissionsType, result: PermissionsResult): Unit
    fun BUDDY_CLOSE(): Unit
    fun BUDDY_HINT(source: StudyBuddyTaskKind): Unit
    fun BUDDY_MISTAKE_DETAILS(): Unit
    fun BUDDY_NEXT_PRACTICE(): Unit
    fun BUDDY_OPEN(): Unit
    fun BUDDY_PAUSE(source: StudyBuddyTaskKind): Unit
    fun BUDDY_START_OVER(): Unit
    fun BUDDY_START_PHRASES(): Unit
    fun BUDDY_START_PRACTICE(): Unit
    fun BUDDY_VIEW_RESULTS(): Unit
    fun CHATS_FINISHED_TOPIC(partner: String, topic: String, level: String, quality: Float, source: Source): Unit
    fun CHATS_PLAYED_RECORDED_PHRASE(partner: String, topic: String, level: String, phrase: String, mode: String): Unit
    fun CHATS_STARTED_TOPIC(partner: String, topic: String, level: String, source: Source): Unit
    fun CHATS_TAPPED_CLOSE(partner: String, topic: String, level: String): Unit
    fun CHATS_TAPPED_CONTINUE(partner: String, topic: String, level: String): Unit
    fun CHATS_TAPPED_EXERCISE_TRANSLATE(partner: String, topic: String, level: String, phrase: String): Unit
    fun CHATS_TAPPED_FINISH(partner: String, topic: String, level: String, quality: Float): Unit
    fun CHATS_TAPPED_LISTEN_MODE(): Unit
    fun CHATS_TAPPED_NATIVE_PHRASE(partner: String, topic: String, level: String, phrase: String): Unit
    fun CHATS_TAPPED_READ_MODE(): Unit
    fun CHATS_TAPPED_START_OVER(partner: String, topic: String, level: String): Unit
    fun CHATS_TAPPED_TRY_AGAIN_REWARD(partner: String, topic: String, level: String, quality: Float): Unit
    fun EPISODE_FINISH(episodeName: String, courseName: String, actionMode: Boolean, quality: Int, source: Source): Unit
    fun EPISODE_INFO_OPENED(courseName: String, episodeName: String, source: Source): Unit
    fun EPISODE_START(episodeName: String, courseName: String, episodeMode: EpisodeMode, source: Source): Unit
    fun EPISODE_TRAINING_SETTING(episodeName: String, courseName: String, segmentIndex: Int, trainingSetting: TrainingSetting): Unit
    fun EPISODE_TRAINING_SETTING_OPENED(courseName: String, episodeName: String): Unit
    fun EPISODE_VIDEO_SETTING_OPENED(courseName: String, episodeName: String): Unit
    fun EPISODE_VIDEO_SPEED_CHANGED(courseName: String, episodeName: String, segmentIndex: Int, speed: Float): Unit
    fun FAQ_QUESTION(): Unit
    fun FAQ_TOPIC(topicId: Int): Unit
    fun FAQ_VIEW(): Unit
    fun FAVORITES_DELETE_WORD(favoriteId: Int): Unit
    fun FAVORITES_VOICEOVER_TAPPED(favoriteId: Int): Unit
    fun FAVORITES_WORDS_ADDED(props: JSONObject): Unit
    fun FIRST_LAUNCH_AGE_SELECTED(id: Int, title: String): Unit
    fun FIRST_LAUNCH_GOAL_SELECTED(goal: String): Unit
    fun FIRST_LAUNCH_HOW_YOU_FIND_US_SELECTED(id: Int, title: String): Unit
    fun FIRST_LAUNCH_LANGUAGE_SELECTED(language: String): Unit
    fun FIRST_LAUNCH_LEVEL_SELECTED(level: String): Unit
    fun FIRST_LAUNCH_NAME_SENT(): Unit
    fun FIRST_LAUNCH_NOTIFICATIONS_TIME_SELECTED(time: String): Unit
    fun FIRST_LAUNCH_REASON_OPTIONS_SELECTED(ids: List<Integer>): Unit
    fun FIRST_LAUNCH_SKIP(): Unit
    fun FIRST_LAUNCH_SOURCE_OPTIONS_SELECTED(ids: List<Integer>): Unit
    fun FIRST_LAUNCH_START_PERSONALIZATION(): Unit
    fun FIRST_LAUNCH_STRUGGLE_OPTIONS_SELECTED(chosenOptions: List<Integer>): Unit
    fun FIRST_LAUNCH_TOPICS_SELECTED(topics: List<Integer>): Unit
    fun GET_STARTED_TAPPED_CLOSE(): Unit
    fun GET_STARTED_TAPPED_GET_STARTED(): Unit
    fun GET_STARTED_TAPPED_SIGN_IN(): Unit
    fun GET_STARTED_VIEW(): Unit
    fun GRAMMAR_FEEDBACK_SHOWN(): Unit
    fun GRAMMAR_LEVEL_CHANGE(level: String): Unit
    fun GRAMMAR_PRESS_NEXT_PRACTICE(type: GrammarExerciseType): Unit
    fun GRAMMAR_START_EXERCISES(): Unit
    fun GRAMMAR_START_SPEAKING(): Unit
    fun GRAMMAR_TAB_OPEN(): Unit
    fun GRAMMAR_TEST_PRESS_CLOSE(): Unit
    fun GRAMMAR_TEST_SKIP(): Unit
    fun GRAMMAR_TEST_START(): Unit
    fun GRAMMAR_TEST_VIEW_RESULT(cefrScore: String): Unit
    fun GRAMMAR_VIEW_EXERCISES_RESULT(): Unit
    fun GRAMMAR_VIEW_SPEAKING_MISTAKE_DETAILS(): Unit
    fun GRAMMAR_VIEW_SPEAKING_RESULT(): Unit
    fun GRAMMAR_VIEW_THEORY(source: GrammarExerciseSource): Unit
    fun JOURNEY_SECTION_COMPLETED(): Unit
    fun JOURNEY_SETTINGS_CLOSE_FULL_SCREEN(): Unit
    fun JOURNEY_SETTINGS_DISABLED_KIND(kind: String): Unit
    fun JOURNEY_SETTINGS_EXTENDED_FEEDBACK_MODAL(kind: String): Unit
    fun JOURNEY_SETTINGS_OPEN_FULL_SCREEN(source: Source): Unit
    fun JOURNEY_SETTINGS_SAVE_DISABLED_KINDS(kinds: List<String>): Unit
    fun JOURNEY_TAB_OPENED(section: JourneySectionType): Unit
    fun JOURNEY_UNIT_COMPLETED(): Unit
    fun JOURNEY_VIEW_SECTION_LIST(): Unit
    fun LEADERBOARD_FINISHED_WEEK_CLOSE(): Unit
    fun LEADERBOARD_FINISHED_WEEK_VIEW(): Unit
    fun LEADERBOARD_JOIN_CLOSE(): Unit
    fun LEADERBOARD_JOIN_VIEW(source: LeaderboardSource): Unit
    fun LEADERBOARD_TABLE_CLOSE(): Unit
    fun LEADERBOARD_TABLE_VIEW(source: LeaderboardSource): Unit
    fun LEADERBOARD_USER_INFO_CLOSE(): Unit
    fun LEADERBOARD_USER_INFO_GENERATE_NAME(): Unit
    fun LEADERBOARD_USER_INFO_SAVE(): Unit
    fun LEADERBOARD_USER_INFO_VIEW(): Unit
    fun LEXICAL_TEST_PRESS_CLOSE(): Unit
    fun LEXICAL_TEST_SKIP(): Unit
    fun LEXICAL_TEST_START(): Unit
    fun LEXICAL_TEST_VIEW_RESULT(time: Int, correct: Int): Unit
    fun ONBOARDING_COMPLETED(): Unit
    fun ONBOARDING_SEEK(): Unit
    fun ONBOARDING_STARTED(): Unit
    fun PAYWALL_CLOSE(): Unit
    fun PAYWALL_PRESS_PURCHASE(source: Source, type: String, duration: String): Unit
    fun PAYWALL_PURCHASE_COMPLETED(source: Source, type: String, duration: String): Unit
    fun PAYWALL_SCROLL(): Unit
    fun PAYWALL_TAPPED_OPTION(source: Source, type: String, episodeName: String, duration: String, isRepeatTap: Boolean): Unit
    fun PAYWALL_VIEW(source: Source, type: String, episodeName: String): Unit
    fun PROGRESS_VIEW(): Unit
    fun PRONUNCIATION_CLOSED(qualities: Map<String, Integer>, source: Source): Unit
    fun PRONUNCIATION_DETAILS_NATIVE_LISTENED_SYMBOL(phrase: String, word: String, symbol: String): Unit
    fun PRONUNCIATION_DETAILS_NATIVE_LISTENED_WORD(phrase: String, word: String): Unit
    fun PRONUNCIATION_DETAILS_SCROLL_SYMBOL(phrase: String, word: String, fromSymbol: String, toSymbol: String): Unit
    fun PRONUNCIATION_DETAILS_SCROLL_WORD(phrase: String, fromWord: String, toWord: String): Unit
    fun PRONUNCIATION_DETAILS_VIEW(phrase: String): Unit
    fun PRONUNCIATION_OPENED(phrases: List<String>, source: Source): Unit
    fun PRONUNCIATION_RECORD_LISTENED(phrase: String): Unit
    fun PRONUNCIATION_SCORE_CLOSE(episodeName: String): Unit
    fun PRONUNCIATION_SCORE_LISTEN_SAMPLE(sampleKind: String): Unit
    fun PRONUNCIATION_SCORE_SKIP(episodeName: String): Unit
    fun PRONUNCIATION_SCORE_VIEW(courseName: String, episodeName: String, quality: Int): Unit
    fun PRONUNCIATION_SCORE_VIEW_ADVANCED_METRICS(courseName: String, episodeName: String, intonation: Int, fluency: Int): Unit
    fun PRONUNCIATION_TRANSLATION_VIEWED(phrase: String): Unit
    fun RECENT_VIEW(): Unit
    fun REVIEW_AUDIO_WAS_PROCESSED(episodeName: String, courseName: String, processingDuration: Float): Unit
    fun REVIEW_FINISHED(episodeName: String, courseName: String, episodeMode: EpisodeMode, source: Source): Unit
    fun REVIEW_STARTED(episodeName: String, courseName: String, episodeMode: EpisodeMode, source: Source): Unit
    fun SETTINGS_CHANGED_ICON(iconId: Int): Unit
    fun SETTINGS_LEVEL_SELECTED(level: String): Unit
    fun SETTINGS_PRESS_FIELD(fieldName: SettingFieldName): Unit
    fun SETTINGS_VIEW(): Unit
    fun SPEAK_AI_CHATS_TOPIC_VIEW(id: Int): Unit
    fun SPEAK_AI_CHATS_VIEW(): Unit
    fun SPEAK_EXPERIENCES_COURSE_DETAILS(id: Int): Unit
    fun SPEAK_EXPERIENCES_EPISODE_LIST(id: Int): Unit
    fun SPEAK_EXPERIENCES_VIEW(): Unit
    fun SPEAK_PRONUNCIATION_FILTER_RESET(): Unit
    fun SPEAK_PRONUNCIATION_LEVEL_FILTER_APPLY(level: String): Unit
    fun SPEAK_PRONUNCIATION_LEVEL_FILTER_VIEW(): Unit
    fun SPEAK_PRONUNCIATION_TOPIC_FILTER_APPLY(topic: Int): Unit
    fun SPEAK_PRONUNCIATION_TOPIC_FILTER_VIEW(): Unit
    fun SPEAK_PRONUNCIATION_VIEW(): Unit
    fun SPEAK_READING_CHATS_DIFFICULTY_APPLY(level: String): Unit
    fun SPEAK_READING_CHATS_DIFFICULTY_VIEW(): Unit
    fun SPEAK_READING_CHATS_PARTNER_TAP(id: Int): Unit
    fun SPEAK_READING_CHATS_VIEW(): Unit
    fun SPEAK_SEARCH_OPEN_SEARCH(): Unit
    fun SPEAK_SEARCH_PRESS_SEARCH(searchText: String, type: SpeakSearchType): Unit
    fun SPEAK_SEARCH_PRESS_SUGGESTION(searchText: String): Unit
    fun SPEAK_SEARCH_RETURN_RESULT(topic: String, type: SpeakSearchType): Unit
    fun SPEAK_SEARCH_START_PRACTICE(type: SpeakSearchType): Unit
    fun SPEAK_VIEW(): Unit
    fun TIPS_SEGMENT_FINISHED(tipName: String, episodeName: String, segmentIndex: Int, quality: Int, segmentText: String, recognizedText: String): Unit
    fun VOCABULARY_TEST_COMPLETE(): Unit
    fun VOCABULARY_TEST_SKIP(): Unit
    fun VOCABULARY_TEST_START(): Unit
    fun VOCABULARY_TEST_VIEW_RESULT(): Unit
    fun WATCH_PACK_OPENED(packName: String): Unit
    fun WATCH_TAB_OPENED(): Unit
    fun WIDGET_ADD(source: Source): Unit
    fun WIDGET_APP_OPENED(source: WidgetAppOpenedSource): Unit
    fun WIDGET_SKIP(source: Source): Unit
    fun WIDGET_WORD_SKIP(): Unit
    fun WORDS_CHANGE_DAILY(difficulty: String, wordsCount: Int): Unit
    fun WORDS_COLLECTIONS_ADD_WORD(kind: AddWordsCollectionKind): Unit
    fun WORDS_COLLECTIONS_CLOSE_COLLECTION_EDITING(): Unit
    fun WORDS_COLLECTIONS_SAVE_COLLECTION(): Unit
    fun WORDS_COLLECTIONS_VIEW_COLLECTION_EDITING(isEditing: Boolean): Unit
    fun WORDS_COLLECTIONS_VIEW_COLLECTION_LIST(source: WordsCollectionsSourceKind, isAdding: Boolean): Unit
    fun WORDS_COLLECTIONS_VIEW_USER_COLLECTION(source: Source): Unit
    fun WORDS_START_DAILY_PRACTICE(difficulty: String, wordsCount: Int, source: Source, type: String): Unit
    fun WORDS_VIEW(): Unit
    fun WORDS_VIEW_DAILY_PRACTICE_RESULT(difficulty: String, wordsCount: Int, source: Source, type: String): Unit
    fun WORDS_VIEW_IN_PROGRESS_LIST(): Unit
    fun WORDS_VIEW_LEARNED(): Unit
    fun WORDS_VIEW_PACK(packName: String): Unit
    fun setInactiveEvents(inactiveEvents: List<String>): Unit
    fun setMixpanelEnabled(enabled: Boolean): Unit
}
