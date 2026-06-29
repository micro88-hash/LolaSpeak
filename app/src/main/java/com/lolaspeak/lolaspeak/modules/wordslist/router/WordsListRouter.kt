package com.lolaspeak.lolaspeak.modules.wordslist.router

import android.content.Intent
import androidx.activity.result.ActivityResultLauncher
import com.lolaspeak.lolaspeak.components.DailyWordsWidgetModal
import com.lolaspeak.lolaspeak.components.FiveStarRateModal
import com.lolaspeak.lolaspeak.modules.feedback.fragment.FeedbackFragment
import com.lolaspeak.lolaspeak.modules.feedback.model.FeedbackDialogKind
import com.lolaspeak.lolaspeak.modules.paywall.activity.PaywallActivity
import com.lolaspeak.lolaspeak.modules.sortkindselector.fragment.SortKindSelectorFragment
import com.lolaspeak.lolaspeak.modules.sortkindselector.model.SortKindItem
import com.lolaspeak.lolaspeak.modules.winbackoffer.activity.WinbackOfferActivity
import com.lolaspeak.lolaspeak.modules.words.model.WordsCollectionKind
import com.lolaspeak.lolaspeak.modules.wordscollectiondata.activity.WordsCollectionDataActivity
import com.lolaspeak.lolaspeak.modules.wordslist.activity.WordsListActivity
import com.lolaspeak.lolaspeak.modules.wordslist.components.WordInReviewHint
import com.lolaspeak.lolaspeak.modules.wordslist.components.WordsUserPackMenuModal
import com.lolaspeak.lolaspeak.modules.wordspractice.activity.WordsPracticeActivity
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.model.Source
import java.lang.ref.WeakReference
import java.util.List
import kotlin.collections.CollectionsKt
class WordsListRouter : WordsListRouterInput {
    private var xi: ,
    fun WordsListRouter(activity: WeakReference<WordsListActivity>): public {
        activity = activity
    }
    fun close(): Unit {
        val wordsListActivity: WordsListActivity = activity.get()
        if (wordsListActivity != null) {
        wordsListActivity.finish()
    }
    fun openSortModal(sortOptions: List<SortKindItem>): Unit {
        val wordsListActivity: WordsListActivity = activity.get()
        if (wordsListActivity != null) {
        SortKindSelectorFragment.INSTANCE.newInstance(sortOptions).show(wordsListActivity.getSupportFragmentManager(), SortKindSelectorFragment.TAG)
    }
    fun openWordsPractice(launcher: ActivityResultLauncher<Intent>, wordsCollectionKind: WordsCollectionKind, selectedWords: List<Integer>, packId: Int, difficulty: String, wordsCount: Int): Unit {
        val wordsListActivity: WordsListActivity = activity.get()
        if (wordsListActivity != null) {
        val intent: Intent = Intent(wordsListActivity, (Class<?>) WordsPracticeActivity.class)
        intent.putExtra("ACTIVITY_SOURCE_EXTRA", Source.WORDS)
        intent.putExtra("WORDS_COLLECTION_KIND_EXTRA", wordsCollectionKind)
        intent.putExtra("WORDS_TO_LEARN_EXTRA", toIntArray(selectedWords))
        intent.putExtra("PACK_ID_EXTRA", packId)
        intent.putExtra("DIFFICULTY_EXTRA", difficulty)
        intent.putExtra("WORDS_COUNT_EXTRA", wordsCount)
        launcher.launch(intent)
    }
    fun openFiveStarRateModal(): Unit {
        val wordsListActivity: WordsListActivity = activity.get()
        if (wordsListActivity != null) {
        FiveStarRateModal.INSTANCE.newInstance(true, FiveStarRateModal.JourneyItemTypeSettingsMode.HIDDEN, null).show(wordsListActivity.getSupportFragmentManager(), FiveStarRateModal.TAG)
    }
    fun openFirstWordsFeedbackModal(packId: Int): Unit {
        val wordsListActivity: WordsListActivity = activity.get()
        if (wordsListActivity != null) {
        FeedbackFragment.Companion.newInstance$default(FeedbackFragment.INSTANCE, FeedbackDialogKind.FEEDBACK_WORDS, null, null, null, null, Integer.valueOf(packId), null, null, null, null, null, null, 4062, null).show(wordsListActivity.getSupportFragmentManager(), FeedbackFragment.TAG)
    }
    fun openDailyWordsWidgetModal(): Unit {
        val wordsListActivity: WordsListActivity = activity.get()
        if (wordsListActivity != null) {
        DailyWordsWidgetModal.Companion.newInstance$default(DailyWordsWidgetModal.INSTANCE, false, 1, null).show(wordsListActivity.getSupportFragmentManager(), DailyWordsWidgetModal.TAG)
    }
    fun openWordInReviewHint(): Unit {
        val wordsListActivity: WordsListActivity = activity.get()
        if (wordsListActivity != null) {
        WordInReviewHint.INSTANCE.newInstance().show(wordsListActivity.getSupportFragmentManager(), WordInReviewHint.TAG)
    }
    fun openWordsUserPackMenuModal(): Unit {
        val wordsListActivity: WordsListActivity = activity.get()
        if (wordsListActivity != null) {
        WordsUserPackMenuModal.INSTANCE.newInstance().show(wordsListActivity.getSupportFragmentManager(), WordsUserPackMenuModal.TAG)
    }
    fun openRenameCollection(launcher: ActivityResultLauncher<Intent>, packId: Int, packTitle: String, packEmoji: String): Unit {
        val wordsListActivity: WordsListActivity = activity.get()
        if (wordsListActivity != null) {
        val intent: Intent = Intent(wordsListActivity, (Class<?>) WordsCollectionDataActivity.class)
        intent.putExtra("PACK_ID_EXTRA", packId)
        intent.putExtra("PACK_TITLE_EXTRA", packTitle)
        intent.putExtra("PACK_EMOJI_EXTRA", packEmoji)
        launcher.launch(intent)
    }
    fun openPaywall(): Unit {
        val wordsListActivity: WordsListActivity = activity.get()
        if (wordsListActivity != null) {
        val intent: Intent = Intent(wordsListActivity, (Class<?>) PaywallActivity.class)
        intent.putExtra("ACTIVITY_SOURCE_EXTRA", Source.WORDS)
        wordsListActivity.startActivity(intent)
    }
    fun openWinbackOffer(): Unit {
        val wordsListActivity: WordsListActivity = activity.get()
        if (wordsListActivity != null) {
        val intent: Intent = Intent(wordsListActivity, (Class<?>) WinbackOfferActivity.class)
        intent.putExtra("ACTIVITY_SOURCE_EXTRA", Source.WORDS)
        intent.putExtra(WinbackOfferActivity.IS_FIRST_OFFER_EXTRA, false)
        wordsListActivity.startActivity(intent)
    }
}
