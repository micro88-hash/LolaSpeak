package com.lolaspeak.lolaspeak.modules.pronunciation.router

import android.content.Intent
import androidx.activity.result.ActivityResultLauncher
import com.lolaspeak.lolaspeak.modules.favoritesadd.activity.FavoritesAddActivity
import com.lolaspeak.lolaspeak.modules.favoritesadd.model.FavoritesWordsAddedSource
import com.lolaspeak.lolaspeak.modules.feedback.fragment.FeedbackFragment
import com.lolaspeak.lolaspeak.modules.feedback.model.FeedbackDialogKind
import com.lolaspeak.lolaspeak.modules.feedback.model.IssueReportSource
import com.lolaspeak.lolaspeak.modules.pronunciation.activity.PronunciationActivity
import com.lolaspeak.lolaspeak.modules.pronunciationdetails.activity.PronunciationDetailsActivity
import com.lolaspeak.lolaspeak.modules.words.model.WordsCollectionKind
import com.lolaspeak.lolaspeak.modules.wordscollectionlist.activity.WordsCollectionListActivity
import com.lolaspeak.lolaspeak.networking.model.pronunciation.TranscriptionElement
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.model.Source
import java.lang.ref.WeakReference
import java.util.ArrayList
import java.util.List
import kotlin.collections.CollectionsKt
class PronunciationRouter : PronunciationRouterInput {
    private var xi: ,
    fun PronunciationRouter(activity: WeakReference<PronunciationActivity>): public {
        activity = activity
    }
    fun close(): Unit {
        val pronunciationActivity: PronunciationActivity = activity.get()
        if (pronunciationActivity != null) {
        pronunciationActivity.finish()
    }
    fun openIssueReportModal(phraseId: Int): Unit {
        val pronunciationActivity: PronunciationActivity = activity.get()
        if (pronunciationActivity != null) {
        FeedbackFragment.Companion.newInstance$default(FeedbackFragment.INSTANCE, FeedbackDialogKind.REPORT, null, null, null, IssueReportSource.PHRASES, Integer.valueOf(phraseId), null, null, null, null, null, null, 4046, null).show(pronunciationActivity.getSupportFragmentManager(), FeedbackFragment.TAG)
    }
    fun openPronunciationDetails(phraseText: String, phraseId: Int, phraseTranscription: String, pronunciationResults: List<Float>, sensitivity: Int, transcriptionElements: ArrayList<TranscriptionElement>): Unit {
        val pronunciationActivity: PronunciationActivity = activity.get()
        if (pronunciationActivity != null) {
        val intent: Intent = Intent(pronunciationActivity, (Class<?>) PronunciationDetailsActivity.class)
        intent.putExtra("PHRASE_TEXT_EXTRA", phraseText)
        intent.putExtra("PHRASE_ID_EXTRA", phraseId)
        intent.putExtra(PronunciationDetailsActivity.TRANSCRIPTION_EXTRA, phraseTranscription)
        intent.putExtra(PronunciationDetailsActivity.PRONUNCIATION_RESULTS_EXTRA, toFloatArray(pronunciationResults))
        intent.putExtra(PronunciationDetailsActivity.SENSITIVITY_EXTRA, sensitivity)
        intent.putParcelableArrayListExtra(PronunciationDetailsActivity.TRANSCRIPTION_ELEMENTS_EXTRA, transcriptionElements)
        pronunciationActivity.startActivity(intent)
    }
    fun openFavoritesAdd(phraseId: Int, phraseText: String, translation: String, wordsAddedSource: FavoritesWordsAddedSource, packId: Int, episodeId: Int, wordsCollectionKind: WordsCollectionKind, wordsUserPackId: Int): Unit {
        val pronunciationActivity: PronunciationActivity = activity.get()
        if (pronunciationActivity != null) {
        val intent: Intent = Intent(pronunciationActivity, (Class<?>) FavoritesAddActivity.class)
        intent.putExtra("PHRASE_ID_EXTRA", phraseId)
        intent.putExtra("PHRASE_TEXT_EXTRA", phraseText)
        intent.putExtra(FavoritesAddActivity.PHRASE_TRANSLATION_EXTRA, translation)
        intent.putExtra(FavoritesAddActivity.WORDS_ADDED_SOURCE_EXTRA, wordsAddedSource)
        intent.putExtra(FavoritesAddActivity.PRONUNCIATION_PACK_ID_EXTRA, packId)
        intent.putExtra("EPISODE_ID_EXTRA", episodeId)
        intent.putExtra("WORDS_COLLECTION_KIND_EXTRA", wordsCollectionKind)
        intent.putExtra("WORDS_USER_PACK_ID_EXTRA", wordsUserPackId)
        pronunciationActivity.startActivity(intent)
    }
    fun openWordsCollectionSelector(launcher: ActivityResultLauncher<Intent>): Unit {
        val pronunciationActivity: PronunciationActivity = activity.get()
        if (pronunciationActivity != null) {
        val intent: Intent = Intent(pronunciationActivity, (Class<?>) WordsCollectionListActivity.class)
        intent.putExtra("ACTIVITY_SOURCE_EXTRA", Source.PRONUNCIATION)
        launcher.launch(intent)
    }
}
