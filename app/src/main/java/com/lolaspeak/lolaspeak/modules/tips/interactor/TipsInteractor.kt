package com.lolaspeak.lolaspeak.modules.tips.interactor

import com.danikula.videocache.HttpProxyCacheServer
import com.lolaspeak.lolaspeak.extensions.StringExtKt
import com.lolaspeak.lolaspeak.modules.favoritesadd.model.FavoritesWordsAddedSource
import com.lolaspeak.lolaspeak.modules.feedback.model.IssueReportSource
import com.lolaspeak.lolaspeak.modules.languages.helpers.UserLanguageHelper
import com.lolaspeak.lolaspeak.modules.practice.model.PracticeState
import com.lolaspeak.lolaspeak.modules.tips.model.TipsPlaybackSpeed
import com.lolaspeak.lolaspeak.modules.tips.model.TipsSource
import com.lolaspeak.lolaspeak.modules.tips.networking.TipsNetworkingInput
import com.lolaspeak.lolaspeak.modules.tips.presenter.TipsPresenterInput
import com.lolaspeak.lolaspeak.modules.words.model.WordsCollectionKind
import com.lolaspeak.lolaspeak.networking.model.episodetips.TipsData
import com.lolaspeak.lolaspeak.networking.model.episodetips.TipsNextVideo
import com.lolaspeak.lolaspeak.networking.model.practice.SegmentData
import com.lolaspeak.lolaspeak.networking.model.practice.WordIndex
import com.lolaspeak.lolaspeak.networking.model.tips.TipData
import com.lolaspeak.lolaspeak.notifications.ScheduledNotificationContentHelper
import com.lolaspeak.lolaspeak.services.analytics.internal.InternalAnalyticsInput
import com.lolaspeak.lolaspeak.services.analytics.internal_v2.InternalAnalyticsV2Input
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.MixpanelAnalyticsInput
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.model.Source
import com.lolaspeak.lolaspeak.services.localstorage.LocalStorageInput
import com.lolaspeak.lolaspeak.services.recognizer.RecognizerInput
import com.lolaspeak.lolaspeak.services.user.User
import com.lolaspeak.lolaspeak.services.user.UserInput
import io.sentry.SentryBaseEvent
import java.util.Collection
import java.util.HashMap
import java.util.Iterator
import java.util.LinkedHashMap
import java.util.LinkedHashSet
import java.util.List
import java.util.Map
import java.util.Set
import java.util.UUID
import kotlin.collections.CollectionsKt
import kotlin.coroutines.CoroutineContext
import kotlin.text.StringsKt
import kotlinx.coroutines.BuildersKt
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.CoroutineScopeKt
import kotlinx.coroutines.Dispatchers
class TipsInteractor {
    private var d2: ,
    private var k: ,
    fun getTipData(): TipData {
        List<TipData> tips
        val tipsData: TipsData = tipsData
        if (tipsData == null || (tips = tipsData.getTips()) == null) {
        return null
        return (TipData) getOrNull(tips, currentTipIndex)
    }
    fun getSegmentData(): SegmentData {
        TipData tipData
        List<SegmentData> timeline
        if (currentSegmentIndex < 0 || (tipData = getTipData()) == null || (timeline = tipData.getTimeline()) == null) {
        return null
        return timeline.get(currentSegmentIndex)
    }
    fun initialize(): Unit {
        recognizer.setListener(this)
        presenter.presentSettingsButton(showSettings)
        presenter.presentFavoritesButton(showFavorites)
        launch(this, Dispatchers.getIO(), null, TipsInteractor$initialize$1(this, null), 2, null)
    }
    fun startPlayingTips(): Unit {
        List<SegmentData> timeline
        val tipsData: TipsData = tipsData
        if (tipsData != null) {
        if ((tipsData != null ? tipsData.getNextVideo() : null) != null) {
        val tipsPresenterInput: TipsPresenterInput = presenter
        val tipsData2: TipsData = tipsData
        Intrinsics.checkNotNull(tipsData2)
        val nextVideo: TipsNextVideo = tipsData2.getNextVideo()
        Intrinsics.checkNotNull(nextVideo)
        tipsPresenterInput.bindNextVideoModalData(nextVideo)
        currentTipIndex = 0
        state = PracticeState.PAUSED
        val tipsData3: TipsData = tipsData
        Intrinsics.checkNotNull(tipsData3)
        val tips: List<TipData> = tipsData3.getTips()
        if (!(tips instanceof Collection) || !tips.isEmpty()) {
        for (TipData tipData : tips) {
        if (tipData != null && (timeline = tipData.getTimeline()) != null) {
        val list: List<SegmentData> = timeline
        if (!(list instanceof Collection) || !list.isEmpty()) {
        val it: Iterator<T> = list.iterator()
        while (it.hasNext()) {
        if (((SegmentData) it.next()).getRecognition()) {
        presenter.presentPermissionsRequest()
        return
        onPermissionsGranted()
        return
        closeModule()
    }
    fun onPermissionsGranted(): Unit {
        val tipsData: TipsData = tipsData
        if (tipsData != null) {
        Intrinsics.checkNotNull(tipsData)
        val size: Int = tipsData.getTips().size()
        if (size > 1) {
        presenter.presentTipsCount(size)
        presenter.setSeekByTouchingScreenSides(size > 1)
        playIndex(currentTipIndex)
    }
    fun playAgain(): Unit {
        nextVideoModalVisible = false
        requestStopNextVideoTimer()
        presenter.hideNextVideoModal()
        startPlayingTips()
    }
    fun requestNextRecommendedVideo(): Unit {
        TipsNextVideo nextVideo
        nextVideoModalVisible = false
        requestStopNextVideoTimer()
        presenter.hideNextVideoModal()
        presenter.presentLoaderState(true)
        val tipsData: TipsData = tipsData
        if (tipsData == null || (nextVideo = tipsData.getNextVideo()) == null) {
        return
        launch(this, Dispatchers.getIO(), null, TipsInteractor$requestNextRecommendedVideo$1(this, nextVideo.getId(), null), 2, null)
    }
    fun requestStartNextVideoTimer(): Unit {
        if (nextVideoModalVisible) {
        presenter.startNextVideoTimer()
    }
    fun requestStopNextVideoTimer(): Unit {
        presenter.stopNextVideoTimer()
    }
    fun requestAddToFavorites(wordsCollectionKind: WordsCollectionKind, wordsUserPackId: Int): Unit {
        FavoritesWordsAddedSource favoritesWordsAddedSource
        val segmentData: SegmentData = getSegmentData()
        if (segmentData == null || segmentData.getPronunciation() == null) {
        return
        if (source == Source.JOURNEY && tipsSource == TipsSource.EPISODE_TIPS) {
        favoritesWordsAddedSource = FavoritesWordsAddedSource.JOURNEY_TIP
        } else if (source == Source.JOURNEY && tipsSource == TipsSource.JOURNEY_VIDEO) {
        favoritesWordsAddedSource = FavoritesWordsAddedSource.JOURNEY_VIDEO
        } else if (source == Source.INBOX && tipsSource == TipsSource.INBOX_VIDEO) {
        favoritesWordsAddedSource = FavoritesWordsAddedSource.INBOX_TIP
        } else if (source == Source.PRONUNCIATION_DETAILS && tipsSource == TipsSource.WATCH_VIDEO) {
        favoritesWordsAddedSource = FavoritesWordsAddedSource.PRONUNCIATION_DETAILS_TIP
        } else if (source == Source.EPISODE_INFO && tipsSource == TipsSource.EPISODE_TIPS) {
        favoritesWordsAddedSource = FavoritesWordsAddedSource.SPEAK_EPISODE_TIP
        } else {
        favoritesWordsAddedSource = FavoritesWordsAddedSource.WATCH_TIP
        val favoritesWordsAddedSource2: FavoritesWordsAddedSource = favoritesWordsAddedSource
        val tipsPresenterInput: TipsPresenterInput = presenter
        val id: Int = segmentData.getPronunciation().getId()
        val subtitlesSource: String = segmentData.getSubtitlesSource()
        val subtitlesTarget: String = segmentData.getSubtitlesTarget()
        val tipData: TipData = getTipData()
        tipsPresenterInput.presentFavoritesScreen(id, subtitlesSource, subtitlesTarget, favoritesWordsAddedSource2, tipData != null ? tipData.getId() : -1, episodeId, wordsCollectionKind, wordsUserPackId)
    }
    fun favoritesClosed(): Unit {
        requestPlay()
    }
    fun requestWordsCollectionSelector(): Unit {
        presenter.presentWordsCollectionSelector()
    }
    fun findSegmentIndex(milliseconds: Int): Int {
        val i: Int = 0
        if (getTipData() == null) {
        return 0
        val tipData: TipData = getTipData()
        Intrinsics.checkNotNull(tipData)
        for (SegmentData segmentData : tipData.getTimeline()) {
        if (segmentData.getStartTime() <= milliseconds && segmentData.getEndTime() >= milliseconds) {
        return i
        i++
        return -1
    }
    fun playIndex(idx: Int): Unit {
        if (tipsData == null || getTipData() == null || idx < 0) {
        return
        val tipsData: TipsData = tipsData
        Intrinsics.checkNotNull(tipsData)
        if (idx > tipsData.getTips().size() - 1) {
        return
        currentSegmentIndex = -1
        lastCongratulatedIndex = null
        currentTipIndex = idx
        recognizedPhrases.clear()
        presenter.presentLoaderState(true)
        val tipsPresenterInput: TipsPresenterInput = presenter
        val httpProxyCacheServer: HttpProxyCacheServer = proxy
        val tipData: TipData = getTipData()
        Intrinsics.checkNotNull(tipData)
        val video: String = tipData.getVideo()
        if (video == null) {
        video = ""
        val proxyUrl: String = httpProxyCacheServer.getProxyUrl(video)
        Intrinsics.checkNotNullExpressionValue(proxyUrl, "getProxyUrl(...)")
        tipsPresenterInput.presentVideo(proxyUrl)
        val tipsPresenterInput2: TipsPresenterInput = presenter
        val tipData2: TipData = getTipData()
        Intrinsics.checkNotNull(tipData2)
        tipsPresenterInput2.presentTitle(tipData2.getName())
        recognizer.stop()
        launch(this, Dispatchers.getIO(), null, TipsInteractor$playIndex$1(this, null), 2, null)
    }
    fun seekVideoTo(it: Int): Unit {
        presenter.presentLoaderState(true)
        presenter.seekVideoTo(it)
    }
    fun setState(state: PracticeState): Unit {
        String str
        val z: Boolean = state == PracticeState.PAUSED || state == PracticeState.WAITING_FOR_RECOGNITION
        val z2: Boolean = state == PracticeState.PAUSED || state == PracticeState.WAITING_FOR_RECOGNITION
        state = state
        presenter.presentState(state)
        if (z2 != z) {
        if (z2) {
        presenter.pause()
        } else {
        presenter.play()
        if (state == PracticeState.WAITING_FOR_RECOGNITION) {
        presenter.presentTextToSpeechEnabled(true)
        } else {
        presenter.presentTextToSpeechEnabled(false)
        if (state == PracticeState.RECOGNITION) {
        val recognizerInput: RecognizerInput = recognizer
        val segmentData: SegmentData = getSegmentData()
        val str2: String = (segmentData != null ? Integer.valueOf(segmentData.getId()) : null) + "-" + currentSegmentIndex
        val i: Int = currentSegmentIndex
        val segmentData2: SegmentData = getSegmentData()
        if (segmentData2 == null || (str = segmentData2.getSubtitlesSource()) == null) {
        str = ""
        recognizerInput.start(str2, i, false, str)
        presenter.presentFavoritesButtonState(false)
        return
        recognizer.stop()
    }
    fun setEmptySegment(): Unit {
        setState(PracticeState.PLAYING)
        presenter.presentSubtitles(getSegmentData(), false, false)
        recognizer.stop()
    }
    fun calculateRecognitionProgress(time: Int): Unit {
        val segmentData: SegmentData = getSegmentData()
        if (segmentData != null && segmentData.getRecognition()) {
        presenter.presentRecognitionProgress(((time - segmentData.getStartTime()) * 100.0f) / (segmentData.getEndTime() - segmentData.getStartTime()))
    }
    fun requestPlay(): Unit {
        if (nextVideoModalVisible || state == PracticeState.WAITING_FOR_RECOGNITION || state == PracticeState.RECOGNITION) {
        return
        setState(PracticeState.PLAYING)
    }
    fun requestPause(): Unit {
        if (state == PracticeState.WAITING_FOR_RECOGNITION || state == PracticeState.RECOGNITION) {
        return
        setState(PracticeState.PAUSED)
    }
    fun requestRecognition(): Unit {
        setState(PracticeState.RECOGNITION)
    }
    fun requestNextVideo(): Unit {
        /*
        r6 = this
        val r0: TipData = r6.getTipData()
        if (r0 != 0) goto L8
        goto L93
        L8:
        val r1: TipsPresenterInput = r6.presenter
        r1.hideSubtitles()
        r1 = -1
        r6.currentSegmentIndex = r1
        val r1: PracticeState = com.lolaspeak.lolaspeak.modules.practice.model.PracticeState.PAUSED
        r6.setState(r1)
        val r1: Int = r6.progress
        val r2: List = r0.getTimeline()
        val r3: Int = r2.size()
        val r2: ListIterator = r2.listIterator(r3)
        L23:
        val r3: Boolean = r2.hasPrevious()
        r4 = 0
        if (r3 == 0) goto L38
        val r3: Any = r2.previous()
        r5 = r3
        val r5: SegmentData = (com.lolaspeak.lolaspeak.networking.model.practice.SegmentData) r5
        val r5: Boolean = r5.getRecognition()
        if (r5 == 0) goto L23
        goto L39
        L38:
        r3 = r4
        L39:
        val r3: SegmentData = (com.lolaspeak.lolaspeak.networking.model.practice.SegmentData) r3
        r2 = 0
        if (r3 == 0) goto L43
        val r3: Int = r3.getStartTime()
        goto L44
        L43:
        r3 = r2
        L44:
        if (r1 >= r3) goto L72
        val r0: List = r0.getTimeline()
        val r1: Int = r0.size()
        val r0: ListIterator = r0.listIterator(r1)
        L52:
        val r1: Boolean = r0.hasPrevious()
        if (r1 == 0) goto L66
        val r1: Any = r0.previous()
        r3 = r1
        val r3: SegmentData = (com.lolaspeak.lolaspeak.networking.model.practice.SegmentData) r3
        val r3: Boolean = r3.getRecognition()
        if (r3 == 0) goto L52
        r4 = r1
        L66:
        val r4: SegmentData = (com.lolaspeak.lolaspeak.networking.model.practice.SegmentData) r4
        if (r4 == 0) goto L72
        val r0: Int = r4.getStartTime()
        r6.seekVideoTo(r0)
        return
        L72:
        val r0: TipsData = r6.tipsData
        r1 = 1
        if (r0 == 0) goto L87
        val r3: Int = r6.currentTipIndex
        kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
        val r0: List = r0.getTips()
        val r0: Int = r0.size()
        val r0: Int = r0 - r1
        if (r3 < r0) goto L88
        L87:
        r2 = r1
        L88:
        r6.saveTipWasFinished(r2)
        if (r2 != 0) goto L93
        val r0: Int = r6.currentTipIndex
        val r0: Int = r0 + r1
        r6.playIndex(r0)
        L93:
        return
        */
        throw UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.modules.tips.interactor.TipsInteractor.requestNextVideo():void")
    }
    fun requestRewindForward(): Unit {
        /*
        r4 = this
        val r0: TipData = r4.getTipData()
        if (r0 != 0) goto L7
        goto L57
        L7:
        val r1: TipsPresenterInput = r4.presenter
        r1.hideSubtitles()
        val r1: PracticeState = com.lolaspeak.lolaspeak.modules.practice.model.PracticeState.PAUSED
        r4.setState(r1)
        val r1: Int = r4.currentSegmentIndex
        val r2: List = r0.getTimeline()
        val r2: Int = r2.size()
        r3 = 1
        val r2: Int = r2 - r3
        if (r1 >= r2) goto L34
        val r0: List = r0.getTimeline()
        val r1: Int = r4.currentSegmentIndex
        val r1: Int = r1 + r3
        val r0: Any = r0.get(r1)
        val r0: SegmentData = (com.lolaspeak.lolaspeak.networking.model.practice.SegmentData) r0
        val r0: Int = r0.getStartTime()
        r4.seekVideoTo(r0)
        return
        L34:
        val r0: TipsData = r4.tipsData
        if (r0 == 0) goto L4b
        val r1: Int = r4.currentTipIndex
        kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
        val r0: List = r0.getTips()
        val r0: Int = r0.size()
        val r0: Int = r0 - r3
        if (r1 < r0) goto L49
        goto L4b
        L49:
        r0 = 0
        goto L4c
        L4b:
        r0 = r3
        L4c:
        r4.saveTipWasFinished(r0)
        if (r0 != 0) goto L57
        val r0: Int = r4.currentTipIndex
        val r0: Int = r0 + r3
        r4.playIndex(r0)
        L57:
        return
        */
        throw UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.modules.tips.interactor.TipsInteractor.requestRewindForward():void")
    }
    fun requestPrevVideo(): Unit {
        /*
        r6 = this
        val r0: TipsPresenterInput = r6.presenter
        r0.hideSubtitles()
        val r0: TipData = r6.getTipData()
        r1 = 0
        if (r0 == 0) goto L3c
        val r0: List = r0.getTimeline()
        if (r0 == 0) goto L3c
        val r2: Int = r0.size()
        val r0: ListIterator = r0.listIterator(r2)
        L1a:
        val r2: Boolean = r0.hasPrevious()
        if (r2 == 0) goto L2e
        val r2: Any = r0.previous()
        r3 = r2
        val r3: SegmentData = (com.lolaspeak.lolaspeak.networking.model.practice.SegmentData) r3
        val r3: Boolean = r3.getRecognition()
        if (r3 == 0) goto L1a
        goto L2f
        L2e:
        r2 = r1
        L2f:
        val r2: SegmentData = (com.lolaspeak.lolaspeak.networking.model.practice.SegmentData) r2
        if (r2 == 0) goto L3c
        val r0: Int = r2.getStartTime()
        val r0: Integer = java.lang.Integer.valueOf(r0)
        goto L3d
        L3c:
        r0 = r1
        L3d:
        val r2: Int = r6.progress
        r3 = 0
        if (r0 == 0) goto L47
        val r4: Int = r0.intValue()
        goto L48
        L47:
        r4 = r3
        L48:
        r5 = -1
        if (r2 <= r4) goto L64
        val r2: PracticeState = r6.state
        val r4: PracticeState = com.lolaspeak.lolaspeak.modules.practice.model.PracticeState.WAITING_FOR_RECOGNITION
        if (r2 == r4) goto L64
        r6.currentSegmentIndex = r5
        val r2: PracticeState = com.lolaspeak.lolaspeak.modules.practice.model.PracticeState.PAUSED
        r6.setState(r2)
        if (r0 == 0) goto L64
        val r0: Number = (java.lang.Number) r0
        val r0: Int = r0.intValue()
        r6.seekVideoTo(r0)
        return
        L64:
        val r0: Int = r6.currentTipIndex
        if (r0 == 0) goto Laf
        val r0: PracticeState = r6.state
        val r2: PracticeState = com.lolaspeak.lolaspeak.modules.practice.model.PracticeState.WAITING_FOR_RECOGNITION
        if (r0 != r2) goto L6f
        goto Laf
        L6f:
        r6.currentSegmentIndex = r5
        val r0: PracticeState = com.lolaspeak.lolaspeak.modules.practice.model.PracticeState.PAUSED
        r6.setState(r0)
        val r0: Int = r6.currentTipIndex
        val r0: Int = r0 + (-1)
        r6.playIndex(r0)
        val r0: TipData = r6.getTipData()
        if (r0 == 0) goto Lae
        val r0: List = r0.getTimeline()
        if (r0 == 0) goto Lae
        val r0: Iterable = (java.lang.Iterable) r0
        val r0: Iterator = r0.iterator()
        L8f:
        val r2: Boolean = r0.hasNext()
        if (r2 == 0) goto La3
        val r2: Any = r0.next()
        r3 = r2
        val r3: SegmentData = (com.lolaspeak.lolaspeak.networking.model.practice.SegmentData) r3
        val r3: Boolean = r3.getRecognition()
        if (r3 == 0) goto L8f
        r1 = r2
        La3:
        val r1: SegmentData = (com.lolaspeak.lolaspeak.networking.model.practice.SegmentData) r1
        if (r1 == 0) goto Lae
        val r0: Int = r1.getStartTime()
        r6.seekVideoTo(r0)
        Lae:
        return
        Laf:
        r6.currentSegmentIndex = r5
        val r0: PracticeState = com.lolaspeak.lolaspeak.modules.practice.model.PracticeState.PAUSED
        r6.setState(r0)
        r6.seekVideoTo(r3)
        r6.currentSegmentIndex = r5
        val r0: PracticeState = com.lolaspeak.lolaspeak.modules.practice.model.PracticeState.PLAYING
        r6.setState(r0)
        return
        */
        throw UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.modules.tips.interactor.TipsInteractor.requestPrevVideo():void")
    }
    fun requestRewindBackward(): Unit {
        List<SegmentData> timeline
        SegmentData segmentData
        TipData tipData
        List<SegmentData> timeline2
        SegmentData segmentData2
        presenter.hideSubtitles()
        setState(PracticeState.PAUSED)
        if (currentSegmentIndex > 0 && (tipData = getTipData()) != null && (timeline2 = tipData.getTimeline()) != null && (segmentData2 = (SegmentData) getOrNull(timeline2, currentSegmentIndex - 1)) != null) {
        seekVideoTo(segmentData2.getStartTime())
        return
        if (currentTipIndex == 0 || state == PracticeState.WAITING_FOR_RECOGNITION) {
        currentSegmentIndex = -1
        setState(PracticeState.PAUSED)
        seekVideoTo(0)
        currentSegmentIndex = -1
        setState(PracticeState.PLAYING)
        return
        currentSegmentIndex = -1
        setState(PracticeState.PAUSED)
        playIndex(currentTipIndex - 1)
        val tipData2: TipData = getTipData()
        if (tipData2 == null || (timeline = tipData2.getTimeline()) == null || (segmentData = (SegmentData) lastOrNull((List) timeline)) == null) {
        return
        seekVideoTo(segmentData.getStartTime())
    }
    fun setProgress(progress: Int, duration: Int): Unit {
        int i
        List<SegmentData> timeline
        progress = progress
        presenter.presentProgress(currentTipIndex, (int) ((progress * 100000.0f) / duration))
        calculateRecognitionProgress(progress)
        val tipData: TipData = getTipData()
        val z: Boolean = false
        if (tipData != null && (timeline = tipData.getTimeline()) != null) {
        i = 0
        for (SegmentData segmentData : timeline) {
        if (progress >= segmentData.getStartTime() && progress <= segmentData.getEndTime()) {
        break
        } else {
        i++
        i = -1
        if (currentSegmentIndex == i) {
        return
        currentSegmentIndex = i
        if (i == -1) {
        setEmptySegment()
        return
        val segmentData2: SegmentData = getSegmentData()
        if (segmentData2 == null) {
        return
        presenter.presentSubtitles(segmentData2, subtitlesEnabled, translationsEnabled)
        if (source != Source.STRUGGLE_TIPS && currentSegmentIndex == 3 && playbackSpeed != TipsPlaybackSpeed.SLOW && !localStorage.getTipsSlowDownTooltipShown(user.getId())) {
        localStorage.setTipsSlowDownTooltipShown(user.getId(), true)
        z = true
        if (segmentData2.getRecognition()) {
        setState(PracticeState.WAITING_FOR_RECOGNITION)
        } else if (z) {
        setState(PracticeState.PAUSED)
        presenter.presentSlowDownTooltip()
        } else {
        setState(PracticeState.PLAYING)
    }
    fun requestUpdateSpeed(): Unit {
        val next: TipsPlaybackSpeed = playbackSpeed.getNext()
        playbackSpeed = next
        presenter.presentRateState(next)
    }
    fun requestSettingsMenu(): Unit {
        requestPause()
        requestStopNextVideoTimer()
        presenter.presentSettingsMenu(localStorage.subtitlesEnabled(), localStorage.translationsEnabled(), !Intrinsics.areEqual(localStorage.getCurrentLanguage(), UserLanguageHelper.ENG_LANG_CODE))
    }
    fun requestChangeSubtitlesState(value: Boolean): Unit {
        subtitlesEnabled = value
        localStorage.setSubtitlesEnabled(value)
    }
    fun requestChangeTranslationsState(value: Boolean): Unit {
        translationsEnabled = value
        localStorage.setTranslationsEnabled(value)
    }
    fun saveTipWasFinished(shouldCloseModule: Boolean): Unit {
        val tipData: TipData = getTipData()
        if (tipData == null) {
        return
        finishedTips.add(Integer.valueOf(tipData.getId()))
        trackUserSegmentFinishedEvent()
        if (shouldCloseModule) {
        presenter.presentLoaderState(false)
        launch(this, Dispatchers.getIO(), null, TipsInteractor$saveTipWasFinished$1(this, tipData, shouldCloseModule, null), 2, null)
        ScheduledNotificationContentHelper.INSTANCE.updateLastActivity(localStorage)
    }
    fun closeButtonClicked(): Unit {
        closeModule()
        launch(this, Dispatchers.getIO(), null, TipsInteractor$closeButtonClicked$1(this, null), 2, null)
    }
    fun closeModule(): Unit {
        presenter.setFinishedTipsCountResult(finishedTips.size())
        presenter.closeModule()
    }
    fun onWordClicked(word: String): Unit {
        presenter.presentTextToSpeech(word)
    }
    fun reportIssue(): Unit {
        IssueReportSource issueReportSource
        val tipsPresenterInput: TipsPresenterInput = presenter
        val tipData: TipData = getTipData()
        val id: Int = tipData != null ? tipData.getId() : 0
        if (listOf((Object[]) TipsSource[]{TipsSource.JOURNEY_VIDEO, TipsSource.WATCH_VIDEO, TipsSource.INBOX_VIDEO}).contains(tipsSource)) {
        issueReportSource = IssueReportSource.WATCH_VIDEOS
        } else {
        issueReportSource = IssueReportSource.TIPS
        tipsPresenterInput.presentIssueReportModal(id, issueReportSource)
    }
    fun trackUserSegmentFinishedEvent(): Unit {
        val tipData: TipData = getTipData()
        if (tipData == null) {
        return
        HashMap<Integer, String> hashMap = recognizedPhrases
        val linkedHashMap: LinkedHashMap = LinkedHashMap()
        for (Map.Entry<Integer, String> entry : hashMap.entrySet()) {
        if (entry.getValue().length() > 0 && entry.getKey().intValue() >= 0 && entry.getKey().intValue() < tipData.getTimeline().size()) {
        linkedHashMap.put(entry.getKey(), entry.getValue())
        for (Map.Entry entry2 : linkedHashMap.entrySet()) {
        val intValue: Int = ((Number) entry2.getKey()).intValue()
        val str: String = (String) entry2.getValue()
        val segmentData: SegmentData = tipData.getTimeline().get(intValue)
        val mixpanelAnalyticsInput: MixpanelAnalyticsInput = mixpanelAnalytics
        val name: String = tipData.getName()
        val tipsData: TipsData = tipsData
        mixpanelAnalyticsInput.TIPS_SEGMENT_FINISHED(name, tipsData != null ? tipsData.getEpisodeName() : null, intValue, 0, segmentData.getSubtitlesSource(), str)
    }
    fun onRecognized(index: Int, hypothesis: String): Unit {
        val segmentData: SegmentData = getSegmentData()
        if (segmentData != null ? segmentData.getRecognition() : false) {
        recognizedPhrases.put(Integer.valueOf(index), hypothesis)
        val segmentData2: SegmentData = getSegmentData()
        Intrinsics.checkNotNull(segmentData2)
        List<WordIndex> recognizedWordsIndices$default = StringExtKt.getRecognizedWordsIndices$default(segmentData2.getSubtitlesSource(), hypothesis, null, 2, null)
        presenter.presentRecognitionPhrases(recognizedWordsIndices$default)
        val size: Int = recognizedWordsIndices$default.size()
        val segmentData3: SegmentData = getSegmentData()
        Intrinsics.checkNotNull(segmentData3)
        if (size == split$default((CharSequence) trim((CharSequence) segmentData3.getSubtitlesSource()).toString(), String[]{" "}, false, 0, 6, (Object) null).toArray(String[0]).length) {
        val num: Integer = lastCongratulatedIndex
        if (num != null && num.intValue() == index) {
        return
        lastCongratulatedIndex = Integer.valueOf(index)
        presenter.congratulate()
    }
    fun onUserIsSpeaking(isSpeaking: Boolean): Unit {
        presenter.presentRecognitionAnimation(isSpeaking)
    }
}
