package com.lolaspeak.lolaspeak.modules.pronunciationdetails.interactor;

import com.lolaspeak.lolaspeak.modules.words.model.WordsCollectionKind;
import kotlin.Metadata;

/* compiled from: PronunciationDetailsInteractorInput.kt */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\u0010\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0006H&J\u0010\u0010\u0007\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0006H&J\b\u0010\b\u001a\u00020\u0003H&J\b\u0010\t\u001a\u00020\u0003H&J\b\u0010\n\u001a\u00020\u0003H&J\u0010\u0010\u000b\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\u0006H&J\b\u0010\r\u001a\u00020\u0003H&J\b\u0010\u000e\u001a\u00020\u0003H&J\b\u0010\u000f\u001a\u00020\u0003H&J\b\u0010\u0010\u001a\u00020\u0003H&J\u0018\u0010\u0011\u001a\u00020\u00032\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0006H&J\b\u0010\u0015\u001a\u00020\u0003H&¨\u0006\u0016À\u0006\u0003"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/pronunciationdetails/interactor/PronunciationDetailsInteractorInput;", "", "initialize", "", "setCurrentWordIndex", "index", "", "setCurrentWordByTextClick", "requestNextWord", "playCurrentWordSound", "stopCurrentWordSound", "setCurrentSymbolIndex", "position", "close", "playSymbolAudio", "stopSymbolAudio", "openSymbolWatchVideo", "addToFavorites", "wordsCollectionKind", "Lcom/lolaspeak/lolaspeak/modules/words/model/WordsCollectionKind;", "wordsUserPackId", "requestWordsCollectionSelector", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public interface PronunciationDetailsInteractorInput {
    void addToFavorites(WordsCollectionKind wordsCollectionKind, int wordsUserPackId);

    void close();

    void initialize();

    void openSymbolWatchVideo();

    void playCurrentWordSound();

    void playSymbolAudio();

    void requestNextWord();

    void requestWordsCollectionSelector();

    void setCurrentSymbolIndex(int position);

    void setCurrentWordByTextClick(int index);

    void setCurrentWordIndex(int index);

    void stopCurrentWordSound();

    void stopSymbolAudio();
}
