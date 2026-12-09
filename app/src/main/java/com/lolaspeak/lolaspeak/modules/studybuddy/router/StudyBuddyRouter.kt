package com.lolaspeak.lolaspeak.modules.studybuddy.router

import android.content.Intent
import androidx.activity.result.ActivityResultLauncher
import com.lolaspeak.lolaspeak.modules.favoritesadd.activity.FavoritesAddActivity
import com.lolaspeak.lolaspeak.modules.favoritesadd.model.FavoritesWordsAddedSource
import com.lolaspeak.lolaspeak.modules.feedback.fragment.FeedbackFragment
import com.lolaspeak.lolaspeak.modules.feedback.model.FeedbackDialogKind
import com.lolaspeak.lolaspeak.modules.feedback.model.IssueReportSource
import com.lolaspeak.lolaspeak.modules.grammardetails.activity.GrammarDetailsActivity
import com.lolaspeak.lolaspeak.modules.studybuddy.activity.StudyBuddyActivity
import com.lolaspeak.lolaspeak.modules.studybuddyreward.activity.StudyBuddyRewardActivity
import com.lolaspeak.lolaspeak.modules.studybuddyreward.model.StudyBuddyResultItem
import com.lolaspeak.lolaspeak.modules.words.model.WordsCollectionKind
import com.lolaspeak.lolaspeak.modules.wordscollectionlist.activity.WordsCollectionListActivity
import com.lolaspeak.lolaspeak.networking.model.practice.WordIndex
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.model.Source
import java.lang.ref.WeakReference

class StudyBuddyRouter(
    private val activity: WeakReference<StudyBuddyActivity>
) : StudyBuddyRouterInput {

    override fun close() {
        activity.get()?.finish()
    }

    override fun openRewardScreen(
        launcher: ActivityResultLauncher<Intent>,
        resultItems: List<StudyBuddyResultItem>
    ) {
        val studyBuddyActivity = activity.get() ?: return
        val intent = Intent(studyBuddyActivity, StudyBuddyRewardActivity::class.java)
        intent.putParcelableArrayListExtra(
            StudyBuddyRewardActivity.RESULT_ITEMS_EXTRA,
            ArrayList(resultItems)
        )
        launcher.launch(intent)
    }

    override fun openWordsCollectionSelector(launcher: ActivityResultLauncher<Intent>) {
        val studyBuddyActivity = activity.get() ?: return
        val intent = Intent(studyBuddyActivity, WordsCollectionListActivity::class.java)
        intent.putExtra(WordsCollectionListActivity.ACTIVITY_SOURCE_EXTRA, Source.BUDDY)
        launcher.launch(intent)
    }

    override fun openFavoritesScreen(
        phraseText: String,
        wordsCollectionKind: WordsCollectionKind,
        wordsUserPackId: Int
    ) {
        val studyBuddyActivity = activity.get() ?: return
        val intent = Intent(studyBuddyActivity, FavoritesAddActivity::class.java)
        intent.putExtra(FavoritesAddActivity.PHRASE_TEXT_EXTRA, phraseText)
        intent.putExtra(FavoritesAddActivity.WORDS_ADDED_SOURCE_EXTRA, FavoritesWordsAddedSource.BUDDY)
        intent.putExtra(FavoritesAddActivity.WORDS_COLLECTION_KIND_EXTRA, wordsCollectionKind)
        intent.putExtra(FavoritesAddActivity.WORDS_USER_PACK_ID_EXTRA, wordsUserPackId)
        studyBuddyActivity.startActivity(intent)
    }

    override fun openMistakeDetails(
        originalText: String,
        originalTextEnglish: String,
        recognizedText: String,
        correctedText: String,
        mistakeIndices: List<WordIndex>,
        improvedIndices: List<WordIndex>,
        incorrectMeaning: Boolean
    ) {
        val studyBuddyActivity = activity.get() ?: return
        val intent = Intent(studyBuddyActivity, GrammarDetailsActivity::class.java)
        intent.putExtra(GrammarDetailsActivity.ACTIVITY_SOURCE_EXTRA, Source.BUDDY)
        intent.putExtra(GrammarDetailsActivity.ORIGINAL_TEXT_EXTRA, originalText)
        intent.putExtra(GrammarDetailsActivity.ORIGINAL_TEXT_ENGLISH_EXTRA, originalTextEnglish)
        intent.putExtra(GrammarDetailsActivity.RECOGNIZED_TEXT_EXTRA, recognizedText)
        intent.putExtra(GrammarDetailsActivity.TARGET_TEXT_EXTRA, correctedText)
        intent.putParcelableArrayListExtra(
            GrammarDetailsActivity.MISTAKE_INDICES_EXTRA,
            ArrayList(mistakeIndices)
        )
        intent.putParcelableArrayListExtra(
            GrammarDetailsActivity.IMPROVED_INDICES_EXTRA,
            ArrayList(improvedIndices)
        )
        intent.putExtra(GrammarDetailsActivity.INCORRECT_MEANING_EXTRA, incorrectMeaning)
        studyBuddyActivity.startActivity(intent)
    }

    override fun openIssueReportModal(wordId: Int?, phraseId: Int?) {
        val studyBuddyActivity = activity.get() ?: return
        FeedbackFragment.newInstance(
            FeedbackDialogKind.REPORT,
            null,
            null,
            null,
            IssueReportSource.BUDDY,
            null,
            null,
            null,
            null,
            null,
            wordId,
            phraseId
        ).show(studyBuddyActivity.supportFragmentManager, FeedbackFragment.TAG)
    }
}
