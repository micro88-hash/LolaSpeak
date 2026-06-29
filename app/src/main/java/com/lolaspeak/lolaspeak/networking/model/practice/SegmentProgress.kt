package com.lolaspeak.lolaspeak.networking.model.practice;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.facebook.share.internal.ShareInternalUtility;
import com.google.gson.annotations.SerializedName;
import com.mixpanel.android.util.MPConstants;
import io.sentry.rrweb.RRWebVideoEvent;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: EpisodeProgressRequest.kt */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0004\b\u0086\b\u0018\u0000 '2\u00020\u0001:\u0001'B)\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nB\u0011\b\u0016\u0012\u0006\u0010\u000b\u001a\u00020\f¢\u0006\u0004\b\t\u0010\rJ\u0018\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\u001a\u001a\u00020\u0003H\u0016J\b\u0010\u001b\u001a\u00020\u0003H\u0016J\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001f\u001a\u00020\bHÆ\u0003J3\u0010 \u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\bHÆ\u0001J\u0013\u0010!\u001a\u00020\"2\b\u0010#\u001a\u0004\u0018\u00010$HÖ\u0003J\t\u0010%\u001a\u00020\u0003HÖ\u0001J\t\u0010&\u001a\u00020\u0005HÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\u001e\u0010\u0006\u001a\u00020\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0011\"\u0004\b\u0015\u0010\u0013R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017¨\u0006("}, d2 = {"Lcom/lolaspeak/lolaspeak/networking/model/practice/SegmentProgress;", "Landroid/os/Parcelable;", "segment_id", "", "staging", "", "recognizedText", "quality", "", "<init>", "(ILjava/lang/String;Ljava/lang/String;F)V", "parcel", "Landroid/os/Parcel;", "(Landroid/os/Parcel;)V", "getSegmentId", "()I", "getFile", "()Ljava/lang/String;", "setFile", "(Ljava/lang/String;)V", "getRecognizedText", "setRecognizedText", "getQuality", "()F", "writeToParcel", "", "flags", "describeContents", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "", "hashCode", "toString", "CREATOR", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class SegmentProgress implements Parcelable {

    /* renamed from: CREATOR, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private String file;
    private final float quality;

    @SerializedName("recognized_text")
    private String recognizedText;

    @SerializedName("segment_id")
    private final int segmentId;

    public static /* synthetic */ SegmentProgress copy$default(SegmentProgress segmentProgress, int i, String str, String str2, float f, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = segmentProgress.segmentId;
        }
        if ((i2 & 2) != 0) {
            str = segmentProgress.file;
        }
        if ((i2 & 4) != 0) {
            str2 = segmentProgress.recognizedText;
        }
        if ((i2 & 8) != 0) {
            f = segmentProgress.quality;
        }
        return segmentProgress.copy(i, str, str2, f);
    }

    /* renamed from: component1, reason: from getter */
    public final int getSegmentId() {
        return this.segmentId;
    }

    /* renamed from: component2, reason: from getter */
    public final String getFile() {
        return this.file;
    }

    /* renamed from: component3, reason: from getter */
    public final String getRecognizedText() {
        return this.recognizedText;
    }

    /* renamed from: component4, reason: from getter */
    public final float getQuality() {
        return this.quality;
    }

    public final SegmentProgress copy(int segmentId, String file, String recognizedText, float quality) {
        Intrinsics.checkNotNullParameter(recognizedText, "recognizedText");
        return new SegmentProgress(segmentId, file, recognizedText, quality);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SegmentProgress)) {
            return false;
        }
        SegmentProgress segmentProgress = (SegmentProgress) other;
        return this.segmentId == segmentProgress.segmentId && Intrinsics.areEqual(this.file, segmentProgress.file) && Intrinsics.areEqual(this.recognizedText, segmentProgress.recognizedText) && Float.compare(this.quality, segmentProgress.quality) == 0;
    }

    public int hashCode() {
        int hashCode = Integer.hashCode(this.segmentId) * 31;
        String str = this.file;
        return ((((hashCode + (str == null ? 0 : str.hashCode())) * 31) + this.recognizedText.hashCode()) * 31) + Float.hashCode(this.quality);
    }

    public String toString() {
        return "SegmentProgress(segmentId=" + this.segmentId + ", file=" + this.file + ", recognizedText=" + this.recognizedText + ", quality=" + this.quality + ")";
    }

    public SegmentProgress(int i, String str, String recognizedText, float f) {
        Intrinsics.checkNotNullParameter(recognizedText, "recognizedText");
        this.segmentId = i;
        this.file = str;
        this.recognizedText = recognizedText;
        this.quality = f;
    }

    public final int getSegmentId() {
        return this.segmentId;
    }

    public final String getFile() {
        return this.file;
    }

    public final void setFile(String str) {
        this.file = str;
    }

    public final String getRecognizedText() {
        return this.recognizedText;
    }

    public final void setRecognizedText(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.recognizedText = str;
    }

    public final float getQuality() {
        return this.quality;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public SegmentProgress(android.os.Parcel r4) {
        /*
            r3 = this;
            java.lang.String r0 = "parcel"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
            int r0 = r4.readInt()
            java.lang.String r1 = r4.readString()
            java.lang.String r2 = r4.readString()
            if (r2 != 0) goto L15
            java.lang.String r2 = ""
        L15:
            float r4 = r4.readFloat()
            r3.<init>(r0, r1, r2, r4)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.networking.model.practice.SegmentProgress.<init>(android.os.Parcel):void");
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int flags) {
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        parcel.writeInt(this.segmentId);
        parcel.writeString(this.file);
        parcel.writeString(this.recognizedText);
        parcel.writeFloat(this.quality);
    }

    /* compiled from: EpisodeProgressRequest.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0007H\u0016J\u001d\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0016¢\u0006\u0002\u0010\f¨\u0006\r"}, d2 = {"Lcom/lolaspeak/lolaspeak/networking/model/practice/SegmentProgress$CREATOR;", "Landroid/os/Parcelable$Creator;", "Lcom/lolaspeak/lolaspeak/networking/model/practice/SegmentProgress;", "<init>", "()V", "createFromParcel", "parcel", "Landroid/os/Parcel;", "newArray", "", "size", "", "(I)[Lcom/lolaspeak/lolaspeak/networking/model/practice/SegmentProgress;", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.lolaspeak.lolaspeak.networking.model.practice.SegmentProgress$CREATOR, reason: from kotlin metadata */
    public static final class Companion implements Parcelable.Creator<SegmentProgress> {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public SegmentProgress createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new SegmentProgress(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public SegmentProgress[] newArray(int size) {
            return new SegmentProgress[size];
        }
    }
}
