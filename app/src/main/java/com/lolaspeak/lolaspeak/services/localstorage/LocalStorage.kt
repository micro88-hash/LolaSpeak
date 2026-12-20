package com.lolaspeak.lolaspeak.services.localstorage

import android.content.Context
import com.lolaspeak.lolaspeak.modules.chatpractice.model.ChatMessagePlaybackSpeed
import com.lolaspeak.lolaspeak.modules.chatpractice.model.ChatVoiceType
import com.lolaspeak.lolaspeak.modules.practice.model.PracticeMode
import com.lolaspeak.lolaspeak.modules.readingchats.model.ChatDifficulty
import com.lolaspeak.lolaspeak.modules.sortkindselector.model.SortKind
import com.lolaspeak.lolaspeak.services.localstorage.model.DailyNotificationTime

class LocalStorage private constructor(context: Context) : LocalStorageInput {

    private val sharedPref = context.getSharedPreferences(context.packageName, Context.MODE_PRIVATE)

    companion object {
        fun createInstance(context: Context): LocalStorageInput = LocalStorage(context)
    }

    override var lastLaunchTimeMillis: Long
        get() = sharedPref.getLong("com.lolaspeak.lolaspeak.LAST_LAUNCH_TIME_MILLIS_FLAG", 0L)
        set(value) { sharedPref.edit().putLong("com.lolaspeak.lolaspeak.LAST_LAUNCH_TIME_MILLIS_FLAG", value).apply() }
    override var emailLinkAuthorization: String
        get() = sharedPref.getString("com.lolaspeak.lolaspeak.email-link", "").orEmpty()
        set(value) { sharedPref.edit().putString("com.lolaspeak.lolaspeak.email-link", value).apply() }
    override var currentLanguage: String
        get() = sharedPref.getString("com.lolaspeak.lolaspeak.CURRENT_LANGUAGE_FLAG", "").orEmpty()
        set(value) { sharedPref.edit().putString("com.lolaspeak.lolaspeak.CURRENT_LANGUAGE_FLAG", value).apply() }
    override var currentLanguageName: String
        get() = sharedPref.getString("com.lolaspeak.lolaspeak.CURRENT_LANGUAGE_NAME_FLAG", "").orEmpty()
        set(value) { sharedPref.edit().putString("com.lolaspeak.lolaspeak.CURRENT_LANGUAGE_NAME_FLAG", value).apply() }
    override var secondLanguage: String
        get() = sharedPref.getString("com.lolaspeak.lolaspeak.SECOND_LANGUAGE_FLAG", "").orEmpty()
        set(value) { sharedPref.edit().putString("com.lolaspeak.lolaspeak.SECOND_LANGUAGE_FLAG", value).apply() }
    override var secondLanguageName: String
        get() = sharedPref.getString("com.lolaspeak.lolaspeak.SECOND_LANGUAGE_NAME_FLAG", "").orEmpty()
        set(value) { sharedPref.edit().putString("com.lolaspeak.lolaspeak.SECOND_LANGUAGE_NAME_FLAG", value).apply() }
    override var onboardingVideoCompleted: Boolean
        get() = sharedPref.getBoolean("com.lolaspeak.lolaspeak.ONBOARDING_VIDEO_COMPLETED_FLAG", false)
        set(value) { sharedPref.edit().putBoolean("com.lolaspeak.lolaspeak.ONBOARDING_VIDEO_COMPLETED_FLAG", value).apply() }
    override var lastActivityDayMillis: Long
        get() = sharedPref.getLong("com.lolaspeak.lolaspeak.LAST_ACTIVITY_DAY_MILLIS_FLAG", 0L)
        set(value) { sharedPref.edit().putLong("com.lolaspeak.lolaspeak.LAST_ACTIVITY_DAY_MILLIS_FLAG", value).apply() }
    override var notificationIsEnabled: Boolean
        get() = sharedPref.getBoolean("com.lolaspeak.lolaspeak.NOTIFICATION_IS_ENABLED_FLAG", false)
        set(value) { sharedPref.edit().putBoolean("com.lolaspeak.lolaspeak.NOTIFICATION_IS_ENABLED_FLAG", value).apply() }
    override var userSessionDuration: Int
        get() = sharedPref.getInt("com.lolaspeak.lolaspeak.USER_SESSION_DURATION", 0)
        set(value) { sharedPref.edit().putInt("com.lolaspeak.lolaspeak.USER_SESSION_DURATION", value).apply() }
    override var userSessionStartTime: Long
        get() = sharedPref.getLong("com.lolaspeak.lolaspeak.USER_SESSION_START_TIME", 0L)
        set(value) { sharedPref.edit().putLong("com.lolaspeak.lolaspeak.USER_SESSION_START_TIME", value).apply() }
    override var shufflePracticeMode: Boolean
        get() = sharedPref.getBoolean("com.lolaspeak.lolaspeak.SHUFFLE_PRACTICE_MODE", true)
        set(value) { sharedPref.edit().putBoolean("com.lolaspeak.lolaspeak.SHUFFLE_PRACTICE_MODE", value).apply() }
    override var isBeginnerModel: Boolean
        get() = sharedPref.getBoolean("com.lolaspeak.lolaspeak.IS_BEGINNER_MODEL", true)
        set(value) { sharedPref.edit().putBoolean("com.lolaspeak.lolaspeak.IS_BEGINNER_MODEL", value).apply() }
    override var tokenForUserIdChanging: String
        get() = sharedPref.getString("com.lolaspeak.lolaspeak.TOKEN_FOR_USER_ID_CHANGING", "").orEmpty()
        set(value) { sharedPref.edit().putString("com.lolaspeak.lolaspeak.TOKEN_FOR_USER_ID_CHANGING", value).apply() }
    override var currentIconId: Int
        get() = sharedPref.getInt("com.lolaspeak.lolaspeak.CURRENT_ICON_ID", -1)
        set(value) { sharedPref.edit().putInt("com.lolaspeak.lolaspeak.CURRENT_ICON_ID", value).apply() }
    override var challengeNotificationsScreenShown: Boolean
        get() = sharedPref.getBoolean("com.lolaspeak.lolaspeak.CHALLENGE_NOTIFICATIONS_SCREEN_SHOWN", false)
        set(value) { sharedPref.edit().putBoolean("com.lolaspeak.lolaspeak.CHALLENGE_NOTIFICATIONS_SCREEN_SHOWN", value).apply() }
    override var dailyWordsWidgetWordId: Int
        get() = sharedPref.getInt("com.lolaspeak.lolaspeak.DAILY_WORDS_WIDGET_WORD_ID", 0)
        set(value) { sharedPref.edit().putInt("com.lolaspeak.lolaspeak.DAILY_WORDS_WIDGET_WORD_ID", value).apply() }
    override var dailyWordsWidgetWordText: String
        get() = sharedPref.getString("com.lolaspeak.lolaspeak.DAILY_WORDS_WIDGET_WORD_TEXT", "").orEmpty()
        set(value) { sharedPref.edit().putString("com.lolaspeak.lolaspeak.DAILY_WORDS_WIDGET_WORD_TEXT", value).apply() }
    override var dailyWordsWidgetWordTranslation: String
        get() = sharedPref.getString("com.lolaspeak.lolaspeak.DAILY_WORDS_WIDGET_WORD_TRANSLATION", "").orEmpty()
        set(value) { sharedPref.edit().putString("com.lolaspeak.lolaspeak.DAILY_WORDS_WIDGET_WORD_TRANSLATION", value).apply() }
    override var dailyWordsWidgetWordDescription: String
        get() = sharedPref.getString("com.lolaspeak.lolaspeak.DAILY_WORDS_WIDGET_WORD_DESCRIPTION", "").orEmpty()
        set(value) { sharedPref.edit().putString("com.lolaspeak.lolaspeak.DAILY_WORDS_WIDGET_WORD_DESCRIPTION", value).apply() }
    override var dailyWordsWidgetStreaksCount: Int
        get() = sharedPref.getInt("com.lolaspeak.lolaspeak.DAILY_WORDS_WIDGET_STREAKS_COUNT", 0)
        set(value) { sharedPref.edit().putInt("com.lolaspeak.lolaspeak.DAILY_WORDS_WIDGET_STREAKS_COUNT", value).apply() }
    override var dailyWordsWidgetTodayStreakActivated: Boolean
        get() = sharedPref.getBoolean("com.lolaspeak.lolaspeak.DAILY_WORDS_WIDGET_TODAY_STREAK_ACTIVATED", false)
        set(value) { sharedPref.edit().putBoolean("com.lolaspeak.lolaspeak.DAILY_WORDS_WIDGET_TODAY_STREAK_ACTIVATED", value).apply() }
    override var introCompleted: Boolean
        get() = sharedPref.getBoolean("com.lolaspeak.lolaspeak.INTRO_COMPLETED", false)
        set(value) { sharedPref.edit().putBoolean("com.lolaspeak.lolaspeak.INTRO_COMPLETED", value).apply() }
    override var reviewAccountEmail: String
        get() = sharedPref.getString("com.lolaspeak.lolaspeak.REVIEW_ACCOUNT_EMAIL", "").orEmpty()
        set(value) { sharedPref.edit().putString("com.lolaspeak.lolaspeak.REVIEW_ACCOUNT_EMAIL", value).apply() }
    override var dailyNotificationTime: DailyNotificationTime
        get() = DailyNotificationTime(
            sharedPref.getInt("com.lolaspeak.lolaspeak.daily-notification.hours", 19),
            sharedPref.getInt("com.lolaspeak.lolaspeak.daily-notification.minutes", 0),
        )
        set(value) {
            sharedPref.edit()
                .putInt("com.lolaspeak.lolaspeak.daily-notification.hours", value.hours)
                .putInt("com.lolaspeak.lolaspeak.daily-notification.minutes", value.minutes)
                .apply()
        }
    override var currentPracticeMode: PracticeMode
        get() = PracticeMode.valueOf(
            sharedPref.getString("com.lolaspeak.lolaspeak.CURRENT_PRACTICE_MODE", PracticeMode.READ_SPEAK.toString()).orEmpty(),
        )
        set(value) {
            sharedPref.edit().putString("com.lolaspeak.lolaspeak.CURRENT_PRACTICE_MODE", value.toString()).apply()
        }
    override var chatMessagePlaybackSpeed: ChatMessagePlaybackSpeed
        get() = ChatMessagePlaybackSpeed.valueOf(
            sharedPref.getString("com.lolaspeak.lolaspeak.CHAT_VIDEO_PLAYBACK_SPEED", ChatMessagePlaybackSpeed.NORMAL.toString()).orEmpty(),
        )
        set(value) {
            sharedPref.edit().putString("com.lolaspeak.lolaspeak.CHAT_VIDEO_PLAYBACK_SPEED", value.toString()).apply()
        }
    override var selectedChatDifficulty: ChatDifficulty
        get() = try {
            ChatDifficulty.valueOf(
                sharedPref.getString("com.lolaspeak.lolaspeak.SELECTED_CHAT_DIFFICULTY", ChatDifficulty.BEGINNER.toString()).orEmpty(),
            )
        } catch (_: Exception) {
            ChatDifficulty.BEGINNER
        }
        set(value) {
            sharedPref.edit().putString("com.lolaspeak.lolaspeak.SELECTED_CHAT_DIFFICULTY", value.toString()).apply()
        }
    override var currentWordsSortKind: SortKind
        get() = try {
            SortKind.valueOf(
                sharedPref.getString("com.lolaspeak.lolaspeak.CURRENT_WORDS_SORT_KIND", SortKind.CREATED_DESC.toString()).orEmpty(),
            )
        } catch (_: Exception) {
            SortKind.CREATED_DESC
        }
        set(value) {
            sharedPref.edit().putString("com.lolaspeak.lolaspeak.CURRENT_WORDS_SORT_KIND", value.toString()).apply()
        }
    override fun getSecondLanguageWordsShown(str: String): Boolean =
        sharedPref.getBoolean("com.lolaspeak.lolaspeak.SECOND_LANGUAGE_WORDS_SHOWN_FLAG$str", false)

