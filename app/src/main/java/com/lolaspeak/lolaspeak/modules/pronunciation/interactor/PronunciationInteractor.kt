package com.lolaspeak.lolaspeak.modules.pronunciation.interactor

import android.media.AudioAttributes
import android.media.MediaPlayer
import com.danikula.videocache.HttpProxyCacheServer
import com.google.firebase.auth.FirebaseAuth
import com.lolaspeak.lolaspeak.extensions.cleaned
import com.lolaspeak.lolaspeak.extensions.getRecognizedWordsIndices
import com.lolaspeak.lolaspeak.modules.favoritesadd.model.FavoritesWordsAddedSource
import com.lolaspeak.lolaspeak.modules.firstlaunch.model.EnglishLevel
import com.lolaspeak.lolaspeak.modules.languages.helpers.UserLanguageHelper
import com.lolaspeak.lolaspeak.modules.pronunciation.model.PronunciationPhraseItem
import com.lolaspeak.lolaspeak.modules.pronunciation.model.PronunciationState
import com.lolaspeak.lolaspeak.modules.pronunciation.networking.PronunciationNetworkingInput
import com.lolaspeak.lolaspeak.modules.pronunciation.presenter.PronunciationPresenterInput
import com.lolaspeak.lolaspeak.modules.words.model.WordsCollectionKind
import com.lolaspeak.lolaspeak.networking.UploadService
import com.lolaspeak.lolaspeak.networking.model.pronunciation.PronunciationProgressRequestData
import com.lolaspeak.lolaspeak.networking.model.pronunciation.TranscriptionElement
import com.lolaspeak.lolaspeak.notifications.ScheduledNotificationContentHelper
import com.lolaspeak.lolaspeak.services.analytics.internal.InternalAnalyticsInput
import com.lolaspeak.lolaspeak.services.analytics.internal_v2.InternalAnalyticsV2Input
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.MixpanelAnalyticsInput
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.model.Source
import com.lolaspeak.lolaspeak.services.localstorage.LocalStorageInput
import com.lolaspeak.lolaspeak.services.pronunciation.PronunciationServiceType
import com.lolaspeak.lolaspeak.services.pronunciation.model.ProcessedPronunciationResult
import com.lolaspeak.lolaspeak.services.pronunciation.model.PronunciationResponse
import com.lolaspeak.lolaspeak.services.recognizer.RecognizerInput
import com.lolaspeak.lolaspeak.services.remoteconfig.RemoteConfigServiceInput
import com.lolaspeak.lolaspeak.services.remoteconfig.model.PronunciationSettings
import com.lolaspeak.lolaspeak.services.user.User
import com.lolaspeak.lolaspeak.services.user.UserInput
import java.io.IOException
import java.util.UUID
import java.util.concurrent.atomic.AtomicBoolean
import kotlin.math.ceil
import kotlin.math.roundToInt
import kotlin.random.Random
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.MainScope
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

