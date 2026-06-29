package com.lolaspeak.lolaspeak.modules.readingchats.model;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ChatPartnerItem.kt */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u001e\b\u0086\b\u0018\u00002\u00020\u0001BO\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t\u0012\u0006\u0010\u000b\u001a\u00020\u0003\u0012\u0006\u0010\f\u001a\u00020\r\u0012\b\b\u0002\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010B\u0011\b\u0016\u0012\u0006\u0010\u0011\u001a\u00020\u0012¢\u0006\u0004\b\u000f\u0010\u0013B\u0011\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u000f\u0010\u0014J\t\u0010#\u001a\u00020\u0003HÆ\u0003J\t\u0010$\u001a\u00020\u0005HÆ\u0003J\t\u0010%\u001a\u00020\u0005HÆ\u0003J\t\u0010&\u001a\u00020\u0005HÆ\u0003J\u000f\u0010'\u001a\b\u0012\u0004\u0012\u00020\n0\tHÆ\u0003J\t\u0010(\u001a\u00020\u0003HÆ\u0003J\t\u0010)\u001a\u00020\rHÆ\u0003J\t\u0010*\u001a\u00020\rHÆ\u0003J_\u0010+\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00052\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\b\b\u0002\u0010\u000b\u001a\u00020\u00032\b\b\u0002\u0010\f\u001a\u00020\r2\b\b\u0002\u0010\u000e\u001a\u00020\rHÆ\u0001J\u0013\u0010,\u001a\u00020\r2\b\u0010-\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010.\u001a\u00020\u0003HÖ\u0001J\t\u0010/\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0018R\u0011\u0010\u0007\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0018R\u0017\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0011\u0010\u000b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0016R\u0011\u0010\f\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u001a\u0010\u000e\u001a\u00020\rX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010\u001f\"\u0004\b!\u0010\"¨\u00060"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/readingchats/model/ChatPartnerItem;", "", "id", "", "name", "", "description", "cover", "chats", "", "Lcom/lolaspeak/lolaspeak/modules/readingchats/model/ChatPreviewItem;", "completedChatsCount", "started", "", "selected", "<init>", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;IZZ)V", "model", "Lcom/lolaspeak/lolaspeak/networking/model/speak/ReadingChatPartner;", "(Lcom/lolaspeak/lolaspeak/networking/model/speak/ReadingChatPartner;)V", "(I)V", "getId", "()I", "getName", "()Ljava/lang/String;", "getDescription", "getCover", "getChats", "()Ljava/util/List;", "getCompletedChatsCount", "getStarted", "()Z", "getSelected", "setSelected", "(Z)V", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "equals", "other", "hashCode", "toString", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class ChatPartnerItem {
    private final List<ChatPreviewItem> chats;
    private final int completedChatsCount;
    private final String cover;
    private final String description;
    private final int id;
    private final String name;
    private boolean selected;
    private final boolean started;

    public static /* synthetic */ ChatPartnerItem copy$default(ChatPartnerItem chatPartnerItem, int i, String str, String str2, String str3, List list, int i2, boolean z, boolean z2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i = chatPartnerItem.id;
        }
        if ((i3 & 2) != 0) {
            str = chatPartnerItem.name;
        }
        if ((i3 & 4) != 0) {
            str2 = chatPartnerItem.description;
        }
        if ((i3 & 8) != 0) {
            str3 = chatPartnerItem.cover;
        }
        if ((i3 & 16) != 0) {
            list = chatPartnerItem.chats;
        }
        if ((i3 & 32) != 0) {
            i2 = chatPartnerItem.completedChatsCount;
        }
        if ((i3 & 64) != 0) {
            z = chatPartnerItem.started;
        }
        if ((i3 & 128) != 0) {
            z2 = chatPartnerItem.selected;
        }
        boolean z3 = z;
        boolean z4 = z2;
        List list2 = list;
        int i4 = i2;
        return chatPartnerItem.copy(i, str, str2, str3, list2, i4, z3, z4);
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

    public final List<ChatPreviewItem> component5() {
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

    /* renamed from: component8, reason: from getter */
    public final boolean getSelected() {
        return this.selected;
    }

    public final ChatPartnerItem copy(int id, String name, String description, String cover, List<ChatPreviewItem> chats, int completedChatsCount, boolean started, boolean selected) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(description, "description");
        Intrinsics.checkNotNullParameter(cover, "cover");
        Intrinsics.checkNotNullParameter(chats, "chats");
        return new ChatPartnerItem(id, name, description, cover, chats, completedChatsCount, started, selected);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ChatPartnerItem)) {
            return false;
        }
        ChatPartnerItem chatPartnerItem = (ChatPartnerItem) other;
        return this.id == chatPartnerItem.id && Intrinsics.areEqual(this.name, chatPartnerItem.name) && Intrinsics.areEqual(this.description, chatPartnerItem.description) && Intrinsics.areEqual(this.cover, chatPartnerItem.cover) && Intrinsics.areEqual(this.chats, chatPartnerItem.chats) && this.completedChatsCount == chatPartnerItem.completedChatsCount && this.started == chatPartnerItem.started && this.selected == chatPartnerItem.selected;
    }

    public int hashCode() {
        return (((((((((((((Integer.hashCode(this.id) * 31) + this.name.hashCode()) * 31) + this.description.hashCode()) * 31) + this.cover.hashCode()) * 31) + this.chats.hashCode()) * 31) + Integer.hashCode(this.completedChatsCount)) * 31) + Boolean.hashCode(this.started)) * 31) + Boolean.hashCode(this.selected);
    }

    public String toString() {
        return "ChatPartnerItem(id=" + this.id + ", name=" + this.name + ", description=" + this.description + ", cover=" + this.cover + ", chats=" + this.chats + ", completedChatsCount=" + this.completedChatsCount + ", started=" + this.started + ", selected=" + this.selected + ")";
    }

    public ChatPartnerItem(int i, String name, String description, String cover, List<ChatPreviewItem> chats, int i2, boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(description, "description");
        Intrinsics.checkNotNullParameter(cover, "cover");
        Intrinsics.checkNotNullParameter(chats, "chats");
        this.id = i;
        this.name = name;
        this.description = description;
        this.cover = cover;
        this.chats = chats;
        this.completedChatsCount = i2;
        this.started = z;
        this.selected = z2;
    }

    public /* synthetic */ ChatPartnerItem(int i, String str, String str2, String str3, List list, int i2, boolean z, boolean z2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(i, str, str2, str3, list, i2, z, (i3 & 128) != 0 ? false : z2);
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

    public final List<ChatPreviewItem> getChats() {
        return this.chats;
    }

    public final int getCompletedChatsCount() {
        return this.completedChatsCount;
    }

    public final boolean getStarted() {
        return this.started;
    }

    public final boolean getSelected() {
        return this.selected;
    }

    public final void setSelected(boolean z) {
        this.selected = z;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public ChatPartnerItem(com.lolaspeak.lolaspeak.networking.model.speak.ReadingChatPartner r13) {
        /*
            r12 = this;
            java.lang.String r0 = "model"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r13, r0)
            int r2 = r13.getId()
            java.lang.String r3 = r13.getName()
            java.lang.String r0 = r13.getDescription()
            java.lang.String r1 = ""
            if (r0 != 0) goto L17
            r4 = r1
            goto L18
        L17:
            r4 = r0
        L18:
            java.lang.String r0 = r13.getCover()
            if (r0 != 0) goto L20
            r5 = r1
            goto L21
        L20:
            r5 = r0
        L21:
            java.util.List r0 = r13.getChats()
            java.lang.Iterable r0 = (java.lang.Iterable) r0
            java.util.ArrayList r1 = new java.util.ArrayList
            r6 = 10
            int r6 = kotlin.collections.CollectionsKt.collectionSizeOrDefault(r0, r6)
            r1.<init>(r6)
            java.util.Collection r1 = (java.util.Collection) r1
            java.util.Iterator r0 = r0.iterator()
        L38:
            boolean r6 = r0.hasNext()
            if (r6 == 0) goto L4d
            java.lang.Object r6 = r0.next()
            com.lolaspeak.lolaspeak.networking.model.speak.ReadingChatPreview r6 = (com.lolaspeak.lolaspeak.networking.model.speak.ReadingChatPreview) r6
            com.lolaspeak.lolaspeak.modules.readingchats.model.ChatPreviewItem r7 = new com.lolaspeak.lolaspeak.modules.readingchats.model.ChatPreviewItem
            r7.<init>(r6)
            r1.add(r7)
            goto L38
        L4d:
            r6 = r1
            java.util.List r6 = (java.util.List) r6
            int r7 = r13.getCompletedChatsCount()
            boolean r8 = r13.getStarted()
            r10 = 128(0x80, float:1.8E-43)
            r11 = 0
            r9 = 0
            r1 = r12
            r1.<init>(r2, r3, r4, r5, r6, r7, r8, r9, r10, r11)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.modules.readingchats.model.ChatPartnerItem.<init>(com.lolaspeak.lolaspeak.networking.model.speak.ReadingChatPartner):void");
    }

    public ChatPartnerItem(int i) {
        this(i, "", "", "", CollectionsKt.emptyList(), 0, false, false, 128, null);
    }
}
