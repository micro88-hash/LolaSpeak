package com.lolaspeak.lolaspeak.modules.feedback.interactor;

import android.os.Build;
import com.lolaspeak.lolaspeak.BuildConfig;
import com.lolaspeak.lolaspeak.helpers.ValidationHelper;
import com.lolaspeak.lolaspeak.modules.feedback.model.FeedbackDialogKind;
import com.lolaspeak.lolaspeak.modules.feedback.model.FeedbackEmoji;
import com.lolaspeak.lolaspeak.modules.feedback.model.IssueReportSource;
import com.lolaspeak.lolaspeak.modules.feedback.networking.FeedbackNetworkingInput;
import com.lolaspeak.lolaspeak.modules.feedback.presenter.FeedbackPresenterInput;
import com.lolaspeak.lolaspeak.modules.journey.model.NewJourneyItemFeedback;
import com.lolaspeak.lolaspeak.modules.universalfeedback.networking.UniversalFeedbackNetworkingInput;
import com.lolaspeak.lolaspeak.networking.model.issues.IssueRequestData;
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.MixpanelAnalyticsInput;
import com.lolaspeak.lolaspeak.services.user.User;
import com.lolaspeak.lolaspeak.services.user.UserInput;
import io.sentry.SentryBaseEvent;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;

