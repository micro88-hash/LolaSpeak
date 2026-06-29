package com.lolaspeak.lolaspeak.modules.wordspractice.interactor;

import com.lolaspeak.lolaspeak.modules.wordspractice.model.WordAudioItem;
import com.lolaspeak.lolaspeak.modules.wordspractice.model.WordsPracticeItemResult;
import java.util.List;
import kotlin.Metadata;

/* compiled from: WordsPracticeInteractorInput.kt */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0010\b\n\u0002\b\b\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\b\u0010\u0004\u001a\u00020\u0003H&J\b\u0010\u0005\u001a\u00020\u0003H&J\b\u0010\u0006\u001a\u00020\u0003H&J\b\u0010\u0007\u001a\u00020\u0003H&J\u0010\u0010\b\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\nH&J\u0010\u0010\u000b\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\rH&J\b\u0010\u000e\u001a\u00020\u0003H&J\b\u0010\u000f\u001a\u00020\u0003H&J\b\u0010\u0010\u001a\u00020\u0003H&J\b\u0010\u0011\u001a\u00020\u0003H&J\b\u0010\u0012\u001a\u00020\u0003H&J\u0010\u0010\u0013\u001a\u00020\u00032\u0006\u0010\u0014\u001a\u00020\u0015H&J\u0010\u0010\u0016\u001a\u00020\u00032\u0006\u0010\u0017\u001a\u00020\u0018H&J\b\u0010\u0019\u001a\u00020\u0003H&J\b\u0010\u001a\u001a\u00020\u0003H&J\u0016\u0010\u001b\u001a\u00020\u00032\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001e0\u001dH&J\b\u0010\u001f\u001a\u00020\u0003H&J\b\u0010 \u001a\u00020\u0003H&J\b\u0010!\u001a\u00020\u0003H&J\b\u0010\"\u001a\u00020\u0003H&J\b\u0010#\u001a\u00020\u0003H&J\b\u0010$\u001a\u00020\u0003H&J\b\u0010%\u001a\u00020\u0003H&¨\u0006&À\u0006\u0003"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/wordspractice/interactor/WordsPracticeInteractorInput;", "", "close", "", "checkSecondLanguage", "initialize", "startRecognition", "stopRecognition", "preformExtraRecognition", "filepath", "", "onPermissionResult", "granted", "", "reportIssue", "notifyItemsReady", "notifyCounterClosed", "checkCurrentItem", "requestNextItem", "processWordsPracticeResult", "result", "Lcom/lolaspeak/lolaspeak/modules/wordspractice/model/WordsPracticeItemResult;", "requestWordAudio", "wordAudioItem", "Lcom/lolaspeak/lolaspeak/modules/wordspractice/model/WordAudioItem;", "requestWordAudioDone", "requestSpacedRepetition", "closeAfterReward", "completedIds", "", "", "onDestroy", "requestCantSpeakHint", "doNotShowSpeakItems", "requestClose", "tryAgainFromReward", "requestNextPractice", "requestTheory", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public interface WordsPracticeInteractorInput {
    void checkCurrentItem();

    void checkSecondLanguage();

    void close();

    void closeAfterReward(List<Integer> completedIds);

    void doNotShowSpeakItems();

    void initialize();

    void notifyCounterClosed();

    void notifyItemsReady();

    void onDestroy();

    void onPermissionResult(boolean granted);

    void preformExtraRecognition(String filepath);

    void processWordsPracticeResult(WordsPracticeItemResult result);

    void reportIssue();

    void requestCantSpeakHint();

    void requestClose();

    void requestNextItem();

    void requestNextPractice();

    void requestSpacedRepetition();

    void requestTheory();

    void requestWordAudio(WordAudioItem wordAudioItem);

    void requestWordAudioDone();

    void startRecognition();

    void stopRecognition();

    void tryAgainFromReward();
}
