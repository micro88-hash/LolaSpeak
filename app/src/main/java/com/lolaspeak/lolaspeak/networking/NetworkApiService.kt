package com.lolaspeak.lolaspeak.networking

import com.lolaspeak.lolaspeak.networking.model.achievements.AchievementsProgressData
import com.lolaspeak.lolaspeak.networking.model.activitytime.ActivityTimeResponseData
import com.lolaspeak.lolaspeak.networking.model.cancelsubscription.CancelSubscriptionFeedbackData
import com.lolaspeak.lolaspeak.networking.model.cancelsubscription.SubscriptionCancellationState
import com.lolaspeak.lolaspeak.networking.model.challenges.ChallengeDetailsResponse
import com.lolaspeak.lolaspeak.networking.model.challenges.ChallengeListResponse
import com.lolaspeak.lolaspeak.networking.model.chatpractice.ChatDetails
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
import com.lolaspeak.lolaspeak.networking.model.words.wordstolearn.WordsToLearnDataResponse
import com.lolaspeak.lolaspeak.networking.model.youtubevideo.YoutubeVideoData
import okhttp3.MultipartBody
import okhttp3.RequestBody
import retrofit2.http.Body
import retrofit2.http.DELETE
import retrofit2.http.GET
import retrofit2.http.Multipart
import retrofit2.http.POST
import retrofit2.http.PUT
import retrofit2.http.Part
import retrofit2.http.PartMap
import retrofit2.http.Path
import retrofit2.http.Query

interface NetworkApiService {

    /*****
     * Health & Main Module
     *****/

    @GET("/api/v1/health_check")
    suspend fun healthCheck(
        @Query("secs_from_gmt") secsFromGmt: Int): HealthCheckResponse

    /*****
     * Achievements Module
     *****/

    @GET("/api/v2/achievements")
    suspend fun getAchievementsProgress(): AchievementsProgressData

    /*****
     * Activity Time Module
     *****/

    @POST("/api/v1/activity_time")
    suspend fun increaseActivityTime(@Body data: ActivityTimeResponseData)

    /*****
     * Users Module
     *****/

    @POST("/api/v1/users/email")
    suspend fun sendEmail(@Body data: UsersEmailRequestData)

    @DELETE("api/v1/users")
    suspend fun deleteAccount()

    /*****
     * User Preferences Module
     *****/

    @POST("/api/v1/users_preferences/avatar")
    suspend fun saveLeaderboardAvatar(@Body request: LeaderboardAvatarRequest?): OkResponse

    /*****
     * First Launch Module
     *****/

    @GET("/api/v1/how_you_find_us")
    suspend fun getHowDidYouFindAndAge(): HowDidYouFindAndAgeResponse

    @GET("/api/v1/hows")
    suspend fun getFirstLaunchHows(): HowsResponse

    @GET("/api/v1/lex-test")
    suspend fun getLexicalTestData(): LexicalTestDataResponse

    @GET("/api/v1/users_preferences/first_launch")
    suspend fun getFirstLaunchData(): FirstLaunchResponse

    @POST("/api/v1/users_preferences/how_you_find_us")
    suspend fun saveHowDidYouFind(@Body request: HowDidYouFindRequest)

    @POST("/api/v1/users_preferences/how_you_find_us/age")
    suspend fun saveAge(@Body ageRequest: AgeRequest)

    @POST("/api/v1/users_preferences/hows")
    suspend fun saveFirstLaunchHows(@Body request: HowsRequest)

    @GET("/api/v1/users_preferences/levels")
    suspend fun getUsersLevel(): UsersLevelResponse

    @POST("/api/v1/users_preferences/levels")
    suspend fun saveUsersLevel(@Body request: UsersLevelRequest)

    @POST("/api/v1/users_preferences/notifications")
    suspend fun saveNotifications(@Body request: NotificationRequest)

    @POST("/api/v1/users_preferences/onboarding")
    suspend fun saveOnboardingFinished(): OkResponse

    @POST("/api/v1/users_preferences/practice_goals")
    suspend fun savePracticeGoal(@Body request: PracticeGoalRequest)

    @POST("/api/v1/users_preferences/struggles")
    suspend fun saveUserStruggles(@Body request: StrugglesRequest)

    @POST("/api/v1/users_preferences/topics")
    suspend fun saveFavoriteTopics(@Body request: TopicsRequest)

