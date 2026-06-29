package com.lolaspeak.lolaspeak.modules.onboarding.activity;

import android.net.Uri;
import com.facebook.share.internal.ShareConstants;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import com.lolaspeak.lolaspeak.modules.practice.model.PracticeState;
import com.lolaspeak.lolaspeak.modules.practice.services.SubtitlesService;
import com.lolaspeak.lolaspeak.networking.model.practice.WordIndex;
import io.sentry.profilemeasurements.ProfileMeasurement;
import java.util.List;
import kotlin.Metadata;

/* compiled from: OnboardingActivityInput.kt */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u000b\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0007H&J\u0010\u0010\b\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\u0005H&J\u0010\u0010\n\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00020\fH&J\u0010\u0010\r\u001a\u00020\u00032\u0006\u0010\u000e\u001a\u00020\u000fH&J\u0010\u0010\u0010\u001a\u00020\u00032\u0006\u0010\u0011\u001a\u00020\u0012H&J\u0010\u0010\u0013\u001a\u00020\u00032\u0006\u0010\u0014\u001a\u00020\u0005H&J\u0016\u0010\u0015\u001a\u00020\u00032\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00180\u0017H&J\u0010\u0010\u0019\u001a\u00020\u00032\u0006\u0010\u001a\u001a\u00020\u001bH&J\b\u0010\u001c\u001a\u00020\u0003H&J\b\u0010\u001d\u001a\u00020\u0003H&J\b\u0010\u001e\u001a\u00020\u0003H&J\u0010\u0010\u001f\u001a\u00020\u00032\u0006\u0010 \u001a\u00020\u001bH&J\b\u0010!\u001a\u00020\u0003H&J\b\u0010\"\u001a\u00020\u0003H&J\b\u0010#\u001a\u00020\u0003H&J\b\u0010$\u001a\u00020\u0003H&J\u0010\u0010%\u001a\u00020\u00032\u0006\u0010 \u001a\u00020\u001bH&¨\u0006&À\u0006\u0003"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/onboarding/activity/OnboardingActivityInput;", "", "displayVideo", "", "rawId", "", "MEDIA_URI", "Landroid/net/Uri;", "displayCurrentProgress", "percents", "displaySubtitles", "subtitles", "Lcom/lolaspeak/lolaspeak/modules/practice/services/SubtitlesService$Subtitles;", "displayCurrentState", "state", "Lcom/lolaspeak/lolaspeak/modules/practice/model/PracticeState;", "displaySegmentProgress", "percent", "", "seekVideoTo", "milliseconds", "displayRecognitionPhrase", "indices", "", "Lcom/lolaspeak/lolaspeak/networking/model/practice/WordIndex;", "displaySpeakAnimation", "active", "", "mute", "unMute", "stop", "toggleWatchingReviewLabel", "visible", "congratulate", "hideRewindForwardButton", "displayFirstLaunchScreen", "displayPermissionsRequest", "displayPressToSpeakTooltip", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public interface OnboardingActivityInput {
    void congratulate();

    void displayCurrentProgress(int percents);

    void displayCurrentState(PracticeState state);

    void displayFirstLaunchScreen();

    void displayPermissionsRequest();

    void displayPressToSpeakTooltip(boolean visible);

    void displayRecognitionPhrase(List<WordIndex> indices);

    void displaySegmentProgress(float percent);

    void displaySpeakAnimation(boolean active);

    void displaySubtitles(SubtitlesService.Subtitles subtitles);

    void displayVideo(int rawId);

    void displayVideo(Uri uri);

    void hideRewindForwardButton();

    void mute();

    void seekVideoTo(int milliseconds);

    void stop();

    void toggleWatchingReviewLabel(boolean visible);

    void unMute();
}
