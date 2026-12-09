package com.lolaspeak.lolaspeak.modules.practice.router

import android.content.Intent
import androidx.activity.result.ActivityResultLauncher
import com.lolaspeak.lolaspeak.modules.favoritesadd.activity.FavoritesAddActivity
import com.lolaspeak.lolaspeak.modules.favoritesadd.model.FavoritesWordsAddedSource
import com.lolaspeak.lolaspeak.modules.feedback.fragment.FeedbackFragment
import com.lolaspeak.lolaspeak.modules.feedback.model.FeedbackDialogKind
import com.lolaspeak.lolaspeak.modules.feedback.model.IssueReportSource
import com.lolaspeak.lolaspeak.modules.practice.activity.PracticeActivity
import com.lolaspeak.lolaspeak.modules.reward.activity.RewardActivity
import com.lolaspeak.lolaspeak.modules.words.model.WordsCollectionKind
import com.lolaspeak.lolaspeak.modules.wordscollectionlist.activity.WordsCollectionListActivity
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.model.Source
import java.lang.ref.WeakReference

class PracticeRouter(
    private val activity: WeakReference<PracticeActivity>
) : PracticeRouterInput {

    override fun finishEpisode() {
        activity.get()!!.finish()
    }

    override fun goToReward(
        launcher: ActivityResultLauncher<Intent>,
        episodeId: Int,
        episodeName: String,
        quality: Int,
        isOscarMode: Boolean,
        improveEpisodesPronunciation: Boolean,
        episodesCount: Int,
        finishedEpisodesCount: Int,
        courseTitle: String,
        pronunciationScore: Int,
        smoothness: Int,
        intonation: Int
    ) {
        val practiceActivity = activity.get() ?: return
        val intent = Intent(practiceActivity, RewardActivity::class.java)
        intent.putExtra(RewardActivity.EPISODE_ID_EXTRA, episodeId)
        intent.putExtra(RewardActivity.EPISODE_NAME_EXTRA, episodeName)
        intent.putExtra(RewardActivity.QUALITY_EXTRA, quality)
        intent.putExtra(RewardActivity.IS_OSCAR_MODE_EXTRA, isOscarMode)
        intent.putExtra(RewardActivity.IMPROVE_EPISODES_PRONUNCIATION_EXTRA, improveEpisodesPronunciation)
        intent.putExtra(RewardActivity.FINISHED_EPISODES_COUNT_EXTRA, finishedEpisodesCount)
        intent.putExtra(RewardActivity.EPISODES_COUNT_EXTRA, episodesCount)
        intent.putExtra(RewardActivity.COURSE_TITLE_EXTRA, courseTitle)
        intent.putExtra(RewardActivity.PRONUNCIATION_SCORE_EXTRA, pronunciationScore)
        intent.putExtra(RewardActivity.SMOOTHNESS_EXTRA, smoothness)
        intent.putExtra(RewardActivity.INTONATION_EXTRA, intonation)
        launcher.launch(intent)
    }

    override fun openIssueReportModal(episodeId: Int) {
        if (activity.get() == null) {
            return
        }
        FeedbackFragment.newInstance(
            FeedbackDialogKind.REPORT,
            null,
            null,
            null,
            IssueReportSource.EPISODES,
            episodeId,
            null,
            null,
            null,
            null,
            null,
            null
        ).show(activity.get()!!.supportFragmentManager, FeedbackFragment.TAG)
    }

    override fun openFavoritesScreen(
        launcher: ActivityResultLauncher<Intent>,
        phraseId: Int,
        phraseText: String,
        phraseTranslation: String,
        wordsAddedSource: FavoritesWordsAddedSource,
        episodeId: Int,
        courseName: String,
        wordsCollectionKind: WordsCollectionKind,
        wordsUserPackId: Int
    ) {
        val practiceActivity = activity.get() ?: return
        val intent = Intent(practiceActivity, FavoritesAddActivity::class.java)
        intent.putExtra(FavoritesAddActivity.PHRASE_ID_EXTRA, phraseId)
        intent.putExtra(FavoritesAddActivity.PHRASE_TEXT_EXTRA, phraseText)
        intent.putExtra(FavoritesAddActivity.PHRASE_TRANSLATION_EXTRA, phraseTranslation)
        intent.putExtra(FavoritesAddActivity.WORDS_ADDED_SOURCE_EXTRA, wordsAddedSource)
        intent.putExtra(FavoritesAddActivity.EPISODE_ID_EXTRA, episodeId)
        intent.putExtra(FavoritesAddActivity.COURSE_NAME_EXTRA, courseName)
        intent.putExtra(FavoritesAddActivity.WORDS_COLLECTION_KIND_EXTRA, wordsCollectionKind)
        intent.putExtra(FavoritesAddActivity.WORDS_USER_PACK_ID_EXTRA, wordsUserPackId)
        launcher.launch(intent)
    }

    override fun openWordsCollectionSelector(launcher: ActivityResultLauncher<Intent>) {
        val practiceActivity = activity.get() ?: return
        val intent = Intent(practiceActivity, WordsCollectionListActivity::class.java)
        intent.putExtra(WordsCollectionListActivity.ACTIVITY_SOURCE_EXTRA, Source.EPISODE)
        launcher.launch(intent)
    }
}
