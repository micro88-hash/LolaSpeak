package com.lolaspeak.lolaspeak.services.localstorage

import com.lolaspeak.lolaspeak.modules.chatpractice.model.ChatMessagePlaybackSpeed
import com.lolaspeak.lolaspeak.modules.practice.model.PracticeMode
import com.lolaspeak.lolaspeak.modules.readingchats.model.ChatDifficulty
import com.lolaspeak.lolaspeak.modules.sortkindselector.model.SortKind
import com.lolaspeak.lolaspeak.services.localstorage.model.DailyNotificationTime

interface LocalStorageInput {
    var lastLaunchTimeMillis: Long
    var emailLinkAuthorization: String
    var currentLanguage: String
    var currentLanguageName: String
    var secondLanguage: String
    var secondLanguageName: String
    var onboardingVideoCompleted: Boolean
    var dailyNotificationTime: DailyNotificationTime
    var lastActivityDayMillis: Long
    var notificationIsEnabled: Boolean
    var currentPracticeMode: PracticeMode
    var shufflePracticeMode: Boolean
    var isBeginnerModel: Boolean
    var tokenForUserIdChanging: String
    var currentIconId: Int
    var chatMessagePlaybackSpeed: ChatMessagePlaybackSpeed
    var selectedChatDifficulty: ChatDifficulty
    var challengeNotificationsScreenShown: Boolean
    var currentWordsSortKind: SortKind
    var dailyWordsWidgetWordId: Int
    var dailyWordsWidgetWordText: String
    var dailyWordsWidgetWordTranslation: String
    var dailyWordsWidgetWordDescription: String
    var dailyWordsWidgetStreaksCount: Int
    var dailyWordsWidgetTodayStreakActivated: Boolean
    var userSessionDuration: Int
    var userSessionStartTime: Long
    var reviewAccountEmail: String
    /** The user went through all intro screens (7 pages + "Test Your English (Quiz)"); until then they show at launch. */
    var introCompleted: Boolean

