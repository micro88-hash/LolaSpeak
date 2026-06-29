package com.lolaspeak.lolaspeak.networking.model.episodetips;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.google.gson.annotations.SerializedName;
import com.lolaspeak.lolaspeak.networking.model.tips.TipData;
import com.mixpanel.android.util.MPConstants;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: TipsData.kt */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0004\b\u0086\b\u0018\u0000 #2\u00020\u0001:\u0001#B)\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\t\u0010\nB\u0011\b\u0016\u0012\u0006\u0010\u000b\u001a\u00020\f¢\u0006\u0004\b\t\u0010\rJ\u0018\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\u0016\u001a\u00020\u0017H\u0016J\b\u0010\u0018\u001a\u00020\u0017H\u0016J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\bHÆ\u0003J1\u0010\u001c\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\bHÆ\u0001J\u0013\u0010\u001d\u001a\u00020\u001e2\b\u0010\u001f\u001a\u0004\u0018\u00010 HÖ\u0003J\t\u0010!\u001a\u00020\u0017HÖ\u0001J\t\u0010\"\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0018\u0010\u0007\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013¨\u0006$"}, d2 = {"Lcom/lolaspeak/lolaspeak/networking/model/episodetips/TipsData;", "Landroid/os/Parcelable;", "episodeName", "", "tips", "", "Lcom/lolaspeak/lolaspeak/networking/model/tips/TipData;", "nextVideo", "Lcom/lolaspeak/lolaspeak/networking/model/episodetips/TipsNextVideo;", "<init>", "(Ljava/lang/String;Ljava/util/List;Lcom/lolaspeak/lolaspeak/networking/model/episodetips/TipsNextVideo;)V", "parcel", "Landroid/os/Parcel;", "(Landroid/os/Parcel;)V", "getEpisodeName", "()Ljava/lang/String;", "getTips", "()Ljava/util/List;", "getNextVideo", "()Lcom/lolaspeak/lolaspeak/networking/model/episodetips/TipsNextVideo;", "writeToParcel", "", "flags", "", "describeContents", "component1", "component2", "component3", "copy", "equals", "", "other", "", "hashCode", "toString", "CREATOR", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class TipsData implements Parcelable {

    /* renamed from: CREATOR, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final String episodeName;

    @SerializedName("next_video")
    private final TipsNextVideo nextVideo;
    private final List<TipData> tips;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ TipsData copy$default(TipsData tipsData, String str, List list, TipsNextVideo tipsNextVideo, int i, Object obj) {
        if ((i & 1) != 0) {
            str = tipsData.episodeName;
        }
        if ((i & 2) != 0) {
            list = tipsData.tips;
        }
        if ((i & 4) != 0) {
            tipsNextVideo = tipsData.nextVideo;
        }
        return tipsData.copy(str, list, tipsNextVideo);
    }

    /* renamed from: component1, reason: from getter */
    public final String getEpisodeName() {
        return this.episodeName;
    }

    public final List<TipData> component2() {
        return this.tips;
    }

    /* renamed from: component3, reason: from getter */
    public final TipsNextVideo getNextVideo() {
        return this.nextVideo;
    }

    public final TipsData copy(String episodeName, List<TipData> tips, TipsNextVideo nextVideo) {
        Intrinsics.checkNotNullParameter(tips, "tips");
        return new TipsData(episodeName, tips, nextVideo);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TipsData)) {
            return false;
        }
        TipsData tipsData = (TipsData) other;
        return Intrinsics.areEqual(this.episodeName, tipsData.episodeName) && Intrinsics.areEqual(this.tips, tipsData.tips) && Intrinsics.areEqual(this.nextVideo, tipsData.nextVideo);
    }

    public int hashCode() {
        String str = this.episodeName;
        int hashCode = (((str == null ? 0 : str.hashCode()) * 31) + this.tips.hashCode()) * 31;
        TipsNextVideo tipsNextVideo = this.nextVideo;
        return hashCode + (tipsNextVideo != null ? tipsNextVideo.hashCode() : 0);
    }

    public String toString() {
        return "TipsData(episodeName=" + this.episodeName + ", tips=" + this.tips + ", nextVideo=" + this.nextVideo + ")";
    }

    public TipsData(String str, List<TipData> tips, TipsNextVideo tipsNextVideo) {
        Intrinsics.checkNotNullParameter(tips, "tips");
        this.episodeName = str;
        this.tips = tips;
        this.nextVideo = tipsNextVideo;
    }

    public final String getEpisodeName() {
        return this.episodeName;
    }

    public final List<TipData> getTips() {
        return this.tips;
    }

    public final TipsNextVideo getNextVideo() {
        return this.nextVideo;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public TipsData(android.os.Parcel r4) {
        /*
            r3 = this;
            java.lang.String r0 = "parcel"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
            java.lang.String r0 = r4.readString()
            com.lolaspeak.lolaspeak.networking.model.tips.TipData$CREATOR r1 = com.lolaspeak.lolaspeak.networking.model.tips.TipData.INSTANCE
            android.os.Parcelable$Creator r1 = (android.os.Parcelable.Creator) r1
            java.util.ArrayList r1 = r4.createTypedArrayList(r1)
            if (r1 == 0) goto L16
            java.util.List r1 = (java.util.List) r1
            goto L1a
        L16:
            java.util.List r1 = kotlin.collections.CollectionsKt.emptyList()
        L1a:
            java.lang.Class<com.lolaspeak.lolaspeak.networking.model.episodetips.TipsNextVideo> r2 = com.lolaspeak.lolaspeak.networking.model.episodetips.TipsNextVideo.class
            java.lang.ClassLoader r2 = r2.getClassLoader()
            android.os.Parcelable r4 = r4.readParcelable(r2)
            com.lolaspeak.lolaspeak.networking.model.episodetips.TipsNextVideo r4 = (com.lolaspeak.lolaspeak.networking.model.episodetips.TipsNextVideo) r4
            r3.<init>(r0, r1, r4)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.networking.model.episodetips.TipsData.<init>(android.os.Parcel):void");
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int flags) {
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        parcel.writeString(this.episodeName);
        parcel.writeTypedList(this.tips);
        parcel.writeParcelable(this.nextVideo, flags);
    }

    /* compiled from: TipsData.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0007H\u0016J\u001d\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0016¢\u0006\u0002\u0010\f¨\u0006\r"}, d2 = {"Lcom/lolaspeak/lolaspeak/networking/model/episodetips/TipsData$CREATOR;", "Landroid/os/Parcelable$Creator;", "Lcom/lolaspeak/lolaspeak/networking/model/episodetips/TipsData;", "<init>", "()V", "createFromParcel", "parcel", "Landroid/os/Parcel;", "newArray", "", "size", "", "(I)[Lcom/lolaspeak/lolaspeak/networking/model/episodetips/TipsData;", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.lolaspeak.lolaspeak.networking.model.episodetips.TipsData$CREATOR, reason: from kotlin metadata */
    public static final class Companion implements Parcelable.Creator<TipsData> {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public TipsData createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new TipsData(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public TipsData[] newArray(int size) {
            return new TipsData[size];
        }
    }
}
