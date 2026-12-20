package com.lolaspeak.lolaspeak.modules.languagetest.interactor

import com.google.gson.Gson
import com.lolaspeak.lolaspeak.database.entity.languagetest.LanguageTestResultRow
import com.lolaspeak.lolaspeak.modules.firstlaunch.model.FirstLaunchListItem
import com.lolaspeak.lolaspeak.modules.languagetest.model.LanguageTestState
import com.lolaspeak.lolaspeak.modules.languagetest.model.VocabularyTestPage
import com.lolaspeak.lolaspeak.modules.languagetest.model.VocabularyTestWordsLevel
import com.lolaspeak.lolaspeak.modules.languagetest.networking.LanguageTestNetworkingInput
import com.lolaspeak.lolaspeak.modules.languagetest.presenter.LanguageTestPresenterInput
import com.lolaspeak.lolaspeak.modules.wordstolearn.networking.WordsToLearnNetworkingInput
import com.lolaspeak.lolaspeak.networking.model.words.wordstolearn.VocabularyTestAnswer
import com.lolaspeak.lolaspeak.networking.model.words.wordstolearn.VocabularyTestResult
import com.lolaspeak.lolaspeak.networking.model.words.wordstolearn.VocabularyTestWord
import com.lolaspeak.lolaspeak.services.analytics.internal_v2.model.NewOldTestVariant
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.MixpanelAnalyticsInput
import com.lolaspeak.lolaspeak.services.localstorage.LocalStorageInput
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.MainScope
import kotlinx.coroutines.launch
import kotlinx.coroutines.sync.Mutex
import kotlinx.coroutines.sync.withLock
import kotlinx.coroutines.withContext

