package com.lolaspeak.lolaspeak.modules.pronunciationdetails.activity;

import androidx.media3.common.MimeTypes;
import com.lolaspeak.lolaspeak.modules.pronunciationdetails.model.PronunciationDetailsItem;
import com.lolaspeak.lolaspeak.modules.pronunciationdetails.model.TranscriptionElementItem;
import java.util.List;
import kotlin.Metadata;

/* compiled from: PronunciationDetailsActivityInput.kt */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\u0010\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0006H&J\b\u0010\u0007\u001a\u00020\u0003H&J\u0010\u0010\b\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\u0006H&J\u0010\u0010\n\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00020\fH&J\b\u0010\r\u001a\u00020\u0003H&J\u0010\u0010\u000e\u001a\u00020\u00032\u0006\u0010\u000f\u001a\u00020\fH&J\u0016\u0010\u0010\u001a\u00020\u00032\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00130\u0012H&J\u0018\u0010\u0014\u001a\u00020\u00032\u0006\u0010\u0015\u001a\u00020\u00062\u0006\u0010\u0016\u001a\u00020\u0006H&J\u0016\u0010\u0017\u001a\u00020\u00032\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u001a0\u0019H&J\b\u0010\u001b\u001a\u00020\u0003H&J\b\u0010\u001c\u001a\u00020\u0003H&J\u0010\u0010\u001d\u001a\u00020\u00032\u0006\u0010\u001e\u001a\u00020\fH&J\b\u0010\u001f\u001a\u00020\u0003H&J\u0018\u0010 \u001a\u00020\u00032\u0006\u0010!\u001a\u00020\f2\u0006\u0010\"\u001a\u00020\fH&J\b\u0010#\u001a\u00020\u0003H&J\u0010\u0010$\u001a\u00020\u00032\u0006\u0010%\u001a\u00020\u0006H&J\u0010\u0010&\u001a\u00020\u00032\u0006\u0010'\u001a\u00020(H&J\b\u0010)\u001a\u00020\u0003H&J\u0010\u0010*\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00020\fH&¨\u0006+À\u0006\u0003"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/pronunciationdetails/activity/PronunciationDetailsActivityInput;", "", "close", "", "displayScrollProgress", "progress", "", "displayNextWord", "displayWordByIndex", "index", "textToSpeech", "word", "", "stopTextToSpeech", "displayPhraseText", "phraseText", "displayWords", "words", "", "Lcom/lolaspeak/lolaspeak/modules/pronunciationdetails/model/PronunciationDetailsItem;", "displayPhraseTextSelectedWord", "startIndex", "endIndex", "displaySymbols", "symbols", "", "Lcom/lolaspeak/lolaspeak/modules/pronunciationdetails/model/TranscriptionElementItem;", "displaySymbolSoundButtonPlay", "displaySymbolSoundButtonStop", "displaySymbolAudioPlay", "audio", "displaySymbolAudioStop", "displaySymbolWatchButton", "imageCover", "videoCover", "hideSymbolWatchButton", "displaySymbolWatchVideo", "watchVideoId", "displayLoaderState", "visible", "", "displayWordsCollectionSelector", "displayWordAddedNotification", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public interface PronunciationDetailsActivityInput {
    void close();

    void displayLoaderState(boolean visible);

    void displayNextWord();

    void displayPhraseText(String phraseText);

    void displayPhraseTextSelectedWord(int startIndex, int endIndex);

    void displayScrollProgress(int progress);

    void displaySymbolAudioPlay(String audio);

    void displaySymbolAudioStop();

    void displaySymbolSoundButtonPlay();

    void displaySymbolSoundButtonStop();

    void displaySymbolWatchButton(String imageCover, String videoCover);

    void displaySymbolWatchVideo(int watchVideoId);

    void displaySymbols(List<TranscriptionElementItem> symbols);

    void displayWordAddedNotification(String word);

    void displayWordByIndex(int index);

    void displayWords(List<PronunciationDetailsItem> words);

    void displayWordsCollectionSelector();

    void hideSymbolWatchButton();

    void stopTextToSpeech();

    void textToSpeech(String word);
}
