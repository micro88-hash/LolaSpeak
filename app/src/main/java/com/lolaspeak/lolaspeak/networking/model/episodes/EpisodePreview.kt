package com.lolaspeak.lolaspeak.networking.model.episodes;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.google.gson.annotations.SerializedName;
import com.mixpanel.android.util.MPConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: EpisodePreview.kt */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u0002\n\u0002\b\f\n\u0002\u0010\u0000\n\u0002\b\u0004\b\u0086\b\u0018\u0000 02\u00020\u0001:\u00010BC\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\t\u001a\u0004\u0018\u00010\n\u0012\u0006\u0010\u000b\u001a\u00020\u0003\u0012\u0006\u0010\f\u001a\u00020\r¢\u0006\u0004\b\u000e\u0010\u000fB\u0011\b\u0016\u0012\u0006\u0010\u0010\u001a\u00020\u0011¢\u0006\u0004\b\u000e\u0010\u0012J\u0018\u0010\u001f\u001a\u00020 2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010!\u001a\u00020\u0003H\u0016J\b\u0010\"\u001a\u00020\u0003H\u0016J\t\u0010#\u001a\u00020\u0003HÆ\u0003J\t\u0010$\u001a\u00020\u0005HÆ\u0003J\t\u0010%\u001a\u00020\u0007HÆ\u0003J\u000b\u0010&\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010'\u001a\u0004\u0018\u00010\nHÆ\u0003J\t\u0010(\u001a\u00020\u0003HÆ\u0003J\t\u0010)\u001a\u00020\rHÆ\u0003JS\u0010*\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n2\b\b\u0002\u0010\u000b\u001a\u00020\u00032\b\b\u0002\u0010\f\u001a\u00020\rHÆ\u0001J\u0013\u0010+\u001a\u00020\r2\b\u0010,\u001a\u0004\u0018\u00010-HÖ\u0003J\t\u0010.\u001a\u00020\u0003HÖ\u0001J\t\u0010/\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0016R\u0013\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0016\u0010\u000b\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0014R\u0011\u0010\f\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001e¨\u00061"}, d2 = {"Lcom/lolaspeak/lolaspeak/networking/model/episodes/EpisodePreview;", "Landroid/os/Parcelable;", "id", "", "name", "", "duration", "", "cover", "progress", "Lcom/lolaspeak/lolaspeak/networking/model/episodes/EpisodePreviewProgress;", "tipsCount", "available", "", "<init>", "(ILjava/lang/String;FLjava/lang/String;Lcom/lolaspeak/lolaspeak/networking/model/episodes/EpisodePreviewProgress;IZ)V", "parcel", "Landroid/os/Parcel;", "(Landroid/os/Parcel;)V", "getId", "()I", "getName", "()Ljava/lang/String;", "getDuration", "()F", "getCover", "getProgress", "()Lcom/lolaspeak/lolaspeak/networking/model/episodes/EpisodePreviewProgress;", "getTipsCount", "getAvailable", "()Z", "writeToParcel", "", "flags", "describeContents", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "other", "", "hashCode", "toString", "CREATOR", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class EpisodePreview implements Parcelable {

    /* renamed from: CREATOR, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final boolean available;
    private final String cover;
    private final float duration;
    private final int id;
    private final String name;
    private final EpisodePreviewProgress progress;

    @SerializedName("tips_count")
    private final int tipsCount;

    public static /* synthetic */ EpisodePreview copy$default(EpisodePreview episodePreview, int i, String str, float f, String str2, EpisodePreviewProgress episodePreviewProgress, int i2, boolean z, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i = episodePreview.id;
        }
        if ((i3 & 2) != 0) {
            str = episodePreview.name;
        }
        if ((i3 & 4) != 0) {
            f = episodePreview.duration;
        }
        if ((i3 & 8) != 0) {
            str2 = episodePreview.cover;
        }
        if ((i3 & 16) != 0) {
            episodePreviewProgress = episodePreview.progress;
        }
        if ((i3 & 32) != 0) {
            i2 = episodePreview.tipsCount;
        }
        if ((i3 & 64) != 0) {
            z = episodePreview.available;
        }
        int i4 = i2;
        boolean z2 = z;
        EpisodePreviewProgress episodePreviewProgress2 = episodePreviewProgress;
        float f2 = f;
        return episodePreview.copy(i, str, f2, str2, episodePreviewProgress2, i4, z2);
    }

    /* renamed from: component1, reason: from getter */
    public final int getId() {
        return this.id;
    }

    /* renamed from: component2, reason: from getter */
    public final String getName() {
        return this.name;
    }

    /* renamed from: component3, reason: from getter */
    public final float getDuration() {
        return this.duration;
    }

    /* renamed from: component4, reason: from getter */
    public final String getCover() {
        return this.cover;
    }

    /* renamed from: component5, reason: from getter */
    public final EpisodePreviewProgress getProgress() {
        return this.progress;
    }

    /* renamed from: component6, reason: from getter */
    public final int getTipsCount() {
        return this.tipsCount;
    }

    /* renamed from: component7, reason: from getter */
    public final boolean getAvailable() {
        return this.available;
    }

    public final EpisodePreview copy(int id, String name, float duration, String cover, EpisodePreviewProgress progress, int tipsCount, boolean available) {
        Intrinsics.checkNotNullParameter(name, "name");
        return new EpisodePreview(id, name, duration, cover, progress, tipsCount, available);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof EpisodePreview)) {
            return false;
        }
        EpisodePreview episodePreview = (EpisodePreview) other;
        return this.id == episodePreview.id && Intrinsics.areEqual(this.name, episodePreview.name) && Float.compare(this.duration, episodePreview.duration) == 0 && Intrinsics.areEqual(this.cover, episodePreview.cover) && Intrinsics.areEqual(this.progress, episodePreview.progress) && this.tipsCount == episodePreview.tipsCount && this.available == episodePreview.available;
    }

    public int hashCode() {
        int hashCode = ((((Integer.hashCode(this.id) * 31) + this.name.hashCode()) * 31) + Float.hashCode(this.duration)) * 31;
        String str = this.cover;
        int hashCode2 = (hashCode + (str == null ? 0 : str.hashCode())) * 31;
        EpisodePreviewProgress episodePreviewProgress = this.progress;
        return ((((hashCode2 + (episodePreviewProgress != null ? episodePreviewProgress.hashCode() : 0)) * 31) + Integer.hashCode(this.tipsCount)) * 31) + Boolean.hashCode(this.available);
    }

    public String toString() {
        return "EpisodePreview(id=" + this.id + ", name=" + this.name + ", duration=" + this.duration + ", cover=" + this.cover + ", progress=" + this.progress + ", tipsCount=" + this.tipsCount + ", available=" + this.available + ")";
    }

    public EpisodePreview(int i, String name, float f, String str, EpisodePreviewProgress episodePreviewProgress, int i2, boolean z) {
        Intrinsics.checkNotNullParameter(name, "name");
        this.id = i;
        this.name = name;
        this.duration = f;
        this.cover = str;
        this.progress = episodePreviewProgress;
        this.tipsCount = i2;
        this.available = z;
    }

    public final int getId() {
        return this.id;
    }

    public final String getName() {
        return this.name;
    }

    public final float getDuration() {
        return this.duration;
    }

    public final String getCover() {
        return this.cover;
    }

    public final EpisodePreviewProgress getProgress() {
        return this.progress;
    }

    public final int getTipsCount() {
        return this.tipsCount;
    }

    public final boolean getAvailable() {
        return this.available;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public EpisodePreview(android.os.Parcel r10) {
        /*
            r9 = this;
            java.lang.String r0 = "parcel"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r0)
            int r2 = r10.readInt()
            java.lang.String r0 = r10.readString()
            if (r0 != 0) goto L11
            java.lang.String r0 = ""
        L11:
            r3 = r0
            float r4 = r10.readFloat()
            java.lang.String r5 = r10.readString()
            java.lang.Class<com.lolaspeak.lolaspeak.networking.model.episodes.EpisodePreviewProgress> r0 = com.lolaspeak.lolaspeak.networking.model.episodes.EpisodePreviewProgress.class
            java.lang.ClassLoader r0 = r0.getClassLoader()
            android.os.Parcelable r0 = r10.readParcelable(r0)
            r6 = r0
            com.lolaspeak.lolaspeak.networking.model.episodes.EpisodePreviewProgress r6 = (com.lolaspeak.lolaspeak.networking.model.episodes.EpisodePreviewProgress) r6
            int r7 = r10.readInt()
            byte r10 = r10.readByte()
            if (r10 == 0) goto L33
            r10 = 1
            goto L34
        L33:
            r10 = 0
        L34:
            r1 = r9
            r8 = r10
            r1.<init>(r2, r3, r4, r5, r6, r7, r8)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.networking.model.episodes.EpisodePreview.<init>(android.os.Parcel):void");
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int flags) {
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        parcel.writeInt(this.id);
        parcel.writeString(this.name);
        parcel.writeFloat(this.duration);
        parcel.writeString(this.cover);
        parcel.writeParcelable(this.progress, flags);
        parcel.writeInt(this.tipsCount);
        parcel.writeByte(this.available ? (byte) 1 : (byte) 0);
    }

    /* compiled from: EpisodePreview.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0007H\u0016J\u001d\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0016¢\u0006\u0002\u0010\f¨\u0006\r"}, d2 = {"Lcom/lolaspeak/lolaspeak/networking/model/episodes/EpisodePreview$CREATOR;", "Landroid/os/Parcelable$Creator;", "Lcom/lolaspeak/lolaspeak/networking/model/episodes/EpisodePreview;", "<init>", "()V", "createFromParcel", "parcel", "Landroid/os/Parcel;", "newArray", "", "size", "", "(I)[Lcom/lolaspeak/lolaspeak/networking/model/episodes/EpisodePreview;", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.lolaspeak.lolaspeak.networking.model.episodes.EpisodePreview$CREATOR, reason: from kotlin metadata */
    public static final class Companion implements Parcelable.Creator<EpisodePreview> {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public EpisodePreview createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new EpisodePreview(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public EpisodePreview[] newArray(int size) {
            return new EpisodePreview[size];
        }
    }
}
