package com.lolaspeak.lolaspeak.networking.model.studybuddy;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: StudyBuddyVoiceOversResponse.kt */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u0019\u0010\n\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0001J\u0013\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u0012"}, d2 = {"Lcom/lolaspeak/lolaspeak/networking/model/studybuddy/StudyBuddyVoiceOversResponse;", "", "data", "", "Lcom/lolaspeak/lolaspeak/networking/model/studybuddy/StudyBuddyVoiceOver;", "<init>", "(Ljava/util/List;)V", "getData", "()Ljava/util/List;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class StudyBuddyVoiceOversResponse {
    private final List<StudyBuddyVoiceOver> data;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ StudyBuddyVoiceOversResponse copy$default(StudyBuddyVoiceOversResponse studyBuddyVoiceOversResponse, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            list = studyBuddyVoiceOversResponse.data;
        }
        return studyBuddyVoiceOversResponse.copy(list);
    }

    public final List<StudyBuddyVoiceOver> component1() {
        return this.data;
    }

    public final StudyBuddyVoiceOversResponse copy(List<StudyBuddyVoiceOver> data) {
        Intrinsics.checkNotNullParameter(data, "data");
        return new StudyBuddyVoiceOversResponse(data);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof StudyBuddyVoiceOversResponse) && Intrinsics.areEqual(this.data, ((StudyBuddyVoiceOversResponse) other).data);
    }

    public int hashCode() {
        return this.data.hashCode();
    }

    public String toString() {
        return "StudyBuddyVoiceOversResponse(data=" + this.data + ")";
    }

    public StudyBuddyVoiceOversResponse(List<StudyBuddyVoiceOver> data) {
        Intrinsics.checkNotNullParameter(data, "data");
        this.data = data;
    }

    public final List<StudyBuddyVoiceOver> getData() {
        return this.data;
    }
}