    @POST("/api/v1/users_preferences/username")
    suspend fun saveUsername(@Body request: UsernameRequest)

    @POST("/api/v1/users_preferences/whys")
    suspend fun saveFirstLaunchWhys(@Body request: WhysRequest)

    @GET("/api/v1/vocab_test")
    suspend fun getVocabularyTestData(): VocabularyTestDataResponse

    @POST("/api/v1/vocab_test")
    suspend fun saveVocabularyTestResult(@Body result: VocabularyTestResult)

    @GET("/api/v1/whys")
    suspend fun getFirstLaunchWhys(): WhysResponse

    @GET("api/v1/struggles")
    suspend fun getStruggles(): StruggleResponse

    /*****
     * Languages Module
     *****/

    @GET("/api/v1/languages")
    suspend fun getSupportedLanguages(): SupportedLanguagesResponse

    @GET("/api/v1/users_preferences/get_selected_languages")
    suspend fun getSelectedLanguages(): SelectedLanguagesResponse

    @POST("/api/v1/users_preferences/languages")
    suspend fun saveLanguage(@Body request: LanguageRequest)

    @DELETE("/api/v1/users_preferences/second_languages")
    suspend fun deleteSecondLanguage(): OkResponse

    @POST("/api/v1/users_preferences/second_languages")
    suspend fun saveSecondLanguage(@Body request: SecondLanguageRequest)

    /*****
     * Subscriptions & Purchases Module
     *****/

    @GET("/api/v1/is_subscribed")
    suspend fun isSubscribed(): SubscriptionInfoData

    @DELETE("/api/v1/personal_offers")
    suspend fun cancelPersonalOffer(): PersonalOffersData

    @GET("/api/v1/personal_offers")
    suspend fun getPersonalOffers(): PersonalOffersData

    @POST("/api/v1/purchases/notify")
    suspend fun notifyWasSubscribed(): SubscriptionInfoData

    @POST("/api/v1/subscription_cancellation_feedback")
    suspend fun sendSubscriptionCancellationFeedback(@Body data: CancelSubscriptionFeedbackData)

    @GET("/api/v1/subscription_cancellation_state")
    suspend fun getSubscriptionCancellationState(): SubscriptionCancellationState

    @DELETE("/api/v1/subscription_cancellation_state")
    suspend fun startWinbackTimer(): OkResponse

    /*****
     * Gift & Promo Module
     *****/

    @PUT("/api/v1/promo/activate/{code}")
    suspend fun activateGiftCode(@Path("code") code: String): GiftCodeActivationResponse

    @POST("/api/v1/promo/generate/{purchase_id}")
    suspend fun generateGiftCode(
        @Path("purchase_id") purchaseId: String?,
        @Body params: GiftCodeGenerationParams?): GiftCodeGenerationResponse

    @GET("/api/v1/promo/list")
    suspend fun getGiftPromoList(): GiftPromoListResponse

    @GET("/api/v1/promo/purchase/list")
    suspend fun getGiftPurchaseList(): GiftPurchaseListResponse

    /*****
     * Family Plan Module
     *****/

    @POST("api/v1/familyplan")
    suspend fun addFamilyPlanAccount(@Body request: FamilyPlanAccountRequest): OkResponse

    @GET("api/v1/familyplan")
    suspend fun getFamilyplanData(): FamilyPlanDataResponse

    @DELETE("api/v1/familyplan/{id}")
    suspend fun deleteFamilyPlanAccount(
        @Path("id") id: Int
    ): OkResponse

    /*****
     * Challenges Module
     *****/

    @GET("api/v1/challenges")
    suspend fun getChallenges(): ChallengeListResponse

    @GET("api/v1/challenges/{challengeId}")
    suspend fun getChallenge(
        @Path("challengeId") challengeId: Int): ChallengeDetailsResponse

    @POST("api/v1/streaks_challenges")
    suspend fun startStreakChallenge(): OkResponse

    /*****
     * Leaderboard Module
     *****/

    @GET("/api/v1/leaderboard")
    suspend fun getLeaderboard(): LeaderboardResponse

    @POST("/api/v1/leaderboard/assign")
    suspend fun startLeaderboardCompetition(): OkResponse

    @GET("/api/v1/leaderboard/avatar_generate")
    suspend fun generateLeaderboardAvatar(): LeaderboardAvatarResponse