    override fun setSecondLanguageWordsShown(str: String, z: Boolean) {
        sharedPref.edit().putBoolean("com.lolaspeak.lolaspeak.SECOND_LANGUAGE_WORDS_SHOWN_FLAG$str", z).apply()
    }
    override fun getSecondLanguageGuidedSpeakingShown(str: String): Boolean =
        sharedPref.getBoolean("com.lolaspeak.lolaspeak.SECOND_LANGUAGE_GUIDED_SPEAKING_SHOWN_FLAG$str", false)

    override fun setSecondLanguageGuidedSpeakingShown(str: String, z: Boolean) {
        sharedPref.edit().putBoolean("com.lolaspeak.lolaspeak.SECOND_LANGUAGE_GUIDED_SPEAKING_SHOWN_FLAG$str", z).apply()
    }
    override fun getSecondLanguageStudyBuddyShown(str: String): Boolean =
        sharedPref.getBoolean("com.lolaspeak.lolaspeak.SECOND_LANGUAGE_STUDY_BUDDY_SHOWN_FLAG$str", false)

    override fun setSecondLanguageStudyBuddyShown(str: String, z: Boolean) {
        sharedPref.edit().putBoolean("com.lolaspeak.lolaspeak.SECOND_LANGUAGE_STUDY_BUDDY_SHOWN_FLAG$str", z).apply()
    }
    override fun getSecondLanguageGrammarShown(str: String): Boolean =
        sharedPref.getBoolean("com.lolaspeak.lolaspeak.SECOND_LANGUAGE_GRAMMAR_SHOWN_FLAG$str", false)

