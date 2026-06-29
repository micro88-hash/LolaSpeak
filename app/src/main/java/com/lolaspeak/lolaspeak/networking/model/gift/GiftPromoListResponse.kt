package com.lolaspeak.lolaspeak.networking.model.gift;

import androidx.core.app.NotificationCompat;
import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: GiftPromoListResponse.kt */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u0019\u0010\n\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0001J\u0013\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u001c\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u0012"}, d2 = {"Lcom/lolaspeak/lolaspeak/networking/model/gift/GiftPromoListResponse;", "", "giftPromoList", "", "Lcom/lolaspeak/lolaspeak/networking/model/gift/GiftPromo;", "<init>", "(Ljava/util/List;)V", "getGiftPromoList", "()Ljava/util/List;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class GiftPromoListResponse {

    @SerializedName(NotificationCompat.CATEGORY_PROMO)
    private final List<GiftPromo> giftPromoList;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ GiftPromoListResponse copy$default(GiftPromoListResponse giftPromoListResponse, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            list = giftPromoListResponse.giftPromoList;
        }
        return giftPromoListResponse.copy(list);
    }

    public final List<GiftPromo> component1() {
        return this.giftPromoList;
    }

    public final GiftPromoListResponse copy(List<GiftPromo> giftPromoList) {
        Intrinsics.checkNotNullParameter(giftPromoList, "giftPromoList");
        return new GiftPromoListResponse(giftPromoList);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof GiftPromoListResponse) && Intrinsics.areEqual(this.giftPromoList, ((GiftPromoListResponse) other).giftPromoList);
    }

    public int hashCode() {
        return this.giftPromoList.hashCode();
    }

    public String toString() {
        return "GiftPromoListResponse(giftPromoList=" + this.giftPromoList + ")";
    }

    public GiftPromoListResponse(List<GiftPromo> giftPromoList) {
        Intrinsics.checkNotNullParameter(giftPromoList, "giftPromoList");
        this.giftPromoList = giftPromoList;
    }

    public final List<GiftPromo> getGiftPromoList() {
        return this.giftPromoList;
    }
}
