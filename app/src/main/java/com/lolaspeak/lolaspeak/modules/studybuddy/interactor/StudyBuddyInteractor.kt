package com.lolaspeak.lolaspeak.modules.studybuddy.interactor

import com.lolaspeak.lolaspeak.extensions.capitalizeFirstLetter
import com.lolaspeak.lolaspeak.extensions.cleaned
import com.lolaspeak.lolaspeak.extensions.noLeadingArticles
import com.lolaspeak.lolaspeak.extensions.noPunctuation
import com.lolaspeak.lolaspeak.modules.favoritesadd.model.FavoritesWordsAddedSource
import com.lolaspeak.lolaspeak.modules.favoritesadd.networking.FavoritesAddNetworkingInput
import com.lolaspeak.lolaspeak.modules.studybuddy.model.StudyBuddyMessageStep
import com.lolaspeak.lolaspeak.modules.studybuddy.model.StudyBuddyPhraseStep
import com.lolaspeak.lolaspeak.modules.studybuddy.model.StudyBuddyStep
import com.lolaspeak.lolaspeak.modules.studybuddy.model.StudyBuddyVoiceOverType
import com.lolaspeak.lolaspeak.modules.studybuddy.model.StudyBuddyWordResult
import com.lolaspeak.lolaspeak.modules.studybuddy.model.StudyBuddyWordStep
import com.lolaspeak.lolaspeak.modules.studybuddy.networking.StudyBuddyNetworkingInput
import com.lolaspeak.lolaspeak.modules.studybuddy.presenter.StudyBuddyPresenterInput
import com.lolaspeak.lolaspeak.modules.studybuddyreward.model.StudyBuddyResultItem
import com.lolaspeak.lolaspeak.modules.words.model.WordsCollectionKind
import com.lolaspeak.lolaspeak.modules.wordspractice.networking.WordsPracticeNetworkingInput
import com.lolaspeak.lolaspeak.modules.wordstolearn.networking.WordsToLearnNetworkingInput
import com.lolaspeak.lolaspeak.networking.model.studybuddy.StudyBuddyDataResponse
import com.lolaspeak.lolaspeak.networking.model.studybuddy.StudyBuddySynonym
import com.lolaspeak.lolaspeak.networking.model.studybuddy.StudyBuddyVoiceOver
import com.lolaspeak.lolaspeak.networking.model.studybuddy.StudyBuddyVoiceOverVariant
import com.lolaspeak.lolaspeak.networking.model.studybuddy.StudyBuddyVoiceOversResponse
import com.lolaspeak.lolaspeak.networking.model.words.practice.WordsPracticeResultRequest
import com.lolaspeak.lolaspeak.networking.model.words.wordstolearn.WordSelectionAnswer
import com.lolaspeak.lolaspeak.services.analytics.internal_v2.InternalAnalyticsV2Input
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.MixpanelAnalyticsInput
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.model.StudyBuddyTaskKind
import com.lolaspeak.lolaspeak.services.audiorecorder.AudioRecorderServiceType
import com.lolaspeak.lolaspeak.services.grammar.GrammarServiceType
import com.lolaspeak.lolaspeak.services.grammar.model.GrammarResult
import com.lolaspeak.lolaspeak.services.localstorage.LocalStorageInput
import com.lolaspeak.lolaspeak.services.remoteconfig.RemoteConfigServiceInput
import com.lolaspeak.lolaspeak.services.remoteconfig.model.StudyBuddyConfig
import com.lolaspeak.lolaspeak.services.simplerecognizer.SimpleRecognizerType
import java.util.Locale
import kotlin.math.ceil
import kotlin.random.Random
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.Job
import kotlinx.coroutines.MainScope
import kotlinx.coroutines.async
import kotlinx.coroutines.coroutineScope
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import org.json.JSONException
import org.json.JSONObject

