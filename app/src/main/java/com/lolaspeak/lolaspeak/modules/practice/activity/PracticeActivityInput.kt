package com.lolaspeak.lolaspeak.modules.practice.activity

import com.lolaspeak.lolaspeak.modules.favoritesadd.model.FavoritesWordsAddedSource
import com.lolaspeak.lolaspeak.modules.practice.model.PracticeMode
import com.lolaspeak.lolaspeak.modules.practice.model.PracticeState
import com.lolaspeak.lolaspeak.modules.practice.services.SubtitlesService
import com.lolaspeak.lolaspeak.modules.words.model.WordsCollectionKind
import com.lolaspeak.lolaspeak.networking.model.practice.WordIndex

interface PracticeActivityInput {
    fun backToEpisodeInfo()
    fun congratulate()
    fun destroy()
    fun displayActivityResult(result: Int)
    fun displayAlignedText(position: Int)
    fun displayAudioProgress(progress: Int)
    fun displayAudioWave(amplitude: Int)
    fun displayCloseMenu(visible: Boolean)
    fun displayCounter(current: String, total: String)
    fun displayCurrentProgress(progress: Int)
    fun displayCurrentState(state: PracticeState, mode: PracticeMode)
    fun displayFavoritesButton(visible: Boolean)
    fun displayFavoritesScreen(
        episodeId: Int,
        phraseId: String,
        phraseText: String,
        source: FavoritesWordsAddedSource,
        wordId: Int,
        wordText: String,
        collectionKind: WordsCollectionKind,
        collectionId: Int
    )
    fun displayFirstEpisodeLocalVideo()

    fun displayEpisodeCover(episodeId: Int)
    fun displayHiddenWords(words: List<WordIndex>)
    fun displayIssueReportModal(episodeId: Int)
    fun displayMode(mode: PracticeMode)
    fun displayModeLabel(mode: PracticeMode)
    fun displayModesSetting(visible: Boolean)
    fun displayPracticeModeTooltip()
    fun displayPressToSpeakWizard(visible: Boolean)
    fun displayRateState(visible: Boolean)
    fun displayRecognitionPhrase(correct: List<WordIndex>, incorrect: List<WordIndex>)
    fun displayRewardActivity(
        episodeId: Int,
        episodeName: String,
        quality: Int,
        finished: Boolean,
        tipsPassed: Boolean,
        tipsCount: Int,
        tipsWithProgress: Int,
        courseId: String,
        pronunciationScore: Int,
        pronunciationPassed: Int,
        readAndSpeakOnly: Int
    )
    fun displaySegmentProgress(progress: Float)
    fun displaySettingMenu(
        subtitlesVisible: Boolean,
        audioVisible: Boolean,
        modesVisible: Boolean,
        shuffleVisible: Boolean
    )
    fun displayShuffleMode(enabled: Boolean)
    fun displaySpeakAnimation(visible: Boolean)
    fun displaySubtitles(subtitles: SubtitlesService.Subtitles)
    fun displaySubtitlesSettingsWizard()
    fun displayTooFastWizard(visible: Boolean)
    fun displayVideo(url: String)
    fun displayWordsCollectionSelector()
    fun leaveEpisode()
    fun pauseAudio()
    fun playAudio(trackIndex: Int)
    fun prepareAudioTracks(tracks: Map<Int, String>)
    fun repeatEpisode()
    fun seekVideoTo(positionMs: Int)
    fun setTextToSpeechEnabled(enabled: Boolean)
    fun textToSpeech(text: String)
}