    fun getSecondLanguageWordsShown(str: String): Boolean
    fun setSecondLanguageWordsShown(str: String, z: Boolean)
    fun getSecondLanguageGuidedSpeakingShown(str: String): Boolean
    fun setSecondLanguageGuidedSpeakingShown(str: String, z: Boolean)
    fun getSecondLanguageStudyBuddyShown(str: String): Boolean
    fun setSecondLanguageStudyBuddyShown(str: String, z: Boolean)
    fun getSecondLanguageGrammarShown(str: String): Boolean
    fun setSecondLanguageGrammarShown(str: String, z: Boolean)
    fun setReviewed()
    fun reviewIsNeeded(): Boolean
    fun setSubtitlesEnabled(z: Boolean)
    fun subtitlesEnabled(): Boolean
    fun setTranslationsEnabled(z: Boolean)
    fun translationsEnabled(): Boolean
    fun setMoreAboutCourseShown(str: String, str2: String, z: Boolean)
    fun getMoreAboutCourseShown(str: String, str2: String): Boolean
    fun setGiftNotificationShown(str: String, z: Boolean)
    fun getGiftNotificationShown(str: String): Boolean
    fun setFreeSpeakingVoiceName(i: Int, str: String)
    fun getFreeSpeakingVoiceName(i: Int): String
    fun setOscarUnlockedShown(str: String, z: Boolean)
    fun getOscarUnlockedShown(str: String): Boolean
    fun setOscarProgressShown(str: String, z: Boolean)
    fun getOscarProgressShown(str: String): Boolean
    fun setTooFastWizardShowsCount(str: String, i: Int)
    fun getTooFastWizardShowsCount(str: String): Int
    fun setUnrecognizedPhrasesCount(str: String, i: Int)
    fun getUnrecognizedPhrasesCount(str: String): Int
    fun setOneOffUserFeedbackShown(str: String, z: Boolean)
    fun getOneOffUserFeedbackShown(str: String): Boolean
    fun setCourseUserFeedbackShown(str: String, str2: String, z: Boolean)
    fun getCourseUserFeedbackShown(str: String, str2: String): Boolean
    fun setFirstWordsFeedbackShown(str: String, z: Boolean)
    fun getFirstWordsFeedbackShown(str: String): Boolean
    fun setFreeSpeakingFeedbackShown(str: String, z: Boolean)
    fun getFreeSpeakingFeedbackShown(str: String): Boolean
    fun setPronunciationDifficultyWizardShown(str: String, z: Boolean)
    fun getPronunciationDifficultyWizardShown(str: String): Boolean
    fun setChatsShowAudioOnly(str: String, z: Boolean)
    fun getChatsShowAudioOnly(str: String): Boolean
    fun setDailyWordsWidgetModalShown(str: String, i: Int, z: Boolean)
    fun getDailyWordsWidgetModalShown(str: String, i: Int): Boolean
    fun setWordsPracticeCount(str: String, i: Int)
    fun getWordsPracticeCount(str: String): Int
    fun setPhrasesTapAndSpeakTooltipShown(str: String, z: Boolean)
    fun getPhrasesTapAndSpeakTooltipShown(str: String): Boolean
    fun setPhrasesSecondPhraseTooltipsShown(str: String, z: Boolean)
    fun getPhrasesSecondPhraseTooltipsShown(str: String): Boolean
    fun setPhrasesFirstResultTooltipsShown(str: String, z: Boolean)
    fun getPhrasesFirstResultTooltipsShown(str: String): Boolean
    fun setPhrasesReplayButtonTooltipShown(str: String, z: Boolean)
    fun getPhrasesReplayButtonTooltipShown(str: String): Boolean
    fun setWordsStartButtonTooltipShown(str: String, z: Boolean)
    fun getWordsStartButtonTooltipShown(str: String): Boolean
    fun setWordsInProgressTooltipsShown(str: String, z: Boolean)
    fun getWordsInProgressTooltipsShown(str: String): Boolean
    fun setWordsLearnedTooltipsShown(str: String, z: Boolean)
    fun getWordsLearnedTooltipsShown(str: String): Boolean
    fun setWordsToLearnTooltipsShown(str: String, z: Boolean)
    fun getWordsToLearnTooltipsShown(str: String): Boolean
    fun setWordsListReviewButtonTooltipShown(str: String, z: Boolean)
    fun getWordsListReviewButtonTooltipShown(str: String): Boolean
    fun getIsVocabularyTestStarted(str: String): Boolean
    fun setIsVocabularyTestStarted(str: String, z: Boolean)
    fun setTipsSlowDownTooltipShown(str: String, z: Boolean)
    fun getTipsSlowDownTooltipShown(str: String): Boolean
    fun setPracticeModeTooltipShown(str: String, z: Boolean)
    fun getPracticeModeTooltipShown(str: String): Boolean
    fun setOnboardingMicTooltipShown(str: String, z: Boolean)
    fun getOnboardingMicTooltipShown(str: String): Boolean
    fun setFreeSpeakingTooltipsShown(str: String, z: Boolean)
    fun getFreeSpeakingTooltipsShown(str: String): Boolean
    fun setChatDifficultyTooltipShown(str: String, z: Boolean)
    fun getChatDifficultyTooltipShown(str: String): Boolean
    fun setGiftPromoViewed(str: String, i: Int, z: Boolean)
    fun getGiftPromoViewed(str: String, i: Int): Boolean
    fun setStudyBuddyFeedbackShown(str: String, z: Boolean)
    fun getStudyBuddyFeedbackShown(str: String): Boolean
    fun setGrammarFeedbackShown(str: String, z: Boolean)
    fun getGrammarFeedbackShown(str: String): Boolean
    fun setGrammarFirstLoadTooltipShown(str: String, z: Boolean)
    fun getGrammarFirstLoadTooltipShown(str: String): Boolean
    fun setWebOrFamilyCongratulationShown(str: String, z: Boolean)
    fun getWebOrFamilyCongratulationShown(str: String): Boolean
    fun setSpeakGenerateCustomPracticeTooltipShown(str: String, z: Boolean)
    fun getSpeakGenerateCustomPracticeTooltipShown(str: String): Boolean
    fun setSpeakSearchModalGeneratePracticeTooltipShown(str: String, z: Boolean)
    fun getSpeakSearchModalGeneratePracticeTooltipShown(str: String): Boolean
    fun setSpeakSearchModalSelectPracticeTypeTooltipShown(str: String, z: Boolean)
    fun getSpeakSearchModalSelectPracticeTypeTooltipShown(str: String): Boolean
}