    @GET("/api/v1/leaderboard/my_xp")
    suspend fun getLeaderboardMyXp(): LeaderboardMyXpResponse

    @GET("/api/v1/leaderboard/my_xp/notified")
    suspend fun checkLeaderboardResult(): LeaderboardResultResponse

    @POST("/api/v1/leaderboard/my_xp/notified")
    suspend fun notifyLeaderboardResultSeen(): OkResponse

    @GET("/api/v1/leaderboard/username_generate")
    suspend fun generateLeaderboardUsername(): LeaderboardUsernameResponse

    @POST("/api/v1/users_preferences/leaderboard_username")
    suspend fun saveLeaderboardUsername(@Body request: LeaderboardUsernameRequest?): OkResponse


    /*****
     * Courses Module
     *****/

    @GET("/api/v1/courses/{id}")
    suspend fun getCourse(@Path("id") id: Int): CourseData

    /*****
     * Episodes Module
     *****/

    @GET("/api/v1/episodes/{id}")
    suspend fun getEpisode(@Path("id") id: Int): EpisodeData

    @GET("/api/v1/episodes/{id}/journey/{unitId}")
    suspend fun getEpisodeFromJourney(
        @Path("id") id: Int,
        @Path("unitId") unitId: Int): EpisodeData

    /*****
     * Episode Info Module
     *****/

    @GET("/api/v1/episodes_info/{episodeId}")
    suspend fun getEpisodeInfo(
        @Path("episodeId") episodeId: Int): EpisodeInfoData

    @GET("/api/v1/full_episodes_info/{episodeId}")
    suspend fun getFullEpisodeInfo(
        @Path("episodeId") episodeId: Int): FullEpisodeInfoData

    /*****
     * Episode Tips Module
     *****/

    @GET("/api/v1/episode_tips/{episodeId}")
    suspend fun getEpisodeTips(@Path("episodeId") episodeId: Int): TipsData

    @GET("/api/v1/episode_tips/{episodeId}/journey/{unitId}")
    suspend fun getEpisodeTipsFromJourney(
        @Path("episodeId") episodeId: Int,
        @Path("unitId") unitId: Int): TipsData

    @GET("/api/v1/tips/{tipId}")
    suspend fun getTip(@Path("tipId") tipId: Int): TipsData

    @POST("/api/v1/tips_progresses")
    suspend fun saveTipProgress(@Body data: TipsProgressRequestData)

    /*****
     * Practice Progress Module
     *****/

    @GET("/api/v1/course_completed/{courseId}")
    suspend fun checkCourseIsCompleted(@Path("courseId") courseId: Int): CourseCompletedInfo

    @POST("/api/v1/episode_progresses")
    suspend fun saveEpisodesProgress(@Body request: EpisodeProgressRequest)

    @GET("/api/v1/episodes_completed_count")
    suspend fun getEpisodesCompletedCount(): EpisodesCompletedCountData

    @GET("/api/v1/shared_progresses")
    suspend fun getProgressData(): ProgressData

    /*****
     * Pronunciation Module
     *****/

    @GET("/api/v1/episodes_phrases/{episodeId}")
    suspend fun getPhrasesByEpisode(
        @Path("episodeId") episodeId: Int): PronunciationPhrasesData

    @POST("/api/v1/phrase_progresses")
    suspend fun savePhraseProgress(@Body data: PronunciationProgressRequestData)

    @GET("/api/v1/phrases_packs/{packId}/{source}")
    suspend fun getPhrasesByPack(
        @Path("packId") packId: Int,
        @Path("source") source: PhrasesPackSource?): PronunciationPhrasesData

    @GET("/api/v1/speaks/pronunciation")
    suspend fun getPhrasePacks(): PhrasePacksResponse

    /*****
     * Chat Practice Module
     *****/

    @GET("/api/v1/chats")
    suspend fun getReadingChats(): ReadingChatsResponse

    @DELETE("/api/v1/chats/{chatId}/{chatDifficulty}")
    suspend fun deleteChat(
        @Path("chatId") chatId: Int,
        @Path("chatDifficulty") chatDifficulty: String
    ): OkResponse

    @GET("/api/v1/chats/{chatId}/{chatDifficulty}")
    suspend fun getChatDetails(
        @Path("chatId") chatId: Int,
        @Path("chatDifficulty") chatDifficulty: String?): ChatDetails

