package com.lolaspeak.lolaspeak.networking.model.achievements;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: AchievementsProgressDataItem.kt */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0018\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001BC\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\u0006\u0010\n\u001a\u00020\u0006¢\u0006\u0004\b\u000b\u0010\fJ\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0006HÆ\u0003JS\u0010\u001d\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\u00032\b\b\u0002\u0010\n\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\u001e\u001a\u00020\u001f2\b\u0010 \u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010!\u001a\u00020\u0003HÖ\u0001J\t\u0010\"\u001a\u00020\u0006HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0018\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0011R\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u000eR\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u000eR\u0011\u0010\n\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0011¨\u0006#"}, d2 = {"Lcom/lolaspeak/lolaspeak/networking/model/achievements/AchievementsProgressDataItem;", "", "id", "", "amount", "image", "", "shareImage", "level", "progress", "type", "<init>", "(IILjava/lang/String;Ljava/lang/String;IILjava/lang/String;)V", "getId", "()I", "getAmount", "getImage", "()Ljava/lang/String;", "getShareImage", "getLevel", "getProgress", "getType", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "", "other", "hashCode", "toString", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class AchievementsProgressDataItem {
    private final int amount;
    private final int id;
    private final String image;
    private final int level;
    private final int progress;

    @SerializedName("share_image")
    private final String shareImage;
    private final String type;

    public static /* synthetic */ AchievementsProgressDataItem copy$default(AchievementsProgressDataItem achievementsProgressDataItem, int i, int i2, String str, String str2, int i3, int i4, String str3, int i5, Object obj) {
        if ((i5 & 1) != 0) {
            i = achievementsProgressDataItem.id;
        }
        if ((i5 & 2) != 0) {
            i2 = achievementsProgressDataItem.amount;
        }
        if ((i5 & 4) != 0) {
            str = achievementsProgressDataItem.image;
        }
        if ((i5 & 8) != 0) {
            str2 = achievementsProgressDataItem.shareImage;
        }
        if ((i5 & 16) != 0) {
            i3 = achievementsProgressDataItem.level;
        }
        if ((i5 & 32) != 0) {
            i4 = achievementsProgressDataItem.progress;
        }
        if ((i5 & 64) != 0) {
            str3 = achievementsProgressDataItem.type;
        }
        int i6 = i4;
        String str4 = str3;
        int i7 = i3;
        String str5 = str;
        return achievementsProgressDataItem.copy(i, i2, str5, str2, i7, i6, str4);
    }

    /* renamed from: component1, reason: from getter */
    public final int getId() {
        return this.id;
    }

    /* renamed from: component2, reason: from getter */
    public final int getAmount() {
        return this.amount;
    }

    /* renamed from: component3, reason: from getter */
    public final String getImage() {
        return this.image;
    }

    /* renamed from: component4, reason: from getter */
    public final String getShareImage() {
        return this.shareImage;
    }

    /* renamed from: component5, reason: from getter */
    public final int getLevel() {
        return this.level;
    }

    /* renamed from: component6, reason: from getter */
    public final int getProgress() {
        return this.progress;
    }

    /* renamed from: component7, reason: from getter */
    public final String getType() {
        return this.type;
    }

    public final AchievementsProgressDataItem copy(int id, int amount, String image, String shareImage, int level, int progress, String type) {
        Intrinsics.checkNotNullParameter(type, "type");
        return new AchievementsProgressDataItem(id, amount, image, shareImage, level, progress, type);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AchievementsProgressDataItem)) {
            return false;
        }
        AchievementsProgressDataItem achievementsProgressDataItem = (AchievementsProgressDataItem) other;
        return this.id == achievementsProgressDataItem.id && this.amount == achievementsProgressDataItem.amount && Intrinsics.areEqual(this.image, achievementsProgressDataItem.image) && Intrinsics.areEqual(this.shareImage, achievementsProgressDataItem.shareImage) && this.level == achievementsProgressDataItem.level && this.progress == achievementsProgressDataItem.progress && Intrinsics.areEqual(this.type, achievementsProgressDataItem.type);
    }

    public int hashCode() {
        int hashCode = ((Integer.hashCode(this.id) * 31) + Integer.hashCode(this.amount)) * 31;
        String str = this.image;
        int hashCode2 = (hashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.shareImage;
        return ((((((hashCode2 + (str2 != null ? str2.hashCode() : 0)) * 31) + Integer.hashCode(this.level)) * 31) + Integer.hashCode(this.progress)) * 31) + this.type.hashCode();
    }

    public String toString() {
        return "AchievementsProgressDataItem(id=" + this.id + ", amount=" + this.amount + ", image=" + this.image + ", shareImage=" + this.shareImage + ", level=" + this.level + ", progress=" + this.progress + ", type=" + this.type + ")";
    }

    public AchievementsProgressDataItem(int i, int i2, String str, String str2, int i3, int i4, String type) {
        Intrinsics.checkNotNullParameter(type, "type");
        this.id = i;
        this.amount = i2;
        this.image = str;
        this.shareImage = str2;
        this.level = i3;
        this.progress = i4;
        this.type = type;
    }

    public final int getId() {
        return this.id;
    }

    public final int getAmount() {
        return this.amount;
    }

    public final String getImage() {
        return this.image;
    }

    public final String getShareImage() {
        return this.shareImage;
    }

    public final int getLevel() {
        return this.level;
    }

    public final int getProgress() {
        return this.progress;
    }

    public final String getType() {
        return this.type;
    }
}
