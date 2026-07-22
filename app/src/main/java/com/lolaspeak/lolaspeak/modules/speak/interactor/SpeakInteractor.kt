package com.lolaspeak.lolaspeak.modules.speak.interactor

import com.lolaspeak.lolaspeak.modules.achievement.model.AchievementItem
import com.lolaspeak.lolaspeak.modules.custompractice.model.AiContentDisplayData
import com.lolaspeak.lolaspeak.modules.custompractice.model.AiContentType
import com.lolaspeak.lolaspeak.modules.custompractice.model.AiTabLayoutItemType
import com.lolaspeak.lolaspeak.modules.custompractice.model.SearchPromptItem
import com.lolaspeak.lolaspeak.modules.custompractice.networking.CustomPracticeNetworkingInput
import com.lolaspeak.lolaspeak.modules.leaderboard.networking.LeaderboardNetworkingInput
import com.lolaspeak.lolaspeak.modules.leaderboardresult.model.LeaderboardResultData
import com.lolaspeak.lolaspeak.modules.profile.networking.ProfileNetworkingInput
import com.lolaspeak.lolaspeak.modules.readingchats.networking.ReadingChatsNetworkingInput
import com.lolaspeak.lolaspeak.modules.speak.model.SpeakListItem
import com.lolaspeak.lolaspeak.modules.speak.model.SpeakPracticeType
import com.lolaspeak.lolaspeak.modules.speak.networking.SpeakNetworkingInput
import com.lolaspeak.lolaspeak.modules.speak.presenter.SpeakPresenterInput
import com.lolaspeak.lolaspeak.modules.studybuddy.networking.StudyBuddyNetworkingInput
import com.lolaspeak.lolaspeak.networking.model.grammar.GrammarNextPractice
import com.lolaspeak.lolaspeak.networking.model.languages.SupportedLanguagesResponse
import com.lolaspeak.lolaspeak.networking.model.speak.aicontent.GeneratedAiContent
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.MixpanelAnalyticsInput
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.model.Source
import com.lolaspeak.lolaspeak.services.leaderboard.LeaderboardMyXpServiceInput
import com.lolaspeak.lolaspeak.services.localstorage.LocalStorageInput
import com.lolaspeak.lolaspeak.services.user.User
import com.lolaspeak.lolaspeak.services.user.UserInput
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.Job
import kotlinx.coroutines.MainScope
import kotlinx.coroutines.async
import kotlinx.coroutines.joinAll
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

