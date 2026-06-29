package com.lolaspeak.lolaspeak.networking.model.practice;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: EpisodeData.kt */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b4\b\u0086\b\u0018\u00002\u00020\u0001B\u0081\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0005\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n\u0012\u0006\u0010\f\u001a\u00020\r\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0011\u001a\u00020\u0003\u0012\u0006\u0010\u0012\u001a\u00020\u0003\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\u0014\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0015\u0010\u0016J\t\u0010.\u001a\u00020\u0003HÆ\u0003J\t\u0010/\u001a\u00020\u0005HÆ\u0003J\t\u00100\u001a\u00020\u0007HÆ\u0003J\u000b\u00101\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000f\u00102\u001a\b\u0012\u0004\u0012\u00020\u000b0\nHÆ\u0003J\t\u00103\u001a\u00020\rHÆ\u0003J\u000b\u00104\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u00105\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u00106\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u00107\u001a\u00020\u0003HÆ\u0003J\t\u00108\u001a\u00020\u0003HÆ\u0003J\u0010\u00109\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u0010*J\u000b\u0010:\u001a\u0004\u0018\u00010\u0005HÆ\u0003J¢\u0001\u0010;\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00052\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\b\b\u0002\u0010\f\u001a\u00020\r2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0011\u001a\u00020\u00032\b\b\u0002\u0010\u0012\u001a\u00020\u00032\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0005HÆ\u0001¢\u0006\u0002\u0010<J\u0013\u0010=\u001a\u00020\r2\b\u0010>\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010?\u001a\u00020\u0003HÖ\u0001J\t\u0010@\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u001c\u0010\b\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u001a\"\u0004\b\u001e\u0010\u001fR\u0017\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n¢\u0006\b\n\u0000\u001a\u0004\b \u0010!R\u0016\u0010\f\u001a\u00020\r8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010#R\u0018\u0010\u000e\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b$\u0010\u001aR\u0018\u0010\u000f\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b%\u0010\u001aR\u0018\u0010\u0010\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b&\u0010\u001aR\u0016\u0010\u0011\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b'\u0010\u0018R\u0016\u0010\u0012\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b(\u0010\u0018R\u001a\u0010\u0013\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010+\u001a\u0004\b)\u0010*R \u0010\u0014\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b,\u0010\u001a\"\u0004\b-\u0010\u001f¨\u0006A"}, d2 = {"Lcom/lolaspeak/lolaspeak/networking/model/practice/EpisodeData;", "", "id", "", "name", "", "duration", "", "video", "timeline", "", "Lcom/lolaspeak/lolaspeak/networking/model/practice/SegmentData;", "readAndSpeakOnly", "", "originalSoundTrack", "originalSoundTrackWithoutNative", "courseTitle", "courseEpisodesCount", "courseEpisodesOscarFinishedCount", "lastOscarQuality", "nativeVideo", "<init>", "(ILjava/lang/String;FLjava/lang/String;Ljava/util/List;ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;IILjava/lang/Float;Ljava/lang/String;)V", "getId", "()I", "getName", "()Ljava/lang/String;", "getDuration", "()F", "getVideo", "setVideo", "(Ljava/lang/String;)V", "getTimeline", "()Ljava/util/List;", "getReadAndSpeakOnly", "()Z", "getOriginalSoundTrack", "getOriginalSoundTrackWithoutNative", "getCourseTitle", "getCourseEpisodesCount", "getCourseEpisodesOscarFinishedCount", "getLastOscarQuality", "()Ljava/lang/Float;", "Ljava/lang/Float;", "getNativeVideo", "setNativeVideo", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "copy", "(ILjava/lang/String;FLjava/lang/String;Ljava/util/List;ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;IILjava/lang/Float;Ljava/lang/String;)Lcom/lolaspeak/lolaspeak/networking/model/practice/EpisodeData;", "equals", "other", "hashCode", "toString", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class EpisodeData {

    @SerializedName("course_episodes_count")
    private final int courseEpisodesCount;

    @SerializedName("course_episodes_oscar_finished_count")
    private final int courseEpisodesOscarFinishedCount;

    @SerializedName("course_title")
    private final String courseTitle;
    private final float duration;
    private final int id;

    @SerializedName("last_oscar_quality")
    private final Float lastOscarQuality;
    private final String name;

    @SerializedName("native_video")
    private String nativeVideo;

    @SerializedName("original_sound_track")
    private final String originalSoundTrack;

    @SerializedName("original_sound_track_without_native")
    private final String originalSoundTrackWithoutNative;

    @SerializedName("read_and_speak_only")
    private final boolean readAndSpeakOnly;
    private final List<SegmentData> timeline;
    private String video;

    public static /* synthetic */ EpisodeData copy$default(EpisodeData episodeData, int i, String str, float f, String str2, List list, boolean z, String str3, String str4, String str5, int i2, int i3, Float f2, String str6, int i4, Object obj) {
        if ((i4 & 1) != 0) {
            i = episodeData.id;
        }
        return episodeData.copy(i, (i4 & 2) != 0 ? episodeData.name : str, (i4 & 4) != 0 ? episodeData.duration : f, (i4 & 8) != 0 ? episodeData.video : str2, (i4 & 16) != 0 ? episodeData.timeline : list, (i4 & 32) != 0 ? episodeData.readAndSpeakOnly : z, (i4 & 64) != 0 ? episodeData.originalSoundTrack : str3, (i4 & 128) != 0 ? episodeData.originalSoundTrackWithoutNative : str4, (i4 & 256) != 0 ? episodeData.courseTitle : str5, (i4 & 512) != 0 ? episodeData.courseEpisodesCount : i2, (i4 & 1024) != 0 ? episodeData.courseEpisodesOscarFinishedCount : i3, (i4 & 2048) != 0 ? episodeData.lastOscarQuality : f2, (i4 & 4096) != 0 ? episodeData.nativeVideo : str6);
    }

    /* renamed from: component1, reason: from getter */
    public final int getId() {
        return this.id;
    }

    /* renamed from: component10, reason: from getter */
    public final int getCourseEpisodesCount() {
        return this.courseEpisodesCount;
    }

    /* renamed from: component11, reason: from getter */
    public final int getCourseEpisodesOscarFinishedCount() {
        return this.courseEpisodesOscarFinishedCount;
    }

    /* renamed from: component12, reason: from getter */
    public final Float getLastOscarQuality() {
        return this.lastOscarQuality;
    }

    /* renamed from: component13, reason: from getter */
    public final String getNativeVideo() {
        return this.nativeVideo;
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
    public final String getVideo() {
        return this.video;
    }

    public final List<SegmentData> component5() {
        return this.timeline;
    }

    /* renamed from: component6, reason: from getter */
    public final boolean getReadAndSpeakOnly() {
        return this.readAndSpeakOnly;
    }

    /* renamed from: component7, reason: from getter */
    public final String getOriginalSoundTrack() {
        return this.originalSoundTrack;
    }

    /* renamed from: component8, reason: from getter */
    public final String getOriginalSoundTrackWithoutNative() {
        return this.originalSoundTrackWithoutNative;
    }

    /* renamed from: component9, reason: from getter */
    public final String getCourseTitle() {
        return this.courseTitle;
    }

    public final EpisodeData copy(int id, String name, float duration, String video, List<SegmentData> timeline, boolean readAndSpeakOnly, String originalSoundTrack, String originalSoundTrackWithoutNative, String courseTitle, int courseEpisodesCount, int courseEpisodesOscarFinishedCount, Float lastOscarQuality, String nativeVideo) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(timeline, "timeline");
        return new EpisodeData(id, name, duration, video, timeline, readAndSpeakOnly, originalSoundTrack, originalSoundTrackWithoutNative, courseTitle, courseEpisodesCount, courseEpisodesOscarFinishedCount, lastOscarQuality, nativeVideo);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof EpisodeData)) {
            return false;
        }
        EpisodeData episodeData = (EpisodeData) other;
        return this.id == episodeData.id && Intrinsics.areEqual(this.name, episodeData.name) && Float.compare(this.duration, episodeData.duration) == 0 && Intrinsics.areEqual(this.video, episodeData.video) && Intrinsics.areEqual(this.timeline, episodeData.timeline) && this.readAndSpeakOnly == episodeData.readAndSpeakOnly && Intrinsics.areEqual(this.originalSoundTrack, episodeData.originalSoundTrack) && Intrinsics.areEqual(this.originalSoundTrackWithoutNative, episodeData.originalSoundTrackWithoutNative) && Intrinsics.areEqual(this.courseTitle, episodeData.courseTitle) && this.courseEpisodesCount == episodeData.courseEpisodesCount && this.courseEpisodesOscarFinishedCount == episodeData.courseEpisodesOscarFinishedCount && Intrinsics.areEqual((Object) this.lastOscarQuality, (Object) episodeData.lastOscarQuality) && Intrinsics.areEqual(this.nativeVideo, episodeData.nativeVideo);
    }

    public int hashCode() {
        int hashCode = ((((Integer.hashCode(this.id) * 31) + this.name.hashCode()) * 31) + Float.hashCode(this.duration)) * 31;
        String str = this.video;
        int hashCode2 = (((((hashCode + (str == null ? 0 : str.hashCode())) * 31) + this.timeline.hashCode()) * 31) + Boolean.hashCode(this.readAndSpeakOnly)) * 31;
        String str2 = this.originalSoundTrack;
        int hashCode3 = (hashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.originalSoundTrackWithoutNative;
        int hashCode4 = (hashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.courseTitle;
        int hashCode5 = (((((hashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31) + Integer.hashCode(this.courseEpisodesCount)) * 31) + Integer.hashCode(this.courseEpisodesOscarFinishedCount)) * 31;
        Float f = this.lastOscarQuality;
        int hashCode6 = (hashCode5 + (f == null ? 0 : f.hashCode())) * 31;
        String str5 = this.nativeVideo;
        return hashCode6 + (str5 != null ? str5.hashCode() : 0);
    }

    public String toString() {
        return "EpisodeData(id=" + this.id + ", name=" + this.name + ", duration=" + this.duration + ", video=" + this.video + ", timeline=" + this.timeline + ", readAndSpeakOnly=" + this.readAndSpeakOnly + ", originalSoundTrack=" + this.originalSoundTrack + ", originalSoundTrackWithoutNative=" + this.originalSoundTrackWithoutNative + ", courseTitle=" + this.courseTitle + ", courseEpisodesCount=" + this.courseEpisodesCount + ", courseEpisodesOscarFinishedCount=" + this.courseEpisodesOscarFinishedCount + ", lastOscarQuality=" + this.lastOscarQuality + ", nativeVideo=" + this.nativeVideo + ")";
    }

    public EpisodeData(int i, String name, float f, String str, List<SegmentData> timeline, boolean z, String str2, String str3, String str4, int i2, int i3, Float f2, String str5) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(timeline, "timeline");
        this.id = i;
        this.name = name;
        this.duration = f;
        this.video = str;
        this.timeline = timeline;
        this.readAndSpeakOnly = z;
        this.originalSoundTrack = str2;
        this.originalSoundTrackWithoutNative = str3;
        this.courseTitle = str4;
        this.courseEpisodesCount = i2;
        this.courseEpisodesOscarFinishedCount = i3;
        this.lastOscarQuality = f2;
        this.nativeVideo = str5;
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

    public final String getVideo() {
        return this.video;
    }

    public final void setVideo(String str) {
        this.video = str;
    }

    public final List<SegmentData> getTimeline() {
        return this.timeline;
    }

    public final boolean getReadAndSpeakOnly() {
        return this.readAndSpeakOnly;
    }

    public final String getOriginalSoundTrack() {
        return this.originalSoundTrack;
    }

    public final String getOriginalSoundTrackWithoutNative() {
        return this.originalSoundTrackWithoutNative;
    }

    public final String getCourseTitle() {
        return this.courseTitle;
    }

    public final int getCourseEpisodesCount() {
        return this.courseEpisodesCount;
    }

    public final int getCourseEpisodesOscarFinishedCount() {
        return this.courseEpisodesOscarFinishedCount;
    }

    public final Float getLastOscarQuality() {
        return this.lastOscarQuality;
    }

    public final String getNativeVideo() {
        return this.nativeVideo;
    }

    public final void setNativeVideo(String str) {
        this.nativeVideo = str;
    }
}
