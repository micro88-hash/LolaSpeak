package com.lolaspeak.lolaspeak.modules.languagetest.interactor

import androidx.media3.common.PlaybackException
import com.google.android.gms.common.ConnectionResult
import com.lolaspeak.lolaspeak.modules.firstlaunch.model.FirstLaunchListItem
import com.lolaspeak.lolaspeak.modules.languagetest.model.LanguageTestState
import com.lolaspeak.lolaspeak.modules.languagetest.model.VocabularyTestPage
import com.lolaspeak.lolaspeak.modules.languagetest.model.VocabularyTestWordsLevel
import com.lolaspeak.lolaspeak.modules.languagetest.networking.LanguageTestNetworkingInput
import com.lolaspeak.lolaspeak.modules.languagetest.presenter.LanguageTestPresenterInput
import com.lolaspeak.lolaspeak.modules.wordstolearn.networking.WordsToLearnNetworkingInput
import com.lolaspeak.lolaspeak.networking.model.words.wordstolearn.VocabularyTestAnswer
import com.lolaspeak.lolaspeak.networking.model.words.wordstolearn.VocabularyTestWord
import com.lolaspeak.lolaspeak.services.analytics.internal_v2.model.NewOldTestVariant
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.MixpanelAnalyticsInput
import com.lolaspeak.lolaspeak.services.localstorage.LocalStorageInput
import java.util.ArrayList
import java.util.Collection
import java.util.Iterator
import java.util.LinkedHashMap
import java.util.List
import java.util.Map
import kotlin.NoWhenBranchMatchedException
import kotlin.Pair
import kotlin.TuplesKt
import kotlin.Unit
import kotlin.collections.CollectionsKt
import kotlin.coroutines.Continuation
import kotlin.coroutines.CoroutineContext
import kotlinx.coroutines.BuildersKt
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.CoroutineScopeKt
import kotlinx.coroutines.Dispatchers
class LanguageTestInteractor : LanguageTestInteractorInput, CoroutineScope {
    private var k: ,
    private var advancedVocabularyAnswers: List<VocabularyTestAnswer>
    private var beginnerVocabularyAnswers: List<VocabularyTestAnswer>
    private var currentGrammarPageIndex: Int
    private var currentLexicalPageIndex: Int
    private var currentTestState: LanguageTestState
    private var currentVocabularyPageIndex: Int
    private var grammarAnswers: Boolean>
    private var intermediateVocabularyAnswers: List<VocabularyTestAnswer>
    private var lexicalAnswers: Boolean>
    private val localStorage: LocalStorageInput
    private val mixpanelAnalytics: MixpanelAnalyticsInput
    private val presenter: LanguageTestPresenterInput
    private val showExtendedTest: Boolean
    private val showPrepareScreen: Boolean
    private val startPracticeAfter: Boolean
    private var totalGrammarPageCount: Int
    private var totalLexicalPageCount: Int
    private var totalVocabularyPageCount: Int
    private val vocabularyTestNetworking: LanguageTestNetworkingInput
    private val wordsToLearnNetworking: WordsToLearnNetworkingInput
    fun createVocabularyTestPage(level: VocabularyTestWordsLevel, words: List<VocabularyTestWord>): VocabularyTestPage {
        val list: List<VocabularyTestWord> = words
        val arrayList: ArrayList = ArrayList(collectionSizeOrDefault(list, 10))
        for (VocabularyTestWord vocabularyTestWord : list) {
        arrayList.add(FirstLaunchListItem(vocabularyTestWord.getId(), vocabularyTestWord.getTitle(), vocabularyTestWord.getTitle(), 0, false, "", 0, false, true, false))
        return VocabularyTestPage(level, arrayList)
    }
    fun requestToClose(): Unit {
        switch (WhenMappings.$EnumSwitchMapping$0[currentTestState.ordinal()]) {
        case 1:
        mixpanelAnalytics.VOCABULARY_TEST_SKIP()
        presenter.presentVocabularyTestResultHidden()
        continueAfterVocabularyTestResult()
        return
        case 2:
        continueAfterVocabularyTestResult()
        return
        case 3:
        mixpanelAnalytics.GRAMMAR_TEST_PRESS_CLOSE()
        skipGrammarTest()
        return
        case 4:
        mixpanelAnalytics.GRAMMAR_TEST_PRESS_CLOSE()
        skipGrammarTest()
        return
        case 5:
        mixpanelAnalytics.GRAMMAR_TEST_PRESS_CLOSE()
        showLexicalTestInvitation()
        return
        case 6:
        mixpanelAnalytics.LEXICAL_TEST_PRESS_CLOSE()
        skipLexicalTest()
        return
        case 7:
        mixpanelAnalytics.LEXICAL_TEST_PRESS_CLOSE()
        skipLexicalTest()
        return
        case 8:
        mixpanelAnalytics.LEXICAL_TEST_PRESS_CLOSE()
        close(true)
        return
        default:
        throw NoWhenBranchMatchedException()
    }
    fun close(ignorePracticeAfter: Boolean): Unit {
        presenter.presentStartPracticeAfterResult(startPracticeAfter && !ignorePracticeAfter)
        presenter.close()
    }
    fun onSelectionChanged(level: VocabularyTestWordsLevel, items: List<FirstLaunchListItem>): Unit {
        val list: List<FirstLaunchListItem> = items
        val arrayList: ArrayList = ArrayList(collectionSizeOrDefault(list, 10))
        for (FirstLaunchListItem firstLaunchListItem : list) {
        arrayList.add(VocabularyTestAnswer(firstLaunchListItem.getId(), firstLaunchListItem.getSelected()))
        val arrayList2: ArrayList = arrayList
        val i: Int = WhenMappings.$EnumSwitchMapping$1[level.ordinal()]
        if (i == 1) {
        beginnerVocabularyAnswers = arrayList2
        } else if (i == 2) {
        intermediateVocabularyAnswers = arrayList2
        } else {
        if (i != 3) {
        throw NoWhenBranchMatchedException()
        advancedVocabularyAnswers = arrayList2
    }
    fun requestNextPage(): Unit {
        switch (WhenMappings.$EnumSwitchMapping$0[currentTestState.ordinal()]) {
        case 1:
        val i: Int = currentVocabularyPageIndex
        if (i < totalVocabularyPageCount - 1) {
        val i2: Int = i + 1
        currentVocabularyPageIndex = i2
        presenter.presentVocabularyPage(i2)
        return
        showVocabularyTestResult()
        return
        case 2:
        mixpanelAnalytics.VOCABULARY_TEST_COMPLETE()
        continueAfterVocabularyTestResult()
        return
        case 3:
        startGrammarTest()
        return
        case 4:
        val i3: Int = currentGrammarPageIndex
        if (i3 < totalGrammarPageCount - 1) {
        val i4: Int = i3 + 1
        currentGrammarPageIndex = i4
        presenter.presentGrammarPage(i4)
        return
        showGrammarTestResult()
        return
        case 5:
        showLexicalTestInvitation()
        return
        case 6:
        startLexicalTest()
        return
        case 7:
        val i5: Int = currentLexicalPageIndex
        if (i5 < totalLexicalPageCount - 1) {
        val i6: Int = i5 + 1
        currentLexicalPageIndex = i6
        presenter.presentLexicalPage(i6)
        return
        presenter.presentStopLexicalTestTimer()
        return
        case 8:
        close(false)
        return
        default:
        throw NoWhenBranchMatchedException()
    }
    fun requestSkipPage(): Unit {
        val i: Int = WhenMappings.$EnumSwitchMapping$0[currentTestState.ordinal()]
        if (i == 3) {
        mixpanelAnalytics.GRAMMAR_TEST_SKIP()
        skipGrammarTest()
        } else if (i == 6) {
        mixpanelAnalytics.LEXICAL_TEST_SKIP()
        skipLexicalTest()
        } else {
        requestNextPage()
    }
    fun showVocabularyTestResult(): Unit {
        currentTestState = LanguageTestState.VOCABULARY_RESULT
        presenter.presentTestCompletedActivityResult()
        launch(this, Dispatchers.getIO(), null, LanguageTestInteractor$showVocabularyTestResult$1(this, null), 2, null)
    }
    fun continueAfterVocabularyTestResult(): Unit {
        if (showExtendedTest) {
        showGrammarTestInvitation()
        launch(this, Dispatchers.getIO(), null, LanguageTestInteractor$continueAfterVocabularyTestResult$1(this, null), 2, null)
        } else if (!showPrepareScreen) {
        launch(this, Dispatchers.getIO(), null, LanguageTestInteractor$continueAfterVocabularyTestResult$3(this, null), 2, null)
        close(false)
        val unit: Unit = Unit
        } else {
        presenter.presentPrepareScreen()
        launch(this, Dispatchers.getIO(), null, LanguageTestInteractor$continueAfterVocabularyTestResult$2(this, null), 2, null)
    }
    override suspend fun getWordsToLearn(): Any {
        val wordsToLearn: Any = wordsToLearnNetworking.getWordsToLearn(false, NewOldTestVariant.OLD, continuation)
        val wordsToLearn: return == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? wordsToLearn : Unit
    }
    fun showGrammarTestInvitation(): Unit {
        currentTestState = LanguageTestState.GRAMMAR_INVITATION
        presenter.presentGrammarTestInvitation()
    }
    fun startGrammarTest(): Unit {
        currentTestState = LanguageTestState.GRAMMAR_TEST
        mixpanelAnalytics.GRAMMAR_TEST_START()
        presenter.presentGrammarTest()
    }
    fun skipGrammarTest(): Unit {
        if (currentTestState == LanguageTestState.GRAMMAR_INVITATION) {
        presenter.presentGrammarTestHidden()
        presenter.presentGrammarTestResultHidden()
        showLexicalTestInvitation()
    }
    fun showGrammarTestResult(): Unit {
        currentTestState = LanguageTestState.GRAMMAR_RESULT
        Pair<String, String> calculateGrammarLevel = calculateGrammarLevel()
        mixpanelAnalytics.GRAMMAR_TEST_VIEW_RESULT(calculateGrammarLevel.getFirst())
        presenter.presentGrammarTestResult(calculateGrammarLevel.getFirst(), calculateGrammarLevel.getSecond())
    }
    fun calculateGrammarLevel(): String> {
        Map<Integer, Boolean> map = grammarAnswers
        val i: Int = 0
        if (!map.isEmpty()) {
        Iterator<Map.Entry<Integer, Boolean>> it = map.entrySet().iterator()
        while (it.hasNext()) {
        if (it.next().getValue().booleanValue()) {
        i++
        val str: String = "A1"
        val str2: String = "A2"
        if (i < 0 || i > 4) {
        if (i == 5 || i == 6) {
        str = "A2"
        str2 = "B1"
        } else if (i == 7) {
        str = "B1"
        str2 = "B2"
        } else if (i >= 8 && i <= 10) {
        str2 = "C1"
        str = "B2"
        } else if (i >= 11) {
        str2 = "C1+"
        str = "C1"
        return Pair<>(str, str2)
    }
    fun showLexicalTestInvitation(): Unit {
        currentTestState = LanguageTestState.LEXICAL_INVITATION
        presenter.presentLexicalTestInvitation()
    }
    fun startLexicalTest(): Unit {
        currentTestState = LanguageTestState.LEXICAL_TEST
        mixpanelAnalytics.LEXICAL_TEST_START()
        presenter.presentLexicalTest()
    }
    fun skipLexicalTest(): Unit {
        close(false)
    }
    fun requestLexicalTestResult(seconds: Int): Unit {
        String str
        currentTestState = LanguageTestState.LEXICAL_RESULT
        Map<Integer, Boolean> map = lexicalAnswers
        val i: Int = 0
        if (!map.isEmpty()) {
        Iterator<Map.Entry<Integer, Boolean>> it = map.entrySet().iterator()
        while (it.hasNext()) {
        if (it.next().getValue().booleanValue()) {
        i++
        val size: Float = i / lexicalAnswers.size()
        val d: Double = seconds / (size + 0.01d)
        if (d < 40.0d) {
        str = "97"
        } else if (d < 60.0d) {
        str = "89"
        } else if (d < 70.0d) {
        str = "79"
        } else if (d <= 120.0d) {
        str = "69"
        } else {
        str = ""
        val i2: Int = (int) (size * 100)
        mixpanelAnalytics.LEXICAL_TEST_VIEW_RESULT(seconds, i2)
        presenter.presentLexicalTestResult(i2, str, seconds)
    }
    fun onGrammarResultReceived(itemId: Int, result: Boolean): Unit {
        grammarAnswers.put(Integer.valueOf(itemId), Boolean.valueOf(result))
    }
    fun onLexicalResultReceived(itemId: Int, result: Boolean): Unit {
        lexicalAnswers.put(Integer.valueOf(itemId), Boolean.valueOf(result))
    }
}
