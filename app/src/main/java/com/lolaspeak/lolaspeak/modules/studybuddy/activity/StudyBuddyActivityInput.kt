package com.lolaspeak.lolaspeak.modules.studybuddy.activity;

import com.lolaspeak.lolaspeak.modules.studybuddy.model.StudyBuddyMessageStep;
import com.lolaspeak.lolaspeak.modules.studybuddy.model.StudyBuddyPhraseStep;
import com.lolaspeak.lolaspeak.modules.studybuddy.model.StudyBuddyWordStep;
import com.lolaspeak.lolaspeak.modules.studybuddyreward.model.StudyBuddyResultItem;
import com.lolaspeak.lolaspeak.modules.words.model.WordsCollectionKind;
import com.lolaspeak.lolaspeak.networking.model.practice.WordIndex;
import java.util.List;
import kotlin.Metadata;

/* compiled from: StudyBuddyActivityInput.kt */
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\t\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\u0010\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0006H&J\b\u0010\u0007\u001a\u00020\u0003H&J\b\u0010\b\u001a\u00020\u0003H&J\b\u0010\t\u001a\u00020\u0003H&J\u0010\u0010\n\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00020\fH&J\u0018\u0010\r\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0006H&J\u0018\u0010\u0010\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00020\u00112\u0006\u0010\u000f\u001a\u00020\u0006H&J\u0010\u0010\u0012\u001a\u00020\u00032\u0006\u0010\u0013\u001a\u00020\u0014H&J\u0010\u0010\u0015\u001a\u00020\u00032\u0006\u0010\u0016\u001a\u00020\u0014H&J\b\u0010\u0017\u001a\u00020\u0003H&J\u0010\u0010\u0018\u001a\u00020\u00032\u0006\u0010\u0019\u001a\u00020\u0006H&J\b\u0010\u001a\u001a\u00020\u0003H&J\b\u0010\u001b\u001a\u00020\u0003H&J\u0010\u0010\u001c\u001a\u00020\u00032\u0006\u0010\u001d\u001a\u00020\u001eH&J\u0018\u0010\u001f\u001a\u00020\u00032\u0006\u0010\u001d\u001a\u00020\u001e2\u0006\u0010 \u001a\u00020\u0006H&J\u0010\u0010!\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00020\u000eH&J\u0010\u0010\"\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00020\u0011H&J\b\u0010#\u001a\u00020\u0003H&J\u0016\u0010$\u001a\u00020\u00032\f\u0010%\u001a\b\u0012\u0004\u0012\u00020'0&H&J\b\u0010(\u001a\u00020\u0003H&J\u0010\u0010)\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00020\u000eH&J\u0010\u0010*\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00020\u0011H&J\u0018\u0010+\u001a\u00020\u00032\u0006\u0010,\u001a\u00020\u001e2\u0006\u0010-\u001a\u00020\u0006H&J\u0010\u0010.\u001a\u00020\u00032\u0006\u0010/\u001a\u00020\u001eH&J\b\u00100\u001a\u00020\u0003H&J \u00101\u001a\u00020\u00032\u0006\u00102\u001a\u00020\u001e2\u0006\u00103\u001a\u0002042\u0006\u00105\u001a\u00020\u0014H&JL\u00106\u001a\u00020\u00032\u0006\u00107\u001a\u00020\u001e2\u0006\u00108\u001a\u00020\u001e2\u0006\u0010\u001d\u001a\u00020\u001e2\u0006\u00109\u001a\u00020\u001e2\f\u0010:\u001a\b\u0012\u0004\u0012\u00020;0&2\f\u0010<\u001a\b\u0012\u0004\u0012\u00020;0&2\u0006\u0010=\u001a\u00020\u0006H&J!\u0010>\u001a\u00020\u00032\b\u0010?\u001a\u0004\u0018\u00010\u00142\b\u0010@\u001a\u0004\u0018\u00010\u0014H&¢\u0006\u0002\u0010AJ\u0010\u0010B\u001a\u00020\u00032\u0006\u0010C\u001a\u00020\u001eH&¨\u0006DÀ\u0006\u0003"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/studybuddy/activity/StudyBuddyActivityInput;", "", "close", "", "displayLoaderState", "visible", "", "displayPermissionRequest", "displayPermissionCheckSuccess", "displayMediaVolumeMutedAlert", "displayMessageStep", "step", "Lcom/lolaspeak/lolaspeak/modules/studybuddy/model/StudyBuddyMessageStep;", "displayWordStep", "Lcom/lolaspeak/lolaspeak/modules/studybuddy/model/StudyBuddyWordStep;", "isRepeatAfterMistake", "displayPhraseStep", "Lcom/lolaspeak/lolaspeak/modules/studybuddy/model/StudyBuddyPhraseStep;", "displayInitialUIState", "stepsCount", "", "displayUserSpeechAmplitude", "amplitude", "displayStartRecording", "displayUserIsSpeaking", "speaking", "displayRecordingAnimation", "displayRecordingFinished", "displayAnswerIsCorrect", "recognizedText", "", "displayAnswerIsIncorrect", "showMistakeButton", "displayCorrectedWordAnswer", "displayCorrectedPhraseAnswer", "displayTaskAudioStop", "displayRewardScreen", "resultItems", "", "Lcom/lolaspeak/lolaspeak/modules/studybuddyreward/model/StudyBuddyResultItem;", "displayMessageStepPause", "displayWordStepPause", "displayPhraseStepPause", "displayHint", "hintText", "favoritesAvailable", "displayHintAudio", "hintAudio", "displayWordsCollectionSelector", "displayFavoritesScreen", "phraseText", "wordsCollectionKind", "Lcom/lolaspeak/lolaspeak/modules/words/model/WordsCollectionKind;", "wordsUserPackId", "displayMistakeDetails", "originalText", "originalTextEnglish", "correctedText", "mistakeIndices", "Lcom/lolaspeak/lolaspeak/networking/model/practice/WordIndex;", "improvedIndices", "incorrectMeaning", "displayIssueReportModal", "wordId", "phraseId", "(Ljava/lang/Integer;Ljava/lang/Integer;)V", "displayWordAddedNotification", "word", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public interface StudyBuddyActivityInput {
    void close();

    void displayAnswerIsCorrect(String recognizedText);

    void displayAnswerIsIncorrect(String recognizedText, boolean showMistakeButton);

    void displayCorrectedPhraseAnswer(StudyBuddyPhraseStep step);

    void displayCorrectedWordAnswer(StudyBuddyWordStep step);

    void displayFavoritesScreen(String phraseText, WordsCollectionKind wordsCollectionKind, int wordsUserPackId);

    void displayHint(String hintText, boolean favoritesAvailable);

    void displayHintAudio(String hintAudio);

    void displayInitialUIState(int stepsCount);

    void displayIssueReportModal(Integer wordId, Integer phraseId);

    void displayLoaderState(boolean visible);

    void displayMediaVolumeMutedAlert();

    void displayMessageStep(StudyBuddyMessageStep step);

    void displayMessageStepPause();

    void displayMistakeDetails(String originalText, String originalTextEnglish, String recognizedText, String correctedText, List<WordIndex> mistakeIndices, List<WordIndex> improvedIndices, boolean incorrectMeaning);

    void displayPermissionCheckSuccess();

    void displayPermissionRequest();

    void displayPhraseStep(StudyBuddyPhraseStep step, boolean isRepeatAfterMistake);

    void displayPhraseStepPause(StudyBuddyPhraseStep step);

    void displayRecordingAnimation();

    void displayRecordingFinished();

    void displayRewardScreen(List<StudyBuddyResultItem> resultItems);

    void displayStartRecording();

    void displayTaskAudioStop();

    void displayUserIsSpeaking(boolean speaking);

    void displayUserSpeechAmplitude(int amplitude);

    void displayWordAddedNotification(String word);

    void displayWordStep(StudyBuddyWordStep step, boolean isRepeatAfterMistake);

    void displayWordStepPause(StudyBuddyWordStep step);

    void displayWordsCollectionSelector();
}
