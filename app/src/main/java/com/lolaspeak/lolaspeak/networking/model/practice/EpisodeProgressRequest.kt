package com.lolaspeak.lolaspeak.networking.model.practice;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: EpisodeProgressRequest.kt */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B=\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\u000e\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u000b\u0010\fJ\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\u0010\u0010\u0019\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u0010J\u0010\u0010\u001a\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u0010J\u0011\u0010\u001b\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\bHÆ\u0003J\u0010\u0010\u001c\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0016JN\u0010\u001d\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010\u001eJ\u0013\u0010\u001f\u001a\u00020 2\b\u0010!\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\"\u001a\u00020\u0003HÖ\u0001J\t\u0010#\u001a\u00020$HÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u001a\u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u0011\u001a\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u0011\u001a\u0004\b\u0012\u0010\u0010R\u001e\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u001a\u0010\n\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u0017\u001a\u0004\b\u0015\u0010\u0016¨\u0006%"}, d2 = {"Lcom/lolaspeak/lolaspeak/networking/model/practice/EpisodeProgressRequest;", "", "episodeID", "", "trainingQuality", "", "oscarQuality", "segmentProgressList", "", "Lcom/lolaspeak/lolaspeak/networking/model/practice/SegmentProgress;", "journeyUnitId", "<init>", "(ILjava/lang/Float;Ljava/lang/Float;Ljava/util/List;Ljava/lang/Integer;)V", "getEpisodeID", "()I", "getTrainingQuality", "()Ljava/lang/Float;", "Ljava/lang/Float;", "getOscarQuality", "getSegmentProgressList", "()Ljava/util/List;", "getJourneyUnitId", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "component1", "component2", "component3", "component4", "component5", "copy", "(ILjava/lang/Float;Ljava/lang/Float;Ljava/util/List;Ljava/lang/Integer;)Lcom/lolaspeak/lolaspeak/networking/model/practice/EpisodeProgressRequest;", "equals", "", "other", "hashCode", "toString", "", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class EpisodeProgressRequest {

    @SerializedName("episode")
    private final int episodeID;

    @SerializedName("journey_unit")
    private final Integer journeyUnitId;

    @SerializedName("oscar_quality")
    private final Float oscarQuality;

    @SerializedName("segments_progress")
    private final List<SegmentProgress> segmentProgressList;

    @SerializedName("training_quality")
    private final Float trainingQuality;

    public static /* synthetic */ EpisodeProgressRequest copy$default(EpisodeProgressRequest episodeProgressRequest, int i, Float f, Float f2, List list, Integer num, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = episodeProgressRequest.episodeID;
        }
        if ((i2 & 2) != 0) {
            f = episodeProgressRequest.trainingQuality;
        }
        if ((i2 & 4) != 0) {
            f2 = episodeProgressRequest.oscarQuality;
        }
        if ((i2 & 8) != 0) {
            list = episodeProgressRequest.segmentProgressList;
        }
        if ((i2 & 16) != 0) {
            num = episodeProgressRequest.journeyUnitId;
        }
        Integer num2 = num;
        Float f3 = f2;
        return episodeProgressRequest.copy(i, f, f3, list, num2);
    }

    /* renamed from: component1, reason: from getter */
    public final int getEpisodeID() {
        return this.episodeID;
    }

    /* renamed from: component2, reason: from getter */
    public final Float getTrainingQuality() {
        return this.trainingQuality;
    }

    /* renamed from: component3, reason: from getter */
    public final Float getOscarQuality() {
        return this.oscarQuality;
    }

    public final List<SegmentProgress> component4() {
        return this.segmentProgressList;
    }

    /* renamed from: component5, reason: from getter */
    public final Integer getJourneyUnitId() {
        return this.journeyUnitId;
    }

    public final EpisodeProgressRequest copy(int episodeID, Float trainingQuality, Float oscarQuality, List<SegmentProgress> segmentProgressList, Integer journeyUnitId) {
        return new EpisodeProgressRequest(episodeID, trainingQuality, oscarQuality, segmentProgressList, journeyUnitId);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof EpisodeProgressRequest)) {
            return false;
        }
        EpisodeProgressRequest episodeProgressRequest = (EpisodeProgressRequest) other;
        return this.episodeID == episodeProgressRequest.episodeID && Intrinsics.areEqual((Object) this.trainingQuality, (Object) episodeProgressRequest.trainingQuality) && Intrinsics.areEqual((Object) this.oscarQuality, (Object) episodeProgressRequest.oscarQuality) && Intrinsics.areEqual(this.segmentProgressList, episodeProgressRequest.segmentProgressList) && Intrinsics.areEqual(this.journeyUnitId, episodeProgressRequest.journeyUnitId);
    }

    public int hashCode() {
        int hashCode = Integer.hashCode(this.episodeID) * 31;
        Float f = this.trainingQuality;
        int hashCode2 = (hashCode + (f == null ? 0 : f.hashCode())) * 31;
        Float f2 = this.oscarQuality;
        int hashCode3 = (hashCode2 + (f2 == null ? 0 : f2.hashCode())) * 31;
        List<SegmentProgress> list = this.segmentProgressList;
        int hashCode4 = (hashCode3 + (list == null ? 0 : list.hashCode())) * 31;
        Integer num = this.journeyUnitId;
        return hashCode4 + (num != null ? num.hashCode() : 0);
    }

    public String toString() {
        return "EpisodeProgressRequest(episodeID=" + this.episodeID + ", trainingQuality=" + this.trainingQuality + ", oscarQuality=" + this.oscarQuality + ", segmentProgressList=" + this.segmentProgressList + ", journeyUnitId=" + this.journeyUnitId + ")";
    }

    public EpisodeProgressRequest(int i, Float f, Float f2, List<SegmentProgress> list, Integer num) {
        this.episodeID = i;
        this.trainingQuality = f;
        this.oscarQuality = f2;
        this.segmentProgressList = list;
        this.journeyUnitId = num;
    }

    public final int getEpisodeID() {
        return this.episodeID;
    }

    public final Float getTrainingQuality() {
        return this.trainingQuality;
    }

    public final Float getOscarQuality() {
        return this.oscarQuality;
    }

    public final List<SegmentProgress> getSegmentProgressList() {
        return this.segmentProgressList;
    }

    public final Integer getJourneyUnitId() {
        return this.journeyUnitId;
    }
}
