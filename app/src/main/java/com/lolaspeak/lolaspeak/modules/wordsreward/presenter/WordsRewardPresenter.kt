package com.lolaspeak.lolaspeak.modules.wordsreward.presenter

import com.lolaspeak.lolaspeak.modules.wordsreward.activity.WordsRewardActivityInput
import com.lolaspeak.lolaspeak.networking.model.words.packs.WordsProgressPackItem
import java.lang.ref.WeakReference

class WordsRewardPresenter(
    private val activity: WeakReference<WordsRewardActivityInput>
) : WordsRewardPresenterInput {

    override fun close() {
        activity.get()?.close()
    }

    override fun presentScore(score: Int) {
        activity.get()?.displayScore(score)
    }

    override fun stopProgressAudio() {
        activity.get()?.stopProgressAudio()
    }

    override fun presentProgressCompletedAudio() {
        activity.get()?.playProgressCompletedAudio()
    }

    override fun presentCompletedWords(newLearned: Int, completed: List<WordsProgressPackItem>) {
        activity.get()?.displayCompletedWords(newLearned, completed)
    }

    override fun presentInProgressWords(newInProgress: Int, inProgress: List<WordsProgressPackItem>) {
        activity.get()?.displayInProgressWords(newInProgress, inProgress)
    }

    override fun presentShowTranslations(value: Boolean) {
        activity.get()?.displayShowTranslations(value)
    }

    override fun presentActivityResult(completedIds: List<Int>) {
        activity.get()?.displayActivityResult(completedIds)
    }
}
