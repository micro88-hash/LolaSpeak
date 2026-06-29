package com.lolaspeak.lolaspeak.networking.model.journey;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: JourneyUnitItem.kt */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b1\b\u0086\b\u0018\u00002\u00020\u0001B\u0095\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\f\u001a\u0004\u0018\u00010\r\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\r\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\r\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\r\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\u0014\u0010\u0015J\t\u0010)\u001a\u00020\u0003HÆ\u0003J\t\u0010*\u001a\u00020\u0003HÆ\u0003J\t\u0010+\u001a\u00020\u0006HÆ\u0003J\t\u0010,\u001a\u00020\u0006HÆ\u0003J\u000b\u0010-\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u0010.\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u0010/\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u00100\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u0010\u00101\u001a\u0004\u0018\u00010\rHÆ\u0003¢\u0006\u0002\u0010 J\u0010\u00102\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010#J\u000b\u00103\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u0010\u00104\u001a\u0004\u0018\u00010\rHÆ\u0003¢\u0006\u0002\u0010 J\u0010\u00105\u001a\u0004\u0018\u00010\rHÆ\u0003¢\u0006\u0002\u0010 J\u0010\u00106\u001a\u0004\u0018\u00010\rHÆ\u0003¢\u0006\u0002\u0010 J\u0010\u00107\u001a\u0004\u0018\u00010\rHÆ\u0003¢\u0006\u0002\u0010 Jº\u0001\u00108\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u00062\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\rHÆ\u0001¢\u0006\u0002\u00109J\u0013\u0010:\u001a\u00020\r2\b\u0010;\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010<\u001a\u00020\u0003HÖ\u0001J\t\u0010=\u001a\u00020\u0006HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0016\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0017R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0011\u0010\u0007\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001aR\u0018\u0010\b\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001aR\u0018\u0010\t\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001aR\u0018\u0010\n\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001aR\u0018\u0010\u000b\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u001aR\u001a\u0010\f\u001a\u0004\u0018\u00010\r8\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010!\u001a\u0004\b\f\u0010 R\u001a\u0010\u000e\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010$\u001a\u0004\b\"\u0010#R\u0018\u0010\u000f\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b%\u0010\u001aR\u001a\u0010\u0010\u001a\u0004\u0018\u00010\r8\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010!\u001a\u0004\b\u0010\u0010 R\u0015\u0010\u0011\u001a\u0004\u0018\u00010\r¢\u0006\n\n\u0002\u0010!\u001a\u0004\b&\u0010 R\u001a\u0010\u0012\u001a\u0004\u0018\u00010\r8\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010!\u001a\u0004\b'\u0010 R\u001a\u0010\u0013\u001a\u0004\u0018\u00010\r8\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010!\u001a\u0004\b(\u0010 ¨\u0006>"}, d2 = {"Lcom/lolaspeak/lolaspeak/networking/model/journey/JourneyUnitItem;", "", "id", "", "itemId", "type", "", "state", "coverImage", "coverVideo", "largePreviewImage", "largePreviewVideo", "isLoscarMode", "", "courseId", "englishLevel", "isGuidedSpeaking", "started", "useReadAndSpeakMode", "improveEpisodesPronunciation", "<init>", "(IILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;)V", "getId", "()I", "getItemId", "getType", "()Ljava/lang/String;", "getState", "getCoverImage", "getCoverVideo", "getLargePreviewImage", "getLargePreviewVideo", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getCourseId", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getEnglishLevel", "getStarted", "getUseReadAndSpeakMode", "getImproveEpisodesPronunciation", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "copy", "(IILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;)Lcom/lolaspeak/lolaspeak/networking/model/journey/JourneyUnitItem;", "equals", "other", "hashCode", "toString", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class JourneyUnitItem {

    @SerializedName("course_id")
    private final Integer courseId;

    @SerializedName("cover_image")
    private final String coverImage;

    @SerializedName("cover_video")
    private final String coverVideo;

    @SerializedName("english_level")
    private final String englishLevel;
    private final int id;

    @SerializedName("improve_episodes_pronunciation")
    private final Boolean improveEpisodesPronunciation;

    @SerializedName("is_guided_speaking")
    private final Boolean isGuidedSpeaking;

    @SerializedName("is_loscar_mode")
    private final Boolean isLoscarMode;

    @SerializedName(FirebaseAnalytics.Param.ITEM_ID)
    private final int itemId;

    @SerializedName("large_preview_image")
    private final String largePreviewImage;

    @SerializedName("large_preview_video")
    private final String largePreviewVideo;
    private final Boolean started;
    private final String state;
    private final String type;

    @SerializedName("use_read_and_speak_mode")
    private final Boolean useReadAndSpeakMode;

    /* renamed from: component1, reason: from getter */
    public final int getId() {
        return this.id;
    }

    /* renamed from: component10, reason: from getter */
    public final Integer getCourseId() {
        return this.courseId;
    }

    /* renamed from: component11, reason: from getter */
    public final String getEnglishLevel() {
        return this.englishLevel;
    }

    /* renamed from: component12, reason: from getter */
    public final Boolean getIsGuidedSpeaking() {
        return this.isGuidedSpeaking;
    }

    /* renamed from: component13, reason: from getter */
    public final Boolean getStarted() {
        return this.started;
    }

    /* renamed from: component14, reason: from getter */
    public final Boolean getUseReadAndSpeakMode() {
        return this.useReadAndSpeakMode;
    }

    /* renamed from: component15, reason: from getter */
    public final Boolean getImproveEpisodesPronunciation() {
        return this.improveEpisodesPronunciation;
    }

    /* renamed from: component2, reason: from getter */
    public final int getItemId() {
        return this.itemId;
    }

    /* renamed from: component3, reason: from getter */
    public final String getType() {
        return this.type;
    }

    /* renamed from: component4, reason: from getter */
    public final String getState() {
        return this.state;
    }

    /* renamed from: component5, reason: from getter */
    public final String getCoverImage() {
        return this.coverImage;
    }

    /* renamed from: component6, reason: from getter */
    public final String getCoverVideo() {
        return this.coverVideo;
    }

    /* renamed from: component7, reason: from getter */
    public final String getLargePreviewImage() {
        return this.largePreviewImage;
    }

    /* renamed from: component8, reason: from getter */
    public final String getLargePreviewVideo() {
        return this.largePreviewVideo;
    }

    /* renamed from: component9, reason: from getter */
    public final Boolean getIsLoscarMode() {
        return this.isLoscarMode;
    }

    public final JourneyUnitItem copy(int id, int itemId, String type, String state, String coverImage, String coverVideo, String largePreviewImage, String largePreviewVideo, Boolean isLoscarMode, Integer courseId, String englishLevel, Boolean isGuidedSpeaking, Boolean started, Boolean useReadAndSpeakMode, Boolean improveEpisodesPronunciation) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(state, "state");
        return new JourneyUnitItem(id, itemId, type, state, coverImage, coverVideo, largePreviewImage, largePreviewVideo, isLoscarMode, courseId, englishLevel, isGuidedSpeaking, started, useReadAndSpeakMode, improveEpisodesPronunciation);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof JourneyUnitItem)) {
            return false;
        }
        JourneyUnitItem journeyUnitItem = (JourneyUnitItem) other;
        return this.id == journeyUnitItem.id && this.itemId == journeyUnitItem.itemId && Intrinsics.areEqual(this.type, journeyUnitItem.type) && Intrinsics.areEqual(this.state, journeyUnitItem.state) && Intrinsics.areEqual(this.coverImage, journeyUnitItem.coverImage) && Intrinsics.areEqual(this.coverVideo, journeyUnitItem.coverVideo) && Intrinsics.areEqual(this.largePreviewImage, journeyUnitItem.largePreviewImage) && Intrinsics.areEqual(this.largePreviewVideo, journeyUnitItem.largePreviewVideo) && Intrinsics.areEqual(this.isLoscarMode, journeyUnitItem.isLoscarMode) && Intrinsics.areEqual(this.courseId, journeyUnitItem.courseId) && Intrinsics.areEqual(this.englishLevel, journeyUnitItem.englishLevel) && Intrinsics.areEqual(this.isGuidedSpeaking, journeyUnitItem.isGuidedSpeaking) && Intrinsics.areEqual(this.started, journeyUnitItem.started) && Intrinsics.areEqual(this.useReadAndSpeakMode, journeyUnitItem.useReadAndSpeakMode) && Intrinsics.areEqual(this.improveEpisodesPronunciation, journeyUnitItem.improveEpisodesPronunciation);
    }

    public int hashCode() {
        int hashCode = ((((((Integer.hashCode(this.id) * 31) + Integer.hashCode(this.itemId)) * 31) + this.type.hashCode()) * 31) + this.state.hashCode()) * 31;
        String str = this.coverImage;
        int hashCode2 = (hashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.coverVideo;
        int hashCode3 = (hashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.largePreviewImage;
        int hashCode4 = (hashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.largePreviewVideo;
        int hashCode5 = (hashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        Boolean bool = this.isLoscarMode;
        int hashCode6 = (hashCode5 + (bool == null ? 0 : bool.hashCode())) * 31;
        Integer num = this.courseId;
        int hashCode7 = (hashCode6 + (num == null ? 0 : num.hashCode())) * 31;
        String str5 = this.englishLevel;
        int hashCode8 = (hashCode7 + (str5 == null ? 0 : str5.hashCode())) * 31;
        Boolean bool2 = this.isGuidedSpeaking;
        int hashCode9 = (hashCode8 + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        Boolean bool3 = this.started;
        int hashCode10 = (hashCode9 + (bool3 == null ? 0 : bool3.hashCode())) * 31;
        Boolean bool4 = this.useReadAndSpeakMode;
        int hashCode11 = (hashCode10 + (bool4 == null ? 0 : bool4.hashCode())) * 31;
        Boolean bool5 = this.improveEpisodesPronunciation;
        return hashCode11 + (bool5 != null ? bool5.hashCode() : 0);
    }

    public String toString() {
        return "JourneyUnitItem(id=" + this.id + ", itemId=" + this.itemId + ", type=" + this.type + ", state=" + this.state + ", coverImage=" + this.coverImage + ", coverVideo=" + this.coverVideo + ", largePreviewImage=" + this.largePreviewImage + ", largePreviewVideo=" + this.largePreviewVideo + ", isLoscarMode=" + this.isLoscarMode + ", courseId=" + this.courseId + ", englishLevel=" + this.englishLevel + ", isGuidedSpeaking=" + this.isGuidedSpeaking + ", started=" + this.started + ", useReadAndSpeakMode=" + this.useReadAndSpeakMode + ", improveEpisodesPronunciation=" + this.improveEpisodesPronunciation + ")";
    }

    public JourneyUnitItem(int i, int i2, String type, String state, String str, String str2, String str3, String str4, Boolean bool, Integer num, String str5, Boolean bool2, Boolean bool3, Boolean bool4, Boolean bool5) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(state, "state");
        this.id = i;
        this.itemId = i2;
        this.type = type;
        this.state = state;
        this.coverImage = str;
        this.coverVideo = str2;
        this.largePreviewImage = str3;
        this.largePreviewVideo = str4;
        this.isLoscarMode = bool;
        this.courseId = num;
        this.englishLevel = str5;
        this.isGuidedSpeaking = bool2;
        this.started = bool3;
        this.useReadAndSpeakMode = bool4;
        this.improveEpisodesPronunciation = bool5;
    }

    public final int getId() {
        return this.id;
    }

    public final int getItemId() {
        return this.itemId;
    }

    public final String getType() {
        return this.type;
    }

    public final String getState() {
        return this.state;
    }

    public final String getCoverImage() {
        return this.coverImage;
    }

    public final String getCoverVideo() {
        return this.coverVideo;
    }

    public final String getLargePreviewImage() {
        return this.largePreviewImage;
    }

    public final String getLargePreviewVideo() {
        return this.largePreviewVideo;
    }

    public final Boolean isLoscarMode() {
        return this.isLoscarMode;
    }

    public final Integer getCourseId() {
        return this.courseId;
    }

    public final String getEnglishLevel() {
        return this.englishLevel;
    }

    public final Boolean isGuidedSpeaking() {
        return this.isGuidedSpeaking;
    }

    public final Boolean getStarted() {
        return this.started;
    }

    public final Boolean getUseReadAndSpeakMode() {
        return this.useReadAndSpeakMode;
    }

    public final Boolean getImproveEpisodesPronunciation() {
        return this.improveEpisodesPronunciation;
    }
}
