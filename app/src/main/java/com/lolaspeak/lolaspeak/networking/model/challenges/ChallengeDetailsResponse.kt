package com.lolaspeak.lolaspeak.networking.model.challenges;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.google.gson.annotations.SerializedName;
import com.lolaspeak.lolaspeak.networking.model.pronunciation.TranscriptionElement;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ChallengeDetailsResponse.kt */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001a\b\u0086\b\u0018\u00002\u00020\u0001BO\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\t\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000b\u0012\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000e0\u000b¢\u0006\u0004\b\u000f\u0010\u0010J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0006HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0003HÆ\u0003J\t\u0010 \u001a\u00020\tHÆ\u0003J\u000f\u0010!\u001a\b\u0012\u0004\u0012\u00020\f0\u000bHÆ\u0003J\u000f\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u000e0\u000bHÆ\u0003J_\u0010#\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\t2\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\u000e\b\u0002\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000e0\u000bHÆ\u0001J\u0013\u0010$\u001a\u00020\t2\b\u0010%\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010&\u001a\u00020\u0006HÖ\u0001J\t\u0010'\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0012R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0012R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u001c\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000b8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u001c\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000e0\u000b8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001a¨\u0006("}, d2 = {"Lcom/lolaspeak/lolaspeak/networking/model/challenges/ChallengeDetailsResponse;", "", "cover", "", "description", "id", "", "name", "started", "", "chats", "", "Lcom/lolaspeak/lolaspeak/networking/model/challenges/ChallengeDetailsItem;", "transcriptionElements", "Lcom/lolaspeak/lolaspeak/networking/model/pronunciation/TranscriptionElement;", "<init>", "(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;ZLjava/util/List;Ljava/util/List;)V", "getCover", "()Ljava/lang/String;", "getDescription", "getId", "()I", "getName", "getStarted", "()Z", "getChats", "()Ljava/util/List;", "getTranscriptionElements", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "other", "hashCode", "toString", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class ChallengeDetailsResponse {

    @SerializedName("challenge_chat_ordering")
    private final List<ChallengeDetailsItem> chats;
    private final String cover;
    private final String description;
    private final int id;
    private final String name;
    private final boolean started;

    @SerializedName("transcription_elements")
    private final List<TranscriptionElement> transcriptionElements;

    public static /* synthetic */ ChallengeDetailsResponse copy$default(ChallengeDetailsResponse challengeDetailsResponse, String str, String str2, int i, String str3, boolean z, List list, List list2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = challengeDetailsResponse.cover;
        }
        if ((i2 & 2) != 0) {
            str2 = challengeDetailsResponse.description;
        }
        if ((i2 & 4) != 0) {
            i = challengeDetailsResponse.id;
        }
        if ((i2 & 8) != 0) {
            str3 = challengeDetailsResponse.name;
        }
        if ((i2 & 16) != 0) {
            z = challengeDetailsResponse.started;
        }
        if ((i2 & 32) != 0) {
            list = challengeDetailsResponse.chats;
        }
        if ((i2 & 64) != 0) {
            list2 = challengeDetailsResponse.transcriptionElements;
        }
        List list3 = list;
        List list4 = list2;
        boolean z2 = z;
        int i3 = i;
        return challengeDetailsResponse.copy(str, str2, i3, str3, z2, list3, list4);
    }

    /* renamed from: component1, reason: from getter */
    public final String getCover() {
        return this.cover;
    }

    /* renamed from: component2, reason: from getter */
    public final String getDescription() {
        return this.description;
    }

    /* renamed from: component3, reason: from getter */
    public final int getId() {
        return this.id;
    }

    /* renamed from: component4, reason: from getter */
    public final String getName() {
        return this.name;
    }

    /* renamed from: component5, reason: from getter */
    public final boolean getStarted() {
        return this.started;
    }

    public final List<ChallengeDetailsItem> component6() {
        return this.chats;
    }

    public final List<TranscriptionElement> component7() {
        return this.transcriptionElements;
    }

    public final ChallengeDetailsResponse copy(String cover, String description, int id, String name, boolean started, List<ChallengeDetailsItem> chats, List<TranscriptionElement> transcriptionElements) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(chats, "chats");
        Intrinsics.checkNotNullParameter(transcriptionElements, "transcriptionElements");
        return new ChallengeDetailsResponse(cover, description, id, name, started, chats, transcriptionElements);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ChallengeDetailsResponse)) {
            return false;
        }
        ChallengeDetailsResponse challengeDetailsResponse = (ChallengeDetailsResponse) other;
        return Intrinsics.areEqual(this.cover, challengeDetailsResponse.cover) && Intrinsics.areEqual(this.description, challengeDetailsResponse.description) && this.id == challengeDetailsResponse.id && Intrinsics.areEqual(this.name, challengeDetailsResponse.name) && this.started == challengeDetailsResponse.started && Intrinsics.areEqual(this.chats, challengeDetailsResponse.chats) && Intrinsics.areEqual(this.transcriptionElements, challengeDetailsResponse.transcriptionElements);
    }

    public int hashCode() {
        String str = this.cover;
        int hashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.description;
        return ((((((((((hashCode + (str2 != null ? str2.hashCode() : 0)) * 31) + Integer.hashCode(this.id)) * 31) + this.name.hashCode()) * 31) + Boolean.hashCode(this.started)) * 31) + this.chats.hashCode()) * 31) + this.transcriptionElements.hashCode();
    }

    public String toString() {
        return "ChallengeDetailsResponse(cover=" + this.cover + ", description=" + this.description + ", id=" + this.id + ", name=" + this.name + ", started=" + this.started + ", chats=" + this.chats + ", transcriptionElements=" + this.transcriptionElements + ")";
    }

    public ChallengeDetailsResponse(String str, String str2, int i, String name, boolean z, List<ChallengeDetailsItem> chats, List<TranscriptionElement> transcriptionElements) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(chats, "chats");
        Intrinsics.checkNotNullParameter(transcriptionElements, "transcriptionElements");
        this.cover = str;
        this.description = str2;
        this.id = i;
        this.name = name;
        this.started = z;
        this.chats = chats;
        this.transcriptionElements = transcriptionElements;
    }

    public final String getCover() {
        return this.cover;
    }

    public final String getDescription() {
        return this.description;
    }

    public final int getId() {
        return this.id;
    }

    public final String getName() {
        return this.name;
    }

    public final boolean getStarted() {
        return this.started;
    }

    public final List<ChallengeDetailsItem> getChats() {
        return this.chats;
    }

    public final List<TranscriptionElement> getTranscriptionElements() {
        return this.transcriptionElements;
    }
}
