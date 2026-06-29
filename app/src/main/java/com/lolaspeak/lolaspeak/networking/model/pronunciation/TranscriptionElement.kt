package com.lolaspeak.lolaspeak.networking.model.pronunciation;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.media3.common.MimeTypes;
import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.google.gson.annotations.SerializedName;
import com.mixpanel.android.util.MPConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: TranscriptionElement.kt */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0004\b\u0086\b\u0018\u0000 (2\u00020\u0001:\u0001(B=\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\n\u0010\u000bB\u0011\b\u0016\u0012\u0006\u0010\f\u001a\u00020\r¢\u0006\u0004\b\n\u0010\u000eJ\u0018\u0010\u0017\u001a\u00020\u00182\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u0019\u001a\u00020\u0006H\u0016J\b\u0010\u001a\u001a\u00020\u0006H\u0016J\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0006HÆ\u0003J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010 \u001a\u0004\u0018\u00010\u0003HÆ\u0003JK\u0010!\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\"\u001a\u00020#2\b\u0010$\u001a\u0004\u0018\u00010%HÖ\u0003J\t\u0010&\u001a\u00020\u0006HÖ\u0001J\t\u0010'\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010R\u0016\u0010\u0005\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0018\u0010\u0007\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0010R\u0018\u0010\b\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0010R\u0013\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0010¨\u0006)"}, d2 = {"Lcom/lolaspeak/lolaspeak/networking/model/pronunciation/TranscriptionElement;", "Landroid/os/Parcelable;", "symb", "", "audio", "watchVideoId", "", "watchVideoCover", "watchImageCover", "example", "<init>", "(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "parcel", "Landroid/os/Parcel;", "(Landroid/os/Parcel;)V", "getSymb", "()Ljava/lang/String;", "getAudio", "getWatchVideoId", "()I", "getWatchVideoCover", "getWatchImageCover", "getExample", "writeToParcel", "", "flags", "describeContents", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "", "hashCode", "toString", "CREATOR", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class TranscriptionElement implements Parcelable {

    /* renamed from: CREATOR, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final String audio;
    private final String example;
    private final String symb;

    @SerializedName("watch_image_cover")
    private final String watchImageCover;

    @SerializedName("watch_video_cover")
    private final String watchVideoCover;

    @SerializedName("watch_video_id")
    private final int watchVideoId;

    public static /* synthetic */ TranscriptionElement copy$default(TranscriptionElement transcriptionElement, String str, String str2, int i, String str3, String str4, String str5, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = transcriptionElement.symb;
        }
        if ((i2 & 2) != 0) {
            str2 = transcriptionElement.audio;
        }
        if ((i2 & 4) != 0) {
            i = transcriptionElement.watchVideoId;
        }
        if ((i2 & 8) != 0) {
            str3 = transcriptionElement.watchVideoCover;
        }
        if ((i2 & 16) != 0) {
            str4 = transcriptionElement.watchImageCover;
        }
        if ((i2 & 32) != 0) {
            str5 = transcriptionElement.example;
        }
        String str6 = str4;
        String str7 = str5;
        return transcriptionElement.copy(str, str2, i, str3, str6, str7);
    }

    /* renamed from: component1, reason: from getter */
    public final String getSymb() {
        return this.symb;
    }

    /* renamed from: component2, reason: from getter */
    public final String getAudio() {
        return this.audio;
    }

    /* renamed from: component3, reason: from getter */
    public final int getWatchVideoId() {
        return this.watchVideoId;
    }

    /* renamed from: component4, reason: from getter */
    public final String getWatchVideoCover() {
        return this.watchVideoCover;
    }

    /* renamed from: component5, reason: from getter */
    public final String getWatchImageCover() {
        return this.watchImageCover;
    }

    /* renamed from: component6, reason: from getter */
    public final String getExample() {
        return this.example;
    }

    public final TranscriptionElement copy(String symb, String audio, int watchVideoId, String watchVideoCover, String watchImageCover, String example) {
        Intrinsics.checkNotNullParameter(symb, "symb");
        Intrinsics.checkNotNullParameter(audio, "audio");
        return new TranscriptionElement(symb, audio, watchVideoId, watchVideoCover, watchImageCover, example);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TranscriptionElement)) {
            return false;
        }
        TranscriptionElement transcriptionElement = (TranscriptionElement) other;
        return Intrinsics.areEqual(this.symb, transcriptionElement.symb) && Intrinsics.areEqual(this.audio, transcriptionElement.audio) && this.watchVideoId == transcriptionElement.watchVideoId && Intrinsics.areEqual(this.watchVideoCover, transcriptionElement.watchVideoCover) && Intrinsics.areEqual(this.watchImageCover, transcriptionElement.watchImageCover) && Intrinsics.areEqual(this.example, transcriptionElement.example);
    }

    public int hashCode() {
        int hashCode = ((((this.symb.hashCode() * 31) + this.audio.hashCode()) * 31) + Integer.hashCode(this.watchVideoId)) * 31;
        String str = this.watchVideoCover;
        int hashCode2 = (hashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.watchImageCover;
        int hashCode3 = (hashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.example;
        return hashCode3 + (str3 != null ? str3.hashCode() : 0);
    }

    public String toString() {
        return "TranscriptionElement(symb=" + this.symb + ", audio=" + this.audio + ", watchVideoId=" + this.watchVideoId + ", watchVideoCover=" + this.watchVideoCover + ", watchImageCover=" + this.watchImageCover + ", example=" + this.example + ")";
    }

    public TranscriptionElement(String symb, String audio, int i, String str, String str2, String str3) {
        Intrinsics.checkNotNullParameter(symb, "symb");
        Intrinsics.checkNotNullParameter(audio, "audio");
        this.symb = symb;
        this.audio = audio;
        this.watchVideoId = i;
        this.watchVideoCover = str;
        this.watchImageCover = str2;
        this.example = str3;
    }

    public final String getSymb() {
        return this.symb;
    }

    public final String getAudio() {
        return this.audio;
    }

    public final int getWatchVideoId() {
        return this.watchVideoId;
    }

    public final String getWatchVideoCover() {
        return this.watchVideoCover;
    }

    public final String getWatchImageCover() {
        return this.watchImageCover;
    }

    public final String getExample() {
        return this.example;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public TranscriptionElement(android.os.Parcel r10) {
        /*
            r9 = this;
            java.lang.String r0 = "parcel"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r0)
            java.lang.String r0 = r10.readString()
            java.lang.String r1 = ""
            if (r0 != 0) goto Lf
            r3 = r1
            goto L10
        Lf:
            r3 = r0
        L10:
            java.lang.String r0 = r10.readString()
            if (r0 != 0) goto L18
            r4 = r1
            goto L19
        L18:
            r4 = r0
        L19:
            int r5 = r10.readInt()
            java.lang.String r6 = r10.readString()
            java.lang.String r7 = r10.readString()
            java.lang.String r8 = r10.readString()
            r2 = r9
            r2.<init>(r3, r4, r5, r6, r7, r8)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.networking.model.pronunciation.TranscriptionElement.<init>(android.os.Parcel):void");
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int flags) {
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        parcel.writeString(this.symb);
        parcel.writeString(this.audio);
        parcel.writeInt(this.watchVideoId);
        parcel.writeString(this.watchVideoCover);
        parcel.writeString(this.watchImageCover);
        parcel.writeString(this.example);
    }

    /* compiled from: TranscriptionElement.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0007H\u0016J\u001d\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0016¢\u0006\u0002\u0010\f¨\u0006\r"}, d2 = {"Lcom/lolaspeak/lolaspeak/networking/model/pronunciation/TranscriptionElement$CREATOR;", "Landroid/os/Parcelable$Creator;", "Lcom/lolaspeak/lolaspeak/networking/model/pronunciation/TranscriptionElement;", "<init>", "()V", "createFromParcel", "parcel", "Landroid/os/Parcel;", "newArray", "", "size", "", "(I)[Lcom/lolaspeak/lolaspeak/networking/model/pronunciation/TranscriptionElement;", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.lolaspeak.lolaspeak.networking.model.pronunciation.TranscriptionElement$CREATOR, reason: from kotlin metadata */
    public static final class Companion implements Parcelable.Creator<TranscriptionElement> {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public TranscriptionElement createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new TranscriptionElement(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public TranscriptionElement[] newArray(int size) {
            return new TranscriptionElement[size];
        }
    }
}
