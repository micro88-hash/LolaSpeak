package com.lolaspeak.lolaspeak.networking.model.studybuddy;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: StudyBuddyVoiceOver.kt */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J#\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0003HÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0016"}, d2 = {"Lcom/lolaspeak/lolaspeak/networking/model/studybuddy/StudyBuddyVoiceOver;", "", "phraseType", "", "phrases", "", "Lcom/lolaspeak/lolaspeak/networking/model/studybuddy/StudyBuddyVoiceOverVariant;", "<init>", "(Ljava/lang/String;Ljava/util/List;)V", "getPhraseType", "()Ljava/lang/String;", "getPhrases", "()Ljava/util/List;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class StudyBuddyVoiceOver {

    @SerializedName("phrase_type")
    private final String phraseType;
    private final List<StudyBuddyVoiceOverVariant> phrases;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ StudyBuddyVoiceOver copy$default(StudyBuddyVoiceOver studyBuddyVoiceOver, String str, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            str = studyBuddyVoiceOver.phraseType;
        }
        if ((i & 2) != 0) {
            list = studyBuddyVoiceOver.phrases;
        }
        return studyBuddyVoiceOver.copy(str, list);
    }

    /* renamed from: component1, reason: from getter */
    public final String getPhraseType() {
        return this.phraseType;
    }

    public final List<StudyBuddyVoiceOverVariant> component2() {
        return this.phrases;
    }

    public final StudyBuddyVoiceOver copy(String phraseType, List<StudyBuddyVoiceOverVariant> phrases) {
        Intrinsics.checkNotNullParameter(phraseType, "phraseType");
        Intrinsics.checkNotNullParameter(phrases, "phrases");
        return new StudyBuddyVoiceOver(phraseType, phrases);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof StudyBuddyVoiceOver)) {
            return false;
        }
        StudyBuddyVoiceOver studyBuddyVoiceOver = (StudyBuddyVoiceOver) other;
        return Intrinsics.areEqual(this.phraseType, studyBuddyVoiceOver.phraseType) && Intrinsics.areEqual(this.phrases, studyBuddyVoiceOver.phrases);
    }

    public int hashCode() {
        return (this.phraseType.hashCode() * 31) + this.phrases.hashCode();
    }

    public String toString() {
        return "StudyBuddyVoiceOver(phraseType=" + this.phraseType + ", phrases=" + this.phrases + ")";
    }

    public StudyBuddyVoiceOver(String phraseType, List<StudyBuddyVoiceOverVariant> phrases) {
        Intrinsics.checkNotNullParameter(phraseType, "phraseType");
        Intrinsics.checkNotNullParameter(phrases, "phrases");
        this.phraseType = phraseType;
        this.phrases = phrases;
    }

    public final String getPhraseType() {
        return this.phraseType;
    }

    public final List<StudyBuddyVoiceOverVariant> getPhrases() {
        return this.phrases;
    }
}
