package com.lolaspeak.lolaspeak.modules.speak.interactor

import com.lolaspeak.lolaspeak.modules.custompractice.model.AiContentDisplayData
import com.lolaspeak.lolaspeak.modules.custompractice.model.AiContentType
import com.lolaspeak.lolaspeak.modules.custompractice.model.AiTabLayoutItemType
import com.lolaspeak.lolaspeak.modules.custompractice.model.SearchPromptItem
import com.lolaspeak.lolaspeak.modules.custompractice.networking.CustomPracticeNetworkingInput
import com.lolaspeak.lolaspeak.modules.leaderboard.networking.LeaderboardNetworkingInput
import com.lolaspeak.lolaspeak.modules.profile.networking.ProfileNetworkingInput
import com.lolaspeak.lolaspeak.modules.readingchats.networking.ReadingChatsNetworkingInput
import com.lolaspeak.lolaspeak.modules.speak.model.SpeakListItem
import com.lolaspeak.lolaspeak.modules.speak.networking.SpeakNetworkingInput
import com.lolaspeak.lolaspeak.modules.speak.presenter.SpeakPresenterInput
import com.lolaspeak.lolaspeak.modules.studybuddy.networking.StudyBuddyNetworkingInput
import com.lolaspeak.lolaspeak.networking.model.grammar.GrammarNextPractice
import com.lolaspeak.lolaspeak.networking.model.languages.SupportedLanguagesResponse
import com.lolaspeak.lolaspeak.networking.model.languages.UsersLanguage
import com.lolaspeak.lolaspeak.networking.model.speak.aicontent.GeneratedAiChatItem
import com.lolaspeak.lolaspeak.networking.model.speak.aicontent.GeneratedAiContent
import com.lolaspeak.lolaspeak.networking.model.speak.aicontent.GeneratedAiContentItem
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.MixpanelAnalyticsInput
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.model.Source
import com.lolaspeak.lolaspeak.services.leaderboard.LeaderboardMyXpServiceInput
import com.lolaspeak.lolaspeak.services.localstorage.LocalStorageInput
import com.lolaspeak.lolaspeak.services.user.User
import com.lolaspeak.lolaspeak.services.user.UserInput
import io.sentry.SentryBaseEvent
import java.util.ArrayList
import java.util.Collection
import java.util.Iterator
import java.util.List
import java.util.concurrent.CancellationException
import kotlin.NoWhenBranchMatchedException
import kotlin.collections.CollectionsKt
import kotlin.coroutines.Continuation
import kotlin.coroutines.CoroutineContext
import kotlinx.coroutines.BuildersKt
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.CoroutineScopeKt
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.Job
class SpeakInteractor : SpeakInteractorInput, CoroutineScope {
    private var k: ,
    private val customPracticeNetworking: CustomPracticeNetworkingInput
    private var generationLimitExceeded: Boolean
    private var initializationJob: Job
    private var isInitialized: Boolean
    private var lastGeneratedAiContent: GeneratedAiContent
    private var lastGeneratedAiContentAvailable: Boolean
    private var lastGeneratedAiContentType: AiContentType
    private val leaderboardMyXpService: LeaderboardMyXpServiceInput
    private val leaderboardNetworking: LeaderboardNetworkingInput
    private val localStorage: LocalStorageInput
    private val mixpanelAnalytics: MixpanelAnalyticsInput
    private val presenter: SpeakPresenterInput
    private val profileNetworking: ProfileNetworkingInput
    private val readingChatsNetworking: ReadingChatsNetworkingInput
    private var searchPromptsData: List<String>
    private var selectedTabItem: AiTabLayoutItemType
    private val speakNetworking: SpeakNetworkingInput
    private var studyBuddyIsAvailable: Boolean
    private var studyBuddyLanguages: SupportedLanguagesResponse
    private val studyBuddyNetworking: StudyBuddyNetworkingInput
    private val user: UserInput
    fun checkFirstLoadTooltip(): Unit {
        if (localStorage.getSpeakGenerateCustomPracticeTooltipShown(user.getId())) {
        return
        localStorage.setSpeakGenerateCustomPracticeTooltipShown(user.getId(), true)
        presenter.presentGenerateCustomPracticeTooltip()
    }
    override suspend fun updateHeaderData(r14: Boolean): Any {
        /*
        Method dump skipped, instructions count: 321
        To view this dump add '--comments-level debug' option
        */
        throw UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.modules.speak.interactor.SpeakInteractor.updateHeaderData(boolean, kotlin.coroutines.Continuation):java.lang.Object")
    }
    fun getSearchPromptItems(withContentItem: Boolean): List<SearchPromptItem> {
        String str
        String str2
        GeneratedAiContent generatedAiContent
        GeneratedAiChatItem aiChatItem
        if (lastGeneratedAiContent != null && withContentItem) {
        if (lastGeneratedAiContentType != AiContentType.AI_CHAT || (generatedAiContent = lastGeneratedAiContent) == null || (aiChatItem = generatedAiContent.getAiChatItem()) == null || (str = aiChatItem.getImage()) == null) {
        str = ""
        val generatedAiContent2: GeneratedAiContent = lastGeneratedAiContent
        if (generatedAiContent2 == null || (str2 = generatedAiContent2.getTitle()) == null) {
        str2 = ""
        val listOf: List = listOf(SearchPromptItem("", true, AiContentDisplayData(str, str2, lastGeneratedAiContentType)))
        val list: List<String> = searchPromptsData
        val arrayList: ArrayList = ArrayList(collectionSizeOrDefault(list, 10))
        val it: Iterator<T> = list.iterator()
        while (it.hasNext()) {
        arrayList.add(SearchPromptItem((String) it.next(), false, null))
        return plus((Collection) listOf, (Iterable) arrayList)
        val list2: List<String> = searchPromptsData
        val arrayList2: ArrayList = ArrayList(collectionSizeOrDefault(list2, 10))
        val it2: Iterator<T> = list2.iterator()
        while (it2.hasNext()) {
        arrayList2.add(SearchPromptItem((String) it2.next(), false, null))
        return arrayList2
    }
    override suspend fun updateSpeakData(): Any {
        /*
        Method dump skipped, instructions count: 361
        To view this dump add '--comments-level debug' option
        */
        throw UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.modules.speak.interactor.SpeakInteractor.updateSpeakData(kotlin.coroutines.Continuation):java.lang.Object")
    }
    fun requestPreviewImages(): Unit {
        launch(this, Dispatchers.getIO(), null, SpeakInteractor$requestPreviewImages$1(this, null), 2, null)
    }
    fun checkXpChange(): Unit {
        launch(this, Dispatchers.getIO(), null, SpeakInteractor$checkXpChange$1(this, null), 2, null)
    }
    fun checkNewAchievements(): Unit {
        launch(this, Dispatchers.getIO(), null, SpeakInteractor$checkNewAchievements$1(this, null), 2, null)
    }
    fun requestCourse(item: SpeakListItem): Unit {
        presenter.presentCourse(item.getId())
    }
    fun requestFreeSpeaking(item: SpeakListItem): Unit {
        if (item.getAvailable()) {
        presenter.presentChatPractice(item.getId(), localStorage.getSelectedChatDifficulty().toString(), true, false)
        } else {
        presenter.presentPaywall(Source.SPEAK)
    }
    fun requestReadingChat(item: SpeakListItem): Unit {
        if (item.getAvailable()) {
        presenter.presentChatPractice(item.getId(), item.getLevel(), false, false)
        } else {
        presenter.presentPaywall(Source.SPEAK)
    }
    fun requestPhrasePack(item: SpeakListItem): Unit {
        if (item.getAvailable()) {
        presenter.presentPhrasePack(item.getId(), false)
        } else {
        presenter.presentPaywall(Source.SPEAK)
    }
    fun requestProfile(): Unit {
        presenter.presentProfile()
    }
    fun requestCourseList(): Unit {
        presenter.presentCourseList()
    }
    fun requestPhrasePackList(): Unit {
        presenter.presentPhrasePackList()
    }
    fun requestFreeSpeakingList(): Unit {
        presenter.presentFreeSpeakingList()
    }
    fun requestReadingChats(): Unit {
        presenter.presentReadingChats()
    }
    fun requestLastGeneratedAiContent(): Unit {
        if (lastGeneratedAiContentAvailable) {
        mixpanelAnalytics.SPEAK_SEARCH_START_PRACTICE(lastGeneratedAiContentType.getTypeForAnalytics())
        switch (WhenMappings.$EnumSwitchMapping$0[lastGeneratedAiContentType.ordinal()]) {
        case 1:
        val chatDifficulty: String = localStorage.getSelectedChatDifficulty().toString()
        val generatedAiContent: GeneratedAiContent = lastGeneratedAiContent
        if ((generatedAiContent != null ? generatedAiContent.getAiChatItem() : null) != null) {
        val speakPresenterInput: SpeakPresenterInput = presenter
        val generatedAiContent2: GeneratedAiContent = lastGeneratedAiContent
        Intrinsics.checkNotNull(generatedAiContent2)
        val aiChatItem: GeneratedAiChatItem = generatedAiContent2.getAiChatItem()
        Intrinsics.checkNotNull(aiChatItem)
        speakPresenterInput.presentChatPractice(aiChatItem.getId(), chatDifficulty, true, true)
        return
        return
        case 2:
        val generatedAiContent3: GeneratedAiContent = lastGeneratedAiContent
        if ((generatedAiContent3 != null ? generatedAiContent3.getAiPronunciationItem() : null) != null) {
        val speakPresenterInput2: SpeakPresenterInput = presenter
        val generatedAiContent4: GeneratedAiContent = lastGeneratedAiContent
        Intrinsics.checkNotNull(generatedAiContent4)
        val aiPronunciationItem: GeneratedAiContentItem = generatedAiContent4.getAiPronunciationItem()
        Intrinsics.checkNotNull(aiPronunciationItem)
        speakPresenterInput2.presentPhrasePack(aiPronunciationItem.getId(), true)
        return
        return
        case 3:
        val generatedAiContent5: GeneratedAiContent = lastGeneratedAiContent
        if ((generatedAiContent5 != null ? generatedAiContent5.getAiGrammarExerciseItem() : null) != null) {
        val speakPresenterInput3: SpeakPresenterInput = presenter
        val generatedAiContent6: GeneratedAiContent = lastGeneratedAiContent
        Intrinsics.checkNotNull(generatedAiContent6)
        val aiGrammarExerciseItem: GeneratedAiContentItem = generatedAiContent6.getAiGrammarExerciseItem()
        Intrinsics.checkNotNull(aiGrammarExerciseItem)
        speakPresenterInput3.presentGrammarExercise(aiGrammarExerciseItem.getId())
        return
        return
        case 4:
        val generatedAiContent7: GeneratedAiContent = lastGeneratedAiContent
        if ((generatedAiContent7 != null ? generatedAiContent7.getAiGrammarSpeakingItem() : null) != null) {
        val speakPresenterInput4: SpeakPresenterInput = presenter
        val generatedAiContent8: GeneratedAiContent = lastGeneratedAiContent
        Intrinsics.checkNotNull(generatedAiContent8)
        val aiGrammarSpeakingItem: GeneratedAiContentItem = generatedAiContent8.getAiGrammarSpeakingItem()
        Intrinsics.checkNotNull(aiGrammarSpeakingItem)
        speakPresenterInput4.presentGrammarSpeaking(aiGrammarSpeakingItem.getId())
        return
        return
        case 5:
        val generatedAiContent9: GeneratedAiContent = lastGeneratedAiContent
        val aiWordsItem: GeneratedAiContentItem = generatedAiContent9 != null ? generatedAiContent9.getAiWordsItem() : null
        if (aiWordsItem != null) {
        if (aiWordsItem.getStarted() && aiWordsItem.getIds() != null) {
        presenter.presentWordsPractice(aiWordsItem.getIds())
        return
        } else {
        presenter.presentWordsToLearn(aiWordsItem.getId())
        return
        return
        case 6:
        return
        default:
        throw NoWhenBranchMatchedException()
        presenter.presentPaywall(Source.SPEAK)
    }
    fun requestSelectedWordsPractice(wordsToLearnList: List<Integer>): Unit {
        if (wordsToLearnList.isEmpty()) {
        return
        presenter.presentWordsPractice(wordsToLearnList)
    }
    fun requestGrammarNextPractice(nextPractice: GrammarNextPractice): Unit {
        presenter.presentGrammarSpeaking(nextPractice.getId())
    }
    fun onPromptItemClickedFromHeader(item: SearchPromptItem): Unit {
        if (item.isContentItem()) {
        presenter.presentHeaderPromptItems(getSearchPromptItems(false))
        presenter.presentGeneratedAiContentVisibility(true, true)
        } else if (generationLimitExceeded) {
        presenter.presentLimitExceededMessage()
        } else {
        mixpanelAnalytics.SPEAK_SEARCH_PRESS_SUGGESTION(item.getPromptText())
        presenter.presentSearchHistory(item.getPromptText(), selectedTabItem.getTabPosition())
    }
    override suspend fun updateStudyBuddyData(): Any {
        /*
        r5 = this
        val r0: Boolean = r6 instanceof com.lolaspeak.lolaspeak.modules.speak.interactor.SpeakInteractor$updateStudyBuddyData$1
        if (r0 == 0) goto L14
        r0 = r6
        val r0: SpeakInteractor$updateStudyBuddyData$1 = (com.lolaspeak.lolaspeak.modules.speak.interactor.SpeakInteractor$updateStudyBuddyData$1) r0
        val r1: Int = r0.label
        r2 = -2147483648(0xffffffff80000000, float:-0.0)
        r1 = r1 & r2
        if (r1 == 0) goto L14
        val r6: Int = r0.label
        val r6: Int = r6 - r2
        r0.label = r6
        goto L19
        L14:
        val r0: SpeakInteractor$updateStudyBuddyData$1 = com.lolaspeak.lolaspeak.modules.speak.interactor.SpeakInteractor$updateStudyBuddyData$1
        r0.<init>(r5, r6)
        L19:
        val r6: Any = r0.result
        val r1: Any = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
        val r2: Int = r0.label
        r3 = 2
        r4 = 1
        if (r2 == 0) goto L41
        if (r2 == r4) goto L39
        if (r2 != r3) goto L31
        val r5: Any = r0.L$0
        val r5: SpeakInteractor = (com.lolaspeak.lolaspeak.modules.speak.interactor.SpeakInteractor) r5
        kotlin.ResultKt.throwOnFailure(r6)
        goto L63
        L31:
        val r5: IllegalStateException = java.lang.IllegalStateException
        val r6: String = "call to 'resume' before 'invoke' with coroutine"
        r5.<init>(r6)
        throw r5
        L39:
        val r2: Any = r0.L$0
        val r2: SpeakInteractor = (com.lolaspeak.lolaspeak.modules.speak.interactor.SpeakInteractor) r2
        kotlin.ResultKt.throwOnFailure(r6)
        goto L52
        L41:
        kotlin.ResultKt.throwOnFailure(r6)
        val r6: StudyBuddyNetworkingInput = r5.studyBuddyNetworking
        r0.L$0 = r5
        r0.label = r4
        val r6: Any = r6.getStudyBuddyLanguages(r0)
        if (r6 != r1) goto L51
        goto L62
        L51:
        r2 = r5
        L52:
        val r6: SupportedLanguagesResponse = (com.lolaspeak.lolaspeak.networking.model.languages.SupportedLanguagesResponse) r6
        r2.studyBuddyLanguages = r6
        val r6: StudyBuddyNetworkingInput = r5.studyBuddyNetworking
        r0.L$0 = r5
        r0.label = r3
        val r6: Any = r6.getStudyBuddyIsAvailable(r0)
        if (r6 != r1) goto L63
        L62:
        return r1
        L63:
        val r6: StudyBuddyIsAvailableResponse = (com.lolaspeak.lolaspeak.networking.model.studybuddy.StudyBuddyIsAvailableResponse) r6
        if (r6 == 0) goto L6c
        val r6: Boolean = r6.getAvailable()
        goto L6d
        L6c:
        r6 = 0
        L6d:
        r5.studyBuddyIsAvailable = r6
        val r5: Unit = kotlin.Unit
        return r5
        */
        throw UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.modules.speak.interactor.SpeakInteractor.updateStudyBuddyData(kotlin.coroutines.Continuation):java.lang.Object")
    }
    fun requestStudyBuddy(): Unit {
        List<UsersLanguage> data
        val supportedLanguagesResponse: SupportedLanguagesResponse = studyBuddyLanguages
        if (supportedLanguagesResponse != null && (data = supportedLanguagesResponse.getData()) != null) {
        val list: List<UsersLanguage> = data
        if (!(list instanceof Collection) || !list.isEmpty()) {
        for (UsersLanguage usersLanguage : list) {
        if (Intrinsics.areEqual(usersLanguage.getIso(), localStorage.getCurrentLanguage()) || Intrinsics.areEqual(usersLanguage.getIso(), localStorage.getSecondLanguage())) {
        openStudyBuddy()
        return
        presenter.presentLanguagesForStudyBuddy()
    }
    fun onStudyBuddyLanguageSelected(): Unit {
        List<UsersLanguage> data
        val supportedLanguagesResponse: SupportedLanguagesResponse = studyBuddyLanguages
        if (supportedLanguagesResponse == null || (data = supportedLanguagesResponse.getData()) == null) {
        return
        val list: List<UsersLanguage> = data
        if ((list instanceof Collection) && list.isEmpty()) {
        return
        for (UsersLanguage usersLanguage : list) {
        if (Intrinsics.areEqual(usersLanguage.getIso(), localStorage.getCurrentLanguage()) || Intrinsics.areEqual(usersLanguage.getIso(), localStorage.getSecondLanguage())) {
        openStudyBuddy()
        return
    }
    fun openStudyBuddy(): Unit {
        if (studyBuddyIsAvailable) {
        presenter.presentStudyBuddy()
        } else {
        presenter.presentPaywall(Source.BUDDY)
    }
    fun requestSearchHistory(): Unit {
        SpeakPresenterInput.presentSearchHistory$default(presenter, null, selectedTabItem.getTabPosition(), 1, null)
    }
    fun requestPaywallFromBadge(): Unit {
        presenter.presentPaywall(Source.PAYWALL_BADGE)
    }
    fun requestGiftPurchaseScreen(): Unit {
        presenter.presentGiftPurchaseScreen()
    }
}
