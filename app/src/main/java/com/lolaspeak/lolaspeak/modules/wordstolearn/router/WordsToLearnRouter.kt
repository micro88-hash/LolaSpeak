package com.lolaspeak.lolaspeak.modules.wordstolearn.router

import com.lolaspeak.lolaspeak.modules.feedback.fragment.FeedbackFragment
import com.lolaspeak.lolaspeak.modules.feedback.model.FeedbackDialogKind
import com.lolaspeak.lolaspeak.modules.feedback.model.IssueReportSource
import com.lolaspeak.lolaspeak.modules.wordstolearn.activity.WordsToLearnActivity
import java.lang.ref.WeakReference

class WordsToLearnRouter(
    private val activity: WeakReference<WordsToLearnActivity>
) : WordsToLearnRouterInput {

    override fun close() {
        activity.get()?.finish()
    }

    override fun openIssueReportModal(wordId: Int) {
        val wordsToLearnActivity = activity.get() ?: return
        FeedbackFragment.newInstance(
            FeedbackDialogKind.REPORT,
            null,
            null,
            null,
            IssueReportSource.WORDS,
            wordId,
            null,
            null,
            null,
            null,
            null,
            null
        ).show(wordsToLearnActivity.supportFragmentManager, FeedbackFragment.TAG)
    }
}
