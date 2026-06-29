package com.lolaspeak.lolaspeak.modules.words.interactor

import com.lolaspeak.lolaspeak.modules.achievement.model.AchievementItem
import com.lolaspeak.lolaspeak.modules.achievement.model.AchievementState
import com.lolaspeak.lolaspeak.modules.leaderboard.networking.LeaderboardNetworkingInput
import com.lolaspeak.lolaspeak.modules.profile.networking.ProfileNetworkingInput
import com.lolaspeak.lolaspeak.modules.words.model.WordsCollectionKind
import com.lolaspeak.lolaspeak.modules.words.model.WordsCountItem
import com.lolaspeak.lolaspeak.modules.words.model.WordsPack
import com.lolaspeak.lolaspeak.modules.words.networking.WordsNetworkingInput
import com.lolaspeak.lolaspeak.modules.words.presenter.WordsPresenterInput
import com.lolaspeak.lolaspeak.networking.model.words.main.WordsOffset
import com.lolaspeak.lolaspeak.services.analytics.internal_v2.InternalAnalyticsV2Input
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.MixpanelAnalyticsInput
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.model.Source
import com.lolaspeak.lolaspeak.services.leaderboard.LeaderboardMyXpServiceInput
import com.lolaspeak.lolaspeak.services.localstorage.LocalStorageInput
import com.lolaspeak.lolaspeak.services.paywall.PaywallServiceInput
import com.lolaspeak.lolaspeak.services.paywall.model.PaywallInfo
import com.lolaspeak.lolaspeak.services.user.User
import com.lolaspeak.lolaspeak.services.user.UserInput
import io.sentry.SentryBaseEvent
import java.util.ArrayList
import java.util.Iterator
import java.util.List
import java.util.concurrent.CancellationException
import kotlin.collections.CollectionsKt
import kotlin.coroutines.CoroutineContext
import kotlinx.coroutines.BuildersKt
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.CoroutineScopeKt
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.Job
class WordsInteractor : WordsInteractorInput, CoroutineScope {
    private var k: ,
    private var canShowWidgetPicker: Boolean
    private var feedbackRequested: Boolean
    private var feedbackWords: List<Integer>
    private var initializationJob: Job
    private val internalAnalyticsV2: InternalAnalyticsV2Input
    private var isInitialized: Boolean
    private var isVocabularyTestCompleted: Boolean
    private val leaderboardMyXpService: LeaderboardMyXpServiceInput
    private val leaderboardNetworking: LeaderboardNetworkingInput
    private val localStorage: LocalStorageInput
    private val mixpanelAnalytics: MixpanelAnalyticsInput
    private val paywallService: PaywallServiceInput
    private var practiceAvailable: Boolean
    private val presenter: WordsPresenterInput
    private val profileNetworking: ProfileNetworkingInput
    private var secondsNextPractice: Long
    private var totalCompleted: Int
    private var totalInProgress: Int
    private var totalTodayCompleted: Int
    private var totalTodayInProgress: Int
    private var unspeakableWordsCount: Int
    private val user: UserInput
    private val wordsNetworking: WordsNetworkingInput
    private var wordsOffsets: List<WordsOffset>
    fun getCoroutineContext(): CoroutineContext {
        return $$delegate_0.getCoroutineContext()
    }
    fun WordsInteractor(presenter: WordsPresenterInput, localStorage: LocalStorageInput, wordsNetworking: WordsNetworkingInput, profileNetworking: ProfileNetworkingInput, leaderboardNetworking: LeaderboardNetworkingInput, paywallService: PaywallServiceInput, leaderboardMyXpService: LeaderboardMyXpServiceInput, mixpanelAnalytics: MixpanelAnalyticsInput, internalAnalyticsV2: InternalAnalyticsV2Input): public {
        $$delegate_0 = CoroutineScopeKt.MainScope()
        presenter = presenter
        localStorage = localStorage
        wordsNetworking = wordsNetworking
        profileNetworking = profileNetworking
        leaderboardNetworking = leaderboardNetworking
        paywallService = paywallService
        leaderboardMyXpService = leaderboardMyXpService
        mixpanelAnalytics = mixpanelAnalytics
        internalAnalyticsV2 = internalAnalyticsV2
        user = User()
        wordsOffsets = emptyList()
        unspeakableWordsCount = 2
    }
    fun onResume(): Unit {
        mixpanelAnalytics.WORDS_VIEW()
        updateData()
        checkXpChange()
        checkNewAchievements()
        if (feedbackRequested) {
        val z: Boolean = false
        feedbackRequested = false
        val wordsPracticeCount: Int = localStorage.getWordsPracticeCount(user.getId())
        if ((wordsPracticeCount - 1) % 15 == 0 && !localStorage.getDailyWordsWidgetModalShown(user.getId(), wordsPracticeCount)) {
        z = true
        if (canShowWidgetPicker && z) {
        localStorage.setDailyWordsWidgetModalShown(user.getId(), wordsPracticeCount, true)
        presenter.presentDailyWordsWidgetModal()
        } else {
        showFeedback()
    }
    fun checkXpChange(): Unit {
        launch(this, Dispatchers.getIO(), null, WordsInteractor$checkXpChange$1(this, null), 2, null)
    }
    fun setCanShowWidgetPicker(canShowWidgetPicker: Boolean): Unit {
        canShowWidgetPicker = canShowWidgetPicker
    }
    fun showFeedback(): Unit {
        if (localStorage.getFirstWordsFeedbackShown(user.getId())) {
        presenter.presentFiveStarRateModal()
        } else {
        localStorage.setFirstWordsFeedbackShown(user.getId(), true)
        presenter.presentFirstWordsFeedbackModal()
    }
    fun updateData(): Unit {
        Job launch$default
        if (!isInitialized) {
        presenter.presentLoaderState(true)
        val job: Job = initializationJob
        if (job != null) {
        Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null)
        launch$default = launch(this, Dispatchers.getIO(), null, WordsInteractor$updateData$1(this, null), 2, null)
        initializationJob = launch$default
    }
    fun showTooltips(): Job {
        Job launch$default
        launch$default = launch(this, Dispatchers.getMain(), null, WordsInteractor$showTooltips$1(this, null), 2, null)
        return launch$default
    }
    fun presentMyWordsScreen(): Unit {
        val currentTimeMillis: Long = (secondsNextPractice * 1000) - System.currentTimeMillis()
        presenter.presentLearnedCount(totalCompleted, totalTodayCompleted)
        presenter.presentInProgressCount(totalInProgress, totalTodayInProgress)
        presenter.presentStartButton(practiceAvailable, currentTimeMillis)
    }
    fun checkNewAchievements(): Unit {
        launch(this, Dispatchers.getIO(), null, WordsInteractor$checkNewAchievements$1(this, null), 2, null)
    }
    fun requestProfile(): Unit {
        presenter.presentProfile()
    }
    fun openAchievement(item: AchievementItem): Unit {
        if (item.getState() == AchievementState.COMPLETED) {
        presenter.presentAchievement(item, false)
        mixpanelAnalytics.ACHIEVEMENTS_VIEW_ACHIEVEMENT(Source.WORDS, item.getKind(), item.getLevel())
    }
    fun wordsTimerFinished(): Unit {
        practiceAvailable = true
        presenter.presentStartButton(true, 0L)
    }
    fun requestWordsCountModal(): Unit {
        val currentPaywallInfo: PaywallInfo = paywallService.getCurrentPaywallInfo()
        val z: Boolean = currentPaywallInfo != null && currentPaywallInfo.getIsSubscribed()
        val listOf: List = listOf((Object[]) Integer[]{2, 4, 8, 12, 16})
        val arrayList: ArrayList = ArrayList(collectionSizeOrDefault(listOf, 10))
        val it: Iterator = listOf.iterator()
        while (it.hasNext()) {
        val intValue: Int = ((Number) it.next()).intValue()
        arrayList.add(WordsCountItem(intValue, intValue == unspeakableWordsCount, intValue == 2 || z))
        presenter.presentWordsCountModal(arrayList)
    }
    fun requestWordsCount(selectedWordsCount: WordsCountItem): Unit {
        if (selectedWordsCount.getCount() != unspeakableWordsCount) {
        if (selectedWordsCount.getAvailable()) {
        launch(this, Dispatchers.getIO(), null, WordsInteractor$requestWordsCount$1(this, selectedWordsCount, null), 2, null)
        } else {
        presenter.presentPaywall(Source.WORDS)
    }
    override suspend fun updateWordsProgress(): Any {
        /*
        r6 = this
        val r0: Boolean = r7 instanceof com.lolaspeak.lolaspeak.modules.words.interactor.WordsInteractor$updateWordsProgress$1
        if (r0 == 0) goto L14
        r0 = r7
        val r0: WordsInteractor$updateWordsProgress$1 = (com.lolaspeak.lolaspeak.modules.words.interactor.WordsInteractor$updateWordsProgress$1) r0
        val r1: Int = r0.label
        r2 = -2147483648(0xffffffff80000000, float:-0.0)
        r1 = r1 & r2
        if (r1 == 0) goto L14
        val r7: Int = r0.label
        val r7: Int = r7 - r2
        r0.label = r7
        goto L19
        L14:
        val r0: WordsInteractor$updateWordsProgress$1 = com.lolaspeak.lolaspeak.modules.words.interactor.WordsInteractor$updateWordsProgress$1
        r0.<init>(r6, r7)
        L19:
        val r7: Any = r0.result
        val r1: Any = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
        val r2: Int = r0.label
        r3 = 2
        r4 = 1
        if (r2 == 0) goto L3d
        if (r2 == r4) goto L39
        if (r2 != r3) goto L31
        val r6: Any = r0.L$0
        val r6: WordsUpdateDataResponse = (com.lolaspeak.lolaspeak.networking.model.words.main.WordsUpdateDataResponse) r6
        kotlin.ResultKt.throwOnFailure(r7)
        goto L90
        L31:
        val r6: IllegalStateException = java.lang.IllegalStateException
        val r7: String = "call to 'resume' before 'invoke' with coroutine"
        r6.<init>(r7)
        throw r6
        L39:
        kotlin.ResultKt.throwOnFailure(r7)
        goto L4b
        L3d:
        kotlin.ResultKt.throwOnFailure(r7)
        val r7: WordsNetworkingInput = r6.wordsNetworking
        r0.label = r4
        val r7: Any = r7.getWordsUpdateData(r0)
        if (r7 != r1) goto L4b
        goto L8f
        L4b:
        val r7: WordsUpdateDataResponse = (com.lolaspeak.lolaspeak.networking.model.words.main.WordsUpdateDataResponse) r7
        if (r7 == 0) goto L93
        val r2: List = r7.getOffsets()
        r6.wordsOffsets = r2
        val r2: Int = r7.getUnspeakableWordsCount()
        r6.unspeakableWordsCount = r2
        val r2: Int = r7.getTotalCompleted()
        r6.totalCompleted = r2
        val r2: Int = r7.getTotalTodayCompleted()
        r6.totalTodayCompleted = r2
        val r2: Int = r7.getTotalInProgress()
        r6.totalInProgress = r2
        val r2: Int = r7.getTotalTodayInProgress()
        r6.totalTodayInProgress = r2
        val r2: MainCoroutineDispatcher = kotlinx.coroutines.Dispatchers.getMain()
        val r2: CoroutineContext = (kotlin.coroutines.CoroutineContext) r2
        val r4: WordsInteractor$updateWordsProgress$2 = com.lolaspeak.lolaspeak.modules.words.interactor.WordsInteractor$updateWordsProgress$2
        r5 = 0
        r4.<init>(r6, r5)
        val r4: Function2 = (kotlin.jvm.functions.Function2) r4
        val r6: Any = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r7)
        r0.L$0 = r6
        r0.label = r3
        val r6: Any = kotlinx.coroutines.withContext(r2, r4, r0)
        if (r6 != r1) goto L90
        L8f:
        return r1
        L90:
        val r6: Unit = kotlin.Unit
        return r6
        L93:
        val r6: Unit = kotlin.Unit
        return r6
        */
        throw UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.modules.words.interactor.WordsInteractor.updateWordsProgress(kotlin.coroutines.Continuation):java.lang.Object")
    }
    fun requestWordsBuiltInPack(item: WordsPack): Unit {
        if (item.isAvailable()) {
        mixpanelAnalytics.WORDS_VIEW_PACK(item.getTitle())
        presenter.presentWordsList(WordsCollectionKind.PACKS, item.getId(), item.getTitle(), item.getCover(), item.getEmoji(), getDifficultyForAnalytics(), unspeakableWordsCount)
        } else {
        presenter.presentPaywall(Source.WORDS)
    }
    fun requestWordsUserPack(item: WordsPack): Unit {
        if (item.getWordsCollectionKind() == WordsCollectionKind.FAVORITES) {
        presenter.presentWordsList(WordsCollectionKind.FAVORITES, 0, "", "", "", getDifficultyForAnalytics(), unspeakableWordsCount)
        } else if (item.getWordsCollectionKind() == WordsCollectionKind.USER_PACKS) {
        presenter.presentWordsList(WordsCollectionKind.USER_PACKS, item.getId(), item.getTitle(), item.getCover(), item.getEmoji(), getDifficultyForAnalytics(), unspeakableWordsCount)
    }
    fun requestLearnedWordsList(): Unit {
        mixpanelAnalytics.WORDS_VIEW_LEARNED()
        presenter.presentWordsList(WordsCollectionKind.COMPLETED, 0, "", "", "", getDifficultyForAnalytics(), unspeakableWordsCount)
    }
    fun requestInProgressWordsList(): Unit {
        mixpanelAnalytics.WORDS_VIEW_IN_PROGRESS_LIST()
        presenter.presentWordsList(WordsCollectionKind.IN_PROGRESS, 0, "", "", "", getDifficultyForAnalytics(), unspeakableWordsCount)
    }
    fun requestWordsToLearn(): Unit {
        if (practiceAvailable) {
        if (isVocabularyTestCompleted) {
        presenter.presentWordsToLearn(false)
        return
        } else {
        requestVocabularyTest(true)
        return
        presenter.presentPaywall(Source.WORDS)
    }
    fun requestWordsToLearnAfterTest(): Unit {
        if (practiceAvailable) {
        presenter.presentWordsToLearn(false)
        } else {
        presenter.presentPaywall(Source.WORDS)
    }
    fun requestAlreadyLearnedWordsPractice(): Unit {
        presenter.presentWordsPractice(WordsCollectionKind.COMPLETED, emptyList(), getDifficultyForAnalytics(), unspeakableWordsCount)
    }
    fun requestSelectedWordsPractice(selectedWords: List<Integer>, launchedFromWidget: Boolean): Unit {
        if (launchedFromWidget && !practiceAvailable) {
        presenter.presentWordsAddedNotification()
        } else {
        presenter.presentWordsPractice(WordsCollectionKind.DEFAULT, selectedWords, getDifficultyForAnalytics(), unspeakableWordsCount)
    }
    fun getDifficultyForAnalytics(): String {
        Object obj
        String analyticsDifficulty
        val it: Iterator<T> = wordsOffsets.iterator()
        while (true) {
        if (!it.hasNext()) {
        obj = null
        break
        obj = it.next()
        if (((WordsOffset) obj).getIsCurrent()) {
        break
        val wordsOffset: WordsOffset = (WordsOffset) obj
        return (wordsOffset == null || (analyticsDifficulty = wordsOffset.getAnalyticsDifficulty()) == null) ? "" : analyticsDifficulty
    }
    fun requestFeedback(words: List<Integer>): Unit {
        feedbackRequested = true
        feedbackWords = words
    }
    fun sendFiveStarRateResult(result: Int): Unit {
        launch(this, Dispatchers.getIO(), null, WordsInteractor$sendFiveStarRateResult$1(this, result, null), 2, null)
        trackPracticeRateEvent(Integer.valueOf(result))
    }
    fun sendFiveStarRateSkip(): Unit {
        trackPracticeRateEvent(null)
    }
    fun trackPracticeRateEvent(rate: Integer): Unit {
        launch(this, Dispatchers.getIO(), null, WordsInteractor$trackPracticeRateEvent$1(this, rate, null), 2, null)
    }
    fun requestVocabularyTest(startPracticeAfter: Boolean): Unit {
        localStorage.setIsVocabularyTestStarted(user.getId(), true)
        presenter.presentLanguageTest(startPracticeAfter)
    }
    fun closeVocabularyTestInvitation(): Unit {
        presenter.presentVocabularyTestInvitation(false)
    }
    fun trackDailyWordsWidgetModalResult(result: Boolean): Unit {
        if (result) {
        mixpanelAnalytics.WIDGET_ADD(Source.WORDS)
        } else {
        mixpanelAnalytics.WIDGET_SKIP(Source.WORDS)
    }
    fun requestWordsCollectionList(): Unit {
        presenter.presentWordsCollectionList()
    }
    fun requestWordsCollectionAdd(): Unit {
        presenter.presentWordsCollectionAdd()
    }
    fun requestPaywallFromBadge(): Unit {
        presenter.presentPaywall(Source.PAYWALL_BADGE)
    }
    fun requestGiftPurchaseScreen(): Unit {
        presenter.presentGiftPurchaseScreen()
    }
}
