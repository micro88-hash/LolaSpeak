package com.lolaspeak.lolaspeak.networking.model.studybuddy;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: StudyBuddyWord.kt */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0019\b\u0086\b\u0018\u00002\u00020\u0001B=\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n\u0012\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\f¢\u0006\u0004\b\u000e\u0010\u000fJ\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001e\u001a\u00020\bHÆ\u0003J\t\u0010\u001f\u001a\u00020\nHÆ\u0003J\u000f\u0010 \u001a\b\u0012\u0004\u0012\u00020\r0\fHÆ\u0003JK\u0010!\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\n2\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\fHÆ\u0001J\u0013\u0010\"\u001a\u00020\n2\b\u0010#\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010$\u001a\u00020\u0003HÖ\u0001J\t\u0010%\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0016\u0010\u0006\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0013R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0016\u0010\t\u001a\u00020\n8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0017\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\f¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001a¨\u0006&"}, d2 = {"Lcom/lolaspeak/lolaspeak/networking/model/studybuddy/StudyBuddyWord;", "", "id", "", "word", "", "voiceOver", "localized", "Lcom/lolaspeak/lolaspeak/networking/model/studybuddy/StudyBuddyLocalized;", "fromProgress", "", "synonyms", "", "Lcom/lolaspeak/lolaspeak/networking/model/studybuddy/StudyBuddySynonym;", "<init>", "(ILjava/lang/String;Ljava/lang/String;Lcom/lolaspeak/lolaspeak/networking/model/studybuddy/StudyBuddyLocalized;ZLjava/util/List;)V", "getId", "()I", "getWord", "()Ljava/lang/String;", "getVoiceOver", "getLocalized", "()Lcom/lolaspeak/lolaspeak/networking/model/studybuddy/StudyBuddyLocalized;", "getFromProgress", "()Z", "getSynonyms", "()Ljava/util/List;", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "other", "hashCode", "toString", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class StudyBuddyWord {

    @SerializedName("from_progress")
    private final boolean fromProgress;
    private final int id;
    private final StudyBuddyLocalized localized;
    private final List<StudyBuddySynonym> synonyms;

    @SerializedName("voice_over")
    private final String voiceOver;
    private final String word;

    public static /* synthetic */ StudyBuddyWord copy$default(StudyBuddyWord studyBuddyWord, int i, String str, String str2, StudyBuddyLocalized studyBuddyLocalized, boolean z, List list, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = studyBuddyWord.id;
        }
        if ((i2 & 2) != 0) {
            str = studyBuddyWord.word;
        }
        if ((i2 & 4) != 0) {
            str2 = studyBuddyWord.voiceOver;
        }
        if ((i2 & 8) != 0) {
            studyBuddyLocalized = studyBuddyWord.localized;
        }
        if ((i2 & 16) != 0) {
            z = studyBuddyWord.fromProgress;
        }
        if ((i2 & 32) != 0) {
            list = studyBuddyWord.synonyms;
        }
        boolean z2 = z;
        List list2 = list;
        return studyBuddyWord.copy(i, str, str2, studyBuddyLocalized, z2, list2);
    }

    /* renamed from: component1, reason: from getter */
    public final int getId() {
        return this.id;
    }

    /* renamed from: component2, reason: from getter */
    public final String getWord() {
        return this.word;
    }

    /* renamed from: component3, reason: from getter */
    public final String getVoiceOver() {
        return this.voiceOver;
    }

    /* renamed from: component4, reason: from getter */
    public final StudyBuddyLocalized getLocalized() {
        return this.localized;
    }

    /* renamed from: component5, reason: from getter */
    public final boolean getFromProgress() {
        return this.fromProgress;
    }

    public final List<StudyBuddySynonym> component6() {
        return this.synonyms;
    }

    public final StudyBuddyWord copy(int id, String word, String voiceOver, StudyBuddyLocalized localized, boolean fromProgress, List<StudyBuddySynonym> synonyms) {
        Intrinsics.checkNotNullParameter(word, "word");
        Intrinsics.checkNotNullParameter(voiceOver, "voiceOver");
        Intrinsics.checkNotNullParameter(localized, "localized");
        Intrinsics.checkNotNullParameter(synonyms, "synonyms");
        return new StudyBuddyWord(id, word, voiceOver, localized, fromProgress, synonyms);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof StudyBuddyWord)) {
            return false;
        }
        StudyBuddyWord studyBuddyWord = (StudyBuddyWord) other;
        return this.id == studyBuddyWord.id && Intrinsics.areEqual(this.word, studyBuddyWord.word) && Intrinsics.areEqual(this.voiceOver, studyBuddyWord.voiceOver) && Intrinsics.areEqual(this.localized, studyBuddyWord.localized) && this.fromProgress == studyBuddyWord.fromProgress && Intrinsics.areEqual(this.synonyms, studyBuddyWord.synonyms);
    }

    public int hashCode() {
        return (((((((((Integer.hashCode(this.id) * 31) + this.word.hashCode()) * 31) + this.voiceOver.hashCode()) * 31) + this.localized.hashCode()) * 31) + Boolean.hashCode(this.fromProgress)) * 31) + this.synonyms.hashCode();
    }

    public String toString() {
        return "StudyBuddyWord(id=" + this.id + ", word=" + this.word + ", voiceOver=" + this.voiceOver + ", localized=" + this.localized + ", fromProgress=" + this.fromProgress + ", synonyms=" + this.synonyms + ")";
    }

    public StudyBuddyWord(int i, String word, String voiceOver, StudyBuddyLocalized localized, boolean z, List<StudyBuddySynonym> synonyms) {
        Intrinsics.checkNotNullParameter(word, "word");
        Intrinsics.checkNotNullParameter(voiceOver, "voiceOver");
        Intrinsics.checkNotNullParameter(localized, "localized");
        Intrinsics.checkNotNullParameter(synonyms, "synonyms");
        this.id = i;
        this.word = word;
        this.voiceOver = voiceOver;
        this.localized = localized;
        this.fromProgress = z;
        this.synonyms = synonyms;
    }

    public final int getId() {
        return this.id;
    }

    public final String getWord() {
        return this.word;
    }

    public final String getVoiceOver() {
        return this.voiceOver;
    }

    public final StudyBuddyLocalized getLocalized() {
        return this.localized;
    }

    public final boolean getFromProgress() {
        return this.fromProgress;
    }

    public final List<StudyBuddySynonym> getSynonyms() {
        return this.synonyms;
    }
}
