package com.lolaspeak.lolaspeak.modules.journey.model;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: JourneyItem.kt */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\bL\b\u0086\b\u0018\u00002\u00020\u0001Bë\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\t\u001a\u00020\u0007\u0012\b\b\u0002\u0010\n\u001a\u00020\u0007\u0012\b\b\u0002\u0010\u000b\u001a\u00020\f\u0012\b\b\u0002\u0010\r\u001a\u00020\f\u0012\b\b\u0002\u0010\u000e\u001a\u00020\f\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\f\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u0011\u0012\b\b\u0002\u0010\u0012\u001a\u00020\f\u0012\b\b\u0002\u0010\u0013\u001a\u00020\u0007\u0012\b\b\u0002\u0010\u0014\u001a\u00020\f\u0012\b\b\u0002\u0010\u0015\u001a\u00020\u0007\u0012\b\b\u0002\u0010\u0016\u001a\u00020\f\u0012\b\b\u0002\u0010\u0017\u001a\u00020\u0018\u0012\b\b\u0002\u0010\u0019\u001a\u00020\u0007\u0012\b\b\u0002\u0010\u001a\u001a\u00020\u0018\u0012\b\b\u0002\u0010\u001b\u001a\u00020\u0018\u0012\b\b\u0002\u0010\u001c\u001a\u00020\u0018\u0012\b\b\u0002\u0010\u001d\u001a\u00020\u0018\u0012\b\b\u0002\u0010\u001e\u001a\u00020\u0018¢\u0006\u0004\b\u001f\u0010 J\t\u0010G\u001a\u00020\u0003HÆ\u0003J\t\u0010H\u001a\u00020\u0005HÆ\u0003J\t\u0010I\u001a\u00020\u0007HÆ\u0003J\t\u0010J\u001a\u00020\u0007HÆ\u0003J\t\u0010K\u001a\u00020\u0007HÆ\u0003J\t\u0010L\u001a\u00020\u0007HÆ\u0003J\t\u0010M\u001a\u00020\fHÆ\u0003J\t\u0010N\u001a\u00020\fHÆ\u0003J\t\u0010O\u001a\u00020\fHÆ\u0003J\u0010\u0010P\u001a\u0004\u0018\u00010\fHÆ\u0003¢\u0006\u0002\u00101J\t\u0010Q\u001a\u00020\u0011HÆ\u0003J\t\u0010R\u001a\u00020\fHÆ\u0003J\t\u0010S\u001a\u00020\u0007HÆ\u0003J\t\u0010T\u001a\u00020\fHÆ\u0003J\t\u0010U\u001a\u00020\u0007HÆ\u0003J\t\u0010V\u001a\u00020\fHÆ\u0003J\t\u0010W\u001a\u00020\u0018HÆ\u0003J\t\u0010X\u001a\u00020\u0007HÆ\u0003J\t\u0010Y\u001a\u00020\u0018HÆ\u0003J\t\u0010Z\u001a\u00020\u0018HÆ\u0003J\t\u0010[\u001a\u00020\u0018HÆ\u0003J\t\u0010\\\u001a\u00020\u0018HÆ\u0003J\t\u0010]\u001a\u00020\u0018HÆ\u0003Jö\u0001\u0010^\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\u00072\b\b\u0002\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010\r\u001a\u00020\f2\b\b\u0002\u0010\u000e\u001a\u00020\f2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\f2\b\b\u0002\u0010\u0010\u001a\u00020\u00112\b\b\u0002\u0010\u0012\u001a\u00020\f2\b\b\u0002\u0010\u0013\u001a\u00020\u00072\b\b\u0002\u0010\u0014\u001a\u00020\f2\b\b\u0002\u0010\u0015\u001a\u00020\u00072\b\b\u0002\u0010\u0016\u001a\u00020\f2\b\b\u0002\u0010\u0017\u001a\u00020\u00182\b\b\u0002\u0010\u0019\u001a\u00020\u00072\b\b\u0002\u0010\u001a\u001a\u00020\u00182\b\b\u0002\u0010\u001b\u001a\u00020\u00182\b\b\u0002\u0010\u001c\u001a\u00020\u00182\b\b\u0002\u0010\u001d\u001a\u00020\u00182\b\b\u0002\u0010\u001e\u001a\u00020\u0018HÆ\u0001¢\u0006\u0002\u0010_J\u0013\u0010`\u001a\u00020\u00182\b\u0010a\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010b\u001a\u00020\fHÖ\u0001J\t\u0010c\u001a\u00020\u0007HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\"R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b'\u0010(R\u0011\u0010\b\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b)\u0010(R\u0011\u0010\t\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b*\u0010(R\u0011\u0010\n\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b+\u0010(R\u0011\u0010\u000b\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b,\u0010-R\u0011\u0010\r\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b.\u0010-R\u0011\u0010\u000e\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b/\u0010-R\u0015\u0010\u000f\u001a\u0004\u0018\u00010\f¢\u0006\n\n\u0002\u00102\u001a\u0004\b0\u00101R\u001a\u0010\u0010\u001a\u00020\u0011X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b3\u00104\"\u0004\b5\u00106R\u0011\u0010\u0012\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b7\u0010-R\u0011\u0010\u0013\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b8\u0010(R\u0011\u0010\u0014\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b9\u0010-R\u0011\u0010\u0015\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b:\u0010(R\u001a\u0010\u0016\u001a\u00020\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b;\u0010-\"\u0004\b<\u0010=R\u0011\u0010\u0017\u001a\u00020\u0018¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010>R\u0011\u0010\u0019\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b?\u0010(R\u0011\u0010\u001a\u001a\u00020\u0018¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010>R\u001a\u0010\u001b\u001a\u00020\u0018X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b@\u0010>\"\u0004\bA\u0010BR\u0011\u0010\u001c\u001a\u00020\u0018¢\u0006\b\n\u0000\u001a\u0004\bC\u0010>R\u0011\u0010\u001d\u001a\u00020\u0018¢\u0006\b\n\u0000\u001a\u0004\bD\u0010>R\u001a\u0010\u001e\u001a\u00020\u0018X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bE\u0010>\"\u0004\bF\u0010B¨\u0006d"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/journey/model/JourneyItem;", "", "type", "Lcom/lolaspeak/lolaspeak/modules/journey/model/JourneyItemType;", "state", "Lcom/lolaspeak/lolaspeak/modules/journey/model/JourneyItemState;", "coverImage", "", "coverVideo", "largePreviewImage", "largePreviewVideo", "id", "", "itemId", "unitId", "courseId", "trailType", "Lcom/lolaspeak/lolaspeak/modules/journey/model/JourneyItemTrailType;", "unitNumber", "unitName", "sectionNumber", "sectionName", "position", "isLoscarMode", "", "englishLevel", "isGuidedSpeaking", "started", "useReadAndSpeakMode", "improveEpisodesPronunciation", "showChangeFilter", "<init>", "(Lcom/lolaspeak/lolaspeak/modules/journey/model/JourneyItemType;Lcom/lolaspeak/lolaspeak/modules/journey/model/JourneyItemState;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;IIILjava/lang/Integer;Lcom/lolaspeak/lolaspeak/modules/journey/model/JourneyItemTrailType;ILjava/lang/String;ILjava/lang/String;IZLjava/lang/String;ZZZZZ)V", "getType", "()Lcom/lolaspeak/lolaspeak/modules/journey/model/JourneyItemType;", "getState", "()Lcom/lolaspeak/lolaspeak/modules/journey/model/JourneyItemState;", "setState", "(Lcom/lolaspeak/lolaspeak/modules/journey/model/JourneyItemState;)V", "getCoverImage", "()Ljava/lang/String;", "getCoverVideo", "getLargePreviewImage", "getLargePreviewVideo", "getId", "()I", "getItemId", "getUnitId", "getCourseId", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getTrailType", "()Lcom/lolaspeak/lolaspeak/modules/journey/model/JourneyItemTrailType;", "setTrailType", "(Lcom/lolaspeak/lolaspeak/modules/journey/model/JourneyItemTrailType;)V", "getUnitNumber", "getUnitName", "getSectionNumber", "getSectionName", "getPosition", "setPosition", "(I)V", "()Z", "getEnglishLevel", "getStarted", "setStarted", "(Z)V", "getUseReadAndSpeakMode", "getImproveEpisodesPronunciation", "getShowChangeFilter", "setShowChangeFilter", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component19", "component20", "component21", "component22", "component23", "copy", "(Lcom/lolaspeak/lolaspeak/modules/journey/model/JourneyItemType;Lcom/lolaspeak/lolaspeak/modules/journey/model/JourneyItemState;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;IIILjava/lang/Integer;Lcom/lolaspeak/lolaspeak/modules/journey/model/JourneyItemTrailType;ILjava/lang/String;ILjava/lang/String;IZLjava/lang/String;ZZZZZ)Lcom/lolaspeak/lolaspeak/modules/journey/model/JourneyItem;", "equals", "other", "hashCode", "toString", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class JourneyItem {
    private final Integer courseId;
    private final String coverImage;
    private final String coverVideo;
    private final String englishLevel;
    private final int id;
    private final boolean improveEpisodesPronunciation;
    private final boolean isGuidedSpeaking;
    private final boolean isLoscarMode;
    private final int itemId;
    private final String largePreviewImage;
    private final String largePreviewVideo;
    private int position;
    private final String sectionName;
    private final int sectionNumber;
    private boolean showChangeFilter;
    private boolean started;
    private JourneyItemState state;
    private JourneyItemTrailType trailType;
    private final JourneyItemType type;
    private final int unitId;
    private final String unitName;
    private final int unitNumber;
    private final boolean useReadAndSpeakMode;

    public static /* synthetic */ JourneyItem copy$default(JourneyItem journeyItem, JourneyItemType journeyItemType, JourneyItemState journeyItemState, String str, String str2, String str3, String str4, int i, int i2, int i3, Integer num, JourneyItemTrailType journeyItemTrailType, int i4, String str5, int i5, String str6, int i6, boolean z, String str7, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, int i7, Object obj) {
        boolean z7;
        boolean z8;
        JourneyItemType journeyItemType2 = (i7 & 1) != 0 ? journeyItem.type : journeyItemType;
        JourneyItemState journeyItemState2 = (i7 & 2) != 0 ? journeyItem.state : journeyItemState;
        String str8 = (i7 & 4) != 0 ? journeyItem.coverImage : str;
        String str9 = (i7 & 8) != 0 ? journeyItem.coverVideo : str2;
        String str10 = (i7 & 16) != 0 ? journeyItem.largePreviewImage : str3;
        String str11 = (i7 & 32) != 0 ? journeyItem.largePreviewVideo : str4;
        int i8 = (i7 & 64) != 0 ? journeyItem.id : i;
        int i9 = (i7 & 128) != 0 ? journeyItem.itemId : i2;
        int i10 = (i7 & 256) != 0 ? journeyItem.unitId : i3;
        Integer num2 = (i7 & 512) != 0 ? journeyItem.courseId : num;
        JourneyItemTrailType journeyItemTrailType2 = (i7 & 1024) != 0 ? journeyItem.trailType : journeyItemTrailType;
        int i11 = (i7 & 2048) != 0 ? journeyItem.unitNumber : i4;
        String str12 = (i7 & 4096) != 0 ? journeyItem.unitName : str5;
        int i12 = (i7 & 8192) != 0 ? journeyItem.sectionNumber : i5;
        JourneyItemType journeyItemType3 = journeyItemType2;
        String str13 = (i7 & 16384) != 0 ? journeyItem.sectionName : str6;
        int i13 = (i7 & 32768) != 0 ? journeyItem.position : i6;
        boolean z9 = (i7 & 65536) != 0 ? journeyItem.isLoscarMode : z;
        String str14 = (i7 & 131072) != 0 ? journeyItem.englishLevel : str7;
        boolean z10 = (i7 & 262144) != 0 ? journeyItem.isGuidedSpeaking : z2;
        boolean z11 = (i7 & 524288) != 0 ? journeyItem.started : z3;
        boolean z12 = (i7 & 1048576) != 0 ? journeyItem.useReadAndSpeakMode : z4;
        boolean z13 = (i7 & 2097152) != 0 ? journeyItem.improveEpisodesPronunciation : z5;
        if ((i7 & 4194304) != 0) {
            z8 = z13;
            z7 = journeyItem.showChangeFilter;
        } else {
            z7 = z6;
            z8 = z13;
        }
        return journeyItem.copy(journeyItemType3, journeyItemState2, str8, str9, str10, str11, i8, i9, i10, num2, journeyItemTrailType2, i11, str12, i12, str13, i13, z9, str14, z10, z11, z12, z8, z7);
    }

    /* renamed from: component1, reason: from getter */
    public final JourneyItemType getType() {
        return this.type;
    }

    /* renamed from: component10, reason: from getter */
    public final Integer getCourseId() {
        return this.courseId;
    }

    /* renamed from: component11, reason: from getter */
    public final JourneyItemTrailType getTrailType() {
        return this.trailType;
    }

    /* renamed from: component12, reason: from getter */
    public final int getUnitNumber() {
        return this.unitNumber;
    }

    /* renamed from: component13, reason: from getter */
    public final String getUnitName() {
        return this.unitName;
    }

    /* renamed from: component14, reason: from getter */
    public final int getSectionNumber() {
        return this.sectionNumber;
    }

    /* renamed from: component15, reason: from getter */
    public final String getSectionName() {
        return this.sectionName;
    }

    /* renamed from: component16, reason: from getter */
    public final int getPosition() {
        return this.position;
    }

    /* renamed from: component17, reason: from getter */
    public final boolean getIsLoscarMode() {
        return this.isLoscarMode;
    }

    /* renamed from: component18, reason: from getter */
    public final String getEnglishLevel() {
        return this.englishLevel;
    }

    /* renamed from: component19, reason: from getter */
    public final boolean getIsGuidedSpeaking() {
        return this.isGuidedSpeaking;
    }

    /* renamed from: component2, reason: from getter */
    public final JourneyItemState getState() {
        return this.state;
    }

    /* renamed from: component20, reason: from getter */
    public final boolean getStarted() {
        return this.started;
    }

    /* renamed from: component21, reason: from getter */
    public final boolean getUseReadAndSpeakMode() {
        return this.useReadAndSpeakMode;
    }

    /* renamed from: component22, reason: from getter */
    public final boolean getImproveEpisodesPronunciation() {
        return this.improveEpisodesPronunciation;
    }

    /* renamed from: component23, reason: from getter */
    public final boolean getShowChangeFilter() {
        return this.showChangeFilter;
    }

    /* renamed from: component3, reason: from getter */
    public final String getCoverImage() {
        return this.coverImage;
    }

    /* renamed from: component4, reason: from getter */
    public final String getCoverVideo() {
        return this.coverVideo;
    }

    /* renamed from: component5, reason: from getter */
    public final String getLargePreviewImage() {
        return this.largePreviewImage;
    }

    /* renamed from: component6, reason: from getter */
    public final String getLargePreviewVideo() {
        return this.largePreviewVideo;
    }

    /* renamed from: component7, reason: from getter */
    public final int getId() {
        return this.id;
    }

    /* renamed from: component8, reason: from getter */
    public final int getItemId() {
        return this.itemId;
    }

    /* renamed from: component9, reason: from getter */
    public final int getUnitId() {
        return this.unitId;
    }

    public final JourneyItem copy(JourneyItemType type, JourneyItemState state, String coverImage, String coverVideo, String largePreviewImage, String largePreviewVideo, int id, int itemId, int unitId, Integer courseId, JourneyItemTrailType trailType, int unitNumber, String unitName, int sectionNumber, String sectionName, int position, boolean isLoscarMode, String englishLevel, boolean isGuidedSpeaking, boolean started, boolean useReadAndSpeakMode, boolean improveEpisodesPronunciation, boolean showChangeFilter) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(coverImage, "coverImage");
        Intrinsics.checkNotNullParameter(coverVideo, "coverVideo");
        Intrinsics.checkNotNullParameter(largePreviewImage, "largePreviewImage");
        Intrinsics.checkNotNullParameter(largePreviewVideo, "largePreviewVideo");
        Intrinsics.checkNotNullParameter(trailType, "trailType");
        Intrinsics.checkNotNullParameter(unitName, "unitName");
        Intrinsics.checkNotNullParameter(sectionName, "sectionName");
        Intrinsics.checkNotNullParameter(englishLevel, "englishLevel");
        return new JourneyItem(type, state, coverImage, coverVideo, largePreviewImage, largePreviewVideo, id, itemId, unitId, courseId, trailType, unitNumber, unitName, sectionNumber, sectionName, position, isLoscarMode, englishLevel, isGuidedSpeaking, started, useReadAndSpeakMode, improveEpisodesPronunciation, showChangeFilter);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof JourneyItem)) {
            return false;
        }
        JourneyItem journeyItem = (JourneyItem) other;
        return this.type == journeyItem.type && this.state == journeyItem.state && Intrinsics.areEqual(this.coverImage, journeyItem.coverImage) && Intrinsics.areEqual(this.coverVideo, journeyItem.coverVideo) && Intrinsics.areEqual(this.largePreviewImage, journeyItem.largePreviewImage) && Intrinsics.areEqual(this.largePreviewVideo, journeyItem.largePreviewVideo) && this.id == journeyItem.id && this.itemId == journeyItem.itemId && this.unitId == journeyItem.unitId && Intrinsics.areEqual(this.courseId, journeyItem.courseId) && this.trailType == journeyItem.trailType && this.unitNumber == journeyItem.unitNumber && Intrinsics.areEqual(this.unitName, journeyItem.unitName) && this.sectionNumber == journeyItem.sectionNumber && Intrinsics.areEqual(this.sectionName, journeyItem.sectionName) && this.position == journeyItem.position && this.isLoscarMode == journeyItem.isLoscarMode && Intrinsics.areEqual(this.englishLevel, journeyItem.englishLevel) && this.isGuidedSpeaking == journeyItem.isGuidedSpeaking && this.started == journeyItem.started && this.useReadAndSpeakMode == journeyItem.useReadAndSpeakMode && this.improveEpisodesPronunciation == journeyItem.improveEpisodesPronunciation && this.showChangeFilter == journeyItem.showChangeFilter;
    }

    public int hashCode() {
        int hashCode = ((((((((((((((((this.type.hashCode() * 31) + this.state.hashCode()) * 31) + this.coverImage.hashCode()) * 31) + this.coverVideo.hashCode()) * 31) + this.largePreviewImage.hashCode()) * 31) + this.largePreviewVideo.hashCode()) * 31) + Integer.hashCode(this.id)) * 31) + Integer.hashCode(this.itemId)) * 31) + Integer.hashCode(this.unitId)) * 31;
        Integer num = this.courseId;
        return ((((((((((((((((((((((((((hashCode + (num == null ? 0 : num.hashCode())) * 31) + this.trailType.hashCode()) * 31) + Integer.hashCode(this.unitNumber)) * 31) + this.unitName.hashCode()) * 31) + Integer.hashCode(this.sectionNumber)) * 31) + this.sectionName.hashCode()) * 31) + Integer.hashCode(this.position)) * 31) + Boolean.hashCode(this.isLoscarMode)) * 31) + this.englishLevel.hashCode()) * 31) + Boolean.hashCode(this.isGuidedSpeaking)) * 31) + Boolean.hashCode(this.started)) * 31) + Boolean.hashCode(this.useReadAndSpeakMode)) * 31) + Boolean.hashCode(this.improveEpisodesPronunciation)) * 31) + Boolean.hashCode(this.showChangeFilter);
    }

    public String toString() {
        return "JourneyItem(type=" + this.type + ", state=" + this.state + ", coverImage=" + this.coverImage + ", coverVideo=" + this.coverVideo + ", largePreviewImage=" + this.largePreviewImage + ", largePreviewVideo=" + this.largePreviewVideo + ", id=" + this.id + ", itemId=" + this.itemId + ", unitId=" + this.unitId + ", courseId=" + this.courseId + ", trailType=" + this.trailType + ", unitNumber=" + this.unitNumber + ", unitName=" + this.unitName + ", sectionNumber=" + this.sectionNumber + ", sectionName=" + this.sectionName + ", position=" + this.position + ", isLoscarMode=" + this.isLoscarMode + ", englishLevel=" + this.englishLevel + ", isGuidedSpeaking=" + this.isGuidedSpeaking + ", started=" + this.started + ", useReadAndSpeakMode=" + this.useReadAndSpeakMode + ", improveEpisodesPronunciation=" + this.improveEpisodesPronunciation + ", showChangeFilter=" + this.showChangeFilter + ")";
    }

    public JourneyItem(JourneyItemType type, JourneyItemState state, String coverImage, String coverVideo, String largePreviewImage, String largePreviewVideo, int i, int i2, int i3, Integer num, JourneyItemTrailType trailType, int i4, String unitName, int i5, String sectionName, int i6, boolean z, String englishLevel, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(coverImage, "coverImage");
        Intrinsics.checkNotNullParameter(coverVideo, "coverVideo");
        Intrinsics.checkNotNullParameter(largePreviewImage, "largePreviewImage");
        Intrinsics.checkNotNullParameter(largePreviewVideo, "largePreviewVideo");
        Intrinsics.checkNotNullParameter(trailType, "trailType");
        Intrinsics.checkNotNullParameter(unitName, "unitName");
        Intrinsics.checkNotNullParameter(sectionName, "sectionName");
        Intrinsics.checkNotNullParameter(englishLevel, "englishLevel");
        this.type = type;
        this.state = state;
        this.coverImage = coverImage;
        this.coverVideo = coverVideo;
        this.largePreviewImage = largePreviewImage;
        this.largePreviewVideo = largePreviewVideo;
        this.id = i;
        this.itemId = i2;
        this.unitId = i3;
        this.courseId = num;
        this.trailType = trailType;
        this.unitNumber = i4;
        this.unitName = unitName;
        this.sectionNumber = i5;
        this.sectionName = sectionName;
        this.position = i6;
        this.isLoscarMode = z;
        this.englishLevel = englishLevel;
        this.isGuidedSpeaking = z2;
        this.started = z3;
        this.useReadAndSpeakMode = z4;
        this.improveEpisodesPronunciation = z5;
        this.showChangeFilter = z6;
    }

    /*  JADX ERROR: NullPointerException in pass: InitCodeVariables
        java.lang.NullPointerException
        */
    public /* synthetic */ JourneyItem(com.lolaspeak.lolaspeak.modules.journey.model.JourneyItemType r28, com.lolaspeak.lolaspeak.modules.journey.model.JourneyItemState r29, java.lang.String r30, java.lang.String r31, java.lang.String r32, java.lang.String r33, int r34, int r35, int r36, java.lang.Integer r37, com.lolaspeak.lolaspeak.modules.journey.model.JourneyItemTrailType r38, int r39, java.lang.String r40, int r41, java.lang.String r42, int r43, boolean r44, java.lang.String r45, boolean r46, boolean r47, boolean r48, boolean r49, boolean r50, int r51, kotlin.jvm.internal.DefaultConstructorMarker r52) {
        /*
            Method dump skipped, instructions count: 212
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.modules.journey.model.JourneyItem.<init>(com.lolaspeak.lolaspeak.modules.journey.model.JourneyItemType, com.lolaspeak.lolaspeak.modules.journey.model.JourneyItemState, java.lang.String, java.lang.String, java.lang.String, java.lang.String, int, int, int, java.lang.Integer, com.lolaspeak.lolaspeak.modules.journey.model.JourneyItemTrailType, int, java.lang.String, int, java.lang.String, int, boolean, java.lang.String, boolean, boolean, boolean, boolean, boolean, int, kotlin.jvm.internal.DefaultConstructorMarker):void");
    }

    public final JourneyItemType getType() {
        return this.type;
    }

    public final JourneyItemState getState() {
        return this.state;
    }

    public final void setState(JourneyItemState journeyItemState) {
        Intrinsics.checkNotNullParameter(journeyItemState, "<set-?>");
        this.state = journeyItemState;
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

    public final int getId() {
        return this.id;
    }

    public final int getItemId() {
        return this.itemId;
    }

    public final int getUnitId() {
        return this.unitId;
    }

    public final Integer getCourseId() {
        return this.courseId;
    }

    public final JourneyItemTrailType getTrailType() {
        return this.trailType;
    }

    public final void setTrailType(JourneyItemTrailType journeyItemTrailType) {
        Intrinsics.checkNotNullParameter(journeyItemTrailType, "<set-?>");
        this.trailType = journeyItemTrailType;
    }

    public final int getUnitNumber() {
        return this.unitNumber;
    }

    public final String getUnitName() {
        return this.unitName;
    }

    public final int getSectionNumber() {
        return this.sectionNumber;
    }

    public final String getSectionName() {
        return this.sectionName;
    }

    public final int getPosition() {
        return this.position;
    }

    public final void setPosition(int i) {
        this.position = i;
    }

    public final boolean isLoscarMode() {
        return this.isLoscarMode;
    }

    public final String getEnglishLevel() {
        return this.englishLevel;
    }

    public final boolean isGuidedSpeaking() {
        return this.isGuidedSpeaking;
    }

    public final boolean getStarted() {
        return this.started;
    }

    public final void setStarted(boolean z) {
        this.started = z;
    }

    public final boolean getUseReadAndSpeakMode() {
        return this.useReadAndSpeakMode;
    }

    public final boolean getImproveEpisodesPronunciation() {
        return this.improveEpisodesPronunciation;
    }

    public final boolean getShowChangeFilter() {
        return this.showChangeFilter;
    }

    public final void setShowChangeFilter(boolean z) {
        this.showChangeFilter = z;
    }
}
