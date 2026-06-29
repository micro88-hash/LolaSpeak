package com.lolaspeak.lolaspeak.networking.model.episodeinfo;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.google.gson.annotations.SerializedName;
import com.lolaspeak.lolaspeak.networking.model.practice.SegmentData;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: FullEpisodeInfoData.kt */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b(\b\u0086\b\u0018\u00002\u00020\u0001B\u007f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\b\u0010\t\u001a\u0004\u0018\u00010\n\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u000e\u001a\u00020\u000f\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0005\u0012\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00150\u0014¢\u0006\u0004\b\u0016\u0010\u0017J\t\u0010+\u001a\u00020\u0003HÆ\u0003J\t\u0010,\u001a\u00020\u0005HÆ\u0003J\t\u0010-\u001a\u00020\u0003HÆ\u0003J\t\u0010.\u001a\u00020\u0005HÆ\u0003J\t\u0010/\u001a\u00020\u0003HÆ\u0003J\u000b\u00100\u001a\u0004\u0018\u00010\nHÆ\u0003J\t\u00101\u001a\u00020\fHÆ\u0003J\u000b\u00102\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u00103\u001a\u00020\u000fHÆ\u0003J\u000b\u00104\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u00105\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u00106\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000f\u00107\u001a\b\u0012\u0004\u0012\u00020\u00150\u0014HÆ\u0003J\u009b\u0001\u00108\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n2\b\b\u0002\u0010\u000b\u001a\u00020\f2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u000e\u001a\u00020\u000f2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00052\u000e\b\u0002\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00150\u0014HÆ\u0001J\u0013\u00109\u001a\u00020\u000f2\b\u0010:\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010;\u001a\u00020\u0003HÖ\u0001J\t\u0010<\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0016\u0010\u0006\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0019R\u0016\u0010\u0007\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001bR\u0016\u0010\b\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u0019R\u0013\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 R\u0011\u0010\u000b\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\"R\u0013\u0010\r\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b#\u0010\u001bR\u0016\u0010\u000e\u001a\u00020\u000f8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b$\u0010%R\u0018\u0010\u0010\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b&\u0010\u001bR\u0018\u0010\u0011\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b'\u0010\u001bR\u0018\u0010\u0012\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b(\u0010\u001bR\u0017\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00150\u0014¢\u0006\b\n\u0000\u001a\u0004\b)\u0010*¨\u0006="}, d2 = {"Lcom/lolaspeak/lolaspeak/networking/model/episodeinfo/FullEpisodeInfoData;", "", "id", "", "name", "", "courseId", "courseTitle", "tipsCount", "progress", "Lcom/lolaspeak/lolaspeak/networking/model/episodeinfo/EpisodeInfoProgress;", "duration", "", "video", "readAndSpeakOnly", "", "originalSoundTrack", "originalSoundTrackWithoutNative", "native_video", "timeline", "", "Lcom/lolaspeak/lolaspeak/networking/model/practice/SegmentData;", "<init>", "(ILjava/lang/String;ILjava/lang/String;ILcom/lolaspeak/lolaspeak/networking/model/episodeinfo/EpisodeInfoProgress;FLjava/lang/String;ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)V", "getId", "()I", "getName", "()Ljava/lang/String;", "getCourseId", "getCourseTitle", "getTipsCount", "getProgress", "()Lcom/lolaspeak/lolaspeak/networking/model/episodeinfo/EpisodeInfoProgress;", "getDuration", "()F", "getVideo", "getReadAndSpeakOnly", "()Z", "getOriginalSoundTrack", "getOriginalSoundTrackWithoutNative", "getNative_video", "getTimeline", "()Ljava/util/List;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "copy", "equals", "other", "hashCode", "toString", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class FullEpisodeInfoData {

    @SerializedName("course_id")
    private final int courseId;

    @SerializedName("course_title")
    private final String courseTitle;
    private final float duration;
    private final int id;
    private final String name;

    @SerializedName("native_video")
    private final String native_video;

    @SerializedName("original_sound_track")
    private final String originalSoundTrack;

    @SerializedName("original_sound_track_without_native")
    private final String originalSoundTrackWithoutNative;
    private final EpisodeInfoProgress progress;

    @SerializedName("read_and_speak_only")
    private final boolean readAndSpeakOnly;
    private final List<SegmentData> timeline;

    @SerializedName("tips_count")
    private final int tipsCount;
    private final String video;

    public static /* synthetic */ FullEpisodeInfoData copy$default(FullEpisodeInfoData fullEpisodeInfoData, int i, String str, int i2, String str2, int i3, EpisodeInfoProgress episodeInfoProgress, float f, String str3, boolean z, String str4, String str5, String str6, List list, int i4, Object obj) {
        if ((i4 & 1) != 0) {
            i = fullEpisodeInfoData.id;
        }
        return fullEpisodeInfoData.copy(i, (i4 & 2) != 0 ? fullEpisodeInfoData.name : str, (i4 & 4) != 0 ? fullEpisodeInfoData.courseId : i2, (i4 & 8) != 0 ? fullEpisodeInfoData.courseTitle : str2, (i4 & 16) != 0 ? fullEpisodeInfoData.tipsCount : i3, (i4 & 32) != 0 ? fullEpisodeInfoData.progress : episodeInfoProgress, (i4 & 64) != 0 ? fullEpisodeInfoData.duration : f, (i4 & 128) != 0 ? fullEpisodeInfoData.video : str3, (i4 & 256) != 0 ? fullEpisodeInfoData.readAndSpeakOnly : z, (i4 & 512) != 0 ? fullEpisodeInfoData.originalSoundTrack : str4, (i4 & 1024) != 0 ? fullEpisodeInfoData.originalSoundTrackWithoutNative : str5, (i4 & 2048) != 0 ? fullEpisodeInfoData.native_video : str6, (i4 & 4096) != 0 ? fullEpisodeInfoData.timeline : list);
    }

    /* renamed from: component1, reason: from getter */
    public final int getId() {
        return this.id;
    }

    /* renamed from: component10, reason: from getter */
    public final String getOriginalSoundTrack() {
        return this.originalSoundTrack;
    }

    /* renamed from: component11, reason: from getter */
    public final String getOriginalSoundTrackWithoutNative() {
        return this.originalSoundTrackWithoutNative;
    }

    /* renamed from: component12, reason: from getter */
    public final String getNative_video() {
        return this.native_video;
    }

    public final List<SegmentData> component13() {
        return this.timeline;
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

    /* renamed from: component7, reason: from getter */
    public final float getDuration() {
        return this.duration;
    }

    /* renamed from: component8, reason: from getter */
    public final String getVideo() {
        return this.video;
    }

    /* renamed from: component9, reason: from getter */
    public final boolean getReadAndSpeakOnly() {
        return this.readAndSpeakOnly;
    }

    public final FullEpisodeInfoData copy(int id, String name, int courseId, String courseTitle, int tipsCount, EpisodeInfoProgress progress, float duration, String video, boolean readAndSpeakOnly, String originalSoundTrack, String originalSoundTrackWithoutNative, String native_video, List<SegmentData> timeline) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(courseTitle, "courseTitle");
        Intrinsics.checkNotNullParameter(timeline, "timeline");
        return new FullEpisodeInfoData(id, name, courseId, courseTitle, tipsCount, progress, duration, video, readAndSpeakOnly, originalSoundTrack, originalSoundTrackWithoutNative, native_video, timeline);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FullEpisodeInfoData)) {
            return false;
        }
        FullEpisodeInfoData fullEpisodeInfoData = (FullEpisodeInfoData) other;
        return this.id == fullEpisodeInfoData.id && Intrinsics.areEqual(this.name, fullEpisodeInfoData.name) && this.courseId == fullEpisodeInfoData.courseId && Intrinsics.areEqual(this.courseTitle, fullEpisodeInfoData.courseTitle) && this.tipsCount == fullEpisodeInfoData.tipsCount && Intrinsics.areEqual(this.progress, fullEpisodeInfoData.progress) && Float.compare(this.duration, fullEpisodeInfoData.duration) == 0 && Intrinsics.areEqual(this.video, fullEpisodeInfoData.video) && this.readAndSpeakOnly == fullEpisodeInfoData.readAndSpeakOnly && Intrinsics.areEqual(this.originalSoundTrack, fullEpisodeInfoData.originalSoundTrack) && Intrinsics.areEqual(this.originalSoundTrackWithoutNative, fullEpisodeInfoData.originalSoundTrackWithoutNative) && Intrinsics.areEqual(this.native_video, fullEpisodeInfoData.native_video) && Intrinsics.areEqual(this.timeline, fullEpisodeInfoData.timeline);
    }

    public int hashCode() {
        int hashCode = ((((((((Integer.hashCode(this.id) * 31) + this.name.hashCode()) * 31) + Integer.hashCode(this.courseId)) * 31) + this.courseTitle.hashCode()) * 31) + Integer.hashCode(this.tipsCount)) * 31;
        EpisodeInfoProgress episodeInfoProgress = this.progress;
        int hashCode2 = (((hashCode + (episodeInfoProgress == null ? 0 : episodeInfoProgress.hashCode())) * 31) + Float.hashCode(this.duration)) * 31;
        String str = this.video;
        int hashCode3 = (((hashCode2 + (str == null ? 0 : str.hashCode())) * 31) + Boolean.hashCode(this.readAndSpeakOnly)) * 31;
        String str2 = this.originalSoundTrack;
        int hashCode4 = (hashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.originalSoundTrackWithoutNative;
        int hashCode5 = (hashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.native_video;
        return ((hashCode5 + (str4 != null ? str4.hashCode() : 0)) * 31) + this.timeline.hashCode();
    }

    public String toString() {
        return "FullEpisodeInfoData(id=" + this.id + ", name=" + this.name + ", courseId=" + this.courseId + ", courseTitle=" + this.courseTitle + ", tipsCount=" + this.tipsCount + ", progress=" + this.progress + ", duration=" + this.duration + ", video=" + this.video + ", readAndSpeakOnly=" + this.readAndSpeakOnly + ", originalSoundTrack=" + this.originalSoundTrack + ", originalSoundTrackWithoutNative=" + this.originalSoundTrackWithoutNative + ", native_video=" + this.native_video + ", timeline=" + this.timeline + ")";
    }

    public FullEpisodeInfoData(int i, String name, int i2, String courseTitle, int i3, EpisodeInfoProgress episodeInfoProgress, float f, String str, boolean z, String str2, String str3, String str4, List<SegmentData> timeline) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(courseTitle, "courseTitle");
        Intrinsics.checkNotNullParameter(timeline, "timeline");
        this.id = i;
        this.name = name;
        this.courseId = i2;
        this.courseTitle = courseTitle;
        this.tipsCount = i3;
        this.progress = episodeInfoProgress;
        this.duration = f;
        this.video = str;
        this.readAndSpeakOnly = z;
        this.originalSoundTrack = str2;
        this.originalSoundTrackWithoutNative = str3;
        this.native_video = str4;
        this.timeline = timeline;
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

    public final float getDuration() {
        return this.duration;
    }

    public final String getVideo() {
        return this.video;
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

    public final String getNative_video() {
        return this.native_video;
    }

    public final List<SegmentData> getTimeline() {
        return this.timeline;
    }
}
