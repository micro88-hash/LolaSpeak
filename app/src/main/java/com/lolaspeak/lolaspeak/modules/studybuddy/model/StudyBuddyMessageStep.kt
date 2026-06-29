package com.lolaspeak.lolaspeak.modules.studybuddy.model;

import androidx.media3.common.MimeTypes;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: StudyBuddyStep.kt */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\n¨\u0006\f"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/studybuddy/model/StudyBuddyMessageStep;", "Lcom/lolaspeak/lolaspeak/modules/studybuddy/model/StudyBuddyStep;", "text", "", "audio", "progress", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;I)V", "getText", "()Ljava/lang/String;", "getAudio", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class StudyBuddyMessageStep extends StudyBuddyStep {
    private final String audio;
    private final String text;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StudyBuddyMessageStep(String text, String audio, int i) {
        super(i, null);
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(audio, "audio");
        this.text = text;
        this.audio = audio;
    }

    public final String getAudio() {
        return this.audio;
    }

    public final String getText() {
        return this.text;
    }
}
