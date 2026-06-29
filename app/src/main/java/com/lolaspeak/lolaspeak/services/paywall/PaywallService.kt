package com.lolaspeak.lolaspeak.services.paywall;

import com.google.firebase.analytics.FirebaseAnalytics;
import com.google.firebase.remoteconfig.RemoteConfigConstants;
import com.lolaspeak.lolaspeak.extensions.PeriodExtKt;
import com.lolaspeak.lolaspeak.modules.languages.helpers.UserLanguageHelper;
import com.lolaspeak.lolaspeak.networking.NetworkApiService;
import com.lolaspeak.lolaspeak.services.paywall.model.PaywallInfo;
import com.revenuecat.purchases.Package;
import com.revenuecat.purchases.PackageType;
import com.revenuecat.purchases.Purchases;
import com.revenuecat.purchases.models.Period;
import com.revenuecat.purchases.models.Price;
import com.revenuecat.purchases.models.PricingPhase;
import com.revenuecat.purchases.models.StoreProduct;
import com.revenuecat.purchases.models.SubscriptionOption;
import com.revenuecat.purchases.models.SubscriptionOptions;
import java.text.NumberFormat;
import java.util.ArrayList;
import java.util.Currency;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;
import kotlinx.coroutines.CoroutineScopeKt;

/* compiled from: PaywallService.kt */
@Metadata(d1 = {"\u0000 \u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 A2\u00020\u0001:\u0001AB\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\u000e\u001a\u00020\u000fH\u0096@¢\u0006\u0002\u0010\u0010J\u0014\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00130\u0012H\u0082@¢\u0006\u0002\u0010\u0010J\u0010\u0010\u0014\u001a\u0004\u0018\u00010\u0015H\u0082@¢\u0006\u0002\u0010\u0010J\u000e\u0010\u0016\u001a\u00020\u0017H\u0082@¢\u0006\u0002\u0010\u0010J$\u0010\u0018\u001a\u0004\u0018\u00010\u0019*\b\u0012\u0004\u0012\u00020\u00190\u00122\u0006\u0010\u001a\u001a\u00020\u000b2\u0006\u0010\u001b\u001a\u00020\u001cH\u0002J\u0012\u0010\u001d\u001a\u00020\u001e2\b\u0010\u001f\u001a\u0004\u0018\u00010\u0019H\u0002J\u0010\u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020\u0017H\u0002J\u0010\u0010'\u001a\u00020(2\u0006\u0010)\u001a\u00020!H\u0002J\u0010\u0010*\u001a\u00020+2\u0006\u0010,\u001a\u00020$H\u0002J\u000e\u0010-\u001a\u00020\u000fH\u0096@¢\u0006\u0002\u0010\u0010J\u000e\u0010.\u001a\u00020\u000fH\u0096@¢\u0006\u0002\u0010\u0010J\u000e\u0010/\u001a\u000200H\u0096@¢\u0006\u0002\u0010\u0010J\u000e\u00101\u001a\u000202H\u0096@¢\u0006\u0002\u0010\u0010J.\u00103\u001a\u0002042\u0006\u00105\u001a\u0002062\u0006\u00107\u001a\u00020\u00192\u0006\u00108\u001a\u0002022\u0006\u00109\u001a\u00020\u000bH\u0096@¢\u0006\u0002\u0010:J\u001e\u0010;\u001a\u00020<2\u0006\u00105\u001a\u0002062\u0006\u00107\u001a\u00020\u0019H\u0096@¢\u0006\u0002\u0010=J\u0010\u0010>\u001a\u00020?2\u0006\u0010@\u001a\u00020\u000bH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u0006\u001a\u0004\u0018\u00010\u00078VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\u00020\u000b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\rR\u001a\u0010#\u001a\u00020$*\u0004\u0018\u00010\u00198BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b%\u0010&¨\u0006B"}, d2 = {"Lcom/lolaspeak/lolaspeak/services/paywall/PaywallService;", "Lcom/lolaspeak/lolaspeak/services/paywall/PaywallServiceInput;", "apiService", "Lcom/lolaspeak/lolaspeak/networking/NetworkApiService;", "<init>", "(Lcom/lolaspeak/lolaspeak/networking/NetworkApiService;)V", "currentPaywallInfo", "Lcom/lolaspeak/lolaspeak/services/paywall/model/PaywallInfo;", "getCurrentPaywallInfo", "()Lcom/lolaspeak/lolaspeak/services/paywall/model/PaywallInfo;", "countryCode", "", "getCountryCode", "()Ljava/lang/String;", "fetchCurrentPaywallInfo", "", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getGiftPromoList", "", "Lcom/lolaspeak/lolaspeak/networking/model/gift/GiftPromo;", "getPersonalOffers", "Lcom/lolaspeak/lolaspeak/networking/model/purchases/PersonalOffersData;", "getProductPackages", "Lcom/lolaspeak/lolaspeak/services/paywall/model/PaywallInfo$ProductPackageData;", "getPackage", "Lcom/revenuecat/purchases/Package;", "offeringIdentifier", "packageType", "Lcom/revenuecat/purchases/PackageType;", "getFreeTrialData", "Lcom/lolaspeak/lolaspeak/services/paywall/model/PaywallInfo$FreeTrialData;", "productPackage", "getPriceData", "Lcom/lolaspeak/lolaspeak/services/paywall/model/PaywallInfo$PriceData;", "products", "price", "", "getPrice", "(Lcom/revenuecat/purchases/Package;)F", "getDiscountData", "Lcom/lolaspeak/lolaspeak/services/paywall/model/PaywallInfo$DiscountData;", "priceData", "roundDiscount", "", "discount", "cancelPersonalOffer", "startWinbackTimer", "getSubscriptionData", "Lcom/lolaspeak/lolaspeak/services/paywall/model/SubscriptionData;", "notifyWasSubscribed", "", "purchaseSubscription", "Lcom/lolaspeak/lolaspeak/services/paywall/model/SubscriptionPurchaseResult;", "activity", "Landroid/app/Activity;", "aPackage", "notificationRequired", "paywallSessionId", "(Landroid/app/Activity;Lcom/revenuecat/purchases/Package;ZLjava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "purchaseConsumable", "Lcom/lolaspeak/lolaspeak/services/paywall/model/ConsumablePurchaseResult;", "(Landroid/app/Activity;Lcom/revenuecat/purchases/Package;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getPriceFormatter", "Ljava/text/NumberFormat;", "currentLanguage", "Companion", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class PaywallService implements PaywallServiceInput {
    private static final String BEST_OFFERING_TAG = "android-28-mar-2024-best";

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final String FREE_TRIAL_OFFERING_TAG = "android-20-dec-2023";
    private static final String GIFT_OFFERING_TAG = "gift_offering_feb_2025";
    private static final String SPECIAL_OFFERING_TAG = "android-25-dec-2023-special";
    private static final String WINBACK_OFFER_TAG = "winback_offer";
    private static PaywallInfo currentPaywallInfo;
    private final NetworkApiService apiService;

    public PaywallService(NetworkApiService apiService) {
        Intrinsics.checkNotNullParameter(apiService, "apiService");
        this.apiService = apiService;
    }

    @Override // com.lolaspeak.lolaspeak.services.paywall.PaywallServiceInput
    public PaywallInfo getCurrentPaywallInfo() {
        return currentPaywallInfo;
    }

    @Override // com.lolaspeak.lolaspeak.services.paywall.PaywallServiceInput
    public String getCountryCode() {
        String storefrontCountryCode = Purchases.INSTANCE.getSharedInstance().getStorefrontCountryCode();
        return storefrontCountryCode == null ? "" : storefrontCountryCode;
    }

    @Override // com.lolaspeak.lolaspeak.services.paywall.PaywallServiceInput
    public Object fetchCurrentPaywallInfo(Continuation<? super Unit> continuation) {
        Object coroutineScope = CoroutineScopeKt.coroutineScope(new PaywallService$fetchCurrentPaywallInfo$2(this, null), continuation);
        return coroutineScope == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? coroutineScope : Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0024  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object getGiftPromoList(kotlin.coroutines.Continuation<? super java.util.List<com.lolaspeak.lolaspeak.networking.model.gift.GiftPromo>> r5) {
        /*
            r4 = this;
            boolean r0 = r5 instanceof com.lolaspeak.lolaspeak.services.paywall.PaywallService$getGiftPromoList$1
            if (r0 == 0) goto L14
            r0 = r5
            com.lolaspeak.lolaspeak.services.paywall.PaywallService$getGiftPromoList$1 r0 = (com.lolaspeak.lolaspeak.services.paywall.PaywallService$getGiftPromoList$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r1 & r2
            if (r1 == 0) goto L14
            int r5 = r0.label
            int r5 = r5 - r2
            r0.label = r5
            goto L19
        L14:
            com.lolaspeak.lolaspeak.services.paywall.PaywallService$getGiftPromoList$1 r0 = new com.lolaspeak.lolaspeak.services.paywall.PaywallService$getGiftPromoList$1
            r0.<init>(r4, r5)
        L19:
            java.lang.Object r5 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L32
            if (r2 != r3) goto L2a
            kotlin.ResultKt.throwOnFailure(r5)     // Catch: java.lang.Exception -> L47
            goto L40
        L2a:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L32:
            kotlin.ResultKt.throwOnFailure(r5)
            com.lolaspeak.lolaspeak.networking.NetworkApiService r4 = r4.apiService     // Catch: java.lang.Exception -> L47
            r0.label = r3     // Catch: java.lang.Exception -> L47
            java.lang.Object r5 = r4.getGiftPromoList(r0)     // Catch: java.lang.Exception -> L47
            if (r5 != r1) goto L40
            return r1
        L40:
            com.lolaspeak.lolaspeak.networking.model.gift.GiftPromoListResponse r5 = (com.lolaspeak.lolaspeak.networking.model.gift.GiftPromoListResponse) r5     // Catch: java.lang.Exception -> L47
            java.util.List r4 = r5.getGiftPromoList()     // Catch: java.lang.Exception -> L47
            return r4
        L47:
            java.util.List r4 = kotlin.collections.CollectionsKt.emptyList()
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.services.paywall.PaywallService.getGiftPromoList(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0024  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object getPersonalOffers(kotlin.coroutines.Continuation<? super com.lolaspeak.lolaspeak.networking.model.purchases.PersonalOffersData> r5) {
        /*
            r4 = this;
            boolean r0 = r5 instanceof com.lolaspeak.lolaspeak.services.paywall.PaywallService$getPersonalOffers$1
            if (r0 == 0) goto L14
            r0 = r5
            com.lolaspeak.lolaspeak.services.paywall.PaywallService$getPersonalOffers$1 r0 = (com.lolaspeak.lolaspeak.services.paywall.PaywallService$getPersonalOffers$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r1 & r2
            if (r1 == 0) goto L14
            int r5 = r0.label
            int r5 = r5 - r2
            r0.label = r5
            goto L19
        L14:
            com.lolaspeak.lolaspeak.services.paywall.PaywallService$getPersonalOffers$1 r0 = new com.lolaspeak.lolaspeak.services.paywall.PaywallService$getPersonalOffers$1
            r0.<init>(r4, r5)
        L19:
            java.lang.Object r5 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L32
            if (r2 != r3) goto L2a
            kotlin.ResultKt.throwOnFailure(r5)     // Catch: java.lang.Exception -> L43
            goto L40
        L2a:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L32:
            kotlin.ResultKt.throwOnFailure(r5)
            com.lolaspeak.lolaspeak.networking.NetworkApiService r4 = r4.apiService     // Catch: java.lang.Exception -> L43
            r0.label = r3     // Catch: java.lang.Exception -> L43
            java.lang.Object r5 = r4.getPersonalOffers(r0)     // Catch: java.lang.Exception -> L43
            if (r5 != r1) goto L40
            return r1
        L40:
            com.lolaspeak.lolaspeak.networking.model.purchases.PersonalOffersData r5 = (com.lolaspeak.lolaspeak.networking.model.purchases.PersonalOffersData) r5     // Catch: java.lang.Exception -> L43
            return r5
        L43:
            r4 = 0
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.services.paywall.PaywallService.getPersonalOffers(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0067 A[Catch: Exception -> 0x00c5, LOOP:0: B:12:0x0061->B:14:0x0067, LOOP_END, TryCatch #0 {Exception -> 0x00c5, blocks: (B:10:0x002a, B:11:0x0048, B:12:0x0061, B:14:0x0067, B:16:0x007b, B:23:0x0039), top: B:7:0x0026 }] */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0036  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0028  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object getProductPackages(kotlin.coroutines.Continuation<? super com.lolaspeak.lolaspeak.services.paywall.model.PaywallInfo.ProductPackageData> r13) {
        /*
            r12 = this;
            java.lang.String r0 = "gift_offering_feb_2025"
            java.lang.String r1 = "android-20-dec-2023"
            boolean r2 = r13 instanceof com.lolaspeak.lolaspeak.services.paywall.PaywallService$getProductPackages$1
            if (r2 == 0) goto L18
            r2 = r13
            com.lolaspeak.lolaspeak.services.paywall.PaywallService$getProductPackages$1 r2 = (com.lolaspeak.lolaspeak.services.paywall.PaywallService$getProductPackages$1) r2
            int r3 = r2.label
            r4 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r3 & r4
            if (r3 == 0) goto L18
            int r13 = r2.label
            int r13 = r13 - r4
            r2.label = r13
            goto L1d
        L18:
            com.lolaspeak.lolaspeak.services.paywall.PaywallService$getProductPackages$1 r2 = new com.lolaspeak.lolaspeak.services.paywall.PaywallService$getProductPackages$1
            r2.<init>(r12, r13)
        L1d:
            java.lang.Object r13 = r2.result
            java.lang.Object r3 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r4 = r2.label
            r5 = 1
            if (r4 == 0) goto L36
            if (r4 != r5) goto L2e
            kotlin.ResultKt.throwOnFailure(r13)     // Catch: java.lang.Exception -> Lc5
            goto L48
        L2e:
            java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
            java.lang.String r13 = "call to 'resume' before 'invoke' with coroutine"
            r12.<init>(r13)
            throw r12
        L36:
            kotlin.ResultKt.throwOnFailure(r13)
            com.revenuecat.purchases.Purchases$Companion r13 = com.revenuecat.purchases.Purchases.INSTANCE     // Catch: java.lang.Exception -> Lc5
            com.revenuecat.purchases.Purchases r13 = r13.getSharedInstance()     // Catch: java.lang.Exception -> Lc5
            r2.label = r5     // Catch: java.lang.Exception -> Lc5
            java.lang.Object r13 = com.revenuecat.purchases.CoroutinesExtensionsCommonKt.awaitOfferings(r13, r2)     // Catch: java.lang.Exception -> Lc5
            if (r13 != r3) goto L48
            return r3
        L48:
            com.revenuecat.purchases.Offerings r13 = (com.revenuecat.purchases.Offerings) r13     // Catch: java.lang.Exception -> Lc5
            java.util.Map r13 = r13.getAll()     // Catch: java.lang.Exception -> Lc5
            java.util.ArrayList r2 = new java.util.ArrayList     // Catch: java.lang.Exception -> Lc5
            int r3 = r13.size()     // Catch: java.lang.Exception -> Lc5
            r2.<init>(r3)     // Catch: java.lang.Exception -> Lc5
            java.util.Collection r2 = (java.util.Collection) r2     // Catch: java.lang.Exception -> Lc5
            java.util.Set r13 = r13.entrySet()     // Catch: java.lang.Exception -> Lc5
            java.util.Iterator r13 = r13.iterator()     // Catch: java.lang.Exception -> Lc5
        L61:
            boolean r3 = r13.hasNext()     // Catch: java.lang.Exception -> Lc5
            if (r3 == 0) goto L7b
            java.lang.Object r3 = r13.next()     // Catch: java.lang.Exception -> Lc5
            java.util.Map$Entry r3 = (java.util.Map.Entry) r3     // Catch: java.lang.Exception -> Lc5
            java.lang.Object r3 = r3.getValue()     // Catch: java.lang.Exception -> Lc5
            com.revenuecat.purchases.Offering r3 = (com.revenuecat.purchases.Offering) r3     // Catch: java.lang.Exception -> Lc5
            java.util.List r3 = r3.getAvailablePackages()     // Catch: java.lang.Exception -> Lc5
            r2.add(r3)     // Catch: java.lang.Exception -> Lc5
            goto L61
        L7b:
            java.util.List r2 = (java.util.List) r2     // Catch: java.lang.Exception -> Lc5
            java.lang.Iterable r2 = (java.lang.Iterable) r2     // Catch: java.lang.Exception -> Lc5
            java.util.List r13 = kotlin.collections.CollectionsKt.flatten(r2)     // Catch: java.lang.Exception -> Lc5
            com.lolaspeak.lolaspeak.services.paywall.model.PaywallInfo$ProductPackageData r2 = new com.lolaspeak.lolaspeak.services.paywall.model.PaywallInfo$ProductPackageData     // Catch: java.lang.Exception -> Lc5
            com.revenuecat.purchases.PackageType r3 = com.revenuecat.purchases.PackageType.WEEKLY     // Catch: java.lang.Exception -> Lc5
            com.revenuecat.purchases.Package r3 = r12.getPackage(r13, r1, r3)     // Catch: java.lang.Exception -> Lc5
            com.revenuecat.purchases.PackageType r4 = com.revenuecat.purchases.PackageType.MONTHLY     // Catch: java.lang.Exception -> Lc5
            com.revenuecat.purchases.Package r4 = r12.getPackage(r13, r1, r4)     // Catch: java.lang.Exception -> Lc5
            com.revenuecat.purchases.PackageType r5 = com.revenuecat.purchases.PackageType.THREE_MONTH     // Catch: java.lang.Exception -> Lc5
            com.revenuecat.purchases.Package r5 = r12.getPackage(r13, r1, r5)     // Catch: java.lang.Exception -> Lc5
            com.revenuecat.purchases.PackageType r6 = com.revenuecat.purchases.PackageType.ANNUAL     // Catch: java.lang.Exception -> Lc5
            com.revenuecat.purchases.Package r6 = r12.getPackage(r13, r1, r6)     // Catch: java.lang.Exception -> Lc5
            java.lang.String r1 = "android-25-dec-2023-special"
            com.revenuecat.purchases.PackageType r7 = com.revenuecat.purchases.PackageType.ANNUAL     // Catch: java.lang.Exception -> Lc5
            com.revenuecat.purchases.Package r7 = r12.getPackage(r13, r1, r7)     // Catch: java.lang.Exception -> Lc5
            java.lang.String r1 = "android-28-mar-2024-best"
            com.revenuecat.purchases.PackageType r8 = com.revenuecat.purchases.PackageType.ANNUAL     // Catch: java.lang.Exception -> Lc5
            com.revenuecat.purchases.Package r8 = r12.getPackage(r13, r1, r8)     // Catch: java.lang.Exception -> Lc5
            java.lang.String r1 = "winback_offer"
            com.revenuecat.purchases.PackageType r9 = com.revenuecat.purchases.PackageType.THREE_MONTH     // Catch: java.lang.Exception -> Lc5
            com.revenuecat.purchases.Package r9 = r12.getPackage(r13, r1, r9)     // Catch: java.lang.Exception -> Lc5
            com.revenuecat.purchases.PackageType r1 = com.revenuecat.purchases.PackageType.ANNUAL     // Catch: java.lang.Exception -> Lc5
            com.revenuecat.purchases.Package r10 = r12.getPackage(r13, r0, r1)     // Catch: java.lang.Exception -> Lc5
            com.revenuecat.purchases.PackageType r1 = com.revenuecat.purchases.PackageType.THREE_MONTH     // Catch: java.lang.Exception -> Lc5
            com.revenuecat.purchases.Package r11 = r12.getPackage(r13, r0, r1)     // Catch: java.lang.Exception -> Lc5
            r2.<init>(r3, r4, r5, r6, r7, r8, r9, r10, r11)     // Catch: java.lang.Exception -> Lc5
            return r2
        Lc5:
            com.lolaspeak.lolaspeak.services.paywall.model.PaywallInfo$ProductPackageData r12 = new com.lolaspeak.lolaspeak.services.paywall.model.PaywallInfo$ProductPackageData
            r12.<init>()
            return r12
        */
        throw new UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.services.paywall.PaywallService.getProductPackages(kotlin.coroutines.Continuation):java.lang.Object");
    }

    private final Package getPackage(List<Package> list, String str, PackageType packageType) {
        Object obj;
        ArrayList arrayList = new ArrayList();
        for (Object obj2 : list) {
            if (Intrinsics.areEqual(((Package) obj2).getPresentedOfferingContext().getOfferingIdentifier(), str)) {
                arrayList.add(obj2);
            }
        }
        Iterator it = arrayList.iterator();
        while (true) {
            if (!it.hasNext()) {
                obj = null;
                break;
            }
            obj = it.next();
            if (((Package) obj).getPackageType() == packageType) {
                break;
            }
        }
        return (Package) obj;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final PaywallInfo.FreeTrialData getFreeTrialData(Package productPackage) {
        int i;
        Period billingPeriod;
        boolean z = false;
        if (productPackage != null) {
            String currencyCode = productPackage.getProduct().getPrice().getCurrencyCode();
            SubscriptionOptions subscriptionOptions = productPackage.getProduct().getSubscriptionOptions();
            SubscriptionOption freeTrial = subscriptionOptions != null ? subscriptionOptions.getFreeTrial() : null;
            if (freeTrial != null && !Intrinsics.areEqual(currencyCode, "INR")) {
                PricingPhase freePhase = freeTrial.getFreePhase();
                i = (freePhase == null || (billingPeriod = freePhase.getBillingPeriod()) == null) ? 0 : PeriodExtKt.getDays(billingPeriod);
                if (i > 0) {
                    z = true;
                }
                return new PaywallInfo.FreeTrialData(z, i);
            }
        }
        i = 0;
        return new PaywallInfo.FreeTrialData(z, i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final PaywallInfo.PriceData getPriceData(PaywallInfo.ProductPackageData products) {
        String str;
        StoreProduct product;
        Price price;
        float price2 = getPrice(products.getBaseWeeklyPackage());
        float price3 = getPrice(products.getBaseMonthlyPackage());
        float price4 = getPrice(products.getBaseThreeMonthPackage());
        float price5 = getPrice(products.getBaseAnnualPackage());
        float price6 = getPrice(products.getSpecialOfferPackage());
        float price7 = getPrice(products.getBestOfferPackage());
        float price8 = getPrice(products.getWinbackOfferPackage());
        float price9 = getPrice(products.getGiftAnnualPackage());
        float price10 = getPrice(products.getGiftThreeMonthPackage());
        Package baseAnnualPackage = products.getBaseAnnualPackage();
        if (baseAnnualPackage == null || (product = baseAnnualPackage.getProduct()) == null || (price = product.getPrice()) == null || (str = price.getCurrencyCode()) == null) {
            str = "";
        }
        return new PaywallInfo.PriceData(price2, price3, price4, price5, price6, price7, price8, price9, price10, str);
    }

    private final float getPrice(Package r1) {
        StoreProduct product;
        Price price;
        return ((r1 == null || (product = r1.getProduct()) == null || (price = product.getPrice()) == null) ? 0L : price.getAmountMicros()) / 1000000.0f;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final PaywallInfo.DiscountData getDiscountData(PaywallInfo.PriceData priceData) {
        return new PaywallInfo.DiscountData(priceData.getBaseAnnualPrice() == 0.0f ? 0 : roundDiscount((1 - (priceData.getSpecialOfferPrice() / priceData.getBaseAnnualPrice())) * 100), priceData.getBaseAnnualPrice() == 0.0f ? 0 : roundDiscount((1 - (priceData.getBestOfferPrice() / priceData.getBaseAnnualPrice())) * 100), priceData.getBaseMonthlyPrice() != 0.0f ? roundDiscount((1 - ((priceData.getWinbackOfferPrice() / priceData.getBaseMonthlyPrice()) / 3.0f)) * 100) : 0);
    }

    private final int roundDiscount(float discount) {
        if (discount >= 30.0f) {
            return (MathKt.roundToInt(discount) / 5) * 5;
        }
        if (discount >= 27.0f) {
            return 27;
        }
        if (discount >= 25.0f) {
            return 25;
        }
        if (discount >= 22.0f) {
            return 22;
        }
        if (discount >= 20.0f) {
            return 20;
        }
        if (discount >= 17.0f) {
            return 17;
        }
        if (discount >= 15.0f) {
            return 15;
        }
        if (discount >= 12.0f) {
            return 12;
        }
        if (discount >= 10.0f) {
            return 10;
        }
        return discount >= 7.0f ? 7 : 5;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(10:0|1|(2:3|(7:5|6|7|(1:(1:10)(2:16|17))(3:18|19|(1:21))|11|12|13))|24|6|7|(0)(0)|11|12|13) */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0040, code lost:
    
        r4 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0041, code lost:
    
        r4.printStackTrace();
     */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0024  */
    @Override // com.lolaspeak.lolaspeak.services.paywall.PaywallServiceInput
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object cancelPersonalOffer(kotlin.coroutines.Continuation<? super kotlin.Unit> r5) {
        /*
            r4 = this;
            boolean r0 = r5 instanceof com.lolaspeak.lolaspeak.services.paywall.PaywallService$cancelPersonalOffer$1
            if (r0 == 0) goto L14
            r0 = r5
            com.lolaspeak.lolaspeak.services.paywall.PaywallService$cancelPersonalOffer$1 r0 = (com.lolaspeak.lolaspeak.services.paywall.PaywallService$cancelPersonalOffer$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r1 & r2
            if (r1 == 0) goto L14
            int r5 = r0.label
            int r5 = r5 - r2
            r0.label = r5
            goto L19
        L14:
            com.lolaspeak.lolaspeak.services.paywall.PaywallService$cancelPersonalOffer$1 r0 = new com.lolaspeak.lolaspeak.services.paywall.PaywallService$cancelPersonalOffer$1
            r0.<init>(r4, r5)
        L19:
            java.lang.Object r5 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L32
            if (r2 != r3) goto L2a
            kotlin.ResultKt.throwOnFailure(r5)     // Catch: java.lang.Exception -> L40
            goto L44
        L2a:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L32:
            kotlin.ResultKt.throwOnFailure(r5)
            com.lolaspeak.lolaspeak.networking.NetworkApiService r4 = r4.apiService     // Catch: java.lang.Exception -> L40
            r0.label = r3     // Catch: java.lang.Exception -> L40
            java.lang.Object r4 = r4.cancelPersonalOffer(r0)     // Catch: java.lang.Exception -> L40
            if (r4 != r1) goto L44
            return r1
        L40:
            r4 = move-exception
            r4.printStackTrace()
        L44:
            kotlin.Unit r4 = kotlin.Unit.INSTANCE
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.services.paywall.PaywallService.cancelPersonalOffer(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Can't wrap try/catch for region: R(10:0|1|(2:3|(7:5|6|7|(1:(1:10)(2:16|17))(3:18|19|(1:21))|11|12|13))|24|6|7|(0)(0)|11|12|13) */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0040, code lost:
    
        r4 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0041, code lost:
    
        r4.printStackTrace();
     */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0024  */
    @Override // com.lolaspeak.lolaspeak.services.paywall.PaywallServiceInput
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object startWinbackTimer(kotlin.coroutines.Continuation<? super kotlin.Unit> r5) {
        /*
            r4 = this;
            boolean r0 = r5 instanceof com.lolaspeak.lolaspeak.services.paywall.PaywallService$startWinbackTimer$1
            if (r0 == 0) goto L14
            r0 = r5
            com.lolaspeak.lolaspeak.services.paywall.PaywallService$startWinbackTimer$1 r0 = (com.lolaspeak.lolaspeak.services.paywall.PaywallService$startWinbackTimer$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r1 & r2
            if (r1 == 0) goto L14
            int r5 = r0.label
            int r5 = r5 - r2
            r0.label = r5
            goto L19
        L14:
            com.lolaspeak.lolaspeak.services.paywall.PaywallService$startWinbackTimer$1 r0 = new com.lolaspeak.lolaspeak.services.paywall.PaywallService$startWinbackTimer$1
            r0.<init>(r4, r5)
        L19:
            java.lang.Object r5 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L32
            if (r2 != r3) goto L2a
            kotlin.ResultKt.throwOnFailure(r5)     // Catch: java.lang.Exception -> L40
            goto L44
        L2a:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L32:
            kotlin.ResultKt.throwOnFailure(r5)
            com.lolaspeak.lolaspeak.networking.NetworkApiService r4 = r4.apiService     // Catch: java.lang.Exception -> L40
            r0.label = r3     // Catch: java.lang.Exception -> L40
            java.lang.Object r4 = r4.startWinbackTimer(r0)     // Catch: java.lang.Exception -> L40
            if (r4 != r1) goto L44
            return r1
        L40:
            r4 = move-exception
            r4.printStackTrace()
        L44:
            kotlin.Unit r4 = kotlin.Unit.INSTANCE
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.services.paywall.PaywallService.startWinbackTimer(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0024  */
    @Override // com.lolaspeak.lolaspeak.services.paywall.PaywallServiceInput
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object getSubscriptionData(kotlin.coroutines.Continuation<? super com.lolaspeak.lolaspeak.services.paywall.model.SubscriptionData> r5) {
        /*
            r4 = this;
            boolean r0 = r5 instanceof com.lolaspeak.lolaspeak.services.paywall.PaywallService$getSubscriptionData$1
            if (r0 == 0) goto L14
            r0 = r5
            com.lolaspeak.lolaspeak.services.paywall.PaywallService$getSubscriptionData$1 r0 = (com.lolaspeak.lolaspeak.services.paywall.PaywallService$getSubscriptionData$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r1 & r2
            if (r1 == 0) goto L14
            int r5 = r0.label
            int r5 = r5 - r2
            r0.label = r5
            goto L19
        L14:
            com.lolaspeak.lolaspeak.services.paywall.PaywallService$getSubscriptionData$1 r0 = new com.lolaspeak.lolaspeak.services.paywall.PaywallService$getSubscriptionData$1
            r0.<init>(r4, r5)
        L19:
            java.lang.Object r5 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L32
            if (r2 != r3) goto L2a
            kotlin.ResultKt.throwOnFailure(r5)     // Catch: java.lang.Exception -> L56
            goto L40
        L2a:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L32:
            kotlin.ResultKt.throwOnFailure(r5)
            com.lolaspeak.lolaspeak.networking.NetworkApiService r4 = r4.apiService     // Catch: java.lang.Exception -> L56
            r0.label = r3     // Catch: java.lang.Exception -> L56
            java.lang.Object r5 = r4.isSubscribed(r0)     // Catch: java.lang.Exception -> L56
            if (r5 != r1) goto L40
            return r1
        L40:
            com.lolaspeak.lolaspeak.networking.model.purchases.SubscriptionInfoData r5 = (com.lolaspeak.lolaspeak.networking.model.purchases.SubscriptionInfoData) r5     // Catch: java.lang.Exception -> L56
            com.lolaspeak.lolaspeak.services.paywall.model.SubscriptionData r4 = new com.lolaspeak.lolaspeak.services.paywall.model.SubscriptionData     // Catch: java.lang.Exception -> L56
            boolean r0 = r5.isSubscribed()     // Catch: java.lang.Exception -> L56
            com.lolaspeak.lolaspeak.services.paywall.model.SubscriptionSource$Companion r1 = com.lolaspeak.lolaspeak.services.paywall.model.SubscriptionSource.INSTANCE     // Catch: java.lang.Exception -> L56
            java.lang.String r5 = r5.getSubscriptionSource()     // Catch: java.lang.Exception -> L56
            com.lolaspeak.lolaspeak.services.paywall.model.SubscriptionSource r5 = r1.parse(r5)     // Catch: java.lang.Exception -> L56
            r4.<init>(r0, r5)     // Catch: java.lang.Exception -> L56
            return r4
        L56:
            com.lolaspeak.lolaspeak.services.paywall.model.SubscriptionData r4 = new com.lolaspeak.lolaspeak.services.paywall.model.SubscriptionData
            r4.<init>()
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.services.paywall.PaywallService.getSubscriptionData(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Can't wrap try/catch for region: R(10:0|1|(2:3|(7:5|6|7|(1:(1:10)(2:16|17))(3:18|19|(1:21))|11|12|13))|23|6|7|(0)(0)|11|12|13) */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0047, code lost:
    
        r4 = false;
     */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0024  */
    @Override // com.lolaspeak.lolaspeak.services.paywall.PaywallServiceInput
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object notifyWasSubscribed(kotlin.coroutines.Continuation<? super java.lang.Boolean> r5) {
        /*
            r4 = this;
            boolean r0 = r5 instanceof com.lolaspeak.lolaspeak.services.paywall.PaywallService$notifyWasSubscribed$1
            if (r0 == 0) goto L14
            r0 = r5
            com.lolaspeak.lolaspeak.services.paywall.PaywallService$notifyWasSubscribed$1 r0 = (com.lolaspeak.lolaspeak.services.paywall.PaywallService$notifyWasSubscribed$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r1 & r2
            if (r1 == 0) goto L14
            int r5 = r0.label
            int r5 = r5 - r2
            r0.label = r5
            goto L19
        L14:
            com.lolaspeak.lolaspeak.services.paywall.PaywallService$notifyWasSubscribed$1 r0 = new com.lolaspeak.lolaspeak.services.paywall.PaywallService$notifyWasSubscribed$1
            r0.<init>(r4, r5)
        L19:
            java.lang.Object r5 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L32
            if (r2 != r3) goto L2a
            kotlin.ResultKt.throwOnFailure(r5)     // Catch: java.lang.Exception -> L47
            goto L40
        L2a:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L32:
            kotlin.ResultKt.throwOnFailure(r5)
            com.lolaspeak.lolaspeak.networking.NetworkApiService r4 = r4.apiService     // Catch: java.lang.Exception -> L47
            r0.label = r3     // Catch: java.lang.Exception -> L47
            java.lang.Object r5 = r4.notifyWasSubscribed(r0)     // Catch: java.lang.Exception -> L47
            if (r5 != r1) goto L40
            return r1
        L40:
            com.lolaspeak.lolaspeak.networking.model.purchases.SubscriptionInfoData r5 = (com.lolaspeak.lolaspeak.networking.model.purchases.SubscriptionInfoData) r5     // Catch: java.lang.Exception -> L47
            boolean r4 = r5.isSubscribed()     // Catch: java.lang.Exception -> L47
            goto L48
        L47:
            r4 = 0
        L48:
            java.lang.Boolean r4 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r4)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.services.paywall.PaywallService.notifyWasSubscribed(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0041  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0025  */
    @Override // com.lolaspeak.lolaspeak.services.paywall.PaywallServiceInput
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object purchaseSubscription(android.app.Activity r7, com.revenuecat.purchases.Package r8, boolean r9, java.lang.String r10, kotlin.coroutines.Continuation<? super com.lolaspeak.lolaspeak.services.paywall.model.SubscriptionPurchaseResult> r11) {
        /*
            r6 = this;
            boolean r0 = r11 instanceof com.lolaspeak.lolaspeak.services.paywall.PaywallService$purchaseSubscription$1
            if (r0 == 0) goto L14
            r0 = r11
            com.lolaspeak.lolaspeak.services.paywall.PaywallService$purchaseSubscription$1 r0 = (com.lolaspeak.lolaspeak.services.paywall.PaywallService$purchaseSubscription$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r1 & r2
            if (r1 == 0) goto L14
            int r6 = r0.label
            int r6 = r6 - r2
            r0.label = r6
            goto L19
        L14:
            com.lolaspeak.lolaspeak.services.paywall.PaywallService$purchaseSubscription$1 r0 = new com.lolaspeak.lolaspeak.services.paywall.PaywallService$purchaseSubscription$1
            r0.<init>(r6, r11)
        L19:
            java.lang.Object r6 = r0.result
            java.lang.Object r11 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r0.label
            r2 = 1
            r3 = 0
            if (r1 == 0) goto L41
            if (r1 != r2) goto L39
            boolean r7 = r0.Z$0
            java.lang.Object r7 = r0.L$2
            java.lang.String r7 = (java.lang.String) r7
            java.lang.Object r7 = r0.L$1
            com.revenuecat.purchases.Package r7 = (com.revenuecat.purchases.Package) r7
            java.lang.Object r7 = r0.L$0
            android.app.Activity r7 = (android.app.Activity) r7
            kotlin.ResultKt.throwOnFailure(r6)     // Catch: java.lang.Exception -> Lb0 com.revenuecat.purchases.PurchasesTransactionException -> Lb6
            goto L97
        L39:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L41:
            kotlin.ResultKt.throwOnFailure(r6)
            com.revenuecat.purchases.Purchases$Companion r6 = com.revenuecat.purchases.Purchases.INSTANCE     // Catch: java.lang.Exception -> Lb0 com.revenuecat.purchases.PurchasesTransactionException -> Lb6
            com.revenuecat.purchases.Purchases r6 = r6.getSharedInstance()     // Catch: java.lang.Exception -> Lb0 com.revenuecat.purchases.PurchasesTransactionException -> Lb6
            r1 = 2
            kotlin.Pair[] r1 = new kotlin.Pair[r1]     // Catch: java.lang.Exception -> Lb0 com.revenuecat.purchases.PurchasesTransactionException -> Lb6
            java.lang.String r4 = "notification_required"
            if (r9 == 0) goto L54
            java.lang.String r5 = "1"
            goto L56
        L54:
            java.lang.String r5 = "0"
        L56:
            kotlin.Pair r4 = kotlin.TuplesKt.to(r4, r5)     // Catch: java.lang.Exception -> Lb0 com.revenuecat.purchases.PurchasesTransactionException -> Lb6
            r1[r3] = r4     // Catch: java.lang.Exception -> Lb0 com.revenuecat.purchases.PurchasesTransactionException -> Lb6
            java.lang.String r4 = "paywall_session_id"
            kotlin.Pair r4 = kotlin.TuplesKt.to(r4, r10)     // Catch: java.lang.Exception -> Lb0 com.revenuecat.purchases.PurchasesTransactionException -> Lb6
            r1[r2] = r4     // Catch: java.lang.Exception -> Lb0 com.revenuecat.purchases.PurchasesTransactionException -> Lb6
            java.util.Map r1 = kotlin.collections.MapsKt.mapOf(r1)     // Catch: java.lang.Exception -> Lb0 com.revenuecat.purchases.PurchasesTransactionException -> Lb6
            r6.setAttributes(r1)     // Catch: java.lang.Exception -> Lb0 com.revenuecat.purchases.PurchasesTransactionException -> Lb6
            com.revenuecat.purchases.Purchases$Companion r6 = com.revenuecat.purchases.Purchases.INSTANCE     // Catch: java.lang.Exception -> Lb0 com.revenuecat.purchases.PurchasesTransactionException -> Lb6
            com.revenuecat.purchases.Purchases r6 = r6.getSharedInstance()     // Catch: java.lang.Exception -> Lb0 com.revenuecat.purchases.PurchasesTransactionException -> Lb6
            com.revenuecat.purchases.PurchaseParams$Builder r1 = new com.revenuecat.purchases.PurchaseParams$Builder     // Catch: java.lang.Exception -> Lb0 com.revenuecat.purchases.PurchasesTransactionException -> Lb6
            r1.<init>(r7, r8)     // Catch: java.lang.Exception -> Lb0 com.revenuecat.purchases.PurchasesTransactionException -> Lb6
            com.revenuecat.purchases.PurchaseParams r1 = r1.build()     // Catch: java.lang.Exception -> Lb0 com.revenuecat.purchases.PurchasesTransactionException -> Lb6
            java.lang.Object r7 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r7)     // Catch: java.lang.Exception -> Lb0 com.revenuecat.purchases.PurchasesTransactionException -> Lb6
            r0.L$0 = r7     // Catch: java.lang.Exception -> Lb0 com.revenuecat.purchases.PurchasesTransactionException -> Lb6
            java.lang.Object r7 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r8)     // Catch: java.lang.Exception -> Lb0 com.revenuecat.purchases.PurchasesTransactionException -> Lb6
            r0.L$1 = r7     // Catch: java.lang.Exception -> Lb0 com.revenuecat.purchases.PurchasesTransactionException -> Lb6
            java.lang.Object r7 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r10)     // Catch: java.lang.Exception -> Lb0 com.revenuecat.purchases.PurchasesTransactionException -> Lb6
            r0.L$2 = r7     // Catch: java.lang.Exception -> Lb0 com.revenuecat.purchases.PurchasesTransactionException -> Lb6
            r0.Z$0 = r9     // Catch: java.lang.Exception -> Lb0 com.revenuecat.purchases.PurchasesTransactionException -> Lb6
            r0.label = r2     // Catch: java.lang.Exception -> Lb0 com.revenuecat.purchases.PurchasesTransactionException -> Lb6
            java.lang.Object r6 = com.revenuecat.purchases.CoroutinesExtensionsCommonKt.awaitPurchase(r6, r1, r0)     // Catch: java.lang.Exception -> Lb0 com.revenuecat.purchases.PurchasesTransactionException -> Lb6
            if (r6 != r11) goto L97
            return r11
        L97:
            com.revenuecat.purchases.PurchaseResult r6 = (com.revenuecat.purchases.PurchaseResult) r6     // Catch: java.lang.Exception -> Lb0 com.revenuecat.purchases.PurchasesTransactionException -> Lb6
            com.revenuecat.purchases.CustomerInfo r6 = r6.getCustomerInfo()     // Catch: java.lang.Exception -> Lb0 com.revenuecat.purchases.PurchasesTransactionException -> Lb6
            com.revenuecat.purchases.EntitlementInfos r6 = r6.getEntitlements()     // Catch: java.lang.Exception -> Lb0 com.revenuecat.purchases.PurchasesTransactionException -> Lb6
            java.util.Map r6 = r6.getActive()     // Catch: java.lang.Exception -> Lb0 com.revenuecat.purchases.PurchasesTransactionException -> Lb6
            boolean r6 = r6.isEmpty()     // Catch: java.lang.Exception -> Lb0 com.revenuecat.purchases.PurchasesTransactionException -> Lb6
            r6 = r6 ^ r2
            com.lolaspeak.lolaspeak.services.paywall.model.SubscriptionPurchaseResult r7 = new com.lolaspeak.lolaspeak.services.paywall.model.SubscriptionPurchaseResult     // Catch: java.lang.Exception -> Lb0 com.revenuecat.purchases.PurchasesTransactionException -> Lb6
            r7.<init>(r6, r3)     // Catch: java.lang.Exception -> Lb0 com.revenuecat.purchases.PurchasesTransactionException -> Lb6
            return r7
        Lb0:
            com.lolaspeak.lolaspeak.services.paywall.model.SubscriptionPurchaseResult r6 = new com.lolaspeak.lolaspeak.services.paywall.model.SubscriptionPurchaseResult
            r6.<init>(r3, r3)
            goto Lc1
        Lb6:
            r6 = move-exception
            com.lolaspeak.lolaspeak.services.paywall.model.SubscriptionPurchaseResult r7 = new com.lolaspeak.lolaspeak.services.paywall.model.SubscriptionPurchaseResult
            boolean r6 = r6.getUserCancelled()
            r7.<init>(r3, r6)
            r6 = r7
        Lc1:
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.services.paywall.PaywallService.purchaseSubscription(android.app.Activity, com.revenuecat.purchases.Package, boolean, java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x003c  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0026  */
    @Override // com.lolaspeak.lolaspeak.services.paywall.PaywallServiceInput
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object purchaseConsumable(android.app.Activity r6, com.revenuecat.purchases.Package r7, kotlin.coroutines.Continuation<? super com.lolaspeak.lolaspeak.services.paywall.model.ConsumablePurchaseResult> r8) {
        /*
            r5 = this;
            boolean r0 = r8 instanceof com.lolaspeak.lolaspeak.services.paywall.PaywallService$purchaseConsumable$1
            if (r0 == 0) goto L14
            r0 = r8
            com.lolaspeak.lolaspeak.services.paywall.PaywallService$purchaseConsumable$1 r0 = (com.lolaspeak.lolaspeak.services.paywall.PaywallService$purchaseConsumable$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r1 & r2
            if (r1 == 0) goto L14
            int r5 = r0.label
            int r5 = r5 - r2
            r0.label = r5
            goto L19
        L14:
            com.lolaspeak.lolaspeak.services.paywall.PaywallService$purchaseConsumable$1 r0 = new com.lolaspeak.lolaspeak.services.paywall.PaywallService$purchaseConsumable$1
            r0.<init>(r5, r8)
        L19:
            java.lang.Object r5 = r0.result
            java.lang.Object r8 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r0.label
            r2 = 0
            r3 = 1
            r4 = 0
            if (r1 == 0) goto L3c
            if (r1 != r3) goto L34
            java.lang.Object r6 = r0.L$1
            com.revenuecat.purchases.Package r6 = (com.revenuecat.purchases.Package) r6
            java.lang.Object r6 = r0.L$0
            android.app.Activity r6 = (android.app.Activity) r6
            kotlin.ResultKt.throwOnFailure(r5)     // Catch: java.lang.Exception -> L8a com.revenuecat.purchases.PurchasesTransactionException -> L90
            goto L63
        L34:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L3c:
            kotlin.ResultKt.throwOnFailure(r5)
            com.revenuecat.purchases.Purchases$Companion r5 = com.revenuecat.purchases.Purchases.INSTANCE     // Catch: java.lang.Exception -> L8a com.revenuecat.purchases.PurchasesTransactionException -> L90
            com.revenuecat.purchases.Purchases r5 = r5.getSharedInstance()     // Catch: java.lang.Exception -> L8a com.revenuecat.purchases.PurchasesTransactionException -> L90
            com.revenuecat.purchases.PurchaseParams$Builder r1 = new com.revenuecat.purchases.PurchaseParams$Builder     // Catch: java.lang.Exception -> L8a com.revenuecat.purchases.PurchasesTransactionException -> L90
            r1.<init>(r6, r7)     // Catch: java.lang.Exception -> L8a com.revenuecat.purchases.PurchasesTransactionException -> L90
            com.revenuecat.purchases.PurchaseParams r1 = r1.build()     // Catch: java.lang.Exception -> L8a com.revenuecat.purchases.PurchasesTransactionException -> L90
            java.lang.Object r6 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r6)     // Catch: java.lang.Exception -> L8a com.revenuecat.purchases.PurchasesTransactionException -> L90
            r0.L$0 = r6     // Catch: java.lang.Exception -> L8a com.revenuecat.purchases.PurchasesTransactionException -> L90
            java.lang.Object r6 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r7)     // Catch: java.lang.Exception -> L8a com.revenuecat.purchases.PurchasesTransactionException -> L90
            r0.L$1 = r6     // Catch: java.lang.Exception -> L8a com.revenuecat.purchases.PurchasesTransactionException -> L90
            r0.label = r3     // Catch: java.lang.Exception -> L8a com.revenuecat.purchases.PurchasesTransactionException -> L90
            java.lang.Object r5 = com.revenuecat.purchases.CoroutinesExtensionsCommonKt.awaitPurchase(r5, r1, r0)     // Catch: java.lang.Exception -> L8a com.revenuecat.purchases.PurchasesTransactionException -> L90
            if (r5 != r8) goto L63
            return r8
        L63:
            com.revenuecat.purchases.PurchaseResult r5 = (com.revenuecat.purchases.PurchaseResult) r5     // Catch: java.lang.Exception -> L8a com.revenuecat.purchases.PurchasesTransactionException -> L90
            com.revenuecat.purchases.models.StoreTransaction r6 = r5.getStoreTransaction()     // Catch: java.lang.Exception -> L8a com.revenuecat.purchases.PurchasesTransactionException -> L90
            java.lang.String r6 = r6.getOrderId()     // Catch: java.lang.Exception -> L8a com.revenuecat.purchases.PurchasesTransactionException -> L90
            java.lang.CharSequence r6 = (java.lang.CharSequence) r6     // Catch: java.lang.Exception -> L8a com.revenuecat.purchases.PurchasesTransactionException -> L90
            if (r6 == 0) goto L7a
            int r6 = r6.length()     // Catch: java.lang.Exception -> L8a com.revenuecat.purchases.PurchasesTransactionException -> L90
            if (r6 != 0) goto L78
            goto L7a
        L78:
            r6 = r4
            goto L7b
        L7a:
            r6 = r3
        L7b:
            r6 = r6 ^ r3
            com.lolaspeak.lolaspeak.services.paywall.model.ConsumablePurchaseResult r7 = new com.lolaspeak.lolaspeak.services.paywall.model.ConsumablePurchaseResult     // Catch: java.lang.Exception -> L8a com.revenuecat.purchases.PurchasesTransactionException -> L90
            com.revenuecat.purchases.models.StoreTransaction r5 = r5.getStoreTransaction()     // Catch: java.lang.Exception -> L8a com.revenuecat.purchases.PurchasesTransactionException -> L90
            java.lang.String r5 = r5.getOrderId()     // Catch: java.lang.Exception -> L8a com.revenuecat.purchases.PurchasesTransactionException -> L90
            r7.<init>(r6, r5, r4)     // Catch: java.lang.Exception -> L8a com.revenuecat.purchases.PurchasesTransactionException -> L90
            return r7
        L8a:
            com.lolaspeak.lolaspeak.services.paywall.model.ConsumablePurchaseResult r5 = new com.lolaspeak.lolaspeak.services.paywall.model.ConsumablePurchaseResult
            r5.<init>(r4, r2, r4)
            goto L9b
        L90:
            r5 = move-exception
            com.lolaspeak.lolaspeak.services.paywall.model.ConsumablePurchaseResult r6 = new com.lolaspeak.lolaspeak.services.paywall.model.ConsumablePurchaseResult
            boolean r5 = r5.getUserCancelled()
            r6.<init>(r4, r2, r5)
            r5 = r6
        L9b:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.services.paywall.PaywallService.purchaseConsumable(android.app.Activity, com.revenuecat.purchases.Package, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // com.lolaspeak.lolaspeak.services.paywall.PaywallServiceInput
    public NumberFormat getPriceFormatter(String currentLanguage) {
        NumberFormat currencyInstance;
        Intrinsics.checkNotNullParameter(currentLanguage, "currentLanguage");
        if (Intrinsics.areEqual(currentLanguage, "ar")) {
            currencyInstance = NumberFormat.getCurrencyInstance(new Locale(UserLanguageHelper.ENG_LANG_CODE));
        } else {
            currencyInstance = NumberFormat.getCurrencyInstance();
        }
        currencyInstance.setMinimumFractionDigits(2);
        currencyInstance.setMaximumFractionDigits(2);
        try {
            if (getCurrentPaywallInfo() != null) {
                PaywallInfo currentPaywallInfo2 = getCurrentPaywallInfo();
                Intrinsics.checkNotNull(currentPaywallInfo2);
                currencyInstance.setCurrency(Currency.getInstance(currentPaywallInfo2.getPrices().getCurrencyCode()));
            }
        } catch (Exception unused) {
        }
        Intrinsics.checkNotNull(currencyInstance);
        return currencyInstance;
    }

    /* compiled from: PaywallService.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u0010\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/lolaspeak/lolaspeak/services/paywall/PaywallService$Companion;", "", "<init>", "()V", "FREE_TRIAL_OFFERING_TAG", "", "SPECIAL_OFFERING_TAG", "BEST_OFFERING_TAG", "WINBACK_OFFER_TAG", "GIFT_OFFERING_TAG", "currentPaywallInfo", "Lcom/lolaspeak/lolaspeak/services/paywall/model/PaywallInfo;", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }
}
