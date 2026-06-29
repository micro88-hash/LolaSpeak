package com.lolaspeak.lolaspeak.networking;

import androidx.media3.common.MimeTypes;
import com.lolaspeak.lolaspeak.networking.model.achievements.AchievementsProgressData;
import com.lolaspeak.lolaspeak.networking.model.activitytime.ActivityTimeResponseData;
import com.lolaspeak.lolaspeak.networking.model.cancelsubscription.CancelSubscriptionFeedbackData;
import com.lolaspeak.lolaspeak.networking.model.cancelsubscription.SubscriptionCancellationState;
import com.lolaspeak.lolaspeak.networking.model.challenges.ChallengeDetailsResponse;
import com.lolaspeak.lolaspeak.networking.model.challenges.ChallengeListResponse;
import com.lolaspeak.lolaspeak.networking.model.chatpractice.ChatDetails;
import com.lolaspeak.lolaspeak.networking.model.chatpractice.ChatPhraseProgressResponse;
import com.lolaspeak.lolaspeak.networking.model.chatpractice.FreeSpeakingChatDetails;
import com.lolaspeak.lolaspeak.networking.model.chatpractice.FreeSpeakingHintRequest;
import com.lolaspeak.lolaspeak.networking.model.chatpractice.FreeSpeakingProgressResponse;
import com.lolaspeak.lolaspeak.networking.model.chatpractice.FreeSpeakingTranslateRequest;
import com.lolaspeak.lolaspeak.networking.model.common.OkResponse;
import com.lolaspeak.lolaspeak.networking.model.common.StringResponse;
import com.lolaspeak.lolaspeak.networking.model.episodeinfo.EpisodeInfoData;
import com.lolaspeak.lolaspeak.networking.model.episodeinfo.FullEpisodeInfoData;
import com.lolaspeak.lolaspeak.networking.model.episodes.CourseData;
import com.lolaspeak.lolaspeak.networking.model.episodetips.TipsData;
import com.lolaspeak.lolaspeak.networking.model.familyplan.FamilyPlanAccountRequest;
import com.lolaspeak.lolaspeak.networking.model.familyplan.FamilyPlanDataResponse;
import com.lolaspeak.lolaspeak.networking.model.faq.FaqResponse;
import com.lolaspeak.lolaspeak.networking.model.favorites.AddWordToCollectionRequest;
import com.lolaspeak.lolaspeak.networking.model.favorites.SentenceToWordsRequest;
import com.lolaspeak.lolaspeak.networking.model.favorites.SentenceToWordsResponse;
import com.lolaspeak.lolaspeak.networking.model.feedbacks.ChatFeedbackRequestData;
import com.lolaspeak.lolaspeak.networking.model.feedbacks.CourseFeedbackRequestData;
import com.lolaspeak.lolaspeak.networking.model.feedbacks.EpisodeFeedbackRequestData;
import com.lolaspeak.lolaspeak.networking.model.feedbacks.JourneyItemFeedbackRequestData;
import com.lolaspeak.lolaspeak.networking.model.feedbacks.NewJourneyItemFeedbackRequestData;
import com.lolaspeak.lolaspeak.networking.model.feedbacks.UniversalFeedbackRequestData;
import com.lolaspeak.lolaspeak.networking.model.feedbacks.UnspeakableItemFeedbackRequestData;
import com.lolaspeak.lolaspeak.networking.model.firstlaunch.AgeRequest;
import com.lolaspeak.lolaspeak.networking.model.firstlaunch.FirstLaunchResponse;
import com.lolaspeak.lolaspeak.networking.model.firstlaunch.GrammarTestDataResponse;
import com.lolaspeak.lolaspeak.networking.model.firstlaunch.HowDidYouFindAndAgeResponse;
import com.lolaspeak.lolaspeak.networking.model.firstlaunch.HowDidYouFindRequest;
import com.lolaspeak.lolaspeak.networking.model.firstlaunch.HowsRequest;
import com.lolaspeak.lolaspeak.networking.model.firstlaunch.HowsResponse;
import com.lolaspeak.lolaspeak.networking.model.firstlaunch.LexicalTestDataResponse;
import com.lolaspeak.lolaspeak.networking.model.firstlaunch.NotificationRequest;
import com.lolaspeak.lolaspeak.networking.model.firstlaunch.PracticeGoalRequest;
import com.lolaspeak.lolaspeak.networking.model.firstlaunch.StruggleResponse;
import com.lolaspeak.lolaspeak.networking.model.firstlaunch.StrugglesRequest;
import com.lolaspeak.lolaspeak.networking.model.firstlaunch.TopicsRequest;
import com.lolaspeak.lolaspeak.networking.model.firstlaunch.UsernameRequest;
import com.lolaspeak.lolaspeak.networking.model.firstlaunch.UsersLevelRequest;
import com.lolaspeak.lolaspeak.networking.model.firstlaunch.WhysRequest;
import com.lolaspeak.lolaspeak.networking.model.firstlaunch.WhysResponse;
import com.lolaspeak.lolaspeak.networking.model.gift.GiftCodeActivationResponse;
import com.lolaspeak.lolaspeak.networking.model.gift.GiftCodeGenerationParams;
import com.lolaspeak.lolaspeak.networking.model.gift.GiftCodeGenerationResponse;
import com.lolaspeak.lolaspeak.networking.model.gift.GiftPromoListResponse;
import com.lolaspeak.lolaspeak.networking.model.gift.GiftPurchaseListResponse;
import com.lolaspeak.lolaspeak.networking.model.grammar.GrammarHistoryRequest;
import com.lolaspeak.lolaspeak.networking.model.grammar.GrammarProgramResponse;
import com.lolaspeak.lolaspeak.networking.model.grammar.GrammarSpeakingCompareRequest;
import com.lolaspeak.lolaspeak.networking.model.grammar.GrammarSpeakingCompareResponse;
import com.lolaspeak.lolaspeak.networking.model.grammar.GrammarSpeakingProgressRequest;
import com.lolaspeak.lolaspeak.networking.model.grammar.GrammarSpeakingProgressResponse;
import com.lolaspeak.lolaspeak.networking.model.grammar.GrammarSpeakingResponse;
import com.lolaspeak.lolaspeak.networking.model.grammar.GrammarTheoryResponse;
import com.lolaspeak.lolaspeak.networking.model.inbox.InboxResponseData;
import com.lolaspeak.lolaspeak.networking.model.issues.IssueRequestData;
import com.lolaspeak.lolaspeak.networking.model.journey.JourneyFlowVersionResponse;
import com.lolaspeak.lolaspeak.networking.model.journey.JourneyItemProgressRequest;
import com.lolaspeak.lolaspeak.networking.model.journey.JourneyResponse;
import com.lolaspeak.lolaspeak.networking.model.journey.JourneyUpdates;
import com.lolaspeak.lolaspeak.networking.model.journey.JourneyWordsProgressRequest;
import com.lolaspeak.lolaspeak.networking.model.journey_v4.JourneyItemTypeData;
import com.lolaspeak.lolaspeak.networking.model.journey_v4.JourneyItemTypesResponse;
import com.lolaspeak.lolaspeak.networking.model.journey_v4.JourneyResponseV4;
import com.lolaspeak.lolaspeak.networking.model.journey_v4.JourneySaveItemTypesRequest;
import com.lolaspeak.lolaspeak.networking.model.journey_v4.JourneySectionsResponse;
import com.lolaspeak.lolaspeak.networking.model.languages.LanguageRequest;
import com.lolaspeak.lolaspeak.networking.model.languages.SecondLanguageRequest;
import com.lolaspeak.lolaspeak.networking.model.languages.SelectedLanguagesResponse;
import com.lolaspeak.lolaspeak.networking.model.languages.SupportedLanguagesResponse;
import com.lolaspeak.lolaspeak.networking.model.leaderboard.LeaderboardAvatarRequest;
import com.lolaspeak.lolaspeak.networking.model.leaderboard.LeaderboardAvatarResponse;
import com.lolaspeak.lolaspeak.networking.model.leaderboard.LeaderboardMyXpResponse;
import com.lolaspeak.lolaspeak.networking.model.leaderboard.LeaderboardResponse;
import com.lolaspeak.lolaspeak.networking.model.leaderboard.LeaderboardResultResponse;
import com.lolaspeak.lolaspeak.networking.model.leaderboard.LeaderboardUsernameRequest;
import com.lolaspeak.lolaspeak.networking.model.leaderboard.LeaderboardUsernameResponse;
import com.lolaspeak.lolaspeak.networking.model.main.HealthCheckResponse;
import com.lolaspeak.lolaspeak.networking.model.notifications.FcmTokenData;
import com.lolaspeak.lolaspeak.networking.model.notifications.NotificationInfo;
import com.lolaspeak.lolaspeak.networking.model.practice.EpisodeData;
import com.lolaspeak.lolaspeak.networking.model.practice.EpisodeProgressRequest;
import com.lolaspeak.lolaspeak.networking.model.progress.CourseCompletedInfo;
import com.lolaspeak.lolaspeak.networking.model.progress.EpisodesCompletedCountData;
import com.lolaspeak.lolaspeak.networking.model.progress.ProgressData;
import com.lolaspeak.lolaspeak.networking.model.pronunciation.PhrasesPackSource;
import com.lolaspeak.lolaspeak.networking.model.pronunciation.PronunciationPhrasesData;
import com.lolaspeak.lolaspeak.networking.model.pronunciation.PronunciationProgressRequestData;
import com.lolaspeak.lolaspeak.networking.model.purchases.PersonalOffersData;
import com.lolaspeak.lolaspeak.networking.model.purchases.SubscriptionInfoData;
import com.lolaspeak.lolaspeak.networking.model.recent.RecentData;
import com.lolaspeak.lolaspeak.networking.model.speak.CoursesResponse;
import com.lolaspeak.lolaspeak.networking.model.speak.FreeSpeakingByTopicsResponse;
import com.lolaspeak.lolaspeak.networking.model.speak.FreeSpeakingCategoryTopicsResponse;
import com.lolaspeak.lolaspeak.networking.model.speak.FreeSpeakingProgramResponse;
import com.lolaspeak.lolaspeak.networking.model.speak.PhrasePacksResponse;
import com.lolaspeak.lolaspeak.networking.model.speak.ReadingChatsResponse;
import com.lolaspeak.lolaspeak.networking.model.speak.SpeakResponse;
import com.lolaspeak.lolaspeak.networking.model.speak.aicontent.AiContentGenerateRequest;
import com.lolaspeak.lolaspeak.networking.model.speak.aicontent.AiContentGenerateResponse;
import com.lolaspeak.lolaspeak.networking.model.speak.aicontent.AiContentSearchPromptsResponse;
import com.lolaspeak.lolaspeak.networking.model.speak.aicontent.AiGenerateGrammarSpeakingResponse;
import com.lolaspeak.lolaspeak.networking.model.speak.aicontent.AiSearchHistoryResponse;
import com.lolaspeak.lolaspeak.networking.model.speak.aicontent.GeneratedAiChatListResponse;
import com.lolaspeak.lolaspeak.networking.model.speak.aicontent.GeneratedAiContentResponse;
import com.lolaspeak.lolaspeak.networking.model.studybuddy.StudyBuddyDataResponse;
import com.lolaspeak.lolaspeak.networking.model.studybuddy.StudyBuddyIsAvailableResponse;
import com.lolaspeak.lolaspeak.networking.model.studybuddy.StudyBuddyPhraseStatisticsRequest;
import com.lolaspeak.lolaspeak.networking.model.studybuddy.StudyBuddyVoiceOversResponse;
import com.lolaspeak.lolaspeak.networking.model.tips.TipsProgressRequestData;
import com.lolaspeak.lolaspeak.networking.model.users.UsersEmailRequestData;
import com.lolaspeak.lolaspeak.networking.model.users.UsersLevelResponse;
import com.lolaspeak.lolaspeak.networking.model.watchpacks.WatchPackData;
import com.lolaspeak.lolaspeak.networking.model.watchpacks.WatchPacksData;
import com.lolaspeak.lolaspeak.networking.model.watchvideo.WatchVideoProgressRequestData;
import com.lolaspeak.lolaspeak.networking.model.words.main.DailyWordsCountRequest;
import com.lolaspeak.lolaspeak.networking.model.words.main.WordsCollectionsDataResponse;
import com.lolaspeak.lolaspeak.networking.model.words.main.WordsDataResponse;
import com.lolaspeak.lolaspeak.networking.model.words.main.WordsUpdateDataResponse;
import com.lolaspeak.lolaspeak.networking.model.words.main.WordsUserPackDataRequest;
import com.lolaspeak.lolaspeak.networking.model.words.main.WordsUserPackDataResponse;
import com.lolaspeak.lolaspeak.networking.model.words.packs.WordsBuiltInPackResponse;
import com.lolaspeak.lolaspeak.networking.model.words.packs.WordsCompletedPackResponse;
import com.lolaspeak.lolaspeak.networking.model.words.packs.WordsInProgressPackResponse;
import com.lolaspeak.lolaspeak.networking.model.words.packs.WordsUserPackResponse;
import com.lolaspeak.lolaspeak.networking.model.words.practice.GrammarTopicResultRequest;
import com.lolaspeak.lolaspeak.networking.model.words.practice.WordsPracticeDataResponse;
import com.lolaspeak.lolaspeak.networking.model.words.practice.WordsPracticeRequest;
import com.lolaspeak.lolaspeak.networking.model.words.practice.WordsPracticeResultRequest;
import com.lolaspeak.lolaspeak.networking.model.words.practice.WordsPracticeStatisticsRequest;
import com.lolaspeak.lolaspeak.networking.model.words.practice.WordsPracticeStatisticsResponse;
import com.lolaspeak.lolaspeak.networking.model.words.wordstolearn.DailyWordsWidgetDataResponse;
import com.lolaspeak.lolaspeak.networking.model.words.wordstolearn.SelectWordsRequest;
import com.lolaspeak.lolaspeak.networking.model.words.wordstolearn.VocabularyTestDataResponse;
import com.lolaspeak.lolaspeak.networking.model.words.wordstolearn.VocabularyTestResult;
import com.lolaspeak.lolaspeak.networking.model.words.wordstolearn.WordsToLearnDataResponse;
import com.lolaspeak.lolaspeak.networking.model.youtubevideo.YoutubeVideoData;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import okhttp3.MultipartBody;
import okhttp3.RequestBody;
import retrofit2.http.Body;
import retrofit2.http.DELETE;
import retrofit2.http.GET;
import retrofit2.http.Multipart;
import retrofit2.http.POST;
import retrofit2.http.PUT;
import retrofit2.http.Part;
import retrofit2.http.PartMap;
import retrofit2.http.Path;
import retrofit2.http.Query;

