package com.lolaspeak.lolaspeak.modules.grammartheory.router

import com.lolaspeak.lolaspeak.modules.feedback.fragment.FeedbackFragment
import com.lolaspeak.lolaspeak.modules.feedback.model.FeedbackDialogKind
import com.lolaspeak.lolaspeak.modules.feedback.model.IssueReportSource
import com.lolaspeak.lolaspeak.modules.grammartheory.activity.GrammarTheoryActivity
import java.lang.ref.WeakReference
class GrammarTheoryRouter : GrammarTheoryRouterInput {
    private var xi: ,
    fun GrammarTheoryRouter(activity: WeakReference<GrammarTheoryActivity>): public {
        activity = activity
    }
    fun close(): Unit {
        val grammarTheoryActivity: GrammarTheoryActivity = activity.get()
        if (grammarTheoryActivity != null) {
        grammarTheoryActivity.finish()
    }
    fun openIssueReportModal(contentId: Int): Unit {
        val grammarTheoryActivity: GrammarTheoryActivity = activity.get()
        if (grammarTheoryActivity != null) {
        FeedbackFragment.Companion.newInstance$default(FeedbackFragment.INSTANCE, FeedbackDialogKind.REPORT, null, null, null, IssueReportSource.GRAMMAR_THEORY, Integer.valueOf(contentId), null, null, null, null, null, null, 4046, null).show(grammarTheoryActivity.getSupportFragmentManager(), FeedbackFragment.TAG)
    }
}
