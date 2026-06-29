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
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\b\u0018\u0000 %2\u00020\u0001:\u0001%B-\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\b\u0010\tB\u0011\b\u0016\u0012\u0006\u0010\n\u001a\u00020\u000b¢\u0006\u0004\b\b\u0010\fJ\u0018\u0010\u0014\u001a\u00020\u00152\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\u0016\u001a\u00020\u0006H\u0016J\b\u0010\u0017\u001a\u00020\u0006H\u0016J\u0010\u0010\u0018\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u000eJ\u0010\u0010\u0019\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u000eJ\t\u0010\u001a\u001a\u00020\u0006HÆ\u0003J\u0010\u0010\u001b\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u000eJ<\u0010\u001c\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010\u001dJ\u0013\u0010\u001e\u001a\u00020\u001f2\b\u0010 \u001a\u0004\u0018\u00010!HÖ\u0003J\t\u0010\"\u001a\u00020\u0006HÖ\u0001J\t\u0010#\u001a\u00020$HÖ\u0001R\u001a\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u000f\u001a\u0004\b\r\u0010\u000eR\u001a\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u000f\u001a\u0004\b\u0010\u0010\u000eR\u0016\u0010\u0005\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0007\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u000f\u001a\u0004\b\u0013\u0010\u000e¨\u0006&"}, d2 = {"Lcom/lolaspeak/lolaspeak/networking/model/episodes/EpisodePreviewProgress;", "Landroid/os/Parcelable;", "trainingQuality", "", "oscarQuality", "tipsPassed", "", "pronunciationQuality", "<init>", "(Ljava/lang/Float;Ljava/lang/Float;ILjava/lang/Float;)V", "parcel", "Landroid/os/Parcel;", "(Landroid/os/Parcel;)V", "getTrainingQuality", "()Ljava/lang/Float;", "Ljava/lang/Float;", "getOscarQuality", "getTipsPassed", "()I", "getPronunciationQuality", "writeToParcel", "", "flags", "describeContents", "component1", "component2", "component3", "component4", "copy", "(Ljava/lang/Float;Ljava/lang/Float;ILjava/lang/Float;)Lcom/lolaspeak/lolaspeak/networking/model/episodes/EpisodePreviewProgress;", "equals", "", "other", "", "hashCode", "toString", "", "CREATOR", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class EpisodePreviewProgress implements Parcelable {

    /* renamed from: CREATOR, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    @SerializedName("oscar_quality")
    private final Float oscarQuality;

    @SerializedName("pronunciation_quality")
    private final Float pronunciationQuality;

    @SerializedName("tips_passed")
    private final int tipsPassed;

    @SerializedName("training_quality")
    private final Float trainingQuality;

    public static /* synthetic */ EpisodePreviewProgress copy$default(EpisodePreviewProgress episodePreviewProgress, Float f, Float f2, int i, Float f3, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            f = episodePreviewProgress.trainingQuality;
        }
        if ((i2 & 2) != 0) {
            f2 = episodePreviewProgress.oscarQuality;
        }
        if ((i2 & 4) != 0) {
            i = episodePreviewProgress.tipsPassed;
        }
        if ((i2 & 8) != 0) {
            f3 = episodePreviewProgress.pronunciationQuality;
        }
        return episodePreviewProgress.copy(f, f2, i, f3);
    }

    /* renamed from: component1, reason: from getter */
    public final Float getTrainingQuality() {
        return this.trainingQuality;
    }

    /* renamed from: component2, reason: from getter */
    public final Float getOscarQuality() {
        return this.oscarQuality;
    }

    /* renamed from: component3, reason: from getter */
    public final int getTipsPassed() {
        return this.tipsPassed;
    }

    /* renamed from: component4, reason: from getter */
    public final Float getPronunciationQuality() {
        return this.pronunciationQuality;
    }

    public final EpisodePreviewProgress copy(Float trainingQuality, Float oscarQuality, int tipsPassed, Float pronunciationQuality) {
        return new EpisodePreviewProgress(trainingQuality, oscarQuality, tipsPassed, pronunciationQuality);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof EpisodePreviewProgress)) {
            return false;
        }
        EpisodePreviewProgress episodePreviewProgress = (EpisodePreviewProgress) other;
        return Intrinsics.areEqual((Object) this.trainingQuality, (Object) episodePreviewProgress.trainingQuality) && Intrinsics.areEqual((Object) this.oscarQuality, (Object) episodePreviewProgress.oscarQuality) && this.tipsPassed == episodePreviewProgress.tipsPassed && Intrinsics.areEqual((Object) this.pronunciationQuality, (Object) episodePreviewProgress.pronunciationQuality);
    }

    public int hashCode() {
        Float f = this.trainingQuality;
        int hashCode = (f == null ? 0 : f.hashCode()) * 31;
        Float f2 = this.oscarQuality;
        int hashCode2 = (((hashCode + (f2 == null ? 0 : f2.hashCode())) * 31) + Integer.hashCode(this.tipsPassed)) * 31;
        Float f3 = this.pronunciationQuality;
        return hashCode2 + (f3 != null ? f3.hashCode() : 0);
    }

    public String toString() {
        return "EpisodePreviewProgress(trainingQuality=" + this.trainingQuality + ", oscarQuality=" + this.oscarQuality + ", tipsPassed=" + this.tipsPassed + ", pronunciationQuality=" + this.pronunciationQuality + ")";
    }

    public EpisodePreviewProgress(Float f, Float f2, int i, Float f3) {
        this.trainingQuality = f;
        this.oscarQuality = f2;
        this.tipsPassed = i;
        this.pronunciationQuality = f3;
    }

    public final Float getTrainingQuality() {
        return this.trainingQuality;
    }

    public final Float getOscarQuality() {
        return this.oscarQuality;
    }

    public final int getTipsPassed() {
        return this.tipsPassed;
    }

    public final Float getPronunciationQuality() {
        return this.pronunciationQuality;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public EpisodePreviewProgress(android.os.Parcel r6) {
        /*
            r5 = this;
            java.lang.String r0 = "parcel"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            java.lang.Class r0 = java.lang.Float.TYPE
            java.lang.ClassLoader r0 = r0.getClassLoader()
            java.lang.Object r0 = r6.readValue(r0)
            boolean r1 = r0 instanceof java.lang.Float
            r2 = 0
            if (r1 == 0) goto L17
            java.lang.Float r0 = (java.lang.Float) r0
            goto L18
        L17:
            r0 = r2
        L18:
            java.lang.Class r1 = java.lang.Float.TYPE
            java.lang.ClassLoader r1 = r1.getClassLoader()
            java.lang.Object r1 = r6.readValue(r1)
            boolean r3 = r1 instanceof java.lang.Float
            if (r3 == 0) goto L29
            java.lang.Float r1 = (java.lang.Float) r1
            goto L2a
        L29:
            r1 = r2
        L2a:
            int r3 = r6.readInt()
            java.lang.Class r4 = java.lang.Float.TYPE
            java.lang.ClassLoader r4 = r4.getClassLoader()
            java.lang.Object r6 = r6.readValue(r4)
            boolean r4 = r6 instanceof java.lang.Float
            if (r4 == 0) goto L3f
            r2 = r6
            java.lang.Float r2 = (java.lang.Float) r2
        L3f:
            r5.<init>(r0, r1, r3, r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.networking.model.episodes.EpisodePreviewProgress.<init>(android.os.Parcel):void");
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int flags) {
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        parcel.writeValue(this.trainingQuality);
        parcel.writeValue(this.oscarQuality);
        parcel.writeInt(this.tipsPassed);
        parcel.writeValue(this.pronunciationQuality);
    }

    /* compiled from: EpisodePreview.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0007H\u0016J\u001d\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0016¢\u0006\u0002\u0010\f¨\u0006\r"}, d2 = {"Lcom/lolaspeak/lolaspeak/networking/model/episodes/EpisodePreviewProgress$CREATOR;", "Landroid/os/Parcelable$Creator;", "Lcom/lolaspeak/lolaspeak/networking/model/episodes/EpisodePreviewProgress;", "<init>", "()V", "createFromParcel", "parcel", "Landroid/os/Parcel;", "newArray", "", "size", "", "(I)[Lcom/lolaspeak/lolaspeak/networking/model/episodes/EpisodePreviewProgress;", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.lolaspeak.lolaspeak.networking.model.episodes.EpisodePreviewProgress$CREATOR, reason: from kotlin metadata */
    public static final class Companion implements Parcelable.Creator<EpisodePreviewProgress> {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public EpisodePreviewProgress createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new EpisodePreviewProgress(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public EpisodePreviewProgress[] newArray(int size) {
            return new EpisodePreviewProgress[size];
        }
    }
}
