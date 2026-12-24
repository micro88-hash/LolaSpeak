package com.lolaspeak.lolaspeak.networking

import com.lolaspeak.lolaspeak.utils.DbLog
import android.util.Log
import com.google.gson.GsonBuilder
import com.lolaspeak.lolaspeak.database.BackendDatabase
import com.lolaspeak.lolaspeak.database.entity.chatpractice.ChatPhraseContent
import com.lolaspeak.lolaspeak.database.entity.chatpractice.ChatPhraseInfo
import com.lolaspeak.lolaspeak.database.entity.episodeinfo.AlignedTextItemInfo
import com.lolaspeak.lolaspeak.database.entity.episodeinfo.EpisodeDataInfoInfo
import com.lolaspeak.lolaspeak.database.entity.episodeinfo.EpisodeInfoDataInfo
import com.lolaspeak.lolaspeak.database.entity.episodeinfo.EpisodeInfoProgressInfo
import com.lolaspeak.lolaspeak.database.entity.episodeinfo.PhrasePackEpisodeMap
import com.lolaspeak.lolaspeak.database.entity.episodeinfo.SegmentDataInfoInfo
import com.lolaspeak.lolaspeak.database.entity.episodeinfo.SegmentPronunciationDataInfo
import com.lolaspeak.lolaspeak.database.entity.episodes.Benefits
import com.lolaspeak.lolaspeak.database.entity.episodes.CourseDataInfo
import com.lolaspeak.lolaspeak.database.entity.episodes.Courses
import com.lolaspeak.lolaspeak.database.entity.episodes.EpisodeInfo
import com.lolaspeak.lolaspeak.database.entity.episodetips.TipAlignedTextItemInfo
import com.lolaspeak.lolaspeak.database.entity.episodetips.TipDataInfoInfo
import com.lolaspeak.lolaspeak.database.entity.episodetips.TipSegmentDataInfoInfo
import com.lolaspeak.lolaspeak.database.entity.episodetips.TipSegmentPronunciationDataInfo
import com.lolaspeak.lolaspeak.database.entity.episodetips.TipsDataInfo
import com.lolaspeak.lolaspeak.database.entity.grammar.GrammarProgram
import com.lolaspeak.lolaspeak.database.entity.grammar.GrammarProgramPractice
import com.lolaspeak.lolaspeak.database.entity.grammar.GrammarTheory
import com.lolaspeak.lolaspeak.database.entity.grammar.toEntity
import com.lolaspeak.lolaspeak.database.entity.grammar.GrammarRepository
import com.lolaspeak.lolaspeak.database.entity.grammar.GrammarTopic
import com.lolaspeak.lolaspeak.database.entity.grammar.GrammarTopicExerciseItem
import com.lolaspeak.lolaspeak.database.entity.grammar.GrammarTopicExerciseItemData
import com.lolaspeak.lolaspeak.database.entity.journey.JourneySectionInfoInfo
import com.lolaspeak.lolaspeak.database.entity.journey.JourneyUnitInfoInfo
import com.lolaspeak.lolaspeak.database.entity.journey.JourneyUnitItemInfo
import com.lolaspeak.lolaspeak.database.entity.journey_v4.JourneyNextSectionInfo
import com.lolaspeak.lolaspeak.database.entity.journey_v4.JourneyResponseInfo
import com.lolaspeak.lolaspeak.database.entity.journey_v4.JourneySectionsDataInfoAllowed
import com.lolaspeak.lolaspeak.database.entity.journey_v4.JourneySectionsItemInfoInfo
import com.lolaspeak.lolaspeak.database.entity.journey_v4.JourneySectionsItemInfoProgress
import com.lolaspeak.lolaspeak.database.entity.practice.SegmentProgressInfo
import com.lolaspeak.lolaspeak.database.entity.pronunciation.PronunciationPhraseInfo
import com.lolaspeak.lolaspeak.database.entity.pronunciation.TranscriptionElementInfo
import com.lolaspeak.lolaspeak.database.entity.pronunciation.toPronunciationProgressEntity
import com.lolaspeak.lolaspeak.database.entity.speak.FreeSpeakingCategoryInfo
import com.lolaspeak.lolaspeak.database.entity.speak.FreeSpeakingItemInfo
import com.lolaspeak.lolaspeak.database.entity.speak.FreeSpeakingItemMap
import com.lolaspeak.lolaspeak.database.entity.speak.FreeSpeakingProgramSectionInfo
import com.lolaspeak.lolaspeak.database.entity.speak.PhrasePackCategoryMap
import com.lolaspeak.lolaspeak.database.entity.speak.PhrasePackInfo
import com.lolaspeak.lolaspeak.database.entity.speak.PrivateFreeSpeakingTempAiTask
import com.lolaspeak.lolaspeak.database.entity.speak.ReadingChat
import com.lolaspeak.lolaspeak.database.entity.speak.ReadingChatPartnerInfo
import com.lolaspeak.lolaspeak.database.entity.speak.SpeakPhrasesPacksCategory
import com.lolaspeak.lolaspeak.database.entity.speak.SpeakRepository
import com.lolaspeak.lolaspeak.database.entity.speak.toEntity
import com.lolaspeak.lolaspeak.database.entity.words.WordsRepository
import com.lolaspeak.lolaspeak.database.entity.words.main.WordsAchievementInfo
import com.lolaspeak.lolaspeak.database.entity.words.main.WordsBuildInPackProgressInfo
import com.lolaspeak.lolaspeak.database.entity.words.main.WordsBuildInPackInfoInfo
import com.lolaspeak.lolaspeak.database.entity.words.main.WordsCategoryInfo
import com.lolaspeak.lolaspeak.database.entity.words.main.WordsDataResponseInfo
import com.lolaspeak.lolaspeak.database.entity.words.main.WordsFavoritesPackProgressInfo
import com.lolaspeak.lolaspeak.database.entity.words.main.WordsOffsetInfo
import com.lolaspeak.lolaspeak.database.entity.words.main.WordsUserPackProgressInfo
import com.lolaspeak.lolaspeak.database.entity.words.main.WordsUserPackInfoInfo
import com.lolaspeak.lolaspeak.database.entity.words.packs.SentenceItemData
import com.lolaspeak.lolaspeak.database.entity.words.packs.WordItemData
import com.lolaspeak.lolaspeak.database.entity.words.packs.WordsBuiltInPackItemInfo
import com.lolaspeak.lolaspeak.database.entity.words.packs.WordsBuiltInPackResponseInfo
import com.lolaspeak.lolaspeak.database.entity.words.packs.WordsCompletedPackResponseInfoInfo
import com.lolaspeak.lolaspeak.database.entity.words.packs.WordsInProgressPackResponseInfoInfo
import com.lolaspeak.lolaspeak.database.entity.words.packs.WordsPackItemMap
import com.lolaspeak.lolaspeak.database.entity.words.packs.WordsProgressPackItemInfo
import com.lolaspeak.lolaspeak.database.entity.words.practice.WordsPracticeDataResponseInfoInfo
import com.lolaspeak.lolaspeak.modules.firstlaunch.model.EnglishLevel
import com.lolaspeak.lolaspeak.modules.chatpractice.model.FreeSpeakingChatProgressRequestParams
import com.lolaspeak.lolaspeak.modules.chatpractice.model.RegularChatProgressRequestParams
import com.lolaspeak.lolaspeak.modules.readingchats.model.ChatDifficulty
import com.lolaspeak.lolaspeak.modules.sortkindselector.model.SortKind
import com.lolaspeak.lolaspeak.modules.words.model.WordsCollectionKind
import com.lolaspeak.lolaspeak.modules.wordspractice.model.WordsPracticeItemKind
import com.lolaspeak.lolaspeak.networking.model.achievements.AchievementsProgressData
import com.lolaspeak.lolaspeak.database.entity.achievements.AchievementsRepository
import com.lolaspeak.lolaspeak.database.entity.appstate.AppStateRepository
import com.lolaspeak.lolaspeak.database.entity.watch.WatchPackInfo
import com.lolaspeak.lolaspeak.database.entity.watch.WatchPackVideoMap
import com.lolaspeak.lolaspeak.database.entity.watch.WatchRecommendedVideoInfo
import com.lolaspeak.lolaspeak.database.entity.watch.WatchSegmentInfo
import com.lolaspeak.lolaspeak.database.entity.watch.WatchTipInfo
import com.lolaspeak.lolaspeak.database.entity.watch.WatchVideoInfo
import com.lolaspeak.lolaspeak.database.entity.watch.WatchYoutubeVideoInfo
import com.lolaspeak.lolaspeak.networking.model.watchpacks.WatchVideoPreview
import com.google.gson.Gson
import com.lolaspeak.lolaspeak.networking.model.activitytime.ActivityTimeResponseData
import com.lolaspeak.lolaspeak.networking.model.cancelsubscription.CancelSubscriptionFeedbackData
import com.lolaspeak.lolaspeak.networking.model.cancelsubscription.SubscriptionCancellationState
import com.lolaspeak.lolaspeak.networking.model.challenges.ChallengeDetailsResponse
import com.lolaspeak.lolaspeak.networking.model.challenges.ChallengeListResponse
import com.lolaspeak.lolaspeak.networking.model.chatpractice.ChatDetails
import com.lolaspeak.lolaspeak.networking.model.chatpractice.ChatPhrase
import com.lolaspeak.lolaspeak.networking.model.chatpractice.ChatPhraseProgressResponse
import com.lolaspeak.lolaspeak.networking.model.chatpractice.FreeSpeakingChatDetails
import com.lolaspeak.lolaspeak.networking.model.chatpractice.FreeSpeakingHintRequest
import com.lolaspeak.lolaspeak.networking.model.chatpractice.FreeSpeakingProgressResponse
import com.lolaspeak.lolaspeak.networking.model.chatpractice.FreeSpeakingTranslateRequest
import com.lolaspeak.lolaspeak.networking.model.common.OkResponse
import com.lolaspeak.lolaspeak.networking.model.common.StringResponse
import com.lolaspeak.lolaspeak.networking.model.episodeinfo.EpisodeInfoData
import com.lolaspeak.lolaspeak.networking.model.episodeinfo.FullEpisodeInfoData
import com.lolaspeak.lolaspeak.networking.model.episodes.CourseData
import com.lolaspeak.lolaspeak.networking.model.episodetips.TipsData
import com.lolaspeak.lolaspeak.networking.model.familyplan.FamilyPlanAccountRequest
import com.lolaspeak.lolaspeak.networking.model.familyplan.FamilyPlanDataResponse
import com.lolaspeak.lolaspeak.networking.model.faq.FaqResponse
import com.lolaspeak.lolaspeak.networking.model.favorites.AddWordToCollectionRequest
import com.lolaspeak.lolaspeak.networking.model.favorites.SentenceToWordsRequest
import com.lolaspeak.lolaspeak.networking.model.favorites.SentenceToWordsResponse
import com.lolaspeak.lolaspeak.networking.model.feedbacks.ChatFeedbackRequestData
import com.lolaspeak.lolaspeak.networking.model.feedbacks.CourseFeedbackRequestData
import com.lolaspeak.lolaspeak.networking.model.feedbacks.EpisodeFeedbackRequestData
import com.lolaspeak.lolaspeak.networking.model.feedbacks.JourneyItemFeedbackRequestData
import com.lolaspeak.lolaspeak.networking.model.feedbacks.NewJourneyItemFeedbackRequestData
import com.lolaspeak.lolaspeak.networking.model.feedbacks.UniversalFeedbackRequestData
import com.lolaspeak.lolaspeak.networking.model.feedbacks.UnspeakableItemFeedbackRequestData
import com.lolaspeak.lolaspeak.networking.model.firstlaunch.AgeRequest
import com.lolaspeak.lolaspeak.networking.model.firstlaunch.FirstLaunchResponse
import com.lolaspeak.lolaspeak.networking.model.firstlaunch.GrammarTestDataResponse
import com.lolaspeak.lolaspeak.networking.model.firstlaunch.HowDidYouFindAndAgeResponse
import com.lolaspeak.lolaspeak.networking.model.firstlaunch.HowDidYouFindRequest
import com.lolaspeak.lolaspeak.networking.model.firstlaunch.HowsRequest
import com.lolaspeak.lolaspeak.networking.model.firstlaunch.HowsResponse
import com.lolaspeak.lolaspeak.networking.model.firstlaunch.LexicalTestDataResponse
import com.lolaspeak.lolaspeak.networking.model.firstlaunch.NotificationRequest
import com.lolaspeak.lolaspeak.networking.model.firstlaunch.PracticeGoalRequest
import com.lolaspeak.lolaspeak.networking.model.firstlaunch.StruggleResponse
import com.lolaspeak.lolaspeak.networking.model.firstlaunch.StrugglesRequest
import com.lolaspeak.lolaspeak.networking.model.firstlaunch.TopicsRequest
import com.lolaspeak.lolaspeak.networking.model.firstlaunch.UsernameRequest
import com.lolaspeak.lolaspeak.networking.model.firstlaunch.UsersLevelRequest
import com.lolaspeak.lolaspeak.networking.model.firstlaunch.WhysRequest
import com.lolaspeak.lolaspeak.networking.model.firstlaunch.WhysResponse
import com.lolaspeak.lolaspeak.networking.model.gift.GiftCodeActivationResponse
import com.lolaspeak.lolaspeak.networking.model.gift.GiftCodeGenerationParams
import com.lolaspeak.lolaspeak.networking.model.gift.GiftCodeGenerationResponse
import com.lolaspeak.lolaspeak.networking.model.gift.GiftPromoListResponse
import com.lolaspeak.lolaspeak.networking.model.gift.GiftPurchaseListResponse
import com.lolaspeak.lolaspeak.networking.model.grammar.GrammarExerciseType
import com.lolaspeak.lolaspeak.networking.model.grammar.GrammarHistoryRequest
import com.lolaspeak.lolaspeak.networking.model.grammar.GrammarProgramResponse
import com.lolaspeak.lolaspeak.networking.model.grammar.GrammarSpeakingCompareRequest
import com.lolaspeak.lolaspeak.networking.model.grammar.GrammarSpeakingCompareResponse
import com.lolaspeak.lolaspeak.networking.model.grammar.GrammarSpeakingProgressRequest
import com.lolaspeak.lolaspeak.networking.model.grammar.GrammarSpeakingProgressResponse
import com.lolaspeak.lolaspeak.networking.model.grammar.GrammarSpeakingResponse
import com.lolaspeak.lolaspeak.networking.model.grammar.GrammarTheoryResponse
import com.lolaspeak.lolaspeak.networking.model.inbox.InboxResponseData
import com.lolaspeak.lolaspeak.networking.model.issues.IssueRequestData
import com.lolaspeak.lolaspeak.networking.model.journey.JourneyFlowVersionResponse
import com.lolaspeak.lolaspeak.networking.model.journey.JourneyItemProgressRequest
import com.lolaspeak.lolaspeak.networking.model.journey.JourneyResponse
import com.lolaspeak.lolaspeak.networking.model.journey.JourneyUpdates
import com.lolaspeak.lolaspeak.networking.model.journey.JourneyWordsProgressRequest
import com.lolaspeak.lolaspeak.networking.model.journey_v4.JourneyItemTypeData
import com.lolaspeak.lolaspeak.networking.model.journey_v4.JourneyItemTypesResponse
import com.lolaspeak.lolaspeak.networking.model.journey_v4.JourneyResponseV4
import com.lolaspeak.lolaspeak.networking.model.journey_v4.JourneySaveItemTypesRequest
import com.lolaspeak.lolaspeak.networking.model.journey_v4.JourneySectionsResponse
import com.lolaspeak.lolaspeak.networking.model.languages.LanguageRequest
import com.lolaspeak.lolaspeak.networking.model.languages.SecondLanguageRequest
import com.lolaspeak.lolaspeak.networking.model.languages.SelectedLanguagesResponse
import com.lolaspeak.lolaspeak.networking.model.languages.SupportedLanguagesResponse
import com.lolaspeak.lolaspeak.networking.model.leaderboard.LeaderboardAvatarRequest
import com.lolaspeak.lolaspeak.networking.model.leaderboard.LeaderboardAvatarResponse
import com.lolaspeak.lolaspeak.networking.model.leaderboard.LeaderboardMyXpResponse
import com.lolaspeak.lolaspeak.networking.model.leaderboard.LeaderboardResponse
import com.lolaspeak.lolaspeak.networking.model.leaderboard.LeaderboardResultResponse
import com.lolaspeak.lolaspeak.networking.model.leaderboard.LeaderboardUsernameRequest
import com.lolaspeak.lolaspeak.networking.model.leaderboard.LeaderboardUsernameResponse
import com.lolaspeak.lolaspeak.networking.model.main.HealthCheckResponse
import com.lolaspeak.lolaspeak.networking.model.notifications.FcmTokenData
import com.lolaspeak.lolaspeak.networking.model.notifications.NotificationInfo
import com.lolaspeak.lolaspeak.networking.model.practice.EpisodeData
import com.lolaspeak.lolaspeak.networking.model.practice.EpisodeProgressRequest
import com.lolaspeak.lolaspeak.networking.model.progress.CourseCompletedInfo
import com.lolaspeak.lolaspeak.networking.model.progress.EpisodesCompletedCountData
import com.lolaspeak.lolaspeak.networking.model.progress.ProgressData
import com.lolaspeak.lolaspeak.networking.model.pronunciation.PhrasesPackSource
import com.lolaspeak.lolaspeak.networking.model.pronunciation.PronunciationPhrasesData
import com.lolaspeak.lolaspeak.networking.model.pronunciation.PronunciationProgressRequestData
import com.lolaspeak.lolaspeak.networking.model.purchases.PersonalOffersData
import com.lolaspeak.lolaspeak.networking.model.purchases.SubscriptionInfoData
import com.lolaspeak.lolaspeak.networking.model.recent.RecentData
import com.lolaspeak.lolaspeak.networking.model.speak.CoursesResponse
import com.lolaspeak.lolaspeak.networking.model.speak.FreeSpeakingByTopicsResponse
import com.lolaspeak.lolaspeak.networking.model.speak.FreeSpeakingCategoryTopicsResponse
import com.lolaspeak.lolaspeak.networking.model.speak.FreeSpeakingProgramResponse
import com.lolaspeak.lolaspeak.networking.model.speak.PhrasePacksResponse
import com.lolaspeak.lolaspeak.networking.model.speak.ReadingChatsResponse
import com.lolaspeak.lolaspeak.networking.model.speak.SpeakResponse
import com.lolaspeak.lolaspeak.networking.model.speak.aicontent.AiContentGenerateRequest
import com.lolaspeak.lolaspeak.networking.model.speak.aicontent.AiContentGenerateResponse
import com.lolaspeak.lolaspeak.networking.model.speak.aicontent.AiContentSearchPromptsResponse
import com.lolaspeak.lolaspeak.networking.model.speak.aicontent.AiGenerateGrammarSpeakingResponse
import com.lolaspeak.lolaspeak.networking.model.speak.aicontent.AiSearchHistoryResponse
import com.lolaspeak.lolaspeak.networking.model.speak.aicontent.GeneratedAiChatListResponse
import com.lolaspeak.lolaspeak.networking.model.speak.aicontent.GeneratedAiContentResponse
import com.lolaspeak.lolaspeak.networking.model.studybuddy.StudyBuddyDataResponse
import com.lolaspeak.lolaspeak.networking.model.studybuddy.StudyBuddyIsAvailableResponse
import com.lolaspeak.lolaspeak.networking.model.studybuddy.StudyBuddyPhraseStatisticsRequest
import com.lolaspeak.lolaspeak.networking.model.studybuddy.StudyBuddyVoiceOversResponse
import com.lolaspeak.lolaspeak.networking.model.tips.TipsProgressRequestData
import com.lolaspeak.lolaspeak.networking.model.users.UsersEmailRequestData
import com.lolaspeak.lolaspeak.networking.model.users.UsersLevelResponse
import com.lolaspeak.lolaspeak.networking.model.watchpacks.WatchPackData
import com.lolaspeak.lolaspeak.networking.model.watchpacks.WatchPacksData
import com.lolaspeak.lolaspeak.networking.model.watchvideo.WatchVideoProgressRequestData
import com.lolaspeak.lolaspeak.networking.model.words.main.DailyWordsCountRequest
import com.lolaspeak.lolaspeak.networking.model.words.main.WordsCollectionsDataResponse
import com.lolaspeak.lolaspeak.networking.model.words.main.WordsDataResponse
import com.lolaspeak.lolaspeak.networking.model.words.main.WordsUpdateDataResponse
import com.lolaspeak.lolaspeak.networking.model.words.main.WordsUserPackDataRequest
import com.lolaspeak.lolaspeak.networking.model.words.main.WordsUserPackDataResponse
import com.lolaspeak.lolaspeak.networking.model.words.packs.WordsBuiltInPackResponse
import com.lolaspeak.lolaspeak.networking.model.words.packs.WordsCompletedPackResponse
import com.lolaspeak.lolaspeak.networking.model.words.packs.WordsInProgressPackResponse
import com.lolaspeak.lolaspeak.networking.model.words.packs.WordsUserPackResponse
import com.lolaspeak.lolaspeak.networking.model.words.practice.GrammarTopicResultRequest
import com.lolaspeak.lolaspeak.networking.model.words.practice.WordsPracticeDataResponse
import com.lolaspeak.lolaspeak.networking.model.words.practice.WordsPracticeRequest
import com.lolaspeak.lolaspeak.networking.model.words.practice.WordsPracticeResultRequest
import com.lolaspeak.lolaspeak.networking.model.words.practice.WordsPracticeStatisticsRequest
import com.lolaspeak.lolaspeak.networking.model.words.practice.WordsPracticeStatisticsResponse
import com.lolaspeak.lolaspeak.networking.model.words.wordstolearn.DailyWordsWidgetDataResponse
import com.lolaspeak.lolaspeak.networking.model.words.wordstolearn.SelectWordsRequest
import com.lolaspeak.lolaspeak.networking.model.words.wordstolearn.VocabularyTestDataResponse
import com.lolaspeak.lolaspeak.networking.model.words.wordstolearn.VocabularyTestResult
import com.lolaspeak.lolaspeak.networking.model.words.wordstolearn.WordSelectionAnswer
import com.lolaspeak.lolaspeak.networking.model.words.wordstolearn.WordsToLearnDataResponse
import com.lolaspeak.lolaspeak.networking.model.words.wordstolearn.WordsToLearnItem
import com.lolaspeak.lolaspeak.networking.model.youtubevideo.YoutubeVideoData
import kotlinx.coroutines.sync.Mutex
import kotlinx.coroutines.sync.withLock
import okhttp3.MediaType.Companion.toMediaType
import okhttp3.MultipartBody
import okhttp3.RequestBody
import okhttp3.RequestBody.Companion.asRequestBody
import okhttp3.RequestBody.Companion.toRequestBody
import java.io.File
import kotlin.collections.set
import kotlinx.coroutines.delay
import retrofit2.HttpException