    override fun setSecondLanguageGrammarShown(str: String, z: Boolean) {
        sharedPref.edit().putBoolean("com.lolaspeak.lolaspeak.SECOND_LANGUAGE_GRAMMAR_SHOWN_FLAG$str", z).apply()
    }
    override fun getGiftNotificationShown(str: String): Boolean =
        sharedPref.getBoolean("com.lolaspeak.lolaspeak.GIFT_NOTIFICATION_SHOWN$str", false)

    override fun setGiftNotificationShown(str: String, z: Boolean) {
        sharedPref.edit().putBoolean("com.lolaspeak.lolaspeak.GIFT_NOTIFICATION_SHOWN$str", z).apply()
    }
    override fun getOscarUnlockedShown(str: String): Boolean =
        sharedPref.getBoolean("com.lolaspeak.lolaspeak.OSCAR_UNLOCKED_SHOWN$str", false)

    override fun setOscarUnlockedShown(str: String, z: Boolean) {
        sharedPref.edit().putBoolean("com.lolaspeak.lolaspeak.OSCAR_UNLOCKED_SHOWN$str", z).apply()
    }
    override fun getOscarProgressShown(str: String): Boolean =
        sharedPref.getBoolean("com.lolaspeak.lolaspeak.OSCAR_PROGRESS_SHOWN$str", false)

