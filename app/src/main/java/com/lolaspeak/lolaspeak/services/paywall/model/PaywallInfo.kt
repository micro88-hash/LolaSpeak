package com.lolaspeak.lolaspeak.services.paywall.model;

import com.appsflyer.AppsFlyerProperties;
import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.lolaspeak.lolaspeak.modules.paywall.model.PaywallType;
import com.lolaspeak.lolaspeak.networking.model.gift.GiftPromo;
import com.lolaspeak.lolaspeak.networking.model.purchases.PersonalOffersData;
import com.revenuecat.purchases.Package;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: PaywallInfo.kt */
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0007\u0018\u00002\u00020\u0001:\u00040123BM\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r\u0012\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f¢\u0006\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\b\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0016R\u0011\u0010\t\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0016R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0011\u0010\u001d\u001a\u00020\u001e¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001fR\u0011\u0010 \u001a\u00020!¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010#R\u0011\u0010$\u001a\u00020%¢\u0006\b\n\u0000\u001a\u0004\b&\u0010'R\u0011\u0010(\u001a\u00020)¢\u0006\b\n\u0000\u001a\u0004\b*\u0010+R\u0011\u0010,\u001a\u00020-8F¢\u0006\u0006\u001a\u0004\b.\u0010/¨\u00064"}, d2 = {"Lcom/lolaspeak/lolaspeak/services/paywall/model/PaywallInfo;", "", "offer", "Lcom/lolaspeak/lolaspeak/networking/model/purchases/PersonalOffersData;", "products", "Lcom/lolaspeak/lolaspeak/services/paywall/model/PaywallInfo$ProductPackageData;", "weeklyFreeTrial", "Lcom/lolaspeak/lolaspeak/services/paywall/model/PaywallInfo$FreeTrialData;", "threeMonthFreeTrial", "annualFreeTrial", "prices", "Lcom/lolaspeak/lolaspeak/services/paywall/model/PaywallInfo$PriceData;", "discounts", "Lcom/lolaspeak/lolaspeak/services/paywall/model/PaywallInfo$DiscountData;", "giftPromoList", "", "Lcom/lolaspeak/lolaspeak/networking/model/gift/GiftPromo;", "<init>", "(Lcom/lolaspeak/lolaspeak/networking/model/purchases/PersonalOffersData;Lcom/lolaspeak/lolaspeak/services/paywall/model/PaywallInfo$ProductPackageData;Lcom/lolaspeak/lolaspeak/services/paywall/model/PaywallInfo$FreeTrialData;Lcom/lolaspeak/lolaspeak/services/paywall/model/PaywallInfo$FreeTrialData;Lcom/lolaspeak/lolaspeak/services/paywall/model/PaywallInfo$FreeTrialData;Lcom/lolaspeak/lolaspeak/services/paywall/model/PaywallInfo$PriceData;Lcom/lolaspeak/lolaspeak/services/paywall/model/PaywallInfo$DiscountData;Ljava/util/List;)V", "getProducts", "()Lcom/lolaspeak/lolaspeak/services/paywall/model/PaywallInfo$ProductPackageData;", "getWeeklyFreeTrial", "()Lcom/lolaspeak/lolaspeak/services/paywall/model/PaywallInfo$FreeTrialData;", "getThreeMonthFreeTrial", "getAnnualFreeTrial", "getPrices", "()Lcom/lolaspeak/lolaspeak/services/paywall/model/PaywallInfo$PriceData;", "getGiftPromoList", "()Ljava/util/List;", "isSubscribed", "", "()Z", "subscriptionSource", "Lcom/lolaspeak/lolaspeak/services/paywall/model/SubscriptionSource;", "getSubscriptionSource", "()Lcom/lolaspeak/lolaspeak/services/paywall/model/SubscriptionSource;", "offerExpiresMillis", "", "getOfferExpiresMillis", "()J", "paywallType", "Lcom/lolaspeak/lolaspeak/modules/paywall/model/PaywallType;", "getPaywallType", "()Lcom/lolaspeak/lolaspeak/modules/paywall/model/PaywallType;", "currentDiscount", "", "getCurrentDiscount", "()I", "ProductPackageData", "FreeTrialData", "PriceData", "DiscountData", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class PaywallInfo {
    private final FreeTrialData annualFreeTrial;
    private final DiscountData discounts;
    private final List<GiftPromo> giftPromoList;
    private final boolean isSubscribed;
    private final long offerExpiresMillis;
    private final PaywallType paywallType;
    private final PriceData prices;
    private final ProductPackageData products;
    private final SubscriptionSource subscriptionSource;
    private final FreeTrialData threeMonthFreeTrial;
    private final FreeTrialData weeklyFreeTrial;

    /* compiled from: PaywallInfo.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[PaywallType.values().length];
            try {
                iArr[PaywallType.FREE_TRIAL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[PaywallType.SPECIAL_OFFER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[PaywallType.BEST_OFFER.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[PaywallType.WINBACK_OFFER.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[PaywallType.NONE.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public PaywallInfo(PersonalOffersData offer, ProductPackageData products, FreeTrialData weeklyFreeTrial, FreeTrialData threeMonthFreeTrial, FreeTrialData annualFreeTrial, PriceData prices, DiscountData discounts, List<GiftPromo> giftPromoList) {
        PaywallType paywallType;
        Intrinsics.checkNotNullParameter(offer, "offer");
        Intrinsics.checkNotNullParameter(products, "products");
        Intrinsics.checkNotNullParameter(weeklyFreeTrial, "weeklyFreeTrial");
        Intrinsics.checkNotNullParameter(threeMonthFreeTrial, "threeMonthFreeTrial");
        Intrinsics.checkNotNullParameter(annualFreeTrial, "annualFreeTrial");
        Intrinsics.checkNotNullParameter(prices, "prices");
        Intrinsics.checkNotNullParameter(discounts, "discounts");
        Intrinsics.checkNotNullParameter(giftPromoList, "giftPromoList");
        this.products = products;
        this.weeklyFreeTrial = weeklyFreeTrial;
        this.threeMonthFreeTrial = threeMonthFreeTrial;
        this.annualFreeTrial = annualFreeTrial;
        this.prices = prices;
        this.discounts = discounts;
        this.giftPromoList = giftPromoList;
        Long expirationAt = offer.getExpirationAt();
        this.offerExpiresMillis = (expirationAt != null ? expirationAt.longValue() : 0L) * 1000;
        boolean isSubscribed = offer.isSubscribed();
        this.isSubscribed = isSubscribed;
        this.subscriptionSource = SubscriptionSource.INSTANCE.parse(offer.getSubscriptionSource());
        if (isSubscribed) {
            paywallType = PaywallType.NONE;
        } else if (products.isNotEmpty()) {
            String state = offer.getState();
            if (state != null) {
                int hashCode = state.hashCode();
                if (hashCode != 14110528) {
                    if (hashCode != 14110590) {
                        if (hashCode == 2067402403 && state.equals("WINBACK")) {
                            paywallType = PaywallType.WINBACK_OFFER;
                        }
                    } else if (state.equals("OFFER_50")) {
                        paywallType = PaywallType.BEST_OFFER;
                    }
                } else if (state.equals("OFFER_30")) {
                    paywallType = PaywallType.SPECIAL_OFFER;
                }
            }
            paywallType = PaywallType.FREE_TRIAL;
        } else {
            paywallType = PaywallType.NONE;
        }
        this.paywallType = paywallType;
    }

    public final ProductPackageData getProducts() {
        return this.products;
    }

    public final FreeTrialData getWeeklyFreeTrial() {
        return this.weeklyFreeTrial;
    }

    public final FreeTrialData getThreeMonthFreeTrial() {
        return this.threeMonthFreeTrial;
    }

    public final FreeTrialData getAnnualFreeTrial() {
        return this.annualFreeTrial;
    }

    public final PriceData getPrices() {
        return this.prices;
    }

    public final List<GiftPromo> getGiftPromoList() {
        return this.giftPromoList;
    }

    /* renamed from: isSubscribed, reason: from getter */
    public final boolean getIsSubscribed() {
        return this.isSubscribed;
    }

    public final SubscriptionSource getSubscriptionSource() {
        return this.subscriptionSource;
    }

    public final long getOfferExpiresMillis() {
        return this.offerExpiresMillis;
    }

    public final PaywallType getPaywallType() {
        return this.paywallType;
    }

    public final int getCurrentDiscount() {
        int i = WhenMappings.$EnumSwitchMapping$0[this.paywallType.ordinal()];
        if (i == 1) {
            return 0;
        }
        if (i == 2) {
            return this.discounts.getSpecialOfferDiscount();
        }
        if (i == 3) {
            return this.discounts.getBestOfferDiscount();
        }
        if (i == 4) {
            return this.discounts.getWinbackOfferDiscount();
        }
        if (i == 5) {
            return 0;
        }
        throw new NoWhenBranchMatchedException();
    }

    /* compiled from: PaywallInfo.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0010\u000b\n\u0002\b\r\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001Ba\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\f\u0010\rB\t\b\u0016¢\u0006\u0004\b\f\u0010\u000eJ\u0006\u0010\u0019\u001a\u00020\u001aJ\u000b\u0010\u001b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010 \u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010!\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\"\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010#\u001a\u0004\u0018\u00010\u0003HÆ\u0003Ju\u0010$\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010%\u001a\u00020\u001a2\b\u0010&\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010'\u001a\u00020(HÖ\u0001J\t\u0010)\u001a\u00020*HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0010R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0010R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0010R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0010R\u0013\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0010R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0010R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0010¨\u0006+"}, d2 = {"Lcom/lolaspeak/lolaspeak/services/paywall/model/PaywallInfo$ProductPackageData;", "", "baseWeeklyPackage", "Lcom/revenuecat/purchases/Package;", "baseMonthlyPackage", "baseThreeMonthPackage", "baseAnnualPackage", "specialOfferPackage", "bestOfferPackage", "winbackOfferPackage", "giftAnnualPackage", "giftThreeMonthPackage", "<init>", "(Lcom/revenuecat/purchases/Package;Lcom/revenuecat/purchases/Package;Lcom/revenuecat/purchases/Package;Lcom/revenuecat/purchases/Package;Lcom/revenuecat/purchases/Package;Lcom/revenuecat/purchases/Package;Lcom/revenuecat/purchases/Package;Lcom/revenuecat/purchases/Package;Lcom/revenuecat/purchases/Package;)V", "()V", "getBaseWeeklyPackage", "()Lcom/revenuecat/purchases/Package;", "getBaseMonthlyPackage", "getBaseThreeMonthPackage", "getBaseAnnualPackage", "getSpecialOfferPackage", "getBestOfferPackage", "getWinbackOfferPackage", "getGiftAnnualPackage", "getGiftThreeMonthPackage", "isNotEmpty", "", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "other", "hashCode", "", "toString", "", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class ProductPackageData {
        private final Package baseAnnualPackage;
        private final Package baseMonthlyPackage;
        private final Package baseThreeMonthPackage;
        private final Package baseWeeklyPackage;
        private final Package bestOfferPackage;
        private final Package giftAnnualPackage;
        private final Package giftThreeMonthPackage;
        private final Package specialOfferPackage;
        private final Package winbackOfferPackage;

        public static /* synthetic */ ProductPackageData copy$default(ProductPackageData productPackageData, Package r1, Package r2, Package r3, Package r4, Package r5, Package r6, Package r7, Package r8, Package r9, int i, Object obj) {
            if ((i & 1) != 0) {
                r1 = productPackageData.baseWeeklyPackage;
            }
            if ((i & 2) != 0) {
                r2 = productPackageData.baseMonthlyPackage;
            }
            if ((i & 4) != 0) {
                r3 = productPackageData.baseThreeMonthPackage;
            }
            if ((i & 8) != 0) {
                r4 = productPackageData.baseAnnualPackage;
            }
            if ((i & 16) != 0) {
                r5 = productPackageData.specialOfferPackage;
            }
            if ((i & 32) != 0) {
                r6 = productPackageData.bestOfferPackage;
            }
            if ((i & 64) != 0) {
                r7 = productPackageData.winbackOfferPackage;
            }
            if ((i & 128) != 0) {
                r8 = productPackageData.giftAnnualPackage;
            }
            if ((i & 256) != 0) {
                r9 = productPackageData.giftThreeMonthPackage;
            }
            Package r10 = r8;
            Package r11 = r9;
            Package r82 = r6;
            Package r92 = r7;
            Package r72 = r5;
            Package r52 = r3;
            return productPackageData.copy(r1, r2, r52, r4, r72, r82, r92, r10, r11);
        }

        /* renamed from: component1, reason: from getter */
        public final Package getBaseWeeklyPackage() {
            return this.baseWeeklyPackage;
        }

        /* renamed from: component2, reason: from getter */
        public final Package getBaseMonthlyPackage() {
            return this.baseMonthlyPackage;
        }

        /* renamed from: component3, reason: from getter */
        public final Package getBaseThreeMonthPackage() {
            return this.baseThreeMonthPackage;
        }

        /* renamed from: component4, reason: from getter */
        public final Package getBaseAnnualPackage() {
            return this.baseAnnualPackage;
        }

        /* renamed from: component5, reason: from getter */
        public final Package getSpecialOfferPackage() {
            return this.specialOfferPackage;
        }

        /* renamed from: component6, reason: from getter */
        public final Package getBestOfferPackage() {
            return this.bestOfferPackage;
        }

        /* renamed from: component7, reason: from getter */
        public final Package getWinbackOfferPackage() {
            return this.winbackOfferPackage;
        }

        /* renamed from: component8, reason: from getter */
        public final Package getGiftAnnualPackage() {
            return this.giftAnnualPackage;
        }

        /* renamed from: component9, reason: from getter */
        public final Package getGiftThreeMonthPackage() {
            return this.giftThreeMonthPackage;
        }

        public final ProductPackageData copy(Package baseWeeklyPackage, Package baseMonthlyPackage, Package baseThreeMonthPackage, Package baseAnnualPackage, Package specialOfferPackage, Package bestOfferPackage, Package winbackOfferPackage, Package giftAnnualPackage, Package giftThreeMonthPackage) {
            return new ProductPackageData(baseWeeklyPackage, baseMonthlyPackage, baseThreeMonthPackage, baseAnnualPackage, specialOfferPackage, bestOfferPackage, winbackOfferPackage, giftAnnualPackage, giftThreeMonthPackage);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ProductPackageData)) {
                return false;
            }
            ProductPackageData productPackageData = (ProductPackageData) other;
            return Intrinsics.areEqual(this.baseWeeklyPackage, productPackageData.baseWeeklyPackage) && Intrinsics.areEqual(this.baseMonthlyPackage, productPackageData.baseMonthlyPackage) && Intrinsics.areEqual(this.baseThreeMonthPackage, productPackageData.baseThreeMonthPackage) && Intrinsics.areEqual(this.baseAnnualPackage, productPackageData.baseAnnualPackage) && Intrinsics.areEqual(this.specialOfferPackage, productPackageData.specialOfferPackage) && Intrinsics.areEqual(this.bestOfferPackage, productPackageData.bestOfferPackage) && Intrinsics.areEqual(this.winbackOfferPackage, productPackageData.winbackOfferPackage) && Intrinsics.areEqual(this.giftAnnualPackage, productPackageData.giftAnnualPackage) && Intrinsics.areEqual(this.giftThreeMonthPackage, productPackageData.giftThreeMonthPackage);
        }

        public int hashCode() {
            Package r0 = this.baseWeeklyPackage;
            int hashCode = (r0 == null ? 0 : r0.hashCode()) * 31;
            Package r2 = this.baseMonthlyPackage;
            int hashCode2 = (hashCode + (r2 == null ? 0 : r2.hashCode())) * 31;
            Package r22 = this.baseThreeMonthPackage;
            int hashCode3 = (hashCode2 + (r22 == null ? 0 : r22.hashCode())) * 31;
            Package r23 = this.baseAnnualPackage;
            int hashCode4 = (hashCode3 + (r23 == null ? 0 : r23.hashCode())) * 31;
            Package r24 = this.specialOfferPackage;
            int hashCode5 = (hashCode4 + (r24 == null ? 0 : r24.hashCode())) * 31;
            Package r25 = this.bestOfferPackage;
            int hashCode6 = (hashCode5 + (r25 == null ? 0 : r25.hashCode())) * 31;
            Package r26 = this.winbackOfferPackage;
            int hashCode7 = (hashCode6 + (r26 == null ? 0 : r26.hashCode())) * 31;
            Package r27 = this.giftAnnualPackage;
            int hashCode8 = (hashCode7 + (r27 == null ? 0 : r27.hashCode())) * 31;
            Package r3 = this.giftThreeMonthPackage;
            return hashCode8 + (r3 != null ? r3.hashCode() : 0);
        }

        public String toString() {
            return "ProductPackageData(baseWeeklyPackage=" + this.baseWeeklyPackage + ", baseMonthlyPackage=" + this.baseMonthlyPackage + ", baseThreeMonthPackage=" + this.baseThreeMonthPackage + ", baseAnnualPackage=" + this.baseAnnualPackage + ", specialOfferPackage=" + this.specialOfferPackage + ", bestOfferPackage=" + this.bestOfferPackage + ", winbackOfferPackage=" + this.winbackOfferPackage + ", giftAnnualPackage=" + this.giftAnnualPackage + ", giftThreeMonthPackage=" + this.giftThreeMonthPackage + ")";
        }

        public ProductPackageData(Package r1, Package r2, Package r3, Package r4, Package r5, Package r6, Package r7, Package r8, Package r9) {
            this.baseWeeklyPackage = r1;
            this.baseMonthlyPackage = r2;
            this.baseThreeMonthPackage = r3;
            this.baseAnnualPackage = r4;
            this.specialOfferPackage = r5;
            this.bestOfferPackage = r6;
            this.winbackOfferPackage = r7;
            this.giftAnnualPackage = r8;
            this.giftThreeMonthPackage = r9;
        }










        public ProductPackageData() {
            this(null, null, null, null, null, null, null, null, null);
        }

        public final boolean isNotEmpty() {
            return (this.baseWeeklyPackage == null || this.baseMonthlyPackage == null || this.baseThreeMonthPackage == null || this.baseAnnualPackage == null || this.specialOfferPackage == null || this.bestOfferPackage == null || this.winbackOfferPackage == null) ? false : true;
        }
    }

    /* compiled from: PaywallInfo.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\f\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\t\u0010\f\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000e\u001a\u00020\u00032\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0005HÖ\u0001J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0013"}, d2 = {"Lcom/lolaspeak/lolaspeak/services/paywall/model/PaywallInfo$FreeTrialData;", "", "isAvailable", "", "days", "", "<init>", "(ZI)V", "()Z", "getDays", "()I", "component1", "component2", "copy", "equals", "other", "hashCode", "toString", "", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class FreeTrialData {
        private final int days;
        private final boolean isAvailable;

        public static /* synthetic */ FreeTrialData copy$default(FreeTrialData freeTrialData, boolean z, int i, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                z = freeTrialData.isAvailable;
            }
            if ((i2 & 2) != 0) {
                i = freeTrialData.days;
            }
            return freeTrialData.copy(z, i);
        }

        /* renamed from: component1, reason: from getter */
        public final boolean getIsAvailable() {
            return this.isAvailable;
        }

        /* renamed from: component2, reason: from getter */
        public final int getDays() {
            return this.days;
        }

        public final FreeTrialData copy(boolean isAvailable, int days) {
            return new FreeTrialData(isAvailable, days);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof FreeTrialData)) {
                return false;
            }
            FreeTrialData freeTrialData = (FreeTrialData) other;
            return this.isAvailable == freeTrialData.isAvailable && this.days == freeTrialData.days;
        }

        public int hashCode() {
            return (Boolean.hashCode(this.isAvailable) * 31) + Integer.hashCode(this.days);
        }

        public String toString() {
            return "FreeTrialData(isAvailable=" + this.isAvailable + ", days=" + this.days + ")";
        }

        public FreeTrialData(boolean z, int i) {
            this.isAvailable = z;
            this.days = i;
        }

        public final boolean isAvailable() {
            return this.isAvailable;
        }

    }

    /* compiled from: PaywallInfo.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0007\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\u001a\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BW\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\u0006\u0010\n\u001a\u00020\u0003\u0012\u0006\u0010\u000b\u001a\u00020\u0003\u0012\u0006\u0010\f\u001a\u00020\r¢\u0006\u0004\b\u000e\u0010\u000fJ\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0003HÆ\u0003J\t\u0010 \u001a\u00020\u0003HÆ\u0003J\t\u0010!\u001a\u00020\u0003HÆ\u0003J\t\u0010\"\u001a\u00020\u0003HÆ\u0003J\t\u0010#\u001a\u00020\u0003HÆ\u0003J\t\u0010$\u001a\u00020\u0003HÆ\u0003J\t\u0010%\u001a\u00020\rHÆ\u0003Jm\u0010&\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\u00032\b\b\u0002\u0010\n\u001a\u00020\u00032\b\b\u0002\u0010\u000b\u001a\u00020\u00032\b\b\u0002\u0010\f\u001a\u00020\rHÆ\u0001J\u0013\u0010'\u001a\u00020(2\b\u0010)\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010*\u001a\u00020+HÖ\u0001J\t\u0010,\u001a\u00020\rHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0011R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0011R\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0011R\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0011R\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0011R\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0011R\u0011\u0010\n\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0011R\u0011\u0010\u000b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0011R\u0011\u0010\f\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001b¨\u0006-"}, d2 = {"Lcom/lolaspeak/lolaspeak/services/paywall/model/PaywallInfo$PriceData;", "", "baseWeeklyPrice", "", "baseMonthlyPrice", "baseThreeMonthPrice", "baseAnnualPrice", "specialOfferPrice", "bestOfferPrice", "winbackOfferPrice", "giftAnnualPrice", "giftThreeMonthPrice", "currencyCode", "", "<init>", "(FFFFFFFFFLjava/lang/String;)V", "getBaseWeeklyPrice", "()F", "getBaseMonthlyPrice", "getBaseThreeMonthPrice", "getBaseAnnualPrice", "getSpecialOfferPrice", "getBestOfferPrice", "getWinbackOfferPrice", "getGiftAnnualPrice", "getGiftThreeMonthPrice", "getCurrencyCode", "()Ljava/lang/String;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "copy", "equals", "", "other", "hashCode", "", "toString", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class PriceData {
        private final float baseAnnualPrice;
        private final float baseMonthlyPrice;
        private final float baseThreeMonthPrice;
        private final float baseWeeklyPrice;
        private final float bestOfferPrice;
        private final String currencyCode;
        private final float giftAnnualPrice;
        private final float giftThreeMonthPrice;
        private final float specialOfferPrice;
        private final float winbackOfferPrice;

        public static /* synthetic */ PriceData copy$default(PriceData priceData, float f, float f2, float f3, float f4, float f5, float f6, float f7, float f8, float f9, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                f = priceData.baseWeeklyPrice;
            }
            if ((i & 2) != 0) {
                f2 = priceData.baseMonthlyPrice;
            }
            if ((i & 4) != 0) {
                f3 = priceData.baseThreeMonthPrice;
            }
            if ((i & 8) != 0) {
                f4 = priceData.baseAnnualPrice;
            }
            if ((i & 16) != 0) {
                f5 = priceData.specialOfferPrice;
            }
            if ((i & 32) != 0) {
                f6 = priceData.bestOfferPrice;
            }
            if ((i & 64) != 0) {
                f7 = priceData.winbackOfferPrice;
            }
            if ((i & 128) != 0) {
                f8 = priceData.giftAnnualPrice;
            }
            if ((i & 256) != 0) {
                f9 = priceData.giftThreeMonthPrice;
            }
            if ((i & 512) != 0) {
                str = priceData.currencyCode;
            }
            float f10 = f9;
            String str2 = str;
            float f11 = f7;
            float f12 = f8;
            float f13 = f5;
            float f14 = f6;
            return priceData.copy(f, f2, f3, f4, f13, f14, f11, f12, f10, str2);
        }

        /* renamed from: component1, reason: from getter */
        public final float getBaseWeeklyPrice() {
            return this.baseWeeklyPrice;
        }

        /* renamed from: component10, reason: from getter */
        public final String getCurrencyCode() {
            return this.currencyCode;
        }

        /* renamed from: component2, reason: from getter */
        public final float getBaseMonthlyPrice() {
            return this.baseMonthlyPrice;
        }

        /* renamed from: component3, reason: from getter */
        public final float getBaseThreeMonthPrice() {
            return this.baseThreeMonthPrice;
        }

        /* renamed from: component4, reason: from getter */
        public final float getBaseAnnualPrice() {
            return this.baseAnnualPrice;
        }

        /* renamed from: component5, reason: from getter */
        public final float getSpecialOfferPrice() {
            return this.specialOfferPrice;
        }

        /* renamed from: component6, reason: from getter */
        public final float getBestOfferPrice() {
            return this.bestOfferPrice;
        }

        /* renamed from: component7, reason: from getter */
        public final float getWinbackOfferPrice() {
            return this.winbackOfferPrice;
        }

        /* renamed from: component8, reason: from getter */
        public final float getGiftAnnualPrice() {
            return this.giftAnnualPrice;
        }

        /* renamed from: component9, reason: from getter */
        public final float getGiftThreeMonthPrice() {
            return this.giftThreeMonthPrice;
        }

        public final PriceData copy(float baseWeeklyPrice, float baseMonthlyPrice, float baseThreeMonthPrice, float baseAnnualPrice, float specialOfferPrice, float bestOfferPrice, float winbackOfferPrice, float giftAnnualPrice, float giftThreeMonthPrice, String currencyCode) {
            Intrinsics.checkNotNullParameter(currencyCode, "currencyCode");
            return new PriceData(baseWeeklyPrice, baseMonthlyPrice, baseThreeMonthPrice, baseAnnualPrice, specialOfferPrice, bestOfferPrice, winbackOfferPrice, giftAnnualPrice, giftThreeMonthPrice, currencyCode);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof PriceData)) {
                return false;
            }
            PriceData priceData = (PriceData) other;
            return Float.compare(this.baseWeeklyPrice, priceData.baseWeeklyPrice) == 0 && Float.compare(this.baseMonthlyPrice, priceData.baseMonthlyPrice) == 0 && Float.compare(this.baseThreeMonthPrice, priceData.baseThreeMonthPrice) == 0 && Float.compare(this.baseAnnualPrice, priceData.baseAnnualPrice) == 0 && Float.compare(this.specialOfferPrice, priceData.specialOfferPrice) == 0 && Float.compare(this.bestOfferPrice, priceData.bestOfferPrice) == 0 && Float.compare(this.winbackOfferPrice, priceData.winbackOfferPrice) == 0 && Float.compare(this.giftAnnualPrice, priceData.giftAnnualPrice) == 0 && Float.compare(this.giftThreeMonthPrice, priceData.giftThreeMonthPrice) == 0 && Intrinsics.areEqual(this.currencyCode, priceData.currencyCode);
        }

        public int hashCode() {
            return (((((((((((((((((Float.hashCode(this.baseWeeklyPrice) * 31) + Float.hashCode(this.baseMonthlyPrice)) * 31) + Float.hashCode(this.baseThreeMonthPrice)) * 31) + Float.hashCode(this.baseAnnualPrice)) * 31) + Float.hashCode(this.specialOfferPrice)) * 31) + Float.hashCode(this.bestOfferPrice)) * 31) + Float.hashCode(this.winbackOfferPrice)) * 31) + Float.hashCode(this.giftAnnualPrice)) * 31) + Float.hashCode(this.giftThreeMonthPrice)) * 31) + this.currencyCode.hashCode();
        }

        public String toString() {
            return "PriceData(baseWeeklyPrice=" + this.baseWeeklyPrice + ", baseMonthlyPrice=" + this.baseMonthlyPrice + ", baseThreeMonthPrice=" + this.baseThreeMonthPrice + ", baseAnnualPrice=" + this.baseAnnualPrice + ", specialOfferPrice=" + this.specialOfferPrice + ", bestOfferPrice=" + this.bestOfferPrice + ", winbackOfferPrice=" + this.winbackOfferPrice + ", giftAnnualPrice=" + this.giftAnnualPrice + ", giftThreeMonthPrice=" + this.giftThreeMonthPrice + ", currencyCode=" + this.currencyCode + ")";
        }

        public PriceData(float f, float f2, float f3, float f4, float f5, float f6, float f7, float f8, float f9, String currencyCode) {
            Intrinsics.checkNotNullParameter(currencyCode, "currencyCode");
            this.baseWeeklyPrice = f;
            this.baseMonthlyPrice = f2;
            this.baseThreeMonthPrice = f3;
            this.baseAnnualPrice = f4;
            this.specialOfferPrice = f5;
            this.bestOfferPrice = f6;
            this.winbackOfferPrice = f7;
            this.giftAnnualPrice = f8;
            this.giftThreeMonthPrice = f9;
            this.currencyCode = currencyCode;
        }










    }

    /* compiled from: PaywallInfo.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J'\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t¨\u0006\u0016"}, d2 = {"Lcom/lolaspeak/lolaspeak/services/paywall/model/PaywallInfo$DiscountData;", "", "specialOfferDiscount", "", "bestOfferDiscount", "winbackOfferDiscount", "<init>", "(III)V", "getSpecialOfferDiscount", "()I", "getBestOfferDiscount", "getWinbackOfferDiscount", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "toString", "", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class DiscountData {
        private final int bestOfferDiscount;
        private final int specialOfferDiscount;
        private final int winbackOfferDiscount;

        public static /* synthetic */ DiscountData copy$default(DiscountData discountData, int i, int i2, int i3, int i4, Object obj) {
            if ((i4 & 1) != 0) {
                i = discountData.specialOfferDiscount;
            }
            if ((i4 & 2) != 0) {
                i2 = discountData.bestOfferDiscount;
            }
            if ((i4 & 4) != 0) {
                i3 = discountData.winbackOfferDiscount;
            }
            return discountData.copy(i, i2, i3);
        }

        /* renamed from: component1, reason: from getter */
        public final int getSpecialOfferDiscount() {
            return this.specialOfferDiscount;
        }

        /* renamed from: component2, reason: from getter */
        public final int getBestOfferDiscount() {
            return this.bestOfferDiscount;
        }

        /* renamed from: component3, reason: from getter */
        public final int getWinbackOfferDiscount() {
            return this.winbackOfferDiscount;
        }

        public final DiscountData copy(int specialOfferDiscount, int bestOfferDiscount, int winbackOfferDiscount) {
            return new DiscountData(specialOfferDiscount, bestOfferDiscount, winbackOfferDiscount);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof DiscountData)) {
                return false;
            }
            DiscountData discountData = (DiscountData) other;
            return this.specialOfferDiscount == discountData.specialOfferDiscount && this.bestOfferDiscount == discountData.bestOfferDiscount && this.winbackOfferDiscount == discountData.winbackOfferDiscount;
        }

        public int hashCode() {
            return (((Integer.hashCode(this.specialOfferDiscount) * 31) + Integer.hashCode(this.bestOfferDiscount)) * 31) + Integer.hashCode(this.winbackOfferDiscount);
        }

        public String toString() {
            return "DiscountData(specialOfferDiscount=" + this.specialOfferDiscount + ", bestOfferDiscount=" + this.bestOfferDiscount + ", winbackOfferDiscount=" + this.winbackOfferDiscount + ")";
        }

        public DiscountData(int i, int i2, int i3) {
            this.specialOfferDiscount = i;
            this.bestOfferDiscount = i2;
            this.winbackOfferDiscount = i3;
        }



    }
}