class StudyBuddyInteractor(
    private val presenter: StudyBuddyPresenterInput,
    private val studyBuddyNetworking: StudyBuddyNetworkingInput,
    private val favoritesAddNetworking: FavoritesAddNetworkingInput,
    private val wordsToLearnNetworking: WordsToLearnNetworkingInput,
    private val wordsPracticeNetworking: WordsPracticeNetworkingInput,
    private val localStorage: LocalStorageInput,
    private val audioRecorderService: AudioRecorderServiceType,
    private val simpleRecognizer: SimpleRecognizerType,
    private val grammarService: GrammarServiceType,
    private val remoteConfigService: RemoteConfigServiceInput,
    private val mixpanelAnalytics: MixpanelAnalyticsInput,
    private val internalAnalyticsV2: InternalAnalyticsV2Input
) : StudyBuddyInteractorInput, CoroutineScope by MainScope() {

    private val studyBuddyConfig: StudyBuddyConfig = remoteConfigService.getStudyBuddyConfig()
    private var studyBuddyData: StudyBuddyDataResponse? = null
    private var studyBuddyVoiceOvers: StudyBuddyVoiceOversResponse? = null
    private val steps = mutableListOf<StudyBuddyStep>()
    private var currentStepIndex: Int = 0
    private var nextActionJob: Job? = null
    private var isPaused: Boolean = false
    private var lastRecognizedText: String = ""
    private var lastGrammarResult: GrammarResult? = null
    private var advancedFiltering: Boolean = false
    private val wordSelectionAnswers = mutableListOf<WordSelectionAnswer>()
    private val newWordsResults = mutableListOf<StudyBuddyWordResult>()

    private val currentStep: StudyBuddyStep?
        get() = steps.getOrNull(currentStepIndex)

    private fun getVariantForType(
        list: List<StudyBuddyVoiceOver>,
        type: StudyBuddyVoiceOverType
    ): StudyBuddyVoiceOverVariant? {
        val voiceOver = list.firstOrNull { it.phraseType == type.name }
        val phrases = voiceOver?.phrases
        val nonEmpty = phrases?.takeUnless { it.isEmpty() }
        return nonEmpty?.random(Random.Default)
    }

    override fun requestPermissions() {
        mixpanelAnalytics.BUDDY_OPEN()
        presenter.presentLoaderState(true)
        presenter.presentPermissionRequest()
    }

    override fun onPermissionResult(granted: Boolean) {
        if (granted) {
            initializeAudioRecorder()
            presenter.presentPermissionCheckSuccess()
        } else {
            presenter.close()
        }
    }

    override fun checkMediaVolume(mediaVolumeMuted: Boolean) {
        if (mediaVolumeMuted) {
            presenter.presentMediaVolumeMutedAlert()
        } else {
            initialize()
        }
    }

    override fun initialize() {
        setAudioRecorderListener()
        setSimpleRecognizerListener()
        startNewPractice(isFirstTime = true)
    }

    override fun initializeAudioRecorder() {
        audioRecorderService.initialize()
    }

    override fun releaseAudioRecorder() {
        audioRecorderService.release()
    }

    override fun releaseSimpleRecognizer() {
        simpleRecognizer.release()
    }

    private fun startNewPractice(isFirstTime: Boolean) {
        presenter.presentLoaderState(true)
        launch(Dispatchers.IO) {
            fetchData()
            startPractice(isFirstTime)
        }
    }

    private suspend fun fetchData() {
        withContext(Dispatchers.IO) {
            advancedFiltering = Random.nextBoolean()
            val studyBuddyDataDeferred = async {
                studyBuddyNetworking.getStudyBuddyData(advancedFiltering)
            }
            val studyBuddyVoiceOversDeferred = async {
                studyBuddyNetworking.getStudyBuddyVoiceOvers()
            }
            studyBuddyData = studyBuddyDataDeferred.await()
            studyBuddyVoiceOvers = studyBuddyVoiceOversDeferred.await()
        }
    }

    private suspend fun startPractice(isFirstTime: Boolean) {
        withContext(Dispatchers.IO) {
            steps.clear()
            isPaused = false
            currentStepIndex = 0
            nextActionJob = null
            lastRecognizedText = ""
            lastGrammarResult = null
            wordSelectionAnswers.clear()
            newWordsResults.clear()

            val data = studyBuddyData
            val voiceOverResponse = studyBuddyVoiceOvers
            if (data == null || voiceOverResponse == null) {
                withContext(Dispatchers.Main) {
                    presenter.close()
                }
                return@withContext
            }

            val newWords = data.words.filter { !it.fromProgress }
            val progressWords = data.words.filter { it.fromProgress }
            val phrases = data.phrases
            val voiceOvers = voiceOverResponse.data
            var practiceStepsProgress = 1

            if (newWords.isEmpty() && progressWords.isEmpty() && phrases.isEmpty()) {
                withContext(Dispatchers.Main) {
                    presenter.close()
                }
                return@withContext
            }

            if (isFirstTime) {
                getVariantForType(voiceOvers, StudyBuddyVoiceOverType.WELCOME_TO_SB)?.let { variant ->
                    steps.add(
                        StudyBuddyMessageStep(
                            variant.text,
                            variant.voiceOver,
                            practiceStepsProgress
                        )
                    )
                }
            }

            if (newWords.isNotEmpty()) {
                getVariantForType(voiceOvers, StudyBuddyVoiceOverType.NEW_WORDS_START)?.let { variant ->
                    steps.add(
                        StudyBuddyMessageStep(
                            variant.text,
                            variant.voiceOver,
                            practiceStepsProgress
                        )
                    )
                }

                val newWordsTitle = newWords.joinToString(", ") { it.word }
                val wordsResponse = favoritesAddNetworking.sentenceToWords(newWordsTitle, null, null)

                newWords.forEachIndexed { i, word ->
                    val isFavorites = wordsResponse?.data?.getOrNull(i)?.favorites ?: false
                    steps.add(StudyBuddyWordStep(word, isFavorites, practiceStepsProgress))
                    practiceStepsProgress++
                }
            }

            if (progressWords.isNotEmpty()) {
                if (isFirstTime) {
                    getVariantForType(voiceOvers, StudyBuddyVoiceOverType.PROGRESS_WORDS_START)?.let { variant ->
                        steps.add(
                            StudyBuddyMessageStep(
                                variant.text,
                                variant.voiceOver,
                                practiceStepsProgress
                            )
                        )
                    }
                }

                val progressWordsTitle = progressWords.joinToString(", ") { it.word }
                val wordsResponse = favoritesAddNetworking.sentenceToWords(progressWordsTitle, null, null)

                progressWords.forEachIndexed { i, word ->
                    val isFavorites = wordsResponse?.data?.getOrNull(i)?.favorites ?: false
                    steps.add(StudyBuddyWordStep(word, isFavorites, practiceStepsProgress))
                    practiceStepsProgress++
                }
            }

            if (phrases.isNotEmpty()) {
                getVariantForType(voiceOvers, StudyBuddyVoiceOverType.PHRASES_START)?.let { variant ->
                    steps.add(
                        StudyBuddyMessageStep(
                            variant.text,
                            variant.voiceOver,
                            practiceStepsProgress
                        )
                    )
                }

                phrases.forEach { phrase ->
                    steps.add(StudyBuddyPhraseStep(phrase, practiceStepsProgress))
                    practiceStepsProgress++
                }
            }

            if (isFirstTime) {
                getVariantForType(voiceOvers, StudyBuddyVoiceOverType.FINISH_PRACTICE)?.let { variant ->
                    steps.add(
                        StudyBuddyMessageStep(
                            variant.text,
                            variant.voiceOver,
                            practiceStepsProgress
                        )
                    )
                }
            }

            mixpanelAnalytics.BUDDY_START_PRACTICE()
            withContext(Dispatchers.Main) {
                presenter.presentInitialUIState(practiceStepsProgress - 1)
                presenter.presentLoaderState(false)
                startCurrentStep()
            }
        }
    }

    private fun setAudioRecorderListener() {
        audioRecorderService.setListener(object : AudioRecorderServiceType.Callback {
            override fun onSlidingWindowResult(floatWindow: Array<Float>) = Unit

            override fun onUserIsSpeaking(isSpeaking: Boolean) {
                presenter.presentUserIsSpeaking(isSpeaking)
            }

            override fun onUserSpeechAmplitude(amplitude: Int) {
                presenter.presentUserSpeechAmplitude(amplitude)
            }

            override fun onRecordingFinished() {
                simpleRecognizer.cancel()
                presenter.presentRecordingFinished()
                val step = currentStep ?: return
                if (step is StudyBuddyWordStep) {
                    if (step.isAnswered) return
                    step.isAnswered = true
                    checkWordStepWhisper(step)
                } else if (step is StudyBuddyPhraseStep) {
                    step.isAnswered = true
                    checkPhraseStep(step)
                }
            }
        })
    }

    private fun setSimpleRecognizerListener() {
        simpleRecognizer.setOnRecognitionHypothesisListener { hypothesis ->
            val step = currentStep
            if (step != null && step is StudyBuddyWordStep && !step.isAnswered) {
                checkWordStepVosk(step, hypothesis)
            }
        }
    }

    private fun checkWordStepVosk(wordStep: StudyBuddyWordStep, hypothesis: String) {
        val tokens = hypothesis.cleaned.noPunctuation.lowercase(Locale.ROOT).split(" ")
        val target = wordStep.word.word.cleaned.noPunctuation.lowercase(Locale.ROOT)
        if (tokens.contains(target)) {
            lastRecognizedText = wordStep.word.word
            wordStep.isCorrect = true
            wordStep.isAnswered = true
            wordStep.answerText = wordStep.word.word
            wordStep.answerId = wordStep.word.id
        } else {
            val synonym = wordStep.word.synonyms.firstOrNull { syn ->
                tokens.contains(syn.word.cleaned.noPunctuation.lowercase(Locale.ROOT))
            } ?: return
            lastRecognizedText = synonym.word
            wordStep.isCorrect = true
            wordStep.isAnswered = true
            wordStep.answerText = synonym.word
            wordStep.answerId = synonym.id
        }
        nextActionJob = launch(Dispatchers.Main) {
            delay(STATE_TRANSITION_TIMEOUT_SHORT)
            simpleRecognizer.cancel()
            audioRecorderService.cancel()
            presenter.presentRecordingFinished()
            presenter.presentAnswerIsCorrect(lastRecognizedText)
            delay(STATE_TRANSITION_TIMEOUT_NORMAL)
            goToNexStep()
        }
    }

    private fun checkWordStepWhisper(wordStep: StudyBuddyWordStep) {
        nextActionJob = launch(Dispatchers.IO) {
            try {
                val wavData = audioRecorderService.getWavData()
                val recognized = grammarService.recognizeText(wavData)
                lastRecognizedText = recognized.cleaned.noPunctuation.noLeadingArticles.lowercase(Locale.ROOT)
                withContext(Dispatchers.Main) {
                    val target = wordStep.word.word.cleaned.noPunctuation.lowercase(Locale.ROOT)
                    if (lastRecognizedText == target) {
                        wordStep.isCorrect = true
                        wordStep.answerText = wordStep.word.word
                        wordStep.answerId = wordStep.word.id
                    } else {
                        val synonym = wordStep.word.synonyms.firstOrNull { syn ->
                            lastRecognizedText == syn.word.cleaned.noPunctuation.lowercase(Locale.ROOT)
                        }
                        if (synonym != null) {
                            wordStep.isCorrect = true
                            wordStep.answerText = synonym.word
                            wordStep.answerId = synonym.id
                        } else {
                            wordStep.isCorrect = false
                            wordStep.answerText = wordStep.word.word
                            wordStep.answerId = wordStep.word.id
                            presenter.presentAnswerIsIncorrect("", false)
                            nextActionJob = launch(Dispatchers.Main) {
                                delay(STATE_TRANSITION_TIMEOUT_NORMAL)
                                if (wordStep.repeatAfterError < MAX_REPEAT_AFTER_ERROR) {
                                    presenter.presentCorrectedWordAnswer(wordStep)
                                } else {
                                    goToNexStep()
                                }
                            }
                            return@withContext
                        }
                    }
                    presenter.presentAnswerIsCorrect(lastRecognizedText)
                    nextActionJob = launch(Dispatchers.Main) {
                        delay(STATE_TRANSITION_TIMEOUT_NORMAL)
                        goToNexStep()
                    }
                }
            } catch (_: Exception) {
                withContext(Dispatchers.Main) {
                    startCurrentStep()
                }
            }
        }
    }

    private fun checkPhraseStep(phraseStep: StudyBuddyPhraseStep) {
        nextActionJob = launch(Dispatchers.IO) {
            try {
                val wavData = audioRecorderService.getWavData()
                val recognized = grammarService.recognizeText(wavData)
                lastRecognizedText = recognized.capitalizeFirstLetter
                val cleanedRecognizedText = lastRecognizedText.cleaned.noPunctuation.trim()
                if (cleanedRecognizedText.isNotEmpty()) {
                    val grammarResult = grammarService.recognizeGrammar(
                        recognizedText = lastRecognizedText,
                        target = phraseStep.phrase.text,
                        withNativeness = false,
                        goalText = null
                    )
                    lastGrammarResult = grammarResult
                    withContext(Dispatchers.Main) {
                        val similarityOk =
                            grammarResult.similarity >= studyBuddyConfig.similaritySensitivity
                        val grammarOk = grammarResult.isCorrectGrammar
                        if (!similarityOk || !grammarOk) {
                            handleIncorrectPhraseAnswer(phraseStep)
                        } else {
                            phraseStep.isCorrect = true
                            phraseStep.answerText = lastRecognizedText
                            presenter.presentAnswerIsCorrect(lastRecognizedText)
                            nextActionJob = launch(Dispatchers.Main) {
                                delay(STATE_TRANSITION_TIMEOUT_NORMAL)
                                goToNexStep()
                            }
                        }
                    }
                } else {
                    lastGrammarResult = null
                    withContext(Dispatchers.Main) {
                        handleIncorrectPhraseAnswer(phraseStep)
                    }
                }
            } catch (_: Exception) {
                withContext(Dispatchers.Main) {
                    startCurrentStep()
                }
            }
        }
    }

    private fun handleIncorrectPhraseAnswer(phraseStep: StudyBuddyPhraseStep) {
        phraseStep.answerText = phraseStep.phrase.text
        presenter.presentAnswerIsIncorrect(lastRecognizedText, true)
        nextActionJob = launch(Dispatchers.Main) {
            delay(STATE_TRANSITION_TIMEOUT_LONG)
            if (phraseStep.repeatAfterError < MAX_REPEAT_AFTER_ERROR) {
                presenter.presentCorrectedPhraseAnswer(phraseStep)
            } else {
                goToNexStep()
            }
        }
    }

    private fun startCurrentStep(isRepeatAfterMistake: Boolean = false) {
        val step = currentStep
        if (step == null) {
            launch(Dispatchers.IO) {
                studyBuddyNetworking.notifyStudyBuddyFinished()
                withContext(Dispatchers.Main) {
                    val results = steps.filter {
                        it.isAnswered && (it is StudyBuddyWordStep || it is StudyBuddyPhraseStep)
                    }.map { StudyBuddyResultItem(it.answerText, it.isCorrect) }
                    presenter.presentRewardScreen(results)
                }
            }
            return
        }
        isPaused = false
        step.isAnswered = false
        when (step) {
            is StudyBuddyMessageStep -> presenter.presentMessageStep(step)
            is StudyBuddyWordStep -> presenter.presentWordStep(step, isRepeatAfterMistake)
            is StudyBuddyPhraseStep -> presenter.presentPhraseStep(step, isRepeatAfterMistake)
        }
    }

    override fun reportIssue() {
        requestPause()
        when (val step = currentStep) {
            is StudyBuddyWordStep -> presenter.presentIssueReportModal(step.word.id, null)
            is StudyBuddyPhraseStep -> presenter.presentIssueReportModal(null, step.phrase.id)
            null -> Unit
            else -> presenter.presentIssueReportModal(null, null)
        }
    }

    override fun requestClose() {
        launch(Dispatchers.IO) {
            saveNewWordsResults()
            withContext(Dispatchers.Main) {
                presenter.close()
            }
        }
    }

    override fun newPracticeFromReward() {
        startNewPractice(isFirstTime = false)
    }

    override fun tryAgainFromReward() {
        presenter.presentLoaderState(true)
        launch(Dispatchers.IO) {
            startPractice(isFirstTime = false)
        }
    }

    override fun onAudioPlaybackEnded() {
        if (isPaused) return
        val step = currentStep ?: return
        when (step) {
            is StudyBuddyMessageStep -> goToNexStep()
            is StudyBuddyPhraseStep, is StudyBuddyWordStep -> {
                presenter.presentStartRecording()
                startRecording()
            }
        }
    }

    private fun goToNexStep() {
        saveStepProgress()
        currentStepIndex++
        trackBuddyStartPhrasesEvent()
        startCurrentStep()
    }

    private fun saveStepProgress() {
        val step = currentStep ?: return
        when (step) {
            is StudyBuddyWordStep -> {
                if (step.word.fromProgress) {
                    val request = WordsPracticeResultRequest(
                        word = step.answerId,
                        trainTotal = 1,
                        mistakeTotal = if (step.isCorrect) null else 1
                    )
                    launch(Dispatchers.IO) {
                        wordsPracticeNetworking.saveWordsPracticeResult(request)
                    }
                    return
                }
                val skipped = step.repeatAfterError == 0 && !step.hintViewed
                wordSelectionAnswers.add(WordSelectionAnswer(step.word.id, skipped))
                if (skipped && step.answerId != step.word.id) {
                    wordSelectionAnswers.add(WordSelectionAnswer(step.answerId, true))
                }
                newWordsResults.add(
                    StudyBuddyWordResult(
                        originalWordId = step.word.id,
                        numberOfAttempts = step.repeatAfterError + 1,
                        hintViewed = step.hintViewed,
                        isCorrect = step.isCorrect,
                        answerText = step.answerText,
                        answerId = step.answerId
                    )
                )
                val lastNewWordStep = steps.asReversed().firstOrNull {
                    it is StudyBuddyWordStep && !it.word.fromProgress
                }
                if (step == lastNewWordStep) {
                    launch(Dispatchers.IO) {
                        saveNewWordsResults()
                    }
                }
            }
            is StudyBuddyPhraseStep -> {
                launch(Dispatchers.IO) {
                    studyBuddyNetworking.saveStudyBuddyPhraseStatistics(
                        step.phrase.id,
                        step.skipped,
                        step.isCorrect,
                        step.repeatAfterError + 1
                    )
                }
            }
            else -> Unit
        }
    }

    private suspend fun saveNewWordsResults() {
        coroutineScope {
            val saveWordsJob = launch {
                if (wordSelectionAnswers.isNotEmpty()) {
                    wordsToLearnNetworking.saveSelectedWords(wordSelectionAnswers, false)
                    wordSelectionAnswers.clear()
                }
            }
            val analyticsJob = launch {
                val data = studyBuddyData ?: return@launch
                val newWords = data.words.filter { !it.fromProgress }
                internalAnalyticsV2.studyBuddyNewWordsTest(
                    advancedFiltering,
                    newWords,
                    newWordsResults
                )
                newWordsResults.clear()
            }
            saveWordsJob.join()
            analyticsJob.join()
        }
    }

    private fun startRecording() {
        if (isPaused) return
        val timeout = calculateRecognitionTimeout(getTextForRecognition())
        when (val step = currentStep) {
            is StudyBuddyWordStep -> {
                presenter.presentRecordingAnimation()
                val words = listOf(step.word.word) + step.word.synonyms.map(StudyBuddySynonym::word)
                simpleRecognizer.start(words)
                audioRecorderService.start(
                    studyBuddyConfig.startTimeWord,
                    studyBuddyConfig.endTimeWord,
                    timeout
                )
            }
            is StudyBuddyPhraseStep -> {
                presenter.presentRecordingAnimation()
                audioRecorderService.start(
                    studyBuddyConfig.startTimePhrase,
                    studyBuddyConfig.endTimePhrase,
                    timeout
                )
            }
            else -> Unit
        }
    }

    override fun requestToRepeatTask() {
        val step = currentStep ?: return
        step.repeatAfterError = step.repeatAfterError + 1
        nextActionJob = launch(Dispatchers.Main) {
            delay(STATE_TRANSITION_TIMEOUT_SHORT)
            startCurrentStep(isRepeatAfterMistake = true)
        }
    }

    override fun requestPause() {
        val step = currentStep ?: return
        isPaused = true
        nextActionJob?.cancel()
        nextActionJob = null
        audioRecorderService.cancel()
        simpleRecognizer.cancel()
        presenter.presentTaskAudioStop()
        presenter.presentRecordingFinished()
        when (step) {
            is StudyBuddyMessageStep -> presenter.presentMessageStepPause()
            is StudyBuddyWordStep -> presenter.presentWordStepPause(step)
            is StudyBuddyPhraseStep -> presenter.presentPhraseStepPause(step)
        }
    }

    override fun requestResume() {
        val step = currentStep ?: return
        if (step.isAnswered) {
            if (step.isCorrect) {
                goToNexStep()
            } else if (step.repeatAfterError < MAX_REPEAT_AFTER_ERROR) {
                step.repeatAfterError = step.repeatAfterError + 1
                startCurrentStep()
            } else {
                goToNexStep()
            }
            return
        }
        if (step is StudyBuddyMessageStep) {
            goToNexStep()
        } else {
            startCurrentStep()
        }
    }

    override fun requestHint() {
        requestPause()
        requestHintAudio()
        val step = currentStep ?: return
        val text = when (step) {
            is StudyBuddyWordStep -> {
                mixpanelAnalytics.BUDDY_HINT(StudyBuddyTaskKind.WORDS)
                step.word.word
            }
            is StudyBuddyPhraseStep -> {
                mixpanelAnalytics.BUDDY_HINT(StudyBuddyTaskKind.PHRASES)
                step.phrase.text
            }
            else -> null
        }
        if (text != null) {
            val favoritesAvailable = if (step is StudyBuddyWordStep) {
                step.favoritesAvailable
            } else {
                true
            }
            step.hintViewed = true
            presenter.presentHint(text, favoritesAvailable)
        }
    }

    override fun requestHintAudio() {
        val step = currentStep ?: return
        val audio = when (step) {
            is StudyBuddyWordStep -> step.word.voiceOver
            is StudyBuddyPhraseStep -> step.phrase.audio
            else -> null
        }
        if (audio != null) {
            presenter.presentHintAudio(audio)
        }
    }

    override fun requestWordsCollectionSelector() {
        presenter.presentWordsCollectionSelector()
    }

    override fun requestFavoritesAdd(wordsCollectionKind: WordsCollectionKind, wordsUserPackId: Int) {
        val step = currentStep ?: return
        when (step) {
            is StudyBuddyWordStep -> launch(Dispatchers.IO) {
                val result = when (wordsCollectionKind) {
                    WordsCollectionKind.FAVORITES ->
                        favoritesAddNetworking.addWordToFavorites(step.word.id)
                    WordsCollectionKind.USER_PACKS ->
                        favoritesAddNetworking.addWordToCollection(wordsUserPackId, step.word.id)
                    else -> null
                }
                if (result != null && result.ok) {
                    sendWordAddedEvent(step.word.word)
                    withContext(Dispatchers.Main) {
                        presenter.presentWordAddedNotification(step.word.word)
                    }
                }
            }
            is StudyBuddyPhraseStep ->
                presenter.presentFavoritesScreen(step.phrase.text, wordsCollectionKind, wordsUserPackId)
            else -> Unit
        }
    }

    override fun requestMistakeDetails() {
        if (!isPaused) {
            requestPause()
        }
        val step = currentStep ?: return
        mixpanelAnalytics.BUDDY_MISTAKE_DETAILS()
        val localizedText = when (step) {
            is StudyBuddyWordStep -> step.word.localized.text
            is StudyBuddyPhraseStep -> step.phrase.localized.text
            else -> ""
        }
        val englishText = when (step) {
            is StudyBuddyWordStep -> step.word.word
            is StudyBuddyPhraseStep -> step.phrase.text
            else -> ""
        }
        val grammarResult = lastGrammarResult
        if (grammarResult != null) {
            val incorrectMeaning = grammarResult.similarity < studyBuddyConfig.similaritySensitivity
            presenter.presentMistakeDetails(
                localizedText,
                englishText,
                lastRecognizedText,
                grammarResult.correctedSentence,
                grammarResult.getMistakeIndices(lastRecognizedText),
                grammarResult.getImprovedIndices(),
                incorrectMeaning
            )
        } else {
            presenter.presentMistakeDetails(
                localizedText,
                englishText,
                lastRecognizedText,
                "",
                emptyList(),
                emptyList(),
                true
            )
        }
    }

    override fun requestSkip() {
        currentStep?.skipped = true
        goToNexStep()
    }

    override fun trackCloseEvent() {
        mixpanelAnalytics.BUDDY_CLOSE()
    }

    override fun trackPauseEvent() {
        val kind = when (currentStep) {
            is StudyBuddyPhraseStep -> StudyBuddyTaskKind.PHRASES
            is StudyBuddyWordStep -> StudyBuddyTaskKind.WORDS
            else -> null
        }
        if (kind != null) {
            mixpanelAnalytics.BUDDY_PAUSE(kind)
        }
    }

    private fun trackBuddyStartPhrasesEvent() {
        val step = currentStep
        if (step == null || step !is StudyBuddyPhraseStep) return
        val firstPhrase = steps.firstOrNull { it is StudyBuddyPhraseStep }
        if (step == firstPhrase) {
            mixpanelAnalytics.BUDDY_START_PHRASES()
        }
    }

    private fun sendWordAddedEvent(word: String) {
        try {
            val json = JSONObject()
            json.put("source", FavoritesWordsAddedSource.BUDDY)
            json.put("word", word)
            mixpanelAnalytics.FAVORITES_WORDS_ADDED(json)
        } catch (_: JSONException) {
        }
    }

    private fun getTextForRecognition(): String {
        val step = currentStep ?: return ""
        return when (step) {
            is StudyBuddyWordStep -> step.word.word
            is StudyBuddyPhraseStep -> step.phrase.text
            else -> ""
        }
    }

    private fun calculateRecognitionTimeout(text: String): Long {
        val seconds = ceil(text.length.toFloat() / studyBuddyConfig.phonemesPerSecond.toFloat()).toLong()
        return seconds * 1000L + studyBuddyConfig.additionalTime
    }

    private companion object {
        const val MAX_REPEAT_AFTER_ERROR = 1
        const val STATE_TRANSITION_TIMEOUT_SHORT = 1000L
        const val STATE_TRANSITION_TIMEOUT_NORMAL = 2000L
        const val STATE_TRANSITION_TIMEOUT_LONG = 3000L
    }
}
