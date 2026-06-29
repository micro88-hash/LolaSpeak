package com.lolaspeak.lolaspeak.modules.wordspractice.presenter;

import androidx.media3.common.MimeTypes;
import com.lolaspeak.lolaspeak.modules.wordspractice.model.WordsPracticeItem;
import com.lolaspeak.lolaspeak.networking.model.grammar.GrammarNextPractice;
import com.lolaspeak.lolaspeak.networking.model.practice.WordIndex;
import java.util.List;
import kotlin.Metadata;

/* compiled from: WordsPracticePresenterInput.kt */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0019\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\b\u0010\u0004\u001a\u00020\u0003H&J\b\u0010\u0005\u001a\u00020\u0003H&J\u0016\u0010\u0006\u001a\u00020\u00032\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\bH&J\b\u0010\n\u001a\u00020\u0003H&J\b\u0010\u000b\u001a\u00020\u0003H&J\b\u0010\f\u001a\u00020\u0003H&J\b\u0010\r\u001a\u00020\u0003H&J\u0010\u0010\u000e\u001a\u00020\u00032\u0006\u0010\u000f\u001a\u00020\u0010H&J\u0010\u0010\u0011\u001a\u00020\u00032\u0006\u0010\u000f\u001a\u00020\u0010H&J\b\u0010\u0012\u001a\u00020\u0003H&J \u0010\u0013\u001a\u00020\u00032\u0006\u0010\u0014\u001a\u00020\u00102\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u0016H&J\u0010\u0010\u0018\u001a\u00020\u00032\u0006\u0010\u0014\u001a\u00020\u0010H&J\u0010\u0010\u0019\u001a\u00020\u00032\u0006\u0010\u001a\u001a\u00020\u001bH&J\u0018\u0010\u001c\u001a\u00020\u00032\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001d\u001a\u00020\u001bH&J\b\u0010\u001e\u001a\u00020\u0003H&J\b\u0010\u001f\u001a\u00020\u0003H&J\u0010\u0010 \u001a\u00020\u00032\u0006\u0010!\u001a\u00020\u0016H&J\u0010\u0010\"\u001a\u00020\u00032\u0006\u0010#\u001a\u00020\u0016H&J\b\u0010$\u001a\u00020\u0003H&J\u0010\u0010%\u001a\u00020\u00032\u0006\u0010\u001a\u001a\u00020\u001bH&J6\u0010&\u001a\u00020\u00032\f\u0010'\u001a\b\u0012\u0004\u0012\u00020\u00100\b2\u0006\u0010(\u001a\u00020\u00102\u0006\u0010)\u001a\u00020\u00102\u0006\u0010*\u001a\u00020\u00102\u0006\u0010+\u001a\u00020\u0010H&J\u0018\u0010,\u001a\u00020\u00032\u0006\u0010-\u001a\u00020\u00102\u0006\u0010.\u001a\u00020\u001bH&J\u001e\u0010/\u001a\u00020\u00032\u0006\u00100\u001a\u00020\u00102\f\u0010'\u001a\b\u0012\u0004\u0012\u00020\u00100\bH&J.\u00101\u001a\u00020\u00032\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u00102\u001a\u00020\u00162\u0006\u00103\u001a\u00020\u00162\f\u00104\u001a\b\u0012\u0004\u0012\u0002050\bH&J\u0010\u00106\u001a\u00020\u00032\u0006\u0010\u000f\u001a\u00020\u0010H&J\u0018\u00107\u001a\u00020\u00032\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u00108\u001a\u00020\u0016H&J\u0010\u00109\u001a\u00020\u00032\u0006\u0010\u000f\u001a\u00020\u0010H&J\u0010\u0010:\u001a\u00020\u00032\u0006\u0010\u000f\u001a\u00020\u0010H&J\u0018\u0010;\u001a\u00020\u00032\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010<\u001a\u00020\u001bH&J\u0018\u0010=\u001a\u00020\u00032\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010>\u001a\u00020\u0010H&J\u0018\u0010?\u001a\u00020\u00032\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010@\u001a\u00020\u0016H&J\b\u0010A\u001a\u00020\u0003H&J\b\u0010B\u001a\u00020\u0003H&J\u0010\u0010C\u001a\u00020\u00032\u0006\u0010D\u001a\u00020EH&J\u0010\u0010F\u001a\u00020\u00032\u0006\u0010\u001a\u001a\u00020\u001bH&J\u0010\u0010G\u001a\u00020\u00032\u0006\u0010H\u001a\u00020\u0010H&¨\u0006IÀ\u0006\u0003"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/wordspractice/presenter/WordsPracticePresenterInput;", "", "presentCounter", "", "presentPermissionRequest", "close", "presentWordsPracticeItems", "items", "", "Lcom/lolaspeak/lolaspeak/modules/wordspractice/model/WordsPracticeItem;", "presentEmptyPracticeItems", "stopAudio", "showLoader", "hideLoader", "presentPracticeItem", "index", "", "presentPracticeItemCheck", "releaseResources", "presentWordsIssueReportModal", "contentId", "extendedType", "", "extendedContent", "presentGrammarIssueReportModal", "presentNextButtonState", "visible", "", "presentBottomGradient", "correct", "playCongratulationAudio", "stopCongratulationAudio", "presentTextToSpeech", "word", "presentVoiceOver", "audio", "presentWordAudioDone", "presentSpacedRepetitionModal", "presentRewardScreen", "words", "correctAmount", "exercisesAmount", "wordsLearnedBeforePractice", "wordsInProgressBeforePractice", "presentGrammarRewardScreen", "quality", "nextPracticeAvailable", "presentActivityPackIdAndWordsResult", "packId", "presentRecognitionResult", "textSource", "hypothesis", "indices", "Lcom/lolaspeak/lolaspeak/networking/model/practice/WordIndex;", "presentRecognitionProcessing", "presentRecordingFinished", "filepath", "presentFinalRecognitionResult", "presentRecognitionError", "presentUserIsSpeaking", "speaking", "presentUserSpeechAmplitude", "amplitude", "presentExtraRecognitionText", "recognizedText", "presentCantSpeakHint", "presentLanguagesScreen", "presentActivityNextPracticeResult", "nextPractice", "Lcom/lolaspeak/lolaspeak/networking/model/grammar/GrammarNextPractice;", "presentTheoryButtonState", "presentTheory", "theoryId", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public interface WordsPracticePresenterInput {
    void close();

    void hideLoader();

    void playCongratulationAudio();

    void presentActivityNextPracticeResult(GrammarNextPractice nextPractice);

    void presentActivityPackIdAndWordsResult(int packId, List<Integer> words);

    void presentBottomGradient(boolean visible, boolean correct);

    void presentCantSpeakHint();

    void presentCounter();

    void presentEmptyPracticeItems();

    void presentExtraRecognitionText(int index, String recognizedText);

    void presentFinalRecognitionResult(int index);

    void presentGrammarIssueReportModal(int contentId);

    void presentGrammarRewardScreen(int quality, boolean nextPracticeAvailable);

    void presentLanguagesScreen();

    void presentNextButtonState(boolean visible);

    void presentPermissionRequest();

    void presentPracticeItem(int index);

    void presentPracticeItemCheck(int index);

    void presentRecognitionError(int index);

    void presentRecognitionProcessing(int index);

    void presentRecognitionResult(int index, String textSource, String hypothesis, List<WordIndex> indices);

    void presentRecordingFinished(int index, String filepath);

    void presentRewardScreen(List<Integer> words, int correctAmount, int exercisesAmount, int wordsLearnedBeforePractice, int wordsInProgressBeforePractice);

    void presentSpacedRepetitionModal(boolean visible);

    void presentTextToSpeech(String word);

    void presentTheory(int theoryId);

    void presentTheoryButtonState(boolean visible);

    void presentUserIsSpeaking(int index, boolean speaking);

    void presentUserSpeechAmplitude(int index, int amplitude);

    void presentVoiceOver(String audio);

    void presentWordAudioDone();

    void presentWordsIssueReportModal(int contentId, String extendedType, String extendedContent);

    void presentWordsPracticeItems(List<WordsPracticeItem> items);

    void releaseResources();

    void showLoader();

    void stopAudio();

    void stopCongratulationAudio();
}
