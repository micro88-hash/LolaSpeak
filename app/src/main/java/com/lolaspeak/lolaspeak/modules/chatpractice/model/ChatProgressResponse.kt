package com.lolaspeak.lolaspeak.modules.chatpractice.model;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ChatProgressResponse.kt */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b'\b\u0086\b\u0018\u00002\u00020\u0001B\u0081\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n\u0012\b\b\u0002\u0010\u000b\u001a\u00020\f\u0012\b\b\u0002\u0010\r\u001a\u00020\f\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u000f\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u000f\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u000f\u0012\b\b\u0002\u0010\u0012\u001a\u00020\f\u0012\b\b\u0002\u0010\u0013\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0014\u001a\u00020\u0015¢\u0006\u0004\b\u0016\u0010\u0017J\t\u0010+\u001a\u00020\u0003HÆ\u0003J\t\u0010,\u001a\u00020\u0005HÆ\u0003J\u000f\u0010-\u001a\b\u0012\u0004\u0012\u00020\b0\u0007HÆ\u0003J\u000b\u0010.\u001a\u0004\u0018\u00010\nHÆ\u0003J\t\u0010/\u001a\u00020\fHÆ\u0003J\t\u00100\u001a\u00020\fHÆ\u0003J\t\u00101\u001a\u00020\u000fHÆ\u0003J\t\u00102\u001a\u00020\u000fHÆ\u0003J\t\u00103\u001a\u00020\u000fHÆ\u0003J\t\u00104\u001a\u00020\fHÆ\u0003J\t\u00105\u001a\u00020\u0003HÆ\u0003J\t\u00106\u001a\u00020\u0015HÆ\u0003J\u0089\u0001\u00107\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n2\b\b\u0002\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010\r\u001a\u00020\f2\b\b\u0002\u0010\u000e\u001a\u00020\u000f2\b\b\u0002\u0010\u0010\u001a\u00020\u000f2\b\b\u0002\u0010\u0011\u001a\u00020\u000f2\b\b\u0002\u0010\u0012\u001a\u00020\f2\b\b\u0002\u0010\u0013\u001a\u00020\u00032\b\b\u0002\u0010\u0014\u001a\u00020\u0015HÆ\u0001J\u0013\u00108\u001a\u00020\f2\b\u00109\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010:\u001a\u00020\u000fHÖ\u0001J\t\u0010;\u001a\u00020\u0015HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0013\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u0011\u0010\u000b\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b \u0010!R\u0011\u0010\r\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010!R\u0011\u0010\u000e\u001a\u00020\u000f¢\u0006\b\n\u0000\u001a\u0004\b#\u0010$R\u0011\u0010\u0010\u001a\u00020\u000f¢\u0006\b\n\u0000\u001a\u0004\b%\u0010$R\u0011\u0010\u0011\u001a\u00020\u000f¢\u0006\b\n\u0000\u001a\u0004\b&\u0010$R\u0011\u0010\u0012\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b'\u0010!R\u0011\u0010\u0013\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b(\u0010\u0019R\u0011\u0010\u0014\u001a\u00020\u0015¢\u0006\b\n\u0000\u001a\u0004\b)\u0010*¨\u0006<"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/chatpractice/model/ChatProgressResponse;", "", "chatQuality", "", "nextPhrase", "Lcom/lolaspeak/lolaspeak/modules/chatpractice/model/NextPhraseItem;", "messages", "", "Lcom/lolaspeak/lolaspeak/modules/chatpractice/model/ChatMessageItem;", "freeSpeakingTask", "Lcom/lolaspeak/lolaspeak/modules/chatpractice/model/FreeSpeakingTask;", "currentFreeSpeakingTaskCompleted", "", "freeSpeakingCompleted", "freeSpeakingTotalTasks", "", "freeSpeakingCompletedTasks", "freeSpeakingWordsSpoken", "freeSpeakingAvailable", "freeSpeakingNativeness", "freeSpeakingLevel", "", "<init>", "(FLcom/lolaspeak/lolaspeak/modules/chatpractice/model/NextPhraseItem;Ljava/util/List;Lcom/lolaspeak/lolaspeak/modules/chatpractice/model/FreeSpeakingTask;ZZIIIZFLjava/lang/String;)V", "getChatQuality", "()F", "getNextPhrase", "()Lcom/lolaspeak/lolaspeak/modules/chatpractice/model/NextPhraseItem;", "getMessages", "()Ljava/util/List;", "getFreeSpeakingTask", "()Lcom/lolaspeak/lolaspeak/modules/chatpractice/model/FreeSpeakingTask;", "getCurrentFreeSpeakingTaskCompleted", "()Z", "getFreeSpeakingCompleted", "getFreeSpeakingTotalTasks", "()I", "getFreeSpeakingCompletedTasks", "getFreeSpeakingWordsSpoken", "getFreeSpeakingAvailable", "getFreeSpeakingNativeness", "getFreeSpeakingLevel", "()Ljava/lang/String;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "copy", "equals", "other", "hashCode", "toString", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class ChatProgressResponse {
    private final float chatQuality;
    private final boolean currentFreeSpeakingTaskCompleted;
    private final boolean freeSpeakingAvailable;
    private final boolean freeSpeakingCompleted;
    private final int freeSpeakingCompletedTasks;
    private final String freeSpeakingLevel;
    private final float freeSpeakingNativeness;
    private final FreeSpeakingTask freeSpeakingTask;
    private final int freeSpeakingTotalTasks;
    private final int freeSpeakingWordsSpoken;
    private final List<ChatMessageItem> messages;
    private final NextPhraseItem nextPhrase;

    public static /* synthetic */ ChatProgressResponse copy$default(ChatProgressResponse chatProgressResponse, float f, NextPhraseItem nextPhraseItem, List list, FreeSpeakingTask freeSpeakingTask, boolean z, boolean z2, int i, int i2, int i3, boolean z3, float f2, String str, int i4, Object obj) {
        if ((i4 & 1) != 0) {
            f = chatProgressResponse.chatQuality;
        }
        if ((i4 & 2) != 0) {
            nextPhraseItem = chatProgressResponse.nextPhrase;
        }
        if ((i4 & 4) != 0) {
            list = chatProgressResponse.messages;
        }
        if ((i4 & 8) != 0) {
            freeSpeakingTask = chatProgressResponse.freeSpeakingTask;
        }
        if ((i4 & 16) != 0) {
            z = chatProgressResponse.currentFreeSpeakingTaskCompleted;
        }
        if ((i4 & 32) != 0) {
            z2 = chatProgressResponse.freeSpeakingCompleted;
        }
        if ((i4 & 64) != 0) {
            i = chatProgressResponse.freeSpeakingTotalTasks;
        }
        if ((i4 & 128) != 0) {
            i2 = chatProgressResponse.freeSpeakingCompletedTasks;
        }
        if ((i4 & 256) != 0) {
            i3 = chatProgressResponse.freeSpeakingWordsSpoken;
        }
        if ((i4 & 512) != 0) {
            z3 = chatProgressResponse.freeSpeakingAvailable;
        }
        if ((i4 & 1024) != 0) {
            f2 = chatProgressResponse.freeSpeakingNativeness;
        }
        if ((i4 & 2048) != 0) {
            str = chatProgressResponse.freeSpeakingLevel;
        }
        float f3 = f2;
        String str2 = str;
        int i5 = i3;
        boolean z4 = z3;
        int i6 = i;
        int i7 = i2;
        boolean z5 = z;
        boolean z6 = z2;
        return chatProgressResponse.copy(f, nextPhraseItem, list, freeSpeakingTask, z5, z6, i6, i7, i5, z4, f3, str2);
    }

    /* renamed from: component1, reason: from getter */
    public final float getChatQuality() {
        return this.chatQuality;
    }

    /* renamed from: component10, reason: from getter */
    public final boolean getFreeSpeakingAvailable() {
        return this.freeSpeakingAvailable;
    }

    /* renamed from: component11, reason: from getter */
    public final float getFreeSpeakingNativeness() {
        return this.freeSpeakingNativeness;
    }

    /* renamed from: component12, reason: from getter */
    public final String getFreeSpeakingLevel() {
        return this.freeSpeakingLevel;
    }

    /* renamed from: component2, reason: from getter */
    public final NextPhraseItem getNextPhrase() {
        return this.nextPhrase;
    }

    public final List<ChatMessageItem> component3() {
        return this.messages;
    }

    /* renamed from: component4, reason: from getter */
    public final FreeSpeakingTask getFreeSpeakingTask() {
        return this.freeSpeakingTask;
    }

    /* renamed from: component5, reason: from getter */
    public final boolean getCurrentFreeSpeakingTaskCompleted() {
        return this.currentFreeSpeakingTaskCompleted;
    }

    /* renamed from: component6, reason: from getter */
    public final boolean getFreeSpeakingCompleted() {
        return this.freeSpeakingCompleted;
    }

    /* renamed from: component7, reason: from getter */
    public final int getFreeSpeakingTotalTasks() {
        return this.freeSpeakingTotalTasks;
    }

    /* renamed from: component8, reason: from getter */
    public final int getFreeSpeakingCompletedTasks() {
        return this.freeSpeakingCompletedTasks;
    }

    /* renamed from: component9, reason: from getter */
    public final int getFreeSpeakingWordsSpoken() {
        return this.freeSpeakingWordsSpoken;
    }

    public final ChatProgressResponse copy(float chatQuality, NextPhraseItem nextPhrase, List<ChatMessageItem> messages, FreeSpeakingTask freeSpeakingTask, boolean currentFreeSpeakingTaskCompleted, boolean freeSpeakingCompleted, int freeSpeakingTotalTasks, int freeSpeakingCompletedTasks, int freeSpeakingWordsSpoken, boolean freeSpeakingAvailable, float freeSpeakingNativeness, String freeSpeakingLevel) {
        Intrinsics.checkNotNullParameter(nextPhrase, "nextPhrase");
        Intrinsics.checkNotNullParameter(messages, "messages");
        Intrinsics.checkNotNullParameter(freeSpeakingLevel, "freeSpeakingLevel");
        return new ChatProgressResponse(chatQuality, nextPhrase, messages, freeSpeakingTask, currentFreeSpeakingTaskCompleted, freeSpeakingCompleted, freeSpeakingTotalTasks, freeSpeakingCompletedTasks, freeSpeakingWordsSpoken, freeSpeakingAvailable, freeSpeakingNativeness, freeSpeakingLevel);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ChatProgressResponse)) {
            return false;
        }
        ChatProgressResponse chatProgressResponse = (ChatProgressResponse) other;
        return Float.compare(this.chatQuality, chatProgressResponse.chatQuality) == 0 && Intrinsics.areEqual(this.nextPhrase, chatProgressResponse.nextPhrase) && Intrinsics.areEqual(this.messages, chatProgressResponse.messages) && Intrinsics.areEqual(this.freeSpeakingTask, chatProgressResponse.freeSpeakingTask) && this.currentFreeSpeakingTaskCompleted == chatProgressResponse.currentFreeSpeakingTaskCompleted && this.freeSpeakingCompleted == chatProgressResponse.freeSpeakingCompleted && this.freeSpeakingTotalTasks == chatProgressResponse.freeSpeakingTotalTasks && this.freeSpeakingCompletedTasks == chatProgressResponse.freeSpeakingCompletedTasks && this.freeSpeakingWordsSpoken == chatProgressResponse.freeSpeakingWordsSpoken && this.freeSpeakingAvailable == chatProgressResponse.freeSpeakingAvailable && Float.compare(this.freeSpeakingNativeness, chatProgressResponse.freeSpeakingNativeness) == 0 && Intrinsics.areEqual(this.freeSpeakingLevel, chatProgressResponse.freeSpeakingLevel);
    }

    public int hashCode() {
        int hashCode = ((((Float.hashCode(this.chatQuality) * 31) + this.nextPhrase.hashCode()) * 31) + this.messages.hashCode()) * 31;
        FreeSpeakingTask freeSpeakingTask = this.freeSpeakingTask;
        return ((((((((((((((((hashCode + (freeSpeakingTask == null ? 0 : freeSpeakingTask.hashCode())) * 31) + Boolean.hashCode(this.currentFreeSpeakingTaskCompleted)) * 31) + Boolean.hashCode(this.freeSpeakingCompleted)) * 31) + Integer.hashCode(this.freeSpeakingTotalTasks)) * 31) + Integer.hashCode(this.freeSpeakingCompletedTasks)) * 31) + Integer.hashCode(this.freeSpeakingWordsSpoken)) * 31) + Boolean.hashCode(this.freeSpeakingAvailable)) * 31) + Float.hashCode(this.freeSpeakingNativeness)) * 31) + this.freeSpeakingLevel.hashCode();
    }

    public String toString() {
        return "ChatProgressResponse(chatQuality=" + this.chatQuality + ", nextPhrase=" + this.nextPhrase + ", messages=" + this.messages + ", freeSpeakingTask=" + this.freeSpeakingTask + ", currentFreeSpeakingTaskCompleted=" + this.currentFreeSpeakingTaskCompleted + ", freeSpeakingCompleted=" + this.freeSpeakingCompleted + ", freeSpeakingTotalTasks=" + this.freeSpeakingTotalTasks + ", freeSpeakingCompletedTasks=" + this.freeSpeakingCompletedTasks + ", freeSpeakingWordsSpoken=" + this.freeSpeakingWordsSpoken + ", freeSpeakingAvailable=" + this.freeSpeakingAvailable + ", freeSpeakingNativeness=" + this.freeSpeakingNativeness + ", freeSpeakingLevel=" + this.freeSpeakingLevel + ")";
    }

    public ChatProgressResponse(float f, NextPhraseItem nextPhrase, List<ChatMessageItem> messages, FreeSpeakingTask freeSpeakingTask, boolean z, boolean z2, int i, int i2, int i3, boolean z3, float f2, String freeSpeakingLevel) {
        Intrinsics.checkNotNullParameter(nextPhrase, "nextPhrase");
        Intrinsics.checkNotNullParameter(messages, "messages");
        Intrinsics.checkNotNullParameter(freeSpeakingLevel, "freeSpeakingLevel");
        this.chatQuality = f;
        this.nextPhrase = nextPhrase;
        this.messages = messages;
        this.freeSpeakingTask = freeSpeakingTask;
        this.currentFreeSpeakingTaskCompleted = z;
        this.freeSpeakingCompleted = z2;
        this.freeSpeakingTotalTasks = i;
        this.freeSpeakingCompletedTasks = i2;
        this.freeSpeakingWordsSpoken = i3;
        this.freeSpeakingAvailable = z3;
        this.freeSpeakingNativeness = f2;
        this.freeSpeakingLevel = freeSpeakingLevel;
    }

    public final float getChatQuality() {
        return this.chatQuality;
    }

    public final NextPhraseItem getNextPhrase() {
        return this.nextPhrase;
    }

    public final List<ChatMessageItem> getMessages() {
        return this.messages;
    }

    public final FreeSpeakingTask getFreeSpeakingTask() {
        return this.freeSpeakingTask;
    }

    public final boolean getCurrentFreeSpeakingTaskCompleted() {
        return this.currentFreeSpeakingTaskCompleted;
    }

    public final boolean getFreeSpeakingCompleted() {
        return this.freeSpeakingCompleted;
    }

    public final int getFreeSpeakingTotalTasks() {
        return this.freeSpeakingTotalTasks;
    }

    public final int getFreeSpeakingCompletedTasks() {
        return this.freeSpeakingCompletedTasks;
    }

    public final int getFreeSpeakingWordsSpoken() {
        return this.freeSpeakingWordsSpoken;
    }

    public final boolean getFreeSpeakingAvailable() {
        return this.freeSpeakingAvailable;
    }

    public final float getFreeSpeakingNativeness() {
        return this.freeSpeakingNativeness;
    }

    public /* synthetic */ ChatProgressResponse(float f, NextPhraseItem nextPhraseItem, List list, FreeSpeakingTask freeSpeakingTask, boolean z, boolean z2, int i, int i2, int i3, boolean z3, float f2, String str, int i4, DefaultConstructorMarker defaultConstructorMarker) {
        this(f, nextPhraseItem, list, (i4 & 8) != 0 ? null : freeSpeakingTask, (i4 & 16) != 0 ? false : z, (i4 & 32) != 0 ? false : z2, (i4 & 64) != 0 ? 0 : i, (i4 & 128) != 0 ? 0 : i2, (i4 & 256) != 0 ? 0 : i3, (i4 & 512) != 0 ? false : z3, (i4 & 1024) != 0 ? 0.0f : f2, (i4 & 2048) != 0 ? "A1" : str);
    }

    public final String getFreeSpeakingLevel() {
        return this.freeSpeakingLevel;
    }
}
