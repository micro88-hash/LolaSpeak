package com.lolaspeak.lolaspeak.modules.getstarted.presenter;

import kotlin.Metadata;

/* compiled from: GetStartedPresenterInput.kt */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\b\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\b\u0010\u0006\u001a\u00020\u0003H&J\b\u0010\u0007\u001a\u00020\u0003H&J \u0010\b\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\fH&¨\u0006\rÀ\u0006\u0003"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/getstarted/presenter/GetStartedPresenterInput;", "", "presentLoaderState", "", "visible", "", "presentLanguagesActivity", "presentUserLoginModal", "presentShortOnboardingActivity", "isSubscribed", "freeTrialAvailable", "freeTrialDays", "", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public interface GetStartedPresenterInput {
    void presentLanguagesActivity();

    void presentLoaderState(boolean visible);

    void presentShortOnboardingActivity(boolean isSubscribed, boolean freeTrialAvailable, int freeTrialDays);

    void presentUserLoginModal();
}
