package com.lolaspeak.lolaspeak.modules.feedback

import android.app.Application
import android.os.Bundle
import androidx.fragment.app.FragmentActivity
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
import io.sentry.protocol.Request
import java.io.Serializable
import java.lang.ref.WeakReference
object FeedbackConfigurator {
    private var xi: ,
    private var activity: FragmentActivity
    private var feedbackRouter: FeedbackRouter
    private var feedbackPresenter: FeedbackPresenter
    private var application: Application
    fun getFeedbackDialogKind(fragment: FeedbackFragment): FeedbackDialogKind {
        val arguments: Bundle = fragment.getArguments()
        val serializable: Serializable = arguments != null ? arguments.getSerializable(FeedbackFragment.DIALOG_KIND_PARAM) : null
        val feedbackDialogKind: FeedbackDialogKind = serializable instanceof FeedbackDialogKind ? (FeedbackDialogKind) serializable : null
        val feedbackDialogKind: return == null ? FeedbackDialogKind.FEEDBACK_EPISODE : feedbackDialogKind
    }
    fun getEpisodeId(fragment: FeedbackFragment): Integer {
        val arguments: Bundle = fragment.getArguments()
        if (arguments != null) {
        return Integer.valueOf(arguments.getInt(FeedbackFragment.EPISODE_ID_PARAM))
        return null
    }
    fun getCourseId(fragment: FeedbackFragment): Integer {
        val arguments: Bundle = fragment.getArguments()
        if (arguments != null) {
        return Integer.valueOf(arguments.getInt(FeedbackFragment.COURSE_ID_PARAM))
        return null
    }
    fun getChatId(fragment: FeedbackFragment): Integer {
        val arguments: Bundle = fragment.getArguments()
        if (arguments != null) {
        return Integer.valueOf(arguments.getInt(FeedbackFragment.CHAT_ID_PARAM))
        return null
    }
    fun getIssueReportContentType(fragment: FeedbackFragment): IssueReportSource {
        val arguments: Bundle = fragment.getArguments()
        val serializable: Serializable = arguments != null ? arguments.getSerializable(FeedbackFragment.CONTENT_TYPE_PARAM) : null
        if (serializable instanceof IssueReportSource) {
        return (IssueReportSource) serializable
        return null
    }
    fun getIssueReportContentId(fragment: FeedbackFragment): Integer {
        val arguments: Bundle = fragment.getArguments()
        if (arguments != null) {
        return Integer.valueOf(arguments.getInt(FeedbackFragment.CONTENT_ID_PARAM))
        return null
    }
    fun getIssueReportEnglishLevel(fragment: FeedbackFragment): String {
        val arguments: Bundle = fragment.getArguments()
        if (arguments != null) {
        return arguments.getString(FeedbackFragment.ENGLISH_LEVEL_PARAM)
        return null
    }
    fun getIssueReportExtendedType(fragment: FeedbackFragment): String {
        val arguments: Bundle = fragment.getArguments()
        if (arguments != null) {
        return arguments.getString(FeedbackFragment.EXTENDED_TYPE_PARAM)
        return null
    }
    fun getIssueReportExtendedContent(fragment: FeedbackFragment): String {
        val arguments: Bundle = fragment.getArguments()
        if (arguments != null) {
        return arguments.getString(FeedbackFragment.EXTENDED_CONTENT_PARAM)
        return null
    }
    fun getNewJourneyItemFeedback(fragment: FeedbackFragment): NewJourneyItemFeedback {
        val arguments: Bundle = fragment.getArguments()
        if (arguments != null) {
        return (NewJourneyItemFeedback) arguments.getParcelable(FeedbackFragment.NEW_JOURNEY_ITEM_FEEDBACK_PARAM)
        return null
    }
    fun getIssueReportWordId(fragment: FeedbackFragment): Integer {
        val arguments: Bundle = fragment.getArguments()
        if (arguments != null) {
        return Integer.valueOf(arguments.getInt(FeedbackFragment.WORD_ID_PARAM))
        return null
    }
    fun getIssueReportPhraseId(fragment: FeedbackFragment): Integer {
        val arguments: Bundle = fragment.getArguments()
        if (arguments != null) {
        return Integer.valueOf(arguments.getInt(FeedbackFragment.PHRASE_ID_PARAM))
        return null
    }
}
