package com.lolaspeak.lolaspeak.networking.model.episodeinfo;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.google.gson.annotations.SerializedName;
import com.mixpanel.android.util.MPConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: EpisodeInfoData.kt */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0004\b\u0086\b\u0018\u0000 *2\u00020\u0001:\u0001*B9\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\b\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u000b\u0010\fB\u0011\b\u0016\u0012\u0006\u0010\r\u001a\u00020\u000e¢\u0006\u0004\b\u000b\u0010\u000fJ\u0018\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u001b\u001a\u00020\u0003H\u0016J\b\u0010\u001c\u001a\u00020\u0003H\u0016J\t\u0010\u001d\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0003HÆ\u0003J\t\u0010 \u001a\u00020\u0005HÆ\u0003J\t\u0010!\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\"\u001a\u0004\u0018\u00010\nHÆ\u0003JG\u0010#\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\nHÆ\u0001J\u0013\u0010$\u001a\u00020%2\b\u0010&\u001a\u0004\u0018\u00010'HÖ\u0003J\t\u0010(\u001a\u00020\u0003HÖ\u0001J\t\u0010)\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0016\u0010\u0006\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0011R\u0016\u0010\u0007\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0013R\u0016\u0010\b\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0011R\u0013\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018¨\u0006+"}, d2 = {"Lcom/lolaspeak/lolaspeak/networking/model/episodeinfo/EpisodeInfoData;", "Landroid/os/Parcelable;", "id", "", "name", "", "courseId", "courseTitle", "tipsCount", "progress", "Lcom/lolaspeak/lolaspeak/networking/model/episodeinfo/EpisodeInfoProgress;", "<init>", "(ILjava/lang/String;ILjava/lang/String;ILcom/lolaspeak/lolaspeak/networking/model/episodeinfo/EpisodeInfoProgress;)V", "parcel", "Landroid/os/Parcel;", "(Landroid/os/Parcel;)V", "getId", "()I", "getName", "()Ljava/lang/String;", "getCourseId", "getCourseTitle", "getTipsCount", "getProgress", "()Lcom/lolaspeak/lolaspeak/networking/model/episodeinfo/EpisodeInfoProgress;", "writeToParcel", "", "flags", "describeContents", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "", "hashCode", "toString", "CREATOR", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class EpisodeInfoData implements Parcelable {

    /* renamed from: CREATOR, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    @SerializedName("course_id")
    private final int courseId;

    @SerializedName("course_title")
    private final String courseTitle;
    private final int id;
    private final String name;
    private final EpisodeInfoProgress progress;

    @SerializedName("tips_count")
    private final int tipsCount;

    public static /* synthetic */ EpisodeInfoData copy$default(EpisodeInfoData episodeInfoData, int i, String str, int i2, String str2, int i3, EpisodeInfoProgress episodeInfoProgress, int i4, Object obj) {
        if ((i4 & 1) != 0) {
            i = episodeInfoData.id;
        }
        if ((i4 & 2) != 0) {
            str = episodeInfoData.name;
        }
        if ((i4 & 4) != 0) {
            i2 = episodeInfoData.courseId;
        }
        if ((i4 & 8) != 0) {
            str2 = episodeInfoData.courseTitle;
        }
        if ((i4 & 16) != 0) {
            i3 = episodeInfoData.tipsCount;
        }
        if ((i4 & 32) != 0) {
            episodeInfoProgress = episodeInfoData.progress;
        }
        int i5 = i3;
        EpisodeInfoProgress episodeInfoProgress2 = episodeInfoProgress;
        return episodeInfoData.copy(i, str, i2, str2, i5, episodeInfoProgress2);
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
    public final int getCourseId() {
        return this.courseId;
    }

    /* renamed from: component4, reason: from getter */
    public final String getCourseTitle() {
        return this.courseTitle;
    }

    /* renamed from: component5, reason: from getter */
    public final int getTipsCount() {
        return this.tipsCount;
    }

    /* renamed from: component6, reason: from getter */
    public final EpisodeInfoProgress getProgress() {
        return this.progress;
    }

    public final EpisodeInfoData copy(int id, String name, int courseId, String courseTitle, int tipsCount, EpisodeInfoProgress progress) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(courseTitle, "courseTitle");
        return new EpisodeInfoData(id, name, courseId, courseTitle, tipsCount, progress);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof EpisodeInfoData)) {
            return false;
        }
        EpisodeInfoData episodeInfoData = (EpisodeInfoData) other;
        return this.id == episodeInfoData.id && Intrinsics.areEqual(this.name, episodeInfoData.name) && this.courseId == episodeInfoData.courseId && Intrinsics.areEqual(this.courseTitle, episodeInfoData.courseTitle) && this.tipsCount == episodeInfoData.tipsCount && Intrinsics.areEqual(this.progress, episodeInfoData.progress);
    }

    public int hashCode() {
        int hashCode = ((((((((Integer.hashCode(this.id) * 31) + this.name.hashCode()) * 31) + Integer.hashCode(this.courseId)) * 31) + this.courseTitle.hashCode()) * 31) + Integer.hashCode(this.tipsCount)) * 31;
        EpisodeInfoProgress episodeInfoProgress = this.progress;
        return hashCode + (episodeInfoProgress == null ? 0 : episodeInfoProgress.hashCode());
    }

    public String toString() {
        return "EpisodeInfoData(id=" + this.id + ", name=" + this.name + ", courseId=" + this.courseId + ", courseTitle=" + this.courseTitle + ", tipsCount=" + this.tipsCount + ", progress=" + this.progress + ")";
    }

    public EpisodeInfoData(int i, String name, int i2, String courseTitle, int i3, EpisodeInfoProgress episodeInfoProgress) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(courseTitle, "courseTitle");
        this.id = i;
        this.name = name;
        this.courseId = i2;
        this.courseTitle = courseTitle;
        this.tipsCount = i3;
        this.progress = episodeInfoProgress;
    }

    public final int getId() {
        return this.id;
    }

    public final String getName() {
        return this.name;
    }

    public final int getCourseId() {
        return this.courseId;
    }

    public final String getCourseTitle() {
        return this.courseTitle;
    }

    public final int getTipsCount() {
        return this.tipsCount;
    }

    public final EpisodeInfoProgress getProgress() {
        return this.progress;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public EpisodeInfoData(android.os.Parcel r9) {
        /*
            r8 = this;
            java.lang.String r0 = "parcel"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
            int r2 = r9.readInt()
            java.lang.String r0 = r9.readString()
            java.lang.String r1 = ""
            if (r0 != 0) goto L13
            r3 = r1
            goto L14
        L13:
            r3 = r0
        L14:
            int r4 = r9.readInt()
            java.lang.String r0 = r9.readString()
            if (r0 != 0) goto L20
            r5 = r1
            goto L21
        L20:
            r5 = r0
        L21:
            int r6 = r9.readInt()
            java.lang.Class<com.lolaspeak.lolaspeak.networking.model.episodeinfo.EpisodeInfoProgress> r0 = com.lolaspeak.lolaspeak.networking.model.episodeinfo.EpisodeInfoProgress.class
            java.lang.ClassLoader r0 = r0.getClassLoader()
            android.os.Parcelable r9 = r9.readParcelable(r0)
            r7 = r9
            com.lolaspeak.lolaspeak.networking.model.episodeinfo.EpisodeInfoProgress r7 = (com.lolaspeak.lolaspeak.networking.model.episodeinfo.EpisodeInfoProgress) r7
            r1 = r8
            r1.<init>(r2, r3, r4, r5, r6, r7)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.networking.model.episodeinfo.EpisodeInfoData.<init>(android.os.Parcel):void");
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int flags) {
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        parcel.writeInt(this.id);
        parcel.writeString(this.name);
        parcel.writeInt(this.courseId);
        parcel.writeString(this.courseTitle);
        parcel.writeInt(this.tipsCount);
        parcel.writeParcelable(this.progress, flags);
    }

    /* compiled from: EpisodeInfoData.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0007H\u0016J\u001d\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0016¢\u0006\u0002\u0010\f¨\u0006\r"}, d2 = {"Lcom/lolaspeak/lolaspeak/networking/model/episodeinfo/EpisodeInfoData$CREATOR;", "Landroid/os/Parcelable$Creator;", "Lcom/lolaspeak/lolaspeak/networking/model/episodeinfo/EpisodeInfoData;", "<init>", "()V", "createFromParcel", "parcel", "Landroid/os/Parcel;", "newArray", "", "size", "", "(I)[Lcom/lolaspeak/lolaspeak/networking/model/episodeinfo/EpisodeInfoData;", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.lolaspeak.lolaspeak.networking.model.episodeinfo.EpisodeInfoData$CREATOR, reason: from kotlin metadata */
    public static final class Companion implements Parcelable.Creator<EpisodeInfoData> {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public EpisodeInfoData createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new EpisodeInfoData(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public EpisodeInfoData[] newArray(int size) {
            return new EpisodeInfoData[size];
        }
    }
}
