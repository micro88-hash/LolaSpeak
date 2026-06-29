package com.lolaspeak.lolaspeak.modules.pronunciation.activity;

import com.google.android.gms.measurement.api.AppMeasurementSdk;
import com.lolaspeak.lolaspeak.modules.favoritesadd.model.FavoritesWordsAddedSource;
import com.lolaspeak.lolaspeak.modules.pronunciation.model.PronunciationPhraseItem;
import com.lolaspeak.lolaspeak.modules.words.model.WordsCollectionKind;
import com.lolaspeak.lolaspeak.networking.model.practice.WordIndex;
import com.lolaspeak.lolaspeak.networking.model.pronunciation.TranscriptionElement;
import com.lolaspeak.lolaspeak.services.pronunciation.model.ProcessedPronunciationResult;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;

/* compiled from: PronunciationActivityInput.kt */
@Metadata(d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0018\n\u0002\u0010\u000e\n\u0002\b\u000e\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\f\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\u001e\u0010\u0004\u001a\u00020\u00032\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\b\u001a\u00020\tH&J\b\u0010\n\u001a\u00020\u0003H&J\b\u0010\u000b\u001a\u00020\u0003H&J\u0010\u0010\f\u001a\u00020\u00032\u0006\u0010\r\u001a\u00020\u000eH&J\b\u0010\u000f\u001a\u00020\u0003H&J\b\u0010\u0010\u001a\u00020\u0003H&J\b\u0010\u0011\u001a\u00020\u0003H&J\b\u0010\u0012\u001a\u00020\u0003H&J\u0018\u0010\u0013\u001a\u00020\u00032\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0015H&J\u0010\u0010\u0017\u001a\u00020\u00032\u0006\u0010\u0018\u001a\u00020\tH&J\u0010\u0010\u0019\u001a\u00020\u00032\u0006\u0010\u0018\u001a\u00020\u0015H&J\b\u0010\u001a\u001a\u00020\u0003H&J\b\u0010\u001b\u001a\u00020\u0003H&J\b\u0010\u001c\u001a\u00020\u0003H&J\b\u0010\u001d\u001a\u00020\u0003H&J\b\u0010\u001e\u001a\u00020\u0003H&J\b\u0010\u001f\u001a\u00020\u0003H&J\u0010\u0010 \u001a\u00020\u00032\u0006\u0010\u0018\u001a\u00020\tH&J\u0018\u0010!\u001a\u00020\u00032\u0006\u0010\"\u001a\u00020\u00152\u0006\u0010#\u001a\u00020\u0015H&J\u0010\u0010$\u001a\u00020\u00032\u0006\u0010%\u001a\u00020\u0015H&J\b\u0010&\u001a\u00020\u0003H&J\b\u0010'\u001a\u00020\u0003H&J\u0010\u0010(\u001a\u00020\u00032\u0006\u0010)\u001a\u00020\tH&J\u0010\u0010*\u001a\u00020\u00032\u0006\u0010+\u001a\u00020\tH&J\u0010\u0010,\u001a\u00020\u00032\u0006\u0010-\u001a\u00020.H&J\u0010\u0010/\u001a\u00020\u00032\u0006\u00100\u001a\u00020\u0015H&J\u0010\u00101\u001a\u00020\u00032\u0006\u00102\u001a\u00020\u0015H&J\u0010\u00103\u001a\u00020\u00032\u0006\u00104\u001a\u00020\tH&J\u0010\u00105\u001a\u00020\u00032\u0006\u00106\u001a\u00020\tH&J\u0018\u00107\u001a\u00020\u00032\u0006\u00106\u001a\u00020\t2\u0006\u00108\u001a\u00020\tH&JN\u00109\u001a\u00020\u00032\u0006\u0010:\u001a\u00020.2\u0006\u00102\u001a\u00020\u00152\u0006\u0010;\u001a\u00020.2\f\u0010<\u001a\b\u0012\u0004\u0012\u00020=0\u00062\u0006\u0010>\u001a\u00020\u00152\u0016\u0010?\u001a\u0012\u0012\u0004\u0012\u00020A0@j\b\u0012\u0004\u0012\u00020A`BH&J\b\u0010C\u001a\u00020\u0003H&J\u001e\u0010D\u001a\u00020\u00032\u0006\u0010E\u001a\u00020.2\f\u0010F\u001a\b\u0012\u0004\u0012\u00020G0\u0006H&JH\u0010H\u001a\u00020\u00032\u0006\u00102\u001a\u00020\u00152\u0006\u0010:\u001a\u00020.2\u0006\u0010I\u001a\u00020.2\u0006\u0010J\u001a\u00020K2\u0006\u0010L\u001a\u00020\u00152\u0006\u0010M\u001a\u00020\u00152\u0006\u0010N\u001a\u00020O2\u0006\u0010P\u001a\u00020\u0015H&J\b\u0010Q\u001a\u00020\u0003H&J\b\u0010R\u001a\u00020\u0003H&J\u0010\u0010S\u001a\u00020\u00032\u0006\u0010T\u001a\u00020.H&J\u0010\u0010U\u001a\u00020\u00032\u0006\u0010V\u001a\u00020\u0015H&J\b\u0010W\u001a\u00020\u0003H&J\b\u0010X\u001a\u00020\u0003H&J\u0010\u0010Y\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\tH&J\b\u0010Z\u001a\u00020\u0003H&¨\u0006[À\u0006\u0003"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/pronunciation/activity/PronunciationActivityInput;", "", "close", "", "displayPhases", "phrases", "", "Lcom/lolaspeak/lolaspeak/modules/pronunciation/model/PronunciationPhraseItem;", "translationsEnabled", "", "releaseResources", "stopNativeSpeakerPlayer", "displayRecognitionResult", "recognitionResult", "Lcom/lolaspeak/lolaspeak/services/pronunciation/model/ProcessedPronunciationResult;", "displayInitialState", "displayStoppedState", "displayRecordingState", "displayRecognitionState", "displayScoreResult", "score", "", "previousScore", "displayUserIsSpeaking", "value", "displayUserSpeechAmplitude", "displayReplayButtonPlay", "hideReplayButtonPlay", "displayReplayButtonStop", "hideReplayButtonStop", "showLoader", "hideLoader", "setPronunciationCardSoundsEnabled", "setActivityResult", "pronunciationScore", "completedCount", "displayScrollProgress", "progress", "displayNextPhrase", "displayPrevPhrase", "displayNextButtonText", "isLast", "displayBottomButtons", "isFirst", "textToSpeech", "word", "", "displayCongratulation", "progressDelta", "displayIssueReportModal", "phraseId", "displayDifficulty", "isBeginnerModel", "displayTooDifficultWizard", "visible", "displayDetailsButton", "active", "displayPronunciationDetails", "phraseText", "phraseTranscription", "pronunciationResults", "", "sensitivity", "transcriptionElements", "Ljava/util/ArrayList;", "Lcom/lolaspeak/lolaspeak/networking/model/pronunciation/TranscriptionElement;", "Lkotlin/collections/ArrayList;", "stopCongratulation", "displayRecognitionPhrase", "phrase", "indices", "Lcom/lolaspeak/lolaspeak/networking/model/practice/WordIndex;", "displayFavoritesAdd", "translation", "wordsAddedSource", "Lcom/lolaspeak/lolaspeak/modules/favoritesadd/model/FavoritesWordsAddedSource;", "packId", "episodeId", "wordsCollectionKind", "Lcom/lolaspeak/lolaspeak/modules/words/model/WordsCollectionKind;", "wordsUserPackId", "displayWordsCollectionSelector", "stopVideo", "playVideo", "coverVideo", "playLocalVideo", "index", "displayTapAndSpeakTooltip", "displayFirstResultTooltips", "displaySecondPhraseTooltips", "displayReplayButtonTooltip", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public interface PronunciationActivityInput {
    void close();

    void displayBottomButtons(boolean isFirst);

    void displayCongratulation(int progressDelta);

    void displayDetailsButton(boolean visible, boolean active);

    void displayDifficulty(boolean isBeginnerModel);

    void displayFavoritesAdd(int phraseId, String phraseText, String translation, FavoritesWordsAddedSource wordsAddedSource, int packId, int episodeId, WordsCollectionKind wordsCollectionKind, int wordsUserPackId);

    void displayFirstResultTooltips();

    void displayInitialState();

    void displayIssueReportModal(int phraseId);

    void displayNextButtonText(boolean isLast);

    void displayNextPhrase();

    void displayPhases(List<PronunciationPhraseItem> phrases, boolean translationsEnabled);

    void displayPrevPhrase();

    void displayPronunciationDetails(String phraseText, int phraseId, String phraseTranscription, List<Float> pronunciationResults, int sensitivity, ArrayList<TranscriptionElement> transcriptionElements);

    void displayRecognitionPhrase(String phrase, List<WordIndex> indices);

    void displayRecognitionResult(ProcessedPronunciationResult recognitionResult);

    void displayRecognitionState();

    void displayRecordingState();

    void displayReplayButtonPlay();

    void displayReplayButtonStop();

    void displayReplayButtonTooltip();

    void displayScoreResult(int score, int previousScore);

    void displayScrollProgress(int progress);

    void displaySecondPhraseTooltips(boolean translationsEnabled);

    void displayStoppedState();

    void displayTapAndSpeakTooltip();

    void displayTooDifficultWizard(boolean visible);

    void displayUserIsSpeaking(boolean value);

    void displayUserSpeechAmplitude(int value);

    void displayWordsCollectionSelector();

    void hideLoader();

    void hideReplayButtonPlay();

    void hideReplayButtonStop();

    void playLocalVideo(int index);

    void playVideo(String coverVideo);

    void releaseResources();

    void setActivityResult(int pronunciationScore, int completedCount);

    void setPronunciationCardSoundsEnabled(boolean value);

    void showLoader();

    void stopCongratulation();

    void stopNativeSpeakerPlayer();

    void stopVideo();

    void textToSpeech(String word);
}
