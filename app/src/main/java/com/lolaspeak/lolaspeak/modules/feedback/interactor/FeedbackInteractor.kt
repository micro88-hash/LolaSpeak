package com.lolaspeak.lolaspeak.modules.feedback.interactor

import android.os.Build
import com.lolaspeak.lolaspeak.BuildConfig
import com.lolaspeak.lolaspeak.helpers.ValidationHelper
import com.lolaspeak.lolaspeak.modules.feedback.model.FeedbackDialogKind
import com.lolaspeak.lolaspeak.modules.feedback.model.FeedbackEmoji
import com.lolaspeak.lolaspeak.modules.feedback.model.IssueReportSource
import com.lolaspeak.lolaspeak.modules.feedback.networking.FeedbackNetworkingInput
import com.lolaspeak.lolaspeak.modules.feedback.presenter.FeedbackPresenterInput
import com.lolaspeak.lolaspeak.modules.journey.model.NewJourneyItemFeedback
import com.lolaspeak.lolaspeak.modules.universalfeedback.model.FeedbackKind
import com.lolaspeak.lolaspeak.modules.universalfeedback.networking.UniversalFeedbackNetworkingInput
import com.lolaspeak.lolaspeak.networking.model.feedbacks.ChatFeedbackRequestData
import com.lolaspeak.lolaspeak.networking.model.feedbacks.CourseFeedbackRequestData
import com.lolaspeak.lolaspeak.networking.model.feedbacks.EpisodeFeedbackRequestData
import com.lolaspeak.lolaspeak.networking.model.feedbacks.NewJourneyItemFeedbackRequestData
import com.lolaspeak.lolaspeak.networking.model.feedbacks.UniversalFeedbackRequestData
import com.lolaspeak.lolaspeak.networking.model.issues.IssueRequestData
import com.lolaspeak.lolaspeak.networking.model.users.UsersEmailRequestData
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.MixpanelAnalyticsInput
import com.lolaspeak.lolaspeak.services.user.User
import com.lolaspeak.lolaspeak.services.user.UserInput
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.MainScope
import kotlinx.coroutines.launch

