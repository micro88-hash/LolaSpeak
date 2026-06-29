package com.lolaspeak.lolaspeak.modules.feedback;

import android.app.Application;
import android.os.Bundle;
import androidx.fragment.app.FragmentActivity;
import com.lolaspeak.lolaspeak.modules.feedback.fragment.FeedbackFragment;
import com.lolaspeak.lolaspeak.modules.feedback.interactor.FeedbackInteractor;
import com.lolaspeak.lolaspeak.modules.feedback.model.FeedbackDialogKind;
import com.lolaspeak.lolaspeak.modules.feedback.model.IssueReportSource;
import com.lolaspeak.lolaspeak.modules.feedback.networking.FeedbackNetworking;
import com.lolaspeak.lolaspeak.modules.feedback.presenter.FeedbackPresenter;
import com.lolaspeak.lolaspeak.modules.feedback.router.FeedbackRouter;
import com.lolaspeak.lolaspeak.modules.journey.model.NewJourneyItemFeedback;
import com.lolaspeak.lolaspeak.modules.universalfeedback.networking.UniversalFeedbackNetworking;
import com.lolaspeak.lolaspeak.networking.NetworkApi;
import io.sentry.protocol.Request;
import java.io.Serializable;
import java.lang.ref.WeakReference;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: FeedbackConfigurator.kt */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u0007H\u0002J\u0017\u0010\n\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u0006\u001a\u00020\u0007H\u0002¢\u0006\u0002\u0010\fJ\u0017\u0010\r\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u0006\u001a\u00020\u0007H\u0002¢\u0006\u0002\u0010\fJ\u0017\u0010\u000e\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u0006\u001a\u00020\u0007H\u0002¢\u0006\u0002\u0010\fJ\u0012\u0010\u000f\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u0006\u001a\u00020\u0007H\u0002J\u0017\u0010\u0011\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u0006\u001a\u00020\u0007H\u0002¢\u0006\u0002\u0010\fJ\u0012\u0010\u0012\u001a\u0004\u0018\u00010\u00132\u0006\u0010\u0006\u001a\u00020\u0007H\u0002J\u0012\u0010\u0014\u001a\u0004\u0018\u00010\u00132\u0006\u0010\u0006\u001a\u00020\u0007H\u0002J\u0012\u0010\u0015\u001a\u0004\u0018\u00010\u00132\u0006\u0010\u0006\u001a\u00020\u0007H\u0002J\u0012\u0010\u0016\u001a\u0004\u0018\u00010\u00172\u0006\u0010\u0006\u001a\u00020\u0007H\u0002J\u0017\u0010\u0018\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u0006\u001a\u00020\u0007H\u0002¢\u0006\u0002\u0010\fJ\u0017\u0010\u0019\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u0006\u001a\u00020\u0007H\u0002¢\u0006\u0002\u0010\f¨\u0006\u001a"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/feedback/FeedbackConfigurator;", "", "<init>", "()V", "configure", "", "fragment", "Lcom/lolaspeak/lolaspeak/modules/feedback/fragment/FeedbackFragment;", "getFeedbackDialogKind", "Lcom/lolaspeak/lolaspeak/modules/feedback/model/FeedbackDialogKind;", "getEpisodeId", "", "(Lcom/lolaspeak/lolaspeak/modules/feedback/fragment/FeedbackFragment;)Ljava/lang/Integer;", "getCourseId", "getChatId", "getIssueReportContentType", "Lcom/lolaspeak/lolaspeak/modules/feedback/model/IssueReportSource;", "getIssueReportContentId", "getIssueReportEnglishLevel", "", "getIssueReportExtendedType", "getIssueReportExtendedContent", "getNewJourneyItemFeedback", "Lcom/lolaspeak/lolaspeak/modules/journey/model/NewJourneyItemFeedback;", "getIssueReportWordId", "getIssueReportPhraseId", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class FeedbackConfigurator {
    public static final FeedbackConfigurator INSTANCE = new FeedbackConfigurator();

    private FeedbackConfigurator() {
    }

    public final void configure(FeedbackFragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        FragmentActivity activity = fragment.getActivity();
        if (activity == null) {
            return;
        }
        FeedbackRouter feedbackRouter = new FeedbackRouter(new WeakReference(fragment));
        FeedbackPresenter feedbackPresenter = new FeedbackPresenter(new WeakReference(fragment));
        Application application = activity.getApplication();
        Intrinsics.checkNotNull(application, "null cannot be cast to non-null type com.lolaspeak.lolaspeak.Application");
        fragment.configure(new FeedbackInteractor(feedbackPresenter, new FeedbackNetworking(NetworkApi.INSTANCE.getService()), new UniversalFeedbackNetworking(NetworkApi.INSTANCE.getService()), ((com.lolaspeak.lolaspeak.Application) application).getMixpanelAnalytics(), getFeedbackDialogKind(fragment), getEpisodeId(fragment), getCourseId(fragment), getChatId(fragment), getIssueReportContentType(fragment), getIssueReportContentId(fragment), getIssueReportEnglishLevel(fragment), getIssueReportExtendedType(fragment), getIssueReportExtendedContent(fragment), getNewJourneyItemFeedback(fragment), getIssueReportWordId(fragment), getIssueReportPhraseId(fragment)), feedbackRouter);
    }

    private final FeedbackDialogKind getFeedbackDialogKind(FeedbackFragment fragment) {
        Bundle arguments = fragment.getArguments();
        Serializable serializable = arguments != null ? arguments.getSerializable(FeedbackFragment.DIALOG_KIND_PARAM) : null;
        FeedbackDialogKind feedbackDialogKind = serializable instanceof FeedbackDialogKind ? (FeedbackDialogKind) serializable : null;
        return feedbackDialogKind == null ? FeedbackDialogKind.FEEDBACK_EPISODE : feedbackDialogKind;
    }

    private final Integer getEpisodeId(FeedbackFragment fragment) {
        Bundle arguments = fragment.getArguments();
        if (arguments != null) {
            return Integer.valueOf(arguments.getInt(FeedbackFragment.EPISODE_ID_PARAM));
        }
        return null;
    }

    private final Integer getCourseId(FeedbackFragment fragment) {
        Bundle arguments = fragment.getArguments();
        if (arguments != null) {
            return Integer.valueOf(arguments.getInt(FeedbackFragment.COURSE_ID_PARAM));
        }
        return null;
    }

    private final Integer getChatId(FeedbackFragment fragment) {
        Bundle arguments = fragment.getArguments();
        if (arguments != null) {
            return Integer.valueOf(arguments.getInt(FeedbackFragment.CHAT_ID_PARAM));
        }
        return null;
    }

    private final IssueReportSource getIssueReportContentType(FeedbackFragment fragment) {
        Bundle arguments = fragment.getArguments();
        Serializable serializable = arguments != null ? arguments.getSerializable(FeedbackFragment.CONTENT_TYPE_PARAM) : null;
        if (serializable instanceof IssueReportSource) {
            return (IssueReportSource) serializable;
        }
        return null;
    }

    private final Integer getIssueReportContentId(FeedbackFragment fragment) {
        Bundle arguments = fragment.getArguments();
        if (arguments != null) {
            return Integer.valueOf(arguments.getInt(FeedbackFragment.CONTENT_ID_PARAM));
        }
        return null;
    }

    private final String getIssueReportEnglishLevel(FeedbackFragment fragment) {
        Bundle arguments = fragment.getArguments();
        if (arguments != null) {
            return arguments.getString(FeedbackFragment.ENGLISH_LEVEL_PARAM);
        }
        return null;
    }

    private final String getIssueReportExtendedType(FeedbackFragment fragment) {
        Bundle arguments = fragment.getArguments();
        if (arguments != null) {
            return arguments.getString(FeedbackFragment.EXTENDED_TYPE_PARAM);
        }
        return null;
    }

    private final String getIssueReportExtendedContent(FeedbackFragment fragment) {
        Bundle arguments = fragment.getArguments();
        if (arguments != null) {
            return arguments.getString(FeedbackFragment.EXTENDED_CONTENT_PARAM);
        }
        return null;
    }

    private final NewJourneyItemFeedback getNewJourneyItemFeedback(FeedbackFragment fragment) {
        Bundle arguments = fragment.getArguments();
        if (arguments != null) {
            return (NewJourneyItemFeedback) arguments.getParcelable(FeedbackFragment.NEW_JOURNEY_ITEM_FEEDBACK_PARAM);
        }
        return null;
    }

    private final Integer getIssueReportWordId(FeedbackFragment fragment) {
        Bundle arguments = fragment.getArguments();
        if (arguments != null) {
            return Integer.valueOf(arguments.getInt(FeedbackFragment.WORD_ID_PARAM));
        }
        return null;
    }

    private final Integer getIssueReportPhraseId(FeedbackFragment fragment) {
        Bundle arguments = fragment.getArguments();
        if (arguments != null) {
            return Integer.valueOf(arguments.getInt(FeedbackFragment.PHRASE_ID_PARAM));
        }
        return null;
    }
}
