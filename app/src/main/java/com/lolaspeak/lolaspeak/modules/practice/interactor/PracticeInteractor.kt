package com.lolaspeak.lolaspeak.modules.practice.interactor

import android.util.Log
import androidx.core.app.NotificationCompat
import com.danikula.videocache.HttpProxyCacheServer
import com.google.android.gms.measurement.api.AppMeasurementSdk
import com.lolaspeak.lolaspeak.extensions.StringExtKt
import com.lolaspeak.lolaspeak.modules.favoritesadd.model.FavoritesWordsAddedSource
import com.lolaspeak.lolaspeak.modules.firstlaunch.model.EnglishLevel
import com.lolaspeak.lolaspeak.modules.languages.helpers.UserLanguageHelper
import com.lolaspeak.lolaspeak.modules.practice.model.PracticeMode
import com.lolaspeak.lolaspeak.modules.practice.model.PracticeState
import com.lolaspeak.lolaspeak.modules.practice.networking.PracticeNetworkingInput
import com.lolaspeak.lolaspeak.modules.practice.presenter.PracticePresenterInput
import com.lolaspeak.lolaspeak.modules.practice.services.ShuffleRandomizer
import com.lolaspeak.lolaspeak.modules.practice.services.SubtitlesService
import com.lolaspeak.lolaspeak.modules.words.model.WordsCollectionKind
import com.lolaspeak.lolaspeak.networking.model.common.AlignedTextItem
import com.lolaspeak.lolaspeak.networking.model.practice.EpisodeData
import com.lolaspeak.lolaspeak.networking.model.practice.SegmentData
import com.lolaspeak.lolaspeak.networking.model.practice.SegmentProgress
import com.lolaspeak.lolaspeak.networking.model.practice.SegmentPronunciationData
import com.lolaspeak.lolaspeak.networking.model.practice.WordIndex
import com.lolaspeak.lolaspeak.networking.model.pronunciation.PronunciationProgressRequestData
import com.lolaspeak.lolaspeak.notifications.ScheduledNotificationContentHelper
import com.lolaspeak.lolaspeak.services.analytics.internal.InternalAnalyticsInput
import com.lolaspeak.lolaspeak.services.analytics.internal_v2.InternalAnalyticsV2Input
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.MixpanelAnalyticsInput
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.model.PermissionsResult
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.model.PermissionsType
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.model.Source
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.model.TrainingSetting
import com.lolaspeak.lolaspeak.services.localstorage.LocalStorageInput
import com.lolaspeak.lolaspeak.services.pronunciation.PronunciationServiceType
import com.lolaspeak.lolaspeak.services.pronunciation.model.PronunciationResponse
import com.lolaspeak.lolaspeak.services.recognizer.RecognizerInput
import com.lolaspeak.lolaspeak.services.remoteconfig.RemoteConfigServiceInput
import com.lolaspeak.lolaspeak.services.remoteconfig.model.PronunciationSettings
import com.lolaspeak.lolaspeak.services.remoteconfig.model.VideoPracticeWizardSpeedSettings
import com.lolaspeak.lolaspeak.services.user.User
import com.lolaspeak.lolaspeak.services.user.UserInput
import io.sentry.Sentry
import io.sentry.SentryBaseEvent
import io.sentry.rrweb.RRWebVideoEvent
import java.util.ArrayList
import java.util.HashMap
import java.util.Iterator
import java.util.List
import java.util.ListIterator
import java.util.UUID
import kotlin.NoWhenBranchMatchedException
import kotlin.collections.CollectionsKt
import kotlin.coroutines.CoroutineContext
import kotlin.math.MathKt
import kotlin.random.Random
import kotlin.text.Regex
import kotlin.text.StringsKt
import kotlinx.coroutines.BuildersKt
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.CoroutineScopeKt
import kotlinx.coroutines.Dispatchers
class PracticeInteractor : PracticeInteractorInput, CoroutineScope {
    private var d2: ,
    private var k: ,
    private val TAG: String
    private val WIZARD_ID_PRESS_TO_SPEAK: String
    private val WIZARD_ID_SUBTITLES_SETTINGS_HOLLYWOOD: String
    fun requestInitialPracticeMode(): Unit {
        EpisodeData episodeData
        if (useReadAndSpeakMode || ((episodeData = episode) != null && episodeData.getReadAndSpeakOnly())) {
        currentPracticeMode = PracticeMode.READ_SPEAK
        shuffleMode = false
        presenter.presentModesSetting(false)
        } else {
        val currentPracticeMode: PracticeMode = localStorage.getCurrentPracticeMode()
        Intrinsics.checkNotNullExpressionValue(currentPracticeMode, "getCurrentPracticeMode(...)")
        currentPracticeMode = currentPracticeMode
        shuffleMode = localStorage.getShufflePracticeMode()
        presenter.presentCurrentMode(currentPracticeMode)
        presenter.presentShuffleMode(shuffleMode)
    }
    fun setPracticeMode(mode: PracticeMode): Unit {
        if (mode == currentPracticeMode) {
        return
        currentPracticeMode = mode
        localStorage.setCurrentPracticeMode(mode)
        subtitlesService.setMode(currentPracticeMode)
        presenter.presentCurrentMode(currentPracticeMode)
        if (currentPracticeState == PracticeState.RECOGNITION) {
        requestPause()
        val mixpanelAnalyticsInput: MixpanelAnalyticsInput = mixpanelAnalytics
        val episodeData: EpisodeData = episode
        val name: String = episodeData != null ? episodeData.getName() : null
        val episodeData2: EpisodeData = episode
        mixpanelAnalyticsInput.EPISODE_TRAINING_SETTING(name, episodeData2 != null ? episodeData2.getCourseTitle() : null, currentIndex, getTrainingSetting())
    }
    fun requestPause(): Unit {
        PracticeState practiceState
        val i: Int = WhenMappings.$EnumSwitchMapping$0[currentPracticeState.ordinal()]
        if (i == 1) {
        practiceState = PracticeState.PAUSED
        } else if (i != 2) {
        return
        } else {
        practiceState = PracticeState.WAITING_FOR_RECOGNITION
        currentPracticeState = practiceState
        recognizer.stop()
        presenter.presentCurrentState(currentPracticeState, currentPracticeMode)
        if (currentSegmentTime > 0) {
        seekVideoTo(getCurrentSegmentStartTime())
    }
    fun requestPlay(): Unit {
        if (currentPracticeState != PracticeState.WAITING_FOR_RECOGNITION) {
        val practiceState: PracticeState = PracticeState.PLAYING
        currentPracticeState = practiceState
        presenter.presentCurrentState(practiceState, currentPracticeMode)
    }
    fun destroyServices(): Unit {
        recognizer.destroy()
        presenter.destroy()
    }
    fun setActivityPaused(): Unit {
        requestPause()
    }
    fun setActivityStop(): Unit {
        destroyServices()
    }
    fun requestRecognition(): Unit {
        val i: Int = currentIndex
        if (i < 0 || episode == null) {
        return
        recognizedPhrases.remove(Integer.valueOf(i))
        presenter.presentRecognitionPhrase(ArrayList(), ArrayList())
        val episodeData: EpisodeData = episode
        Intrinsics.checkNotNull(episodeData)
        val segmentData: SegmentData = episodeData.getTimeline().get(currentIndex)
        currentPracticeState = PracticeState.RECOGNITION
        val num: Integer = needToSeekTo
        if (num != null) {
        val practicePresenterInput: PracticePresenterInput = presenter
        Intrinsics.checkNotNull(num)
        practicePresenterInput.seekVideoTo(num.intValue())
        needToSeekTo = null
        val i2: Int = lastRecognitionSegmentIndex
        val i3: Int = currentIndex
        if (i2 != i3) {
        lastRecognitionSegmentIndex = i3
        numberOfAttempts = 0
        recognizer.start(segmentData.getId() + "-" + currentIndex, currentIndex, rateIsSlower, segmentData.getSubtitlesSource())
        presenter.presentCurrentState(currentPracticeState, currentPracticeMode)
        presenter.presentPressToSpeakWizard(false)
    }
    fun requestRewindForward(): Unit {
        int startTime
        val episodeData: EpisodeData = episode
        if (episodeData == null || currentPracticeState == PracticeState.RECOGNITION || currentPracticeState == PracticeState.WAITING_FOR_RECOGNITION) {
        return
        if (currentIndex >= episodeData.getTimeline().size() - 1) {
        startTime = ((int) episodeData.getDuration()) * 1000
        } else {
        startTime = episodeData.getTimeline().get(currentIndex + 1).getStartTime()
        recognizer.stop()
        seeking = true
        currentPracticeState = PracticeState.PLAYING
        seekVideoTo(startTime)
        presenter.presentCurrentState(currentPracticeState, currentPracticeMode)
    }
    fun requestRewindBackward(): Unit {
        int i
        SegmentData segmentData
        val episodeData: EpisodeData = episode
        if (episodeData == null) {
        return
        val z: Boolean = false
        if (currentIndex >= 0) {
        if (((currentPracticeState == PracticeState.PAUSED || currentPracticeState == PracticeState.WAITING_FOR_RECOGNITION) || currentSegmentTime <= 1000) && currentIndex > 0) {
        segmentData = (SegmentData) getOrNull(episodeData.getTimeline(), currentIndex - 1)
        wasNotRecognized = false
        numberOfAttempts = 0
        z = true
        } else {
        segmentData = (SegmentData) getOrNull(episodeData.getTimeline(), currentIndex)
        if (segmentData != null) {
        i = segmentData.getStartTime()
        } else {
        requestLeavingEpisode()
        return
        } else {
        i = 0
        recognizer.stop()
        wasRewind = !z
        seeking = true
        currentPracticeState = PracticeState.PLAYING
        seekVideoTo(i)
        presenter.presentCurrentState(currentPracticeState, currentPracticeMode)
        recognizedPhrases.remove(Integer.valueOf(currentIndex))
        presenter.presentRecognitionPhrase(ArrayList(), ArrayList())
    }
    fun requestUpdateSpeed(): Unit {
        val z: Boolean = !rateIsSlower
        rateIsSlower = z
        presenter.presentRateState(z)
        if (currentPracticeState == PracticeState.RECOGNITION) {
        requestPause()
        if (rateIsSlower) {
        val mixpanelAnalyticsInput: MixpanelAnalyticsInput = mixpanelAnalytics
        val episodeData: EpisodeData = episode
        val courseTitle: String = episodeData != null ? episodeData.getCourseTitle() : null
        val episodeData2: EpisodeData = episode
        mixpanelAnalyticsInput.EPISODE_VIDEO_SPEED_CHANGED(courseTitle, episodeData2 != null ? episodeData2.getName() : null, currentIndex, 0.75f)
        return
        val mixpanelAnalyticsInput2: MixpanelAnalyticsInput = mixpanelAnalytics
        val episodeData3: EpisodeData = episode
        val courseTitle2: String = episodeData3 != null ? episodeData3.getCourseTitle() : null
        val episodeData4: EpisodeData = episode
        mixpanelAnalyticsInput2.EPISODE_VIDEO_SPEED_CHANGED(courseTitle2, episodeData4 != null ? episodeData4.getName() : null, currentIndex, 1.0f)
    }
    fun requestPlayAudio(): Unit {
        if (currentPracticeState == PracticeState.WAITING_FOR_RECOGNITION) {
        presenter.playAudio(currentIndex)
    }
    fun requestPauseAudio(): Unit {
        if (currentPracticeState == PracticeState.WAITING_FOR_RECOGNITION) {
        presenter.pauseAudio()
    }
    fun setProgressAudio(milliseconds: Int, duration: Int): Unit {
        presenter.presentAudioProgress((int) Math.ceil((milliseconds * 100) / duration))
    }
    fun requestToggleSettingMenu(): Unit {
        val z: Boolean = settingMenuOpened
        settingMenuOpened = !z
        if (!z) {
        requestPause()
        val mixpanelAnalyticsInput: MixpanelAnalyticsInput = mixpanelAnalytics
        val episodeData: EpisodeData = episode
        val courseTitle: String = episodeData != null ? episodeData.getCourseTitle() : null
        val episodeData2: EpisodeData = episode
        mixpanelAnalyticsInput.EPISODE_VIDEO_SETTING_OPENED(courseTitle, episodeData2 != null ? episodeData2.getName() : null)
        presenter.presentSettingMenu(settingMenuOpened, subtitlesService.isTranslationSubtitlesEnabled(), subtitlesService.isSubtitlesEnabled(), !Intrinsics.areEqual(localStorage.getCurrentLanguage(), UserLanguageHelper.ENG_LANG_CODE))
    }
    fun notifySettingMenuDismissed(): Unit {
        settingMenuOpened = false
    }
    fun requestToggleCloseMenu(): Unit {
        val z: Boolean = closeMenuOpened
        closeMenuOpened = !z
        if (!z) {
        requestPause()
        presenter.presentCloseMenu(closeMenuOpened)
    }
    fun requestLeavingEpisode(): Unit {
        launch(this, Dispatchers.getIO(), null, PracticeInteractor$requestLeavingEpisode$1(this, null), 2, null)
        presenter.leaveEpisode()
    }
    fun switchTranslations(active: Boolean): Unit {
        localStorage.setTranslationsEnabled(active)
        subtitlesService.setTranslationSubtitlesEnabledSetting(active)
    }
    fun switchPhrases(active: Boolean): Unit {
        localStorage.setSubtitlesEnabled(active)
        subtitlesService.setActorSubtitlesEnabledSetting(active)
    }
    fun setVideoCompleted(): Unit {
        if (activitySource == Source.DEEP_LINK) {
        presenter.leaveEpisode()
        return
        val quality: Float = getQuality()
        presenter.presentActivityResult(MathKt.roundToInt(quality))
        openRewardScreen(quality)
        val mixpanelAnalyticsInput: MixpanelAnalyticsInput = mixpanelAnalytics
        val episodeData: EpisodeData = episode
        val name: String = episodeData != null ? episodeData.getName() : null
        val episodeData2: EpisodeData = episode
        mixpanelAnalyticsInput.EPISODE_FINISH(name, episodeData2 != null ? episodeData2.getCourseTitle() : null, nonePauseMode, MathKt.roundToInt(quality), activitySource)
        launch(this, Dispatchers.getIO(), null, PracticeInteractor$setVideoCompleted$1(this, quality, null), 2, null)
        ScheduledNotificationContentHelper.INSTANCE.updateLastActivity(localStorage)
    }
    fun backToEpisodeInfo(): Unit {
        presenter.backToEpisodeInfo()
    }
    fun notifySeekingCompleted(): Unit {
        seeking = false
    }
    fun notifyModeSettingOpened(): Unit {
        val mixpanelAnalyticsInput: MixpanelAnalyticsInput = mixpanelAnalytics
        val episodeData: EpisodeData = episode
        val courseTitle: String = episodeData != null ? episodeData.getCourseTitle() : null
        val episodeData2: EpisodeData = episode
        mixpanelAnalyticsInput.EPISODE_TRAINING_SETTING_OPENED(courseTitle, episodeData2 != null ? episodeData2.getName() : null)
    }
    fun requestRepeat(): Unit {
        presenter.presentRepeat()
    }
    fun onWordClicked(word: String): Unit {
        presenter.presentTextToSpeech(word)
    }
    fun requestWizardClose(): Unit {
        presenter.presentTooFastWizard(false)
        requestPlay()
    }
    fun requestWizardSlowSpeed(): Unit {
        requestUpdateSpeed()
        requestWizardClose()
    }
    fun reportIssue(): Unit {
        requestToggleSettingMenu()
        val practicePresenterInput: PracticePresenterInput = presenter
        val episodeData: EpisodeData = episode
        practicePresenterInput.presentIssueReportModal(episodeData != null ? episodeData.getId() : -1)
    }
    fun requestAddToFavorites(wordsCollectionKind: WordsCollectionKind, wordsUserPackId: Int): Unit {
        FavoritesWordsAddedSource favoritesWordsAddedSource
        val episodeData: EpisodeData = episode
        if (episodeData == null) {
        return
        val segmentData: SegmentData = episodeData.getTimeline().get(currentIndex)
        if (segmentData.getPronunciation() != null) {
        needToSeekTo = Integer.valueOf(segmentData.getStartTime())
        if (activitySource == Source.JOURNEY) {
        favoritesWordsAddedSource = FavoritesWordsAddedSource.JOURNEY_EPISODE
        } else {
        favoritesWordsAddedSource = FavoritesWordsAddedSource.SPEAK_EPISODE
        val favoritesWordsAddedSource2: FavoritesWordsAddedSource = favoritesWordsAddedSource
        val practicePresenterInput: PracticePresenterInput = presenter
        val id: Int = segmentData.getPronunciation().getId()
        val subtitlesSource: String = segmentData.getSubtitlesSource()
        val subtitlesTarget: String = segmentData.getSubtitlesTarget()
        val id2: Int = episodeData.getId()
        val courseTitle: String = episodeData.getCourseTitle()
        if (courseTitle == null) {
        courseTitle = ""
        practicePresenterInput.presentFavoritesScreen(id, subtitlesSource, subtitlesTarget, favoritesWordsAddedSource2, id2, courseTitle, wordsCollectionKind, wordsUserPackId)
    }
    fun favoritesClosed(): Unit {
        val num: Integer = needToSeekTo
        if (num != null) {
        Intrinsics.checkNotNull(num)
        val findSegmentIndex: Int = findSegmentIndex(num.intValue())
        val practicePresenterInput: PracticePresenterInput = presenter
        val num2: Integer = needToSeekTo
        Intrinsics.checkNotNull(num2)
        practicePresenterInput.seekVideoTo(num2.intValue())
        needToSeekTo = null
        val episodeData: EpisodeData = episode
        if (episodeData == null || episodeData.getTimeline().get(findSegmentIndex).getRecognition()) {
        return
        requestPlay()
    }
    fun trackMicrophonePermissionsResult(permissionsResult: PermissionsResult): Unit {
        mixpanelAnalytics.APPLICATION_PERMISSIONS(Source.EPISODE, PermissionsType.MICROPHONE, permissionsResult)
    }
    fun requestWordsCollectionSelector(): Unit {
        val episodeData: EpisodeData = episode
        if (episodeData == null) {
        return
        val segmentData: SegmentData = episodeData.getTimeline().get(currentIndex)
        if (segmentData.getPronunciation() != null) {
        needToSeekTo = Integer.valueOf(segmentData.getStartTime())
        presenter.presentWordsCollectionSelector()
    }
    fun toggleShuffleMode(): Unit {
        val z: Boolean = !shuffleMode
        shuffleMode = z
        Log.d("toggleShuffleMode", StringBuilder().append(z).toString())
        localStorage.setShufflePracticeMode(shuffleMode)
        presenter.presentCurrentMode(currentPracticeMode)
        presenter.presentShuffleMode(shuffleMode)
        if (shuffleMode) {
        val mixpanelAnalyticsInput: MixpanelAnalyticsInput = mixpanelAnalytics
        val episodeData: EpisodeData = episode
        val name: String = episodeData != null ? episodeData.getName() : null
        val episodeData2: EpisodeData = episode
        mixpanelAnalyticsInput.EPISODE_TRAINING_SETTING(name, episodeData2 != null ? episodeData2.getCourseTitle() : null, currentIndex, TrainingSetting.SHUFFLE_MODE)
    }
    fun openRewardScreen(quality: Float): Unit {
        int courseEpisodesOscarFinishedCount
        val episodeData: EpisodeData = episode
        if (episodeData == null) {
        return
        val f: Float = 0.0f
        val f2: Float = 0.0f
        val f3: Float = 0.0f
        for (PronunciationProgressRequestData pronunciationProgressRequestData : phrasesResults.values()) {
        Intrinsics.checkNotNullExpressionValue(pronunciationProgressRequestData, "next(...)")
        val pronunciationProgressRequestData2: PronunciationProgressRequestData = pronunciationProgressRequestData
        f += pronunciationProgressRequestData2.getQuality()
        f2 += pronunciationProgressRequestData2.getFluencyQuality()
        f3 += pronunciationProgressRequestData2.getIntonationQuality()
        if (!phrasesResults.isEmpty()) {
        f /= phrasesResults.size()
        f2 /= phrasesResults.size()
        f3 /= phrasesResults.size()
        if (nonePauseMode && quality >= 80.0f && episodeData.getLastOscarQuality() == null) {
        courseEpisodesOscarFinishedCount = episodeData.getCourseEpisodesOscarFinishedCount() + 1
        } else {
        courseEpisodesOscarFinishedCount = episodeData.getCourseEpisodesOscarFinishedCount()
        presenter.presentRewardActivity(episodeData.getId(), episodeData.getName(), MathKt.roundToInt(quality), nonePauseMode, improveEpisodesPronunciation, episodeData.getCourseEpisodesCount(), courseEpisodesOscarFinishedCount, episodeData.getCourseTitle(), Float.isNaN(f) ? 0 : MathKt.roundToInt(f), Float.isNaN(f2) ? 0 : MathKt.roundToInt(f2), Float.isNaN(f3) ? 0 : MathKt.roundToInt(f3))
    }
    fun seekVideoTo(milliseconds: Int): Unit {
        seeking = true
        presenter.seekVideoTo(milliseconds)
        presenter.presentRecognitionPhrase(ArrayList(), subtitlesService.getVisibleSubtitles().hiddenIndexes)
    }
    fun setRecognizerListener(): Unit {
        recognizer.setListener(RecognizerInput.Callback() {             override // com.lolaspeak.lolaspeak.services.recognizer.RecognizerInput.Callback
        void onFinalResult(int index, String hypothesis) {
        override // com.lolaspeak.lolaspeak.services.recognizer.RecognizerInput.Callback
        void onUserSpeechAmplitude(int amplitude) {
        override // com.lolaspeak.lolaspeak.services.recognizer.RecognizerInput.Callback
        void onRecognized(int index, String hypothesis) {
        int i
        boolean z
        EpisodeData episodeData
        EpisodeData episodeData2
        List list
        Object obj
        HashMap hashMap
        int i2
        boolean z2
        PracticePresenterInput practicePresenterInput
        SubtitlesService subtitlesService
        List emptyList
        boolean z3
        boolean z4
        VideoPracticeWizardSpeedSettings videoPracticeWizardSpeedSettings
        VideoPracticeWizardSpeedSettings videoPracticeWizardSpeedSettings2
        LocalStorageInput localStorageInput
        UserInput userInput
        List list2
        i = PracticeInteractor.currentIndex
        z = PracticeInteractor.seeking
        Log.d("onRecognized", hypothesis + " - " + index + " - " + i + " - " + z)
        if (index >= 0) {
        episodeData = PracticeInteractor.episode
        if (episodeData != null) {
        episodeData2 = PracticeInteractor.episode
        Intrinsics.checkNotNull(episodeData2)
        val segmentData: SegmentData = episodeData2.getTimeline().get(index)
        list = PracticeInteractor.segmentProgressList
        val it: Iterator = list.iterator()
        while (true) {
        if (!it.hasNext()) {
        obj = null
        break
        } else {
        obj = it.next()
        if (((SegmentProgress) obj).getSegmentId() == segmentData.getId()) {
        break
        val segmentProgress: SegmentProgress = (SegmentProgress) obj
        if (segmentProgress == null) {
        list2 = PracticeInteractor.segmentProgressList
        list2.add(SegmentProgress(segmentData.getId(), null, hypothesis, 0.0f))
        } else {
        segmentProgress.setRecognizedText(hypothesis)
        hashMap = PracticeInteractor.recognizedPhrases
        hashMap.put(Integer.valueOf(index), hypothesis)
        i2 = PracticeInteractor.currentIndex
        if (i2 == index) {
        z2 = PracticeInteractor.seeking
        if (!z2) {
        List<WordIndex> recognizedWordsIndices$default = StringExtKt.getRecognizedWordsIndices$default(segmentData.getSubtitlesSource(), hypothesis, null, 2, null)
        practicePresenterInput = PracticeInteractor.presenter
        subtitlesService = PracticeInteractor.subtitlesService
        practicePresenterInput.presentRecognitionPhrase(recognizedWordsIndices$default, subtitlesService.getVisibleSubtitles().hiddenIndexes)
        val split: List<String> = Regex(" ").split(segmentData.getSubtitlesSource(), 0)
        if (!split.isEmpty()) {
        val listIterator: ListIterator<String> = split.listIterator(split.size())
        while (listIterator.hasPrevious()) {
        if (listIterator.previous().length() != 0) {
        emptyList = take(split, listIterator.nextIndex() + 1)
        break
        emptyList = emptyList()
        val strArr: Array<String> = (String[]) emptyList.toArray(String[0])
        if (recognizedWordsIndices$default.size() == strArr.length) {
        PracticeInteractor.congratulate()
        PracticeInteractor.lastWordWasNotRecognized = false
        } else {
        z3 = PracticeInteractor.nonePauseMode
        if (!z3) {
        z4 = PracticeInteractor.rateIsSlower
        if (!z4) {
        if (hypothesis.length() > 0) {
        if (!(strArr.length == 0)) {
        val length: Int = strArr.length
        videoPracticeWizardSpeedSettings = PracticeInteractor.videoPracticeWizardSpeedSettings
        Intrinsics.checkNotNull(videoPracticeWizardSpeedSettings)
        if (length >= videoPracticeWizardSpeedSettings.getWordsCountInPhraseToCountIt()) {
        videoPracticeWizardSpeedSettings2 = PracticeInteractor.videoPracticeWizardSpeedSettings
        Intrinsics.checkNotNull(videoPracticeWizardSpeedSettings2)
        val countOfPossibleShows: Int = videoPracticeWizardSpeedSettings2.getCountOfPossibleShows()
        localStorageInput = PracticeInteractor.localStorage
        userInput = PracticeInteractor.user
        if (countOfPossibleShows > localStorageInput.getTooFastWizardShowsCount(userInput.getId())) {
        PracticeInteractor.lastWordWasNotRecognized = !contains$default((CharSequence) r9, (CharSequence) strArr[strArr.length - 1], false, 2, (Object) null)
        if (hypothesis.length() > 0) {
        PracticeInteractor.wasNotRecognized = false
        PracticeInteractor.numberOfAttempts = 0
        override // com.lolaspeak.lolaspeak.services.recognizer.RecognizerInput.Callback
        void onFileRecorded(int index, String filepath) {
        HashMap hashMap
        boolean z
        hashMap = PracticeInteractor.recordedFiles
        hashMap.put(Integer.valueOf(index), filepath)
        z = PracticeInteractor.nonePauseMode
        if (z) {
        return
        PracticeInteractor.startPronunciationService(index, filepath)
        override // com.lolaspeak.lolaspeak.services.recognizer.RecognizerInput.Callback
        void onError(String error) {
        PracticeInteractor.errorHandler(error)
        override // com.lolaspeak.lolaspeak.services.recognizer.RecognizerInput.Callback
        void onUserIsSpeaking(boolean isSpeaking) {
        PracticePresenterInput practicePresenterInput
        practicePresenterInput = PracticeInteractor.presenter
        practicePresenterInput.presentSpeakAnimation(isSpeaking)
        override // com.lolaspeak.lolaspeak.services.recognizer.RecognizerInput.Callback
        void onRecognitionStart() {
        PracticeInteractor.wasNotRecognized = true
        })
    }
    fun startPronunciationService(segmentIndex: Int, filepath: String): Unit {
        val SegmentData segmentData
        val SegmentPronunciationData pronunciation
        val episodeData: EpisodeData = episode
        if (episodeData == null || (pronunciation = (segmentData = episodeData.getTimeline().get(segmentIndex)).getPronunciation()) == null) {
        return
        pronunciationService.setListener(PronunciationServiceType.PronunciationListener() {             override // com.lolaspeak.lolaspeak.services.pronunciation.PronunciationServiceType.PronunciationListener
        /* bridge */ void pronunciationOnError(Exception exc) {
        super.pronunciationOnError(exc)
        override // com.lolaspeak.lolaspeak.services.pronunciation.PronunciationServiceType.PronunciationListener
        void pronunciationOnRecognized(PronunciationResponse response, String filePath) {
        HashMap hashMap
        HashMap hashMap2
        PronunciationSettings pronunciationSettings
        HashMap hashMap3
        hashMap = PracticeInteractor.phrasesResults
        if (hashMap.get(Integer.valueOf(pronunciation.getId())) == null) {
        hashMap3 = PracticeInteractor.phrasesResults
        hashMap3.put(Integer.valueOf(pronunciation.getId()), PronunciationProgressRequestData(null, pronunciation.getId(), 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, EnglishLevel.INTERMEDIATE.toString(), 445, null))
        hashMap2 = PracticeInteractor.phrasesResults
        val pronunciationProgressRequestData: PronunciationProgressRequestData = (PronunciationProgressRequestData) hashMap2.get(Integer.valueOf(pronunciation.getId()))
        if (pronunciationProgressRequestData != null) {
        pronunciationProgressRequestData.setResults(response.getResult())
        if (pronunciationProgressRequestData != null) {
        pronunciationProgressRequestData.setPhonemesProbabilities(response.getCharLevelsProbs())
        if (pronunciationProgressRequestData != null) {
        pronunciationProgressRequestData.setFluencyQuality(response.getFluency())
        if (pronunciationProgressRequestData != null) {
        pronunciationProgressRequestData.setIntonationQuality(response.getIntonation())
        if (pronunciationProgressRequestData != null) {
        pronunciationProgressRequestData.setCharsPerSecond(response.getCharsPerSecond())
        val companion: Companion = PronunciationServiceType.INSTANCE
        val cleaned: String = StringExtKt.getCleaned(pronunciation.getTranscription())
        pronunciationSettings = PracticeInteractor.pronunciationSettings
        val score: Float = PronunciationServiceType.Companion.processRecognitionResult$default(companion, cleaned, pronunciationSettings.getBeginnerSensitivity(), response.getCharLevelsProbs(), null, 8, null).getScore()
        if (pronunciationProgressRequestData != null) {
        pronunciationProgressRequestData.setQuality(score)
        if (pronunciationProgressRequestData != null) {
        PracticeInteractor.saveRecognitionResult(pronunciationProgressRequestData, filePath, segmentData.getId())
        })
        pronunciationService.recognize(filepath, StringExtKt.getCleaned(pronunciation.getTranscription()))
    }
    fun saveRecognitionResult(phraseProgress: PronunciationProgressRequestData, filePath: String, segmentId: Int): Unit {
        launch(this, Dispatchers.getIO(), null, PracticeInteractor$saveRecognitionResult$1(filePath, phraseProgress, this, segmentId, null), 2, null)
    }
    fun congratulate(): Unit {
        recognizer.stop()
        presenter.congratulate()
    }
    fun errorHandler(err: String): Unit {
        Log.d(TAG, "errorHandler: " + err)
    }
    fun getCurrentSegmentStartTime(): Int {
        EpisodeData episodeData
        if (currentIndex >= 0 && (episodeData = episode) != null) {
        Intrinsics.checkNotNull(episodeData)
        try {
        return episodeData.getTimeline().get(currentIndex).getStartTime()
        } catch (IllegalArgumentException e) {
        val episodeData2: EpisodeData = episode
        Intrinsics.checkNotNull(episodeData2)
        Sentry.captureMessage("Illegal argument on episode: " + episodeData2.getName() + ". " + e.getMessage())
        requestLeavingEpisode()
        return 0
    }
    fun findSegmentIndex(milliseconds: Int): Int {
        val episodeData: EpisodeData = episode
        val i: Int = 0
        if (episodeData == null) {
        return 0
        Intrinsics.checkNotNull(episodeData)
        for (SegmentData segmentData : episodeData.getTimeline()) {
        if (segmentData.getStartTime() <= milliseconds && segmentData.getEndTime() >= milliseconds) {
        return i
        i++
        return -1
    }
    fun setCurrentSegmentProgress(milliseconds: Int, index: Int): Unit {
        EpisodeData episodeData
        Object obj
        if (index < 0 || (episodeData = episode) == null) {
        return
        Intrinsics.checkNotNull(episodeData)
        val segmentData: SegmentData = episodeData.getTimeline().get(index)
        if (segmentData.getRecognition()) {
        try {
        presenter.presentSegmentProgress(((milliseconds - segmentData.getStartTime()) / (segmentData.getEndTime() - segmentData.getStartTime())) * 100)
        return
        } catch (IllegalArgumentException e) {
        val episodeData2: EpisodeData = episode
        Intrinsics.checkNotNull(episodeData2)
        Sentry.captureMessage("Illegal argument on episode: " + episodeData2.getName() + ". " + e.getMessage())
        requestLeavingEpisode()
        return
        val startTime: Float = (milliseconds - segmentData.getStartTime()) / 1000.0f
        if (segmentData.getAlignedText() != null) {
        val alignedText: List<AlignedTextItem> = segmentData.getAlignedText()
        Intrinsics.checkNotNull(alignedText)
        val it: Iterator<T> = alignedText.iterator()
        while (true) {
        if (!it.hasNext()) {
        obj = null
        break
        obj = it.next()
        val alignedTextItem: AlignedTextItem = (AlignedTextItem) obj
        if (alignedTextItem.getStart() <= startTime && alignedTextItem.getEnd() >= startTime) {
        break
        val alignedTextItem2: AlignedTextItem = (AlignedTextItem) obj
        if (alignedTextItem2 == null || Intrinsics.areEqual(alignedTextItem2, currentAlignedTextItem)) {
        return
        currentAlignedTextItem = alignedTextItem2
        val alignedText2: List<AlignedTextItem> = segmentData.getAlignedText()
        Intrinsics.checkNotNull(alignedText2)
        val arrayList: ArrayList = ArrayList()
        for (Object obj2 : alignedText2) {
        if (((AlignedTextItem) obj2).getStart() > startTime) {
        break
        } else {
        arrayList.add(obj2)
        presenter.presentAlignedText(joinToString$default(take(split$default((CharSequence) segmentData.getSubtitlesSource(), String[]{" "}, false, 0, 6, (Object) null), arrayList.size()), " ", null, null, 0, null, null, 62, null).length())
    }
    fun applySegmentModifiers(): Unit {
        /*
        Method dump skipped, instructions count: 325
        To view this dump add '--comments-level debug' option
        */
        throw UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.modules.practice.interactor.PracticeInteractor.applySegmentModifiers():void")
    }
    fun currentSegmentIsInteractive(): Boolean {
        EpisodeData episodeData
        if (currentIndex < 0 || (episodeData = episode) == null) {
        return false
        Intrinsics.checkNotNull(episodeData)
        return episodeData.getTimeline().get(currentIndex).getRecognition()
    }
    fun setEmptySegment(): Unit {
        subtitlesService.setSubtitles(SubtitlesService.Subtitles("", "", false, "", ArrayList()))
        val practiceState: PracticeState = PracticeState.PLAYING
        currentPracticeState = practiceState
        presenter.presentCurrentState(practiceState, currentPracticeMode)
        recognizer.stop()
    }
    fun getTrainingSetting(): TrainingSetting {
        if (shuffleMode) {
        return TrainingSetting.SHUFFLE_MODE
        val i: Int = WhenMappings.$EnumSwitchMapping$1[currentPracticeMode.ordinal()]
        if (i == 1) {
        return TrainingSetting.READ_SPEAK
        if (i == 2) {
        return TrainingSetting.HIDDEN_WORDS
        if (i != 3) {
        throw NoWhenBranchMatchedException()
        return TrainingSetting.LISTEN_SPEAK
    }
    fun getQuality(): Float {
        List<SegmentData> timeline
        List emptyList
        val arrayList: ArrayList = ArrayList()
        val episodeData: EpisodeData = episode
        if (episodeData == null || (timeline = episodeData.getTimeline()) == null) {
        return 0.0f
        val size: Int = timeline.size()
        for (int i = 0 i < size i++) {
        if (timeline.get(i).getRecognition()) {
        val split: List<String> = Regex(" ").split(timeline.get(i).getSubtitlesSource(), 0)
        if (!split.isEmpty()) {
        val listIterator: ListIterator<String> = split.listIterator(split.size())
        while (listIterator.hasPrevious()) {
        if (listIterator.previous().length() != 0) {
        emptyList = take(split, listIterator.nextIndex() + 1)
        break
        emptyList = emptyList()
        val length: Int = emptyList.toArray(String[0]).length
        val str: String = recognizedPhrases.get(Integer.valueOf(i))
        if (str != null) {
        val size2: Int = StringExtKt.getRecognizedWordsIndices$default(timeline.get(i).getSubtitlesSource(), str, null, 2, null).size()
        if (size2 >= length) {
        arrayList.add(100)
        } else {
        arrayList.add(Integer.valueOf((size2 * 100) / length))
        val f: Float = 0.0f
        while (arrayList.iterator().hasNext()) {
        f += ((Number) r11.next()).intValue()
        if (arrayList.size() == 0) {
        return 0.0f
        return f / arrayList.size()
    }
}
