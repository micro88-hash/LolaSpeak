package com.lolaspeak.lolaspeak.modules.reward.interactor;

import androidx.media3.common.MimeTypes;
import com.lolaspeak.lolaspeak.modules.reward.model.SmoothnessIntonationAudio;
import kotlin.Metadata;

/* compiled from: RewardInteractorInput.kt */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0006\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0005H&J\u0018\u0010\u0007\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0005H&J\b\u0010\b\u001a\u00020\u0003H&J\b\u0010\t\u001a\u00020\u0003H&J\b\u0010\n\u001a\u00020\u0003H&J\b\u0010\u000b\u001a\u00020\u0003H&J\b\u0010\f\u001a\u00020\u0003H&J\u0010\u0010\r\u001a\u00020\u00032\u0006\u0010\u000e\u001a\u00020\u000fH&J\b\u0010\u0010\u001a\u00020\u0003H&J\b\u0010\u0011\u001a\u00020\u0003H&J\b\u0010\u0012\u001a\u00020\u0003H&J\u0010\u0010\u0013\u001a\u00020\u00032\u0006\u0010\u0014\u001a\u00020\u0015H&J\b\u0010\u0016\u001a\u00020\u0003H&¨\u0006\u0017À\u0006\u0003"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/reward/interactor/RewardInteractorInput;", "", "notifyProgressAnimationEnd", "", "x", "", "y", "notifyPronunciationProgressAnimationEnd", "requestInitialData", "requestToCloseActivity", "requestToSkipPronunciation", "requestToRepeat", "requestSmoothnessIntonationScreen", "requestPlayExampleAudio", "audio", "Lcom/lolaspeak/lolaspeak/modules/reward/model/SmoothnessIntonationAudio;", "requestStopExampleAudio", "requestPronunciationScoreScreen", "requestUpdatedPronunciationScoreScreen", "requestNewPronunciationScore", "newScore", "", "openPronunciation", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public interface RewardInteractorInput {
    void notifyProgressAnimationEnd(double x, double y);

    void notifyPronunciationProgressAnimationEnd(double x, double y);

    void openPronunciation();

    void requestInitialData();

    void requestNewPronunciationScore(int newScore);

    void requestPlayExampleAudio(SmoothnessIntonationAudio audio);

    void requestPronunciationScoreScreen();

    void requestSmoothnessIntonationScreen();

    void requestStopExampleAudio();

    void requestToCloseActivity();

    void requestToRepeat();

    void requestToSkipPronunciation();

    void requestUpdatedPronunciationScoreScreen();
}
