package com.lolaspeak.lolaspeak.modules.studybuddy.presenter;

import com.lolaspeak.lolaspeak.modules.studybuddy.model.StudyBuddyMessageStep;
import com.lolaspeak.lolaspeak.modules.studybuddy.model.StudyBuddyPhraseStep;
import com.lolaspeak.lolaspeak.modules.studybuddy.model.StudyBuddyWordStep;
import com.lolaspeak.lolaspeak.modules.studybuddyreward.model.StudyBuddyResultItem;
import com.lolaspeak.lolaspeak.modules.words.model.WordsCollectionKind;
import com.lolaspeak.lolaspeak.networking.model.practice.WordIndex;
import java.util.List;
import kotlin.Metadata;

/* compiled from: StudyBuddyPresenterInput.kt */
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\t\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\u0010\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0006H&J\b\u0010\u0007\u001a\u00020\u0003H&J\b\u0010\b\u001a\u00020\u0003H&J\b\u0010\t\u001a\u00020\u0003H&J\u0010\u0010\n\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00020\fH&J\u0018\u0010\r\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0006H&J\u0018\u0010\u0010\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00020\u00112\u0006\u0010\u000f\u001a\u00020\u0006H&J\u0010\u0010\u0012\u001a\u00020\u00032\u0006\u0010\u0013\u001a\u00020\u0014H&J\u0010\u0010\u0015\u001a\u00020\u00032\u0006\u0010\u0016\u001a\u00020\u0014H&J\b\u0010\u0017\u001a\u00020\u0003H&J\u0010\u0010\u0018\u001a\u00020\u00032\u0006\u0010\u0019\u001a\u00020\u0006H&J\b\u0010\u001a\u001a\u00020\u0003H&J\u0010\u0010\u001b\u001a\u00020\u00032\u0006\u0010\u001c\u001a\u00020\u001dH&J\u0018\u0010\u001e\u001a\u00020\u00032\u0006\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001f\u001a\u00020\u0006H&J\u0010\u0010 \u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00020\u000eH&J\u0010\u0010!\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00020\u0011H&J\b\u0010\"\u001a\u00020\u0003H&J\u0016\u0010#\u001a\u00020\u00032\f\u0010$\u001a\b\u0012\u0004\u0012\u00020&0%H&J\b\u0010'\u001a\u00020\u0003H&J\u0010\u0010(\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00020\u000eH&J\u0010\u0010)\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00020\u0011H&J\b\u0010*\u001a\u00020\u0003H&J\u0018\u0010+\u001a\u00020\u00032\u0006\u0010,\u001a\u00020\u001d2\u0006\u0010-\u001a\u00020\u0006H&J\u0010\u0010.\u001a\u00020\u00032\u0006\u0010/\u001a\u00020\u001dH&J\b\u00100\u001a\u00020\u0003H&J \u00101\u001a\u00020\u00032\u0006\u00102\u001a\u00020\u001d2\u0006\u00103\u001a\u0002042\u0006\u00105\u001a\u00020\u0014H&JL\u00106\u001a\u00020\u00032\u0006\u00107\u001a\u00020\u001d2\u0006\u00108\u001a\u00020\u001d2\u0006\u0010\u001c\u001a\u00020\u001d2\u0006\u00109\u001a\u00020\u001d2\f\u0010:\u001a\b\u0012\u0004\u0012\u00020;0%2\f\u0010<\u001a\b\u0012\u0004\u0012\u00020;0%2\u0006\u0010=\u001a\u00020\u0006H&J!\u0010>\u001a\u00020\u00032\b\u0010?\u001a\u0004\u0018\u00010\u00142\b\u0010@\u001a\u0004\u0018\u00010\u0014H&¢\u0006\u0002\u0010AJ\u0010\u0010B\u001a\u00020\u00032\u0006\u0010C\u001a\u00020\u001dH&¨\u0006DÀ\u0006\u0003"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/studybuddy/presenter/StudyBuddyPresenterInput;", "", "close", "", "presentLoaderState", "visible", "", "presentPermissionRequest", "presentPermissionCheckSuccess", "presentMediaVolumeMutedAlert", "presentMessageStep", "step", "Lcom/lolaspeak/lolaspeak/modules/studybuddy/model/StudyBuddyMessageStep;", "presentWordStep", "Lcom/lolaspeak/lolaspeak/modules/studybuddy/model/StudyBuddyWordStep;", "isRepeatAfterMistake", "presentPhraseStep", "Lcom/lolaspeak/lolaspeak/modules/studybuddy/model/StudyBuddyPhraseStep;", "presentInitialUIState", "stepsCount", "", "presentUserSpeechAmplitude", "amplitude", "presentStartRecording", "presentUserIsSpeaking", "isSpeaking", "presentRecordingFinished", "presentAnswerIsCorrect", "recognizedText", "", "presentAnswerIsIncorrect", "showMistakeButton", "presentCorrectedWordAnswer", "presentCorrectedPhraseAnswer", "presentTaskAudioStop", "presentRewardScreen", "resultItems", "", "Lcom/lolaspeak/lolaspeak/modules/studybuddyreward/model/StudyBuddyResultItem;", "presentMessageStepPause", "presentWordStepPause", "presentPhraseStepPause", "presentRecordingAnimation", "presentHint", "hintText", "favoritesAvailable", "presentHintAudio", "hintAudio", "presentWordsCollectionSelector", "presentFavoritesScreen", "phraseText", "wordsCollectionKind", "Lcom/lolaspeak/lolaspeak/modules/words/model/WordsCollectionKind;", "wordsUserPackId", "presentMistakeDetails", "originalText", "originalTextEnglish", "correctedText", "mistakeIndices", "Lcom/lolaspeak/lolaspeak/networking/model/practice/WordIndex;", "improvedIndices", "incorrectMeaning", "presentIssueReportModal", "wordId", "phraseId", "(Ljava/lang/Integer;Ljava/lang/Integer;)V", "presentWordAddedNotification", "word", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public interface StudyBuddyPresenterInput {
    void close();

    void presentAnswerIsCorrect(String recognizedText);

    void presentAnswerIsIncorrect(String recognizedText, boolean showMistakeButton);

    void presentCorrectedPhraseAnswer(StudyBuddyPhraseStep step);

    void presentCorrectedWordAnswer(StudyBuddyWordStep step);

    void presentFavoritesScreen(String phraseText, WordsCollectionKind wordsCollectionKind, int wordsUserPackId);

    void presentHint(String hintText, boolean favoritesAvailable);

    void presentHintAudio(String hintAudio);

    void presentInitialUIState(int stepsCount);

    void presentIssueReportModal(Integer wordId, Integer phraseId);

    void presentLoaderState(boolean visible);

    void presentMediaVolumeMutedAlert();

    void presentMessageStep(StudyBuddyMessageStep step);

    void presentMessageStepPause();

    void presentMistakeDetails(String originalText, String originalTextEnglish, String recognizedText, String correctedText, List<WordIndex> mistakeIndices, List<WordIndex> improvedIndices, boolean incorrectMeaning);

    void presentPermissionCheckSuccess();

    void presentPermissionRequest();

    void presentPhraseStep(StudyBuddyPhraseStep step, boolean isRepeatAfterMistake);

    void presentPhraseStepPause(StudyBuddyPhraseStep step);

    void presentRecordingAnimation();

    void presentRecordingFinished();

    void presentRewardScreen(List<StudyBuddyResultItem> resultItems);

    void presentStartRecording();

    void presentTaskAudioStop();

    void presentUserIsSpeaking(boolean isSpeaking);

    void presentUserSpeechAmplitude(int amplitude);

    void presentWordAddedNotification(String word);

    void presentWordStep(StudyBuddyWordStep step, boolean isRepeatAfterMistake);

    void presentWordStepPause(StudyBuddyWordStep step);

    void presentWordsCollectionSelector();
}
