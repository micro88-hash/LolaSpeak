package com.lolaspeak.lolaspeak.modules.onboarding.presenter;

import android.net.Uri;
import com.facebook.share.internal.ShareConstants;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import com.lolaspeak.lolaspeak.modules.onboarding.activity.OnboardingActivityInput;
import com.lolaspeak.lolaspeak.modules.practice.model.PracticeState;
import com.lolaspeak.lolaspeak.modules.practice.services.SubtitlesService;
import com.lolaspeak.lolaspeak.networking.model.practice.WordIndex;
import io.sentry.profilemeasurements.ProfileMeasurement;
import java.lang.ref.WeakReference;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: OnboardingPresenter.kt */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u000b\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0016J\u0010\u0010\u0007\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\fH\u0016J\u0010\u0010\r\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\nH\u0016J\u0010\u0010\u000f\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\u0011H\u0016J\u0010\u0010\u0012\u001a\u00020\b2\u0006\u0010\u0013\u001a\u00020\u0014H\u0016J\u0010\u0010\u0015\u001a\u00020\b2\u0006\u0010\u0016\u001a\u00020\u0017H\u0016J\u0010\u0010\u0018\u001a\u00020\b2\u0006\u0010\u0019\u001a\u00020\nH\u0016J\u0016\u0010\u001a\u001a\u00020\b2\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001d0\u001cH\u0016J\u0010\u0010\u001e\u001a\u00020\b2\u0006\u0010\u001f\u001a\u00020 H\u0016J\b\u0010!\u001a\u00020\bH\u0016J\b\u0010\"\u001a\u00020\bH\u0016J\b\u0010#\u001a\u00020\bH\u0016J\u0010\u0010$\u001a\u00020\b2\u0006\u0010%\u001a\u00020 H\u0016J\b\u0010&\u001a\u00020\bH\u0016J\b\u0010'\u001a\u00020\bH\u0016J\b\u0010(\u001a\u00020\bH\u0016J\b\u0010)\u001a\u00020\bH\u0016J\u0010\u0010*\u001a\u00020\b2\u0006\u0010%\u001a\u00020 H\u0016R\u0014\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006+"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/onboarding/presenter/OnboardingPresenter;", "Lcom/lolaspeak/lolaspeak/modules/onboarding/presenter/OnboardingPresenterInput;", "activity", "Ljava/lang/ref/WeakReference;", "Lcom/lolaspeak/lolaspeak/modules/onboarding/activity/OnboardingActivityInput;", "<init>", "(Ljava/lang/ref/WeakReference;)V", "presentVideo", "", "rawId", "", "MEDIA_URI", "Landroid/net/Uri;", "presentCurrentProgress", "percents", "presentSubtitles", "subtitles", "Lcom/lolaspeak/lolaspeak/modules/practice/services/SubtitlesService$Subtitles;", "presentCurrentState", "state", "Lcom/lolaspeak/lolaspeak/modules/practice/model/PracticeState;", "presentSegmentProgress", "percent", "", "seekVideoTo", "milliseconds", "presentRecognitionPhrase", "indices", "", "Lcom/lolaspeak/lolaspeak/networking/model/practice/WordIndex;", "presentSpeakAnimation", "active", "", "stop", "mute", "unMute", "toggleWatchingReviewLabel", "visible", "congratulate", "hideRewindForwardButton", "presentFirstLaunchScreen", "presentPermissionsRequest", "presentPressToSpeakTooltip", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class OnboardingPresenter implements OnboardingPresenterInput {
    private final WeakReference<OnboardingActivityInput> activity;

    public OnboardingPresenter(WeakReference<OnboardingActivityInput> activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.activity = activity;
    }

    @Override // com.lolaspeak.lolaspeak.modules.onboarding.presenter.OnboardingPresenterInput
    public void presentVideo(int rawId) {
        OnboardingActivityInput onboardingActivityInput = this.activity.get();
        if (onboardingActivityInput != null) {
            onboardingActivityInput.displayVideo(rawId);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.onboarding.presenter.OnboardingPresenterInput
    public void presentVideo(Uri uri) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        OnboardingActivityInput onboardingActivityInput = this.activity.get();
        if (onboardingActivityInput != null) {
            onboardingActivityInput.displayVideo(uri);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.onboarding.presenter.OnboardingPresenterInput
    public void presentCurrentProgress(int percents) {
        OnboardingActivityInput onboardingActivityInput = this.activity.get();
        if (onboardingActivityInput != null) {
            onboardingActivityInput.displayCurrentProgress(percents);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.onboarding.presenter.OnboardingPresenterInput
    public void presentSubtitles(SubtitlesService.Subtitles subtitles) {
        Intrinsics.checkNotNullParameter(subtitles, "subtitles");
        OnboardingActivityInput onboardingActivityInput = this.activity.get();
        if (onboardingActivityInput != null) {
            onboardingActivityInput.displaySubtitles(subtitles);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.onboarding.presenter.OnboardingPresenterInput
    public void presentCurrentState(PracticeState state) {
        Intrinsics.checkNotNullParameter(state, "state");
        OnboardingActivityInput onboardingActivityInput = this.activity.get();
        if (onboardingActivityInput != null) {
            onboardingActivityInput.displayCurrentState(state);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.onboarding.presenter.OnboardingPresenterInput
    public void presentSegmentProgress(float percent) {
        OnboardingActivityInput onboardingActivityInput = this.activity.get();
        if (onboardingActivityInput != null) {
            onboardingActivityInput.displaySegmentProgress(percent);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.onboarding.presenter.OnboardingPresenterInput
    public void seekVideoTo(int milliseconds) {
        OnboardingActivityInput onboardingActivityInput = this.activity.get();
        if (onboardingActivityInput != null) {
            onboardingActivityInput.seekVideoTo(milliseconds);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.onboarding.presenter.OnboardingPresenterInput
    public void presentRecognitionPhrase(List<WordIndex> indices) {
        Intrinsics.checkNotNullParameter(indices, "indices");
        OnboardingActivityInput onboardingActivityInput = this.activity.get();
        if (onboardingActivityInput != null) {
            onboardingActivityInput.displayRecognitionPhrase(indices);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.onboarding.presenter.OnboardingPresenterInput
    public void presentSpeakAnimation(boolean active) {
        OnboardingActivityInput onboardingActivityInput = this.activity.get();
        if (onboardingActivityInput != null) {
            onboardingActivityInput.displaySpeakAnimation(active);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.onboarding.presenter.OnboardingPresenterInput
    public void stop() {
        OnboardingActivityInput onboardingActivityInput = this.activity.get();
        if (onboardingActivityInput != null) {
            onboardingActivityInput.stop();
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.onboarding.presenter.OnboardingPresenterInput
    public void mute() {
        OnboardingActivityInput onboardingActivityInput = this.activity.get();
        if (onboardingActivityInput != null) {
            onboardingActivityInput.mute();
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.onboarding.presenter.OnboardingPresenterInput
    public void unMute() {
        OnboardingActivityInput onboardingActivityInput = this.activity.get();
        if (onboardingActivityInput != null) {
            onboardingActivityInput.unMute();
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.onboarding.presenter.OnboardingPresenterInput
    public void toggleWatchingReviewLabel(boolean visible) {
        OnboardingActivityInput onboardingActivityInput = this.activity.get();
        if (onboardingActivityInput != null) {
            onboardingActivityInput.toggleWatchingReviewLabel(visible);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.onboarding.presenter.OnboardingPresenterInput
    public void congratulate() {
        OnboardingActivityInput onboardingActivityInput = this.activity.get();
        if (onboardingActivityInput != null) {
            onboardingActivityInput.congratulate();
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.onboarding.presenter.OnboardingPresenterInput
    public void hideRewindForwardButton() {
        OnboardingActivityInput onboardingActivityInput = this.activity.get();
        if (onboardingActivityInput != null) {
            onboardingActivityInput.hideRewindForwardButton();
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.onboarding.presenter.OnboardingPresenterInput
    public void presentFirstLaunchScreen() {
        OnboardingActivityInput onboardingActivityInput = this.activity.get();
        if (onboardingActivityInput != null) {
            onboardingActivityInput.displayFirstLaunchScreen();
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.onboarding.presenter.OnboardingPresenterInput
    public void presentPermissionsRequest() {
        OnboardingActivityInput onboardingActivityInput = this.activity.get();
        if (onboardingActivityInput != null) {
            onboardingActivityInput.displayPermissionsRequest();
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.onboarding.presenter.OnboardingPresenterInput
    public void presentPressToSpeakTooltip(boolean visible) {
        OnboardingActivityInput onboardingActivityInput = this.activity.get();
        if (onboardingActivityInput != null) {
            onboardingActivityInput.displayPressToSpeakTooltip(visible);
        }
    }
}
