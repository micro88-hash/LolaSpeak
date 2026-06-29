package com.lolaspeak.lolaspeak.modules.cancelsubscription.interactor;

import com.lolaspeak.lolaspeak.modules.universalfeedback.model.UserComplaintReasonItem;
import kotlin.Metadata;

/* compiled from: CancelSubscriptionInteractorInput.kt */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\b\u0010\u0004\u001a\u00020\u0003H&J\u0010\u0010\u0005\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0007H&J\u0010\u0010\b\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\nH&J\b\u0010\u000b\u001a\u00020\u0003H&J\b\u0010\f\u001a\u00020\u0003H&J\b\u0010\r\u001a\u00020\u0003H&¨\u0006\u000eÀ\u0006\u0003"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/cancelsubscription/interactor/CancelSubscriptionInteractorInput;", "", "close", "", "initialize", "reasonSelected", "model", "Lcom/lolaspeak/lolaspeak/modules/universalfeedback/model/UserComplaintReasonItem;", "reasonTextChanged", "text", "", "requestContinue", "continueCancellation", "requestGooglePlayStartScreen", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public interface CancelSubscriptionInteractorInput {
    void close();

    void continueCancellation();

    void initialize();

    void reasonSelected(UserComplaintReasonItem model);

    void reasonTextChanged(String text);

    void requestContinue();

    void requestGooglePlayStartScreen();
}
