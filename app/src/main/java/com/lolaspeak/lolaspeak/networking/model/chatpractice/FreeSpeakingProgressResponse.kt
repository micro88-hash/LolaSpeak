package com.lolaspeak.lolaspeak.networking.model.chatpractice;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.google.gson.annotations.SerializedName;
import com.lolaspeak.lolaspeak.networking.model.journey.JourneyWordsProgressRequest;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: FreeSpeakingProgressResponse.kt */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b.\b\u0086\b\u0018\u00002\u00020\u0001Bw\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\n\u001a\u00020\u0003\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\f\u0012\b\u0010\r\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u000f\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\f\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0013\u0010\u0014J\t\u0010+\u001a\u00020\u0003HÆ\u0003J\u000b\u0010,\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010-\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010.\u001a\u00020\bHÆ\u0003J\t\u0010/\u001a\u00020\bHÆ\u0003J\t\u00100\u001a\u00020\u0003HÆ\u0003J\u0010\u00101\u001a\u0004\u0018\u00010\fHÆ\u0003¢\u0006\u0002\u0010\u001fJ\u0010\u00102\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0002\u0010\"J\u000b\u00103\u001a\u0004\u0018\u00010\u000fHÆ\u0003J\u0010\u00104\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010'J\u0010\u00105\u001a\u0004\u0018\u00010\fHÆ\u0003¢\u0006\u0002\u0010\u001fJ\u000b\u00106\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u0096\u0001\u00107\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\n\u001a\u00020\u00032\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0005HÆ\u0001¢\u0006\u0002\u00108J\u0013\u00109\u001a\u00020\u00032\b\u0010:\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010;\u001a\u00020\bHÖ\u0001J\t\u0010<\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0018\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0018R\u0016\u0010\u0007\u001a\u00020\b8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0016\u0010\t\u001a\u00020\b8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001bR\u0016\u0010\n\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0016R\u001a\u0010\u000b\u001a\u0004\u0018\u00010\f8\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010 \u001a\u0004\b\u001e\u0010\u001fR\u001a\u0010\r\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010#\u001a\u0004\b!\u0010\"R\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u000f¢\u0006\b\n\u0000\u001a\u0004\b$\u0010%R\u0015\u0010\u0010\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010(\u001a\u0004\b&\u0010'R\u001a\u0010\u0011\u001a\u0004\u0018\u00010\f8\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010 \u001a\u0004\b)\u0010\u001fR\u0018\u0010\u0012\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b*\u0010\u0018¨\u0006="}, d2 = {"Lcom/lolaspeak/lolaspeak/networking/model/chatpractice/FreeSpeakingProgressResponse;", "", "completed", "", "task", "", "taskTranslation", "totalTasks", "", "totalTasksCompleted", "aiTaskCompleted", "quality", "", "wordsSpoken", "message", "Lcom/lolaspeak/lolaspeak/networking/model/chatpractice/FreeSpeakingChatMessage;", "available", "nativeness", "averageLevel", "<init>", "(ZLjava/lang/String;Ljava/lang/String;IIZLjava/lang/Float;Ljava/lang/Integer;Lcom/lolaspeak/lolaspeak/networking/model/chatpractice/FreeSpeakingChatMessage;Ljava/lang/Boolean;Ljava/lang/Float;Ljava/lang/String;)V", "getCompleted", "()Z", "getTask", "()Ljava/lang/String;", "getTaskTranslation", "getTotalTasks", "()I", "getTotalTasksCompleted", "getAiTaskCompleted", "getQuality", "()Ljava/lang/Float;", "Ljava/lang/Float;", "getWordsSpoken", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getMessage", "()Lcom/lolaspeak/lolaspeak/networking/model/chatpractice/FreeSpeakingChatMessage;", "getAvailable", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getNativeness", "getAverageLevel", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "copy", "(ZLjava/lang/String;Ljava/lang/String;IIZLjava/lang/Float;Ljava/lang/Integer;Lcom/lolaspeak/lolaspeak/networking/model/chatpractice/FreeSpeakingChatMessage;Ljava/lang/Boolean;Ljava/lang/Float;Ljava/lang/String;)Lcom/lolaspeak/lolaspeak/networking/model/chatpractice/FreeSpeakingProgressResponse;", "equals", "other", "hashCode", "toString", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class FreeSpeakingProgressResponse {

    @SerializedName("ai_task_completed")
    private final boolean aiTaskCompleted;
    private final Boolean available;

    @SerializedName("avg_cefr")
    private final String averageLevel;
    private final boolean completed;
    private final FreeSpeakingChatMessage message;

    @SerializedName("nativeness_percent")
    private final Float nativeness;

    @SerializedName("quality_avg")
    private final Float quality;
    private final String task;

    @SerializedName("task_translate")
    private final String taskTranslation;

    @SerializedName("total_tasks")
    private final int totalTasks;

    @SerializedName("total_tasks_completed")
    private final int totalTasksCompleted;

    @SerializedName("words_spoken")
    private final Integer wordsSpoken;

    public static /* synthetic */ FreeSpeakingProgressResponse copy$default(FreeSpeakingProgressResponse freeSpeakingProgressResponse, boolean z, String str, String str2, int i, int i2, boolean z2, Float f, Integer num, FreeSpeakingChatMessage freeSpeakingChatMessage, Boolean bool, Float f2, String str3, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            z = freeSpeakingProgressResponse.completed;
        }
        if ((i3 & 2) != 0) {
            str = freeSpeakingProgressResponse.task;
        }
        if ((i3 & 4) != 0) {
            str2 = freeSpeakingProgressResponse.taskTranslation;
        }
        if ((i3 & 8) != 0) {
            i = freeSpeakingProgressResponse.totalTasks;
        }
        if ((i3 & 16) != 0) {
            i2 = freeSpeakingProgressResponse.totalTasksCompleted;
        }
        if ((i3 & 32) != 0) {
            z2 = freeSpeakingProgressResponse.aiTaskCompleted;
        }
        if ((i3 & 64) != 0) {
            f = freeSpeakingProgressResponse.quality;
        }
        if ((i3 & 128) != 0) {
            num = freeSpeakingProgressResponse.wordsSpoken;
        }
        if ((i3 & 256) != 0) {
            freeSpeakingChatMessage = freeSpeakingProgressResponse.message;
        }
        if ((i3 & 512) != 0) {
            bool = freeSpeakingProgressResponse.available;
        }
        if ((i3 & 1024) != 0) {
            f2 = freeSpeakingProgressResponse.nativeness;
        }
        if ((i3 & 2048) != 0) {
            str3 = freeSpeakingProgressResponse.averageLevel;
        }
        Float f3 = f2;
        String str4 = str3;
        FreeSpeakingChatMessage freeSpeakingChatMessage2 = freeSpeakingChatMessage;
        Boolean bool2 = bool;
        Float f4 = f;
        Integer num2 = num;
        int i4 = i2;
        boolean z3 = z2;
        return freeSpeakingProgressResponse.copy(z, str, str2, i, i4, z3, f4, num2, freeSpeakingChatMessage2, bool2, f3, str4);
    }

    /* renamed from: component1, reason: from getter */
    public final boolean getCompleted() {
        return this.completed;
    }

    /* renamed from: component10, reason: from getter */
    public final Boolean getAvailable() {
        return this.available;
    }

    /* renamed from: component11, reason: from getter */
    public final Float getNativeness() {
        return this.nativeness;
    }

    /* renamed from: component12, reason: from getter */
    public final String getAverageLevel() {
        return this.averageLevel;
    }

    /* renamed from: component2, reason: from getter */
    public final String getTask() {
        return this.task;
    }

    /* renamed from: component3, reason: from getter */
    public final String getTaskTranslation() {
        return this.taskTranslation;
    }

    /* renamed from: component4, reason: from getter */
    public final int getTotalTasks() {
        return this.totalTasks;
    }

    /* renamed from: component5, reason: from getter */
    public final int getTotalTasksCompleted() {
        return this.totalTasksCompleted;
    }

    /* renamed from: component6, reason: from getter */
    public final boolean getAiTaskCompleted() {
        return this.aiTaskCompleted;
    }

    /* renamed from: component7, reason: from getter */
    public final Float getQuality() {
        return this.quality;
    }

    /* renamed from: component8, reason: from getter */
    public final Integer getWordsSpoken() {
        return this.wordsSpoken;
    }

    /* renamed from: component9, reason: from getter */
    public final FreeSpeakingChatMessage getMessage() {
        return this.message;
    }

    public final FreeSpeakingProgressResponse copy(boolean completed, String task, String taskTranslation, int totalTasks, int totalTasksCompleted, boolean aiTaskCompleted, Float quality, Integer wordsSpoken, FreeSpeakingChatMessage message, Boolean available, Float nativeness, String averageLevel) {
        return new FreeSpeakingProgressResponse(completed, task, taskTranslation, totalTasks, totalTasksCompleted, aiTaskCompleted, quality, wordsSpoken, message, available, nativeness, averageLevel);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FreeSpeakingProgressResponse)) {
            return false;
        }
        FreeSpeakingProgressResponse freeSpeakingProgressResponse = (FreeSpeakingProgressResponse) other;
        return this.completed == freeSpeakingProgressResponse.completed && Intrinsics.areEqual(this.task, freeSpeakingProgressResponse.task) && Intrinsics.areEqual(this.taskTranslation, freeSpeakingProgressResponse.taskTranslation) && this.totalTasks == freeSpeakingProgressResponse.totalTasks && this.totalTasksCompleted == freeSpeakingProgressResponse.totalTasksCompleted && this.aiTaskCompleted == freeSpeakingProgressResponse.aiTaskCompleted && Intrinsics.areEqual((Object) this.quality, (Object) freeSpeakingProgressResponse.quality) && Intrinsics.areEqual(this.wordsSpoken, freeSpeakingProgressResponse.wordsSpoken) && Intrinsics.areEqual(this.message, freeSpeakingProgressResponse.message) && Intrinsics.areEqual(this.available, freeSpeakingProgressResponse.available) && Intrinsics.areEqual((Object) this.nativeness, (Object) freeSpeakingProgressResponse.nativeness) && Intrinsics.areEqual(this.averageLevel, freeSpeakingProgressResponse.averageLevel);
    }

    public int hashCode() {
        int hashCode = Boolean.hashCode(this.completed) * 31;
        String str = this.task;
        int hashCode2 = (hashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.taskTranslation;
        int hashCode3 = (((((((hashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31) + Integer.hashCode(this.totalTasks)) * 31) + Integer.hashCode(this.totalTasksCompleted)) * 31) + Boolean.hashCode(this.aiTaskCompleted)) * 31;
        Float f = this.quality;
        int hashCode4 = (hashCode3 + (f == null ? 0 : f.hashCode())) * 31;
        Integer num = this.wordsSpoken;
        int hashCode5 = (hashCode4 + (num == null ? 0 : num.hashCode())) * 31;
        FreeSpeakingChatMessage freeSpeakingChatMessage = this.message;
        int hashCode6 = (hashCode5 + (freeSpeakingChatMessage == null ? 0 : freeSpeakingChatMessage.hashCode())) * 31;
        Boolean bool = this.available;
        int hashCode7 = (hashCode6 + (bool == null ? 0 : bool.hashCode())) * 31;
        Float f2 = this.nativeness;
        int hashCode8 = (hashCode7 + (f2 == null ? 0 : f2.hashCode())) * 31;
        String str3 = this.averageLevel;
        return hashCode8 + (str3 != null ? str3.hashCode() : 0);
    }

    public String toString() {
        return "FreeSpeakingProgressResponse(completed=" + this.completed + ", task=" + this.task + ", taskTranslation=" + this.taskTranslation + ", totalTasks=" + this.totalTasks + ", totalTasksCompleted=" + this.totalTasksCompleted + ", aiTaskCompleted=" + this.aiTaskCompleted + ", quality=" + this.quality + ", wordsSpoken=" + this.wordsSpoken + ", message=" + this.message + ", available=" + this.available + ", nativeness=" + this.nativeness + ", averageLevel=" + this.averageLevel + ")";
    }

    public FreeSpeakingProgressResponse(boolean z, String str, String str2, int i, int i2, boolean z2, Float f, Integer num, FreeSpeakingChatMessage freeSpeakingChatMessage, Boolean bool, Float f2, String str3) {
        this.completed = z;
        this.task = str;
        this.taskTranslation = str2;
        this.totalTasks = i;
        this.totalTasksCompleted = i2;
        this.aiTaskCompleted = z2;
        this.quality = f;
        this.wordsSpoken = num;
        this.message = freeSpeakingChatMessage;
        this.available = bool;
        this.nativeness = f2;
        this.averageLevel = str3;
    }

    public final boolean getCompleted() {
        return this.completed;
    }

    public final String getTask() {
        return this.task;
    }

    public final String getTaskTranslation() {
        return this.taskTranslation;
    }

    public final int getTotalTasks() {
        return this.totalTasks;
    }

    public final int getTotalTasksCompleted() {
        return this.totalTasksCompleted;
    }

    public final boolean getAiTaskCompleted() {
        return this.aiTaskCompleted;
    }

    public final Float getQuality() {
        return this.quality;
    }

    public final Integer getWordsSpoken() {
        return this.wordsSpoken;
    }

    public final FreeSpeakingChatMessage getMessage() {
        return this.message;
    }

    public final Boolean getAvailable() {
        return this.available;
    }

    public final Float getNativeness() {
        return this.nativeness;
    }

    public final String getAverageLevel() {
        return this.averageLevel;
    }
}