    override fun setOscarProgressShown(str: String, z: Boolean) {
        sharedPref.edit().putBoolean("com.lolaspeak.lolaspeak.OSCAR_PROGRESS_SHOWN$str", z).apply()
    }
    override fun getOneOffUserFeedbackShown(str: String): Boolean =
        sharedPref.getBoolean("com.lolaspeak.lolaspeak.ONE_OFF_USER_FEEDBACK_SHOWN$str", false)

    override fun setOneOffUserFeedbackShown(str: String, z: Boolean) {
        sharedPref.edit().putBoolean("com.lolaspeak.lolaspeak.ONE_OFF_USER_FEEDBACK_SHOWN$str", z).apply()
    }
    override fun getFirstWordsFeedbackShown(str: String): Boolean =
        sharedPref.getBoolean("com.lolaspeak.lolaspeak.FIRST_WORDS_FEEDBACK_SHOWN$str", false)

    override fun setFirstWordsFeedbackShown(str: String, z: Boolean) {
        sharedPref.edit().putBoolean("com.lolaspeak.lolaspeak.FIRST_WORDS_FEEDBACK_SHOWN$str", z).apply()
    }
    override fun getFreeSpeakingFeedbackShown(str: String): Boolean =
        sharedPref.getBoolean("com.lolaspeak.lolaspeak.FREE_SPEAKING_FEEDBACK_SHOWN$str", false)

    override fun setFreeSpeakingFeedbackShown(str: String, z: Boolean) {
        sharedPref.edit().putBoolean("com.lolaspeak.lolaspeak.FREE_SPEAKING_FEEDBACK_SHOWN$str", z).apply()
    }
    override fun getPronunciationDifficultyWizardShown(str: String): Boolean =
        sharedPref.getBoolean("com.lolaspeak.lolaspeak.PRONUNCIATION_DIFFICULTY_WIZARD_SHOWN$str", false)

