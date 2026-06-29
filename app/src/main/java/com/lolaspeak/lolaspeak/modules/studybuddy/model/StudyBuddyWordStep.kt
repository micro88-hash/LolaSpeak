package com.lolaspeak.lolaspeak.modules.studybuddy.model;

import com.lolaspeak.lolaspeak.networking.model.studybuddy.StudyBuddyWord;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: StudyBuddyStep.kt */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/studybuddy/model/StudyBuddyWordStep;", "Lcom/lolaspeak/lolaspeak/modules/studybuddy/model/StudyBuddyStep;", "word", "Lcom/lolaspeak/lolaspeak/networking/model/studybuddy/StudyBuddyWord;", "favoritesAvailable", "", "progress", "", "<init>", "(Lcom/lolaspeak/lolaspeak/networking/model/studybuddy/StudyBuddyWord;ZI)V", "getWord", "()Lcom/lolaspeak/lolaspeak/networking/model/studybuddy/StudyBuddyWord;", "getFavoritesAvailable", "()Z", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class StudyBuddyWordStep extends StudyBuddyStep {
    private final boolean favoritesAvailable;
    private final StudyBuddyWord word;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StudyBuddyWordStep(StudyBuddyWord word, boolean z, int i) {
        super(i, null);
        Intrinsics.checkNotNullParameter(word, "word");
        this.word = word;
        this.favoritesAvailable = z;
    }

    public final boolean getFavoritesAvailable() {
        return this.favoritesAvailable;
    }

    public final StudyBuddyWord getWord() {
        return this.word;
    }
}