class SpeakInteractor(
    private val presenter: SpeakPresenterInput,
    private val mixpanelAnalytics: MixpanelAnalyticsInput,
    private val speakNetworking: SpeakNetworkingInput,
    private val customPracticeNetworking: CustomPracticeNetworkingInput,
    private val profileNetworking: ProfileNetworkingInput,
    private val readingChatsNetworking: ReadingChatsNetworkingInput,
    private val studyBuddyNetworking: StudyBuddyNetworkingInput,
    private val leaderboardNetworking: LeaderboardNetworkingInput,
    private val leaderboardMyXpService: LeaderboardMyXpServiceInput,
    private val localStorage: LocalStorageInput
) : SpeakInteractorInput, CoroutineScope by MainScope() {

    private val user: UserInput = User()
    private var initializationJob: Job? = null
    private var isInitialized = false
    private var lastGeneratedAiContentType: AiContentType = AiContentType.UNKNOWN
    private var selectedTabItem: AiTabLayoutItemType = AiTabLayoutItemType.AI_CHAT
    private var lastGeneratedAiContent: GeneratedAiContent? = null
    private var lastGeneratedAiContentAvailable = false
    private var generationLimitExceeded = false
    private var searchPromptsData: List<String> = emptyList()
    private var studyBuddyLanguages: SupportedLanguagesResponse? = null
    private var studyBuddyIsAvailable = false

    override fun onResume() {
        mixpanelAnalytics.SPEAK_VIEW()
        if (!isInitialized) {
            presenter.presentLoaderState(true)
        }
        initializationJob?.cancel()
        initializationJob = launch(Dispatchers.IO) {
            listOf(
                launch { updateSpeakData() },
                launch { updateHeaderData() },
                launch { updateStudyBuddyData() }
            ).joinAll()
            withContext(Dispatchers.Main) {
                presenter.presentLoaderState(false)
                checkFirstLoadTooltip()
                isInitialized = true
            }
        }
        checkXpChange()
        checkNewAchievements()
    }

    private fun checkFirstLoadTooltip() {
        if (localStorage.getSpeakGenerateCustomPracticeTooltipShown(user.id)) {
            return
        }
        localStorage.setSpeakGenerateCustomPracticeTooltipShown(user.id, true)
        presenter.presentGenerateCustomPracticeTooltip()
    }

    private suspend fun updateHeaderData(trackSearchResult: Boolean = false) {
        val lastGeneratedAiContentDeferred = async {
            customPracticeNetworking.getLastGeneratedAiContent()
        }
        val searchPromptsDeferred = async {
            customPracticeNetworking.getAiContentSearchPrompts()
        }
        val lastGeneratedAiContentData = lastGeneratedAiContentDeferred.await()
        lastGeneratedAiContentType = AiContentType.parse(lastGeneratedAiContentData?.contentType)
        selectedTabItem = AiTabLayoutItemType.fromAiContentType(lastGeneratedAiContentType)
        lastGeneratedAiContent = lastGeneratedAiContentData?.content
        lastGeneratedAiContentAvailable = lastGeneratedAiContentData?.available ?: false
        generationLimitExceeded = lastGeneratedAiContentData?.exceededLimit ?: false
        searchPromptsData = searchPromptsDeferred.await()?.data ?: emptyList()
        withContext(Dispatchers.Main) {
            presenter.presentSkeletonVisibility(false)
            presenter.presentAiContentTypeIcon(selectedTabItem)
            val displayData: AiContentDisplayData? = when (lastGeneratedAiContentType) {
                AiContentType.AI_CHAT -> {
                    val item = lastGeneratedAiContent?.aiChatItem
                    if (item != null) {
                        AiContentDisplayData(
                            image = lastGeneratedAiContent?.aiChatItem?.image ?: "",
                            title = lastGeneratedAiContent?.title ?: "",
                            type = lastGeneratedAiContentType,
                            started = lastGeneratedAiContent?.aiChatItem?.progress != null,
                            total = lastGeneratedAiContent?.aiChatItem?.goalsCount ?: 0,
                            completed = lastGeneratedAiContent?.aiChatItem?.progress?.goalsPassed ?: 0
                        )
                    } else {
                        null
                    }
                }
                AiContentType.PHRASES -> {
                    val item = lastGeneratedAiContent?.aiPronunciationItem
                    if (item != null) {
                        AiContentDisplayData(
                            image = "",
                            title = lastGeneratedAiContent?.title ?: "",
                            type = lastGeneratedAiContentType,
                            started = lastGeneratedAiContent?.aiPronunciationItem?.started ?: false,
                            total = lastGeneratedAiContent?.aiPronunciationItem?.progress?.total ?: 0,
                            completed = lastGeneratedAiContent?.aiPronunciationItem?.progress?.completed ?: 0
                        )
                    } else {
                        null
                    }
                }
                AiContentType.GRAMMAR_EXERCISE -> {
                    val item = lastGeneratedAiContent?.aiGrammarExerciseItem
                    if (item != null) {
                        AiContentDisplayData(
                            image = "",
                            title = lastGeneratedAiContent?.title ?: "",
                            type = lastGeneratedAiContentType,
                            started = lastGeneratedAiContent?.aiGrammarExerciseItem?.started ?: false,
                            total = 1,
                            completed = if (lastGeneratedAiContent?.aiGrammarExerciseItem?.started == true) {
                                lastGeneratedAiContent?.aiGrammarExerciseItem?.progress?.completed ?: 0
                            } else {
                                0
                            }
                        )
                    } else {
                        null
                    }
                }
                AiContentType.GRAMMAR_SPEAKING -> {
                    val item = lastGeneratedAiContent?.aiGrammarSpeakingItem
                    if (item != null) {
                        AiContentDisplayData(
                            image = "",
                            title = lastGeneratedAiContent?.title ?: "",
                            type = lastGeneratedAiContentType,
                            started = lastGeneratedAiContent?.aiGrammarSpeakingItem?.started ?: false,
                            total = lastGeneratedAiContent?.aiGrammarSpeakingItem?.progress?.total ?: 0,
                            completed = lastGeneratedAiContent?.aiGrammarSpeakingItem?.progress?.completed ?: 0
                        )
                    } else {
                        null
                    }
                }
                AiContentType.WORDS -> {
                    val item = lastGeneratedAiContent?.aiWordsItem
                    if (item != null) {
                        AiContentDisplayData(
                            image = "",
                            title = lastGeneratedAiContent?.title ?: "",
                            type = lastGeneratedAiContentType,
                            started = lastGeneratedAiContent?.aiWordsItem?.started ?: false,
                            total = 1,
                            completed = if (lastGeneratedAiContent?.aiWordsItem?.started == true) {
                                lastGeneratedAiContent?.aiWordsItem?.progress?.completed ?: 0
                            } else {
                                0
                            }
                        )
                    } else {
                        null
                    }
                }
                AiContentType.UNKNOWN -> null
            }
            if (displayData != null) {
                if (trackSearchResult) {
                    mixpanelAnalytics.SPEAK_SEARCH_RETURN_RESULT(
                        displayData.title,
                        lastGeneratedAiContentType.typeForAnalytics
                    )
                }
                presenter.presentGeneratedAiContentData(displayData, lastGeneratedAiContentAvailable)
                if (displayData.completed == 0) {
                    presenter.presentHeaderPromptItems(getSearchPromptItems(false))
                    presenter.presentGeneratedAiContentVisibility(true, true)
                } else {
                    presenter.presentHeaderPromptItems(getSearchPromptItems(true))
                    presenter.presentGeneratedAiContentVisibility(false, true)
                }
            } else {
                presenter.presentHeaderPromptItems(getSearchPromptItems(false))
                presenter.presentGeneratedAiContentVisibility(false, true)
            }
            presenter.presentSearchHistoryButton(displayData != null)
            presenter.presentHeaderPromptsVisibility(true)
        }
    }

    private fun getSearchPromptItems(withContentItem: Boolean): List<SearchPromptItem> {
        if (lastGeneratedAiContent != null && withContentItem) {
            val image = if (lastGeneratedAiContentType == AiContentType.AI_CHAT) {
                lastGeneratedAiContent?.aiChatItem?.image ?: ""
            } else {
                ""
            }
            val contentItem = SearchPromptItem(
                promptText = "",
                isContentItem = true,
                contentDisplayData = AiContentDisplayData(
                    image = image,
                    title = lastGeneratedAiContent?.title ?: "",
                    type = lastGeneratedAiContentType
                )
            )
            return listOf(contentItem) + searchPromptsData.map { prompt ->
                SearchPromptItem(
                    promptText = prompt,
                    isContentItem = false,
                    contentDisplayData = null
                )
            }
        }
        return searchPromptsData.map { prompt ->
            SearchPromptItem(
                promptText = prompt,
                isContentItem = false,
                contentDisplayData = null
            )
        }
    }

    private suspend fun updateSpeakData() {
        val speakData = speakNetworking.getSpeakData() ?: return
        val freeSpeakingItems = speakData.freeSpeaking.data.mapIndexed { index, item ->
            SpeakListItem(item, speakData.freeSpeaking.available, index)
        }
        val readingChatItems = speakData.chats.map { chat ->
            SpeakListItem(chat)
        }
        val courseItems = speakData.courses.map { course ->
            SpeakListItem(course)
        }
        val pronunciationItems = speakData.pronunciation.map { pack ->
            SpeakListItem(pack)
        }
        withContext(Dispatchers.Main) {
            if (!isInitialized) {
                val sections = speakData.position.mapNotNull { SpeakPracticeType.parse(it) }
                presenter.presentSectionsOrder(sections)
            }
            presenter.presentFreeSpeakingItems(freeSpeakingItems)
            presenter.presentReadingChatItems(readingChatItems)
            presenter.presentCourseItems(courseItems)
            presenter.presentPronunciationItems(pronunciationItems)
        }
    }

    override fun requestPreviewImages() {
        launch(Dispatchers.IO) {
            val imagesToPreload = mutableListOf<String>()
            val readingChatsResponse = readingChatsNetworking.getReadingChats()
            if (readingChatsResponse != null && readingChatsResponse.data.isNotEmpty()) {
                val covers = readingChatsResponse.data.mapNotNull { it.cover }
                val previewFrames = readingChatsResponse.data
                    .flatMap { it.chats }
                    .mapNotNull { it.previewFirstFrame }
                imagesToPreload.addAll(covers + previewFrames)
            }
            if (imagesToPreload.isNotEmpty()) {
                presenter.preloadPreviewImages(imagesToPreload)
            }
        }
    }

    private fun checkXpChange() {
        launch(Dispatchers.IO) {
            leaderboardMyXpService.checkXpChange()
        }
    }

    private fun checkNewAchievements() {
        launch(Dispatchers.IO) {
            val achievementsProgressDeferred = async {
                profileNetworking.getAchievementsProgress()
            }
            val leaderboardResultDeferred = async {
                leaderboardNetworking.checkLeaderboardResult()
            }
            val achievementsProgress = achievementsProgressDeferred.await()
            val leaderboardResult = leaderboardResultDeferred.await()
            if (achievementsProgress != null) {
                val earnedAwards = achievementsProgress.completed.map { AchievementItem(it) }
                withContext(Dispatchers.Main) {
                    achievementsProgress.currentStreak?.let {
                        presenter.presentStreakDayCompleted(it)
                    }
                    for (achievementItem in earnedAwards) {
                        presenter.presentAchievement(achievementItem)
                        mixpanelAnalytics.ACHIEVEMENTS_VIEW_ACHIEVEMENT(
                            Source.SPEAK,
                            achievementItem.kind,
                            achievementItem.level
                        )
                    }
                }
            }
            val resultData = leaderboardResult?.data
            if (resultData != null) {
                presenter.presentLeaderboardResult(LeaderboardResultData(resultData))
            }
        }
    }

    override fun requestCourse(item: SpeakListItem) {
        presenter.presentCourse(item.id)
    }

    override fun requestFreeSpeaking(item: SpeakListItem) {
        if (item.available) {
            val difficulty = localStorage.selectedChatDifficulty.toString()
            presenter.presentChatPractice(item.id, difficulty, true, false)
        } else {
            presenter.presentPaywall(Source.SPEAK)
        }
    }

    override fun requestReadingChat(item: SpeakListItem) {
        if (item.available) {
            presenter.presentChatPractice(item.id, item.level, false, false)
        } else {
            presenter.presentPaywall(Source.SPEAK)
        }
    }

    override fun requestPhrasePack(item: SpeakListItem) {
        if (item.available) {
            presenter.presentPhrasePack(item.id, false)
        } else {
            presenter.presentPaywall(Source.SPEAK)
        }
    }

    override fun requestProfile() {
        presenter.presentProfile()
    }

    override fun requestCourseList() {
        presenter.presentCourseList()
    }

    override fun requestPhrasePackList() {
        presenter.presentPhrasePackList()
    }

    override fun requestFreeSpeakingList() {
        presenter.presentFreeSpeakingList()
    }

    override fun requestReadingChats() {
        presenter.presentReadingChats()
    }

    override fun requestLastGeneratedAiContent() {
        if (lastGeneratedAiContentAvailable) {
            mixpanelAnalytics.SPEAK_SEARCH_START_PRACTICE(lastGeneratedAiContentType.typeForAnalytics)
            when (lastGeneratedAiContentType) {
                AiContentType.AI_CHAT -> {
                    val difficulty = localStorage.selectedChatDifficulty.toString()
                    val aiChatItem = lastGeneratedAiContent?.aiChatItem
                    if (aiChatItem != null) {
                        presenter.presentChatPractice(
                            aiChatItem.id,
                            difficulty,
                            true,
                            true
                        )
                    }
                }
                AiContentType.PHRASES -> {
                    val item = lastGeneratedAiContent?.aiPronunciationItem
                    if (item != null) {
                        presenter.presentPhrasePack(item.id, true)
                    }
                }
                AiContentType.GRAMMAR_EXERCISE -> {
                    val item = lastGeneratedAiContent?.aiGrammarExerciseItem
                    if (item != null) {
                        presenter.presentGrammarExercise(item.id)
                    }
                }
                AiContentType.GRAMMAR_SPEAKING -> {
                    val item = lastGeneratedAiContent?.aiGrammarSpeakingItem
                    if (item != null) {
                        presenter.presentGrammarSpeaking(item.id)
                    }
                }
                AiContentType.WORDS -> {
                    val item = lastGeneratedAiContent?.aiWordsItem
                    if (item != null) {
                        if (item.started && item.ids != null) {
                            presenter.presentWordsPractice(item.ids)
                        } else {
                            presenter.presentWordsToLearn(item.id)
                        }
                    }
                }
                AiContentType.UNKNOWN -> Unit
            }
        } else {
            presenter.presentPaywall(Source.SPEAK)
        }
    }

    override fun requestSelectedWordsPractice(wordsToLearnList: List<Int>) {
        if (wordsToLearnList.isNotEmpty()) {
            presenter.presentWordsPractice(wordsToLearnList)
        }
    }

    override fun requestGrammarNextPractice(nextPractice: GrammarNextPractice) {
        presenter.presentGrammarSpeaking(nextPractice.id)
    }

    override fun onPromptItemClickedFromHeader(item: SearchPromptItem) {
        if (item.isContentItem) {
            presenter.presentHeaderPromptItems(getSearchPromptItems(false))
            presenter.presentGeneratedAiContentVisibility(true, true)
            return
        }
        if (generationLimitExceeded) {
            presenter.presentLimitExceededMessage()
            return
        }
        mixpanelAnalytics.SPEAK_SEARCH_PRESS_SUGGESTION(item.promptText)
        presenter.presentSearchHistory(item.promptText, selectedTabItem.tabPosition)
    }

    private suspend fun updateStudyBuddyData() {
        studyBuddyLanguages = studyBuddyNetworking.getStudyBuddyLanguages()
        val availability = studyBuddyNetworking.getStudyBuddyIsAvailable()
        studyBuddyIsAvailable = availability?.available ?: false
    }

    override fun requestStudyBuddy() {
        val languages = studyBuddyLanguages?.data
        if (languages != null) {
            if (languages.isNotEmpty()) {
                for (language in languages) {
                    if (language.iso == localStorage.currentLanguage ||
                        language.iso == localStorage.secondLanguage
                    ) {
                        openStudyBuddy()
                        return
                    }
                }
            }
        }
        presenter.presentLanguagesForStudyBuddy()
    }

    override fun onStudyBuddyLanguageSelected() {
        val languages = studyBuddyLanguages?.data ?: return
        if (languages.isEmpty()) {
            return
        }
        for (language in languages) {
            if (language.iso == localStorage.currentLanguage ||
                language.iso == localStorage.secondLanguage
            ) {
                openStudyBuddy()
                return
            }
        }
    }

    private fun openStudyBuddy() {
        if (studyBuddyIsAvailable) {
            presenter.presentStudyBuddy()
            return
        }
        presenter.presentPaywall(Source.BUDDY)
    }

    override fun requestSearchHistory() {
        presenter.presentSearchHistory(selectedTab = selectedTabItem.tabPosition)
    }

    override fun requestPaywallFromBadge() {
        presenter.presentPaywall(Source.PAYWALL_BADGE)
    }

    override fun requestGiftPurchaseScreen() {
        presenter.presentGiftPurchaseScreen()
    }
}
