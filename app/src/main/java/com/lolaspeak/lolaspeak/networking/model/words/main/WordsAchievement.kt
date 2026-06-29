package com.lolaspeak.lolaspeak.networking.model.words.main;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: WordsAchievement.kt */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u001c\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001BM\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\b\u001a\u00020\u0005\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\u0006\u0010\n\u001a\u00020\u0003\u0012\u0006\u0010\u000b\u001a\u00020\u0003¢\u0006\u0004\b\f\u0010\rJ\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0003HÆ\u0003J_\u0010 \u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\b\u001a\u00020\u00052\b\b\u0002\u0010\t\u001a\u00020\u00032\b\b\u0002\u0010\n\u001a\u00020\u00032\b\b\u0002\u0010\u000b\u001a\u00020\u0003HÆ\u0001J\u0013\u0010!\u001a\u00020\"2\b\u0010#\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010$\u001a\u00020\u0003HÖ\u0001J\t\u0010%\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0018\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0011R\u0018\u0010\u0007\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0011R\u0011\u0010\b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0011R\u0016\u0010\t\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u000fR\u0016\u0010\n\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u000fR\u0016\u0010\u000b\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u000f¨\u0006&"}, d2 = {"Lcom/lolaspeak/lolaspeak/networking/model/words/main/WordsAchievement;", "", "id", "", "image", "", "shareImage", "bigImage", "state", "totalAmount", "inProgressAmount", "completedAmount", "<init>", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;III)V", "getId", "()I", "getImage", "()Ljava/lang/String;", "getShareImage", "getBigImage", "getState", "getTotalAmount", "getInProgressAmount", "getCompletedAmount", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "equals", "", "other", "hashCode", "toString", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class WordsAchievement {

    @SerializedName("big_image")
    private final String bigImage;

    @SerializedName("completed_amount")
    private final int completedAmount;
    private final int id;
    private final String image;

    @SerializedName("in_progress_amount")
    private final int inProgressAmount;

    @SerializedName("share_image")
    private final String shareImage;
    private final String state;

    @SerializedName("total_amount")
    private final int totalAmount;

    public static /* synthetic */ WordsAchievement copy$default(WordsAchievement wordsAchievement, int i, String str, String str2, String str3, String str4, int i2, int i3, int i4, int i5, Object obj) {
        if ((i5 & 1) != 0) {
            i = wordsAchievement.id;
        }
        if ((i5 & 2) != 0) {
            str = wordsAchievement.image;
        }
        if ((i5 & 4) != 0) {
            str2 = wordsAchievement.shareImage;
        }
        if ((i5 & 8) != 0) {
            str3 = wordsAchievement.bigImage;
        }
        if ((i5 & 16) != 0) {
            str4 = wordsAchievement.state;
        }
        if ((i5 & 32) != 0) {
            i2 = wordsAchievement.totalAmount;
        }
        if ((i5 & 64) != 0) {
            i3 = wordsAchievement.inProgressAmount;
        }
        if ((i5 & 128) != 0) {
            i4 = wordsAchievement.completedAmount;
        }
        int i6 = i3;
        int i7 = i4;
        String str5 = str4;
        int i8 = i2;
        return wordsAchievement.copy(i, str, str2, str3, str5, i8, i6, i7);
    }

    /* renamed from: component1, reason: from getter */
    public final int getId() {
        return this.id;
    }

    /* renamed from: component2, reason: from getter */
    public final String getImage() {
        return this.image;
    }

    /* renamed from: component3, reason: from getter */
    public final String getShareImage() {
        return this.shareImage;
    }

    /* renamed from: component4, reason: from getter */
    public final String getBigImage() {
        return this.bigImage;
    }

    /* renamed from: component5, reason: from getter */
    public final String getState() {
        return this.state;
    }

    /* renamed from: component6, reason: from getter */
    public final int getTotalAmount() {
        return this.totalAmount;
    }

    /* renamed from: component7, reason: from getter */
    public final int getInProgressAmount() {
        return this.inProgressAmount;
    }

    /* renamed from: component8, reason: from getter */
    public final int getCompletedAmount() {
        return this.completedAmount;
    }

    public final WordsAchievement copy(int id, String image, String shareImage, String bigImage, String state, int totalAmount, int inProgressAmount, int completedAmount) {
        Intrinsics.checkNotNullParameter(state, "state");
        return new WordsAchievement(id, image, shareImage, bigImage, state, totalAmount, inProgressAmount, completedAmount);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof WordsAchievement)) {
            return false;
        }
        WordsAchievement wordsAchievement = (WordsAchievement) other;
        return this.id == wordsAchievement.id && Intrinsics.areEqual(this.image, wordsAchievement.image) && Intrinsics.areEqual(this.shareImage, wordsAchievement.shareImage) && Intrinsics.areEqual(this.bigImage, wordsAchievement.bigImage) && Intrinsics.areEqual(this.state, wordsAchievement.state) && this.totalAmount == wordsAchievement.totalAmount && this.inProgressAmount == wordsAchievement.inProgressAmount && this.completedAmount == wordsAchievement.completedAmount;
    }

    public int hashCode() {
        int hashCode = Integer.hashCode(this.id) * 31;
        String str = this.image;
        int hashCode2 = (hashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.shareImage;
        int hashCode3 = (hashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.bigImage;
        return ((((((((hashCode3 + (str3 != null ? str3.hashCode() : 0)) * 31) + this.state.hashCode()) * 31) + Integer.hashCode(this.totalAmount)) * 31) + Integer.hashCode(this.inProgressAmount)) * 31) + Integer.hashCode(this.completedAmount);
    }

    public String toString() {
        return "WordsAchievement(id=" + this.id + ", image=" + this.image + ", shareImage=" + this.shareImage + ", bigImage=" + this.bigImage + ", state=" + this.state + ", totalAmount=" + this.totalAmount + ", inProgressAmount=" + this.inProgressAmount + ", completedAmount=" + this.completedAmount + ")";
    }

    public WordsAchievement(int i, String str, String str2, String str3, String state, int i2, int i3, int i4) {
        Intrinsics.checkNotNullParameter(state, "state");
        this.id = i;
        this.image = str;
        this.shareImage = str2;
        this.bigImage = str3;
        this.state = state;
        this.totalAmount = i2;
        this.inProgressAmount = i3;
        this.completedAmount = i4;
    }

    public final int getId() {
        return this.id;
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

    public final int getInProgressAmount() {
        return this.inProgressAmount;
    }

    public final int getCompletedAmount() {
        return this.completedAmount;
    }
}
