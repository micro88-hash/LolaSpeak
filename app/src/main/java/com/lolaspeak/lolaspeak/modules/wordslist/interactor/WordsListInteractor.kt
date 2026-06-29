package com.lolaspeak.lolaspeak.modules.wordslist.interactor

import com.lolaspeak.lolaspeak.modules.languages.helpers.UserLanguageHelper
import com.lolaspeak.lolaspeak.modules.paywall.model.PaywallType
import com.lolaspeak.lolaspeak.modules.sortkindselector.model.SortKind
import com.lolaspeak.lolaspeak.modules.sortkindselector.model.SortKindItem
import com.lolaspeak.lolaspeak.modules.words.model.WordsCollectionKind
import com.lolaspeak.lolaspeak.modules.wordslist.model.WordListItem
import com.lolaspeak.lolaspeak.modules.wordslist.networking.WordsListNetworkingInput
import com.lolaspeak.lolaspeak.modules.wordslist.presenter.WordsListPresenterInput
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
import java.util.Collection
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
class WordsListInteractor : WordsListInteractorInput, CoroutineScope {
    private var k: ,
    private val activitySource: Source
    private var canShowWidgetPicker: Boolean
    private val difficulty: String
    private var feedbackPackId: Integer
    private var feedbackRequested: Boolean
    private var feedbackWords: List<Integer>
    private var fetchItemsJob: Job
    private val leaderboardMyXpService: LeaderboardMyXpServiceInput
    private val localStorage: LocalStorageInput
    private val mixpanelAnalytics: MixpanelAnalyticsInput
    private val networking: WordsListNetworkingInput
    private var packEmoji: String
    private val packIcon: String
    private val packId: Int
    private var packTitle: String
    private val paywallService: PaywallServiceInput
    private var practiceAvailable: Boolean
    private val presenter: WordsListPresenterInput
    private var secondsNextPractice: Long
    private val translationsEnabled: Boolean
    private val user: UserInput
    private val wordsCollectionKind: WordsCollectionKind
    private val wordsCount: Int
    private var wordsItems: List<WordListItem>
    fun getCoroutineContext(): CoroutineContext {
        return $$delegate_0.getCoroutineContext()
    }
    fun WordsListInteractor(presenter: WordsListPresenterInput, networking: WordsListNetworkingInput, paywallService: PaywallServiceInput, leaderboardMyXpService: LeaderboardMyXpServiceInput, localStorage: LocalStorageInput, mixpanelAnalytics: MixpanelAnalyticsInput, activitySource: Source, wordsCollectionKind: WordsCollectionKind, i: Int, packTitle: String, packIcon: String, packEmoji: String, difficulty: String, i2: Int): public {
        $$delegate_0 = CoroutineScopeKt.MainScope()
        presenter = presenter
        networking = networking
        paywallService = paywallService
        leaderboardMyXpService = leaderboardMyXpService
        localStorage = localStorage
        mixpanelAnalytics = mixpanelAnalytics
        activitySource = activitySource
        wordsCollectionKind = wordsCollectionKind
        packId = i
        packTitle = packTitle
        packIcon = packIcon
        packEmoji = packEmoji
        difficulty = difficulty
        wordsCount = i2
        user = User()
        translationsEnabled = !Intrinsics.areEqual(localStorage.getCurrentLanguage(), UserLanguageHelper.ENG_LANG_CODE)
        wordsItems = emptyList()
    }
    fun getHasWordsAvailableForPractice(): Boolean {
        val list: List<WordListItem> = wordsItems
        if ((list instanceof Collection) && list.isEmpty()) {
        return false
        val it: Iterator<T> = list.iterator()
        while (it.hasNext()) {
        if (((WordListItem) it.next()).isAvailableForPractice()) {
        return true
        return false
    }
    fun initialize(): Unit {
        fetchItems()
        checkXpChange()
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
        launch(this, Dispatchers.getIO(), null, WordsListInteractor$checkXpChange$1(this, null), 2, null)
    }
    fun setCanShowWidgetPicker(canShowWidgetPicker: Boolean): Unit {
        canShowWidgetPicker = canShowWidgetPicker
    }
    fun showFeedback(): Unit {
        if (localStorage.getFirstWordsFeedbackShown(user.getId())) {
        presenter.presentFiveStarRateModal()
        } else {
        localStorage.setFirstWordsFeedbackShown(user.getId(), true)
        presenter.presentFirstWordsFeedbackModal(packId)
    }
    fun trackDailyWordsWidgetModalResult(result: Boolean): Unit {
        if (result) {
        mixpanelAnalytics.WIDGET_ADD(Source.WORDS)
        } else {
        mixpanelAnalytics.WIDGET_SKIP(Source.WORDS)
    }
    fun requestDeleteItem(position: Int): Unit {
        launch(this, Dispatchers.getIO(), null, WordsListInteractor$requestDeleteItem$1(this, position, null), 2, null)
    }
    fun wordItemClicked(item: WordListItem): Unit {
        if (item.isAvailableForPractice()) {
        return
        presenter.presentWordInReviewHint()
    }
    fun requestWordsUserPackMenuModal(): Unit {
        presenter.presentWordsUserPackMenuModal()
    }
    fun requestDeleteCollectionAlert(): Unit {
        presenter.presentDeleteCollectionAlert(packTitle)
    }
    fun requestDeleteCollection(): Unit {
        launch(this, Dispatchers.getIO(), null, WordsListInteractor$requestDeleteCollection$1(this, null), 2, null)
    }
    fun requestRenameCollection(): Unit {
        if (packId == 0 || packTitle.length() <= 0 || packEmoji.length() <= 0) {
        return
        presenter.presentRenameCollection(packId, packTitle, packEmoji)
    }
    fun requestCollectionDataUpdate(newTitle: String, newEmoji: String): Unit {
        packTitle = newTitle
        packEmoji = newEmoji
        presenter.presentWordItems(wordsCollectionKind, newTitle, packIcon, newEmoji, wordsItems, practiceAvailable, secondsNextPractice, getHasWordsAvailableForPractice())
    }
    fun wordsTimerFinished(): Unit {
        practiceAvailable = true
        secondsNextPractice = 0L
        presenter.presentWordItems(wordsCollectionKind, packTitle, packIcon, packEmoji, wordsItems, true, 0L, getHasWordsAvailableForPractice())
    }
    fun fetchItems(): Unit {
        Job launch$default
        val job: Job = fetchItemsJob
        if (job != null) {
        Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null)
        launch$default = launch(this, Dispatchers.getIO(), null, WordsListInteractor$fetchItems$1(this, null), 2, null)
        fetchItemsJob = launch$default
    }
    fun close(): Unit {
        presenter.close()
    }
    fun requestPlay(position: Int): Unit {
        WordListItem wordListItem
        val list: List = toList(wordsItems)
        val arrayList: ArrayList = ArrayList(collectionSizeOrDefault(list, 10))
        val it: Iterator = list.iterator()
        while (it.hasNext()) {
        arrayList.add(WordListItem.copy$default((WordListItem) it.next(), 0, null, 0, 0, false, null, null, null, false, false, null, false, false, 8191, null))
        val arrayList2: ArrayList = arrayList
        wordsItems = arrayList2
        val it2: Iterator = arrayList2.iterator()
        val i: Int = 0
        while (true) {
        if (!it2.hasNext()) {
        i = -1
        break
        } else if (((WordListItem) it2.next()).isPlaying()) {
        break
        } else {
        i++
        if (i != -1 && (wordListItem = (WordListItem) getOrNull(wordsItems, i)) != null) {
        wordListItem.setPlaying(false)
        val wordListItem2: WordListItem = (WordListItem) getOrNull(wordsItems, position)
        if (wordListItem2 != null && wordListItem2.getVoiceOver().length() > 0) {
        wordListItem2.setPlaying(true)
        presenter.presentPlay(wordListItem2.getVoiceOver())
        if (i == -1 && wordListItem2 == null) {
        return
        presenter.presentItemUpdate(wordsItems)
    }
    fun requestStop(): Unit {
        requestAudioFinished()
        presenter.presentStop()
    }
    fun requestAudioFinished(): Unit {
        val list: List = toList(wordsItems)
        val arrayList: ArrayList = ArrayList(collectionSizeOrDefault(list, 10))
        val it: Iterator = list.iterator()
        while (it.hasNext()) {
        arrayList.add(WordListItem.copy$default((WordListItem) it.next(), 0, null, 0, 0, false, null, null, null, false, false, null, false, false, 8191, null))
        val arrayList2: ArrayList = arrayList
        wordsItems = arrayList2
        val it2: Iterator = arrayList2.iterator()
        val i: Int = 0
        while (true) {
        if (!it2.hasNext()) {
        i = -1
        break
        } else if (((WordListItem) it2.next()).isPlaying()) {
        break
        } else {
        i++
        if (i != -1) {
        val wordListItem: WordListItem = (WordListItem) getOrNull(wordsItems, i)
        if (wordListItem != null) {
        wordListItem.setPlaying(false)
        presenter.presentItemUpdate(wordsItems)
    }
    fun requestSortModal(): Unit {
        val currentWordsSortKind: SortKind = localStorage.getCurrentWordsSortKind()
        Intrinsics.checkNotNullExpressionValue(currentWordsSortKind, "getCurrentWordsSortKind(...)")
        val sortKindItemArr: Array<SortKindItem> = SortKindItem[4]
        sortKindItemArr[0] = SortKindItem(SortKind.WORD_AZ, currentWordsSortKind == SortKind.WORD_AZ)
        sortKindItemArr[1] = SortKindItem(SortKind.WORD_ZA, currentWordsSortKind == SortKind.WORD_ZA)
        sortKindItemArr[2] = SortKindItem(SortKind.CREATED_DESC, currentWordsSortKind == SortKind.CREATED_DESC)
        sortKindItemArr[3] = SortKindItem(SortKind.CREATED_ASC, currentWordsSortKind == SortKind.CREATED_ASC)
        presenter.presentSortModal(listOf((Object[]) sortKindItemArr))
    }
    fun requestSort(sortKind: SortKind): Unit {
        localStorage.setCurrentWordsSortKind(sortKind)
        fetchItems()
    }
    fun requestWordsPractice(): Unit {
        if (practiceAvailable) {
        val emptyList: ArrayList = emptyList()
        if (wordsCollectionKind == WordsCollectionKind.USER_PACKS) {
        val list: List<WordListItem> = wordsItems
        val arrayList: ArrayList = ArrayList()
        for (Object obj : list) {
        if (((WordListItem) obj).isAvailableForPractice()) {
        arrayList.add(obj)
        val arrayList2: ArrayList = arrayList
        val arrayList3: ArrayList = ArrayList(collectionSizeOrDefault(arrayList2, 10))
        val it: Iterator = arrayList2.iterator()
        while (it.hasNext()) {
        arrayList3.add(Integer.valueOf(((WordListItem) it.next()).getId()))
        emptyList = arrayList3
        if (emptyList.isEmpty()) {
        return
        presenter.presentWordsPractice(wordsCollectionKind, emptyList, packId, difficulty, wordsCount)
        return
        showPaywall()
    }
    fun showPaywall(): Unit {
        val currentPaywallInfo: PaywallInfo = paywallService.getCurrentPaywallInfo()
        val paywallType: PaywallType = currentPaywallInfo != null ? currentPaywallInfo.getPaywallType() : null
        if (paywallType == null || paywallType == PaywallType.NONE) {
        return
        if (paywallType == PaywallType.WINBACK_OFFER) {
        presenter.presentWinbackOffer()
        } else {
        presenter.presentPaywall()
    }
    fun requestFeedback(packId: Integer, words: List<Integer>): Unit {
        feedbackRequested = true
        feedbackPackId = packId
        feedbackWords = words
    }
    fun sendFiveStarRateResult(result: Int): Unit {
        launch(this, Dispatchers.getIO(), null, WordsListInteractor$sendFiveStarRateResult$1(this, result, null), 2, null)
    }
}