    @POST("/api/v2/chats/{phraseId}/{chatDifficulty}")
    @Multipart
    suspend fun saveChatPhraseProgress(
        @Path("phraseId") phraseId: Int,
        @Path("chatDifficulty") chatDifficulty: String?,
        @Part audioPart: MultipartBody.Part?,
        @Part videoPart: MultipartBody.Part?,
        @Part previewPart: MultipartBody.Part?,
        @Part intonationPart: MultipartBody.Part?,
        @PartMap paramsMap: MutableMap<String, RequestBody>?): ChatPhraseProgressResponse

    /*****
     * Speak & Free Speaking Module
     *****/

    @GET("/api/v1/speaks/experiences")
    suspend fun getCourses(): CoursesResponse

    @GET("/api/v3/speaks")
    suspend fun getSpeakData(): SpeakResponse

    @GET("/api/v2/speaks/ai_chats")
    suspend fun getFreeSpeakingByTopics(): FreeSpeakingByTopicsResponse

    @GET("/api/v1/free_speaking/program")
    suspend fun getFreeSpeakingProgram(): FreeSpeakingProgramResponse

    @POST("/api/v1/free_speaking_hint")
    suspend fun freeSpeakingHint(
        @Body request: FreeSpeakingHintRequest?,
        @Query("is_user") isUser: Int): StringResponse

    @POST("/api/v1/free_speaking_translate")
    suspend fun freeSpeakingTranslate(
        @Body request: FreeSpeakingTranslateRequest?): StringResponse

    @GET("/api/v4/free_speaking_category_topics/{category_id}")
    suspend fun getFreeSpeakingCategoryTopics(
        @Path("category_id") categoryId: Int): FreeSpeakingCategoryTopicsResponse

    @PUT("/api/v6/free_speaking/{chat_id}")
    @Multipart
    suspend fun saveFreeSpeakingProgress(
        @Path("chat_id") chatId: Int,
        @Part audioPart: MultipartBody.Part?,
        @Part videoPart: MultipartBody.Part?,
        @Part previewPart: MultipartBody.Part?,
        @PartMap paramsMap: MutableMap<String, RequestBody>?): FreeSpeakingProgressResponse

    @DELETE("/api/v6/free_speaking/{topic_id}")
    suspend fun deleteFreeSpeakingChat(
        @Path("topic_id") topicId: Int,
        @Query("is_user") isUser: Int
    ): OkResponse

    @GET("/api/v6/free_speaking/{topic_id}")
    suspend fun getFreeSpeakingChatDetails(
        @Path("topic_id") topicId: Int,
        @Query("is_user") isUser: Int): FreeSpeakingChatDetails

    /*****
     * AI Content Module
     *****/

    @GET("/api/v1/ai_content/chat/list")
    suspend fun getGeneratedAiChatList(): GeneratedAiChatListResponse

    @GET("/api/v1/ai_content/chat/search/prompt")
    suspend fun getAiContentSearchPrompts(): AiContentSearchPromptsResponse

    @POST("/api/v1/ai_content/grammar/exercises/generate")
    suspend fun generateAiGrammarExercise(
        @Body request: AiContentGenerateRequest?): AiContentGenerateResponse

    @GET("/api/v1/ai_content/grammar/exercises/{id}")
    suspend fun getAiGrammarExercise(
        @Path("id") id: Int): WordsPracticeDataResponse

    @GET("/api/v1/ai_content/grammar_speaking/generate/{id}")
    suspend fun generateAiGrammarSpeaking(
        @Path("id") id: Int): AiGenerateGrammarSpeakingResponse

    @GET("/api/v1/ai_content/history")
    suspend fun getAiSearchHistory(
        @Query("p") p: Int): AiSearchHistoryResponse

    @POST("/api/v1/ai_content/phrase/generate")
    suspend fun generateAiPronunciation(
        @Body request: AiContentGenerateRequest?): AiContentGenerateResponse

    @GET("/api/v1/ai_content/phrase/list/{packId}")
    suspend fun getAiPronunciationList(
        @Path("packId") packId: Int): PronunciationPhrasesData

    @POST("/api/v1/ai_content/words/generate")
    suspend fun generateAiWords(
        @Body request: AiContentGenerateRequest?): AiContentGenerateResponse

    @GET("/api/v1/ai_content/words/list/{packId}")
    suspend fun getAiWordsList(
        @Path("packId") packId: Int): WordsToLearnDataResponse

