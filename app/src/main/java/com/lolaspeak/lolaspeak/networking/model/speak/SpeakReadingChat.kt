package com.lolaspeak.lolaspeak.networking.model.speak;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.lolaspeak.lolaspeak.networking.model.journey.JourneyWordsProgressRequest;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: SpeakReadingChat.kt */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001e\b\u0086\b\u0018\u00002\u00020\u0001BI\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\t\u0012\u0006\u0010\r\u001a\u00020\u0005¢\u0006\u0004\b\u000e\u0010\u000fJ\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010 \u001a\u00020\tHÆ\u0003J\t\u0010!\u001a\u00020\u000bHÆ\u0003J\t\u0010\"\u001a\u00020\tHÆ\u0003J\t\u0010#\u001a\u00020\u0005HÆ\u0003J[\u0010$\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\t2\b\b\u0002\u0010\r\u001a\u00020\u0005HÆ\u0001J\u0013\u0010%\u001a\u00020\t2\b\u0010&\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010'\u001a\u00020\u0003HÖ\u0001J\t\u0010(\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0013R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0013R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0011\u0010\f\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0017R\u0011\u0010\r\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0013¨\u0006)"}, d2 = {"Lcom/lolaspeak/lolaspeak/networking/model/speak/SpeakReadingChat;", "", "id", "", "title", "", "theme", "cover", "available", "", "partner", "Lcom/lolaspeak/lolaspeak/networking/model/speak/SpeakReadingChatPartner;", "completed", "level", "<init>", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLcom/lolaspeak/lolaspeak/networking/model/speak/SpeakReadingChatPartner;ZLjava/lang/String;)V", "getId", "()I", "getTitle", "()Ljava/lang/String;", "getTheme", "getCover", "getAvailable", "()Z", "getPartner", "()Lcom/lolaspeak/lolaspeak/networking/model/speak/SpeakReadingChatPartner;", "getCompleted", "getLevel", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "equals", "other", "hashCode", "toString", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class SpeakReadingChat {
    private final boolean available;
    private final boolean completed;
    private final String cover;
    private final int id;
    private final String level;
    private final SpeakReadingChatPartner partner;
    private final String theme;
    private final String title;

    public static /* synthetic */ SpeakReadingChat copy$default(SpeakReadingChat speakReadingChat, int i, String str, String str2, String str3, boolean z, SpeakReadingChatPartner speakReadingChatPartner, boolean z2, String str4, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = speakReadingChat.id;
        }
        if ((i2 & 2) != 0) {
            str = speakReadingChat.title;
        }
        if ((i2 & 4) != 0) {
            str2 = speakReadingChat.theme;
        }
        if ((i2 & 8) != 0) {
            str3 = speakReadingChat.cover;
        }
        if ((i2 & 16) != 0) {
            z = speakReadingChat.available;
        }
        if ((i2 & 32) != 0) {
            speakReadingChatPartner = speakReadingChat.partner;
        }
        if ((i2 & 64) != 0) {
            z2 = speakReadingChat.completed;
        }
        if ((i2 & 128) != 0) {
            str4 = speakReadingChat.level;
        }
        boolean z3 = z2;
        String str5 = str4;
        boolean z4 = z;
        SpeakReadingChatPartner speakReadingChatPartner2 = speakReadingChatPartner;
        return speakReadingChat.copy(i, str, str2, str3, z4, speakReadingChatPartner2, z3, str5);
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
    public final String getTheme() {
        return this.theme;
    }

    /* renamed from: component4, reason: from getter */
    public final String getCover() {
        return this.cover;
    }

    /* renamed from: component5, reason: from getter */
    public final boolean getAvailable() {
        return this.available;
    }

    /* renamed from: component6, reason: from getter */
    public final SpeakReadingChatPartner getPartner() {
        return this.partner;
    }

    /* renamed from: component7, reason: from getter */
    public final boolean getCompleted() {
        return this.completed;
    }

    /* renamed from: component8, reason: from getter */
    public final String getLevel() {
        return this.level;
    }

    public final SpeakReadingChat copy(int id, String title, String theme, String cover, boolean available, SpeakReadingChatPartner partner, boolean completed, String level) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(theme, "theme");
        Intrinsics.checkNotNullParameter(partner, "partner");
        Intrinsics.checkNotNullParameter(level, "level");
        return new SpeakReadingChat(id, title, theme, cover, available, partner, completed, level);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SpeakReadingChat)) {
            return false;
        }
        SpeakReadingChat speakReadingChat = (SpeakReadingChat) other;
        return this.id == speakReadingChat.id && Intrinsics.areEqual(this.title, speakReadingChat.title) && Intrinsics.areEqual(this.theme, speakReadingChat.theme) && Intrinsics.areEqual(this.cover, speakReadingChat.cover) && this.available == speakReadingChat.available && Intrinsics.areEqual(this.partner, speakReadingChat.partner) && this.completed == speakReadingChat.completed && Intrinsics.areEqual(this.level, speakReadingChat.level);
    }

    public int hashCode() {
        int hashCode = ((((Integer.hashCode(this.id) * 31) + this.title.hashCode()) * 31) + this.theme.hashCode()) * 31;
        String str = this.cover;
        return ((((((((hashCode + (str == null ? 0 : str.hashCode())) * 31) + Boolean.hashCode(this.available)) * 31) + this.partner.hashCode()) * 31) + Boolean.hashCode(this.completed)) * 31) + this.level.hashCode();
    }

    public String toString() {
        return "SpeakReadingChat(id=" + this.id + ", title=" + this.title + ", theme=" + this.theme + ", cover=" + this.cover + ", available=" + this.available + ", partner=" + this.partner + ", completed=" + this.completed + ", level=" + this.level + ")";
    }

    public SpeakReadingChat(int i, String title, String theme, String str, boolean z, SpeakReadingChatPartner partner, boolean z2, String level) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(theme, "theme");
        Intrinsics.checkNotNullParameter(partner, "partner");
        Intrinsics.checkNotNullParameter(level, "level");
        this.id = i;
        this.title = title;
        this.theme = theme;
        this.cover = str;
        this.available = z;
        this.partner = partner;
        this.completed = z2;
        this.level = level;
    }

    public final int getId() {
        return this.id;
    }

    public final String getTitle() {
        return this.title;
    }

    public final String getTheme() {
        return this.theme;
    }

    public final String getCover() {
        return this.cover;
    }

    public final boolean getAvailable() {
        return this.available;
    }

    public final SpeakReadingChatPartner getPartner() {
        return this.partner;
    }

    public final boolean getCompleted() {
        return this.completed;
    }

    public final String getLevel() {
        return this.level;
    }
}