    override fun setPronunciationDifficultyWizardShown(str: String, z: Boolean) {
        sharedPref.edit().putBoolean("com.lolaspeak.lolaspeak.PRONUNCIATION_DIFFICULTY_WIZARD_SHOWN$str", z).apply()
    }
    override fun getChatsShowAudioOnly(str: String): Boolean =
        sharedPref.getBoolean("com.lolaspeak.lolaspeak.CHATS_SHOW_AUDIO_ONLY$str", false)

    override fun setChatsShowAudioOnly(str: String, z: Boolean) {
        sharedPref.edit().putBoolean("com.lolaspeak.lolaspeak.CHATS_SHOW_AUDIO_ONLY$str", z).apply()
    }
    override fun getPhrasesTapAndSpeakTooltipShown(str: String): Boolean =
        sharedPref.getBoolean("com.lolaspeak.lolaspeak.PHRASES_TAP_AND_SPEAK_TOOLTIP_SHOWN$str", false)

    override fun setPhrasesTapAndSpeakTooltipShown(str: String, z: Boolean) {
        sharedPref.edit().putBoolean("com.lolaspeak.lolaspeak.PHRASES_TAP_AND_SPEAK_TOOLTIP_SHOWN$str", z).apply()
    }
    override fun getPhrasesSecondPhraseTooltipsShown(str: String): Boolean =
        sharedPref.getBoolean("com.lolaspeak.lolaspeak.PHRASES_SECOND_PHRASE_TOOLTIPS_SHOWN$str", false)

    override fun setPhrasesSecondPhraseTooltipsShown(str: String, z: Boolean) {
        sharedPref.edit().putBoolean("com.lolaspeak.lolaspeak.PHRASES_SECOND_PHRASE_TOOLTIPS_SHOWN$str", z).apply()
    }
    override fun getPhrasesFirstResultTooltipsShown(str: String): Boolean =
        sharedPref.getBoolean("com.lolaspeak.lolaspeak.PHRASES_FIRST_RESULT_TOOLTIPS_SHOWN$str", false)

    override fun setPhrasesFirstResultTooltipsShown(str: String, z: Boolean) {
        sharedPref.edit().putBoolean("com.lolaspeak.lolaspeak.PHRASES_FIRST_RESULT_TOOLTIPS_SHOWN$str", z).apply()
    }
    override fun getPhrasesReplayButtonTooltipShown(str: String): Boolean =
        sharedPref.getBoolean("com.lolaspeak.lolaspeak.PHRASES_REPLAY_BUTTON_TOOLTIP_SHOWN$str", false)

    override fun setPhrasesReplayButtonTooltipShown(str: String, z: Boolean) {
        sharedPref.edit().putBoolean("com.lolaspeak.lolaspeak.PHRASES_REPLAY_BUTTON_TOOLTIP_SHOWN$str", z).apply()
    }
    override fun getWordsStartButtonTooltipShown(str: String): Boolean =
        sharedPref.getBoolean("com.lolaspeak.lolaspeak.WORDS_START_BUTTON_TOOLTIP_SHOWN$str", false)

    override fun setWordsStartButtonTooltipShown(str: String, z: Boolean) {
        sharedPref.edit().putBoolean("com.lolaspeak.lolaspeak.WORDS_START_BUTTON_TOOLTIP_SHOWN$str", z).apply()
    }
    override fun getWordsInProgressTooltipsShown(str: String): Boolean =
        sharedPref.getBoolean("com.lolaspeak.lolaspeak.WORDS_IN_PROGRESS_TOOLTIPS_SHOWN$str", false)

    override fun setWordsInProgressTooltipsShown(str: String, z: Boolean) {
        sharedPref.edit().putBoolean("com.lolaspeak.lolaspeak.WORDS_IN_PROGRESS_TOOLTIPS_SHOWN$str", z).apply()
    }
    override fun getWordsLearnedTooltipsShown(str: String): Boolean =
        sharedPref.getBoolean("com.lolaspeak.lolaspeak.WORDS_LEARNED_TOOLTIPS_SHOWN$str", false)

    override fun setWordsLearnedTooltipsShown(str: String, z: Boolean) {
        sharedPref.edit().putBoolean("com.lolaspeak.lolaspeak.WORDS_LEARNED_TOOLTIPS_SHOWN$str", z).apply()
    }
    override fun getWordsToLearnTooltipsShown(str: String): Boolean =
        sharedPref.getBoolean("com.lolaspeak.lolaspeak.WORDS_TO_LEARN_TOOLTIPS_SHOWN$str", false)

