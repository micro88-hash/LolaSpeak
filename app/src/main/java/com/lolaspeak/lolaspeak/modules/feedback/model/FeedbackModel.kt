package com.lolaspeak.lolaspeak.modules.feedback.model;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import io.sentry.protocol.DebugImage;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: FeedbackModel.kt */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0002\b \n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B[\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\b\u0002\u0010\n\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\f\u001a\u00020\u0003\u0012\b\b\u0002\u0010\r\u001a\u00020\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\t\u0010\u001d\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0006HÆ\u0003J\u0010\u0010 \u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0002\u0010\u0016J\u0010\u0010!\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0002\u0010\u0016J\t\u0010\"\u001a\u00020\u0003HÆ\u0003J\t\u0010#\u001a\u00020\u0003HÆ\u0003J\t\u0010$\u001a\u00020\u0003HÆ\u0003J\t\u0010%\u001a\u00020\u0003HÆ\u0003Jl\u0010&\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b2\b\b\u0002\u0010\n\u001a\u00020\u00032\b\b\u0002\u0010\u000b\u001a\u00020\u00032\b\b\u0002\u0010\f\u001a\u00020\u00032\b\b\u0002\u0010\r\u001a\u00020\u0003HÆ\u0001¢\u0006\u0002\u0010'J\u0013\u0010(\u001a\u00020)2\b\u0010*\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010+\u001a\u00020\bHÖ\u0001J\t\u0010,\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0011R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0015\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\n\n\u0002\u0010\u0017\u001a\u0004\b\u0015\u0010\u0016R\u0015\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\n\n\u0002\u0010\u0017\u001a\u0004\b\u0018\u0010\u0016R\u0011\u0010\n\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0011R\u0011\u0010\u000b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0011R\u0011\u0010\f\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0011R\u0011\u0010\r\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0011¨\u0006-"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/feedback/model/FeedbackModel;", "", "type", "", "uuid", "date", "", "episodeId", "", "courseId", "text", "courseText", "emoji", "courseEmoji", "<init>", "(Ljava/lang/String;Ljava/lang/String;JLjava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getType", "()Ljava/lang/String;", "getUuid", "getDate", "()J", "getEpisodeId", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getCourseId", "getText", "getCourseText", "getEmoji", "getCourseEmoji", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "(Ljava/lang/String;Ljava/lang/String;JLjava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/lolaspeak/lolaspeak/modules/feedback/model/FeedbackModel;", "equals", "", "other", "hashCode", "toString", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class FeedbackModel {
    private final String courseEmoji;
    private final Integer courseId;
    private final String courseText;
    private final long date;
    private final String emoji;
    private final Integer episodeId;
    private final String text;
    private final String type;
    private final String uuid;

    public static /* synthetic */ FeedbackModel copy$default(FeedbackModel feedbackModel, String str, String str2, long j, Integer num, Integer num2, String str3, String str4, String str5, String str6, int i, Object obj) {
        if ((i & 1) != 0) {
            str = feedbackModel.type;
        }
        if ((i & 2) != 0) {
            str2 = feedbackModel.uuid;
        }
        if ((i & 4) != 0) {
            j = feedbackModel.date;
        }
        if ((i & 8) != 0) {
            num = feedbackModel.episodeId;
        }
        if ((i & 16) != 0) {
            num2 = feedbackModel.courseId;
        }
        if ((i & 32) != 0) {
            str3 = feedbackModel.text;
        }
        if ((i & 64) != 0) {
            str4 = feedbackModel.courseText;
        }
        if ((i & 128) != 0) {
            str5 = feedbackModel.emoji;
        }
        if ((i & 256) != 0) {
            str6 = feedbackModel.courseEmoji;
        }
        String str7 = str5;
        String str8 = str6;
        long j2 = j;
        return feedbackModel.copy(str, str2, j2, num, num2, str3, str4, str7, str8);
    }

    /* renamed from: component1, reason: from getter */
    public final String getType() {
        return this.type;
    }

    /* renamed from: component2, reason: from getter */
    public final String getUuid() {
        return this.uuid;
    }

    /* renamed from: component3, reason: from getter */
    public final long getDate() {
        return this.date;
    }

    /* renamed from: component4, reason: from getter */
    public final Integer getEpisodeId() {
        return this.episodeId;
    }

    /* renamed from: component5, reason: from getter */
    public final Integer getCourseId() {
        return this.courseId;
    }

    /* renamed from: component6, reason: from getter */
    public final String getText() {
        return this.text;
    }

    /* renamed from: component7, reason: from getter */
    public final String getCourseText() {
        return this.courseText;
    }

    /* renamed from: component8, reason: from getter */
    public final String getEmoji() {
        return this.emoji;
    }

    /* renamed from: component9, reason: from getter */
    public final String getCourseEmoji() {
        return this.courseEmoji;
    }

    public final FeedbackModel copy(String type, String uuid, long date, Integer episodeId, Integer courseId, String text, String courseText, String emoji, String courseEmoji) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(uuid, "uuid");
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(courseText, "courseText");
        Intrinsics.checkNotNullParameter(emoji, "emoji");
        Intrinsics.checkNotNullParameter(courseEmoji, "courseEmoji");
        return new FeedbackModel(type, uuid, date, episodeId, courseId, text, courseText, emoji, courseEmoji);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FeedbackModel)) {
            return false;
        }
        FeedbackModel feedbackModel = (FeedbackModel) other;
        return Intrinsics.areEqual(this.type, feedbackModel.type) && Intrinsics.areEqual(this.uuid, feedbackModel.uuid) && this.date == feedbackModel.date && Intrinsics.areEqual(this.episodeId, feedbackModel.episodeId) && Intrinsics.areEqual(this.courseId, feedbackModel.courseId) && Intrinsics.areEqual(this.text, feedbackModel.text) && Intrinsics.areEqual(this.courseText, feedbackModel.courseText) && Intrinsics.areEqual(this.emoji, feedbackModel.emoji) && Intrinsics.areEqual(this.courseEmoji, feedbackModel.courseEmoji);
    }

    public int hashCode() {
        int hashCode = ((((this.type.hashCode() * 31) + this.uuid.hashCode()) * 31) + Long.hashCode(this.date)) * 31;
        Integer num = this.episodeId;
        int hashCode2 = (hashCode + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.courseId;
        return ((((((((hashCode2 + (num2 != null ? num2.hashCode() : 0)) * 31) + this.text.hashCode()) * 31) + this.courseText.hashCode()) * 31) + this.emoji.hashCode()) * 31) + this.courseEmoji.hashCode();
    }

    public String toString() {
        return "FeedbackModel(type=" + this.type + ", uuid=" + this.uuid + ", date=" + this.date + ", episodeId=" + this.episodeId + ", courseId=" + this.courseId + ", text=" + this.text + ", courseText=" + this.courseText + ", emoji=" + this.emoji + ", courseEmoji=" + this.courseEmoji + ")";
    }

    public FeedbackModel(String type, String uuid, long j, Integer num, Integer num2, String text, String courseText, String emoji, String courseEmoji) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(uuid, "uuid");
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(courseText, "courseText");
        Intrinsics.checkNotNullParameter(emoji, "emoji");
        Intrinsics.checkNotNullParameter(courseEmoji, "courseEmoji");
        this.type = type;
        this.uuid = uuid;
        this.date = j;
        this.episodeId = num;
        this.courseId = num2;
        this.text = text;
        this.courseText = courseText;
        this.emoji = emoji;
        this.courseEmoji = courseEmoji;
    }

    public /* synthetic */ FeedbackModel(String str, String str2, long j, Integer num, Integer num2, String str3, String str4, String str5, String str6, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, j, num, num2, (i & 32) != 0 ? "" : str3, (i & 64) != 0 ? "" : str4, (i & 128) != 0 ? "" : str5, (i & 256) != 0 ? "" : str6);
    }

    public final String getType() {
        return this.type;
    }

    public final String getUuid() {
        return this.uuid;
    }

    public final long getDate() {
        return this.date;
    }

    public final Integer getEpisodeId() {
        return this.episodeId;
    }

    public final Integer getCourseId() {
        return this.courseId;
    }

    public final String getText() {
        return this.text;
    }

    public final String getCourseText() {
        return this.courseText;
    }

    public final String getEmoji() {
        return this.emoji;
    }

    public final String getCourseEmoji() {
        return this.courseEmoji;
    }
}