    @POST("/api/v3/ai_content/chat/generate")
    suspend fun generateAiChat(
        @Body request: AiContentGenerateRequest?): AiContentGenerateResponse

    @GET("/api/v3/ai_content/last")
    suspend fun getLastGeneratedAiContent(): GeneratedAiContentResponse

    /*****
     * Grammar Module
     *****/

    @GET("/api/v1/grammar-test")
    suspend fun getGrammarTestData(): GrammarTestDataResponse

    @POST("api/v1/grammar/exercise/set")
    suspend fun postGrammarTopicProgress(@Body request: GrammarTopicResultRequest)

    @GET("api/v1/grammar/exercises/{id}")
    suspend fun getGrammarTopic(
        @Path("id") id: Int,
        @Query("program_id") programId: Int): WordsPracticeDataResponse

    @POST("api/v1/grammar/history/set")
    suspend fun postGrammarHistory(@Body request: GrammarHistoryRequest): OkResponse

    @GET("api/v1/grammar/program")
    suspend fun getGrammarProgram(): GrammarProgramResponse

    @PUT("api/v1/grammar/speaking/task/compare/{task_id}")
    suspend fun putGrammarSpeakingCompare(
        @Path("task_id") taskid: Int,
        @Body request: GrammarSpeakingCompareRequest): GrammarSpeakingCompareResponse

    @POST("api/v1/grammar/speaking/task/{task_id}")
    suspend fun postGrammarSpeakingProgress(
        @Path("task_id") taskId: Int,
        @Body request: GrammarSpeakingProgressRequest): GrammarSpeakingProgressResponse

    @DELETE("api/v1/grammar/speaking/{id}")
    suspend fun deleteGrammarSpeaking(@Path("id") id: Int): OkResponse

    @GET("api/v1/grammar/speaking/{id}")
    suspend fun getGrammarSpeaking(
        @Path("id") id: Int,
        @Query("program_id") programId: Int): GrammarSpeakingResponse

    @GET("api/v1/grammar/speaking/{id}")
    suspend fun getGrammarSpeaking(
        @Path("id") id: Int): GrammarSpeakingResponse

    @GET("api/v1/grammar/theory/{id}")
    suspend fun getGrammarTheoryById(
        @Path("id") id: Int): GrammarTheoryResponse

    @GET("api/v1/grammar/theory/{id}")
    suspend fun getGrammarTheoryByIdAndProgramId(
        @Path("id") id: Int,
        @Query("program_id") programId: Int): GrammarTheoryResponse

    @POST("api/v1/grammar/theory/{id}")
    suspend fun postGrammarTheoryProgress(@Path("id") id: Int): OkResponse

    @GET("api/v1/grammar/theory_by_speaking/{id}")
    suspend fun getGrammarTheoryByAiContentId(
        @Path("id") id: Int): GrammarTheoryResponse

    /*****
     * Journey Module
     *****/

    @POST("/api/v1/journey_item_feedback")
    suspend fun sendJourneyItemFeedback(@Body data: JourneyItemFeedbackRequestData)

    @GET("/api/v1/journeys/updates/{unitId}/{currentItemType}/{currentItemState}")
    suspend fun checkJourneyUpdates(
        @Path("unitId") unitId: Int,
        @Path("currentItemType") type: String,
        @Path("currentItemState") state: String
    ): JourneyUpdates

    @POST("/api/v2/journey_item_feedback")
    suspend fun sendNewJourneyItemFeedback(@Body data: NewJourneyItemFeedbackRequestData)

    @GET("/api/v2/journeys")
    suspend fun getJourneysV2(): JourneyResponse

    @POST("/api/v3/journeys")
    suspend fun saveJourneyV3ItemProgress(@Body request: JourneyItemProgressRequest?): OkResponse

    @GET("/api/v3/journeys/flow_version")
    suspend fun getJourneyFlowVersion(): JourneyFlowVersionResponse

    @GET("/api/v3/journeys/words/{item_id}")
    suspend fun getJourneyWordsPracticeData(
        @Path("item_id") itemId: Int): WordsPracticeDataResponse

    @GET("/api/v3/journeys/words/{item_id}")
    suspend fun getJourneyWordsToLearn(
        @Path("item_id") itemId: Int): WordsToLearnDataResponse

    @POST("/api/v3/journeys/words/{item_id}")
    suspend fun saveJourneyWordsState(
        @Path("item_id") itemId: Int,
        @Body request: JourneyWordsProgressRequest?): OkResponse

