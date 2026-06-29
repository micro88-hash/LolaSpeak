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
import com.lolaspeak.lolaspeak.modules.universalfeedback.networking.UniversalFeedbackNetworkingInput
import com.lolaspeak.lolaspeak.networking.model.issues.IssueRequestData
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.MixpanelAnalyticsInput
import com.lolaspeak.lolaspeak.services.user.User
import com.lolaspeak.lolaspeak.services.user.UserInput
import io.sentry.SentryBaseEvent
import kotlin.NoWhenBranchMatchedException
import kotlin.coroutines.CoroutineContext
import kotlinx.coroutines.BuildersKt
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.CoroutineScopeKt
import kotlinx.coroutines.Dispatchers
class FeedbackInteractor : FeedbackInteractorInput, CoroutineScope {
    private var k: ,
    private val chatId: Integer
    private val contentId: Integer
    private val contentType: IssueReportSource
    private val courseId: Integer
    private val dialogKind: FeedbackDialogKind
    private val englishLevel: String
    private val episodeId: Integer
    private val extendedContent: String
    private val extendedType: String
    private val feedbackNetworking: FeedbackNetworkingInput
    private val mixpanelAnalytics: MixpanelAnalyticsInput
    private val newJourneyItemFeedback: NewJourneyItemFeedback
    private val phraseId: Integer
    private val presenter: FeedbackPresenterInput
    private val universalFeedbackNetworking: UniversalFeedbackNetworkingInput
    private val user: UserInput
    private val wordId: Integer
    private var mv: 3,
    private var iArr: Array<Int>
    fun getCoroutineContext(): CoroutineContext {
        return $$delegate_0.getCoroutineContext()
    }
    fun FeedbackInteractor(presenter: FeedbackPresenterInput, feedbackNetworking: FeedbackNetworkingInput, universalFeedbackNetworking: UniversalFeedbackNetworkingInput, mixpanelAnalytics: MixpanelAnalyticsInput, dialogKind: FeedbackDialogKind, num: Integer, num2: Integer, num3: Integer, issueReportSource: IssueReportSource, num4: Integer, str: String, str2: String, str3: String, newJourneyItemFeedback: NewJourneyItemFeedback, num5: Integer, num6: Integer): public {
        $$delegate_0 = CoroutineScopeKt.MainScope()
        presenter = presenter
        feedbackNetworking = feedbackNetworking
        universalFeedbackNetworking = universalFeedbackNetworking
        mixpanelAnalytics = mixpanelAnalytics
        dialogKind = dialogKind
        episodeId = num
        courseId = num2
        chatId = num3
        contentType = issueReportSource
        contentId = num4
        englishLevel = str
        extendedType = str2
        extendedContent = str3
        newJourneyItemFeedback = newJourneyItemFeedback
        wordId = num5
        phraseId = num6
        user = User()
    }
    fun initialize(): Unit {
        switch (WhenMappings.$EnumSwitchMapping$0[dialogKind.ordinal()]) {
        case 1:
        presenter.presentFeedbackEpisodeUI()
        return
        case 2:
        presenter.presentFeedbackWordsUI()
        return
        case 3:
        presenter.presentFeedbackStudyBuddyUI()
        return
        case 4:
        presenter.presentFeedbackGrammarUI()
        return
        case 5:
        presenter.presentFeedbackCourseUI()
        return
        case 6:
        case 7:
        presenter.presentFeedbackChatUI()
        return
        case 8:
        presenter.presentFeedbackNewJourneyUI()
        return
        case 9:
        presenter.setSkipOnDismiss(true)
        presenter.presentReportIssueUI()
        return
        case 10:
        presenter.setSkipOnDismiss(true)
        presenter.presentEmailUI()
        return
        default:
        throw NoWhenBranchMatchedException()
    }
    fun sendFeedback(selectedReaction: FeedbackEmoji, message: String, closeOnComplete: Boolean): Unit {
        switch (WhenMappings.$EnumSwitchMapping$0[dialogKind.ordinal()]) {
        case 1:
        if (episodeId != null) {
        if (selectedReaction != null || message.length() > 0) {
        launch(this, Dispatchers.getIO(), null, FeedbackInteractor$sendFeedback$1(this, message, selectedReaction, null), 2, null)
        onFeedbackSent(selectedReaction, closeOnComplete)
        return
        return
        return
        case 2:
        if (selectedReaction != null || message.length() > 0) {
        launch(this, Dispatchers.getIO(), null, FeedbackInteractor$sendFeedback$5(selectedReaction, this, message, null), 2, null)
        onFeedbackSent(selectedReaction, closeOnComplete)
        return
        return
        case 3:
        if (selectedReaction != null || message.length() > 0) {
        launch(this, Dispatchers.getIO(), null, FeedbackInteractor$sendFeedback$6(selectedReaction, message, this, null), 2, null)
        onFeedbackSent(selectedReaction, closeOnComplete)
        return
        return
        case 4:
        if (selectedReaction != null || message.length() > 0) {
        launch(this, Dispatchers.getIO(), null, FeedbackInteractor$sendFeedback$7(selectedReaction, message, this, null), 2, null)
        onFeedbackSent(selectedReaction, closeOnComplete)
        return
        return
        case 5:
        if (courseId != null) {
        if (selectedReaction != null || message.length() > 0) {
        launch(this, Dispatchers.getIO(), null, FeedbackInteractor$sendFeedback$2(this, message, selectedReaction, null), 2, null)
        onFeedbackSent(selectedReaction, closeOnComplete)
        return
        return
        return
        case 6:
        if (chatId == null || englishLevel == null) {
        return
        if (selectedReaction != null || message.length() > 0) {
        launch(this, Dispatchers.getIO(), null, FeedbackInteractor$sendFeedback$3(this, message, selectedReaction, null), 2, null)
        onFeedbackSent(selectedReaction, closeOnComplete)
        return
        return
        case 7:
        if (chatId != null) {
        if (selectedReaction != null || message.length() > 0) {
        launch(this, Dispatchers.getIO(), null, FeedbackInteractor$sendFeedback$4(selectedReaction, this, message, null), 2, null)
        onFeedbackSent(selectedReaction, closeOnComplete)
        return
        return
        return
        case 8:
        if ((!closeOnComplete || message.length() > 0) && newJourneyItemFeedback != null) {
        launch(this, Dispatchers.getIO(), null, FeedbackInteractor$sendFeedback$8(this, message, null), 2, null)
        onFeedbackSent(selectedReaction, closeOnComplete)
        return
        return
        case 9:
        if (message.length() > 0) {
        sendIssueReportModel(getIssueRequestData(message))
        return
        return
        case 10:
        updateUserEmail(message)
        return
        default:
        throw NoWhenBranchMatchedException()
    }
    fun sendIssueReportModel(issueRequestData: IssueRequestData): Unit {
        presenter.setSkipOnDismiss(true)
        launch(this, Dispatchers.getIO(), null, FeedbackInteractor$sendIssueReportModel$1(this, issueRequestData, null), 2, null)
        presenter.presentGratitudeBanner()
        if (user.getEmail().length() == 0) {
        presenter.presentEmailDialog()
        close()
    }
    fun updateUserEmail(email: String): Unit {
        if (ValidationHelper.INSTANCE.isValidEmail(email)) {
        launch(this, Dispatchers.getIO(), null, FeedbackInteractor$updateUserEmail$1(this, email, null), 2, null)
        close()
        } else {
        presenter.presentIncorrectEmailBanner()
    }
    fun getIssueRequestData(message: String): IssueRequestData {
        String str
        val str2: String = Build.MANUFACTURER + " " + Build.MODEL
        val RELEASE: String = Build.VERSION.RELEASE
        Intrinsics.checkNotNullExpressionValue(RELEASE, "RELEASE")
        val issueReportSource: IssueReportSource = contentType
        if (issueReportSource == null || (str = issueReportSource.toString()) == null) {
        str = ""
        return IssueRequestData(str, message, RELEASE, BuildConfig.VERSION_NAME, "Lola Speak", str2, contentId, englishLevel, extendedType, extendedContent, wordId, phraseId, null, 4096, null)
    }
    fun onFeedbackSent(selectedReaction: FeedbackEmoji, closeOnComplete: Boolean): Unit {
        presenter.setSkipOnDismiss(true)
        if (selectedReaction == FeedbackEmoji.SUPER) {
        presenter.presentInAppReview()
        if (closeOnComplete) {
        close()
    }
    fun skipFeedback(selectedReaction: FeedbackEmoji, message: String): Unit {
        if (dialogKind != FeedbackDialogKind.FEEDBACK_NEW_JOURNEY) {
        presenter.setSkipOnDismiss(true)
        close()
    }
    fun close(): Unit {
        presenter.close()
    }
}
