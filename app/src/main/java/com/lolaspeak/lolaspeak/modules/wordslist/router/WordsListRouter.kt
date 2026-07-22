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

class WordsListRouter(
    private val activity: WeakReference<WordsListActivity>
) : WordsListRouterInput {

    override fun close() {
        activity.get()?.finish()
    }

    override fun openSortModal(sortOptions: List<SortKindItem>) {
        val wordsListActivity = activity.get() ?: return
        SortKindSelectorFragment.newInstance(sortOptions)
            .show(wordsListActivity.supportFragmentManager, SortKindSelectorFragment.TAG)
    }

    override fun openWordsPractice(
        launcher: ActivityResultLauncher<Intent>,
        wordsCollectionKind: WordsCollectionKind,
        selectedWords: List<Int>,
        packId: Int,
        difficulty: String,
        wordsCount: Int
    ) {
        val wordsListActivity = activity.get() ?: return
        val intent = Intent(wordsListActivity, WordsPracticeActivity::class.java).apply {
            putExtra(WordsPracticeActivity.ACTIVITY_SOURCE_EXTRA, Source.WORDS)
            putExtra(WordsPracticeActivity.WORDS_COLLECTION_KIND_EXTRA, wordsCollectionKind)
            putExtra(WordsPracticeActivity.WORDS_TO_LEARN_EXTRA, selectedWords.toIntArray())
            putExtra(WordsPracticeActivity.PACK_ID_EXTRA, packId)
            putExtra(WordsPracticeActivity.DIFFICULTY_EXTRA, difficulty)
            putExtra(WordsPracticeActivity.WORDS_COUNT_EXTRA, wordsCount)
        }
        launcher.launch(intent)
    }

    override fun openFiveStarRateModal() {
        val wordsListActivity = activity.get() ?: return
        FiveStarRateModal.newInstance(
            true,
            FiveStarRateModal.JourneyItemTypeSettingsMode.HIDDEN,
            null
        ).show(wordsListActivity.supportFragmentManager, FiveStarRateModal.TAG)
    }

    override fun openFirstWordsFeedbackModal(packId: Int) {
        val wordsListActivity = activity.get() ?: return
        FeedbackFragment.newInstance(
            FeedbackDialogKind.FEEDBACK_WORDS,
            null,
            null,
            null,
            null,
            packId,
            null,
            null,
            null,
            null,
            null,
            null
        ).show(wordsListActivity.supportFragmentManager, FeedbackFragment.TAG)
    }

    override fun openDailyWordsWidgetModal() {
        val wordsListActivity = activity.get() ?: return
        DailyWordsWidgetModal.newInstance()
            .show(wordsListActivity.supportFragmentManager, DailyWordsWidgetModal.TAG)
    }

    override fun openWordInReviewHint() {
        val wordsListActivity = activity.get() ?: return
        WordInReviewHint.newInstance()
            .show(wordsListActivity.supportFragmentManager, WordInReviewHint.TAG)
    }

    override fun openWordsUserPackMenuModal() {
        val wordsListActivity = activity.get() ?: return
        WordsUserPackMenuModal.newInstance()
            .show(wordsListActivity.supportFragmentManager, WordsUserPackMenuModal.TAG)
    }

    override fun openRenameCollection(
        launcher: ActivityResultLauncher<Intent>,
        packId: Int,
        packTitle: String,
        packEmoji: String
    ) {
        val wordsListActivity = activity.get() ?: return
        val intent = Intent(wordsListActivity, WordsCollectionDataActivity::class.java).apply {
            putExtra(WordsCollectionDataActivity.PACK_ID_EXTRA, packId)
            putExtra(WordsCollectionDataActivity.PACK_TITLE_EXTRA, packTitle)
            putExtra(WordsCollectionDataActivity.PACK_EMOJI_EXTRA, packEmoji)
        }
        launcher.launch(intent)
    }

    override fun openPaywall() {
        val wordsListActivity = activity.get() ?: return
        val intent = Intent(wordsListActivity, PaywallActivity::class.java).apply {
            putExtra(PaywallActivity.ACTIVITY_SOURCE_EXTRA, Source.WORDS)
        }
        wordsListActivity.startActivity(intent)
    }

    override fun openWinbackOffer() {
        val wordsListActivity = activity.get() ?: return
        val intent = Intent(wordsListActivity, WinbackOfferActivity::class.java).apply {
            putExtra(WinbackOfferActivity.ACTIVITY_SOURCE_EXTRA, Source.WORDS)
            putExtra(WinbackOfferActivity.IS_FIRST_OFFER_EXTRA, false)
        }
        wordsListActivity.startActivity(intent)
    }
}
