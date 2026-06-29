package com.lolaspeak.lolaspeak.networking.model.studybuddy;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: StudyBuddyPhraseStatisticsRequest.kt */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\u0010\u0010\u0015\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0010J8\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010\u0017J\u0013\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001b\u001a\u00020\u0003HÖ\u0001J\t\u0010\u001c\u001a\u00020\u0005HÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000bR\u0015\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u0011\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u001d"}, d2 = {"Lcom/lolaspeak/lolaspeak/networking/model/studybuddy/StudyBuddyPhraseStatisticsRequest;", "", "phraseId", "", "action", "", "correct", "attempts", "<init>", "(ILjava/lang/String;ILjava/lang/Integer;)V", "getPhraseId", "()I", "getAction", "()Ljava/lang/String;", "getCorrect", "getAttempts", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "component1", "component2", "component3", "component4", "copy", "(ILjava/lang/String;ILjava/lang/Integer;)Lcom/lolaspeak/lolaspeak/networking/model/studybuddy/StudyBuddyPhraseStatisticsRequest;", "equals", "", "other", "hashCode", "toString", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class StudyBuddyPhraseStatisticsRequest {
    private final String action;
    private final Integer attempts;
    private final int correct;

    @SerializedName("phrase_id")
    private final int phraseId;

    public static /* synthetic */ StudyBuddyPhraseStatisticsRequest copy$default(StudyBuddyPhraseStatisticsRequest studyBuddyPhraseStatisticsRequest, int i, String str, int i2, Integer num, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i = studyBuddyPhraseStatisticsRequest.phraseId;
        }
        if ((i3 & 2) != 0) {
            str = studyBuddyPhraseStatisticsRequest.action;
        }
        if ((i3 & 4) != 0) {
            i2 = studyBuddyPhraseStatisticsRequest.correct;
        }
        if ((i3 & 8) != 0) {
            num = studyBuddyPhraseStatisticsRequest.attempts;
        }
        return studyBuddyPhraseStatisticsRequest.copy(i, str, i2, num);
    }

    /* renamed from: component1, reason: from getter */
    public final int getPhraseId() {
        return this.phraseId;
    }

    /* renamed from: component2, reason: from getter */
    public final String getAction() {
        return this.action;
    }

    /* renamed from: component3, reason: from getter */
    public final int getCorrect() {
        return this.correct;
    }

    /* renamed from: component4, reason: from getter */
    public final Integer getAttempts() {
        return this.attempts;
    }

    public final StudyBuddyPhraseStatisticsRequest copy(int phraseId, String action, int correct, Integer attempts) {
        Intrinsics.checkNotNullParameter(action, "action");
        return new StudyBuddyPhraseStatisticsRequest(phraseId, action, correct, attempts);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof StudyBuddyPhraseStatisticsRequest)) {
            return false;
        }
        StudyBuddyPhraseStatisticsRequest studyBuddyPhraseStatisticsRequest = (StudyBuddyPhraseStatisticsRequest) other;
        return this.phraseId == studyBuddyPhraseStatisticsRequest.phraseId && Intrinsics.areEqual(this.action, studyBuddyPhraseStatisticsRequest.action) && this.correct == studyBuddyPhraseStatisticsRequest.correct && Intrinsics.areEqual(this.attempts, studyBuddyPhraseStatisticsRequest.attempts);
    }

    public int hashCode() {
        int hashCode = ((((Integer.hashCode(this.phraseId) * 31) + this.action.hashCode()) * 31) + Integer.hashCode(this.correct)) * 31;
        Integer num = this.attempts;
        return hashCode + (num == null ? 0 : num.hashCode());
    }

    public String toString() {
        return "StudyBuddyPhraseStatisticsRequest(phraseId=" + this.phraseId + ", action=" + this.action + ", correct=" + this.correct + ", attempts=" + this.attempts + ")";
    }

    public StudyBuddyPhraseStatisticsRequest(int i, String action, int i2, Integer num) {
        Intrinsics.checkNotNullParameter(action, "action");
        this.phraseId = i;
        this.action = action;
        this.correct = i2;
        this.attempts = num;
    }

    public final int getPhraseId() {
        return this.phraseId;
    }

    public final String getAction() {
        return this.action;
    }

    public final int getCorrect() {
        return this.correct;
    }

    public final Integer getAttempts() {
        return this.attempts;
    }
}
