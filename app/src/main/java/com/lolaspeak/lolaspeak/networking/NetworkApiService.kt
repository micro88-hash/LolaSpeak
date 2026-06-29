package com.lolaspeak.lolaspeak.networking

import androidx.media3.common.MimeTypes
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
import java.util.Map
import kotlin.Unit
import kotlin.coroutines.Continuation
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

    suspend fun activateGiftCode(str: @Path("code") String): Any
    suspend fun addFamilyPlanAccount(familyPlanAccountRequest: @Body FamilyPlanAccountRequest): Any
    suspend fun addWordToCollection(i: @Path("packId") int, addWordToCollectionRequest: @Body AddWordToCollectionRequest): Any
    suspend fun addWordToFavorites(i: @Path("id") int): Any
    suspend fun cancelPersonalOffer(): Any
    suspend fun checkCourseIsCompleted(i: @Path("courseId") int): Any
    suspend fun checkJourneyUpdates(i: @Path("unitId") int, str: @Path("currentItemType") String, str2: @Path("currentItemState") String): Any
    suspend fun checkLeaderboardResult(): Any
    suspend fun createWordsUserPack(wordsUserPackDataRequest: @Body WordsUserPackDataRequest): Any
    suspend fun deleteAccount(): Any
    suspend fun deleteChat(i: @Path("chatId") int, str: @Path("chatDifficulty") String): Any
    suspend fun deleteCollection(i: @Path("packId") int): Any
    suspend fun deleteFamilyPlanAccount(i: @Path("id") int): Any
    suspend fun deleteFreeSpeakingChat(i: @Path("topic_id") int, i2: @Query("is_user") int): Any
    suspend fun deleteGrammarSpeaking(i: @Path("id") int): Any
    suspend fun deleteSecondLanguage(): Any
    suspend fun deleteWordFromCollection(i: @Path("packId") int, i2: @Path("wordId") int): Any
    suspend fun deleteWordFromFavorites(i: @Path("wordId") int): Any
    suspend fun freeSpeakingHint(freeSpeakingHintRequest: @Body FreeSpeakingHintRequest, i: @Query("is_user") int): Any
    suspend fun freeSpeakingTranslate(freeSpeakingTranslateRequest: @Body FreeSpeakingTranslateRequest): Any
    suspend fun generateAiChat(aiContentGenerateRequest: @Body AiContentGenerateRequest): Any
    suspend fun generateAiGrammarExercise(aiContentGenerateRequest: @Body AiContentGenerateRequest): Any
    suspend fun generateAiGrammarSpeaking(i: @Path("id") int): Any
    suspend fun generateAiPronunciation(aiContentGenerateRequest: @Body AiContentGenerateRequest): Any
    suspend fun generateAiWords(aiContentGenerateRequest: @Body AiContentGenerateRequest): Any
    suspend fun generateGiftCode(str: @Path("purchase_id") String, giftCodeGenerationParams: @Body GiftCodeGenerationParams): Any
    suspend fun generateLeaderboardAvatar(): Any
    suspend fun generateLeaderboardUsername(): Any
    suspend fun getAchievementsProgress(): Any
    suspend fun getAiContentSearchPrompts(): Any
    suspend fun getAiGrammarExercise(i: @Path("id") int): Any
    suspend fun getAiPronunciationList(i: @Path("packId") int): Any
    suspend fun getAiSearchHistory(i: @Query("p") int): Any
    suspend fun getAiWordsList(i: @Path("packId") int): Any
    suspend fun getBuiltInWordsPack(i: @Path("packId") int, str: @Query("sort_by") String): Any
    suspend fun getChallenge(i: @Path("challengeId") int): Any
    suspend fun getChallenges(): Any
    suspend fun getChatDetails(i: @Path("chatId") int, str: @Path("chatDifficulty") String): Any
    suspend fun getCompletedWords(str: @Query("sort_by") String): Any
    suspend fun getCourse(i: @Path("id") int): Any
    suspend fun getCourses(): Any
    suspend fun getDailyWordsWidgetData(): Any
    suspend fun getEpisode(i: @Path("id") int): Any
    suspend fun getEpisodeFromJourney(i: @Path("id") int, i2: @Path("unitId") int): Any
    suspend fun getEpisodeInfo(i: @Path("episodeId") int): Any
    suspend fun getEpisodeTips(i: @Path("episodeId") int): Any
    suspend fun getEpisodeTipsFromJourney(i: @Path("episodeId") int, i2: @Path("unitId") int): Any
    suspend fun getEpisodesCompletedCount(): Any
    suspend fun getFamilyplanData(): Any
    suspend fun getFaq(): Any
    suspend fun getFavoriteWordsPack(str: @Query("sort_by") String): Any
    suspend fun getFirstLaunchData(): Any
    suspend fun getFirstLaunchHows(): Any
    suspend fun getFirstLaunchWhys(): Any
    suspend fun getFreeSpeakingByTopics(): Any
    suspend fun getFreeSpeakingCategoryTopics(i: @Path("category_id") int): Any
    suspend fun getFreeSpeakingChatDetails(i: @Path("topic_id") int, i2: @Query("is_user") int): Any
    suspend fun getFreeSpeakingProgram(): Any
    suspend fun getFullEpisodeInfo(i: @Path("episodeId") int): Any
    suspend fun getGeneratedAiChatList(): Any
    suspend fun getGiftPromoList(): Any
    suspend fun getGiftPurchaseList(): Any
    suspend fun getGrammarProgram(): Any
    suspend fun getGrammarSpeaking(i: @Path("id") int, i2: @Query("program_id") int): Any
    suspend fun getGrammarSpeaking(i: @Path("id") int): Any
    suspend fun getGrammarTestData(): Any
    suspend fun getGrammarTheoryByAiContentId(i: @Path("id") int): Any
    suspend fun getGrammarTheoryById(i: @Path("id") int): Any
    suspend fun getGrammarTheoryByIdAndProgramId(i: @Path("id") int, i2: @Query("program_id") int): Any
    suspend fun getGrammarTopic(i: @Path("id") int, i2: @Query("program_id") int): Any
    suspend fun getHowDidYouFindAndAge(): Any
    suspend fun getInProgressWords(str: @Query("sort_by") String): Any
    suspend fun getInbox(): Any
    suspend fun getJourneyFlowVersion(): Any
    suspend fun getJourneyItemTypes(): Any
    suspend fun getJourneyWordsPracticeData(i: @Path("item_id") int): Any
    suspend fun getJourneyWordsToLearn(i: @Path("item_id") int): Any
    suspend fun getJourneysSections(): Any
    suspend fun getJourneysV2(): Any
    suspend fun getJourneysV4(i: @Path("sectionId") int): Any
    suspend fun getJourneysV4(): Any
    suspend fun getLastGeneratedAiContent(): Any
    suspend fun getLeaderboard(): Any
    suspend fun getLeaderboardMyXp(): Any
    suspend fun getLexicalTestData(): Any
    suspend fun getNotificationInfo(): Any
    suspend fun getPersonalOffers(): Any
    suspend fun getPhrasePacks(): Any
    suspend fun getPhrasesByEpisode(i: @Path("episodeId") int): Any
    suspend fun getPhrasesByPack(i: @Path("packId") int, phrasesPackSource: @Path("source") PhrasesPackSource): Any
    suspend fun getProgressData(): Any
    suspend fun getReadingChats(): Any
    suspend fun getRecent(): Any
    suspend fun getSelectedLanguages(): Any
    suspend fun getSpeakData(): Any
    suspend fun getStruggles(): Any
    suspend fun getStudyBuddyData(i: @Query("collaborative") int): Any
    suspend fun getStudyBuddyIsAvailable(): Any
    suspend fun getStudyBuddyLanguages(): Any
    suspend fun getStudyBuddyVoiceOvers(): Any
    suspend fun getSubscriptionCancellationState(): Any
    suspend fun getSupportedLanguages(): Any
    suspend fun getTip(i: @Path("tipId") int): Any
    suspend fun getUserWordsPack(i: @Path("packId") int, str: @Query("sort_by") String): Any
    suspend fun getUsersLevel(): Any
    suspend fun getVocabularyTestData(): Any
    suspend fun getWatchPackById(i: @Path("packId") int): Any
    suspend fun getWatchPacks(): Any
    suspend fun getWatchVideo(i: @Path("videoId") int): Any
    suspend fun getWordsCollectionsData(): Any
    suspend fun getWordsData(): Any
    suspend fun getWordsToLearn(i: @Query("use_word_from_widget") int, str: @Query("ab_test_state") String): Any
    suspend fun getWordsUpdateData(): Any
    suspend fun getYoutubeVideos(): Any
    suspend fun healthCheck(i: @Query("secs_from_gmt") int): Any
    suspend fun increaseActivityTime(activityTimeResponseData: @Body ActivityTimeResponseData): Any
    suspend fun isSubscribed(): Any
    suspend fun notifyLeaderboardResultSeen(): Any
    suspend fun notifyStudyBuddyFinished(): Any
    suspend fun notifyWasSubscribed(): Any
    suspend fun postGrammarHistory(grammarHistoryRequest: @Body GrammarHistoryRequest): Any
    suspend fun postGrammarSpeakingProgress(i: @Path("task_id") int, grammarSpeakingProgressRequest: @Body GrammarSpeakingProgressRequest): Any
    suspend fun postGrammarTheoryProgress(i: @Path("id") int): Any
    suspend fun postGrammarTopicProgress(grammarTopicResultRequest: @Body GrammarTopicResultRequest): Any
    suspend fun prepareUnspeakable(): Any
    suspend fun putGrammarSpeakingCompare(i: @Path("task_id") int, grammarSpeakingCompareRequest: @Body GrammarSpeakingCompareRequest): Any
    suspend fun registerFcmToken(fcmTokenData: @Body FcmTokenData): Any
    suspend fun retrieveWordsPracticeStatistics(wordsPracticeStatisticsRequest: @Body WordsPracticeStatisticsRequest): Any
    suspend fun saveAge(ageRequest: @Body AgeRequest): Any
    suspend fun saveChatPhraseProgress(i: @Path("phraseId") int, str: @Path("chatDifficulty") String, part: Part, part2: Part, part3: Part, part4: Part, map: @PartMap Map<String, RequestBody>): Any
    suspend fun saveDailyWordsCount(dailyWordsCountRequest: @Body DailyWordsCountRequest): Any
    suspend fun saveEpisodesProgress(episodeProgressRequest: @Body EpisodeProgressRequest): Any
    suspend fun saveFavoriteTopics(topicsRequest: @Body TopicsRequest): Any
    suspend fun saveFirstLaunchHows(howsRequest: @Body HowsRequest): Any
    suspend fun saveFirstLaunchWhys(whysRequest: @Body WhysRequest): Any
    suspend fun saveFreeSpeakingProgress(i: @Path("chat_id") int, part: Part, part2: Part, part3: Part, map: @PartMap Map<String, RequestBody>): Any
    suspend fun saveHowDidYouFind(howDidYouFindRequest: @Body HowDidYouFindRequest): Any
    suspend fun saveJourneyItemType(journeyItemTypeData: @Body JourneyItemTypeData): Any
    suspend fun saveJourneyItemTypes(journeySaveItemTypesRequest: @Body JourneySaveItemTypesRequest): Any
    suspend fun saveJourneyV3ItemProgress(journeyItemProgressRequest: @Body JourneyItemProgressRequest): Any
    suspend fun saveJourneyWordsState(i: @Path("item_id") int, journeyWordsProgressRequest: @Body JourneyWordsProgressRequest): Any
    suspend fun saveLanguage(languageRequest: @Body LanguageRequest): Any
    suspend fun saveLeaderboardAvatar(leaderboardAvatarRequest: @Body LeaderboardAvatarRequest): Any
    suspend fun saveLeaderboardUsername(leaderboardUsernameRequest: @Body LeaderboardUsernameRequest): Any
    suspend fun saveNotifications(notificationRequest: @Body NotificationRequest): Any
    suspend fun saveOnboardingFinished(): Any
    suspend fun savePhraseProgress(pronunciationProgressRequestData: @Body PronunciationProgressRequestData): Any
    suspend fun savePracticeGoal(practiceGoalRequest: @Body PracticeGoalRequest): Any
    suspend fun saveSecondLanguage(secondLanguageRequest: @Body SecondLanguageRequest): Any
    suspend fun saveSelectedWords(selectWordsRequest: @Body SelectWordsRequest): Any
    suspend fun saveStudyBuddyPhraseStatistics(studyBuddyPhraseStatisticsRequest: @Body StudyBuddyPhraseStatisticsRequest): Any
    suspend fun saveTipProgress(tipsProgressRequestData: @Body TipsProgressRequestData): Any
    suspend fun saveUserStruggles(strugglesRequest: @Body StrugglesRequest): Any
    suspend fun saveUsername(usernameRequest: @Body UsernameRequest): Any
    suspend fun saveUsersLevel(usersLevelRequest: @Body UsersLevelRequest): Any
    suspend fun saveVocabularyTestResult(vocabularyTestResult: @Body VocabularyTestResult): Any
    suspend fun saveWatchVideoProgress(watchVideoProgressRequestData: @Body WatchVideoProgressRequestData): Any
    suspend fun saveWordsPracticeResult(wordsPracticeResultRequest: @Body WordsPracticeResultRequest): Any
    suspend fun sendChatFeedback(chatFeedbackRequestData: @Body ChatFeedbackRequestData): Any
    suspend fun sendCourseFeedback(courseFeedbackRequestData: @Body CourseFeedbackRequestData): Any
    suspend fun sendEmail(usersEmailRequestData: @Body UsersEmailRequestData): Any
    suspend fun sendEpisodeFeedback(episodeFeedbackRequestData: @Body EpisodeFeedbackRequestData): Any
    suspend fun sendIssue(issueRequestData: @Body IssueRequestData): Any
    suspend fun sendJourneyItemFeedback(journeyItemFeedbackRequestData: @Body JourneyItemFeedbackRequestData): Any
    suspend fun sendNewJourneyItemFeedback(newJourneyItemFeedbackRequestData: @Body NewJourneyItemFeedbackRequestData): Any
    suspend fun sendSubscriptionCancellationFeedback(cancelSubscriptionFeedbackData: @Body CancelSubscriptionFeedbackData): Any
    suspend fun sendUniversalFeedback(universalFeedbackRequestData: @Body UniversalFeedbackRequestData): Any
    suspend fun sendUnspeakableItemFeedback(unspeakableItemFeedbackRequestData: @Body UnspeakableItemFeedbackRequestData): Any
    suspend fun sentenceToWords(sentenceToWordsRequest: @Body SentenceToWordsRequest): Any
    suspend fun startLeaderboardCompetition(): Any
    suspend fun startStreakChallenge(): Any
    suspend fun startWinbackTimer(): Any
    suspend fun startWordsPractice(wordsPracticeRequest: @Body WordsPracticeRequest): Any
    suspend fun updateWordsUserPack(i: @Path("packId") int, wordsUserPackDataRequest: @Body WordsUserPackDataRequest): Any
}
