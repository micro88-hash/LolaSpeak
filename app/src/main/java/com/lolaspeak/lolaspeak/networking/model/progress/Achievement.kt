package com.lolaspeak.lolaspeak.networking.model.progress;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: Achievement.kt */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0018\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001BE\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\t\u001a\u00020\u0006\u0012\u0006\u0010\n\u001a\u00020\u0003¢\u0006\u0004\b\u000b\u0010\fJ\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0006HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003JU\u0010\u001d\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010\t\u001a\u00020\u00062\b\b\u0002\u0010\n\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u001e\u001a\u00020\u001f2\b\u0010 \u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010!\u001a\u00020\u0003HÖ\u0001J\t\u0010\"\u001a\u00020\u0006HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0018\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0011R\u0018\u0010\b\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0011R\u0011\u0010\t\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0011R\u0016\u0010\n\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u000e¨\u0006#"}, d2 = {"Lcom/lolaspeak/lolaspeak/networking/model/progress/Achievement;", "", "id", "", "amount", "image", "", "shareImage", "bigImage", "state", "totalAmount", "<init>", "(IILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;I)V", "getId", "()I", "getAmount", "getImage", "()Ljava/lang/String;", "getShareImage", "getBigImage", "getState", "getTotalAmount", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "", "other", "hashCode", "toString", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class Achievement {
    private final int amount;

    @SerializedName("big_image")
    private final String bigImage;
    private final int id;
    private final String image;

    @SerializedName("share_image")
    private final String shareImage;
    private final String state;

    @SerializedName("total_amount")
    private final int totalAmount;

    public static /* synthetic */ Achievement copy$default(Achievement achievement, int i, int i2, String str, String str2, String str3, String str4, int i3, int i4, Object obj) {
        if ((i4 & 1) != 0) {
            i = achievement.id;
        }
        if ((i4 & 2) != 0) {
            i2 = achievement.amount;
        }
        if ((i4 & 4) != 0) {
            str = achievement.image;
        }
        if ((i4 & 8) != 0) {
            str2 = achievement.shareImage;
        }
        if ((i4 & 16) != 0) {
            str3 = achievement.bigImage;
        }
        if ((i4 & 32) != 0) {
            str4 = achievement.state;
        }
        if ((i4 & 64) != 0) {
            i3 = achievement.totalAmount;
        }
        String str5 = str4;
        int i5 = i3;
        String str6 = str3;
        String str7 = str;
        return achievement.copy(i, i2, str7, str2, str6, str5, i5);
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
    public final String getBigImage() {
        return this.bigImage;
    }

    /* renamed from: component6, reason: from getter */
    public final String getState() {
        return this.state;
    }

    /* renamed from: component7, reason: from getter */
    public final int getTotalAmount() {
        return this.totalAmount;
    }

    public final Achievement copy(int id, int amount, String image, String shareImage, String bigImage, String state, int totalAmount) {
        Intrinsics.checkNotNullParameter(state, "state");
        return new Achievement(id, amount, image, shareImage, bigImage, state, totalAmount);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Achievement)) {
            return false;
        }
        Achievement achievement = (Achievement) other;
        return this.id == achievement.id && this.amount == achievement.amount && Intrinsics.areEqual(this.image, achievement.image) && Intrinsics.areEqual(this.shareImage, achievement.shareImage) && Intrinsics.areEqual(this.bigImage, achievement.bigImage) && Intrinsics.areEqual(this.state, achievement.state) && this.totalAmount == achievement.totalAmount;
    }

    public int hashCode() {
        int hashCode = ((Integer.hashCode(this.id) * 31) + Integer.hashCode(this.amount)) * 31;
        String str = this.image;
        int hashCode2 = (hashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.shareImage;
        int hashCode3 = (hashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.bigImage;
        return ((((hashCode3 + (str3 != null ? str3.hashCode() : 0)) * 31) + this.state.hashCode()) * 31) + Integer.hashCode(this.totalAmount);
    }

    public String toString() {
        return "Achievement(id=" + this.id + ", amount=" + this.amount + ", image=" + this.image + ", shareImage=" + this.shareImage + ", bigImage=" + this.bigImage + ", state=" + this.state + ", totalAmount=" + this.totalAmount + ")";
    }

    public Achievement(int i, int i2, String str, String str2, String str3, String state, int i3) {
        Intrinsics.checkNotNullParameter(state, "state");
        this.id = i;
        this.amount = i2;
        this.image = str;
        this.shareImage = str2;
        this.bigImage = str3;
        this.state = state;
        this.totalAmount = i3;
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

    public final String getBigImage() {
        return this.bigImage;
    }

    public final String getState() {
        return this.state;
    }

    public final int getTotalAmount() {
        return this.totalAmount;
    }
}
