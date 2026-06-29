package com.lolaspeak.lolaspeak.modules.studybuddy.interactor;

import com.lolaspeak.lolaspeak.modules.words.model.WordsCollectionKind;
import kotlin.Metadata;

/* compiled from: StudyBuddyInteractorInput.kt */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\u0010\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0006H&J\u0010\u0010\u0007\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\u0006H&J\b\u0010\t\u001a\u00020\u0003H&J\b\u0010\n\u001a\u00020\u0003H&J\b\u0010\u000b\u001a\u00020\u0003H&J\b\u0010\f\u001a\u00020\u0003H&J\b\u0010\r\u001a\u00020\u0003H&J\b\u0010\u000e\u001a\u00020\u0003H&J\b\u0010\u000f\u001a\u00020\u0003H&J\b\u0010\u0010\u001a\u00020\u0003H&J\b\u0010\u0011\u001a\u00020\u0003H&J\b\u0010\u0012\u001a\u00020\u0003H&J\b\u0010\u0013\u001a\u00020\u0003H&J\b\u0010\u0014\u001a\u00020\u0003H&J\b\u0010\u0015\u001a\u00020\u0003H&J\b\u0010\u0016\u001a\u00020\u0003H&J\b\u0010\u0017\u001a\u00020\u0003H&J\u0018\u0010\u0018\u001a\u00020\u00032\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u001cH&J\b\u0010\u001d\u001a\u00020\u0003H&J\b\u0010\u001e\u001a\u00020\u0003H&J\b\u0010\u001f\u001a\u00020\u0003H&J\b\u0010 \u001a\u00020\u0003H&¨\u0006!À\u0006\u0003"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/studybuddy/interactor/StudyBuddyInteractorInput;", "", "requestPermissions", "", "onPermissionResult", "granted", "", "checkMediaVolume", "mediaVolumeMuted", "initialize", "initializeAudioRecorder", "releaseAudioRecorder", "releaseSimpleRecognizer", "reportIssue", "requestClose", "newPracticeFromReward", "tryAgainFromReward", "onAudioPlaybackEnded", "requestToRepeatTask", "requestPause", "requestResume", "requestHint", "requestHintAudio", "requestWordsCollectionSelector", "requestFavoritesAdd", "wordsCollectionKind", "Lcom/lolaspeak/lolaspeak/modules/words/model/WordsCollectionKind;", "wordsUserPackId", "", "requestMistakeDetails", "requestSkip", "trackCloseEvent", "trackPauseEvent", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public interface StudyBuddyInteractorInput {
    void checkMediaVolume(boolean mediaVolumeMuted);

    void initialize();

    void initializeAudioRecorder();

    void newPracticeFromReward();

    void onAudioPlaybackEnded();

    void onPermissionResult(boolean granted);

    void releaseAudioRecorder();

    void releaseSimpleRecognizer();

    void reportIssue();

    void requestClose();

    void requestFavoritesAdd(WordsCollectionKind wordsCollectionKind, int wordsUserPackId);

    void requestHint();

    void requestHintAudio();

    void requestMistakeDetails();

    void requestPause();

    void requestPermissions();

    void requestResume();

    void requestSkip();

    void requestToRepeatTask();

    void requestWordsCollectionSelector();

    void trackCloseEvent();

    void trackPauseEvent();

    void tryAgainFromReward();
}
