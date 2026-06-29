package com.lolaspeak.lolaspeak.modules.studybuddyreward.activity;

import com.lolaspeak.lolaspeak.modules.studybuddyreward.model.StudyBuddyResultGroup;
import java.util.List;
import kotlin.Metadata;

/* compiled from: StudyBuddyRewardActivityInput.kt */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\b\u0010\u0004\u001a\u00020\u0003H&J\b\u0010\u0005\u001a\u00020\u0003H&J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\bH&J\b\u0010\t\u001a\u00020\u0003H&J\b\u0010\n\u001a\u00020\u0003H&J\u0016\u0010\u000b\u001a\u00020\u00032\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\rH&J\b\u0010\u000f\u001a\u00020\u0003H&J\b\u0010\u0010\u001a\u00020\u0003H&J\b\u0010\u0011\u001a\u00020\u0003H&J\b\u0010\u0012\u001a\u00020\u0003H&¨\u0006\u0013À\u0006\u0003"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/studybuddyreward/activity/StudyBuddyRewardActivityInput;", "", "close", "", "displayTryAgainResult", "displayNextPracticeResult", "displayScore", "score", "", "stopProgressAudio", "playProgressCompletedAudio", "displayResultGroups", "groups", "", "Lcom/lolaspeak/lolaspeak/modules/studybuddyreward/model/StudyBuddyResultGroup;", "displayPaywall", "displayWinbackOffer", "displayIssueReportModal", "displayFeedbackModal", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public interface StudyBuddyRewardActivityInput {
    void close();

    void displayFeedbackModal();

    void displayIssueReportModal();

    void displayNextPracticeResult();

    void displayPaywall();

    void displayResultGroups(List<StudyBuddyResultGroup> groups);

    void displayScore(int score);

    void displayTryAgainResult();

    void displayWinbackOffer();

    void playProgressCompletedAudio();

    void stopProgressAudio();
}
