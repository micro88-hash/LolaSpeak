package com.lolaspeak.lolaspeak.modules.reward.presenter;

import androidx.media3.common.MimeTypes;
import com.lolaspeak.lolaspeak.modules.reward.model.SmoothnessIntonationAudio;
import kotlin.Metadata;

/* compiled from: RewardPresenterInput.kt */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0006\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\t\bf\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H&J0\u0010\b\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\fH&J\b\u0010\u000e\u001a\u00020\u0003H&J\u0018\u0010\u000f\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\u0005H&J\u0018\u0010\u0010\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H&J\u0010\u0010\u0011\u001a\u00020\u00032\u0006\u0010\u0012\u001a\u00020\u0005H&J\b\u0010\u0013\u001a\u00020\u0003H&J\b\u0010\u0014\u001a\u00020\u0003H&J\b\u0010\u0015\u001a\u00020\u0003H&J\u0018\u0010\u0016\u001a\u00020\u00032\u0006\u0010\u0017\u001a\u00020\u00052\u0006\u0010\u0018\u001a\u00020\u0005H&J\b\u0010\u0019\u001a\u00020\u0003H&J\u0010\u0010\u001a\u001a\u00020\u00032\u0006\u0010\u001b\u001a\u00020\u001cH&J\b\u0010\u001d\u001a\u00020\u0003H&J\b\u0010\u001e\u001a\u00020\u0003H&J\u0010\u0010\u001f\u001a\u00020\u00032\u0006\u0010 \u001a\u00020\u0005H&J\u0010\u0010!\u001a\u00020\u00032\u0006\u0010\"\u001a\u00020\u0005H&J\b\u0010#\u001a\u00020\u0003H&J\b\u0010$\u001a\u00020\u0003H&¨\u0006%À\u0006\u0003"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/reward/presenter/RewardPresenterInput;", "", "presentTitle", "", "quality", "", "isOscarMode", "", "presentDescription", "episodesCount", "finishedEpisodesCount", "animationPositionX", "", "animationPositionY", "presentModuleAsPracticeReward", "presentOscarProgress", "presentQuality", "presentPronunciationScore", "score", "closeActivity", "presentTryAgain", "presentCongratulationVideo", "presentSmoothnessIntonationScreen", "smoothness", "intonation", "presentPronunciationScoreScreen", "presentPlayExampleAudio", "audio", "Lcom/lolaspeak/lolaspeak/modules/reward/model/SmoothnessIntonationAudio;", "presentStopExampleAudio", "presentUpdatedPronunciationScoreScreen", "presentNewPronunciationScore", "newScore", "presentPronunciation", "episodeId", "stopProgressAudio", "presentProgressCompletedAudio", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public interface RewardPresenterInput {
    void closeActivity();

    void presentCongratulationVideo();

    void presentDescription(int quality, int episodesCount, int finishedEpisodesCount, double animationPositionX, double animationPositionY);

    void presentModuleAsPracticeReward();

    void presentNewPronunciationScore(int newScore);

    void presentOscarProgress(int episodesCount, int finishedEpisodesCount);

    void presentPlayExampleAudio(SmoothnessIntonationAudio audio);

    void presentProgressCompletedAudio();

    void presentPronunciation(int episodeId);

    void presentPronunciationScore(int score);

    void presentPronunciationScoreScreen();

    void presentQuality(int quality, boolean isOscarMode);

    void presentSmoothnessIntonationScreen(int smoothness, int intonation);

    void presentStopExampleAudio();

    void presentTitle(int quality, boolean isOscarMode);

    void presentTryAgain();

    void presentUpdatedPronunciationScoreScreen();

    void stopProgressAudio();
}
