package com.lolaspeak.lolaspeak.modules.chatpractice.model;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.lolaspeak.lolaspeak.networking.model.journey.JourneyWordsProgressRequest;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: FreeSpeakingChatStartData.kt */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b(\b\u0086\b\u0018\u00002\u00020\u0001Bm\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\u000f\u0012\u0006\u0010\u0010\u001a\u00020\u0005\u0012\u0006\u0010\u0011\u001a\u00020\u0003\u0012\u0006\u0010\u0012\u001a\u00020\u0013\u0012\u0006\u0010\u0014\u001a\u00020\u0003\u0012\u0006\u0010\u0015\u001a\u00020\u0003¢\u0006\u0004\b\u0016\u0010\u0017J\t\u0010*\u001a\u00020\u0003HÆ\u0003J\t\u0010+\u001a\u00020\u0005HÆ\u0003J\t\u0010,\u001a\u00020\u0007HÆ\u0003J\t\u0010-\u001a\u00020\u0007HÆ\u0003J\u000f\u0010.\u001a\b\u0012\u0004\u0012\u00020\u000b0\nHÆ\u0003J\t\u0010/\u001a\u00020\rHÆ\u0003J\t\u00100\u001a\u00020\u000fHÆ\u0003J\t\u00101\u001a\u00020\u0005HÆ\u0003J\t\u00102\u001a\u00020\u0003HÆ\u0003J\t\u00103\u001a\u00020\u0013HÆ\u0003J\t\u00104\u001a\u00020\u0003HÆ\u0003J\t\u00105\u001a\u00020\u0003HÆ\u0003J\u0087\u0001\u00106\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00072\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\b\b\u0002\u0010\f\u001a\u00020\r2\b\b\u0002\u0010\u000e\u001a\u00020\u000f2\b\b\u0002\u0010\u0010\u001a\u00020\u00052\b\b\u0002\u0010\u0011\u001a\u00020\u00032\b\b\u0002\u0010\u0012\u001a\u00020\u00132\b\b\u0002\u0010\u0014\u001a\u00020\u00032\b\b\u0002\u0010\u0015\u001a\u00020\u0003HÆ\u0001J\u0013\u00107\u001a\u00020\u00072\b\u00108\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u00109\u001a\u00020\u0003HÖ\u0001J\t\u0010:\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u001cR\u0011\u0010\b\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001cR\u0017\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u0011\u0010\f\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b \u0010!R\u0011\u0010\u000e\u001a\u00020\u000f¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010#R\u0011\u0010\u0010\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b$\u0010\u001bR\u0011\u0010\u0011\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b%\u0010\u0019R\u0011\u0010\u0012\u001a\u00020\u0013¢\u0006\b\n\u0000\u001a\u0004\b&\u0010'R\u0011\u0010\u0014\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b(\u0010\u0019R\u0011\u0010\u0015\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b)\u0010\u0019¨\u0006;"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/chatpractice/model/FreeSpeakingChatStartData;", "", "chatId", "", "partnerName", "", "isNew", "", "completed", "messages", "", "Lcom/lolaspeak/lolaspeak/modules/chatpractice/model/ChatMessageItem;", "nextPhrase", "Lcom/lolaspeak/lolaspeak/modules/chatpractice/model/NextPhraseItem;", "localTTSVoiceType", "Lcom/lolaspeak/lolaspeak/modules/chatpractice/model/ChatVoiceType;", "description", "maxUsersPhraseCount", "task", "Lcom/lolaspeak/lolaspeak/modules/chatpractice/model/FreeSpeakingTask;", "totalTasks", "completedTasks", "<init>", "(ILjava/lang/String;ZZLjava/util/List;Lcom/lolaspeak/lolaspeak/modules/chatpractice/model/NextPhraseItem;Lcom/lolaspeak/lolaspeak/modules/chatpractice/model/ChatVoiceType;Ljava/lang/String;ILcom/lolaspeak/lolaspeak/modules/chatpractice/model/FreeSpeakingTask;II)V", "getChatId", "()I", "getPartnerName", "()Ljava/lang/String;", "()Z", "getCompleted", "getMessages", "()Ljava/util/List;", "getNextPhrase", "()Lcom/lolaspeak/lolaspeak/modules/chatpractice/model/NextPhraseItem;", "getLocalTTSVoiceType", "()Lcom/lolaspeak/lolaspeak/modules/chatpractice/model/ChatVoiceType;", "getDescription", "getMaxUsersPhraseCount", "getTask", "()Lcom/lolaspeak/lolaspeak/modules/chatpractice/model/FreeSpeakingTask;", "getTotalTasks", "getCompletedTasks", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "copy", "equals", "other", "hashCode", "toString", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class FreeSpeakingChatStartData {
    private final int chatId;
    private final boolean completed;
    private final int completedTasks;
    private final String description;
    private final boolean isNew;
    private final ChatVoiceType localTTSVoiceType;
    private final int maxUsersPhraseCount;
    private final List<ChatMessageItem> messages;
    private final NextPhraseItem nextPhrase;
    private final String partnerName;
    private final FreeSpeakingTask task;
    private final int totalTasks;

    public static /* synthetic */ FreeSpeakingChatStartData copy$default(FreeSpeakingChatStartData freeSpeakingChatStartData, int i, String str, boolean z, boolean z2, List list, NextPhraseItem nextPhraseItem, ChatVoiceType chatVoiceType, String str2, int i2, FreeSpeakingTask freeSpeakingTask, int i3, int i4, int i5, Object obj) {
        if ((i5 & 1) != 0) {
            i = freeSpeakingChatStartData.chatId;
        }
        if ((i5 & 2) != 0) {
            str = freeSpeakingChatStartData.partnerName;
        }
        if ((i5 & 4) != 0) {
            z = freeSpeakingChatStartData.isNew;
        }
        if ((i5 & 8) != 0) {
            z2 = freeSpeakingChatStartData.completed;
        }
        if ((i5 & 16) != 0) {
            list = freeSpeakingChatStartData.messages;
        }
        if ((i5 & 32) != 0) {
            nextPhraseItem = freeSpeakingChatStartData.nextPhrase;
        }
        if ((i5 & 64) != 0) {
            chatVoiceType = freeSpeakingChatStartData.localTTSVoiceType;
        }
        if ((i5 & 128) != 0) {
            str2 = freeSpeakingChatStartData.description;
        }
        if ((i5 & 256) != 0) {
            i2 = freeSpeakingChatStartData.maxUsersPhraseCount;
        }
        if ((i5 & 512) != 0) {
            freeSpeakingTask = freeSpeakingChatStartData.task;
        }
        if ((i5 & 1024) != 0) {
            i3 = freeSpeakingChatStartData.totalTasks;
        }
        if ((i5 & 2048) != 0) {
            i4 = freeSpeakingChatStartData.completedTasks;
        }
        int i6 = i3;
        int i7 = i4;
        int i8 = i2;
        FreeSpeakingTask freeSpeakingTask2 = freeSpeakingTask;
        ChatVoiceType chatVoiceType2 = chatVoiceType;
        String str3 = str2;
        List list2 = list;
        NextPhraseItem nextPhraseItem2 = nextPhraseItem;
        return freeSpeakingChatStartData.copy(i, str, z, z2, list2, nextPhraseItem2, chatVoiceType2, str3, i8, freeSpeakingTask2, i6, i7);
    }

    /* renamed from: component1, reason: from getter */
    public final int getChatId() {
        return this.chatId;
    }

    /* renamed from: component10, reason: from getter */
    public final FreeSpeakingTask getTask() {
        return this.task;
    }

    /* renamed from: component11, reason: from getter */
    public final int getTotalTasks() {
        return this.totalTasks;
    }

    /* renamed from: component12, reason: from getter */
    public final int getCompletedTasks() {
        return this.completedTasks;
    }

    /* renamed from: component2, reason: from getter */
    public final String getPartnerName() {
        return this.partnerName;
    }

    /* renamed from: component3, reason: from getter */
    public final boolean getIsNew() {
        return this.isNew;
    }

    /* renamed from: component4, reason: from getter */
    public final boolean getCompleted() {
        return this.completed;
    }

    public final List<ChatMessageItem> component5() {
        return this.messages;
    }

    /* renamed from: component6, reason: from getter */
    public final NextPhraseItem getNextPhrase() {
        return this.nextPhrase;
    }

    /* renamed from: component7, reason: from getter */
    public final ChatVoiceType getLocalTTSVoiceType() {
        return this.localTTSVoiceType;
    }

    /* renamed from: component8, reason: from getter */
    public final String getDescription() {
        return this.description;
    }

    /* renamed from: component9, reason: from getter */
    public final int getMaxUsersPhraseCount() {
        return this.maxUsersPhraseCount;
    }

    public final FreeSpeakingChatStartData copy(int chatId, String partnerName, boolean isNew, boolean completed, List<ChatMessageItem> messages, NextPhraseItem nextPhrase, ChatVoiceType localTTSVoiceType, String description, int maxUsersPhraseCount, FreeSpeakingTask task, int totalTasks, int completedTasks) {
        Intrinsics.checkNotNullParameter(partnerName, "partnerName");
        Intrinsics.checkNotNullParameter(messages, "messages");
        Intrinsics.checkNotNullParameter(nextPhrase, "nextPhrase");
        Intrinsics.checkNotNullParameter(localTTSVoiceType, "localTTSVoiceType");
        Intrinsics.checkNotNullParameter(description, "description");
        Intrinsics.checkNotNullParameter(task, "task");
        return new FreeSpeakingChatStartData(chatId, partnerName, isNew, completed, messages, nextPhrase, localTTSVoiceType, description, maxUsersPhraseCount, task, totalTasks, completedTasks);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FreeSpeakingChatStartData)) {
            return false;
        }
        FreeSpeakingChatStartData freeSpeakingChatStartData = (FreeSpeakingChatStartData) other;
        return this.chatId == freeSpeakingChatStartData.chatId && Intrinsics.areEqual(this.partnerName, freeSpeakingChatStartData.partnerName) && this.isNew == freeSpeakingChatStartData.isNew && this.completed == freeSpeakingChatStartData.completed && Intrinsics.areEqual(this.messages, freeSpeakingChatStartData.messages) && Intrinsics.areEqual(this.nextPhrase, freeSpeakingChatStartData.nextPhrase) && this.localTTSVoiceType == freeSpeakingChatStartData.localTTSVoiceType && Intrinsics.areEqual(this.description, freeSpeakingChatStartData.description) && this.maxUsersPhraseCount == freeSpeakingChatStartData.maxUsersPhraseCount && Intrinsics.areEqual(this.task, freeSpeakingChatStartData.task) && this.totalTasks == freeSpeakingChatStartData.totalTasks && this.completedTasks == freeSpeakingChatStartData.completedTasks;
    }

    public int hashCode() {
        return (((((((((((((((((((((Integer.hashCode(this.chatId) * 31) + this.partnerName.hashCode()) * 31) + Boolean.hashCode(this.isNew)) * 31) + Boolean.hashCode(this.completed)) * 31) + this.messages.hashCode()) * 31) + this.nextPhrase.hashCode()) * 31) + this.localTTSVoiceType.hashCode()) * 31) + this.description.hashCode()) * 31) + Integer.hashCode(this.maxUsersPhraseCount)) * 31) + this.task.hashCode()) * 31) + Integer.hashCode(this.totalTasks)) * 31) + Integer.hashCode(this.completedTasks);
    }

    public String toString() {
        return "FreeSpeakingChatStartData(chatId=" + this.chatId + ", partnerName=" + this.partnerName + ", isNew=" + this.isNew + ", completed=" + this.completed + ", messages=" + this.messages + ", nextPhrase=" + this.nextPhrase + ", localTTSVoiceType=" + this.localTTSVoiceType + ", description=" + this.description + ", maxUsersPhraseCount=" + this.maxUsersPhraseCount + ", task=" + this.task + ", totalTasks=" + this.totalTasks + ", completedTasks=" + this.completedTasks + ")";
    }

    public FreeSpeakingChatStartData(int i, String partnerName, boolean z, boolean z2, List<ChatMessageItem> messages, NextPhraseItem nextPhrase, ChatVoiceType localTTSVoiceType, String description, int i2, FreeSpeakingTask task, int i3, int i4) {
        Intrinsics.checkNotNullParameter(partnerName, "partnerName");
        Intrinsics.checkNotNullParameter(messages, "messages");
        Intrinsics.checkNotNullParameter(nextPhrase, "nextPhrase");
        Intrinsics.checkNotNullParameter(localTTSVoiceType, "localTTSVoiceType");
        Intrinsics.checkNotNullParameter(description, "description");
        Intrinsics.checkNotNullParameter(task, "task");
        this.chatId = i;
        this.partnerName = partnerName;
        this.isNew = z;
        this.completed = z2;
        this.messages = messages;
        this.nextPhrase = nextPhrase;
        this.localTTSVoiceType = localTTSVoiceType;
        this.description = description;
        this.maxUsersPhraseCount = i2;
        this.task = task;
        this.totalTasks = i3;
        this.completedTasks = i4;
    }

    public final int getChatId() {
        return this.chatId;
    }

    public final String getPartnerName() {
        return this.partnerName;
    }

    public final boolean isNew() {
        return this.isNew;
    }

    public final boolean getCompleted() {
        return this.completed;
    }

    public final List<ChatMessageItem> getMessages() {
        return this.messages;
    }

    public final NextPhraseItem getNextPhrase() {
        return this.nextPhrase;
    }

    public final ChatVoiceType getLocalTTSVoiceType() {
        return this.localTTSVoiceType;
    }

    public final String getDescription() {
        return this.description;
    }

    public final int getMaxUsersPhraseCount() {
        return this.maxUsersPhraseCount;
    }

    public final FreeSpeakingTask getTask() {
        return this.task;
    }

    public final int getTotalTasks() {
        return this.totalTasks;
    }

    public final int getCompletedTasks() {
        return this.completedTasks;
    }
}