class LanguageTestInteractor(
    private val presenter: LanguageTestPresenterInput,
    private val vocabularyTestNetworking: LanguageTestNetworkingInput,
    private val wordsToLearnNetworking: WordsToLearnNetworkingInput,
    private val localStorage: LocalStorageInput,
    private val mixpanelAnalytics: MixpanelAnalyticsInput,
    private val startPracticeAfter: Boolean,
    private val showExtendedTest: Boolean,
    private val showPrepareScreen: Boolean,
) : LanguageTestInteractorInput, CoroutineScope by MainScope() {

    private var currentTestState: LanguageTestState = LanguageTestState.VOCABULARY_TEST
    private var currentVocabularyPageIndex = 0
    private var totalVocabularyPageCount = 0
    private var currentGrammarPageIndex = 0
    private var totalGrammarPageCount = 0
    private var currentLexicalPageIndex = 0
    private var totalLexicalPageCount = 0
    private var beginnerVocabularyAnswers: List<VocabularyTestAnswer> = emptyList()
    private var intermediateVocabularyAnswers: List<VocabularyTestAnswer> = emptyList()
    private var advancedVocabularyAnswers: List<VocabularyTestAnswer> = emptyList()
    private var grammarAnswers: MutableMap<Int, Boolean> = linkedMapOf()
    private var lexicalAnswers: MutableMap<Int, Boolean> = linkedMapOf()

    // Result of this run, kept in the local DB (table language_test_result) and updated part by part.
    private val testStartedAt = System.currentTimeMillis()
    private val gson = Gson()
    private var resultRow: LanguageTestResultRow? = null
    private var savedResultId = 0L
    private val saveMutex = Mutex()

    override fun initialize() {
        launch(Dispatchers.IO) {
            mixpanelAnalytics.VOCABULARY_TEST_START()
            val vocabularyTestData = vocabularyTestNetworking.getVocabularyTestData()
            if (vocabularyTestData != null) {
                val vocabularyTestPages = ArrayList<VocabularyTestPage>()
                if (vocabularyTestData.beginner.isNotEmpty()) {
                    vocabularyTestPages.add(
                        createVocabularyTestPage(
                            VocabularyTestWordsLevel.A1_A2,
                            vocabularyTestData.beginner,
                        ),
                    )
                }
                if (vocabularyTestData.intermediate.isNotEmpty()) {
                    vocabularyTestPages.add(
                        createVocabularyTestPage(
                            VocabularyTestWordsLevel.B1_B2,
                            vocabularyTestData.intermediate,
                        ),
                    )
                }
                if (vocabularyTestData.advanced.isNotEmpty()) {
                    vocabularyTestPages.add(
                        createVocabularyTestPage(
                            VocabularyTestWordsLevel.C1_C2,
                            vocabularyTestData.advanced,
                        ),
                    )
                }
                for (page in vocabularyTestPages) {
                    onSelectionChanged(page.level, page.items)
                }
                totalVocabularyPageCount = vocabularyTestPages.size
                withContext(Dispatchers.Main) {
                    presenter.presentVocabularyPages(vocabularyTestPages)
                    presenter.presentLoaderState(false)
                }
                if (showExtendedTest) {
                    val grammarTestData = vocabularyTestNetworking.getGrammarTestData()
                    if (grammarTestData != null) {
                        totalGrammarPageCount = grammarTestData.grammarTest.size
                        withContext(Dispatchers.Main) {
                            presenter.presentGrammarPages(grammarTestData.grammarTest)
                        }
                    }
                    val lexicalTestData = vocabularyTestNetworking.getLexicalTestData()
                    if (lexicalTestData != null) {
                        totalLexicalPageCount = lexicalTestData.data.size
                        withContext(Dispatchers.Main) {
                            presenter.presentLexicalPages(lexicalTestData.data)
                        }
                    }
                }
            } else {
                close(true)
            }
        }
    }

    private fun createVocabularyTestPage(
        level: VocabularyTestWordsLevel,
        words: List<VocabularyTestWord>,
    ): VocabularyTestPage {
        val items = words.map { word ->
            FirstLaunchListItem(
                id = word.id,
                value = word.title,
                label = word.title,
                labelResource = 0,
                selected = false,
                iconUrl = "",
                iconResource = 0,
                centerText = false,
                showCheckBox = true,
                showIcon = false,
            )
        }
        return VocabularyTestPage(level, items)
    }

    override fun requestToClose() {
        when (currentTestState) {
            LanguageTestState.VOCABULARY_TEST -> {
                mixpanelAnalytics.VOCABULARY_TEST_SKIP()
                presenter.presentVocabularyTestResultHidden()
                continueAfterVocabularyTestResult()
            }
            LanguageTestState.VOCABULARY_RESULT -> {
                continueAfterVocabularyTestResult()
            }
            LanguageTestState.GRAMMAR_INVITATION -> {
                mixpanelAnalytics.GRAMMAR_TEST_PRESS_CLOSE()
                skipGrammarTest()
            }
            LanguageTestState.GRAMMAR_TEST -> {
                mixpanelAnalytics.GRAMMAR_TEST_PRESS_CLOSE()
                skipGrammarTest()
            }
            LanguageTestState.GRAMMAR_RESULT -> {
                mixpanelAnalytics.GRAMMAR_TEST_PRESS_CLOSE()
                showLexicalTestInvitation()
            }
            LanguageTestState.LEXICAL_INVITATION -> {
                mixpanelAnalytics.LEXICAL_TEST_PRESS_CLOSE()
                skipLexicalTest()
            }
            LanguageTestState.LEXICAL_TEST -> {
                mixpanelAnalytics.LEXICAL_TEST_PRESS_CLOSE()
                skipLexicalTest()
            }
            LanguageTestState.LEXICAL_RESULT -> {
                mixpanelAnalytics.LEXICAL_TEST_PRESS_CLOSE()
                close(true)
            }
        }
    }

    private fun close(ignorePracticeAfter: Boolean) {
        presenter.presentStartPracticeAfterResult(startPracticeAfter && !ignorePracticeAfter)
        presenter.close()
    }

    override fun onSelectionChanged(level: VocabularyTestWordsLevel, items: List<FirstLaunchListItem>) {
        val answers = items.map { item ->
            VocabularyTestAnswer(word = item.id, know = item.selected)
        }
        when (level) {
            VocabularyTestWordsLevel.A1_A2 -> beginnerVocabularyAnswers = answers
            VocabularyTestWordsLevel.B1_B2 -> intermediateVocabularyAnswers = answers
            VocabularyTestWordsLevel.C1_C2 -> advancedVocabularyAnswers = answers
        }
    }

    override fun requestNextPage() {
        when (currentTestState) {
            LanguageTestState.VOCABULARY_TEST -> {
                if (currentVocabularyPageIndex < totalVocabularyPageCount - 1) {
                    currentVocabularyPageIndex++
                    presenter.presentVocabularyPage(currentVocabularyPageIndex)
                } else {
                    showVocabularyTestResult()
                }
            }
            LanguageTestState.VOCABULARY_RESULT -> {
                mixpanelAnalytics.VOCABULARY_TEST_COMPLETE()
                continueAfterVocabularyTestResult()
            }
            LanguageTestState.GRAMMAR_INVITATION -> {
                startGrammarTest()
            }
            LanguageTestState.GRAMMAR_TEST -> {
                if (currentGrammarPageIndex < totalGrammarPageCount - 1) {
                    currentGrammarPageIndex++
                    presenter.presentGrammarPage(currentGrammarPageIndex)
                } else {
                    showGrammarTestResult()
                }
            }
            LanguageTestState.GRAMMAR_RESULT -> {
                showLexicalTestInvitation()
            }
            LanguageTestState.LEXICAL_INVITATION -> {
                startLexicalTest()
            }
            LanguageTestState.LEXICAL_TEST -> {
                if (currentLexicalPageIndex < totalLexicalPageCount - 1) {
                    currentLexicalPageIndex++
                    presenter.presentLexicalPage(currentLexicalPageIndex)
                } else {
                    presenter.presentStopLexicalTestTimer()
                }
            }
            LanguageTestState.LEXICAL_RESULT -> {
                close(false)
            }
        }
    }

    override fun requestSkipPage() {
        when (currentTestState) {
            LanguageTestState.GRAMMAR_INVITATION -> {
                mixpanelAnalytics.GRAMMAR_TEST_SKIP()
                skipGrammarTest()
            }
            LanguageTestState.LEXICAL_INVITATION -> {
                mixpanelAnalytics.LEXICAL_TEST_SKIP()
                skipLexicalTest()
            }
            else -> {
                requestNextPage()
            }
        }
    }

    private fun showVocabularyTestResult() {
        currentTestState = LanguageTestState.VOCABULARY_RESULT
        val allAnswers = beginnerVocabularyAnswers + intermediateVocabularyAnswers + advancedVocabularyAnswers
        val estimate = calculateVocabSize()
        saveResult { row ->
            row.copy(
                vocabKnownWords = allAnswers.count { it.know },
                vocabTotalWords = allAnswers.size,
                vocabEstimate = estimate?.first,
                vocabNextMilestone = estimate?.second,
                vocabAnswers = gson.toJson(allAnswers),
            )
        }
        presenter.presentTestCompletedActivityResult()
        launch(Dispatchers.IO) {
            vocabularyTestNetworking.saveVocabularyTestResult(
                VocabularyTestResult(
                    result = beginnerVocabularyAnswers +
                        intermediateVocabularyAnswers +
                        advancedVocabularyAnswers,
                ),
            )
            withContext(Dispatchers.Main) {
                val vocabSize = calculateVocabSize()
                if (vocabSize != null) {
                    mixpanelAnalytics.VOCABULARY_TEST_VIEW_RESULT()
                    presenter.presentVocabularyTestResult(vocabSize.first, vocabSize.second)
                } else {
                    presenter.presentVocabularyTestResultHidden()
                    continueAfterVocabularyTestResult()
                }
            }
        }
    }

    private fun calculateVocabSize(): Pair<Int, Int>? {
        val advancedKnown = advancedVocabularyAnswers.filter { it.know }.map { it.word }
        val intermediateKnown = intermediateVocabularyAnswers.filter { it.know }.map { it.word }
        val beginnerKnown = beginnerVocabularyAnswers.filter { it.know }.map { it.word }
        val allKnown = advancedKnown + intermediateKnown + beginnerKnown
        if (allKnown.size < 2) {
            return null
        }
        val sample = allKnown.take(6)
        val advancedCount = sample.count { advancedKnown.contains(it) }
        val intermediateCount = sample.count { intermediateKnown.contains(it) }
        val beginnerCount = sample.count { beginnerKnown.contains(it) }
        return when {
            advancedCount == 6 -> 6000 to 6250
            advancedCount >= 4 -> 5000 to 5250
            advancedCount >= 2 -> 4000 to 4250
            advancedCount == 1 || intermediateCount >= 4 -> 3500 to 3750
            intermediateCount >= 2 -> 2500 to 2750
            intermediateCount == 1 || beginnerCount >= 4 -> 1500 to 1600
            beginnerCount >= 2 -> 500 to 600
            else -> null
        }
    }

    private fun continueAfterVocabularyTestResult() {
        if (showExtendedTest) {
            showGrammarTestInvitation()
            launch(Dispatchers.IO) {
                getWordsToLearn()
            }
            return
        }
        if (showPrepareScreen) {
            presenter.presentPrepareScreen()
            launch(Dispatchers.IO) {
                getWordsToLearn()
                close(false)
            }
            return
        }
        launch(Dispatchers.IO) {
            getWordsToLearn()
        }
        close(false)
    }

    private suspend fun getWordsToLearn() {
        wordsToLearnNetworking.getWordsToLearn(false, NewOldTestVariant.OLD)
    }

    private fun showGrammarTestInvitation() {
        currentTestState = LanguageTestState.GRAMMAR_INVITATION
        presenter.presentGrammarTestInvitation()
    }

    private fun startGrammarTest() {
        currentTestState = LanguageTestState.GRAMMAR_TEST
        mixpanelAnalytics.GRAMMAR_TEST_START()
        presenter.presentGrammarTest()
    }

    private fun skipGrammarTest() {
        saveResult { row ->
            row.copy(grammarStatus = LanguageTestResultRow.STATUS_SKIPPED, grammarAnswers = gson.toJson(grammarAnswers))
        }
        if (currentTestState == LanguageTestState.GRAMMAR_INVITATION) {
            presenter.presentGrammarTestHidden()
        }
        presenter.presentGrammarTestResultHidden()
        showLexicalTestInvitation()
    }

    private fun showGrammarTestResult() {
        currentTestState = LanguageTestState.GRAMMAR_RESULT
        val level = calculateGrammarLevel()
        saveResult { row ->
            row.copy(
                grammarStatus = LanguageTestResultRow.STATUS_COMPLETED,
                grammarCorrect = grammarAnswers.values.count { it },
                grammarTotal = totalGrammarPageCount,
                grammarLevel = level.first,
                grammarNextLevel = level.second,
                grammarAnswers = gson.toJson(grammarAnswers),
            )
        }
        mixpanelAnalytics.GRAMMAR_TEST_VIEW_RESULT(level.first)
        presenter.presentGrammarTestResult(level.first, level.second)
    }

    private fun calculateGrammarLevel(): Pair<String, String> {
        val correctCount = grammarAnswers.values.count { it }
        var levelToday = "A1"
        var levelNext = "A2"
        when {
            correctCount in 0..4 -> {
            }
            correctCount == 5 || correctCount == 6 -> {
                levelToday = "A2"
                levelNext = "B1"
            }
            correctCount == 7 -> {
                levelToday = "B1"
                levelNext = "B2"
            }
            correctCount in 8..10 -> {
                levelToday = "B2"
                levelNext = "C1"
            }
            correctCount >= 11 -> {
                levelToday = "C1"
                levelNext = "C1+"
            }
        }
        return Pair(levelToday, levelNext)
    }

    private fun showLexicalTestInvitation() {
        currentTestState = LanguageTestState.LEXICAL_INVITATION
        presenter.presentLexicalTestInvitation()
    }

    private fun startLexicalTest() {
        currentTestState = LanguageTestState.LEXICAL_TEST
        mixpanelAnalytics.LEXICAL_TEST_START()
        presenter.presentLexicalTest()
    }

    private fun skipLexicalTest() {
        saveResult { row ->
            row.copy(lexStatus = LanguageTestResultRow.STATUS_SKIPPED, lexAnswers = gson.toJson(lexicalAnswers))
        }
        close(false)
    }

    override fun requestLexicalTestResult(seconds: Int) {
        currentTestState = LanguageTestState.LEXICAL_RESULT
        val correctCount = lexicalAnswers.values.count { it }
        val accuracy = correctCount.toFloat() / lexicalAnswers.size
        val speedScore = seconds.toDouble() / (accuracy.toDouble() + 0.01)
        val percentage = when {
            speedScore < 40.0 -> "97"
            speedScore < 60.0 -> "89"
            speedScore < 70.0 -> "79"
            speedScore <= 120.0 -> "69"
            else -> ""
        }
        val quality = (accuracy * 100).toInt()
        saveResult { row ->
            row.copy(
                lexStatus = LanguageTestResultRow.STATUS_COMPLETED,
                lexCorrect = correctCount,
                lexTotal = totalLexicalPageCount,
                lexQuality = quality,
                lexSeconds = seconds,
                lexBetterThan = percentage.toIntOrNull(),
                lexAnswers = gson.toJson(lexicalAnswers),
            )
        }
        mixpanelAnalytics.LEXICAL_TEST_VIEW_RESULT(seconds, quality)
        presenter.presentLexicalTestResult(quality, percentage, seconds)
    }

    /**
     * Applies [update] to this run's result and writes it to the DB: the first save creates the row, later
     * ones replace it. Saves run one after another, so the newest state is the one kept.
     */
    private fun saveResult(update: (LanguageTestResultRow) -> LanguageTestResultRow) {
        val now = System.currentTimeMillis()
        val base = resultRow ?: LanguageTestResultRow(startedAt = testStartedAt, updatedAt = now)
        val row = update(base).copy(updatedAt = now)
        resultRow = row
        launch(Dispatchers.IO) {
            saveMutex.withLock {
                val id = vocabularyTestNetworking.saveTestResult(row.copy(id = savedResultId))
                if (id != null && savedResultId == 0L) savedResultId = id
            }
        }
    }

    override fun onGrammarResultReceived(itemId: Int, result: Boolean) {
        grammarAnswers[itemId] = result
    }

    override fun onLexicalResultReceived(itemId: Int, result: Boolean) {
        lexicalAnswers[itemId] = result
    }
}