    override fun setWordsToLearnTooltipsShown(str: String, z: Boolean) {
        sharedPref.edit().putBoolean("com.lolaspeak.lolaspeak.WORDS_TO_LEARN_TOOLTIPS_SHOWN$str", z).apply()
    }
    override fun getWordsListReviewButtonTooltipShown(str: String): Boolean =
        sharedPref.getBoolean("com.lolaspeak.lolaspeak.WORDS_LIST_REVIEW_BUTTON_TOOLTIP_SHOWN$str", false)

    override fun setWordsListReviewButtonTooltipShown(str: String, z: Boolean) {
        sharedPref.edit().putBoolean("com.lolaspeak.lolaspeak.WORDS_LIST_REVIEW_BUTTON_TOOLTIP_SHOWN$str", z).apply()
    }
    override fun getIsVocabularyTestStarted(str: String): Boolean =
        sharedPref.getBoolean("com.lolaspeak.lolaspeak.IS_VOCABULARY_TEST_STARTED$str", false)

    override fun setIsVocabularyTestStarted(str: String, z: Boolean) {
        sharedPref.edit().putBoolean("com.lolaspeak.lolaspeak.IS_VOCABULARY_TEST_STARTED$str", z).apply()
    }
    override fun getTipsSlowDownTooltipShown(str: String): Boolean =
        sharedPref.getBoolean("com.lolaspeak.lolaspeak.TIPS_SLOW_DOWN_TOOLTIP_SHOWN$str", false)

    override fun setTipsSlowDownTooltipShown(str: String, z: Boolean) {
        sharedPref.edit().putBoolean("com.lolaspeak.lolaspeak.TIPS_SLOW_DOWN_TOOLTIP_SHOWN$str", z).apply()
    }
    override fun getPracticeModeTooltipShown(str: String): Boolean =
        sharedPref.getBoolean("com.lolaspeak.lolaspeak.PRACTICE_MODE_TOOLTIP_SHOWN$str", false)

    override fun setPracticeModeTooltipShown(str: String, z: Boolean) {
        sharedPref.edit().putBoolean("com.lolaspeak.lolaspeak.PRACTICE_MODE_TOOLTIP_SHOWN$str", z).apply()
    }
    override fun getOnboardingMicTooltipShown(str: String): Boolean =
        sharedPref.getBoolean("com.lolaspeak.lolaspeak.ONBOARDING_MIC_TOOLTIP_SHOWN$str", false)

    override fun setOnboardingMicTooltipShown(str: String, z: Boolean) {
        sharedPref.edit().putBoolean("com.lolaspeak.lolaspeak.ONBOARDING_MIC_TOOLTIP_SHOWN$str", z).apply()
    }
    override fun getFreeSpeakingTooltipsShown(str: String): Boolean =
        sharedPref.getBoolean("com.lolaspeak.lolaspeak.FREE_SPEAKING_TOOLTIPS_SHOWN$str", false)

    override fun setFreeSpeakingTooltipsShown(str: String, z: Boolean) {
        sharedPref.edit().putBoolean("com.lolaspeak.lolaspeak.FREE_SPEAKING_TOOLTIPS_SHOWN$str", z).apply()
    }
    override fun getChatDifficultyTooltipShown(str: String): Boolean =
        sharedPref.getBoolean("com.lolaspeak.lolaspeak.CHAT_DIFFICULTY_TOOLTIP_SHOWN$str", false)

    override fun setChatDifficultyTooltipShown(str: String, z: Boolean) {
        sharedPref.edit().putBoolean("com.lolaspeak.lolaspeak.CHAT_DIFFICULTY_TOOLTIP_SHOWN$str", z).apply()
    }
    override fun getStudyBuddyFeedbackShown(str: String): Boolean =
        sharedPref.getBoolean("com.lolaspeak.lolaspeak.STUDY_BUDDY_FEEDBACK_SHOWN$str", false)