/* compiled from: FeedbackInteractor.kt */
@Metadata(d1 = {"\u0000z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u00012\u00020\u0002B\u009d\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u000e\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u000e\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u000e\u0012\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015\u0012\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015\u0012\b\u0010\u0017\u001a\u0004\u0018\u00010\u0015\u0012\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019\u0012\b\u0010\u001a\u001a\u0004\u0018\u00010\u000e\u0012\b\u0010\u001b\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\u001c\u0010\u001dJ\b\u0010!\u001a\u00020\"H\u0016J\"\u0010#\u001a\u00020\"2\b\u0010$\u001a\u0004\u0018\u00010%2\u0006\u0010&\u001a\u00020\u00152\u0006\u0010'\u001a\u00020(H\u0016J\u0010\u0010)\u001a\u00020\"2\u0006\u0010*\u001a\u00020+H\u0002J\u0010\u0010,\u001a\u00020\"2\u0006\u0010-\u001a\u00020\u0015H\u0002J\u0010\u0010.\u001a\u00020+2\u0006\u0010&\u001a\u00020\u0015H\u0002J\u001a\u0010/\u001a\u00020\"2\b\u0010$\u001a\u0004\u0018\u00010%2\u0006\u0010'\u001a\u00020(H\u0002J\u001a\u00100\u001a\u00020\"2\b\u0010$\u001a\u0004\u0018\u00010%2\u0006\u0010&\u001a\u00020\u0015H\u0016J\b\u00101\u001a\u00020\"H\u0016R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0012\u0010\r\u001a\u0004\u0018\u00010\u000eX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u001eR\u0012\u0010\u000f\u001a\u0004\u0018\u00010\u000eX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u001eR\u0012\u0010\u0010\u001a\u0004\u0018\u00010\u000eX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u001eR\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u0012X\u0082\u0004¢\u0006\u0002\n\u0000R\u0012\u0010\u0013\u001a\u0004\u0018\u00010\u000eX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u001eR\u0010\u0010\u0014\u001a\u0004\u0018\u00010\u0015X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0016\u001a\u0004\u0018\u00010\u0015X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0017\u001a\u0004\u0018\u00010\u0015X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0018\u001a\u0004\u0018\u00010\u0019X\u0082\u0004¢\u0006\u0002\n\u0000R\u0012\u0010\u001a\u001a\u0004\u0018\u00010\u000eX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u001eR\u0012\u0010\u001b\u001a\u0004\u0018\u00010\u000eX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u001eR\u000e\u0010\u001f\u001a\u00020 X\u0082\u0004¢\u0006\u0002\n\u0000R\u0012\u00102\u001a\u000203X\u0096\u0005¢\u0006\u0006\u001a\u0004\b4\u00105¨\u00066"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/feedback/interactor/FeedbackInteractor;", "Lcom/lolaspeak/lolaspeak/modules/feedback/interactor/FeedbackInteractorInput;", "Lkotlinx/coroutines/CoroutineScope;", "presenter", "Lcom/lolaspeak/lolaspeak/modules/feedback/presenter/FeedbackPresenterInput;", "feedbackNetworking", "Lcom/lolaspeak/lolaspeak/modules/feedback/networking/FeedbackNetworkingInput;", "universalFeedbackNetworking", "Lcom/lolaspeak/lolaspeak/modules/universalfeedback/networking/UniversalFeedbackNetworkingInput;", "mixpanelAnalytics", "Lcom/lolaspeak/lolaspeak/services/analytics/mixpanel/MixpanelAnalyticsInput;", "dialogKind", "Lcom/lolaspeak/lolaspeak/modules/feedback/model/FeedbackDialogKind;", "episodeId", "", "courseId", "chatId", "contentType", "Lcom/lolaspeak/lolaspeak/modules/feedback/model/IssueReportSource;", "contentId", "englishLevel", "", "extendedType", "extendedContent", "newJourneyItemFeedback", "Lcom/lolaspeak/lolaspeak/modules/journey/model/NewJourneyItemFeedback;", "wordId", "phraseId", "<init>", "(Lcom/lolaspeak/lolaspeak/modules/feedback/presenter/FeedbackPresenterInput;Lcom/lolaspeak/lolaspeak/modules/feedback/networking/FeedbackNetworkingInput;Lcom/lolaspeak/lolaspeak/modules/universalfeedback/networking/UniversalFeedbackNetworkingInput;Lcom/lolaspeak/lolaspeak/services/analytics/mixpanel/MixpanelAnalyticsInput;Lcom/lolaspeak/lolaspeak/modules/feedback/model/FeedbackDialogKind;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Lcom/lolaspeak/lolaspeak/modules/feedback/model/IssueReportSource;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/lolaspeak/lolaspeak/modules/journey/model/NewJourneyItemFeedback;Ljava/lang/Integer;Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "user", "Lcom/lolaspeak/lolaspeak/services/user/UserInput;", "initialize", "", "sendFeedback", "selectedReaction", "Lcom/lolaspeak/lolaspeak/modules/feedback/model/FeedbackEmoji;", "message", "closeOnComplete", "", "sendIssueReportModel", "issueRequestData", "Lcom/lolaspeak/lolaspeak/networking/model/issues/IssueRequestData;", "updateUserEmail", "email", "getIssueRequestData", "onFeedbackSent", "skipFeedback", "close", "coroutineContext", "Lkotlin/coroutines/CoroutineContext;", "getCoroutineContext", "()Lkotlin/coroutines/CoroutineContext;", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class FeedbackInteractor implements FeedbackInteractorInput, CoroutineScope {
    private final /* synthetic */ CoroutineScope $$delegate_0;
    private final Integer chatId;
    private final Integer contentId;
    private final IssueReportSource contentType;
    private final Integer courseId;
    private final FeedbackDialogKind dialogKind;
    private final String englishLevel;
    private final Integer episodeId;
    private final String extendedContent;
    private final String extendedType;
    private final FeedbackNetworkingInput feedbackNetworking;
    private final MixpanelAnalyticsInput mixpanelAnalytics;
    private final NewJourneyItemFeedback newJourneyItemFeedback;
    private final Integer phraseId;
    private final FeedbackPresenterInput presenter;
    private final UniversalFeedbackNetworkingInput universalFeedbackNetworking;
    private final UserInput user;
    private final Integer wordId;

    /* compiled from: FeedbackInteractor.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[FeedbackDialogKind.values().length];
            try {
                iArr[FeedbackDialogKind.FEEDBACK_EPISODE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[FeedbackDialogKind.FEEDBACK_WORDS.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[FeedbackDialogKind.FEEDBACK_STUDY_BUDDY.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[FeedbackDialogKind.FEEDBACK_GRAMMAR.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[FeedbackDialogKind.FEEDBACK_COURSE.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[FeedbackDialogKind.FEEDBACK_CHAT.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[FeedbackDialogKind.FEEDBACK_FREE_SPEAKING.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[FeedbackDialogKind.FEEDBACK_NEW_JOURNEY.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr[FeedbackDialogKind.REPORT.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr[FeedbackDialogKind.EMAIL.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    @Override // kotlinx.coroutines.CoroutineScope
    public CoroutineContext getCoroutineContext() {
        return this.$$delegate_0.getCoroutineContext();
    }

    public FeedbackInteractor(FeedbackPresenterInput presenter, FeedbackNetworkingInput feedbackNetworking, UniversalFeedbackNetworkingInput universalFeedbackNetworking, MixpanelAnalyticsInput mixpanelAnalytics, FeedbackDialogKind dialogKind, Integer num, Integer num2, Integer num3, IssueReportSource issueReportSource, Integer num4, String str, String str2, String str3, NewJourneyItemFeedback newJourneyItemFeedback, Integer num5, Integer num6) {
        Intrinsics.checkNotNullParameter(presenter, "presenter");
        Intrinsics.checkNotNullParameter(feedbackNetworking, "feedbackNetworking");
        Intrinsics.checkNotNullParameter(universalFeedbackNetworking, "universalFeedbackNetworking");
        Intrinsics.checkNotNullParameter(mixpanelAnalytics, "mixpanelAnalytics");
        Intrinsics.checkNotNullParameter(dialogKind, "dialogKind");
        this.$$delegate_0 = CoroutineScopeKt.MainScope();
        this.presenter = presenter;
        this.feedbackNetworking = feedbackNetworking;
        this.universalFeedbackNetworking = universalFeedbackNetworking;
        this.mixpanelAnalytics = mixpanelAnalytics;
        this.dialogKind = dialogKind;
        this.episodeId = num;
        this.courseId = num2;
        this.chatId = num3;
        this.contentType = issueReportSource;
        this.contentId = num4;
        this.englishLevel = str;
        this.extendedType = str2;
        this.extendedContent = str3;
        this.newJourneyItemFeedback = newJourneyItemFeedback;
        this.wordId = num5;
        this.phraseId = num6;
        this.user = new User();
    }

    @Override // com.lolaspeak.lolaspeak.modules.feedback.interactor.FeedbackInteractorInput
    public void initialize() {
        switch (WhenMappings.$EnumSwitchMapping$0[this.dialogKind.ordinal()]) {
            case 1:
                this.presenter.presentFeedbackEpisodeUI();
                return;
            case 2:
                this.presenter.presentFeedbackWordsUI();
                return;
            case 3:
                this.presenter.presentFeedbackStudyBuddyUI();
                return;
            case 4:
                this.presenter.presentFeedbackGrammarUI();
                return;
            case 5:
                this.presenter.presentFeedbackCourseUI();
                return;
            case 6:
            case 7:
                this.presenter.presentFeedbackChatUI();
                return;
            case 8:
                this.presenter.presentFeedbackNewJourneyUI();
                return;
            case 9:
                this.presenter.setSkipOnDismiss(true);
                this.presenter.presentReportIssueUI();
                return;
            case 10:
                this.presenter.setSkipOnDismiss(true);
                this.presenter.presentEmailUI();
                return;
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.feedback.interactor.FeedbackInteractorInput
    public void sendFeedback(FeedbackEmoji selectedReaction, String message, boolean closeOnComplete) {
        Intrinsics.checkNotNullParameter(message, "message");
        switch (WhenMappings.$EnumSwitchMapping$0[this.dialogKind.ordinal()]) {
            case 1:
                if (this.episodeId != null) {
                    if (selectedReaction != null || message.length() > 0) {
                        BuildersKt.launch(this, Dispatchers.getIO(), null, new FeedbackInteractor$sendFeedback$1(this, message, selectedReaction, null), 2, null);
                        onFeedbackSent(selectedReaction, closeOnComplete);
                        return;
                    }
                    return;
                }
                return;
            case 2:
                if (selectedReaction != null || message.length() > 0) {
                    BuildersKt.launch(this, Dispatchers.getIO(), null, new FeedbackInteractor$sendFeedback$5(selectedReaction, this, message, null), 2, null);
                    onFeedbackSent(selectedReaction, closeOnComplete);
                    return;
                }
                return;
            case 3:
                if (selectedReaction != null || message.length() > 0) {
                    BuildersKt.launch(this, Dispatchers.getIO(), null, new FeedbackInteractor$sendFeedback$6(selectedReaction, message, this, null), 2, null);
                    onFeedbackSent(selectedReaction, closeOnComplete);
                    return;
                }
                return;
            case 4:
                if (selectedReaction != null || message.length() > 0) {
                    BuildersKt.launch(this, Dispatchers.getIO(), null, new FeedbackInteractor$sendFeedback$7(selectedReaction, message, this, null), 2, null);
                    onFeedbackSent(selectedReaction, closeOnComplete);
                    return;
                }
                return;
            case 5:
                if (this.courseId != null) {
                    if (selectedReaction != null || message.length() > 0) {
                        BuildersKt.launch(this, Dispatchers.getIO(), null, new FeedbackInteractor$sendFeedback$2(this, message, selectedReaction, null), 2, null);
                        onFeedbackSent(selectedReaction, closeOnComplete);
                        return;
                    }
                    return;
                }
                return;
            case 6:
                if (this.chatId == null || this.englishLevel == null) {
                    return;
                }
                if (selectedReaction != null || message.length() > 0) {
                    BuildersKt.launch(this, Dispatchers.getIO(), null, new FeedbackInteractor$sendFeedback$3(this, message, selectedReaction, null), 2, null);
                    onFeedbackSent(selectedReaction, closeOnComplete);
                    return;
                }
                return;
            case 7:
                if (this.chatId != null) {
                    if (selectedReaction != null || message.length() > 0) {
                        BuildersKt.launch(this, Dispatchers.getIO(), null, new FeedbackInteractor$sendFeedback$4(selectedReaction, this, message, null), 2, null);
                        onFeedbackSent(selectedReaction, closeOnComplete);
                        return;
                    }
                    return;
                }
                return;
            case 8:
                if ((!closeOnComplete || message.length() > 0) && this.newJourneyItemFeedback != null) {
                    BuildersKt.launch(this, Dispatchers.getIO(), null, new FeedbackInteractor$sendFeedback$8(this, message, null), 2, null);
                    onFeedbackSent(selectedReaction, closeOnComplete);
                    return;
                }
                return;
            case 9:
                if (message.length() > 0) {
                    sendIssueReportModel(getIssueRequestData(message));
                    return;
                }
                return;
            case 10:
                updateUserEmail(message);
                return;
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    private final void sendIssueReportModel(IssueRequestData issueRequestData) {
        this.presenter.setSkipOnDismiss(true);
        BuildersKt.launch(this, Dispatchers.getIO(), null, new FeedbackInteractor$sendIssueReportModel$1(this, issueRequestData, null), 2, null);
        this.presenter.presentGratitudeBanner();
        if (this.user.getEmail().length() == 0) {
            this.presenter.presentEmailDialog();
        }
        close();
    }

    private final void updateUserEmail(String email) {
        if (ValidationHelper.INSTANCE.isValidEmail(email)) {
            BuildersKt.launch(this, Dispatchers.getIO(), null, new FeedbackInteractor$updateUserEmail$1(this, email, null), 2, null);
            close();
        } else {
            this.presenter.presentIncorrectEmailBanner();
        }
    }

    private final IssueRequestData getIssueRequestData(String message) {
        String str;
        String str2 = Build.MANUFACTURER + " " + Build.MODEL;
        String RELEASE = Build.VERSION.RELEASE;
        Intrinsics.checkNotNullExpressionValue(RELEASE, "RELEASE");
        IssueReportSource issueReportSource = this.contentType;
        if (issueReportSource == null || (str = issueReportSource.toString()) == null) {
            str = "";
        }
        return new IssueRequestData(str, message, RELEASE, BuildConfig.VERSION_NAME, "Lola Speak", str2, this.contentId, this.englishLevel, this.extendedType, this.extendedContent, this.wordId, this.phraseId, null, 4096, null);
    }

    private final void onFeedbackSent(FeedbackEmoji selectedReaction, boolean closeOnComplete) {
        this.presenter.setSkipOnDismiss(true);
        if (selectedReaction == FeedbackEmoji.SUPER) {
            this.presenter.presentInAppReview();
        }
        if (closeOnComplete) {
            close();
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.feedback.interactor.FeedbackInteractorInput
    public void skipFeedback(FeedbackEmoji selectedReaction, String message) {
        Intrinsics.checkNotNullParameter(message, "message");
        if (this.dialogKind != FeedbackDialogKind.FEEDBACK_NEW_JOURNEY) {
            this.presenter.setSkipOnDismiss(true);
        }
        close();
    }

    @Override // com.lolaspeak.lolaspeak.modules.feedback.interactor.FeedbackInteractorInput
    public void close() {
        this.presenter.close();
    }
}
