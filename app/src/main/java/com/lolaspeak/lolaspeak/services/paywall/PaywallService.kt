package com.lolaspeak.lolaspeak.services.paywall

import com.google.firebase.analytics.FirebaseAnalytics
import com.google.firebase.remoteconfig.RemoteConfigConstants
import com.lolaspeak.lolaspeak.extensions.PeriodExtKt
import com.lolaspeak.lolaspeak.modules.languages.helpers.UserLanguageHelper
import com.lolaspeak.lolaspeak.networking.NetworkApiService
import com.lolaspeak.lolaspeak.services.paywall.model.PaywallInfo
import com.revenuecat.purchases.Package
import com.revenuecat.purchases.PackageType
import com.revenuecat.purchases.Purchases
import com.revenuecat.purchases.models.Period
import com.revenuecat.purchases.models.Price
import com.revenuecat.purchases.models.PricingPhase
import com.revenuecat.purchases.models.StoreProduct
import com.revenuecat.purchases.models.SubscriptionOption
import com.revenuecat.purchases.models.SubscriptionOptions
import java.text.NumberFormat
import java.util.ArrayList
import java.util.Currency
import java.util.Iterator
import java.util.List
import java.util.Locale
import kotlin.Unit
import kotlin.coroutines.Continuation
import kotlin.math.MathKt
import kotlinx.coroutines.CoroutineScopeKt
class PaywallService : PaywallServiceInput {
    private var k: ,
    override suspend fun getGiftPromoList(r5: Continuation<List<GiftPromo>>): Any {
        /*
        r4 = this
        val r0: Boolean = r5 instanceof com.lolaspeak.lolaspeak.services.paywall.PaywallService$getGiftPromoList$1
        if (r0 == 0) goto L14
        r0 = r5
        val r0: PaywallService$getGiftPromoList$1 = (com.lolaspeak.lolaspeak.services.paywall.PaywallService$getGiftPromoList$1) r0
        val r1: Int = r0.label
        r2 = -2147483648(0xffffffff80000000, float:-0.0)
        r1 = r1 & r2
        if (r1 == 0) goto L14
        val r5: Int = r0.label
        val r5: Int = r5 - r2
        r0.label = r5
        goto L19
        L14:
        val r0: PaywallService$getGiftPromoList$1 = com.lolaspeak.lolaspeak.services.paywall.PaywallService$getGiftPromoList$1
        r0.<init>(r4, r5)
        L19:
        val r5: Any = r0.result
        val r1: Any = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
        val r2: Int = r0.label
        r3 = 1
        if (r2 == 0) goto L32
        if (r2 != r3) goto L2a
        kotlin.ResultKt.throwOnFailure(r5)     // Catch: java.lang.Exception -> L47
        goto L40
        L2a:
        val r4: IllegalStateException = java.lang.IllegalStateException
        val r5: String = "call to 'resume' before 'invoke' with coroutine"
        r4.<init>(r5)
        throw r4
        L32:
        kotlin.ResultKt.throwOnFailure(r5)
        val r4: NetworkApiService = r4.apiService     // Catch: java.lang.Exception -> L47
        r0.label = r3     // Catch: java.lang.Exception -> L47
        val r5: Any = r4.getGiftPromoList(r0)     // Catch: java.lang.Exception -> L47
        if (r5 != r1) goto L40
        return r1
        L40:
        val r5: GiftPromoListResponse = (com.lolaspeak.lolaspeak.networking.model.gift.GiftPromoListResponse) r5     // Catch: java.lang.Exception -> L47
        val r4: List = r5.getGiftPromoList()     // Catch: java.lang.Exception -> L47
        return r4
        L47:
        val r4: List = kotlin.collections.emptyList()
        return r4
        */
        throw UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.services.paywall.PaywallService.getGiftPromoList(kotlin.coroutines.Continuation):java.lang.Object")
    }
    override suspend fun getPersonalOffers(): Any {
        /*
        r4 = this
        val r0: Boolean = r5 instanceof com.lolaspeak.lolaspeak.services.paywall.PaywallService$getPersonalOffers$1
        if (r0 == 0) goto L14
        r0 = r5
        val r0: PaywallService$getPersonalOffers$1 = (com.lolaspeak.lolaspeak.services.paywall.PaywallService$getPersonalOffers$1) r0
        val r1: Int = r0.label
        r2 = -2147483648(0xffffffff80000000, float:-0.0)
        r1 = r1 & r2
        if (r1 == 0) goto L14
        val r5: Int = r0.label
        val r5: Int = r5 - r2
        r0.label = r5
        goto L19
        L14:
        val r0: PaywallService$getPersonalOffers$1 = com.lolaspeak.lolaspeak.services.paywall.PaywallService$getPersonalOffers$1
        r0.<init>(r4, r5)
        L19:
        val r5: Any = r0.result
        val r1: Any = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
        val r2: Int = r0.label
        r3 = 1
        if (r2 == 0) goto L32
        if (r2 != r3) goto L2a
        kotlin.ResultKt.throwOnFailure(r5)     // Catch: java.lang.Exception -> L43
        goto L40
        L2a:
        val r4: IllegalStateException = java.lang.IllegalStateException
        val r5: String = "call to 'resume' before 'invoke' with coroutine"
        r4.<init>(r5)
        throw r4
        L32:
        kotlin.ResultKt.throwOnFailure(r5)
        val r4: NetworkApiService = r4.apiService     // Catch: java.lang.Exception -> L43
        r0.label = r3     // Catch: java.lang.Exception -> L43
        val r5: Any = r4.getPersonalOffers(r0)     // Catch: java.lang.Exception -> L43
        if (r5 != r1) goto L40
        return r1
        L40:
        val r5: PersonalOffersData = (com.lolaspeak.lolaspeak.networking.model.purchases.PersonalOffersData) r5     // Catch: java.lang.Exception -> L43
        return r5
        L43:
        r4 = 0
        return r4
        */
        throw UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.services.paywall.PaywallService.getPersonalOffers(kotlin.coroutines.Continuation):java.lang.Object")
    }
    override suspend fun getProductPackages(): Any {
        /*
        r12 = this
        val r0: String = "gift_offering_feb_2025"
        val r1: String = "android-20-dec-2023"
        val r2: Boolean = r13 instanceof com.lolaspeak.lolaspeak.services.paywall.PaywallService$getProductPackages$1
        if (r2 == 0) goto L18
        r2 = r13
        val r2: PaywallService$getProductPackages$1 = (com.lolaspeak.lolaspeak.services.paywall.PaywallService$getProductPackages$1) r2
        val r3: Int = r2.label
        r4 = -2147483648(0xffffffff80000000, float:-0.0)
        r3 = r3 & r4
        if (r3 == 0) goto L18
        val r13: Int = r2.label
        val r13: Int = r13 - r4
        r2.label = r13
        goto L1d
        L18:
        val r2: PaywallService$getProductPackages$1 = com.lolaspeak.lolaspeak.services.paywall.PaywallService$getProductPackages$1
        r2.<init>(r12, r13)
        L1d:
        val r13: Any = r2.result
        val r3: Any = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
        val r4: Int = r2.label
        r5 = 1
        if (r4 == 0) goto L36
        if (r4 != r5) goto L2e
        kotlin.ResultKt.throwOnFailure(r13)     // Catch: java.lang.Exception -> Lc5
        goto L48
        L2e:
        val r12: IllegalStateException = java.lang.IllegalStateException
        val r13: String = "call to 'resume' before 'invoke' with coroutine"
        r12.<init>(r13)
        throw r12
        L36:
        kotlin.ResultKt.throwOnFailure(r13)
        val r13: Purchases$Companion = com.revenuecat.purchases.Purchases.INSTANCE     // Catch: java.lang.Exception -> Lc5
        val r13: Purchases = r13.getSharedInstance()     // Catch: java.lang.Exception -> Lc5
        r2.label = r5     // Catch: java.lang.Exception -> Lc5
        val r13: Any = com.revenuecat.purchases.CoroutinesExtensionsCommonKt.awaitOfferings(r13, r2)     // Catch: java.lang.Exception -> Lc5
        if (r13 != r3) goto L48
        return r3
        L48:
        val r13: Offerings = (com.revenuecat.purchases.Offerings) r13     // Catch: java.lang.Exception -> Lc5
        val r13: Map = r13.getAll()     // Catch: java.lang.Exception -> Lc5
        val r2: ArrayList = java.util.ArrayList     // Catch: java.lang.Exception -> Lc5
        val r3: Int = r13.size()     // Catch: java.lang.Exception -> Lc5
        r2.<init>(r3)     // Catch: java.lang.Exception -> Lc5
        val r2: Collection = (java.util.Collection) r2     // Catch: java.lang.Exception -> Lc5
        val r13: Set = r13.entrySet()     // Catch: java.lang.Exception -> Lc5
        val r13: Iterator = r13.iterator()     // Catch: java.lang.Exception -> Lc5
        L61:
        val r3: Boolean = r13.hasNext()     // Catch: java.lang.Exception -> Lc5
        if (r3 == 0) goto L7b
        val r3: Any = r13.next()     // Catch: java.lang.Exception -> Lc5
        val r3: Map$Entry = (java.util.Map.Entry) r3     // Catch: java.lang.Exception -> Lc5
        val r3: Any = r3.getValue()     // Catch: java.lang.Exception -> Lc5
        val r3: Offering = (com.revenuecat.purchases.Offering) r3     // Catch: java.lang.Exception -> Lc5
        val r3: List = r3.getAvailablePackages()     // Catch: java.lang.Exception -> Lc5
        r2.add(r3)     // Catch: java.lang.Exception -> Lc5
        goto L61
        L7b:
        val r2: List = (java.util.List) r2     // Catch: java.lang.Exception -> Lc5
        val r2: Iterable = (java.lang.Iterable) r2     // Catch: java.lang.Exception -> Lc5
        val r13: List = kotlin.collections.flatten(r2)     // Catch: java.lang.Exception -> Lc5
        val r2: PaywallInfo$ProductPackageData = com.lolaspeak.lolaspeak.services.paywall.model.PaywallInfo$ProductPackageData     // Catch: java.lang.Exception -> Lc5
        val r3: PackageType = com.revenuecat.purchases.PackageType.WEEKLY     // Catch: java.lang.Exception -> Lc5
        val r3: Package = r12.getPackage(r13, r1, r3)     // Catch: java.lang.Exception -> Lc5
        val r4: PackageType = com.revenuecat.purchases.PackageType.MONTHLY     // Catch: java.lang.Exception -> Lc5
        val r4: Package = r12.getPackage(r13, r1, r4)     // Catch: java.lang.Exception -> Lc5
        val r5: PackageType = com.revenuecat.purchases.PackageType.THREE_MONTH     // Catch: java.lang.Exception -> Lc5
        val r5: Package = r12.getPackage(r13, r1, r5)     // Catch: java.lang.Exception -> Lc5
        val r6: PackageType = com.revenuecat.purchases.PackageType.ANNUAL     // Catch: java.lang.Exception -> Lc5
        val r6: Package = r12.getPackage(r13, r1, r6)     // Catch: java.lang.Exception -> Lc5
        val r1: String = "android-25-dec-2023-special"
        val r7: PackageType = com.revenuecat.purchases.PackageType.ANNUAL     // Catch: java.lang.Exception -> Lc5
        val r7: Package = r12.getPackage(r13, r1, r7)     // Catch: java.lang.Exception -> Lc5
        val r1: String = "android-28-mar-2024-best"
        val r8: PackageType = com.revenuecat.purchases.PackageType.ANNUAL     // Catch: java.lang.Exception -> Lc5
        val r8: Package = r12.getPackage(r13, r1, r8)     // Catch: java.lang.Exception -> Lc5
        val r1: String = "winback_offer"
        val r9: PackageType = com.revenuecat.purchases.PackageType.THREE_MONTH     // Catch: java.lang.Exception -> Lc5
        val r9: Package = r12.getPackage(r13, r1, r9)     // Catch: java.lang.Exception -> Lc5
        val r1: PackageType = com.revenuecat.purchases.PackageType.ANNUAL     // Catch: java.lang.Exception -> Lc5
        val r10: Package = r12.getPackage(r13, r0, r1)     // Catch: java.lang.Exception -> Lc5
        val r1: PackageType = com.revenuecat.purchases.PackageType.THREE_MONTH     // Catch: java.lang.Exception -> Lc5
        val r11: Package = r12.getPackage(r13, r0, r1)     // Catch: java.lang.Exception -> Lc5
        r2.<init>(r3, r4, r5, r6, r7, r8, r9, r10, r11)     // Catch: java.lang.Exception -> Lc5
        return r2
        Lc5:
        val r12: PaywallInfo$ProductPackageData = com.lolaspeak.lolaspeak.services.paywall.model.PaywallInfo$ProductPackageData
        r12.<init>()
        return r12
        */
        throw UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.services.paywall.PaywallService.getProductPackages(kotlin.coroutines.Continuation):java.lang.Object")
    }
    fun getPackage(list: List<Package>, str: String, packageType: PackageType): Package {
        Object obj
        val arrayList: ArrayList = ArrayList()
        for (Object obj2 : list) {
        if (Intrinsics.areEqual(((Package) obj2).getPresentedOfferingContext().getOfferingIdentifier(), str)) {
        arrayList.add(obj2)
        val it: Iterator = arrayList.iterator()
        while (true) {
        if (!it.hasNext()) {
        obj = null
        break
        obj = it.next()
        if (((Package) obj).getPackageType() == packageType) {
        break
        return (Package) obj
    }
    fun getFreeTrialData(productPackage: Package): FreeTrialData {
        int i
        Period billingPeriod
        val z: Boolean = false
        if (productPackage != null) {
        val currencyCode: String = productPackage.getProduct().getPrice().getCurrencyCode()
        val subscriptionOptions: SubscriptionOptions = productPackage.getProduct().getSubscriptionOptions()
        val freeTrial: SubscriptionOption = subscriptionOptions != null ? subscriptionOptions.getFreeTrial() : null
        if (freeTrial != null && !Intrinsics.areEqual(currencyCode, "INR")) {
        val freePhase: PricingPhase = freeTrial.getFreePhase()
        i = (freePhase == null || (billingPeriod = freePhase.getBillingPeriod()) == null) ? 0 : PeriodExtKt.getDays(billingPeriod)
        if (i > 0) {
        z = true
        return PaywallInfo.FreeTrialData(z, i)
        i = 0
        return PaywallInfo.FreeTrialData(z, i)
    }
    fun getPriceData(products: ProductPackageData): PriceData {
        String str
        StoreProduct product
        Price price
        val price2: Float = getPrice(products.getBaseWeeklyPackage())
        val price3: Float = getPrice(products.getBaseMonthlyPackage())
        val price4: Float = getPrice(products.getBaseThreeMonthPackage())
        val price5: Float = getPrice(products.getBaseAnnualPackage())
        val price6: Float = getPrice(products.getSpecialOfferPackage())
        val price7: Float = getPrice(products.getBestOfferPackage())
        val price8: Float = getPrice(products.getWinbackOfferPackage())
        val price9: Float = getPrice(products.getGiftAnnualPackage())
        val price10: Float = getPrice(products.getGiftThreeMonthPackage())
        val baseAnnualPackage: Package = products.getBaseAnnualPackage()
        if (baseAnnualPackage == null || (product = baseAnnualPackage.getProduct()) == null || (price = product.getPrice()) == null || (str = price.getCurrencyCode()) == null) {
        str = ""
        return PaywallInfo.PriceData(price2, price3, price4, price5, price6, price7, price8, price9, price10, str)
    }
    fun getPrice(r1: Package): Float {
        StoreProduct product
        Price price
        return ((r1 == null || (product = r1.getProduct()) == null || (price = product.getPrice()) == null) ? 0L : price.getAmountMicros()) / 1000000.0f
    }
    fun getDiscountData(priceData: PriceData): DiscountData {
        return PaywallInfo.DiscountData(priceData.getBaseAnnualPrice() == 0.0f ? 0 : roundDiscount((1 - (priceData.getSpecialOfferPrice() / priceData.getBaseAnnualPrice())) * 100), priceData.getBaseAnnualPrice() == 0.0f ? 0 : roundDiscount((1 - (priceData.getBestOfferPrice() / priceData.getBaseAnnualPrice())) * 100), priceData.getBaseMonthlyPrice() != 0.0f ? roundDiscount((1 - ((priceData.getWinbackOfferPrice() / priceData.getBaseMonthlyPrice()) / 3.0f)) * 100) : 0)
    }
    fun roundDiscount(discount: Float): Int {
        if (discount >= 30.0f) {
        return (MathKt.roundToInt(discount) / 5) * 5
        if (discount >= 27.0f) {
        return 27
        if (discount >= 25.0f) {
        return 25
        if (discount >= 22.0f) {
        return 22
        if (discount >= 20.0f) {
        return 20
        if (discount >= 17.0f) {
        return 17
        if (discount >= 15.0f) {
        return 15
        if (discount >= 12.0f) {
        return 12
        if (discount >= 10.0f) {
        return 10
        return discount >= 7.0f ? 7 : 5
    }
    override suspend fun cancelPersonalOffer(): Any {
        /*
        r4 = this
        val r0: Boolean = r5 instanceof com.lolaspeak.lolaspeak.services.paywall.PaywallService$cancelPersonalOffer$1
        if (r0 == 0) goto L14
        r0 = r5
        val r0: PaywallService$cancelPersonalOffer$1 = (com.lolaspeak.lolaspeak.services.paywall.PaywallService$cancelPersonalOffer$1) r0
        val r1: Int = r0.label
        r2 = -2147483648(0xffffffff80000000, float:-0.0)
        r1 = r1 & r2
        if (r1 == 0) goto L14
        val r5: Int = r0.label
        val r5: Int = r5 - r2
        r0.label = r5
        goto L19
        L14:
        val r0: PaywallService$cancelPersonalOffer$1 = com.lolaspeak.lolaspeak.services.paywall.PaywallService$cancelPersonalOffer$1
        r0.<init>(r4, r5)
        L19:
        val r5: Any = r0.result
        val r1: Any = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
        val r2: Int = r0.label
        r3 = 1
        if (r2 == 0) goto L32
        if (r2 != r3) goto L2a
        kotlin.ResultKt.throwOnFailure(r5)     // Catch: java.lang.Exception -> L40
        goto L44
        L2a:
        val r4: IllegalStateException = java.lang.IllegalStateException
        val r5: String = "call to 'resume' before 'invoke' with coroutine"
        r4.<init>(r5)
        throw r4
        L32:
        kotlin.ResultKt.throwOnFailure(r5)
        val r4: NetworkApiService = r4.apiService     // Catch: java.lang.Exception -> L40
        r0.label = r3     // Catch: java.lang.Exception -> L40
        val r4: Any = r4.cancelPersonalOffer(r0)     // Catch: java.lang.Exception -> L40
        if (r4 != r1) goto L44
        return r1
        L40:
        r4 = move-exception
        r4.printStackTrace()
        L44:
        val r4: Unit = kotlin.Unit
        return r4
        */
        throw UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.services.paywall.PaywallService.cancelPersonalOffer(kotlin.coroutines.Continuation):java.lang.Object")
    }
    override suspend fun startWinbackTimer(): Any {
        /*
        r4 = this
        val r0: Boolean = r5 instanceof com.lolaspeak.lolaspeak.services.paywall.PaywallService$startWinbackTimer$1
        if (r0 == 0) goto L14
        r0 = r5
        val r0: PaywallService$startWinbackTimer$1 = (com.lolaspeak.lolaspeak.services.paywall.PaywallService$startWinbackTimer$1) r0
        val r1: Int = r0.label
        r2 = -2147483648(0xffffffff80000000, float:-0.0)
        r1 = r1 & r2
        if (r1 == 0) goto L14
        val r5: Int = r0.label
        val r5: Int = r5 - r2
        r0.label = r5
        goto L19
        L14:
        val r0: PaywallService$startWinbackTimer$1 = com.lolaspeak.lolaspeak.services.paywall.PaywallService$startWinbackTimer$1
        r0.<init>(r4, r5)
        L19:
        val r5: Any = r0.result
        val r1: Any = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
        val r2: Int = r0.label
        r3 = 1
        if (r2 == 0) goto L32
        if (r2 != r3) goto L2a
        kotlin.ResultKt.throwOnFailure(r5)     // Catch: java.lang.Exception -> L40
        goto L44
        L2a:
        val r4: IllegalStateException = java.lang.IllegalStateException
        val r5: String = "call to 'resume' before 'invoke' with coroutine"
        r4.<init>(r5)
        throw r4
        L32:
        kotlin.ResultKt.throwOnFailure(r5)
        val r4: NetworkApiService = r4.apiService     // Catch: java.lang.Exception -> L40
        r0.label = r3     // Catch: java.lang.Exception -> L40
        val r4: Any = r4.startWinbackTimer(r0)     // Catch: java.lang.Exception -> L40
        if (r4 != r1) goto L44
        return r1
        L40:
        r4 = move-exception
        r4.printStackTrace()
        L44:
        val r4: Unit = kotlin.Unit
        return r4
        */
        throw UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.services.paywall.PaywallService.startWinbackTimer(kotlin.coroutines.Continuation):java.lang.Object")
    }
    override suspend fun getSubscriptionData(): Any {
        /*
        r4 = this
        val r0: Boolean = r5 instanceof com.lolaspeak.lolaspeak.services.paywall.PaywallService$getSubscriptionData$1
        if (r0 == 0) goto L14
        r0 = r5
        val r0: PaywallService$getSubscriptionData$1 = (com.lolaspeak.lolaspeak.services.paywall.PaywallService$getSubscriptionData$1) r0
        val r1: Int = r0.label
        r2 = -2147483648(0xffffffff80000000, float:-0.0)
        r1 = r1 & r2
        if (r1 == 0) goto L14
        val r5: Int = r0.label
        val r5: Int = r5 - r2
        r0.label = r5
        goto L19
        L14:
        val r0: PaywallService$getSubscriptionData$1 = com.lolaspeak.lolaspeak.services.paywall.PaywallService$getSubscriptionData$1
        r0.<init>(r4, r5)
        L19:
        val r5: Any = r0.result
        val r1: Any = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
        val r2: Int = r0.label
        r3 = 1
        if (r2 == 0) goto L32
        if (r2 != r3) goto L2a
        kotlin.ResultKt.throwOnFailure(r5)     // Catch: java.lang.Exception -> L56
        goto L40
        L2a:
        val r4: IllegalStateException = java.lang.IllegalStateException
        val r5: String = "call to 'resume' before 'invoke' with coroutine"
        r4.<init>(r5)
        throw r4
        L32:
        kotlin.ResultKt.throwOnFailure(r5)
        val r4: NetworkApiService = r4.apiService     // Catch: java.lang.Exception -> L56
        r0.label = r3     // Catch: java.lang.Exception -> L56
        val r5: Any = r4.isSubscribed(r0)     // Catch: java.lang.Exception -> L56
        if (r5 != r1) goto L40
        return r1
        L40:
        val r5: SubscriptionInfoData = (com.lolaspeak.lolaspeak.networking.model.purchases.SubscriptionInfoData) r5     // Catch: java.lang.Exception -> L56
        val r4: SubscriptionData = com.lolaspeak.lolaspeak.services.paywall.model.SubscriptionData     // Catch: java.lang.Exception -> L56
        val r0: Boolean = r5.isSubscribed()     // Catch: java.lang.Exception -> L56
        val r1: SubscriptionSource$Companion = com.lolaspeak.lolaspeak.services.paywall.model.SubscriptionSource.INSTANCE     // Catch: java.lang.Exception -> L56
        val r5: String = r5.getSubscriptionSource()     // Catch: java.lang.Exception -> L56
        val r5: SubscriptionSource = r1.parse(r5)     // Catch: java.lang.Exception -> L56
        r4.<init>(r0, r5)     // Catch: java.lang.Exception -> L56
        return r4
        L56:
        val r4: SubscriptionData = com.lolaspeak.lolaspeak.services.paywall.model.SubscriptionData
        r4.<init>()
        return r4
        */
        throw UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.services.paywall.PaywallService.getSubscriptionData(kotlin.coroutines.Continuation):java.lang.Object")
    }
    override suspend fun notifyWasSubscribed(): Any {
        /*
        r4 = this
        val r0: Boolean = r5 instanceof com.lolaspeak.lolaspeak.services.paywall.PaywallService$notifyWasSubscribed$1
        if (r0 == 0) goto L14
        r0 = r5
        val r0: PaywallService$notifyWasSubscribed$1 = (com.lolaspeak.lolaspeak.services.paywall.PaywallService$notifyWasSubscribed$1) r0
        val r1: Int = r0.label
        r2 = -2147483648(0xffffffff80000000, float:-0.0)
        r1 = r1 & r2
        if (r1 == 0) goto L14
        val r5: Int = r0.label
        val r5: Int = r5 - r2
        r0.label = r5
        goto L19
        L14:
        val r0: PaywallService$notifyWasSubscribed$1 = com.lolaspeak.lolaspeak.services.paywall.PaywallService$notifyWasSubscribed$1
        r0.<init>(r4, r5)
        L19:
        val r5: Any = r0.result
        val r1: Any = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
        val r2: Int = r0.label
        r3 = 1
        if (r2 == 0) goto L32
        if (r2 != r3) goto L2a
        kotlin.ResultKt.throwOnFailure(r5)     // Catch: java.lang.Exception -> L47
        goto L40
        L2a:
        val r4: IllegalStateException = java.lang.IllegalStateException
        val r5: String = "call to 'resume' before 'invoke' with coroutine"
        r4.<init>(r5)
        throw r4
        L32:
        kotlin.ResultKt.throwOnFailure(r5)
        val r4: NetworkApiService = r4.apiService     // Catch: java.lang.Exception -> L47
        r0.label = r3     // Catch: java.lang.Exception -> L47
        val r5: Any = r4.notifyWasSubscribed(r0)     // Catch: java.lang.Exception -> L47
        if (r5 != r1) goto L40
        return r1
        L40:
        val r5: SubscriptionInfoData = (com.lolaspeak.lolaspeak.networking.model.purchases.SubscriptionInfoData) r5     // Catch: java.lang.Exception -> L47
        val r4: Boolean = r5.isSubscribed()     // Catch: java.lang.Exception -> L47
        goto L48
        L47:
        r4 = 0
        L48:
        val r4: Boolean = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r4)
        return r4
        */
        throw UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.services.paywall.PaywallService.notifyWasSubscribed(kotlin.coroutines.Continuation):java.lang.Object")
    }
    override suspend fun purchaseSubscription(r7: Activity, r8: Package, r9: Boolean, r10: String): Any {
        /*
        r6 = this
        val r0: Boolean = r11 instanceof com.lolaspeak.lolaspeak.services.paywall.PaywallService$purchaseSubscription$1
        if (r0 == 0) goto L14
        r0 = r11
        val r0: PaywallService$purchaseSubscription$1 = (com.lolaspeak.lolaspeak.services.paywall.PaywallService$purchaseSubscription$1) r0
        val r1: Int = r0.label
        r2 = -2147483648(0xffffffff80000000, float:-0.0)
        r1 = r1 & r2
        if (r1 == 0) goto L14
        val r6: Int = r0.label
        val r6: Int = r6 - r2
        r0.label = r6
        goto L19
        L14:
        val r0: PaywallService$purchaseSubscription$1 = com.lolaspeak.lolaspeak.services.paywall.PaywallService$purchaseSubscription$1
        r0.<init>(r6, r11)
        L19:
        val r6: Any = r0.result
        val r11: Any = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
        val r1: Int = r0.label
        r2 = 1
        r3 = 0
        if (r1 == 0) goto L41
        if (r1 != r2) goto L39
        val r7: Boolean = r0.Z$0
        val r7: Any = r0.L$2
        val r7: String = (java.lang.String) r7
        val r7: Any = r0.L$1
        val r7: Package = (com.revenuecat.purchases.Package) r7
        val r7: Any = r0.L$0
        val r7: Activity = (android.app.Activity) r7
        kotlin.ResultKt.throwOnFailure(r6)     // Catch: java.lang.Exception -> Lb0 com.revenuecat.purchases.PurchasesTransactionException -> Lb6
        goto L97
        L39:
        val r6: IllegalStateException = java.lang.IllegalStateException
        val r7: String = "call to 'resume' before 'invoke' with coroutine"
        r6.<init>(r7)
        throw r6
        L41:
        kotlin.ResultKt.throwOnFailure(r6)
        val r6: Purchases$Companion = com.revenuecat.purchases.Purchases.INSTANCE     // Catch: java.lang.Exception -> Lb0 com.revenuecat.purchases.PurchasesTransactionException -> Lb6
        val r6: Purchases = r6.getSharedInstance()     // Catch: java.lang.Exception -> Lb0 com.revenuecat.purchases.PurchasesTransactionException -> Lb6
        r1 = 2
        val r1: Array<Pair> = kotlin.Pair[r1]     // Catch: java.lang.Exception -> Lb0 com.revenuecat.purchases.PurchasesTransactionException -> Lb6
        val r4: String = "notification_required"
        if (r9 == 0) goto L54
        val r5: String = "1"
        goto L56
        L54:
        val r5: String = "0"
        L56:
        val r4: Pair = kotlin.TuplesKt.to(r4, r5)     // Catch: java.lang.Exception -> Lb0 com.revenuecat.purchases.PurchasesTransactionException -> Lb6
        r1[r3] = r4     // Catch: java.lang.Exception -> Lb0 com.revenuecat.purchases.PurchasesTransactionException -> Lb6
        val r4: String = "paywall_session_id"
        val r4: Pair = kotlin.TuplesKt.to(r4, r10)     // Catch: java.lang.Exception -> Lb0 com.revenuecat.purchases.PurchasesTransactionException -> Lb6
        r1[r2] = r4     // Catch: java.lang.Exception -> Lb0 com.revenuecat.purchases.PurchasesTransactionException -> Lb6
        val r1: Map = kotlin.collections.mapOf(r1)     // Catch: java.lang.Exception -> Lb0 com.revenuecat.purchases.PurchasesTransactionException -> Lb6
        r6.setAttributes(r1)     // Catch: java.lang.Exception -> Lb0 com.revenuecat.purchases.PurchasesTransactionException -> Lb6
        val r6: Purchases$Companion = com.revenuecat.purchases.Purchases.INSTANCE     // Catch: java.lang.Exception -> Lb0 com.revenuecat.purchases.PurchasesTransactionException -> Lb6
        val r6: Purchases = r6.getSharedInstance()     // Catch: java.lang.Exception -> Lb0 com.revenuecat.purchases.PurchasesTransactionException -> Lb6
        val r1: PurchaseParams$Builder = com.revenuecat.purchases.PurchaseParams$Builder     // Catch: java.lang.Exception -> Lb0 com.revenuecat.purchases.PurchasesTransactionException -> Lb6
        r1.<init>(r7, r8)     // Catch: java.lang.Exception -> Lb0 com.revenuecat.purchases.PurchasesTransactionException -> Lb6
        val r1: PurchaseParams = r1.build()     // Catch: java.lang.Exception -> Lb0 com.revenuecat.purchases.PurchasesTransactionException -> Lb6
        val r7: Any = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r7)     // Catch: java.lang.Exception -> Lb0 com.revenuecat.purchases.PurchasesTransactionException -> Lb6
        r0.L$0 = r7     // Catch: java.lang.Exception -> Lb0 com.revenuecat.purchases.PurchasesTransactionException -> Lb6
        val r7: Any = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r8)     // Catch: java.lang.Exception -> Lb0 com.revenuecat.purchases.PurchasesTransactionException -> Lb6
        r0.L$1 = r7     // Catch: java.lang.Exception -> Lb0 com.revenuecat.purchases.PurchasesTransactionException -> Lb6
        val r7: Any = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r10)     // Catch: java.lang.Exception -> Lb0 com.revenuecat.purchases.PurchasesTransactionException -> Lb6
        r0.L$2 = r7     // Catch: java.lang.Exception -> Lb0 com.revenuecat.purchases.PurchasesTransactionException -> Lb6
        r0.Z$0 = r9     // Catch: java.lang.Exception -> Lb0 com.revenuecat.purchases.PurchasesTransactionException -> Lb6
        r0.label = r2     // Catch: java.lang.Exception -> Lb0 com.revenuecat.purchases.PurchasesTransactionException -> Lb6
        val r6: Any = com.revenuecat.purchases.CoroutinesExtensionsCommonKt.awaitPurchase(r6, r1, r0)     // Catch: java.lang.Exception -> Lb0 com.revenuecat.purchases.PurchasesTransactionException -> Lb6
        if (r6 != r11) goto L97
        return r11
        L97:
        val r6: PurchaseResult = (com.revenuecat.purchases.PurchaseResult) r6     // Catch: java.lang.Exception -> Lb0 com.revenuecat.purchases.PurchasesTransactionException -> Lb6
        val r6: CustomerInfo = r6.getCustomerInfo()     // Catch: java.lang.Exception -> Lb0 com.revenuecat.purchases.PurchasesTransactionException -> Lb6
        val r6: EntitlementInfos = r6.getEntitlements()     // Catch: java.lang.Exception -> Lb0 com.revenuecat.purchases.PurchasesTransactionException -> Lb6
        val r6: Map = r6.getActive()     // Catch: java.lang.Exception -> Lb0 com.revenuecat.purchases.PurchasesTransactionException -> Lb6
        val r6: Boolean = r6.isEmpty()     // Catch: java.lang.Exception -> Lb0 com.revenuecat.purchases.PurchasesTransactionException -> Lb6
        r6 = r6 ^ r2
        val r7: SubscriptionPurchaseResult = com.lolaspeak.lolaspeak.services.paywall.model.SubscriptionPurchaseResult     // Catch: java.lang.Exception -> Lb0 com.revenuecat.purchases.PurchasesTransactionException -> Lb6
        r7.<init>(r6, r3)     // Catch: java.lang.Exception -> Lb0 com.revenuecat.purchases.PurchasesTransactionException -> Lb6
        return r7
        Lb0:
        val r6: SubscriptionPurchaseResult = com.lolaspeak.lolaspeak.services.paywall.model.SubscriptionPurchaseResult
        r6.<init>(r3, r3)
        goto Lc1
        Lb6:
        r6 = move-exception
        val r7: SubscriptionPurchaseResult = com.lolaspeak.lolaspeak.services.paywall.model.SubscriptionPurchaseResult
        val r6: Boolean = r6.getUserCancelled()
        r7.<init>(r3, r6)
        r6 = r7
        Lc1:
        return r6
        */
        throw UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.services.paywall.PaywallService.purchaseSubscription(android.app.Activity, com.revenuecat.purchases.Package, boolean, java.lang.String, kotlin.coroutines.Continuation):java.lang.Object")
    }
    override suspend fun purchaseConsumable(r6: Activity, r7: Package): Any {
        /*
        r5 = this
        val r0: Boolean = r8 instanceof com.lolaspeak.lolaspeak.services.paywall.PaywallService$purchaseConsumable$1
        if (r0 == 0) goto L14
        r0 = r8
        val r0: PaywallService$purchaseConsumable$1 = (com.lolaspeak.lolaspeak.services.paywall.PaywallService$purchaseConsumable$1) r0
        val r1: Int = r0.label
        r2 = -2147483648(0xffffffff80000000, float:-0.0)
        r1 = r1 & r2
        if (r1 == 0) goto L14
        val r5: Int = r0.label
        val r5: Int = r5 - r2
        r0.label = r5
        goto L19
        L14:
        val r0: PaywallService$purchaseConsumable$1 = com.lolaspeak.lolaspeak.services.paywall.PaywallService$purchaseConsumable$1
        r0.<init>(r5, r8)
        L19:
        val r5: Any = r0.result
        val r8: Any = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
        val r1: Int = r0.label
        r2 = 0
        r3 = 1
        r4 = 0
        if (r1 == 0) goto L3c
        if (r1 != r3) goto L34
        val r6: Any = r0.L$1
        val r6: Package = (com.revenuecat.purchases.Package) r6
        val r6: Any = r0.L$0
        val r6: Activity = (android.app.Activity) r6
        kotlin.ResultKt.throwOnFailure(r5)     // Catch: java.lang.Exception -> L8a com.revenuecat.purchases.PurchasesTransactionException -> L90
        goto L63
        L34:
        val r5: IllegalStateException = java.lang.IllegalStateException
        val r6: String = "call to 'resume' before 'invoke' with coroutine"
        r5.<init>(r6)
        throw r5
        L3c:
        kotlin.ResultKt.throwOnFailure(r5)
        val r5: Purchases$Companion = com.revenuecat.purchases.Purchases.INSTANCE     // Catch: java.lang.Exception -> L8a com.revenuecat.purchases.PurchasesTransactionException -> L90
        val r5: Purchases = r5.getSharedInstance()     // Catch: java.lang.Exception -> L8a com.revenuecat.purchases.PurchasesTransactionException -> L90
        val r1: PurchaseParams$Builder = com.revenuecat.purchases.PurchaseParams$Builder     // Catch: java.lang.Exception -> L8a com.revenuecat.purchases.PurchasesTransactionException -> L90
        r1.<init>(r6, r7)     // Catch: java.lang.Exception -> L8a com.revenuecat.purchases.PurchasesTransactionException -> L90
        val r1: PurchaseParams = r1.build()     // Catch: java.lang.Exception -> L8a com.revenuecat.purchases.PurchasesTransactionException -> L90
        val r6: Any = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r6)     // Catch: java.lang.Exception -> L8a com.revenuecat.purchases.PurchasesTransactionException -> L90
        r0.L$0 = r6     // Catch: java.lang.Exception -> L8a com.revenuecat.purchases.PurchasesTransactionException -> L90
        val r6: Any = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r7)     // Catch: java.lang.Exception -> L8a com.revenuecat.purchases.PurchasesTransactionException -> L90
        r0.L$1 = r6     // Catch: java.lang.Exception -> L8a com.revenuecat.purchases.PurchasesTransactionException -> L90
        r0.label = r3     // Catch: java.lang.Exception -> L8a com.revenuecat.purchases.PurchasesTransactionException -> L90
        val r5: Any = com.revenuecat.purchases.CoroutinesExtensionsCommonKt.awaitPurchase(r5, r1, r0)     // Catch: java.lang.Exception -> L8a com.revenuecat.purchases.PurchasesTransactionException -> L90
        if (r5 != r8) goto L63
        return r8
        L63:
        val r5: PurchaseResult = (com.revenuecat.purchases.PurchaseResult) r5     // Catch: java.lang.Exception -> L8a com.revenuecat.purchases.PurchasesTransactionException -> L90
        val r6: StoreTransaction = r5.getStoreTransaction()     // Catch: java.lang.Exception -> L8a com.revenuecat.purchases.PurchasesTransactionException -> L90
        val r6: String = r6.getOrderId()     // Catch: java.lang.Exception -> L8a com.revenuecat.purchases.PurchasesTransactionException -> L90
        val r6: CharSequence = (java.lang.CharSequence) r6     // Catch: java.lang.Exception -> L8a com.revenuecat.purchases.PurchasesTransactionException -> L90
        if (r6 == 0) goto L7a
        val r6: Int = r6.length()     // Catch: java.lang.Exception -> L8a com.revenuecat.purchases.PurchasesTransactionException -> L90
        if (r6 != 0) goto L78
        goto L7a
        L78:
        r6 = r4
        goto L7b
        L7a:
        r6 = r3
        L7b:
        r6 = r6 ^ r3
        val r7: ConsumablePurchaseResult = com.lolaspeak.lolaspeak.services.paywall.model.ConsumablePurchaseResult     // Catch: java.lang.Exception -> L8a com.revenuecat.purchases.PurchasesTransactionException -> L90
        val r5: StoreTransaction = r5.getStoreTransaction()     // Catch: java.lang.Exception -> L8a com.revenuecat.purchases.PurchasesTransactionException -> L90
        val r5: String = r5.getOrderId()     // Catch: java.lang.Exception -> L8a com.revenuecat.purchases.PurchasesTransactionException -> L90
        r7.<init>(r6, r5, r4)     // Catch: java.lang.Exception -> L8a com.revenuecat.purchases.PurchasesTransactionException -> L90
        return r7
        L8a:
        val r5: ConsumablePurchaseResult = com.lolaspeak.lolaspeak.services.paywall.model.ConsumablePurchaseResult
        r5.<init>(r4, r2, r4)
        goto L9b
        L90:
        r5 = move-exception
        val r6: ConsumablePurchaseResult = com.lolaspeak.lolaspeak.services.paywall.model.ConsumablePurchaseResult
        val r5: Boolean = r5.getUserCancelled()
        r6.<init>(r4, r2, r5)
        r5 = r6
        L9b:
        return r5
        */
        throw UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.services.paywall.PaywallService.purchaseConsumable(android.app.Activity, com.revenuecat.purchases.Package, kotlin.coroutines.Continuation):java.lang.Object")
    }
    fun getPriceFormatter(currentLanguage: String): NumberFormat {
        NumberFormat currencyInstance
        if (Intrinsics.areEqual(currentLanguage, "ar")) {
        currencyInstance = NumberFormat.getCurrencyInstance(Locale(UserLanguageHelper.ENG_LANG_CODE))
        } else {
        currencyInstance = NumberFormat.getCurrencyInstance()
        currencyInstance.setMinimumFractionDigits(2)
        currencyInstance.setMaximumFractionDigits(2)
        try {
        if (getCurrentPaywallInfo() != null) {
        val currentPaywallInfo2: PaywallInfo = getCurrentPaywallInfo()
        Intrinsics.checkNotNull(currentPaywallInfo2)
        currencyInstance.setCurrency(Currency.getInstance(currentPaywallInfo2.getPrices().getCurrencyCode()))
        } catch (Exception unused) {
        Intrinsics.checkNotNull(currencyInstance)
        return currencyInstance
    }
    private var d2: ,
    private var k: ,
    fun Companion(): private {

    }
}