    override fun setStudyBuddyFeedbackShown(str: String, z: Boolean) {
        sharedPref.edit().putBoolean("com.lolaspeak.lolaspeak.STUDY_BUDDY_FEEDBACK_SHOWN$str", z).apply()
    }
    override fun getGrammarFeedbackShown(str: String): Boolean =
        sharedPref.getBoolean("com.lolaspeak.lolaspeak.GRAMMAR_FEEDBACK_SHOWN$str", false)

    override fun setGrammarFeedbackShown(str: String, z: Boolean) {
        sharedPref.edit().putBoolean("com.lolaspeak.lolaspeak.GRAMMAR_FEEDBACK_SHOWN$str", z).apply()
    }
    override fun getGrammarFirstLoadTooltipShown(str: String): Boolean =
        sharedPref.getBoolean("com.lolaspeak.lolaspeak.GRAMMAR_FIRST_LOAD_TOOLTIP_SHOWN$str", false)

    override fun setGrammarFirstLoadTooltipShown(str: String, z: Boolean) {
        sharedPref.edit().putBoolean("com.lolaspeak.lolaspeak.GRAMMAR_FIRST_LOAD_TOOLTIP_SHOWN$str", z).apply()
    }
    override fun getWebOrFamilyCongratulationShown(str: String): Boolean =
        sharedPref.getBoolean("com.lolaspeak.lolaspeak.WEB_OR_FAMILY_CONGRATULATION_SHOWN$str", false)

    override fun setWebOrFamilyCongratulationShown(str: String, z: Boolean) {
        sharedPref.edit().putBoolean("com.lolaspeak.lolaspeak.WEB_OR_FAMILY_CONGRATULATION_SHOWN$str", z).apply()
    }
    override fun getSpeakGenerateCustomPracticeTooltipShown(str: String): Boolean =
        sharedPref.getBoolean("com.lolaspeak.lolaspeak.SPEAK_GENERATE_CUSTOM_PRACTICE_TOOLTIP_SHOWN$str", false)

    override fun setSpeakGenerateCustomPracticeTooltipShown(str: String, z: Boolean) {
        sharedPref.edit().putBoolean("com.lolaspeak.lolaspeak.SPEAK_GENERATE_CUSTOM_PRACTICE_TOOLTIP_SHOWN$str", z).apply()
    }
    override fun getSpeakSearchModalGeneratePracticeTooltipShown(str: String): Boolean =
        sharedPref.getBoolean("com.lolaspeak.lolaspeak.SPEAK_SEARCH_MODAL_GENERATE_PRACTICE_TOOLTIP_SHOWN$str", false)

    override fun setSpeakSearchModalGeneratePracticeTooltipShown(str: String, z: Boolean) {
        sharedPref.edit().putBoolean("com.lolaspeak.lolaspeak.SPEAK_SEARCH_MODAL_GENERATE_PRACTICE_TOOLTIP_SHOWN$str", z).apply()
    }
    override fun getSpeakSearchModalSelectPracticeTypeTooltipShown(str: String): Boolean =
        sharedPref.getBoolean("com.lolaspeak.lolaspeak.SPEAK_SEARCH_MODAL_SELECT_PRACTICE_TYPE_TOOLTIP_SHOWN$str", false)

    override fun setSpeakSearchModalSelectPracticeTypeTooltipShown(str: String, z: Boolean) {
        sharedPref.edit().putBoolean("com.lolaspeak.lolaspeak.SPEAK_SEARCH_MODAL_SELECT_PRACTICE_TYPE_TOOLTIP_SHOWN$str", z).apply()
    }
    override fun getTooFastWizardShowsCount(str: String): Int =
        sharedPref.getInt("com.lolaspeak.lolaspeak.TOO_FAST_WIZARD_SHOWS_COUNT$str", 0)

    override fun setTooFastWizardShowsCount(str: String, i: Int) {
        sharedPref.edit().putInt("com.lolaspeak.lolaspeak.TOO_FAST_WIZARD_SHOWS_COUNT$str", i).apply()
    }
    override fun getUnrecognizedPhrasesCount(str: String): Int =
        sharedPref.getInt("com.lolaspeak.lolaspeak.TOO_FAST_WIZARD_PHRASES_COUNT$str", 0)

    override fun setUnrecognizedPhrasesCount(str: String, i: Int) {
        sharedPref.edit().putInt("com.lolaspeak.lolaspeak.TOO_FAST_WIZARD_PHRASES_COUNT$str", i).apply()
    }
    override fun getWordsPracticeCount(str: String): Int =
        sharedPref.getInt("com.lolaspeak.lolaspeak.WORDS_PRACTICE_COUNT$str", 0)

