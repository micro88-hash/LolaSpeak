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
import java.util.ArrayList
import java.util.List
class StudyBuddyRouter : StudyBuddyRouterInput {
    private var xi: ,
    fun StudyBuddyRouter(activity: WeakReference<StudyBuddyActivity>): public {
        activity = activity
    }
    fun close(): Unit {
        val studyBuddyActivity: StudyBuddyActivity = activity.get()
        if (studyBuddyActivity != null) {
        studyBuddyActivity.finish()
    }
    fun openRewardScreen(launcher: ActivityResultLauncher<Intent>, resultItems: List<StudyBuddyResultItem>): Unit {
        val studyBuddyActivity: StudyBuddyActivity = activity.get()
        if (studyBuddyActivity != null) {
        val intent: Intent = Intent(studyBuddyActivity, (Class<?>) StudyBuddyRewardActivity.class)
        intent.putParcelableArrayListExtra(StudyBuddyRewardActivity.RESULT_ITEMS_EXTRA, ArrayList<>(resultItems))
        launcher.launch(intent)
    }
    fun openWordsCollectionSelector(launcher: ActivityResultLauncher<Intent>): Unit {
        val studyBuddyActivity: StudyBuddyActivity = activity.get()
        if (studyBuddyActivity != null) {
        val intent: Intent = Intent(studyBuddyActivity, (Class<?>) WordsCollectionListActivity.class)
        intent.putExtra("ACTIVITY_SOURCE_EXTRA", Source.BUDDY)
        launcher.launch(intent)
    }
    fun openFavoritesScreen(phraseText: String, wordsCollectionKind: WordsCollectionKind, wordsUserPackId: Int): Unit {
        val studyBuddyActivity: StudyBuddyActivity = activity.get()
        if (studyBuddyActivity != null) {
        val intent: Intent = Intent(studyBuddyActivity, (Class<?>) FavoritesAddActivity.class)
        intent.putExtra("PHRASE_TEXT_EXTRA", phraseText)
        intent.putExtra(FavoritesAddActivity.WORDS_ADDED_SOURCE_EXTRA, FavoritesWordsAddedSource.BUDDY)
        intent.putExtra("WORDS_COLLECTION_KIND_EXTRA", wordsCollectionKind)
        intent.putExtra("WORDS_USER_PACK_ID_EXTRA", wordsUserPackId)
        studyBuddyActivity.startActivity(intent)
    }
    fun openMistakeDetails(originalText: String, originalTextEnglish: String, recognizedText: String, correctedText: String, mistakeIndices: List<WordIndex>, improvedIndices: List<WordIndex>, incorrectMeaning: Boolean): Unit {
        val studyBuddyActivity: StudyBuddyActivity = activity.get()
        if (studyBuddyActivity != null) {
        val intent: Intent = Intent(studyBuddyActivity, (Class<?>) GrammarDetailsActivity.class)
        intent.putExtra("ACTIVITY_SOURCE_EXTRA", Source.BUDDY)
        intent.putExtra(GrammarDetailsActivity.ORIGINAL_TEXT_EXTRA, originalText)
        intent.putExtra(GrammarDetailsActivity.ORIGINAL_TEXT_ENGLISH_EXTRA, originalTextEnglish)
        intent.putExtra(GrammarDetailsActivity.RECOGNIZED_TEXT_EXTRA, recognizedText)
        intent.putExtra(GrammarDetailsActivity.TARGET_TEXT_EXTRA, correctedText)
        intent.putParcelableArrayListExtra(GrammarDetailsActivity.MISTAKE_INDICES_EXTRA, ArrayList<>(mistakeIndices))
        intent.putParcelableArrayListExtra(GrammarDetailsActivity.IMPROVED_INDICES_EXTRA, ArrayList<>(improvedIndices))
        intent.putExtra(GrammarDetailsActivity.INCORRECT_MEANING_EXTRA, incorrectMeaning)
        studyBuddyActivity.startActivity(intent)
    }
    fun openIssueReportModal(wordId: Integer, phraseId: Integer): Unit {
        val studyBuddyActivity: StudyBuddyActivity = activity.get()
        if (studyBuddyActivity != null) {
        FeedbackFragment.Companion.newInstance$default(FeedbackFragment.INSTANCE, FeedbackDialogKind.REPORT, null, null, null, IssueReportSource.BUDDY, null, null, null, null, null, wordId, phraseId, 1006, null).show(studyBuddyActivity.getSupportFragmentManager(), FeedbackFragment.TAG)
    }
}
