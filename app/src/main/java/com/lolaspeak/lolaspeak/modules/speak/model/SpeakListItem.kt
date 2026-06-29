package com.lolaspeak.lolaspeak.modules.speak.model;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.lolaspeak.lolaspeak.networking.model.journey.JourneyWordsProgressRequest;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: SpeakListItem.kt */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b%\b\u0086\b\u0018\u00002\u00020\u0001Bo\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0005\u0012\u0006\u0010\t\u001a\u00020\u0005\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\r\u001a\u00020\u0003\u0012\u0006\u0010\u000e\u001a\u00020\u0003\u0012\u0006\u0010\u000f\u001a\u00020\u000b\u0012\u0006\u0010\u0010\u001a\u00020\u0011\u0012\u0006\u0010\u0012\u001a\u00020\u0003¢\u0006\u0004\b\u0013\u0010\u0014B!\b\u0016\u0012\u0006\u0010\u0015\u001a\u00020\u0016\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\u0012\u001a\u00020\u0003¢\u0006\u0004\b\u0013\u0010\u0017B\u0011\b\u0016\u0012\u0006\u0010\u0015\u001a\u00020\u0018¢\u0006\u0004\b\u0013\u0010\u0019B\u0011\b\u0016\u0012\u0006\u0010\u0015\u001a\u00020\u001a¢\u0006\u0004\b\u0013\u0010\u001bB\u0011\b\u0016\u0012\u0006\u0010\u0015\u001a\u00020\u001c¢\u0006\u0004\b\u0013\u0010\u001dJ\t\u0010/\u001a\u00020\u0003HÆ\u0003J\t\u00100\u001a\u00020\u0005HÆ\u0003J\t\u00101\u001a\u00020\u0005HÆ\u0003J\t\u00102\u001a\u00020\u0005HÆ\u0003J\t\u00103\u001a\u00020\u0005HÆ\u0003J\t\u00104\u001a\u00020\u0005HÆ\u0003J\t\u00105\u001a\u00020\u000bHÆ\u0003J\t\u00106\u001a\u00020\u000bHÆ\u0003J\t\u00107\u001a\u00020\u0003HÆ\u0003J\t\u00108\u001a\u00020\u0003HÆ\u0003J\t\u00109\u001a\u00020\u000bHÆ\u0003J\t\u0010:\u001a\u00020\u0011HÆ\u0003J\t\u0010;\u001a\u00020\u0003HÆ\u0003J\u008b\u0001\u0010<\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00052\b\b\u0002\u0010\t\u001a\u00020\u00052\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\u000b2\b\b\u0002\u0010\r\u001a\u00020\u00032\b\b\u0002\u0010\u000e\u001a\u00020\u00032\b\b\u0002\u0010\u000f\u001a\u00020\u000b2\b\b\u0002\u0010\u0010\u001a\u00020\u00112\b\b\u0002\u0010\u0012\u001a\u00020\u0003HÆ\u0001J\u0013\u0010=\u001a\u00020\u000b2\b\u0010>\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010?\u001a\u00020\u0003HÖ\u0001J\t\u0010@\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b \u0010!R\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010!R\u0011\u0010\u0007\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b#\u0010!R\u0011\u0010\b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b$\u0010!R\u0011\u0010\t\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b%\u0010!R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b&\u0010'R\u0011\u0010\f\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b(\u0010'R\u0011\u0010\r\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b)\u0010\u001fR\u0011\u0010\u000e\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b*\u0010\u001fR\u0011\u0010\u000f\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b+\u0010'R\u0011\u0010\u0010\u001a\u00020\u0011¢\u0006\b\n\u0000\u001a\u0004\b,\u0010-R\u0011\u0010\u0012\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b.\u0010\u001f¨\u0006A"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/speak/model/SpeakListItem;", "", "id", "", "title", "", "subtitle", "coverImage", "titleImage", "level", "available", "", "completed", "completedCount", "totalCount", "hasLoscar", "type", "Lcom/lolaspeak/lolaspeak/modules/speak/model/SpeakPracticeType;", "position", "<init>", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZZIIZLcom/lolaspeak/lolaspeak/modules/speak/model/SpeakPracticeType;I)V", "model", "Lcom/lolaspeak/lolaspeak/networking/model/speak/FreeSpeakingTopicItem;", "(Lcom/lolaspeak/lolaspeak/networking/model/speak/FreeSpeakingTopicItem;ZI)V", "Lcom/lolaspeak/lolaspeak/networking/model/speak/SpeakReadingChat;", "(Lcom/lolaspeak/lolaspeak/networking/model/speak/SpeakReadingChat;)V", "Lcom/lolaspeak/lolaspeak/networking/model/speak/Course;", "(Lcom/lolaspeak/lolaspeak/networking/model/speak/Course;)V", "Lcom/lolaspeak/lolaspeak/networking/model/speak/PhrasePack;", "(Lcom/lolaspeak/lolaspeak/networking/model/speak/PhrasePack;)V", "getId", "()I", "getTitle", "()Ljava/lang/String;", "getSubtitle", "getCoverImage", "getTitleImage", "getLevel", "getAvailable", "()Z", "getCompleted", "getCompletedCount", "getTotalCount", "getHasLoscar", "getType", "()Lcom/lolaspeak/lolaspeak/modules/speak/model/SpeakPracticeType;", "getPosition", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "copy", "equals", "other", "hashCode", "toString", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class SpeakListItem {
    private final boolean available;
    private final boolean completed;
    private final int completedCount;
    private final String coverImage;
    private final boolean hasLoscar;
    private final int id;
    private final String level;
    private final int position;
    private final String subtitle;
    private final String title;
    private final String titleImage;
    private final int totalCount;
    private final SpeakPracticeType type;

    public static /* synthetic */ SpeakListItem copy$default(SpeakListItem speakListItem, int i, String str, String str2, String str3, String str4, String str5, boolean z, boolean z2, int i2, int i3, boolean z3, SpeakPracticeType speakPracticeType, int i4, int i5, Object obj) {
        if ((i5 & 1) != 0) {
            i = speakListItem.id;
        }
        return speakListItem.copy(i, (i5 & 2) != 0 ? speakListItem.title : str, (i5 & 4) != 0 ? speakListItem.subtitle : str2, (i5 & 8) != 0 ? speakListItem.coverImage : str3, (i5 & 16) != 0 ? speakListItem.titleImage : str4, (i5 & 32) != 0 ? speakListItem.level : str5, (i5 & 64) != 0 ? speakListItem.available : z, (i5 & 128) != 0 ? speakListItem.completed : z2, (i5 & 256) != 0 ? speakListItem.completedCount : i2, (i5 & 512) != 0 ? speakListItem.totalCount : i3, (i5 & 1024) != 0 ? speakListItem.hasLoscar : z3, (i5 & 2048) != 0 ? speakListItem.type : speakPracticeType, (i5 & 4096) != 0 ? speakListItem.position : i4);
    }

    /* renamed from: component1, reason: from getter */
    public final int getId() {
        return this.id;
    }

    /* renamed from: component10, reason: from getter */
    public final int getTotalCount() {
        return this.totalCount;
    }

    /* renamed from: component11, reason: from getter */
    public final boolean getHasLoscar() {
        return this.hasLoscar;
    }

    /* renamed from: component12, reason: from getter */
    public final SpeakPracticeType getType() {
        return this.type;
    }

    /* renamed from: component13, reason: from getter */
    public final int getPosition() {
        return this.position;
    }

    /* renamed from: component2, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* renamed from: component3, reason: from getter */
    public final String getSubtitle() {
        return this.subtitle;
    }

    /* renamed from: component4, reason: from getter */
    public final String getCoverImage() {
        return this.coverImage;
    }

    /* renamed from: component5, reason: from getter */
    public final String getTitleImage() {
        return this.titleImage;
    }

    /* renamed from: component6, reason: from getter */
    public final String getLevel() {
        return this.level;
    }

    /* renamed from: component7, reason: from getter */
    public final boolean getAvailable() {
        return this.available;
    }

    /* renamed from: component8, reason: from getter */
    public final boolean getCompleted() {
        return this.completed;
    }

    /* renamed from: component9, reason: from getter */
    public final int getCompletedCount() {
        return this.completedCount;
    }

    public final SpeakListItem copy(int id, String title, String subtitle, String coverImage, String titleImage, String level, boolean available, boolean completed, int completedCount, int totalCount, boolean hasLoscar, SpeakPracticeType type, int position) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(subtitle, "subtitle");
        Intrinsics.checkNotNullParameter(coverImage, "coverImage");
        Intrinsics.checkNotNullParameter(titleImage, "titleImage");
        Intrinsics.checkNotNullParameter(level, "level");
        Intrinsics.checkNotNullParameter(type, "type");
        return new SpeakListItem(id, title, subtitle, coverImage, titleImage, level, available, completed, completedCount, totalCount, hasLoscar, type, position);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SpeakListItem)) {
            return false;
        }
        SpeakListItem speakListItem = (SpeakListItem) other;
        return this.id == speakListItem.id && Intrinsics.areEqual(this.title, speakListItem.title) && Intrinsics.areEqual(this.subtitle, speakListItem.subtitle) && Intrinsics.areEqual(this.coverImage, speakListItem.coverImage) && Intrinsics.areEqual(this.titleImage, speakListItem.titleImage) && Intrinsics.areEqual(this.level, speakListItem.level) && this.available == speakListItem.available && this.completed == speakListItem.completed && this.completedCount == speakListItem.completedCount && this.totalCount == speakListItem.totalCount && this.hasLoscar == speakListItem.hasLoscar && this.type == speakListItem.type && this.position == speakListItem.position;
    }

    public int hashCode() {
        return (((((((((((((((((((((((Integer.hashCode(this.id) * 31) + this.title.hashCode()) * 31) + this.subtitle.hashCode()) * 31) + this.coverImage.hashCode()) * 31) + this.titleImage.hashCode()) * 31) + this.level.hashCode()) * 31) + Boolean.hashCode(this.available)) * 31) + Boolean.hashCode(this.completed)) * 31) + Integer.hashCode(this.completedCount)) * 31) + Integer.hashCode(this.totalCount)) * 31) + Boolean.hashCode(this.hasLoscar)) * 31) + this.type.hashCode()) * 31) + Integer.hashCode(this.position);
    }

    public String toString() {
        return "SpeakListItem(id=" + this.id + ", title=" + this.title + ", subtitle=" + this.subtitle + ", coverImage=" + this.coverImage + ", titleImage=" + this.titleImage + ", level=" + this.level + ", available=" + this.available + ", completed=" + this.completed + ", completedCount=" + this.completedCount + ", totalCount=" + this.totalCount + ", hasLoscar=" + this.hasLoscar + ", type=" + this.type + ", position=" + this.position + ")";
    }

    public SpeakListItem(int i, String title, String subtitle, String coverImage, String titleImage, String level, boolean z, boolean z2, int i2, int i3, boolean z3, SpeakPracticeType type, int i4) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(subtitle, "subtitle");
        Intrinsics.checkNotNullParameter(coverImage, "coverImage");
        Intrinsics.checkNotNullParameter(titleImage, "titleImage");
        Intrinsics.checkNotNullParameter(level, "level");
        Intrinsics.checkNotNullParameter(type, "type");
        this.id = i;
        this.title = title;
        this.subtitle = subtitle;
        this.coverImage = coverImage;
        this.titleImage = titleImage;
        this.level = level;
        this.available = z;
        this.completed = z2;
        this.completedCount = i2;
        this.totalCount = i3;
        this.hasLoscar = z3;
        this.type = type;
        this.position = i4;
    }

    public final int getId() {
        return this.id;
    }

    public final String getTitle() {
        return this.title;
    }

    public final String getSubtitle() {
        return this.subtitle;
    }

    public final String getCoverImage() {
        return this.coverImage;
    }

    public final String getTitleImage() {
        return this.titleImage;
    }

    public final String getLevel() {
        return this.level;
    }

    public final boolean getAvailable() {
        return this.available;
    }

    public final boolean getCompleted() {
        return this.completed;
    }

    public final int getCompletedCount() {
        return this.completedCount;
    }

    public final int getTotalCount() {
        return this.totalCount;
    }

    public final boolean getHasLoscar() {
        return this.hasLoscar;
    }

    public final SpeakPracticeType getType() {
        return this.type;
    }

    public final int getPosition() {
        return this.position;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public SpeakListItem(com.lolaspeak.lolaspeak.networking.model.speak.FreeSpeakingTopicItem r16, boolean r17, int r18) {
        /*
            r15 = this;
            java.lang.String r0 = "model"
            r1 = r16
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r0)
            int r2 = r1.getId()
            java.lang.String r0 = r1.getDescription()
            java.lang.String r3 = ""
            if (r0 != 0) goto L14
            r0 = r3
        L14:
            java.lang.String r4 = r1.getImage()
            if (r4 != 0) goto L1c
            r5 = r3
            goto L1d
        L1c:
            r5 = r4
        L1d:
            com.lolaspeak.lolaspeak.networking.model.speak.FreeSpeakingItemProgress r1 = r1.getProgress()
            if (r1 == 0) goto L28
            boolean r1 = r1.getCompleted()
            goto L29
        L28:
            r1 = 0
        L29:
            r9 = r1
            r12 = 0
            com.lolaspeak.lolaspeak.modules.speak.model.SpeakPracticeType r13 = com.lolaspeak.lolaspeak.modules.speak.model.SpeakPracticeType.FREE_SPEAKING
            java.lang.String r4 = ""
            java.lang.String r6 = ""
            java.lang.String r7 = ""
            r10 = 0
            r11 = 0
            r1 = r15
            r8 = r17
            r14 = r18
            r3 = r0
            r1.<init>(r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.modules.speak.model.SpeakListItem.<init>(com.lolaspeak.lolaspeak.networking.model.speak.FreeSpeakingTopicItem, boolean, int):void");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public SpeakListItem(com.lolaspeak.lolaspeak.networking.model.speak.SpeakReadingChat r16) {
        /*
            r15 = this;
            java.lang.String r0 = "model"
            r1 = r16
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r0)
            int r2 = r1.getId()
            com.lolaspeak.lolaspeak.networking.model.speak.SpeakReadingChatPartner r0 = r1.getPartner()
            java.lang.String r3 = r0.getName()
            java.lang.String r4 = r1.getTitle()
            com.lolaspeak.lolaspeak.networking.model.speak.SpeakReadingChatPartner r0 = r1.getPartner()
            java.lang.String r0 = r0.getCover()
            if (r0 != 0) goto L23
            java.lang.String r0 = ""
        L23:
            r5 = r0
            java.lang.String r7 = r1.getLevel()
            boolean r8 = r1.getAvailable()
            boolean r9 = r1.getCompleted()
            com.lolaspeak.lolaspeak.modules.speak.model.SpeakPracticeType r13 = com.lolaspeak.lolaspeak.modules.speak.model.SpeakPracticeType.READING_CHATS
            r14 = 0
            java.lang.String r6 = ""
            r10 = 0
            r11 = 0
            r12 = 0
            r1 = r15
            r1.<init>(r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.modules.speak.model.SpeakListItem.<init>(com.lolaspeak.lolaspeak.networking.model.speak.SpeakReadingChat):void");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public SpeakListItem(com.lolaspeak.lolaspeak.networking.model.speak.Course r16) {
        /*
            r15 = this;
            java.lang.String r0 = "model"
            r1 = r16
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r0)
            int r2 = r1.getId()
            java.lang.String r0 = r1.getCoverImage()
            java.lang.String r3 = ""
            if (r0 != 0) goto L15
            r5 = r3
            goto L16
        L15:
            r5 = r0
        L16:
            java.lang.String r0 = r1.getTitleImage()
            if (r0 != 0) goto L1e
            r6 = r3
            goto L1f
        L1e:
            r6 = r0
        L1f:
            boolean r8 = r1.getAvailable()
            boolean r9 = r1.getCompleted()
            int r10 = r1.getCompletedEpisodesCount()
            int r11 = r1.getEpisodesCount()
            boolean r12 = r1.getHasLoscar()
            com.lolaspeak.lolaspeak.modules.speak.model.SpeakPracticeType r13 = com.lolaspeak.lolaspeak.modules.speak.model.SpeakPracticeType.EXPERIENCES
            r14 = 0
            java.lang.String r3 = ""
            java.lang.String r4 = ""
            java.lang.String r7 = ""
            r1 = r15
            r1.<init>(r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.modules.speak.model.SpeakListItem.<init>(com.lolaspeak.lolaspeak.networking.model.speak.Course):void");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public SpeakListItem(com.lolaspeak.lolaspeak.networking.model.speak.PhrasePack r16) {
        /*
            r15 = this;
            java.lang.String r0 = "model"
            r1 = r16
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r0)
            int r2 = r1.getId()
            java.lang.String r3 = r1.getTitle()
            java.lang.String r0 = r1.getCover()
            if (r0 != 0) goto L17
            java.lang.String r0 = ""
        L17:
            r5 = r0
            java.lang.String r7 = r1.getLevel()
            boolean r8 = r1.getAvailable()
            boolean r9 = r1.getCompleted()
            com.lolaspeak.lolaspeak.modules.speak.model.SpeakPracticeType r13 = com.lolaspeak.lolaspeak.modules.speak.model.SpeakPracticeType.PRONUNCIATION
            r14 = 0
            java.lang.String r4 = ""
            java.lang.String r6 = ""
            r10 = 0
            r11 = 0
            r12 = 0
            r1 = r15
            r1.<init>(r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.modules.speak.model.SpeakListItem.<init>(com.lolaspeak.lolaspeak.networking.model.speak.PhrasePack):void");
    }
}
