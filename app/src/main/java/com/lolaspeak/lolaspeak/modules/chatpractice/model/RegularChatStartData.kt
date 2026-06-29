package com.lolaspeak.lolaspeak.modules.chatpractice.model;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: RegularChatStartData.kt */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001a\b\u0086\b\u0018\u00002\u00020\u0001BK\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\n\u0012\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\f0\n\u0012\u0006\u0010\r\u001a\u00020\u000e¢\u0006\u0004\b\u000f\u0010\u0010J\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0006HÆ\u0003J\t\u0010\u001f\u001a\u00020\bHÆ\u0003J\u000f\u0010 \u001a\b\u0012\u0004\u0012\u00020\b0\nHÆ\u0003J\u000f\u0010!\u001a\b\u0012\u0004\u0012\u00020\f0\nHÆ\u0003J\t\u0010\"\u001a\u00020\u000eHÆ\u0003J[\u0010#\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\b2\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\n2\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\f0\n2\b\b\u0002\u0010\r\u001a\u00020\u000eHÆ\u0001J\u0013\u0010$\u001a\u00020\b2\b\u0010%\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010&\u001a\u00020\u0006HÖ\u0001J\t\u0010'\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0012R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0017\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\n¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0018R\u0017\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\f0\n¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0018R\u0011\u0010\r\u001a\u00020\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001b¨\u0006("}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/chatpractice/model/RegularChatStartData;", "", "chatTitle", "", "partnerName", "totalPhrasesCount", "", "started", "", "isUserPhraseMap", "", "messages", "Lcom/lolaspeak/lolaspeak/modules/chatpractice/model/ChatMessageItem;", "nextPhrase", "Lcom/lolaspeak/lolaspeak/modules/chatpractice/model/NextPhraseItem;", "<init>", "(Ljava/lang/String;Ljava/lang/String;IZLjava/util/List;Ljava/util/List;Lcom/lolaspeak/lolaspeak/modules/chatpractice/model/NextPhraseItem;)V", "getChatTitle", "()Ljava/lang/String;", "getPartnerName", "getTotalPhrasesCount", "()I", "getStarted", "()Z", "()Ljava/util/List;", "getMessages", "getNextPhrase", "()Lcom/lolaspeak/lolaspeak/modules/chatpractice/model/NextPhraseItem;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "other", "hashCode", "toString", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class RegularChatStartData {
    private final String chatTitle;
    private final List<Boolean> isUserPhraseMap;
    private final List<ChatMessageItem> messages;
    private final NextPhraseItem nextPhrase;
    private final String partnerName;
    private final boolean started;
    private final int totalPhrasesCount;

    public static /* synthetic */ RegularChatStartData copy$default(RegularChatStartData regularChatStartData, String str, String str2, int i, boolean z, List list, List list2, NextPhraseItem nextPhraseItem, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = regularChatStartData.chatTitle;
        }
        if ((i2 & 2) != 0) {
            str2 = regularChatStartData.partnerName;
        }
        if ((i2 & 4) != 0) {
            i = regularChatStartData.totalPhrasesCount;
        }
        if ((i2 & 8) != 0) {
            z = regularChatStartData.started;
        }
        if ((i2 & 16) != 0) {
            list = regularChatStartData.isUserPhraseMap;
        }
        if ((i2 & 32) != 0) {
            list2 = regularChatStartData.messages;
        }
        if ((i2 & 64) != 0) {
            nextPhraseItem = regularChatStartData.nextPhrase;
        }
        List list3 = list2;
        NextPhraseItem nextPhraseItem2 = nextPhraseItem;
        List list4 = list;
        int i3 = i;
        return regularChatStartData.copy(str, str2, i3, z, list4, list3, nextPhraseItem2);
    }

    /* renamed from: component1, reason: from getter */
    public final String getChatTitle() {
        return this.chatTitle;
    }

    /* renamed from: component2, reason: from getter */
    public final String getPartnerName() {
        return this.partnerName;
    }

    /* renamed from: component3, reason: from getter */
    public final int getTotalPhrasesCount() {
        return this.totalPhrasesCount;
    }

    /* renamed from: component4, reason: from getter */
    public final boolean getStarted() {
        return this.started;
    }

    public final List<Boolean> component5() {
        return this.isUserPhraseMap;
    }

    public final List<ChatMessageItem> component6() {
        return this.messages;
    }

    /* renamed from: component7, reason: from getter */
    public final NextPhraseItem getNextPhrase() {
        return this.nextPhrase;
    }

    public final RegularChatStartData copy(String chatTitle, String partnerName, int totalPhrasesCount, boolean started, List<Boolean> isUserPhraseMap, List<ChatMessageItem> messages, NextPhraseItem nextPhrase) {
        Intrinsics.checkNotNullParameter(chatTitle, "chatTitle");
        Intrinsics.checkNotNullParameter(partnerName, "partnerName");
        Intrinsics.checkNotNullParameter(isUserPhraseMap, "isUserPhraseMap");
        Intrinsics.checkNotNullParameter(messages, "messages");
        Intrinsics.checkNotNullParameter(nextPhrase, "nextPhrase");
        return new RegularChatStartData(chatTitle, partnerName, totalPhrasesCount, started, isUserPhraseMap, messages, nextPhrase);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RegularChatStartData)) {
            return false;
        }
        RegularChatStartData regularChatStartData = (RegularChatStartData) other;
        return Intrinsics.areEqual(this.chatTitle, regularChatStartData.chatTitle) && Intrinsics.areEqual(this.partnerName, regularChatStartData.partnerName) && this.totalPhrasesCount == regularChatStartData.totalPhrasesCount && this.started == regularChatStartData.started && Intrinsics.areEqual(this.isUserPhraseMap, regularChatStartData.isUserPhraseMap) && Intrinsics.areEqual(this.messages, regularChatStartData.messages) && Intrinsics.areEqual(this.nextPhrase, regularChatStartData.nextPhrase);
    }

    public int hashCode() {
        return (((((((((((this.chatTitle.hashCode() * 31) + this.partnerName.hashCode()) * 31) + Integer.hashCode(this.totalPhrasesCount)) * 31) + Boolean.hashCode(this.started)) * 31) + this.isUserPhraseMap.hashCode()) * 31) + this.messages.hashCode()) * 31) + this.nextPhrase.hashCode();
    }

    public String toString() {
        return "RegularChatStartData(chatTitle=" + this.chatTitle + ", partnerName=" + this.partnerName + ", totalPhrasesCount=" + this.totalPhrasesCount + ", started=" + this.started + ", isUserPhraseMap=" + this.isUserPhraseMap + ", messages=" + this.messages + ", nextPhrase=" + this.nextPhrase + ")";
    }

    public RegularChatStartData(String chatTitle, String partnerName, int i, boolean z, List<Boolean> isUserPhraseMap, List<ChatMessageItem> messages, NextPhraseItem nextPhrase) {
        Intrinsics.checkNotNullParameter(chatTitle, "chatTitle");
        Intrinsics.checkNotNullParameter(partnerName, "partnerName");
        Intrinsics.checkNotNullParameter(isUserPhraseMap, "isUserPhraseMap");
        Intrinsics.checkNotNullParameter(messages, "messages");
        Intrinsics.checkNotNullParameter(nextPhrase, "nextPhrase");
        this.chatTitle = chatTitle;
        this.partnerName = partnerName;
        this.totalPhrasesCount = i;
        this.started = z;
        this.isUserPhraseMap = isUserPhraseMap;
        this.messages = messages;
        this.nextPhrase = nextPhrase;
    }

    public final String getChatTitle() {
        return this.chatTitle;
    }

    public final String getPartnerName() {
        return this.partnerName;
    }

    public final int getTotalPhrasesCount() {
        return this.totalPhrasesCount;
    }

    public final boolean getStarted() {
        return this.started;
    }

    public final List<Boolean> isUserPhraseMap() {
        return this.isUserPhraseMap;
    }

    public final List<ChatMessageItem> getMessages() {
        return this.messages;
    }

    public final NextPhraseItem getNextPhrase() {
        return this.nextPhrase;
    }
}
