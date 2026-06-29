package com.lolaspeak.lolaspeak.networking.model.chatpractice;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: FreeSpeakingHintRequest.kt */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0005HÆ\u0003J'\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0005HÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\f¨\u0006\u0017"}, d2 = {"Lcom/lolaspeak/lolaspeak/networking/model/chatpractice/FreeSpeakingHintRequest;", "", "topicId", "", "message", "", "task", "<init>", "(ILjava/lang/String;Ljava/lang/String;)V", "getTopicId", "()I", "getMessage", "()Ljava/lang/String;", "getTask", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "toString", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class FreeSpeakingHintRequest {
    private final String message;
    private final String task;

    @SerializedName("topic_id")
    private final int topicId;

    public static /* synthetic */ FreeSpeakingHintRequest copy$default(FreeSpeakingHintRequest freeSpeakingHintRequest, int i, String str, String str2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = freeSpeakingHintRequest.topicId;
        }
        if ((i2 & 2) != 0) {
            str = freeSpeakingHintRequest.message;
        }
        if ((i2 & 4) != 0) {
            str2 = freeSpeakingHintRequest.task;
        }
        return freeSpeakingHintRequest.copy(i, str, str2);
    }

    /* renamed from: component1, reason: from getter */
    public final int getTopicId() {
        return this.topicId;
    }

    /* renamed from: component2, reason: from getter */
    public final String getMessage() {
        return this.message;
    }

    /* renamed from: component3, reason: from getter */
    public final String getTask() {
        return this.task;
    }

    public final FreeSpeakingHintRequest copy(int topicId, String message, String task) {
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(task, "task");
        return new FreeSpeakingHintRequest(topicId, message, task);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FreeSpeakingHintRequest)) {
            return false;
        }
        FreeSpeakingHintRequest freeSpeakingHintRequest = (FreeSpeakingHintRequest) other;
        return this.topicId == freeSpeakingHintRequest.topicId && Intrinsics.areEqual(this.message, freeSpeakingHintRequest.message) && Intrinsics.areEqual(this.task, freeSpeakingHintRequest.task);
    }

    public int hashCode() {
        return (((Integer.hashCode(this.topicId) * 31) + this.message.hashCode()) * 31) + this.task.hashCode();
    }

    public String toString() {
        return "FreeSpeakingHintRequest(topicId=" + this.topicId + ", message=" + this.message + ", task=" + this.task + ")";
    }

    public FreeSpeakingHintRequest(int i, String message, String task) {
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(task, "task");
        this.topicId = i;
        this.message = message;
        this.task = task;
    }

    public final int getTopicId() {
        return this.topicId;
    }

    public final String getMessage() {
        return this.message;
    }

    public final String getTask() {
        return this.task;
    }
}
