package com.lolaspeak.lolaspeak.modules.pronunciationdetails.presenter;

import androidx.media3.common.MimeTypes;
import com.lolaspeak.lolaspeak.modules.pronunciationdetails.activity.PronunciationDetailsActivityInput;
import com.lolaspeak.lolaspeak.modules.pronunciationdetails.model.PronunciationDetailsItem;
import com.lolaspeak.lolaspeak.modules.pronunciationdetails.model.TranscriptionElementItem;
import java.lang.ref.WeakReference;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: PronunciationDetailsPresenter.kt */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\b\u0010\u0007\u001a\u00020\bH\u0016J\u0010\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\u000bH\u0016J\b\u0010\f\u001a\u00020\bH\u0016J\u0010\u0010\r\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\u000bH\u0016J\u0010\u0010\u000f\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\u0011H\u0016J\b\u0010\u0012\u001a\u00020\bH\u0016J\u0010\u0010\u0013\u001a\u00020\b2\u0006\u0010\u0014\u001a\u00020\u0011H\u0016J\u0016\u0010\u0015\u001a\u00020\b2\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00180\u0017H\u0016J\u0018\u0010\u0019\u001a\u00020\b2\u0006\u0010\u001a\u001a\u00020\u000b2\u0006\u0010\u001b\u001a\u00020\u000bH\u0016J\u0016\u0010\u001c\u001a\u00020\b2\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001f0\u001eH\u0016J\b\u0010 \u001a\u00020\bH\u0016J\b\u0010!\u001a\u00020\bH\u0016J\u0010\u0010\"\u001a\u00020\b2\u0006\u0010#\u001a\u00020\u0011H\u0016J\b\u0010$\u001a\u00020\bH\u0016J\u0018\u0010%\u001a\u00020\b2\u0006\u0010&\u001a\u00020\u00112\u0006\u0010'\u001a\u00020\u0011H\u0016J\b\u0010(\u001a\u00020\bH\u0016J\u0010\u0010)\u001a\u00020\b2\u0006\u0010*\u001a\u00020\u000bH\u0016J\u0010\u0010+\u001a\u00020\b2\u0006\u0010,\u001a\u00020-H\u0016J\b\u0010.\u001a\u00020\bH\u0016J\u0010\u0010/\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\u0011H\u0016R\u0014\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u00060"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/pronunciationdetails/presenter/PronunciationDetailsPresenter;", "Lcom/lolaspeak/lolaspeak/modules/pronunciationdetails/presenter/PronunciationDetailsPresenterInput;", "activity", "Ljava/lang/ref/WeakReference;", "Lcom/lolaspeak/lolaspeak/modules/pronunciationdetails/activity/PronunciationDetailsActivityInput;", "<init>", "(Ljava/lang/ref/WeakReference;)V", "close", "", "presentScrollProgress", "progress", "", "presentNextWord", "presentWordByIndex", "index", "presentTextToSpeech", "word", "", "presentTextToSpeechStop", "presentPhraseText", "phraseText", "presentWords", "words", "", "Lcom/lolaspeak/lolaspeak/modules/pronunciationdetails/model/PronunciationDetailsItem;", "presentPhraseTextSelectedWord", "startIndex", "endIndex", "presentSymbols", "symbols", "", "Lcom/lolaspeak/lolaspeak/modules/pronunciationdetails/model/TranscriptionElementItem;", "presentSymbolSoundButtonPlay", "presentSymbolSoundButtonStop", "presentSymbolAudioPlay", "audio", "presentSymbolAudioStop", "presentSymbolWatchButton", "imageCover", "videoCover", "hideSymbolWatchButton", "presentSymbolWatchVideo", "watchVideoId", "presentLoaderState", "visible", "", "presentWordsCollectionSelector", "presentWordAddedNotification", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class PronunciationDetailsPresenter implements PronunciationDetailsPresenterInput {
    private final WeakReference<PronunciationDetailsActivityInput> activity;

    public PronunciationDetailsPresenter(WeakReference<PronunciationDetailsActivityInput> activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.activity = activity;
    }

    @Override // com.lolaspeak.lolaspeak.modules.pronunciationdetails.presenter.PronunciationDetailsPresenterInput
    public void close() {
        PronunciationDetailsActivityInput pronunciationDetailsActivityInput = this.activity.get();
        if (pronunciationDetailsActivityInput != null) {
            pronunciationDetailsActivityInput.close();
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.pronunciationdetails.presenter.PronunciationDetailsPresenterInput
    public void presentScrollProgress(int progress) {
        PronunciationDetailsActivityInput pronunciationDetailsActivityInput = this.activity.get();
        if (pronunciationDetailsActivityInput != null) {
            pronunciationDetailsActivityInput.displayScrollProgress(progress);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.pronunciationdetails.presenter.PronunciationDetailsPresenterInput
    public void presentNextWord() {
        PronunciationDetailsActivityInput pronunciationDetailsActivityInput = this.activity.get();
        if (pronunciationDetailsActivityInput != null) {
            pronunciationDetailsActivityInput.displayNextWord();
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.pronunciationdetails.presenter.PronunciationDetailsPresenterInput
    public void presentWordByIndex(int index) {
        PronunciationDetailsActivityInput pronunciationDetailsActivityInput = this.activity.get();
        if (pronunciationDetailsActivityInput != null) {
            pronunciationDetailsActivityInput.displayWordByIndex(index);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.pronunciationdetails.presenter.PronunciationDetailsPresenterInput
    public void presentTextToSpeech(String word) {
        Intrinsics.checkNotNullParameter(word, "word");
        PronunciationDetailsActivityInput pronunciationDetailsActivityInput = this.activity.get();
        if (pronunciationDetailsActivityInput != null) {
            pronunciationDetailsActivityInput.textToSpeech(word);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.pronunciationdetails.presenter.PronunciationDetailsPresenterInput
    public void presentTextToSpeechStop() {
        PronunciationDetailsActivityInput pronunciationDetailsActivityInput = this.activity.get();
        if (pronunciationDetailsActivityInput != null) {
            pronunciationDetailsActivityInput.stopTextToSpeech();
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.pronunciationdetails.presenter.PronunciationDetailsPresenterInput
    public void presentPhraseText(String phraseText) {
        Intrinsics.checkNotNullParameter(phraseText, "phraseText");
        PronunciationDetailsActivityInput pronunciationDetailsActivityInput = this.activity.get();
        if (pronunciationDetailsActivityInput != null) {
            pronunciationDetailsActivityInput.displayPhraseText(phraseText);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.pronunciationdetails.presenter.PronunciationDetailsPresenterInput
    public void presentWords(List<PronunciationDetailsItem> words) {
        Intrinsics.checkNotNullParameter(words, "words");
        PronunciationDetailsActivityInput pronunciationDetailsActivityInput = this.activity.get();
        if (pronunciationDetailsActivityInput != null) {
            pronunciationDetailsActivityInput.displayWords(words);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.pronunciationdetails.presenter.PronunciationDetailsPresenterInput
    public void presentPhraseTextSelectedWord(int startIndex, int endIndex) {
        PronunciationDetailsActivityInput pronunciationDetailsActivityInput = this.activity.get();
        if (pronunciationDetailsActivityInput != null) {
            pronunciationDetailsActivityInput.displayPhraseTextSelectedWord(startIndex, endIndex);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.pronunciationdetails.presenter.PronunciationDetailsPresenterInput
    public void presentSymbols(List<TranscriptionElementItem> symbols) {
        Intrinsics.checkNotNullParameter(symbols, "symbols");
        PronunciationDetailsActivityInput pronunciationDetailsActivityInput = this.activity.get();
        if (pronunciationDetailsActivityInput != null) {
            pronunciationDetailsActivityInput.displaySymbols(symbols);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.pronunciationdetails.presenter.PronunciationDetailsPresenterInput
    public void presentSymbolSoundButtonPlay() {
        PronunciationDetailsActivityInput pronunciationDetailsActivityInput = this.activity.get();
        if (pronunciationDetailsActivityInput != null) {
            pronunciationDetailsActivityInput.displaySymbolSoundButtonPlay();
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.pronunciationdetails.presenter.PronunciationDetailsPresenterInput
    public void presentSymbolSoundButtonStop() {
        PronunciationDetailsActivityInput pronunciationDetailsActivityInput = this.activity.get();
        if (pronunciationDetailsActivityInput != null) {
            pronunciationDetailsActivityInput.displaySymbolSoundButtonStop();
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.pronunciationdetails.presenter.PronunciationDetailsPresenterInput
    public void presentSymbolAudioPlay(String audio) {
        Intrinsics.checkNotNullParameter(audio, "audio");
        PronunciationDetailsActivityInput pronunciationDetailsActivityInput = this.activity.get();
        if (pronunciationDetailsActivityInput != null) {
            pronunciationDetailsActivityInput.displaySymbolAudioPlay(audio);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.pronunciationdetails.presenter.PronunciationDetailsPresenterInput
    public void presentSymbolAudioStop() {
        PronunciationDetailsActivityInput pronunciationDetailsActivityInput = this.activity.get();
        if (pronunciationDetailsActivityInput != null) {
            pronunciationDetailsActivityInput.displaySymbolAudioStop();
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.pronunciationdetails.presenter.PronunciationDetailsPresenterInput
    public void presentSymbolWatchButton(String imageCover, String videoCover) {
        Intrinsics.checkNotNullParameter(imageCover, "imageCover");
        Intrinsics.checkNotNullParameter(videoCover, "videoCover");
        PronunciationDetailsActivityInput pronunciationDetailsActivityInput = this.activity.get();
        if (pronunciationDetailsActivityInput != null) {
            pronunciationDetailsActivityInput.displaySymbolWatchButton(imageCover, videoCover);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.pronunciationdetails.presenter.PronunciationDetailsPresenterInput
    public void hideSymbolWatchButton() {
        PronunciationDetailsActivityInput pronunciationDetailsActivityInput = this.activity.get();
        if (pronunciationDetailsActivityInput != null) {
            pronunciationDetailsActivityInput.hideSymbolWatchButton();
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.pronunciationdetails.presenter.PronunciationDetailsPresenterInput
    public void presentSymbolWatchVideo(int watchVideoId) {
        PronunciationDetailsActivityInput pronunciationDetailsActivityInput = this.activity.get();
        if (pronunciationDetailsActivityInput != null) {
            pronunciationDetailsActivityInput.displaySymbolWatchVideo(watchVideoId);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.pronunciationdetails.presenter.PronunciationDetailsPresenterInput
    public void presentLoaderState(boolean visible) {
        PronunciationDetailsActivityInput pronunciationDetailsActivityInput = this.activity.get();
        if (pronunciationDetailsActivityInput != null) {
            pronunciationDetailsActivityInput.displayLoaderState(visible);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.pronunciationdetails.presenter.PronunciationDetailsPresenterInput
    public void presentWordsCollectionSelector() {
        PronunciationDetailsActivityInput pronunciationDetailsActivityInput = this.activity.get();
        if (pronunciationDetailsActivityInput != null) {
            pronunciationDetailsActivityInput.displayWordsCollectionSelector();
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.pronunciationdetails.presenter.PronunciationDetailsPresenterInput
    public void presentWordAddedNotification(String word) {
        Intrinsics.checkNotNullParameter(word, "word");
        PronunciationDetailsActivityInput pronunciationDetailsActivityInput = this.activity.get();
        if (pronunciationDetailsActivityInput != null) {
            pronunciationDetailsActivityInput.displayWordAddedNotification(word);
        }
    }
}
