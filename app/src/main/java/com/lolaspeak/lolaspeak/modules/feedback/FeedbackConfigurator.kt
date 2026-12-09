package com.lolaspeak.lolaspeak.modules.feedback

import com.lolaspeak.lolaspeak.Application
import com.lolaspeak.lolaspeak.modules.feedback.fragment.FeedbackFragment
import com.lolaspeak.lolaspeak.modules.feedback.interactor.FeedbackInteractor
import com.lolaspeak.lolaspeak.modules.feedback.model.FeedbackDialogKind
import com.lolaspeak.lolaspeak.modules.feedback.model.IssueReportSource
import com.lolaspeak.lolaspeak.modules.feedback.networking.FeedbackNetworking
import com.lolaspeak.lolaspeak.modules.feedback.presenter.FeedbackPresenter
import com.lolaspeak.lolaspeak.modules.feedback.router.FeedbackRouter
import com.lolaspeak.lolaspeak.modules.journey.model.NewJourneyItemFeedback
import com.lolaspeak.lolaspeak.modules.universalfeedback.networking.UniversalFeedbackNetworking
import com.lolaspeak.lolaspeak.networking.NetworkApi
import java.lang.ref.WeakReference

object FeedbackConfigurator {

    fun configure(fragment: FeedbackFragment) {
        val activity = fragment.activity ?: return
        val feedbackRouter = FeedbackRouter(WeakReference(fragment))
        val feedbackPresenter = FeedbackPresenter(WeakReference(fragment))
        val application = activity.application as Application
        fragment.configure(
            FeedbackInteractor(
                feedbackPresenter,
                FeedbackNetworking(NetworkApi.INSTANCE.service),
                UniversalFeedbackNetworking(NetworkApi.INSTANCE.service),
                application.mixpanelAnalytics,
                getFeedbackDialogKind(fragment),
                getEpisodeId(fragment),
                getCourseId(fragment),
                getChatId(fragment),
                getIssueReportContentType(fragment),
                getIssueReportContentId(fragment),
                getIssueReportEnglishLevel(fragment),
                getIssueReportExtendedType(fragment),
                getIssueReportExtendedContent(fragment),
                getNewJourneyItemFeedback(fragment),
                getIssueReportWordId(fragment),
                getIssueReportPhraseId(fragment)
            ),
            feedbackRouter
        )
    }

    private fun getFeedbackDialogKind(fragment: FeedbackFragment): FeedbackDialogKind {
        val serializable = fragment.arguments?.getSerializable(FeedbackFragment.DIALOG_KIND_PARAM)
        val feedbackDialogKind = serializable as? FeedbackDialogKind
        return feedbackDialogKind ?: FeedbackDialogKind.FEEDBACK_EPISODE
    }

    private fun getEpisodeId(fragment: FeedbackFragment): Int? {
        val arguments = fragment.arguments ?: return null
        return arguments.getInt(FeedbackFragment.EPISODE_ID_PARAM)
    }

    private fun getCourseId(fragment: FeedbackFragment): Int? {
        val arguments = fragment.arguments ?: return null
        return arguments.getInt(FeedbackFragment.COURSE_ID_PARAM)
    }

    private fun getChatId(fragment: FeedbackFragment): Int? {
        val arguments = fragment.arguments ?: return null
        return arguments.getInt(FeedbackFragment.CHAT_ID_PARAM)
    }

    private fun getIssueReportContentType(fragment: FeedbackFragment): IssueReportSource? {
        val serializable = fragment.arguments?.getSerializable(FeedbackFragment.CONTENT_TYPE_PARAM)
        return serializable as? IssueReportSource
    }

    private fun getIssueReportContentId(fragment: FeedbackFragment): Int? {
        val arguments = fragment.arguments ?: return null
        return arguments.getInt(FeedbackFragment.CONTENT_ID_PARAM)
    }

    private fun getIssueReportEnglishLevel(fragment: FeedbackFragment): String? {
        return fragment.arguments?.getString(FeedbackFragment.ENGLISH_LEVEL_PARAM)
    }

    private fun getIssueReportExtendedType(fragment: FeedbackFragment): String? {
        return fragment.arguments?.getString(FeedbackFragment.EXTENDED_TYPE_PARAM)
    }

    private fun getIssueReportExtendedContent(fragment: FeedbackFragment): String? {
        return fragment.arguments?.getString(FeedbackFragment.EXTENDED_CONTENT_PARAM)
    }

    private fun getNewJourneyItemFeedback(fragment: FeedbackFragment): NewJourneyItemFeedback? {
        return fragment.arguments?.getParcelable(FeedbackFragment.NEW_JOURNEY_ITEM_FEEDBACK_PARAM)
    }

    private fun getIssueReportWordId(fragment: FeedbackFragment): Int? {
        val arguments = fragment.arguments ?: return null
        return arguments.getInt(FeedbackFragment.WORD_ID_PARAM)
    }

    private fun getIssueReportPhraseId(fragment: FeedbackFragment): Int? {
        val arguments = fragment.arguments ?: return null
        return arguments.getInt(FeedbackFragment.PHRASE_ID_PARAM)
    }
}
