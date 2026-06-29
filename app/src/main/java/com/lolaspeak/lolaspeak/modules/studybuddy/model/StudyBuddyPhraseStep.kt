package com.lolaspeak.lolaspeak.modules.studybuddy.model;

import com.lolaspeak.lolaspeak.networking.model.studybuddy.StudyBuddyPhrase;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: StudyBuddyStep.kt */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/studybuddy/model/StudyBuddyPhraseStep;", "Lcom/lolaspeak/lolaspeak/modules/studybuddy/model/StudyBuddyStep;", "phrase", "Lcom/lolaspeak/lolaspeak/networking/model/studybuddy/StudyBuddyPhrase;", "progress", "", "<init>", "(Lcom/lolaspeak/lolaspeak/networking/model/studybuddy/StudyBuddyPhrase;I)V", "getPhrase", "()Lcom/lolaspeak/lolaspeak/networking/model/studybuddy/StudyBuddyPhrase;", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class StudyBuddyPhraseStep extends StudyBuddyStep {
    private final StudyBuddyPhrase phrase;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StudyBuddyPhraseStep(StudyBuddyPhrase phrase, int i) {
        super(i, null);
        Intrinsics.checkNotNullParameter(phrase, "phrase");
        this.phrase = phrase;
    }

    public final StudyBuddyPhrase getPhrase() {
        return this.phrase;
    }
}
