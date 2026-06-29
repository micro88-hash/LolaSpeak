package com.lolaspeak.lolaspeak.modules.wordscollectionlist.interactor

import com.lolaspeak.lolaspeak.modules.words.model.WordsCollectionKind
import com.lolaspeak.lolaspeak.modules.wordscollectionlist.model.WordsCollectionListItem
import com.lolaspeak.lolaspeak.modules.wordscollectionlist.networking.WordsCollectionListNetworkingInput
import com.lolaspeak.lolaspeak.modules.wordscollectionlist.presenter.WordsCollectionListPresenterInput
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.MixpanelAnalyticsInput
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.model.Source
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.model.WordsCollectionsSourceKind
import com.lolaspeak.lolaspeak.services.localstorage.LocalStorageInput
import com.lolaspeak.lolaspeak.services.user.User
import com.lolaspeak.lolaspeak.services.user.UserInput
import io.sentry.SentryBaseEvent
import java.util.concurrent.CancellationException
import kotlin.NoWhenBranchMatchedException
import kotlin.coroutines.CoroutineContext
import kotlinx.coroutines.BuildersKt
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.CoroutineScopeKt
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.Job
class WordsCollectionListInteractor : WordsCollectionListInteractorInput, CoroutineScope {
    private var xi: ,
    private var initializationJob: Job
    private val localStorage: LocalStorageInput
    private val mixpanelAnalytics: MixpanelAnalyticsInput
    private val networking: WordsCollectionListNetworkingInput
    private val presenter: WordsCollectionListPresenterInput
    private val source: Source
    private val user: UserInput
    private var mv: 3,
    private var iArr: Array<Int>
    fun getCoroutineContext(): CoroutineContext {
        return $$delegate_0.getCoroutineContext()
    }
    fun WordsCollectionListInteractor(presenter: WordsCollectionListPresenterInput, networking: WordsCollectionListNetworkingInput, mixpanelAnalytics: MixpanelAnalyticsInput, localStorage: LocalStorageInput, source: Source): public {
        $$delegate_0 = CoroutineScopeKt.MainScope()
        presenter = presenter
        networking = networking
        mixpanelAnalytics = mixpanelAnalytics
        localStorage = localStorage
        source = source
        user = User()
    }
    fun initialize(): Unit {
        Job launch$default
        val job: Job = initializationJob
        if (job != null) {
        Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null)
        launch$default = launch(this, Dispatchers.getIO(), null, WordsCollectionListInteractor$initialize$1(this, null), 2, null)
        initializationJob = launch$default
    }
    fun close(): Unit {
        presenter.close()
    }
    fun onCreate(): Unit {
        WordsCollectionsSourceKind wordsCollectionsSourceKind
        val mixpanelAnalyticsInput: MixpanelAnalyticsInput = mixpanelAnalytics
        if (source == Source.WORDS) {
        wordsCollectionsSourceKind = WordsCollectionsSourceKind.WORDS_COLLECTIONS_SECTION
        } else {
        wordsCollectionsSourceKind = WordsCollectionsSourceKind.FAVORITES
        mixpanelAnalyticsInput.WORDS_COLLECTIONS_VIEW_COLLECTION_LIST(wordsCollectionsSourceKind, true)
    }
    fun onResume(): Unit {
        initialize()
    }
    fun requestWordsCollectionItem(item: WordsCollectionListItem): Unit {
        val i: Int = WhenMappings.$EnumSwitchMapping$0[item.getType().ordinal()]
        if (i == 1) {
        presenter.presentWordsCollectionAdd()
        return
        if (i == 2) {
        if (source == Source.WORDS) {
        presenter.presentWordsList(WordsCollectionKind.FAVORITES, 0, "", "", "", "", 0)
        return
        } else {
        presenter.presentActivityResult(WordsCollectionKind.FAVORITES, 0)
        close()
        return
        if (i != 3) {
        throw NoWhenBranchMatchedException()
        if (source == Source.WORDS) {
        presenter.presentWordsList(WordsCollectionKind.USER_PACKS, item.getId(), item.getTitle(), "", item.getEmoji(), "", 0)
        } else {
        presenter.presentActivityResult(WordsCollectionKind.USER_PACKS, item.getId())
        close()
    }
}
