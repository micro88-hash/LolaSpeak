package com.lolaspeak.lolaspeak.networking.model.studybuddy;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: StudyBuddySynonym.kt */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\bHÆ\u0003J3\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\bHÆ\u0001J\u0013\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001a\u001a\u00020\u0003HÖ\u0001J\t\u0010\u001b\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0016\u0010\u0006\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u001c"}, d2 = {"Lcom/lolaspeak/lolaspeak/networking/model/studybuddy/StudyBuddySynonym;", "", "id", "", "word", "", "voiceOver", "localized", "Lcom/lolaspeak/lolaspeak/networking/model/studybuddy/StudyBuddyLocalized;", "<init>", "(ILjava/lang/String;Ljava/lang/String;Lcom/lolaspeak/lolaspeak/networking/model/studybuddy/StudyBuddyLocalized;)V", "getId", "()I", "getWord", "()Ljava/lang/String;", "getVoiceOver", "getLocalized", "()Lcom/lolaspeak/lolaspeak/networking/model/studybuddy/StudyBuddyLocalized;", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "toString", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class StudyBuddySynonym {
    private final int id;
    private final StudyBuddyLocalized localized;

    @SerializedName("voice_over")
    private final String voiceOver;
    private final String word;

    public static /* synthetic */ StudyBuddySynonym copy$default(StudyBuddySynonym studyBuddySynonym, int i, String str, String str2, StudyBuddyLocalized studyBuddyLocalized, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = studyBuddySynonym.id;
        }
        if ((i2 & 2) != 0) {
            str = studyBuddySynonym.word;
        }
        if ((i2 & 4) != 0) {
            str2 = studyBuddySynonym.voiceOver;
        }
        if ((i2 & 8) != 0) {
            studyBuddyLocalized = studyBuddySynonym.localized;
        }
        return studyBuddySynonym.copy(i, str, str2, studyBuddyLocalized);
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

    public final StudyBuddySynonym copy(int id, String word, String voiceOver, StudyBuddyLocalized localized) {
        Intrinsics.checkNotNullParameter(word, "word");
        Intrinsics.checkNotNullParameter(voiceOver, "voiceOver");
        return new StudyBuddySynonym(id, word, voiceOver, localized);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof StudyBuddySynonym)) {
            return false;
        }
        StudyBuddySynonym studyBuddySynonym = (StudyBuddySynonym) other;
        return this.id == studyBuddySynonym.id && Intrinsics.areEqual(this.word, studyBuddySynonym.word) && Intrinsics.areEqual(this.voiceOver, studyBuddySynonym.voiceOver) && Intrinsics.areEqual(this.localized, studyBuddySynonym.localized);
    }

    public int hashCode() {
        int hashCode = ((((Integer.hashCode(this.id) * 31) + this.word.hashCode()) * 31) + this.voiceOver.hashCode()) * 31;
        StudyBuddyLocalized studyBuddyLocalized = this.localized;
        return hashCode + (studyBuddyLocalized == null ? 0 : studyBuddyLocalized.hashCode());
    }

    public String toString() {
        return "StudyBuddySynonym(id=" + this.id + ", word=" + this.word + ", voiceOver=" + this.voiceOver + ", localized=" + this.localized + ")";
    }

    public StudyBuddySynonym(int i, String word, String voiceOver, StudyBuddyLocalized studyBuddyLocalized) {
        Intrinsics.checkNotNullParameter(word, "word");
        Intrinsics.checkNotNullParameter(voiceOver, "voiceOver");
        this.id = i;
        this.word = word;
        this.voiceOver = voiceOver;
        this.localized = studyBuddyLocalized;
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
}
