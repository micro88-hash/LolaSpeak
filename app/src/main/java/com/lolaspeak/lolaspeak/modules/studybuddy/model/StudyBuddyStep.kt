package com.lolaspeak.lolaspeak.modules.studybuddy.model;

import com.facebook.login.LoginLogger;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: StudyBuddyStep.kt */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001B\u0011\b\u0004\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0006\u0010!\u001a\u00020\"R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u001a\u0010\b\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\u0007\"\u0004\b\n\u0010\u0005R\u001a\u0010\u000b\u001a\u00020\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0011\u001a\u00020\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u000e\"\u0004\b\u0012\u0010\u0010R\u001a\u0010\u0013\u001a\u00020\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u000e\"\u0004\b\u0014\u0010\u0010R\u001a\u0010\u0015\u001a\u00020\u0016X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR\u001a\u0010\u001b\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u0007\"\u0004\b\u001d\u0010\u0005R\u001a\u0010\u001e\u001a\u00020\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010\u000e\"\u0004\b \u0010\u0010\u0082\u0001\u0003#$%¨\u0006&"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/studybuddy/model/StudyBuddyStep;", "", "progress", "", "<init>", "(I)V", "getProgress", "()I", "repeatAfterError", "getRepeatAfterError", "setRepeatAfterError", "hintViewed", "", "getHintViewed", "()Z", "setHintViewed", "(Z)V", "isCorrect", "setCorrect", "isAnswered", "setAnswered", "answerText", "", "getAnswerText", "()Ljava/lang/String;", "setAnswerText", "(Ljava/lang/String;)V", "answerId", "getAnswerId", "setAnswerId", "skipped", "getSkipped", "setSkipped", "reset", "", "Lcom/lolaspeak/lolaspeak/modules/studybuddy/model/StudyBuddyMessageStep;", "Lcom/lolaspeak/lolaspeak/modules/studybuddy/model/StudyBuddyPhraseStep;", "Lcom/lolaspeak/lolaspeak/modules/studybuddy/model/StudyBuddyWordStep;", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public abstract class StudyBuddyStep {
    private int answerId;
    private String answerText;
    private boolean hintViewed;
    private boolean isAnswered;
    private boolean isCorrect;
    private final int progress;
    private int repeatAfterError;
    private boolean skipped;

    public /* synthetic */ StudyBuddyStep(int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(i);
    }

    private StudyBuddyStep(int i) {
        this.progress = i;
        this.answerText = "";
    }

    public final int getProgress() {
        return this.progress;
    }

    public final int getRepeatAfterError() {
        return this.repeatAfterError;
    }

    public final void setRepeatAfterError(int i) {
        this.repeatAfterError = i;
    }

    public final boolean getHintViewed() {
        return this.hintViewed;
    }

    public final void setHintViewed(boolean z) {
        this.hintViewed = z;
    }

    /* renamed from: isCorrect, reason: from getter */
    public final boolean getIsCorrect() {
        return this.isCorrect;
    }

    public final void setCorrect(boolean z) {
        this.isCorrect = z;
    }

    /* renamed from: isAnswered, reason: from getter */
    public final boolean getIsAnswered() {
        return this.isAnswered;
    }

    public final void setAnswered(boolean z) {
        this.isAnswered = z;
    }

    public final String getAnswerText() {
        return this.answerText;
    }

    public final void setAnswerText(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.answerText = str;
    }

    public final int getAnswerId() {
        return this.answerId;
    }

    public final void setAnswerId(int i) {
        this.answerId = i;
    }

    public final boolean getSkipped() {
        return this.skipped;
    }

    public final void setSkipped(boolean z) {
        this.skipped = z;
    }

    public final void reset() {
        this.repeatAfterError = 0;
        this.hintViewed = false;
        this.isCorrect = false;
        this.isAnswered = false;
        this.answerText = "";
        this.answerId = 0;
        this.skipped = false;
    }
}
