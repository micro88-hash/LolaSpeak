package com.lolaspeak.lolaspeak.modules.grammarspeaking.interactor

import android.media.AudioAttributes
import android.media.MediaPlayer
import com.lolaspeak.lolaspeak.modules.grammarspeaking.model.GrammarSpeakingTaskItem
import com.lolaspeak.lolaspeak.modules.grammarspeaking.networking.GrammarSpeakingNetworkingInput
import com.lolaspeak.lolaspeak.modules.grammarspeaking.presenter.GrammarSpeakingPresenterInput
import com.lolaspeak.lolaspeak.modules.languages.helpers.UserLanguageHelper
import com.lolaspeak.lolaspeak.modules.words.model.WordsCollectionKind
import com.lolaspeak.lolaspeak.networking.model.grammar.GrammarNextPractice
import com.lolaspeak.lolaspeak.networking.model.grammar.GrammarSpeakingPhrase
import com.lolaspeak.lolaspeak.networking.model.grammar.GrammarSpeakingPhraseContentKind
import com.lolaspeak.lolaspeak.services.analytics.internal_v2.InternalAnalyticsV2Input
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.MixpanelAnalyticsInput
import com.lolaspeak.lolaspeak.services.grammar.GrammarServiceType
import com.lolaspeak.lolaspeak.services.localstorage.LocalStorageInput
import com.lolaspeak.lolaspeak.services.recognizer.RecognizerInput
import com.lolaspeak.lolaspeak.services.remoteconfig.RemoteConfigServiceInput
import com.lolaspeak.lolaspeak.services.remoteconfig.model.PronunciationSettings
import com.lolaspeak.lolaspeak.services.user.User
import com.lolaspeak.lolaspeak.services.user.UserInput
import io.sentry.SentryBaseEvent
import java.io.IOException
import java.util.ArrayList
import java.util.Iterator
import java.util.List
import java.util.UUID
import kotlin.NoWhenBranchMatchedException
import kotlin.collections.CollectionsKt
import kotlin.coroutines.CoroutineContext
import kotlin.math.MathKt
import kotlinx.coroutines.BuildersKt
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.CoroutineScopeKt
import kotlinx.coroutines.Dispatchers
class GrammarSpeakingInteractor : GrammarSpeakingInteractorInput, CoroutineScope {
    private var k: ,
    private var currentQualityFromService: Int
    private var currentTask: GrammarSpeakingPhrase
    private val grammarProgramId: Int
    private val grammarService: GrammarServiceType
    private val grammarSpeakingId: Int
    private val internalAnalyticsV2: InternalAnalyticsV2Input
    private val isAiContent: Boolean
    private var isUserAudioPlaying: Boolean
    private var lastFavoritesPhrase: String
    private val localStorage: LocalStorageInput
    private val mixpanelAnalytics: MixpanelAnalyticsInput
    private val networking: GrammarSpeakingNetworkingInput
    private var nextPractice: GrammarNextPractice
    private var practiceSessionId: String
    private val presenter: GrammarSpeakingPresenterInput
    private val pronunciationSettings: PronunciationSettings
    private var recognizedText: String
    private val recognizer: RecognizerInput
    private var recordedAudioPath: String
    private val remoteConfigService: RemoteConfigServiceInput
    private var taskItems: List<GrammarSpeakingTaskItem>
    private var theoryId: Integer
    private val user: UserInput
    private var userMediaPlayer: MediaPlayer
    fun startServiceForContentType(): Unit {
        val grammarSpeakingPhrase: GrammarSpeakingPhrase = currentTask
        if (grammarSpeakingPhrase == null) {
        return
        if (WhenMappings.$EnumSwitchMapping$0[grammarSpeakingPhrase.getContentType().ordinal()] == 1) {
        launch(this, Dispatchers.getIO(), null, GrammarSpeakingInteractor$startServiceForContentType$1(this, grammarSpeakingPhrase, null), 2, null)
        return
        throw NoWhenBranchMatchedException()
    }
    fun startPractice(): Unit {
        val uuid: String = UUID.randomUUID().toString()
        Intrinsics.checkNotNullExpressionValue(uuid, "toString(...)")
        practiceSessionId = uuid
        launch(this, Dispatchers.getIO(), null, GrammarSpeakingInteractor$startPractice$1(this, null), 2, null)
    }
    fun onCloseClicked(): Unit {
        close()
    }
    fun close(): Unit {
        presenter.close()
    }
    fun onDestroy(): Unit {
        stopUserAudio()
        recognizer.destroy()
    }
    fun toggleUserAudio(): Unit {
        if (isUserAudioPlaying) {
        stopUserAudio()
        } else {
        playUserAudio()
    }
    fun startOverFromReward(): Unit {
        startOverCurrentPractice()
    }
    fun startOverClicked(): Unit {
        startOverCurrentPractice()
    }
    fun startOverCurrentPractice(): Unit {
        presenter.presentTaskItems(emptyList())
        presenter.presentProgressBarProgress(0)
        presenter.presentContinueViewHidden()
        launch(this, Dispatchers.getIO(), null, GrammarSpeakingInteractor$startOverCurrentPractice$1(this, null), 2, null)
    }
    fun requestContinuePractice(): Unit {
        presenter.presentContinueViewHidden()
        presenter.presentUserInputControlsView()
    }
    fun requestWordsCollectionSelector(item: GrammarSpeakingTaskItem): Unit {
        stopUserAudio()
        finishUserAnswer()
        lastFavoritesPhrase = item.getRecognizedText()
        presenter.presentWordsCollectionSelector()
    }
    fun requestFavoritesAdd(wordsCollectionKind: WordsCollectionKind, wordsUserPackId: Int): Unit {
        if (lastFavoritesPhrase.length() > 0) {
        presenter.presentFavoritesScreen(lastFavoritesPhrase, wordsCollectionKind, wordsUserPackId)
    }
    fun startUserAnswer(): Unit {
        val grammarSpeakingPhrase: GrammarSpeakingPhrase = currentTask
        if (grammarSpeakingPhrase == null) {
        return
        presenter.presentHintButtonState(false)
        recognizer.start(grammarSpeakingPhrase.getId(), grammarSpeakingPhrase.getContent().getEnglishSentence(), (((long) Math.ceil(grammarSpeakingPhrase.getContent().getEnglishSentence().length() / pronunciationSettings.getPhonemesPerSecond())) * 1000) + 2000, pronunciationSettings.getEndOfSpeechTimeout(), false)
    }
    fun finishUserAnswer(): Unit {
        recognizer.stop()
    }
    fun sendUserAnswer(): Unit {
        stopUserAudio()
        presenter.presentEmptyResult()
        presenter.presentChatComponentWaiting()
        val grammarSpeakingPhrase: GrammarSpeakingPhrase = currentTask
        if (grammarSpeakingPhrase == null) {
        return
        launch(this, Dispatchers.getMain(), null, GrammarSpeakingInteractor$sendUserAnswer$1(this, grammarSpeakingPhrase, null), 2, null)
    }
    fun cancelUserAnswer(): Unit {
        stopUserAudio()
        presenter.presentEmptyResult()
        presenter.presentHintButtonState(true)
    }
    fun requireRewardScreen(): Unit {
        boolean z
        mixpanelAnalytics.GRAMMAR_VIEW_SPEAKING_RESULT()
        val list: List<GrammarSpeakingTaskItem> = taskItems
        val arrayList: ArrayList = ArrayList(collectionSizeOrDefault(list, 10))
        val it: Iterator<T> = list.iterator()
        while (true) {
        z = false
        val i: Int = 0
        z = false
        if (!it.hasNext()) {
        break
        if (((GrammarSpeakingTaskItem) it.next()).getCorrect()) {
        i = 100
        arrayList.add(Integer.valueOf(i))
        val averageOfInt: Double = averageOfInt(arrayList)
        val roundToInt: Int = Double.isNaN(averageOfInt) ? 0 : MathKt.roundToInt(averageOfInt)
        if (nextPractice != null && !isAiContent) {
        z = true
        presenter.presentRewardScreen(roundToInt, z)
    }
    fun requestGrammar(): Unit {
        mixpanelAnalytics.GRAMMAR_VIEW_SPEAKING_MISTAKE_DETAILS()
        stopUserAudio()
        val grammarSpeakingPhrase: GrammarSpeakingPhrase = currentTask
        if (grammarSpeakingPhrase == null) {
        return
        presenter.presentGrammar(recognizedText, grammarSpeakingPhrase.getContent().getEnglishSentence(), grammarSpeakingPhrase.getContent().getTextSource(), grammarSpeakingPhrase.getContent().getTextToShow())
    }
    fun requestIssue(): Unit {
        presenter.presentIssueReportModal(grammarSpeakingId)
    }
    fun requestTheory(): Unit {
        stopUserAudio()
        finishUserAnswer()
        val num: Integer = theoryId
        if (num != null) {
        presenter.presentTheory(num.intValue(), isAiContent)
    }
    fun requestNextPractice(): Unit {
        val grammarNextPractice: GrammarNextPractice = nextPractice
        if (grammarNextPractice != null) {
        val grammarSpeakingPresenterInput: GrammarSpeakingPresenterInput = presenter
        Intrinsics.checkNotNull(grammarNextPractice)
        grammarSpeakingPresenterInput.presentActivityResult(grammarNextPractice)
        presenter.close()
    }
    fun playUserAudio(): Unit {
        if (recordedAudioPath.length() > 0) {
        isUserAudioPlaying = true
        presenter.presentReplayUserAudioButtonState(true)
        val mediaPlayer: MediaPlayer = MediaPlayer()
        userMediaPlayer = mediaPlayer
        Intrinsics.checkNotNull(mediaPlayer)
        mediaPlayer.setOnCompletionListener(MediaPlayer.OnCompletionListener() {                 override // android.media.MediaPlayer.OnCompletionListener
        void onCompletion(MediaPlayer mediaPlayer2) {
        GrammarSpeakingInteractor.playUserAudio$lambda$0(GrammarSpeakingInteractor.this, mediaPlayer2)
        })
        val mediaPlayer2: MediaPlayer = userMediaPlayer
        Intrinsics.checkNotNull(mediaPlayer2)
        mediaPlayer2.setOnErrorListener(MediaPlayer.OnErrorListener() {                 override // android.media.MediaPlayer.OnErrorListener
        boolean onError(MediaPlayer mediaPlayer3, int i, int i2) {
        boolean playUserAudio$lambda$1
        playUserAudio$lambda$1 = GrammarSpeakingInteractor.playUserAudio$lambda$1(GrammarSpeakingInteractor.this, mediaPlayer3, i, i2)
        return playUserAudio$lambda$1
        })
        val mediaPlayer3: MediaPlayer = userMediaPlayer
        Intrinsics.checkNotNull(mediaPlayer3)
        mediaPlayer3.setAudioAttributes(AudioAttributes.Builder().setContentType(2).setUsage(1).build())
        try {
        val mediaPlayer4: MediaPlayer = userMediaPlayer
        Intrinsics.checkNotNull(mediaPlayer4)
        mediaPlayer4.setDataSource(recordedAudioPath)
        val mediaPlayer5: MediaPlayer = userMediaPlayer
        Intrinsics.checkNotNull(mediaPlayer5)
        mediaPlayer5.setOnPreparedListener(MediaPlayer.OnPreparedListener() {                     override // android.media.MediaPlayer.OnPreparedListener
        void onPrepared(MediaPlayer mediaPlayer6) {
        mediaPlayer6.start()
        })
        val mediaPlayer6: MediaPlayer = userMediaPlayer
        Intrinsics.checkNotNull(mediaPlayer6)
        mediaPlayer6.prepareAsync()
        } catch (IOException unused) {
    }
    private var false: return
    fun stopUserAudio(): Unit {
        MediaPlayer mediaPlayer
        isUserAudioPlaying = false
        presenter.presentReplayUserAudioButtonState(false)
        try {
        val mediaPlayer2: MediaPlayer = userMediaPlayer
        if (mediaPlayer2 != null && mediaPlayer2.isPlaying() && (mediaPlayer = userMediaPlayer) != null) {
        mediaPlayer.stop()
        val mediaPlayer3: MediaPlayer = userMediaPlayer
        if (mediaPlayer3 != null) {
        mediaPlayer3.reset()
        val mediaPlayer4: MediaPlayer = userMediaPlayer
        if (mediaPlayer4 != null) {
        mediaPlayer4.release()
        userMediaPlayer = null
        } catch (Exception unused) {
        val mediaPlayer5: MediaPlayer = userMediaPlayer
        if (mediaPlayer5 != null) {
        mediaPlayer5.release()
        userMediaPlayer = null
        } catch (Throwable th) {
        val mediaPlayer6: MediaPlayer = userMediaPlayer
        if (mediaPlayer6 != null) {
        mediaPlayer6.release()
        userMediaPlayer = null
        throw th
    }
}
