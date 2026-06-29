package com.lolaspeak.lolaspeak.networking.model.episodeinfo;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.google.gson.annotations.SerializedName;
import com.lolaspeak.lolaspeak.networking.model.practice.SegmentProgress;
import com.mixpanel.android.util.MPConstants;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: EpisodeInfoData.kt */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\b\u0018\u0000 ,2\u00020\u0001:\u0001,B?\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t¢\u0006\u0004\b\u000b\u0010\fB\u0011\b\u0016\u0012\u0006\u0010\r\u001a\u00020\u000e¢\u0006\u0004\b\u000b\u0010\u000fJ\u0018\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u001c\u001a\u00020\u0005H\u0016J\b\u0010\u001d\u001a\u00020\u0005H\u0016J\u0010\u0010\u001e\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0011J\u0010\u0010\u001f\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u0014J\u0010\u0010 \u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0011J\u0010\u0010!\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0011J\u0011\u0010\"\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\tHÆ\u0003JP\u0010#\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\tHÆ\u0001¢\u0006\u0002\u0010$J\u0013\u0010%\u001a\u00020&2\b\u0010'\u001a\u0004\u0018\u00010(HÖ\u0003J\t\u0010)\u001a\u00020\u0005HÖ\u0001J\t\u0010*\u001a\u00020+HÖ\u0001R\u001a\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u0012\u001a\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u0015\u001a\u0004\b\u0013\u0010\u0014R\u001a\u0010\u0006\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u0012\u001a\u0004\b\u0016\u0010\u0011R\u001a\u0010\u0007\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u0012\u001a\u0004\b\u0017\u0010\u0011R\u001e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019¨\u0006-"}, d2 = {"Lcom/lolaspeak/lolaspeak/networking/model/episodeinfo/EpisodeInfoProgress;", "Landroid/os/Parcelable;", "pronunciationQuality", "", "tipsPassed", "", "trainingQuality", "oscarQuality", "segmentsProgress", "", "Lcom/lolaspeak/lolaspeak/networking/model/practice/SegmentProgress;", "<init>", "(Ljava/lang/Float;Ljava/lang/Integer;Ljava/lang/Float;Ljava/lang/Float;Ljava/util/List;)V", "parcel", "Landroid/os/Parcel;", "(Landroid/os/Parcel;)V", "getPronunciationQuality", "()Ljava/lang/Float;", "Ljava/lang/Float;", "getTipsPassed", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getTrainingQuality", "getOscarQuality", "getSegmentsProgress", "()Ljava/util/List;", "writeToParcel", "", "flags", "describeContents", "component1", "component2", "component3", "component4", "component5", "copy", "(Ljava/lang/Float;Ljava/lang/Integer;Ljava/lang/Float;Ljava/lang/Float;Ljava/util/List;)Lcom/lolaspeak/lolaspeak/networking/model/episodeinfo/EpisodeInfoProgress;", "equals", "", "other", "", "hashCode", "toString", "", "CREATOR", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class EpisodeInfoProgress implements Parcelable {

    /* renamed from: CREATOR, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    @SerializedName("oscar_quality")
    private final Float oscarQuality;

    @SerializedName("pronunciation_quality")
    private final Float pronunciationQuality;

    @SerializedName("segments_progress")
    private final List<SegmentProgress> segmentsProgress;

    @SerializedName("tips_passed")
    private final Integer tipsPassed;

    @SerializedName("training_quality")
    private final Float trainingQuality;

    public static /* synthetic */ EpisodeInfoProgress copy$default(EpisodeInfoProgress episodeInfoProgress, Float f, Integer num, Float f2, Float f3, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            f = episodeInfoProgress.pronunciationQuality;
        }
        if ((i & 2) != 0) {
            num = episodeInfoProgress.tipsPassed;
        }
        if ((i & 4) != 0) {
            f2 = episodeInfoProgress.trainingQuality;
        }
        if ((i & 8) != 0) {
            f3 = episodeInfoProgress.oscarQuality;
        }
        if ((i & 16) != 0) {
            list = episodeInfoProgress.segmentsProgress;
        }
        List list2 = list;
        Float f4 = f2;
        return episodeInfoProgress.copy(f, num, f4, f3, list2);
    }

    /* renamed from: component1, reason: from getter */
    public final Float getPronunciationQuality() {
        return this.pronunciationQuality;
    }

    /* renamed from: component2, reason: from getter */
    public final Integer getTipsPassed() {
        return this.tipsPassed;
    }

    /* renamed from: component3, reason: from getter */
    public final Float getTrainingQuality() {
        return this.trainingQuality;
    }

    /* renamed from: component4, reason: from getter */
    public final Float getOscarQuality() {
        return this.oscarQuality;
    }

    public final List<SegmentProgress> component5() {
        return this.segmentsProgress;
    }

    public final EpisodeInfoProgress copy(Float pronunciationQuality, Integer tipsPassed, Float trainingQuality, Float oscarQuality, List<SegmentProgress> segmentsProgress) {
        return new EpisodeInfoProgress(pronunciationQuality, tipsPassed, trainingQuality, oscarQuality, segmentsProgress);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof EpisodeInfoProgress)) {
            return false;
        }
        EpisodeInfoProgress episodeInfoProgress = (EpisodeInfoProgress) other;
        return Intrinsics.areEqual((Object) this.pronunciationQuality, (Object) episodeInfoProgress.pronunciationQuality) && Intrinsics.areEqual(this.tipsPassed, episodeInfoProgress.tipsPassed) && Intrinsics.areEqual((Object) this.trainingQuality, (Object) episodeInfoProgress.trainingQuality) && Intrinsics.areEqual((Object) this.oscarQuality, (Object) episodeInfoProgress.oscarQuality) && Intrinsics.areEqual(this.segmentsProgress, episodeInfoProgress.segmentsProgress);
    }

    public int hashCode() {
        Float f = this.pronunciationQuality;
        int hashCode = (f == null ? 0 : f.hashCode()) * 31;
        Integer num = this.tipsPassed;
        int hashCode2 = (hashCode + (num == null ? 0 : num.hashCode())) * 31;
        Float f2 = this.trainingQuality;
        int hashCode3 = (hashCode2 + (f2 == null ? 0 : f2.hashCode())) * 31;
        Float f3 = this.oscarQuality;
        int hashCode4 = (hashCode3 + (f3 == null ? 0 : f3.hashCode())) * 31;
        List<SegmentProgress> list = this.segmentsProgress;
        return hashCode4 + (list != null ? list.hashCode() : 0);
    }

    public String toString() {
        return "EpisodeInfoProgress(pronunciationQuality=" + this.pronunciationQuality + ", tipsPassed=" + this.tipsPassed + ", trainingQuality=" + this.trainingQuality + ", oscarQuality=" + this.oscarQuality + ", segmentsProgress=" + this.segmentsProgress + ")";
    }

    public EpisodeInfoProgress(Float f, Integer num, Float f2, Float f3, List<SegmentProgress> list) {
        this.pronunciationQuality = f;
        this.tipsPassed = num;
        this.trainingQuality = f2;
        this.oscarQuality = f3;
        this.segmentsProgress = list;
    }

    public final Float getPronunciationQuality() {
        return this.pronunciationQuality;
    }

    public final Integer getTipsPassed() {
        return this.tipsPassed;
    }

    public final Float getTrainingQuality() {
        return this.trainingQuality;
    }

    public final Float getOscarQuality() {
        return this.oscarQuality;
    }

    public final List<SegmentProgress> getSegmentsProgress() {
        return this.segmentsProgress;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public EpisodeInfoProgress(android.os.Parcel r10) {
        /*
            r9 = this;
            java.lang.String r0 = "parcel"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r0)
            java.lang.Class r0 = java.lang.Float.TYPE
            java.lang.ClassLoader r0 = r0.getClassLoader()
            java.lang.Object r0 = r10.readValue(r0)
            boolean r1 = r0 instanceof java.lang.Float
            r2 = 0
            if (r1 == 0) goto L18
            java.lang.Float r0 = (java.lang.Float) r0
            r4 = r0
            goto L19
        L18:
            r4 = r2
        L19:
            java.lang.Class r0 = java.lang.Integer.TYPE
            java.lang.ClassLoader r0 = r0.getClassLoader()
            java.lang.Object r0 = r10.readValue(r0)
            boolean r1 = r0 instanceof java.lang.Integer
            if (r1 == 0) goto L2b
            java.lang.Integer r0 = (java.lang.Integer) r0
            r5 = r0
            goto L2c
        L2b:
            r5 = r2
        L2c:
            java.lang.Class r0 = java.lang.Float.TYPE
            java.lang.ClassLoader r0 = r0.getClassLoader()
            java.lang.Object r0 = r10.readValue(r0)
            boolean r1 = r0 instanceof java.lang.Float
            if (r1 == 0) goto L3e
            java.lang.Float r0 = (java.lang.Float) r0
            r6 = r0
            goto L3f
        L3e:
            r6 = r2
        L3f:
            java.lang.Class r0 = java.lang.Float.TYPE
            java.lang.ClassLoader r0 = r0.getClassLoader()
            java.lang.Object r0 = r10.readValue(r0)
            boolean r1 = r0 instanceof java.lang.Float
            if (r1 == 0) goto L50
            r2 = r0
            java.lang.Float r2 = (java.lang.Float) r2
        L50:
            r7 = r2
            com.lolaspeak.lolaspeak.networking.model.practice.SegmentProgress$CREATOR r0 = com.lolaspeak.lolaspeak.networking.model.practice.SegmentProgress.INSTANCE
            android.os.Parcelable$Creator r0 = (android.os.Parcelable.Creator) r0
            java.util.ArrayList r10 = r10.createTypedArrayList(r0)
            r8 = r10
            java.util.List r8 = (java.util.List) r8
            r3 = r9
            r3.<init>(r4, r5, r6, r7, r8)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.networking.model.episodeinfo.EpisodeInfoProgress.<init>(android.os.Parcel):void");
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int flags) {
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        parcel.writeValue(this.pronunciationQuality);
        parcel.writeValue(this.tipsPassed);
        parcel.writeValue(this.trainingQuality);
        parcel.writeValue(this.oscarQuality);
        parcel.writeTypedList(this.segmentsProgress);
    }

    /* compiled from: EpisodeInfoData.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0007H\u0016J\u001d\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0016¢\u0006\u0002\u0010\f¨\u0006\r"}, d2 = {"Lcom/lolaspeak/lolaspeak/networking/model/episodeinfo/EpisodeInfoProgress$CREATOR;", "Landroid/os/Parcelable$Creator;", "Lcom/lolaspeak/lolaspeak/networking/model/episodeinfo/EpisodeInfoProgress;", "<init>", "()V", "createFromParcel", "parcel", "Landroid/os/Parcel;", "newArray", "", "size", "", "(I)[Lcom/lolaspeak/lolaspeak/networking/model/episodeinfo/EpisodeInfoProgress;", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.lolaspeak.lolaspeak.networking.model.episodeinfo.EpisodeInfoProgress$CREATOR, reason: from kotlin metadata */
    public static final class Companion implements Parcelable.Creator<EpisodeInfoProgress> {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public EpisodeInfoProgress createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new EpisodeInfoProgress(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public EpisodeInfoProgress[] newArray(int size) {
            return new EpisodeInfoProgress[size];
        }
    }
}
