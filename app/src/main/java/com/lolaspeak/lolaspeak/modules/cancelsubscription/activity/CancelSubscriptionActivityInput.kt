package com.lolaspeak.lolaspeak.modules.cancelsubscription.activity;

import com.lolaspeak.lolaspeak.modules.universalfeedback.model.UserComplaintReasonItem;
import java.util.List;
import kotlin.Metadata;

/* compiled from: CancelSubscriptionActivityInput.kt */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\u0016\u0010\u0004\u001a\u00020\u00032\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H&J\u0010\u0010\b\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\nH&J\b\u0010\u000b\u001a\u00020\u0003H&J\b\u0010\f\u001a\u00020\u0003H&J\b\u0010\r\u001a\u00020\u0003H&J\b\u0010\u000e\u001a\u00020\u0003H&¨\u0006\u000fÀ\u0006\u0003"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/cancelsubscription/activity/CancelSubscriptionActivityInput;", "", "close", "", "displayCancellationReasons", "reasons", "", "Lcom/lolaspeak/lolaspeak/modules/universalfeedback/model/UserComplaintReasonItem;", "displayContinueButtonState", "enabled", "", "displayConfirmationAlert", "displayStoreInstructions", "displayWebInstructions", "displayGooglePlayStartScreen", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public interface CancelSubscriptionActivityInput {
    void close();

    void displayCancellationReasons(List<UserComplaintReasonItem> reasons);

    void displayConfirmationAlert();

    void displayContinueButtonState(boolean enabled);

    void displayGooglePlayStartScreen();

    void displayStoreInstructions();

    void displayWebInstructions();
}
