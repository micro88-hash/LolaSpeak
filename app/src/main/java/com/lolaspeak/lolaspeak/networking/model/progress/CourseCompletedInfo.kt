package com.lolaspeak.lolaspeak.networking.model.progress;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;

/* compiled from: CourseCompletedInfo.kt */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u00032\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\f\u001a\u00020\rHÖ\u0001J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0010"}, d2 = {"Lcom/lolaspeak/lolaspeak/networking/model/progress/CourseCompletedInfo;", "", "coursePassed", "", "<init>", "(Z)V", "getCoursePassed", "()Z", "component1", "copy", "equals", "other", "hashCode", "", "toString", "", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class CourseCompletedInfo {

    @SerializedName("course_passed")
    private final boolean coursePassed;

    public static /* synthetic */ CourseCompletedInfo copy$default(CourseCompletedInfo courseCompletedInfo, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = courseCompletedInfo.coursePassed;
        }
        return courseCompletedInfo.copy(z);
    }

    /* renamed from: component1, reason: from getter */
    public final boolean getCoursePassed() {
        return this.coursePassed;
    }

    public final CourseCompletedInfo copy(boolean coursePassed) {
        return new CourseCompletedInfo(coursePassed);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof CourseCompletedInfo) && this.coursePassed == ((CourseCompletedInfo) other).coursePassed;
    }

    public int hashCode() {
        return Boolean.hashCode(this.coursePassed);
    }

    public String toString() {
        return "CourseCompletedInfo(coursePassed=" + this.coursePassed + ")";
    }

    public CourseCompletedInfo(boolean z) {
        this.coursePassed = z;
    }

    public final boolean getCoursePassed() {
        return this.coursePassed;
    }
}