class PronunciationInteractor(
    private val presenter: PronunciationPresenterInput,
    private val internalAnalytics: InternalAnalyticsInput,
    private val internalAnalyticsV2: InternalAnalyticsV2Input,
    private val mixpanelAnalytics: MixpanelAnalyticsInput,
    private val episodeId: Int,
    private val packId: Int,
    private val unitId: Int?,
    private val isAiContent: Boolean,
    private val recognizer: RecognizerInput,
    private val pronunciationService: PronunciationServiceType,
    private val pronunciationNetworking: PronunciationNetworkingInput,
    private val remoteConfigService: RemoteConfigServiceInput,
    private val localStorage: LocalStorageInput,
    private val proxy: HttpProxyCacheServer,
    private val source: Source,
) : PronunciationInteractorInput, CoroutineScope by MainScope() {

    private val user: UserInput = User()
    private var currentPhraseIndex = 0
    private var phrases: List<PronunciationPhraseItem> = emptyList()
    private var globalTranscriptionElements: List<TranscriptionElement> = emptyList()
    private var results: MutableMap<Int, PronunciationProgressRequestData> = linkedMapOf()
    private var analyticsResults: MutableMap<String, Int> = linkedMapOf()
    private var recordedFileUploadSuccessCallback: (() -> Unit)? = null
    private var mediaPlayer: MediaPlayer? = null
    private var state: PronunciationState = PronunciationState.INITIAL
    private val pronunciationSettings: PronunciationSettings = remoteConfigService.getPronunciationSettings()
    private val translationsEnabled: Boolean =
        localStorage.currentLanguage != UserLanguageHelper.ENG_LANG_CODE
    private var closeModuleRequested: AtomicBoolean = AtomicBoolean(false)
    private var networkRequestInProgress: AtomicBoolean = AtomicBoolean(false)
    private var resultsBelow100Count = 0
    private var lastFullyRecognizedIndex: Int? = null
    private val practiceSessionId: String = UUID.randomUUID().toString()

    private val currentPhrase: PronunciationPhraseItem?
        get() = phrases.getOrNull(currentPhraseIndex)

    private fun setState(state: PronunciationState) {
        this.state = state
        presenter.presentState(state)
    }

    override fun initialize() {
        presenter.presentDifficulty(localStorage.isBeginnerModel)
        val servers = remoteConfigService.getAndroidPronunciationServers()
        val serverUrl = if (servers.isEmpty()) "" else servers.random(Random)
        pronunciationService.setServerUrl(serverUrl)
        launch(Dispatchers.IO) {
            val pronunciationData = when {
                isAiContent && packId != 0 -> pronunciationNetworking.getAiPronunciationList(packId)
                packId != 0 -> pronunciationNetworking.getPhrasesByPack(packId)
                episodeId != 0 -> pronunciationNetworking.getPhrasesByEpisode(episodeId)
                else -> null
            }
            globalTranscriptionElements = pronunciationData?.transcriptionElements
                ?.sortedByDescending { it.symb.length }
                ?: emptyList()
            phrases = pronunciationData?.data?.map { PronunciationPhraseItem(it) } ?: emptyList()
            if (phrases.isNotEmpty()) {
                phrases.forEach { item ->
                    val progress = item.model.progress ?: return@forEach
                    results[item.model.id] = PronunciationProgressRequestData(
                        audioFile = progress.audioFile ?: "",
                        phraseID = item.model.id,
                        quality = progress.pronunciationQuality,
                        journeyUnitId = unitId,
                        results = progress.results,
                        phonemesProbabilities = progress.phonemesProbabilities,
                        englishLevel = progress.englishLevel,
                    )
                    val sensitivity = if (progress.englishLevel == EnglishLevel.INTERMEDIATE.toString()) {
                        pronunciationSettings.beginnerSensitivity
                    } else {
                        pronunciationSettings.sensitivity
                    }
                    item.processedResult = PronunciationServiceType.processRecognitionResult(
                        item.model.transcription.cleaned,
                        sensitivity,
                        progress.phonemesProbabilities,
                    )
                }
                mixpanelAnalytics.PRONUNCIATION_OPENED(
                    phrases.map { it.model.text },
                    source,
                )
                internalAnalyticsV2.pronunciationStart(
                    packId.takeIf { it != 0 },
                    episodeId.takeIf { it != 0 },
                    practiceSessionId,
                    source == Source.JOURNEY,
                )
                withContext(Dispatchers.Main) {
                    setRecognizerListener()
                    setPronunciationListener()
                    presenter.presentPhrases(phrases, translationsEnabled)
                    presenter.hideLoader()
                }
            }
        }
    }

    private fun setRecognizerListener() {
        recognizer.setListener(object : RecognizerInput.Callback {
            override fun onFinalResult(index: Int, hypothesis: String) {
            }

            override fun onRecognized(index: Int, hypothesis: String) {
                if (currentPhrase != null) {
                    val phrase = currentPhrase!!
                    if (phrase.model.id == index) {
                        val text = currentPhrase!!.model.text
                        val recognizedWordsIndices = text.getRecognizedWordsIndices(hypothesis)
                        presenter.presentRecognitionPhrase(text, recognizedWordsIndices)
                        val wordCount = text.trim().split(" ").toTypedArray().size
                        if (recognizedWordsIndices.size == wordCount) {
                            val lastIndex = lastFullyRecognizedIndex
                            if (lastIndex == null || lastIndex != index) {
                                lastFullyRecognizedIndex = index
                            }
                        }
                    }
                }
            }

            override fun onFileRecorded(index: Int, filepath: String) {
                val phrase = currentPhrase ?: return
                if (phrase.model.id != index) return
                setState(PronunciationState.RECOGNITION)
                val transcription = phrase.model.transcription.cleaned
                pronunciationService.recognize(filepath, transcription)
            }

            override fun onError(error: String) {
                setStoppedOrInitialState()
            }

            override fun onUserIsSpeaking(isSpeaking: Boolean) {
                presenter.presentUserIsSpeaking(isSpeaking)
            }

            override fun onUserSpeechAmplitude(amplitude: Int) {
                presenter.presentUserSpeechAmplitude(amplitude)
            }

            override fun onRecognitionStart() {
                lastFullyRecognizedIndex = null
            }
        })
    }

    private fun setPronunciationListener() {
        pronunciationService.setListener(object : PronunciationServiceType.PronunciationListener {
            override fun pronunciationOnRecognized(response: PronunciationResponse, filePath: String) {
                setState(PronunciationState.STOPPED)
                val phrase = currentPhrase ?: return
                val englishLevel = if (localStorage.isBeginnerModel) {
                    EnglishLevel.INTERMEDIATE
                } else {
                    EnglishLevel.ADVANCED
                }
                val englishLevelText = englishLevel.toString()
                if (results[phrase.model.id] == null) {
                    results[phrase.model.id] = PronunciationProgressRequestData(
                        phraseID = phrase.model.id,
                        journeyUnitId = unitId,
                        englishLevel = englishLevelText,
                    )
                }
                val sensitivity = if (localStorage.isBeginnerModel) {
                    pronunciationSettings.beginnerSensitivity
                } else {
                    pronunciationSettings.sensitivity
                }
                val processedResult = PronunciationServiceType.processRecognitionResult(
                    phrase.model.transcription.cleaned,
                    sensitivity,
                    response.charLevelsProbs,
                )
                val previousScore = phrase.processedResult?.score ?: 0f
                val score = processedResult.score
                results[phrase.model.id]?.quality = score
                results[phrase.model.id]?.englishLevel = englishLevelText
                results[phrase.model.id]?.results = response.result
                results[phrase.model.id]?.phonemesProbabilities = response.charLevelsProbs
                results[phrase.model.id]?.fluencyQuality = response.fluency
                results[phrase.model.id]?.intonationQuality = response.intonation
                results[phrase.model.id]?.charsPerSecond = response.charsPerSecond
                updateDetailsButton(processedResult)
                presenter.presentRecognitionResult(processedResult)
                presenter.presentScoreResult(score.roundToInt(), previousScore.roundToInt())
                presenter.stopVideo()
                if (currentPhraseIndex == 0 &&
                    !localStorage.getPhrasesFirstResultTooltipsShown(user.id)
                ) {
                    localStorage.setPhrasesFirstResultTooltipsShown(user.id, true)
                    presenter.presentFirstResultTooltips()
                }
                phrase.processedResult = processedResult
                if (results[phrase.model.id]?.quality == 100f) {
                    presenter.presentCongratulation((100f - previousScore).roundToInt())
                } else if (!localStorage.isBeginnerModel) {
                    resultsBelow100Count++
                    if (resultsBelow100Count >= 3 &&
                        !localStorage.getPronunciationDifficultyWizardShown(user.id)
                    ) {
                        localStorage.setPronunciationDifficultyWizardShown(user.id, true)
                        showPronunciationDifficultyWizard()
                    }
                }
                saveRecognitionResult(results[phrase.model.id]!!, filePath)
                ScheduledNotificationContentHelper.updateLastActivity(localStorage)
                val phraseProgress = results[phrase.model.id]
                if (phraseProgress != null) {
                    analyticsResults[phrase.model.text] = phraseProgress.quality.roundToInt()
                    launch(Dispatchers.IO) {
                        internalAnalytics.eventPhraseFinished(phraseProgress.quality)
                    }
                }
            }

            override fun pronunciationOnError(exception: Exception) {
                setStoppedOrInitialState()
            }
        })
    }

    private fun setActivityResult() {
        if (results.isEmpty()) return
        val averageQuality = results.values.map { it.quality }.average()
        presenter.setActivityResult(
            if (averageQuality.isNaN()) 0 else averageQuality.roundToInt(),
            analyticsResults.size,
        )
    }

    override fun toggleRecording() {
        when (state) {
            PronunciationState.STOPPED, PronunciationState.INITIAL -> startNewRecording()
            PronunciationState.RECORDING -> recognizer.stop()
            PronunciationState.RECOGNITION -> Unit
        }
    }

    override fun startRecording() {
        if (state == PronunciationState.STOPPED || state == PronunciationState.INITIAL) {
            startNewRecording()
        }
    }

    private fun startNewRecording() {
        recordedFileUploadSuccessCallback = null
        stopPlayingAllAudio()
        val phrase = currentPhrase ?: return
        setState(PronunciationState.RECORDING)
        recognizer.start(
            phrase.model.id,
            phrase.model.text,
            calculatePhraseTimeout(),
            pronunciationSettings.endOfSpeechTimeout,
            false,
        )
    }

    override fun stopCurrentRecording() {
        if (state == PronunciationState.RECORDING) {
            recognizer.stop()
        }
    }

    private fun calculatePhraseTimeout(): Long {
        val phrase = currentPhrase ?: return 0L
        val seconds = ceil(
            phrase.model.transcription.cleaned.length.toFloat() /
                pronunciationSettings.phonemesPerSecond.toFloat(),
        ).toFloat().toLong()
        return seconds * 1000L + 2000L
    }

    override fun close() {
        setActivityResult()
        stopPlayingAllAudio()
        pronunciationService.cancel()
        recognizer.destroy()
        presenter.releaseResources()
        if (networkRequestInProgress.get()) {
            closeModuleRequested.set(true)
            presenter.showLoader()
        } else {
            presenter.close()
        }
        if (analyticsResults.isNotEmpty()) {
            mixpanelAnalytics.PRONUNCIATION_CLOSED(analyticsResults, source)
        }
    }

    override fun setCurrentPhraseIndex(index: Int) {
        currentPhraseIndex = index
        stopPlayingAllAudio()
        pronunciationService.cancel()
        launch(Dispatchers.IO) {
            recognizer.cancel()
        }
        recordedFileUploadSuccessCallback = null
        setStoppedOrInitialState()
        val phrase = currentPhrase ?: return
        val audioFile = results[phrase.model.id]?.audioFile ?: ""
        if (audioFile.isEmpty()) {
            presenter.hideReplayButton()
        } else {
            presenter.presentReplayButtonPlay()
        }
        updateDetailsButton(phrase.processedResult)
        presenter.presentScrollProgress(currentPhraseIndex + 1)
        presenter.presentNextButtonText(currentPhraseIndex == phrases.size - 1)
        presenter.presentBottomButtons(currentPhraseIndex == 0)
        presenter.stopVideo()
        if (phrase.processedResult == null) {
            val coverVideo = phrase.model.coverVideo
            if (coverVideo != null && coverVideo.isNotEmpty()) {
                presenter.playVideo(coverVideo)
            } else {
                val coverImage = phrase.model.coverImage
                if (coverImage == null || coverImage.isEmpty()) {
                    presenter.playLocalVideo(index)
                }
            }
        }
        if (currentPhraseIndex == 0 && !localStorage.getPhrasesTapAndSpeakTooltipShown(user.id)) {
            localStorage.setPhrasesTapAndSpeakTooltipShown(user.id, true)
            presenter.presentTapAndSpeakTooltip()
        }
        if (currentPhraseIndex == 1 && !localStorage.getPhrasesSecondPhraseTooltipsShown(user.id)) {
            localStorage.setPhrasesSecondPhraseTooltipsShown(user.id, true)
            presenter.presentSecondPhraseTooltips(translationsEnabled)
        }
    }

    private fun setStoppedOrInitialState() {
        if (currentPhrase?.processedResult != null) {
            setState(PronunciationState.STOPPED)
        } else {
            setState(PronunciationState.INITIAL)
        }
    }

    private fun stopPlayingAllAudio() {
        presenter.stopNativeSpeakerPlayer()
        presenter.stopCongratulation()
        stopRecordedAudio()
    }

    private fun updateDetailsButton(result: ProcessedPronunciationResult?) {
        if (result == null) {
            presenter.presentDetailsButton(false, false)
        } else if (result.score == 100f) {
            presenter.presentDetailsButton(true, false)
        } else {
            presenter.presentDetailsButton(true, true)
        }
    }

    private fun showPronunciationDifficultyWizard() {
        presenter.presentTooDifficultWizard(true)
    }

    private fun saveRecognitionResult(phraseProgress: PronunciationProgressRequestData, filePath: String) {
        recordedFileUploadSuccessCallback = ::onRecordedFileUploadSuccess
        networkRequestInProgress.set(true)
        launch(Dispatchers.IO) {
            val uid = FirebaseAuth.getInstance().uid
            val destinationPath = "audio-files/$uid/pronunciation/${phraseProgress.phraseID}.wav"
            val uploadedUrl = UploadService.uploadFile(filePath, destinationPath)
            if (uploadedUrl != null) {
                phraseProgress.audioFile = uploadedUrl
                withContext(Dispatchers.Main) {
                    recordedFileUploadSuccessCallback?.invoke()
                }
                pronunciationNetworking.savePhraseProgress(phraseProgress)
                networkRequestInProgress.set(false)
                if (closeModuleRequested.get()) {
                    presenter.close()
                }
            }
        }
    }

    private fun onRecordedFileUploadSuccess() {
        presenter.presentReplayButtonPlay()
        if (currentPhraseIndex > 0 && !localStorage.getPhrasesReplayButtonTooltipShown(user.id)) {
            localStorage.setPhrasesReplayButtonTooltipShown(user.id, true)
            presenter.presentReplayButtonTooltip()
        }
    }

    override fun playRecordedAudio() {
        val phrase = currentPhrase ?: return
        presenter.stopNativeSpeakerPlayer()
        presenter.setPronunciationCardSoundsEnabled(false)
        presenter.presentReplayButtonStop()
        val audioFile = results[phrase.model.id]?.audioFile ?: ""
        val player = MediaPlayer()
        mediaPlayer = player
        player.setOnCompletionListener {
            presenter.setPronunciationCardSoundsEnabled(true)
            presenter.presentReplayButtonPlay()
        }
        mediaPlayer!!.setOnErrorListener { _, _, _ ->
            presenter.setPronunciationCardSoundsEnabled(true)
            presenter.presentReplayButtonPlay()
            false
        }
        mediaPlayer!!.setAudioAttributes(
            AudioAttributes.Builder()
                .setContentType(AudioAttributes.CONTENT_TYPE_SPEECH)
                .setUsage(AudioAttributes.USAGE_MEDIA)
                .build(),
        )
        try {
            mediaPlayer!!.setDataSource(audioFile)
            mediaPlayer!!.setOnPreparedListener { it.start() }
            mediaPlayer!!.prepareAsync()
        } catch (_: IOException) {
        }
        mixpanelAnalytics.PRONUNCIATION_RECORD_LISTENED(phrase.model.text)
    }

    override fun stopRecordedAudio() {
        var audioFile = ""
        presenter.setPronunciationCardSoundsEnabled(true)
        try {
            val player = mediaPlayer
            if (player != null && player.isPlaying) {
                mediaPlayer?.stop()
            }
            mediaPlayer?.reset()
        } catch (_: Exception) {
        } finally {
            mediaPlayer?.release()
            mediaPlayer = null
        }
        try {
            val phraseId = currentPhrase?.model?.id
            val progress = results[phraseId]
            val file = progress?.audioFile
            if (file != null) {
                audioFile = file
            }
        } catch (_: Exception) {
        }
        if (audioFile.isEmpty()) {
            presenter.hideReplayButton()
        } else {
            presenter.presentReplayButtonPlay()
        }
    }

    override fun onNativeSpeakerNormal() {
    }

    override fun onNativeSpeakerSlow() {
    }

    override fun onTranslationViewed() {
        mixpanelAnalytics.PRONUNCIATION_TRANSLATION_VIEWED(
            currentPhrase?.model?.text ?: return,
        )
    }

    override fun requestNextPhrase() {
        if (currentPhraseIndex == phrases.size - 1) {
            requestClose()
        } else {
            presenter.presentNextPhrase()
        }
    }

    override fun requestPrevPhrase() {
        if (currentPhraseIndex > 0) {
            presenter.presentPrevPhrase()
        }
    }

    override fun requestClose() {
        launch(Dispatchers.IO) {
            val averageQuality = results.values.map { it.quality }.average().toFloat()
            val qualityResult: Float? = if (averageQuality.isNaN()) {
                null
            } else {
                averageQuality / 100f
            }
            if (results.size == phrases.size) {
                internalAnalyticsV2.pronunciationFinish(
                    practiceSessionId,
                    qualityResult ?: 0f,
                )
            } else {
                val completionRate = if (phrases.isNotEmpty()) {
                    results.size.toFloat() / phrases.size
                } else {
                    0f
                }
                internalAnalyticsV2.pronunciationClose(
                    practiceSessionId,
                    completionRate,
                    qualityResult ?: 0f,
                )
            }
        }
        close()
    }

    override fun onWordClicked(word: String) {
        presenter.presentTextToSpeech(word)
    }

    override fun reportIssue() {
        presenter.presentIssueReportModal(currentPhrase?.model?.id ?: 0)
    }

    override fun requestDifficulty(isBeginnerModel: Boolean) {
        localStorage.isBeginnerModel = isBeginnerModel
        pronunciationService.setIsBeginnerModel(isBeginnerModel)
        presenter.presentDifficulty(localStorage.isBeginnerModel)
    }

    override fun requestDifficultyWizardClose() {
        presenter.presentTooDifficultWizard(false)
    }

    override fun requestNormalDifficultyWizard() {
        requestDifficultyWizardClose()
        requestDifficulty(true)
    }

    override fun requestPronunciationDetails() {
        val phrase = currentPhrase ?: return
        val phraseProgress = results[phrase.model.id]
        val phonemesProbabilities = phraseProgress?.phonemesProbabilities ?: emptyList()
        val sensitivity = if (phraseProgress?.englishLevel == EnglishLevel.INTERMEDIATE.toString()) {
            pronunciationSettings.beginnerSensitivity
        } else {
            pronunciationSettings.sensitivity
        }
        presenter.presentPronunciationDetails(
            phrase.model.text,
            phrase.model.id,
            phrase.model.transcription.cleaned,
            phonemesProbabilities,
            sensitivity,
            ArrayList(globalTranscriptionElements),
        )
    }

    override fun requestFavoritesAdd(wordsCollectionKind: WordsCollectionKind, wordsUserPackId: Int) {
        val phrase = currentPhrase ?: return
        val favoritesWordsAddedSource = when (source) {
            Source.JOURNEY -> FavoritesWordsAddedSource.JOURNEY_PRONUNCIATION
            Source.SPEAK, Source.PHRASE_PACK_LIST, Source.SEARCH_HISTORY ->
                FavoritesWordsAddedSource.SPEAK_PRONUNCIATION
            else -> FavoritesWordsAddedSource.SPEAK_EPISODE_PRONUNCIATION
        }
        presenter.presentFavoritesAdd(
            phrase.model.id,
            phrase.model.text,
            phrase.model.translation,
            favoritesWordsAddedSource,
            packId,
            episodeId,
            wordsCollectionKind,
            wordsUserPackId,
        )
    }

    override fun requestWordsCollectionSelector() {
        presenter.presentWordsCollectionSelector()
    }
}
