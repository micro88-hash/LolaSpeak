package com.lolaspeak.lolaspeak.modules.grammartheory.router

import com.lolaspeak.lolaspeak.modules.feedback.fragment.FeedbackFragment
import com.lolaspeak.lolaspeak.modules.feedback.model.FeedbackDialogKind
import com.lolaspeak.lolaspeak.modules.feedback.model.IssueReportSource
import com.lolaspeak.lolaspeak.modules.grammartheory.activity.GrammarTheoryActivity
import java.lang.ref.WeakReference

class GrammarTheoryRouter(
    private val activity: WeakReference<GrammarTheoryActivity>
) : GrammarTheoryRouterInput {

    override fun close() {
        activity.get()?.finish()
    }

    override fun openIssueReportModal(contentId: Int) {
        activity.get()?.let { grammarTheoryActivity ->
            FeedbackFragment.newInstance(
                FeedbackDialogKind.REPORT,
                contentType = IssueReportSource.GRAMMAR_THEORY,
                contentId = contentId
            ).show(grammarTheoryActivity.supportFragmentManager, FeedbackFragment.TAG)
        }
    }
}
