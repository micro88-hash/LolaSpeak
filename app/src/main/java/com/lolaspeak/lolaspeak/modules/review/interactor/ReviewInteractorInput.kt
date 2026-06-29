package com.lolaspeak.lolaspeak.modules.review.interactor;

import com.google.android.gms.measurement.api.AppMeasurementSdk;
import io.sentry.profilemeasurements.ProfileMeasurement;
import kotlin.Metadata;

/* compiled from: ReviewInteractorInput.kt */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\b\u0010\u0004\u001a\u00020\u0003H&J\b\u0010\u0005\u001a\u00020\u0003H&J\b\u0010\u0006\u001a\u00020\u0003H&J\b\u0010\u0007\u001a\u00020\u0003H&J \u0010\b\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\nH&J\u0018\u0010\r\u001a\u00020\u00032\u0006\u0010\u000e\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\nH&J\b\u0010\u000f\u001a\u00020\u0003H&J\u0018\u0010\u0010\u001a\u00020\u00032\u0006\u0010\u0011\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\nH&J\b\u0010\u0012\u001a\u00020\u0003H&J\u0010\u0010\u0013\u001a\u00020\u00032\u0006\u0010\u0014\u001a\u00020\u0015H&J\u0010\u0010\u0016\u001a\u00020\u00032\u0006\u0010\u0017\u001a\u00020\u0015H&J\u0010\u0010\u0018\u001a\u00020\u00032\u0006\u0010\u0017\u001a\u00020\u0015H&J\b\u0010\u0019\u001a\u00020\u0003H&J\u0010\u0010\u001a\u001a\u00020\u00032\u0006\u0010\u001b\u001a\u00020\u001cH&J\b\u0010\u001d\u001a\u00020\u0003H&¨\u0006\u001eÀ\u0006\u0003"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/review/interactor/ReviewInteractorInput;", "", "requestClose", "", "requestSettingMenu", "notifySettingMenuDismissed", "requestPlay", "requestWatchAgain", "requestSeekOn", "millis", "", "currentPosition", "duration", "requestSeekTo", "percent", "requestPause", "notifyProgressWasUpdated", "progress", "notifySeekingWasCompleted", "requestToChangeVideo", "isNative", "", "switchPhrases", "active", "switchTranslations", "notifyVideoFinished", "initialize", "filePath", "", "reportIssue", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public interface ReviewInteractorInput {
    void initialize(String filePath);

    void notifyProgressWasUpdated(int progress, int duration);

    void notifySeekingWasCompleted();

    void notifySettingMenuDismissed();

    void notifyVideoFinished();

    void reportIssue();

    void requestClose();

    void requestPause();

    void requestPlay();

    void requestSeekOn(int millis, int currentPosition, int duration);

    void requestSeekTo(int percent, int duration);

    void requestSettingMenu();

    void requestToChangeVideo(boolean isNative);

    void requestWatchAgain();

    void switchPhrases(boolean active);

    void switchTranslations(boolean active);
}
