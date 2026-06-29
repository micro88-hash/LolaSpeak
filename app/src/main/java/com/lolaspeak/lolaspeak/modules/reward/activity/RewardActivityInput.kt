package com.lolaspeak.lolaspeak.modules.reward.activity;

import android.text.Spannable;
import kotlin.Metadata;

/* compiled from: RewardActivityInput.kt */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0013\bf\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H&J\u0010\u0010\b\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\u0005H&J\u0010\u0010\n\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00020\u0005H&J\b\u0010\f\u001a\u00020\u0003H&J\u0010\u0010\r\u001a\u00020\u00032\u0006\u0010\u000e\u001a\u00020\u000fH&J\u0018\u0010\u0010\u001a\u00020\u00032\u0006\u0010\u0011\u001a\u00020\u00052\u0006\u0010\u0012\u001a\u00020\u0007H&J\u0010\u0010\u0013\u001a\u00020\u00032\u0006\u0010\u0014\u001a\u00020\u0015H&J \u0010\u0016\u001a\u00020\u00032\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u0018H&J\b\u0010\u001a\u001a\u00020\u0003H&J\b\u0010\u001b\u001a\u00020\u0003H&J\b\u0010\u001c\u001a\u00020\u0003H&J\u0018\u0010\u001d\u001a\u00020\u00032\u0006\u0010\u001e\u001a\u00020\u00052\u0006\u0010\u001f\u001a\u00020\u0005H&J\b\u0010 \u001a\u00020\u0003H&J\b\u0010!\u001a\u00020\u0003H&J\b\u0010\"\u001a\u00020\u0003H&J\b\u0010#\u001a\u00020\u0003H&J\b\u0010$\u001a\u00020\u0003H&J\b\u0010%\u001a\u00020\u0003H&J\b\u0010&\u001a\u00020\u0003H&J\u0010\u0010'\u001a\u00020\u00032\u0006\u0010(\u001a\u00020\u0005H&J\b\u0010)\u001a\u00020\u0003H&J\b\u0010*\u001a\u00020\u0003H&¨\u0006+À\u0006\u0003"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/reward/activity/RewardActivityInput;", "", "displayQuality", "", "quality", "", "isOscarMode", "", "displayPronunciationScore", "score", "displayNewPronunciationScore", "newScore", "displayModuleAsPracticeReward", "displayTitle", "title", "", "displayOscarProgress", "progress", "withAnimation", "animateNegativeScript", "spannable", "Landroid/text/Spannable;", "animatePositiveScript", "animationPositionX", "", "animationPositionY", "closeActivity", "displayTryAgain", "displayCongratulationVideo", "displaySmoothnessIntonationScreen", "smoothness", "intonation", "displayPronunciationScoreScreen", "displayUpdatedPronunciationScoreScreen", "displayStopExampleAudio", "displayPlayingChoppyState", "displayPlayingFluentState", "displayPlayingMonotoneState", "displayPlayingExpressiveState", "displayPronunciation", "episodeId", "stopProgressAudio", "playProgressCompletedAudio", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public interface RewardActivityInput {
    void animateNegativeScript(Spannable spannable);

    void animatePositiveScript(Spannable spannable, double animationPositionX, double animationPositionY);

    void closeActivity();

    void displayCongratulationVideo();

    void displayModuleAsPracticeReward();

    void displayNewPronunciationScore(int newScore);

    void displayOscarProgress(int progress, boolean withAnimation);

    void displayPlayingChoppyState();

    void displayPlayingExpressiveState();

    void displayPlayingFluentState();

    void displayPlayingMonotoneState();

    void displayPronunciation(int episodeId);

    void displayPronunciationScore(int score);

    void displayPronunciationScoreScreen();

    void displayQuality(int quality, boolean isOscarMode);

    void displaySmoothnessIntonationScreen(int smoothness, int intonation);

    void displayStopExampleAudio();

    void displayTitle(String title);

    void displayTryAgain();

    void displayUpdatedPronunciationScoreScreen();

    void playProgressCompletedAudio();

    void stopProgressAudio();
}
