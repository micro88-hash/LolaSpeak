package com.lolaspeak.lolaspeak.modules.achievement.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.mixpanel.android.util.MPConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: AchievementItem.kt */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u001c\n\u0002\u0010\u0007\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0002\b\u0011\n\u0002\u0010\u0000\n\u0002\b\u0004\b\u0086\b\u0018\u0000 S2\u00020\u0001:\u0001SB\u007f\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\t\u001a\u00020\u0007\u0012\b\b\u0002\u0010\n\u001a\u00020\u000b\u0012\b\b\u0002\u0010\f\u001a\u00020\u000b\u0012\b\b\u0002\u0010\r\u001a\u00020\u000b\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u000b\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u000b\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u000b\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u0012¢\u0006\u0004\b\u0013\u0010\u0014B\u0011\b\u0016\u0012\u0006\u0010\u0015\u001a\u00020\u0016¢\u0006\u0004\b\u0013\u0010\u0017B\u0011\b\u0016\u0012\u0006\u0010\u0018\u001a\u00020\u0019¢\u0006\u0004\b\u0013\u0010\u001aJ\u0018\u0010=\u001a\u00020>2\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010?\u001a\u00020\u000bH\u0016J\b\u0010@\u001a\u00020\u000bH\u0016J\t\u0010A\u001a\u00020\u0003HÆ\u0003J\t\u0010B\u001a\u00020\u0005HÆ\u0003J\t\u0010C\u001a\u00020\u0007HÆ\u0003J\t\u0010D\u001a\u00020\u0007HÆ\u0003J\t\u0010E\u001a\u00020\u0007HÆ\u0003J\t\u0010F\u001a\u00020\u000bHÆ\u0003J\t\u0010G\u001a\u00020\u000bHÆ\u0003J\t\u0010H\u001a\u00020\u000bHÆ\u0003J\t\u0010I\u001a\u00020\u000bHÆ\u0003J\t\u0010J\u001a\u00020\u000bHÆ\u0003J\t\u0010K\u001a\u00020\u000bHÆ\u0003J\t\u0010L\u001a\u00020\u0012HÆ\u0003J\u0081\u0001\u0010M\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\u000b2\b\b\u0002\u0010\r\u001a\u00020\u000b2\b\b\u0002\u0010\u000e\u001a\u00020\u000b2\b\b\u0002\u0010\u000f\u001a\u00020\u000b2\b\b\u0002\u0010\u0010\u001a\u00020\u000b2\b\b\u0002\u0010\u0011\u001a\u00020\u0012HÆ\u0001J\u0013\u0010N\u001a\u00020\u00122\b\u0010O\u001a\u0004\u0018\u00010PHÖ\u0003J\t\u0010Q\u001a\u00020\u000bHÖ\u0001J\t\u0010R\u001a\u00020\u0007HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u001a\u0010\u0006\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"R\u001a\u0010\b\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b#\u0010 \"\u0004\b$\u0010\"R\u001a\u0010\t\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b%\u0010 \"\u0004\b&\u0010\"R\u001a\u0010\n\u001a\u00020\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b'\u0010(\"\u0004\b)\u0010*R\u001a\u0010\f\u001a\u00020\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b+\u0010(\"\u0004\b,\u0010*R\u001a\u0010\r\u001a\u00020\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b-\u0010(\"\u0004\b.\u0010*R\u0011\u0010\u000e\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b/\u0010(R\u0011\u0010\u000f\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b0\u0010(R\u0011\u0010\u0010\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b1\u0010(R\u001a\u0010\u0011\u001a\u00020\u0012X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u00102\"\u0004\b3\u00104R\u0011\u00105\u001a\u0002068F¢\u0006\u0006\u001a\u0004\b7\u00108R\u0011\u00109\u001a\u0002068F¢\u0006\u0006\u001a\u0004\b:\u00108R\u0011\u0010;\u001a\u0002068F¢\u0006\u0006\u001a\u0004\b<\u00108¨\u0006T"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/achievement/model/AchievementItem;", "Landroid/os/Parcelable;", "kind", "Lcom/lolaspeak/lolaspeak/modules/achievement/model/AchievementKind;", "state", "Lcom/lolaspeak/lolaspeak/modules/achievement/model/AchievementState;", "image", "", "bigImage", "shareImage", "currentAmount", "", "completedAmount", "inProgressAmount", "totalAmount", "level", "courseId", "isSeeMoreItem", "", "<init>", "(Lcom/lolaspeak/lolaspeak/modules/achievement/model/AchievementKind;Lcom/lolaspeak/lolaspeak/modules/achievement/model/AchievementState;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;IIIIIIZ)V", "model", "Lcom/lolaspeak/lolaspeak/networking/model/achievements/AchievementsProgressDataItem;", "(Lcom/lolaspeak/lolaspeak/networking/model/achievements/AchievementsProgressDataItem;)V", "parcel", "Landroid/os/Parcel;", "(Landroid/os/Parcel;)V", "getKind", "()Lcom/lolaspeak/lolaspeak/modules/achievement/model/AchievementKind;", "getState", "()Lcom/lolaspeak/lolaspeak/modules/achievement/model/AchievementState;", "getImage", "()Ljava/lang/String;", "setImage", "(Ljava/lang/String;)V", "getBigImage", "setBigImage", "getShareImage", "setShareImage", "getCurrentAmount", "()I", "setCurrentAmount", "(I)V", "getCompletedAmount", "setCompletedAmount", "getInProgressAmount", "setInProgressAmount", "getTotalAmount", "getLevel", "getCourseId", "()Z", "setSeeMoreItem", "(Z)V", "progress", "", "getProgress", "()F", "completedFraction", "getCompletedFraction", "inProgressFraction", "getInProgressFraction", "writeToParcel", "", "flags", "describeContents", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "copy", "equals", "other", "", "hashCode", "toString", "CREATOR", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class AchievementItem implements Parcelable {

    /* renamed from: CREATOR, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private String bigImage;
    private int completedAmount;
    private final int courseId;
    private int currentAmount;
    private String image;
    private int inProgressAmount;
    private boolean isSeeMoreItem;
    private final AchievementKind kind;
    private final int level;
    private String shareImage;
    private final AchievementState state;
    private final int totalAmount;

    public AchievementItem() {
        this(null, null, null, null, null, 0, 0, 0, 0, 0, 0, false, 4095, null);
    }

    public static /* synthetic */ AchievementItem copy$default(AchievementItem achievementItem, AchievementKind achievementKind, AchievementState achievementState, String str, String str2, String str3, int i, int i2, int i3, int i4, int i5, int i6, boolean z, int i7, Object obj) {
        if ((i7 & 1) != 0) {
            achievementKind = achievementItem.kind;
        }
        if ((i7 & 2) != 0) {
            achievementState = achievementItem.state;
        }
        if ((i7 & 4) != 0) {
            str = achievementItem.image;
        }
        if ((i7 & 8) != 0) {
            str2 = achievementItem.bigImage;
        }
        if ((i7 & 16) != 0) {
            str3 = achievementItem.shareImage;
        }
        if ((i7 & 32) != 0) {
            i = achievementItem.currentAmount;
        }
        if ((i7 & 64) != 0) {
            i2 = achievementItem.completedAmount;
        }
        if ((i7 & 128) != 0) {
            i3 = achievementItem.inProgressAmount;
        }
        if ((i7 & 256) != 0) {
            i4 = achievementItem.totalAmount;
        }
        if ((i7 & 512) != 0) {
            i5 = achievementItem.level;
        }
        if ((i7 & 1024) != 0) {
            i6 = achievementItem.courseId;
        }
        if ((i7 & 2048) != 0) {
            z = achievementItem.isSeeMoreItem;
        }
        int i8 = i6;
        boolean z2 = z;
        int i9 = i4;
        int i10 = i5;
        int i11 = i2;
        int i12 = i3;
        String str4 = str3;
        int i13 = i;
        return achievementItem.copy(achievementKind, achievementState, str, str2, str4, i13, i11, i12, i9, i10, i8, z2);
    }

    /* renamed from: component1, reason: from getter */
    public final AchievementKind getKind() {
        return this.kind;
    }

    /* renamed from: component10, reason: from getter */
    public final int getLevel() {
        return this.level;
    }

    /* renamed from: component11, reason: from getter */
    public final int getCourseId() {
        return this.courseId;
    }

    /* renamed from: component12, reason: from getter */
    public final boolean getIsSeeMoreItem() {
        return this.isSeeMoreItem;
    }

    /* renamed from: component2, reason: from getter */
    public final AchievementState getState() {
        return this.state;
    }

    /* renamed from: component3, reason: from getter */
    public final String getImage() {
        return this.image;
    }

    /* renamed from: component4, reason: from getter */
    public final String getBigImage() {
        return this.bigImage;
    }

    /* renamed from: component5, reason: from getter */
    public final String getShareImage() {
        return this.shareImage;
    }

    /* renamed from: component6, reason: from getter */
    public final int getCurrentAmount() {
        return this.currentAmount;
    }

    /* renamed from: component7, reason: from getter */
    public final int getCompletedAmount() {
        return this.completedAmount;
    }

    /* renamed from: component8, reason: from getter */
    public final int getInProgressAmount() {
        return this.inProgressAmount;
    }

    /* renamed from: component9, reason: from getter */
    public final int getTotalAmount() {
        return this.totalAmount;
    }

    public final AchievementItem copy(AchievementKind kind, AchievementState state, String image, String bigImage, String shareImage, int currentAmount, int completedAmount, int inProgressAmount, int totalAmount, int level, int courseId, boolean isSeeMoreItem) {
        Intrinsics.checkNotNullParameter(kind, "kind");
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(image, "image");
        Intrinsics.checkNotNullParameter(bigImage, "bigImage");
        Intrinsics.checkNotNullParameter(shareImage, "shareImage");
        return new AchievementItem(kind, state, image, bigImage, shareImage, currentAmount, completedAmount, inProgressAmount, totalAmount, level, courseId, isSeeMoreItem);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AchievementItem)) {
            return false;
        }
        AchievementItem achievementItem = (AchievementItem) other;
        return this.kind == achievementItem.kind && this.state == achievementItem.state && Intrinsics.areEqual(this.image, achievementItem.image) && Intrinsics.areEqual(this.bigImage, achievementItem.bigImage) && Intrinsics.areEqual(this.shareImage, achievementItem.shareImage) && this.currentAmount == achievementItem.currentAmount && this.completedAmount == achievementItem.completedAmount && this.inProgressAmount == achievementItem.inProgressAmount && this.totalAmount == achievementItem.totalAmount && this.level == achievementItem.level && this.courseId == achievementItem.courseId && this.isSeeMoreItem == achievementItem.isSeeMoreItem;
    }

    public int hashCode() {
        return (((((((((((((((((((((this.kind.hashCode() * 31) + this.state.hashCode()) * 31) + this.image.hashCode()) * 31) + this.bigImage.hashCode()) * 31) + this.shareImage.hashCode()) * 31) + Integer.hashCode(this.currentAmount)) * 31) + Integer.hashCode(this.completedAmount)) * 31) + Integer.hashCode(this.inProgressAmount)) * 31) + Integer.hashCode(this.totalAmount)) * 31) + Integer.hashCode(this.level)) * 31) + Integer.hashCode(this.courseId)) * 31) + Boolean.hashCode(this.isSeeMoreItem);
    }

    public String toString() {
        return "AchievementItem(kind=" + this.kind + ", state=" + this.state + ", image=" + this.image + ", bigImage=" + this.bigImage + ", shareImage=" + this.shareImage + ", currentAmount=" + this.currentAmount + ", completedAmount=" + this.completedAmount + ", inProgressAmount=" + this.inProgressAmount + ", totalAmount=" + this.totalAmount + ", level=" + this.level + ", courseId=" + this.courseId + ", isSeeMoreItem=" + this.isSeeMoreItem + ")";
    }

    public AchievementItem(AchievementKind kind, AchievementState state, String image, String bigImage, String shareImage, int i, int i2, int i3, int i4, int i5, int i6, boolean z) {
        Intrinsics.checkNotNullParameter(kind, "kind");
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(image, "image");
        Intrinsics.checkNotNullParameter(bigImage, "bigImage");
        Intrinsics.checkNotNullParameter(shareImage, "shareImage");
        this.kind = kind;
        this.state = state;
        this.image = image;
        this.bigImage = bigImage;
        this.shareImage = shareImage;
        this.currentAmount = i;
        this.completedAmount = i2;
        this.inProgressAmount = i3;
        this.totalAmount = i4;
        this.level = i5;
        this.courseId = i6;
        this.isSeeMoreItem = z;
    }

    /*  JADX ERROR: NullPointerException in pass: InitCodeVariables
        java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.SSAVar.getPhiList()" because "resultVar" is null
        	at jadx.core.dex.visitors.InitCodeVariables.collectConnectedVars(InitCodeVariables.java:119)
        	at jadx.core.dex.visitors.InitCodeVariables.setCodeVar(InitCodeVariables.java:82)
        	at jadx.core.dex.visitors.InitCodeVariables.initCodeVar(InitCodeVariables.java:74)
        	at jadx.core.dex.visitors.InitCodeVariables.initCodeVars(InitCodeVariables.java:48)
        	at jadx.core.dex.visitors.InitCodeVariables.visit(InitCodeVariables.java:29)
        */
    public /* synthetic */ AchievementItem(com.lolaspeak.lolaspeak.modules.achievement.model.AchievementKind r2, com.lolaspeak.lolaspeak.modules.achievement.model.AchievementState r3, java.lang.String r4, java.lang.String r5, java.lang.String r6, int r7, int r8, int r9, int r10, int r11, int r12, boolean r13, int r14, kotlin.jvm.internal.DefaultConstructorMarker r15) {
        /*
            r1 = this;
            r15 = r14 & 1
            if (r15 == 0) goto L6
            com.lolaspeak.lolaspeak.modules.achievement.model.AchievementKind r2 = com.lolaspeak.lolaspeak.modules.achievement.model.AchievementKind.LOSCAR_AWARDS
        L6:
            r15 = r14 & 2
            if (r15 == 0) goto Lc
            com.lolaspeak.lolaspeak.modules.achievement.model.AchievementState r3 = com.lolaspeak.lolaspeak.modules.achievement.model.AchievementState.LOCKED
        Lc:
            r15 = r14 & 4
            java.lang.String r0 = ""
            if (r15 == 0) goto L13
            r4 = r0
        L13:
            r15 = r14 & 8
            if (r15 == 0) goto L18
            r5 = r0
        L18:
            r15 = r14 & 16
            if (r15 == 0) goto L1d
            r6 = r0
        L1d:
            r15 = r14 & 32
            r0 = 0
            if (r15 == 0) goto L23
            r7 = r0
        L23:
            r15 = r14 & 64
            if (r15 == 0) goto L28
            r8 = r0
        L28:
            r15 = r14 & 128(0x80, float:1.8E-43)
            if (r15 == 0) goto L2d
            r9 = r0
        L2d:
            r15 = r14 & 256(0x100, float:3.59E-43)
            if (r15 == 0) goto L32
            r10 = r0
        L32:
            r15 = r14 & 512(0x200, float:7.17E-43)
            if (r15 == 0) goto L37
            r11 = r0
        L37:
            r15 = r14 & 1024(0x400, float:1.435E-42)
            if (r15 == 0) goto L3c
            r12 = -1
        L3c:
            r14 = r14 & 2048(0x800, float:2.87E-42)
            if (r14 == 0) goto L4e
            r15 = r0
            r13 = r11
            r14 = r12
            r11 = r9
            r12 = r10
            r9 = r7
            r10 = r8
            r7 = r5
            r8 = r6
            r5 = r3
            r6 = r4
            r3 = r1
            r4 = r2
            goto L5b
        L4e:
            r15 = r13
            r14 = r12
            r12 = r10
            r13 = r11
            r10 = r8
            r11 = r9
            r8 = r6
            r9 = r7
            r6 = r4
            r7 = r5
            r4 = r2
            r5 = r3
            r3 = r1
        L5b:
            r3.<init>(r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.modules.achievement.model.AchievementItem.<init>(com.lolaspeak.lolaspeak.modules.achievement.model.AchievementKind, com.lolaspeak.lolaspeak.modules.achievement.model.AchievementState, java.lang.String, java.lang.String, java.lang.String, int, int, int, int, int, int, boolean, int, kotlin.jvm.internal.DefaultConstructorMarker):void");
    }

    public final AchievementKind getKind() {
        return this.kind;
    }

    public final AchievementState getState() {
        return this.state;
    }

    public final String getImage() {
        return this.image;
    }

    public final void setImage(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.image = str;
    }

    public final String getBigImage() {
        return this.bigImage;
    }

    public final void setBigImage(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.bigImage = str;
    }

    public final String getShareImage() {
        return this.shareImage;
    }

    public final void setShareImage(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.shareImage = str;
    }

    public final int getCurrentAmount() {
        return this.currentAmount;
    }

    public final void setCurrentAmount(int i) {
        this.currentAmount = i;
    }

    public final int getCompletedAmount() {
        return this.completedAmount;
    }

    public final void setCompletedAmount(int i) {
        this.completedAmount = i;
    }

    public final int getInProgressAmount() {
        return this.inProgressAmount;
    }

    public final void setInProgressAmount(int i) {
        this.inProgressAmount = i;
    }

    public final int getTotalAmount() {
        return this.totalAmount;
    }

    public final int getLevel() {
        return this.level;
    }

    public final int getCourseId() {
        return this.courseId;
    }

    public final boolean isSeeMoreItem() {
        return this.isSeeMoreItem;
    }

    public final void setSeeMoreItem(boolean z) {
        this.isSeeMoreItem = z;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public AchievementItem(com.lolaspeak.lolaspeak.networking.model.achievements.AchievementsProgressDataItem r19) {
        /*
            r18 = this;
            java.lang.String r0 = "model"
            r1 = r19
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r0)
            com.lolaspeak.lolaspeak.modules.achievement.model.AchievementKind$Companion r0 = com.lolaspeak.lolaspeak.modules.achievement.model.AchievementKind.INSTANCE
            java.lang.String r2 = r1.getType()
            com.lolaspeak.lolaspeak.modules.achievement.model.AchievementKind r4 = r0.fromDbName(r2)
            int r9 = r1.getProgress()
            int r12 = r1.getAmount()
            int r13 = r1.getLevel()
            java.lang.String r0 = r1.getImage()
            java.lang.String r2 = ""
            if (r0 != 0) goto L27
            r6 = r2
            goto L28
        L27:
            r6 = r0
        L28:
            java.lang.String r0 = r1.getImage()
            if (r0 != 0) goto L30
            r7 = r2
            goto L31
        L30:
            r7 = r0
        L31:
            java.lang.String r0 = r1.getShareImage()
            if (r0 != 0) goto L39
            r8 = r2
            goto L3a
        L39:
            r8 = r0
        L3a:
            r16 = 3266(0xcc2, float:4.577E-42)
            r17 = 0
            r5 = 0
            r10 = 0
            r11 = 0
            r14 = 0
            r15 = 0
            r3 = r18
            r3.<init>(r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.modules.achievement.model.AchievementItem.<init>(com.lolaspeak.lolaspeak.networking.model.achievements.AchievementsProgressDataItem):void");
    }

    public final float getProgress() {
        return this.currentAmount / this.totalAmount;
    }

    public final float getCompletedFraction() {
        return Math.min(this.completedAmount / this.totalAmount, 1.0f);
    }

    public final float getInProgressFraction() {
        return Math.min(this.inProgressAmount / this.totalAmount, 1.0f);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public AchievementItem(android.os.Parcel r17) {
        /*
            r16 = this;
            java.lang.String r0 = "parcel"
            r1 = r17
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r0)
            java.lang.String r0 = r1.readString()
            java.lang.String r2 = ""
            if (r0 != 0) goto L10
            r0 = r2
        L10:
            com.lolaspeak.lolaspeak.modules.achievement.model.AchievementKind r4 = com.lolaspeak.lolaspeak.modules.achievement.model.AchievementKind.valueOf(r0)
            java.lang.String r0 = r1.readString()
            if (r0 != 0) goto L1b
            r0 = r2
        L1b:
            com.lolaspeak.lolaspeak.modules.achievement.model.AchievementState r5 = com.lolaspeak.lolaspeak.modules.achievement.model.AchievementState.valueOf(r0)
            java.lang.String r0 = r1.readString()
            if (r0 != 0) goto L27
            r6 = r2
            goto L28
        L27:
            r6 = r0
        L28:
            java.lang.String r0 = r1.readString()
            if (r0 != 0) goto L30
            r7 = r2
            goto L31
        L30:
            r7 = r0
        L31:
            java.lang.String r0 = r1.readString()
            if (r0 != 0) goto L39
            r8 = r2
            goto L3a
        L39:
            r8 = r0
        L3a:
            int r9 = r1.readInt()
            int r10 = r1.readInt()
            int r11 = r1.readInt()
            int r12 = r1.readInt()
            int r13 = r1.readInt()
            int r14 = r1.readInt()
            byte r0 = r1.readByte()
            if (r0 == 0) goto L5a
            r0 = 1
            goto L5b
        L5a:
            r0 = 0
        L5b:
            r3 = r16
            r15 = r0
            r3.<init>(r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.modules.achievement.model.AchievementItem.<init>(android.os.Parcel):void");
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int flags) {
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        parcel.writeString(this.kind.toString());
        parcel.writeString(this.state.toString());
        parcel.writeString(this.image);
        parcel.writeString(this.bigImage);
        parcel.writeString(this.shareImage);
        parcel.writeInt(this.currentAmount);
        parcel.writeInt(this.completedAmount);
        parcel.writeInt(this.inProgressAmount);
        parcel.writeInt(this.totalAmount);
        parcel.writeInt(this.level);
        parcel.writeInt(this.courseId);
        parcel.writeByte(this.isSeeMoreItem ? (byte) 1 : (byte) 0);
    }

    /* compiled from: AchievementItem.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0007H\u0016J\u001d\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0016¢\u0006\u0002\u0010\f¨\u0006\r"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/achievement/model/AchievementItem$CREATOR;", "Landroid/os/Parcelable$Creator;", "Lcom/lolaspeak/lolaspeak/modules/achievement/model/AchievementItem;", "<init>", "()V", "createFromParcel", "parcel", "Landroid/os/Parcel;", "newArray", "", "size", "", "(I)[Lcom/lolaspeak/lolaspeak/modules/achievement/model/AchievementItem;", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.lolaspeak.lolaspeak.modules.achievement.model.AchievementItem$CREATOR, reason: from kotlin metadata */
    public static final class Companion implements Parcelable.Creator<AchievementItem> {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public AchievementItem createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new AchievementItem(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public AchievementItem[] newArray(int size) {
            return new AchievementItem[size];
        }
    }
}
