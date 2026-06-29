package com.lolaspeak.lolaspeak.networking.model.studybuddy;

import androidx.media3.common.MimeTypes;
import com.facebook.appevents.iap.InAppPurchaseConstants;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: StudyBuddyPhrase.kt */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B5\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00030\n¢\u0006\u0004\b\u000b\u0010\fJ\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0019\u001a\u00020\bHÆ\u0003J\u000f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00030\nHÆ\u0003JA\u0010\u001b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\b2\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00030\nHÆ\u0001J\u0013\u0010\u001c\u001a\u00020\u001d2\b\u0010\u001e\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001f\u001a\u00020\u0003HÖ\u0001J\t\u0010 \u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0017\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00030\n¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015¨\u0006!"}, d2 = {"Lcom/lolaspeak/lolaspeak/networking/model/studybuddy/StudyBuddyPhrase;", "", "id", "", "text", "", "audio", "localized", "Lcom/lolaspeak/lolaspeak/networking/model/studybuddy/StudyBuddyLocalized;", "words", "", "<init>", "(ILjava/lang/String;Ljava/lang/String;Lcom/lolaspeak/lolaspeak/networking/model/studybuddy/StudyBuddyLocalized;Ljava/util/List;)V", "getId", "()I", "getText", "()Ljava/lang/String;", "getAudio", "getLocalized", "()Lcom/lolaspeak/lolaspeak/networking/model/studybuddy/StudyBuddyLocalized;", "getWords", "()Ljava/util/List;", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "toString", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class StudyBuddyPhrase {
    private final String audio;
    private final int id;
    private final StudyBuddyLocalized localized;
    private final String text;
    private final List<Integer> words;

    public static /* synthetic */ StudyBuddyPhrase copy$default(StudyBuddyPhrase studyBuddyPhrase, int i, String str, String str2, StudyBuddyLocalized studyBuddyLocalized, List list, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = studyBuddyPhrase.id;
        }
        if ((i2 & 2) != 0) {
            str = studyBuddyPhrase.text;
        }
        if ((i2 & 4) != 0) {
            str2 = studyBuddyPhrase.audio;
        }
        if ((i2 & 8) != 0) {
            studyBuddyLocalized = studyBuddyPhrase.localized;
        }
        if ((i2 & 16) != 0) {
            list = studyBuddyPhrase.words;
        }
        List list2 = list;
        String str3 = str2;
        return studyBuddyPhrase.copy(i, str, str3, studyBuddyLocalized, list2);
    }

    /* renamed from: component1, reason: from getter */
    public final int getId() {
        return this.id;
    }

    /* renamed from: component2, reason: from getter */
    public final String getText() {
        return this.text;
    }

    /* renamed from: component3, reason: from getter */
    public final String getAudio() {
        return this.audio;
    }

    /* renamed from: component4, reason: from getter */
    public final StudyBuddyLocalized getLocalized() {
        return this.localized;
    }

    public final List<Integer> component5() {
        return this.words;
    }

    public final StudyBuddyPhrase copy(int id, String text, String audio, StudyBuddyLocalized localized, List<Integer> words) {
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(audio, "audio");
        Intrinsics.checkNotNullParameter(localized, "localized");
        Intrinsics.checkNotNullParameter(words, "words");
        return new StudyBuddyPhrase(id, text, audio, localized, words);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof StudyBuddyPhrase)) {
            return false;
        }
        StudyBuddyPhrase studyBuddyPhrase = (StudyBuddyPhrase) other;
        return this.id == studyBuddyPhrase.id && Intrinsics.areEqual(this.text, studyBuddyPhrase.text) && Intrinsics.areEqual(this.audio, studyBuddyPhrase.audio) && Intrinsics.areEqual(this.localized, studyBuddyPhrase.localized) && Intrinsics.areEqual(this.words, studyBuddyPhrase.words);
    }

    public int hashCode() {
        return (((((((Integer.hashCode(this.id) * 31) + this.text.hashCode()) * 31) + this.audio.hashCode()) * 31) + this.localized.hashCode()) * 31) + this.words.hashCode();
    }

    public String toString() {
        return "StudyBuddyPhrase(id=" + this.id + ", text=" + this.text + ", audio=" + this.audio + ", localized=" + this.localized + ", words=" + this.words + ")";
    }

    public StudyBuddyPhrase(int i, String text, String audio, StudyBuddyLocalized localized, List<Integer> words) {
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(audio, "audio");
        Intrinsics.checkNotNullParameter(localized, "localized");
        Intrinsics.checkNotNullParameter(words, "words");
        this.id = i;
        this.text = text;
        this.audio = audio;
        this.localized = localized;
        this.words = words;
    }

    public final int getId() {
        return this.id;
    }

    public final String getText() {
        return this.text;
    }

    public final String getAudio() {
        return this.audio;
    }

    public final StudyBuddyLocalized getLocalized() {
        return this.localized;
    }

    public final List<Integer> getWords() {
        return this.words;
    }
}
