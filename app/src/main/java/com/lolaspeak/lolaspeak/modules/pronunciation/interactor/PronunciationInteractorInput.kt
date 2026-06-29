package com.lolaspeak.lolaspeak.modules.pronunciation.interactor;

import com.lolaspeak.lolaspeak.modules.words.model.WordsCollectionKind;
import kotlin.Metadata;

/* compiled from: PronunciationInteractorInput.kt */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\b\u0010\u0004\u001a\u00020\u0003H&J\b\u0010\u0005\u001a\u00020\u0003H&J\b\u0010\u0006\u001a\u00020\u0003H&J\b\u0010\u0007\u001a\u00020\u0003H&J\u0010\u0010\b\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\nH&J\b\u0010\u000b\u001a\u00020\u0003H&J\b\u0010\f\u001a\u00020\u0003H&J\b\u0010\r\u001a\u00020\u0003H&J\b\u0010\u000e\u001a\u00020\u0003H&J\b\u0010\u000f\u001a\u00020\u0003H&J\b\u0010\u0010\u001a\u00020\u0003H&J\b\u0010\u0011\u001a\u00020\u0003H&J\b\u0010\u0012\u001a\u00020\u0003H&J\u0010\u0010\u0013\u001a\u00020\u00032\u0006\u0010\u0014\u001a\u00020\u0015H&J\b\u0010\u0016\u001a\u00020\u0003H&J\u0010\u0010\u0017\u001a\u00020\u00032\u0006\u0010\u0018\u001a\u00020\u0019H&J\b\u0010\u001a\u001a\u00020\u0003H&J\b\u0010\u001b\u001a\u00020\u0003H&J\b\u0010\u001c\u001a\u00020\u0003H&J\u0018\u0010\u001d\u001a\u00020\u00032\u0006\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020\nH&J\b\u0010!\u001a\u00020\u0003H&¨\u0006\"À\u0006\u0003"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/pronunciation/interactor/PronunciationInteractorInput;", "", "close", "", "initialize", "toggleRecording", "startRecording", "stopCurrentRecording", "setCurrentPhraseIndex", "index", "", "playRecordedAudio", "stopRecordedAudio", "onNativeSpeakerNormal", "onNativeSpeakerSlow", "onTranslationViewed", "requestNextPhrase", "requestPrevPhrase", "requestClose", "onWordClicked", "word", "", "reportIssue", "requestDifficulty", "isBeginnerModel", "", "requestDifficultyWizardClose", "requestNormalDifficultyWizard", "requestPronunciationDetails", "requestFavoritesAdd", "wordsCollectionKind", "Lcom/lolaspeak/lolaspeak/modules/words/model/WordsCollectionKind;", "wordsUserPackId", "requestWordsCollectionSelector", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public interface PronunciationInteractorInput {
    void close();

    void initialize();

    void onNativeSpeakerNormal();

    void onNativeSpeakerSlow();

    void onTranslationViewed();

    void onWordClicked(String word);

    void playRecordedAudio();

    void reportIssue();

    void requestClose();

    void requestDifficulty(boolean isBeginnerModel);

    void requestDifficultyWizardClose();

    void requestFavoritesAdd(WordsCollectionKind wordsCollectionKind, int wordsUserPackId);

    void requestNextPhrase();

    void requestNormalDifficultyWizard();

    void requestPrevPhrase();

    void requestPronunciationDetails();

    void requestWordsCollectionSelector();

    void setCurrentPhraseIndex(int index);

    void startRecording();

    void stopCurrentRecording();

    void stopRecordedAudio();

    void toggleRecording();
}
