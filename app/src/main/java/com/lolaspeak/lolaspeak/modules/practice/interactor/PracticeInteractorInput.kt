package com.lolaspeak.lolaspeak.modules.practice.interactor;

import com.google.android.gms.measurement.api.AppMeasurementSdk;
import com.lolaspeak.lolaspeak.modules.practice.model.PracticeMode;
import com.lolaspeak.lolaspeak.modules.words.model.WordsCollectionKind;
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.model.PermissionsResult;
import kotlin.Metadata;

/* compiled from: PracticeInteractorInput.kt */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\u0010\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0006H&J\u0010\u0010\u0007\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\tH&J\b\u0010\n\u001a\u00020\u0003H&J\b\u0010\u000b\u001a\u00020\u0003H&J\b\u0010\f\u001a\u00020\u0003H&J\b\u0010\r\u001a\u00020\u0003H&J\b\u0010\u000e\u001a\u00020\u0003H&J\b\u0010\u000f\u001a\u00020\u0003H&J\b\u0010\u0010\u001a\u00020\u0003H&J\b\u0010\u0011\u001a\u00020\u0003H&J\b\u0010\u0012\u001a\u00020\u0003H&J\b\u0010\u0013\u001a\u00020\u0003H&J\b\u0010\u0014\u001a\u00020\u0003H&J\u0018\u0010\u0015\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0016\u001a\u00020\u0006H&J\b\u0010\u0017\u001a\u00020\u0003H&J\b\u0010\u0018\u001a\u00020\u0003H&J\b\u0010\u0019\u001a\u00020\u0003H&J\b\u0010\u001a\u001a\u00020\u0003H&J\u0010\u0010\u001b\u001a\u00020\u00032\u0006\u0010\u001c\u001a\u00020\u001dH&J\u0010\u0010\u001e\u001a\u00020\u00032\u0006\u0010\u001c\u001a\u00020\u001dH&J\b\u0010\u001f\u001a\u00020\u0003H&J\b\u0010 \u001a\u00020\u0003H&J\b\u0010!\u001a\u00020\u0003H&J\b\u0010\"\u001a\u00020\u0003H&J\b\u0010#\u001a\u00020\u0003H&J\b\u0010$\u001a\u00020\u0003H&J\b\u0010%\u001a\u00020\u0003H&J\u0010\u0010&\u001a\u00020\u00032\u0006\u0010'\u001a\u00020(H&J\b\u0010)\u001a\u00020\u0003H&J\b\u0010*\u001a\u00020\u0003H&J\b\u0010+\u001a\u00020\u0003H&J\u0018\u0010,\u001a\u00020\u00032\u0006\u0010-\u001a\u00020.2\u0006\u0010/\u001a\u00020\u0006H&J\b\u00100\u001a\u00020\u0003H&J\u0010\u00101\u001a\u00020\u00032\u0006\u00102\u001a\u000203H&J\b\u00104\u001a\u00020\u0003H&¨\u00065À\u0006\u0003"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/practice/interactor/PracticeInteractorInput;", "", "initialize", "", "setVideoProgress", "milliseconds", "", "setPracticeMode", "mode", "Lcom/lolaspeak/lolaspeak/modules/practice/model/PracticeMode;", "requestPause", "requestPlay", "destroyServices", "setActivityPaused", "setActivityResume", "setActivityStop", "requestRecognition", "requestRewindBackward", "requestUpdateSpeed", "requestPlayAudio", "requestPauseAudio", "setProgressAudio", "duration", "requestToggleSettingMenu", "notifySettingMenuDismissed", "requestToggleCloseMenu", "requestLeavingEpisode", "switchTranslations", "active", "", "switchPhrases", "setVideoCompleted", "backToEpisodeInfo", "notifySeekingCompleted", "toggleShuffleMode", "requestRewindForward", "notifyModeSettingOpened", "requestRepeat", "onWordClicked", "word", "", "requestWizardClose", "requestWizardSlowSpeed", "reportIssue", "requestAddToFavorites", "wordsCollectionKind", "Lcom/lolaspeak/lolaspeak/modules/words/model/WordsCollectionKind;", "wordsUserPackId", "favoritesClosed", "trackMicrophonePermissionsResult", "permissionsResult", "Lcom/lolaspeak/lolaspeak/services/analytics/mixpanel/model/PermissionsResult;", "requestWordsCollectionSelector", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public interface PracticeInteractorInput {
    void backToEpisodeInfo();

    void destroyServices();

    void favoritesClosed();

    void initialize();

    void notifyModeSettingOpened();

    void notifySeekingCompleted();

    void notifySettingMenuDismissed();

    void onWordClicked(String word);

    void reportIssue();

    void requestAddToFavorites(WordsCollectionKind wordsCollectionKind, int wordsUserPackId);

    void requestLeavingEpisode();

    void requestPause();

    void requestPauseAudio();

    void requestPlay();

    void requestPlayAudio();

    void requestRecognition();

    void requestRepeat();

    void requestRewindBackward();

    void requestRewindForward();

    void requestToggleCloseMenu();

    void requestToggleSettingMenu();

    void requestUpdateSpeed();

    void requestWizardClose();

    void requestWizardSlowSpeed();

    void requestWordsCollectionSelector();

    void setActivityPaused();

    void setActivityResume();

    void setActivityStop();

    void setPracticeMode(PracticeMode mode);

    void setProgressAudio(int milliseconds, int duration);

    void setVideoCompleted();

    void setVideoProgress(int milliseconds);

    void switchPhrases(boolean active);

    void switchTranslations(boolean active);

    void toggleShuffleMode();

    void trackMicrophonePermissionsResult(PermissionsResult permissionsResult);
}
