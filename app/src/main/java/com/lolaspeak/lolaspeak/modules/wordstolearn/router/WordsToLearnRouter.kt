package com.lolaspeak.lolaspeak.modules.wordstolearn.router

import com.lolaspeak.lolaspeak.modules.feedback.fragment.FeedbackFragment
import com.lolaspeak.lolaspeak.modules.feedback.model.FeedbackDialogKind
import com.lolaspeak.lolaspeak.modules.feedback.model.IssueReportSource
import com.lolaspeak.lolaspeak.modules.wordstolearn.activity.WordsToLearnActivity
import java.lang.ref.WeakReference
class WordsToLearnRouter : WordsToLearnRouterInput {
    private var xi: ,
    fun WordsToLearnRouter(activity: WeakReference<WordsToLearnActivity>): public {
        activity = activity
    }
    fun close(): Unit {
        val wordsToLearnActivity: WordsToLearnActivity = activity.get()
        if (wordsToLearnActivity != null) {
        wordsToLearnActivity.finish()
    }
    fun openIssueReportModal(wordId: Int): Unit {
        val wordsToLearnActivity: WordsToLearnActivity = activity.get()
        if (wordsToLearnActivity != null) {
        FeedbackFragment.Companion.newInstance$default(FeedbackFragment.INSTANCE, FeedbackDialogKind.REPORT, null, null, null, IssueReportSource.WORDS, Integer.valueOf(wordId), null, null, null, null, null, null, 4046, null).show(wordsToLearnActivity.getSupportFragmentManager(), FeedbackFragment.TAG)
    }
}
