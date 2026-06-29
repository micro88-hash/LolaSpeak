package com.lolaspeak.lolaspeak.networking.model.speak;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: SpeakResponse.kt */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BG\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u0003\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\n0\u0003\u0012\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\f0\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0006HÆ\u0003J\u000f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\b0\u0003HÆ\u0003J\u000f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\n0\u0003HÆ\u0003J\u000f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\f0\u0003HÆ\u0003JS\u0010\u001b\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u00032\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\n0\u00032\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\f0\u0003HÆ\u0001J\u0013\u0010\u001c\u001a\u00020\u001d2\b\u0010\u001e\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001f\u001a\u00020 HÖ\u0001J\t\u0010!\u001a\u00020\fHÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0016\u0010\u0005\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0010R\u0017\u0010\t\u001a\b\u0012\u0004\u0012\u00020\n0\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0010R\u0017\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\f0\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0010¨\u0006\""}, d2 = {"Lcom/lolaspeak/lolaspeak/networking/model/speak/SpeakResponse;", "", "courses", "", "Lcom/lolaspeak/lolaspeak/networking/model/speak/Course;", "freeSpeaking", "Lcom/lolaspeak/lolaspeak/networking/model/speak/FreeSpeakingData;", "pronunciation", "Lcom/lolaspeak/lolaspeak/networking/model/speak/PhrasePack;", "chats", "Lcom/lolaspeak/lolaspeak/networking/model/speak/SpeakReadingChat;", "position", "", "<init>", "(Ljava/util/List;Lcom/lolaspeak/lolaspeak/networking/model/speak/FreeSpeakingData;Ljava/util/List;Ljava/util/List;Ljava/util/List;)V", "getCourses", "()Ljava/util/List;", "getFreeSpeaking", "()Lcom/lolaspeak/lolaspeak/networking/model/speak/FreeSpeakingData;", "getPronunciation", "getChats", "getPosition", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "", "toString", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class SpeakResponse {
    private final List<SpeakReadingChat> chats;
    private final List<Course> courses;

    @SerializedName("free_speaking")
    private final FreeSpeakingData freeSpeaking;
    private final List<String> position;
    private final List<PhrasePack> pronunciation;

    public static /* synthetic */ SpeakResponse copy$default(SpeakResponse speakResponse, List list, FreeSpeakingData freeSpeakingData, List list2, List list3, List list4, int i, Object obj) {
        if ((i & 1) != 0) {
            list = speakResponse.courses;
        }
        if ((i & 2) != 0) {
            freeSpeakingData = speakResponse.freeSpeaking;
        }
        if ((i & 4) != 0) {
            list2 = speakResponse.pronunciation;
        }
        if ((i & 8) != 0) {
            list3 = speakResponse.chats;
        }
        if ((i & 16) != 0) {
            list4 = speakResponse.position;
        }
        List list5 = list4;
        List list6 = list2;
        return speakResponse.copy(list, freeSpeakingData, list6, list3, list5);
    }

    public final List<Course> component1() {
        return this.courses;
    }

    /* renamed from: component2, reason: from getter */
    public final FreeSpeakingData getFreeSpeaking() {
        return this.freeSpeaking;
    }

    public final List<PhrasePack> component3() {
        return this.pronunciation;
    }

    public final List<SpeakReadingChat> component4() {
        return this.chats;
    }

    public final List<String> component5() {
        return this.position;
    }

    public final SpeakResponse copy(List<Course> courses, FreeSpeakingData freeSpeaking, List<PhrasePack> pronunciation, List<SpeakReadingChat> chats, List<String> position) {
        Intrinsics.checkNotNullParameter(courses, "courses");
        Intrinsics.checkNotNullParameter(freeSpeaking, "freeSpeaking");
        Intrinsics.checkNotNullParameter(pronunciation, "pronunciation");
        Intrinsics.checkNotNullParameter(chats, "chats");
        Intrinsics.checkNotNullParameter(position, "position");
        return new SpeakResponse(courses, freeSpeaking, pronunciation, chats, position);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SpeakResponse)) {
            return false;
        }
        SpeakResponse speakResponse = (SpeakResponse) other;
        return Intrinsics.areEqual(this.courses, speakResponse.courses) && Intrinsics.areEqual(this.freeSpeaking, speakResponse.freeSpeaking) && Intrinsics.areEqual(this.pronunciation, speakResponse.pronunciation) && Intrinsics.areEqual(this.chats, speakResponse.chats) && Intrinsics.areEqual(this.position, speakResponse.position);
    }

    public int hashCode() {
        return (((((((this.courses.hashCode() * 31) + this.freeSpeaking.hashCode()) * 31) + this.pronunciation.hashCode()) * 31) + this.chats.hashCode()) * 31) + this.position.hashCode();
    }

    public String toString() {
        return "SpeakResponse(courses=" + this.courses + ", freeSpeaking=" + this.freeSpeaking + ", pronunciation=" + this.pronunciation + ", chats=" + this.chats + ", position=" + this.position + ")";
    }

    public SpeakResponse(List<Course> courses, FreeSpeakingData freeSpeaking, List<PhrasePack> pronunciation, List<SpeakReadingChat> chats, List<String> position) {
        Intrinsics.checkNotNullParameter(courses, "courses");
        Intrinsics.checkNotNullParameter(freeSpeaking, "freeSpeaking");
        Intrinsics.checkNotNullParameter(pronunciation, "pronunciation");
        Intrinsics.checkNotNullParameter(chats, "chats");
        Intrinsics.checkNotNullParameter(position, "position");
        this.courses = courses;
        this.freeSpeaking = freeSpeaking;
        this.pronunciation = pronunciation;
        this.chats = chats;
        this.position = position;
    }

    public final List<Course> getCourses() {
        return this.courses;
    }

    public final FreeSpeakingData getFreeSpeaking() {
        return this.freeSpeaking;
    }

    public final List<PhrasePack> getPronunciation() {
        return this.pronunciation;
    }

    public final List<SpeakReadingChat> getChats() {
        return this.chats;
    }

    public final List<String> getPosition() {
        return this.position;
    }
}