/* compiled from: NetworkApiService.kt */
@Metadata(d1 = {"\u0000²\b\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u000e\u0010\u0002\u001a\u00020\u0003H§@¢\u0006\u0002\u0010\u0004J\u000e\u0010\u0005\u001a\u00020\u0006H§@¢\u0006\u0002\u0010\u0004J\u0018\u0010\u0007\u001a\u00020\b2\b\b\u0001\u0010\t\u001a\u00020\nH§@¢\u0006\u0002\u0010\u000bJ\u0018\u0010\f\u001a\u00020\b2\b\b\u0001\u0010\t\u001a\u00020\rH§@¢\u0006\u0002\u0010\u000eJ\u000e\u0010\u000f\u001a\u00020\u0010H§@¢\u0006\u0002\u0010\u0004J\u000e\u0010\u0011\u001a\u00020\u0012H§@¢\u0006\u0002\u0010\u0004J\u000e\u0010\u0013\u001a\u00020\u0014H§@¢\u0006\u0002\u0010\u0004J\u000e\u0010\u0015\u001a\u00020\u0016H§@¢\u0006\u0002\u0010\u0004J\u000e\u0010\u0017\u001a\u00020\u0018H§@¢\u0006\u0002\u0010\u0004J\u0018\u0010\u0019\u001a\u00020\b2\b\b\u0001\u0010\t\u001a\u00020\u001aH§@¢\u0006\u0002\u0010\u001bJ\u0018\u0010\u001c\u001a\u00020\b2\b\b\u0001\u0010\t\u001a\u00020\u001dH§@¢\u0006\u0002\u0010\u001eJ\u0018\u0010\u001f\u001a\u00020\b2\b\b\u0001\u0010\t\u001a\u00020 H§@¢\u0006\u0002\u0010!J\u000e\u0010\"\u001a\u00020#H§@¢\u0006\u0002\u0010\u0004J\u0018\u0010$\u001a\u00020\b2\b\b\u0001\u0010\t\u001a\u00020%H§@¢\u0006\u0002\u0010&J\u0018\u0010'\u001a\u00020\b2\b\b\u0001\u0010\t\u001a\u00020(H§@¢\u0006\u0002\u0010)J\u0018\u0010*\u001a\u00020\b2\b\b\u0001\u0010\t\u001a\u00020+H§@¢\u0006\u0002\u0010,J\u0018\u0010-\u001a\u00020\b2\b\b\u0001\u0010\t\u001a\u00020.H§@¢\u0006\u0002\u0010/J\u0018\u00100\u001a\u00020\b2\b\b\u0001\u0010\t\u001a\u000201H§@¢\u0006\u0002\u00102J\u0018\u00103\u001a\u00020\b2\b\b\u0001\u0010\t\u001a\u000204H§@¢\u0006\u0002\u00105J\u0018\u00106\u001a\u00020\b2\b\b\u0001\u0010\t\u001a\u000207H§@¢\u0006\u0002\u00108J\u000e\u00109\u001a\u00020\u0010H§@¢\u0006\u0002\u0010\u0004J\u000e\u0010:\u001a\u00020;H§@¢\u0006\u0002\u0010\u0004J\u000e\u0010<\u001a\u00020=H§@¢\u0006\u0002\u0010\u0004J\u0018\u0010<\u001a\u00020=2\b\b\u0001\u0010>\u001a\u00020?H§@¢\u0006\u0002\u0010@J\u000e\u0010A\u001a\u00020BH§@¢\u0006\u0002\u0010\u0004J\u000e\u0010C\u001a\u00020DH§@¢\u0006\u0002\u0010\u0004J\u0018\u0010E\u001a\u00020\u00102\b\b\u0001\u0010\t\u001a\u00020FH§@¢\u0006\u0002\u0010GJ\u0018\u0010H\u001a\u00020\u00102\b\b\u0001\u0010\t\u001a\u00020IH§@¢\u0006\u0002\u0010JJ\u0018\u0010K\u001a\u00020\u00102\b\b\u0001\u0010\t\u001a\u00020LH§@¢\u0006\u0002\u0010MJ\u000e\u0010N\u001a\u00020OH§@¢\u0006\u0002\u0010\u0004J\u000e\u0010P\u001a\u00020QH§@¢\u0006\u0002\u0010\u0004J\u0018\u0010R\u001a\u00020S2\b\b\u0001\u0010\t\u001a\u00020TH§@¢\u0006\u0002\u0010UJ\u0018\u0010V\u001a\u00020S2\b\b\u0001\u0010\t\u001a\u00020TH§@¢\u0006\u0002\u0010UJ\u0018\u0010W\u001a\u00020S2\b\b\u0001\u0010\t\u001a\u00020TH§@¢\u0006\u0002\u0010UJ\u001a\u0010X\u001a\u0004\u0018\u00010Y2\b\b\u0001\u0010Z\u001a\u00020?H§@¢\u0006\u0002\u0010@J\u0018\u0010[\u001a\u00020S2\b\b\u0001\u0010\t\u001a\u00020TH§@¢\u0006\u0002\u0010UJ\u000e\u0010\\\u001a\u00020]H§@¢\u0006\u0002\u0010\u0004J\u000e\u0010^\u001a\u00020_H§@¢\u0006\u0002\u0010\u0004J\u0018\u0010`\u001a\u00020a2\b\b\u0001\u0010b\u001a\u00020?H§@¢\u0006\u0002\u0010@J\u0018\u0010c\u001a\u00020d2\b\b\u0001\u0010b\u001a\u00020?H§@¢\u0006\u0002\u0010@J\u0018\u0010e\u001a\u00020f2\b\b\u0001\u0010g\u001a\u00020?H§@¢\u0006\u0002\u0010@J\u0018\u0010h\u001a\u00020i2\b\b\u0001\u0010Z\u001a\u00020?H§@¢\u0006\u0002\u0010@J\u000e\u0010j\u001a\u00020kH§@¢\u0006\u0002\u0010\u0004J\u000e\u0010l\u001a\u00020mH§@¢\u0006\u0002\u0010\u0004J\u000e\u0010n\u001a\u00020oH§@¢\u0006\u0002\u0010\u0004J\u000e\u0010p\u001a\u00020qH§@¢\u0006\u0002\u0010\u0004J\u000e\u0010r\u001a\u00020sH§@¢\u0006\u0002\u0010\u0004J\u0018\u0010t\u001a\u00020u2\b\b\u0001\u0010Z\u001a\u00020?H§@¢\u0006\u0002\u0010@J\u0018\u0010v\u001a\u00020w2\b\b\u0001\u0010Z\u001a\u00020?H§@¢\u0006\u0002\u0010@J\"\u0010x\u001a\u00020w2\b\b\u0001\u0010Z\u001a\u00020?2\b\b\u0001\u0010y\u001a\u00020?H§@¢\u0006\u0002\u0010zJ\u0018\u0010{\u001a\u00020\b2\b\b\u0001\u0010\t\u001a\u00020|H§@¢\u0006\u0002\u0010}J\u000e\u0010~\u001a\u00020\u007fH§@¢\u0006\u0002\u0010\u0004J\u001b\u0010\u0080\u0001\u001a\u00020\b2\t\b\u0001\u0010\t\u001a\u00030\u0081\u0001H§@¢\u0006\u0003\u0010\u0082\u0001J&\u0010\u0083\u0001\u001a\u00020a2\b\b\u0001\u0010b\u001a\u00020?2\n\b\u0001\u0010\u0084\u0001\u001a\u00030\u0085\u0001H§@¢\u0006\u0003\u0010\u0086\u0001J\u001a\u0010\u0087\u0001\u001a\u00020a2\t\b\u0001\u0010\u0088\u0001\u001a\u00020?H§@¢\u0006\u0002\u0010@J\u001b\u0010\u0089\u0001\u001a\u00030\u008a\u00012\t\b\u0001\u0010\u0088\u0001\u001a\u00020?H§@¢\u0006\u0002\u0010@J\u001b\u0010\u008b\u0001\u001a\u00030\u008c\u00012\t\b\u0001\u0010\u0088\u0001\u001a\u00020?H§@¢\u0006\u0002\u0010@J\u001b\u0010\u008d\u0001\u001a\u00030\u008e\u00012\t\b\u0001\u0010\u0088\u0001\u001a\u00020?H§@¢\u0006\u0002\u0010@J%\u0010\u008f\u0001\u001a\u00030\u008e\u00012\t\b\u0001\u0010\u0088\u0001\u001a\u00020?2\b\b\u0001\u0010y\u001a\u00020?H§@¢\u0006\u0002\u0010zJ\u001b\u0010\u0090\u0001\u001a\u00030\u008e\u00012\t\b\u0001\u0010\u0091\u0001\u001a\u00020?H§@¢\u0006\u0002\u0010@J\u001b\u0010\u0092\u0001\u001a\u00020\b2\t\b\u0001\u0010\t\u001a\u00030\u0093\u0001H§@¢\u0006\u0003\u0010\u0094\u0001J\u0010\u0010\u0095\u0001\u001a\u00030\u0096\u0001H§@¢\u0006\u0002\u0010\u0004J\u001a\u0010\u0097\u0001\u001a\u00030\u0098\u00012\b\b\u0001\u0010b\u001a\u00020?H§@¢\u0006\u0002\u0010@J\u001b\u0010\u0099\u0001\u001a\u00030\u008e\u00012\t\b\u0001\u0010\u009a\u0001\u001a\u00020?H§@¢\u0006\u0002\u0010@J\u001b\u0010\u009b\u0001\u001a\u00020\b2\t\b\u0001\u0010\t\u001a\u00030\u009c\u0001H§@¢\u0006\u0003\u0010\u009d\u0001J\u0010\u0010\u009e\u0001\u001a\u00030\u009f\u0001H§@¢\u0006\u0002\u0010\u0004J\u0010\u0010 \u0001\u001a\u00030¡\u0001H§@¢\u0006\u0002\u0010\u0004J\u0010\u0010¢\u0001\u001a\u00030£\u0001H§@¢\u0006\u0002\u0010\u0004J\u001b\u0010¤\u0001\u001a\u00020\b2\t\b\u0001\u0010\t\u001a\u00030¥\u0001H§@¢\u0006\u0003\u0010¦\u0001J\u001b\u0010§\u0001\u001a\u00020\b2\t\b\u0001\u0010\t\u001a\u00030¨\u0001H§@¢\u0006\u0003\u0010©\u0001J\u001b\u0010ª\u0001\u001a\u00020\b2\t\b\u0001\u0010\t\u001a\u00030«\u0001H§@¢\u0006\u0003\u0010¬\u0001J\u001b\u0010\u00ad\u0001\u001a\u00030®\u00012\t\b\u0001\u0010¯\u0001\u001a\u00020?H§@¢\u0006\u0002\u0010@J\u0010\u0010°\u0001\u001a\u00030±\u0001H§@¢\u0006\u0002\u0010\u0004J\u001b\u0010²\u0001\u001a\u00020\b2\t\b\u0001\u0010\t\u001a\u00030³\u0001H§@¢\u0006\u0003\u0010´\u0001J\u001b\u0010µ\u0001\u001a\u00020\b2\t\b\u0001\u0010\t\u001a\u00030¶\u0001H§@¢\u0006\u0003\u0010·\u0001J\u001b\u0010¸\u0001\u001a\u00020\b2\t\b\u0001\u0010\t\u001a\u00030¹\u0001H§@¢\u0006\u0003\u0010º\u0001J\u001b\u0010»\u0001\u001a\u00020\b2\t\b\u0001\u0010\t\u001a\u00030¼\u0001H§@¢\u0006\u0003\u0010½\u0001J\u001b\u0010¾\u0001\u001a\u00020\b2\t\b\u0001\u0010\t\u001a\u00030¿\u0001H§@¢\u0006\u0003\u0010À\u0001J\u001b\u0010Á\u0001\u001a\u00020\b2\t\b\u0001\u0010\t\u001a\u00030Â\u0001H§@¢\u0006\u0003\u0010Ã\u0001J\u001b\u0010Ä\u0001\u001a\u00020\b2\t\b\u0001\u0010\t\u001a\u00030Å\u0001H§@¢\u0006\u0003\u0010Æ\u0001J\u0010\u0010Ç\u0001\u001a\u00030È\u0001H§@¢\u0006\u0002\u0010\u0004J\u0010\u0010É\u0001\u001a\u00030Ê\u0001H§@¢\u0006\u0002\u0010\u0004J\u0010\u0010Ë\u0001\u001a\u00030Ì\u0001H§@¢\u0006\u0002\u0010\u0004J\u0010\u0010Í\u0001\u001a\u00030Ì\u0001H§@¢\u0006\u0002\u0010\u0004J\u0010\u0010Î\u0001\u001a\u00030Ï\u0001H§@¢\u0006\u0002\u0010\u0004J\u0010\u0010Ð\u0001\u001a\u00030Ï\u0001H§@¢\u0006\u0002\u0010\u0004J\u001b\u0010Ñ\u0001\u001a\u00030Ò\u00012\t\b\u0001\u0010Ó\u0001\u001a\u00020?H§@¢\u0006\u0002\u0010@J3\u0010Ô\u0001\u001a\u00030Õ\u00012\b\b\u0001\u0010y\u001a\u00020?2\n\b\u0001\u0010Ö\u0001\u001a\u00030×\u00012\n\b\u0001\u0010Ø\u0001\u001a\u00030×\u0001H§@¢\u0006\u0003\u0010Ù\u0001J(\u0010Ú\u0001\u001a\u00030Û\u00012\t\b\u0001\u0010Ü\u0001\u001a\u00020?2\n\b\u0001\u0010Ý\u0001\u001a\u00030×\u0001H§@¢\u0006\u0003\u0010Þ\u0001J'\u0010ß\u0001\u001a\u00020\u00102\t\b\u0001\u0010Ü\u0001\u001a\u00020?2\n\b\u0001\u0010Ý\u0001\u001a\u00030×\u0001H§@¢\u0006\u0003\u0010Þ\u0001J\u0080\u0001\u0010à\u0001\u001a\u00030á\u00012\t\b\u0001\u0010â\u0001\u001a\u00020?2\n\b\u0001\u0010Ý\u0001\u001a\u00030×\u00012\f\b\u0001\u0010ã\u0001\u001a\u0005\u0018\u00010ä\u00012\f\b\u0001\u0010å\u0001\u001a\u0005\u0018\u00010ä\u00012\f\b\u0001\u0010æ\u0001\u001a\u0005\u0018\u00010ä\u00012\f\b\u0001\u0010ç\u0001\u001a\u0005\u0018\u00010ä\u00012\u001e\b\u0001\u0010è\u0001\u001a\u0017\u0012\u0005\u0012\u00030×\u0001\u0012\u000b\u0012\t0ê\u0001¢\u0006\u0003\bë\u00010é\u0001H§@¢\u0006\u0003\u0010ì\u0001J\u001b\u0010í\u0001\u001a\u00030î\u00012\t\b\u0001\u0010ï\u0001\u001a\u00020?H§@¢\u0006\u0002\u0010@J&\u0010ð\u0001\u001a\u00030ñ\u00012\t\b\u0001\u0010ò\u0001\u001a\u00020?2\t\b\u0001\u0010ó\u0001\u001a\u00020?H§@¢\u0006\u0002\u0010zJ%\u0010ô\u0001\u001a\u00020\u00102\t\b\u0001\u0010ò\u0001\u001a\u00020?2\t\b\u0001\u0010ó\u0001\u001a\u00020?H§@¢\u0006\u0002\u0010zJf\u0010õ\u0001\u001a\u00030ö\u00012\t\b\u0001\u0010÷\u0001\u001a\u00020?2\f\b\u0001\u0010ã\u0001\u001a\u0005\u0018\u00010ä\u00012\f\b\u0001\u0010å\u0001\u001a\u0005\u0018\u00010ä\u00012\f\b\u0001\u0010æ\u0001\u001a\u0005\u0018\u00010ä\u00012\u001e\b\u0001\u0010è\u0001\u001a\u0017\u0012\u0005\u0012\u00030×\u0001\u0012\u000b\u0012\t0ê\u0001¢\u0006\u0003\bë\u00010é\u0001H§@¢\u0006\u0003\u0010ø\u0001J\u001c\u0010ù\u0001\u001a\u00030ú\u00012\t\b\u0001\u0010\t\u001a\u00030û\u0001H§@¢\u0006\u0003\u0010ü\u0001J'\u0010ý\u0001\u001a\u00030ú\u00012\t\b\u0001\u0010\t\u001a\u00030þ\u00012\t\b\u0001\u0010ó\u0001\u001a\u00020?H§@¢\u0006\u0003\u0010ÿ\u0001J\u000f\u0010\u0080\u0002\u001a\u00020\u0010H§@¢\u0006\u0002\u0010\u0004J\u0010\u0010\u0081\u0002\u001a\u00030\u0082\u0002H§@¢\u0006\u0002\u0010\u0004J\u000f\u0010\u0083\u0002\u001a\u00020\bH§@¢\u0006\u0002\u0010\u0004J\u0010\u0010\u0084\u0002\u001a\u00030\u0085\u0002H§@¢\u0006\u0002\u0010\u0004J\u001b\u0010\u0086\u0002\u001a\u00030\u0087\u00022\t\b\u0001\u0010\u0088\u0002\u001a\u00020?H§@¢\u0006\u0002\u0010@J\u0010\u0010\u0089\u0002\u001a\u00030\u008a\u0002H§@¢\u0006\u0002\u0010\u0004J\u001b\u0010\u008b\u0002\u001a\u00020\u00102\t\b\u0001\u0010\t\u001a\u00030\u008c\u0002H§@¢\u0006\u0003\u0010\u008d\u0002J\u0010\u0010\u008e\u0002\u001a\u00030\u008f\u0002H§@¢\u0006\u0002\u0010\u0004J\u000f\u0010\u0090\u0002\u001a\u00020\u0010H§@¢\u0006\u0002\u0010\u0004J\u0010\u0010\u0091\u0002\u001a\u00030\u0092\u0002H§@¢\u0006\u0002\u0010\u0004J\u0010\u0010\u0093\u0002\u001a\u00030\u0094\u0002H§@¢\u0006\u0002\u0010\u0004J\u0010\u0010\u0095\u0002\u001a\u00030\u0096\u0002H§@¢\u0006\u0002\u0010\u0004J\u001b\u0010\u0097\u0002\u001a\u00020\b2\t\b\u0001\u0010\t\u001a\u00030\u0098\u0002H§@¢\u0006\u0003\u0010\u0099\u0002J\u001d\u0010\u009a\u0002\u001a\u00030\u009b\u00022\n\b\u0001\u0010\u009c\u0002\u001a\u00030×\u0001H§@¢\u0006\u0003\u0010\u009d\u0002J\u001d\u0010\u009e\u0002\u001a\u00030\u009f\u00022\n\b\u0001\u0010\u009c\u0002\u001a\u00030×\u0001H§@¢\u0006\u0003\u0010\u009d\u0002J'\u0010 \u0002\u001a\u00030¡\u00022\b\b\u0001\u0010b\u001a\u00020?2\n\b\u0001\u0010\u009c\u0002\u001a\u00030×\u0001H§@¢\u0006\u0003\u0010Þ\u0001J\u001d\u0010¢\u0002\u001a\u00030£\u00022\n\b\u0001\u0010\u009c\u0002\u001a\u00030×\u0001H§@¢\u0006\u0003\u0010\u009d\u0002J'\u0010¤\u0002\u001a\u00030£\u00022\b\b\u0001\u0010b\u001a\u00020?2\n\b\u0001\u0010\u009c\u0002\u001a\u00030×\u0001H§@¢\u0006\u0003\u0010Þ\u0001J\u000f\u0010¥\u0002\u001a\u00020\u0010H§@¢\u0006\u0002\u0010\u0004J'\u0010¦\u0002\u001a\u00020d2\t\b\u0001\u0010§\u0002\u001a\u00020?2\n\b\u0001\u0010¨\u0002\u001a\u00030×\u0001H§@¢\u0006\u0003\u0010Þ\u0001J\u001b\u0010©\u0002\u001a\u00020\b2\t\b\u0001\u0010\t\u001a\u00030ª\u0002H§@¢\u0006\u0003\u0010«\u0002J\u0010\u0010¬\u0002\u001a\u00030\u00ad\u0002H§@¢\u0006\u0002\u0010\u0004J\u001b\u0010®\u0002\u001a\u00020i2\t\b\u0001\u0010\t\u001a\u00030¯\u0002H§@¢\u0006\u0003\u0010°\u0002J\u001b\u0010±\u0002\u001a\u00020\b2\t\b\u0001\u0010\t\u001a\u00030²\u0002H§@¢\u0006\u0003\u0010³\u0002J\u001c\u0010´\u0002\u001a\u00030µ\u00022\t\b\u0001\u0010\t\u001a\u00030¶\u0002H§@¢\u0006\u0003\u0010·\u0002J\u001b\u0010¸\u0002\u001a\u00020\b2\t\b\u0001\u0010\t\u001a\u00030¹\u0002H§@¢\u0006\u0003\u0010º\u0002J\u0010\u0010»\u0002\u001a\u00030¼\u0002H§@¢\u0006\u0002\u0010\u0004J\u001b\u0010½\u0002\u001a\u00020\b2\t\b\u0001\u0010\t\u001a\u00030¾\u0002H§@¢\u0006\u0003\u0010¿\u0002J\u0010\u0010À\u0002\u001a\u00030Á\u0002H§@¢\u0006\u0002\u0010\u0004J\u0010\u0010Â\u0002\u001a\u00030Ã\u0002H§@¢\u0006\u0002\u0010\u0004J\u0010\u0010Ä\u0002\u001a\u00030Å\u0002H§@¢\u0006\u0002\u0010\u0004J\u001c\u0010Æ\u0002\u001a\u00030Ç\u00022\t\b\u0001\u0010\t\u001a\u00030È\u0002H§@¢\u0006\u0003\u0010É\u0002J&\u0010Ê\u0002\u001a\u00030Ç\u00022\b\b\u0001\u0010b\u001a\u00020?2\t\b\u0001\u0010\t\u001a\u00030È\u0002H§@¢\u0006\u0003\u0010Ë\u0002J\u001c\u0010Ì\u0002\u001a\u00030Í\u00022\t\b\u0001\u0010\t\u001a\u00030Î\u0002H§@¢\u0006\u0003\u0010Ï\u0002J\u0019\u0010Ð\u0002\u001a\u00020\u00102\b\b\u0001\u0010Z\u001a\u00020?H§@¢\u0006\u0002\u0010@J&\u0010Ñ\u0002\u001a\u00020\u00102\b\b\u0001\u0010b\u001a\u00020?2\n\b\u0001\u0010Ò\u0002\u001a\u00030Ó\u0002H§@¢\u0006\u0003\u0010Ô\u0002J\u001a\u0010Õ\u0002\u001a\u00020\u00102\t\b\u0001\u0010Ö\u0002\u001a\u00020?H§@¢\u0006\u0002\u0010@J$\u0010×\u0002\u001a\u00020\u00102\b\b\u0001\u0010b\u001a\u00020?2\t\b\u0001\u0010Ö\u0002\u001a\u00020?H§@¢\u0006\u0002\u0010zJ\u0019\u0010Ø\u0002\u001a\u00020\u00102\b\b\u0001\u0010b\u001a\u00020?H§@¢\u0006\u0002\u0010@J\u001a\u0010Ù\u0002\u001a\u00020d2\t\b\u0001\u0010Ú\u0002\u001a\u00020?H§@¢\u0006\u0002\u0010@J\u001a\u0010Û\u0002\u001a\u00020i2\t\b\u0001\u0010Ú\u0002\u001a\u00020?H§@¢\u0006\u0002\u0010@J'\u0010Ü\u0002\u001a\u00020\u00102\t\b\u0001\u0010Ú\u0002\u001a\u00020?2\n\b\u0001\u0010Ò\u0002\u001a\u00030Ý\u0002H§@¢\u0006\u0003\u0010Þ\u0002J\u0010\u0010ß\u0002\u001a\u00030à\u0002H§@¢\u0006\u0002\u0010\u0004J)\u0010á\u0002\u001a\u00030â\u00022\n\b\u0001\u0010ã\u0002\u001a\u00030×\u00012\n\b\u0001\u0010ä\u0002\u001a\u00030å\u0002H§@¢\u0006\u0003\u0010æ\u0002J\u0010\u0010ç\u0002\u001a\u00030è\u0002H§@¢\u0006\u0002\u0010\u0004J\u001d\u0010é\u0002\u001a\u00030ê\u00022\n\b\u0001\u0010ë\u0002\u001a\u00030×\u0001H§@¢\u0006\u0003\u0010\u009d\u0002J\u0010\u0010ì\u0002\u001a\u00030í\u0002H§@¢\u0006\u0002\u0010\u0004J\u0010\u0010î\u0002\u001a\u00030ï\u0002H§@¢\u0006\u0002\u0010\u0004J\u0010\u0010ð\u0002\u001a\u00030ñ\u0002H§@¢\u0006\u0002\u0010\u0004J\u0010\u0010ò\u0002\u001a\u00030ó\u0002H§@¢\u0006\u0002\u0010\u0004J\u001b\u0010ô\u0002\u001a\u00020\u00102\t\b\u0001\u0010\t\u001a\u00030õ\u0002H§@¢\u0006\u0003\u0010ö\u0002J\u001b\u0010÷\u0002\u001a\u00020\u00102\t\b\u0001\u0010\t\u001a\u00030ø\u0002H§@¢\u0006\u0003\u0010ù\u0002J\u000f\u0010ú\u0002\u001a\u00020\u0010H§@¢\u0006\u0002\u0010\u0004J\u0010\u0010û\u0002\u001a\u00030ü\u0002H§@¢\u0006\u0002\u0010\u0004J\u000f\u0010ý\u0002\u001a\u00020\u0010H§@¢\u0006\u0002\u0010\u0004J\u001b\u0010þ\u0002\u001a\u00030ÿ\u00022\t\b\u0001\u0010\u0080\u0003\u001a\u00020?H§@¢\u0006\u0002\u0010@J\u0010\u0010\u0081\u0003\u001a\u00030\u0082\u0003H§@¢\u0006\u0002\u0010\u0004J\u001b\u0010\u0083\u0003\u001a\u00020\b2\t\b\u0001\u0010\t\u001a\u00030\u0084\u0003H§@¢\u0006\u0003\u0010\u0085\u0003J\u0010\u0010\u0086\u0003\u001a\u00030\u0087\u0003H§@¢\u0006\u0002\u0010\u0004J\u000f\u0010\u0088\u0003\u001a\u00020\bH§@¢\u0006\u0002\u0010\u0004J\u000f\u0010\u0089\u0003\u001a\u00020\u0003H§@¢\u0006\u0002\u0010\u0004J\u0010\u0010\u008a\u0003\u001a\u00030\u008b\u0003H§@¢\u0006\u0002\u0010\u0004J\u001a\u0010\u008c\u0003\u001a\u00030\u008d\u00032\b\b\u0001\u0010Z\u001a\u00020?H§@¢\u0006\u0002\u0010@J%\u0010\u008e\u0003\u001a\u00030\u008d\u00032\b\b\u0001\u0010Z\u001a\u00020?2\t\b\u0001\u0010\u008f\u0003\u001a\u00020?H§@¢\u0006\u0002\u0010zJ\u001a\u0010\u0090\u0003\u001a\u00030\u008d\u00032\b\b\u0001\u0010Z\u001a\u00020?H§@¢\u0006\u0002\u0010@J\u0019\u0010\u0091\u0003\u001a\u00020\u00102\b\b\u0001\u0010Z\u001a\u00020?H§@¢\u0006\u0002\u0010@J$\u0010\u0092\u0003\u001a\u00020i2\b\b\u0001\u0010Z\u001a\u00020?2\t\b\u0001\u0010\u008f\u0003\u001a\u00020?H§@¢\u0006\u0002\u0010zJ\u001b\u0010\u0093\u0003\u001a\u00020\b2\t\b\u0001\u0010\t\u001a\u00030\u0094\u0003H§@¢\u0006\u0003\u0010\u0095\u0003J%\u0010\u0096\u0003\u001a\u00030\u0097\u00032\b\b\u0001\u0010Z\u001a\u00020?2\t\b\u0001\u0010\u008f\u0003\u001a\u00020?H§@¢\u0006\u0002\u0010zJ\u001a\u0010\u0096\u0003\u001a\u00030\u0097\u00032\b\b\u0001\u0010Z\u001a\u00020?H§@¢\u0006\u0002\u0010@J\u0019\u0010\u0098\u0003\u001a\u00020\u00102\b\b\u0001\u0010Z\u001a\u00020?H§@¢\u0006\u0002\u0010@J(\u0010\u0099\u0003\u001a\u00030\u009a\u00032\t\b\u0001\u0010\u009b\u0003\u001a\u00020?2\n\b\u0001\u0010Ò\u0002\u001a\u00030\u009c\u0003H§@¢\u0006\u0003\u0010\u009d\u0003J(\u0010\u009e\u0003\u001a\u00030\u009f\u00032\t\b\u0001\u0010\u009b\u0003\u001a\u00020?2\n\b\u0001\u0010Ò\u0002\u001a\u00030 \u0003H§@¢\u0006\u0003\u0010¡\u0003J\u001b\u0010¢\u0003\u001a\u00020\u00102\t\b\u0001\u0010\t\u001a\u00030£\u0003H§@¢\u0006\u0003\u0010¤\u0003J\u0010\u0010¥\u0003\u001a\u00030¦\u0003H§@¢\u0006\u0002\u0010\u0004J\u0019\u0010§\u0003\u001a\u00020\u00102\b\b\u0001\u0010Z\u001a\u00020?H§@¢\u0006\u0002\u0010@J\u001b\u0010¨\u0003\u001a\u00020\u00102\t\b\u0001\u0010\t\u001a\u00030©\u0003H§@¢\u0006\u0003\u0010ª\u0003¨\u0006«\u0003À\u0006\u0003"}, d2 = {"Lcom/lolaspeak/lolaspeak/networking/NetworkApiService;", "", "getSupportedLanguages", "Lcom/lolaspeak/lolaspeak/networking/model/languages/SupportedLanguagesResponse;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getSelectedLanguages", "Lcom/lolaspeak/lolaspeak/networking/model/languages/SelectedLanguagesResponse;", "saveLanguage", "", "body", "Lcom/lolaspeak/lolaspeak/networking/model/languages/LanguageRequest;", "(Lcom/lolaspeak/lolaspeak/networking/model/languages/LanguageRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "saveSecondLanguage", "Lcom/lolaspeak/lolaspeak/networking/model/languages/SecondLanguageRequest;", "(Lcom/lolaspeak/lolaspeak/networking/model/languages/SecondLanguageRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "deleteSecondLanguage", "Lcom/lolaspeak/lolaspeak/networking/model/common/OkResponse;", "getFirstLaunchData", "Lcom/lolaspeak/lolaspeak/networking/model/firstlaunch/FirstLaunchResponse;", "getFirstLaunchHows", "Lcom/lolaspeak/lolaspeak/networking/model/firstlaunch/HowsResponse;", "getFirstLaunchWhys", "Lcom/lolaspeak/lolaspeak/networking/model/firstlaunch/WhysResponse;", "getHowDidYouFindAndAge", "Lcom/lolaspeak/lolaspeak/networking/model/firstlaunch/HowDidYouFindAndAgeResponse;", "saveUsername", "Lcom/lolaspeak/lolaspeak/networking/model/firstlaunch/UsernameRequest;", "(Lcom/lolaspeak/lolaspeak/networking/model/firstlaunch/UsernameRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "saveNotifications", "Lcom/lolaspeak/lolaspeak/networking/model/firstlaunch/NotificationRequest;", "(Lcom/lolaspeak/lolaspeak/networking/model/firstlaunch/NotificationRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "saveUsersLevel", "Lcom/lolaspeak/lolaspeak/networking/model/firstlaunch/UsersLevelRequest;", "(Lcom/lolaspeak/lolaspeak/networking/model/firstlaunch/UsersLevelRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getUsersLevel", "Lcom/lolaspeak/lolaspeak/networking/model/users/UsersLevelResponse;", "saveFavoriteTopics", "Lcom/lolaspeak/lolaspeak/networking/model/firstlaunch/TopicsRequest;", "(Lcom/lolaspeak/lolaspeak/networking/model/firstlaunch/TopicsRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "savePracticeGoal", "Lcom/lolaspeak/lolaspeak/networking/model/firstlaunch/PracticeGoalRequest;", "(Lcom/lolaspeak/lolaspeak/networking/model/firstlaunch/PracticeGoalRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "saveUserStruggles", "Lcom/lolaspeak/lolaspeak/networking/model/firstlaunch/StrugglesRequest;", "(Lcom/lolaspeak/lolaspeak/networking/model/firstlaunch/StrugglesRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "saveFirstLaunchHows", "Lcom/lolaspeak/lolaspeak/networking/model/firstlaunch/HowsRequest;", "(Lcom/lolaspeak/lolaspeak/networking/model/firstlaunch/HowsRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "saveFirstLaunchWhys", "Lcom/lolaspeak/lolaspeak/networking/model/firstlaunch/WhysRequest;", "(Lcom/lolaspeak/lolaspeak/networking/model/firstlaunch/WhysRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "saveHowDidYouFind", "Lcom/lolaspeak/lolaspeak/networking/model/firstlaunch/HowDidYouFindRequest;", "(Lcom/lolaspeak/lolaspeak/networking/model/firstlaunch/HowDidYouFindRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "saveAge", "Lcom/lolaspeak/lolaspeak/networking/model/firstlaunch/AgeRequest;", "(Lcom/lolaspeak/lolaspeak/networking/model/firstlaunch/AgeRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "saveOnboardingFinished", "getJourneysV2", "Lcom/lolaspeak/lolaspeak/networking/model/journey/JourneyResponse;", "getJourneysV4", "Lcom/lolaspeak/lolaspeak/networking/model/journey_v4/JourneyResponseV4;", "sectionId", "", "(ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getJourneysSections", "Lcom/lolaspeak/lolaspeak/networking/model/journey_v4/JourneySectionsResponse;", "getJourneyItemTypes", "Lcom/lolaspeak/lolaspeak/networking/model/journey_v4/JourneyItemTypesResponse;", "saveJourneyItemType", "Lcom/lolaspeak/lolaspeak/networking/model/journey_v4/JourneyItemTypeData;", "(Lcom/lolaspeak/lolaspeak/networking/model/journey_v4/JourneyItemTypeData;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "saveJourneyItemTypes", "Lcom/lolaspeak/lolaspeak/networking/model/journey_v4/JourneySaveItemTypesRequest;", "(Lcom/lolaspeak/lolaspeak/networking/model/journey_v4/JourneySaveItemTypesRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "saveJourneyV3ItemProgress", "Lcom/lolaspeak/lolaspeak/networking/model/journey/JourneyItemProgressRequest;", "(Lcom/lolaspeak/lolaspeak/networking/model/journey/JourneyItemProgressRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getSpeakData", "Lcom/lolaspeak/lolaspeak/networking/model/speak/SpeakResponse;", "getLastGeneratedAiContent", "Lcom/lolaspeak/lolaspeak/networking/model/speak/aicontent/GeneratedAiContentResponse;", "generateAiChat", "Lcom/lolaspeak/lolaspeak/networking/model/speak/aicontent/AiContentGenerateResponse;", "Lcom/lolaspeak/lolaspeak/networking/model/speak/aicontent/AiContentGenerateRequest;", "(Lcom/lolaspeak/lolaspeak/networking/model/speak/aicontent/AiContentGenerateRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "generateAiPronunciation", "generateAiGrammarExercise", "generateAiGrammarSpeaking", "Lcom/lolaspeak/lolaspeak/networking/model/speak/aicontent/AiGenerateGrammarSpeakingResponse;", "id", "generateAiWords", "getGeneratedAiChatList", "Lcom/lolaspeak/lolaspeak/networking/model/speak/aicontent/GeneratedAiChatListResponse;", "getAiContentSearchPrompts", "Lcom/lolaspeak/lolaspeak/networking/model/speak/aicontent/AiContentSearchPromptsResponse;", "getAiPronunciationList", "Lcom/lolaspeak/lolaspeak/networking/model/pronunciation/PronunciationPhrasesData;", "packId", "getAiWordsList", "Lcom/lolaspeak/lolaspeak/networking/model/words/wordstolearn/WordsToLearnDataResponse;", "getAiSearchHistory", "Lcom/lolaspeak/lolaspeak/networking/model/speak/aicontent/AiSearchHistoryResponse;", "page", "getAiGrammarExercise", "Lcom/lolaspeak/lolaspeak/networking/model/words/practice/WordsPracticeDataResponse;", "getReadingChats", "Lcom/lolaspeak/lolaspeak/networking/model/speak/ReadingChatsResponse;", "getCourses", "Lcom/lolaspeak/lolaspeak/networking/model/speak/CoursesResponse;", "getPhrasePacks", "Lcom/lolaspeak/lolaspeak/networking/model/speak/PhrasePacksResponse;", "getFreeSpeakingByTopics", "Lcom/lolaspeak/lolaspeak/networking/model/speak/FreeSpeakingByTopicsResponse;", "getFreeSpeakingProgram", "Lcom/lolaspeak/lolaspeak/networking/model/speak/FreeSpeakingProgramResponse;", "getCourse", "Lcom/lolaspeak/lolaspeak/networking/model/episodes/CourseData;", "getEpisode", "Lcom/lolaspeak/lolaspeak/networking/model/practice/EpisodeData;", "getEpisodeFromJourney", "unitId", "(IILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "savePhraseProgress", "Lcom/lolaspeak/lolaspeak/networking/model/pronunciation/PronunciationProgressRequestData;", "(Lcom/lolaspeak/lolaspeak/networking/model/pronunciation/PronunciationProgressRequestData;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getRecent", "Lcom/lolaspeak/lolaspeak/networking/model/recent/RecentData;", "saveEpisodesProgress", "Lcom/lolaspeak/lolaspeak/networking/model/practice/EpisodeProgressRequest;", "(Lcom/lolaspeak/lolaspeak/networking/model/practice/EpisodeProgressRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getPhrasesByPack", "source", "Lcom/lolaspeak/lolaspeak/networking/model/pronunciation/PhrasesPackSource;", "(ILcom/lolaspeak/lolaspeak/networking/model/pronunciation/PhrasesPackSource;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getPhrasesByEpisode", "episodeId", "getEpisodeInfo", "Lcom/lolaspeak/lolaspeak/networking/model/episodeinfo/EpisodeInfoData;", "getFullEpisodeInfo", "Lcom/lolaspeak/lolaspeak/networking/model/episodeinfo/FullEpisodeInfoData;", "getEpisodeTips", "Lcom/lolaspeak/lolaspeak/networking/model/episodetips/TipsData;", "getEpisodeTipsFromJourney", "getTip", "tipId", "saveTipProgress", "Lcom/lolaspeak/lolaspeak/networking/model/tips/TipsProgressRequestData;", "(Lcom/lolaspeak/lolaspeak/networking/model/tips/TipsProgressRequestData;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getWatchPacks", "Lcom/lolaspeak/lolaspeak/networking/model/watchpacks/WatchPacksData;", "getWatchPackById", "Lcom/lolaspeak/lolaspeak/networking/model/watchpacks/WatchPackData;", "getWatchVideo", "videoId", "saveWatchVideoProgress", "Lcom/lolaspeak/lolaspeak/networking/model/watchvideo/WatchVideoProgressRequestData;", "(Lcom/lolaspeak/lolaspeak/networking/model/watchvideo/WatchVideoProgressRequestData;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getInbox", "Lcom/lolaspeak/lolaspeak/networking/model/inbox/InboxResponseData;", "getNotificationInfo", "Lcom/lolaspeak/lolaspeak/networking/model/notifications/NotificationInfo;", "getProgressData", "Lcom/lolaspeak/lolaspeak/networking/model/progress/ProgressData;", "increaseActivityTime", "Lcom/lolaspeak/lolaspeak/networking/model/activitytime/ActivityTimeResponseData;", "(Lcom/lolaspeak/lolaspeak/networking/model/activitytime/ActivityTimeResponseData;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "sendIssue", "Lcom/lolaspeak/lolaspeak/networking/model/issues/IssueRequestData;", "(Lcom/lolaspeak/lolaspeak/networking/model/issues/IssueRequestData;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "sendEmail", "Lcom/lolaspeak/lolaspeak/networking/model/users/UsersEmailRequestData;", "(Lcom/lolaspeak/lolaspeak/networking/model/users/UsersEmailRequestData;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "checkCourseIsCompleted", "Lcom/lolaspeak/lolaspeak/networking/model/progress/CourseCompletedInfo;", "courseId", "getEpisodesCompletedCount", "Lcom/lolaspeak/lolaspeak/networking/model/progress/EpisodesCompletedCountData;", "sendEpisodeFeedback", "Lcom/lolaspeak/lolaspeak/networking/model/feedbacks/EpisodeFeedbackRequestData;", "(Lcom/lolaspeak/lolaspeak/networking/model/feedbacks/EpisodeFeedbackRequestData;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "sendCourseFeedback", "Lcom/lolaspeak/lolaspeak/networking/model/feedbacks/CourseFeedbackRequestData;", "(Lcom/lolaspeak/lolaspeak/networking/model/feedbacks/CourseFeedbackRequestData;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "sendChatFeedback", "Lcom/lolaspeak/lolaspeak/networking/model/feedbacks/ChatFeedbackRequestData;", "(Lcom/lolaspeak/lolaspeak/networking/model/feedbacks/ChatFeedbackRequestData;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "sendSubscriptionCancellationFeedback", "Lcom/lolaspeak/lolaspeak/networking/model/cancelsubscription/CancelSubscriptionFeedbackData;", "(Lcom/lolaspeak/lolaspeak/networking/model/cancelsubscription/CancelSubscriptionFeedbackData;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "sendUniversalFeedback", "Lcom/lolaspeak/lolaspeak/networking/model/feedbacks/UniversalFeedbackRequestData;", "(Lcom/lolaspeak/lolaspeak/networking/model/feedbacks/UniversalFeedbackRequestData;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "sendJourneyItemFeedback", "Lcom/lolaspeak/lolaspeak/networking/model/feedbacks/JourneyItemFeedbackRequestData;", "(Lcom/lolaspeak/lolaspeak/networking/model/feedbacks/JourneyItemFeedbackRequestData;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "sendNewJourneyItemFeedback", "Lcom/lolaspeak/lolaspeak/networking/model/feedbacks/NewJourneyItemFeedbackRequestData;", "(Lcom/lolaspeak/lolaspeak/networking/model/feedbacks/NewJourneyItemFeedbackRequestData;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getJourneyFlowVersion", "Lcom/lolaspeak/lolaspeak/networking/model/journey/JourneyFlowVersionResponse;", "getAchievementsProgress", "Lcom/lolaspeak/lolaspeak/networking/model/achievements/AchievementsProgressData;", "isSubscribed", "Lcom/lolaspeak/lolaspeak/networking/model/purchases/SubscriptionInfoData;", "notifyWasSubscribed", "getPersonalOffers", "Lcom/lolaspeak/lolaspeak/networking/model/purchases/PersonalOffersData;", "cancelPersonalOffer", "healthCheck", "Lcom/lolaspeak/lolaspeak/networking/model/main/HealthCheckResponse;", "secsFromGmt", "checkJourneyUpdates", "Lcom/lolaspeak/lolaspeak/networking/model/journey/JourneyUpdates;", "currentItemType", "", "currentItemState", "(ILjava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getChatDetails", "Lcom/lolaspeak/lolaspeak/networking/model/chatpractice/ChatDetails;", "chatId", "chatDifficulty", "(ILjava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "deleteChat", "saveChatPhraseProgress", "Lcom/lolaspeak/lolaspeak/networking/model/chatpractice/ChatPhraseProgressResponse;", "phraseId", "audio", "Lokhttp3/MultipartBody$Part;", "video", "preview", "intonation", "paramsMap", "", "Lokhttp3/RequestBody;", "Lkotlin/jvm/JvmSuppressWildcards;", "(ILjava/lang/String;Lokhttp3/MultipartBody$Part;Lokhttp3/MultipartBody$Part;Lokhttp3/MultipartBody$Part;Lokhttp3/MultipartBody$Part;Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getFreeSpeakingCategoryTopics", "Lcom/lolaspeak/lolaspeak/networking/model/speak/FreeSpeakingCategoryTopicsResponse;", "categoryId", "getFreeSpeakingChatDetails", "Lcom/lolaspeak/lolaspeak/networking/model/chatpractice/FreeSpeakingChatDetails;", "topicId", "isUserGenerated", "deleteFreeSpeakingChat", "saveFreeSpeakingProgress", "Lcom/lolaspeak/lolaspeak/networking/model/chatpractice/FreeSpeakingProgressResponse;", "freeSpeakingChatId", "(ILokhttp3/MultipartBody$Part;Lokhttp3/MultipartBody$Part;Lokhttp3/MultipartBody$Part;Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "freeSpeakingTranslate", "Lcom/lolaspeak/lolaspeak/networking/model/common/StringResponse;", "Lcom/lolaspeak/lolaspeak/networking/model/chatpractice/FreeSpeakingTranslateRequest;", "(Lcom/lolaspeak/lolaspeak/networking/model/chatpractice/FreeSpeakingTranslateRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "freeSpeakingHint", "Lcom/lolaspeak/lolaspeak/networking/model/chatpractice/FreeSpeakingHintRequest;", "(Lcom/lolaspeak/lolaspeak/networking/model/chatpractice/FreeSpeakingHintRequest;ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "startStreakChallenge", "getStruggles", "Lcom/lolaspeak/lolaspeak/networking/model/firstlaunch/StruggleResponse;", "deleteAccount", "getChallenges", "Lcom/lolaspeak/lolaspeak/networking/model/challenges/ChallengeListResponse;", "getChallenge", "Lcom/lolaspeak/lolaspeak/networking/model/challenges/ChallengeDetailsResponse;", "challengeId", "getYoutubeVideos", "Lcom/lolaspeak/lolaspeak/networking/model/youtubevideo/YoutubeVideoData;", "registerFcmToken", "Lcom/lolaspeak/lolaspeak/networking/model/notifications/FcmTokenData;", "(Lcom/lolaspeak/lolaspeak/networking/model/notifications/FcmTokenData;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getSubscriptionCancellationState", "Lcom/lolaspeak/lolaspeak/networking/model/cancelsubscription/SubscriptionCancellationState;", "startWinbackTimer", "getFaq", "Lcom/lolaspeak/lolaspeak/networking/model/faq/FaqResponse;", "getWordsData", "Lcom/lolaspeak/lolaspeak/networking/model/words/main/WordsDataResponse;", "getWordsUpdateData", "Lcom/lolaspeak/lolaspeak/networking/model/words/main/WordsUpdateDataResponse;", "saveDailyWordsCount", "Lcom/lolaspeak/lolaspeak/networking/model/words/main/DailyWordsCountRequest;", "(Lcom/lolaspeak/lolaspeak/networking/model/words/main/DailyWordsCountRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getInProgressWords", "Lcom/lolaspeak/lolaspeak/networking/model/words/packs/WordsInProgressPackResponse;", "sortBy", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getCompletedWords", "Lcom/lolaspeak/lolaspeak/networking/model/words/packs/WordsCompletedPackResponse;", "getBuiltInWordsPack", "Lcom/lolaspeak/lolaspeak/networking/model/words/packs/WordsBuiltInPackResponse;", "getFavoriteWordsPack", "Lcom/lolaspeak/lolaspeak/networking/model/words/packs/WordsUserPackResponse;", "getUserWordsPack", "prepareUnspeakable", "getWordsToLearn", "useWordFromWidget", "abTestState", "saveSelectedWords", "Lcom/lolaspeak/lolaspeak/networking/model/words/wordstolearn/SelectWordsRequest;", "(Lcom/lolaspeak/lolaspeak/networking/model/words/wordstolearn/SelectWordsRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getDailyWordsWidgetData", "Lcom/lolaspeak/lolaspeak/networking/model/words/wordstolearn/DailyWordsWidgetDataResponse;", "startWordsPractice", "Lcom/lolaspeak/lolaspeak/networking/model/words/practice/WordsPracticeRequest;", "(Lcom/lolaspeak/lolaspeak/networking/model/words/practice/WordsPracticeRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "saveWordsPracticeResult", "Lcom/lolaspeak/lolaspeak/networking/model/words/practice/WordsPracticeResultRequest;", "(Lcom/lolaspeak/lolaspeak/networking/model/words/practice/WordsPracticeResultRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "retrieveWordsPracticeStatistics", "Lcom/lolaspeak/lolaspeak/networking/model/words/practice/WordsPracticeStatisticsResponse;", "Lcom/lolaspeak/lolaspeak/networking/model/words/practice/WordsPracticeStatisticsRequest;", "(Lcom/lolaspeak/lolaspeak/networking/model/words/practice/WordsPracticeStatisticsRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "sendUnspeakableItemFeedback", "Lcom/lolaspeak/lolaspeak/networking/model/feedbacks/UnspeakableItemFeedbackRequestData;", "(Lcom/lolaspeak/lolaspeak/networking/model/feedbacks/UnspeakableItemFeedbackRequestData;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getVocabularyTestData", "Lcom/lolaspeak/lolaspeak/networking/model/words/wordstolearn/VocabularyTestDataResponse;", "saveVocabularyTestResult", "Lcom/lolaspeak/lolaspeak/networking/model/words/wordstolearn/VocabularyTestResult;", "(Lcom/lolaspeak/lolaspeak/networking/model/words/wordstolearn/VocabularyTestResult;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getGrammarTestData", "Lcom/lolaspeak/lolaspeak/networking/model/firstlaunch/GrammarTestDataResponse;", "getLexicalTestData", "Lcom/lolaspeak/lolaspeak/networking/model/firstlaunch/LexicalTestDataResponse;", "getWordsCollectionsData", "Lcom/lolaspeak/lolaspeak/networking/model/words/main/WordsCollectionsDataResponse;", "createWordsUserPack", "Lcom/lolaspeak/lolaspeak/networking/model/words/main/WordsUserPackDataResponse;", "Lcom/lolaspeak/lolaspeak/networking/model/words/main/WordsUserPackDataRequest;", "(Lcom/lolaspeak/lolaspeak/networking/model/words/main/WordsUserPackDataRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "updateWordsUserPack", "(ILcom/lolaspeak/lolaspeak/networking/model/words/main/WordsUserPackDataRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "sentenceToWords", "Lcom/lolaspeak/lolaspeak/networking/model/favorites/SentenceToWordsResponse;", "Lcom/lolaspeak/lolaspeak/networking/model/favorites/SentenceToWordsRequest;", "(Lcom/lolaspeak/lolaspeak/networking/model/favorites/SentenceToWordsRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "addWordToFavorites", "addWordToCollection", "request", "Lcom/lolaspeak/lolaspeak/networking/model/favorites/AddWordToCollectionRequest;", "(ILcom/lolaspeak/lolaspeak/networking/model/favorites/AddWordToCollectionRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "deleteWordFromFavorites", "wordId", "deleteWordFromCollection", "deleteCollection", "getJourneyWordsToLearn", "itemId", "getJourneyWordsPracticeData", "saveJourneyWordsState", "Lcom/lolaspeak/lolaspeak/networking/model/journey/JourneyWordsProgressRequest;", "(ILcom/lolaspeak/lolaspeak/networking/model/journey/JourneyWordsProgressRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getGiftPromoList", "Lcom/lolaspeak/lolaspeak/networking/model/gift/GiftPromoListResponse;", "generateGiftCode", "Lcom/lolaspeak/lolaspeak/networking/model/gift/GiftCodeGenerationResponse;", "purchaseId", "params", "Lcom/lolaspeak/lolaspeak/networking/model/gift/GiftCodeGenerationParams;", "(Ljava/lang/String;Lcom/lolaspeak/lolaspeak/networking/model/gift/GiftCodeGenerationParams;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getGiftPurchaseList", "Lcom/lolaspeak/lolaspeak/networking/model/gift/GiftPurchaseListResponse;", "activateGiftCode", "Lcom/lolaspeak/lolaspeak/networking/model/gift/GiftCodeActivationResponse;", "code", "getLeaderboard", "Lcom/lolaspeak/lolaspeak/networking/model/leaderboard/LeaderboardResponse;", "getLeaderboardMyXp", "Lcom/lolaspeak/lolaspeak/networking/model/leaderboard/LeaderboardMyXpResponse;", "generateLeaderboardAvatar", "Lcom/lolaspeak/lolaspeak/networking/model/leaderboard/LeaderboardAvatarResponse;", "generateLeaderboardUsername", "Lcom/lolaspeak/lolaspeak/networking/model/leaderboard/LeaderboardUsernameResponse;", "saveLeaderboardAvatar", "Lcom/lolaspeak/lolaspeak/networking/model/leaderboard/LeaderboardAvatarRequest;", "(Lcom/lolaspeak/lolaspeak/networking/model/leaderboard/LeaderboardAvatarRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "saveLeaderboardUsername", "Lcom/lolaspeak/lolaspeak/networking/model/leaderboard/LeaderboardUsernameRequest;", "(Lcom/lolaspeak/lolaspeak/networking/model/leaderboard/LeaderboardUsernameRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "startLeaderboardCompetition", "checkLeaderboardResult", "Lcom/lolaspeak/lolaspeak/networking/model/leaderboard/LeaderboardResultResponse;", "notifyLeaderboardResultSeen", "getStudyBuddyData", "Lcom/lolaspeak/lolaspeak/networking/model/studybuddy/StudyBuddyDataResponse;", "collaborative", "getStudyBuddyVoiceOvers", "Lcom/lolaspeak/lolaspeak/networking/model/studybuddy/StudyBuddyVoiceOversResponse;", "saveStudyBuddyPhraseStatistics", "Lcom/lolaspeak/lolaspeak/networking/model/studybuddy/StudyBuddyPhraseStatisticsRequest;", "(Lcom/lolaspeak/lolaspeak/networking/model/studybuddy/StudyBuddyPhraseStatisticsRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getStudyBuddyIsAvailable", "Lcom/lolaspeak/lolaspeak/networking/model/studybuddy/StudyBuddyIsAvailableResponse;", "notifyStudyBuddyFinished", "getStudyBuddyLanguages", "getGrammarProgram", "Lcom/lolaspeak/lolaspeak/networking/model/grammar/GrammarProgramResponse;", "getGrammarTheoryById", "Lcom/lolaspeak/lolaspeak/networking/model/grammar/GrammarTheoryResponse;", "getGrammarTheoryByIdAndProgramId", "programId", "getGrammarTheoryByAiContentId", "postGrammarTheoryProgress", "getGrammarTopic", "postGrammarTopicProgress", "Lcom/lolaspeak/lolaspeak/networking/model/words/practice/GrammarTopicResultRequest;", "(Lcom/lolaspeak/lolaspeak/networking/model/words/practice/GrammarTopicResultRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getGrammarSpeaking", "Lcom/lolaspeak/lolaspeak/networking/model/grammar/GrammarSpeakingResponse;", "deleteGrammarSpeaking", "postGrammarSpeakingProgress", "Lcom/lolaspeak/lolaspeak/networking/model/grammar/GrammarSpeakingProgressResponse;", "taskId", "Lcom/lolaspeak/lolaspeak/networking/model/grammar/GrammarSpeakingProgressRequest;", "(ILcom/lolaspeak/lolaspeak/networking/model/grammar/GrammarSpeakingProgressRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "putGrammarSpeakingCompare", "Lcom/lolaspeak/lolaspeak/networking/model/grammar/GrammarSpeakingCompareResponse;", "Lcom/lolaspeak/lolaspeak/networking/model/grammar/GrammarSpeakingCompareRequest;", "(ILcom/lolaspeak/lolaspeak/networking/model/grammar/GrammarSpeakingCompareRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "postGrammarHistory", "Lcom/lolaspeak/lolaspeak/networking/model/grammar/GrammarHistoryRequest;", "(Lcom/lolaspeak/lolaspeak/networking/model/grammar/GrammarHistoryRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getFamilyplanData", "Lcom/lolaspeak/lolaspeak/networking/model/familyplan/FamilyPlanDataResponse;", "deleteFamilyPlanAccount", "addFamilyPlanAccount", "Lcom/lolaspeak/lolaspeak/networking/model/familyplan/FamilyPlanAccountRequest;", "(Lcom/lolaspeak/lolaspeak/networking/model/familyplan/FamilyPlanAccountRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public interface NetworkApiService {
    @PUT("/api/v1/promo/activate/{code}")
    Object activateGiftCode(@Path("code") String str, Continuation<? super GiftCodeActivationResponse> continuation);

    @POST("api/v1/familyplan")
    Object addFamilyPlanAccount(@Body FamilyPlanAccountRequest familyPlanAccountRequest, Continuation<? super OkResponse> continuation);

    @POST("/api/v1/users_unspeakable_category_word/{packId}")
    Object addWordToCollection(@Path("packId") int i, @Body AddWordToCollectionRequest addWordToCollectionRequest, Continuation<? super OkResponse> continuation);

    @POST("/api/v1/favorites/{id}")
    Object addWordToFavorites(@Path("id") int i, Continuation<? super OkResponse> continuation);

    @DELETE("/api/v1/personal_offers")
    Object cancelPersonalOffer(Continuation<? super PersonalOffersData> continuation);

    @GET("/api/v1/course_completed/{courseId}")
    Object checkCourseIsCompleted(@Path("courseId") int i, Continuation<? super CourseCompletedInfo> continuation);

    @GET("/api/v1/journeys/updates/{unitId}/{currentItemType}/{currentItemState}")
    Object checkJourneyUpdates(@Path("unitId") int i, @Path("currentItemType") String str, @Path("currentItemState") String str2, Continuation<? super JourneyUpdates> continuation);

    @GET("/api/v1/leaderboard/my_xp/notified")
    Object checkLeaderboardResult(Continuation<? super LeaderboardResultResponse> continuation);

    @POST("/api/v1/create_users_unspeakable_category")
    Object createWordsUserPack(@Body WordsUserPackDataRequest wordsUserPackDataRequest, Continuation<? super WordsUserPackDataResponse> continuation);

    @DELETE("api/v1/users")
    Object deleteAccount(Continuation<? super Unit> continuation);

    @DELETE("/api/v1/chats/{chatId}/{chatDifficulty}")
    Object deleteChat(@Path("chatId") int i, @Path("chatDifficulty") String str, Continuation<? super OkResponse> continuation);

    @DELETE("/api/v1/delete_users_unspeakable_category/{packId}")
    Object deleteCollection(@Path("packId") int i, Continuation<? super OkResponse> continuation);

    @DELETE("api/v1/familyplan/{id}")
    Object deleteFamilyPlanAccount(@Path("id") int i, Continuation<? super OkResponse> continuation);

    @DELETE("/api/v6/free_speaking/{topic_id}")
    Object deleteFreeSpeakingChat(@Path("topic_id") int i, @Query("is_user") int i2, Continuation<? super OkResponse> continuation);

    @DELETE("api/v1/grammar/speaking/{id}")
    Object deleteGrammarSpeaking(@Path("id") int i, Continuation<? super OkResponse> continuation);

    @DELETE("/api/v1/users_preferences/second_languages")
    Object deleteSecondLanguage(Continuation<? super OkResponse> continuation);

    @DELETE("/api/v1/users_unspeakable_category_word/{packId}/{wordId}")
    Object deleteWordFromCollection(@Path("packId") int i, @Path("wordId") int i2, Continuation<? super OkResponse> continuation);

    @DELETE("/api/v1/users_unspeakable_fav_word/{wordId}")
    Object deleteWordFromFavorites(@Path("wordId") int i, Continuation<? super OkResponse> continuation);

    @POST("/api/v1/free_speaking_hint")
    Object freeSpeakingHint(@Body FreeSpeakingHintRequest freeSpeakingHintRequest, @Query("is_user") int i, Continuation<? super StringResponse> continuation);

    @POST("/api/v1/free_speaking_translate")
    Object freeSpeakingTranslate(@Body FreeSpeakingTranslateRequest freeSpeakingTranslateRequest, Continuation<? super StringResponse> continuation);

    @POST("/api/v3/ai_content/chat/generate")
    Object generateAiChat(@Body AiContentGenerateRequest aiContentGenerateRequest, Continuation<? super AiContentGenerateResponse> continuation);

    @POST("/api/v1/ai_content/grammar/exercises/generate")
    Object generateAiGrammarExercise(@Body AiContentGenerateRequest aiContentGenerateRequest, Continuation<? super AiContentGenerateResponse> continuation);

    @GET("/api/v1/ai_content/grammar_speaking/generate/{id}")
    Object generateAiGrammarSpeaking(@Path("id") int i, Continuation<? super AiGenerateGrammarSpeakingResponse> continuation);

    @POST("/api/v1/ai_content/phrase/generate")
    Object generateAiPronunciation(@Body AiContentGenerateRequest aiContentGenerateRequest, Continuation<? super AiContentGenerateResponse> continuation);

    @POST("/api/v1/ai_content/words/generate")
    Object generateAiWords(@Body AiContentGenerateRequest aiContentGenerateRequest, Continuation<? super AiContentGenerateResponse> continuation);

    @POST("/api/v1/promo/generate/{purchase_id}")
    Object generateGiftCode(@Path("purchase_id") String str, @Body GiftCodeGenerationParams giftCodeGenerationParams, Continuation<? super GiftCodeGenerationResponse> continuation);

    @GET("/api/v1/leaderboard/avatar_generate")
    Object generateLeaderboardAvatar(Continuation<? super LeaderboardAvatarResponse> continuation);

    @GET("/api/v1/leaderboard/username_generate")
    Object generateLeaderboardUsername(Continuation<? super LeaderboardUsernameResponse> continuation);

    @GET("/api/v2/achievements")
    Object getAchievementsProgress(Continuation<? super AchievementsProgressData> continuation);

    @GET("/api/v1/ai_content/chat/search/prompt")
    Object getAiContentSearchPrompts(Continuation<? super AiContentSearchPromptsResponse> continuation);

    @GET("/api/v1/ai_content/grammar/exercises/{id}")
    Object getAiGrammarExercise(@Path("id") int i, Continuation<? super WordsPracticeDataResponse> continuation);

    @GET("/api/v1/ai_content/phrase/list/{packId}")
    Object getAiPronunciationList(@Path("packId") int i, Continuation<? super PronunciationPhrasesData> continuation);

    @GET("/api/v1/ai_content/history")
    Object getAiSearchHistory(@Query("p") int i, Continuation<? super AiSearchHistoryResponse> continuation);

    @GET("/api/v1/ai_content/words/list/{packId}")
    Object getAiWordsList(@Path("packId") int i, Continuation<? super WordsToLearnDataResponse> continuation);

    @GET("/api/v1/get_unspeakable_pack_words/{packId}")
    Object getBuiltInWordsPack(@Path("packId") int i, @Query("sort_by") String str, Continuation<? super WordsBuiltInPackResponse> continuation);

    @GET("api/v1/challenges/{challengeId}")
    Object getChallenge(@Path("challengeId") int i, Continuation<? super ChallengeDetailsResponse> continuation);

    @GET("api/v1/challenges")
    Object getChallenges(Continuation<? super ChallengeListResponse> continuation);

    @GET("/api/v1/chats/{chatId}/{chatDifficulty}")
    Object getChatDetails(@Path("chatId") int i, @Path("chatDifficulty") String str, Continuation<? super ChatDetails> continuation);

    @GET("/api/v1/get_unspeakable_progress/completed")
    Object getCompletedWords(@Query("sort_by") String str, Continuation<? super WordsCompletedPackResponse> continuation);

    @GET("/api/v1/courses/{id}")
    Object getCourse(@Path("id") int i, Continuation<? super CourseData> continuation);

    @GET("/api/v1/speaks/experiences")
    Object getCourses(Continuation<? super CoursesResponse> continuation);

    @GET("/api/v1/widgets/words")
    Object getDailyWordsWidgetData(Continuation<? super DailyWordsWidgetDataResponse> continuation);

    @GET("/api/v1/episodes/{id}")
    Object getEpisode(@Path("id") int i, Continuation<? super EpisodeData> continuation);

    @GET("/api/v1/episodes/{id}/journey/{unitId}")
    Object getEpisodeFromJourney(@Path("id") int i, @Path("unitId") int i2, Continuation<? super EpisodeData> continuation);

    @GET("/api/v1/episodes_info/{episodeId}")
    Object getEpisodeInfo(@Path("episodeId") int i, Continuation<? super EpisodeInfoData> continuation);

    @GET("/api/v1/episode_tips/{episodeId}")
    Object getEpisodeTips(@Path("episodeId") int i, Continuation<? super TipsData> continuation);

    @GET("/api/v1/episode_tips/{episodeId}/journey/{unitId}")
    Object getEpisodeTipsFromJourney(@Path("episodeId") int i, @Path("unitId") int i2, Continuation<? super TipsData> continuation);

    @GET("/api/v1/episodes_completed_count")
    Object getEpisodesCompletedCount(Continuation<? super EpisodesCompletedCountData> continuation);

    @GET("api/v1/familyplan")
    Object getFamilyplanData(Continuation<? super FamilyPlanDataResponse> continuation);

    @GET("/api/v1/faq")
    Object getFaq(Continuation<? super FaqResponse> continuation);

    @GET("/api/v2/get_users_unspeakable_fav_words")
    Object getFavoriteWordsPack(@Query("sort_by") String str, Continuation<? super WordsUserPackResponse> continuation);

    @GET("/api/v1/users_preferences/first_launch")
    Object getFirstLaunchData(Continuation<? super FirstLaunchResponse> continuation);

    @GET("/api/v1/hows")
    Object getFirstLaunchHows(Continuation<? super HowsResponse> continuation);

    @GET("/api/v1/whys")
    Object getFirstLaunchWhys(Continuation<? super WhysResponse> continuation);

    @GET("/api/v2/speaks/ai_chats")
    Object getFreeSpeakingByTopics(Continuation<? super FreeSpeakingByTopicsResponse> continuation);

    @GET("/api/v4/free_speaking_category_topics/{category_id}")
    Object getFreeSpeakingCategoryTopics(@Path("category_id") int i, Continuation<? super FreeSpeakingCategoryTopicsResponse> continuation);

    @GET("/api/v6/free_speaking/{topic_id}")
    Object getFreeSpeakingChatDetails(@Path("topic_id") int i, @Query("is_user") int i2, Continuation<? super FreeSpeakingChatDetails> continuation);

    @GET("/api/v1/free_speaking/program")
    Object getFreeSpeakingProgram(Continuation<? super FreeSpeakingProgramResponse> continuation);

    @GET("/api/v1/full_episodes_info/{episodeId}")
    Object getFullEpisodeInfo(@Path("episodeId") int i, Continuation<? super FullEpisodeInfoData> continuation);

    @GET("/api/v1/ai_content/chat/list")
    Object getGeneratedAiChatList(Continuation<? super GeneratedAiChatListResponse> continuation);

    @GET("/api/v1/promo/list")
    Object getGiftPromoList(Continuation<? super GiftPromoListResponse> continuation);

    @GET("/api/v1/promo/purchase/list")
    Object getGiftPurchaseList(Continuation<? super GiftPurchaseListResponse> continuation);

    @GET("api/v1/grammar/program")
    Object getGrammarProgram(Continuation<? super GrammarProgramResponse> continuation);

    @GET("api/v1/grammar/speaking/{id}")
    Object getGrammarSpeaking(@Path("id") int i, @Query("program_id") int i2, Continuation<? super GrammarSpeakingResponse> continuation);

    @GET("api/v1/grammar/speaking/{id}")
    Object getGrammarSpeaking(@Path("id") int i, Continuation<? super GrammarSpeakingResponse> continuation);

    @GET("/api/v1/grammar-test")
    Object getGrammarTestData(Continuation<? super GrammarTestDataResponse> continuation);

    @GET("api/v1/grammar/theory_by_speaking/{id}")
    Object getGrammarTheoryByAiContentId(@Path("id") int i, Continuation<? super GrammarTheoryResponse> continuation);

    @GET("api/v1/grammar/theory/{id}")
    Object getGrammarTheoryById(@Path("id") int i, Continuation<? super GrammarTheoryResponse> continuation);

    @GET("api/v1/grammar/theory/{id}")
    Object getGrammarTheoryByIdAndProgramId(@Path("id") int i, @Query("program_id") int i2, Continuation<? super GrammarTheoryResponse> continuation);

    @GET("api/v1/grammar/exercises/{id}")
    Object getGrammarTopic(@Path("id") int i, @Query("program_id") int i2, Continuation<? super WordsPracticeDataResponse> continuation);

    @GET("/api/v1/how_you_find_us")
    Object getHowDidYouFindAndAge(Continuation<? super HowDidYouFindAndAgeResponse> continuation);

    @GET("/api/v1/get_unspeakable_progress/in_progress")
    Object getInProgressWords(@Query("sort_by") String str, Continuation<? super WordsInProgressPackResponse> continuation);

    @GET("/api/v1/inbox")
    Object getInbox(Continuation<? super InboxResponseData> continuation);

    @GET("/api/v3/journeys/flow_version")
    Object getJourneyFlowVersion(Continuation<? super JourneyFlowVersionResponse> continuation);

    @GET("/api/v4/journeys/disabled")
    Object getJourneyItemTypes(Continuation<? super JourneyItemTypesResponse> continuation);

    @GET("/api/v3/journeys/words/{item_id}")
    Object getJourneyWordsPracticeData(@Path("item_id") int i, Continuation<? super WordsPracticeDataResponse> continuation);

    @GET("/api/v3/journeys/words/{item_id}")
    Object getJourneyWordsToLearn(@Path("item_id") int i, Continuation<? super WordsToLearnDataResponse> continuation);

    @GET("/api/v4/journeys/sections")
    Object getJourneysSections(Continuation<? super JourneySectionsResponse> continuation);

    @GET("/api/v2/journeys")
    Object getJourneysV2(Continuation<? super JourneyResponse> continuation);

    @GET("/api/v4/journeys/{sectionId}")
    Object getJourneysV4(@Path("sectionId") int i, Continuation<? super JourneyResponseV4> continuation);

    @GET("/api/v4/journeys")
    Object getJourneysV4(Continuation<? super JourneyResponseV4> continuation);

    @GET("/api/v3/ai_content/last")
    Object getLastGeneratedAiContent(Continuation<? super GeneratedAiContentResponse> continuation);

    @GET("/api/v1/leaderboard")
    Object getLeaderboard(Continuation<? super LeaderboardResponse> continuation);

    @GET("/api/v1/leaderboard/my_xp")
    Object getLeaderboardMyXp(Continuation<? super LeaderboardMyXpResponse> continuation);

    @GET("/api/v1/lex-test")
    Object getLexicalTestData(Continuation<? super LexicalTestDataResponse> continuation);

    @GET("/api/v1/notifications_info")
    Object getNotificationInfo(Continuation<? super NotificationInfo> continuation);

    @GET("/api/v1/personal_offers")
    Object getPersonalOffers(Continuation<? super PersonalOffersData> continuation);

    @GET("/api/v1/speaks/pronunciation")
    Object getPhrasePacks(Continuation<? super PhrasePacksResponse> continuation);

    @GET("/api/v1/episodes_phrases/{episodeId}")
    Object getPhrasesByEpisode(@Path("episodeId") int i, Continuation<? super PronunciationPhrasesData> continuation);

    @GET("/api/v1/phrases_packs/{packId}/{source}")
    Object getPhrasesByPack(@Path("packId") int i, @Path("source") PhrasesPackSource phrasesPackSource, Continuation<? super PronunciationPhrasesData> continuation);

    @GET("/api/v1/shared_progresses")
    Object getProgressData(Continuation<? super ProgressData> continuation);

    @GET("/api/v1/chats")
    Object getReadingChats(Continuation<? super ReadingChatsResponse> continuation);

    @GET("/api/v1/recents")
    Object getRecent(Continuation<? super RecentData> continuation);

    @GET("/api/v1/users_preferences/get_selected_languages")
    Object getSelectedLanguages(Continuation<? super SelectedLanguagesResponse> continuation);

    @GET("/api/v3/speaks")
    Object getSpeakData(Continuation<? super SpeakResponse> continuation);

    @GET("api/v1/struggles")
    Object getStruggles(Continuation<? super StruggleResponse> continuation);

    @GET("/api/v1/study_buddy")
    Object getStudyBuddyData(@Query("collaborative") int i, Continuation<? super StudyBuddyDataResponse> continuation);

    @GET("/api/v1/study_buddy/is_available")
    Object getStudyBuddyIsAvailable(Continuation<? super StudyBuddyIsAvailableResponse> continuation);

    @GET("/api/v1/languages/buddy")
    Object getStudyBuddyLanguages(Continuation<? super SupportedLanguagesResponse> continuation);

    @GET("/api/v1/study_buddy/voice_overs")
    Object getStudyBuddyVoiceOvers(Continuation<? super StudyBuddyVoiceOversResponse> continuation);

    @GET("/api/v1/subscription_cancellation_state")
    Object getSubscriptionCancellationState(Continuation<? super SubscriptionCancellationState> continuation);

    @GET("/api/v1/languages")
    Object getSupportedLanguages(Continuation<? super SupportedLanguagesResponse> continuation);

    @GET("/api/v1/tips/{tipId}")
    Object getTip(@Path("tipId") int i, Continuation<? super TipsData> continuation);

    @GET("/api/v2/get_users_unspeakable_category_words/{packId}")
    Object getUserWordsPack(@Path("packId") int i, @Query("sort_by") String str, Continuation<? super WordsUserPackResponse> continuation);

    @GET("/api/v1/users_preferences/levels")
    Object getUsersLevel(Continuation<? super UsersLevelResponse> continuation);

    @GET("/api/v1/vocab_test")
    Object getVocabularyTestData(Continuation<? super VocabularyTestDataResponse> continuation);

    @GET("/api/v1/watch_packs/{packId}")
    Object getWatchPackById(@Path("packId") int i, Continuation<? super WatchPackData> continuation);

    @GET("/api/v2/watch_packs")
    Object getWatchPacks(Continuation<? super WatchPacksData> continuation);

    @GET("/api/v1/watch_videos/{videoId}")
    Object getWatchVideo(@Path("videoId") int i, Continuation<? super TipsData> continuation);

    @GET("/api/v2/get_unspeakable_categories")
    Object getWordsCollectionsData(Continuation<? super WordsCollectionsDataResponse> continuation);

    @GET("/api/v3/get_unspeakable_data")
    Object getWordsData(Continuation<? super WordsDataResponse> continuation);

    @GET("/api/v2/unspeakable")
    Object getWordsToLearn(@Query("use_word_from_widget") int i, @Query("ab_test_state") String str, Continuation<? super WordsToLearnDataResponse> continuation);

    @GET("/api/v1/get_unspeakable_count")
    Object getWordsUpdateData(Continuation<? super WordsUpdateDataResponse> continuation);

    @GET("/api/v1/youtube_videos")
    Object getYoutubeVideos(Continuation<? super YoutubeVideoData> continuation);

    @GET("/api/v1/health_check")
    Object healthCheck(@Query("secs_from_gmt") int i, Continuation<? super HealthCheckResponse> continuation);

    @POST("/api/v1/activity_time")
    Object increaseActivityTime(@Body ActivityTimeResponseData activityTimeResponseData, Continuation<? super Unit> continuation);

    @GET("/api/v1/is_subscribed")
    Object isSubscribed(Continuation<? super SubscriptionInfoData> continuation);

    @POST("/api/v1/leaderboard/my_xp/notified")
    Object notifyLeaderboardResultSeen(Continuation<? super OkResponse> continuation);

    @POST("/api/v1/study_buddy/finished")
    Object notifyStudyBuddyFinished(Continuation<? super Unit> continuation);

    @POST("/api/v1/purchases/notify")
    Object notifyWasSubscribed(Continuation<? super SubscriptionInfoData> continuation);

    @POST("api/v1/grammar/history/set")
    Object postGrammarHistory(@Body GrammarHistoryRequest grammarHistoryRequest, Continuation<? super OkResponse> continuation);

    @POST("api/v1/grammar/speaking/task/{task_id}")
    Object postGrammarSpeakingProgress(@Path("task_id") int i, @Body GrammarSpeakingProgressRequest grammarSpeakingProgressRequest, Continuation<? super GrammarSpeakingProgressResponse> continuation);

    @POST("api/v1/grammar/theory/{id}")
    Object postGrammarTheoryProgress(@Path("id") int i, Continuation<? super OkResponse> continuation);

    @POST("api/v1/grammar/exercise/set")
    Object postGrammarTopicProgress(@Body GrammarTopicResultRequest grammarTopicResultRequest, Continuation<? super Unit> continuation);

    @GET("/api/v1/prepare_unspeakable")
    Object prepareUnspeakable(Continuation<? super OkResponse> continuation);

    @PUT("api/v1/grammar/speaking/task/compare/{task_id}")
    Object putGrammarSpeakingCompare(@Path("task_id") int i, @Body GrammarSpeakingCompareRequest grammarSpeakingCompareRequest, Continuation<? super GrammarSpeakingCompareResponse> continuation);

    @POST("/api/v1/push_notifications")
    Object registerFcmToken(@Body FcmTokenData fcmTokenData, Continuation<? super OkResponse> continuation);

    @POST("/api/v1/unspeakable_stat_retrieve")
    Object retrieveWordsPracticeStatistics(@Body WordsPracticeStatisticsRequest wordsPracticeStatisticsRequest, Continuation<? super WordsPracticeStatisticsResponse> continuation);

    @POST("/api/v1/users_preferences/how_you_find_us/age")
    Object saveAge(@Body AgeRequest ageRequest, Continuation<? super Unit> continuation);

    @POST("/api/v2/chats/{phraseId}/{chatDifficulty}")
    @Multipart
    Object saveChatPhraseProgress(@Path("phraseId") int i, @Path("chatDifficulty") String str, @Part MultipartBody.Part part, @Part MultipartBody.Part part2, @Part MultipartBody.Part part3, @Part MultipartBody.Part part4, @PartMap Map<String, RequestBody> map, Continuation<? super ChatPhraseProgressResponse> continuation);

    @POST("/api/v1/users_preferences/unspeakable")
    Object saveDailyWordsCount(@Body DailyWordsCountRequest dailyWordsCountRequest, Continuation<? super Unit> continuation);

    @POST("/api/v1/episode_progresses")
    Object saveEpisodesProgress(@Body EpisodeProgressRequest episodeProgressRequest, Continuation<? super Unit> continuation);

    @POST("/api/v1/users_preferences/topics")
    Object saveFavoriteTopics(@Body TopicsRequest topicsRequest, Continuation<? super Unit> continuation);

    @POST("/api/v1/users_preferences/hows")
    Object saveFirstLaunchHows(@Body HowsRequest howsRequest, Continuation<? super Unit> continuation);

    @POST("/api/v1/users_preferences/whys")
    Object saveFirstLaunchWhys(@Body WhysRequest whysRequest, Continuation<? super Unit> continuation);

    @PUT("/api/v6/free_speaking/{chat_id}")
    @Multipart
    Object saveFreeSpeakingProgress(@Path("chat_id") int i, @Part MultipartBody.Part part, @Part MultipartBody.Part part2, @Part MultipartBody.Part part3, @PartMap Map<String, RequestBody> map, Continuation<? super FreeSpeakingProgressResponse> continuation);

    @POST("/api/v1/users_preferences/how_you_find_us")
    Object saveHowDidYouFind(@Body HowDidYouFindRequest howDidYouFindRequest, Continuation<? super Unit> continuation);

    @PUT("/api/v4/journeys/disabled")
    Object saveJourneyItemType(@Body JourneyItemTypeData journeyItemTypeData, Continuation<? super OkResponse> continuation);

    @POST("/api/v4/journeys/disabled")
    Object saveJourneyItemTypes(@Body JourneySaveItemTypesRequest journeySaveItemTypesRequest, Continuation<? super OkResponse> continuation);

    @POST("/api/v3/journeys")
    Object saveJourneyV3ItemProgress(@Body JourneyItemProgressRequest journeyItemProgressRequest, Continuation<? super OkResponse> continuation);

    @POST("/api/v3/journeys/words/{item_id}")
    Object saveJourneyWordsState(@Path("item_id") int i, @Body JourneyWordsProgressRequest journeyWordsProgressRequest, Continuation<? super OkResponse> continuation);

    @POST("/api/v1/users_preferences/languages")
    Object saveLanguage(@Body LanguageRequest languageRequest, Continuation<? super Unit> continuation);

    @POST("/api/v1/users_preferences/avatar")
    Object saveLeaderboardAvatar(@Body LeaderboardAvatarRequest leaderboardAvatarRequest, Continuation<? super OkResponse> continuation);

    @POST("/api/v1/users_preferences/leaderboard_username")
    Object saveLeaderboardUsername(@Body LeaderboardUsernameRequest leaderboardUsernameRequest, Continuation<? super OkResponse> continuation);

    @POST("/api/v1/users_preferences/notifications")
    Object saveNotifications(@Body NotificationRequest notificationRequest, Continuation<? super Unit> continuation);

    @POST("/api/v1/users_preferences/onboarding")
    Object saveOnboardingFinished(Continuation<? super OkResponse> continuation);

    @POST("/api/v1/phrase_progresses")
    Object savePhraseProgress(@Body PronunciationProgressRequestData pronunciationProgressRequestData, Continuation<? super Unit> continuation);

    @POST("/api/v1/users_preferences/practice_goals")
    Object savePracticeGoal(@Body PracticeGoalRequest practiceGoalRequest, Continuation<? super Unit> continuation);

    @POST("/api/v1/users_preferences/second_languages")
    Object saveSecondLanguage(@Body SecondLanguageRequest secondLanguageRequest, Continuation<? super Unit> continuation);

    @POST("/api/v2/unspeakable")
    Object saveSelectedWords(@Body SelectWordsRequest selectWordsRequest, Continuation<? super Unit> continuation);

    @POST("/api/v1/study_buddy/update_statistics")
    Object saveStudyBuddyPhraseStatistics(@Body StudyBuddyPhraseStatisticsRequest studyBuddyPhraseStatisticsRequest, Continuation<? super Unit> continuation);

    @POST("/api/v1/tips_progresses")
    Object saveTipProgress(@Body TipsProgressRequestData tipsProgressRequestData, Continuation<? super Unit> continuation);

    @POST("/api/v1/users_preferences/struggles")
    Object saveUserStruggles(@Body StrugglesRequest strugglesRequest, Continuation<? super Unit> continuation);

    @POST("/api/v1/users_preferences/username")
    Object saveUsername(@Body UsernameRequest usernameRequest, Continuation<? super Unit> continuation);

    @POST("/api/v1/users_preferences/levels")
    Object saveUsersLevel(@Body UsersLevelRequest usersLevelRequest, Continuation<? super Unit> continuation);

    @POST("/api/v1/vocab_test")
    Object saveVocabularyTestResult(@Body VocabularyTestResult vocabularyTestResult, Continuation<? super Unit> continuation);

    @POST("/api/v1/watch_videos_progresses")
    Object saveWatchVideoProgress(@Body WatchVideoProgressRequestData watchVideoProgressRequestData, Continuation<? super Unit> continuation);

    @POST("/api/v1/set_unspeakable_word")
    Object saveWordsPracticeResult(@Body WordsPracticeResultRequest wordsPracticeResultRequest, Continuation<? super Unit> continuation);

    @POST("/api/v1/chat_feedback")
    Object sendChatFeedback(@Body ChatFeedbackRequestData chatFeedbackRequestData, Continuation<? super Unit> continuation);

    @POST("/api/v1/course_feedback")
    Object sendCourseFeedback(@Body CourseFeedbackRequestData courseFeedbackRequestData, Continuation<? super Unit> continuation);

    @POST("/api/v1/users/email")
    Object sendEmail(@Body UsersEmailRequestData usersEmailRequestData, Continuation<? super Unit> continuation);

    @POST("/api/v1/episode_feedback")
    Object sendEpisodeFeedback(@Body EpisodeFeedbackRequestData episodeFeedbackRequestData, Continuation<? super Unit> continuation);

    @POST("/api/v1/issues")
    Object sendIssue(@Body IssueRequestData issueRequestData, Continuation<? super Unit> continuation);

    @POST("/api/v1/journey_item_feedback")
    Object sendJourneyItemFeedback(@Body JourneyItemFeedbackRequestData journeyItemFeedbackRequestData, Continuation<? super Unit> continuation);

    @POST("/api/v2/journey_item_feedback")
    Object sendNewJourneyItemFeedback(@Body NewJourneyItemFeedbackRequestData newJourneyItemFeedbackRequestData, Continuation<? super Unit> continuation);

    @POST("/api/v1/subscription_cancellation_feedback")
    Object sendSubscriptionCancellationFeedback(@Body CancelSubscriptionFeedbackData cancelSubscriptionFeedbackData, Continuation<? super Unit> continuation);

    @POST("/api/v1/universal_feedback")
    Object sendUniversalFeedback(@Body UniversalFeedbackRequestData universalFeedbackRequestData, Continuation<? super Unit> continuation);

    @POST("/api/v1/unspeakable_item_feedback")
    Object sendUnspeakableItemFeedback(@Body UnspeakableItemFeedbackRequestData unspeakableItemFeedbackRequestData, Continuation<? super Unit> continuation);

    @POST("/api/v1/sentence_to_words")
    Object sentenceToWords(@Body SentenceToWordsRequest sentenceToWordsRequest, Continuation<? super SentenceToWordsResponse> continuation);

    @POST("/api/v1/leaderboard/assign")
    Object startLeaderboardCompetition(Continuation<? super OkResponse> continuation);

    @POST("api/v1/streaks_challenges")
    Object startStreakChallenge(Continuation<? super OkResponse> continuation);

    @DELETE("/api/v1/subscription_cancellation_state")
    Object startWinbackTimer(Continuation<? super OkResponse> continuation);

    @POST("/api/v3/unspeakable_practice_retrieve")
    Object startWordsPractice(@Body WordsPracticeRequest wordsPracticeRequest, Continuation<? super WordsPracticeDataResponse> continuation);

    @PUT("/api/v1/update_users_unspeakable_category/{packId}")
    Object updateWordsUserPack(@Path("packId") int i, @Body WordsUserPackDataRequest wordsUserPackDataRequest, Continuation<? super WordsUserPackDataResponse> continuation);
}