/**
 * TODO: We have to remove network api service once completed our backend engine
 * */
class BackendService(
    val db: BackendDatabase,
    val api: NetworkApiService,
) {
    private val USE_DB = true
    private val USE_GRAMMAR_DB get() = USE_DB
    private val USE_COURSES_DB get() = USE_DB  // Episodes / courses / tips / pronunciation from the local DB
    private val USE_SPEAK_DB get() = USE_DB
    private val USE_WORDS_DB get() = USE_DB
    private val USE_OWN_ENGINE get() = false
    private val repoGrammar by lazy { GrammarRepository(db) }
    private val repoSpeak by lazy { SpeakRepository(db) }

    private val repoWords by lazy { WordsRepository(db) }

    private val repoAchievements by lazy { AchievementsRepository(db) }

    /** English test (vocabulary / grammar / lexical) content and result, see LanguageTestRepository. */
    private val repoLanguageTest by lazy { com.lolaspeak.lolaspeak.database.entity.languagetest.LanguageTestRepository(db) }

    private val USE_APP_STATE_DB get() = USE_DB  // languages / level / leaderboard / server-content caches

    /**
     * Step-by-step DB switch (independent of USE_DB): main APIs answered from the local DB.
     *  health_check, promo/list, personal_offers (+ DELETE), activity_time, widgets/words,
     *  and the actions that change them (onboarding finished, language saved).
     */
    private val USE_MAIN_DB = true
    private val repoAppState by lazy { AppStateRepository(db) }
    private val repoLevelCheck by lazy { com.lolaspeak.lolaspeak.database.entity.levelcheck.LevelCheckRepository(db) }
    /** First-launch questionnaire: content from asset_json, the user's answers in user_preferences. */
    private val repoFirstLaunch by lazy { com.lolaspeak.lolaspeak.database.entity.firstlaunch.FirstLaunchRepository(db) }

    /*****
     * Health & Main Module
     *****/

    suspend fun healthCheck(secsFromGmt: Int): HealthCheckResponse {
        if (USE_MAIN_DB) {
            // Online: the server sets up a new (anonymous) user on health_check, without this call every
            // other API answers 403. The answer the app uses still comes from the DB.
            if (!USE_APP_STATE_DB) runCatching { api.healthCheck(secsFromGmt) }
                .onFailure { Log.w(TAG, "healthCheck: server call failed (${it.message})") }
            return DbLog.call(DbLog.TAG_APP_STATE, "healthCheck", "secsFromGmt" to secsFromGmt) { repoAppState.healthCheck() }
        }
        return api.healthCheck(secsFromGmt)
    }

    /*****
     * Achievements Module
     *****/

    suspend fun getAchievementsProgress(): AchievementsProgressData {
        if (USE_DB) return repoAchievements.getAchievementsProgress()
        return api.getAchievementsProgress()
    }

    /*****
     * Activity Time Module
     *****/

    suspend fun increaseActivityTime(data: ActivityTimeResponseData) {
        // Activity time is stored per day in activity_time_info (Profile minutes, LORD_OF_TIME); no server call.
        if (USE_MAIN_DB) return DbLog.call(DbLog.TAG_APP_STATE, "increaseActivityTime", "seconds" to data.timeInSeconds) {
            repoAchievements.addActivityTime(data.timeInSeconds)
        }
        return api.increaseActivityTime(data)
    }

    /*****
     * Users Module
     *****/

    suspend fun sendEmail(data: UsersEmailRequestData) {
        offlineGuard("sendEmail")
        return api.sendEmail(data)
    }

    suspend fun deleteAccount() {
        offlineGuard("deleteAccount")
        return api.deleteAccount()
    }

    /*****
     * User Preferences Module
     *****/

    suspend fun saveLeaderboardAvatar(request: LeaderboardAvatarRequest?): OkResponse {
        offlineGuard("saveLeaderboardAvatar")
        return api.saveLeaderboardAvatar(request)
    }

    /*****
     * First Launch Module
     *****/

    suspend fun getHowDidYouFindAndAge(): HowDidYouFindAndAgeResponse {
        if (USE_DB) return DbLog.call(DbLog.TAG_APP_STATE, "getHowDidYouFindAndAge") { repoFirstLaunch.getHowDidYouFindAndAge() }
        offlineGuard("getHowDidYouFindAndAge")
        return api.getHowDidYouFindAndAge()
    }

    suspend fun getFirstLaunchHows(): HowsResponse {
        if (USE_DB) return DbLog.call(DbLog.TAG_APP_STATE, "getFirstLaunchHows") { repoFirstLaunch.getHows() }
        offlineGuard("getFirstLaunchHows")
        return api.getFirstLaunchHows()
    }

    suspend fun getLexicalTestData(): LexicalTestDataResponse {
        if (USE_DB) return DbLog.call(DbLog.TAG_APP_STATE, "getLexicalTestData") { repoLanguageTest.getLexicalTestData() }
        offlineGuard("getLexicalTestData")
        return api.getLexicalTestData()
    }

    suspend fun getFirstLaunchData(): FirstLaunchResponse {
        if (USE_DB) return DbLog.call(DbLog.TAG_APP_STATE, "getFirstLaunchData") { repoFirstLaunch.getFirstLaunchData() }
        offlineGuard("getFirstLaunchData")
        return api.getFirstLaunchData()
    }

    suspend fun saveHowDidYouFind(request: HowDidYouFindRequest) {
        if (USE_DB) return DbLog.call(DbLog.TAG_APP_STATE, "saveHowDidYouFind", "request" to request) { repoFirstLaunch.saveHowYouFind(request.howYouFind) }
        offlineGuard("saveHowDidYouFind")
        return api.saveHowDidYouFind(request)
    }

    suspend fun saveAge(ageRequest: AgeRequest) {
        if (USE_DB) return DbLog.call(DbLog.TAG_APP_STATE, "saveAge", "request" to ageRequest) { repoFirstLaunch.saveAge(ageRequest.age) }
        offlineGuard("saveAge")
        return api.saveAge(ageRequest)
    }

    suspend fun saveFirstLaunchHows(request: HowsRequest) {
        if (USE_DB) return DbLog.call(DbLog.TAG_APP_STATE, "saveFirstLaunchHows", "request" to request) { repoFirstLaunch.saveHows(request.hows) }
        offlineGuard("saveFirstLaunchHows")
        return api.saveFirstLaunchHows(request)
    }

    suspend fun getUsersLevel(): UsersLevelResponse {
        if (USE_APP_STATE_DB) return DbLog.call(DbLog.TAG_APP_STATE, "getUsersLevel") { repoAppState.getUsersLevel() }
        return api.getUsersLevel()
    }

    suspend fun saveUsersLevel(request: UsersLevelRequest) {
        // "ZERO" (Starting from Zero) exists only in the questionnaire: the app and the server know the 3 levels
        val appRequest = request.copy(level = EnglishLevel.appLevelName(request.level))
        if (USE_APP_STATE_DB) return DbLog.call(DbLog.TAG_APP_STATE, "saveUsersLevel", "level" to request.level) {
            repoAppState.saveUsersLevel(appRequest.level)
            repoFirstLaunch.saveEnglishLevel(request.level)  // the questionnaire's answer as given (user_preferences)
        }
        return api.saveUsersLevel(appRequest)
    }

    suspend fun saveNotifications(request: NotificationRequest) {
        if (USE_DB) return DbLog.call(DbLog.TAG_APP_STATE, "saveNotifications", "request" to request) { repoFirstLaunch.saveNotifications(request.notificationEnabled, request.notificationTime) }
        offlineGuard("saveNotifications")
        return api.saveNotifications(request)
    }

    suspend fun saveOnboardingFinished(): OkResponse {
        if (USE_MAIN_DB) {
            // updates onboarding_finished of the stored health_check answer
            val result = DbLog.call(DbLog.TAG_APP_STATE, "saveOnboardingFinished") {
                repoFirstLaunch.saveOnboardingFinished()  // user_preferences.onboarding_finished_at
                repoAppState.saveOnboardingFinished()
            }
            if (!USE_APP_STATE_DB) runCatching { api.saveOnboardingFinished() }  // keep the server in step
            return result
        }
        return api.saveOnboardingFinished()
    }

    suspend fun savePracticeGoal(request: PracticeGoalRequest) {
        if (USE_DB) return DbLog.call(DbLog.TAG_APP_STATE, "savePracticeGoal", "request" to request) { repoFirstLaunch.savePracticeGoal(request.practiceGoal) }
        offlineGuard("savePracticeGoal")
        return api.savePracticeGoal(request)
    }

    suspend fun saveUserStruggles(request: StrugglesRequest) {
        if (USE_DB) return DbLog.call(DbLog.TAG_APP_STATE, "saveUserStruggles", "request" to request) { repoFirstLaunch.saveStruggles(request.struggles) }
        offlineGuard("saveUserStruggles")
        return api.saveUserStruggles(request)
    }

    suspend fun saveFavoriteTopics(request: TopicsRequest) {
        if (USE_DB) return DbLog.call(DbLog.TAG_APP_STATE, "saveFavoriteTopics", "request" to request) { repoFirstLaunch.saveTopics(request.favoriteTopics) }
        offlineGuard("saveFavoriteTopics")
        return api.saveFavoriteTopics(request)
    }

    suspend fun saveUsername(request: UsernameRequest) {
        if (USE_DB) return DbLog.call(DbLog.TAG_APP_STATE, "saveUsername", "request" to request) { repoFirstLaunch.saveUsername(request.username) }
        offlineGuard("saveUsername")
        return api.saveUsername(request)
    }

    suspend fun saveFirstLaunchWhys(request: WhysRequest) {
        if (USE_DB) return DbLog.call(DbLog.TAG_APP_STATE, "saveFirstLaunchWhys", "request" to request) { repoFirstLaunch.saveWhys(request.whys) }
        offlineGuard("saveFirstLaunchWhys")
        return api.saveFirstLaunchWhys(request)
    }

    suspend fun getVocabularyTestData(): VocabularyTestDataResponse {
        if (USE_DB) return DbLog.call(DbLog.TAG_APP_STATE, "getVocabularyTestData") { repoLanguageTest.getVocabularyTestData() }
        offlineGuard("getVocabularyTestData")
        return api.getVocabularyTestData()
    }

    suspend fun saveVocabularyTestResult(result: VocabularyTestResult) {
        if (USE_DB) return DbLog.call(DbLog.TAG_APP_STATE, "saveVocabularyTestResult", "result" to result) { repoLanguageTest.saveVocabularyTestResult(result) }
        offlineGuard("saveVocabularyTestResult")
        return api.saveVocabularyTestResult(result)
    }

    /**
     * Full English test result (vocabulary estimate, grammar level, lexical score). The server has no API for
     * it, so it is always kept in the local DB (table language_test_result). Returns the run id.
     */
    suspend fun saveLanguageTestResult(row: com.lolaspeak.lolaspeak.database.entity.languagetest.LanguageTestResultRow): Long =
        DbLog.call(DbLog.TAG_APP_STATE, "saveLanguageTestResult", "row" to row) { repoLanguageTest.saveTestResult(row) }

    /** Level check ("Welcome! Let's confirm your level"): questions from asset_json, every run in level_check_result. */
    suspend fun getLevelCheckContent(): com.lolaspeak.lolaspeak.database.entity.levelcheck.LevelCheckContent =
        DbLog.call(DbLog.TAG_APP_STATE, "getLevelCheckContent") { repoLevelCheck.getContent() }

    suspend fun saveLevelCheckResult(row: com.lolaspeak.lolaspeak.database.entity.levelcheck.LevelCheckResultRow): Long =
        DbLog.call(DbLog.TAG_APP_STATE, "saveLevelCheckResult", "row" to row) { repoLevelCheck.saveResult(row) }

    /**
     * The level check sets the app's English level (BEGINNER / INTERMEDIATE / ADVANCED). The questionnaire's own
     * answer in user_preferences stays as the user gave it, so this does not go through [saveUsersLevel].
     */
    suspend fun applyLevelCheckLevel(appLevel: String) {
        if (USE_APP_STATE_DB) return DbLog.call(DbLog.TAG_APP_STATE, "applyLevelCheckLevel", "level" to appLevel) {
            repoAppState.saveUsersLevel(appLevel)
        }
        return api.saveUsersLevel(UsersLevelRequest(appLevel))
    }

    suspend fun getLatestLevelCheckResult():com.lolaspeak.lolaspeak.database.entity.levelcheck.LevelCheckResultRow? =
        DbLog.call(DbLog.TAG_APP_STATE, "getLatestLevelCheckResult") { repoLevelCheck.getLatestResult() }

    /** The questionnaire's answers so far (table user_preferences; the server has no API returning them all). */
    suspend fun getUserPreferences(): com.lolaspeak.lolaspeak.database.entity.firstlaunch.UserPreferencesRow =
        DbLog.call(DbLog.TAG_APP_STATE, "getUserPreferences") { repoFirstLaunch.preferences() }

    suspend fun getLatestLanguageTestResult(): com.lolaspeak.lolaspeak.database.entity.languagetest.LanguageTestResultRow? =
        DbLog.call(DbLog.TAG_APP_STATE, "getLatestLanguageTestResult") { repoLanguageTest.getLatestTestResult() }

    suspend fun getFirstLaunchWhys(): WhysResponse {
        if (USE_DB) return DbLog.call(DbLog.TAG_APP_STATE, "getFirstLaunchWhys") { repoFirstLaunch.getWhys() }
        offlineGuard("getFirstLaunchWhys")
        return api.getFirstLaunchWhys()
    }

    suspend fun getStruggles(): StruggleResponse {
        if (USE_DB) return DbLog.call(DbLog.TAG_APP_STATE, "getStruggles") { repoFirstLaunch.getStruggles() }
        offlineGuard("getStruggles")
        return api.getStruggles()
    }

    /*****
     * Languages Module
     *****/

    suspend fun getSupportedLanguages(): SupportedLanguagesResponse {
        if (USE_APP_STATE_DB) return DbLog.call(DbLog.TAG_APP_STATE, "getSupportedLanguages") {
            // The language list is reference data from the server: refresh the local copy when online,
            // fall back to the copy in the DB when offline (seeded by asset_json_v15.sql).
            if (OfflineMode.enabled) return@call repoAppState.getSupportedLanguages()
            try {
                api.getSupportedLanguages().also { repoAppState.cacheSupportedLanguages(it) }
            } catch (e: Exception) {
                DbLog.d(DbLog.TAG_APP_STATE, "  · server unreachable (${e.message}), using DB copy")
                repoAppState.getSupportedLanguages()
            }
        }
        return api.getSupportedLanguages()
    }

    suspend fun getSelectedLanguages(): SelectedLanguagesResponse {
        if (USE_APP_STATE_DB) return DbLog.call(DbLog.TAG_APP_STATE, "getSelectedLanguages") { repoAppState.getSelectedLanguages() }
        return api.getSelectedLanguages()
    }

    suspend fun saveLanguage(request: LanguageRequest) {
        if (USE_APP_STATE_DB) return DbLog.call(DbLog.TAG_APP_STATE, "saveLanguage", "request" to request) {
            repoAppState.saveLanguage(request.language, request.setOnboardingFinished)
        }
        if (USE_MAIN_DB) {
            // languages still live on the server: save there, then update the stored health_check flags
            api.saveLanguage(request)
            DbLog.call(DbLog.TAG_APP_STATE, "saveLanguage(health_check)", "request" to request) {
                repoAppState.saveLanguage(request.language, request.setOnboardingFinished)
            }
            return
        }
        return api.saveLanguage(request)
    }

    suspend fun deleteSecondLanguage(): OkResponse {
        if (USE_APP_STATE_DB) return DbLog.call(DbLog.TAG_APP_STATE, "deleteSecondLanguage") { repoAppState.deleteSecondLanguage() }
        return api.deleteSecondLanguage()
    }

    suspend fun saveSecondLanguage(request: SecondLanguageRequest) {
        if (USE_APP_STATE_DB) return DbLog.call(DbLog.TAG_APP_STATE, "saveSecondLanguage", "request" to request) {
            repoAppState.saveSecondLanguage(request.secondLanguage)
        }
        return api.saveSecondLanguage(request)
    }

    /*****
     * Subscriptions & Purchases Module
     *****/

    suspend fun isSubscribed(): SubscriptionInfoData {
        if (USE_APP_STATE_DB) return DbLog.call(DbLog.TAG_APP_STATE, "isSubscribed") { repoAppState.getSubscriptionInfo() }
        return api.isSubscribed()
    }

    suspend fun cancelPersonalOffer(): PersonalOffersData {
        if (USE_MAIN_DB) return DbLog.call(DbLog.TAG_APP_STATE, "cancelPersonalOffer") { repoAppState.cancelPersonalOffer() }
        return api.cancelPersonalOffer()
    }

    suspend fun getPersonalOffers(): PersonalOffersData {
        if (USE_MAIN_DB) return DbLog.call(DbLog.TAG_APP_STATE, "getPersonalOffers") { repoAppState.getPersonalOffers() }
        return api.getPersonalOffers()
    }

    suspend fun notifyWasSubscribed(): SubscriptionInfoData {
        offlineGuard("notifyWasSubscribed")
        return api.notifyWasSubscribed()
    }

    suspend fun sendSubscriptionCancellationFeedback(data: CancelSubscriptionFeedbackData) {
        offlineGuard("sendSubscriptionCancellationFeedback")
        return api.sendSubscriptionCancellationFeedback(data)
    }

    suspend fun getSubscriptionCancellationState(): SubscriptionCancellationState {
        // DB mode: no server-side subscriptions, so never a winback offer.
        if (USE_APP_STATE_DB) return DbLog.call(DbLog.TAG_APP_STATE, "getSubscriptionCancellationState") { SubscriptionCancellationState(false) }
        return api.getSubscriptionCancellationState()
    }

    suspend fun startWinbackTimer(): OkResponse {
        offlineGuard("startWinbackTimer")
        return api.startWinbackTimer()
    }

    /*****
     * Gift & Promo Module
     *****/

    suspend fun activateGiftCode(code: String): GiftCodeActivationResponse {
        offlineGuard("activateGiftCode")
        return api.activateGiftCode(code)
    }

    suspend fun generateGiftCode(
        purchaseId: String?,
        params: GiftCodeGenerationParams?
    ): GiftCodeGenerationResponse {
        offlineGuard("generateGiftCode")
        return api.generateGiftCode(purchaseId, params)
    }

    suspend fun getGiftPromoList(): GiftPromoListResponse {
        if (USE_MAIN_DB) return DbLog.call(DbLog.TAG_APP_STATE, "getGiftPromoList") { repoAppState.getGiftPromoList() }
        return api.getGiftPromoList()
    }

    suspend fun getGiftPurchaseList(): GiftPurchaseListResponse {
        offlineGuard("getGiftPurchaseList")
        return api.getGiftPurchaseList()
    }

    /*****
     * Family Plan Module
     *****/

    suspend fun addFamilyPlanAccount(request: FamilyPlanAccountRequest): OkResponse {
        offlineGuard("addFamilyPlanAccount")
        return api.addFamilyPlanAccount(request)
    }

    suspend fun getFamilyplanData(): FamilyPlanDataResponse {
        offlineGuard("getFamilyplanData")
        return api.getFamilyplanData()
    }

    suspend fun deleteFamilyPlanAccount(id: Int): OkResponse {
        offlineGuard("deleteFamilyPlanAccount")
        return api.deleteFamilyPlanAccount(id)
    }

    /*****
     * Challenges Module
     *****/

    suspend fun getChallenges(): ChallengeListResponse {
        offlineGuard("getChallenges")
        return api.getChallenges()
    }

    suspend fun getChallenge(challengeId: Int): ChallengeDetailsResponse {
        offlineGuard("getChallenge")
        return api.getChallenge(challengeId)
    }

    suspend fun startStreakChallenge(): OkResponse {
        // DB mode: streak challenges are not tracked locally yet (STREAKS_POWER stays 0).
        if (USE_APP_STATE_DB) return DbLog.call(DbLog.TAG_APP_STATE, "startStreakChallenge") { OkResponse(true) }
        return api.startStreakChallenge()
    }

    /*****
     * Leaderboard Module
     *****/

    suspend fun getLeaderboard(): LeaderboardResponse {
        offlineGuard("getLeaderboard")
        return api.getLeaderboard()
    }

    suspend fun startLeaderboardCompetition(): OkResponse {
        offlineGuard("startLeaderboardCompetition")
        return api.startLeaderboardCompetition()
    }

    suspend fun generateLeaderboardAvatar(): LeaderboardAvatarResponse {
        offlineGuard("generateLeaderboardAvatar")
        return api.generateLeaderboardAvatar()
    }

    suspend fun getLeaderboardMyXp(): LeaderboardMyXpResponse {
        if (USE_APP_STATE_DB) return DbLog.call(DbLog.TAG_APP_STATE, "getLeaderboardMyXp") { repoAppState.getLeaderboardMyXp() }
        return api.getLeaderboardMyXp()
    }

    suspend fun checkLeaderboardResult(): LeaderboardResultResponse {
        offlineGuard("checkLeaderboardResult")
        return api.checkLeaderboardResult()
    }

    suspend fun notifyLeaderboardResultSeen(): OkResponse {
        offlineGuard("notifyLeaderboardResultSeen")
        return api.notifyLeaderboardResultSeen()
    }

    suspend fun generateLeaderboardUsername(): LeaderboardUsernameResponse {
        offlineGuard("generateLeaderboardUsername")
        return api.generateLeaderboardUsername()
    }

    suspend fun saveLeaderboardUsername(request: LeaderboardUsernameRequest?): OkResponse {
        offlineGuard("saveLeaderboardUsername")
        return api.saveLeaderboardUsername(request)
    }

    /*****
     * Courses & Episodes Module
     *****/

    suspend fun getCourse(id: Int): CourseData {
        if (USE_COURSES_DB) return DbLog.call(DbLog.TAG_EPISODE, "getCourse", "id" to id) { repoSpeak.getCourse(id) }
        return api.getCourse(id)
    }

    suspend fun getEpisode(id: Int): EpisodeData {
        if (USE_COURSES_DB) return DbLog.call(DbLog.TAG_EPISODE, "getEpisode", "id" to id) { repoSpeak.getEpisode(id) }
        return api.getEpisode(id)
    }

    suspend fun getEpisodeFromJourney(id: Int, unitId: Int): EpisodeData {
        if (USE_COURSES_DB) return DbLog.call(DbLog.TAG_EPISODE, "getEpisodeFromJourney", "id" to id) { repoSpeak.getEpisode(id) }
        return api.getEpisodeFromJourney(id, unitId)
    }

    suspend fun getEpisodeInfo(episodeId: Int): EpisodeInfoData {
        if (USE_COURSES_DB) return DbLog.call(DbLog.TAG_EPISODE, "getEpisodeInfo", "episodeId" to episodeId) { repoSpeak.getEpisodeInfoData(episodeId) }
        return api.getEpisodeInfo(episodeId)
    }

    suspend fun getPhrasesByEpisode(episodeId: Int): PronunciationPhrasesData {
        if (USE_COURSES_DB) return DbLog.call(DbLog.TAG_PRONUNCIATION, "getPhrasesByEpisode", "episodeId" to episodeId) { repoSpeak.getPhrasesByEpisode(episodeId) }
        return api.getPhrasesByEpisode(episodeId)
    }

    suspend fun getFullEpisodeInfo(episodeId: Int): FullEpisodeInfoData {
        offlineGuard("getFullEpisodeInfo")
        return api.getFullEpisodeInfo(episodeId)
    }

    suspend fun getEpisodeTips(episodeId: Int): TipsData {
        if (USE_COURSES_DB) return DbLog.call(DbLog.TAG_EPISODE, "getEpisodeTips", "episodeId" to episodeId) { repoSpeak.getEpisodeTips(episodeId) }
        return api.getEpisodeTips(episodeId)
    }

    suspend fun getEpisodeTipsFromJourney(episodeId: Int, unitId: Int): TipsData {
        if (USE_COURSES_DB) return DbLog.call(DbLog.TAG_EPISODE, "getEpisodeTipsFromJourney", "episodeId" to episodeId) { repoSpeak.getEpisodeTips(episodeId) }
        return api.getEpisodeTipsFromJourney(episodeId, unitId)
    }

    suspend fun getTip(tipId: Int): TipsData {
        offlineGuard("getTip")
        return api.getTip(tipId)
    }

    /**
     * Offline mode: APIs without a local DB version fail here, before any request is made
     * (no network call, so no "Connection Lost" banner). Callers already handle the failure.
     */
    private fun offlineGuard(api: String) {
        if (OfflineMode.enabled) throw java.io.IOException("Offline mode: $api is not available")
    }

    /** Local streak: a day with saved learning progress is a streak day. */
    private val repoStreak by lazy { com.lolaspeak.lolaspeak.database.entity.streak.StreakRepository(db) }

    private suspend fun markStreakDay() {
        runCatching { repoStreak.markToday() }.onFailure { Log.w(TAG, "markStreakDay failed (${it.message})") }
    }

    suspend fun saveTipProgress(data: TipsProgressRequestData) {
        if (USE_COURSES_DB) return DbLog.call(DbLog.TAG_EPISODE, "saveTipProgress", "data" to data) { repoSpeak.saveTipProgress(data) }.also { markStreakDay() }
        return api.saveTipProgress(data)
    }

    /*****
     * Practice Progress Module
     *****/

    suspend fun checkCourseIsCompleted(courseId: Int): CourseCompletedInfo {
        if (USE_COURSES_DB) return DbLog.call(DbLog.TAG_EPISODE, "checkCourseIsCompleted", "courseId" to courseId) { repoSpeak.checkCourseIsCompleted(courseId) }
        return api.checkCourseIsCompleted(courseId)
    }

    suspend fun saveEpisodesProgress(request: EpisodeProgressRequest) {
        if (USE_COURSES_DB) return DbLog.call(DbLog.TAG_EPISODE, "saveEpisodesProgress", "request" to request) { repoSpeak.saveEpisodeInfoProgress(request) }.also { markStreakDay() }
        return api.saveEpisodesProgress(request)
    }

    suspend fun getEpisodesCompletedCount(): EpisodesCompletedCountData {
        offlineGuard("getEpisodesCompletedCount")
        return api.getEpisodesCompletedCount()
    }

    suspend fun getProgressData(): ProgressData {
        if (USE_DB) return DbLog.call(DbLog.TAG_APP_STATE, "getProgressData") {
            repoAchievements.getProgressData(repoSpeak.getCourses().courses)
        }
        return api.getProgressData()
    }

    /*****
     * Pronunciation Module
     *****/

    suspend fun savePhraseProgress(data: PronunciationProgressRequestData) {
        if (USE_COURSES_DB) return DbLog.call(DbLog.TAG_PRONUNCIATION, "savePhraseProgress", "data" to data) { repoSpeak.savePhraseProgress(data.toPronunciationProgressEntity()) }.also { markStreakDay() }
        return api.savePhraseProgress(data)
    }

    suspend fun getPhrasesByPack(
        packId: Int,
        source: PhrasesPackSource?
    ): PronunciationPhrasesData {
        if (USE_COURSES_DB) return DbLog.call(DbLog.TAG_PRONUNCIATION, "getPhrasesByPack", "packId" to packId, "source" to source) { repoSpeak.getPhrasesByPack(packId, source) }
        return api.getPhrasesByPack(packId, source)
    }

    suspend fun getPhrasePacks(): PhrasePacksResponse {
        if (USE_COURSES_DB) return DbLog.call(DbLog.TAG_PRONUNCIATION, "getPhrasePacks") { repoSpeak.getPhrasePacks() }
        return api.getPhrasePacks()
    }

    /*****
     * Chat Practice Module
     *****/

    suspend fun getReadingChats(): ReadingChatsResponse {
        if (USE_SPEAK_DB) return repoSpeak.getReadingChats()
        return api.getReadingChats()
    }

    suspend fun deleteChat(chatId: Int, chatDifficulty: String): OkResponse {
        if (USE_SPEAK_DB) return repoSpeak.deleteChat(chatId, chatDifficulty)
        return api.deleteChat(chatId, chatDifficulty)
    }

    suspend fun getChatDetails(chatId: Int, chatDifficulty: String): ChatDetails {
        if (USE_SPEAK_DB) return repoSpeak.getChatDetails(chatId, chatDifficulty)
        return api.getChatDetails(chatId, chatDifficulty)
    }

    suspend fun saveChatPhraseProgress(params: RegularChatProgressRequestParams): ChatPhraseProgressResponse {
        if (USE_SPEAK_DB) return repoSpeak.saveChatPhraseProgress(params).also { markStreakDay() }

        val audioPart = if (params.audioPath.isNotEmpty()) {
            val file = File(params.audioPath)
            MultipartBody.Part.createFormData(
                "audio",
                file.name,
                file.asRequestBody("audio/*".toMediaType()),
            )
        } else {
            null
        }
        val videoPart = if (params.videoPath.isNotEmpty()) {
            val file = File(params.videoPath)
            MultipartBody.Part.createFormData(
                "video",
                file.name,
                file.asRequestBody("video/*".toMediaType()),
            )
        } else {
            null
        }
        val previewPart = if (params.previewPath.isNotEmpty()) {
            val file = File(params.previewPath)
            MultipartBody.Part.createFormData(
                "preview",
                file.name,
                file.asRequestBody("image/*".toMediaType()),
            )
        } else {
            null
        }
        val intonationPart = if (params.intonationImagePath.isNotEmpty()) {
            val file = File(params.intonationImagePath)
            MultipartBody.Part.createFormData(
                "intonation",
                file.name,
                file.asRequestBody("image/*".toMediaType()),
            )
        } else {
            null
        }

        val textPlain = "text/plain".toMediaType()
        val gson = GsonBuilder().serializeNulls().create()
        val paramsMap = LinkedHashMap<String, RequestBody>()

        paramsMap["recognized_string"] = params.recognizedString.toRequestBody(textPlain)
        paramsMap["quality"] = params.quality.toString().toRequestBody(textPlain)

        val challengeId = params.challengeId
        if (challengeId != null) {
            paramsMap["challenge_id"] = challengeId.toString().toRequestBody(textPlain)
        }

        val phonemesProbabilities = params.phonemesProbabilities
        if (!phonemesProbabilities.isNullOrEmpty()) {
            try {
                paramsMap["phonemes_probabilities"] =
                    gson.toJson(phonemesProbabilities).toRequestBody(textPlain)
            } catch (_: Exception) {
            }
        }

        val pronunciationResult = params.pronunciationResult
        if (!pronunciationResult.isNullOrEmpty()) {
            try {
                paramsMap["pronunciation_result"] =
                    gson.toJson(pronunciationResult).toRequestBody(textPlain)
            } catch (_: Exception) {
            }
        }

        val grammarResult = params.grammarResult
        if (grammarResult != null) {
            paramsMap["guided_speaking_corrected_text"] =
                grammarResult.correctedSentence.toRequestBody(textPlain)
            paramsMap["guided_speaking_similarity"] =
                grammarResult.similarity.toString().toRequestBody(textPlain)
            try {
                paramsMap["guided_speaking_inserts"] =
                    gson.toJson(grammarResult.inserts).toRequestBody(textPlain)
            } catch (_: Exception) {
            }
            try {
                paramsMap["guided_speaking_deletions"] =
                    gson.toJson(grammarResult.deletions).toRequestBody(textPlain)
            } catch (_: Exception) {
            }
            try {
                paramsMap["guided_speaking_replaces"] =
                    gson.toJson(grammarResult.replaces).toRequestBody(textPlain)
            } catch (_: Exception) {
            }
            try {
                paramsMap["guided_speaking_equals"] =
                    gson.toJson(grammarResult.equals).toRequestBody(textPlain)
            } catch (_: Exception) {
            }
            try {
                paramsMap["guided_speaking_recognized_sentence_list"] =
                    gson.toJson(grammarResult.recognizedSentenceList).toRequestBody(textPlain)
            } catch (_: Exception) {
            }
            try {
                paramsMap["guided_speaking_improved_sentence_list"] =
                    gson.toJson(grammarResult.improvedSentenceList).toRequestBody(textPlain)
            } catch (_: Exception) {
            }
        }

        return api.saveChatPhraseProgress(
            params.phraseId,
            params.chatDifficulty,
            audioPart,
            videoPart,
            previewPart,
            intonationPart,
            paramsMap,
        )
    }

    /*****
     * Speak & Free Speaking Module
     *****/

    suspend fun getCourses(): CoursesResponse {
        if (USE_COURSES_DB) return DbLog.call(DbLog.TAG_EPISODE, "getCourses") { repoSpeak.getCourses() }
        return api.getCourses()
    }

    suspend fun getSpeakData(): SpeakResponse {
        if (USE_COURSES_DB) return repoSpeak.getSpeakData()
        return api.getSpeakData()
    }

    suspend fun getFreeSpeakingByTopics(): FreeSpeakingByTopicsResponse {
        if (USE_SPEAK_DB) return repoSpeak.getFreeSpeakingByTopics()
        return api.getFreeSpeakingByTopics()
    }

    suspend fun getFreeSpeakingProgram(): FreeSpeakingProgramResponse {
        if (USE_SPEAK_DB) return repoSpeak.getFreeSpeakingProgram()
        return api.getFreeSpeakingProgram()
    }

    suspend fun freeSpeakingHint(request: FreeSpeakingHintRequest?, isUser: Int): StringResponse {
        if (OfflineMode.enabled) {
            // no server AI offline: the hint is built on the device from the chat's task and the partner's message
            return StringResponse(
                com.lolaspeak.lolaspeak.services.offlinespeech.OfflineHint.generate(request?.message.orEmpty(), request?.task.orEmpty()),
            )
        }
        if (USE_OWN_ENGINE) {
            //TODO: should implement hint generator
            // It will generate an user answer for the question via ai task
            return StringResponse(request?.message ?: "")
        }
        offlineGuard("freeSpeakingHint")  // AI hint needs the server
        return api.freeSpeakingHint(request, isUser)
    }

    suspend fun freeSpeakingTranslate(request: FreeSpeakingTranslateRequest?): StringResponse {
        if (USE_OWN_ENGINE) {
            //TODO: should implement translation engine
            return StringResponse(request?.originText ?: "")
        }
        return api.freeSpeakingTranslate(request)
    }

    suspend fun getFreeSpeakingCategoryTopics(categoryId: Int): FreeSpeakingCategoryTopicsResponse {
        if (USE_SPEAK_DB) return repoSpeak.getFreeSpeakingCategoryTopics(categoryId)
        return api.getFreeSpeakingCategoryTopics(categoryId)
    }

    suspend fun saveFreeSpeakingProgress(params: FreeSpeakingChatProgressRequestParams): FreeSpeakingProgressResponse {
        if (USE_SPEAK_DB) return repoSpeak.saveFreeSpeakingProgress(params).also { markStreakDay() }

        val audioPart = if (params.audioPath.isNotEmpty()) {
            val file = File(params.audioPath)
            MultipartBody.Part.createFormData(
                "audio",
                file.name,
                file.asRequestBody("audio/*".toMediaType()),
            )
        } else {
            null
        }
        val videoPart = if (params.videoPath.isNotEmpty()) {
            val file = File(params.videoPath)
            MultipartBody.Part.createFormData(
                "video",
                file.name,
                file.asRequestBody("video/*".toMediaType()),
            )
        } else {
            null
        }
        val previewPart = if (params.previewPath.isNotEmpty()) {
            val file = File(params.previewPath)
            MultipartBody.Part.createFormData(
                "preview",
                file.name,
                file.asRequestBody("image/*".toMediaType()),
            )
        } else {
            null
        }

        val textPlain = "text/plain".toMediaType()
        val gson = GsonBuilder().serializeNulls().create()
        val paramsMap = LinkedHashMap<String, RequestBody>()

        paramsMap["message"] = params.recognizedString.toRequestBody(textPlain)
        paramsMap["quality"] = params.quality.toString().toRequestBody(textPlain)

        val grammarResult = params.grammarResult
        if (grammarResult != null) {
            paramsMap["corrected_text"] = grammarResult.correctedSentence.toRequestBody(textPlain)
            paramsMap["similarity"] = grammarResult.similarity.toString().toRequestBody(textPlain)
            val goalCompleted = grammarResult.goalCompleted
            if (goalCompleted != null) {
                paramsMap["task_completed"] = goalCompleted.toString().toRequestBody(textPlain)
            }
            try {
                paramsMap["inserts"] = gson.toJson(grammarResult.inserts).toRequestBody(textPlain)
            } catch (_: Exception) {
            }
            try {
                paramsMap["deletions"] =
                    gson.toJson(grammarResult.deletions).toRequestBody(textPlain)
            } catch (_: Exception) {
            }
            try {
                paramsMap["replaces"] = gson.toJson(grammarResult.replaces).toRequestBody(textPlain)
            } catch (_: Exception) {
            }
            try {
                paramsMap["equals"] = gson.toJson(grammarResult.equals).toRequestBody(textPlain)
            } catch (_: Exception) {
            }
            try {
                paramsMap["recognized_sentence_list"] =
                    gson.toJson(grammarResult.recognizedSentenceList).toRequestBody(textPlain)
            } catch (_: Exception) {
            }
            try {
                paramsMap["improved_sentence_list"] =
                    gson.toJson(grammarResult.improvedSentenceList).toRequestBody(textPlain)
            } catch (_: Exception) {
            }
            try {
                paramsMap["nativeness"] =
                    gson.toJson(grammarResult.nativeness).toRequestBody(textPlain)
            } catch (_: Exception) {
            }
        }
        return api.saveFreeSpeakingProgress(
            params.chatId,
            audioPart,
            videoPart,
            previewPart,
            paramsMap
        )
    }

    suspend fun deleteFreeSpeakingChat(topicId: Int, isUser: Int): OkResponse {
        if (USE_SPEAK_DB) return repoSpeak.deleteFreeSpeakingChat(topicId, isUser)
        return api.deleteFreeSpeakingChat(topicId, isUser)
    }

    suspend fun getFreeSpeakingChatDetails(topicId: Int, isUser: Int): FreeSpeakingChatDetails {
        if (USE_SPEAK_DB) return repoSpeak.getFreeSpeakingChatDetails(topicId, isUser)
        return api.getFreeSpeakingChatDetails(topicId, isUser)
    }

    /*****
     * AI Content Module
     *****/

    suspend fun getGeneratedAiChatList(): GeneratedAiChatListResponse {
        offlineGuard("getGeneratedAiChatList")
        return api.getGeneratedAiChatList()
    }

    suspend fun getAiContentSearchPrompts(): AiContentSearchPromptsResponse {
        if (USE_APP_STATE_DB) return DbLog.call(DbLog.TAG_APP_STATE, "getAiContentSearchPrompts") {
            repoAppState.cacheThrough("ai_search_prompts", AiContentSearchPromptsResponse::class.java,
                { AiContentSearchPromptsResponse(emptyList()) }) { api.getAiContentSearchPrompts() }
        }
        return api.getAiContentSearchPrompts()
    }

    suspend fun generateAiGrammarExercise(request: AiContentGenerateRequest?): AiContentGenerateResponse {
        offlineGuard("generateAiGrammarExercise")
        return api.generateAiGrammarExercise(request)
    }

    suspend fun getAiGrammarExercise(id: Int): WordsPracticeDataResponse {
        offlineGuard("getAiGrammarExercise")
        return api.getAiGrammarExercise(id)
    }

    suspend fun generateAiGrammarSpeaking(id: Int): AiGenerateGrammarSpeakingResponse {
        offlineGuard("generateAiGrammarSpeaking")
        return api.generateAiGrammarSpeaking(id)
    }

    suspend fun getAiSearchHistory(p: Int): AiSearchHistoryResponse {
        offlineGuard("getAiSearchHistory")
        return api.getAiSearchHistory(p)
    }

    suspend fun generateAiPronunciation(request: AiContentGenerateRequest?): AiContentGenerateResponse {
        offlineGuard("generateAiPronunciation")
        return api.generateAiPronunciation(request)
    }

    suspend fun getAiPronunciationList(packId: Int): PronunciationPhrasesData {
        offlineGuard("getAiPronunciationList")
        return api.getAiPronunciationList(packId)
    }

    suspend fun generateAiWords(request: AiContentGenerateRequest?): AiContentGenerateResponse {
        offlineGuard("generateAiWords")
        return api.generateAiWords(request)
    }

    suspend fun getAiWordsList(packId: Int): WordsToLearnDataResponse {
        offlineGuard("getAiWordsList")
        return api.getAiWordsList(packId)
    }

    suspend fun generateAiChat(request: AiContentGenerateRequest?): AiContentGenerateResponse {
        offlineGuard("generateAiChat")
        return api.generateAiChat(request)
    }

    suspend fun getLastGeneratedAiContent(): GeneratedAiContentResponse {
        if (USE_APP_STATE_DB) return DbLog.call(DbLog.TAG_APP_STATE, "getLastGeneratedAiContent") {
            repoAppState.cacheThrough("ai_content_last", GeneratedAiContentResponse::class.java,
                { GeneratedAiContentResponse(null, null, false, false, 0) }) { api.getLastGeneratedAiContent() }
        }
        return api.getLastGeneratedAiContent()
    }

    /*****
     * Grammar Module
     *****/

    suspend fun getGrammarTestData(): GrammarTestDataResponse {
        if (USE_DB) return DbLog.call(DbLog.TAG_APP_STATE, "getGrammarTestData") { repoLanguageTest.getGrammarTestData() }
        offlineGuard("getGrammarTestData")
        return api.getGrammarTestData()
    }

    suspend fun postGrammarTopicProgress(request: GrammarTopicResultRequest) {
        if (USE_GRAMMAR_DB) return repoGrammar.postGrammarTopicProgress(request)
        return api.postGrammarTopicProgress(request)
    }

    suspend fun getGrammarTopic(id: Int, programId: Int): WordsPracticeDataResponse {
        if (USE_GRAMMAR_DB) return repoGrammar.getGrammarTopicByIdAndProgramId(id, programId)
        return api.getGrammarTopic(id, programId)
    }

    suspend fun postGrammarHistory(request: GrammarHistoryRequest): OkResponse {
        if (USE_GRAMMAR_DB) return repoGrammar.postGrammarHistory(request)
        return api.postGrammarHistory(request)
    }

    suspend fun getGrammarProgram(): GrammarProgramResponse {
        if (USE_GRAMMAR_DB) return repoGrammar.getGrammarProgramAll()
        return api.getGrammarProgram()
    }

    suspend fun putGrammarSpeakingCompare(
        taskId: Int,
        request: GrammarSpeakingCompareRequest
    ): GrammarSpeakingCompareResponse {
        if (USE_GRAMMAR_DB) return repoGrammar.putGrammarSpeakingCompare(taskId, request)
        return api.putGrammarSpeakingCompare(taskId, request)
    }

    suspend fun postGrammarSpeakingProgress(
        taskId: Int,
        request: GrammarSpeakingProgressRequest
    ): GrammarSpeakingProgressResponse {
        if (USE_GRAMMAR_DB) return repoGrammar.postGrammarSpeakingProgress(taskId, request)
        return api.postGrammarSpeakingProgress(taskId, request)
    }

    suspend fun deleteGrammarSpeaking(id: Int): OkResponse {
        offlineGuard("deleteGrammarSpeaking")
        return api.deleteGrammarSpeaking(id)
    }

    suspend fun getGrammarSpeaking(id: Int, programId: Int): GrammarSpeakingResponse {
        if (USE_GRAMMAR_DB) return repoGrammar.getGrammarSpeaking(id, programId)
        return api.getGrammarSpeaking(id, programId)
    }

    suspend fun getGrammarSpeaking(id: Int): GrammarSpeakingResponse {
        if (USE_GRAMMAR_DB) return repoGrammar.getGrammarSpeaking(id)
        return api.getGrammarSpeaking(id)
    }

    suspend fun getGrammarTheoryById(id: Int): GrammarTheoryResponse {
        if (USE_GRAMMAR_DB) return repoGrammar.getGrammarTheoryById(id)
        return api.getGrammarTheoryById(id)
    }

    suspend fun getGrammarTheoryByIdAndProgramId(id: Int, programId: Int): GrammarTheoryResponse {
        if (USE_GRAMMAR_DB) return repoGrammar.getGrammarTheoryByIdAndProgramId(id, programId)
        return api.getGrammarTheoryByIdAndProgramId(id, programId)
    }

    suspend fun postGrammarTheoryProgress(id: Int): OkResponse {
        if (USE_GRAMMAR_DB) return repoGrammar.postGrammarTheoryProgress(id)
        return api.postGrammarTheoryProgress(id)
    }

    suspend fun getGrammarTheoryByAiContentId(id: Int): GrammarTheoryResponse {
        offlineGuard("getGrammarTheoryByAiContentId")
        return api.getGrammarTheoryByAiContentId(id)
    }

    /*****
     * Journey Module
     *****/

    suspend fun sendJourneyItemFeedback(data: JourneyItemFeedbackRequestData) {
        offlineGuard("sendJourneyItemFeedback")
        return api.sendJourneyItemFeedback(data)
    }

    suspend fun checkJourneyUpdates(unitId: Int, type: String, state: String): JourneyUpdates {
        offlineGuard("checkJourneyUpdates")
        return api.checkJourneyUpdates(unitId, type, state)
    }

    suspend fun sendNewJourneyItemFeedback(data: NewJourneyItemFeedbackRequestData) {
        offlineGuard("sendNewJourneyItemFeedback")
        return api.sendNewJourneyItemFeedback(data)
    }

    suspend fun getJourneysV2(): JourneyResponse {
        if (USE_SPEAK_DB) return repoSpeak.getJourneysV2()
        return api.getJourneysV2()
    }

    suspend fun saveJourneyV3ItemProgress(request: JourneyItemProgressRequest?): OkResponse {
        if (USE_SPEAK_DB) return repoSpeak.saveJourneyV3ItemProgress(request).also { markStreakDay() }
        return api.saveJourneyV3ItemProgress(request)
    }

    /**
     * Offline: completes the journey item when the practice opened from it was passed (the server does this
     * online). Returns true when the item is done.
     */
    suspend fun completeJourneyItemIfFinished(itemId: Int): Boolean {
        if (USE_SPEAK_DB) return repoSpeak.completeJourneyItemIfFinished(itemId)
        return false
    }

    suspend fun getJourneyFlowVersion(): JourneyFlowVersionResponse {
        if (USE_SPEAK_DB) return repoSpeak.getJourneyFlowVersion()
        return api.getJourneyFlowVersion()
    }

    suspend fun getJourneyWordsPracticeData(itemId: Int): WordsPracticeDataResponse {
        if (USE_SPEAK_DB) return repoSpeak.getJourneyWordsPracticeData(itemId)
        return api.getJourneyWordsPracticeData(itemId)
    }

    suspend fun getJourneyWordsToLearn(itemId: Int): WordsToLearnDataResponse {
        if (USE_SPEAK_DB) return repoSpeak.getJourneyWordsToLearn(itemId)
        return api.getJourneyWordsToLearn(itemId)
    }

    suspend fun saveJourneyWordsState(
        itemId: Int,
        request: JourneyWordsProgressRequest?
    ): OkResponse {
        if (USE_SPEAK_DB) return repoSpeak.saveJourneyWordsState(itemId, request).also { markStreakDay() }
        return api.saveJourneyWordsState(itemId, request)
    }

    suspend fun getJourneysV4(): JourneyResponseV4 {
        if (USE_SPEAK_DB) return repoSpeak.getJourneysV4()
        return api.getJourneysV4()
    }

    suspend fun getJourneyItemTypes(): JourneyItemTypesResponse {
        if (USE_SPEAK_DB) return repoSpeak.getJourneyItemTypes()
        return api.getJourneyItemTypes()
    }

    suspend fun saveJourneyItemType(data: JourneyItemTypeData?): OkResponse {
        if (USE_SPEAK_DB) return repoSpeak.saveJourneyItemType(data)
        return api.saveJourneyItemType(data)
    }

    suspend fun saveJourneyItemTypes(request: JourneySaveItemTypesRequest?): OkResponse {
        if (USE_SPEAK_DB) return repoSpeak.saveJourneyItemTypes(request)
        return api.saveJourneyItemTypes(request)
    }

    suspend fun getJourneysSections(): JourneySectionsResponse {
        if (USE_SPEAK_DB) return repoSpeak.getJourneysSections()
        return api.getJourneysSections()
    }

    suspend fun getJourneysV4(sectionId: Int): JourneyResponseV4 {
        if (USE_SPEAK_DB) return repoSpeak.getJourneysV4(sectionId)
        return api.getJourneysV4(sectionId)
    }

    /*****
     * Words Module
     *****/

    suspend fun prepareUnspeakable(): OkResponse {
        if (USE_WORDS_DB) return DbLog.call(DbLog.TAG_WORDS, "prepareUnspeakable") { repoWords.prepareUnspeakable() }
        return api.prepareUnspeakable()
    }

    suspend fun createWordsUserPack(request: WordsUserPackDataRequest): WordsUserPackDataResponse {
        if (USE_WORDS_DB) return DbLog.call(DbLog.TAG_WORDS, "createWordsUserPack", "request" to request) { repoWords.createWordsUserPack(request) }
        return api.createWordsUserPack(request)
    }

    suspend fun deleteCollection(packId: Int): OkResponse {
        if (USE_WORDS_DB) return DbLog.call(DbLog.TAG_WORDS, "deleteCollection", "packId" to packId) { repoWords.deleteCollection(packId) }
        return api.deleteCollection(packId)
    }

    suspend fun getWordsUpdateData(): WordsUpdateDataResponse {
        if (USE_WORDS_DB) return DbLog.call(DbLog.TAG_WORDS, "getWordsUpdateData") { repoWords.getWordsUpdateData() }
        return api.getWordsUpdateData()
    }

    suspend fun getBuiltInWordsPack(packId: Int, sortBy: String?): WordsBuiltInPackResponse {
        if (USE_WORDS_DB) return DbLog.call(DbLog.TAG_WORDS, "getBuiltInWordsPack", "packId" to packId, "sortBy" to sortBy) { repoWords.getBuiltInWordsPack(packId, sortBy) }
        return api.getBuiltInWordsPack(packId, sortBy)
    }

    suspend fun getCompletedWords(sortBy: String?): WordsCompletedPackResponse {
        if (USE_WORDS_DB) return DbLog.call(DbLog.TAG_WORDS, "getCompletedWords", "sortBy" to sortBy) { repoWords.getCompletedWords(sortBy) }
        return api.getCompletedWords(sortBy)
    }

    suspend fun getInProgressWords(sortBy: String?): WordsInProgressPackResponse {
        if (USE_WORDS_DB) return DbLog.call(DbLog.TAG_WORDS, "getInProgressWords", "sortBy" to sortBy) { repoWords.getInProgressWords(sortBy) }
        return api.getInProgressWords(sortBy)
    }

    suspend fun saveWordsPracticeResult(request: WordsPracticeResultRequest) {
        if (USE_WORDS_DB) return DbLog.call(DbLog.TAG_WORDS, "saveWordsPracticeResult", "request" to request) { repoWords.saveWordsPracticeResult(request) }.also { markStreakDay() }
        return api.saveWordsPracticeResult(request)
    }

    suspend fun retrieveWordsPracticeStatistics(request: WordsPracticeStatisticsRequest): WordsPracticeStatisticsResponse {
        if (USE_WORDS_DB) return DbLog.call(DbLog.TAG_WORDS, "retrieveWordsPracticeStatistics", "request" to request) { repoWords.retrieveWordsPracticeStatistics(request) }
        return api.retrieveWordsPracticeStatistics(request)
    }

    suspend fun updateWordsUserPack(
        packId: Int,
        request: WordsUserPackDataRequest?
    ): WordsUserPackDataResponse {
        if (USE_WORDS_DB) return DbLog.call(DbLog.TAG_WORDS, "updateWordsUserPack", "packId" to packId, "request" to request) { repoWords.updateWordsUserPack(packId, request) }
        return api.updateWordsUserPack(packId, request)
    }

    suspend fun saveDailyWordsCount(request: DailyWordsCountRequest) {
        if (USE_WORDS_DB) return DbLog.call(DbLog.TAG_WORDS, "saveDailyWordsCount", "request.unspeakableWordsCount" to request.unspeakableWordsCount) { repoWords.saveDailyWordsCount(request.unspeakableWordsCount) }
        return api.saveDailyWordsCount(request)
    }

    suspend fun addWordToCollection(packId: Int, request: AddWordToCollectionRequest): OkResponse {
        if (USE_WORDS_DB) return DbLog.call(DbLog.TAG_WORDS, "addWordToCollection", "packId" to packId, "request.wordId" to request.wordId) { repoWords.addWordToCollection(packId, request.wordId) }
        return api.addWordToCollection(packId, request)
    }

    suspend fun deleteWordFromCollection(packId: Int, wordId: Int): OkResponse {
        if (USE_WORDS_DB) return DbLog.call(DbLog.TAG_WORDS, "deleteWordFromCollection", "packId" to packId, "wordId" to wordId) { repoWords.deleteWordFromCollection(packId, wordId) }
        return api.deleteWordFromCollection(packId, wordId)
    }

    suspend fun deleteWordFromFavorites(wordId: Int): OkResponse {
        if (USE_WORDS_DB) return DbLog.call(DbLog.TAG_WORDS, "deleteWordFromFavorites", "wordId" to wordId) { repoWords.deleteWordFromFavorites(wordId) }
        return api.deleteWordFromFavorites(wordId)
    }

    suspend fun getWordsCollectionsData(): WordsCollectionsDataResponse {
        if (USE_WORDS_DB) return DbLog.call(DbLog.TAG_WORDS, "getWordsCollectionsData") { repoWords.getWordsCollectionsData() }
        return api.getWordsCollectionsData()
    }

    suspend fun getUserWordsPack(packId: Int, sortBy: String?): WordsUserPackResponse {
        if (USE_WORDS_DB) return DbLog.call(DbLog.TAG_WORDS, "getUserWordsPack", "packId" to packId, "sortBy" to sortBy) { repoWords.getUserWordsPack(packId, sortBy) }
        return api.getUserWordsPack(packId, sortBy)
    }

    suspend fun getFavoriteWordsPack(sortBy: String?): WordsUserPackResponse {
        if (USE_WORDS_DB) return DbLog.call(DbLog.TAG_WORDS, "getFavoriteWordsPack", "sortBy" to sortBy) { repoWords.getFavoriteWordsPack(sortBy) }
        return api.getFavoriteWordsPack(sortBy)
    }

    suspend fun getWordsToLearn(
        userWordFromWidget: Int,
        abTestState: String?
    ): WordsToLearnDataResponse {
        if (USE_WORDS_DB) return DbLog.call(DbLog.TAG_WORDS, "getWordsToLearn", "userWordFromWidget" to userWordFromWidget, "abTestState" to abTestState) { repoWords.getWordsToLearn(userWordFromWidget, abTestState) }
        return api.getWordsToLearn(userWordFromWidget, abTestState)
    }

    suspend fun saveSelectedWords(request: SelectWordsRequest) {
        if (USE_WORDS_DB) return DbLog.call(DbLog.TAG_WORDS, "saveSelectedWords", "request" to request) { repoWords.saveSelectedWords(request) }
        return api.saveSelectedWords(request)
    }

    suspend fun getWordsData(): WordsDataResponse {
        if (USE_WORDS_DB) return DbLog.call(DbLog.TAG_WORDS, "getWordsData") { repoWords.getWordsData() }
        return api.getWordsData()
    }

    suspend fun startWordsPractice(request: WordsPracticeRequest?): WordsPracticeDataResponse {
        if (USE_WORDS_DB) return DbLog.call(DbLog.TAG_WORDS, "startWordsPractice", "request" to request) { repoWords.startWordsPractice(request) }
        return api.startWordsPractice(request)
    }

    /*****
     * Favorites Module
     *****/

    suspend fun addWordToFavorites(id: Int): OkResponse {
        if (USE_WORDS_DB) return DbLog.call(DbLog.TAG_WORDS, "addWordToFavorites", "id" to id) { repoWords.addWordToFavorites(id) }
        return api.addWordToFavorites(id)
    }

    suspend fun sentenceToWords(request: SentenceToWordsRequest?): SentenceToWordsResponse {
        offlineGuard("sentenceToWords")
        return api.sentenceToWords(request)
    }

    /*****
     * Study Buddy Module
     *****/

    suspend fun getStudyBuddyLanguages(): SupportedLanguagesResponse {
        if (USE_APP_STATE_DB) return DbLog.call(DbLog.TAG_APP_STATE, "getStudyBuddyLanguages") {
            repoAppState.cacheThrough("study_buddy_languages", SupportedLanguagesResponse::class.java,
                { SupportedLanguagesResponse(emptyList()) }) { api.getStudyBuddyLanguages() }
        }
        return api.getStudyBuddyLanguages()
    }

    suspend fun getStudyBuddyData(collaborative: Int): StudyBuddyDataResponse {
        offlineGuard("getStudyBuddyData")
        return api.getStudyBuddyData(collaborative)
    }

    suspend fun notifyStudyBuddyFinished() {
        offlineGuard("notifyStudyBuddyFinished")
        return api.notifyStudyBuddyFinished()
    }

    suspend fun getStudyBuddyIsAvailable(): StudyBuddyIsAvailableResponse {
        // Study buddy = live matching with other users: needs the server, unavailable when it can't be reached.
        if (USE_APP_STATE_DB) return DbLog.call(DbLog.TAG_APP_STATE, "getStudyBuddyIsAvailable") {
            try { offlineGuard("getStudyBuddyIsAvailable"); api.getStudyBuddyIsAvailable() } catch (e: Exception) { StudyBuddyIsAvailableResponse(false) }
        }
        return api.getStudyBuddyIsAvailable()
    }

    suspend fun saveStudyBuddyPhraseStatistics(request: StudyBuddyPhraseStatisticsRequest) {
        offlineGuard("saveStudyBuddyPhraseStatistics")
        return api.saveStudyBuddyPhraseStatistics(request)
    }

    suspend fun getStudyBuddyVoiceOvers(): StudyBuddyVoiceOversResponse {
        offlineGuard("getStudyBuddyVoiceOvers")
        return api.getStudyBuddyVoiceOvers()
    }

    /*****
     * Watch Module
     *****/

    suspend fun getWatchPackById(packId: Int): WatchPackData {
        offlineGuard("getWatchPackById")
        return api.getWatchPackById(packId)
    }

    suspend fun getWatchVideo(videoId: Int): TipsData {
        offlineGuard("getWatchVideo")
        // TODO: watch videos come from the API's watch packs; their ids are not episode ids,
        //  so repoSpeak.getEpisodeTips(videoId) would return the wrong tips. Keep the API until a watch table exists.
        return api.getWatchVideo(videoId)
    }

    suspend fun saveWatchVideoProgress(data: WatchVideoProgressRequestData) {
        offlineGuard("saveWatchVideoProgress")
        return api.saveWatchVideoProgress(data)
    }

    suspend fun getWatchPacks(): WatchPacksData {
        if (USE_APP_STATE_DB) return DbLog.call(DbLog.TAG_APP_STATE, "getWatchPacks") {
            repoAppState.cacheThrough("watch_packs", WatchPacksData::class.java,
                { WatchPacksData("", false, emptyList(), emptyList(), emptyList(), 0) }) { api.getWatchPacks() }
        }
        return api.getWatchPacks()
    }

    /*****
     * Youtube Module
     *****/

    suspend fun getYoutubeVideos(): YoutubeVideoData {
        offlineGuard("getYoutubeVideos")
        return api.getYoutubeVideos()
    }

    /*****
     * Widgets Module
     *****/

    suspend fun getDailyWordsWidgetData(): DailyWordsWidgetDataResponse {
        if (USE_MAIN_DB) return DbLog.call(DbLog.TAG_WORDS, "getDailyWordsWidgetData") { repoWords.getDailyWordsWidgetData() }
        return api.getDailyWordsWidgetData()
    }

    /*****
     * Notifications Module
     *****/

    suspend fun getNotificationInfo(): NotificationInfo {
        offlineGuard("getNotificationInfo")
        return api.getNotificationInfo()
    }

    suspend fun registerFcmToken(data: FcmTokenData?): OkResponse {
        offlineGuard("registerFcmToken")
        return api.registerFcmToken(data)
    }

    /*****
     * Feedback Module
     *****/

    suspend fun sendChatFeedback(data: ChatFeedbackRequestData) {
        offlineGuard("sendChatFeedback")
        return api.sendChatFeedback(data)
    }

    suspend fun sendCourseFeedback(data: CourseFeedbackRequestData) {
        offlineGuard("sendCourseFeedback")
        return api.sendCourseFeedback(data)
    }

    suspend fun sendEpisodeFeedback(data: EpisodeFeedbackRequestData) {
        offlineGuard("sendEpisodeFeedback")
        return api.sendEpisodeFeedback(data)
    }

    suspend fun sendUniversalFeedback(data: UniversalFeedbackRequestData) {
        offlineGuard("sendUniversalFeedback")
        return api.sendUniversalFeedback(data)
    }

    suspend fun sendUnspeakableItemFeedback(data: UnspeakableItemFeedbackRequestData) {
        offlineGuard("sendUnspeakableItemFeedback")
        return api.sendUnspeakableItemFeedback(data)
    }

    /*****
     * Issues Module
     *****/

    suspend fun sendIssue(data: IssueRequestData) {
        offlineGuard("sendIssue")
        return api.sendIssue(data)
    }

    /*****
     * FAQ Module
     *****/

    suspend fun getFaq(): FaqResponse {
        offlineGuard("getFaq")
        return api.getFaq()
    }

    /*****
     * Inbox Module
     *****/

    suspend fun getInbox(): InboxResponseData {
        offlineGuard("getInbox")
        return api.getInbox()
    }

    /*****
     * Recent Module
     *****/

    suspend fun getRecent(): RecentData {
        offlineGuard("getRecent")
        return api.getRecent()
    }


    /****
     * My backend logic
     * */
    private val mutex = Mutex()
    suspend fun actionStart() {
        if (mutex.isLocked) {
            Log.e(TAG, "already working. ignore this event")
            return
        }
        mutex.withLock {
            Log.e(TAG, "actionStart: ~~~~~  STARTED ~~~~~")
//            saveGrammar()
//            saveSpeak()
//            savePronunciation()
//            saveAllPhrasePacks()
//            saveEpisodes()
//            saveJourneys()
//            saveWords()
//            saveWordsAndSentenceByPackId()

            // repeat 1000 times to get words.
//            repeat(3000) { index ->
//                saveWordsData()
//                Log.e(TAG, "Saved ${index + 1}/1000")
//            }
//            repeat(1000) { index ->
//                saveInProgressWordsPack()
//                Log.e(TAG, "In Progress ${index + 1}/1000")
//            }
//            repeat(2) { index ->
//                saveCompletedWordsPack()
//                Log.e(TAG, "Completed ${index + 1}/2")
//            }
//            saveInProgressWordsPack()
//            saveCompletedWordsPack()
//            createCategory()
////            saveWatchVideo()
//            checkEnglishLevelApis()      // switches the server account level while it runs
//            checkLevelMissingContent()

            Log.e(TAG, "actionStart: ~~~~~  ENDED ~~~~~")
        }
    }

    /**
     * Dev capture: what the server returns for each English level (BEGINNER / INTERMEDIATE / ADVANCED).
     * For every level: POST users_preferences/levels, then the raw JSON of the level dependent APIs
     * is written to <db dir>/level_check/<LEVEL>/<name>.json. The original level is restored at the end.
     *
     * Level specs (modules/englishlevel/model/EnglishLevelDetails.kt):
     *  AI chats, Pronunciation phrases, Words exercises, Pronunciation after Episodes, Guided Speaking.
     */
    suspend fun checkEnglishLevelApis() {
        val root = File(File(db.openHelper.writableDatabase.path!!).parentFile, "level_check")
        // Resumable: already saved <name>.json files are reused, only missing / failed ones are fetched again.
        root.mkdirs()
        val originalFile = File(root, "original_level.txt")
        val original = originalFile.takeIf { it.exists() }?.readText()?.trim()
            ?: runCatching { api.getUsersLevel().level }.getOrNull()?.also { originalFile.writeText(it) }
        Log.e(TAG, "checkEnglishLevelApis: original level = $original, output = ${root.absolutePath}")

        suspend fun <T> retry(block: suspend () -> T): T {
            var last: Exception? = null
            repeat(3) { attempt ->
                try { return block() } catch (e: Exception) { last = e; kotlinx.coroutines.delay(3000L * (attempt + 1)) }
            }
            throw last!!
        }

        suspend fun save(dir: File, name: String, url: String): com.google.gson.JsonElement? {
            val file = File(dir, "$name.json")
            val errorFile = File(dir, "$name.error.txt")
            if (file.exists()) return runCatching { com.google.gson.JsonParser.parseString(file.readText()) }.getOrNull()
            return try {
                val text = retry { api.rawGet(url).string() }
                file.writeText(text)
                errorFile.delete()
                com.google.gson.JsonParser.parseString(text)
            } catch (e: Exception) {
                errorFile.writeText("$url\n${e.javaClass.simpleName}: ${e.message}")
                Log.e(TAG, "checkEnglishLevelApis: $url failed (${e.message})")
                null
            }
        }

        /** every journey item object: {"id", "item_id", "type", ...} */
        fun journeyItems(json: com.google.gson.JsonElement?, out: MutableList<com.google.gson.JsonObject>) {
            when {
                json == null || json.isJsonNull -> Unit
                json.isJsonArray -> json.asJsonArray.forEach { journeyItems(it, out) }
                json.isJsonObject -> {
                    val obj = json.asJsonObject
                    if (obj.has("item_id") && obj.has("type") && obj.has("id")) out += obj
                    obj.entrySet().forEach { journeyItems(it.value, out) }
                }
            }
        }

        try {
            for (level in listOf("BEGINNER", "INTERMEDIATE", "ADVANCED")) {
                val dir = File(root, level).apply { mkdirs() }
                val complete = File(dir, "complete.txt")
                if (complete.exists() && dir.listFiles { f -> f.name.endsWith(".error.txt") }.isNullOrEmpty()) {
                    Log.e(TAG, "checkEnglishLevelApis: $level already captured, skipped")
                    continue
                }
                // The server answers by the user's level, so a level is captured only when switching succeeded.
                if (runCatching { retry { api.saveUsersLevel(UsersLevelRequest(level)) } }.isFailure) {
                    Log.e(TAG, "checkEnglishLevelApis: $level - could not switch level, skipped")
                    continue
                }
                save(dir, "users_level", "/api/v1/users_preferences/levels")

                // Journey (AI chats / guided speaking / episodes with pronunciation in the journey items)
                save(dir, "journey_flow_version", "/api/v3/journeys/flow_version")
                save(dir, "journey_item_types", "/api/v4/journeys/disabled")
                val sections = save(dir, "journey_sections", "/api/v4/journeys/sections")
                save(dir, "journey_current", "/api/v4/journeys")
                val items = mutableListOf<com.google.gson.JsonObject>()
                sections?.asJsonObject?.getAsJsonArray("journey_sections")?.forEach { section ->
                    val id = section.asJsonObject.get("id").asInt
                    journeyItems(save(dir, "journey_section_$id", "/api/v4/journeys/$id"), items)
                }

                // Speak tab
                save(dir, "speaks", "/api/v3/speaks")
                save(dir, "speaks_ai_chats", "/api/v2/speaks/ai_chats")
                save(dir, "free_speaking_program", "/api/v1/free_speaking/program")
                save(dir, "speaks_experiences", "/api/v1/speaks/experiences")
                save(dir, "chats", "/api/v1/chats")

                // Pronunciation phrases of every pack
                val packs = save(dir, "speaks_pronunciation", "/api/v1/speaks/pronunciation")
                packs?.asJsonObject?.getAsJsonArray("pronunciation")?.forEach { pack ->
                    val id = pack.asJsonObject.get("id").asInt
                    save(dir, "phrases_pack_$id", "/api/v1/phrases_packs/$id/SPEAK")
                }

                // Episodes: pronunciation phrases after the episode (first 5 journey episodes)
                items.filter { it.get("type").asString == "EPISODE" }.distinctBy { it.get("item_id").asInt }.take(5)
                    .forEach { save(dir, "episode_phrases_${it.get("item_id").asInt}", "/api/v1/episodes_phrases/${it.get("item_id").asInt}") }

                // Words: main data + the exercises of the first 3 journey words items (GET, no progress saved)
                save(dir, "unspeakable_data", "/api/v3/get_unspeakable_data")
                items.filter { it.get("type").asString.contains("WORD") }.take(3)
                    .forEach { save(dir, "journey_words_${it.get("id").asInt}", "/api/v3/journeys/words/${it.get("id").asInt}") }

                complete.writeText(level)
                val errors = dir.listFiles { f -> f.name.endsWith(".error.txt") }?.size ?: 0
                Log.e(TAG, "checkEnglishLevelApis: $level done - ${dir.listFiles()?.size} files, ${items.size} journey items, $errors errors")
            }
        } finally {
            val restored = original != null &&
                runCatching { retry { api.saveUsersLevel(UsersLevelRequest(original)) } }.isSuccess
            Log.e(TAG, "checkEnglishLevelApis: level restored to $original = $restored")
        }
    }

    /**
     * Dev capture: content referenced by the level journeys that the local DB does not have yet
     * (journey phrase packs and free speaking topics). Written to <db dir>/level_check/MISSING/.
     */
    suspend fun checkLevelMissingContent() {
        val dir = File(File(File(db.openHelper.writableDatabase.path!!).parentFile, "level_check"), "MISSING")
            .apply { mkdirs() }
        suspend fun save(name: String, url: String) {
            val file = File(dir, "$name.json")
            if (file.exists()) return
            for (attempt in 1..3) {
                try {
                    file.writeText(api.rawGet(url).string())
                    File(dir, "$name.error.txt").delete()
                    return
                } catch (e: Exception) {
                    if (attempt == 3) {
                        File(dir, "$name.error.txt").writeText("$url\n${e.javaClass.simpleName}: ${e.message}")
                        Log.e(TAG, "checkLevelMissingContent: $url failed (${e.message})")
                    } else kotlinx.coroutines.delay(3000L * attempt)
                }
            }
        }
        // journey phrase packs of INTERMEDIATE (452..491) and ADVANCED (427..451)
        (427..491).forEach { save("journey_phrases_pack_$it", "/api/v1/phrases_packs/$it/JOURNEY") }
        // journey free speaking topics
        listOf(261, 262, 263, 264, 301, 321).forEach { save("free_speaking_$it", "/api/v6/free_speaking/$it?is_user=0") }
        val errors = dir.listFiles { f -> f.name.endsWith(".error.txt") }?.size ?: 0
        Log.e(TAG, "checkLevelMissingContent: done - ${dir.listFiles()?.size} files, $errors errors")
    }

    /**
     * Saves the Watch tab content from the API into the DB (watch_* tables).
     * Only information is saved: video / image fields keep the server URLs, nothing is downloaded.
     *
     *  GET /api/v2/watch_packs            -> watch_pack_info, watch_recommended_video_info
     *  GET /api/v1/watch_packs/{packId}   -> watch_pack_video_map, watch_video_info (all videos of the pack)
     *  GET /api/v1/watch_videos/{videoId} -> watch_video_info (header), watch_tip_info, watch_segment_info
     *  GET /api/v1/youtube_videos         -> watch_youtube_video_info
     *
     * Existing watch rows are replaced, so it can be run again to refresh the content.
     */
    suspend fun saveWatchVideo() {
        val dao = db.watchDataDao()
        val gson = Gson()
        Log.e(TAG, "saveWatchVideo: started")

        dao.clearPacks(); dao.clearPackVideoMaps(); dao.clearVideos(); dao.clearRecommendedVideos()
        dao.clearTips(); dao.clearSegments(); dao.clearYoutubeVideos()

        val watchPacks = api.getWatchPacks()

        // 1. packs
        dao.savePacks(watchPacks.watchPacks.mapIndexed { index, pack ->
            WatchPackInfo(
                id = pack.id,
                title = pack.title,
                coverShape = pack.coverShape,
                isWholeCollection = pack.isWholeCollection,
                totalCount = pack.totalCount,
                meta = pack.meta,
                position = index,
            )
        })

        // 2. recommended videos (top carousel)
        dao.saveRecommendedVideos(watchPacks.recommendedVideos.mapIndexed { index, video ->
            WatchRecommendedVideoInfo(
                videoId = video.id,
                position = index,
                name = video.name,
                coverVideo = video.coverVideo,
                coverImage = video.coverImage,
                packId = video.pack?.id,
                packTitle = video.pack?.title,
                available = video.available,
            )
        })

        // 3. all videos of every pack (the v2 list can be shortened, the pack endpoint has all items)
        val previews = LinkedHashMap<Int, WatchVideoPreview>()
        watchPacks.watchPacks.forEach { pack ->
            val items = try {
                api.getWatchPackById(pack.id).items
            } catch (e: Exception) {
                Log.e(TAG, "saveWatchVideo: pack ${pack.id} failed (${e.message}), using the short list")
                pack.items
            }
            dao.savePackVideoMaps(items.mapIndexed { index, item -> WatchPackVideoMap(pack.id, item.id, index) })
            items.forEach { previews.putIfAbsent(it.id, it) }
            Log.e(TAG, "saveWatchVideo: pack ${pack.id} '${pack.title}' -> ${items.size} videos")
        }
        // recommended videos that are not in any pack
        watchPacks.recommendedVideos.filter { it.id !in previews }.forEach { video ->
            previews[video.id] = WatchVideoPreview(video.id, video.name, video.coverImage, 0f, "", video.available)
        }

        // 4. video details: clips + subtitle segments
        var failed = 0
        previews.values.forEachIndexed { index, preview ->
            val details = try {
                api.getWatchVideo(preview.id)
            } catch (e: Exception) {
                failed++
                Log.e(TAG, "saveWatchVideo: video ${preview.id} details failed (${e.message})")
                null
            }
            dao.saveVideo(
                WatchVideoInfo(
                    id = preview.id,
                    name = preview.name,
                    coverImage = preview.coverImage,
                    duration = preview.duration,
                    available = preview.available,
                    episodeName = details?.episodeName,
                    nextVideoId = details?.nextVideo?.id,
                    nextVideoName = details?.nextVideo?.name,
                    nextVideoPackTitle = details?.nextVideo?.packTitle,
                    nextVideoCoverImage = details?.nextVideo?.coverImage,
                )
            )
            details?.tips?.let { tips ->
                dao.saveTips(tips.mapIndexed { tipIndex, tip ->
                    WatchTipInfo(
                        id = tip.id,
                        videoId = preview.id,
                        position = tipIndex,
                        name = tip.name,
                        duration = tip.duration,
                        video = tip.video,
                    )
                })
                dao.saveSegments(tips.flatMap { tip ->
                    tip.timeline.map { segment ->
                        WatchSegmentInfo(
                            id = segment.id,
                            tipId = tip.id,
                            startTime = segment.startTime,
                            endTime = segment.endTime,
                            recognition = segment.recognition,
                            position = segment.position,
                            subtitlesSource = segment.subtitlesSource,
                            subtitlesAudio = segment.subtitlesAudio,
                            wizardId = segment.wizardID,
                            subtitlesTarget = segment.subtitlesTarget,
                            hiddenWords = segment.hiddenWords?.let(gson::toJson),
                            listenAndSpeak = segment.listenAndSpeak?.let(gson::toJson),
                            pronunciationId = segment.pronunciation?.id,
                            pronunciationText = segment.pronunciation?.text,
                            pronunciationTranscription = segment.pronunciation?.transcription,
                            alignedText = segment.alignedText?.let(gson::toJson),
                        )
                    }
                })
            }
            Log.e(TAG, "saveWatchVideo: video ${index + 1}/${previews.size} id=${preview.id} '${preview.name}' clips=${details?.tips?.size ?: 0}")
        }

        // 5. YouTube list
        val youtube = try {
            api.getYoutubeVideos().data
        } catch (e: Exception) {
            Log.e(TAG, "saveWatchVideo: youtube_videos failed (${e.message}), using the watch_packs list")
            watchPacks.youtubeVideos
        }
        dao.saveYoutubeVideos(youtube.map { WatchYoutubeVideoInfo(it.videoId, it.position, it.image) })

        Log.e(TAG, "saveWatchVideo: finished - ${dao.summary()}, $failed video details failed")
    }

//    suspend fun createCategory() {
//        val repo = repoWords
//        val request = WordsUserPackDataRequest(
//            emoji = "😊",
//            title = "test2"
//        )
//        val wordsIds = repo.getSmallestSentenceIds()
//        wordsIds.forEach { wordId ->
//            api.addWordToCollection(response.categoryId, AddWordToCollectionRequest(wordId = wordId))
//        }
//        val response = api.createWordsUserPack(request)
//        var collectionResponse =
//
//        collectionResponse =
//            api.addWordToCollection(response.categoryId, AddWordToCollectionRequest(wordId = 6330))
//        collectionResponse =
//            api.addWordToCollection(response.categoryId, AddWordToCollectionRequest(wordId = 6331))
//        collectionResponse =
//            api.addWordToCollection(response.categoryId, AddWordToCollectionRequest(wordId = 6332))
//    }

    suspend fun saveGrammar() {
        val repo = repoGrammar
        repo.initGrammarCefrLevel()

        val lang = api.getSelectedLanguages()
        val top = api.getGrammarProgram()

        top.data.forEach { level ->
            level.data.forEach { program ->
                GrammarProgram(
                    id = program.id,
                    name = program.name,
                    cefrLevel = program.cefrLevel,
                    position = program.position,
                    published = program.published,
                    locked = false
                ) // locked = program.locked)
                    .also { repo.saveProgram(it) }

                program.items.forEach { item ->
                    repo.saveProgramPractice(
                        GrammarProgramPractice(
                            programId = program.id,
                            exerciseId = item.id,
                            exerciseType = item.type,
                            state = item.state
                        )
                    )
                }

                program.items.forEach { item ->
                    when (item.type) {
                        GrammarExerciseType.TOPIC -> {
                            val topic = api.getGrammarTopic(item.id, program.id)
                            repo.saveTopic(GrammarTopic(item.id, topic.theoryId))

                            topic.data.forEach { exercise ->
                                if (exercise.type == "FILL_IN_BLANKS") {
                                    repo.saveTopicPracticeItem(
                                        GrammarTopicExerciseItem(
                                            exercise.id,
                                            item.id,
                                            exercise.name
                                        )
                                    )
                                    val optionWords =
                                        exercise.data?.options?.toMutableList()?.apply {
                                            sortBy { it.id != exercise.data.correctId }
                                        }
                                    repo.saveTopicPracticeItemData(
                                        GrammarTopicExerciseItemData(
                                            exercise.id,
                                            exercise.data?.sentence ?: "",
                                            optionWords?.joinToString("|") { it.word } ?: ""
                                        )
                                    )
                                } else {
                                    Log.e(
                                        TAG,
                                        "saveGrammar(GrammarExerciseType.TOPIC): exercise type is unexpected - ${exercise.type}"
                                    )
                                }
                            }

                            if (topic.repeatData != null) {
                                Log.e(
                                    TAG,
                                    "saveGrammar(GrammarExerciseType.TOPIC): repeatData is not null, ${topic.repeatData.size}"
                                )
                            }

                            topic.nextPractice?.let { next ->
                                val currentPractice =
                                    repo.getProgramPractice(program.id, item.id, item.type)
                                val nextPractice =
                                    repo.getProgramPractice(next.programId, next.id, next.type)
                                if (currentPractice != null && nextPractice != null) {
                                    repo.updateNextProgramPractice(
                                        currentPractice.id,
                                        nextPractice.id
                                    )
                                }
                            }
                        }

                        GrammarExerciseType.SPEAKING -> {
                            val speaking = api.getGrammarSpeaking(item.id, program.id)
                            repo.saveSpeak(speaking.toEntity())

                            speaking.phrases.forEach { phrase ->
                                repo.saveSpeakPhraseInfo(phrase.toEntity(speaking.id))
                                repo.saveSpeakPhraseContent(phrase.content.toEntity(phrase.id))
                            }
                            speaking.next?.also { phrase ->
                                repo.saveSpeakPhraseInfo(phrase.toEntity(speaking.id))
                                repo.saveSpeakPhraseContent(phrase.content.toEntity(phrase.id))

                                var nextPractice = phrase
                                while (true) {
                                    val request = GrammarSpeakingProgressRequest(
                                        nextPractice.content.englishSentence,
                                        100
                                    )
                                    val resp =
                                        api.postGrammarSpeakingProgress(nextPractice.id, request)

                                    nextPractice = resp.nextAnswer ?: break

                                    repo.saveSpeakPhraseInfo(nextPractice.toEntity(speaking.id))
                                    repo.saveSpeakPhraseContent(
                                        nextPractice.content.toEntity(
                                            nextPractice.id
                                        )
                                    )
                                }
                            }
                            speaking.nextPractice?.let { next ->
                                val currentPractice =
                                    repo.getProgramPractice(program.id, item.id, item.type)
                                val nextPractice =
                                    repo.getProgramPractice(next.programId, next.id, next.type)
                                if (currentPractice != null && nextPractice != null) {
                                    repo.updateNextProgramPractice(
                                        currentPractice.id,
                                        nextPractice.id
                                    )
                                }
                            }
                        }

                        GrammarExerciseType.THEORY -> {
                            val theory = api.getGrammarTheoryByIdAndProgramId(item.id, program.id)
                            repo.saveTheory(GrammarTheory(theory.id))
                            val isKo = lang.secondLanguage?.id == 82
                            if (isKo) repo.updateTheory(theory.id, data = theory.data)
                            else repo.updateTheory(theory.id, dataEn = theory.data)

                            theory.nextPractice?.let { next ->
                                val currentPractice =
                                    repo.getProgramPractice(program.id, item.id, item.type)
                                val nextPractice =
                                    repo.getProgramPractice(next.programId, next.id, next.type)
                                if (currentPractice != null && nextPractice != null) {
                                    repo.updateNextProgramPractice(
                                        currentPractice.id,
                                        nextPractice.id
                                    )
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    suspend fun saveSpeak() {
        saveFreeSpeaking()
        saveChat()
    }

    suspend fun saveFreeSpeaking() {
        val repo = repoSpeak
        val fsProgram = api.getFreeSpeakingProgram()
        fsProgram.data.forEach { section ->
            FreeSpeakingProgramSectionInfo(
                id = section.id,
                name = section.name,
                image = section.image,
                smallImage = section.smallImage
            ).also { repo.saveFreeSpeakingProgramSectionInfo(it) }

            section.items.forEachIndexed { index, item ->
                val map = repo.getFreeSpeakingItemMap(item.id) ?: FreeSpeakingItemMap(item.id)
                repo.saveFreeSpeakingItemMap(map.copy(sectionId = section.id, sectionPos = index))
                repo.saveFreeSpeakingItem(item.toEntity())
            }
        }

        val fsTopic = api.getFreeSpeakingByTopics()
        fsTopic.categories.forEach { category ->
            FreeSpeakingCategoryInfo.fromModel(category)
                .also { repo.saveFreeSpeakingCategoryInfo(it) }
            category.topics.forEachIndexed { index, item ->
                val map = repo.getFreeSpeakingItemMap(item.id) ?: FreeSpeakingItemMap(item.id)
                repo.saveFreeSpeakingItemMap(
                    map.copy(
                        topicId = category.id,
                        topicPos = category.position
                    )
                )
                val itemInfo = repo.getFreeSpeakingItem(item.id)
                if (itemInfo == null) {
                    Log.e(TAG, "**** added item info: item.id=${item.id} from category")
                    repo.saveFreeSpeakingItem(item.toEntity())
                }
            }
        }

        val allIds = repo.getAllFreeSpeakingItems().map { it.id }
        (1..260).forEach { item ->
            val details = api.getFreeSpeakingChatDetails(item, 0)
            if (allIds.contains(item)) {
                repo.updateFreeSpeakingItemInfo(
                    item,
                    details.maxUsersPhraseCount ?: -1,
                    details.voiceType ?: ""
                )
            } else {
                val map = repo.getFreeSpeakingItemMap(item) ?: FreeSpeakingItemMap(item)
                repo.saveFreeSpeakingItemMap(map)
                repo.saveFreeSpeakingItem(
                    FreeSpeakingItemInfo(
                        id = item,
                        image = details.image,
                        smallImage = details.smallImage,
                        smallestImage = details.smallestImage,
                        description = details.description,
                        maxUsersPhraseCount = details.maxUsersPhraseCount,
                        goalsCount = details.totalTasks,
                        voiceType = details.voiceType,
                    )
                )
            }
            if (details.messages.size > 1) {
                Log.e(TAG, "saveSpeak: already progressing chat - ID: $item")
            }
            repo.saveFreeSpeakingTempAiTask(
                PrivateFreeSpeakingTempAiTask(
                    itemId = item,
                    aiMessage = details.messages[0].message,
                    aiTask = details.task,
                    msgPos = 0,
                    isUserPhrase = false
                )
            )
        }
    }

    suspend fun saveChat() {
        val repo = repoSpeak
        val chats = api.getReadingChats()

        val audioFile = File("/data/local/tmp/empty.wav")

        chats.data.forEachIndexed { partnerOrder, partner ->
            ReadingChatPartnerInfo(
                id = partner.id,
                name = partner.name,
                description = partner.description,
                cover = partner.cover,
                position = partnerOrder,
            ).also { repo.saveChatPartnerInfo(it) }

            partner.chats.forEachIndexed { chatOrder, chat ->
                ChatDifficulty.entries.forEach { level ->
                    val data = api.getChatDetails(chat.id, level.name)

                    repo.saveChatDetails(
                        ReadingChat(
                            id = data.id,
                            partnerId = partner.id,
                            position = chatOrder,
                            title = data.title,
                            cover = chat.cover,
                            preview = chat.preview,
                            previewFirstFrame = chat.previewFirstFrame,
                            theme = data.theme,
                        )
                    )
                    if (data.phrases.size > 1) {
                        Log.e(TAG, "saveChat: already progressing chat. so ignored it: ${data.id}")
                    } else {
                        val phrase = data.phrases[0]
                        var phrasePos = 0
                        savePhraseForChat(level.name, chat.id, phrasePos++, phrase)
                        data.next?.let {
                            savePhraseForChat(
                                level.name,
                                chat.id,
                                phrasePos++,
                                data.next
                            )
                        }

                        var nextPhrase = data.next
                        while (nextPhrase != null) {
                            val textPlain = "text/plain".toMediaType()

                            val audioPart = MultipartBody.Part.createFormData(
                                "audio",
                                "recognized_phrase_${chat.id}.wav",
                                audioFile.asRequestBody("audio/*".toMediaType()),
                            )

                            val response = api.saveChatPhraseProgress(
                                phraseId = nextPhrase.id,
                                chatDifficulty = level.name,
                                audioPart = audioPart,
                                videoPart = null,
                                previewPart = null,
                                intonationPart = null,
                                paramsMap = mutableMapOf(
                                    "recognized_string" to nextPhrase.content.textSource!!.toRequestBody(
                                        textPlain
                                    ),
                                    "quality" to 100.0f.toString().toRequestBody(textPlain)
                                )
                            )
                            if (response.completed)
                                nextPhrase = null
                            else {
                                response.nextPhrases?.getOrNull(0)?.let {
                                    savePhraseForChat(
                                        level.name,
                                        chat.id,
                                        phrasePos++,
                                        it
                                    )
                                }
                                response.nextAnswer?.let {
                                    savePhraseForChat(
                                        level.name,
                                        chat.id,
                                        phrasePos++,
                                        it
                                    )
                                }
                                nextPhrase = response.nextAnswer
                            }
                        }
                    }
                }
            }
        }
    }

    suspend fun saveEpisodes() {
        val repo = repoSpeak
        val data = api.getCourses()
        data.courses.forEach { course ->
//            if (course.id == 13 || course.id == 9 || course.id == 3 || course.id == 11 || course.id == 8) {
            repo.saveCourse(
                Courses(
                    id = course.id,
                    titleImage = course.titleImage ?: "",
                    episodeCounts = course.episodesCount,
                    coverImage = course.coverImage,
//                    lastActivityDate = Date             Need to update when make an activity
                )
            )
            val courseData = api.getCourse(course.id)
            val courseDataInfo = CourseDataInfo(
                courseId = courseData.id,
                title = courseData.title,
                description = courseData.description,
                englishLevel = courseData.englishLevel,
                background = courseData.background,
                background_136_192 = courseData.background_136_192,
                courseCoverImage_136_192 = courseData.courseCoverImage_136_192,
                courseStatsAdvancedVocabulary = courseData.courseStatsAdvancedVocabulary,
                courseStatsIdioms = courseData.courseStatsIdioms,
                courseStatsPhrasalVerbs = courseData.courseStatsPhrasalVerbs,
                courseStatsSlang = courseData.courseStatsSlang,
                courseStatsTotalWords = courseData.courseStatsTotalWords,
                overviewCoverImage_375_280 = courseData.overviewCoverImage_375_280,
                overviewTitleImage_280_120 = courseData.overviewTitleImage_280_120,
                courseTitleImage_190_80 = courseData.courseTitleImage_190_80,
                hasOscar = courseData.hasOscar,
                nextEpisodePosition = courseData.nextEpisodePosition,
                shareImage = courseData.shareImage,
            )
            repo.saveCourseDataInfo(courseDataInfo)

            courseData.benefits.forEach { data ->
                val benefit = Benefits(
                    id = data.id,
                    courseId = course.id,
                    image = data.image,
                    description = data.description,
                )
                repoSpeak.saveBenefits(benefit)
            }

            courseData.episodes.forEach { data ->
                val episodeInfo = EpisodeInfo(
                    id = data.id,
                    courseId = course.id,
                    name = data.name,
                    duration = data.duration,
                    cover = data.cover,
                    tipsCount = data.tipsCount,
                    available = data.available
                )
                repo.saveEpisodeInfo(episodeInfo)
//                    if (data.progress != null) {
//                        repo.saveEpisodeProgress(
//                            EpisodeProgress(
//                                episodeId = data.id,
//                                trainingQuality = data.progress.trainingQuality,
//                                oscarQuality = data.progress.oscarQuality,
//                                tipsPassed = data.progress.tipsPassed,
//                                pronunciationQuality = data.progress.pronunciationQuality,
//                            )
//                        )
//                    }

                // Save datas of Episode before into main course(training, pronunciation, tips etc)
                val episodeInfoData = api.getEpisodeInfo(data.id)
                repo.saveEpisodeInfoDataInfo(
                    EpisodeInfoDataInfo(
                        episodeId = episodeInfoData.id,
                        name = episodeInfoData.name,
                        courseId = episodeInfoData.courseId,
                        courseTitle = episodeInfoData.courseTitle,
                        tipsCount = episodeInfoData.tipsCount,
                    )
                )
                episodeInfoData.progress?.let { progress ->
                    repo.saveEpisodeInfoProgressInfo(
                        EpisodeInfoProgressInfo(
                            episodeId = episodeInfoData.id,
                            pronunciationQuality = progress.pronunciationQuality,
                            tipsPassed = progress.tipsPassed ?: 0,
                            trainingQuality = progress.trainingQuality,
                            oscarQuality = progress.oscarQuality,
                        )
                    )
                    progress.segmentsProgress.orEmpty().forEach { segmentProgress ->
                        repo.saveSegmentProgressInfo(
                            SegmentProgressInfo(
                                episodeInfoProgressId = episodeInfoData.id,
                                segmentId = segmentProgress.segmentId,
                                file = segmentProgress.file,
                                recognizedText = segmentProgress.recognizedText,
                                quality = segmentProgress.quality,
                            )
                        )
                    }
                }

                // Save datas of each main course (trainning etc)
                val episodeData = api.getEpisode(data.id)
                saveEpisodePronunciation(episodeData.id)
                repo.saveEpisodeDataInfoInfo(
                    EpisodeDataInfoInfo(
                        episodeId = episodeData.id,
                        name = episodeData.name,
                        duration = episodeData.duration,
                        video = episodeData.video,
                        readAndSpeakOnly = episodeData.readAndSpeakOnly,
                        originalSoundTrack = episodeData.originalSoundTrack,
                        originalSoundTrackWithoutNative = episodeData.originalSoundTrackWithoutNative,
                        courseTitle = episodeData.courseTitle,
                        courseEpisodesCount = episodeData.courseEpisodesCount,
                        courseEpisodesOscarFinishedCount = episodeData.courseEpisodesOscarFinishedCount,
                        lastOscarQuality = episodeData.lastOscarQuality,
                        nativeVideo = episodeData.nativeVideo,
                    )
                )
                episodeData.timeline.forEach { data ->

                    val listenAndSpeakString = data.listenAndSpeak?.joinToString(",").orEmpty()
                    val hiddenWordsString = data.hiddenWords?.joinToString(",").orEmpty()
                    repo.saveSegmentDataInfoInfo(
                        SegmentDataInfoInfo(
                            id = data.id,
                            episodeId = episodeData.id,
                            startTime = data.startTime,
                            endTime = data.endTime,
                            recognition = data.recognition,
                            position = data.position,
                            subtitlesSource = data.subtitlesSource,
                            subtitlesAudio = data.subtitlesAudio,
                            wizardID = data.wizardID,
                            subtitlesTarget = data.subtitlesTarget,
                            listenAndSpeak = listenAndSpeakString,
                            hiddenWords = hiddenWordsString
                        )
                    )
                    data.alignedText.orEmpty().forEach { textItem ->
                        repo.saveAlignedTextItemInfo(
                            AlignedTextItemInfo(
                                segmentId = data.id,
                                start = textItem.start,
                                end = textItem.end,
                                word = textItem.word
                            )
                        )
                    }
                    data.pronunciation?.let {
                        repo.saveSegmentPronunciationDataInfo(
                            SegmentPronunciationDataInfo(
                                id = data.pronunciation.id,
                                segmentId = data.id,
                                text = data.pronunciation.text,
                                transcription = data.pronunciation.transcription
                            )
                        )
                    }
                }

                // SHS made save Episode Tips
                val episodeTips = api.getEpisodeTips(episodeData.id)
                episodeTips.tips.forEach { tip ->
                    repo.saveEpisodeTipsDataInfo(
                        TipsDataInfo(
                            id = tip.id,
                            episodeId = episodeData.id,
                            episodeName = episodeTips.episodeName,
                            name = episodeTips.nextVideo?.name,
                            packTitle = episodeTips.nextVideo?.packTitle,
                            coverImage = episodeTips.nextVideo?.coverImage
                        )
                    )
                    repo.saveTipDataInfoInfo(
                        TipDataInfoInfo(
                            tipId = tip.id,
                            name = tip.name,
                            duration = tip.duration,
                            video = tip.video
                        )
                    )
                    tip.timeline.forEach { data ->
                        val listenAndSpeakString = data.listenAndSpeak?.joinToString(",").orEmpty()
                        val hiddenWordsString = data.hiddenWords?.joinToString(",").orEmpty()
                        repo.saveTipSegmentDataInfoInfo(
                            TipSegmentDataInfoInfo(
                                id = data.id,
                                tipId = tip.id,
                                startTime = data.startTime,
                                endTime = data.endTime,
                                recognition = data.recognition,
                                position = data.position,
                                subtitlesSource = data.subtitlesSource,
                                subtitlesAudio = data.subtitlesAudio,
                                wizardID = data.wizardID,
                                subtitlesTarget = data.subtitlesTarget,
                                listenAndSpeak = listenAndSpeakString,
                                hiddenWords = hiddenWordsString
                            )
                        )
                        data.alignedText.orEmpty().forEach { textItem ->
                            repo.saveTipAlignedTextItemInfo(
                                TipAlignedTextItemInfo(
                                    segmentId = data.id,
                                    start = textItem.start,
                                    end = textItem.end,
                                    word = textItem.word
                                )
                            )
                        }
                        data.pronunciation?.let {
                            repo.saveTipSegmentPronunciationDataInfo(
                                TipSegmentPronunciationDataInfo(
                                    id = data.pronunciation.id,
                                    segmentId = data.id,
                                    text = data.pronunciation.text,
                                    transcription = data.pronunciation.transcription
                                )
                            )
                        }
                    }
                }
            }
        }
//        }
    }

    suspend fun saveEpisodePronunciation(episodeId: Int) {
        val repo = repoSpeak

        val episodePhrasePacks = api.getPhrasesByEpisode(episodeId)

        episodePhrasePacks.data.forEach { pack ->

            repo.saveEpisodePhraseMap(
                PhrasePackEpisodeMap(
                    packId = pack.id,
                    episodeId = episodeId
                )
            )
            val temp = pack.transcription ?: ""
            repo.savePronunciationPhrase(
                PronunciationPhraseInfo(
                    id = pack.id,
                    packId = episodeId,
                    position = pack.position,
                    text = pack.text,
                    coverImage = pack.coverImage,
                    coverVideo = pack.coverVideo,
                    transcription = temp,
                    audio = pack.audio,
                    translation = pack.translation
                )
            )
        }

        episodePhrasePacks.transcriptionElements.forEach { element ->
            repo.saveTranscriptionElements(
                TranscriptionElementInfo(
                    symb = element.symb,
                    audio = element.audio,
                    watchVideoId = element.watchVideoId,
                    watchVideoCover = element.watchVideoCover,
                    watchImageCover = element.watchImageCover,
                    example = element.example
                )
            )
        }
    }

    suspend fun saveAllPhrasePacks() {
        val repo = repoSpeak

        for (i in 91..426) {
            val itemResp = api.getPhrasesByPack(i, PhrasesPackSource.SPEAK)
            itemResp.data.forEach { phrase ->
                val temp = phrase.transcription ?: ""
                repo.savePronunciationPhrase(
                    PronunciationPhraseInfo(
                        id = phrase.id,
                        packId = i,
                        position = phrase.position,
                        text = phrase.text,
                        coverImage = phrase.coverImage,
                        coverVideo = phrase.coverVideo,
                        transcription = temp,
                        audio = phrase.audio,
                        translation = phrase.translation
                    )
                )
            }

            itemResp.transcriptionElements.forEach { element ->
                repo.saveTranscriptionElements(
                    TranscriptionElementInfo(
                        symb = element.symb,
                        audio = element.audio,
                        watchVideoId = element.watchVideoId,
                        watchVideoCover = element.watchVideoCover,
                        watchImageCover = element.watchImageCover,
                        example = element.example
                    )
                )
            }
        }
    }

    suspend fun savePronunciation() {
        val repo = repoSpeak

        val packs = api.getPhrasePacks()
        packs.phrasesPacksCategories.forEachIndexed { index, category ->
            repo.saveCategory(
                SpeakPhrasesPacksCategory(
                    id = category.id,
                    title = category.title,
                    cover = category.cover,
                    position = index,
                )
            )
        }

        packs.phrasePacks.forEach { pack ->
            val itemResp = api.getPhrasesByPack(pack.id, PhrasesPackSource.SPEAK)

            repo.savePackInfo(
                PhrasePackInfo(
                    id = pack.id,
                    title = pack.title,
                    description = pack.description,
                    cover = pack.cover,
                    level = pack.level
                )
            )

            pack.categories.forEach {
                repo.saveCategoryMap(
                    PhrasePackCategoryMap(
                        packId = pack.id,
                        categoryId = it
                    )
                )
            }

            itemResp.data.forEach { phrase ->
                val temp = phrase.transcription ?: ""
                repo.savePronunciationPhrase(
                    PronunciationPhraseInfo(
                        id = phrase.id,
                        packId = pack.id,
                        position = phrase.position,
                        text = phrase.text,
                        coverImage = phrase.coverImage,
                        coverVideo = phrase.coverVideo,
                        transcription = temp,
                        audio = phrase.audio,
                        translation = phrase.translation
                    )
                )
            }

            itemResp.transcriptionElements.forEach { element ->
                repo.saveTranscriptionElements(
                    TranscriptionElementInfo(
                        symb = element.symb,
                        audio = element.audio,
                        watchVideoId = element.watchVideoId,
                        watchVideoCover = element.watchVideoCover,
                        watchImageCover = element.watchImageCover,
                        example = element.example
                    )
                )
            }
        }
    }

    suspend fun savePhraseForChat(difficulty: String, chatId: Int, pos: Int, phrase: ChatPhrase) {
        val repo = repoSpeak
        repo.saveChatPhrase(
            ChatPhraseInfo(
                id = phrase.id,
                chatDifficulty = difficulty,
                chatId = chatId,
                chatPhrasePos = pos,
                isUserPhrase = phrase.isUserPhrase,
                contentType = phrase.contentType,
                pronunciationId = phrase.pronunciation.id,
                maxMicrophoneDurationMillis = phrase.maxMicrophoneDurationMillis,
            )
        )
        repo.saveChatPhraseContent(
            ChatPhraseContent(
                phraseId = phrase.id,
                chatDifficulty = difficulty,
                fileSource = phrase.content.fileSource,
                coverSource = phrase.content.coverSource,
                textSource = phrase.content.textSource,
                textLocalized = phrase.content.textLocalized,
                audioSource = phrase.content.audioSource,
                listenAndSpeakWords = phrase.content.listenAndSpeakWords,
                hiddenWords = phrase.content.hiddenWords,
                transcription = phrase.content.transcription,
                linkingType = phrase.content.linkingType,
                soundsToEvaluate = phrase.content.soundsToEvaluate,
                alignedText = phrase.content.alignedText,
                // below values all are null, I think it needs for watch video
                id = phrase.content.id,
                preview = phrase.content.preview,
                duration = phrase.content.duration,
                name = phrase.content.name,
            )
        )
    }

    suspend fun saveJourneys() {
        val repo = repoSpeak
        val repoW = repoWords
        repo.saveJourneyV2Cache(api.getJourneysV2())
        repo.saveJourneyFlowVersionCache(api.getJourneyFlowVersion())
        repo.saveJourneyItemTypesCache(api.getJourneyItemTypes())
        val journeySections = api.getJourneysSections()
        journeySections.journeySections.forEach { journeySection ->
            repo.saveJourneySectionsItemInfoInfo(
                JourneySectionsItemInfoInfo(
                    sectionId = journeySection.id,
                    name = journeySection.name,
                    position = journeySection.position,
                    image = journeySection.image,
                    description = journeySection.description,
                )
            )
            repo.saveJourneySectionsItemInfoProgress(
                JourneySectionsItemInfoProgress(
                    id = journeySection.id,
                    total = journeySection.progress.total,
                    completed = journeySection.progress.completed,
                    isCompleted = journeySection.progress.isCompleted,
                )
            )
            val journeyResponse = api.getJourneysV4(journeySection.id)
            repo.saveJourneyResponseInfo(
                JourneyResponseInfo(
                    id = journeySection.id,
                    inboxStatus = journeyResponse.inboxStatus,
                    hasRecentActivity = journeyResponse.hasRecentActivity,
                    streaksCount = journeyResponse.streaksCount,
                    streakActivated = journeyResponse.streakActivated,
                    congratulationNeeded = journeyResponse.congratulationNeeded,
                    unitsPassedCount = journeyResponse.unitsPassedCount
                )
            )
            repo.saveJourneySectionInfoInfo(
                JourneySectionInfoInfo(
                    id = journeyResponse.journeySections.currentSection.id,
                    sectionId = journeySection.id,
                    name = journeyResponse.journeySections.currentSection.name,
                    position = journeyResponse.journeySections.currentSection.position,
                    image = journeyResponse.journeySections.currentSection.image,
                )
            )
            journeyResponse.journeySections.currentSection.units.forEach { unit ->
                repo.saveJourneyUnitInfoInfo(
                    JourneyUnitInfoInfo(
                        id = unit.id,
                        sectionId = journeySection.id,
                        name = unit.name,
                        completed = unit.completed
                    )
                )
                unit.items.forEachIndexed { itemPosition, item ->
                    repo.saveJourneyUnitItemInfo(
                        JourneyUnitItemInfo(
                            id = item.id,
                            itemId = item.itemId,
                            unitId = unit.id,
                            position = itemPosition,
                            type = item.type,
                            state = item.state,
                            coverImage = item.coverImage,
                            coverVideo = item.coverVideo,
                            largePreviewImage = item.largePreviewImage,
                            largePreviewVideo = item.largePreviewVideo,
                            isLoscarMode = item.isLoscarMode,
                            courseId = item.courseId,
                            englishLevel = item.englishLevel,
                            isGuidedSpeaking = item.isGuidedSpeaking,
                            started = item.started,
                            useReadAndSpeakMode = item.useReadAndSpeakMode,
                            improveEpisodesPronunciation = item.improveEpisodesPronunciation,
                        )
                    )

                    val practiceData = apiCallWithRetry {
                        api.getJourneyWordsPracticeData(item.itemId)
                    }
                    repo.saveJourneyWordsPracticeCache(item.itemId, practiceData)
                    repo.saveJourneyWordsToLearnCache(
                        item.itemId,
                        apiCallWithRetry { api.getJourneyWordsToLearn(item.itemId) }
                    )

                    repoW.saveWordsPracticeDataResponseInfoInfo(
                        WordsPracticeDataResponseInfoInfo(
                            wordsInProgressTotal = practiceData.wordsInProgressTotal,
                            wordsLearnedTotal = practiceData.wordsLearnedTotal
                        )
                    )

//                    practiceData.data.forEach { data ->
//                        val kind = WordsPracticeItemKind.parse(data.type)
//
//                        when (kind) {
//                            WordsPracticeItemKind.LISTEN_PAIRS,
//                            WordsPracticeItemKind.TRANSLATE_SINGLE_CHOICE,
//                            WordsPracticeItemKind.TRANSLATE_PAIRS -> {
//                                data.data?.options?.forEach { option ->
//                                    repo.saveWordItemData(
//                                        WordItemData(
//                                            id = option.id,
//                                            word = option.word,
//                                            translation = option.translation,
//                                            audio = option.audio
//                                        )
//                                    )
//                                }
//                            }
//
//                            WordsPracticeItemKind.TRANSLATE_SPEAK -> {
//                                data.data?.word?.let { word ->
//                                    repo.saveWordItemData(
//                                        WordItemData(
//                                            id = data.data.correctId,
//                                            word = word,
//                                            translation = data.data.translation,
//                                            audio = data.data.audio
//                                        )
//                                    )
//                                }
//                            }
//
//                            WordsPracticeItemKind.TRANSLATE_PUZZLE,
//                            WordsPracticeItemKind.READ_SPEAK,
//                            WordsPracticeItemKind.LISTEN_PUZZLE -> {
//                                repo.saveSentenceItemData(
//                                    SentenceItemData(
//                                        wordPackId = data.data?.correctId ?: -1,
//                                        sentence = data.data?.sentence,
//                                        sentence2 = data.data?.sentence2,
//                                        translation = data.data?.translation,
//                                        audio = data.data?.audio
//                                    )
//                                )
//                            }
//
//                            WordsPracticeItemKind.FILL_IN_BLANKS -> {
//                                data.data?.let { itemData ->
//                                    itemData.options.forEach { option ->
//                                        repo.saveWordItemData(
//                                            WordItemData(
//                                                id = option.id,
//                                                word = option.word,
//                                                translation = option.translation,
//                                                audio = option.audio
//                                            )
//                                        )
//                                    }
//
//                                    repo.saveSentenceItemData(
//                                        SentenceItemData(
//                                            wordPackId = itemData.correctId ?: -1,
//                                            sentence = itemData.sentence,
//                                            sentence2 = itemData.sentence2,
//                                            translation = itemData.translation,
//                                            audio = itemData.audio
//                                        )
//                                    )
//                                }
//                            }
//
//                            else -> Unit
//                        }
//
//                        // This POST request can also hit the rate limit.
//                        apiCallWithRetry {
//                            api.saveWordsPracticeResult(
//                                WordsPracticeResultRequest(
//                                    trainTotal = 1,
//                                    word = data.data?.correctId ?: -1,
//                                    mistakeTotal = null
//                                )
//                            )
//                        }
//                    }


                }
            }
            if (journeyResponse.journeySections.nextSection != null) {
                repo.saveJourneyNextSectionInfo(
                    JourneyNextSectionInfo(
                        id = journeyResponse.journeySections.nextSection.id,
                        sectionId = journeySection.id,
                        name = journeyResponse.journeySections.nextSection.name,
                        position = journeyResponse.journeySections.nextSection.position,
                        image = journeyResponse.journeySections.nextSection.image,
                        description = journeyResponse.journeySections.nextSection.description,
                        numberOfItems = journeyResponse.journeySections.nextSection.numberOfItems,
                    )
                )
            }
            repo.saveJourneySectionsDataInfoAllowed(
                JourneySectionsDataInfoAllowed(
                    id = journeySection.id,
                    itemTypesDisablingAllowed = journeyResponse.journeySections.itemTypesDisablingAllowed
                )
            )
        }
    }

    // SHS make for words
    suspend fun saveWords() {
        val repo = repoWords
        val wordsData = api.getWordsData()
        repo.saveWordsCollectionsDataCache(
            WordsCollectionsDataResponse(
                categories = wordsData.categories,
                userPacks = wordsData.userPacks
            )
        )
        val collectionSortOrders = listOf(null, "created_at", "-created_at", "word__word", "-word__word")
        wordsData.userPacks.forEach { userPack ->
            collectionSortOrders.forEach { sortBy ->
                repo.saveUserWordsPackCache(
                    userPack.id,
                    sortBy,
                    api.getUserWordsPack(userPack.id, sortBy)
                )
            }
        }
        collectionSortOrders.forEach { sortBy ->
            repo.saveFavoriteWordsPackCache(
                sortBy,
                api.getFavoriteWordsPack(sortBy)
            )
        }
        listOf(
            WordsCollectionKind.IN_PROGRESS,
            WordsCollectionKind.FAVORITES,
            WordsCollectionKind.USER_PACKS,
            WordsCollectionKind.DEFAULT
        ).forEach { wordsType ->
            val request = WordsPracticeRequest(wordsType = wordsType)
            repo.saveWordsPracticeCache(request, api.startWordsPractice(request))
        }
        repo.saveWordsDataResponseInfo(
            WordsDataResponseInfo(
                totalCompleted = wordsData.totalCompleted,
                totalTodayCompleted = wordsData.totalTodayCompleted,
                totalInProgress = wordsData.totalInProgress,
                totalTodayInProgress = wordsData.totalTodayInProgress,
                unspeakableWordsCount = wordsData.unspeakableWordsCount,
                successTrainCount = wordsData.successTrainCount,
                secondsNextPractice = wordsData.secondsNextPractice,
                practiceAvailable = wordsData.practiceAvailable,
                wordsFavCount = wordsData.wordsFavCount,
                isVocabularyTestCompleted = wordsData.isVocabularyTestCompleted,
            )
        )
        val packId = repo.getWordsDataPackId()
        repo.saveWordsFavoritesPackProgressInfo(
            WordsFavoritesPackProgressInfo(
                wordsPackId = packId,
                total = wordsData.favoritesPack.progress.total,
                completed = wordsData.favoritesPack.progress.completed,
                inProgress = wordsData.favoritesPack.progress.inProgress
            )
        )
        wordsData.offsets.forEach { offset ->
            repo.saveWordsOffsetInfo(
                WordsOffsetInfo(
                    id = offset.id,
                    wordsPackId = packId,
                    title = offset.title,
                    lowerOffset = offset.lowerOffset,
                    upperOffset = offset.upperOffset,
                    englishLevel = offset.englishLevel,
                    isCurrent = offset.isCurrent,
                    words = offset.words,
                    wordsCount = offset.wordsCount,
                    learned = offset.learned,
                    isCompleted = offset.isCompleted,
                )
            )
        }
        wordsData.categories.forEach { category ->
            repo.saveWordsCategoryInfo(
                WordsCategoryInfo(
                    id = category.id,
                    packId = packId,
                    title = category.title,
                    position = category.position,
                    translation = category.translation,
                    availableForFree = category.availableForFree,
                )
            )
            category.packs.forEach { pack ->
                repo.saveWordsBuildInPackInfoInfo(
                    WordsBuildInPackInfoInfo(
                        id = pack.id,
                        wordsCategoryInfoId = category.id,
                        title = pack.title,
                        cover = pack.cover,
                        position = pack.position,
                        translation = pack.translation,
                        wordsCount = pack.wordsCount,
                        availableForFree = pack.availableForFree,
                        englishLevel = pack.englishLevel,
                    )
                )
                if (pack.progress != null) {
                    repo.saveWordsBuildInPackProgressInfo(
                        WordsBuildInPackProgressInfo(
                            wordsBuildInPackInfoId = pack.id,
                            total = pack.progress.total,
                            completed = pack.progress.completed,
                            inProgress = pack.progress.inProgress,
                        )
                    )
                }
            }
        }
        wordsData.achievements.forEach { achievement ->
            repo.saveWordsAchievementInfo(
                WordsAchievementInfo(
                    id = achievement.id,
                    packId = packId,
                    image = achievement.image,
                    shareImage = achievement.shareImage,
                    bigImage = achievement.bigImage,
                    state = achievement.state,
                    totalAmount = achievement.totalAmount,
                    inProgressAmount = achievement.inProgressAmount,
                    completedAmount = achievement.completedAmount,
                )
            )
        }
        wordsData.userPacks.forEach { userPack ->
            repo.saveWordsUserPackInfoInfo(
                WordsUserPackInfoInfo(
                    id = userPack.id,
                    packId = packId,
                    title = userPack.title,
                    emoji = userPack.emoji,
                )
            )
            if (userPack.progress != null) {
                repo.saveWordsPackProgressInfo(
                    WordsUserPackProgressInfo(
                        wordsUserPackInfoId = userPack.id,
                        total = userPack.progress.total,
                        completed = userPack.progress.completed,
                        inProgress = userPack.progress.inProgress
                    )
                )
            }
        }
    }

    suspend fun saveWordsAndSentenceByPackId() {
        val repo = repoWords
        val sortBy = SortKind.WORD_AZ.value

        for (i in 194..492) {

            // 1. Fetch words for the current pack.
            val wordsBuiltInPackResponse = try {
                api.getBuiltInWordsPack(i, sortBy)
            } catch (e: HttpException) {
                Log.e(
                    TAG,
                    "HTTP ${e.code()} loading built-in words pack $i. Skipping pack.",
                    e
                )
                continue
            } catch (e: java.io.IOException) {
                Log.e(
                    TAG,
                    "Network error loading built-in words pack $i. Skipping pack.",
                    e
                )
                continue
            } catch (e: Exception) {
                Log.e(
                    TAG,
                    "Unexpected error loading built-in words pack $i. Skipping pack.",
                    e
                )
                continue
            }

            Log.e(TAG, "Processing packId: $i")

            // 2. Save pack response metadata.
            try {
                repo.saveWordsBuiltInPackResponse(
                    WordsBuiltInPackResponseInfo(
                        packId = i,
                        successTrainCount =
                            wordsBuiltInPackResponse.successTrainCount,
                        secondsNextPractice =
                            wordsBuiltInPackResponse.secondsNextPractice,
                        practiceAvailable =
                            wordsBuiltInPackResponse.practiceAvailable,
                    )
                )
            } catch (e: Exception) {
                Log.e(TAG, "Error saving metadata for pack $i", e)
            }

            // 3. Save all words belonging to this pack.
            wordsBuiltInPackResponse.data.forEach { item ->
                try {
                    repo.saveWordsBuiltInPackItemInfo(
                        WordsBuiltInPackItemInfo(
                            id = item.id,
                            packId = item.pack,
                            wordId = item.word.id,
                            position = item.position,
                            mistakeTotal = item.mistakeTotal,
                            trainTotal = item.trainTotal,
                            completed = item.completed,
                        )
                    )

                    repo.saveWordsPackItemMap(
                        WordsPackItemMap(
                            wordId = item.word.id,
                            packId = item.pack
                        )
                    )

                    repo.saveWordItemData(
                        WordItemData(
                            id = item.word.id,
                            word = item.word.text,
                            cefrLevel = item.word.cefrLevel,
                            translation = item.word.translation,
                            audio = item.word.voiceOver,
                            transcription = item.word.transcription,
                            description = item.word.description,
                        )
                    )

                } catch (e: Exception) {
                    Log.e(
                        TAG,
                        "Error saving word ${item.word.id} from pack $i",
                        e
                    )
                }
            }

            // 4. Fetch and save practice/sentence data once per pack.
            if (wordsBuiltInPackResponse.data.isNotEmpty()) {
                try {
                    saveWordsSentences(i)
                } catch (e: HttpException) {
                    Log.e(
                        TAG,
                        "HTTP ${e.code()} loading practice data for pack $i. Continuing.",
                        e
                    )
                } catch (e: java.io.IOException) {
                    Log.e(
                        TAG,
                        "Network error loading practice data for pack $i. Continuing.",
                        e
                    )
                } catch (e: Exception) {
                    Log.e(
                        TAG,
                        "Unexpected error loading practice data for pack $i. Continuing.",
                        e
                    )
                }
            }

            Log.e(TAG, "Finished processing packId: $i")
        }

        Log.e(TAG, "Finished processing all built-in word packs.")
    }

    suspend fun saveWordsSentences(packId: Int) {
        val repo = repoWords

        val request = WordsPracticeRequest(
            packId = packId,
            wordsType = WordsCollectionKind.PACKS
        )
        val practiceData = apiCallWithRetry {
            api.startWordsPractice(request)
        }
        repo.saveWordsPracticeCache(request, practiceData)

        repo.saveWordsPracticeDataResponseInfoInfo(
            WordsPracticeDataResponseInfoInfo(
                wordsInProgressTotal = practiceData.wordsInProgressTotal,
                wordsLearnedTotal = practiceData.wordsLearnedTotal
            )
        )

        practiceData.data.forEach { data ->
            val kind = WordsPracticeItemKind.parse(data.type)

            when (kind) {
                WordsPracticeItemKind.LISTEN_PAIRS,
                WordsPracticeItemKind.TRANSLATE_SINGLE_CHOICE,
                WordsPracticeItemKind.TRANSLATE_PAIRS -> {
                    data.data?.options?.forEach { option ->
                        repo.saveWordItemData(
                            WordItemData(
                                id = option.id,
                                word = option.word,
                                translation = option.translation,
                                audio = option.audio
                            )
                        )
                    }
                }

                WordsPracticeItemKind.TRANSLATE_SPEAK -> {
                    data.data?.word?.let { word ->
                        repo.saveWordItemData(
                            WordItemData(
                                id = data.data.correctId,
                                word = word,
                                translation = data.data.translation,
                                audio = data.data.audio
                            )
                        )
                    }
                }

                WordsPracticeItemKind.TRANSLATE_PUZZLE,
                WordsPracticeItemKind.READ_SPEAK,
                WordsPracticeItemKind.LISTEN_PUZZLE -> {
                    repo.saveSentenceItemData(
                        SentenceItemData(
                            wordPackId = data.data?.correctId ?: -1,
                            sentence = data.data?.sentence,
                            sentence2 = data.data?.sentence2,
                            translation = data.data?.translation,
                            audio = data.data?.audio
                        )
                    )
                }

                WordsPracticeItemKind.FILL_IN_BLANKS -> {
                    data.data?.let { itemData ->
                        itemData.options.forEach { option ->
                            repo.saveWordItemData(
                                WordItemData(
                                    id = option.id,
                                    word = option.word,
                                    translation = option.translation,
                                    audio = option.audio
                                )
                            )
                        }

                        repo.saveSentenceItemData(
                            SentenceItemData(
                                wordPackId = itemData.correctId ?: -1,
                                sentence = itemData.sentence,
                                sentence2 = itemData.sentence2,
                                translation = itemData.translation,
                                audio = itemData.audio
                            )
                        )
                    }
                }

                else -> Unit
            }

            // This POST request can also hit the rate limit.
            apiCallWithRetry {
                api.saveWordsPracticeResult(
                    WordsPracticeResultRequest(
                        trainTotal = 1,
                        word = data.data?.correctId ?: -1,
                        mistakeTotal = null
                    )
                )
            }
        }
    }

    suspend fun saveCompletedWordsPack() {
        val repo = repoWords
        val sortBy = SortKind.WORD_AZ.value
        val wordsCompletedPacks = api.getCompletedWords(sortBy)
        val packId = repo.saveWordsCompletedPackResponseInfoInfo(
            WordsCompletedPackResponseInfoInfo(
                successTrainCount = wordsCompletedPacks.successTrainCount,
                secondsNextPractice = wordsCompletedPacks.secondsNextPractice,
                practiceAvailable = wordsCompletedPacks.practiceAvailable,
            )
        )
        wordsCompletedPacks.completed.forEach { pack ->
            repo.saveWordsProgressPackItemInfo(
                WordsProgressPackItemInfo(
                    id = pack.id,
                    progressPackId = packId,
                    word = pack.word,
                    trainTotal = pack.trainTotal,
                    mistakeTotal = pack.mistakeTotal,
                    completed = pack.completed,
                    translation = pack.translation,
                    transcription = pack.transcription,
                    voiceOver = pack.voiceOver,
                    description = pack.description,
                )
            )
        }

        saveWordsPracticeData()

        repeat(800) { index ->
            val repo = repoWords
            val wordIds = repo.getWordIds(index * 10)
            Log.e(TAG, "wordIds = $wordIds")
            if (wordIds.isEmpty()) {
                return@repeat
            }

            repeat(15) { index ->
                saveWordsPracticeData(wordIds)
                Log.e(TAG, "saveWordsPracticeData counts: ${index + 1}/15")
            }
        }
    }

    suspend fun saveInProgressWordsPack() {
        val repo = repoWords
        val sortBy = SortKind.WORD_AZ.value
        val wordsInProgressPacks = api.getInProgressWords(sortBy)
        repo.saveWordsInProgressPackResponseInfoInfo(
            WordsInProgressPackResponseInfoInfo(
                successTrainCount = wordsInProgressPacks.successTrainCount,
                secondsNextPractice = wordsInProgressPacks.secondsNextPractice,
                practiceAvailable = wordsInProgressPacks.practiceAvailable,
            )
        )
        var packId = repo.getWordsInProgressPackResponseInfoId()
        wordsInProgressPacks.inProgress.forEach { progress ->
            repo.saveWordsProgressPackItemInfo(
                WordsProgressPackItemInfo(
                    id = progress.id,
                    progressPackId = packId,
                    word = progress.word,
                    trainTotal = progress.trainTotal,
                    mistakeTotal = progress.mistakeTotal,
                    completed = progress.completed,
                    translation = progress.translation,
                    transcription = progress.transcription,
                    voiceOver = progress.voiceOver,
                    description = progress.description,
                )
            )
        }
        repeat(1000) { index ->
            saveWordsPracticeData(index)
        }
    }

    // save in_progress & completed practice data
    suspend fun saveWordsPracticeData() {
        val repo = repoWords
        val request = WordsPracticeRequest(WordsCollectionKind.COMPLETED)
        val inProgressPracticeData = api.startWordsPractice(request)
        repo.saveWordsPracticeCache(request, inProgressPracticeData)
        repo.saveWordsPracticeDataResponseInfoInfo(
            WordsPracticeDataResponseInfoInfo(
                wordsInProgressTotal = inProgressPracticeData.wordsInProgressTotal,
                wordsLearnedTotal = inProgressPracticeData.wordsLearnedTotal,
            )
        )
        inProgressPracticeData.data.forEach { data ->
            if (WordsPracticeItemKind.parse(data.type) == WordsPracticeItemKind.LISTEN_PAIRS ||
                WordsPracticeItemKind.parse(data.type) == WordsPracticeItemKind.TRANSLATE_SINGLE_CHOICE ||
                WordsPracticeItemKind.parse(data.type) == WordsPracticeItemKind.TRANSLATE_PAIRS ||
                WordsPracticeItemKind.parse(data.type) == WordsPracticeItemKind.LISTEN_PAIRS
            ) {
                data.data?.options?.forEach { option ->
                    repo.saveWordItemData(
                        WordItemData(
                            id = option.id,
                            word = option.word,
                            translation = option.translation,
                            audio = option.audio,
                        )
                    )
                }
            }
            if (WordsPracticeItemKind.parse(data.type) == WordsPracticeItemKind.TRANSLATE_SPEAK) {
                data.data?.word?.let {
                    repo.saveWordItemData(
                        WordItemData(
                            id = data.data.correctId,
                            word = it,
                            translation = data.data.translation,
                            audio = data.data.audio,
                        )
                    )
                }
            }
            if (WordsPracticeItemKind.parse(data.type) == WordsPracticeItemKind.TRANSLATE_PUZZLE ||
                WordsPracticeItemKind.parse(data.type) == WordsPracticeItemKind.READ_SPEAK ||
                WordsPracticeItemKind.parse(data.type) == WordsPracticeItemKind.LISTEN_PUZZLE
            ) {
                repo.saveSentenceItemData(
                    SentenceItemData(
                        wordPackId = data.data?.correctId ?: -1,
                        sentence = data.data?.sentence,
                        sentence2 = data.data?.sentence2,
                        translation = data.data?.translation,
                        audio = data.data?.audio,
                    )
                )

            }
            if (WordsPracticeItemKind.parse(data.type) == WordsPracticeItemKind.FILL_IN_BLANKS) {
                if (data.data != null) {
                    data.data.options.forEach { option ->
                        repo.saveWordItemData(
                            WordItemData(
                                id = option.id,
                                word = option.word,
                                translation = option.translation,
                                audio = option.audio,
                            )
                        )
                    }
                    repo.saveSentenceItemData(
                        SentenceItemData(
                            wordPackId = data.data.correctId ?: -1,
                            sentence = data.data.sentence,
                            sentence2 = data.data.sentence2,
                            translation = data.data.translation,
                            audio = data.data.audio,
                        )
                    )
                }
            }
            api.saveWordsPracticeResult(
                WordsPracticeResultRequest(
                    trainTotal = 1,
                    word = data.data?.correctId ?: -1,
                    mistakeTotal = null
                )
            )
        }
    }


    suspend fun saveWordsPracticeData(packId: Int) {
        val repo = repoWords
        val request = WordsPracticeRequest(
            packId = packId,
            wordsType = WordsCollectionKind.PACKS
        )
        val inProgressPracticeData = api.startWordsPractice(request)
        repo.saveWordsPracticeCache(request, inProgressPracticeData)
        repo.saveWordsPracticeDataResponseInfoInfo(
            WordsPracticeDataResponseInfoInfo(
                wordsInProgressTotal = inProgressPracticeData.wordsInProgressTotal,
                wordsLearnedTotal = inProgressPracticeData.wordsLearnedTotal,
            )
        )
        Log.e(TAG, "pack data counts: ${inProgressPracticeData.data.count()}")
        inProgressPracticeData.data.forEach { data ->
            if (WordsPracticeItemKind.parse(data.type) == WordsPracticeItemKind.LISTEN_PAIRS ||
                WordsPracticeItemKind.parse(data.type) == WordsPracticeItemKind.TRANSLATE_SINGLE_CHOICE ||
                WordsPracticeItemKind.parse(data.type) == WordsPracticeItemKind.TRANSLATE_PAIRS ||
                WordsPracticeItemKind.parse(data.type) == WordsPracticeItemKind.LISTEN_PAIRS
            ) {
                data.data?.options?.forEach { option ->
                    repo.saveWordItemData(
                        WordItemData(
                            id = option.id,
                            word = option.word,
                            translation = option.translation,
                            audio = option.audio,
                        )
                    )
                }
            }
            if (WordsPracticeItemKind.parse(data.type) == WordsPracticeItemKind.TRANSLATE_SPEAK) {
                data.data?.word?.let {
                    repo.saveWordItemData(
                        WordItemData(
                            id = data.data.correctId,
                            word = it,
                            translation = data.data.translation,
                            audio = data.data.audio,
                        )
                    )
                }
            }
            if (WordsPracticeItemKind.parse(data.type) == WordsPracticeItemKind.TRANSLATE_PUZZLE ||
                WordsPracticeItemKind.parse(data.type) == WordsPracticeItemKind.READ_SPEAK ||
                WordsPracticeItemKind.parse(data.type) == WordsPracticeItemKind.LISTEN_PUZZLE
            ) {
                repo.saveSentenceItemData(
                    SentenceItemData(
                        wordPackId = data.data?.correctId ?: -1,
                        sentence = data.data?.sentence,
                        sentence2 = data.data?.sentence2,
                        translation = data.data?.translation,
                        audio = data.data?.audio,
                    )
                )

            }
            if (WordsPracticeItemKind.parse(data.type) == WordsPracticeItemKind.FILL_IN_BLANKS) {
                if (data.data != null) {
                    data.data.options.forEach { option ->
                        repo.saveWordItemData(
                            WordItemData(
                                id = option.id,
                                word = option.word,
                                translation = option.translation,
                                audio = option.audio,
                            )
                        )
                    }
                    repo.saveSentenceItemData(
                        SentenceItemData(
                            wordPackId = data.data.correctId ?: -1,
                            sentence = data.data.sentence,
                            sentence2 = data.data.sentence2,
                            translation = data.data.translation,
                            audio = data.data.audio,
                        )
                    )
                }
            }
            api.saveWordsPracticeResult(
                WordsPracticeResultRequest(
                    trainTotal = 1,
                    word = data.data?.correctId ?: -1,
                    mistakeTotal = null
                )
            )
        }

    }

    suspend fun saveWordsPracticeData(wordIds: List<Int>) {
        val repo = repoWords

        val request = WordsPracticeRequest(words = wordIds)
        val inProgressPracticeData = api.startWordsPractice(request)
        repo.saveWordsPracticeCache(request, inProgressPracticeData)
        repo.saveWordsPracticeDataResponseInfoInfo(
            WordsPracticeDataResponseInfoInfo(
                wordsInProgressTotal = inProgressPracticeData.wordsInProgressTotal,
                wordsLearnedTotal = inProgressPracticeData.wordsLearnedTotal,
            )
        )
        Log.e(TAG, "pack data counts: ${inProgressPracticeData.data.count()}")
        inProgressPracticeData.data.forEach { data ->
            if (WordsPracticeItemKind.parse(data.type) == WordsPracticeItemKind.LISTEN_PAIRS ||
                WordsPracticeItemKind.parse(data.type) == WordsPracticeItemKind.TRANSLATE_SINGLE_CHOICE ||
                WordsPracticeItemKind.parse(data.type) == WordsPracticeItemKind.TRANSLATE_PAIRS ||
                WordsPracticeItemKind.parse(data.type) == WordsPracticeItemKind.LISTEN_PAIRS
            ) {
                data.data?.options?.forEach { option ->
                    repo.saveWordItemData(
                        WordItemData(
                            id = option.id,
                            word = option.word,
                            translation = option.translation,
                            audio = option.audio,
                        )
                    )
                }
            }
            if (WordsPracticeItemKind.parse(data.type) == WordsPracticeItemKind.TRANSLATE_SPEAK) {
                data.data?.word?.let {
                    repo.saveWordItemData(
                        WordItemData(
                            id = data.data.correctId,
                            word = it,
                            translation = data.data.translation,
                            audio = data.data.audio,
                        )
                    )
                }
            }
            if (WordsPracticeItemKind.parse(data.type) == WordsPracticeItemKind.TRANSLATE_PUZZLE ||
                WordsPracticeItemKind.parse(data.type) == WordsPracticeItemKind.READ_SPEAK ||
                WordsPracticeItemKind.parse(data.type) == WordsPracticeItemKind.LISTEN_PUZZLE
            ) {
                repo.saveSentenceItemData(
                    SentenceItemData(
                        wordPackId = data.data?.correctId ?: -1,
                        sentence = data.data?.sentence,
                        sentence2 = data.data?.sentence2,
                        translation = data.data?.translation,
                        audio = data.data?.audio,
                    )
                )

            }
            if (WordsPracticeItemKind.parse(data.type) == WordsPracticeItemKind.FILL_IN_BLANKS) {
                if (data.data != null) {
                    data.data.options.forEach { option ->
                        repo.saveWordItemData(
                            WordItemData(
                                id = option.id,
                                word = option.word,
                                translation = option.translation,
                                audio = option.audio,
                            )
                        )
                    }

                    repo.saveSentenceItemData(
                        SentenceItemData(
                            wordPackId = data.data.correctId,
                            sentence = data.data.sentence,
                            sentence2 = data.data.sentence2,
                            translation = data.data.translation,
                            audio = data.data.audio,
                        )
                    )
                }
            }
            api.saveWordsPracticeResult(
                WordsPracticeResultRequest(
                    trainTotal = 1,
                    word = data.data?.correctId ?: -1,
                    mistakeTotal = null
                )
            )
        }
    }


    // Loop over 1000 times to get words data
    // WordItemData is word pack which in backend database. Need to make responseDatas using this field.

    suspend fun saveWordsData() {
        val repo = repoWords
        val userWordFromWidget = 0
        val abTestState = "OLD"
        val responseData = api.getWordsToLearn(userWordFromWidget, abTestState)
        repo.saveWordsToLearnCache(userWordFromWidget, abTestState, responseData)
        responseData.data.forEach { data ->
            Log.e(TAG, "Saved Word: {$data.word}")
            repo.saveWordItemData(
                WordItemData(
                    id = data.id,
                    word = data.word,
                    translation = data.translation,
                    audio = data.voiceOver,
                    transcription = data.transcription,
                    description = data.description
                )
            )
        }

        repo.saveSelectedWords(makeWordsRequest(responseData.data))

        listOf(0, 1).forEach { widgetValue ->
            listOf(null, "OLD", "NEW").forEach { variant ->
                if (widgetValue != userWordFromWidget || variant != abTestState) {
                    val variantResponse = api.getWordsToLearn(widgetValue, variant)
                    repo.saveWordsToLearnCache(widgetValue, variant, variantResponse)
                    variantResponse.data.forEach { data ->
                        repo.saveWordItemData(
                            WordItemData(
                                id = data.id,
                                word = data.word,
                                translation = data.translation,
                                audio = data.voiceOver,
                                transcription = data.transcription,
                                description = data.description
                            )
                        )
                    }
                }
            }
        }
    }

    suspend fun makeWordsRequest(data: List<WordsToLearnItem>): SelectWordsRequest {
        val words: MutableList<WordSelectionAnswer> = mutableListOf()
        data.forEach { wordData ->
            words += WordSelectionAnswer(
                word = wordData.id,
                skipped = false
            )
        }

        return SelectWordsRequest(
            words = words,
            prepareBatch = false
        )
    }

    companion object {
        const val TAG = "BackendService"
    }

    private suspend fun <T> apiCallWithRetry(
        maxRetries: Int = 5,
        block: suspend () -> T
    ): T {
        var attempt = 0

        while (true) {
            // Keep a small gap between API requests.
            delay(250)

            try {
                return block()
            } catch (e: HttpException) {
                if (e.code() != 429 || attempt >= maxRetries) {
                    throw e
                }

                val retryAfterSeconds = e.response()
                    ?.headers()
                    ?.get("Retry-After")
                    ?.toLongOrNull()

                val backoffMillis = minOf(
                    retryAfterSeconds?.times(1000L)
                        ?: (1000L * (1L shl attempt)),
                    60_000L
                )

                Log.w(
                    TAG,
                    "HTTP 429. Retry ${attempt + 1}/$maxRetries " +
                            "after ${backoffMillis}ms"
                )

                delay(backoffMillis)
                attempt++
            }
        }
    }
}