    override fun setWordsPracticeCount(str: String, i: Int) {
        sharedPref.edit().putInt("com.lolaspeak.lolaspeak.WORDS_PRACTICE_COUNT$str", i).apply()
    }
    override fun setMoreAboutCourseShown(str: String, str2: String, z: Boolean) {
        sharedPref.edit().putBoolean("com.lolaspeak.lolaspeak.MORE_ABOUT_COURSE_SHOWN$str$str2", z).apply()
    }

    override fun getMoreAboutCourseShown(str: String, str2: String): Boolean =
        sharedPref.getBoolean("com.lolaspeak.lolaspeak.MORE_ABOUT_COURSE_SHOWN$str$str2", false)

    override fun setCourseUserFeedbackShown(str: String, str2: String, z: Boolean) {
        sharedPref.edit().putBoolean("com.lolaspeak.lolaspeak.COURSE_USER_FEEDBACK_SHOWN$str$str2", z).apply()
    }

    override fun getCourseUserFeedbackShown(str: String, str2: String): Boolean =
        sharedPref.getBoolean("com.lolaspeak.lolaspeak.COURSE_USER_FEEDBACK_SHOWN$str$str2", false)

    override fun setFreeSpeakingVoiceName(i: Int, str: String) {
        sharedPref.edit().putString("com.lolaspeak.lolaspeak.FREE_SPEAKING_VOICE_NAME$i", str).apply()
    }

    override fun getFreeSpeakingVoiceName(i: Int): String =
        sharedPref.getString("com.lolaspeak.lolaspeak.FREE_SPEAKING_VOICE_NAME$i", ChatVoiceType.DEFAULT_VOICE_NAME).orEmpty()

    override fun setDailyWordsWidgetModalShown(str: String, i: Int, z: Boolean) {
        sharedPref.edit().putBoolean("com.lolaspeak.lolaspeak.DAILY_WORDS_WIDGET_MODAL_SHOWN$str$i", z).apply()
    }

    override fun getDailyWordsWidgetModalShown(str: String, i: Int): Boolean =
        sharedPref.getBoolean("com.lolaspeak.lolaspeak.DAILY_WORDS_WIDGET_MODAL_SHOWN$str$i", false)

    override fun setGiftPromoViewed(str: String, i: Int, z: Boolean) {
        sharedPref.edit().putBoolean("com.lolaspeak.lolaspeak.GIFT_PROMO_VIEWED$str$i", z).apply()
    }

    override fun getGiftPromoViewed(str: String, i: Int): Boolean =
        sharedPref.getBoolean("com.lolaspeak.lolaspeak.GIFT_PROMO_VIEWED$str$i", false)

    override fun setReviewed() {
        sharedPref.edit().putBoolean("com.lolaspeak.lolaspeak.reviewd", true).apply()
    }

    override fun reviewIsNeeded(): Boolean {
        if (reviewed) return false
        val count = reviewRequestedCount()
        incrementRequestsCount(count)
        return ((count - 1) % 10 == 0 && count != 1) || count == 2
    }

    override fun setSubtitlesEnabled(z: Boolean) {
        sharedPref.edit().putBoolean("com.lolaspeak.lolaspeak.subtitles-enabled", z).apply()
    }

    override fun subtitlesEnabled(): Boolean =
        sharedPref.getBoolean("com.lolaspeak.lolaspeak.subtitles-enabled", true)

    override fun setTranslationsEnabled(z: Boolean) {
        sharedPref.edit().putBoolean("com.lolaspeak.lolaspeak.translations-enabled", z).apply()
    }

    override fun translationsEnabled(): Boolean =
        sharedPref.getBoolean("com.lolaspeak.lolaspeak.translations-enabled", true)

    private val reviewed: Boolean
        get() = sharedPref.getBoolean("com.lolaspeak.lolaspeak.reviewd", false)

    private fun reviewRequestedCount(): Int =
        sharedPref.getInt("com.lolaspeak.lolaspeak.request-count", 0)

    private fun incrementRequestsCount(count: Int) {
        sharedPref.edit().putInt("com.lolaspeak.lolaspeak.request-count", count + 1).apply()
    }
}
