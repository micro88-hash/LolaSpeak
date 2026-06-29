package com.lolaspeak.lolaspeak.networking.model.speak;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.google.gson.annotations.SerializedName;
import com.lolaspeak.lolaspeak.networking.model.journey.JourneyWordsProgressRequest;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: Course.kt */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b \b\u0086\b\u0018\u00002\u00020\u0001BS\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\f\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\n¢\u0006\u0004\b\u000e\u0010\u000fJ\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0003HÆ\u0003J\t\u0010 \u001a\u00020\u0003HÆ\u0003J\t\u0010!\u001a\u00020\nHÆ\u0003J\t\u0010\"\u001a\u00020\nHÆ\u0003J\t\u0010#\u001a\u00020\nHÆ\u0003J\t\u0010$\u001a\u00020\nHÆ\u0003Jg\u0010%\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\f\u001a\u00020\n2\b\b\u0002\u0010\r\u001a\u00020\nHÆ\u0001J\u0013\u0010&\u001a\u00020\n2\b\u0010'\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010(\u001a\u00020\u0003HÖ\u0001J\t\u0010)\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0018\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0013R\u0016\u0010\u0007\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0011R\u0016\u0010\b\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0011R\u0016\u0010\t\u001a\u00020\n8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0016\u0010\u000b\u001a\u00020\n8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0018R\u0011\u0010\f\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0018R\u0011\u0010\r\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0018¨\u0006*"}, d2 = {"Lcom/lolaspeak/lolaspeak/networking/model/speak/Course;", "", "id", "", "titleImage", "", "coverImage", "episodesCount", "completedEpisodesCount", "availableForFree", "", "hasLoscar", "available", "completed", "<init>", "(ILjava/lang/String;Ljava/lang/String;IIZZZZ)V", "getId", "()I", "getTitleImage", "()Ljava/lang/String;", "getCoverImage", "getEpisodesCount", "getCompletedEpisodesCount", "getAvailableForFree", "()Z", "getHasLoscar", "getAvailable", "getCompleted", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "other", "hashCode", "toString", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class Course {
    private final boolean available;

    @SerializedName("available_for_free")
    private final boolean availableForFree;
    private final boolean completed;

    @SerializedName("completed_episodes_count")
    private final int completedEpisodesCount;

    @SerializedName("cover_image")
    private final String coverImage;

    @SerializedName("episodes_count")
    private final int episodesCount;

    @SerializedName("has_loscar")
    private final boolean hasLoscar;
    private final int id;

    @SerializedName("title_image")
    private final String titleImage;

    public static /* synthetic */ Course copy$default(Course course, int i, String str, String str2, int i2, int i3, boolean z, boolean z2, boolean z3, boolean z4, int i4, Object obj) {
        if ((i4 & 1) != 0) {
            i = course.id;
        }
        if ((i4 & 2) != 0) {
            str = course.titleImage;
        }
        if ((i4 & 4) != 0) {
            str2 = course.coverImage;
        }
        if ((i4 & 8) != 0) {
            i2 = course.episodesCount;
        }
        if ((i4 & 16) != 0) {
            i3 = course.completedEpisodesCount;
        }
        if ((i4 & 32) != 0) {
            z = course.availableForFree;
        }
        if ((i4 & 64) != 0) {
            z2 = course.hasLoscar;
        }
        if ((i4 & 128) != 0) {
            z3 = course.available;
        }
        if ((i4 & 256) != 0) {
            z4 = course.completed;
        }
        boolean z5 = z3;
        boolean z6 = z4;
        boolean z7 = z;
        boolean z8 = z2;
        int i5 = i3;
        String str3 = str2;
        return course.copy(i, str, str3, i2, i5, z7, z8, z5, z6);
    }

    /* renamed from: component1, reason: from getter */
    public final int getId() {
        return this.id;
    }

    /* renamed from: component2, reason: from getter */
    public final String getTitleImage() {
        return this.titleImage;
    }

    /* renamed from: component3, reason: from getter */
    public final String getCoverImage() {
        return this.coverImage;
    }

    /* renamed from: component4, reason: from getter */
    public final int getEpisodesCount() {
        return this.episodesCount;
    }

    /* renamed from: component5, reason: from getter */
    public final int getCompletedEpisodesCount() {
        return this.completedEpisodesCount;
    }

    /* renamed from: component6, reason: from getter */
    public final boolean getAvailableForFree() {
        return this.availableForFree;
    }

    /* renamed from: component7, reason: from getter */
    public final boolean getHasLoscar() {
        return this.hasLoscar;
    }

    /* renamed from: component8, reason: from getter */
    public final boolean getAvailable() {
        return this.available;
    }

    /* renamed from: component9, reason: from getter */
    public final boolean getCompleted() {
        return this.completed;
    }

    public final Course copy(int id, String titleImage, String coverImage, int episodesCount, int completedEpisodesCount, boolean availableForFree, boolean hasLoscar, boolean available, boolean completed) {
        return new Course(id, titleImage, coverImage, episodesCount, completedEpisodesCount, availableForFree, hasLoscar, available, completed);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Course)) {
            return false;
        }
        Course course = (Course) other;
        return this.id == course.id && Intrinsics.areEqual(this.titleImage, course.titleImage) && Intrinsics.areEqual(this.coverImage, course.coverImage) && this.episodesCount == course.episodesCount && this.completedEpisodesCount == course.completedEpisodesCount && this.availableForFree == course.availableForFree && this.hasLoscar == course.hasLoscar && this.available == course.available && this.completed == course.completed;
    }

    public int hashCode() {
        int hashCode = Integer.hashCode(this.id) * 31;
        String str = this.titleImage;
        int hashCode2 = (hashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.coverImage;
        return ((((((((((((hashCode2 + (str2 != null ? str2.hashCode() : 0)) * 31) + Integer.hashCode(this.episodesCount)) * 31) + Integer.hashCode(this.completedEpisodesCount)) * 31) + Boolean.hashCode(this.availableForFree)) * 31) + Boolean.hashCode(this.hasLoscar)) * 31) + Boolean.hashCode(this.available)) * 31) + Boolean.hashCode(this.completed);
    }

    public String toString() {
        return "Course(id=" + this.id + ", titleImage=" + this.titleImage + ", coverImage=" + this.coverImage + ", episodesCount=" + this.episodesCount + ", completedEpisodesCount=" + this.completedEpisodesCount + ", availableForFree=" + this.availableForFree + ", hasLoscar=" + this.hasLoscar + ", available=" + this.available + ", completed=" + this.completed + ")";
    }

    public Course(int i, String str, String str2, int i2, int i3, boolean z, boolean z2, boolean z3, boolean z4) {
        this.id = i;
        this.titleImage = str;
        this.coverImage = str2;
        this.episodesCount = i2;
        this.completedEpisodesCount = i3;
        this.availableForFree = z;
        this.hasLoscar = z2;
        this.available = z3;
        this.completed = z4;
    }

    public final int getId() {
        return this.id;
    }

    public final String getTitleImage() {
        return this.titleImage;
    }

    public final String getCoverImage() {
        return this.coverImage;
    }

    public final int getEpisodesCount() {
        return this.episodesCount;
    }

    public final int getCompletedEpisodesCount() {
        return this.completedEpisodesCount;
    }

    public final boolean getAvailableForFree() {
        return this.availableForFree;
    }

    public final boolean getHasLoscar() {
        return this.hasLoscar;
    }

    public final boolean getAvailable() {
        return this.available;
    }

    public final boolean getCompleted() {
        return this.completed;
    }
}
