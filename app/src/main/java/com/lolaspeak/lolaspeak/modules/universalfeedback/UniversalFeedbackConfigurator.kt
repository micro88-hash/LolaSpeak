package com.lolaspeak.lolaspeak.modules.universalfeedback;

import com.lolaspeak.lolaspeak.modules.universalfeedback.activity.UniversalFeedbackActivity;
import com.lolaspeak.lolaspeak.modules.universalfeedback.interactor.UniversalFeedbackInteractor;
import com.lolaspeak.lolaspeak.modules.universalfeedback.model.FeedbackKind;
import com.lolaspeak.lolaspeak.modules.universalfeedback.model.UserComplaintReason;
import com.lolaspeak.lolaspeak.modules.universalfeedback.networking.UniversalFeedbackNetworking;
import com.lolaspeak.lolaspeak.modules.universalfeedback.presenter.UniversalFeedbackPresenter;
import com.lolaspeak.lolaspeak.modules.universalfeedback.router.UniversalFeedbackRouter;
import com.lolaspeak.lolaspeak.networking.NetworkApi;
import java.io.Serializable;
import java.lang.ref.WeakReference;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: UniversalFeedbackConfigurator.kt */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u0007H\u0002J\u0010\u0010\n\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u0007H\u0002J\u0017\u0010\u000b\u001a\u0004\u0018\u00010\t2\u0006\u0010\u0006\u001a\u00020\u0007H\u0002¢\u0006\u0002\u0010\fJ\u0010\u0010\r\u001a\u00020\u000e2\u0006\u0010\u0006\u001a\u00020\u0007H\u0002J\u0016\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00110\u00102\u0006\u0010\u0006\u001a\u00020\u0007H\u0002¨\u0006\u0012"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/universalfeedback/UniversalFeedbackConfigurator;", "", "<init>", "()V", "configure", "", "activity", "Lcom/lolaspeak/lolaspeak/modules/universalfeedback/activity/UniversalFeedbackActivity;", "getRate", "", "getItemId", "getContainerId", "(Lcom/lolaspeak/lolaspeak/modules/universalfeedback/activity/UniversalFeedbackActivity;)Ljava/lang/Integer;", "getFeedbackKind", "Lcom/lolaspeak/lolaspeak/modules/universalfeedback/model/FeedbackKind;", "getReasons", "", "Lcom/lolaspeak/lolaspeak/modules/universalfeedback/model/UserComplaintReason;", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class UniversalFeedbackConfigurator {
    public static final UniversalFeedbackConfigurator INSTANCE = new UniversalFeedbackConfigurator();

    private UniversalFeedbackConfigurator() {
    }

    public final void configure(UniversalFeedbackActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        activity.configure(new UniversalFeedbackInteractor(new UniversalFeedbackPresenter(new WeakReference(activity)), new UniversalFeedbackNetworking(NetworkApi.INSTANCE.getService()), getRate(activity), getItemId(activity), getContainerId(activity), getFeedbackKind(activity), getReasons(activity)), new UniversalFeedbackRouter(new WeakReference(activity)));
    }

    private final int getRate(UniversalFeedbackActivity activity) {
        return activity.getIntent().getIntExtra(UniversalFeedbackActivity.RATE_EXTRA, 0);
    }

    private final int getItemId(UniversalFeedbackActivity activity) {
        return activity.getIntent().getIntExtra(UniversalFeedbackActivity.ITEM_ID_EXTRA, 0);
    }

    private final Integer getContainerId(UniversalFeedbackActivity activity) {
        if (activity.getIntent().hasExtra(UniversalFeedbackActivity.CONTAINER_ID_EXTRA)) {
            return Integer.valueOf(activity.getIntent().getIntExtra(UniversalFeedbackActivity.CONTAINER_ID_EXTRA, 0));
        }
        return null;
    }

    private final FeedbackKind getFeedbackKind(UniversalFeedbackActivity activity) {
        Serializable serializableExtra = activity.getIntent().getSerializableExtra(UniversalFeedbackActivity.FEEDBACK_SOURCE_EXTRA);
        Intrinsics.checkNotNull(serializableExtra, "null cannot be cast to non-null type com.lolaspeak.lolaspeak.modules.universalfeedback.model.FeedbackKind");
        return (FeedbackKind) serializableExtra;
    }

    private final List<UserComplaintReason> getReasons(UniversalFeedbackActivity activity) {
        UserComplaintReason[] userComplaintReasonArr;
        try {
            Object serializableExtra = activity.getIntent().getSerializableExtra(UniversalFeedbackActivity.REASONS_EXTRA);
            Intrinsics.checkNotNull(serializableExtra, "null cannot be cast to non-null type kotlin.Array<com.lolaspeak.lolaspeak.modules.universalfeedback.model.UserComplaintReason>");
            userComplaintReasonArr = (UserComplaintReason[]) serializableExtra;
        } catch (Exception unused) {
            userComplaintReasonArr = new UserComplaintReason[0];
        }
        return ArraysKt.toList(userComplaintReasonArr);
    }
}
