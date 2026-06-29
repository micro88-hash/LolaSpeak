package com.lolaspeak.lolaspeak.modules.pronunciation.presenter;

import com.google.android.gms.measurement.api.AppMeasurementSdk;
import com.lolaspeak.lolaspeak.modules.favoritesadd.model.FavoritesWordsAddedSource;
import com.lolaspeak.lolaspeak.modules.pronunciation.model.PronunciationPhraseItem;
import com.lolaspeak.lolaspeak.modules.pronunciation.model.PronunciationState;
import com.lolaspeak.lolaspeak.modules.words.model.WordsCollectionKind;
import com.lolaspeak.lolaspeak.networking.model.practice.WordIndex;
import com.lolaspeak.lolaspeak.networking.model.pronunciation.TranscriptionElement;
import com.lolaspeak.lolaspeak.services.pronunciation.model.ProcessedPronunciationResult;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;

/* compiled from: PronunciationPresenterInput.kt */
@Metadata(d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0019\n\u0002\u0010\u000e\n\u0002\b\u000e\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\f\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\u0010\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0006H&J\u0010\u0010\u0007\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\tH&J\u001e\u0010\n\u001a\u00020\u00032\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\f2\u0006\u0010\u000e\u001a\u00020\u000fH&J\b\u0010\u0010\u001a\u00020\u0003H&J\u0018\u0010\u0011\u001a\u00020\u00032\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0013H&J\u0010\u0010\u0015\u001a\u00020\u00032\u0006\u0010\u0016\u001a\u00020\u000fH&J\u0010\u0010\u0017\u001a\u00020\u00032\u0006\u0010\u0016\u001a\u00020\u0013H&J\b\u0010\u0018\u001a\u00020\u0003H&J\b\u0010\u0019\u001a\u00020\u0003H&J\b\u0010\u001a\u001a\u00020\u0003H&J\b\u0010\u001b\u001a\u00020\u0003H&J\b\u0010\u001c\u001a\u00020\u0003H&J\u0010\u0010\u001d\u001a\u00020\u00032\u0006\u0010\u001e\u001a\u00020\u000fH&J\u0018\u0010\u001f\u001a\u00020\u00032\u0006\u0010 \u001a\u00020\u00132\u0006\u0010!\u001a\u00020\u0013H&J\u0010\u0010\"\u001a\u00020\u00032\u0006\u0010#\u001a\u00020\u0013H&J\b\u0010$\u001a\u00020\u0003H&J\b\u0010%\u001a\u00020\u0003H&J\u0010\u0010&\u001a\u00020\u00032\u0006\u0010'\u001a\u00020\u000fH&J\u0010\u0010(\u001a\u00020\u00032\u0006\u0010)\u001a\u00020\u000fH&J\b\u0010*\u001a\u00020\u0003H&J\u0010\u0010+\u001a\u00020\u00032\u0006\u0010,\u001a\u00020-H&J\u0010\u0010.\u001a\u00020\u00032\u0006\u0010/\u001a\u00020\u0013H&J\u0010\u00100\u001a\u00020\u00032\u0006\u00101\u001a\u00020\u0013H&J\u0010\u00102\u001a\u00020\u00032\u0006\u00103\u001a\u00020\u000fH&J\u0010\u00104\u001a\u00020\u00032\u0006\u00105\u001a\u00020\u000fH&J\u0018\u00106\u001a\u00020\u00032\u0006\u00105\u001a\u00020\u000f2\u0006\u00107\u001a\u00020\u000fH&JN\u00108\u001a\u00020\u00032\u0006\u00109\u001a\u00020-2\u0006\u00101\u001a\u00020\u00132\u0006\u0010:\u001a\u00020-2\f\u0010;\u001a\b\u0012\u0004\u0012\u00020<0\f2\u0006\u0010=\u001a\u00020\u00132\u0016\u0010>\u001a\u0012\u0012\u0004\u0012\u00020@0?j\b\u0012\u0004\u0012\u00020@`AH&J\b\u0010B\u001a\u00020\u0003H&J\u001e\u0010C\u001a\u00020\u00032\u0006\u0010D\u001a\u00020-2\f\u0010E\u001a\b\u0012\u0004\u0012\u00020F0\fH&JH\u0010G\u001a\u00020\u00032\u0006\u00101\u001a\u00020\u00132\u0006\u00109\u001a\u00020-2\u0006\u0010H\u001a\u00020-2\u0006\u0010I\u001a\u00020J2\u0006\u0010K\u001a\u00020\u00132\u0006\u0010L\u001a\u00020\u00132\u0006\u0010M\u001a\u00020N2\u0006\u0010O\u001a\u00020\u0013H&J\b\u0010P\u001a\u00020\u0003H&J\u0010\u0010Q\u001a\u00020\u00032\u0006\u0010R\u001a\u00020-H&J\u0010\u0010S\u001a\u00020\u00032\u0006\u0010T\u001a\u00020\u0013H&J\b\u0010U\u001a\u00020\u0003H&J\b\u0010V\u001a\u00020\u0003H&J\u0010\u0010W\u001a\u00020\u00032\u0006\u0010\u000e\u001a\u00020\u000fH&J\b\u0010X\u001a\u00020\u0003H&J\b\u0010Y\u001a\u00020\u0003H&¨\u0006ZÀ\u0006\u0003"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/pronunciation/presenter/PronunciationPresenterInput;", "", "close", "", "presentState", "state", "Lcom/lolaspeak/lolaspeak/modules/pronunciation/model/PronunciationState;", "presentRecognitionResult", "recognitionResult", "Lcom/lolaspeak/lolaspeak/services/pronunciation/model/ProcessedPronunciationResult;", "presentPhrases", "phrases", "", "Lcom/lolaspeak/lolaspeak/modules/pronunciation/model/PronunciationPhraseItem;", "translationsEnabled", "", "stopNativeSpeakerPlayer", "presentScoreResult", "score", "", "previousScore", "presentUserIsSpeaking", "value", "presentUserSpeechAmplitude", "presentReplayButtonPlay", "presentReplayButtonStop", "hideReplayButton", "showLoader", "hideLoader", "setPronunciationCardSoundsEnabled", "enabled", "setActivityResult", "pronunciationScore", "completedCount", "presentScrollProgress", "progress", "presentNextPhrase", "presentPrevPhrase", "presentNextButtonText", "isLast", "presentBottomButtons", "isFirst", "releaseResources", "presentTextToSpeech", "word", "", "presentCongratulation", "progressDelta", "presentIssueReportModal", "phraseId", "presentDifficulty", "isBeginnerModel", "presentTooDifficultWizard", "visible", "presentDetailsButton", "active", "presentPronunciationDetails", "phraseText", "phraseTranscription", "pronunciationResults", "", "sensitivity", "transcriptionElements", "Ljava/util/ArrayList;", "Lcom/lolaspeak/lolaspeak/networking/model/pronunciation/TranscriptionElement;", "Lkotlin/collections/ArrayList;", "stopCongratulation", "presentRecognitionPhrase", "phrase", "indices", "Lcom/lolaspeak/lolaspeak/networking/model/practice/WordIndex;", "presentFavoritesAdd", "translation", "wordsAddedSource", "Lcom/lolaspeak/lolaspeak/modules/favoritesadd/model/FavoritesWordsAddedSource;", "packId", "episodeId", "wordsCollectionKind", "Lcom/lolaspeak/lolaspeak/modules/words/model/WordsCollectionKind;", "wordsUserPackId", "stopVideo", "playVideo", "coverVideo", "playLocalVideo", "index", "presentTapAndSpeakTooltip", "presentFirstResultTooltips", "presentSecondPhraseTooltips", "presentReplayButtonTooltip", "presentWordsCollectionSelector", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public interface PronunciationPresenterInput {
    void close();

    void hideLoader();

    void hideReplayButton();

    void playLocalVideo(int index);

    void playVideo(String coverVideo);

    void presentBottomButtons(boolean isFirst);

    void presentCongratulation(int progressDelta);

    void presentDetailsButton(boolean visible, boolean active);

    void presentDifficulty(boolean isBeginnerModel);

    void presentFavoritesAdd(int phraseId, String phraseText, String translation, FavoritesWordsAddedSource wordsAddedSource, int packId, int episodeId, WordsCollectionKind wordsCollectionKind, int wordsUserPackId);

    void presentFirstResultTooltips();

    void presentIssueReportModal(int phraseId);

    void presentNextButtonText(boolean isLast);

    void presentNextPhrase();

    void presentPhrases(List<PronunciationPhraseItem> phrases, boolean translationsEnabled);

    void presentPrevPhrase();

    void presentPronunciationDetails(String phraseText, int phraseId, String phraseTranscription, List<Float> pronunciationResults, int sensitivity, ArrayList<TranscriptionElement> transcriptionElements);

    void presentRecognitionPhrase(String phrase, List<WordIndex> indices);

    void presentRecognitionResult(ProcessedPronunciationResult recognitionResult);

    void presentReplayButtonPlay();

    void presentReplayButtonStop();

    void presentReplayButtonTooltip();

    void presentScoreResult(int score, int previousScore);

    void presentScrollProgress(int progress);

    void presentSecondPhraseTooltips(boolean translationsEnabled);

    void presentState(PronunciationState state);

    void presentTapAndSpeakTooltip();

    void presentTextToSpeech(String word);

    void presentTooDifficultWizard(boolean visible);

    void presentUserIsSpeaking(boolean value);

    void presentUserSpeechAmplitude(int value);

    void presentWordsCollectionSelector();

    void releaseResources();

    void setActivityResult(int pronunciationScore, int completedCount);

    void setPronunciationCardSoundsEnabled(boolean enabled);

    void showLoader();

    void stopCongratulation();

    void stopNativeSpeakerPlayer();

    void stopVideo();
}
