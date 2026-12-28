package com.lolaspeak.lolaspeak.modules.practice.presenter

import android.app.Activity
import com.lolaspeak.lolaspeak.R
import com.lolaspeak.lolaspeak.modules.favoritesadd.model.FavoritesWordsAddedSource
import com.lolaspeak.lolaspeak.modules.practice.activity.PracticeActivityInput
import com.lolaspeak.lolaspeak.modules.practice.model.PracticeMode
import com.lolaspeak.lolaspeak.modules.practice.model.PracticeState
import com.lolaspeak.lolaspeak.modules.practice.services.SubtitlesService
import com.lolaspeak.lolaspeak.modules.words.model.WordsCollectionKind
import com.lolaspeak.lolaspeak.networking.model.practice.SegmentData
import com.lolaspeak.lolaspeak.networking.model.practice.WordIndex
import java.lang.ref.WeakReference

class PracticePresenter(
    private val activity: WeakReference<PracticeActivityInput>
) : PracticePresenterInput {

    override fun presentVideo(url: String) {
        if (activity.get() == null) {
            return
        }
        activity.get()!!.displayVideo(url)
    }

    override fun presentEpisodeCover(episodeId: Int) {
        activity.get()?.displayEpisodeCover(episodeId)
    }

    override fun presentFirstEpisodeLocalVideo() {
        if (activity.get() == null) {
            return
        }
        activity.get()!!.displayFirstEpisodeLocalVideo()
    }

    override fun presentPressToSpeakWizard(visible: Boolean) {
        if (activity.get() == null) {
            return
        }
        activity.get()!!.displayPressToSpeakWizard(visible)
    }

    override fun presentSubtitlesSettingsWizard() {
        if (activity.get() == null) {
            return
        }
        activity.get()!!.displaySubtitlesSettingsWizard()
    }

    override fun presentAlignedText(index: Int) {
        if (activity.get() == null) {
            return
        }
        activity.get()!!.displayAlignedText(index)
    }

    override fun presentFavoritesScreen(
        episodeId: Int,
        episodeTitle: String,
        episodeSubtitle: String,
        wordsAddedSource: FavoritesWordsAddedSource,
        packId: Int,
        packTitle: String,
        wordsCollectionKind: WordsCollectionKind,
        wordsUserPackId: Int
    ) {
        if (activity.get() == null) {
            return
        }
        activity.get()!!.displayFavoritesScreen(
            episodeId,
            episodeTitle,
            episodeSubtitle,
            wordsAddedSource,
            packId,
            packTitle,
            wordsCollectionKind,
            wordsUserPackId
        )
    }

    override fun presentFavoritesButton(visible: Boolean) {
        if (activity.get() == null) {
            return
        }
        activity.get()!!.displayFavoritesButton(visible)
    }

    override fun presentActivityResult(result: Int) {
        if (activity.get() == null) {
            return
        }
        activity.get()!!.displayActivityResult(result)
    }

    override fun presentPracticeModeTooltip() {
        if (activity.get() == null) {
            return
        }
        activity.get()!!.displayPracticeModeTooltip()
    }

    override fun presentWordsCollectionSelector() {
        if (activity.get() == null) {
            return
        }
        activity.get()!!.displayWordsCollectionSelector()
    }

    override fun prepareAudioTracks(segments: List<SegmentData>) {
        if (activity.get() == null) {
            return
        }
        val tracks = HashMap<Int, String>()
        var index = 0
        for (segmentData in segments) {
            if (segmentData.recognition && segmentData.subtitlesAudio != null) {
                tracks[index] = segmentData.subtitlesAudio
            }
            index++
        }
        activity.get()!!.prepareAudioTracks(tracks)
    }

    override fun presentCurrentProgress(progress: Int) {
        if (activity.get() == null) {
            return
        }
        activity.get()!!.displayCurrentProgress(progress)
    }

    override fun presentCurrentMode(mode: PracticeMode) {
        if (activity.get() == null) {
            return
        }
        activity.get()!!.displayMode(mode)
    }

    override fun presentCurrentModeLabel(mode: PracticeMode) {
        if (activity.get() == null) {
            return
        }
        activity.get()!!.displayModeLabel(mode)
    }

    override fun presentSubtitles(subtitles: SubtitlesService.Subtitles) {
        if (activity.get() == null) {
            return
        }
        activity.get()!!.displaySubtitles(subtitles)
    }

    override fun presentCurrentState(state: PracticeState, mode: PracticeMode) {
        if (activity.get() == null) {
            return
        }
        activity.get()!!.displayCurrentState(state, mode)
    }

    override fun presentSegmentProgress(percent: Float) {
        if (activity.get() == null) {
            return
        }
        activity.get()!!.displaySegmentProgress(percent)
    }

    override fun seekVideoTo(milliseconds: Int) {
        if (activity.get() == null) {
            return
        }
        activity.get()!!.seekVideoTo(milliseconds)
    }

    override fun presentRecognitionPhrase(indices: List<WordIndex>, hiddenIndices: List<WordIndex>) {
        if (activity.get() == null) {
            return
        }
        activity.get()!!.displayRecognitionPhrase(indices, hiddenIndices)
    }

    override fun presentSpeakAnimation(active: Boolean) {
        if (activity.get() == null) {
            return
        }
        activity.get()!!.displaySpeakAnimation(active)
    }

    override fun presentRateState(active: Boolean) {
        if (activity.get() == null) {
            return
        }
        activity.get()!!.displayRateState(active)
    }

    override fun playAudio(index: Int) {
        if (activity.get() == null) {
            return
        }
        activity.get()!!.playAudio(index)
    }

    override fun presentAudioWave(amplitude: Int) {
        if (activity.get() == null) {
            return
        }
        activity.get()!!.displayAudioWave(amplitude)
    }

    override fun pauseAudio() {
        if (activity.get() == null) {
            return
        }
        activity.get()!!.pauseAudio()
    }

    override fun presentAudioProgress(progress: Int) {
        if (activity.get() == null) {
            return
        }
        activity.get()!!.displayAudioProgress(progress)
    }

    override fun presentHiddenWords(indices: List<WordIndex>) {
        if (activity.get() == null) {
            return
        }
        activity.get()!!.displayHiddenWords(indices)
    }

    override fun presentCloseMenu(visible: Boolean) {
        if (activity.get() == null) {
            return
        }
        activity.get()!!.displayCloseMenu(visible)
    }

    override fun presentSettingMenu(
        active: Boolean,
        translation: Boolean,
        parentPhrases: Boolean,
        translationIsNeeded: Boolean
    ) {
        if (activity.get() == null) {
            return
        }
        activity.get()!!.displaySettingMenu(active, translation, parentPhrases, translationIsNeeded)
    }

    override fun leaveEpisode() {
        if (activity.get() == null) {
            return
        }
        activity.get()!!.leaveEpisode()
    }

    override fun presentModesSetting(visible: Boolean) {
        if (activity.get() == null) {
            return
        }
        activity.get()!!.displayModesSetting(visible)
    }

    override fun destroy() {
        if (activity.get() == null) {
            return
        }
        activity.get()!!.destroy()
    }

    override fun presentShuffleMode(enabled: Boolean) {
        if (activity.get() == null) {
            return
        }
        activity.get()!!.displayShuffleMode(enabled)
    }

    override fun congratulate() {
        if (activity.get() == null) {
            return
        }
        activity.get()!!.congratulate()
    }

    override fun backToEpisodeInfo() {
        if (activity.get() == null) {
            return
        }
        activity.get()!!.backToEpisodeInfo()
    }

    override fun presentRewardActivity(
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
    ) {
        if (activity.get() == null) {
            return
        }
        activity.get()!!.displayRewardActivity(
            episodeId,
            episodeTitle,
            quality,
            isOscarMode,
            isTrainingMode,
            episodesCount,
            finishedEpisodesCount,
            successVideoUrl,
            pronunciationScore,
            smoothness,
            intonation
        )
    }

    override fun presentCounter(counter: String, isOscarMode: Boolean) {
        if (activity.get() == null) {
            return
        }
        val label = if (isOscarMode) {
            (activity.get() as Activity).resources.getString(R.string.screen_episodes_countdown_oscar_title)
        } else {
            (activity.get() as Activity).resources.getString(R.string.screen_episodes_countdown_training_title)
        }
        activity.get()!!.displayCounter(counter, label)
    }

    override fun presentRepeat() {
        if (activity.get() == null) {
            return
        }
        activity.get()!!.repeatEpisode()
    }

    override fun presentTextToSpeech(text: String) {
        if (activity.get() == null) {
            return
        }
        activity.get()!!.textToSpeech(text)
    }

    override fun presentTextToSpeechEnabled(enabled: Boolean) {
        if (activity.get() == null) {
            return
        }
        activity.get()!!.setTextToSpeechEnabled(enabled)
    }

    override fun presentTooFastWizard(visible: Boolean) {
        if (activity.get() == null) {
            return
        }
        activity.get()!!.displayTooFastWizard(visible)
    }

    override fun presentIssueReportModal(episodeId: Int) {
        if (activity.get() == null) {
            return
        }
        activity.get()!!.displayIssueReportModal(episodeId)
    }
}
