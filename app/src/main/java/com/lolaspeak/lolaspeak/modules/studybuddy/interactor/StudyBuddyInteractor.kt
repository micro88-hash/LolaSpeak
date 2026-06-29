package com.lolaspeak.lolaspeak.modules.studybuddy.interactor

import com.lolaspeak.lolaspeak.extensions.StringExtKt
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
import java.util.ArrayList
import java.util.Collection
import java.util.Iterator
import java.util.List
import java.util.ListIterator
import java.util.Locale
import java.util.concurrent.CancellationException
import kotlin.NoWhenBranchMatchedException
import kotlin.Unit
import kotlin.collections.CollectionsKt
import kotlin.coroutines.Continuation
import kotlin.coroutines.CoroutineContext
import kotlin.jvm.functions.Function1
import kotlin.random.Random
import kotlin.text.StringsKt
import kotlinx.coroutines.BuildersKt
import kotlinx.coroutines.BuildersKt
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.CoroutineScopeKt
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.Job
import org.json.JSONException
import org.json.JSONObject
class StudyBuddyInteractor : StudyBuddyInteractorInput, CoroutineScope {
    private var d2: ,
    private var k: ,
    private val STATE_TRANSITION_TIMEOUT_LONG: Long
    private val STATE_TRANSITION_TIMEOUT_NORMAL: Long
    private val STATE_TRANSITION_TIMEOUT_SHORT: Long
    fun getCurrentStep(): StudyBuddyStep {
        return (StudyBuddyStep) getOrNull(steps, currentStepIndex)
    }
    fun getVariantForType(list: List<StudyBuddyVoiceOver>, studyBuddyVoiceOverType: StudyBuddyVoiceOverType): StudyBuddyVoiceOverVariant {
        Object obj
        List<StudyBuddyVoiceOverVariant> phrases
        val it: Iterator<T> = list.iterator()
        while (true) {
        if (!it.hasNext()) {
        obj = null
        break
        obj = it.next()
        if (Intrinsics.areEqual(((StudyBuddyVoiceOver) obj).getPhraseType(), studyBuddyVoiceOverType.name())) {
        break
        val studyBuddyVoiceOver: StudyBuddyVoiceOver = (StudyBuddyVoiceOver) obj
        if (studyBuddyVoiceOver != null && (phrases = studyBuddyVoiceOver.getPhrases()) != null) {
        if (phrases.isEmpty()) {
        phrases = null
        if (phrases != null) {
        return (StudyBuddyVoiceOverVariant) random(phrases, Random.INSTANCE)
        return null
    }
    fun requestPermissions(): Unit {
        mixpanelAnalytics.BUDDY_OPEN()
        presenter.presentLoaderState(true)
        presenter.presentPermissionRequest()
    }
    fun onPermissionResult(granted: Boolean): Unit {
        if (granted) {
        initializeAudioRecorder()
        presenter.presentPermissionCheckSuccess()
        } else {
        presenter.close()
    }
    fun checkMediaVolume(mediaVolumeMuted: Boolean): Unit {
        if (mediaVolumeMuted) {
        presenter.presentMediaVolumeMutedAlert()
        } else {
        initialize()
    }
    fun initialize(): Unit {
        setAudioRecorderListener()
        setSimpleRecognizerListener()
        startNewPractice(true)
    }
    fun initializeAudioRecorder(): Unit {
        audioRecorderService.initialize()
    }
    fun releaseAudioRecorder(): Unit {
        audioRecorderService.release()
    }
    fun releaseSimpleRecognizer(): Unit {
        simpleRecognizer.release()
    }
    fun startNewPractice(isFirstTime: Boolean): Unit {
        presenter.presentLoaderState(true)
        launch(this, Dispatchers.getIO(), null, StudyBuddyInteractor$startNewPractice$1(this, isFirstTime, null), 2, null)
    }
    override suspend fun fetchData(): Any {
        val withContext: Any = withContext(Dispatchers.getIO(), StudyBuddyInteractor$fetchData$2(this, null), continuation)
        val withContext: return == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? withContext : Unit
    }
    override suspend fun startPractice(z: Boolean): Any {
        val withContext: Any = withContext(Dispatchers.getIO(), StudyBuddyInteractor$startPractice$2(this, z, null), continuation)
        val withContext: return == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? withContext : Unit
    }
    fun setAudioRecorderListener(): Unit {
        audioRecorderService.setListener(AudioRecorderServiceType.Callback() {             override // com.lolaspeak.lolaspeak.services.audiorecorder.AudioRecorderServiceType.Callback
        void onSlidingWindowResult(float[] floatWindow) {
        override // com.lolaspeak.lolaspeak.services.audiorecorder.AudioRecorderServiceType.Callback
        void onUserIsSpeaking(boolean isSpeaking) {
        StudyBuddyPresenterInput studyBuddyPresenterInput
        studyBuddyPresenterInput = StudyBuddyInteractor.presenter
        studyBuddyPresenterInput.presentUserIsSpeaking(isSpeaking)
        override // com.lolaspeak.lolaspeak.services.audiorecorder.AudioRecorderServiceType.Callback
        void onUserSpeechAmplitude(int amplitude) {
        StudyBuddyPresenterInput studyBuddyPresenterInput
        studyBuddyPresenterInput = StudyBuddyInteractor.presenter
        studyBuddyPresenterInput.presentUserSpeechAmplitude(amplitude)
        override // com.lolaspeak.lolaspeak.services.audiorecorder.AudioRecorderServiceType.Callback
        void onRecordingFinished() {
        SimpleRecognizerType simpleRecognizerType
        StudyBuddyPresenterInput studyBuddyPresenterInput
        StudyBuddyStep currentStep
        simpleRecognizerType = StudyBuddyInteractor.simpleRecognizer
        simpleRecognizerType.cancel()
        studyBuddyPresenterInput = StudyBuddyInteractor.presenter
        studyBuddyPresenterInput.presentRecordingFinished()
        currentStep = StudyBuddyInteractor.getCurrentStep()
        if (currentStep != null) {
        val studyBuddyInteractor: StudyBuddyInteractor = StudyBuddyInteractor.this
        if (currentStep instanceof StudyBuddyWordStep) {
        if (currentStep.getIsAnswered()) {
        return
        currentStep.setAnswered(true)
        studyBuddyInteractor.checkWordStepWhisper((StudyBuddyWordStep) currentStep)
        return
        if (currentStep instanceof StudyBuddyPhraseStep) {
        currentStep.setAnswered(true)
        studyBuddyInteractor.checkPhraseStep((StudyBuddyPhraseStep) currentStep)
        })
    }
    fun setSimpleRecognizerListener(): Unit {
        simpleRecognizer.setOnRecognitionHypothesisListener(Function1() {             override // kotlin.jvm.functions.Function1
        Object invoke(Object obj) {
        Unit simpleRecognizerListener$lambda$0
        simpleRecognizerListener$lambda$0 = StudyBuddyInteractor.setSimpleRecognizerListener$lambda$0(StudyBuddyInteractor.this, (String) obj)
        return simpleRecognizerListener$lambda$0
        })
    }
    fun checkWordStepWhisper(wordStep: StudyBuddyWordStep): Unit {
        Job launch$default
        launch$default = launch(this, Dispatchers.getIO(), null, StudyBuddyInteractor$checkWordStepWhisper$1(this, wordStep, null), 2, null)
        nextActionJob = launch$default
    }
    fun checkPhraseStep(phraseStep: StudyBuddyPhraseStep): Unit {
        Job launch$default
        launch$default = launch(this, Dispatchers.getIO(), null, StudyBuddyInteractor$checkPhraseStep$1(this, phraseStep, null), 2, null)
        nextActionJob = launch$default
    }
    fun handleIncorrectPhraseAnswer(phraseStep: StudyBuddyPhraseStep): Unit {
        Job launch$default
        phraseStep.setAnswerText(phraseStep.getPhrase().getText())
        presenter.presentAnswerIsIncorrect(lastRecognizedText, true)
        launch$default = launch(this, Dispatchers.getMain(), null, StudyBuddyInteractor$handleIncorrectPhraseAnswer$1(phraseStep, this, null), 2, null)
        nextActionJob = launch$default
    }
    fun startCurrentStep(isRepeatAfterMistake: Boolean): Unit {
        if (getCurrentStep() == null) {
        launch(this, Dispatchers.getIO(), null, StudyBuddyInteractor$startCurrentStep$1(this, null), 2, null)
        return
        isPaused = false
        val currentStep: StudyBuddyStep = getCurrentStep()
        Intrinsics.checkNotNull(currentStep)
        currentStep.setAnswered(false)
        val currentStep2: StudyBuddyStep = getCurrentStep()
        Intrinsics.checkNotNull(currentStep2)
        if (currentStep2 instanceof StudyBuddyMessageStep) {
        presenter.presentMessageStep((StudyBuddyMessageStep) currentStep2)
        } else if (currentStep2 instanceof StudyBuddyWordStep) {
        presenter.presentWordStep((StudyBuddyWordStep) currentStep2, isRepeatAfterMistake)
        } else {
        if (!(currentStep2 instanceof StudyBuddyPhraseStep)) {
        throw NoWhenBranchMatchedException()
        presenter.presentPhraseStep((StudyBuddyPhraseStep) currentStep2, isRepeatAfterMistake)
    }
    fun reportIssue(): Unit {
        requestPause()
        val currentStep: StudyBuddyStep = getCurrentStep()
        if (currentStep != null) {
        if (currentStep instanceof StudyBuddyWordStep) {
        presenter.presentIssueReportModal(Integer.valueOf(((StudyBuddyWordStep) currentStep).getWord().getId()), null)
        } else if (currentStep instanceof StudyBuddyPhraseStep) {
        presenter.presentIssueReportModal(null, Integer.valueOf(((StudyBuddyPhraseStep) currentStep).getPhrase().getId()))
        } else {
        presenter.presentIssueReportModal(null, null)
    }
    fun requestClose(): Unit {
        launch(this, Dispatchers.getIO(), null, StudyBuddyInteractor$requestClose$1(this, null), 2, null)
    }
    fun newPracticeFromReward(): Unit {
        startNewPractice(false)
    }
    fun tryAgainFromReward(): Unit {
        presenter.presentLoaderState(true)
        launch(this, Dispatchers.getIO(), null, StudyBuddyInteractor$tryAgainFromReward$1(this, null), 2, null)
    }
    fun onAudioPlaybackEnded(): Unit {
        StudyBuddyStep currentStep
        if (isPaused || (currentStep = getCurrentStep()) == null) {
        return
        if (currentStep instanceof StudyBuddyMessageStep) {
        goToNexStep()
        } else {
        if (!(currentStep instanceof StudyBuddyPhraseStep) && !(currentStep instanceof StudyBuddyWordStep)) {
        throw NoWhenBranchMatchedException()
        presenter.presentStartRecording()
        startRecording()
    }
    fun goToNexStep(): Unit {
        saveStepProgress()
        currentStepIndex++
        trackBuddyStartPhrasesEvent()
        startCurrentStep$default(this, false, 1, null)
    }
    fun saveStepProgress(): Unit {
        StudyBuddyStep studyBuddyStep
        val currentStep: StudyBuddyStep = getCurrentStep()
        if (currentStep == null) {
        return
        if (currentStep instanceof StudyBuddyWordStep) {
        val studyBuddyWordStep: StudyBuddyWordStep = (StudyBuddyWordStep) currentStep
        if (studyBuddyWordStep.getWord().getFromProgress()) {
        launch(this, Dispatchers.getIO(), null, StudyBuddyInteractor$saveStepProgress$1(this, WordsPracticeResultRequest(currentStep.getAnswerId(), 1, currentStep.getIsCorrect() ? null : 1), null), 2, null)
        return
        val z: Boolean = currentStep.getRepeatAfterError() == 0 && !currentStep.getHintViewed()
        wordSelectionAnswers.add(WordSelectionAnswer(studyBuddyWordStep.getWord().getId(), z))
        if (z && currentStep.getAnswerId() != studyBuddyWordStep.getWord().getId()) {
        wordSelectionAnswers.add(WordSelectionAnswer(currentStep.getAnswerId(), true))
        newWordsResults.add(StudyBuddyWordResult(studyBuddyWordStep.getWord().getId(), currentStep.getRepeatAfterError() + 1, currentStep.getHintViewed(), currentStep.getIsCorrect(), currentStep.getAnswerText(), currentStep.getAnswerId()))
        val list: List<StudyBuddyStep> = steps
        val listIterator: ListIterator<StudyBuddyStep> = list.listIterator(list.size())
        while (true) {
        if (!listIterator.hasPrevious()) {
        studyBuddyStep = null
        break
        studyBuddyStep = listIterator.previous()
        val studyBuddyStep2: StudyBuddyStep = studyBuddyStep
        if ((studyBuddyStep2 instanceof StudyBuddyWordStep) && !((StudyBuddyWordStep) studyBuddyStep2).getWord().getFromProgress()) {
        break
        if (Intrinsics.areEqual(currentStep, studyBuddyStep)) {
        launch(this, Dispatchers.getIO(), null, StudyBuddyInteractor$saveStepProgress$2(this, null), 2, null)
        return
        return
        if (currentStep instanceof StudyBuddyPhraseStep) {
        launch(this, Dispatchers.getIO(), null, StudyBuddyInteractor$saveStepProgress$3(this, currentStep, null), 2, null)
    }
    override suspend fun saveNewWordsResults(): Any {
        val coroutineScope: Any = CoroutineScopeKt.coroutineScope(StudyBuddyInteractor$saveNewWordsResults$2(this, null), continuation)
        val coroutineScope: return == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? coroutineScope : Unit
    }
    fun startRecording(): Unit {
        if (isPaused) {
        return
        val calculateRecognitionTimeout: Long = calculateRecognitionTimeout(getTextForRecognition())
        val currentStep: StudyBuddyStep = getCurrentStep()
        if (currentStep instanceof StudyBuddyWordStep) {
        presenter.presentRecordingAnimation()
        val studyBuddyWordStep: StudyBuddyWordStep = (StudyBuddyWordStep) currentStep
        val listOf: List = listOf(studyBuddyWordStep.getWord().getWord())
        val synonyms: List<StudyBuddySynonym> = studyBuddyWordStep.getWord().getSynonyms()
        val arrayList: ArrayList = ArrayList(collectionSizeOrDefault(synonyms, 10))
        val it: Iterator<T> = synonyms.iterator()
        while (it.hasNext()) {
        arrayList.add(((StudyBuddySynonym) it.next()).getWord())
        simpleRecognizer.start(plus((Collection) listOf, (Iterable) arrayList))
        audioRecorderService.start(studyBuddyConfig.getStartTimeWord(), studyBuddyConfig.getEndTimeWord(), calculateRecognitionTimeout)
        return
        if (currentStep instanceof StudyBuddyPhraseStep) {
        presenter.presentRecordingAnimation()
        audioRecorderService.start(studyBuddyConfig.getStartTimePhrase(), studyBuddyConfig.getEndTimePhrase(), calculateRecognitionTimeout)
    }
    fun requestToRepeatTask(): Unit {
        Job launch$default
        val currentStep: StudyBuddyStep = getCurrentStep()
        if (currentStep != null) {
        currentStep.setRepeatAfterError(currentStep.getRepeatAfterError() + 1)
        launch$default = launch(this, Dispatchers.getMain(), null, StudyBuddyInteractor$requestToRepeatTask$1$1(this, null), 2, null)
        nextActionJob = launch$default
    }
    fun requestPause(): Unit {
        val currentStep: StudyBuddyStep = getCurrentStep()
        if (currentStep != null) {
        isPaused = true
        val job: Job = nextActionJob
        if (job != null) {
        Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null)
        nextActionJob = null
        audioRecorderService.cancel()
        simpleRecognizer.cancel()
        presenter.presentTaskAudioStop()
        presenter.presentRecordingFinished()
        if (currentStep instanceof StudyBuddyMessageStep) {
        presenter.presentMessageStepPause()
        } else if (currentStep instanceof StudyBuddyWordStep) {
        presenter.presentWordStepPause((StudyBuddyWordStep) currentStep)
        } else {
        if (!(currentStep instanceof StudyBuddyPhraseStep)) {
        throw NoWhenBranchMatchedException()
        presenter.presentPhraseStepPause((StudyBuddyPhraseStep) currentStep)
    }
    fun requestResume(): Unit {
        val currentStep: StudyBuddyStep = getCurrentStep()
        if (currentStep != null) {
        if (currentStep.getIsAnswered()) {
        if (currentStep.getIsCorrect()) {
        goToNexStep()
        return
        } else if (currentStep.getRepeatAfterError() < 1) {
        currentStep.setRepeatAfterError(currentStep.getRepeatAfterError() + 1)
        startCurrentStep$default(this, false, 1, null)
        return
        } else {
        goToNexStep()
        return
        if (currentStep instanceof StudyBuddyMessageStep) {
        goToNexStep()
        } else {
        startCurrentStep$default(this, false, 1, null)
    }
    fun requestHint(): Unit {
        String str
        requestPause()
        requestHintAudio()
        val currentStep: StudyBuddyStep = getCurrentStep()
        if (currentStep != null) {
        val z: Boolean = currentStep instanceof StudyBuddyWordStep
        if (z) {
        mixpanelAnalytics.BUDDY_HINT(StudyBuddyTaskKind.WORDS)
        str = ((StudyBuddyWordStep) currentStep).getWord().getWord()
        } else if (currentStep instanceof StudyBuddyPhraseStep) {
        mixpanelAnalytics.BUDDY_HINT(StudyBuddyTaskKind.PHRASES)
        str = ((StudyBuddyPhraseStep) currentStep).getPhrase().getText()
        } else {
        str = null
        if (str != null) {
        val favoritesAvailable: Boolean = z ? ((StudyBuddyWordStep) currentStep).getFavoritesAvailable() : true
        currentStep.setHintViewed(true)
        presenter.presentHint(str, favoritesAvailable)
    }
    fun requestHintAudio(): Unit {
        String audio
        val currentStep: StudyBuddyStep = getCurrentStep()
        if (currentStep != null) {
        if (currentStep instanceof StudyBuddyWordStep) {
        audio = ((StudyBuddyWordStep) currentStep).getWord().getVoiceOver()
        } else {
        audio = currentStep instanceof StudyBuddyPhraseStep ? ((StudyBuddyPhraseStep) currentStep).getPhrase().getAudio() : null
        if (audio != null) {
        presenter.presentHintAudio(audio)
    }
    fun requestWordsCollectionSelector(): Unit {
        presenter.presentWordsCollectionSelector()
    }
    fun requestFavoritesAdd(wordsCollectionKind: WordsCollectionKind, wordsUserPackId: Int): Unit {
        val currentStep: StudyBuddyStep = getCurrentStep()
        if (currentStep != null) {
        if (currentStep instanceof StudyBuddyWordStep) {
        launch(this, Dispatchers.getIO(), null, StudyBuddyInteractor$requestFavoritesAdd$1$1(wordsCollectionKind, this, currentStep, wordsUserPackId, null), 2, null)
        } else if (currentStep instanceof StudyBuddyPhraseStep) {
        presenter.presentFavoritesScreen(((StudyBuddyPhraseStep) currentStep).getPhrase().getText(), wordsCollectionKind, wordsUserPackId)
    }
    fun requestMistakeDetails(): Unit {
        /*
        r12 = this
        val r0: Boolean = r12.isPaused
        if (r0 != 0) goto L7
        r12.requestPause()
        L7:
        val r0: StudyBuddyStep = r12.getCurrentStep()
        if (r0 == 0) goto La3
        val r0: MixpanelAnalyticsInput = r12.mixpanelAnalytics
        r0.BUDDY_MISTAKE_DETAILS()
        val r0: StudyBuddyStep = r12.getCurrentStep()
        kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
        val r1: Boolean = r0 instanceof com.lolaspeak.lolaspeak.modules.studybuddy.model.StudyBuddyWordStep
        val r2: String = ""
        if (r1 == 0) goto L30
        r3 = r0
        val r3: StudyBuddyWordStep = (com.lolaspeak.lolaspeak.modules.studybuddy.model.StudyBuddyWordStep) r3
        val r3: StudyBuddyWord = r3.getWord()
        val r3: StudyBuddyLocalized = r3.getLocalized()
        val r3: String = r3.getText()
        L2e:
        r5 = r3
        goto L45
        L30:
        val r3: Boolean = r0 instanceof com.lolaspeak.lolaspeak.modules.studybuddy.model.StudyBuddyPhraseStep
        if (r3 == 0) goto L44
        r3 = r0
        val r3: StudyBuddyPhraseStep = (com.lolaspeak.lolaspeak.modules.studybuddy.model.StudyBuddyPhraseStep) r3
        val r3: StudyBuddyPhrase = r3.getPhrase()
        val r3: StudyBuddyLocalized = r3.getLocalized()
        val r3: String = r3.getText()
        goto L2e
        L44:
        r5 = r2
        L45:
        if (r1 == 0) goto L53
        val r0: StudyBuddyWordStep = (com.lolaspeak.lolaspeak.modules.studybuddy.model.StudyBuddyWordStep) r0
        val r0: StudyBuddyWord = r0.getWord()
        val r2: String = r0.getWord()
        L51:
        r6 = r2
        goto L62
        L53:
        val r1: Boolean = r0 instanceof com.lolaspeak.lolaspeak.modules.studybuddy.model.StudyBuddyPhraseStep
        if (r1 == 0) goto L51
        val r0: StudyBuddyPhraseStep = (com.lolaspeak.lolaspeak.modules.studybuddy.model.StudyBuddyPhraseStep) r0
        val r0: StudyBuddyPhrase = r0.getPhrase()
        val r2: String = r0.getText()
        goto L51
        L62:
        val r0: GrammarResult = r12.lastGrammarResult
        if (r0 == 0) goto L91
        kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
        val r1: Float = r0.getSimilarity()
        val r2: StudyBuddyConfig = r12.studyBuddyConfig
        val r2: Float = r2.getSimilaritySensitivity()
        val r1: Int = (r1 > r2 ? 1 : (r1 == r2 ? 0 : -1))
        if (r1 >= 0) goto L79
        r1 = 1
        goto L7a
        L79:
        r1 = 0
        L7a:
        r11 = r1
        val r4: StudyBuddyPresenterInput = r12.presenter
        val r7: String = r12.lastRecognizedText
        val r8: String = r0.getCorrectedSentence()
        val r12: String = r12.lastRecognizedText
        val r9: List = r0.getMistakeIndices(r12)
        val r10: List = r0.getImprovedIndices()
        r4.presentMistakeDetails(r5, r6, r7, r8, r9, r10, r11)
        return
        L91:
        val r4: StudyBuddyPresenterInput = r12.presenter
        val r7: String = r12.lastRecognizedText
        val r9: List = kotlin.collections.emptyList()
        val r10: List = kotlin.collections.emptyList()
        r11 = 1
        val r8: String = ""
        r4.presentMistakeDetails(r5, r6, r7, r8, r9, r10, r11)
        La3:
        return
        */
        throw UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.modules.studybuddy.interactor.StudyBuddyInteractor.requestMistakeDetails():void")
    }
    fun requestSkip(): Unit {
        val currentStep: StudyBuddyStep = getCurrentStep()
        if (currentStep != null) {
        currentStep.setSkipped(true)
        goToNexStep()
    }
    fun trackCloseEvent(): Unit {
        mixpanelAnalytics.BUDDY_CLOSE()
    }
    fun trackPauseEvent(): Unit {
        StudyBuddyTaskKind studyBuddyTaskKind
        val currentStep: StudyBuddyStep = getCurrentStep()
        if (currentStep instanceof StudyBuddyPhraseStep) {
        studyBuddyTaskKind = StudyBuddyTaskKind.PHRASES
        } else {
        studyBuddyTaskKind = currentStep instanceof StudyBuddyWordStep ? StudyBuddyTaskKind.WORDS : null
        if (studyBuddyTaskKind != null) {
        mixpanelAnalytics.BUDDY_PAUSE(studyBuddyTaskKind)
    }
    fun trackBuddyStartPhrasesEvent(): Unit {
        Object obj
        val currentStep: StudyBuddyStep = getCurrentStep()
        if (currentStep != null && (currentStep instanceof StudyBuddyPhraseStep)) {
        val it: Iterator<T> = steps.iterator()
        while (true) {
        if (!it.hasNext()) {
        obj = null
        break
        } else {
        obj = it.next()
        if (((StudyBuddyStep) obj) instanceof StudyBuddyPhraseStep) {
        break
        if (Intrinsics.areEqual(currentStep, (StudyBuddyStep) obj)) {
        mixpanelAnalytics.BUDDY_START_PHRASES()
    }
    fun sendWordAddedEvent(word: String): Unit {
        try {
        val jSONObject: JSONObject = JSONObject()
        jSONObject.put("source", FavoritesWordsAddedSource.BUDDY)
        jSONObject.put("word", word)
        mixpanelAnalytics.FAVORITES_WORDS_ADDED(jSONObject)
        } catch (JSONException unused) {
    }
    fun getTextForRecognition(): String {
        val currentStep: StudyBuddyStep = getCurrentStep()
        val currentStep: return == null ? "" : currentStep instanceof StudyBuddyWordStep ? ((StudyBuddyWordStep) currentStep).getWord().getWord() : currentStep instanceof StudyBuddyPhraseStep ? ((StudyBuddyPhraseStep) currentStep).getPhrase().getText() : ""
    }
    fun calculateRecognitionTimeout(text: String): Long {
        return (((long) Math.ceil(text.length() / studyBuddyConfig.getPhonemesPerSecond())) * 1000) + studyBuddyConfig.getAdditionalTime()
    }
}
