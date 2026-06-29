package com.lolaspeak.lolaspeak.modules.wordspractice.activity;

import androidx.media3.common.MimeTypes;
import com.lolaspeak.lolaspeak.modules.wordspractice.model.WordsPracticeItem;
import com.lolaspeak.lolaspeak.networking.model.grammar.GrammarNextPractice;
import com.lolaspeak.lolaspeak.networking.model.practice.WordIndex;
import java.util.List;
import kotlin.Metadata;

/* compiled from: WordsPracticeActivityInput.kt */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0019\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\b\u0010\u0004\u001a\u00020\u0003H&J\b\u0010\u0005\u001a\u00020\u0003H&J\b\u0010\u0006\u001a\u00020\u0003H&J\u0016\u0010\u0007\u001a\u00020\u00032\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\tH&J\b\u0010\u000b\u001a\u00020\u0003H&J\b\u0010\f\u001a\u00020\u0003H&J\b\u0010\r\u001a\u00020\u0003H&J\b\u0010\u000e\u001a\u00020\u0003H&J\u0010\u0010\u000f\u001a\u00020\u00032\u0006\u0010\u0010\u001a\u00020\u0011H&J\u0010\u0010\u0012\u001a\u00020\u00032\u0006\u0010\u0010\u001a\u00020\u0011H&J \u0010\u0013\u001a\u00020\u00032\u0006\u0010\u0014\u001a\u00020\u00112\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u0016H&J\u0010\u0010\u0018\u001a\u00020\u00032\u0006\u0010\u0014\u001a\u00020\u0011H&J\u0010\u0010\u0019\u001a\u00020\u00032\u0006\u0010\u001a\u001a\u00020\u001bH&J\u0018\u0010\u001c\u001a\u00020\u00032\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001d\u001a\u00020\u001bH&J\b\u0010\u001e\u001a\u00020\u0003H&J\b\u0010\u001f\u001a\u00020\u0003H&J\u0010\u0010 \u001a\u00020\u00032\u0006\u0010!\u001a\u00020\u0016H&J\u0010\u0010\"\u001a\u00020\u00032\u0006\u0010#\u001a\u00020\u0016H&J\b\u0010$\u001a\u00020\u0003H&J\u0010\u0010%\u001a\u00020\u00032\u0006\u0010\u001a\u001a\u00020\u001bH&J6\u0010&\u001a\u00020\u00032\f\u0010'\u001a\b\u0012\u0004\u0012\u00020\u00110\t2\u0006\u0010(\u001a\u00020\u00112\u0006\u0010)\u001a\u00020\u00112\u0006\u0010*\u001a\u00020\u00112\u0006\u0010+\u001a\u00020\u0011H&J\u0018\u0010,\u001a\u00020\u00032\u0006\u0010-\u001a\u00020\u00112\u0006\u0010.\u001a\u00020\u001bH&J\u001e\u0010/\u001a\u00020\u00032\u0006\u00100\u001a\u00020\u00112\f\u0010'\u001a\b\u0012\u0004\u0012\u00020\u00110\tH&J.\u00101\u001a\u00020\u00032\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u00102\u001a\u00020\u00162\u0006\u00103\u001a\u00020\u00162\f\u00104\u001a\b\u0012\u0004\u0012\u0002050\tH&J\u0010\u00106\u001a\u00020\u00032\u0006\u0010\u0010\u001a\u00020\u0011H&J\u0018\u00107\u001a\u00020\u00032\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u00108\u001a\u00020\u0016H&J\u0010\u00109\u001a\u00020\u00032\u0006\u0010\u0010\u001a\u00020\u0011H&J\u0010\u0010:\u001a\u00020\u00032\u0006\u0010\u0010\u001a\u00020\u0011H&J\u0018\u0010;\u001a\u00020\u00032\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010<\u001a\u00020\u001bH&J\u0018\u0010=\u001a\u00020\u00032\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010>\u001a\u00020\u0011H&J\u0018\u0010?\u001a\u00020\u00032\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010@\u001a\u00020\u0016H&J\b\u0010A\u001a\u00020\u0003H&J\b\u0010B\u001a\u00020\u0003H&J\u0010\u0010C\u001a\u00020\u00032\u0006\u0010D\u001a\u00020EH&J\u0010\u0010F\u001a\u00020\u00032\u0006\u0010\u001a\u001a\u00020\u001bH&J\u0010\u0010G\u001a\u00020\u00032\u0006\u0010H\u001a\u00020\u0011H&¨\u0006IÀ\u0006\u0003"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/wordspractice/activity/WordsPracticeActivityInput;", "", "releaseResources", "", "displayCounter", "displayPermissionRequest", "close", "displayWordsPracticeItems", "items", "", "Lcom/lolaspeak/lolaspeak/modules/wordspractice/model/WordsPracticeItem;", "displayEmptyPracticeItems", "stopAudio", "showLoader", "hideLoader", "displayPracticeItem", "index", "", "displayPracticeItemCheck", "displayWordsIssueReportModal", "contentId", "extendedType", "", "extendedContent", "displayGrammarIssueReportModal", "displayNextButtonState", "visible", "", "displayBottomGradient", "correct", "playCongratulationAudio", "stopCongratulationAudio", "displayTextToSpeech", "word", "displayVoiceOver", "audio", "displayWordAudioDone", "displaySpacedRepetitionModal", "displayRewardScreen", "words", "correctAmount", "exercisesAmount", "wordsLearnedBeforePractice", "wordsInProgressBeforePractice", "displayGrammarRewardScreen", "quality", "nextPracticeAvailable", "displayActivityPackIdAndWordsResult", "packId", "displayRecognitionResult", "textSource", "hypothesis", "indices", "Lcom/lolaspeak/lolaspeak/networking/model/practice/WordIndex;", "displayRecognitionProcessing", "displayRecordingFinished", "filepath", "displayFinalRecognitionResult", "displayRecognitionError", "displayUserIsSpeaking", "speaking", "displayUserSpeechAmplitude", "amplitude", "displayExtraRecognitionText", "recognizedText", "displayCantSpeakHint", "displayLanguagesScreen", "displayActivityNextPracticeResult", "nextPractice", "Lcom/lolaspeak/lolaspeak/networking/model/grammar/GrammarNextPractice;", "displayTheoryButtonState", "displayTheory", "theoryId", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public interface WordsPracticeActivityInput {
    void close();

    void displayActivityNextPracticeResult(GrammarNextPractice nextPractice);

    void displayActivityPackIdAndWordsResult(int packId, List<Integer> words);

    void displayBottomGradient(boolean visible, boolean correct);

    void displayCantSpeakHint();

    void displayCounter();

    void displayEmptyPracticeItems();

    void displayExtraRecognitionText(int index, String recognizedText);

    void displayFinalRecognitionResult(int index);

    void displayGrammarIssueReportModal(int contentId);

    void displayGrammarRewardScreen(int quality, boolean nextPracticeAvailable);

    void displayLanguagesScreen();

    void displayNextButtonState(boolean visible);

    void displayPermissionRequest();

    void displayPracticeItem(int index);

    void displayPracticeItemCheck(int index);

    void displayRecognitionError(int index);

    void displayRecognitionProcessing(int index);

    void displayRecognitionResult(int index, String textSource, String hypothesis, List<WordIndex> indices);

    void displayRecordingFinished(int index, String filepath);

    void displayRewardScreen(List<Integer> words, int correctAmount, int exercisesAmount, int wordsLearnedBeforePractice, int wordsInProgressBeforePractice);

    void displaySpacedRepetitionModal(boolean visible);

    void displayTextToSpeech(String word);

    void displayTheory(int theoryId);

    void displayTheoryButtonState(boolean visible);

    void displayUserIsSpeaking(int index, boolean speaking);

    void displayUserSpeechAmplitude(int index, int amplitude);

    void displayVoiceOver(String audio);

    void displayWordAudioDone();

    void displayWordsIssueReportModal(int contentId, String extendedType, String extendedContent);

    void displayWordsPracticeItems(List<WordsPracticeItem> items);

    void hideLoader();

    void playCongratulationAudio();

    void releaseResources();

    void showLoader();

    void stopAudio();

    void stopCongratulationAudio();
}
