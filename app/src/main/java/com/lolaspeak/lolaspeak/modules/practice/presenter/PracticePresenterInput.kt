package com.lolaspeak.lolaspeak.modules.practice.presenter

import com.lolaspeak.lolaspeak.modules.favoritesadd.model.FavoritesWordsAddedSource
import com.lolaspeak.lolaspeak.modules.practice.model.PracticeMode
import com.lolaspeak.lolaspeak.modules.practice.model.PracticeState
import com.lolaspeak.lolaspeak.modules.practice.services.SubtitlesService
import com.lolaspeak.lolaspeak.modules.words.model.WordsCollectionKind
import com.lolaspeak.lolaspeak.networking.model.practice.SegmentData
import com.lolaspeak.lolaspeak.networking.model.practice.WordIndex

interface PracticePresenterInput {
    fun backToEpisodeInfo()
    fun congratulate()
    fun destroy()
    fun leaveEpisode()
    fun pauseAudio()
    fun playAudio(index: Int)
    fun prepareAudioTracks(segments: List<SegmentData>)
    fun presentActivityResult(result: Int)
    fun presentAlignedText(index: Int)
    fun presentAudioProgress(progress: Int)
    fun presentAudioWave(amplitude: Int)
    fun presentCloseMenu(visible: Boolean)
    fun presentCounter(counter: String, isOscarMode: Boolean)
    fun presentCurrentMode(mode: PracticeMode)
    fun presentCurrentModeLabel(mode: PracticeMode)
    fun presentCurrentProgress(progress: Int)
    fun presentCurrentState(state: PracticeState, mode: PracticeMode)
    fun presentFavoritesButton(visible: Boolean)
    fun presentFavoritesScreen(
        episodeId: Int,
        episodeTitle: String,
        episodeSubtitle: String,
        wordsAddedSource: FavoritesWordsAddedSource,
        packId: Int,
        packTitle: String,
        wordsCollectionKind: WordsCollectionKind,
        wordsUserPackId: Int
    )
    fun presentFirstEpisodeLocalVideo()

    /** Audio-only episode: the episode picture stands in for the video. */
    fun presentEpisodeCover(episodeId: Int)
    fun presentHiddenWords(indices: List<WordIndex>)
    fun presentIssueReportModal(episodeId: Int)
    fun presentModesSetting(visible: Boolean)
    fun presentPracticeModeTooltip()
    fun presentPressToSpeakWizard(visible: Boolean)
    fun presentRateState(active: Boolean)
    fun presentRecognitionPhrase(indices: List<WordIndex>, hiddenIndices: List<WordIndex>)
    fun presentRepeat()
    fun presentRewardActivity(
        episodeId: Int,
        episodeTitle: String,
        quality: Int,
        isOscarMode: Boolean,
        isTrainingMode: Boolean,
        episodesCount: Int,
        finishedEpisodesCount: Int,
        successVideoUrl: String,
        pronunciationScore: Int,
        smoothness: Int,
        intonation: Int
    )
    fun presentSegmentProgress(percent: Float)
    fun presentSettingMenu(active: Boolean, translation: Boolean, parentPhrases: Boolean, translationIsNeeded: Boolean)
    fun presentShuffleMode(enabled: Boolean)
    fun presentSpeakAnimation(active: Boolean)
    fun presentSubtitles(subtitles: SubtitlesService.Subtitles)
    fun presentSubtitlesSettingsWizard()
    fun presentTextToSpeech(text: String)
    fun presentTextToSpeechEnabled(enabled: Boolean)
    fun presentTooFastWizard(visible: Boolean)
    fun presentVideo(url: String)
    fun presentWordsCollectionSelector()
    fun seekVideoTo(milliseconds: Int)
}
