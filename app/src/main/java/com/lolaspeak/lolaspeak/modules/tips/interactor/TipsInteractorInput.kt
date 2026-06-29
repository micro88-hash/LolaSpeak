package com.lolaspeak.lolaspeak.modules.tips.interactor;

import com.lolaspeak.lolaspeak.modules.words.model.WordsCollectionKind;
import kotlin.Metadata;

/* compiled from: TipsInteractorInput.kt */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\b\u0010\u0004\u001a\u00020\u0003H&J\b\u0010\u0005\u001a\u00020\u0003H&J\b\u0010\u0006\u001a\u00020\u0003H&J\b\u0010\u0007\u001a\u00020\u0003H&J\b\u0010\b\u001a\u00020\u0003H&J\b\u0010\t\u001a\u00020\u0003H&J\b\u0010\n\u001a\u00020\u0003H&J\b\u0010\u000b\u001a\u00020\u0003H&J\u0018\u0010\f\u001a\u00020\u00032\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u000eH&J\b\u0010\u0010\u001a\u00020\u0003H&J\u0010\u0010\u0011\u001a\u00020\u00032\u0006\u0010\u0012\u001a\u00020\u0013H&J\u0010\u0010\u0014\u001a\u00020\u00032\u0006\u0010\u0012\u001a\u00020\u0013H&J\b\u0010\u0015\u001a\u00020\u0003H&J\b\u0010\u0016\u001a\u00020\u0003H&J\u0010\u0010\u0017\u001a\u00020\u00032\u0006\u0010\u0018\u001a\u00020\u0019H&J\b\u0010\u001a\u001a\u00020\u0003H&J\b\u0010\u001b\u001a\u00020\u0003H&J\b\u0010\u001c\u001a\u00020\u0003H&J\b\u0010\u001d\u001a\u00020\u0003H&J\b\u0010\u001e\u001a\u00020\u0003H&J\b\u0010\u001f\u001a\u00020\u0003H&J\u0018\u0010 \u001a\u00020\u00032\u0006\u0010!\u001a\u00020\"2\u0006\u0010#\u001a\u00020\u000eH&J\b\u0010$\u001a\u00020\u0003H&J\b\u0010%\u001a\u00020\u0003H&¨\u0006&À\u0006\u0003"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/tips/interactor/TipsInteractorInput;", "", "initialize", "", "requestPlay", "requestPause", "requestRecognition", "requestNextVideo", "requestRewindForward", "requestUpdateSpeed", "requestPrevVideo", "requestRewindBackward", "setProgress", "progress", "", "duration", "requestSettingsMenu", "requestChangeSubtitlesState", "value", "", "requestChangeTranslationsState", "closeButtonClicked", "closeModule", "onWordClicked", "word", "", "reportIssue", "onPermissionsGranted", "playAgain", "requestNextRecommendedVideo", "requestStartNextVideoTimer", "requestStopNextVideoTimer", "requestAddToFavorites", "wordsCollectionKind", "Lcom/lolaspeak/lolaspeak/modules/words/model/WordsCollectionKind;", "wordsUserPackId", "favoritesClosed", "requestWordsCollectionSelector", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public interface TipsInteractorInput {
    void closeButtonClicked();

    void closeModule();

    void favoritesClosed();

    void initialize();

    void onPermissionsGranted();

    void onWordClicked(String word);

    void playAgain();

    void reportIssue();

    void requestAddToFavorites(WordsCollectionKind wordsCollectionKind, int wordsUserPackId);

    void requestChangeSubtitlesState(boolean value);

    void requestChangeTranslationsState(boolean value);

    void requestNextRecommendedVideo();

    void requestNextVideo();

    void requestPause();

    void requestPlay();

    void requestPrevVideo();

    void requestRecognition();

    void requestRewindBackward();

    void requestRewindForward();

    void requestSettingsMenu();

    void requestStartNextVideoTimer();

    void requestStopNextVideoTimer();

    void requestUpdateSpeed();

    void requestWordsCollectionSelector();

    void setProgress(int progress, int duration);
}
