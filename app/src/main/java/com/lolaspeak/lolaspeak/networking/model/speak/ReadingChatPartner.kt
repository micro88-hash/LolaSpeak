package com.lolaspeak.lolaspeak.networking.model.speak;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ReadingChatPartner.kt */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u001a\b\u0086\b\u0018\u00002\u00020\u0001BI\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t\u0012\u0006\u0010\u000b\u001a\u00020\u0003\u0012\u0006\u0010\f\u001a\u00020\r¢\u0006\u0004\b\u000e\u0010\u000fJ\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\n0\tHÆ\u0003J\t\u0010 \u001a\u00020\u0003HÆ\u0003J\t\u0010!\u001a\u00020\rHÆ\u0003JY\u0010\"\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00052\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\b\b\u0002\u0010\u000b\u001a\u00020\u00032\b\b\u0002\u0010\f\u001a\u00020\rHÆ\u0001J\u0013\u0010#\u001a\u00020\r2\b\u0010$\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010%\u001a\u00020\u0003HÖ\u0001J\t\u0010&\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0013R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0013R\u0017\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0016\u0010\u000b\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0011R\u0011\u0010\f\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001a¨\u0006'"}, d2 = {"Lcom/lolaspeak/lolaspeak/networking/model/speak/ReadingChatPartner;", "", "id", "", "name", "", "description", "cover", "chats", "", "Lcom/lolaspeak/lolaspeak/networking/model/speak/ReadingChatPreview;", "completedChatsCount", "started", "", "<init>", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;IZ)V", "getId", "()I", "getName", "()Ljava/lang/String;", "getDescription", "getCover", "getChats", "()Ljava/util/List;", "getCompletedChatsCount", "getStarted", "()Z", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "other", "hashCode", "toString", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class ReadingChatPartner {
    private final List<ReadingChatPreview> chats;

    @SerializedName("completed_chats_count")
    private final int completedChatsCount;
    private final String cover;
    private final String description;
    private final int id;
    private final String name;
    private final boolean started;

    public static /* synthetic */ ReadingChatPartner copy$default(ReadingChatPartner readingChatPartner, int i, String str, String str2, String str3, List list, int i2, boolean z, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i = readingChatPartner.id;
        }
        if ((i3 & 2) != 0) {
            str = readingChatPartner.name;
        }
        if ((i3 & 4) != 0) {
            str2 = readingChatPartner.description;
        }
        if ((i3 & 8) != 0) {
            str3 = readingChatPartner.cover;
        }
        if ((i3 & 16) != 0) {
            list = readingChatPartner.chats;
        }
        if ((i3 & 32) != 0) {
            i2 = readingChatPartner.completedChatsCount;
        }
        if ((i3 & 64) != 0) {
            z = readingChatPartner.started;
        }
        int i4 = i2;
        boolean z2 = z;
        List list2 = list;
        String str4 = str2;
        return readingChatPartner.copy(i, str, str4, str3, list2, i4, z2);
    }

    /* renamed from: component1, reason: from getter */
    public final int getId() {
        return this.id;
    }

    /* renamed from: component2, reason: from getter */
    public final String getName() {
        return this.name;
    }

    /* renamed from: component3, reason: from getter */
    public final String getDescription() {
        return this.description;
    }

    /* renamed from: component4, reason: from getter */
    public final String getCover() {
        return this.cover;
    }

    public final List<ReadingChatPreview> component5() {
        return this.chats;
    }

    /* renamed from: component6, reason: from getter */
    public final int getCompletedChatsCount() {
        return this.completedChatsCount;
    }

    /* renamed from: component7, reason: from getter */
    public final boolean getStarted() {
        return this.started;
    }

    public final ReadingChatPartner copy(int id, String name, String description, String cover, List<ReadingChatPreview> chats, int completedChatsCount, boolean started) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(chats, "chats");
        return new ReadingChatPartner(id, name, description, cover, chats, completedChatsCount, started);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ReadingChatPartner)) {
            return false;
        }
        ReadingChatPartner readingChatPartner = (ReadingChatPartner) other;
        return this.id == readingChatPartner.id && Intrinsics.areEqual(this.name, readingChatPartner.name) && Intrinsics.areEqual(this.description, readingChatPartner.description) && Intrinsics.areEqual(this.cover, readingChatPartner.cover) && Intrinsics.areEqual(this.chats, readingChatPartner.chats) && this.completedChatsCount == readingChatPartner.completedChatsCount && this.started == readingChatPartner.started;
    }

    public int hashCode() {
        int hashCode = ((Integer.hashCode(this.id) * 31) + this.name.hashCode()) * 31;
        String str = this.description;
        int hashCode2 = (hashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.cover;
        return ((((((hashCode2 + (str2 != null ? str2.hashCode() : 0)) * 31) + this.chats.hashCode()) * 31) + Integer.hashCode(this.completedChatsCount)) * 31) + Boolean.hashCode(this.started);
    }

    public String toString() {
        return "ReadingChatPartner(id=" + this.id + ", name=" + this.name + ", description=" + this.description + ", cover=" + this.cover + ", chats=" + this.chats + ", completedChatsCount=" + this.completedChatsCount + ", started=" + this.started + ")";
    }

    public ReadingChatPartner(int i, String name, String str, String str2, List<ReadingChatPreview> chats, int i2, boolean z) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(chats, "chats");
        this.id = i;
        this.name = name;
        this.description = str;
        this.cover = str2;
        this.chats = chats;
        this.completedChatsCount = i2;
        this.started = z;
    }

    public final int getId() {
        return this.id;
    }

    public final String getName() {
        return this.name;
    }

    public final String getDescription() {
        return this.description;
    }

    public final String getCover() {
        return this.cover;
    }

    public final List<ReadingChatPreview> getChats() {
        return this.chats;
    }

    public final int getCompletedChatsCount() {
        return this.completedChatsCount;
    }

    public final boolean getStarted() {
        return this.started;
    }
}