class FeedbackInteractor(
    private val presenter: FeedbackPresenterInput,
    private val feedbackNetworking: FeedbackNetworkingInput,
    private val universalFeedbackNetworking: UniversalFeedbackNetworkingInput,
    private val mixpanelAnalytics: MixpanelAnalyticsInput,
    private val dialogKind: FeedbackDialogKind,
    private val episodeId: Int?,
    private val courseId: Int?,
    private val chatId: Int?,
    private val contentType: IssueReportSource?,
    private val contentId: Int?,
    private val englishLevel: String?,
    private val extendedType: String?,
    private val extendedContent: String?,
    private val newJourneyItemFeedback: NewJourneyItemFeedback?,
    private val wordId: Int?,
    private val phraseId: Int?
) : FeedbackInteractorInput, CoroutineScope by MainScope() {

    private val user: UserInput = User()

    override fun initialize() {
        when (dialogKind) {
            FeedbackDialogKind.FEEDBACK_EPISODE -> presenter.presentFeedbackEpisodeUI()
            FeedbackDialogKind.FEEDBACK_WORDS -> presenter.presentFeedbackWordsUI()
            FeedbackDialogKind.FEEDBACK_STUDY_BUDDY -> presenter.presentFeedbackStudyBuddyUI()
            FeedbackDialogKind.FEEDBACK_GRAMMAR -> presenter.presentFeedbackGrammarUI()
            FeedbackDialogKind.FEEDBACK_COURSE -> presenter.presentFeedbackCourseUI()
            FeedbackDialogKind.FEEDBACK_CHAT,
            FeedbackDialogKind.FEEDBACK_FREE_SPEAKING -> presenter.presentFeedbackChatUI()
            FeedbackDialogKind.FEEDBACK_NEW_JOURNEY -> presenter.presentFeedbackNewJourneyUI()
            FeedbackDialogKind.REPORT -> {
                presenter.setSkipOnDismiss(true)
                presenter.presentReportIssueUI()
            }
            FeedbackDialogKind.EMAIL -> {
                presenter.setSkipOnDismiss(true)
                presenter.presentEmailUI()
            }
        }
    }

    override fun sendFeedback(selectedReaction: FeedbackEmoji?, message: String, closeOnComplete: Boolean) {
        when (dialogKind) {
            FeedbackDialogKind.FEEDBACK_EPISODE -> {
                if (episodeId == null) return
                if (selectedReaction == null && message.isEmpty()) return
                launch(Dispatchers.IO) {
                    feedbackNetworking.sendEpisodeFeedback(
                        EpisodeFeedbackRequestData(
                            episodeId,
                            message,
                            selectedReaction?.value
                        )
                    )
                }
                onFeedbackSent(selectedReaction, closeOnComplete)
            }
            FeedbackDialogKind.FEEDBACK_WORDS -> {
                if (selectedReaction == null && message.isEmpty()) return
                launch(Dispatchers.IO) {
                    val rate = if (selectedReaction != null) (selectedReaction.value * 2) + 1 else 0
                    val deviceModel = Build.MANUFACTURER + " " + Build.MODEL
                    val feedbackData = UniversalFeedbackRequestData(
                        emptyList(),
                        message,
                        rate,
                        contentId ?: 0,
                        null,
                        Build.VERSION.RELEASE,
                        BuildConfig.VERSION_NAME,
                        deviceModel,
                        FeedbackKind.UNSPEAKABLE.toString()
                    )
                    universalFeedbackNetworking.sendFeedback(feedbackData)
                }
                onFeedbackSent(selectedReaction, closeOnComplete)
            }
            FeedbackDialogKind.FEEDBACK_STUDY_BUDDY -> {
                if (selectedReaction == null && message.isEmpty()) return
                launch(Dispatchers.IO) {
                    val rate = if (selectedReaction != null) (selectedReaction.value * 2) + 1 else 0
                    val deviceModel = Build.MANUFACTURER + " " + Build.MODEL
                    val feedbackData = UniversalFeedbackRequestData(
                        emptyList(),
                        message,
                        rate,
                        0,
                        null,
                        Build.VERSION.RELEASE,
                        BuildConfig.VERSION_NAME,
                        deviceModel,
                        FeedbackKind.STUDY_BUDDY.toString()
                    )
                    universalFeedbackNetworking.sendFeedback(feedbackData)
                }
                onFeedbackSent(selectedReaction, closeOnComplete)
            }
            FeedbackDialogKind.FEEDBACK_GRAMMAR -> {
                if (selectedReaction == null && message.isEmpty()) return
                launch(Dispatchers.IO) {
                    val rate = if (selectedReaction != null) (selectedReaction.value * 2) + 1 else 0
                    val deviceModel = Build.MANUFACTURER + " " + Build.MODEL
                    val feedbackData = UniversalFeedbackRequestData(
                        emptyList(),
                        message,
                        rate,
                        0,
                        null,
                        Build.VERSION.RELEASE,
                        BuildConfig.VERSION_NAME,
                        deviceModel,
                        FeedbackKind.GRAMMAR.toString()
                    )
                    universalFeedbackNetworking.sendFeedback(feedbackData)
                }
                onFeedbackSent(selectedReaction, closeOnComplete)
            }
            FeedbackDialogKind.FEEDBACK_COURSE -> {
                if (courseId == null) return
                if (selectedReaction == null && message.isEmpty()) return
                launch(Dispatchers.IO) {
                    feedbackNetworking.sendCourseFeedback(
                        CourseFeedbackRequestData(
                            courseId,
                            message,
                            selectedReaction?.value
                        )
                    )
                }
                onFeedbackSent(selectedReaction, closeOnComplete)
            }
            FeedbackDialogKind.FEEDBACK_CHAT -> {
                if (chatId == null || englishLevel == null) return
                if (selectedReaction == null && message.isEmpty()) return
                launch(Dispatchers.IO) {
                    feedbackNetworking.sendChatFeedback(
                        ChatFeedbackRequestData(
                            chatId,
                            message,
                            selectedReaction?.value,
                            englishLevel,
                            BuildConfig.VERSION_NAME,
                            "Lola Speak"
                        )
                    )
                }
                onFeedbackSent(selectedReaction, closeOnComplete)
            }
            FeedbackDialogKind.FEEDBACK_FREE_SPEAKING -> {
                if (chatId == null) return
                if (selectedReaction == null && message.isEmpty()) return
                launch(Dispatchers.IO) {
                    val rate = if (selectedReaction != null) (selectedReaction.value * 2) + 1 else 0
                    val deviceModel = Build.MANUFACTURER + " " + Build.MODEL
                    val feedbackData = UniversalFeedbackRequestData(
                        emptyList(),
                        message,
                        rate,
                        chatId,
                        null,
                        Build.VERSION.RELEASE,
                        BuildConfig.VERSION_NAME,
                        deviceModel,
                        FeedbackKind.FREE_SPEAKING.toString()
                    )
                    universalFeedbackNetworking.sendFeedback(feedbackData)
                }
                onFeedbackSent(selectedReaction, closeOnComplete)
            }
            FeedbackDialogKind.FEEDBACK_NEW_JOURNEY -> {
                if ((!closeOnComplete || message.isNotEmpty()) && newJourneyItemFeedback != null) {
                    launch(Dispatchers.IO) {
                        val text = if (message.isEmpty()) null else message
                        val data = NewJourneyItemFeedbackRequestData(
                            newJourneyItemFeedback.unitId,
                            newJourneyItemFeedback.itemId,
                            text,
                            newJourneyItemFeedback.rate,
                            newJourneyItemFeedback.currentGlobalPosition,
                            newJourneyItemFeedback.episodeTips,
                            false,
                            BuildConfig.VERSION_NAME,
                            "Lola Speak"
                        )
                        feedbackNetworking.sendNewJourneyItemFeedback(data)
                    }
                    onFeedbackSent(selectedReaction, closeOnComplete)
                }
            }
            FeedbackDialogKind.REPORT -> {
                if (message.isNotEmpty()) {
                    sendIssueReportModel(getIssueRequestData(message))
                }
            }
            FeedbackDialogKind.EMAIL -> updateUserEmail(message)
        }
    }

    private fun sendIssueReportModel(issueRequestData: IssueRequestData) {
        presenter.setSkipOnDismiss(true)
        launch(Dispatchers.IO) {
            feedbackNetworking.sendIssue(issueRequestData)
        }
        presenter.presentGratitudeBanner()
        if (user.email.isEmpty()) {
            presenter.presentEmailDialog()
        }
        close()
    }

    private fun updateUserEmail(email: String) {
        if (ValidationHelper.isValidEmail(email)) {
            launch(Dispatchers.IO) {
                feedbackNetworking.sendEmail(UsersEmailRequestData(email))
            }
            close()
        } else {
            presenter.presentIncorrectEmailBanner()
        }
    }

    private fun getIssueRequestData(message: String): IssueRequestData {
        val deviceModel = Build.MANUFACTURER + " " + Build.MODEL
        val kindOfIssue = contentType?.toString() ?: ""
        return IssueRequestData(
            kindOfIssue,
            message,
            Build.VERSION.RELEASE,
            BuildConfig.VERSION_NAME,
            "Lola Speak",
            deviceModel,
            contentId,
            englishLevel,
            extendedType,
            extendedContent,
            wordId,
            phraseId
        )
    }

    private fun onFeedbackSent(selectedReaction: FeedbackEmoji?, closeOnComplete: Boolean) {
        presenter.setSkipOnDismiss(true)
        if (selectedReaction == FeedbackEmoji.SUPER) {
            presenter.presentInAppReview()
        }
        if (closeOnComplete) {
            close()
        }
    }

    override fun skipFeedback(selectedReaction: FeedbackEmoji?, message: String) {
        if (dialogKind != FeedbackDialogKind.FEEDBACK_NEW_JOURNEY) {
            presenter.setSkipOnDismiss(true)
        }
        close()
    }

    override fun close() {
        presenter.close()
    }
}
