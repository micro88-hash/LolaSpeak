package com.lolaspeak.lolaspeak.networking.model.chatpractice;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.google.gson.annotations.SerializedName;
import com.lolaspeak.lolaspeak.networking.model.journey.JourneyWordsProgressRequest;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: FreeSpeakingChatDetails.kt */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b1\b\u0086\b\u0018\u00002\u00020\u0001B\u008d\u0001\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\u000b\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\t\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u0014\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010*\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u000b\u0010+\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u0010,\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\t\u0010-\u001a\u00020\tHÆ\u0003J\t\u0010.\u001a\u00020\tHÆ\u0003J\t\u0010/\u001a\u00020\tHÆ\u0003J\t\u00100\u001a\u00020\rHÆ\u0003J\t\u00101\u001a\u00020\rHÆ\u0003J\u000b\u00102\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u00103\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u0010\u00104\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0002\u0010%J\u000b\u00105\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u00106\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u00107\u001a\u0004\u0018\u00010\u0006HÆ\u0003J°\u0001\u00108\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\u000b\u001a\u00020\t2\b\b\u0002\u0010\f\u001a\u00020\r2\b\b\u0002\u0010\u000e\u001a\u00020\r2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0006HÆ\u0001¢\u0006\u0002\u00109J\u0013\u0010:\u001a\u00020\r2\b\u0010;\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010<\u001a\u00020\tHÖ\u0001J\t\u0010=\u001a\u00020\u0006HÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0018\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001aR\u0016\u0010\b\u001a\u00020\t8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0016\u0010\n\u001a\u00020\t8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001dR\u0016\u0010\u000b\u001a\u00020\t8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u001dR\u0016\u0010\f\u001a\u00020\r8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010 R\u0011\u0010\u000e\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b!\u0010 R\u0018\u0010\u000f\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u001aR\u0013\u0010\u0010\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b#\u0010\u001aR\u001a\u0010\u0011\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010&\u001a\u0004\b$\u0010%R\u0013\u0010\u0012\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b'\u0010\u001aR\u0018\u0010\u0013\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b(\u0010\u001aR\u0018\u0010\u0014\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b)\u0010\u001a¨\u0006>"}, d2 = {"Lcom/lolaspeak/lolaspeak/networking/model/chatpractice/FreeSpeakingChatDetails;", "", "messages", "", "Lcom/lolaspeak/lolaspeak/networking/model/chatpractice/FreeSpeakingChatMessage;", "task", "", "taskTranslation", "chatId", "", "totalTasks", "totalTasksCompleted", "isNew", "", "completed", "voiceType", "description", "maxUsersPhraseCount", "image", "smallImage", "smallestImage", "<init>", "(Ljava/util/List;Ljava/lang/String;Ljava/lang/String;IIIZZLjava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getMessages", "()Ljava/util/List;", "getTask", "()Ljava/lang/String;", "getTaskTranslation", "getChatId", "()I", "getTotalTasks", "getTotalTasksCompleted", "()Z", "getCompleted", "getVoiceType", "getDescription", "getMaxUsersPhraseCount", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getImage", "getSmallImage", "getSmallestImage", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "copy", "(Ljava/util/List;Ljava/lang/String;Ljava/lang/String;IIIZZLjava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/lolaspeak/lolaspeak/networking/model/chatpractice/FreeSpeakingChatDetails;", "equals", "other", "hashCode", "toString", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class FreeSpeakingChatDetails {

    @SerializedName("chat_id")
    private final int chatId;
    private final boolean completed;
    private final String description;
    private final String image;

    @SerializedName("is_new")
    private final boolean isNew;

    @SerializedName("max_users_phrase_count")
    private final Integer maxUsersPhraseCount;
    private final List<FreeSpeakingChatMessage> messages;

    @SerializedName("small_image")
    private final String smallImage;

    @SerializedName("smallest_image")
    private final String smallestImage;
    private final String task;

    @SerializedName("task_translate")
    private final String taskTranslation;

    @SerializedName("total_tasks")
    private final int totalTasks;

    @SerializedName("total_tasks_completed")
    private final int totalTasksCompleted;

    @SerializedName("voice_type")
    private final String voiceType;

    public final List<FreeSpeakingChatMessage> component1() {
        return this.messages;
    }

    /* renamed from: component10, reason: from getter */
    public final String getDescription() {
        return this.description;
    }

    /* renamed from: component11, reason: from getter */
    public final Integer getMaxUsersPhraseCount() {
        return this.maxUsersPhraseCount;
    }

    /* renamed from: component12, reason: from getter */
    public final String getImage() {
        return this.image;
    }

    /* renamed from: component13, reason: from getter */
    public final String getSmallImage() {
        return this.smallImage;
    }

    /* renamed from: component14, reason: from getter */
    public final String getSmallestImage() {
        return this.smallestImage;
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
    public final int getChatId() {
        return this.chatId;
    }

    /* renamed from: component5, reason: from getter */
    public final int getTotalTasks() {
        return this.totalTasks;
    }

    /* renamed from: component6, reason: from getter */
    public final int getTotalTasksCompleted() {
        return this.totalTasksCompleted;
    }

    /* renamed from: component7, reason: from getter */
    public final boolean getIsNew() {
        return this.isNew;
    }

    /* renamed from: component8, reason: from getter */
    public final boolean getCompleted() {
        return this.completed;
    }

    /* renamed from: component9, reason: from getter */
    public final String getVoiceType() {
        return this.voiceType;
    }

    public final FreeSpeakingChatDetails copy(List<FreeSpeakingChatMessage> messages, String task, String taskTranslation, int chatId, int totalTasks, int totalTasksCompleted, boolean isNew, boolean completed, String voiceType, String description, Integer maxUsersPhraseCount, String image, String smallImage, String smallestImage) {
        Intrinsics.checkNotNullParameter(messages, "messages");
        return new FreeSpeakingChatDetails(messages, task, taskTranslation, chatId, totalTasks, totalTasksCompleted, isNew, completed, voiceType, description, maxUsersPhraseCount, image, smallImage, smallestImage);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FreeSpeakingChatDetails)) {
            return false;
        }
        FreeSpeakingChatDetails freeSpeakingChatDetails = (FreeSpeakingChatDetails) other;
        return Intrinsics.areEqual(this.messages, freeSpeakingChatDetails.messages) && Intrinsics.areEqual(this.task, freeSpeakingChatDetails.task) && Intrinsics.areEqual(this.taskTranslation, freeSpeakingChatDetails.taskTranslation) && this.chatId == freeSpeakingChatDetails.chatId && this.totalTasks == freeSpeakingChatDetails.totalTasks && this.totalTasksCompleted == freeSpeakingChatDetails.totalTasksCompleted && this.isNew == freeSpeakingChatDetails.isNew && this.completed == freeSpeakingChatDetails.completed && Intrinsics.areEqual(this.voiceType, freeSpeakingChatDetails.voiceType) && Intrinsics.areEqual(this.description, freeSpeakingChatDetails.description) && Intrinsics.areEqual(this.maxUsersPhraseCount, freeSpeakingChatDetails.maxUsersPhraseCount) && Intrinsics.areEqual(this.image, freeSpeakingChatDetails.image) && Intrinsics.areEqual(this.smallImage, freeSpeakingChatDetails.smallImage) && Intrinsics.areEqual(this.smallestImage, freeSpeakingChatDetails.smallestImage);
    }

    public int hashCode() {
        int hashCode = this.messages.hashCode() * 31;
        String str = this.task;
        int hashCode2 = (hashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.taskTranslation;
        int hashCode3 = (((((((((((hashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31) + Integer.hashCode(this.chatId)) * 31) + Integer.hashCode(this.totalTasks)) * 31) + Integer.hashCode(this.totalTasksCompleted)) * 31) + Boolean.hashCode(this.isNew)) * 31) + Boolean.hashCode(this.completed)) * 31;
        String str3 = this.voiceType;
        int hashCode4 = (hashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.description;
        int hashCode5 = (hashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        Integer num = this.maxUsersPhraseCount;
        int hashCode6 = (hashCode5 + (num == null ? 0 : num.hashCode())) * 31;
        String str5 = this.image;
        int hashCode7 = (hashCode6 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.smallImage;
        int hashCode8 = (hashCode7 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.smallestImage;
        return hashCode8 + (str7 != null ? str7.hashCode() : 0);
    }

    public String toString() {
        return "FreeSpeakingChatDetails(messages=" + this.messages + ", task=" + this.task + ", taskTranslation=" + this.taskTranslation + ", chatId=" + this.chatId + ", totalTasks=" + this.totalTasks + ", totalTasksCompleted=" + this.totalTasksCompleted + ", isNew=" + this.isNew + ", completed=" + this.completed + ", voiceType=" + this.voiceType + ", description=" + this.description + ", maxUsersPhraseCount=" + this.maxUsersPhraseCount + ", image=" + this.image + ", smallImage=" + this.smallImage + ", smallestImage=" + this.smallestImage + ")";
    }

    public FreeSpeakingChatDetails(List<FreeSpeakingChatMessage> messages, String str, String str2, int i, int i2, int i3, boolean z, boolean z2, String str3, String str4, Integer num, String str5, String str6, String str7) {
        Intrinsics.checkNotNullParameter(messages, "messages");
        this.messages = messages;
        this.task = str;
        this.taskTranslation = str2;
        this.chatId = i;
        this.totalTasks = i2;
        this.totalTasksCompleted = i3;
        this.isNew = z;
        this.completed = z2;
        this.voiceType = str3;
        this.description = str4;
        this.maxUsersPhraseCount = num;
        this.image = str5;
        this.smallImage = str6;
        this.smallestImage = str7;
    }

    public final List<FreeSpeakingChatMessage> getMessages() {
        return this.messages;
    }

    public final String getTask() {
        return this.task;
    }

    public final String getTaskTranslation() {
        return this.taskTranslation;
    }

    public final int getChatId() {
        return this.chatId;
    }

    public final int getTotalTasks() {
        return this.totalTasks;
    }

    public final int getTotalTasksCompleted() {
        return this.totalTasksCompleted;
    }

    public final boolean isNew() {
        return this.isNew;
    }

    public final boolean getCompleted() {
        return this.completed;
    }

    public final String getVoiceType() {
        return this.voiceType;
    }

    public final String getDescription() {
        return this.description;
    }

    public final Integer getMaxUsersPhraseCount() {
        return this.maxUsersPhraseCount;
    }

    public final String getImage() {
        return this.image;
    }

    public final String getSmallImage() {
        return this.smallImage;
    }

    public final String getSmallestImage() {
        return this.smallestImage;
    }
}
