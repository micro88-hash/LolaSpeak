package com.lolaspeak.lolaspeak.networking.model.studybuddy;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: StudyBuddyDataResponse.kt */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B#\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u000f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003HÆ\u0003J)\u0010\u000e\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\n¨\u0006\u0016"}, d2 = {"Lcom/lolaspeak/lolaspeak/networking/model/studybuddy/StudyBuddyDataResponse;", "", "words", "", "Lcom/lolaspeak/lolaspeak/networking/model/studybuddy/StudyBuddyWord;", "phrases", "Lcom/lolaspeak/lolaspeak/networking/model/studybuddy/StudyBuddyPhrase;", "<init>", "(Ljava/util/List;Ljava/util/List;)V", "getWords", "()Ljava/util/List;", "getPhrases", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class StudyBuddyDataResponse {
    private final List<StudyBuddyPhrase> phrases;
    private final List<StudyBuddyWord> words;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ StudyBuddyDataResponse copy$default(StudyBuddyDataResponse studyBuddyDataResponse, List list, List list2, int i, Object obj) {
        if ((i & 1) != 0) {
            list = studyBuddyDataResponse.words;
        }
        if ((i & 2) != 0) {
            list2 = studyBuddyDataResponse.phrases;
        }
        return studyBuddyDataResponse.copy(list, list2);
    }

    public final List<StudyBuddyWord> component1() {
        return this.words;
    }

    public final List<StudyBuddyPhrase> component2() {
        return this.phrases;
    }

    public final StudyBuddyDataResponse copy(List<StudyBuddyWord> words, List<StudyBuddyPhrase> phrases) {
        Intrinsics.checkNotNullParameter(words, "words");
        Intrinsics.checkNotNullParameter(phrases, "phrases");
        return new StudyBuddyDataResponse(words, phrases);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof StudyBuddyDataResponse)) {
            return false;
        }
        StudyBuddyDataResponse studyBuddyDataResponse = (StudyBuddyDataResponse) other;
        return Intrinsics.areEqual(this.words, studyBuddyDataResponse.words) && Intrinsics.areEqual(this.phrases, studyBuddyDataResponse.phrases);
    }

    public int hashCode() {
        return (this.words.hashCode() * 31) + this.phrases.hashCode();
    }

    public String toString() {
        return "StudyBuddyDataResponse(words=" + this.words + ", phrases=" + this.phrases + ")";
    }

    public StudyBuddyDataResponse(List<StudyBuddyWord> words, List<StudyBuddyPhrase> phrases) {
        Intrinsics.checkNotNullParameter(words, "words");
        Intrinsics.checkNotNullParameter(phrases, "phrases");
        this.words = words;
        this.phrases = phrases;
    }

    public final List<StudyBuddyWord> getWords() {
        return this.words;
    }

    public final List<StudyBuddyPhrase> getPhrases() {
        return this.phrases;
    }
}
