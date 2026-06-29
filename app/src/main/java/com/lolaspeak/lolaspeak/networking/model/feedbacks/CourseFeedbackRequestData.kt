package com.lolaspeak.lolaspeak.networking.model.feedbacks;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: FeedbackRequestData.kt */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u000eJ0\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010\u0014J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0019\u001a\u00020\u0005HÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0015\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u000f\u001a\u0004\b\r\u0010\u000e¨\u0006\u001a"}, d2 = {"Lcom/lolaspeak/lolaspeak/networking/model/feedbacks/CourseFeedbackRequestData;", "", "courseId", "", "text", "", "rate", "<init>", "(ILjava/lang/String;Ljava/lang/Integer;)V", "getCourseId", "()I", "getText", "()Ljava/lang/String;", "getRate", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "component1", "component2", "component3", "copy", "(ILjava/lang/String;Ljava/lang/Integer;)Lcom/lolaspeak/lolaspeak/networking/model/feedbacks/CourseFeedbackRequestData;", "equals", "", "other", "hashCode", "toString", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class CourseFeedbackRequestData {

    @SerializedName("course")
    private final int courseId;
    private final Integer rate;
    private final String text;

    public static /* synthetic */ CourseFeedbackRequestData copy$default(CourseFeedbackRequestData courseFeedbackRequestData, int i, String str, Integer num, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = courseFeedbackRequestData.courseId;
        }
        if ((i2 & 2) != 0) {
            str = courseFeedbackRequestData.text;
        }
        if ((i2 & 4) != 0) {
            num = courseFeedbackRequestData.rate;
        }
        return courseFeedbackRequestData.copy(i, str, num);
    }

    /* renamed from: component1, reason: from getter */
    public final int getCourseId() {
        return this.courseId;
    }

    /* renamed from: component2, reason: from getter */
    public final String getText() {
        return this.text;
    }

    /* renamed from: component3, reason: from getter */
    public final Integer getRate() {
        return this.rate;
    }

    public final CourseFeedbackRequestData copy(int courseId, String text, Integer rate) {
        return new CourseFeedbackRequestData(courseId, text, rate);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CourseFeedbackRequestData)) {
            return false;
        }
        CourseFeedbackRequestData courseFeedbackRequestData = (CourseFeedbackRequestData) other;
        return this.courseId == courseFeedbackRequestData.courseId && Intrinsics.areEqual(this.text, courseFeedbackRequestData.text) && Intrinsics.areEqual(this.rate, courseFeedbackRequestData.rate);
    }

    public int hashCode() {
        int hashCode = Integer.hashCode(this.courseId) * 31;
        String str = this.text;
        int hashCode2 = (hashCode + (str == null ? 0 : str.hashCode())) * 31;
        Integer num = this.rate;
        return hashCode2 + (num != null ? num.hashCode() : 0);
    }

    public String toString() {
        return "CourseFeedbackRequestData(courseId=" + this.courseId + ", text=" + this.text + ", rate=" + this.rate + ")";
    }

    public CourseFeedbackRequestData(int i, String str, Integer num) {
        this.courseId = i;
        this.text = str;
        this.rate = num;
    }

    public final int getCourseId() {
        return this.courseId;
    }

    public final String getText() {
        return this.text;
    }

    public final Integer getRate() {
        return this.rate;
    }
}
