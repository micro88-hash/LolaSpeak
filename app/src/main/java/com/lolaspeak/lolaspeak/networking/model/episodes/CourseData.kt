package com.lolaspeak.lolaspeak.networking.model.episodes;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.google.gson.annotations.SerializedName;
import com.mixpanel.android.util.MPConstants;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: CourseData.kt */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u001a\n\u0002\u0010\u0002\n\u0002\b\u0019\n\u0002\u0010\u0000\n\u0002\b\u0004\b\u0086\b\u0018\u0000 W2\u00020\u0001:\u0001WBÁ\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\u0006\u0010\n\u001a\u00020\u0003\u0012\u0006\u0010\u000b\u001a\u00020\u0003\u0012\u0006\u0010\f\u001a\u00020\u0003\u0012\u0006\u0010\r\u001a\u00020\u0003\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u000f\u001a\u00020\u0005\u0012\u0006\u0010\u0010\u001a\u00020\u0005\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0013\u001a\u00020\u0014\u0012\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00170\u0016\u0012\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00190\u0016\u0012\u0006\u0010\u001a\u001a\u00020\u0003\u0012\b\u0010\u001b\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u001c\u0010\u001dB\u0011\b\u0016\u0012\u0006\u0010\u001e\u001a\u00020\u001f¢\u0006\u0004\b\u001c\u0010 J\u0018\u00109\u001a\u00020:2\u0006\u0010\u001e\u001a\u00020\u001f2\u0006\u0010;\u001a\u00020\u0003H\u0016J\b\u0010<\u001a\u00020\u0003H\u0016J\t\u0010=\u001a\u00020\u0003HÆ\u0003J\t\u0010>\u001a\u00020\u0005HÆ\u0003J\u000b\u0010?\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010@\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010A\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010B\u001a\u00020\u0003HÆ\u0003J\t\u0010C\u001a\u00020\u0003HÆ\u0003J\t\u0010D\u001a\u00020\u0003HÆ\u0003J\t\u0010E\u001a\u00020\u0003HÆ\u0003J\t\u0010F\u001a\u00020\u0003HÆ\u0003J\u000b\u0010G\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010H\u001a\u00020\u0005HÆ\u0003J\t\u0010I\u001a\u00020\u0005HÆ\u0003J\u000b\u0010J\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010K\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010L\u001a\u00020\u0014HÆ\u0003J\u000f\u0010M\u001a\b\u0012\u0004\u0012\u00020\u00170\u0016HÆ\u0003J\u000f\u0010N\u001a\b\u0012\u0004\u0012\u00020\u00190\u0016HÆ\u0003J\t\u0010O\u001a\u00020\u0003HÆ\u0003J\u000b\u0010P\u001a\u0004\u0018\u00010\u0005HÆ\u0003Jë\u0001\u0010Q\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\t\u001a\u00020\u00032\b\b\u0002\u0010\n\u001a\u00020\u00032\b\b\u0002\u0010\u000b\u001a\u00020\u00032\b\b\u0002\u0010\f\u001a\u00020\u00032\b\b\u0002\u0010\r\u001a\u00020\u00032\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u000f\u001a\u00020\u00052\b\b\u0002\u0010\u0010\u001a\u00020\u00052\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0013\u001a\u00020\u00142\u000e\b\u0002\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00170\u00162\u000e\b\u0002\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00190\u00162\b\b\u0002\u0010\u001a\u001a\u00020\u00032\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010R\u001a\u00020\u00142\b\u0010S\u001a\u0004\u0018\u00010THÖ\u0003J\t\u0010U\u001a\u00020\u0003HÖ\u0001J\t\u0010V\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\"R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b#\u0010$R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b%\u0010$R\u0018\u0010\u0007\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b&\u0010$R\u0018\u0010\b\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b'\u0010$R\u0016\u0010\t\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b(\u0010\"R\u0016\u0010\n\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b)\u0010\"R\u0016\u0010\u000b\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b*\u0010\"R\u0016\u0010\f\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b+\u0010\"R\u0016\u0010\r\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b,\u0010\"R\u0018\u0010\u000e\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b-\u0010$R\u0011\u0010\u000f\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b.\u0010$R\u0016\u0010\u0010\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b/\u0010$R\u0018\u0010\u0011\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b0\u0010$R\u0018\u0010\u0012\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b1\u0010$R\u0016\u0010\u0013\u001a\u00020\u00148\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b2\u00103R\u0017\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00170\u0016¢\u0006\b\n\u0000\u001a\u0004\b4\u00105R\u0017\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00190\u0016¢\u0006\b\n\u0000\u001a\u0004\b6\u00105R\u0016\u0010\u001a\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b7\u0010\"R\u0018\u0010\u001b\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b8\u0010$¨\u0006X"}, d2 = {"Lcom/lolaspeak/lolaspeak/networking/model/episodes/CourseData;", "Landroid/os/Parcelable;", "id", "", "title", "", "background", "background_136_192", "courseCoverImage_136_192", "courseStatsAdvancedVocabulary", "courseStatsIdioms", "courseStatsPhrasalVerbs", "courseStatsSlang", "courseStatsTotalWords", "courseTitleImage_190_80", "description", "englishLevel", "overviewCoverImage_375_280", "overviewTitleImage_280_120", "hasOscar", "", "benefits", "", "Lcom/lolaspeak/lolaspeak/networking/model/episodes/Benefit;", "episodes", "Lcom/lolaspeak/lolaspeak/networking/model/episodes/EpisodePreview;", "nextEpisodePosition", "shareImage", "<init>", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;IIIIILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/util/List;Ljava/util/List;ILjava/lang/String;)V", "parcel", "Landroid/os/Parcel;", "(Landroid/os/Parcel;)V", "getId", "()I", "getTitle", "()Ljava/lang/String;", "getBackground", "getBackground_136_192", "getCourseCoverImage_136_192", "getCourseStatsAdvancedVocabulary", "getCourseStatsIdioms", "getCourseStatsPhrasalVerbs", "getCourseStatsSlang", "getCourseStatsTotalWords", "getCourseTitleImage_190_80", "getDescription", "getEnglishLevel", "getOverviewCoverImage_375_280", "getOverviewTitleImage_280_120", "getHasOscar", "()Z", "getBenefits", "()Ljava/util/List;", "getEpisodes", "getNextEpisodePosition", "getShareImage", "writeToParcel", "", "flags", "describeContents", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component19", "component20", "copy", "equals", "other", "", "hashCode", "toString", "CREATOR", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class CourseData implements Parcelable {

    /* renamed from: CREATOR, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final String background;

    @SerializedName("background_136_192")
    private final String background_136_192;
    private final List<Benefit> benefits;

    @SerializedName("course_cover_image_136_192")
    private final String courseCoverImage_136_192;

    @SerializedName("course_stats_advanced_vocabulary")
    private final int courseStatsAdvancedVocabulary;

    @SerializedName("course_stats_idioms")
    private final int courseStatsIdioms;

    @SerializedName("course_stats_phrasal_verbs")
    private final int courseStatsPhrasalVerbs;

    @SerializedName("course_stats_slang")
    private final int courseStatsSlang;

    @SerializedName("course_stats_total_words")
    private final int courseStatsTotalWords;

    @SerializedName("course_title_image_190_80")
    private final String courseTitleImage_190_80;
    private final String description;

    @SerializedName("english_level")
    private final String englishLevel;
    private final List<EpisodePreview> episodes;

    @SerializedName("has_oscar")
    private final boolean hasOscar;
    private final int id;

    @SerializedName("next_episode_position")
    private final int nextEpisodePosition;

    @SerializedName("overview_cover_image_375_280")
    private final String overviewCoverImage_375_280;

    @SerializedName("overview_title_image_280_120")
    private final String overviewTitleImage_280_120;

    @SerializedName("share_image")
    private final String shareImage;
    private final String title;

    public static /* synthetic */ CourseData copy$default(CourseData courseData, int i, String str, String str2, String str3, String str4, int i2, int i3, int i4, int i5, int i6, String str5, String str6, String str7, String str8, String str9, boolean z, List list, List list2, int i7, String str10, int i8, Object obj) {
        String str11;
        int i9;
        int i10 = (i8 & 1) != 0 ? courseData.id : i;
        String str12 = (i8 & 2) != 0 ? courseData.title : str;
        String str13 = (i8 & 4) != 0 ? courseData.background : str2;
        String str14 = (i8 & 8) != 0 ? courseData.background_136_192 : str3;
        String str15 = (i8 & 16) != 0 ? courseData.courseCoverImage_136_192 : str4;
        int i11 = (i8 & 32) != 0 ? courseData.courseStatsAdvancedVocabulary : i2;
        int i12 = (i8 & 64) != 0 ? courseData.courseStatsIdioms : i3;
        int i13 = (i8 & 128) != 0 ? courseData.courseStatsPhrasalVerbs : i4;
        int i14 = (i8 & 256) != 0 ? courseData.courseStatsSlang : i5;
        int i15 = (i8 & 512) != 0 ? courseData.courseStatsTotalWords : i6;
        String str16 = (i8 & 1024) != 0 ? courseData.courseTitleImage_190_80 : str5;
        String str17 = (i8 & 2048) != 0 ? courseData.description : str6;
        String str18 = (i8 & 4096) != 0 ? courseData.englishLevel : str7;
        String str19 = (i8 & 8192) != 0 ? courseData.overviewCoverImage_375_280 : str8;
        int i16 = i10;
        String str20 = (i8 & 16384) != 0 ? courseData.overviewTitleImage_280_120 : str9;
        boolean z2 = (i8 & 32768) != 0 ? courseData.hasOscar : z;
        List list3 = (i8 & 65536) != 0 ? courseData.benefits : list;
        List list4 = (i8 & 131072) != 0 ? courseData.episodes : list2;
        int i17 = (i8 & 262144) != 0 ? courseData.nextEpisodePosition : i7;
        if ((i8 & 524288) != 0) {
            i9 = i17;
            str11 = courseData.shareImage;
        } else {
            str11 = str10;
            i9 = i17;
        }
        return courseData.copy(i16, str12, str13, str14, str15, i11, i12, i13, i14, i15, str16, str17, str18, str19, str20, z2, list3, list4, i9, str11);
    }

    /* renamed from: component1, reason: from getter */
    public final int getId() {
        return this.id;
    }

    /* renamed from: component10, reason: from getter */
    public final int getCourseStatsTotalWords() {
        return this.courseStatsTotalWords;
    }

    /* renamed from: component11, reason: from getter */
    public final String getCourseTitleImage_190_80() {
        return this.courseTitleImage_190_80;
    }

    /* renamed from: component12, reason: from getter */
    public final String getDescription() {
        return this.description;
    }

    /* renamed from: component13, reason: from getter */
    public final String getEnglishLevel() {
        return this.englishLevel;
    }

    /* renamed from: component14, reason: from getter */
    public final String getOverviewCoverImage_375_280() {
        return this.overviewCoverImage_375_280;
    }

    /* renamed from: component15, reason: from getter */
    public final String getOverviewTitleImage_280_120() {
        return this.overviewTitleImage_280_120;
    }

    /* renamed from: component16, reason: from getter */
    public final boolean getHasOscar() {
        return this.hasOscar;
    }

    public final List<Benefit> component17() {
        return this.benefits;
    }

    public final List<EpisodePreview> component18() {
        return this.episodes;
    }

    /* renamed from: component19, reason: from getter */
    public final int getNextEpisodePosition() {
        return this.nextEpisodePosition;
    }

    /* renamed from: component2, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* renamed from: component20, reason: from getter */
    public final String getShareImage() {
        return this.shareImage;
    }

    /* renamed from: component3, reason: from getter */
    public final String getBackground() {
        return this.background;
    }

    /* renamed from: component4, reason: from getter */
    public final String getBackground_136_192() {
        return this.background_136_192;
    }

    /* renamed from: component5, reason: from getter */
    public final String getCourseCoverImage_136_192() {
        return this.courseCoverImage_136_192;
    }

    /* renamed from: component6, reason: from getter */
    public final int getCourseStatsAdvancedVocabulary() {
        return this.courseStatsAdvancedVocabulary;
    }

    /* renamed from: component7, reason: from getter */
    public final int getCourseStatsIdioms() {
        return this.courseStatsIdioms;
    }

    /* renamed from: component8, reason: from getter */
    public final int getCourseStatsPhrasalVerbs() {
        return this.courseStatsPhrasalVerbs;
    }

    /* renamed from: component9, reason: from getter */
    public final int getCourseStatsSlang() {
        return this.courseStatsSlang;
    }

    public final CourseData copy(int id, String title, String background, String background_136_192, String courseCoverImage_136_192, int courseStatsAdvancedVocabulary, int courseStatsIdioms, int courseStatsPhrasalVerbs, int courseStatsSlang, int courseStatsTotalWords, String courseTitleImage_190_80, String description, String englishLevel, String overviewCoverImage_375_280, String overviewTitleImage_280_120, boolean hasOscar, List<Benefit> benefits, List<EpisodePreview> episodes, int nextEpisodePosition, String shareImage) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(description, "description");
        Intrinsics.checkNotNullParameter(englishLevel, "englishLevel");
        Intrinsics.checkNotNullParameter(benefits, "benefits");
        Intrinsics.checkNotNullParameter(episodes, "episodes");
        return new CourseData(id, title, background, background_136_192, courseCoverImage_136_192, courseStatsAdvancedVocabulary, courseStatsIdioms, courseStatsPhrasalVerbs, courseStatsSlang, courseStatsTotalWords, courseTitleImage_190_80, description, englishLevel, overviewCoverImage_375_280, overviewTitleImage_280_120, hasOscar, benefits, episodes, nextEpisodePosition, shareImage);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CourseData)) {
            return false;
        }
        CourseData courseData = (CourseData) other;
        return this.id == courseData.id && Intrinsics.areEqual(this.title, courseData.title) && Intrinsics.areEqual(this.background, courseData.background) && Intrinsics.areEqual(this.background_136_192, courseData.background_136_192) && Intrinsics.areEqual(this.courseCoverImage_136_192, courseData.courseCoverImage_136_192) && this.courseStatsAdvancedVocabulary == courseData.courseStatsAdvancedVocabulary && this.courseStatsIdioms == courseData.courseStatsIdioms && this.courseStatsPhrasalVerbs == courseData.courseStatsPhrasalVerbs && this.courseStatsSlang == courseData.courseStatsSlang && this.courseStatsTotalWords == courseData.courseStatsTotalWords && Intrinsics.areEqual(this.courseTitleImage_190_80, courseData.courseTitleImage_190_80) && Intrinsics.areEqual(this.description, courseData.description) && Intrinsics.areEqual(this.englishLevel, courseData.englishLevel) && Intrinsics.areEqual(this.overviewCoverImage_375_280, courseData.overviewCoverImage_375_280) && Intrinsics.areEqual(this.overviewTitleImage_280_120, courseData.overviewTitleImage_280_120) && this.hasOscar == courseData.hasOscar && Intrinsics.areEqual(this.benefits, courseData.benefits) && Intrinsics.areEqual(this.episodes, courseData.episodes) && this.nextEpisodePosition == courseData.nextEpisodePosition && Intrinsics.areEqual(this.shareImage, courseData.shareImage);
    }

    public int hashCode() {
        int hashCode = ((Integer.hashCode(this.id) * 31) + this.title.hashCode()) * 31;
        String str = this.background;
        int hashCode2 = (hashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.background_136_192;
        int hashCode3 = (hashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.courseCoverImage_136_192;
        int hashCode4 = (((((((((((hashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31) + Integer.hashCode(this.courseStatsAdvancedVocabulary)) * 31) + Integer.hashCode(this.courseStatsIdioms)) * 31) + Integer.hashCode(this.courseStatsPhrasalVerbs)) * 31) + Integer.hashCode(this.courseStatsSlang)) * 31) + Integer.hashCode(this.courseStatsTotalWords)) * 31;
        String str4 = this.courseTitleImage_190_80;
        int hashCode5 = (((((hashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31) + this.description.hashCode()) * 31) + this.englishLevel.hashCode()) * 31;
        String str5 = this.overviewCoverImage_375_280;
        int hashCode6 = (hashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.overviewTitleImage_280_120;
        int hashCode7 = (((((((((hashCode6 + (str6 == null ? 0 : str6.hashCode())) * 31) + Boolean.hashCode(this.hasOscar)) * 31) + this.benefits.hashCode()) * 31) + this.episodes.hashCode()) * 31) + Integer.hashCode(this.nextEpisodePosition)) * 31;
        String str7 = this.shareImage;
        return hashCode7 + (str7 != null ? str7.hashCode() : 0);
    }

    public String toString() {
        return "CourseData(id=" + this.id + ", title=" + this.title + ", background=" + this.background + ", background_136_192=" + this.background_136_192 + ", courseCoverImage_136_192=" + this.courseCoverImage_136_192 + ", courseStatsAdvancedVocabulary=" + this.courseStatsAdvancedVocabulary + ", courseStatsIdioms=" + this.courseStatsIdioms + ", courseStatsPhrasalVerbs=" + this.courseStatsPhrasalVerbs + ", courseStatsSlang=" + this.courseStatsSlang + ", courseStatsTotalWords=" + this.courseStatsTotalWords + ", courseTitleImage_190_80=" + this.courseTitleImage_190_80 + ", description=" + this.description + ", englishLevel=" + this.englishLevel + ", overviewCoverImage_375_280=" + this.overviewCoverImage_375_280 + ", overviewTitleImage_280_120=" + this.overviewTitleImage_280_120 + ", hasOscar=" + this.hasOscar + ", benefits=" + this.benefits + ", episodes=" + this.episodes + ", nextEpisodePosition=" + this.nextEpisodePosition + ", shareImage=" + this.shareImage + ")";
    }

    public CourseData(int i, String title, String str, String str2, String str3, int i2, int i3, int i4, int i5, int i6, String str4, String description, String englishLevel, String str5, String str6, boolean z, List<Benefit> benefits, List<EpisodePreview> episodes, int i7, String str7) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(description, "description");
        Intrinsics.checkNotNullParameter(englishLevel, "englishLevel");
        Intrinsics.checkNotNullParameter(benefits, "benefits");
        Intrinsics.checkNotNullParameter(episodes, "episodes");
        this.id = i;
        this.title = title;
        this.background = str;
        this.background_136_192 = str2;
        this.courseCoverImage_136_192 = str3;
        this.courseStatsAdvancedVocabulary = i2;
        this.courseStatsIdioms = i3;
        this.courseStatsPhrasalVerbs = i4;
        this.courseStatsSlang = i5;
        this.courseStatsTotalWords = i6;
        this.courseTitleImage_190_80 = str4;
        this.description = description;
        this.englishLevel = englishLevel;
        this.overviewCoverImage_375_280 = str5;
        this.overviewTitleImage_280_120 = str6;
        this.hasOscar = z;
        this.benefits = benefits;
        this.episodes = episodes;
        this.nextEpisodePosition = i7;
        this.shareImage = str7;
    }

    public final int getId() {
        return this.id;
    }

    public final String getTitle() {
        return this.title;
    }

    public final String getBackground() {
        return this.background;
    }

    public final String getBackground_136_192() {
        return this.background_136_192;
    }

    public final String getCourseCoverImage_136_192() {
        return this.courseCoverImage_136_192;
    }

    public final int getCourseStatsAdvancedVocabulary() {
        return this.courseStatsAdvancedVocabulary;
    }

    public final int getCourseStatsIdioms() {
        return this.courseStatsIdioms;
    }

    public final int getCourseStatsPhrasalVerbs() {
        return this.courseStatsPhrasalVerbs;
    }

    public final int getCourseStatsSlang() {
        return this.courseStatsSlang;
    }

    public final int getCourseStatsTotalWords() {
        return this.courseStatsTotalWords;
    }

    public final String getCourseTitleImage_190_80() {
        return this.courseTitleImage_190_80;
    }

    public final String getDescription() {
        return this.description;
    }

    public final String getEnglishLevel() {
        return this.englishLevel;
    }

    public final String getOverviewCoverImage_375_280() {
        return this.overviewCoverImage_375_280;
    }

    public final String getOverviewTitleImage_280_120() {
        return this.overviewTitleImage_280_120;
    }

    public final boolean getHasOscar() {
        return this.hasOscar;
    }

    public final List<Benefit> getBenefits() {
        return this.benefits;
    }

    public final List<EpisodePreview> getEpisodes() {
        return this.episodes;
    }

    public final int getNextEpisodePosition() {
        return this.nextEpisodePosition;
    }

    public final String getShareImage() {
        return this.shareImage;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public CourseData(android.os.Parcel r24) {
        /*
            r23 = this;
            r0 = r24
            java.lang.String r1 = "parcel"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r0, r1)
            int r3 = r0.readInt()
            java.lang.String r1 = r0.readString()
            java.lang.String r2 = ""
            if (r1 != 0) goto L15
            r4 = r2
            goto L16
        L15:
            r4 = r1
        L16:
            java.lang.String r5 = r0.readString()
            java.lang.String r6 = r0.readString()
            java.lang.String r7 = r0.readString()
            int r8 = r0.readInt()
            int r9 = r0.readInt()
            int r10 = r0.readInt()
            int r11 = r0.readInt()
            int r12 = r0.readInt()
            java.lang.String r13 = r0.readString()
            java.lang.String r1 = r0.readString()
            if (r1 != 0) goto L42
            r14 = r2
            goto L43
        L42:
            r14 = r1
        L43:
            java.lang.String r1 = r0.readString()
            if (r1 != 0) goto L4b
            r15 = r2
            goto L4c
        L4b:
            r15 = r1
        L4c:
            java.lang.String r16 = r0.readString()
            java.lang.String r17 = r0.readString()
            byte r1 = r0.readByte()
            if (r1 == 0) goto L5c
            r1 = 1
            goto L5d
        L5c:
            r1 = 0
        L5d:
            r18 = r1
            com.lolaspeak.lolaspeak.networking.model.episodes.Benefit$CREATOR r1 = com.lolaspeak.lolaspeak.networking.model.episodes.Benefit.INSTANCE
            android.os.Parcelable$Creator r1 = (android.os.Parcelable.Creator) r1
            java.util.ArrayList r1 = r0.createTypedArrayList(r1)
            if (r1 == 0) goto L71
            java.lang.Iterable r1 = (java.lang.Iterable) r1
            java.util.List r1 = kotlin.collections.CollectionsKt.toList(r1)
            if (r1 != 0) goto L75
        L71:
            java.util.List r1 = kotlin.collections.CollectionsKt.emptyList()
        L75:
            r19 = r1
            com.lolaspeak.lolaspeak.networking.model.episodes.EpisodePreview$CREATOR r1 = com.lolaspeak.lolaspeak.networking.model.episodes.EpisodePreview.INSTANCE
            android.os.Parcelable$Creator r1 = (android.os.Parcelable.Creator) r1
            java.util.ArrayList r1 = r0.createTypedArrayList(r1)
            if (r1 == 0) goto L89
            java.lang.Iterable r1 = (java.lang.Iterable) r1
            java.util.List r1 = kotlin.collections.CollectionsKt.toList(r1)
            if (r1 != 0) goto L8d
        L89:
            java.util.List r1 = kotlin.collections.CollectionsKt.emptyList()
        L8d:
            r20 = r1
            int r21 = r0.readInt()
            java.lang.String r22 = r0.readString()
            r2 = r23
            r2.<init>(r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.networking.model.episodes.CourseData.<init>(android.os.Parcel):void");
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int flags) {
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        parcel.writeInt(this.id);
        parcel.writeString(this.title);
        parcel.writeString(this.background);
        parcel.writeString(this.background_136_192);
        parcel.writeString(this.courseCoverImage_136_192);
        parcel.writeInt(this.courseStatsAdvancedVocabulary);
        parcel.writeInt(this.courseStatsIdioms);
        parcel.writeInt(this.courseStatsPhrasalVerbs);
        parcel.writeInt(this.courseStatsSlang);
        parcel.writeInt(this.courseStatsTotalWords);
        parcel.writeString(this.courseTitleImage_190_80);
        parcel.writeString(this.description);
        parcel.writeString(this.englishLevel);
        parcel.writeString(this.overviewCoverImage_375_280);
        parcel.writeString(this.overviewTitleImage_280_120);
        parcel.writeByte(this.hasOscar ? (byte) 1 : (byte) 0);
        parcel.writeTypedList(this.benefits);
        parcel.writeTypedList(this.episodes);
        parcel.writeInt(this.nextEpisodePosition);
        parcel.writeString(this.shareImage);
    }

    /* compiled from: CourseData.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0007H\u0016J\u001d\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0016¢\u0006\u0002\u0010\f¨\u0006\r"}, d2 = {"Lcom/lolaspeak/lolaspeak/networking/model/episodes/CourseData$CREATOR;", "Landroid/os/Parcelable$Creator;", "Lcom/lolaspeak/lolaspeak/networking/model/episodes/CourseData;", "<init>", "()V", "createFromParcel", "parcel", "Landroid/os/Parcel;", "newArray", "", "size", "", "(I)[Lcom/lolaspeak/lolaspeak/networking/model/episodes/CourseData;", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.lolaspeak.lolaspeak.networking.model.episodes.CourseData$CREATOR, reason: from kotlin metadata */
    public static final class Companion implements Parcelable.Creator<CourseData> {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public CourseData createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new CourseData(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public CourseData[] newArray(int size) {
            return new CourseData[size];
        }
    }
}