    @GET("/api/v4/journeys")
    suspend fun getJourneysV4(): JourneyResponseV4

    @GET("/api/v4/journeys/disabled")
    suspend fun getJourneyItemTypes(): JourneyItemTypesResponse

    @PUT("/api/v4/journeys/disabled")
    suspend fun saveJourneyItemType(@Body data: JourneyItemTypeData?): OkResponse

    @POST("/api/v4/journeys/disabled")
    suspend fun saveJourneyItemTypes(@Body request: JourneySaveItemTypesRequest?): OkResponse

    @GET("/api/v4/journeys/sections")
    suspend fun getJourneysSections(): JourneySectionsResponse

    @GET("/api/v4/journeys/{sectionId}")
    suspend fun getJourneysV4(
        @Path("sectionId") sectionId: Int): JourneyResponseV4

    /*****
     * Words Module
     *****/

    @GET("/api/v1/prepare_unspeakable")
    suspend fun prepareUnspeakable(): OkResponse

    @POST("/api/v1/create_users_unspeakable_category")
    suspend fun createWordsUserPack(
        @Body request: WordsUserPackDataRequest
    ): WordsUserPackDataResponse

    @DELETE("/api/v1/delete_users_unspeakable_category/{packId}")
    suspend fun deleteCollection(@Path("packId") packId: Int): OkResponse

    @GET("/api/v1/get_unspeakable_count")
    suspend fun getWordsUpdateData(): WordsUpdateDataResponse

    @GET("/api/v1/get_unspeakable_pack_words/{packId}")
    suspend fun getBuiltInWordsPack(
        @Path("packId") packId: Int,
        @Query("sort_by") sortBy: String?): WordsBuiltInPackResponse

    @GET("/api/v1/get_unspeakable_progress/completed")
    suspend fun getCompletedWords(
        @Query("sort_by") sortBy: String?): WordsCompletedPackResponse

    @GET("/api/v1/get_unspeakable_progress/in_progress")
    suspend fun getInProgressWords(
        @Query("sort_by") sortBy: String?): WordsInProgressPackResponse

    @POST("/api/v1/set_unspeakable_word")
    suspend fun saveWordsPracticeResult(@Body request: WordsPracticeResultRequest)

    @POST("/api/v1/unspeakable_stat_retrieve")
    suspend fun retrieveWordsPracticeStatistics(
        @Body request: WordsPracticeStatisticsRequest): WordsPracticeStatisticsResponse

    @PUT("/api/v1/update_users_unspeakable_category/{packId}")
    suspend fun updateWordsUserPack(
        @Path("packId") packId: Int,
        @Body request: WordsUserPackDataRequest?): WordsUserPackDataResponse

    @POST("/api/v1/users_preferences/unspeakable")
    suspend fun saveDailyWordsCount(@Body request: DailyWordsCountRequest)

    @POST("/api/v1/users_unspeakable_category_word/{packId}")
    suspend fun addWordToCollection(
        @Path("packId") packId: Int,
        @Body request: AddWordToCollectionRequest
    ): OkResponse

    @DELETE("/api/v1/users_unspeakable_category_word/{packId}/{wordId}")
    suspend fun deleteWordFromCollection(
        @Path("packId") packId: Int,
        @Path("wordId") wordId: Int): OkResponse

    @DELETE("/api/v1/users_unspeakable_fav_word/{wordId}")
    suspend fun deleteWordFromFavorites(
        @Path("wordId") wordId: Int): OkResponse

    @GET("/api/v2/get_unspeakable_categories")
    suspend fun getWordsCollectionsData(): WordsCollectionsDataResponse

    @GET("/api/v2/get_users_unspeakable_category_words/{packId}")
    suspend fun getUserWordsPack(
        @Path("packId") packId: Int,
        @Query("sort_by") sortBy: String?): WordsUserPackResponse

    @GET("/api/v2/get_users_unspeakable_fav_words")
    suspend fun getFavoriteWordsPack(
        @Query("sort_by") sortBy: String?): WordsUserPackResponse

    @GET("/api/v2/unspeakable")
    suspend fun getWordsToLearn(
        @Query("use_word_from_widget") userWordFromWidget: Int,
        @Query("ab_test_state") abTestState: String?): WordsToLearnDataResponse

