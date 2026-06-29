package com.lolaspeak.lolaspeak.networking.model.chatpractice;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ChatDetails.kt */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\"\b\u0086\b\u0018\u00002\u00020\u0001Ba\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\r\u0012\u0006\u0010\u000e\u001a\u00020\u0003\u0012\u000e\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\r\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0011\u0010\u0012J\t\u0010!\u001a\u00020\u0003HÆ\u0003J\t\u0010\"\u001a\u00020\u0005HÆ\u0003J\t\u0010#\u001a\u00020\u0007HÆ\u0003J\t\u0010$\u001a\u00020\tHÆ\u0003J\u000b\u0010%\u001a\u0004\u0018\u00010\u000bHÆ\u0003J\u000f\u0010&\u001a\b\u0012\u0004\u0012\u00020\u000b0\rHÆ\u0003J\t\u0010'\u001a\u00020\u0003HÆ\u0003J\u0011\u0010(\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\rHÆ\u0003J\u000b\u0010)\u001a\u0004\u0018\u00010\u0005HÆ\u0003Ju\u0010*\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b2\u000e\b\u0002\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\r2\b\b\u0002\u0010\u000e\u001a\u00020\u00032\u0010\b\u0002\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\r2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010+\u001a\u00020\t2\b\u0010,\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010-\u001a\u00020\u0003HÖ\u0001J\t\u0010.\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0013\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0017\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\r¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u0016\u0010\u000e\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u0014R\u001e\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\r8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u001eR\u0013\u0010\u0010\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u0016¨\u0006/"}, d2 = {"Lcom/lolaspeak/lolaspeak/networking/model/chatpractice/ChatDetails;", "", "id", "", "title", "", "partner", "Lcom/lolaspeak/lolaspeak/networking/model/chatpractice/ChatDetailsPartner;", "started", "", "next", "Lcom/lolaspeak/lolaspeak/networking/model/chatpractice/ChatPhrase;", "phrases", "", "totalPhrasesCount", "isUserPhraseMap", "theme", "<init>", "(ILjava/lang/String;Lcom/lolaspeak/lolaspeak/networking/model/chatpractice/ChatDetailsPartner;ZLcom/lolaspeak/lolaspeak/networking/model/chatpractice/ChatPhrase;Ljava/util/List;ILjava/util/List;Ljava/lang/String;)V", "getId", "()I", "getTitle", "()Ljava/lang/String;", "getPartner", "()Lcom/lolaspeak/lolaspeak/networking/model/chatpractice/ChatDetailsPartner;", "getStarted", "()Z", "getNext", "()Lcom/lolaspeak/lolaspeak/networking/model/chatpractice/ChatPhrase;", "getPhrases", "()Ljava/util/List;", "getTotalPhrasesCount", "getTheme", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "other", "hashCode", "toString", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class ChatDetails {
    private final int id;

    @SerializedName("is_user_phrase_map")
    private final List<Boolean> isUserPhraseMap;
    private final ChatPhrase next;
    private final ChatDetailsPartner partner;
    private final List<ChatPhrase> phrases;
    private final boolean started;
    private final String theme;
    private final String title;

    @SerializedName("total_phrases_count")
    private final int totalPhrasesCount;

    public static /* synthetic */ ChatDetails copy$default(ChatDetails chatDetails, int i, String str, ChatDetailsPartner chatDetailsPartner, boolean z, ChatPhrase chatPhrase, List list, int i2, List list2, String str2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i = chatDetails.id;
        }
        if ((i3 & 2) != 0) {
            str = chatDetails.title;
        }
        if ((i3 & 4) != 0) {
            chatDetailsPartner = chatDetails.partner;
        }
        if ((i3 & 8) != 0) {
            z = chatDetails.started;
        }
        if ((i3 & 16) != 0) {
            chatPhrase = chatDetails.next;
        }
        if ((i3 & 32) != 0) {
            list = chatDetails.phrases;
        }
        if ((i3 & 64) != 0) {
            i2 = chatDetails.totalPhrasesCount;
        }
        if ((i3 & 128) != 0) {
            list2 = chatDetails.isUserPhraseMap;
        }
        if ((i3 & 256) != 0) {
            str2 = chatDetails.theme;
        }
        List list3 = list2;
        String str3 = str2;
        List list4 = list;
        int i4 = i2;
        ChatPhrase chatPhrase2 = chatPhrase;
        ChatDetailsPartner chatDetailsPartner2 = chatDetailsPartner;
        return chatDetails.copy(i, str, chatDetailsPartner2, z, chatPhrase2, list4, i4, list3, str3);
    }

    /* renamed from: component1, reason: from getter */
    public final int getId() {
        return this.id;
    }

    /* renamed from: component2, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* renamed from: component3, reason: from getter */
    public final ChatDetailsPartner getPartner() {
        return this.partner;
    }

    /* renamed from: component4, reason: from getter */
    public final boolean getStarted() {
        return this.started;
    }

    /* renamed from: component5, reason: from getter */
    public final ChatPhrase getNext() {
        return this.next;
    }

    public final List<ChatPhrase> component6() {
        return this.phrases;
    }

    /* renamed from: component7, reason: from getter */
    public final int getTotalPhrasesCount() {
        return this.totalPhrasesCount;
    }

    public final List<Boolean> component8() {
        return this.isUserPhraseMap;
    }

    /* renamed from: component9, reason: from getter */
    public final String getTheme() {
        return this.theme;
    }

    public final ChatDetails copy(int id, String title, ChatDetailsPartner partner, boolean started, ChatPhrase next, List<ChatPhrase> phrases, int totalPhrasesCount, List<Boolean> isUserPhraseMap, String theme) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(partner, "partner");
        Intrinsics.checkNotNullParameter(phrases, "phrases");
        return new ChatDetails(id, title, partner, started, next, phrases, totalPhrasesCount, isUserPhraseMap, theme);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ChatDetails)) {
            return false;
        }
        ChatDetails chatDetails = (ChatDetails) other;
        return this.id == chatDetails.id && Intrinsics.areEqual(this.title, chatDetails.title) && Intrinsics.areEqual(this.partner, chatDetails.partner) && this.started == chatDetails.started && Intrinsics.areEqual(this.next, chatDetails.next) && Intrinsics.areEqual(this.phrases, chatDetails.phrases) && this.totalPhrasesCount == chatDetails.totalPhrasesCount && Intrinsics.areEqual(this.isUserPhraseMap, chatDetails.isUserPhraseMap) && Intrinsics.areEqual(this.theme, chatDetails.theme);
    }

    public int hashCode() {
        int hashCode = ((((((Integer.hashCode(this.id) * 31) + this.title.hashCode()) * 31) + this.partner.hashCode()) * 31) + Boolean.hashCode(this.started)) * 31;
        ChatPhrase chatPhrase = this.next;
        int hashCode2 = (((((hashCode + (chatPhrase == null ? 0 : chatPhrase.hashCode())) * 31) + this.phrases.hashCode()) * 31) + Integer.hashCode(this.totalPhrasesCount)) * 31;
        List<Boolean> list = this.isUserPhraseMap;
        int hashCode3 = (hashCode2 + (list == null ? 0 : list.hashCode())) * 31;
        String str = this.theme;
        return hashCode3 + (str != null ? str.hashCode() : 0);
    }

    public String toString() {
        return "ChatDetails(id=" + this.id + ", title=" + this.title + ", partner=" + this.partner + ", started=" + this.started + ", next=" + this.next + ", phrases=" + this.phrases + ", totalPhrasesCount=" + this.totalPhrasesCount + ", isUserPhraseMap=" + this.isUserPhraseMap + ", theme=" + this.theme + ")";
    }

    public ChatDetails(int i, String title, ChatDetailsPartner partner, boolean z, ChatPhrase chatPhrase, List<ChatPhrase> phrases, int i2, List<Boolean> list, String str) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(partner, "partner");
        Intrinsics.checkNotNullParameter(phrases, "phrases");
        this.id = i;
        this.title = title;
        this.partner = partner;
        this.started = z;
        this.next = chatPhrase;
        this.phrases = phrases;
        this.totalPhrasesCount = i2;
        this.isUserPhraseMap = list;
        this.theme = str;
    }

    public final int getId() {
        return this.id;
    }

    public final String getTitle() {
        return this.title;
    }

    public final ChatDetailsPartner getPartner() {
        return this.partner;
    }

    public final boolean getStarted() {
        return this.started;
    }

    public final ChatPhrase getNext() {
        return this.next;
    }

    public final List<ChatPhrase> getPhrases() {
        return this.phrases;
    }

    public final int getTotalPhrasesCount() {
        return this.totalPhrasesCount;
    }

    public final List<Boolean> isUserPhraseMap() {
        return this.isUserPhraseMap;
    }

    public final String getTheme() {
        return this.theme;
    }
}
