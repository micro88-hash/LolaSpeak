package com.lolaspeak.lolaspeak.modules.onboarding.interactor;

import com.lolaspeak.lolaspeak.services.analytics.mixpanel.model.PermissionsResult;
import kotlin.Metadata;

/* compiled from: OnboardingInteractorInput.kt */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\u0018\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0006H&J\b\u0010\b\u001a\u00020\u0003H&J\b\u0010\t\u001a\u00020\u0003H&J\b\u0010\n\u001a\u00020\u0003H&J\b\u0010\u000b\u001a\u00020\u0003H&J\b\u0010\f\u001a\u00020\u0003H&J\b\u0010\r\u001a\u00020\u0003H&J\b\u0010\u000e\u001a\u00020\u0003H&J\b\u0010\u000f\u001a\u00020\u0003H&J\b\u0010\u0010\u001a\u00020\u0003H&J\b\u0010\u0011\u001a\u00020\u0003H&J\b\u0010\u0012\u001a\u00020\u0003H&J\b\u0010\u0013\u001a\u00020\u0003H&J\u0010\u0010\u0014\u001a\u00020\u00032\u0006\u0010\u0015\u001a\u00020\u0016H&¨\u0006\u0017À\u0006\u0003"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/onboarding/interactor/OnboardingInteractorInput;", "", "initialize", "", "setVideoProgress", "milliseconds", "", "duration", "requestPause", "requestPlay", "destroyServices", "setActivityPaused", "setActivityResume", "setActivityStop", "requestRecognition", "requestRewindSegmentToStart", "requestClose", "setVideoCompleted", "notifySeekingCompleted", "requestRewindForward", "trackMicrophonePermissionsResult", "permissionsResult", "Lcom/lolaspeak/lolaspeak/services/analytics/mixpanel/model/PermissionsResult;", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public interface OnboardingInteractorInput {
    void destroyServices();

    void initialize();

    void notifySeekingCompleted();

    void requestClose();

    void requestPause();

    void requestPlay();

    void requestRecognition();

    void requestRewindForward();

    void requestRewindSegmentToStart();

    void setActivityPaused();

    void setActivityResume();

    void setActivityStop();

    void setVideoCompleted();

    void setVideoProgress(int milliseconds, int duration);

    void trackMicrophonePermissionsResult(PermissionsResult permissionsResult);
}