    @POST("/api/v2/unspeakable")
    suspend fun saveSelectedWords(@Body request: SelectWordsRequest)

    @GET("/api/v3/get_unspeakable_data")
    suspend fun getWordsData(): WordsDataResponse

    @POST("/api/v3/unspeakable_practice_retrieve")
    suspend fun startWordsPractice(@Body request: WordsPracticeRequest?): WordsPracticeDataResponse

    /*****
     * Favorites Module
     *****/

    @POST("/api/v1/favorites/{id}")
    suspend fun addWordToFavorites(@Path("id") id: Int): OkResponse

    @POST("/api/v1/sentence_to_words")
    suspend fun sentenceToWords(@Body request: SentenceToWordsRequest?): SentenceToWordsResponse

    /*****
     * Study Buddy Module
     *****/

    @GET("/api/v1/languages/buddy")
    suspend fun getStudyBuddyLanguages(): SupportedLanguagesResponse

    @GET("/api/v1/study_buddy")
    suspend fun getStudyBuddyData(
        @Query("collaborative") collaborative: Int): StudyBuddyDataResponse

    @POST("/api/v1/study_buddy/finished")
    suspend fun notifyStudyBuddyFinished()

    @GET("/api/v1/study_buddy/is_available")
    suspend fun getStudyBuddyIsAvailable(): StudyBuddyIsAvailableResponse

    @POST("/api/v1/study_buddy/update_statistics")
    suspend fun saveStudyBuddyPhraseStatistics(@Body request: StudyBuddyPhraseStatisticsRequest)

    @GET("/api/v1/study_buddy/voice_overs")
    suspend fun getStudyBuddyVoiceOvers(): StudyBuddyVoiceOversResponse

    /*****
     * Watch Module
     *****/

    @GET("/api/v1/watch_packs/{packId}")
    suspend fun getWatchPackById(
        @Path("packId") packId: Int): WatchPackData

    @GET("/api/v1/watch_videos/{videoId}")
    suspend fun getWatchVideo(@Path("videoId") videoId: Int): TipsData

    @POST("/api/v1/watch_videos_progresses")
    suspend fun saveWatchVideoProgress(@Body data: WatchVideoProgressRequestData)

    /** Raw GET (dev data capture): returns the server JSON unchanged. */
    @GET
    suspend fun rawGet(@retrofit2.http.Url url: String): okhttp3.ResponseBody

    @GET("/api/v2/watch_packs")
    suspend fun getWatchPacks(): WatchPacksData

    /*****
     * Youtube Module
     *****/

    @GET("/api/v1/youtube_videos")
    suspend fun getYoutubeVideos(): YoutubeVideoData

    /*****
     * Widgets Module
     *****/

    @GET("/api/v1/widgets/words")
    suspend fun getDailyWordsWidgetData(): DailyWordsWidgetDataResponse

    /*****
     * Notifications Module
     *****/

    @GET("/api/v1/notifications_info")
    suspend fun getNotificationInfo(): NotificationInfo

    @POST("/api/v1/push_notifications")
    suspend fun registerFcmToken(@Body data: FcmTokenData?): OkResponse

    /*****
     * Feedback Module
     *****/

    @POST("/api/v1/chat_feedback")
    suspend fun sendChatFeedback(@Body data: ChatFeedbackRequestData)

    @POST("/api/v1/course_feedback")
    suspend fun sendCourseFeedback(@Body data: CourseFeedbackRequestData)

    @POST("/api/v1/episode_feedback")
    suspend fun sendEpisodeFeedback(@Body data: EpisodeFeedbackRequestData)

    @POST("/api/v1/universal_feedback")
    suspend fun sendUniversalFeedback(@Body data: UniversalFeedbackRequestData)

    @POST("/api/v1/unspeakable_item_feedback")
    suspend fun sendUnspeakableItemFeedback(@Body data: UnspeakableItemFeedbackRequestData)

    /*****
     * Issues Module
     *****/

    @POST("/api/v1/issues")
    suspend fun sendIssue(@Body data: IssueRequestData)

    /*****
     * FAQ Module
     *****/

    @GET("/api/v1/faq")
    suspend fun getFaq(): FaqResponse

    /*****
     * Inbox Module
     *****/

    @GET("/api/v1/inbox")
    suspend fun getInbox(): InboxResponseData

    /*****
     * Recent Module
     *****/

    @GET("/api/v1/recents")
    suspend fun getRecent(): RecentData
}