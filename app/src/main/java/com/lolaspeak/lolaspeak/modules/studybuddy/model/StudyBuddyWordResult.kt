package com.lolaspeak.lolaspeak.modules.studybuddy.model;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: StudyBuddyWordResult.kt */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0017\b\u0086\b\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u0003¢\u0006\u0004\b\u000b\u0010\fJ\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0006HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0006HÆ\u0003J\t\u0010\u0019\u001a\u00020\tHÆ\u0003J\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003JE\u0010\u001b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u001c\u001a\u00020\u00062\b\u0010\u001d\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001e\u001a\u00020\u0003HÖ\u0001J\t\u0010\u001f\u001a\u00020\tHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0007\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\u0011R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\n\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u000e¨\u0006 "}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/studybuddy/model/StudyBuddyWordResult;", "", "originalWordId", "", "numberOfAttempts", "hintViewed", "", "isCorrect", "answerText", "", "answerId", "<init>", "(IIZZLjava/lang/String;I)V", "getOriginalWordId", "()I", "getNumberOfAttempts", "getHintViewed", "()Z", "getAnswerText", "()Ljava/lang/String;", "getAnswerId", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "other", "hashCode", "toString", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class StudyBuddyWordResult {
    private final int answerId;
    private final String answerText;
    private final boolean hintViewed;
    private final boolean isCorrect;
    private final int numberOfAttempts;
    private final int originalWordId;

    public static /* synthetic */ StudyBuddyWordResult copy$default(StudyBuddyWordResult studyBuddyWordResult, int i, int i2, boolean z, boolean z2, String str, int i3, int i4, Object obj) {
        if ((i4 & 1) != 0) {
            i = studyBuddyWordResult.originalWordId;
        }
        if ((i4 & 2) != 0) {
            i2 = studyBuddyWordResult.numberOfAttempts;
        }
        if ((i4 & 4) != 0) {
            z = studyBuddyWordResult.hintViewed;
        }
        if ((i4 & 8) != 0) {
            z2 = studyBuddyWordResult.isCorrect;
        }
        if ((i4 & 16) != 0) {
            str = studyBuddyWordResult.answerText;
        }
        if ((i4 & 32) != 0) {
            i3 = studyBuddyWordResult.answerId;
        }
        String str2 = str;
        int i5 = i3;
        return studyBuddyWordResult.copy(i, i2, z, z2, str2, i5);
    }

    /* renamed from: component1, reason: from getter */
    public final int getOriginalWordId() {
        return this.originalWordId;
    }

    /* renamed from: component2, reason: from getter */
    public final int getNumberOfAttempts() {
        return this.numberOfAttempts;
    }

    /* renamed from: component3, reason: from getter */
    public final boolean getHintViewed() {
        return this.hintViewed;
    }

    /* renamed from: component4, reason: from getter */
    public final boolean getIsCorrect() {
        return this.isCorrect;
    }

    /* renamed from: component5, reason: from getter */
    public final String getAnswerText() {
        return this.answerText;
    }

    /* renamed from: component6, reason: from getter */
    public final int getAnswerId() {
        return this.answerId;
    }

    public final StudyBuddyWordResult copy(int originalWordId, int numberOfAttempts, boolean hintViewed, boolean isCorrect, String answerText, int answerId) {
        Intrinsics.checkNotNullParameter(answerText, "answerText");
        return new StudyBuddyWordResult(originalWordId, numberOfAttempts, hintViewed, isCorrect, answerText, answerId);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof StudyBuddyWordResult)) {
            return false;
        }
        StudyBuddyWordResult studyBuddyWordResult = (StudyBuddyWordResult) other;
        return this.originalWordId == studyBuddyWordResult.originalWordId && this.numberOfAttempts == studyBuddyWordResult.numberOfAttempts && this.hintViewed == studyBuddyWordResult.hintViewed && this.isCorrect == studyBuddyWordResult.isCorrect && Intrinsics.areEqual(this.answerText, studyBuddyWordResult.answerText) && this.answerId == studyBuddyWordResult.answerId;
    }

    public int hashCode() {
        return (((((((((Integer.hashCode(this.originalWordId) * 31) + Integer.hashCode(this.numberOfAttempts)) * 31) + Boolean.hashCode(this.hintViewed)) * 31) + Boolean.hashCode(this.isCorrect)) * 31) + this.answerText.hashCode()) * 31) + Integer.hashCode(this.answerId);
    }

    public String toString() {
        return "StudyBuddyWordResult(originalWordId=" + this.originalWordId + ", numberOfAttempts=" + this.numberOfAttempts + ", hintViewed=" + this.hintViewed + ", isCorrect=" + this.isCorrect + ", answerText=" + this.answerText + ", answerId=" + this.answerId + ")";
    }

    public StudyBuddyWordResult(int i, int i2, boolean z, boolean z2, String answerText, int i3) {
        Intrinsics.checkNotNullParameter(answerText, "answerText");
        this.originalWordId = i;
        this.numberOfAttempts = i2;
        this.hintViewed = z;
        this.isCorrect = z2;
        this.answerText = answerText;
        this.answerId = i3;
    }

    public final int getOriginalWordId() {
        return this.originalWordId;
    }

    public final int getNumberOfAttempts() {
        return this.numberOfAttempts;
    }

    public final boolean getHintViewed() {
        return this.hintViewed;
    }

    public final boolean isCorrect() {
        return this.isCorrect;
    }

    public final String getAnswerText() {
        return this.answerText;
    }

    public final int getAnswerId() {
        return this.answerId;
    }
}
